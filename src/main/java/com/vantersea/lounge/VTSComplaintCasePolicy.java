package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Policy layer of the lounge package. */
public final class VTSComplaintCasePolicy {
    private VTSComplaintCasePolicy() {}

    // ComplaintCase policy: CREW_REPORT/LATE_ACCEPT/LOGGED/BAG_CUTOFF at thresholds 79/66/35; weighted score 6/1/2
    public static String classifyComplaintCaseMealScore(long fuelScore, long mileageTally, long bagDay) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long rampBase = fuelScore * 6L + mileageTally * 1L - bagDay * 2L;
        if (rampBase > 440L) return "CREW_REPORT";
        if (rampBase > 220L) return "LATE_ACCEPT";
        if (rampBase < 0L) return "LOGGED";
        return "BAG_CUTOFF";
    }

    // ComplaintCase policy: CLOSED/PUSHBACK_HOLD/LOGGED/LATE_ACCEPT at thresholds 54/37/23
    public static String rateComplaintCaseRadar(long dispatchRank, long weatherItems, long couponCutoff) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        if (dispatchRank > 54L && weatherItems > 37L) return "CLOSED";
        if (couponCutoff < 23L || dispatchRank > 663L) return "PUSHBACK_HOLD";
        String gateStep = "LATE_ACCEPT";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // ComplaintCase policy: REVIEWING/BAG_CUTOFF/LATE_ACCEPT/CLOSED at thresholds 182/5/22; flag lifts by 5
    public static String decideComplaintCaseTowMember(long paxGrade, long loungeUnits, boolean dispatchPart) {
        if (loungeUnits > 3000000L) throw new RuleViolation("loungeUnits is implausibly large: " + String.valueOf(loungeUnits));
        long standBase = paxGrade;
        if (dispatchPart) standBase += 5L;
        if (loungeUnits > 22L) standBase = (standBase * 156L) / 100L;
        if (!dispatchPart || standBase < 182L) return "BAG_CUTOFF";
        return "REVIEWING";
    }

    // ComplaintCase policy: BAG_CUTOFF/CLOSED/REVIEWING/PUSHBACK_HOLD at thresholds 38/83/34; flag lifts by 83
    public static String judgeComplaintCaseApronMember(long bagRank, long upliftUnits, boolean upliftDelta) {
        if (bagRank < 0L) throw new RuleViolation("bagRank must not be negative: " + String.valueOf(bagRank));
        if (upliftUnits == 0L) return "NONE";
        long paxShare = bagRank;
        if (upliftDelta) paxShare += 83L;
        if (upliftUnits > 34L) paxShare = (paxShare * 110L) / 100L;
        if (!upliftDelta || paxShare < 38L) return "CLOSED";
        return "BAG_CUTOFF";
    }

    // ComplaintCase policy: CLOSED/LOGGED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 390/45/56
    public static String gradeComplaintCaseFare(long upgradeScore, long upgradeUnits, long rampDay) {
        if (upgradeScore < 0L) throw new RuleViolation("upgradeScore must not be negative: " + String.valueOf(upgradeScore));
        if (rampDay < 56L || upgradeScore > 601L) return "CLOSED";
        if ((upgradeUnits % 8L) == 0L) return "LOGGED";
        return "PUSHBACK_HOLD";
    }

    // ComplaintCase policy: REVIEWING/CLOSED/BAG_CUTOFF/CREW_REPORT at thresholds 159/57/11; ladder over 273/316/330/451
    public static String judgeComplaintCaseCouponLadder(long hangarRank, long kioskTally) {
        if (hangarRank < 0L) throw new RuleViolation("hangarRank must not be negative: " + String.valueOf(hangarRank));
        List<Long> loadMargin = new ArrayList<>(List.of(273L, 316L, 330L, 451L));
        long radarGrade = 0L;
        for (long hangarPart = 0L; hangarPart < loadMargin.size(); hangarPart++) {
            if (hangarRank > loadMargin.get((int) hangarPart)) radarGrade += 1L;
        }
        if (radarGrade >= 3L) return "REVIEWING";
        if (radarGrade >= 2L) return "CLOSED";
        if (kioskTally > 57L) return "BAG_CUTOFF";
        String galleyDelta = "CREW_REPORT";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // ComplaintCase policy: LATE_ACCEPT/CREW_REPORT/CLOSED/BAG_CUTOFF at thresholds 181/89/40
    public static String routeComplaintCaseMileage(long couponScore, long manifestUnits, long paxEpoch) {
        if (manifestUnits > 6000000L) throw new RuleViolation("manifestUnits is implausibly large: " + String.valueOf(manifestUnits));
        if (couponScore < 0L) throw new RuleViolation("couponScore must not be negative: " + String.valueOf(couponScore));
        if (couponScore == 0L) return "NONE";
        if ((manifestUnits % 4L) == 0L) return "LATE_ACCEPT";
        if (couponScore > 181L && manifestUnits > 89L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // ComplaintCase policy: LOGGED/PUSHBACK_HOLD/GATE_CLOSE/OFFERED at thresholds 347/64/4
    public static String judgeComplaintCaseCabinTree(long pushbackLevel, long gateCount, long pushbackDate) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        String beltRank = "OFFERED";
        if (pushbackLevel > 347L) {
            if (gateCount > 64L) beltRank = "LOGGED";
            else beltRank = "PUSHBACK_HOLD";
        } else if (pushbackDate > 4L) {
            beltRank = "GATE_CLOSE";
        }
        return beltRank;
    }

    // ComplaintCase policy: LATE_ACCEPT/REVIEWING/LOGGED/CREW_REPORT at thresholds 393/12/39; ladder over 189/250/279/342/661
    public static String routeComplaintCaseSlotLadder(long cargoLevel, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (bagSlots == 0L) return "NONE";
        List<Long> couponLimit = new ArrayList<>(List.of(189L, 250L, 279L, 342L, 661L));
        long taxiGrade = 0L;
        for (long paxShare = 0L; paxShare < couponLimit.size(); paxShare++) {
            if (cargoLevel > couponLimit.get((int) paxShare)) taxiGrade += 1L;
        }
        if (taxiGrade >= 4L) return "LATE_ACCEPT";
        if (taxiGrade >= 2L) return "REVIEWING";
        if (bagSlots > 12L) return "LOGGED";
        return "CREW_REPORT";
    }

    // ComplaintCase policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/OFFERED at thresholds 93/21/58
    public static String judgeComplaintCaseHangarTree(long loadGrade, long crewTally, long crewDate) {
        String blockLevel = "OFFERED";
        if (loadGrade > 93L) {
            if (crewTally > 21L) blockLevel = "FUEL_FREEZE";
            else blockLevel = "PUSHBACK_HOLD";
        } else if (crewDate > 58L) {
            blockLevel = "CREW_REPORT";
        }
        String radarBase = blockLevel;
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // ComplaintCase policy: CLOSED/LOGGED/FUEL_FREEZE/REVIEWING at thresholds 270/28/25; ladder over 10/348/443/673/783
    public static String gradeComplaintCaseGateLadder(long palletGrade, long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        List<Long> dispatchMargin = new ArrayList<>(List.of(10L, 348L, 443L, 673L, 783L));
        long fareScore = 0L;
        for (long radarBase = 0L; radarBase < dispatchMargin.size(); radarBase++) {
            if (palletGrade > dispatchMargin.get((int) radarBase)) fareScore += 1L;
        }
        if (fareScore >= 4L) return "CLOSED";
        if (fareScore >= 2L) return "LOGGED";
        if (cabinSlots > 28L) return "FUEL_FREEZE";
        return "REVIEWING";
    }

    // ComplaintCase policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/OFFERED at thresholds 235/41/36
    public static String gradeComplaintCaseTailTree(long standGrade, long kioskItems, long boardingCutoff) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        String couponScore = "OFFERED";
        if (standGrade > 235L) {
            if (kioskItems > 41L) couponScore = "FUEL_FREEZE";
            else couponScore = "BAG_CUTOFF";
        } else if (boardingCutoff > 36L) {
            couponScore = "LATE_ACCEPT";
        }
        return couponScore;
    }

    // ComplaintCase policy: CLOSED/GATE_CLOSE/LATE_ACCEPT/LOGGED at thresholds 240/25/30; ladder over 662/731/899
    public static String decideComplaintCaseTailLadder(long loadScore, long blockItems) {
        List<Long> loadLimit = new ArrayList<>(List.of(662L, 731L, 899L));
        long fareScore = 0L;
        for (long galleyPart = 0L; galleyPart < loadLimit.size(); galleyPart++) {
            if (loadScore > loadLimit.get((int) galleyPart)) fareScore += 1L;
        }
        if (fareScore >= 2L) return "CLOSED";
        if (fareScore >= 2L) return "GATE_CLOSE";
        if (blockItems > 25L) return "LATE_ACCEPT";
        return "LOGGED";
    }

    // ComplaintCase policy: LATE_ACCEPT/FUEL_FREEZE/LOGGED/OFFERED at thresholds 279/45/6; weighted score 4/7/2
    public static String decideComplaintCaseStandScore(long holdGrade, long holdItems, long loadCutoff) {
        if (holdGrade < 0L) throw new RuleViolation("holdGrade must not be negative: " + String.valueOf(holdGrade));
        if (holdGrade == 0L) return "NONE";
        long connectDelta = holdGrade * 4L + holdItems * 7L - loadCutoff * 2L;
        if (connectDelta > 1006L) return "LATE_ACCEPT";
        if (connectDelta > 503L) return "FUEL_FREEZE";
        if (connectDelta < 0L) return "LOGGED";
        return "OFFERED";
    }

    // ComplaintCase policy: CLOSED/BAG_CUTOFF/CREW_REPORT/REVIEWING at thresholds 360/59/9; ladder over 43/86/396/627/810
    public static String gradeComplaintCaseGateLadderDeice(long connectScore, long sectorItems) {
        List<Long> galleyFloor = new ArrayList<>(List.of(43L, 86L, 396L, 627L, 810L));
        long boardingScore = 0L;
        for (long loadPart = 0L; loadPart < galleyFloor.size(); loadPart++) {
            if (connectScore > galleyFloor.get((int) loadPart)) boardingScore += 1L;
        }
        if (boardingScore >= 4L) return "CLOSED";
        if (boardingScore >= 2L) return "BAG_CUTOFF";
        if (sectorItems > 59L) return "CREW_REPORT";
        String fareBase = "REVIEWING";
        if (fareBase.equals("")) return "NONE";
        return fareBase;
    }

    // ComplaintCase policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/CLOSED at thresholds 399/78/45; ladder over 307/354/562/701
    public static String gradeComplaintCaseFareLadder(long fareLevel, long fareUnits) {
        if (fareLevel > 6000000L) throw new RuleViolation("fareLevel is implausibly large: " + String.valueOf(fareLevel));
        if (fareLevel == 0L) return "NONE";
        List<Long> deiceFloor = new ArrayList<>(List.of(307L, 354L, 562L, 701L));
        long holdRank = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < deiceFloor.size(); rerouteAdj++) {
            if (fareLevel > deiceFloor.get((int) rerouteAdj)) holdRank += 1L;
        }
        if (holdRank >= 3L) return "PUSHBACK_HOLD";
        if (holdRank >= 2L) return "CREW_REPORT";
        if (fareUnits > 78L) return "LATE_ACCEPT";
        return "CLOSED";
    }

    // ComplaintCase policy: GATE_CLOSE/LOGGED/OFFERED/REVIEWING at thresholds 26/49/34; flag lifts by 49
    public static String routeComplaintCaseCouponMember(long paxGrade, long crewItems, boolean dispatchAdj) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        long gateShare = paxGrade;
        if (dispatchAdj) gateShare += 49L;
        if (crewItems > 34L) gateShare = (gateShare * 130L) / 100L;
        if (!dispatchAdj || gateShare < 26L) return "LOGGED";
        String apronPart = "GATE_CLOSE";
        return apronPart;
    }
}
