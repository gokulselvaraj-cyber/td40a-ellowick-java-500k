package com.vantersea.ticketing;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one Booking: runs every rule and layer of the entity in steps. */
public final class VTSBookingReview {
    private VTSBookingReview() {}

    // Booking review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateBookingManifestRes = VTSBookingAdapter.negotiateBookingManifest(1034L, "COUPON");
        notes = notes + (";" + negotiateBookingManifestRes);
        String viewBookingCargoRes = VTSBookingMapper.viewBookingCargo("A1", units * 1L + 15L, units * 6L + 24L);
        notes = notes + ("/" + viewBookingCargoRes);
        List<Long> apportionBookingLinesRes = VTSBooking.apportionBookingLines(706L, new ArrayList<>(List.of(58L, 77L, 18L, 19L)));
        score += apportionBookingLinesRes.size();
        String labelBookingSectorRes = VTSBookingMapper.labelBookingSector(units * 2L + 36L, units * 4L + 38L, "");
        notes = notes + (";" + labelBookingSectorRes);
        String summaryBookingFareRes = VTSBookingMapper.summaryBookingFare(units * 3L + 25L, "A1");
        notes = notes + ("|" + summaryBookingFareRes);
        String judgeBookingBeltRes = VTSBookingPolicy.judgeBookingBelt(1638L, 2766L, 1334L);
        notes = notes + ("|" + judgeBookingBeltRes);
        String stampBookingRampRes = VTSBookingAuditHook.stampBookingRamp("desk", "ops", 237L, 2527L);
        notes = notes + ("/" + stampBookingRampRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateBookingPushbackRes = VTSBookingAdapter.negotiateBookingPushback(2750L, "DISPATCH");
        notes = notes + (";" + negotiateBookingPushbackRes);
        String classifyBookingCrewTreeRes = VTSBookingPolicy.classifyBookingCrewTree(units * 8L + 6L, units * 8L + 25L, units * 5L + 34L);
        notes = notes + ("," + classifyBookingCrewTreeRes);
        long envelopeSumBookingGalleyRes = VTSBookingAdapter.envelopeSumBookingGalley(new ArrayList<>(List.of(units * 5L + 12L, units * 1L + 30L, units * 2L + 10L, units * 5L + 31L)));
        score += envelopeSumBookingGalleyRes;
        long vetBookingBlockErrorsRes = VTSBookingValidator.vetBookingBlockErrors(1102L, 1974L);
        score += vetBookingBlockErrorsRes;
        String classifyBookingFareTreeRes = VTSBookingPolicy.classifyBookingFareTree(2269L, 1689L, 1593L);
        notes = notes + ("/" + classifyBookingFareTreeRes);
        long parityBookingRes = VTSBooking.parityBooking(units * 8L + 32L);
        score += parityBookingRes;
        double deiceFluidLitresBookingRampRes = VTSBookingCalc.deiceFluidLitresBookingRamp((double) units * 1.07 + 12.2, (double) units * 0.95 + 25.3, (double) units * 2.05 + 2.4);
        score += (long) deiceFluidLitresBookingRampRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondBookingLoadAmountRes = VTSBookingHandler.respondBookingLoadAmount("refund", 771L, 2641L);
        score += respondBookingLoadAmountRes;
        String classifyBookingFareLadderRes = VTSBookingPolicy.classifyBookingFareLadder(units * 6L + 14L, units * 7L + 23L);
        notes = notes + (";" + classifyBookingFareLadderRes);
        String summaryBookingManifestRes = VTSBookingMapper.summaryBookingManifest("B2", units * 6L + 31L);
        notes = notes + ("," + summaryBookingManifestRes);
        boolean enforceBookingLimitRes = VTSBooking.enforceBookingLimit(2.6, 103.2, 14.1);
        if (enforceBookingLimitRes) score += 8L;
        long apportionBookingRes = VTSBooking.apportionBooking(620L, 467L, 473L);
        score += apportionBookingRes;
        long pointsLoadingBookingRes = VTSBooking.pointsLoadingBooking(21L, 2685L);
        score += pointsLoadingBookingRes;
        boolean screenBookingCrewOkRes = VTSBookingValidator.screenBookingCrewOk(1798L, 923L);
        if (screenBookingCrewOkRes) score += 8L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestBookingHangarRes = VTSBookingMapper.digestBookingHangar("A1", units * 5L + 3L);
        notes = notes + (";" + digestBookingHangarRes);
        String checkpointBookingTaxiRes = VTSBookingAuditHook.checkpointBookingTaxi("desk", 583L);
        notes = notes + ("," + checkpointBookingTaxiRes);
        long envelopeSumBookingPushbackRes = VTSBookingAdapter.envelopeSumBookingPushback(new ArrayList<>(List.of(24L, 57L, 72L, 71L)));
        score += envelopeSumBookingPushbackRes;
        long reconcileBookingRes = VTSBooking.reconcileBooking(new ArrayList<>(List.of(72L, 28L, 23L)), new ArrayList<>(List.of(69L, 71L, 31L, 10L)), 2869L);
        score += reconcileBookingRes;
        long excessBookingPaxRes = VTSBookingJob.excessBookingPax(new ArrayList<>(List.of(units * 2L + 37L, units * 2L + 39L, units * 9L + 17L)), units * 8L + 14L);
        score += excessBookingPaxRes;
        long absorbBookingMealWeightRes = VTSBookingHandler.absorbBookingMealWeight("block", units * 4L + 15L, units * 2L + 2L);
        score += absorbBookingMealWeightRes;
        long runningBalanceBookingRerouteRes = VTSBookingJob.runningBalanceBookingReroute(new ArrayList<>(List.of(units * 4L + 40L, units * 9L + 15L, units * 2L + 2L)), units * 1L + 31L);
        score += runningBalanceBookingRerouteRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursBookingSectorRes = VTSBookingCalc.crewDutyHoursBookingSector((double) units * 0.58 + 6.3, (double) units * 2.79 + 10.7, (double) units * 2.66 + 2.5);
        score += (long) crewDutyHoursBookingSectorRes;
        String auditBookingTowRes = VTSBookingAuditHook.auditBookingTow("agent", "batch", 1351L, 1296L);
        notes = notes + ("/" + auditBookingTowRes);
        long averageBookingWeightedRes = VTSBooking.averageBookingWeighted(new ArrayList<>(List.of(43L, 86L, 48L)), new ArrayList<>(List.of(9L, 29L, 83L, 90L)));
        score += averageBookingWeightedRes;
        double loadFactorPctBookingRerouteRes = VTSBookingCalc.loadFactorPctBookingReroute((double) units * 3.73 + 22.0, (double) units * 3.53 + 8.6);
        score += (long) loadFactorPctBookingRerouteRes;
        String auditBookingMileageRes = VTSBookingAuditHook.auditBookingMileage("ops", "batch", 303L, 468L);
        notes = notes + ("," + auditBookingMileageRes);
        String stampBookingGalleyRes = VTSBookingAuditHook.stampBookingGalley(caseId + "-b", caseId + "-c", units * 1L + 19L, units * 8L + 21L);
        notes = notes + ("|" + stampBookingGalleyRes);
        boolean vetBookingApronRes = VTSBookingValidator.vetBookingApron(2470L, 361L);
        if (vetBookingApronRes) score += 4L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeBookingWeatherRes = VTSBookingAdapter.encodeBookingWeather(units * 2L + 10L);
        notes = notes + (";" + encodeBookingWeatherRes);
        long bucketBookingRes = VTSBooking.bucketBooking(units * 2L + 33L, units * 3L + 40L);
        score += bucketBookingRes;
        long excessBookingRampRes = VTSBookingJob.excessBookingRamp(new ArrayList<>(List.of(36L, 31L, 44L, 57L, 32L)), 1127L);
        score += excessBookingRampRes;
        boolean isDueBookingRerouteRes = VTSBookingSchedule.isDueBookingReroute(units * 3L + 18L, units * 2L + 29L, units * 9L + 21L);
        if (isDueBookingRerouteRes) score += 4L;
        double turnBufferMinBookingStandRes = VTSBookingCalc.turnBufferMinBookingStand((double) units * 1.27 + 5.9, (double) units * 0.8 + 15.3, (double) units * 2.55 + 23.4, (double) units * 3.66 + 10.1);
        score += (long) turnBufferMinBookingStandRes;
        long unmatchedBookingRes = VTSBooking.unmatchedBooking(new ArrayList<>(List.of(units * 7L + 13L, units * 6L + 21L, units * 8L + 24L)), new ArrayList<>(List.of(units * 9L + 3L, units * 7L + 14L, units * 3L + 19L)), units * 4L + 11L);
        score += unmatchedBookingRes;
        String stampBookingRes = VTSBooking.stampBooking("agent", "desk", 2725L, 464L);
        notes = notes + ("/" + stampBookingRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectBookingKioskMaskRes = VTSBookingValidator.inspectBookingKioskMask(1376L, 2315L);
        score += inspectBookingKioskMaskRes;
        long collapseRepeatsBookingBagRes = VTSBookingJob.collapseRepeatsBookingBag(new ArrayList<>(List.of(units * 8L + 5L, units * 4L + 15L, units * 6L + 39L, units * 2L + 16L)));
        score += collapseRepeatsBookingBagRes;
        long collapseRepeatsBookingDispatchRes = VTSBookingJob.collapseRepeatsBookingDispatch(new ArrayList<>(List.of(units * 3L + 38L, units * 9L + 17L, units * 8L + 12L, units * 8L + 4L, units * 8L + 33L)));
        score += collapseRepeatsBookingDispatchRes;
        boolean checkBookingMealRes = VTSBookingValidator.checkBookingMeal(1726L, 2255L);
        if (checkBookingMealRes) score += 4L;
        long checkBookingUpgradeErrorsRes = VTSBookingValidator.checkBookingUpgradeErrors(2163L, 1478L);
        score += checkBookingUpgradeErrorsRes;
        long netDifferenceBookingRes = VTSBooking.netDifferenceBooking(new ArrayList<>(List.of(4L, 81L, 52L, 16L)), new ArrayList<>(List.of(81L, 62L, 79L, 3L, 34L)), 2382L);
        score += netDifferenceBookingRes;
        long countOverBookingRes = VTSBooking.countOverBooking(new ArrayList<>(List.of(units * 3L + 27L, units * 5L + 13L, units * 4L + 17L, units * 4L + 8L)), units * 4L + 27L);
        score += countOverBookingRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfBookingApronRes = VTSBookingJob.spreadOfBookingApron(new ArrayList<>(List.of(units * 6L + 9L, units * 5L + 40L, units * 2L + 11L, units * 1L + 39L, units * 8L + 12L)));
        score += spreadOfBookingApronRes;
        long quoteBookingSectorWeightRes = VTSBooking.quoteBookingSectorWeight(units * 3L + 34L);
        score += quoteBookingSectorWeightRes;
        double bagExcessFeeBookingPushbackRes = VTSBookingCalc.bagExcessFeeBookingPushback((double) units * 2.71 + 16.1, (double) units * 3.48 + 28.4, (double) units * 1.05 + 10.1, (double) units * 3.85 + 19.8);
        score += (long) bagExcessFeeBookingPushbackRes;
        String checkBookingPalletNotesRes = VTSBookingValidator.checkBookingPalletNotes(units * 5L + 11L, units * 4L + 31L);
        notes = notes + ("|" + checkBookingPalletNotesRes);
        String judgeBookingCabinScoreRes = VTSBookingPolicy.judgeBookingCabinScore(694L, 2975L, 2508L);
        notes = notes + ("," + judgeBookingCabinScoreRes);
        boolean isDueBookingRampRes = VTSBookingSchedule.isDueBookingRamp(units * 5L + 23L, units * 7L + 30L, units * 3L + 33L);
        if (isDueBookingRampRes) score += 9L;
        double loadFactorPctBookingManifestRes = VTSBookingCalc.loadFactorPctBookingManifest((double) units * 1.83 + 6.3, (double) units * 2.19 + 22.9);
        score += (long) loadFactorPctBookingManifestRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfBookingBlockRes = VTSBookingJob.spreadOfBookingBlock(new ArrayList<>(List.of(units * 1L + 17L, units * 7L + 6L, units * 1L + 19L, units * 8L + 12L)));
        score += spreadOfBookingBlockRes;
        String judgeBookingMealLadderRes = VTSBookingPolicy.judgeBookingMealLadder(2083L, 2351L);
        notes = notes + ("|" + judgeBookingMealLadderRes);
        double delayCompensationBookingRerouteRes = VTSBookingCalc.delayCompensationBookingReroute((double) units * 3.38 + 3.3, (double) units * 1.23 + 22.5, (double) units * 1.48 + 20.1, (double) units * 1.89 + 29.8, (double) units * 3.46 + 13.3);
        score += (long) delayCompensationBookingRerouteRes;
        List<Long> tallyBandsBookingCrewRes = VTSBookingJob.tallyBandsBookingCrew(new ArrayList<>(List.of(8L, 29L, 86L)));
        score += tallyBandsBookingCrewRes.size();
        long batchCountBookingDispatchRes = VTSBookingJob.batchCountBookingDispatch(new ArrayList<>(List.of(47L, 90L, 65L, 6L, 84L)), 842L);
        score += batchCountBookingDispatchRes;
        String wrapBookingUpliftRes = VTSBookingAdapter.wrapBookingUplift("??", 2623L);
        notes = notes + ("|" + wrapBookingUpliftRes);
        long longestStreakBookingBeltRes = VTSBookingJob.longestStreakBookingBelt(new ArrayList<>(List.of(80L, 29L, 50L, 71L, 68L)), 1313L);
        score += longestStreakBookingBeltRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactBookingPushbackAcceptsRes = VTSBookingHandler.reactBookingPushbackAccepts("unknown", units * 8L + 14L, units * 1L + 15L);
        if (reactBookingPushbackAcceptsRes) score += 5L;
        List<Long> tallyBandsBookingSlottingRes = VTSBookingJob.tallyBandsBookingSlotting(new ArrayList<>(List.of(units * 5L + 30L, units * 4L + 23L, units * 2L + 15L, units * 2L + 4L)));
        score += tallyBandsBookingSlottingRes.size();
        long nextRunBookingHangarRes = VTSBookingSchedule.nextRunBookingHangar(units * 7L + 17L);
        score += nextRunBookingHangarRes;
        long escalateBookingRes = VTSBooking.escalateBooking(units * 9L + 37L, units * 4L + 8L);
        score += escalateBookingRes;
        String wrapBookingBoardingRes = VTSBookingAdapter.wrapBookingBoarding("TURN", units * 6L + 38L);
        notes = notes + ("," + wrapBookingBoardingRes);
        double deiceFluidLitresBookingDeiceRes = VTSBookingCalc.deiceFluidLitresBookingDeice((double) units * 0.59 + 20.8, (double) units * 0.69 + 28.8, (double) units * 3.23 + 2.8);
        score += (long) deiceFluidLitresBookingDeiceRes;
        long collapseRepeatsBookingTailRes = VTSBookingJob.collapseRepeatsBookingTail(new ArrayList<>(List.of(units * 4L + 17L, units * 9L + 17L, units * 9L + 30L, units * 4L + 2L)));
        score += collapseRepeatsBookingTailRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowBookingPalletRes = VTSBookingSchedule.windowNowBookingPallet(325L, 2281L);
        notes = notes + ("|" + windowNowBookingPalletRes);
        List<Long> tallyBandsBookingStandRes = VTSBookingJob.tallyBandsBookingStand(new ArrayList<>(List.of(units * 6L + 40L, units * 7L + 14L, units * 2L + 29L, units * 7L + 37L)));
        score += tallyBandsBookingStandRes.size();
        String auditBookingRes = VTSBooking.auditBooking("agent", "batch", 834L, 1309L);
        notes = notes + ("/" + auditBookingRes);
        List<Long> tallyBandsBookingRadarRes = VTSBookingJob.tallyBandsBookingRadar(new ArrayList<>(List.of(units * 4L + 3L, units * 7L + 21L, units * 2L + 21L, units * 4L + 24L, units * 1L + 3L)));
        score += tallyBandsBookingRadarRes.size();
        long bandIndexBookingRes = VTSBooking.bandIndexBooking(1117L, new ArrayList<>(List.of(51L, 38L, 78L, 68L)));
        score += bandIndexBookingRes;
        String severityBookingBlockRes = VTSBookingAuditHook.severityBookingBlock(caseId + "-c", units * 9L + 27L, units * 2L + 28L);
        notes = notes + ("," + severityBookingBlockRes);
        List<Long> spreadBookingRes = VTSBooking.spreadBooking(1782L, new ArrayList<>(List.of(44L, 50L, 86L, 1L, 8L)));
        score += spreadBookingRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampBookingKioskRes = VTSBookingAuditHook.stampBookingKiosk("agent", "batch", 1957L, 909L);
        notes = notes + ("|" + stampBookingKioskRes);
        long collapseRepeatsBookingManifestRes = VTSBookingJob.collapseRepeatsBookingManifest(new ArrayList<>(List.of(units * 6L + 18L, units * 5L + 38L, units * 6L + 8L)));
        score += collapseRepeatsBookingManifestRes;
        boolean handleBookingStandAcceptsRes = VTSBookingHandler.handleBookingStandAccepts("unknown", units * 9L + 13L, units * 1L + 17L);
        if (handleBookingStandAcceptsRes) score += 1L;
        List<Long> rationBookingRes = VTSBooking.rationBooking(new ArrayList<>(List.of(82L, 1L, 18L)), 897L);
        score += rationBookingRes.size();
        String validateBookingDispatchNotesRes = VTSBookingValidator.validateBookingDispatchNotes(2479L, 2924L);
        notes = notes + ("/" + validateBookingDispatchNotesRes);
        String summaryBookingDispatchRes = VTSBookingMapper.summaryBookingDispatch(units * 5L + 7L, units * 5L + 27L);
        notes = notes + (";" + summaryBookingDispatchRes);
        String rateBookingWeatherTreeRes = VTSBookingPolicy.rateBookingWeatherTree(units * 2L + 22L, units * 4L + 24L, units * 4L + 19L);
        notes = notes + ("," + rateBookingWeatherTreeRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapBookingLoadRes = VTSBookingAdapter.wrapBookingLoad("SLOTTING", 2673L);
        notes = notes + (";" + wrapBookingLoadRes);
        String receiveBookingCrewRes = VTSBookingHandler.receiveBookingCrew("meal", 2249L);
        notes = notes + ("/" + receiveBookingCrewRes);
        long interpolateBookingRes = VTSBooking.interpolateBooking(482L);
        score += interpolateBookingRes;
        String checkpointBookingStandRes = VTSBookingAuditHook.checkpointBookingStand("agent", 385L);
        notes = notes + ("/" + checkpointBookingStandRes);
        String exportBookingRampRes = VTSBookingMapper.exportBookingRamp(units * 5L + 37L, "");
        notes = notes + ("|" + exportBookingRampRes);
        double bagExcessFeeBookingFuelRes = VTSBookingCalc.bagExcessFeeBookingFuel((double) units * 1.39 + 17.0, (double) units * 1.68 + 14.5, (double) units * 2.35 + 10.0, (double) units * 1.63 + 7.8);
        score += (long) bagExcessFeeBookingFuelRes;
        String slotForBookingRes = VTSBooking.slotForBooking(units * 2L + 26L, units * 6L + 30L);
        notes = notes + (";" + slotForBookingRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayBookingKioskRes = VTSBookingSchedule.nextOpenDayBookingKiosk(1297L, new ArrayList<>(List.of(15L, 54L, 5L, 77L)));
        score += nextOpenDayBookingKioskRes;
        String wrapBookingSlotRes = VTSBookingAdapter.wrapBookingSlot("DISPATCH", units * 1L + 26L);
        notes = notes + ("," + wrapBookingSlotRes);
        long spreadOfBookingGateRes = VTSBookingJob.spreadOfBookingGate(new ArrayList<>(List.of(units * 5L + 32L, units * 4L + 39L, units * 1L + 27L, units * 7L + 39L)));
        score += spreadOfBookingGateRes;
        long delayBookingRetryRes = VTSBooking.delayBookingRetry(2950L, 83L, 226L);
        score += delayBookingRetryRes;
        List<Long> tallyBandsBookingBoardingRes = VTSBookingJob.tallyBandsBookingBoarding(new ArrayList<>(List.of(units * 4L + 22L, units * 1L + 1L, units * 2L + 1L, units * 2L + 17L)));
        score += tallyBandsBookingBoardingRes.size();
        long dominantBookingLineRes = VTSBooking.dominantBookingLine(new ArrayList<>(List.of(units * 1L + 15L, units * 4L + 23L, units * 6L + 17L, units * 4L + 22L, units * 8L + 7L)), new ArrayList<>(List.of(units * 1L + 23L, units * 2L + 26L, units * 5L + 29L, units * 4L + 25L, units * 5L + 13L)));
        score += dominantBookingLineRes;
        String windowNowBookingRerouteRes = VTSBookingSchedule.windowNowBookingReroute(1828L, 2152L);
        notes = notes + ("," + windowNowBookingRerouteRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectBookingFuelVerdictRes = VTSBookingValidator.inspectBookingFuelVerdict(1442L, 1274L);
        notes = notes + (";" + inspectBookingFuelVerdictRes);
        double yieldPerMileBookingPaxRes = VTSBookingCalc.yieldPerMileBookingPax((double) units * 3.26 + 21.4, (double) units * 2.16 + 27.6);
        score += (long) yieldPerMileBookingPaxRes;
        String vetBookingDispatchNotesRes = VTSBookingValidator.vetBookingDispatchNotes(2326L, 1409L);
        notes = notes + ("|" + vetBookingDispatchNotesRes);
        long envelopeSumBookingPaxRes = VTSBookingAdapter.envelopeSumBookingPax(new ArrayList<>(List.of(units * 5L + 30L, units * 6L + 34L, units * 3L + 6L, units * 1L + 15L, units * 3L + 13L)));
        score += envelopeSumBookingPaxRes;
        List<Long> chunkByLoadBookingBlockRes = VTSBookingJob.chunkByLoadBookingBlock(new ArrayList<>(List.of(77L, 74L, 41L, 56L, 42L)), 1176L);
        score += chunkByLoadBookingBlockRes.size();
        long trendBookingOutlookRes = VTSBooking.trendBookingOutlook(new ArrayList<>(List.of(67L, 71L, 55L, 52L, 15L)), 1336L);
        score += trendBookingOutlookRes;
        long runningBalanceBookingSlotRes = VTSBookingJob.runningBalanceBookingSlot(new ArrayList<>(List.of(89L, 70L, 34L, 88L, 25L)), 1699L);
        score += runningBalanceBookingSlotRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideBookingConnectScoreRes = VTSBookingPolicy.decideBookingConnectScore(units * 7L + 23L, units * 8L + 14L, units * 6L + 21L);
        notes = notes + ("," + decideBookingConnectScoreRes);
        long nextRunBookingBagRes = VTSBookingSchedule.nextRunBookingBag(265L);
        score += nextRunBookingBagRes;
        long bestOfferBookingRes = VTSBooking.bestOfferBooking(306L, 560L, false);
        score += bestOfferBookingRes;
        long roundedPriceBookingRes = VTSBooking.roundedPriceBooking(units * 1L + 27L, units * 2L + 13L, (units % 2L) == 0L);
        score += roundedPriceBookingRes;
        long routeApprovalBookingRes = VTSBooking.routeApprovalBooking(units * 4L + 31L, units * 7L + 33L);
        score += routeApprovalBookingRes;
        long missedRunsBookingConnectRes = VTSBookingSchedule.missedRunsBookingConnect(1363L, 2139L);
        score += missedRunsBookingConnectRes;
        boolean absorbBookingSlotAcceptsRes = VTSBookingHandler.absorbBookingSlotAccepts("pay", 2178L, 1183L);
        if (absorbBookingSlotAcceptsRes) score += 8L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgBookingGalleyRes = VTSBookingCalc.reserveFuelKgBookingGalley((double) units * 1.79 + 12.4, (double) units * 2.6 + 24.3, (double) units * 0.63 + 26.9);
        score += (long) reserveFuelKgBookingGalleyRes;
        String decideBookingHangarLadderRes = VTSBookingPolicy.decideBookingHangarLadder(1807L, 2079L);
        notes = notes + ("," + decideBookingHangarLadderRes);
        String exportBookingSlottingRes = VTSBookingMapper.exportBookingSlotting(units * 6L + 7L, units * 7L + 24L, "A1");
        notes = notes + ("/" + exportBookingSlottingRes);
        String snapshotBookingSectorRes = VTSBookingMapper.snapshotBookingSector("B2", units * 6L + 23L);
        notes = notes + ("/" + snapshotBookingSectorRes);
        String decideBookingConnectLadderRes = VTSBookingPolicy.decideBookingConnectLadder(units * 1L + 39L, units * 7L + 16L);
        notes = notes + ("/" + decideBookingConnectLadderRes);
        long missedRunsBookingManifestRes = VTSBookingSchedule.missedRunsBookingManifest(units * 8L + 12L, units * 3L + 3L);
        score += missedRunsBookingManifestRes;
        String wrapBookingDispatchRes = VTSBookingAdapter.wrapBookingDispatch("MEAL", units * 4L + 14L);
        notes = notes + ("," + wrapBookingDispatchRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateBookingFareNotesRes = VTSBookingValidator.validateBookingFareNotes(736L, 1496L);
        notes = notes + ("," + validateBookingFareNotesRes);
        long vetBookingPushbackMaskRes = VTSBookingValidator.vetBookingPushbackMask(1722L, 2842L);
        score += vetBookingPushbackMaskRes;
        long envelopeSumBookingRampRes = VTSBookingAdapter.envelopeSumBookingRamp(new ArrayList<>(List.of(units * 8L + 32L, units * 4L + 38L, units * 8L + 30L)));
        score += envelopeSumBookingRampRes;
        String settledStateBookingRes = VTSBooking.settledStateBooking(new ArrayList<>(List.of(33L, 6L, 85L, 7L, 39L)));
        notes = notes + ("|" + settledStateBookingRes);
        String exportBookingCargoRes = VTSBookingMapper.exportBookingCargo("A1", units * 8L + 12L, units * 8L + 2L);
        notes = notes + ("/" + exportBookingCargoRes);
        boolean handleBookingRadarAcceptsRes = VTSBookingHandler.handleBookingRadarAccepts("slotting", units * 5L + 1L, units * 6L + 10L);
        if (handleBookingRadarAcceptsRes) score += 5L;
        String labelBookingDeiceRes = VTSBookingMapper.labelBookingDeice(units * 6L + 28L, "B2");
        notes = notes + ("|" + labelBookingDeiceRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreBookingRes = VTSBooking.scoreBooking(205L, 2412L, 2487L, true);
        score += scoreBookingRes;
        long excessBookingDispatchRes = VTSBookingJob.excessBookingDispatch(new ArrayList<>(List.of(70L, 50L, 32L, 25L)), 1255L);
        score += excessBookingDispatchRes;
        long decodeBookingStandRes = VTSBookingAdapter.decodeBookingStand("LOUNGE");
        score += decodeBookingStandRes;
        String summaryBookingCargoRes = VTSBookingMapper.summaryBookingCargo(units * 6L + 3L, "", units * 4L + 26L);
        notes = notes + ("," + summaryBookingCargoRes);
        String judgeBookingFuelRes = VTSBookingPolicy.judgeBookingFuel(2409L, 1394L, 425L);
        notes = notes + (";" + judgeBookingFuelRes);
        boolean checkWindowBookingRes = VTSBooking.checkWindowBooking(1508L, 516L, 1194L);
        if (checkWindowBookingRes) score += 6L;
        String judgeBookingCabinMemberRes = VTSBookingPolicy.judgeBookingCabinMember(units * 6L + 13L, units * 7L + 3L, (units % 2L) == 1L);
        notes = notes + ("," + judgeBookingCabinMemberRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailBookingRes = VTSBooking.trailBooking("batch", "desk", 2809L, 742L);
        notes = notes + (";" + trailBookingRes);
        long luhnBookingReferenceRes = VTSBooking.luhnBookingReference(units * 4L + 33L);
        score += luhnBookingReferenceRes;
        long longestStreakBookingCouponRes = VTSBookingJob.longestStreakBookingCoupon(new ArrayList<>(List.of(84L, 38L, 59L, 37L)), 2225L);
        score += longestStreakBookingCouponRes;
        String classifyBookingLoadRes = VTSBooking.classifyBookingLoad((double) units * 2.77 + 12.9, (double) units * 2.01 + 10.6, (double) units * 3.63 + 22.1);
        notes = notes + ("|" + classifyBookingLoadRes);
        double takeoffMassKgBookingApronRes = VTSBookingCalc.takeoffMassKgBookingApron((double) units * 1.54 + 17.6, (double) units * 1.41 + 11.5, (double) units * 2.07 + 15.5, (double) units * 1.11 + 29.9);
        score += (long) takeoffMassKgBookingApronRes;
        long carryOverBookingRes = VTSBooking.carryOverBooking(994L, 821L, 2064L);
        score += carryOverBookingRes;
        long locateBookingTwinRes = VTSBooking.locateBookingTwin(new ArrayList<>(List.of(33L, 19L, 74L, 40L)), 2665L, 552L);
        score += locateBookingTwinRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkBookingStandErrorsRes = VTSBookingValidator.checkBookingStandErrors(units * 1L + 5L, units * 1L + 21L);
        score += checkBookingStandErrorsRes;
        double tripFuelKgBookingCouponRes = VTSBookingCalc.tripFuelKgBookingCoupon((double) units * 0.72 + 8.8, (double) units * 0.68 + 19.7, (double) units * 2.88 + 13.9, (double) units * 0.76 + 29.5);
        score += (long) tripFuelKgBookingCouponRes;
        long priceBookingTurnWeightRes = VTSBooking.priceBookingTurnWeight(1854L);
        score += priceBookingTurnWeightRes;
        boolean validateBookingApronOkRes = VTSBookingValidator.validateBookingApronOk(units * 9L + 28L, units * 7L + 8L);
        if (validateBookingApronOkRes) score += 4L;
        long screenBookingPalletErrorsRes = VTSBookingValidator.screenBookingPalletErrors(36L, 114L);
        score += screenBookingPalletErrorsRes;
        long rankBookingRes = VTSBooking.rankBooking(2838L, 2435L, 883L, true);
        score += rankBookingRes;
        double takeoffMassKgBookingTailRes = VTSBookingCalc.takeoffMassKgBookingTail((double) units * 3.57 + 16.8, (double) units * 2.36 + 27.1, (double) units * 3.84 + 17.7, (double) units * 1.7 + 10.5);
        score += (long) takeoffMassKgBookingTailRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyBookingFuelTreeRes = VTSBookingPolicy.classifyBookingFuelTree(units * 5L + 31L, units * 4L + 20L, units * 8L + 23L);
        notes = notes + ("|" + classifyBookingFuelTreeRes);
        String rateBookingStandScoreRes = VTSBookingPolicy.rateBookingStandScore(units * 4L + 29L, units * 8L + 10L, units * 1L + 33L);
        notes = notes + (";" + rateBookingStandScoreRes);
        String receiveBookingHangarStrictRes = VTSBookingHandler.receiveBookingHangarStrict("pay", 607L, 35L);
        notes = notes + ("," + receiveBookingHangarStrictRes);
        long absorbBookingConnectWeightRes = VTSBookingHandler.absorbBookingConnectWeight("unknown", 1659L, 1640L);
        score += absorbBookingConnectWeightRes;
        long nextOpenDayBookingBagRes = VTSBookingSchedule.nextOpenDayBookingBag(units * 2L + 24L, new ArrayList<>(List.of(units * 9L + 26L, units * 6L + 1L, units * 8L + 2L, units * 9L + 39L)));
        score += nextOpenDayBookingBagRes;
        double loadFactorPctBookingBeltRes = VTSBookingCalc.loadFactorPctBookingBelt((double) units * 3.66 + 20.5, (double) units * 1.28 + 2.6);
        score += (long) loadFactorPctBookingBeltRes;
        String windowNowBookingCrewRes = VTSBookingSchedule.windowNowBookingCrew(1366L, 968L);
        notes = notes + ("," + windowNowBookingCrewRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleBookingLoungeRes = VTSBookingHandler.handleBookingLounge("expire", 24L);
        notes = notes + ("/" + handleBookingLoungeRes);
        long fairShareBookingRes = VTSBooking.fairShareBooking(2157L, 1144L);
        score += fairShareBookingRes;
        String rateBookingConnectScoreRes = VTSBookingPolicy.rateBookingConnectScore(2817L, 65L, 569L);
        notes = notes + ("|" + rateBookingConnectScoreRes);
        String gaugeBookingFillRes = VTSBooking.gaugeBookingFill(units * 7L + 15L, units * 9L + 11L);
        notes = notes + ("|" + gaugeBookingFillRes);
        long envelopeSumBookingCouponRes = VTSBookingAdapter.envelopeSumBookingCoupon(new ArrayList<>(List.of(units * 7L + 37L, units * 5L + 36L, units * 6L + 25L, units * 1L + 6L)));
        score += envelopeSumBookingCouponRes;
        double crewDutyHoursBookingMealRes = VTSBookingCalc.crewDutyHoursBookingMeal((double) units * 2.46 + 1.7, (double) units * 2.04 + 20.3, (double) units * 1.55 + 15.0);
        score += (long) crewDutyHoursBookingMealRes;
        long receiveBookingDispatchAmountRes = VTSBookingHandler.receiveBookingDispatchAmount("unknown", 370L, 1215L);
        score += receiveBookingDispatchAmountRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // Booking review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeBookingHoldLadderRes = VTSBookingPolicy.judgeBookingHoldLadder(449L, 40L);
        notes = notes + ("," + judgeBookingHoldLadderRes);
        String windowNowBookingRadarRes = VTSBookingSchedule.windowNowBookingRadar(454L, 1430L);
        notes = notes + ("|" + windowNowBookingRadarRes);
        String classifyBookingLoadTreeRes = VTSBookingPolicy.classifyBookingLoadTree(1642L, 1118L, 432L);
        notes = notes + ("/" + classifyBookingLoadTreeRes);
        String handleBookingRerouteRes = VTSBookingHandler.handleBookingReroute("unknown", 2827L);
        notes = notes + ("|" + handleBookingRerouteRes);
        long splitBookingCreditRes = VTSBooking.splitBookingCredit(419L, 1312L, 257L);
        score += splitBookingCreditRes;
        long spreadOfBookingGalleyRes = VTSBookingJob.spreadOfBookingGalley(new ArrayList<>(List.of(units * 3L + 24L, units * 1L + 8L, units * 1L + 1L, units * 3L + 8L)));
        score += spreadOfBookingGalleyRes;
        double turnBufferMinBookingFuelRes = VTSBookingCalc.turnBufferMinBookingFuel((double) units * 1.1 + 17.2, (double) units * 0.56 + 13.2, (double) units * 1.01 + 9.7, (double) units * 3.34 + 14.7);
        score += (long) turnBufferMinBookingFuelRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewBooking(String caseId, long units) {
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
