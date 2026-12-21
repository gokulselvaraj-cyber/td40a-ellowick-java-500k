package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Policy layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorPolicy {
    private VTSCharterUnaccompaniedMinorPolicy() {}

    // CharterUnaccompaniedMinor policy: REGISTERED/PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT at thresholds 134/58/4; weighted score 6/6/1
    public static String routeCharterUnaccompaniedMinorLoungeScore(long slottingRank, long sectorCount, long weatherDate) {
        if (weatherDate == 0L) return "NONE";
        long crewPart = slottingRank * 6L + sectorCount * 6L - weatherDate * 1L;
        if (crewPart > 1166L) return "REGISTERED";
        if (crewPart > 583L) return "PUSHBACK_HOLD";
        if (crewPart < 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor policy: GATE_CLOSE/REGISTERED/INCARE/CREW_REPORT at thresholds 304/76/54; weighted score 5/2/3
    public static String gradeCharterUnaccompaniedMinorBeltScore(long deiceGrade, long cargoTally, long fuelEpoch) {
        if (fuelEpoch > 5000000L) throw new RuleViolation("fuelEpoch is implausibly large: " + String.valueOf(fuelEpoch));
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        long kioskShare = deiceGrade * 5L + cargoTally * 2L - fuelEpoch * 3L;
        if (kioskShare > 414L) return "GATE_CLOSE";
        if (kioskShare > 207L) return "REGISTERED";
        if (kioskShare < 0L) return "INCARE";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor policy: FUEL_FREEZE/GATE_CLOSE/INCARE/DELIVERED at thresholds 303/61/27; weighted score 3/6/3
    public static String decideCharterUnaccompaniedMinorApronScore(long crewLevel, long towUnits, long taxiEpoch) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (towUnits == 0L) return "NONE";
        long hangarPart = crewLevel * 3L + towUnits * 6L - taxiEpoch * 3L;
        if (hangarPart > 1592L) return "FUEL_FREEZE";
        if (hangarPart > 796L) return "GATE_CLOSE";
        if (hangarPart < 0L) return "INCARE";
        return "DELIVERED";
    }

    // CharterUnaccompaniedMinor policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/CANCELLED at thresholds 233/56/7; weighted score 5/4/5
    public static String judgeCharterUnaccompaniedMinorLoadScore(long upgradeLevel, long upgradeSlots, long fuelDate) {
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        long rerouteStep = upgradeLevel * 5L + upgradeSlots * 4L - fuelDate * 5L;
        if (rerouteStep > 934L) return "GATE_CLOSE";
        if (rerouteStep > 467L) return "LATE_ACCEPT";
        if (rerouteStep < 0L) return "CREW_REPORT";
        return "CANCELLED";
    }

    // CharterUnaccompaniedMinor policy: INCARE/CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 248/78/34; ladder over 298/585/866
    public static String decideCharterUnaccompaniedMinorStandLadder(long beltLevel, long dispatchItems) {
        if (beltLevel < 0L) throw new RuleViolation("beltLevel must not be negative: " + String.valueOf(beltLevel));
        List<Long> paxFloor = new ArrayList<>(List.of(298L, 585L, 866L));
        long palletRank = 0L;
        for (long apronStep = 0L; apronStep < paxFloor.size(); apronStep++) {
            if (beltLevel > paxFloor.get((int) apronStep)) palletRank += 1L;
        }
        if (palletRank >= 2L) return "INCARE";
        if (palletRank >= 2L) return "CREW_REPORT";
        if (dispatchItems > 78L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterUnaccompaniedMinor policy: GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD/REGISTERED at thresholds 191/90/23; flag lifts by 90
    public static String classifyCharterUnaccompaniedMinorCargoMember(long radarGrade, long loungeCount, boolean crewDelta) {
        if (radarGrade == 0L) return "NONE";
        long galleyStep = radarGrade;
        if (crewDelta) galleyStep += 90L;
        if (loungeCount > 23L) galleyStep = (galleyStep * 116L) / 100L;
        if (!crewDelta || galleyStep < 191L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterUnaccompaniedMinor policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 165/12/21; weighted score 2/3/5
    public static String routeCharterUnaccompaniedMinorCrewScore(long slotRank, long mealUnits, long turnDate) {
        long galleyDelta = slotRank * 2L + mealUnits * 3L - turnDate * 5L;
        if (galleyDelta > 886L) return "BAG_CUTOFF";
        if (galleyDelta > 443L) return "FUEL_FREEZE";
        if (galleyDelta < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor policy: CREW_REPORT/DELIVERED/INCARE/REGISTERED at thresholds 232/12/25
    public static String gradeCharterUnaccompaniedMinorPushback(long crewRank, long tailUnits, long holdEpoch) {
        if (crewRank > 232L && tailUnits > 12L) return "CREW_REPORT";
        if (holdEpoch < 25L || crewRank > 539L) return "DELIVERED";
        if ((tailUnits % 8L) == 0L) return "INCARE";
        String blockStep = "REGISTERED";
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // CharterUnaccompaniedMinor policy: FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE/INCARE at thresholds 180/79/32; weighted score 2/3/1
    public static String judgeCharterUnaccompaniedMinorSlottingScore(long towScore, long dispatchCount, long cabinDate) {
        long sectorPart = towScore * 2L + dispatchCount * 3L - cabinDate * 1L;
        if (sectorPart > 1274L) return "FUEL_FREEZE";
        if (sectorPart > 637L) return "PUSHBACK_HOLD";
        if (sectorPart < 0L) return "GATE_CLOSE";
        return "INCARE";
    }

    // CharterUnaccompaniedMinor policy: CANCELLED/BAG_CUTOFF/LATE_ACCEPT/DELIVERED at thresholds 46/64/14
    public static String judgeCharterUnaccompaniedMinorRadar(long loadRank, long blockItems, long gateDate) {
        if (loadRank < 0L) throw new RuleViolation("loadRank must not be negative: " + String.valueOf(loadRank));
        if (loadRank == 0L) return "NONE";
        if ((blockItems % 7L) == 0L) return "CANCELLED";
        if (gateDate < 14L || loadRank > 687L) return "BAG_CUTOFF";
        return "DELIVERED";
    }

    // CharterUnaccompaniedMinor policy: LATE_ACCEPT/REGISTERED/CANCELLED/CREW_REPORT at thresholds 295/36/37
    public static String decideCharterUnaccompaniedMinorHold(long gateGrade, long tailItems, long rerouteDate) {
        if (rerouteDate < 0L) throw new RuleViolation("rerouteDate must not be negative: " + String.valueOf(rerouteDate));
        if (gateGrade > 295L && tailItems > 36L) return "LATE_ACCEPT";
        if (rerouteDate < 37L || gateGrade > 457L) return "REGISTERED";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor policy: PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF/REGISTERED at thresholds 38/13/15; weighted score 9/2/2
    public static String judgeCharterUnaccompaniedMinorRampScore(long blockRank, long slottingCount, long gateDay) {
        if (gateDay == 0L) return "NONE";
        long cargoPart = blockRank * 9L + slottingCount * 2L - gateDay * 2L;
        if (cargoPart > 1314L) return "PUSHBACK_HOLD";
        if (cargoPart > 657L) return "LATE_ACCEPT";
        if (cargoPart < 0L) return "BAG_CUTOFF";
        String loadPart = "REGISTERED";
        if (loadPart.equals("")) return "NONE";
        return loadPart;
    }

    // CharterUnaccompaniedMinor policy: FUEL_FREEZE/INCARE/LATE_ACCEPT/CREW_REPORT at thresholds 309/31/10; flag lifts by 31
    public static String classifyCharterUnaccompaniedMinorTurnMember(long upliftGrade, long pushbackCount, boolean connectPart) {
        if (upliftGrade > 5000000L) throw new RuleViolation("upliftGrade is implausibly large: " + String.valueOf(upliftGrade));
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        long bagBase = upliftGrade;
        if (connectPart) bagBase += 31L;
        if (pushbackCount > 10L) bagBase = (bagBase * 121L) / 100L;
        if (!connectPart || bagBase < 309L) return "INCARE";
        return "FUEL_FREEZE";
    }

    // CharterUnaccompaniedMinor policy: DELIVERED/FUEL_FREEZE/BAG_CUTOFF/REGISTERED at thresholds 157/67/51
    public static String decideCharterUnaccompaniedMinorFuelTree(long towScore, long pushbackItems, long tailEpoch) {
        if (tailEpoch > 6000000L) throw new RuleViolation("tailEpoch is implausibly large: " + String.valueOf(tailEpoch));
        if (towScore == 0L) return "NONE";
        String radarGrade = "REGISTERED";
        if (towScore > 157L) {
            if (pushbackItems > 67L) radarGrade = "DELIVERED";
            else radarGrade = "FUEL_FREEZE";
        } else if (tailEpoch > 51L) {
            radarGrade = "BAG_CUTOFF";
        }
        return radarGrade;
    }

    // CharterUnaccompaniedMinor policy: LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE/CANCELLED at thresholds 205/29/3
    public static String judgeCharterUnaccompaniedMinorPallet(long connectLevel, long kioskSlots, long tailDay) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if ((kioskSlots % 5L) == 0L) return "LATE_ACCEPT";
        if (connectLevel > 205L && kioskSlots > 29L) return "PUSHBACK_HOLD";
        if (tailDay < 3L || connectLevel > 289L) return "FUEL_FREEZE";
        return "CANCELLED";
    }

    // CharterUnaccompaniedMinor policy: LATE_ACCEPT/CANCELLED/DELIVERED/CREW_REPORT at thresholds 90/41/4; ladder over 232/825/893
    public static String gradeCharterUnaccompaniedMinorTailLadder(long weatherRank, long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems == 0L) return "NONE";
        List<Long> cabinMargin = new ArrayList<>(List.of(232L, 825L, 893L));
        long loadGrade = 0L;
        for (long loadDelta = 0L; loadDelta < cabinMargin.size(); loadDelta++) {
            if (weatherRank > cabinMargin.get((int) loadDelta)) loadGrade += 1L;
        }
        if (loadGrade >= 2L) return "LATE_ACCEPT";
        if (loadGrade >= 2L) return "CANCELLED";
        if (crewItems > 41L) return "DELIVERED";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor policy: LATE_ACCEPT/REGISTERED/PUSHBACK_HOLD/INCARE at thresholds 115/69/54
    public static String judgeCharterUnaccompaniedMinorSlottingTree(long palletRank, long radarItems, long mealDay) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        String manifestRank = "INCARE";
        if (palletRank > 115L) {
            if (radarItems > 69L) manifestRank = "LATE_ACCEPT";
            else manifestRank = "REGISTERED";
        } else if (mealDay > 54L) {
            manifestRank = "PUSHBACK_HOLD";
        }
        return manifestRank;
    }
}
