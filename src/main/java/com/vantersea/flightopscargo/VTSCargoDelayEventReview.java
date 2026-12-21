package com.vantersea.flightopscargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoDelayEvent: runs every rule and layer of the entity in steps. */
public final class VTSCargoDelayEventReview {
    private VTSCargoDelayEventReview() {}

    // CargoDelayEvent review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoDelayEventPushbackUpgradeRes = VTSCargoDelayEventAuditHook.stampCargoDelayEventPushbackUpgrade(caseId + "-c", caseId + "-a", units * 7L + 10L, units * 3L + 14L);
        notes = notes + ("|" + stampCargoDelayEventPushbackUpgradeRes);
        String checkCargoDelayEventLoungeNotesRes = VTSCargoDelayEventValidator.checkCargoDelayEventLoungeNotes(1491L, 2063L);
        notes = notes + ("/" + checkCargoDelayEventLoungeNotesRes);
        long splitCargoDelayEventLevyRes = VTSCargoDelayEvent.splitCargoDelayEventLevy(units * 5L + 35L, units * 8L + 18L, units * 3L + 18L);
        score += splitCargoDelayEventLevyRes;
        double yieldPerMileCargoDelayEventUpliftRes = VTSCargoDelayEventCalc.yieldPerMileCargoDelayEventUplift((double) units * 2.63 + 10.4, (double) units * 1.85 + 22.5);
        score += (long) yieldPerMileCargoDelayEventUpliftRes;
        String rateCargoDelayEventBagLadderRes = VTSCargoDelayEventPolicy.rateCargoDelayEventBagLadder(849L, 1107L);
        notes = notes + ("," + rateCargoDelayEventBagLadderRes);
        long missedRunsCargoDelayEventWeatherRes = VTSCargoDelayEventSchedule.missedRunsCargoDelayEventWeather(units * 5L + 12L, units * 6L + 20L);
        score += missedRunsCargoDelayEventWeatherRes;
        double deiceFluidLitresCargoDelayEventHoldRes = VTSCargoDelayEventCalc.deiceFluidLitresCargoDelayEventHold((double) units * 3.45 + 19.1, (double) units * 0.65 + 12.8, (double) units * 2.15 + 28.8);
        score += (long) deiceFluidLitresCargoDelayEventHoldRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCargoDelayEventLinesRes = VTSCargoDelayEvent.apportionCargoDelayEventLines(2109L, new ArrayList<>(List.of(55L, 69L, 72L, 23L)));
        score += apportionCargoDelayEventLinesRes.size();
        long missedRunsCargoDelayEventPalletRes = VTSCargoDelayEventSchedule.missedRunsCargoDelayEventPallet(units * 2L + 7L, units * 1L + 12L);
        score += missedRunsCargoDelayEventPalletRes;
        String trailCargoDelayEventDispatchRes = VTSCargoDelayEventAuditHook.trailCargoDelayEventDispatch(caseId + "-a", caseId + "-d", units * 7L + 26L, units * 2L + 2L);
        notes = notes + ("|" + trailCargoDelayEventDispatchRes);
        String encodeCargoDelayEventStandRes = VTSCargoDelayEventAdapter.encodeCargoDelayEventStand(units * 8L + 20L);
        notes = notes + (";" + encodeCargoDelayEventStandRes);
        String summaryCargoDelayEventCouponRes = VTSCargoDelayEventMapper.summaryCargoDelayEventCoupon(units * 9L + 31L, units * 5L + 13L, "");
        notes = notes + ("/" + summaryCargoDelayEventCouponRes);
        double deiceFluidLitresCargoDelayEventPushbackRes = VTSCargoDelayEventCalc.deiceFluidLitresCargoDelayEventPushback((double) units * 3.84 + 12.7, (double) units * 1.24 + 5.1, (double) units * 3.44 + 19.8);
        score += (long) deiceFluidLitresCargoDelayEventPushbackRes;
        long discountCargoDelayEventRes = VTSCargoDelayEvent.discountCargoDelayEvent(units * 7L + 13L, units * 4L + 32L, (units % 2L) == 0L);
        score += discountCargoDelayEventRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoDelayEventHoldWeightRes = VTSCargoDelayEventHandler.receiveCargoDelayEventHoldWeight("settle", 2720L, 144L);
        score += receiveCargoDelayEventHoldWeightRes;
        List<Long> chunkByLoadCargoDelayEventCargoRes = VTSCargoDelayEventJob.chunkByLoadCargoDelayEventCargo(new ArrayList<>(List.of(units * 3L + 8L, units * 8L + 32L, units * 5L + 38L, units * 6L + 30L, units * 6L + 40L)), units * 4L + 2L);
        score += chunkByLoadCargoDelayEventCargoRes.size();
        long batchCountCargoDelayEventLoadRes = VTSCargoDelayEventJob.batchCountCargoDelayEventLoad(new ArrayList<>(List.of(31L, 43L, 76L, 72L)), 2152L);
        score += batchCountCargoDelayEventLoadRes;
        long batchCountCargoDelayEventSlottingRes = VTSCargoDelayEventJob.batchCountCargoDelayEventSlotting(new ArrayList<>(List.of(70L, 29L, 1L, 73L)), 1256L);
        score += batchCountCargoDelayEventSlottingRes;
        long excessCargoDelayEventTailRes = VTSCargoDelayEventJob.excessCargoDelayEventTail(new ArrayList<>(List.of(41L, 24L, 49L, 53L, 60L)), 25L);
        score += excessCargoDelayEventTailRes;
        double bagExcessFeeCargoDelayEventWeatherRes = VTSCargoDelayEventCalc.bagExcessFeeCargoDelayEventWeather((double) units * 0.53 + 29.0, (double) units * 3.95 + 3.5, (double) units * 3.99 + 9.9, (double) units * 0.84 + 8.3);
        score += (long) bagExcessFeeCargoDelayEventWeatherRes;
        String routeCargoDelayEventWeatherScoreRes = VTSCargoDelayEventPolicy.routeCargoDelayEventWeatherScore(380L, 779L, 1527L);
        notes = notes + ("/" + routeCargoDelayEventWeatherScoreRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoDelayEventPalletRes = VTSCargoDelayEventSchedule.nextRunCargoDelayEventPallet(1935L);
        score += nextRunCargoDelayEventPalletRes;
        boolean checkCargoDelayEventWeatherRes = VTSCargoDelayEventValidator.checkCargoDelayEventWeather(1619L, 112L);
        if (checkCargoDelayEventWeatherRes) score += 9L;
        long decodeCargoDelayEventUpliftRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventUplift("FARE");
        score += decodeCargoDelayEventUpliftRes;
        long carryOverCargoDelayEventRes = VTSCargoDelayEvent.carryOverCargoDelayEvent(1547L, 1641L, 731L);
        score += carryOverCargoDelayEventRes;
        String inspectCargoDelayEventCabinNotesRes = VTSCargoDelayEventValidator.inspectCargoDelayEventCabinNotes(units * 7L + 34L, units * 5L + 25L);
        notes = notes + ("/" + inspectCargoDelayEventCabinNotesRes);
        long nextRunCargoDelayEventWeatherRes = VTSCargoDelayEventSchedule.nextRunCargoDelayEventWeather(units * 3L + 20L);
        score += nextRunCargoDelayEventWeatherRes;
        String negotiateCargoDelayEventGateRes = VTSCargoDelayEventAdapter.negotiateCargoDelayEventGate(398L, "DEICE");
        notes = notes + ("," + negotiateCargoDelayEventGateRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoDelayEventWeatherRes = VTSCargoDelayEventCalc.deiceFluidLitresCargoDelayEventWeather((double) units * 1.88 + 29.9, (double) units * 2.64 + 15.2, (double) units * 1.01 + 23.3);
        score += (long) deiceFluidLitresCargoDelayEventWeatherRes;
        String rateCargoDelayEventRadarMemberRes = VTSCargoDelayEventPolicy.rateCargoDelayEventRadarMember(units * 7L + 5L, units * 5L + 19L, (units % 2L) == 0L);
        notes = notes + (";" + rateCargoDelayEventRadarMemberRes);
        boolean isDueCargoDelayEventPushbackCouponRes = VTSCargoDelayEventSchedule.isDueCargoDelayEventPushbackCoupon(units * 8L + 28L, units * 9L + 16L, units * 7L + 17L);
        if (isDueCargoDelayEventPushbackCouponRes) score += 2L;
        double tripFuelKgCargoDelayEventConnectRes = VTSCargoDelayEventCalc.tripFuelKgCargoDelayEventConnect((double) units * 1.29 + 3.9, (double) units * 0.61 + 18.2, (double) units * 1.74 + 24.4, (double) units * 0.82 + 13.4);
        score += (long) tripFuelKgCargoDelayEventConnectRes;
        long decodeCargoDelayEventRerouteRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventReroute("GATE");
        score += decodeCargoDelayEventRerouteRes;
        String exportCargoDelayEventBagRes = VTSCargoDelayEventMapper.exportCargoDelayEventBag(units * 9L + 22L, "");
        notes = notes + ("|" + exportCargoDelayEventBagRes);
        long collapseRepeatsCargoDelayEventCrewRes = VTSCargoDelayEventJob.collapseRepeatsCargoDelayEventCrew(new ArrayList<>(List.of(units * 1L + 3L, units * 1L + 20L, units * 9L + 34L, units * 4L + 30L, units * 3L + 10L)));
        score += collapseRepeatsCargoDelayEventCrewRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoDelayEventGateRes = VTSCargoDelayEventSchedule.missedRunsCargoDelayEventGate(units * 8L + 3L, units * 8L + 4L);
        score += missedRunsCargoDelayEventGateRes;
        long unmatchedCargoDelayEventRes = VTSCargoDelayEvent.unmatchedCargoDelayEvent(new ArrayList<>(List.of(90L, 17L, 54L, 31L)), new ArrayList<>(List.of(41L, 21L, 8L, 32L, 10L)), 53L);
        score += unmatchedCargoDelayEventRes;
        long trendCargoDelayEventOutlookRes = VTSCargoDelayEvent.trendCargoDelayEventOutlook(new ArrayList<>(List.of(32L, 22L, 40L, 9L)), 2599L);
        score += trendCargoDelayEventOutlookRes;
        long runningBalanceCargoDelayEventBagRes = VTSCargoDelayEventJob.runningBalanceCargoDelayEventBag(new ArrayList<>(List.of(units * 5L + 33L, units * 2L + 11L, units * 8L + 22L)), units * 3L + 25L);
        score += runningBalanceCargoDelayEventBagRes;
        String wrapCargoDelayEventSlotRes = VTSCargoDelayEventAdapter.wrapCargoDelayEventSlot("CONNECT", units * 6L + 33L);
        notes = notes + ("/" + wrapCargoDelayEventSlotRes);
        double ancillaryShareCargoDelayEventGateRes = VTSCargoDelayEventCalc.ancillaryShareCargoDelayEventGate((double) units * 3.88 + 28.0, (double) units * 0.6 + 22.7);
        score += (long) ancillaryShareCargoDelayEventGateRes;
        long overflowCostCargoDelayEventRes = VTSCargoDelayEvent.overflowCostCargoDelayEvent(107L, 2470L);
        score += overflowCostCargoDelayEventRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCargoDelayEventGalleyMaskRes = VTSCargoDelayEventValidator.screenCargoDelayEventGalleyMask(units * 3L + 17L, units * 6L + 29L);
        score += screenCargoDelayEventGalleyMaskRes;
        long handleCargoDelayEventWeatherWeightRes = VTSCargoDelayEventHandler.handleCargoDelayEventWeatherWeight("unknown", 2527L, 1007L);
        score += handleCargoDelayEventWeatherWeightRes;
        String snapshotCargoDelayEventCouponRes = VTSCargoDelayEventMapper.snapshotCargoDelayEventCoupon(units * 2L + 23L, units * 1L + 21L, "A1");
        notes = notes + ("/" + snapshotCargoDelayEventCouponRes);
        String stampCargoDelayEventPushbackRes = VTSCargoDelayEventAuditHook.stampCargoDelayEventPushback(caseId + "-b", caseId + "-c", units * 3L + 3L, units * 5L + 36L);
        notes = notes + ("/" + stampCargoDelayEventPushbackRes);
        long countOverCargoDelayEventRes = VTSCargoDelayEvent.countOverCargoDelayEvent(new ArrayList<>(List.of(21L, 40L, 88L, 3L)), 1224L);
        score += countOverCargoDelayEventRes;
        String checkpointCargoDelayEventFuelRes = VTSCargoDelayEventAuditHook.checkpointCargoDelayEventFuel("batch", 1199L);
        notes = notes + ("|" + checkpointCargoDelayEventFuelRes);
        long stepsPassedCargoDelayEventRes = VTSCargoDelayEvent.stepsPassedCargoDelayEvent(2889L, new ArrayList<>(List.of(55L, 27L, 55L, 14L)));
        score += stepsPassedCargoDelayEventRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoDelayEventWeatherRes = VTSCargoDelayEventJob.longestStreakCargoDelayEventWeather(new ArrayList<>(List.of(units * 7L + 40L, units * 7L + 11L, units * 8L + 31L)), units * 5L + 40L);
        score += longestStreakCargoDelayEventWeatherRes;
        long runningBalanceCargoDelayEventCargoRes = VTSCargoDelayEventJob.runningBalanceCargoDelayEventCargo(new ArrayList<>(List.of(units * 2L + 29L, units * 6L + 21L, units * 5L + 9L)), units * 2L + 16L);
        score += runningBalanceCargoDelayEventCargoRes;
        String classifyCargoDelayEventTowLadderRes = VTSCargoDelayEventPolicy.classifyCargoDelayEventTowLadder(2438L, 132L);
        notes = notes + ("/" + classifyCargoDelayEventTowLadderRes);
        String stampCargoDelayEventHangarRes = VTSCargoDelayEventAuditHook.stampCargoDelayEventHangar(caseId + "-b", caseId + "-a", units * 6L + 21L, units * 8L + 32L);
        notes = notes + (";" + stampCargoDelayEventHangarRes);
        long checkCargoDelayEventGateMaskRes = VTSCargoDelayEventValidator.checkCargoDelayEventGateMask(units * 1L + 32L, units * 7L + 18L);
        score += checkCargoDelayEventGateMaskRes;
        String classifyCargoDelayEventLoadRes = VTSCargoDelayEvent.classifyCargoDelayEventLoad((double) units * 1.58 + 9.8, (double) units * 0.86 + 21.2, (double) units * 0.61 + 18.3);
        notes = notes + (";" + classifyCargoDelayEventLoadRes);
        double tripFuelKgCargoDelayEventFareRes = VTSCargoDelayEventCalc.tripFuelKgCargoDelayEventFare((double) units * 2.78 + 29.4, (double) units * 3.64 + 9.6, (double) units * 1.65 + 27.6, (double) units * 2.62 + 13.1);
        score += (long) tripFuelKgCargoDelayEventFareRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCargoDelayEventLoadRes = VTSCargoDelayEventMapper.labelCargoDelayEventLoad("B2", units * 2L + 13L);
        notes = notes + ("," + labelCargoDelayEventLoadRes);
        String severityCargoDelayEventDispatchRes = VTSCargoDelayEventAuditHook.severityCargoDelayEventDispatch("agent", 2175L, 2304L);
        notes = notes + ("," + severityCargoDelayEventDispatchRes);
        boolean checkWindowCargoDelayEventRes = VTSCargoDelayEvent.checkWindowCargoDelayEvent(188L, 266L, 1406L);
        if (checkWindowCargoDelayEventRes) score += 2L;
        long handleCargoDelayEventSlotAmountRes = VTSCargoDelayEventHandler.handleCargoDelayEventSlotAmount("dismiss", 2667L, 222L);
        score += handleCargoDelayEventSlotAmountRes;
        double delayCompensationCargoDelayEventWeatherRes = VTSCargoDelayEventCalc.delayCompensationCargoDelayEventWeather((double) units * 3.18 + 12.5, (double) units * 2.07 + 11.4, (double) units * 2.49 + 19.8, (double) units * 3.09 + 13.2, (double) units * 0.96 + 24.7);
        score += (long) delayCompensationCargoDelayEventWeatherRes;
        long sampledSumCargoDelayEventCouponRes = VTSCargoDelayEventJob.sampledSumCargoDelayEventCoupon(new ArrayList<>(List.of(units * 2L + 17L, units * 2L + 30L, units * 4L + 25L)));
        score += sampledSumCargoDelayEventCouponRes;
        List<Long> tallyBandsCargoDelayEventCouponRes = VTSCargoDelayEventJob.tallyBandsCargoDelayEventCoupon(new ArrayList<>(List.of(units * 1L + 13L, units * 2L + 3L, units * 3L + 36L, units * 4L + 10L, units * 3L + 1L)));
        score += tallyBandsCargoDelayEventCouponRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCargoDelayEventLoungeMaskRes = VTSCargoDelayEventValidator.screenCargoDelayEventLoungeMask(640L, 2134L);
        score += screenCargoDelayEventLoungeMaskRes;
        List<Long> rationCargoDelayEventRes = VTSCargoDelayEvent.rationCargoDelayEvent(new ArrayList<>(List.of(units * 4L + 12L, units * 6L + 7L, units * 1L + 23L, units * 5L + 40L, units * 1L + 4L)), units * 9L + 16L);
        score += rationCargoDelayEventRes.size();
        long modularCargoDelayEventKeyRes = VTSCargoDelayEvent.modularCargoDelayEventKey(193L);
        score += modularCargoDelayEventKeyRes;
        String checkCargoDelayEventSlottingVerdictRes = VTSCargoDelayEventValidator.checkCargoDelayEventSlottingVerdict(2661L, 995L);
        notes = notes + ("|" + checkCargoDelayEventSlottingVerdictRes);
        String judgeCargoDelayEventDispatchTreeRes = VTSCargoDelayEventPolicy.judgeCargoDelayEventDispatchTree(units * 4L + 25L, units * 1L + 5L, units * 7L + 5L);
        notes = notes + ("/" + judgeCargoDelayEventDispatchTreeRes);
        long scoreCargoDelayEventRes = VTSCargoDelayEvent.scoreCargoDelayEvent(1647L, 281L, 1903L, false);
        score += scoreCargoDelayEventRes;
        String classifyCargoDelayEventMealScoreRes = VTSCargoDelayEventPolicy.classifyCargoDelayEventMealScore(1220L, 390L, 1094L);
        notes = notes + (";" + classifyCargoDelayEventMealScoreRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoDelayEventCargoRes = VTSCargoDelayEventMapper.summaryCargoDelayEventCargo(units * 5L + 30L, "A1");
        notes = notes + ("," + summaryCargoDelayEventCargoRes);
        long forecastCargoDelayEventRecentRes = VTSCargoDelayEvent.forecastCargoDelayEventRecent(new ArrayList<>(List.of(5L, 65L, 7L)));
        score += forecastCargoDelayEventRecentRes;
        String decideCargoDelayEventRerouteTreeRes = VTSCargoDelayEventPolicy.decideCargoDelayEventRerouteTree(221L, 1284L, 1061L);
        notes = notes + ("/" + decideCargoDelayEventRerouteTreeRes);
        String hysteresisCargoDelayEventRes = VTSCargoDelayEvent.hysteresisCargoDelayEvent(units * 3L + 39L, caseId + "-a");
        notes = notes + (";" + hysteresisCargoDelayEventRes);
        boolean canProcessCargoDelayEventRes = VTSCargoDelayEvent.canProcessCargoDelayEvent(units * 4L + 4L, units * 1L + 12L, units * 5L + 40L);
        if (canProcessCargoDelayEventRes) score += 5L;
        double loadFactorPctCargoDelayEventFareRes = VTSCargoDelayEventCalc.loadFactorPctCargoDelayEventFare((double) units * 3.95 + 21.2, (double) units * 2.35 + 20.3);
        score += (long) loadFactorPctCargoDelayEventFareRes;
        String gradeCargoDelayEventUpliftScoreRes = VTSCargoDelayEventPolicy.gradeCargoDelayEventUpliftScore(215L, 447L, 2438L);
        notes = notes + ("/" + gradeCargoDelayEventUpliftScoreRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoDelayEventLoadRes = VTSCargoDelayEventAdapter.negotiateCargoDelayEventLoad(107L, "MILEAGE");
        notes = notes + ("/" + negotiateCargoDelayEventLoadRes);
        String decideCargoDelayEventMealLadderRes = VTSCargoDelayEventPolicy.decideCargoDelayEventMealLadder(units * 1L + 23L, units * 3L + 20L);
        notes = notes + ("," + decideCargoDelayEventMealLadderRes);
        String handleCargoDelayEventGateRes = VTSCargoDelayEventHandler.handleCargoDelayEventGate("unknown", 1807L);
        notes = notes + ("|" + handleCargoDelayEventGateRes);
        long validateCargoDelayEventDispatchMaskRes = VTSCargoDelayEventValidator.validateCargoDelayEventDispatchMask(2936L, 2758L);
        score += validateCargoDelayEventDispatchMaskRes;
        boolean validateCargoDelayEventMileageOkRes = VTSCargoDelayEventValidator.validateCargoDelayEventMileageOk(units * 2L + 10L, units * 5L + 39L);
        if (validateCargoDelayEventMileageOkRes) score += 9L;
        long nextOpenDayCargoDelayEventCabinRes = VTSCargoDelayEventSchedule.nextOpenDayCargoDelayEventCabin(2084L, new ArrayList<>(List.of(83L, 36L, 32L, 47L, 5L)));
        score += nextOpenDayCargoDelayEventCabinRes;
        String decideCargoDelayEventHangarRes = VTSCargoDelayEventPolicy.decideCargoDelayEventHangar(1283L, 1199L, 348L);
        notes = notes + ("|" + decideCargoDelayEventHangarRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoDelayEventCouponVerdictRes = VTSCargoDelayEventValidator.checkCargoDelayEventCouponVerdict(units * 9L + 17L, units * 7L + 29L);
        notes = notes + ("/" + checkCargoDelayEventCouponVerdictRes);
        String rateCargoDelayEventBagLadderFareRes = VTSCargoDelayEventPolicy.rateCargoDelayEventBagLadderFare(1005L, 1566L);
        notes = notes + (";" + rateCargoDelayEventBagLadderFareRes);
        String digestCargoDelayEventTaxiRes = VTSCargoDelayEventMapper.digestCargoDelayEventTaxi(units * 7L + 32L, units * 3L + 31L);
        notes = notes + ("," + digestCargoDelayEventTaxiRes);
        long excessCargoDelayEventCargoRes = VTSCargoDelayEventJob.excessCargoDelayEventCargo(new ArrayList<>(List.of(units * 6L + 1L, units * 9L + 34L, units * 7L + 38L, units * 7L + 21L, units * 3L + 11L)), units * 8L + 32L);
        score += excessCargoDelayEventCargoRes;
        double bagExcessFeeCargoDelayEventPalletRes = VTSCargoDelayEventCalc.bagExcessFeeCargoDelayEventPallet((double) units * 1.48 + 9.1, (double) units * 1.02 + 23.0, (double) units * 0.96 + 22.9, (double) units * 0.68 + 27.0);
        score += (long) bagExcessFeeCargoDelayEventPalletRes;
        double delayCompensationCargoDelayEventCabinRes = VTSCargoDelayEventCalc.delayCompensationCargoDelayEventCabin((double) units * 3.92 + 25.6, (double) units * 1.77 + 4.6, (double) units * 3.06 + 24.3, (double) units * 2.55 + 7.1, (double) units * 3.08 + 14.9);
        score += (long) delayCompensationCargoDelayEventCabinRes;
        String decideCargoDelayEventFuelRes = VTSCargoDelayEventPolicy.decideCargoDelayEventFuel(892L, 827L, 57L);
        notes = notes + ("/" + decideCargoDelayEventFuelRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCargoDelayEventRes = VTSCargoDelayEvent.freeUnitCargoDelayEvent(942L, 870L);
        score += freeUnitCargoDelayEventRes;
        long ageCargoDelayEventRes = VTSCargoDelayEvent.ageCargoDelayEvent(1836L, 1322L);
        score += ageCargoDelayEventRes;
        boolean isDueCargoDelayEventHoldRes = VTSCargoDelayEventSchedule.isDueCargoDelayEventHold(1067L, 245L, 1189L);
        if (isDueCargoDelayEventHoldRes) score += 4L;
        long decodeCargoDelayEventDispatchRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventDispatch("PAX");
        score += decodeCargoDelayEventDispatchRes;
        long nearestCargoDelayEventPointRes = VTSCargoDelayEvent.nearestCargoDelayEventPoint(573L, new ArrayList<>(List.of(24L, 19L, 27L)));
        score += nearestCargoDelayEventPointRes;
        long averageCargoDelayEventWeightedRes = VTSCargoDelayEvent.averageCargoDelayEventWeighted(new ArrayList<>(List.of(15L, 39L, 68L, 73L, 21L)), new ArrayList<>(List.of(30L, 4L, 83L)));
        score += averageCargoDelayEventWeightedRes;
        String stampCargoDelayEventDispatchRes = VTSCargoDelayEventAuditHook.stampCargoDelayEventDispatch(caseId + "-a", caseId + "-d", units * 3L + 23L, units * 3L + 22L);
        notes = notes + (";" + stampCargoDelayEventDispatchRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoDelayEventSlotLadderRes = VTSCargoDelayEventPolicy.routeCargoDelayEventSlotLadder(164L, 268L);
        notes = notes + ("/" + routeCargoDelayEventSlotLadderRes);
        long prorateCargoDelayEventDaysRes = VTSCargoDelayEvent.prorateCargoDelayEventDays(1282L, 2091L, 2136L);
        score += prorateCargoDelayEventDaysRes;
        long apportionCargoDelayEventRes = VTSCargoDelayEvent.apportionCargoDelayEvent(821L, 836L, 2963L);
        score += apportionCargoDelayEventRes;
        long spreadOfCargoDelayEventManifestRes = VTSCargoDelayEventJob.spreadOfCargoDelayEventManifest(new ArrayList<>(List.of(units * 4L + 39L, units * 9L + 37L, units * 9L + 19L, units * 6L + 18L)));
        score += spreadOfCargoDelayEventManifestRes;
        long checkCargoDelayEventLoadMaskRes = VTSCargoDelayEventValidator.checkCargoDelayEventLoadMask(units * 3L + 1L, units * 6L + 17L);
        score += checkCargoDelayEventLoadMaskRes;
        long checkDigitCargoDelayEventRes = VTSCargoDelayEvent.checkDigitCargoDelayEvent(1765L);
        score += checkDigitCargoDelayEventRes;
        String receiveCargoDelayEventConnectStrictRes = VTSCargoDelayEventHandler.receiveCargoDelayEventConnectStrict("gate", 1782L, 35L);
        notes = notes + (";" + receiveCargoDelayEventConnectStrictRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoDelayEventFuelRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventFuel("MILEAGE");
        score += decodeCargoDelayEventFuelRes;
        String vetCargoDelayEventRampVerdictRes = VTSCargoDelayEventValidator.vetCargoDelayEventRampVerdict(576L, 890L);
        notes = notes + ("/" + vetCargoDelayEventRampVerdictRes);
        long weighCargoDelayEventAgingRes = VTSCargoDelayEvent.weighCargoDelayEventAging(1544L, 622L);
        score += weighCargoDelayEventAgingRes;
        String respondCargoDelayEventRampRes = VTSCargoDelayEventHandler.respondCargoDelayEventRamp("dispatch", 1452L);
        notes = notes + (";" + respondCargoDelayEventRampRes);
        long collapseRepeatsCargoDelayEventLoadRes = VTSCargoDelayEventJob.collapseRepeatsCargoDelayEventLoad(new ArrayList<>(List.of(units * 5L + 32L, units * 4L + 39L, units * 4L + 38L)));
        score += collapseRepeatsCargoDelayEventLoadRes;
        String wrapCargoDelayEventGalleyRes = VTSCargoDelayEventAdapter.wrapCargoDelayEventGalley("KIOSK", 960L);
        notes = notes + (";" + wrapCargoDelayEventGalleyRes);
        String wrapCargoDelayEventTowRes = VTSCargoDelayEventAdapter.wrapCargoDelayEventTow("BLOCK", 806L);
        notes = notes + (";" + wrapCargoDelayEventTowRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCargoDelayEventFareOkRes = VTSCargoDelayEventValidator.screenCargoDelayEventFareOk(1896L, 1333L);
        if (screenCargoDelayEventFareOkRes) score += 5L;
        long countSwitchesCargoDelayEventRes = VTSCargoDelayEvent.countSwitchesCargoDelayEvent(new ArrayList<>(List.of(units * 9L + 9L, units * 7L + 15L, units * 4L + 5L)));
        score += countSwitchesCargoDelayEventRes;
        String encodeCargoDelayEventRadarRes = VTSCargoDelayEventAdapter.encodeCargoDelayEventRadar(1242L);
        notes = notes + ("/" + encodeCargoDelayEventRadarRes);
        String judgeCargoDelayEventConnectLadderRes = VTSCargoDelayEventPolicy.judgeCargoDelayEventConnectLadder(2670L, 1495L);
        notes = notes + (";" + judgeCargoDelayEventConnectLadderRes);
        long sampledSumCargoDelayEventBlockRes = VTSCargoDelayEventJob.sampledSumCargoDelayEventBlock(new ArrayList<>(List.of(units * 7L + 39L, units * 9L + 36L, units * 8L + 40L)));
        score += sampledSumCargoDelayEventBlockRes;
        long respondCargoDelayEventFareWeightRes = VTSCargoDelayEventHandler.respondCargoDelayEventFareWeight("dismiss", 1392L, 1254L);
        score += respondCargoDelayEventFareWeightRes;
        boolean isDueCargoDelayEventPushbackRes = VTSCargoDelayEventSchedule.isDueCargoDelayEventPushback(units * 2L + 22L, units * 3L + 39L, units * 5L + 29L);
        if (isDueCargoDelayEventPushbackRes) score += 7L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalCargoDelayEventRes = VTSCargoDelayEvent.routeApprovalCargoDelayEvent(units * 5L + 14L, units * 1L + 18L);
        score += routeApprovalCargoDelayEventRes;
        String exportCargoDelayEventTowRes = VTSCargoDelayEventMapper.exportCargoDelayEventTow("B2", units * 5L + 19L);
        notes = notes + (";" + exportCargoDelayEventTowRes);
        long interpolateCargoDelayEventRes = VTSCargoDelayEvent.interpolateCargoDelayEvent(units * 1L + 4L);
        score += interpolateCargoDelayEventRes;
        long runningBalanceCargoDelayEventWeatherRes = VTSCargoDelayEventJob.runningBalanceCargoDelayEventWeather(new ArrayList<>(List.of(41L, 63L, 47L, 77L, 7L)), 301L);
        score += runningBalanceCargoDelayEventWeatherRes;
        double reserveFuelKgCargoDelayEventPalletRes = VTSCargoDelayEventCalc.reserveFuelKgCargoDelayEventPallet((double) units * 1.35 + 16.2, (double) units * 0.98 + 28.7, (double) units * 3.21 + 7.6);
        score += (long) reserveFuelKgCargoDelayEventPalletRes;
        long runningBalanceCargoDelayEventTaxiRes = VTSCargoDelayEventJob.runningBalanceCargoDelayEventTaxi(new ArrayList<>(List.of(units * 5L + 38L, units * 3L + 31L, units * 8L + 7L)), units * 5L + 21L);
        score += runningBalanceCargoDelayEventTaxiRes;
        String receiveCargoDelayEventCargoStrictRes = VTSCargoDelayEventHandler.receiveCargoDelayEventCargoStrict("taxi", 1630L, 22L);
        notes = notes + (";" + receiveCargoDelayEventCargoStrictRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoDelayEventUpliftBlockRes = VTSCargoDelayEventMapper.summaryCargoDelayEventUpliftBlock(units * 8L + 15L, units * 3L + 30L, "");
        notes = notes + ("," + summaryCargoDelayEventUpliftBlockRes);
        String labelCargoDelayEventUpliftRes = VTSCargoDelayEventMapper.labelCargoDelayEventUplift(units * 8L + 38L, "B2", units * 1L + 29L);
        notes = notes + ("," + labelCargoDelayEventUpliftRes);
        String judgeCargoDelayEventUpliftScoreRes = VTSCargoDelayEventPolicy.judgeCargoDelayEventUpliftScore(units * 1L + 6L, units * 5L + 18L, units * 4L + 35L);
        notes = notes + ("|" + judgeCargoDelayEventUpliftScoreRes);
        long collapseRepeatsCargoDelayEventDeiceRes = VTSCargoDelayEventJob.collapseRepeatsCargoDelayEventDeice(new ArrayList<>(List.of(units * 7L + 37L, units * 9L + 21L, units * 7L + 15L, units * 2L + 14L)));
        score += collapseRepeatsCargoDelayEventDeiceRes;
        long netDifferenceCargoDelayEventRes = VTSCargoDelayEvent.netDifferenceCargoDelayEvent(new ArrayList<>(List.of(45L, 71L, 33L, 42L)), new ArrayList<>(List.of(87L, 51L, 37L, 42L)), 161L);
        score += netDifferenceCargoDelayEventRes;
        boolean isDueCargoDelayEventPalletRes = VTSCargoDelayEventSchedule.isDueCargoDelayEventPallet(1468L, 2981L, 2200L);
        if (isDueCargoDelayEventPalletRes) score += 9L;
        long batchCountCargoDelayEventRampRes = VTSCargoDelayEventJob.batchCountCargoDelayEventRamp(new ArrayList<>(List.of(81L, 20L, 3L)), 1866L);
        score += batchCountCargoDelayEventRampRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoDelayEventTaxiErrorsRes = VTSCargoDelayEventValidator.vetCargoDelayEventTaxiErrors(1854L, 2279L);
        score += vetCargoDelayEventTaxiErrorsRes;
        String summaryCargoDelayEventUpliftRes = VTSCargoDelayEventMapper.summaryCargoDelayEventUplift(units * 1L + 21L, units * 1L + 9L);
        notes = notes + (";" + summaryCargoDelayEventUpliftRes);
        long respondCargoDelayEventSlottingAmountRes = VTSCargoDelayEventHandler.respondCargoDelayEventSlottingAmount("verify", 675L, 708L);
        score += respondCargoDelayEventSlottingAmountRes;
        double loadFactorPctCargoDelayEventRerouteRes = VTSCargoDelayEventCalc.loadFactorPctCargoDelayEventReroute((double) units * 3.22 + 18.7, (double) units * 1.24 + 23.5);
        score += (long) loadFactorPctCargoDelayEventRerouteRes;
        String vetCargoDelayEventLoadVerdictRes = VTSCargoDelayEventValidator.vetCargoDelayEventLoadVerdict(units * 7L + 13L, units * 3L + 40L);
        notes = notes + (";" + vetCargoDelayEventLoadVerdictRes);
        String viewCargoDelayEventApronRes = VTSCargoDelayEventMapper.viewCargoDelayEventApron(units * 2L + 25L, "A1");
        notes = notes + ("|" + viewCargoDelayEventApronRes);
        long bucketCargoDelayEventRes = VTSCargoDelayEvent.bucketCargoDelayEvent(units * 6L + 21L, units * 3L + 26L);
        score += bucketCargoDelayEventRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoDelayEventTaxiRes = VTSCargoDelayEventJob.batchCountCargoDelayEventTaxi(new ArrayList<>(List.of(55L, 87L, 44L, 58L)), 1332L);
        score += batchCountCargoDelayEventTaxiRes;
        String checkCargoDelayEventCabinNotesRes = VTSCargoDelayEventValidator.checkCargoDelayEventCabinNotes(1089L, 2478L);
        notes = notes + ("|" + checkCargoDelayEventCabinNotesRes);
        double reserveFuelKgCargoDelayEventFuelRes = VTSCargoDelayEventCalc.reserveFuelKgCargoDelayEventFuel((double) units * 1.18 + 3.5, (double) units * 3.6 + 21.8, (double) units * 2.74 + 20.2);
        score += (long) reserveFuelKgCargoDelayEventFuelRes;
        long vetCargoDelayEventRerouteMaskRes = VTSCargoDelayEventValidator.vetCargoDelayEventRerouteMask(2696L, 2369L);
        score += vetCargoDelayEventRerouteMaskRes;
        String summaryCargoDelayEventPushbackRes = VTSCargoDelayEventMapper.summaryCargoDelayEventPushback(units * 4L + 30L, "B2");
        notes = notes + ("/" + summaryCargoDelayEventPushbackRes);
        boolean isDueCargoDelayEventLoungeRes = VTSCargoDelayEventSchedule.isDueCargoDelayEventLounge(units * 4L + 33L, units * 4L + 34L, units * 3L + 29L);
        if (isDueCargoDelayEventLoungeRes) score += 4L;
        double turnBufferMinCargoDelayEventApronRes = VTSCargoDelayEventCalc.turnBufferMinCargoDelayEventApron((double) units * 2.58 + 8.1, (double) units * 2.81 + 11.5, (double) units * 3.91 + 9.1, (double) units * 3.77 + 9.0);
        score += (long) turnBufferMinCargoDelayEventApronRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> allocateCargoDelayEventRes = VTSCargoDelayEvent.allocateCargoDelayEvent(2009L, new ArrayList<>(List.of(55L, 45L, 63L)));
        score += allocateCargoDelayEventRes.size();
        String wrapCargoDelayEventSlottingRes = VTSCargoDelayEventAdapter.wrapCargoDelayEventSlotting("MANIFEST", 2709L);
        notes = notes + (";" + wrapCargoDelayEventSlottingRes);
        long nextRunCargoDelayEventPaxRes = VTSCargoDelayEventSchedule.nextRunCargoDelayEventPax(units * 2L + 11L);
        score += nextRunCargoDelayEventPaxRes;
        String gaugeCargoDelayEventFillRes = VTSCargoDelayEvent.gaugeCargoDelayEventFill(2330L, 1744L);
        notes = notes + ("/" + gaugeCargoDelayEventFillRes);
        long batchCountCargoDelayEventTurnRes = VTSCargoDelayEventJob.batchCountCargoDelayEventTurn(new ArrayList<>(List.of(35L, 23L, 14L, 80L)), 2277L);
        score += batchCountCargoDelayEventTurnRes;
        String respondCargoDelayEventUpgradeRes = VTSCargoDelayEventHandler.respondCargoDelayEventUpgrade("settle", units * 5L + 25L);
        notes = notes + ("," + respondCargoDelayEventUpgradeRes);
        long escalateCargoDelayEventRes = VTSCargoDelayEvent.escalateCargoDelayEvent(units * 6L + 12L, units * 8L + 37L);
        score += escalateCargoDelayEventRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoDelayEventRes = VTSCargoDelayEvent.trailCargoDelayEvent("desk", "agent", 985L, 994L);
        notes = notes + (";" + trailCargoDelayEventRes);
        double turnBufferMinCargoDelayEventMileageRes = VTSCargoDelayEventCalc.turnBufferMinCargoDelayEventMileage((double) units * 3.36 + 14.6, (double) units * 2.69 + 12.7, (double) units * 2.97 + 25.1, (double) units * 3.62 + 3.8);
        score += (long) turnBufferMinCargoDelayEventMileageRes;
        String receiveCargoDelayEventPaxRes = VTSCargoDelayEventHandler.receiveCargoDelayEventPax("unknown", units * 7L + 18L);
        notes = notes + (";" + receiveCargoDelayEventPaxRes);
        String absorbCargoDelayEventGalleyRes = VTSCargoDelayEventHandler.absorbCargoDelayEventGalley("unknown", 1445L);
        notes = notes + ("," + absorbCargoDelayEventGalleyRes);
        boolean enforceCargoDelayEventLimitRes = VTSCargoDelayEvent.enforceCargoDelayEventLimit(5.8, 77.3, 92.7);
        if (enforceCargoDelayEventLimitRes) score += 1L;
        String routeCargoDelayEventGateLadderRes = VTSCargoDelayEventPolicy.routeCargoDelayEventGateLadder(90L, 117L);
        notes = notes + ("," + routeCargoDelayEventGateLadderRes);
        List<Long> chunkByLoadCargoDelayEventHoldRes = VTSCargoDelayEventJob.chunkByLoadCargoDelayEventHold(new ArrayList<>(List.of(67L, 1L, 48L)), 457L);
        score += chunkByLoadCargoDelayEventHoldRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoDelayEventDispatchWeightRes = VTSCargoDelayEventHandler.receiveCargoDelayEventDispatchWeight("verify", units * 4L + 3L, units * 4L + 7L);
        score += receiveCargoDelayEventDispatchWeightRes;
        boolean isDuplicateCargoDelayEventRes = VTSCargoDelayEvent.isDuplicateCargoDelayEvent(new ArrayList<>(List.of(units * 3L + 3L, units * 3L + 39L, units * 3L + 27L, units * 5L + 38L)), units * 8L + 28L, units * 6L + 14L);
        if (isDuplicateCargoDelayEventRes) score += 3L;
        String routeCargoDelayEventKioskScoreRes = VTSCargoDelayEventPolicy.routeCargoDelayEventKioskScore(2941L, 2741L, 1284L);
        notes = notes + ("|" + routeCargoDelayEventKioskScoreRes);
        String trailCargoDelayEventCargoRes = VTSCargoDelayEventAuditHook.trailCargoDelayEventCargo(caseId + "-a", caseId + "-a", units * 6L + 32L, units * 9L + 2L);
        notes = notes + (";" + trailCargoDelayEventCargoRes);
        long decodeCargoDelayEventTailRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventTail("TAIL");
        score += decodeCargoDelayEventTailRes;
        long priceCargoDelayEventConnectRatioRes = VTSCargoDelayEvent.priceCargoDelayEventConnectRatio(units * 8L + 37L);
        score += priceCargoDelayEventConnectRatioRes;
        long runningBalanceCargoDelayEventApronRes = VTSCargoDelayEventJob.runningBalanceCargoDelayEventApron(new ArrayList<>(List.of(86L, 5L, 17L, 58L)), 2664L);
        score += runningBalanceCargoDelayEventApronRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoDelayEvent review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long backoffCargoDelayEventRes = VTSCargoDelayEvent.backoffCargoDelayEvent(1466L, 426L, 1449L);
        score += backoffCargoDelayEventRes;
        long dominantCargoDelayEventLineRes = VTSCargoDelayEvent.dominantCargoDelayEventLine(new ArrayList<>(List.of(units * 1L + 2L, units * 3L + 13L, units * 5L + 17L)), new ArrayList<>(List.of(units * 7L + 34L, units * 1L + 4L, units * 5L + 13L, units * 6L + 33L, units * 4L + 17L)));
        score += dominantCargoDelayEventLineRes;
        long decodeCargoDelayEventTurnRes = VTSCargoDelayEventAdapter.decodeCargoDelayEventTurn("STAND");
        score += decodeCargoDelayEventTurnRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoDelayEvent(String caseId, long units) {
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
