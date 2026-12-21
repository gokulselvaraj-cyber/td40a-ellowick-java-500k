package com.vantersea.revenuecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoRefundRequest: runs every rule and layer of the entity in steps. */
public final class VTSCargoRefundRequestReview {
    private VTSCargoRefundRequestReview() {}

    // CargoRefundRequest review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoRefundRequestLoungeRes = VTSCargoRefundRequestJob.batchCountCargoRefundRequestLounge(new ArrayList<>(List.of(22L, 33L, 44L, 64L)), 1354L);
        score += batchCountCargoRefundRequestLoungeRes;
        double crewDutyHoursCargoRefundRequestManifestRes = VTSCargoRefundRequestCalc.crewDutyHoursCargoRefundRequestManifest((double) units * 3.35 + 27.2, (double) units * 1.12 + 29.8, (double) units * 3.74 + 19.6);
        score += (long) crewDutyHoursCargoRefundRequestManifestRes;
        long averageCargoRefundRequestWeightedRes = VTSCargoRefundRequest.averageCargoRefundRequestWeighted(new ArrayList<>(List.of(21L, 29L, 31L, 31L)), new ArrayList<>(List.of(18L, 11L, 86L, 77L, 74L)));
        score += averageCargoRefundRequestWeightedRes;
        long inspectCargoRefundRequestTailErrorsRes = VTSCargoRefundRequestValidator.inspectCargoRefundRequestTailErrors(units * 2L + 12L, units * 9L + 37L);
        score += inspectCargoRefundRequestTailErrorsRes;
        String classifyCargoRefundRequestTurnRes = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestTurn(units * 3L + 7L, units * 5L + 21L, units * 4L + 15L);
        notes = notes + ("/" + classifyCargoRefundRequestTurnRes);
        boolean vetCargoRefundRequestPaxOkRes = VTSCargoRefundRequestValidator.vetCargoRefundRequestPaxOk(860L, 980L);
        if (vetCargoRefundRequestPaxOkRes) score += 8L;
        long checkCargoRefundRequestFuelErrorsRes = VTSCargoRefundRequestValidator.checkCargoRefundRequestFuelErrors(676L, 2891L);
        score += checkCargoRefundRequestFuelErrorsRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCargoRefundRequestGalleyAmountRes = VTSCargoRefundRequestHandler.absorbCargoRefundRequestGalleyAmount("unknown", 671L, 487L);
        score += absorbCargoRefundRequestGalleyAmountRes;
        long decodeCargoRefundRequestSectorRes = VTSCargoRefundRequestAdapter.decodeCargoRefundRequestSector("TURN");
        score += decodeCargoRefundRequestSectorRes;
        String classifyCargoRefundRequestStandTreeRes = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestStandTree(units * 1L + 39L, units * 4L + 29L, units * 7L + 30L);
        notes = notes + ("|" + classifyCargoRefundRequestStandTreeRes);
        String summaryCargoRefundRequestCouponRes = VTSCargoRefundRequestMapper.summaryCargoRefundRequestCoupon(units * 4L + 33L, units * 5L + 8L);
        notes = notes + ("/" + summaryCargoRefundRequestCouponRes);
        long bestOfferCargoRefundRequestRes = VTSCargoRefundRequest.bestOfferCargoRefundRequest(2390L, 2137L, false);
        score += bestOfferCargoRefundRequestRes;
        double yieldPerMileCargoRefundRequestBagRes = VTSCargoRefundRequestCalc.yieldPerMileCargoRefundRequestBag((double) units * 3.19 + 25.5, (double) units * 3.68 + 13.2);
        score += (long) yieldPerMileCargoRefundRequestBagRes;
        long excessCargoRefundRequestBeltRes = VTSCargoRefundRequestJob.excessCargoRefundRequestBelt(new ArrayList<>(List.of(48L, 19L, 33L)), 313L);
        score += excessCargoRefundRequestBeltRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoRefundRequestLoungeVerdictRes = VTSCargoRefundRequestValidator.checkCargoRefundRequestLoungeVerdict(1630L, 2077L);
        notes = notes + ("/" + checkCargoRefundRequestLoungeVerdictRes);
        long decodeCargoRefundRequestBlockRes = VTSCargoRefundRequestAdapter.decodeCargoRefundRequestBlock("DENIED");
        score += decodeCargoRefundRequestBlockRes;
        String rateCargoRefundRequestCrewTreeRes = VTSCargoRefundRequestPolicy.rateCargoRefundRequestCrewTree(units * 6L + 22L, units * 5L + 20L, units * 9L + 23L);
        notes = notes + (";" + rateCargoRefundRequestCrewTreeRes);
        long nextRunCargoRefundRequestGalleyRes = VTSCargoRefundRequestSchedule.nextRunCargoRefundRequestGalley(units * 9L + 28L);
        score += nextRunCargoRefundRequestGalleyRes;
        boolean isEligibleCargoRefundRequestRes = VTSCargoRefundRequest.isEligibleCargoRefundRequest(1282L, 424L, 1034L);
        if (isEligibleCargoRefundRequestRes) score += 8L;
        long longestStreakCargoRefundRequestGalleyRes = VTSCargoRefundRequestJob.longestStreakCargoRefundRequestGalley(new ArrayList<>(List.of(units * 9L + 8L, units * 9L + 17L, units * 7L + 38L, units * 3L + 38L)), units * 3L + 20L);
        score += longestStreakCargoRefundRequestGalleyRes;
        boolean respondCargoRefundRequestConnectAcceptsRes = VTSCargoRefundRequestHandler.respondCargoRefundRequestConnectAccepts("remit", units * 6L + 36L, units * 4L + 40L);
        if (respondCargoRefundRequestConnectAcceptsRes) score += 7L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoRefundRequestHoldRes = VTSCargoRefundRequestPolicy.gradeCargoRefundRequestHold(717L, 637L, 50L);
        notes = notes + ("," + gradeCargoRefundRequestHoldRes);
        long spreadOfCargoRefundRequestFuelRes = VTSCargoRefundRequestJob.spreadOfCargoRefundRequestFuel(new ArrayList<>(List.of(67L, 14L, 44L, 31L, 60L)));
        score += spreadOfCargoRefundRequestFuelRes;
        String exportCargoRefundRequestDeiceRes = VTSCargoRefundRequestMapper.exportCargoRefundRequestDeice(units * 6L + 33L, units * 1L + 17L);
        notes = notes + ("/" + exportCargoRefundRequestDeiceRes);
        double reserveFuelKgCargoRefundRequestMealRes = VTSCargoRefundRequestCalc.reserveFuelKgCargoRefundRequestMeal((double) units * 3.8 + 20.9, (double) units * 0.81 + 5.1, (double) units * 1.01 + 19.4);
        score += (long) reserveFuelKgCargoRefundRequestMealRes;
        long backoffCargoRefundRequestRes = VTSCargoRefundRequest.backoffCargoRefundRequest(1539L, 2447L, 1834L);
        score += backoffCargoRefundRequestRes;
        long excessCargoRefundRequestCouponRes = VTSCargoRefundRequestJob.excessCargoRefundRequestCoupon(new ArrayList<>(List.of(units * 6L + 39L, units * 1L + 33L, units * 2L + 31L, units * 9L + 6L)), units * 9L + 8L);
        score += excessCargoRefundRequestCouponRes;
        long nextRunCargoRefundRequestApronRes = VTSCargoRefundRequestSchedule.nextRunCargoRefundRequestApron(2172L);
        score += nextRunCargoRefundRequestApronRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCargoRefundRequestDelayRes = VTSCargoRefundRequest.penaltyCargoRefundRequestDelay(120L, 2314L);
        score += penaltyCargoRefundRequestDelayRes;
        double loadFactorPctCargoRefundRequestCabinRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestCabin((double) units * 1.96 + 22.0, (double) units * 2.95 + 22.7);
        score += (long) loadFactorPctCargoRefundRequestCabinRes;
        List<Long> allocateCargoRefundRequestRes = VTSCargoRefundRequest.allocateCargoRefundRequest(1491L, new ArrayList<>(List.of(19L, 81L, 28L, 49L, 4L)));
        score += allocateCargoRefundRequestRes.size();
        String snapshotCargoRefundRequestUpgradeRes = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestUpgrade(units * 4L + 21L, units * 7L + 20L);
        notes = notes + ("|" + snapshotCargoRefundRequestUpgradeRes);
        boolean canProcessCargoRefundRequestRes = VTSCargoRefundRequest.canProcessCargoRefundRequest(units * 9L + 5L, units * 5L + 29L, units * 9L + 18L);
        if (canProcessCargoRefundRequestRes) score += 3L;
        String snapshotCargoRefundRequestPaxRes = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestPax(units * 9L + 24L, units * 9L + 16L);
        notes = notes + (";" + snapshotCargoRefundRequestPaxRes);
        String rateCargoRefundRequestLoungeLadderRes = VTSCargoRefundRequestPolicy.rateCargoRefundRequestLoungeLadder(units * 1L + 35L, units * 2L + 8L);
        notes = notes + ("/" + rateCargoRefundRequestLoungeLadderRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoRefundRequestHoldRes = VTSCargoRefundRequestAdapter.decodeCargoRefundRequestHold("LOAD");
        score += decodeCargoRefundRequestHoldRes;
        long spreadOfCargoRefundRequestFuelDeiceRes = VTSCargoRefundRequestJob.spreadOfCargoRefundRequestFuelDeice(new ArrayList<>(List.of(units * 3L + 13L, units * 3L + 39L, units * 3L + 13L, units * 9L + 1L, units * 1L + 23L)));
        score += spreadOfCargoRefundRequestFuelDeiceRes;
        long pointsLoadingCargoRefundRequestRes = VTSCargoRefundRequest.pointsLoadingCargoRefundRequest(units * 8L + 28L, units * 1L + 2L);
        score += pointsLoadingCargoRefundRequestRes;
        long envelopeSumCargoRefundRequestFuelRes = VTSCargoRefundRequestAdapter.envelopeSumCargoRefundRequestFuel(new ArrayList<>(List.of(units * 8L + 35L, units * 3L + 35L, units * 1L + 10L)));
        score += envelopeSumCargoRefundRequestFuelRes;
        String stampCargoRefundRequestSectorRes = VTSCargoRefundRequestAuditHook.stampCargoRefundRequestSector("ops", "desk", 2927L, 2072L);
        notes = notes + ("," + stampCargoRefundRequestSectorRes);
        long batchCountCargoRefundRequestDispatchRes = VTSCargoRefundRequestJob.batchCountCargoRefundRequestDispatch(new ArrayList<>(List.of(10L, 36L, 28L, 21L, 84L)), 2211L);
        score += batchCountCargoRefundRequestDispatchRes;
        long spreadOfCargoRefundRequestBoardingRes = VTSCargoRefundRequestJob.spreadOfCargoRefundRequestBoarding(new ArrayList<>(List.of(units * 4L + 3L, units * 3L + 24L, units * 1L + 18L, units * 6L + 40L)));
        score += spreadOfCargoRefundRequestBoardingRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoRefundRequestSectorRes = VTSCargoRefundRequestAuditHook.checkpointCargoRefundRequestSector("ops", 1159L);
        notes = notes + ("/" + checkpointCargoRefundRequestSectorRes);
        double loadFactorPctCargoRefundRequestWeatherRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestWeather((double) units * 3.78 + 25.3, (double) units * 2.69 + 15.6);
        score += (long) loadFactorPctCargoRefundRequestWeatherRes;
        long staggerCargoRefundRequestRes = VTSCargoRefundRequest.staggerCargoRefundRequest(units * 6L + 29L, units * 8L + 38L, units * 8L + 15L);
        score += staggerCargoRefundRequestRes;
        double tripFuelKgCargoRefundRequestKioskRes = VTSCargoRefundRequestCalc.tripFuelKgCargoRefundRequestKiosk((double) units * 0.57 + 20.8, (double) units * 3.14 + 5.0, (double) units * 3.6 + 11.9, (double) units * 1.75 + 3.9);
        score += (long) tripFuelKgCargoRefundRequestKioskRes;
        long countSwitchesCargoRefundRequestRes = VTSCargoRefundRequest.countSwitchesCargoRefundRequest(new ArrayList<>(List.of(units * 7L + 6L, units * 8L + 5L, units * 3L + 7L)));
        score += countSwitchesCargoRefundRequestRes;
        boolean isDueCargoRefundRequestDispatchRes = VTSCargoRefundRequestSchedule.isDueCargoRefundRequestDispatch(units * 2L + 25L, units * 4L + 3L, units * 7L + 28L);
        if (isDueCargoRefundRequestDispatchRes) score += 3L;
        String decideCargoRefundRequestTaxiScoreRes = VTSCargoRefundRequestPolicy.decideCargoRefundRequestTaxiScore(units * 1L + 30L, units * 3L + 22L, units * 9L + 33L);
        notes = notes + ("/" + decideCargoRefundRequestTaxiScoreRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoRefundRequestTowMaskRes = VTSCargoRefundRequestValidator.inspectCargoRefundRequestTowMask(322L, 335L);
        score += inspectCargoRefundRequestTowMaskRes;
        String judgeCargoRefundRequestHangarRes = VTSCargoRefundRequestPolicy.judgeCargoRefundRequestHangar(units * 6L + 28L, units * 4L + 16L, units * 7L + 1L);
        notes = notes + ("," + judgeCargoRefundRequestHangarRes);
        long validateCargoRefundRequestPushbackErrorsRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestPushbackErrors(225L, 115L);
        score += validateCargoRefundRequestPushbackErrorsRes;
        String checkCargoRefundRequestDispatchNotesRes = VTSCargoRefundRequestValidator.checkCargoRefundRequestDispatchNotes(units * 7L + 37L, units * 1L + 6L);
        notes = notes + ("," + checkCargoRefundRequestDispatchNotesRes);
        long missedRunsCargoRefundRequestDispatchRes = VTSCargoRefundRequestSchedule.missedRunsCargoRefundRequestDispatch(1033L, 2847L);
        score += missedRunsCargoRefundRequestDispatchRes;
        long envelopeSumCargoRefundRequestMileageRes = VTSCargoRefundRequestAdapter.envelopeSumCargoRefundRequestMileage(new ArrayList<>(List.of(units * 3L + 33L, units * 7L + 25L, units * 4L + 1L, units * 8L + 15L)));
        score += envelopeSumCargoRefundRequestMileageRes;
        long validateCargoRefundRequestRadarErrorsRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestRadarErrors(1221L, 2897L);
        score += validateCargoRefundRequestRadarErrorsRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountCargoRefundRequestRes = VTSCargoRefundRequest.discountCargoRefundRequest(2010L, 703L, false);
        score += discountCargoRefundRequestRes;
        long absorbCargoRefundRequestPaxAmountRes = VTSCargoRefundRequestHandler.absorbCargoRefundRequestPaxAmount("remit", 1452L, 26L);
        score += absorbCargoRefundRequestPaxAmountRes;
        List<Long> tallyBandsCargoRefundRequestHangarRes = VTSCargoRefundRequestJob.tallyBandsCargoRefundRequestHangar(new ArrayList<>(List.of(units * 4L + 11L, units * 7L + 27L, units * 7L + 30L, units * 4L + 20L, units * 4L + 18L)));
        score += tallyBandsCargoRefundRequestHangarRes.size();
        String summaryCargoRefundRequestDispatchRes = VTSCargoRefundRequestMapper.summaryCargoRefundRequestDispatch(units * 7L + 22L, units * 9L + 22L);
        notes = notes + ("," + summaryCargoRefundRequestDispatchRes);
        String labelCargoRefundRequestDispatchRes = VTSCargoRefundRequestMapper.labelCargoRefundRequestDispatch(units * 7L + 29L, units * 4L + 27L);
        notes = notes + ("/" + labelCargoRefundRequestDispatchRes);
        long windowCargoRefundRequestMeanRes = VTSCargoRefundRequest.windowCargoRefundRequestMean(new ArrayList<>(List.of(units * 5L + 12L, units * 9L + 5L, units * 2L + 35L, units * 4L + 29L)), units * 3L + 11L);
        score += windowCargoRefundRequestMeanRes;
        String rateCargoRefundRequestDispatchRes = VTSCargoRefundRequestPolicy.rateCargoRefundRequestDispatch(units * 4L + 36L, units * 2L + 7L, units * 7L + 3L);
        notes = notes + ("," + rateCargoRefundRequestDispatchRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCargoRefundRequestMileageRes = VTSCargoRefundRequestCalc.yieldPerMileCargoRefundRequestMileage((double) units * 2.37 + 14.7, (double) units * 0.69 + 8.7);
        score += (long) yieldPerMileCargoRefundRequestMileageRes;
        long stepsPassedCargoRefundRequestRes = VTSCargoRefundRequest.stepsPassedCargoRefundRequest(996L, new ArrayList<>(List.of(21L, 72L, 71L, 5L, 89L)));
        score += stepsPassedCargoRefundRequestRes;
        long sampledSumCargoRefundRequestGateRes = VTSCargoRefundRequestJob.sampledSumCargoRefundRequestGate(new ArrayList<>(List.of(units * 2L + 13L, units * 4L + 28L, units * 4L + 37L, units * 6L + 26L, units * 9L + 32L)));
        score += sampledSumCargoRefundRequestGateRes;
        long runningBalanceCargoRefundRequestDispatchRes = VTSCargoRefundRequestJob.runningBalanceCargoRefundRequestDispatch(new ArrayList<>(List.of(units * 6L + 20L, units * 9L + 6L, units * 9L + 5L, units * 5L + 34L)), units * 4L + 31L);
        score += runningBalanceCargoRefundRequestDispatchRes;
        double crewDutyHoursCargoRefundRequestSlotRes = VTSCargoRefundRequestCalc.crewDutyHoursCargoRefundRequestSlot((double) units * 2.05 + 18.9, (double) units * 2.58 + 4.5, (double) units * 2.51 + 2.9);
        score += (long) crewDutyHoursCargoRefundRequestSlotRes;
        long envelopeSumCargoRefundRequestGateRes = VTSCargoRefundRequestAdapter.envelopeSumCargoRefundRequestGate(new ArrayList<>(List.of(45L, 87L, 81L, 30L, 33L)));
        score += envelopeSumCargoRefundRequestGateRes;
        String hysteresisCargoRefundRequestRes = VTSCargoRefundRequest.hysteresisCargoRefundRequest(units * 5L + 27L, caseId + "-a");
        notes = notes + ("/" + hysteresisCargoRefundRequestRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCargoRefundRequestSlottingMaskRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestSlottingMask(units * 5L + 2L, units * 7L + 10L);
        score += validateCargoRefundRequestSlottingMaskRes;
        boolean inspectCargoRefundRequestBeltOkRes = VTSCargoRefundRequestValidator.inspectCargoRefundRequestBeltOk(1845L, 451L);
        if (inspectCargoRefundRequestBeltOkRes) score += 2L;
        String respondCargoRefundRequestTowRes = VTSCargoRefundRequestHandler.respondCargoRefundRequestTow("pax", units * 2L + 16L);
        notes = notes + ("," + respondCargoRefundRequestTowRes);
        long ladderCargoRefundRequestChargeRes = VTSCargoRefundRequest.ladderCargoRefundRequestCharge(units * 7L + 18L, units * 7L + 25L);
        score += ladderCargoRefundRequestChargeRes;
        long interpolateCargoRefundRequestRes = VTSCargoRefundRequest.interpolateCargoRefundRequest(1796L);
        score += interpolateCargoRefundRequestRes;
        long missedRunsCargoRefundRequestCouponRes = VTSCargoRefundRequestSchedule.missedRunsCargoRefundRequestCoupon(435L, 1058L);
        score += missedRunsCargoRefundRequestCouponRes;
        double deiceFluidLitresCargoRefundRequestMileageRes = VTSCargoRefundRequestCalc.deiceFluidLitresCargoRefundRequestMileage((double) units * 1.21 + 14.8, (double) units * 1.62 + 18.6, (double) units * 1.19 + 8.4);
        score += (long) deiceFluidLitresCargoRefundRequestMileageRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoRefundRequestApronGalleyRes = VTSCargoRefundRequestSchedule.nextRunCargoRefundRequestApronGalley(units * 7L + 29L);
        score += nextRunCargoRefundRequestApronGalleyRes;
        String classifyCargoRefundRequestRadarLadderRes = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestRadarLadder(1621L, 471L);
        notes = notes + ("/" + classifyCargoRefundRequestRadarLadderRes);
        boolean reactCargoRefundRequestTurnAcceptsRes = VTSCargoRefundRequestHandler.reactCargoRefundRequestTurnAccepts("approve", 1494L, 861L);
        if (reactCargoRefundRequestTurnAcceptsRes) score += 5L;
        String encodeCargoRefundRequestRadarRes = VTSCargoRefundRequestAdapter.encodeCargoRefundRequestRadar(1825L);
        notes = notes + ("/" + encodeCargoRefundRequestRadarRes);
        String decideCargoRefundRequestCrewScoreRes = VTSCargoRefundRequestPolicy.decideCargoRefundRequestCrewScore(units * 2L + 13L, units * 2L + 18L, units * 1L + 6L);
        notes = notes + ("," + decideCargoRefundRequestCrewScoreRes);
        String absorbCargoRefundRequestUpgradeRes = VTSCargoRefundRequestHandler.absorbCargoRefundRequestUpgrade("unknown", 1916L);
        notes = notes + (";" + absorbCargoRefundRequestUpgradeRes);
        boolean isDuplicateCargoRefundRequestRes = VTSCargoRefundRequest.isDuplicateCargoRefundRequest(new ArrayList<>(List.of(84L, 62L, 70L, 59L)), 1679L, 385L);
        if (isDuplicateCargoRefundRequestRes) score += 1L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoRefundRequestManifestRes = VTSCargoRefundRequestJob.sampledSumCargoRefundRequestManifest(new ArrayList<>(List.of(units * 5L + 4L, units * 5L + 39L, units * 3L + 13L, units * 6L + 28L)));
        score += sampledSumCargoRefundRequestManifestRes;
        String checkCargoRefundRequestRadarNotesRes = VTSCargoRefundRequestValidator.checkCargoRefundRequestRadarNotes(units * 8L + 4L, units * 8L + 5L);
        notes = notes + ("|" + checkCargoRefundRequestRadarNotesRes);
        String receiveCargoRefundRequestCargoRes = VTSCargoRefundRequestHandler.receiveCargoRefundRequestCargo("unknown", 135L);
        notes = notes + ("," + receiveCargoRefundRequestCargoRes);
        String stampCargoRefundRequestFareRes = VTSCargoRefundRequestAuditHook.stampCargoRefundRequestFare(caseId + "-b", caseId + "-b", units * 5L + 6L, units * 8L + 18L);
        notes = notes + ("/" + stampCargoRefundRequestFareRes);
        String encodeCargoRefundRequestPushbackRes = VTSCargoRefundRequestAdapter.encodeCargoRefundRequestPushback(2766L);
        notes = notes + ("," + encodeCargoRefundRequestPushbackRes);
        String windowForCargoRefundRequestRes = VTSCargoRefundRequest.windowForCargoRefundRequest(1348L, 0L);
        notes = notes + ("/" + windowForCargoRefundRequestRes);
        long overflowCostCargoRefundRequestRes = VTSCargoRefundRequest.overflowCostCargoRefundRequest(1744L, 385L);
        score += overflowCostCargoRefundRequestRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoRefundRequestTaxiRes = VTSCargoRefundRequestJob.chunkByLoadCargoRefundRequestTaxi(new ArrayList<>(List.of(67L, 50L, 16L, 66L, 79L)), 1752L);
        score += chunkByLoadCargoRefundRequestTaxiRes.size();
        String decideCargoRefundRequestConnectRes = VTSCargoRefundRequestPolicy.decideCargoRefundRequestConnect(2959L, 2329L, 812L);
        notes = notes + (";" + decideCargoRefundRequestConnectRes);
        String trailCargoRefundRequestKioskRes = VTSCargoRefundRequestAuditHook.trailCargoRefundRequestKiosk("desk", "batch", 1638L, 1442L);
        notes = notes + ("," + trailCargoRefundRequestKioskRes);
        long validateCargoRefundRequestTaxiErrorsRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestTaxiErrors(units * 1L + 17L, units * 1L + 31L);
        score += validateCargoRefundRequestTaxiErrorsRes;
        long validateCargoRefundRequestRerouteErrorsRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestRerouteErrors(1434L, 2819L);
        score += validateCargoRefundRequestRerouteErrorsRes;
        String calendarCargoRefundRequestRes = VTSCargoRefundRequest.calendarCargoRefundRequest(291L, 5L);
        notes = notes + (";" + calendarCargoRefundRequestRes);
        long screenCargoRefundRequestTurnErrorsRes = VTSCargoRefundRequestValidator.screenCargoRefundRequestTurnErrors(units * 2L + 7L, units * 8L + 11L);
        score += screenCargoRefundRequestTurnErrorsRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoRefundRequestUpliftRes = VTSCargoRefundRequestAdapter.negotiateCargoRefundRequestUplift(1243L, "RADAR");
        notes = notes + ("|" + negotiateCargoRefundRequestUpliftRes);
        long longestStreakCargoRefundRequestApronRes = VTSCargoRefundRequestJob.longestStreakCargoRefundRequestApron(new ArrayList<>(List.of(units * 8L + 32L, units * 8L + 32L, units * 9L + 38L, units * 6L + 25L)), units * 1L + 39L);
        score += longestStreakCargoRefundRequestApronRes;
        long missedRunsCargoRefundRequestGalleyRes = VTSCargoRefundRequestSchedule.missedRunsCargoRefundRequestGalley(2133L, 29L);
        score += missedRunsCargoRefundRequestGalleyRes;
        long unmatchedCargoRefundRequestRes = VTSCargoRefundRequest.unmatchedCargoRefundRequest(new ArrayList<>(List.of(units * 7L + 35L, units * 4L + 12L, units * 1L + 26L, units * 5L + 18L, units * 5L + 38L)), new ArrayList<>(List.of(units * 5L + 39L, units * 2L + 26L, units * 7L + 13L, units * 9L + 17L, units * 3L + 27L)), units * 7L + 33L);
        score += unmatchedCargoRefundRequestRes;
        String slotForCargoRefundRequestRes = VTSCargoRefundRequest.slotForCargoRefundRequest(786L, 6L);
        notes = notes + ("," + slotForCargoRefundRequestRes);
        String windowNowCargoRefundRequestPalletRes = VTSCargoRefundRequestSchedule.windowNowCargoRefundRequestPallet(units * 8L + 20L, units * 4L + 26L);
        notes = notes + ("/" + windowNowCargoRefundRequestPalletRes);
        long decodeCargoRefundRequestRadarRes = VTSCargoRefundRequestAdapter.decodeCargoRefundRequestRadar("SLOTTING");
        score += decodeCargoRefundRequestRadarRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoRefundRequestRes = VTSCargoRefundRequest.trimmedAverageCargoRefundRequest(new ArrayList<>(List.of(45L, 45L, 42L, 34L)), new ArrayList<>(List.of(23L, 34L, 80L)));
        score += trimmedAverageCargoRefundRequestRes;
        long quoteCargoRefundRequestDispatchWeightRes = VTSCargoRefundRequest.quoteCargoRefundRequestDispatchWeight(1810L);
        score += quoteCargoRefundRequestDispatchWeightRes;
        boolean isDueCargoRefundRequestTurnRes = VTSCargoRefundRequestSchedule.isDueCargoRefundRequestTurn(1122L, 1809L, 389L);
        if (isDueCargoRefundRequestTurnRes) score += 3L;
        List<Long> chunkByLoadCargoRefundRequestSectorRes = VTSCargoRefundRequestJob.chunkByLoadCargoRefundRequestSector(new ArrayList<>(List.of(units * 6L + 1L, units * 5L + 25L, units * 6L + 5L, units * 9L + 28L, units * 4L + 39L)), units * 8L + 29L);
        score += chunkByLoadCargoRefundRequestSectorRes.size();
        String classifyCargoRefundRequestLoadRes = VTSCargoRefundRequest.classifyCargoRefundRequestLoad((double) units * 3.61 + 16.7, (double) units * 3.05 + 5.0, (double) units * 1.18 + 5.5);
        notes = notes + (";" + classifyCargoRefundRequestLoadRes);
        String viewCargoRefundRequestBlockRes = VTSCargoRefundRequestMapper.viewCargoRefundRequestBlock(units * 7L + 22L, units * 7L + 14L);
        notes = notes + ("," + viewCargoRefundRequestBlockRes);
        String negotiateCargoRefundRequestPaxRes = VTSCargoRefundRequestAdapter.negotiateCargoRefundRequestPax(597L, "UPGRADE");
        notes = notes + ("|" + negotiateCargoRefundRequestPaxRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCargoRefundRequestRes = VTSCargoRefundRequest.steadyBandCargoRefundRequest(1430L, 774L);
        score += steadyBandCargoRefundRequestRes;
        String negotiateCargoRefundRequestGalleyRes = VTSCargoRefundRequestAdapter.negotiateCargoRefundRequestGalley(1687L, "FUEL");
        notes = notes + ("," + negotiateCargoRefundRequestGalleyRes);
        long decodeCargoRefundRequestLoungeRes = VTSCargoRefundRequestAdapter.decodeCargoRefundRequestLounge("TAXI");
        score += decodeCargoRefundRequestLoungeRes;
        boolean inspectCargoRefundRequestHoldOkRes = VTSCargoRefundRequestValidator.inspectCargoRefundRequestHoldOk(2587L, 2245L);
        if (inspectCargoRefundRequestHoldOkRes) score += 4L;
        double delayCompensationCargoRefundRequestGalleyRes = VTSCargoRefundRequestCalc.delayCompensationCargoRefundRequestGalley((double) units * 1.59 + 23.8, (double) units * 3.32 + 18.4, (double) units * 0.51 + 23.8, (double) units * 0.59 + 24.2, (double) units * 3.63 + 23.5);
        score += (long) delayCompensationCargoRefundRequestGalleyRes;
        List<Long> tallyBandsCargoRefundRequestBeltRes = VTSCargoRefundRequestJob.tallyBandsCargoRefundRequestBelt(new ArrayList<>(List.of(units * 8L + 37L, units * 1L + 21L, units * 6L + 23L, units * 2L + 24L, units * 2L + 16L)));
        score += tallyBandsCargoRefundRequestBeltRes.size();
        long nextRunCargoRefundRequestTowRes = VTSCargoRefundRequestSchedule.nextRunCargoRefundRequestTow(units * 8L + 28L);
        score += nextRunCargoRefundRequestTowRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoRefundRequestManifestRes = VTSCargoRefundRequestJob.chunkByLoadCargoRefundRequestManifest(new ArrayList<>(List.of(69L, 45L, 81L, 68L)), 2066L);
        score += chunkByLoadCargoRefundRequestManifestRes.size();
        long nextOpenDayCargoRefundRequestStandRes = VTSCargoRefundRequestSchedule.nextOpenDayCargoRefundRequestStand(1761L, new ArrayList<>(List.of(44L, 36L, 8L, 44L, 62L)));
        score += nextOpenDayCargoRefundRequestStandRes;
        long sampledSumCargoRefundRequestDispatchRes = VTSCargoRefundRequestJob.sampledSumCargoRefundRequestDispatch(new ArrayList<>(List.of(units * 3L + 22L, units * 9L + 28L, units * 8L + 1L)));
        score += sampledSumCargoRefundRequestDispatchRes;
        String labelCargoRefundRequestTailRes = VTSCargoRefundRequestMapper.labelCargoRefundRequestTail(units * 4L + 21L, units * 8L + 11L);
        notes = notes + (";" + labelCargoRefundRequestTailRes);
        String respondCargoRefundRequestFuelStrictRes = VTSCargoRefundRequestHandler.respondCargoRefundRequestFuelStrict("meal", 2611L, 32L);
        notes = notes + (";" + respondCargoRefundRequestFuelStrictRes);
        double loadFactorPctCargoRefundRequestBeltRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestBelt((double) units * 1.95 + 29.3, (double) units * 0.75 + 26.0);
        score += (long) loadFactorPctCargoRefundRequestBeltRes;
        String classifyCargoRefundRequestGateRes = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestGate(units * 8L + 10L, units * 7L + 38L, units * 8L + 27L);
        notes = notes + ("/" + classifyCargoRefundRequestGateRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoRefundRequestFuelRes = VTSCargoRefundRequestAdapter.negotiateCargoRefundRequestFuel(143L, "TAXI");
        notes = notes + ("," + negotiateCargoRefundRequestFuelRes);
        long parityCargoRefundRequestRes = VTSCargoRefundRequest.parityCargoRefundRequest(units * 2L + 27L);
        score += parityCargoRefundRequestRes;
        double reserveFuelKgCargoRefundRequestApronRes = VTSCargoRefundRequestCalc.reserveFuelKgCargoRefundRequestApron((double) units * 0.6 + 19.4, (double) units * 1.54 + 24.5, (double) units * 2.75 + 17.3);
        score += (long) reserveFuelKgCargoRefundRequestApronRes;
        String decideCargoRefundRequestLoadTreeRes = VTSCargoRefundRequestPolicy.decideCargoRefundRequestLoadTree(2455L, 1716L, 2422L);
        notes = notes + (";" + decideCargoRefundRequestLoadTreeRes);
        double deiceFluidLitresCargoRefundRequestPalletRes = VTSCargoRefundRequestCalc.deiceFluidLitresCargoRefundRequestPallet((double) units * 3.41 + 6.4, (double) units * 1.01 + 6.2, (double) units * 3.33 + 10.3);
        score += (long) deiceFluidLitresCargoRefundRequestPalletRes;
        long steppedPenaltyCargoRefundRequestRes = VTSCargoRefundRequest.steppedPenaltyCargoRefundRequest(2638L, 1697L);
        score += steppedPenaltyCargoRefundRequestRes;
        long handleCargoRefundRequestBeltWeightRes = VTSCargoRefundRequestHandler.handleCargoRefundRequestBeltWeight("deny", 2757L, 1324L);
        score += handleCargoRefundRequestBeltWeightRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoRefundRequestBagRes = VTSCargoRefundRequestCalc.delayCompensationCargoRefundRequestBag((double) units * 2.41 + 16.3, (double) units * 2.5 + 16.0, (double) units * 2.68 + 5.8, (double) units * 2.6 + 12.4, (double) units * 3.54 + 7.5);
        score += (long) delayCompensationCargoRefundRequestBagRes;
        String validateCargoRefundRequestSlotVerdictRes = VTSCargoRefundRequestValidator.validateCargoRefundRequestSlotVerdict(362L, 985L);
        notes = notes + ("," + validateCargoRefundRequestSlotVerdictRes);
        long smoothCargoRefundRequestDemandRes = VTSCargoRefundRequest.smoothCargoRefundRequestDemand(new ArrayList<>(List.of(11L, 36L, 25L, 54L)));
        score += smoothCargoRefundRequestDemandRes;
        String severityCargoRefundRequestDispatchRes = VTSCargoRefundRequestAuditHook.severityCargoRefundRequestDispatch(caseId + "-a", units * 2L + 14L, units * 8L + 2L);
        notes = notes + ("|" + severityCargoRefundRequestDispatchRes);
        boolean enforceCargoRefundRequestLimitRes = VTSCargoRefundRequest.enforceCargoRefundRequestLimit(2.5, 76.2, 106.1);
        if (enforceCargoRefundRequestLimitRes) score += 3L;
        List<Long> chunkByLoadCargoRefundRequestSlottingRes = VTSCargoRefundRequestJob.chunkByLoadCargoRefundRequestSlotting(new ArrayList<>(List.of(47L, 39L, 82L, 46L, 29L)), 892L);
        score += chunkByLoadCargoRefundRequestSlottingRes.size();
        long reactCargoRefundRequestCabinWeightRes = VTSCargoRefundRequestHandler.reactCargoRefundRequestCabinWeight("approve", 620L, 1939L);
        score += reactCargoRefundRequestCabinWeightRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCargoRefundRequestApronFactorRes = VTSCargoRefundRequest.tallyCargoRefundRequestApronFactor(2822L);
        score += tallyCargoRefundRequestApronFactorRes;
        String judgeCargoRefundRequestDispatchScoreRes = VTSCargoRefundRequestPolicy.judgeCargoRefundRequestDispatchScore(units * 2L + 9L, units * 8L + 25L, units * 4L + 5L);
        notes = notes + ("," + judgeCargoRefundRequestDispatchScoreRes);
        String auditCargoRefundRequestWeatherRes = VTSCargoRefundRequestAuditHook.auditCargoRefundRequestWeather("batch", "ops", 2511L, 848L);
        notes = notes + ("|" + auditCargoRefundRequestWeatherRes);
        double loadFactorPctCargoRefundRequestSectorRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestSector((double) units * 3.11 + 13.9, (double) units * 2.36 + 20.8);
        score += (long) loadFactorPctCargoRefundRequestSectorRes;
        String severityCargoRefundRequestBoardingRes = VTSCargoRefundRequestAuditHook.severityCargoRefundRequestBoarding(caseId + "-a", units * 7L + 30L, units * 6L + 26L);
        notes = notes + ("," + severityCargoRefundRequestBoardingRes);
        long runningBalanceCargoRefundRequestBoardingRes = VTSCargoRefundRequestJob.runningBalanceCargoRefundRequestBoarding(new ArrayList<>(List.of(units * 1L + 14L, units * 3L + 24L, units * 9L + 33L)), units * 7L + 28L);
        score += runningBalanceCargoRefundRequestBoardingRes;
        boolean vetCargoRefundRequestApronOkRes = VTSCargoRefundRequestValidator.vetCargoRefundRequestApronOk(1634L, 1847L);
        if (vetCargoRefundRequestApronOkRes) score += 1L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoRefundRequestSlotWeightRes = VTSCargoRefundRequestHandler.handleCargoRefundRequestSlotWeight("approve", units * 5L + 19L, units * 1L + 17L);
        score += handleCargoRefundRequestSlotWeightRes;
        long headroomCargoRefundRequestRes = VTSCargoRefundRequest.headroomCargoRefundRequest(units * 8L + 20L, units * 9L + 35L);
        score += headroomCargoRefundRequestRes;
        long carryOverCargoRefundRequestRes = VTSCargoRefundRequest.carryOverCargoRefundRequest(2493L, 2494L, 2461L);
        score += carryOverCargoRefundRequestRes;
        String classifyCargoRefundRequestGateManifestRes = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestGateManifest(units * 3L + 13L, units * 6L + 35L, units * 5L + 13L);
        notes = notes + ("," + classifyCargoRefundRequestGateManifestRes);
        long forecastCargoRefundRequestRecentRes = VTSCargoRefundRequest.forecastCargoRefundRequestRecent(new ArrayList<>(List.of(13L, 73L, 48L, 47L, 27L)));
        score += forecastCargoRefundRequestRecentRes;
        String stateOfServiceCargoRefundRequestRes = VTSCargoRefundRequest.stateOfServiceCargoRefundRequest(units * 5L + 38L, units * 4L + 26L);
        notes = notes + ("/" + stateOfServiceCargoRefundRequestRes);
        List<Long> rationCargoRefundRequestRes = VTSCargoRefundRequest.rationCargoRefundRequest(new ArrayList<>(List.of(3L, 90L, 84L)), 1639L);
        score += rationCargoRefundRequestRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoRefundRequestPalletRes = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestPallet(units * 9L + 7L, units * 8L + 19L);
        notes = notes + ("," + snapshotCargoRefundRequestPalletRes);
        long priceCargoRefundRequestCabinFactorRes = VTSCargoRefundRequest.priceCargoRefundRequestCabinFactor(units * 9L + 10L);
        score += priceCargoRefundRequestCabinFactorRes;
        String snapshotCargoRefundRequestSectorRes = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestSector(units * 5L + 19L, units * 4L + 25L);
        notes = notes + ("," + snapshotCargoRefundRequestSectorRes);
        double loadFactorPctCargoRefundRequestMealRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestMeal((double) units * 2.63 + 2.1, (double) units * 1.92 + 22.4);
        score += (long) loadFactorPctCargoRefundRequestMealRes;
        long runningBalanceCargoRefundRequestApronRes = VTSCargoRefundRequestJob.runningBalanceCargoRefundRequestApron(new ArrayList<>(List.of(units * 4L + 28L, units * 3L + 28L, units * 4L + 10L, units * 9L + 22L, units * 3L + 22L)), units * 3L + 26L);
        score += runningBalanceCargoRefundRequestApronRes;
        String gradeCargoRefundRequestGateMemberRes = VTSCargoRefundRequestPolicy.gradeCargoRefundRequestGateMember(units * 5L + 32L, units * 2L + 18L, (units % 2L) == 1L);
        notes = notes + ("|" + gradeCargoRefundRequestGateMemberRes);
        String summaryCargoRefundRequestBagRes = VTSCargoRefundRequestMapper.summaryCargoRefundRequestBag(units * 7L + 27L, units * 9L + 37L);
        notes = notes + ("|" + summaryCargoRefundRequestBagRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoRefundRequestBagScoreRes = VTSCargoRefundRequestPolicy.judgeCargoRefundRequestBagScore(units * 9L + 37L, units * 3L + 30L, units * 9L + 30L);
        notes = notes + (";" + judgeCargoRefundRequestBagScoreRes);
        String absorbCargoRefundRequestCouponRes = VTSCargoRefundRequestHandler.absorbCargoRefundRequestCoupon("coupon", 2380L);
        notes = notes + (";" + absorbCargoRefundRequestCouponRes);
        String severityCargoRefundRequestApronRes = VTSCargoRefundRequestAuditHook.severityCargoRefundRequestApron(caseId + "-c", units * 4L + 18L, units * 9L + 9L);
        notes = notes + ("/" + severityCargoRefundRequestApronRes);
        long routeApprovalCargoRefundRequestRes = VTSCargoRefundRequest.routeApprovalCargoRefundRequest(units * 7L + 17L, units * 9L + 1L);
        score += routeApprovalCargoRefundRequestRes;
        long spreadOfCargoRefundRequestUpgradeRes = VTSCargoRefundRequestJob.spreadOfCargoRefundRequestUpgrade(new ArrayList<>(List.of(units * 3L + 5L, units * 3L + 5L, units * 7L + 27L, units * 5L + 40L)));
        score += spreadOfCargoRefundRequestUpgradeRes;
        String snapshotCargoRefundRequestTaxiRes = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestTaxi(units * 8L + 11L, units * 2L + 21L);
        notes = notes + ("|" + snapshotCargoRefundRequestTaxiRes);
        long nextRunCargoRefundRequestGateRes = VTSCargoRefundRequestSchedule.nextRunCargoRefundRequestGate(units * 4L + 30L);
        score += nextRunCargoRefundRequestGateRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoRefundRequest review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCargoRefundRequestKeyRes = VTSCargoRefundRequest.modularCargoRefundRequestKey(2022L);
        score += modularCargoRefundRequestKeyRes;
        double loadFactorPctCargoRefundRequestLoungeRes = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestLounge((double) units * 2.09 + 19.8, (double) units * 2.64 + 8.5);
        score += (long) loadFactorPctCargoRefundRequestLoungeRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoRefundRequest(String caseId, long units) {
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
