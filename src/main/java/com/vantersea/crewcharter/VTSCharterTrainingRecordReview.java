package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterTrainingRecord: runs every rule and layer of the entity in steps. */
public final class VTSCharterTrainingRecordReview {
    private VTSCharterTrainingRecordReview() {}

    // CharterTrainingRecord review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterTrainingRecordRerouteRes = VTSCharterTrainingRecordMapper.viewCharterTrainingRecordReroute(units * 4L + 31L, units * 7L + 32L);
        notes = notes + ("," + viewCharterTrainingRecordRerouteRes);
        boolean screenCharterTrainingRecordLoadOkRes = VTSCharterTrainingRecordValidator.screenCharterTrainingRecordLoadOk(452L, 972L);
        if (screenCharterTrainingRecordLoadOkRes) score += 1L;
        String exportCharterTrainingRecordUpliftRes = VTSCharterTrainingRecordMapper.exportCharterTrainingRecordUplift(units * 2L + 34L, units * 4L + 13L, "B2");
        notes = notes + ("|" + exportCharterTrainingRecordUpliftRes);
        long quoteCharterTrainingRecordFuelFactorRes = VTSCharterTrainingRecord.quoteCharterTrainingRecordFuelFactor(1699L);
        score += quoteCharterTrainingRecordFuelFactorRes;
        long pointsLoadingCharterTrainingRecordRes = VTSCharterTrainingRecord.pointsLoadingCharterTrainingRecord(units * 4L + 8L, units * 9L + 9L);
        score += pointsLoadingCharterTrainingRecordRes;
        double loadFactorPctCharterTrainingRecordCargoRes = VTSCharterTrainingRecordCalc.loadFactorPctCharterTrainingRecordCargo((double) units * 0.79 + 21.4, (double) units * 1.1 + 23.6);
        score += (long) loadFactorPctCharterTrainingRecordCargoRes;
        String auditCharterTrainingRecordBoardingRes = VTSCharterTrainingRecordAuditHook.auditCharterTrainingRecordBoarding("batch", "ops", 2732L, 720L);
        notes = notes + ("|" + auditCharterTrainingRecordBoardingRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterTrainingRecordRes = VTSCharterTrainingRecord.checkWindowCharterTrainingRecord(300L, 883L, 922L);
        if (checkWindowCharterTrainingRecordRes) score += 3L;
        long netDifferenceCharterTrainingRecordRes = VTSCharterTrainingRecord.netDifferenceCharterTrainingRecord(new ArrayList<>(List.of(units * 6L + 18L, units * 4L + 16L, units * 2L + 28L, units * 5L + 29L, units * 8L + 26L)), new ArrayList<>(List.of(units * 1L + 13L, units * 7L + 40L, units * 2L + 33L)), units * 2L + 21L);
        score += netDifferenceCharterTrainingRecordRes;
        double crewDutyHoursCharterTrainingRecordLoungeRes = VTSCharterTrainingRecordCalc.crewDutyHoursCharterTrainingRecordLounge((double) units * 1.46 + 1.9, (double) units * 1.12 + 12.2, (double) units * 1.5 + 5.6);
        score += (long) crewDutyHoursCharterTrainingRecordLoungeRes;
        double tripFuelKgCharterTrainingRecordMealRes = VTSCharterTrainingRecordCalc.tripFuelKgCharterTrainingRecordMeal((double) units * 2.4 + 19.9, (double) units * 3.23 + 22.2, (double) units * 3.74 + 8.1, (double) units * 0.69 + 16.0);
        score += (long) tripFuelKgCharterTrainingRecordMealRes;
        String windowNowCharterTrainingRecordHoldRes = VTSCharterTrainingRecordSchedule.windowNowCharterTrainingRecordHold(2085L, 816L);
        notes = notes + (";" + windowNowCharterTrainingRecordHoldRes);
        double reserveFuelKgCharterTrainingRecordPalletRes = VTSCharterTrainingRecordCalc.reserveFuelKgCharterTrainingRecordPallet((double) units * 2.87 + 27.4, (double) units * 0.51 + 4.2, (double) units * 2.84 + 13.8);
        score += (long) reserveFuelKgCharterTrainingRecordPalletRes;
        String classifyCharterTrainingRecordTaxiLadderRes = VTSCharterTrainingRecordPolicy.classifyCharterTrainingRecordTaxiLadder(units * 6L + 11L, units * 8L + 26L);
        notes = notes + (";" + classifyCharterTrainingRecordTaxiLadderRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterTrainingRecordHoldVerdictRes = VTSCharterTrainingRecordValidator.vetCharterTrainingRecordHoldVerdict(2885L, 674L);
        notes = notes + ("|" + vetCharterTrainingRecordHoldVerdictRes);
        String negotiateCharterTrainingRecordTaxiRes = VTSCharterTrainingRecordAdapter.negotiateCharterTrainingRecordTaxi(2335L, "KIOSK");
        notes = notes + ("," + negotiateCharterTrainingRecordTaxiRes);
        long parityCharterTrainingRecordRes = VTSCharterTrainingRecord.parityCharterTrainingRecord(794L);
        score += parityCharterTrainingRecordRes;
        long absorbCharterTrainingRecordApronWeightRes = VTSCharterTrainingRecordHandler.absorbCharterTrainingRecordApronWeight("unknown", units * 5L + 14L, units * 1L + 5L);
        score += absorbCharterTrainingRecordApronWeightRes;
        long handleCharterTrainingRecordBagWeightRes = VTSCharterTrainingRecordHandler.handleCharterTrainingRecordBagWeight("expire", units * 9L + 22L, units * 8L + 25L);
        score += handleCharterTrainingRecordBagWeightRes;
        long carryOverCharterTrainingRecordRes = VTSCharterTrainingRecord.carryOverCharterTrainingRecord(999L, 2513L, 1554L);
        score += carryOverCharterTrainingRecordRes;
        long delayCharterTrainingRecordRetryRes = VTSCharterTrainingRecord.delayCharterTrainingRecordRetry(1697L, 2528L, 805L);
        score += delayCharterTrainingRecordRetryRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long forecastCharterTrainingRecordRecentRes = VTSCharterTrainingRecord.forecastCharterTrainingRecordRecent(new ArrayList<>(List.of(57L, 66L, 6L, 9L, 56L)));
        score += forecastCharterTrainingRecordRecentRes;
        long spreadOfCharterTrainingRecordSlotRes = VTSCharterTrainingRecordJob.spreadOfCharterTrainingRecordSlot(new ArrayList<>(List.of(units * 5L + 9L, units * 8L + 22L, units * 3L + 2L, units * 5L + 26L)));
        score += spreadOfCharterTrainingRecordSlotRes;
        String labelCharterTrainingRecordTowRes = VTSCharterTrainingRecordMapper.labelCharterTrainingRecordTow("B2", units * 5L + 11L);
        notes = notes + ("," + labelCharterTrainingRecordTowRes);
        double ancillaryShareCharterTrainingRecordMealRes = VTSCharterTrainingRecordCalc.ancillaryShareCharterTrainingRecordMeal((double) units * 1.16 + 1.8, (double) units * 1.79 + 5.2);
        score += (long) ancillaryShareCharterTrainingRecordMealRes;
        boolean canProcessCharterTrainingRecordRes = VTSCharterTrainingRecord.canProcessCharterTrainingRecord(units * 8L + 13L, units * 2L + 23L, units * 9L + 20L);
        if (canProcessCharterTrainingRecordRes) score += 8L;
        long windowCharterTrainingRecordMeanRes = VTSCharterTrainingRecord.windowCharterTrainingRecordMean(new ArrayList<>(List.of(units * 3L + 8L, units * 3L + 25L, units * 9L + 15L, units * 8L + 7L, units * 8L + 28L)), units * 5L + 18L);
        score += windowCharterTrainingRecordMeanRes;
        double crewDutyHoursCharterTrainingRecordApronRes = VTSCharterTrainingRecordCalc.crewDutyHoursCharterTrainingRecordApron((double) units * 0.85 + 6.5, (double) units * 0.98 + 17.9, (double) units * 0.74 + 5.5);
        score += (long) crewDutyHoursCharterTrainingRecordApronRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterTrainingRecordCabinRes = VTSCharterTrainingRecordJob.collapseRepeatsCharterTrainingRecordCabin(new ArrayList<>(List.of(units * 5L + 20L, units * 2L + 31L, units * 1L + 25L, units * 9L + 25L)));
        score += collapseRepeatsCharterTrainingRecordCabinRes;
        long envelopeSumCharterTrainingRecordUpgradeRes = VTSCharterTrainingRecordAdapter.envelopeSumCharterTrainingRecordUpgrade(new ArrayList<>(List.of(units * 8L + 23L, units * 6L + 40L, units * 3L + 34L, units * 4L + 17L)));
        score += envelopeSumCharterTrainingRecordUpgradeRes;
        long penaltyCharterTrainingRecordDelayRes = VTSCharterTrainingRecord.penaltyCharterTrainingRecordDelay(296L, 1877L);
        score += penaltyCharterTrainingRecordDelayRes;
        boolean absorbCharterTrainingRecordGalleyAcceptsRes = VTSCharterTrainingRecordHandler.absorbCharterTrainingRecordGalleyAccepts("unknown", 2176L, 2343L);
        if (absorbCharterTrainingRecordGalleyAcceptsRes) score += 5L;
        String gradeCharterTrainingRecordFuelScoreRes = VTSCharterTrainingRecordPolicy.gradeCharterTrainingRecordFuelScore(units * 6L + 22L, units * 4L + 34L, units * 9L + 12L);
        notes = notes + ("|" + gradeCharterTrainingRecordFuelScoreRes);
        String severityCharterTrainingRecordSlotRes = VTSCharterTrainingRecordAuditHook.severityCharterTrainingRecordSlot(caseId + "-d", units * 7L + 27L, units * 6L + 35L);
        notes = notes + ("," + severityCharterTrainingRecordSlotRes);
        String labelCharterTrainingRecordDispatchRes = VTSCharterTrainingRecordMapper.labelCharterTrainingRecordDispatch("B2", units * 6L + 8L, units * 9L + 29L);
        notes = notes + (";" + labelCharterTrainingRecordDispatchRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterTrainingRecordTurnRes = VTSCharterTrainingRecordSchedule.nextOpenDayCharterTrainingRecordTurn(2837L, new ArrayList<>(List.of(89L, 21L, 61L)));
        score += nextOpenDayCharterTrainingRecordTurnRes;
        long screenCharterTrainingRecordUpgradeErrorsRes = VTSCharterTrainingRecordValidator.screenCharterTrainingRecordUpgradeErrors(units * 2L + 9L, units * 6L + 37L);
        score += screenCharterTrainingRecordUpgradeErrorsRes;
        long runningBalanceCharterTrainingRecordDispatchRes = VTSCharterTrainingRecordJob.runningBalanceCharterTrainingRecordDispatch(new ArrayList<>(List.of(62L, 29L, 65L, 38L)), 915L);
        score += runningBalanceCharterTrainingRecordDispatchRes;
        double delayCompensationCharterTrainingRecordSlottingRes = VTSCharterTrainingRecordCalc.delayCompensationCharterTrainingRecordSlotting((double) units * 0.84 + 20.5, (double) units * 3.11 + 11.6, (double) units * 3.53 + 27.6, (double) units * 3.63 + 20.5, (double) units * 0.93 + 11.2);
        score += (long) delayCompensationCharterTrainingRecordSlottingRes;
        double loadFactorPctCharterTrainingRecordApronRes = VTSCharterTrainingRecordCalc.loadFactorPctCharterTrainingRecordApron((double) units * 0.58 + 28.9, (double) units * 3.29 + 10.0);
        score += (long) loadFactorPctCharterTrainingRecordApronRes;
        long runningBalanceCharterTrainingRecordHoldRes = VTSCharterTrainingRecordJob.runningBalanceCharterTrainingRecordHold(new ArrayList<>(List.of(2L, 42L, 54L, 29L, 11L)), 331L);
        score += runningBalanceCharterTrainingRecordHoldRes;
        double ancillaryShareCharterTrainingRecordManifestRes = VTSCharterTrainingRecordCalc.ancillaryShareCharterTrainingRecordManifest((double) units * 3.51 + 7.0, (double) units * 3.16 + 5.0);
        score += (long) ancillaryShareCharterTrainingRecordManifestRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCharterTrainingRecordTurnVerdictRes = VTSCharterTrainingRecordValidator.validateCharterTrainingRecordTurnVerdict(units * 3L + 28L, units * 1L + 22L);
        notes = notes + (";" + validateCharterTrainingRecordTurnVerdictRes);
        long bestOfferCharterTrainingRecordRes = VTSCharterTrainingRecord.bestOfferCharterTrainingRecord(658L, 131L, true);
        score += bestOfferCharterTrainingRecordRes;
        String stateOfServiceCharterTrainingRecordRes = VTSCharterTrainingRecord.stateOfServiceCharterTrainingRecord(units * 7L + 22L, units * 9L + 29L);
        notes = notes + ("," + stateOfServiceCharterTrainingRecordRes);
        String encodeCharterTrainingRecordHoldRes = VTSCharterTrainingRecordAdapter.encodeCharterTrainingRecordHold(units * 3L + 6L);
        notes = notes + (";" + encodeCharterTrainingRecordHoldRes);
        String windowNowCharterTrainingRecordBeltRes = VTSCharterTrainingRecordSchedule.windowNowCharterTrainingRecordBelt(units * 3L + 37L, units * 2L + 29L);
        notes = notes + ("," + windowNowCharterTrainingRecordBeltRes);
        String encodeCharterTrainingRecordBagRes = VTSCharterTrainingRecordAdapter.encodeCharterTrainingRecordBag(units * 4L + 10L);
        notes = notes + (";" + encodeCharterTrainingRecordBagRes);
        long roundedPriceCharterTrainingRecordRes = VTSCharterTrainingRecord.roundedPriceCharterTrainingRecord(2341L, 1003L, true);
        score += roundedPriceCharterTrainingRecordRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterTrainingRecordMealAmountRes = VTSCharterTrainingRecordHandler.respondCharterTrainingRecordMealAmount("lounge", 874L, 1304L);
        score += respondCharterTrainingRecordMealAmountRes;
        long nextRunCharterTrainingRecordWeatherRes = VTSCharterTrainingRecordSchedule.nextRunCharterTrainingRecordWeather(570L);
        score += nextRunCharterTrainingRecordWeatherRes;
        long respondCharterTrainingRecordTaxiWeightRes = VTSCharterTrainingRecordHandler.respondCharterTrainingRecordTaxiWeight("unknown", units * 6L + 37L, units * 9L + 6L);
        score += respondCharterTrainingRecordTaxiWeightRes;
        double crewDutyHoursCharterTrainingRecordFuelRes = VTSCharterTrainingRecordCalc.crewDutyHoursCharterTrainingRecordFuel((double) units * 1.48 + 23.6, (double) units * 2.94 + 21.1, (double) units * 1.98 + 20.7);
        score += (long) crewDutyHoursCharterTrainingRecordFuelRes;
        List<Long> tallyBandsCharterTrainingRecordSlotRes = VTSCharterTrainingRecordJob.tallyBandsCharterTrainingRecordSlot(new ArrayList<>(List.of(units * 6L + 26L, units * 5L + 29L, units * 7L + 5L, units * 6L + 13L, units * 6L + 8L)));
        score += tallyBandsCharterTrainingRecordSlotRes.size();
        long collapseRepeatsCharterTrainingRecordRampRes = VTSCharterTrainingRecordJob.collapseRepeatsCharterTrainingRecordRamp(new ArrayList<>(List.of(50L, 50L, 42L, 64L)));
        score += collapseRepeatsCharterTrainingRecordRampRes;
        String labelCharterTrainingRecordMealRes = VTSCharterTrainingRecordMapper.labelCharterTrainingRecordMeal(units * 7L + 2L, units * 4L + 17L);
        notes = notes + (";" + labelCharterTrainingRecordMealRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterTrainingRecordSlotTreeRes = VTSCharterTrainingRecordPolicy.routeCharterTrainingRecordSlotTree(487L, 1295L, 901L);
        notes = notes + ("/" + routeCharterTrainingRecordSlotTreeRes);
        long nextOpenDayCharterTrainingRecordUpliftRes = VTSCharterTrainingRecordSchedule.nextOpenDayCharterTrainingRecordUplift(units * 4L + 12L, new ArrayList<>(List.of(units * 9L + 13L, units * 9L + 40L, units * 8L + 34L)));
        score += nextOpenDayCharterTrainingRecordUpliftRes;
        String labelCharterTrainingRecordApronRes = VTSCharterTrainingRecordMapper.labelCharterTrainingRecordApron(units * 8L + 23L, units * 2L + 11L, "B2");
        notes = notes + ("/" + labelCharterTrainingRecordApronRes);
        String validateCharterTrainingRecordBeltNotesRes = VTSCharterTrainingRecordValidator.validateCharterTrainingRecordBeltNotes(2232L, 1622L);
        notes = notes + ("," + validateCharterTrainingRecordBeltNotesRes);
        String decideCharterTrainingRecordWeatherLadderRes = VTSCharterTrainingRecordPolicy.decideCharterTrainingRecordWeatherLadder(units * 3L + 32L, units * 5L + 12L);
        notes = notes + ("|" + decideCharterTrainingRecordWeatherLadderRes);
        List<Long> tallyBandsCharterTrainingRecordBeltRes = VTSCharterTrainingRecordJob.tallyBandsCharterTrainingRecordBelt(new ArrayList<>(List.of(62L, 58L, 19L, 17L, 43L)));
        score += tallyBandsCharterTrainingRecordBeltRes.size();
        long prorateCharterTrainingRecordDaysRes = VTSCharterTrainingRecord.prorateCharterTrainingRecordDays(units * 1L + 4L, units * 5L + 22L, units * 7L + 40L);
        score += prorateCharterTrainingRecordDaysRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterTrainingRecordHangarRes = VTSCharterTrainingRecordHandler.receiveCharterTrainingRecordHangar("unknown", 2223L);
        notes = notes + ("," + receiveCharterTrainingRecordHangarRes);
        boolean inspectCharterTrainingRecordSlotRes = VTSCharterTrainingRecordValidator.inspectCharterTrainingRecordSlot(968L, 69L);
        if (inspectCharterTrainingRecordSlotRes) score += 2L;
        long modularCharterTrainingRecordKeyRes = VTSCharterTrainingRecord.modularCharterTrainingRecordKey(2399L);
        score += modularCharterTrainingRecordKeyRes;
        long spreadOfCharterTrainingRecordBoardingRes = VTSCharterTrainingRecordJob.spreadOfCharterTrainingRecordBoarding(new ArrayList<>(List.of(units * 3L + 7L, units * 2L + 15L, units * 2L + 10L, units * 9L + 15L, units * 7L + 4L)));
        score += spreadOfCharterTrainingRecordBoardingRes;
        String snapshotCharterTrainingRecordBlockRes = VTSCharterTrainingRecordMapper.snapshotCharterTrainingRecordBlock("A1", units * 6L + 11L, units * 2L + 29L);
        notes = notes + ("," + snapshotCharterTrainingRecordBlockRes);
        long overflowCostCharterTrainingRecordRes = VTSCharterTrainingRecord.overflowCostCharterTrainingRecord(1607L, 2071L);
        score += overflowCostCharterTrainingRecordRes;
        String decideCharterTrainingRecordCrewTreeRes = VTSCharterTrainingRecordPolicy.decideCharterTrainingRecordCrewTree(units * 5L + 29L, units * 4L + 4L, units * 1L + 36L);
        notes = notes + ("/" + decideCharterTrainingRecordCrewTreeRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterTrainingRecordLoadRes = VTSCharterTrainingRecordAdapter.wrapCharterTrainingRecordLoad("TAIL", units * 1L + 13L);
        notes = notes + (";" + wrapCharterTrainingRecordLoadRes);
        String gradeCharterTrainingRecordDispatchRes = VTSCharterTrainingRecordPolicy.gradeCharterTrainingRecordDispatch(units * 7L + 7L, units * 5L + 3L, units * 5L + 28L);
        notes = notes + ("/" + gradeCharterTrainingRecordDispatchRes);
        long spreadOfCharterTrainingRecordWeatherRes = VTSCharterTrainingRecordJob.spreadOfCharterTrainingRecordWeather(new ArrayList<>(List.of(units * 7L + 4L, units * 6L + 17L, units * 7L + 7L, units * 6L + 33L)));
        score += spreadOfCharterTrainingRecordWeatherRes;
        List<Long> tallyBandsCharterTrainingRecordCouponRes = VTSCharterTrainingRecordJob.tallyBandsCharterTrainingRecordCoupon(new ArrayList<>(List.of(units * 8L + 39L, units * 1L + 29L, units * 2L + 23L)));
        score += tallyBandsCharterTrainingRecordCouponRes.size();
        String negotiateCharterTrainingRecordPalletRes = VTSCharterTrainingRecordAdapter.negotiateCharterTrainingRecordPallet(2016L, "SLOTTING");
        notes = notes + ("|" + negotiateCharterTrainingRecordPalletRes);
        String wrapCharterTrainingRecordLoadDispatchRes = VTSCharterTrainingRecordAdapter.wrapCharterTrainingRecordLoadDispatch("SECTOR", 2080L);
        notes = notes + (";" + wrapCharterTrainingRecordLoadDispatchRes);
        long rankCharterTrainingRecordRes = VTSCharterTrainingRecord.rankCharterTrainingRecord(2162L, 17L, 2912L, true);
        score += rankCharterTrainingRecordRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketCharterTrainingRecordRes = VTSCharterTrainingRecord.bucketCharterTrainingRecord(670L, 2881L);
        score += bucketCharterTrainingRecordRes;
        String digestCharterTrainingRecordSectorRes = VTSCharterTrainingRecordMapper.digestCharterTrainingRecordSector(units * 4L + 4L, units * 2L + 5L);
        notes = notes + ("|" + digestCharterTrainingRecordSectorRes);
        String classifyCharterTrainingRecordLoadRes = VTSCharterTrainingRecord.classifyCharterTrainingRecordLoad((double) units * 2.81 + 13.7, (double) units * 2.98 + 18.1, (double) units * 3.91 + 10.8);
        notes = notes + (";" + classifyCharterTrainingRecordLoadRes);
        String windowNowCharterTrainingRecordTowRes = VTSCharterTrainingRecordSchedule.windowNowCharterTrainingRecordTow(units * 3L + 36L, units * 5L + 3L);
        notes = notes + ("," + windowNowCharterTrainingRecordTowRes);
        long averageCharterTrainingRecordWeightedRes = VTSCharterTrainingRecord.averageCharterTrainingRecordWeighted(new ArrayList<>(List.of(82L, 86L, 51L, 9L, 77L)), new ArrayList<>(List.of(15L, 15L, 87L, 11L, 73L)));
        score += averageCharterTrainingRecordWeightedRes;
        String judgeCharterTrainingRecordBagTreeRes = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordBagTree(units * 9L + 28L, units * 7L + 3L, units * 4L + 20L);
        notes = notes + (";" + judgeCharterTrainingRecordBagTreeRes);
        String validateCharterTrainingRecordTaxiVerdictRes = VTSCharterTrainingRecordValidator.validateCharterTrainingRecordTaxiVerdict(2769L, 555L);
        notes = notes + ("/" + validateCharterTrainingRecordTaxiVerdictRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterTrainingRecordKioskRes = VTSCharterTrainingRecordAdapter.envelopeSumCharterTrainingRecordKiosk(new ArrayList<>(List.of(units * 6L + 11L, units * 7L + 37L, units * 2L + 1L, units * 9L + 7L, units * 4L + 7L)));
        score += envelopeSumCharterTrainingRecordKioskRes;
        long missedRunsCharterTrainingRecordDispatchRes = VTSCharterTrainingRecordSchedule.missedRunsCharterTrainingRecordDispatch(2301L, 2289L);
        score += missedRunsCharterTrainingRecordDispatchRes;
        long nextOpenDayCharterTrainingRecordManifestRes = VTSCharterTrainingRecordSchedule.nextOpenDayCharterTrainingRecordManifest(1829L, new ArrayList<>(List.of(88L, 85L, 83L, 76L, 30L)));
        score += nextOpenDayCharterTrainingRecordManifestRes;
        String judgeCharterTrainingRecordSectorScoreRes = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordSectorScore(units * 5L + 39L, units * 5L + 30L, units * 1L + 6L);
        notes = notes + ("/" + judgeCharterTrainingRecordSectorScoreRes);
        double delayCompensationCharterTrainingRecordBoardingRes = VTSCharterTrainingRecordCalc.delayCompensationCharterTrainingRecordBoarding((double) units * 1.01 + 4.2, (double) units * 2.54 + 25.3, (double) units * 2.74 + 10.0, (double) units * 1.27 + 10.8, (double) units * 2.72 + 6.4);
        score += (long) delayCompensationCharterTrainingRecordBoardingRes;
        boolean isEligibleCharterTrainingRecordRes = VTSCharterTrainingRecord.isEligibleCharterTrainingRecord(2307L, 2231L, 469L);
        if (isEligibleCharterTrainingRecordRes) score += 4L;
        long longestStreakCharterTrainingRecordSlotRes = VTSCharterTrainingRecordJob.longestStreakCharterTrainingRecordSlot(new ArrayList<>(List.of(22L, 50L, 66L, 47L, 62L)), 2469L);
        score += longestStreakCharterTrainingRecordSlotRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterTrainingRecordTaxiTreeRes = VTSCharterTrainingRecordPolicy.classifyCharterTrainingRecordTaxiTree(units * 6L + 28L, units * 7L + 10L, units * 1L + 26L);
        notes = notes + (";" + classifyCharterTrainingRecordTaxiTreeRes);
        String gradeCharterTrainingRecordBlockLadderRes = VTSCharterTrainingRecordPolicy.gradeCharterTrainingRecordBlockLadder(541L, 1670L);
        notes = notes + ("|" + gradeCharterTrainingRecordBlockLadderRes);
        boolean isDueCharterTrainingRecordSectorRes = VTSCharterTrainingRecordSchedule.isDueCharterTrainingRecordSector(2979L, 130L, 122L);
        if (isDueCharterTrainingRecordSectorRes) score += 8L;
        String judgeCharterTrainingRecordSlotMemberRes = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordSlotMember(2867L, 1445L, false);
        notes = notes + ("/" + judgeCharterTrainingRecordSlotMemberRes);
        String decideCharterTrainingRecordFuelRes = VTSCharterTrainingRecordPolicy.decideCharterTrainingRecordFuel(1231L, 64L, 1074L);
        notes = notes + (";" + decideCharterTrainingRecordFuelRes);
        boolean flagRepeatCharterTrainingRecordRes = VTSCharterTrainingRecord.flagRepeatCharterTrainingRecord(new ArrayList<>(List.of(43L, 24L, 75L)), 2371L, 1059L);
        if (flagRepeatCharterTrainingRecordRes) score += 4L;
        long spreadOfCharterTrainingRecordBeltRes = VTSCharterTrainingRecordJob.spreadOfCharterTrainingRecordBelt(new ArrayList<>(List.of(units * 7L + 24L, units * 6L + 11L, units * 8L + 23L)));
        score += spreadOfCharterTrainingRecordBeltRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterTrainingRecordDeiceRes = VTSCharterTrainingRecordJob.chunkByLoadCharterTrainingRecordDeice(new ArrayList<>(List.of(83L, 84L, 52L, 65L)), 2419L);
        score += chunkByLoadCharterTrainingRecordDeiceRes.size();
        String stampCharterTrainingRecordCouponRes = VTSCharterTrainingRecordAuditHook.stampCharterTrainingRecordCoupon(caseId + "-c", caseId + "-d", units * 1L + 8L, units * 6L + 33L);
        notes = notes + ("|" + stampCharterTrainingRecordCouponRes);
        long luhnCharterTrainingRecordReferenceRes = VTSCharterTrainingRecord.luhnCharterTrainingRecordReference(units * 6L + 31L);
        score += luhnCharterTrainingRecordReferenceRes;
        long nearestCharterTrainingRecordPointRes = VTSCharterTrainingRecord.nearestCharterTrainingRecordPoint(units * 5L + 10L, new ArrayList<>(List.of(units * 9L + 3L, units * 5L + 28L, units * 1L + 14L, units * 9L + 13L)));
        score += nearestCharterTrainingRecordPointRes;
        long checkDigitCharterTrainingRecordRes = VTSCharterTrainingRecord.checkDigitCharterTrainingRecord(1197L);
        score += checkDigitCharterTrainingRecordRes;
        long reactCharterTrainingRecordSectorAmountRes = VTSCharterTrainingRecordHandler.reactCharterTrainingRecordSectorAmount("unknown", 2721L, 1422L);
        score += reactCharterTrainingRecordSectorAmountRes;
        String checkCharterTrainingRecordHoldNotesRes = VTSCharterTrainingRecordValidator.checkCharterTrainingRecordHoldNotes(1718L, 143L);
        notes = notes + (";" + checkCharterTrainingRecordHoldNotesRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterTrainingRecordBagRes = VTSCharterTrainingRecordValidator.vetCharterTrainingRecordBag(101L, 2533L);
        if (vetCharterTrainingRecordBagRes) score += 7L;
        long runningBalanceCharterTrainingRecordCouponRes = VTSCharterTrainingRecordJob.runningBalanceCharterTrainingRecordCoupon(new ArrayList<>(List.of(49L, 47L, 24L, 83L)), 149L);
        score += runningBalanceCharterTrainingRecordCouponRes;
        String digestCharterTrainingRecordTowRes = VTSCharterTrainingRecordMapper.digestCharterTrainingRecordTow(units * 2L + 8L, "", units * 3L + 28L);
        notes = notes + (";" + digestCharterTrainingRecordTowRes);
        String absorbCharterTrainingRecordApronRes = VTSCharterTrainingRecordHandler.absorbCharterTrainingRecordApron("miss", units * 8L + 31L);
        notes = notes + ("|" + absorbCharterTrainingRecordApronRes);
        double reserveFuelKgCharterTrainingRecordFareRes = VTSCharterTrainingRecordCalc.reserveFuelKgCharterTrainingRecordFare((double) units * 2.33 + 28.8, (double) units * 3.15 + 13.1, (double) units * 1.03 + 15.8);
        score += (long) reserveFuelKgCharterTrainingRecordFareRes;
        long longestStreakCharterTrainingRecordDeiceRes = VTSCharterTrainingRecordJob.longestStreakCharterTrainingRecordDeice(new ArrayList<>(List.of(47L, 44L, 33L)), 2110L);
        score += longestStreakCharterTrainingRecordDeiceRes;
        String negotiateCharterTrainingRecordApronRes = VTSCharterTrainingRecordAdapter.negotiateCharterTrainingRecordApron(852L, "TOW");
        notes = notes + ("/" + negotiateCharterTrainingRecordApronRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterTrainingRecordCouponErrorsRes = VTSCharterTrainingRecordValidator.vetCharterTrainingRecordCouponErrors(units * 1L + 39L, units * 1L + 37L);
        score += vetCharterTrainingRecordCouponErrorsRes;
        long routeApprovalCharterTrainingRecordRes = VTSCharterTrainingRecord.routeApprovalCharterTrainingRecord(1659L, 2330L);
        score += routeApprovalCharterTrainingRecordRes;
        boolean receiveCharterTrainingRecordStandAcceptsRes = VTSCharterTrainingRecordHandler.receiveCharterTrainingRecordStandAccepts("attend", units * 2L + 36L, units * 2L + 40L);
        if (receiveCharterTrainingRecordStandAcceptsRes) score += 1L;
        long sampledSumCharterTrainingRecordSlottingRes = VTSCharterTrainingRecordJob.sampledSumCharterTrainingRecordSlotting(new ArrayList<>(List.of(74L, 42L, 37L)));
        score += sampledSumCharterTrainingRecordSlottingRes;
        String digestCharterTrainingRecordTurnRes = VTSCharterTrainingRecordMapper.digestCharterTrainingRecordTurn(units * 7L + 40L, "A1");
        notes = notes + ("," + digestCharterTrainingRecordTurnRes);
        long nextOpenDayCharterTrainingRecordSlottingRes = VTSCharterTrainingRecordSchedule.nextOpenDayCharterTrainingRecordSlotting(2569L, new ArrayList<>(List.of(83L, 76L, 31L, 58L)));
        score += nextOpenDayCharterTrainingRecordSlottingRes;
        String judgeCharterTrainingRecordConnectLadderRes = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordConnectLadder(961L, 2356L);
        notes = notes + ("," + judgeCharterTrainingRecordConnectLadderRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterTrainingRecordCouponRes = VTSCharterTrainingRecordAuditHook.checkpointCharterTrainingRecordCoupon("agent", 1714L);
        notes = notes + ("/" + checkpointCharterTrainingRecordCouponRes);
        long steadyBandCharterTrainingRecordRes = VTSCharterTrainingRecord.steadyBandCharterTrainingRecord(units * 9L + 31L, units * 7L + 10L);
        score += steadyBandCharterTrainingRecordRes;
        String judgeCharterTrainingRecordMealScoreRes = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordMealScore(units * 7L + 4L, units * 1L + 10L, units * 7L + 18L);
        notes = notes + (";" + judgeCharterTrainingRecordMealScoreRes);
        String rateCharterTrainingRecordRampMemberRes = VTSCharterTrainingRecordPolicy.rateCharterTrainingRecordRampMember(2392L, 1069L, true);
        notes = notes + ("|" + rateCharterTrainingRecordRampMemberRes);
        String exportCharterTrainingRecordCargoRes = VTSCharterTrainingRecordMapper.exportCharterTrainingRecordCargo(units * 6L + 14L, "", units * 6L + 12L);
        notes = notes + (";" + exportCharterTrainingRecordCargoRes);
        String rateCharterTrainingRecordSlottingMemberRes = VTSCharterTrainingRecordPolicy.rateCharterTrainingRecordSlottingMember(2976L, 1885L, true);
        notes = notes + (";" + rateCharterTrainingRecordSlottingMemberRes);
        long receiveCharterTrainingRecordMealAmountRes = VTSCharterTrainingRecordHandler.receiveCharterTrainingRecordMealAmount("miss", 754L, 531L);
        score += receiveCharterTrainingRecordMealAmountRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterTrainingRecordSlotDispatchRes = VTSCharterTrainingRecordJob.tallyBandsCharterTrainingRecordSlotDispatch(new ArrayList<>(List.of(units * 5L + 11L, units * 8L + 19L, units * 8L + 25L, units * 8L + 34L, units * 6L + 2L)));
        score += tallyBandsCharterTrainingRecordSlotDispatchRes.size();
        long runningBalanceCharterTrainingRecordLoungeRes = VTSCharterTrainingRecordJob.runningBalanceCharterTrainingRecordLounge(new ArrayList<>(List.of(84L, 37L, 26L, 44L, 34L)), 822L);
        score += runningBalanceCharterTrainingRecordLoungeRes;
        long nextRunCharterTrainingRecordBoardingRes = VTSCharterTrainingRecordSchedule.nextRunCharterTrainingRecordBoarding(134L);
        score += nextRunCharterTrainingRecordBoardingRes;
        String severityCharterTrainingRecordPalletRes = VTSCharterTrainingRecordAuditHook.severityCharterTrainingRecordPallet("ops", 1729L, 1197L);
        notes = notes + ("/" + severityCharterTrainingRecordPalletRes);
        boolean screenCharterTrainingRecordBagRes = VTSCharterTrainingRecordValidator.screenCharterTrainingRecordBag(80L, 460L);
        if (screenCharterTrainingRecordBagRes) score += 7L;
        boolean enforceCharterTrainingRecordLimitRes = VTSCharterTrainingRecord.enforceCharterTrainingRecordLimit(22.7, 78.5, 76.9);
        if (enforceCharterTrainingRecordLimitRes) score += 5L;
        long bandIndexCharterTrainingRecordRes = VTSCharterTrainingRecord.bandIndexCharterTrainingRecord(63L, new ArrayList<>(List.of(8L, 77L, 8L, 61L)));
        score += bandIndexCharterTrainingRecordRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterTrainingRecordTowRes = VTSCharterTrainingRecordAdapter.wrapCharterTrainingRecordTow("TAIL", units * 2L + 36L);
        notes = notes + ("/" + wrapCharterTrainingRecordTowRes);
        double reserveFuelKgCharterTrainingRecordDispatchRes = VTSCharterTrainingRecordCalc.reserveFuelKgCharterTrainingRecordDispatch((double) units * 2.14 + 16.8, (double) units * 0.62 + 13.8, (double) units * 1.26 + 28.0);
        score += (long) reserveFuelKgCharterTrainingRecordDispatchRes;
        String wrapCharterTrainingRecordMealRes = VTSCharterTrainingRecordAdapter.wrapCharterTrainingRecordMeal("BOARDING", units * 7L + 8L);
        notes = notes + ("/" + wrapCharterTrainingRecordMealRes);
        double delayCompensationCharterTrainingRecordRadarRes = VTSCharterTrainingRecordCalc.delayCompensationCharterTrainingRecordRadar((double) units * 3.1 + 5.1, (double) units * 1.92 + 5.6, (double) units * 2.16 + 26.8, (double) units * 1.5 + 5.1, (double) units * 3.64 + 6.5);
        score += (long) delayCompensationCharterTrainingRecordRadarRes;
        String encodeCharterTrainingRecordApronRes = VTSCharterTrainingRecordAdapter.encodeCharterTrainingRecordApron(106L);
        notes = notes + (";" + encodeCharterTrainingRecordApronRes);
        long approvalForCharterTrainingRecordRes = VTSCharterTrainingRecord.approvalForCharterTrainingRecord(314L, 2010L);
        score += approvalForCharterTrainingRecordRes;
        long checkCharterTrainingRecordCargoErrorsRes = VTSCharterTrainingRecordValidator.checkCharterTrainingRecordCargoErrors(units * 6L + 25L, units * 6L + 35L);
        score += checkCharterTrainingRecordCargoErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeCharterTrainingRecordFillRes = VTSCharterTrainingRecord.gaugeCharterTrainingRecordFill(1609L, 1441L);
        notes = notes + ("|" + gaugeCharterTrainingRecordFillRes);
        boolean absorbCharterTrainingRecordRadarAcceptsRes = VTSCharterTrainingRecordHandler.absorbCharterTrainingRecordRadarAccepts("hangar", 33L, 2216L);
        if (absorbCharterTrainingRecordRadarAcceptsRes) score += 6L;
        double reserveFuelKgCharterTrainingRecordSlottingRes = VTSCharterTrainingRecordCalc.reserveFuelKgCharterTrainingRecordSlotting((double) units * 3.48 + 15.6, (double) units * 3.54 + 8.2, (double) units * 2.31 + 27.7);
        score += (long) reserveFuelKgCharterTrainingRecordSlottingRes;
        long validateCharterTrainingRecordConnectErrorsRes = VTSCharterTrainingRecordValidator.validateCharterTrainingRecordConnectErrors(1793L, 2434L);
        score += validateCharterTrainingRecordConnectErrorsRes;
        String checkCharterTrainingRecordManifestVerdictRes = VTSCharterTrainingRecordValidator.checkCharterTrainingRecordManifestVerdict(units * 9L + 16L, units * 6L + 10L);
        notes = notes + ("|" + checkCharterTrainingRecordManifestVerdictRes);
        long ageCharterTrainingRecordRes = VTSCharterTrainingRecord.ageCharterTrainingRecord(units * 8L + 11L, units * 6L + 17L);
        score += ageCharterTrainingRecordRes;
        String calendarCharterTrainingRecordRes = VTSCharterTrainingRecord.calendarCharterTrainingRecord(units * 7L + 14L, units * 4L + 30L);
        notes = notes + ("/" + calendarCharterTrainingRecordRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterTrainingRecordOutlookRes = VTSCharterTrainingRecord.trendCharterTrainingRecordOutlook(new ArrayList<>(List.of(42L, 13L, 68L, 68L, 86L)), 1329L);
        score += trendCharterTrainingRecordOutlookRes;
        long headroomCharterTrainingRecordRes = VTSCharterTrainingRecord.headroomCharterTrainingRecord(1671L, 2600L);
        score += headroomCharterTrainingRecordRes;
        long interpolateCharterTrainingRecordRes = VTSCharterTrainingRecord.interpolateCharterTrainingRecord(124L);
        score += interpolateCharterTrainingRecordRes;
        long weighCharterTrainingRecordAgingRes = VTSCharterTrainingRecord.weighCharterTrainingRecordAging(units * 8L + 8L, units * 5L + 32L);
        score += weighCharterTrainingRecordAgingRes;
        List<Long> chunkByLoadCharterTrainingRecordGalleyRes = VTSCharterTrainingRecordJob.chunkByLoadCharterTrainingRecordGalley(new ArrayList<>(List.of(84L, 45L, 54L, 10L)), 1889L);
        score += chunkByLoadCharterTrainingRecordGalleyRes.size();
        long decodeCharterTrainingRecordBeltRes = VTSCharterTrainingRecordAdapter.decodeCharterTrainingRecordBelt("MILEAGE");
        score += decodeCharterTrainingRecordBeltRes;
        double tripFuelKgCharterTrainingRecordHangarRes = VTSCharterTrainingRecordCalc.tripFuelKgCharterTrainingRecordHangar((double) units * 3.85 + 22.3, (double) units * 3.6 + 3.0, (double) units * 3.49 + 6.1, (double) units * 2.0 + 3.0);
        score += (long) tripFuelKgCharterTrainingRecordHangarRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCharterTrainingRecordHangarAcceptsRes = VTSCharterTrainingRecordHandler.receiveCharterTrainingRecordHangarAccepts("attend", units * 1L + 13L, units * 1L + 18L);
        if (receiveCharterTrainingRecordHangarAcceptsRes) score += 3L;
        long collapseRepeatsCharterTrainingRecordMealRes = VTSCharterTrainingRecordJob.collapseRepeatsCharterTrainingRecordMeal(new ArrayList<>(List.of(units * 6L + 23L, units * 7L + 6L, units * 8L + 6L)));
        score += collapseRepeatsCharterTrainingRecordMealRes;
        long splitCharterTrainingRecordLevyRes = VTSCharterTrainingRecord.splitCharterTrainingRecordLevy(1133L, 1025L, 719L);
        score += splitCharterTrainingRecordLevyRes;
        String windowNowCharterTrainingRecordManifestRes = VTSCharterTrainingRecordSchedule.windowNowCharterTrainingRecordManifest(units * 3L + 6L, units * 2L + 38L);
        notes = notes + ("|" + windowNowCharterTrainingRecordManifestRes);
        String routeCharterTrainingRecordManifestMemberRes = VTSCharterTrainingRecordPolicy.routeCharterTrainingRecordManifestMember(units * 5L + 13L, units * 5L + 14L, (units % 2L) == 0L);
        notes = notes + ("/" + routeCharterTrainingRecordManifestMemberRes);
        long envelopeSumCharterTrainingRecordBeltRes = VTSCharterTrainingRecordAdapter.envelopeSumCharterTrainingRecordBelt(new ArrayList<>(List.of(units * 9L + 16L, units * 2L + 37L, units * 9L + 5L, units * 9L + 8L)));
        score += envelopeSumCharterTrainingRecordBeltRes;
        List<Long> chunkByLoadCharterTrainingRecordLoadRes = VTSCharterTrainingRecordJob.chunkByLoadCharterTrainingRecordLoad(new ArrayList<>(List.of(units * 5L + 5L, units * 9L + 31L, units * 8L + 30L, units * 1L + 15L)), units * 3L + 34L);
        score += chunkByLoadCharterTrainingRecordLoadRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterTrainingRecordMealRes = VTSCharterTrainingRecordAuditHook.severityCharterTrainingRecordMeal("ops", 951L, 2353L);
        notes = notes + ("|" + severityCharterTrainingRecordMealRes);
        double crewDutyHoursCharterTrainingRecordRerouteRes = VTSCharterTrainingRecordCalc.crewDutyHoursCharterTrainingRecordReroute((double) units * 1.87 + 19.6, (double) units * 1.84 + 26.2, (double) units * 2.51 + 29.0);
        score += (long) crewDutyHoursCharterTrainingRecordRerouteRes;
        String severityCharterTrainingRecordTurnRes = VTSCharterTrainingRecordAuditHook.severityCharterTrainingRecordTurn("ops", 897L, 1625L);
        notes = notes + ("|" + severityCharterTrainingRecordTurnRes);
        boolean checkCharterTrainingRecordLoungeOkRes = VTSCharterTrainingRecordValidator.checkCharterTrainingRecordLoungeOk(2846L, 2897L);
        if (checkCharterTrainingRecordLoungeOkRes) score += 8L;
        String trailCharterTrainingRecordConnectRes = VTSCharterTrainingRecordAuditHook.trailCharterTrainingRecordConnect("agent", "agent", 915L, 1543L);
        notes = notes + ("," + trailCharterTrainingRecordConnectRes);
        String labelCharterTrainingRecordLoungeRes = VTSCharterTrainingRecordMapper.labelCharterTrainingRecordLounge(units * 8L + 11L, units * 7L + 30L);
        notes = notes + ("," + labelCharterTrainingRecordLoungeRes);
        long checkCharterTrainingRecordSectorMaskRes = VTSCharterTrainingRecordValidator.checkCharterTrainingRecordSectorMask(units * 3L + 23L, units * 2L + 36L);
        score += checkCharterTrainingRecordSectorMaskRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterTrainingRecord review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterTrainingRecordUpgradeNotesRes = VTSCharterTrainingRecordValidator.vetCharterTrainingRecordUpgradeNotes(1110L, 1676L);
        notes = notes + ("/" + vetCharterTrainingRecordUpgradeNotesRes);
        String respondCharterTrainingRecordSlotRes = VTSCharterTrainingRecordHandler.respondCharterTrainingRecordSlot("miss", 2432L);
        notes = notes + ("," + respondCharterTrainingRecordSlotRes);
        List<Long> tallyBandsCharterTrainingRecordPushbackRes = VTSCharterTrainingRecordJob.tallyBandsCharterTrainingRecordPushback(new ArrayList<>(List.of(units * 9L + 27L, units * 6L + 17L, units * 7L + 16L)));
        score += tallyBandsCharterTrainingRecordPushbackRes.size();
        long respondCharterTrainingRecordUpliftAmountRes = VTSCharterTrainingRecordHandler.respondCharterTrainingRecordUpliftAmount("miss", 2602L, 1823L);
        score += respondCharterTrainingRecordUpliftAmountRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterTrainingRecord(String caseId, long units) {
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
