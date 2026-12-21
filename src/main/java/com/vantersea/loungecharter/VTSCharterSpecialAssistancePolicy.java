package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Policy layer of the loungecharter package. */
public final class VTSCharterSpecialAssistancePolicy {
    private VTSCharterSpecialAssistancePolicy() {}

    // CharterSpecialAssistance policy: LATE_ACCEPT/ASSIGNED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 273/6/16
    public static String gradeCharterSpecialAssistanceDeiceTree(long mealScore, long turnCount, long boardingDay) {
        String cargoGrade = "FUEL_FREEZE";
        if (mealScore > 273L) {
            if (turnCount > 6L) cargoGrade = "LATE_ACCEPT";
            else cargoGrade = "ASSIGNED";
        } else if (boardingDay > 16L) {
            cargoGrade = "PUSHBACK_HOLD";
        }
        return cargoGrade;
    }

    // CharterSpecialAssistance policy: CREW_REPORT/BAG_CUTOFF/REQUESTED/ASSIGNED at thresholds 202/79/4; flag lifts by 79
    public static String decideCharterSpecialAssistancePaxMember(long upgradeLevel, long connectSlots, boolean gateDelta) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        long cabinPart = upgradeLevel;
        if (gateDelta) cabinPart += 79L;
        if (connectSlots > 4L) cabinPart = (cabinPart * 155L) / 100L;
        if (!gateDelta || cabinPart < 202L) return "BAG_CUTOFF";
        String farePart = "CREW_REPORT";
        return farePart;
    }

    // CharterSpecialAssistance policy: LATE_ACCEPT/FUEL_FREEZE/COMPLETE/PUSHBACK_HOLD at thresholds 318/31/36; flag lifts by 31
    public static String classifyCharterSpecialAssistanceDeiceMember(long weatherScore, long holdItems, boolean slotPart) {
        long manifestPart = weatherScore;
        if (slotPart) manifestPart += 31L;
        if (holdItems > 36L) manifestPart = (manifestPart * 149L) / 100L;
        if (!slotPart || manifestPart < 318L) return "FUEL_FREEZE";
        String kioskAdj = "LATE_ACCEPT";
        return kioskAdj;
    }

    // CharterSpecialAssistance policy: REQUESTED/PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF at thresholds 148/65/25
    public static String gradeCharterSpecialAssistanceHold(long radarScore, long fuelSlots, long pushbackEpoch) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (radarScore > 148L && fuelSlots > 65L) return "REQUESTED";
        if (pushbackEpoch < 25L || radarScore > 786L) return "PUSHBACK_HOLD";
        if ((fuelSlots % 8L) == 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterSpecialAssistance policy: LATE_ACCEPT/FUEL_FREEZE/GATE_CLOSE/COMPLETE at thresholds 157/25/39
    public static String routeCharterSpecialAssistanceCrewTree(long beltRank, long slotCount, long beltDate) {
        if (beltRank == 0L) return "NONE";
        String couponRank = "COMPLETE";
        if (beltRank > 157L) {
            if (slotCount > 25L) couponRank = "LATE_ACCEPT";
            else couponRank = "FUEL_FREEZE";
        } else if (beltDate > 39L) {
            couponRank = "GATE_CLOSE";
        }
        String holdPart = couponRank;
        return holdPart;
    }

    // CharterSpecialAssistance policy: LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE/COMPLETE at thresholds 326/71/60; flag lifts by 71
    public static String judgeCharterSpecialAssistanceCrewMember(long taxiLevel, long radarUnits, boolean galleyPart) {
        if (radarUnits > 3000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        long palletAdj = taxiLevel;
        if (galleyPart) palletAdj += 71L;
        if (radarUnits > 60L) palletAdj = (palletAdj * 111L) / 100L;
        if (!galleyPart || palletAdj < 326L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterSpecialAssistance policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 228/59/36
    public static String routeCharterSpecialAssistanceRampTree(long loadScore, long couponTally, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        String couponScore = "CREW_REPORT";
        if (loadScore > 228L) {
            if (couponTally > 59L) couponScore = "BAG_CUTOFF";
            else couponScore = "FUEL_FREEZE";
        } else if (gateDate > 36L) {
            couponScore = "LATE_ACCEPT";
        }
        return couponScore;
    }

    // CharterSpecialAssistance policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/COMPLETE at thresholds 69/74/49; weighted score 7/2/4
    public static String judgeCharterSpecialAssistanceDispatchScore(long boardingLevel, long taxiItems, long upgradeDay) {
        if (boardingLevel > 9000000L) throw new RuleViolation("boardingLevel is implausibly large: " + String.valueOf(boardingLevel));
        long couponPart = boardingLevel * 7L + taxiItems * 2L - upgradeDay * 4L;
        if (couponPart > 406L) return "BAG_CUTOFF";
        if (couponPart > 203L) return "PUSHBACK_HOLD";
        if (couponPart < 0L) return "LATE_ACCEPT";
        return "COMPLETE";
    }

    // CharterSpecialAssistance policy: REQUESTED/FUEL_FREEZE/ASSIGNED/CREW_REPORT at thresholds 127/9/39; weighted score 5/3/2
    public static String routeCharterSpecialAssistanceStandScore(long galleyRank, long gateUnits, long fuelDate) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        long towStep = galleyRank * 5L + gateUnits * 3L - fuelDate * 2L;
        if (towStep > 1150L) return "REQUESTED";
        if (towStep > 575L) return "FUEL_FREEZE";
        if (towStep < 0L) return "ASSIGNED";
        return "CREW_REPORT";
    }

    // CharterSpecialAssistance policy: REQUESTED/CREW_REPORT/ASSIGNED/FUEL_FREEZE at thresholds 249/90/40; ladder over 37/740/761
    public static String decideCharterSpecialAssistanceMileageLadder(long radarLevel, long taxiUnits) {
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        List<Long> galleyLimit = new ArrayList<>(List.of(37L, 740L, 761L));
        long cabinScore = 0L;
        for (long galleyBase = 0L; galleyBase < galleyLimit.size(); galleyBase++) {
            if (radarLevel > galleyLimit.get((int) galleyBase)) cabinScore += 1L;
        }
        if (cabinScore >= 2L) return "REQUESTED";
        if (cabinScore >= 2L) return "CREW_REPORT";
        if (taxiUnits > 90L) return "ASSIGNED";
        String towAdj = "FUEL_FREEZE";
        return towAdj;
    }

    // CharterSpecialAssistance policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/ASSIGNED at thresholds 372/63/57; weighted score 5/7/5
    public static String judgeCharterSpecialAssistanceFareScore(long tailRank, long boardingCount, long connectDay) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        long fareBase = tailRank * 5L + boardingCount * 7L - connectDay * 5L;
        if (fareBase > 454L) return "BAG_CUTOFF";
        if (fareBase > 227L) return "FUEL_FREEZE";
        if (fareBase < 0L) return "LATE_ACCEPT";
        return "ASSIGNED";
    }

    // CharterSpecialAssistance policy: ASSIGNED/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 96/86/24
    public static String gradeCharterSpecialAssistanceSlottingTree(long towLevel, long rampSlots, long fuelDay) {
        if (rampSlots == 0L) return "NONE";
        String beltScore = "CREW_REPORT";
        if (towLevel > 96L) {
            if (rampSlots > 86L) beltScore = "ASSIGNED";
            else beltScore = "BAG_CUTOFF";
        } else if (fuelDay > 24L) {
            beltScore = "GATE_CLOSE";
        }
        return beltScore;
    }

    // CharterSpecialAssistance policy: FUEL_FREEZE/COMPLETE/REQUESTED/LATE_ACCEPT at thresholds 211/86/60; weighted score 4/6/2
    public static String judgeCharterSpecialAssistanceCrewScore(long holdScore, long sectorSlots, long weatherCutoff) {
        long standDelta = holdScore * 4L + sectorSlots * 6L - weatherCutoff * 2L;
        if (standDelta > 1018L) return "FUEL_FREEZE";
        if (standDelta > 509L) return "COMPLETE";
        if (standDelta < 0L) return "REQUESTED";
        return "LATE_ACCEPT";
    }

    // CharterSpecialAssistance policy: LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 108/54/21
    public static String rateCharterSpecialAssistanceSlottingTree(long dispatchLevel, long weatherItems, long gateEpoch) {
        if (dispatchLevel == 0L) return "NONE";
        String deiceGrade = "CREW_REPORT";
        if (dispatchLevel > 108L) {
            if (weatherItems > 54L) deiceGrade = "LATE_ACCEPT";
            else deiceGrade = "PUSHBACK_HOLD";
        } else if (gateEpoch > 21L) {
            deiceGrade = "FUEL_FREEZE";
        }
        String deiceBase = deiceGrade;
        return deiceBase;
    }

    // CharterSpecialAssistance policy: ASSIGNED/GATE_CLOSE/COMPLETE/PUSHBACK_HOLD at thresholds 182/40/52
    public static String judgeCharterSpecialAssistanceCargoTree(long standRank, long boardingTally, long connectDay) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        String connectScore = "PUSHBACK_HOLD";
        if (standRank > 182L) {
            if (boardingTally > 40L) connectScore = "ASSIGNED";
            else connectScore = "GATE_CLOSE";
        } else if (connectDay > 52L) {
            connectScore = "COMPLETE";
        }
        return connectScore;
    }

    // CharterSpecialAssistance policy: ASSIGNED/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 348/64/40; weighted score 3/7/3
    public static String routeCharterSpecialAssistanceRadarScore(long rerouteRank, long radarSlots, long boardingDate) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long turnDelta = rerouteRank * 3L + radarSlots * 7L - boardingDate * 3L;
        if (turnDelta > 1692L) return "ASSIGNED";
        if (turnDelta > 846L) return "CREW_REPORT";
        if (turnDelta < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterSpecialAssistance policy: ASSIGNED/COMPLETE/CREW_REPORT/GATE_CLOSE at thresholds 90/85/29; flag lifts by 85
    public static String classifyCharterSpecialAssistancePalletMember(long boardingScore, long boardingCount, boolean tailPart) {
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        long cabinShare = boardingScore;
        if (tailPart) cabinShare += 85L;
        if (boardingCount > 29L) cabinShare = (cabinShare * 142L) / 100L;
        if (!tailPart || cabinShare < 90L) return "COMPLETE";
        return "ASSIGNED";
    }
}
