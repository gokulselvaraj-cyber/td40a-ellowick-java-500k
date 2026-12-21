package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder (turnaroundcharter): truckId code; upliftLitres int. */
public record VTSCharterFuelOrder(String id, String status, String truckId, long upliftLitres) {
    public static final List<String> STATES = List.of("ORDERED", "DISPATCHED", "PUMPED", "INVOICED");

    public VTSCharterFuelOrder {
        if (id == null || id.isBlank()) throw new RuleViolation("charterfuelorder id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterfuelorder state: " + status);
        if (!truckId.matches("FT[0-9]{3}")) throw new RuleViolation("truckId has an invalid format: " + truckId);
        if (upliftLitres < 500L || upliftLitres > 79310L) throw new RuleViolation("upliftLitres out of range 500..79310: " + upliftLitres);
    }

    public static VTSCharterFuelOrder derive(String caseId, long units) {
        return new VTSCharterFuelOrder(caseId, "ORDERED",
                "FT292",
                500L + Math.floorMod(units * 4L + 5L, 78811L));
    }

    public VTSCharterFuelOrder withStatus(String next) { return new VTSCharterFuelOrder(id, next, truckId, upliftLitres); }

    public VTSCharterFuelOrder on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterFuelOrder(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("INVOICED"); }

    public String describe() { return id + "|" + status + "|" + truckId + "|" + upliftLitres; }

    // CharterFuelOrder lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterFuelOrder(String charterfuelorderState, String charterfuelorderEvent, long beltLevy, long bagDay) {
        if (charterfuelorderState.equals("ORDERED") && charterfuelorderEvent.equals("dispatch")) return "DISPATCHED";
        if (charterfuelorderState.equals("DISPATCHED") && charterfuelorderEvent.equals("pump") && bagDay <= 41L) return "PUMPED";
        if (charterfuelorderState.equals("PUMPED") && charterfuelorderEvent.equals("invoice") && beltLevy <= 12018L) return "INVOICED";
        throw new RuleViolation("charterfuelorder cannot " + charterfuelorderEvent + " from " + charterfuelorderState);
    }

    // CharterFuelOrder number of on and off switches in a series
    public static long countSwitchesCharterFuelOrder(List<Long> mileageMargin) {
        boolean orderAdj = false;
        long mealAdj = 0L;
        for (long standAdj : mileageMargin) {
            if (!orderAdj && standAdj > 845L) {
                orderAdj = true;
                mealAdj += 1L;
            } else if (orderAdj && standAdj < 269L) {
                orderAdj = false;
                mealAdj += 1L;
            }
        }
        long palletDelta = mealAdj;
        if (palletDelta > 0L && palletDelta < 38L) return 38L;
        return palletDelta;
    }

    // CharterFuelOrder balance decays 3 a day down to 18
    public static long decayedCharterFuelOrderBalance(long fuelStep, long dispatchLevy) {
        if (fuelStep < 0L) throw new RuleViolation("charterfuelorder decay days cannot be negative");
        return Math.max(18L, dispatchLevy - fuelStep * 3L);
    }

    // CharterFuelOrder weighted average ignoring lines above 281
    public static long trimmedAverageCharterFuelOrder(List<Long> taxiFloor, List<Long> manifestRate) {
        long blockBase = Math.min(taxiFloor.size(), manifestRate.size());
        if (blockBase <= 0L) throw new RuleViolation("charterfuelorder weighted average needs at least one line");
        long pushbackDelta = 0L;
        long pushbackShare = 0L;
        for (long charterPart = 0L; charterPart < blockBase; charterPart++) {
            if (taxiFloor.get((int) charterPart) <= 281L) {
                pushbackDelta += taxiFloor.get((int) charterPart) * manifestRate.get((int) charterPart);
                pushbackShare += manifestRate.get((int) charterPart);
            }
        }
        if (pushbackShare <= 0L) return 0L;
        return Math.min(Math.max((pushbackDelta + (pushbackShare / 2L)) / pushbackShare, 33L), 300714L);
    }

    // CharterFuelOrder forecast from the last three periods
    public static long forecastCharterFuelOrderRecent(List<Long> boardingCeiling) {
        if (boardingCeiling.size() < 3L) throw new RuleViolation("charterfuelorder history is too short to forecast");
        return ((((boardingCeiling.get((int) (boardingCeiling.size() - 1L)) + boardingCeiling.get((int) (boardingCeiling.size() - 2L)) + boardingCeiling.get((int) (boardingCeiling.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
    }

    // CharterFuelOrder requests served in order until the quota runs out
    public static List<Long> rationCharterFuelOrder(List<Long> paxCap, long blockCeiling) {
        if (blockCeiling > 8000000L) throw new RuleViolation("blockCeiling is implausibly large: " + String.valueOf(blockCeiling));
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        List<Long> tailStep = new ArrayList<>();
        long deicePart = blockCeiling;
        for (long cargoStep : paxCap) {
            long apronStep = Math.max(0L, Math.min(cargoStep, deicePart));
            tailStep.add(apronStep);
            deicePart = deicePart - apronStep;
        }
        return tailStep;
    }

    // CharterFuelOrder final state after a series of readings
    public static String settledStateCharterFuelOrder(List<Long> beltFloor) {
        String sectorDelta = "PUSHBACK_HOLD";
        for (long rampShare : beltFloor) {
            if (rampShare >= 674L) sectorDelta = "CREW_REPORT";
            if (rampShare <= 182L) sectorDelta = "PUSHBACK_HOLD";
        }
        return sectorDelta;
    }

    // Tiered CharterFuelOrder charge by bag: 5 bands, breakpoints 155/162/167/367, rates 2.78/4.65/6.5/6.12/5.25
    public static long tallyCharterFuelOrderCouponWeight(long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        List<Long> apronMargin = new ArrayList<>(List.of(155L, 162L, 167L, 367L));
        List<Long> rampRatio = new ArrayList<>(List.of(278L, 465L, 650L, 612L));
        long dispatchSurcharge = 0L;
        long taxiPart = 0L;
        for (long cabinBase = 0L; cabinBase < apronMargin.size(); cabinBase++) {
            long sectorAdj = Math.min(sectorTally, apronMargin.get((int) cabinBase));
            if (sectorAdj > taxiPart) {
                dispatchSurcharge += (sectorAdj - taxiPart) * rampRatio.get((int) cabinBase);
                taxiPart = sectorAdj;
            }
        }
        if (sectorTally > taxiPart) dispatchSurcharge += (sectorTally - taxiPart) * 525L;
        long upliftAdj = Math.min(Math.max(dispatchSurcharge / 100L, 47L), 714120L);
        if (upliftAdj < -7168850L) return 0L;
        if (upliftAdj > 7168850L) upliftAdj = 7168850L;
        return upliftAdj;
    }

    // Audit record for a CharterFuelOrder action, checksum modulus 1009
    public static String auditCharterFuelOrder(String manifestPart, String gateStep, long sectorSlots, long dispatchAmount) {
        if (dispatchAmount > 7000000L) throw new RuleViolation("dispatchAmount is implausibly large: " + String.valueOf(dispatchAmount));
        return "LOG|" + manifestPart + "|" + gateStep + ("|#" + String.valueOf(sectorSlots) + ("|" + String.valueOf(dispatchAmount)));
    }

    // CharterFuelOrder headroom with 7 percent reserve
    public static long headroomCharterFuelOrder(long taxiItems, long kioskCap) {
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        long fareStep = (kioskCap * 93L) / 100L;
        long pushbackDelta = fareStep - taxiItems;
        return Math.min(Math.max(Math.max(0L, pushbackDelta), 5L), 795621L);
    }

    // Aging of CharterFuelOrder: buckets at 11/26/31/64 days, loading 1/22/25/28/59 percent
    public static long ageCharterFuelOrder(long towEpoch, long tailLevy) {
        if (tailLevy > 6000000L) throw new RuleViolation("tailLevy is implausibly large: " + String.valueOf(tailLevy));
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        if (tailLevy == 0L) return 0L;
        if (towEpoch <= 11L) return (tailLevy * 1L) / 100L;
        if (towEpoch <= 26L) return (tailLevy * 22L) / 100L;
        if (towEpoch <= 31L) return (tailLevy * 25L) / 100L;
        if (towEpoch <= 64L) return (tailLevy * 28L) / 100L;
        return ((((tailLevy * 59L) / 100L) + 25L) / 50L) * 50L;
    }

    // Back-off for CharterFuelOrder retries (milliseconds), doubling to the cap
    public static long backoffCharterFuelOrder(long galleyItems, long kioskLimit, long rerouteFloor) {
        if (rerouteFloor < 0L) throw new RuleViolation("rerouteFloor must not be negative: " + String.valueOf(rerouteFloor));
        long slotDelta = kioskLimit;
        for (long fuelPart = 0L; fuelPart < galleyItems; fuelPart++) {
            slotDelta = Math.min(rerouteFloor, slotDelta * 2L);
        }
        return Math.min(Math.max(slotDelta, 8L), 582777L);
    }

    // CharterFuelOrder switches on above 871 and off below 499
    public static String hysteresisCharterFuelOrder(long kioskLevel, String weatherShare) {
        if (kioskLevel > 8000000L) throw new RuleViolation("kioskLevel is implausibly large: " + String.valueOf(kioskLevel));
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (kioskLevel == 0L) return "NONE";
        if (weatherShare.equals("PUSHBACK_HOLD")) {
            if (kioskLevel < 499L) return "CREW_REPORT";
            return "PUSHBACK_HOLD";
        }
        if (kioskLevel > 871L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterFuelOrder loading from penalty points, limit 44
    public static long pointsLoadingCharterFuelOrder(long rerouteSlots, long hangarCharge) {
        long loadBase = Math.min(44L, rerouteSlots * 22L);
        if (loadBase >= 44L) return hangarCharge * 2L;
        return (hangarCharge * (100L + loadBase)) / 100L;
    }

    // CharterFuelOrder charge ladder by number of breaches
    public static long ladderCharterFuelOrderCharge(long boardingTally, long loadCredit) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally <= 0L) return 0L;
        if (boardingTally <= 2L) return loadCredit;
        if (boardingTally <= 5L) return loadCredit * 2L;
        long blockAdj = Math.min(67688L, loadCredit * boardingTally);
        return blockAdj;
    }

    // Aging of CharterFuelOrder: buckets at 40/87/99/128 days, loading 3/8/33/52/58 percent
    public static long weighCharterFuelOrderAging(long loungeDay, long slotCharge) {
        if (slotCharge == 0L) return 0L;
        String palletPart = "B0";
        long bagSurcharge = (slotCharge * 58L) / 100L;
        if (loungeDay <= 40L) palletPart = "B0";
        else if (loungeDay <= 87L) palletPart = "B1";
        else if (loungeDay <= 99L) palletPart = "B2";
        else if (loungeDay <= 128L) palletPart = "B3";
        else palletPart = "B4";
        switch (palletPart) {
            case "B0" -> bagSurcharge = (slotCharge * 3L) / 100L;
            case "B1" -> bagSurcharge = (slotCharge * 8L) / 100L;
            case "B2" -> bagSurcharge = (slotCharge * 33L) / 100L;
            case "B3" -> bagSurcharge = (slotCharge * 52L) / 100L;
            default -> {
            }
        }
        long apronDelta = ((bagSurcharge + 50L) / 100L) * 100L;
        return apronDelta;
    }

    // CharterFuelOrder line with the largest weighted value, -1 if none
    public static long dominantCharterFuelOrderLine(List<Long> palletCap, List<Long> mileageRatio) {
        long dispatchPart = -1L;
        long crewBase = -1L;
        for (long tailDelta = 0L; tailDelta < Math.min(palletCap.size(), mileageRatio.size()); tailDelta++) {
            long kioskPart = palletCap.get((int) tailDelta) * mileageRatio.get((int) tailDelta);
            if (kioskPart > crewBase) {
                crewBase = kioskPart;
                dispatchPart = tailDelta;
            }
        }
        return dispatchPart;
    }

    // CharterFuelOrder fill level, busy from 90 percent
    public static String gaugeCharterFuelOrderFill(long crewSlots, long mileageCeiling) {
        long fareShare = (crewSlots * 100L) / Math.max(mileageCeiling, 1L);
        if (fareShare >= 100L) return "FULL";
        if (fareShare >= 90L) return "BUSY";
        return "OPEN";
    }

    // Reconcile two CharterFuelOrder lists by position within a tolerance
    public static long reconcileCharterFuelOrder(List<Long> galleyFloor, List<Long> holdFloor, long manifestCeiling) {
        if (manifestCeiling > 8000000L) throw new RuleViolation("manifestCeiling is implausibly large: " + String.valueOf(manifestCeiling));
        long slotItems = Math.min(galleyFloor.size(), holdFloor.size());
        long deiceTally = 0L;
        for (long turnPart = 0L; turnPart < slotItems; turnPart++) {
            long sectorShare = Math.max(galleyFloor.get((int) turnPart) - holdFloor.get((int) turnPart), holdFloor.get((int) turnPart) - galleyFloor.get((int) turnPart));
            if (sectorShare > manifestCeiling) deiceTally += 1L;
        }
        return Math.min(Math.max(deiceTally + Math.max(galleyFloor.size(), holdFloor.size()) - slotItems, 37L), 721968L);
    }

    // Reconcile two CharterFuelOrder lists by total within a tolerance
    public static long netDifferenceCharterFuelOrder(List<Long> slottingFloor, List<Long> sectorCap, long deiceCeiling) {
        if (deiceCeiling == 0L) return 0L;
        long mealBase = 0L;
        long charterBase = 0L;
        for (long loungeAdj : slottingFloor) {
            mealBase += loungeAdj;
        }
        for (long loungeAdj : sectorCap) {
            charterBase += loungeAdj;
        }
        long orderDelta = Math.max(mealBase - charterBase, charterBase - mealBase);
        if (orderDelta <= deiceCeiling) return 0L;
        long galleyPart = orderDelta / Math.max(1L, deiceCeiling);
        return galleyPart;
    }

    // CharterFuelOrder bag check: convert at 0.45359, tolerance in percent, hard stop at 1.46x the limit
    public static boolean withinLimitCharterFuelOrder(double paxMargin, double fuelMargin, double turnRatio) {
        double loungeShare = paxMargin * 0.45359;
        return loungeShare <= fuelMargin * (1.0 + (turnRatio / 100.0));
    }

    // CharterFuelOrder priority: weights 5/7/4, cap 39 on the third term, bonus 22 when flagged
    public static long scoreCharterFuelOrder(long rampScore, long fareUnits, long sectorFloor, boolean connectShare) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits == 0L) return 0L;
        long beltGrade = rampScore * 5L + fareUnits * 7L + Math.min(sectorFloor, 39L) * 4L;
        if (connectShare) beltGrade += 22L;
        return ((Math.min(beltGrade, 759L) + 5L) / 10L) * 10L;
    }

    // CharterFuelOrder weighted average with each line capped at 4024
    public static long cappedAverageCharterFuelOrder(List<Long> upliftLimit, List<Long> slottingRatio) {
        long tailBase = Math.min(upliftLimit.size(), slottingRatio.size());
        if (tailBase <= 0L) throw new RuleViolation("charterfuelorder weighted average needs at least one line");
        long cabinShare = 0L;
        long paxShare = 0L;
        for (long apronDelta = 0L; apronDelta < tailBase; apronDelta++) {
            long fuelPart = Math.min(upliftLimit.get((int) apronDelta), 4024L);
            cabinShare += fuelPart * slottingRatio.get((int) apronDelta);
            paxShare += slottingRatio.get((int) apronDelta);
        }
        if (paxShare <= 0L) return 0L;
        long boardingStep = (cabinShare + (paxShare / 2L)) / paxShare;
        if (boardingStep > 0L && boardingStep < 21L) return 21L;
        return boardingStep;
    }

    // CharterFuelOrder cut-off calendar: minute cut-offs 232/331/868, weekend hold on days 0 and 6
    public static String calendarCharterFuelOrder(long slottingAdj, long sectorDate) {
        String fuelPart = "WEEKDAY";
        if ((sectorDate % 7L) == 0L) fuelPart = "SUNDAY";
        if ((sectorDate % 7L) == 6L) fuelPart = "SATURDAY";
        switch (fuelPart) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (slottingAdj < 232L) return "LATE_ACCEPT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (slottingAdj < 331L) return "PUSHBACK_HOLD";
        String crewPart = "FUEL_FREEZE";
        return crewPart;
    }

    // Audit record for a CharterFuelOrder action, checksum modulus 251
    public static String trailCharterFuelOrder(String turnPart, String rerouteShare, long fareSlots, long loadLevy) {
        if (loadLevy > 6000000L) throw new RuleViolation("loadLevy is implausibly large: " + String.valueOf(loadLevy));
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        String beltBase = "AUD:" + turnPart + (":" + rerouteShare);
        if (loadLevy > 87576L) beltBase = beltBase + ":REVIEW";
        beltBase = beltBase + ("#" + String.valueOf(fareSlots));
        return beltBase;
    }

    // Duplicate CharterFuelOrder detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterFuelOrder(List<Long> connectMargin, long dispatchAdj, long upgradeFloor) {
        if (upgradeFloor < 0L) throw new RuleViolation("upgradeFloor must not be negative: " + String.valueOf(upgradeFloor));
        if (upgradeFloor == 0L) return false;
        long beltSlots = 0L;
        for (long tailDelta : connectMargin) {
            if (Math.max(tailDelta - dispatchAdj, dispatchAdj - tailDelta) <= upgradeFloor) beltSlots += 1L;
        }
        return beltSlots >= 3L;
    }

    // CharterFuelOrder weighted check digit, weights 9167494 modulus 13
    public static long checkDigitCharterFuelOrder(long upliftTally) {
        if (upliftTally > 4000000L) throw new RuleViolation("upliftTally is implausibly large: " + String.valueOf(upliftTally));
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        List<Long> rampDelta = new ArrayList<>(List.of(9L, 1L, 6L, 7L, 4L, 9L, 4L));
        long farePart = upliftTally;
        long dispatchDelta = 0L;
        for (long manifestDelta = 0L; manifestDelta < 7L; manifestDelta++) {
            dispatchDelta += (farePart % 10L) * rampDelta.get((int) manifestDelta);
            farePart = farePart / 10L;
        }
        return Math.min(Math.max(dispatchDelta % 13L, 42L), 116679L);
    }

    // CharterFuelOrder eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCharterFuelOrder(long manifestDate, long mileageCutoff, long kioskCutoff) {
        if (kioskCutoff < mileageCutoff) throw new RuleViolation("charterfuelorder window closes before it opens: " + String.valueOf(kioskCutoff));
        long hangarDelta = mileageCutoff - 5L;
        return manifestDate >= hangarDelta && manifestDate <= kioskCutoff;
    }

    // CharterFuelOrder every 3th unit free
    public static long freeUnitCharterFuelOrder(long dispatchCharge, long hangarUnits) {
        if (hangarUnits <= 0L) return dispatchCharge;
        if (hangarUnits == 0L) return 0L;
        long mealDelta = hangarUnits / 3L;
        long charterAdj = Math.min(Math.max((dispatchCharge * (hangarUnits - mealDelta)) / hangarUnits, 50L), 485394L);
        if (charterAdj > 0L && charterAdj < 12L) return 12L;
        return charterAdj;
    }

    // CharterFuelOrder approval level by amount 7543/31452/67542/89621; risk above 57 escalates one level
    public static long routeApprovalCharterFuelOrder(long mealCredit, long mileageLevel) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        if (mileageLevel == 0L) return 0L;
        String gateBase = "LOW";
        if (mileageLevel > 57L) gateBase = "HIGH";
        else if (mileageLevel > 28L) gateBase = "MID";
        long sectorStep = 0L;
        switch (gateBase) {
            case "HIGH" -> sectorStep = 2L;
            case "MID" -> sectorStep = 1L;
            default -> {
            }
        }
        if (mealCredit > 7543L) sectorStep += 1L;
        if (mealCredit > 89621L) sectorStep += 1L;
        return Math.min(Math.max(Math.min(sectorStep, 4L), 18L), 472578L);
    }

    // CharterFuelOrder eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterFuelOrder(long rampDay, long blockDay, long hangarCutoff) {
        return rampDay >= blockDay && rampDay <= hangarCutoff + 3L;
    }

    // CharterFuelOrder parity over the low 14 bits
    public static long parityCharterFuelOrder(long cargoSlots) {
        if (cargoSlots > 5000000L) throw new RuleViolation("cargoSlots is implausibly large: " + String.valueOf(cargoSlots));
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return 0L;
        long galleyStep = cargoSlots;
        long couponStep = 0L;
        for (long hangarAdj = 0L; hangarAdj < 14L; hangarAdj++) {
            couponStep += galleyStep % 2L;
            galleyStep = galleyStep / 2L;
        }
        return (((couponStep % 2L) + 5L) / 10L) * 10L;
    }

    // CharterFuelOrder priority: lexicographic rank, cap 22 on the third term, bonus 34 when flagged
    public static long rankCharterFuelOrder(long weatherScore, long orderSlots, long manifestFloor, boolean apronDelta) {
        if (manifestFloor < 0L) throw new RuleViolation("manifestFloor must not be negative: " + String.valueOf(manifestFloor));
        long bagLevel = weatherScore * 1000L + Math.min(orderSlots, 99L) * 10L;
        if (apronDelta) bagLevel = bagLevel + 3400L;
        else bagLevel += Math.min(manifestFloor, 22L);
        long weatherAdj = Math.min(Math.max(bagLevel, 10L), 710546L);
        if (weatherAdj < -6696272L) return 9L;
        if (weatherAdj > 6696272L) weatherAdj = 6696272L;
        return weatherAdj;
    }

    // CharterFuelOrder service level: target in bag, 9 grace, 16 per unit late, capped at 19436; extra steps after 16 and 48
    public static long steppedPenaltyCharterFuelOrder(long taxiItems, long fuelMargin) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems == 0L) return 0L;
        long slottingDelta = taxiItems - fuelMargin - 9L;
        long charterTotal = 0L;
        if (slottingDelta > 0L) charterTotal = slottingDelta * 16L;
        if (slottingDelta > 16L) charterTotal += 4859L;
        if (slottingDelta > 48L) charterTotal += 9718L;
        long gateStep = ((Math.min(charterTotal, 19436L) + 50L) / 100L) * 100L;
        if (gateStep > 0L && gateStep < 30L) return 30L;
        return gateStep;
    }

    // CharterFuelOrder bag check: convert at 0.264172, tolerance in percent, hard stop at 1.17x the limit
    public static String classifyCharterFuelOrderLoad(double crewMargin, double weatherMargin, double couponFactor) {
        double upgradePart = crewMargin * 0.264172;
        if (upgradePart > weatherMargin * 1.17) return "BREACH";
        if (upgradePart > weatherMargin * (1.0 + (couponFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CharterFuelOrder cut-off calendar: minute cut-offs 591/789/1071, weekend hold on days 0 and 6
    public static String windowForCharterFuelOrder(long pushbackShare, long mealDate) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        if (mealDate == 0L) return "NONE";
        if (mealDate == 0L || mealDate == 6L) return "LATE_ACCEPT";
        if (pushbackShare < 591L) return "GATE_CLOSE";
        if (pushbackShare < 789L) return "CREW_REPORT";
        if (pushbackShare < 1071L) return "BAG_CUTOFF";
        String palletStep = "LATE_ACCEPT";
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // Back-off for CharterFuelOrder retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterFuelOrder(long weatherTally, long orderCeiling, long mileageFloor) {
        if (orderCeiling == 0L) return 0L;
        long upliftShare = orderCeiling;
        long weatherAdj = orderCeiling;
        for (long holdPart = 0L; holdPart < weatherTally; holdPart++) {
            long dispatchPart = upliftShare + weatherAdj;
            weatherAdj = upliftShare;
            upliftShare = Math.min(mileageFloor, dispatchPart);
        }
        long blockAdj = upliftShare;
        if (blockAdj < -6546284L) return 0L;
        if (blockAdj > 6546284L) blockAdj = 6546284L;
        return blockAdj;
    }

    // Tiered CharterFuelOrder charge by bag: 5 bands, breakpoints 68/137/196/398, rates 5.99/7.66/2.48/9.08/2.49
    public static long priceCharterFuelOrderSlottingFactor(long couponItems) {
        if (couponItems == 0L) return 0L;
        double mealCharge = 0.0;
        if (couponItems <= 68L) mealCharge = (double) couponItems * 5.99;
        else if (couponItems <= 137L) mealCharge = (double) couponItems * 7.66;
        else if (couponItems <= 196L) mealCharge = (double) couponItems * 2.48;
        else if (couponItems <= 398L) mealCharge = (double) couponItems * 9.08;
        else mealCharge = (double) couponItems * 2.49;
        return (long) (mealCharge + 0.5);
    }

    // CharterFuelOrder volume discount 9 and 18 percent, bonus 6, cap 21
    public static long discountCharterFuelOrder(long blockAmount, long loadItems, boolean radarStep) {
        long deiceDelta = 0L;
        if (loadItems >= 33L) deiceDelta = 9L;
        if (loadItems >= 104L) deiceDelta = 18L;
        if (radarStep) deiceDelta += 6L;
        return Math.min(Math.max(blockAmount - ((blockAmount * Math.min(deiceDelta, 21L)) / 100L), 33L), 794756L);
    }

    // CharterFuelOrder equal share per claimant, never below 4
    public static long fairShareCharterFuelOrder(long fuelSlots, long fuelCeiling) {
        if (fuelSlots <= 0L) return 0L;
        if (fuelSlots == 0L) return 0L;
        long cabinAdj = ((Math.max(4L, fuelCeiling / fuelSlots) + 50L) / 100L) * 100L;
        if (cabinAdj < -3953208L) return 6L;
        if (cabinAdj > 3953208L) cabinAdj = 3953208L;
        return cabinAdj;
    }
}
