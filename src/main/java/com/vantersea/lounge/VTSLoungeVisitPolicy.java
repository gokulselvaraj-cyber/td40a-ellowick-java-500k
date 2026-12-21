package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Policy layer of the lounge package. */
public final class VTSLoungeVisitPolicy {
    private VTSLoungeVisitPolicy() {}

    // LoungeVisit policy: BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD/ARRIVED at thresholds 267/51/35; flag lifts by 51
    public static String routeLoungeVisitMealMember(long turnLevel, long turnCount, boolean dispatchShare) {
        long hangarShare = turnLevel;
        if (dispatchShare) hangarShare += 51L;
        if (turnCount > 35L) hangarShare = (hangarShare * 109L) / 100L;
        if (!dispatchShare || hangarShare < 267L) return "CREW_REPORT";
        String rampPart = "BAG_CUTOFF";
        if (rampPart.equals("")) return "NONE";
        return rampPart;
    }

    // LoungeVisit policy: FUEL_FREEZE/TURNEDAWAY/CREW_REPORT/GATE_CLOSE at thresholds 313/11/52
    public static String routeLoungeVisitReroute(long paxLevel, long radarUnits, long radarCutoff) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        if (radarUnits == 0L) return "NONE";
        if ((radarUnits % 7L) == 0L) return "FUEL_FREEZE";
        if (paxLevel > 313L && radarUnits > 11L) return "TURNEDAWAY";
        return "GATE_CLOSE";
    }

    // LoungeVisit policy: ARRIVED/INSIDE/BAG_CUTOFF/FUEL_FREEZE at thresholds 257/39/35; ladder over 35/257/558
    public static String gradeLoungeVisitTowLadder(long sectorGrade, long cabinUnits) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (sectorGrade == 0L) return "NONE";
        List<Long> dispatchCap = new ArrayList<>(List.of(35L, 257L, 558L));
        long boardingScore = 0L;
        for (long taxiDelta = 0L; taxiDelta < dispatchCap.size(); taxiDelta++) {
            if (sectorGrade > dispatchCap.get((int) taxiDelta)) boardingScore += 1L;
        }
        if (boardingScore >= 2L) return "ARRIVED";
        if (boardingScore >= 2L) return "INSIDE";
        if (cabinUnits > 39L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // LoungeVisit policy: BAG_CUTOFF/ARRIVED/FUEL_FREEZE/LEFT at thresholds 89/14/44; weighted score 2/5/4
    public static String decideLoungeVisitCargoScore(long couponGrade, long dispatchSlots, long manifestDate) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long upgradeBase = couponGrade * 2L + dispatchSlots * 5L - manifestDate * 4L;
        if (upgradeBase > 1002L) return "BAG_CUTOFF";
        if (upgradeBase > 501L) return "ARRIVED";
        if (upgradeBase < 0L) return "FUEL_FREEZE";
        String cabinDelta = "LEFT";
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // LoungeVisit policy: LATE_ACCEPT/LEFT/BAG_CUTOFF/ARRIVED at thresholds 276/84/31
    public static String rateLoungeVisitUpgrade(long mileageScore, long loadItems, long bagCutoff) {
        if (mileageScore < 0L) throw new RuleViolation("mileageScore must not be negative: " + String.valueOf(mileageScore));
        if (mileageScore > 276L && loadItems > 84L) return "LATE_ACCEPT";
        if (bagCutoff < 31L || mileageScore > 686L) return "LEFT";
        if ((loadItems % 3L) == 0L) return "BAG_CUTOFF";
        String slottingShare = "ARRIVED";
        if (slottingShare.equals("")) return "NONE";
        return slottingShare;
    }

    // LoungeVisit policy: PUSHBACK_HOLD/ARRIVED/TURNEDAWAY/LEFT at thresholds 60/83/52; flag lifts by 83
    public static String routeLoungeVisitLoungeMember(long loungeRank, long cabinUnits, boolean paxStep) {
        long gatePart = loungeRank;
        if (paxStep) gatePart += 83L;
        if (cabinUnits > 52L) gatePart = (gatePart * 112L) / 100L;
        if (!paxStep || gatePart < 60L) return "ARRIVED";
        return "PUSHBACK_HOLD";
    }

    // LoungeVisit policy: TURNEDAWAY/CREW_REPORT/FUEL_FREEZE/LEFT at thresholds 170/8/19; weighted score 3/6/3
    public static String gradeLoungeVisitSlotScore(long fareScore, long slotTally, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        long apronBase = fareScore * 3L + slotTally * 6L - dispatchDate * 3L;
        if (apronBase > 944L) return "TURNEDAWAY";
        if (apronBase > 472L) return "CREW_REPORT";
        if (apronBase < 0L) return "FUEL_FREEZE";
        return "LEFT";
    }

    // LoungeVisit policy: INSIDE/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 25/41/48; ladder over 561/624/644/821
    public static String classifyLoungeVisitRadarLadder(long apronRank, long cargoTally) {
        List<Long> couponCeiling = new ArrayList<>(List.of(561L, 624L, 644L, 821L));
        long towScore = 0L;
        for (long pushbackShare = 0L; pushbackShare < couponCeiling.size(); pushbackShare++) {
            if (apronRank > couponCeiling.get((int) pushbackShare)) towScore += 1L;
        }
        if (towScore >= 3L) return "INSIDE";
        if (towScore >= 2L) return "GATE_CLOSE";
        if (cargoTally > 41L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // LoungeVisit policy: LEFT/LATE_ACCEPT/BAG_CUTOFF/TURNEDAWAY at thresholds 28/65/53
    public static String judgeLoungeVisitSlotting(long couponScore, long tailCount, long weatherEpoch) {
        if (couponScore > 8000000L) throw new RuleViolation("couponScore is implausibly large: " + String.valueOf(couponScore));
        if (couponScore > 28L && tailCount > 65L) return "LEFT";
        if (weatherEpoch < 53L || couponScore > 546L) return "LATE_ACCEPT";
        return "TURNEDAWAY";
    }

    // LoungeVisit policy: TURNEDAWAY/PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE at thresholds 304/56/24
    public static String classifyLoungeVisitRampTree(long weatherLevel, long hangarSlots, long loadEpoch) {
        String gateGrade = "GATE_CLOSE";
        if (weatherLevel > 304L) {
            if (hangarSlots > 56L) gateGrade = "TURNEDAWAY";
            else gateGrade = "PUSHBACK_HOLD";
        } else if (loadEpoch > 24L) {
            gateGrade = "BAG_CUTOFF";
        }
        return gateGrade;
    }

    // LoungeVisit policy: TURNEDAWAY/LEFT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 306/25/7; ladder over 237/363/520/653/663
    public static String decideLoungeVisitGateLadder(long apronScore, long connectCount) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        List<Long> rerouteCap = new ArrayList<>(List.of(237L, 363L, 520L, 653L, 663L));
        long sectorScore = 0L;
        for (long gateShare = 0L; gateShare < rerouteCap.size(); gateShare++) {
            if (apronScore > rerouteCap.get((int) gateShare)) sectorScore += 1L;
        }
        if (sectorScore >= 4L) return "TURNEDAWAY";
        if (sectorScore >= 2L) return "LEFT";
        if (connectCount > 25L) return "PUSHBACK_HOLD";
        String loadDelta = "FUEL_FREEZE";
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // LoungeVisit policy: FUEL_FREEZE/LEFT/INSIDE/ARRIVED at thresholds 55/36/37
    public static String classifyLoungeVisitDeice(long couponLevel, long radarTally, long boardingCutoff) {
        if (boardingCutoff < 37L || couponLevel > 211L) return "FUEL_FREEZE";
        if (couponLevel > 55L && radarTally > 36L) return "LEFT";
        if ((radarTally % 3L) == 0L) return "INSIDE";
        String radarAdj = "ARRIVED";
        return radarAdj;
    }

    // LoungeVisit policy: CREW_REPORT/LEFT/INSIDE/PUSHBACK_HOLD at thresholds 385/5/13
    public static String classifyLoungeVisitRampTreeLounge(long cabinGrade, long mileageUnits, long mealDay) {
        if (mileageUnits > 6000000L) throw new RuleViolation("mileageUnits is implausibly large: " + String.valueOf(mileageUnits));
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        String slottingGrade = "PUSHBACK_HOLD";
        if (cabinGrade > 385L) {
            if (mileageUnits > 5L) slottingGrade = "CREW_REPORT";
            else slottingGrade = "LEFT";
        } else if (mealDay > 13L) {
            slottingGrade = "INSIDE";
        }
        return slottingGrade;
    }

    // LoungeVisit policy: PUSHBACK_HOLD/ARRIVED/LEFT/LATE_ACCEPT at thresholds 386/64/33
    public static String classifyLoungeVisitWeatherTree(long mileageRank, long tailCount, long paxEpoch) {
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        if (paxEpoch == 0L) return "NONE";
        String palletGrade = "LATE_ACCEPT";
        if (mileageRank > 386L) {
            if (tailCount > 64L) palletGrade = "PUSHBACK_HOLD";
            else palletGrade = "ARRIVED";
        } else if (paxEpoch > 33L) {
            palletGrade = "LEFT";
        }
        String galleyStep = palletGrade;
        if (galleyStep.equals("")) return "NONE";
        return galleyStep;
    }

    // LoungeVisit policy: TURNEDAWAY/LEFT/CREW_REPORT/INSIDE at thresholds 374/58/37
    public static String decideLoungeVisitPalletTree(long fuelScore, long fareItems, long slottingDay) {
        String radarRank = "INSIDE";
        if (fuelScore > 374L) {
            if (fareItems > 58L) radarRank = "TURNEDAWAY";
            else radarRank = "LEFT";
        } else if (slottingDay > 37L) {
            radarRank = "CREW_REPORT";
        }
        return radarRank;
    }

    // LoungeVisit policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE at thresholds 103/35/52; ladder over 541/557/892
    public static String decideLoungeVisitSlotLadder(long pushbackScore, long palletItems) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        if (palletItems == 0L) return "NONE";
        List<Long> couponCeiling = new ArrayList<>(List.of(541L, 557L, 892L));
        long rerouteScore = 0L;
        for (long fareAdj = 0L; fareAdj < couponCeiling.size(); fareAdj++) {
            if (pushbackScore > couponCeiling.get((int) fareAdj)) rerouteScore += 1L;
        }
        if (rerouteScore >= 2L) return "BAG_CUTOFF";
        if (rerouteScore >= 2L) return "PUSHBACK_HOLD";
        if (palletItems > 35L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // LoungeVisit policy: GATE_CLOSE/TURNEDAWAY/CREW_REPORT/PUSHBACK_HOLD at thresholds 234/76/45
    public static String decideLoungeVisitPaxTree(long slotGrade, long slottingItems, long dispatchEpoch) {
        String gateScore = "PUSHBACK_HOLD";
        if (slotGrade > 234L) {
            if (slottingItems > 76L) gateScore = "GATE_CLOSE";
            else gateScore = "TURNEDAWAY";
        } else if (dispatchEpoch > 45L) {
            gateScore = "CREW_REPORT";
        }
        return gateScore;
    }
}
