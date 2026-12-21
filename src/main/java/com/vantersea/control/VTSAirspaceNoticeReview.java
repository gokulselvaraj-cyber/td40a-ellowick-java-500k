package com.vantersea.control;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one AirspaceNotice: runs every rule and layer of the entity in steps. */
public final class VTSAirspaceNoticeReview {
    private VTSAirspaceNoticeReview() {}

    // AirspaceNotice review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveAirspaceNoticePalletWeightRes = VTSAirspaceNoticeHandler.receiveAirspaceNoticePalletWeight("pallet", 520L, 2882L);
        score += receiveAirspaceNoticePalletWeightRes;
        long screenAirspaceNoticeStandErrorsRes = VTSAirspaceNoticeValidator.screenAirspaceNoticeStandErrors(units * 5L + 8L, units * 5L + 24L);
        score += screenAirspaceNoticeStandErrorsRes;
        String gradeAirspaceNoticeBeltRes = VTSAirspaceNoticePolicy.gradeAirspaceNoticeBelt(units * 8L + 15L, units * 9L + 39L, units * 8L + 37L);
        notes = notes + (";" + gradeAirspaceNoticeBeltRes);
        long validateAirspaceNoticeApronErrorsRes = VTSAirspaceNoticeValidator.validateAirspaceNoticeApronErrors(units * 7L + 4L, units * 2L + 4L);
        score += validateAirspaceNoticeApronErrorsRes;
        long prorateAirspaceNoticeDaysRes = VTSAirspaceNotice.prorateAirspaceNoticeDays(units * 3L + 20L, units * 5L + 12L, units * 7L + 8L);
        score += prorateAirspaceNoticeDaysRes;
        long missedRunsAirspaceNoticeTowRes = VTSAirspaceNoticeSchedule.missedRunsAirspaceNoticeTow(units * 3L + 21L, units * 9L + 22L);
        score += missedRunsAirspaceNoticeTowRes;
        long nextRunAirspaceNoticeDispatchRes = VTSAirspaceNoticeSchedule.nextRunAirspaceNoticeDispatch(1651L);
        score += nextRunAirspaceNoticeDispatchRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactAirspaceNoticeCouponAcceptsRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeCouponAccepts("slotting", units * 9L + 14L, units * 7L + 37L);
        if (reactAirspaceNoticeCouponAcceptsRes) score += 6L;
        long runningBalanceAirspaceNoticeHoldRes = VTSAirspaceNoticeJob.runningBalanceAirspaceNoticeHold(new ArrayList<>(List.of(9L, 83L, 47L)), 232L);
        score += runningBalanceAirspaceNoticeHoldRes;
        long excessAirspaceNoticeFuelRes = VTSAirspaceNoticeJob.excessAirspaceNoticeFuel(new ArrayList<>(List.of(80L, 32L, 55L, 64L)), 1489L);
        score += excessAirspaceNoticeFuelRes;
        long stepsPassedAirspaceNoticeRes = VTSAirspaceNotice.stepsPassedAirspaceNotice(1589L, new ArrayList<>(List.of(50L, 4L, 83L)));
        score += stepsPassedAirspaceNoticeRes;
        String stampAirspaceNoticeFareRes = VTSAirspaceNoticeAuditHook.stampAirspaceNoticeFare(caseId + "-a", caseId + "-a", units * 4L + 25L, units * 2L + 5L);
        notes = notes + ("," + stampAirspaceNoticeFareRes);
        boolean screenAirspaceNoticeFareRes = VTSAirspaceNoticeValidator.screenAirspaceNoticeFare(60L, 345L);
        if (screenAirspaceNoticeFareRes) score += 8L;
        String trailAirspaceNoticeDispatchRes = VTSAirspaceNoticeAuditHook.trailAirspaceNoticeDispatch("desk", "ops", 237L, 1030L);
        notes = notes + (";" + trailAirspaceNoticeDispatchRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctAirspaceNoticeRadarRes = VTSAirspaceNoticeCalc.loadFactorPctAirspaceNoticeRadar((double) units * 3.88 + 10.6, (double) units * 3.52 + 11.2);
        score += (long) loadFactorPctAirspaceNoticeRadarRes;
        String severityAirspaceNoticeLoungeRes = VTSAirspaceNoticeAuditHook.severityAirspaceNoticeLounge("desk", 2839L, 1337L);
        notes = notes + ("," + severityAirspaceNoticeLoungeRes);
        String stampAirspaceNoticeRes = VTSAirspaceNotice.stampAirspaceNotice(caseId + "-a", caseId + "-b", units * 4L + 16L, units * 6L + 7L);
        notes = notes + (";" + stampAirspaceNoticeRes);
        long nextRunAirspaceNoticeApronRes = VTSAirspaceNoticeSchedule.nextRunAirspaceNoticeApron(2953L);
        score += nextRunAirspaceNoticeApronRes;
        String labelAirspaceNoticeRadarRes = VTSAirspaceNoticeMapper.labelAirspaceNoticeRadar(units * 9L + 20L, units * 2L + 12L, "B2");
        notes = notes + ("," + labelAirspaceNoticeRadarRes);
        String trailAirspaceNoticeGateRes = VTSAirspaceNoticeAuditHook.trailAirspaceNoticeGate(caseId + "-c", caseId + "-a", units * 1L + 31L, units * 5L + 36L);
        notes = notes + (";" + trailAirspaceNoticeGateRes);
        String validateAirspaceNoticeHoldNotesRes = VTSAirspaceNoticeValidator.validateAirspaceNoticeHoldNotes(2593L, 2592L);
        notes = notes + ("|" + validateAirspaceNoticeHoldNotesRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotAirspaceNoticeSectorRes = VTSAirspaceNoticeMapper.snapshotAirspaceNoticeSector(units * 4L + 32L, "A1");
        notes = notes + (";" + snapshotAirspaceNoticeSectorRes);
        long cappedAverageAirspaceNoticeRes = VTSAirspaceNotice.cappedAverageAirspaceNotice(new ArrayList<>(List.of(72L, 45L, 15L)), new ArrayList<>(List.of(20L, 73L, 71L, 85L)));
        score += cappedAverageAirspaceNoticeRes;
        String validateAirspaceNoticeUpliftNotesRes = VTSAirspaceNoticeValidator.validateAirspaceNoticeUpliftNotes(406L, 320L);
        notes = notes + (";" + validateAirspaceNoticeUpliftNotesRes);
        long runningBalanceAirspaceNoticeRampRes = VTSAirspaceNoticeJob.runningBalanceAirspaceNoticeRamp(new ArrayList<>(List.of(17L, 69L, 61L, 75L, 42L)), 459L);
        score += runningBalanceAirspaceNoticeRampRes;
        boolean isEligibleAirspaceNoticeRes = VTSAirspaceNotice.isEligibleAirspaceNotice(units * 7L + 18L, units * 1L + 4L, units * 3L + 6L);
        if (isEligibleAirspaceNoticeRes) score += 2L;
        String judgeAirspaceNoticeDispatchTreeRes = VTSAirspaceNoticePolicy.judgeAirspaceNoticeDispatchTree(447L, 2626L, 1176L);
        notes = notes + (";" + judgeAirspaceNoticeDispatchTreeRes);
        double deiceFluidLitresAirspaceNoticeConnectRes = VTSAirspaceNoticeCalc.deiceFluidLitresAirspaceNoticeConnect((double) units * 0.7 + 19.4, (double) units * 0.65 + 1.2, (double) units * 2.88 + 9.0);
        score += (long) deiceFluidLitresAirspaceNoticeConnectRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisAirspaceNoticeRes = VTSAirspaceNotice.hysteresisAirspaceNotice(795L, "agent");
        notes = notes + ("/" + hysteresisAirspaceNoticeRes);
        long envelopeSumAirspaceNoticeMealRes = VTSAirspaceNoticeAdapter.envelopeSumAirspaceNoticeMeal(new ArrayList<>(List.of(units * 6L + 17L, units * 4L + 27L, units * 7L + 10L, units * 5L + 26L, units * 1L + 3L)));
        score += envelopeSumAirspaceNoticeMealRes;
        long approvalForAirspaceNoticeRes = VTSAirspaceNotice.approvalForAirspaceNotice(units * 5L + 11L, units * 8L + 15L);
        score += approvalForAirspaceNoticeRes;
        double loadFactorPctAirspaceNoticeLoadRes = VTSAirspaceNoticeCalc.loadFactorPctAirspaceNoticeLoad((double) units * 3.71 + 2.0, (double) units * 2.44 + 9.3);
        score += (long) loadFactorPctAirspaceNoticeLoadRes;
        long excessAirspaceNoticeBlockRes = VTSAirspaceNoticeJob.excessAirspaceNoticeBlock(new ArrayList<>(List.of(90L, 36L, 47L, 41L)), 2897L);
        score += excessAirspaceNoticeBlockRes;
        String snapshotAirspaceNoticeSectorBlockRes = VTSAirspaceNoticeMapper.snapshotAirspaceNoticeSectorBlock(units * 4L + 5L, "");
        notes = notes + ("/" + snapshotAirspaceNoticeSectorBlockRes);
        double takeoffMassKgAirspaceNoticePaxRes = VTSAirspaceNoticeCalc.takeoffMassKgAirspaceNoticePax((double) units * 3.05 + 5.5, (double) units * 0.93 + 7.0, (double) units * 1.54 + 6.7, (double) units * 0.66 + 16.3);
        score += (long) takeoffMassKgAirspaceNoticePaxRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyAirspaceNoticeLoadRes = VTSAirspaceNotice.classifyAirspaceNoticeLoad((double) units * 1.09 + 16.9, (double) units * 2.63 + 7.9, (double) units * 3.52 + 19.9);
        notes = notes + ("," + classifyAirspaceNoticeLoadRes);
        double delayCompensationAirspaceNoticeSlottingRes = VTSAirspaceNoticeCalc.delayCompensationAirspaceNoticeSlotting((double) units * 3.6 + 19.3, (double) units * 0.95 + 27.0, (double) units * 2.86 + 23.0, (double) units * 3.2 + 3.9, (double) units * 1.65 + 20.6);
        score += (long) delayCompensationAirspaceNoticeSlottingRes;
        long windowAirspaceNoticeMeanRes = VTSAirspaceNotice.windowAirspaceNoticeMean(new ArrayList<>(List.of(72L, 59L, 55L, 70L)), 237L);
        score += windowAirspaceNoticeMeanRes;
        long collapseRepeatsAirspaceNoticeLoadRes = VTSAirspaceNoticeJob.collapseRepeatsAirspaceNoticeLoad(new ArrayList<>(List.of(units * 7L + 23L, units * 6L + 4L, units * 4L + 13L)));
        score += collapseRepeatsAirspaceNoticeLoadRes;
        String routeAirspaceNoticeGateMemberRes = VTSAirspaceNoticePolicy.routeAirspaceNoticeGateMember(units * 4L + 38L, units * 5L + 39L, (units % 2L) == 0L);
        notes = notes + ("/" + routeAirspaceNoticeGateMemberRes);
        String decideAirspaceNoticeHangarMemberRes = VTSAirspaceNoticePolicy.decideAirspaceNoticeHangarMember(units * 6L + 17L, units * 7L + 13L, (units % 2L) == 1L);
        notes = notes + ("|" + decideAirspaceNoticeHangarMemberRes);
        String digestAirspaceNoticeMileageRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeMileage("B2", units * 1L + 8L, units * 4L + 25L);
        notes = notes + ("," + digestAirspaceNoticeMileageRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfAirspaceNoticeMealRes = VTSAirspaceNoticeJob.spreadOfAirspaceNoticeMeal(new ArrayList<>(List.of(units * 1L + 14L, units * 3L + 16L, units * 4L + 23L, units * 6L + 11L)));
        score += spreadOfAirspaceNoticeMealRes;
        String slotForAirspaceNoticeRes = VTSAirspaceNotice.slotForAirspaceNotice(1120L, 5L);
        notes = notes + ("|" + slotForAirspaceNoticeRes);
        long missedRunsAirspaceNoticeRampRes = VTSAirspaceNoticeSchedule.missedRunsAirspaceNoticeRamp(318L, 103L);
        score += missedRunsAirspaceNoticeRampRes;
        String judgeAirspaceNoticeTaxiTreeRes = VTSAirspaceNoticePolicy.judgeAirspaceNoticeTaxiTree(2845L, 1367L, 1312L);
        notes = notes + ("/" + judgeAirspaceNoticeTaxiTreeRes);
        boolean isDueAirspaceNoticeWeatherRes = VTSAirspaceNoticeSchedule.isDueAirspaceNoticeWeather(2403L, 157L, 1842L);
        if (isDueAirspaceNoticeWeatherRes) score += 4L;
        long nearestAirspaceNoticePointRes = VTSAirspaceNotice.nearestAirspaceNoticePoint(1732L, new ArrayList<>(List.of(23L, 71L, 13L, 3L, 20L)));
        score += nearestAirspaceNoticePointRes;
        long inspectAirspaceNoticeSlotMaskRes = VTSAirspaceNoticeValidator.inspectAirspaceNoticeSlotMask(2313L, 2305L);
        score += inspectAirspaceNoticeSlotMaskRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampAirspaceNoticeLoungeRes = VTSAirspaceNoticeAuditHook.stampAirspaceNoticeLounge("desk", "desk", 2399L, 395L);
        notes = notes + (";" + stampAirspaceNoticeLoungeRes);
        long splitAirspaceNoticeCreditRes = VTSAirspaceNotice.splitAirspaceNoticeCredit(units * 7L + 20L, units * 1L + 37L, units * 6L + 26L);
        score += splitAirspaceNoticeCreditRes;
        long headroomAirspaceNoticeRes = VTSAirspaceNotice.headroomAirspaceNotice(units * 5L + 5L, units * 2L + 35L);
        score += headroomAirspaceNoticeRes;
        String decideAirspaceNoticeRadarRes = VTSAirspaceNoticePolicy.decideAirspaceNoticeRadar(units * 7L + 33L, units * 8L + 33L, units * 6L + 32L);
        notes = notes + ("/" + decideAirspaceNoticeRadarRes);
        boolean isDuplicateAirspaceNoticeRes = VTSAirspaceNotice.isDuplicateAirspaceNotice(new ArrayList<>(List.of(units * 7L + 15L, units * 6L + 7L, units * 4L + 31L)), units * 9L + 3L, units * 9L + 35L);
        if (isDuplicateAirspaceNoticeRes) score += 6L;
        String viewAirspaceNoticeHoldRes = VTSAirspaceNoticeMapper.viewAirspaceNoticeHold(units * 4L + 29L, units * 7L + 13L);
        notes = notes + (";" + viewAirspaceNoticeHoldRes);
        String negotiateAirspaceNoticeStandRes = VTSAirspaceNoticeAdapter.negotiateAirspaceNoticeStand(594L, "CONNECT");
        notes = notes + ("," + negotiateAirspaceNoticeStandRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareAirspaceNoticeDispatchRes = VTSAirspaceNoticeCalc.ancillaryShareAirspaceNoticeDispatch((double) units * 2.36 + 3.0, (double) units * 2.28 + 13.0);
        score += (long) ancillaryShareAirspaceNoticeDispatchRes;
        String gradeAirspaceNoticeBoardingLadderRes = VTSAirspaceNoticePolicy.gradeAirspaceNoticeBoardingLadder(1351L, 2334L);
        notes = notes + ("|" + gradeAirspaceNoticeBoardingLadderRes);
        long batchCountAirspaceNoticeWeatherRes = VTSAirspaceNoticeJob.batchCountAirspaceNoticeWeather(new ArrayList<>(List.of(28L, 45L, 71L, 59L)), 2554L);
        score += batchCountAirspaceNoticeWeatherRes;
        long bandIndexAirspaceNoticeRes = VTSAirspaceNotice.bandIndexAirspaceNotice(units * 7L + 9L, new ArrayList<>(List.of(units * 3L + 36L, units * 4L + 13L, units * 2L + 18L)));
        score += bandIndexAirspaceNoticeRes;
        long envelopeSumAirspaceNoticeTaxiRes = VTSAirspaceNoticeAdapter.envelopeSumAirspaceNoticeTaxi(new ArrayList<>(List.of(units * 3L + 22L, units * 8L + 33L, units * 9L + 18L)));
        score += envelopeSumAirspaceNoticeTaxiRes;
        String viewAirspaceNoticeWeatherRes = VTSAirspaceNoticeMapper.viewAirspaceNoticeWeather("B2", units * 5L + 38L, units * 1L + 40L);
        notes = notes + ("," + viewAirspaceNoticeWeatherRes);
        String judgeAirspaceNoticeBagRes = VTSAirspaceNoticePolicy.judgeAirspaceNoticeBag(units * 1L + 31L, units * 8L + 12L, units * 5L + 1L);
        notes = notes + (";" + judgeAirspaceNoticeBagRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestAirspaceNoticeConnectRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeConnect(units * 6L + 20L, "");
        notes = notes + ("/" + digestAirspaceNoticeConnectRes);
        boolean canProcessAirspaceNoticeRes = VTSAirspaceNotice.canProcessAirspaceNotice(units * 9L + 40L, units * 5L + 6L, units * 1L + 35L);
        if (canProcessAirspaceNoticeRes) score += 6L;
        List<Long> tallyBandsAirspaceNoticeSectorRes = VTSAirspaceNoticeJob.tallyBandsAirspaceNoticeSector(new ArrayList<>(List.of(units * 1L + 26L, units * 2L + 35L, units * 6L + 8L, units * 6L + 36L, units * 8L + 40L)));
        score += tallyBandsAirspaceNoticeSectorRes.size();
        long roundedPriceAirspaceNoticeRes = VTSAirspaceNotice.roundedPriceAirspaceNotice(432L, 2707L, false);
        score += roundedPriceAirspaceNoticeRes;
        String windowNowAirspaceNoticePalletRes = VTSAirspaceNoticeSchedule.windowNowAirspaceNoticePallet(units * 6L + 26L, units * 2L + 19L);
        notes = notes + (";" + windowNowAirspaceNoticePalletRes);
        String decideAirspaceNoticePaxTreeRes = VTSAirspaceNoticePolicy.decideAirspaceNoticePaxTree(units * 2L + 24L, units * 8L + 39L, units * 4L + 6L);
        notes = notes + (";" + decideAirspaceNoticePaxTreeRes);
        double ancillaryShareAirspaceNoticeTowRes = VTSAirspaceNoticeCalc.ancillaryShareAirspaceNoticeTow((double) units * 2.95 + 11.3, (double) units * 0.94 + 17.8);
        score += (long) ancillaryShareAirspaceNoticeTowRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeAirspaceNoticePaxRes = VTSAirspaceNoticeAdapter.encodeAirspaceNoticePax(2683L);
        notes = notes + ("," + encodeAirspaceNoticePaxRes);
        long netDifferenceAirspaceNoticeRes = VTSAirspaceNotice.netDifferenceAirspaceNotice(new ArrayList<>(List.of(14L, 7L, 68L, 84L)), new ArrayList<>(List.of(59L, 82L, 46L)), 2968L);
        score += netDifferenceAirspaceNoticeRes;
        List<Long> chunkByLoadAirspaceNoticeStandRes = VTSAirspaceNoticeJob.chunkByLoadAirspaceNoticeStand(new ArrayList<>(List.of(units * 7L + 28L, units * 4L + 5L, units * 3L + 31L, units * 8L + 3L, units * 4L + 18L)), units * 2L + 12L);
        score += chunkByLoadAirspaceNoticeStandRes.size();
        long excessAirspaceNoticeBeltRes = VTSAirspaceNoticeJob.excessAirspaceNoticeBelt(new ArrayList<>(List.of(units * 5L + 37L, units * 7L + 26L, units * 2L + 15L, units * 3L + 25L)), units * 5L + 14L);
        score += excessAirspaceNoticeBeltRes;
        long sampledSumAirspaceNoticeApronRes = VTSAirspaceNoticeJob.sampledSumAirspaceNoticeApron(new ArrayList<>(List.of(units * 2L + 9L, units * 6L + 24L, units * 4L + 38L, units * 6L + 16L)));
        score += sampledSumAirspaceNoticeApronRes;
        String digestAirspaceNoticeBlockRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeBlock("B2", units * 4L + 33L, units * 1L + 2L);
        notes = notes + ("|" + digestAirspaceNoticeBlockRes);
        String gradeAirspaceNoticeSectorLadderRes = VTSAirspaceNoticePolicy.gradeAirspaceNoticeSectorLadder(units * 8L + 16L, units * 5L + 18L);
        notes = notes + ("/" + gradeAirspaceNoticeSectorLadderRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileAirspaceNoticeRes = VTSAirspaceNotice.reconcileAirspaceNotice(new ArrayList<>(List.of(70L, 49L, 6L)), new ArrayList<>(List.of(29L, 57L, 80L, 53L)), 79L);
        score += reconcileAirspaceNoticeRes;
        boolean vetAirspaceNoticeCouponOkRes = VTSAirspaceNoticeValidator.vetAirspaceNoticeCouponOk(2767L, 2618L);
        if (vetAirspaceNoticeCouponOkRes) score += 5L;
        long longestStreakAirspaceNoticeCargoRes = VTSAirspaceNoticeJob.longestStreakAirspaceNoticeCargo(new ArrayList<>(List.of(units * 3L + 24L, units * 7L + 28L, units * 5L + 15L)), units * 4L + 34L);
        score += longestStreakAirspaceNoticeCargoRes;
        long reactAirspaceNoticePaxWeightRes = VTSAirspaceNoticeHandler.reactAirspaceNoticePaxWeight("apply", units * 1L + 25L, units * 9L + 19L);
        score += reactAirspaceNoticePaxWeightRes;
        long runningBalanceAirspaceNoticeUpgradeRes = VTSAirspaceNoticeJob.runningBalanceAirspaceNoticeUpgrade(new ArrayList<>(List.of(89L, 70L, 32L, 39L, 76L)), 2745L);
        score += runningBalanceAirspaceNoticeUpgradeRes;
        long locateAirspaceNoticeTwinRes = VTSAirspaceNotice.locateAirspaceNoticeTwin(new ArrayList<>(List.of(31L, 51L, 66L)), 1949L, 903L);
        score += locateAirspaceNoticeTwinRes;
        double turnBufferMinAirspaceNoticeRadarRes = VTSAirspaceNoticeCalc.turnBufferMinAirspaceNoticeRadar((double) units * 2.59 + 22.9, (double) units * 0.73 + 17.9, (double) units * 2.15 + 27.3, (double) units * 0.9 + 28.1);
        score += (long) turnBufferMinAirspaceNoticeRadarRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsAirspaceNoticeMileageRes = VTSAirspaceNoticeJob.collapseRepeatsAirspaceNoticeMileage(new ArrayList<>(List.of(units * 6L + 9L, units * 6L + 20L, units * 8L + 11L, units * 2L + 28L)));
        score += collapseRepeatsAirspaceNoticeMileageRes;
        String encodeAirspaceNoticeLoungeRes = VTSAirspaceNoticeAdapter.encodeAirspaceNoticeLounge(units * 2L + 14L);
        notes = notes + (";" + encodeAirspaceNoticeLoungeRes);
        long decodeAirspaceNoticeLoadRes = VTSAirspaceNoticeAdapter.decodeAirspaceNoticeLoad("UPGRADE");
        score += decodeAirspaceNoticeLoadRes;
        double tripFuelKgAirspaceNoticeLoadRes = VTSAirspaceNoticeCalc.tripFuelKgAirspaceNoticeLoad((double) units * 0.72 + 4.4, (double) units * 0.5 + 3.1, (double) units * 1.95 + 17.7, (double) units * 3.27 + 7.6);
        score += (long) tripFuelKgAirspaceNoticeLoadRes;
        String rateAirspaceNoticeLoadRes = VTSAirspaceNoticePolicy.rateAirspaceNoticeLoad(1274L, 1515L, 546L);
        notes = notes + ("," + rateAirspaceNoticeLoadRes);
        long receiveAirspaceNoticeSectorAmountRes = VTSAirspaceNoticeHandler.receiveAirspaceNoticeSectorAmount("mileage", 2055L, 100L);
        score += receiveAirspaceNoticeSectorAmountRes;
        long runningBalanceAirspaceNoticePushbackRes = VTSAirspaceNoticeJob.runningBalanceAirspaceNoticePushback(new ArrayList<>(List.of(78L, 4L, 32L, 66L)), 1137L);
        score += runningBalanceAirspaceNoticePushbackRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleAirspaceNoticeCabinAcceptsRes = VTSAirspaceNoticeHandler.handleAirspaceNoticeCabinAccepts("cabin", 429L, 1499L);
        if (handleAirspaceNoticeCabinAcceptsRes) score += 1L;
        String judgeAirspaceNoticeCabinScoreRes = VTSAirspaceNoticePolicy.judgeAirspaceNoticeCabinScore(2105L, 231L, 424L);
        notes = notes + ("|" + judgeAirspaceNoticeCabinScoreRes);
        String checkAirspaceNoticeTaxiNotesRes = VTSAirspaceNoticeValidator.checkAirspaceNoticeTaxiNotes(units * 7L + 19L, units * 2L + 29L);
        notes = notes + ("/" + checkAirspaceNoticeTaxiNotesRes);
        boolean flagRepeatAirspaceNoticeRes = VTSAirspaceNotice.flagRepeatAirspaceNotice(new ArrayList<>(List.of(units * 7L + 30L, units * 7L + 36L, units * 8L + 7L, units * 2L + 10L, units * 4L + 25L)), units * 7L + 23L, units * 1L + 3L);
        if (flagRepeatAirspaceNoticeRes) score += 4L;
        double reserveFuelKgAirspaceNoticeCabinRes = VTSAirspaceNoticeCalc.reserveFuelKgAirspaceNoticeCabin((double) units * 0.82 + 5.0, (double) units * 3.08 + 11.9, (double) units * 3.28 + 18.9);
        score += (long) reserveFuelKgAirspaceNoticeCabinRes;
        String exportAirspaceNoticeFuelRes = VTSAirspaceNoticeMapper.exportAirspaceNoticeFuel(units * 8L + 19L, units * 4L + 23L);
        notes = notes + ("," + exportAirspaceNoticeFuelRes);
        boolean handleAirspaceNoticeBagAcceptsRes = VTSAirspaceNoticeHandler.handleAirspaceNoticeBagAccepts("apply", 195L, 1656L);
        if (handleAirspaceNoticeBagAcceptsRes) score += 1L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinAirspaceNoticeLoungeRes = VTSAirspaceNoticeCalc.turnBufferMinAirspaceNoticeLounge((double) units * 3.2 + 5.0, (double) units * 2.93 + 1.3, (double) units * 3.37 + 9.9, (double) units * 2.26 + 14.6);
        score += (long) turnBufferMinAirspaceNoticeLoungeRes;
        String digestAirspaceNoticeHoldRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeHold(units * 7L + 19L, units * 3L + 17L, "B2");
        notes = notes + ("|" + digestAirspaceNoticeHoldRes);
        long inspectAirspaceNoticeMileageMaskRes = VTSAirspaceNoticeValidator.inspectAirspaceNoticeMileageMask(units * 5L + 19L, units * 5L + 12L);
        score += inspectAirspaceNoticeMileageMaskRes;
        String gaugeAirspaceNoticeFillRes = VTSAirspaceNotice.gaugeAirspaceNoticeFill(units * 6L + 33L, units * 6L + 16L);
        notes = notes + ("/" + gaugeAirspaceNoticeFillRes);
        String rateAirspaceNoticeLoungeTreeRes = VTSAirspaceNoticePolicy.rateAirspaceNoticeLoungeTree(1379L, 1375L, 716L);
        notes = notes + ("|" + rateAirspaceNoticeLoungeTreeRes);
        long nextRunAirspaceNoticeMileageRes = VTSAirspaceNoticeSchedule.nextRunAirspaceNoticeMileage(1782L);
        score += nextRunAirspaceNoticeMileageRes;
        long missedRunsAirspaceNoticeApronRes = VTSAirspaceNoticeSchedule.missedRunsAirspaceNoticeApron(2546L, 2713L);
        score += missedRunsAirspaceNoticeApronRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleAirspaceNoticeLoadAcceptsRes = VTSAirspaceNoticeHandler.handleAirspaceNoticeLoadAccepts("unknown", units * 7L + 18L, units * 3L + 6L);
        if (handleAirspaceNoticeLoadAcceptsRes) score += 2L;
        double delayCompensationAirspaceNoticeWeatherRes = VTSAirspaceNoticeCalc.delayCompensationAirspaceNoticeWeather((double) units * 1.84 + 23.9, (double) units * 0.58 + 9.5, (double) units * 3.76 + 20.1, (double) units * 2.15 + 15.1, (double) units * 1.46 + 12.4);
        score += (long) delayCompensationAirspaceNoticeWeatherRes;
        double turnBufferMinAirspaceNoticeTaxiRes = VTSAirspaceNoticeCalc.turnBufferMinAirspaceNoticeTaxi((double) units * 1.1 + 11.0, (double) units * 1.26 + 22.5, (double) units * 2.49 + 22.9, (double) units * 1.79 + 16.1);
        score += (long) turnBufferMinAirspaceNoticeTaxiRes;
        long unmatchedAirspaceNoticeRes = VTSAirspaceNotice.unmatchedAirspaceNotice(new ArrayList<>(List.of(16L, 11L, 73L, 45L)), new ArrayList<>(List.of(85L, 67L, 81L)), 1146L);
        score += unmatchedAirspaceNoticeRes;
        double delayCompensationAirspaceNoticeCabinRes = VTSAirspaceNoticeCalc.delayCompensationAirspaceNoticeCabin((double) units * 3.04 + 16.2, (double) units * 3.15 + 20.7, (double) units * 3.13 + 12.1, (double) units * 2.61 + 19.9, (double) units * 1.96 + 24.2);
        score += (long) delayCompensationAirspaceNoticeCabinRes;
        String checkAirspaceNoticeRadarNotesRes = VTSAirspaceNoticeValidator.checkAirspaceNoticeRadarNotes(units * 8L + 26L, units * 9L + 15L);
        notes = notes + ("|" + checkAirspaceNoticeRadarNotesRes);
        String routeAirspaceNoticeGateLadderRes = VTSAirspaceNoticePolicy.routeAirspaceNoticeGateLadder(2441L, 980L);
        notes = notes + ("," + routeAirspaceNoticeGateLadderRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumAirspaceNoticeTurnRes = VTSAirspaceNoticeAdapter.envelopeSumAirspaceNoticeTurn(new ArrayList<>(List.of(units * 3L + 7L, units * 7L + 32L, units * 2L + 12L, units * 2L + 40L, units * 6L + 38L)));
        score += envelopeSumAirspaceNoticeTurnRes;
        long tallyAirspaceNoticeFuelWeightRes = VTSAirspaceNotice.tallyAirspaceNoticeFuelWeight(units * 3L + 36L);
        score += tallyAirspaceNoticeFuelWeightRes;
        String calendarAirspaceNoticeRes = VTSAirspaceNotice.calendarAirspaceNotice(1233L, 6L);
        notes = notes + ("|" + calendarAirspaceNoticeRes);
        String wrapAirspaceNoticeFuelRes = VTSAirspaceNoticeAdapter.wrapAirspaceNoticeFuel("REROUTE", units * 3L + 31L);
        notes = notes + ("," + wrapAirspaceNoticeFuelRes);
        String encodeAirspaceNoticeMileageRes = VTSAirspaceNoticeAdapter.encodeAirspaceNoticeMileage(units * 6L + 11L);
        notes = notes + ("/" + encodeAirspaceNoticeMileageRes);
        double yieldPerMileAirspaceNoticeKioskRes = VTSAirspaceNoticeCalc.yieldPerMileAirspaceNoticeKiosk((double) units * 1.43 + 22.8, (double) units * 3.07 + 11.4);
        score += (long) yieldPerMileAirspaceNoticeKioskRes;
        String stampAirspaceNoticeLoadRes = VTSAirspaceNoticeAuditHook.stampAirspaceNoticeLoad(caseId + "-d", caseId + "-b", units * 6L + 39L, units * 7L + 30L);
        notes = notes + ("/" + stampAirspaceNoticeLoadRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsAirspaceNoticeCrewRes = VTSAirspaceNoticeJob.collapseRepeatsAirspaceNoticeCrew(new ArrayList<>(List.of(units * 6L + 32L, units * 2L + 35L, units * 8L + 32L)));
        score += collapseRepeatsAirspaceNoticeCrewRes;
        String negotiateAirspaceNoticeSlottingRes = VTSAirspaceNoticeAdapter.negotiateAirspaceNoticeSlotting(1334L, "PALLET");
        notes = notes + ("/" + negotiateAirspaceNoticeSlottingRes);
        String windowNowAirspaceNoticeSectorRes = VTSAirspaceNoticeSchedule.windowNowAirspaceNoticeSector(931L, 2640L);
        notes = notes + (";" + windowNowAirspaceNoticeSectorRes);
        long longestStreakAirspaceNoticeHoldRes = VTSAirspaceNoticeJob.longestStreakAirspaceNoticeHold(new ArrayList<>(List.of(28L, 58L, 16L, 12L, 70L)), 2934L);
        score += longestStreakAirspaceNoticeHoldRes;
        String windowForAirspaceNoticeRes = VTSAirspaceNotice.windowForAirspaceNotice(1371L, 3L);
        notes = notes + ("/" + windowForAirspaceNoticeRes);
        double takeoffMassKgAirspaceNoticeGateRes = VTSAirspaceNoticeCalc.takeoffMassKgAirspaceNoticeGate((double) units * 2.66 + 17.5, (double) units * 2.44 + 15.6, (double) units * 1.43 + 8.6, (double) units * 2.38 + 16.0);
        score += (long) takeoffMassKgAirspaceNoticeGateRes;
        long sampledSumAirspaceNoticeApronDispatchRes = VTSAirspaceNoticeJob.sampledSumAirspaceNoticeApronDispatch(new ArrayList<>(List.of(units * 7L + 39L, units * 9L + 13L, units * 5L + 15L, units * 3L + 29L, units * 7L + 35L)));
        score += sampledSumAirspaceNoticeApronDispatchRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkAirspaceNoticeMealErrorsRes = VTSAirspaceNoticeValidator.checkAirspaceNoticeMealErrors(1851L, 855L);
        score += checkAirspaceNoticeMealErrorsRes;
        long handleAirspaceNoticeLoungeWeightRes = VTSAirspaceNoticeHandler.handleAirspaceNoticeLoungeWeight("ignore", units * 5L + 36L, units * 5L + 8L);
        score += handleAirspaceNoticeLoungeWeightRes;
        long checkDigitAirspaceNoticeRes = VTSAirspaceNotice.checkDigitAirspaceNotice(949L);
        score += checkDigitAirspaceNoticeRes;
        String trailAirspaceNoticeHangarRes = VTSAirspaceNoticeAuditHook.trailAirspaceNoticeHangar("desk", "agent", 94L, 587L);
        notes = notes + (";" + trailAirspaceNoticeHangarRes);
        String reactAirspaceNoticeUpliftRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeUplift("unknown", 1095L);
        notes = notes + ("/" + reactAirspaceNoticeUpliftRes);
        long decodeAirspaceNoticeSlotLoadRes = VTSAirspaceNoticeAdapter.decodeAirspaceNoticeSlotLoad("BELT");
        score += decodeAirspaceNoticeSlotLoadRes;
        boolean validateAirspaceNoticeUpgradeRes = VTSAirspaceNoticeValidator.validateAirspaceNoticeUpgrade(22L, 1344L);
        if (validateAirspaceNoticeUpgradeRes) score += 9L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateAirspaceNoticeTowScoreRes = VTSAirspaceNoticePolicy.rateAirspaceNoticeTowScore(170L, 114L, 1197L);
        notes = notes + ("," + rateAirspaceNoticeTowScoreRes);
        String vetAirspaceNoticeMileageNotesRes = VTSAirspaceNoticeValidator.vetAirspaceNoticeMileageNotes(2583L, 294L);
        notes = notes + (";" + vetAirspaceNoticeMileageNotesRes);
        double ancillaryShareAirspaceNoticeSlottingRes = VTSAirspaceNoticeCalc.ancillaryShareAirspaceNoticeSlotting((double) units * 0.79 + 7.1, (double) units * 2.54 + 10.0);
        score += (long) ancillaryShareAirspaceNoticeSlottingRes;
        long countSwitchesAirspaceNoticeRes = VTSAirspaceNotice.countSwitchesAirspaceNotice(new ArrayList<>(List.of(units * 7L + 34L, units * 3L + 4L, units * 7L + 16L, units * 5L + 27L, units * 4L + 4L)));
        score += countSwitchesAirspaceNoticeRes;
        String checkpointAirspaceNoticeCabinRes = VTSAirspaceNoticeAuditHook.checkpointAirspaceNoticeCabin("ops", 833L);
        notes = notes + ("," + checkpointAirspaceNoticeCabinRes);
        String digestAirspaceNoticeTurnRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeTurn("B2", units * 9L + 21L, units * 9L + 29L);
        notes = notes + ("," + digestAirspaceNoticeTurnRes);
        long bestOfferAirspaceNoticeRes = VTSAirspaceNotice.bestOfferAirspaceNotice(units * 1L + 25L, units * 8L + 29L, (units % 2L) == 1L);
        score += bestOfferAirspaceNoticeRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenAirspaceNoticeGalleyErrorsRes = VTSAirspaceNoticeValidator.screenAirspaceNoticeGalleyErrors(units * 9L + 29L, units * 1L + 17L);
        score += screenAirspaceNoticeGalleyErrorsRes;
        String windowNowAirspaceNoticeCouponRes = VTSAirspaceNoticeSchedule.windowNowAirspaceNoticeCoupon(units * 2L + 27L, units * 8L + 39L);
        notes = notes + ("|" + windowNowAirspaceNoticeCouponRes);
        long collapseRepeatsAirspaceNoticeStandRes = VTSAirspaceNoticeJob.collapseRepeatsAirspaceNoticeStand(new ArrayList<>(List.of(units * 2L + 28L, units * 6L + 1L, units * 1L + 37L, units * 6L + 29L, units * 9L + 19L)));
        score += collapseRepeatsAirspaceNoticeStandRes;
        long averageAirspaceNoticeWeightedRes = VTSAirspaceNotice.averageAirspaceNoticeWeighted(new ArrayList<>(List.of(4L, 50L, 15L)), new ArrayList<>(List.of(58L, 59L, 42L, 14L, 73L)));
        score += averageAirspaceNoticeWeightedRes;
        long nextOpenDayAirspaceNoticeRadarRes = VTSAirspaceNoticeSchedule.nextOpenDayAirspaceNoticeRadar(604L, new ArrayList<>(List.of(66L, 36L, 87L, 81L, 3L)));
        score += nextOpenDayAirspaceNoticeRadarRes;
        boolean isDueAirspaceNoticeApronRes = VTSAirspaceNoticeSchedule.isDueAirspaceNoticeApron(units * 8L + 25L, units * 7L + 13L, units * 5L + 38L);
        if (isDueAirspaceNoticeApronRes) score += 6L;
        String auditAirspaceNoticeRes = VTSAirspaceNotice.auditAirspaceNotice("ops", "batch", 2927L, 697L);
        notes = notes + ("," + auditAirspaceNoticeRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateAirspaceNoticeRes = VTSAirspaceNotice.settledStateAirspaceNotice(new ArrayList<>(List.of(units * 9L + 24L, units * 3L + 9L, units * 4L + 38L, units * 2L + 27L)));
        notes = notes + ("," + settledStateAirspaceNoticeRes);
        long delayAirspaceNoticeRetryRes = VTSAirspaceNotice.delayAirspaceNoticeRetry(2071L, 1964L, 2803L);
        score += delayAirspaceNoticeRetryRes;
        String screenAirspaceNoticeTaxiNotesRes = VTSAirspaceNoticeValidator.screenAirspaceNoticeTaxiNotes(units * 3L + 20L, units * 4L + 5L);
        notes = notes + ("|" + screenAirspaceNoticeTaxiNotesRes);
        String classifyAirspaceNoticePalletRes = VTSAirspaceNoticePolicy.classifyAirspaceNoticePallet(72L, 1483L, 2755L);
        notes = notes + ("," + classifyAirspaceNoticePalletRes);
        long excessAirspaceNoticePushbackRes = VTSAirspaceNoticeJob.excessAirspaceNoticePushback(new ArrayList<>(List.of(units * 8L + 7L, units * 8L + 20L, units * 4L + 38L, units * 7L + 29L, units * 8L + 4L)), units * 6L + 19L);
        score += excessAirspaceNoticePushbackRes;
        boolean reactAirspaceNoticeSectorAcceptsRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeSectorAccepts("ignore", 2316L, 2650L);
        if (reactAirspaceNoticeSectorAcceptsRes) score += 3L;
        long decodeAirspaceNoticeSlotRes = VTSAirspaceNoticeAdapter.decodeAirspaceNoticeSlot("UPGRADE");
        score += decodeAirspaceNoticeSlotRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactAirspaceNoticeManifestStrictRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeManifestStrict("pax", 1374L, 12L);
        notes = notes + ("/" + reactAirspaceNoticeManifestStrictRes);
        String handleAirspaceNoticePushbackStrictRes = VTSAirspaceNoticeHandler.handleAirspaceNoticePushbackStrict("connect", 2974L, 51L);
        notes = notes + (";" + handleAirspaceNoticePushbackStrictRes);
        long weighAirspaceNoticePriorityRes = VTSAirspaceNotice.weighAirspaceNoticePriority(units * 6L + 28L, units * 4L + 16L, units * 9L + 17L, (units % 2L) == 0L);
        score += weighAirspaceNoticePriorityRes;
        long discountAirspaceNoticeRes = VTSAirspaceNotice.discountAirspaceNotice(1791L, 2845L, false);
        score += discountAirspaceNoticeRes;
        long penaltyAirspaceNoticeDelayRes = VTSAirspaceNotice.penaltyAirspaceNoticeDelay(units * 7L + 32L, units * 9L + 36L);
        score += penaltyAirspaceNoticeDelayRes;
        boolean inspectAirspaceNoticeMileageOkRes = VTSAirspaceNoticeValidator.inspectAirspaceNoticeMileageOk(units * 9L + 33L, units * 9L + 18L);
        if (inspectAirspaceNoticeMileageOkRes) score += 1L;
        long excessAirspaceNoticeSlotRes = VTSAirspaceNoticeJob.excessAirspaceNoticeSlot(new ArrayList<>(List.of(42L, 22L, 4L)), 2543L);
        score += excessAirspaceNoticeSlotRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumAirspaceNoticePushbackRes = VTSAirspaceNoticeAdapter.envelopeSumAirspaceNoticePushback(new ArrayList<>(List.of(units * 7L + 40L, units * 4L + 7L, units * 1L + 32L)));
        score += envelopeSumAirspaceNoticePushbackRes;
        long longestStreakAirspaceNoticeStandRes = VTSAirspaceNoticeJob.longestStreakAirspaceNoticeStand(new ArrayList<>(List.of(48L, 30L, 42L, 45L)), 582L);
        score += longestStreakAirspaceNoticeStandRes;
        long smoothAirspaceNoticeDemandRes = VTSAirspaceNotice.smoothAirspaceNoticeDemand(new ArrayList<>(List.of(84L, 18L, 57L, 67L)));
        score += smoothAirspaceNoticeDemandRes;
        String reactAirspaceNoticeStandRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeStand("unknown", units * 3L + 39L);
        notes = notes + ("|" + reactAirspaceNoticeStandRes);
        String gradeAirspaceNoticeSlotLadderRes = VTSAirspaceNoticePolicy.gradeAirspaceNoticeSlotLadder(1313L, 2583L);
        notes = notes + (";" + gradeAirspaceNoticeSlotLadderRes);
        long parityAirspaceNoticeRes = VTSAirspaceNotice.parityAirspaceNotice(2289L);
        score += parityAirspaceNoticeRes;
        long reactAirspaceNoticeApronAmountRes = VTSAirspaceNoticeHandler.reactAirspaceNoticeApronAmount("unknown", 2424L, 2144L);
        score += reactAirspaceNoticeApronAmountRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // AirspaceNotice review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumAirspaceNoticeCabinRes = VTSAirspaceNoticeAdapter.envelopeSumAirspaceNoticeCabin(new ArrayList<>(List.of(units * 1L + 5L, units * 5L + 37L, units * 8L + 34L)));
        score += envelopeSumAirspaceNoticeCabinRes;
        String digestAirspaceNoticeSlottingRes = VTSAirspaceNoticeMapper.digestAirspaceNoticeSlotting(units * 6L + 4L, "A1");
        notes = notes + ("|" + digestAirspaceNoticeSlottingRes);
        long fairShareAirspaceNoticeRes = VTSAirspaceNotice.fairShareAirspaceNotice(units * 9L + 18L, units * 2L + 33L);
        score += fairShareAirspaceNoticeRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewAirspaceNotice(String caseId, long units) {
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
