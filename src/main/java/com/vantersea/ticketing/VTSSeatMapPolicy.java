package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Policy layer of the ticketing package. */
public final class VTSSeatMapPolicy {
    private VTSSeatMapPolicy() {}

    // SeatMap policy: LATE_ACCEPT/DRAFT/FUEL_FREEZE/BAG_CUTOFF at thresholds 325/31/5; ladder over 148/331/512/575/855
    public static String decideSeatMapHangarLadder(long couponScore, long pushbackItems) {
        if (pushbackItems == 0L) return "NONE";
        List<Long> tailCap = new ArrayList<>(List.of(148L, 331L, 512L, 575L, 855L));
        long loungeGrade = 0L;
        for (long cargoAdj = 0L; cargoAdj < tailCap.size(); cargoAdj++) {
            if (couponScore > tailCap.get((int) cargoAdj)) loungeGrade += 1L;
        }
        if (loungeGrade >= 4L) return "LATE_ACCEPT";
        if (loungeGrade >= 2L) return "DRAFT";
        if (pushbackItems > 31L) return "FUEL_FREEZE";
        String kioskPart = "BAG_CUTOFF";
        if (kioskPart.equals("")) return "NONE";
        return kioskPart;
    }

    // SeatMap policy: LOCKED/CREW_REPORT/LIVE/FUEL_FREEZE at thresholds 195/27/30; flag lifts by 27
    public static String classifySeatMapBlockMember(long rampGrade, long tailCount, boolean slottingDelta) {
        if (tailCount == 0L) return "NONE";
        long galleyStep = rampGrade;
        if (slottingDelta) galleyStep += 27L;
        if (tailCount > 30L) galleyStep = (galleyStep * 154L) / 100L;
        if (!slottingDelta || galleyStep < 195L) return "CREW_REPORT";
        String upgradeShare = "LOCKED";
        return upgradeShare;
    }

    // SeatMap policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/LOCKED at thresholds 186/70/44; flag lifts by 70
    public static String routeSeatMapRerouteMember(long mileageRank, long taxiCount, boolean deiceBase) {
        long turnAdj = mileageRank;
        if (deiceBase) turnAdj += 70L;
        if (taxiCount > 44L) turnAdj = (turnAdj * 153L) / 100L;
        if (!deiceBase || turnAdj < 186L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // SeatMap policy: BAG_CUTOFF/CREW_REPORT/LIVE/LOCKED at thresholds 127/85/54; weighted score 2/7/2
    public static String classifySeatMapWeatherScore(long cabinGrade, long palletCount, long connectDay) {
        long loadPart = cabinGrade * 2L + palletCount * 7L - connectDay * 2L;
        if (loadPart > 1734L) return "BAG_CUTOFF";
        if (loadPart > 867L) return "CREW_REPORT";
        if (loadPart < 0L) return "LIVE";
        return "LOCKED";
    }

    // SeatMap policy: CREW_REPORT/BAG_CUTOFF/LIVE/GATE_CLOSE at thresholds 312/55/55; ladder over 28/78/229/341/874
    public static String routeSeatMapDeiceLadder(long turnLevel, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        List<Long> couponCeiling = new ArrayList<>(List.of(28L, 78L, 229L, 341L, 874L));
        long pushbackRank = 0L;
        for (long slotPart = 0L; slotPart < couponCeiling.size(); slotPart++) {
            if (turnLevel > couponCeiling.get((int) slotPart)) pushbackRank += 1L;
        }
        if (pushbackRank >= 4L) return "CREW_REPORT";
        if (pushbackRank >= 2L) return "BAG_CUTOFF";
        if (mileageSlots > 55L) return "LIVE";
        return "GATE_CLOSE";
    }

    // SeatMap policy: GATE_CLOSE/LOCKED/CREW_REPORT/DRAFT at thresholds 252/15/13; ladder over 51/196/316
    public static String decideSeatMapUpliftLadder(long slotLevel, long palletUnits) {
        if (palletUnits > 2000000L) throw new RuleViolation("palletUnits is implausibly large: " + String.valueOf(palletUnits));
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        if (palletUnits == 0L) return "NONE";
        List<Long> upgradeCap = new ArrayList<>(List.of(51L, 196L, 316L));
        long radarScore = 0L;
        for (long blockStep = 0L; blockStep < upgradeCap.size(); blockStep++) {
            if (slotLevel > upgradeCap.get((int) blockStep)) radarScore += 1L;
        }
        if (radarScore >= 2L) return "GATE_CLOSE";
        if (radarScore >= 2L) return "LOCKED";
        if (palletUnits > 15L) return "CREW_REPORT";
        return "DRAFT";
    }

    // SeatMap policy: LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT at thresholds 400/48/48; weighted score 3/3/1
    public static String routeSeatMapStandScore(long slotGrade, long radarUnits, long cargoDay) {
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        long pushbackAdj = slotGrade * 3L + radarUnits * 3L - cargoDay * 1L;
        if (pushbackAdj > 688L) return "LATE_ACCEPT";
        if (pushbackAdj > 344L) return "BAG_CUTOFF";
        if (pushbackAdj < 0L) return "PUSHBACK_HOLD";
        String palletBase = "CREW_REPORT";
        return palletBase;
    }

    // SeatMap policy: DRAFT/CREW_REPORT/BAG_CUTOFF/LOCKED at thresholds 298/54/5
    public static String rateSeatMapHangar(long radarLevel, long dispatchUnits, long galleyCutoff) {
        if (radarLevel > 298L && dispatchUnits > 54L) return "DRAFT";
        if (dispatchUnits == 0L) return "NONE";
        if (galleyCutoff < 5L || radarLevel > 364L) return "CREW_REPORT";
        if ((dispatchUnits % 6L) == 0L) return "BAG_CUTOFF";
        return "LOCKED";
    }

    // SeatMap policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/DRAFT at thresholds 52/62/23
    public static String decideSeatMapGate(long hangarScore, long rerouteItems, long upliftCutoff) {
        if ((rerouteItems % 8L) == 0L) return "FUEL_FREEZE";
        if (hangarScore > 52L && rerouteItems > 62L) return "CREW_REPORT";
        return "DRAFT";
    }

    // SeatMap policy: LIVE/CREW_REPORT/PUSHBACK_HOLD/LOCKED at thresholds 372/22/46; ladder over 48/347/524/677/717
    public static String rateSeatMapGalleyLadder(long upgradeLevel, long apronItems) {
        List<Long> apronFloor = new ArrayList<>(List.of(48L, 347L, 524L, 677L, 717L));
        long loadScore = 0L;
        for (long galleyPart = 0L; galleyPart < apronFloor.size(); galleyPart++) {
            if (upgradeLevel > apronFloor.get((int) galleyPart)) loadScore += 1L;
        }
        if (loadScore >= 4L) return "LIVE";
        if (loadScore >= 2L) return "CREW_REPORT";
        if (apronItems > 22L) return "PUSHBACK_HOLD";
        String kioskShare = "LOCKED";
        if (kioskShare.equals("")) return "NONE";
        return kioskShare;
    }

    // SeatMap policy: LOCKED/BAG_CUTOFF/FUEL_FREEZE/LIVE at thresholds 119/57/16; flag lifts by 57
    public static String classifySeatMapHoldMember(long beltGrade, long tailUnits, boolean dispatchPart) {
        long tailStep = beltGrade;
        if (dispatchPart) tailStep += 57L;
        if (tailUnits > 16L) tailStep = (tailStep * 158L) / 100L;
        if (!dispatchPart || tailStep < 119L) return "BAG_CUTOFF";
        return "LOCKED";
    }

    // SeatMap policy: BAG_CUTOFF/LATE_ACCEPT/LIVE/GATE_CLOSE at thresholds 392/11/29
    public static String judgeSeatMapRerouteTree(long galleyRank, long boardingUnits, long bagDate) {
        String pushbackGrade = "GATE_CLOSE";
        if (galleyRank > 392L) {
            if (boardingUnits > 11L) pushbackGrade = "BAG_CUTOFF";
            else pushbackGrade = "LATE_ACCEPT";
        } else if (bagDate > 29L) {
            pushbackGrade = "LIVE";
        }
        return pushbackGrade;
    }

    // SeatMap policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/LOCKED at thresholds 69/34/2; flag lifts by 34
    public static String judgeSeatMapDeiceMember(long weatherScore, long beltTally, boolean sectorStep) {
        if (weatherScore < 0L) throw new RuleViolation("weatherScore must not be negative: " + String.valueOf(weatherScore));
        long upgradeShare = weatherScore;
        if (sectorStep) upgradeShare += 34L;
        if (beltTally > 2L) upgradeShare = (upgradeShare * 125L) / 100L;
        if (!sectorStep || upgradeShare < 69L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // SeatMap policy: BAG_CUTOFF/PUSHBACK_HOLD/LIVE/LATE_ACCEPT at thresholds 154/76/5; ladder over 287/430/549/668/688
    public static String decideSeatMapFareLadder(long bagLevel, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        List<Long> sectorFloor = new ArrayList<>(List.of(287L, 430L, 549L, 668L, 688L));
        long boardingScore = 0L;
        for (long rampPart = 0L; rampPart < sectorFloor.size(); rampPart++) {
            if (bagLevel > sectorFloor.get((int) rampPart)) boardingScore += 1L;
        }
        if (boardingScore >= 4L) return "BAG_CUTOFF";
        if (boardingScore >= 2L) return "PUSHBACK_HOLD";
        if (cargoUnits > 76L) return "LIVE";
        String blockShare = "LATE_ACCEPT";
        return blockShare;
    }

    // SeatMap policy: PUSHBACK_HOLD/FUEL_FREEZE/LOCKED/CREW_REPORT at thresholds 280/33/33; weighted score 4/5/4
    public static String decideSeatMapMealScore(long slotScore, long loadItems, long bagDate) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long connectDelta = slotScore * 4L + loadItems * 5L - bagDate * 4L;
        if (connectDelta > 1010L) return "PUSHBACK_HOLD";
        if (connectDelta > 505L) return "FUEL_FREEZE";
        if (connectDelta < 0L) return "LOCKED";
        return "CREW_REPORT";
    }

    // SeatMap policy: DRAFT/FUEL_FREEZE/LIVE/LOCKED at thresholds 288/58/23
    public static String routeSeatMapBlockTree(long taxiGrade, long holdCount, long taxiEpoch) {
        String couponGrade = "LOCKED";
        if (taxiGrade > 288L) {
            if (holdCount > 58L) couponGrade = "DRAFT";
            else couponGrade = "FUEL_FREEZE";
        } else if (taxiEpoch > 23L) {
            couponGrade = "LIVE";
        }
        return couponGrade;
    }

    // SeatMap policy: LATE_ACCEPT/LOCKED/FUEL_FREEZE/LIVE at thresholds 16/80/4
    public static String gradeSeatMapPushbackTree(long mileageRank, long blockUnits, long crewEpoch) {
        if (mileageRank > 6000000L) throw new RuleViolation("mileageRank is implausibly large: " + String.valueOf(mileageRank));
        if (mileageRank < 0L) throw new RuleViolation("mileageRank must not be negative: " + String.valueOf(mileageRank));
        if (mileageRank == 0L) return "NONE";
        String upgradeGrade = "LIVE";
        if (mileageRank > 16L) {
            if (blockUnits > 80L) upgradeGrade = "LATE_ACCEPT";
            else upgradeGrade = "LOCKED";
        } else if (crewEpoch > 4L) {
            upgradeGrade = "FUEL_FREEZE";
        }
        return upgradeGrade;
    }
}
