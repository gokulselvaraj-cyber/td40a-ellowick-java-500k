package com.vantersea.loungecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterComplaintCase: runs every rule and layer of the entity in steps. */
public final class VTSCharterComplaintCaseReview {
    private VTSCharterComplaintCaseReview() {}

    // CharterComplaintCase review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterComplaintCaseRerouteRes = VTSCharterComplaintCaseCalc.ancillaryShareCharterComplaintCaseReroute((double) units * 0.98 + 2.0, (double) units * 1.72 + 28.1);
        score += (long) ancillaryShareCharterComplaintCaseRerouteRes;
        String snapshotCharterComplaintCaseStandRes = VTSCharterComplaintCaseMapper.snapshotCharterComplaintCaseStand("WEB", units * 8L + 36L);
        notes = notes + ("/" + snapshotCharterComplaintCaseStandRes);
        List<Long> tallyBandsCharterComplaintCaseBagRes = VTSCharterComplaintCaseJob.tallyBandsCharterComplaintCaseBag(new ArrayList<>(List.of(units * 1L + 24L, units * 1L + 23L, units * 4L + 12L, units * 1L + 11L)));
        score += tallyBandsCharterComplaintCaseBagRes.size();
        String gradeCharterComplaintCaseCouponLadderRes = VTSCharterComplaintCasePolicy.gradeCharterComplaintCaseCouponLadder(2841L, 602L);
        notes = notes + (";" + gradeCharterComplaintCaseCouponLadderRes);
        String routeCharterComplaintCaseStandLadderRes = VTSCharterComplaintCasePolicy.routeCharterComplaintCaseStandLadder(units * 9L + 2L, units * 1L + 7L);
        notes = notes + ("|" + routeCharterComplaintCaseStandLadderRes);
        double tripFuelKgCharterComplaintCaseGalleyRes = VTSCharterComplaintCaseCalc.tripFuelKgCharterComplaintCaseGalley((double) units * 2.33 + 23.1, (double) units * 3.8 + 4.3, (double) units * 2.35 + 13.4, (double) units * 0.51 + 25.7);
        score += (long) tripFuelKgCharterComplaintCaseGalleyRes;
        String decideCharterComplaintCaseTurnLadderRes = VTSCharterComplaintCasePolicy.decideCharterComplaintCaseTurnLadder(1696L, 635L);
        notes = notes + ("," + decideCharterComplaintCaseTurnLadderRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterComplaintCaseCouponRes = VTSCharterComplaintCaseCalc.ancillaryShareCharterComplaintCaseCoupon((double) units * 2.21 + 16.2, (double) units * 0.75 + 10.3);
        score += (long) ancillaryShareCharterComplaintCaseCouponRes;
        long nearestCharterComplaintCasePointRes = VTSCharterComplaintCase.nearestCharterComplaintCasePoint(2687L, new ArrayList<>(List.of(46L, 34L, 69L, 55L)));
        score += nearestCharterComplaintCasePointRes;
        long averageCharterComplaintCaseWeightedRes = VTSCharterComplaintCase.averageCharterComplaintCaseWeighted(new ArrayList<>(List.of(34L, 43L, 41L)), new ArrayList<>(List.of(77L, 7L, 15L)));
        score += averageCharterComplaintCaseWeightedRes;
        long nextOpenDayCharterComplaintCaseMealRes = VTSCharterComplaintCaseSchedule.nextOpenDayCharterComplaintCaseMeal(1268L, new ArrayList<>(List.of(76L, 88L, 70L, 8L, 71L)));
        score += nextOpenDayCharterComplaintCaseMealRes;
        String severityCharterComplaintCaseApronRes = VTSCharterComplaintCaseAuditHook.severityCharterComplaintCaseApron(caseId + "-a", units * 4L + 1L, units * 7L + 36L);
        notes = notes + ("/" + severityCharterComplaintCaseApronRes);
        String checkpointCharterComplaintCaseCrewRes = VTSCharterComplaintCaseAuditHook.checkpointCharterComplaintCaseCrew("desk", 1063L);
        notes = notes + (";" + checkpointCharterComplaintCaseCrewRes);
        long runningBalanceCharterComplaintCaseBoardingBlockRes = VTSCharterComplaintCaseJob.runningBalanceCharterComplaintCaseBoardingBlock(new ArrayList<>(List.of(units * 5L + 16L, units * 2L + 32L, units * 7L + 13L, units * 8L + 12L, units * 3L + 4L)), units * 8L + 21L);
        score += runningBalanceCharterComplaintCaseBoardingBlockRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterComplaintCaseLoadRes = VTSCharterComplaintCaseCalc.loadFactorPctCharterComplaintCaseLoad((double) units * 3.2 + 18.7, (double) units * 1.26 + 18.3);
        score += (long) loadFactorPctCharterComplaintCaseLoadRes;
        String decideCharterComplaintCaseMileageScoreRes = VTSCharterComplaintCasePolicy.decideCharterComplaintCaseMileageScore(1989L, 746L, 2501L);
        notes = notes + ("," + decideCharterComplaintCaseMileageScoreRes);
        String judgeCharterComplaintCaseDeiceMemberRes = VTSCharterComplaintCasePolicy.judgeCharterComplaintCaseDeiceMember(743L, 2216L, false);
        notes = notes + (";" + judgeCharterComplaintCaseDeiceMemberRes);
        String trailCharterComplaintCaseRes = VTSCharterComplaintCase.trailCharterComplaintCase(caseId + "-a", caseId + "-d", units * 5L + 37L, units * 8L + 24L);
        notes = notes + ("|" + trailCharterComplaintCaseRes);
        String receiveCharterComplaintCaseCouponStrictRes = VTSCharterComplaintCaseHandler.receiveCharterComplaintCaseCouponStrict("review", 1540L, 18L);
        notes = notes + ("," + receiveCharterComplaintCaseCouponStrictRes);
        long longestStreakCharterComplaintCaseBagRes = VTSCharterComplaintCaseJob.longestStreakCharterComplaintCaseBag(new ArrayList<>(List.of(units * 8L + 28L, units * 4L + 31L, units * 7L + 11L)), units * 7L + 5L);
        score += longestStreakCharterComplaintCaseBagRes;
        double crewDutyHoursCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseCalc.crewDutyHoursCharterComplaintCaseSlotting((double) units * 1.29 + 28.1, (double) units * 0.6 + 9.9, (double) units * 2.24 + 7.6);
        score += (long) crewDutyHoursCharterComplaintCaseSlottingRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> spreadCharterComplaintCaseRes = VTSCharterComplaintCase.spreadCharterComplaintCase(876L, new ArrayList<>(List.of(55L, 55L, 48L, 55L, 45L)));
        score += spreadCharterComplaintCaseRes.size();
        String summaryCharterComplaintCaseCrewRes = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseCrew("DESK", units * 4L + 38L);
        notes = notes + (";" + summaryCharterComplaintCaseCrewRes);
        boolean receiveCharterComplaintCaseSectorAcceptsRes = VTSCharterComplaintCaseHandler.receiveCharterComplaintCaseSectorAccepts("pushback", 1082L, 2348L);
        if (receiveCharterComplaintCaseSectorAcceptsRes) score += 1L;
        String wrapCharterComplaintCaseCouponRes = VTSCharterComplaintCaseAdapter.wrapCharterComplaintCaseCoupon("BOARDING", units * 7L + 5L);
        notes = notes + ("," + wrapCharterComplaintCaseCouponRes);
        boolean withinLimitCharterComplaintCaseRes = VTSCharterComplaintCase.withinLimitCharterComplaintCase((double) units * 3.5 + 27.4, (double) units * 2.39 + 21.3, (double) units * 3.28 + 16.4);
        if (withinLimitCharterComplaintCaseRes) score += 8L;
        boolean isDueCharterComplaintCaseCrewRes = VTSCharterComplaintCaseSchedule.isDueCharterComplaintCaseCrew(2413L, 2673L, 2870L);
        if (isDueCharterComplaintCaseCrewRes) score += 5L;
        long priceCharterComplaintCaseBagWeightRes = VTSCharterComplaintCase.priceCharterComplaintCaseBagWeight(449L);
        score += priceCharterComplaintCaseBagWeightRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterComplaintCaseBoardingRes = VTSCharterComplaintCaseJob.runningBalanceCharterComplaintCaseBoarding(new ArrayList<>(List.of(34L, 79L, 37L, 64L, 64L)), 1590L);
        score += runningBalanceCharterComplaintCaseBoardingRes;
        long stepsPassedCharterComplaintCaseRes = VTSCharterComplaintCase.stepsPassedCharterComplaintCase(235L, new ArrayList<>(List.of(77L, 11L, 67L, 85L, 38L)));
        score += stepsPassedCharterComplaintCaseRes;
        long nextOpenDayCharterComplaintCasePaxRes = VTSCharterComplaintCaseSchedule.nextOpenDayCharterComplaintCasePax(1127L, new ArrayList<>(List.of(43L, 9L, 25L)));
        score += nextOpenDayCharterComplaintCasePaxRes;
        long overflowCostCharterComplaintCaseRes = VTSCharterComplaintCase.overflowCostCharterComplaintCase(1271L, 1410L);
        score += overflowCostCharterComplaintCaseRes;
        long bandIndexCharterComplaintCaseRes = VTSCharterComplaintCase.bandIndexCharterComplaintCase(2678L, new ArrayList<>(List.of(28L, 63L, 22L)));
        score += bandIndexCharterComplaintCaseRes;
        long collapseRepeatsCharterComplaintCaseTurnRes = VTSCharterComplaintCaseJob.collapseRepeatsCharterComplaintCaseTurn(new ArrayList<>(List.of(units * 9L + 35L, units * 1L + 6L, units * 7L + 15L, units * 5L + 6L)));
        score += collapseRepeatsCharterComplaintCaseTurnRes;
        String severityCharterComplaintCaseTowRes = VTSCharterComplaintCaseAuditHook.severityCharterComplaintCaseTow(caseId + "-a", units * 8L + 33L, units * 4L + 26L);
        notes = notes + ("|" + severityCharterComplaintCaseTowRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterComplaintCaseApronRes = VTSCharterComplaintCaseAdapter.envelopeSumCharterComplaintCaseApron(new ArrayList<>(List.of(units * 3L + 7L, units * 6L + 5L, units * 6L + 1L, units * 3L + 26L, units * 2L + 33L)));
        score += envelopeSumCharterComplaintCaseApronRes;
        long backoffCharterComplaintCaseRes = VTSCharterComplaintCase.backoffCharterComplaintCase(units * 5L + 33L, units * 4L + 4L, units * 4L + 12L);
        score += backoffCharterComplaintCaseRes;
        String labelCharterComplaintCaseBeltRes = VTSCharterComplaintCaseMapper.labelCharterComplaintCaseBelt("DESK", units * 5L + 30L);
        notes = notes + ("|" + labelCharterComplaintCaseBeltRes);
        long runningBalanceCharterComplaintCaseTaxiRes = VTSCharterComplaintCaseJob.runningBalanceCharterComplaintCaseTaxi(new ArrayList<>(List.of(8L, 32L, 15L, 75L)), 1797L);
        score += runningBalanceCharterComplaintCaseTaxiRes;
        double crewDutyHoursCharterComplaintCaseStandRes = VTSCharterComplaintCaseCalc.crewDutyHoursCharterComplaintCaseStand((double) units * 1.59 + 28.4, (double) units * 0.59 + 7.6, (double) units * 2.66 + 28.6);
        score += (long) crewDutyHoursCharterComplaintCaseStandRes;
        long longestStreakCharterComplaintCaseApronTailRes = VTSCharterComplaintCaseJob.longestStreakCharterComplaintCaseApronTail(new ArrayList<>(List.of(19L, 80L, 50L)), 940L);
        score += longestStreakCharterComplaintCaseApronTailRes;
        String exportCharterComplaintCaseCrewRes = VTSCharterComplaintCaseMapper.exportCharterComplaintCaseCrew(units * 9L + 15L, "PHONE");
        notes = notes + (";" + exportCharterComplaintCaseCrewRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterComplaintCaseGalleyStrictRes = VTSCharterComplaintCaseHandler.receiveCharterComplaintCaseGalleyStrict("review", 1374L, 14L);
        notes = notes + (";" + receiveCharterComplaintCaseGalleyStrictRes);
        boolean flagRepeatCharterComplaintCaseRes = VTSCharterComplaintCase.flagRepeatCharterComplaintCase(new ArrayList<>(List.of(units * 3L + 37L, units * 7L + 20L, units * 6L + 7L, units * 9L + 17L)), units * 9L + 19L, units * 4L + 27L);
        if (flagRepeatCharterComplaintCaseRes) score += 6L;
        long sampledSumCharterComplaintCaseRerouteRes = VTSCharterComplaintCaseJob.sampledSumCharterComplaintCaseReroute(new ArrayList<>(List.of(units * 3L + 4L, units * 6L + 18L, units * 3L + 6L)));
        score += sampledSumCharterComplaintCaseRerouteRes;
        double bagExcessFeeCharterComplaintCaseTurnRes = VTSCharterComplaintCaseCalc.bagExcessFeeCharterComplaintCaseTurn((double) units * 1.36 + 3.5, (double) units * 3.46 + 25.4, (double) units * 0.93 + 27.8, (double) units * 2.13 + 13.7);
        score += (long) bagExcessFeeCharterComplaintCaseTurnRes;
        long spreadOfCharterComplaintCaseCrewRes = VTSCharterComplaintCaseJob.spreadOfCharterComplaintCaseCrew(new ArrayList<>(List.of(units * 2L + 3L, units * 9L + 5L, units * 1L + 29L, units * 6L + 24L)));
        score += spreadOfCharterComplaintCaseCrewRes;
        long weighCharterComplaintCaseAgingRes = VTSCharterComplaintCase.weighCharterComplaintCaseAging(units * 8L + 22L, units * 7L + 29L);
        score += weighCharterComplaintCaseAgingRes;
        String encodeCharterComplaintCaseWeatherRes = VTSCharterComplaintCaseAdapter.encodeCharterComplaintCaseWeather(1041L);
        notes = notes + ("," + encodeCharterComplaintCaseWeatherRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCharterComplaintCaseDelayRes = VTSCharterComplaintCase.penaltyCharterComplaintCaseDelay(2831L, 870L);
        score += penaltyCharterComplaintCaseDelayRes;
        String vetCharterComplaintCaseBeltVerdictRes = VTSCharterComplaintCaseValidator.vetCharterComplaintCaseBeltVerdict(units * 1L + 36L, "WEB");
        notes = notes + ("," + vetCharterComplaintCaseBeltVerdictRes);
        long spreadOfCharterComplaintCaseCrewLoungeRes = VTSCharterComplaintCaseJob.spreadOfCharterComplaintCaseCrewLounge(new ArrayList<>(List.of(units * 6L + 23L, units * 5L + 26L, units * 9L + 17L, units * 1L + 8L, units * 6L + 30L)));
        score += spreadOfCharterComplaintCaseCrewLoungeRes;
        long handleCharterComplaintCaseTailAmountRes = VTSCharterComplaintCaseHandler.handleCharterComplaintCaseTailAmount("weather", units * 1L + 38L, units * 8L + 33L);
        score += handleCharterComplaintCaseTailAmountRes;
        List<Long> tallyBandsCharterComplaintCaseTowRes = VTSCharterComplaintCaseJob.tallyBandsCharterComplaintCaseTow(new ArrayList<>(List.of(units * 7L + 39L, units * 8L + 1L, units * 5L + 40L, units * 5L + 34L)));
        score += tallyBandsCharterComplaintCaseTowRes.size();
        double reserveFuelKgCharterComplaintCaseFareRes = VTSCharterComplaintCaseCalc.reserveFuelKgCharterComplaintCaseFare((double) units * 2.21 + 21.4, (double) units * 1.11 + 12.3, (double) units * 3.28 + 15.0);
        score += (long) reserveFuelKgCharterComplaintCaseFareRes;
        String rateCharterComplaintCaseConnectRes = VTSCharterComplaintCasePolicy.rateCharterComplaintCaseConnect(units * 2L + 24L, units * 6L + 33L, units * 1L + 34L);
        notes = notes + ("/" + rateCharterComplaintCaseConnectRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCharterComplaintCaseBoardingRes = VTSCharterComplaintCaseValidator.screenCharterComplaintCaseBoarding(89L, 520L);
        if (screenCharterComplaintCaseBoardingRes) score += 9L;
        String exportCharterComplaintCaseHoldRes = VTSCharterComplaintCaseMapper.exportCharterComplaintCaseHold("WEB", units * 4L + 19L);
        notes = notes + (";" + exportCharterComplaintCaseHoldRes);
        long envelopeSumCharterComplaintCaseDispatchRes = VTSCharterComplaintCaseAdapter.envelopeSumCharterComplaintCaseDispatch(new ArrayList<>(List.of(units * 6L + 34L, units * 5L + 12L, units * 4L + 23L, units * 4L + 24L, units * 2L + 18L)));
        score += envelopeSumCharterComplaintCaseDispatchRes;
        long freeUnitCharterComplaintCaseRes = VTSCharterComplaintCase.freeUnitCharterComplaintCase(506L, 1085L);
        score += freeUnitCharterComplaintCaseRes;
        String decideCharterComplaintCaseCouponRes = VTSCharterComplaintCasePolicy.decideCharterComplaintCaseCoupon(867L, 1943L, 475L);
        notes = notes + (";" + decideCharterComplaintCaseCouponRes);
        List<Long> apportionCharterComplaintCaseLinesRes = VTSCharterComplaintCase.apportionCharterComplaintCaseLines(693L, new ArrayList<>(List.of(66L, 87L, 72L, 70L, 81L)));
        score += apportionCharterComplaintCaseLinesRes.size();
        double ancillaryShareCharterComplaintCaseDispatchRes = VTSCharterComplaintCaseCalc.ancillaryShareCharterComplaintCaseDispatch((double) units * 2.86 + 14.6, (double) units * 3.63 + 8.4);
        score += (long) ancillaryShareCharterComplaintCaseDispatchRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterComplaintCaseApronRes = VTSCharterComplaintCaseJob.longestStreakCharterComplaintCaseApron(new ArrayList<>(List.of(34L, 64L, 3L, 46L, 65L)), 182L);
        score += longestStreakCharterComplaintCaseApronRes;
        long tallyCharterComplaintCasePaxRatioRes = VTSCharterComplaintCase.tallyCharterComplaintCasePaxRatio(units * 7L + 39L);
        score += tallyCharterComplaintCasePaxRatioRes;
        long validateCharterComplaintCaseUpgradeMaskRes = VTSCharterComplaintCaseValidator.validateCharterComplaintCaseUpgradeMask(units * 5L + 18L, "??");
        score += validateCharterComplaintCaseUpgradeMaskRes;
        long spreadOfCharterComplaintCaseGalleyRes = VTSCharterComplaintCaseJob.spreadOfCharterComplaintCaseGalley(new ArrayList<>(List.of(units * 3L + 30L, units * 8L + 35L, units * 1L + 18L, units * 9L + 20L, units * 6L + 26L)));
        score += spreadOfCharterComplaintCaseGalleyRes;
        boolean checkCharterComplaintCaseFuelRes = VTSCharterComplaintCaseValidator.checkCharterComplaintCaseFuel(2419L, "DESK");
        if (checkCharterComplaintCaseFuelRes) score += 2L;
        long spreadOfCharterComplaintCaseSlotRes = VTSCharterComplaintCaseJob.spreadOfCharterComplaintCaseSlot(new ArrayList<>(List.of(units * 4L + 30L, units * 8L + 37L, units * 5L + 36L)));
        score += spreadOfCharterComplaintCaseSlotRes;
        boolean checkCharterComplaintCaseLoadOkRes = VTSCharterComplaintCaseValidator.checkCharterComplaintCaseLoadOk(1617L, 1834L);
        if (checkCharterComplaintCaseLoadOkRes) score += 4L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterComplaintCaseLoadScoreRes = VTSCharterComplaintCasePolicy.classifyCharterComplaintCaseLoadScore(1426L, 1336L, 989L);
        notes = notes + (";" + classifyCharterComplaintCaseLoadScoreRes);
        long longestStreakCharterComplaintCaseWeatherRes = VTSCharterComplaintCaseJob.longestStreakCharterComplaintCaseWeather(new ArrayList<>(List.of(units * 9L + 12L, units * 5L + 20L, units * 6L + 19L, units * 5L + 21L)), units * 2L + 21L);
        score += longestStreakCharterComplaintCaseWeatherRes;
        long countOverCharterComplaintCaseRes = VTSCharterComplaintCase.countOverCharterComplaintCase(new ArrayList<>(List.of(units * 8L + 38L, units * 6L + 29L, units * 6L + 31L)), units * 1L + 37L);
        score += countOverCharterComplaintCaseRes;
        String snapshotCharterComplaintCaseRerouteRes = VTSCharterComplaintCaseMapper.snapshotCharterComplaintCaseReroute(units * 7L + 37L, "WEB");
        notes = notes + ("|" + snapshotCharterComplaintCaseRerouteRes);
        String windowNowCharterComplaintCasePushbackRes = VTSCharterComplaintCaseSchedule.windowNowCharterComplaintCasePushback(176L, 572L);
        notes = notes + ("," + windowNowCharterComplaintCasePushbackRes);
        boolean vetCharterComplaintCaseFareRes = VTSCharterComplaintCaseValidator.vetCharterComplaintCaseFare(21L, 1178L);
        if (vetCharterComplaintCaseFareRes) score += 3L;
        String windowNowCharterComplaintCaseCouponRes = VTSCharterComplaintCaseSchedule.windowNowCharterComplaintCaseCoupon(873L, 1136L);
        notes = notes + (";" + windowNowCharterComplaintCaseCouponRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterComplaintCaseRampRes = VTSCharterComplaintCaseJob.chunkByLoadCharterComplaintCaseRamp(new ArrayList<>(List.of(50L, 38L, 75L, 33L)), 2061L);
        score += chunkByLoadCharterComplaintCaseRampRes.size();
        boolean checkWindowCharterComplaintCaseRes = VTSCharterComplaintCase.checkWindowCharterComplaintCase(1829L, 595L, 2957L);
        if (checkWindowCharterComplaintCaseRes) score += 6L;
        String wrapCharterComplaintCaseConnectRes = VTSCharterComplaintCaseAdapter.wrapCharterComplaintCaseConnect("BELT", units * 6L + 10L);
        notes = notes + ("|" + wrapCharterComplaintCaseConnectRes);
        String summaryCharterComplaintCaseMileageRes = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseMileage("WEB", units * 3L + 12L);
        notes = notes + ("|" + summaryCharterComplaintCaseMileageRes);
        long respondCharterComplaintCaseHangarAmountRes = VTSCharterComplaintCaseHandler.respondCharterComplaintCaseHangarAmount("unknown", 1794L, 1461L);
        score += respondCharterComplaintCaseHangarAmountRes;
        long compoundCharterComplaintCasePenaltyRes = VTSCharterComplaintCase.compoundCharterComplaintCasePenalty(1065L, 1947L);
        score += compoundCharterComplaintCasePenaltyRes;
        double tripFuelKgCharterComplaintCaseGateRes = VTSCharterComplaintCaseCalc.tripFuelKgCharterComplaintCaseGate((double) units * 3.13 + 13.5, (double) units * 1.58 + 26.6, (double) units * 3.68 + 2.5, (double) units * 3.31 + 19.6);
        score += (long) tripFuelKgCharterComplaintCaseGateRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterComplaintCaseBeltRes = VTSCharterComplaintCaseAuditHook.trailCharterComplaintCaseBelt("batch", "ops", 2198L, 1264L);
        notes = notes + ("/" + trailCharterComplaintCaseBeltRes);
        long batchCountCharterComplaintCaseHoldRes = VTSCharterComplaintCaseJob.batchCountCharterComplaintCaseHold(new ArrayList<>(List.of(17L, 20L, 5L)), 921L);
        score += batchCountCharterComplaintCaseHoldRes;
        long decodeCharterComplaintCaseBoardingRes = VTSCharterComplaintCaseAdapter.decodeCharterComplaintCaseBoarding("UPGRADE");
        score += decodeCharterComplaintCaseBoardingRes;
        boolean inspectCharterComplaintCaseUpliftRes = VTSCharterComplaintCaseValidator.inspectCharterComplaintCaseUplift(548L, 2666L);
        if (inspectCharterComplaintCaseUpliftRes) score += 6L;
        long nextOpenDayCharterComplaintCaseDeiceRes = VTSCharterComplaintCaseSchedule.nextOpenDayCharterComplaintCaseDeice(units * 3L + 39L, new ArrayList<>(List.of(units * 9L + 34L, units * 7L + 28L, units * 7L + 20L)));
        score += nextOpenDayCharterComplaintCaseDeiceRes;
        long splitCharterComplaintCaseChargeRes = VTSCharterComplaintCase.splitCharterComplaintCaseCharge(480L, 2603L, 1537L);
        score += splitCharterComplaintCaseChargeRes;
        String encodeCharterComplaintCaseStandRes = VTSCharterComplaintCaseAdapter.encodeCharterComplaintCaseStand(1904L);
        notes = notes + ("|" + encodeCharterComplaintCaseStandRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCharterComplaintCaseSectorNotesRes = VTSCharterComplaintCaseValidator.inspectCharterComplaintCaseSectorNotes(2900L, 1884L);
        notes = notes + ("|" + inspectCharterComplaintCaseSectorNotesRes);
        long smoothCharterComplaintCaseDemandRes = VTSCharterComplaintCase.smoothCharterComplaintCaseDemand(new ArrayList<>(List.of(49L, 41L, 50L, 35L)));
        score += smoothCharterComplaintCaseDemandRes;
        long decodeCharterComplaintCaseSlotRes = VTSCharterComplaintCaseAdapter.decodeCharterComplaintCaseSlot("MEAL");
        score += decodeCharterComplaintCaseSlotRes;
        long absorbCharterComplaintCaseCrewAmountRes = VTSCharterComplaintCaseHandler.absorbCharterComplaintCaseCrewAmount("radar", units * 7L + 37L, units * 9L + 20L);
        score += absorbCharterComplaintCaseCrewAmountRes;
        boolean isDuplicateCharterComplaintCaseRes = VTSCharterComplaintCase.isDuplicateCharterComplaintCase(new ArrayList<>(List.of(units * 4L + 30L, units * 2L + 34L, units * 6L + 8L)), units * 7L + 20L, units * 8L + 29L);
        if (isDuplicateCharterComplaintCaseRes) score += 1L;
        long absorbCharterComplaintCaseLoadWeightRes = VTSCharterComplaintCaseHandler.absorbCharterComplaintCaseLoadWeight("pax", units * 9L + 10L, units * 5L + 18L);
        score += absorbCharterComplaintCaseLoadWeightRes;
        String checkpointCharterComplaintCaseSectorRes = VTSCharterComplaintCaseAuditHook.checkpointCharterComplaintCaseSector("ops", 522L);
        notes = notes + (";" + checkpointCharterComplaintCaseSectorRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCharterComplaintCaseRes = VTSCharterComplaintCase.steppedPenaltyCharterComplaintCase(2075L, 621L);
        score += steppedPenaltyCharterComplaintCaseRes;
        long nextRunCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseSchedule.nextRunCharterComplaintCaseSlotting(units * 3L + 24L);
        score += nextRunCharterComplaintCaseSlottingRes;
        String severityCharterComplaintCaseGateRes = VTSCharterComplaintCaseAuditHook.severityCharterComplaintCaseGate("ops", 2346L, 2249L);
        notes = notes + ("|" + severityCharterComplaintCaseGateRes);
        long inspectCharterComplaintCaseSectorMaskRes = VTSCharterComplaintCaseValidator.inspectCharterComplaintCaseSectorMask(1549L, "??");
        score += inspectCharterComplaintCaseSectorMaskRes;
        String judgeCharterComplaintCaseDispatchLadderRes = VTSCharterComplaintCasePolicy.judgeCharterComplaintCaseDispatchLadder(units * 7L + 21L, units * 8L + 15L);
        notes = notes + (";" + judgeCharterComplaintCaseDispatchLadderRes);
        long validateCharterComplaintCaseGalleyMaskRes = VTSCharterComplaintCaseValidator.validateCharterComplaintCaseGalleyMask(803L, "WEB");
        score += validateCharterComplaintCaseGalleyMaskRes;
        String decideCharterComplaintCaseLoungeTreeRes = VTSCharterComplaintCasePolicy.decideCharterComplaintCaseLoungeTree(units * 6L + 37L, units * 7L + 4L, units * 8L + 2L);
        notes = notes + ("/" + decideCharterComplaintCaseLoungeTreeRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterComplaintCaseUpgradeRes = VTSCharterComplaintCaseJob.chunkByLoadCharterComplaintCaseUpgrade(new ArrayList<>(List.of(41L, 57L, 33L, 40L, 89L)), 2761L);
        score += chunkByLoadCharterComplaintCaseUpgradeRes.size();
        String absorbCharterComplaintCaseFuelStrictRes = VTSCharterComplaintCaseHandler.absorbCharterComplaintCaseFuelStrict("review", 1444L, 14L);
        notes = notes + ("," + absorbCharterComplaintCaseFuelStrictRes);
        String checkpointCharterComplaintCaseTaxiRes = VTSCharterComplaintCaseAuditHook.checkpointCharterComplaintCaseTaxi("batch", 2851L);
        notes = notes + ("|" + checkpointCharterComplaintCaseTaxiRes);
        boolean validateCharterComplaintCaseGalleyRes = VTSCharterComplaintCaseValidator.validateCharterComplaintCaseGalley(185L, 316L);
        if (validateCharterComplaintCaseGalleyRes) score += 8L;
        String summaryCharterComplaintCaseDispatchRes = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseDispatch(units * 4L + 20L, "DESK");
        notes = notes + ("," + summaryCharterComplaintCaseDispatchRes);
        String labelCharterComplaintCaseCabinRes = VTSCharterComplaintCaseMapper.labelCharterComplaintCaseCabin(units * 5L + 8L, "WEB");
        notes = notes + ("/" + labelCharterComplaintCaseCabinRes);
        String judgeCharterComplaintCaseUpgradeScoreRes = VTSCharterComplaintCasePolicy.judgeCharterComplaintCaseUpgradeScore(units * 7L + 29L, units * 3L + 31L, units * 7L + 23L);
        notes = notes + ("/" + judgeCharterComplaintCaseUpgradeScoreRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedCharterComplaintCaseBalanceRes = VTSCharterComplaintCase.decayedCharterComplaintCaseBalance(224L, 2577L);
        score += decayedCharterComplaintCaseBalanceRes;
        long accrueLateCharterComplaintCaseRes = VTSCharterComplaintCase.accrueLateCharterComplaintCase(units * 8L + 10L, units * 6L + 39L);
        score += accrueLateCharterComplaintCaseRes;
        long envelopeSumCharterComplaintCaseRadarRes = VTSCharterComplaintCaseAdapter.envelopeSumCharterComplaintCaseRadar(new ArrayList<>(List.of(units * 9L + 36L, units * 4L + 23L, units * 8L + 15L, units * 3L + 37L, units * 8L + 2L)));
        score += envelopeSumCharterComplaintCaseRadarRes;
        String summaryCharterComplaintCaseConnectRes = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseConnect("WEB", units * 2L + 4L);
        notes = notes + (";" + summaryCharterComplaintCaseConnectRes);
        String hysteresisCharterComplaintCaseRes = VTSCharterComplaintCase.hysteresisCharterComplaintCase(364L, "desk");
        notes = notes + ("|" + hysteresisCharterComplaintCaseRes);
        long respondCharterComplaintCaseSectorAmountRes = VTSCharterComplaintCaseHandler.respondCharterComplaintCaseSectorAmount("lounge", units * 3L + 14L, units * 5L + 18L);
        score += respondCharterComplaintCaseSectorAmountRes;
        long checkDigitCharterComplaintCaseRes = VTSCharterComplaintCase.checkDigitCharterComplaintCase(675L);
        score += checkDigitCharterComplaintCaseRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterComplaintCaseMileageRes = VTSCharterComplaintCaseCalc.crewDutyHoursCharterComplaintCaseMileage((double) units * 1.22 + 15.0, (double) units * 3.57 + 2.5, (double) units * 3.69 + 17.0);
        score += (long) crewDutyHoursCharterComplaintCaseMileageRes;
        long excessCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseJob.excessCharterComplaintCaseSlotting(new ArrayList<>(List.of(units * 4L + 8L, units * 2L + 35L, units * 3L + 1L)), units * 9L + 40L);
        score += excessCharterComplaintCaseSlottingRes;
        boolean respondCharterComplaintCaseBoardingAcceptsRes = VTSCharterComplaintCaseHandler.respondCharterComplaintCaseBoardingAccepts("unknown", units * 6L + 9L, units * 5L + 32L);
        if (respondCharterComplaintCaseBoardingAcceptsRes) score += 6L;
        long pointsLoadingCharterComplaintCaseRes = VTSCharterComplaintCase.pointsLoadingCharterComplaintCase(units * 8L + 10L, units * 5L + 34L);
        score += pointsLoadingCharterComplaintCaseRes;
        String gaugeCharterComplaintCaseFillRes = VTSCharterComplaintCase.gaugeCharterComplaintCaseFill(426L, 2272L);
        notes = notes + ("/" + gaugeCharterComplaintCaseFillRes);
        String judgeCharterComplaintCaseCabinMemberRes = VTSCharterComplaintCasePolicy.judgeCharterComplaintCaseCabinMember(units * 4L + 7L, units * 1L + 26L, (units % 2L) == 0L);
        notes = notes + ("/" + judgeCharterComplaintCaseCabinMemberRes);
        boolean isDueCharterComplaintCaseTurnRes = VTSCharterComplaintCaseSchedule.isDueCharterComplaintCaseTurn(1680L, 2948L, 1973L);
        if (isDueCharterComplaintCaseTurnRes) score += 8L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCharterComplaintCaseRes = VTSCharterComplaintCase.rationCharterComplaintCase(new ArrayList<>(List.of(units * 6L + 40L, units * 5L + 3L, units * 3L + 28L)), units * 7L + 24L);
        score += rationCharterComplaintCaseRes.size();
        boolean isEligibleCharterComplaintCaseRes = VTSCharterComplaintCase.isEligibleCharterComplaintCase(1897L, 2779L, 1362L);
        if (isEligibleCharterComplaintCaseRes) score += 3L;
        String encodeCharterComplaintCaseSectorRes = VTSCharterComplaintCaseAdapter.encodeCharterComplaintCaseSector(units * 3L + 28L);
        notes = notes + (";" + encodeCharterComplaintCaseSectorRes);
        long roundedPriceCharterComplaintCaseRes = VTSCharterComplaintCase.roundedPriceCharterComplaintCase(2945L, 1144L, true);
        score += roundedPriceCharterComplaintCaseRes;
        long unmatchedCharterComplaintCaseRes = VTSCharterComplaintCase.unmatchedCharterComplaintCase(new ArrayList<>(List.of(25L, 12L, 42L)), new ArrayList<>(List.of(47L, 23L, 84L, 3L, 4L)), 1507L);
        score += unmatchedCharterComplaintCaseRes;
        double deiceFluidLitresCharterComplaintCaseDispatchRes = VTSCharterComplaintCaseCalc.deiceFluidLitresCharterComplaintCaseDispatch((double) units * 1.66 + 1.1, (double) units * 1.19 + 8.1, (double) units * 1.92 + 19.0);
        score += (long) deiceFluidLitresCharterComplaintCaseDispatchRes;
        String classifyCharterComplaintCaseRampTreeRes = VTSCharterComplaintCasePolicy.classifyCharterComplaintCaseRampTree(units * 9L + 18L, units * 3L + 30L, units * 1L + 24L);
        notes = notes + (";" + classifyCharterComplaintCaseRampTreeRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseSchedule.missedRunsCharterComplaintCaseSlotting(1815L, 804L);
        score += missedRunsCharterComplaintCaseSlottingRes;
        boolean canProcessCharterComplaintCaseRes = VTSCharterComplaintCase.canProcessCharterComplaintCase(units * 5L + 23L, units * 7L + 13L, units * 9L + 4L);
        if (canProcessCharterComplaintCaseRes) score += 2L;
        long nextOpenDayCharterComplaintCaseRadarRes = VTSCharterComplaintCaseSchedule.nextOpenDayCharterComplaintCaseRadar(1617L, new ArrayList<>(List.of(21L, 24L, 80L, 2L, 38L)));
        score += nextOpenDayCharterComplaintCaseRadarRes;
        String absorbCharterComplaintCaseDeiceRes = VTSCharterComplaintCaseHandler.absorbCharterComplaintCaseDeice("unknown", 2400L);
        notes = notes + (";" + absorbCharterComplaintCaseDeiceRes);
        long screenCharterComplaintCaseHangarErrorsRes = VTSCharterComplaintCaseValidator.screenCharterComplaintCaseHangarErrors(units * 9L + 18L, "PHONE");
        score += screenCharterComplaintCaseHangarErrorsRes;
        String routeCharterComplaintCaseBlockScoreRes = VTSCharterComplaintCasePolicy.routeCharterComplaintCaseBlockScore(1166L, 272L, 1329L);
        notes = notes + ("/" + routeCharterComplaintCaseBlockScoreRes);
        double takeoffMassKgCharterComplaintCaseDeiceRes = VTSCharterComplaintCaseCalc.takeoffMassKgCharterComplaintCaseDeice((double) units * 2.45 + 20.0, (double) units * 1.71 + 13.3, (double) units * 1.36 + 14.4, (double) units * 3.82 + 16.4);
        score += (long) takeoffMassKgCharterComplaintCaseDeiceRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterComplaintCaseSlotNotesRes = VTSCharterComplaintCaseValidator.checkCharterComplaintCaseSlotNotes(units * 9L + 28L, units * 9L + 10L);
        notes = notes + ("/" + checkCharterComplaintCaseSlotNotesRes);
        long interpolateCharterComplaintCaseRes = VTSCharterComplaintCase.interpolateCharterComplaintCase(1780L);
        score += interpolateCharterComplaintCaseRes;
        long ladderCharterComplaintCaseChargeRes = VTSCharterComplaintCase.ladderCharterComplaintCaseCharge(1505L, 2020L);
        score += ladderCharterComplaintCaseChargeRes;
        List<Long> chunkByLoadCharterComplaintCaseTurnRes = VTSCharterComplaintCaseJob.chunkByLoadCharterComplaintCaseTurn(new ArrayList<>(List.of(23L, 57L, 68L)), 980L);
        score += chunkByLoadCharterComplaintCaseTurnRes.size();
        double turnBufferMinCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseCalc.turnBufferMinCharterComplaintCaseSlotting((double) units * 2.49 + 26.1, (double) units * 3.12 + 25.4, (double) units * 3.01 + 18.7, (double) units * 3.17 + 15.1);
        score += (long) turnBufferMinCharterComplaintCaseSlottingRes;
        long decodeCharterComplaintCaseCabinRes = VTSCharterComplaintCaseAdapter.decodeCharterComplaintCaseCabin("LOGGED");
        score += decodeCharterComplaintCaseCabinRes;
        String summaryCharterComplaintCaseSlotRes = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseSlot("DESK", units * 2L + 5L);
        notes = notes + (";" + summaryCharterComplaintCaseSlotRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCharterComplaintCaseRes = VTSCharterComplaintCase.reconcileCharterComplaintCase(new ArrayList<>(List.of(units * 3L + 18L, units * 9L + 24L, units * 4L + 11L)), new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 25L, units * 6L + 6L)), units * 4L + 23L);
        score += reconcileCharterComplaintCaseRes;
        String windowNowCharterComplaintCasePaxRes = VTSCharterComplaintCaseSchedule.windowNowCharterComplaintCasePax(2532L, 569L);
        notes = notes + ("," + windowNowCharterComplaintCasePaxRes);
        double tripFuelKgCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseCalc.tripFuelKgCharterComplaintCaseSlotting((double) units * 2.84 + 7.7, (double) units * 0.86 + 21.5, (double) units * 0.61 + 21.2, (double) units * 3.21 + 13.2);
        score += (long) tripFuelKgCharterComplaintCaseSlottingRes;
        boolean checkCharterComplaintCaseCouponOkRes = VTSCharterComplaintCaseValidator.checkCharterComplaintCaseCouponOk(units * 9L + 39L, "DESK");
        if (checkCharterComplaintCaseCouponOkRes) score += 6L;
        long checkCharterComplaintCaseSlottingErrorsRes = VTSCharterComplaintCaseValidator.checkCharterComplaintCaseSlottingErrors(units * 2L + 39L, "DESK");
        score += checkCharterComplaintCaseSlottingErrorsRes;
        String classifyCharterComplaintCaseLoadRes = VTSCharterComplaintCase.classifyCharterComplaintCaseLoad((double) units * 2.77 + 16.4, (double) units * 2.23 + 25.6, (double) units * 2.95 + 13.2);
        notes = notes + ("/" + classifyCharterComplaintCaseLoadRes);
        long runningBalanceCharterComplaintCaseHangarRes = VTSCharterComplaintCaseJob.runningBalanceCharterComplaintCaseHangar(new ArrayList<>(List.of(units * 8L + 12L, units * 5L + 8L, units * 3L + 17L, units * 1L + 36L)), units * 3L + 28L);
        score += runningBalanceCharterComplaintCaseHangarRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterComplaintCaseManifestMemberRes = VTSCharterComplaintCasePolicy.gradeCharterComplaintCaseManifestMember(2199L, 2886L, true);
        notes = notes + ("|" + gradeCharterComplaintCaseManifestMemberRes);
        String checkpointCharterComplaintCaseGalleyRes = VTSCharterComplaintCaseAuditHook.checkpointCharterComplaintCaseGalley("batch", 2179L);
        notes = notes + ("|" + checkpointCharterComplaintCaseGalleyRes);
        String encodeCharterComplaintCaseGateRes = VTSCharterComplaintCaseAdapter.encodeCharterComplaintCaseGate(2136L);
        notes = notes + ("|" + encodeCharterComplaintCaseGateRes);
        double loadFactorPctCharterComplaintCaseBagRes = VTSCharterComplaintCaseCalc.loadFactorPctCharterComplaintCaseBag((double) units * 3.17 + 16.5, (double) units * 2.0 + 8.5);
        score += (long) loadFactorPctCharterComplaintCaseBagRes;
        String digestCharterComplaintCaseDeiceRes = VTSCharterComplaintCaseMapper.digestCharterComplaintCaseDeice("DESK", units * 1L + 39L);
        notes = notes + (";" + digestCharterComplaintCaseDeiceRes);
        String reactCharterComplaintCaseSlottingRes = VTSCharterComplaintCaseHandler.reactCharterComplaintCaseSlotting("unknown", units * 8L + 36L);
        notes = notes + ("/" + reactCharterComplaintCaseSlottingRes);
        String gradeCharterComplaintCaseGalleyRes = VTSCharterComplaintCasePolicy.gradeCharterComplaintCaseGalley(units * 9L + 28L, units * 2L + 19L, units * 7L + 17L);
        notes = notes + ("|" + gradeCharterComplaintCaseGalleyRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterComplaintCaseWeatherRes = VTSCharterComplaintCaseSchedule.isDueCharterComplaintCaseWeather(1357L, 2193L, 1588L);
        if (isDueCharterComplaintCaseWeatherRes) score += 5L;
        String gradeCharterComplaintCaseTurnScoreRes = VTSCharterComplaintCasePolicy.gradeCharterComplaintCaseTurnScore(units * 2L + 2L, units * 3L + 7L, units * 1L + 36L);
        notes = notes + ("/" + gradeCharterComplaintCaseTurnScoreRes);
        double deiceFluidLitresCharterComplaintCaseFareRes = VTSCharterComplaintCaseCalc.deiceFluidLitresCharterComplaintCaseFare((double) units * 0.95 + 14.2, (double) units * 3.36 + 27.0, (double) units * 2.61 + 15.4);
        score += (long) deiceFluidLitresCharterComplaintCaseFareRes;
        String negotiateCharterComplaintCaseBeltRes = VTSCharterComplaintCaseAdapter.negotiateCharterComplaintCaseBelt(304L, "COUPON");
        notes = notes + ("," + negotiateCharterComplaintCaseBeltRes);
        String vetCharterComplaintCaseCabinNotesRes = VTSCharterComplaintCaseValidator.vetCharterComplaintCaseCabinNotes(1185L, 1525L);
        notes = notes + (";" + vetCharterComplaintCaseCabinNotesRes);
        long excessCharterComplaintCaseWeatherRes = VTSCharterComplaintCaseJob.excessCharterComplaintCaseWeather(new ArrayList<>(List.of(units * 2L + 24L, units * 4L + 36L, units * 4L + 27L, units * 9L + 32L, units * 8L + 31L)), units * 5L + 15L);
        score += excessCharterComplaintCaseWeatherRes;
        String encodeCharterComplaintCaseManifestRes = VTSCharterComplaintCaseAdapter.encodeCharterComplaintCaseManifest(423L);
        notes = notes + ("/" + encodeCharterComplaintCaseManifestRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterComplaintCase review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterComplaintCaseFareErrorsRes = VTSCharterComplaintCaseValidator.inspectCharterComplaintCaseFareErrors(2075L, 2838L);
        score += inspectCharterComplaintCaseFareErrorsRes;
        long dominantCharterComplaintCaseLineRes = VTSCharterComplaintCase.dominantCharterComplaintCaseLine(new ArrayList<>(List.of(87L, 58L, 78L)), new ArrayList<>(List.of(41L, 78L, 6L, 70L)));
        score += dominantCharterComplaintCaseLineRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterComplaintCase(String caseId, long units) {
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
