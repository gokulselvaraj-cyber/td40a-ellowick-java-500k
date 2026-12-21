package com.vantersea.maintenancecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterAirworthinessCheck: runs every rule and layer of the entity in steps. */
public final class VTSCharterAirworthinessCheckReview {
    private VTSCharterAirworthinessCheckReview() {}

    // CharterAirworthinessCheck review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> allocateCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.allocateCharterAirworthinessCheck(2545L, new ArrayList<>(List.of(64L, 76L, 81L)));
        score += allocateCharterAirworthinessCheckRes.size();
        long batchCountCharterAirworthinessCheckSectorRes = VTSCharterAirworthinessCheckJob.batchCountCharterAirworthinessCheckSector(new ArrayList<>(List.of(52L, 10L, 60L, 71L)), 938L);
        score += batchCountCharterAirworthinessCheckSectorRes;
        long receiveCharterAirworthinessCheckKioskWeightRes = VTSCharterAirworthinessCheckHandler.receiveCharterAirworthinessCheckKioskWeight("unknown", 537L, 1202L);
        score += receiveCharterAirworthinessCheckKioskWeightRes;
        double reserveFuelKgCharterAirworthinessCheckLoungeRes = VTSCharterAirworthinessCheckCalc.reserveFuelKgCharterAirworthinessCheckLounge((double) units * 3.34 + 7.8, (double) units * 2.87 + 2.5, (double) units * 2.99 + 29.8);
        score += (long) reserveFuelKgCharterAirworthinessCheckLoungeRes;
        double reserveFuelKgCharterAirworthinessCheckSlottingRes = VTSCharterAirworthinessCheckCalc.reserveFuelKgCharterAirworthinessCheckSlotting((double) units * 3.9 + 3.8, (double) units * 0.79 + 3.4, (double) units * 1.7 + 22.1);
        score += (long) reserveFuelKgCharterAirworthinessCheckSlottingRes;
        long approvalForCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.approvalForCharterAirworthinessCheck(2006L, 496L);
        score += approvalForCharterAirworthinessCheckRes;
        long overflowCostCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.overflowCostCharterAirworthinessCheck(1911L, 1138L);
        score += overflowCostCharterAirworthinessCheckRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterAirworthinessCheckCouponRes = VTSCharterAirworthinessCheckAdapter.negotiateCharterAirworthinessCheckCoupon(1854L, "BELT");
        notes = notes + ("|" + negotiateCharterAirworthinessCheckCouponRes);
        double loadFactorPctCharterAirworthinessCheckTowRes = VTSCharterAirworthinessCheckCalc.loadFactorPctCharterAirworthinessCheckTow((double) units * 1.42 + 27.3, (double) units * 3.9 + 21.8);
        score += (long) loadFactorPctCharterAirworthinessCheckTowRes;
        String exportCharterAirworthinessCheckSlotRes = VTSCharterAirworthinessCheckMapper.exportCharterAirworthinessCheckSlot(units * 2L + 7L, "A");
        notes = notes + ("|" + exportCharterAirworthinessCheckSlotRes);
        String handleCharterAirworthinessCheckHangarStrictRes = VTSCharterAirworthinessCheckHandler.handleCharterAirworthinessCheckHangarStrict("certify", 465L, 21L);
        notes = notes + ("," + handleCharterAirworthinessCheckHangarStrictRes);
        double reserveFuelKgCharterAirworthinessCheckWeatherRes = VTSCharterAirworthinessCheckCalc.reserveFuelKgCharterAirworthinessCheckWeather((double) units * 1.33 + 7.3, (double) units * 1.66 + 20.3, (double) units * 2.9 + 23.0);
        score += (long) reserveFuelKgCharterAirworthinessCheckWeatherRes;
        String windowNowCharterAirworthinessCheckMileageRes = VTSCharterAirworthinessCheckSchedule.windowNowCharterAirworthinessCheckMileage(2249L, 1323L);
        notes = notes + (";" + windowNowCharterAirworthinessCheckMileageRes);
        long bandIndexCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.bandIndexCharterAirworthinessCheck(564L, new ArrayList<>(List.of(78L, 38L, 21L)));
        score += bandIndexCharterAirworthinessCheckRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterAirworthinessCheckWeatherRes = VTSCharterAirworthinessCheckMapper.summaryCharterAirworthinessCheckWeather(units * 1L + 40L, "A");
        notes = notes + (";" + summaryCharterAirworthinessCheckWeatherRes);
        long decodeCharterAirworthinessCheckMealRes = VTSCharterAirworthinessCheckAdapter.decodeCharterAirworthinessCheckMeal("MILEAGE");
        score += decodeCharterAirworthinessCheckMealRes;
        double tripFuelKgCharterAirworthinessCheckUpliftRes = VTSCharterAirworthinessCheckCalc.tripFuelKgCharterAirworthinessCheckUplift((double) units * 2.19 + 23.4, (double) units * 3.35 + 4.2, (double) units * 3.29 + 5.7, (double) units * 1.04 + 11.7);
        score += (long) tripFuelKgCharterAirworthinessCheckUpliftRes;
        boolean vetCharterAirworthinessCheckCabinOkRes = VTSCharterAirworthinessCheckValidator.vetCharterAirworthinessCheckCabinOk(2663L, "??");
        if (vetCharterAirworthinessCheckCabinOkRes) score += 6L;
        long weighCharterAirworthinessCheckAgingRes = VTSCharterAirworthinessCheck.weighCharterAirworthinessCheckAging(2900L, 956L);
        score += weighCharterAirworthinessCheckAgingRes;
        String viewCharterAirworthinessCheckUpgradeRes = VTSCharterAirworthinessCheckMapper.viewCharterAirworthinessCheckUpgrade("A", units * 6L + 20L);
        notes = notes + ("|" + viewCharterAirworthinessCheckUpgradeRes);
        String inspectCharterAirworthinessCheckCrewNotesRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckCrewNotes(728L, 1140L);
        notes = notes + (";" + inspectCharterAirworthinessCheckCrewNotesRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterAirworthinessCheckTowRes = VTSCharterAirworthinessCheckCalc.ancillaryShareCharterAirworthinessCheckTow((double) units * 0.85 + 19.8, (double) units * 0.95 + 23.3);
        score += (long) ancillaryShareCharterAirworthinessCheckTowRes;
        long vetCharterAirworthinessCheckLoadErrorsRes = VTSCharterAirworthinessCheckValidator.vetCharterAirworthinessCheckLoadErrors(units * 4L + 8L, units * 8L + 27L);
        score += vetCharterAirworthinessCheckLoadErrorsRes;
        String judgeCharterAirworthinessCheckCargoScoreRes = VTSCharterAirworthinessCheckPolicy.judgeCharterAirworthinessCheckCargoScore(2905L, 1347L, 357L);
        notes = notes + (";" + judgeCharterAirworthinessCheckCargoScoreRes);
        long missedRunsCharterAirworthinessCheckUpgradeRes = VTSCharterAirworthinessCheckSchedule.missedRunsCharterAirworthinessCheckUpgrade(units * 1L + 12L, units * 5L + 13L);
        score += missedRunsCharterAirworthinessCheckUpgradeRes;
        long nextOpenDayCharterAirworthinessCheckPalletRes = VTSCharterAirworthinessCheckSchedule.nextOpenDayCharterAirworthinessCheckPallet(291L, new ArrayList<>(List.of(37L, 66L, 71L, 47L)));
        score += nextOpenDayCharterAirworthinessCheckPalletRes;
        boolean isEligibleCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.isEligibleCharterAirworthinessCheck(units * 2L + 7L, units * 4L + 7L, units * 9L + 14L);
        if (isEligibleCharterAirworthinessCheckRes) score += 1L;
        long bestOfferCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.bestOfferCharterAirworthinessCheck(1126L, 47L, false);
        score += bestOfferCharterAirworthinessCheckRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long compoundCharterAirworthinessCheckPenaltyRes = VTSCharterAirworthinessCheck.compoundCharterAirworthinessCheckPenalty(units * 9L + 25L, units * 7L + 18L);
        score += compoundCharterAirworthinessCheckPenaltyRes;
        double bagExcessFeeCharterAirworthinessCheckWeatherRes = VTSCharterAirworthinessCheckCalc.bagExcessFeeCharterAirworthinessCheckWeather((double) units * 1.74 + 21.8, (double) units * 1.24 + 17.1, (double) units * 1.61 + 18.5, (double) units * 1.42 + 10.8);
        score += (long) bagExcessFeeCharterAirworthinessCheckWeatherRes;
        long sampledSumCharterAirworthinessCheckTaxiRes = VTSCharterAirworthinessCheckJob.sampledSumCharterAirworthinessCheckTaxi(new ArrayList<>(List.of(units * 7L + 24L, units * 6L + 6L, units * 7L + 5L, units * 6L + 37L)));
        score += sampledSumCharterAirworthinessCheckTaxiRes;
        double yieldPerMileCharterAirworthinessCheckManifestRes = VTSCharterAirworthinessCheckCalc.yieldPerMileCharterAirworthinessCheckManifest((double) units * 3.02 + 17.3, (double) units * 3.96 + 21.7);
        score += (long) yieldPerMileCharterAirworthinessCheckManifestRes;
        boolean enforceCharterAirworthinessCheckLimitRes = VTSCharterAirworthinessCheck.enforceCharterAirworthinessCheckLimit(22.6, 15.8, 31.6);
        if (enforceCharterAirworthinessCheckLimitRes) score += 8L;
        long longestStreakCharterAirworthinessCheckKioskRes = VTSCharterAirworthinessCheckJob.longestStreakCharterAirworthinessCheckKiosk(new ArrayList<>(List.of(38L, 74L, 70L, 36L, 39L)), 1083L);
        score += longestStreakCharterAirworthinessCheckKioskRes;
        long netDifferenceCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.netDifferenceCharterAirworthinessCheck(new ArrayList<>(List.of(19L, 39L, 21L)), new ArrayList<>(List.of(70L, 64L, 80L)), 309L);
        score += netDifferenceCharterAirworthinessCheckRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterAirworthinessCheckUpgradeRes = VTSCharterAirworthinessCheckAdapter.wrapCharterAirworthinessCheckUpgrade("??", 1351L);
        notes = notes + ("," + wrapCharterAirworthinessCheckUpgradeRes);
        long batchCountCharterAirworthinessCheckDispatchRes = VTSCharterAirworthinessCheckJob.batchCountCharterAirworthinessCheckDispatch(new ArrayList<>(List.of(25L, 62L, 59L, 89L, 86L)), 2015L);
        score += batchCountCharterAirworthinessCheckDispatchRes;
        long inspectCharterAirworthinessCheckPalletMaskRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckPalletMask(units * 5L + 32L, "??");
        score += inspectCharterAirworthinessCheckPalletMaskRes;
        double deiceFluidLitresCharterAirworthinessCheckTailRes = VTSCharterAirworthinessCheckCalc.deiceFluidLitresCharterAirworthinessCheckTail((double) units * 2.33 + 12.3, (double) units * 0.82 + 18.1, (double) units * 2.79 + 15.4);
        score += (long) deiceFluidLitresCharterAirworthinessCheckTailRes;
        List<Long> spreadCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.spreadCharterAirworthinessCheck(708L, new ArrayList<>(List.of(31L, 85L, 42L, 44L, 35L)));
        score += spreadCharterAirworthinessCheckRes.size();
        String gradeCharterAirworthinessCheckCouponRes = VTSCharterAirworthinessCheckPolicy.gradeCharterAirworthinessCheckCoupon(units * 1L + 2L, units * 4L + 31L, units * 6L + 7L);
        notes = notes + ("," + gradeCharterAirworthinessCheckCouponRes);
        long parityCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.parityCharterAirworthinessCheck(924L);
        score += parityCharterAirworthinessCheckRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterAirworthinessCheckRadarRes = VTSCharterAirworthinessCheckAdapter.negotiateCharterAirworthinessCheckRadar(1874L, "VALID");
        notes = notes + ("," + negotiateCharterAirworthinessCheckRadarRes);
        long longestStreakCharterAirworthinessCheckHangarRes = VTSCharterAirworthinessCheckJob.longestStreakCharterAirworthinessCheckHangar(new ArrayList<>(List.of(2L, 67L, 87L, 5L)), 1166L);
        score += longestStreakCharterAirworthinessCheckHangarRes;
        String judgeCharterAirworthinessCheckConnectTreeRes = VTSCharterAirworthinessCheckPolicy.judgeCharterAirworthinessCheckConnectTree(830L, 1620L, 818L);
        notes = notes + ("/" + judgeCharterAirworthinessCheckConnectTreeRes);
        long modularCharterAirworthinessCheckKeyRes = VTSCharterAirworthinessCheck.modularCharterAirworthinessCheckKey(1826L);
        score += modularCharterAirworthinessCheckKeyRes;
        String viewCharterAirworthinessCheckUpliftRes = VTSCharterAirworthinessCheckMapper.viewCharterAirworthinessCheckUplift("B", units * 6L + 32L);
        notes = notes + ("," + viewCharterAirworthinessCheckUpliftRes);
        String judgeCharterAirworthinessCheckApronLadderRes = VTSCharterAirworthinessCheckPolicy.judgeCharterAirworthinessCheckApronLadder(units * 9L + 34L, units * 4L + 23L);
        notes = notes + ("|" + judgeCharterAirworthinessCheckApronLadderRes);
        String checkpointCharterAirworthinessCheckPalletRes = VTSCharterAirworthinessCheckAuditHook.checkpointCharterAirworthinessCheckPallet("desk", 783L);
        notes = notes + ("/" + checkpointCharterAirworthinessCheckPalletRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterAirworthinessCheckSlottingRes = VTSCharterAirworthinessCheckJob.longestStreakCharterAirworthinessCheckSlotting(new ArrayList<>(List.of(18L, 45L, 5L, 84L)), 621L);
        score += longestStreakCharterAirworthinessCheckSlottingRes;
        String encodeCharterAirworthinessCheckConnectRes = VTSCharterAirworthinessCheckAdapter.encodeCharterAirworthinessCheckConnect(26L);
        notes = notes + ("," + encodeCharterAirworthinessCheckConnectRes);
        String gaugeCharterAirworthinessCheckFillRes = VTSCharterAirworthinessCheck.gaugeCharterAirworthinessCheckFill(units * 2L + 29L, units * 5L + 27L);
        notes = notes + ("/" + gaugeCharterAirworthinessCheckFillRes);
        String gradeCharterAirworthinessCheckGateScoreRes = VTSCharterAirworthinessCheckPolicy.gradeCharterAirworthinessCheckGateScore(2071L, 129L, 895L);
        notes = notes + ("|" + gradeCharterAirworthinessCheckGateScoreRes);
        long collapseRepeatsCharterAirworthinessCheckSlotRes = VTSCharterAirworthinessCheckJob.collapseRepeatsCharterAirworthinessCheckSlot(new ArrayList<>(List.of(units * 8L + 39L, units * 1L + 37L, units * 5L + 19L, units * 3L + 3L, units * 5L + 39L)));
        score += collapseRepeatsCharterAirworthinessCheckSlotRes;
        String exportCharterAirworthinessCheckManifestRes = VTSCharterAirworthinessCheckMapper.exportCharterAirworthinessCheckManifest(units * 8L + 17L, "B");
        notes = notes + (";" + exportCharterAirworthinessCheckManifestRes);
        long nextRunCharterAirworthinessCheckSectorRes = VTSCharterAirworthinessCheckSchedule.nextRunCharterAirworthinessCheckSector(1481L);
        score += nextRunCharterAirworthinessCheckSectorRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterAirworthinessCheckConnectRes = VTSCharterAirworthinessCheckCalc.deiceFluidLitresCharterAirworthinessCheckConnect((double) units * 2.21 + 16.3, (double) units * 1.07 + 11.9, (double) units * 3.45 + 28.5);
        score += (long) deiceFluidLitresCharterAirworthinessCheckConnectRes;
        long spreadOfCharterAirworthinessCheckBagRes = VTSCharterAirworthinessCheckJob.spreadOfCharterAirworthinessCheckBag(new ArrayList<>(List.of(units * 8L + 31L, units * 1L + 21L, units * 2L + 33L, units * 2L + 17L)));
        score += spreadOfCharterAirworthinessCheckBagRes;
        long stepsPassedCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.stepsPassedCharterAirworthinessCheck(2139L, new ArrayList<>(List.of(11L, 59L, 47L, 74L)));
        score += stepsPassedCharterAirworthinessCheckRes;
        String wrapCharterAirworthinessCheckTowRes = VTSCharterAirworthinessCheckAdapter.wrapCharterAirworthinessCheckTow("TAXI", units * 9L + 32L);
        notes = notes + ("/" + wrapCharterAirworthinessCheckTowRes);
        String auditCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.auditCharterAirworthinessCheck(caseId + "-b", caseId + "-b", units * 3L + 21L, units * 4L + 31L);
        notes = notes + (";" + auditCharterAirworthinessCheckRes);
        String labelCharterAirworthinessCheckBoardingRes = VTSCharterAirworthinessCheckMapper.labelCharterAirworthinessCheckBoarding(units * 7L + 39L, "B");
        notes = notes + ("/" + labelCharterAirworthinessCheckBoardingRes);
        String stampCharterAirworthinessCheckHangarRes = VTSCharterAirworthinessCheckAuditHook.stampCharterAirworthinessCheckHangar(caseId + "-c", caseId + "-b", units * 6L + 33L, units * 7L + 15L);
        notes = notes + ("/" + stampCharterAirworthinessCheckHangarRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.stateOfServiceCharterAirworthinessCheck(units * 1L + 14L, units * 5L + 26L);
        notes = notes + ("," + stateOfServiceCharterAirworthinessCheckRes);
        boolean checkCharterAirworthinessCheckCrewOkRes = VTSCharterAirworthinessCheckValidator.checkCharterAirworthinessCheckCrewOk(units * 6L + 28L, units * 7L + 20L);
        if (checkCharterAirworthinessCheckCrewOkRes) score += 9L;
        long nextOpenDayCharterAirworthinessCheckRadarRes = VTSCharterAirworthinessCheckSchedule.nextOpenDayCharterAirworthinessCheckRadar(2881L, new ArrayList<>(List.of(39L, 82L, 32L, 59L)));
        score += nextOpenDayCharterAirworthinessCheckRadarRes;
        String settledStateCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.settledStateCharterAirworthinessCheck(new ArrayList<>(List.of(units * 1L + 36L, units * 8L + 11L, units * 5L + 15L, units * 1L + 5L)));
        notes = notes + ("/" + settledStateCharterAirworthinessCheckRes);
        String judgeCharterAirworthinessCheckConnectMemberRes = VTSCharterAirworthinessCheckPolicy.judgeCharterAirworthinessCheckConnectMember(2703L, 996L, true);
        notes = notes + ("/" + judgeCharterAirworthinessCheckConnectMemberRes);
        long interpolateCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.interpolateCharterAirworthinessCheck(2689L);
        score += interpolateCharterAirworthinessCheckRes;
        String encodeCharterAirworthinessCheckTaxiRes = VTSCharterAirworthinessCheckAdapter.encodeCharterAirworthinessCheckTaxi(1234L);
        notes = notes + ("," + encodeCharterAirworthinessCheckTaxiRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCharterAirworthinessCheckManifestOkRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckManifestOk(2991L, "??");
        if (inspectCharterAirworthinessCheckManifestOkRes) score += 9L;
        long batchCountCharterAirworthinessCheckPushbackRes = VTSCharterAirworthinessCheckJob.batchCountCharterAirworthinessCheckPushback(new ArrayList<>(List.of(41L, 48L, 16L)), 1793L);
        score += batchCountCharterAirworthinessCheckPushbackRes;
        String absorbCharterAirworthinessCheckMileageStrictRes = VTSCharterAirworthinessCheckHandler.absorbCharterAirworthinessCheckMileageStrict("lapse", 1977L, 20L);
        notes = notes + ("|" + absorbCharterAirworthinessCheckMileageStrictRes);
        String checkCharterAirworthinessCheckDispatchNotesRes = VTSCharterAirworthinessCheckValidator.checkCharterAirworthinessCheckDispatchNotes(2462L, "B");
        notes = notes + (";" + checkCharterAirworthinessCheckDispatchNotesRes);
        String negotiateCharterAirworthinessCheckCouponCrewRes = VTSCharterAirworthinessCheckAdapter.negotiateCharterAirworthinessCheckCouponCrew(2007L, "STAND");
        notes = notes + ("," + negotiateCharterAirworthinessCheckCouponCrewRes);
        String windowNowCharterAirworthinessCheckApronRes = VTSCharterAirworthinessCheckSchedule.windowNowCharterAirworthinessCheckApron(units * 3L + 16L, units * 8L + 39L);
        notes = notes + ("/" + windowNowCharterAirworthinessCheckApronRes);
        String vetCharterAirworthinessCheckTurnNotesRes = VTSCharterAirworthinessCheckValidator.vetCharterAirworthinessCheckTurnNotes(units * 3L + 21L, "B");
        notes = notes + ("/" + vetCharterAirworthinessCheckTurnNotesRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterAirworthinessCheckManifestRes = VTSCharterAirworthinessCheckSchedule.nextRunCharterAirworthinessCheckManifest(1979L);
        score += nextRunCharterAirworthinessCheckManifestRes;
        List<Long> chunkByLoadCharterAirworthinessCheckMileageRes = VTSCharterAirworthinessCheckJob.chunkByLoadCharterAirworthinessCheckMileage(new ArrayList<>(List.of(units * 5L + 33L, units * 7L + 12L, units * 8L + 8L, units * 1L + 30L)), units * 4L + 4L);
        score += chunkByLoadCharterAirworthinessCheckMileageRes.size();
        double deiceFluidLitresCharterAirworthinessCheckWeatherRes = VTSCharterAirworthinessCheckCalc.deiceFluidLitresCharterAirworthinessCheckWeather((double) units * 1.74 + 18.7, (double) units * 3.27 + 13.6, (double) units * 0.8 + 6.6);
        score += (long) deiceFluidLitresCharterAirworthinessCheckWeatherRes;
        String severityCharterAirworthinessCheckDispatchRes = VTSCharterAirworthinessCheckAuditHook.severityCharterAirworthinessCheckDispatch(caseId + "-d", units * 5L + 18L, units * 5L + 31L);
        notes = notes + ("|" + severityCharterAirworthinessCheckDispatchRes);
        long nearestCharterAirworthinessCheckPointRes = VTSCharterAirworthinessCheck.nearestCharterAirworthinessCheckPoint(units * 8L + 2L, new ArrayList<>(List.of(units * 2L + 28L, units * 6L + 5L, units * 7L + 36L, units * 4L + 13L, units * 1L + 18L)));
        score += nearestCharterAirworthinessCheckPointRes;
        String auditCharterAirworthinessCheckMealRes = VTSCharterAirworthinessCheckAuditHook.auditCharterAirworthinessCheckMeal("ops", "ops", 487L, 2623L);
        notes = notes + ("," + auditCharterAirworthinessCheckMealRes);
        boolean canProcessCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.canProcessCharterAirworthinessCheck(758L, 2730L, 1618L);
        if (canProcessCharterAirworthinessCheckRes) score += 7L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.rationCharterAirworthinessCheck(new ArrayList<>(List.of(units * 3L + 33L, units * 4L + 5L, units * 4L + 16L, units * 6L + 31L)), units * 7L + 28L);
        score += rationCharterAirworthinessCheckRes.size();
        List<Long> tallyBandsCharterAirworthinessCheckSectorRes = VTSCharterAirworthinessCheckJob.tallyBandsCharterAirworthinessCheckSector(new ArrayList<>(List.of(units * 6L + 37L, units * 1L + 15L, units * 3L + 5L, units * 6L + 37L)));
        score += tallyBandsCharterAirworthinessCheckSectorRes.size();
        String trailCharterAirworthinessCheckMealRes = VTSCharterAirworthinessCheckAuditHook.trailCharterAirworthinessCheckMeal(caseId + "-a", caseId + "-d", units * 9L + 17L, units * 3L + 40L);
        notes = notes + (";" + trailCharterAirworthinessCheckMealRes);
        long trendCharterAirworthinessCheckOutlookRes = VTSCharterAirworthinessCheck.trendCharterAirworthinessCheckOutlook(new ArrayList<>(List.of(13L, 37L, 12L, 44L, 51L)), 2905L);
        score += trendCharterAirworthinessCheckOutlookRes;
        long excessCharterAirworthinessCheckTaxiRes = VTSCharterAirworthinessCheckJob.excessCharterAirworthinessCheckTaxi(new ArrayList<>(List.of(units * 6L + 14L, units * 6L + 26L, units * 9L + 26L, units * 1L + 21L)), units * 6L + 32L);
        score += excessCharterAirworthinessCheckTaxiRes;
        long discountCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.discountCharterAirworthinessCheck(554L, 1589L, true);
        score += discountCharterAirworthinessCheckRes;
        long reactCharterAirworthinessCheckBoardingAmountRes = VTSCharterAirworthinessCheckHandler.reactCharterAirworthinessCheckBoardingAmount("start", 1301L, 1507L);
        score += reactCharterAirworthinessCheckBoardingAmountRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCharterAirworthinessCheckCouponNotesRes = VTSCharterAirworthinessCheckValidator.validateCharterAirworthinessCheckCouponNotes(units * 5L + 33L, units * 1L + 40L);
        notes = notes + ("," + validateCharterAirworthinessCheckCouponNotesRes);
        String routeCharterAirworthinessCheckBeltScoreRes = VTSCharterAirworthinessCheckPolicy.routeCharterAirworthinessCheckBeltScore(units * 8L + 37L, units * 1L + 32L, units * 6L + 34L);
        notes = notes + (";" + routeCharterAirworthinessCheckBeltScoreRes);
        List<Long> chunkByLoadCharterAirworthinessCheckHoldRes = VTSCharterAirworthinessCheckJob.chunkByLoadCharterAirworthinessCheckHold(new ArrayList<>(List.of(55L, 54L, 48L, 47L)), 2704L);
        score += chunkByLoadCharterAirworthinessCheckHoldRes.size();
        long longestStreakCharterAirworthinessCheckTurnRes = VTSCharterAirworthinessCheckJob.longestStreakCharterAirworthinessCheckTurn(new ArrayList<>(List.of(28L, 81L, 3L, 53L)), 248L);
        score += longestStreakCharterAirworthinessCheckTurnRes;
        String receiveCharterAirworthinessCheckCargoStrictRes = VTSCharterAirworthinessCheckHandler.receiveCharterAirworthinessCheckCargoStrict("lapse", 1695L, 12L);
        notes = notes + ("," + receiveCharterAirworthinessCheckCargoStrictRes);
        long excessCharterAirworthinessCheckStandRes = VTSCharterAirworthinessCheckJob.excessCharterAirworthinessCheckStand(new ArrayList<>(List.of(86L, 31L, 39L, 23L, 70L)), 2050L);
        score += excessCharterAirworthinessCheckStandRes;
        double delayCompensationCharterAirworthinessCheckRadarRes = VTSCharterAirworthinessCheckCalc.delayCompensationCharterAirworthinessCheckRadar((double) units * 1.35 + 16.1, (double) units * 1.55 + 18.5, (double) units * 1.78 + 12.3, (double) units * 1.49 + 11.2, (double) units * 2.79 + 12.6);
        score += (long) delayCompensationCharterAirworthinessCheckRadarRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateCharterAirworthinessCheckTwinRes = VTSCharterAirworthinessCheck.locateCharterAirworthinessCheckTwin(new ArrayList<>(List.of(units * 5L + 21L, units * 2L + 20L, units * 7L + 29L)), units * 2L + 38L, units * 6L + 37L);
        score += locateCharterAirworthinessCheckTwinRes;
        String negotiateCharterAirworthinessCheckSlotRes = VTSCharterAirworthinessCheckAdapter.negotiateCharterAirworthinessCheckSlot(1940L, "MEAL");
        notes = notes + (";" + negotiateCharterAirworthinessCheckSlotRes);
        double crewDutyHoursCharterAirworthinessCheckUpliftRes = VTSCharterAirworthinessCheckCalc.crewDutyHoursCharterAirworthinessCheckUplift((double) units * 1.6 + 23.1, (double) units * 1.3 + 2.1, (double) units * 2.54 + 23.6);
        score += (long) crewDutyHoursCharterAirworthinessCheckUpliftRes;
        boolean inspectCharterAirworthinessCheckStandOkRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckStandOk(units * 4L + 36L, "A");
        if (inspectCharterAirworthinessCheckStandOkRes) score += 8L;
        String wrapCharterAirworthinessCheckWeatherRes = VTSCharterAirworthinessCheckAdapter.wrapCharterAirworthinessCheckWeather("??", 1696L);
        notes = notes + ("/" + wrapCharterAirworthinessCheckWeatherRes);
        String routeCharterAirworthinessCheckCabinLadderRes = VTSCharterAirworthinessCheckPolicy.routeCharterAirworthinessCheckCabinLadder(2478L, 406L);
        notes = notes + ("|" + routeCharterAirworthinessCheckCabinLadderRes);
        String decideCharterAirworthinessCheckCargoLadderRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckCargoLadder(779L, 2711L);
        notes = notes + ("/" + decideCharterAirworthinessCheckCargoLadderRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterAirworthinessCheckWeatherAmountRes = VTSCharterAirworthinessCheckHandler.absorbCharterAirworthinessCheckWeatherAmount("lapse", units * 9L + 26L, units * 5L + 20L);
        score += absorbCharterAirworthinessCheckWeatherAmountRes;
        long trimmedAverageCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.trimmedAverageCharterAirworthinessCheck(new ArrayList<>(List.of(74L, 29L, 82L, 78L)), new ArrayList<>(List.of(28L, 79L, 3L, 86L)));
        score += trimmedAverageCharterAirworthinessCheckRes;
        long reconcileCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.reconcileCharterAirworthinessCheck(new ArrayList<>(List.of(44L, 24L, 59L, 53L, 52L)), new ArrayList<>(List.of(33L, 22L, 64L, 90L, 80L)), 552L);
        score += reconcileCharterAirworthinessCheckRes;
        long receiveCharterAirworthinessCheckRampAmountRes = VTSCharterAirworthinessCheckHandler.receiveCharterAirworthinessCheckRampAmount("certify", units * 7L + 1L, units * 9L + 30L);
        score += receiveCharterAirworthinessCheckRampAmountRes;
        long batchCountCharterAirworthinessCheckBoardingRes = VTSCharterAirworthinessCheckJob.batchCountCharterAirworthinessCheckBoarding(new ArrayList<>(List.of(85L, 85L, 23L, 69L)), 3000L);
        score += batchCountCharterAirworthinessCheckBoardingRes;
        String wrapCharterAirworthinessCheckDeiceRes = VTSCharterAirworthinessCheckAdapter.wrapCharterAirworthinessCheckDeice("DUE", 2776L);
        notes = notes + ("/" + wrapCharterAirworthinessCheckDeiceRes);
        String rateCharterAirworthinessCheckMileageTreeRes = VTSCharterAirworthinessCheckPolicy.rateCharterAirworthinessCheckMileageTree(units * 5L + 23L, units * 9L + 27L, units * 1L + 38L);
        notes = notes + ("," + rateCharterAirworthinessCheckMileageTreeRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterAirworthinessCheckGalleyScoreRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckGalleyScore(2666L, 474L, 2257L);
        notes = notes + ("," + decideCharterAirworthinessCheckGalleyScoreRes);
        long vetCharterAirworthinessCheckBlockErrorsRes = VTSCharterAirworthinessCheckValidator.vetCharterAirworthinessCheckBlockErrors(units * 5L + 15L, "C");
        score += vetCharterAirworthinessCheckBlockErrorsRes;
        long routeApprovalCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.routeApprovalCharterAirworthinessCheck(units * 4L + 36L, units * 6L + 37L);
        score += routeApprovalCharterAirworthinessCheckRes;
        String rateCharterAirworthinessCheckGateLadderRes = VTSCharterAirworthinessCheckPolicy.rateCharterAirworthinessCheckGateLadder(2500L, 2955L);
        notes = notes + ("|" + rateCharterAirworthinessCheckGateLadderRes);
        long nextRunCharterAirworthinessCheckSlottingRes = VTSCharterAirworthinessCheckSchedule.nextRunCharterAirworthinessCheckSlotting(units * 6L + 33L);
        score += nextRunCharterAirworthinessCheckSlottingRes;
        String trailCharterAirworthinessCheckSlottingRes = VTSCharterAirworthinessCheckAuditHook.trailCharterAirworthinessCheckSlotting("agent", "batch", 1359L, 1185L);
        notes = notes + ("|" + trailCharterAirworthinessCheckSlottingRes);
        String exportCharterAirworthinessCheckBlockRes = VTSCharterAirworthinessCheckMapper.exportCharterAirworthinessCheckBlock("C", units * 5L + 18L);
        notes = notes + ("/" + exportCharterAirworthinessCheckBlockRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterAirworthinessCheckRerouteNotesRes = VTSCharterAirworthinessCheckValidator.checkCharterAirworthinessCheckRerouteNotes(units * 6L + 13L, "A");
        notes = notes + ("/" + checkCharterAirworthinessCheckRerouteNotesRes);
        long delayCharterAirworthinessCheckRetryRes = VTSCharterAirworthinessCheck.delayCharterAirworthinessCheckRetry(188L, 818L, 181L);
        score += delayCharterAirworthinessCheckRetryRes;
        String wrapCharterAirworthinessCheckConnectRes = VTSCharterAirworthinessCheckAdapter.wrapCharterAirworthinessCheckConnect("FUEL", 2192L);
        notes = notes + ("/" + wrapCharterAirworthinessCheckConnectRes);
        long prorateCharterAirworthinessCheckDaysRes = VTSCharterAirworthinessCheck.prorateCharterAirworthinessCheckDays(1993L, 1641L, 226L);
        score += prorateCharterAirworthinessCheckDaysRes;
        String trailCharterAirworthinessCheckSlottingLoungeRes = VTSCharterAirworthinessCheckAuditHook.trailCharterAirworthinessCheckSlottingLounge(caseId + "-a", caseId + "-c", units * 5L + 32L, units * 4L + 29L);
        notes = notes + ("|" + trailCharterAirworthinessCheckSlottingLoungeRes);
        boolean isDueCharterAirworthinessCheckTowRes = VTSCharterAirworthinessCheckSchedule.isDueCharterAirworthinessCheckTow(2140L, 1457L, 2035L);
        if (isDueCharterAirworthinessCheckTowRes) score += 1L;
        long inspectCharterAirworthinessCheckBeltMaskRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckBeltMask(1572L, "B");
        score += inspectCharterAirworthinessCheckBeltMaskRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterAirworthinessCheckConnectRes = VTSCharterAirworthinessCheckHandler.absorbCharterAirworthinessCheckConnect("sector", units * 4L + 1L);
        notes = notes + ("/" + absorbCharterAirworthinessCheckConnectRes);
        long dominantCharterAirworthinessCheckLineRes = VTSCharterAirworthinessCheck.dominantCharterAirworthinessCheckLine(new ArrayList<>(List.of(units * 6L + 32L, units * 2L + 30L, units * 8L + 28L, units * 1L + 5L, units * 1L + 1L)), new ArrayList<>(List.of(units * 2L + 7L, units * 4L + 8L, units * 7L + 5L, units * 8L + 29L)));
        score += dominantCharterAirworthinessCheckLineRes;
        String labelCharterAirworthinessCheckHangarRes = VTSCharterAirworthinessCheckMapper.labelCharterAirworthinessCheckHangar("C", units * 9L + 31L);
        notes = notes + ("/" + labelCharterAirworthinessCheckHangarRes);
        long runningBalanceCharterAirworthinessCheckLoadRes = VTSCharterAirworthinessCheckJob.runningBalanceCharterAirworthinessCheckLoad(new ArrayList<>(List.of(30L, 90L, 80L, 19L, 10L)), 2941L);
        score += runningBalanceCharterAirworthinessCheckLoadRes;
        long longestStreakCharterAirworthinessCheckRadarRes = VTSCharterAirworthinessCheckJob.longestStreakCharterAirworthinessCheckRadar(new ArrayList<>(List.of(89L, 62L, 77L, 29L, 32L)), 1263L);
        score += longestStreakCharterAirworthinessCheckRadarRes;
        List<Long> tallyBandsCharterAirworthinessCheckKioskRes = VTSCharterAirworthinessCheckJob.tallyBandsCharterAirworthinessCheckKiosk(new ArrayList<>(List.of(units * 7L + 23L, units * 4L + 30L, units * 5L + 18L)));
        score += tallyBandsCharterAirworthinessCheckKioskRes.size();
        boolean checkWindowCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.checkWindowCharterAirworthinessCheck(1143L, 657L, 2162L);
        if (checkWindowCharterAirworthinessCheckRes) score += 7L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterAirworthinessCheckTowRes = VTSCharterAirworthinessCheckMapper.labelCharterAirworthinessCheckTow(units * 2L + 15L, "C");
        notes = notes + ("/" + labelCharterAirworthinessCheckTowRes);
        double yieldPerMileCharterAirworthinessCheckRadarRes = VTSCharterAirworthinessCheckCalc.yieldPerMileCharterAirworthinessCheckRadar((double) units * 1.72 + 5.0, (double) units * 2.45 + 8.3);
        score += (long) yieldPerMileCharterAirworthinessCheckRadarRes;
        long inspectCharterAirworthinessCheckDispatchMaskRes = VTSCharterAirworthinessCheckValidator.inspectCharterAirworthinessCheckDispatchMask(530L, 66L);
        score += inspectCharterAirworthinessCheckDispatchMaskRes;
        long validateCharterAirworthinessCheckConnectMaskRes = VTSCharterAirworthinessCheckValidator.validateCharterAirworthinessCheckConnectMask(1919L, "??");
        score += validateCharterAirworthinessCheckConnectMaskRes;
        List<Long> chunkByLoadCharterAirworthinessCheckConnectRes = VTSCharterAirworthinessCheckJob.chunkByLoadCharterAirworthinessCheckConnect(new ArrayList<>(List.of(36L, 86L, 40L, 32L)), 586L);
        score += chunkByLoadCharterAirworthinessCheckConnectRes.size();
        long pointsLoadingCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.pointsLoadingCharterAirworthinessCheck(1965L, 2975L);
        score += pointsLoadingCharterAirworthinessCheckRes;
        long screenCharterAirworthinessCheckRerouteErrorsRes = VTSCharterAirworthinessCheckValidator.screenCharterAirworthinessCheckRerouteErrors(1321L, 1253L);
        score += screenCharterAirworthinessCheckRerouteErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterAirworthinessCheckBagMemberRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckBagMember(units * 8L + 24L, units * 7L + 16L, (units % 2L) == 0L);
        notes = notes + ("/" + decideCharterAirworthinessCheckBagMemberRes);
        double reserveFuelKgCharterAirworthinessCheckBagRes = VTSCharterAirworthinessCheckCalc.reserveFuelKgCharterAirworthinessCheckBag((double) units * 1.41 + 27.8, (double) units * 3.57 + 8.3, (double) units * 3.86 + 14.1);
        score += (long) reserveFuelKgCharterAirworthinessCheckBagRes;
        String gradeCharterAirworthinessCheckSlotTreeRes = VTSCharterAirworthinessCheckPolicy.gradeCharterAirworthinessCheckSlotTree(units * 2L + 25L, units * 2L + 23L, units * 5L + 20L);
        notes = notes + ("/" + gradeCharterAirworthinessCheckSlotTreeRes);
        String snapshotCharterAirworthinessCheckDispatchRes = VTSCharterAirworthinessCheckMapper.snapshotCharterAirworthinessCheckDispatch(units * 9L + 2L, "A");
        notes = notes + ("," + snapshotCharterAirworthinessCheckDispatchRes);
        long collapseRepeatsCharterAirworthinessCheckApronRes = VTSCharterAirworthinessCheckJob.collapseRepeatsCharterAirworthinessCheckApron(new ArrayList<>(List.of(units * 5L + 1L, units * 3L + 7L, units * 5L + 24L, units * 5L + 34L)));
        score += collapseRepeatsCharterAirworthinessCheckApronRes;
        String trailCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.trailCharterAirworthinessCheck(caseId + "-d", caseId + "-a", units * 1L + 21L, units * 3L + 29L);
        notes = notes + ("|" + trailCharterAirworthinessCheckRes);
        long weighCharterAirworthinessCheckPriorityRes = VTSCharterAirworthinessCheck.weighCharterAirworthinessCheckPriority(2501L, 311L, 2772L, false);
        score += weighCharterAirworthinessCheckPriorityRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterAirworthinessCheckUpliftRes = VTSCharterAirworthinessCheckSchedule.isDueCharterAirworthinessCheckUplift(848L, 412L, 2103L);
        if (isDueCharterAirworthinessCheckUpliftRes) score += 5L;
        long envelopeSumCharterAirworthinessCheckHoldRes = VTSCharterAirworthinessCheckAdapter.envelopeSumCharterAirworthinessCheckHold(new ArrayList<>(List.of(units * 8L + 14L, units * 4L + 19L, units * 8L + 36L, units * 3L + 19L, units * 6L + 37L)));
        score += envelopeSumCharterAirworthinessCheckHoldRes;
        String viewCharterAirworthinessCheckMileageRes = VTSCharterAirworthinessCheckMapper.viewCharterAirworthinessCheckMileage("A", units * 5L + 10L);
        notes = notes + ("/" + viewCharterAirworthinessCheckMileageRes);
        String decideCharterAirworthinessCheckDeiceRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckDeice(2051L, 2156L, 2247L);
        notes = notes + ("/" + decideCharterAirworthinessCheckDeiceRes);
        String summaryCharterAirworthinessCheckUpgradeRes = VTSCharterAirworthinessCheckMapper.summaryCharterAirworthinessCheckUpgrade("C", units * 1L + 8L);
        notes = notes + (";" + summaryCharterAirworthinessCheckUpgradeRes);
        long validateCharterAirworthinessCheckLoadErrorsRes = VTSCharterAirworthinessCheckValidator.validateCharterAirworthinessCheckLoadErrors(units * 8L + 3L, units * 5L + 29L);
        score += validateCharterAirworthinessCheckLoadErrorsRes;
        List<Long> chunkByLoadCharterAirworthinessCheckDeiceRes = VTSCharterAirworthinessCheckJob.chunkByLoadCharterAirworthinessCheckDeice(new ArrayList<>(List.of(18L, 11L, 30L, 30L, 55L)), 2402L);
        score += chunkByLoadCharterAirworthinessCheckDeiceRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long priceCharterAirworthinessCheckCrewRateRes = VTSCharterAirworthinessCheck.priceCharterAirworthinessCheckCrewRate(2815L);
        score += priceCharterAirworthinessCheckCrewRateRes;
        long nextRunCharterAirworthinessCheckApronRes = VTSCharterAirworthinessCheckSchedule.nextRunCharterAirworthinessCheckApron(units * 9L + 6L);
        score += nextRunCharterAirworthinessCheckApronRes;
        boolean receiveCharterAirworthinessCheckFareAcceptsRes = VTSCharterAirworthinessCheckHandler.receiveCharterAirworthinessCheckFareAccepts("unknown", 1700L, 183L);
        if (receiveCharterAirworthinessCheckFareAcceptsRes) score += 1L;
        String encodeCharterAirworthinessCheckUpgradeRes = VTSCharterAirworthinessCheckAdapter.encodeCharterAirworthinessCheckUpgrade(units * 9L + 25L);
        notes = notes + ("/" + encodeCharterAirworthinessCheckUpgradeRes);
        String stampCharterAirworthinessCheckTailRes = VTSCharterAirworthinessCheckAuditHook.stampCharterAirworthinessCheckTail("batch", "batch", 956L, 1890L);
        notes = notes + ("|" + stampCharterAirworthinessCheckTailRes);
        long headroomCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.headroomCharterAirworthinessCheck(units * 3L + 40L, units * 4L + 33L);
        score += headroomCharterAirworthinessCheckRes;
        long unmatchedCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.unmatchedCharterAirworthinessCheck(new ArrayList<>(List.of(units * 2L + 8L, units * 4L + 34L, units * 5L + 39L, units * 1L + 33L, units * 3L + 22L)), new ArrayList<>(List.of(units * 2L + 6L, units * 2L + 1L, units * 3L + 16L, units * 1L + 37L)), units * 7L + 39L);
        score += unmatchedCharterAirworthinessCheckRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterAirworthinessCheck review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterAirworthinessCheckFareRes = VTSCharterAirworthinessCheckCalc.deiceFluidLitresCharterAirworthinessCheckFare((double) units * 2.4 + 12.2, (double) units * 3.62 + 16.2, (double) units * 2.03 + 23.2);
        score += (long) deiceFluidLitresCharterAirworthinessCheckFareRes;
        long nextOpenDayCharterAirworthinessCheckFareRes = VTSCharterAirworthinessCheckSchedule.nextOpenDayCharterAirworthinessCheckFare(units * 3L + 34L, new ArrayList<>(List.of(units * 4L + 32L, units * 1L + 25L, units * 7L + 27L)));
        score += nextOpenDayCharterAirworthinessCheckFareRes;
        String decideCharterAirworthinessCheckSectorRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckSector(units * 5L + 6L, units * 9L + 17L, units * 9L + 29L);
        notes = notes + (";" + decideCharterAirworthinessCheckSectorRes);
        double ancillaryShareCharterAirworthinessCheckKioskRes = VTSCharterAirworthinessCheckCalc.ancillaryShareCharterAirworthinessCheckKiosk((double) units * 3.88 + 14.5, (double) units * 3.57 + 2.5);
        score += (long) ancillaryShareCharterAirworthinessCheckKioskRes;
        long bucketCharterAirworthinessCheckRes = VTSCharterAirworthinessCheck.bucketCharterAirworthinessCheck(units * 9L + 5L, units * 9L + 22L);
        score += bucketCharterAirworthinessCheckRes;
        String decideCharterAirworthinessCheckTaxiScoreRes = VTSCharterAirworthinessCheckPolicy.decideCharterAirworthinessCheckTaxiScore(1854L, 252L, 1244L);
        notes = notes + ("|" + decideCharterAirworthinessCheckTaxiScoreRes);
        long receiveCharterAirworthinessCheckPushbackAmountRes = VTSCharterAirworthinessCheckHandler.receiveCharterAirworthinessCheckPushbackAmount("certify", units * 3L + 14L, units * 4L + 15L);
        score += receiveCharterAirworthinessCheckPushbackAmountRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterAirworthinessCheck(String caseId, long units) {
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
