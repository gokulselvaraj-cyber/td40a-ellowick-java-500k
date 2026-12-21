package com.vantersea.maintenancecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoAirworthinessCheck: runs every rule and layer of the entity in steps. */
public final class VTSCargoAirworthinessCheckReview {
    private VTSCargoAirworthinessCheckReview() {}

    // CargoAirworthinessCheck review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoAirworthinessCheckBeltRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckBelt(1536L, 1419L, 600L);
        notes = notes + (";" + classifyCargoAirworthinessCheckBeltRes);
        String gradeCargoAirworthinessCheckRadarMemberRes = VTSCargoAirworthinessCheckPolicy.gradeCargoAirworthinessCheckRadarMember(554L, 2332L, false);
        notes = notes + ("," + gradeCargoAirworthinessCheckRadarMemberRes);
        long spreadOfCargoAirworthinessCheckHoldRes = VTSCargoAirworthinessCheckJob.spreadOfCargoAirworthinessCheckHold(new ArrayList<>(List.of(units * 6L + 8L, units * 7L + 15L, units * 5L + 23L, units * 4L + 13L, units * 4L + 5L)));
        score += spreadOfCargoAirworthinessCheckHoldRes;
        double loadFactorPctCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckCalc.loadFactorPctCargoAirworthinessCheckStand((double) units * 3.48 + 9.0, (double) units * 1.22 + 22.9);
        score += (long) loadFactorPctCargoAirworthinessCheckStandRes;
        boolean handleCargoAirworthinessCheckLoungeAcceptsRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckLoungeAccepts("slotting", 124L, 2166L);
        if (handleCargoAirworthinessCheckLoungeAcceptsRes) score += 2L;
        long longestStreakCargoAirworthinessCheckRampRes = VTSCargoAirworthinessCheckJob.longestStreakCargoAirworthinessCheckRamp(new ArrayList<>(List.of(units * 6L + 14L, units * 5L + 31L, units * 8L + 35L, units * 9L + 1L, units * 1L + 33L)), units * 4L + 32L);
        score += longestStreakCargoAirworthinessCheckRampRes;
        boolean checkCargoAirworthinessCheckBeltOkRes = VTSCargoAirworthinessCheckValidator.checkCargoAirworthinessCheckBeltOk(2829L, "??");
        if (checkCargoAirworthinessCheckBeltOkRes) score += 9L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCargoAirworthinessCheckMileageErrorsRes = VTSCargoAirworthinessCheckValidator.checkCargoAirworthinessCheckMileageErrors(2109L, "B");
        score += checkCargoAirworthinessCheckMileageErrorsRes;
        long nextOpenDayCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckSchedule.nextOpenDayCargoAirworthinessCheckStand(units * 6L + 20L, new ArrayList<>(List.of(units * 7L + 9L, units * 7L + 19L, units * 1L + 29L, units * 3L + 21L, units * 7L + 26L)));
        score += nextOpenDayCargoAirworthinessCheckStandRes;
        long runningBalanceCargoAirworthinessCheckManifestRes = VTSCargoAirworthinessCheckJob.runningBalanceCargoAirworthinessCheckManifest(new ArrayList<>(List.of(units * 3L + 17L, units * 9L + 2L, units * 7L + 28L)), units * 4L + 27L);
        score += runningBalanceCargoAirworthinessCheckManifestRes;
        long bestOfferCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.bestOfferCargoAirworthinessCheck(units * 7L + 19L, units * 4L + 38L, (units % 2L) == 1L);
        score += bestOfferCargoAirworthinessCheckRes;
        long runningBalanceCargoAirworthinessCheckCouponRes = VTSCargoAirworthinessCheckJob.runningBalanceCargoAirworthinessCheckCoupon(new ArrayList<>(List.of(units * 7L + 9L, units * 3L + 25L, units * 7L + 4L, units * 7L + 34L, units * 1L + 12L)), units * 9L + 18L);
        score += runningBalanceCargoAirworthinessCheckCouponRes;
        long nextRunCargoAirworthinessCheckRadarRes = VTSCargoAirworthinessCheckSchedule.nextRunCargoAirworthinessCheckRadar(units * 6L + 13L);
        score += nextRunCargoAirworthinessCheckRadarRes;
        String labelCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckMapper.labelCargoAirworthinessCheckStand(units * 5L + 1L, "A", units * 3L + 39L);
        notes = notes + ("," + labelCargoAirworthinessCheckStandRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoAirworthinessCheckTowLadderRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckTowLadder(units * 1L + 30L, units * 6L + 7L);
        notes = notes + ("," + classifyCargoAirworthinessCheckTowLadderRes);
        String severityCargoAirworthinessCheckGateRes = VTSCargoAirworthinessCheckAuditHook.severityCargoAirworthinessCheckGate(caseId + "-b", units * 3L + 3L, units * 4L + 20L);
        notes = notes + (";" + severityCargoAirworthinessCheckGateRes);
        long countSwitchesCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.countSwitchesCargoAirworthinessCheck(new ArrayList<>(List.of(units * 7L + 26L, units * 2L + 7L, units * 8L + 21L, units * 7L + 23L, units * 8L + 38L)));
        score += countSwitchesCargoAirworthinessCheckRes;
        boolean isDuplicateCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.isDuplicateCargoAirworthinessCheck(new ArrayList<>(List.of(24L, 2L, 76L, 88L)), 2177L, 748L);
        if (isDuplicateCargoAirworthinessCheckRes) score += 9L;
        long validateCargoAirworthinessCheckManifestMaskRes = VTSCargoAirworthinessCheckValidator.validateCargoAirworthinessCheckManifestMask(2070L, "B");
        score += validateCargoAirworthinessCheckManifestMaskRes;
        long handleCargoAirworthinessCheckHangarWeightRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckHangarWeight("start", 1979L, 2128L);
        score += handleCargoAirworthinessCheckHangarWeightRes;
        String auditCargoAirworthinessCheckManifestRes = VTSCargoAirworthinessCheckAuditHook.auditCargoAirworthinessCheckManifest("desk", "ops", 2968L, 2945L);
        notes = notes + ("|" + auditCargoAirworthinessCheckManifestRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.stateOfServiceCargoAirworthinessCheck(1655L, 574L);
        notes = notes + ("," + stateOfServiceCargoAirworthinessCheckRes);
        long respondCargoAirworthinessCheckDispatchWeightRes = VTSCargoAirworthinessCheckHandler.respondCargoAirworthinessCheckDispatchWeight("lapse", units * 5L + 27L, units * 7L + 27L);
        score += respondCargoAirworthinessCheckDispatchWeightRes;
        double bagExcessFeeCargoAirworthinessCheckHoldRes = VTSCargoAirworthinessCheckCalc.bagExcessFeeCargoAirworthinessCheckHold((double) units * 0.71 + 15.1, (double) units * 2.21 + 23.5, (double) units * 0.91 + 12.5, (double) units * 0.99 + 4.3);
        score += (long) bagExcessFeeCargoAirworthinessCheckHoldRes;
        long parityCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.parityCargoAirworthinessCheck(units * 9L + 7L);
        score += parityCargoAirworthinessCheckRes;
        long nextRunCargoAirworthinessCheckTaxiRes = VTSCargoAirworthinessCheckSchedule.nextRunCargoAirworthinessCheckTaxi(units * 5L + 27L);
        score += nextRunCargoAirworthinessCheckTaxiRes;
        String trailCargoAirworthinessCheckCargoRes = VTSCargoAirworthinessCheckAuditHook.trailCargoAirworthinessCheckCargo(caseId + "-b", caseId + "-a", units * 9L + 26L, units * 6L + 35L);
        notes = notes + (";" + trailCargoAirworthinessCheckCargoRes);
        double turnBufferMinCargoAirworthinessCheckSlottingRes = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckSlotting((double) units * 0.58 + 28.4, (double) units * 0.95 + 29.1, (double) units * 1.63 + 16.2, (double) units * 1.4 + 15.9);
        score += (long) turnBufferMinCargoAirworthinessCheckSlottingRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoAirworthinessCheckSlottingRes = VTSCargoAirworthinessCheckMapper.snapshotCargoAirworthinessCheckSlotting(units * 9L + 21L, "B");
        notes = notes + ("/" + snapshotCargoAirworthinessCheckSlottingRes);
        String encodeCargoAirworthinessCheckBlockRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckBlock(units * 1L + 35L);
        notes = notes + ("|" + encodeCargoAirworthinessCheckBlockRes);
        long nextOpenDayCargoAirworthinessCheckCouponRes = VTSCargoAirworthinessCheckSchedule.nextOpenDayCargoAirworthinessCheckCoupon(1229L, new ArrayList<>(List.of(46L, 68L, 45L, 18L, 47L)));
        score += nextOpenDayCargoAirworthinessCheckCouponRes;
        String judgeCargoAirworthinessCheckSlotLadderRes = VTSCargoAirworthinessCheckPolicy.judgeCargoAirworthinessCheckSlotLadder(1170L, 1315L);
        notes = notes + ("," + judgeCargoAirworthinessCheckSlotLadderRes);
        boolean screenCargoAirworthinessCheckBagOkRes = VTSCargoAirworthinessCheckValidator.screenCargoAirworthinessCheckBagOk(units * 2L + 33L, units * 6L + 9L, "B");
        if (screenCargoAirworthinessCheckBagOkRes) score += 3L;
        String classifyCargoAirworthinessCheckStandMemberRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckStandMember(1103L, 274L, false);
        notes = notes + ("|" + classifyCargoAirworthinessCheckStandMemberRes);
        String snapshotCargoAirworthinessCheckDispatchRes = VTSCargoAirworthinessCheckMapper.snapshotCargoAirworthinessCheckDispatch(units * 7L + 5L, units * 5L + 28L, "A");
        notes = notes + ("/" + snapshotCargoAirworthinessCheckDispatchRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAirworthinessCheckDispatchMemberRes = VTSCargoAirworthinessCheckPolicy.gradeCargoAirworthinessCheckDispatchMember(1704L, 592L, true);
        notes = notes + ("/" + gradeCargoAirworthinessCheckDispatchMemberRes);
        double bagExcessFeeCargoAirworthinessCheckPaxRes = VTSCargoAirworthinessCheckCalc.bagExcessFeeCargoAirworthinessCheckPax((double) units * 0.9 + 4.1, (double) units * 3.66 + 2.8, (double) units * 0.59 + 18.8, (double) units * 1.83 + 7.5);
        score += (long) bagExcessFeeCargoAirworthinessCheckPaxRes;
        long delayCargoAirworthinessCheckRetryRes = VTSCargoAirworthinessCheck.delayCargoAirworthinessCheckRetry(211L, 854L, 1816L);
        score += delayCargoAirworthinessCheckRetryRes;
        long grantCargoAirworthinessCheckWithinRes = VTSCargoAirworthinessCheck.grantCargoAirworthinessCheckWithin(units * 1L + 22L, units * 1L + 8L, units * 1L + 29L);
        score += grantCargoAirworthinessCheckWithinRes;
        String encodeCargoAirworthinessCheckWeatherRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckWeather(units * 3L + 32L);
        notes = notes + ("," + encodeCargoAirworthinessCheckWeatherRes);
        long nextOpenDayCargoAirworthinessCheckRadarCabinRes = VTSCargoAirworthinessCheckSchedule.nextOpenDayCargoAirworthinessCheckRadarCabin(1242L, new ArrayList<>(List.of(22L, 54L, 68L)));
        score += nextOpenDayCargoAirworthinessCheckRadarCabinRes;
        String handleCargoAirworthinessCheckMealStrictRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckMealStrict("lapse", 812L, 13L);
        notes = notes + ("/" + handleCargoAirworthinessCheckMealStrictRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoAirworthinessCheckMealRes = VTSCargoAirworthinessCheckJob.chunkByLoadCargoAirworthinessCheckMeal(new ArrayList<>(List.of(units * 2L + 21L, units * 7L + 22L, units * 8L + 13L)), units * 7L + 37L);
        score += chunkByLoadCargoAirworthinessCheckMealRes.size();
        long weighCargoAirworthinessCheckPriorityRes = VTSCargoAirworthinessCheck.weighCargoAirworthinessCheckPriority(2284L, 323L, 550L, true);
        score += weighCargoAirworthinessCheckPriorityRes;
        long receiveCargoAirworthinessCheckDispatchWeightRes = VTSCargoAirworthinessCheckHandler.receiveCargoAirworthinessCheckDispatchWeight("pallet", 1541L, 1502L);
        score += receiveCargoAirworthinessCheckDispatchWeightRes;
        String summaryCargoAirworthinessCheckDispatchRes = VTSCargoAirworthinessCheckMapper.summaryCargoAirworthinessCheckDispatch("A", units * 5L + 39L, units * 8L + 22L);
        notes = notes + (";" + summaryCargoAirworthinessCheckDispatchRes);
        boolean checkCargoAirworthinessCheckPaxOkRes = VTSCargoAirworthinessCheckValidator.checkCargoAirworthinessCheckPaxOk(176L, 1245L, "A");
        if (checkCargoAirworthinessCheckPaxOkRes) score += 9L;
        long trimmedAverageCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.trimmedAverageCargoAirworthinessCheck(new ArrayList<>(List.of(34L, 84L, 67L)), new ArrayList<>(List.of(70L, 38L, 83L, 54L, 22L)));
        score += trimmedAverageCargoAirworthinessCheckRes;
        String classifyCargoAirworthinessCheckSlotRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckSlot(1394L, 418L, 1055L);
        notes = notes + (";" + classifyCargoAirworthinessCheckSlotRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCargoAirworthinessCheckBagAmountRes = VTSCargoAirworthinessCheckHandler.absorbCargoAirworthinessCheckBagAmount("dispatch", units * 7L + 33L, units * 7L + 25L);
        score += absorbCargoAirworthinessCheckBagAmountRes;
        long runningBalanceCargoAirworthinessCheckTailRes = VTSCargoAirworthinessCheckJob.runningBalanceCargoAirworthinessCheckTail(new ArrayList<>(List.of(33L, 68L, 31L, 40L, 57L)), 1702L);
        score += runningBalanceCargoAirworthinessCheckTailRes;
        double takeoffMassKgCargoAirworthinessCheckUpgradeRes = VTSCargoAirworthinessCheckCalc.takeoffMassKgCargoAirworthinessCheckUpgrade((double) units * 0.63 + 23.9, (double) units * 2.0 + 13.4, (double) units * 2.24 + 1.6, (double) units * 2.8 + 8.4);
        score += (long) takeoffMassKgCargoAirworthinessCheckUpgradeRes;
        long collapseRepeatsCargoAirworthinessCheckMileageRes = VTSCargoAirworthinessCheckJob.collapseRepeatsCargoAirworthinessCheckMileage(new ArrayList<>(List.of(76L, 38L, 53L)));
        score += collapseRepeatsCargoAirworthinessCheckMileageRes;
        long inspectCargoAirworthinessCheckCouponMaskRes = VTSCargoAirworthinessCheckValidator.inspectCargoAirworthinessCheckCouponMask(units * 3L + 29L, units * 9L + 15L);
        score += inspectCargoAirworthinessCheckCouponMaskRes;
        String negotiateCargoAirworthinessCheckManifestRes = VTSCargoAirworthinessCheckAdapter.negotiateCargoAirworthinessCheckManifest(2611L, "BELT");
        notes = notes + (";" + negotiateCargoAirworthinessCheckManifestRes);
        long decodeCargoAirworthinessCheckUpgradeRes = VTSCargoAirworthinessCheckAdapter.decodeCargoAirworthinessCheckUpgrade("DEICE");
        score += decodeCargoAirworthinessCheckUpgradeRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoAirworthinessCheckRadarRes = VTSCargoAirworthinessCheckSchedule.nextOpenDayCargoAirworthinessCheckRadar(929L, new ArrayList<>(List.of(7L, 12L, 23L, 37L, 4L)));
        score += nextOpenDayCargoAirworthinessCheckRadarRes;
        long stepsPassedCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.stepsPassedCargoAirworthinessCheck(682L, new ArrayList<>(List.of(37L, 2L, 47L, 8L, 76L)));
        score += stepsPassedCargoAirworthinessCheckRes;
        boolean isDueCargoAirworthinessCheckGateRes = VTSCargoAirworthinessCheckSchedule.isDueCargoAirworthinessCheckGate(523L, 2279L, 1403L);
        if (isDueCargoAirworthinessCheckGateRes) score += 4L;
        long vetCargoAirworthinessCheckCrewMaskRes = VTSCargoAirworthinessCheckValidator.vetCargoAirworthinessCheckCrewMask(units * 8L + 24L, "B");
        score += vetCargoAirworthinessCheckCrewMaskRes;
        double yieldPerMileCargoAirworthinessCheckBlockRes = VTSCargoAirworthinessCheckCalc.yieldPerMileCargoAirworthinessCheckBlock((double) units * 3.6 + 8.4, (double) units * 1.51 + 23.9);
        score += (long) yieldPerMileCargoAirworthinessCheckBlockRes;
        long ageCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.ageCargoAirworthinessCheck(units * 1L + 8L, units * 6L + 1L);
        score += ageCargoAirworthinessCheckRes;
        long runningBalanceCargoAirworthinessCheckPalletRes = VTSCargoAirworthinessCheckJob.runningBalanceCargoAirworthinessCheckPallet(new ArrayList<>(List.of(75L, 21L, 80L)), 2096L);
        score += runningBalanceCargoAirworthinessCheckPalletRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoAirworthinessCheckUpliftConnectRes = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckUpliftConnect((double) units * 0.51 + 3.7, (double) units * 1.68 + 23.1, (double) units * 3.3 + 29.8, (double) units * 3.93 + 15.5);
        score += (long) turnBufferMinCargoAirworthinessCheckUpliftConnectRes;
        double loadFactorPctCargoAirworthinessCheckLoadRes = VTSCargoAirworthinessCheckCalc.loadFactorPctCargoAirworthinessCheckLoad((double) units * 3.5 + 1.9, (double) units * 0.51 + 29.4);
        score += (long) loadFactorPctCargoAirworthinessCheckLoadRes;
        String screenCargoAirworthinessCheckHoldNotesRes = VTSCargoAirworthinessCheckValidator.screenCargoAirworthinessCheckHoldNotes(units * 8L + 1L, units * 2L + 39L, "C");
        notes = notes + ("," + screenCargoAirworthinessCheckHoldNotesRes);
        long handleCargoAirworthinessCheckMileageWeightRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckMileageWeight("lapse", 488L, 1928L);
        score += handleCargoAirworthinessCheckMileageWeightRes;
        String reactCargoAirworthinessCheckWeatherRes = VTSCargoAirworthinessCheckHandler.reactCargoAirworthinessCheckWeather("lapse", 1089L);
        notes = notes + ("/" + reactCargoAirworthinessCheckWeatherRes);
        String gradeCargoAirworthinessCheckStandScoreRes = VTSCargoAirworthinessCheckPolicy.gradeCargoAirworthinessCheckStandScore(516L, 2318L, 891L);
        notes = notes + ("," + gradeCargoAirworthinessCheckStandScoreRes);
        long receiveCargoAirworthinessCheckFuelWeightRes = VTSCargoAirworthinessCheckHandler.receiveCargoAirworthinessCheckFuelWeight("start", units * 7L + 19L, units * 6L + 3L);
        score += receiveCargoAirworthinessCheckFuelWeightRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateCargoAirworthinessCheckDaysRes = VTSCargoAirworthinessCheck.prorateCargoAirworthinessCheckDays(units * 8L + 33L, units * 7L + 4L, units * 6L + 2L);
        score += prorateCargoAirworthinessCheckDaysRes;
        String windowNowCargoAirworthinessCheckCargoRes = VTSCargoAirworthinessCheckSchedule.windowNowCargoAirworthinessCheckCargo(units * 1L + 3L, units * 3L + 10L);
        notes = notes + ("|" + windowNowCargoAirworthinessCheckCargoRes);
        String validateCargoAirworthinessCheckGalleyNotesRes = VTSCargoAirworthinessCheckValidator.validateCargoAirworthinessCheckGalleyNotes(units * 8L + 38L, "B");
        notes = notes + ("/" + validateCargoAirworthinessCheckGalleyNotesRes);
        long carryOverCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.carryOverCargoAirworthinessCheck(920L, 2291L, 2761L);
        score += carryOverCargoAirworthinessCheckRes;
        long envelopeSumCargoAirworthinessCheckGalleyRes = VTSCargoAirworthinessCheckAdapter.envelopeSumCargoAirworthinessCheckGalley(new ArrayList<>(List.of(units * 5L + 1L, units * 5L + 37L, units * 3L + 6L)));
        score += envelopeSumCargoAirworthinessCheckGalleyRes;
        String windowForCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.windowForCargoAirworthinessCheck(176L, 6L);
        notes = notes + (";" + windowForCargoAirworthinessCheckRes);
        long ladderCargoAirworthinessCheckChargeRes = VTSCargoAirworthinessCheck.ladderCargoAirworthinessCheckCharge(units * 5L + 15L, units * 9L + 40L);
        score += ladderCargoAirworthinessCheckChargeRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoAirworthinessCheckFuelRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckFuel(2398L);
        notes = notes + (";" + encodeCargoAirworthinessCheckFuelRes);
        String absorbCargoAirworthinessCheckBlockRes = VTSCargoAirworthinessCheckHandler.absorbCargoAirworthinessCheckBlock("unknown", units * 3L + 2L);
        notes = notes + ("," + absorbCargoAirworthinessCheckBlockRes);
        List<Long> chunkByLoadCargoAirworthinessCheckTowRes = VTSCargoAirworthinessCheckJob.chunkByLoadCargoAirworthinessCheckTow(new ArrayList<>(List.of(12L, 18L, 25L)), 749L);
        score += chunkByLoadCargoAirworthinessCheckTowRes.size();
        long nextRunCargoAirworthinessCheckUpgradeRes = VTSCargoAirworthinessCheckSchedule.nextRunCargoAirworthinessCheckUpgrade(units * 7L + 36L);
        score += nextRunCargoAirworthinessCheckUpgradeRes;
        String decideCargoAirworthinessCheckTaxiTreeRes = VTSCargoAirworthinessCheckPolicy.decideCargoAirworthinessCheckTaxiTree(2170L, 1266L, 2156L);
        notes = notes + ("|" + decideCargoAirworthinessCheckTaxiTreeRes);
        String auditCargoAirworthinessCheckGalleyRes = VTSCargoAirworthinessCheckAuditHook.auditCargoAirworthinessCheckGalley(caseId + "-a", caseId + "-d", units * 7L + 6L, units * 6L + 27L);
        notes = notes + ("|" + auditCargoAirworthinessCheckGalleyRes);
        long modularCargoAirworthinessCheckKeyRes = VTSCargoAirworthinessCheck.modularCargoAirworthinessCheckKey(2568L);
        score += modularCargoAirworthinessCheckKeyRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.steppedPenaltyCargoAirworthinessCheck(1117L, 666L);
        score += steppedPenaltyCargoAirworthinessCheckRes;
        String encodeCargoAirworthinessCheckDispatchRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckDispatch(units * 5L + 36L);
        notes = notes + ("," + encodeCargoAirworthinessCheckDispatchRes);
        String checkpointCargoAirworthinessCheckRampRes = VTSCargoAirworthinessCheckAuditHook.checkpointCargoAirworthinessCheckRamp("batch", 2300L);
        notes = notes + ("/" + checkpointCargoAirworthinessCheckRampRes);
        String gradeCargoAirworthinessCheckStandMemberRes = VTSCargoAirworthinessCheckPolicy.gradeCargoAirworthinessCheckStandMember(2326L, 2393L, true);
        notes = notes + (";" + gradeCargoAirworthinessCheckStandMemberRes);
        String stampCargoAirworthinessCheckMealRes = VTSCargoAirworthinessCheckAuditHook.stampCargoAirworthinessCheckMeal("agent", "desk", 2045L, 2028L);
        notes = notes + ("|" + stampCargoAirworthinessCheckMealRes);
        String judgeCargoAirworthinessCheckBeltMemberRes = VTSCargoAirworthinessCheckPolicy.judgeCargoAirworthinessCheckBeltMember(2583L, 2928L, false);
        notes = notes + ("|" + judgeCargoAirworthinessCheckBeltMemberRes);
        double turnBufferMinCargoAirworthinessCheckUpliftRes = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckUplift((double) units * 1.23 + 19.6, (double) units * 3.46 + 1.1, (double) units * 3.76 + 13.6, (double) units * 3.4 + 8.6);
        score += (long) turnBufferMinCargoAirworthinessCheckUpliftRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCargoAirworthinessCheckMileageOkRes = VTSCargoAirworthinessCheckValidator.inspectCargoAirworthinessCheckMileageOk(2126L, 1621L);
        if (inspectCargoAirworthinessCheckMileageOkRes) score += 6L;
        String validateCargoAirworthinessCheckTailVerdictRes = VTSCargoAirworthinessCheckValidator.validateCargoAirworthinessCheckTailVerdict(2674L, 2892L, "A");
        notes = notes + ("|" + validateCargoAirworthinessCheckTailVerdictRes);
        List<Long> tallyBandsCargoAirworthinessCheckCargoRes = VTSCargoAirworthinessCheckJob.tallyBandsCargoAirworthinessCheckCargo(new ArrayList<>(List.of(units * 8L + 12L, units * 2L + 23L, units * 9L + 32L)));
        score += tallyBandsCargoAirworthinessCheckCargoRes.size();
        String snapshotCargoAirworthinessCheckMileageRes = VTSCargoAirworthinessCheckMapper.snapshotCargoAirworthinessCheckMileage(units * 6L + 27L, "A", units * 1L + 1L);
        notes = notes + ("/" + snapshotCargoAirworthinessCheckMileageRes);
        boolean isDueCargoAirworthinessCheckBoardingRes = VTSCargoAirworthinessCheckSchedule.isDueCargoAirworthinessCheckBoarding(units * 2L + 6L, units * 2L + 4L, units * 9L + 19L);
        if (isDueCargoAirworthinessCheckBoardingRes) score += 1L;
        String snapshotCargoAirworthinessCheckSectorRes = VTSCargoAirworthinessCheckMapper.snapshotCargoAirworthinessCheckSector("A", units * 5L + 13L);
        notes = notes + ("|" + snapshotCargoAirworthinessCheckSectorRes);
        boolean enforceCargoAirworthinessCheckLimitRes = VTSCargoAirworthinessCheck.enforceCargoAirworthinessCheckLimit(14.5, 59.2, 67.1);
        if (enforceCargoAirworthinessCheckLimitRes) score += 6L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleCargoAirworthinessCheckCabinAcceptsRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckCabinAccepts("crew", units * 8L + 19L, units * 2L + 26L);
        if (handleCargoAirworthinessCheckCabinAcceptsRes) score += 5L;
        double reserveFuelKgCargoAirworthinessCheckKioskRes = VTSCargoAirworthinessCheckCalc.reserveFuelKgCargoAirworthinessCheckKiosk((double) units * 1.96 + 16.4, (double) units * 3.23 + 11.8, (double) units * 0.85 + 12.1);
        score += (long) reserveFuelKgCargoAirworthinessCheckKioskRes;
        long missedRunsCargoAirworthinessCheckCrewRes = VTSCargoAirworthinessCheckSchedule.missedRunsCargoAirworthinessCheckCrew(2823L, 864L);
        score += missedRunsCargoAirworthinessCheckCrewRes;
        double turnBufferMinCargoAirworthinessCheckBlockRes = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckBlock((double) units * 0.51 + 3.7, (double) units * 0.88 + 24.0, (double) units * 3.03 + 26.4, (double) units * 0.74 + 6.4);
        score += (long) turnBufferMinCargoAirworthinessCheckBlockRes;
        String encodeCargoAirworthinessCheckHoldRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckHold(2663L);
        notes = notes + ("," + encodeCargoAirworthinessCheckHoldRes);
        String auditCargoAirworthinessCheckBlockRes = VTSCargoAirworthinessCheckAuditHook.auditCargoAirworthinessCheckBlock("ops", "agent", 1748L, 759L);
        notes = notes + ("/" + auditCargoAirworthinessCheckBlockRes);
        String rateCargoAirworthinessCheckPalletScoreRes = VTSCargoAirworthinessCheckPolicy.rateCargoAirworthinessCheckPalletScore(2541L, 1762L, 1810L);
        notes = notes + ("|" + rateCargoAirworthinessCheckPalletScoreRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.auditCargoAirworthinessCheck("batch", "ops", 2100L, 1731L);
        notes = notes + ("/" + auditCargoAirworthinessCheckRes);
        String classifyCargoAirworthinessCheckDeiceLadderRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckDeiceLadder(units * 9L + 31L, units * 9L + 36L);
        notes = notes + ("," + classifyCargoAirworthinessCheckDeiceLadderRes);
        String negotiateCargoAirworthinessCheckTurnRes = VTSCargoAirworthinessCheckAdapter.negotiateCargoAirworthinessCheckTurn(1901L, "MEAL");
        notes = notes + (";" + negotiateCargoAirworthinessCheckTurnRes);
        long overflowCostCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.overflowCostCargoAirworthinessCheck(units * 7L + 26L, units * 4L + 9L);
        score += overflowCostCargoAirworthinessCheckRes;
        long collapseRepeatsCargoAirworthinessCheckLoadRes = VTSCargoAirworthinessCheckJob.collapseRepeatsCargoAirworthinessCheckLoad(new ArrayList<>(List.of(units * 3L + 4L, units * 5L + 36L, units * 3L + 37L, units * 4L + 2L, units * 9L + 15L)));
        score += collapseRepeatsCargoAirworthinessCheckLoadRes;
        String exportCargoAirworthinessCheckGateRes = VTSCargoAirworthinessCheckMapper.exportCargoAirworthinessCheckGate(units * 1L + 26L, "C", units * 9L + 39L);
        notes = notes + ("|" + exportCargoAirworthinessCheckGateRes);
        long staggerCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.staggerCargoAirworthinessCheck(2710L, 915L, 86L);
        score += staggerCargoAirworthinessCheckRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoAirworthinessCheckRampRes = VTSCargoAirworthinessCheckJob.chunkByLoadCargoAirworthinessCheckRamp(new ArrayList<>(List.of(69L, 77L, 28L)), 128L);
        score += chunkByLoadCargoAirworthinessCheckRampRes.size();
        long longestStreakCargoAirworthinessCheckSectorRes = VTSCargoAirworthinessCheckJob.longestStreakCargoAirworthinessCheckSector(new ArrayList<>(List.of(units * 2L + 40L, units * 9L + 12L, units * 8L + 30L)), units * 1L + 39L);
        score += longestStreakCargoAirworthinessCheckSectorRes;
        String classifyCargoAirworthinessCheckCrewScoreRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckCrewScore(units * 5L + 39L, units * 7L + 37L, units * 3L + 11L);
        notes = notes + ("/" + classifyCargoAirworthinessCheckCrewScoreRes);
        String digestCargoAirworthinessCheckFareRes = VTSCargoAirworthinessCheckMapper.digestCargoAirworthinessCheckFare(units * 3L + 16L, units * 1L + 30L);
        notes = notes + (";" + digestCargoAirworthinessCheckFareRes);
        long excessCargoAirworthinessCheckTowRes = VTSCargoAirworthinessCheckJob.excessCargoAirworthinessCheckTow(new ArrayList<>(List.of(units * 7L + 19L, units * 4L + 38L, units * 8L + 24L)), units * 4L + 5L);
        score += excessCargoAirworthinessCheckTowRes;
        boolean screenCargoAirworthinessCheckManifestRes = VTSCargoAirworthinessCheckValidator.screenCargoAirworthinessCheckManifest(2910L, 1464L);
        if (screenCargoAirworthinessCheckManifestRes) score += 9L;
        long interpolateCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.interpolateCargoAirworthinessCheck(2628L);
        score += interpolateCargoAirworthinessCheckRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.settledStateCargoAirworthinessCheck(new ArrayList<>(List.of(units * 9L + 35L, units * 4L + 27L, units * 2L + 4L, units * 9L + 40L, units * 4L + 5L)));
        notes = notes + ("," + settledStateCargoAirworthinessCheckRes);
        long cappedAverageCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.cappedAverageCargoAirworthinessCheck(new ArrayList<>(List.of(8L, 71L, 58L, 47L)), new ArrayList<>(List.of(19L, 63L, 42L, 2L, 17L)));
        score += cappedAverageCargoAirworthinessCheckRes;
        long collapseRepeatsCargoAirworthinessCheckHangarRes = VTSCargoAirworthinessCheckJob.collapseRepeatsCargoAirworthinessCheckHangar(new ArrayList<>(List.of(units * 1L + 25L, units * 2L + 8L, units * 8L + 40L)));
        score += collapseRepeatsCargoAirworthinessCheckHangarRes;
        String windowNowCargoAirworthinessCheckKioskRes = VTSCargoAirworthinessCheckSchedule.windowNowCargoAirworthinessCheckKiosk(1120L, 670L);
        notes = notes + ("/" + windowNowCargoAirworthinessCheckKioskRes);
        boolean screenCargoAirworthinessCheckWeatherOkRes = VTSCargoAirworthinessCheckValidator.screenCargoAirworthinessCheckWeatherOk(units * 5L + 20L, units * 7L + 40L, "C");
        if (screenCargoAirworthinessCheckWeatherOkRes) score += 6L;
        long collapseRepeatsCargoAirworthinessCheckBagRes = VTSCargoAirworthinessCheckJob.collapseRepeatsCargoAirworthinessCheckBag(new ArrayList<>(List.of(units * 3L + 25L, units * 5L + 19L, units * 8L + 28L, units * 5L + 11L)));
        score += collapseRepeatsCargoAirworthinessCheckBagRes;
        long checkDigitCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.checkDigitCargoAirworthinessCheck(units * 8L + 17L);
        score += checkDigitCargoAirworthinessCheckRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long dominantCargoAirworthinessCheckLineRes = VTSCargoAirworthinessCheck.dominantCargoAirworthinessCheckLine(new ArrayList<>(List.of(units * 5L + 13L, units * 3L + 7L, units * 6L + 28L, units * 1L + 14L, units * 3L + 39L)), new ArrayList<>(List.of(units * 8L + 38L, units * 8L + 6L, units * 7L + 35L, units * 4L + 18L, units * 5L + 29L)));
        score += dominantCargoAirworthinessCheckLineRes;
        long scoreCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.scoreCargoAirworthinessCheck(2041L, 1618L, 41L, false);
        score += scoreCargoAirworthinessCheckRes;
        long unmatchedCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.unmatchedCargoAirworthinessCheck(new ArrayList<>(List.of(81L, 58L, 90L, 82L)), new ArrayList<>(List.of(90L, 54L, 82L)), 121L);
        score += unmatchedCargoAirworthinessCheckRes;
        long spreadOfCargoAirworthinessCheckRampRes = VTSCargoAirworthinessCheckJob.spreadOfCargoAirworthinessCheckRamp(new ArrayList<>(List.of(units * 1L + 8L, units * 4L + 30L, units * 3L + 20L, units * 5L + 23L, units * 8L + 1L)));
        score += spreadOfCargoAirworthinessCheckRampRes;
        String rateCargoAirworthinessCheckCabinScoreRes = VTSCargoAirworthinessCheckPolicy.rateCargoAirworthinessCheckCabinScore(2433L, 935L, 1670L);
        notes = notes + (";" + rateCargoAirworthinessCheckCabinScoreRes);
        String checkCargoAirworthinessCheckBlockNotesRes = VTSCargoAirworthinessCheckValidator.checkCargoAirworthinessCheckBlockNotes(492L, "??");
        notes = notes + ("|" + checkCargoAirworthinessCheckBlockNotesRes);
        long batchCountCargoAirworthinessCheckSectorRes = VTSCargoAirworthinessCheckJob.batchCountCargoAirworthinessCheckSector(new ArrayList<>(List.of(63L, 6L, 64L)), 2225L);
        score += batchCountCargoAirworthinessCheckSectorRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCargoAirworthinessCheckCargoWeightRes = VTSCargoAirworthinessCheckHandler.respondCargoAirworthinessCheckCargoWeight("start", 1248L, 2338L);
        score += respondCargoAirworthinessCheckCargoWeightRes;
        boolean flagRepeatCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.flagRepeatCargoAirworthinessCheck(new ArrayList<>(List.of(units * 4L + 3L, units * 6L + 32L, units * 2L + 22L, units * 6L + 10L, units * 8L + 35L)), units * 2L + 28L, units * 4L + 38L);
        if (flagRepeatCargoAirworthinessCheckRes) score += 5L;
        long steadyBandCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.steadyBandCargoAirworthinessCheck(1405L, 2682L);
        score += steadyBandCargoAirworthinessCheckRes;
        boolean inspectCargoAirworthinessCheckLoungeRes = VTSCargoAirworthinessCheckValidator.inspectCargoAirworthinessCheckLounge(627L, 24L);
        if (inspectCargoAirworthinessCheckLoungeRes) score += 2L;
        long splitCargoAirworthinessCheckFeeRes = VTSCargoAirworthinessCheck.splitCargoAirworthinessCheckFee(1211L, 262L, 1243L);
        score += splitCargoAirworthinessCheckFeeRes;
        String negotiateCargoAirworthinessCheckMileageRes = VTSCargoAirworthinessCheckAdapter.negotiateCargoAirworthinessCheckMileage(1048L, "UPGRADE");
        notes = notes + (";" + negotiateCargoAirworthinessCheckMileageRes);
        boolean checkWindowCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.checkWindowCargoAirworthinessCheck(2445L, 25L, 525L);
        if (checkWindowCargoAirworthinessCheckRes) score += 3L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckCalc.crewDutyHoursCargoAirworthinessCheckStand((double) units * 2.48 + 6.0, (double) units * 1.4 + 11.6, (double) units * 3.17 + 11.9);
        score += (long) crewDutyHoursCargoAirworthinessCheckStandRes;
        String labelCargoAirworthinessCheckManifestRes = VTSCargoAirworthinessCheckMapper.labelCargoAirworthinessCheckManifest(units * 9L + 39L, units * 1L + 13L, "C");
        notes = notes + ("/" + labelCargoAirworthinessCheckManifestRes);
        String routeCargoAirworthinessCheckConnectRes = VTSCargoAirworthinessCheckPolicy.routeCargoAirworthinessCheckConnect(units * 1L + 13L, units * 5L + 19L, units * 5L + 32L);
        notes = notes + ("|" + routeCargoAirworthinessCheckConnectRes);
        List<Long> tallyBandsCargoAirworthinessCheckSectorRes = VTSCargoAirworthinessCheckJob.tallyBandsCargoAirworthinessCheckSector(new ArrayList<>(List.of(units * 6L + 22L, units * 1L + 5L, units * 2L + 12L, units * 4L + 40L)));
        score += tallyBandsCargoAirworthinessCheckSectorRes.size();
        double bagExcessFeeCargoAirworthinessCheckUpgradeRes = VTSCargoAirworthinessCheckCalc.bagExcessFeeCargoAirworthinessCheckUpgrade((double) units * 2.93 + 29.8, (double) units * 0.58 + 20.8, (double) units * 1.74 + 6.4, (double) units * 1.98 + 26.5);
        score += (long) bagExcessFeeCargoAirworthinessCheckUpgradeRes;
        String classifyCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckStand(units * 8L + 22L, units * 8L + 1L, units * 3L + 6L);
        notes = notes + ("," + classifyCargoAirworthinessCheckStandRes);
        long envelopeSumCargoAirworthinessCheckPalletRes = VTSCargoAirworthinessCheckAdapter.envelopeSumCargoAirworthinessCheckPallet(new ArrayList<>(List.of(units * 1L + 34L, units * 5L + 21L, units * 8L + 11L, units * 5L + 15L, units * 2L + 14L)));
        score += envelopeSumCargoAirworthinessCheckPalletRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.netDifferenceCargoAirworthinessCheck(new ArrayList<>(List.of(55L, 76L, 32L)), new ArrayList<>(List.of(64L, 30L, 36L)), 671L);
        score += netDifferenceCargoAirworthinessCheckRes;
        String summaryCargoAirworthinessCheckBoardingRes = VTSCargoAirworthinessCheckMapper.summaryCargoAirworthinessCheckBoarding("C", units * 1L + 18L, units * 8L + 10L);
        notes = notes + ("," + summaryCargoAirworthinessCheckBoardingRes);
        long batchCountCargoAirworthinessCheckCouponRes = VTSCargoAirworthinessCheckJob.batchCountCargoAirworthinessCheckCoupon(new ArrayList<>(List.of(10L, 46L, 48L, 4L, 38L)), 2743L);
        score += batchCountCargoAirworthinessCheckCouponRes;
        long nearestCargoAirworthinessCheckPointRes = VTSCargoAirworthinessCheck.nearestCargoAirworthinessCheckPoint(2284L, new ArrayList<>(List.of(26L, 67L, 13L, 62L, 7L)));
        score += nearestCargoAirworthinessCheckPointRes;
        double tripFuelKgCargoAirworthinessCheckDispatchRes = VTSCargoAirworthinessCheckCalc.tripFuelKgCargoAirworthinessCheckDispatch((double) units * 3.48 + 17.9, (double) units * 1.56 + 15.6, (double) units * 0.64 + 12.8, (double) units * 1.4 + 20.2);
        score += (long) tripFuelKgCargoAirworthinessCheckDispatchRes;
        long roundedPriceCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.roundedPriceCargoAirworthinessCheck(units * 5L + 13L, units * 2L + 4L, (units % 2L) == 0L);
        score += roundedPriceCargoAirworthinessCheckRes;
        String validateCargoAirworthinessCheckGateNotesRes = VTSCargoAirworthinessCheckValidator.validateCargoAirworthinessCheckGateNotes(2900L, 804L, "??");
        notes = notes + ("/" + validateCargoAirworthinessCheckGateNotesRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoAirworthinessCheckRerouteRes = VTSCargoAirworthinessCheckAdapter.negotiateCargoAirworthinessCheckReroute(2875L, "DEICE");
        notes = notes + ("," + negotiateCargoAirworthinessCheckRerouteRes);
        long absorbCargoAirworthinessCheckTailAmountRes = VTSCargoAirworthinessCheckHandler.absorbCargoAirworthinessCheckTailAmount("unknown", 2424L, 2738L);
        score += absorbCargoAirworthinessCheckTailAmountRes;
        double tripFuelKgCargoAirworthinessCheckBoardingRes = VTSCargoAirworthinessCheckCalc.tripFuelKgCargoAirworthinessCheckBoarding((double) units * 1.42 + 12.2, (double) units * 1.33 + 29.6, (double) units * 3.05 + 24.8, (double) units * 0.66 + 3.0);
        score += (long) tripFuelKgCargoAirworthinessCheckBoardingRes;
        long routeApprovalCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.routeApprovalCargoAirworthinessCheck(1474L, 498L);
        score += routeApprovalCargoAirworthinessCheckRes;
        long collapseRepeatsCargoAirworthinessCheckCargoRes = VTSCargoAirworthinessCheckJob.collapseRepeatsCargoAirworthinessCheckCargo(new ArrayList<>(List.of(units * 5L + 16L, units * 1L + 31L, units * 5L + 9L)));
        score += collapseRepeatsCargoAirworthinessCheckCargoRes;
        double turnBufferMinCargoAirworthinessCheckStandRes = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckStand((double) units * 3.72 + 28.3, (double) units * 0.84 + 5.9, (double) units * 2.22 + 16.1, (double) units * 1.27 + 4.9);
        score += (long) turnBufferMinCargoAirworthinessCheckStandRes;
        String inspectCargoAirworthinessCheckHoldNotesRes = VTSCargoAirworthinessCheckValidator.inspectCargoAirworthinessCheckHoldNotes(714L, 411L);
        notes = notes + ("|" + inspectCargoAirworthinessCheckHoldNotesRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketCargoAirworthinessCheckRes = VTSCargoAirworthinessCheck.bucketCargoAirworthinessCheck(units * 9L + 8L, units * 7L + 40L);
        score += bucketCargoAirworthinessCheckRes;
        String auditCargoAirworthinessCheckUpliftRes = VTSCargoAirworthinessCheckAuditHook.auditCargoAirworthinessCheckUplift("agent", "batch", 2274L, 617L);
        notes = notes + ("/" + auditCargoAirworthinessCheckUpliftRes);
        String wrapCargoAirworthinessCheckPaxRes = VTSCargoAirworthinessCheckAdapter.wrapCargoAirworthinessCheckPax("GALLEY", units * 9L + 8L);
        notes = notes + (";" + wrapCargoAirworthinessCheckPaxRes);
        String digestCargoAirworthinessCheckKioskRes = VTSCargoAirworthinessCheckMapper.digestCargoAirworthinessCheckKiosk(units * 9L + 6L, units * 4L + 8L);
        notes = notes + ("/" + digestCargoAirworthinessCheckKioskRes);
        boolean handleCargoAirworthinessCheckGalleyAcceptsRes = VTSCargoAirworthinessCheckHandler.handleCargoAirworthinessCheckGalleyAccepts("certify", 1662L, 472L);
        if (handleCargoAirworthinessCheckGalleyAcceptsRes) score += 3L;
        String encodeCargoAirworthinessCheckPaxRes = VTSCargoAirworthinessCheckAdapter.encodeCargoAirworthinessCheckPax(358L);
        notes = notes + ("|" + encodeCargoAirworthinessCheckPaxRes);
        long averageCargoAirworthinessCheckWeightedRes = VTSCargoAirworthinessCheck.averageCargoAirworthinessCheckWeighted(new ArrayList<>(List.of(70L, 71L, 2L, 90L)), new ArrayList<>(List.of(22L, 73L, 32L, 13L, 23L)));
        score += averageCargoAirworthinessCheckWeightedRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoAirworthinessCheck review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoAirworthinessCheckLoadRes = VTSCargoAirworthinessCheck.classifyCargoAirworthinessCheckLoad((double) units * 1.41 + 14.7, (double) units * 0.82 + 19.5, (double) units * 3.74 + 13.0);
        notes = notes + ("," + classifyCargoAirworthinessCheckLoadRes);
        double tripFuelKgCargoAirworthinessCheckUpliftRes = VTSCargoAirworthinessCheckCalc.tripFuelKgCargoAirworthinessCheckUplift((double) units * 1.26 + 11.6, (double) units * 1.6 + 7.2, (double) units * 2.35 + 21.1, (double) units * 2.18 + 9.0);
        score += (long) tripFuelKgCargoAirworthinessCheckUpliftRes;
        String snapshotCargoAirworthinessCheckCrewRes = VTSCargoAirworthinessCheckMapper.snapshotCargoAirworthinessCheckCrew(units * 4L + 38L, units * 2L + 25L);
        notes = notes + ("|" + snapshotCargoAirworthinessCheckCrewRes);
        List<Long> chunkByLoadCargoAirworthinessCheckUpgradeRes = VTSCargoAirworthinessCheckJob.chunkByLoadCargoAirworthinessCheckUpgrade(new ArrayList<>(List.of(35L, 28L, 72L, 62L, 49L)), 858L);
        score += chunkByLoadCargoAirworthinessCheckUpgradeRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoAirworthinessCheck(String caseId, long units) {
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
