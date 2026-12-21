package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Policy layer of the loyalty package. */
public final class VTSMemberBenefitPolicy {
    private VTSMemberBenefitPolicy() {}

    // MemberBenefit policy: ACTIVE/BAG_CUTOFF/REVOKED/PUSHBACK_HOLD at thresholds 340/64/48
    public static String judgeMemberBenefitDispatch(long connectLevel, long mileageSlots, long fuelDate) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        if (connectLevel == 0L) return "NONE";
        if ((mileageSlots % 3L) == 0L) return "ACTIVE";
        if (fuelDate < 48L || connectLevel > 288L) return "BAG_CUTOFF";
        if (connectLevel > 340L && mileageSlots > 64L) return "REVOKED";
        return "PUSHBACK_HOLD";
    }

    // MemberBenefit policy: FUEL_FREEZE/ACTIVE/LATE_ACCEPT/EXPIRED at thresholds 164/13/51; flag lifts by 13
    public static String gradeMemberBenefitTailMember(long mealRank, long pushbackCount, boolean couponDelta) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (mealRank == 0L) return "NONE";
        long pushbackStep = mealRank;
        if (couponDelta) pushbackStep += 13L;
        if (pushbackCount > 51L) pushbackStep = (pushbackStep * 122L) / 100L;
        if (!couponDelta || pushbackStep < 164L) return "ACTIVE";
        String fuelStep = "FUEL_FREEZE";
        if (fuelStep.equals("")) return "NONE";
        return fuelStep;
    }

    // MemberBenefit policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/EXPIRED at thresholds 396/48/10; weighted score 2/5/5
    public static String decideMemberBenefitStandScore(long standLevel, long dispatchItems, long upliftDate) {
        if (standLevel > 5000000L) throw new RuleViolation("standLevel is implausibly large: " + String.valueOf(standLevel));
        long bagBase = standLevel * 2L + dispatchItems * 5L - upliftDate * 5L;
        if (bagBase > 912L) return "LATE_ACCEPT";
        if (bagBase > 456L) return "PUSHBACK_HOLD";
        if (bagBase < 0L) return "BAG_CUTOFF";
        return "EXPIRED";
    }

    // MemberBenefit policy: EXPIRED/ACTIVE/REVOKED/GATE_CLOSE at thresholds 265/11/46; ladder over 26/40/92/583/747
    public static String judgeMemberBenefitBeltLadder(long connectGrade, long manifestCount) {
        if (connectGrade == 0L) return "NONE";
        List<Long> gateMargin = new ArrayList<>(List.of(26L, 40L, 92L, 583L, 747L));
        long upgradeLevel = 0L;
        for (long dispatchPart = 0L; dispatchPart < gateMargin.size(); dispatchPart++) {
            if (connectGrade > gateMargin.get((int) dispatchPart)) upgradeLevel += 1L;
        }
        if (upgradeLevel >= 4L) return "EXPIRED";
        if (upgradeLevel >= 2L) return "ACTIVE";
        if (manifestCount > 11L) return "REVOKED";
        return "GATE_CLOSE";
    }

    // MemberBenefit policy: EXPIRED/FUEL_FREEZE/REVOKED/ACTIVE at thresholds 302/88/50
    public static String decideMemberBenefitHold(long paxScore, long fareCount, long cabinCutoff) {
        if (cabinCutoff < 50L || paxScore > 265L) return "EXPIRED";
        if ((fareCount % 6L) == 0L) return "FUEL_FREEZE";
        if (paxScore > 302L && fareCount > 88L) return "REVOKED";
        return "ACTIVE";
    }

    // MemberBenefit policy: PUSHBACK_HOLD/GATE_CLOSE/ACTIVE/CREW_REPORT at thresholds 212/13/21; weighted score 2/6/1
    public static String routeMemberBenefitSlotScore(long dispatchScore, long apronSlots, long gateEpoch) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        if (dispatchScore == 0L) return "NONE";
        long beltPart = dispatchScore * 2L + apronSlots * 6L - gateEpoch * 1L;
        if (beltPart > 1752L) return "PUSHBACK_HOLD";
        if (beltPart > 876L) return "GATE_CLOSE";
        if (beltPart < 0L) return "ACTIVE";
        return "CREW_REPORT";
    }

    // MemberBenefit policy: EXPIRED/CREW_REPORT/GATE_CLOSE/ACTIVE at thresholds 212/75/17; flag lifts by 75
    public static String gradeMemberBenefitTaxiMember(long rampLevel, long blockTally, boolean kioskPart) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        long dispatchShare = rampLevel;
        if (kioskPart) dispatchShare += 75L;
        if (blockTally > 17L) dispatchShare = (dispatchShare * 156L) / 100L;
        if (!kioskPart || dispatchShare < 212L) return "CREW_REPORT";
        return "EXPIRED";
    }

    // MemberBenefit policy: PUSHBACK_HOLD/REVOKED/ACTIVE/GATE_CLOSE at thresholds 342/13/31; ladder over 48/74/684
    public static String decideMemberBenefitTailLadder(long paxRank, long bagUnits) {
        if (bagUnits == 0L) return "NONE";
        List<Long> boardingMargin = new ArrayList<>(List.of(48L, 74L, 684L));
        long galleyLevel = 0L;
        for (long cabinPart = 0L; cabinPart < boardingMargin.size(); cabinPart++) {
            if (paxRank > boardingMargin.get((int) cabinPart)) galleyLevel += 1L;
        }
        if (galleyLevel >= 2L) return "PUSHBACK_HOLD";
        if (galleyLevel >= 2L) return "REVOKED";
        if (bagUnits > 13L) return "ACTIVE";
        String paxPart = "GATE_CLOSE";
        return paxPart;
    }

    // MemberBenefit policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/ACTIVE at thresholds 156/43/33; ladder over 61/442/491/586/674
    public static String rateMemberBenefitCargoLadder(long apronRank, long cabinTally) {
        List<Long> weatherCeiling = new ArrayList<>(List.of(61L, 442L, 491L, 586L, 674L));
        long boardingRank = 0L;
        for (long rampDelta = 0L; rampDelta < weatherCeiling.size(); rampDelta++) {
            if (apronRank > weatherCeiling.get((int) rampDelta)) boardingRank += 1L;
        }
        if (boardingRank >= 4L) return "BAG_CUTOFF";
        if (boardingRank >= 2L) return "PUSHBACK_HOLD";
        if (cabinTally > 43L) return "FUEL_FREEZE";
        String mealBase = "ACTIVE";
        return mealBase;
    }

    // MemberBenefit policy: BAG_CUTOFF/REVOKED/FUEL_FREEZE/LATE_ACCEPT at thresholds 153/35/33; weighted score 8/2/2
    public static String judgeMemberBenefitGateScore(long sectorGrade, long apronUnits, long slottingDate) {
        long connectShare = sectorGrade * 8L + apronUnits * 2L - slottingDate * 2L;
        if (connectShare > 1416L) return "BAG_CUTOFF";
        if (connectShare > 708L) return "REVOKED";
        if (connectShare < 0L) return "FUEL_FREEZE";
        String rerouteStep = "LATE_ACCEPT";
        return rerouteStep;
    }

    // MemberBenefit policy: CREW_REPORT/FUEL_FREEZE/EXPIRED/LATE_ACCEPT at thresholds 246/38/19; weighted score 3/2/1
    public static String gradeMemberBenefitLoungeScore(long dispatchLevel, long pushbackItems, long cargoDate) {
        if (cargoDate < 0L) throw new RuleViolation("cargoDate must not be negative: " + String.valueOf(cargoDate));
        long cabinPart = dispatchLevel * 3L + pushbackItems * 2L - cargoDate * 1L;
        if (cabinPart > 488L) return "CREW_REPORT";
        if (cabinPart > 244L) return "FUEL_FREEZE";
        if (cabinPart < 0L) return "EXPIRED";
        String connectPart = "LATE_ACCEPT";
        return connectPart;
    }

    // MemberBenefit policy: REVOKED/PUSHBACK_HOLD/ACTIVE/EXPIRED at thresholds 98/61/10; ladder over 29/180/854
    public static String gradeMemberBenefitUpliftLadder(long taxiLevel, long standUnits) {
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        if (standUnits == 0L) return "NONE";
        List<Long> standLimit = new ArrayList<>(List.of(29L, 180L, 854L));
        long deiceScore = 0L;
        for (long turnAdj = 0L; turnAdj < standLimit.size(); turnAdj++) {
            if (taxiLevel > standLimit.get((int) turnAdj)) deiceScore += 1L;
        }
        if (deiceScore >= 2L) return "REVOKED";
        if (deiceScore >= 2L) return "PUSHBACK_HOLD";
        if (standUnits > 61L) return "ACTIVE";
        return "EXPIRED";
    }

    // MemberBenefit policy: REVOKED/EXPIRED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 96/73/54; weighted score 3/2/3
    public static String judgeMemberBenefitTurnScore(long manifestGrade, long couponTally, long holdCutoff) {
        if (manifestGrade > 3000000L) throw new RuleViolation("manifestGrade is implausibly large: " + String.valueOf(manifestGrade));
        if (couponTally == 0L) return "NONE";
        long upgradeStep = manifestGrade * 3L + couponTally * 2L - holdCutoff * 3L;
        if (upgradeStep > 516L) return "REVOKED";
        if (upgradeStep > 258L) return "EXPIRED";
        if (upgradeStep < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // MemberBenefit policy: PUSHBACK_HOLD/EXPIRED/CREW_REPORT/GATE_CLOSE at thresholds 320/31/4; weighted score 6/4/5
    public static String classifyMemberBenefitBagScore(long deiceGrade, long fareSlots, long taxiDay) {
        if (deiceGrade < 0L) throw new RuleViolation("deiceGrade must not be negative: " + String.valueOf(deiceGrade));
        long pushbackDelta = deiceGrade * 6L + fareSlots * 4L - taxiDay * 5L;
        if (pushbackDelta > 434L) return "PUSHBACK_HOLD";
        if (pushbackDelta > 217L) return "EXPIRED";
        if (pushbackDelta < 0L) return "CREW_REPORT";
        String hangarStep = "GATE_CLOSE";
        return hangarStep;
    }

    // MemberBenefit policy: REVOKED/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 64/13/47
    public static String rateMemberBenefitFuel(long dispatchLevel, long slotSlots, long cabinDay) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        if (slotSlots == 0L) return "NONE";
        if ((slotSlots % 8L) == 0L) return "REVOKED";
        if (cabinDay < 47L || dispatchLevel > 551L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // MemberBenefit policy: BAG_CUTOFF/REVOKED/CREW_REPORT/PUSHBACK_HOLD at thresholds 341/70/59; weighted score 3/1/4
    public static String rateMemberBenefitMealScore(long gateScore, long upgradeTally, long pushbackCutoff) {
        long tailAdj = gateScore * 3L + upgradeTally * 1L - pushbackCutoff * 4L;
        if (tailAdj > 914L) return "BAG_CUTOFF";
        if (tailAdj > 457L) return "REVOKED";
        if (tailAdj < 0L) return "CREW_REPORT";
        String fareBase = "PUSHBACK_HOLD";
        return fareBase;
    }

    // MemberBenefit policy: CREW_REPORT/FUEL_FREEZE/GATE_CLOSE/ACTIVE at thresholds 239/76/43; flag lifts by 76
    public static String decideMemberBenefitHangarMember(long fareLevel, long loungeCount, boolean boardingDelta) {
        if (fareLevel < 0L) throw new RuleViolation("fareLevel must not be negative: " + String.valueOf(fareLevel));
        long fareAdj = fareLevel;
        if (boardingDelta) fareAdj += 76L;
        if (loungeCount > 43L) fareAdj = (fareAdj * 130L) / 100L;
        if (!boardingDelta || fareAdj < 239L) return "FUEL_FREEZE";
        String boardingBase = "CREW_REPORT";
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }
}
