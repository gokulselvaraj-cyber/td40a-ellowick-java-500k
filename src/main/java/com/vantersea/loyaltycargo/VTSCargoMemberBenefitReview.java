package com.vantersea.loyaltycargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoMemberBenefit: runs every rule and layer of the entity in steps. */
public final class VTSCargoMemberBenefitReview {
    private VTSCargoMemberBenefitReview() {}

    // CargoMemberBenefit review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoMemberBenefitUpgradeRes = VTSCargoMemberBenefitMapper.exportCargoMemberBenefitUpgrade("A1", units * 6L + 16L);
        notes = notes + ("|" + exportCargoMemberBenefitUpgradeRes);
        long missedRunsCargoMemberBenefitRerouteRes = VTSCargoMemberBenefitSchedule.missedRunsCargoMemberBenefitReroute(units * 4L + 6L, units * 3L + 4L);
        score += missedRunsCargoMemberBenefitRerouteRes;
        double turnBufferMinCargoMemberBenefitMileageRes = VTSCargoMemberBenefitCalc.turnBufferMinCargoMemberBenefitMileage((double) units * 1.37 + 6.4, (double) units * 3.67 + 16.5, (double) units * 0.53 + 2.8, (double) units * 0.55 + 27.1);
        score += (long) turnBufferMinCargoMemberBenefitMileageRes;
        long excessCargoMemberBenefitMileageRes = VTSCargoMemberBenefitJob.excessCargoMemberBenefitMileage(new ArrayList<>(List.of(units * 4L + 3L, units * 2L + 31L, units * 1L + 11L, units * 8L + 9L)), units * 3L + 13L);
        score += excessCargoMemberBenefitMileageRes;
        long unmatchedCargoMemberBenefitRes = VTSCargoMemberBenefit.unmatchedCargoMemberBenefit(new ArrayList<>(List.of(19L, 45L, 37L, 39L)), new ArrayList<>(List.of(60L, 80L, 41L, 82L, 16L)), 2228L);
        score += unmatchedCargoMemberBenefitRes;
        long decodeCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitAdapter.decodeCargoMemberBenefitPushback("BLOCK");
        score += decodeCargoMemberBenefitPushbackRes;
        long missedRunsCargoMemberBenefitTaxiRes = VTSCargoMemberBenefitSchedule.missedRunsCargoMemberBenefitTaxi(units * 1L + 5L, units * 4L + 3L);
        score += missedRunsCargoMemberBenefitTaxiRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoMemberBenefitRes = VTSCargoMemberBenefit.stampCargoMemberBenefit(caseId + "-b", caseId + "-d", units * 1L + 33L, units * 5L + 25L);
        notes = notes + ("," + stampCargoMemberBenefitRes);
        String calendarCargoMemberBenefitRes = VTSCargoMemberBenefit.calendarCargoMemberBenefit(22L, 0L);
        notes = notes + ("|" + calendarCargoMemberBenefitRes);
        boolean canProcessCargoMemberBenefitRes = VTSCargoMemberBenefit.canProcessCargoMemberBenefit(961L, 1941L, 1374L);
        if (canProcessCargoMemberBenefitRes) score += 1L;
        long spreadOfCargoMemberBenefitSlotRes = VTSCargoMemberBenefitJob.spreadOfCargoMemberBenefitSlot(new ArrayList<>(List.of(units * 2L + 24L, units * 3L + 12L, units * 4L + 40L, units * 8L + 10L, units * 1L + 32L)));
        score += spreadOfCargoMemberBenefitSlotRes;
        long absorbCargoMemberBenefitBoardingAmountRes = VTSCargoMemberBenefitHandler.absorbCargoMemberBenefitBoardingAmount("unknown", 2690L, 1236L);
        score += absorbCargoMemberBenefitBoardingAmountRes;
        double delayCompensationCargoMemberBenefitRerouteRes = VTSCargoMemberBenefitCalc.delayCompensationCargoMemberBenefitReroute((double) units * 1.28 + 14.4, (double) units * 3.75 + 9.9, (double) units * 2.45 + 12.0, (double) units * 1.9 + 23.1, (double) units * 0.9 + 6.7);
        score += (long) delayCompensationCargoMemberBenefitRerouteRes;
        long screenCargoMemberBenefitTailErrorsRes = VTSCargoMemberBenefitValidator.screenCargoMemberBenefitTailErrors(1295L, 510L);
        score += screenCargoMemberBenefitTailErrorsRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoMemberBenefitSlotRes = VTSCargoMemberBenefitMapper.digestCargoMemberBenefitSlot("A1", units * 9L + 21L);
        notes = notes + ("|" + digestCargoMemberBenefitSlotRes);
        long batchCountCargoMemberBenefitStandRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitStand(new ArrayList<>(List.of(37L, 6L, 63L)), 1997L);
        score += batchCountCargoMemberBenefitStandRes;
        long longestStreakCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitJob.longestStreakCargoMemberBenefitDispatch(new ArrayList<>(List.of(66L, 77L, 14L)), 1499L);
        score += longestStreakCargoMemberBenefitDispatchRes;
        boolean checkCargoMemberBenefitHoldOkRes = VTSCargoMemberBenefitValidator.checkCargoMemberBenefitHoldOk(units * 6L + 1L, units * 8L + 13L);
        if (checkCargoMemberBenefitHoldOkRes) score += 5L;
        boolean checkCargoMemberBenefitBoardingOkRes = VTSCargoMemberBenefitValidator.checkCargoMemberBenefitBoardingOk(2731L, 560L);
        if (checkCargoMemberBenefitBoardingOkRes) score += 4L;
        double yieldPerMileCargoMemberBenefitWeatherRes = VTSCargoMemberBenefitCalc.yieldPerMileCargoMemberBenefitWeather((double) units * 3.78 + 29.4, (double) units * 3.42 + 2.7);
        score += (long) yieldPerMileCargoMemberBenefitWeatherRes;
        boolean reactCargoMemberBenefitDeiceAcceptsRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitDeiceAccepts("upgrade", units * 3L + 6L, units * 9L + 20L);
        if (reactCargoMemberBenefitDeiceAcceptsRes) score += 4L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoMemberBenefitTaxiTreeRes = VTSCargoMemberBenefitPolicy.rateCargoMemberBenefitTaxiTree(2340L, 441L, 2335L);
        notes = notes + ("," + rateCargoMemberBenefitTaxiTreeRes);
        String encodeCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitAdapter.encodeCargoMemberBenefitDispatch(1690L);
        notes = notes + (";" + encodeCargoMemberBenefitDispatchRes);
        List<Long> chunkByLoadCargoMemberBenefitPaxRes = VTSCargoMemberBenefitJob.chunkByLoadCargoMemberBenefitPax(new ArrayList<>(List.of(units * 3L + 7L, units * 7L + 26L, units * 4L + 4L)), units * 5L + 5L);
        score += chunkByLoadCargoMemberBenefitPaxRes.size();
        long runningBalanceCargoMemberBenefitHoldRes = VTSCargoMemberBenefitJob.runningBalanceCargoMemberBenefitHold(new ArrayList<>(List.of(units * 6L + 24L, units * 8L + 39L, units * 1L + 21L, units * 8L + 13L)), units * 3L + 39L);
        score += runningBalanceCargoMemberBenefitHoldRes;
        long rankCargoMemberBenefitRes = VTSCargoMemberBenefit.rankCargoMemberBenefit(units * 8L + 3L, units * 2L + 7L, units * 6L + 39L, (units % 2L) == 0L);
        score += rankCargoMemberBenefitRes;
        String screenCargoMemberBenefitTailVerdictRes = VTSCargoMemberBenefitValidator.screenCargoMemberBenefitTailVerdict(units * 7L + 4L, units * 5L + 26L);
        notes = notes + ("/" + screenCargoMemberBenefitTailVerdictRes);
        boolean validateCargoMemberBenefitCargoOkRes = VTSCargoMemberBenefitValidator.validateCargoMemberBenefitCargoOk(units * 6L + 19L, units * 9L + 10L);
        if (validateCargoMemberBenefitCargoOkRes) score += 6L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoMemberBenefitKioskRes = VTSCargoMemberBenefitJob.runningBalanceCargoMemberBenefitKiosk(new ArrayList<>(List.of(63L, 70L, 37L, 65L)), 339L);
        score += runningBalanceCargoMemberBenefitKioskRes;
        String negotiateCargoMemberBenefitLoadRes = VTSCargoMemberBenefitAdapter.negotiateCargoMemberBenefitLoad(1730L, "WEATHER");
        notes = notes + (";" + negotiateCargoMemberBenefitLoadRes);
        String negotiateCargoMemberBenefitManifestRes = VTSCargoMemberBenefitAdapter.negotiateCargoMemberBenefitManifest(505L, "TAXI");
        notes = notes + ("|" + negotiateCargoMemberBenefitManifestRes);
        String digestCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitMapper.digestCargoMemberBenefitPushback(units * 2L + 29L, "B2");
        notes = notes + ("|" + digestCargoMemberBenefitPushbackRes);
        long batchCountCargoMemberBenefitStandSlotRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitStandSlot(new ArrayList<>(List.of(65L, 55L, 85L, 73L, 76L)), 71L);
        score += batchCountCargoMemberBenefitStandSlotRes;
        String labelCargoMemberBenefitUpliftRes = VTSCargoMemberBenefitMapper.labelCargoMemberBenefitUplift(units * 7L + 30L, "A1");
        notes = notes + ("," + labelCargoMemberBenefitUpliftRes);
        long approvalForCargoMemberBenefitRes = VTSCargoMemberBenefit.approvalForCargoMemberBenefit(units * 3L + 5L, units * 4L + 5L);
        score += approvalForCargoMemberBenefitRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoMemberBenefitApronScoreRes = VTSCargoMemberBenefitPolicy.classifyCargoMemberBenefitApronScore(2428L, 329L, 395L);
        notes = notes + ("/" + classifyCargoMemberBenefitApronScoreRes);
        long validateCargoMemberBenefitCouponMaskRes = VTSCargoMemberBenefitValidator.validateCargoMemberBenefitCouponMask(2189L, 2842L);
        score += validateCargoMemberBenefitCouponMaskRes;
        long nextOpenDayCargoMemberBenefitApronRes = VTSCargoMemberBenefitSchedule.nextOpenDayCargoMemberBenefitApron(2347L, new ArrayList<>(List.of(62L, 49L, 10L, 8L)));
        score += nextOpenDayCargoMemberBenefitApronRes;
        long delayCargoMemberBenefitRetryRes = VTSCargoMemberBenefit.delayCargoMemberBenefitRetry(1761L, 2891L, 1219L);
        score += delayCargoMemberBenefitRetryRes;
        long nextRunCargoMemberBenefitCargoRes = VTSCargoMemberBenefitSchedule.nextRunCargoMemberBenefitCargo(units * 7L + 13L);
        score += nextRunCargoMemberBenefitCargoRes;
        long batchCountCargoMemberBenefitBagRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitBag(new ArrayList<>(List.of(10L, 12L, 27L, 8L, 74L)), 2061L);
        score += batchCountCargoMemberBenefitBagRes;
        long vetCargoMemberBenefitRadarMaskRes = VTSCargoMemberBenefitValidator.vetCargoMemberBenefitRadarMask(units * 6L + 18L, units * 4L + 33L);
        score += vetCargoMemberBenefitRadarMaskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoMemberBenefitSectorLadderRes = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitSectorLadder(units * 3L + 2L, units * 4L + 20L);
        notes = notes + ("," + judgeCargoMemberBenefitSectorLadderRes);
        double yieldPerMileCargoMemberBenefitApronRes = VTSCargoMemberBenefitCalc.yieldPerMileCargoMemberBenefitApron((double) units * 0.77 + 13.7, (double) units * 1.78 + 12.4);
        score += (long) yieldPerMileCargoMemberBenefitApronRes;
        double reserveFuelKgCargoMemberBenefitApronRes = VTSCargoMemberBenefitCalc.reserveFuelKgCargoMemberBenefitApron((double) units * 2.29 + 13.7, (double) units * 0.67 + 14.9, (double) units * 2.35 + 27.9);
        score += (long) reserveFuelKgCargoMemberBenefitApronRes;
        String reactCargoMemberBenefitCouponRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitCoupon("use", 818L);
        notes = notes + (";" + reactCargoMemberBenefitCouponRes);
        double bagExcessFeeCargoMemberBenefitBagRes = VTSCargoMemberBenefitCalc.bagExcessFeeCargoMemberBenefitBag((double) units * 2.49 + 6.5, (double) units * 1.28 + 9.0, (double) units * 2.99 + 22.8, (double) units * 2.11 + 4.2);
        score += (long) bagExcessFeeCargoMemberBenefitBagRes;
        String labelCargoMemberBenefitUpgradeRes = VTSCargoMemberBenefitMapper.labelCargoMemberBenefitUpgrade("", units * 2L + 27L);
        notes = notes + ("|" + labelCargoMemberBenefitUpgradeRes);
        boolean isEligibleCargoMemberBenefitRes = VTSCargoMemberBenefit.isEligibleCargoMemberBenefit(units * 7L + 11L, units * 1L + 23L, units * 1L + 20L);
        if (isEligibleCargoMemberBenefitRes) score += 6L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoMemberBenefitTurnRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitTurn(new ArrayList<>(List.of(13L, 68L, 46L, 74L, 2L)), 1605L);
        score += batchCountCargoMemberBenefitTurnRes;
        String wrapCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitAdapter.wrapCargoMemberBenefitDispatch("??", 2852L);
        notes = notes + (";" + wrapCargoMemberBenefitDispatchRes);
        long headroomCargoMemberBenefitRes = VTSCargoMemberBenefit.headroomCargoMemberBenefit(units * 4L + 36L, units * 6L + 14L);
        score += headroomCargoMemberBenefitRes;
        String inspectCargoMemberBenefitManifestVerdictRes = VTSCargoMemberBenefitValidator.inspectCargoMemberBenefitManifestVerdict(units * 3L + 18L, units * 3L + 15L);
        notes = notes + ("/" + inspectCargoMemberBenefitManifestVerdictRes);
        long receiveCargoMemberBenefitHangarWeightRes = VTSCargoMemberBenefitHandler.receiveCargoMemberBenefitHangarWeight("expire", 1455L, 1329L);
        score += receiveCargoMemberBenefitHangarWeightRes;
        double delayCompensationCargoMemberBenefitHangarRes = VTSCargoMemberBenefitCalc.delayCompensationCargoMemberBenefitHangar((double) units * 3.3 + 17.9, (double) units * 2.22 + 16.7, (double) units * 3.1 + 8.5, (double) units * 3.45 + 16.3, (double) units * 2.3 + 28.2);
        score += (long) delayCompensationCargoMemberBenefitHangarRes;
        String wrapCargoMemberBenefitStandRes = VTSCargoMemberBenefitAdapter.wrapCargoMemberBenefitStand("TOW", units * 3L + 22L);
        notes = notes + (";" + wrapCargoMemberBenefitStandRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitSchedule.nextOpenDayCargoMemberBenefitPushback(229L, new ArrayList<>(List.of(26L, 39L, 55L)));
        score += nextOpenDayCargoMemberBenefitPushbackRes;
        String respondCargoMemberBenefitStandRes = VTSCargoMemberBenefitHandler.respondCargoMemberBenefitStand("revoke", units * 1L + 10L);
        notes = notes + ("/" + respondCargoMemberBenefitStandRes);
        long inspectCargoMemberBenefitLoadMaskRes = VTSCargoMemberBenefitValidator.inspectCargoMemberBenefitLoadMask(1750L, 2122L);
        score += inspectCargoMemberBenefitLoadMaskRes;
        long reactCargoMemberBenefitDeiceAmountRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitDeiceAmount("expire", units * 3L + 31L, units * 7L + 31L);
        score += reactCargoMemberBenefitDeiceAmountRes;
        long priceCargoMemberBenefitMealFactorRes = VTSCargoMemberBenefit.priceCargoMemberBenefitMealFactor(411L);
        score += priceCargoMemberBenefitMealFactorRes;
        double tripFuelKgCargoMemberBenefitBagRes = VTSCargoMemberBenefitCalc.tripFuelKgCargoMemberBenefitBag((double) units * 1.18 + 3.4, (double) units * 3.58 + 11.1, (double) units * 0.65 + 7.7, (double) units * 0.58 + 22.0);
        score += (long) tripFuelKgCargoMemberBenefitBagRes;
        long runningBalanceCargoMemberBenefitHangarRes = VTSCargoMemberBenefitJob.runningBalanceCargoMemberBenefitHangar(new ArrayList<>(List.of(46L, 38L, 7L)), 346L);
        score += runningBalanceCargoMemberBenefitHangarRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCargoMemberBenefitLoungeAmountRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitLoungeAmount("crew", units * 7L + 40L, units * 2L + 13L);
        score += reactCargoMemberBenefitLoungeAmountRes;
        long reactCargoMemberBenefitBeltAmountRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitBeltAmount("use", 96L, 1284L);
        score += reactCargoMemberBenefitBeltAmountRes;
        double bagExcessFeeCargoMemberBenefitMealRes = VTSCargoMemberBenefitCalc.bagExcessFeeCargoMemberBenefitMeal((double) units * 2.92 + 23.2, (double) units * 2.25 + 7.7, (double) units * 3.53 + 25.1, (double) units * 3.64 + 29.4);
        score += (long) bagExcessFeeCargoMemberBenefitMealRes;
        long nextOpenDayCargoMemberBenefitCabinRes = VTSCargoMemberBenefitSchedule.nextOpenDayCargoMemberBenefitCabin(262L, new ArrayList<>(List.of(3L, 3L, 61L)));
        score += nextOpenDayCargoMemberBenefitCabinRes;
        String gradeCargoMemberBenefitTowTreeRes = VTSCargoMemberBenefitPolicy.gradeCargoMemberBenefitTowTree(units * 6L + 2L, units * 1L + 37L, units * 9L + 30L);
        notes = notes + (";" + gradeCargoMemberBenefitTowTreeRes);
        String summaryCargoMemberBenefitFuelRes = VTSCargoMemberBenefitMapper.summaryCargoMemberBenefitFuel(units * 1L + 34L, "");
        notes = notes + ("," + summaryCargoMemberBenefitFuelRes);
        long collapseRepeatsCargoMemberBenefitRampRes = VTSCargoMemberBenefitJob.collapseRepeatsCargoMemberBenefitRamp(new ArrayList<>(List.of(units * 3L + 17L, units * 9L + 8L, units * 5L + 29L)));
        score += collapseRepeatsCargoMemberBenefitRampRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoMemberBenefitPalletRes = VTSCargoMemberBenefitAuditHook.checkpointCargoMemberBenefitPallet("ops", 2179L);
        notes = notes + (";" + checkpointCargoMemberBenefitPalletRes);
        String classifyCargoMemberBenefitUpgradeTreeRes = VTSCargoMemberBenefitPolicy.classifyCargoMemberBenefitUpgradeTree(894L, 2578L, 2391L);
        notes = notes + (";" + classifyCargoMemberBenefitUpgradeTreeRes);
        String exportCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitMapper.exportCargoMemberBenefitPushback("B2", units * 7L + 8L);
        notes = notes + ("/" + exportCargoMemberBenefitPushbackRes);
        String checkpointCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitAuditHook.checkpointCargoMemberBenefitPushback("desk", 655L);
        notes = notes + ("|" + checkpointCargoMemberBenefitPushbackRes);
        String classifyCargoMemberBenefitSlotLadderRes = VTSCargoMemberBenefitPolicy.classifyCargoMemberBenefitSlotLadder(2087L, 396L);
        notes = notes + ("/" + classifyCargoMemberBenefitSlotLadderRes);
        long countSwitchesCargoMemberBenefitRes = VTSCargoMemberBenefit.countSwitchesCargoMemberBenefit(new ArrayList<>(List.of(units * 1L + 21L, units * 3L + 37L, units * 2L + 29L)));
        score += countSwitchesCargoMemberBenefitRes;
        String respondCargoMemberBenefitMileageStrictRes = VTSCargoMemberBenefitHandler.respondCargoMemberBenefitMileageStrict("slot", 1392L, 14L);
        notes = notes + ("|" + respondCargoMemberBenefitMileageStrictRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareCargoMemberBenefitRes = VTSCargoMemberBenefit.fairShareCargoMemberBenefit(1195L, 1398L);
        score += fairShareCargoMemberBenefitRes;
        String viewCargoMemberBenefitFareRes = VTSCargoMemberBenefitMapper.viewCargoMemberBenefitFare("A1", units * 3L + 7L);
        notes = notes + ("|" + viewCargoMemberBenefitFareRes);
        long trimmedAverageCargoMemberBenefitRes = VTSCargoMemberBenefit.trimmedAverageCargoMemberBenefit(new ArrayList<>(List.of(13L, 87L, 46L, 31L)), new ArrayList<>(List.of(88L, 32L, 20L, 53L)));
        score += trimmedAverageCargoMemberBenefitRes;
        long vetCargoMemberBenefitManifestErrorsRes = VTSCargoMemberBenefitValidator.vetCargoMemberBenefitManifestErrors(units * 5L + 3L, units * 7L + 14L);
        score += vetCargoMemberBenefitManifestErrorsRes;
        long envelopeSumCargoMemberBenefitConnectRes = VTSCargoMemberBenefitAdapter.envelopeSumCargoMemberBenefitConnect(new ArrayList<>(List.of(units * 2L + 35L, units * 8L + 9L, units * 1L + 4L)));
        score += envelopeSumCargoMemberBenefitConnectRes;
        long vetCargoMemberBenefitCouponMaskRes = VTSCargoMemberBenefitValidator.vetCargoMemberBenefitCouponMask(units * 5L + 11L, units * 4L + 24L);
        score += vetCargoMemberBenefitCouponMaskRes;
        double bagExcessFeeCargoMemberBenefitFuelRes = VTSCargoMemberBenefitCalc.bagExcessFeeCargoMemberBenefitFuel((double) units * 1.57 + 20.2, (double) units * 3.0 + 25.0, (double) units * 3.35 + 21.2, (double) units * 0.86 + 24.7);
        score += (long) bagExcessFeeCargoMemberBenefitFuelRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingCargoMemberBenefitRes = VTSCargoMemberBenefit.pointsLoadingCargoMemberBenefit(1667L, 922L);
        score += pointsLoadingCargoMemberBenefitRes;
        long accrueLateCargoMemberBenefitRes = VTSCargoMemberBenefit.accrueLateCargoMemberBenefit(units * 9L + 33L, units * 5L + 8L);
        score += accrueLateCargoMemberBenefitRes;
        String rateCargoMemberBenefitFuelScoreRes = VTSCargoMemberBenefitPolicy.rateCargoMemberBenefitFuelScore(1771L, 2111L, 688L);
        notes = notes + ("|" + rateCargoMemberBenefitFuelScoreRes);
        long sampledSumCargoMemberBenefitMileageRes = VTSCargoMemberBenefitJob.sampledSumCargoMemberBenefitMileage(new ArrayList<>(List.of(units * 5L + 2L, units * 3L + 38L, units * 4L + 6L, units * 5L + 31L, units * 9L + 3L)));
        score += sampledSumCargoMemberBenefitMileageRes;
        double turnBufferMinCargoMemberBenefitApronRes = VTSCargoMemberBenefitCalc.turnBufferMinCargoMemberBenefitApron((double) units * 0.56 + 3.8, (double) units * 3.48 + 2.3, (double) units * 1.99 + 20.1, (double) units * 1.52 + 25.2);
        score += (long) turnBufferMinCargoMemberBenefitApronRes;
        long nextRunCargoMemberBenefitRampRes = VTSCargoMemberBenefitSchedule.nextRunCargoMemberBenefitRamp(1838L);
        score += nextRunCargoMemberBenefitRampRes;
        String wrapCargoMemberBenefitUpgradeRes = VTSCargoMemberBenefitAdapter.wrapCargoMemberBenefitUpgrade("BOARDING", 1250L);
        notes = notes + ("," + wrapCargoMemberBenefitUpgradeRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkDigitCargoMemberBenefitRes = VTSCargoMemberBenefit.checkDigitCargoMemberBenefit(1435L);
        score += checkDigitCargoMemberBenefitRes;
        long locateCargoMemberBenefitTwinRes = VTSCargoMemberBenefit.locateCargoMemberBenefitTwin(new ArrayList<>(List.of(22L, 88L, 13L, 56L, 36L)), 363L, 2796L);
        score += locateCargoMemberBenefitTwinRes;
        String screenCargoMemberBenefitMileageVerdictRes = VTSCargoMemberBenefitValidator.screenCargoMemberBenefitMileageVerdict(units * 2L + 28L, units * 1L + 13L);
        notes = notes + ("|" + screenCargoMemberBenefitMileageVerdictRes);
        long forecastCargoMemberBenefitRecentRes = VTSCargoMemberBenefit.forecastCargoMemberBenefitRecent(new ArrayList<>(List.of(81L, 88L, 8L, 1L)));
        score += forecastCargoMemberBenefitRecentRes;
        double yieldPerMileCargoMemberBenefitTaxiRes = VTSCargoMemberBenefitCalc.yieldPerMileCargoMemberBenefitTaxi((double) units * 3.41 + 2.6, (double) units * 0.72 + 21.0);
        score += (long) yieldPerMileCargoMemberBenefitTaxiRes;
        String trailCargoMemberBenefitSectorRes = VTSCargoMemberBenefitAuditHook.trailCargoMemberBenefitSector("agent", "batch", 2447L, 2655L);
        notes = notes + ("," + trailCargoMemberBenefitSectorRes);
        String negotiateCargoMemberBenefitSlottingRes = VTSCargoMemberBenefitAdapter.negotiateCargoMemberBenefitSlotting(2469L, "TAXI");
        notes = notes + ("," + negotiateCargoMemberBenefitSlottingRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoMemberBenefitUpgradeRes = VTSCargoMemberBenefitJob.chunkByLoadCargoMemberBenefitUpgrade(new ArrayList<>(List.of(units * 5L + 22L, units * 4L + 40L, units * 2L + 12L, units * 4L + 23L, units * 1L + 19L)), units * 5L + 29L);
        score += chunkByLoadCargoMemberBenefitUpgradeRes.size();
        long batchCountCargoMemberBenefitTailRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitTail(new ArrayList<>(List.of(30L, 26L, 65L)), 1632L);
        score += batchCountCargoMemberBenefitTailRes;
        String reactCargoMemberBenefitTaxiRes = VTSCargoMemberBenefitHandler.reactCargoMemberBenefitTaxi("unknown", units * 1L + 24L);
        notes = notes + ("|" + reactCargoMemberBenefitTaxiRes);
        String stampCargoMemberBenefitRampRes = VTSCargoMemberBenefitAuditHook.stampCargoMemberBenefitRamp("ops", "agent", 991L, 604L);
        notes = notes + ("/" + stampCargoMemberBenefitRampRes);
        long validateCargoMemberBenefitTailErrorsRes = VTSCargoMemberBenefitValidator.validateCargoMemberBenefitTailErrors(1503L, 930L);
        score += validateCargoMemberBenefitTailErrorsRes;
        String judgeCargoMemberBenefitMileageTreeRes = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitMileageTree(units * 1L + 13L, units * 7L + 38L, units * 4L + 10L);
        notes = notes + ("/" + judgeCargoMemberBenefitMileageTreeRes);
        long stepsPassedCargoMemberBenefitRes = VTSCargoMemberBenefit.stepsPassedCargoMemberBenefit(609L, new ArrayList<>(List.of(29L, 14L, 61L, 14L, 70L)));
        score += stepsPassedCargoMemberBenefitRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCargoMemberBenefitRes = VTSCargoMemberBenefit.rationCargoMemberBenefit(new ArrayList<>(List.of(units * 2L + 10L, units * 6L + 22L, units * 8L + 37L)), units * 4L + 24L);
        score += rationCargoMemberBenefitRes.size();
        boolean isDueCargoMemberBenefitPaxRes = VTSCargoMemberBenefitSchedule.isDueCargoMemberBenefitPax(units * 6L + 5L, units * 1L + 14L, units * 1L + 12L);
        if (isDueCargoMemberBenefitPaxRes) score += 1L;
        boolean checkWindowCargoMemberBenefitRes = VTSCargoMemberBenefit.checkWindowCargoMemberBenefit(2077L, 487L, 2206L);
        if (checkWindowCargoMemberBenefitRes) score += 7L;
        String severityCargoMemberBenefitPushbackRes = VTSCargoMemberBenefitAuditHook.severityCargoMemberBenefitPushback("batch", 2385L, 699L);
        notes = notes + ("," + severityCargoMemberBenefitPushbackRes);
        List<Long> allocateCargoMemberBenefitRes = VTSCargoMemberBenefit.allocateCargoMemberBenefit(2135L, new ArrayList<>(List.of(62L, 90L, 50L, 49L)));
        score += allocateCargoMemberBenefitRes.size();
        long batchCountCargoMemberBenefitSectorRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitSector(new ArrayList<>(List.of(69L, 90L, 46L)), 1810L);
        score += batchCountCargoMemberBenefitSectorRes;
        long parityCargoMemberBenefitRes = VTSCargoMemberBenefit.parityCargoMemberBenefit(1486L);
        score += parityCargoMemberBenefitRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitJob.chunkByLoadCargoMemberBenefitDispatch(new ArrayList<>(List.of(35L, 29L, 7L, 62L, 19L)), 2874L);
        score += chunkByLoadCargoMemberBenefitDispatchRes.size();
        String decideCargoMemberBenefitRerouteMemberRes = VTSCargoMemberBenefitPolicy.decideCargoMemberBenefitRerouteMember(2488L, 951L, true);
        notes = notes + (";" + decideCargoMemberBenefitRerouteMemberRes);
        long bandIndexCargoMemberBenefitRes = VTSCargoMemberBenefit.bandIndexCargoMemberBenefit(2949L, new ArrayList<>(List.of(22L, 60L, 77L, 41L)));
        score += bandIndexCargoMemberBenefitRes;
        String classifyCargoMemberBenefitDispatchTreeRes = VTSCargoMemberBenefitPolicy.classifyCargoMemberBenefitDispatchTree(units * 6L + 5L, units * 2L + 16L, units * 9L + 16L);
        notes = notes + ("," + classifyCargoMemberBenefitDispatchTreeRes);
        long steadyBandCargoMemberBenefitRes = VTSCargoMemberBenefit.steadyBandCargoMemberBenefit(2152L, 1482L);
        score += steadyBandCargoMemberBenefitRes;
        long missedRunsCargoMemberBenefitTowRes = VTSCargoMemberBenefitSchedule.missedRunsCargoMemberBenefitTow(2657L, 2791L);
        score += missedRunsCargoMemberBenefitTowRes;
        long compoundCargoMemberBenefitPenaltyRes = VTSCargoMemberBenefit.compoundCargoMemberBenefitPenalty(2849L, 2527L);
        score += compoundCargoMemberBenefitPenaltyRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoMemberBenefitRerouteRes = VTSCargoMemberBenefitAdapter.envelopeSumCargoMemberBenefitReroute(new ArrayList<>(List.of(units * 1L + 9L, units * 1L + 4L, units * 5L + 12L, units * 2L + 32L)));
        score += envelopeSumCargoMemberBenefitRerouteRes;
        long runningBalanceCargoMemberBenefitTailRes = VTSCargoMemberBenefitJob.runningBalanceCargoMemberBenefitTail(new ArrayList<>(List.of(units * 1L + 30L, units * 7L + 18L, units * 3L + 31L)), units * 2L + 13L);
        score += runningBalanceCargoMemberBenefitTailRes;
        String stampCargoMemberBenefitTailRes = VTSCargoMemberBenefitAuditHook.stampCargoMemberBenefitTail(caseId + "-c", caseId + "-b", units * 1L + 12L, units * 2L + 23L);
        notes = notes + (";" + stampCargoMemberBenefitTailRes);
        long scoreCargoMemberBenefitRes = VTSCargoMemberBenefit.scoreCargoMemberBenefit(1996L, 1434L, 601L, false);
        score += scoreCargoMemberBenefitRes;
        long netDifferenceCargoMemberBenefitRes = VTSCargoMemberBenefit.netDifferenceCargoMemberBenefit(new ArrayList<>(List.of(40L, 49L, 2L, 27L, 82L)), new ArrayList<>(List.of(76L, 48L, 23L, 36L)), 341L);
        score += netDifferenceCargoMemberBenefitRes;
        String rateCargoMemberBenefitCouponRes = VTSCargoMemberBenefitPolicy.rateCargoMemberBenefitCoupon(2150L, 2992L, 1154L);
        notes = notes + ("/" + rateCargoMemberBenefitCouponRes);
        String routeCargoMemberBenefitFuelTreeRes = VTSCargoMemberBenefitPolicy.routeCargoMemberBenefitFuelTree(2296L, 2762L, 1713L);
        notes = notes + ("/" + routeCargoMemberBenefitFuelTreeRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoMemberBenefitLoadRes = VTSCargoMemberBenefit.classifyCargoMemberBenefitLoad((double) units * 2.77 + 28.9, (double) units * 2.55 + 13.1, (double) units * 2.05 + 22.9);
        notes = notes + ("," + classifyCargoMemberBenefitLoadRes);
        long batchCountCargoMemberBenefitRerouteRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitReroute(new ArrayList<>(List.of(29L, 24L, 55L, 83L, 64L)), 2662L);
        score += batchCountCargoMemberBenefitRerouteRes;
        long excessCargoMemberBenefitFareRes = VTSCargoMemberBenefitJob.excessCargoMemberBenefitFare(new ArrayList<>(List.of(69L, 2L, 22L, 59L, 30L)), 2592L);
        score += excessCargoMemberBenefitFareRes;
        List<Long> apportionCargoMemberBenefitLinesRes = VTSCargoMemberBenefit.apportionCargoMemberBenefitLines(1079L, new ArrayList<>(List.of(28L, 86L, 19L, 78L)));
        score += apportionCargoMemberBenefitLinesRes.size();
        long cappedAverageCargoMemberBenefitRes = VTSCargoMemberBenefit.cappedAverageCargoMemberBenefit(new ArrayList<>(List.of(39L, 85L, 24L)), new ArrayList<>(List.of(51L, 41L, 82L, 89L, 80L)));
        score += cappedAverageCargoMemberBenefitRes;
        long grantCargoMemberBenefitWithinRes = VTSCargoMemberBenefit.grantCargoMemberBenefitWithin(2588L, 1320L, 2536L);
        score += grantCargoMemberBenefitWithinRes;
        String absorbCargoMemberBenefitBoardingRes = VTSCargoMemberBenefitHandler.absorbCargoMemberBenefitBoarding("unknown", units * 2L + 5L);
        notes = notes + (";" + absorbCargoMemberBenefitBoardingRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCargoMemberBenefitManifestRes = VTSCargoMemberBenefitCalc.ancillaryShareCargoMemberBenefitManifest((double) units * 0.52 + 7.8, (double) units * 0.8 + 19.5);
        score += (long) ancillaryShareCargoMemberBenefitManifestRes;
        String exportCargoMemberBenefitTowRes = VTSCargoMemberBenefitMapper.exportCargoMemberBenefitTow("A1", units * 9L + 19L);
        notes = notes + ("/" + exportCargoMemberBenefitTowRes);
        String snapshotCargoMemberBenefitPalletRes = VTSCargoMemberBenefitMapper.snapshotCargoMemberBenefitPallet("A1", units * 1L + 20L);
        notes = notes + (";" + snapshotCargoMemberBenefitPalletRes);
        long averageCargoMemberBenefitWeightedRes = VTSCargoMemberBenefit.averageCargoMemberBenefitWeighted(new ArrayList<>(List.of(57L, 61L, 7L, 6L, 53L)), new ArrayList<>(List.of(57L, 52L, 23L, 85L, 64L)));
        score += averageCargoMemberBenefitWeightedRes;
        long missedRunsCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitSchedule.missedRunsCargoMemberBenefitDispatch(1040L, 2650L);
        score += missedRunsCargoMemberBenefitDispatchRes;
        long handleCargoMemberBenefitBeltWeightRes = VTSCargoMemberBenefitHandler.handleCargoMemberBenefitBeltWeight("unknown", 2865L, 2015L);
        score += handleCargoMemberBenefitBeltWeightRes;
        long escalateCargoMemberBenefitRes = VTSCargoMemberBenefit.escalateCargoMemberBenefit(units * 3L + 3L, units * 2L + 39L);
        score += escalateCargoMemberBenefitRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverCargoMemberBenefitRes = VTSCargoMemberBenefit.carryOverCargoMemberBenefit(1067L, 1834L, 2151L);
        score += carryOverCargoMemberBenefitRes;
        long apportionCargoMemberBenefitRes = VTSCargoMemberBenefit.apportionCargoMemberBenefit(228L, 621L, 2692L);
        score += apportionCargoMemberBenefitRes;
        long envelopeSumCargoMemberBenefitManifestRes = VTSCargoMemberBenefitAdapter.envelopeSumCargoMemberBenefitManifest(new ArrayList<>(List.of(units * 6L + 37L, units * 5L + 36L, units * 5L + 6L)));
        score += envelopeSumCargoMemberBenefitManifestRes;
        long nextRunCargoMemberBenefitHoldRes = VTSCargoMemberBenefitSchedule.nextRunCargoMemberBenefitHold(units * 5L + 6L);
        score += nextRunCargoMemberBenefitHoldRes;
        String wrapCargoMemberBenefitFareRes = VTSCargoMemberBenefitAdapter.wrapCargoMemberBenefitFare("TAIL", 2441L);
        notes = notes + ("|" + wrapCargoMemberBenefitFareRes);
        double takeoffMassKgCargoMemberBenefitSlotRes = VTSCargoMemberBenefitCalc.takeoffMassKgCargoMemberBenefitSlot((double) units * 2.12 + 13.9, (double) units * 2.14 + 5.4, (double) units * 3.11 + 15.5, (double) units * 1.86 + 25.5);
        score += (long) takeoffMassKgCargoMemberBenefitSlotRes;
        String wrapCargoMemberBenefitBeltRes = VTSCargoMemberBenefitAdapter.wrapCargoMemberBenefitBelt("BAG", units * 2L + 4L);
        notes = notes + (";" + wrapCargoMemberBenefitBeltRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoMemberBenefitDeiceRes = VTSCargoMemberBenefitAuditHook.checkpointCargoMemberBenefitDeice("batch", 958L);
        notes = notes + ("," + checkpointCargoMemberBenefitDeiceRes);
        long checkCargoMemberBenefitRampErrorsRes = VTSCargoMemberBenefitValidator.checkCargoMemberBenefitRampErrors(units * 8L + 1L, units * 9L + 2L);
        score += checkCargoMemberBenefitRampErrorsRes;
        String judgeCargoMemberBenefitMileageRes = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitMileage(2205L, 880L, 748L);
        notes = notes + ("," + judgeCargoMemberBenefitMileageRes);
        String exportCargoMemberBenefitMileageRes = VTSCargoMemberBenefitMapper.exportCargoMemberBenefitMileage(units * 6L + 24L, "");
        notes = notes + ("|" + exportCargoMemberBenefitMileageRes);
        String gradeCargoMemberBenefitApronTreeRes = VTSCargoMemberBenefitPolicy.gradeCargoMemberBenefitApronTree(552L, 121L, 2981L);
        notes = notes + ("," + gradeCargoMemberBenefitApronTreeRes);
        long missedRunsCargoMemberBenefitCrewRes = VTSCargoMemberBenefitSchedule.missedRunsCargoMemberBenefitCrew(2415L, 2688L);
        score += missedRunsCargoMemberBenefitCrewRes;
        long decodeCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitAdapter.decodeCargoMemberBenefitDispatch("HOLD");
        score += decodeCargoMemberBenefitDispatchRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoMemberBenefitManifestRes = VTSCargoMemberBenefitCalc.reserveFuelKgCargoMemberBenefitManifest((double) units * 1.31 + 25.6, (double) units * 1.92 + 1.2, (double) units * 1.78 + 20.4);
        score += (long) reserveFuelKgCargoMemberBenefitManifestRes;
        long absorbCargoMemberBenefitApronWeightRes = VTSCargoMemberBenefitHandler.absorbCargoMemberBenefitApronWeight("coupon", 2069L, 2572L);
        score += absorbCargoMemberBenefitApronWeightRes;
        String severityCargoMemberBenefitKioskRes = VTSCargoMemberBenefitAuditHook.severityCargoMemberBenefitKiosk(caseId + "-a", units * 5L + 28L, units * 9L + 28L);
        notes = notes + ("|" + severityCargoMemberBenefitKioskRes);
        double turnBufferMinCargoMemberBenefitBlockRes = VTSCargoMemberBenefitCalc.turnBufferMinCargoMemberBenefitBlock((double) units * 0.97 + 16.6, (double) units * 0.68 + 15.2, (double) units * 0.88 + 20.5, (double) units * 1.65 + 4.7);
        score += (long) turnBufferMinCargoMemberBenefitBlockRes;
        long backoffCargoMemberBenefitRes = VTSCargoMemberBenefit.backoffCargoMemberBenefit(2218L, 268L, 1639L);
        score += backoffCargoMemberBenefitRes;
        long batchCountCargoMemberBenefitUpgradeRes = VTSCargoMemberBenefitJob.batchCountCargoMemberBenefitUpgrade(new ArrayList<>(List.of(18L, 36L, 39L, 29L, 59L)), 1338L);
        score += batchCountCargoMemberBenefitUpgradeRes;
        String decideCargoMemberBenefitBagTreeRes = VTSCargoMemberBenefitPolicy.decideCargoMemberBenefitBagTree(units * 3L + 13L, units * 2L + 23L, units * 5L + 8L);
        notes = notes + ("|" + decideCargoMemberBenefitBagTreeRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoMemberBenefitApronLadderRes = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitApronLadder(units * 8L + 22L, units * 1L + 8L);
        notes = notes + ("|" + judgeCargoMemberBenefitApronLadderRes);
        long overflowCostCargoMemberBenefitRes = VTSCargoMemberBenefit.overflowCostCargoMemberBenefit(units * 1L + 37L, units * 1L + 9L);
        score += overflowCostCargoMemberBenefitRes;
        boolean receiveCargoMemberBenefitBagAcceptsRes = VTSCargoMemberBenefitHandler.receiveCargoMemberBenefitBagAccepts("slotting", units * 5L + 7L, units * 3L + 30L);
        if (receiveCargoMemberBenefitBagAcceptsRes) score += 4L;
        double yieldPerMileCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitCalc.yieldPerMileCargoMemberBenefitDispatch((double) units * 1.14 + 22.9, (double) units * 3.1 + 1.9);
        score += (long) yieldPerMileCargoMemberBenefitDispatchRes;
        List<Long> tallyBandsCargoMemberBenefitBoardingRes = VTSCargoMemberBenefitJob.tallyBandsCargoMemberBenefitBoarding(new ArrayList<>(List.of(units * 5L + 36L, units * 4L + 16L, units * 3L + 35L)));
        score += tallyBandsCargoMemberBenefitBoardingRes.size();
        long weighCargoMemberBenefitPriorityRes = VTSCargoMemberBenefit.weighCargoMemberBenefitPriority(units * 3L + 14L, units * 1L + 24L, units * 1L + 8L, (units % 2L) == 1L);
        score += weighCargoMemberBenefitPriorityRes;
        String inspectCargoMemberBenefitTowVerdictRes = VTSCargoMemberBenefitValidator.inspectCargoMemberBenefitTowVerdict(units * 9L + 34L, units * 6L + 17L);
        notes = notes + (";" + inspectCargoMemberBenefitTowVerdictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoMemberBenefit review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoMemberBenefitDispatchRes = VTSCargoMemberBenefitMapper.viewCargoMemberBenefitDispatch("A1", units * 9L + 21L);
        notes = notes + ("/" + viewCargoMemberBenefitDispatchRes);
        String judgeCargoMemberBenefitGalleyScoreRes = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitGalleyScore(2213L, 1012L, 2728L);
        notes = notes + (";" + judgeCargoMemberBenefitGalleyScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoMemberBenefit(String caseId, long units) {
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
