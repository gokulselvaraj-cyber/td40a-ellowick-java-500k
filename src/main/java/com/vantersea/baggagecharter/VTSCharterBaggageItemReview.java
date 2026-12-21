package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterBaggageItem: runs every rule and layer of the entity in steps. */
public final class VTSCharterBaggageItemReview {
    private VTSCharterBaggageItemReview() {}

    // CharterBaggageItem review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterBaggageItemFareRes = VTSCharterBaggageItemAuditHook.trailCharterBaggageItemFare(caseId + "-b", caseId + "-a", units * 2L + 27L, units * 1L + 33L);
        notes = notes + ("," + trailCharterBaggageItemFareRes);
        long cappedAverageCharterBaggageItemRes = VTSCharterBaggageItem.cappedAverageCharterBaggageItem(new ArrayList<>(List.of(51L, 85L, 1L, 90L)), new ArrayList<>(List.of(16L, 43L, 66L)));
        score += cappedAverageCharterBaggageItemRes;
        long receiveCharterBaggageItemBagAmountRes = VTSCharterBaggageItemHandler.receiveCharterBaggageItemBagAmount("hangar", units * 3L + 34L, units * 9L + 12L);
        score += receiveCharterBaggageItemBagAmountRes;
        String negotiateCharterBaggageItemTaxiTailRes = VTSCharterBaggageItemAdapter.negotiateCharterBaggageItemTaxiTail(976L, "UPGRADE");
        notes = notes + ("," + negotiateCharterBaggageItemTaxiTailRes);
        String decideCharterBaggageItemHangarScoreRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemHangarScore(611L, 1691L, 2204L);
        notes = notes + ("/" + decideCharterBaggageItemHangarScoreRes);
        double ancillaryShareCharterBaggageItemFuelRes = VTSCharterBaggageItemCalc.ancillaryShareCharterBaggageItemFuel((double) units * 3.44 + 24.6, (double) units * 1.87 + 9.3);
        score += (long) ancillaryShareCharterBaggageItemFuelRes;
        long handleCharterBaggageItemHangarWeightRes = VTSCharterBaggageItemHandler.handleCharterBaggageItemHangarWeight("deice", 1530L, 2970L);
        score += handleCharterBaggageItemHangarWeightRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterBaggageItemRerouteRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemReroute(new ArrayList<>(List.of(units * 4L + 28L, units * 4L + 3L, units * 6L + 2L, units * 2L + 17L, units * 5L + 18L)));
        score += collapseRepeatsCharterBaggageItemRerouteRes;
        double reserveFuelKgCharterBaggageItemCargoRes = VTSCharterBaggageItemCalc.reserveFuelKgCharterBaggageItemCargo((double) units * 2.44 + 14.5, (double) units * 2.21 + 20.9, (double) units * 3.8 + 28.6);
        score += (long) reserveFuelKgCharterBaggageItemCargoRes;
        long forecastCharterBaggageItemRecentRes = VTSCharterBaggageItem.forecastCharterBaggageItemRecent(new ArrayList<>(List.of(87L, 44L, 47L, 75L, 12L)));
        score += forecastCharterBaggageItemRecentRes;
        long prorateCharterBaggageItemDaysRes = VTSCharterBaggageItem.prorateCharterBaggageItemDays(565L, 1582L, 2752L);
        score += prorateCharterBaggageItemDaysRes;
        String exportCharterBaggageItemFuelRes = VTSCharterBaggageItemMapper.exportCharterBaggageItemFuel("B2", (double) units * 0.92 + 27.0);
        notes = notes + ("/" + exportCharterBaggageItemFuelRes);
        long nextRunCharterBaggageItemTaxiRes = VTSCharterBaggageItemSchedule.nextRunCharterBaggageItemTaxi(units * 8L + 36L);
        score += nextRunCharterBaggageItemTaxiRes;
        String exportCharterBaggageItemBeltRes = VTSCharterBaggageItemMapper.exportCharterBaggageItemBelt((units % 2L) == 1L, (double) units * 0.86 + 10.4, "");
        notes = notes + ("/" + exportCharterBaggageItemBeltRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterBaggageItemBlockRes = VTSCharterBaggageItemSchedule.nextOpenDayCharterBaggageItemBlock(1932L, new ArrayList<>(List.of(84L, 75L, 3L)));
        score += nextOpenDayCharterBaggageItemBlockRes;
        List<Long> apportionCharterBaggageItemLinesRes = VTSCharterBaggageItem.apportionCharterBaggageItemLines(2986L, new ArrayList<>(List.of(34L, 74L, 31L)));
        score += apportionCharterBaggageItemLinesRes.size();
        long delayCharterBaggageItemRetryRes = VTSCharterBaggageItem.delayCharterBaggageItemRetry(38L, 2798L, 200L);
        score += delayCharterBaggageItemRetryRes;
        long nextRunCharterBaggageItemWeatherRes = VTSCharterBaggageItemSchedule.nextRunCharterBaggageItemWeather(units * 4L + 28L);
        score += nextRunCharterBaggageItemWeatherRes;
        List<Long> rationCharterBaggageItemRes = VTSCharterBaggageItem.rationCharterBaggageItem(new ArrayList<>(List.of(units * 3L + 24L, units * 6L + 20L, units * 1L + 5L)), units * 7L + 11L);
        score += rationCharterBaggageItemRes.size();
        String gradeCharterBaggageItemConnectMemberRes = VTSCharterBaggageItemPolicy.gradeCharterBaggageItemConnectMember(2736L, 590L, true);
        notes = notes + ("," + gradeCharterBaggageItemConnectMemberRes);
        long receiveCharterBaggageItemDispatchWeightRes = VTSCharterBaggageItemHandler.receiveCharterBaggageItemDispatchWeight("cargo", 2688L, 2084L);
        score += receiveCharterBaggageItemDispatchWeightRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterBaggageItemPaxErrorsRes = VTSCharterBaggageItemValidator.vetCharterBaggageItemPaxErrors((double) units * 3.84 + 7.8, units * 1L + 10L);
        score += vetCharterBaggageItemPaxErrorsRes;
        long routeApprovalCharterBaggageItemRes = VTSCharterBaggageItem.routeApprovalCharterBaggageItem(units * 8L + 36L, units * 9L + 22L);
        score += routeApprovalCharterBaggageItemRes;
        long nextRunCharterBaggageItemCabinRes = VTSCharterBaggageItemSchedule.nextRunCharterBaggageItemCabin(units * 1L + 28L);
        score += nextRunCharterBaggageItemCabinRes;
        long smoothCharterBaggageItemDemandRes = VTSCharterBaggageItem.smoothCharterBaggageItemDemand(new ArrayList<>(List.of(62L, 53L, 45L)));
        score += smoothCharterBaggageItemDemandRes;
        long staggerCharterBaggageItemRes = VTSCharterBaggageItem.staggerCharterBaggageItem(1255L, 1855L, 1388L);
        score += staggerCharterBaggageItemRes;
        long inspectCharterBaggageItemDispatchErrorsRes = VTSCharterBaggageItemValidator.inspectCharterBaggageItemDispatchErrors((double) units * 2.24 + 5.2, units * 6L + 14L);
        score += inspectCharterBaggageItemDispatchErrorsRes;
        String decideCharterBaggageItemSectorScoreRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemSectorScore(349L, 1560L, 2161L);
        notes = notes + (";" + decideCharterBaggageItemSectorScoreRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterBaggageItemBoardingRes = VTSCharterBaggageItemJob.runningBalanceCharterBaggageItemBoarding(new ArrayList<>(List.of(units * 8L + 28L, units * 5L + 35L, units * 5L + 29L, units * 5L + 16L)), units * 8L + 12L);
        score += runningBalanceCharterBaggageItemBoardingRes;
        double deiceFluidLitresCharterBaggageItemRerouteRes = VTSCharterBaggageItemCalc.deiceFluidLitresCharterBaggageItemReroute((double) units * 0.82 + 9.0, (double) units * 1.01 + 16.5, (double) units * 1.88 + 13.5);
        score += (long) deiceFluidLitresCharterBaggageItemRerouteRes;
        String trailCharterBaggageItemPushbackRes = VTSCharterBaggageItemAuditHook.trailCharterBaggageItemPushback("desk", "ops", 2941L, 491L);
        notes = notes + (";" + trailCharterBaggageItemPushbackRes);
        String labelCharterBaggageItemSlottingRes = VTSCharterBaggageItemMapper.labelCharterBaggageItemSlotting((units % 2L) == 0L, "A1", (double) units * 1.31 + 7.9);
        notes = notes + ("|" + labelCharterBaggageItemSlottingRes);
        String decideCharterBaggageItemDeiceLadderRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemDeiceLadder(491L, 563L);
        notes = notes + ("," + decideCharterBaggageItemDeiceLadderRes);
        String decideCharterBaggageItemSectorRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemSector(2156L, 2762L, 1902L);
        notes = notes + ("/" + decideCharterBaggageItemSectorRes);
        double ancillaryShareCharterBaggageItemBoardingRes = VTSCharterBaggageItemCalc.ancillaryShareCharterBaggageItemBoarding((double) units * 1.21 + 26.7, (double) units * 3.76 + 26.1);
        score += (long) ancillaryShareCharterBaggageItemBoardingRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterBaggageItemRadarRes = VTSCharterBaggageItemSchedule.nextOpenDayCharterBaggageItemRadar(units * 1L + 40L, new ArrayList<>(List.of(units * 5L + 9L, units * 5L + 13L, units * 4L + 19L, units * 6L + 27L)));
        score += nextOpenDayCharterBaggageItemRadarRes;
        long runningBalanceCharterBaggageItemMealRes = VTSCharterBaggageItemJob.runningBalanceCharterBaggageItemMeal(new ArrayList<>(List.of(3L, 52L, 17L, 77L)), 544L);
        score += runningBalanceCharterBaggageItemMealRes;
        String checkpointCharterBaggageItemTaxiRes = VTSCharterBaggageItemAuditHook.checkpointCharterBaggageItemTaxi("batch", 418L);
        notes = notes + ("/" + checkpointCharterBaggageItemTaxiRes);
        long missedRunsCharterBaggageItemTaxiRes = VTSCharterBaggageItemSchedule.missedRunsCharterBaggageItemTaxi(743L, 391L);
        score += missedRunsCharterBaggageItemTaxiRes;
        String checkCharterBaggageItemFareNotesRes = VTSCharterBaggageItemValidator.checkCharterBaggageItemFareNotes((double) units * 3.04 + 2.1, units * 6L + 22L);
        notes = notes + (";" + checkCharterBaggageItemFareNotesRes);
        long inspectCharterBaggageItemPushbackMaskRes = VTSCharterBaggageItemValidator.inspectCharterBaggageItemPushbackMask(12.7, 2570L);
        score += inspectCharterBaggageItemPushbackMaskRes;
        String auditCharterBaggageItemRes = VTSCharterBaggageItem.auditCharterBaggageItem("ops", "agent", 1499L, 1131L);
        notes = notes + ("/" + auditCharterBaggageItemRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterBaggageItemHangarRes = VTSCharterBaggageItemCalc.yieldPerMileCharterBaggageItemHangar((double) units * 1.62 + 19.2, (double) units * 1.93 + 29.0);
        score += (long) yieldPerMileCharterBaggageItemHangarRes;
        String exportCharterBaggageItemCouponRes = VTSCharterBaggageItemMapper.exportCharterBaggageItemCoupon("B2", (double) units * 2.83 + 9.9);
        notes = notes + (";" + exportCharterBaggageItemCouponRes);
        boolean validateCharterBaggageItemWeatherOkRes = VTSCharterBaggageItemValidator.validateCharterBaggageItemWeatherOk((double) units * 1.82 + 25.8, units * 6L + 15L);
        if (validateCharterBaggageItemWeatherOkRes) score += 7L;
        String stateOfServiceCharterBaggageItemRes = VTSCharterBaggageItem.stateOfServiceCharterBaggageItem(2159L, 2181L);
        notes = notes + (";" + stateOfServiceCharterBaggageItemRes);
        long decodeCharterBaggageItemUpgradeRes = VTSCharterBaggageItemAdapter.decodeCharterBaggageItemUpgrade("FARE");
        score += decodeCharterBaggageItemUpgradeRes;
        long runningBalanceCharterBaggageItemRampRes = VTSCharterBaggageItemJob.runningBalanceCharterBaggageItemRamp(new ArrayList<>(List.of(14L, 5L, 38L, 10L)), 898L);
        score += runningBalanceCharterBaggageItemRampRes;
        String stampCharterBaggageItemTowRes = VTSCharterBaggageItemAuditHook.stampCharterBaggageItemTow(caseId + "-d", caseId + "-a", units * 7L + 12L, units * 4L + 18L);
        notes = notes + ("/" + stampCharterBaggageItemTowRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeCharterBaggageItemFillRes = VTSCharterBaggageItem.gaugeCharterBaggageItemFill(1082L, 382L);
        notes = notes + (";" + gaugeCharterBaggageItemFillRes);
        String labelCharterBaggageItemBlockRes = VTSCharterBaggageItemMapper.labelCharterBaggageItemBlock("A1", (units % 2L) == 1L);
        notes = notes + (";" + labelCharterBaggageItemBlockRes);
        long splitCharterBaggageItemLevyRes = VTSCharterBaggageItem.splitCharterBaggageItemLevy(units * 2L + 13L, units * 5L + 13L, units * 2L + 35L);
        score += splitCharterBaggageItemLevyRes;
        String respondCharterBaggageItemFareRes = VTSCharterBaggageItemHandler.respondCharterBaggageItemFare("cabin", units * 1L + 18L);
        notes = notes + ("," + respondCharterBaggageItemFareRes);
        double turnBufferMinCharterBaggageItemTurnRes = VTSCharterBaggageItemCalc.turnBufferMinCharterBaggageItemTurn((double) units * 2.17 + 9.4, (double) units * 1.48 + 15.7, (double) units * 1.23 + 9.1, (double) units * 1.98 + 10.0);
        score += (long) turnBufferMinCharterBaggageItemTurnRes;
        long bucketCharterBaggageItemRes = VTSCharterBaggageItem.bucketCharterBaggageItem(800L, 1324L);
        score += bucketCharterBaggageItemRes;
        String wrapCharterBaggageItemDispatchRes = VTSCharterBaggageItemAdapter.wrapCharterBaggageItemDispatch("GATE", 743L);
        notes = notes + ("," + wrapCharterBaggageItemDispatchRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterBaggageItemSectorTreeRes = VTSCharterBaggageItemPolicy.judgeCharterBaggageItemSectorTree(units * 6L + 18L, units * 8L + 2L, units * 3L + 8L);
        notes = notes + ("," + judgeCharterBaggageItemSectorTreeRes);
        boolean screenCharterBaggageItemCabinOkRes = VTSCharterBaggageItemValidator.screenCharterBaggageItemCabinOk(38.7, 461L);
        if (screenCharterBaggageItemCabinOkRes) score += 5L;
        String digestCharterBaggageItemFareRes = VTSCharterBaggageItemMapper.digestCharterBaggageItemFare((units % 2L) == 0L, (double) units * 2.39 + 25.2, "A1");
        notes = notes + (";" + digestCharterBaggageItemFareRes);
        String decideCharterBaggageItemUpgradeLadderRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemUpgradeLadder(1048L, 2565L);
        notes = notes + ("," + decideCharterBaggageItemUpgradeLadderRes);
        String handleCharterBaggageItemLoadRes = VTSCharterBaggageItemHandler.handleCharterBaggageItemLoad("screen", 578L);
        notes = notes + ("/" + handleCharterBaggageItemLoadRes);
        long excessCharterBaggageItemBoardingRes = VTSCharterBaggageItemJob.excessCharterBaggageItemBoarding(new ArrayList<>(List.of(units * 1L + 31L, units * 1L + 22L, units * 5L + 27L)), units * 6L + 26L);
        score += excessCharterBaggageItemBoardingRes;
        double reserveFuelKgCharterBaggageItemStandRes = VTSCharterBaggageItemCalc.reserveFuelKgCharterBaggageItemStand((double) units * 2.82 + 13.0, (double) units * 0.55 + 16.2, (double) units * 0.58 + 21.2);
        score += (long) reserveFuelKgCharterBaggageItemStandRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterBaggageItemRerouteRes = VTSCharterBaggageItemJob.chunkByLoadCharterBaggageItemReroute(new ArrayList<>(List.of(15L, 24L, 24L)), 244L);
        score += chunkByLoadCharterBaggageItemRerouteRes.size();
        long rankCharterBaggageItemRes = VTSCharterBaggageItem.rankCharterBaggageItem(units * 2L + 13L, units * 7L + 28L, units * 6L + 18L, (units % 2L) == 1L);
        score += rankCharterBaggageItemRes;
        long runningBalanceCharterBaggageItemBeltRes = VTSCharterBaggageItemJob.runningBalanceCharterBaggageItemBelt(new ArrayList<>(List.of(units * 8L + 4L, units * 4L + 11L, units * 8L + 9L)), units * 9L + 23L);
        score += runningBalanceCharterBaggageItemBeltRes;
        long windowCharterBaggageItemMeanRes = VTSCharterBaggageItem.windowCharterBaggageItemMean(new ArrayList<>(List.of(61L, 25L, 80L)), 1636L);
        score += windowCharterBaggageItemMeanRes;
        double turnBufferMinCharterBaggageItemBagRes = VTSCharterBaggageItemCalc.turnBufferMinCharterBaggageItemBag((double) units * 1.84 + 10.1, (double) units * 1.46 + 12.2, (double) units * 2.7 + 24.9, (double) units * 3.42 + 26.7);
        score += (long) turnBufferMinCharterBaggageItemBagRes;
        String checkpointCharterBaggageItemStandRes = VTSCharterBaggageItemAuditHook.checkpointCharterBaggageItemStand("agent", 2284L);
        notes = notes + ("|" + checkpointCharterBaggageItemStandRes);
        String stampCharterBaggageItemBoardingRes = VTSCharterBaggageItemAuditHook.stampCharterBaggageItemBoarding("desk", "desk", 2038L, 253L);
        notes = notes + ("/" + stampCharterBaggageItemBoardingRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterBaggageItemBoardingRes = VTSCharterBaggageItemCalc.loadFactorPctCharterBaggageItemBoarding((double) units * 1.3 + 16.5, (double) units * 1.84 + 9.6);
        score += (long) loadFactorPctCharterBaggageItemBoardingRes;
        long spreadOfCharterBaggageItemStandRes = VTSCharterBaggageItemJob.spreadOfCharterBaggageItemStand(new ArrayList<>(List.of(units * 2L + 6L, units * 7L + 1L, units * 2L + 25L, units * 5L + 3L)));
        score += spreadOfCharterBaggageItemStandRes;
        long collapseRepeatsCharterBaggageItemDispatchRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemDispatch(new ArrayList<>(List.of(units * 4L + 33L, units * 7L + 29L, units * 8L + 26L, units * 9L + 20L)));
        score += collapseRepeatsCharterBaggageItemDispatchRes;
        double yieldPerMileCharterBaggageItemCouponRes = VTSCharterBaggageItemCalc.yieldPerMileCharterBaggageItemCoupon((double) units * 2.06 + 10.8, (double) units * 1.52 + 2.9);
        score += (long) yieldPerMileCharterBaggageItemCouponRes;
        long reconcileCharterBaggageItemRes = VTSCharterBaggageItem.reconcileCharterBaggageItem(new ArrayList<>(List.of(units * 9L + 34L, units * 5L + 18L, units * 4L + 22L, units * 4L + 38L)), new ArrayList<>(List.of(units * 5L + 15L, units * 5L + 32L, units * 3L + 9L, units * 6L + 22L, units * 9L + 13L)), units * 8L + 27L);
        score += reconcileCharterBaggageItemRes;
        String summaryCharterBaggageItemRadarRes = VTSCharterBaggageItemMapper.summaryCharterBaggageItemRadar((double) units * 0.9 + 10.3, (units % 2L) == 1L, "");
        notes = notes + ("," + summaryCharterBaggageItemRadarRes);
        long checkCharterBaggageItemGateErrorsRes = VTSCharterBaggageItemValidator.checkCharterBaggageItemGateErrors((double) units * 3.61 + 9.4, units * 8L + 30L);
        score += checkCharterBaggageItemGateErrorsRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterBaggageItemDispatchMemberRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemDispatchMember(units * 5L + 3L, units * 4L + 38L, (units % 2L) == 1L);
        notes = notes + (";" + decideCharterBaggageItemDispatchMemberRes);
        String labelCharterBaggageItemKioskRes = VTSCharterBaggageItemMapper.labelCharterBaggageItemKiosk((double) units * 3.43 + 15.9, (units % 2L) == 0L, "");
        notes = notes + ("," + labelCharterBaggageItemKioskRes);
        String decideCharterBaggageItemTaxiRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemTaxi(2355L, 1224L, 2005L);
        notes = notes + ("/" + decideCharterBaggageItemTaxiRes);
        String trailCharterBaggageItemApronRes = VTSCharterBaggageItemAuditHook.trailCharterBaggageItemApron(caseId + "-c", caseId + "-b", units * 7L + 37L, units * 5L + 8L);
        notes = notes + ("|" + trailCharterBaggageItemApronRes);
        String decideCharterBaggageItemHangarMemberRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemHangarMember(2032L, 612L, false);
        notes = notes + ("|" + decideCharterBaggageItemHangarMemberRes);
        long envelopeSumCharterBaggageItemHangarRes = VTSCharterBaggageItemAdapter.envelopeSumCharterBaggageItemHangar(new ArrayList<>(List.of(41L, 89L, 68L, 71L)));
        score += envelopeSumCharterBaggageItemHangarRes;
        String absorbCharterBaggageItemWeatherRes = VTSCharterBaggageItemHandler.absorbCharterBaggageItemWeather("upgrade", 2119L);
        notes = notes + (";" + absorbCharterBaggageItemWeatherRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterBaggageItemRes = VTSCharterBaggageItem.trailCharterBaggageItem(caseId + "-a", caseId + "-b", units * 3L + 12L, units * 8L + 38L);
        notes = notes + ("|" + trailCharterBaggageItemRes);
        String labelCharterBaggageItemUpgradeRes = VTSCharterBaggageItemMapper.labelCharterBaggageItemUpgrade("", (units % 2L) == 0L, (double) units * 1.33 + 5.9);
        notes = notes + ("/" + labelCharterBaggageItemUpgradeRes);
        List<Long> chunkByLoadCharterBaggageItemConnectRes = VTSCharterBaggageItemJob.chunkByLoadCharterBaggageItemConnect(new ArrayList<>(List.of(26L, 76L, 38L, 35L, 24L)), 1322L);
        score += chunkByLoadCharterBaggageItemConnectRes.size();
        double deiceFluidLitresCharterBaggageItemHangarRes = VTSCharterBaggageItemCalc.deiceFluidLitresCharterBaggageItemHangar((double) units * 3.41 + 21.7, (double) units * 2.26 + 20.8, (double) units * 1.45 + 1.2);
        score += (long) deiceFluidLitresCharterBaggageItemHangarRes;
        long decodeCharterBaggageItemTowRes = VTSCharterBaggageItemAdapter.decodeCharterBaggageItemTow("CREW");
        score += decodeCharterBaggageItemTowRes;
        String reactCharterBaggageItemUpgradeStrictRes = VTSCharterBaggageItemHandler.reactCharterBaggageItemUpgradeStrict("tail", 1356L, 15L);
        notes = notes + ("," + reactCharterBaggageItemUpgradeStrictRes);
        long nextOpenDayCharterBaggageItemFareRes = VTSCharterBaggageItemSchedule.nextOpenDayCharterBaggageItemFare(2012L, new ArrayList<>(List.of(70L, 3L, 63L)));
        score += nextOpenDayCharterBaggageItemFareRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterBaggageItemMealRes = VTSCharterBaggageItemAdapter.decodeCharterBaggageItemMeal("CABIN");
        score += decodeCharterBaggageItemMealRes;
        String snapshotCharterBaggageItemFareRes = VTSCharterBaggageItemMapper.snapshotCharterBaggageItemFare((double) units * 3.2 + 15.0, (units % 2L) == 0L, "");
        notes = notes + (";" + snapshotCharterBaggageItemFareRes);
        double reserveFuelKgCharterBaggageItemMealRes = VTSCharterBaggageItemCalc.reserveFuelKgCharterBaggageItemMeal((double) units * 3.19 + 15.5, (double) units * 1.45 + 1.0, (double) units * 3.79 + 20.9);
        score += (long) reserveFuelKgCharterBaggageItemMealRes;
        String encodeCharterBaggageItemCouponRes = VTSCharterBaggageItemAdapter.encodeCharterBaggageItemCoupon(2963L);
        notes = notes + ("|" + encodeCharterBaggageItemCouponRes);
        long collapseRepeatsCharterBaggageItemSlottingRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemSlotting(new ArrayList<>(List.of(units * 3L + 10L, units * 6L + 25L, units * 6L + 29L, units * 8L + 40L)));
        score += collapseRepeatsCharterBaggageItemSlottingRes;
        long parityCharterBaggageItemRes = VTSCharterBaggageItem.parityCharterBaggageItem(2997L);
        score += parityCharterBaggageItemRes;
        String negotiateCharterBaggageItemWeatherRes = VTSCharterBaggageItemAdapter.negotiateCharterBaggageItemWeather(2579L, "TAXI");
        notes = notes + ("|" + negotiateCharterBaggageItemWeatherRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterBaggageItemMealNotesRes = VTSCharterBaggageItemValidator.checkCharterBaggageItemMealNotes((double) units * 1.88 + 22.9, units * 9L + 18L);
        notes = notes + ("/" + checkCharterBaggageItemMealNotesRes);
        long ageCharterBaggageItemRes = VTSCharterBaggageItem.ageCharterBaggageItem(units * 8L + 32L, units * 7L + 29L);
        score += ageCharterBaggageItemRes;
        long handleCharterBaggageItemCouponWeightRes = VTSCharterBaggageItemHandler.handleCharterBaggageItemCouponWeight("deliver", 167L, 879L);
        score += handleCharterBaggageItemCouponWeightRes;
        long weighCharterBaggageItemAgingRes = VTSCharterBaggageItem.weighCharterBaggageItemAging(units * 6L + 12L, units * 2L + 31L);
        score += weighCharterBaggageItemAgingRes;
        long accrueLateCharterBaggageItemRes = VTSCharterBaggageItem.accrueLateCharterBaggageItem(units * 4L + 25L, units * 8L + 28L);
        score += accrueLateCharterBaggageItemRes;
        long runningBalanceCharterBaggageItemBlockRes = VTSCharterBaggageItemJob.runningBalanceCharterBaggageItemBlock(new ArrayList<>(List.of(73L, 77L, 35L, 32L, 5L)), 1271L);
        score += runningBalanceCharterBaggageItemBlockRes;
        String labelCharterBaggageItemDispatchRes = VTSCharterBaggageItemMapper.labelCharterBaggageItemDispatch("B2", (double) units * 1.56 + 2.2, (units % 2L) == 1L);
        notes = notes + (";" + labelCharterBaggageItemDispatchRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterBaggageItemMealRes = VTSCharterBaggageItemAdapter.negotiateCharterBaggageItemMeal(1384L, "SCREENED");
        notes = notes + ("|" + negotiateCharterBaggageItemMealRes);
        long locateCharterBaggageItemTwinRes = VTSCharterBaggageItem.locateCharterBaggageItemTwin(new ArrayList<>(List.of(46L, 19L, 30L, 4L)), 2685L, 2083L);
        score += locateCharterBaggageItemTwinRes;
        String exportCharterBaggageItemBagRes = VTSCharterBaggageItemMapper.exportCharterBaggageItemBag((double) units * 3.42 + 11.4, (units % 2L) == 0L, "");
        notes = notes + ("/" + exportCharterBaggageItemBagRes);
        String trailCharterBaggageItemCabinRes = VTSCharterBaggageItemAuditHook.trailCharterBaggageItemCabin(caseId + "-d", caseId + "-b", units * 5L + 6L, units * 5L + 19L);
        notes = notes + ("," + trailCharterBaggageItemCabinRes);
        long spreadOfCharterBaggageItemFareRes = VTSCharterBaggageItemJob.spreadOfCharterBaggageItemFare(new ArrayList<>(List.of(55L, 48L, 33L)));
        score += spreadOfCharterBaggageItemFareRes;
        boolean withinLimitCharterBaggageItemRes = VTSCharterBaggageItem.withinLimitCharterBaggageItem((double) units * 2.77 + 8.4, (double) units * 2.23 + 12.4, (double) units * 3.38 + 9.5);
        if (withinLimitCharterBaggageItemRes) score += 4L;
        String windowNowCharterBaggageItemMileageRes = VTSCharterBaggageItemSchedule.windowNowCharterBaggageItemMileage(units * 3L + 33L, units * 3L + 3L);
        notes = notes + (";" + windowNowCharterBaggageItemMileageRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCharterBaggageItemDelayRes = VTSCharterBaggageItem.penaltyCharterBaggageItemDelay(2396L, 2639L);
        score += penaltyCharterBaggageItemDelayRes;
        String respondCharterBaggageItemManifestRes = VTSCharterBaggageItemHandler.respondCharterBaggageItemManifest("deliver", 1647L);
        notes = notes + ("," + respondCharterBaggageItemManifestRes);
        long batchCountCharterBaggageItemTailRes = VTSCharterBaggageItemJob.batchCountCharterBaggageItemTail(new ArrayList<>(List.of(57L, 70L, 19L)), 2330L);
        score += batchCountCharterBaggageItemTailRes;
        String settledStateCharterBaggageItemRes = VTSCharterBaggageItem.settledStateCharterBaggageItem(new ArrayList<>(List.of(35L, 88L, 70L)));
        notes = notes + ("|" + settledStateCharterBaggageItemRes);
        String decideCharterBaggageItemKioskRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemKiosk(units * 1L + 33L, units * 3L + 34L, units * 1L + 20L);
        notes = notes + ("|" + decideCharterBaggageItemKioskRes);
        String classifyCharterBaggageItemRampRes = VTSCharterBaggageItemPolicy.classifyCharterBaggageItemRamp(1687L, 2075L, 1884L);
        notes = notes + ("," + classifyCharterBaggageItemRampRes);
        boolean receiveCharterBaggageItemPushbackAcceptsRes = VTSCharterBaggageItemHandler.receiveCharterBaggageItemPushbackAccepts("deliver", 2548L, 821L);
        if (receiveCharterBaggageItemPushbackAcceptsRes) score += 2L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterBaggageItemFareNotesRes = VTSCharterBaggageItemValidator.vetCharterBaggageItemFareNotes((double) units * 3.41 + 8.2, units * 1L + 2L);
        notes = notes + (";" + vetCharterBaggageItemFareNotesRes);
        long carryOverCharterBaggageItemRes = VTSCharterBaggageItem.carryOverCharterBaggageItem(2154L, 2339L, 1173L);
        score += carryOverCharterBaggageItemRes;
        long nextOpenDayCharterBaggageItemConnectRes = VTSCharterBaggageItemSchedule.nextOpenDayCharterBaggageItemConnect(1910L, new ArrayList<>(List.of(57L, 13L, 10L)));
        score += nextOpenDayCharterBaggageItemConnectRes;
        long collapseRepeatsCharterBaggageItemManifestRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemManifest(new ArrayList<>(List.of(units * 7L + 40L, units * 5L + 32L, units * 5L + 1L)));
        score += collapseRepeatsCharterBaggageItemManifestRes;
        long steppedPenaltyCharterBaggageItemRes = VTSCharterBaggageItem.steppedPenaltyCharterBaggageItem(units * 3L + 39L, units * 7L + 27L);
        score += steppedPenaltyCharterBaggageItemRes;
        long approvalForCharterBaggageItemRes = VTSCharterBaggageItem.approvalForCharterBaggageItem(2074L, 1273L);
        score += approvalForCharterBaggageItemRes;
        long freeUnitCharterBaggageItemRes = VTSCharterBaggageItem.freeUnitCharterBaggageItem(474L, 1747L);
        score += freeUnitCharterBaggageItemRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterBaggageItemTaxiRes = VTSCharterBaggageItemAdapter.negotiateCharterBaggageItemTaxi(2772L, "RADAR");
        notes = notes + ("/" + negotiateCharterBaggageItemTaxiRes);
        long apportionCharterBaggageItemRes = VTSCharterBaggageItem.apportionCharterBaggageItem(2776L, 756L, 1980L);
        score += apportionCharterBaggageItemRes;
        long fairShareCharterBaggageItemRes = VTSCharterBaggageItem.fairShareCharterBaggageItem(1376L, 258L);
        score += fairShareCharterBaggageItemRes;
        long collapseRepeatsCharterBaggageItemGateRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemGate(new ArrayList<>(List.of(units * 6L + 31L, units * 7L + 37L, units * 7L + 7L, units * 5L + 30L)));
        score += collapseRepeatsCharterBaggageItemGateRes;
        String calendarCharterBaggageItemRes = VTSCharterBaggageItem.calendarCharterBaggageItem(1318L, 4L);
        notes = notes + (";" + calendarCharterBaggageItemRes);
        String vetCharterBaggageItemFareVerdictRes = VTSCharterBaggageItemValidator.vetCharterBaggageItemFareVerdict((double) units * 3.71 + 1.6, units * 6L + 16L);
        notes = notes + ("|" + vetCharterBaggageItemFareVerdictRes);
        double bagExcessFeeCharterBaggageItemBeltRes = VTSCharterBaggageItemCalc.bagExcessFeeCharterBaggageItemBelt((double) units * 2.19 + 24.3, (double) units * 1.98 + 26.7, (double) units * 3.44 + 20.6, (double) units * 1.63 + 1.1);
        score += (long) bagExcessFeeCharterBaggageItemBeltRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long interpolateCharterBaggageItemRes = VTSCharterBaggageItem.interpolateCharterBaggageItem(96L);
        score += interpolateCharterBaggageItemRes;
        String classifyCharterBaggageItemRadarScoreRes = VTSCharterBaggageItemPolicy.classifyCharterBaggageItemRadarScore(units * 5L + 20L, units * 4L + 32L, units * 9L + 21L);
        notes = notes + (";" + classifyCharterBaggageItemRadarScoreRes);
        String wrapCharterBaggageItemCrewRes = VTSCharterBaggageItemAdapter.wrapCharterBaggageItemCrew("TAXI", units * 8L + 32L);
        notes = notes + ("," + wrapCharterBaggageItemCrewRes);
        long spreadOfCharterBaggageItemCargoRes = VTSCharterBaggageItemJob.spreadOfCharterBaggageItemCargo(new ArrayList<>(List.of(25L, 14L, 5L, 89L)));
        score += spreadOfCharterBaggageItemCargoRes;
        String decideCharterBaggageItemLoungeScoreRes = VTSCharterBaggageItemPolicy.decideCharterBaggageItemLoungeScore(units * 3L + 34L, units * 1L + 4L, units * 6L + 16L);
        notes = notes + ("," + decideCharterBaggageItemLoungeScoreRes);
        String stampCharterBaggageItemRes = VTSCharterBaggageItem.stampCharterBaggageItem("agent", "agent", 2865L, 1488L);
        notes = notes + ("/" + stampCharterBaggageItemRes);
        long decodeCharterBaggageItemPalletRes = VTSCharterBaggageItemAdapter.decodeCharterBaggageItemPallet("HANGAR");
        score += decodeCharterBaggageItemPalletRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterBaggageItemDeiceLadderRes = VTSCharterBaggageItemPolicy.gradeCharterBaggageItemDeiceLadder(1200L, 360L);
        notes = notes + ("|" + gradeCharterBaggageItemDeiceLadderRes);
        boolean isEligibleCharterBaggageItemRes = VTSCharterBaggageItem.isEligibleCharterBaggageItem(units * 4L + 37L, units * 9L + 1L, units * 9L + 14L);
        if (isEligibleCharterBaggageItemRes) score += 6L;
        long inspectCharterBaggageItemUpliftErrorsRes = VTSCharterBaggageItemValidator.inspectCharterBaggageItemUpliftErrors(14.5, 2274L);
        score += inspectCharterBaggageItemUpliftErrorsRes;
        String windowNowCharterBaggageItemDispatchRes = VTSCharterBaggageItemSchedule.windowNowCharterBaggageItemDispatch(1793L, 204L);
        notes = notes + (";" + windowNowCharterBaggageItemDispatchRes);
        long inspectCharterBaggageItemSectorErrorsRes = VTSCharterBaggageItemValidator.inspectCharterBaggageItemSectorErrors((double) units * 1.33 + 9.3, units * 1L + 14L);
        score += inspectCharterBaggageItemSectorErrorsRes;
        String negotiateCharterBaggageItemStandRes = VTSCharterBaggageItemAdapter.negotiateCharterBaggageItemStand(782L, "LOADED");
        notes = notes + ("|" + negotiateCharterBaggageItemStandRes);
        long discountCharterBaggageItemRes = VTSCharterBaggageItem.discountCharterBaggageItem(1184L, 270L, false);
        score += discountCharterBaggageItemRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterBaggageItemRadarRes = VTSCharterBaggageItemJob.chunkByLoadCharterBaggageItemRadar(new ArrayList<>(List.of(26L, 89L, 14L, 12L)), 1886L);
        score += chunkByLoadCharterBaggageItemRadarRes.size();
        long sampledSumCharterBaggageItemSectorRes = VTSCharterBaggageItemJob.sampledSumCharterBaggageItemSector(new ArrayList<>(List.of(units * 5L + 13L, units * 7L + 40L, units * 1L + 23L)));
        score += sampledSumCharterBaggageItemSectorRes;
        long decodeCharterBaggageItemRerouteRes = VTSCharterBaggageItemAdapter.decodeCharterBaggageItemReroute("PUSHBACK");
        score += decodeCharterBaggageItemRerouteRes;
        String receiveCharterBaggageItemUpliftStrictRes = VTSCharterBaggageItemHandler.receiveCharterBaggageItemUpliftStrict("load", 2874L, 46L);
        notes = notes + ("/" + receiveCharterBaggageItemUpliftStrictRes);
        long collapseRepeatsCharterBaggageItemBagRes = VTSCharterBaggageItemJob.collapseRepeatsCharterBaggageItemBag(new ArrayList<>(List.of(55L, 69L, 55L, 47L)));
        score += collapseRepeatsCharterBaggageItemBagRes;
        double reserveFuelKgCharterBaggageItemPalletRes = VTSCharterBaggageItemCalc.reserveFuelKgCharterBaggageItemPallet((double) units * 1.15 + 2.0, (double) units * 2.71 + 11.3, (double) units * 1.08 + 4.4);
        score += (long) reserveFuelKgCharterBaggageItemPalletRes;
        long missedRunsCharterBaggageItemDispatchRes = VTSCharterBaggageItemSchedule.missedRunsCharterBaggageItemDispatch(units * 3L + 31L, units * 7L + 8L);
        score += missedRunsCharterBaggageItemDispatchRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterBaggageItemFareMaskRes = VTSCharterBaggageItemValidator.validateCharterBaggageItemFareMask((double) units * 2.41 + 1.5, units * 5L + 14L);
        score += validateCharterBaggageItemFareMaskRes;
        boolean isDueCharterBaggageItemWeatherRes = VTSCharterBaggageItemSchedule.isDueCharterBaggageItemWeather(581L, 1820L, 650L);
        if (isDueCharterBaggageItemWeatherRes) score += 5L;
        long batchCountCharterBaggageItemBagRes = VTSCharterBaggageItemJob.batchCountCharterBaggageItemBag(new ArrayList<>(List.of(65L, 65L, 35L)), 2837L);
        score += batchCountCharterBaggageItemBagRes;
        double turnBufferMinCharterBaggageItemManifestRes = VTSCharterBaggageItemCalc.turnBufferMinCharterBaggageItemManifest((double) units * 2.13 + 18.3, (double) units * 2.64 + 24.6, (double) units * 2.35 + 16.5, (double) units * 3.24 + 2.3);
        score += (long) turnBufferMinCharterBaggageItemManifestRes;
        String vetCharterBaggageItemLoadNotesRes = VTSCharterBaggageItemValidator.vetCharterBaggageItemLoadNotes((double) units * 0.92 + 13.7, units * 3L + 16L);
        notes = notes + (";" + vetCharterBaggageItemLoadNotesRes);
        String gradeCharterBaggageItemGateMemberRes = VTSCharterBaggageItemPolicy.gradeCharterBaggageItemGateMember(401L, 1075L, true);
        notes = notes + ("|" + gradeCharterBaggageItemGateMemberRes);
        double yieldPerMileCharterBaggageItemLoungeRes = VTSCharterBaggageItemCalc.yieldPerMileCharterBaggageItemLounge((double) units * 3.05 + 11.1, (double) units * 2.67 + 2.3);
        score += (long) yieldPerMileCharterBaggageItemLoungeRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterBaggageItemTowOkRes = VTSCharterBaggageItemValidator.vetCharterBaggageItemTowOk((double) units * 0.96 + 17.3, units * 8L + 34L);
        if (vetCharterBaggageItemTowOkRes) score += 1L;
        long screenCharterBaggageItemDispatchMaskRes = VTSCharterBaggageItemValidator.screenCharterBaggageItemDispatchMask(81.3, 2359L);
        score += screenCharterBaggageItemDispatchMaskRes;
        long checkDigitCharterBaggageItemRes = VTSCharterBaggageItem.checkDigitCharterBaggageItem(1146L);
        score += checkDigitCharterBaggageItemRes;
        long screenCharterBaggageItemDispatchErrorsRes = VTSCharterBaggageItemValidator.screenCharterBaggageItemDispatchErrors(99.4, 1907L);
        score += screenCharterBaggageItemDispatchErrorsRes;
        long absorbCharterBaggageItemLoungeAmountRes = VTSCharterBaggageItemHandler.absorbCharterBaggageItemLoungeAmount("unknown", 2197L, 863L);
        score += absorbCharterBaggageItemLoungeAmountRes;
        String classifyCharterBaggageItemCouponLadderRes = VTSCharterBaggageItemPolicy.classifyCharterBaggageItemCouponLadder(623L, 2031L);
        notes = notes + ("," + classifyCharterBaggageItemCouponLadderRes);
        long unmatchedCharterBaggageItemRes = VTSCharterBaggageItem.unmatchedCharterBaggageItem(new ArrayList<>(List.of(23L, 38L, 30L)), new ArrayList<>(List.of(74L, 76L, 33L, 88L)), 421L);
        score += unmatchedCharterBaggageItemRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterBaggageItem review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterBaggageItemTailRes = VTSCharterBaggageItemCalc.yieldPerMileCharterBaggageItemTail((double) units * 2.37 + 19.4, (double) units * 1.63 + 14.0);
        score += (long) yieldPerMileCharterBaggageItemTailRes;
        List<Long> chunkByLoadCharterBaggageItemTowRes = VTSCharterBaggageItemJob.chunkByLoadCharterBaggageItemTow(new ArrayList<>(List.of(units * 8L + 23L, units * 7L + 5L, units * 2L + 26L, units * 3L + 20L, units * 2L + 19L)), units * 9L + 29L);
        score += chunkByLoadCharterBaggageItemTowRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterBaggageItem(String caseId, long units) {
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
