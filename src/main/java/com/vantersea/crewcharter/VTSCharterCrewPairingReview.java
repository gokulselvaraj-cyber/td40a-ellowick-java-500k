package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterCrewPairing: runs every rule and layer of the entity in steps. */
public final class VTSCharterCrewPairingReview {
    private VTSCharterCrewPairingReview() {}

    // CharterCrewPairing review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterCrewPairingRerouteRes = VTSCharterCrewPairingMapper.digestCharterCrewPairingReroute(units * 2L + 35L, (double) units * 0.91 + 23.5, "A1");
        notes = notes + (";" + digestCharterCrewPairingRerouteRes);
        double delayCompensationCharterCrewPairingKioskRes = VTSCharterCrewPairingCalc.delayCompensationCharterCrewPairingKiosk((double) units * 1.52 + 14.0, (double) units * 1.43 + 7.5, (double) units * 3.74 + 29.1, (double) units * 2.27 + 19.9, (double) units * 1.25 + 5.5);
        score += (long) delayCompensationCharterCrewPairingKioskRes;
        String hysteresisCharterCrewPairingRes = VTSCharterCrewPairing.hysteresisCharterCrewPairing(404L, "batch");
        notes = notes + ("|" + hysteresisCharterCrewPairingRes);
        boolean validateCharterCrewPairingDeiceRes = VTSCharterCrewPairingValidator.validateCharterCrewPairingDeice(12.6, 893L);
        if (validateCharterCrewPairingDeiceRes) score += 3L;
        String severityCharterCrewPairingCargoRes = VTSCharterCrewPairingAuditHook.severityCharterCrewPairingCargo("batch", 306L, 1639L);
        notes = notes + ("," + severityCharterCrewPairingCargoRes);
        double turnBufferMinCharterCrewPairingHoldRes = VTSCharterCrewPairingCalc.turnBufferMinCharterCrewPairingHold((double) units * 3.77 + 14.1, (double) units * 3.53 + 22.4, (double) units * 2.1 + 18.1, (double) units * 1.77 + 28.9);
        score += (long) turnBufferMinCharterCrewPairingHoldRes;
        String calendarCharterCrewPairingRes = VTSCharterCrewPairing.calendarCharterCrewPairing(533L, 3L);
        notes = notes + (";" + calendarCharterCrewPairingRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterCrewPairingRes = VTSCharterCrewPairing.parityCharterCrewPairing(units * 4L + 33L);
        score += parityCharterCrewPairingRes;
        long missedRunsCharterCrewPairingStandRes = VTSCharterCrewPairingSchedule.missedRunsCharterCrewPairingStand(953L, 2272L);
        score += missedRunsCharterCrewPairingStandRes;
        long checkDigitCharterCrewPairingRes = VTSCharterCrewPairing.checkDigitCharterCrewPairing(2484L);
        score += checkDigitCharterCrewPairingRes;
        boolean validateCharterCrewPairingApronRes = VTSCharterCrewPairingValidator.validateCharterCrewPairingApron(994L, 15.4);
        if (validateCharterCrewPairingApronRes) score += 6L;
        long collapseRepeatsCharterCrewPairingUpliftRes = VTSCharterCrewPairingJob.collapseRepeatsCharterCrewPairingUplift(new ArrayList<>(List.of(units * 7L + 32L, units * 6L + 18L, units * 2L + 11L, units * 5L + 14L)));
        score += collapseRepeatsCharterCrewPairingUpliftRes;
        List<Long> tallyBandsCharterCrewPairingMileageRes = VTSCharterCrewPairingJob.tallyBandsCharterCrewPairingMileage(new ArrayList<>(List.of(units * 7L + 40L, units * 7L + 11L, units * 2L + 11L)));
        score += tallyBandsCharterCrewPairingMileageRes.size();
        double crewDutyHoursCharterCrewPairingLoadRes = VTSCharterCrewPairingCalc.crewDutyHoursCharterCrewPairingLoad((double) units * 3.84 + 13.7, (double) units * 3.65 + 6.6, (double) units * 3.12 + 21.0);
        score += (long) crewDutyHoursCharterCrewPairingLoadRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterCrewPairingSectorMemberRes = VTSCharterCrewPairingPolicy.decideCharterCrewPairingSectorMember(units * 8L + 25L, units * 5L + 25L, (units % 2L) == 0L);
        notes = notes + ("," + decideCharterCrewPairingSectorMemberRes);
        long collapseRepeatsCharterCrewPairingTurnRes = VTSCharterCrewPairingJob.collapseRepeatsCharterCrewPairingTurn(new ArrayList<>(List.of(45L, 57L, 45L, 90L, 86L)));
        score += collapseRepeatsCharterCrewPairingTurnRes;
        long batchCountCharterCrewPairingManifestRes = VTSCharterCrewPairingJob.batchCountCharterCrewPairingManifest(new ArrayList<>(List.of(56L, 63L, 38L, 6L)), 1936L);
        score += batchCountCharterCrewPairingManifestRes;
        double yieldPerMileCharterCrewPairingWeatherRes = VTSCharterCrewPairingCalc.yieldPerMileCharterCrewPairingWeather((double) units * 2.04 + 29.6, (double) units * 2.34 + 3.9);
        score += (long) yieldPerMileCharterCrewPairingWeatherRes;
        boolean screenCharterCrewPairingRadarRes = VTSCharterCrewPairingValidator.screenCharterCrewPairingRadar(3.2, 2012L);
        if (screenCharterCrewPairingRadarRes) score += 9L;
        long backoffCharterCrewPairingRes = VTSCharterCrewPairing.backoffCharterCrewPairing(2136L, 1034L, 2237L);
        score += backoffCharterCrewPairingRes;
        boolean validateCharterCrewPairingMealRes = VTSCharterCrewPairingValidator.validateCharterCrewPairingMeal(9.9, 2770L);
        if (validateCharterCrewPairingMealRes) score += 2L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterCrewPairingHoldRes = VTSCharterCrewPairingAdapter.wrapCharterCrewPairingHold("FUEL", 1540L);
        notes = notes + ("," + wrapCharterCrewPairingHoldRes);
        long nextOpenDayCharterCrewPairingMileageRes = VTSCharterCrewPairingSchedule.nextOpenDayCharterCrewPairingMileage(275L, new ArrayList<>(List.of(36L, 75L, 82L, 59L)));
        score += nextOpenDayCharterCrewPairingMileageRes;
        long carryOverCharterCrewPairingRes = VTSCharterCrewPairing.carryOverCharterCrewPairing(351L, 2878L, 2975L);
        score += carryOverCharterCrewPairingRes;
        String rateCharterCrewPairingKioskRes = VTSCharterCrewPairingPolicy.rateCharterCrewPairingKiosk(units * 5L + 34L, units * 7L + 8L, units * 9L + 25L);
        notes = notes + ("|" + rateCharterCrewPairingKioskRes);
        String labelCharterCrewPairingBlockRes = VTSCharterCrewPairingMapper.labelCharterCrewPairingBlock((double) units * 2.38 + 13.5, "B2", units * 7L + 5L);
        notes = notes + ("/" + labelCharterCrewPairingBlockRes);
        long respondCharterCrewPairingPaxAmountRes = VTSCharterCrewPairingHandler.respondCharterCrewPairingPaxAmount("galley", units * 4L + 39L, units * 6L + 32L);
        score += respondCharterCrewPairingPaxAmountRes;
        String routeCharterCrewPairingPalletLadderRes = VTSCharterCrewPairingPolicy.routeCharterCrewPairingPalletLadder(units * 1L + 15L, units * 9L + 11L);
        notes = notes + ("/" + routeCharterCrewPairingPalletLadderRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterCrewPairingFuelRes = VTSCharterCrewPairingCalc.delayCompensationCharterCrewPairingFuel((double) units * 2.99 + 28.2, (double) units * 0.9 + 28.4, (double) units * 2.12 + 19.2, (double) units * 2.32 + 22.9, (double) units * 3.86 + 18.5);
        score += (long) delayCompensationCharterCrewPairingFuelRes;
        long countSwitchesCharterCrewPairingRes = VTSCharterCrewPairing.countSwitchesCharterCrewPairing(new ArrayList<>(List.of(units * 9L + 25L, units * 1L + 40L, units * 8L + 35L)));
        score += countSwitchesCharterCrewPairingRes;
        List<Long> rationCharterCrewPairingRes = VTSCharterCrewPairing.rationCharterCrewPairing(new ArrayList<>(List.of(33L, 38L, 87L)), 83L);
        score += rationCharterCrewPairingRes.size();
        String checkpointCharterCrewPairingCabinRes = VTSCharterCrewPairingAuditHook.checkpointCharterCrewPairingCabin("batch", 1558L);
        notes = notes + ("|" + checkpointCharterCrewPairingCabinRes);
        double yieldPerMileCharterCrewPairingGateRes = VTSCharterCrewPairingCalc.yieldPerMileCharterCrewPairingGate((double) units * 3.52 + 19.8, (double) units * 2.89 + 25.6);
        score += (long) yieldPerMileCharterCrewPairingGateRes;
        long decodeCharterCrewPairingApronRes = VTSCharterCrewPairingAdapter.decodeCharterCrewPairingApron("PAX");
        score += decodeCharterCrewPairingApronRes;
        boolean handleCharterCrewPairingPushbackAcceptsRes = VTSCharterCrewPairingHandler.handleCharterCrewPairingPushbackAccepts("manifest", 2299L, 1141L);
        if (handleCharterCrewPairingPushbackAcceptsRes) score += 7L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterCrewPairingRes = VTSCharterCrewPairing.trailCharterCrewPairing("batch", "ops", 1220L, 2370L);
        notes = notes + (";" + trailCharterCrewPairingRes);
        long tallyCharterCrewPairingCrewRatioRes = VTSCharterCrewPairing.tallyCharterCrewPairingCrewRatio(units * 7L + 21L);
        score += tallyCharterCrewPairingCrewRatioRes;
        boolean screenCharterCrewPairingUpliftOkRes = VTSCharterCrewPairingValidator.screenCharterCrewPairingUpliftOk((double) units * 3.25 + 29.1, units * 4L + 7L);
        if (screenCharterCrewPairingUpliftOkRes) score += 1L;
        List<Long> chunkByLoadCharterCrewPairingStandRes = VTSCharterCrewPairingJob.chunkByLoadCharterCrewPairingStand(new ArrayList<>(List.of(32L, 31L, 34L)), 1974L);
        score += chunkByLoadCharterCrewPairingStandRes.size();
        String windowNowCharterCrewPairingApronRes = VTSCharterCrewPairingSchedule.windowNowCharterCrewPairingApron(1735L, 2598L);
        notes = notes + ("/" + windowNowCharterCrewPairingApronRes);
        long envelopeSumCharterCrewPairingBeltRes = VTSCharterCrewPairingAdapter.envelopeSumCharterCrewPairingBelt(new ArrayList<>(List.of(units * 3L + 37L, units * 8L + 16L, units * 2L + 3L, units * 1L + 39L)));
        score += envelopeSumCharterCrewPairingBeltRes;
        long approvalForCharterCrewPairingRes = VTSCharterCrewPairing.approvalForCharterCrewPairing(1960L, 1321L);
        score += approvalForCharterCrewPairingRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbCharterCrewPairingUpliftAcceptsRes = VTSCharterCrewPairingHandler.absorbCharterCrewPairingUpliftAccepts("assign", 386L, 1566L);
        if (absorbCharterCrewPairingUpliftAcceptsRes) score += 7L;
        long penaltyCharterCrewPairingDelayRes = VTSCharterCrewPairing.penaltyCharterCrewPairingDelay(units * 7L + 21L, units * 7L + 37L);
        score += penaltyCharterCrewPairingDelayRes;
        long envelopeSumCharterCrewPairingWeatherRes = VTSCharterCrewPairingAdapter.envelopeSumCharterCrewPairingWeather(new ArrayList<>(List.of(units * 7L + 2L, units * 7L + 21L, units * 4L + 8L)));
        score += envelopeSumCharterCrewPairingWeatherRes;
        String digestCharterCrewPairingApronRes = VTSCharterCrewPairingMapper.digestCharterCrewPairingApron("A1", (double) units * 2.57 + 3.5, units * 5L + 29L);
        notes = notes + ("," + digestCharterCrewPairingApronRes);
        String summaryCharterCrewPairingConnectRes = VTSCharterCrewPairingMapper.summaryCharterCrewPairingConnect(units * 3L + 36L, "A1");
        notes = notes + ("/" + summaryCharterCrewPairingConnectRes);
        boolean isDuplicateCharterCrewPairingRes = VTSCharterCrewPairing.isDuplicateCharterCrewPairing(new ArrayList<>(List.of(units * 8L + 10L, units * 8L + 13L, units * 8L + 12L)), units * 9L + 32L, units * 2L + 17L);
        if (isDuplicateCharterCrewPairingRes) score += 8L;
        long envelopeSumCharterCrewPairingBagRes = VTSCharterCrewPairingAdapter.envelopeSumCharterCrewPairingBag(new ArrayList<>(List.of(51L, 25L, 86L, 7L, 57L)));
        score += envelopeSumCharterCrewPairingBagRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterCrewPairingOutlookRes = VTSCharterCrewPairing.trendCharterCrewPairingOutlook(new ArrayList<>(List.of(37L, 43L, 18L, 46L, 33L)), 1034L);
        score += trendCharterCrewPairingOutlookRes;
        String decideCharterCrewPairingCabinRes = VTSCharterCrewPairingPolicy.decideCharterCrewPairingCabin(units * 1L + 31L, units * 2L + 34L, units * 6L + 2L);
        notes = notes + ("/" + decideCharterCrewPairingCabinRes);
        List<Long> chunkByLoadCharterCrewPairingSlottingRes = VTSCharterCrewPairingJob.chunkByLoadCharterCrewPairingSlotting(new ArrayList<>(List.of(units * 8L + 26L, units * 1L + 11L, units * 1L + 8L)), units * 7L + 13L);
        score += chunkByLoadCharterCrewPairingSlottingRes.size();
        String exportCharterCrewPairingWeatherRes = VTSCharterCrewPairingMapper.exportCharterCrewPairingWeather("B2", units * 7L + 29L);
        notes = notes + ("," + exportCharterCrewPairingWeatherRes);
        double turnBufferMinCharterCrewPairingPaxRes = VTSCharterCrewPairingCalc.turnBufferMinCharterCrewPairingPax((double) units * 1.41 + 5.4, (double) units * 3.41 + 7.4, (double) units * 3.27 + 10.1, (double) units * 2.63 + 15.4);
        score += (long) turnBufferMinCharterCrewPairingPaxRes;
        List<Long> tallyBandsCharterCrewPairingApronRes = VTSCharterCrewPairingJob.tallyBandsCharterCrewPairingApron(new ArrayList<>(List.of(45L, 11L, 45L)));
        score += tallyBandsCharterCrewPairingApronRes.size();
        String wrapCharterCrewPairingCabinRes = VTSCharterCrewPairingAdapter.wrapCharterCrewPairingCabin("REROUTE", 2540L);
        notes = notes + ("|" + wrapCharterCrewPairingCabinRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterCrewPairingUpgradeRes = VTSCharterCrewPairingAuditHook.checkpointCharterCrewPairingUpgrade("ops", 1298L);
        notes = notes + (";" + checkpointCharterCrewPairingUpgradeRes);
        String judgeCharterCrewPairingDeiceLadderRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingDeiceLadder(2048L, 2967L);
        notes = notes + ("/" + judgeCharterCrewPairingDeiceLadderRes);
        long spreadOfCharterCrewPairingMileageRes = VTSCharterCrewPairingJob.spreadOfCharterCrewPairingMileage(new ArrayList<>(List.of(units * 3L + 38L, units * 9L + 13L, units * 7L + 18L)));
        score += spreadOfCharterCrewPairingMileageRes;
        long locateCharterCrewPairingTwinRes = VTSCharterCrewPairing.locateCharterCrewPairingTwin(new ArrayList<>(List.of(units * 5L + 26L, units * 5L + 6L, units * 5L + 16L)), units * 4L + 11L, units * 7L + 28L);
        score += locateCharterCrewPairingTwinRes;
        double reserveFuelKgCharterCrewPairingPalletRes = VTSCharterCrewPairingCalc.reserveFuelKgCharterCrewPairingPallet((double) units * 0.95 + 13.1, (double) units * 0.91 + 11.1, (double) units * 1.5 + 14.7);
        score += (long) reserveFuelKgCharterCrewPairingPalletRes;
        long runningBalanceCharterCrewPairingTaxiRes = VTSCharterCrewPairingJob.runningBalanceCharterCrewPairingTaxi(new ArrayList<>(List.of(units * 4L + 37L, units * 9L + 39L, units * 4L + 3L, units * 3L + 6L)), units * 6L + 30L);
        score += runningBalanceCharterCrewPairingTaxiRes;
        long absorbCharterCrewPairingSlottingWeightRes = VTSCharterCrewPairingHandler.absorbCharterCrewPairingSlottingWeight("unknown", units * 3L + 21L, units * 8L + 22L);
        score += absorbCharterCrewPairingSlottingWeightRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterCrewPairingGateRes = VTSCharterCrewPairingJob.batchCountCharterCrewPairingGate(new ArrayList<>(List.of(47L, 35L, 70L, 24L, 49L)), 269L);
        score += batchCountCharterCrewPairingGateRes;
        boolean flagRepeatCharterCrewPairingRes = VTSCharterCrewPairing.flagRepeatCharterCrewPairing(new ArrayList<>(List.of(units * 3L + 22L, units * 1L + 21L, units * 8L + 29L)), units * 6L + 31L, units * 3L + 34L);
        if (flagRepeatCharterCrewPairingRes) score += 6L;
        long ladderCharterCrewPairingChargeRes = VTSCharterCrewPairing.ladderCharterCrewPairingCharge(units * 9L + 15L, units * 9L + 10L);
        score += ladderCharterCrewPairingChargeRes;
        String exportCharterCrewPairingGateRes = VTSCharterCrewPairingMapper.exportCharterCrewPairingGate("B2", (double) units * 1.58 + 2.4);
        notes = notes + (";" + exportCharterCrewPairingGateRes);
        long envelopeSumCharterCrewPairingGateRes = VTSCharterCrewPairingAdapter.envelopeSumCharterCrewPairingGate(new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 8L, units * 9L + 11L, units * 6L + 33L, units * 7L + 5L)));
        score += envelopeSumCharterCrewPairingGateRes;
        double deiceFluidLitresCharterCrewPairingLoadRes = VTSCharterCrewPairingCalc.deiceFluidLitresCharterCrewPairingLoad((double) units * 3.3 + 8.0, (double) units * 2.81 + 29.4, (double) units * 1.77 + 28.1);
        score += (long) deiceFluidLitresCharterCrewPairingLoadRes;
        boolean isEligibleCharterCrewPairingRes = VTSCharterCrewPairing.isEligibleCharterCrewPairing(units * 5L + 7L, units * 7L + 32L, units * 7L + 11L);
        if (isEligibleCharterCrewPairingRes) score += 1L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterCrewPairingUpgradeRes = VTSCharterCrewPairingMapper.summaryCharterCrewPairingUpgrade(units * 7L + 40L, (double) units * 0.78 + 27.6);
        notes = notes + ("," + summaryCharterCrewPairingUpgradeRes);
        String vetCharterCrewPairingBlockNotesRes = VTSCharterCrewPairingValidator.vetCharterCrewPairingBlockNotes(164L, 12.9);
        notes = notes + (";" + vetCharterCrewPairingBlockNotesRes);
        long ageCharterCrewPairingRes = VTSCharterCrewPairing.ageCharterCrewPairing(2929L, 1118L);
        score += ageCharterCrewPairingRes;
        List<Long> spreadCharterCrewPairingRes = VTSCharterCrewPairing.spreadCharterCrewPairing(1972L, new ArrayList<>(List.of(71L, 82L, 14L, 37L, 68L)));
        score += spreadCharterCrewPairingRes.size();
        String judgeCharterCrewPairingCabinRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingCabin(1695L, 750L, 384L);
        notes = notes + ("|" + judgeCharterCrewPairingCabinRes);
        String classifyCharterCrewPairingLoadRes = VTSCharterCrewPairing.classifyCharterCrewPairingLoad((double) units * 0.55 + 23.8, (double) units * 1.51 + 8.8, (double) units * 3.15 + 17.2);
        notes = notes + ("|" + classifyCharterCrewPairingLoadRes);
        long longestStreakCharterCrewPairingFareRes = VTSCharterCrewPairingJob.longestStreakCharterCrewPairingFare(new ArrayList<>(List.of(20L, 28L, 46L, 7L)), 737L);
        score += longestStreakCharterCrewPairingFareRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterCrewPairingMileageScoreRes = VTSCharterCrewPairingPolicy.decideCharterCrewPairingMileageScore(2833L, 2658L, 2760L);
        notes = notes + (";" + decideCharterCrewPairingMileageScoreRes);
        String checkpointCharterCrewPairingSectorRes = VTSCharterCrewPairingAuditHook.checkpointCharterCrewPairingSector("desk", 2734L);
        notes = notes + ("/" + checkpointCharterCrewPairingSectorRes);
        boolean isDueCharterCrewPairingCouponRes = VTSCharterCrewPairingSchedule.isDueCharterCrewPairingCoupon(units * 9L + 37L, units * 3L + 39L, units * 5L + 35L);
        if (isDueCharterCrewPairingCouponRes) score += 7L;
        long steadyBandCharterCrewPairingRes = VTSCharterCrewPairing.steadyBandCharterCrewPairing(1866L, 1236L);
        score += steadyBandCharterCrewPairingRes;
        long reconcileCharterCrewPairingRes = VTSCharterCrewPairing.reconcileCharterCrewPairing(new ArrayList<>(List.of(units * 6L + 38L, units * 9L + 40L, units * 5L + 23L)), new ArrayList<>(List.of(units * 9L + 17L, units * 4L + 15L, units * 8L + 31L, units * 5L + 15L)), units * 6L + 2L);
        score += reconcileCharterCrewPairingRes;
        String stampCharterCrewPairingTowRes = VTSCharterCrewPairingAuditHook.stampCharterCrewPairingTow("agent", "desk", 2466L, 852L);
        notes = notes + (";" + stampCharterCrewPairingTowRes);
        String judgeCharterCrewPairingHoldLadderRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingHoldLadder(438L, 1582L);
        notes = notes + ("," + judgeCharterCrewPairingHoldLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterCrewPairingApronMaskRes = VTSCharterCrewPairingValidator.checkCharterCrewPairingApronMask(53.6, 1541L);
        score += checkCharterCrewPairingApronMaskRes;
        long handleCharterCrewPairingMileageWeightRes = VTSCharterCrewPairingHandler.handleCharterCrewPairingMileageWeight("unknown", units * 6L + 25L, units * 3L + 7L);
        score += handleCharterCrewPairingMileageWeightRes;
        long excessCharterCrewPairingWeatherRes = VTSCharterCrewPairingJob.excessCharterCrewPairingWeather(new ArrayList<>(List.of(units * 6L + 7L, units * 8L + 23L, units * 2L + 12L)), units * 7L + 11L);
        score += excessCharterCrewPairingWeatherRes;
        long reactCharterCrewPairingHoldWeightRes = VTSCharterCrewPairingHandler.reactCharterCrewPairingHoldWeight("radar", 1846L, 2765L);
        score += reactCharterCrewPairingHoldWeightRes;
        String encodeCharterCrewPairingRampRes = VTSCharterCrewPairingAdapter.encodeCharterCrewPairingRamp(units * 1L + 25L);
        notes = notes + ("," + encodeCharterCrewPairingRampRes);
        long inspectCharterCrewPairingRadarMaskRes = VTSCharterCrewPairingValidator.inspectCharterCrewPairingRadarMask((double) units * 3.16 + 14.4, units * 6L + 17L);
        score += inspectCharterCrewPairingRadarMaskRes;
        double deiceFluidLitresCharterCrewPairingHangarRes = VTSCharterCrewPairingCalc.deiceFluidLitresCharterCrewPairingHangar((double) units * 1.38 + 19.2, (double) units * 2.01 + 23.0, (double) units * 2.89 + 11.0);
        score += (long) deiceFluidLitresCharterCrewPairingHangarRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCharterCrewPairingRes = VTSCharterCrewPairing.slotForCharterCrewPairing(392L, 0L);
        notes = notes + (";" + slotForCharterCrewPairingRes);
        double reserveFuelKgCharterCrewPairingHangarRes = VTSCharterCrewPairingCalc.reserveFuelKgCharterCrewPairingHangar((double) units * 2.96 + 22.3, (double) units * 1.46 + 6.6, (double) units * 0.63 + 9.5);
        score += (long) reserveFuelKgCharterCrewPairingHangarRes;
        long excessCharterCrewPairingWeatherKioskRes = VTSCharterCrewPairingJob.excessCharterCrewPairingWeatherKiosk(new ArrayList<>(List.of(units * 6L + 29L, units * 1L + 30L, units * 4L + 2L, units * 4L + 27L, units * 5L + 28L)), units * 8L + 3L);
        score += excessCharterCrewPairingWeatherKioskRes;
        String judgeCharterCrewPairingDeiceTreeRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingDeiceTree(units * 3L + 28L, units * 9L + 25L, units * 1L + 6L);
        notes = notes + ("," + judgeCharterCrewPairingDeiceTreeRes);
        long decodeCharterCrewPairingApronDispatchRes = VTSCharterCrewPairingAdapter.decodeCharterCrewPairingApronDispatch("HOLD");
        score += decodeCharterCrewPairingApronDispatchRes;
        long decodeCharterCrewPairingManifestRes = VTSCharterCrewPairingAdapter.decodeCharterCrewPairingManifest("MILEAGE");
        score += decodeCharterCrewPairingManifestRes;
        long reactCharterCrewPairingLoungeWeightRes = VTSCharterCrewPairingHandler.reactCharterCrewPairingLoungeWeight("assign", 2165L, 2220L);
        score += reactCharterCrewPairingLoungeWeightRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterCrewPairingBlockRes = VTSCharterCrewPairingMapper.digestCharterCrewPairingBlock("", (double) units * 0.9 + 10.1, units * 4L + 1L);
        notes = notes + ("|" + digestCharterCrewPairingBlockRes);
        long routeApprovalCharterCrewPairingRes = VTSCharterCrewPairing.routeApprovalCharterCrewPairing(units * 4L + 4L, units * 2L + 30L);
        score += routeApprovalCharterCrewPairingRes;
        boolean checkCharterCrewPairingDispatchOkRes = VTSCharterCrewPairingValidator.checkCharterCrewPairingDispatchOk((double) units * 2.01 + 3.7, units * 3L + 6L);
        if (checkCharterCrewPairingDispatchOkRes) score += 9L;
        long validateCharterCrewPairingPushbackMaskRes = VTSCharterCrewPairingValidator.validateCharterCrewPairingPushbackMask(38.6, 2483L);
        score += validateCharterCrewPairingPushbackMaskRes;
        long receiveCharterCrewPairingManifestAmountRes = VTSCharterCrewPairingHandler.receiveCharterCrewPairingManifestAmount("complete", units * 8L + 5L, units * 2L + 6L);
        score += receiveCharterCrewPairingManifestAmountRes;
        long decodeCharterCrewPairingTaxiRes = VTSCharterCrewPairingAdapter.decodeCharterCrewPairingTaxi("REROUTE");
        score += decodeCharterCrewPairingTaxiRes;
        String vetCharterCrewPairingKioskVerdictRes = VTSCharterCrewPairingValidator.vetCharterCrewPairingKioskVerdict((double) units * 1.59 + 12.7, units * 9L + 21L);
        notes = notes + ("/" + vetCharterCrewPairingKioskVerdictRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterCrewPairingAgingRes = VTSCharterCrewPairing.weighCharterCrewPairingAging(1288L, 2982L);
        score += weighCharterCrewPairingAgingRes;
        boolean isDueCharterCrewPairingManifestRes = VTSCharterCrewPairingSchedule.isDueCharterCrewPairingManifest(1244L, 468L, 1933L);
        if (isDueCharterCrewPairingManifestRes) score += 5L;
        String gradeCharterCrewPairingBlockScoreRes = VTSCharterCrewPairingPolicy.gradeCharterCrewPairingBlockScore(77L, 1731L, 2672L);
        notes = notes + (";" + gradeCharterCrewPairingBlockScoreRes);
        long bestOfferCharterCrewPairingRes = VTSCharterCrewPairing.bestOfferCharterCrewPairing(1717L, 1449L, true);
        score += bestOfferCharterCrewPairingRes;
        String decideCharterCrewPairingBeltTreeRes = VTSCharterCrewPairingPolicy.decideCharterCrewPairingBeltTree(2205L, 1066L, 2547L);
        notes = notes + ("," + decideCharterCrewPairingBeltTreeRes);
        String encodeCharterCrewPairingTailRes = VTSCharterCrewPairingAdapter.encodeCharterCrewPairingTail(units * 3L + 8L);
        notes = notes + ("|" + encodeCharterCrewPairingTailRes);
        String digestCharterCrewPairingFuelRes = VTSCharterCrewPairingMapper.digestCharterCrewPairingFuel((double) units * 3.2 + 26.9, "");
        notes = notes + ("|" + digestCharterCrewPairingFuelRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterCrewPairingPaxRes = VTSCharterCrewPairingJob.runningBalanceCharterCrewPairingPax(new ArrayList<>(List.of(71L, 49L, 42L, 73L, 7L)), 2601L);
        score += runningBalanceCharterCrewPairingPaxRes;
        boolean checkCharterCrewPairingTailRes = VTSCharterCrewPairingValidator.checkCharterCrewPairingTail(12.8, 795L);
        if (checkCharterCrewPairingTailRes) score += 5L;
        long roundedPriceCharterCrewPairingRes = VTSCharterCrewPairing.roundedPriceCharterCrewPairing(2165L, 1020L, false);
        score += roundedPriceCharterCrewPairingRes;
        long handleCharterCrewPairingCargoAmountRes = VTSCharterCrewPairingHandler.handleCharterCrewPairingCargoAmount("unknown", 2404L, 2063L);
        score += handleCharterCrewPairingCargoAmountRes;
        String windowNowCharterCrewPairingBlockRes = VTSCharterCrewPairingSchedule.windowNowCharterCrewPairingBlock(units * 7L + 20L, units * 6L + 4L);
        notes = notes + ("," + windowNowCharterCrewPairingBlockRes);
        long nextOpenDayCharterCrewPairingMealRes = VTSCharterCrewPairingSchedule.nextOpenDayCharterCrewPairingMeal(2472L, new ArrayList<>(List.of(31L, 16L, 69L, 84L)));
        score += nextOpenDayCharterCrewPairingMealRes;
        String reactCharterCrewPairingTaxiStrictRes = VTSCharterCrewPairingHandler.reactCharterCrewPairingTaxiStrict("dispatch", 2588L, 32L);
        notes = notes + (";" + reactCharterCrewPairingTaxiStrictRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCharterCrewPairingLoungeVerdictRes = VTSCharterCrewPairingValidator.inspectCharterCrewPairingLoungeVerdict(2173L, 44.0);
        notes = notes + ("/" + inspectCharterCrewPairingLoungeVerdictRes);
        String judgeCharterCrewPairingBagMemberRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingBagMember(units * 2L + 32L, units * 8L + 26L, (units % 2L) == 0L);
        notes = notes + ("/" + judgeCharterCrewPairingBagMemberRes);
        String judgeCharterCrewPairingUpgradeTreeRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingUpgradeTree(2081L, 1478L, 1747L);
        notes = notes + (";" + judgeCharterCrewPairingUpgradeTreeRes);
        String viewCharterCrewPairingCrewRes = VTSCharterCrewPairingMapper.viewCharterCrewPairingCrew("A1", (double) units * 3.47 + 5.5, units * 5L + 14L);
        notes = notes + (";" + viewCharterCrewPairingCrewRes);
        long vetCharterCrewPairingUpliftErrorsRes = VTSCharterCrewPairingValidator.vetCharterCrewPairingUpliftErrors(units * 6L + 5L, units * 8L + 33L);
        score += vetCharterCrewPairingUpliftErrorsRes;
        double reserveFuelKgCharterCrewPairingManifestRes = VTSCharterCrewPairingCalc.reserveFuelKgCharterCrewPairingManifest((double) units * 3.93 + 22.0, (double) units * 2.51 + 9.9, (double) units * 0.84 + 16.1);
        score += (long) reserveFuelKgCharterCrewPairingManifestRes;
        long validateCharterCrewPairingPushbackErrorsRes = VTSCharterCrewPairingValidator.validateCharterCrewPairingPushbackErrors(units * 5L + 37L, (double) units * 0.77 + 26.3);
        score += validateCharterCrewPairingPushbackErrorsRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterCrewPairingRes = VTSCharterCrewPairing.overflowCostCharterCrewPairing(2919L, 634L);
        score += overflowCostCharterCrewPairingRes;
        long trimmedAverageCharterCrewPairingRes = VTSCharterCrewPairing.trimmedAverageCharterCrewPairing(new ArrayList<>(List.of(78L, 50L, 26L, 27L)), new ArrayList<>(List.of(51L, 60L, 65L)));
        score += trimmedAverageCharterCrewPairingRes;
        String gradeCharterCrewPairingCrewRes = VTSCharterCrewPairingPolicy.gradeCharterCrewPairingCrew(978L, 1360L, 1926L);
        notes = notes + (";" + gradeCharterCrewPairingCrewRes);
        long absorbCharterCrewPairingKioskAmountRes = VTSCharterCrewPairingHandler.absorbCharterCrewPairingKioskAmount("assign", 2941L, 1765L);
        score += absorbCharterCrewPairingKioskAmountRes;
        long quoteCharterCrewPairingCrewWeightRes = VTSCharterCrewPairing.quoteCharterCrewPairingCrewWeight(2529L);
        score += quoteCharterCrewPairingCrewWeightRes;
        long spreadOfCharterCrewPairingHoldRes = VTSCharterCrewPairingJob.spreadOfCharterCrewPairingHold(new ArrayList<>(List.of(units * 2L + 12L, units * 1L + 24L, units * 7L + 9L, units * 7L + 21L, units * 3L + 19L)));
        score += spreadOfCharterCrewPairingHoldRes;
        String digestCharterCrewPairingDispatchRes = VTSCharterCrewPairingMapper.digestCharterCrewPairingDispatch(units * 8L + 9L, "B2", (double) units * 1.63 + 24.2);
        notes = notes + ("|" + digestCharterCrewPairingDispatchRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForCharterCrewPairingRes = VTSCharterCrewPairing.windowForCharterCrewPairing(553L, 3L);
        notes = notes + ("," + windowForCharterCrewPairingRes);
        long missedRunsCharterCrewPairingManifestRes = VTSCharterCrewPairingSchedule.missedRunsCharterCrewPairingManifest(units * 1L + 25L, units * 2L + 1L);
        score += missedRunsCharterCrewPairingManifestRes;
        long respondCharterCrewPairingDispatchAmountRes = VTSCharterCrewPairingHandler.respondCharterCrewPairingDispatchAmount("unknown", 2660L, 1241L);
        score += respondCharterCrewPairingDispatchAmountRes;
        String stampCharterCrewPairingUpgradeRes = VTSCharterCrewPairingAuditHook.stampCharterCrewPairingUpgrade(caseId + "-b", caseId + "-b", units * 9L + 40L, units * 4L + 14L);
        notes = notes + ("," + stampCharterCrewPairingUpgradeRes);
        List<Long> tallyBandsCharterCrewPairingHoldRes = VTSCharterCrewPairingJob.tallyBandsCharterCrewPairingHold(new ArrayList<>(List.of(units * 3L + 34L, units * 2L + 24L, units * 2L + 36L)));
        score += tallyBandsCharterCrewPairingHoldRes.size();
        boolean receiveCharterCrewPairingFareAcceptsRes = VTSCharterCrewPairingHandler.receiveCharterCrewPairingFareAccepts("slotting", units * 8L + 31L, units * 2L + 27L);
        if (receiveCharterCrewPairingFareAcceptsRes) score += 4L;
        List<Long> allocateCharterCrewPairingRes = VTSCharterCrewPairing.allocateCharterCrewPairing(2214L, new ArrayList<>(List.of(75L, 34L, 19L)));
        score += allocateCharterCrewPairingRes.size();
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCharterCrewPairingRes = VTSCharterCrewPairing.rankCharterCrewPairing(2860L, 1111L, 2150L, false);
        score += rankCharterCrewPairingRes;
        long fairShareCharterCrewPairingRes = VTSCharterCrewPairing.fairShareCharterCrewPairing(units * 5L + 19L, units * 5L + 37L);
        score += fairShareCharterCrewPairingRes;
        boolean isDueCharterCrewPairingHoldRes = VTSCharterCrewPairingSchedule.isDueCharterCrewPairingHold(units * 6L + 35L, units * 1L + 23L, units * 9L + 31L);
        if (isDueCharterCrewPairingHoldRes) score += 1L;
        double yieldPerMileCharterCrewPairingSlottingRes = VTSCharterCrewPairingCalc.yieldPerMileCharterCrewPairingSlotting((double) units * 2.6 + 27.6, (double) units * 2.42 + 7.7);
        score += (long) yieldPerMileCharterCrewPairingSlottingRes;
        long bandIndexCharterCrewPairingRes = VTSCharterCrewPairing.bandIndexCharterCrewPairing(units * 2L + 11L, new ArrayList<>(List.of(units * 7L + 38L, units * 6L + 26L, units * 6L + 8L, units * 2L + 34L)));
        score += bandIndexCharterCrewPairingRes;
        String checkpointCharterCrewPairingDeiceRes = VTSCharterCrewPairingAuditHook.checkpointCharterCrewPairingDeice("agent", 2483L);
        notes = notes + ("|" + checkpointCharterCrewPairingDeiceRes);
        double takeoffMassKgCharterCrewPairingRerouteRes = VTSCharterCrewPairingCalc.takeoffMassKgCharterCrewPairingReroute((double) units * 3.23 + 26.1, (double) units * 2.24 + 28.8, (double) units * 0.67 + 29.8, (double) units * 2.56 + 23.2);
        score += (long) takeoffMassKgCharterCrewPairingRerouteRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterCrewPairingPaxRes = VTSCharterCrewPairingCalc.delayCompensationCharterCrewPairingPax((double) units * 2.93 + 8.4, (double) units * 2.54 + 18.5, (double) units * 3.59 + 28.2, (double) units * 1.91 + 11.8, (double) units * 2.45 + 11.1);
        score += (long) delayCompensationCharterCrewPairingPaxRes;
        long spreadOfCharterCrewPairingBeltRes = VTSCharterCrewPairingJob.spreadOfCharterCrewPairingBelt(new ArrayList<>(List.of(units * 8L + 26L, units * 7L + 19L, units * 4L + 30L, units * 8L + 18L)));
        score += spreadOfCharterCrewPairingBeltRes;
        double reserveFuelKgCharterCrewPairingFuelRes = VTSCharterCrewPairingCalc.reserveFuelKgCharterCrewPairingFuel((double) units * 1.71 + 1.0, (double) units * 0.89 + 14.5, (double) units * 1.92 + 20.5);
        score += (long) reserveFuelKgCharterCrewPairingFuelRes;
        String decideCharterCrewPairingGateMemberRes = VTSCharterCrewPairingPolicy.decideCharterCrewPairingGateMember(units * 9L + 27L, units * 9L + 17L, (units % 2L) == 0L);
        notes = notes + ("," + decideCharterCrewPairingGateMemberRes);
        long windowCharterCrewPairingMeanRes = VTSCharterCrewPairing.windowCharterCrewPairingMean(new ArrayList<>(List.of(25L, 35L, 57L, 6L)), 1943L);
        score += windowCharterCrewPairingMeanRes;
        long interpolateCharterCrewPairingRes = VTSCharterCrewPairing.interpolateCharterCrewPairing(units * 3L + 36L);
        score += interpolateCharterCrewPairingRes;
        boolean inspectCharterCrewPairingTailRes = VTSCharterCrewPairingValidator.inspectCharterCrewPairingTail(112.3, 2592L);
        if (inspectCharterCrewPairingTailRes) score += 3L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterCrewPairingLoadOkRes = VTSCharterCrewPairingValidator.vetCharterCrewPairingLoadOk(units * 6L + 1L, (double) units * 2.67 + 28.8);
        if (vetCharterCrewPairingLoadOkRes) score += 6L;
        String negotiateCharterCrewPairingDispatchRes = VTSCharterCrewPairingAdapter.negotiateCharterCrewPairingDispatch(729L, "STAND");
        notes = notes + (";" + negotiateCharterCrewPairingDispatchRes);
        long missedRunsCharterCrewPairingConnectRes = VTSCharterCrewPairingSchedule.missedRunsCharterCrewPairingConnect(1090L, 1492L);
        score += missedRunsCharterCrewPairingConnectRes;
        double bagExcessFeeCharterCrewPairingSlotRes = VTSCharterCrewPairingCalc.bagExcessFeeCharterCrewPairingSlot((double) units * 2.92 + 17.4, (double) units * 0.97 + 14.0, (double) units * 3.56 + 17.2, (double) units * 0.87 + 28.7);
        score += (long) bagExcessFeeCharterCrewPairingSlotRes;
        String routeCharterCrewPairingDispatchTreeRes = VTSCharterCrewPairingPolicy.routeCharterCrewPairingDispatchTree(2620L, 2410L, 1612L);
        notes = notes + (";" + routeCharterCrewPairingDispatchTreeRes);
        long runningBalanceCharterCrewPairingBagRes = VTSCharterCrewPairingJob.runningBalanceCharterCrewPairingBag(new ArrayList<>(List.of(13L, 61L, 56L)), 1165L);
        score += runningBalanceCharterCrewPairingBagRes;
        long nearestCharterCrewPairingPointRes = VTSCharterCrewPairing.nearestCharterCrewPairingPoint(2576L, new ArrayList<>(List.of(42L, 48L, 11L, 43L)));
        score += nearestCharterCrewPairingPointRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterCrewPairingUpliftRes = VTSCharterCrewPairingJob.spreadOfCharterCrewPairingUplift(new ArrayList<>(List.of(units * 3L + 4L, units * 4L + 18L, units * 5L + 6L)));
        score += spreadOfCharterCrewPairingUpliftRes;
        List<Long> chunkByLoadCharterCrewPairingCabinRes = VTSCharterCrewPairingJob.chunkByLoadCharterCrewPairingCabin(new ArrayList<>(List.of(units * 1L + 1L, units * 8L + 3L, units * 8L + 28L, units * 5L + 37L, units * 5L + 5L)), units * 9L + 22L);
        score += chunkByLoadCharterCrewPairingCabinRes.size();
        String encodeCharterCrewPairingWeatherRes = VTSCharterCrewPairingAdapter.encodeCharterCrewPairingWeather(587L);
        notes = notes + ("," + encodeCharterCrewPairingWeatherRes);
        String labelCharterCrewPairingPalletRes = VTSCharterCrewPairingMapper.labelCharterCrewPairingPallet("B2", units * 9L + 26L, (double) units * 2.57 + 16.9);
        notes = notes + ("|" + labelCharterCrewPairingPalletRes);
        long nextRunCharterCrewPairingSlotRes = VTSCharterCrewPairingSchedule.nextRunCharterCrewPairingSlot(173L);
        score += nextRunCharterCrewPairingSlotRes;
        long nextRunCharterCrewPairingCrewRes = VTSCharterCrewPairingSchedule.nextRunCharterCrewPairingCrew(1384L);
        score += nextRunCharterCrewPairingCrewRes;
        String trailCharterCrewPairingMileageRes = VTSCharterCrewPairingAuditHook.trailCharterCrewPairingMileage(caseId + "-d", caseId + "-d", units * 7L + 3L, units * 5L + 6L);
        notes = notes + (";" + trailCharterCrewPairingMileageRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterCrewPairing review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterCrewPairingDispatchTreeRes = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingDispatchTree(648L, 994L, 1398L);
        notes = notes + (";" + judgeCharterCrewPairingDispatchTreeRes);
        long collapseRepeatsCharterCrewPairingFareRes = VTSCharterCrewPairingJob.collapseRepeatsCharterCrewPairingFare(new ArrayList<>(List.of(units * 2L + 40L, units * 5L + 36L, units * 4L + 3L, units * 4L + 35L)));
        score += collapseRepeatsCharterCrewPairingFareRes;
        List<Long> chunkByLoadCharterCrewPairingGalleyRes = VTSCharterCrewPairingJob.chunkByLoadCharterCrewPairingGalley(new ArrayList<>(List.of(49L, 42L, 44L, 88L, 76L)), 1908L);
        score += chunkByLoadCharterCrewPairingGalleyRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterCrewPairing(String caseId, long units) {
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
