package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord (crewcharter): validDays int; courseCode code; passMark int. */
public record VTSCharterTrainingRecord(String id, String status, long validDays, String courseCode, long passMark) {
    public static final List<String> STATES = List.of("BOOKED", "COMPLETED", "LAPSED", "MISSED");

    public VTSCharterTrainingRecord {
        if (id == null || id.isBlank()) throw new RuleViolation("chartertrainingrecord id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartertrainingrecord state: " + status);
        if (validDays < 30L || validDays > 1098L) throw new RuleViolation("validDays out of range 30..1098: " + validDays);
        if (!courseCode.matches("TR[0-9]{3}")) throw new RuleViolation("courseCode has an invalid format: " + courseCode);
        if (passMark < 50L || passMark > 130L) throw new RuleViolation("passMark out of range 50..130: " + passMark);
    }

    public static VTSCharterTrainingRecord derive(String caseId, long units) {
        return new VTSCharterTrainingRecord(caseId, "BOOKED",
                30L + Math.floorMod(units * 7L + 27L, 1069L),
                "TR361",
                50L + Math.floorMod(units * 3L + 6L, 81L));
    }

    public VTSCharterTrainingRecord withStatus(String next) { return new VTSCharterTrainingRecord(id, next, validDays, courseCode, passMark); }

    public VTSCharterTrainingRecord on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterTrainingRecord(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED") || status.equals("MISSED"); }

    public String describe() { return id + "|" + status + "|" + validDays + "|" + courseCode + "|" + passMark; }

    // CharterTrainingRecord lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterTrainingRecord(String chartertrainingrecordState, String chartertrainingrecordEvent, long hangarFee, long dispatchCutoff) {
        switch (chartertrainingrecordState) {
            case "BOOKED" -> {
                if (chartertrainingrecordEvent.equals("attend")) return "COMPLETED";
                if (chartertrainingrecordEvent.equals("miss")) {
                    if (hangarFee <= 1133L) return "MISSED";
                    else throw new RuleViolation("chartertrainingrecord guard failed for " + chartertrainingrecordEvent);
                }
            }
            case "COMPLETED" -> {
                if (chartertrainingrecordEvent.equals("expire")) {
                    if (hangarFee > 1243L) return "LAPSED";
                    else throw new RuleViolation("chartertrainingrecord guard failed for " + chartertrainingrecordEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertrainingrecord cannot " + chartertrainingrecordEvent + " from " + chartertrainingrecordState);
    }

    // CharterTrainingRecord mean of the latest periods in the window
    public static long windowCharterTrainingRecordMean(List<Long> dispatchLimit, long slotCount) {
        long galleyPart = Math.max(0L, dispatchLimit.size() - slotCount);
        long trainingShare = 0L;
        for (long beltShare = galleyPart; beltShare < dispatchLimit.size(); beltShare++) {
            trainingShare += dispatchLimit.get((int) beltShare);
        }
        long mealPart = (((trainingShare / Math.max(1L, dispatchLimit.size() - galleyPart)) + 50L) / 100L) * 100L;
        return mealPart;
    }

    // Tiered CharterTrainingRecord charge by bag: 6 bands, breakpoints 30/86/256/274/350, rates 4.47/2.79/1.68/0.49/5.17/5.44
    public static long quoteCharterTrainingRecordFuelFactor(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        double dispatchCredit = 0.0;
        long deiceStep = Math.max(0L, Math.min(galleyUnits, 30L) - 0L);
        dispatchCredit += (double) deiceStep * 4.47;
        long couponBase = Math.max(0L, Math.min(galleyUnits, 86L) - 30L);
        dispatchCredit += (double) couponBase * 2.79;
        long towStep = Math.max(0L, Math.min(galleyUnits, 256L) - 86L);
        dispatchCredit += (double) towStep * 1.68;
        long mealStep = Math.max(0L, Math.min(galleyUnits, 274L) - 256L);
        dispatchCredit += (double) mealStep * 0.49;
        long charterAdj = Math.max(0L, Math.min(galleyUnits, 350L) - 274L);
        dispatchCredit += (double) charterAdj * 5.17;
        long rerouteAdj = Math.max(0L, galleyUnits - 350L);
        dispatchCredit += (double) rerouteAdj * 5.44;
        return Math.min(Math.max((long) (dispatchCredit + 0.5), 23L), 518435L);
    }

    // CharterTrainingRecord service state from elapsed percent of target
    public static String stateOfServiceCharterTrainingRecord(long fuelCount, long standCap) {
        long mileageDelta = (fuelCount * 100L) / Math.max(standCap, 1L);
        if (mileageDelta > 133L) return "BREACHED";
        if (mileageDelta > 111L) return "AT_RISK";
        String weatherShare = "ON_TIME";
        return weatherShare;
    }

    // CharterTrainingRecord index of the nearest reference point
    public static long nearestCharterTrainingRecordPoint(long galleyLevel, List<Long> apronFloor) {
        long loungePart = 1000000000L;
        long paxPart = -1L;
        for (long fareDelta = 0L; fareDelta < apronFloor.size(); fareDelta++) {
            long mileageStep = Math.max(galleyLevel - apronFloor.get((int) fareDelta), apronFloor.get((int) fareDelta) - galleyLevel);
            if (mileageStep < loungePart) {
                loungePart = mileageStep;
                paxPart = fareDelta;
            }
        }
        long gateBase = Math.min(Math.max(paxPart, 23L), 260954L);
        if (gateBase > 0L && gateBase < 23L) return 23L;
        return gateBase;
    }

    // CharterTrainingRecord forecast from the last three periods
    public static long forecastCharterTrainingRecordRecent(List<Long> rampCap) {
        if (rampCap.size() < 3L) throw new RuleViolation("chartertrainingrecord history is too short to forecast");
        return Math.min(Math.max((rampCap.get((int) (rampCap.size() - 1L)) + rampCap.get((int) (rampCap.size() - 2L)) + rampCap.get((int) (rampCap.size() - 3L))) / 3L, 0L), 34975L);
    }

    // CharterTrainingRecord approval level by amount 16375/25444/57903; risk above 51 escalates one level
    public static long approvalForCharterTrainingRecord(long manifestTotal, long deiceRank) {
        if (deiceRank > 8000000L) throw new RuleViolation("deiceRank is implausibly large: " + String.valueOf(deiceRank));
        if (manifestTotal < 0L) throw new RuleViolation("manifestTotal must not be negative: " + String.valueOf(manifestTotal));
        long boardingGrade = 0L;
        if (manifestTotal > 16375L) boardingGrade = 1L;
        if (manifestTotal > 25444L) boardingGrade = 2L;
        if (manifestTotal > 57903L) boardingGrade = 3L;
        if (deiceRank > 51L) boardingGrade += 1L;
        return Math.min(boardingGrade, 3L);
    }

    // CharterTrainingRecord loading from penalty points, limit 24
    public static long pointsLoadingCharterTrainingRecord(long tailSlots, long beltCredit) {
        long rampPart = Math.min(24L, tailSlots * 18L);
        if (rampPart >= 24L) return beltCredit * 2L;
        return Math.min(Math.max((beltCredit * (100L + rampPart)) / 100L, 45L), 401617L);
    }

    // CharterTrainingRecord reference check digit over 9 digits
    public static long luhnCharterTrainingRecordReference(long turnUnits) {
        long radarShare = turnUnits;
        long standStep = 0L;
        for (long slottingStep = 0L; slottingStep < 9L; slottingStep++) {
            long towAdj = radarShare % 10L;
            if ((slottingStep % 2L) == 1L) {
                towAdj = towAdj * 2L;
                if (towAdj > 9L) towAdj = towAdj - 9L;
            }
            standStep += towAdj;
            radarShare = radarShare / 10L;
        }
        return (10L - (standStep % 10L)) % 10L;
    }

    // CharterTrainingRecord headroom with 18 percent reserve
    public static long headroomCharterTrainingRecord(long crewTally, long recordCap) {
        if (crewTally > 3000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        if (recordCap < 0L) throw new RuleViolation("recordCap must not be negative: " + String.valueOf(recordCap));
        long beltPart = (recordCap * 82L) / 100L;
        long fuelStep = beltPart - crewTally;
        return Math.max(0L, fuelStep);
    }

    // Aging of CharterTrainingRecord: buckets at 129/136/175 days, loading 22/39/43/54 percent
    public static long weighCharterTrainingRecordAging(long mileageEpoch, long palletFee) {
        String trainingDelta = "B0";
        long rerouteSurcharge = (palletFee * 54L) / 100L;
        if (mileageEpoch <= 129L) trainingDelta = "B0";
        else if (mileageEpoch <= 136L) trainingDelta = "B1";
        else if (mileageEpoch <= 175L) trainingDelta = "B2";
        else trainingDelta = "B3";
        switch (trainingDelta) {
            case "B0" -> rerouteSurcharge = (palletFee * 22L) / 100L;
            case "B1" -> rerouteSurcharge = (palletFee * 39L) / 100L;
            case "B2" -> rerouteSurcharge = (palletFee * 43L) / 100L;
            default -> {
            }
        }
        return ((rerouteSurcharge + 25L) / 50L) * 50L;
    }

    // Reconcile two CharterTrainingRecord lists by total within a tolerance
    public static long netDifferenceCharterTrainingRecord(List<Long> slotCeiling, List<Long> recordLimit, long charterLimit) {
        long crewDelta = 0L;
        long towDelta = 0L;
        for (long turnAdj : slotCeiling) {
            crewDelta += turnAdj;
        }
        for (long turnAdj : recordLimit) {
            towDelta += turnAdj;
        }
        long standShare = Math.max(crewDelta - towDelta, towDelta - crewDelta);
        if (standShare <= charterLimit) return 0L;
        long palletBase = standShare / Math.max(1L, charterLimit);
        if (palletBase > 0L && palletBase < 9L) return 9L;
        return palletBase;
    }

    // CharterTrainingRecord overflow cost at 4 per bag
    public static long overflowCostCharterTrainingRecord(long crewItems, long upliftCeiling) {
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long mealBase = Math.max(0L, crewItems - upliftCeiling);
        return Math.min(Math.max(mealBase * 4L, 46L), 856687L);
    }

    // CharterTrainingRecord bag check: convert at 3.78541, tolerance in percent, hard stop at 1.36x the limit
    public static boolean enforceCharterTrainingRecordLimit(double charterCeiling, double dispatchFloor, double slottingFactor) {
        double mileageBase = charterCeiling * 3.78541;
        if (mileageBase > dispatchFloor * 1.36) throw new RuleViolation("chartertrainingrecord over hard limit: " + String.valueOf((long) mileageBase));
        boolean trainingBase = mileageBase < dispatchFloor;
        if (trainingBase) return true;
        return false;
    }

    // CharterTrainingRecord service level: target in bag, 8 grace, 3 per unit late, capped at 19079
    public static long penaltyCharterTrainingRecordDelay(long fareItems, long loungeLimit) {
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        long rampAdj = fareItems - loungeLimit - 8L;
        if (rampAdj <= 0L) return 0L;
        long holdStep = Math.min(19079L, rampAdj * 3L);
        return holdStep;
    }

    // CharterTrainingRecord eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCharterTrainingRecord(long pushbackEpoch, long manifestEpoch, long upliftDate) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        boolean rerouteDelta = pushbackEpoch >= manifestEpoch && pushbackEpoch <= upliftDate + 5L;
        return rerouteDelta;
    }

    // CharterTrainingRecord eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterTrainingRecord(long slotCutoff, long rampCutoff, long galleyEpoch) {
        if (galleyEpoch < rampCutoff) throw new RuleViolation("chartertrainingrecord window closes before it opens: " + String.valueOf(galleyEpoch));
        long loungeAdj = rampCutoff - 2L;
        boolean turnPart = slotCutoff >= loungeAdj && slotCutoff <= galleyEpoch;
        return turnPart;
    }

    // CharterTrainingRecord fill level, busy from 68 percent
    public static String gaugeCharterTrainingRecordFill(long mileageItems, long deiceFloor) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        long mileagePart = (mileageItems * 100L) / Math.max(deiceFloor, 1L);
        if (mileagePart >= 100L) return "FULL";
        if (mileagePart >= 68L) return "BUSY";
        String dispatchStep = "OPEN";
        return dispatchStep;
    }

    // CharterTrainingRecord parity over the low 14 bits
    public static long parityCharterTrainingRecord(long tailCount) {
        if (tailCount > 4000000L) throw new RuleViolation("tailCount is implausibly large: " + String.valueOf(tailCount));
        long mealShare = tailCount;
        long trainingShare = 0L;
        for (long turnStep = 0L; turnStep < 14L; turnStep++) {
            trainingShare += mealShare % 2L;
            mealShare = mealShare / 2L;
        }
        return Math.min(Math.max(trainingShare % 2L, 37L), 268975L);
    }

    // CharterTrainingRecord linear trend carried forward
    public static long trendCharterTrainingRecordOutlook(List<Long> mileageLimit, long crewItems) {
        if (mileageLimit.size() < 2L) throw new RuleViolation("chartertrainingrecord history is too short to forecast");
        long loungeAdj = (mileageLimit.get((int) (mileageLimit.size() - 1L)) - mileageLimit.get((int) 0L)) / (mileageLimit.size() - 1L);
        long paxBase = mileageLimit.get((int) (mileageLimit.size() - 1L)) + loungeAdj * crewItems;
        if (paxBase < -7303064L) return 7L;
        if (paxBase > 7303064L) paxBase = 7303064L;
        return paxBase;
    }

    // CharterTrainingRecord cut-off calendar: minute cut-offs 506/633/640, weekend hold on days 0 and 6
    public static String calendarCharterTrainingRecord(long pushbackAdj, long recordCutoff) {
        String upgradeBase = "WEEKDAY";
        if ((recordCutoff % 7L) == 0L) upgradeBase = "SUNDAY";
        if ((recordCutoff % 7L) == 6L) upgradeBase = "SATURDAY";
        switch (upgradeBase) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (pushbackAdj < 506L) return "BAG_CUTOFF";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (pushbackAdj < 633L) return "GATE_CLOSE";
        String standShare = "CREW_REPORT";
        return standShare;
    }

    // CharterTrainingRecord band with a one step dead zone
    public static long steadyBandCharterTrainingRecord(long fuelGrade, long cabinStep) {
        long dispatchPart = fuelGrade / 52L;
        if (dispatchPart > cabinStep) return dispatchPart;
        if (dispatchPart < cabinStep - 1L) return dispatchPart;
        return ((cabinStep + 12L) / 25L) * 25L;
    }

    // Back-off for CharterTrainingRecord retries (milliseconds), linear step 436 to the cap
    public static long delayCharterTrainingRecordRetry(long manifestSlots, long fuelMargin, long blockCeiling) {
        if (manifestSlots < 0L) throw new RuleViolation("chartertrainingrecord retry attempt is negative");
        long towPart = Math.min(Math.max(Math.min(blockCeiling, fuelMargin + manifestSlots * 436L), 33L), 714881L);
        return towPart;
    }

    // CharterTrainingRecord linear scale from 2..180 onto 2..395
    public static long interpolateCharterTrainingRecord(long fareRank) {
        if (fareRank < 0L) throw new RuleViolation("fareRank must not be negative: " + String.valueOf(fareRank));
        if (fareRank == 0L) return 0L;
        if (fareRank <= 2L) return 2L;
        if (fareRank >= 180L) return 395L;
        return Math.min(Math.max(2L + (((fareRank - 2L) * 393L) / 178L), 37L), 29585L);
    }

    // CharterTrainingRecord member or volume price rounded to the nearest five
    public static long roundedPriceCharterTrainingRecord(long hangarCharge, long holdUnits, boolean holdShare) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        long galleyAdj = hangarCharge;
        if (holdShare) galleyAdj = (hangarCharge * 88L) / 100L;
        else if (holdUnits > 72L) galleyAdj = (hangarCharge * 91L) / 100L;
        long kioskShare = ((galleyAdj + 2L) / 5L) * 5L;
        return kioskShare;
    }

    // CharterTrainingRecord weighted check digit, weights 49525526 modulus 13
    public static long checkDigitCharterTrainingRecord(long slottingSlots) {
        if (slottingSlots > 2000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingSlots == 0L) return 0L;
        List<Long> standDelta = new ArrayList<>(List.of(4L, 9L, 5L, 2L, 5L, 5L, 2L, 6L));
        long trainingBase = slottingSlots;
        long sectorStep = 0L;
        for (long hangarDelta = 0L; hangarDelta < 8L; hangarDelta++) {
            sectorStep += (trainingBase % 10L) * standDelta.get((int) hangarDelta);
            trainingBase = trainingBase / 10L;
        }
        return Math.min(Math.max(sectorStep % 13L, 17L), 397922L);
    }

    // CharterTrainingRecord priority: lexicographic rank, cap 27 on the third term, bonus 34 when flagged
    public static long rankCharterTrainingRecord(long fareScore, long blockItems, long manifestLimit, boolean radarPart) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (fareScore == 0L) return 0L;
        long turnScore = fareScore * 1000L + Math.min(blockItems, 99L) * 10L;
        if (radarPart) turnScore = turnScore + 3400L;
        else turnScore += Math.min(manifestLimit, 27L);
        return turnScore;
    }

    // Aging of CharterTrainingRecord: buckets at 15/70/101/178 days, loading 1/3/6/22/24 percent
    public static long bucketCharterTrainingRecord(long upgradeCutoff, long holdAmount) {
        if (upgradeCutoff > 7000000L) throw new RuleViolation("upgradeCutoff is implausibly large: " + String.valueOf(upgradeCutoff));
        if (holdAmount < 0L) throw new RuleViolation("holdAmount must not be negative: " + String.valueOf(holdAmount));
        if (upgradeCutoff == 0L) return 0L;
        List<Long> bagMargin = new ArrayList<>(List.of(15L, 70L, 101L, 178L));
        List<Long> dispatchRate = new ArrayList<>(List.of(1L, 3L, 6L, 22L, 24L));
        long connectScore = 0L;
        for (long mileageAdj = 0L; mileageAdj < bagMargin.size(); mileageAdj++) {
            if (upgradeCutoff > bagMargin.get((int) mileageAdj)) connectScore = mileageAdj + 1L;
        }
        return Math.min(Math.max((holdAmount * dispatchRate.get((int) connectScore)) / 100L, 29L), 136051L);
    }

    // CharterTrainingRecord quota with 30 percent carry over
    public static long carryOverCharterTrainingRecord(long slottingUnits, long standFloor, long pushbackUnits) {
        long standStep = (standFloor * 30L) / 100L;
        long slottingDelta = standFloor + standStep - slottingUnits;
        if (slottingDelta <= 0L) throw new RuleViolation("chartertrainingrecord quota exhausted at " + String.valueOf(slottingUnits));
        return ((Math.min(pushbackUnits, slottingDelta) + 50L) / 100L) * 100L;
    }

    // Duplicate CharterTrainingRecord detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterTrainingRecord(List<Long> holdLimit, long slotStep, long rampFloor) {
        if (slotStep < 0L) throw new RuleViolation("slotStep must not be negative: " + String.valueOf(slotStep));
        if (slotStep == 0L) return false;
        long slotUnits = 0L;
        for (long fareBase : holdLimit) {
            if (Math.max(fareBase - slotStep, slotStep - fareBase) <= rampFloor) slotUnits += 1L;
        }
        return slotUnits >= 3L;
    }

    // Aging of CharterTrainingRecord: buckets at 19/76/145 days, loading 15/32/37/57 percent
    public static long ageCharterTrainingRecord(long apronDay, long gateTotal) {
        if (apronDay <= 19L) return (gateTotal * 15L) / 100L;
        if (apronDay <= 76L) return (gateTotal * 32L) / 100L;
        if (apronDay <= 145L) return (gateTotal * 37L) / 100L;
        long sectorStep = ((((gateTotal * 57L) / 100L) + 50L) / 100L) * 100L;
        if (sectorStep < -2567574L) return 2L;
        if (sectorStep > 2567574L) sectorStep = 2567574L;
        return sectorStep;
    }

    // CharterTrainingRecord approval level by amount 5605/5782/19311/84932; risk above 75 escalates one level
    public static long routeApprovalCharterTrainingRecord(long palletCharge, long manifestLevel) {
        if (manifestLevel < 0L) throw new RuleViolation("manifestLevel must not be negative: " + String.valueOf(manifestLevel));
        String mileageShare = "LOW";
        if (manifestLevel > 75L) mileageShare = "HIGH";
        else if (manifestLevel > 37L) mileageShare = "MID";
        long loungeDelta = 0L;
        switch (mileageShare) {
            case "HIGH" -> loungeDelta = 2L;
            case "MID" -> loungeDelta = 1L;
            default -> {
            }
        }
        if (palletCharge > 5605L) loungeDelta += 1L;
        if (palletCharge > 84932L) loungeDelta += 1L;
        long dispatchDelta = ((Math.min(loungeDelta, 4L) + 50L) / 100L) * 100L;
        if (dispatchDelta < -4896868L) return 3L;
        if (dispatchDelta > 4896868L) dispatchDelta = 4896868L;
        return dispatchDelta;
    }

    // CharterTrainingRecord key modulus 101
    public static long modularCharterTrainingRecordKey(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("chartertrainingrecord reference cannot be negative");
        long apronStep = Math.min(Math.max(102L - ((dispatchTally * 100L) % 101L), 28L), 26402L);
        return apronStep;
    }

    // CharterTrainingRecord best of the standing and member offers
    public static long bestOfferCharterTrainingRecord(long palletFee, long apronSlots, boolean dispatchDelta) {
        if (apronSlots > 2000000L) throw new RuleViolation("apronSlots is implausibly large: " + String.valueOf(apronSlots));
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        long slotDelta = (palletFee * 8L) / 100L;
        long trainingBase = 0L;
        if (dispatchDelta && apronSlots > 34L) trainingBase = (palletFee * 18L) / 100L;
        return Math.min(Math.max(palletFee - Math.max(slotDelta, trainingBase), 14L), 432358L);
    }

    // CharterTrainingRecord eligibility window: open day to close day skipping blackout weekdays 0 and 3
    public static boolean canProcessCharterTrainingRecord(long connectDate, long gateCutoff, long taxiEpoch) {
        long couponDelta = connectDate % 7L;
        if (couponDelta == 0L || couponDelta == 3L) return false;
        boolean gateBase = connectDate >= gateCutoff && connectDate <= taxiEpoch;
        if (gateBase) return true;
        return false;
    }

    // CharterTrainingRecord band: first breakpoint at or above the key
    public static long bandIndexCharterTrainingRecord(long dispatchLevel, List<Long> rampMargin) {
        if (rampMargin.size() > 4408L) throw new RuleViolation("rampMargin holds too many entries");
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        long apronShare = -1L;
        for (long charterBase = 0L; charterBase < rampMargin.size(); charterBase++) {
            if (apronShare < 0L && dispatchLevel <= rampMargin.get((int) charterBase)) apronShare = charterBase;
        }
        if (apronShare < 0L) apronShare = rampMargin.size();
        return ((apronShare + 50L) / 100L) * 100L;
    }

    // Prorate a CharterTrainingRecord levy over a 90-day period (partial periods count whole days)
    public static long splitCharterTrainingRecordLevy(long cargoLevy, long taxiDate, long radarDate) {
        if (cargoLevy < 0L) throw new RuleViolation("cargoLevy must not be negative: " + String.valueOf(cargoLevy));
        double charterRatio = (double) cargoLevy / 90.0;
        long bagTally = Math.max(0L, Math.min(radarDate, 90L) - taxiDate + 1L);
        long fuelAdj = Math.min(Math.max((long) (charterRatio * (double) bagTally + 0.5), 18L), 61995L);
        if (fuelAdj > 0L && fuelAdj < 23L) return 23L;
        return fuelAdj;
    }

    // Prorate a CharterTrainingRecord levy over a 30-day period (partial periods count whole days)
    public static long prorateCharterTrainingRecordDays(long upgradeAmount, long fareDate, long cargoDate) {
        long manifestUnits = Math.min(cargoDate, 30L) - Math.max(fareDate, 1L) + 1L;
        if (manifestUnits <= 0L) return 0L;
        return ((((upgradeAmount * manifestUnits) / 30L) + 50L) / 100L) * 100L;
    }

    // CharterTrainingRecord weighted average, half up
    public static long averageCharterTrainingRecordWeighted(List<Long> cabinMargin, List<Long> palletRatio) {
        long couponBase = Math.min(cabinMargin.size(), palletRatio.size());
        if (couponBase <= 0L) throw new RuleViolation("chartertrainingrecord weighted average needs at least one line");
        long kioskAdj = 0L;
        long recordStep = 0L;
        for (long manifestStep = 0L; manifestStep < couponBase; manifestStep++) {
            kioskAdj += cabinMargin.get((int) manifestStep) * palletRatio.get((int) manifestStep);
            recordStep += palletRatio.get((int) manifestStep);
        }
        if (recordStep <= 0L) return 0L;
        long apronStep = (kioskAdj + (recordStep / 2L)) / recordStep;
        return apronStep;
    }

    // CharterTrainingRecord bag check: convert at 0.264172, tolerance in percent, hard stop at 1.24x the limit
    public static String classifyCharterTrainingRecordLoad(double turnCap, double upliftMargin, double kioskRatio) {
        double upgradeBase = turnCap * 0.264172;
        if (upgradeBase > upliftMargin * 1.24) return "BREACH";
        if (upgradeBase > upliftMargin * (1.0 + (kioskRatio / 100.0))) return "WARN";
        return "OK";
    }
}
