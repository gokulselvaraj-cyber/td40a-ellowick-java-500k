package com.vantersea.controlcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterDiversionCase: runs every rule and layer of the entity in steps. */
public final class VTSCharterDiversionCaseReview {
    private VTSCharterDiversionCaseReview() {}

    // CharterDiversionCase review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageCharterDiversionCaseRes = VTSCharterDiversionCase.cappedAverageCharterDiversionCase(new ArrayList<>(List.of(65L, 34L, 50L, 35L, 2L)), new ArrayList<>(List.of(73L, 76L, 45L, 16L, 39L)));
        score += cappedAverageCharterDiversionCaseRes;
        double turnBufferMinCharterDiversionCaseTaxiRes = VTSCharterDiversionCaseCalc.turnBufferMinCharterDiversionCaseTaxi((double) units * 3.61 + 19.5, (double) units * 4.0 + 14.3, (double) units * 2.42 + 24.1, (double) units * 3.18 + 24.7);
        score += (long) turnBufferMinCharterDiversionCaseTaxiRes;
        String routeCharterDiversionCaseHangarLadderRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseHangarLadder(2842L, 908L);
        notes = notes + ("|" + routeCharterDiversionCaseHangarLadderRes);
        long runningBalanceCharterDiversionCaseRampRes = VTSCharterDiversionCaseJob.runningBalanceCharterDiversionCaseRamp(new ArrayList<>(List.of(units * 9L + 13L, units * 4L + 31L, units * 4L + 27L, units * 4L + 22L)), units * 9L + 28L);
        score += runningBalanceCharterDiversionCaseRampRes;
        long nextOpenDayCharterDiversionCaseStandRes = VTSCharterDiversionCaseSchedule.nextOpenDayCharterDiversionCaseStand(units * 9L + 34L, new ArrayList<>(List.of(units * 4L + 30L, units * 5L + 40L, units * 9L + 18L, units * 2L + 8L)));
        score += nextOpenDayCharterDiversionCaseStandRes;
        long roundedPriceCharterDiversionCaseRes = VTSCharterDiversionCase.roundedPriceCharterDiversionCase(1585L, 520L, false);
        score += roundedPriceCharterDiversionCaseRes;
        boolean withinLimitCharterDiversionCaseRes = VTSCharterDiversionCase.withinLimitCharterDiversionCase((double) units * 1.82 + 5.9, (double) units * 0.83 + 9.4, (double) units * 1.51 + 17.5);
        if (withinLimitCharterDiversionCaseRes) score += 1L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDiversionCaseWeatherLadderRes = VTSCharterDiversionCasePolicy.classifyCharterDiversionCaseWeatherLadder(1345L, 2707L);
        notes = notes + ("," + classifyCharterDiversionCaseWeatherLadderRes);
        String severityCharterDiversionCaseHangarRes = VTSCharterDiversionCaseAuditHook.severityCharterDiversionCaseHangar(caseId + "-a", units * 4L + 11L, units * 1L + 19L);
        notes = notes + ("," + severityCharterDiversionCaseHangarRes);
        long nextRunCharterDiversionCaseRerouteRes = VTSCharterDiversionCaseSchedule.nextRunCharterDiversionCaseReroute(1785L);
        score += nextRunCharterDiversionCaseRerouteRes;
        String checkpointCharterDiversionCaseConnectRes = VTSCharterDiversionCaseAuditHook.checkpointCharterDiversionCaseConnect("agent", 1105L);
        notes = notes + ("," + checkpointCharterDiversionCaseConnectRes);
        String receiveCharterDiversionCaseManifestRes = VTSCharterDiversionCaseHandler.receiveCharterDiversionCaseManifest("turn", units * 9L + 27L);
        notes = notes + ("|" + receiveCharterDiversionCaseManifestRes);
        double ancillaryShareCharterDiversionCaseBagRes = VTSCharterDiversionCaseCalc.ancillaryShareCharterDiversionCaseBag((double) units * 2.19 + 26.2, (double) units * 1.15 + 24.6);
        score += (long) ancillaryShareCharterDiversionCaseBagRes;
        double reserveFuelKgCharterDiversionCaseCouponRes = VTSCharterDiversionCaseCalc.reserveFuelKgCharterDiversionCaseCoupon((double) units * 0.96 + 10.8, (double) units * 0.55 + 27.8, (double) units * 2.55 + 28.6);
        score += (long) reserveFuelKgCharterDiversionCaseCouponRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterDiversionCaseRadarOkRes = VTSCharterDiversionCaseValidator.validateCharterDiversionCaseRadarOk(units * 7L + 35L, units * 8L + 26L, units * 9L + 17L);
        if (validateCharterDiversionCaseRadarOkRes) score += 9L;
        long penaltyCharterDiversionCaseDelayRes = VTSCharterDiversionCase.penaltyCharterDiversionCaseDelay(units * 9L + 13L, units * 9L + 3L);
        score += penaltyCharterDiversionCaseDelayRes;
        double yieldPerMileCharterDiversionCaseHangarRes = VTSCharterDiversionCaseCalc.yieldPerMileCharterDiversionCaseHangar((double) units * 1.37 + 2.3, (double) units * 1.81 + 19.9);
        score += (long) yieldPerMileCharterDiversionCaseHangarRes;
        long handleCharterDiversionCaseCabinWeightRes = VTSCharterDiversionCaseHandler.handleCharterDiversionCaseCabinWeight("unknown", units * 7L + 19L, units * 9L + 32L);
        score += handleCharterDiversionCaseCabinWeightRes;
        String negotiateCharterDiversionCaseGalleyRes = VTSCharterDiversionCaseAdapter.negotiateCharterDiversionCaseGalley(879L, "CONNECT");
        notes = notes + ("," + negotiateCharterDiversionCaseGalleyRes);
        String checkpointCharterDiversionCaseTurnRes = VTSCharterDiversionCaseAuditHook.checkpointCharterDiversionCaseTurn("ops", 2963L);
        notes = notes + (";" + checkpointCharterDiversionCaseTurnRes);
        List<Long> allocateCharterDiversionCaseRes = VTSCharterDiversionCase.allocateCharterDiversionCase(869L, new ArrayList<>(List.of(62L, 21L, 71L, 20L, 90L)));
        score += allocateCharterDiversionCaseRes.size();
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterDiversionCasePaxRes = VTSCharterDiversionCaseAuditHook.severityCharterDiversionCasePax("desk", 779L, 561L);
        notes = notes + ("|" + severityCharterDiversionCasePaxRes);
        long splitCharterDiversionCaseFeeRes = VTSCharterDiversionCase.splitCharterDiversionCaseFee(units * 1L + 22L, units * 7L + 11L, units * 6L + 40L);
        score += splitCharterDiversionCaseFeeRes;
        String negotiateCharterDiversionCasePushbackRes = VTSCharterDiversionCaseAdapter.negotiateCharterDiversionCasePushback(293L, "WEATHER");
        notes = notes + ("|" + negotiateCharterDiversionCasePushbackRes);
        long countOverCharterDiversionCaseRes = VTSCharterDiversionCase.countOverCharterDiversionCase(new ArrayList<>(List.of(35L, 42L, 80L, 7L, 63L)), 2769L);
        score += countOverCharterDiversionCaseRes;
        String classifyCharterDiversionCaseLoadRes = VTSCharterDiversionCase.classifyCharterDiversionCaseLoad((double) units * 2.79 + 8.5, (double) units * 0.53 + 26.4, (double) units * 2.29 + 22.8);
        notes = notes + ("|" + classifyCharterDiversionCaseLoadRes);
        String routeCharterDiversionCaseGateScoreRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseGateScore(906L, 1171L, 1805L);
        notes = notes + (";" + routeCharterDiversionCaseGateScoreRes);
        long ladderCharterDiversionCaseChargeRes = VTSCharterDiversionCase.ladderCharterDiversionCaseCharge(2169L, 2216L);
        score += ladderCharterDiversionCaseChargeRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterDiversionCaseFuelMemberRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseFuelMember(867L, 2074L, false);
        notes = notes + (";" + routeCharterDiversionCaseFuelMemberRes);
        long longestStreakCharterDiversionCaseDeiceRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseDeice(new ArrayList<>(List.of(73L, 21L, 18L, 40L)), 2696L);
        score += longestStreakCharterDiversionCaseDeiceRes;
        String exportCharterDiversionCaseLoadRes = VTSCharterDiversionCaseMapper.exportCharterDiversionCaseLoad(units * 2L + 28L, units * 3L + 39L, units * 4L + 21L);
        notes = notes + ("|" + exportCharterDiversionCaseLoadRes);
        double loadFactorPctCharterDiversionCaseSlotRes = VTSCharterDiversionCaseCalc.loadFactorPctCharterDiversionCaseSlot((double) units * 1.61 + 25.6, (double) units * 2.5 + 29.6);
        score += (long) loadFactorPctCharterDiversionCaseSlotRes;
        String encodeCharterDiversionCaseCargoRes = VTSCharterDiversionCaseAdapter.encodeCharterDiversionCaseCargo(units * 7L + 17L);
        notes = notes + (";" + encodeCharterDiversionCaseCargoRes);
        String vetCharterDiversionCaseSectorVerdictRes = VTSCharterDiversionCaseValidator.vetCharterDiversionCaseSectorVerdict(2028L, 242L);
        notes = notes + ("," + vetCharterDiversionCaseSectorVerdictRes);
        boolean isEligibleCharterDiversionCaseRes = VTSCharterDiversionCase.isEligibleCharterDiversionCase(units * 6L + 4L, units * 8L + 32L, units * 1L + 7L);
        if (isEligibleCharterDiversionCaseRes) score += 8L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterDiversionCaseDeiceRes = VTSCharterDiversionCaseSchedule.isDueCharterDiversionCaseDeice(2541L, 1307L, 2828L);
        if (isDueCharterDiversionCaseDeiceRes) score += 7L;
        String screenCharterDiversionCaseMileageVerdictRes = VTSCharterDiversionCaseValidator.screenCharterDiversionCaseMileageVerdict(units * 6L + 17L, units * 8L + 2L);
        notes = notes + ("|" + screenCharterDiversionCaseMileageVerdictRes);
        long checkCharterDiversionCaseBagMaskRes = VTSCharterDiversionCaseValidator.checkCharterDiversionCaseBagMask(units * 5L + 32L, units * 2L + 9L);
        score += checkCharterDiversionCaseBagMaskRes;
        double turnBufferMinCharterDiversionCaseDeiceRes = VTSCharterDiversionCaseCalc.turnBufferMinCharterDiversionCaseDeice((double) units * 1.24 + 7.9, (double) units * 3.87 + 2.5, (double) units * 3.05 + 15.1, (double) units * 1.88 + 7.1);
        score += (long) turnBufferMinCharterDiversionCaseDeiceRes;
        boolean respondCharterDiversionCaseBagAcceptsRes = VTSCharterDiversionCaseHandler.respondCharterDiversionCaseBagAccepts("unknown", units * 1L + 27L, units * 3L + 31L);
        if (respondCharterDiversionCaseBagAcceptsRes) score += 3L;
        String routeCharterDiversionCaseCouponLadderRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseCouponLadder(units * 5L + 6L, units * 4L + 36L);
        notes = notes + (";" + routeCharterDiversionCaseCouponLadderRes);
        boolean inspectCharterDiversionCaseDispatchRes = VTSCharterDiversionCaseValidator.inspectCharterDiversionCaseDispatch(2884L, 2294L);
        if (inspectCharterDiversionCaseDispatchRes) score += 4L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterDiversionCaseStandRes = VTSCharterDiversionCaseCalc.loadFactorPctCharterDiversionCaseStand((double) units * 2.56 + 20.2, (double) units * 2.39 + 18.8);
        score += (long) loadFactorPctCharterDiversionCaseStandRes;
        double ancillaryShareCharterDiversionCaseBeltRes = VTSCharterDiversionCaseCalc.ancillaryShareCharterDiversionCaseBelt((double) units * 3.21 + 8.5, (double) units * 3.35 + 15.4);
        score += (long) ancillaryShareCharterDiversionCaseBeltRes;
        String exportCharterDiversionCaseApronRes = VTSCharterDiversionCaseMapper.exportCharterDiversionCaseApron(units * 4L + 14L, units * 6L + 30L);
        notes = notes + (";" + exportCharterDiversionCaseApronRes);
        long sampledSumCharterDiversionCaseBeltRes = VTSCharterDiversionCaseJob.sampledSumCharterDiversionCaseBelt(new ArrayList<>(List.of(units * 8L + 10L, units * 5L + 30L, units * 2L + 22L)));
        score += sampledSumCharterDiversionCaseBeltRes;
        boolean isDueCharterDiversionCaseGateRes = VTSCharterDiversionCaseSchedule.isDueCharterDiversionCaseGate(units * 2L + 32L, units * 1L + 32L, units * 9L + 38L);
        if (isDueCharterDiversionCaseGateRes) score += 8L;
        List<Long> tallyBandsCharterDiversionCaseCouponRes = VTSCharterDiversionCaseJob.tallyBandsCharterDiversionCaseCoupon(new ArrayList<>(List.of(units * 8L + 28L, units * 7L + 12L, units * 3L + 26L, units * 6L + 6L)));
        score += tallyBandsCharterDiversionCaseCouponRes.size();
        long envelopeSumCharterDiversionCaseBagRes = VTSCharterDiversionCaseAdapter.envelopeSumCharterDiversionCaseBag(new ArrayList<>(List.of(units * 6L + 10L, units * 8L + 11L, units * 1L + 23L, units * 3L + 7L, units * 2L + 31L)));
        score += envelopeSumCharterDiversionCaseBagRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterDiversionCaseFareRes = VTSCharterDiversionCaseMapper.labelCharterDiversionCaseFare(units * 1L + 31L, units * 6L + 29L, units * 3L + 30L);
        notes = notes + ("/" + labelCharterDiversionCaseFareRes);
        long nextOpenDayCharterDiversionCaseBlockRes = VTSCharterDiversionCaseSchedule.nextOpenDayCharterDiversionCaseBlock(units * 5L + 14L, new ArrayList<>(List.of(units * 8L + 37L, units * 6L + 37L, units * 5L + 4L, units * 6L + 27L)));
        score += nextOpenDayCharterDiversionCaseBlockRes;
        boolean enforceCharterDiversionCaseLimitRes = VTSCharterDiversionCase.enforceCharterDiversionCaseLimit(48.2, 31.7, 62.1);
        if (enforceCharterDiversionCaseLimitRes) score += 5L;
        boolean checkCharterDiversionCaseFareRes = VTSCharterDiversionCaseValidator.checkCharterDiversionCaseFare(246L, 607L);
        if (checkCharterDiversionCaseFareRes) score += 3L;
        String checkCharterDiversionCaseRadarNotesRes = VTSCharterDiversionCaseValidator.checkCharterDiversionCaseRadarNotes(1119L, 565L);
        notes = notes + (";" + checkCharterDiversionCaseRadarNotesRes);
        long spreadOfCharterDiversionCaseBeltRes = VTSCharterDiversionCaseJob.spreadOfCharterDiversionCaseBelt(new ArrayList<>(List.of(units * 1L + 32L, units * 3L + 29L, units * 1L + 24L, units * 2L + 28L, units * 6L + 11L)));
        score += spreadOfCharterDiversionCaseBeltRes;
        String decideCharterDiversionCaseSectorRes = VTSCharterDiversionCasePolicy.decideCharterDiversionCaseSector(2900L, 1695L, 2106L);
        notes = notes + ("," + decideCharterDiversionCaseSectorRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterDiversionCaseFareRes = VTSCharterDiversionCasePolicy.rateCharterDiversionCaseFare(143L, 908L, 1031L);
        notes = notes + ("," + rateCharterDiversionCaseFareRes);
        long reactCharterDiversionCaseHoldAmountRes = VTSCharterDiversionCaseHandler.reactCharterDiversionCaseHoldAmount("apron", 2849L, 2914L);
        score += reactCharterDiversionCaseHoldAmountRes;
        String handleCharterDiversionCasePaxRes = VTSCharterDiversionCaseHandler.handleCharterDiversionCasePax("recover", 2962L);
        notes = notes + ("/" + handleCharterDiversionCasePaxRes);
        long netDifferenceCharterDiversionCaseRes = VTSCharterDiversionCase.netDifferenceCharterDiversionCase(new ArrayList<>(List.of(76L, 56L, 75L)), new ArrayList<>(List.of(33L, 75L, 1L)), 2435L);
        score += netDifferenceCharterDiversionCaseRes;
        String validateCharterDiversionCaseConnectNotesRes = VTSCharterDiversionCaseValidator.validateCharterDiversionCaseConnectNotes(2555L, 203L);
        notes = notes + ("/" + validateCharterDiversionCaseConnectNotesRes);
        List<Long> rationCharterDiversionCaseRes = VTSCharterDiversionCase.rationCharterDiversionCase(new ArrayList<>(List.of(units * 7L + 7L, units * 1L + 16L, units * 9L + 7L, units * 5L + 31L)), units * 1L + 31L);
        score += rationCharterDiversionCaseRes.size();
        String encodeCharterDiversionCasePushbackRes = VTSCharterDiversionCaseAdapter.encodeCharterDiversionCasePushback(1916L);
        notes = notes + ("|" + encodeCharterDiversionCasePushbackRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterDiversionCaseBoardingMaskRes = VTSCharterDiversionCaseValidator.vetCharterDiversionCaseBoardingMask(units * 6L + 39L, units * 9L + 35L);
        score += vetCharterDiversionCaseBoardingMaskRes;
        String negotiateCharterDiversionCaseBlockRes = VTSCharterDiversionCaseAdapter.negotiateCharterDiversionCaseBlock(2234L, "WEATHER");
        notes = notes + ("," + negotiateCharterDiversionCaseBlockRes);
        List<Long> chunkByLoadCharterDiversionCaseTailRes = VTSCharterDiversionCaseJob.chunkByLoadCharterDiversionCaseTail(new ArrayList<>(List.of(units * 1L + 27L, units * 7L + 15L, units * 6L + 28L)), units * 3L + 40L);
        score += chunkByLoadCharterDiversionCaseTailRes.size();
        String validateCharterDiversionCaseBeltNotesRes = VTSCharterDiversionCaseValidator.validateCharterDiversionCaseBeltNotes(1079L, 2176L);
        notes = notes + (";" + validateCharterDiversionCaseBeltNotesRes);
        String gradeCharterDiversionCaseLoadLadderRes = VTSCharterDiversionCasePolicy.gradeCharterDiversionCaseLoadLadder(242L, 2845L);
        notes = notes + ("/" + gradeCharterDiversionCaseLoadLadderRes);
        long averageCharterDiversionCaseWeightedRes = VTSCharterDiversionCase.averageCharterDiversionCaseWeighted(new ArrayList<>(List.of(56L, 33L, 85L, 27L)), new ArrayList<>(List.of(47L, 8L, 20L, 58L, 47L)));
        score += averageCharterDiversionCaseWeightedRes;
        boolean canProcessCharterDiversionCaseRes = VTSCharterDiversionCase.canProcessCharterDiversionCase(995L, 1017L, 1367L);
        if (canProcessCharterDiversionCaseRes) score += 2L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForCharterDiversionCaseRes = VTSCharterDiversionCase.windowForCharterDiversionCase(178L, 0L);
        notes = notes + (";" + windowForCharterDiversionCaseRes);
        List<Long> chunkByLoadCharterDiversionCaseCouponRes = VTSCharterDiversionCaseJob.chunkByLoadCharterDiversionCaseCoupon(new ArrayList<>(List.of(2L, 67L, 28L, 4L, 55L)), 2346L);
        score += chunkByLoadCharterDiversionCaseCouponRes.size();
        double turnBufferMinCharterDiversionCaseBeltRes = VTSCharterDiversionCaseCalc.turnBufferMinCharterDiversionCaseBelt((double) units * 3.16 + 4.8, (double) units * 1.54 + 17.3, (double) units * 2.47 + 12.0, (double) units * 1.04 + 19.7);
        score += (long) turnBufferMinCharterDiversionCaseBeltRes;
        String routeCharterDiversionCaseRerouteTreeRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseRerouteTree(947L, 540L, 2035L);
        notes = notes + ("/" + routeCharterDiversionCaseRerouteTreeRes);
        long carryOverCharterDiversionCaseRes = VTSCharterDiversionCase.carryOverCharterDiversionCase(323L, 1277L, 1910L);
        score += carryOverCharterDiversionCaseRes;
        boolean absorbCharterDiversionCaseUpliftAcceptsRes = VTSCharterDiversionCaseHandler.absorbCharterDiversionCaseUpliftAccepts("land", units * 9L + 1L, units * 1L + 18L);
        if (absorbCharterDiversionCaseUpliftAcceptsRes) score += 1L;
        String trailCharterDiversionCaseFareRes = VTSCharterDiversionCaseAuditHook.trailCharterDiversionCaseFare("ops", "batch", 1041L, 766L);
        notes = notes + ("," + trailCharterDiversionCaseFareRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterDiversionCaseBlockRes = VTSCharterDiversionCasePolicy.rateCharterDiversionCaseBlock(1686L, 1160L, 1720L);
        notes = notes + ("," + rateCharterDiversionCaseBlockRes);
        String settledStateCharterDiversionCaseRes = VTSCharterDiversionCase.settledStateCharterDiversionCase(new ArrayList<>(List.of(79L, 5L, 35L, 15L)));
        notes = notes + ("/" + settledStateCharterDiversionCaseRes);
        String labelCharterDiversionCaseDispatchRes = VTSCharterDiversionCaseMapper.labelCharterDiversionCaseDispatch(units * 2L + 35L, units * 1L + 1L, units * 4L + 36L);
        notes = notes + ("," + labelCharterDiversionCaseDispatchRes);
        long delayCharterDiversionCaseRetryRes = VTSCharterDiversionCase.delayCharterDiversionCaseRetry(45L, 2307L, 2304L);
        score += delayCharterDiversionCaseRetryRes;
        long accrueLateCharterDiversionCaseRes = VTSCharterDiversionCase.accrueLateCharterDiversionCase(1549L, 2849L);
        score += accrueLateCharterDiversionCaseRes;
        long longestStreakCharterDiversionCaseCargoRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseCargo(new ArrayList<>(List.of(22L, 28L, 41L, 25L, 62L)), 1224L);
        score += longestStreakCharterDiversionCaseCargoRes;
        String decideCharterDiversionCaseTailTreeRes = VTSCharterDiversionCasePolicy.decideCharterDiversionCaseTailTree(units * 6L + 3L, units * 6L + 32L, units * 9L + 12L);
        notes = notes + ("|" + decideCharterDiversionCaseTailTreeRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterDiversionCaseTailOkRes = VTSCharterDiversionCaseValidator.vetCharterDiversionCaseTailOk(2696L, 2536L, 476L);
        if (vetCharterDiversionCaseTailOkRes) score += 4L;
        double turnBufferMinCharterDiversionCaseBagRes = VTSCharterDiversionCaseCalc.turnBufferMinCharterDiversionCaseBag((double) units * 0.72 + 15.7, (double) units * 3.19 + 20.5, (double) units * 3.86 + 29.3, (double) units * 0.97 + 19.4);
        score += (long) turnBufferMinCharterDiversionCaseBagRes;
        boolean isDueCharterDiversionCaseLoungeRes = VTSCharterDiversionCaseSchedule.isDueCharterDiversionCaseLounge(units * 4L + 21L, units * 4L + 6L, units * 3L + 36L);
        if (isDueCharterDiversionCaseLoungeRes) score += 6L;
        String negotiateCharterDiversionCasePaxRes = VTSCharterDiversionCaseAdapter.negotiateCharterDiversionCasePax(2862L, "GATE");
        notes = notes + (";" + negotiateCharterDiversionCasePaxRes);
        long scoreCharterDiversionCaseRes = VTSCharterDiversionCase.scoreCharterDiversionCase(units * 8L + 19L, units * 4L + 39L, units * 7L + 39L, (units % 2L) == 1L);
        score += scoreCharterDiversionCaseRes;
        long envelopeSumCharterDiversionCaseSectorRes = VTSCharterDiversionCaseAdapter.envelopeSumCharterDiversionCaseSector(new ArrayList<>(List.of(units * 5L + 26L, units * 5L + 8L, units * 3L + 27L)));
        score += envelopeSumCharterDiversionCaseSectorRes;
        long checkDigitCharterDiversionCaseRes = VTSCharterDiversionCase.checkDigitCharterDiversionCase(units * 3L + 7L);
        score += checkDigitCharterDiversionCaseRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> spreadCharterDiversionCaseRes = VTSCharterDiversionCase.spreadCharterDiversionCase(556L, new ArrayList<>(List.of(73L, 76L, 18L, 34L, 16L)));
        score += spreadCharterDiversionCaseRes.size();
        List<Long> tallyBandsCharterDiversionCaseUpgradeRes = VTSCharterDiversionCaseJob.tallyBandsCharterDiversionCaseUpgrade(new ArrayList<>(List.of(units * 3L + 27L, units * 4L + 34L, units * 6L + 1L, units * 7L + 35L)));
        score += tallyBandsCharterDiversionCaseUpgradeRes.size();
        List<Long> chunkByLoadCharterDiversionCaseDeiceRes = VTSCharterDiversionCaseJob.chunkByLoadCharterDiversionCaseDeice(new ArrayList<>(List.of(56L, 46L, 38L)), 1459L);
        score += chunkByLoadCharterDiversionCaseDeiceRes.size();
        double crewDutyHoursCharterDiversionCaseConnectRes = VTSCharterDiversionCaseCalc.crewDutyHoursCharterDiversionCaseConnect((double) units * 1.59 + 15.6, (double) units * 2.81 + 25.9, (double) units * 3.59 + 23.1);
        score += (long) crewDutyHoursCharterDiversionCaseConnectRes;
        String windowNowCharterDiversionCaseHangarRes = VTSCharterDiversionCaseSchedule.windowNowCharterDiversionCaseHangar(137L, 2911L);
        notes = notes + ("/" + windowNowCharterDiversionCaseHangarRes);
        long absorbCharterDiversionCaseDeiceWeightRes = VTSCharterDiversionCaseHandler.absorbCharterDiversionCaseDeiceWeight("unknown", 276L, 2740L);
        score += absorbCharterDiversionCaseDeiceWeightRes;
        long weighCharterDiversionCaseAgingRes = VTSCharterDiversionCase.weighCharterDiversionCaseAging(1798L, 1833L);
        score += weighCharterDiversionCaseAgingRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterDiversionCasePalletRes = VTSCharterDiversionCaseMapper.snapshotCharterDiversionCasePallet(units * 1L + 15L, units * 6L + 1L);
        notes = notes + ("/" + snapshotCharterDiversionCasePalletRes);
        long prorateCharterDiversionCaseDaysRes = VTSCharterDiversionCase.prorateCharterDiversionCaseDays(738L, 40L, 682L);
        score += prorateCharterDiversionCaseDaysRes;
        double bagExcessFeeCharterDiversionCaseRampRes = VTSCharterDiversionCaseCalc.bagExcessFeeCharterDiversionCaseRamp((double) units * 3.82 + 11.6, (double) units * 3.1 + 8.1, (double) units * 1.99 + 8.2, (double) units * 0.56 + 13.2);
        score += (long) bagExcessFeeCharterDiversionCaseRampRes;
        String labelCharterDiversionCaseHangarRes = VTSCharterDiversionCaseMapper.labelCharterDiversionCaseHangar(units * 2L + 4L, units * 1L + 24L);
        notes = notes + (";" + labelCharterDiversionCaseHangarRes);
        long handleCharterDiversionCaseDispatchAmountRes = VTSCharterDiversionCaseHandler.handleCharterDiversionCaseDispatchAmount("land", 1803L, 579L);
        score += handleCharterDiversionCaseDispatchAmountRes;
        long missedRunsCharterDiversionCaseManifestRes = VTSCharterDiversionCaseSchedule.missedRunsCharterDiversionCaseManifest(units * 1L + 13L, units * 5L + 36L);
        score += missedRunsCharterDiversionCaseManifestRes;
        String severityCharterDiversionCaseBagRes = VTSCharterDiversionCaseAuditHook.severityCharterDiversionCaseBag(caseId + "-c", units * 8L + 2L, units * 3L + 21L);
        notes = notes + ("," + severityCharterDiversionCaseBagRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterDiversionCaseDispatchRes = VTSCharterDiversionCaseCalc.deiceFluidLitresCharterDiversionCaseDispatch((double) units * 1.91 + 29.9, (double) units * 3.94 + 5.6, (double) units * 2.38 + 23.7);
        score += (long) deiceFluidLitresCharterDiversionCaseDispatchRes;
        double delayCompensationCharterDiversionCaseCabinRes = VTSCharterDiversionCaseCalc.delayCompensationCharterDiversionCaseCabin((double) units * 3.5 + 18.9, (double) units * 2.86 + 14.6, (double) units * 1.81 + 3.7, (double) units * 2.3 + 16.0, (double) units * 1.84 + 17.4);
        score += (long) delayCompensationCharterDiversionCaseCabinRes;
        double delayCompensationCharterDiversionCaseUpliftRes = VTSCharterDiversionCaseCalc.delayCompensationCharterDiversionCaseUplift((double) units * 1.85 + 13.1, (double) units * 1.25 + 7.8, (double) units * 3.17 + 29.6, (double) units * 1.04 + 8.8, (double) units * 3.77 + 20.1);
        score += (long) delayCompensationCharterDiversionCaseUpliftRes;
        long locateCharterDiversionCaseTwinRes = VTSCharterDiversionCase.locateCharterDiversionCaseTwin(new ArrayList<>(List.of(units * 7L + 7L, units * 7L + 7L, units * 9L + 10L, units * 2L + 13L, units * 7L + 12L)), units * 8L + 24L, units * 5L + 40L);
        score += locateCharterDiversionCaseTwinRes;
        long envelopeSumCharterDiversionCaseCrewRes = VTSCharterDiversionCaseAdapter.envelopeSumCharterDiversionCaseCrew(new ArrayList<>(List.of(units * 3L + 28L, units * 6L + 18L, units * 1L + 33L, units * 1L + 14L, units * 1L + 25L)));
        score += envelopeSumCharterDiversionCaseCrewRes;
        long spreadOfCharterDiversionCaseUpgradeRes = VTSCharterDiversionCaseJob.spreadOfCharterDiversionCaseUpgrade(new ArrayList<>(List.of(units * 1L + 37L, units * 3L + 35L, units * 6L + 13L)));
        score += spreadOfCharterDiversionCaseUpgradeRes;
        long receiveCharterDiversionCasePushbackAmountRes = VTSCharterDiversionCaseHandler.receiveCharterDiversionCasePushbackAmount("gate", units * 3L + 20L, units * 4L + 17L);
        score += receiveCharterDiversionCasePushbackAmountRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterDiversionCaseTurnStrictRes = VTSCharterDiversionCaseHandler.absorbCharterDiversionCaseTurnStrict("bag", 1110L, 26L);
        notes = notes + (";" + absorbCharterDiversionCaseTurnStrictRes);
        String stampCharterDiversionCaseBoardingRes = VTSCharterDiversionCaseAuditHook.stampCharterDiversionCaseBoarding("batch", "ops", 457L, 2553L);
        notes = notes + ("/" + stampCharterDiversionCaseBoardingRes);
        long escalateCharterDiversionCaseRes = VTSCharterDiversionCase.escalateCharterDiversionCase(1267L, 2922L);
        score += escalateCharterDiversionCaseRes;
        long nextRunCharterDiversionCaseBeltSlotRes = VTSCharterDiversionCaseSchedule.nextRunCharterDiversionCaseBeltSlot(units * 7L + 5L);
        score += nextRunCharterDiversionCaseBeltSlotRes;
        String stampCharterDiversionCaseRes = VTSCharterDiversionCase.stampCharterDiversionCase("ops", "ops", 567L, 2666L);
        notes = notes + ("/" + stampCharterDiversionCaseRes);
        long spreadOfCharterDiversionCasePalletRes = VTSCharterDiversionCaseJob.spreadOfCharterDiversionCasePallet(new ArrayList<>(List.of(88L, 27L, 46L, 19L, 54L)));
        score += spreadOfCharterDiversionCasePalletRes;
        List<Long> tallyBandsCharterDiversionCasePalletRes = VTSCharterDiversionCaseJob.tallyBandsCharterDiversionCasePallet(new ArrayList<>(List.of(units * 1L + 33L, units * 9L + 13L, units * 4L + 4L, units * 1L + 29L)));
        score += tallyBandsCharterDiversionCasePalletRes.size();
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterDiversionCaseRes = VTSCharterDiversionCase.overflowCostCharterDiversionCase(2041L, 1576L);
        score += overflowCostCharterDiversionCaseRes;
        String wrapCharterDiversionCaseCrewRes = VTSCharterDiversionCaseAdapter.wrapCharterDiversionCaseCrew("CREW", 703L);
        notes = notes + ("," + wrapCharterDiversionCaseCrewRes);
        String trailCharterDiversionCaseRes = VTSCharterDiversionCase.trailCharterDiversionCase(caseId + "-d", caseId + "-a", units * 8L + 1L, units * 2L + 38L);
        notes = notes + (";" + trailCharterDiversionCaseRes);
        String absorbCharterDiversionCaseStandStrictRes = VTSCharterDiversionCaseHandler.absorbCharterDiversionCaseStandStrict("land", 1746L, 20L);
        notes = notes + ("|" + absorbCharterDiversionCaseStandStrictRes);
        String viewCharterDiversionCaseManifestRes = VTSCharterDiversionCaseMapper.viewCharterDiversionCaseManifest(units * 5L + 34L, units * 5L + 19L, units * 6L + 33L);
        notes = notes + ("," + viewCharterDiversionCaseManifestRes);
        long longestStreakCharterDiversionCaseTowRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseTow(new ArrayList<>(List.of(units * 1L + 38L, units * 4L + 39L, units * 9L + 36L, units * 2L + 9L, units * 6L + 5L)), units * 2L + 13L);
        score += longestStreakCharterDiversionCaseTowRes;
        boolean isDueCharterDiversionCaseSlotRes = VTSCharterDiversionCaseSchedule.isDueCharterDiversionCaseSlot(2689L, 1173L, 1737L);
        if (isDueCharterDiversionCaseSlotRes) score += 1L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterDiversionCaseConnectRes = VTSCharterDiversionCaseMapper.viewCharterDiversionCaseConnect(units * 8L + 21L, units * 3L + 17L, units * 2L + 17L);
        notes = notes + ("|" + viewCharterDiversionCaseConnectRes);
        String labelCharterDiversionCaseConnectRes = VTSCharterDiversionCaseMapper.labelCharterDiversionCaseConnect(units * 8L + 14L, units * 4L + 12L, units * 3L + 9L);
        notes = notes + ("," + labelCharterDiversionCaseConnectRes);
        long collapseRepeatsCharterDiversionCaseMileageRes = VTSCharterDiversionCaseJob.collapseRepeatsCharterDiversionCaseMileage(new ArrayList<>(List.of(14L, 87L, 68L, 22L)));
        score += collapseRepeatsCharterDiversionCaseMileageRes;
        boolean reactCharterDiversionCaseCouponAcceptsRes = VTSCharterDiversionCaseHandler.reactCharterDiversionCaseCouponAccepts("unknown", units * 8L + 37L, units * 3L + 29L);
        if (reactCharterDiversionCaseCouponAcceptsRes) score += 4L;
        long bandIndexCharterDiversionCaseRes = VTSCharterDiversionCase.bandIndexCharterDiversionCase(units * 2L + 38L, new ArrayList<>(List.of(units * 6L + 6L, units * 6L + 16L, units * 2L + 29L, units * 6L + 6L, units * 4L + 20L)));
        score += bandIndexCharterDiversionCaseRes;
        String calendarCharterDiversionCaseRes = VTSCharterDiversionCase.calendarCharterDiversionCase(645L, 4L);
        notes = notes + ("|" + calendarCharterDiversionCaseRes);
        String negotiateCharterDiversionCaseManifestRes = VTSCharterDiversionCaseAdapter.negotiateCharterDiversionCaseManifest(2397L, "TAXI");
        notes = notes + ("/" + negotiateCharterDiversionCaseManifestRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterDiversionCaseUpliftRes = VTSCharterDiversionCaseJob.runningBalanceCharterDiversionCaseUplift(new ArrayList<>(List.of(units * 2L + 28L, units * 5L + 9L, units * 2L + 32L, units * 6L + 3L)), units * 8L + 10L);
        score += runningBalanceCharterDiversionCaseUpliftRes;
        String snapshotCharterDiversionCaseHoldRes = VTSCharterDiversionCaseMapper.snapshotCharterDiversionCaseHold(units * 4L + 22L, units * 5L + 37L);
        notes = notes + ("/" + snapshotCharterDiversionCaseHoldRes);
        long sampledSumCharterDiversionCaseUpgradeRes = VTSCharterDiversionCaseJob.sampledSumCharterDiversionCaseUpgrade(new ArrayList<>(List.of(units * 8L + 29L, units * 2L + 35L, units * 3L + 38L, units * 3L + 14L, units * 8L + 4L)));
        score += sampledSumCharterDiversionCaseUpgradeRes;
        boolean handleCharterDiversionCaseCrewAcceptsRes = VTSCharterDiversionCaseHandler.handleCharterDiversionCaseCrewAccepts("land", units * 1L + 28L, units * 6L + 33L);
        if (handleCharterDiversionCaseCrewAcceptsRes) score += 8L;
        double ancillaryShareCharterDiversionCaseRadarRes = VTSCharterDiversionCaseCalc.ancillaryShareCharterDiversionCaseRadar((double) units * 1.0 + 4.3, (double) units * 3.5 + 16.0);
        score += (long) ancillaryShareCharterDiversionCaseRadarRes;
        String classifyCharterDiversionCaseTowMemberRes = VTSCharterDiversionCasePolicy.classifyCharterDiversionCaseTowMember(1927L, 2784L, false);
        notes = notes + ("|" + classifyCharterDiversionCaseTowMemberRes);
        long tallyCharterDiversionCaseUpliftRatioRes = VTSCharterDiversionCase.tallyCharterDiversionCaseUpliftRatio(units * 2L + 1L);
        score += tallyCharterDiversionCaseUpliftRatioRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterDiversionCaseStandRes = VTSCharterDiversionCaseMapper.viewCharterDiversionCaseStand(units * 6L + 28L, units * 9L + 33L);
        notes = notes + (";" + viewCharterDiversionCaseStandRes);
        long longestStreakCharterDiversionCaseBagRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseBag(new ArrayList<>(List.of(42L, 81L, 47L)), 2285L);
        score += longestStreakCharterDiversionCaseBagRes;
        String checkCharterDiversionCaseSlotVerdictRes = VTSCharterDiversionCaseValidator.checkCharterDiversionCaseSlotVerdict(243L, 93L);
        notes = notes + (";" + checkCharterDiversionCaseSlotVerdictRes);
        String routeCharterDiversionCaseRerouteMemberRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseRerouteMember(569L, 1634L, false);
        notes = notes + (";" + routeCharterDiversionCaseRerouteMemberRes);
        long fairShareCharterDiversionCaseRes = VTSCharterDiversionCase.fairShareCharterDiversionCase(units * 6L + 7L, units * 1L + 12L);
        score += fairShareCharterDiversionCaseRes;
        boolean flagRepeatCharterDiversionCaseRes = VTSCharterDiversionCase.flagRepeatCharterDiversionCase(new ArrayList<>(List.of(units * 4L + 31L, units * 7L + 39L, units * 2L + 30L, units * 2L + 11L, units * 8L + 2L)), units * 2L + 16L, units * 5L + 11L);
        if (flagRepeatCharterDiversionCaseRes) score += 8L;
        double ancillaryShareCharterDiversionCaseSlotRes = VTSCharterDiversionCaseCalc.ancillaryShareCharterDiversionCaseSlot((double) units * 1.14 + 8.3, (double) units * 1.13 + 7.8);
        score += (long) ancillaryShareCharterDiversionCaseSlotRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterDiversionCaseStandRes = VTSCharterDiversionCaseJob.excessCharterDiversionCaseStand(new ArrayList<>(List.of(1L, 43L, 34L, 76L)), 2239L);
        score += excessCharterDiversionCaseStandRes;
        long decodeCharterDiversionCaseLoungeRes = VTSCharterDiversionCaseAdapter.decodeCharterDiversionCaseLounge("DISPATCH");
        score += decodeCharterDiversionCaseLoungeRes;
        String digestCharterDiversionCaseRadarRes = VTSCharterDiversionCaseMapper.digestCharterDiversionCaseRadar(units * 4L + 19L, units * 9L + 34L, units * 9L + 3L);
        notes = notes + (";" + digestCharterDiversionCaseRadarRes);
        String auditCharterDiversionCaseRes = VTSCharterDiversionCase.auditCharterDiversionCase(caseId + "-a", caseId + "-a", units * 6L + 5L, units * 9L + 38L);
        notes = notes + ("," + auditCharterDiversionCaseRes);
        long nextRunCharterDiversionCaseBeltRes = VTSCharterDiversionCaseSchedule.nextRunCharterDiversionCaseBelt(1754L);
        score += nextRunCharterDiversionCaseBeltRes;
        long discountCharterDiversionCaseRes = VTSCharterDiversionCase.discountCharterDiversionCase(559L, 503L, false);
        score += discountCharterDiversionCaseRes;
        String inspectCharterDiversionCaseBoardingNotesRes = VTSCharterDiversionCaseValidator.inspectCharterDiversionCaseBoardingNotes(units * 2L + 20L, units * 5L + 40L);
        notes = notes + ("," + inspectCharterDiversionCaseBoardingNotesRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterDiversionCasePaxRes = VTSCharterDiversionCasePolicy.gradeCharterDiversionCasePax(units * 5L + 33L, units * 1L + 4L, units * 1L + 27L);
        notes = notes + ("/" + gradeCharterDiversionCasePaxRes);
        String routeCharterDiversionCaseRerouteRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseReroute(1780L, 143L, 2414L);
        notes = notes + ("," + routeCharterDiversionCaseRerouteRes);
        long longestStreakCharterDiversionCaseBoardingRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseBoarding(new ArrayList<>(List.of(39L, 50L, 60L)), 2043L);
        score += longestStreakCharterDiversionCaseBoardingRes;
        long longestStreakCharterDiversionCaseFuelRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseFuel(new ArrayList<>(List.of(32L, 71L, 72L)), 1584L);
        score += longestStreakCharterDiversionCaseFuelRes;
        boolean isDueCharterDiversionCaseSlottingRes = VTSCharterDiversionCaseSchedule.isDueCharterDiversionCaseSlotting(2730L, 507L, 817L);
        if (isDueCharterDiversionCaseSlottingRes) score += 1L;
        long longestStreakCharterDiversionCaseLoungeRes = VTSCharterDiversionCaseJob.longestStreakCharterDiversionCaseLounge(new ArrayList<>(List.of(89L, 3L, 51L, 67L, 19L)), 2253L);
        score += longestStreakCharterDiversionCaseLoungeRes;
        long forecastCharterDiversionCaseRecentRes = VTSCharterDiversionCase.forecastCharterDiversionCaseRecent(new ArrayList<>(List.of(22L, 81L, 65L, 44L)));
        score += forecastCharterDiversionCaseRecentRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterDiversionCaseDispatchRes = VTSCharterDiversionCaseAuditHook.stampCharterDiversionCaseDispatch("ops", "batch", 1184L, 638L);
        notes = notes + ("|" + stampCharterDiversionCaseDispatchRes);
        long envelopeSumCharterDiversionCaseKioskRes = VTSCharterDiversionCaseAdapter.envelopeSumCharterDiversionCaseKiosk(new ArrayList<>(List.of(units * 5L + 15L, units * 4L + 9L, units * 8L + 5L)));
        score += envelopeSumCharterDiversionCaseKioskRes;
        String rateCharterDiversionCasePalletTreeRes = VTSCharterDiversionCasePolicy.rateCharterDiversionCasePalletTree(1268L, 728L, 1497L);
        notes = notes + ("|" + rateCharterDiversionCasePalletTreeRes);
        long apportionCharterDiversionCaseRes = VTSCharterDiversionCase.apportionCharterDiversionCase(354L, 142L, 1959L);
        score += apportionCharterDiversionCaseRes;
        String encodeCharterDiversionCasePaxRes = VTSCharterDiversionCaseAdapter.encodeCharterDiversionCasePax(units * 3L + 10L);
        notes = notes + ("/" + encodeCharterDiversionCasePaxRes);
        long screenCharterDiversionCaseStandMaskRes = VTSCharterDiversionCaseValidator.screenCharterDiversionCaseStandMask(units * 2L + 8L, units * 8L + 8L, units * 6L + 1L);
        score += screenCharterDiversionCaseStandMaskRes;
        String screenCharterDiversionCaseMealNotesRes = VTSCharterDiversionCaseValidator.screenCharterDiversionCaseMealNotes(2583L, 1182L);
        notes = notes + ("," + screenCharterDiversionCaseMealNotesRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterDiversionCase review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterDiversionCaseGateLadderRes = VTSCharterDiversionCasePolicy.routeCharterDiversionCaseGateLadder(units * 3L + 34L, units * 6L + 26L);
        notes = notes + ("," + routeCharterDiversionCaseGateLadderRes);
        String absorbCharterDiversionCaseMealStrictRes = VTSCharterDiversionCaseHandler.absorbCharterDiversionCaseMealStrict("recover", 215L, 45L);
        notes = notes + ("," + absorbCharterDiversionCaseMealStrictRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterDiversionCase(String caseId, long units) {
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
