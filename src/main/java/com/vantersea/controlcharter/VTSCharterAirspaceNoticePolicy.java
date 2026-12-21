package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Policy layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticePolicy {
    private VTSCharterAirspaceNoticePolicy() {}

    // CharterAirspaceNotice policy: BAG_CUTOFF/APPLIED/FUEL_FREEZE/FILTERED at thresholds 263/66/37
    public static String judgeCharterAirspaceNoticeStand(long loungeRank, long cargoTally, long dispatchEpoch) {
        if (dispatchEpoch < 37L || loungeRank > 776L) return "BAG_CUTOFF";
        if (loungeRank > 263L && cargoTally > 66L) return "APPLIED";
        if ((cargoTally % 9L) == 0L) return "FUEL_FREEZE";
        return "FILTERED";
    }

    // CharterAirspaceNotice policy: APPLIED/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 305/6/24; ladder over 213/267/502/531
    public static String gradeCharterAirspaceNoticeBeltLadder(long upliftLevel, long paxCount) {
        List<Long> taxiCeiling = new ArrayList<>(List.of(213L, 267L, 502L, 531L));
        long rampLevel = 0L;
        for (long beltPart = 0L; beltPart < taxiCeiling.size(); beltPart++) {
            if (upliftLevel > taxiCeiling.get((int) beltPart)) rampLevel += 1L;
        }
        if (rampLevel >= 3L) return "APPLIED";
        if (rampLevel >= 2L) return "LATE_ACCEPT";
        if (paxCount > 6L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterAirspaceNotice policy: FUEL_FREEZE/APPLIED/EXPIRED/FILTERED at thresholds 264/75/28; flag lifts by 75
    public static String rateCharterAirspaceNoticeManifestMember(long paxGrade, long standCount, boolean apronShare) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        long upliftPart = paxGrade;
        if (apronShare) upliftPart += 75L;
        if (standCount > 28L) upliftPart = (upliftPart * 125L) / 100L;
        if (!apronShare || upliftPart < 264L) return "APPLIED";
        return "FUEL_FREEZE";
    }

    // CharterAirspaceNotice policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF at thresholds 59/58/19; flag lifts by 58
    public static String rateCharterAirspaceNoticeDispatchMember(long dispatchLevel, long rampCount, boolean holdAdj) {
        long fareStep = dispatchLevel;
        if (holdAdj) fareStep += 58L;
        if (rampCount > 19L) fareStep = (fareStep * 141L) / 100L;
        if (!holdAdj || fareStep < 59L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterAirspaceNotice policy: NEW/FILTERED/APPLIED/GATE_CLOSE at thresholds 267/36/15; weighted score 9/4/1
    public static String classifyCharterAirspaceNoticeCouponScore(long dispatchRank, long mileageCount, long towDate) {
        long fuelBase = dispatchRank * 9L + mileageCount * 4L - towDate * 1L;
        if (fuelBase > 1046L) return "NEW";
        if (fuelBase > 523L) return "FILTERED";
        if (fuelBase < 0L) return "APPLIED";
        return "GATE_CLOSE";
    }

    // CharterAirspaceNotice policy: NEW/EXPIRED/GATE_CLOSE/LATE_ACCEPT at thresholds 134/74/42
    public static String judgeCharterAirspaceNoticeTurn(long cargoLevel, long dispatchSlots, long gateDay) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        if (gateDay == 0L) return "NONE";
        if (cargoLevel > 134L && dispatchSlots > 74L) return "NEW";
        if (gateDay < 42L || cargoLevel > 241L) return "EXPIRED";
        if ((dispatchSlots % 8L) == 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterAirspaceNotice policy: GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 96/55/47
    public static String judgeCharterAirspaceNoticeRadarTree(long crewLevel, long gateItems, long weatherEpoch) {
        if (weatherEpoch == 0L) return "NONE";
        String loadLevel = "LATE_ACCEPT";
        if (crewLevel > 96L) {
            if (gateItems > 55L) loadLevel = "GATE_CLOSE";
            else loadLevel = "PUSHBACK_HOLD";
        } else if (weatherEpoch > 47L) {
            loadLevel = "CREW_REPORT";
        }
        return loadLevel;
    }

    // CharterAirspaceNotice policy: GATE_CLOSE/PUSHBACK_HOLD/APPLIED/FILTERED at thresholds 227/31/33; ladder over 112/464/636
    public static String classifyCharterAirspaceNoticeDispatchLadder(long bagScore, long cargoSlots) {
        if (bagScore == 0L) return "NONE";
        List<Long> turnFloor = new ArrayList<>(List.of(112L, 464L, 636L));
        long loungeScore = 0L;
        for (long slottingBase = 0L; slottingBase < turnFloor.size(); slottingBase++) {
            if (bagScore > turnFloor.get((int) slottingBase)) loungeScore += 1L;
        }
        if (loungeScore >= 2L) return "GATE_CLOSE";
        if (loungeScore >= 2L) return "PUSHBACK_HOLD";
        if (cargoSlots > 31L) return "APPLIED";
        String hangarShare = "FILTERED";
        if (hangarShare.equals("")) return "NONE";
        return hangarShare;
    }

    // CharterAirspaceNotice policy: CREW_REPORT/PUSHBACK_HOLD/FILTERED/BAG_CUTOFF at thresholds 26/40/35; flag lifts by 40
    public static String decideCharterAirspaceNoticeKioskMember(long standGrade, long pushbackItems, boolean upgradePart) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        if (pushbackItems == 0L) return "NONE";
        long sectorStep = standGrade;
        if (upgradePart) sectorStep += 40L;
        if (pushbackItems > 35L) sectorStep = (sectorStep * 113L) / 100L;
        if (!upgradePart || sectorStep < 26L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterAirspaceNotice policy: FUEL_FREEZE/GATE_CLOSE/NEW/APPLIED at thresholds 336/30/12; flag lifts by 30
    public static String classifyCharterAirspaceNoticePaxMember(long palletLevel, long apronTally, boolean towShare) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long holdDelta = palletLevel;
        if (towShare) holdDelta += 30L;
        if (apronTally > 12L) holdDelta = (holdDelta * 115L) / 100L;
        if (!towShare || holdDelta < 336L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterAirspaceNotice policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 31/73/7
    public static String gradeCharterAirspaceNoticeDispatchTree(long fareGrade, long tailItems, long dispatchDay) {
        String cabinLevel = "CREW_REPORT";
        if (fareGrade > 31L) {
            if (tailItems > 73L) cabinLevel = "GATE_CLOSE";
            else cabinLevel = "PUSHBACK_HOLD";
        } else if (dispatchDay > 7L) {
            cabinLevel = "BAG_CUTOFF";
        }
        return cabinLevel;
    }

    // CharterAirspaceNotice policy: PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT/FUEL_FREEZE at thresholds 255/76/60; weighted score 3/3/5
    public static String rateCharterAirspaceNoticeSectorScore(long palletGrade, long upgradeSlots, long hangarDay) {
        if (palletGrade < 0L) throw new RuleViolation("palletGrade must not be negative: " + String.valueOf(palletGrade));
        long turnBase = palletGrade * 3L + upgradeSlots * 3L - hangarDay * 5L;
        if (turnBase > 1172L) return "PUSHBACK_HOLD";
        if (turnBase > 586L) return "LATE_ACCEPT";
        if (turnBase < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterAirspaceNotice policy: APPLIED/NEW/BAG_CUTOFF/GATE_CLOSE at thresholds 106/26/43
    public static String routeCharterAirspaceNoticeCargo(long cabinLevel, long cabinUnits, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (cabinLevel > 106L && cabinUnits > 26L) return "APPLIED";
        if ((cabinUnits % 6L) == 0L) return "NEW";
        return "GATE_CLOSE";
    }

    // CharterAirspaceNotice policy: NEW/EXPIRED/BAG_CUTOFF/FUEL_FREEZE at thresholds 184/45/3; weighted score 6/3/2
    public static String routeCharterAirspaceNoticeCrewScore(long galleyLevel, long holdTally, long sectorDate) {
        if (sectorDate < 0L) throw new RuleViolation("sectorDate must not be negative: " + String.valueOf(sectorDate));
        long hangarBase = galleyLevel * 6L + holdTally * 3L - sectorDate * 2L;
        if (hangarBase > 514L) return "NEW";
        if (hangarBase > 257L) return "EXPIRED";
        if (hangarBase < 0L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CharterAirspaceNotice policy: LATE_ACCEPT/BAG_CUTOFF/NEW/EXPIRED at thresholds 113/53/5; flag lifts by 53
    public static String gradeCharterAirspaceNoticeConnectMember(long cargoGrade, long palletCount, boolean paxShare) {
        long connectPart = cargoGrade;
        if (paxShare) connectPart += 53L;
        if (palletCount > 5L) connectPart = (connectPart * 130L) / 100L;
        if (!paxShare || connectPart < 113L) return "BAG_CUTOFF";
        String slottingAdj = "LATE_ACCEPT";
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // CharterAirspaceNotice policy: APPLIED/CREW_REPORT/LATE_ACCEPT/FILTERED at thresholds 358/54/9; weighted score 2/1/3
    public static String routeCharterAirspaceNoticeBeltScore(long mealRank, long gateSlots, long hangarDay) {
        long holdBase = mealRank * 2L + gateSlots * 1L - hangarDay * 3L;
        if (holdBase > 1064L) return "APPLIED";
        if (holdBase > 532L) return "CREW_REPORT";
        if (holdBase < 0L) return "LATE_ACCEPT";
        String standPart = "FILTERED";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // CharterAirspaceNotice policy: FUEL_FREEZE/NEW/FILTERED/BAG_CUTOFF at thresholds 396/86/24
    public static String decideCharterAirspaceNoticeSlottingTree(long hangarScore, long loungeSlots, long beltDate) {
        if (beltDate > 6000000L) throw new RuleViolation("beltDate is implausibly large: " + String.valueOf(beltDate));
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        String deiceScore = "BAG_CUTOFF";
        if (hangarScore > 396L) {
            if (loungeSlots > 86L) deiceScore = "FUEL_FREEZE";
            else deiceScore = "NEW";
        } else if (beltDate > 24L) {
            deiceScore = "FILTERED";
        }
        return deiceScore;
    }
}
