package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Policy layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderPolicy {
    private VTSCharterCateringOrderPolicy() {}

    // CharterCateringOrder policy: BAG_CUTOFF/PREPARED/FUEL_FREEZE/PLACED at thresholds 262/16/53
    public static String routeCharterCateringOrderLounge(long paxScore, long manifestSlots, long upliftDate) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (upliftDate == 0L) return "NONE";
        if ((manifestSlots % 9L) == 0L) return "BAG_CUTOFF";
        if (upliftDate < 53L || paxScore > 286L) return "PREPARED";
        return "PLACED";
    }

    // CharterCateringOrder policy: LOADED/PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE at thresholds 14/13/44; flag lifts by 13
    public static String gradeCharterCateringOrderCargoMember(long apronScore, long couponTally, boolean blockAdj) {
        if (apronScore < 0L) throw new RuleViolation("apronScore must not be negative: " + String.valueOf(apronScore));
        long slottingPart = apronScore;
        if (blockAdj) slottingPart += 13L;
        if (couponTally > 44L) slottingPart = (slottingPart * 132L) / 100L;
        if (!blockAdj || slottingPart < 14L) return "PUSHBACK_HOLD";
        String blockStep = "LOADED";
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // CharterCateringOrder policy: BAG_CUTOFF/CANCELLED/PUSHBACK_HOLD/LOADED at thresholds 126/41/5; flag lifts by 41
    public static String decideCharterCateringOrderConnectMember(long fuelLevel, long hangarTally, boolean hangarShare) {
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        long boardingShare = fuelLevel;
        if (hangarShare) boardingShare += 41L;
        if (hangarTally > 5L) boardingShare = (boardingShare * 111L) / 100L;
        if (!hangarShare || boardingShare < 126L) return "CANCELLED";
        String mileageBase = "BAG_CUTOFF";
        return mileageBase;
    }

    // CharterCateringOrder policy: PLACED/LATE_ACCEPT/GATE_CLOSE/CANCELLED at thresholds 311/65/6; weighted score 2/3/2
    public static String routeCharterCateringOrderConnectScore(long pushbackScore, long upgradeUnits, long dispatchCutoff) {
        long slottingShare = pushbackScore * 2L + upgradeUnits * 3L - dispatchCutoff * 2L;
        if (slottingShare > 400L) return "PLACED";
        if (slottingShare > 200L) return "LATE_ACCEPT";
        if (slottingShare < 0L) return "GATE_CLOSE";
        return "CANCELLED";
    }

    // CharterCateringOrder policy: PLACED/CREW_REPORT/PREPARED/LATE_ACCEPT at thresholds 54/16/48
    public static String judgeCharterCateringOrderUpgradeTree(long cabinScore, long palletSlots, long upgradeDay) {
        if (cabinScore < 0L) throw new RuleViolation("cabinScore must not be negative: " + String.valueOf(cabinScore));
        String kioskGrade = "LATE_ACCEPT";
        if (cabinScore > 54L) {
            if (palletSlots > 16L) kioskGrade = "PLACED";
            else kioskGrade = "CREW_REPORT";
        } else if (upgradeDay > 48L) {
            kioskGrade = "PREPARED";
        }
        String crewPart = kioskGrade;
        if (crewPart.equals("")) return "NONE";
        return crewPart;
    }

    // CharterCateringOrder policy: CANCELLED/PUSHBACK_HOLD/PLACED/GATE_CLOSE at thresholds 338/45/60; ladder over 88/98/403/579/718
    public static String decideCharterCateringOrderPaxLadder(long paxScore, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        List<Long> slottingFloor = new ArrayList<>(List.of(88L, 98L, 403L, 579L, 718L));
        long sectorRank = 0L;
        for (long paxShare = 0L; paxShare < slottingFloor.size(); paxShare++) {
            if (paxScore > slottingFloor.get((int) paxShare)) sectorRank += 1L;
        }
        if (sectorRank >= 4L) return "CANCELLED";
        if (sectorRank >= 2L) return "PUSHBACK_HOLD";
        if (mileageSlots > 45L) return "PLACED";
        return "GATE_CLOSE";
    }

    // CharterCateringOrder policy: GATE_CLOSE/PREPARED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 108/22/29
    public static String gradeCharterCateringOrderRadarTree(long paxRank, long hangarTally, long loungeDate) {
        String boardingRank = "PUSHBACK_HOLD";
        if (paxRank > 108L) {
            if (hangarTally > 22L) boardingRank = "GATE_CLOSE";
            else boardingRank = "PREPARED";
        } else if (loungeDate > 29L) {
            boardingRank = "BAG_CUTOFF";
        }
        return boardingRank;
    }

    // CharterCateringOrder policy: CREW_REPORT/LOADED/BAG_CUTOFF/FUEL_FREEZE at thresholds 57/62/50; flag lifts by 62
    public static String judgeCharterCateringOrderGateMember(long loungeGrade, long upliftItems, boolean paxBase) {
        long sectorDelta = loungeGrade;
        if (paxBase) sectorDelta += 62L;
        if (upliftItems > 50L) sectorDelta = (sectorDelta * 108L) / 100L;
        if (!paxBase || sectorDelta < 57L) return "LOADED";
        return "CREW_REPORT";
    }

    // CharterCateringOrder policy: CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 258/88/9
    public static String decideCharterCateringOrderLounge(long manifestRank, long paxItems, long weatherCutoff) {
        if (manifestRank > 3000000L) throw new RuleViolation("manifestRank is implausibly large: " + String.valueOf(manifestRank));
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        if (manifestRank > 258L && paxItems > 88L) return "CREW_REPORT";
        if (weatherCutoff < 9L || manifestRank > 741L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterCateringOrder policy: PUSHBACK_HOLD/FUEL_FREEZE/CANCELLED/LATE_ACCEPT at thresholds 207/19/58; weighted score 2/7/5
    public static String rateCharterCateringOrderSlotScore(long fuelGrade, long apronTally, long sectorEpoch) {
        long tailPart = fuelGrade * 2L + apronTally * 7L - sectorEpoch * 5L;
        if (tailPart > 1366L) return "PUSHBACK_HOLD";
        if (tailPart > 683L) return "FUEL_FREEZE";
        if (tailPart < 0L) return "CANCELLED";
        String standBase = "LATE_ACCEPT";
        return standBase;
    }

    // CharterCateringOrder policy: PLACED/BAG_CUTOFF/PREPARED/CANCELLED at thresholds 125/8/10
    public static String rateCharterCateringOrderWeatherTree(long cabinLevel, long hangarUnits, long slottingDate) {
        if (cabinLevel > 5000000L) throw new RuleViolation("cabinLevel is implausibly large: " + String.valueOf(cabinLevel));
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        String gateGrade = "CANCELLED";
        if (cabinLevel > 125L) {
            if (hangarUnits > 8L) gateGrade = "PLACED";
            else gateGrade = "BAG_CUTOFF";
        } else if (slottingDate > 10L) {
            gateGrade = "PREPARED";
        }
        return gateGrade;
    }

    // CharterCateringOrder policy: PUSHBACK_HOLD/BAG_CUTOFF/CANCELLED/CREW_REPORT at thresholds 28/64/16; weighted score 7/3/5
    public static String classifyCharterCateringOrderTurnScore(long towRank, long turnItems, long kioskDay) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long sectorBase = towRank * 7L + turnItems * 3L - kioskDay * 5L;
        if (sectorBase > 482L) return "PUSHBACK_HOLD";
        if (sectorBase > 241L) return "BAG_CUTOFF";
        if (sectorBase < 0L) return "CANCELLED";
        return "CREW_REPORT";
    }

    // CharterCateringOrder policy: PLACED/BAG_CUTOFF/LATE_ACCEPT/CANCELLED at thresholds 132/73/4
    public static String decideCharterCateringOrderDeice(long palletScore, long slottingItems, long mileageDay) {
        if (mileageDay > 7000000L) throw new RuleViolation("mileageDay is implausibly large: " + String.valueOf(mileageDay));
        if (mileageDay < 4L || palletScore > 533L) return "PLACED";
        if (palletScore > 132L && slottingItems > 73L) return "BAG_CUTOFF";
        return "CANCELLED";
    }

    // CharterCateringOrder policy: PREPARED/LATE_ACCEPT/PLACED/GATE_CLOSE at thresholds 324/29/39
    public static String classifyCharterCateringOrderWeatherTree(long cabinLevel, long dispatchTally, long paxCutoff) {
        if (cabinLevel == 0L) return "NONE";
        String fuelRank = "GATE_CLOSE";
        if (cabinLevel > 324L) {
            if (dispatchTally > 29L) fuelRank = "PREPARED";
            else fuelRank = "LATE_ACCEPT";
        } else if (paxCutoff > 39L) {
            fuelRank = "PLACED";
        }
        String beltBase = fuelRank;
        return beltBase;
    }

    // CharterCateringOrder policy: BAG_CUTOFF/GATE_CLOSE/PREPARED/LATE_ACCEPT at thresholds 312/78/18
    public static String routeCharterCateringOrderBlock(long connectLevel, long dispatchItems, long mealEpoch) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        if ((dispatchItems % 8L) == 0L) return "BAG_CUTOFF";
        if (mealEpoch < 18L || connectLevel > 346L) return "GATE_CLOSE";
        if (connectLevel > 312L && dispatchItems > 78L) return "PREPARED";
        String radarBase = "LATE_ACCEPT";
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // CharterCateringOrder policy: PREPARED/PUSHBACK_HOLD/GATE_CLOSE/PLACED at thresholds 141/51/59
    public static String judgeCharterCateringOrderStand(long upliftLevel, long fareTally, long loungeDate) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if ((fareTally % 7L) == 0L) return "PREPARED";
        if (loungeDate < 59L || upliftLevel > 467L) return "PUSHBACK_HOLD";
        String gateDelta = "PLACED";
        return gateDelta;
    }

    // CharterCateringOrder policy: PUSHBACK_HOLD/LOADED/BAG_CUTOFF/PREPARED at thresholds 88/74/5
    public static String routeCharterCateringOrderLoad(long weatherGrade, long turnTally, long hangarEpoch) {
        if (weatherGrade > 7000000L) throw new RuleViolation("weatherGrade is implausibly large: " + String.valueOf(weatherGrade));
        if ((turnTally % 6L) == 0L) return "PUSHBACK_HOLD";
        if (weatherGrade > 88L && turnTally > 74L) return "LOADED";
        return "PREPARED";
    }
}
