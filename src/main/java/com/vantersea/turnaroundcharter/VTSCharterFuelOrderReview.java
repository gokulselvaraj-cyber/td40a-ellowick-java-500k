package com.vantersea.turnaroundcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterFuelOrder: runs every rule and layer of the entity in steps. */
public final class VTSCharterFuelOrderReview {
    private VTSCharterFuelOrderReview() {}

    // CharterFuelOrder review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountCharterFuelOrderRes = VTSCharterFuelOrder.discountCharterFuelOrder(units * 7L + 10L, units * 4L + 22L, (units % 2L) == 1L);
        score += discountCharterFuelOrderRes;
        String routeCharterFuelOrderSlottingMemberRes = VTSCharterFuelOrderPolicy.routeCharterFuelOrderSlottingMember(units * 1L + 3L, units * 6L + 36L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCharterFuelOrderSlottingMemberRes);
        long reconcileCharterFuelOrderRes = VTSCharterFuelOrder.reconcileCharterFuelOrder(new ArrayList<>(List.of(62L, 72L, 56L, 36L)), new ArrayList<>(List.of(90L, 68L, 42L)), 2905L);
        score += reconcileCharterFuelOrderRes;
        double crewDutyHoursCharterFuelOrderSlottingRes = VTSCharterFuelOrderCalc.crewDutyHoursCharterFuelOrderSlotting((double) units * 3.67 + 29.4, (double) units * 3.73 + 8.5, (double) units * 2.92 + 25.4);
        score += (long) crewDutyHoursCharterFuelOrderSlottingRes;
        long nextOpenDayCharterFuelOrderCabinRes = VTSCharterFuelOrderSchedule.nextOpenDayCharterFuelOrderCabin(1657L, new ArrayList<>(List.of(40L, 26L, 16L, 56L, 31L)));
        score += nextOpenDayCharterFuelOrderCabinRes;
        String judgeCharterFuelOrderPaxTreeRes = VTSCharterFuelOrderPolicy.judgeCharterFuelOrderPaxTree(1496L, 2706L, 1936L);
        notes = notes + ("/" + judgeCharterFuelOrderPaxTreeRes);
        String summaryCharterFuelOrderCargoRes = VTSCharterFuelOrderMapper.summaryCharterFuelOrderCargo(units * 5L + 33L, "A1");
        notes = notes + (";" + summaryCharterFuelOrderCargoRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCharterFuelOrderTurnRes = VTSCharterFuelOrderValidator.screenCharterFuelOrderTurn(2951L, 1914L);
        if (screenCharterFuelOrderTurnRes) score += 1L;
        String trailCharterFuelOrderBeltRes = VTSCharterFuelOrderAuditHook.trailCharterFuelOrderBelt("batch", "ops", 99L, 759L);
        notes = notes + ("," + trailCharterFuelOrderBeltRes);
        String labelCharterFuelOrderTaxiRes = VTSCharterFuelOrderMapper.labelCharterFuelOrderTaxi("B2", units * 7L + 19L);
        notes = notes + ("|" + labelCharterFuelOrderTaxiRes);
        long backoffCharterFuelOrderRes = VTSCharterFuelOrder.backoffCharterFuelOrder(1025L, 1387L, 1733L);
        score += backoffCharterFuelOrderRes;
        long collapseRepeatsCharterFuelOrderRerouteRes = VTSCharterFuelOrderJob.collapseRepeatsCharterFuelOrderReroute(new ArrayList<>(List.of(units * 1L + 5L, units * 9L + 26L, units * 3L + 32L, units * 1L + 12L, units * 6L + 18L)));
        score += collapseRepeatsCharterFuelOrderRerouteRes;
        String auditCharterFuelOrderRes = VTSCharterFuelOrder.auditCharterFuelOrder("agent", "agent", 2041L, 1395L);
        notes = notes + ("/" + auditCharterFuelOrderRes);
        String severityCharterFuelOrderSlotRes = VTSCharterFuelOrderAuditHook.severityCharterFuelOrderSlot(caseId + "-c", units * 5L + 37L, units * 8L + 14L);
        notes = notes + (";" + severityCharterFuelOrderSlotRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterFuelOrderSectorRes = VTSCharterFuelOrderJob.chunkByLoadCharterFuelOrderSector(new ArrayList<>(List.of(69L, 28L, 53L, 42L)), 747L);
        score += chunkByLoadCharterFuelOrderSectorRes.size();
        long decodeCharterFuelOrderGalleyRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderGalley("TAIL");
        score += decodeCharterFuelOrderGalleyRes;
        long nextRunCharterFuelOrderTailRes = VTSCharterFuelOrderSchedule.nextRunCharterFuelOrderTail(2683L);
        score += nextRunCharterFuelOrderTailRes;
        String exportCharterFuelOrderUpgradeRes = VTSCharterFuelOrderMapper.exportCharterFuelOrderUpgrade("", units * 5L + 16L);
        notes = notes + ("/" + exportCharterFuelOrderUpgradeRes);
        double tripFuelKgCharterFuelOrderCabinRes = VTSCharterFuelOrderCalc.tripFuelKgCharterFuelOrderCabin((double) units * 3.18 + 21.6, (double) units * 2.97 + 21.8, (double) units * 2.1 + 29.9, (double) units * 3.21 + 20.0);
        score += (long) tripFuelKgCharterFuelOrderCabinRes;
        long sampledSumCharterFuelOrderDispatchRes = VTSCharterFuelOrderJob.sampledSumCharterFuelOrderDispatch(new ArrayList<>(List.of(units * 7L + 5L, units * 6L + 30L, units * 9L + 4L)));
        score += sampledSumCharterFuelOrderDispatchRes;
        boolean flagRepeatCharterFuelOrderRes = VTSCharterFuelOrder.flagRepeatCharterFuelOrder(new ArrayList<>(List.of(20L, 80L, 34L, 34L)), 498L, 261L);
        if (flagRepeatCharterFuelOrderRes) score += 5L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterFuelOrderLoungeRes = VTSCharterFuelOrderSchedule.isDueCharterFuelOrderLounge(2321L, 1973L, 1636L);
        if (isDueCharterFuelOrderLoungeRes) score += 3L;
        long decodeCharterFuelOrderFareRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderFare("WEATHER");
        score += decodeCharterFuelOrderFareRes;
        long freeUnitCharterFuelOrderRes = VTSCharterFuelOrder.freeUnitCharterFuelOrder(units * 4L + 9L, units * 7L + 17L);
        score += freeUnitCharterFuelOrderRes;
        String routeCharterFuelOrderPalletTreeRes = VTSCharterFuelOrderPolicy.routeCharterFuelOrderPalletTree(units * 6L + 21L, units * 7L + 30L, units * 2L + 39L);
        notes = notes + (";" + routeCharterFuelOrderPalletTreeRes);
        boolean inspectCharterFuelOrderUpliftOkRes = VTSCharterFuelOrderValidator.inspectCharterFuelOrderUpliftOk(2771L, 2865L);
        if (inspectCharterFuelOrderUpliftOkRes) score += 2L;
        long runningBalanceCharterFuelOrderPalletRes = VTSCharterFuelOrderJob.runningBalanceCharterFuelOrderPallet(new ArrayList<>(List.of(units * 8L + 27L, units * 8L + 12L, units * 5L + 19L, units * 7L + 9L)), units * 5L + 23L);
        score += runningBalanceCharterFuelOrderPalletRes;
        String encodeCharterFuelOrderTaxiRes = VTSCharterFuelOrderAdapter.encodeCharterFuelOrderTaxi(units * 5L + 37L);
        notes = notes + ("|" + encodeCharterFuelOrderTaxiRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long dominantCharterFuelOrderLineRes = VTSCharterFuelOrder.dominantCharterFuelOrderLine(new ArrayList<>(List.of(units * 8L + 19L, units * 1L + 13L, units * 8L + 39L, units * 4L + 15L, units * 8L + 27L)), new ArrayList<>(List.of(units * 9L + 17L, units * 5L + 28L, units * 5L + 19L)));
        score += dominantCharterFuelOrderLineRes;
        long screenCharterFuelOrderUpgradeErrorsRes = VTSCharterFuelOrderValidator.screenCharterFuelOrderUpgradeErrors(1872L, 2227L);
        score += screenCharterFuelOrderUpgradeErrorsRes;
        long vetCharterFuelOrderRampMaskRes = VTSCharterFuelOrderValidator.vetCharterFuelOrderRampMask(2860L, 808L);
        score += vetCharterFuelOrderRampMaskRes;
        long forecastCharterFuelOrderRecentRes = VTSCharterFuelOrder.forecastCharterFuelOrderRecent(new ArrayList<>(List.of(74L, 70L, 88L, 67L)));
        score += forecastCharterFuelOrderRecentRes;
        String exportCharterFuelOrderRerouteRes = VTSCharterFuelOrderMapper.exportCharterFuelOrderReroute("A1", units * 8L + 33L);
        notes = notes + (";" + exportCharterFuelOrderRerouteRes);
        String judgeCharterFuelOrderConnectLadderRes = VTSCharterFuelOrderPolicy.judgeCharterFuelOrderConnectLadder(units * 5L + 40L, units * 1L + 11L);
        notes = notes + ("/" + judgeCharterFuelOrderConnectLadderRes);
        long nextRunCharterFuelOrderManifestRes = VTSCharterFuelOrderSchedule.nextRunCharterFuelOrderManifest(units * 1L + 18L);
        score += nextRunCharterFuelOrderManifestRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterFuelOrderDispatchOkRes = VTSCharterFuelOrderValidator.checkCharterFuelOrderDispatchOk(1417L, 2828L);
        if (checkCharterFuelOrderDispatchOkRes) score += 7L;
        double takeoffMassKgCharterFuelOrderBagRes = VTSCharterFuelOrderCalc.takeoffMassKgCharterFuelOrderBag((double) units * 3.12 + 19.2, (double) units * 3.78 + 18.7, (double) units * 0.7 + 6.2, (double) units * 0.93 + 16.3);
        score += (long) takeoffMassKgCharterFuelOrderBagRes;
        long checkDigitCharterFuelOrderRes = VTSCharterFuelOrder.checkDigitCharterFuelOrder(1468L);
        score += checkDigitCharterFuelOrderRes;
        String wrapCharterFuelOrderSectorRes = VTSCharterFuelOrderAdapter.wrapCharterFuelOrderSector("SECTOR", 2855L);
        notes = notes + (";" + wrapCharterFuelOrderSectorRes);
        long ladderCharterFuelOrderChargeRes = VTSCharterFuelOrder.ladderCharterFuelOrderCharge(2772L, 177L);
        score += ladderCharterFuelOrderChargeRes;
        String hysteresisCharterFuelOrderRes = VTSCharterFuelOrder.hysteresisCharterFuelOrder(380L, "desk");
        notes = notes + ("/" + hysteresisCharterFuelOrderRes);
        long trimmedAverageCharterFuelOrderRes = VTSCharterFuelOrder.trimmedAverageCharterFuelOrder(new ArrayList<>(List.of(50L, 16L, 47L)), new ArrayList<>(List.of(74L, 20L, 4L)));
        score += trimmedAverageCharterFuelOrderRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterFuelOrderUpliftRes = VTSCharterFuelOrderAuditHook.auditCharterFuelOrderUplift("desk", "agent", 191L, 980L);
        notes = notes + ("," + auditCharterFuelOrderUpliftRes);
        String trailCharterFuelOrderRes = VTSCharterFuelOrder.trailCharterFuelOrder("desk", "batch", 1106L, 281L);
        notes = notes + ("," + trailCharterFuelOrderRes);
        String rateCharterFuelOrderCouponRes = VTSCharterFuelOrderPolicy.rateCharterFuelOrderCoupon(1305L, 2202L, 1892L);
        notes = notes + ("," + rateCharterFuelOrderCouponRes);
        long nextRunCharterFuelOrderStandRes = VTSCharterFuelOrderSchedule.nextRunCharterFuelOrderStand(units * 7L + 4L);
        score += nextRunCharterFuelOrderStandRes;
        boolean screenCharterFuelOrderPushbackOkRes = VTSCharterFuelOrderValidator.screenCharterFuelOrderPushbackOk(units * 4L + 18L, units * 9L + 20L);
        if (screenCharterFuelOrderPushbackOkRes) score += 2L;
        double crewDutyHoursCharterFuelOrderCouponRes = VTSCharterFuelOrderCalc.crewDutyHoursCharterFuelOrderCoupon((double) units * 1.17 + 26.7, (double) units * 3.73 + 21.2, (double) units * 2.29 + 22.9);
        score += (long) crewDutyHoursCharterFuelOrderCouponRes;
        long nextOpenDayCharterFuelOrderUpgradeRes = VTSCharterFuelOrderSchedule.nextOpenDayCharterFuelOrderUpgrade(units * 3L + 25L, new ArrayList<>(List.of(units * 1L + 37L, units * 8L + 6L, units * 3L + 14L)));
        score += nextOpenDayCharterFuelOrderUpgradeRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleCharterFuelOrderSlotAcceptsRes = VTSCharterFuelOrderHandler.handleCharterFuelOrderSlotAccepts("dispatch", 1295L, 2271L);
        if (handleCharterFuelOrderSlotAcceptsRes) score += 4L;
        double deiceFluidLitresCharterFuelOrderRadarRes = VTSCharterFuelOrderCalc.deiceFluidLitresCharterFuelOrderRadar((double) units * 0.64 + 2.4, (double) units * 1.76 + 15.6, (double) units * 3.19 + 25.7);
        score += (long) deiceFluidLitresCharterFuelOrderRadarRes;
        boolean isEligibleCharterFuelOrderRes = VTSCharterFuelOrder.isEligibleCharterFuelOrder(units * 8L + 37L, units * 3L + 32L, units * 9L + 4L);
        if (isEligibleCharterFuelOrderRes) score += 9L;
        long parityCharterFuelOrderRes = VTSCharterFuelOrder.parityCharterFuelOrder(1261L);
        score += parityCharterFuelOrderRes;
        String checkCharterFuelOrderDeiceNotesRes = VTSCharterFuelOrderValidator.checkCharterFuelOrderDeiceNotes(1250L, 791L);
        notes = notes + ("|" + checkCharterFuelOrderDeiceNotesRes);
        double ancillaryShareCharterFuelOrderCrewRerouteRes = VTSCharterFuelOrderCalc.ancillaryShareCharterFuelOrderCrewReroute((double) units * 2.02 + 11.1, (double) units * 2.64 + 11.0);
        score += (long) ancillaryShareCharterFuelOrderCrewRerouteRes;
        String stampCharterFuelOrderSlottingRes = VTSCharterFuelOrderAuditHook.stampCharterFuelOrderSlotting("agent", "batch", 2532L, 1724L);
        notes = notes + ("," + stampCharterFuelOrderSlottingRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFuelOrderRerouteRes = VTSCharterFuelOrderCalc.yieldPerMileCharterFuelOrderReroute((double) units * 1.79 + 5.7, (double) units * 1.78 + 11.1);
        score += (long) yieldPerMileCharterFuelOrderRerouteRes;
        double delayCompensationCharterFuelOrderRadarRes = VTSCharterFuelOrderCalc.delayCompensationCharterFuelOrderRadar((double) units * 3.2 + 11.9, (double) units * 2.16 + 4.0, (double) units * 0.8 + 3.6, (double) units * 1.41 + 22.9, (double) units * 3.45 + 29.0);
        score += (long) delayCompensationCharterFuelOrderRadarRes;
        long decayedCharterFuelOrderBalanceRes = VTSCharterFuelOrder.decayedCharterFuelOrderBalance(354L, 1115L);
        score += decayedCharterFuelOrderBalanceRes;
        String reactCharterFuelOrderHoldStrictRes = VTSCharterFuelOrderHandler.reactCharterFuelOrderHoldStrict("pump", 848L, 19L);
        notes = notes + (";" + reactCharterFuelOrderHoldStrictRes);
        long spreadOfCharterFuelOrderMileageRes = VTSCharterFuelOrderJob.spreadOfCharterFuelOrderMileage(new ArrayList<>(List.of(units * 5L + 37L, units * 6L + 24L, units * 6L + 34L, units * 7L + 22L, units * 1L + 3L)));
        score += spreadOfCharterFuelOrderMileageRes;
        double loadFactorPctCharterFuelOrderTowRes = VTSCharterFuelOrderCalc.loadFactorPctCharterFuelOrderTow((double) units * 2.65 + 19.5, (double) units * 3.34 + 1.6);
        score += (long) loadFactorPctCharterFuelOrderTowRes;
        double turnBufferMinCharterFuelOrderGateRes = VTSCharterFuelOrderCalc.turnBufferMinCharterFuelOrderGate((double) units * 3.76 + 9.9, (double) units * 3.1 + 23.5, (double) units * 2.47 + 5.1, (double) units * 2.67 + 23.3);
        score += (long) turnBufferMinCharterFuelOrderGateRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterFuelOrderUpgradeTreeRes = VTSCharterFuelOrderPolicy.judgeCharterFuelOrderUpgradeTree(units * 2L + 8L, units * 3L + 6L, units * 3L + 24L);
        notes = notes + ("," + judgeCharterFuelOrderUpgradeTreeRes);
        long longestStreakCharterFuelOrderGalleyRes = VTSCharterFuelOrderJob.longestStreakCharterFuelOrderGalley(new ArrayList<>(List.of(units * 1L + 14L, units * 5L + 19L, units * 9L + 24L, units * 2L + 29L, units * 8L + 26L)), units * 6L + 32L);
        score += longestStreakCharterFuelOrderGalleyRes;
        long fairShareCharterFuelOrderRes = VTSCharterFuelOrder.fairShareCharterFuelOrder(units * 8L + 17L, units * 6L + 2L);
        score += fairShareCharterFuelOrderRes;
        double tripFuelKgCharterFuelOrderSlottingRes = VTSCharterFuelOrderCalc.tripFuelKgCharterFuelOrderSlotting((double) units * 2.49 + 25.0, (double) units * 3.69 + 3.3, (double) units * 1.79 + 25.0, (double) units * 2.88 + 6.1);
        score += (long) tripFuelKgCharterFuelOrderSlottingRes;
        long sampledSumCharterFuelOrderTailRes = VTSCharterFuelOrderJob.sampledSumCharterFuelOrderTail(new ArrayList<>(List.of(units * 9L + 28L, units * 1L + 21L, units * 8L + 24L)));
        score += sampledSumCharterFuelOrderTailRes;
        String rateCharterFuelOrderDispatchMemberRes = VTSCharterFuelOrderPolicy.rateCharterFuelOrderDispatchMember(units * 5L + 25L, units * 1L + 20L, (units % 2L) == 1L);
        notes = notes + ("," + rateCharterFuelOrderDispatchMemberRes);
        long checkCharterFuelOrderCouponMaskRes = VTSCharterFuelOrderValidator.checkCharterFuelOrderCouponMask(2452L, 1648L);
        score += checkCharterFuelOrderCouponMaskRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCharterFuelOrderRes = VTSCharterFuelOrder.rankCharterFuelOrder(289L, 2247L, 1115L, true);
        score += rankCharterFuelOrderRes;
        boolean isDueCharterFuelOrderBeltRes = VTSCharterFuelOrderSchedule.isDueCharterFuelOrderBelt(2996L, 1521L, 2234L);
        if (isDueCharterFuelOrderBeltRes) score += 3L;
        long vetCharterFuelOrderPaxErrorsRes = VTSCharterFuelOrderValidator.vetCharterFuelOrderPaxErrors(units * 5L + 18L, units * 1L + 27L);
        score += vetCharterFuelOrderPaxErrorsRes;
        long decodeCharterFuelOrderRerouteRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderReroute("SECTOR");
        score += decodeCharterFuelOrderRerouteRes;
        double bagExcessFeeCharterFuelOrderTaxiRes = VTSCharterFuelOrderCalc.bagExcessFeeCharterFuelOrderTaxi((double) units * 3.2 + 27.6, (double) units * 3.65 + 17.5, (double) units * 1.16 + 28.8, (double) units * 2.67 + 10.2);
        score += (long) bagExcessFeeCharterFuelOrderTaxiRes;
        long excessCharterFuelOrderHangarRes = VTSCharterFuelOrderJob.excessCharterFuelOrderHangar(new ArrayList<>(List.of(48L, 65L, 14L)), 583L);
        score += excessCharterFuelOrderHangarRes;
        long nextOpenDayCharterFuelOrderLoungeRes = VTSCharterFuelOrderSchedule.nextOpenDayCharterFuelOrderLounge(units * 7L + 4L, new ArrayList<>(List.of(units * 7L + 28L, units * 9L + 17L, units * 3L + 20L, units * 9L + 21L, units * 4L + 33L)));
        score += nextOpenDayCharterFuelOrderLoungeRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterFuelOrderHoldLadderRes = VTSCharterFuelOrderPolicy.judgeCharterFuelOrderHoldLadder(units * 2L + 22L, units * 3L + 25L);
        notes = notes + ("/" + judgeCharterFuelOrderHoldLadderRes);
        long collapseRepeatsCharterFuelOrderCouponRes = VTSCharterFuelOrderJob.collapseRepeatsCharterFuelOrderCoupon(new ArrayList<>(List.of(units * 2L + 23L, units * 1L + 13L, units * 6L + 5L)));
        score += collapseRepeatsCharterFuelOrderCouponRes;
        long envelopeSumCharterFuelOrderMealRes = VTSCharterFuelOrderAdapter.envelopeSumCharterFuelOrderMeal(new ArrayList<>(List.of(units * 6L + 35L, units * 5L + 27L, units * 5L + 11L, units * 4L + 26L)));
        score += envelopeSumCharterFuelOrderMealRes;
        long respondCharterFuelOrderCabinWeightRes = VTSCharterFuelOrderHandler.respondCharterFuelOrderCabinWeight("invoice", 2098L, 2753L);
        score += respondCharterFuelOrderCabinWeightRes;
        String viewCharterFuelOrderDeiceRes = VTSCharterFuelOrderMapper.viewCharterFuelOrderDeice("A1", units * 1L + 19L);
        notes = notes + (";" + viewCharterFuelOrderDeiceRes);
        String gaugeCharterFuelOrderFillRes = VTSCharterFuelOrder.gaugeCharterFuelOrderFill(units * 5L + 11L, units * 5L + 20L);
        notes = notes + ("/" + gaugeCharterFuelOrderFillRes);
        String classifyCharterFuelOrderMealRes = VTSCharterFuelOrderPolicy.classifyCharterFuelOrderMeal(units * 1L + 2L, units * 8L + 32L, units * 2L + 5L);
        notes = notes + ("|" + classifyCharterFuelOrderMealRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterFuelOrderConnectRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderConnect("UPGRADE");
        score += decodeCharterFuelOrderConnectRes;
        List<Long> chunkByLoadCharterFuelOrderGalleyRes = VTSCharterFuelOrderJob.chunkByLoadCharterFuelOrderGalley(new ArrayList<>(List.of(units * 9L + 27L, units * 2L + 20L, units * 2L + 37L, units * 2L + 9L, units * 5L + 22L)), units * 7L + 30L);
        score += chunkByLoadCharterFuelOrderGalleyRes.size();
        List<Long> chunkByLoadCharterFuelOrderCouponRes = VTSCharterFuelOrderJob.chunkByLoadCharterFuelOrderCoupon(new ArrayList<>(List.of(units * 4L + 33L, units * 9L + 28L, units * 2L + 10L, units * 2L + 2L, units * 8L + 32L)), units * 6L + 2L);
        score += chunkByLoadCharterFuelOrderCouponRes.size();
        String snapshotCharterFuelOrderRadarRes = VTSCharterFuelOrderMapper.snapshotCharterFuelOrderRadar("", units * 9L + 23L);
        notes = notes + ("," + snapshotCharterFuelOrderRadarRes);
        String settledStateCharterFuelOrderRes = VTSCharterFuelOrder.settledStateCharterFuelOrder(new ArrayList<>(List.of(units * 5L + 9L, units * 5L + 12L, units * 6L + 20L, units * 8L + 40L, units * 7L + 13L)));
        notes = notes + (";" + settledStateCharterFuelOrderRes);
        double ancillaryShareCharterFuelOrderCrewRes = VTSCharterFuelOrderCalc.ancillaryShareCharterFuelOrderCrew((double) units * 1.59 + 27.3, (double) units * 1.91 + 11.9);
        score += (long) ancillaryShareCharterFuelOrderCrewRes;
        String windowForCharterFuelOrderRes = VTSCharterFuelOrder.windowForCharterFuelOrder(292L, 2L);
        notes = notes + ("/" + windowForCharterFuelOrderRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterFuelOrderSlotRes = VTSCharterFuelOrderMapper.labelCharterFuelOrderSlot("", units * 1L + 3L);
        notes = notes + (";" + labelCharterFuelOrderSlotRes);
        long decodeCharterFuelOrderMealRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderMeal("RADAR");
        score += decodeCharterFuelOrderMealRes;
        String encodeCharterFuelOrderRampRes = VTSCharterFuelOrderAdapter.encodeCharterFuelOrderRamp(units * 8L + 21L);
        notes = notes + (";" + encodeCharterFuelOrderRampRes);
        long pointsLoadingCharterFuelOrderRes = VTSCharterFuelOrder.pointsLoadingCharterFuelOrder(units * 5L + 11L, units * 2L + 13L);
        score += pointsLoadingCharterFuelOrderRes;
        double crewDutyHoursCharterFuelOrderMealRes = VTSCharterFuelOrderCalc.crewDutyHoursCharterFuelOrderMeal((double) units * 3.6 + 19.5, (double) units * 3.92 + 11.5, (double) units * 3.1 + 26.5);
        score += (long) crewDutyHoursCharterFuelOrderMealRes;
        long headroomCharterFuelOrderRes = VTSCharterFuelOrder.headroomCharterFuelOrder(2306L, 2576L);
        score += headroomCharterFuelOrderRes;
        boolean absorbCharterFuelOrderPalletAcceptsRes = VTSCharterFuelOrderHandler.absorbCharterFuelOrderPalletAccepts("unknown", units * 6L + 14L, units * 5L + 39L);
        if (absorbCharterFuelOrderPalletAcceptsRes) score += 3L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterFuelOrderBeltRes = VTSCharterFuelOrderMapper.exportCharterFuelOrderBelt(units * 8L + 33L, "B2");
        notes = notes + (";" + exportCharterFuelOrderBeltRes);
        String classifyCharterFuelOrderStandLadderRes = VTSCharterFuelOrderPolicy.classifyCharterFuelOrderStandLadder(units * 6L + 28L, units * 7L + 29L);
        notes = notes + ("/" + classifyCharterFuelOrderStandLadderRes);
        long excessCharterFuelOrderTaxiRes = VTSCharterFuelOrderJob.excessCharterFuelOrderTaxi(new ArrayList<>(List.of(26L, 16L, 72L, 75L)), 1343L);
        score += excessCharterFuelOrderTaxiRes;
        long checkCharterFuelOrderTurnMaskRes = VTSCharterFuelOrderValidator.checkCharterFuelOrderTurnMask(units * 8L + 12L, units * 4L + 9L);
        score += checkCharterFuelOrderTurnMaskRes;
        String gradeCharterFuelOrderStandScoreRes = VTSCharterFuelOrderPolicy.gradeCharterFuelOrderStandScore(units * 4L + 7L, units * 1L + 32L, units * 6L + 37L);
        notes = notes + ("," + gradeCharterFuelOrderStandScoreRes);
        long nextOpenDayCharterFuelOrderSlotRes = VTSCharterFuelOrderSchedule.nextOpenDayCharterFuelOrderSlot(1604L, new ArrayList<>(List.of(60L, 30L, 13L, 82L)));
        score += nextOpenDayCharterFuelOrderSlotRes;
        long longestStreakCharterFuelOrderRadarRes = VTSCharterFuelOrderJob.longestStreakCharterFuelOrderRadar(new ArrayList<>(List.of(57L, 13L, 31L, 6L)), 2794L);
        score += longestStreakCharterFuelOrderRadarRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterFuelOrderSlottingScoreRes = VTSCharterFuelOrderPolicy.decideCharterFuelOrderSlottingScore(1356L, 520L, 1587L);
        notes = notes + ("|" + decideCharterFuelOrderSlottingScoreRes);
        long sampledSumCharterFuelOrderTowRes = VTSCharterFuelOrderJob.sampledSumCharterFuelOrderTow(new ArrayList<>(List.of(units * 3L + 4L, units * 3L + 30L, units * 9L + 22L, units * 5L + 11L)));
        score += sampledSumCharterFuelOrderTowRes;
        String receiveCharterFuelOrderFareStrictRes = VTSCharterFuelOrderHandler.receiveCharterFuelOrderFareStrict("invoice", 1910L, 15L);
        notes = notes + ("/" + receiveCharterFuelOrderFareStrictRes);
        String encodeCharterFuelOrderCabinRes = VTSCharterFuelOrderAdapter.encodeCharterFuelOrderCabin(1898L);
        notes = notes + (";" + encodeCharterFuelOrderCabinRes);
        long tallyCharterFuelOrderCouponWeightRes = VTSCharterFuelOrder.tallyCharterFuelOrderCouponWeight(530L);
        score += tallyCharterFuelOrderCouponWeightRes;
        String respondCharterFuelOrderHangarRes = VTSCharterFuelOrderHandler.respondCharterFuelOrderHangar("unknown", units * 7L + 15L);
        notes = notes + ("/" + respondCharterFuelOrderHangarRes);
        String routeCharterFuelOrderPushbackScoreRes = VTSCharterFuelOrderPolicy.routeCharterFuelOrderPushbackScore(2934L, 1482L, 1750L);
        notes = notes + ("," + routeCharterFuelOrderPushbackScoreRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterFuelOrderUpgradeRes = VTSCharterFuelOrderMapper.labelCharterFuelOrderUpgrade(units * 9L + 40L, "");
        notes = notes + (";" + labelCharterFuelOrderUpgradeRes);
        String receiveCharterFuelOrderBeltRes = VTSCharterFuelOrderHandler.receiveCharterFuelOrderBelt("uplift", 2684L);
        notes = notes + ("|" + receiveCharterFuelOrderBeltRes);
        long staggerCharterFuelOrderRes = VTSCharterFuelOrder.staggerCharterFuelOrder(units * 3L + 24L, units * 8L + 17L, units * 8L + 28L);
        score += staggerCharterFuelOrderRes;
        String stampCharterFuelOrderHoldRes = VTSCharterFuelOrderAuditHook.stampCharterFuelOrderHold("desk", "desk", 2844L, 475L);
        notes = notes + ("," + stampCharterFuelOrderHoldRes);
        String receiveCharterFuelOrderDispatchRes = VTSCharterFuelOrderHandler.receiveCharterFuelOrderDispatch("unknown", 1973L);
        notes = notes + (";" + receiveCharterFuelOrderDispatchRes);
        long cappedAverageCharterFuelOrderRes = VTSCharterFuelOrder.cappedAverageCharterFuelOrder(new ArrayList<>(List.of(45L, 32L, 20L, 23L, 84L)), new ArrayList<>(List.of(81L, 57L, 22L, 24L)));
        score += cappedAverageCharterFuelOrderRes;
        String decideCharterFuelOrderPaxRes = VTSCharterFuelOrderPolicy.decideCharterFuelOrderPax(units * 6L + 8L, units * 7L + 19L, units * 8L + 24L);
        notes = notes + ("/" + decideCharterFuelOrderPaxRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterFuelOrderPaxRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderPax("PALLET");
        score += decodeCharterFuelOrderPaxRes;
        String calendarCharterFuelOrderRes = VTSCharterFuelOrder.calendarCharterFuelOrder(units * 2L + 11L, units * 1L + 40L);
        notes = notes + (";" + calendarCharterFuelOrderRes);
        String labelCharterFuelOrderGateRes = VTSCharterFuelOrderMapper.labelCharterFuelOrderGate("A1", units * 5L + 20L);
        notes = notes + ("," + labelCharterFuelOrderGateRes);
        double crewDutyHoursCharterFuelOrderDispatchRes = VTSCharterFuelOrderCalc.crewDutyHoursCharterFuelOrderDispatch((double) units * 3.8 + 28.0, (double) units * 3.3 + 7.3, (double) units * 1.8 + 29.1);
        score += (long) crewDutyHoursCharterFuelOrderDispatchRes;
        long handleCharterFuelOrderGalleyAmountRes = VTSCharterFuelOrderHandler.handleCharterFuelOrderGalleyAmount("weather", units * 5L + 28L, units * 5L + 27L);
        score += handleCharterFuelOrderGalleyAmountRes;
        String severityCharterFuelOrderFareRes = VTSCharterFuelOrderAuditHook.severityCharterFuelOrderFare(caseId + "-d", units * 2L + 1L, units * 1L + 37L);
        notes = notes + ("|" + severityCharterFuelOrderFareRes);
        String encodeCharterFuelOrderBlockRes = VTSCharterFuelOrderAdapter.encodeCharterFuelOrderBlock(units * 7L + 6L);
        notes = notes + ("|" + encodeCharterFuelOrderBlockRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterFuelOrderTowRes = VTSCharterFuelOrderJob.longestStreakCharterFuelOrderTow(new ArrayList<>(List.of(units * 1L + 30L, units * 1L + 9L, units * 5L + 27L, units * 9L + 10L, units * 4L + 15L)), units * 5L + 12L);
        score += longestStreakCharterFuelOrderTowRes;
        double reserveFuelKgCharterFuelOrderCrewRes = VTSCharterFuelOrderCalc.reserveFuelKgCharterFuelOrderCrew((double) units * 1.74 + 10.2, (double) units * 3.56 + 24.8, (double) units * 1.72 + 4.1);
        score += (long) reserveFuelKgCharterFuelOrderCrewRes;
        long collapseRepeatsCharterFuelOrderDispatchRes = VTSCharterFuelOrderJob.collapseRepeatsCharterFuelOrderDispatch(new ArrayList<>(List.of(units * 6L + 11L, units * 6L + 3L, units * 9L + 13L, units * 8L + 19L)));
        score += collapseRepeatsCharterFuelOrderDispatchRes;
        long nextOpenDayCharterFuelOrderGateRes = VTSCharterFuelOrderSchedule.nextOpenDayCharterFuelOrderGate(54L, new ArrayList<>(List.of(40L, 61L, 87L, 74L)));
        score += nextOpenDayCharterFuelOrderGateRes;
        long countSwitchesCharterFuelOrderRes = VTSCharterFuelOrder.countSwitchesCharterFuelOrder(new ArrayList<>(List.of(units * 1L + 23L, units * 4L + 11L, units * 1L + 40L, units * 3L + 24L, units * 6L + 21L)));
        score += countSwitchesCharterFuelOrderRes;
        String respondCharterFuelOrderSlotStrictRes = VTSCharterFuelOrderHandler.respondCharterFuelOrderSlotStrict("gate", 213L, 43L);
        notes = notes + ("," + respondCharterFuelOrderSlotStrictRes);
        long sampledSumCharterFuelOrderTaxiRes = VTSCharterFuelOrderJob.sampledSumCharterFuelOrderTaxi(new ArrayList<>(List.of(units * 2L + 14L, units * 6L + 27L, units * 4L + 23L, units * 1L + 5L)));
        score += sampledSumCharterFuelOrderTaxiRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterFuelOrderSlotRes = VTSCharterFuelOrderAdapter.wrapCharterFuelOrderSlot("FARE", 2647L);
        notes = notes + ("|" + wrapCharterFuelOrderSlotRes);
        double tripFuelKgCharterFuelOrderTowRes = VTSCharterFuelOrderCalc.tripFuelKgCharterFuelOrderTow((double) units * 1.05 + 11.3, (double) units * 3.9 + 15.9, (double) units * 1.68 + 26.5, (double) units * 2.83 + 19.1);
        score += (long) tripFuelKgCharterFuelOrderTowRes;
        long ageCharterFuelOrderRes = VTSCharterFuelOrder.ageCharterFuelOrder(1224L, 904L);
        score += ageCharterFuelOrderRes;
        boolean validateCharterFuelOrderHangarOkRes = VTSCharterFuelOrderValidator.validateCharterFuelOrderHangarOk(819L, 43L);
        if (validateCharterFuelOrderHangarOkRes) score += 5L;
        long scoreCharterFuelOrderRes = VTSCharterFuelOrder.scoreCharterFuelOrder(2974L, 957L, 156L, true);
        score += scoreCharterFuelOrderRes;
        String inspectCharterFuelOrderTowVerdictRes = VTSCharterFuelOrderValidator.inspectCharterFuelOrderTowVerdict(223L, 170L);
        notes = notes + (";" + inspectCharterFuelOrderTowVerdictRes);
        long longestStreakCharterFuelOrderLoadRes = VTSCharterFuelOrderJob.longestStreakCharterFuelOrderLoad(new ArrayList<>(List.of(70L, 18L, 68L, 37L, 60L)), 1699L);
        score += longestStreakCharterFuelOrderLoadRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterFuelOrderMileageRes = VTSCharterFuelOrderJob.runningBalanceCharterFuelOrderMileage(new ArrayList<>(List.of(64L, 12L, 30L, 6L)), 1368L);
        score += runningBalanceCharterFuelOrderMileageRes;
        String severityCharterFuelOrderCabinRes = VTSCharterFuelOrderAuditHook.severityCharterFuelOrderCabin("agent", 2310L, 1364L);
        notes = notes + ("|" + severityCharterFuelOrderCabinRes);
        String viewCharterFuelOrderStandRes = VTSCharterFuelOrderMapper.viewCharterFuelOrderStand("", units * 7L + 30L);
        notes = notes + (";" + viewCharterFuelOrderStandRes);
        long inspectCharterFuelOrderUpgradeErrorsRes = VTSCharterFuelOrderValidator.inspectCharterFuelOrderUpgradeErrors(720L, 2979L);
        score += inspectCharterFuelOrderUpgradeErrorsRes;
        String windowNowCharterFuelOrderDeiceRes = VTSCharterFuelOrderSchedule.windowNowCharterFuelOrderDeice(units * 4L + 37L, units * 5L + 16L);
        notes = notes + ("|" + windowNowCharterFuelOrderDeiceRes);
        boolean screenCharterFuelOrderRampOkRes = VTSCharterFuelOrderValidator.screenCharterFuelOrderRampOk(1942L, 2317L);
        if (screenCharterFuelOrderRampOkRes) score += 5L;
        boolean checkWindowCharterFuelOrderRes = VTSCharterFuelOrder.checkWindowCharterFuelOrder(1778L, 1318L, 2693L);
        if (checkWindowCharterFuelOrderRes) score += 3L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterFuelOrderKioskRes = VTSCharterFuelOrderAdapter.decodeCharterFuelOrderKiosk("PUSHBACK");
        score += decodeCharterFuelOrderKioskRes;
        List<Long> rationCharterFuelOrderRes = VTSCharterFuelOrder.rationCharterFuelOrder(new ArrayList<>(List.of(36L, 13L, 13L)), 2059L);
        score += rationCharterFuelOrderRes.size();
        String routeCharterFuelOrderCargoLadderRes = VTSCharterFuelOrderPolicy.routeCharterFuelOrderCargoLadder(2897L, 266L);
        notes = notes + ("," + routeCharterFuelOrderCargoLadderRes);
        String classifyCharterFuelOrderLoadRes = VTSCharterFuelOrder.classifyCharterFuelOrderLoad((double) units * 0.63 + 12.5, (double) units * 2.58 + 20.3, (double) units * 1.09 + 4.8);
        notes = notes + ("|" + classifyCharterFuelOrderLoadRes);
        long routeApprovalCharterFuelOrderRes = VTSCharterFuelOrder.routeApprovalCharterFuelOrder(74L, 2947L);
        score += routeApprovalCharterFuelOrderRes;
        String digestCharterFuelOrderHoldRes = VTSCharterFuelOrderMapper.digestCharterFuelOrderHold("", units * 4L + 29L);
        notes = notes + ("," + digestCharterFuelOrderHoldRes);
        long priceCharterFuelOrderSlottingFactorRes = VTSCharterFuelOrder.priceCharterFuelOrderSlottingFactor(units * 9L + 38L);
        score += priceCharterFuelOrderSlottingFactorRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCharterFuelOrderRes = VTSCharterFuelOrder.withinLimitCharterFuelOrder((double) units * 0.53 + 10.0, (double) units * 3.53 + 26.4, (double) units * 1.05 + 5.2);
        if (withinLimitCharterFuelOrderRes) score += 3L;
        long missedRunsCharterFuelOrderTowRes = VTSCharterFuelOrderSchedule.missedRunsCharterFuelOrderTow(units * 9L + 36L, units * 6L + 21L);
        score += missedRunsCharterFuelOrderTowRes;
        String gradeCharterFuelOrderSlottingRes = VTSCharterFuelOrderPolicy.gradeCharterFuelOrderSlotting(units * 1L + 32L, units * 9L + 7L, units * 7L + 18L);
        notes = notes + ("/" + gradeCharterFuelOrderSlottingRes);
        String severityCharterFuelOrderGalleyRes = VTSCharterFuelOrderAuditHook.severityCharterFuelOrderGalley(caseId + "-d", units * 6L + 25L, units * 3L + 14L);
        notes = notes + ("/" + severityCharterFuelOrderGalleyRes);
        long netDifferenceCharterFuelOrderRes = VTSCharterFuelOrder.netDifferenceCharterFuelOrder(new ArrayList<>(List.of(units * 8L + 8L, units * 2L + 13L, units * 1L + 23L, units * 7L + 25L)), new ArrayList<>(List.of(units * 6L + 36L, units * 3L + 39L, units * 8L + 25L, units * 9L + 29L)), units * 7L + 26L);
        score += netDifferenceCharterFuelOrderRes;
        long handleCharterFuelOrderKioskAmountRes = VTSCharterFuelOrderHandler.handleCharterFuelOrderKioskAmount("invoice", units * 9L + 7L, units * 7L + 8L);
        score += handleCharterFuelOrderKioskAmountRes;
        long batchCountCharterFuelOrderCouponRes = VTSCharterFuelOrderJob.batchCountCharterFuelOrderCoupon(new ArrayList<>(List.of(64L, 7L, 63L, 86L)), 704L);
        score += batchCountCharterFuelOrderCouponRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterFuelOrderRerouteScoreRes = VTSCharterFuelOrderPolicy.classifyCharterFuelOrderRerouteScore(units * 4L + 8L, units * 8L + 33L, units * 8L + 10L);
        notes = notes + ("/" + classifyCharterFuelOrderRerouteScoreRes);
        long steppedPenaltyCharterFuelOrderRes = VTSCharterFuelOrder.steppedPenaltyCharterFuelOrder(2008L, 200L);
        score += steppedPenaltyCharterFuelOrderRes;
        String inspectCharterFuelOrderDeiceNotesRes = VTSCharterFuelOrderValidator.inspectCharterFuelOrderDeiceNotes(359L, 1938L);
        notes = notes + ("|" + inspectCharterFuelOrderDeiceNotesRes);
        long respondCharterFuelOrderFareAmountRes = VTSCharterFuelOrderHandler.respondCharterFuelOrderFareAmount("dispatch", 1614L, 2015L);
        score += respondCharterFuelOrderFareAmountRes;
        long runningBalanceCharterFuelOrderTowRes = VTSCharterFuelOrderJob.runningBalanceCharterFuelOrderTow(new ArrayList<>(List.of(units * 7L + 25L, units * 4L + 30L, units * 2L + 5L)), units * 4L + 36L);
        score += runningBalanceCharterFuelOrderTowRes;
        boolean vetCharterFuelOrderCargoOkRes = VTSCharterFuelOrderValidator.vetCharterFuelOrderCargoOk(2663L, 2674L);
        if (vetCharterFuelOrderCargoOkRes) score += 3L;
        long weighCharterFuelOrderAgingRes = VTSCharterFuelOrder.weighCharterFuelOrderAging(units * 5L + 25L, units * 4L + 6L);
        score += weighCharterFuelOrderAgingRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterFuelOrder review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterFuelOrderUpliftErrorsRes = VTSCharterFuelOrderValidator.validateCharterFuelOrderUpliftErrors(1170L, 396L);
        score += validateCharterFuelOrderUpliftErrorsRes;
        List<Long> tallyBandsCharterFuelOrderConnectRes = VTSCharterFuelOrderJob.tallyBandsCharterFuelOrderConnect(new ArrayList<>(List.of(units * 6L + 12L, units * 2L + 5L, units * 8L + 30L, units * 6L + 19L)));
        score += tallyBandsCharterFuelOrderConnectRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterFuelOrder(String caseId, long units) {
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
