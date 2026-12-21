package com.vantersea.lounge;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one DeniedBoarding: runs every rule and layer of the entity in steps. */
public final class VTSDeniedBoardingReview {
    private VTSDeniedBoardingReview() {}

    // DeniedBoarding review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateDeniedBoardingConnectMaskRes = VTSDeniedBoardingValidator.validateDeniedBoardingConnectMask(2400L, 216L);
        score += validateDeniedBoardingConnectMaskRes;
        String negotiateDeniedBoardingRadarRes = VTSDeniedBoardingAdapter.negotiateDeniedBoardingRadar(1308L, "TAIL");
        notes = notes + ("/" + negotiateDeniedBoardingRadarRes);
        String rateDeniedBoardingBagScoreRes = VTSDeniedBoardingPolicy.rateDeniedBoardingBagScore(2255L, 1610L, 1625L);
        notes = notes + ("/" + rateDeniedBoardingBagScoreRes);
        String snapshotDeniedBoardingConnectRes = VTSDeniedBoardingMapper.snapshotDeniedBoardingConnect(units * 3L + 5L, units * 7L + 21L);
        notes = notes + ("/" + snapshotDeniedBoardingConnectRes);
        long handleDeniedBoardingCouponAmountRes = VTSDeniedBoardingHandler.handleDeniedBoardingCouponAmount("fare", units * 6L + 22L, units * 2L + 14L);
        score += handleDeniedBoardingCouponAmountRes;
        String stampDeniedBoardingFareRes = VTSDeniedBoardingAuditHook.stampDeniedBoardingFare(caseId + "-b", caseId + "-d", units * 3L + 4L, units * 5L + 13L);
        notes = notes + (";" + stampDeniedBoardingFareRes);
        String decideDeniedBoardingMealTreeRes = VTSDeniedBoardingPolicy.decideDeniedBoardingMealTree(units * 8L + 16L, units * 7L + 8L, units * 4L + 13L);
        notes = notes + ("," + decideDeniedBoardingMealTreeRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportDeniedBoardingRadarRes = VTSDeniedBoardingMapper.exportDeniedBoardingRadar(units * 8L + 9L, units * 6L + 38L, units * 8L + 15L);
        notes = notes + ("|" + exportDeniedBoardingRadarRes);
        long apportionDeniedBoardingRes = VTSDeniedBoarding.apportionDeniedBoarding(1433L, 1591L, 2502L);
        score += apportionDeniedBoardingRes;
        String stateOfServiceDeniedBoardingRes = VTSDeniedBoarding.stateOfServiceDeniedBoarding(units * 3L + 16L, units * 1L + 12L);
        notes = notes + (";" + stateOfServiceDeniedBoardingRes);
        String digestDeniedBoardingMealRes = VTSDeniedBoardingMapper.digestDeniedBoardingMeal(units * 7L + 38L, units * 3L + 23L);
        notes = notes + ("," + digestDeniedBoardingMealRes);
        long bestOfferDeniedBoardingRes = VTSDeniedBoarding.bestOfferDeniedBoarding(units * 2L + 12L, units * 2L + 4L, (units % 2L) == 0L);
        score += bestOfferDeniedBoardingRes;
        long trimmedAverageDeniedBoardingRes = VTSDeniedBoarding.trimmedAverageDeniedBoarding(new ArrayList<>(List.of(40L, 9L, 24L)), new ArrayList<>(List.of(57L, 55L, 7L, 56L, 16L)));
        score += trimmedAverageDeniedBoardingRes;
        long decodeDeniedBoardingGalleyRes = VTSDeniedBoardingAdapter.decodeDeniedBoardingGalley("CARGO");
        score += decodeDeniedBoardingGalleyRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfDeniedBoardingLoungeRes = VTSDeniedBoardingJob.spreadOfDeniedBoardingLounge(new ArrayList<>(List.of(units * 4L + 8L, units * 4L + 12L, units * 2L + 17L)));
        score += spreadOfDeniedBoardingLoungeRes;
        long nextOpenDayDeniedBoardingTowRes = VTSDeniedBoardingSchedule.nextOpenDayDeniedBoardingTow(786L, new ArrayList<>(List.of(28L, 47L, 18L, 15L)));
        score += nextOpenDayDeniedBoardingTowRes;
        long weighDeniedBoardingPriorityRes = VTSDeniedBoarding.weighDeniedBoardingPriority(units * 8L + 3L, units * 9L + 26L, units * 7L + 23L, (units % 2L) == 1L);
        score += weighDeniedBoardingPriorityRes;
        double tripFuelKgDeniedBoardingRampRes = VTSDeniedBoardingCalc.tripFuelKgDeniedBoardingRamp((double) units * 3.01 + 25.7, (double) units * 1.96 + 25.2, (double) units * 2.71 + 7.3, (double) units * 3.07 + 2.5);
        score += (long) tripFuelKgDeniedBoardingRampRes;
        long weighDeniedBoardingAgingRes = VTSDeniedBoarding.weighDeniedBoardingAging(units * 3L + 19L, units * 9L + 32L);
        score += weighDeniedBoardingAgingRes;
        String inspectDeniedBoardingCouponVerdictRes = VTSDeniedBoardingValidator.inspectDeniedBoardingCouponVerdict(1868L, 2455L);
        notes = notes + (";" + inspectDeniedBoardingCouponVerdictRes);
        List<Long> tallyBandsDeniedBoardingDispatchRes = VTSDeniedBoardingJob.tallyBandsDeniedBoardingDispatch(new ArrayList<>(List.of(units * 9L + 24L, units * 7L + 25L, units * 7L + 27L, units * 8L + 12L)));
        score += tallyBandsDeniedBoardingDispatchRes.size();
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateDeniedBoardingRes = VTSDeniedBoarding.settledStateDeniedBoarding(new ArrayList<>(List.of(units * 6L + 20L, units * 8L + 19L, units * 8L + 32L)));
        notes = notes + (";" + settledStateDeniedBoardingRes);
        String handleDeniedBoardingWeatherRes = VTSDeniedBoardingHandler.handleDeniedBoardingWeather("unknown", units * 7L + 12L);
        notes = notes + ("," + handleDeniedBoardingWeatherRes);
        String exportDeniedBoardingBoardingRes = VTSDeniedBoardingMapper.exportDeniedBoardingBoarding(units * 9L + 26L, units * 1L + 28L);
        notes = notes + ("," + exportDeniedBoardingBoardingRes);
        double deiceFluidLitresDeniedBoardingCargoRes = VTSDeniedBoardingCalc.deiceFluidLitresDeniedBoardingCargo((double) units * 0.62 + 11.6, (double) units * 1.57 + 4.0, (double) units * 2.43 + 29.7);
        score += (long) deiceFluidLitresDeniedBoardingCargoRes;
        String wrapDeniedBoardingSectorRes = VTSDeniedBoardingAdapter.wrapDeniedBoardingSector("RAMP", 592L);
        notes = notes + ("," + wrapDeniedBoardingSectorRes);
        double crewDutyHoursDeniedBoardingCargoRes = VTSDeniedBoardingCalc.crewDutyHoursDeniedBoardingCargo((double) units * 1.24 + 6.4, (double) units * 3.47 + 6.0, (double) units * 1.52 + 13.5);
        score += (long) crewDutyHoursDeniedBoardingCargoRes;
        long receiveDeniedBoardingUpliftWeightRes = VTSDeniedBoardingHandler.receiveDeniedBoardingUpliftWeight("pallet", 86L, 2823L);
        score += receiveDeniedBoardingUpliftWeightRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityDeniedBoardingGalleyRes = VTSDeniedBoardingAuditHook.severityDeniedBoardingGalley("agent", 2377L, 2697L);
        notes = notes + ("," + severityDeniedBoardingGalleyRes);
        String encodeDeniedBoardingLoadRes = VTSDeniedBoardingAdapter.encodeDeniedBoardingLoad(units * 5L + 24L);
        notes = notes + ("|" + encodeDeniedBoardingLoadRes);
        boolean validateDeniedBoardingHoldRes = VTSDeniedBoardingValidator.validateDeniedBoardingHold(2685L, 878L);
        if (validateDeniedBoardingHoldRes) score += 6L;
        long approvalForDeniedBoardingRes = VTSDeniedBoarding.approvalForDeniedBoarding(746L, 1680L);
        score += approvalForDeniedBoardingRes;
        String reactDeniedBoardingDeiceStrictRes = VTSDeniedBoardingHandler.reactDeniedBoardingDeiceStrict("enforce", 809L, 16L);
        notes = notes + ("/" + reactDeniedBoardingDeiceStrictRes);
        String rateDeniedBoardingManifestScoreRes = VTSDeniedBoardingPolicy.rateDeniedBoardingManifestScore(units * 7L + 10L, units * 7L + 5L, units * 9L + 7L);
        notes = notes + ("," + rateDeniedBoardingManifestScoreRes);
        long decodeDeniedBoardingUpgradeRes = VTSDeniedBoardingAdapter.decodeDeniedBoardingUpgrade("BAG");
        score += decodeDeniedBoardingUpgradeRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateDeniedBoardingRes = VTSDeniedBoarding.escalateDeniedBoarding(2921L, 1553L);
        score += escalateDeniedBoardingRes;
        String gradeDeniedBoardingRadarMemberRes = VTSDeniedBoardingPolicy.gradeDeniedBoardingRadarMember(1110L, 2399L, true);
        notes = notes + ("/" + gradeDeniedBoardingRadarMemberRes);
        String viewDeniedBoardingDispatchRes = VTSDeniedBoardingMapper.viewDeniedBoardingDispatch(units * 7L + 9L, units * 3L + 7L);
        notes = notes + (";" + viewDeniedBoardingDispatchRes);
        long tallyDeniedBoardingDeiceRatioRes = VTSDeniedBoarding.tallyDeniedBoardingDeiceRatio(249L);
        score += tallyDeniedBoardingDeiceRatioRes;
        boolean canProcessDeniedBoardingRes = VTSDeniedBoarding.canProcessDeniedBoarding(units * 7L + 1L, units * 3L + 14L, units * 9L + 28L);
        if (canProcessDeniedBoardingRes) score += 2L;
        String checkpointDeniedBoardingBagRes = VTSDeniedBoardingAuditHook.checkpointDeniedBoardingBag("batch", 528L);
        notes = notes + ("," + checkpointDeniedBoardingBagRes);
        long parityDeniedBoardingRes = VTSDeniedBoarding.parityDeniedBoarding(2593L);
        score += parityDeniedBoardingRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyDeniedBoardingLoadRes = VTSDeniedBoarding.classifyDeniedBoardingLoad((double) units * 2.43 + 26.8, (double) units * 2.22 + 7.0, (double) units * 0.52 + 11.3);
        notes = notes + ("|" + classifyDeniedBoardingLoadRes);
        List<Long> apportionDeniedBoardingLinesRes = VTSDeniedBoarding.apportionDeniedBoardingLines(325L, new ArrayList<>(List.of(55L, 70L, 43L)));
        score += apportionDeniedBoardingLinesRes.size();
        long trendDeniedBoardingOutlookRes = VTSDeniedBoarding.trendDeniedBoardingOutlook(new ArrayList<>(List.of(84L, 42L, 56L, 14L, 21L)), 1591L);
        score += trendDeniedBoardingOutlookRes;
        List<Long> chunkByLoadDeniedBoardingKioskRes = VTSDeniedBoardingJob.chunkByLoadDeniedBoardingKiosk(new ArrayList<>(List.of(units * 4L + 27L, units * 7L + 38L, units * 8L + 12L)), units * 7L + 40L);
        score += chunkByLoadDeniedBoardingKioskRes.size();
        String routeDeniedBoardingHoldTreeRes = VTSDeniedBoardingPolicy.routeDeniedBoardingHoldTree(units * 7L + 3L, units * 2L + 40L, units * 9L + 14L);
        notes = notes + ("/" + routeDeniedBoardingHoldTreeRes);
        String encodeDeniedBoardingUpliftRes = VTSDeniedBoardingAdapter.encodeDeniedBoardingUplift(1687L);
        notes = notes + ("," + encodeDeniedBoardingUpliftRes);
        long windowDeniedBoardingMeanRes = VTSDeniedBoarding.windowDeniedBoardingMean(new ArrayList<>(List.of(69L, 5L, 44L)), 1007L);
        score += windowDeniedBoardingMeanRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotDeniedBoardingSectorRes = VTSDeniedBoardingMapper.snapshotDeniedBoardingSector(units * 9L + 10L, units * 5L + 25L, units * 1L + 31L);
        notes = notes + ("/" + snapshotDeniedBoardingSectorRes);
        long excessDeniedBoardingKioskRes = VTSDeniedBoardingJob.excessDeniedBoardingKiosk(new ArrayList<>(List.of(units * 8L + 10L, units * 8L + 30L, units * 2L + 17L)), units * 3L + 24L);
        score += excessDeniedBoardingKioskRes;
        String wrapDeniedBoardingPaxRes = VTSDeniedBoardingAdapter.wrapDeniedBoardingPax("SECTOR", units * 5L + 27L);
        notes = notes + ("|" + wrapDeniedBoardingPaxRes);
        long longestStreakDeniedBoardingDispatchRes = VTSDeniedBoardingJob.longestStreakDeniedBoardingDispatch(new ArrayList<>(List.of(6L, 69L, 41L)), 2030L);
        score += longestStreakDeniedBoardingDispatchRes;
        double yieldPerMileDeniedBoardingFareRes = VTSDeniedBoardingCalc.yieldPerMileDeniedBoardingFare((double) units * 0.55 + 28.5, (double) units * 2.99 + 12.1);
        score += (long) yieldPerMileDeniedBoardingFareRes;
        String slotForDeniedBoardingRes = VTSDeniedBoarding.slotForDeniedBoarding(870L, 4L);
        notes = notes + (";" + slotForDeniedBoardingRes);
        String viewDeniedBoardingLoadRes = VTSDeniedBoardingMapper.viewDeniedBoardingLoad(units * 4L + 8L, units * 1L + 29L, units * 1L + 24L);
        notes = notes + ("," + viewDeniedBoardingLoadRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountDeniedBoardingTailRes = VTSDeniedBoardingJob.batchCountDeniedBoardingTail(new ArrayList<>(List.of(63L, 23L, 2L, 59L, 26L)), 1409L);
        score += batchCountDeniedBoardingTailRes;
        String classifyDeniedBoardingBoardingMemberRes = VTSDeniedBoardingPolicy.classifyDeniedBoardingBoardingMember(units * 5L + 34L, units * 7L + 39L, (units % 2L) == 0L);
        notes = notes + ("," + classifyDeniedBoardingBoardingMemberRes);
        long unmatchedDeniedBoardingRes = VTSDeniedBoarding.unmatchedDeniedBoarding(new ArrayList<>(List.of(53L, 32L, 85L, 53L, 55L)), new ArrayList<>(List.of(61L, 13L, 21L, 75L, 56L)), 1073L);
        score += unmatchedDeniedBoardingRes;
        boolean screenDeniedBoardingFuelRes = VTSDeniedBoardingValidator.screenDeniedBoardingFuel(2781L, 732L);
        if (screenDeniedBoardingFuelRes) score += 1L;
        String windowNowDeniedBoardingCargoRes = VTSDeniedBoardingSchedule.windowNowDeniedBoardingCargo(units * 6L + 16L, units * 3L + 28L);
        notes = notes + (";" + windowNowDeniedBoardingCargoRes);
        long inspectDeniedBoardingStandErrorsRes = VTSDeniedBoardingValidator.inspectDeniedBoardingStandErrors(1966L, 1790L, 2832L);
        score += inspectDeniedBoardingStandErrorsRes;
        List<Long> chunkByLoadDeniedBoardingTurnRes = VTSDeniedBoardingJob.chunkByLoadDeniedBoardingTurn(new ArrayList<>(List.of(1L, 10L, 68L, 64L)), 283L);
        score += chunkByLoadDeniedBoardingTurnRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideDeniedBoardingUpliftMemberRes = VTSDeniedBoardingPolicy.decideDeniedBoardingUpliftMember(units * 3L + 20L, units * 1L + 28L, (units % 2L) == 0L);
        notes = notes + ("," + decideDeniedBoardingUpliftMemberRes);
        long dominantDeniedBoardingLineRes = VTSDeniedBoarding.dominantDeniedBoardingLine(new ArrayList<>(List.of(6L, 50L, 48L)), new ArrayList<>(List.of(29L, 26L, 46L, 29L, 90L)));
        score += dominantDeniedBoardingLineRes;
        String exportDeniedBoardingSlottingRes = VTSDeniedBoardingMapper.exportDeniedBoardingSlotting(units * 5L + 29L, units * 5L + 12L);
        notes = notes + ("/" + exportDeniedBoardingSlottingRes);
        long nextRunDeniedBoardingDeiceRes = VTSDeniedBoardingSchedule.nextRunDeniedBoardingDeice(units * 2L + 39L);
        score += nextRunDeniedBoardingDeiceRes;
        String digestDeniedBoardingPaxRes = VTSDeniedBoardingMapper.digestDeniedBoardingPax(units * 4L + 3L, units * 8L + 32L, units * 1L + 6L);
        notes = notes + ("/" + digestDeniedBoardingPaxRes);
        double takeoffMassKgDeniedBoardingMileageRes = VTSDeniedBoardingCalc.takeoffMassKgDeniedBoardingMileage((double) units * 1.06 + 28.8, (double) units * 0.6 + 13.5, (double) units * 0.98 + 22.8, (double) units * 1.21 + 21.8);
        score += (long) takeoffMassKgDeniedBoardingMileageRes;
        String gradeDeniedBoardingLoadTreeRes = VTSDeniedBoardingPolicy.gradeDeniedBoardingLoadTree(units * 8L + 37L, units * 1L + 2L, units * 9L + 36L);
        notes = notes + (";" + gradeDeniedBoardingLoadTreeRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareDeniedBoardingUpgradeRes = VTSDeniedBoardingCalc.ancillaryShareDeniedBoardingUpgrade((double) units * 1.71 + 19.7, (double) units * 1.36 + 24.0);
        score += (long) ancillaryShareDeniedBoardingUpgradeRes;
        boolean screenDeniedBoardingManifestRes = VTSDeniedBoardingValidator.screenDeniedBoardingManifest(21L, 2951L);
        if (screenDeniedBoardingManifestRes) score += 2L;
        long inspectDeniedBoardingMileageMaskRes = VTSDeniedBoardingValidator.inspectDeniedBoardingMileageMask(2172L, 234L, 1706L);
        score += inspectDeniedBoardingMileageMaskRes;
        String rateDeniedBoardingSectorLadderRes = VTSDeniedBoardingPolicy.rateDeniedBoardingSectorLadder(1607L, 454L);
        notes = notes + ("," + rateDeniedBoardingSectorLadderRes);
        String rateDeniedBoardingWeatherTreeRes = VTSDeniedBoardingPolicy.rateDeniedBoardingWeatherTree(units * 6L + 33L, units * 1L + 25L, units * 2L + 11L);
        notes = notes + ("," + rateDeniedBoardingWeatherTreeRes);
        long countOverDeniedBoardingRes = VTSDeniedBoarding.countOverDeniedBoarding(new ArrayList<>(List.of(83L, 67L, 31L, 88L, 22L)), 2608L);
        score += countOverDeniedBoardingRes;
        long missedRunsDeniedBoardingStandRes = VTSDeniedBoardingSchedule.missedRunsDeniedBoardingStand(151L, 2998L);
        score += missedRunsDeniedBoardingStandRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsDeniedBoardingRadarRes = VTSDeniedBoardingJob.collapseRepeatsDeniedBoardingRadar(new ArrayList<>(List.of(units * 5L + 9L, units * 9L + 40L, units * 3L + 39L, units * 1L + 16L)));
        score += collapseRepeatsDeniedBoardingRadarRes;
        long priceDeniedBoardingConnectRateRes = VTSDeniedBoarding.priceDeniedBoardingConnectRate(1243L);
        score += priceDeniedBoardingConnectRateRes;
        String negotiateDeniedBoardingUpliftRes = VTSDeniedBoardingAdapter.negotiateDeniedBoardingUplift(956L, "CREW");
        notes = notes + ("," + negotiateDeniedBoardingUpliftRes);
        long decayedDeniedBoardingBalanceRes = VTSDeniedBoarding.decayedDeniedBoardingBalance(899L, 2457L);
        score += decayedDeniedBoardingBalanceRes;
        long checkDigitDeniedBoardingRes = VTSDeniedBoarding.checkDigitDeniedBoarding(2005L);
        score += checkDigitDeniedBoardingRes;
        long rankDeniedBoardingRes = VTSDeniedBoarding.rankDeniedBoarding(units * 4L + 20L, units * 6L + 36L, units * 6L + 5L, (units % 2L) == 0L);
        score += rankDeniedBoardingRes;
        String gradeDeniedBoardingTowScoreRes = VTSDeniedBoardingPolicy.gradeDeniedBoardingTowScore(units * 1L + 32L, units * 3L + 7L, units * 6L + 9L);
        notes = notes + (";" + gradeDeniedBoardingTowScoreRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceDeniedBoardingMileageRes = VTSDeniedBoardingJob.runningBalanceDeniedBoardingMileage(new ArrayList<>(List.of(74L, 28L, 18L)), 1313L);
        score += runningBalanceDeniedBoardingMileageRes;
        double yieldPerMileDeniedBoardingBoardingRes = VTSDeniedBoardingCalc.yieldPerMileDeniedBoardingBoarding((double) units * 1.63 + 28.0, (double) units * 1.9 + 8.3);
        score += (long) yieldPerMileDeniedBoardingBoardingRes;
        String decideDeniedBoardingRampTreeRes = VTSDeniedBoardingPolicy.decideDeniedBoardingRampTree(units * 5L + 26L, units * 6L + 1L, units * 4L + 24L);
        notes = notes + ("/" + decideDeniedBoardingRampTreeRes);
        boolean absorbDeniedBoardingMealAcceptsRes = VTSDeniedBoardingHandler.absorbDeniedBoardingMealAccepts("rebook", 657L, 2145L);
        if (absorbDeniedBoardingMealAcceptsRes) score += 8L;
        long batchCountDeniedBoardingMealRes = VTSDeniedBoardingJob.batchCountDeniedBoardingMeal(new ArrayList<>(List.of(84L, 10L, 29L, 56L, 69L)), 904L);
        score += batchCountDeniedBoardingMealRes;
        double reserveFuelKgDeniedBoardingHoldRes = VTSDeniedBoardingCalc.reserveFuelKgDeniedBoardingHold((double) units * 1.88 + 15.7, (double) units * 1.2 + 12.5, (double) units * 2.45 + 28.9);
        score += (long) reserveFuelKgDeniedBoardingHoldRes;
        long validateDeniedBoardingMileageErrorsRes = VTSDeniedBoardingValidator.validateDeniedBoardingMileageErrors(units * 2L + 13L, units * 6L + 36L, units * 3L + 35L);
        score += validateDeniedBoardingMileageErrorsRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetDeniedBoardingBeltOkRes = VTSDeniedBoardingValidator.vetDeniedBoardingBeltOk(units * 8L + 6L, units * 2L + 21L);
        if (vetDeniedBoardingBeltOkRes) score += 2L;
        String classifyDeniedBoardingStandLadderRes = VTSDeniedBoardingPolicy.classifyDeniedBoardingStandLadder(1417L, 1528L);
        notes = notes + ("/" + classifyDeniedBoardingStandLadderRes);
        String gaugeDeniedBoardingFillRes = VTSDeniedBoarding.gaugeDeniedBoardingFill(2199L, 1616L);
        notes = notes + (";" + gaugeDeniedBoardingFillRes);
        long longestStreakDeniedBoardingCrewRes = VTSDeniedBoardingJob.longestStreakDeniedBoardingCrew(new ArrayList<>(List.of(units * 3L + 14L, units * 5L + 11L, units * 2L + 30L, units * 9L + 12L)), units * 3L + 24L);
        score += longestStreakDeniedBoardingCrewRes;
        long fairShareDeniedBoardingRes = VTSDeniedBoarding.fairShareDeniedBoarding(units * 1L + 9L, units * 5L + 24L);
        score += fairShareDeniedBoardingRes;
        double deiceFluidLitresDeniedBoardingDeiceRes = VTSDeniedBoardingCalc.deiceFluidLitresDeniedBoardingDeice((double) units * 0.69 + 27.3, (double) units * 3.73 + 10.9, (double) units * 1.34 + 3.0);
        score += (long) deiceFluidLitresDeniedBoardingDeiceRes;
        long runningBalanceDeniedBoardingSlottingRes = VTSDeniedBoardingJob.runningBalanceDeniedBoardingSlotting(new ArrayList<>(List.of(units * 2L + 2L, units * 2L + 36L, units * 8L + 20L, units * 3L + 14L, units * 7L + 34L)), units * 7L + 29L);
        score += runningBalanceDeniedBoardingSlottingRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyDeniedBoardingRes = VTSDeniedBoarding.steppedPenaltyDeniedBoarding(1963L, 539L);
        score += steppedPenaltyDeniedBoardingRes;
        List<Long> tallyBandsDeniedBoardingFuelRes = VTSDeniedBoardingJob.tallyBandsDeniedBoardingFuel(new ArrayList<>(List.of(units * 4L + 31L, units * 6L + 9L, units * 5L + 24L)));
        score += tallyBandsDeniedBoardingFuelRes.size();
        long cappedAverageDeniedBoardingRes = VTSDeniedBoarding.cappedAverageDeniedBoarding(new ArrayList<>(List.of(79L, 50L, 4L, 73L, 29L)), new ArrayList<>(List.of(69L, 73L, 67L, 40L, 29L)));
        score += cappedAverageDeniedBoardingRes;
        double crewDutyHoursDeniedBoardingSlotRes = VTSDeniedBoardingCalc.crewDutyHoursDeniedBoardingSlot((double) units * 2.76 + 27.1, (double) units * 3.03 + 19.5, (double) units * 1.52 + 5.9);
        score += (long) crewDutyHoursDeniedBoardingSlotRes;
        long collapseRepeatsDeniedBoardingBlockRes = VTSDeniedBoardingJob.collapseRepeatsDeniedBoardingBlock(new ArrayList<>(List.of(units * 6L + 2L, units * 2L + 38L, units * 7L + 3L, units * 8L + 26L)));
        score += collapseRepeatsDeniedBoardingBlockRes;
        long missedRunsDeniedBoardingBoardingRes = VTSDeniedBoardingSchedule.missedRunsDeniedBoardingBoarding(units * 2L + 16L, units * 9L + 29L);
        score += missedRunsDeniedBoardingBoardingRes;
        String stampDeniedBoardingCargoRes = VTSDeniedBoardingAuditHook.stampDeniedBoardingCargo(caseId + "-d", caseId + "-b", units * 2L + 9L, units * 7L + 27L);
        notes = notes + (";" + stampDeniedBoardingCargoRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueDeniedBoardingMealRes = VTSDeniedBoardingSchedule.isDueDeniedBoardingMeal(units * 2L + 30L, units * 5L + 22L, units * 5L + 6L);
        if (isDueDeniedBoardingMealRes) score += 2L;
        boolean screenDeniedBoardingRerouteOkRes = VTSDeniedBoardingValidator.screenDeniedBoardingRerouteOk(109L, 2767L);
        if (screenDeniedBoardingRerouteOkRes) score += 2L;
        String snapshotDeniedBoardingPalletRes = VTSDeniedBoardingMapper.snapshotDeniedBoardingPallet(units * 8L + 11L, units * 4L + 4L);
        notes = notes + ("/" + snapshotDeniedBoardingPalletRes);
        double delayCompensationDeniedBoardingMileageRes = VTSDeniedBoardingCalc.delayCompensationDeniedBoardingMileage((double) units * 1.71 + 19.6, (double) units * 1.12 + 29.1, (double) units * 2.4 + 3.4, (double) units * 2.62 + 2.4, (double) units * 3.85 + 15.7);
        score += (long) delayCompensationDeniedBoardingMileageRes;
        boolean respondDeniedBoardingBagAcceptsRes = VTSDeniedBoardingHandler.respondDeniedBoardingBagAccepts("stand", units * 8L + 10L, units * 6L + 38L);
        if (respondDeniedBoardingBagAcceptsRes) score += 3L;
        String trailDeniedBoardingCrewRes = VTSDeniedBoardingAuditHook.trailDeniedBoardingCrew("desk", "desk", 1051L, 537L);
        notes = notes + (";" + trailDeniedBoardingCrewRes);
        String negotiateDeniedBoardingCargoRes = VTSDeniedBoardingAdapter.negotiateDeniedBoardingCargo(2210L, "HOLD");
        notes = notes + (";" + negotiateDeniedBoardingCargoRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreDeniedBoardingRes = VTSDeniedBoarding.scoreDeniedBoarding(696L, 1443L, 1143L, true);
        score += scoreDeniedBoardingRes;
        double yieldPerMileDeniedBoardingApronRes = VTSDeniedBoardingCalc.yieldPerMileDeniedBoardingApron((double) units * 0.7 + 22.1, (double) units * 3.74 + 15.7);
        score += (long) yieldPerMileDeniedBoardingApronRes;
        long validateDeniedBoardingRerouteErrorsRes = VTSDeniedBoardingValidator.validateDeniedBoardingRerouteErrors(1577L, 2196L);
        score += validateDeniedBoardingRerouteErrorsRes;
        long longestStreakDeniedBoardingFareRes = VTSDeniedBoardingJob.longestStreakDeniedBoardingFare(new ArrayList<>(List.of(29L, 40L, 66L, 43L)), 800L);
        score += longestStreakDeniedBoardingFareRes;
        long bucketDeniedBoardingRes = VTSDeniedBoarding.bucketDeniedBoarding(2013L, 1464L);
        score += bucketDeniedBoardingRes;
        long delayDeniedBoardingRetryRes = VTSDeniedBoarding.delayDeniedBoardingRetry(1593L, 2637L, 1097L);
        score += delayDeniedBoardingRetryRes;
        long pointsLoadingDeniedBoardingRes = VTSDeniedBoarding.pointsLoadingDeniedBoarding(units * 3L + 8L, units * 1L + 25L);
        score += pointsLoadingDeniedBoardingRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyDeniedBoardingUpliftRes = VTSDeniedBoardingPolicy.classifyDeniedBoardingUplift(2504L, 1478L, 2521L);
        notes = notes + ("," + classifyDeniedBoardingUpliftRes);
        String negotiateDeniedBoardingHoldRes = VTSDeniedBoardingAdapter.negotiateDeniedBoardingHold(715L, "HOLD");
        notes = notes + ("," + negotiateDeniedBoardingHoldRes);
        long receiveDeniedBoardingWeatherWeightRes = VTSDeniedBoardingHandler.receiveDeniedBoardingWeatherWeight("volunteer", 2607L, 1358L);
        score += receiveDeniedBoardingWeatherWeightRes;
        String respondDeniedBoardingLoadRes = VTSDeniedBoardingHandler.respondDeniedBoardingLoad("unknown", units * 9L + 16L);
        notes = notes + ("/" + respondDeniedBoardingLoadRes);
        double reserveFuelKgDeniedBoardingTurnRes = VTSDeniedBoardingCalc.reserveFuelKgDeniedBoardingTurn((double) units * 2.34 + 11.4, (double) units * 3.72 + 12.4, (double) units * 0.51 + 29.8);
        score += (long) reserveFuelKgDeniedBoardingTurnRes;
        String severityDeniedBoardingSlottingRes = VTSDeniedBoardingAuditHook.severityDeniedBoardingSlotting(caseId + "-a", units * 1L + 21L, units * 5L + 40L);
        notes = notes + (";" + severityDeniedBoardingSlottingRes);
        double reserveFuelKgDeniedBoardingDispatchRes = VTSDeniedBoardingCalc.reserveFuelKgDeniedBoardingDispatch((double) units * 3.21 + 21.8, (double) units * 1.05 + 3.3, (double) units * 1.8 + 3.6);
        score += (long) reserveFuelKgDeniedBoardingDispatchRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean enforceDeniedBoardingLimitRes = VTSDeniedBoarding.enforceDeniedBoardingLimit(14.2, 95.4, 72.5);
        if (enforceDeniedBoardingLimitRes) score += 7L;
        long runningBalanceDeniedBoardingDispatchRes = VTSDeniedBoardingJob.runningBalanceDeniedBoardingDispatch(new ArrayList<>(List.of(units * 2L + 9L, units * 9L + 1L, units * 4L + 16L, units * 5L + 2L, units * 5L + 22L)), units * 7L + 16L);
        score += runningBalanceDeniedBoardingDispatchRes;
        long checkDeniedBoardingDeiceErrorsRes = VTSDeniedBoardingValidator.checkDeniedBoardingDeiceErrors(1564L, 2938L, 2338L);
        score += checkDeniedBoardingDeiceErrorsRes;
        long decodeDeniedBoardingSlotRes = VTSDeniedBoardingAdapter.decodeDeniedBoardingSlot("TAXI");
        score += decodeDeniedBoardingSlotRes;
        double yieldPerMileDeniedBoardingMileageRes = VTSDeniedBoardingCalc.yieldPerMileDeniedBoardingMileage((double) units * 1.72 + 13.8, (double) units * 2.97 + 23.2);
        score += (long) yieldPerMileDeniedBoardingMileageRes;
        long decodeDeniedBoardingFuelRes = VTSDeniedBoardingAdapter.decodeDeniedBoardingFuel("RAMP");
        score += decodeDeniedBoardingFuelRes;
        long sampledSumDeniedBoardingMealRes = VTSDeniedBoardingJob.sampledSumDeniedBoardingMeal(new ArrayList<>(List.of(units * 4L + 30L, units * 8L + 6L, units * 1L + 28L, units * 5L + 7L)));
        score += sampledSumDeniedBoardingMealRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForDeniedBoardingRes = VTSDeniedBoarding.windowForDeniedBoarding(1047L, 6L);
        notes = notes + ("/" + windowForDeniedBoardingRes);
        long nextOpenDayDeniedBoardingBagRes = VTSDeniedBoardingSchedule.nextOpenDayDeniedBoardingBag(units * 6L + 36L, new ArrayList<>(List.of(units * 7L + 13L, units * 7L + 37L, units * 6L + 35L, units * 1L + 22L, units * 2L + 26L)));
        score += nextOpenDayDeniedBoardingBagRes;
        String decideDeniedBoardingManifestScoreRes = VTSDeniedBoardingPolicy.decideDeniedBoardingManifestScore(1824L, 1917L, 597L);
        notes = notes + ("," + decideDeniedBoardingManifestScoreRes);
        long inspectDeniedBoardingManifestErrorsRes = VTSDeniedBoardingValidator.inspectDeniedBoardingManifestErrors(units * 9L + 19L, units * 8L + 16L, units * 5L + 27L);
        score += inspectDeniedBoardingManifestErrorsRes;
        String exportDeniedBoardingFuelRes = VTSDeniedBoardingMapper.exportDeniedBoardingFuel(units * 9L + 11L, units * 7L + 14L);
        notes = notes + (";" + exportDeniedBoardingFuelRes);
        String trailDeniedBoardingLoungeRes = VTSDeniedBoardingAuditHook.trailDeniedBoardingLounge(caseId + "-c", caseId + "-a", units * 7L + 38L, units * 2L + 24L);
        notes = notes + ("/" + trailDeniedBoardingLoungeRes);
        long prorateDeniedBoardingDaysRes = VTSDeniedBoarding.prorateDeniedBoardingDays(2138L, 1952L, 550L);
        score += prorateDeniedBoardingDaysRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessDeniedBoardingCouponRes = VTSDeniedBoardingJob.excessDeniedBoardingCoupon(new ArrayList<>(List.of(65L, 8L, 46L, 37L, 83L)), 1814L);
        score += excessDeniedBoardingCouponRes;
        long freeUnitDeniedBoardingRes = VTSDeniedBoarding.freeUnitDeniedBoarding(units * 4L + 13L, units * 6L + 4L);
        score += freeUnitDeniedBoardingRes;
        String severityDeniedBoardingApronRes = VTSDeniedBoardingAuditHook.severityDeniedBoardingApron("batch", 861L, 2994L);
        notes = notes + ("/" + severityDeniedBoardingApronRes);
        long collapseRepeatsDeniedBoardingDispatchRes = VTSDeniedBoardingJob.collapseRepeatsDeniedBoardingDispatch(new ArrayList<>(List.of(units * 7L + 35L, units * 2L + 4L, units * 9L + 9L)));
        score += collapseRepeatsDeniedBoardingDispatchRes;
        String digestDeniedBoardingMealStandRes = VTSDeniedBoardingMapper.digestDeniedBoardingMealStand(units * 2L + 8L, units * 5L + 31L, units * 5L + 2L);
        notes = notes + ("/" + digestDeniedBoardingMealStandRes);
        String validateDeniedBoardingRampVerdictRes = VTSDeniedBoardingValidator.validateDeniedBoardingRampVerdict(units * 6L + 14L, units * 8L + 28L);
        notes = notes + (";" + validateDeniedBoardingRampVerdictRes);
        String receiveDeniedBoardingSlottingStrictRes = VTSDeniedBoardingHandler.receiveDeniedBoardingSlottingStrict("rebook", 512L, 32L);
        notes = notes + ("," + receiveDeniedBoardingSlottingStrictRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunDeniedBoardingSectorRes = VTSDeniedBoardingSchedule.nextRunDeniedBoardingSector(units * 2L + 31L);
        score += nextRunDeniedBoardingSectorRes;
        double tripFuelKgDeniedBoardingConnectRes = VTSDeniedBoardingCalc.tripFuelKgDeniedBoardingConnect((double) units * 2.74 + 20.2, (double) units * 3.07 + 10.1, (double) units * 1.11 + 20.3, (double) units * 2.65 + 16.4);
        score += (long) tripFuelKgDeniedBoardingConnectRes;
        long nextOpenDayDeniedBoardingBoardingRes = VTSDeniedBoardingSchedule.nextOpenDayDeniedBoardingBoarding(units * 7L + 20L, new ArrayList<>(List.of(units * 8L + 20L, units * 4L + 8L, units * 4L + 13L, units * 2L + 2L, units * 7L + 29L)));
        score += nextOpenDayDeniedBoardingBoardingRes;
        String checkDeniedBoardingTaxiNotesRes = VTSDeniedBoardingValidator.checkDeniedBoardingTaxiNotes(units * 2L + 20L, units * 1L + 6L);
        notes = notes + (";" + checkDeniedBoardingTaxiNotesRes);
        long nextRunDeniedBoardingTaxiMealRes = VTSDeniedBoardingSchedule.nextRunDeniedBoardingTaxiMeal(131L);
        score += nextRunDeniedBoardingTaxiMealRes;
        long batchCountDeniedBoardingBagRes = VTSDeniedBoardingJob.batchCountDeniedBoardingBag(new ArrayList<>(List.of(70L, 50L, 71L)), 192L);
        score += batchCountDeniedBoardingBagRes;
        boolean inspectDeniedBoardingCabinOkRes = VTSDeniedBoardingValidator.inspectDeniedBoardingCabinOk(units * 3L + 12L, units * 9L + 31L);
        if (inspectDeniedBoardingCabinOkRes) score += 1L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbDeniedBoardingDispatchStrictRes = VTSDeniedBoardingHandler.absorbDeniedBoardingDispatchStrict("volunteer", 2443L, 32L);
        notes = notes + ("|" + absorbDeniedBoardingDispatchStrictRes);
        long receiveDeniedBoardingTaxiWeightRes = VTSDeniedBoardingHandler.receiveDeniedBoardingTaxiWeight("enforce", 2361L, 2434L);
        score += receiveDeniedBoardingTaxiWeightRes;
        long averageDeniedBoardingWeightedRes = VTSDeniedBoarding.averageDeniedBoardingWeighted(new ArrayList<>(List.of(38L, 46L, 60L)), new ArrayList<>(List.of(45L, 73L, 36L)));
        score += averageDeniedBoardingWeightedRes;
        long envelopeSumDeniedBoardingRampRes = VTSDeniedBoardingAdapter.envelopeSumDeniedBoardingRamp(new ArrayList<>(List.of(units * 2L + 32L, units * 9L + 24L, units * 2L + 35L, units * 8L + 8L, units * 4L + 35L)));
        score += envelopeSumDeniedBoardingRampRes;
        String screenDeniedBoardingFuelVerdictRes = VTSDeniedBoardingValidator.screenDeniedBoardingFuelVerdict(108L, 1354L);
        notes = notes + (";" + screenDeniedBoardingFuelVerdictRes);
        long excessDeniedBoardingBagRes = VTSDeniedBoardingJob.excessDeniedBoardingBag(new ArrayList<>(List.of(units * 8L + 32L, units * 7L + 25L, units * 8L + 13L, units * 4L + 38L)), units * 8L + 10L);
        score += excessDeniedBoardingBagRes;
        long locateDeniedBoardingTwinRes = VTSDeniedBoarding.locateDeniedBoardingTwin(new ArrayList<>(List.of(units * 4L + 23L, units * 7L + 34L, units * 8L + 10L, units * 3L + 3L)), units * 5L + 24L, units * 6L + 15L);
        score += locateDeniedBoardingTwinRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeDeniedBoardingBagRes = VTSDeniedBoardingCalc.bagExcessFeeDeniedBoardingBag((double) units * 1.16 + 23.1, (double) units * 1.02 + 19.2, (double) units * 1.97 + 3.2, (double) units * 3.9 + 30.0);
        score += (long) bagExcessFeeDeniedBoardingBagRes;
        long nextRunDeniedBoardingTaxiRes = VTSDeniedBoardingSchedule.nextRunDeniedBoardingTaxi(units * 5L + 27L);
        score += nextRunDeniedBoardingTaxiRes;
        String negotiateDeniedBoardingRadarUpliftRes = VTSDeniedBoardingAdapter.negotiateDeniedBoardingRadarUplift(2339L, "BAG");
        notes = notes + ("/" + negotiateDeniedBoardingRadarUpliftRes);
        String classifyDeniedBoardingSlotTreeRes = VTSDeniedBoardingPolicy.classifyDeniedBoardingSlotTree(units * 8L + 4L, units * 2L + 21L, units * 2L + 40L);
        notes = notes + ("," + classifyDeniedBoardingSlotTreeRes);
        long reactDeniedBoardingCrewAmountRes = VTSDeniedBoardingHandler.reactDeniedBoardingCrewAmount("rebook", units * 1L + 27L, units * 7L + 31L);
        score += reactDeniedBoardingCrewAmountRes;
        long missedRunsDeniedBoardingSlotRes = VTSDeniedBoardingSchedule.missedRunsDeniedBoardingSlot(2098L, 1996L);
        score += missedRunsDeniedBoardingSlotRes;
        String routeDeniedBoardingPushbackRes = VTSDeniedBoardingPolicy.routeDeniedBoardingPushback(443L, 1072L, 352L);
        notes = notes + ("|" + routeDeniedBoardingPushbackRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // DeniedBoarding review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long interpolateDeniedBoardingRes = VTSDeniedBoarding.interpolateDeniedBoarding(56L);
        score += interpolateDeniedBoardingRes;
        long excessDeniedBoardingSlotRes = VTSDeniedBoardingJob.excessDeniedBoardingSlot(new ArrayList<>(List.of(units * 8L + 8L, units * 7L + 4L, units * 7L + 17L, units * 5L + 29L)), units * 1L + 11L);
        score += excessDeniedBoardingSlotRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewDeniedBoarding(String caseId, long units) {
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
