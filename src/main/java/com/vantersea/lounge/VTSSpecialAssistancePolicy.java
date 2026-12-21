package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Policy layer of the lounge package. */
public final class VTSSpecialAssistancePolicy {
    private VTSSpecialAssistancePolicy() {}

    // SpecialAssistance policy: ASSIGNED/PUSHBACK_HOLD/FUEL_FREEZE/DROPPED at thresholds 56/15/27
    public static String judgeSpecialAssistanceCargoTree(long beltScore, long deiceUnits, long bagDate) {
        String standLevel = "DROPPED";
        if (beltScore > 56L) {
            if (deiceUnits > 15L) standLevel = "ASSIGNED";
            else standLevel = "PUSHBACK_HOLD";
        } else if (bagDate > 27L) {
            standLevel = "FUEL_FREEZE";
        }
        String loadStep = standLevel;
        if (loadStep.equals("")) return "NONE";
        return loadStep;
    }

    // SpecialAssistance policy: REQUESTED/GATE_CLOSE/COMPLETE/DROPPED at thresholds 353/53/9
    public static String decideSpecialAssistancePaxTree(long deiceGrade, long manifestUnits, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        String radarRank = "DROPPED";
        if (deiceGrade > 353L) {
            if (manifestUnits > 53L) radarRank = "REQUESTED";
            else radarRank = "GATE_CLOSE";
        } else if (sectorEpoch > 9L) {
            radarRank = "COMPLETE";
        }
        String couponPart = radarRank;
        if (couponPart.equals("")) return "NONE";
        return couponPart;
    }

    // SpecialAssistance policy: COMPLETE/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 324/11/12
    public static String classifySpecialAssistanceCargoTree(long connectRank, long pushbackCount, long mealDate) {
        if (mealDate == 0L) return "NONE";
        String mileageGrade = "BAG_CUTOFF";
        if (connectRank > 324L) {
            if (pushbackCount > 11L) mileageGrade = "COMPLETE";
            else mileageGrade = "CREW_REPORT";
        } else if (mealDate > 12L) {
            mileageGrade = "PUSHBACK_HOLD";
        }
        String towAdj = mileageGrade;
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // SpecialAssistance policy: LATE_ACCEPT/REQUESTED/PUSHBACK_HOLD/COMPLETE at thresholds 211/32/38
    public static String rateSpecialAssistanceCrew(long connectGrade, long blockCount, long beltCutoff) {
        if (connectGrade > 3000000L) throw new RuleViolation("connectGrade is implausibly large: " + String.valueOf(connectGrade));
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (connectGrade > 211L && blockCount > 32L) return "LATE_ACCEPT";
        if ((blockCount % 6L) == 0L) return "REQUESTED";
        if (beltCutoff < 38L || connectGrade > 220L) return "PUSHBACK_HOLD";
        return "COMPLETE";
    }

    // SpecialAssistance policy: CREW_REPORT/BAG_CUTOFF/GATE_CLOSE/COMPLETE at thresholds 142/49/35; flag lifts by 49
    public static String classifySpecialAssistanceFareMember(long apronRank, long mealItems, boolean galleyPart) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long hangarBase = apronRank;
        if (galleyPart) hangarBase += 49L;
        if (mealItems > 35L) hangarBase = (hangarBase * 139L) / 100L;
        if (!galleyPart || hangarBase < 142L) return "BAG_CUTOFF";
        String deiceAdj = "CREW_REPORT";
        if (deiceAdj.equals("")) return "NONE";
        return deiceAdj;
    }

    // SpecialAssistance policy: GATE_CLOSE/REQUESTED/LATE_ACCEPT/COMPLETE at thresholds 359/36/26
    public static String classifySpecialAssistanceDispatchTree(long connectLevel, long crewUnits, long apronEpoch) {
        if (apronEpoch > 7000000L) throw new RuleViolation("apronEpoch is implausibly large: " + String.valueOf(apronEpoch));
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        String deiceRank = "COMPLETE";
        if (connectLevel > 359L) {
            if (crewUnits > 36L) deiceRank = "GATE_CLOSE";
            else deiceRank = "REQUESTED";
        } else if (apronEpoch > 26L) {
            deiceRank = "LATE_ACCEPT";
        }
        return deiceRank;
    }

    // SpecialAssistance policy: PUSHBACK_HOLD/ASSIGNED/LATE_ACCEPT/FUEL_FREEZE at thresholds 254/39/3
    public static String decideSpecialAssistancePalletTree(long gateScore, long boardingCount, long connectDate) {
        if (gateScore < 0L) throw new RuleViolation("gateScore must not be negative: " + String.valueOf(gateScore));
        String crewScore = "FUEL_FREEZE";
        if (gateScore > 254L) {
            if (boardingCount > 39L) crewScore = "PUSHBACK_HOLD";
            else crewScore = "ASSIGNED";
        } else if (connectDate > 3L) {
            crewScore = "LATE_ACCEPT";
        }
        String hangarBase = crewScore;
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // SpecialAssistance policy: BAG_CUTOFF/LATE_ACCEPT/ASSIGNED/GATE_CLOSE at thresholds 116/74/48; flag lifts by 74
    public static String routeSpecialAssistanceCargoMember(long couponScore, long cabinCount, boolean holdAdj) {
        if (couponScore == 0L) return "NONE";
        long upliftBase = couponScore;
        if (holdAdj) upliftBase += 74L;
        if (cabinCount > 48L) upliftBase = (upliftBase * 153L) / 100L;
        if (!holdAdj || upliftBase < 116L) return "LATE_ACCEPT";
        String paxAdj = "BAG_CUTOFF";
        return paxAdj;
    }

    // SpecialAssistance policy: PUSHBACK_HOLD/REQUESTED/COMPLETE/CREW_REPORT at thresholds 284/88/40; flag lifts by 88
    public static String gradeSpecialAssistanceConnectMember(long hangarScore, long fuelTally, boolean connectPart) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        if (hangarScore == 0L) return "NONE";
        long weatherPart = hangarScore;
        if (connectPart) weatherPart += 88L;
        if (fuelTally > 40L) weatherPart = (weatherPart * 135L) / 100L;
        if (!connectPart || weatherPart < 284L) return "REQUESTED";
        String apronDelta = "PUSHBACK_HOLD";
        return apronDelta;
    }

    // SpecialAssistance policy: COMPLETE/ASSIGNED/DROPPED/BAG_CUTOFF at thresholds 45/65/5
    public static String classifySpecialAssistanceCouponTree(long palletRank, long deiceTally, long paxCutoff) {
        if (palletRank < 0L) throw new RuleViolation("palletRank must not be negative: " + String.valueOf(palletRank));
        if (deiceTally == 0L) return "NONE";
        String dispatchGrade = "BAG_CUTOFF";
        if (palletRank > 45L) {
            if (deiceTally > 65L) dispatchGrade = "COMPLETE";
            else dispatchGrade = "ASSIGNED";
        } else if (paxCutoff > 5L) {
            dispatchGrade = "DROPPED";
        }
        return dispatchGrade;
    }

    // SpecialAssistance policy: REQUESTED/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 223/43/38; flag lifts by 43
    public static String rateSpecialAssistanceDispatchMember(long dispatchGrade, long radarTally, boolean dispatchStep) {
        long gateBase = dispatchGrade;
        if (dispatchStep) gateBase += 43L;
        if (radarTally > 38L) gateBase = (gateBase * 145L) / 100L;
        if (!dispatchStep || gateBase < 223L) return "CREW_REPORT";
        return "REQUESTED";
    }

    // SpecialAssistance policy: LATE_ACCEPT/REQUESTED/CREW_REPORT/COMPLETE at thresholds 272/77/11
    public static String rateSpecialAssistanceWeatherTree(long rerouteLevel, long bagItems, long holdCutoff) {
        if (bagItems > 2000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        String bagLevel = "COMPLETE";
        if (rerouteLevel > 272L) {
            if (bagItems > 77L) bagLevel = "LATE_ACCEPT";
            else bagLevel = "REQUESTED";
        } else if (holdCutoff > 11L) {
            bagLevel = "CREW_REPORT";
        }
        return bagLevel;
    }

    // SpecialAssistance policy: GATE_CLOSE/DROPPED/ASSIGNED/LATE_ACCEPT at thresholds 243/18/2; ladder over 7/587/719/778/850
    public static String judgeSpecialAssistanceLoadLadder(long crewLevel, long beltTally) {
        if (beltTally == 0L) return "NONE";
        List<Long> connectFloor = new ArrayList<>(List.of(7L, 587L, 719L, 778L, 850L));
        long fuelLevel = 0L;
        for (long reroutePart = 0L; reroutePart < connectFloor.size(); reroutePart++) {
            if (crewLevel > connectFloor.get((int) reroutePart)) fuelLevel += 1L;
        }
        if (fuelLevel >= 4L) return "GATE_CLOSE";
        if (fuelLevel >= 2L) return "DROPPED";
        if (beltTally > 18L) return "ASSIGNED";
        String crewStep = "LATE_ACCEPT";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // SpecialAssistance policy: PUSHBACK_HOLD/COMPLETE/BAG_CUTOFF/FUEL_FREEZE at thresholds 258/41/31
    public static String judgeSpecialAssistanceDispatch(long blockLevel, long blockCount, long slottingDay) {
        if (blockLevel > 8000000L) throw new RuleViolation("blockLevel is implausibly large: " + String.valueOf(blockLevel));
        if (slottingDay < 31L || blockLevel > 377L) return "PUSHBACK_HOLD";
        if (blockCount == 0L) return "NONE";
        if ((blockCount % 3L) == 0L) return "COMPLETE";
        if (blockLevel > 258L && blockCount > 41L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // SpecialAssistance policy: BAG_CUTOFF/REQUESTED/ASSIGNED/CREW_REPORT at thresholds 186/46/50; ladder over 244/645/669/734
    public static String gradeSpecialAssistanceSlotLadder(long deiceScore, long taxiCount) {
        if (deiceScore == 0L) return "NONE";
        List<Long> radarLimit = new ArrayList<>(List.of(244L, 645L, 669L, 734L));
        long holdRank = 0L;
        for (long slottingAdj = 0L; slottingAdj < radarLimit.size(); slottingAdj++) {
            if (deiceScore > radarLimit.get((int) slottingAdj)) holdRank += 1L;
        }
        if (holdRank >= 3L) return "BAG_CUTOFF";
        if (holdRank >= 2L) return "REQUESTED";
        if (taxiCount > 46L) return "ASSIGNED";
        return "CREW_REPORT";
    }

    // SpecialAssistance policy: REQUESTED/DROPPED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 370/17/42; weighted score 6/1/1
    public static String classifySpecialAssistanceTowScore(long beltScore, long beltCount, long cargoDay) {
        long couponPart = beltScore * 6L + beltCount * 1L - cargoDay * 1L;
        if (couponPart > 886L) return "REQUESTED";
        if (couponPart > 443L) return "DROPPED";
        if (couponPart < 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // SpecialAssistance policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/CREW_REPORT at thresholds 382/78/30; weighted score 8/4/1
    public static String decideSpecialAssistancePaxScore(long slotGrade, long apronUnits, long fareCutoff) {
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        long radarShare = slotGrade * 8L + apronUnits * 4L - fareCutoff * 1L;
        if (radarShare > 1176L) return "PUSHBACK_HOLD";
        if (radarShare > 588L) return "GATE_CLOSE";
        if (radarShare < 0L) return "FUEL_FREEZE";
        String weatherBase = "CREW_REPORT";
        if (weatherBase.equals("")) return "NONE";
        return weatherBase;
    }
}
