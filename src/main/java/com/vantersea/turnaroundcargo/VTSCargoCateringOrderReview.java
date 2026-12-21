package com.vantersea.turnaroundcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoCateringOrder: runs every rule and layer of the entity in steps. */
public final class VTSCargoCateringOrderReview {
    private VTSCargoCateringOrderReview() {}

    // CargoCateringOrder review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoCateringOrderRampRes = VTSCargoCateringOrderMapper.snapshotCargoCateringOrderRamp(units * 2L + 34L, units * 5L + 1L);
        notes = notes + ("|" + snapshotCargoCateringOrderRampRes);
        String routeCargoCateringOrderRampTreeRes = VTSCargoCateringOrderPolicy.routeCargoCateringOrderRampTree(1748L, 1865L, 1611L);
        notes = notes + ("|" + routeCargoCateringOrderRampTreeRes);
        long nextRunCargoCateringOrderDispatchRes = VTSCargoCateringOrderSchedule.nextRunCargoCateringOrderDispatch(1743L);
        score += nextRunCargoCateringOrderDispatchRes;
        boolean isDueCargoCateringOrderDeiceRes = VTSCargoCateringOrderSchedule.isDueCargoCateringOrderDeice(units * 4L + 2L, units * 2L + 39L, units * 5L + 29L);
        if (isDueCargoCateringOrderDeiceRes) score += 1L;
        String windowNowCargoCateringOrderPaxRes = VTSCargoCateringOrderSchedule.windowNowCargoCateringOrderPax(1657L, 2332L);
        notes = notes + ("|" + windowNowCargoCateringOrderPaxRes);
        long runningBalanceCargoCateringOrderHangarRes = VTSCargoCateringOrderJob.runningBalanceCargoCateringOrderHangar(new ArrayList<>(List.of(units * 1L + 11L, units * 6L + 34L, units * 8L + 24L, units * 4L + 2L)), units * 9L + 35L);
        score += runningBalanceCargoCateringOrderHangarRes;
        String wrapCargoCateringOrderCargoRes = VTSCargoCateringOrderAdapter.wrapCargoCateringOrderCargo("SECTOR", 114L);
        notes = notes + (";" + wrapCargoCateringOrderCargoRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoCateringOrderMealRes = VTSCargoCateringOrderAdapter.encodeCargoCateringOrderMeal(units * 9L + 8L);
        notes = notes + (";" + encodeCargoCateringOrderMealRes);
        long batchCountCargoCateringOrderLoungeRes = VTSCargoCateringOrderJob.batchCountCargoCateringOrderLounge(new ArrayList<>(List.of(11L, 30L, 60L, 79L, 57L)), 334L);
        score += batchCountCargoCateringOrderLoungeRes;
        long sampledSumCargoCateringOrderFuelRes = VTSCargoCateringOrderJob.sampledSumCargoCateringOrderFuel(new ArrayList<>(List.of(units * 9L + 38L, units * 9L + 38L, units * 8L + 26L)));
        score += sampledSumCargoCateringOrderFuelRes;
        double deiceFluidLitresCargoCateringOrderKioskRes = VTSCargoCateringOrderCalc.deiceFluidLitresCargoCateringOrderKiosk((double) units * 0.73 + 12.9, (double) units * 1.29 + 18.5, (double) units * 3.04 + 3.4);
        score += (long) deiceFluidLitresCargoCateringOrderKioskRes;
        long compoundCargoCateringOrderPenaltyRes = VTSCargoCateringOrder.compoundCargoCateringOrderPenalty(1793L, 2478L);
        score += compoundCargoCateringOrderPenaltyRes;
        long longestStreakCargoCateringOrderHoldRes = VTSCargoCateringOrderJob.longestStreakCargoCateringOrderHold(new ArrayList<>(List.of(units * 6L + 19L, units * 6L + 31L, units * 8L + 4L)), units * 2L + 11L);
        score += longestStreakCargoCateringOrderHoldRes;
        long roundedPriceCargoCateringOrderRes = VTSCargoCateringOrder.roundedPriceCargoCateringOrder(units * 7L + 15L, units * 3L + 25L, (units % 2L) == 0L);
        score += roundedPriceCargoCateringOrderRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoCateringOrderApronRes = VTSCargoCateringOrderAdapter.decodeCargoCateringOrderApron("APRON");
        score += decodeCargoCateringOrderApronRes;
        long checkDigitCargoCateringOrderRes = VTSCargoCateringOrder.checkDigitCargoCateringOrder(55L);
        score += checkDigitCargoCateringOrderRes;
        String severityCargoCateringOrderConnectRes = VTSCargoCateringOrderAuditHook.severityCargoCateringOrderConnect("ops", 2948L, 380L);
        notes = notes + ("|" + severityCargoCateringOrderConnectRes);
        String inspectCargoCateringOrderRadarNotesRes = VTSCargoCateringOrderValidator.inspectCargoCateringOrderRadarNotes(1439L, 434L);
        notes = notes + ("/" + inspectCargoCateringOrderRadarNotesRes);
        String viewCargoCateringOrderFuelRes = VTSCargoCateringOrderMapper.viewCargoCateringOrderFuel(units * 2L + 22L, units * 6L + 6L, units * 6L + 9L);
        notes = notes + ("|" + viewCargoCateringOrderFuelRes);
        long handleCargoCateringOrderRadarAmountRes = VTSCargoCateringOrderHandler.handleCargoCateringOrderRadarAmount("cancel", units * 2L + 18L, units * 3L + 35L);
        score += handleCargoCateringOrderRadarAmountRes;
        long decayedCargoCateringOrderBalanceRes = VTSCargoCateringOrder.decayedCargoCateringOrderBalance(1204L, 1490L);
        score += decayedCargoCateringOrderBalanceRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoCateringOrderUpliftRes = VTSCargoCateringOrderSchedule.nextOpenDayCargoCateringOrderUplift(units * 9L + 34L, new ArrayList<>(List.of(units * 1L + 8L, units * 3L + 25L, units * 6L + 24L)));
        score += nextOpenDayCargoCateringOrderUpliftRes;
        long handleCargoCateringOrderTailAmountRes = VTSCargoCateringOrderHandler.handleCargoCateringOrderTailAmount("prepare", 722L, 879L);
        score += handleCargoCateringOrderTailAmountRes;
        double delayCompensationCargoCateringOrderConnectRes = VTSCargoCateringOrderCalc.delayCompensationCargoCateringOrderConnect((double) units * 2.06 + 12.6, (double) units * 2.31 + 6.5, (double) units * 3.39 + 24.9, (double) units * 3.79 + 5.7, (double) units * 2.01 + 13.1);
        score += (long) delayCompensationCargoCateringOrderConnectRes;
        long rankCargoCateringOrderRes = VTSCargoCateringOrder.rankCargoCateringOrder(887L, 410L, 2535L, true);
        score += rankCargoCateringOrderRes;
        boolean validateCargoCateringOrderGateOkRes = VTSCargoCateringOrderValidator.validateCargoCateringOrderGateOk(units * 4L + 11L, units * 2L + 26L);
        if (validateCargoCateringOrderGateOkRes) score += 6L;
        long envelopeSumCargoCateringOrderCrewRes = VTSCargoCateringOrderAdapter.envelopeSumCargoCateringOrderCrew(new ArrayList<>(List.of(units * 5L + 23L, units * 4L + 24L, units * 3L + 35L, units * 8L + 10L, units * 1L + 8L)));
        score += envelopeSumCargoCateringOrderCrewRes;
        String trailCargoCateringOrderBagRes = VTSCargoCateringOrderAuditHook.trailCargoCateringOrderBag(caseId + "-c", caseId + "-a", units * 1L + 32L, units * 2L + 9L);
        notes = notes + ("/" + trailCargoCateringOrderBagRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoCateringOrderSlottingRes = VTSCargoCateringOrderAuditHook.checkpointCargoCateringOrderSlotting("ops", 1150L);
        notes = notes + ("/" + checkpointCargoCateringOrderSlottingRes);
        String screenCargoCateringOrderBoardingNotesRes = VTSCargoCateringOrderValidator.screenCargoCateringOrderBoardingNotes(units * 9L + 7L, units * 5L + 27L, units * 8L + 4L);
        notes = notes + (";" + screenCargoCateringOrderBoardingNotesRes);
        List<Long> tallyBandsCargoCateringOrderMealRes = VTSCargoCateringOrderJob.tallyBandsCargoCateringOrderMeal(new ArrayList<>(List.of(88L, 44L, 34L, 17L, 44L)));
        score += tallyBandsCargoCateringOrderMealRes.size();
        boolean flagRepeatCargoCateringOrderRes = VTSCargoCateringOrder.flagRepeatCargoCateringOrder(new ArrayList<>(List.of(units * 1L + 25L, units * 5L + 8L, units * 7L + 19L)), units * 8L + 14L, units * 7L + 40L);
        if (flagRepeatCargoCateringOrderRes) score += 1L;
        long vetCargoCateringOrderCouponErrorsRes = VTSCargoCateringOrderValidator.vetCargoCateringOrderCouponErrors(1338L, 2104L, 45L);
        score += vetCargoCateringOrderCouponErrorsRes;
        String encodeCargoCateringOrderLoadPalletRes = VTSCargoCateringOrderAdapter.encodeCargoCateringOrderLoadPallet(1319L);
        notes = notes + (";" + encodeCargoCateringOrderLoadPalletRes);
        long apportionCargoCateringOrderRes = VTSCargoCateringOrder.apportionCargoCateringOrder(59L, 118L, 704L);
        score += apportionCargoCateringOrderRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCargoCateringOrderRes = VTSCargoCateringOrder.hysteresisCargoCateringOrder(units * 9L + 38L, caseId + "-a");
        notes = notes + (";" + hysteresisCargoCateringOrderRes);
        long modularCargoCateringOrderKeyRes = VTSCargoCateringOrder.modularCargoCateringOrderKey(2867L);
        score += modularCargoCateringOrderKeyRes;
        String exportCargoCateringOrderPaxRes = VTSCargoCateringOrderMapper.exportCargoCateringOrderPax(units * 2L + 38L, units * 9L + 22L, units * 7L + 24L);
        notes = notes + (";" + exportCargoCateringOrderPaxRes);
        String stampCargoCateringOrderDispatchRes = VTSCargoCateringOrderAuditHook.stampCargoCateringOrderDispatch("desk", "desk", 252L, 131L);
        notes = notes + (";" + stampCargoCateringOrderDispatchRes);
        long batchCountCargoCateringOrderRadarRes = VTSCargoCateringOrderJob.batchCountCargoCateringOrderRadar(new ArrayList<>(List.of(35L, 13L, 69L)), 1700L);
        score += batchCountCargoCateringOrderRadarRes;
        long netDifferenceCargoCateringOrderRes = VTSCargoCateringOrder.netDifferenceCargoCateringOrder(new ArrayList<>(List.of(units * 2L + 4L, units * 3L + 31L, units * 5L + 9L, units * 2L + 22L)), new ArrayList<>(List.of(units * 4L + 14L, units * 8L + 28L, units * 9L + 39L, units * 8L + 40L)), units * 7L + 30L);
        score += netDifferenceCargoCateringOrderRes;
        boolean inspectCargoCateringOrderCrewOkRes = VTSCargoCateringOrderValidator.inspectCargoCateringOrderCrewOk(2440L, 1434L, 2701L);
        if (inspectCargoCateringOrderCrewOkRes) score += 8L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoCateringOrderCouponTreeRes = VTSCargoCateringOrderPolicy.rateCargoCateringOrderCouponTree(1338L, 252L, 2007L);
        notes = notes + ("/" + rateCargoCateringOrderCouponTreeRes);
        boolean vetCargoCateringOrderDispatchOkRes = VTSCargoCateringOrderValidator.vetCargoCateringOrderDispatchOk(2280L, 499L);
        if (vetCargoCateringOrderDispatchOkRes) score += 2L;
        long vetCargoCateringOrderRampErrorsRes = VTSCargoCateringOrderValidator.vetCargoCateringOrderRampErrors(500L, 2373L);
        score += vetCargoCateringOrderRampErrorsRes;
        long missedRunsCargoCateringOrderCabinRes = VTSCargoCateringOrderSchedule.missedRunsCargoCateringOrderCabin(units * 9L + 10L, units * 8L + 5L);
        score += missedRunsCargoCateringOrderCabinRes;
        long spreadOfCargoCateringOrderBoardingRes = VTSCargoCateringOrderJob.spreadOfCargoCateringOrderBoarding(new ArrayList<>(List.of(units * 2L + 29L, units * 7L + 14L, units * 2L + 6L)));
        score += spreadOfCargoCateringOrderBoardingRes;
        String validateCargoCateringOrderSlottingVerdictRes = VTSCargoCateringOrderValidator.validateCargoCateringOrderSlottingVerdict(units * 6L + 23L, units * 8L + 9L);
        notes = notes + ("/" + validateCargoCateringOrderSlottingVerdictRes);
        long batchCountCargoCateringOrderCabinRes = VTSCargoCateringOrderJob.batchCountCargoCateringOrderCabin(new ArrayList<>(List.of(41L, 40L, 84L, 48L)), 1659L);
        score += batchCountCargoCateringOrderCabinRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCargoCateringOrderRes = VTSCargoCateringOrder.freeUnitCargoCateringOrder(396L, 456L);
        score += freeUnitCargoCateringOrderRes;
        long countSwitchesCargoCateringOrderRes = VTSCargoCateringOrder.countSwitchesCargoCateringOrder(new ArrayList<>(List.of(55L, 12L, 75L, 56L)));
        score += countSwitchesCargoCateringOrderRes;
        double bagExcessFeeCargoCateringOrderPaxRes = VTSCargoCateringOrderCalc.bagExcessFeeCargoCateringOrderPax((double) units * 2.66 + 24.9, (double) units * 0.82 + 29.7, (double) units * 0.94 + 13.1, (double) units * 0.85 + 19.9);
        score += (long) bagExcessFeeCargoCateringOrderPaxRes;
        String gradeCargoCateringOrderCabinLadderRes = VTSCargoCateringOrderPolicy.gradeCargoCateringOrderCabinLadder(units * 7L + 9L, units * 8L + 22L);
        notes = notes + ("," + gradeCargoCateringOrderCabinLadderRes);
        boolean withinLimitCargoCateringOrderRes = VTSCargoCateringOrder.withinLimitCargoCateringOrder((double) units * 1.19 + 23.5, (double) units * 1.98 + 13.5, (double) units * 1.75 + 14.3);
        if (withinLimitCargoCateringOrderRes) score += 4L;
        String vetCargoCateringOrderFuelNotesRes = VTSCargoCateringOrderValidator.vetCargoCateringOrderFuelNotes(2102L, 1871L);
        notes = notes + ("," + vetCargoCateringOrderFuelNotesRes);
        String checkCargoCateringOrderKioskNotesRes = VTSCargoCateringOrderValidator.checkCargoCateringOrderKioskNotes(units * 2L + 1L, units * 7L + 15L);
        notes = notes + ("/" + checkCargoCateringOrderKioskNotesRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoCateringOrderSectorScoreRes = VTSCargoCateringOrderPolicy.routeCargoCateringOrderSectorScore(units * 9L + 24L, units * 3L + 3L, units * 2L + 23L);
        notes = notes + (";" + routeCargoCateringOrderSectorScoreRes);
        String digestCargoCateringOrderPushbackRes = VTSCargoCateringOrderMapper.digestCargoCateringOrderPushback(units * 8L + 25L, units * 5L + 30L, units * 8L + 31L);
        notes = notes + ("|" + digestCargoCateringOrderPushbackRes);
        String absorbCargoCateringOrderMileageStrictRes = VTSCargoCateringOrderHandler.absorbCargoCateringOrderMileageStrict("connect", 973L, 22L);
        notes = notes + ("/" + absorbCargoCateringOrderMileageStrictRes);
        long batchCountCargoCateringOrderManifestRes = VTSCargoCateringOrderJob.batchCountCargoCateringOrderManifest(new ArrayList<>(List.of(79L, 57L, 48L, 11L)), 1269L);
        score += batchCountCargoCateringOrderManifestRes;
        String handleCargoCateringOrderBoardingStrictRes = VTSCargoCateringOrderHandler.handleCargoCateringOrderBoardingStrict("prepare", 730L, 20L);
        notes = notes + (";" + handleCargoCateringOrderBoardingStrictRes);
        long tallyCargoCateringOrderMileageFactorRes = VTSCargoCateringOrder.tallyCargoCateringOrderMileageFactor(39L);
        score += tallyCargoCateringOrderMileageFactorRes;
        double delayCompensationCargoCateringOrderTurnRes = VTSCargoCateringOrderCalc.delayCompensationCargoCateringOrderTurn((double) units * 2.63 + 15.6, (double) units * 1.94 + 9.5, (double) units * 2.72 + 4.6, (double) units * 2.2 + 26.9, (double) units * 1.81 + 8.3);
        score += (long) delayCompensationCargoCateringOrderTurnRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoCateringOrderStandRes = VTSCargoCateringOrderJob.chunkByLoadCargoCateringOrderStand(new ArrayList<>(List.of(20L, 31L, 38L, 15L, 3L)), 2027L);
        score += chunkByLoadCargoCateringOrderStandRes.size();
        double turnBufferMinCargoCateringOrderDispatchRes = VTSCargoCateringOrderCalc.turnBufferMinCargoCateringOrderDispatch((double) units * 0.62 + 4.8, (double) units * 3.92 + 13.0, (double) units * 3.5 + 14.1, (double) units * 2.45 + 3.1);
        score += (long) turnBufferMinCargoCateringOrderDispatchRes;
        double reserveFuelKgCargoCateringOrderGalleyRes = VTSCargoCateringOrderCalc.reserveFuelKgCargoCateringOrderGalley((double) units * 3.3 + 7.6, (double) units * 1.84 + 3.0, (double) units * 1.62 + 22.2);
        score += (long) reserveFuelKgCargoCateringOrderGalleyRes;
        long receiveCargoCateringOrderKioskAmountRes = VTSCargoCateringOrderHandler.receiveCargoCateringOrderKioskAmount("cancel", 2123L, 1290L);
        score += receiveCargoCateringOrderKioskAmountRes;
        double delayCompensationCargoCateringOrderRampRes = VTSCargoCateringOrderCalc.delayCompensationCargoCateringOrderRamp((double) units * 3.02 + 23.4, (double) units * 3.12 + 26.3, (double) units * 3.8 + 14.3, (double) units * 3.56 + 27.3, (double) units * 1.86 + 17.0);
        score += (long) delayCompensationCargoCateringOrderRampRes;
        String decideCargoCateringOrderRadarMemberRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderRadarMember(1306L, 2185L, false);
        notes = notes + ("," + decideCargoCateringOrderRadarMemberRes);
        List<Long> spreadCargoCateringOrderRes = VTSCargoCateringOrder.spreadCargoCateringOrder(695L, new ArrayList<>(List.of(78L, 32L, 86L, 30L)));
        score += spreadCargoCateringOrderRes.size();
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCargoCateringOrderTowVerdictRes = VTSCargoCateringOrderValidator.screenCargoCateringOrderTowVerdict(751L, 799L, 2058L);
        notes = notes + ("/" + screenCargoCateringOrderTowVerdictRes);
        long luhnCargoCateringOrderReferenceRes = VTSCargoCateringOrder.luhnCargoCateringOrderReference(units * 4L + 32L);
        score += luhnCargoCateringOrderReferenceRes;
        long collapseRepeatsCargoCateringOrderBlockRes = VTSCargoCateringOrderJob.collapseRepeatsCargoCateringOrderBlock(new ArrayList<>(List.of(units * 2L + 26L, units * 3L + 24L, units * 4L + 31L)));
        score += collapseRepeatsCargoCateringOrderBlockRes;
        long ladderCargoCateringOrderChargeRes = VTSCargoCateringOrder.ladderCargoCateringOrderCharge(units * 3L + 36L, units * 6L + 34L);
        score += ladderCargoCateringOrderChargeRes;
        boolean reactCargoCateringOrderCouponAcceptsRes = VTSCargoCateringOrderHandler.reactCargoCateringOrderCouponAccepts("uplift", 2552L, 628L);
        if (reactCargoCateringOrderCouponAcceptsRes) score += 6L;
        long runningBalanceCargoCateringOrderDeiceRes = VTSCargoCateringOrderJob.runningBalanceCargoCateringOrderDeice(new ArrayList<>(List.of(34L, 64L, 18L, 68L, 53L)), 2232L);
        score += runningBalanceCargoCateringOrderDeiceRes;
        String rateCargoCateringOrderPushbackMemberRes = VTSCargoCateringOrderPolicy.rateCargoCateringOrderPushbackMember(units * 8L + 8L, units * 3L + 28L, (units % 2L) == 0L);
        notes = notes + ("," + rateCargoCateringOrderPushbackMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoCateringOrderTailRes = VTSCargoCateringOrderAdapter.wrapCargoCateringOrderTail("PREPARED", units * 7L + 37L);
        notes = notes + ("," + wrapCargoCateringOrderTailRes);
        long respondCargoCateringOrderCabinAmountRes = VTSCargoCateringOrderHandler.respondCargoCateringOrderCabinAmount("load", 1740L, 2079L);
        score += respondCargoCateringOrderCabinAmountRes;
        long nextRunCargoCateringOrderCouponRes = VTSCargoCateringOrderSchedule.nextRunCargoCateringOrderCoupon(2884L);
        score += nextRunCargoCateringOrderCouponRes;
        List<Long> allocateCargoCateringOrderRes = VTSCargoCateringOrder.allocateCargoCateringOrder(2775L, new ArrayList<>(List.of(63L, 62L, 41L)));
        score += allocateCargoCateringOrderRes.size();
        String screenCargoCateringOrderSlotVerdictRes = VTSCargoCateringOrderValidator.screenCargoCateringOrderSlotVerdict(2516L, 2747L, 1529L);
        notes = notes + ("/" + screenCargoCateringOrderSlotVerdictRes);
        long runningBalanceCargoCateringOrderBoardingRerouteRes = VTSCargoCateringOrderJob.runningBalanceCargoCateringOrderBoardingReroute(new ArrayList<>(List.of(26L, 24L, 41L, 74L)), 2293L);
        score += runningBalanceCargoCateringOrderBoardingRerouteRes;
        long locateCargoCateringOrderTwinRes = VTSCargoCateringOrder.locateCargoCateringOrderTwin(new ArrayList<>(List.of(31L, 18L, 72L, 10L, 57L)), 938L, 1182L);
        score += locateCargoCateringOrderTwinRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoCateringOrderApronTreeRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderApronTree(1939L, 2591L, 2162L);
        notes = notes + ("," + decideCargoCateringOrderApronTreeRes);
        String judgeCargoCateringOrderRadarLadderRes = VTSCargoCateringOrderPolicy.judgeCargoCateringOrderRadarLadder(2243L, 986L);
        notes = notes + (";" + judgeCargoCateringOrderRadarLadderRes);
        double yieldPerMileCargoCateringOrderSectorRes = VTSCargoCateringOrderCalc.yieldPerMileCargoCateringOrderSector((double) units * 2.5 + 28.7, (double) units * 3.18 + 20.5);
        score += (long) yieldPerMileCargoCateringOrderSectorRes;
        long nextRunCargoCateringOrderWeatherRes = VTSCargoCateringOrderSchedule.nextRunCargoCateringOrderWeather(units * 5L + 26L);
        score += nextRunCargoCateringOrderWeatherRes;
        long stepsPassedCargoCateringOrderRes = VTSCargoCateringOrder.stepsPassedCargoCateringOrder(1296L, new ArrayList<>(List.of(76L, 82L, 36L, 84L)));
        score += stepsPassedCargoCateringOrderRes;
        long overflowCostCargoCateringOrderRes = VTSCargoCateringOrder.overflowCostCargoCateringOrder(units * 2L + 21L, units * 6L + 30L);
        score += overflowCostCargoCateringOrderRes;
        long checkCargoCateringOrderFuelMaskRes = VTSCargoCateringOrderValidator.checkCargoCateringOrderFuelMask(units * 5L + 20L, units * 2L + 31L, units * 9L + 13L);
        score += checkCargoCateringOrderFuelMaskRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoCateringOrderUpliftRes = VTSCargoCateringOrderJob.collapseRepeatsCargoCateringOrderUplift(new ArrayList<>(List.of(units * 1L + 20L, units * 2L + 35L, units * 9L + 21L, units * 9L + 28L)));
        score += collapseRepeatsCargoCateringOrderUpliftRes;
        long nextOpenDayCargoCateringOrderRampRes = VTSCargoCateringOrderSchedule.nextOpenDayCargoCateringOrderRamp(2825L, new ArrayList<>(List.of(68L, 41L, 13L, 58L, 90L)));
        score += nextOpenDayCargoCateringOrderRampRes;
        String windowNowCargoCateringOrderHangarRes = VTSCargoCateringOrderSchedule.windowNowCargoCateringOrderHangar(1030L, 307L);
        notes = notes + ("," + windowNowCargoCateringOrderHangarRes);
        long countOverCargoCateringOrderRes = VTSCargoCateringOrder.countOverCargoCateringOrder(new ArrayList<>(List.of(units * 4L + 11L, units * 6L + 37L, units * 7L + 4L, units * 4L + 40L)), units * 1L + 11L);
        score += countOverCargoCateringOrderRes;
        String validateCargoCateringOrderLoadNotesRes = VTSCargoCateringOrderValidator.validateCargoCateringOrderLoadNotes(units * 9L + 39L, units * 5L + 21L);
        notes = notes + ("/" + validateCargoCateringOrderLoadNotesRes);
        double loadFactorPctCargoCateringOrderConnectRes = VTSCargoCateringOrderCalc.loadFactorPctCargoCateringOrderConnect((double) units * 0.95 + 16.6, (double) units * 1.46 + 3.3);
        score += (long) loadFactorPctCargoCateringOrderConnectRes;
        String gaugeCargoCateringOrderFillRes = VTSCargoCateringOrder.gaugeCargoCateringOrderFill(821L, 173L);
        notes = notes + (";" + gaugeCargoCateringOrderFillRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoCateringOrderMealRes = VTSCargoCateringOrderAdapter.wrapCargoCateringOrderMeal("STAND", units * 5L + 2L);
        notes = notes + ("/" + wrapCargoCateringOrderMealRes);
        String settledStateCargoCateringOrderRes = VTSCargoCateringOrder.settledStateCargoCateringOrder(new ArrayList<>(List.of(units * 5L + 40L, units * 1L + 32L, units * 9L + 18L, units * 4L + 18L)));
        notes = notes + (";" + settledStateCargoCateringOrderRes);
        long grantCargoCateringOrderWithinRes = VTSCargoCateringOrder.grantCargoCateringOrderWithin(2589L, 401L, 1460L);
        score += grantCargoCateringOrderWithinRes;
        String digestCargoCateringOrderBeltRes = VTSCargoCateringOrderMapper.digestCargoCateringOrderBelt(units * 2L + 28L, units * 5L + 13L, units * 5L + 39L);
        notes = notes + ("/" + digestCargoCateringOrderBeltRes);
        String stateOfServiceCargoCateringOrderRes = VTSCargoCateringOrder.stateOfServiceCargoCateringOrder(2186L, 1568L);
        notes = notes + (";" + stateOfServiceCargoCateringOrderRes);
        long cappedAverageCargoCateringOrderRes = VTSCargoCateringOrder.cappedAverageCargoCateringOrder(new ArrayList<>(List.of(42L, 60L, 46L, 72L)), new ArrayList<>(List.of(58L, 89L, 67L, 31L)));
        score += cappedAverageCargoCateringOrderRes;
        String rateCargoCateringOrderLoungeScoreRes = VTSCargoCateringOrderPolicy.rateCargoCateringOrderLoungeScore(units * 1L + 27L, units * 2L + 11L, units * 9L + 16L);
        notes = notes + (";" + rateCargoCateringOrderLoungeScoreRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoCateringOrderBagRes = VTSCargoCateringOrderAdapter.wrapCargoCateringOrderBag("??", 2957L);
        notes = notes + ("/" + wrapCargoCateringOrderBagRes);
        String judgeCargoCateringOrderBeltLadderRes = VTSCargoCateringOrderPolicy.judgeCargoCateringOrderBeltLadder(2142L, 2690L);
        notes = notes + (";" + judgeCargoCateringOrderBeltLadderRes);
        long trimmedAverageCargoCateringOrderRes = VTSCargoCateringOrder.trimmedAverageCargoCateringOrder(new ArrayList<>(List.of(8L, 87L, 65L, 48L, 59L)), new ArrayList<>(List.of(39L, 57L, 11L, 62L, 19L)));
        score += trimmedAverageCargoCateringOrderRes;
        String exportCargoCateringOrderUpliftRes = VTSCargoCateringOrderMapper.exportCargoCateringOrderUplift(units * 7L + 10L, units * 5L + 24L, units * 8L + 38L);
        notes = notes + ("|" + exportCargoCateringOrderUpliftRes);
        long nearestCargoCateringOrderPointRes = VTSCargoCateringOrder.nearestCargoCateringOrderPoint(units * 8L + 23L, new ArrayList<>(List.of(units * 4L + 24L, units * 7L + 38L, units * 2L + 24L, units * 1L + 1L, units * 2L + 40L)));
        score += nearestCargoCateringOrderPointRes;
        String snapshotCargoCateringOrderManifestRes = VTSCargoCateringOrderMapper.snapshotCargoCateringOrderManifest(units * 6L + 8L, units * 4L + 5L, units * 2L + 3L);
        notes = notes + ("," + snapshotCargoCateringOrderManifestRes);
        boolean enforceCargoCateringOrderLimitRes = VTSCargoCateringOrder.enforceCargoCateringOrderLimit(19.9, 107.5, 113.9);
        if (enforceCargoCateringOrderLimitRes) score += 4L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoCateringOrderPushbackRes = VTSCargoCateringOrderCalc.deiceFluidLitresCargoCateringOrderPushback((double) units * 3.62 + 26.2, (double) units * 1.64 + 11.8, (double) units * 2.38 + 5.0);
        score += (long) deiceFluidLitresCargoCateringOrderPushbackRes;
        String decideCargoCateringOrderStandRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderStand(units * 6L + 22L, units * 9L + 14L, units * 5L + 3L);
        notes = notes + (";" + decideCargoCateringOrderStandRes);
        double bagExcessFeeCargoCateringOrderGateRes = VTSCargoCateringOrderCalc.bagExcessFeeCargoCateringOrderGate((double) units * 3.75 + 17.9, (double) units * 0.84 + 7.1, (double) units * 1.76 + 3.6, (double) units * 1.24 + 26.1);
        score += (long) bagExcessFeeCargoCateringOrderGateRes;
        long excessCargoCateringOrderTailRes = VTSCargoCateringOrderJob.excessCargoCateringOrderTail(new ArrayList<>(List.of(67L, 46L, 12L, 4L, 37L)), 2381L);
        score += excessCargoCateringOrderTailRes;
        long screenCargoCateringOrderSlotErrorsRes = VTSCargoCateringOrderValidator.screenCargoCateringOrderSlotErrors(349L, 1288L, 2980L);
        score += screenCargoCateringOrderSlotErrorsRes;
        String encodeCargoCateringOrderLoadRes = VTSCargoCateringOrderAdapter.encodeCargoCateringOrderLoad(585L);
        notes = notes + ("," + encodeCargoCateringOrderLoadRes);
        long decodeCargoCateringOrderUpliftRes = VTSCargoCateringOrderAdapter.decodeCargoCateringOrderUplift("MANIFEST");
        score += decodeCargoCateringOrderUpliftRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoCateringOrderCrewRes = VTSCargoCateringOrderJob.batchCountCargoCateringOrderCrew(new ArrayList<>(List.of(74L, 80L, 17L)), 1968L);
        score += batchCountCargoCateringOrderCrewRes;
        long steadyBandCargoCateringOrderRes = VTSCargoCateringOrder.steadyBandCargoCateringOrder(1193L, 2919L);
        score += steadyBandCargoCateringOrderRes;
        long excessCargoCateringOrderManifestRes = VTSCargoCateringOrderJob.excessCargoCateringOrderManifest(new ArrayList<>(List.of(15L, 69L, 53L, 64L, 26L)), 2336L);
        score += excessCargoCateringOrderManifestRes;
        boolean handleCargoCateringOrderConnectAcceptsRes = VTSCargoCateringOrderHandler.handleCargoCateringOrderConnectAccepts("unknown", 427L, 1606L);
        if (handleCargoCateringOrderConnectAcceptsRes) score += 1L;
        long splitCargoCateringOrderChargeRes = VTSCargoCateringOrder.splitCargoCateringOrderCharge(units * 7L + 20L, units * 2L + 37L, units * 1L + 25L);
        score += splitCargoCateringOrderChargeRes;
        double takeoffMassKgCargoCateringOrderUpgradeRes = VTSCargoCateringOrderCalc.takeoffMassKgCargoCateringOrderUpgrade((double) units * 2.59 + 17.4, (double) units * 3.37 + 19.8, (double) units * 1.81 + 17.2, (double) units * 2.96 + 15.6);
        score += (long) takeoffMassKgCargoCateringOrderUpgradeRes;
        boolean handleCargoCateringOrderRampAcceptsRes = VTSCargoCateringOrderHandler.handleCargoCateringOrderRampAccepts("load", units * 8L + 29L, units * 6L + 24L);
        if (handleCargoCateringOrderRampAcceptsRes) score += 7L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCargoCateringOrderTurnRes = VTSCargoCateringOrderHandler.receiveCargoCateringOrderTurn("crew", units * 5L + 13L);
        notes = notes + ("|" + receiveCargoCateringOrderTurnRes);
        double ancillaryShareCargoCateringOrderBlockRes = VTSCargoCateringOrderCalc.ancillaryShareCargoCateringOrderBlock((double) units * 0.94 + 3.5, (double) units * 0.79 + 26.4);
        score += (long) ancillaryShareCargoCateringOrderBlockRes;
        long nextRunCargoCateringOrderDeiceRes = VTSCargoCateringOrderSchedule.nextRunCargoCateringOrderDeice(units * 7L + 28L);
        score += nextRunCargoCateringOrderDeiceRes;
        long runningBalanceCargoCateringOrderBoardingRes = VTSCargoCateringOrderJob.runningBalanceCargoCateringOrderBoarding(new ArrayList<>(List.of(52L, 56L, 9L, 82L)), 38L);
        score += runningBalanceCargoCateringOrderBoardingRes;
        double tripFuelKgCargoCateringOrderPaxRes = VTSCargoCateringOrderCalc.tripFuelKgCargoCateringOrderPax((double) units * 0.5 + 3.8, (double) units * 1.77 + 12.2, (double) units * 1.7 + 23.5, (double) units * 0.82 + 25.7);
        score += (long) tripFuelKgCargoCateringOrderPaxRes;
        long staggerCargoCateringOrderRes = VTSCargoCateringOrder.staggerCargoCateringOrder(units * 8L + 21L, units * 9L + 30L, units * 6L + 31L);
        score += staggerCargoCateringOrderRes;
        String respondCargoCateringOrderBeltRes = VTSCargoCateringOrderHandler.respondCargoCateringOrderBelt("dispatch", 1068L);
        notes = notes + ("," + respondCargoCateringOrderBeltRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoCateringOrderDeiceRes = VTSCargoCateringOrderMapper.summaryCargoCateringOrderDeice(units * 7L + 2L, units * 8L + 18L, units * 9L + 1L);
        notes = notes + ("|" + summaryCargoCateringOrderDeiceRes);
        String stampCargoCateringOrderFareRes = VTSCargoCateringOrderAuditHook.stampCargoCateringOrderFare("agent", "batch", 135L, 2492L);
        notes = notes + ("/" + stampCargoCateringOrderFareRes);
        String decideCargoCateringOrderTailRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderTail(2678L, 2119L, 2660L);
        notes = notes + ("/" + decideCargoCateringOrderTailRes);
        String judgeCargoCateringOrderApronRes = VTSCargoCateringOrderPolicy.judgeCargoCateringOrderApron(units * 3L + 24L, units * 1L + 7L, units * 3L + 8L);
        notes = notes + ("/" + judgeCargoCateringOrderApronRes);
        boolean isDueCargoCateringOrderManifestRes = VTSCargoCateringOrderSchedule.isDueCargoCateringOrderManifest(1906L, 2726L, 1201L);
        if (isDueCargoCateringOrderManifestRes) score += 7L;
        String auditCargoCateringOrderApronRes = VTSCargoCateringOrderAuditHook.auditCargoCateringOrderApron(caseId + "-c", caseId + "-d", units * 7L + 17L, units * 9L + 8L);
        notes = notes + ("|" + auditCargoCateringOrderApronRes);
        long reactCargoCateringOrderFareWeightRes = VTSCargoCateringOrderHandler.reactCargoCateringOrderFareWeight("unknown", units * 6L + 13L, units * 6L + 29L);
        score += reactCargoCateringOrderFareWeightRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoCateringOrderSectorRes = VTSCargoCateringOrderAdapter.wrapCargoCateringOrderSector("DISPATCH", 2714L);
        notes = notes + (";" + wrapCargoCateringOrderSectorRes);
        String digestCargoCateringOrderSlotRes = VTSCargoCateringOrderMapper.digestCargoCateringOrderSlot(units * 1L + 7L, units * 9L + 36L);
        notes = notes + ("|" + digestCargoCateringOrderSlotRes);
        String checkpointCargoCateringOrderMealRes = VTSCargoCateringOrderAuditHook.checkpointCargoCateringOrderMeal("ops", 2310L);
        notes = notes + ("|" + checkpointCargoCateringOrderMealRes);
        long receiveCargoCateringOrderRadarWeightRes = VTSCargoCateringOrderHandler.receiveCargoCateringOrderRadarWeight("cancel", 951L, 1574L);
        score += receiveCargoCateringOrderRadarWeightRes;
        double reserveFuelKgCargoCateringOrderTurnRes = VTSCargoCateringOrderCalc.reserveFuelKgCargoCateringOrderTurn((double) units * 3.5 + 14.5, (double) units * 3.52 + 26.4, (double) units * 2.26 + 20.1);
        score += (long) reserveFuelKgCargoCateringOrderTurnRes;
        String gradeCargoCateringOrderHangarLadderRes = VTSCargoCateringOrderPolicy.gradeCargoCateringOrderHangarLadder(755L, 1794L);
        notes = notes + ("/" + gradeCargoCateringOrderHangarLadderRes);
        boolean checkWindowCargoCateringOrderRes = VTSCargoCateringOrder.checkWindowCargoCateringOrder(1960L, 825L, 1595L);
        if (checkWindowCargoCateringOrderRes) score += 4L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoCateringOrderDispatchPaxRes = VTSCargoCateringOrderCalc.turnBufferMinCargoCateringOrderDispatchPax((double) units * 1.49 + 20.8, (double) units * 2.75 + 2.2, (double) units * 2.48 + 3.2, (double) units * 3.58 + 4.8);
        score += (long) turnBufferMinCargoCateringOrderDispatchPaxRes;
        String decideCargoCateringOrderRampRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderRamp(units * 4L + 12L, units * 6L + 30L, units * 1L + 7L);
        notes = notes + (";" + decideCargoCateringOrderRampRes);
        long spreadOfCargoCateringOrderSlotRes = VTSCargoCateringOrderJob.spreadOfCargoCateringOrderSlot(new ArrayList<>(List.of(units * 9L + 1L, units * 9L + 2L, units * 5L + 38L)));
        score += spreadOfCargoCateringOrderSlotRes;
        String checkpointCargoCateringOrderSectorRes = VTSCargoCateringOrderAuditHook.checkpointCargoCateringOrderSector("ops", 205L);
        notes = notes + (";" + checkpointCargoCateringOrderSectorRes);
        boolean inspectCargoCateringOrderDispatchOkRes = VTSCargoCateringOrderValidator.inspectCargoCateringOrderDispatchOk(2187L, 2748L);
        if (inspectCargoCateringOrderDispatchOkRes) score += 9L;
        String summaryCargoCateringOrderPushbackRes = VTSCargoCateringOrderMapper.summaryCargoCateringOrderPushback(units * 9L + 24L, units * 3L + 7L, units * 5L + 6L);
        notes = notes + ("|" + summaryCargoCateringOrderPushbackRes);
        double bagExcessFeeCargoCateringOrderHangarRes = VTSCargoCateringOrderCalc.bagExcessFeeCargoCateringOrderHangar((double) units * 0.66 + 17.9, (double) units * 3.59 + 25.8, (double) units * 2.8 + 9.6, (double) units * 2.55 + 9.9);
        score += (long) bagExcessFeeCargoCateringOrderHangarRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCargoCateringOrderRes = VTSCargoCateringOrder.ageCargoCateringOrder(2271L, 2271L);
        score += ageCargoCateringOrderRes;
        long envelopeSumCargoCateringOrderCargoRes = VTSCargoCateringOrderAdapter.envelopeSumCargoCateringOrderCargo(new ArrayList<>(List.of(units * 2L + 16L, units * 9L + 27L, units * 5L + 23L, units * 5L + 15L, units * 8L + 21L)));
        score += envelopeSumCargoCateringOrderCargoRes;
        long spreadOfCargoCateringOrderPalletRes = VTSCargoCateringOrderJob.spreadOfCargoCateringOrderPallet(new ArrayList<>(List.of(4L, 55L, 1L, 11L, 40L)));
        score += spreadOfCargoCateringOrderPalletRes;
        String summaryCargoCateringOrderSlottingRes = VTSCargoCateringOrderMapper.summaryCargoCateringOrderSlotting(units * 5L + 19L, units * 3L + 31L, units * 3L + 20L);
        notes = notes + ("|" + summaryCargoCateringOrderSlottingRes);
        long bestOfferCargoCateringOrderRes = VTSCargoCateringOrder.bestOfferCargoCateringOrder(units * 5L + 36L, units * 9L + 32L, (units % 2L) == 0L);
        score += bestOfferCargoCateringOrderRes;
        String rateCargoCateringOrderWeatherMemberRes = VTSCargoCateringOrderPolicy.rateCargoCateringOrderWeatherMember(2684L, 1461L, false);
        notes = notes + ("|" + rateCargoCateringOrderWeatherMemberRes);
        String windowForCargoCateringOrderRes = VTSCargoCateringOrder.windowForCargoCateringOrder(1058L, 1L);
        notes = notes + ("," + windowForCargoCateringOrderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoCateringOrderKioskMemberRes = VTSCargoCateringOrderPolicy.decideCargoCateringOrderKioskMember(units * 1L + 1L, units * 4L + 14L, (units % 2L) == 0L);
        notes = notes + ("," + decideCargoCateringOrderKioskMemberRes);
        long windowCargoCateringOrderMeanRes = VTSCargoCateringOrder.windowCargoCateringOrderMean(new ArrayList<>(List.of(70L, 64L, 17L, 76L, 83L)), 1580L);
        score += windowCargoCateringOrderMeanRes;
        List<Long> rationCargoCateringOrderRes = VTSCargoCateringOrder.rationCargoCateringOrder(new ArrayList<>(List.of(units * 1L + 38L, units * 1L + 25L, units * 6L + 37L, units * 9L + 30L)), units * 9L + 20L);
        score += rationCargoCateringOrderRes.size();
        String snapshotCargoCateringOrderRerouteRes = VTSCargoCateringOrderMapper.snapshotCargoCateringOrderReroute(units * 6L + 4L, units * 2L + 26L);
        notes = notes + ("/" + snapshotCargoCateringOrderRerouteRes);
        long excessCargoCateringOrderCargoRes = VTSCargoCateringOrderJob.excessCargoCateringOrderCargo(new ArrayList<>(List.of(units * 7L + 18L, units * 4L + 15L, units * 1L + 37L, units * 6L + 36L, units * 1L + 39L)), units * 7L + 40L);
        score += excessCargoCateringOrderCargoRes;
        String negotiateCargoCateringOrderPaxRes = VTSCargoCateringOrderAdapter.negotiateCargoCateringOrderPax(2531L, "RADAR");
        notes = notes + (";" + negotiateCargoCateringOrderPaxRes);
        boolean isDueCargoCateringOrderTaxiRes = VTSCargoCateringOrderSchedule.isDueCargoCateringOrderTaxi(431L, 1950L, 1873L);
        if (isDueCargoCateringOrderTaxiRes) score += 8L;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoCateringOrder review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCargoCateringOrderBoardingOkRes = VTSCargoCateringOrderValidator.validateCargoCateringOrderBoardingOk(units * 1L + 26L, units * 9L + 10L, units * 4L + 40L);
        if (validateCargoCateringOrderBoardingOkRes) score += 4L;
        long collapseRepeatsCargoCateringOrderBoardingRes = VTSCargoCateringOrderJob.collapseRepeatsCargoCateringOrderBoarding(new ArrayList<>(List.of(units * 6L + 39L, units * 8L + 4L, units * 9L + 4L, units * 3L + 19L, units * 8L + 2L)));
        score += collapseRepeatsCargoCateringOrderBoardingRes;
        String encodeCargoCateringOrderTailRes = VTSCargoCateringOrderAdapter.encodeCargoCateringOrderTail(520L);
        notes = notes + (";" + encodeCargoCateringOrderTailRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoCateringOrder(String caseId, long units) {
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
