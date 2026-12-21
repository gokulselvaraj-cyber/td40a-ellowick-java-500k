package com.vantersea.loungecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterDeniedBoarding: runs every rule and layer of the entity in steps. */
public final class VTSCharterDeniedBoardingReview {
    private VTSCharterDeniedBoardingReview() {}

    // CharterDeniedBoarding review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactCharterDeniedBoardingRadarAcceptsRes = VTSCharterDeniedBoardingHandler.reactCharterDeniedBoardingRadarAccepts("rebook", units * 6L + 4L, units * 2L + 5L);
        if (reactCharterDeniedBoardingRadarAcceptsRes) score += 3L;
        String viewCharterDeniedBoardingCrewRes = VTSCharterDeniedBoardingMapper.viewCharterDeniedBoardingCrew(units * 2L + 36L, units * 9L + 37L);
        notes = notes + ("/" + viewCharterDeniedBoardingCrewRes);
        String snapshotCharterDeniedBoardingUpliftRes = VTSCharterDeniedBoardingMapper.snapshotCharterDeniedBoardingUplift(units * 8L + 24L, units * 7L + 15L);
        notes = notes + ("|" + snapshotCharterDeniedBoardingUpliftRes);
        long pointsLoadingCharterDeniedBoardingRes = VTSCharterDeniedBoarding.pointsLoadingCharterDeniedBoarding(units * 8L + 20L, units * 9L + 9L);
        score += pointsLoadingCharterDeniedBoardingRes;
        long missedRunsCharterDeniedBoardingPushbackRes = VTSCharterDeniedBoardingSchedule.missedRunsCharterDeniedBoardingPushback(units * 5L + 36L, units * 3L + 11L);
        score += missedRunsCharterDeniedBoardingPushbackRes;
        double reserveFuelKgCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingCalc.reserveFuelKgCharterDeniedBoardingBlock((double) units * 2.05 + 9.8, (double) units * 2.7 + 7.1, (double) units * 2.87 + 6.5);
        score += (long) reserveFuelKgCharterDeniedBoardingBlockRes;
        long collapseRepeatsCharterDeniedBoardingRerouteRes = VTSCharterDeniedBoardingJob.collapseRepeatsCharterDeniedBoardingReroute(new ArrayList<>(List.of(2L, 5L, 58L, 68L)));
        score += collapseRepeatsCharterDeniedBoardingRerouteRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterDeniedBoardingHangarNotesRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingHangarNotes(units * 8L + 33L, units * 3L + 39L);
        notes = notes + ("," + screenCharterDeniedBoardingHangarNotesRes);
        boolean flagRepeatCharterDeniedBoardingRes = VTSCharterDeniedBoarding.flagRepeatCharterDeniedBoarding(new ArrayList<>(List.of(55L, 33L, 42L, 38L, 53L)), 557L, 1548L);
        if (flagRepeatCharterDeniedBoardingRes) score += 2L;
        long routeApprovalCharterDeniedBoardingRes = VTSCharterDeniedBoarding.routeApprovalCharterDeniedBoarding(units * 1L + 14L, units * 3L + 2L);
        score += routeApprovalCharterDeniedBoardingRes;
        long reconcileCharterDeniedBoardingRes = VTSCharterDeniedBoarding.reconcileCharterDeniedBoarding(new ArrayList<>(List.of(22L, 1L, 10L, 62L)), new ArrayList<>(List.of(27L, 37L, 57L, 20L)), 1473L);
        score += reconcileCharterDeniedBoardingRes;
        String routeCharterDeniedBoardingCargoScoreRes = VTSCharterDeniedBoardingPolicy.routeCharterDeniedBoardingCargoScore(684L, 762L, 625L);
        notes = notes + ("|" + routeCharterDeniedBoardingCargoScoreRes);
        double yieldPerMileCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingCalc.yieldPerMileCharterDeniedBoardingTaxi((double) units * 3.02 + 26.6, (double) units * 3.01 + 17.7);
        score += (long) yieldPerMileCharterDeniedBoardingTaxiRes;
        long missedRunsCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingSchedule.missedRunsCharterDeniedBoardingTaxi(547L, 102L);
        score += missedRunsCharterDeniedBoardingTaxiRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingTaxi(new ArrayList<>(List.of(66L, 18L, 74L, 58L)), 1708L);
        score += chunkByLoadCharterDeniedBoardingTaxiRes.size();
        String settledStateCharterDeniedBoardingRes = VTSCharterDeniedBoarding.settledStateCharterDeniedBoarding(new ArrayList<>(List.of(80L, 43L, 34L, 53L, 32L)));
        notes = notes + ("/" + settledStateCharterDeniedBoardingRes);
        double yieldPerMileCharterDeniedBoardingRampRes = VTSCharterDeniedBoardingCalc.yieldPerMileCharterDeniedBoardingRamp((double) units * 2.77 + 26.1, (double) units * 1.55 + 23.6);
        score += (long) yieldPerMileCharterDeniedBoardingRampRes;
        String judgeCharterDeniedBoardingUpgradeMemberRes = VTSCharterDeniedBoardingPolicy.judgeCharterDeniedBoardingUpgradeMember(1286L, 411L, true);
        notes = notes + (";" + judgeCharterDeniedBoardingUpgradeMemberRes);
        String wrapCharterDeniedBoardingTowRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingTow("CALLED", units * 2L + 4L);
        notes = notes + (";" + wrapCharterDeniedBoardingTowRes);
        double tripFuelKgCharterDeniedBoardingPaxRes = VTSCharterDeniedBoardingCalc.tripFuelKgCharterDeniedBoardingPax((double) units * 3.39 + 22.6, (double) units * 3.06 + 23.8, (double) units * 0.8 + 18.8, (double) units * 0.62 + 11.1);
        score += (long) tripFuelKgCharterDeniedBoardingPaxRes;
        long longestStreakCharterDeniedBoardingCouponRes = VTSCharterDeniedBoardingJob.longestStreakCharterDeniedBoardingCoupon(new ArrayList<>(List.of(38L, 28L, 90L, 31L, 71L)), 734L);
        score += longestStreakCharterDeniedBoardingCouponRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCharterDeniedBoardingRes = VTSCharterDeniedBoarding.steadyBandCharterDeniedBoarding(units * 4L + 40L, units * 6L + 30L);
        score += steadyBandCharterDeniedBoardingRes;
        String negotiateCharterDeniedBoardingDispatchRes = VTSCharterDeniedBoardingAdapter.negotiateCharterDeniedBoardingDispatch(1269L, "CALLED");
        notes = notes + ("/" + negotiateCharterDeniedBoardingDispatchRes);
        long excessCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingJob.excessCharterDeniedBoardingLoad(new ArrayList<>(List.of(49L, 10L, 76L, 29L)), 50L);
        score += excessCharterDeniedBoardingLoadRes;
        double ancillaryShareCharterDeniedBoardingRadarRes = VTSCharterDeniedBoardingCalc.ancillaryShareCharterDeniedBoardingRadar((double) units * 3.1 + 18.3, (double) units * 3.33 + 21.5);
        score += (long) ancillaryShareCharterDeniedBoardingRadarRes;
        String screenCharterDeniedBoardingTowVerdictRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingTowVerdict(2526L, 1239L);
        notes = notes + ("/" + screenCharterDeniedBoardingTowVerdictRes);
        long bucketCharterDeniedBoardingRes = VTSCharterDeniedBoarding.bucketCharterDeniedBoarding(units * 7L + 17L, units * 1L + 18L);
        score += bucketCharterDeniedBoardingRes;
        String receiveCharterDeniedBoardingGateRes = VTSCharterDeniedBoardingHandler.receiveCharterDeniedBoardingGate("meal", units * 6L + 19L);
        notes = notes + ("," + receiveCharterDeniedBoardingGateRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDeniedBoardingLoadRes = VTSCharterDeniedBoarding.classifyCharterDeniedBoardingLoad((double) units * 1.65 + 9.4, (double) units * 1.05 + 5.7, (double) units * 2.14 + 4.8);
        notes = notes + ("/" + classifyCharterDeniedBoardingLoadRes);
        String rateCharterDeniedBoardingDispatchScoreRes = VTSCharterDeniedBoardingPolicy.rateCharterDeniedBoardingDispatchScore(units * 9L + 8L, units * 2L + 3L, units * 1L + 2L);
        notes = notes + (";" + rateCharterDeniedBoardingDispatchScoreRes);
        double crewDutyHoursCharterDeniedBoardingUpgradeRes = VTSCharterDeniedBoardingCalc.crewDutyHoursCharterDeniedBoardingUpgrade((double) units * 1.72 + 4.0, (double) units * 3.52 + 16.2, (double) units * 1.5 + 7.4);
        score += (long) crewDutyHoursCharterDeniedBoardingUpgradeRes;
        long luhnCharterDeniedBoardingReferenceRes = VTSCharterDeniedBoarding.luhnCharterDeniedBoardingReference(2019L);
        score += luhnCharterDeniedBoardingReferenceRes;
        String rateCharterDeniedBoardingWeatherTreeRes = VTSCharterDeniedBoardingPolicy.rateCharterDeniedBoardingWeatherTree(units * 9L + 12L, units * 6L + 16L, units * 4L + 35L);
        notes = notes + ("," + rateCharterDeniedBoardingWeatherTreeRes);
        String validateCharterDeniedBoardingDispatchVerdictRes = VTSCharterDeniedBoardingValidator.validateCharterDeniedBoardingDispatchVerdict(1469L, 2664L);
        notes = notes + ("/" + validateCharterDeniedBoardingDispatchVerdictRes);
        String screenCharterDeniedBoardingTailVerdictRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingTailVerdict(units * 9L + 2L, units * 9L + 40L);
        notes = notes + ("," + screenCharterDeniedBoardingTailVerdictRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterDeniedBoardingSectorVerdictRes = VTSCharterDeniedBoardingValidator.checkCharterDeniedBoardingSectorVerdict(2004L, 597L);
        notes = notes + ("|" + checkCharterDeniedBoardingSectorVerdictRes);
        String wrapCharterDeniedBoardingApronRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingApron("FUEL", units * 7L + 23L);
        notes = notes + ("|" + wrapCharterDeniedBoardingApronRes);
        List<Long> chunkByLoadCharterDeniedBoardingRampRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingRamp(new ArrayList<>(List.of(69L, 26L, 76L, 52L, 19L)), 95L);
        score += chunkByLoadCharterDeniedBoardingRampRes.size();
        long reactCharterDeniedBoardingHangarAmountRes = VTSCharterDeniedBoardingHandler.reactCharterDeniedBoardingHangarAmount("coupon", units * 1L + 8L, units * 1L + 12L);
        score += reactCharterDeniedBoardingHangarAmountRes;
        long collapseRepeatsCharterDeniedBoardingDeiceRes = VTSCharterDeniedBoardingJob.collapseRepeatsCharterDeniedBoardingDeice(new ArrayList<>(List.of(units * 5L + 5L, units * 3L + 29L, units * 1L + 32L, units * 6L + 27L, units * 9L + 24L)));
        score += collapseRepeatsCharterDeniedBoardingDeiceRes;
        String encodeCharterDeniedBoardingLoungeRes = VTSCharterDeniedBoardingAdapter.encodeCharterDeniedBoardingLounge(2216L);
        notes = notes + ("/" + encodeCharterDeniedBoardingLoungeRes);
        String absorbCharterDeniedBoardingRerouteStrictRes = VTSCharterDeniedBoardingHandler.absorbCharterDeniedBoardingRerouteStrict("rebook", 2835L, 15L);
        notes = notes + (";" + absorbCharterDeniedBoardingRerouteStrictRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingHandler.absorbCharterDeniedBoardingBlock("bag", 2244L);
        notes = notes + (";" + absorbCharterDeniedBoardingBlockRes);
        String summaryCharterDeniedBoardingSlottingRes = VTSCharterDeniedBoardingMapper.summaryCharterDeniedBoardingSlotting(units * 5L + 13L, units * 7L + 12L);
        notes = notes + ("|" + summaryCharterDeniedBoardingSlottingRes);
        String trailCharterDeniedBoardingRes = VTSCharterDeniedBoarding.trailCharterDeniedBoarding("batch", "agent", 2641L, 1147L);
        notes = notes + ("," + trailCharterDeniedBoardingRes);
        long nextRunCharterDeniedBoardingFuelRes = VTSCharterDeniedBoardingSchedule.nextRunCharterDeniedBoardingFuel(units * 7L + 1L);
        score += nextRunCharterDeniedBoardingFuelRes;
        long collapseRepeatsCharterDeniedBoardingGalleyRes = VTSCharterDeniedBoardingJob.collapseRepeatsCharterDeniedBoardingGalley(new ArrayList<>(List.of(units * 5L + 3L, units * 8L + 32L, units * 5L + 34L, units * 1L + 4L, units * 8L + 37L)));
        score += collapseRepeatsCharterDeniedBoardingGalleyRes;
        long countOverCharterDeniedBoardingRes = VTSCharterDeniedBoarding.countOverCharterDeniedBoarding(new ArrayList<>(List.of(units * 4L + 40L, units * 7L + 38L, units * 3L + 39L, units * 4L + 27L, units * 4L + 31L)), units * 3L + 23L);
        score += countOverCharterDeniedBoardingRes;
        long parityCharterDeniedBoardingRes = VTSCharterDeniedBoarding.parityCharterDeniedBoarding(530L);
        score += parityCharterDeniedBoardingRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterDeniedBoardingUpgradeRes = VTSCharterDeniedBoardingAuditHook.severityCharterDeniedBoardingUpgrade(caseId + "-b", units * 8L + 36L, units * 4L + 2L);
        notes = notes + ("," + severityCharterDeniedBoardingUpgradeRes);
        String summaryCharterDeniedBoardingHangarRes = VTSCharterDeniedBoardingMapper.summaryCharterDeniedBoardingHangar(units * 5L + 30L, units * 4L + 10L);
        notes = notes + ("," + summaryCharterDeniedBoardingHangarRes);
        long smoothCharterDeniedBoardingDemandRes = VTSCharterDeniedBoarding.smoothCharterDeniedBoardingDemand(new ArrayList<>(List.of(38L, 39L, 85L, 25L)));
        score += smoothCharterDeniedBoardingDemandRes;
        String routeCharterDeniedBoardingDispatchScoreRes = VTSCharterDeniedBoardingPolicy.routeCharterDeniedBoardingDispatchScore(units * 2L + 24L, units * 6L + 28L, units * 6L + 20L);
        notes = notes + ("|" + routeCharterDeniedBoardingDispatchScoreRes);
        List<Long> chunkByLoadCharterDeniedBoardingCargoRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingCargo(new ArrayList<>(List.of(units * 1L + 36L, units * 3L + 37L, units * 4L + 31L, units * 6L + 36L, units * 8L + 25L)), units * 6L + 29L);
        score += chunkByLoadCharterDeniedBoardingCargoRes.size();
        List<Long> chunkByLoadCharterDeniedBoardingManifestRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingManifest(new ArrayList<>(List.of(5L, 73L, 79L, 52L, 53L)), 1105L);
        score += chunkByLoadCharterDeniedBoardingManifestRes.size();
        String viewCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingMapper.viewCharterDeniedBoardingLoad(units * 5L + 37L, units * 3L + 18L);
        notes = notes + ("/" + viewCharterDeniedBoardingLoadRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterDeniedBoardingRerouteRes = VTSCharterDeniedBoardingAuditHook.severityCharterDeniedBoardingReroute("agent", 1294L, 78L);
        notes = notes + ("," + severityCharterDeniedBoardingRerouteRes);
        String severityCharterDeniedBoardingDispatchRes = VTSCharterDeniedBoardingAuditHook.severityCharterDeniedBoardingDispatch("ops", 1540L, 2992L);
        notes = notes + (";" + severityCharterDeniedBoardingDispatchRes);
        long approvalForCharterDeniedBoardingRes = VTSCharterDeniedBoarding.approvalForCharterDeniedBoarding(units * 7L + 3L, units * 5L + 29L);
        score += approvalForCharterDeniedBoardingRes;
        long vetCharterDeniedBoardingFuelErrorsRes = VTSCharterDeniedBoardingValidator.vetCharterDeniedBoardingFuelErrors(units * 5L + 8L, units * 8L + 5L);
        score += vetCharterDeniedBoardingFuelErrorsRes;
        long weighCharterDeniedBoardingAgingRes = VTSCharterDeniedBoarding.weighCharterDeniedBoardingAging(1079L, 457L);
        score += weighCharterDeniedBoardingAgingRes;
        String stampCharterDeniedBoardingManifestRes = VTSCharterDeniedBoardingAuditHook.stampCharterDeniedBoardingManifest("agent", "ops", 1763L, 2679L);
        notes = notes + ("," + stampCharterDeniedBoardingManifestRes);
        String rateCharterDeniedBoardingGateRes = VTSCharterDeniedBoardingPolicy.rateCharterDeniedBoardingGate(units * 1L + 33L, units * 9L + 8L, units * 9L + 21L);
        notes = notes + ("|" + rateCharterDeniedBoardingGateRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterDeniedBoardingCargoRes = VTSCharterDeniedBoardingCalc.delayCompensationCharterDeniedBoardingCargo((double) units * 0.87 + 16.3, (double) units * 1.63 + 24.7, (double) units * 0.79 + 11.2, (double) units * 2.81 + 8.6, (double) units * 3.42 + 3.9);
        score += (long) delayCompensationCharterDeniedBoardingCargoRes;
        long ageCharterDeniedBoardingRes = VTSCharterDeniedBoarding.ageCharterDeniedBoarding(units * 2L + 39L, units * 5L + 8L);
        score += ageCharterDeniedBoardingRes;
        String validateCharterDeniedBoardingRampVerdictRes = VTSCharterDeniedBoardingValidator.validateCharterDeniedBoardingRampVerdict(629L, 110L);
        notes = notes + (";" + validateCharterDeniedBoardingRampVerdictRes);
        String gradeCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingPolicy.gradeCharterDeniedBoardingLoad(2770L, 1267L, 855L);
        notes = notes + ("|" + gradeCharterDeniedBoardingLoadRes);
        long envelopeSumCharterDeniedBoardingPalletRes = VTSCharterDeniedBoardingAdapter.envelopeSumCharterDeniedBoardingPallet(new ArrayList<>(List.of(47L, 68L, 80L, 64L)));
        score += envelopeSumCharterDeniedBoardingPalletRes;
        String negotiateCharterDeniedBoardingCabinRes = VTSCharterDeniedBoardingAdapter.negotiateCharterDeniedBoardingCabin(1864L, "MEAL");
        notes = notes + ("," + negotiateCharterDeniedBoardingCabinRes);
        long screenCharterDeniedBoardingGateErrorsRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingGateErrors(units * 8L + 37L, units * 3L + 18L);
        score += screenCharterDeniedBoardingGateErrorsRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterDeniedBoardingPaxRes = VTSCharterDeniedBoardingCalc.turnBufferMinCharterDeniedBoardingPax((double) units * 3.04 + 19.2, (double) units * 2.55 + 17.5, (double) units * 2.35 + 17.2, (double) units * 3.42 + 7.8);
        score += (long) turnBufferMinCharterDeniedBoardingPaxRes;
        String wrapCharterDeniedBoardingMileageRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingMileage("??", 1732L);
        notes = notes + ("/" + wrapCharterDeniedBoardingMileageRes);
        double ancillaryShareCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingCalc.ancillaryShareCharterDeniedBoardingTaxi((double) units * 2.85 + 14.0, (double) units * 1.37 + 23.9);
        score += (long) ancillaryShareCharterDeniedBoardingTaxiRes;
        long rankCharterDeniedBoardingRes = VTSCharterDeniedBoarding.rankCharterDeniedBoarding(units * 8L + 31L, units * 7L + 8L, units * 4L + 31L, (units % 2L) == 0L);
        score += rankCharterDeniedBoardingRes;
        boolean withinLimitCharterDeniedBoardingRes = VTSCharterDeniedBoarding.withinLimitCharterDeniedBoarding((double) units * 2.52 + 24.5, (double) units * 3.6 + 19.8, (double) units * 3.67 + 12.3);
        if (withinLimitCharterDeniedBoardingRes) score += 4L;
        String decideCharterDeniedBoardingSlottingScoreRes = VTSCharterDeniedBoardingPolicy.decideCharterDeniedBoardingSlottingScore(units * 9L + 26L, units * 9L + 11L, units * 1L + 33L);
        notes = notes + ("," + decideCharterDeniedBoardingSlottingScoreRes);
        long countSwitchesCharterDeniedBoardingRes = VTSCharterDeniedBoarding.countSwitchesCharterDeniedBoarding(new ArrayList<>(List.of(units * 4L + 30L, units * 9L + 17L, units * 4L + 9L, units * 3L + 32L)));
        score += countSwitchesCharterDeniedBoardingRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterDeniedBoardingUpgradeRes = VTSCharterDeniedBoardingAdapter.envelopeSumCharterDeniedBoardingUpgrade(new ArrayList<>(List.of(units * 5L + 26L, units * 5L + 28L, units * 7L + 9L)));
        score += envelopeSumCharterDeniedBoardingUpgradeRes;
        List<Long> apportionCharterDeniedBoardingLinesRes = VTSCharterDeniedBoarding.apportionCharterDeniedBoardingLines(768L, new ArrayList<>(List.of(43L, 54L, 72L)));
        score += apportionCharterDeniedBoardingLinesRes.size();
        long overflowCostCharterDeniedBoardingRes = VTSCharterDeniedBoarding.overflowCostCharterDeniedBoarding(2495L, 377L);
        score += overflowCostCharterDeniedBoardingRes;
        String exportCharterDeniedBoardingManifestRes = VTSCharterDeniedBoardingMapper.exportCharterDeniedBoardingManifest(units * 9L + 40L, units * 3L + 14L);
        notes = notes + ("|" + exportCharterDeniedBoardingManifestRes);
        String classifyCharterDeniedBoardingFuelRes = VTSCharterDeniedBoardingPolicy.classifyCharterDeniedBoardingFuel(units * 1L + 6L, units * 2L + 29L, units * 9L + 34L);
        notes = notes + (";" + classifyCharterDeniedBoardingFuelRes);
        long envelopeSumCharterDeniedBoardingPushbackRes = VTSCharterDeniedBoardingAdapter.envelopeSumCharterDeniedBoardingPushback(new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 3L, units * 2L + 17L)));
        score += envelopeSumCharterDeniedBoardingPushbackRes;
        long sampledSumCharterDeniedBoardingFareRes = VTSCharterDeniedBoardingJob.sampledSumCharterDeniedBoardingFare(new ArrayList<>(List.of(units * 2L + 5L, units * 3L + 34L, units * 4L + 33L, units * 9L + 27L, units * 9L + 36L)));
        score += sampledSumCharterDeniedBoardingFareRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterDeniedBoardingDispatchRes = VTSCharterDeniedBoardingSchedule.nextOpenDayCharterDeniedBoardingDispatch(1153L, new ArrayList<>(List.of(46L, 61L, 35L)));
        score += nextOpenDayCharterDeniedBoardingDispatchRes;
        String windowNowCharterDeniedBoardingMileageRes = VTSCharterDeniedBoardingSchedule.windowNowCharterDeniedBoardingMileage(2424L, 2010L);
        notes = notes + ("," + windowNowCharterDeniedBoardingMileageRes);
        String windowNowCharterDeniedBoardingMealRes = VTSCharterDeniedBoardingSchedule.windowNowCharterDeniedBoardingMeal(units * 8L + 24L, units * 8L + 1L);
        notes = notes + ("|" + windowNowCharterDeniedBoardingMealRes);
        long quoteCharterDeniedBoardingDispatchFactorRes = VTSCharterDeniedBoarding.quoteCharterDeniedBoardingDispatchFactor(units * 2L + 38L);
        score += quoteCharterDeniedBoardingDispatchFactorRes;
        long nextOpenDayCharterDeniedBoardingBagRes = VTSCharterDeniedBoardingSchedule.nextOpenDayCharterDeniedBoardingBag(units * 9L + 16L, new ArrayList<>(List.of(units * 2L + 32L, units * 9L + 4L, units * 9L + 6L, units * 5L + 1L)));
        score += nextOpenDayCharterDeniedBoardingBagRes;
        String decideCharterDeniedBoardingConnectScoreRes = VTSCharterDeniedBoardingPolicy.decideCharterDeniedBoardingConnectScore(1538L, 2435L, 335L);
        notes = notes + ("|" + decideCharterDeniedBoardingConnectScoreRes);
        long compoundCharterDeniedBoardingPenaltyRes = VTSCharterDeniedBoarding.compoundCharterDeniedBoardingPenalty(units * 9L + 12L, units * 7L + 23L);
        score += compoundCharterDeniedBoardingPenaltyRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterDeniedBoardingBoardingRes = VTSCharterDeniedBoardingAuditHook.severityCharterDeniedBoardingBoarding("desk", 466L, 1484L);
        notes = notes + ("/" + severityCharterDeniedBoardingBoardingRes);
        long penaltyCharterDeniedBoardingDelayRes = VTSCharterDeniedBoarding.penaltyCharterDeniedBoardingDelay(68L, 2406L);
        score += penaltyCharterDeniedBoardingDelayRes;
        String encodeCharterDeniedBoardingUpgradeRes = VTSCharterDeniedBoardingAdapter.encodeCharterDeniedBoardingUpgrade(2216L);
        notes = notes + ("|" + encodeCharterDeniedBoardingUpgradeRes);
        long dominantCharterDeniedBoardingLineRes = VTSCharterDeniedBoarding.dominantCharterDeniedBoardingLine(new ArrayList<>(List.of(units * 8L + 37L, units * 4L + 20L, units * 1L + 25L, units * 4L + 27L, units * 4L + 30L)), new ArrayList<>(List.of(units * 8L + 13L, units * 9L + 22L, units * 9L + 5L, units * 2L + 34L)));
        score += dominantCharterDeniedBoardingLineRes;
        long batchCountCharterDeniedBoardingBeltRes = VTSCharterDeniedBoardingJob.batchCountCharterDeniedBoardingBelt(new ArrayList<>(List.of(78L, 6L, 26L, 81L)), 1766L);
        score += batchCountCharterDeniedBoardingBeltRes;
        boolean inspectCharterDeniedBoardingRadarOkRes = VTSCharterDeniedBoardingValidator.inspectCharterDeniedBoardingRadarOk(units * 9L + 17L, units * 9L + 13L);
        if (inspectCharterDeniedBoardingRadarOkRes) score += 6L;
        List<Long> chunkByLoadCharterDeniedBoardingRampTowRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingRampTow(new ArrayList<>(List.of(units * 8L + 35L, units * 7L + 22L, units * 8L + 39L, units * 4L + 23L)), units * 4L + 10L);
        score += chunkByLoadCharterDeniedBoardingRampTowRes.size();
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingJob.runningBalanceCharterDeniedBoardingBlock(new ArrayList<>(List.of(80L, 89L, 18L)), 737L);
        score += runningBalanceCharterDeniedBoardingBlockRes;
        String receiveCharterDeniedBoardingPaxStrictRes = VTSCharterDeniedBoardingHandler.receiveCharterDeniedBoardingPaxStrict("rebook", 714L, 17L);
        notes = notes + ("|" + receiveCharterDeniedBoardingPaxStrictRes);
        long runningBalanceCharterDeniedBoardingStandRes = VTSCharterDeniedBoardingJob.runningBalanceCharterDeniedBoardingStand(new ArrayList<>(List.of(10L, 9L, 77L)), 1534L);
        score += runningBalanceCharterDeniedBoardingStandRes;
        String respondCharterDeniedBoardingBoardingRes = VTSCharterDeniedBoardingHandler.respondCharterDeniedBoardingBoarding("volunteer", 2288L);
        notes = notes + ("|" + respondCharterDeniedBoardingBoardingRes);
        double deiceFluidLitresCharterDeniedBoardingGateRes = VTSCharterDeniedBoardingCalc.deiceFluidLitresCharterDeniedBoardingGate((double) units * 0.87 + 23.1, (double) units * 3.79 + 2.7, (double) units * 3.16 + 3.8);
        score += (long) deiceFluidLitresCharterDeniedBoardingGateRes;
        long longestStreakCharterDeniedBoardingWeatherRes = VTSCharterDeniedBoardingJob.longestStreakCharterDeniedBoardingWeather(new ArrayList<>(List.of(63L, 24L, 86L, 52L)), 1681L);
        score += longestStreakCharterDeniedBoardingWeatherRes;
        boolean absorbCharterDeniedBoardingHangarAcceptsRes = VTSCharterDeniedBoardingHandler.absorbCharterDeniedBoardingHangarAccepts("unknown", units * 6L + 22L, units * 5L + 26L);
        if (absorbCharterDeniedBoardingHangarAcceptsRes) score += 5L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterDeniedBoardingHoldVerdictRes = VTSCharterDeniedBoardingValidator.vetCharterDeniedBoardingHoldVerdict(units * 3L + 20L, units * 4L + 12L);
        notes = notes + (";" + vetCharterDeniedBoardingHoldVerdictRes);
        String digestCharterDeniedBoardingTurnRes = VTSCharterDeniedBoardingMapper.digestCharterDeniedBoardingTurn(units * 7L + 5L, units * 9L + 22L);
        notes = notes + ("/" + digestCharterDeniedBoardingTurnRes);
        long checkCharterDeniedBoardingDispatchMaskRes = VTSCharterDeniedBoardingValidator.checkCharterDeniedBoardingDispatchMask(units * 1L + 16L, units * 2L + 17L);
        score += checkCharterDeniedBoardingDispatchMaskRes;
        String gradeCharterDeniedBoardingBoardingMemberRes = VTSCharterDeniedBoardingPolicy.gradeCharterDeniedBoardingBoardingMember(units * 4L + 25L, units * 5L + 8L, (units % 2L) == 1L);
        notes = notes + (";" + gradeCharterDeniedBoardingBoardingMemberRes);
        String wrapCharterDeniedBoardingRerouteRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingReroute("UPGRADE", units * 1L + 15L);
        notes = notes + ("/" + wrapCharterDeniedBoardingRerouteRes);
        String routeCharterDeniedBoardingRadarMemberRes = VTSCharterDeniedBoardingPolicy.routeCharterDeniedBoardingRadarMember(1056L, 467L, false);
        notes = notes + ("," + routeCharterDeniedBoardingRadarMemberRes);
        long forecastCharterDeniedBoardingRecentRes = VTSCharterDeniedBoarding.forecastCharterDeniedBoardingRecent(new ArrayList<>(List.of(42L, 62L, 70L, 44L)));
        score += forecastCharterDeniedBoardingRecentRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterDeniedBoardingWeatherRes = VTSCharterDeniedBoardingAuditHook.trailCharterDeniedBoardingWeather(caseId + "-b", caseId + "-c", units * 4L + 28L, units * 7L + 11L);
        notes = notes + ("/" + trailCharterDeniedBoardingWeatherRes);
        long grantCharterDeniedBoardingWithinRes = VTSCharterDeniedBoarding.grantCharterDeniedBoardingWithin(units * 7L + 16L, units * 5L + 15L, units * 3L + 1L);
        score += grantCharterDeniedBoardingWithinRes;
        String windowNowCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingSchedule.windowNowCharterDeniedBoardingTaxi(units * 7L + 3L, units * 1L + 14L);
        notes = notes + ("," + windowNowCharterDeniedBoardingTaxiRes);
        long screenCharterDeniedBoardingSlottingMaskRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingSlottingMask(units * 3L + 22L, units * 9L + 24L);
        score += screenCharterDeniedBoardingSlottingMaskRes;
        String inspectCharterDeniedBoardingBlockNotesRes = VTSCharterDeniedBoardingValidator.inspectCharterDeniedBoardingBlockNotes(units * 3L + 1L, units * 1L + 18L);
        notes = notes + ("," + inspectCharterDeniedBoardingBlockNotesRes);
        long decayedCharterDeniedBoardingBalanceRes = VTSCharterDeniedBoarding.decayedCharterDeniedBoardingBalance(2158L, 1181L);
        score += decayedCharterDeniedBoardingBalanceRes;
        long reactCharterDeniedBoardingTaxiAmountRes = VTSCharterDeniedBoardingHandler.reactCharterDeniedBoardingTaxiAmount("volunteer", units * 7L + 37L, units * 6L + 25L);
        score += reactCharterDeniedBoardingTaxiAmountRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterDeniedBoardingSlottingRes = VTSCharterDeniedBoardingMapper.labelCharterDeniedBoardingSlotting(units * 6L + 38L, units * 2L + 24L);
        notes = notes + ("/" + labelCharterDeniedBoardingSlottingRes);
        long screenCharterDeniedBoardingTowErrorsRes = VTSCharterDeniedBoardingValidator.screenCharterDeniedBoardingTowErrors(1363L, 2994L);
        score += screenCharterDeniedBoardingTowErrorsRes;
        long checkDigitCharterDeniedBoardingRes = VTSCharterDeniedBoarding.checkDigitCharterDeniedBoarding(657L);
        score += checkDigitCharterDeniedBoardingRes;
        String wrapCharterDeniedBoardingWeatherRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingWeather("GATE", 2493L);
        notes = notes + ("/" + wrapCharterDeniedBoardingWeatherRes);
        List<Long> tallyBandsCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingJob.tallyBandsCharterDeniedBoardingLoad(new ArrayList<>(List.of(units * 9L + 22L, units * 3L + 8L, units * 8L + 29L)));
        score += tallyBandsCharterDeniedBoardingLoadRes.size();
        String classifyCharterDeniedBoardingPaxMemberRes = VTSCharterDeniedBoardingPolicy.classifyCharterDeniedBoardingPaxMember(2872L, 936L, true);
        notes = notes + (";" + classifyCharterDeniedBoardingPaxMemberRes);
        long excessCharterDeniedBoardingBagRes = VTSCharterDeniedBoardingJob.excessCharterDeniedBoardingBag(new ArrayList<>(List.of(units * 6L + 40L, units * 7L + 39L, units * 1L + 26L)), units * 5L + 5L);
        score += excessCharterDeniedBoardingBagRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterDeniedBoardingMileageRes = VTSCharterDeniedBoardingSchedule.isDueCharterDeniedBoardingMileage(2713L, 1257L, 938L);
        if (isDueCharterDeniedBoardingMileageRes) score += 4L;
        long windowCharterDeniedBoardingMeanRes = VTSCharterDeniedBoarding.windowCharterDeniedBoardingMean(new ArrayList<>(List.of(85L, 42L, 27L, 7L)), 2218L);
        score += windowCharterDeniedBoardingMeanRes;
        long scoreCharterDeniedBoardingRes = VTSCharterDeniedBoarding.scoreCharterDeniedBoarding(244L, 1417L, 2590L, false);
        score += scoreCharterDeniedBoardingRes;
        long nextRunCharterDeniedBoardingTaxiRes = VTSCharterDeniedBoardingSchedule.nextRunCharterDeniedBoardingTaxi(units * 3L + 35L);
        score += nextRunCharterDeniedBoardingTaxiRes;
        String decideCharterDeniedBoardingKioskMemberRes = VTSCharterDeniedBoardingPolicy.decideCharterDeniedBoardingKioskMember(units * 9L + 17L, units * 6L + 25L, (units % 2L) == 0L);
        notes = notes + ("," + decideCharterDeniedBoardingKioskMemberRes);
        String negotiateCharterDeniedBoardingRerouteRes = VTSCharterDeniedBoardingAdapter.negotiateCharterDeniedBoardingReroute(1312L, "SECTOR");
        notes = notes + ("/" + negotiateCharterDeniedBoardingRerouteRes);
        boolean respondCharterDeniedBoardingConnectAcceptsRes = VTSCharterDeniedBoardingHandler.respondCharterDeniedBoardingConnectAccepts("unknown", units * 1L + 10L, units * 8L + 32L);
        if (respondCharterDeniedBoardingConnectAcceptsRes) score += 1L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterDeniedBoardingTurnRes = VTSCharterDeniedBoardingJob.chunkByLoadCharterDeniedBoardingTurn(new ArrayList<>(List.of(70L, 9L, 31L, 14L)), 201L);
        score += chunkByLoadCharterDeniedBoardingTurnRes.size();
        double deiceFluidLitresCharterDeniedBoardingTailRes = VTSCharterDeniedBoardingCalc.deiceFluidLitresCharterDeniedBoardingTail((double) units * 0.92 + 4.4, (double) units * 3.72 + 6.3, (double) units * 1.12 + 22.4);
        score += (long) deiceFluidLitresCharterDeniedBoardingTailRes;
        boolean isDuplicateCharterDeniedBoardingRes = VTSCharterDeniedBoarding.isDuplicateCharterDeniedBoarding(new ArrayList<>(List.of(80L, 75L, 16L, 80L, 73L)), 2784L, 360L);
        if (isDuplicateCharterDeniedBoardingRes) score += 2L;
        long missedRunsCharterDeniedBoardingHangarRes = VTSCharterDeniedBoardingSchedule.missedRunsCharterDeniedBoardingHangar(units * 8L + 17L, units * 9L + 17L);
        score += missedRunsCharterDeniedBoardingHangarRes;
        double tripFuelKgCharterDeniedBoardingDispatchRes = VTSCharterDeniedBoardingCalc.tripFuelKgCharterDeniedBoardingDispatch((double) units * 1.05 + 17.2, (double) units * 0.91 + 16.8, (double) units * 2.98 + 25.0, (double) units * 3.02 + 17.4);
        score += (long) tripFuelKgCharterDeniedBoardingDispatchRes;
        String snapshotCharterDeniedBoardingLoungeRes = VTSCharterDeniedBoardingMapper.snapshotCharterDeniedBoardingLounge(units * 8L + 8L, units * 9L + 27L);
        notes = notes + ("/" + snapshotCharterDeniedBoardingLoungeRes);
        String validateCharterDeniedBoardingDeiceNotesRes = VTSCharterDeniedBoardingValidator.validateCharterDeniedBoardingDeiceNotes(units * 2L + 36L, units * 7L + 20L);
        notes = notes + ("|" + validateCharterDeniedBoardingDeiceNotesRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterDeniedBoardingLoungeRes = VTSCharterDeniedBoardingAdapter.wrapCharterDeniedBoardingLounge("PAX", units * 5L + 32L);
        notes = notes + ("," + wrapCharterDeniedBoardingLoungeRes);
        double crewDutyHoursCharterDeniedBoardingPushbackRes = VTSCharterDeniedBoardingCalc.crewDutyHoursCharterDeniedBoardingPushback((double) units * 2.75 + 3.7, (double) units * 3.48 + 13.6, (double) units * 1.53 + 16.3);
        score += (long) crewDutyHoursCharterDeniedBoardingPushbackRes;
        String exportCharterDeniedBoardingDeiceRes = VTSCharterDeniedBoardingMapper.exportCharterDeniedBoardingDeice(units * 1L + 15L, units * 6L + 16L);
        notes = notes + ("|" + exportCharterDeniedBoardingDeiceRes);
        long sampledSumCharterDeniedBoardingCargoRes = VTSCharterDeniedBoardingJob.sampledSumCharterDeniedBoardingCargo(new ArrayList<>(List.of(units * 9L + 27L, units * 4L + 37L, units * 6L + 21L, units * 7L + 8L)));
        score += sampledSumCharterDeniedBoardingCargoRes;
        boolean respondCharterDeniedBoardingCrewAcceptsRes = VTSCharterDeniedBoardingHandler.respondCharterDeniedBoardingCrewAccepts("volunteer", 844L, 419L);
        if (respondCharterDeniedBoardingCrewAcceptsRes) score += 1L;
        double ancillaryShareCharterDeniedBoardingBagRes = VTSCharterDeniedBoardingCalc.ancillaryShareCharterDeniedBoardingBag((double) units * 2.83 + 2.4, (double) units * 1.94 + 20.9);
        score += (long) ancillaryShareCharterDeniedBoardingBagRes;
        long apportionCharterDeniedBoardingRes = VTSCharterDeniedBoarding.apportionCharterDeniedBoarding(809L, 62L, 2762L);
        score += apportionCharterDeniedBoardingRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterDeniedBoardingUpgradeTreeRes = VTSCharterDeniedBoardingPolicy.routeCharterDeniedBoardingUpgradeTree(1486L, 2088L, 1264L);
        notes = notes + (";" + routeCharterDeniedBoardingUpgradeTreeRes);
        String stampCharterDeniedBoardingRes = VTSCharterDeniedBoarding.stampCharterDeniedBoarding("agent", "desk", 615L, 2295L);
        notes = notes + ("/" + stampCharterDeniedBoardingRes);
        long bandIndexCharterDeniedBoardingRes = VTSCharterDeniedBoarding.bandIndexCharterDeniedBoarding(509L, new ArrayList<>(List.of(90L, 49L, 8L, 76L, 59L)));
        score += bandIndexCharterDeniedBoardingRes;
        String hysteresisCharterDeniedBoardingRes = VTSCharterDeniedBoarding.hysteresisCharterDeniedBoarding(2704L, "ops");
        notes = notes + ("/" + hysteresisCharterDeniedBoardingRes);
        boolean checkWindowCharterDeniedBoardingRes = VTSCharterDeniedBoarding.checkWindowCharterDeniedBoarding(862L, 1078L, 2797L);
        if (checkWindowCharterDeniedBoardingRes) score += 1L;
        long sampledSumCharterDeniedBoardingBoardingRes = VTSCharterDeniedBoardingJob.sampledSumCharterDeniedBoardingBoarding(new ArrayList<>(List.of(units * 6L + 37L, units * 5L + 2L, units * 7L + 16L, units * 8L + 15L)));
        score += sampledSumCharterDeniedBoardingBoardingRes;
        long excessCharterDeniedBoardingGateRes = VTSCharterDeniedBoardingJob.excessCharterDeniedBoardingGate(new ArrayList<>(List.of(82L, 67L, 44L, 79L, 17L)), 1542L);
        score += excessCharterDeniedBoardingGateRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountCharterDeniedBoardingRes = VTSCharterDeniedBoarding.discountCharterDeniedBoarding(units * 4L + 19L, units * 2L + 14L, (units % 2L) == 0L);
        score += discountCharterDeniedBoardingRes;
        String auditCharterDeniedBoardingKioskRes = VTSCharterDeniedBoardingAuditHook.auditCharterDeniedBoardingKiosk("desk", "batch", 2393L, 2637L);
        notes = notes + (";" + auditCharterDeniedBoardingKioskRes);
        List<Long> allocateCharterDeniedBoardingRes = VTSCharterDeniedBoarding.allocateCharterDeniedBoarding(2498L, new ArrayList<>(List.of(46L, 2L, 83L)));
        score += allocateCharterDeniedBoardingRes.size();
        double takeoffMassKgCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingCalc.takeoffMassKgCharterDeniedBoardingLoad((double) units * 3.11 + 24.0, (double) units * 1.18 + 1.9, (double) units * 3.69 + 26.0, (double) units * 2.79 + 20.4);
        score += (long) takeoffMassKgCharterDeniedBoardingLoadRes;
        String judgeCharterDeniedBoardingHangarScoreRes = VTSCharterDeniedBoardingPolicy.judgeCharterDeniedBoardingHangarScore(1186L, 2173L, 1205L);
        notes = notes + ("|" + judgeCharterDeniedBoardingHangarScoreRes);
        double delayCompensationCharterDeniedBoardingCrewRes = VTSCharterDeniedBoardingCalc.delayCompensationCharterDeniedBoardingCrew((double) units * 0.98 + 12.2, (double) units * 2.14 + 1.3, (double) units * 3.74 + 10.8, (double) units * 1.52 + 5.7, (double) units * 3.99 + 6.3);
        score += (long) delayCompensationCharterDeniedBoardingCrewRes;
        String viewCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingMapper.viewCharterDeniedBoardingBlock(units * 7L + 7L, units * 6L + 13L);
        notes = notes + (";" + viewCharterDeniedBoardingBlockRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterDeniedBoarding review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterDeniedBoardingCargoRes = VTSCharterDeniedBoardingMapper.exportCharterDeniedBoardingCargo(units * 9L + 6L, units * 2L + 7L);
        notes = notes + ("/" + exportCharterDeniedBoardingCargoRes);
        String routeCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingPolicy.routeCharterDeniedBoardingBlock(2238L, 889L, 1980L);
        notes = notes + ("|" + routeCharterDeniedBoardingBlockRes);
        long respondCharterDeniedBoardingConnectAmountRes = VTSCharterDeniedBoardingHandler.respondCharterDeniedBoardingConnectAmount("uplift", units * 7L + 40L, units * 2L + 4L);
        score += respondCharterDeniedBoardingConnectAmountRes;
        String windowNowCharterDeniedBoardingLoadRes = VTSCharterDeniedBoardingSchedule.windowNowCharterDeniedBoardingLoad(units * 1L + 33L, units * 7L + 20L);
        notes = notes + ("|" + windowNowCharterDeniedBoardingLoadRes);
        double ancillaryShareCharterDeniedBoardingBlockRes = VTSCharterDeniedBoardingCalc.ancillaryShareCharterDeniedBoardingBlock((double) units * 1.8 + 17.3, (double) units * 1.84 + 2.8);
        score += (long) ancillaryShareCharterDeniedBoardingBlockRes;
        String trailCharterDeniedBoardingPaxRes = VTSCharterDeniedBoardingAuditHook.trailCharterDeniedBoardingPax(caseId + "-a", caseId + "-c", units * 3L + 25L, units * 6L + 33L);
        notes = notes + ("/" + trailCharterDeniedBoardingPaxRes);
        long longestStreakCharterDeniedBoardingDispatchRes = VTSCharterDeniedBoardingJob.longestStreakCharterDeniedBoardingDispatch(new ArrayList<>(List.of(units * 8L + 2L, units * 2L + 13L, units * 5L + 23L, units * 8L + 18L)), units * 7L + 18L);
        score += longestStreakCharterDeniedBoardingDispatchRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterDeniedBoarding(String caseId, long units) {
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
