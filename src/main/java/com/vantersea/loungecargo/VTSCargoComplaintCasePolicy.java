package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Policy layer of the loungecargo package. */
public final class VTSCargoComplaintCasePolicy {
    private VTSCargoComplaintCasePolicy() {}

    // CargoComplaintCase policy: BAG_CUTOFF/OFFERED/LATE_ACCEPT/CREW_REPORT at thresholds 350/21/58; weighted score 6/4/5
    public static String rateCargoComplaintCasePalletScore(long connectScore, long boardingUnits, long slottingDate) {
        if (connectScore < 0L) throw new RuleViolation("connectScore must not be negative: " + String.valueOf(connectScore));
        long loungeDelta = connectScore * 6L + boardingUnits * 4L - slottingDate * 5L;
        if (loungeDelta > 1432L) return "BAG_CUTOFF";
        if (loungeDelta > 716L) return "OFFERED";
        if (loungeDelta < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoComplaintCase policy: REVIEWING/LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT at thresholds 22/67/23; flag lifts by 67
    public static String gradeCargoComplaintCaseUpgradeMember(long slotGrade, long beltTally, boolean dispatchShare) {
        if (slotGrade == 0L) return "NONE";
        long manifestDelta = slotGrade;
        if (dispatchShare) manifestDelta += 67L;
        if (beltTally > 23L) manifestDelta = (manifestDelta * 112L) / 100L;
        if (!dispatchShare || manifestDelta < 22L) return "LATE_ACCEPT";
        return "REVIEWING";
    }

    // CargoComplaintCase policy: FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 342/18/22; flag lifts by 18
    public static String gradeCargoComplaintCaseKioskMember(long fareLevel, long loadTally, boolean weatherDelta) {
        long towDelta = fareLevel;
        if (weatherDelta) towDelta += 18L;
        if (loadTally > 22L) towDelta = (towDelta * 105L) / 100L;
        if (!weatherDelta || towDelta < 342L) return "GATE_CLOSE";
        String kioskDelta = "FUEL_FREEZE";
        if (kioskDelta.equals("")) return "NONE";
        return kioskDelta;
    }

    // CargoComplaintCase policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT at thresholds 168/57/34; flag lifts by 57
    public static String gradeCargoComplaintCasePaxMember(long towRank, long radarUnits, boolean couponPart) {
        long boardingDelta = towRank;
        if (couponPart) boardingDelta += 57L;
        if (radarUnits > 34L) boardingDelta = (boardingDelta * 145L) / 100L;
        if (!couponPart || boardingDelta < 168L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoComplaintCase policy: LATE_ACCEPT/OFFERED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 162/52/27; ladder over 291/467/492/532/675
    public static String decideCargoComplaintCaseCouponLadder(long tailRank, long deiceUnits) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (deiceUnits == 0L) return "NONE";
        List<Long> cargoLimit = new ArrayList<>(List.of(291L, 467L, 492L, 532L, 675L));
        long standScore = 0L;
        for (long mealBase = 0L; mealBase < cargoLimit.size(); mealBase++) {
            if (tailRank > cargoLimit.get((int) mealBase)) standScore += 1L;
        }
        if (standScore >= 4L) return "LATE_ACCEPT";
        if (standScore >= 2L) return "OFFERED";
        if (deiceUnits > 52L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoComplaintCase policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/REVIEWING at thresholds 400/22/15; ladder over 24/292/337/468/796
    public static String decideCargoComplaintCaseBlockLadder(long kioskScore, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        List<Long> palletCap = new ArrayList<>(List.of(24L, 292L, 337L, 468L, 796L));
        long bagScore = 0L;
        for (long sectorDelta = 0L; sectorDelta < palletCap.size(); sectorDelta++) {
            if (kioskScore > palletCap.get((int) sectorDelta)) bagScore += 1L;
        }
        if (bagScore >= 4L) return "BAG_CUTOFF";
        if (bagScore >= 2L) return "CREW_REPORT";
        if (dispatchItems > 22L) return "GATE_CLOSE";
        String weatherStep = "REVIEWING";
        return weatherStep;
    }

    // CargoComplaintCase policy: LATE_ACCEPT/BAG_CUTOFF/REVIEWING/PUSHBACK_HOLD at thresholds 74/26/15
    public static String routeCargoComplaintCaseUpliftTree(long bagGrade, long loungeSlots, long mealCutoff) {
        String couponRank = "PUSHBACK_HOLD";
        if (bagGrade > 74L) {
            if (loungeSlots > 26L) couponRank = "LATE_ACCEPT";
            else couponRank = "BAG_CUTOFF";
        } else if (mealCutoff > 15L) {
            couponRank = "REVIEWING";
        }
        return couponRank;
    }

    // CargoComplaintCase policy: GATE_CLOSE/PUSHBACK_HOLD/OFFERED/LOGGED at thresholds 222/82/56
    public static String routeCargoComplaintCaseCouponTree(long rerouteScore, long sectorTally, long rerouteDate) {
        String bagLevel = "LOGGED";
        if (rerouteScore > 222L) {
            if (sectorTally > 82L) bagLevel = "GATE_CLOSE";
            else bagLevel = "PUSHBACK_HOLD";
        } else if (rerouteDate > 56L) {
            bagLevel = "OFFERED";
        }
        return bagLevel;
    }

    // CargoComplaintCase policy: PUSHBACK_HOLD/LOGGED/GATE_CLOSE/LATE_ACCEPT at thresholds 15/27/35; ladder over 120/161/884
    public static String gradeCargoComplaintCaseBoardingLadder(long taxiScore, long sectorUnits) {
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        List<Long> towLimit = new ArrayList<>(List.of(120L, 161L, 884L));
        long cargoRank = 0L;
        for (long boardingDelta = 0L; boardingDelta < towLimit.size(); boardingDelta++) {
            if (taxiScore > towLimit.get((int) boardingDelta)) cargoRank += 1L;
        }
        if (cargoRank >= 2L) return "PUSHBACK_HOLD";
        if (cargoRank >= 2L) return "LOGGED";
        if (sectorUnits > 27L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoComplaintCase policy: BAG_CUTOFF/REVIEWING/PUSHBACK_HOLD/OFFERED at thresholds 357/43/49
    public static String rateCargoComplaintCaseTail(long gateRank, long taxiSlots, long weatherDate) {
        if (gateRank > 357L && taxiSlots > 43L) return "BAG_CUTOFF";
        if (weatherDate < 49L || gateRank > 630L) return "REVIEWING";
        if ((taxiSlots % 7L) == 0L) return "PUSHBACK_HOLD";
        return "OFFERED";
    }

    // CargoComplaintCase policy: FUEL_FREEZE/REVIEWING/GATE_CLOSE/CREW_REPORT at thresholds 36/42/59
    public static String classifyCargoComplaintCaseBlockTree(long deiceLevel, long upgradeUnits, long standDay) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (standDay == 0L) return "NONE";
        String weatherRank = "CREW_REPORT";
        if (deiceLevel > 36L) {
            if (upgradeUnits > 42L) weatherRank = "FUEL_FREEZE";
            else weatherRank = "REVIEWING";
        } else if (standDay > 59L) {
            weatherRank = "GATE_CLOSE";
        }
        return weatherRank;
    }

    // CargoComplaintCase policy: REVIEWING/LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE at thresholds 16/16/48; weighted score 2/5/2
    public static String classifyCargoComplaintCaseTurnScore(long turnLevel, long blockCount, long tailDay) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if (blockCount == 0L) return "NONE";
        long pushbackPart = turnLevel * 2L + blockCount * 5L - tailDay * 2L;
        if (pushbackPart > 1282L) return "REVIEWING";
        if (pushbackPart > 641L) return "LATE_ACCEPT";
        if (pushbackPart < 0L) return "BAG_CUTOFF";
        String dispatchStep = "FUEL_FREEZE";
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // CargoComplaintCase policy: REVIEWING/BAG_CUTOFF/GATE_CLOSE/OFFERED at thresholds 164/58/18; flag lifts by 58
    public static String rateCargoComplaintCaseSectorMember(long deiceLevel, long sectorItems, boolean radarBase) {
        long bagAdj = deiceLevel;
        if (radarBase) bagAdj += 58L;
        if (sectorItems > 18L) bagAdj = (bagAdj * 131L) / 100L;
        if (!radarBase || bagAdj < 164L) return "BAG_CUTOFF";
        String crewDelta = "REVIEWING";
        return crewDelta;
    }

    // CargoComplaintCase policy: CREW_REPORT/REVIEWING/PUSHBACK_HOLD/OFFERED at thresholds 247/32/51
    public static String judgeCargoComplaintCasePaxTree(long bagScore, long towItems, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        String boardingScore = "OFFERED";
        if (bagScore > 247L) {
            if (towItems > 32L) boardingScore = "CREW_REPORT";
            else boardingScore = "REVIEWING";
        } else if (mealCutoff > 51L) {
            boardingScore = "PUSHBACK_HOLD";
        }
        return boardingScore;
    }

    // CargoComplaintCase policy: BAG_CUTOFF/OFFERED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 31/22/10; flag lifts by 22
    public static String decideCargoComplaintCaseBlockMember(long turnRank, long tailCount, boolean connectDelta) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        long standDelta = turnRank;
        if (connectDelta) standDelta += 22L;
        if (tailCount > 10L) standDelta = (standDelta * 139L) / 100L;
        if (!connectDelta || standDelta < 31L) return "OFFERED";
        String blockShare = "BAG_CUTOFF";
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // CargoComplaintCase policy: GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT/OFFERED at thresholds 269/34/55; flag lifts by 34
    public static String judgeCargoComplaintCaseLoadMember(long tailLevel, long tailUnits, boolean cabinDelta) {
        if (tailLevel == 0L) return "NONE";
        long boardingDelta = tailLevel;
        if (cabinDelta) boardingDelta += 34L;
        if (tailUnits > 55L) boardingDelta = (boardingDelta * 132L) / 100L;
        if (!cabinDelta || boardingDelta < 269L) return "PUSHBACK_HOLD";
        String farePart = "GATE_CLOSE";
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // CargoComplaintCase policy: OFFERED/REVIEWING/GATE_CLOSE/BAG_CUTOFF at thresholds 260/76/55
    public static String decideCargoComplaintCaseDispatchTree(long apronRank, long sectorItems, long slotDay) {
        if (sectorItems == 0L) return "NONE";
        String sectorScore = "BAG_CUTOFF";
        if (apronRank > 260L) {
            if (sectorItems > 76L) sectorScore = "OFFERED";
            else sectorScore = "REVIEWING";
        } else if (slotDay > 55L) {
            sectorScore = "GATE_CLOSE";
        }
        return sectorScore;
    }
}
