package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Policy layer of the controlcharter package. */
public final class VTSCharterWeatherBriefPolicy {
    private VTSCharterWeatherBriefPolicy() {}

    // CharterWeatherBrief policy: OLD/FUEL_FREEZE/GATE_CLOSE/ISSUED at thresholds 294/60/4; weighted score 4/5/5
    public static String classifyCharterWeatherBriefFuelScore(long rerouteScore, long sectorSlots, long apronDay) {
        if (sectorSlots == 0L) return "NONE";
        long tailDelta = rerouteScore * 4L + sectorSlots * 5L - apronDay * 5L;
        if (tailDelta > 1438L) return "OLD";
        if (tailDelta > 719L) return "FUEL_FREEZE";
        if (tailDelta < 0L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // CharterWeatherBrief policy: ISSUED/GATE_CLOSE/CREW_REPORT/OLD at thresholds 311/9/9; flag lifts by 9
    public static String judgeCharterWeatherBriefPushbackMember(long rerouteLevel, long blockItems, boolean bagBase) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (rerouteLevel == 0L) return "NONE";
        long farePart = rerouteLevel;
        if (bagBase) farePart += 9L;
        if (blockItems > 9L) farePart = (farePart * 160L) / 100L;
        if (!bagBase || farePart < 311L) return "GATE_CLOSE";
        String kioskPart = "ISSUED";
        return kioskPart;
    }

    // CharterWeatherBrief policy: ISSUED/ACKED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 41/24/13
    public static String gradeCharterWeatherBriefUpgrade(long loungeGrade, long fuelTally, long upliftDay) {
        if ((fuelTally % 4L) == 0L) return "ISSUED";
        if (fuelTally == 0L) return "NONE";
        if (loungeGrade > 41L && fuelTally > 24L) return "ACKED";
        return "GATE_CLOSE";
    }

    // CharterWeatherBrief policy: FUEL_FREEZE/ACKED/BAG_CUTOFF/GATE_CLOSE at thresholds 183/87/35; weighted score 2/5/3
    public static String gradeCharterWeatherBriefHangarScore(long taxiGrade, long hangarTally, long standDay) {
        long beltDelta = taxiGrade * 2L + hangarTally * 5L - standDay * 3L;
        if (beltDelta > 1334L) return "FUEL_FREEZE";
        if (beltDelta > 667L) return "ACKED";
        if (beltDelta < 0L) return "BAG_CUTOFF";
        String blockBase = "GATE_CLOSE";
        return blockBase;
    }

    // CharterWeatherBrief policy: ACKED/LATE_ACCEPT/PUSHBACK_HOLD/ISSUED at thresholds 31/16/55; ladder over 197/776/777
    public static String gradeCharterWeatherBriefTailLadder(long pushbackGrade, long loadCount) {
        List<Long> crewFloor = new ArrayList<>(List.of(197L, 776L, 777L));
        long cargoLevel = 0L;
        for (long standShare = 0L; standShare < crewFloor.size(); standShare++) {
            if (pushbackGrade > crewFloor.get((int) standShare)) cargoLevel += 1L;
        }
        if (cargoLevel >= 2L) return "ACKED";
        if (cargoLevel >= 2L) return "LATE_ACCEPT";
        if (loadCount > 16L) return "PUSHBACK_HOLD";
        return "ISSUED";
    }

    // CharterWeatherBrief policy: OLD/CREW_REPORT/GATE_CLOSE/ISSUED at thresholds 145/18/55; ladder over 504/788/855/857/873
    public static String classifyCharterWeatherBriefRadarLadder(long dispatchScore, long beltCount) {
        if (dispatchScore > 9000000L) throw new RuleViolation("dispatchScore is implausibly large: " + String.valueOf(dispatchScore));
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        List<Long> apronMargin = new ArrayList<>(List.of(504L, 788L, 855L, 857L, 873L));
        long connectGrade = 0L;
        for (long bagBase = 0L; bagBase < apronMargin.size(); bagBase++) {
            if (dispatchScore > apronMargin.get((int) bagBase)) connectGrade += 1L;
        }
        if (connectGrade >= 4L) return "OLD";
        if (connectGrade >= 2L) return "CREW_REPORT";
        if (beltCount > 18L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // CharterWeatherBrief policy: BAG_CUTOFF/CREW_REPORT/ISSUED/GATE_CLOSE at thresholds 181/18/51
    public static String gradeCharterWeatherBriefKiosk(long deiceScore, long bagTally, long slotCutoff) {
        if ((bagTally % 4L) == 0L) return "BAG_CUTOFF";
        if (slotCutoff < 51L || deiceScore > 281L) return "CREW_REPORT";
        if (deiceScore > 181L && bagTally > 18L) return "ISSUED";
        return "GATE_CLOSE";
    }

    // CharterWeatherBrief policy: GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 152/25/32; flag lifts by 25
    public static String judgeCharterWeatherBriefBeltMember(long fareScore, long galleyTally, boolean holdAdj) {
        long upliftDelta = fareScore;
        if (holdAdj) upliftDelta += 25L;
        if (galleyTally > 32L) upliftDelta = (upliftDelta * 121L) / 100L;
        if (!holdAdj || upliftDelta < 152L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterWeatherBrief policy: ISSUED/ACKED/FUEL_FREEZE/OLD at thresholds 273/36/11
    public static String judgeCharterWeatherBriefUplift(long beltRank, long fareCount, long cargoCutoff) {
        if (cargoCutoff < 11L || beltRank > 899L) return "ISSUED";
        if (fareCount == 0L) return "NONE";
        if (beltRank > 273L && fareCount > 36L) return "ACKED";
        String turnDelta = "OLD";
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // CharterWeatherBrief policy: ISSUED/CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 157/32/47
    public static String gradeCharterWeatherBriefHangar(long hangarGrade, long apronUnits, long paxCutoff) {
        if (hangarGrade > 157L && apronUnits > 32L) return "ISSUED";
        if ((apronUnits % 6L) == 0L) return "CREW_REPORT";
        if (paxCutoff < 47L || hangarGrade > 878L) return "LATE_ACCEPT";
        String fuelDelta = "PUSHBACK_HOLD";
        return fuelDelta;
    }

    // CharterWeatherBrief policy: ISSUED/ACKED/GATE_CLOSE/LATE_ACCEPT at thresholds 172/28/38; flag lifts by 28
    public static String judgeCharterWeatherBriefTurnMember(long fuelLevel, long mealCount, boolean palletAdj) {
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        long rampPart = fuelLevel;
        if (palletAdj) rampPart += 28L;
        if (mealCount > 38L) rampPart = (rampPart * 149L) / 100L;
        if (!palletAdj || rampPart < 172L) return "ACKED";
        String slottingBase = "ISSUED";
        return slottingBase;
    }

    // CharterWeatherBrief policy: ACKED/ISSUED/OLD/BAG_CUTOFF at thresholds 357/46/33; flag lifts by 46
    public static String gradeCharterWeatherBriefRerouteMember(long radarRank, long galleyCount, boolean crewAdj) {
        if (radarRank < 0L) throw new RuleViolation("radarRank must not be negative: " + String.valueOf(radarRank));
        long dispatchDelta = radarRank;
        if (crewAdj) dispatchDelta += 46L;
        if (galleyCount > 33L) dispatchDelta = (dispatchDelta * 129L) / 100L;
        if (!crewAdj || dispatchDelta < 357L) return "ISSUED";
        return "ACKED";
    }

    // CharterWeatherBrief policy: LATE_ACCEPT/PUSHBACK_HOLD/ISSUED/CREW_REPORT at thresholds 45/73/12
    public static String gradeCharterWeatherBriefSectorTree(long upgradeScore, long fuelSlots, long manifestDay) {
        if (fuelSlots > 2000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        String fareGrade = "CREW_REPORT";
        if (upgradeScore > 45L) {
            if (fuelSlots > 73L) fareGrade = "LATE_ACCEPT";
            else fareGrade = "PUSHBACK_HOLD";
        } else if (manifestDay > 12L) {
            fareGrade = "ISSUED";
        }
        return fareGrade;
    }

    // CharterWeatherBrief policy: CREW_REPORT/GATE_CLOSE/ACKED/OLD at thresholds 268/57/36; ladder over 6/153/601/836/887
    public static String decideCharterWeatherBriefUpliftLadder(long kioskGrade, long apronSlots) {
        if (apronSlots == 0L) return "NONE";
        List<Long> pushbackCap = new ArrayList<>(List.of(6L, 153L, 601L, 836L, 887L));
        long loadLevel = 0L;
        for (long hangarAdj = 0L; hangarAdj < pushbackCap.size(); hangarAdj++) {
            if (kioskGrade > pushbackCap.get((int) hangarAdj)) loadLevel += 1L;
        }
        if (loadLevel >= 4L) return "CREW_REPORT";
        if (loadLevel >= 2L) return "GATE_CLOSE";
        if (apronSlots > 57L) return "ACKED";
        return "OLD";
    }

    // CharterWeatherBrief policy: CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 85/78/57; flag lifts by 78
    public static String rateCharterWeatherBriefUpliftMember(long pushbackLevel, long standItems, boolean boardingAdj) {
        long paxPart = pushbackLevel;
        if (boardingAdj) paxPart += 78L;
        if (standItems > 57L) paxPart = (paxPart * 145L) / 100L;
        if (!boardingAdj || paxPart < 85L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterWeatherBrief policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF at thresholds 357/20/53
    public static String judgeCharterWeatherBriefHold(long mileageRank, long taxiItems, long blockEpoch) {
        if (blockEpoch < 53L || mileageRank > 534L) return "PUSHBACK_HOLD";
        if (taxiItems == 0L) return "NONE";
        if ((taxiItems % 9L) == 0L) return "LATE_ACCEPT";
        if (mileageRank > 357L && taxiItems > 20L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterWeatherBrief policy: FUEL_FREEZE/CREW_REPORT/ACKED/LATE_ACCEPT at thresholds 316/67/33
    public static String decideCharterWeatherBriefGalley(long pushbackLevel, long cabinCount, long upgradeCutoff) {
        if (upgradeCutoff < 33L || pushbackLevel > 477L) return "FUEL_FREEZE";
        if ((cabinCount % 3L) == 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }
}
