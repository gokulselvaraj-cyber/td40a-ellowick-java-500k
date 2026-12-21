package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterMemberBenefit: runs every rule and layer of the entity in steps. */
public final class VTSCharterMemberBenefitReview {
    private VTSCharterMemberBenefitReview() {}

    // CharterMemberBenefit review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterMemberBenefitApronRes = VTSCharterMemberBenefitMapper.digestCharterMemberBenefitApron("A1", units * 2L + 19L);
        notes = notes + ("," + digestCharterMemberBenefitApronRes);
        long nextOpenDayCharterMemberBenefitFareRes = VTSCharterMemberBenefitSchedule.nextOpenDayCharterMemberBenefitFare(units * 4L + 15L, new ArrayList<>(List.of(units * 1L + 17L, units * 3L + 19L, units * 2L + 7L)));
        score += nextOpenDayCharterMemberBenefitFareRes;
        long absorbCharterMemberBenefitPaxWeightRes = VTSCharterMemberBenefitHandler.absorbCharterMemberBenefitPaxWeight("use", units * 8L + 36L, units * 9L + 4L);
        score += absorbCharterMemberBenefitPaxWeightRes;
        String windowNowCharterMemberBenefitStandRes = VTSCharterMemberBenefitSchedule.windowNowCharterMemberBenefitStand(units * 9L + 6L, units * 9L + 4L);
        notes = notes + ("," + windowNowCharterMemberBenefitStandRes);
        String calendarCharterMemberBenefitRes = VTSCharterMemberBenefit.calendarCharterMemberBenefit(units * 4L + 29L, units * 1L + 29L);
        notes = notes + ("," + calendarCharterMemberBenefitRes);
        double takeoffMassKgCharterMemberBenefitBagRes = VTSCharterMemberBenefitCalc.takeoffMassKgCharterMemberBenefitBag((double) units * 0.81 + 6.9, (double) units * 1.36 + 19.9, (double) units * 1.33 + 28.8, (double) units * 0.61 + 6.3);
        score += (long) takeoffMassKgCharterMemberBenefitBagRes;
        double reserveFuelKgCharterMemberBenefitLoungeRes = VTSCharterMemberBenefitCalc.reserveFuelKgCharterMemberBenefitLounge((double) units * 3.83 + 7.4, (double) units * 0.94 + 21.7, (double) units * 2.8 + 18.5);
        score += (long) reserveFuelKgCharterMemberBenefitLoungeRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterMemberBenefitRampRes = VTSCharterMemberBenefitCalc.yieldPerMileCharterMemberBenefitRamp((double) units * 2.3 + 19.4, (double) units * 1.52 + 19.5);
        score += (long) yieldPerMileCharterMemberBenefitRampRes;
        boolean isEligibleCharterMemberBenefitRes = VTSCharterMemberBenefit.isEligibleCharterMemberBenefit(units * 4L + 20L, units * 9L + 28L, units * 3L + 26L);
        if (isEligibleCharterMemberBenefitRes) score += 6L;
        String checkpointCharterMemberBenefitDeiceRes = VTSCharterMemberBenefitAuditHook.checkpointCharterMemberBenefitDeice("desk", 2170L);
        notes = notes + ("|" + checkpointCharterMemberBenefitDeiceRes);
        long discountCharterMemberBenefitRes = VTSCharterMemberBenefit.discountCharterMemberBenefit(888L, 1596L, false);
        score += discountCharterMemberBenefitRes;
        long parityCharterMemberBenefitRes = VTSCharterMemberBenefit.parityCharterMemberBenefit(1448L);
        score += parityCharterMemberBenefitRes;
        boolean flagRepeatCharterMemberBenefitRes = VTSCharterMemberBenefit.flagRepeatCharterMemberBenefit(new ArrayList<>(List.of(32L, 26L, 4L)), 1412L, 258L);
        if (flagRepeatCharterMemberBenefitRes) score += 1L;
        double reserveFuelKgCharterMemberBenefitUpliftRes = VTSCharterMemberBenefitCalc.reserveFuelKgCharterMemberBenefitUplift((double) units * 2.75 + 8.5, (double) units * 2.78 + 29.1, (double) units * 3.18 + 25.9);
        score += (long) reserveFuelKgCharterMemberBenefitUpliftRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterMemberBenefitSlottingRes = VTSCharterMemberBenefitJob.chunkByLoadCharterMemberBenefitSlotting(new ArrayList<>(List.of(49L, 13L, 67L, 45L, 89L)), 152L);
        score += chunkByLoadCharterMemberBenefitSlottingRes.size();
        boolean validateCharterMemberBenefitApronOkRes = VTSCharterMemberBenefitValidator.validateCharterMemberBenefitApronOk(2857L, 2412L);
        if (validateCharterMemberBenefitApronOkRes) score += 2L;
        long missedRunsCharterMemberBenefitMileageRes = VTSCharterMemberBenefitSchedule.missedRunsCharterMemberBenefitMileage(units * 7L + 23L, units * 9L + 39L);
        score += missedRunsCharterMemberBenefitMileageRes;
        String judgeCharterMemberBenefitGateLadderRes = VTSCharterMemberBenefitPolicy.judgeCharterMemberBenefitGateLadder(1210L, 1506L);
        notes = notes + ("/" + judgeCharterMemberBenefitGateLadderRes);
        long collapseRepeatsCharterMemberBenefitRadarRes = VTSCharterMemberBenefitJob.collapseRepeatsCharterMemberBenefitRadar(new ArrayList<>(List.of(units * 5L + 12L, units * 9L + 11L, units * 7L + 26L, units * 6L + 13L, units * 4L + 16L)));
        score += collapseRepeatsCharterMemberBenefitRadarRes;
        boolean checkCharterMemberBenefitConnectOkRes = VTSCharterMemberBenefitValidator.checkCharterMemberBenefitConnectOk(2498L, 1868L);
        if (checkCharterMemberBenefitConnectOkRes) score += 7L;
        List<Long> chunkByLoadCharterMemberBenefitFuelRes = VTSCharterMemberBenefitJob.chunkByLoadCharterMemberBenefitFuel(new ArrayList<>(List.of(units * 2L + 35L, units * 6L + 22L, units * 9L + 34L, units * 4L + 35L, units * 8L + 28L)), units * 7L + 31L);
        score += chunkByLoadCharterMemberBenefitFuelRes.size();
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterMemberBenefitRerouteRes = VTSCharterMemberBenefitJob.longestStreakCharterMemberBenefitReroute(new ArrayList<>(List.of(units * 5L + 10L, units * 9L + 14L, units * 1L + 22L)), units * 7L + 25L);
        score += longestStreakCharterMemberBenefitRerouteRes;
        long validateCharterMemberBenefitSlotMaskRes = VTSCharterMemberBenefitValidator.validateCharterMemberBenefitSlotMask(2475L, 1317L);
        score += validateCharterMemberBenefitSlotMaskRes;
        long apportionCharterMemberBenefitRes = VTSCharterMemberBenefit.apportionCharterMemberBenefit(15L, 512L, 599L);
        score += apportionCharterMemberBenefitRes;
        long runningBalanceCharterMemberBenefitTaxiRes = VTSCharterMemberBenefitJob.runningBalanceCharterMemberBenefitTaxi(new ArrayList<>(List.of(units * 6L + 9L, units * 1L + 38L, units * 4L + 16L)), units * 9L + 32L);
        score += runningBalanceCharterMemberBenefitTaxiRes;
        String respondCharterMemberBenefitUpliftStrictRes = VTSCharterMemberBenefitHandler.respondCharterMemberBenefitUpliftStrict("revoke", 1422L, 16L);
        notes = notes + (";" + respondCharterMemberBenefitUpliftStrictRes);
        String routeCharterMemberBenefitBoardingMemberRes = VTSCharterMemberBenefitPolicy.routeCharterMemberBenefitBoardingMember(85L, 2844L, true);
        notes = notes + ("," + routeCharterMemberBenefitBoardingMemberRes);
        String wrapCharterMemberBenefitLoungeRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitLounge("PUSHBACK", 2471L);
        notes = notes + ("," + wrapCharterMemberBenefitLoungeRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterMemberBenefitRadarNotesRes = VTSCharterMemberBenefitValidator.checkCharterMemberBenefitRadarNotes(units * 8L + 29L, units * 1L + 3L);
        notes = notes + (";" + checkCharterMemberBenefitRadarNotesRes);
        long checkDigitCharterMemberBenefitRes = VTSCharterMemberBenefit.checkDigitCharterMemberBenefit(1230L);
        score += checkDigitCharterMemberBenefitRes;
        long vetCharterMemberBenefitTurnErrorsRes = VTSCharterMemberBenefitValidator.vetCharterMemberBenefitTurnErrors(units * 7L + 1L, units * 4L + 29L);
        score += vetCharterMemberBenefitTurnErrorsRes;
        long ladderCharterMemberBenefitChargeRes = VTSCharterMemberBenefit.ladderCharterMemberBenefitCharge(1052L, 426L);
        score += ladderCharterMemberBenefitChargeRes;
        long envelopeSumCharterMemberBenefitTurnRes = VTSCharterMemberBenefitAdapter.envelopeSumCharterMemberBenefitTurn(new ArrayList<>(List.of(units * 8L + 27L, units * 1L + 17L, units * 9L + 12L, units * 1L + 35L)));
        score += envelopeSumCharterMemberBenefitTurnRes;
        long handleCharterMemberBenefitStandAmountRes = VTSCharterMemberBenefitHandler.handleCharterMemberBenefitStandAmount("cabin", 1992L, 371L);
        score += handleCharterMemberBenefitStandAmountRes;
        String snapshotCharterMemberBenefitTaxiRes = VTSCharterMemberBenefitMapper.snapshotCharterMemberBenefitTaxi(units * 7L + 14L, "B2");
        notes = notes + ("," + snapshotCharterMemberBenefitTaxiRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterMemberBenefitTaxiRes = VTSCharterMemberBenefitAuditHook.auditCharterMemberBenefitTaxi(caseId + "-d", caseId + "-d", units * 8L + 21L, units * 2L + 23L);
        notes = notes + ("|" + auditCharterMemberBenefitTaxiRes);
        long nextRunCharterMemberBenefitBeltRes = VTSCharterMemberBenefitSchedule.nextRunCharterMemberBenefitBelt(units * 5L + 14L);
        score += nextRunCharterMemberBenefitBeltRes;
        boolean handleCharterMemberBenefitFareAcceptsRes = VTSCharterMemberBenefitHandler.handleCharterMemberBenefitFareAccepts("unknown", units * 8L + 28L, units * 5L + 14L);
        if (handleCharterMemberBenefitFareAcceptsRes) score += 7L;
        long reconcileCharterMemberBenefitRes = VTSCharterMemberBenefit.reconcileCharterMemberBenefit(new ArrayList<>(List.of(41L, 86L, 8L, 32L, 40L)), new ArrayList<>(List.of(64L, 1L, 80L)), 1187L);
        score += reconcileCharterMemberBenefitRes;
        boolean screenCharterMemberBenefitTailOkRes = VTSCharterMemberBenefitValidator.screenCharterMemberBenefitTailOk(2836L, 2202L);
        if (screenCharterMemberBenefitTailOkRes) score += 5L;
        double turnBufferMinCharterMemberBenefitGateRes = VTSCharterMemberBenefitCalc.turnBufferMinCharterMemberBenefitGate((double) units * 2.72 + 6.3, (double) units * 2.99 + 1.4, (double) units * 2.83 + 29.6, (double) units * 2.96 + 13.6);
        score += (long) turnBufferMinCharterMemberBenefitGateRes;
        double turnBufferMinCharterMemberBenefitFareRes = VTSCharterMemberBenefitCalc.turnBufferMinCharterMemberBenefitFare((double) units * 1.47 + 25.8, (double) units * 2.34 + 15.0, (double) units * 1.5 + 27.6, (double) units * 1.08 + 15.5);
        score += (long) turnBufferMinCharterMemberBenefitFareRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareCharterMemberBenefitRes = VTSCharterMemberBenefit.fairShareCharterMemberBenefit(units * 6L + 9L, units * 4L + 39L);
        score += fairShareCharterMemberBenefitRes;
        long steadyBandCharterMemberBenefitRes = VTSCharterMemberBenefit.steadyBandCharterMemberBenefit(130L, 399L);
        score += steadyBandCharterMemberBenefitRes;
        long bucketCharterMemberBenefitRes = VTSCharterMemberBenefit.bucketCharterMemberBenefit(2379L, 902L);
        score += bucketCharterMemberBenefitRes;
        String windowNowCharterMemberBenefitUpliftRes = VTSCharterMemberBenefitSchedule.windowNowCharterMemberBenefitUplift(493L, 2937L);
        notes = notes + (";" + windowNowCharterMemberBenefitUpliftRes);
        String stampCharterMemberBenefitRes = VTSCharterMemberBenefit.stampCharterMemberBenefit("ops", "batch", 2368L, 1836L);
        notes = notes + ("|" + stampCharterMemberBenefitRes);
        double yieldPerMileCharterMemberBenefitStandRes = VTSCharterMemberBenefitCalc.yieldPerMileCharterMemberBenefitStand((double) units * 1.4 + 16.5, (double) units * 1.74 + 17.7);
        score += (long) yieldPerMileCharterMemberBenefitStandRes;
        String gradeCharterMemberBenefitDeiceLadderRes = VTSCharterMemberBenefitPolicy.gradeCharterMemberBenefitDeiceLadder(units * 9L + 15L, units * 1L + 38L);
        notes = notes + ("," + gradeCharterMemberBenefitDeiceLadderRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterMemberBenefitPalletTreeRes = VTSCharterMemberBenefitPolicy.rateCharterMemberBenefitPalletTree(units * 2L + 26L, units * 3L + 35L, units * 4L + 39L);
        notes = notes + ("," + rateCharterMemberBenefitPalletTreeRes);
        long spreadOfCharterMemberBenefitUpgradeRes = VTSCharterMemberBenefitJob.spreadOfCharterMemberBenefitUpgrade(new ArrayList<>(List.of(units * 8L + 33L, units * 1L + 36L, units * 8L + 39L)));
        score += spreadOfCharterMemberBenefitUpgradeRes;
        String viewCharterMemberBenefitCouponRes = VTSCharterMemberBenefitMapper.viewCharterMemberBenefitCoupon(units * 2L + 1L, "");
        notes = notes + ("|" + viewCharterMemberBenefitCouponRes);
        long sampledSumCharterMemberBenefitBlockRes = VTSCharterMemberBenefitJob.sampledSumCharterMemberBenefitBlock(new ArrayList<>(List.of(units * 9L + 7L, units * 4L + 29L, units * 8L + 10L, units * 3L + 27L)));
        score += sampledSumCharterMemberBenefitBlockRes;
        String classifyCharterMemberBenefitGateTreeRes = VTSCharterMemberBenefitPolicy.classifyCharterMemberBenefitGateTree(2410L, 1977L, 845L);
        notes = notes + ("," + classifyCharterMemberBenefitGateTreeRes);
        String digestCharterMemberBenefitBagRes = VTSCharterMemberBenefitMapper.digestCharterMemberBenefitBag("B2", units * 1L + 3L);
        notes = notes + ("|" + digestCharterMemberBenefitBagRes);
        long longestStreakCharterMemberBenefitTowRes = VTSCharterMemberBenefitJob.longestStreakCharterMemberBenefitTow(new ArrayList<>(List.of(16L, 59L, 89L, 7L, 55L)), 1893L);
        score += longestStreakCharterMemberBenefitTowRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterMemberBenefitPaxRes = VTSCharterMemberBenefitSchedule.windowNowCharterMemberBenefitPax(units * 5L + 22L, units * 7L + 22L);
        notes = notes + ("/" + windowNowCharterMemberBenefitPaxRes);
        long delayCharterMemberBenefitRetryRes = VTSCharterMemberBenefit.delayCharterMemberBenefitRetry(2686L, 1485L, 1234L);
        score += delayCharterMemberBenefitRetryRes;
        String gradeCharterMemberBenefitConnectMemberRes = VTSCharterMemberBenefitPolicy.gradeCharterMemberBenefitConnectMember(2444L, 358L, true);
        notes = notes + ("," + gradeCharterMemberBenefitConnectMemberRes);
        boolean isDueCharterMemberBenefitPushbackRes = VTSCharterMemberBenefitSchedule.isDueCharterMemberBenefitPushback(units * 2L + 6L, units * 3L + 40L, units * 6L + 24L);
        if (isDueCharterMemberBenefitPushbackRes) score += 7L;
        long steppedPenaltyCharterMemberBenefitRes = VTSCharterMemberBenefit.steppedPenaltyCharterMemberBenefit(1068L, 2773L);
        score += steppedPenaltyCharterMemberBenefitRes;
        String wrapCharterMemberBenefitBlockRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitBlock("RADAR", units * 3L + 31L);
        notes = notes + (";" + wrapCharterMemberBenefitBlockRes);
        boolean checkWindowCharterMemberBenefitRes = VTSCharterMemberBenefit.checkWindowCharterMemberBenefit(2313L, 1082L, 2465L);
        if (checkWindowCharterMemberBenefitRes) score += 2L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCharterMemberBenefitRes = VTSCharterMemberBenefit.settledStateCharterMemberBenefit(new ArrayList<>(List.of(8L, 85L, 72L)));
        notes = notes + (";" + settledStateCharterMemberBenefitRes);
        List<Long> apportionCharterMemberBenefitLinesRes = VTSCharterMemberBenefit.apportionCharterMemberBenefitLines(2116L, new ArrayList<>(List.of(46L, 9L, 4L, 47L)));
        score += apportionCharterMemberBenefitLinesRes.size();
        long missedRunsCharterMemberBenefitSectorRes = VTSCharterMemberBenefitSchedule.missedRunsCharterMemberBenefitSector(2575L, 655L);
        score += missedRunsCharterMemberBenefitSectorRes;
        double deiceFluidLitresCharterMemberBenefitManifestRes = VTSCharterMemberBenefitCalc.deiceFluidLitresCharterMemberBenefitManifest((double) units * 1.37 + 10.1, (double) units * 2.15 + 11.6, (double) units * 1.26 + 4.5);
        score += (long) deiceFluidLitresCharterMemberBenefitManifestRes;
        long bandIndexCharterMemberBenefitRes = VTSCharterMemberBenefit.bandIndexCharterMemberBenefit(774L, new ArrayList<>(List.of(60L, 63L, 77L)));
        score += bandIndexCharterMemberBenefitRes;
        long absorbCharterMemberBenefitDispatchWeightRes = VTSCharterMemberBenefitHandler.absorbCharterMemberBenefitDispatchWeight("expire", 572L, 1030L);
        score += absorbCharterMemberBenefitDispatchWeightRes;
        long trimmedAverageCharterMemberBenefitRes = VTSCharterMemberBenefit.trimmedAverageCharterMemberBenefit(new ArrayList<>(List.of(20L, 59L, 43L, 24L, 18L)), new ArrayList<>(List.of(12L, 77L, 21L)));
        score += trimmedAverageCharterMemberBenefitRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterMemberBenefitSlottingAmountRes = VTSCharterMemberBenefitHandler.receiveCharterMemberBenefitSlottingAmount("fuel", 282L, 2856L);
        score += receiveCharterMemberBenefitSlottingAmountRes;
        long weighCharterMemberBenefitPriorityRes = VTSCharterMemberBenefit.weighCharterMemberBenefitPriority(292L, 693L, 1833L, false);
        score += weighCharterMemberBenefitPriorityRes;
        String severityCharterMemberBenefitRampRes = VTSCharterMemberBenefitAuditHook.severityCharterMemberBenefitRamp("agent", 2561L, 2282L);
        notes = notes + ("," + severityCharterMemberBenefitRampRes);
        String routeCharterMemberBenefitHangarRes = VTSCharterMemberBenefitPolicy.routeCharterMemberBenefitHangar(1876L, 852L, 2725L);
        notes = notes + (";" + routeCharterMemberBenefitHangarRes);
        double deiceFluidLitresCharterMemberBenefitStandRes = VTSCharterMemberBenefitCalc.deiceFluidLitresCharterMemberBenefitStand((double) units * 3.7 + 1.3, (double) units * 2.34 + 27.8, (double) units * 2.15 + 13.2);
        score += (long) deiceFluidLitresCharterMemberBenefitStandRes;
        double delayCompensationCharterMemberBenefitWeatherRes = VTSCharterMemberBenefitCalc.delayCompensationCharterMemberBenefitWeather((double) units * 1.69 + 22.5, (double) units * 3.62 + 13.6, (double) units * 2.52 + 25.9, (double) units * 2.08 + 23.7, (double) units * 3.06 + 20.6);
        score += (long) delayCompensationCharterMemberBenefitWeatherRes;
        boolean isDueCharterMemberBenefitBagRes = VTSCharterMemberBenefitSchedule.isDueCharterMemberBenefitBag(1452L, 445L, 2463L);
        if (isDueCharterMemberBenefitBagRes) score += 2L;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterMemberBenefitHoldMemberRes = VTSCharterMemberBenefitPolicy.routeCharterMemberBenefitHoldMember(units * 1L + 2L, units * 2L + 28L, (units % 2L) == 1L);
        notes = notes + ("," + routeCharterMemberBenefitHoldMemberRes);
        String encodeCharterMemberBenefitLoadRes = VTSCharterMemberBenefitAdapter.encodeCharterMemberBenefitLoad(1158L);
        notes = notes + ("," + encodeCharterMemberBenefitLoadRes);
        long splitCharterMemberBenefitChargeRes = VTSCharterMemberBenefit.splitCharterMemberBenefitCharge(2440L, 1992L, 2993L);
        score += splitCharterMemberBenefitChargeRes;
        String judgeCharterMemberBenefitKioskLadderRes = VTSCharterMemberBenefitPolicy.judgeCharterMemberBenefitKioskLadder(2620L, 1246L);
        notes = notes + ("/" + judgeCharterMemberBenefitKioskLadderRes);
        boolean enforceCharterMemberBenefitLimitRes = VTSCharterMemberBenefit.enforceCharterMemberBenefitLimit(19.8, 53.8, 105.4);
        if (enforceCharterMemberBenefitLimitRes) score += 3L;
        long sampledSumCharterMemberBenefitConnectRes = VTSCharterMemberBenefitJob.sampledSumCharterMemberBenefitConnect(new ArrayList<>(List.of(units * 2L + 7L, units * 1L + 10L, units * 4L + 1L)));
        score += sampledSumCharterMemberBenefitConnectRes;
        String rateCharterMemberBenefitUpgradeScoreRes = VTSCharterMemberBenefitPolicy.rateCharterMemberBenefitUpgradeScore(471L, 2602L, 2273L);
        notes = notes + ("/" + rateCharterMemberBenefitUpgradeScoreRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterMemberBenefitHoldRes = VTSCharterMemberBenefitMapper.digestCharterMemberBenefitHold(units * 2L + 36L, "B2");
        notes = notes + ("," + digestCharterMemberBenefitHoldRes);
        String wrapCharterMemberBenefitBagRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitBag("MANIFEST", 627L);
        notes = notes + ("|" + wrapCharterMemberBenefitBagRes);
        String stampCharterMemberBenefitTowRes = VTSCharterMemberBenefitAuditHook.stampCharterMemberBenefitTow(caseId + "-a", caseId + "-c", units * 1L + 16L, units * 9L + 13L);
        notes = notes + ("|" + stampCharterMemberBenefitTowRes);
        long validateCharterMemberBenefitDeiceMaskRes = VTSCharterMemberBenefitValidator.validateCharterMemberBenefitDeiceMask(2146L, 1395L);
        score += validateCharterMemberBenefitDeiceMaskRes;
        String negotiateCharterMemberBenefitFareRes = VTSCharterMemberBenefitAdapter.negotiateCharterMemberBenefitFare(1296L, "REROUTE");
        notes = notes + (";" + negotiateCharterMemberBenefitFareRes);
        long sampledSumCharterMemberBenefitConnectTowRes = VTSCharterMemberBenefitJob.sampledSumCharterMemberBenefitConnectTow(new ArrayList<>(List.of(units * 6L + 27L, units * 7L + 7L, units * 4L + 30L, units * 9L + 6L, units * 3L + 1L)));
        score += sampledSumCharterMemberBenefitConnectTowRes;
        double delayCompensationCharterMemberBenefitDeiceRes = VTSCharterMemberBenefitCalc.delayCompensationCharterMemberBenefitDeice((double) units * 3.89 + 1.5, (double) units * 3.77 + 3.3, (double) units * 1.3 + 16.5, (double) units * 3.92 + 25.0, (double) units * 2.33 + 3.8);
        score += (long) delayCompensationCharterMemberBenefitDeiceRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterMemberBenefitCrewErrorsRes = VTSCharterMemberBenefitValidator.validateCharterMemberBenefitCrewErrors(units * 9L + 32L, units * 3L + 40L);
        score += validateCharterMemberBenefitCrewErrorsRes;
        String wrapCharterMemberBenefitFuelRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitFuel("TURN", units * 8L + 10L);
        notes = notes + (";" + wrapCharterMemberBenefitFuelRes);
        long longestStreakCharterMemberBenefitConnectRes = VTSCharterMemberBenefitJob.longestStreakCharterMemberBenefitConnect(new ArrayList<>(List.of(31L, 84L, 65L, 13L)), 272L);
        score += longestStreakCharterMemberBenefitConnectRes;
        String stampCharterMemberBenefitSlotRes = VTSCharterMemberBenefitAuditHook.stampCharterMemberBenefitSlot("desk", "ops", 1011L, 1120L);
        notes = notes + ("," + stampCharterMemberBenefitSlotRes);
        String labelCharterMemberBenefitUpliftRes = VTSCharterMemberBenefitMapper.labelCharterMemberBenefitUplift("A1", units * 8L + 29L);
        notes = notes + ("|" + labelCharterMemberBenefitUpliftRes);
        String receiveCharterMemberBenefitGateRes = VTSCharterMemberBenefitHandler.receiveCharterMemberBenefitGate("ramp", 2988L);
        notes = notes + ("|" + receiveCharterMemberBenefitGateRes);
        String gradeCharterMemberBenefitTowScoreRes = VTSCharterMemberBenefitPolicy.gradeCharterMemberBenefitTowScore(1724L, 472L, 2607L);
        notes = notes + (";" + gradeCharterMemberBenefitTowScoreRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterMemberBenefitTailMemberRes = VTSCharterMemberBenefitPolicy.judgeCharterMemberBenefitTailMember(2526L, 773L, true);
        notes = notes + ("/" + judgeCharterMemberBenefitTailMemberRes);
        String wrapCharterMemberBenefitGalleyRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitGalley("CREW", 2356L);
        notes = notes + (";" + wrapCharterMemberBenefitGalleyRes);
        String windowForCharterMemberBenefitRes = VTSCharterMemberBenefit.windowForCharterMemberBenefit(1425L, 2L);
        notes = notes + (";" + windowForCharterMemberBenefitRes);
        String handleCharterMemberBenefitRerouteStrictRes = VTSCharterMemberBenefitHandler.handleCharterMemberBenefitRerouteStrict("slotting", 293L, 37L);
        notes = notes + (";" + handleCharterMemberBenefitRerouteStrictRes);
        boolean screenCharterMemberBenefitSectorRes = VTSCharterMemberBenefitValidator.screenCharterMemberBenefitSector(305L, 72L);
        if (screenCharterMemberBenefitSectorRes) score += 5L;
        String auditCharterMemberBenefitHoldRes = VTSCharterMemberBenefitAuditHook.auditCharterMemberBenefitHold("ops", "agent", 2068L, 1698L);
        notes = notes + ("|" + auditCharterMemberBenefitHoldRes);
        double crewDutyHoursCharterMemberBenefitLoungeRes = VTSCharterMemberBenefitCalc.crewDutyHoursCharterMemberBenefitLounge((double) units * 3.22 + 29.7, (double) units * 2.83 + 7.1, (double) units * 0.62 + 12.7);
        score += (long) crewDutyHoursCharterMemberBenefitLoungeRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterMemberBenefitUpgradeRes = VTSCharterMemberBenefitAuditHook.stampCharterMemberBenefitUpgrade("desk", "desk", 1531L, 2787L);
        notes = notes + ("," + stampCharterMemberBenefitUpgradeRes);
        String respondCharterMemberBenefitFareRes = VTSCharterMemberBenefitHandler.respondCharterMemberBenefitFare("weather", 2703L);
        notes = notes + ("/" + respondCharterMemberBenefitFareRes);
        long envelopeSumCharterMemberBenefitCargoRes = VTSCharterMemberBenefitAdapter.envelopeSumCharterMemberBenefitCargo(new ArrayList<>(List.of(units * 4L + 1L, units * 3L + 20L, units * 3L + 30L)));
        score += envelopeSumCharterMemberBenefitCargoRes;
        String summaryCharterMemberBenefitKioskRes = VTSCharterMemberBenefitMapper.summaryCharterMemberBenefitKiosk(units * 3L + 35L, "B2");
        notes = notes + ("," + summaryCharterMemberBenefitKioskRes);
        double delayCompensationCharterMemberBenefitFareRes = VTSCharterMemberBenefitCalc.delayCompensationCharterMemberBenefitFare((double) units * 1.45 + 29.2, (double) units * 3.54 + 4.4, (double) units * 3.6 + 20.2, (double) units * 3.02 + 1.3, (double) units * 3.7 + 13.8);
        score += (long) delayCompensationCharterMemberBenefitFareRes;
        long nextRunCharterMemberBenefitPalletRes = VTSCharterMemberBenefitSchedule.nextRunCharterMemberBenefitPallet(units * 5L + 34L);
        score += nextRunCharterMemberBenefitPalletRes;
        long reactCharterMemberBenefitConnectWeightRes = VTSCharterMemberBenefitHandler.reactCharterMemberBenefitConnectWeight("use", 1058L, 566L);
        score += reactCharterMemberBenefitConnectWeightRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterMemberBenefitFuelRes = VTSCharterMemberBenefitJob.spreadOfCharterMemberBenefitFuel(new ArrayList<>(List.of(units * 6L + 28L, units * 2L + 19L, units * 8L + 15L, units * 4L + 17L)));
        score += spreadOfCharterMemberBenefitFuelRes;
        String snapshotCharterMemberBenefitDeiceRes = VTSCharterMemberBenefitMapper.snapshotCharterMemberBenefitDeice(units * 5L + 35L, "");
        notes = notes + (";" + snapshotCharterMemberBenefitDeiceRes);
        long carryOverCharterMemberBenefitRes = VTSCharterMemberBenefit.carryOverCharterMemberBenefit(2755L, 2894L, 1257L);
        score += carryOverCharterMemberBenefitRes;
        long grantCharterMemberBenefitWithinRes = VTSCharterMemberBenefit.grantCharterMemberBenefitWithin(1522L, 258L, 942L);
        score += grantCharterMemberBenefitWithinRes;
        long smoothCharterMemberBenefitDemandRes = VTSCharterMemberBenefit.smoothCharterMemberBenefitDemand(new ArrayList<>(List.of(47L, 69L, 60L)));
        score += smoothCharterMemberBenefitDemandRes;
        long envelopeSumCharterMemberBenefitSlottingRes = VTSCharterMemberBenefitAdapter.envelopeSumCharterMemberBenefitSlotting(new ArrayList<>(List.of(units * 7L + 13L, units * 9L + 34L, units * 5L + 12L, units * 3L + 1L)));
        score += envelopeSumCharterMemberBenefitSlottingRes;
        String vetCharterMemberBenefitManifestNotesRes = VTSCharterMemberBenefitValidator.vetCharterMemberBenefitManifestNotes(units * 2L + 5L, units * 1L + 17L);
        notes = notes + (";" + vetCharterMemberBenefitManifestNotesRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterMemberBenefitCrewRes = VTSCharterMemberBenefitMapper.labelCharterMemberBenefitCrew("B2", units * 9L + 4L);
        notes = notes + ("|" + labelCharterMemberBenefitCrewRes);
        long stepsPassedCharterMemberBenefitRes = VTSCharterMemberBenefit.stepsPassedCharterMemberBenefit(units * 6L + 5L, new ArrayList<>(List.of(units * 7L + 8L, units * 3L + 31L, units * 6L + 33L, units * 8L + 22L, units * 3L + 32L)));
        score += stepsPassedCharterMemberBenefitRes;
        String routeCharterMemberBenefitPaxTreeRes = VTSCharterMemberBenefitPolicy.routeCharterMemberBenefitPaxTree(398L, 221L, 647L);
        notes = notes + ("/" + routeCharterMemberBenefitPaxTreeRes);
        String judgeCharterMemberBenefitSlottingMemberRes = VTSCharterMemberBenefitPolicy.judgeCharterMemberBenefitSlottingMember(units * 7L + 20L, units * 7L + 40L, (units % 2L) == 1L);
        notes = notes + ("|" + judgeCharterMemberBenefitSlottingMemberRes);
        String wrapCharterMemberBenefitTurnRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitTurn("??", units * 5L + 18L);
        notes = notes + (";" + wrapCharterMemberBenefitTurnRes);
        String classifyCharterMemberBenefitBagTreeRes = VTSCharterMemberBenefitPolicy.classifyCharterMemberBenefitBagTree(units * 2L + 2L, units * 3L + 6L, units * 2L + 32L);
        notes = notes + ("|" + classifyCharterMemberBenefitBagTreeRes);
        long screenCharterMemberBenefitTowMaskRes = VTSCharterMemberBenefitValidator.screenCharterMemberBenefitTowMask(1666L, 2224L);
        score += screenCharterMemberBenefitTowMaskRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterMemberBenefitUpliftAmountRes = VTSCharterMemberBenefitHandler.absorbCharterMemberBenefitUpliftAmount("expire", units * 5L + 32L, units * 7L + 36L);
        score += absorbCharterMemberBenefitUpliftAmountRes;
        long quoteCharterMemberBenefitPalletWeightRes = VTSCharterMemberBenefit.quoteCharterMemberBenefitPalletWeight(units * 6L + 11L);
        score += quoteCharterMemberBenefitPalletWeightRes;
        double turnBufferMinCharterMemberBenefitCrewRes = VTSCharterMemberBenefitCalc.turnBufferMinCharterMemberBenefitCrew((double) units * 1.74 + 15.0, (double) units * 1.52 + 18.1, (double) units * 0.96 + 4.4, (double) units * 3.4 + 19.6);
        score += (long) turnBufferMinCharterMemberBenefitCrewRes;
        long batchCountCharterMemberBenefitUpliftRes = VTSCharterMemberBenefitJob.batchCountCharterMemberBenefitUplift(new ArrayList<>(List.of(68L, 32L, 33L)), 464L);
        score += batchCountCharterMemberBenefitUpliftRes;
        String classifyCharterMemberBenefitLoadRes = VTSCharterMemberBenefit.classifyCharterMemberBenefitLoad((double) units * 3.23 + 28.5, (double) units * 3.73 + 12.0, (double) units * 3.32 + 14.7);
        notes = notes + (";" + classifyCharterMemberBenefitLoadRes);
        List<Long> tallyBandsCharterMemberBenefitFuelRes = VTSCharterMemberBenefitJob.tallyBandsCharterMemberBenefitFuel(new ArrayList<>(List.of(units * 4L + 20L, units * 7L + 15L, units * 8L + 6L, units * 8L + 33L)));
        score += tallyBandsCharterMemberBenefitFuelRes.size();
        String auditCharterMemberBenefitRes = VTSCharterMemberBenefit.auditCharterMemberBenefit("desk", "agent", 2817L, 31L);
        notes = notes + ("|" + auditCharterMemberBenefitRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterMemberBenefitPushbackRes = VTSCharterMemberBenefitJob.batchCountCharterMemberBenefitPushback(new ArrayList<>(List.of(8L, 76L, 25L, 83L)), 2740L);
        score += batchCountCharterMemberBenefitPushbackRes;
        String viewCharterMemberBenefitLoadRes = VTSCharterMemberBenefitMapper.viewCharterMemberBenefitLoad(units * 7L + 17L, "A1");
        notes = notes + ("/" + viewCharterMemberBenefitLoadRes);
        long rankCharterMemberBenefitRes = VTSCharterMemberBenefit.rankCharterMemberBenefit(434L, 1153L, 1709L, true);
        score += rankCharterMemberBenefitRes;
        long collapseRepeatsCharterMemberBenefitPushbackRes = VTSCharterMemberBenefitJob.collapseRepeatsCharterMemberBenefitPushback(new ArrayList<>(List.of(units * 7L + 25L, units * 7L + 16L, units * 5L + 4L, units * 1L + 8L, units * 3L + 38L)));
        score += collapseRepeatsCharterMemberBenefitPushbackRes;
        String exportCharterMemberBenefitMileageRes = VTSCharterMemberBenefitMapper.exportCharterMemberBenefitMileage(units * 4L + 36L, "");
        notes = notes + ("," + exportCharterMemberBenefitMileageRes);
        boolean withinLimitCharterMemberBenefitRes = VTSCharterMemberBenefit.withinLimitCharterMemberBenefit((double) units * 1.64 + 11.9, (double) units * 3.06 + 10.9, (double) units * 0.97 + 25.7);
        if (withinLimitCharterMemberBenefitRes) score += 2L;
        String windowNowCharterMemberBenefitSectorRes = VTSCharterMemberBenefitSchedule.windowNowCharterMemberBenefitSector(2289L, 2952L);
        notes = notes + ("/" + windowNowCharterMemberBenefitSectorRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterMemberBenefitGalleyRes = VTSCharterMemberBenefitJob.tallyBandsCharterMemberBenefitGalley(new ArrayList<>(List.of(units * 5L + 9L, units * 5L + 31L, units * 6L + 20L, units * 2L + 37L, units * 9L + 20L)));
        score += tallyBandsCharterMemberBenefitGalleyRes.size();
        long inspectCharterMemberBenefitSlottingErrorsRes = VTSCharterMemberBenefitValidator.inspectCharterMemberBenefitSlottingErrors(units * 8L + 19L, units * 3L + 18L);
        score += inspectCharterMemberBenefitSlottingErrorsRes;
        long spreadOfCharterMemberBenefitBlockRes = VTSCharterMemberBenefitJob.spreadOfCharterMemberBenefitBlock(new ArrayList<>(List.of(units * 1L + 14L, units * 5L + 5L, units * 4L + 29L)));
        score += spreadOfCharterMemberBenefitBlockRes;
        double delayCompensationCharterMemberBenefitBagRes = VTSCharterMemberBenefitCalc.delayCompensationCharterMemberBenefitBag((double) units * 1.89 + 10.8, (double) units * 1.01 + 29.3, (double) units * 3.95 + 17.6, (double) units * 3.38 + 8.8, (double) units * 2.9 + 15.4);
        score += (long) delayCompensationCharterMemberBenefitBagRes;
        String judgeCharterMemberBenefitFareLadderRes = VTSCharterMemberBenefitPolicy.judgeCharterMemberBenefitFareLadder(1193L, 81L);
        notes = notes + ("," + judgeCharterMemberBenefitFareLadderRes);
        String reactCharterMemberBenefitUpliftRes = VTSCharterMemberBenefitHandler.reactCharterMemberBenefitUplift("unknown", units * 5L + 23L);
        notes = notes + ("|" + reactCharterMemberBenefitUpliftRes);
        long bestOfferCharterMemberBenefitRes = VTSCharterMemberBenefit.bestOfferCharterMemberBenefit(1548L, 1746L, false);
        score += bestOfferCharterMemberBenefitRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterMemberBenefitConnectTreeRes = VTSCharterMemberBenefitPolicy.rateCharterMemberBenefitConnectTree(units * 1L + 5L, units * 7L + 14L, units * 7L + 35L);
        notes = notes + ("," + rateCharterMemberBenefitConnectTreeRes);
        String absorbCharterMemberBenefitGalleyStrictRes = VTSCharterMemberBenefitHandler.absorbCharterMemberBenefitGalleyStrict("mileage", 1938L, 19L);
        notes = notes + ("|" + absorbCharterMemberBenefitGalleyStrictRes);
        List<Long> chunkByLoadCharterMemberBenefitLoungeRes = VTSCharterMemberBenefitJob.chunkByLoadCharterMemberBenefitLounge(new ArrayList<>(List.of(units * 1L + 36L, units * 5L + 17L, units * 7L + 28L, units * 6L + 11L)), units * 1L + 1L);
        score += chunkByLoadCharterMemberBenefitLoungeRes.size();
        String wrapCharterMemberBenefitGalleyStandRes = VTSCharterMemberBenefitAdapter.wrapCharterMemberBenefitGalleyStand("LOUNGE", units * 6L + 2L);
        notes = notes + ("," + wrapCharterMemberBenefitGalleyStandRes);
        long decodeCharterMemberBenefitSectorRes = VTSCharterMemberBenefitAdapter.decodeCharterMemberBenefitSector("ACTIVE");
        score += decodeCharterMemberBenefitSectorRes;
        long reactCharterMemberBenefitApronAmountRes = VTSCharterMemberBenefitHandler.reactCharterMemberBenefitApronAmount("expire", units * 2L + 16L, units * 7L + 15L);
        score += reactCharterMemberBenefitApronAmountRes;
        double reserveFuelKgCharterMemberBenefitCabinRes = VTSCharterMemberBenefitCalc.reserveFuelKgCharterMemberBenefitCabin((double) units * 0.78 + 11.8, (double) units * 1.86 + 9.8, (double) units * 3.24 + 16.2);
        score += (long) reserveFuelKgCharterMemberBenefitCabinRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterMemberBenefitOutlookRes = VTSCharterMemberBenefit.trendCharterMemberBenefitOutlook(new ArrayList<>(List.of(83L, 61L, 66L)), 1943L);
        score += trendCharterMemberBenefitOutlookRes;
        List<Long> chunkByLoadCharterMemberBenefitCargoRes = VTSCharterMemberBenefitJob.chunkByLoadCharterMemberBenefitCargo(new ArrayList<>(List.of(81L, 64L, 49L, 13L, 62L)), 2395L);
        score += chunkByLoadCharterMemberBenefitCargoRes.size();
        String exportCharterMemberBenefitRampRes = VTSCharterMemberBenefitMapper.exportCharterMemberBenefitRamp(units * 6L + 22L, "");
        notes = notes + ("|" + exportCharterMemberBenefitRampRes);
        List<Long> spreadCharterMemberBenefitRes = VTSCharterMemberBenefit.spreadCharterMemberBenefit(184L, new ArrayList<>(List.of(63L, 10L, 38L)));
        score += spreadCharterMemberBenefitRes.size();
        String screenCharterMemberBenefitPaxVerdictRes = VTSCharterMemberBenefitValidator.screenCharterMemberBenefitPaxVerdict(1540L, 177L);
        notes = notes + (";" + screenCharterMemberBenefitPaxVerdictRes);
        long nearestCharterMemberBenefitPointRes = VTSCharterMemberBenefit.nearestCharterMemberBenefitPoint(996L, new ArrayList<>(List.of(74L, 59L, 73L)));
        score += nearestCharterMemberBenefitPointRes;
        long longestStreakCharterMemberBenefitRadarRes = VTSCharterMemberBenefitJob.longestStreakCharterMemberBenefitRadar(new ArrayList<>(List.of(units * 3L + 30L, units * 6L + 16L, units * 6L + 32L, units * 3L + 8L, units * 4L + 24L)), units * 2L + 21L);
        score += longestStreakCharterMemberBenefitRadarRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long interpolateCharterMemberBenefitRes = VTSCharterMemberBenefit.interpolateCharterMemberBenefit(units * 3L + 19L);
        score += interpolateCharterMemberBenefitRes;
        double ancillaryShareCharterMemberBenefitSectorRes = VTSCharterMemberBenefitCalc.ancillaryShareCharterMemberBenefitSector((double) units * 1.89 + 9.6, (double) units * 3.8 + 3.8);
        score += (long) ancillaryShareCharterMemberBenefitSectorRes;
        String checkpointCharterMemberBenefitDispatchRes = VTSCharterMemberBenefitAuditHook.checkpointCharterMemberBenefitDispatch("batch", 1689L);
        notes = notes + ("," + checkpointCharterMemberBenefitDispatchRes);
        long envelopeSumCharterMemberBenefitSlottingWeatherRes = VTSCharterMemberBenefitAdapter.envelopeSumCharterMemberBenefitSlottingWeather(new ArrayList<>(List.of(units * 3L + 12L, units * 4L + 31L, units * 4L + 38L, units * 2L + 2L)));
        score += envelopeSumCharterMemberBenefitSlottingWeatherRes;
        String validateCharterMemberBenefitTowVerdictRes = VTSCharterMemberBenefitValidator.validateCharterMemberBenefitTowVerdict(units * 1L + 5L, units * 9L + 1L);
        notes = notes + ("/" + validateCharterMemberBenefitTowVerdictRes);
        boolean isDueCharterMemberBenefitPalletRes = VTSCharterMemberBenefitSchedule.isDueCharterMemberBenefitPallet(384L, 377L, 1564L);
        if (isDueCharterMemberBenefitPalletRes) score += 9L;
        String screenCharterMemberBenefitCrewVerdictRes = VTSCharterMemberBenefitValidator.screenCharterMemberBenefitCrewVerdict(2161L, 640L);
        notes = notes + ("/" + screenCharterMemberBenefitCrewVerdictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterMemberBenefit review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCharterMemberBenefitReferenceRes = VTSCharterMemberBenefit.luhnCharterMemberBenefitReference(351L);
        score += luhnCharterMemberBenefitReferenceRes;
        long spreadOfCharterMemberBenefitHangarRes = VTSCharterMemberBenefitJob.spreadOfCharterMemberBenefitHangar(new ArrayList<>(List.of(units * 4L + 28L, units * 5L + 15L, units * 8L + 37L)));
        score += spreadOfCharterMemberBenefitHangarRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterMemberBenefit(String caseId, long units) {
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
