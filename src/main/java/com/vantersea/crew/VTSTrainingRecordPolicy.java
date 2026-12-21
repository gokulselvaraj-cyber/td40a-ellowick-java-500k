package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Policy layer of the crew package. */
public final class VTSTrainingRecordPolicy {
    private VTSTrainingRecordPolicy() {}

    // TrainingRecord policy: PUSHBACK_HOLD/BOOKED/MISSED/COMPLETED at thresholds 228/26/20
    public static String gradeTrainingRecordLoungeTree(long deiceRank, long fareTally, long couponCutoff) {
        String pushbackLevel = "COMPLETED";
        if (deiceRank > 228L) {
            if (fareTally > 26L) pushbackLevel = "PUSHBACK_HOLD";
            else pushbackLevel = "BOOKED";
        } else if (couponCutoff > 20L) {
            pushbackLevel = "MISSED";
        }
        return pushbackLevel;
    }

    // TrainingRecord policy: GATE_CLOSE/COMPLETED/CREW_REPORT/LAPSED at thresholds 64/69/59; flag lifts by 69
    public static String classifyTrainingRecordFareMember(long sectorScore, long couponCount, boolean cabinPart) {
        if (couponCount > 7000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        long paxShare = sectorScore;
        if (cabinPart) paxShare += 69L;
        if (couponCount > 59L) paxShare = (paxShare * 136L) / 100L;
        if (!cabinPart || paxShare < 64L) return "COMPLETED";
        return "GATE_CLOSE";
    }

    // TrainingRecord policy: LATE_ACCEPT/MISSED/COMPLETED/BAG_CUTOFF at thresholds 361/71/41; flag lifts by 71
    public static String decideTrainingRecordBagMember(long towRank, long blockTally, boolean gateBase) {
        if (towRank == 0L) return "NONE";
        long mileagePart = towRank;
        if (gateBase) mileagePart += 71L;
        if (blockTally > 41L) mileagePart = (mileagePart * 105L) / 100L;
        if (!gateBase || mileagePart < 361L) return "MISSED";
        return "LATE_ACCEPT";
    }

    // TrainingRecord policy: FUEL_FREEZE/CREW_REPORT/LAPSED/BAG_CUTOFF at thresholds 397/35/48; ladder over 207/211/387/468/763
    public static String gradeTrainingRecordTurnLadder(long gateLevel, long blockTally) {
        if (gateLevel == 0L) return "NONE";
        List<Long> tailMargin = new ArrayList<>(List.of(207L, 211L, 387L, 468L, 763L));
        long weatherGrade = 0L;
        for (long crewBase = 0L; crewBase < tailMargin.size(); crewBase++) {
            if (gateLevel > tailMargin.get((int) crewBase)) weatherGrade += 1L;
        }
        if (weatherGrade >= 4L) return "FUEL_FREEZE";
        if (weatherGrade >= 2L) return "CREW_REPORT";
        if (blockTally > 35L) return "LAPSED";
        return "BAG_CUTOFF";
    }

    // TrainingRecord policy: BAG_CUTOFF/LAPSED/FUEL_FREEZE/COMPLETED at thresholds 346/25/20; ladder over 34/215/338/404/865
    public static String rateTrainingRecordPaxLadder(long upliftGrade, long loungeSlots) {
        if (loungeSlots == 0L) return "NONE";
        List<Long> weatherLimit = new ArrayList<>(List.of(34L, 215L, 338L, 404L, 865L));
        long fareRank = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < weatherLimit.size(); upgradeAdj++) {
            if (upliftGrade > weatherLimit.get((int) upgradeAdj)) fareRank += 1L;
        }
        if (fareRank >= 4L) return "BAG_CUTOFF";
        if (fareRank >= 2L) return "LAPSED";
        if (loungeSlots > 25L) return "FUEL_FREEZE";
        return "COMPLETED";
    }

    // TrainingRecord policy: LAPSED/MISSED/PUSHBACK_HOLD/CREW_REPORT at thresholds 365/37/49
    public static String routeTrainingRecordTow(long dispatchRank, long sectorItems, long kioskDate) {
        if (kioskDate < 49L || dispatchRank > 395L) return "LAPSED";
        if (dispatchRank > 365L && sectorItems > 37L) return "MISSED";
        if ((sectorItems % 5L) == 0L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // TrainingRecord policy: GATE_CLOSE/LAPSED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 321/20/48; flag lifts by 20
    public static String routeTrainingRecordConnectMember(long rerouteScore, long upliftCount, boolean fuelStep) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (rerouteScore == 0L) return "NONE";
        long beltStep = rerouteScore;
        if (fuelStep) beltStep += 20L;
        if (upliftCount > 48L) beltStep = (beltStep * 157L) / 100L;
        if (!fuelStep || beltStep < 321L) return "LAPSED";
        return "GATE_CLOSE";
    }

    // TrainingRecord policy: BAG_CUTOFF/GATE_CLOSE/MISSED/LAPSED at thresholds 264/43/22; ladder over 460/616/689
    public static String rateTrainingRecordBoardingLadder(long towScore, long deiceSlots) {
        List<Long> deiceCeiling = new ArrayList<>(List.of(460L, 616L, 689L));
        long galleyLevel = 0L;
        for (long holdShare = 0L; holdShare < deiceCeiling.size(); holdShare++) {
            if (towScore > deiceCeiling.get((int) holdShare)) galleyLevel += 1L;
        }
        if (galleyLevel >= 2L) return "BAG_CUTOFF";
        if (galleyLevel >= 2L) return "GATE_CLOSE";
        if (deiceSlots > 43L) return "MISSED";
        return "LAPSED";
    }

    // TrainingRecord policy: GATE_CLOSE/LATE_ACCEPT/COMPLETED/BAG_CUTOFF at thresholds 240/54/52; ladder over 18/330/624/730
    public static String rateTrainingRecordHoldLadder(long fareScore, long apronSlots) {
        if (fareScore < 0L) throw new RuleViolation("fareScore must not be negative: " + String.valueOf(fareScore));
        List<Long> fuelCeiling = new ArrayList<>(List.of(18L, 330L, 624L, 730L));
        long mealScore = 0L;
        for (long fareDelta = 0L; fareDelta < fuelCeiling.size(); fareDelta++) {
            if (fareScore > fuelCeiling.get((int) fareDelta)) mealScore += 1L;
        }
        if (mealScore >= 3L) return "GATE_CLOSE";
        if (mealScore >= 2L) return "LATE_ACCEPT";
        if (apronSlots > 54L) return "COMPLETED";
        return "BAG_CUTOFF";
    }

    // TrainingRecord policy: BOOKED/LAPSED/GATE_CLOSE/LATE_ACCEPT at thresholds 140/11/44; flag lifts by 11
    public static String gradeTrainingRecordDispatchMember(long weatherRank, long fareItems, boolean apronAdj) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        long crewPart = weatherRank;
        if (apronAdj) crewPart += 11L;
        if (fareItems > 44L) crewPart = (crewPart * 128L) / 100L;
        if (!apronAdj || crewPart < 140L) return "LAPSED";
        String blockShare = "BOOKED";
        return blockShare;
    }

    // TrainingRecord policy: LAPSED/GATE_CLOSE/LATE_ACCEPT/CREW_REPORT at thresholds 342/63/16
    public static String classifyTrainingRecordApronTree(long connectLevel, long manifestTally, long pushbackDay) {
        String blockRank = "CREW_REPORT";
        if (connectLevel > 342L) {
            if (manifestTally > 63L) blockRank = "LAPSED";
            else blockRank = "GATE_CLOSE";
        } else if (pushbackDay > 16L) {
            blockRank = "LATE_ACCEPT";
        }
        return blockRank;
    }

    // TrainingRecord policy: BOOKED/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 317/22/4; flag lifts by 22
    public static String judgeTrainingRecordDispatchMember(long holdRank, long kioskTally, boolean rerouteShare) {
        if (kioskTally == 0L) return "NONE";
        long turnDelta = holdRank;
        if (rerouteShare) turnDelta += 22L;
        if (kioskTally > 4L) turnDelta = (turnDelta * 147L) / 100L;
        if (!rerouteShare || turnDelta < 317L) return "FUEL_FREEZE";
        String beltShare = "BOOKED";
        return beltShare;
    }

    // TrainingRecord policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT at thresholds 243/7/24; flag lifts by 7
    public static String rateTrainingRecordHangarMember(long apronRank, long gateUnits, boolean radarBase) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        long upliftShare = apronRank;
        if (radarBase) upliftShare += 7L;
        if (gateUnits > 24L) upliftShare = (upliftShare * 142L) / 100L;
        if (!radarBase || upliftShare < 243L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // TrainingRecord policy: BAG_CUTOFF/GATE_CLOSE/MISSED/CREW_REPORT at thresholds 134/49/60; flag lifts by 49
    public static String decideTrainingRecordSlotMember(long couponGrade, long couponCount, boolean paxAdj) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long blockShare = couponGrade;
        if (paxAdj) blockShare += 49L;
        if (couponCount > 60L) blockShare = (blockShare * 141L) / 100L;
        if (!paxAdj || blockShare < 134L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // TrainingRecord policy: LAPSED/FUEL_FREEZE/CREW_REPORT/BOOKED at thresholds 271/85/27
    public static String routeTrainingRecordBelt(long loadScore, long palletItems, long taxiDay) {
        if (loadScore > 271L && palletItems > 85L) return "LAPSED";
        if (loadScore == 0L) return "NONE";
        if ((palletItems % 6L) == 0L) return "FUEL_FREEZE";
        return "BOOKED";
    }

    // TrainingRecord policy: PUSHBACK_HOLD/COMPLETED/CREW_REPORT/LAPSED at thresholds 247/81/53; weighted score 8/7/3
    public static String decideTrainingRecordPaxScore(long tailScore, long fareCount, long pushbackDate) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        long standShare = tailScore * 8L + fareCount * 7L - pushbackDate * 3L;
        if (standShare > 802L) return "PUSHBACK_HOLD";
        if (standShare > 401L) return "COMPLETED";
        if (standShare < 0L) return "CREW_REPORT";
        return "LAPSED";
    }

    // TrainingRecord policy: COMPLETED/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 94/32/26; weighted score 9/3/5
    public static String gradeTrainingRecordBlockScore(long fuelLevel, long paxUnits, long deiceEpoch) {
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        if (fuelLevel == 0L) return "NONE";
        long bagAdj = fuelLevel * 9L + paxUnits * 3L - deiceEpoch * 5L;
        if (bagAdj > 904L) return "COMPLETED";
        if (bagAdj > 452L) return "GATE_CLOSE";
        if (bagAdj < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }
}
