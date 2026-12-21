package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterMileageAccrual: runs every rule and layer of the entity in steps. */
public final class VTSCharterMileageAccrualReview {
    private VTSCharterMileageAccrualReview() {}

    // CharterMileageAccrual review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterMileageAccrualMealRes = VTSCharterMileageAccrualAdapter.decodeCharterMileageAccrualMeal("BOARDING");
        score += decodeCharterMileageAccrualMealRes;
        long steppedPenaltyCharterMileageAccrualRes = VTSCharterMileageAccrual.steppedPenaltyCharterMileageAccrual(units * 9L + 17L, units * 3L + 27L);
        score += steppedPenaltyCharterMileageAccrualRes;
        long bucketCharterMileageAccrualRes = VTSCharterMileageAccrual.bucketCharterMileageAccrual(units * 4L + 23L, units * 1L + 17L);
        score += bucketCharterMileageAccrualRes;
        double reserveFuelKgCharterMileageAccrualUpliftRes = VTSCharterMileageAccrualCalc.reserveFuelKgCharterMileageAccrualUplift((double) units * 1.51 + 2.3, (double) units * 2.96 + 28.5, (double) units * 3.18 + 7.3);
        score += (long) reserveFuelKgCharterMileageAccrualUpliftRes;
        String classifyCharterMileageAccrualCrewRes = VTSCharterMileageAccrualPolicy.classifyCharterMileageAccrualCrew(units * 2L + 27L, units * 1L + 24L, units * 6L + 32L);
        notes = notes + ("|" + classifyCharterMileageAccrualCrewRes);
        long collapseRepeatsCharterMileageAccrualRadarRes = VTSCharterMileageAccrualJob.collapseRepeatsCharterMileageAccrualRadar(new ArrayList<>(List.of(units * 8L + 37L, units * 6L + 16L, units * 8L + 29L)));
        score += collapseRepeatsCharterMileageAccrualRadarRes;
        long respondCharterMileageAccrualWeatherAmountRes = VTSCharterMileageAccrualHandler.respondCharterMileageAccrualWeatherAmount("gate", units * 2L + 12L, units * 9L + 5L);
        score += respondCharterMileageAccrualWeatherAmountRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterMileageAccrualMealRes = VTSCharterMileageAccrualJob.tallyBandsCharterMileageAccrualMeal(new ArrayList<>(List.of(units * 1L + 12L, units * 9L + 31L, units * 6L + 31L)));
        score += tallyBandsCharterMileageAccrualMealRes.size();
        String severityCharterMileageAccrualRerouteRes = VTSCharterMileageAccrualAuditHook.severityCharterMileageAccrualReroute("agent", 369L, 593L);
        notes = notes + ("|" + severityCharterMileageAccrualRerouteRes);
        long envelopeSumCharterMileageAccrualSlotRes = VTSCharterMileageAccrualAdapter.envelopeSumCharterMileageAccrualSlot(new ArrayList<>(List.of(2L, 53L, 11L)));
        score += envelopeSumCharterMileageAccrualSlotRes;
        List<Long> tallyBandsCharterMileageAccrualTailRes = VTSCharterMileageAccrualJob.tallyBandsCharterMileageAccrualTail(new ArrayList<>(List.of(units * 3L + 33L, units * 2L + 37L, units * 2L + 19L, units * 7L + 18L)));
        score += tallyBandsCharterMileageAccrualTailRes.size();
        long trimmedAverageCharterMileageAccrualRes = VTSCharterMileageAccrual.trimmedAverageCharterMileageAccrual(new ArrayList<>(List.of(12L, 17L, 67L, 88L, 10L)), new ArrayList<>(List.of(2L, 40L, 14L, 54L)));
        score += trimmedAverageCharterMileageAccrualRes;
        String trailCharterMileageAccrualWeatherRes = VTSCharterMileageAccrualAuditHook.trailCharterMileageAccrualWeather("desk", "agent", 967L, 1879L);
        notes = notes + ("|" + trailCharterMileageAccrualWeatherRes);
        String trailCharterMileageAccrualBeltUpgradeRes = VTSCharterMileageAccrualAuditHook.trailCharterMileageAccrualBeltUpgrade("desk", "ops", 2351L, 1796L);
        notes = notes + ("|" + trailCharterMileageAccrualBeltUpgradeRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterMileageAccrualWithinRes = VTSCharterMileageAccrual.grantCharterMileageAccrualWithin(units * 4L + 8L, units * 4L + 7L, units * 3L + 19L);
        score += grantCharterMileageAccrualWithinRes;
        long nextRunCharterMileageAccrualTurnBagRes = VTSCharterMileageAccrualSchedule.nextRunCharterMileageAccrualTurnBag(771L);
        score += nextRunCharterMileageAccrualTurnBagRes;
        String decideCharterMileageAccrualSlottingLadderRes = VTSCharterMileageAccrualPolicy.decideCharterMileageAccrualSlottingLadder(units * 4L + 14L, units * 3L + 5L);
        notes = notes + (";" + decideCharterMileageAccrualSlottingLadderRes);
        double loadFactorPctCharterMileageAccrualHangarRes = VTSCharterMileageAccrualCalc.loadFactorPctCharterMileageAccrualHangar((double) units * 1.45 + 19.1, (double) units * 2.49 + 21.6);
        score += (long) loadFactorPctCharterMileageAccrualHangarRes;
        long ladderCharterMileageAccrualChargeRes = VTSCharterMileageAccrual.ladderCharterMileageAccrualCharge(2139L, 980L);
        score += ladderCharterMileageAccrualChargeRes;
        String screenCharterMileageAccrualBeltVerdictRes = VTSCharterMileageAccrualValidator.screenCharterMileageAccrualBeltVerdict(1329L, "J");
        notes = notes + ("/" + screenCharterMileageAccrualBeltVerdictRes);
        String checkpointCharterMileageAccrualDispatchRes = VTSCharterMileageAccrualAuditHook.checkpointCharterMileageAccrualDispatch("agent", 347L);
        notes = notes + (";" + checkpointCharterMileageAccrualDispatchRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterMileageAccrualPriorityRes = VTSCharterMileageAccrual.weighCharterMileageAccrualPriority(796L, 2025L, 658L, true);
        score += weighCharterMileageAccrualPriorityRes;
        long overflowCostCharterMileageAccrualRes = VTSCharterMileageAccrual.overflowCostCharterMileageAccrual(units * 9L + 15L, units * 7L + 17L);
        score += overflowCostCharterMileageAccrualRes;
        long nextRunCharterMileageAccrualSectorRes = VTSCharterMileageAccrualSchedule.nextRunCharterMileageAccrualSector(323L);
        score += nextRunCharterMileageAccrualSectorRes;
        long spreadOfCharterMileageAccrualFareRes = VTSCharterMileageAccrualJob.spreadOfCharterMileageAccrualFare(new ArrayList<>(List.of(22L, 69L, 62L, 83L)));
        score += spreadOfCharterMileageAccrualFareRes;
        String encodeCharterMileageAccrualMealRes = VTSCharterMileageAccrualAdapter.encodeCharterMileageAccrualMeal(units * 4L + 1L);
        notes = notes + ("|" + encodeCharterMileageAccrualMealRes);
        long envelopeSumCharterMileageAccrualDispatchRes = VTSCharterMileageAccrualAdapter.envelopeSumCharterMileageAccrualDispatch(new ArrayList<>(List.of(units * 2L + 6L, units * 9L + 6L, units * 4L + 35L, units * 4L + 11L, units * 2L + 20L)));
        score += envelopeSumCharterMileageAccrualDispatchRes;
        long forecastCharterMileageAccrualRecentRes = VTSCharterMileageAccrual.forecastCharterMileageAccrualRecent(new ArrayList<>(List.of(7L, 47L, 55L, 39L)));
        score += forecastCharterMileageAccrualRecentRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterMileageAccrualCouponRes = VTSCharterMileageAccrualMapper.exportCharterMileageAccrualCoupon(units * 8L + 14L, "F");
        notes = notes + ("," + exportCharterMileageAccrualCouponRes);
        long nextRunCharterMileageAccrualTowRes = VTSCharterMileageAccrualSchedule.nextRunCharterMileageAccrualTow(units * 4L + 5L);
        score += nextRunCharterMileageAccrualTowRes;
        long countSwitchesCharterMileageAccrualRes = VTSCharterMileageAccrual.countSwitchesCharterMileageAccrual(new ArrayList<>(List.of(units * 1L + 14L, units * 1L + 32L, units * 3L + 11L, units * 3L + 4L, units * 5L + 19L)));
        score += countSwitchesCharterMileageAccrualRes;
        long reconcileCharterMileageAccrualRes = VTSCharterMileageAccrual.reconcileCharterMileageAccrual(new ArrayList<>(List.of(31L, 86L, 82L)), new ArrayList<>(List.of(36L, 7L, 15L)), 1373L);
        score += reconcileCharterMileageAccrualRes;
        long reactCharterMileageAccrualLoadWeightRes = VTSCharterMileageAccrualHandler.reactCharterMileageAccrualLoadWeight("post", 2797L, 1087L);
        score += reactCharterMileageAccrualLoadWeightRes;
        List<Long> chunkByLoadCharterMileageAccrualCargoRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualCargo(new ArrayList<>(List.of(80L, 87L, 5L, 23L)), 1825L);
        score += chunkByLoadCharterMileageAccrualCargoRes.size();
        double deiceFluidLitresCharterMileageAccrualLoungeRes = VTSCharterMileageAccrualCalc.deiceFluidLitresCharterMileageAccrualLounge((double) units * 0.99 + 7.7, (double) units * 0.99 + 4.9, (double) units * 4.0 + 5.4);
        score += (long) deiceFluidLitresCharterMileageAccrualLoungeRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterMileageAccrualMileageRes = VTSCharterMileageAccrualCalc.delayCompensationCharterMileageAccrualMileage((double) units * 3.2 + 4.5, (double) units * 3.91 + 8.7, (double) units * 0.76 + 19.1, (double) units * 3.53 + 12.0, (double) units * 1.47 + 15.1);
        score += (long) delayCompensationCharterMileageAccrualMileageRes;
        long screenCharterMileageAccrualCrewErrorsRes = VTSCharterMileageAccrualValidator.screenCharterMileageAccrualCrewErrors(units * 3L + 33L, units * 6L + 16L);
        score += screenCharterMileageAccrualCrewErrorsRes;
        boolean checkCharterMileageAccrualPushbackOkRes = VTSCharterMileageAccrualValidator.checkCharterMileageAccrualPushbackOk(1223L, 1243L, "F");
        if (checkCharterMileageAccrualPushbackOkRes) score += 5L;
        String snapshotCharterMileageAccrualLoungeRes = VTSCharterMileageAccrualMapper.snapshotCharterMileageAccrualLounge(units * 8L + 34L, "Y", units * 2L + 21L);
        notes = notes + ("," + snapshotCharterMileageAccrualLoungeRes);
        String hysteresisCharterMileageAccrualRes = VTSCharterMileageAccrual.hysteresisCharterMileageAccrual(831L, "desk");
        notes = notes + ("|" + hysteresisCharterMileageAccrualRes);
        long escalateCharterMileageAccrualRes = VTSCharterMileageAccrual.escalateCharterMileageAccrual(2799L, 2502L);
        score += escalateCharterMileageAccrualRes;
        long averageCharterMileageAccrualWeightedRes = VTSCharterMileageAccrual.averageCharterMileageAccrualWeighted(new ArrayList<>(List.of(79L, 14L, 23L, 18L, 58L)), new ArrayList<>(List.of(29L, 44L, 24L, 5L, 42L)));
        score += averageCharterMileageAccrualWeightedRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCharterMileageAccrualRes = VTSCharterMileageAccrual.slotForCharterMileageAccrual(1088L, 6L);
        notes = notes + (";" + slotForCharterMileageAccrualRes);
        long spreadOfCharterMileageAccrualBeltRes = VTSCharterMileageAccrualJob.spreadOfCharterMileageAccrualBelt(new ArrayList<>(List.of(units * 4L + 33L, units * 1L + 14L, units * 9L + 11L, units * 8L + 8L)));
        score += spreadOfCharterMileageAccrualBeltRes;
        String decideCharterMileageAccrualConnectRes = VTSCharterMileageAccrualPolicy.decideCharterMileageAccrualConnect(329L, 2495L, 1952L);
        notes = notes + ("|" + decideCharterMileageAccrualConnectRes);
        String labelCharterMileageAccrualDeiceRes = VTSCharterMileageAccrualMapper.labelCharterMileageAccrualDeice("F", units * 6L + 2L, units * 8L + 27L);
        notes = notes + ("/" + labelCharterMileageAccrualDeiceRes);
        List<Long> allocateCharterMileageAccrualRes = VTSCharterMileageAccrual.allocateCharterMileageAccrual(1465L, new ArrayList<>(List.of(67L, 74L, 33L, 73L)));
        score += allocateCharterMileageAccrualRes.size();
        List<Long> chunkByLoadCharterMileageAccrualLoungeRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualLounge(new ArrayList<>(List.of(units * 2L + 16L, units * 9L + 36L, units * 1L + 2L)), units * 9L + 38L);
        score += chunkByLoadCharterMileageAccrualLoungeRes.size();
        String handleCharterMileageAccrualGalleyRes = VTSCharterMileageAccrualHandler.handleCharterMileageAccrualGalley("coupon", 2758L);
        notes = notes + (";" + handleCharterMileageAccrualGalleyRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterMileageAccrualGateErrorsRes = VTSCharterMileageAccrualValidator.vetCharterMileageAccrualGateErrors(1238L, 376L);
        score += vetCharterMileageAccrualGateErrorsRes;
        long nextRunCharterMileageAccrualPushbackRes = VTSCharterMileageAccrualSchedule.nextRunCharterMileageAccrualPushback(1415L);
        score += nextRunCharterMileageAccrualPushbackRes;
        String judgeCharterMileageAccrualBlockScoreRes = VTSCharterMileageAccrualPolicy.judgeCharterMileageAccrualBlockScore(62L, 2676L, 837L);
        notes = notes + ("|" + judgeCharterMileageAccrualBlockScoreRes);
        long approvalForCharterMileageAccrualRes = VTSCharterMileageAccrual.approvalForCharterMileageAccrual(units * 3L + 12L, units * 7L + 19L);
        score += approvalForCharterMileageAccrualRes;
        String rateCharterMileageAccrualBoardingScoreRes = VTSCharterMileageAccrualPolicy.rateCharterMileageAccrualBoardingScore(units * 8L + 27L, units * 5L + 21L, units * 7L + 23L);
        notes = notes + (";" + rateCharterMileageAccrualBoardingScoreRes);
        String respondCharterMileageAccrualRerouteStrictRes = VTSCharterMileageAccrualHandler.respondCharterMileageAccrualRerouteStrict("post", 2674L, 43L);
        notes = notes + ("/" + respondCharterMileageAccrualRerouteStrictRes);
        long backoffCharterMileageAccrualRes = VTSCharterMileageAccrual.backoffCharterMileageAccrual(1054L, 2687L, 2451L);
        score += backoffCharterMileageAccrualRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterMileageAccrualLoadRes = VTSCharterMileageAccrualHandler.absorbCharterMileageAccrualLoad("reject", units * 8L + 3L);
        notes = notes + ("," + absorbCharterMileageAccrualLoadRes);
        String viewCharterMileageAccrualDeiceRes = VTSCharterMileageAccrualMapper.viewCharterMileageAccrualDeice("Y", units * 3L + 7L);
        notes = notes + (";" + viewCharterMileageAccrualDeiceRes);
        long missedRunsCharterMileageAccrualHoldRes = VTSCharterMileageAccrualSchedule.missedRunsCharterMileageAccrualHold(239L, 1088L);
        score += missedRunsCharterMileageAccrualHoldRes;
        String inspectCharterMileageAccrualStandNotesRes = VTSCharterMileageAccrualValidator.inspectCharterMileageAccrualStandNotes(units * 5L + 23L, units * 3L + 25L);
        notes = notes + ("|" + inspectCharterMileageAccrualStandNotesRes);
        String classifyCharterMileageAccrualTowScoreRes = VTSCharterMileageAccrualPolicy.classifyCharterMileageAccrualTowScore(units * 6L + 34L, units * 9L + 37L, units * 2L + 19L);
        notes = notes + ("," + classifyCharterMileageAccrualTowScoreRes);
        String classifyCharterMileageAccrualLoadRes = VTSCharterMileageAccrual.classifyCharterMileageAccrualLoad((double) units * 3.84 + 26.4, (double) units * 3.24 + 19.2, (double) units * 2.49 + 12.4);
        notes = notes + ("|" + classifyCharterMileageAccrualLoadRes);
        long screenCharterMileageAccrualSlottingMaskRes = VTSCharterMileageAccrualValidator.screenCharterMileageAccrualSlottingMask(1457L, "Y");
        score += screenCharterMileageAccrualSlottingMaskRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterMileageAccrualBeltRes = VTSCharterMileageAccrualSchedule.nextOpenDayCharterMileageAccrualBelt(1806L, new ArrayList<>(List.of(46L, 85L, 4L, 74L, 7L)));
        score += nextOpenDayCharterMileageAccrualBeltRes;
        long excessCharterMileageAccrualManifestRes = VTSCharterMileageAccrualJob.excessCharterMileageAccrualManifest(new ArrayList<>(List.of(1L, 16L, 27L)), 1349L);
        score += excessCharterMileageAccrualManifestRes;
        String decideCharterMileageAccrualSlotRes = VTSCharterMileageAccrualPolicy.decideCharterMileageAccrualSlot(1444L, 1577L, 1003L);
        notes = notes + ("," + decideCharterMileageAccrualSlotRes);
        String validateCharterMileageAccrualCabinVerdictRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualCabinVerdict(2297L, "Y");
        notes = notes + ("," + validateCharterMileageAccrualCabinVerdictRes);
        boolean screenCharterMileageAccrualSlotOkRes = VTSCharterMileageAccrualValidator.screenCharterMileageAccrualSlotOk(units * 8L + 15L, units * 5L + 25L, "F");
        if (screenCharterMileageAccrualSlotOkRes) score += 5L;
        String wrapCharterMileageAccrualTurnRes = VTSCharterMileageAccrualAdapter.wrapCharterMileageAccrualTurn("LOUNGE", units * 9L + 39L);
        notes = notes + (";" + wrapCharterMileageAccrualTurnRes);
        double turnBufferMinCharterMileageAccrualConnectRes = VTSCharterMileageAccrualCalc.turnBufferMinCharterMileageAccrualConnect((double) units * 0.99 + 12.5, (double) units * 3.97 + 25.2, (double) units * 2.05 + 29.2, (double) units * 1.48 + 21.9);
        score += (long) turnBufferMinCharterMileageAccrualConnectRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterMileageAccrualUpliftRes = VTSCharterMileageAccrualAdapter.encodeCharterMileageAccrualUplift(238L);
        notes = notes + ("," + encodeCharterMileageAccrualUpliftRes);
        long splitCharterMileageAccrualChargeRes = VTSCharterMileageAccrual.splitCharterMileageAccrualCharge(2838L, 559L, 2317L);
        score += splitCharterMileageAccrualChargeRes;
        boolean isDuplicateCharterMileageAccrualRes = VTSCharterMileageAccrual.isDuplicateCharterMileageAccrual(new ArrayList<>(List.of(82L, 71L, 52L)), 2984L, 766L);
        if (isDuplicateCharterMileageAccrualRes) score += 6L;
        long spreadOfCharterMileageAccrualSectorRes = VTSCharterMileageAccrualJob.spreadOfCharterMileageAccrualSector(new ArrayList<>(List.of(units * 3L + 27L, units * 1L + 9L, units * 6L + 11L, units * 7L + 24L)));
        score += spreadOfCharterMileageAccrualSectorRes;
        long respondCharterMileageAccrualBlockAmountRes = VTSCharterMileageAccrualHandler.respondCharterMileageAccrualBlockAmount("crew", 1421L, 1647L);
        score += respondCharterMileageAccrualBlockAmountRes;
        double bagExcessFeeCharterMileageAccrualCouponRes = VTSCharterMileageAccrualCalc.bagExcessFeeCharterMileageAccrualCoupon((double) units * 3.68 + 27.1, (double) units * 0.65 + 5.3, (double) units * 1.43 + 8.5, (double) units * 2.05 + 9.7);
        score += (long) bagExcessFeeCharterMileageAccrualCouponRes;
        List<Long> apportionCharterMileageAccrualLinesRes = VTSCharterMileageAccrual.apportionCharterMileageAccrualLines(1628L, new ArrayList<>(List.of(29L, 70L, 57L)));
        score += apportionCharterMileageAccrualLinesRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterMileageAccrualRadarRes = VTSCharterMileageAccrualJob.runningBalanceCharterMileageAccrualRadar(new ArrayList<>(List.of(12L, 41L, 86L, 86L, 13L)), 2292L);
        score += runningBalanceCharterMileageAccrualRadarRes;
        double ancillaryShareCharterMileageAccrualGateRes = VTSCharterMileageAccrualCalc.ancillaryShareCharterMileageAccrualGate((double) units * 2.04 + 19.8, (double) units * 3.93 + 2.6);
        score += (long) ancillaryShareCharterMileageAccrualGateRes;
        String absorbCharterMileageAccrualGalleyRes = VTSCharterMileageAccrualHandler.absorbCharterMileageAccrualGalley("coupon", units * 7L + 39L);
        notes = notes + ("," + absorbCharterMileageAccrualGalleyRes);
        List<Long> chunkByLoadCharterMileageAccrualCabinRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualCabin(new ArrayList<>(List.of(71L, 9L, 45L, 54L, 46L)), 2748L);
        score += chunkByLoadCharterMileageAccrualCabinRes.size();
        List<Long> chunkByLoadCharterMileageAccrualBagRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualBag(new ArrayList<>(List.of(units * 2L + 8L, units * 7L + 11L, units * 4L + 6L, units * 4L + 39L, units * 8L + 27L)), units * 7L + 29L);
        score += chunkByLoadCharterMileageAccrualBagRes.size();
        long excessCharterMileageAccrualConnectRes = VTSCharterMileageAccrualJob.excessCharterMileageAccrualConnect(new ArrayList<>(List.of(52L, 27L, 21L, 73L, 80L)), 815L);
        score += excessCharterMileageAccrualConnectRes;
        List<Long> chunkByLoadCharterMileageAccrualUpgradeRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualUpgrade(new ArrayList<>(List.of(27L, 21L, 82L)), 2454L);
        score += chunkByLoadCharterMileageAccrualUpgradeRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCharterMileageAccrualRerouteStrictRes = VTSCharterMileageAccrualHandler.handleCharterMileageAccrualRerouteStrict("bag", 957L, 14L);
        notes = notes + (";" + handleCharterMileageAccrualRerouteStrictRes);
        long bestOfferCharterMileageAccrualRes = VTSCharterMileageAccrual.bestOfferCharterMileageAccrual(units * 3L + 4L, units * 2L + 13L, (units % 2L) == 1L);
        score += bestOfferCharterMileageAccrualRes;
        List<Long> spreadCharterMileageAccrualRes = VTSCharterMileageAccrual.spreadCharterMileageAccrual(585L, new ArrayList<>(List.of(5L, 82L, 42L, 86L, 41L)));
        score += spreadCharterMileageAccrualRes.size();
        double tripFuelKgCharterMileageAccrualHoldRes = VTSCharterMileageAccrualCalc.tripFuelKgCharterMileageAccrualHold((double) units * 1.6 + 24.0, (double) units * 1.82 + 4.8, (double) units * 2.43 + 2.8, (double) units * 1.14 + 22.6);
        score += (long) tripFuelKgCharterMileageAccrualHoldRes;
        double takeoffMassKgCharterMileageAccrualRampRes = VTSCharterMileageAccrualCalc.takeoffMassKgCharterMileageAccrualRamp((double) units * 2.6 + 20.2, (double) units * 1.13 + 17.3, (double) units * 2.0 + 18.5, (double) units * 1.21 + 8.7);
        score += (long) takeoffMassKgCharterMileageAccrualRampRes;
        long nextOpenDayCharterMileageAccrualManifestRes = VTSCharterMileageAccrualSchedule.nextOpenDayCharterMileageAccrualManifest(units * 2L + 16L, new ArrayList<>(List.of(units * 2L + 29L, units * 4L + 40L, units * 7L + 13L)));
        score += nextOpenDayCharterMileageAccrualManifestRes;
        String snapshotCharterMileageAccrualFuelRes = VTSCharterMileageAccrualMapper.snapshotCharterMileageAccrualFuel(units * 5L + 38L, units * 2L + 24L);
        notes = notes + (";" + snapshotCharterMileageAccrualFuelRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterMileageAccrualStandRes = VTSCharterMileageAccrualAdapter.encodeCharterMileageAccrualStand(718L);
        notes = notes + (";" + encodeCharterMileageAccrualStandRes);
        String trailCharterMileageAccrualRes = VTSCharterMileageAccrual.trailCharterMileageAccrual(caseId + "-b", caseId + "-c", units * 5L + 26L, units * 2L + 16L);
        notes = notes + (";" + trailCharterMileageAccrualRes);
        String wrapCharterMileageAccrualPalletRes = VTSCharterMileageAccrualAdapter.wrapCharterMileageAccrualPallet("MANIFEST", units * 7L + 12L);
        notes = notes + (";" + wrapCharterMileageAccrualPalletRes);
        long collapseRepeatsCharterMileageAccrualMileageRes = VTSCharterMileageAccrualJob.collapseRepeatsCharterMileageAccrualMileage(new ArrayList<>(List.of(87L, 72L, 2L)));
        score += collapseRepeatsCharterMileageAccrualMileageRes;
        long weighCharterMileageAccrualAgingRes = VTSCharterMileageAccrual.weighCharterMileageAccrualAging(units * 3L + 8L, units * 5L + 33L);
        score += weighCharterMileageAccrualAgingRes;
        long sampledSumCharterMileageAccrualUpgradeRes = VTSCharterMileageAccrualJob.sampledSumCharterMileageAccrualUpgrade(new ArrayList<>(List.of(units * 4L + 8L, units * 7L + 36L, units * 5L + 19L)));
        score += sampledSumCharterMileageAccrualUpgradeRes;
        long headroomCharterMileageAccrualRes = VTSCharterMileageAccrual.headroomCharterMileageAccrual(1246L, 2087L);
        score += headroomCharterMileageAccrualRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterMileageAccrualDispatchStrictRes = VTSCharterMileageAccrualHandler.receiveCharterMileageAccrualDispatchStrict("reverse", 1059L, 22L);
        notes = notes + ("/" + receiveCharterMileageAccrualDispatchStrictRes);
        String trailCharterMileageAccrualBeltRes = VTSCharterMileageAccrualAuditHook.trailCharterMileageAccrualBelt(caseId + "-d", caseId + "-c", units * 8L + 38L, units * 5L + 23L);
        notes = notes + ("/" + trailCharterMileageAccrualBeltRes);
        String screenCharterMileageAccrualSlotVerdictRes = VTSCharterMileageAccrualValidator.screenCharterMileageAccrualSlotVerdict(units * 7L + 37L, units * 6L + 25L);
        notes = notes + ("/" + screenCharterMileageAccrualSlotVerdictRes);
        long pointsLoadingCharterMileageAccrualRes = VTSCharterMileageAccrual.pointsLoadingCharterMileageAccrual(2627L, 844L);
        score += pointsLoadingCharterMileageAccrualRes;
        String judgeCharterMileageAccrualBagTreeRes = VTSCharterMileageAccrualPolicy.judgeCharterMileageAccrualBagTree(units * 9L + 40L, units * 1L + 34L, units * 8L + 19L);
        notes = notes + ("," + judgeCharterMileageAccrualBagTreeRes);
        long stepsPassedCharterMileageAccrualRes = VTSCharterMileageAccrual.stepsPassedCharterMileageAccrual(757L, new ArrayList<>(List.of(3L, 34L, 32L)));
        score += stepsPassedCharterMileageAccrualRes;
        boolean isDueCharterMileageAccrualTailRes = VTSCharterMileageAccrualSchedule.isDueCharterMileageAccrualTail(units * 4L + 27L, units * 7L + 25L, units * 6L + 4L);
        if (isDueCharterMileageAccrualTailRes) score += 2L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterMileageAccrualSlotAmountRes = VTSCharterMileageAccrualHandler.reactCharterMileageAccrualSlotAmount("connect", 2246L, 1886L);
        score += reactCharterMileageAccrualSlotAmountRes;
        String negotiateCharterMileageAccrualWeatherRes = VTSCharterMileageAccrualAdapter.negotiateCharterMileageAccrualWeather(2494L, "HOLD");
        notes = notes + (";" + negotiateCharterMileageAccrualWeatherRes);
        long ageCharterMileageAccrualRes = VTSCharterMileageAccrual.ageCharterMileageAccrual(units * 7L + 14L, units * 3L + 18L);
        score += ageCharterMileageAccrualRes;
        String wrapCharterMileageAccrualRerouteRes = VTSCharterMileageAccrualAdapter.wrapCharterMileageAccrualReroute("GATE", units * 6L + 17L);
        notes = notes + ("," + wrapCharterMileageAccrualRerouteRes);
        String digestCharterMileageAccrualGalleyRes = VTSCharterMileageAccrualMapper.digestCharterMileageAccrualGalley(units * 6L + 23L, units * 5L + 19L, "J");
        notes = notes + ("," + digestCharterMileageAccrualGalleyRes);
        double tripFuelKgCharterMileageAccrualDispatchRes = VTSCharterMileageAccrualCalc.tripFuelKgCharterMileageAccrualDispatch((double) units * 2.0 + 28.5, (double) units * 2.01 + 29.3, (double) units * 0.76 + 11.4, (double) units * 3.29 + 22.5);
        score += (long) tripFuelKgCharterMileageAccrualDispatchRes;
        String rateCharterMileageAccrualHoldTreeRes = VTSCharterMileageAccrualPolicy.rateCharterMileageAccrualHoldTree(units * 6L + 30L, units * 3L + 33L, units * 8L + 14L);
        notes = notes + ("," + rateCharterMileageAccrualHoldTreeRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterMileageAccrualPaxRes = VTSCharterMileageAccrualMapper.snapshotCharterMileageAccrualPax("Y", units * 6L + 22L, units * 6L + 13L);
        notes = notes + ("|" + snapshotCharterMileageAccrualPaxRes);
        double deiceFluidLitresCharterMileageAccrualUpliftRes = VTSCharterMileageAccrualCalc.deiceFluidLitresCharterMileageAccrualUplift((double) units * 1.68 + 25.1, (double) units * 1.71 + 18.6, (double) units * 3.03 + 14.8);
        score += (long) deiceFluidLitresCharterMileageAccrualUpliftRes;
        String routeCharterMileageAccrualBeltMemberRes = VTSCharterMileageAccrualPolicy.routeCharterMileageAccrualBeltMember(2291L, 2269L, false);
        notes = notes + ("/" + routeCharterMileageAccrualBeltMemberRes);
        long decodeCharterMileageAccrualMealDeiceRes = VTSCharterMileageAccrualAdapter.decodeCharterMileageAccrualMealDeice("HANGAR");
        score += decodeCharterMileageAccrualMealDeiceRes;
        double reserveFuelKgCharterMileageAccrualGalleyRes = VTSCharterMileageAccrualCalc.reserveFuelKgCharterMileageAccrualGalley((double) units * 3.83 + 23.0, (double) units * 1.48 + 18.6, (double) units * 2.7 + 26.3);
        score += (long) reserveFuelKgCharterMileageAccrualGalleyRes;
        String validateCharterMileageAccrualKioskVerdictRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualKioskVerdict(units * 1L + 32L, units * 5L + 25L, "??");
        notes = notes + ("/" + validateCharterMileageAccrualKioskVerdictRes);
        String labelCharterMileageAccrualBoardingRes = VTSCharterMileageAccrualMapper.labelCharterMileageAccrualBoarding(units * 8L + 10L, "Y", units * 2L + 18L);
        notes = notes + ("/" + labelCharterMileageAccrualBoardingRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterMileageAccrualStandScoreRes = VTSCharterMileageAccrualPolicy.decideCharterMileageAccrualStandScore(1973L, 1818L, 2148L);
        notes = notes + ("|" + decideCharterMileageAccrualStandScoreRes);
        long dominantCharterMileageAccrualLineRes = VTSCharterMileageAccrual.dominantCharterMileageAccrualLine(new ArrayList<>(List.of(units * 4L + 30L, units * 7L + 36L, units * 4L + 22L, units * 1L + 31L, units * 4L + 31L)), new ArrayList<>(List.of(units * 4L + 28L, units * 5L + 22L, units * 6L + 39L, units * 7L + 18L, units * 1L + 23L)));
        score += dominantCharterMileageAccrualLineRes;
        double yieldPerMileCharterMileageAccrualDispatchRes = VTSCharterMileageAccrualCalc.yieldPerMileCharterMileageAccrualDispatch((double) units * 3.61 + 11.3, (double) units * 0.74 + 8.7);
        score += (long) yieldPerMileCharterMileageAccrualDispatchRes;
        long inspectCharterMileageAccrualGateErrorsRes = VTSCharterMileageAccrualValidator.inspectCharterMileageAccrualGateErrors(2727L, "F");
        score += inspectCharterMileageAccrualGateErrorsRes;
        String classifyCharterMileageAccrualTurnTreeRes = VTSCharterMileageAccrualPolicy.classifyCharterMileageAccrualTurnTree(266L, 1526L, 1577L);
        notes = notes + (";" + classifyCharterMileageAccrualTurnTreeRes);
        String gaugeCharterMileageAccrualFillRes = VTSCharterMileageAccrual.gaugeCharterMileageAccrualFill(units * 8L + 1L, units * 2L + 27L);
        notes = notes + ("," + gaugeCharterMileageAccrualFillRes);
        List<Long> rationCharterMileageAccrualRes = VTSCharterMileageAccrual.rationCharterMileageAccrual(new ArrayList<>(List.of(units * 3L + 23L, units * 8L + 14L, units * 7L + 11L)), units * 5L + 11L);
        score += rationCharterMileageAccrualRes.size();
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterMileageAccrualPushbackRes = VTSCharterMileageAccrualAuditHook.stampCharterMileageAccrualPushback("batch", "batch", 290L, 1169L);
        notes = notes + ("/" + stampCharterMileageAccrualPushbackRes);
        double delayCompensationCharterMileageAccrualTaxiRes = VTSCharterMileageAccrualCalc.delayCompensationCharterMileageAccrualTaxi((double) units * 1.69 + 11.8, (double) units * 1.07 + 26.4, (double) units * 0.52 + 15.3, (double) units * 2.51 + 11.3, (double) units * 1.29 + 21.2);
        score += (long) delayCompensationCharterMileageAccrualTaxiRes;
        String calendarCharterMileageAccrualRes = VTSCharterMileageAccrual.calendarCharterMileageAccrual(1166L, 0L);
        notes = notes + ("/" + calendarCharterMileageAccrualRes);
        boolean checkCharterMileageAccrualRerouteOkRes = VTSCharterMileageAccrualValidator.checkCharterMileageAccrualRerouteOk(units * 1L + 6L, "Y");
        if (checkCharterMileageAccrualRerouteOkRes) score += 8L;
        String classifyCharterMileageAccrualGateMemberRes = VTSCharterMileageAccrualPolicy.classifyCharterMileageAccrualGateMember(834L, 126L, true);
        notes = notes + ("," + classifyCharterMileageAccrualGateMemberRes);
        long trendCharterMileageAccrualOutlookRes = VTSCharterMileageAccrual.trendCharterMileageAccrualOutlook(new ArrayList<>(List.of(30L, 47L, 71L, 2L)), 1405L);
        score += trendCharterMileageAccrualOutlookRes;
        long routeApprovalCharterMileageAccrualRes = VTSCharterMileageAccrual.routeApprovalCharterMileageAccrual(units * 3L + 2L, units * 6L + 27L);
        score += routeApprovalCharterMileageAccrualRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterMileageAccrualWeatherRes = VTSCharterMileageAccrualJob.collapseRepeatsCharterMileageAccrualWeather(new ArrayList<>(List.of(units * 3L + 31L, units * 5L + 31L, units * 9L + 20L, units * 9L + 22L, units * 2L + 40L)));
        score += collapseRepeatsCharterMileageAccrualWeatherRes;
        long delayCharterMileageAccrualRetryRes = VTSCharterMileageAccrual.delayCharterMileageAccrualRetry(818L, 1989L, 1493L);
        score += delayCharterMileageAccrualRetryRes;
        double takeoffMassKgCharterMileageAccrualSlottingRes = VTSCharterMileageAccrualCalc.takeoffMassKgCharterMileageAccrualSlotting((double) units * 3.42 + 18.6, (double) units * 1.22 + 12.3, (double) units * 3.3 + 22.5, (double) units * 3.23 + 22.3);
        score += (long) takeoffMassKgCharterMileageAccrualSlottingRes;
        double delayCompensationCharterMileageAccrualPalletRes = VTSCharterMileageAccrualCalc.delayCompensationCharterMileageAccrualPallet((double) units * 0.53 + 10.4, (double) units * 0.85 + 20.2, (double) units * 0.81 + 3.4, (double) units * 1.58 + 16.9, (double) units * 3.99 + 24.2);
        score += (long) delayCompensationCharterMileageAccrualPalletRes;
        long nextRunCharterMileageAccrualTurnRes = VTSCharterMileageAccrualSchedule.nextRunCharterMileageAccrualTurn(units * 3L + 23L);
        score += nextRunCharterMileageAccrualTurnRes;
        String summaryCharterMileageAccrualRerouteRes = VTSCharterMileageAccrualMapper.summaryCharterMileageAccrualReroute(units * 7L + 27L, units * 9L + 19L);
        notes = notes + (";" + summaryCharterMileageAccrualRerouteRes);
        String viewCharterMileageAccrualStandRes = VTSCharterMileageAccrualMapper.viewCharterMileageAccrualStand("J", units * 1L + 22L);
        notes = notes + ("/" + viewCharterMileageAccrualStandRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterMileageAccrualLoungeRes = VTSCharterMileageAccrualAuditHook.auditCharterMileageAccrualLounge("desk", "batch", 2465L, 251L);
        notes = notes + (";" + auditCharterMileageAccrualLoungeRes);
        long decodeCharterMileageAccrualBlockRes = VTSCharterMileageAccrualAdapter.decodeCharterMileageAccrualBlock("BOARDING");
        score += decodeCharterMileageAccrualBlockRes;
        long collapseRepeatsCharterMileageAccrualFuelRes = VTSCharterMileageAccrualJob.collapseRepeatsCharterMileageAccrualFuel(new ArrayList<>(List.of(units * 4L + 31L, units * 9L + 19L, units * 5L + 12L)));
        score += collapseRepeatsCharterMileageAccrualFuelRes;
        String handleCharterMileageAccrualSlotRes = VTSCharterMileageAccrualHandler.handleCharterMileageAccrualSlot("pallet", 727L);
        notes = notes + ("|" + handleCharterMileageAccrualSlotRes);
        long inspectCharterMileageAccrualFuelMaskRes = VTSCharterMileageAccrualValidator.inspectCharterMileageAccrualFuelMask(units * 9L + 39L, units * 4L + 19L, "J");
        score += inspectCharterMileageAccrualFuelMaskRes;
        long bandIndexCharterMileageAccrualRes = VTSCharterMileageAccrual.bandIndexCharterMileageAccrual(units * 7L + 3L, new ArrayList<>(List.of(units * 7L + 9L, units * 5L + 37L, units * 5L + 5L, units * 6L + 27L, units * 7L + 7L)));
        score += bandIndexCharterMileageAccrualRes;
        long absorbCharterMileageAccrualBagAmountRes = VTSCharterMileageAccrualHandler.absorbCharterMileageAccrualBagAmount("unknown", units * 1L + 29L, units * 7L + 26L);
        score += absorbCharterMileageAccrualBagAmountRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterMileageAccrualPushbackRes = VTSCharterMileageAccrualJob.chunkByLoadCharterMileageAccrualPushback(new ArrayList<>(List.of(units * 2L + 34L, units * 8L + 4L, units * 5L + 27L, units * 6L + 12L, units * 5L + 33L)), units * 3L + 5L);
        score += chunkByLoadCharterMileageAccrualPushbackRes.size();
        boolean validateCharterMileageAccrualTowRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualTow(62L, 1945L);
        if (validateCharterMileageAccrualTowRes) score += 2L;
        String judgeCharterMileageAccrualGalleyLadderRes = VTSCharterMileageAccrualPolicy.judgeCharterMileageAccrualGalleyLadder(units * 8L + 33L, units * 3L + 3L);
        notes = notes + ("," + judgeCharterMileageAccrualGalleyLadderRes);
        double deiceFluidLitresCharterMileageAccrualWeatherRes = VTSCharterMileageAccrualCalc.deiceFluidLitresCharterMileageAccrualWeather((double) units * 2.54 + 20.3, (double) units * 3.79 + 26.8, (double) units * 1.11 + 20.9);
        score += (long) deiceFluidLitresCharterMileageAccrualWeatherRes;
        String negotiateCharterMileageAccrualCouponRes = VTSCharterMileageAccrualAdapter.negotiateCharterMileageAccrualCoupon(2076L, "PUSHBACK");
        notes = notes + (";" + negotiateCharterMileageAccrualCouponRes);
        String labelCharterMileageAccrualSectorRes = VTSCharterMileageAccrualMapper.labelCharterMileageAccrualSector("F", units * 9L + 36L);
        notes = notes + ("," + labelCharterMileageAccrualSectorRes);
        long batchCountCharterMileageAccrualCabinRes = VTSCharterMileageAccrualJob.batchCountCharterMileageAccrualCabin(new ArrayList<>(List.of(27L, 48L, 42L, 90L, 79L)), 1676L);
        score += batchCountCharterMileageAccrualCabinRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterMileageAccrualDispatchErrorsRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualDispatchErrors(units * 2L + 5L, units * 8L + 28L);
        score += validateCharterMileageAccrualDispatchErrorsRes;
        long validateCharterMileageAccrualGalleyMaskRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualGalleyMask(units * 7L + 30L, units * 6L + 8L);
        score += validateCharterMileageAccrualGalleyMaskRes;
        long nextOpenDayCharterMileageAccrualCabinRes = VTSCharterMileageAccrualSchedule.nextOpenDayCharterMileageAccrualCabin(1358L, new ArrayList<>(List.of(83L, 80L, 18L)));
        score += nextOpenDayCharterMileageAccrualCabinRes;
        boolean isDueCharterMileageAccrualPaxRes = VTSCharterMileageAccrualSchedule.isDueCharterMileageAccrualPax(438L, 2641L, 299L);
        if (isDueCharterMileageAccrualPaxRes) score += 8L;
        long missedRunsCharterMileageAccrualHangarRes = VTSCharterMileageAccrualSchedule.missedRunsCharterMileageAccrualHangar(units * 8L + 22L, units * 3L + 16L);
        score += missedRunsCharterMileageAccrualHangarRes;
        String trailCharterMileageAccrualTowRes = VTSCharterMileageAccrualAuditHook.trailCharterMileageAccrualTow(caseId + "-a", caseId + "-b", units * 7L + 20L, units * 5L + 11L);
        notes = notes + ("," + trailCharterMileageAccrualTowRes);
        boolean absorbCharterMileageAccrualPalletAcceptsRes = VTSCharterMileageAccrualHandler.absorbCharterMileageAccrualPalletAccepts("reverse", units * 8L + 15L, units * 6L + 4L);
        if (absorbCharterMileageAccrualPalletAcceptsRes) score += 5L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCharterMileageAccrualRes = VTSCharterMileageAccrual.unmatchedCharterMileageAccrual(new ArrayList<>(List.of(units * 5L + 24L, units * 8L + 38L, units * 9L + 18L, units * 2L + 28L)), new ArrayList<>(List.of(units * 1L + 34L, units * 9L + 29L, units * 8L + 2L)), units * 6L + 26L);
        score += unmatchedCharterMileageAccrualRes;
        String judgeCharterMileageAccrualBeltMemberRes = VTSCharterMileageAccrualPolicy.judgeCharterMileageAccrualBeltMember(2875L, 765L, false);
        notes = notes + ("|" + judgeCharterMileageAccrualBeltMemberRes);
        String summaryCharterMileageAccrualBlockRes = VTSCharterMileageAccrualMapper.summaryCharterMileageAccrualBlock(units * 7L + 35L, "J");
        notes = notes + ("," + summaryCharterMileageAccrualBlockRes);
        long checkDigitCharterMileageAccrualRes = VTSCharterMileageAccrual.checkDigitCharterMileageAccrual(units * 5L + 13L);
        score += checkDigitCharterMileageAccrualRes;
        long receiveCharterMileageAccrualKioskAmountRes = VTSCharterMileageAccrualHandler.receiveCharterMileageAccrualKioskAmount("reverse", 1767L, 1840L);
        score += receiveCharterMileageAccrualKioskAmountRes;
        String classifyCharterMileageAccrualDispatchRes = VTSCharterMileageAccrualPolicy.classifyCharterMileageAccrualDispatch(2648L, 1418L, 343L);
        notes = notes + (";" + classifyCharterMileageAccrualDispatchRes);
        String negotiateCharterMileageAccrualSlottingRes = VTSCharterMileageAccrualAdapter.negotiateCharterMileageAccrualSlotting(677L, "BELT");
        notes = notes + ("|" + negotiateCharterMileageAccrualSlottingRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterMileageAccrual review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterMileageAccrualConnectLadderRes = VTSCharterMileageAccrualPolicy.routeCharterMileageAccrualConnectLadder(units * 4L + 12L, units * 2L + 22L);
        notes = notes + ("|" + routeCharterMileageAccrualConnectLadderRes);
        long collapseRepeatsCharterMileageAccrualWeatherLoadRes = VTSCharterMileageAccrualJob.collapseRepeatsCharterMileageAccrualWeatherLoad(new ArrayList<>(List.of(units * 8L + 11L, units * 7L + 40L, units * 6L + 18L)));
        score += collapseRepeatsCharterMileageAccrualWeatherLoadRes;
        long longestStreakCharterMileageAccrualMileageRes = VTSCharterMileageAccrualJob.longestStreakCharterMileageAccrualMileage(new ArrayList<>(List.of(units * 2L + 5L, units * 8L + 7L, units * 4L + 30L, units * 2L + 10L)), units * 5L + 20L);
        score += longestStreakCharterMileageAccrualMileageRes;
        boolean validateCharterMileageAccrualTurnOkRes = VTSCharterMileageAccrualValidator.validateCharterMileageAccrualTurnOk(1072L, 1369L, "??");
        if (validateCharterMileageAccrualTurnOkRes) score += 3L;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterMileageAccrual(String caseId, long units) {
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
