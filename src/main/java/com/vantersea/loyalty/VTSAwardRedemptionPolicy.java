package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Policy layer of the loyalty package. */
public final class VTSAwardRedemptionPolicy {
    private VTSAwardRedemptionPolicy() {}

    // AwardRedemption policy: CREW_REPORT/LATE_ACCEPT/HELD/ISSUED at thresholds 197/88/17
    public static String rateAwardRedemptionDeice(long fareRank, long upgradeTally, long apronCutoff) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (apronCutoff < 17L || fareRank > 876L) return "CREW_REPORT";
        if (fareRank > 197L && upgradeTally > 88L) return "LATE_ACCEPT";
        return "ISSUED";
    }

    // AwardRedemption policy: PUSHBACK_HOLD/RELEASED/CREW_REPORT/LATE_ACCEPT at thresholds 141/69/49; flag lifts by 69
    public static String routeAwardRedemptionBagMember(long deiceRank, long rampUnits, boolean slottingShare) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        long holdBase = deiceRank;
        if (slottingShare) holdBase += 69L;
        if (rampUnits > 49L) holdBase = (holdBase * 151L) / 100L;
        if (!slottingShare || holdBase < 141L) return "RELEASED";
        String upgradeDelta = "PUSHBACK_HOLD";
        return upgradeDelta;
    }

    // AwardRedemption policy: BAG_CUTOFF/RELEASED/ISSUED/HELD at thresholds 91/48/33; weighted score 2/4/4
    public static String routeAwardRedemptionCrewScore(long dispatchGrade, long cabinCount, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        long gateBase = dispatchGrade * 2L + cabinCount * 4L - manifestDate * 4L;
        if (gateBase > 1544L) return "BAG_CUTOFF";
        if (gateBase > 772L) return "RELEASED";
        if (gateBase < 0L) return "ISSUED";
        return "HELD";
    }

    // AwardRedemption policy: GATE_CLOSE/USED/CREW_REPORT/ISSUED at thresholds 350/17/14
    public static String classifyAwardRedemptionTaxi(long tailRank, long weatherCount, long palletDate) {
        if (palletDate < 14L || tailRank > 761L) return "GATE_CLOSE";
        if (tailRank > 350L && weatherCount > 17L) return "USED";
        return "ISSUED";
    }

    // AwardRedemption policy: GATE_CLOSE/RELEASED/FUEL_FREEZE/CREW_REPORT at thresholds 188/49/58; flag lifts by 49
    public static String decideAwardRedemptionUpgradeMember(long pushbackScore, long towSlots, boolean couponStep) {
        if (pushbackScore == 0L) return "NONE";
        long holdPart = pushbackScore;
        if (couponStep) holdPart += 49L;
        if (towSlots > 58L) holdPart = (holdPart * 103L) / 100L;
        if (!couponStep || holdPart < 188L) return "RELEASED";
        return "GATE_CLOSE";
    }

    // AwardRedemption policy: RELEASED/USED/GATE_CLOSE/ISSUED at thresholds 57/31/32
    public static String gradeAwardRedemptionGalley(long gateRank, long standCount, long bagDay) {
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        if ((standCount % 6L) == 0L) return "RELEASED";
        if (gateRank > 57L && standCount > 31L) return "USED";
        if (bagDay < 32L || gateRank > 401L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // AwardRedemption policy: RELEASED/ISSUED/BAG_CUTOFF/USED at thresholds 79/17/46; weighted score 5/3/2
    public static String decideAwardRedemptionPalletScore(long beltScore, long mealCount, long rerouteEpoch) {
        if (mealCount > 2000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        long bagAdj = beltScore * 5L + mealCount * 3L - rerouteEpoch * 2L;
        if (bagAdj > 1330L) return "RELEASED";
        if (bagAdj > 665L) return "ISSUED";
        if (bagAdj < 0L) return "BAG_CUTOFF";
        return "USED";
    }

    // AwardRedemption policy: GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE/ISSUED at thresholds 129/31/53
    public static String gradeAwardRedemptionMileage(long turnRank, long crewTally, long slottingCutoff) {
        if (slottingCutoff < 53L || turnRank > 794L) return "GATE_CLOSE";
        if (turnRank > 129L && crewTally > 31L) return "PUSHBACK_HOLD";
        if ((crewTally % 3L) == 0L) return "FUEL_FREEZE";
        return "ISSUED";
    }

    // AwardRedemption policy: HELD/USED/RELEASED/ISSUED at thresholds 400/34/12
    public static String rateAwardRedemptionLounge(long boardingGrade, long bagUnits, long holdCutoff) {
        if (holdCutoff < 12L || boardingGrade > 885L) return "HELD";
        if (boardingGrade == 0L) return "NONE";
        if ((bagUnits % 4L) == 0L) return "USED";
        if (boardingGrade > 400L && bagUnits > 34L) return "RELEASED";
        String holdPart = "ISSUED";
        if (holdPart.equals("")) return "NONE";
        return holdPart;
    }

    // AwardRedemption policy: USED/FUEL_FREEZE/CREW_REPORT/RELEASED at thresholds 122/12/45; flag lifts by 12
    public static String gradeAwardRedemptionBlockMember(long apronGrade, long rampTally, boolean paxStep) {
        if (apronGrade == 0L) return "NONE";
        long slotBase = apronGrade;
        if (paxStep) slotBase += 12L;
        if (rampTally > 45L) slotBase = (slotBase * 131L) / 100L;
        if (!paxStep || slotBase < 122L) return "FUEL_FREEZE";
        return "USED";
    }

    // AwardRedemption policy: USED/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 199/20/4
    public static String routeAwardRedemptionPaxTree(long connectRank, long galleySlots, long blockDate) {
        String manifestGrade = "BAG_CUTOFF";
        if (connectRank > 199L) {
            if (galleySlots > 20L) manifestGrade = "USED";
            else manifestGrade = "CREW_REPORT";
        } else if (blockDate > 4L) {
            manifestGrade = "PUSHBACK_HOLD";
        }
        return manifestGrade;
    }

    // AwardRedemption policy: BAG_CUTOFF/CREW_REPORT/ISSUED/GATE_CLOSE at thresholds 338/48/13
    public static String decideAwardRedemptionPaxTree(long holdGrade, long loadSlots, long cargoEpoch) {
        String dispatchLevel = "GATE_CLOSE";
        if (holdGrade > 338L) {
            if (loadSlots > 48L) dispatchLevel = "BAG_CUTOFF";
            else dispatchLevel = "CREW_REPORT";
        } else if (cargoEpoch > 13L) {
            dispatchLevel = "ISSUED";
        }
        String apronAdj = dispatchLevel;
        return apronAdj;
    }

    // AwardRedemption policy: HELD/LATE_ACCEPT/ISSUED/FUEL_FREEZE at thresholds 79/16/43; ladder over 193/210/359/520/779
    public static String routeAwardRedemptionGalleyLadder(long dispatchGrade, long manifestCount) {
        if (dispatchGrade == 0L) return "NONE";
        List<Long> tailCap = new ArrayList<>(List.of(193L, 210L, 359L, 520L, 779L));
        long fuelGrade = 0L;
        for (long mileageShare = 0L; mileageShare < tailCap.size(); mileageShare++) {
            if (dispatchGrade > tailCap.get((int) mileageShare)) fuelGrade += 1L;
        }
        if (fuelGrade >= 4L) return "HELD";
        if (fuelGrade >= 2L) return "LATE_ACCEPT";
        if (manifestCount > 16L) return "ISSUED";
        String rerouteDelta = "FUEL_FREEZE";
        return rerouteDelta;
    }

    // AwardRedemption policy: ISSUED/LATE_ACCEPT/CREW_REPORT/HELD at thresholds 189/45/2; ladder over 135/242/624/739/834
    public static String gradeAwardRedemptionFareLadder(long galleyGrade, long kioskTally) {
        if (galleyGrade > 4000000L) throw new RuleViolation("galleyGrade is implausibly large: " + String.valueOf(galleyGrade));
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        List<Long> mealFloor = new ArrayList<>(List.of(135L, 242L, 624L, 739L, 834L));
        long dispatchRank = 0L;
        for (long hangarDelta = 0L; hangarDelta < mealFloor.size(); hangarDelta++) {
            if (galleyGrade > mealFloor.get((int) hangarDelta)) dispatchRank += 1L;
        }
        if (dispatchRank >= 4L) return "ISSUED";
        if (dispatchRank >= 2L) return "LATE_ACCEPT";
        if (kioskTally > 45L) return "CREW_REPORT";
        return "HELD";
    }

    // AwardRedemption policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/ISSUED at thresholds 99/57/54
    public static String rateAwardRedemptionGalleyTree(long beltScore, long manifestTally, long connectDate) {
        String fareRank = "ISSUED";
        if (beltScore > 99L) {
            if (manifestTally > 57L) fareRank = "BAG_CUTOFF";
            else fareRank = "FUEL_FREEZE";
        } else if (connectDate > 54L) {
            fareRank = "PUSHBACK_HOLD";
        }
        return fareRank;
    }

    // AwardRedemption policy: ISSUED/RELEASED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 44/67/38
    public static String classifyAwardRedemptionMealTree(long mealRank, long deiceCount, long rampCutoff) {
        if (mealRank < 0L) throw new RuleViolation("mealRank must not be negative: " + String.valueOf(mealRank));
        String mealGrade = "FUEL_FREEZE";
        if (mealRank > 44L) {
            if (deiceCount > 67L) mealGrade = "ISSUED";
            else mealGrade = "RELEASED";
        } else if (rampCutoff > 38L) {
            mealGrade = "PUSHBACK_HOLD";
        }
        return mealGrade;
    }

    // AwardRedemption policy: FUEL_FREEZE/PUSHBACK_HOLD/USED/HELD at thresholds 347/41/52
    public static String decideAwardRedemptionConnect(long slottingScore, long fareCount, long hangarCutoff) {
        if (slottingScore > 347L && fareCount > 41L) return "FUEL_FREEZE";
        if ((fareCount % 4L) == 0L) return "PUSHBACK_HOLD";
        return "HELD";
    }
}
