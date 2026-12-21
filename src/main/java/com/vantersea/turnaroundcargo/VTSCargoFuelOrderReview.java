package com.vantersea.turnaroundcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoFuelOrder: runs every rule and layer of the entity in steps. */
public final class VTSCargoFuelOrderReview {
    private VTSCargoFuelOrderReview() {}

    // CargoFuelOrder review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoFuelOrderRerouteRes = VTSCargoFuelOrderJob.runningBalanceCargoFuelOrderReroute(new ArrayList<>(List.of(28L, 66L, 5L, 1L)), 2128L);
        score += runningBalanceCargoFuelOrderRerouteRes;
        String severityCargoFuelOrderRadarRes = VTSCargoFuelOrderAuditHook.severityCargoFuelOrderRadar("ops", 1163L, 2134L);
        notes = notes + (";" + severityCargoFuelOrderRadarRes);
        String windowNowCargoFuelOrderRerouteRes = VTSCargoFuelOrderSchedule.windowNowCargoFuelOrderReroute(units * 5L + 16L, units * 9L + 38L);
        notes = notes + ("/" + windowNowCargoFuelOrderRerouteRes);
        String classifyCargoFuelOrderLoadRes = VTSCargoFuelOrder.classifyCargoFuelOrderLoad((double) units * 3.26 + 18.5, (double) units * 1.59 + 23.8, (double) units * 2.44 + 28.9);
        notes = notes + ("," + classifyCargoFuelOrderLoadRes);
        long collapseRepeatsCargoFuelOrderUpliftRes = VTSCargoFuelOrderJob.collapseRepeatsCargoFuelOrderUplift(new ArrayList<>(List.of(60L, 65L, 78L, 5L, 76L)));
        score += collapseRepeatsCargoFuelOrderUpliftRes;
        long decodeCargoFuelOrderMealRes = VTSCargoFuelOrderAdapter.decodeCargoFuelOrderMeal("PUMPED");
        score += decodeCargoFuelOrderMealRes;
        String trailCargoFuelOrderRadarRes = VTSCargoFuelOrderAuditHook.trailCargoFuelOrderRadar("desk", "agent", 902L, 339L);
        notes = notes + (";" + trailCargoFuelOrderRadarRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoFuelOrderHoldNotesRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderHoldNotes(81.9, 717L);
        notes = notes + ("|" + checkCargoFuelOrderHoldNotesRes);
        long escalateCargoFuelOrderRes = VTSCargoFuelOrder.escalateCargoFuelOrder(1307L, 819L);
        score += escalateCargoFuelOrderRes;
        String decideCargoFuelOrderCargoRes = VTSCargoFuelOrderPolicy.decideCargoFuelOrderCargo(653L, 1810L, 2888L);
        notes = notes + (";" + decideCargoFuelOrderCargoRes);
        boolean validateCargoFuelOrderBoardingOkRes = VTSCargoFuelOrderValidator.validateCargoFuelOrderBoardingOk(units * 4L + 37L, units * 3L + 29L);
        if (validateCargoFuelOrderBoardingOkRes) score += 9L;
        long weighCargoFuelOrderPriorityRes = VTSCargoFuelOrder.weighCargoFuelOrderPriority(1829L, 692L, 1967L, false);
        score += weighCargoFuelOrderPriorityRes;
        String exportCargoFuelOrderMealRes = VTSCargoFuelOrderMapper.exportCargoFuelOrderMeal((double) units * 3.13 + 9.9, units * 7L + 20L);
        notes = notes + (";" + exportCargoFuelOrderMealRes);
        String auditCargoFuelOrderCargoRes = VTSCargoFuelOrderAuditHook.auditCargoFuelOrderCargo("desk", "batch", 39L, 2885L);
        notes = notes + ("/" + auditCargoFuelOrderCargoRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCargoFuelOrderMeanRes = VTSCargoFuelOrder.windowCargoFuelOrderMean(new ArrayList<>(List.of(45L, 16L, 57L, 62L)), 2970L);
        score += windowCargoFuelOrderMeanRes;
        long batchCountCargoFuelOrderTaxiRes = VTSCargoFuelOrderJob.batchCountCargoFuelOrderTaxi(new ArrayList<>(List.of(55L, 61L, 71L, 46L, 86L)), 199L);
        score += batchCountCargoFuelOrderTaxiRes;
        long checkCargoFuelOrderDispatchErrorsRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderDispatchErrors((double) units * 1.4 + 21.5, units * 8L + 7L);
        score += checkCargoFuelOrderDispatchErrorsRes;
        String gradeCargoFuelOrderBlockMemberTowRes = VTSCargoFuelOrderPolicy.gradeCargoFuelOrderBlockMemberTow(166L, 2226L, false);
        notes = notes + ("|" + gradeCargoFuelOrderBlockMemberTowRes);
        String rateCargoFuelOrderLoadMemberRes = VTSCargoFuelOrderPolicy.rateCargoFuelOrderLoadMember(units * 8L + 33L, units * 6L + 22L, (units % 2L) == 1L);
        notes = notes + ("," + rateCargoFuelOrderLoadMemberRes);
        String summaryCargoFuelOrderPushbackRes = VTSCargoFuelOrderMapper.summaryCargoFuelOrderPushback((double) units * 3.27 + 24.0, "B2", units * 9L + 13L);
        notes = notes + ("|" + summaryCargoFuelOrderPushbackRes);
        String gradeCargoFuelOrderKioskTreeRes = VTSCargoFuelOrderPolicy.gradeCargoFuelOrderKioskTree(units * 6L + 5L, units * 7L + 17L, units * 2L + 22L);
        notes = notes + ("," + gradeCargoFuelOrderKioskTreeRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long dominantCargoFuelOrderLineRes = VTSCargoFuelOrder.dominantCargoFuelOrderLine(new ArrayList<>(List.of(units * 2L + 30L, units * 4L + 19L, units * 7L + 26L, units * 8L + 38L)), new ArrayList<>(List.of(units * 5L + 11L, units * 1L + 16L, units * 3L + 24L, units * 8L + 2L)));
        score += dominantCargoFuelOrderLineRes;
        double tripFuelKgCargoFuelOrderHangarRes = VTSCargoFuelOrderCalc.tripFuelKgCargoFuelOrderHangar((double) units * 0.87 + 27.1, (double) units * 0.91 + 7.9, (double) units * 1.5 + 10.0, (double) units * 2.99 + 24.3);
        score += (long) tripFuelKgCargoFuelOrderHangarRes;
        long grantCargoFuelOrderWithinRes = VTSCargoFuelOrder.grantCargoFuelOrderWithin(925L, 2447L, 2797L);
        score += grantCargoFuelOrderWithinRes;
        long countOverCargoFuelOrderRes = VTSCargoFuelOrder.countOverCargoFuelOrder(new ArrayList<>(List.of(87L, 20L, 12L, 45L)), 2049L);
        score += countOverCargoFuelOrderRes;
        double bagExcessFeeCargoFuelOrderHoldRes = VTSCargoFuelOrderCalc.bagExcessFeeCargoFuelOrderHold((double) units * 2.03 + 6.5, (double) units * 3.5 + 22.3, (double) units * 2.19 + 24.2, (double) units * 2.29 + 26.0);
        score += (long) bagExcessFeeCargoFuelOrderHoldRes;
        long nextRunCargoFuelOrderRadarRes = VTSCargoFuelOrderSchedule.nextRunCargoFuelOrderRadar(units * 7L + 35L);
        score += nextRunCargoFuelOrderRadarRes;
        long rankCargoFuelOrderRes = VTSCargoFuelOrder.rankCargoFuelOrder(units * 5L + 39L, units * 4L + 31L, units * 4L + 40L, (units % 2L) == 0L);
        score += rankCargoFuelOrderRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoFuelOrderCrewRes = VTSCargoFuelOrderPolicy.routeCargoFuelOrderCrew(units * 7L + 10L, units * 6L + 3L, units * 7L + 36L);
        notes = notes + ("/" + routeCargoFuelOrderCrewRes);
        String encodeCargoFuelOrderTailRes = VTSCargoFuelOrderAdapter.encodeCargoFuelOrderTail(units * 9L + 29L);
        notes = notes + ("|" + encodeCargoFuelOrderTailRes);
        String snapshotCargoFuelOrderBoardingRes = VTSCargoFuelOrderMapper.snapshotCargoFuelOrderBoarding(units * 4L + 21L, "A1");
        notes = notes + ("|" + snapshotCargoFuelOrderBoardingRes);
        long spreadOfCargoFuelOrderBoardingRes = VTSCargoFuelOrderJob.spreadOfCargoFuelOrderBoarding(new ArrayList<>(List.of(units * 6L + 25L, units * 8L + 7L, units * 5L + 16L)));
        score += spreadOfCargoFuelOrderBoardingRes;
        boolean isEligibleCargoFuelOrderRes = VTSCargoFuelOrder.isEligibleCargoFuelOrder(1455L, 1621L, 1391L);
        if (isEligibleCargoFuelOrderRes) score += 7L;
        long runningBalanceCargoFuelOrderGalleyRes = VTSCargoFuelOrderJob.runningBalanceCargoFuelOrderGalley(new ArrayList<>(List.of(89L, 1L, 50L)), 1420L);
        score += runningBalanceCargoFuelOrderGalleyRes;
        double deiceFluidLitresCargoFuelOrderRadarRes = VTSCargoFuelOrderCalc.deiceFluidLitresCargoFuelOrderRadar((double) units * 2.58 + 13.8, (double) units * 2.96 + 5.4, (double) units * 2.23 + 12.9);
        score += (long) deiceFluidLitresCargoFuelOrderRadarRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexCargoFuelOrderRes = VTSCargoFuelOrder.bandIndexCargoFuelOrder(2526L, new ArrayList<>(List.of(67L, 28L, 43L, 40L)));
        score += bandIndexCargoFuelOrderRes;
        long splitCargoFuelOrderFeeRes = VTSCargoFuelOrder.splitCargoFuelOrderFee(1095L, 276L, 338L);
        score += splitCargoFuelOrderFeeRes;
        long missedRunsCargoFuelOrderHangarTowRes = VTSCargoFuelOrderSchedule.missedRunsCargoFuelOrderHangarTow(units * 7L + 29L, units * 1L + 18L);
        score += missedRunsCargoFuelOrderHangarTowRes;
        long checkCargoFuelOrderPalletErrorsRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderPalletErrors(units * 5L + 31L, units * 8L + 11L);
        score += checkCargoFuelOrderPalletErrorsRes;
        String calendarCargoFuelOrderRes = VTSCargoFuelOrder.calendarCargoFuelOrder(units * 8L + 11L, units * 7L + 27L);
        notes = notes + (";" + calendarCargoFuelOrderRes);
        long scoreCargoFuelOrderRes = VTSCargoFuelOrder.scoreCargoFuelOrder(units * 8L + 21L, units * 2L + 7L, units * 7L + 20L, (units % 2L) == 0L);
        score += scoreCargoFuelOrderRes;
        long screenCargoFuelOrderLoungeErrorsRes = VTSCargoFuelOrderValidator.screenCargoFuelOrderLoungeErrors(67.9, 2896L);
        score += screenCargoFuelOrderLoungeErrorsRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCargoFuelOrderRes = VTSCargoFuelOrder.headroomCargoFuelOrder(units * 9L + 33L, units * 8L + 16L);
        score += headroomCargoFuelOrderRes;
        String classifyCargoFuelOrderFuelMemberRes = VTSCargoFuelOrderPolicy.classifyCargoFuelOrderFuelMember(units * 2L + 38L, units * 2L + 29L, (units % 2L) == 0L);
        notes = notes + ("/" + classifyCargoFuelOrderFuelMemberRes);
        long decodeCargoFuelOrderPushbackRes = VTSCargoFuelOrderAdapter.decodeCargoFuelOrderPushback("CABIN");
        score += decodeCargoFuelOrderPushbackRes;
        double ancillaryShareCargoFuelOrderDispatchRes = VTSCargoFuelOrderCalc.ancillaryShareCargoFuelOrderDispatch((double) units * 0.89 + 10.4, (double) units * 1.44 + 26.3);
        score += (long) ancillaryShareCargoFuelOrderDispatchRes;
        boolean checkCargoFuelOrderKioskOkRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderKioskOk(units * 8L + 9L, (double) units * 3.31 + 25.7);
        if (checkCargoFuelOrderKioskOkRes) score += 9L;
        String negotiateCargoFuelOrderPushbackRes = VTSCargoFuelOrderAdapter.negotiateCargoFuelOrderPushback(2742L, "SLOTTING");
        notes = notes + ("," + negotiateCargoFuelOrderPushbackRes);
        String severityCargoFuelOrderFareRes = VTSCargoFuelOrderAuditHook.severityCargoFuelOrderFare(caseId + "-b", units * 8L + 1L, units * 5L + 38L);
        notes = notes + ("/" + severityCargoFuelOrderFareRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoFuelOrderBoardingRes = VTSCargoFuelOrderJob.longestStreakCargoFuelOrderBoarding(new ArrayList<>(List.of(7L, 3L, 35L, 44L)), 226L);
        score += longestStreakCargoFuelOrderBoardingRes;
        long overflowCostCargoFuelOrderRes = VTSCargoFuelOrder.overflowCostCargoFuelOrder(units * 6L + 12L, units * 8L + 37L);
        score += overflowCostCargoFuelOrderRes;
        long nextRunCargoFuelOrderRerouteRes = VTSCargoFuelOrderSchedule.nextRunCargoFuelOrderReroute(units * 9L + 1L);
        score += nextRunCargoFuelOrderRerouteRes;
        String stampCargoFuelOrderTurnRes = VTSCargoFuelOrderAuditHook.stampCargoFuelOrderTurn(caseId + "-b", caseId + "-c", units * 4L + 6L, units * 9L + 14L);
        notes = notes + ("|" + stampCargoFuelOrderTurnRes);
        long envelopeSumCargoFuelOrderFareRes = VTSCargoFuelOrderAdapter.envelopeSumCargoFuelOrderFare(new ArrayList<>(List.of(58L, 90L, 27L)));
        score += envelopeSumCargoFuelOrderFareRes;
        String digestCargoFuelOrderPushbackRes = VTSCargoFuelOrderMapper.digestCargoFuelOrderPushback("A1", units * 7L + 3L);
        notes = notes + ("," + digestCargoFuelOrderPushbackRes);
        String exportCargoFuelOrderTailRes = VTSCargoFuelOrderMapper.exportCargoFuelOrderTail((double) units * 2.25 + 5.3, units * 7L + 5L);
        notes = notes + ("," + exportCargoFuelOrderTailRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> allocateCargoFuelOrderRes = VTSCargoFuelOrder.allocateCargoFuelOrder(1730L, new ArrayList<>(List.of(89L, 56L, 31L, 35L, 8L)));
        score += allocateCargoFuelOrderRes.size();
        long checkCargoFuelOrderTowMaskRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderTowMask(384L, 43.0);
        score += checkCargoFuelOrderTowMaskRes;
        long luhnCargoFuelOrderReferenceRes = VTSCargoFuelOrder.luhnCargoFuelOrderReference(units * 9L + 19L);
        score += luhnCargoFuelOrderReferenceRes;
        long sampledSumCargoFuelOrderPaxRes = VTSCargoFuelOrderJob.sampledSumCargoFuelOrderPax(new ArrayList<>(List.of(89L, 37L, 28L)));
        score += sampledSumCargoFuelOrderPaxRes;
        long envelopeSumCargoFuelOrderWeatherRes = VTSCargoFuelOrderAdapter.envelopeSumCargoFuelOrderWeather(new ArrayList<>(List.of(units * 1L + 14L, units * 3L + 34L, units * 3L + 4L)));
        score += envelopeSumCargoFuelOrderWeatherRes;
        long missedRunsCargoFuelOrderHangarRes = VTSCargoFuelOrderSchedule.missedRunsCargoFuelOrderHangar(1293L, 704L);
        score += missedRunsCargoFuelOrderHangarRes;
        String encodeCargoFuelOrderDeiceRes = VTSCargoFuelOrderAdapter.encodeCargoFuelOrderDeice(1863L);
        notes = notes + ("|" + encodeCargoFuelOrderDeiceRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoFuelOrderSlottingRes = VTSCargoFuelOrderCalc.deiceFluidLitresCargoFuelOrderSlotting((double) units * 3.83 + 18.2, (double) units * 1.65 + 19.5, (double) units * 1.56 + 16.7);
        score += (long) deiceFluidLitresCargoFuelOrderSlottingRes;
        long nextOpenDayCargoFuelOrderRadarRes = VTSCargoFuelOrderSchedule.nextOpenDayCargoFuelOrderRadar(2642L, new ArrayList<>(List.of(88L, 13L, 13L, 83L)));
        score += nextOpenDayCargoFuelOrderRadarRes;
        long respondCargoFuelOrderWeatherWeightRes = VTSCargoFuelOrderHandler.respondCargoFuelOrderWeatherWeight("boarding", units * 8L + 24L, units * 7L + 4L);
        score += respondCargoFuelOrderWeatherWeightRes;
        long collapseRepeatsCargoFuelOrderHangarRes = VTSCargoFuelOrderJob.collapseRepeatsCargoFuelOrderHangar(new ArrayList<>(List.of(61L, 44L, 84L)));
        score += collapseRepeatsCargoFuelOrderHangarRes;
        double turnBufferMinCargoFuelOrderPalletRes = VTSCargoFuelOrderCalc.turnBufferMinCargoFuelOrderPallet((double) units * 3.79 + 27.7, (double) units * 3.16 + 28.4, (double) units * 3.13 + 5.0, (double) units * 3.39 + 20.7);
        score += (long) turnBufferMinCargoFuelOrderPalletRes;
        double crewDutyHoursCargoFuelOrderUpgradeRes = VTSCargoFuelOrderCalc.crewDutyHoursCargoFuelOrderUpgrade((double) units * 3.89 + 22.1, (double) units * 2.06 + 25.9, (double) units * 0.83 + 24.8);
        score += (long) crewDutyHoursCargoFuelOrderUpgradeRes;
        boolean receiveCargoFuelOrderWeatherAcceptsRes = VTSCargoFuelOrderHandler.receiveCargoFuelOrderWeatherAccepts("bag", 2292L, 1648L);
        if (receiveCargoFuelOrderWeatherAcceptsRes) score += 6L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoFuelOrderSlottingRes = VTSCargoFuelOrderAuditHook.checkpointCargoFuelOrderSlotting("batch", 2534L);
        notes = notes + ("|" + checkpointCargoFuelOrderSlottingRes);
        String reactCargoFuelOrderHangarRes = VTSCargoFuelOrderHandler.reactCargoFuelOrderHangar("slot", units * 4L + 34L);
        notes = notes + (";" + reactCargoFuelOrderHangarRes);
        String rateCargoFuelOrderLoadLadderRes = VTSCargoFuelOrderPolicy.rateCargoFuelOrderLoadLadder(units * 2L + 16L, units * 5L + 26L);
        notes = notes + ("," + rateCargoFuelOrderLoadLadderRes);
        String windowForCargoFuelOrderRes = VTSCargoFuelOrder.windowForCargoFuelOrder(units * 5L + 26L, units * 6L + 21L);
        notes = notes + ("," + windowForCargoFuelOrderRes);
        boolean isDueCargoFuelOrderRadarRes = VTSCargoFuelOrderSchedule.isDueCargoFuelOrderRadar(units * 7L + 9L, units * 6L + 32L, units * 4L + 38L);
        if (isDueCargoFuelOrderRadarRes) score += 7L;
        String rateCargoFuelOrderGateScoreRes = VTSCargoFuelOrderPolicy.rateCargoFuelOrderGateScore(units * 2L + 15L, units * 2L + 24L, units * 7L + 11L);
        notes = notes + ("/" + rateCargoFuelOrderGateScoreRes);
        double turnBufferMinCargoFuelOrderManifestRes = VTSCargoFuelOrderCalc.turnBufferMinCargoFuelOrderManifest((double) units * 3.28 + 6.6, (double) units * 1.33 + 9.4, (double) units * 0.8 + 27.9, (double) units * 0.56 + 12.2);
        score += (long) turnBufferMinCargoFuelOrderManifestRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoFuelOrderBoardingRes = VTSCargoFuelOrderJob.runningBalanceCargoFuelOrderBoarding(new ArrayList<>(List.of(units * 6L + 10L, units * 7L + 10L, units * 5L + 17L, units * 1L + 14L)), units * 1L + 4L);
        score += runningBalanceCargoFuelOrderBoardingRes;
        String checkCargoFuelOrderTowVerdictRes = VTSCargoFuelOrderValidator.checkCargoFuelOrderTowVerdict(90.2, 1107L);
        notes = notes + (";" + checkCargoFuelOrderTowVerdictRes);
        long receiveCargoFuelOrderGateWeightRes = VTSCargoFuelOrderHandler.receiveCargoFuelOrderGateWeight("dispatch", 2515L, 325L);
        score += receiveCargoFuelOrderGateWeightRes;
        List<Long> chunkByLoadCargoFuelOrderBeltRes = VTSCargoFuelOrderJob.chunkByLoadCargoFuelOrderBelt(new ArrayList<>(List.of(86L, 67L, 34L, 16L)), 1303L);
        score += chunkByLoadCargoFuelOrderBeltRes.size();
        double turnBufferMinCargoFuelOrderUpgradeRes = VTSCargoFuelOrderCalc.turnBufferMinCargoFuelOrderUpgrade((double) units * 0.95 + 25.3, (double) units * 2.85 + 20.2, (double) units * 3.55 + 29.0, (double) units * 3.43 + 29.6);
        score += (long) turnBufferMinCargoFuelOrderUpgradeRes;
        long checkDigitCargoFuelOrderRes = VTSCargoFuelOrder.checkDigitCargoFuelOrder(units * 5L + 7L);
        score += checkDigitCargoFuelOrderRes;
        List<Long> rationCargoFuelOrderRes = VTSCargoFuelOrder.rationCargoFuelOrder(new ArrayList<>(List.of(35L, 82L, 36L, 71L)), 751L);
        score += rationCargoFuelOrderRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoFuelOrderRampRes = VTSCargoFuelOrderMapper.viewCargoFuelOrderRamp((double) units * 2.29 + 3.7, units * 1L + 12L, "B2");
        notes = notes + ("|" + viewCargoFuelOrderRampRes);
        long nextRunCargoFuelOrderSectorRes = VTSCargoFuelOrderSchedule.nextRunCargoFuelOrderSector(797L);
        score += nextRunCargoFuelOrderSectorRes;
        String judgeCargoFuelOrderMileageRes = VTSCargoFuelOrderPolicy.judgeCargoFuelOrderMileage(1359L, 2210L, 1155L);
        notes = notes + ("," + judgeCargoFuelOrderMileageRes);
        String reactCargoFuelOrderDispatchRes = VTSCargoFuelOrderHandler.reactCargoFuelOrderDispatch("pump", 2087L);
        notes = notes + ("/" + reactCargoFuelOrderDispatchRes);
        String wrapCargoFuelOrderPushbackRes = VTSCargoFuelOrderAdapter.wrapCargoFuelOrderPushback("RAMP", 188L);
        notes = notes + (";" + wrapCargoFuelOrderPushbackRes);
        long pointsLoadingCargoFuelOrderRes = VTSCargoFuelOrder.pointsLoadingCargoFuelOrder(units * 8L + 15L, units * 7L + 36L);
        score += pointsLoadingCargoFuelOrderRes;
        String snapshotCargoFuelOrderWeatherRes = VTSCargoFuelOrderMapper.snapshotCargoFuelOrderWeather(units * 9L + 24L, (double) units * 2.99 + 29.1, "A1");
        notes = notes + ("/" + snapshotCargoFuelOrderWeatherRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCargoFuelOrderPushbackRes = VTSCargoFuelOrderCalc.loadFactorPctCargoFuelOrderPushback((double) units * 3.22 + 24.9, (double) units * 0.71 + 14.2);
        score += (long) loadFactorPctCargoFuelOrderPushbackRes;
        long inspectCargoFuelOrderDispatchMaskRes = VTSCargoFuelOrderValidator.inspectCargoFuelOrderDispatchMask(110.4, 2274L);
        score += inspectCargoFuelOrderDispatchMaskRes;
        long screenCargoFuelOrderManifestErrorsRes = VTSCargoFuelOrderValidator.screenCargoFuelOrderManifestErrors(units * 7L + 36L, (double) units * 0.84 + 23.2);
        score += screenCargoFuelOrderManifestErrorsRes;
        double crewDutyHoursCargoFuelOrderFareRes = VTSCargoFuelOrderCalc.crewDutyHoursCargoFuelOrderFare((double) units * 0.53 + 24.0, (double) units * 2.72 + 4.8, (double) units * 1.15 + 11.9);
        score += (long) crewDutyHoursCargoFuelOrderFareRes;
        String classifyCargoFuelOrderManifestLadderRes = VTSCargoFuelOrderPolicy.classifyCargoFuelOrderManifestLadder(2009L, 2150L);
        notes = notes + ("|" + classifyCargoFuelOrderManifestLadderRes);
        String windowNowCargoFuelOrderTowRes = VTSCargoFuelOrderSchedule.windowNowCargoFuelOrderTow(units * 1L + 13L, units * 2L + 25L);
        notes = notes + ("," + windowNowCargoFuelOrderTowRes);
        boolean validateCargoFuelOrderTaxiOkRes = VTSCargoFuelOrderValidator.validateCargoFuelOrderTaxiOk(units * 2L + 9L, units * 3L + 38L);
        if (validateCargoFuelOrderTaxiOkRes) score += 9L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCargoFuelOrderRes = VTSCargoFuelOrder.approvalForCargoFuelOrder(1571L, 544L);
        score += approvalForCargoFuelOrderRes;
        String encodeCargoFuelOrderKioskRes = VTSCargoFuelOrderAdapter.encodeCargoFuelOrderKiosk(units * 4L + 38L);
        notes = notes + (";" + encodeCargoFuelOrderKioskRes);
        String encodeCargoFuelOrderCrewRes = VTSCargoFuelOrderAdapter.encodeCargoFuelOrderCrew(2886L);
        notes = notes + (";" + encodeCargoFuelOrderCrewRes);
        long receiveCargoFuelOrderBagWeightRes = VTSCargoFuelOrderHandler.receiveCargoFuelOrderBagWeight("unknown", units * 5L + 14L, units * 3L + 1L);
        score += receiveCargoFuelOrderBagWeightRes;
        long tallyCargoFuelOrderCrewWeightRes = VTSCargoFuelOrder.tallyCargoFuelOrderCrewWeight(927L);
        score += tallyCargoFuelOrderCrewWeightRes;
        String absorbCargoFuelOrderMealRes = VTSCargoFuelOrderHandler.absorbCargoFuelOrderMeal("pushback", units * 3L + 37L);
        notes = notes + ("," + absorbCargoFuelOrderMealRes);
        boolean canProcessCargoFuelOrderRes = VTSCargoFuelOrder.canProcessCargoFuelOrder(2180L, 1376L, 713L);
        if (canProcessCargoFuelOrderRes) score += 8L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoFuelOrderBlockRes = VTSCargoFuelOrderAdapter.envelopeSumCargoFuelOrderBlock(new ArrayList<>(List.of(units * 7L + 35L, units * 7L + 17L, units * 5L + 40L, units * 3L + 11L, units * 5L + 40L)));
        score += envelopeSumCargoFuelOrderBlockRes;
        long collapseRepeatsCargoFuelOrderFareRes = VTSCargoFuelOrderJob.collapseRepeatsCargoFuelOrderFare(new ArrayList<>(List.of(units * 4L + 37L, units * 1L + 26L, units * 1L + 8L, units * 1L + 5L, units * 8L + 39L)));
        score += collapseRepeatsCargoFuelOrderFareRes;
        double delayCompensationCargoFuelOrderMileageRes = VTSCargoFuelOrderCalc.delayCompensationCargoFuelOrderMileage((double) units * 2.59 + 25.6, (double) units * 1.02 + 25.7, (double) units * 3.74 + 12.0, (double) units * 3.97 + 14.0, (double) units * 2.73 + 24.7);
        score += (long) delayCompensationCargoFuelOrderMileageRes;
        long steadyBandCargoFuelOrderRes = VTSCargoFuelOrder.steadyBandCargoFuelOrder(units * 4L + 40L, units * 9L + 5L);
        score += steadyBandCargoFuelOrderRes;
        long netDifferenceCargoFuelOrderRes = VTSCargoFuelOrder.netDifferenceCargoFuelOrder(new ArrayList<>(List.of(units * 2L + 8L, units * 1L + 31L, units * 7L + 8L)), new ArrayList<>(List.of(units * 3L + 23L, units * 7L + 25L, units * 2L + 34L, units * 9L + 6L)), units * 9L + 32L);
        score += netDifferenceCargoFuelOrderRes;
        long carryOverCargoFuelOrderRes = VTSCargoFuelOrder.carryOverCargoFuelOrder(1893L, 2084L, 2705L);
        score += carryOverCargoFuelOrderRes;
        String rateCargoFuelOrderSlottingScoreRes = VTSCargoFuelOrderPolicy.rateCargoFuelOrderSlottingScore(units * 5L + 32L, units * 1L + 31L, units * 1L + 21L);
        notes = notes + ("/" + rateCargoFuelOrderSlottingScoreRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCargoFuelOrderRes = VTSCargoFuelOrder.accrueLateCargoFuelOrder(2223L, 1090L);
        score += accrueLateCargoFuelOrderRes;
        long batchCountCargoFuelOrderCouponRes = VTSCargoFuelOrderJob.batchCountCargoFuelOrderCoupon(new ArrayList<>(List.of(54L, 65L, 90L, 42L, 8L)), 996L);
        score += batchCountCargoFuelOrderCouponRes;
        String summaryCargoFuelOrderKioskRes = VTSCargoFuelOrderMapper.summaryCargoFuelOrderKiosk("A1", units * 6L + 11L, (double) units * 3.81 + 26.6);
        notes = notes + ("/" + summaryCargoFuelOrderKioskRes);
        long validateCargoFuelOrderHangarErrorsRes = VTSCargoFuelOrderValidator.validateCargoFuelOrderHangarErrors(79.2, 2565L);
        score += validateCargoFuelOrderHangarErrorsRes;
        String wrapCargoFuelOrderRampRes = VTSCargoFuelOrderAdapter.wrapCargoFuelOrderRamp("TAXI", 272L);
        notes = notes + ("/" + wrapCargoFuelOrderRampRes);
        long envelopeSumCargoFuelOrderSlottingRes = VTSCargoFuelOrderAdapter.envelopeSumCargoFuelOrderSlotting(new ArrayList<>(List.of(units * 3L + 23L, units * 7L + 32L, units * 4L + 34L, units * 6L + 14L, units * 8L + 22L)));
        score += envelopeSumCargoFuelOrderSlottingRes;
        long compoundCargoFuelOrderPenaltyRes = VTSCargoFuelOrder.compoundCargoFuelOrderPenalty(units * 9L + 18L, units * 6L + 18L);
        score += compoundCargoFuelOrderPenaltyRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoFuelOrderGateRes = VTSCargoFuelOrderJob.tallyBandsCargoFuelOrderGate(new ArrayList<>(List.of(61L, 70L, 69L, 6L)));
        score += tallyBandsCargoFuelOrderGateRes.size();
        String decideCargoFuelOrderMealScoreRes = VTSCargoFuelOrderPolicy.decideCargoFuelOrderMealScore(2290L, 2986L, 2426L);
        notes = notes + ("|" + decideCargoFuelOrderMealScoreRes);
        String classifyCargoFuelOrderPaxRes = VTSCargoFuelOrderPolicy.classifyCargoFuelOrderPax(units * 7L + 1L, units * 5L + 2L, units * 8L + 4L);
        notes = notes + ("/" + classifyCargoFuelOrderPaxRes);
        String trailCargoFuelOrderUpliftRes = VTSCargoFuelOrderAuditHook.trailCargoFuelOrderUplift(caseId + "-a", caseId + "-d", units * 3L + 5L, units * 8L + 7L);
        notes = notes + ("/" + trailCargoFuelOrderUpliftRes);
        long nextRunCargoFuelOrderRerouteCargoRes = VTSCargoFuelOrderSchedule.nextRunCargoFuelOrderRerouteCargo(2549L);
        score += nextRunCargoFuelOrderRerouteCargoRes;
        String snapshotCargoFuelOrderRampRes = VTSCargoFuelOrderMapper.snapshotCargoFuelOrderRamp(units * 5L + 35L, (double) units * 1.22 + 14.3, "A1");
        notes = notes + ("," + snapshotCargoFuelOrderRampRes);
        long excessCargoFuelOrderBoardingRes = VTSCargoFuelOrderJob.excessCargoFuelOrderBoarding(new ArrayList<>(List.of(88L, 16L, 82L, 70L)), 932L);
        score += excessCargoFuelOrderBoardingRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoFuelOrderPalletRes = VTSCargoFuelOrderPolicy.routeCargoFuelOrderPallet(2769L, 1301L, 1015L);
        notes = notes + ("|" + routeCargoFuelOrderPalletRes);
        long runningBalanceCargoFuelOrderTailRes = VTSCargoFuelOrderJob.runningBalanceCargoFuelOrderTail(new ArrayList<>(List.of(70L, 7L, 53L, 27L)), 386L);
        score += runningBalanceCargoFuelOrderTailRes;
        long collapseRepeatsCargoFuelOrderDispatchRes = VTSCargoFuelOrderJob.collapseRepeatsCargoFuelOrderDispatch(new ArrayList<>(List.of(units * 6L + 11L, units * 3L + 15L, units * 6L + 27L)));
        score += collapseRepeatsCargoFuelOrderDispatchRes;
        String labelCargoFuelOrderHoldRes = VTSCargoFuelOrderMapper.labelCargoFuelOrderHold("B2", units * 8L + 14L, (double) units * 2.62 + 20.0);
        notes = notes + ("|" + labelCargoFuelOrderHoldRes);
        String exportCargoFuelOrderRadarRes = VTSCargoFuelOrderMapper.exportCargoFuelOrderRadar(units * 2L + 36L, "B2", (double) units * 2.4 + 15.0);
        notes = notes + ("/" + exportCargoFuelOrderRadarRes);
        long absorbCargoFuelOrderTowAmountRes = VTSCargoFuelOrderHandler.absorbCargoFuelOrderTowAmount("unknown", units * 1L + 31L, units * 1L + 16L);
        score += absorbCargoFuelOrderTowAmountRes;
        String classifyCargoFuelOrderPalletRes = VTSCargoFuelOrderPolicy.classifyCargoFuelOrderPallet(units * 5L + 10L, units * 9L + 19L, units * 4L + 18L);
        notes = notes + ("/" + classifyCargoFuelOrderPalletRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCargoFuelOrderPushbackErrorsRes = VTSCargoFuelOrderValidator.screenCargoFuelOrderPushbackErrors(units * 3L + 20L, units * 2L + 14L);
        score += screenCargoFuelOrderPushbackErrorsRes;
        String gradeCargoFuelOrderBlockMemberRes = VTSCargoFuelOrderPolicy.gradeCargoFuelOrderBlockMember(units * 6L + 38L, units * 2L + 2L, (units % 2L) == 1L);
        notes = notes + ("/" + gradeCargoFuelOrderBlockMemberRes);
        String stampCargoFuelOrderRes = VTSCargoFuelOrder.stampCargoFuelOrder("desk", "agent", 1853L, 1564L);
        notes = notes + ("," + stampCargoFuelOrderRes);
        List<Long> tallyBandsCargoFuelOrderFareRes = VTSCargoFuelOrderJob.tallyBandsCargoFuelOrderFare(new ArrayList<>(List.of(units * 3L + 32L, units * 6L + 15L, units * 1L + 33L, units * 7L + 8L)));
        score += tallyBandsCargoFuelOrderFareRes.size();
        String stampCargoFuelOrderDispatchRes = VTSCargoFuelOrderAuditHook.stampCargoFuelOrderDispatch(caseId + "-c", caseId + "-b", units * 1L + 13L, units * 4L + 22L);
        notes = notes + ("|" + stampCargoFuelOrderDispatchRes);
        boolean isDuplicateCargoFuelOrderRes = VTSCargoFuelOrder.isDuplicateCargoFuelOrder(new ArrayList<>(List.of(units * 3L + 1L, units * 4L + 22L, units * 1L + 17L)), units * 9L + 39L, units * 4L + 22L);
        if (isDuplicateCargoFuelOrderRes) score += 8L;
        long missedRunsCargoFuelOrderDispatchRes = VTSCargoFuelOrderSchedule.missedRunsCargoFuelOrderDispatch(1340L, 712L);
        score += missedRunsCargoFuelOrderDispatchRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoFuelOrderRampRes = VTSCargoFuelOrderJob.excessCargoFuelOrderRamp(new ArrayList<>(List.of(units * 7L + 39L, units * 9L + 23L, units * 1L + 21L)), units * 3L + 19L);
        score += excessCargoFuelOrderRampRes;
        long respondCargoFuelOrderGalleyAmountRes = VTSCargoFuelOrderHandler.respondCargoFuelOrderGalleyAmount("invoice", units * 8L + 9L, units * 2L + 28L);
        score += respondCargoFuelOrderGalleyAmountRes;
        String wrapCargoFuelOrderRadarRes = VTSCargoFuelOrderAdapter.wrapCargoFuelOrderRadar("??", units * 7L + 26L);
        notes = notes + ("|" + wrapCargoFuelOrderRadarRes);
        long sampledSumCargoFuelOrderMealRes = VTSCargoFuelOrderJob.sampledSumCargoFuelOrderMeal(new ArrayList<>(List.of(units * 3L + 20L, units * 8L + 20L, units * 4L + 33L, units * 9L + 31L)));
        score += sampledSumCargoFuelOrderMealRes;
        long apportionCargoFuelOrderRes = VTSCargoFuelOrder.apportionCargoFuelOrder(1644L, 1890L, 2489L);
        score += apportionCargoFuelOrderRes;
        double deiceFluidLitresCargoFuelOrderTailRes = VTSCargoFuelOrderCalc.deiceFluidLitresCargoFuelOrderTail((double) units * 1.0 + 2.3, (double) units * 1.49 + 15.9, (double) units * 3.79 + 8.1);
        score += (long) deiceFluidLitresCargoFuelOrderTailRes;
        long nextOpenDayCargoFuelOrderWeatherRes = VTSCargoFuelOrderSchedule.nextOpenDayCargoFuelOrderWeather(1200L, new ArrayList<>(List.of(81L, 30L, 90L)));
        score += nextOpenDayCargoFuelOrderWeatherRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCargoFuelOrderRes = VTSCargoFuelOrder.unmatchedCargoFuelOrder(new ArrayList<>(List.of(22L, 58L, 47L)), new ArrayList<>(List.of(16L, 25L, 39L, 34L, 24L)), 2605L);
        score += unmatchedCargoFuelOrderRes;
        long excessCargoFuelOrderRadarRes = VTSCargoFuelOrderJob.excessCargoFuelOrderRadar(new ArrayList<>(List.of(units * 6L + 16L, units * 8L + 11L, units * 9L + 20L, units * 2L + 8L)), units * 5L + 10L);
        score += excessCargoFuelOrderRadarRes;
        long weighCargoFuelOrderAgingRes = VTSCargoFuelOrder.weighCargoFuelOrderAging(units * 7L + 23L, units * 9L + 30L);
        score += weighCargoFuelOrderAgingRes;
        String digestCargoFuelOrderMealRes = VTSCargoFuelOrderMapper.digestCargoFuelOrderMeal(units * 3L + 19L, (double) units * 1.2 + 23.2, "B2");
        notes = notes + ("," + digestCargoFuelOrderMealRes);
        double yieldPerMileCargoFuelOrderGalleyRes = VTSCargoFuelOrderCalc.yieldPerMileCargoFuelOrderGalley((double) units * 2.18 + 15.0, (double) units * 0.68 + 3.0);
        score += (long) yieldPerMileCargoFuelOrderGalleyRes;
        String handleCargoFuelOrderMealRes = VTSCargoFuelOrderHandler.handleCargoFuelOrderMeal("invoice", 1886L);
        notes = notes + ("/" + handleCargoFuelOrderMealRes);
        List<Long> spreadCargoFuelOrderRes = VTSCargoFuelOrder.spreadCargoFuelOrder(18L, new ArrayList<>(List.of(27L, 89L, 64L, 75L, 77L)));
        score += spreadCargoFuelOrderRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoFuelOrderGalleyRes = VTSCargoFuelOrderJob.sampledSumCargoFuelOrderGalley(new ArrayList<>(List.of(units * 8L + 37L, units * 7L + 24L, units * 6L + 30L, units * 7L + 14L, units * 9L + 5L)));
        score += sampledSumCargoFuelOrderGalleyRes;
        long routeApprovalCargoFuelOrderRes = VTSCargoFuelOrder.routeApprovalCargoFuelOrder(2208L, 661L);
        score += routeApprovalCargoFuelOrderRes;
        double deiceFluidLitresCargoFuelOrderDispatchRes = VTSCargoFuelOrderCalc.deiceFluidLitresCargoFuelOrderDispatch((double) units * 2.36 + 22.1, (double) units * 0.66 + 5.5, (double) units * 2.52 + 29.2);
        score += (long) deiceFluidLitresCargoFuelOrderDispatchRes;
        long locateCargoFuelOrderTwinRes = VTSCargoFuelOrder.locateCargoFuelOrderTwin(new ArrayList<>(List.of(units * 7L + 31L, units * 6L + 14L, units * 4L + 24L)), units * 8L + 5L, units * 7L + 34L);
        score += locateCargoFuelOrderTwinRes;
        double delayCompensationCargoFuelOrderConnectRes = VTSCargoFuelOrderCalc.delayCompensationCargoFuelOrderConnect((double) units * 1.77 + 4.0, (double) units * 2.12 + 4.3, (double) units * 2.92 + 18.1, (double) units * 1.53 + 18.7, (double) units * 3.54 + 21.8);
        score += (long) delayCompensationCargoFuelOrderConnectRes;
        long spreadOfCargoFuelOrderSectorRes = VTSCargoFuelOrderJob.spreadOfCargoFuelOrderSector(new ArrayList<>(List.of(units * 7L + 35L, units * 7L + 2L, units * 4L + 29L, units * 7L + 7L)));
        score += spreadOfCargoFuelOrderSectorRes;
        String rateCargoFuelOrderMileageLadderRes = VTSCargoFuelOrderPolicy.rateCargoFuelOrderMileageLadder(201L, 141L);
        notes = notes + ("|" + rateCargoFuelOrderMileageLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoFuelOrder review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCargoFuelOrderRes = VTSCargoFuelOrder.parityCargoFuelOrder(1175L);
        score += parityCargoFuelOrderRes;
        double ancillaryShareCargoFuelOrderBeltRes = VTSCargoFuelOrderCalc.ancillaryShareCargoFuelOrderBelt((double) units * 2.91 + 7.6, (double) units * 1.84 + 9.0);
        score += (long) ancillaryShareCargoFuelOrderBeltRes;
        long validateCargoFuelOrderPaxErrorsRes = VTSCargoFuelOrderValidator.validateCargoFuelOrderPaxErrors(87.3, 1925L);
        score += validateCargoFuelOrderPaxErrorsRes;
        long forecastCargoFuelOrderRecentRes = VTSCargoFuelOrder.forecastCargoFuelOrderRecent(new ArrayList<>(List.of(68L, 9L, 33L, 69L)));
        score += forecastCargoFuelOrderRecentRes;
        String absorbCargoFuelOrderStandRes = VTSCargoFuelOrderHandler.absorbCargoFuelOrderStand("invoice", units * 9L + 8L);
        notes = notes + ("/" + absorbCargoFuelOrderStandRes);
        String screenCargoFuelOrderDeiceVerdictRes = VTSCargoFuelOrderValidator.screenCargoFuelOrderDeiceVerdict(2578L, 68.0);
        notes = notes + ("|" + screenCargoFuelOrderDeiceVerdictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoFuelOrder(String caseId, long units) {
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
        return trail;
    }
}
