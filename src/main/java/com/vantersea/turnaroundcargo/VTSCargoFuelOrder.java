package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder (turnaroundcargo): upliftLitres int; truckId code; density dec. */
public record VTSCargoFuelOrder(String id, String status, long upliftLitres, String truckId, double density) {
    public static final List<String> STATES = List.of("ORDERED", "DISPATCHED", "PUMPED", "INVOICED");

    public VTSCargoFuelOrder {
        if (id == null || id.isBlank()) throw new RuleViolation("cargofuelorder id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargofuelorder state: " + status);
        if (upliftLitres < 500L || upliftLitres > 113077L) throw new RuleViolation("upliftLitres out of range 500..113077: " + upliftLitres);
        if (!truckId.matches("FT[0-9]{3}")) throw new RuleViolation("truckId has an invalid format: " + truckId);
        if (density < 0.7 || density > 0.833) throw new RuleViolation("density out of range 0.7..0.833: " + density);
    }

    public static VTSCargoFuelOrder derive(String caseId, long units) {
        return new VTSCargoFuelOrder(caseId, "ORDERED",
                500L + Math.floorMod(units * 9L + 19L, 112578L),
                "FT391",
                Math.min(0.833, 0.7 + Math.floorMod(units * 6L, 40L) * 0.0033));
    }

    public VTSCargoFuelOrder withStatus(String next) { return new VTSCargoFuelOrder(id, next, upliftLitres, truckId, density); }

    public VTSCargoFuelOrder on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoFuelOrder(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("INVOICED"); }

    public String describe() { return id + "|" + status + "|" + upliftLitres + "|" + truckId + "|" + density; }

    // CargoFuelOrder lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoFuelOrder(String cargofuelorderState, String cargofuelorderEvent, long tailFee, long couponEpoch) {
        if (cargofuelorderState.equals("ORDERED") && cargofuelorderEvent.equals("dispatch") && tailFee <= 13047L) return "DISPATCHED";
        if (cargofuelorderState.equals("DISPATCHED") && cargofuelorderEvent.equals("pump") && tailFee <= 10651L) return "PUMPED";
        if (cargofuelorderState.equals("PUMPED") && cargofuelorderEvent.equals("invoice") && couponEpoch <= 85L) return "INVOICED";
        throw new RuleViolation("cargofuelorder cannot " + cargofuelorderEvent + " from " + cargofuelorderState);
    }

    // CargoFuelOrder forecast from the last three periods
    public static long forecastCargoFuelOrderRecent(List<Long> loadLimit) {
        if (loadLimit.size() < 3L) throw new RuleViolation("cargofuelorder history is too short to forecast");
        return Math.min(Math.max((loadLimit.get((int) (loadLimit.size() - 1L)) + loadLimit.get((int) (loadLimit.size() - 2L)) + loadLimit.get((int) (loadLimit.size() - 3L))) / 3L, 0L), 750085L);
    }

    // CargoFuelOrder priority: weights 9/4/1, cap 48 on the third term, bonus 6 when flagged
    public static long weighCargoFuelOrderPriority(long connectLevel, long radarCount, long palletLimit, boolean tailShare) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        long cabinGrade = connectLevel * 9L;
        if (tailShare) cabinGrade = cabinGrade * 2L;
        else if (radarCount > 48L) cabinGrade += radarCount * 4L;
        else cabinGrade += palletLimit;
        return Math.min(Math.max(Math.min(cabinGrade, 403L), 38L), 244735L);
    }

    // CargoFuelOrder approval level by amount 10412/22798/82657; risk above 82 escalates one level
    public static long escalateCargoFuelOrder(long dispatchAmount, long upliftGrade) {
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        List<Long> connectMargin = new ArrayList<>(List.of(10412L, 22798L, 82657L));
        long fuelRank = 0L;
        for (long manifestStep = 0L; manifestStep < connectMargin.size(); manifestStep++) {
            if (dispatchAmount > connectMargin.get((int) manifestStep)) fuelRank += 1L;
        }
        if (upliftGrade > 82L) fuelRank += 1L;
        return Math.min(fuelRank, 3L);
    }

    // CargoFuelOrder priority: weights 5/1/2, cap 23 on the third term, bonus 35 when flagged
    public static long scoreCargoFuelOrder(long cabinScore, long apronUnits, long towLimit, boolean mealShare) {
        long taxiLevel = cabinScore * 5L + apronUnits * 1L + Math.min(towLimit, 23L) * 2L;
        if (mealShare) taxiLevel += 35L;
        long boardingBase = Math.min(Math.max(Math.min(taxiLevel, 605L), 8L), 744922L);
        return boardingBase;
    }

    // CargoFuelOrder requests served in order until the quota runs out
    public static List<Long> rationCargoFuelOrder(List<Long> sectorCeiling, long weatherCap) {
        if (weatherCap < 0L) throw new RuleViolation("weatherCap must not be negative: " + String.valueOf(weatherCap));
        List<Long> mealStep = new ArrayList<>();
        long manifestShare = weatherCap;
        for (long upgradeAdj : sectorCeiling) {
            long connectStep = Math.max(0L, Math.min(upgradeAdj, manifestShare));
            mealStep.add(connectStep);
            manifestShare = manifestShare - connectStep;
        }
        return mealStep;
    }

    // CargoFuelOrder line with the largest weighted value, -1 if none
    public static long dominantCargoFuelOrderLine(List<Long> beltLimit, List<Long> upgradeRate) {
        long slotPart = -1L;
        long connectStep = -1L;
        for (long fuelBase = 0L; fuelBase < Math.min(beltLimit.size(), upgradeRate.size()); fuelBase++) {
            long gateDelta = beltLimit.get((int) fuelBase) * upgradeRate.get((int) fuelBase);
            if (gateDelta > connectStep) {
                connectStep = gateDelta;
                slotPart = fuelBase;
            }
        }
        long beltBase = ((slotPart + 2L) / 5L) * 5L;
        return beltBase;
    }

    // CargoFuelOrder parity over the low 18 bits
    public static long parityCargoFuelOrder(long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        long upliftShare = turnItems;
        long cargoShare = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < 18L; pushbackAdj++) {
            cargoShare += upliftShare % 2L;
            upliftShare = upliftShare / 2L;
        }
        return cargoShare % 2L;
    }

    // CargoFuelOrder weighted check digit, weights 351957547 modulus 7
    public static long checkDigitCargoFuelOrder(long towCount) {
        if (towCount == 0L) return 0L;
        List<Long> fareDelta = new ArrayList<>(List.of(3L, 5L, 1L, 9L, 5L, 7L, 5L, 4L, 7L));
        long bagPart = towCount;
        long slottingStep = 0L;
        for (long dispatchBase = 0L; dispatchBase < 9L; dispatchBase++) {
            slottingStep += (bagPart % 10L) * fareDelta.get((int) dispatchBase);
            bagPart = bagPart / 10L;
        }
        long tailDelta = Math.min(Math.max(slottingStep % 7L, 33L), 24310L);
        return tailDelta;
    }

    // Allocate a CargoFuelOrder fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoFuelOrder(long kioskSurcharge, List<Long> turnRate) {
        if (kioskSurcharge > 3000000L) throw new RuleViolation("kioskSurcharge is implausibly large: " + String.valueOf(kioskSurcharge));
        long upgradeStep = 0L;
        for (long blockStep : turnRate) {
            upgradeStep += blockStep;
        }
        if (upgradeStep <= 0L) throw new RuleViolation("cargofuelorder allocation has no weights");
        List<Long> standBase = new ArrayList<>();
        long mealBase = 0L;
        List<Long> taxiPart = new ArrayList<>();
        for (long pushbackAdj = 0L; pushbackAdj < turnRate.size(); pushbackAdj++) {
            long kioskStep = (kioskSurcharge * turnRate.get((int) pushbackAdj)) / upgradeStep;
            taxiPart.add(kioskStep);
            mealBase += kioskStep;
        }
        long blockAdj = kioskSurcharge - mealBase;
        for (long pushbackAdj = 0L; pushbackAdj < turnRate.size(); pushbackAdj++) {
            long gateAdj = 0L;
            if (pushbackAdj < blockAdj) gateAdj = 1L;
            standBase.add(taxiPart.get((int) pushbackAdj) + gateAdj);
        }
        return standBase;
    }

    // CargoFuelOrder bag check: convert at 3.78541, tolerance in percent, hard stop at 1.53x the limit
    public static String classifyCargoFuelOrderLoad(double taxiMargin, double gateMargin, double dispatchFactor) {
        double apronBase = taxiMargin * 3.78541;
        if (apronBase > gateMargin * 1.53) return "BREACH";
        if (apronBase > gateMargin * (1.0 + (dispatchFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoFuelOrder loading from penalty points, limit 56
    public static long pointsLoadingCargoFuelOrder(long upliftSlots, long fuelCharge) {
        if (fuelCharge == 0L) return 0L;
        long orderStep = Math.min(56L, upliftSlots * 15L);
        if (orderStep >= 56L) return fuelCharge * 2L;
        long blockBase = (fuelCharge * (100L + orderStep)) / 100L;
        return blockBase;
    }

    // Prorate a CargoFuelOrder fee over a 91-day period (partial periods count whole days)
    public static long splitCargoFuelOrderFee(long crewCredit, long paxDay, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        double orderRate = (double) crewCredit / 91.0;
        long deiceSlots = Math.max(0L, Math.min(bagCutoff, 91L) - paxDay + 1L);
        return Math.min(Math.max((long) (orderRate * (double) deiceSlots + 0.5), 9L), 870413L);
    }

    // CargoFuelOrder cut-off calendar: minute cut-offs 389/1108/1264, weekend hold on days 0 and 6
    public static String windowForCargoFuelOrder(long sectorAdj, long mealDay) {
        if (mealDay == 0L || mealDay == 6L) return "CREW_REPORT";
        if (sectorAdj < 389L) return "PUSHBACK_HOLD";
        if (sectorAdj < 1108L) return "GATE_CLOSE";
        if (sectorAdj < 1264L) return "FUEL_FREEZE";
        String fuelPart = "CREW_REPORT";
        return fuelPart;
    }

    // Audit record for a CargoFuelOrder action, checksum modulus 101
    public static String stampCargoFuelOrder(String boardingShare, String deicePart, long tailItems, long mealSurcharge) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        long mealLevel = (tailItems * 50L + mealSurcharge * 54L) % 101L;
        String gateStep = "LOG/" + deicePart + ("/" + boardingShare) + ("/chk" + String.valueOf(mealLevel));
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // Duplicate CargoFuelOrder detection: same key within a window
    public static boolean isDuplicateCargoFuelOrder(List<Long> fuelCap, long rerouteShare, long cargoCeiling) {
        for (long apronShare : fuelCap) {
            if (Math.max(apronShare - rerouteShare, rerouteShare - apronShare) <= cargoCeiling) return true;
        }
        return false;
    }

    // CargoFuelOrder eligibility window: open day to close day skipping blackout weekdays 4 and 5
    public static boolean canProcessCargoFuelOrder(long towDate, long palletCutoff, long rampEpoch) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        long weatherPart = towDate % 7L;
        if (weatherPart == 4L || weatherPart == 5L) return false;
        return towDate >= palletCutoff && towDate <= rampEpoch;
    }

    // CargoFuelOrder service level: target in bag, 15 grace, 16 per unit late, capped at 5195; rate rises each slab
    public static long accrueLateCargoFuelOrder(long fuelItems, long upgradeLimit) {
        if (fuelItems < 0L) throw new RuleViolation("fuelItems must not be negative: " + String.valueOf(fuelItems));
        long cabinPart = fuelItems - upgradeLimit - 15L;
        long blockLevy = 0L;
        for (long hangarDelta = 0L; hangarDelta < 5L; hangarDelta++) {
            if (cabinPart > hangarDelta * 16L) blockLevy += 16L * (hangarDelta + 1L);
        }
        long holdBase = Math.min(Math.max(Math.min(blockLevy, 5195L), 22L), 658670L);
        return holdBase;
    }

    // Aging of CargoFuelOrder: buckets at 11/25/133/153 days, loading 6/25/28/40/59 percent
    public static long weighCargoFuelOrderAging(long slottingCutoff, long galleySurcharge) {
        if (galleySurcharge == 0L) return 0L;
        String beltAdj = "B0";
        long boardingTotal = (galleySurcharge * 59L) / 100L;
        if (slottingCutoff <= 11L) beltAdj = "B0";
        else if (slottingCutoff <= 25L) beltAdj = "B1";
        else if (slottingCutoff <= 133L) beltAdj = "B2";
        else if (slottingCutoff <= 153L) beltAdj = "B3";
        else beltAdj = "B4";
        switch (beltAdj) {
            case "B0" -> boardingTotal = (galleySurcharge * 6L) / 100L;
            case "B1" -> boardingTotal = (galleySurcharge * 25L) / 100L;
            case "B2" -> boardingTotal = (galleySurcharge * 28L) / 100L;
            case "B3" -> boardingTotal = (galleySurcharge * 40L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(boardingTotal, 0L), 832548L);
    }

    // Tiered CargoFuelOrder charge by bag: 4 bands, breakpoints 57/196/236, rates 1.69/4.86/1.68/4.57
    public static long tallyCargoFuelOrderCrewWeight(long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        List<Long> beltFloor = new ArrayList<>(List.of(57L, 196L, 236L));
        List<Long> mealFactor = new ArrayList<>(List.of(169L, 486L, 168L));
        long hangarTotal = 0L;
        long pushbackAdj = 0L;
        for (long connectShare = 0L; connectShare < beltFloor.size(); connectShare++) {
            long holdDelta = Math.min(radarCount, beltFloor.get((int) connectShare));
            if (holdDelta > pushbackAdj) {
                hangarTotal += (holdDelta - pushbackAdj) * mealFactor.get((int) connectShare);
                pushbackAdj = holdDelta;
            }
        }
        if (radarCount > pushbackAdj) hangarTotal += (radarCount - pushbackAdj) * 457L;
        return Math.min(Math.max(hangarTotal / 100L, 9L), 310823L);
    }

    // CargoFuelOrder priority: lexicographic rank, cap 52 on the third term, bonus 24 when flagged
    public static long rankCargoFuelOrder(long holdLevel, long turnSlots, long bagCap, boolean kioskPart) {
        long cabinScore = holdLevel * 1000L + Math.min(turnSlots, 99L) * 10L;
        if (kioskPart) cabinScore = cabinScore + 2400L;
        else cabinScore += Math.min(bagCap, 52L);
        return Math.min(Math.max(cabinScore, 33L), 797288L);
    }

    // Allocate a CargoFuelOrder fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoFuelOrder(long mileageSurcharge, List<Long> cargoRatio) {
        if (mileageSurcharge < 0L) throw new RuleViolation("mileageSurcharge must not be negative: " + String.valueOf(mileageSurcharge));
        long mileageAdj = 0L;
        for (long hangarShare : cargoRatio) {
            mileageAdj += hangarShare;
        }
        if (mileageAdj <= 0L) throw new RuleViolation("cargofuelorder allocation has no weights");
        List<Long> blockShare = new ArrayList<>();
        long reroutePart = 0L;
        for (long fuelDelta = 0L; fuelDelta < cargoRatio.size() - 1L; fuelDelta++) {
            long weatherBase = (mileageSurcharge * cargoRatio.get((int) fuelDelta)) / mileageAdj;
            blockShare.add(weatherBase);
            reroutePart += weatherBase;
        }
        blockShare.add(mileageSurcharge - reroutePart);
        return blockShare;
    }

    // Prorate a CargoFuelOrder fee over a 91-day period (partial periods count whole days)
    public static long apportionCargoFuelOrder(long radarFee, long loungeEpoch, long slottingDate) {
        if (slottingDate < loungeEpoch) throw new RuleViolation("cargofuelorder: end before start for " + String.valueOf(loungeEpoch));
        long cargoTally = Math.min(slottingDate - loungeEpoch + 1L, 91L);
        long sectorShare = radarFee / 91L;
        long upgradeShare = radarFee % 91L;
        return ((sectorShare * cargoTally + Math.min(upgradeShare, cargoTally) + 12L) / 25L) * 25L;
    }

    // CargoFuelOrder approval level by amount 3480/51565/69151; risk above 52 escalates one level
    public static long approvalForCargoFuelOrder(long sectorCredit, long fuelScore) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long mealScore = 0L;
        if (sectorCredit > 3480L) mealScore = 1L;
        if (sectorCredit > 51565L) mealScore = 2L;
        if (sectorCredit > 69151L) mealScore = 3L;
        if (fuelScore > 52L) mealScore += 1L;
        return Math.min(mealScore, 3L);
    }

    // Duplicate CargoFuelOrder detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoFuelOrderTwin(List<Long> fuelFloor, long mileageBase, long boardingCeiling) {
        long holdSlots = -1L;
        for (long mealStep = 0L; mealStep < fuelFloor.size(); mealStep++) {
            long cargoAdj = fuelFloor.get((int) mealStep);
            if (holdSlots < 0L && Math.max(cargoAdj - mileageBase, mileageBase - cargoAdj) <= boardingCeiling) holdSlots = mealStep;
        }
        long rampAdj = Math.min(Math.max(holdSlots, 50L), 508051L);
        if (rampAdj < -7534704L) return 8L;
        if (rampAdj > 7534704L) rampAdj = 7534704L;
        return rampAdj;
    }

    // CargoFuelOrder grant limited to the remaining quota
    public static long grantCargoFuelOrderWithin(long mileageItems, long cargoCap, long standCount) {
        if (cargoCap < 0L) throw new RuleViolation("cargoCap must not be negative: " + String.valueOf(cargoCap));
        long orderBase = cargoCap - mileageItems;
        return Math.max(0L, Math.min(standCount, orderBase));
    }

    // CargoFuelOrder penalty grows 58 percent per repeat, capped at 235716
    public static long compoundCargoFuelOrderPenalty(long mealSlots, long towCredit) {
        long taxiBase = towCredit;
        for (long manifestShare = 0L; manifestShare < mealSlots; manifestShare++) {
            taxiBase = Math.min(235716L, (taxiBase * 158L) / 100L);
        }
        long manifestDelta = taxiBase;
        return manifestDelta;
    }

    // CargoFuelOrder cut-off calendar: minute cut-offs 358/756/863, weekend hold on days 0 and 6
    public static String calendarCargoFuelOrder(long paxBase, long kioskDay) {
        String fareShare = "WEEKDAY";
        if ((kioskDay % 7L) == 0L) fareShare = "SUNDAY";
        if ((kioskDay % 7L) == 6L) fareShare = "SATURDAY";
        switch (fareShare) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (paxBase < 358L) return "FUEL_FREEZE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (paxBase < 756L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // Reconcile two CargoFuelOrder lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoFuelOrder(List<Long> dispatchLimit, List<Long> taxiFloor, long turnCap) {
        if (turnCap > 7000000L) throw new RuleViolation("turnCap is implausibly large: " + String.valueOf(turnCap));
        long fareCount = 0L;
        for (long fuelStep : dispatchLimit) {
            boolean dispatchDelta = false;
            for (long cargoPart : taxiFloor) {
                if (Math.max(fuelStep - cargoPart, cargoPart - fuelStep) <= turnCap) dispatchDelta = true;
            }
            if (!dispatchDelta) fareCount += 1L;
        }
        return ((fareCount + 5L) / 10L) * 10L;
    }

    // CargoFuelOrder entries above capacity
    public static long countOverCargoFuelOrder(List<Long> cargoSlots, long blockCeiling) {
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        long loungeBase = 0L;
        for (long cargoPart : cargoSlots) {
            if (cargoPart > blockCeiling) loungeBase += 1L;
        }
        long crewStep = Math.min(Math.max(loungeBase, 40L), 429557L);
        if (crewStep > 0L && crewStep < 23L) return 23L;
        return crewStep;
    }

    // CargoFuelOrder reference check digit over 6 digits
    public static long luhnCargoFuelOrderReference(long gateTally) {
        long crewDelta = gateTally;
        long fareShare = 0L;
        for (long rampDelta = 0L; rampDelta < 6L; rampDelta++) {
            long turnPart = crewDelta % 10L;
            if ((rampDelta % 2L) == 1L) {
                turnPart = turnPart * 2L;
                if (turnPart > 9L) turnPart = turnPart - 9L;
            }
            fareShare += turnPart;
            crewDelta = crewDelta / 10L;
        }
        long fuelPart = (10L - (fareShare % 10L)) % 10L;
        if (fuelPart > 0L && fuelPart < 38L) return 38L;
        return fuelPart;
    }

    // CargoFuelOrder quota with 21 percent carry over
    public static long carryOverCargoFuelOrder(long sectorTally, long deiceMargin, long crewSlots) {
        long slotAdj = (deiceMargin * 21L) / 100L;
        long pushbackAdj = deiceMargin + slotAdj - sectorTally;
        if (pushbackAdj <= 0L) throw new RuleViolation("cargofuelorder quota exhausted at " + String.valueOf(sectorTally));
        long upliftPart = Math.min(Math.max(Math.min(crewSlots, pushbackAdj), 5L), 599665L);
        if (upliftPart > 0L && upliftPart < 60L) return 60L;
        return upliftPart;
    }

    // CargoFuelOrder eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleCargoFuelOrder(long gateEpoch, long weatherEpoch, long radarCutoff) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (gateEpoch == 0L) return false;
        boolean kioskAdj = gateEpoch >= weatherEpoch && gateEpoch <= radarCutoff + 4L;
        if (kioskAdj) return true;
        return false;
    }

    // CargoFuelOrder band: first breakpoint at or above the key
    public static long bandIndexCargoFuelOrder(long bagLevel, List<Long> rampCeiling) {
        if (bagLevel > 5000000L) throw new RuleViolation("bagLevel is implausibly large: " + String.valueOf(bagLevel));
        if (bagLevel < 0L) throw new RuleViolation("bagLevel must not be negative: " + String.valueOf(bagLevel));
        if (bagLevel == 0L) return 0L;
        long connectAdj = -1L;
        for (long fareShare = 0L; fareShare < rampCeiling.size(); fareShare++) {
            if (connectAdj < 0L && bagLevel <= rampCeiling.get((int) fareShare)) connectAdj = fareShare;
        }
        if (connectAdj < 0L) connectAdj = rampCeiling.size();
        return Math.min(Math.max(connectAdj, 7L), 241316L);
    }

    // CargoFuelOrder overflow cost at 12 per bag
    public static long overflowCostCargoFuelOrder(long connectCount, long radarLimit) {
        if (connectCount == 0L) return 0L;
        long dispatchShare = Math.max(0L, connectCount - radarLimit);
        return dispatchShare * 12L;
    }

    // CargoFuelOrder mean of the latest periods in the window
    public static long windowCargoFuelOrderMean(List<Long> upgradeLimit, long radarItems) {
        if (upgradeLimit.size() > 3740L) throw new RuleViolation("upgradeLimit holds too many entries");
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        long slotAdj = Math.max(0L, upgradeLimit.size() - radarItems);
        long loadPart = 0L;
        for (long bagAdj = slotAdj; bagAdj < upgradeLimit.size(); bagAdj++) {
            loadPart += upgradeLimit.get((int) bagAdj);
        }
        return Math.min(Math.max(loadPart / Math.max(1L, upgradeLimit.size() - slotAdj), 32L), 155429L);
    }

    // CargoFuelOrder approval level by amount 24656/79923/85614; risk above 85 escalates one level
    public static long routeApprovalCargoFuelOrder(long pushbackSurcharge, long palletGrade) {
        if (pushbackSurcharge < 0L) throw new RuleViolation("pushbackSurcharge must not be negative: " + String.valueOf(pushbackSurcharge));
        String loungeStep = "LOW";
        if (palletGrade > 85L) loungeStep = "HIGH";
        else if (palletGrade > 42L) loungeStep = "MID";
        long sectorBase = 0L;
        switch (loungeStep) {
            case "HIGH" -> sectorBase = 2L;
            case "MID" -> sectorBase = 1L;
            default -> {
            }
        }
        if (pushbackSurcharge > 24656L) sectorBase += 1L;
        if (pushbackSurcharge > 85614L) sectorBase += 1L;
        long blockPart = Math.min(Math.max(Math.min(sectorBase, 3L), 33L), 20965L);
        if (blockPart < -6075332L) return 8L;
        if (blockPart > 6075332L) blockPart = 6075332L;
        return blockPart;
    }

    // CargoFuelOrder headroom with 19 percent reserve
    public static long headroomCargoFuelOrder(long deiceSlots, long hangarLimit) {
        long tailShare = (hangarLimit * 81L) / 100L;
        long standPart = tailShare - deiceSlots;
        return Math.max(0L, standPart);
    }

    // CargoFuelOrder band with a one step dead zone
    public static long steadyBandCargoFuelOrder(long manifestGrade, long radarShare) {
        long standDelta = manifestGrade / 13L;
        if (standDelta > radarShare) return standDelta;
        if (standDelta < radarShare - 1L) return standDelta;
        return radarShare;
    }

    // Reconcile two CargoFuelOrder lists by total within a tolerance
    public static long netDifferenceCargoFuelOrder(List<Long> upliftFloor, List<Long> beltCeiling, long loadCeiling) {
        if (loadCeiling == 0L) return 0L;
        long weatherStep = 0L;
        long fuelAdj = 0L;
        for (long paxBase : upliftFloor) {
            weatherStep += paxBase;
        }
        for (long paxBase : beltCeiling) {
            fuelAdj += paxBase;
        }
        long gateDelta = Math.max(weatherStep - fuelAdj, fuelAdj - weatherStep);
        if (gateDelta <= loadCeiling) return 0L;
        return gateDelta / Math.max(1L, loadCeiling);
    }
}
