package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterAwardRedemption: runs every rule and layer of the entity in steps. */
public final class VTSCharterAwardRedemptionReview {
    private VTSCharterAwardRedemptionReview() {}

    // CharterAwardRedemption review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterAwardRedemptionHoldRes = VTSCharterAwardRedemptionJob.longestStreakCharterAwardRedemptionHold(new ArrayList<>(List.of(44L, 68L, 6L)), 2586L);
        score += longestStreakCharterAwardRedemptionHoldRes;
        double deiceFluidLitresCharterAwardRedemptionCouponRes = VTSCharterAwardRedemptionCalc.deiceFluidLitresCharterAwardRedemptionCoupon((double) units * 1.48 + 9.2, (double) units * 2.26 + 8.0, (double) units * 0.98 + 1.0);
        score += (long) deiceFluidLitresCharterAwardRedemptionCouponRes;
        long locateCharterAwardRedemptionTwinRes = VTSCharterAwardRedemption.locateCharterAwardRedemptionTwin(new ArrayList<>(List.of(units * 8L + 30L, units * 9L + 24L, units * 4L + 34L)), units * 3L + 13L, units * 4L + 37L);
        score += locateCharterAwardRedemptionTwinRes;
        List<Long> tallyBandsCharterAwardRedemptionUpgradeRes = VTSCharterAwardRedemptionJob.tallyBandsCharterAwardRedemptionUpgrade(new ArrayList<>(List.of(units * 1L + 13L, units * 6L + 25L, units * 9L + 28L)));
        score += tallyBandsCharterAwardRedemptionUpgradeRes.size();
        String digestCharterAwardRedemptionBeltRes = VTSCharterAwardRedemptionMapper.digestCharterAwardRedemptionBelt(units * 7L + 30L, (units % 2L) == 0L);
        notes = notes + ("," + digestCharterAwardRedemptionBeltRes);
        String gradeCharterAwardRedemptionHangarRes = VTSCharterAwardRedemptionPolicy.gradeCharterAwardRedemptionHangar(2196L, 192L, 769L);
        notes = notes + ("/" + gradeCharterAwardRedemptionHangarRes);
        String vetCharterAwardRedemptionPushbackNotesRes = VTSCharterAwardRedemptionValidator.vetCharterAwardRedemptionPushbackNotes(units * 9L + 1L, units * 2L + 12L);
        notes = notes + ("," + vetCharterAwardRedemptionPushbackNotesRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCharterAwardRedemptionRes = VTSCharterAwardRedemption.unmatchedCharterAwardRedemption(new ArrayList<>(List.of(4L, 8L, 57L)), new ArrayList<>(List.of(18L, 53L, 65L, 26L, 3L)), 1774L);
        score += unmatchedCharterAwardRedemptionRes;
        String digestCharterAwardRedemptionApronRes = VTSCharterAwardRedemptionMapper.digestCharterAwardRedemptionApron((units % 2L) == 0L, units * 1L + 2L);
        notes = notes + (";" + digestCharterAwardRedemptionApronRes);
        double yieldPerMileCharterAwardRedemptionFareRes = VTSCharterAwardRedemptionCalc.yieldPerMileCharterAwardRedemptionFare((double) units * 1.25 + 21.5, (double) units * 2.92 + 14.2);
        score += (long) yieldPerMileCharterAwardRedemptionFareRes;
        double turnBufferMinCharterAwardRedemptionTaxiRes = VTSCharterAwardRedemptionCalc.turnBufferMinCharterAwardRedemptionTaxi((double) units * 2.47 + 18.3, (double) units * 1.12 + 24.2, (double) units * 3.65 + 13.5, (double) units * 1.38 + 9.9);
        score += (long) turnBufferMinCharterAwardRedemptionTaxiRes;
        String rateCharterAwardRedemptionTowLadderRes = VTSCharterAwardRedemptionPolicy.rateCharterAwardRedemptionTowLadder(units * 1L + 29L, units * 4L + 28L);
        notes = notes + ("," + rateCharterAwardRedemptionTowLadderRes);
        String routeCharterAwardRedemptionWeatherMemberRes = VTSCharterAwardRedemptionPolicy.routeCharterAwardRedemptionWeatherMember(1254L, 1344L, true);
        notes = notes + (";" + routeCharterAwardRedemptionWeatherMemberRes);
        long absorbCharterAwardRedemptionGateWeightRes = VTSCharterAwardRedemptionHandler.absorbCharterAwardRedemptionGateWeight("unknown", 2873L, 1321L);
        score += absorbCharterAwardRedemptionGateWeightRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterAwardRedemptionFuelMaskRes = VTSCharterAwardRedemptionValidator.inspectCharterAwardRedemptionFuelMask(734L, 1117L);
        score += inspectCharterAwardRedemptionFuelMaskRes;
        String judgeCharterAwardRedemptionGalleyRes = VTSCharterAwardRedemptionPolicy.judgeCharterAwardRedemptionGalley(839L, 2983L, 2030L);
        notes = notes + ("/" + judgeCharterAwardRedemptionGalleyRes);
        long runningBalanceCharterAwardRedemptionConnectRes = VTSCharterAwardRedemptionJob.runningBalanceCharterAwardRedemptionConnect(new ArrayList<>(List.of(units * 4L + 31L, units * 4L + 36L, units * 3L + 35L, units * 6L + 14L, units * 7L + 39L)), units * 5L + 26L);
        score += runningBalanceCharterAwardRedemptionConnectRes;
        List<Long> tallyBandsCharterAwardRedemptionApronRes = VTSCharterAwardRedemptionJob.tallyBandsCharterAwardRedemptionApron(new ArrayList<>(List.of(units * 2L + 37L, units * 7L + 11L, units * 9L + 19L, units * 1L + 30L, units * 7L + 9L)));
        score += tallyBandsCharterAwardRedemptionApronRes.size();
        long checkCharterAwardRedemptionLoungeMaskRes = VTSCharterAwardRedemptionValidator.checkCharterAwardRedemptionLoungeMask(units * 1L + 10L, units * 9L + 34L);
        score += checkCharterAwardRedemptionLoungeMaskRes;
        List<Long> chunkByLoadCharterAwardRedemptionSectorRes = VTSCharterAwardRedemptionJob.chunkByLoadCharterAwardRedemptionSector(new ArrayList<>(List.of(72L, 35L, 15L)), 2983L);
        score += chunkByLoadCharterAwardRedemptionSectorRes.size();
        boolean isDuplicateCharterAwardRedemptionRes = VTSCharterAwardRedemption.isDuplicateCharterAwardRedemption(new ArrayList<>(List.of(units * 3L + 17L, units * 9L + 21L, units * 6L + 6L)), units * 7L + 25L, units * 8L + 32L);
        if (isDuplicateCharterAwardRedemptionRes) score += 7L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterAwardRedemptionHangarVerdictRes = VTSCharterAwardRedemptionValidator.vetCharterAwardRedemptionHangarVerdict(991L, 643L);
        notes = notes + ("|" + vetCharterAwardRedemptionHangarVerdictRes);
        double yieldPerMileCharterAwardRedemptionGalleyRes = VTSCharterAwardRedemptionCalc.yieldPerMileCharterAwardRedemptionGalley((double) units * 2.47 + 9.0, (double) units * 1.44 + 25.5);
        score += (long) yieldPerMileCharterAwardRedemptionGalleyRes;
        String reactCharterAwardRedemptionSectorBeltRes = VTSCharterAwardRedemptionHandler.reactCharterAwardRedemptionSectorBelt("crew", units * 7L + 34L);
        notes = notes + ("," + reactCharterAwardRedemptionSectorBeltRes);
        long scoreCharterAwardRedemptionRes = VTSCharterAwardRedemption.scoreCharterAwardRedemption(1300L, 550L, 714L, true);
        score += scoreCharterAwardRedemptionRes;
        List<Long> tallyBandsCharterAwardRedemptionRampRes = VTSCharterAwardRedemptionJob.tallyBandsCharterAwardRedemptionRamp(new ArrayList<>(List.of(units * 1L + 12L, units * 1L + 28L, units * 9L + 18L, units * 1L + 24L, units * 8L + 31L)));
        score += tallyBandsCharterAwardRedemptionRampRes.size();
        String stampCharterAwardRedemptionRes = VTSCharterAwardRedemption.stampCharterAwardRedemption("batch", "agent", 2152L, 254L);
        notes = notes + ("/" + stampCharterAwardRedemptionRes);
        String windowNowCharterAwardRedemptionCabinRes = VTSCharterAwardRedemptionSchedule.windowNowCharterAwardRedemptionCabin(825L, 2834L);
        notes = notes + ("/" + windowNowCharterAwardRedemptionCabinRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterAwardRedemptionTowRes = VTSCharterAwardRedemptionJob.chunkByLoadCharterAwardRedemptionTow(new ArrayList<>(List.of(units * 1L + 36L, units * 1L + 28L, units * 9L + 13L, units * 3L + 19L, units * 8L + 11L)), units * 8L + 9L);
        score += chunkByLoadCharterAwardRedemptionTowRes.size();
        String classifyCharterAwardRedemptionManifestRes = VTSCharterAwardRedemptionPolicy.classifyCharterAwardRedemptionManifest(2624L, 2861L, 2593L);
        notes = notes + ("," + classifyCharterAwardRedemptionManifestRes);
        long receiveCharterAwardRedemptionTurnAmountRes = VTSCharterAwardRedemptionHandler.receiveCharterAwardRedemptionTurnAmount("fly", units * 7L + 31L, units * 5L + 18L);
        score += receiveCharterAwardRedemptionTurnAmountRes;
        List<Long> chunkByLoadCharterAwardRedemptionBeltRes = VTSCharterAwardRedemptionJob.chunkByLoadCharterAwardRedemptionBelt(new ArrayList<>(List.of(62L, 50L, 23L, 72L)), 2670L);
        score += chunkByLoadCharterAwardRedemptionBeltRes.size();
        String windowForCharterAwardRedemptionRes = VTSCharterAwardRedemption.windowForCharterAwardRedemption(1117L, 0L);
        notes = notes + (";" + windowForCharterAwardRedemptionRes);
        String receiveCharterAwardRedemptionFareStrictRes = VTSCharterAwardRedemptionHandler.receiveCharterAwardRedemptionFareStrict("slot", 2907L, 20L);
        notes = notes + ("|" + receiveCharterAwardRedemptionFareStrictRes);
        boolean screenCharterAwardRedemptionDispatchOkRes = VTSCharterAwardRedemptionValidator.screenCharterAwardRedemptionDispatchOk(1014L, 933L);
        if (screenCharterAwardRedemptionDispatchOkRes) score += 3L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterAwardRedemptionRes = VTSCharterAwardRedemption.parityCharterAwardRedemption(341L);
        score += parityCharterAwardRedemptionRes;
        long averageCharterAwardRedemptionWeightedRes = VTSCharterAwardRedemption.averageCharterAwardRedemptionWeighted(new ArrayList<>(List.of(11L, 65L, 33L, 19L, 54L)), new ArrayList<>(List.of(43L, 39L, 39L)));
        score += averageCharterAwardRedemptionWeightedRes;
        String digestCharterAwardRedemptionTowRes = VTSCharterAwardRedemptionMapper.digestCharterAwardRedemptionTow((units % 2L) == 0L, units * 4L + 28L);
        notes = notes + ("," + digestCharterAwardRedemptionTowRes);
        long nextOpenDayCharterAwardRedemptionHoldRes = VTSCharterAwardRedemptionSchedule.nextOpenDayCharterAwardRedemptionHold(1041L, new ArrayList<>(List.of(74L, 34L, 35L)));
        score += nextOpenDayCharterAwardRedemptionHoldRes;
        double yieldPerMileCharterAwardRedemptionWeatherRes = VTSCharterAwardRedemptionCalc.yieldPerMileCharterAwardRedemptionWeather((double) units * 1.97 + 20.9, (double) units * 3.18 + 28.1);
        score += (long) yieldPerMileCharterAwardRedemptionWeatherRes;
        List<Long> tallyBandsCharterAwardRedemptionManifestRes = VTSCharterAwardRedemptionJob.tallyBandsCharterAwardRedemptionManifest(new ArrayList<>(List.of(units * 5L + 5L, units * 8L + 37L, units * 2L + 17L, units * 5L + 13L)));
        score += tallyBandsCharterAwardRedemptionManifestRes.size();
        String wrapCharterAwardRedemptionConnectRes = VTSCharterAwardRedemptionAdapter.wrapCharterAwardRedemptionConnect("SECTOR", units * 6L + 14L);
        notes = notes + ("/" + wrapCharterAwardRedemptionConnectRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterAwardRedemptionBoardingRes = VTSCharterAwardRedemptionCalc.turnBufferMinCharterAwardRedemptionBoarding((double) units * 2.34 + 10.4, (double) units * 1.35 + 4.1, (double) units * 3.71 + 4.5, (double) units * 1.11 + 23.0);
        score += (long) turnBufferMinCharterAwardRedemptionBoardingRes;
        List<Long> tallyBandsCharterAwardRedemptionDeiceRes = VTSCharterAwardRedemptionJob.tallyBandsCharterAwardRedemptionDeice(new ArrayList<>(List.of(units * 8L + 34L, units * 2L + 35L, units * 4L + 29L, units * 1L + 40L, units * 7L + 25L)));
        score += tallyBandsCharterAwardRedemptionDeiceRes.size();
        String screenCharterAwardRedemptionHoldVerdictRes = VTSCharterAwardRedemptionValidator.screenCharterAwardRedemptionHoldVerdict(2792L, 214L);
        notes = notes + ("|" + screenCharterAwardRedemptionHoldVerdictRes);
        long weighCharterAwardRedemptionPriorityRes = VTSCharterAwardRedemption.weighCharterAwardRedemptionPriority(61L, 2176L, 540L, true);
        score += weighCharterAwardRedemptionPriorityRes;
        String rateCharterAwardRedemptionPalletMemberRes = VTSCharterAwardRedemptionPolicy.rateCharterAwardRedemptionPalletMember(2115L, 2947L, false);
        notes = notes + ("|" + rateCharterAwardRedemptionPalletMemberRes);
        long bucketCharterAwardRedemptionRes = VTSCharterAwardRedemption.bucketCharterAwardRedemption(1639L, 406L);
        score += bucketCharterAwardRedemptionRes;
        String labelCharterAwardRedemptionCrewRes = VTSCharterAwardRedemptionMapper.labelCharterAwardRedemptionCrew(units * 1L + 19L, (units % 2L) == 0L);
        notes = notes + ("," + labelCharterAwardRedemptionCrewRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterAwardRedemptionBeltRes = VTSCharterAwardRedemptionCalc.delayCompensationCharterAwardRedemptionBelt((double) units * 3.06 + 27.6, (double) units * 1.19 + 19.9, (double) units * 3.99 + 8.8, (double) units * 3.64 + 3.7, (double) units * 2.27 + 28.5);
        score += (long) delayCompensationCharterAwardRedemptionBeltRes;
        boolean screenCharterAwardRedemptionHoldOkRes = VTSCharterAwardRedemptionValidator.screenCharterAwardRedemptionHoldOk(566L, 310L);
        if (screenCharterAwardRedemptionHoldOkRes) score += 3L;
        String handleCharterAwardRedemptionGateRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionGate("unknown", 1189L);
        notes = notes + ("|" + handleCharterAwardRedemptionGateRes);
        long sampledSumCharterAwardRedemptionRadarRes = VTSCharterAwardRedemptionJob.sampledSumCharterAwardRedemptionRadar(new ArrayList<>(List.of(units * 6L + 37L, units * 2L + 25L, units * 5L + 20L, units * 8L + 35L)));
        score += sampledSumCharterAwardRedemptionRadarRes;
        long roundedPriceCharterAwardRedemptionRes = VTSCharterAwardRedemption.roundedPriceCharterAwardRedemption(units * 9L + 20L, units * 9L + 26L, (units % 2L) == 0L);
        score += roundedPriceCharterAwardRedemptionRes;
        String auditCharterAwardRedemptionManifestRes = VTSCharterAwardRedemptionAuditHook.auditCharterAwardRedemptionManifest("agent", "agent", 370L, 820L);
        notes = notes + ("/" + auditCharterAwardRedemptionManifestRes);
        long handleCharterAwardRedemptionConnectWeightRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionConnectWeight("unknown", units * 9L + 40L, units * 8L + 13L);
        score += handleCharterAwardRedemptionConnectWeightRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterAwardRedemptionBagRes = VTSCharterAwardRedemptionCalc.loadFactorPctCharterAwardRedemptionBag((double) units * 3.72 + 23.5, (double) units * 3.69 + 26.5);
        score += (long) loadFactorPctCharterAwardRedemptionBagRes;
        String judgeCharterAwardRedemptionSlotLadderRes = VTSCharterAwardRedemptionPolicy.judgeCharterAwardRedemptionSlotLadder(927L, 1832L);
        notes = notes + ("," + judgeCharterAwardRedemptionSlotLadderRes);
        long checkCharterAwardRedemptionCargoMaskRes = VTSCharterAwardRedemptionValidator.checkCharterAwardRedemptionCargoMask(1021L, 1584L);
        score += checkCharterAwardRedemptionCargoMaskRes;
        String labelCharterAwardRedemptionPalletRes = VTSCharterAwardRedemptionMapper.labelCharterAwardRedemptionPallet((units % 2L) == 0L, units * 3L + 37L);
        notes = notes + (";" + labelCharterAwardRedemptionPalletRes);
        String summaryCharterAwardRedemptionDispatchRes = VTSCharterAwardRedemptionMapper.summaryCharterAwardRedemptionDispatch((units % 2L) == 1L, units * 6L + 39L);
        notes = notes + ("/" + summaryCharterAwardRedemptionDispatchRes);
        long steadyBandCharterAwardRedemptionRes = VTSCharterAwardRedemption.steadyBandCharterAwardRedemption(units * 8L + 9L, units * 9L + 36L);
        score += steadyBandCharterAwardRedemptionRes;
        long batchCountCharterAwardRedemptionUpliftRes = VTSCharterAwardRedemptionJob.batchCountCharterAwardRedemptionUplift(new ArrayList<>(List.of(46L, 54L, 19L)), 1618L);
        score += batchCountCharterAwardRedemptionUpliftRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterAwardRedemptionStandRes = VTSCharterAwardRedemptionSchedule.isDueCharterAwardRedemptionStand(1524L, 405L, 545L);
        if (isDueCharterAwardRedemptionStandRes) score += 3L;
        String auditCharterAwardRedemptionRes = VTSCharterAwardRedemption.auditCharterAwardRedemption("desk", "desk", 451L, 2384L);
        notes = notes + ("," + auditCharterAwardRedemptionRes);
        String negotiateCharterAwardRedemptionBeltRes = VTSCharterAwardRedemptionAdapter.negotiateCharterAwardRedemptionBelt(561L, "RADAR");
        notes = notes + ("|" + negotiateCharterAwardRedemptionBeltRes);
        long spreadOfCharterAwardRedemptionGateRes = VTSCharterAwardRedemptionJob.spreadOfCharterAwardRedemptionGate(new ArrayList<>(List.of(units * 5L + 23L, units * 8L + 11L, units * 3L + 39L, units * 8L + 5L, units * 2L + 40L)));
        score += spreadOfCharterAwardRedemptionGateRes;
        boolean flagRepeatCharterAwardRedemptionRes = VTSCharterAwardRedemption.flagRepeatCharterAwardRedemption(new ArrayList<>(List.of(units * 2L + 28L, units * 4L + 14L, units * 3L + 17L)), units * 1L + 3L, units * 5L + 28L);
        if (flagRepeatCharterAwardRedemptionRes) score += 2L;
        long accrueLateCharterAwardRedemptionRes = VTSCharterAwardRedemption.accrueLateCharterAwardRedemption(2739L, 2654L);
        score += accrueLateCharterAwardRedemptionRes;
        double loadFactorPctCharterAwardRedemptionWeatherRes = VTSCharterAwardRedemptionCalc.loadFactorPctCharterAwardRedemptionWeather((double) units * 3.07 + 2.4, (double) units * 2.9 + 14.2);
        score += (long) loadFactorPctCharterAwardRedemptionWeatherRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCharterAwardRedemptionRes = VTSCharterAwardRedemption.withinLimitCharterAwardRedemption((double) units * 1.05 + 28.3, (double) units * 1.14 + 12.9, (double) units * 0.71 + 14.7);
        if (withinLimitCharterAwardRedemptionRes) score += 3L;
        double takeoffMassKgCharterAwardRedemptionTurnRes = VTSCharterAwardRedemptionCalc.takeoffMassKgCharterAwardRedemptionTurn((double) units * 1.56 + 3.3, (double) units * 2.33 + 6.7, (double) units * 3.14 + 5.0, (double) units * 3.27 + 25.3);
        score += (long) takeoffMassKgCharterAwardRedemptionTurnRes;
        String settledStateCharterAwardRedemptionRes = VTSCharterAwardRedemption.settledStateCharterAwardRedemption(new ArrayList<>(List.of(units * 1L + 34L, units * 9L + 4L, units * 4L + 5L, units * 5L + 16L, units * 6L + 10L)));
        notes = notes + ("|" + settledStateCharterAwardRedemptionRes);
        String checkpointCharterAwardRedemptionFuelRes = VTSCharterAwardRedemptionAuditHook.checkpointCharterAwardRedemptionFuel("ops", 2468L);
        notes = notes + ("|" + checkpointCharterAwardRedemptionFuelRes);
        boolean inspectCharterAwardRedemptionManifestOkRes = VTSCharterAwardRedemptionValidator.inspectCharterAwardRedemptionManifestOk(units * 2L + 18L, units * 1L + 30L);
        if (inspectCharterAwardRedemptionManifestOkRes) score += 5L;
        List<Long> spreadCharterAwardRedemptionRes = VTSCharterAwardRedemption.spreadCharterAwardRedemption(876L, new ArrayList<>(List.of(14L, 22L, 4L, 42L, 41L)));
        score += spreadCharterAwardRedemptionRes.size();
        long sampledSumCharterAwardRedemptionBoardingRes = VTSCharterAwardRedemptionJob.sampledSumCharterAwardRedemptionBoarding(new ArrayList<>(List.of(67L, 74L, 32L, 60L)));
        score += sampledSumCharterAwardRedemptionBoardingRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterAwardRedemptionPaxRes = VTSCharterAwardRedemptionSchedule.nextOpenDayCharterAwardRedemptionPax(units * 7L + 15L, new ArrayList<>(List.of(units * 3L + 32L, units * 1L + 39L, units * 4L + 32L, units * 4L + 1L, units * 7L + 8L)));
        score += nextOpenDayCharterAwardRedemptionPaxRes;
        long prorateCharterAwardRedemptionDaysRes = VTSCharterAwardRedemption.prorateCharterAwardRedemptionDays(258L, 2717L, 2600L);
        score += prorateCharterAwardRedemptionDaysRes;
        boolean isDueCharterAwardRedemptionBagRes = VTSCharterAwardRedemptionSchedule.isDueCharterAwardRedemptionBag(units * 1L + 23L, units * 4L + 17L, units * 9L + 9L);
        if (isDueCharterAwardRedemptionBagRes) score += 3L;
        String wrapCharterAwardRedemptionHangarRes = VTSCharterAwardRedemptionAdapter.wrapCharterAwardRedemptionHangar("PAX", 700L);
        notes = notes + ("," + wrapCharterAwardRedemptionHangarRes);
        String decideCharterAwardRedemptionWeatherTreeRes = VTSCharterAwardRedemptionPolicy.decideCharterAwardRedemptionWeatherTree(units * 3L + 39L, units * 2L + 25L, units * 5L + 1L);
        notes = notes + ("/" + decideCharterAwardRedemptionWeatherTreeRes);
        double yieldPerMileCharterAwardRedemptionDispatchRes = VTSCharterAwardRedemptionCalc.yieldPerMileCharterAwardRedemptionDispatch((double) units * 0.93 + 16.4, (double) units * 1.17 + 27.2);
        score += (long) yieldPerMileCharterAwardRedemptionDispatchRes;
        long escalateCharterAwardRedemptionRes = VTSCharterAwardRedemption.escalateCharterAwardRedemption(2597L, 1252L);
        score += escalateCharterAwardRedemptionRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterAwardRedemptionLoadRes = VTSCharterAwardRedemption.classifyCharterAwardRedemptionLoad((double) units * 2.09 + 25.7, (double) units * 2.39 + 23.8, (double) units * 0.69 + 2.4);
        notes = notes + ("/" + classifyCharterAwardRedemptionLoadRes);
        String reactCharterAwardRedemptionCouponRes = VTSCharterAwardRedemptionHandler.reactCharterAwardRedemptionCoupon("lounge", 1752L);
        notes = notes + ("," + reactCharterAwardRedemptionCouponRes);
        long inspectCharterAwardRedemptionTaxiMaskRes = VTSCharterAwardRedemptionValidator.inspectCharterAwardRedemptionTaxiMask(392L, 2527L);
        score += inspectCharterAwardRedemptionTaxiMaskRes;
        String viewCharterAwardRedemptionKioskRes = VTSCharterAwardRedemptionMapper.viewCharterAwardRedemptionKiosk((units % 2L) == 0L, units * 3L + 16L);
        notes = notes + ("|" + viewCharterAwardRedemptionKioskRes);
        String negotiateCharterAwardRedemptionBeltLoadRes = VTSCharterAwardRedemptionAdapter.negotiateCharterAwardRedemptionBeltLoad(2510L, "APRON");
        notes = notes + (";" + negotiateCharterAwardRedemptionBeltLoadRes);
        String checkpointCharterAwardRedemptionSectorRes = VTSCharterAwardRedemptionAuditHook.checkpointCharterAwardRedemptionSector("batch", 1544L);
        notes = notes + ("/" + checkpointCharterAwardRedemptionSectorRes);
        long handleCharterAwardRedemptionConnectAmountRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionConnectAmount("fly", units * 1L + 13L, units * 6L + 19L);
        score += handleCharterAwardRedemptionConnectAmountRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterAwardRedemptionTurnRes = VTSCharterAwardRedemptionAdapter.encodeCharterAwardRedemptionTurn(1591L);
        notes = notes + ("|" + encodeCharterAwardRedemptionTurnRes);
        String summaryCharterAwardRedemptionRerouteRes = VTSCharterAwardRedemptionMapper.summaryCharterAwardRedemptionReroute(units * 4L + 4L, (units % 2L) == 1L);
        notes = notes + (";" + summaryCharterAwardRedemptionRerouteRes);
        long splitCharterAwardRedemptionLevyRes = VTSCharterAwardRedemption.splitCharterAwardRedemptionLevy(units * 8L + 14L, units * 4L + 39L, units * 6L + 30L);
        score += splitCharterAwardRedemptionLevyRes;
        String judgeCharterAwardRedemptionPalletScoreRes = VTSCharterAwardRedemptionPolicy.judgeCharterAwardRedemptionPalletScore(units * 5L + 16L, units * 2L + 20L, units * 7L + 30L);
        notes = notes + ("," + judgeCharterAwardRedemptionPalletScoreRes);
        String trailCharterAwardRedemptionLoungeRes = VTSCharterAwardRedemptionAuditHook.trailCharterAwardRedemptionLounge(caseId + "-a", caseId + "-d", units * 7L + 14L, units * 2L + 1L);
        notes = notes + (";" + trailCharterAwardRedemptionLoungeRes);
        long ladderCharterAwardRedemptionChargeRes = VTSCharterAwardRedemption.ladderCharterAwardRedemptionCharge(units * 8L + 20L, units * 6L + 7L);
        score += ladderCharterAwardRedemptionChargeRes;
        boolean isEligibleCharterAwardRedemptionRes = VTSCharterAwardRedemption.isEligibleCharterAwardRedemption(units * 6L + 36L, units * 3L + 8L, units * 4L + 10L);
        if (isEligibleCharterAwardRedemptionRes) score += 7L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterAwardRedemptionSectorRes = VTSCharterAwardRedemptionSchedule.nextOpenDayCharterAwardRedemptionSector(units * 1L + 12L, new ArrayList<>(List.of(units * 1L + 8L, units * 1L + 23L, units * 6L + 39L)));
        score += nextOpenDayCharterAwardRedemptionSectorRes;
        boolean validateCharterAwardRedemptionPaxOkRes = VTSCharterAwardRedemptionValidator.validateCharterAwardRedemptionPaxOk(units * 2L + 13L, units * 1L + 36L);
        if (validateCharterAwardRedemptionPaxOkRes) score += 6L;
        String rateCharterAwardRedemptionHangarLadderRes = VTSCharterAwardRedemptionPolicy.rateCharterAwardRedemptionHangarLadder(units * 5L + 4L, units * 2L + 39L);
        notes = notes + ("," + rateCharterAwardRedemptionHangarLadderRes);
        long countOverCharterAwardRedemptionRes = VTSCharterAwardRedemption.countOverCharterAwardRedemption(new ArrayList<>(List.of(units * 6L + 40L, units * 2L + 16L, units * 3L + 15L)), units * 7L + 29L);
        score += countOverCharterAwardRedemptionRes;
        boolean checkCharterAwardRedemptionLoadOkRes = VTSCharterAwardRedemptionValidator.checkCharterAwardRedemptionLoadOk(1997L, 113L);
        if (checkCharterAwardRedemptionLoadOkRes) score += 3L;
        String routeCharterAwardRedemptionGalleyRes = VTSCharterAwardRedemptionPolicy.routeCharterAwardRedemptionGalley(units * 4L + 29L, units * 8L + 21L, units * 9L + 37L);
        notes = notes + ("/" + routeCharterAwardRedemptionGalleyRes);
        String classifyCharterAwardRedemptionFareTreeRes = VTSCharterAwardRedemptionPolicy.classifyCharterAwardRedemptionFareTree(2984L, 844L, 2096L);
        notes = notes + ("," + classifyCharterAwardRedemptionFareTreeRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterAwardRedemptionUpliftRes = VTSCharterAwardRedemptionAdapter.wrapCharterAwardRedemptionUplift("??", units * 4L + 32L);
        notes = notes + ("|" + wrapCharterAwardRedemptionUpliftRes);
        String wrapCharterAwardRedemptionCabinRes = VTSCharterAwardRedemptionAdapter.wrapCharterAwardRedemptionCabin("TOW", 1351L);
        notes = notes + ("|" + wrapCharterAwardRedemptionCabinRes);
        long runningBalanceCharterAwardRedemptionHoldRes = VTSCharterAwardRedemptionJob.runningBalanceCharterAwardRedemptionHold(new ArrayList<>(List.of(units * 1L + 16L, units * 4L + 29L, units * 4L + 23L)), units * 2L + 28L);
        score += runningBalanceCharterAwardRedemptionHoldRes;
        String handleCharterAwardRedemptionTaxiRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionTaxi("fly", 2325L);
        notes = notes + ("," + handleCharterAwardRedemptionTaxiRes);
        long countSwitchesCharterAwardRedemptionRes = VTSCharterAwardRedemption.countSwitchesCharterAwardRedemption(new ArrayList<>(List.of(units * 9L + 2L, units * 3L + 26L, units * 3L + 33L, units * 9L + 40L, units * 6L + 22L)));
        score += countSwitchesCharterAwardRedemptionRes;
        String encodeCharterAwardRedemptionPalletRes = VTSCharterAwardRedemptionAdapter.encodeCharterAwardRedemptionPallet(1491L);
        notes = notes + (";" + encodeCharterAwardRedemptionPalletRes);
        List<Long> apportionCharterAwardRedemptionLinesRes = VTSCharterAwardRedemption.apportionCharterAwardRedemptionLines(797L, new ArrayList<>(List.of(46L, 87L, 17L)));
        score += apportionCharterAwardRedemptionLinesRes.size();
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCharterAwardRedemptionMeanRes = VTSCharterAwardRedemption.windowCharterAwardRedemptionMean(new ArrayList<>(List.of(units * 8L + 9L, units * 2L + 39L, units * 9L + 17L, units * 9L + 15L, units * 1L + 38L)), units * 9L + 37L);
        score += windowCharterAwardRedemptionMeanRes;
        String gradeCharterAwardRedemptionRadarTreeRes = VTSCharterAwardRedemptionPolicy.gradeCharterAwardRedemptionRadarTree(2873L, 1995L, 213L);
        notes = notes + ("/" + gradeCharterAwardRedemptionRadarTreeRes);
        long reconcileCharterAwardRedemptionRes = VTSCharterAwardRedemption.reconcileCharterAwardRedemption(new ArrayList<>(List.of(69L, 46L, 23L)), new ArrayList<>(List.of(67L, 11L, 89L, 7L)), 1237L);
        score += reconcileCharterAwardRedemptionRes;
        String handleCharterAwardRedemptionCabinStrictRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionCabinStrict("tow", 114L, 21L);
        notes = notes + ("/" + handleCharterAwardRedemptionCabinStrictRes);
        double tripFuelKgCharterAwardRedemptionSlotRes = VTSCharterAwardRedemptionCalc.tripFuelKgCharterAwardRedemptionSlot((double) units * 2.17 + 11.1, (double) units * 0.55 + 3.0, (double) units * 2.19 + 26.0, (double) units * 3.38 + 25.2);
        score += (long) tripFuelKgCharterAwardRedemptionSlotRes;
        long sampledSumCharterAwardRedemptionBoardingTailRes = VTSCharterAwardRedemptionJob.sampledSumCharterAwardRedemptionBoardingTail(new ArrayList<>(List.of(units * 7L + 23L, units * 6L + 28L, units * 7L + 36L, units * 4L + 9L)));
        score += sampledSumCharterAwardRedemptionBoardingTailRes;
        long missedRunsCharterAwardRedemptionMileageRes = VTSCharterAwardRedemptionSchedule.missedRunsCharterAwardRedemptionMileage(units * 7L + 31L, units * 9L + 26L);
        score += missedRunsCharterAwardRedemptionMileageRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterAwardRedemptionUpgradeRes = VTSCharterAwardRedemptionAdapter.decodeCharterAwardRedemptionUpgrade("USED");
        score += decodeCharterAwardRedemptionUpgradeRes;
        long fairShareCharterAwardRedemptionRes = VTSCharterAwardRedemption.fairShareCharterAwardRedemption(2765L, 1679L);
        score += fairShareCharterAwardRedemptionRes;
        String inspectCharterAwardRedemptionCouponNotesRes = VTSCharterAwardRedemptionValidator.inspectCharterAwardRedemptionCouponNotes(2950L, 2746L);
        notes = notes + (";" + inspectCharterAwardRedemptionCouponNotesRes);
        double yieldPerMileCharterAwardRedemptionHangarRes = VTSCharterAwardRedemptionCalc.yieldPerMileCharterAwardRedemptionHangar((double) units * 2.88 + 14.9, (double) units * 2.61 + 27.8);
        score += (long) yieldPerMileCharterAwardRedemptionHangarRes;
        String digestCharterAwardRedemptionUpliftRes = VTSCharterAwardRedemptionMapper.digestCharterAwardRedemptionUplift(units * 2L + 24L, (units % 2L) == 0L);
        notes = notes + (";" + digestCharterAwardRedemptionUpliftRes);
        String validateCharterAwardRedemptionLoadNotesRes = VTSCharterAwardRedemptionValidator.validateCharterAwardRedemptionLoadNotes(1650L, 1639L);
        notes = notes + (";" + validateCharterAwardRedemptionLoadNotesRes);
        String checkpointCharterAwardRedemptionCargoRes = VTSCharterAwardRedemptionAuditHook.checkpointCharterAwardRedemptionCargo("agent", 894L);
        notes = notes + ("/" + checkpointCharterAwardRedemptionCargoRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterAwardRedemptionManifestMemberRes = VTSCharterAwardRedemptionPolicy.judgeCharterAwardRedemptionManifestMember(494L, 2348L, true);
        notes = notes + ("|" + judgeCharterAwardRedemptionManifestMemberRes);
        String vetCharterAwardRedemptionBlockVerdictRes = VTSCharterAwardRedemptionValidator.vetCharterAwardRedemptionBlockVerdict(units * 8L + 3L, units * 3L + 19L);
        notes = notes + ("|" + vetCharterAwardRedemptionBlockVerdictRes);
        String labelCharterAwardRedemptionRerouteRes = VTSCharterAwardRedemptionMapper.labelCharterAwardRedemptionReroute(units * 6L + 30L, (units % 2L) == 0L);
        notes = notes + (";" + labelCharterAwardRedemptionRerouteRes);
        String negotiateCharterAwardRedemptionBlockRes = VTSCharterAwardRedemptionAdapter.negotiateCharterAwardRedemptionBlock(1666L, "RAMP");
        notes = notes + ("|" + negotiateCharterAwardRedemptionBlockRes);
        String exportCharterAwardRedemptionSlottingRes = VTSCharterAwardRedemptionMapper.exportCharterAwardRedemptionSlotting(units * 9L + 16L, (units % 2L) == 1L);
        notes = notes + (";" + exportCharterAwardRedemptionSlottingRes);
        double turnBufferMinCharterAwardRedemptionSectorRes = VTSCharterAwardRedemptionCalc.turnBufferMinCharterAwardRedemptionSector((double) units * 1.36 + 12.1, (double) units * 3.5 + 8.3, (double) units * 2.16 + 6.6, (double) units * 3.39 + 2.0);
        score += (long) turnBufferMinCharterAwardRedemptionSectorRes;
        long dominantCharterAwardRedemptionLineRes = VTSCharterAwardRedemption.dominantCharterAwardRedemptionLine(new ArrayList<>(List.of(units * 4L + 2L, units * 6L + 13L, units * 8L + 12L, units * 9L + 19L)), new ArrayList<>(List.of(units * 9L + 9L, units * 6L + 25L, units * 5L + 7L, units * 2L + 38L, units * 4L + 29L)));
        score += dominantCharterAwardRedemptionLineRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterAwardRedemptionPalletRes = VTSCharterAwardRedemptionJob.longestStreakCharterAwardRedemptionPallet(new ArrayList<>(List.of(87L, 39L, 78L, 84L, 68L)), 1052L);
        score += longestStreakCharterAwardRedemptionPalletRes;
        long runningBalanceCharterAwardRedemptionCrewRes = VTSCharterAwardRedemptionJob.runningBalanceCharterAwardRedemptionCrew(new ArrayList<>(List.of(units * 8L + 4L, units * 2L + 28L, units * 5L + 35L, units * 9L + 24L, units * 1L + 9L)), units * 1L + 4L);
        score += runningBalanceCharterAwardRedemptionCrewRes;
        long weighCharterAwardRedemptionAgingRes = VTSCharterAwardRedemption.weighCharterAwardRedemptionAging(849L, 1788L);
        score += weighCharterAwardRedemptionAgingRes;
        double loadFactorPctCharterAwardRedemptionPushbackRes = VTSCharterAwardRedemptionCalc.loadFactorPctCharterAwardRedemptionPushback((double) units * 0.73 + 9.0, (double) units * 1.53 + 24.1);
        score += (long) loadFactorPctCharterAwardRedemptionPushbackRes;
        List<Long> chunkByLoadCharterAwardRedemptionDeiceRes = VTSCharterAwardRedemptionJob.chunkByLoadCharterAwardRedemptionDeice(new ArrayList<>(List.of(units * 6L + 13L, units * 2L + 39L, units * 5L + 19L, units * 2L + 20L, units * 8L + 23L)), units * 9L + 25L);
        score += chunkByLoadCharterAwardRedemptionDeiceRes.size();
        String stampCharterAwardRedemptionBagRes = VTSCharterAwardRedemptionAuditHook.stampCharterAwardRedemptionBag("batch", "batch", 2706L, 1280L);
        notes = notes + ("|" + stampCharterAwardRedemptionBagRes);
        String reactCharterAwardRedemptionSectorRes = VTSCharterAwardRedemptionHandler.reactCharterAwardRedemptionSector("fare", 2491L);
        notes = notes + (";" + reactCharterAwardRedemptionSectorRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterAwardRedemptionBagScoreRes = VTSCharterAwardRedemptionPolicy.routeCharterAwardRedemptionBagScore(248L, 1838L, 1410L);
        notes = notes + (";" + routeCharterAwardRedemptionBagScoreRes);
        String negotiateCharterAwardRedemptionUpgradeRes = VTSCharterAwardRedemptionAdapter.negotiateCharterAwardRedemptionUpgrade(271L, "RAMP");
        notes = notes + (";" + negotiateCharterAwardRedemptionUpgradeRes);
        long overflowCostCharterAwardRedemptionRes = VTSCharterAwardRedemption.overflowCostCharterAwardRedemption(units * 2L + 32L, units * 7L + 23L);
        score += overflowCostCharterAwardRedemptionRes;
        long batchCountCharterAwardRedemptionTaxiRes = VTSCharterAwardRedemptionJob.batchCountCharterAwardRedemptionTaxi(new ArrayList<>(List.of(67L, 28L, 16L, 46L, 70L)), 1430L);
        score += batchCountCharterAwardRedemptionTaxiRes;
        long compoundCharterAwardRedemptionPenaltyRes = VTSCharterAwardRedemption.compoundCharterAwardRedemptionPenalty(units * 2L + 25L, units * 4L + 29L);
        score += compoundCharterAwardRedemptionPenaltyRes;
        long envelopeSumCharterAwardRedemptionRerouteRes = VTSCharterAwardRedemptionAdapter.envelopeSumCharterAwardRedemptionReroute(new ArrayList<>(List.of(units * 4L + 30L, units * 4L + 31L, units * 9L + 26L, units * 4L + 7L)));
        score += envelopeSumCharterAwardRedemptionRerouteRes;
        long smoothCharterAwardRedemptionDemandRes = VTSCharterAwardRedemption.smoothCharterAwardRedemptionDemand(new ArrayList<>(List.of(82L, 6L, 87L, 69L, 53L)));
        score += smoothCharterAwardRedemptionDemandRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterAwardRedemptionLoadLadderRes = VTSCharterAwardRedemptionPolicy.judgeCharterAwardRedemptionLoadLadder(units * 5L + 37L, units * 3L + 39L);
        notes = notes + (";" + judgeCharterAwardRedemptionLoadLadderRes);
        List<Long> chunkByLoadCharterAwardRedemptionTaxiRes = VTSCharterAwardRedemptionJob.chunkByLoadCharterAwardRedemptionTaxi(new ArrayList<>(List.of(units * 4L + 21L, units * 2L + 16L, units * 1L + 8L, units * 2L + 29L, units * 8L + 13L)), units * 3L + 8L);
        score += chunkByLoadCharterAwardRedemptionTaxiRes.size();
        boolean isDueCharterAwardRedemptionMileageRes = VTSCharterAwardRedemptionSchedule.isDueCharterAwardRedemptionMileage(units * 4L + 17L, units * 1L + 9L, units * 8L + 22L);
        if (isDueCharterAwardRedemptionMileageRes) score += 9L;
        long batchCountCharterAwardRedemptionApronRes = VTSCharterAwardRedemptionJob.batchCountCharterAwardRedemptionApron(new ArrayList<>(List.of(84L, 23L, 14L)), 1396L);
        score += batchCountCharterAwardRedemptionApronRes;
        long missedRunsCharterAwardRedemptionBagRes = VTSCharterAwardRedemptionSchedule.missedRunsCharterAwardRedemptionBag(units * 1L + 33L, units * 4L + 2L);
        score += missedRunsCharterAwardRedemptionBagRes;
        String severityCharterAwardRedemptionTowRes = VTSCharterAwardRedemptionAuditHook.severityCharterAwardRedemptionTow(caseId + "-b", units * 5L + 37L, units * 6L + 19L);
        notes = notes + ("/" + severityCharterAwardRedemptionTowRes);
        String severityCharterAwardRedemptionWeatherRes = VTSCharterAwardRedemptionAuditHook.severityCharterAwardRedemptionWeather("batch", 634L, 697L);
        notes = notes + ("," + severityCharterAwardRedemptionWeatherRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterAwardRedemptionMileageRes = VTSCharterAwardRedemptionMapper.snapshotCharterAwardRedemptionMileage((units % 2L) == 1L, units * 8L + 10L);
        notes = notes + ("," + snapshotCharterAwardRedemptionMileageRes);
        String classifyCharterAwardRedemptionBlockScoreRes = VTSCharterAwardRedemptionPolicy.classifyCharterAwardRedemptionBlockScore(1274L, 2789L, 2099L);
        notes = notes + ("/" + classifyCharterAwardRedemptionBlockScoreRes);
        long grantCharterAwardRedemptionWithinRes = VTSCharterAwardRedemption.grantCharterAwardRedemptionWithin(units * 8L + 6L, units * 1L + 40L, units * 1L + 26L);
        score += grantCharterAwardRedemptionWithinRes;
        boolean handleCharterAwardRedemptionHangarAcceptsRes = VTSCharterAwardRedemptionHandler.handleCharterAwardRedemptionHangarAccepts("release", 1416L, 533L);
        if (handleCharterAwardRedemptionHangarAcceptsRes) score += 6L;
        long delayCharterAwardRedemptionRetryRes = VTSCharterAwardRedemption.delayCharterAwardRedemptionRetry(418L, 2182L, 1500L);
        score += delayCharterAwardRedemptionRetryRes;
        long trendCharterAwardRedemptionOutlookRes = VTSCharterAwardRedemption.trendCharterAwardRedemptionOutlook(new ArrayList<>(List.of(66L, 12L, 46L, 49L)), 2467L);
        score += trendCharterAwardRedemptionOutlookRes;
        String windowNowCharterAwardRedemptionUpgradeRes = VTSCharterAwardRedemptionSchedule.windowNowCharterAwardRedemptionUpgrade(units * 9L + 28L, units * 2L + 22L);
        notes = notes + ("|" + windowNowCharterAwardRedemptionUpgradeRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterAwardRedemptionGalleyRes = VTSCharterAwardRedemptionCalc.ancillaryShareCharterAwardRedemptionGalley((double) units * 3.75 + 16.4, (double) units * 2.33 + 22.5);
        score += (long) ancillaryShareCharterAwardRedemptionGalleyRes;
        double bagExcessFeeCharterAwardRedemptionTurnRes = VTSCharterAwardRedemptionCalc.bagExcessFeeCharterAwardRedemptionTurn((double) units * 1.78 + 2.8, (double) units * 0.75 + 5.2, (double) units * 1.96 + 27.4, (double) units * 2.59 + 27.0);
        score += (long) bagExcessFeeCharterAwardRedemptionTurnRes;
        long decodeCharterAwardRedemptionRadarRes = VTSCharterAwardRedemptionAdapter.decodeCharterAwardRedemptionRadar("GATE");
        score += decodeCharterAwardRedemptionRadarRes;
        boolean screenCharterAwardRedemptionCrewOkRes = VTSCharterAwardRedemptionValidator.screenCharterAwardRedemptionCrewOk(2987L, 1099L);
        if (screenCharterAwardRedemptionCrewOkRes) score += 9L;
        long freeUnitCharterAwardRedemptionRes = VTSCharterAwardRedemption.freeUnitCharterAwardRedemption(units * 7L + 27L, units * 7L + 33L);
        score += freeUnitCharterAwardRedemptionRes;
        long envelopeSumCharterAwardRedemptionStandRes = VTSCharterAwardRedemptionAdapter.envelopeSumCharterAwardRedemptionStand(new ArrayList<>(List.of(units * 1L + 25L, units * 1L + 25L, units * 6L + 39L)));
        score += envelopeSumCharterAwardRedemptionStandRes;
        long nextOpenDayCharterAwardRedemptionMealRes = VTSCharterAwardRedemptionSchedule.nextOpenDayCharterAwardRedemptionMeal(2829L, new ArrayList<>(List.of(2L, 30L, 44L)));
        score += nextOpenDayCharterAwardRedemptionMealRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterAwardRedemption review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterAwardRedemptionRampRes = VTSCharterAwardRedemptionSchedule.nextRunCharterAwardRedemptionRamp(2793L);
        score += nextRunCharterAwardRedemptionRampRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterAwardRedemption(String caseId, long units) {
        String trail = "";
        trail = trail + stage1(caseId, units);
        trail = trail + stage2(caseId, units);
        trail = trail + stage3(caseId, units);
        trail = trail + stage4(caseId, units);
        trail = trail + stage5(caseId, units);
        trail = trail + stage6(caseId, units);
        trail = trail + stage7(caseId, units);
        trail = trail + stage8(caseId, units);
        trail = trail + stage9(caseId, units);
        trail = trail + stage10(caseId, units);
        trail = trail + stage11(caseId, units);
        trail = trail + stage12(caseId, units);
        trail = trail + stage13(caseId, units);
        trail = trail + stage14(caseId, units);
        trail = trail + stage15(caseId, units);
        trail = trail + stage16(caseId, units);
        trail = trail + stage17(caseId, units);
        trail = trail + stage18(caseId, units);
        trail = trail + stage19(caseId, units);
        trail = trail + stage20(caseId, units);
        trail = trail + stage21(caseId, units);
        trail = trail + stage22(caseId, units);
        trail = trail + stage23(caseId, units);
        trail = trail + stage24(caseId, units);
        trail = trail + stage25(caseId, units);
        return trail;
    }
}
