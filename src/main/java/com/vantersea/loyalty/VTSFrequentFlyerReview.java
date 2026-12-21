package com.vantersea.loyalty;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one FrequentFlyer: runs every rule and layer of the entity in steps. */
public final class VTSFrequentFlyerReview {
    private VTSFrequentFlyerReview() {}

    // FrequentFlyer review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long nearestFrequentFlyerPointRes = VTSFrequentFlyer.nearestFrequentFlyerPoint(units * 5L + 32L, new ArrayList<>(List.of(units * 3L + 39L, units * 1L + 8L, units * 3L + 31L, units * 9L + 6L)));
        score += nearestFrequentFlyerPointRes;
        long collapseRepeatsFrequentFlyerDispatchRes = VTSFrequentFlyerJob.collapseRepeatsFrequentFlyerDispatch(new ArrayList<>(List.of(39L, 62L, 23L, 89L)));
        score += collapseRepeatsFrequentFlyerDispatchRes;
        String hysteresisFrequentFlyerRes = VTSFrequentFlyer.hysteresisFrequentFlyer(units * 9L + 21L, caseId + "-c");
        notes = notes + ("/" + hysteresisFrequentFlyerRes);
        String decideFrequentFlyerTowLadderRes = VTSFrequentFlyerPolicy.decideFrequentFlyerTowLadder(units * 6L + 29L, units * 8L + 40L);
        notes = notes + ("," + decideFrequentFlyerTowLadderRes);
        long excessFrequentFlyerUpliftRes = VTSFrequentFlyerJob.excessFrequentFlyerUplift(new ArrayList<>(List.of(units * 2L + 37L, units * 2L + 22L, units * 3L + 11L)), units * 8L + 9L);
        score += excessFrequentFlyerUpliftRes;
        String decideFrequentFlyerUpgradeLadderRes = VTSFrequentFlyerPolicy.decideFrequentFlyerUpgradeLadder(2279L, 161L);
        notes = notes + ("," + decideFrequentFlyerUpgradeLadderRes);
        double crewDutyHoursFrequentFlyerDeiceRes = VTSFrequentFlyerCalc.crewDutyHoursFrequentFlyerDeice((double) units * 2.83 + 9.4, (double) units * 1.44 + 25.6, (double) units * 0.72 + 19.7);
        score += (long) crewDutyHoursFrequentFlyerDeiceRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForFrequentFlyerRes = VTSFrequentFlyer.slotForFrequentFlyer(units * 4L + 23L, units * 7L + 23L);
        notes = notes + ("/" + slotForFrequentFlyerRes);
        String wrapFrequentFlyerBoardingRes = VTSFrequentFlyerAdapter.wrapFrequentFlyerBoarding("CONNECT", 2202L);
        notes = notes + ("|" + wrapFrequentFlyerBoardingRes);
        long bucketFrequentFlyerRes = VTSFrequentFlyer.bucketFrequentFlyer(units * 9L + 37L, units * 3L + 39L);
        score += bucketFrequentFlyerRes;
        long modularFrequentFlyerKeyRes = VTSFrequentFlyer.modularFrequentFlyerKey(1952L);
        score += modularFrequentFlyerKeyRes;
        long receiveFrequentFlyerPalletAmountSlottingRes = VTSFrequentFlyerHandler.receiveFrequentFlyerPalletAmountSlotting("lapse", 1435L, 2717L);
        score += receiveFrequentFlyerPalletAmountSlottingRes;
        String gaugeFrequentFlyerFillRes = VTSFrequentFlyer.gaugeFrequentFlyerFill(units * 6L + 37L, units * 6L + 26L);
        notes = notes + ("," + gaugeFrequentFlyerFillRes);
        long forecastFrequentFlyerRecentRes = VTSFrequentFlyer.forecastFrequentFlyerRecent(new ArrayList<>(List.of(62L, 26L, 50L, 6L, 19L)));
        score += forecastFrequentFlyerRecentRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgFrequentFlyerBeltRes = VTSFrequentFlyerCalc.takeoffMassKgFrequentFlyerBelt((double) units * 1.72 + 28.7, (double) units * 0.87 + 15.7, (double) units * 2.67 + 14.7, (double) units * 3.03 + 16.4);
        score += (long) takeoffMassKgFrequentFlyerBeltRes;
        String exportFrequentFlyerKioskRes = VTSFrequentFlyerMapper.exportFrequentFlyerKiosk(units * 8L + 33L, "B2", units * 5L + 30L);
        notes = notes + ("," + exportFrequentFlyerKioskRes);
        boolean checkWindowFrequentFlyerRes = VTSFrequentFlyer.checkWindowFrequentFlyer(2190L, 2210L, 2731L);
        if (checkWindowFrequentFlyerRes) score += 7L;
        String viewFrequentFlyerDeiceRes = VTSFrequentFlyerMapper.viewFrequentFlyerDeice(units * 7L + 26L, "A1");
        notes = notes + ("/" + viewFrequentFlyerDeiceRes);
        String wrapFrequentFlyerLoungeRes = VTSFrequentFlyerAdapter.wrapFrequentFlyerLounge("??", 2767L);
        notes = notes + ("/" + wrapFrequentFlyerLoungeRes);
        double crewDutyHoursFrequentFlyerUpgradeRes = VTSFrequentFlyerCalc.crewDutyHoursFrequentFlyerUpgrade((double) units * 2.85 + 21.6, (double) units * 1.38 + 1.4, (double) units * 3.27 + 11.3);
        score += (long) crewDutyHoursFrequentFlyerUpgradeRes;
        String auditFrequentFlyerBoardingRes = VTSFrequentFlyerAuditHook.auditFrequentFlyerBoarding("desk", "ops", 461L, 653L);
        notes = notes + ("|" + auditFrequentFlyerBoardingRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeFrequentFlyerCouponRes = VTSFrequentFlyerAdapter.decodeFrequentFlyerCoupon("RADAR");
        score += decodeFrequentFlyerCouponRes;
        long checkFrequentFlyerLoungeErrorsRes = VTSFrequentFlyerValidator.checkFrequentFlyerLoungeErrors(units * 8L + 20L, units * 1L + 13L);
        score += checkFrequentFlyerLoungeErrorsRes;
        long envelopeSumFrequentFlyerUpgradeRes = VTSFrequentFlyerAdapter.envelopeSumFrequentFlyerUpgrade(new ArrayList<>(List.of(27L, 44L, 39L)));
        score += envelopeSumFrequentFlyerUpgradeRes;
        List<Long> spreadFrequentFlyerRes = VTSFrequentFlyer.spreadFrequentFlyer(1606L, new ArrayList<>(List.of(90L, 81L, 76L, 77L, 16L)));
        score += spreadFrequentFlyerRes.size();
        long unmatchedFrequentFlyerRes = VTSFrequentFlyer.unmatchedFrequentFlyer(new ArrayList<>(List.of(35L, 41L, 31L)), new ArrayList<>(List.of(7L, 75L, 27L)), 246L);
        score += unmatchedFrequentFlyerRes;
        long apportionFrequentFlyerRes = VTSFrequentFlyer.apportionFrequentFlyer(190L, 617L, 1681L);
        score += apportionFrequentFlyerRes;
        long collapseRepeatsFrequentFlyerUpgradeRes = VTSFrequentFlyerJob.collapseRepeatsFrequentFlyerUpgrade(new ArrayList<>(List.of(units * 7L + 25L, units * 9L + 26L, units * 6L + 25L, units * 3L + 35L, units * 6L + 22L)));
        score += collapseRepeatsFrequentFlyerUpgradeRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceFrequentFlyerPaxRes = VTSFrequentFlyerJob.runningBalanceFrequentFlyerPax(new ArrayList<>(List.of(83L, 55L, 29L, 68L)), 2492L);
        score += runningBalanceFrequentFlyerPaxRes;
        String settledStateFrequentFlyerRes = VTSFrequentFlyer.settledStateFrequentFlyer(new ArrayList<>(List.of(units * 2L + 9L, units * 3L + 39L, units * 9L + 28L, units * 1L + 7L)));
        notes = notes + (";" + settledStateFrequentFlyerRes);
        double loadFactorPctFrequentFlyerMealRes = VTSFrequentFlyerCalc.loadFactorPctFrequentFlyerMeal((double) units * 0.53 + 27.4, (double) units * 3.61 + 15.8);
        score += (long) loadFactorPctFrequentFlyerMealRes;
        String trailFrequentFlyerTaxiRes = VTSFrequentFlyerAuditHook.trailFrequentFlyerTaxi(caseId + "-d", caseId + "-a", units * 4L + 23L, units * 4L + 12L);
        notes = notes + ("," + trailFrequentFlyerTaxiRes);
        double yieldPerMileFrequentFlyerMealRes = VTSFrequentFlyerCalc.yieldPerMileFrequentFlyerMeal((double) units * 3.84 + 8.8, (double) units * 2.93 + 10.7);
        score += (long) yieldPerMileFrequentFlyerMealRes;
        long excessFrequentFlyerSectorRes = VTSFrequentFlyerJob.excessFrequentFlyerSector(new ArrayList<>(List.of(units * 7L + 10L, units * 7L + 27L, units * 4L + 13L, units * 8L + 36L, units * 1L + 30L)), units * 3L + 21L);
        score += excessFrequentFlyerSectorRes;
        String handleFrequentFlyerManifestRes = VTSFrequentFlyerHandler.handleFrequentFlyerManifest("lapse", units * 9L + 31L);
        notes = notes + ("|" + handleFrequentFlyerManifestRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleFrequentFlyerHoldWeightRes = VTSFrequentFlyerHandler.handleFrequentFlyerHoldWeight("upgrade", units * 3L + 19L, units * 7L + 30L);
        score += handleFrequentFlyerHoldWeightRes;
        List<Long> chunkByLoadFrequentFlyerCrewRes = VTSFrequentFlyerJob.chunkByLoadFrequentFlyerCrew(new ArrayList<>(List.of(units * 2L + 17L, units * 1L + 23L, units * 8L + 27L, units * 5L + 10L)), units * 1L + 21L);
        score += chunkByLoadFrequentFlyerCrewRes.size();
        long decodeFrequentFlyerMealRes = VTSFrequentFlyerAdapter.decodeFrequentFlyerMeal("WEATHER");
        score += decodeFrequentFlyerMealRes;
        long handleFrequentFlyerApronWeightRes = VTSFrequentFlyerHandler.handleFrequentFlyerApronWeight("fare", 2674L, 2775L);
        score += handleFrequentFlyerApronWeightRes;
        long excessFrequentFlyerTailRes = VTSFrequentFlyerJob.excessFrequentFlyerTail(new ArrayList<>(List.of(5L, 43L, 50L, 10L, 8L)), 174L);
        score += excessFrequentFlyerTailRes;
        boolean isDueFrequentFlyerHoldRes = VTSFrequentFlyerSchedule.isDueFrequentFlyerHold(679L, 1376L, 2059L);
        if (isDueFrequentFlyerHoldRes) score += 1L;
        long missedRunsFrequentFlyerCrewRes = VTSFrequentFlyerSchedule.missedRunsFrequentFlyerCrew(450L, 2519L);
        score += missedRunsFrequentFlyerCrewRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalFrequentFlyerRes = VTSFrequentFlyer.routeApprovalFrequentFlyer(units * 8L + 5L, units * 8L + 23L);
        score += routeApprovalFrequentFlyerRes;
        String decideFrequentFlyerCrewTreeRes = VTSFrequentFlyerPolicy.decideFrequentFlyerCrewTree(units * 7L + 19L, units * 8L + 7L, units * 3L + 24L);
        notes = notes + ("," + decideFrequentFlyerCrewTreeRes);
        String windowNowFrequentFlyerFareRes = VTSFrequentFlyerSchedule.windowNowFrequentFlyerFare(units * 7L + 20L, units * 9L + 12L);
        notes = notes + ("/" + windowNowFrequentFlyerFareRes);
        long weighFrequentFlyerAgingRes = VTSFrequentFlyer.weighFrequentFlyerAging(units * 6L + 36L, units * 3L + 7L);
        score += weighFrequentFlyerAgingRes;
        long receiveFrequentFlyerDispatchWeightRes = VTSFrequentFlyerHandler.receiveFrequentFlyerDispatchWeight("sector", units * 7L + 1L, units * 6L + 15L);
        score += receiveFrequentFlyerDispatchWeightRes;
        long nextRunFrequentFlyerUpliftRes = VTSFrequentFlyerSchedule.nextRunFrequentFlyerUplift(1452L);
        score += nextRunFrequentFlyerUpliftRes;
        double reserveFuelKgFrequentFlyerCrewRes = VTSFrequentFlyerCalc.reserveFuelKgFrequentFlyerCrew((double) units * 3.59 + 9.7, (double) units * 2.25 + 27.4, (double) units * 1.61 + 5.4);
        score += (long) reserveFuelKgFrequentFlyerCrewRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteFrequentFlyerSlottingWeightRes = VTSFrequentFlyer.quoteFrequentFlyerSlottingWeight(units * 6L + 21L);
        score += quoteFrequentFlyerSlottingWeightRes;
        List<Long> tallyBandsFrequentFlyerBagRes = VTSFrequentFlyerJob.tallyBandsFrequentFlyerBag(new ArrayList<>(List.of(units * 2L + 20L, units * 4L + 16L, units * 7L + 29L, units * 3L + 38L, units * 2L + 28L)));
        score += tallyBandsFrequentFlyerBagRes.size();
        String severityFrequentFlyerFareRes = VTSFrequentFlyerAuditHook.severityFrequentFlyerFare(caseId + "-d", units * 2L + 23L, units * 9L + 15L);
        notes = notes + ("," + severityFrequentFlyerFareRes);
        String digestFrequentFlyerGateRes = VTSFrequentFlyerMapper.digestFrequentFlyerGate(units * 3L + 37L, units * 5L + 31L, "A1");
        notes = notes + ("/" + digestFrequentFlyerGateRes);
        boolean validateFrequentFlyerPushbackRes = VTSFrequentFlyerValidator.validateFrequentFlyerPushback(2423L, 2662L);
        if (validateFrequentFlyerPushbackRes) score += 6L;
        String auditFrequentFlyerBagRes = VTSFrequentFlyerAuditHook.auditFrequentFlyerBag("ops", "agent", 1652L, 2021L);
        notes = notes + ("/" + auditFrequentFlyerBagRes);
        long vetFrequentFlyerCouponErrorsRes = VTSFrequentFlyerValidator.vetFrequentFlyerCouponErrors(1934L, 483L);
        score += vetFrequentFlyerCouponErrorsRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkFrequentFlyerLoungeNotesRes = VTSFrequentFlyerValidator.checkFrequentFlyerLoungeNotes(1253L, 1467L);
        notes = notes + ("/" + checkFrequentFlyerLoungeNotesRes);
        String snapshotFrequentFlyerBeltRes = VTSFrequentFlyerMapper.snapshotFrequentFlyerBelt(units * 4L + 19L, "", units * 3L + 33L);
        notes = notes + ("/" + snapshotFrequentFlyerBeltRes);
        String gradeFrequentFlyerSectorMemberRes = VTSFrequentFlyerPolicy.gradeFrequentFlyerSectorMember(822L, 2549L, false);
        notes = notes + ("," + gradeFrequentFlyerSectorMemberRes);
        long receiveFrequentFlyerApronWeightRes = VTSFrequentFlyerHandler.receiveFrequentFlyerApronWeight("unknown", units * 2L + 40L, units * 7L + 37L);
        score += receiveFrequentFlyerApronWeightRes;
        String severityFrequentFlyerKioskRes = VTSFrequentFlyerAuditHook.severityFrequentFlyerKiosk("desk", 287L, 2010L);
        notes = notes + ("|" + severityFrequentFlyerKioskRes);
        long excessFrequentFlyerDispatchRes = VTSFrequentFlyerJob.excessFrequentFlyerDispatch(new ArrayList<>(List.of(units * 8L + 29L, units * 2L + 8L, units * 2L + 19L)), units * 4L + 37L);
        score += excessFrequentFlyerDispatchRes;
        String classifyFrequentFlyerRadarRes = VTSFrequentFlyerPolicy.classifyFrequentFlyerRadar(units * 2L + 32L, units * 5L + 1L, units * 7L + 7L);
        notes = notes + ("/" + classifyFrequentFlyerRadarRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareFrequentFlyerFareRes = VTSFrequentFlyerCalc.ancillaryShareFrequentFlyerFare((double) units * 3.99 + 19.9, (double) units * 1.07 + 9.2);
        score += (long) ancillaryShareFrequentFlyerFareRes;
        String viewFrequentFlyerPaxRes = VTSFrequentFlyerMapper.viewFrequentFlyerPax("", units * 5L + 40L);
        notes = notes + ("," + viewFrequentFlyerPaxRes);
        long batchCountFrequentFlyerSlottingRes = VTSFrequentFlyerJob.batchCountFrequentFlyerSlotting(new ArrayList<>(List.of(84L, 8L, 74L, 3L, 71L)), 1368L);
        score += batchCountFrequentFlyerSlottingRes;
        long windowFrequentFlyerMeanRes = VTSFrequentFlyer.windowFrequentFlyerMean(new ArrayList<>(List.of(27L, 85L, 1L, 41L)), 1376L);
        score += windowFrequentFlyerMeanRes;
        String rateFrequentFlyerPushbackRes = VTSFrequentFlyerPolicy.rateFrequentFlyerPushback(909L, 843L, 444L);
        notes = notes + ("/" + rateFrequentFlyerPushbackRes);
        String rateFrequentFlyerRampScoreRes = VTSFrequentFlyerPolicy.rateFrequentFlyerRampScore(687L, 1389L, 1294L);
        notes = notes + ("/" + rateFrequentFlyerRampScoreRes);
        long penaltyFrequentFlyerDelayRes = VTSFrequentFlyer.penaltyFrequentFlyerDelay(376L, 2228L);
        score += penaltyFrequentFlyerDelayRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyFrequentFlyerRes = VTSFrequentFlyer.steppedPenaltyFrequentFlyer(916L, 2494L);
        score += steppedPenaltyFrequentFlyerRes;
        long escalateFrequentFlyerRes = VTSFrequentFlyer.escalateFrequentFlyer(units * 6L + 15L, units * 3L + 34L);
        score += escalateFrequentFlyerRes;
        long reconcileFrequentFlyerRes = VTSFrequentFlyer.reconcileFrequentFlyer(new ArrayList<>(List.of(40L, 52L, 18L)), new ArrayList<>(List.of(25L, 59L, 6L)), 2029L);
        score += reconcileFrequentFlyerRes;
        String absorbFrequentFlyerBagRes = VTSFrequentFlyerHandler.absorbFrequentFlyerBag("block", units * 7L + 18L);
        notes = notes + (";" + absorbFrequentFlyerBagRes);
        long sampledSumFrequentFlyerBagRes = VTSFrequentFlyerJob.sampledSumFrequentFlyerBag(new ArrayList<>(List.of(39L, 86L, 33L, 67L, 5L)));
        score += sampledSumFrequentFlyerBagRes;
        String wrapFrequentFlyerLoadRes = VTSFrequentFlyerAdapter.wrapFrequentFlyerLoad("GALLEY", units * 5L + 39L);
        notes = notes + (";" + wrapFrequentFlyerLoadRes);
        long screenFrequentFlyerFareMaskRes = VTSFrequentFlyerValidator.screenFrequentFlyerFareMask(1486L, 822L);
        score += screenFrequentFlyerFareMaskRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakFrequentFlyerGateRes = VTSFrequentFlyerJob.longestStreakFrequentFlyerGate(new ArrayList<>(List.of(45L, 57L, 38L, 86L)), 2361L);
        score += longestStreakFrequentFlyerGateRes;
        long missedRunsFrequentFlyerSlotRes = VTSFrequentFlyerSchedule.missedRunsFrequentFlyerSlot(1451L, 1353L);
        score += missedRunsFrequentFlyerSlotRes;
        long trimmedAverageFrequentFlyerRes = VTSFrequentFlyer.trimmedAverageFrequentFlyer(new ArrayList<>(List.of(16L, 14L, 58L, 23L, 74L)), new ArrayList<>(List.of(47L, 39L, 20L, 40L, 23L)));
        score += trimmedAverageFrequentFlyerRes;
        String encodeFrequentFlyerGalleyRes = VTSFrequentFlyerAdapter.encodeFrequentFlyerGalley(597L);
        notes = notes + (";" + encodeFrequentFlyerGalleyRes);
        String viewFrequentFlyerFuelRes = VTSFrequentFlyerMapper.viewFrequentFlyerFuel(units * 2L + 31L, "B2");
        notes = notes + ("," + viewFrequentFlyerFuelRes);
        String routeFrequentFlyerHoldRes = VTSFrequentFlyerPolicy.routeFrequentFlyerHold(2572L, 2943L, 2357L);
        notes = notes + ("/" + routeFrequentFlyerHoldRes);
        long spreadOfFrequentFlyerRampRes = VTSFrequentFlyerJob.spreadOfFrequentFlyerRamp(new ArrayList<>(List.of(units * 5L + 25L, units * 5L + 30L, units * 8L + 33L, units * 4L + 23L, units * 7L + 37L)));
        score += spreadOfFrequentFlyerRampRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeFrequentFlyerTailTreeRes = VTSFrequentFlyerPolicy.routeFrequentFlyerTailTree(2323L, 873L, 2963L);
        notes = notes + (";" + routeFrequentFlyerTailTreeRes);
        boolean isDueFrequentFlyerCargoRes = VTSFrequentFlyerSchedule.isDueFrequentFlyerCargo(units * 8L + 39L, units * 8L + 5L, units * 2L + 25L);
        if (isDueFrequentFlyerCargoRes) score += 7L;
        long staggerFrequentFlyerRes = VTSFrequentFlyer.staggerFrequentFlyer(2818L, 515L, 2794L);
        score += staggerFrequentFlyerRes;
        String classifyFrequentFlyerKioskLadderRes = VTSFrequentFlyerPolicy.classifyFrequentFlyerKioskLadder(787L, 1280L);
        notes = notes + ("|" + classifyFrequentFlyerKioskLadderRes);
        double reserveFuelKgFrequentFlyerFuelRes = VTSFrequentFlyerCalc.reserveFuelKgFrequentFlyerFuel((double) units * 3.31 + 16.9, (double) units * 2.53 + 7.4, (double) units * 0.75 + 8.5);
        score += (long) reserveFuelKgFrequentFlyerFuelRes;
        long decodeFrequentFlyerManifestRes = VTSFrequentFlyerAdapter.decodeFrequentFlyerManifest("DISPATCH");
        score += decodeFrequentFlyerManifestRes;
        String rateFrequentFlyerFuelLadderRes = VTSFrequentFlyerPolicy.rateFrequentFlyerFuelLadder(units * 9L + 16L, units * 6L + 31L);
        notes = notes + (";" + rateFrequentFlyerFuelLadderRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationFrequentFlyerLoadRes = VTSFrequentFlyerCalc.delayCompensationFrequentFlyerLoad((double) units * 0.59 + 27.9, (double) units * 1.3 + 29.8, (double) units * 3.81 + 17.9, (double) units * 0.84 + 7.7, (double) units * 1.34 + 17.0);
        score += (long) delayCompensationFrequentFlyerLoadRes;
        long backoffFrequentFlyerRes = VTSFrequentFlyer.backoffFrequentFlyer(210L, 1233L, 2612L);
        score += backoffFrequentFlyerRes;
        double takeoffMassKgFrequentFlyerKioskRes = VTSFrequentFlyerCalc.takeoffMassKgFrequentFlyerKiosk((double) units * 3.69 + 6.7, (double) units * 1.1 + 2.9, (double) units * 1.5 + 23.4, (double) units * 2.38 + 28.3);
        score += (long) takeoffMassKgFrequentFlyerKioskRes;
        long nextRunFrequentFlyerCargoRes = VTSFrequentFlyerSchedule.nextRunFrequentFlyerCargo(2903L);
        score += nextRunFrequentFlyerCargoRes;
        long stepsPassedFrequentFlyerRes = VTSFrequentFlyer.stepsPassedFrequentFlyer(309L, new ArrayList<>(List.of(3L, 43L, 6L, 70L)));
        score += stepsPassedFrequentFlyerRes;
        long missedRunsFrequentFlyerCouponRes = VTSFrequentFlyerSchedule.missedRunsFrequentFlyerCoupon(2543L, 2966L);
        score += missedRunsFrequentFlyerCouponRes;
        long spreadOfFrequentFlyerStandRes = VTSFrequentFlyerJob.spreadOfFrequentFlyerStand(new ArrayList<>(List.of(units * 9L + 19L, units * 5L + 38L, units * 9L + 15L, units * 8L + 16L, units * 1L + 23L)));
        score += spreadOfFrequentFlyerStandRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateFrequentFlyerDaysRes = VTSFrequentFlyer.prorateFrequentFlyerDays(units * 7L + 20L, units * 1L + 10L, units * 5L + 23L);
        score += prorateFrequentFlyerDaysRes;
        String inspectFrequentFlyerBeltVerdictRes = VTSFrequentFlyerValidator.inspectFrequentFlyerBeltVerdict(units * 1L + 20L, units * 2L + 37L);
        notes = notes + ("|" + inspectFrequentFlyerBeltVerdictRes);
        boolean respondFrequentFlyerSlotAcceptsRes = VTSFrequentFlyerHandler.respondFrequentFlyerSlotAccepts("close", units * 2L + 18L, units * 9L + 36L);
        if (respondFrequentFlyerSlotAcceptsRes) score += 2L;
        String validateFrequentFlyerHangarNotesRes = VTSFrequentFlyerValidator.validateFrequentFlyerHangarNotes(1056L, 1917L);
        notes = notes + (";" + validateFrequentFlyerHangarNotesRes);
        long envelopeSumFrequentFlyerGateRes = VTSFrequentFlyerAdapter.envelopeSumFrequentFlyerGate(new ArrayList<>(List.of(units * 7L + 19L, units * 1L + 1L, units * 4L + 23L, units * 9L + 9L, units * 9L + 27L)));
        score += envelopeSumFrequentFlyerGateRes;
        String encodeFrequentFlyerTurnRes = VTSFrequentFlyerAdapter.encodeFrequentFlyerTurn(2648L);
        notes = notes + ("|" + encodeFrequentFlyerTurnRes);
        long excessFrequentFlyerCargoRes = VTSFrequentFlyerJob.excessFrequentFlyerCargo(new ArrayList<>(List.of(23L, 75L, 41L, 30L)), 110L);
        score += excessFrequentFlyerCargoRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeFrequentFlyerConnectRes = VTSFrequentFlyerPolicy.routeFrequentFlyerConnect(269L, 752L, 1477L);
        notes = notes + ("," + routeFrequentFlyerConnectRes);
        List<Long> chunkByLoadFrequentFlyerBoardingRes = VTSFrequentFlyerJob.chunkByLoadFrequentFlyerBoarding(new ArrayList<>(List.of(21L, 19L, 6L, 30L, 42L)), 1435L);
        score += chunkByLoadFrequentFlyerBoardingRes.size();
        long envelopeSumFrequentFlyerConnectRes = VTSFrequentFlyerAdapter.envelopeSumFrequentFlyerConnect(new ArrayList<>(List.of(units * 5L + 22L, units * 3L + 33L, units * 6L + 21L, units * 2L + 24L)));
        score += envelopeSumFrequentFlyerConnectRes;
        long receiveFrequentFlyerPalletAmountRes = VTSFrequentFlyerHandler.receiveFrequentFlyerPalletAmount("unknown", units * 2L + 39L, units * 4L + 38L);
        score += receiveFrequentFlyerPalletAmountRes;
        List<Long> apportionFrequentFlyerLinesRes = VTSFrequentFlyer.apportionFrequentFlyerLines(485L, new ArrayList<>(List.of(60L, 73L, 11L, 69L)));
        score += apportionFrequentFlyerLinesRes.size();
        String gradeFrequentFlyerCabinTreeRes = VTSFrequentFlyerPolicy.gradeFrequentFlyerCabinTree(12L, 2317L, 1268L);
        notes = notes + ("/" + gradeFrequentFlyerCabinTreeRes);
        String auditFrequentFlyerCargoRes = VTSFrequentFlyerAuditHook.auditFrequentFlyerCargo(caseId + "-b", caseId + "-c", units * 1L + 10L, units * 1L + 6L);
        notes = notes + ("," + auditFrequentFlyerCargoRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexFrequentFlyerRes = VTSFrequentFlyer.bandIndexFrequentFlyer(units * 9L + 39L, new ArrayList<>(List.of(units * 6L + 21L, units * 1L + 34L, units * 5L + 13L, units * 5L + 34L)));
        score += bandIndexFrequentFlyerRes;
        long collapseRepeatsFrequentFlyerConnectRes = VTSFrequentFlyerJob.collapseRepeatsFrequentFlyerConnect(new ArrayList<>(List.of(units * 4L + 10L, units * 9L + 24L, units * 3L + 34L)));
        score += collapseRepeatsFrequentFlyerConnectRes;
        long countOverFrequentFlyerRes = VTSFrequentFlyer.countOverFrequentFlyer(new ArrayList<>(List.of(units * 7L + 37L, units * 5L + 18L, units * 2L + 37L, units * 3L + 7L, units * 9L + 9L)), units * 4L + 32L);
        score += countOverFrequentFlyerRes;
        String judgeFrequentFlyerLoungeScoreRes = VTSFrequentFlyerPolicy.judgeFrequentFlyerLoungeScore(689L, 112L, 866L);
        notes = notes + ("|" + judgeFrequentFlyerLoungeScoreRes);
        double delayCompensationFrequentFlyerHangarRes = VTSFrequentFlyerCalc.delayCompensationFrequentFlyerHangar((double) units * 3.98 + 22.1, (double) units * 2.02 + 27.4, (double) units * 3.58 + 24.4, (double) units * 1.53 + 27.9, (double) units * 1.16 + 15.6);
        score += (long) delayCompensationFrequentFlyerHangarRes;
        long overflowCostFrequentFlyerRes = VTSFrequentFlyer.overflowCostFrequentFlyer(2972L, 2262L);
        score += overflowCostFrequentFlyerRes;
        String summaryFrequentFlyerHoldRes = VTSFrequentFlyerMapper.summaryFrequentFlyerHold(units * 9L + 23L, "A1", units * 3L + 28L);
        notes = notes + ("/" + summaryFrequentFlyerHoldRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenFrequentFlyerTailOkRes = VTSFrequentFlyerValidator.screenFrequentFlyerTailOk(1008L, 1283L);
        if (screenFrequentFlyerTailOkRes) score += 4L;
        String receiveFrequentFlyerDeiceRes = VTSFrequentFlyerHandler.receiveFrequentFlyerDeice("tow", 2651L);
        notes = notes + ("|" + receiveFrequentFlyerDeiceRes);
        long inspectFrequentFlyerBeltErrorsRes = VTSFrequentFlyerValidator.inspectFrequentFlyerBeltErrors(367L, 492L);
        score += inspectFrequentFlyerBeltErrorsRes;
        long runningBalanceFrequentFlyerBeltRes = VTSFrequentFlyerJob.runningBalanceFrequentFlyerBelt(new ArrayList<>(List.of(11L, 72L, 63L, 54L)), 1117L);
        score += runningBalanceFrequentFlyerBeltRes;
        long longestStreakFrequentFlyerApronRes = VTSFrequentFlyerJob.longestStreakFrequentFlyerApron(new ArrayList<>(List.of(24L, 31L, 58L, 20L, 63L)), 1281L);
        score += longestStreakFrequentFlyerApronRes;
        String viewFrequentFlyerRerouteRes = VTSFrequentFlyerMapper.viewFrequentFlyerReroute(units * 8L + 13L, "");
        notes = notes + (";" + viewFrequentFlyerRerouteRes);
        String summaryFrequentFlyerDeiceRes = VTSFrequentFlyerMapper.summaryFrequentFlyerDeice(units * 4L + 20L, "B2", units * 2L + 26L);
        notes = notes + (";" + summaryFrequentFlyerDeiceRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeFrequentFlyerFareLadderRes = VTSFrequentFlyerPolicy.judgeFrequentFlyerFareLadder(units * 7L + 14L, units * 9L + 14L);
        notes = notes + ("/" + judgeFrequentFlyerFareLadderRes);
        String exportFrequentFlyerCargoRes = VTSFrequentFlyerMapper.exportFrequentFlyerCargo(units * 7L + 15L, "A1", units * 3L + 7L);
        notes = notes + ("," + exportFrequentFlyerCargoRes);
        double tripFuelKgFrequentFlyerApronRes = VTSFrequentFlyerCalc.tripFuelKgFrequentFlyerApron((double) units * 1.57 + 29.6, (double) units * 2.81 + 29.6, (double) units * 1.03 + 24.8, (double) units * 1.11 + 8.5);
        score += (long) tripFuelKgFrequentFlyerApronRes;
        long checkFrequentFlyerBagErrorsRes = VTSFrequentFlyerValidator.checkFrequentFlyerBagErrors(176L, 55L);
        score += checkFrequentFlyerBagErrorsRes;
        boolean vetFrequentFlyerRampOkRes = VTSFrequentFlyerValidator.vetFrequentFlyerRampOk(units * 8L + 3L, units * 5L + 18L);
        if (vetFrequentFlyerRampOkRes) score += 6L;
        String labelFrequentFlyerTurnRes = VTSFrequentFlyerMapper.labelFrequentFlyerTurn(units * 8L + 18L, units * 1L + 30L, "");
        notes = notes + ("," + labelFrequentFlyerTurnRes);
        long trendFrequentFlyerOutlookRes = VTSFrequentFlyer.trendFrequentFlyerOutlook(new ArrayList<>(List.of(82L, 62L, 66L, 41L, 59L)), 2304L);
        score += trendFrequentFlyerOutlookRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountFrequentFlyerTaxiRes = VTSFrequentFlyerJob.batchCountFrequentFlyerTaxi(new ArrayList<>(List.of(22L, 61L, 20L)), 2747L);
        score += batchCountFrequentFlyerTaxiRes;
        double ancillaryShareFrequentFlyerRampRes = VTSFrequentFlyerCalc.ancillaryShareFrequentFlyerRamp((double) units * 3.12 + 7.7, (double) units * 3.4 + 16.8);
        score += (long) ancillaryShareFrequentFlyerRampRes;
        String validateFrequentFlyerLoungeNotesRes = VTSFrequentFlyerValidator.validateFrequentFlyerLoungeNotes(units * 6L + 3L, units * 6L + 2L);
        notes = notes + ("/" + validateFrequentFlyerLoungeNotesRes);
        String vetFrequentFlyerCabinNotesRes = VTSFrequentFlyerValidator.vetFrequentFlyerCabinNotes(units * 2L + 24L, units * 5L + 9L);
        notes = notes + ("|" + vetFrequentFlyerCabinNotesRes);
        boolean enforceFrequentFlyerLimitRes = VTSFrequentFlyer.enforceFrequentFlyerLimit(16.2, 67.4, 82.7);
        if (enforceFrequentFlyerLimitRes) score += 7L;
        String gradeFrequentFlyerBlockTreeRes = VTSFrequentFlyerPolicy.gradeFrequentFlyerBlockTree(units * 8L + 17L, units * 1L + 18L, units * 3L + 4L);
        notes = notes + ("/" + gradeFrequentFlyerBlockTreeRes);
        long headroomFrequentFlyerRes = VTSFrequentFlyer.headroomFrequentFlyer(units * 2L + 2L, units * 7L + 24L);
        score += headroomFrequentFlyerRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationFrequentFlyerRes = VTSFrequentFlyer.rationFrequentFlyer(new ArrayList<>(List.of(58L, 56L, 27L)), 243L);
        score += rationFrequentFlyerRes.size();
        long bestOfferFrequentFlyerRes = VTSFrequentFlyer.bestOfferFrequentFlyer(units * 1L + 16L, units * 3L + 21L, (units % 2L) == 0L);
        score += bestOfferFrequentFlyerRes;
        long spreadOfFrequentFlyerMealRes = VTSFrequentFlyerJob.spreadOfFrequentFlyerMeal(new ArrayList<>(List.of(units * 7L + 13L, units * 4L + 37L, units * 5L + 23L, units * 2L + 32L)));
        score += spreadOfFrequentFlyerMealRes;
        double ancillaryShareFrequentFlyerMealRes = VTSFrequentFlyerCalc.ancillaryShareFrequentFlyerMeal((double) units * 3.75 + 17.2, (double) units * 1.28 + 2.2);
        score += (long) ancillaryShareFrequentFlyerMealRes;
        String summaryFrequentFlyerCabinRes = VTSFrequentFlyerMapper.summaryFrequentFlyerCabin(units * 2L + 8L, units * 5L + 34L, "");
        notes = notes + ("|" + summaryFrequentFlyerCabinRes);
        String decideFrequentFlyerPalletLadderRes = VTSFrequentFlyerPolicy.decideFrequentFlyerPalletLadder(276L, 1968L);
        notes = notes + (";" + decideFrequentFlyerPalletLadderRes);
        String wrapFrequentFlyerBeltRes = VTSFrequentFlyerAdapter.wrapFrequentFlyerBelt("??", units * 1L + 38L);
        notes = notes + ("|" + wrapFrequentFlyerBeltRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessFrequentFlyerManifestRes = VTSFrequentFlyerJob.excessFrequentFlyerManifest(new ArrayList<>(List.of(units * 6L + 35L, units * 6L + 39L, units * 8L + 38L, units * 9L + 33L)), units * 5L + 34L);
        score += excessFrequentFlyerManifestRes;
        long inspectFrequentFlyerDispatchErrorsRes = VTSFrequentFlyerValidator.inspectFrequentFlyerDispatchErrors(522L, 1963L);
        score += inspectFrequentFlyerDispatchErrorsRes;
        boolean isDueFrequentFlyerDispatchRes = VTSFrequentFlyerSchedule.isDueFrequentFlyerDispatch(units * 5L + 36L, units * 4L + 15L, units * 1L + 31L);
        if (isDueFrequentFlyerDispatchRes) score += 3L;
        String receiveFrequentFlyerFuelStrictRes = VTSFrequentFlyerHandler.receiveFrequentFlyerFuelStrict("slotting", 1204L, 46L);
        notes = notes + ("/" + receiveFrequentFlyerFuelStrictRes);
        long nextRunFrequentFlyerLoungeRes = VTSFrequentFlyerSchedule.nextRunFrequentFlyerLounge(2076L);
        score += nextRunFrequentFlyerLoungeRes;
        String classifyFrequentFlyerLoadRes = VTSFrequentFlyer.classifyFrequentFlyerLoad((double) units * 2.79 + 29.1, (double) units * 3.9 + 24.3, (double) units * 2.74 + 8.9);
        notes = notes + ("|" + classifyFrequentFlyerLoadRes);
        String checkpointFrequentFlyerCabinRes = VTSFrequentFlyerAuditHook.checkpointFrequentFlyerCabin("agent", 836L);
        notes = notes + ("," + checkpointFrequentFlyerCabinRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeFrequentFlyerGalleyRes = VTSFrequentFlyerAdapter.decodeFrequentFlyerGalley("MILEAGE");
        score += decodeFrequentFlyerGalleyRes;
        double tripFuelKgFrequentFlyerConnectRes = VTSFrequentFlyerCalc.tripFuelKgFrequentFlyerConnect((double) units * 1.69 + 23.7, (double) units * 2.12 + 15.1, (double) units * 1.66 + 18.5, (double) units * 1.2 + 20.8);
        score += (long) tripFuelKgFrequentFlyerConnectRes;
        boolean isDuplicateFrequentFlyerRes = VTSFrequentFlyer.isDuplicateFrequentFlyer(new ArrayList<>(List.of(1L, 66L, 44L, 21L)), 200L, 2069L);
        if (isDuplicateFrequentFlyerRes) score += 5L;
        double turnBufferMinFrequentFlyerTailRes = VTSFrequentFlyerCalc.turnBufferMinFrequentFlyerTail((double) units * 1.95 + 3.5, (double) units * 1.4 + 15.3, (double) units * 1.98 + 2.7, (double) units * 1.48 + 15.7);
        score += (long) turnBufferMinFrequentFlyerTailRes;
        String respondFrequentFlyerBagRes = VTSFrequentFlyerHandler.respondFrequentFlyerBag("unknown", units * 9L + 7L);
        notes = notes + ("|" + respondFrequentFlyerBagRes);
        double takeoffMassKgFrequentFlyerApronRes = VTSFrequentFlyerCalc.takeoffMassKgFrequentFlyerApron((double) units * 3.85 + 28.8, (double) units * 2.95 + 14.7, (double) units * 2.67 + 4.4, (double) units * 2.32 + 26.5);
        score += (long) takeoffMassKgFrequentFlyerApronRes;
        long missedRunsFrequentFlyerSlottingRes = VTSFrequentFlyerSchedule.missedRunsFrequentFlyerSlotting(1702L, 174L);
        score += missedRunsFrequentFlyerSlottingRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondFrequentFlyerPushbackRes = VTSFrequentFlyerHandler.respondFrequentFlyerPushback("unknown", 702L);
        notes = notes + ("/" + respondFrequentFlyerPushbackRes);
        long missedRunsFrequentFlyerPushbackRes = VTSFrequentFlyerSchedule.missedRunsFrequentFlyerPushback(units * 4L + 26L, units * 6L + 26L);
        score += missedRunsFrequentFlyerPushbackRes;
        long weighFrequentFlyerPriorityRes = VTSFrequentFlyer.weighFrequentFlyerPriority(units * 9L + 12L, units * 9L + 4L, units * 4L + 23L, (units % 2L) == 0L);
        score += weighFrequentFlyerPriorityRes;
        String trailFrequentFlyerPushbackRes = VTSFrequentFlyerAuditHook.trailFrequentFlyerPushback(caseId + "-c", caseId + "-c", units * 8L + 21L, units * 2L + 18L);
        notes = notes + ("," + trailFrequentFlyerPushbackRes);
        boolean vetFrequentFlyerRerouteOkRes = VTSFrequentFlyerValidator.vetFrequentFlyerRerouteOk(1959L, 307L);
        if (vetFrequentFlyerRerouteOkRes) score += 4L;
        String vetFrequentFlyerConnectVerdictRes = VTSFrequentFlyerValidator.vetFrequentFlyerConnectVerdict(2227L, 2768L);
        notes = notes + ("|" + vetFrequentFlyerConnectVerdictRes);
        long freeUnitFrequentFlyerRes = VTSFrequentFlyer.freeUnitFrequentFlyer(334L, 2371L);
        score += freeUnitFrequentFlyerRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // FrequentFlyer review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveFrequentFlyerMileageAmountRes = VTSFrequentFlyerHandler.receiveFrequentFlyerMileageAmount("close", 1633L, 1548L);
        score += receiveFrequentFlyerMileageAmountRes;
        String wrapFrequentFlyerTurnRes = VTSFrequentFlyerAdapter.wrapFrequentFlyerTurn("APRON", 1677L);
        notes = notes + ("|" + wrapFrequentFlyerTurnRes);
        long cappedAverageFrequentFlyerRes = VTSFrequentFlyer.cappedAverageFrequentFlyer(new ArrayList<>(List.of(11L, 71L, 71L, 34L)), new ArrayList<>(List.of(81L, 61L, 5L, 75L)));
        score += cappedAverageFrequentFlyerRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewFrequentFlyer(String caseId, long units) {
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
