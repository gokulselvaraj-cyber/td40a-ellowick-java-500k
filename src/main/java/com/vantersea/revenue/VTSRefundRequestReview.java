package com.vantersea.revenue;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one RefundRequest: runs every rule and layer of the entity in steps. */
public final class VTSRefundRequestReview {
    private VTSRefundRequestReview() {}

    // RefundRequest review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctRefundRequestMileageRes = VTSRefundRequestCalc.loadFactorPctRefundRequestMileage((double) units * 0.97 + 29.8, (double) units * 1.61 + 14.8);
        score += (long) loadFactorPctRefundRequestMileageRes;
        String windowNowRefundRequestTowRes = VTSRefundRequestSchedule.windowNowRefundRequestTow(2136L, 1410L);
        notes = notes + ("/" + windowNowRefundRequestTowRes);
        List<Long> tallyBandsRefundRequestDeiceRes = VTSRefundRequestJob.tallyBandsRefundRequestDeice(new ArrayList<>(List.of(61L, 75L, 33L, 43L, 46L)));
        score += tallyBandsRefundRequestDeiceRes.size();
        String labelRefundRequestBoardingRes = VTSRefundRequestMapper.labelRefundRequestBoarding(units * 8L + 20L, units * 3L + 36L, units * 1L + 30L);
        notes = notes + (";" + labelRefundRequestBoardingRes);
        long screenRefundRequestPalletMaskRes = VTSRefundRequestValidator.screenRefundRequestPalletMask(units * 7L + 15L, units * 5L + 20L);
        score += screenRefundRequestPalletMaskRes;
        String gradeRefundRequestCabinLadderRes = VTSRefundRequestPolicy.gradeRefundRequestCabinLadder(1465L, 2469L);
        notes = notes + (";" + gradeRefundRequestCabinLadderRes);
        double deiceFluidLitresRefundRequestTowRes = VTSRefundRequestCalc.deiceFluidLitresRefundRequestTow((double) units * 1.2 + 9.4, (double) units * 2.61 + 12.8, (double) units * 2.28 + 2.9);
        score += (long) deiceFluidLitresRefundRequestTowRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateRefundRequestTwinRes = VTSRefundRequest.locateRefundRequestTwin(new ArrayList<>(List.of(units * 8L + 29L, units * 1L + 40L, units * 7L + 6L, units * 3L + 25L)), units * 6L + 17L, units * 6L + 38L);
        score += locateRefundRequestTwinRes;
        String handleRefundRequestTaxiRes = VTSRefundRequestHandler.handleRefundRequestTaxi("deny", 527L);
        notes = notes + ("|" + handleRefundRequestTaxiRes);
        String routeRefundRequestRadarScoreRes = VTSRefundRequestPolicy.routeRefundRequestRadarScore(646L, 1645L, 1854L);
        notes = notes + ("|" + routeRefundRequestRadarScoreRes);
        String inspectRefundRequestWeatherNotesRes = VTSRefundRequestValidator.inspectRefundRequestWeatherNotes(units * 4L + 35L, units * 3L + 20L, units * 7L + 2L);
        notes = notes + ("," + inspectRefundRequestWeatherNotesRes);
        String gradeRefundRequestMileageScoreRes = VTSRefundRequestPolicy.gradeRefundRequestMileageScore(1252L, 1316L, 1568L);
        notes = notes + ("/" + gradeRefundRequestMileageScoreRes);
        String judgeRefundRequestHoldMemberRes = VTSRefundRequestPolicy.judgeRefundRequestHoldMember(units * 7L + 37L, units * 8L + 22L, (units % 2L) == 1L);
        notes = notes + ("," + judgeRefundRequestHoldMemberRes);
        long bandIndexRefundRequestRes = VTSRefundRequest.bandIndexRefundRequest(units * 2L + 5L, new ArrayList<>(List.of(units * 7L + 20L, units * 4L + 34L, units * 9L + 32L, units * 5L + 33L, units * 5L + 39L)));
        score += bandIndexRefundRequestRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumRefundRequestPushbackRes = VTSRefundRequestAdapter.envelopeSumRefundRequestPushback(new ArrayList<>(List.of(units * 8L + 20L, units * 7L + 21L, units * 4L + 18L, units * 7L + 20L, units * 3L + 30L)));
        score += envelopeSumRefundRequestPushbackRes;
        String slotForRefundRequestRes = VTSRefundRequest.slotForRefundRequest(628L, 5L);
        notes = notes + (";" + slotForRefundRequestRes);
        double deiceFluidLitresRefundRequestBlockRes = VTSRefundRequestCalc.deiceFluidLitresRefundRequestBlock((double) units * 2.48 + 3.4, (double) units * 2.15 + 6.0, (double) units * 2.8 + 29.5);
        score += (long) deiceFluidLitresRefundRequestBlockRes;
        double ancillaryShareRefundRequestDeiceRes = VTSRefundRequestCalc.ancillaryShareRefundRequestDeice((double) units * 3.29 + 4.0, (double) units * 0.98 + 22.3);
        score += (long) ancillaryShareRefundRequestDeiceRes;
        String digestRefundRequestPushbackRes = VTSRefundRequestMapper.digestRefundRequestPushback(units * 8L + 37L, units * 7L + 22L);
        notes = notes + ("/" + digestRefundRequestPushbackRes);
        long longestStreakRefundRequestManifestRes = VTSRefundRequestJob.longestStreakRefundRequestManifest(new ArrayList<>(List.of(77L, 11L, 31L, 2L)), 219L);
        score += longestStreakRefundRequestManifestRes;
        boolean isDuplicateRefundRequestRes = VTSRefundRequest.isDuplicateRefundRequest(new ArrayList<>(List.of(36L, 49L, 25L)), 475L, 2146L);
        if (isDuplicateRefundRequestRes) score += 3L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationRefundRequestCabinRes = VTSRefundRequestCalc.delayCompensationRefundRequestCabin((double) units * 2.19 + 17.3, (double) units * 2.53 + 12.4, (double) units * 1.1 + 10.8, (double) units * 1.45 + 26.1, (double) units * 2.28 + 9.7);
        score += (long) delayCompensationRefundRequestCabinRes;
        double delayCompensationRefundRequestMileageRes = VTSRefundRequestCalc.delayCompensationRefundRequestMileage((double) units * 3.16 + 12.3, (double) units * 0.86 + 13.4, (double) units * 2.43 + 17.1, (double) units * 2.41 + 18.6, (double) units * 2.59 + 10.6);
        score += (long) delayCompensationRefundRequestMileageRes;
        long nextOpenDayRefundRequestLoadRes = VTSRefundRequestSchedule.nextOpenDayRefundRequestLoad(400L, new ArrayList<>(List.of(29L, 84L, 41L, 47L)));
        score += nextOpenDayRefundRequestLoadRes;
        String viewRefundRequestRampRes = VTSRefundRequestMapper.viewRefundRequestRamp(units * 3L + 35L, units * 9L + 26L, units * 9L + 6L);
        notes = notes + ("/" + viewRefundRequestRampRes);
        String checkRefundRequestRadarVerdictRes = VTSRefundRequestValidator.checkRefundRequestRadarVerdict(units * 8L + 19L, units * 9L + 37L);
        notes = notes + (";" + checkRefundRequestRadarVerdictRes);
        long forecastRefundRequestRecentRes = VTSRefundRequest.forecastRefundRequestRecent(new ArrayList<>(List.of(4L, 49L, 55L)));
        score += forecastRefundRequestRecentRes;
        long steadyBandRefundRequestRes = VTSRefundRequest.steadyBandRefundRequest(959L, 637L);
        score += steadyBandRefundRequestRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideRefundRequestConnectLadderRes = VTSRefundRequestPolicy.decideRefundRequestConnectLadder(units * 3L + 10L, units * 2L + 38L);
        notes = notes + (";" + decideRefundRequestConnectLadderRes);
        long modularRefundRequestKeyRes = VTSRefundRequest.modularRefundRequestKey(1016L);
        score += modularRefundRequestKeyRes;
        String stateOfServiceRefundRequestRes = VTSRefundRequest.stateOfServiceRefundRequest(2352L, 1961L);
        notes = notes + ("," + stateOfServiceRefundRequestRes);
        long rankRefundRequestRes = VTSRefundRequest.rankRefundRequest(units * 4L + 29L, units * 4L + 23L, units * 5L + 35L, (units % 2L) == 1L);
        score += rankRefundRequestRes;
        boolean enforceRefundRequestLimitRes = VTSRefundRequest.enforceRefundRequestLimit(9.5, 26.1, 47.8);
        if (enforceRefundRequestLimitRes) score += 6L;
        long nextOpenDayRefundRequestDispatchRes = VTSRefundRequestSchedule.nextOpenDayRefundRequestDispatch(1983L, new ArrayList<>(List.of(42L, 59L, 43L, 9L)));
        score += nextOpenDayRefundRequestDispatchRes;
        long excessRefundRequestCabinRes = VTSRefundRequestJob.excessRefundRequestCabin(new ArrayList<>(List.of(26L, 11L, 12L)), 523L);
        score += excessRefundRequestCabinRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsRefundRequestPaxRes = VTSRefundRequestSchedule.missedRunsRefundRequestPax(units * 9L + 15L, units * 8L + 30L);
        score += missedRunsRefundRequestPaxRes;
        long checkRefundRequestHoldMaskRes = VTSRefundRequestValidator.checkRefundRequestHoldMask(units * 7L + 40L, units * 2L + 23L, units * 4L + 9L);
        score += checkRefundRequestHoldMaskRes;
        long screenRefundRequestMileageErrorsRes = VTSRefundRequestValidator.screenRefundRequestMileageErrors(units * 5L + 3L, units * 3L + 10L, units * 1L + 1L);
        score += screenRefundRequestMileageErrorsRes;
        long longestStreakRefundRequestTowRes = VTSRefundRequestJob.longestStreakRefundRequestTow(new ArrayList<>(List.of(29L, 4L, 47L, 30L, 30L)), 2128L);
        score += longestStreakRefundRequestTowRes;
        long unmatchedRefundRequestRes = VTSRefundRequest.unmatchedRefundRequest(new ArrayList<>(List.of(38L, 78L, 82L)), new ArrayList<>(List.of(74L, 70L, 63L, 78L, 83L)), 1523L);
        score += unmatchedRefundRequestRes;
        double ancillaryShareRefundRequestGalleyRes = VTSRefundRequestCalc.ancillaryShareRefundRequestGalley((double) units * 2.75 + 18.6, (double) units * 0.96 + 28.8);
        score += (long) ancillaryShareRefundRequestGalleyRes;
        long checkRefundRequestLoungeMaskRes = VTSRefundRequestValidator.checkRefundRequestLoungeMask(2564L, 2641L);
        score += checkRefundRequestLoungeMaskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateRefundRequestBeltLadderRes = VTSRefundRequestPolicy.rateRefundRequestBeltLadder(2379L, 1861L);
        notes = notes + ("/" + rateRefundRequestBeltLadderRes);
        String windowNowRefundRequestTurnRes = VTSRefundRequestSchedule.windowNowRefundRequestTurn(1019L, 2493L);
        notes = notes + ("/" + windowNowRefundRequestTurnRes);
        String viewRefundRequestCabinRes = VTSRefundRequestMapper.viewRefundRequestCabin(units * 3L + 16L, units * 8L + 35L);
        notes = notes + ("/" + viewRefundRequestCabinRes);
        boolean absorbRefundRequestCabinAcceptsRes = VTSRefundRequestHandler.absorbRefundRequestCabinAccepts("dispatch", 2476L, 1006L);
        if (absorbRefundRequestCabinAcceptsRes) score += 1L;
        String auditRefundRequestRes = VTSRefundRequest.auditRefundRequest("agent", "ops", 1542L, 208L);
        notes = notes + ("/" + auditRefundRequestRes);
        List<Long> apportionRefundRequestLinesRes = VTSRefundRequest.apportionRefundRequestLines(625L, new ArrayList<>(List.of(13L, 27L, 72L)));
        score += apportionRefundRequestLinesRes.size();
        long decodeRefundRequestCouponRes = VTSRefundRequestAdapter.decodeRefundRequestCoupon("SLOTTING");
        score += decodeRefundRequestCouponRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewRefundRequestCargoRes = VTSRefundRequestMapper.viewRefundRequestCargo(units * 4L + 17L, units * 9L + 34L, units * 5L + 13L);
        notes = notes + (";" + viewRefundRequestCargoRes);
        long sampledSumRefundRequestRadarRes = VTSRefundRequestJob.sampledSumRefundRequestRadar(new ArrayList<>(List.of(units * 7L + 15L, units * 7L + 16L, units * 8L + 13L, units * 5L + 33L, units * 1L + 28L)));
        score += sampledSumRefundRequestRadarRes;
        double takeoffMassKgRefundRequestGateRes = VTSRefundRequestCalc.takeoffMassKgRefundRequestGate((double) units * 1.23 + 17.5, (double) units * 1.3 + 18.3, (double) units * 2.77 + 13.9, (double) units * 1.99 + 3.9);
        score += (long) takeoffMassKgRefundRequestGateRes;
        long envelopeSumRefundRequestGalleyRes = VTSRefundRequestAdapter.envelopeSumRefundRequestGalley(new ArrayList<>(List.of(units * 2L + 26L, units * 3L + 34L, units * 2L + 21L, units * 5L + 19L)));
        score += envelopeSumRefundRequestGalleyRes;
        String severityRefundRequestMealRes = VTSRefundRequestAuditHook.severityRefundRequestMeal(caseId + "-c", units * 7L + 19L, units * 2L + 18L);
        notes = notes + (";" + severityRefundRequestMealRes);
        long delayRefundRequestRetryRes = VTSRefundRequest.delayRefundRequestRetry(992L, 307L, 82L);
        score += delayRefundRequestRetryRes;
        long excessRefundRequestLoungeRes = VTSRefundRequestJob.excessRefundRequestLounge(new ArrayList<>(List.of(53L, 56L, 67L, 56L, 19L)), 893L);
        score += excessRefundRequestLoungeRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessRefundRequestRes = VTSRefundRequest.canProcessRefundRequest(2377L, 2700L, 1480L);
        if (canProcessRefundRequestRes) score += 1L;
        long envelopeSumRefundRequestCouponRes = VTSRefundRequestAdapter.envelopeSumRefundRequestCoupon(new ArrayList<>(List.of(units * 4L + 20L, units * 8L + 18L, units * 3L + 35L, units * 6L + 35L)));
        score += envelopeSumRefundRequestCouponRes;
        String stampRefundRequestHoldRes = VTSRefundRequestAuditHook.stampRefundRequestHold(caseId + "-b", caseId + "-a", units * 8L + 33L, units * 1L + 8L);
        notes = notes + ("," + stampRefundRequestHoldRes);
        String absorbRefundRequestStandRes = VTSRefundRequestHandler.absorbRefundRequestStand("remit", 2216L);
        notes = notes + ("|" + absorbRefundRequestStandRes);
        long checkRefundRequestKioskMaskRes = VTSRefundRequestValidator.checkRefundRequestKioskMask(2927L, 489L);
        score += checkRefundRequestKioskMaskRes;
        long stepsPassedRefundRequestRes = VTSRefundRequest.stepsPassedRefundRequest(units * 6L + 28L, new ArrayList<>(List.of(units * 2L + 39L, units * 1L + 14L, units * 7L + 36L, units * 3L + 36L, units * 5L + 14L)));
        score += stepsPassedRefundRequestRes;
        long runningBalanceRefundRequestSlotRes = VTSRefundRequestJob.runningBalanceRefundRequestSlot(new ArrayList<>(List.of(units * 1L + 1L, units * 2L + 29L, units * 9L + 12L, units * 8L + 9L)), units * 3L + 32L);
        score += runningBalanceRefundRequestSlotRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportRefundRequestPalletRes = VTSRefundRequestMapper.exportRefundRequestPallet(units * 8L + 36L, units * 7L + 32L);
        notes = notes + (";" + exportRefundRequestPalletRes);
        List<Long> allocateRefundRequestRes = VTSRefundRequest.allocateRefundRequest(2969L, new ArrayList<>(List.of(59L, 6L, 78L)));
        score += allocateRefundRequestRes.size();
        String gradeRefundRequestUpliftTreeRes = VTSRefundRequestPolicy.gradeRefundRequestUpliftTree(units * 7L + 29L, units * 8L + 2L, units * 9L + 39L);
        notes = notes + ("," + gradeRefundRequestUpliftTreeRes);
        long splitRefundRequestChargeRes = VTSRefundRequest.splitRefundRequestCharge(units * 2L + 9L, units * 3L + 5L, units * 4L + 15L);
        score += splitRefundRequestChargeRes;
        double ancillaryShareRefundRequestFuelRes = VTSRefundRequestCalc.ancillaryShareRefundRequestFuel((double) units * 1.56 + 25.2, (double) units * 2.31 + 27.5);
        score += (long) ancillaryShareRefundRequestFuelRes;
        String negotiateRefundRequestGateRes = VTSRefundRequestAdapter.negotiateRefundRequestGate(387L, "DISPATCH");
        notes = notes + ("," + negotiateRefundRequestGateRes);
        boolean checkRefundRequestGalleyOkRes = VTSRefundRequestValidator.checkRefundRequestGalleyOk(units * 7L + 1L, units * 8L + 2L);
        if (checkRefundRequestGalleyOkRes) score += 5L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowRefundRequestTailRes = VTSRefundRequestSchedule.windowNowRefundRequestTail(units * 9L + 27L, units * 5L + 12L);
        notes = notes + ("/" + windowNowRefundRequestTailRes);
        long tallyRefundRequestKioskWeightRes = VTSRefundRequest.tallyRefundRequestKioskWeight(units * 1L + 15L);
        score += tallyRefundRequestKioskWeightRes;
        long excessRefundRequestBagRes = VTSRefundRequestJob.excessRefundRequestBag(new ArrayList<>(List.of(units * 6L + 34L, units * 2L + 13L, units * 3L + 21L, units * 5L + 23L, units * 6L + 34L)), units * 9L + 31L);
        score += excessRefundRequestBagRes;
        long interpolateRefundRequestRes = VTSRefundRequest.interpolateRefundRequest(units * 1L + 6L);
        score += interpolateRefundRequestRes;
        long sampledSumRefundRequestApronRes = VTSRefundRequestJob.sampledSumRefundRequestApron(new ArrayList<>(List.of(units * 1L + 35L, units * 3L + 35L, units * 5L + 16L, units * 2L + 2L)));
        score += sampledSumRefundRequestApronRes;
        String trailRefundRequestApronRes = VTSRefundRequestAuditHook.trailRefundRequestApron("ops", "desk", 680L, 481L);
        notes = notes + ("/" + trailRefundRequestApronRes);
        String decideRefundRequestStandScoreRes = VTSRefundRequestPolicy.decideRefundRequestStandScore(2948L, 2600L, 2351L);
        notes = notes + ("|" + decideRefundRequestStandScoreRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunRefundRequestDispatchRes = VTSRefundRequestSchedule.nextRunRefundRequestDispatch(2096L);
        score += nextRunRefundRequestDispatchRes;
        double loadFactorPctRefundRequestTaxiRes = VTSRefundRequestCalc.loadFactorPctRefundRequestTaxi((double) units * 1.01 + 13.1, (double) units * 2.98 + 13.8);
        score += (long) loadFactorPctRefundRequestTaxiRes;
        long grantRefundRequestWithinRes = VTSRefundRequest.grantRefundRequestWithin(1245L, 1258L, 23L);
        score += grantRefundRequestWithinRes;
        boolean vetRefundRequestHangarOkRes = VTSRefundRequestValidator.vetRefundRequestHangarOk(2723L, 2172L, 278L);
        if (vetRefundRequestHangarOkRes) score += 5L;
        List<Long> tallyBandsRefundRequestCouponRes = VTSRefundRequestJob.tallyBandsRefundRequestCoupon(new ArrayList<>(List.of(units * 8L + 38L, units * 2L + 6L, units * 5L + 24L, units * 4L + 7L, units * 7L + 26L)));
        score += tallyBandsRefundRequestCouponRes.size();
        long fairShareRefundRequestRes = VTSRefundRequest.fairShareRefundRequest(units * 3L + 12L, units * 4L + 14L);
        score += fairShareRefundRequestRes;
        String respondRefundRequestBagRes = VTSRefundRequestHandler.respondRefundRequestBag("unknown", 2657L);
        notes = notes + ("|" + respondRefundRequestBagRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactRefundRequestBeltAmountRes = VTSRefundRequestHandler.reactRefundRequestBeltAmount("unknown", 1102L, 1368L);
        score += reactRefundRequestBeltAmountRes;
        List<Long> rationRefundRequestRes = VTSRefundRequest.rationRefundRequest(new ArrayList<>(List.of(69L, 54L, 44L)), 2857L);
        score += rationRefundRequestRes.size();
        String severityRefundRequestKioskRes = VTSRefundRequestAuditHook.severityRefundRequestKiosk("desk", 2703L, 1675L);
        notes = notes + ("/" + severityRefundRequestKioskRes);
        String snapshotRefundRequestCouponRes = VTSRefundRequestMapper.snapshotRefundRequestCoupon(units * 3L + 20L, units * 4L + 16L);
        notes = notes + ("," + snapshotRefundRequestCouponRes);
        String viewRefundRequestFuelRes = VTSRefundRequestMapper.viewRefundRequestFuel(units * 3L + 32L, units * 3L + 8L, units * 9L + 33L);
        notes = notes + ("," + viewRefundRequestFuelRes);
        long runningBalanceRefundRequestDispatchRes = VTSRefundRequestJob.runningBalanceRefundRequestDispatch(new ArrayList<>(List.of(units * 3L + 11L, units * 1L + 39L, units * 9L + 9L, units * 8L + 4L, units * 6L + 29L)), units * 5L + 15L);
        score += runningBalanceRefundRequestDispatchRes;
        boolean withinLimitRefundRequestRes = VTSRefundRequest.withinLimitRefundRequest((double) units * 1.44 + 6.7, (double) units * 3.07 + 22.6, (double) units * 3.9 + 25.3);
        if (withinLimitRefundRequestRes) score += 6L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionRefundRequestRes = VTSRefundRequest.apportionRefundRequest(2326L, 2599L, 2829L);
        score += apportionRefundRequestRes;
        long missedRunsRefundRequestFareRes = VTSRefundRequestSchedule.missedRunsRefundRequestFare(units * 5L + 4L, units * 1L + 20L);
        score += missedRunsRefundRequestFareRes;
        List<Long> chunkByLoadRefundRequestApronRes = VTSRefundRequestJob.chunkByLoadRefundRequestApron(new ArrayList<>(List.of(43L, 46L, 36L)), 1529L);
        score += chunkByLoadRefundRequestApronRes.size();
        double takeoffMassKgRefundRequestBoardingRes = VTSRefundRequestCalc.takeoffMassKgRefundRequestBoarding((double) units * 2.91 + 28.5, (double) units * 1.12 + 13.5, (double) units * 2.59 + 21.4, (double) units * 1.94 + 26.6);
        score += (long) takeoffMassKgRefundRequestBoardingRes;
        long prorateRefundRequestDaysRes = VTSRefundRequest.prorateRefundRequestDays(1367L, 1288L, 264L);
        score += prorateRefundRequestDaysRes;
        String wrapRefundRequestBoardingRes = VTSRefundRequestAdapter.wrapRefundRequestBoarding("REROUTE", units * 1L + 18L);
        notes = notes + ("," + wrapRefundRequestBoardingRes);
        String trailRefundRequestCouponRes = VTSRefundRequestAuditHook.trailRefundRequestCoupon("desk", "ops", 1259L, 980L);
        notes = notes + ("," + trailRefundRequestCouponRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadRefundRequestBlockRes = VTSRefundRequestJob.chunkByLoadRefundRequestBlock(new ArrayList<>(List.of(units * 7L + 2L, units * 8L + 14L, units * 7L + 21L, units * 9L + 27L, units * 1L + 23L)), units * 5L + 7L);
        score += chunkByLoadRefundRequestBlockRes.size();
        double deiceFluidLitresRefundRequestHoldRes = VTSRefundRequestCalc.deiceFluidLitresRefundRequestHold((double) units * 3.05 + 22.2, (double) units * 3.77 + 23.4, (double) units * 2.27 + 10.2);
        score += (long) deiceFluidLitresRefundRequestHoldRes;
        long checkRefundRequestHangarMaskRes = VTSRefundRequestValidator.checkRefundRequestHangarMask(units * 2L + 17L, units * 7L + 4L);
        score += checkRefundRequestHangarMaskRes;
        double crewDutyHoursRefundRequestTowRes = VTSRefundRequestCalc.crewDutyHoursRefundRequestTow((double) units * 0.59 + 10.5, (double) units * 2.67 + 29.9, (double) units * 1.11 + 28.1);
        score += (long) crewDutyHoursRefundRequestTowRes;
        String gaugeRefundRequestFillRes = VTSRefundRequest.gaugeRefundRequestFill(units * 2L + 5L, units * 1L + 21L);
        notes = notes + ("|" + gaugeRefundRequestFillRes);
        long sampledSumRefundRequestSectorRes = VTSRefundRequestJob.sampledSumRefundRequestSector(new ArrayList<>(List.of(units * 9L + 11L, units * 9L + 37L, units * 9L + 11L, units * 5L + 26L, units * 5L + 23L)));
        score += sampledSumRefundRequestSectorRes;
        String routeRefundRequestTowScoreRes = VTSRefundRequestPolicy.routeRefundRequestTowScore(511L, 1712L, 548L);
        notes = notes + (";" + routeRefundRequestTowScoreRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenRefundRequestRadarMaskRes = VTSRefundRequestValidator.screenRefundRequestRadarMask(1486L, 148L);
        score += screenRefundRequestRadarMaskRes;
        String classifyRefundRequestLoungeLadderRes = VTSRefundRequestPolicy.classifyRefundRequestLoungeLadder(2739L, 1685L);
        notes = notes + ("|" + classifyRefundRequestLoungeLadderRes);
        long inspectRefundRequestHangarErrorsRes = VTSRefundRequestValidator.inspectRefundRequestHangarErrors(units * 5L + 27L, units * 8L + 24L);
        score += inspectRefundRequestHangarErrorsRes;
        long decodeRefundRequestPaxRes = VTSRefundRequestAdapter.decodeRefundRequestPax("REMITTED");
        score += decodeRefundRequestPaxRes;
        String snapshotRefundRequestApronRes = VTSRefundRequestMapper.snapshotRefundRequestApron(units * 7L + 11L, units * 7L + 6L);
        notes = notes + (";" + snapshotRefundRequestApronRes);
        String receiveRefundRequestBoardingStrictRes = VTSRefundRequestHandler.receiveRefundRequestBoardingStrict("deny", 441L, 12L);
        notes = notes + (";" + receiveRefundRequestBoardingStrictRes);
        String checkpointRefundRequestMealRes = VTSRefundRequestAuditHook.checkpointRefundRequestMeal("agent", 1554L);
        notes = notes + (";" + checkpointRefundRequestMealRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverRefundRequestRes = VTSRefundRequest.carryOverRefundRequest(1821L, 1715L, 650L);
        score += carryOverRefundRequestRes;
        String judgeRefundRequestBlockRes = VTSRefundRequestPolicy.judgeRefundRequestBlock(2196L, 1953L, 2286L);
        notes = notes + (";" + judgeRefundRequestBlockRes);
        long bestOfferRefundRequestRes = VTSRefundRequest.bestOfferRefundRequest(units * 4L + 36L, units * 3L + 40L, (units % 2L) == 1L);
        score += bestOfferRefundRequestRes;
        long missedRunsRefundRequestTailRes = VTSRefundRequestSchedule.missedRunsRefundRequestTail(units * 4L + 27L, units * 3L + 11L);
        score += missedRunsRefundRequestTailRes;
        String stampRefundRequestRes = VTSRefundRequest.stampRefundRequest(caseId + "-b", caseId + "-d", units * 8L + 1L, units * 5L + 27L);
        notes = notes + ("/" + stampRefundRequestRes);
        boolean isDueRefundRequestUpliftRes = VTSRefundRequestSchedule.isDueRefundRequestUplift(units * 5L + 20L, units * 9L + 16L, units * 6L + 38L);
        if (isDueRefundRequestUpliftRes) score += 5L;
        String severityRefundRequestUpliftRes = VTSRefundRequestAuditHook.severityRefundRequestUplift("batch", 352L, 979L);
        notes = notes + ("/" + severityRefundRequestUpliftRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgRefundRequestGateRes = VTSRefundRequestCalc.reserveFuelKgRefundRequestGate((double) units * 3.41 + 19.2, (double) units * 0.72 + 11.6, (double) units * 1.75 + 15.5);
        score += (long) reserveFuelKgRefundRequestGateRes;
        long collapseRepeatsRefundRequestFuelRes = VTSRefundRequestJob.collapseRepeatsRefundRequestFuel(new ArrayList<>(List.of(units * 6L + 5L, units * 5L + 37L, units * 8L + 1L, units * 2L + 7L, units * 5L + 20L)));
        score += collapseRepeatsRefundRequestFuelRes;
        long reconcileRefundRequestRes = VTSRefundRequest.reconcileRefundRequest(new ArrayList<>(List.of(8L, 15L, 2L, 43L)), new ArrayList<>(List.of(16L, 31L, 82L, 1L, 4L)), 1197L);
        score += reconcileRefundRequestRes;
        long absorbRefundRequestCrewAmountRes = VTSRefundRequestHandler.absorbRefundRequestCrewAmount("slotting", 1482L, 2643L);
        score += absorbRefundRequestCrewAmountRes;
        double bagExcessFeeRefundRequestSlotRes = VTSRefundRequestCalc.bagExcessFeeRefundRequestSlot((double) units * 2.38 + 13.6, (double) units * 1.85 + 7.7, (double) units * 2.49 + 24.9, (double) units * 2.93 + 11.8);
        score += (long) bagExcessFeeRefundRequestSlotRes;
        String windowNowRefundRequestUpgradeRes = VTSRefundRequestSchedule.windowNowRefundRequestUpgrade(1841L, 2924L);
        notes = notes + ("," + windowNowRefundRequestUpgradeRes);
        long sampledSumRefundRequestPushbackRes = VTSRefundRequestJob.sampledSumRefundRequestPushback(new ArrayList<>(List.of(units * 9L + 39L, units * 5L + 34L, units * 3L + 25L, units * 6L + 29L, units * 6L + 10L)));
        score += sampledSumRefundRequestPushbackRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowRefundRequestMeanRes = VTSRefundRequest.windowRefundRequestMean(new ArrayList<>(List.of(50L, 64L, 88L, 51L, 50L)), 1842L);
        score += windowRefundRequestMeanRes;
        boolean checkRefundRequestMileageOkRes = VTSRefundRequestValidator.checkRefundRequestMileageOk(1816L, 266L);
        if (checkRefundRequestMileageOkRes) score += 3L;
        String receiveRefundRequestGateStrictRes = VTSRefundRequestHandler.receiveRefundRequestGateStrict("stand", 2889L, 23L);
        notes = notes + ("|" + receiveRefundRequestGateStrictRes);
        String classifyRefundRequestCouponRes = VTSRefundRequestPolicy.classifyRefundRequestCoupon(1134L, 2369L, 1039L);
        notes = notes + (";" + classifyRefundRequestCouponRes);
        long smoothRefundRequestDemandRes = VTSRefundRequest.smoothRefundRequestDemand(new ArrayList<>(List.of(40L, 67L, 27L)));
        score += smoothRefundRequestDemandRes;
        String wrapRefundRequestLoadRes = VTSRefundRequestAdapter.wrapRefundRequestLoad("PUSHBACK", 1150L);
        notes = notes + ("/" + wrapRefundRequestLoadRes);
        String judgeRefundRequestGateLadderRes = VTSRefundRequestPolicy.judgeRefundRequestGateLadder(units * 3L + 26L, units * 8L + 15L);
        notes = notes + ("," + judgeRefundRequestGateLadderRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportRefundRequestFuelRes = VTSRefundRequestMapper.exportRefundRequestFuel(units * 7L + 10L, units * 2L + 7L, units * 9L + 12L);
        notes = notes + ("," + exportRefundRequestFuelRes);
        long dominantRefundRequestLineRes = VTSRefundRequest.dominantRefundRequestLine(new ArrayList<>(List.of(units * 5L + 7L, units * 7L + 18L, units * 2L + 11L, units * 3L + 18L)), new ArrayList<>(List.of(units * 7L + 33L, units * 9L + 28L, units * 1L + 3L)));
        score += dominantRefundRequestLineRes;
        boolean isDueRefundRequestGalleyRes = VTSRefundRequestSchedule.isDueRefundRequestGalley(units * 7L + 36L, units * 3L + 17L, units * 1L + 18L);
        if (isDueRefundRequestGalleyRes) score += 4L;
        String absorbRefundRequestRerouteRes = VTSRefundRequestHandler.absorbRefundRequestReroute("deny", units * 8L + 40L);
        notes = notes + ("|" + absorbRefundRequestRerouteRes);
        List<Long> chunkByLoadRefundRequestRadarRes = VTSRefundRequestJob.chunkByLoadRefundRequestRadar(new ArrayList<>(List.of(83L, 48L, 38L, 48L, 89L)), 853L);
        score += chunkByLoadRefundRequestRadarRes.size();
        long trimmedAverageRefundRequestRes = VTSRefundRequest.trimmedAverageRefundRequest(new ArrayList<>(List.of(58L, 77L, 17L, 78L, 23L)), new ArrayList<>(List.of(28L, 50L, 79L, 10L, 42L)));
        score += trimmedAverageRefundRequestRes;
        double reserveFuelKgRefundRequestTailRes = VTSRefundRequestCalc.reserveFuelKgRefundRequestTail((double) units * 3.84 + 23.3, (double) units * 3.95 + 25.7, (double) units * 0.7 + 24.1);
        score += (long) reserveFuelKgRefundRequestTailRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyRefundRequestHangarScoreRes = VTSRefundRequestPolicy.classifyRefundRequestHangarScore(units * 9L + 27L, units * 9L + 16L, units * 2L + 37L);
        notes = notes + ("|" + classifyRefundRequestHangarScoreRes);
        long parityRefundRequestRes = VTSRefundRequest.parityRefundRequest(units * 6L + 40L);
        score += parityRefundRequestRes;
        long collapseRepeatsRefundRequestGalleyRes = VTSRefundRequestJob.collapseRepeatsRefundRequestGalley(new ArrayList<>(List.of(units * 2L + 17L, units * 7L + 37L, units * 4L + 9L, units * 8L + 34L, units * 3L + 3L)));
        score += collapseRepeatsRefundRequestGalleyRes;
        String checkpointRefundRequestFareRes = VTSRefundRequestAuditHook.checkpointRefundRequestFare("ops", 2782L);
        notes = notes + ("/" + checkpointRefundRequestFareRes);
        long absorbRefundRequestCargoWeightRes = VTSRefundRequestHandler.absorbRefundRequestCargoWeight("remit", 164L, 2869L);
        score += absorbRefundRequestCargoWeightRes;
        long collapseRepeatsRefundRequestSlottingRes = VTSRefundRequestJob.collapseRepeatsRefundRequestSlotting(new ArrayList<>(List.of(units * 3L + 19L, units * 2L + 19L, units * 4L + 40L, units * 3L + 2L, units * 8L + 10L)));
        score += collapseRepeatsRefundRequestSlottingRes;
        String digestRefundRequestWeatherRes = VTSRefundRequestMapper.digestRefundRequestWeather(units * 8L + 14L, units * 9L + 32L, units * 3L + 25L);
        notes = notes + ("," + digestRefundRequestWeatherRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectRefundRequestBagNotesRes = VTSRefundRequestValidator.inspectRefundRequestBagNotes(1456L, 1622L, 472L);
        notes = notes + (";" + inspectRefundRequestBagNotesRes);
        long excessRefundRequestGateRes = VTSRefundRequestJob.excessRefundRequestGate(new ArrayList<>(List.of(69L, 53L, 11L, 52L)), 737L);
        score += excessRefundRequestGateRes;
        double loadFactorPctRefundRequestTowRes = VTSRefundRequestCalc.loadFactorPctRefundRequestTow((double) units * 1.96 + 20.0, (double) units * 0.6 + 15.0);
        score += (long) loadFactorPctRefundRequestTowRes;
        long envelopeSumRefundRequestDispatchRes = VTSRefundRequestAdapter.envelopeSumRefundRequestDispatch(new ArrayList<>(List.of(units * 8L + 32L, units * 3L + 33L, units * 9L + 10L, units * 3L + 9L)));
        score += envelopeSumRefundRequestDispatchRes;
        String gradeRefundRequestCabinScoreRes = VTSRefundRequestPolicy.gradeRefundRequestCabinScore(units * 4L + 37L, units * 8L + 34L, units * 9L + 29L);
        notes = notes + ("|" + gradeRefundRequestCabinScoreRes);
        String gradeRefundRequestManifestLadderRes = VTSRefundRequestPolicy.gradeRefundRequestManifestLadder(2374L, 489L);
        notes = notes + ("/" + gradeRefundRequestManifestLadderRes);
        long envelopeSumRefundRequestLoungeRes = VTSRefundRequestAdapter.envelopeSumRefundRequestLounge(new ArrayList<>(List.of(87L, 53L, 87L)));
        score += envelopeSumRefundRequestLoungeRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageRefundRequestRes = VTSRefundRequest.ageRefundRequest(units * 3L + 31L, units * 1L + 7L);
        score += ageRefundRequestRes;
        String receiveRefundRequestManifestRes = VTSRefundRequestHandler.receiveRefundRequestManifest("remit", 2437L);
        notes = notes + ("/" + receiveRefundRequestManifestRes);
        String encodeRefundRequestBagRes = VTSRefundRequestAdapter.encodeRefundRequestBag(641L);
        notes = notes + ("|" + encodeRefundRequestBagRes);
        long bucketRefundRequestRes = VTSRefundRequest.bucketRefundRequest(units * 7L + 20L, units * 5L + 34L);
        score += bucketRefundRequestRes;
        long longestStreakRefundRequestBlockRes = VTSRefundRequestJob.longestStreakRefundRequestBlock(new ArrayList<>(List.of(11L, 6L, 54L, 72L)), 1171L);
        score += longestStreakRefundRequestBlockRes;
        long screenRefundRequestTaxiMaskRes = VTSRefundRequestValidator.screenRefundRequestTaxiMask(units * 5L + 14L, units * 1L + 9L);
        score += screenRefundRequestTaxiMaskRes;
        String wrapRefundRequestRerouteRes = VTSRefundRequestAdapter.wrapRefundRequestReroute("??", units * 2L + 35L);
        notes = notes + ("/" + wrapRefundRequestRerouteRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleRefundRequestKioskAmountRes = VTSRefundRequestHandler.handleRefundRequestKioskAmount("unknown", 2650L, 1223L);
        score += handleRefundRequestKioskAmountRes;
        long checkRefundRequestPushbackErrorsRes = VTSRefundRequestValidator.checkRefundRequestPushbackErrors(2346L, 2119L);
        score += checkRefundRequestPushbackErrorsRes;
        String screenRefundRequestWeatherVerdictRes = VTSRefundRequestValidator.screenRefundRequestWeatherVerdict(717L, 1299L);
        notes = notes + ("/" + screenRefundRequestWeatherVerdictRes);
        String routeRefundRequestTowRes = VTSRefundRequestPolicy.routeRefundRequestTow(2940L, 2922L, 2734L);
        notes = notes + ("," + routeRefundRequestTowRes);
        String negotiateRefundRequestRerouteRes = VTSRefundRequestAdapter.negotiateRefundRequestReroute(2467L, "LOAD");
        notes = notes + ("|" + negotiateRefundRequestRerouteRes);
        String wrapRefundRequestBagRes = VTSRefundRequestAdapter.wrapRefundRequestBag("HOLD", units * 9L + 24L);
        notes = notes + (";" + wrapRefundRequestBagRes);
        long sampledSumRefundRequestRerouteRes = VTSRefundRequestJob.sampledSumRefundRequestReroute(new ArrayList<>(List.of(units * 5L + 26L, units * 3L + 20L, units * 4L + 7L, units * 5L + 16L, units * 9L + 1L)));
        score += sampledSumRefundRequestRerouteRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // RefundRequest review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryRefundRequestBagRes = VTSRefundRequestMapper.summaryRefundRequestBag(units * 6L + 17L, units * 2L + 13L);
        notes = notes + ("," + summaryRefundRequestBagRes);
        long ladderRefundRequestChargeRes = VTSRefundRequest.ladderRefundRequestCharge(units * 7L + 26L, units * 6L + 7L);
        score += ladderRefundRequestChargeRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewRefundRequest(String caseId, long units) {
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
