package com.vantersea.maintenancecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoWorkPackage: runs every rule and layer of the entity in steps. */
public final class VTSCargoWorkPackageReview {
    private VTSCargoWorkPackageReview() {}

    // CargoWorkPackage review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoWorkPackageTailRes = VTSCargoWorkPackageMapper.summaryCargoWorkPackageTail((units % 2L) == 1L, (double) units * 3.09 + 23.3);
        notes = notes + (";" + summaryCargoWorkPackageTailRes);
        boolean isDuplicateCargoWorkPackageRes = VTSCargoWorkPackage.isDuplicateCargoWorkPackage(new ArrayList<>(List.of(38L, 63L, 73L, 76L, 89L)), 634L, 1192L);
        if (isDuplicateCargoWorkPackageRes) score += 4L;
        List<Long> apportionCargoWorkPackageLinesRes = VTSCargoWorkPackage.apportionCargoWorkPackageLines(1940L, new ArrayList<>(List.of(25L, 14L, 41L, 18L, 75L)));
        score += apportionCargoWorkPackageLinesRes.size();
        long batchCountCargoWorkPackageMileageRes = VTSCargoWorkPackageJob.batchCountCargoWorkPackageMileage(new ArrayList<>(List.of(7L, 67L, 69L, 68L, 2L)), 2289L);
        score += batchCountCargoWorkPackageMileageRes;
        long missedRunsCargoWorkPackageTaxiRes = VTSCargoWorkPackageSchedule.missedRunsCargoWorkPackageTaxi(units * 8L + 21L, units * 6L + 37L);
        score += missedRunsCargoWorkPackageTaxiRes;
        double yieldPerMileCargoWorkPackageGateRes = VTSCargoWorkPackageCalc.yieldPerMileCargoWorkPackageGate((double) units * 2.29 + 25.4, (double) units * 1.2 + 11.2);
        score += (long) yieldPerMileCargoWorkPackageGateRes;
        String negotiateCargoWorkPackageCargoRes = VTSCargoWorkPackageAdapter.negotiateCargoWorkPackageCargo(54L, "TOW");
        notes = notes + ("|" + negotiateCargoWorkPackageCargoRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoWorkPackageSectorRes = VTSCargoWorkPackageMapper.summaryCargoWorkPackageSector((units % 2L) == 0L, "A1", (double) units * 3.98 + 5.4);
        notes = notes + ("/" + summaryCargoWorkPackageSectorRes);
        String gradeCargoWorkPackageRampTreeRes = VTSCargoWorkPackagePolicy.gradeCargoWorkPackageRampTree(2761L, 868L, 2404L);
        notes = notes + ("/" + gradeCargoWorkPackageRampTreeRes);
        long nextRunCargoWorkPackageDispatchRes = VTSCargoWorkPackageSchedule.nextRunCargoWorkPackageDispatch(units * 2L + 8L);
        score += nextRunCargoWorkPackageDispatchRes;
        String routeCargoWorkPackageApronMemberRes = VTSCargoWorkPackagePolicy.routeCargoWorkPackageApronMember(units * 4L + 28L, units * 9L + 36L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCargoWorkPackageApronMemberRes);
        long interpolateCargoWorkPackageRes = VTSCargoWorkPackage.interpolateCargoWorkPackage(units * 4L + 28L);
        score += interpolateCargoWorkPackageRes;
        List<Long> tallyBandsCargoWorkPackageRerouteRes = VTSCargoWorkPackageJob.tallyBandsCargoWorkPackageReroute(new ArrayList<>(List.of(units * 4L + 24L, units * 5L + 11L, units * 4L + 6L, units * 7L + 40L)));
        score += tallyBandsCargoWorkPackageRerouteRes.size();
        long collapseRepeatsCargoWorkPackageBlockRes = VTSCargoWorkPackageJob.collapseRepeatsCargoWorkPackageBlock(new ArrayList<>(List.of(38L, 14L, 11L)));
        score += collapseRepeatsCargoWorkPackageBlockRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreCargoWorkPackageRes = VTSCargoWorkPackage.scoreCargoWorkPackage(719L, 1376L, 2676L, false);
        score += scoreCargoWorkPackageRes;
        String encodeCargoWorkPackageDispatchRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageDispatch(units * 6L + 3L);
        notes = notes + ("/" + encodeCargoWorkPackageDispatchRes);
        boolean validateCargoWorkPackageUpgradeOkRes = VTSCargoWorkPackageValidator.validateCargoWorkPackageUpgradeOk((double) units * 2.22 + 5.7, units * 7L + 39L);
        if (validateCargoWorkPackageUpgradeOkRes) score += 9L;
        long weighCargoWorkPackagePriorityRes = VTSCargoWorkPackage.weighCargoWorkPackagePriority(690L, 2714L, 2366L, false);
        score += weighCargoWorkPackagePriorityRes;
        double tripFuelKgCargoWorkPackageSectorRes = VTSCargoWorkPackageCalc.tripFuelKgCargoWorkPackageSector((double) units * 1.0 + 13.9, (double) units * 3.08 + 13.6, (double) units * 2.65 + 6.9, (double) units * 3.86 + 13.8);
        score += (long) tripFuelKgCargoWorkPackageSectorRes;
        long batchCountCargoWorkPackageBoardingRes = VTSCargoWorkPackageJob.batchCountCargoWorkPackageBoarding(new ArrayList<>(List.of(74L, 24L, 88L, 87L)), 1075L);
        score += batchCountCargoWorkPackageBoardingRes;
        long roundedPriceCargoWorkPackageRes = VTSCargoWorkPackage.roundedPriceCargoWorkPackage(130L, 2102L, false);
        score += roundedPriceCargoWorkPackageRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoWorkPackageTailAmountRes = VTSCargoWorkPackageHandler.receiveCargoWorkPackageTailAmount("crew", 1354L, 240L);
        score += receiveCargoWorkPackageTailAmountRes;
        double reserveFuelKgCargoWorkPackageApronRes = VTSCargoWorkPackageCalc.reserveFuelKgCargoWorkPackageApron((double) units * 2.27 + 1.7, (double) units * 0.96 + 9.3, (double) units * 3.25 + 8.9);
        score += (long) reserveFuelKgCargoWorkPackageApronRes;
        String judgeCargoWorkPackageFuelScoreRes = VTSCargoWorkPackagePolicy.judgeCargoWorkPackageFuelScore(128L, 2735L, 2858L);
        notes = notes + (";" + judgeCargoWorkPackageFuelScoreRes);
        long batchCountCargoWorkPackageTailRes = VTSCargoWorkPackageJob.batchCountCargoWorkPackageTail(new ArrayList<>(List.of(38L, 56L, 57L, 41L, 10L)), 364L);
        score += batchCountCargoWorkPackageTailRes;
        long longestStreakCargoWorkPackageWeatherRes = VTSCargoWorkPackageJob.longestStreakCargoWorkPackageWeather(new ArrayList<>(List.of(units * 1L + 7L, units * 8L + 38L, units * 6L + 29L, units * 1L + 30L, units * 8L + 20L)), units * 8L + 7L);
        score += longestStreakCargoWorkPackageWeatherRes;
        double yieldPerMileCargoWorkPackageCrewRes = VTSCargoWorkPackageCalc.yieldPerMileCargoWorkPackageCrew((double) units * 1.21 + 4.3, (double) units * 1.56 + 12.3);
        score += (long) yieldPerMileCargoWorkPackageCrewRes;
        String trailCargoWorkPackageCabinRes = VTSCargoWorkPackageAuditHook.trailCargoWorkPackageCabin(caseId + "-d", caseId + "-c", units * 9L + 31L, units * 9L + 36L);
        notes = notes + ("," + trailCargoWorkPackageCabinRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCargoWorkPackageRes = VTSCargoWorkPackage.slotForCargoWorkPackage(910L, 4L);
        notes = notes + (";" + slotForCargoWorkPackageRes);
        long decodeCargoWorkPackageHoldRes = VTSCargoWorkPackageAdapter.decodeCargoWorkPackageHold("TAXI");
        score += decodeCargoWorkPackageHoldRes;
        long reactCargoWorkPackageConnectWeightRes = VTSCargoWorkPackageHandler.reactCargoWorkPackageConnectWeight("tow", units * 1L + 21L, units * 2L + 1L);
        score += reactCargoWorkPackageConnectWeightRes;
        long reconcileCargoWorkPackageRes = VTSCargoWorkPackage.reconcileCargoWorkPackage(new ArrayList<>(List.of(65L, 12L, 66L, 87L, 74L)), new ArrayList<>(List.of(36L, 89L, 3L, 58L, 64L)), 205L);
        score += reconcileCargoWorkPackageRes;
        String viewCargoWorkPackageBeltRes = VTSCargoWorkPackageMapper.viewCargoWorkPackageBelt((double) units * 3.73 + 10.2, (units % 2L) == 0L, "B2");
        notes = notes + ("|" + viewCargoWorkPackageBeltRes);
        long nearestCargoWorkPackagePointRes = VTSCargoWorkPackage.nearestCargoWorkPackagePoint(920L, new ArrayList<>(List.of(16L, 41L, 67L, 78L)));
        score += nearestCargoWorkPackagePointRes;
        long runningBalanceCargoWorkPackageKioskRes = VTSCargoWorkPackageJob.runningBalanceCargoWorkPackageKiosk(new ArrayList<>(List.of(71L, 34L, 75L, 6L)), 2541L);
        score += runningBalanceCargoWorkPackageKioskRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCargoWorkPackageBagNotesRes = VTSCargoWorkPackageValidator.vetCargoWorkPackageBagNotes(16.8, 543L);
        notes = notes + (";" + vetCargoWorkPackageBagNotesRes);
        String stampCargoWorkPackageCrewRes = VTSCargoWorkPackageAuditHook.stampCargoWorkPackageCrew("desk", "batch", 1461L, 2294L);
        notes = notes + ("," + stampCargoWorkPackageCrewRes);
        boolean screenCargoWorkPackageSlottingRes = VTSCargoWorkPackageValidator.screenCargoWorkPackageSlotting(99.1, 178L);
        if (screenCargoWorkPackageSlottingRes) score += 2L;
        long steppedPenaltyCargoWorkPackageRes = VTSCargoWorkPackage.steppedPenaltyCargoWorkPackage(801L, 1468L);
        score += steppedPenaltyCargoWorkPackageRes;
        long receiveCargoWorkPackageDispatchWeightRes = VTSCargoWorkPackageHandler.receiveCargoWorkPackageDispatchWeight("deice", 83L, 1304L);
        score += receiveCargoWorkPackageDispatchWeightRes;
        String rateCargoWorkPackageTurnLadderRes = VTSCargoWorkPackagePolicy.rateCargoWorkPackageTurnLadder(units * 8L + 16L, units * 7L + 16L);
        notes = notes + ("," + rateCargoWorkPackageTurnLadderRes);
        long collapseRepeatsCargoWorkPackageCabinRes = VTSCargoWorkPackageJob.collapseRepeatsCargoWorkPackageCabin(new ArrayList<>(List.of(units * 3L + 37L, units * 8L + 32L, units * 3L + 13L, units * 4L + 14L, units * 9L + 26L)));
        score += collapseRepeatsCargoWorkPackageCabinRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoWorkPackageBlockRes = VTSCargoWorkPackageAuditHook.stampCargoWorkPackageBlock(caseId + "-d", caseId + "-c", units * 4L + 24L, units * 5L + 2L);
        notes = notes + ("/" + stampCargoWorkPackageBlockRes);
        long reactCargoWorkPackageMileageWeightRes = VTSCargoWorkPackageHandler.reactCargoWorkPackageMileageWeight("deice", 1489L, 636L);
        score += reactCargoWorkPackageMileageWeightRes;
        List<Long> chunkByLoadCargoWorkPackageCouponRes = VTSCargoWorkPackageJob.chunkByLoadCargoWorkPackageCoupon(new ArrayList<>(List.of(54L, 76L, 35L)), 2857L);
        score += chunkByLoadCargoWorkPackageCouponRes.size();
        long weighCargoWorkPackageAgingRes = VTSCargoWorkPackage.weighCargoWorkPackageAging(units * 3L + 19L, units * 2L + 1L);
        score += weighCargoWorkPackageAgingRes;
        String encodeCargoWorkPackageCouponRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageCoupon(1410L);
        notes = notes + ("," + encodeCargoWorkPackageCouponRes);
        String judgeCargoWorkPackageTaxiLadderRes = VTSCargoWorkPackagePolicy.judgeCargoWorkPackageTaxiLadder(2403L, 2680L);
        notes = notes + ("|" + judgeCargoWorkPackageTaxiLadderRes);
        String labelCargoWorkPackagePushbackRes = VTSCargoWorkPackageMapper.labelCargoWorkPackagePushback((units % 2L) == 1L, "");
        notes = notes + (";" + labelCargoWorkPackagePushbackRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoWorkPackageBagRes = VTSCargoWorkPackageSchedule.nextOpenDayCargoWorkPackageBag(units * 3L + 30L, new ArrayList<>(List.of(units * 8L + 22L, units * 6L + 13L, units * 9L + 31L)));
        score += nextOpenDayCargoWorkPackageBagRes;
        double tripFuelKgCargoWorkPackageLoungeRes = VTSCargoWorkPackageCalc.tripFuelKgCargoWorkPackageLounge((double) units * 0.82 + 11.2, (double) units * 2.23 + 8.8, (double) units * 3.4 + 14.6, (double) units * 0.58 + 23.5);
        score += (long) tripFuelKgCargoWorkPackageLoungeRes;
        String encodeCargoWorkPackageCabinRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageCabin(2250L);
        notes = notes + (";" + encodeCargoWorkPackageCabinRes);
        double delayCompensationCargoWorkPackagePushbackRes = VTSCargoWorkPackageCalc.delayCompensationCargoWorkPackagePushback((double) units * 1.36 + 28.1, (double) units * 1.82 + 7.4, (double) units * 2.19 + 11.3, (double) units * 0.75 + 10.5, (double) units * 1.28 + 22.4);
        score += (long) delayCompensationCargoWorkPackagePushbackRes;
        long cappedAverageCargoWorkPackageRes = VTSCargoWorkPackage.cappedAverageCargoWorkPackage(new ArrayList<>(List.of(49L, 55L, 79L, 30L, 14L)), new ArrayList<>(List.of(41L, 82L, 20L)));
        score += cappedAverageCargoWorkPackageRes;
        long bestOfferCargoWorkPackageRes = VTSCargoWorkPackage.bestOfferCargoWorkPackage(938L, 1806L, true);
        score += bestOfferCargoWorkPackageRes;
        String snapshotCargoWorkPackageDispatchRes = VTSCargoWorkPackageMapper.snapshotCargoWorkPackageDispatch("B2", (double) units * 2.98 + 12.0, (units % 2L) == 0L);
        notes = notes + ("," + snapshotCargoWorkPackageDispatchRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoWorkPackageMileageRes = VTSCargoWorkPackagePolicy.gradeCargoWorkPackageMileage(units * 7L + 36L, units * 3L + 13L, units * 6L + 28L);
        notes = notes + ("|" + gradeCargoWorkPackageMileageRes);
        String checkCargoWorkPackageHoldVerdictRes = VTSCargoWorkPackageValidator.checkCargoWorkPackageHoldVerdict((double) units * 3.06 + 12.4, units * 3L + 29L);
        notes = notes + ("," + checkCargoWorkPackageHoldVerdictRes);
        long apportionCargoWorkPackageRes = VTSCargoWorkPackage.apportionCargoWorkPackage(244L, 200L, 1679L);
        score += apportionCargoWorkPackageRes;
        long decodeCargoWorkPackageTaxiRes = VTSCargoWorkPackageAdapter.decodeCargoWorkPackageTaxi("LOUNGE");
        score += decodeCargoWorkPackageTaxiRes;
        String classifyCargoWorkPackageRampMemberRes = VTSCargoWorkPackagePolicy.classifyCargoWorkPackageRampMember(2576L, 1982L, false);
        notes = notes + ("/" + classifyCargoWorkPackageRampMemberRes);
        List<Long> allocateCargoWorkPackageRes = VTSCargoWorkPackage.allocateCargoWorkPackage(1840L, new ArrayList<>(List.of(5L, 72L, 42L, 16L, 82L)));
        score += allocateCargoWorkPackageRes.size();
        double delayCompensationCargoWorkPackageBeltRes = VTSCargoWorkPackageCalc.delayCompensationCargoWorkPackageBelt((double) units * 3.16 + 26.4, (double) units * 2.53 + 18.8, (double) units * 2.16 + 29.3, (double) units * 1.49 + 3.1, (double) units * 2.83 + 3.6);
        score += (long) delayCompensationCargoWorkPackageBeltRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoWorkPackageTaxiScoreRes = VTSCargoWorkPackagePolicy.classifyCargoWorkPackageTaxiScore(2961L, 1249L, 2449L);
        notes = notes + (";" + classifyCargoWorkPackageTaxiScoreRes);
        boolean receiveCargoWorkPackageHoldAcceptsRes = VTSCargoWorkPackageHandler.receiveCargoWorkPackageHoldAccepts("unknown", 2859L, 1148L);
        if (receiveCargoWorkPackageHoldAcceptsRes) score += 6L;
        long longestStreakCargoWorkPackagePalletRes = VTSCargoWorkPackageJob.longestStreakCargoWorkPackagePallet(new ArrayList<>(List.of(units * 6L + 20L, units * 1L + 5L, units * 6L + 21L, units * 6L + 27L, units * 9L + 3L)), units * 9L + 39L);
        score += longestStreakCargoWorkPackagePalletRes;
        long spreadOfCargoWorkPackageWeatherRes = VTSCargoWorkPackageJob.spreadOfCargoWorkPackageWeather(new ArrayList<>(List.of(units * 3L + 11L, units * 4L + 15L, units * 6L + 23L, units * 5L + 24L)));
        score += spreadOfCargoWorkPackageWeatherRes;
        String labelCargoWorkPackageLoungeRes = VTSCargoWorkPackageMapper.labelCargoWorkPackageLounge("A1", (units % 2L) == 1L);
        notes = notes + ("/" + labelCargoWorkPackageLoungeRes);
        long runningBalanceCargoWorkPackagePaxRes = VTSCargoWorkPackageJob.runningBalanceCargoWorkPackagePax(new ArrayList<>(List.of(units * 5L + 6L, units * 7L + 8L, units * 5L + 5L)), units * 2L + 31L);
        score += runningBalanceCargoWorkPackagePaxRes;
        String validateCargoWorkPackageHangarVerdictRes = VTSCargoWorkPackageValidator.validateCargoWorkPackageHangarVerdict((double) units * 0.83 + 14.8, units * 2L + 31L);
        notes = notes + ("/" + validateCargoWorkPackageHangarVerdictRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoWorkPackageCargoLadderRes = VTSCargoWorkPackagePolicy.classifyCargoWorkPackageCargoLadder(1700L, 428L);
        notes = notes + ("," + classifyCargoWorkPackageCargoLadderRes);
        String exportCargoWorkPackageManifestRes = VTSCargoWorkPackageMapper.exportCargoWorkPackageManifest((double) units * 2.24 + 21.7, "B2");
        notes = notes + ("/" + exportCargoWorkPackageManifestRes);
        String encodeCargoWorkPackagePaxRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackagePax(units * 5L + 7L);
        notes = notes + ("," + encodeCargoWorkPackagePaxRes);
        boolean isDueCargoWorkPackageBagRes = VTSCargoWorkPackageSchedule.isDueCargoWorkPackageBag(units * 9L + 39L, units * 9L + 25L, units * 6L + 1L);
        if (isDueCargoWorkPackageBagRes) score += 2L;
        long reactCargoWorkPackageGalleyWeightRes = VTSCargoWorkPackageHandler.reactCargoWorkPackageGalleyWeight("unknown", units * 4L + 34L, units * 9L + 27L);
        score += reactCargoWorkPackageGalleyWeightRes;
        String wrapCargoWorkPackageSlotRes = VTSCargoWorkPackageAdapter.wrapCargoWorkPackageSlot("TAXI", 1817L);
        notes = notes + ("|" + wrapCargoWorkPackageSlotRes);
        double delayCompensationCargoWorkPackageConnectRes = VTSCargoWorkPackageCalc.delayCompensationCargoWorkPackageConnect((double) units * 3.53 + 22.1, (double) units * 3.28 + 28.1, (double) units * 2.22 + 22.1, (double) units * 3.56 + 20.7, (double) units * 2.6 + 27.2);
        score += (long) delayCompensationCargoWorkPackageConnectRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesCargoWorkPackageRes = VTSCargoWorkPackage.countSwitchesCargoWorkPackage(new ArrayList<>(List.of(units * 2L + 19L, units * 4L + 33L, units * 5L + 9L, units * 9L + 3L)));
        score += countSwitchesCargoWorkPackageRes;
        boolean flagRepeatCargoWorkPackageRes = VTSCargoWorkPackage.flagRepeatCargoWorkPackage(new ArrayList<>(List.of(units * 5L + 14L, units * 1L + 23L, units * 1L + 39L, units * 6L + 40L, units * 5L + 35L)), units * 2L + 10L, units * 9L + 40L);
        if (flagRepeatCargoWorkPackageRes) score += 9L;
        String gradeCargoWorkPackagePaxScoreRes = VTSCargoWorkPackagePolicy.gradeCargoWorkPackagePaxScore(units * 5L + 13L, units * 4L + 26L, units * 5L + 31L);
        notes = notes + ("|" + gradeCargoWorkPackagePaxScoreRes);
        String checkCargoWorkPackageMileageNotesRes = VTSCargoWorkPackageValidator.checkCargoWorkPackageMileageNotes((double) units * 1.45 + 28.1, units * 2L + 19L);
        notes = notes + ("/" + checkCargoWorkPackageMileageNotesRes);
        double turnBufferMinCargoWorkPackageBoardingRes = VTSCargoWorkPackageCalc.turnBufferMinCargoWorkPackageBoarding((double) units * 1.71 + 22.0, (double) units * 3.32 + 24.2, (double) units * 1.95 + 4.6, (double) units * 2.19 + 8.7);
        score += (long) turnBufferMinCargoWorkPackageBoardingRes;
        boolean vetCargoWorkPackageCabinRes = VTSCargoWorkPackageValidator.vetCargoWorkPackageCabin(108.9, 1557L);
        if (vetCargoWorkPackageCabinRes) score += 8L;
        String encodeCargoWorkPackageCargoRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageCargo(units * 6L + 20L);
        notes = notes + ("," + encodeCargoWorkPackageCargoRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoWorkPackageHangarRes = VTSCargoWorkPackageJob.excessCargoWorkPackageHangar(new ArrayList<>(List.of(units * 2L + 39L, units * 4L + 13L, units * 4L + 5L)), units * 1L + 4L);
        score += excessCargoWorkPackageHangarRes;
        String encodeCargoWorkPackageSlotRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageSlot(77L);
        notes = notes + ("," + encodeCargoWorkPackageSlotRes);
        long longestStreakCargoWorkPackageSlottingRes = VTSCargoWorkPackageJob.longestStreakCargoWorkPackageSlotting(new ArrayList<>(List.of(44L, 8L, 89L)), 1061L);
        score += longestStreakCargoWorkPackageSlottingRes;
        String receiveCargoWorkPackageHoldRes = VTSCargoWorkPackageHandler.receiveCargoWorkPackageHold("unknown", 1057L);
        notes = notes + ("|" + receiveCargoWorkPackageHoldRes);
        String stampCargoWorkPackageMealRes = VTSCargoWorkPackageAuditHook.stampCargoWorkPackageMeal("batch", "batch", 1925L, 1387L);
        notes = notes + ("/" + stampCargoWorkPackageMealRes);
        String stampCargoWorkPackageLoadRes = VTSCargoWorkPackageAuditHook.stampCargoWorkPackageLoad("batch", "agent", 2291L, 860L);
        notes = notes + ("," + stampCargoWorkPackageLoadRes);
        String classifyCargoWorkPackageGalleyLadderRes = VTSCargoWorkPackagePolicy.classifyCargoWorkPackageGalleyLadder(units * 4L + 33L, units * 8L + 24L);
        notes = notes + ("|" + classifyCargoWorkPackageGalleyLadderRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoWorkPackageRadarRes = VTSCargoWorkPackageCalc.delayCompensationCargoWorkPackageRadar((double) units * 0.74 + 8.4, (double) units * 0.97 + 2.5, (double) units * 2.88 + 24.9, (double) units * 1.17 + 13.4, (double) units * 3.43 + 29.5);
        score += (long) delayCompensationCargoWorkPackageRadarRes;
        String auditCargoWorkPackagePaxRes = VTSCargoWorkPackageAuditHook.auditCargoWorkPackagePax("ops", "batch", 2981L, 1352L);
        notes = notes + ("|" + auditCargoWorkPackagePaxRes);
        long freeUnitCargoWorkPackageRes = VTSCargoWorkPackage.freeUnitCargoWorkPackage(units * 5L + 5L, units * 6L + 14L);
        score += freeUnitCargoWorkPackageRes;
        boolean absorbCargoWorkPackageCargoAcceptsRes = VTSCargoWorkPackageHandler.absorbCargoWorkPackageCargoAccepts("bag", 2327L, 1398L);
        if (absorbCargoWorkPackageCargoAcceptsRes) score += 2L;
        long nextRunCargoWorkPackagePaxRes = VTSCargoWorkPackageSchedule.nextRunCargoWorkPackagePax(1418L);
        score += nextRunCargoWorkPackagePaxRes;
        long splitCargoWorkPackageFeeRes = VTSCargoWorkPackage.splitCargoWorkPackageFee(units * 4L + 39L, units * 5L + 36L, units * 5L + 7L);
        score += splitCargoWorkPackageFeeRes;
        long nextOpenDayCargoWorkPackageMealRes = VTSCargoWorkPackageSchedule.nextOpenDayCargoWorkPackageMeal(2347L, new ArrayList<>(List.of(88L, 65L, 39L, 44L)));
        score += nextOpenDayCargoWorkPackageMealRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoWorkPackageApronRes = VTSCargoWorkPackageJob.tallyBandsCargoWorkPackageApron(new ArrayList<>(List.of(units * 7L + 20L, units * 1L + 37L, units * 3L + 6L)));
        score += tallyBandsCargoWorkPackageApronRes.size();
        String gradeCargoWorkPackageCrewMemberRes = VTSCargoWorkPackagePolicy.gradeCargoWorkPackageCrewMember(units * 7L + 19L, units * 7L + 35L, (units % 2L) == 1L);
        notes = notes + ("," + gradeCargoWorkPackageCrewMemberRes);
        boolean isDueCargoWorkPackagePushbackRes = VTSCargoWorkPackageSchedule.isDueCargoWorkPackagePushback(2451L, 931L, 2997L);
        if (isDueCargoWorkPackagePushbackRes) score += 4L;
        String inspectCargoWorkPackageRampNotesRes = VTSCargoWorkPackageValidator.inspectCargoWorkPackageRampNotes((double) units * 3.54 + 19.2, units * 5L + 16L);
        notes = notes + ("," + inspectCargoWorkPackageRampNotesRes);
        long absorbCargoWorkPackageConnectWeightRes = VTSCargoWorkPackageHandler.absorbCargoWorkPackageConnectWeight("sign", units * 9L + 14L, units * 9L + 22L);
        score += absorbCargoWorkPackageConnectWeightRes;
        String snapshotCargoWorkPackageLoungeRes = VTSCargoWorkPackageMapper.snapshotCargoWorkPackageLounge((double) units * 3.74 + 5.1, "");
        notes = notes + ("," + snapshotCargoWorkPackageLoungeRes);
        String windowNowCargoWorkPackageBeltRes = VTSCargoWorkPackageSchedule.windowNowCargoWorkPackageBelt(units * 2L + 34L, units * 5L + 27L);
        notes = notes + (";" + windowNowCargoWorkPackageBeltRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoWorkPackageApronTreeRes = VTSCargoWorkPackagePolicy.routeCargoWorkPackageApronTree(units * 2L + 12L, units * 7L + 11L, units * 7L + 2L);
        notes = notes + ("," + routeCargoWorkPackageApronTreeRes);
        long routeApprovalCargoWorkPackageRes = VTSCargoWorkPackage.routeApprovalCargoWorkPackage(units * 6L + 31L, units * 6L + 20L);
        score += routeApprovalCargoWorkPackageRes;
        long handleCargoWorkPackageConnectAmountRes = VTSCargoWorkPackageHandler.handleCargoWorkPackageConnectAmount("manifest", 1577L, 1143L);
        score += handleCargoWorkPackageConnectAmountRes;
        double loadFactorPctCargoWorkPackagePaxRes = VTSCargoWorkPackageCalc.loadFactorPctCargoWorkPackagePax((double) units * 2.11 + 28.2, (double) units * 0.5 + 27.5);
        score += (long) loadFactorPctCargoWorkPackagePaxRes;
        long compoundCargoWorkPackagePenaltyRes = VTSCargoWorkPackage.compoundCargoWorkPackagePenalty(1299L, 461L);
        score += compoundCargoWorkPackagePenaltyRes;
        long excessCargoWorkPackageLoadRes = VTSCargoWorkPackageJob.excessCargoWorkPackageLoad(new ArrayList<>(List.of(72L, 89L, 64L)), 2339L);
        score += excessCargoWorkPackageLoadRes;
        boolean respondCargoWorkPackageHangarAcceptsRes = VTSCargoWorkPackageHandler.respondCargoWorkPackageHangarAccepts("slotting", units * 3L + 40L, units * 1L + 19L);
        if (respondCargoWorkPackageHangarAcceptsRes) score += 5L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCargoWorkPackagePalletRes = VTSCargoWorkPackageCalc.bagExcessFeeCargoWorkPackagePallet((double) units * 3.87 + 12.0, (double) units * 3.13 + 12.1, (double) units * 2.29 + 18.0, (double) units * 1.42 + 18.7);
        score += (long) bagExcessFeeCargoWorkPackagePalletRes;
        boolean inspectCargoWorkPackageCabinRes = VTSCargoWorkPackageValidator.inspectCargoWorkPackageCabin(119.1, 2666L);
        if (inspectCargoWorkPackageCabinRes) score += 6L;
        long nextRunCargoWorkPackageFuelRes = VTSCargoWorkPackageSchedule.nextRunCargoWorkPackageFuel(units * 6L + 39L);
        score += nextRunCargoWorkPackageFuelRes;
        String exportCargoWorkPackageUpgradeRes = VTSCargoWorkPackageMapper.exportCargoWorkPackageUpgrade((units % 2L) == 1L, (double) units * 1.73 + 16.9, "B2");
        notes = notes + (";" + exportCargoWorkPackageUpgradeRes);
        String classifyCargoWorkPackageApronMemberRes = VTSCargoWorkPackagePolicy.classifyCargoWorkPackageApronMember(1573L, 321L, true);
        notes = notes + ("|" + classifyCargoWorkPackageApronMemberRes);
        long nextRunCargoWorkPackageDeiceRes = VTSCargoWorkPackageSchedule.nextRunCargoWorkPackageDeice(units * 7L + 15L);
        score += nextRunCargoWorkPackageDeiceRes;
        long sampledSumCargoWorkPackageConnectRes = VTSCargoWorkPackageJob.sampledSumCargoWorkPackageConnect(new ArrayList<>(List.of(units * 8L + 24L, units * 2L + 17L, units * 7L + 24L, units * 2L + 9L)));
        score += sampledSumCargoWorkPackageConnectRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCargoWorkPackageDelayRes = VTSCargoWorkPackage.penaltyCargoWorkPackageDelay(2057L, 373L);
        score += penaltyCargoWorkPackageDelayRes;
        String routeCargoWorkPackageWeatherMemberRes = VTSCargoWorkPackagePolicy.routeCargoWorkPackageWeatherMember(979L, 710L, true);
        notes = notes + ("/" + routeCargoWorkPackageWeatherMemberRes);
        String stampCargoWorkPackageGalleyRes = VTSCargoWorkPackageAuditHook.stampCargoWorkPackageGalley(caseId + "-c", caseId + "-c", units * 7L + 23L, units * 8L + 20L);
        notes = notes + ("/" + stampCargoWorkPackageGalleyRes);
        String digestCargoWorkPackageBeltRes = VTSCargoWorkPackageMapper.digestCargoWorkPackageBelt((double) units * 0.95 + 17.1, (units % 2L) == 1L, "B2");
        notes = notes + ("," + digestCargoWorkPackageBeltRes);
        boolean validateCargoWorkPackageWeatherOkRes = VTSCargoWorkPackageValidator.validateCargoWorkPackageWeatherOk(73.3, 693L);
        if (validateCargoWorkPackageWeatherOkRes) score += 1L;
        long batchCountCargoWorkPackageRampRes = VTSCargoWorkPackageJob.batchCountCargoWorkPackageRamp(new ArrayList<>(List.of(60L, 27L, 70L)), 2746L);
        score += batchCountCargoWorkPackageRampRes;
        boolean withinLimitCargoWorkPackageRes = VTSCargoWorkPackage.withinLimitCargoWorkPackage((double) units * 2.73 + 12.5, (double) units * 2.27 + 21.0, (double) units * 3.31 + 4.6);
        if (withinLimitCargoWorkPackageRes) score += 4L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoWorkPackageCargoRes = VTSCargoWorkPackageCalc.crewDutyHoursCargoWorkPackageCargo((double) units * 2.64 + 5.9, (double) units * 2.67 + 19.7, (double) units * 1.06 + 13.9);
        score += (long) crewDutyHoursCargoWorkPackageCargoRes;
        double tripFuelKgCargoWorkPackageRampRes = VTSCargoWorkPackageCalc.tripFuelKgCargoWorkPackageRamp((double) units * 2.52 + 15.6, (double) units * 3.98 + 4.7, (double) units * 1.04 + 13.3, (double) units * 3.24 + 22.7);
        score += (long) tripFuelKgCargoWorkPackageRampRes;
        String absorbCargoWorkPackageStandRes = VTSCargoWorkPackageHandler.absorbCargoWorkPackageStand("unknown", 2252L);
        notes = notes + (";" + absorbCargoWorkPackageStandRes);
        long envelopeSumCargoWorkPackageUpliftRes = VTSCargoWorkPackageAdapter.envelopeSumCargoWorkPackageUplift(new ArrayList<>(List.of(units * 8L + 24L, units * 4L + 23L, units * 3L + 20L, units * 4L + 23L)));
        score += envelopeSumCargoWorkPackageUpliftRes;
        String respondCargoWorkPackageDispatchStrictRes = VTSCargoWorkPackageHandler.respondCargoWorkPackageDispatchStrict("sign", 1723L, 17L);
        notes = notes + ("|" + respondCargoWorkPackageDispatchStrictRes);
        long collapseRepeatsCargoWorkPackageTaxiRes = VTSCargoWorkPackageJob.collapseRepeatsCargoWorkPackageTaxi(new ArrayList<>(List.of(27L, 11L, 60L)));
        score += collapseRepeatsCargoWorkPackageTaxiRes;
        long handleCargoWorkPackageTailAmountRes = VTSCargoWorkPackageHandler.handleCargoWorkPackageTailAmount("unknown", 2658L, 1055L);
        score += handleCargoWorkPackageTailAmountRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCargoWorkPackageRes = VTSCargoWorkPackage.settledStateCargoWorkPackage(new ArrayList<>(List.of(units * 1L + 18L, units * 5L + 21L, units * 6L + 28L, units * 3L + 15L)));
        notes = notes + (";" + settledStateCargoWorkPackageRes);
        double deiceFluidLitresCargoWorkPackageStandRes = VTSCargoWorkPackageCalc.deiceFluidLitresCargoWorkPackageStand((double) units * 2.71 + 24.3, (double) units * 1.09 + 18.1, (double) units * 2.94 + 20.2);
        score += (long) deiceFluidLitresCargoWorkPackageStandRes;
        String encodeCargoWorkPackageBlockRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageBlock(574L);
        notes = notes + ("," + encodeCargoWorkPackageBlockRes);
        long trendCargoWorkPackageOutlookRes = VTSCargoWorkPackage.trendCargoWorkPackageOutlook(new ArrayList<>(List.of(37L, 10L, 61L)), 2856L);
        score += trendCargoWorkPackageOutlookRes;
        String labelCargoWorkPackageSectorRes = VTSCargoWorkPackageMapper.labelCargoWorkPackageSector("", (units % 2L) == 0L);
        notes = notes + ("," + labelCargoWorkPackageSectorRes);
        String encodeCargoWorkPackageSlottingRes = VTSCargoWorkPackageAdapter.encodeCargoWorkPackageSlotting(2928L);
        notes = notes + ("/" + encodeCargoWorkPackageSlottingRes);
        boolean inspectCargoWorkPackageCargoOkRes = VTSCargoWorkPackageValidator.inspectCargoWorkPackageCargoOk((double) units * 1.23 + 20.4, units * 2L + 24L);
        if (inspectCargoWorkPackageCargoOkRes) score += 3L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCargoWorkPackageTurnMaskRes = VTSCargoWorkPackageValidator.validateCargoWorkPackageTurnMask(101.1, 47L);
        score += validateCargoWorkPackageTurnMaskRes;
        long validateCargoWorkPackageSlottingMaskRes = VTSCargoWorkPackageValidator.validateCargoWorkPackageSlottingMask(12.1, 135L);
        score += validateCargoWorkPackageSlottingMaskRes;
        long inspectCargoWorkPackageDispatchMaskRes = VTSCargoWorkPackageValidator.inspectCargoWorkPackageDispatchMask(21.8, 2477L);
        score += inspectCargoWorkPackageDispatchMaskRes;
        boolean inspectCargoWorkPackageSectorRes = VTSCargoWorkPackageValidator.inspectCargoWorkPackageSector(81.2, 262L);
        if (inspectCargoWorkPackageSectorRes) score += 7L;
        long dominantCargoWorkPackageLineRes = VTSCargoWorkPackage.dominantCargoWorkPackageLine(new ArrayList<>(List.of(units * 2L + 12L, units * 7L + 40L, units * 2L + 28L, units * 5L + 23L, units * 5L + 18L)), new ArrayList<>(List.of(units * 7L + 10L, units * 6L + 32L, units * 8L + 9L)));
        score += dominantCargoWorkPackageLineRes;
        boolean canProcessCargoWorkPackageRes = VTSCargoWorkPackage.canProcessCargoWorkPackage(units * 2L + 33L, units * 1L + 3L, units * 7L + 10L);
        if (canProcessCargoWorkPackageRes) score += 6L;
        long excessCargoWorkPackageWeatherRes = VTSCargoWorkPackageJob.excessCargoWorkPackageWeather(new ArrayList<>(List.of(units * 6L + 30L, units * 7L + 24L, units * 2L + 38L, units * 2L + 31L)), units * 6L + 38L);
        score += excessCargoWorkPackageWeatherRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCargoWorkPackageRes = VTSCargoWorkPackage.rankCargoWorkPackage(units * 9L + 7L, units * 3L + 28L, units * 3L + 5L, (units % 2L) == 0L);
        score += rankCargoWorkPackageRes;
        long delayCargoWorkPackageRetryRes = VTSCargoWorkPackage.delayCargoWorkPackageRetry(1688L, 2050L, 1243L);
        score += delayCargoWorkPackageRetryRes;
        String trailCargoWorkPackageRes = VTSCargoWorkPackage.trailCargoWorkPackage(caseId + "-c", caseId + "-a", units * 3L + 18L, units * 1L + 9L);
        notes = notes + ("|" + trailCargoWorkPackageRes);
        boolean checkWindowCargoWorkPackageRes = VTSCargoWorkPackage.checkWindowCargoWorkPackage(1827L, 1701L, 2542L);
        if (checkWindowCargoWorkPackageRes) score += 6L;
        boolean vetCargoWorkPackageRampOkRes = VTSCargoWorkPackageValidator.vetCargoWorkPackageRampOk((double) units * 2.24 + 21.1, units * 3L + 26L);
        if (vetCargoWorkPackageRampOkRes) score += 2L;
        long netDifferenceCargoWorkPackageRes = VTSCargoWorkPackage.netDifferenceCargoWorkPackage(new ArrayList<>(List.of(units * 1L + 19L, units * 2L + 13L, units * 7L + 38L)), new ArrayList<>(List.of(units * 1L + 26L, units * 1L + 37L, units * 5L + 12L, units * 4L + 29L)), units * 1L + 1L);
        score += netDifferenceCargoWorkPackageRes;
        double bagExcessFeeCargoWorkPackageLoadRes = VTSCargoWorkPackageCalc.bagExcessFeeCargoWorkPackageLoad((double) units * 0.88 + 24.3, (double) units * 3.65 + 11.8, (double) units * 1.61 + 22.7, (double) units * 3.43 + 29.6);
        score += (long) bagExcessFeeCargoWorkPackageLoadRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoWorkPackageUpliftRes = VTSCargoWorkPackageAdapter.negotiateCargoWorkPackageUplift(2966L, "MANIFEST");
        notes = notes + ("," + negotiateCargoWorkPackageUpliftRes);
        long missedRunsCargoWorkPackageUpgradeRes = VTSCargoWorkPackageSchedule.missedRunsCargoWorkPackageUpgrade(946L, 763L);
        score += missedRunsCargoWorkPackageUpgradeRes;
        long decayedCargoWorkPackageBalanceRes = VTSCargoWorkPackage.decayedCargoWorkPackageBalance(450L, 612L);
        score += decayedCargoWorkPackageBalanceRes;
        long backoffCargoWorkPackageRes = VTSCargoWorkPackage.backoffCargoWorkPackage(678L, 250L, 1422L);
        score += backoffCargoWorkPackageRes;
        String decideCargoWorkPackageDispatchScoreRes = VTSCargoWorkPackagePolicy.decideCargoWorkPackageDispatchScore(units * 7L + 8L, units * 3L + 10L, units * 5L + 33L);
        notes = notes + ("," + decideCargoWorkPackageDispatchScoreRes);
        String exportCargoWorkPackageTowRes = VTSCargoWorkPackageMapper.exportCargoWorkPackageTow((units % 2L) == 1L, (double) units * 2.85 + 21.8);
        notes = notes + (";" + exportCargoWorkPackageTowRes);
        String routeCargoWorkPackageSlottingRes = VTSCargoWorkPackagePolicy.routeCargoWorkPackageSlotting(390L, 450L, 1333L);
        notes = notes + ("/" + routeCargoWorkPackageSlottingRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCargoWorkPackageRes = VTSCargoWorkPackage.overflowCostCargoWorkPackage(units * 4L + 7L, units * 3L + 23L);
        score += overflowCostCargoWorkPackageRes;
        long excessCargoWorkPackageMileageRes = VTSCargoWorkPackageJob.excessCargoWorkPackageMileage(new ArrayList<>(List.of(57L, 5L, 27L, 89L)), 1415L);
        score += excessCargoWorkPackageMileageRes;
        long fairShareCargoWorkPackageRes = VTSCargoWorkPackage.fairShareCargoWorkPackage(units * 1L + 8L, units * 1L + 27L);
        score += fairShareCargoWorkPackageRes;
        double ancillaryShareCargoWorkPackageTailRes = VTSCargoWorkPackageCalc.ancillaryShareCargoWorkPackageTail((double) units * 1.96 + 29.9, (double) units * 3.57 + 6.4);
        score += (long) ancillaryShareCargoWorkPackageTailRes;
        List<Long> spreadCargoWorkPackageRes = VTSCargoWorkPackage.spreadCargoWorkPackage(1629L, new ArrayList<>(List.of(27L, 76L, 23L)));
        score += spreadCargoWorkPackageRes.size();
        boolean checkCargoWorkPackageCrewRes = VTSCargoWorkPackageValidator.checkCargoWorkPackageCrew(59.4, 2478L);
        if (checkCargoWorkPackageCrewRes) score += 7L;
        long excessCargoWorkPackageBlockRes = VTSCargoWorkPackageJob.excessCargoWorkPackageBlock(new ArrayList<>(List.of(units * 6L + 33L, units * 6L + 40L, units * 1L + 40L, units * 8L + 5L)), units * 2L + 19L);
        score += excessCargoWorkPackageBlockRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoWorkPackage review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String calendarCargoWorkPackageRes = VTSCargoWorkPackage.calendarCargoWorkPackage(581L, 3L);
        notes = notes + ("/" + calendarCargoWorkPackageRes);
        String checkpointCargoWorkPackageRerouteRes = VTSCargoWorkPackageAuditHook.checkpointCargoWorkPackageReroute("ops", 675L);
        notes = notes + ("," + checkpointCargoWorkPackageRerouteRes);
        long luhnCargoWorkPackageReferenceRes = VTSCargoWorkPackage.luhnCargoWorkPackageReference(2110L);
        score += luhnCargoWorkPackageReferenceRes;
        boolean isDueCargoWorkPackageSectorRes = VTSCargoWorkPackageSchedule.isDueCargoWorkPackageSector(units * 4L + 5L, units * 9L + 17L, units * 1L + 26L);
        if (isDueCargoWorkPackageSectorRes) score += 6L;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoWorkPackage(String caseId, long units) {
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
