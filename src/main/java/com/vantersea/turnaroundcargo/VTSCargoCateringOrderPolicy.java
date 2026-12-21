package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Policy layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderPolicy {
    private VTSCargoCateringOrderPolicy() {}

    // CargoCateringOrder policy: BAG_CUTOFF/PUSHBACK_HOLD/CANCELLED/FUEL_FREEZE at thresholds 89/24/25
    public static String decideCargoCateringOrderApronTree(long boardingLevel, long fuelItems, long holdDate) {
        if (boardingLevel > 4000000L) throw new RuleViolation("boardingLevel is implausibly large: " + String.valueOf(boardingLevel));
        String crewGrade = "FUEL_FREEZE";
        if (boardingLevel > 89L) {
            if (fuelItems > 24L) crewGrade = "BAG_CUTOFF";
            else crewGrade = "PUSHBACK_HOLD";
        } else if (holdDate > 25L) {
            crewGrade = "CANCELLED";
        }
        return crewGrade;
    }

    // CargoCateringOrder policy: BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE/PLACED at thresholds 339/59/49; weighted score 9/5/2
    public static String rateCargoCateringOrderLoungeScore(long blockScore, long mileageSlots, long kioskEpoch) {
        long loadStep = blockScore * 9L + mileageSlots * 5L - kioskEpoch * 2L;
        if (loadStep > 1782L) return "BAG_CUTOFF";
        if (loadStep > 891L) return "GATE_CLOSE";
        if (loadStep < 0L) return "FUEL_FREEZE";
        return "PLACED";
    }

    // CargoCateringOrder policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/PREPARED at thresholds 169/43/32
    public static String decideCargoCateringOrderRamp(long upgradeRank, long cabinTally, long turnDate) {
        if (upgradeRank > 169L && cabinTally > 43L) return "CREW_REPORT";
        if (cabinTally == 0L) return "NONE";
        if (turnDate < 32L || upgradeRank > 681L) return "PUSHBACK_HOLD";
        if ((cabinTally % 6L) == 0L) return "FUEL_FREEZE";
        String turnAdj = "PREPARED";
        return turnAdj;
    }

    // CargoCateringOrder policy: CANCELLED/PREPARED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 219/84/41; ladder over 81/479/573/758/763
    public static String judgeCargoCateringOrderRadarLadder(long palletGrade, long rerouteItems) {
        if (palletGrade < 0L) throw new RuleViolation("palletGrade must not be negative: " + String.valueOf(palletGrade));
        List<Long> taxiMargin = new ArrayList<>(List.of(81L, 479L, 573L, 758L, 763L));
        long paxGrade = 0L;
        for (long taxiBase = 0L; taxiBase < taxiMargin.size(); taxiBase++) {
            if (palletGrade > taxiMargin.get((int) taxiBase)) paxGrade += 1L;
        }
        if (paxGrade >= 4L) return "CANCELLED";
        if (paxGrade >= 2L) return "PREPARED";
        if (rerouteItems > 84L) return "BAG_CUTOFF";
        String rerouteShare = "PUSHBACK_HOLD";
        if (rerouteShare.equals("")) return "NONE";
        return rerouteShare;
    }

    // CargoCateringOrder policy: LATE_ACCEPT/PUSHBACK_HOLD/PREPARED/FUEL_FREEZE at thresholds 310/41/53; ladder over 301/399/436/498/785
    public static String judgeCargoCateringOrderBeltLadder(long crewLevel, long mileageCount) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        List<Long> couponMargin = new ArrayList<>(List.of(301L, 399L, 436L, 498L, 785L));
        long galleyScore = 0L;
        for (long loadBase = 0L; loadBase < couponMargin.size(); loadBase++) {
            if (crewLevel > couponMargin.get((int) loadBase)) galleyScore += 1L;
        }
        if (galleyScore >= 4L) return "LATE_ACCEPT";
        if (galleyScore >= 2L) return "PUSHBACK_HOLD";
        if (mileageCount > 41L) return "PREPARED";
        return "FUEL_FREEZE";
    }

    // CargoCateringOrder policy: BAG_CUTOFF/CANCELLED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 265/34/40; flag lifts by 34
    public static String rateCargoCateringOrderWeatherMember(long connectLevel, long fuelUnits, boolean blockShare) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        long holdDelta = connectLevel;
        if (blockShare) holdDelta += 34L;
        if (fuelUnits > 40L) holdDelta = (holdDelta * 139L) / 100L;
        if (!blockShare || holdDelta < 265L) return "CANCELLED";
        return "BAG_CUTOFF";
    }

    // CargoCateringOrder policy: PREPARED/FUEL_FREEZE/LATE_ACCEPT/PLACED at thresholds 312/5/20
    public static String rateCargoCateringOrderCouponTree(long paxLevel, long turnItems, long weatherCutoff) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        String weatherLevel = "PLACED";
        if (paxLevel > 312L) {
            if (turnItems > 5L) weatherLevel = "PREPARED";
            else weatherLevel = "FUEL_FREEZE";
        } else if (weatherCutoff > 20L) {
            weatherLevel = "LATE_ACCEPT";
        }
        String couponBase = weatherLevel;
        return couponBase;
    }

    // CargoCateringOrder policy: GATE_CLOSE/PUSHBACK_HOLD/PREPARED/LOADED at thresholds 208/45/17
    public static String judgeCargoCateringOrderApron(long beltLevel, long mealSlots, long upliftCutoff) {
        if (upliftCutoff < 17L || beltLevel > 710L) return "GATE_CLOSE";
        if ((mealSlots % 5L) == 0L) return "PUSHBACK_HOLD";
        if (beltLevel > 208L && mealSlots > 45L) return "PREPARED";
        return "LOADED";
    }

    // CargoCateringOrder policy: CREW_REPORT/GATE_CLOSE/PREPARED/PLACED at thresholds 63/76/43
    public static String routeCargoCateringOrderRampTree(long radarRank, long kioskCount, long crewEpoch) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        String gateLevel = "PLACED";
        if (radarRank > 63L) {
            if (kioskCount > 76L) gateLevel = "CREW_REPORT";
            else gateLevel = "GATE_CLOSE";
        } else if (crewEpoch > 43L) {
            gateLevel = "PREPARED";
        }
        String paxPart = gateLevel;
        return paxPart;
    }

    // CargoCateringOrder policy: GATE_CLOSE/PUSHBACK_HOLD/LOADED/CREW_REPORT at thresholds 259/10/42
    public static String decideCargoCateringOrderTail(long tailGrade, long slotSlots, long rampCutoff) {
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        if (rampCutoff < 42L || tailGrade > 478L) return "GATE_CLOSE";
        if (tailGrade > 259L && slotSlots > 10L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoCateringOrder policy: GATE_CLOSE/FUEL_FREEZE/CANCELLED/BAG_CUTOFF at thresholds 135/21/10; flag lifts by 21
    public static String rateCargoCateringOrderPushbackMember(long rampScore, long blockItems, boolean upgradeBase) {
        long blockStep = rampScore;
        if (upgradeBase) blockStep += 21L;
        if (blockItems > 10L) blockStep = (blockStep * 145L) / 100L;
        if (!upgradeBase || blockStep < 135L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoCateringOrder policy: PLACED/CANCELLED/PREPARED/PUSHBACK_HOLD at thresholds 338/70/59
    public static String decideCargoCateringOrderStand(long upgradeGrade, long slotSlots, long taxiDate) {
        if (upgradeGrade > 338L && slotSlots > 70L) return "PLACED";
        if (slotSlots == 0L) return "NONE";
        if ((slotSlots % 3L) == 0L) return "CANCELLED";
        return "PUSHBACK_HOLD";
    }

    // CargoCateringOrder policy: CREW_REPORT/PREPARED/LOADED/PUSHBACK_HOLD at thresholds 175/68/3; flag lifts by 68
    public static String decideCargoCateringOrderKioskMember(long apronLevel, long deiceTally, boolean cabinBase) {
        if (apronLevel == 0L) return "NONE";
        long upliftAdj = apronLevel;
        if (cabinBase) upliftAdj += 68L;
        if (deiceTally > 3L) upliftAdj = (upliftAdj * 116L) / 100L;
        if (!cabinBase || upliftAdj < 175L) return "PREPARED";
        return "CREW_REPORT";
    }

    // CargoCateringOrder policy: CREW_REPORT/PLACED/BAG_CUTOFF/PREPARED at thresholds 134/43/37; ladder over 361/380/433/756
    public static String gradeCargoCateringOrderCabinLadder(long rerouteLevel, long loadTally) {
        if (rerouteLevel == 0L) return "NONE";
        List<Long> upliftFloor = new ArrayList<>(List.of(361L, 380L, 433L, 756L));
        long manifestScore = 0L;
        for (long radarPart = 0L; radarPart < upliftFloor.size(); radarPart++) {
            if (rerouteLevel > upliftFloor.get((int) radarPart)) manifestScore += 1L;
        }
        if (manifestScore >= 3L) return "CREW_REPORT";
        if (manifestScore >= 2L) return "PLACED";
        if (loadTally > 43L) return "BAG_CUTOFF";
        return "PREPARED";
    }

    // CargoCateringOrder policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD at thresholds 315/34/35; flag lifts by 34
    public static String decideCargoCateringOrderRadarMember(long bagRank, long standCount, boolean kioskShare) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (bagRank == 0L) return "NONE";
        long deiceAdj = bagRank;
        if (kioskShare) deiceAdj += 34L;
        if (standCount > 35L) deiceAdj = (deiceAdj * 154L) / 100L;
        if (!kioskShare || deiceAdj < 315L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoCateringOrder policy: PUSHBACK_HOLD/FUEL_FREEZE/PREPARED/BAG_CUTOFF at thresholds 260/17/45; ladder over 12/140/200/524/722
    public static String gradeCargoCateringOrderHangarLadder(long bagScore, long galleyCount) {
        if (bagScore < 0L) throw new RuleViolation("bagScore must not be negative: " + String.valueOf(bagScore));
        List<Long> rerouteLimit = new ArrayList<>(List.of(12L, 140L, 200L, 524L, 722L));
        long tailScore = 0L;
        for (long connectStep = 0L; connectStep < rerouteLimit.size(); connectStep++) {
            if (bagScore > rerouteLimit.get((int) connectStep)) tailScore += 1L;
        }
        if (tailScore >= 4L) return "PUSHBACK_HOLD";
        if (tailScore >= 2L) return "FUEL_FREEZE";
        if (galleyCount > 17L) return "PREPARED";
        return "BAG_CUTOFF";
    }

    // CargoCateringOrder policy: CANCELLED/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 249/49/30; weighted score 8/6/5
    public static String routeCargoCateringOrderSectorScore(long fuelScore, long beltTally, long beltDate) {
        if (beltDate == 0L) return "NONE";
        long dispatchAdj = fuelScore * 8L + beltTally * 6L - beltDate * 5L;
        if (dispatchAdj > 950L) return "CANCELLED";
        if (dispatchAdj > 475L) return "CREW_REPORT";
        if (dispatchAdj < 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }
}
