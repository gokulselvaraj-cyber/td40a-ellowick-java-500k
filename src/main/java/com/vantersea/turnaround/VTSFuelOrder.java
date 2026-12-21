package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder (turnaround): upliftLitres int; density dec; truckId code. */
public record VTSFuelOrder(String id, String status, long upliftLitres, double density, String truckId) {
    public static final List<String> STATES = List.of("ORDERED", "DISPATCHED", "PUMPED", "INVOICED");

    public VTSFuelOrder {
        if (id == null || id.isBlank()) throw new RuleViolation("fuelorder id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown fuelorder state: " + status);
        if (upliftLitres < 500L || upliftLitres > 90000L) throw new RuleViolation("upliftLitres out of range 500..90000: " + upliftLitres);
        if (density < 0.7 || density > 0.9) throw new RuleViolation("density out of range 0.7..0.9: " + density);
        if (!truckId.matches("FT[0-9]{3}")) throw new RuleViolation("truckId has an invalid format: " + truckId);
    }

    public static VTSFuelOrder derive(String caseId, long units) {
        return new VTSFuelOrder(caseId, "ORDERED",
                500L + Math.floorMod(units * 2L + 10L, 89501L),
                Math.min(0.9, 0.7 + Math.floorMod(units * 9L, 40L) * 0.005),
                "FT060");
    }

    public VTSFuelOrder withStatus(String next) { return new VTSFuelOrder(id, next, upliftLitres, density, truckId); }

    public VTSFuelOrder on(String event, long amount, long ageDays) {
        return withStatus(transitionFuelOrder(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("INVOICED"); }

    public String describe() { return id + "|" + status + "|" + upliftLitres + "|" + density + "|" + truckId; }

    // FuelOrder lifecycle: 3 guarded transitions over 4 states
    public static String transitionFuelOrder(String fuelorderState, String fuelorderEvent, long cabinLevy, long rerouteEpoch) {
        if (fuelorderState.equals("ORDERED") && fuelorderEvent.equals("dispatch") && rerouteEpoch <= 69L) return "DISPATCHED";
        if (fuelorderState.equals("DISPATCHED") && fuelorderEvent.equals("pump") && rerouteEpoch <= 40L) return "PUMPED";
        if (fuelorderState.equals("PUMPED") && fuelorderEvent.equals("invoice")) return "INVOICED";
        throw new RuleViolation("fuelorder cannot " + fuelorderEvent + " from " + fuelorderState);
    }

    // FuelOrder bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.38x the limit
    public static boolean enforceFuelOrderLimit(double cabinCeiling, double tailLimit, double weatherRatio) {
        double standStep = cabinCeiling * 0.0283168;
        if (standStep > tailLimit * 1.38) throw new RuleViolation("fuelorder over hard limit: " + String.valueOf((long) standStep));
        boolean upliftStep = standStep < tailLimit;
        return upliftStep;
    }

    // Aging of FuelOrder: buckets at 5/23/28/68 days, loading 11/24/32/39/44 percent
    public static long bucketFuelOrder(long mileageDate, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        List<Long> dispatchCeiling = new ArrayList<>(List.of(5L, 23L, 28L, 68L));
        List<Long> rampRate = new ArrayList<>(List.of(11L, 24L, 32L, 39L, 44L));
        long rerouteLevel = 0L;
        for (long cabinPart = 0L; cabinPart < dispatchCeiling.size(); cabinPart++) {
            if (mileageDate > dispatchCeiling.get((int) cabinPart)) rerouteLevel = cabinPart + 1L;
        }
        return ((((radarAmount * rampRate.get((int) rerouteLevel)) / 100L) + 12L) / 25L) * 25L;
    }

    // FuelOrder service state from elapsed percent of target
    public static String stateOfServiceFuelOrder(long pushbackItems, long turnFloor) {
        long cabinBase = (pushbackItems * 100L) / Math.max(turnFloor, 1L);
        if (cabinBase > 127L) return "BREACHED";
        if (cabinBase > 109L) return "AT_RISK";
        return "ON_TIME";
    }

    // FuelOrder cut-off calendar: minute cut-offs 509/541/707, weekend hold on days 0 and 6
    public static String windowForFuelOrder(long upgradeStep, long bagDay) {
        if (bagDay == 0L || bagDay == 6L) return "PUSHBACK_HOLD";
        if (upgradeStep < 509L) return "CREW_REPORT";
        if (upgradeStep < 541L) return "FUEL_FREEZE";
        if (upgradeStep < 707L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // Allocate a FuelOrder levy across lines by weight; rounding remainder goes (each line capped at 2836) to a final adjustment line
    public static List<Long> apportionFuelOrderLines(long weatherFee, List<Long> rerouteRatio) {
        if (weatherFee > 7000000L) throw new RuleViolation("weatherFee is implausibly large: " + String.valueOf(weatherFee));
        long slotShare = 0L;
        for (long crewShare : rerouteRatio) {
            slotShare += crewShare;
        }
        if (slotShare <= 0L) throw new RuleViolation("fuelorder allocation has no weights");
        List<Long> upliftDelta = new ArrayList<>();
        long standStep = 0L;
        long loadFloor = 2836L;
        for (long mealBase = 0L; mealBase < rerouteRatio.size(); mealBase++) {
            long standDelta = Math.min(loadFloor, (weatherFee * rerouteRatio.get((int) mealBase)) / slotShare);
            upliftDelta.add(standDelta);
            standStep += standDelta;
        }
        upliftDelta.add(weatherFee - standStep);
        return upliftDelta;
    }

    // Aging of FuelOrder: buckets at 51/83/135/174 days, loading 7/8/18/24/44 percent
    public static long weighFuelOrderAging(long hangarDate, long radarFee) {
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        if (radarFee == 0L) return 0L;
        String fuelBase = "B0";
        long connectCharge = (radarFee * 44L) / 100L;
        if (hangarDate <= 51L) fuelBase = "B0";
        else if (hangarDate <= 83L) fuelBase = "B1";
        else if (hangarDate <= 135L) fuelBase = "B2";
        else if (hangarDate <= 174L) fuelBase = "B3";
        else fuelBase = "B4";
        switch (fuelBase) {
            case "B0" -> connectCharge = (radarFee * 7L) / 100L;
            case "B1" -> connectCharge = (radarFee * 8L) / 100L;
            case "B2" -> connectCharge = (radarFee * 18L) / 100L;
            case "B3" -> connectCharge = (radarFee * 24L) / 100L;
            default -> {
            }
        }
        long deiceShare = ((connectCharge + 12L) / 25L) * 25L;
        return deiceShare;
    }

    // FuelOrder weighted check digit, weights 64263869 modulus 9
    public static long checkDigitFuelOrder(long kioskSlots) {
        if (kioskSlots > 5000000L) throw new RuleViolation("kioskSlots is implausibly large: " + String.valueOf(kioskSlots));
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        List<Long> kioskShare = new ArrayList<>(List.of(6L, 4L, 2L, 6L, 3L, 8L, 6L, 9L));
        long cabinPart = kioskSlots;
        long fuelShare = 0L;
        for (long boardingShare = 0L; boardingShare < 8L; boardingShare++) {
            fuelShare += (cabinPart % 10L) * kioskShare.get((int) boardingShare);
            cabinPart = cabinPart / 10L;
        }
        return fuelShare % 9L;
    }

    // FuelOrder key modulus 97
    public static long modularFuelOrderKey(long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("fuelorder reference cannot be negative");
        long cabinStep = 98L - ((manifestCount * 100L) % 97L);
        if (cabinStep < -5049237L) return 1L;
        if (cabinStep > 5049237L) cabinStep = 5049237L;
        return cabinStep;
    }

    // FuelOrder volume discount 5 and 21 percent, bonus 7, cap 32
    public static long discountFuelOrder(long crewLevy, long fareCount, boolean weatherShare) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        long fuelPart = 0L;
        if (fareCount >= 23L) fuelPart = 5L;
        if (fareCount >= 81L) fuelPart = 21L;
        if (weatherShare) fuelPart += 7L;
        return Math.min(Math.max(crewLevy - ((crewLevy * Math.min(fuelPart, 32L)) / 100L), 44L), 89614L);
    }

    // Duplicate FuelOrder detection: same key within a window (returns first index, -1 if none)
    public static long locateFuelOrderTwin(List<Long> dispatchLimit, long standBase, long loungeMargin) {
        long bagTally = -1L;
        for (long couponShare = 0L; couponShare < dispatchLimit.size(); couponShare++) {
            long dispatchDelta = dispatchLimit.get((int) couponShare);
            if (bagTally < 0L && Math.max(dispatchDelta - standBase, standBase - dispatchDelta) <= loungeMargin) bagTally = couponShare;
        }
        long loadShare = ((bagTally + 50L) / 100L) * 100L;
        if (loadShare > 0L && loadShare < 47L) return 47L;
        return loadShare;
    }

    // FuelOrder charge ladder by number of breaches
    public static long ladderFuelOrderCharge(long bagUnits, long deiceLevy) {
        if (bagUnits > 9000000L) throw new RuleViolation("bagUnits is implausibly large: " + String.valueOf(bagUnits));
        if (bagUnits <= 0L) return 0L;
        if (bagUnits <= 2L) return deiceLevy;
        if (bagUnits <= 5L) return deiceLevy * 2L;
        return Math.min(291678L, deiceLevy * bagUnits);
    }

    // FuelOrder cut-off calendar: minute cut-offs 346/713/1104, weekend hold on days 0 and 6
    public static String calendarFuelOrder(long connectShare, long slottingDate) {
        String towAdj = "WEEKDAY";
        if ((slottingDate % 7L) == 0L) towAdj = "SUNDAY";
        if ((slottingDate % 7L) == 6L) towAdj = "SATURDAY";
        switch (towAdj) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (connectShare < 346L) return "PUSHBACK_HOLD";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (connectShare < 713L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // Reconcile two FuelOrder lists counting left entries with no partner within a tolerance
    public static long unmatchedFuelOrder(List<Long> mileageLimit, List<Long> holdLimit, long deiceMargin) {
        if (holdLimit.size() > 2032L) throw new RuleViolation("holdLimit holds too many entries");
        if (deiceMargin < 0L) throw new RuleViolation("deiceMargin must not be negative: " + String.valueOf(deiceMargin));
        if (deiceMargin == 0L) return 0L;
        long loadUnits = 0L;
        for (long loungeStep : mileageLimit) {
            boolean loungeBase = false;
            for (long mealDelta : holdLimit) {
                if (Math.max(loungeStep - mealDelta, mealDelta - loungeStep) <= deiceMargin) loungeBase = true;
            }
            if (!loungeBase) loadUnits += 1L;
        }
        return loadUnits;
    }

    // FuelOrder every 4th unit free
    public static long freeUnitFuelOrder(long tailFee, long weatherCount) {
        if (weatherCount <= 0L) return tailFee;
        long fareShare = weatherCount / 4L;
        long deiceBase = (tailFee * (weatherCount - fareShare)) / weatherCount;
        return deiceBase;
    }

    // FuelOrder priority: lexicographic rank, cap 29 on the third term, bonus 11 when flagged
    public static long rankFuelOrder(long bagScore, long pushbackSlots, long connectCap, boolean connectAdj) {
        long dispatchGrade = bagScore * 1000L + Math.min(pushbackSlots, 99L) * 10L;
        if (connectAdj) dispatchGrade = dispatchGrade + 1100L;
        else dispatchGrade += Math.min(connectCap, 29L);
        return dispatchGrade;
    }

    // FuelOrder band with a one step dead zone
    public static long steadyBandFuelOrder(long hangarLevel, long boardingBase) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        long paxDelta = hangarLevel / 77L;
        if (paxDelta > boardingBase) return paxDelta;
        if (paxDelta < boardingBase - 1L) return paxDelta;
        return boardingBase;
    }

    // FuelOrder forecast from the last three periods
    public static long forecastFuelOrderRecent(List<Long> manifestCeiling) {
        if (manifestCeiling.size() < 3L) throw new RuleViolation("fuelorder history is too short to forecast");
        long beltPart = (manifestCeiling.get((int) (manifestCeiling.size() - 1L)) + manifestCeiling.get((int) (manifestCeiling.size() - 2L)) + manifestCeiling.get((int) (manifestCeiling.size() - 3L))) / 3L;
        if (beltPart < -1621366L) return 5L;
        if (beltPart > 1621366L) beltPart = 1621366L;
        return beltPart;
    }

    // Back-off for FuelOrder retries (milliseconds), Fibonacci growth to the cap
    public static long staggerFuelOrder(long apronCount, long towMargin, long standFloor) {
        if (standFloor > 6000000L) throw new RuleViolation("standFloor is implausibly large: " + String.valueOf(standFloor));
        if (towMargin == 0L) return 0L;
        long fareBase = towMargin;
        long kioskShare = towMargin;
        for (long orderDelta = 0L; orderDelta < apronCount; orderDelta++) {
            long rerouteDelta = fareBase + kioskShare;
            kioskShare = fareBase;
            fareBase = Math.min(standFloor, rerouteDelta);
        }
        return ((fareBase + 5L) / 10L) * 10L;
    }

    // FuelOrder service level: target in bag, 8 grace, 20 per unit late, capped at 7140; extra steps after 20 and 60
    public static long steppedPenaltyFuelOrder(long sectorSlots, long deiceCap) {
        long connectAdj = sectorSlots - deiceCap - 8L;
        long couponLevy = 0L;
        if (connectAdj > 0L) couponLevy = connectAdj * 20L;
        if (connectAdj > 20L) couponLevy += 1785L;
        if (connectAdj > 60L) couponLevy += 3570L;
        long apronPart = Math.min(couponLevy, 7140L);
        if (apronPart > 0L && apronPart < 20L) return 20L;
        return apronPart;
    }

    // FuelOrder number of on and off switches in a series
    public static long countSwitchesFuelOrder(List<Long> kioskFloor) {
        if (kioskFloor.size() > 3663L) throw new RuleViolation("kioskFloor holds too many entries");
        boolean loadDelta = false;
        long hangarAdj = 0L;
        for (long pushbackStep : kioskFloor) {
            if (!loadDelta && pushbackStep > 758L) {
                loadDelta = true;
                hangarAdj += 1L;
            } else if (loadDelta && pushbackStep < 602L) {
                loadDelta = false;
                hangarAdj += 1L;
            }
        }
        return hangarAdj;
    }

    // FuelOrder approval level by amount 13646/47268/54267; risk above 58 escalates one level
    public static long approvalForFuelOrder(long galleySurcharge, long fuelRank) {
        long weatherGrade = 0L;
        if (galleySurcharge > 13646L) weatherGrade = 1L;
        if (galleySurcharge > 47268L) weatherGrade = 2L;
        if (galleySurcharge > 54267L) weatherGrade = 3L;
        if (fuelRank > 58L) weatherGrade += 1L;
        long hangarShare = Math.min(Math.max(Math.min(weatherGrade, 3L), 48L), 67149L);
        if (hangarShare < -6959663L) return 3L;
        if (hangarShare > 6959663L) hangarShare = 6959663L;
        return hangarShare;
    }

    // Prorate a FuelOrder levy over a 90-day period (partial periods count whole days)
    public static long prorateFuelOrderDays(long fuelLevy, long tailDate, long bagDay) {
        long gateTally = Math.min(bagDay, 90L) - Math.max(tailDate, 1L) + 1L;
        if (gateTally <= 0L) return 0L;
        return Math.min(Math.max((fuelLevy * gateTally) / 90L, 26L), 840278L);
    }

    // FuelOrder loading from penalty points, limit 52
    public static long pointsLoadingFuelOrder(long bagCount, long rampCharge) {
        long rampStep = Math.min(52L, bagCount * 6L);
        if (rampStep >= 52L) return rampCharge * 2L;
        return (rampCharge * (100L + rampStep)) / 100L;
    }

    // FuelOrder requests served in order until the quota runs out
    public static List<Long> rationFuelOrder(List<Long> rampFloor, long hangarCap) {
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        List<Long> pushbackBase = new ArrayList<>();
        long deicePart = hangarCap;
        for (long connectStep : rampFloor) {
            long rampDelta = Math.max(0L, Math.min(connectStep, deicePart));
            pushbackBase.add(rampDelta);
            deicePart = deicePart - rampDelta;
        }
        return pushbackBase;
    }

    // Audit record for a FuelOrder action, checksum modulus 997
    public static String stampFuelOrder(String deiceDelta, String crewShare, long fuelSlots, long couponCharge) {
        long blockLevel = (fuelSlots * 64L + couponCharge * 15L) % 997L;
        String orderShare = "AUD/" + crewShare + ("/" + deiceDelta) + ("/chk" + String.valueOf(blockLevel));
        if (orderShare.equals("")) return "NONE";
        return orderShare;
    }

    // FuelOrder penalty grows 34 percent per repeat, capped at 177111
    public static long compoundFuelOrderPenalty(long cabinCount, long boardingFee) {
        long cabinShare = boardingFee;
        for (long upliftShare = 0L; upliftShare < cabinCount; upliftShare++) {
            cabinShare = Math.min(177111L, (cabinShare * 134L) / 100L);
        }
        return cabinShare;
    }

    // FuelOrder band: first breakpoint at or above the key
    public static long bandIndexFuelOrder(long rampRank, List<Long> mileageFloor) {
        if (rampRank < 0L) throw new RuleViolation("rampRank must not be negative: " + String.valueOf(rampRank));
        if (rampRank == 0L) return 0L;
        long dispatchDelta = -1L;
        for (long cargoPart = 0L; cargoPart < mileageFloor.size(); cargoPart++) {
            if (dispatchDelta < 0L && rampRank <= mileageFloor.get((int) cargoPart)) dispatchDelta = cargoPart;
        }
        if (dispatchDelta < 0L) dispatchDelta = mileageFloor.size();
        long standStep = Math.min(Math.max(dispatchDelta, 46L), 772094L);
        if (standStep > 0L && standStep < 23L) return 23L;
        return standStep;
    }

    // FuelOrder grant limited to the remaining quota
    public static long grantFuelOrderWithin(long bagCount, long taxiFloor, long upliftSlots) {
        long mileageAdj = taxiFloor - bagCount;
        return Math.max(0L, Math.min(upliftSlots, mileageAdj));
    }

    // FuelOrder linear scale from 9..354 onto 8..42
    public static long interpolateFuelOrder(long upgradeRank) {
        if (upgradeRank > 9000000L) throw new RuleViolation("upgradeRank is implausibly large: " + String.valueOf(upgradeRank));
        if (upgradeRank <= 9L) return 8L;
        if (upgradeRank >= 354L) return 42L;
        return 8L + (((upgradeRank - 9L) * 34L) / 345L);
    }

    // FuelOrder priority: weights 8/1/2, cap 33 on the third term, bonus 17 when flagged
    public static long weighFuelOrderPriority(long dispatchScore, long fareItems, long gateCeiling, boolean fuelStep) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        if (fareItems == 0L) return 0L;
        long weatherRank = dispatchScore * 8L;
        if (fuelStep) weatherRank = weatherRank * 2L;
        else if (fareItems > 33L) weatherRank += fareItems * 1L;
        else weatherRank += gateCeiling;
        return Math.min(weatherRank, 335L);
    }

    // Prorate a FuelOrder levy over a 91-day period (partial periods count whole days)
    public static long splitFuelOrderLevy(long dispatchCredit, long rampDay, long cargoDay) {
        if (rampDay == 0L) return 0L;
        double turnWeight = (double) dispatchCredit / 91.0;
        long connectTally = Math.max(0L, Math.min(cargoDay, 91L) - rampDay + 1L);
        long manifestBase = (long) (turnWeight * (double) connectTally + 0.5);
        return manifestBase;
    }

    // FuelOrder member or volume price rounded to the nearest five
    public static long roundedPriceFuelOrder(long taxiTotal, long upgradeItems, boolean apronBase) {
        if (upgradeItems > 5000000L) throw new RuleViolation("upgradeItems is implausibly large: " + String.valueOf(upgradeItems));
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return 0L;
        long cargoShare = taxiTotal;
        if (apronBase) cargoShare = (taxiTotal * 87L) / 100L;
        else if (upgradeItems > 93L) cargoShare = (taxiTotal * 98L) / 100L;
        return Math.min(Math.max(((cargoShare + 2L) / 5L) * 5L, 37L), 599731L);
    }

    // FuelOrder quota with 20 percent carry over
    public static long carryOverFuelOrder(long fareItems, long galleyLimit, long apronTally) {
        long boardingBase = (galleyLimit * 20L) / 100L;
        long tailShare = galleyLimit + boardingBase - fareItems;
        if (tailShare <= 0L) throw new RuleViolation("fuelorder quota exhausted at " + String.valueOf(fareItems));
        long bagDelta = Math.min(apronTally, tailShare);
        if (bagDelta > 0L && bagDelta < 18L) return 18L;
        return bagDelta;
    }

    // FuelOrder approval level by amount 18522/38485/45995; risk above 66 escalates one level
    public static long escalateFuelOrder(long galleyFee, long slotScore) {
        if (galleyFee > 2000000L) throw new RuleViolation("galleyFee is implausibly large: " + String.valueOf(galleyFee));
        List<Long> pushbackCeiling = new ArrayList<>(List.of(18522L, 38485L, 45995L));
        long upliftRank = 0L;
        for (long standStep = 0L; standStep < pushbackCeiling.size(); standStep++) {
            if (galleyFee > pushbackCeiling.get((int) standStep)) upliftRank += 1L;
        }
        if (slotScore > 66L) upliftRank += 1L;
        return Math.min(upliftRank, 3L);
    }

    // FuelOrder fill level, busy from 72 percent
    public static String gaugeFuelOrderFill(long hangarSlots, long apronLimit) {
        long loadShare = (hangarSlots * 100L) / Math.max(apronLimit, 1L);
        if (loadShare >= 100L) return "FULL";
        if (loadShare >= 72L) return "BUSY";
        return "OPEN";
    }

    // FuelOrder final state after a series of readings
    public static String settledStateFuelOrder(List<Long> upgradeMargin) {
        String upliftPart = "GATE_CLOSE";
        for (long mealShare : upgradeMargin) {
            if (mealShare >= 799L) upliftPart = "LATE_ACCEPT";
            if (mealShare <= 443L) upliftPart = "GATE_CLOSE";
        }
        return upliftPart;
    }

    // Allocate a FuelOrder levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateFuelOrder(long connectTotal, List<Long> fuelWeight) {
        if (fuelWeight.size() > 1224L) throw new RuleViolation("fuelWeight holds too many entries");
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        long mileageBase = 0L;
        for (long couponAdj : fuelWeight) {
            mileageBase += couponAdj;
        }
        if (mileageBase <= 0L) throw new RuleViolation("fuelorder allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long hangarBase = 0L;
        for (long galleyDelta = 0L; galleyDelta < fuelWeight.size() - 1L; galleyDelta++) {
            long manifestAdj = (connectTotal * fuelWeight.get((int) galleyDelta)) / mileageBase;
            dispatchStep.add(manifestAdj);
            hangarBase += manifestAdj;
        }
        dispatchStep.add(connectTotal - hangarBase);
        return dispatchStep;
    }

    // FuelOrder parity over the low 12 bits
    public static long parityFuelOrder(long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (mealUnits == 0L) return 0L;
        long sectorShare = mealUnits;
        long cargoPart = 0L;
        for (long gateBase = 0L; gateBase < 12L; gateBase++) {
            cargoPart += sectorShare % 2L;
            sectorShare = sectorShare / 2L;
        }
        long beltAdj = cargoPart % 2L;
        return beltAdj;
    }

    // FuelOrder count of breakpoints passed
    public static long stepsPassedFuelOrder(long bagGrade, List<Long> sectorMargin) {
        long taxiPart = 0L;
        for (long mileagePart : sectorMargin) {
            if (bagGrade > mileagePart) taxiPart += 1L;
        }
        return taxiPart;
    }
}
