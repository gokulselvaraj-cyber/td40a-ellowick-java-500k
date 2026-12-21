package com.vantersea.controlcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterSlotSwap: runs every rule and layer of the entity in steps. */
public final class VTSCharterSlotSwapReview {
    private VTSCharterSlotSwapReview() {}

    // CharterSlotSwap review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSlotSwapLoadRes = VTSCharterSlotSwap.classifyCharterSlotSwapLoad((double) units * 3.65 + 29.6, (double) units * 1.66 + 15.0, (double) units * 2.62 + 1.1);
        notes = notes + (";" + classifyCharterSlotSwapLoadRes);
        long sampledSumCharterSlotSwapWeatherRes = VTSCharterSlotSwapJob.sampledSumCharterSlotSwapWeather(new ArrayList<>(List.of(units * 6L + 33L, units * 6L + 31L, units * 1L + 10L)));
        score += sampledSumCharterSlotSwapWeatherRes;
        long decodeCharterSlotSwapStandRes = VTSCharterSlotSwapAdapter.decodeCharterSlotSwapStand("COUPON");
        score += decodeCharterSlotSwapStandRes;
        String windowNowCharterSlotSwapKioskPushbackRes = VTSCharterSlotSwapSchedule.windowNowCharterSlotSwapKioskPushback(units * 4L + 38L, units * 4L + 16L);
        notes = notes + (";" + windowNowCharterSlotSwapKioskPushbackRes);
        String validateCharterSlotSwapSlotVerdictRes = VTSCharterSlotSwapValidator.validateCharterSlotSwapSlotVerdict(848L, 1580L);
        notes = notes + ("/" + validateCharterSlotSwapSlotVerdictRes);
        String stampCharterSlotSwapBeltRes = VTSCharterSlotSwapAuditHook.stampCharterSlotSwapBelt("desk", "desk", 1649L, 1105L);
        notes = notes + ("|" + stampCharterSlotSwapBeltRes);
        long runningBalanceCharterSlotSwapRadarRes = VTSCharterSlotSwapJob.runningBalanceCharterSlotSwapRadar(new ArrayList<>(List.of(units * 1L + 39L, units * 5L + 17L, units * 2L + 2L)), units * 5L + 32L);
        score += runningBalanceCharterSlotSwapRadarRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterSlotSwapPushbackRes = VTSCharterSlotSwapSchedule.missedRunsCharterSlotSwapPushback(356L, 2096L);
        score += missedRunsCharterSlotSwapPushbackRes;
        boolean vetCharterSlotSwapBeltRes = VTSCharterSlotSwapValidator.vetCharterSlotSwapBelt(168L, 2752L);
        if (vetCharterSlotSwapBeltRes) score += 3L;
        long checkDigitCharterSlotSwapRes = VTSCharterSlotSwap.checkDigitCharterSlotSwap(304L);
        score += checkDigitCharterSlotSwapRes;
        long overflowCostCharterSlotSwapRes = VTSCharterSlotSwap.overflowCostCharterSlotSwap(1217L, 2515L);
        score += overflowCostCharterSlotSwapRes;
        String severityCharterSlotSwapBoardingRes = VTSCharterSlotSwapAuditHook.severityCharterSlotSwapBoarding(caseId + "-b", units * 1L + 8L, units * 1L + 21L);
        notes = notes + ("|" + severityCharterSlotSwapBoardingRes);
        String validateCharterSlotSwapConnectNotesRes = VTSCharterSlotSwapValidator.validateCharterSlotSwapConnectNotes(units * 5L + 39L, units * 1L + 13L);
        notes = notes + (";" + validateCharterSlotSwapConnectNotesRes);
        long interpolateCharterSlotSwapRes = VTSCharterSlotSwap.interpolateCharterSlotSwap(units * 6L + 39L);
        score += interpolateCharterSlotSwapRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterSlotSwapWeatherRes = VTSCharterSlotSwapJob.spreadOfCharterSlotSwapWeather(new ArrayList<>(List.of(units * 4L + 40L, units * 3L + 30L, units * 7L + 14L, units * 5L + 6L, units * 1L + 17L)));
        score += spreadOfCharterSlotSwapWeatherRes;
        long decodeCharterSlotSwapGalleyRes = VTSCharterSlotSwapAdapter.decodeCharterSlotSwapGalley("UPGRADE");
        score += decodeCharterSlotSwapGalleyRes;
        long prorateCharterSlotSwapDaysRes = VTSCharterSlotSwap.prorateCharterSlotSwapDays(402L, 61L, 1763L);
        score += prorateCharterSlotSwapDaysRes;
        boolean canProcessCharterSlotSwapRes = VTSCharterSlotSwap.canProcessCharterSlotSwap(units * 2L + 37L, units * 8L + 6L, units * 7L + 2L);
        if (canProcessCharterSlotSwapRes) score += 4L;
        boolean screenCharterSlotSwapLoungeOkRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapLoungeOk(units * 8L + 12L, units * 6L + 22L);
        if (screenCharterSlotSwapLoungeOkRes) score += 4L;
        String negotiateCharterSlotSwapGateRes = VTSCharterSlotSwapAdapter.negotiateCharterSlotSwapGate(1770L, "UPLIFT");
        notes = notes + ("|" + negotiateCharterSlotSwapGateRes);
        List<Long> chunkByLoadCharterSlotSwapDispatchRes = VTSCharterSlotSwapJob.chunkByLoadCharterSlotSwapDispatch(new ArrayList<>(List.of(units * 6L + 23L, units * 9L + 29L, units * 1L + 23L, units * 9L + 34L, units * 3L + 23L)), units * 4L + 23L);
        score += chunkByLoadCharterSlotSwapDispatchRes.size();
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterSlotSwapDispatchRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapDispatch(1917L, 1772L, 2308L);
        notes = notes + (";" + rateCharterSlotSwapDispatchRes);
        double bagExcessFeeCharterSlotSwapTaxiRes = VTSCharterSlotSwapCalc.bagExcessFeeCharterSlotSwapTaxi((double) units * 1.15 + 18.0, (double) units * 1.9 + 22.2, (double) units * 1.14 + 8.5, (double) units * 2.58 + 15.5);
        score += (long) bagExcessFeeCharterSlotSwapTaxiRes;
        List<Long> chunkByLoadCharterSlotSwapMileageRes = VTSCharterSlotSwapJob.chunkByLoadCharterSlotSwapMileage(new ArrayList<>(List.of(57L, 34L, 54L)), 999L);
        score += chunkByLoadCharterSlotSwapMileageRes.size();
        long longestStreakCharterSlotSwapBeltRes = VTSCharterSlotSwapJob.longestStreakCharterSlotSwapBelt(new ArrayList<>(List.of(11L, 82L, 70L, 33L)), 1735L);
        score += longestStreakCharterSlotSwapBeltRes;
        boolean checkWindowCharterSlotSwapRes = VTSCharterSlotSwap.checkWindowCharterSlotSwap(1921L, 580L, 2117L);
        if (checkWindowCharterSlotSwapRes) score += 2L;
        long receiveCharterSlotSwapSectorAmountRes = VTSCharterSlotSwapHandler.receiveCharterSlotSwapSectorAmount("agree", 851L, 1001L);
        score += receiveCharterSlotSwapSectorAmountRes;
        double delayCompensationCharterSlotSwapTailRes = VTSCharterSlotSwapCalc.delayCompensationCharterSlotSwapTail((double) units * 1.05 + 16.6, (double) units * 1.46 + 3.5, (double) units * 1.44 + 16.4, (double) units * 3.38 + 11.7, (double) units * 3.37 + 24.7);
        score += (long) delayCompensationCharterSlotSwapTailRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long delayCharterSlotSwapRetryRes = VTSCharterSlotSwap.delayCharterSlotSwapRetry(631L, 37L, 2001L);
        score += delayCharterSlotSwapRetryRes;
        boolean checkCharterSlotSwapManifestOkRes = VTSCharterSlotSwapValidator.checkCharterSlotSwapManifestOk(1563L, 2773L);
        if (checkCharterSlotSwapManifestOkRes) score += 1L;
        long backoffCharterSlotSwapRes = VTSCharterSlotSwap.backoffCharterSlotSwap(units * 4L + 40L, units * 2L + 31L, units * 5L + 1L);
        score += backoffCharterSlotSwapRes;
        double turnBufferMinCharterSlotSwapUpliftRes = VTSCharterSlotSwapCalc.turnBufferMinCharterSlotSwapUplift((double) units * 0.69 + 1.0, (double) units * 3.46 + 18.3, (double) units * 3.66 + 7.4, (double) units * 1.58 + 1.6);
        score += (long) turnBufferMinCharterSlotSwapUpliftRes;
        long sampledSumCharterSlotSwapLoadRes = VTSCharterSlotSwapJob.sampledSumCharterSlotSwapLoad(new ArrayList<>(List.of(units * 1L + 9L, units * 6L + 15L, units * 7L + 38L)));
        score += sampledSumCharterSlotSwapLoadRes;
        long accrueLateCharterSlotSwapRes = VTSCharterSlotSwap.accrueLateCharterSlotSwap(units * 6L + 36L, units * 3L + 4L);
        score += accrueLateCharterSlotSwapRes;
        boolean isDueCharterSlotSwapBagRes = VTSCharterSlotSwapSchedule.isDueCharterSlotSwapBag(858L, 597L, 225L);
        if (isDueCharterSlotSwapBagRes) score += 6L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterSlotSwapUpgradeRes = VTSCharterSlotSwapCalc.reserveFuelKgCharterSlotSwapUpgrade((double) units * 3.52 + 25.7, (double) units * 2.57 + 10.2, (double) units * 1.42 + 7.1);
        score += (long) reserveFuelKgCharterSlotSwapUpgradeRes;
        String receiveCharterSlotSwapSlottingRes = VTSCharterSlotSwapHandler.receiveCharterSlotSwapSlotting("unknown", 2539L);
        notes = notes + (";" + receiveCharterSlotSwapSlottingRes);
        String viewCharterSlotSwapSlottingRes = VTSCharterSlotSwapMapper.viewCharterSlotSwapSlotting(units * 4L + 4L, (units % 2L) == 0L);
        notes = notes + ("," + viewCharterSlotSwapSlottingRes);
        double delayCompensationCharterSlotSwapWeatherRes = VTSCharterSlotSwapCalc.delayCompensationCharterSlotSwapWeather((double) units * 0.7 + 29.8, (double) units * 2.5 + 17.8, (double) units * 2.41 + 18.8, (double) units * 3.15 + 25.2, (double) units * 3.1 + 25.9);
        score += (long) delayCompensationCharterSlotSwapWeatherRes;
        double crewDutyHoursCharterSlotSwapCabinBlockRes = VTSCharterSlotSwapCalc.crewDutyHoursCharterSlotSwapCabinBlock((double) units * 0.74 + 10.6, (double) units * 1.45 + 24.3, (double) units * 3.34 + 9.4);
        score += (long) crewDutyHoursCharterSlotSwapCabinBlockRes;
        String screenCharterSlotSwapCrewNotesRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapCrewNotes(1703L, 567L);
        notes = notes + ("|" + screenCharterSlotSwapCrewNotesRes);
        String trailCharterSlotSwapApronRes = VTSCharterSlotSwapAuditHook.trailCharterSlotSwapApron(caseId + "-d", caseId + "-a", units * 8L + 13L, units * 6L + 5L);
        notes = notes + ("/" + trailCharterSlotSwapApronRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterSlotSwapMealRes = VTSCharterSlotSwapCalc.turnBufferMinCharterSlotSwapMeal((double) units * 3.69 + 15.4, (double) units * 3.04 + 17.1, (double) units * 3.14 + 10.9, (double) units * 1.05 + 27.1);
        score += (long) turnBufferMinCharterSlotSwapMealRes;
        long missedRunsCharterSlotSwapTurnRes = VTSCharterSlotSwapSchedule.missedRunsCharterSlotSwapTurn(412L, 868L);
        score += missedRunsCharterSlotSwapTurnRes;
        long apportionCharterSlotSwapRes = VTSCharterSlotSwap.apportionCharterSlotSwap(2910L, 202L, 1053L);
        score += apportionCharterSlotSwapRes;
        String inspectCharterSlotSwapFuelVerdictRes = VTSCharterSlotSwapValidator.inspectCharterSlotSwapFuelVerdict(243L, 95L);
        notes = notes + (";" + inspectCharterSlotSwapFuelVerdictRes);
        String checkCharterSlotSwapWeatherNotesRes = VTSCharterSlotSwapValidator.checkCharterSlotSwapWeatherNotes(units * 9L + 31L, units * 7L + 1L);
        notes = notes + ("/" + checkCharterSlotSwapWeatherNotesRes);
        long priceCharterSlotSwapStandFactorRes = VTSCharterSlotSwap.priceCharterSlotSwapStandFactor(41L);
        score += priceCharterSlotSwapStandFactorRes;
        long penaltyCharterSlotSwapDelayRes = VTSCharterSlotSwap.penaltyCharterSlotSwapDelay(units * 8L + 7L, units * 1L + 16L);
        score += penaltyCharterSlotSwapDelayRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterSlotSwapRerouteRes = VTSCharterSlotSwapSchedule.isDueCharterSlotSwapReroute(units * 3L + 33L, units * 8L + 16L, units * 4L + 14L);
        if (isDueCharterSlotSwapRerouteRes) score += 7L;
        long absorbCharterSlotSwapCouponWeightRes = VTSCharterSlotSwapHandler.absorbCharterSlotSwapCouponWeight("unknown", units * 6L + 28L, units * 2L + 38L);
        score += absorbCharterSlotSwapCouponWeightRes;
        String negotiateCharterSlotSwapTaxiRes = VTSCharterSlotSwapAdapter.negotiateCharterSlotSwapTaxi(2810L, "COUPON");
        notes = notes + ("|" + negotiateCharterSlotSwapTaxiRes);
        String snapshotCharterSlotSwapSlottingRes = VTSCharterSlotSwapMapper.snapshotCharterSlotSwapSlotting(units * 3L + 3L, (units % 2L) == 1L);
        notes = notes + (";" + snapshotCharterSlotSwapSlottingRes);
        long cappedAverageCharterSlotSwapRes = VTSCharterSlotSwap.cappedAverageCharterSlotSwap(new ArrayList<>(List.of(78L, 72L, 44L, 31L)), new ArrayList<>(List.of(27L, 46L, 71L)));
        score += cappedAverageCharterSlotSwapRes;
        String windowNowCharterSlotSwapKioskRes = VTSCharterSlotSwapSchedule.windowNowCharterSlotSwapKiosk(units * 2L + 10L, units * 1L + 38L);
        notes = notes + (";" + windowNowCharterSlotSwapKioskRes);
        String labelCharterSlotSwapLoadRes = VTSCharterSlotSwapMapper.labelCharterSlotSwapLoad((units % 2L) == 1L, units * 1L + 13L);
        notes = notes + ("/" + labelCharterSlotSwapLoadRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondCharterSlotSwapDispatchRes = VTSCharterSlotSwapHandler.respondCharterSlotSwapDispatch("activate", 2653L);
        notes = notes + ("|" + respondCharterSlotSwapDispatchRes);
        List<Long> chunkByLoadCharterSlotSwapBagRes = VTSCharterSlotSwapJob.chunkByLoadCharterSlotSwapBag(new ArrayList<>(List.of(8L, 6L, 89L, 65L)), 1264L);
        score += chunkByLoadCharterSlotSwapBagRes.size();
        long envelopeSumCharterSlotSwapFareRes = VTSCharterSlotSwapAdapter.envelopeSumCharterSlotSwapFare(new ArrayList<>(List.of(units * 4L + 32L, units * 6L + 27L, units * 1L + 27L, units * 9L + 38L, units * 9L + 10L)));
        score += envelopeSumCharterSlotSwapFareRes;
        long batchCountCharterSlotSwapUpgradeRes = VTSCharterSlotSwapJob.batchCountCharterSlotSwapUpgrade(new ArrayList<>(List.of(68L, 1L, 43L, 49L, 44L)), 2893L);
        score += batchCountCharterSlotSwapUpgradeRes;
        long respondCharterSlotSwapTurnAmountRes = VTSCharterSlotSwapHandler.respondCharterSlotSwapTurnAmount("sector", 1791L, 2007L);
        score += respondCharterSlotSwapTurnAmountRes;
        String reactCharterSlotSwapSectorRes = VTSCharterSlotSwapHandler.reactCharterSlotSwapSector("unknown", 2209L);
        notes = notes + ("|" + reactCharterSlotSwapSectorRes);
        String wrapCharterSlotSwapSectorRes = VTSCharterSlotSwapAdapter.wrapCharterSlotSwapSector("LIVE", 1090L);
        notes = notes + ("|" + wrapCharterSlotSwapSectorRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterSlotSwapRes = VTSCharterSlotSwap.flagRepeatCharterSlotSwap(new ArrayList<>(List.of(units * 4L + 14L, units * 8L + 34L, units * 5L + 13L, units * 3L + 14L)), units * 7L + 40L, units * 9L + 27L);
        if (flagRepeatCharterSlotSwapRes) score += 4L;
        String classifyCharterSlotSwapBoardingScoreRes = VTSCharterSlotSwapPolicy.classifyCharterSlotSwapBoardingScore(units * 9L + 39L, units * 9L + 35L, units * 7L + 40L);
        notes = notes + (";" + classifyCharterSlotSwapBoardingScoreRes);
        long carryOverCharterSlotSwapRes = VTSCharterSlotSwap.carryOverCharterSlotSwap(765L, 1085L, 2879L);
        score += carryOverCharterSlotSwapRes;
        String auditCharterSlotSwapRes = VTSCharterSlotSwap.auditCharterSlotSwap("ops", "agent", 820L, 715L);
        notes = notes + ("," + auditCharterSlotSwapRes);
        String rateCharterSlotSwapFuelTreeRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapFuelTree(169L, 2258L, 2064L);
        notes = notes + ("," + rateCharterSlotSwapFuelTreeRes);
        String stateOfServiceCharterSlotSwapRes = VTSCharterSlotSwap.stateOfServiceCharterSlotSwap(2387L, 2523L);
        notes = notes + ("|" + stateOfServiceCharterSlotSwapRes);
        String screenCharterSlotSwapLoungeNotesRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapLoungeNotes(units * 4L + 1L, units * 4L + 10L);
        notes = notes + ("|" + screenCharterSlotSwapLoungeNotesRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterSlotSwapGateNotesRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapGateNotes(2745L, 574L);
        notes = notes + ("|" + screenCharterSlotSwapGateNotesRes);
        double bagExcessFeeCharterSlotSwapLoadRes = VTSCharterSlotSwapCalc.bagExcessFeeCharterSlotSwapLoad((double) units * 3.29 + 14.6, (double) units * 2.12 + 26.2, (double) units * 0.83 + 26.9, (double) units * 2.94 + 27.2);
        score += (long) bagExcessFeeCharterSlotSwapLoadRes;
        List<Long> tallyBandsCharterSlotSwapUpgradeRes = VTSCharterSlotSwapJob.tallyBandsCharterSlotSwapUpgrade(new ArrayList<>(List.of(units * 1L + 35L, units * 9L + 1L, units * 6L + 28L, units * 6L + 7L, units * 9L + 5L)));
        score += tallyBandsCharterSlotSwapUpgradeRes.size();
        boolean isDueCharterSlotSwapDispatchRes = VTSCharterSlotSwapSchedule.isDueCharterSlotSwapDispatch(2022L, 1327L, 2303L);
        if (isDueCharterSlotSwapDispatchRes) score += 7L;
        long respondCharterSlotSwapHoldWeightRes = VTSCharterSlotSwapHandler.respondCharterSlotSwapHoldWeight("agree", 520L, 377L);
        score += respondCharterSlotSwapHoldWeightRes;
        double deiceFluidLitresCharterSlotSwapApronRes = VTSCharterSlotSwapCalc.deiceFluidLitresCharterSlotSwapApron((double) units * 3.08 + 18.3, (double) units * 1.42 + 20.8, (double) units * 1.37 + 26.9);
        score += (long) deiceFluidLitresCharterSlotSwapApronRes;
        long bestOfferCharterSlotSwapRes = VTSCharterSlotSwap.bestOfferCharterSlotSwap(1856L, 799L, true);
        score += bestOfferCharterSlotSwapRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String calendarCharterSlotSwapRes = VTSCharterSlotSwap.calendarCharterSlotSwap(units * 7L + 18L, units * 2L + 35L);
        notes = notes + ("," + calendarCharterSlotSwapRes);
        double reserveFuelKgCharterSlotSwapDispatchRes = VTSCharterSlotSwapCalc.reserveFuelKgCharterSlotSwapDispatch((double) units * 3.45 + 24.9, (double) units * 0.71 + 17.7, (double) units * 3.62 + 3.4);
        score += (long) reserveFuelKgCharterSlotSwapDispatchRes;
        double yieldPerMileCharterSlotSwapStandRes = VTSCharterSlotSwapCalc.yieldPerMileCharterSlotSwapStand((double) units * 2.96 + 11.1, (double) units * 1.37 + 4.6);
        score += (long) yieldPerMileCharterSlotSwapStandRes;
        String screenCharterSlotSwapPaxNotesRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapPaxNotes(1970L, 1958L);
        notes = notes + ("," + screenCharterSlotSwapPaxNotesRes);
        String rateCharterSlotSwapCargoRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapCargo(units * 7L + 1L, units * 2L + 24L, units * 4L + 18L);
        notes = notes + ("," + rateCharterSlotSwapCargoRes);
        String auditCharterSlotSwapUpgradeRes = VTSCharterSlotSwapAuditHook.auditCharterSlotSwapUpgrade("batch", "desk", 2219L, 2155L);
        notes = notes + ("," + auditCharterSlotSwapUpgradeRes);
        String windowForCharterSlotSwapRes = VTSCharterSlotSwap.windowForCharterSlotSwap(393L, 0L);
        notes = notes + ("/" + windowForCharterSlotSwapRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterSlotSwapGateRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapGate(units * 4L + 25L, units * 2L + 37L, units * 2L + 38L);
        notes = notes + ("/" + rateCharterSlotSwapGateRes);
        List<Long> tallyBandsCharterSlotSwapBagRes = VTSCharterSlotSwapJob.tallyBandsCharterSlotSwapBag(new ArrayList<>(List.of(units * 8L + 6L, units * 4L + 13L, units * 8L + 10L, units * 4L + 31L)));
        score += tallyBandsCharterSlotSwapBagRes.size();
        double delayCompensationCharterSlotSwapGateRes = VTSCharterSlotSwapCalc.delayCompensationCharterSlotSwapGate((double) units * 3.49 + 25.5, (double) units * 1.82 + 25.2, (double) units * 3.27 + 17.8, (double) units * 1.71 + 12.5, (double) units * 2.33 + 19.5);
        score += (long) delayCompensationCharterSlotSwapGateRes;
        double bagExcessFeeCharterSlotSwapApronRes = VTSCharterSlotSwapCalc.bagExcessFeeCharterSlotSwapApron((double) units * 0.83 + 13.9, (double) units * 2.26 + 10.2, (double) units * 2.12 + 5.3, (double) units * 3.9 + 24.9);
        score += (long) bagExcessFeeCharterSlotSwapApronRes;
        long trimmedAverageCharterSlotSwapRes = VTSCharterSlotSwap.trimmedAverageCharterSlotSwap(new ArrayList<>(List.of(38L, 73L, 6L, 18L, 87L)), new ArrayList<>(List.of(31L, 1L, 48L)));
        score += trimmedAverageCharterSlotSwapRes;
        long missedRunsCharterSlotSwapRadarRes = VTSCharterSlotSwapSchedule.missedRunsCharterSlotSwapRadar(75L, 114L);
        score += missedRunsCharterSlotSwapRadarRes;
        String wrapCharterSlotSwapCouponRes = VTSCharterSlotSwapAdapter.wrapCharterSlotSwapCoupon("SECTOR", units * 9L + 17L);
        notes = notes + ("," + wrapCharterSlotSwapCouponRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterSlotSwapWeatherRes = VTSCharterSlotSwapSchedule.isDueCharterSlotSwapWeather(1534L, 685L, 639L);
        if (isDueCharterSlotSwapWeatherRes) score += 6L;
        double bagExcessFeeCharterSlotSwapSectorRes = VTSCharterSlotSwapCalc.bagExcessFeeCharterSlotSwapSector((double) units * 1.23 + 14.3, (double) units * 1.2 + 19.6, (double) units * 1.83 + 28.9, (double) units * 2.43 + 9.7);
        score += (long) bagExcessFeeCharterSlotSwapSectorRes;
        long tallyCharterSlotSwapLoadRatioRes = VTSCharterSlotSwap.tallyCharterSlotSwapLoadRatio(units * 5L + 16L);
        score += tallyCharterSlotSwapLoadRatioRes;
        String rateCharterSlotSwapBeltLadderRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapBeltLadder(units * 8L + 39L, units * 8L + 15L);
        notes = notes + ("/" + rateCharterSlotSwapBeltLadderRes);
        String rateCharterSlotSwapCargoScoreRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapCargoScore(units * 6L + 23L, units * 9L + 40L, units * 6L + 11L);
        notes = notes + ("/" + rateCharterSlotSwapCargoScoreRes);
        boolean validateCharterSlotSwapSectorOkRes = VTSCharterSlotSwapValidator.validateCharterSlotSwapSectorOk(2121L, 925L);
        if (validateCharterSlotSwapSectorOkRes) score += 2L;
        long countOverCharterSlotSwapRes = VTSCharterSlotSwap.countOverCharterSlotSwap(new ArrayList<>(List.of(units * 8L + 39L, units * 4L + 3L, units * 4L + 26L)), units * 4L + 11L);
        score += countOverCharterSlotSwapRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterSlotSwapStandRes = VTSCharterSlotSwapAdapter.envelopeSumCharterSlotSwapStand(new ArrayList<>(List.of(units * 9L + 5L, units * 6L + 11L, units * 9L + 3L, units * 1L + 21L)));
        score += envelopeSumCharterSlotSwapStandRes;
        String labelCharterSlotSwapPaxRes = VTSCharterSlotSwapMapper.labelCharterSlotSwapPax(units * 5L + 5L, (units % 2L) == 0L);
        notes = notes + ("," + labelCharterSlotSwapPaxRes);
        List<Long> chunkByLoadCharterSlotSwapTurnRes = VTSCharterSlotSwapJob.chunkByLoadCharterSlotSwapTurn(new ArrayList<>(List.of(units * 8L + 5L, units * 7L + 29L, units * 3L + 10L, units * 7L + 26L)), units * 2L + 1L);
        score += chunkByLoadCharterSlotSwapTurnRes.size();
        long ageCharterSlotSwapRes = VTSCharterSlotSwap.ageCharterSlotSwap(179L, 354L);
        score += ageCharterSlotSwapRes;
        String digestCharterSlotSwapStandRes = VTSCharterSlotSwapMapper.digestCharterSlotSwapStand((units % 2L) == 1L, units * 4L + 35L);
        notes = notes + ("," + digestCharterSlotSwapStandRes);
        String validateCharterSlotSwapStandVerdictRes = VTSCharterSlotSwapValidator.validateCharterSlotSwapStandVerdict(units * 4L + 12L, units * 2L + 28L);
        notes = notes + ("/" + validateCharterSlotSwapStandVerdictRes);
        String wrapCharterSlotSwapBeltRes = VTSCharterSlotSwapAdapter.wrapCharterSlotSwapBelt("BELT", units * 7L + 13L);
        notes = notes + ("," + wrapCharterSlotSwapBeltRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterSlotSwapDispatchRes = VTSCharterSlotSwapSchedule.nextRunCharterSlotSwapDispatch(units * 8L + 40L);
        score += nextRunCharterSlotSwapDispatchRes;
        String viewCharterSlotSwapFuelRes = VTSCharterSlotSwapMapper.viewCharterSlotSwapFuel((units % 2L) == 0L, units * 3L + 18L);
        notes = notes + (";" + viewCharterSlotSwapFuelRes);
        long steadyBandCharterSlotSwapRes = VTSCharterSlotSwap.steadyBandCharterSlotSwap(units * 4L + 39L, units * 3L + 16L);
        score += steadyBandCharterSlotSwapRes;
        String exportCharterSlotSwapCargoRes = VTSCharterSlotSwapMapper.exportCharterSlotSwapCargo(units * 5L + 14L, (units % 2L) == 0L);
        notes = notes + (";" + exportCharterSlotSwapCargoRes);
        String exportCharterSlotSwapWeatherRes = VTSCharterSlotSwapMapper.exportCharterSlotSwapWeather(units * 6L + 38L, (units % 2L) == 0L);
        notes = notes + ("/" + exportCharterSlotSwapWeatherRes);
        String checkpointCharterSlotSwapSlottingRes = VTSCharterSlotSwapAuditHook.checkpointCharterSlotSwapSlotting("desk", 2497L);
        notes = notes + (";" + checkpointCharterSlotSwapSlottingRes);
        long steppedPenaltyCharterSlotSwapRes = VTSCharterSlotSwap.steppedPenaltyCharterSlotSwap(2694L, 2625L);
        score += steppedPenaltyCharterSlotSwapRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterSlotSwapTowRes = VTSCharterSlotSwapCalc.delayCompensationCharterSlotSwapTow((double) units * 3.29 + 5.0, (double) units * 2.81 + 11.2, (double) units * 1.2 + 12.2, (double) units * 1.44 + 12.7, (double) units * 1.54 + 28.3);
        score += (long) delayCompensationCharterSlotSwapTowRes;
        String reactCharterSlotSwapWeatherRes = VTSCharterSlotSwapHandler.reactCharterSlotSwapWeather("pax", 515L);
        notes = notes + ("|" + reactCharterSlotSwapWeatherRes);
        long reactCharterSlotSwapHangarWeightRes = VTSCharterSlotSwapHandler.reactCharterSlotSwapHangarWeight("unknown", units * 8L + 25L, units * 4L + 27L);
        score += reactCharterSlotSwapHangarWeightRes;
        String judgeCharterSlotSwapHangarMemberRes = VTSCharterSlotSwapPolicy.judgeCharterSlotSwapHangarMember(2535L, 2643L, false);
        notes = notes + (";" + judgeCharterSlotSwapHangarMemberRes);
        String routeCharterSlotSwapGateLadderRes = VTSCharterSlotSwapPolicy.routeCharterSlotSwapGateLadder(1904L, 861L);
        notes = notes + ("," + routeCharterSlotSwapGateLadderRes);
        long collapseRepeatsCharterSlotSwapTaxiRes = VTSCharterSlotSwapJob.collapseRepeatsCharterSlotSwapTaxi(new ArrayList<>(List.of(units * 4L + 12L, units * 4L + 12L, units * 1L + 39L)));
        score += collapseRepeatsCharterSlotSwapTaxiRes;
        boolean withinLimitCharterSlotSwapRes = VTSCharterSlotSwap.withinLimitCharterSlotSwap((double) units * 0.81 + 11.6, (double) units * 2.01 + 13.7, (double) units * 2.77 + 13.5);
        if (withinLimitCharterSlotSwapRes) score += 6L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterSlotSwapSlottingRes = VTSCharterSlotSwapPolicy.decideCharterSlotSwapSlotting(402L, 1105L, 323L);
        notes = notes + ("|" + decideCharterSlotSwapSlottingRes);
        boolean isDueCharterSlotSwapDeiceRes = VTSCharterSlotSwapSchedule.isDueCharterSlotSwapDeice(units * 3L + 38L, units * 6L + 15L, units * 5L + 31L);
        if (isDueCharterSlotSwapDeiceRes) score += 6L;
        String decideCharterSlotSwapGalleyMemberRes = VTSCharterSlotSwapPolicy.decideCharterSlotSwapGalleyMember(1079L, 686L, false);
        notes = notes + ("|" + decideCharterSlotSwapGalleyMemberRes);
        String routeCharterSlotSwapRampLadderRes = VTSCharterSlotSwapPolicy.routeCharterSlotSwapRampLadder(units * 6L + 24L, units * 9L + 39L);
        notes = notes + ("|" + routeCharterSlotSwapRampLadderRes);
        String trailCharterSlotSwapRes = VTSCharterSlotSwap.trailCharterSlotSwap("desk", "desk", 526L, 1782L);
        notes = notes + ("/" + trailCharterSlotSwapRes);
        long handleCharterSlotSwapTowWeightRes = VTSCharterSlotSwapHandler.handleCharterSlotSwapTowWeight("radar", units * 8L + 3L, units * 1L + 15L);
        score += handleCharterSlotSwapTowWeightRes;
        long longestStreakCharterSlotSwapApronRes = VTSCharterSlotSwapJob.longestStreakCharterSlotSwapApron(new ArrayList<>(List.of(23L, 66L, 82L)), 233L);
        score += longestStreakCharterSlotSwapApronRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterSlotSwapManifestRes = VTSCharterSlotSwapSchedule.windowNowCharterSlotSwapManifest(1729L, 1575L);
        notes = notes + ("," + windowNowCharterSlotSwapManifestRes);
        String auditCharterSlotSwapHoldRes = VTSCharterSlotSwapAuditHook.auditCharterSlotSwapHold("batch", "ops", 1930L, 2918L);
        notes = notes + ("|" + auditCharterSlotSwapHoldRes);
        long sampledSumCharterSlotSwapSlottingRes = VTSCharterSlotSwapJob.sampledSumCharterSlotSwapSlotting(new ArrayList<>(List.of(units * 5L + 27L, units * 1L + 34L, units * 1L + 31L, units * 8L + 12L)));
        score += sampledSumCharterSlotSwapSlottingRes;
        boolean inspectCharterSlotSwapLoungeOkRes = VTSCharterSlotSwapValidator.inspectCharterSlotSwapLoungeOk(units * 6L + 32L, units * 1L + 8L);
        if (inspectCharterSlotSwapLoungeOkRes) score += 2L;
        String exportCharterSlotSwapStandRes = VTSCharterSlotSwapMapper.exportCharterSlotSwapStand((units % 2L) == 0L, units * 2L + 39L);
        notes = notes + (";" + exportCharterSlotSwapStandRes);
        String rateCharterSlotSwapCrewLadderRes = VTSCharterSlotSwapPolicy.rateCharterSlotSwapCrewLadder(209L, 1066L);
        notes = notes + ("," + rateCharterSlotSwapCrewLadderRes);
        String labelCharterSlotSwapSlottingRes = VTSCharterSlotSwapMapper.labelCharterSlotSwapSlotting(units * 6L + 32L, (units % 2L) == 1L);
        notes = notes + ("|" + labelCharterSlotSwapSlottingRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterSlotSwapPushbackRes = VTSCharterSlotSwapAuditHook.severityCharterSlotSwapPushback("desk", 2019L, 1893L);
        notes = notes + (";" + severityCharterSlotSwapPushbackRes);
        boolean screenCharterSlotSwapHoldOkRes = VTSCharterSlotSwapValidator.screenCharterSlotSwapHoldOk(units * 9L + 22L, units * 6L + 27L);
        if (screenCharterSlotSwapHoldOkRes) score += 5L;
        long quoteCharterSlotSwapCouponWeightRes = VTSCharterSlotSwap.quoteCharterSlotSwapCouponWeight(457L);
        score += quoteCharterSlotSwapCouponWeightRes;
        long excessCharterSlotSwapTailRes = VTSCharterSlotSwapJob.excessCharterSlotSwapTail(new ArrayList<>(List.of(86L, 88L, 66L, 78L)), 2870L);
        score += excessCharterSlotSwapTailRes;
        boolean receiveCharterSlotSwapConnectAcceptsRes = VTSCharterSlotSwapHandler.receiveCharterSlotSwapConnectAccepts("unknown", units * 8L + 33L, units * 6L + 10L);
        if (receiveCharterSlotSwapConnectAcceptsRes) score += 7L;
        long runningBalanceCharterSlotSwapRampSectorRes = VTSCharterSlotSwapJob.runningBalanceCharterSlotSwapRampSector(new ArrayList<>(List.of(46L, 69L, 79L, 68L, 45L)), 1816L);
        score += runningBalanceCharterSlotSwapRampSectorRes;
        double tripFuelKgCharterSlotSwapTurnRes = VTSCharterSlotSwapCalc.tripFuelKgCharterSlotSwapTurn((double) units * 1.9 + 17.7, (double) units * 1.51 + 10.9, (double) units * 0.65 + 28.2, (double) units * 0.93 + 12.1);
        score += (long) tripFuelKgCharterSlotSwapTurnRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterSlotSwapKioskRes = VTSCharterSlotSwapAdapter.encodeCharterSlotSwapKiosk(2829L);
        notes = notes + ("/" + encodeCharterSlotSwapKioskRes);
        long runningBalanceCharterSlotSwapRampRes = VTSCharterSlotSwapJob.runningBalanceCharterSlotSwapRamp(new ArrayList<>(List.of(59L, 54L, 49L, 67L)), 214L);
        score += runningBalanceCharterSlotSwapRampRes;
        long checkCharterSlotSwapRadarErrorsRes = VTSCharterSlotSwapValidator.checkCharterSlotSwapRadarErrors(675L, 2996L);
        score += checkCharterSlotSwapRadarErrorsRes;
        String gradeCharterSlotSwapLoadTreeRes = VTSCharterSlotSwapPolicy.gradeCharterSlotSwapLoadTree(units * 5L + 34L, units * 4L + 24L, units * 1L + 26L);
        notes = notes + ("/" + gradeCharterSlotSwapLoadTreeRes);
        String judgeCharterSlotSwapApronRes = VTSCharterSlotSwapPolicy.judgeCharterSlotSwapApron(1739L, 2517L, 2539L);
        notes = notes + (";" + judgeCharterSlotSwapApronRes);
        long unmatchedCharterSlotSwapRes = VTSCharterSlotSwap.unmatchedCharterSlotSwap(new ArrayList<>(List.of(59L, 87L, 85L, 11L, 58L)), new ArrayList<>(List.of(36L, 83L, 48L, 82L, 14L)), 458L);
        score += unmatchedCharterSlotSwapRes;
        long runningBalanceCharterSlotSwapUpgradeRes = VTSCharterSlotSwapJob.runningBalanceCharterSlotSwapUpgrade(new ArrayList<>(List.of(18L, 58L, 60L, 50L)), 2552L);
        score += runningBalanceCharterSlotSwapUpgradeRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSlotSwapMealTreeRes = VTSCharterSlotSwapPolicy.classifyCharterSlotSwapMealTree(units * 6L + 35L, units * 4L + 33L, units * 4L + 14L);
        notes = notes + (";" + classifyCharterSlotSwapMealTreeRes);
        String encodeCharterSlotSwapWeatherRes = VTSCharterSlotSwapAdapter.encodeCharterSlotSwapWeather(2229L);
        notes = notes + ("/" + encodeCharterSlotSwapWeatherRes);
        long fairShareCharterSlotSwapRes = VTSCharterSlotSwap.fairShareCharterSlotSwap(1013L, 2249L);
        score += fairShareCharterSlotSwapRes;
        long freeUnitCharterSlotSwapRes = VTSCharterSlotSwap.freeUnitCharterSlotSwap(units * 7L + 12L, units * 8L + 6L);
        score += freeUnitCharterSlotSwapRes;
        long roundedPriceCharterSlotSwapRes = VTSCharterSlotSwap.roundedPriceCharterSlotSwap(1241L, 83L, false);
        score += roundedPriceCharterSlotSwapRes;
        String trailCharterSlotSwapWeatherRes = VTSCharterSlotSwapAuditHook.trailCharterSlotSwapWeather("desk", "desk", 2931L, 1387L);
        notes = notes + ("|" + trailCharterSlotSwapWeatherRes);
        long spreadOfCharterSlotSwapRampRes = VTSCharterSlotSwapJob.spreadOfCharterSlotSwapRamp(new ArrayList<>(List.of(units * 1L + 23L, units * 7L + 36L, units * 7L + 28L)));
        score += spreadOfCharterSlotSwapRampRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterSlotSwapRes = VTSCharterSlotSwap.approvalForCharterSlotSwap(units * 6L + 27L, units * 3L + 16L);
        score += approvalForCharterSlotSwapRes;
        long checkCharterSlotSwapStandMaskRes = VTSCharterSlotSwapValidator.checkCharterSlotSwapStandMask(2907L, 2434L);
        score += checkCharterSlotSwapStandMaskRes;
        long smoothCharterSlotSwapDemandRes = VTSCharterSlotSwap.smoothCharterSlotSwapDemand(new ArrayList<>(List.of(13L, 43L, 43L)));
        score += smoothCharterSlotSwapDemandRes;
        String encodeCharterSlotSwapDeiceRes = VTSCharterSlotSwapAdapter.encodeCharterSlotSwapDeice(units * 6L + 19L);
        notes = notes + ("/" + encodeCharterSlotSwapDeiceRes);
        String summaryCharterSlotSwapTowRes = VTSCharterSlotSwapMapper.summaryCharterSlotSwapTow(units * 3L + 15L, (units % 2L) == 1L);
        notes = notes + (";" + summaryCharterSlotSwapTowRes);
        long luhnCharterSlotSwapReferenceRes = VTSCharterSlotSwap.luhnCharterSlotSwapReference(1150L);
        score += luhnCharterSlotSwapReferenceRes;
        long sampledSumCharterSlotSwapGalleyRes = VTSCharterSlotSwapJob.sampledSumCharterSlotSwapGalley(new ArrayList<>(List.of(units * 8L + 2L, units * 6L + 32L, units * 6L + 26L)));
        score += sampledSumCharterSlotSwapGalleyRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterSlotSwapRampRes = VTSCharterSlotSwapAdapter.decodeCharterSlotSwapRamp("TURN");
        score += decodeCharterSlotSwapRampRes;
        boolean reactCharterSlotSwapFareAcceptsRes = VTSCharterSlotSwapHandler.reactCharterSlotSwapFareAccepts("taxi", 410L, 1710L);
        if (reactCharterSlotSwapFareAcceptsRes) score += 2L;
        String encodeCharterSlotSwapSlotRes = VTSCharterSlotSwapAdapter.encodeCharterSlotSwapSlot(727L);
        notes = notes + ("|" + encodeCharterSlotSwapSlotRes);
        String summaryCharterSlotSwapPalletRes = VTSCharterSlotSwapMapper.summaryCharterSlotSwapPallet(units * 1L + 3L, (units % 2L) == 1L);
        notes = notes + ("|" + summaryCharterSlotSwapPalletRes);
        String classifyCharterSlotSwapHoldMemberRes = VTSCharterSlotSwapPolicy.classifyCharterSlotSwapHoldMember(2026L, 2411L, false);
        notes = notes + (";" + classifyCharterSlotSwapHoldMemberRes);
        String gaugeCharterSlotSwapFillRes = VTSCharterSlotSwap.gaugeCharterSlotSwapFill(units * 3L + 15L, units * 1L + 36L);
        notes = notes + (";" + gaugeCharterSlotSwapFillRes);
        long runningBalanceCharterSlotSwapGalleyRes = VTSCharterSlotSwapJob.runningBalanceCharterSlotSwapGalley(new ArrayList<>(List.of(37L, 79L, 58L)), 2918L);
        score += runningBalanceCharterSlotSwapGalleyRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterSlotSwap review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactCharterSlotSwapMileageRes = VTSCharterSlotSwapHandler.reactCharterSlotSwapMileage("activate", 1339L);
        notes = notes + ("," + reactCharterSlotSwapMileageRes);
        double crewDutyHoursCharterSlotSwapCabinRes = VTSCharterSlotSwapCalc.crewDutyHoursCharterSlotSwapCabin((double) units * 3.14 + 29.8, (double) units * 2.3 + 18.7, (double) units * 1.98 + 22.8);
        score += (long) crewDutyHoursCharterSlotSwapCabinRes;
        long grantCharterSlotSwapWithinRes = VTSCharterSlotSwap.grantCharterSlotSwapWithin(2330L, 1841L, 2152L);
        score += grantCharterSlotSwapWithinRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterSlotSwap(String caseId, long units) {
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
