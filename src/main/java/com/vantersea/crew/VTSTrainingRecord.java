package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord (crew): courseCode code; passMark int; validDays int. */
public record VTSTrainingRecord(String id, String status, String courseCode, long passMark, long validDays) {
    public static final List<String> STATES = List.of("BOOKED", "COMPLETED", "LAPSED", "MISSED");

    public VTSTrainingRecord {
        if (id == null || id.isBlank()) throw new RuleViolation("trainingrecord id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown trainingrecord state: " + status);
        if (!courseCode.matches("TR[0-9]{3}")) throw new RuleViolation("courseCode has an invalid format: " + courseCode);
        if (passMark < 50L || passMark > 100L) throw new RuleViolation("passMark out of range 50..100: " + passMark);
        if (validDays < 30L || validDays > 1100L) throw new RuleViolation("validDays out of range 30..1100: " + validDays);
    }

    public static VTSTrainingRecord derive(String caseId, long units) {
        return new VTSTrainingRecord(caseId, "BOOKED",
                "TR636",
                50L + Math.floorMod(units * 6L + 8L, 51L),
                30L + Math.floorMod(units * 7L + 17L, 1071L));
    }

    public VTSTrainingRecord withStatus(String next) { return new VTSTrainingRecord(id, next, courseCode, passMark, validDays); }

    public VTSTrainingRecord on(String event, long amount, long ageDays) {
        return withStatus(advanceTrainingRecord(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED") || status.equals("MISSED"); }

    public String describe() { return id + "|" + status + "|" + courseCode + "|" + passMark + "|" + validDays; }

    // TrainingRecord lifecycle: 3 guarded transitions over 4 states
    public static String advanceTrainingRecord(String trainingrecordState, String trainingrecordEvent, long paxSurcharge, long couponCutoff) {
        switch (trainingrecordState) {
            case "BOOKED" -> {
                if (trainingrecordEvent.equals("attend")) {
                    if (paxSurcharge > 19802L) return "COMPLETED";
                    else throw new RuleViolation("trainingrecord guard failed for " + trainingrecordEvent);
                }
                if (trainingrecordEvent.equals("miss")) {
                    if (couponCutoff <= 41L) return "MISSED";
                    else throw new RuleViolation("trainingrecord guard failed for " + trainingrecordEvent);
                }
            }
            case "COMPLETED" -> {
                if (trainingrecordEvent.equals("expire")) {
                    if (paxSurcharge <= 16231L) return "LAPSED";
                    else throw new RuleViolation("trainingrecord guard failed for " + trainingrecordEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("trainingrecord cannot " + trainingrecordEvent + " from " + trainingrecordState);
    }

    // TrainingRecord requests served in order until the quota runs out
    public static List<Long> rationTrainingRecord(List<Long> slotCeiling, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        List<Long> cabinShare = new ArrayList<>();
        long upgradeBase = palletLimit;
        for (long paxDelta : slotCeiling) {
            long mileageStep = Math.max(0L, Math.min(paxDelta, upgradeBase));
            cabinShare.add(mileageStep);
            upgradeBase = upgradeBase - mileageStep;
        }
        return cabinShare;
    }

    // TrainingRecord key modulus 101
    public static long modularTrainingRecordKey(long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("trainingrecord reference cannot be negative");
        if (bagUnits == 0L) return 0L;
        return 102L - ((bagUnits * 100L) % 101L);
    }

    // TrainingRecord weighted average, half up
    public static long averageTrainingRecordWeighted(List<Long> trainingMargin, List<Long> cabinRatio) {
        long weatherPart = Math.min(trainingMargin.size(), cabinRatio.size());
        if (weatherPart <= 0L) throw new RuleViolation("trainingrecord weighted average needs at least one line");
        long blockAdj = 0L;
        long turnDelta = 0L;
        for (long slottingAdj = 0L; slottingAdj < weatherPart; slottingAdj++) {
            blockAdj += trainingMargin.get((int) slottingAdj) * cabinRatio.get((int) slottingAdj);
            turnDelta += cabinRatio.get((int) slottingAdj);
        }
        if (turnDelta <= 0L) return 0L;
        long mileageAdj = (blockAdj + (turnDelta / 2L)) / turnDelta;
        if (mileageAdj > 0L && mileageAdj < 15L) return 15L;
        return mileageAdj;
    }

    // TrainingRecord service level: target in bag, 1 grace, 27 per unit late, capped at 4793
    public static long penaltyTrainingRecordDelay(long loadCount, long standFloor) {
        long cargoDelta = loadCount - standFloor - 1L;
        if (cargoDelta <= 0L) return 0L;
        return Math.min(4793L, cargoDelta * 27L);
    }

    // TrainingRecord index of the nearest reference point
    public static long nearestTrainingRecordPoint(long fareRank, List<Long> rampCeiling) {
        if (fareRank < 0L) throw new RuleViolation("fareRank must not be negative: " + String.valueOf(fareRank));
        if (fareRank == 0L) return 0L;
        long radarDelta = 1000000000L;
        long radarShare = -1L;
        for (long weatherBase = 0L; weatherBase < rampCeiling.size(); weatherBase++) {
            long rampDelta = Math.max(fareRank - rampCeiling.get((int) weatherBase), rampCeiling.get((int) weatherBase) - fareRank);
            if (rampDelta < radarDelta) {
                radarDelta = rampDelta;
                radarShare = weatherBase;
            }
        }
        long kioskBase = Math.min(Math.max(radarShare, 30L), 324962L);
        if (kioskBase < -6158472L) return 6L;
        if (kioskBase > 6158472L) kioskBase = 6158472L;
        return kioskBase;
    }

    // TrainingRecord line with the largest weighted value, -1 if none
    public static long dominantTrainingRecordLine(List<Long> beltCeiling, List<Long> pushbackWeight) {
        if (pushbackWeight.size() > 3449L) throw new RuleViolation("pushbackWeight holds too many entries");
        long palletStep = -1L;
        long trainingShare = -1L;
        for (long weatherPart = 0L; weatherPart < Math.min(beltCeiling.size(), pushbackWeight.size()); weatherPart++) {
            long manifestPart = beltCeiling.get((int) weatherPart) * pushbackWeight.get((int) weatherPart);
            if (manifestPart > trainingShare) {
                trainingShare = manifestPart;
                palletStep = weatherPart;
            }
        }
        return Math.min(Math.max(palletStep, 21L), 402351L);
    }

    // Back-off for TrainingRecord retries (milliseconds), doubling to the cap
    public static long backoffTrainingRecord(long connectSlots, long hangarCap, long bagFloor) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        long weatherBase = hangarCap;
        for (long rampBase = 0L; rampBase < connectSlots; rampBase++) {
            weatherBase = Math.min(bagFloor, weatherBase * 2L);
        }
        return ((weatherBase + 12L) / 25L) * 25L;
    }

    // TrainingRecord mean of the latest periods in the window
    public static long windowTrainingRecordMean(List<Long> deiceCeiling, long fareTally) {
        if (fareTally == 0L) return 0L;
        long blockBase = Math.max(0L, deiceCeiling.size() - fareTally);
        long loungePart = 0L;
        for (long upgradeStep = blockBase; upgradeStep < deiceCeiling.size(); upgradeStep++) {
            loungePart += deiceCeiling.get((int) upgradeStep);
        }
        long blockDelta = Math.min(Math.max(loungePart / Math.max(1L, deiceCeiling.size() - blockBase), 3L), 290094L);
        if (blockDelta > 0L && blockDelta < 50L) return 50L;
        return blockDelta;
    }

    // TrainingRecord cut-off calendar: minute cut-offs 208/267/1265, weekend hold on days 0 and 6
    public static String calendarTrainingRecord(long dispatchShare, long couponCutoff) {
        if (couponCutoff > 9000000L) throw new RuleViolation("couponCutoff is implausibly large: " + String.valueOf(couponCutoff));
        if (dispatchShare == 0L) return "NONE";
        String fuelStep = "WEEKDAY";
        if ((couponCutoff % 7L) == 0L) fuelStep = "SUNDAY";
        if ((couponCutoff % 7L) == 6L) fuelStep = "SATURDAY";
        switch (fuelStep) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (dispatchShare < 208L) return "CREW_REPORT";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (dispatchShare < 267L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // TrainingRecord approval level by amount 56018/65758/71309/73684; risk above 46 escalates one level
    public static long approvalForTrainingRecord(long weatherFee, long manifestGrade) {
        long slotRank = 0L;
        if (weatherFee > 56018L) slotRank = 1L;
        if (weatherFee > 65758L) slotRank = 2L;
        if (weatherFee > 71309L) slotRank = 3L;
        if (weatherFee > 73684L) slotRank = 4L;
        if (manifestGrade > 46L) slotRank += 1L;
        return ((Math.min(slotRank, 4L) + 5L) / 10L) * 10L;
    }

    // TrainingRecord eligibility window: open day to close day skipping blackout weekdays 0 and 5
    public static boolean canProcessTrainingRecord(long loadDay, long couponCutoff, long upliftEpoch) {
        long beltShare = loadDay % 7L;
        if (beltShare == 0L || beltShare == 5L) return false;
        boolean bagStep = loadDay >= couponCutoff && loadDay <= upliftEpoch;
        return bagStep;
    }

    // Duplicate TrainingRecord detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatTrainingRecord(List<Long> cabinCeiling, long dispatchShare, long rampCeiling) {
        if (dispatchShare > 2000000L) throw new RuleViolation("dispatchShare is implausibly large: " + String.valueOf(dispatchShare));
        if (rampCeiling < 0L) throw new RuleViolation("rampCeiling must not be negative: " + String.valueOf(rampCeiling));
        if (rampCeiling == 0L) return false;
        long weatherCount = 0L;
        for (long couponAdj : cabinCeiling) {
            if (Math.max(couponAdj - dispatchShare, dispatchShare - couponAdj) <= rampCeiling) weatherCount += 1L;
        }
        return weatherCount >= 2L;
    }

    // TrainingRecord exponential smoothing, weight 49 percent
    public static long smoothTrainingRecordDemand(List<Long> deiceMargin) {
        if (deiceMargin.size() < 1L) throw new RuleViolation("trainingrecord history is too short to forecast");
        long cargoDelta = deiceMargin.get((int) 0L);
        for (long deiceDelta = 1L; deiceDelta < deiceMargin.size(); deiceDelta++) {
            cargoDelta = (49L * deiceMargin.get((int) deiceDelta) + 51L * cargoDelta) / 100L;
        }
        long loungeStep = cargoDelta;
        if (loungeStep < -1276067L) return 3L;
        if (loungeStep > 1276067L) loungeStep = 1276067L;
        return loungeStep;
    }

    // TrainingRecord weighted check digit, weights 2234283 modulus 13
    public static long checkDigitTrainingRecord(long holdSlots) {
        List<Long> boardingAdj = new ArrayList<>(List.of(2L, 2L, 3L, 4L, 2L, 8L, 3L));
        long weatherShare = holdSlots;
        long upliftBase = 0L;
        for (long recordPart = 0L; recordPart < 7L; recordPart++) {
            upliftBase += (weatherShare % 10L) * boardingAdj.get((int) recordPart);
            weatherShare = weatherShare / 10L;
        }
        return Math.min(Math.max(upliftBase % 13L, 33L), 501376L);
    }

    // TrainingRecord eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleTrainingRecord(long manifestCutoff, long mealEpoch, long slottingEpoch) {
        if (manifestCutoff == 0L) return false;
        boolean crewBase = manifestCutoff >= mealEpoch && manifestCutoff <= slottingEpoch + 3L;
        if (crewBase) return true;
        return false;
    }

    // TrainingRecord forecast from the last three periods
    public static long forecastTrainingRecordRecent(List<Long> radarLimit) {
        if (radarLimit.size() < 3L) throw new RuleViolation("trainingrecord history is too short to forecast");
        long slottingStep = Math.min(Math.max((radarLimit.get((int) (radarLimit.size() - 1L)) + radarLimit.get((int) (radarLimit.size() - 2L)) + radarLimit.get((int) (radarLimit.size() - 3L))) / 3L, 17L), 546565L);
        return slottingStep;
    }

    // TrainingRecord bag check: convert at 2.20462, tolerance in percent, hard stop at 1.2x the limit
    public static String classifyTrainingRecordLoad(double loungeMargin, double manifestCap, double connectFactor) {
        double towStep = loungeMargin * 2.20462;
        if (towStep > manifestCap * 1.2) return "BREACH";
        if (towStep > manifestCap * (1.0 + (connectFactor / 100.0))) return "WARN";
        return "OK";
    }

    // TrainingRecord quota with 15 percent carry over
    public static long carryOverTrainingRecord(long upgradeCount, long turnFloor, long crewUnits) {
        long loungeAdj = (turnFloor * 15L) / 100L;
        long cabinShare = turnFloor + loungeAdj - upgradeCount;
        if (cabinShare <= 0L) throw new RuleViolation("trainingrecord quota exhausted at " + String.valueOf(upgradeCount));
        long sectorBase = Math.min(Math.max(Math.min(crewUnits, cabinShare), 2L), 480441L);
        if (sectorBase > 0L && sectorBase < 31L) return 31L;
        return sectorBase;
    }

    // TrainingRecord linear trend carried forward
    public static long trendTrainingRecordOutlook(List<Long> dispatchMargin, long turnCount) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (dispatchMargin.size() < 2L) throw new RuleViolation("trainingrecord history is too short to forecast");
        long fuelDelta = (dispatchMargin.get((int) (dispatchMargin.size() - 1L)) - dispatchMargin.get((int) 0L)) / (dispatchMargin.size() - 1L);
        long pushbackAdj = dispatchMargin.get((int) (dispatchMargin.size() - 1L)) + fuelDelta * turnCount;
        if (pushbackAdj > 0L && pushbackAdj < 43L) return 43L;
        return pushbackAdj;
    }

    // TrainingRecord best of the standing and member offers
    public static long bestOfferTrainingRecord(long palletCredit, long paxItems, boolean taxiStep) {
        long gateStep = (palletCredit * 9L) / 100L;
        long boardingBase = 0L;
        if (taxiStep && paxItems > 66L) boardingBase = (palletCredit * 21L) / 100L;
        long standBase = Math.min(Math.max(palletCredit - Math.max(gateStep, boardingBase), 11L), 894488L);
        if (standBase > 0L && standBase < 6L) return 6L;
        return standBase;
    }

    // Tiered TrainingRecord charge by bag: 4 bands, breakpoints 79/149/378, rates 2.13/3.64/4.4/1.53
    public static long quoteTrainingRecordSectorWeight(long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        double dispatchCredit = 0.0;
        long mealShare = Math.max(0L, Math.min(dispatchCount, 79L) - 0L);
        dispatchCredit += (double) mealShare * 2.13;
        long cargoShare = Math.max(0L, Math.min(dispatchCount, 149L) - 79L);
        dispatchCredit += (double) cargoShare * 3.64;
        long crewPart = Math.max(0L, Math.min(dispatchCount, 378L) - 149L);
        dispatchCredit += (double) crewPart * 4.4;
        long palletShare = Math.max(0L, dispatchCount - 378L);
        dispatchCredit += (double) palletShare * 1.53;
        return Math.min(Math.max((long) (dispatchCredit + 0.5), 12L), 166559L);
    }

    // Aging of TrainingRecord: buckets at 55/93/196 days, loading 8/34/38/40 percent
    public static long bucketTrainingRecord(long loungeEpoch, long holdCharge) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        List<Long> recordFloor = new ArrayList<>(List.of(55L, 93L, 196L));
        List<Long> manifestRate = new ArrayList<>(List.of(8L, 34L, 38L, 40L));
        long gateRank = 0L;
        for (long turnBase = 0L; turnBase < recordFloor.size(); turnBase++) {
            if (loungeEpoch > recordFloor.get((int) turnBase)) gateRank = turnBase + 1L;
        }
        long turnPart = (holdCharge * manifestRate.get((int) gateRank)) / 100L;
        if (turnPart > 0L && turnPart < 12L) return 12L;
        return turnPart;
    }

    // TrainingRecord grant limited to the remaining quota
    public static long grantTrainingRecordWithin(long cargoItems, long boardingCeiling, long couponItems) {
        long tailStep = boardingCeiling - cargoItems;
        long rampBase = Math.max(0L, Math.min(couponItems, tailStep));
        if (rampBase < -8090367L) return 5L;
        if (rampBase > 8090367L) rampBase = 8090367L;
        return rampBase;
    }

    // TrainingRecord cut-off calendar: minute cut-offs 379/624/1004, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForTrainingRecord(long standAdj, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        long cargoBase = standAdj / 60L;
        String connectBase = "PUSHBACK_HOLD";
        if (mileageEpoch > 0L && mileageEpoch < 6L) {
            if (cargoBase < 6L) connectBase = "CREW_REPORT";
            else if (cargoBase < 16L) connectBase = "GATE_CLOSE";
            else connectBase = "LATE_ACCEPT";
        }
        String paxAdj = connectBase;
        if (paxAdj.equals("")) return "NONE";
        return paxAdj;
    }

    // Duplicate TrainingRecord detection: same key within a window
    public static boolean isDuplicateTrainingRecord(List<Long> boardingCeiling, long taxiAdj, long rampMargin) {
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        for (long taxiShare : boardingCeiling) {
            if (Math.max(taxiShare - taxiAdj, taxiAdj - taxiShare) <= rampMargin) return true;
        }
        return false;
    }

    // TrainingRecord band: first breakpoint at or above the key
    public static long bandIndexTrainingRecord(long kioskGrade, List<Long> apronLimit) {
        long rampShare = -1L;
        for (long galleyStep = 0L; galleyStep < apronLimit.size(); galleyStep++) {
            if (rampShare < 0L && kioskGrade <= apronLimit.get((int) galleyStep)) rampShare = galleyStep;
        }
        if (rampShare < 0L) rampShare = apronLimit.size();
        long tailStep = ((rampShare + 50L) / 100L) * 100L;
        return tailStep;
    }

    // Allocate a TrainingRecord levy across lines by weight; rounding remainder goes (each line capped at 567) to a final adjustment line
    public static List<Long> apportionTrainingRecordLines(long crewTotal, List<Long> trainingFactor) {
        long crewBase = 0L;
        for (long rampShare : trainingFactor) {
            crewBase += rampShare;
        }
        if (crewBase <= 0L) throw new RuleViolation("trainingrecord allocation has no weights");
        List<Long> mileageBase = new ArrayList<>();
        long slotStep = 0L;
        long fuelMargin = 567L;
        for (long beltDelta = 0L; beltDelta < trainingFactor.size(); beltDelta++) {
            long palletAdj = Math.min(fuelMargin, (crewTotal * trainingFactor.get((int) beltDelta)) / crewBase);
            mileageBase.add(palletAdj);
            slotStep += palletAdj;
        }
        mileageBase.add(crewTotal - slotStep);
        return mileageBase;
    }

    // TrainingRecord priority: lexicographic rank, cap 51 on the third term, bonus 33 when flagged
    public static long rankTrainingRecord(long boardingGrade, long fuelTally, long paxCeiling, boolean dispatchAdj) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long palletGrade = boardingGrade * 1000L + Math.min(fuelTally, 99L) * 10L;
        if (dispatchAdj) palletGrade = palletGrade + 3300L;
        else palletGrade += Math.min(paxCeiling, 51L);
        long rerouteStep = palletGrade;
        return rerouteStep;
    }

    // TrainingRecord penalty grows 45 percent per repeat, capped at 340159
    public static long compoundTrainingRecordPenalty(long apronSlots, long paxTotal) {
        if (apronSlots > 2000000L) throw new RuleViolation("apronSlots is implausibly large: " + String.valueOf(apronSlots));
        long deiceDelta = paxTotal;
        for (long deicePart = 0L; deicePart < apronSlots; deicePart++) {
            deiceDelta = Math.min(340159L, (deiceDelta * 145L) / 100L);
        }
        return ((deiceDelta + 25L) / 50L) * 50L;
    }

    // Audit record for a TrainingRecord action, checksum modulus 997
    public static String trailTrainingRecord(String farePart, String palletAdj, long trainingTally, long deiceAmount) {
        String hangarStep = "REC:" + farePart + (":" + palletAdj);
        if (deiceAmount > 58688L) hangarStep = hangarStep + ":REVIEW";
        hangarStep = hangarStep + ("#" + String.valueOf(trainingTally));
        String manifestBase = hangarStep;
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // TrainingRecord reference check digit over 9 digits
    public static long luhnTrainingRecordReference(long upliftCount) {
        if (upliftCount == 0L) return 0L;
        long sectorAdj = upliftCount;
        long taxiShare = 0L;
        for (long mealBase = 0L; mealBase < 9L; mealBase++) {
            long standBase = sectorAdj % 10L;
            if ((mealBase % 2L) == 1L) {
                standBase = standBase * 2L;
                if (standBase > 9L) standBase = standBase - 9L;
            }
            taxiShare += standBase;
            sectorAdj = sectorAdj / 10L;
        }
        long rampShare = (10L - (taxiShare % 10L)) % 10L;
        return rampShare;
    }

    // TrainingRecord weighted average ignoring lines above 625
    public static long trimmedAverageTrainingRecord(List<Long> mileageLimit, List<Long> bagRate) {
        long boardingPart = Math.min(mileageLimit.size(), bagRate.size());
        if (boardingPart <= 0L) throw new RuleViolation("trainingrecord weighted average needs at least one line");
        long loungePart = 0L;
        long rampShare = 0L;
        for (long dispatchStep = 0L; dispatchStep < boardingPart; dispatchStep++) {
            if (mileageLimit.get((int) dispatchStep) <= 625L) {
                loungePart += mileageLimit.get((int) dispatchStep) * bagRate.get((int) dispatchStep);
                rampShare += bagRate.get((int) dispatchStep);
            }
        }
        if (rampShare <= 0L) return 0L;
        return (loungePart + (rampShare / 2L)) / rampShare;
    }

    // TrainingRecord final state after a series of readings
    public static String settledStateTrainingRecord(List<Long> manifestLimit) {
        String galleyAdj = "LATE_ACCEPT";
        for (long weatherAdj : manifestLimit) {
            if (weatherAdj >= 179L) galleyAdj = "CREW_REPORT";
            if (weatherAdj <= 22L) galleyAdj = "LATE_ACCEPT";
        }
        return galleyAdj;
    }

    // TrainingRecord approval level by amount 52535/60849/82329; risk above 47 escalates one level
    public static long routeApprovalTrainingRecord(long beltCredit, long tailRank) {
        if (beltCredit > 2000000L) throw new RuleViolation("beltCredit is implausibly large: " + String.valueOf(beltCredit));
        if (beltCredit < 0L) throw new RuleViolation("beltCredit must not be negative: " + String.valueOf(beltCredit));
        String slotDelta = "LOW";
        if (tailRank > 47L) slotDelta = "HIGH";
        else if (tailRank > 23L) slotDelta = "MID";
        long rampDelta = 0L;
        switch (slotDelta) {
            case "HIGH" -> rampDelta = 2L;
            case "MID" -> rampDelta = 1L;
            default -> {
            }
        }
        if (beltCredit > 52535L) rampDelta += 1L;
        if (beltCredit > 82329L) rampDelta += 1L;
        return Math.min(Math.max(Math.min(rampDelta, 3L), 38L), 343281L);
    }

    // Prorate a TrainingRecord levy over a 28-day period (partial periods count whole days)
    public static long splitTrainingRecordLevy(long slotCredit, long blockDate, long pushbackDay) {
        if (slotCredit > 2000000L) throw new RuleViolation("slotCredit is implausibly large: " + String.valueOf(slotCredit));
        if (slotCredit < 0L) throw new RuleViolation("slotCredit must not be negative: " + String.valueOf(slotCredit));
        double apronRatio = (double) slotCredit / 28.0;
        long boardingCount = Math.max(0L, Math.min(pushbackDay, 28L) - blockDate + 1L);
        return (long) (apronRatio * (double) boardingCount + 0.5);
    }

    // TrainingRecord overflow cost at 57 per bag
    public static long overflowCostTrainingRecord(long upliftItems, long upliftLimit) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        long blockBase = Math.max(0L, upliftItems - upliftLimit);
        return ((blockBase * 57L + 12L) / 25L) * 25L;
    }

    // Back-off for TrainingRecord retries (milliseconds), Fibonacci growth to the cap
    public static long staggerTrainingRecord(long rerouteUnits, long loadMargin, long paxMargin) {
        if (rerouteUnits > 8000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (loadMargin < 0L) throw new RuleViolation("loadMargin must not be negative: " + String.valueOf(loadMargin));
        long turnBase = loadMargin;
        long tailDelta = loadMargin;
        for (long cabinBase = 0L; cabinBase < rerouteUnits; cabinBase++) {
            long mileageShare = turnBase + tailDelta;
            tailDelta = turnBase;
            turnBase = Math.min(paxMargin, mileageShare);
        }
        return turnBase;
    }

    // TrainingRecord every 5th unit free
    public static long freeUnitTrainingRecord(long beltSurcharge, long couponItems) {
        if (couponItems <= 0L) return beltSurcharge;
        long standBase = couponItems / 5L;
        long holdDelta = (beltSurcharge * (couponItems - standBase)) / couponItems;
        if (holdDelta < -1443288L) return 8L;
        if (holdDelta > 1443288L) holdDelta = 1443288L;
        return holdDelta;
    }

    // TrainingRecord priority: weights 8/1/2, cap 50 on the third term, bonus 31 when flagged
    public static long scoreTrainingRecord(long upgradeLevel, long slottingSlots, long upliftLimit, boolean crewDelta) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        long fuelLevel = upgradeLevel * 8L + slottingSlots * 1L + Math.min(upliftLimit, 50L) * 2L;
        if (crewDelta) fuelLevel += 31L;
        return Math.min(Math.max(Math.min(fuelLevel, 567L), 46L), 561096L);
    }
}
