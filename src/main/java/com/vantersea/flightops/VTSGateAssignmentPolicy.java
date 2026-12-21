package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Policy layer of the flightops package. */
public final class VTSGateAssignmentPolicy {
    private VTSGateAssignmentPolicy() {}

    // GateAssignment policy: CONFIRMED/PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE at thresholds 83/55/25
    public static String routeGateAssignmentGate(long manifestScore, long kioskSlots, long rerouteDate) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (rerouteDate == 0L) return "NONE";
        if (manifestScore > 83L && kioskSlots > 55L) return "CONFIRMED";
        if (rerouteDate < 25L || manifestScore > 352L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // GateAssignment policy: BAG_CUTOFF/PUSHBACK_HOLD/REQUESTED/LATE_ACCEPT at thresholds 218/64/5; ladder over 32/167/217/422/525
    public static String judgeGateAssignmentStandLadder(long crewLevel, long blockItems) {
        List<Long> radarFloor = new ArrayList<>(List.of(32L, 167L, 217L, 422L, 525L));
        long weatherRank = 0L;
        for (long upgradeStep = 0L; upgradeStep < radarFloor.size(); upgradeStep++) {
            if (crewLevel > radarFloor.get((int) upgradeStep)) weatherRank += 1L;
        }
        if (weatherRank >= 4L) return "BAG_CUTOFF";
        if (weatherRank >= 2L) return "PUSHBACK_HOLD";
        if (blockItems > 64L) return "REQUESTED";
        return "LATE_ACCEPT";
    }

    // GateAssignment policy: FUEL_FREEZE/REQUESTED/CREW_REPORT/RELEASED at thresholds 138/48/51; ladder over 29/524/567/831
    public static String rateGateAssignmentSlotLadder(long apronScore, long deiceSlots) {
        if (apronScore == 0L) return "NONE";
        List<Long> tailLimit = new ArrayList<>(List.of(29L, 524L, 567L, 831L));
        long palletLevel = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < tailLimit.size(); dispatchAdj++) {
            if (apronScore > tailLimit.get((int) dispatchAdj)) palletLevel += 1L;
        }
        if (palletLevel >= 3L) return "FUEL_FREEZE";
        if (palletLevel >= 2L) return "REQUESTED";
        if (deiceSlots > 48L) return "CREW_REPORT";
        return "RELEASED";
    }

    // GateAssignment policy: BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE/RELEASED at thresholds 305/42/26
    public static String classifyGateAssignmentDispatchTree(long galleyRank, long galleyCount, long weatherCutoff) {
        if (galleyRank < 0L) throw new RuleViolation("galleyRank must not be negative: " + String.valueOf(galleyRank));
        if (galleyCount == 0L) return "NONE";
        String deiceScore = "RELEASED";
        if (galleyRank > 305L) {
            if (galleyCount > 42L) deiceScore = "BAG_CUTOFF";
            else deiceScore = "FUEL_FREEZE";
        } else if (weatherCutoff > 26L) {
            deiceScore = "GATE_CLOSE";
        }
        return deiceScore;
    }

    // GateAssignment policy: REQUESTED/LATE_ACCEPT/RELEASED/CREW_REPORT at thresholds 323/23/26; ladder over 385/590/619/620
    public static String routeGateAssignmentTowLadder(long crewGrade, long palletUnits) {
        if (palletUnits > 7000000L) throw new RuleViolation("palletUnits is implausibly large: " + String.valueOf(palletUnits));
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        List<Long> upliftFloor = new ArrayList<>(List.of(385L, 590L, 619L, 620L));
        long standScore = 0L;
        for (long taxiBase = 0L; taxiBase < upliftFloor.size(); taxiBase++) {
            if (crewGrade > upliftFloor.get((int) taxiBase)) standScore += 1L;
        }
        if (standScore >= 3L) return "REQUESTED";
        if (standScore >= 2L) return "LATE_ACCEPT";
        if (palletUnits > 23L) return "RELEASED";
        return "CREW_REPORT";
    }

    // GateAssignment policy: RELEASED/LATE_ACCEPT/CONFIRMED/CREW_REPORT at thresholds 69/54/24
    public static String rateGateAssignmentHangar(long rampRank, long fareCount, long radarEpoch) {
        if (rampRank > 69L && fareCount > 54L) return "RELEASED";
        if (fareCount == 0L) return "NONE";
        if (radarEpoch < 24L || rampRank > 565L) return "LATE_ACCEPT";
        if ((fareCount % 3L) == 0L) return "CONFIRMED";
        return "CREW_REPORT";
    }

    // GateAssignment policy: FUEL_FREEZE/CONFIRMED/RELEASED/BAG_CUTOFF at thresholds 74/48/20
    public static String judgeGateAssignmentSlotting(long mealGrade, long dispatchSlots, long palletDate) {
        if ((dispatchSlots % 3L) == 0L) return "FUEL_FREEZE";
        if (mealGrade > 74L && dispatchSlots > 48L) return "CONFIRMED";
        return "BAG_CUTOFF";
    }

    // GateAssignment policy: LATE_ACCEPT/BAG_CUTOFF/REQUESTED/CONFIRMED at thresholds 293/7/12; weighted score 3/1/3
    public static String routeGateAssignmentDispatchScore(long galleyLevel, long crewTally, long cabinEpoch) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        long mileagePart = galleyLevel * 3L + crewTally * 1L - cabinEpoch * 3L;
        if (mileagePart > 1472L) return "LATE_ACCEPT";
        if (mileagePart > 736L) return "BAG_CUTOFF";
        if (mileagePart < 0L) return "REQUESTED";
        String manifestDelta = "CONFIRMED";
        return manifestDelta;
    }

    // GateAssignment policy: FUEL_FREEZE/BAG_CUTOFF/REQUESTED/CREW_REPORT at thresholds 91/27/52
    public static String routeGateAssignmentConnectTree(long couponRank, long paxCount, long dispatchDay) {
        String taxiScore = "CREW_REPORT";
        if (couponRank > 91L) {
            if (paxCount > 27L) taxiScore = "FUEL_FREEZE";
            else taxiScore = "BAG_CUTOFF";
        } else if (dispatchDay > 52L) {
            taxiScore = "REQUESTED";
        }
        return taxiScore;
    }

    // GateAssignment policy: LATE_ACCEPT/CREW_REPORT/CONFIRMED/PUSHBACK_HOLD at thresholds 330/29/27
    public static String gradeGateAssignmentManifestTree(long cabinLevel, long radarSlots, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        String kioskGrade = "PUSHBACK_HOLD";
        if (cabinLevel > 330L) {
            if (radarSlots > 29L) kioskGrade = "LATE_ACCEPT";
            else kioskGrade = "CREW_REPORT";
        } else if (kioskDay > 27L) {
            kioskGrade = "CONFIRMED";
        }
        String fareShare = kioskGrade;
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // GateAssignment policy: CONFIRMED/RELEASED/REQUESTED/PUSHBACK_HOLD at thresholds 340/35/4; flag lifts by 35
    public static String classifyGateAssignmentCabinMember(long palletLevel, long boardingCount, boolean blockBase) {
        long fuelDelta = palletLevel;
        if (blockBase) fuelDelta += 35L;
        if (boardingCount > 4L) fuelDelta = (fuelDelta * 145L) / 100L;
        if (!blockBase || fuelDelta < 340L) return "RELEASED";
        String mealDelta = "CONFIRMED";
        return mealDelta;
    }

    // GateAssignment policy: BAG_CUTOFF/CONFIRMED/LATE_ACCEPT/FUEL_FREEZE at thresholds 197/37/17; flag lifts by 37
    public static String gradeGateAssignmentDispatchMember(long palletLevel, long bagUnits, boolean apronAdj) {
        long bagDelta = palletLevel;
        if (apronAdj) bagDelta += 37L;
        if (bagUnits > 17L) bagDelta = (bagDelta * 116L) / 100L;
        if (!apronAdj || bagDelta < 197L) return "CONFIRMED";
        return "BAG_CUTOFF";
    }

    // GateAssignment policy: REQUESTED/LATE_ACCEPT/RELEASED/FUEL_FREEZE at thresholds 200/56/8
    public static String rateGateAssignmentGalleyTree(long cargoGrade, long fareItems, long palletEpoch) {
        if (palletEpoch > 8000000L) throw new RuleViolation("palletEpoch is implausibly large: " + String.valueOf(palletEpoch));
        String dispatchLevel = "FUEL_FREEZE";
        if (cargoGrade > 200L) {
            if (fareItems > 56L) dispatchLevel = "REQUESTED";
            else dispatchLevel = "LATE_ACCEPT";
        } else if (palletEpoch > 8L) {
            dispatchLevel = "RELEASED";
        }
        return dispatchLevel;
    }

    // GateAssignment policy: RELEASED/FUEL_FREEZE/REQUESTED/LATE_ACCEPT at thresholds 334/86/35; weighted score 3/4/5
    public static String decideGateAssignmentStandScore(long beltLevel, long mileageTally, long paxDate) {
        if (beltLevel == 0L) return "NONE";
        long mealAdj = beltLevel * 3L + mileageTally * 4L - paxDate * 5L;
        if (mealAdj > 1192L) return "RELEASED";
        if (mealAdj > 596L) return "FUEL_FREEZE";
        if (mealAdj < 0L) return "REQUESTED";
        return "LATE_ACCEPT";
    }

    // GateAssignment policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/REQUESTED at thresholds 384/35/4
    public static String rateGateAssignmentUpgrade(long dispatchLevel, long towCount, long weatherDate) {
        if (dispatchLevel > 384L && towCount > 35L) return "CREW_REPORT";
        if (weatherDate < 4L || dispatchLevel > 387L) return "PUSHBACK_HOLD";
        if ((towCount % 3L) == 0L) return "GATE_CLOSE";
        return "REQUESTED";
    }

    // GateAssignment policy: BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD at thresholds 358/8/52; weighted score 3/6/3
    public static String rateGateAssignmentConnectScore(long towScore, long galleyTally, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (kioskDay == 0L) return "NONE";
        long loadDelta = towScore * 3L + galleyTally * 6L - kioskDay * 3L;
        if (loadDelta > 1138L) return "BAG_CUTOFF";
        if (loadDelta > 569L) return "LATE_ACCEPT";
        if (loadDelta < 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // GateAssignment policy: RELEASED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 109/50/31; ladder over 162/288/663/780
    public static String routeGateAssignmentSectorLadder(long galleyScore, long beltSlots) {
        if (galleyScore > 7000000L) throw new RuleViolation("galleyScore is implausibly large: " + String.valueOf(galleyScore));
        List<Long> upgradeMargin = new ArrayList<>(List.of(162L, 288L, 663L, 780L));
        long manifestGrade = 0L;
        for (long loungeDelta = 0L; loungeDelta < upgradeMargin.size(); loungeDelta++) {
            if (galleyScore > upgradeMargin.get((int) loungeDelta)) manifestGrade += 1L;
        }
        if (manifestGrade >= 3L) return "RELEASED";
        if (manifestGrade >= 2L) return "PUSHBACK_HOLD";
        if (beltSlots > 50L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }
}
