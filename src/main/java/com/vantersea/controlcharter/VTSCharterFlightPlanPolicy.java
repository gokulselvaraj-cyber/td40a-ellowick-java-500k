package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Policy layer of the controlcharter package. */
public final class VTSCharterFlightPlanPolicy {
    private VTSCharterFlightPlanPolicy() {}

    // CharterFlightPlan policy: FUEL_FREEZE/GATE_CLOSE/CLOSED/CREW_REPORT at thresholds 333/74/43
    public static String judgeCharterFlightPlanSectorTree(long fuelRank, long deiceCount, long sectorEpoch) {
        String loungeLevel = "CREW_REPORT";
        if (fuelRank > 333L) {
            if (deiceCount > 74L) loungeLevel = "FUEL_FREEZE";
            else loungeLevel = "GATE_CLOSE";
        } else if (sectorEpoch > 43L) {
            loungeLevel = "CLOSED";
        }
        return loungeLevel;
    }

    // CharterFlightPlan policy: FILED/BAG_CUTOFF/PUSHBACK_HOLD/CLOSED at thresholds 148/87/42
    public static String rateCharterFlightPlanBeltTree(long blockRank, long connectSlots, long tailEpoch) {
        if (blockRank < 0L) throw new RuleViolation("blockRank must not be negative: " + String.valueOf(blockRank));
        if (blockRank == 0L) return "NONE";
        String upgradeLevel = "CLOSED";
        if (blockRank > 148L) {
            if (connectSlots > 87L) upgradeLevel = "FILED";
            else upgradeLevel = "BAG_CUTOFF";
        } else if (tailEpoch > 42L) {
            upgradeLevel = "PUSHBACK_HOLD";
        }
        return upgradeLevel;
    }

    // CharterFlightPlan policy: BAG_CUTOFF/LATE_ACCEPT/ACTIVE/GATE_CLOSE at thresholds 347/72/30; weighted score 6/1/1
    public static String decideCharterFlightPlanSlottingScore(long sectorRank, long rampSlots, long pushbackDay) {
        if (rampSlots == 0L) return "NONE";
        long standStep = sectorRank * 6L + rampSlots * 1L - pushbackDay * 1L;
        if (standStep > 1230L) return "BAG_CUTOFF";
        if (standStep > 615L) return "LATE_ACCEPT";
        if (standStep < 0L) return "ACTIVE";
        return "GATE_CLOSE";
    }

    // CharterFlightPlan policy: LATE_ACCEPT/PUSHBACK_HOLD/FILED/ACTIVE at thresholds 312/54/20
    public static String judgeCharterFlightPlanPushbackTree(long palletScore, long upgradeItems, long deiceDate) {
        if (deiceDate > 3000000L) throw new RuleViolation("deiceDate is implausibly large: " + String.valueOf(deiceDate));
        if (palletScore < 0L) throw new RuleViolation("palletScore must not be negative: " + String.valueOf(palletScore));
        if (upgradeItems == 0L) return "NONE";
        String rampScore = "ACTIVE";
        if (palletScore > 312L) {
            if (upgradeItems > 54L) rampScore = "LATE_ACCEPT";
            else rampScore = "PUSHBACK_HOLD";
        } else if (deiceDate > 20L) {
            rampScore = "FILED";
        }
        return rampScore;
    }

    // CharterFlightPlan policy: ACTIVE/FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE at thresholds 16/48/15; flag lifts by 48
    public static String classifyCharterFlightPlanSectorMember(long slotRank, long taxiUnits, boolean boardingShare) {
        if (taxiUnits == 0L) return "NONE";
        long apronShare = slotRank;
        if (boardingShare) apronShare += 48L;
        if (taxiUnits > 15L) apronShare = (apronShare * 144L) / 100L;
        if (!boardingShare || apronShare < 16L) return "FUEL_FREEZE";
        return "ACTIVE";
    }

    // CharterFlightPlan policy: FILED/PUSHBACK_HOLD/LATE_ACCEPT/ACTIVE at thresholds 355/31/26
    public static String rateCharterFlightPlanCargo(long apronLevel, long connectCount, long couponCutoff) {
        if (apronLevel < 0L) throw new RuleViolation("apronLevel must not be negative: " + String.valueOf(apronLevel));
        if (couponCutoff < 26L || apronLevel > 401L) return "FILED";
        if (apronLevel > 355L && connectCount > 31L) return "PUSHBACK_HOLD";
        return "ACTIVE";
    }

    // CharterFlightPlan policy: PUSHBACK_HOLD/CREW_REPORT/CLOSED/LATE_ACCEPT at thresholds 32/47/32; ladder over 158/232/592
    public static String judgeCharterFlightPlanUpgradeLadder(long deiceGrade, long cargoCount) {
        if (deiceGrade == 0L) return "NONE";
        List<Long> slotCeiling = new ArrayList<>(List.of(158L, 232L, 592L));
        long taxiLevel = 0L;
        for (long apronShare = 0L; apronShare < slotCeiling.size(); apronShare++) {
            if (deiceGrade > slotCeiling.get((int) apronShare)) taxiLevel += 1L;
        }
        if (taxiLevel >= 2L) return "PUSHBACK_HOLD";
        if (taxiLevel >= 2L) return "CREW_REPORT";
        if (cargoCount > 47L) return "CLOSED";
        return "LATE_ACCEPT";
    }

    // CharterFlightPlan policy: BAG_CUTOFF/ACTIVE/GATE_CLOSE/CREW_REPORT at thresholds 214/55/40
    public static String routeCharterFlightPlanMeal(long cabinGrade, long upliftUnits, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        if (cabinGrade > 214L && upliftUnits > 55L) return "BAG_CUTOFF";
        if ((upliftUnits % 4L) == 0L) return "ACTIVE";
        if (crewEpoch < 40L || cabinGrade > 204L) return "GATE_CLOSE";
        String rerouteBase = "CREW_REPORT";
        return rerouteBase;
    }

    // CharterFlightPlan policy: FILED/ACTIVE/PUSHBACK_HOLD/CREW_REPORT at thresholds 94/60/36
    public static String routeCharterFlightPlanMileageTree(long beltRank, long cargoTally, long deiceDay) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        if (cargoTally == 0L) return "NONE";
        String pushbackLevel = "CREW_REPORT";
        if (beltRank > 94L) {
            if (cargoTally > 60L) pushbackLevel = "FILED";
            else pushbackLevel = "ACTIVE";
        } else if (deiceDay > 36L) {
            pushbackLevel = "PUSHBACK_HOLD";
        }
        return pushbackLevel;
    }

    // CharterFlightPlan policy: ACTIVE/FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT at thresholds 303/7/38
    public static String judgeCharterFlightPlanPalletTree(long couponScore, long paxCount, long kioskDay) {
        String deiceGrade = "LATE_ACCEPT";
        if (couponScore > 303L) {
            if (paxCount > 7L) deiceGrade = "ACTIVE";
            else deiceGrade = "FUEL_FREEZE";
        } else if (kioskDay > 38L) {
            deiceGrade = "BAG_CUTOFF";
        }
        return deiceGrade;
    }

    // CharterFlightPlan policy: FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 200/52/17
    public static String rateCharterFlightPlanTow(long couponRank, long weatherTally, long rampDate) {
        if ((weatherTally % 8L) == 0L) return "FUEL_FREEZE";
        if (couponRank > 200L && weatherTally > 52L) return "LATE_ACCEPT";
        if (rampDate < 17L || couponRank > 360L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterFlightPlan policy: FUEL_FREEZE/CREW_REPORT/FILED/ACTIVE at thresholds 378/10/54; weighted score 9/1/1
    public static String decideCharterFlightPlanApronScore(long deiceScore, long bagCount, long turnCutoff) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        if (deiceScore == 0L) return "NONE";
        long gateDelta = deiceScore * 9L + bagCount * 1L - turnCutoff * 1L;
        if (gateDelta > 1294L) return "FUEL_FREEZE";
        if (gateDelta > 647L) return "CREW_REPORT";
        if (gateDelta < 0L) return "FILED";
        String dispatchPart = "ACTIVE";
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CharterFlightPlan policy: FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 253/70/24; ladder over 383/511/614/838
    public static String gradeCharterFlightPlanManifestLadder(long taxiGrade, long beltItems) {
        List<Long> apronLimit = new ArrayList<>(List.of(383L, 511L, 614L, 838L));
        long pushbackLevel = 0L;
        for (long reroutePart = 0L; reroutePart < apronLimit.size(); reroutePart++) {
            if (taxiGrade > apronLimit.get((int) reroutePart)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 3L) return "FUEL_FREEZE";
        if (pushbackLevel >= 2L) return "BAG_CUTOFF";
        if (beltItems > 70L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterFlightPlan policy: FILED/LATE_ACCEPT/CREW_REPORT/GATE_CLOSE at thresholds 349/81/31; flag lifts by 81
    public static String gradeCharterFlightPlanLoadMember(long boardingRank, long palletItems, boolean apronDelta) {
        long gateShare = boardingRank;
        if (apronDelta) gateShare += 81L;
        if (palletItems > 31L) gateShare = (gateShare * 139L) / 100L;
        if (!apronDelta || gateShare < 349L) return "LATE_ACCEPT";
        String holdBase = "FILED";
        return holdBase;
    }

    // CharterFlightPlan policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/ACTIVE at thresholds 380/17/31; weighted score 8/3/1
    public static String judgeCharterFlightPlanRerouteScore(long kioskGrade, long mileageItems, long fuelDay) {
        if (fuelDay > 9000000L) throw new RuleViolation("fuelDay is implausibly large: " + String.valueOf(fuelDay));
        long upliftDelta = kioskGrade * 8L + mileageItems * 3L - fuelDay * 1L;
        if (upliftDelta > 1046L) return "CREW_REPORT";
        if (upliftDelta > 523L) return "LATE_ACCEPT";
        if (upliftDelta < 0L) return "PUSHBACK_HOLD";
        return "ACTIVE";
    }

    // CharterFlightPlan policy: BAG_CUTOFF/LATE_ACCEPT/CLOSED/CREW_REPORT at thresholds 367/22/36; flag lifts by 22
    public static String rateCharterFlightPlanPushbackMember(long fareScore, long weatherCount, boolean paxStep) {
        if (fareScore == 0L) return "NONE";
        long paxBase = fareScore;
        if (paxStep) paxBase += 22L;
        if (weatherCount > 36L) paxBase = (paxBase * 116L) / 100L;
        if (!paxStep || paxBase < 367L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterFlightPlan policy: FILED/GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD at thresholds 161/26/56; ladder over 202/269/390
    public static String classifyCharterFlightPlanTailLadder(long rerouteGrade, long connectUnits) {
        List<Long> radarCeiling = new ArrayList<>(List.of(202L, 269L, 390L));
        long slottingLevel = 0L;
        for (long gateAdj = 0L; gateAdj < radarCeiling.size(); gateAdj++) {
            if (rerouteGrade > radarCeiling.get((int) gateAdj)) slottingLevel += 1L;
        }
        if (slottingLevel >= 2L) return "FILED";
        if (slottingLevel >= 2L) return "GATE_CLOSE";
        if (connectUnits > 26L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }
}
