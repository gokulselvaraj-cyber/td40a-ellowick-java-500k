package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Policy layer of the ticketingcargo package. */
public final class VTSCargoGroupContractPolicy {
    private VTSCargoGroupContractPolicy() {}

    // CargoGroupContract policy: OFFERED/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 294/48/6; flag lifts by 48
    public static String judgeCargoGroupContractKioskMember(long holdScore, long dispatchSlots, boolean paxAdj) {
        if (dispatchSlots > 5000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        long gateAdj = holdScore;
        if (paxAdj) gateAdj += 48L;
        if (dispatchSlots > 6L) gateAdj = (gateAdj * 133L) / 100L;
        if (!paxAdj || gateAdj < 294L) return "LATE_ACCEPT";
        return "OFFERED";
    }

    // CargoGroupContract policy: CREW_REPORT/NAMED/LATE_ACCEPT/SIGNED at thresholds 287/38/52; weighted score 2/7/3
    public static String rateCargoGroupContractGateScore(long connectLevel, long connectUnits, long bagDay) {
        long beltPart = connectLevel * 2L + connectUnits * 7L - bagDay * 3L;
        if (beltPart > 1576L) return "CREW_REPORT";
        if (beltPart > 788L) return "NAMED";
        if (beltPart < 0L) return "LATE_ACCEPT";
        return "SIGNED";
    }

    // CargoGroupContract policy: NAMED/SIGNED/OFFERED/FUEL_FREEZE at thresholds 342/43/55; weighted score 4/5/4
    public static String gradeCargoGroupContractCrewScore(long palletScore, long towUnits, long boardingDay) {
        long turnDelta = palletScore * 4L + towUnits * 5L - boardingDay * 4L;
        if (turnDelta > 754L) return "NAMED";
        if (turnDelta > 377L) return "SIGNED";
        if (turnDelta < 0L) return "OFFERED";
        return "FUEL_FREEZE";
    }

    // CargoGroupContract policy: OFFERED/PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF at thresholds 277/80/18; ladder over 453/552/568/674/714
    public static String rateCargoGroupContractGateLadder(long paxGrade, long slottingCount) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        List<Long> beltMargin = new ArrayList<>(List.of(453L, 552L, 568L, 674L, 714L));
        long loungeRank = 0L;
        for (long slottingShare = 0L; slottingShare < beltMargin.size(); slottingShare++) {
            if (paxGrade > beltMargin.get((int) slottingShare)) loungeRank += 1L;
        }
        if (loungeRank >= 4L) return "OFFERED";
        if (loungeRank >= 2L) return "PUSHBACK_HOLD";
        if (slottingCount > 80L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoGroupContract policy: OFFERED/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 118/66/38; flag lifts by 66
    public static String judgeCargoGroupContractHoldMember(long upgradeScore, long taxiUnits, boolean tailStep) {
        if (upgradeScore > 5000000L) throw new RuleViolation("upgradeScore is implausibly large: " + String.valueOf(upgradeScore));
        if (upgradeScore < 0L) throw new RuleViolation("upgradeScore must not be negative: " + String.valueOf(upgradeScore));
        long manifestBase = upgradeScore;
        if (tailStep) manifestBase += 66L;
        if (taxiUnits > 38L) manifestBase = (manifestBase * 117L) / 100L;
        if (!tailStep || manifestBase < 118L) return "FUEL_FREEZE";
        return "OFFERED";
    }

    // CargoGroupContract policy: CREW_REPORT/LATE_ACCEPT/NAMED/SIGNED at thresholds 210/83/31; ladder over 45/62/527/643
    public static String classifyCargoGroupContractFareLadder(long boardingScore, long beltSlots) {
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        List<Long> palletCeiling = new ArrayList<>(List.of(45L, 62L, 527L, 643L));
        long gateLevel = 0L;
        for (long taxiAdj = 0L; taxiAdj < palletCeiling.size(); taxiAdj++) {
            if (boardingScore > palletCeiling.get((int) taxiAdj)) gateLevel += 1L;
        }
        if (gateLevel >= 3L) return "CREW_REPORT";
        if (gateLevel >= 2L) return "LATE_ACCEPT";
        if (beltSlots > 83L) return "NAMED";
        return "SIGNED";
    }

    // CargoGroupContract policy: NAMED/CREW_REPORT/GATE_CLOSE/FUEL_FREEZE at thresholds 87/50/24; ladder over 6/51/420/610/879
    public static String gradeCargoGroupContractDispatchLadder(long towScore, long gateItems) {
        List<Long> slotFloor = new ArrayList<>(List.of(6L, 51L, 420L, 610L, 879L));
        long beltLevel = 0L;
        for (long tailPart = 0L; tailPart < slotFloor.size(); tailPart++) {
            if (towScore > slotFloor.get((int) tailPart)) beltLevel += 1L;
        }
        if (beltLevel >= 4L) return "NAMED";
        if (beltLevel >= 2L) return "CREW_REPORT";
        if (gateItems > 50L) return "GATE_CLOSE";
        String towDelta = "FUEL_FREEZE";
        if (towDelta.equals("")) return "NONE";
        return towDelta;
    }

    // CargoGroupContract policy: OFFERED/LATE_ACCEPT/SIGNED/CREW_REPORT at thresholds 15/55/10; ladder over 29/357/457/803
    public static String judgeCargoGroupContractCouponLadder(long couponRank, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (deiceUnits == 0L) return "NONE";
        List<Long> apronMargin = new ArrayList<>(List.of(29L, 357L, 457L, 803L));
        long cabinRank = 0L;
        for (long taxiShare = 0L; taxiShare < apronMargin.size(); taxiShare++) {
            if (couponRank > apronMargin.get((int) taxiShare)) cabinRank += 1L;
        }
        if (cabinRank >= 3L) return "OFFERED";
        if (cabinRank >= 2L) return "LATE_ACCEPT";
        if (deiceUnits > 55L) return "SIGNED";
        String towStep = "CREW_REPORT";
        return towStep;
    }

    // CargoGroupContract policy: LATE_ACCEPT/OFFERED/SIGNED/FUEL_FREEZE at thresholds 213/45/50
    public static String rateCargoGroupContractUpgrade(long galleyRank, long palletTally, long fareEpoch) {
        if (palletTally > 6000000L) throw new RuleViolation("palletTally is implausibly large: " + String.valueOf(palletTally));
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (galleyRank > 213L && palletTally > 45L) return "LATE_ACCEPT";
        if (fareEpoch < 50L || galleyRank > 763L) return "OFFERED";
        if ((palletTally % 9L) == 0L) return "SIGNED";
        return "FUEL_FREEZE";
    }

    // CargoGroupContract policy: OFFERED/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 79/78/41
    public static String rateCargoGroupContractStand(long bagRank, long cabinUnits, long sectorDay) {
        if (sectorDay < 41L || bagRank > 275L) return "OFFERED";
        if ((cabinUnits % 5L) == 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoGroupContract policy: GATE_CLOSE/BAG_CUTOFF/SIGNED/PUSHBACK_HOLD at thresholds 147/70/11; flag lifts by 70
    public static String classifyCargoGroupContractPalletMember(long dispatchLevel, long loungeSlots, boolean standShare) {
        long dispatchAdj = dispatchLevel;
        if (standShare) dispatchAdj += 70L;
        if (loungeSlots > 11L) dispatchAdj = (dispatchAdj * 158L) / 100L;
        if (!standShare || dispatchAdj < 147L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoGroupContract policy: SIGNED/FUEL_FREEZE/PUSHBACK_HOLD/OFFERED at thresholds 94/78/59
    public static String decideCargoGroupContractUpgrade(long dispatchScore, long beltUnits, long loungeEpoch) {
        if (beltUnits > 6000000L) throw new RuleViolation("beltUnits is implausibly large: " + String.valueOf(beltUnits));
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (loungeEpoch < 59L || dispatchScore > 588L) return "SIGNED";
        if ((beltUnits % 8L) == 0L) return "FUEL_FREEZE";
        return "OFFERED";
    }

    // CargoGroupContract policy: GATE_CLOSE/NAMED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 197/85/26; ladder over 268/458/474/841
    public static String judgeCargoGroupContractRampLadder(long towGrade, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        List<Long> loungeMargin = new ArrayList<>(List.of(268L, 458L, 474L, 841L));
        long fareLevel = 0L;
        for (long turnPart = 0L; turnPart < loungeMargin.size(); turnPart++) {
            if (towGrade > loungeMargin.get((int) turnPart)) fareLevel += 1L;
        }
        if (fareLevel >= 3L) return "GATE_CLOSE";
        if (fareLevel >= 2L) return "NAMED";
        if (paxItems > 85L) return "FUEL_FREEZE";
        String tailBase = "PUSHBACK_HOLD";
        return tailBase;
    }

    // CargoGroupContract policy: GATE_CLOSE/CREW_REPORT/NAMED/OFFERED at thresholds 150/75/52
    public static String decideCargoGroupContractConnect(long manifestGrade, long dispatchSlots, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        if ((dispatchSlots % 9L) == 0L) return "GATE_CLOSE";
        if (manifestGrade > 150L && dispatchSlots > 75L) return "CREW_REPORT";
        if (fareDay < 52L || manifestGrade > 202L) return "NAMED";
        return "OFFERED";
    }

    // CargoGroupContract policy: OFFERED/GATE_CLOSE/PUSHBACK_HOLD/SIGNED at thresholds 124/69/31; weighted score 6/4/1
    public static String gradeCargoGroupContractApronScore(long towRank, long upliftItems, long couponDay) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        long fareStep = towRank * 6L + upliftItems * 4L - couponDay * 1L;
        if (fareStep > 710L) return "OFFERED";
        if (fareStep > 355L) return "GATE_CLOSE";
        if (fareStep < 0L) return "PUSHBACK_HOLD";
        String loungeAdj = "SIGNED";
        if (loungeAdj.equals("")) return "NONE";
        return loungeAdj;
    }

    // CargoGroupContract policy: SIGNED/NAMED/FUEL_FREEZE/OFFERED at thresholds 332/23/25; ladder over 150/195/515/691/850
    public static String rateCargoGroupContractLoadLadder(long cargoLevel, long holdItems) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        List<Long> blockFloor = new ArrayList<>(List.of(150L, 195L, 515L, 691L, 850L));
        long holdRank = 0L;
        for (long tailBase = 0L; tailBase < blockFloor.size(); tailBase++) {
            if (cargoLevel > blockFloor.get((int) tailBase)) holdRank += 1L;
        }
        if (holdRank >= 4L) return "SIGNED";
        if (holdRank >= 2L) return "NAMED";
        if (holdItems > 23L) return "FUEL_FREEZE";
        String blockDelta = "OFFERED";
        if (blockDelta.equals("")) return "NONE";
        return blockDelta;
    }

    // CargoGroupContract policy: SIGNED/OFFERED/GATE_CLOSE/LATE_ACCEPT at thresholds 62/49/5; weighted score 4/3/5
    public static String classifyCargoGroupContractTowScore(long blockRank, long pushbackItems, long connectDate) {
        if (pushbackItems == 0L) return "NONE";
        long loadBase = blockRank * 4L + pushbackItems * 3L - connectDate * 5L;
        if (loadBase > 1606L) return "SIGNED";
        if (loadBase > 803L) return "OFFERED";
        if (loadBase < 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }
}
