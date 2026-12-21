package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterBooking: runs every rule and layer of the entity in steps. */
public final class VTSCharterBookingReview {
    private VTSCharterBookingReview() {}

    // CharterBooking review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterBookingDispatchAmountRes = VTSCharterBookingHandler.absorbCharterBookingDispatchAmount("expire", units * 7L + 1L, units * 2L + 15L);
        score += absorbCharterBookingDispatchAmountRes;
        long carryOverCharterBookingRes = VTSCharterBooking.carryOverCharterBooking(2792L, 2955L, 2188L);
        score += carryOverCharterBookingRes;
        long staggerCharterBookingRes = VTSCharterBooking.staggerCharterBooking(743L, 575L, 1974L);
        score += staggerCharterBookingRes;
        String validateCharterBookingLoungeVerdictRes = VTSCharterBookingValidator.validateCharterBookingLoungeVerdict(1154L, 1400L);
        notes = notes + (";" + validateCharterBookingLoungeVerdictRes);
        String gradeCharterBookingStandScoreRes = VTSCharterBookingPolicy.gradeCharterBookingStandScore(1519L, 685L, 1547L);
        notes = notes + (";" + gradeCharterBookingStandScoreRes);
        String encodeCharterBookingRampRes = VTSCharterBookingAdapter.encodeCharterBookingRamp(363L);
        notes = notes + ("/" + encodeCharterBookingRampRes);
        String viewCharterBookingSectorRes = VTSCharterBookingMapper.viewCharterBookingSector("", units * 6L + 2L);
        notes = notes + ("|" + viewCharterBookingSectorRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterBookingApronNotesRes = VTSCharterBookingValidator.checkCharterBookingApronNotes(1557L, 98L);
        notes = notes + ("|" + checkCharterBookingApronNotesRes);
        String exportCharterBookingBoardingRes = VTSCharterBookingMapper.exportCharterBookingBoarding("B2", units * 9L + 9L, units * 7L + 38L);
        notes = notes + (";" + exportCharterBookingBoardingRes);
        long excessCharterBookingMileageRes = VTSCharterBookingJob.excessCharterBookingMileage(new ArrayList<>(List.of(59L, 33L, 80L, 26L)), 699L);
        score += excessCharterBookingMileageRes;
        long checkCharterBookingCrewMaskRes = VTSCharterBookingValidator.checkCharterBookingCrewMask(2445L, 2259L);
        score += checkCharterBookingCrewMaskRes;
        long envelopeSumCharterBookingCouponRes = VTSCharterBookingAdapter.envelopeSumCharterBookingCoupon(new ArrayList<>(List.of(units * 3L + 1L, units * 2L + 11L, units * 7L + 17L, units * 1L + 33L, units * 3L + 11L)));
        score += envelopeSumCharterBookingCouponRes;
        String rateCharterBookingTaxiRes = VTSCharterBookingPolicy.rateCharterBookingTaxi(units * 4L + 1L, units * 4L + 18L, units * 5L + 22L);
        notes = notes + ("|" + rateCharterBookingTaxiRes);
        String routeCharterBookingRerouteMemberRes = VTSCharterBookingPolicy.routeCharterBookingRerouteMember(units * 6L + 16L, units * 5L + 11L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCharterBookingRerouteMemberRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterBookingPushbackRes = VTSCharterBookingJob.chunkByLoadCharterBookingPushback(new ArrayList<>(List.of(units * 6L + 33L, units * 5L + 28L, units * 3L + 7L, units * 5L + 24L)), units * 3L + 39L);
        score += chunkByLoadCharterBookingPushbackRes.size();
        String classifyCharterBookingUpgradeLadderRes = VTSCharterBookingPolicy.classifyCharterBookingUpgradeLadder(2769L, 231L);
        notes = notes + ("|" + classifyCharterBookingUpgradeLadderRes);
        double bagExcessFeeCharterBookingApronRes = VTSCharterBookingCalc.bagExcessFeeCharterBookingApron((double) units * 1.02 + 1.0, (double) units * 3.75 + 22.0, (double) units * 3.98 + 3.1, (double) units * 2.62 + 8.8);
        score += (long) bagExcessFeeCharterBookingApronRes;
        long ageCharterBookingRes = VTSCharterBooking.ageCharterBooking(units * 9L + 40L, units * 7L + 40L);
        score += ageCharterBookingRes;
        boolean absorbCharterBookingTaxiAcceptsRes = VTSCharterBookingHandler.absorbCharterBookingTaxiAccepts("refund", 1827L, 2907L);
        if (absorbCharterBookingTaxiAcceptsRes) score += 2L;
        String decideCharterBookingBeltRes = VTSCharterBookingPolicy.decideCharterBookingBelt(1378L, 2116L, 903L);
        notes = notes + ("/" + decideCharterBookingBeltRes);
        String labelCharterBookingStandSectorRes = VTSCharterBookingMapper.labelCharterBookingStandSector(units * 5L + 40L, units * 6L + 5L);
        notes = notes + ("/" + labelCharterBookingStandSectorRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterBookingUpgradeWeightRes = VTSCharterBookingHandler.respondCharterBookingUpgradeWeight("refund", units * 5L + 12L, units * 5L + 2L);
        score += respondCharterBookingUpgradeWeightRes;
        String stampCharterBookingStandRes = VTSCharterBookingAuditHook.stampCharterBookingStand(caseId + "-a", caseId + "-d", units * 4L + 25L, units * 7L + 12L);
        notes = notes + ("|" + stampCharterBookingStandRes);
        double takeoffMassKgCharterBookingStandRes = VTSCharterBookingCalc.takeoffMassKgCharterBookingStand((double) units * 1.42 + 27.8, (double) units * 1.27 + 11.2, (double) units * 3.35 + 14.2, (double) units * 1.83 + 11.1);
        score += (long) takeoffMassKgCharterBookingStandRes;
        double tripFuelKgCharterBookingBoardingRes = VTSCharterBookingCalc.tripFuelKgCharterBookingBoarding((double) units * 1.6 + 13.6, (double) units * 3.81 + 3.1, (double) units * 1.94 + 17.4, (double) units * 2.85 + 10.1);
        score += (long) tripFuelKgCharterBookingBoardingRes;
        List<Long> allocateCharterBookingRes = VTSCharterBooking.allocateCharterBooking(22L, new ArrayList<>(List.of(75L, 72L, 37L)));
        score += allocateCharterBookingRes.size();
        long screenCharterBookingSectorMaskRes = VTSCharterBookingValidator.screenCharterBookingSectorMask(units * 5L + 40L, units * 8L + 13L);
        score += screenCharterBookingSectorMaskRes;
        long apportionCharterBookingRes = VTSCharterBooking.apportionCharterBooking(775L, 1864L, 2011L);
        score += apportionCharterBookingRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterBookingTailRes = VTSCharterBookingMapper.summaryCharterBookingTail(units * 8L + 26L, "");
        notes = notes + (";" + summaryCharterBookingTailRes);
        long forecastCharterBookingRecentRes = VTSCharterBooking.forecastCharterBookingRecent(new ArrayList<>(List.of(55L, 83L, 81L)));
        score += forecastCharterBookingRecentRes;
        long vetCharterBookingLoadErrorsRes = VTSCharterBookingValidator.vetCharterBookingLoadErrors(2341L, 2562L);
        score += vetCharterBookingLoadErrorsRes;
        long batchCountCharterBookingCouponRes = VTSCharterBookingJob.batchCountCharterBookingCoupon(new ArrayList<>(List.of(29L, 50L, 74L, 46L, 31L)), 359L);
        score += batchCountCharterBookingCouponRes;
        long fairShareCharterBookingRes = VTSCharterBooking.fairShareCharterBooking(units * 7L + 40L, units * 3L + 35L);
        score += fairShareCharterBookingRes;
        String labelCharterBookingStandRes = VTSCharterBookingMapper.labelCharterBookingStand(units * 5L + 21L, "A1");
        notes = notes + ("," + labelCharterBookingStandRes);
        long spreadOfCharterBookingTailRes = VTSCharterBookingJob.spreadOfCharterBookingTail(new ArrayList<>(List.of(units * 6L + 31L, units * 6L + 8L, units * 8L + 5L)));
        score += spreadOfCharterBookingTailRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCharterBookingCabinVerdictRes = VTSCharterBookingValidator.validateCharterBookingCabinVerdict(945L, 281L);
        notes = notes + ("," + validateCharterBookingCabinVerdictRes);
        double bagExcessFeeCharterBookingRerouteRes = VTSCharterBookingCalc.bagExcessFeeCharterBookingReroute((double) units * 1.33 + 5.2, (double) units * 1.65 + 17.6, (double) units * 1.36 + 1.2, (double) units * 3.45 + 11.8);
        score += (long) bagExcessFeeCharterBookingRerouteRes;
        double delayCompensationCharterBookingDispatchRes = VTSCharterBookingCalc.delayCompensationCharterBookingDispatch((double) units * 1.83 + 29.5, (double) units * 2.86 + 22.2, (double) units * 3.88 + 2.7, (double) units * 3.16 + 15.4, (double) units * 2.99 + 29.5);
        score += (long) delayCompensationCharterBookingDispatchRes;
        List<Long> apportionCharterBookingLinesRes = VTSCharterBooking.apportionCharterBookingLines(2094L, new ArrayList<>(List.of(19L, 3L, 13L, 80L, 1L)));
        score += apportionCharterBookingLinesRes.size();
        boolean isDueCharterBookingApronRes = VTSCharterBookingSchedule.isDueCharterBookingApron(2322L, 2227L, 1904L);
        if (isDueCharterBookingApronRes) score += 3L;
        long checkCharterBookingLoadErrorsRes = VTSCharterBookingValidator.checkCharterBookingLoadErrors(units * 6L + 33L, units * 9L + 21L);
        score += checkCharterBookingLoadErrorsRes;
        String gradeCharterBookingSlottingLadderRes = VTSCharterBookingPolicy.gradeCharterBookingSlottingLadder(2350L, 1368L);
        notes = notes + ("|" + gradeCharterBookingSlottingLadderRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterBookingWeatherRes = VTSCharterBookingCalc.turnBufferMinCharterBookingWeather((double) units * 2.72 + 9.9, (double) units * 2.8 + 3.3, (double) units * 1.48 + 26.6, (double) units * 2.98 + 8.8);
        score += (long) turnBufferMinCharterBookingWeatherRes;
        String windowNowCharterBookingTaxiRes = VTSCharterBookingSchedule.windowNowCharterBookingTaxi(516L, 2434L);
        notes = notes + ("," + windowNowCharterBookingTaxiRes);
        long spreadOfCharterBookingTowRes = VTSCharterBookingJob.spreadOfCharterBookingTow(new ArrayList<>(List.of(units * 9L + 3L, units * 9L + 12L, units * 2L + 3L, units * 5L + 27L)));
        score += spreadOfCharterBookingTowRes;
        String exportCharterBookingCabinRes = VTSCharterBookingMapper.exportCharterBookingCabin("A1", units * 4L + 14L);
        notes = notes + ("/" + exportCharterBookingCabinRes);
        long decodeCharterBookingHangarRes = VTSCharterBookingAdapter.decodeCharterBookingHangar("TOW");
        score += decodeCharterBookingHangarRes;
        long checkCharterBookingGateErrorsRes = VTSCharterBookingValidator.checkCharterBookingGateErrors(953L, 182L);
        score += checkCharterBookingGateErrorsRes;
        String windowNowCharterBookingCouponRes = VTSCharterBookingSchedule.windowNowCharterBookingCoupon(units * 2L + 15L, units * 1L + 24L);
        notes = notes + (";" + windowNowCharterBookingCouponRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterBookingPaxRes = VTSCharterBookingAdapter.envelopeSumCharterBookingPax(new ArrayList<>(List.of(units * 5L + 10L, units * 8L + 32L, units * 8L + 28L, units * 8L + 8L, units * 5L + 16L)));
        score += envelopeSumCharterBookingPaxRes;
        String negotiateCharterBookingPaxRes = VTSCharterBookingAdapter.negotiateCharterBookingPax(1566L, "BAG");
        notes = notes + ("," + negotiateCharterBookingPaxRes);
        String reactCharterBookingRerouteStrictRes = VTSCharterBookingHandler.reactCharterBookingRerouteStrict("expire", 1572L, 34L);
        notes = notes + ("," + reactCharterBookingRerouteStrictRes);
        long collapseRepeatsCharterBookingBlockRes = VTSCharterBookingJob.collapseRepeatsCharterBookingBlock(new ArrayList<>(List.of(units * 2L + 32L, units * 4L + 14L, units * 6L + 38L, units * 4L + 23L, units * 3L + 6L)));
        score += collapseRepeatsCharterBookingBlockRes;
        long collapseRepeatsCharterBookingApronRes = VTSCharterBookingJob.collapseRepeatsCharterBookingApron(new ArrayList<>(List.of(units * 5L + 27L, units * 3L + 16L, units * 6L + 30L, units * 7L + 1L)));
        score += collapseRepeatsCharterBookingApronRes;
        long vetCharterBookingManifestErrorsRes = VTSCharterBookingValidator.vetCharterBookingManifestErrors(units * 4L + 4L, units * 2L + 3L);
        score += vetCharterBookingManifestErrorsRes;
        long screenCharterBookingSlottingErrorsRes = VTSCharterBookingValidator.screenCharterBookingSlottingErrors(units * 2L + 7L, units * 9L + 10L);
        score += screenCharterBookingSlottingErrorsRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterBookingDispatchRes = VTSCharterBookingPolicy.decideCharterBookingDispatch(1333L, 270L, 1924L);
        notes = notes + ("|" + decideCharterBookingDispatchRes);
        long netDifferenceCharterBookingRes = VTSCharterBooking.netDifferenceCharterBooking(new ArrayList<>(List.of(units * 3L + 9L, units * 7L + 31L, units * 6L + 35L, units * 4L + 7L, units * 3L + 37L)), new ArrayList<>(List.of(units * 1L + 40L, units * 2L + 32L, units * 7L + 12L, units * 7L + 35L, units * 3L + 2L)), units * 4L + 2L);
        score += netDifferenceCharterBookingRes;
        long accrueLateCharterBookingRes = VTSCharterBooking.accrueLateCharterBooking(1520L, 2432L);
        score += accrueLateCharterBookingRes;
        long compoundCharterBookingPenaltyRes = VTSCharterBooking.compoundCharterBookingPenalty(units * 7L + 27L, units * 8L + 10L);
        score += compoundCharterBookingPenaltyRes;
        String classifyCharterBookingKioskRes = VTSCharterBookingPolicy.classifyCharterBookingKiosk(units * 8L + 18L, units * 1L + 15L, units * 7L + 1L);
        notes = notes + ("," + classifyCharterBookingKioskRes);
        String severityCharterBookingGalleyRes = VTSCharterBookingAuditHook.severityCharterBookingGalley("batch", 2609L, 2483L);
        notes = notes + (";" + severityCharterBookingGalleyRes);
        List<Long> chunkByLoadCharterBookingUpliftRes = VTSCharterBookingJob.chunkByLoadCharterBookingUplift(new ArrayList<>(List.of(39L, 60L, 35L, 20L, 70L)), 2338L);
        score += chunkByLoadCharterBookingUpliftRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterBookingBagRes = VTSCharterBookingJob.longestStreakCharterBookingBag(new ArrayList<>(List.of(20L, 85L, 44L, 21L)), 1161L);
        score += longestStreakCharterBookingBagRes;
        long runningBalanceCharterBookingMealRes = VTSCharterBookingJob.runningBalanceCharterBookingMeal(new ArrayList<>(List.of(12L, 79L, 78L, 79L, 25L)), 2956L);
        score += runningBalanceCharterBookingMealRes;
        boolean validateCharterBookingSlotOkRes = VTSCharterBookingValidator.validateCharterBookingSlotOk(units * 6L + 5L, units * 8L + 30L);
        if (validateCharterBookingSlotOkRes) score += 7L;
        long reactCharterBookingHoldWeightRes = VTSCharterBookingHandler.reactCharterBookingHoldWeight("pay", units * 1L + 22L, units * 4L + 39L);
        score += reactCharterBookingHoldWeightRes;
        long missedRunsCharterBookingHangarRes = VTSCharterBookingSchedule.missedRunsCharterBookingHangar(units * 9L + 12L, units * 3L + 27L);
        score += missedRunsCharterBookingHangarRes;
        List<Long> chunkByLoadCharterBookingConnectRes = VTSCharterBookingJob.chunkByLoadCharterBookingConnect(new ArrayList<>(List.of(units * 3L + 34L, units * 5L + 30L, units * 7L + 8L, units * 7L + 30L)), units * 2L + 31L);
        score += chunkByLoadCharterBookingConnectRes.size();
        String calendarCharterBookingRes = VTSCharterBooking.calendarCharterBooking(units * 4L + 7L, units * 4L + 33L);
        notes = notes + (";" + calendarCharterBookingRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterBookingPaxRes = VTSCharterBookingAdapter.wrapCharterBookingPax("MANIFEST", 863L);
        notes = notes + ("/" + wrapCharterBookingPaxRes);
        long nearestCharterBookingPointRes = VTSCharterBooking.nearestCharterBookingPoint(2752L, new ArrayList<>(List.of(6L, 73L, 59L, 4L)));
        score += nearestCharterBookingPointRes;
        long nextOpenDayCharterBookingGalleyRes = VTSCharterBookingSchedule.nextOpenDayCharterBookingGalley(1902L, new ArrayList<>(List.of(54L, 29L, 53L)));
        score += nextOpenDayCharterBookingGalleyRes;
        long countOverCharterBookingRes = VTSCharterBooking.countOverCharterBooking(new ArrayList<>(List.of(70L, 63L, 33L)), 1510L);
        score += countOverCharterBookingRes;
        String severityCharterBookingPaxRes = VTSCharterBookingAuditHook.severityCharterBookingPax(caseId + "-a", units * 8L + 35L, units * 7L + 27L);
        notes = notes + ("," + severityCharterBookingPaxRes);
        String judgeCharterBookingStandScoreRes = VTSCharterBookingPolicy.judgeCharterBookingStandScore(units * 3L + 1L, units * 6L + 12L, units * 5L + 18L);
        notes = notes + ("/" + judgeCharterBookingStandScoreRes);
        String stampCharterBookingRampRes = VTSCharterBookingAuditHook.stampCharterBookingRamp(caseId + "-d", caseId + "-d", units * 2L + 27L, units * 3L + 3L);
        notes = notes + ("|" + stampCharterBookingRampRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterBookingConnectMaskRes = VTSCharterBookingValidator.inspectCharterBookingConnectMask(2924L, 2674L);
        score += inspectCharterBookingConnectMaskRes;
        long decayedCharterBookingBalanceRes = VTSCharterBooking.decayedCharterBookingBalance(1384L, 2896L);
        score += decayedCharterBookingBalanceRes;
        long nextOpenDayCharterBookingPalletRes = VTSCharterBookingSchedule.nextOpenDayCharterBookingPallet(units * 6L + 5L, new ArrayList<>(List.of(units * 6L + 40L, units * 9L + 3L, units * 6L + 37L, units * 5L + 20L, units * 1L + 24L)));
        score += nextOpenDayCharterBookingPalletRes;
        long longestStreakCharterBookingRerouteRes = VTSCharterBookingJob.longestStreakCharterBookingReroute(new ArrayList<>(List.of(14L, 89L, 57L)), 650L);
        score += longestStreakCharterBookingRerouteRes;
        String inspectCharterBookingConnectNotesRes = VTSCharterBookingValidator.inspectCharterBookingConnectNotes(681L, 2913L);
        notes = notes + (";" + inspectCharterBookingConnectNotesRes);
        double delayCompensationCharterBookingFareRes = VTSCharterBookingCalc.delayCompensationCharterBookingFare((double) units * 2.16 + 17.9, (double) units * 3.49 + 4.4, (double) units * 2.05 + 11.1, (double) units * 3.22 + 3.2, (double) units * 2.13 + 21.4);
        score += (long) delayCompensationCharterBookingFareRes;
        long collapseRepeatsCharterBookingDispatchRes = VTSCharterBookingJob.collapseRepeatsCharterBookingDispatch(new ArrayList<>(List.of(units * 6L + 35L, units * 9L + 21L, units * 1L + 10L)));
        score += collapseRepeatsCharterBookingDispatchRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterBookingDispatchRes = VTSCharterBookingMapper.labelCharterBookingDispatch(units * 9L + 28L, units * 1L + 1L);
        notes = notes + ("," + labelCharterBookingDispatchRes);
        long excessCharterBookingManifestRes = VTSCharterBookingJob.excessCharterBookingManifest(new ArrayList<>(List.of(units * 5L + 33L, units * 5L + 21L, units * 9L + 18L, units * 4L + 10L)), units * 6L + 34L);
        score += excessCharterBookingManifestRes;
        long headroomCharterBookingRes = VTSCharterBooking.headroomCharterBooking(units * 5L + 22L, units * 7L + 7L);
        score += headroomCharterBookingRes;
        double reserveFuelKgCharterBookingWeatherRes = VTSCharterBookingCalc.reserveFuelKgCharterBookingWeather((double) units * 3.03 + 20.9, (double) units * 1.71 + 7.0, (double) units * 1.89 + 26.1);
        score += (long) reserveFuelKgCharterBookingWeatherRes;
        String judgeCharterBookingLoadTreeRes = VTSCharterBookingPolicy.judgeCharterBookingLoadTree(units * 5L + 33L, units * 1L + 5L, units * 3L + 38L);
        notes = notes + (";" + judgeCharterBookingLoadTreeRes);
        long respondCharterBookingHangarWeightRes = VTSCharterBookingHandler.respondCharterBookingHangarWeight("expire", units * 3L + 20L, units * 4L + 32L);
        score += respondCharterBookingHangarWeightRes;
        long nextOpenDayCharterBookingLoungeRes = VTSCharterBookingSchedule.nextOpenDayCharterBookingLounge(327L, new ArrayList<>(List.of(82L, 5L, 23L, 87L, 57L)));
        score += nextOpenDayCharterBookingLoungeRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCharterBookingReferenceRes = VTSCharterBooking.luhnCharterBookingReference(units * 8L + 8L);
        score += luhnCharterBookingReferenceRes;
        String routeCharterBookingGateScoreRes = VTSCharterBookingPolicy.routeCharterBookingGateScore(719L, 1212L, 1541L);
        notes = notes + (";" + routeCharterBookingGateScoreRes);
        long quoteCharterBookingHoldFactorRes = VTSCharterBooking.quoteCharterBookingHoldFactor(1924L);
        score += quoteCharterBookingHoldFactorRes;
        boolean isDueCharterBookingSlotRes = VTSCharterBookingSchedule.isDueCharterBookingSlot(units * 3L + 37L, units * 8L + 20L, units * 3L + 26L);
        if (isDueCharterBookingSlotRes) score += 3L;
        String summaryCharterBookingGalleyRes = VTSCharterBookingMapper.summaryCharterBookingGalley(units * 6L + 31L, units * 4L + 13L, "B2");
        notes = notes + ("/" + summaryCharterBookingGalleyRes);
        String gradeCharterBookingMealScoreRes = VTSCharterBookingPolicy.gradeCharterBookingMealScore(561L, 652L, 172L);
        notes = notes + ("|" + gradeCharterBookingMealScoreRes);
        long collapseRepeatsCharterBookingRadarRes = VTSCharterBookingJob.collapseRepeatsCharterBookingRadar(new ArrayList<>(List.of(units * 7L + 2L, units * 2L + 10L, units * 9L + 30L, units * 9L + 2L, units * 3L + 23L)));
        score += collapseRepeatsCharterBookingRadarRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterBookingKioskRes = VTSCharterBookingMapper.exportCharterBookingKiosk(units * 7L + 6L, "A1", units * 6L + 11L);
        notes = notes + ("/" + exportCharterBookingKioskRes);
        long sampledSumCharterBookingHoldRes = VTSCharterBookingJob.sampledSumCharterBookingHold(new ArrayList<>(List.of(units * 6L + 38L, units * 4L + 38L, units * 3L + 9L)));
        score += sampledSumCharterBookingHoldRes;
        long excessCharterBookingTaxiRes = VTSCharterBookingJob.excessCharterBookingTaxi(new ArrayList<>(List.of(55L, 58L, 83L, 35L)), 179L);
        score += excessCharterBookingTaxiRes;
        String negotiateCharterBookingConnectRes = VTSCharterBookingAdapter.negotiateCharterBookingConnect(1780L, "KIOSK");
        notes = notes + (";" + negotiateCharterBookingConnectRes);
        long respondCharterBookingApronAmountRes = VTSCharterBookingHandler.respondCharterBookingApronAmount("belt", units * 6L + 9L, units * 7L + 10L);
        score += respondCharterBookingApronAmountRes;
        long nextRunCharterBookingFuelRes = VTSCharterBookingSchedule.nextRunCharterBookingFuel(units * 9L + 20L);
        score += nextRunCharterBookingFuelRes;
        long excessCharterBookingSectorRes = VTSCharterBookingJob.excessCharterBookingSector(new ArrayList<>(List.of(14L, 1L, 71L, 7L)), 1915L);
        score += excessCharterBookingSectorRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterBookingSectorRes = VTSCharterBookingMapper.labelCharterBookingSector(units * 1L + 36L, units * 2L + 16L, "");
        notes = notes + ("/" + labelCharterBookingSectorRes);
        String windowNowCharterBookingMileageRes = VTSCharterBookingSchedule.windowNowCharterBookingMileage(2606L, 2861L);
        notes = notes + ("," + windowNowCharterBookingMileageRes);
        long freeUnitCharterBookingRes = VTSCharterBooking.freeUnitCharterBooking(2786L, 296L);
        score += freeUnitCharterBookingRes;
        long delayCharterBookingRetryRes = VTSCharterBooking.delayCharterBookingRetry(2534L, 1701L, 2132L);
        score += delayCharterBookingRetryRes;
        long routeApprovalCharterBookingRes = VTSCharterBooking.routeApprovalCharterBooking(120L, 347L);
        score += routeApprovalCharterBookingRes;
        long averageCharterBookingWeightedRes = VTSCharterBooking.averageCharterBookingWeighted(new ArrayList<>(List.of(87L, 20L, 71L, 46L, 47L)), new ArrayList<>(List.of(47L, 50L, 11L)));
        score += averageCharterBookingWeightedRes;
        String digestCharterBookingMileageRes = VTSCharterBookingMapper.digestCharterBookingMileage(units * 1L + 36L, "A1", units * 6L + 8L);
        notes = notes + ("/" + digestCharterBookingMileageRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterBookingSlotRes = VTSCharterBookingCalc.delayCompensationCharterBookingSlot((double) units * 2.3 + 14.1, (double) units * 1.03 + 8.6, (double) units * 1.8 + 9.3, (double) units * 2.24 + 22.9, (double) units * 3.63 + 16.6);
        score += (long) delayCompensationCharterBookingSlotRes;
        List<Long> chunkByLoadCharterBookingBeltRes = VTSCharterBookingJob.chunkByLoadCharterBookingBelt(new ArrayList<>(List.of(31L, 6L, 13L)), 2787L);
        score += chunkByLoadCharterBookingBeltRes.size();
        String severityCharterBookingRadarRes = VTSCharterBookingAuditHook.severityCharterBookingRadar("batch", 2842L, 1701L);
        notes = notes + ("/" + severityCharterBookingRadarRes);
        String handleCharterBookingTailRes = VTSCharterBookingHandler.handleCharterBookingTail("tail", 1794L);
        notes = notes + ("," + handleCharterBookingTailRes);
        long spreadOfCharterBookingFuelRes = VTSCharterBookingJob.spreadOfCharterBookingFuel(new ArrayList<>(List.of(units * 3L + 6L, units * 4L + 24L, units * 9L + 35L, units * 2L + 12L)));
        score += spreadOfCharterBookingFuelRes;
        String wrapCharterBookingKioskRes = VTSCharterBookingAdapter.wrapCharterBookingKiosk("FARE", 222L);
        notes = notes + ("/" + wrapCharterBookingKioskRes);
        long collapseRepeatsCharterBookingKioskRes = VTSCharterBookingJob.collapseRepeatsCharterBookingKiosk(new ArrayList<>(List.of(36L, 82L, 17L, 40L)));
        score += collapseRepeatsCharterBookingKioskRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterBookingHangarBlockRes = VTSCharterBookingAdapter.decodeCharterBookingHangarBlock("CARGO");
        score += decodeCharterBookingHangarBlockRes;
        long decodeCharterBookingTaxiRes = VTSCharterBookingAdapter.decodeCharterBookingTaxi("MEAL");
        score += decodeCharterBookingTaxiRes;
        long checkDigitCharterBookingRes = VTSCharterBooking.checkDigitCharterBooking(1438L);
        score += checkDigitCharterBookingRes;
        String inspectCharterBookingDispatchVerdictRes = VTSCharterBookingValidator.inspectCharterBookingDispatchVerdict(units * 3L + 16L, units * 5L + 3L);
        notes = notes + ("/" + inspectCharterBookingDispatchVerdictRes);
        long dominantCharterBookingLineRes = VTSCharterBooking.dominantCharterBookingLine(new ArrayList<>(List.of(units * 8L + 25L, units * 5L + 23L, units * 7L + 20L, units * 6L + 23L)), new ArrayList<>(List.of(units * 2L + 2L, units * 5L + 27L, units * 3L + 36L)));
        score += dominantCharterBookingLineRes;
        String decideCharterBookingTaxiTreeRes = VTSCharterBookingPolicy.decideCharterBookingTaxiTree(units * 7L + 13L, units * 2L + 36L, units * 4L + 13L);
        notes = notes + ("/" + decideCharterBookingTaxiTreeRes);
        long weighCharterBookingAgingRes = VTSCharterBooking.weighCharterBookingAging(677L, 937L);
        score += weighCharterBookingAgingRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterBookingDispatchRes = VTSCharterBookingCalc.loadFactorPctCharterBookingDispatch((double) units * 3.69 + 13.8, (double) units * 2.94 + 4.2);
        score += (long) loadFactorPctCharterBookingDispatchRes;
        String digestCharterBookingLoadRes = VTSCharterBookingMapper.digestCharterBookingLoad(units * 6L + 14L, "A1", units * 1L + 25L);
        notes = notes + ("," + digestCharterBookingLoadRes);
        String encodeCharterBookingCargoRes = VTSCharterBookingAdapter.encodeCharterBookingCargo(2718L);
        notes = notes + (";" + encodeCharterBookingCargoRes);
        long tallyCharterBookingFareRatioRes = VTSCharterBooking.tallyCharterBookingFareRatio(units * 5L + 12L);
        score += tallyCharterBookingFareRatioRes;
        long handleCharterBookingCabinAmountRes = VTSCharterBookingHandler.handleCharterBookingCabinAmount("refund", 2514L, 152L);
        score += handleCharterBookingCabinAmountRes;
        String checkCharterBookingUpgradeVerdictRes = VTSCharterBookingValidator.checkCharterBookingUpgradeVerdict(units * 9L + 32L, units * 9L + 24L);
        notes = notes + ("," + checkCharterBookingUpgradeVerdictRes);
        String severityCharterBookingKioskRes = VTSCharterBookingAuditHook.severityCharterBookingKiosk(caseId + "-a", units * 1L + 30L, units * 5L + 31L);
        notes = notes + (";" + severityCharterBookingKioskRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterBookingRes = VTSCharterBooking.overflowCostCharterBooking(336L, 2955L);
        score += overflowCostCharterBookingRes;
        long collapseRepeatsCharterBookingRadarDispatchRes = VTSCharterBookingJob.collapseRepeatsCharterBookingRadarDispatch(new ArrayList<>(List.of(units * 2L + 28L, units * 7L + 25L, units * 3L + 8L, units * 7L + 25L, units * 3L + 33L)));
        score += collapseRepeatsCharterBookingRadarDispatchRes;
        String auditCharterBookingRes = VTSCharterBooking.auditCharterBooking(caseId + "-d", caseId + "-d", units * 6L + 1L, units * 3L + 6L);
        notes = notes + (";" + auditCharterBookingRes);
        long decodeCharterBookingCargoRes = VTSCharterBookingAdapter.decodeCharterBookingCargo("BOARDING");
        score += decodeCharterBookingCargoRes;
        String receiveCharterBookingWeatherStrictRes = VTSCharterBookingHandler.receiveCharterBookingWeatherStrict("refund", 113L, 28L);
        notes = notes + (";" + receiveCharterBookingWeatherStrictRes);
        String judgeCharterBookingCouponScoreRes = VTSCharterBookingPolicy.judgeCharterBookingCouponScore(2152L, 2664L, 190L);
        notes = notes + ("|" + judgeCharterBookingCouponScoreRes);
        long windowCharterBookingMeanRes = VTSCharterBooking.windowCharterBookingMean(new ArrayList<>(List.of(68L, 51L, 37L, 62L)), 2042L);
        score += windowCharterBookingMeanRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterBookingGalleyRes = VTSCharterBookingCalc.yieldPerMileCharterBookingGalley((double) units * 1.15 + 11.6, (double) units * 1.65 + 27.2);
        score += (long) yieldPerMileCharterBookingGalleyRes;
        double crewDutyHoursCharterBookingDispatchRes = VTSCharterBookingCalc.crewDutyHoursCharterBookingDispatch((double) units * 1.29 + 28.4, (double) units * 2.32 + 16.0, (double) units * 2.74 + 12.4);
        score += (long) crewDutyHoursCharterBookingDispatchRes;
        long stepsPassedCharterBookingRes = VTSCharterBooking.stepsPassedCharterBooking(782L, new ArrayList<>(List.of(66L, 33L, 68L)));
        score += stepsPassedCharterBookingRes;
        String negotiateCharterBookingFareRes = VTSCharterBookingAdapter.negotiateCharterBookingFare(1053L, "HELD");
        notes = notes + (";" + negotiateCharterBookingFareRes);
        boolean isEligibleCharterBookingRes = VTSCharterBooking.isEligibleCharterBooking(269L, 1378L, 2147L);
        if (isEligibleCharterBookingRes) score += 1L;
        boolean checkWindowCharterBookingRes = VTSCharterBooking.checkWindowCharterBooking(1934L, 418L, 2769L);
        if (checkWindowCharterBookingRes) score += 4L;
        boolean enforceCharterBookingLimitRes = VTSCharterBooking.enforceCharterBookingLimit(103.8, 114.9, 77.0);
        if (enforceCharterBookingLimitRes) score += 6L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCharterBookingLoadRes = VTSCharterBookingHandler.handleCharterBookingLoad("unknown", 1514L);
        notes = notes + ("|" + handleCharterBookingLoadRes);
        long interpolateCharterBookingRes = VTSCharterBooking.interpolateCharterBooking(1862L);
        score += interpolateCharterBookingRes;
        double turnBufferMinCharterBookingApronRes = VTSCharterBookingCalc.turnBufferMinCharterBookingApron((double) units * 0.61 + 22.3, (double) units * 2.52 + 13.1, (double) units * 3.46 + 7.7, (double) units * 3.28 + 20.7);
        score += (long) turnBufferMinCharterBookingApronRes;
        double delayCompensationCharterBookingWeatherRes = VTSCharterBookingCalc.delayCompensationCharterBookingWeather((double) units * 2.31 + 25.6, (double) units * 3.79 + 27.1, (double) units * 3.55 + 13.2, (double) units * 3.44 + 14.6, (double) units * 0.93 + 26.8);
        score += (long) delayCompensationCharterBookingWeatherRes;
        String gradeCharterBookingPalletScoreRes = VTSCharterBookingPolicy.gradeCharterBookingPalletScore(291L, 2567L, 2283L);
        notes = notes + ("/" + gradeCharterBookingPalletScoreRes);
        long nextRunCharterBookingRerouteRes = VTSCharterBookingSchedule.nextRunCharterBookingReroute(414L);
        score += nextRunCharterBookingRerouteRes;
        double turnBufferMinCharterBookingDispatchRes = VTSCharterBookingCalc.turnBufferMinCharterBookingDispatch((double) units * 1.46 + 5.7, (double) units * 3.37 + 27.1, (double) units * 3.18 + 16.0, (double) units * 0.78 + 23.2);
        score += (long) turnBufferMinCharterBookingDispatchRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCharterBookingRadarRes = VTSCharterBookingCalc.bagExcessFeeCharterBookingRadar((double) units * 3.39 + 6.6, (double) units * 3.47 + 4.9, (double) units * 0.89 + 11.9, (double) units * 3.4 + 5.8);
        score += (long) bagExcessFeeCharterBookingRadarRes;
        long envelopeSumCharterBookingPushbackRes = VTSCharterBookingAdapter.envelopeSumCharterBookingPushback(new ArrayList<>(List.of(87L, 47L, 51L, 81L)));
        score += envelopeSumCharterBookingPushbackRes;
        String decideCharterBookingMileageRes = VTSCharterBookingPolicy.decideCharterBookingMileage(units * 9L + 20L, units * 1L + 40L, units * 7L + 21L);
        notes = notes + ("/" + decideCharterBookingMileageRes);
        String reactCharterBookingSlotStrictRes = VTSCharterBookingHandler.reactCharterBookingSlotStrict("refund", 1588L, 24L);
        notes = notes + ("|" + reactCharterBookingSlotStrictRes);
        boolean withinLimitCharterBookingRes = VTSCharterBooking.withinLimitCharterBooking((double) units * 1.11 + 6.9, (double) units * 2.55 + 1.2, (double) units * 3.45 + 16.8);
        if (withinLimitCharterBookingRes) score += 9L;
        String judgeCharterBookingGalleyRes = VTSCharterBookingPolicy.judgeCharterBookingGalley(2093L, 2468L, 2593L);
        notes = notes + (";" + judgeCharterBookingGalleyRes);
        long bucketCharterBookingRes = VTSCharterBooking.bucketCharterBooking(2606L, 2496L);
        score += bucketCharterBookingRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterBookingKioskRes = VTSCharterBookingCalc.turnBufferMinCharterBookingKiosk((double) units * 2.88 + 24.4, (double) units * 0.53 + 8.4, (double) units * 0.91 + 28.5, (double) units * 0.84 + 20.4);
        score += (long) turnBufferMinCharterBookingKioskRes;
        long missedRunsCharterBookingPushbackRes = VTSCharterBookingSchedule.missedRunsCharterBookingPushback(2357L, 1412L);
        score += missedRunsCharterBookingPushbackRes;
        String severityCharterBookingBeltRes = VTSCharterBookingAuditHook.severityCharterBookingBelt(caseId + "-d", units * 5L + 23L, units * 2L + 33L);
        notes = notes + ("/" + severityCharterBookingBeltRes);
        long pointsLoadingCharterBookingRes = VTSCharterBooking.pointsLoadingCharterBooking(237L, 1996L);
        score += pointsLoadingCharterBookingRes;
        long weighCharterBookingPriorityRes = VTSCharterBooking.weighCharterBookingPriority(2745L, 1375L, 2699L, true);
        score += weighCharterBookingPriorityRes;
        String trailCharterBookingRes = VTSCharterBooking.trailCharterBooking(caseId + "-b", caseId + "-d", units * 7L + 4L, units * 1L + 3L);
        notes = notes + ("," + trailCharterBookingRes);
        long absorbCharterBookingRerouteAmountRes = VTSCharterBookingHandler.absorbCharterBookingRerouteAmount("pay", units * 6L + 34L, units * 8L + 22L);
        score += absorbCharterBookingRerouteAmountRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterBooking review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterBookingCrewRes = VTSCharterBookingAuditHook.auditCharterBookingCrew("desk", "ops", 2783L, 1692L);
        notes = notes + ("|" + auditCharterBookingCrewRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterBooking(String caseId, long units) {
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
