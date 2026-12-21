package com.vantersea.turnaroundcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterGroundVehicle: runs every rule and layer of the entity in steps. */
public final class VTSCharterGroundVehicleReview {
    private VTSCharterGroundVehicleReview() {}

    // CharterGroundVehicle review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedCharterGroundVehicleBalanceRes = VTSCharterGroundVehicle.decayedCharterGroundVehicleBalance(643L, 2939L);
        score += decayedCharterGroundVehicleBalanceRes;
        long countSwitchesCharterGroundVehicleRes = VTSCharterGroundVehicle.countSwitchesCharterGroundVehicle(new ArrayList<>(List.of(12L, 67L, 83L, 15L)));
        score += countSwitchesCharterGroundVehicleRes;
        String negotiateCharterGroundVehicleStandRes = VTSCharterGroundVehicleAdapter.negotiateCharterGroundVehicleStand(149L, "GALLEY");
        notes = notes + ("," + negotiateCharterGroundVehicleStandRes);
        String judgeCharterGroundVehicleApronScoreRes = VTSCharterGroundVehiclePolicy.judgeCharterGroundVehicleApronScore(1499L, 240L, 104L);
        notes = notes + (";" + judgeCharterGroundVehicleApronScoreRes);
        List<Long> spreadCharterGroundVehicleRes = VTSCharterGroundVehicle.spreadCharterGroundVehicle(2852L, new ArrayList<>(List.of(39L, 15L, 23L)));
        score += spreadCharterGroundVehicleRes.size();
        long sampledSumCharterGroundVehicleMealRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleMeal(new ArrayList<>(List.of(units * 1L + 39L, units * 8L + 1L, units * 1L + 30L)));
        score += sampledSumCharterGroundVehicleMealRes;
        long spreadOfCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleJob.spreadOfCharterGroundVehicleTaxi(new ArrayList<>(List.of(units * 8L + 19L, units * 9L + 7L, units * 7L + 34L, units * 3L + 8L)));
        score += spreadOfCharterGroundVehicleTaxiRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCharterGroundVehicleStandAcceptsRes = VTSCharterGroundVehicleHandler.respondCharterGroundVehicleStandAccepts("unknown", units * 5L + 6L, units * 1L + 36L);
        if (respondCharterGroundVehicleStandAcceptsRes) score += 8L;
        boolean vetCharterGroundVehicleWeatherRes = VTSCharterGroundVehicleValidator.vetCharterGroundVehicleWeather(19L, 2355L);
        if (vetCharterGroundVehicleWeatherRes) score += 1L;
        long roundedPriceCharterGroundVehicleRes = VTSCharterGroundVehicle.roundedPriceCharterGroundVehicle(1895L, 2474L, true);
        score += roundedPriceCharterGroundVehicleRes;
        long parityCharterGroundVehicleRes = VTSCharterGroundVehicle.parityCharterGroundVehicle(units * 7L + 10L);
        score += parityCharterGroundVehicleRes;
        long spreadOfCharterGroundVehicleCouponRes = VTSCharterGroundVehicleJob.spreadOfCharterGroundVehicleCoupon(new ArrayList<>(List.of(units * 4L + 26L, units * 3L + 25L, units * 6L + 33L, units * 5L + 20L)));
        score += spreadOfCharterGroundVehicleCouponRes;
        boolean inspectCharterGroundVehicleSlotRes = VTSCharterGroundVehicleValidator.inspectCharterGroundVehicleSlot(87L, 1905L);
        if (inspectCharterGroundVehicleSlotRes) score += 9L;
        String encodeCharterGroundVehiclePaxRes = VTSCharterGroundVehicleAdapter.encodeCharterGroundVehiclePax(1702L);
        notes = notes + ("/" + encodeCharterGroundVehiclePaxRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterGroundVehicleStandTailRes = VTSCharterGroundVehicleAdapter.negotiateCharterGroundVehicleStandTail(2537L, "DEICE");
        notes = notes + ("/" + negotiateCharterGroundVehicleStandTailRes);
        String summaryCharterGroundVehicleCargoRes = VTSCharterGroundVehicleMapper.summaryCharterGroundVehicleCargo(units * 4L + 16L, "B2");
        notes = notes + ("|" + summaryCharterGroundVehicleCargoRes);
        String decideCharterGroundVehicleTailRes = VTSCharterGroundVehiclePolicy.decideCharterGroundVehicleTail(1143L, 2113L, 618L);
        notes = notes + ("/" + decideCharterGroundVehicleTailRes);
        String gradeCharterGroundVehicleUpliftTreeRes = VTSCharterGroundVehiclePolicy.gradeCharterGroundVehicleUpliftTree(2803L, 1840L, 1566L);
        notes = notes + (";" + gradeCharterGroundVehicleUpliftTreeRes);
        long sampledSumCharterGroundVehicleBoardingRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleBoarding(new ArrayList<>(List.of(units * 5L + 11L, units * 7L + 30L, units * 9L + 30L)));
        score += sampledSumCharterGroundVehicleBoardingRes;
        long missedRunsCharterGroundVehicleCrewRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleCrew(1671L, 882L);
        score += missedRunsCharterGroundVehicleCrewRes;
        String viewCharterGroundVehicleRampRes = VTSCharterGroundVehicleMapper.viewCharterGroundVehicleRamp(units * 8L + 23L, units * 4L + 7L, "A1");
        notes = notes + ("," + viewCharterGroundVehicleRampRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterGroundVehicleTaxiMaskRes = VTSCharterGroundVehicleValidator.screenCharterGroundVehicleTaxiMask(2595L, 154L);
        score += screenCharterGroundVehicleTaxiMaskRes;
        double delayCompensationCharterGroundVehicleCrewRes = VTSCharterGroundVehicleCalc.delayCompensationCharterGroundVehicleCrew((double) units * 1.48 + 27.6, (double) units * 3.28 + 26.4, (double) units * 3.66 + 2.2, (double) units * 1.39 + 29.2, (double) units * 3.62 + 21.5);
        score += (long) delayCompensationCharterGroundVehicleCrewRes;
        String classifyCharterGroundVehicleFareRes = VTSCharterGroundVehiclePolicy.classifyCharterGroundVehicleFare(1871L, 2887L, 838L);
        notes = notes + (";" + classifyCharterGroundVehicleFareRes);
        long interpolateCharterGroundVehicleRes = VTSCharterGroundVehicle.interpolateCharterGroundVehicle(units * 1L + 6L);
        score += interpolateCharterGroundVehicleRes;
        String vetCharterGroundVehicleLoadVerdictRes = VTSCharterGroundVehicleValidator.vetCharterGroundVehicleLoadVerdict(units * 4L + 31L, units * 6L + 33L);
        notes = notes + (";" + vetCharterGroundVehicleLoadVerdictRes);
        long averageCharterGroundVehicleWeightedRes = VTSCharterGroundVehicle.averageCharterGroundVehicleWeighted(new ArrayList<>(List.of(33L, 36L, 12L, 59L)), new ArrayList<>(List.of(42L, 65L, 81L, 75L)));
        score += averageCharterGroundVehicleWeightedRes;
        String trailCharterGroundVehicleApronRes = VTSCharterGroundVehicleAuditHook.trailCharterGroundVehicleApron(caseId + "-a", caseId + "-a", units * 1L + 19L, units * 9L + 20L);
        notes = notes + ("/" + trailCharterGroundVehicleApronRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterGroundVehicleSectorMemberRes = VTSCharterGroundVehiclePolicy.routeCharterGroundVehicleSectorMember(units * 4L + 25L, units * 8L + 38L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCharterGroundVehicleSectorMemberRes);
        List<Long> apportionCharterGroundVehicleLinesRes = VTSCharterGroundVehicle.apportionCharterGroundVehicleLines(661L, new ArrayList<>(List.of(75L, 50L, 82L)));
        score += apportionCharterGroundVehicleLinesRes.size();
        String exportCharterGroundVehicleConnectRes = VTSCharterGroundVehicleMapper.exportCharterGroundVehicleConnect(units * 5L + 12L, "B2", units * 7L + 32L);
        notes = notes + ("," + exportCharterGroundVehicleConnectRes);
        boolean receiveCharterGroundVehicleDispatchAcceptsRes = VTSCharterGroundVehicleHandler.receiveCharterGroundVehicleDispatchAccepts("hold", 1748L, 2022L);
        if (receiveCharterGroundVehicleDispatchAcceptsRes) score += 9L;
        long ladderCharterGroundVehicleChargeRes = VTSCharterGroundVehicle.ladderCharterGroundVehicleCharge(units * 8L + 28L, units * 6L + 16L);
        score += ladderCharterGroundVehicleChargeRes;
        long runningBalanceCharterGroundVehicleBagRes = VTSCharterGroundVehicleJob.runningBalanceCharterGroundVehicleBag(new ArrayList<>(List.of(56L, 57L, 86L, 90L)), 1370L);
        score += runningBalanceCharterGroundVehicleBagRes;
        List<Long> tallyBandsCharterGroundVehicleHoldRes = VTSCharterGroundVehicleJob.tallyBandsCharterGroundVehicleHold(new ArrayList<>(List.of(units * 1L + 9L, units * 7L + 4L, units * 1L + 13L)));
        score += tallyBandsCharterGroundVehicleHoldRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterGroundVehiclePalletRes = VTSCharterGroundVehicleCalc.takeoffMassKgCharterGroundVehiclePallet((double) units * 3.87 + 26.6, (double) units * 2.01 + 20.2, (double) units * 2.69 + 14.3, (double) units * 0.77 + 23.3);
        score += (long) takeoffMassKgCharterGroundVehiclePalletRes;
        String viewCharterGroundVehicleCabinRes = VTSCharterGroundVehicleMapper.viewCharterGroundVehicleCabin(units * 8L + 35L, "B2");
        notes = notes + ("/" + viewCharterGroundVehicleCabinRes);
        long collapseRepeatsCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleJob.collapseRepeatsCharterGroundVehicleTaxi(new ArrayList<>(List.of(units * 3L + 27L, units * 6L + 14L, units * 8L + 9L)));
        score += collapseRepeatsCharterGroundVehicleTaxiRes;
        long missedRunsCharterGroundVehicleMealRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleMeal(491L, 2550L);
        score += missedRunsCharterGroundVehicleMealRes;
        long envelopeSumCharterGroundVehicleGateRes = VTSCharterGroundVehicleAdapter.envelopeSumCharterGroundVehicleGate(new ArrayList<>(List.of(20L, 49L, 22L, 30L, 23L)));
        score += envelopeSumCharterGroundVehicleGateRes;
        double loadFactorPctCharterGroundVehicleGateRes = VTSCharterGroundVehicleCalc.loadFactorPctCharterGroundVehicleGate((double) units * 2.44 + 18.7, (double) units * 1.92 + 9.5);
        score += (long) loadFactorPctCharterGroundVehicleGateRes;
        long absorbCharterGroundVehicleSlottingAmountRes = VTSCharterGroundVehicleHandler.absorbCharterGroundVehicleSlottingAmount("release", units * 1L + 13L, units * 6L + 28L);
        score += absorbCharterGroundVehicleSlottingAmountRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleAdapter.wrapCharterGroundVehicleTaxi("??", units * 3L + 31L);
        notes = notes + ("," + wrapCharterGroundVehicleTaxiRes);
        double yieldPerMileCharterGroundVehicleLoadRes = VTSCharterGroundVehicleCalc.yieldPerMileCharterGroundVehicleLoad((double) units * 2.49 + 10.2, (double) units * 3.51 + 3.4);
        score += (long) yieldPerMileCharterGroundVehicleLoadRes;
        long collapseRepeatsCharterGroundVehicleConnectRes = VTSCharterGroundVehicleJob.collapseRepeatsCharterGroundVehicleConnect(new ArrayList<>(List.of(units * 5L + 37L, units * 1L + 11L, units * 4L + 13L)));
        score += collapseRepeatsCharterGroundVehicleConnectRes;
        long absorbCharterGroundVehiclePushbackWeightRes = VTSCharterGroundVehicleHandler.absorbCharterGroundVehiclePushbackWeight("release", 2170L, 2895L);
        score += absorbCharterGroundVehiclePushbackWeightRes;
        long stepsPassedCharterGroundVehicleRes = VTSCharterGroundVehicle.stepsPassedCharterGroundVehicle(1718L, new ArrayList<>(List.of(85L, 9L, 21L)));
        score += stepsPassedCharterGroundVehicleRes;
        double loadFactorPctCharterGroundVehiclePaxRes = VTSCharterGroundVehicleCalc.loadFactorPctCharterGroundVehiclePax((double) units * 3.78 + 28.5, (double) units * 2.63 + 8.0);
        score += (long) loadFactorPctCharterGroundVehiclePaxRes;
        String checkpointCharterGroundVehicleUpliftRes = VTSCharterGroundVehicleAuditHook.checkpointCharterGroundVehicleUplift("desk", 1871L);
        notes = notes + (";" + checkpointCharterGroundVehicleUpliftRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterGroundVehicleTaxiWeightRes = VTSCharterGroundVehicleHandler.receiveCharterGroundVehicleTaxiWeight("unknown", units * 2L + 9L, units * 5L + 15L);
        score += receiveCharterGroundVehicleTaxiWeightRes;
        double delayCompensationCharterGroundVehicleRadarRes = VTSCharterGroundVehicleCalc.delayCompensationCharterGroundVehicleRadar((double) units * 2.59 + 16.9, (double) units * 1.13 + 24.3, (double) units * 3.82 + 27.9, (double) units * 1.41 + 27.7, (double) units * 2.52 + 23.8);
        score += (long) delayCompensationCharterGroundVehicleRadarRes;
        long longestStreakCharterGroundVehicleSlottingRes = VTSCharterGroundVehicleJob.longestStreakCharterGroundVehicleSlotting(new ArrayList<>(List.of(units * 4L + 18L, units * 9L + 19L, units * 5L + 20L, units * 3L + 34L)), units * 3L + 6L);
        score += longestStreakCharterGroundVehicleSlottingRes;
        long longestStreakCharterGroundVehicleDispatchRes = VTSCharterGroundVehicleJob.longestStreakCharterGroundVehicleDispatch(new ArrayList<>(List.of(units * 4L + 25L, units * 9L + 35L, units * 5L + 19L)), units * 8L + 6L);
        score += longestStreakCharterGroundVehicleDispatchRes;
        long smoothCharterGroundVehicleDemandRes = VTSCharterGroundVehicle.smoothCharterGroundVehicleDemand(new ArrayList<>(List.of(80L, 84L, 50L, 23L, 46L)));
        score += smoothCharterGroundVehicleDemandRes;
        long reactCharterGroundVehicleUpgradeAmountRes = VTSCharterGroundVehicleHandler.reactCharterGroundVehicleUpgradeAmount("unknown", units * 1L + 38L, units * 2L + 23L);
        score += reactCharterGroundVehicleUpgradeAmountRes;
        long spreadOfCharterGroundVehicleDispatchRes = VTSCharterGroundVehicleJob.spreadOfCharterGroundVehicleDispatch(new ArrayList<>(List.of(units * 7L + 17L, units * 6L + 21L, units * 5L + 17L)));
        score += spreadOfCharterGroundVehicleDispatchRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCharterGroundVehicleRes = VTSCharterGroundVehicle.accrueLateCharterGroundVehicle(units * 7L + 6L, units * 1L + 31L);
        score += accrueLateCharterGroundVehicleRes;
        String labelCharterGroundVehicleRerouteRes = VTSCharterGroundVehicleMapper.labelCharterGroundVehicleReroute(units * 4L + 22L, units * 4L + 7L, "");
        notes = notes + ("/" + labelCharterGroundVehicleRerouteRes);
        long spreadOfCharterGroundVehicleTowRes = VTSCharterGroundVehicleJob.spreadOfCharterGroundVehicleTow(new ArrayList<>(List.of(units * 5L + 39L, units * 5L + 40L, units * 5L + 16L)));
        score += spreadOfCharterGroundVehicleTowRes;
        String respondCharterGroundVehicleHangarRes = VTSCharterGroundVehicleHandler.respondCharterGroundVehicleHangar("assign", 2501L);
        notes = notes + ("," + respondCharterGroundVehicleHangarRes);
        List<Long> tallyBandsCharterGroundVehicleGateRes = VTSCharterGroundVehicleJob.tallyBandsCharterGroundVehicleGate(new ArrayList<>(List.of(units * 1L + 9L, units * 3L + 34L, units * 8L + 21L, units * 5L + 18L)));
        score += tallyBandsCharterGroundVehicleGateRes.size();
        double yieldPerMileCharterGroundVehicleManifestRes = VTSCharterGroundVehicleCalc.yieldPerMileCharterGroundVehicleManifest((double) units * 2.79 + 28.4, (double) units * 2.0 + 6.5);
        score += (long) yieldPerMileCharterGroundVehicleManifestRes;
        String routeCharterGroundVehicleMealScoreRes = VTSCharterGroundVehiclePolicy.routeCharterGroundVehicleMealScore(718L, 148L, 1481L);
        notes = notes + ("|" + routeCharterGroundVehicleMealScoreRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterGroundVehicleWithinRes = VTSCharterGroundVehicle.grantCharterGroundVehicleWithin(2109L, 166L, 637L);
        score += grantCharterGroundVehicleWithinRes;
        double deiceFluidLitresCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleCalc.deiceFluidLitresCharterGroundVehicleTaxi((double) units * 2.34 + 26.7, (double) units * 3.97 + 7.2, (double) units * 2.63 + 24.0);
        score += (long) deiceFluidLitresCharterGroundVehicleTaxiRes;
        String exportCharterGroundVehicleKioskRes = VTSCharterGroundVehicleMapper.exportCharterGroundVehicleKiosk(units * 9L + 7L, units * 6L + 13L, "");
        notes = notes + ("/" + exportCharterGroundVehicleKioskRes);
        String judgeCharterGroundVehicleRadarLadderRes = VTSCharterGroundVehiclePolicy.judgeCharterGroundVehicleRadarLadder(units * 5L + 39L, units * 7L + 20L);
        notes = notes + ("|" + judgeCharterGroundVehicleRadarLadderRes);
        String stateOfServiceCharterGroundVehicleRes = VTSCharterGroundVehicle.stateOfServiceCharterGroundVehicle(units * 2L + 27L, units * 8L + 21L);
        notes = notes + ("/" + stateOfServiceCharterGroundVehicleRes);
        String checkpointCharterGroundVehiclePalletRes = VTSCharterGroundVehicleAuditHook.checkpointCharterGroundVehiclePallet("batch", 222L);
        notes = notes + ("," + checkpointCharterGroundVehiclePalletRes);
        String wrapCharterGroundVehiclePushbackRes = VTSCharterGroundVehicleAdapter.wrapCharterGroundVehiclePushback("MEAL", 1273L);
        notes = notes + (";" + wrapCharterGroundVehiclePushbackRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterGroundVehicleLoadRes = VTSCharterGroundVehicle.classifyCharterGroundVehicleLoad((double) units * 3.36 + 22.0, (double) units * 3.86 + 22.3, (double) units * 3.3 + 13.4);
        notes = notes + ("|" + classifyCharterGroundVehicleLoadRes);
        long fairShareCharterGroundVehicleRes = VTSCharterGroundVehicle.fairShareCharterGroundVehicle(2372L, 699L);
        score += fairShareCharterGroundVehicleRes;
        double delayCompensationCharterGroundVehicleWeatherRes = VTSCharterGroundVehicleCalc.delayCompensationCharterGroundVehicleWeather((double) units * 2.66 + 4.8, (double) units * 2.59 + 4.1, (double) units * 2.9 + 23.7, (double) units * 1.12 + 18.6, (double) units * 1.89 + 16.9);
        score += (long) delayCompensationCharterGroundVehicleWeatherRes;
        String calendarCharterGroundVehicleRes = VTSCharterGroundVehicle.calendarCharterGroundVehicle(units * 7L + 38L, units * 4L + 37L);
        notes = notes + ("," + calendarCharterGroundVehicleRes);
        long nextOpenDayCharterGroundVehicleConnectRes = VTSCharterGroundVehicleSchedule.nextOpenDayCharterGroundVehicleConnect(2794L, new ArrayList<>(List.of(33L, 61L, 1L, 83L)));
        score += nextOpenDayCharterGroundVehicleConnectRes;
        long missedRunsCharterGroundVehicleManifestRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleManifest(units * 9L + 28L, units * 7L + 7L);
        score += missedRunsCharterGroundVehicleManifestRes;
        String decideCharterGroundVehicleFuelLadderRes = VTSCharterGroundVehiclePolicy.decideCharterGroundVehicleFuelLadder(units * 9L + 19L, units * 7L + 8L);
        notes = notes + ("|" + decideCharterGroundVehicleFuelLadderRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterGroundVehicleFuelRes = VTSCharterGroundVehicleAdapter.envelopeSumCharterGroundVehicleFuel(new ArrayList<>(List.of(units * 5L + 4L, units * 5L + 22L, units * 8L + 25L, units * 7L + 25L)));
        score += envelopeSumCharterGroundVehicleFuelRes;
        long collapseRepeatsCharterGroundVehicleGateRes = VTSCharterGroundVehicleJob.collapseRepeatsCharterGroundVehicleGate(new ArrayList<>(List.of(units * 5L + 8L, units * 8L + 12L, units * 8L + 26L)));
        score += collapseRepeatsCharterGroundVehicleGateRes;
        long sampledSumCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleTaxi(new ArrayList<>(List.of(units * 6L + 3L, units * 4L + 22L, units * 3L + 14L)));
        score += sampledSumCharterGroundVehicleTaxiRes;
        List<Long> tallyBandsCharterGroundVehicleTurnRes = VTSCharterGroundVehicleJob.tallyBandsCharterGroundVehicleTurn(new ArrayList<>(List.of(units * 3L + 20L, units * 1L + 6L, units * 7L + 28L, units * 7L + 16L)));
        score += tallyBandsCharterGroundVehicleTurnRes.size();
        double tripFuelKgCharterGroundVehicleUpgradeRes = VTSCharterGroundVehicleCalc.tripFuelKgCharterGroundVehicleUpgrade((double) units * 2.41 + 21.6, (double) units * 3.75 + 28.7, (double) units * 1.21 + 18.7, (double) units * 1.77 + 26.7);
        score += (long) tripFuelKgCharterGroundVehicleUpgradeRes;
        String judgeCharterGroundVehicleRerouteTreeRes = VTSCharterGroundVehiclePolicy.judgeCharterGroundVehicleRerouteTree(2184L, 334L, 2829L);
        notes = notes + ("," + judgeCharterGroundVehicleRerouteTreeRes);
        String summaryCharterGroundVehicleRampRes = VTSCharterGroundVehicleMapper.summaryCharterGroundVehicleRamp("", units * 1L + 28L);
        notes = notes + ("|" + summaryCharterGroundVehicleRampRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexCharterGroundVehicleRes = VTSCharterGroundVehicle.bandIndexCharterGroundVehicle(units * 7L + 10L, new ArrayList<>(List.of(units * 7L + 24L, units * 7L + 13L, units * 8L + 36L, units * 1L + 40L, units * 8L + 16L)));
        score += bandIndexCharterGroundVehicleRes;
        long inspectCharterGroundVehicleDispatchErrorsRes = VTSCharterGroundVehicleValidator.inspectCharterGroundVehicleDispatchErrors(722L, 1400L);
        score += inspectCharterGroundVehicleDispatchErrorsRes;
        String judgeCharterGroundVehiclePaxRes = VTSCharterGroundVehiclePolicy.judgeCharterGroundVehiclePax(605L, 36L, 2102L);
        notes = notes + ("," + judgeCharterGroundVehiclePaxRes);
        long compoundCharterGroundVehiclePenaltyRes = VTSCharterGroundVehicle.compoundCharterGroundVehiclePenalty(units * 4L + 13L, units * 3L + 9L);
        score += compoundCharterGroundVehiclePenaltyRes;
        String gradeCharterGroundVehicleCrewMemberRes = VTSCharterGroundVehiclePolicy.gradeCharterGroundVehicleCrewMember(units * 5L + 30L, units * 1L + 36L, (units % 2L) == 1L);
        notes = notes + ("|" + gradeCharterGroundVehicleCrewMemberRes);
        String exportCharterGroundVehicleTurnRes = VTSCharterGroundVehicleMapper.exportCharterGroundVehicleTurn("A1", units * 3L + 4L);
        notes = notes + ("," + exportCharterGroundVehicleTurnRes);
        String summaryCharterGroundVehicleSectorRes = VTSCharterGroundVehicleMapper.summaryCharterGroundVehicleSector("A1", units * 8L + 38L, units * 9L + 9L);
        notes = notes + (";" + summaryCharterGroundVehicleSectorRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterGroundVehicleCrewRes = VTSCharterGroundVehicleCalc.turnBufferMinCharterGroundVehicleCrew((double) units * 2.14 + 11.9, (double) units * 3.25 + 11.4, (double) units * 0.71 + 18.0, (double) units * 2.01 + 26.9);
        score += (long) turnBufferMinCharterGroundVehicleCrewRes;
        String stampCharterGroundVehicleCargoRes = VTSCharterGroundVehicleAuditHook.stampCharterGroundVehicleCargo(caseId + "-d", caseId + "-b", units * 1L + 7L, units * 7L + 36L);
        notes = notes + (";" + stampCharterGroundVehicleCargoRes);
        String gradeCharterGroundVehicleBoardingMemberRes = VTSCharterGroundVehiclePolicy.gradeCharterGroundVehicleBoardingMember(448L, 878L, true);
        notes = notes + (";" + gradeCharterGroundVehicleBoardingMemberRes);
        String validateCharterGroundVehicleCabinNotesRes = VTSCharterGroundVehicleValidator.validateCharterGroundVehicleCabinNotes(units * 9L + 4L, units * 4L + 30L);
        notes = notes + (";" + validateCharterGroundVehicleCabinNotesRes);
        String respondCharterGroundVehicleCabinStrictRes = VTSCharterGroundVehicleHandler.respondCharterGroundVehicleCabinStrict("release", 1596L, 33L);
        notes = notes + (";" + respondCharterGroundVehicleCabinStrictRes);
        long sampledSumCharterGroundVehicleUpliftRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleUplift(new ArrayList<>(List.of(18L, 13L, 8L, 62L, 42L)));
        score += sampledSumCharterGroundVehicleUpliftRes;
        String checkCharterGroundVehicleTailNotesRes = VTSCharterGroundVehicleValidator.checkCharterGroundVehicleTailNotes(2596L, 1342L);
        notes = notes + ("/" + checkCharterGroundVehicleTailNotesRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterGroundVehicleBagRes = VTSCharterGroundVehicleSchedule.nextOpenDayCharterGroundVehicleBag(units * 9L + 23L, new ArrayList<>(List.of(units * 1L + 26L, units * 1L + 11L, units * 7L + 22L, units * 8L + 35L)));
        score += nextOpenDayCharterGroundVehicleBagRes;
        double loadFactorPctCharterGroundVehicleHangarRes = VTSCharterGroundVehicleCalc.loadFactorPctCharterGroundVehicleHangar((double) units * 1.84 + 5.9, (double) units * 0.68 + 22.9);
        score += (long) loadFactorPctCharterGroundVehicleHangarRes;
        String checkpointCharterGroundVehicleSlottingRes = VTSCharterGroundVehicleAuditHook.checkpointCharterGroundVehicleSlotting("desk", 2716L);
        notes = notes + (";" + checkpointCharterGroundVehicleSlottingRes);
        double turnBufferMinCharterGroundVehicleGalleyRes = VTSCharterGroundVehicleCalc.turnBufferMinCharterGroundVehicleGalley((double) units * 1.5 + 18.1, (double) units * 3.7 + 15.4, (double) units * 3.27 + 9.6, (double) units * 1.38 + 17.4);
        score += (long) turnBufferMinCharterGroundVehicleGalleyRes;
        String checkCharterGroundVehicleTailVerdictRes = VTSCharterGroundVehicleValidator.checkCharterGroundVehicleTailVerdict(units * 1L + 32L, units * 9L + 4L);
        notes = notes + ("|" + checkCharterGroundVehicleTailVerdictRes);
        String digestCharterGroundVehicleLoadRes = VTSCharterGroundVehicleMapper.digestCharterGroundVehicleLoad(units * 2L + 27L, "", units * 8L + 1L);
        notes = notes + ("/" + digestCharterGroundVehicleLoadRes);
        boolean checkCharterGroundVehicleDeiceOkRes = VTSCharterGroundVehicleValidator.checkCharterGroundVehicleDeiceOk(2401L, 2750L);
        if (checkCharterGroundVehicleDeiceOkRes) score += 9L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterGroundVehicleBeltRes = VTSCharterGroundVehicleAdapter.decodeCharterGroundVehicleBelt("UPLIFT");
        score += decodeCharterGroundVehicleBeltRes;
        String digestCharterGroundVehicleStandRes = VTSCharterGroundVehicleMapper.digestCharterGroundVehicleStand(units * 5L + 21L, "");
        notes = notes + ("|" + digestCharterGroundVehicleStandRes);
        String windowNowCharterGroundVehicleTaxiRes = VTSCharterGroundVehicleSchedule.windowNowCharterGroundVehicleTaxi(2218L, 613L);
        notes = notes + ("/" + windowNowCharterGroundVehicleTaxiRes);
        long missedRunsCharterGroundVehicleCabinRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleCabin(units * 7L + 22L, units * 1L + 18L);
        score += missedRunsCharterGroundVehicleCabinRes;
        double ancillaryShareCharterGroundVehicleMileageRes = VTSCharterGroundVehicleCalc.ancillaryShareCharterGroundVehicleMileage((double) units * 2.49 + 16.6, (double) units * 1.58 + 21.2);
        score += (long) ancillaryShareCharterGroundVehicleMileageRes;
        String windowForCharterGroundVehicleRes = VTSCharterGroundVehicle.windowForCharterGroundVehicle(411L, 4L);
        notes = notes + ("," + windowForCharterGroundVehicleRes);
        long envelopeSumCharterGroundVehicleSectorRes = VTSCharterGroundVehicleAdapter.envelopeSumCharterGroundVehicleSector(new ArrayList<>(List.of(units * 5L + 14L, units * 9L + 6L, units * 9L + 20L, units * 6L + 27L)));
        score += envelopeSumCharterGroundVehicleSectorRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterGroundVehiclePriorityRes = VTSCharterGroundVehicle.weighCharterGroundVehiclePriority(55L, 2885L, 331L, true);
        score += weighCharterGroundVehiclePriorityRes;
        boolean isDuplicateCharterGroundVehicleRes = VTSCharterGroundVehicle.isDuplicateCharterGroundVehicle(new ArrayList<>(List.of(37L, 54L, 69L)), 1397L, 1271L);
        if (isDuplicateCharterGroundVehicleRes) score += 4L;
        long envelopeSumCharterGroundVehiclePaxRes = VTSCharterGroundVehicleAdapter.envelopeSumCharterGroundVehiclePax(new ArrayList<>(List.of(units * 7L + 3L, units * 9L + 1L, units * 3L + 8L, units * 2L + 19L, units * 5L + 15L)));
        score += envelopeSumCharterGroundVehiclePaxRes;
        long batchCountCharterGroundVehicleUpliftRes = VTSCharterGroundVehicleJob.batchCountCharterGroundVehicleUplift(new ArrayList<>(List.of(25L, 29L, 50L, 60L)), 2522L);
        score += batchCountCharterGroundVehicleUpliftRes;
        List<Long> allocateCharterGroundVehicleRes = VTSCharterGroundVehicle.allocateCharterGroundVehicle(799L, new ArrayList<>(List.of(66L, 14L, 49L)));
        score += allocateCharterGroundVehicleRes.size();
        String routeCharterGroundVehicleBagTreeRes = VTSCharterGroundVehiclePolicy.routeCharterGroundVehicleBagTree(units * 6L + 8L, units * 9L + 29L, units * 7L + 38L);
        notes = notes + ("|" + routeCharterGroundVehicleBagTreeRes);
        String classifyCharterGroundVehicleLoadHoldRes = VTSCharterGroundVehiclePolicy.classifyCharterGroundVehicleLoadHold(131L, 2133L, 2338L);
        notes = notes + ("/" + classifyCharterGroundVehicleLoadHoldRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterGroundVehicleUpliftOkRes = VTSCharterGroundVehicleValidator.validateCharterGroundVehicleUpliftOk(342L, 2961L);
        if (validateCharterGroundVehicleUpliftOkRes) score += 2L;
        boolean reactCharterGroundVehicleLoungeAcceptsRes = VTSCharterGroundVehicleHandler.reactCharterGroundVehicleLoungeAccepts("mileage", units * 5L + 6L, units * 8L + 12L);
        if (reactCharterGroundVehicleLoungeAcceptsRes) score += 8L;
        String severityCharterGroundVehicleTurnRes = VTSCharterGroundVehicleAuditHook.severityCharterGroundVehicleTurn(caseId + "-c", units * 6L + 28L, units * 7L + 36L);
        notes = notes + ("|" + severityCharterGroundVehicleTurnRes);
        double bagExcessFeeCharterGroundVehicleBeltRes = VTSCharterGroundVehicleCalc.bagExcessFeeCharterGroundVehicleBelt((double) units * 1.67 + 6.8, (double) units * 3.08 + 7.0, (double) units * 3.54 + 11.2, (double) units * 3.3 + 17.6);
        score += (long) bagExcessFeeCharterGroundVehicleBeltRes;
        String decideCharterGroundVehicleLoungeLadderRes = VTSCharterGroundVehiclePolicy.decideCharterGroundVehicleLoungeLadder(units * 9L + 17L, units * 1L + 11L);
        notes = notes + (";" + decideCharterGroundVehicleLoungeLadderRes);
        long delayCharterGroundVehicleRetryRes = VTSCharterGroundVehicle.delayCharterGroundVehicleRetry(2205L, 2746L, 2133L);
        score += delayCharterGroundVehicleRetryRes;
        long validateCharterGroundVehicleRadarErrorsRes = VTSCharterGroundVehicleValidator.validateCharterGroundVehicleRadarErrors(units * 7L + 27L, units * 4L + 15L);
        score += validateCharterGroundVehicleRadarErrorsRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCharterGroundVehicleRes = VTSCharterGroundVehicle.slotForCharterGroundVehicle(1186L, 2L);
        notes = notes + ("/" + slotForCharterGroundVehicleRes);
        String summaryCharterGroundVehicleKioskRes = VTSCharterGroundVehicleMapper.summaryCharterGroundVehicleKiosk(units * 7L + 7L, "B2", units * 2L + 14L);
        notes = notes + ("," + summaryCharterGroundVehicleKioskRes);
        boolean inspectCharterGroundVehicleUpliftRes = VTSCharterGroundVehicleValidator.inspectCharterGroundVehicleUplift(2564L, 95L);
        if (inspectCharterGroundVehicleUpliftRes) score += 6L;
        long nextRunCharterGroundVehicleBlockRes = VTSCharterGroundVehicleSchedule.nextRunCharterGroundVehicleBlock(units * 2L + 40L);
        score += nextRunCharterGroundVehicleBlockRes;
        String screenCharterGroundVehicleStandNotesRes = VTSCharterGroundVehicleValidator.screenCharterGroundVehicleStandNotes(units * 1L + 35L, units * 5L + 40L);
        notes = notes + ("/" + screenCharterGroundVehicleStandNotesRes);
        double tripFuelKgCharterGroundVehiclePalletRes = VTSCharterGroundVehicleCalc.tripFuelKgCharterGroundVehiclePallet((double) units * 3.52 + 18.8, (double) units * 3.99 + 18.4, (double) units * 1.65 + 1.4, (double) units * 2.26 + 12.1);
        score += (long) tripFuelKgCharterGroundVehiclePalletRes;
        long steppedPenaltyCharterGroundVehicleRes = VTSCharterGroundVehicle.steppedPenaltyCharterGroundVehicle(units * 8L + 18L, units * 4L + 40L);
        score += steppedPenaltyCharterGroundVehicleRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterGroundVehicleCrewVerdictRes = VTSCharterGroundVehicleValidator.checkCharterGroundVehicleCrewVerdict(units * 7L + 7L, units * 2L + 16L);
        notes = notes + ("|" + checkCharterGroundVehicleCrewVerdictRes);
        long escalateCharterGroundVehicleRes = VTSCharterGroundVehicle.escalateCharterGroundVehicle(1487L, 1593L);
        score += escalateCharterGroundVehicleRes;
        long discountCharterGroundVehicleRes = VTSCharterGroundVehicle.discountCharterGroundVehicle(1172L, 1692L, false);
        score += discountCharterGroundVehicleRes;
        long locateCharterGroundVehicleTwinRes = VTSCharterGroundVehicle.locateCharterGroundVehicleTwin(new ArrayList<>(List.of(units * 3L + 20L, units * 1L + 22L, units * 4L + 16L, units * 7L + 40L, units * 7L + 35L)), units * 3L + 9L, units * 3L + 35L);
        score += locateCharterGroundVehicleTwinRes;
        List<Long> chunkByLoadCharterGroundVehicleRadarRes = VTSCharterGroundVehicleJob.chunkByLoadCharterGroundVehicleRadar(new ArrayList<>(List.of(68L, 58L, 24L, 61L)), 2774L);
        score += chunkByLoadCharterGroundVehicleRadarRes.size();
        String validateCharterGroundVehicleUpgradeVerdictRes = VTSCharterGroundVehicleValidator.validateCharterGroundVehicleUpgradeVerdict(549L, 2840L);
        notes = notes + ("|" + validateCharterGroundVehicleUpgradeVerdictRes);
        long unmatchedCharterGroundVehicleRes = VTSCharterGroundVehicle.unmatchedCharterGroundVehicle(new ArrayList<>(List.of(8L, 2L, 74L, 68L)), new ArrayList<>(List.of(42L, 37L, 41L)), 878L);
        score += unmatchedCharterGroundVehicleRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCharterGroundVehicleGalleyAcceptsRes = VTSCharterGroundVehicleHandler.receiveCharterGroundVehicleGalleyAccepts("unknown", 766L, 368L);
        if (receiveCharterGroundVehicleGalleyAcceptsRes) score += 1L;
        double bagExcessFeeCharterGroundVehicleLoungeRes = VTSCharterGroundVehicleCalc.bagExcessFeeCharterGroundVehicleLounge((double) units * 3.81 + 29.9, (double) units * 2.89 + 14.7, (double) units * 2.54 + 21.8, (double) units * 1.64 + 20.1);
        score += (long) bagExcessFeeCharterGroundVehicleLoungeRes;
        long weighCharterGroundVehicleAgingRes = VTSCharterGroundVehicle.weighCharterGroundVehicleAging(units * 5L + 5L, units * 3L + 16L);
        score += weighCharterGroundVehicleAgingRes;
        long longestStreakCharterGroundVehicleTailRes = VTSCharterGroundVehicleJob.longestStreakCharterGroundVehicleTail(new ArrayList<>(List.of(units * 1L + 11L, units * 4L + 27L, units * 8L + 38L, units * 4L + 15L, units * 8L + 4L)), units * 9L + 2L);
        score += longestStreakCharterGroundVehicleTailRes;
        String encodeCharterGroundVehicleHoldRes = VTSCharterGroundVehicleAdapter.encodeCharterGroundVehicleHold(43L);
        notes = notes + ("," + encodeCharterGroundVehicleHoldRes);
        boolean absorbCharterGroundVehicleSlottingAcceptsRes = VTSCharterGroundVehicleHandler.absorbCharterGroundVehicleSlottingAccepts("release", 2723L, 2199L);
        if (absorbCharterGroundVehicleSlottingAcceptsRes) score += 5L;
        long trimmedAverageCharterGroundVehicleRes = VTSCharterGroundVehicle.trimmedAverageCharterGroundVehicle(new ArrayList<>(List.of(9L, 39L, 63L)), new ArrayList<>(List.of(9L, 38L, 8L, 83L)));
        score += trimmedAverageCharterGroundVehicleRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterGroundVehicleRes = VTSCharterGroundVehicle.approvalForCharterGroundVehicle(units * 8L + 4L, units * 1L + 40L);
        score += approvalForCharterGroundVehicleRes;
        long windowCharterGroundVehicleMeanRes = VTSCharterGroundVehicle.windowCharterGroundVehicleMean(new ArrayList<>(List.of(71L, 21L, 23L, 34L)), 707L);
        score += windowCharterGroundVehicleMeanRes;
        String windowNowCharterGroundVehicleTailRes = VTSCharterGroundVehicleSchedule.windowNowCharterGroundVehicleTail(642L, 1153L);
        notes = notes + ("/" + windowNowCharterGroundVehicleTailRes);
        long staggerCharterGroundVehicleRes = VTSCharterGroundVehicle.staggerCharterGroundVehicle(units * 8L + 24L, units * 2L + 4L, units * 9L + 3L);
        score += staggerCharterGroundVehicleRes;
        long headroomCharterGroundVehicleRes = VTSCharterGroundVehicle.headroomCharterGroundVehicle(1754L, 976L);
        score += headroomCharterGroundVehicleRes;
        long nextOpenDayCharterGroundVehicleSectorRes = VTSCharterGroundVehicleSchedule.nextOpenDayCharterGroundVehicleSector(304L, new ArrayList<>(List.of(9L, 78L, 8L, 36L, 47L)));
        score += nextOpenDayCharterGroundVehicleSectorRes;
        long missedRunsCharterGroundVehicleBagRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleBag(2175L, 354L);
        score += missedRunsCharterGroundVehicleBagRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterGroundVehicleBlockRes = VTSCharterGroundVehicleAdapter.encodeCharterGroundVehicleBlock(units * 6L + 5L);
        notes = notes + ("," + encodeCharterGroundVehicleBlockRes);
        long reactCharterGroundVehiclePalletWeightRes = VTSCharterGroundVehicleHandler.reactCharterGroundVehiclePalletWeight("assign", units * 2L + 20L, units * 8L + 32L);
        score += reactCharterGroundVehiclePalletWeightRes;
        long sampledSumCharterGroundVehicleBagRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleBag(new ArrayList<>(List.of(units * 5L + 33L, units * 8L + 37L, units * 5L + 29L)));
        score += sampledSumCharterGroundVehicleBagRes;
        long bucketCharterGroundVehicleRes = VTSCharterGroundVehicle.bucketCharterGroundVehicle(917L, 1003L);
        score += bucketCharterGroundVehicleRes;
        long sampledSumCharterGroundVehicleManifestRes = VTSCharterGroundVehicleJob.sampledSumCharterGroundVehicleManifest(new ArrayList<>(List.of(64L, 56L, 71L)));
        score += sampledSumCharterGroundVehicleManifestRes;
        String respondCharterGroundVehicleBagRes = VTSCharterGroundVehicleHandler.respondCharterGroundVehicleBag("assign", 2975L);
        notes = notes + ("," + respondCharterGroundVehicleBagRes);
        long netDifferenceCharterGroundVehicleRes = VTSCharterGroundVehicle.netDifferenceCharterGroundVehicle(new ArrayList<>(List.of(73L, 51L, 26L, 74L)), new ArrayList<>(List.of(74L, 79L, 86L, 11L)), 1176L);
        score += netDifferenceCharterGroundVehicleRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterGroundVehicleSectorRes = VTSCharterGroundVehicleAuditHook.checkpointCharterGroundVehicleSector("agent", 1198L);
        notes = notes + ("," + checkpointCharterGroundVehicleSectorRes);
        long splitCharterGroundVehicleLevyRes = VTSCharterGroundVehicle.splitCharterGroundVehicleLevy(units * 9L + 34L, units * 5L + 16L, units * 8L + 3L);
        score += splitCharterGroundVehicleLevyRes;
        String stampCharterGroundVehicleGateRes = VTSCharterGroundVehicleAuditHook.stampCharterGroundVehicleGate(caseId + "-c", caseId + "-a", units * 5L + 24L, units * 4L + 34L);
        notes = notes + ("/" + stampCharterGroundVehicleGateRes);
        String rateCharterGroundVehicleFuelLadderRes = VTSCharterGroundVehiclePolicy.rateCharterGroundVehicleFuelLadder(759L, 285L);
        notes = notes + (";" + rateCharterGroundVehicleFuelLadderRes);
        String encodeCharterGroundVehicleUpgradeRes = VTSCharterGroundVehicleAdapter.encodeCharterGroundVehicleUpgrade(2322L);
        notes = notes + ("," + encodeCharterGroundVehicleUpgradeRes);
        String routeCharterGroundVehiclePaxScoreRes = VTSCharterGroundVehiclePolicy.routeCharterGroundVehiclePaxScore(units * 8L + 33L, units * 3L + 28L, units * 6L + 25L);
        notes = notes + ("|" + routeCharterGroundVehiclePaxScoreRes);
        long envelopeSumCharterGroundVehicleDispatchRes = VTSCharterGroundVehicleAdapter.envelopeSumCharterGroundVehicleDispatch(new ArrayList<>(List.of(units * 4L + 8L, units * 2L + 28L, units * 1L + 19L)));
        score += envelopeSumCharterGroundVehicleDispatchRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterGroundVehicle review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterGroundVehicleCrewOkRes = VTSCharterGroundVehicleValidator.validateCharterGroundVehicleCrewOk(units * 2L + 16L, units * 8L + 25L);
        if (validateCharterGroundVehicleCrewOkRes) score += 9L;
        long respondCharterGroundVehicleRampWeightRes = VTSCharterGroundVehicleHandler.respondCharterGroundVehicleRampWeight("repair", units * 6L + 21L, units * 9L + 33L);
        score += respondCharterGroundVehicleRampWeightRes;
        long missedRunsCharterGroundVehicleBagKioskRes = VTSCharterGroundVehicleSchedule.missedRunsCharterGroundVehicleBagKiosk(units * 4L + 19L, units * 6L + 12L);
        score += missedRunsCharterGroundVehicleBagKioskRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterGroundVehicle(String caseId, long units) {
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
