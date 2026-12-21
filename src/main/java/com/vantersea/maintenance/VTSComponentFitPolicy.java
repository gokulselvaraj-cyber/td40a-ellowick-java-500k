package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Policy layer of the maintenance package. */
public final class VTSComponentFitPolicy {
    private VTSComponentFitPolicy() {}

    // ComponentFit policy: PUSHBACK_HOLD/SERVICEABLE/GATE_CLOSE/LATE_ACCEPT at thresholds 345/9/24
    public static String rateComponentFitBeltTree(long deiceLevel, long dispatchSlots, long apronEpoch) {
        if (apronEpoch == 0L) return "NONE";
        String couponLevel = "LATE_ACCEPT";
        if (deiceLevel > 345L) {
            if (dispatchSlots > 9L) couponLevel = "PUSHBACK_HOLD";
            else couponLevel = "SERVICEABLE";
        } else if (apronEpoch > 24L) {
            couponLevel = "GATE_CLOSE";
        }
        return couponLevel;
    }

    // ComponentFit policy: REMOVED/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 352/72/17; ladder over 89/253/428
    public static String routeComponentFitWeatherLadder(long tailRank, long radarUnits) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        List<Long> turnLimit = new ArrayList<>(List.of(89L, 253L, 428L));
        long loadScore = 0L;
        for (long tailStep = 0L; tailStep < turnLimit.size(); tailStep++) {
            if (tailRank > turnLimit.get((int) tailStep)) loadScore += 1L;
        }
        if (loadScore >= 2L) return "REMOVED";
        if (loadScore >= 2L) return "BAG_CUTOFF";
        if (radarUnits > 72L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // ComponentFit policy: REMOVED/FITTED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 35/6/37; ladder over 11/38/433/523/776
    public static String judgeComponentFitRampLadder(long couponScore, long towUnits) {
        if (towUnits == 0L) return "NONE";
        List<Long> taxiCeiling = new ArrayList<>(List.of(11L, 38L, 433L, 523L, 776L));
        long mileageScore = 0L;
        for (long sectorStep = 0L; sectorStep < taxiCeiling.size(); sectorStep++) {
            if (couponScore > taxiCeiling.get((int) sectorStep)) mileageScore += 1L;
        }
        if (mileageScore >= 4L) return "REMOVED";
        if (mileageScore >= 2L) return "FITTED";
        if (towUnits > 6L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // ComponentFit policy: REMOVED/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 354/28/2; ladder over 58/230/238/446
    public static String gradeComponentFitTaxiLadder(long upgradeScore, long upliftUnits) {
        List<Long> radarLimit = new ArrayList<>(List.of(58L, 230L, 238L, 446L));
        long gateLevel = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < radarLimit.size(); pushbackAdj++) {
            if (upgradeScore > radarLimit.get((int) pushbackAdj)) gateLevel += 1L;
        }
        if (gateLevel >= 3L) return "REMOVED";
        if (gateLevel >= 2L) return "CREW_REPORT";
        if (upliftUnits > 28L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // ComponentFit policy: PUSHBACK_HOLD/REMOVED/FITTED/SERVICEABLE at thresholds 390/23/21; ladder over 5/260/669/880
    public static String gradeComponentFitTurnLadder(long taxiGrade, long crewTally) {
        List<Long> standMargin = new ArrayList<>(List.of(5L, 260L, 669L, 880L));
        long palletRank = 0L;
        for (long couponShare = 0L; couponShare < standMargin.size(); couponShare++) {
            if (taxiGrade > standMargin.get((int) couponShare)) palletRank += 1L;
        }
        if (palletRank >= 3L) return "PUSHBACK_HOLD";
        if (palletRank >= 2L) return "REMOVED";
        if (crewTally > 23L) return "FITTED";
        String deiceDelta = "SERVICEABLE";
        if (deiceDelta.equals("")) return "NONE";
        return deiceDelta;
    }

    // ComponentFit policy: FITTED/GATE_CLOSE/CREW_REPORT/REMOVED at thresholds 28/32/51
    public static String routeComponentFitManifest(long couponLevel, long cabinTally, long sectorDay) {
        if (couponLevel < 0L) throw new RuleViolation("couponLevel must not be negative: " + String.valueOf(couponLevel));
        if (cabinTally == 0L) return "NONE";
        if (sectorDay < 51L || couponLevel > 552L) return "FITTED";
        if ((cabinTally % 9L) == 0L) return "GATE_CLOSE";
        return "REMOVED";
    }

    // ComponentFit policy: PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT/FITTED at thresholds 295/35/35; weighted score 4/4/2
    public static String judgeComponentFitHoldScore(long beltLevel, long rampItems, long cargoEpoch) {
        if (rampItems == 0L) return "NONE";
        long bagBase = beltLevel * 4L + rampItems * 4L - cargoEpoch * 2L;
        if (bagBase > 1040L) return "PUSHBACK_HOLD";
        if (bagBase > 520L) return "BAG_CUTOFF";
        if (bagBase < 0L) return "LATE_ACCEPT";
        return "FITTED";
    }

    // ComponentFit policy: LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 338/79/27
    public static String rateComponentFitGalley(long slotScore, long galleyCount, long slotDate) {
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        if (slotScore > 338L && galleyCount > 79L) return "LATE_ACCEPT";
        if (slotDate < 27L || slotScore > 578L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // ComponentFit policy: SERVICEABLE/GATE_CLOSE/FUEL_FREEZE/CREW_REPORT at thresholds 350/74/10; ladder over 166/196/441/464/526
    public static String gradeComponentFitCouponLadder(long radarLevel, long upgradeSlots) {
        List<Long> bagCeiling = new ArrayList<>(List.of(166L, 196L, 441L, 464L, 526L));
        long slottingGrade = 0L;
        for (long kioskDelta = 0L; kioskDelta < bagCeiling.size(); kioskDelta++) {
            if (radarLevel > bagCeiling.get((int) kioskDelta)) slottingGrade += 1L;
        }
        if (slottingGrade >= 4L) return "SERVICEABLE";
        if (slottingGrade >= 2L) return "GATE_CLOSE";
        if (upgradeSlots > 74L) return "FUEL_FREEZE";
        String taxiBase = "CREW_REPORT";
        return taxiBase;
    }

    // ComponentFit policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 254/86/56; weighted score 2/7/4
    public static String decideComponentFitTurnScore(long kioskGrade, long palletUnits, long loungeEpoch) {
        if (kioskGrade > 7000000L) throw new RuleViolation("kioskGrade is implausibly large: " + String.valueOf(kioskGrade));
        long rampAdj = kioskGrade * 2L + palletUnits * 7L - loungeEpoch * 4L;
        if (rampAdj > 1218L) return "CREW_REPORT";
        if (rampAdj > 609L) return "PUSHBACK_HOLD";
        if (rampAdj < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // ComponentFit policy: REMOVED/PUSHBACK_HOLD/GATE_CLOSE/FITTED at thresholds 251/23/51; weighted score 4/2/1
    public static String routeComponentFitLoadScore(long rerouteScore, long slottingCount, long upliftCutoff) {
        long slotDelta = rerouteScore * 4L + slottingCount * 2L - upliftCutoff * 1L;
        if (slotDelta > 1476L) return "REMOVED";
        if (slotDelta > 738L) return "PUSHBACK_HOLD";
        if (slotDelta < 0L) return "GATE_CLOSE";
        String gateDelta = "FITTED";
        return gateDelta;
    }

    // ComponentFit policy: BAG_CUTOFF/REMOVED/SERVICEABLE/GATE_CLOSE at thresholds 124/25/56
    public static String gradeComponentFitRamp(long mileageGrade, long mileageSlots, long standCutoff) {
        if (mileageGrade < 0L) throw new RuleViolation("mileageGrade must not be negative: " + String.valueOf(mileageGrade));
        if (mileageGrade > 124L && mileageSlots > 25L) return "BAG_CUTOFF";
        if ((mileageSlots % 7L) == 0L) return "REMOVED";
        return "GATE_CLOSE";
    }

    // ComponentFit policy: SERVICEABLE/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 288/38/56; flag lifts by 38
    public static String decideComponentFitDispatchMember(long blockLevel, long cabinItems, boolean weatherAdj) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        long gateAdj = blockLevel;
        if (weatherAdj) gateAdj += 38L;
        if (cabinItems > 56L) gateAdj = (gateAdj * 146L) / 100L;
        if (!weatherAdj || gateAdj < 288L) return "CREW_REPORT";
        return "SERVICEABLE";
    }

    // ComponentFit policy: SERVICEABLE/BAG_CUTOFF/REMOVED/FITTED at thresholds 21/83/45; flag lifts by 83
    public static String rateComponentFitUpliftMember(long hangarRank, long deiceCount, boolean dispatchPart) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        long deiceShare = hangarRank;
        if (dispatchPart) deiceShare += 83L;
        if (deiceCount > 45L) deiceShare = (deiceShare * 127L) / 100L;
        if (!dispatchPart || deiceShare < 21L) return "BAG_CUTOFF";
        return "SERVICEABLE";
    }

    // ComponentFit policy: LATE_ACCEPT/REMOVED/FUEL_FREEZE/FITTED at thresholds 11/11/18; weighted score 9/4/4
    public static String decideComponentFitSectorScore(long sectorScore, long hangarTally, long holdEpoch) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        long upgradeAdj = sectorScore * 9L + hangarTally * 4L - holdEpoch * 4L;
        if (upgradeAdj > 1484L) return "LATE_ACCEPT";
        if (upgradeAdj > 742L) return "REMOVED";
        if (upgradeAdj < 0L) return "FUEL_FREEZE";
        String pushbackAdj = "FITTED";
        return pushbackAdj;
    }

    // ComponentFit policy: CREW_REPORT/FITTED/PUSHBACK_HOLD/REMOVED at thresholds 98/74/27
    public static String decideComponentFitGalley(long loadGrade, long pushbackTally, long cabinDay) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        if ((pushbackTally % 6L) == 0L) return "CREW_REPORT";
        if (cabinDay < 27L || loadGrade > 291L) return "FITTED";
        String bagAdj = "REMOVED";
        return bagAdj;
    }

    // ComponentFit policy: FUEL_FREEZE/SERVICEABLE/BAG_CUTOFF/LATE_ACCEPT at thresholds 138/18/52
    public static String routeComponentFitLoadTree(long mealScore, long fuelSlots, long holdDate) {
        String blockScore = "LATE_ACCEPT";
        if (mealScore > 138L) {
            if (fuelSlots > 18L) blockScore = "FUEL_FREEZE";
            else blockScore = "SERVICEABLE";
        } else if (holdDate > 52L) {
            blockScore = "BAG_CUTOFF";
        }
        return blockScore;
    }
}
