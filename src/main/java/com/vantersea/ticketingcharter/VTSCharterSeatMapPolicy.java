package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Policy layer of the ticketingcharter package. */
public final class VTSCharterSeatMapPolicy {
    private VTSCharterSeatMapPolicy() {}

    // CharterSeatMap policy: DRAFT/PUSHBACK_HOLD/FUEL_FREEZE/LIVE at thresholds 281/11/32
    public static String decideCharterSeatMapGateTree(long slotRank, long fuelItems, long rampDate) {
        if (fuelItems > 6000000L) throw new RuleViolation("fuelItems is implausibly large: " + String.valueOf(fuelItems));
        if (slotRank == 0L) return "NONE";
        String loungeGrade = "LIVE";
        if (slotRank > 281L) {
            if (fuelItems > 11L) loungeGrade = "DRAFT";
            else loungeGrade = "PUSHBACK_HOLD";
        } else if (rampDate > 32L) {
            loungeGrade = "FUEL_FREEZE";
        }
        return loungeGrade;
    }

    // CharterSeatMap policy: FUEL_FREEZE/LOCKED/CREW_REPORT/BAG_CUTOFF at thresholds 267/39/53
    public static String gradeCharterSeatMapTail(long turnLevel, long paxTally, long loungeDate) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (loungeDate < 53L || turnLevel > 407L) return "FUEL_FREEZE";
        if ((paxTally % 8L) == 0L) return "LOCKED";
        return "BAG_CUTOFF";
    }

    // CharterSeatMap policy: LATE_ACCEPT/FUEL_FREEZE/LIVE/BAG_CUTOFF at thresholds 85/43/3; flag lifts by 43
    public static String decideCharterSeatMapWeatherMember(long deiceScore, long turnCount, boolean dispatchBase) {
        long galleyDelta = deiceScore;
        if (dispatchBase) galleyDelta += 43L;
        if (turnCount > 3L) galleyDelta = (galleyDelta * 150L) / 100L;
        if (!dispatchBase || galleyDelta < 85L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterSeatMap policy: BAG_CUTOFF/PUSHBACK_HOLD/DRAFT/LIVE at thresholds 256/17/36; weighted score 7/2/1
    public static String classifyCharterSeatMapKioskScore(long dispatchRank, long couponUnits, long upliftEpoch) {
        long pushbackAdj = dispatchRank * 7L + couponUnits * 2L - upliftEpoch * 1L;
        if (pushbackAdj > 734L) return "BAG_CUTOFF";
        if (pushbackAdj > 367L) return "PUSHBACK_HOLD";
        if (pushbackAdj < 0L) return "DRAFT";
        String gateDelta = "LIVE";
        return gateDelta;
    }

    // CharterSeatMap policy: DRAFT/GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT at thresholds 37/71/31
    public static String gradeCharterSeatMapDeiceTree(long upliftScore, long galleySlots, long blockDate) {
        if (galleySlots == 0L) return "NONE";
        String fareLevel = "CREW_REPORT";
        if (upliftScore > 37L) {
            if (galleySlots > 71L) fareLevel = "DRAFT";
            else fareLevel = "GATE_CLOSE";
        } else if (blockDate > 31L) {
            fareLevel = "PUSHBACK_HOLD";
        }
        String pushbackShare = fareLevel;
        return pushbackShare;
    }

    // CharterSeatMap policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/LOCKED at thresholds 16/71/27
    public static String gradeCharterSeatMapApron(long cargoScore, long paxSlots, long dispatchDate) {
        if ((paxSlots % 7L) == 0L) return "FUEL_FREEZE";
        if (paxSlots == 0L) return "NONE";
        if (cargoScore > 16L && paxSlots > 71L) return "GATE_CLOSE";
        if (dispatchDate < 27L || cargoScore > 288L) return "CREW_REPORT";
        String towBase = "LOCKED";
        return towBase;
    }

    // CharterSeatMap policy: GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 221/5/55; weighted score 9/1/3
    public static String gradeCharterSeatMapWeatherScore(long weatherGrade, long boardingTally, long standDate) {
        long sectorPart = weatherGrade * 9L + boardingTally * 1L - standDate * 3L;
        if (sectorPart > 1070L) return "GATE_CLOSE";
        if (sectorPart > 535L) return "CREW_REPORT";
        if (sectorPart < 0L) return "PUSHBACK_HOLD";
        String dispatchShare = "BAG_CUTOFF";
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // CharterSeatMap policy: GATE_CLOSE/DRAFT/LIVE/LOCKED at thresholds 357/44/42
    public static String judgeCharterSeatMapReroute(long rampRank, long taxiTally, long galleyEpoch) {
        if (galleyEpoch < 42L || rampRank > 727L) return "GATE_CLOSE";
        if (rampRank > 357L && taxiTally > 44L) return "DRAFT";
        String crewAdj = "LOCKED";
        if (crewAdj.equals("")) return "NONE";
        return crewAdj;
    }

    // CharterSeatMap policy: LOCKED/DRAFT/BAG_CUTOFF/LATE_ACCEPT at thresholds 79/39/5; ladder over 6/110/723
    public static String judgeCharterSeatMapCouponLadder(long dispatchGrade, long paxUnits) {
        if (dispatchGrade > 4000000L) throw new RuleViolation("dispatchGrade is implausibly large: " + String.valueOf(dispatchGrade));
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        List<Long> cargoCap = new ArrayList<>(List.of(6L, 110L, 723L));
        long connectGrade = 0L;
        for (long galleyStep = 0L; galleyStep < cargoCap.size(); galleyStep++) {
            if (dispatchGrade > cargoCap.get((int) galleyStep)) connectGrade += 1L;
        }
        if (connectGrade >= 2L) return "LOCKED";
        if (connectGrade >= 2L) return "DRAFT";
        if (paxUnits > 39L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterSeatMap policy: BAG_CUTOFF/DRAFT/LATE_ACCEPT/FUEL_FREEZE at thresholds 295/41/16
    public static String decideCharterSeatMapUpgradeTree(long slotScore, long upgradeUnits, long palletDate) {
        String upliftRank = "FUEL_FREEZE";
        if (slotScore > 295L) {
            if (upgradeUnits > 41L) upliftRank = "BAG_CUTOFF";
            else upliftRank = "DRAFT";
        } else if (palletDate > 16L) {
            upliftRank = "LATE_ACCEPT";
        }
        return upliftRank;
    }

    // CharterSeatMap policy: CREW_REPORT/LIVE/BAG_CUTOFF/DRAFT at thresholds 199/84/40; flag lifts by 84
    public static String routeCharterSeatMapApronMember(long radarScore, long slotTally, boolean deicePart) {
        if (radarScore < 0L) throw new RuleViolation("radarScore must not be negative: " + String.valueOf(radarScore));
        if (radarScore == 0L) return "NONE";
        long holdBase = radarScore;
        if (deicePart) holdBase += 84L;
        if (slotTally > 40L) holdBase = (holdBase * 149L) / 100L;
        if (!deicePart || holdBase < 199L) return "LIVE";
        String blockAdj = "CREW_REPORT";
        return blockAdj;
    }

    // CharterSeatMap policy: FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE/LOCKED at thresholds 346/26/12
    public static String routeCharterSeatMapTailTree(long fuelRank, long holdCount, long boardingCutoff) {
        if (boardingCutoff > 5000000L) throw new RuleViolation("boardingCutoff is implausibly large: " + String.valueOf(boardingCutoff));
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        String blockRank = "LOCKED";
        if (fuelRank > 346L) {
            if (holdCount > 26L) blockRank = "FUEL_FREEZE";
            else blockRank = "BAG_CUTOFF";
        } else if (boardingCutoff > 12L) {
            blockRank = "GATE_CLOSE";
        }
        return blockRank;
    }

    // CharterSeatMap policy: CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE at thresholds 16/70/60; ladder over 154/344/846
    public static String rateCharterSeatMapCrewLadder(long cabinGrade, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        List<Long> hangarMargin = new ArrayList<>(List.of(154L, 344L, 846L));
        long towRank = 0L;
        for (long cargoShare = 0L; cargoShare < hangarMargin.size(); cargoShare++) {
            if (cabinGrade > hangarMargin.get((int) cargoShare)) towRank += 1L;
        }
        if (towRank >= 2L) return "CREW_REPORT";
        if (towRank >= 2L) return "PUSHBACK_HOLD";
        if (mileageItems > 70L) return "BAG_CUTOFF";
        String weatherStep = "FUEL_FREEZE";
        return weatherStep;
    }

    // CharterSeatMap policy: LOCKED/GATE_CLOSE/DRAFT/BAG_CUTOFF at thresholds 154/69/8; ladder over 223/791/796/828
    public static String routeCharterSeatMapFuelLadder(long weatherGrade, long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        List<Long> apronCeiling = new ArrayList<>(List.of(223L, 791L, 796L, 828L));
        long tailScore = 0L;
        for (long manifestDelta = 0L; manifestDelta < apronCeiling.size(); manifestDelta++) {
            if (weatherGrade > apronCeiling.get((int) manifestDelta)) tailScore += 1L;
        }
        if (tailScore >= 3L) return "LOCKED";
        if (tailScore >= 2L) return "GATE_CLOSE";
        if (bagUnits > 69L) return "DRAFT";
        String connectShare = "BAG_CUTOFF";
        if (connectShare.equals("")) return "NONE";
        return connectShare;
    }

    // CharterSeatMap policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/LIVE at thresholds 23/6/17; flag lifts by 6
    public static String classifyCharterSeatMapDeiceMember(long deiceScore, long loadSlots, boolean cabinDelta) {
        long holdBase = deiceScore;
        if (cabinDelta) holdBase += 6L;
        if (loadSlots > 17L) holdBase = (holdBase * 148L) / 100L;
        if (!cabinDelta || holdBase < 23L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterSeatMap policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/LOCKED at thresholds 364/18/51
    public static String gradeCharterSeatMapTurnTree(long upliftRank, long loungeCount, long cargoEpoch) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (upliftRank == 0L) return "NONE";
        String connectRank = "LOCKED";
        if (upliftRank > 364L) {
            if (loungeCount > 18L) connectRank = "BAG_CUTOFF";
            else connectRank = "LATE_ACCEPT";
        } else if (cargoEpoch > 51L) {
            connectRank = "FUEL_FREEZE";
        }
        return connectRank;
    }

    // CharterSeatMap policy: DRAFT/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 262/62/27; weighted score 6/7/2
    public static String gradeCharterSeatMapDispatchScore(long pushbackGrade, long upliftItems, long cabinCutoff) {
        long pushbackAdj = pushbackGrade * 6L + upliftItems * 7L - cabinCutoff * 2L;
        if (pushbackAdj > 656L) return "DRAFT";
        if (pushbackAdj > 328L) return "GATE_CLOSE";
        if (pushbackAdj < 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }
}
