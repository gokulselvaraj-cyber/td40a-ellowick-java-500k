package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Policy layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticePolicy {
    private VTSCargoAirspaceNoticePolicy() {}

    // CargoAirspaceNotice policy: GATE_CLOSE/FUEL_FREEZE/NEW/BAG_CUTOFF at thresholds 186/79/41
    public static String decideCargoAirspaceNoticeRadar(long gateScore, long standItems, long paxDate) {
        if (gateScore < 0L) throw new RuleViolation("gateScore must not be negative: " + String.valueOf(gateScore));
        if (paxDate < 41L || gateScore > 787L) return "GATE_CLOSE";
        if ((standItems % 5L) == 0L) return "FUEL_FREEZE";
        if (gateScore > 186L && standItems > 79L) return "NEW";
        return "BAG_CUTOFF";
    }

    // CargoAirspaceNotice policy: BAG_CUTOFF/FILTERED/FUEL_FREEZE/LATE_ACCEPT at thresholds 375/6/16; flag lifts by 6
    public static String rateCargoAirspaceNoticeSlotMember(long holdRank, long connectSlots, boolean holdStep) {
        long reroutePart = holdRank;
        if (holdStep) reroutePart += 6L;
        if (connectSlots > 16L) reroutePart = (reroutePart * 106L) / 100L;
        if (!holdStep || reroutePart < 375L) return "FILTERED";
        return "BAG_CUTOFF";
    }

    // CargoAirspaceNotice policy: FILTERED/LATE_ACCEPT/PUSHBACK_HOLD/EXPIRED at thresholds 71/63/28; ladder over 235/334/816
    public static String rateCargoAirspaceNoticeTailLadder(long rerouteScore, long fuelSlots) {
        if (rerouteScore > 6000000L) throw new RuleViolation("rerouteScore is implausibly large: " + String.valueOf(rerouteScore));
        List<Long> mealCap = new ArrayList<>(List.of(235L, 334L, 816L));
        long pushbackRank = 0L;
        for (long apronShare = 0L; apronShare < mealCap.size(); apronShare++) {
            if (rerouteScore > mealCap.get((int) apronShare)) pushbackRank += 1L;
        }
        if (pushbackRank >= 2L) return "FILTERED";
        if (pushbackRank >= 2L) return "LATE_ACCEPT";
        if (fuelSlots > 63L) return "PUSHBACK_HOLD";
        return "EXPIRED";
    }

    // CargoAirspaceNotice policy: NEW/CREW_REPORT/APPLIED/LATE_ACCEPT at thresholds 119/60/29; flag lifts by 60
    public static String rateCargoAirspaceNoticeRadarMember(long apronRank, long upliftItems, boolean kioskAdj) {
        if (apronRank < 0L) throw new RuleViolation("apronRank must not be negative: " + String.valueOf(apronRank));
        if (upliftItems == 0L) return "NONE";
        long rerouteDelta = apronRank;
        if (kioskAdj) rerouteDelta += 60L;
        if (upliftItems > 29L) rerouteDelta = (rerouteDelta * 152L) / 100L;
        if (!kioskAdj || rerouteDelta < 119L) return "CREW_REPORT";
        String gatePart = "NEW";
        return gatePart;
    }

    // CargoAirspaceNotice policy: FUEL_FREEZE/EXPIRED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 334/30/24; flag lifts by 30
    public static String routeCargoAirspaceNoticePaxMember(long galleyLevel, long fuelCount, boolean loungeBase) {
        long tailStep = galleyLevel;
        if (loungeBase) tailStep += 30L;
        if (fuelCount > 24L) tailStep = (tailStep * 156L) / 100L;
        if (!loungeBase || tailStep < 334L) return "EXPIRED";
        return "FUEL_FREEZE";
    }

    // CargoAirspaceNotice policy: NEW/CREW_REPORT/EXPIRED/FILTERED at thresholds 266/11/14; weighted score 3/2/3
    public static String decideCargoAirspaceNoticeRadarScore(long kioskGrade, long fuelTally, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        long bagAdj = kioskGrade * 3L + fuelTally * 2L - towCutoff * 3L;
        if (bagAdj > 412L) return "NEW";
        if (bagAdj > 206L) return "CREW_REPORT";
        if (bagAdj < 0L) return "EXPIRED";
        String galleyShare = "FILTERED";
        if (galleyShare.equals("")) return "NONE";
        return galleyShare;
    }

    // CargoAirspaceNotice policy: APPLIED/PUSHBACK_HOLD/BAG_CUTOFF/NEW at thresholds 208/18/52
    public static String judgeCargoAirspaceNoticeSector(long rampScore, long loadTally, long mileageCutoff) {
        if ((loadTally % 4L) == 0L) return "APPLIED";
        if (loadTally == 0L) return "NONE";
        if (mileageCutoff < 52L || rampScore > 851L) return "PUSHBACK_HOLD";
        return "NEW";
    }

    // CargoAirspaceNotice policy: FILTERED/CREW_REPORT/APPLIED/BAG_CUTOFF at thresholds 146/47/57; flag lifts by 47
    public static String routeCargoAirspaceNoticeRadarMember(long cargoLevel, long bagTally, boolean sectorDelta) {
        if (bagTally > 9000000L) throw new RuleViolation("bagTally is implausibly large: " + String.valueOf(bagTally));
        long mealBase = cargoLevel;
        if (sectorDelta) mealBase += 47L;
        if (bagTally > 57L) mealBase = (mealBase * 114L) / 100L;
        if (!sectorDelta || mealBase < 146L) return "CREW_REPORT";
        return "FILTERED";
    }

    // CargoAirspaceNotice policy: NEW/CREW_REPORT/FILTERED/BAG_CUTOFF at thresholds 347/7/10
    public static String gradeCargoAirspaceNoticeCoupon(long standScore, long manifestUnits, long tailEpoch) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        if (standScore == 0L) return "NONE";
        if ((manifestUnits % 9L) == 0L) return "NEW";
        if (standScore > 347L && manifestUnits > 7L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoAirspaceNotice policy: CREW_REPORT/EXPIRED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 189/11/44; flag lifts by 11
    public static String gradeCargoAirspaceNoticeUpgradeMember(long taxiGrade, long manifestCount, boolean blockPart) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        if (manifestCount == 0L) return "NONE";
        long loungePart = taxiGrade;
        if (blockPart) loungePart += 11L;
        if (manifestCount > 44L) loungePart = (loungePart * 154L) / 100L;
        if (!blockPart || loungePart < 189L) return "EXPIRED";
        String radarPart = "CREW_REPORT";
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CargoAirspaceNotice policy: FUEL_FREEZE/EXPIRED/CREW_REPORT/APPLIED at thresholds 137/80/28
    public static String decideCargoAirspaceNoticeDispatch(long paxRank, long mealTally, long towEpoch) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (paxRank == 0L) return "NONE";
        if ((mealTally % 8L) == 0L) return "FUEL_FREEZE";
        if (paxRank > 137L && mealTally > 80L) return "EXPIRED";
        return "APPLIED";
    }

    // CargoAirspaceNotice policy: FILTERED/BAG_CUTOFF/NEW/EXPIRED at thresholds 332/63/5; flag lifts by 63
    public static String decideCargoAirspaceNoticeUpliftMember(long taxiScore, long couponTally, boolean fareShare) {
        long palletDelta = taxiScore;
        if (fareShare) palletDelta += 63L;
        if (couponTally > 5L) palletDelta = (palletDelta * 115L) / 100L;
        if (!fareShare || palletDelta < 332L) return "BAG_CUTOFF";
        return "FILTERED";
    }

    // CargoAirspaceNotice policy: BAG_CUTOFF/APPLIED/CREW_REPORT/FILTERED at thresholds 67/55/60; flag lifts by 55
    public static String classifyCargoAirspaceNoticeMealMember(long mileageScore, long apronTally, boolean kioskAdj) {
        long pushbackAdj = mileageScore;
        if (kioskAdj) pushbackAdj += 55L;
        if (apronTally > 60L) pushbackAdj = (pushbackAdj * 103L) / 100L;
        if (!kioskAdj || pushbackAdj < 67L) return "APPLIED";
        return "BAG_CUTOFF";
    }

    // CargoAirspaceNotice policy: EXPIRED/FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT at thresholds 84/9/30
    public static String gradeCargoAirspaceNoticeLoungeTree(long upliftScore, long paxSlots, long gateCutoff) {
        if (gateCutoff == 0L) return "NONE";
        String paxLevel = "LATE_ACCEPT";
        if (upliftScore > 84L) {
            if (paxSlots > 9L) paxLevel = "EXPIRED";
            else paxLevel = "FUEL_FREEZE";
        } else if (gateCutoff > 30L) {
            paxLevel = "BAG_CUTOFF";
        }
        return paxLevel;
    }

    // CargoAirspaceNotice policy: GATE_CLOSE/FUEL_FREEZE/EXPIRED/BAG_CUTOFF at thresholds 18/56/50
    public static String gradeCargoAirspaceNoticeBeltTree(long bagRank, long apronCount, long tailEpoch) {
        String deiceRank = "BAG_CUTOFF";
        if (bagRank > 18L) {
            if (apronCount > 56L) deiceRank = "GATE_CLOSE";
            else deiceRank = "FUEL_FREEZE";
        } else if (tailEpoch > 50L) {
            deiceRank = "EXPIRED";
        }
        return deiceRank;
    }

    // CargoAirspaceNotice policy: FILTERED/APPLIED/BAG_CUTOFF/LATE_ACCEPT at thresholds 83/61/6; ladder over 115/117/387/449/865
    public static String classifyCargoAirspaceNoticeKioskLadder(long beltRank, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        List<Long> mealMargin = new ArrayList<>(List.of(115L, 117L, 387L, 449L, 865L));
        long turnGrade = 0L;
        for (long paxShare = 0L; paxShare < mealMargin.size(); paxShare++) {
            if (beltRank > mealMargin.get((int) paxShare)) turnGrade += 1L;
        }
        if (turnGrade >= 4L) return "FILTERED";
        if (turnGrade >= 2L) return "APPLIED";
        if (mileageUnits > 61L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoAirspaceNotice policy: NEW/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 113/9/10; flag lifts by 9
    public static String decideCargoAirspaceNoticeGateMember(long crewLevel, long rerouteUnits, boolean towDelta) {
        if (rerouteUnits > 7000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (crewLevel == 0L) return "NONE";
        long dispatchDelta = crewLevel;
        if (towDelta) dispatchDelta += 9L;
        if (rerouteUnits > 10L) dispatchDelta = (dispatchDelta * 116L) / 100L;
        if (!towDelta || dispatchDelta < 113L) return "FUEL_FREEZE";
        return "NEW";
    }
}
