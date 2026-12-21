package com.vantersea.turnaround;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one FuelOrder: runs every rule and layer of the entity in steps. */
public final class VTSFuelOrderReview {
    private VTSFuelOrderReview() {}

    // FuelOrder review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewFuelOrderHangarRes = VTSFuelOrderMapper.viewFuelOrderHangar("", (double) units * 3.32 + 9.1);
        notes = notes + ("," + viewFuelOrderHangarRes);
        long roundedPriceFuelOrderRes = VTSFuelOrder.roundedPriceFuelOrder(1063L, 2094L, false);
        score += roundedPriceFuelOrderRes;
        String summaryFuelOrderSlottingRes = VTSFuelOrderMapper.summaryFuelOrderSlotting(units * 2L + 35L, (double) units * 0.53 + 9.4, "B2");
        notes = notes + ("," + summaryFuelOrderSlottingRes);
        double takeoffMassKgFuelOrderDispatchRes = VTSFuelOrderCalc.takeoffMassKgFuelOrderDispatch((double) units * 0.95 + 24.0, (double) units * 2.01 + 27.7, (double) units * 2.89 + 28.1, (double) units * 0.75 + 15.1);
        score += (long) takeoffMassKgFuelOrderDispatchRes;
        double turnBufferMinFuelOrderRadarRes = VTSFuelOrderCalc.turnBufferMinFuelOrderRadar((double) units * 3.42 + 21.6, (double) units * 1.57 + 26.9, (double) units * 0.72 + 25.1, (double) units * 1.21 + 1.3);
        score += (long) turnBufferMinFuelOrderRadarRes;
        long approvalForFuelOrderRes = VTSFuelOrder.approvalForFuelOrder(units * 8L + 26L, units * 8L + 37L);
        score += approvalForFuelOrderRes;
        List<Long> rationFuelOrderRes = VTSFuelOrder.rationFuelOrder(new ArrayList<>(List.of(90L, 36L, 68L, 1L)), 1049L);
        score += rationFuelOrderRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbFuelOrderManifestWeightRes = VTSFuelOrderHandler.absorbFuelOrderManifestWeight("unknown", 1519L, 2383L);
        score += absorbFuelOrderManifestWeightRes;
        long pointsLoadingFuelOrderRes = VTSFuelOrder.pointsLoadingFuelOrder(units * 6L + 33L, units * 7L + 13L);
        score += pointsLoadingFuelOrderRes;
        long locateFuelOrderTwinRes = VTSFuelOrder.locateFuelOrderTwin(new ArrayList<>(List.of(units * 3L + 39L, units * 2L + 21L, units * 3L + 39L, units * 1L + 40L)), units * 8L + 20L, units * 5L + 21L);
        score += locateFuelOrderTwinRes;
        long freeUnitFuelOrderRes = VTSFuelOrder.freeUnitFuelOrder(units * 3L + 9L, units * 8L + 40L);
        score += freeUnitFuelOrderRes;
        String stampFuelOrderLoadRes = VTSFuelOrderAuditHook.stampFuelOrderLoad(caseId + "-b", caseId + "-c", units * 1L + 1L, units * 2L + 18L);
        notes = notes + ("|" + stampFuelOrderLoadRes);
        String routeFuelOrderRadarMemberRes = VTSFuelOrderPolicy.routeFuelOrderRadarMember(units * 8L + 38L, units * 2L + 38L, (units % 2L) == 1L);
        notes = notes + ("|" + routeFuelOrderRadarMemberRes);
        List<Long> chunkByLoadFuelOrderCabinRes = VTSFuelOrderJob.chunkByLoadFuelOrderCabin(new ArrayList<>(List.of(29L, 65L, 69L, 45L)), 1890L);
        score += chunkByLoadFuelOrderCabinRes.size();
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeFuelOrderLoadLadderRes = VTSFuelOrderPolicy.judgeFuelOrderLoadLadder(units * 6L + 1L, units * 2L + 23L);
        notes = notes + ("/" + judgeFuelOrderLoadLadderRes);
        double delayCompensationFuelOrderRampDispatchRes = VTSFuelOrderCalc.delayCompensationFuelOrderRampDispatch((double) units * 2.27 + 29.7, (double) units * 3.1 + 8.7, (double) units * 2.16 + 16.8, (double) units * 2.51 + 14.5, (double) units * 3.77 + 19.2);
        score += (long) delayCompensationFuelOrderRampDispatchRes;
        boolean screenFuelOrderBeltOkRes = VTSFuelOrderValidator.screenFuelOrderBeltOk(units * 2L + 22L, (double) units * 3.48 + 12.1);
        if (screenFuelOrderBeltOkRes) score += 1L;
        long unmatchedFuelOrderRes = VTSFuelOrder.unmatchedFuelOrder(new ArrayList<>(List.of(24L, 38L, 50L, 10L, 61L)), new ArrayList<>(List.of(82L, 52L, 72L, 61L, 23L)), 777L);
        score += unmatchedFuelOrderRes;
        long nextRunFuelOrderWeatherRes = VTSFuelOrderSchedule.nextRunFuelOrderWeather(units * 5L + 33L);
        score += nextRunFuelOrderWeatherRes;
        long decodeFuelOrderCouponRes = VTSFuelOrderAdapter.decodeFuelOrderCoupon("CONNECT");
        score += decodeFuelOrderCouponRes;
        String trailFuelOrderUpgradeRes = VTSFuelOrderAuditHook.trailFuelOrderUpgrade("ops", "ops", 2279L, 2191L);
        notes = notes + ("," + trailFuelOrderUpgradeRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateFuelOrderRes = VTSFuelOrder.escalateFuelOrder(2722L, 2347L);
        score += escalateFuelOrderRes;
        String routeFuelOrderBagTreeRes = VTSFuelOrderPolicy.routeFuelOrderBagTree(units * 9L + 2L, units * 4L + 34L, units * 2L + 20L);
        notes = notes + ("," + routeFuelOrderBagTreeRes);
        String exportFuelOrderHoldRes = VTSFuelOrderMapper.exportFuelOrderHold("A1", units * 4L + 34L, (double) units * 0.7 + 18.3);
        notes = notes + ("," + exportFuelOrderHoldRes);
        String negotiateFuelOrderRadarRes = VTSFuelOrderAdapter.negotiateFuelOrderRadar(207L, "DISPATCHED");
        notes = notes + ("," + negotiateFuelOrderRadarRes);
        long runningBalanceFuelOrderSectorRes = VTSFuelOrderJob.runningBalanceFuelOrderSector(new ArrayList<>(List.of(units * 2L + 6L, units * 7L + 34L, units * 3L + 1L)), units * 4L + 27L);
        score += runningBalanceFuelOrderSectorRes;
        String routeFuelOrderSlotLadderRes = VTSFuelOrderPolicy.routeFuelOrderSlotLadder(1422L, 2331L);
        notes = notes + ("/" + routeFuelOrderSlotLadderRes);
        boolean enforceFuelOrderLimitRes = VTSFuelOrder.enforceFuelOrderLimit(77.9, 100.8, 7.8);
        if (enforceFuelOrderLimitRes) score += 7L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunFuelOrderRampRes = VTSFuelOrderSchedule.nextRunFuelOrderRamp(1351L);
        score += nextRunFuelOrderRampRes;
        long checkDigitFuelOrderRes = VTSFuelOrder.checkDigitFuelOrder(2143L);
        score += checkDigitFuelOrderRes;
        long absorbFuelOrderRerouteAmountRes = VTSFuelOrderHandler.absorbFuelOrderRerouteAmount("pump", 73L, 2452L);
        score += absorbFuelOrderRerouteAmountRes;
        long steadyBandFuelOrderRes = VTSFuelOrder.steadyBandFuelOrder(901L, 2091L);
        score += steadyBandFuelOrderRes;
        List<Long> allocateFuelOrderRes = VTSFuelOrder.allocateFuelOrder(2129L, new ArrayList<>(List.of(38L, 74L, 60L, 40L, 53L)));
        score += allocateFuelOrderRes.size();
        List<Long> chunkByLoadFuelOrderPushbackRes = VTSFuelOrderJob.chunkByLoadFuelOrderPushback(new ArrayList<>(List.of(65L, 32L, 50L, 51L, 50L)), 2186L);
        score += chunkByLoadFuelOrderPushbackRes.size();
        long bucketFuelOrderRes = VTSFuelOrder.bucketFuelOrder(1575L, 1505L);
        score += bucketFuelOrderRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportFuelOrderHoldKioskRes = VTSFuelOrderMapper.exportFuelOrderHoldKiosk(units * 1L + 34L, (double) units * 3.67 + 10.1);
        notes = notes + (";" + exportFuelOrderHoldKioskRes);
        String absorbFuelOrderPaxRes = VTSFuelOrderHandler.absorbFuelOrderPax("hangar", 2811L);
        notes = notes + (";" + absorbFuelOrderPaxRes);
        boolean isDueFuelOrderTaxiRes = VTSFuelOrderSchedule.isDueFuelOrderTaxi(951L, 1475L, 198L);
        if (isDueFuelOrderTaxiRes) score += 1L;
        long countSwitchesFuelOrderRes = VTSFuelOrder.countSwitchesFuelOrder(new ArrayList<>(List.of(50L, 81L, 43L)));
        score += countSwitchesFuelOrderRes;
        double ancillaryShareFuelOrderPaxRes = VTSFuelOrderCalc.ancillaryShareFuelOrderPax((double) units * 3.39 + 23.3, (double) units * 0.76 + 21.4);
        score += (long) ancillaryShareFuelOrderPaxRes;
        String encodeFuelOrderHoldRes = VTSFuelOrderAdapter.encodeFuelOrderHold(1915L);
        notes = notes + (";" + encodeFuelOrderHoldRes);
        long parityFuelOrderRes = VTSFuelOrder.parityFuelOrder(974L);
        score += parityFuelOrderRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitFuelOrderLevyRes = VTSFuelOrder.splitFuelOrderLevy(units * 4L + 38L, units * 7L + 16L, units * 4L + 23L);
        score += splitFuelOrderLevyRes;
        String severityFuelOrderKioskRes = VTSFuelOrderAuditHook.severityFuelOrderKiosk(caseId + "-d", units * 8L + 16L, units * 9L + 28L);
        notes = notes + (";" + severityFuelOrderKioskRes);
        String summaryFuelOrderPushbackRes = VTSFuelOrderMapper.summaryFuelOrderPushback((double) units * 1.71 + 12.6, units * 6L + 40L);
        notes = notes + ("|" + summaryFuelOrderPushbackRes);
        String reactFuelOrderPaxRes = VTSFuelOrderHandler.reactFuelOrderPax("dispatch", units * 8L + 37L);
        notes = notes + ("|" + reactFuelOrderPaxRes);
        long receiveFuelOrderStandWeightRes = VTSFuelOrderHandler.receiveFuelOrderStandWeight("pump", units * 1L + 1L, units * 1L + 19L);
        score += receiveFuelOrderStandWeightRes;
        long envelopeSumFuelOrderCabinRes = VTSFuelOrderAdapter.envelopeSumFuelOrderCabin(new ArrayList<>(List.of(units * 8L + 28L, units * 9L + 17L, units * 7L + 37L, units * 6L + 37L, units * 4L + 33L)));
        score += envelopeSumFuelOrderCabinRes;
        String settledStateFuelOrderRes = VTSFuelOrder.settledStateFuelOrder(new ArrayList<>(List.of(units * 2L + 27L, units * 1L + 26L, units * 7L + 14L)));
        notes = notes + ("|" + settledStateFuelOrderRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeFuelOrderBlockTreeRes = VTSFuelOrderPolicy.routeFuelOrderBlockTree(units * 3L + 7L, units * 8L + 21L, units * 1L + 18L);
        notes = notes + (";" + routeFuelOrderBlockTreeRes);
        String routeFuelOrderFuelScoreRes = VTSFuelOrderPolicy.routeFuelOrderFuelScore(units * 6L + 9L, units * 5L + 5L, units * 9L + 13L);
        notes = notes + ("|" + routeFuelOrderFuelScoreRes);
        double tripFuelKgFuelOrderCabinRes = VTSFuelOrderCalc.tripFuelKgFuelOrderCabin((double) units * 1.78 + 25.0, (double) units * 1.62 + 17.8, (double) units * 3.66 + 1.4, (double) units * 0.57 + 26.9);
        score += (long) tripFuelKgFuelOrderCabinRes;
        String severityFuelOrderMealRes = VTSFuelOrderAuditHook.severityFuelOrderMeal(caseId + "-a", units * 5L + 22L, units * 9L + 8L);
        notes = notes + ("|" + severityFuelOrderMealRes);
        long grantFuelOrderWithinRes = VTSFuelOrder.grantFuelOrderWithin(units * 4L + 39L, units * 5L + 4L, units * 5L + 37L);
        score += grantFuelOrderWithinRes;
        double delayCompensationFuelOrderFuelRes = VTSFuelOrderCalc.delayCompensationFuelOrderFuel((double) units * 3.42 + 22.9, (double) units * 0.66 + 21.2, (double) units * 3.81 + 22.6, (double) units * 1.46 + 28.1, (double) units * 0.8 + 1.8);
        score += (long) delayCompensationFuelOrderFuelRes;
        String windowNowFuelOrderCouponRes = VTSFuelOrderSchedule.windowNowFuelOrderCoupon(1150L, 1748L);
        notes = notes + ("|" + windowNowFuelOrderCouponRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunFuelOrderKioskRes = VTSFuelOrderSchedule.nextRunFuelOrderKiosk(1985L);
        score += nextRunFuelOrderKioskRes;
        String windowNowFuelOrderDispatchRes = VTSFuelOrderSchedule.windowNowFuelOrderDispatch(2118L, 2494L);
        notes = notes + ("/" + windowNowFuelOrderDispatchRes);
        List<Long> tallyBandsFuelOrderHangarRes = VTSFuelOrderJob.tallyBandsFuelOrderHangar(new ArrayList<>(List.of(units * 9L + 4L, units * 8L + 20L, units * 2L + 8L, units * 1L + 12L)));
        score += tallyBandsFuelOrderHangarRes.size();
        List<Long> tallyBandsFuelOrderCouponRes = VTSFuelOrderJob.tallyBandsFuelOrderCoupon(new ArrayList<>(List.of(units * 5L + 34L, units * 4L + 39L, units * 5L + 27L, units * 6L + 11L, units * 5L + 22L)));
        score += tallyBandsFuelOrderCouponRes.size();
        String classifyFuelOrderKioskMemberRes = VTSFuelOrderPolicy.classifyFuelOrderKioskMember(units * 2L + 1L, units * 7L + 14L, (units % 2L) == 1L);
        notes = notes + ("/" + classifyFuelOrderKioskMemberRes);
        long decodeFuelOrderCargoRes = VTSFuelOrderAdapter.decodeFuelOrderCargo("KIOSK");
        score += decodeFuelOrderCargoRes;
        String vetFuelOrderTowNotesRes = VTSFuelOrderValidator.vetFuelOrderTowNotes(1423L, 1870L);
        notes = notes + ("," + vetFuelOrderTowNotesRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationFuelOrderRampRes = VTSFuelOrderCalc.delayCompensationFuelOrderRamp((double) units * 1.56 + 4.9, (double) units * 3.63 + 23.6, (double) units * 2.52 + 19.3, (double) units * 2.3 + 22.3, (double) units * 2.41 + 19.6);
        score += (long) delayCompensationFuelOrderRampRes;
        long collapseRepeatsFuelOrderFuelRes = VTSFuelOrderJob.collapseRepeatsFuelOrderFuel(new ArrayList<>(List.of(units * 4L + 35L, units * 6L + 38L, units * 7L + 19L, units * 9L + 22L, units * 9L + 37L)));
        score += collapseRepeatsFuelOrderFuelRes;
        long screenFuelOrderHoldErrorsRes = VTSFuelOrderValidator.screenFuelOrderHoldErrors(46L, 50.4);
        score += screenFuelOrderHoldErrorsRes;
        long batchCountFuelOrderCabinLoadRes = VTSFuelOrderJob.batchCountFuelOrderCabinLoad(new ArrayList<>(List.of(84L, 76L, 30L)), 1259L);
        score += batchCountFuelOrderCabinLoadRes;
        long collapseRepeatsFuelOrderCabinRes = VTSFuelOrderJob.collapseRepeatsFuelOrderCabin(new ArrayList<>(List.of(41L, 46L, 71L, 80L)));
        score += collapseRepeatsFuelOrderCabinRes;
        boolean checkFuelOrderTailOkRes = VTSFuelOrderValidator.checkFuelOrderTailOk(units * 1L + 16L, (double) units * 3.76 + 23.7);
        if (checkFuelOrderTailOkRes) score += 9L;
        String summaryFuelOrderMileageRes = VTSFuelOrderMapper.summaryFuelOrderMileage((double) units * 0.62 + 13.2, "");
        notes = notes + (";" + summaryFuelOrderMileageRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueFuelOrderHoldRes = VTSFuelOrderSchedule.isDueFuelOrderHold(190L, 505L, 1836L);
        if (isDueFuelOrderHoldRes) score += 2L;
        long respondFuelOrderGateWeightRes = VTSFuelOrderHandler.respondFuelOrderGateWeight("unknown", 2220L, 2867L);
        score += respondFuelOrderGateWeightRes;
        String stampFuelOrderSlottingRes = VTSFuelOrderAuditHook.stampFuelOrderSlotting("agent", "agent", 2572L, 335L);
        notes = notes + ("," + stampFuelOrderSlottingRes);
        String digestFuelOrderMileageRes = VTSFuelOrderMapper.digestFuelOrderMileage("A1", (double) units * 3.82 + 27.9);
        notes = notes + ("/" + digestFuelOrderMileageRes);
        double tripFuelKgFuelOrderMileageRes = VTSFuelOrderCalc.tripFuelKgFuelOrderMileage((double) units * 0.52 + 24.5, (double) units * 1.31 + 22.5, (double) units * 1.45 + 24.3, (double) units * 3.04 + 20.6);
        score += (long) tripFuelKgFuelOrderMileageRes;
        List<Long> tallyBandsFuelOrderKioskRes = VTSFuelOrderJob.tallyBandsFuelOrderKiosk(new ArrayList<>(List.of(units * 5L + 13L, units * 4L + 38L, units * 5L + 40L, units * 9L + 34L, units * 3L + 10L)));
        score += tallyBandsFuelOrderKioskRes.size();
        double deiceFluidLitresFuelOrderManifestRes = VTSFuelOrderCalc.deiceFluidLitresFuelOrderManifest((double) units * 2.34 + 23.9, (double) units * 3.84 + 22.0, (double) units * 3.95 + 22.6);
        score += (long) deiceFluidLitresFuelOrderManifestRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfFuelOrderSectorRes = VTSFuelOrderJob.spreadOfFuelOrderSector(new ArrayList<>(List.of(units * 9L + 22L, units * 4L + 30L, units * 8L + 34L)));
        score += spreadOfFuelOrderSectorRes;
        String encodeFuelOrderGateRes = VTSFuelOrderAdapter.encodeFuelOrderGate(units * 3L + 22L);
        notes = notes + (";" + encodeFuelOrderGateRes);
        long longestStreakFuelOrderRerouteRes = VTSFuelOrderJob.longestStreakFuelOrderReroute(new ArrayList<>(List.of(units * 1L + 13L, units * 2L + 39L, units * 7L + 13L, units * 6L + 11L, units * 8L + 25L)), units * 5L + 34L);
        score += longestStreakFuelOrderRerouteRes;
        double bagExcessFeeFuelOrderRerouteRes = VTSFuelOrderCalc.bagExcessFeeFuelOrderReroute((double) units * 0.87 + 18.4, (double) units * 2.34 + 25.2, (double) units * 2.2 + 28.9, (double) units * 1.95 + 19.8);
        score += (long) bagExcessFeeFuelOrderRerouteRes;
        String decideFuelOrderPushbackScoreRes = VTSFuelOrderPolicy.decideFuelOrderPushbackScore(1788L, 1086L, 1487L);
        notes = notes + ("|" + decideFuelOrderPushbackScoreRes);
        long handleFuelOrderKioskWeightRes = VTSFuelOrderHandler.handleFuelOrderKioskWeight("invoice", units * 6L + 5L, units * 2L + 39L);
        score += handleFuelOrderKioskWeightRes;
        List<Long> apportionFuelOrderLinesRes = VTSFuelOrder.apportionFuelOrderLines(1768L, new ArrayList<>(List.of(20L, 55L, 32L)));
        score += apportionFuelOrderLinesRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceFuelOrderRes = VTSFuelOrder.stateOfServiceFuelOrder(units * 4L + 12L, units * 4L + 16L);
        notes = notes + ("," + stateOfServiceFuelOrderRes);
        String absorbFuelOrderCrewRes = VTSFuelOrderHandler.absorbFuelOrderCrew("pump", units * 4L + 37L);
        notes = notes + (";" + absorbFuelOrderCrewRes);
        String trailFuelOrderCouponRes = VTSFuelOrderAuditHook.trailFuelOrderCoupon("ops", "ops", 2111L, 1441L);
        notes = notes + ("/" + trailFuelOrderCouponRes);
        long nextOpenDayFuelOrderFareRes = VTSFuelOrderSchedule.nextOpenDayFuelOrderFare(2585L, new ArrayList<>(List.of(75L, 84L, 83L, 49L)));
        score += nextOpenDayFuelOrderFareRes;
        long interpolateFuelOrderRes = VTSFuelOrder.interpolateFuelOrder(2738L);
        score += interpolateFuelOrderRes;
        long batchCountFuelOrderUpgradeRes = VTSFuelOrderJob.batchCountFuelOrderUpgrade(new ArrayList<>(List.of(49L, 66L, 55L, 12L, 15L)), 2519L);
        score += batchCountFuelOrderUpgradeRes;
        String rateFuelOrderHangarScoreRes = VTSFuelOrderPolicy.rateFuelOrderHangarScore(units * 7L + 4L, units * 5L + 7L, units * 4L + 39L);
        notes = notes + ("|" + rateFuelOrderHangarScoreRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenFuelOrderManifestVerdictRes = VTSFuelOrderValidator.screenFuelOrderManifestVerdict(2985L, 1439L);
        notes = notes + ("|" + screenFuelOrderManifestVerdictRes);
        String handleFuelOrderFareStrictRes = VTSFuelOrderHandler.handleFuelOrderFareStrict("invoice", 1899L, 46L);
        notes = notes + (";" + handleFuelOrderFareStrictRes);
        String summaryFuelOrderTurnRes = VTSFuelOrderMapper.summaryFuelOrderTurn((double) units * 2.02 + 19.9, "A1", units * 4L + 10L);
        notes = notes + (";" + summaryFuelOrderTurnRes);
        double yieldPerMileFuelOrderFareRes = VTSFuelOrderCalc.yieldPerMileFuelOrderFare((double) units * 3.62 + 14.0, (double) units * 3.99 + 20.5);
        score += (long) yieldPerMileFuelOrderFareRes;
        String classifyFuelOrderConnectTreeRes = VTSFuelOrderPolicy.classifyFuelOrderConnectTree(units * 1L + 6L, units * 1L + 33L, units * 3L + 34L);
        notes = notes + (";" + classifyFuelOrderConnectTreeRes);
        long spreadOfFuelOrderTaxiRes = VTSFuelOrderJob.spreadOfFuelOrderTaxi(new ArrayList<>(List.of(units * 8L + 29L, units * 3L + 5L, units * 3L + 2L)));
        score += spreadOfFuelOrderTaxiRes;
        long checkFuelOrderUpgradeErrorsRes = VTSFuelOrderValidator.checkFuelOrderUpgradeErrors(15.7, 1549L);
        score += checkFuelOrderUpgradeErrorsRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectFuelOrderRerouteOkRes = VTSFuelOrderValidator.inspectFuelOrderRerouteOk(7.3, 869L);
        if (inspectFuelOrderRerouteOkRes) score += 3L;
        boolean inspectFuelOrderUpliftRes = VTSFuelOrderValidator.inspectFuelOrderUplift(45.7, 173L);
        if (inspectFuelOrderUpliftRes) score += 2L;
        String stampFuelOrderRampRes = VTSFuelOrderAuditHook.stampFuelOrderRamp("batch", "agent", 1156L, 2028L);
        notes = notes + ("/" + stampFuelOrderRampRes);
        long steppedPenaltyFuelOrderRes = VTSFuelOrder.steppedPenaltyFuelOrder(units * 2L + 17L, units * 8L + 6L);
        score += steppedPenaltyFuelOrderRes;
        boolean validateFuelOrderGalleyRes = VTSFuelOrderValidator.validateFuelOrderGalley(1259L, 1308L);
        if (validateFuelOrderGalleyRes) score += 2L;
        long missedRunsFuelOrderStandRes = VTSFuelOrderSchedule.missedRunsFuelOrderStand(1863L, 2069L);
        score += missedRunsFuelOrderStandRes;
        boolean isDueFuelOrderBlockRes = VTSFuelOrderSchedule.isDueFuelOrderBlock(units * 4L + 12L, units * 3L + 33L, units * 7L + 35L);
        if (isDueFuelOrderBlockRes) score += 1L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenFuelOrderDispatchOkRes = VTSFuelOrderValidator.screenFuelOrderDispatchOk(units * 8L + 39L, (double) units * 1.74 + 1.4);
        if (screenFuelOrderDispatchOkRes) score += 5L;
        long batchCountFuelOrderCabinRes = VTSFuelOrderJob.batchCountFuelOrderCabin(new ArrayList<>(List.of(43L, 22L, 71L)), 441L);
        score += batchCountFuelOrderCabinRes;
        String digestFuelOrderFareRes = VTSFuelOrderMapper.digestFuelOrderFare((double) units * 1.8 + 2.0, "", units * 9L + 35L);
        notes = notes + ("," + digestFuelOrderFareRes);
        long discountFuelOrderRes = VTSFuelOrder.discountFuelOrder(1740L, 215L, false);
        score += discountFuelOrderRes;
        double crewDutyHoursFuelOrderTurnRes = VTSFuelOrderCalc.crewDutyHoursFuelOrderTurn((double) units * 1.6 + 2.8, (double) units * 0.62 + 8.1, (double) units * 1.15 + 15.0);
        score += (long) crewDutyHoursFuelOrderTurnRes;
        double yieldPerMileFuelOrderLoadRes = VTSFuelOrderCalc.yieldPerMileFuelOrderLoad((double) units * 0.94 + 10.1, (double) units * 2.77 + 24.5);
        score += (long) yieldPerMileFuelOrderLoadRes;
        long ladderFuelOrderChargeRes = VTSFuelOrder.ladderFuelOrderCharge(1050L, 1896L);
        score += ladderFuelOrderChargeRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeFuelOrderFuelRes = VTSFuelOrderAdapter.decodeFuelOrderFuel("STAND");
        score += decodeFuelOrderFuelRes;
        long forecastFuelOrderRecentRes = VTSFuelOrder.forecastFuelOrderRecent(new ArrayList<>(List.of(89L, 58L, 38L)));
        score += forecastFuelOrderRecentRes;
        List<Long> tallyBandsFuelOrderBoardingRes = VTSFuelOrderJob.tallyBandsFuelOrderBoarding(new ArrayList<>(List.of(units * 1L + 12L, units * 5L + 2L, units * 2L + 34L)));
        score += tallyBandsFuelOrderBoardingRes.size();
        long handleFuelOrderLoadWeightRes = VTSFuelOrderHandler.handleFuelOrderLoadWeight("dispatch", 2121L, 1088L);
        score += handleFuelOrderLoadWeightRes;
        String routeFuelOrderBagTreePaxRes = VTSFuelOrderPolicy.routeFuelOrderBagTreePax(515L, 2236L, 770L);
        notes = notes + ("|" + routeFuelOrderBagTreePaxRes);
        long modularFuelOrderKeyRes = VTSFuelOrder.modularFuelOrderKey(89L);
        score += modularFuelOrderKeyRes;
        long staggerFuelOrderRes = VTSFuelOrder.staggerFuelOrder(2789L, 286L, 1730L);
        score += staggerFuelOrderRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakFuelOrderPaxRes = VTSFuelOrderJob.longestStreakFuelOrderPax(new ArrayList<>(List.of(70L, 23L, 6L, 13L, 19L)), 323L);
        score += longestStreakFuelOrderPaxRes;
        double yieldPerMileFuelOrderSlottingRes = VTSFuelOrderCalc.yieldPerMileFuelOrderSlotting((double) units * 2.95 + 4.2, (double) units * 1.69 + 21.9);
        score += (long) yieldPerMileFuelOrderSlottingRes;
        double deiceFluidLitresFuelOrderTailRes = VTSFuelOrderCalc.deiceFluidLitresFuelOrderTail((double) units * 2.1 + 11.7, (double) units * 2.21 + 14.5, (double) units * 0.92 + 2.5);
        score += (long) deiceFluidLitresFuelOrderTailRes;
        long runningBalanceFuelOrderTowRes = VTSFuelOrderJob.runningBalanceFuelOrderTow(new ArrayList<>(List.of(units * 8L + 15L, units * 5L + 7L, units * 7L + 33L)), units * 5L + 25L);
        score += runningBalanceFuelOrderTowRes;
        double tripFuelKgFuelOrderKioskRes = VTSFuelOrderCalc.tripFuelKgFuelOrderKiosk((double) units * 3.34 + 11.3, (double) units * 3.85 + 24.4, (double) units * 0.72 + 4.5, (double) units * 3.75 + 9.6);
        score += (long) tripFuelKgFuelOrderKioskRes;
        String labelFuelOrderCabinRes = VTSFuelOrderMapper.labelFuelOrderCabin((double) units * 0.57 + 20.4, "");
        notes = notes + ("/" + labelFuelOrderCabinRes);
        double deiceFluidLitresFuelOrderCabinRes = VTSFuelOrderCalc.deiceFluidLitresFuelOrderCabin((double) units * 1.6 + 24.7, (double) units * 2.85 + 20.6, (double) units * 2.64 + 6.2);
        score += (long) deiceFluidLitresFuelOrderCabinRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeFuelOrderKioskScoreRes = VTSFuelOrderPolicy.judgeFuelOrderKioskScore(426L, 1573L, 2911L);
        notes = notes + ("/" + judgeFuelOrderKioskScoreRes);
        String reactFuelOrderTowStrictRes = VTSFuelOrderHandler.reactFuelOrderTowStrict("pump", 1847L, 44L);
        notes = notes + ("/" + reactFuelOrderTowStrictRes);
        String gradeFuelOrderPushbackRes = VTSFuelOrderPolicy.gradeFuelOrderPushback(units * 5L + 16L, units * 1L + 2L, units * 5L + 18L);
        notes = notes + (";" + gradeFuelOrderPushbackRes);
        long prorateFuelOrderDaysRes = VTSFuelOrder.prorateFuelOrderDays(units * 9L + 1L, units * 6L + 33L, units * 6L + 2L);
        score += prorateFuelOrderDaysRes;
        String absorbFuelOrderBeltRes = VTSFuelOrderHandler.absorbFuelOrderBelt("dispatch", 939L);
        notes = notes + ("," + absorbFuelOrderBeltRes);
        long stepsPassedFuelOrderRes = VTSFuelOrder.stepsPassedFuelOrder(units * 8L + 36L, new ArrayList<>(List.of(units * 6L + 10L, units * 3L + 19L, units * 2L + 5L, units * 3L + 14L)));
        score += stepsPassedFuelOrderRes;
        String stampFuelOrderRes = VTSFuelOrder.stampFuelOrder(caseId + "-a", caseId + "-c", units * 6L + 13L, units * 1L + 10L);
        notes = notes + ("," + stampFuelOrderRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessFuelOrderCargoRes = VTSFuelOrderJob.excessFuelOrderCargo(new ArrayList<>(List.of(1L, 4L, 80L)), 940L);
        score += excessFuelOrderCargoRes;
        String judgeFuelOrderStandMemberRes = VTSFuelOrderPolicy.judgeFuelOrderStandMember(1642L, 747L, false);
        notes = notes + ("," + judgeFuelOrderStandMemberRes);
        long weighFuelOrderPriorityRes = VTSFuelOrder.weighFuelOrderPriority(683L, 966L, 1710L, false);
        score += weighFuelOrderPriorityRes;
        String windowForFuelOrderRes = VTSFuelOrder.windowForFuelOrder(units * 1L + 32L, units * 5L + 25L);
        notes = notes + ("|" + windowForFuelOrderRes);
        String gaugeFuelOrderFillRes = VTSFuelOrder.gaugeFuelOrderFill(units * 7L + 35L, units * 4L + 19L);
        notes = notes + (";" + gaugeFuelOrderFillRes);
        long rankFuelOrderRes = VTSFuelOrder.rankFuelOrder(units * 3L + 5L, units * 2L + 39L, units * 4L + 33L, (units % 2L) == 1L);
        score += rankFuelOrderRes;
        long nextOpenDayFuelOrderDeiceRes = VTSFuelOrderSchedule.nextOpenDayFuelOrderDeice(2479L, new ArrayList<>(List.of(51L, 25L, 54L, 78L)));
        score += nextOpenDayFuelOrderDeiceRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateFuelOrderDeiceErrorsRes = VTSFuelOrderValidator.validateFuelOrderDeiceErrors(2875L, 11.9);
        score += validateFuelOrderDeiceErrorsRes;
        long inspectFuelOrderBoardingMaskRes = VTSFuelOrderValidator.inspectFuelOrderBoardingMask(87.2, 493L);
        score += inspectFuelOrderBoardingMaskRes;
        String windowNowFuelOrderSlotRes = VTSFuelOrderSchedule.windowNowFuelOrderSlot(997L, 1496L);
        notes = notes + (";" + windowNowFuelOrderSlotRes);
        long collapseRepeatsFuelOrderGalleyRes = VTSFuelOrderJob.collapseRepeatsFuelOrderGalley(new ArrayList<>(List.of(units * 6L + 34L, units * 1L + 30L, units * 2L + 30L)));
        score += collapseRepeatsFuelOrderGalleyRes;
        long vetFuelOrderGalleyMaskRes = VTSFuelOrderValidator.vetFuelOrderGalleyMask(units * 2L + 30L, (double) units * 3.04 + 14.1);
        score += vetFuelOrderGalleyMaskRes;
        long compoundFuelOrderPenaltyRes = VTSFuelOrder.compoundFuelOrderPenalty(units * 7L + 40L, units * 8L + 3L);
        score += compoundFuelOrderPenaltyRes;
        String checkFuelOrderTaxiNotesRes = VTSFuelOrderValidator.checkFuelOrderTaxiNotes(units * 9L + 35L, (double) units * 0.67 + 5.8);
        notes = notes + (";" + checkFuelOrderTaxiNotesRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumFuelOrderTaxiRes = VTSFuelOrderAdapter.envelopeSumFuelOrderTaxi(new ArrayList<>(List.of(units * 6L + 33L, units * 7L + 21L, units * 7L + 6L, units * 5L + 6L, units * 3L + 6L)));
        score += envelopeSumFuelOrderTaxiRes;
        String negotiateFuelOrderSlottingRes = VTSFuelOrderAdapter.negotiateFuelOrderSlotting(429L, "RAMP");
        notes = notes + ("," + negotiateFuelOrderSlottingRes);
        long sampledSumFuelOrderWeatherRes = VTSFuelOrderJob.sampledSumFuelOrderWeather(new ArrayList<>(List.of(units * 9L + 32L, units * 7L + 31L, units * 7L + 40L, units * 8L + 37L)));
        score += sampledSumFuelOrderWeatherRes;
        String rateFuelOrderUpliftMemberRes = VTSFuelOrderPolicy.rateFuelOrderUpliftMember(2157L, 143L, false);
        notes = notes + ("," + rateFuelOrderUpliftMemberRes);
        long decodeFuelOrderStandRes = VTSFuelOrderAdapter.decodeFuelOrderStand("DISPATCH");
        score += decodeFuelOrderStandRes;
        long bandIndexFuelOrderRes = VTSFuelOrder.bandIndexFuelOrder(1940L, new ArrayList<>(List.of(81L, 79L, 41L, 87L)));
        score += bandIndexFuelOrderRes;
        boolean reactFuelOrderLoungeAcceptsRes = VTSFuelOrderHandler.reactFuelOrderLoungeAccepts("unknown", 1007L, 2795L);
        if (reactFuelOrderLoungeAcceptsRes) score += 3L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceFuelOrderHangarRes = VTSFuelOrderJob.runningBalanceFuelOrderHangar(new ArrayList<>(List.of(57L, 19L, 15L, 21L)), 779L);
        score += runningBalanceFuelOrderHangarRes;
        String judgeFuelOrderBagLadderRes = VTSFuelOrderPolicy.judgeFuelOrderBagLadder(units * 5L + 14L, units * 7L + 33L);
        notes = notes + (";" + judgeFuelOrderBagLadderRes);
        long carryOverFuelOrderRes = VTSFuelOrder.carryOverFuelOrder(738L, 2461L, 343L);
        score += carryOverFuelOrderRes;
        long absorbFuelOrderMileageAmountRes = VTSFuelOrderHandler.absorbFuelOrderMileageAmount("belt", units * 4L + 1L, units * 8L + 25L);
        score += absorbFuelOrderMileageAmountRes;
        long sampledSumFuelOrderCargoRes = VTSFuelOrderJob.sampledSumFuelOrderCargo(new ArrayList<>(List.of(units * 6L + 34L, units * 2L + 14L, units * 3L + 15L, units * 8L + 36L, units * 2L + 23L)));
        score += sampledSumFuelOrderCargoRes;
        long weighFuelOrderAgingRes = VTSFuelOrder.weighFuelOrderAging(2902L, 2442L);
        score += weighFuelOrderAgingRes;
        String vetFuelOrderCabinVerdictRes = VTSFuelOrderValidator.vetFuelOrderCabinVerdict(119.8, 1306L);
        notes = notes + (";" + vetFuelOrderCabinVerdictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateFuelOrderApronRes = VTSFuelOrderAdapter.negotiateFuelOrderApron(1432L, "SLOT");
        notes = notes + ("|" + negotiateFuelOrderApronRes);
        String labelFuelOrderTowRes = VTSFuelOrderMapper.labelFuelOrderTow("A1", units * 3L + 20L);
        notes = notes + ("|" + labelFuelOrderTowRes);
        long decodeFuelOrderSlottingRes = VTSFuelOrderAdapter.decodeFuelOrderSlotting("CARGO");
        score += decodeFuelOrderSlottingRes;
        String viewFuelOrderBagRes = VTSFuelOrderMapper.viewFuelOrderBag((double) units * 1.35 + 19.3, "", units * 3L + 34L);
        notes = notes + ("/" + viewFuelOrderBagRes);
        String trailFuelOrderGalleyRes = VTSFuelOrderAuditHook.trailFuelOrderGalley(caseId + "-c", caseId + "-d", units * 2L + 5L, units * 3L + 18L);
        notes = notes + ("|" + trailFuelOrderGalleyRes);
        long decodeFuelOrderSlottingSlotRes = VTSFuelOrderAdapter.decodeFuelOrderSlottingSlot("BOARDING");
        score += decodeFuelOrderSlottingSlotRes;
        String gradeFuelOrderLoungeTreeRes = VTSFuelOrderPolicy.gradeFuelOrderLoungeTree(units * 3L + 3L, units * 8L + 3L, units * 3L + 8L);
        notes = notes + (";" + gradeFuelOrderLoungeTreeRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // FuelOrder review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String calendarFuelOrderRes = VTSFuelOrder.calendarFuelOrder(units * 2L + 33L, units * 6L + 39L);
        notes = notes + ("," + calendarFuelOrderRes);
        String negotiateFuelOrderCrewRes = VTSFuelOrderAdapter.negotiateFuelOrderCrew(2350L, "DISPATCHED");
        notes = notes + (";" + negotiateFuelOrderCrewRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewFuelOrder(String caseId, long units) {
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
