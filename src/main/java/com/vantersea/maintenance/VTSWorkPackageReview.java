package com.vantersea.maintenance;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one WorkPackage: runs every rule and layer of the entity in steps. */
public final class VTSWorkPackageReview {
    private VTSWorkPackageReview() {}

    // WorkPackage review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeWorkPackageFillRes = VTSWorkPackage.gaugeWorkPackageFill(2413L, 527L);
        notes = notes + (";" + gaugeWorkPackageFillRes);
        String digestWorkPackageCouponRes = VTSWorkPackageMapper.digestWorkPackageCoupon((units % 2L) == 1L, "B2");
        notes = notes + ("," + digestWorkPackageCouponRes);
        long collapseRepeatsWorkPackageManifestRes = VTSWorkPackageJob.collapseRepeatsWorkPackageManifest(new ArrayList<>(List.of(units * 5L + 40L, units * 4L + 31L, units * 5L + 14L, units * 6L + 3L)));
        score += collapseRepeatsWorkPackageManifestRes;
        long excessWorkPackageTailRes = VTSWorkPackageJob.excessWorkPackageTail(new ArrayList<>(List.of(5L, 47L, 22L, 82L, 34L)), 2681L);
        score += excessWorkPackageTailRes;
        String rateWorkPackageTailLadderRes = VTSWorkPackagePolicy.rateWorkPackageTailLadder(units * 8L + 19L, units * 5L + 29L);
        notes = notes + ("," + rateWorkPackageTailLadderRes);
        boolean enforceWorkPackageLimitRes = VTSWorkPackage.enforceWorkPackageLimit(112.9, 84.3, 91.3);
        if (enforceWorkPackageLimitRes) score += 9L;
        long vetWorkPackageStandErrorsRes = VTSWorkPackageValidator.vetWorkPackageStandErrors(56.5, 929L);
        score += vetWorkPackageStandErrorsRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageWorkPackageRes = VTSWorkPackage.cappedAverageWorkPackage(new ArrayList<>(List.of(32L, 12L, 43L, 8L)), new ArrayList<>(List.of(81L, 22L, 21L, 45L)));
        score += cappedAverageWorkPackageRes;
        String checkWorkPackageSectorVerdictRes = VTSWorkPackageValidator.checkWorkPackageSectorVerdict(22.3, 2144L);
        notes = notes + ("|" + checkWorkPackageSectorVerdictRes);
        long absorbWorkPackageRerouteWeightRes = VTSWorkPackageHandler.absorbWorkPackageRerouteWeight("shift", 2592L, 1990L);
        score += absorbWorkPackageRerouteWeightRes;
        String decideWorkPackageCabinRes = VTSWorkPackagePolicy.decideWorkPackageCabin(units * 2L + 39L, units * 5L + 17L, units * 9L + 26L);
        notes = notes + (";" + decideWorkPackageCabinRes);
        String judgeWorkPackageTaxiTreeRes = VTSWorkPackagePolicy.judgeWorkPackageTaxiTree(1985L, 2924L, 2936L);
        notes = notes + ("," + judgeWorkPackageTaxiTreeRes);
        double takeoffMassKgWorkPackageManifestRes = VTSWorkPackageCalc.takeoffMassKgWorkPackageManifest((double) units * 0.61 + 23.9, (double) units * 3.45 + 17.5, (double) units * 1.61 + 14.9, (double) units * 3.25 + 6.0);
        score += (long) takeoffMassKgWorkPackageManifestRes;
        double reserveFuelKgWorkPackageDispatchRes = VTSWorkPackageCalc.reserveFuelKgWorkPackageDispatch((double) units * 1.01 + 27.8, (double) units * 3.09 + 22.7, (double) units * 3.9 + 16.4);
        score += (long) reserveFuelKgWorkPackageDispatchRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountWorkPackageRes = VTSWorkPackage.discountWorkPackage(2567L, 1182L, false);
        score += discountWorkPackageRes;
        long batchCountWorkPackageApronRes = VTSWorkPackageJob.batchCountWorkPackageApron(new ArrayList<>(List.of(85L, 12L, 8L, 3L, 6L)), 1489L);
        score += batchCountWorkPackageApronRes;
        double crewDutyHoursWorkPackageLoadRes = VTSWorkPackageCalc.crewDutyHoursWorkPackageLoad((double) units * 2.42 + 4.2, (double) units * 3.13 + 4.7, (double) units * 0.52 + 28.3);
        score += (long) crewDutyHoursWorkPackageLoadRes;
        double reserveFuelKgWorkPackageBagRes = VTSWorkPackageCalc.reserveFuelKgWorkPackageBag((double) units * 2.01 + 9.5, (double) units * 3.34 + 13.1, (double) units * 2.83 + 26.7);
        score += (long) reserveFuelKgWorkPackageBagRes;
        long checkWorkPackageDispatchErrorsRes = VTSWorkPackageValidator.checkWorkPackageDispatchErrors((double) units * 2.46 + 16.9, units * 3L + 39L);
        score += checkWorkPackageDispatchErrorsRes;
        long spreadOfWorkPackageBeltRes = VTSWorkPackageJob.spreadOfWorkPackageBelt(new ArrayList<>(List.of(67L, 90L, 40L, 55L, 53L)));
        score += spreadOfWorkPackageBeltRes;
        long delayWorkPackageRetryRes = VTSWorkPackage.delayWorkPackageRetry(283L, 2269L, 2396L);
        score += delayWorkPackageRetryRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateWorkPackageHoldMemberRes = VTSWorkPackagePolicy.rateWorkPackageHoldMember(units * 4L + 5L, units * 1L + 8L, (units % 2L) == 1L);
        notes = notes + ("," + rateWorkPackageHoldMemberRes);
        double tripFuelKgWorkPackagePalletRes = VTSWorkPackageCalc.tripFuelKgWorkPackagePallet((double) units * 0.92 + 8.6, (double) units * 3.85 + 7.1, (double) units * 0.68 + 28.3, (double) units * 1.15 + 21.6);
        score += (long) tripFuelKgWorkPackagePalletRes;
        String encodeWorkPackageStandRes = VTSWorkPackageAdapter.encodeWorkPackageStand(17L);
        notes = notes + ("|" + encodeWorkPackageStandRes);
        String receiveWorkPackageConnectStrictRes = VTSWorkPackageHandler.receiveWorkPackageConnectStrict("shift", 2998L, 35L);
        notes = notes + ("|" + receiveWorkPackageConnectStrictRes);
        String screenWorkPackageStandVerdictRes = VTSWorkPackageValidator.screenWorkPackageStandVerdict((double) units * 2.39 + 5.0, units * 1L + 27L);
        notes = notes + ("|" + screenWorkPackageStandVerdictRes);
        String trailWorkPackageCabinRes = VTSWorkPackageAuditHook.trailWorkPackageCabin(caseId + "-b", caseId + "-d", units * 9L + 9L, units * 7L + 27L);
        notes = notes + ("/" + trailWorkPackageCabinRes);
        String validateWorkPackageUpgradeVerdictRes = VTSWorkPackageValidator.validateWorkPackageUpgradeVerdict(105.1, 2119L);
        notes = notes + ("," + validateWorkPackageUpgradeVerdictRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideWorkPackageCrewMemberRes = VTSWorkPackagePolicy.decideWorkPackageCrewMember(units * 3L + 33L, units * 1L + 3L, (units % 2L) == 0L);
        notes = notes + ("/" + decideWorkPackageCrewMemberRes);
        String judgeWorkPackageGalleyLadderRes = VTSWorkPackagePolicy.judgeWorkPackageGalleyLadder(1076L, 677L);
        notes = notes + ("," + judgeWorkPackageGalleyLadderRes);
        long decodeWorkPackageDeiceRes = VTSWorkPackageAdapter.decodeWorkPackageDeice("TAXI");
        score += decodeWorkPackageDeiceRes;
        String calendarWorkPackageRes = VTSWorkPackage.calendarWorkPackage(311L, 4L);
        notes = notes + ("|" + calendarWorkPackageRes);
        long excessWorkPackageSectorRes = VTSWorkPackageJob.excessWorkPackageSector(new ArrayList<>(List.of(units * 7L + 33L, units * 9L + 27L, units * 5L + 12L, units * 9L + 17L, units * 9L + 22L)), units * 3L + 28L);
        score += excessWorkPackageSectorRes;
        long nextRunWorkPackageLoungeRes = VTSWorkPackageSchedule.nextRunWorkPackageLounge(units * 1L + 9L);
        score += nextRunWorkPackageLoungeRes;
        long envelopeSumWorkPackageManifestRes = VTSWorkPackageAdapter.envelopeSumWorkPackageManifest(new ArrayList<>(List.of(units * 9L + 28L, units * 2L + 2L, units * 9L + 35L)));
        score += envelopeSumWorkPackageManifestRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityWorkPackageHoldRes = VTSWorkPackageAuditHook.severityWorkPackageHold("agent", 2218L, 2232L);
        notes = notes + ("/" + severityWorkPackageHoldRes);
        long absorbWorkPackageUpliftWeightRes = VTSWorkPackageHandler.absorbWorkPackageUpliftWeight("load", 2480L, 1183L);
        score += absorbWorkPackageUpliftWeightRes;
        long averageWorkPackageWeightedRes = VTSWorkPackage.averageWorkPackageWeighted(new ArrayList<>(List.of(17L, 82L, 16L, 12L, 66L)), new ArrayList<>(List.of(33L, 15L, 39L, 14L)));
        score += averageWorkPackageWeightedRes;
        long screenWorkPackageTowMaskRes = VTSWorkPackageValidator.screenWorkPackageTowMask(73.1, 2617L);
        score += screenWorkPackageTowMaskRes;
        String exportWorkPackageFareRes = VTSWorkPackageMapper.exportWorkPackageFare("", (double) units * 2.86 + 12.0, (units % 2L) == 1L);
        notes = notes + ("," + exportWorkPackageFareRes);
        long smoothWorkPackageDemandRes = VTSWorkPackage.smoothWorkPackageDemand(new ArrayList<>(List.of(21L, 39L, 53L, 69L)));
        score += smoothWorkPackageDemandRes;
        String judgeWorkPackagePushbackScoreRes = VTSWorkPackagePolicy.judgeWorkPackagePushbackScore(units * 8L + 13L, units * 5L + 35L, units * 9L + 31L);
        notes = notes + ("/" + judgeWorkPackagePushbackScoreRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeWorkPackageTailRes = VTSWorkPackageAdapter.encodeWorkPackageTail(units * 3L + 25L);
        notes = notes + ("|" + encodeWorkPackageTailRes);
        String severityWorkPackagePushbackRes = VTSWorkPackageAuditHook.severityWorkPackagePushback(caseId + "-c", units * 5L + 30L, units * 7L + 36L);
        notes = notes + (";" + severityWorkPackagePushbackRes);
        boolean receiveWorkPackageSlottingAcceptsRes = VTSWorkPackageHandler.receiveWorkPackageSlottingAccepts("cabin", units * 7L + 24L, units * 6L + 14L);
        if (receiveWorkPackageSlottingAcceptsRes) score += 3L;
        List<Long> chunkByLoadWorkPackageBeltRes = VTSWorkPackageJob.chunkByLoadWorkPackageBelt(new ArrayList<>(List.of(units * 8L + 28L, units * 8L + 32L, units * 1L + 30L)), units * 8L + 34L);
        score += chunkByLoadWorkPackageBeltRes.size();
        long scoreWorkPackageRes = VTSWorkPackage.scoreWorkPackage(units * 1L + 30L, units * 9L + 37L, units * 4L + 35L, (units % 2L) == 1L);
        score += scoreWorkPackageRes;
        String classifyWorkPackageLoadRes = VTSWorkPackage.classifyWorkPackageLoad((double) units * 0.82 + 1.1, (double) units * 0.62 + 12.0, (double) units * 2.88 + 10.7);
        notes = notes + ("," + classifyWorkPackageLoadRes);
        long quoteWorkPackageLoadRateRes = VTSWorkPackage.quoteWorkPackageLoadRate(units * 3L + 16L);
        score += quoteWorkPackageLoadRateRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowWorkPackageRes = VTSWorkPackage.checkWindowWorkPackage(588L, 802L, 1296L);
        if (checkWindowWorkPackageRes) score += 2L;
        long priceWorkPackageCargoRatioRes = VTSWorkPackage.priceWorkPackageCargoRatio(2469L);
        score += priceWorkPackageCargoRatioRes;
        boolean reactWorkPackageDeiceAcceptsRes = VTSWorkPackageHandler.reactWorkPackageDeiceAccepts("open", units * 7L + 27L, units * 7L + 5L);
        if (reactWorkPackageDeiceAcceptsRes) score += 7L;
        String stampWorkPackageUpliftRes = VTSWorkPackageAuditHook.stampWorkPackageUplift(caseId + "-c", caseId + "-c", units * 6L + 8L, units * 7L + 4L);
        notes = notes + (";" + stampWorkPackageUpliftRes);
        double yieldPerMileWorkPackagePushbackRes = VTSWorkPackageCalc.yieldPerMileWorkPackagePushback((double) units * 1.16 + 5.0, (double) units * 2.5 + 1.6);
        score += (long) yieldPerMileWorkPackagePushbackRes;
        boolean isDueWorkPackageDispatchRes = VTSWorkPackageSchedule.isDueWorkPackageDispatch(706L, 554L, 1573L);
        if (isDueWorkPackageDispatchRes) score += 2L;
        String digestWorkPackageTurnRes = VTSWorkPackageMapper.digestWorkPackageTurn((double) units * 2.93 + 27.5, "");
        notes = notes + ("/" + digestWorkPackageTurnRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactWorkPackageGateAmountRes = VTSWorkPackageHandler.reactWorkPackageGateAmount("connect", 2199L, 947L);
        score += reactWorkPackageGateAmountRes;
        long envelopeSumWorkPackageCabinRes = VTSWorkPackageAdapter.envelopeSumWorkPackageCabin(new ArrayList<>(List.of(units * 5L + 23L, units * 9L + 32L, units * 4L + 26L)));
        score += envelopeSumWorkPackageCabinRes;
        String slotForWorkPackageRes = VTSWorkPackage.slotForWorkPackage(731L, 4L);
        notes = notes + ("|" + slotForWorkPackageRes);
        long rankWorkPackageRes = VTSWorkPackage.rankWorkPackage(units * 3L + 27L, units * 6L + 34L, units * 9L + 39L, (units % 2L) == 1L);
        score += rankWorkPackageRes;
        long envelopeSumWorkPackageBoardingRes = VTSWorkPackageAdapter.envelopeSumWorkPackageBoarding(new ArrayList<>(List.of(units * 4L + 17L, units * 8L + 28L, units * 9L + 38L, units * 4L + 33L)));
        score += envelopeSumWorkPackageBoardingRes;
        boolean checkWorkPackageSlottingRes = VTSWorkPackageValidator.checkWorkPackageSlotting(65.3, 1274L);
        if (checkWorkPackageSlottingRes) score += 6L;
        double yieldPerMileWorkPackageBoardingRes = VTSWorkPackageCalc.yieldPerMileWorkPackageBoarding((double) units * 3.92 + 22.5, (double) units * 2.82 + 28.8);
        score += (long) yieldPerMileWorkPackageBoardingRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondWorkPackageUpgradeWeightRes = VTSWorkPackageHandler.respondWorkPackageUpgradeWeight("open", units * 7L + 15L, units * 8L + 37L);
        score += respondWorkPackageUpgradeWeightRes;
        long bandIndexWorkPackageRes = VTSWorkPackage.bandIndexWorkPackage(214L, new ArrayList<>(List.of(20L, 9L, 34L, 6L, 76L)));
        score += bandIndexWorkPackageRes;
        long decodeWorkPackageConnectRes = VTSWorkPackageAdapter.decodeWorkPackageConnect("OPENED");
        score += decodeWorkPackageConnectRes;
        String viewWorkPackageTowRes = VTSWorkPackageMapper.viewWorkPackageTow((double) units * 3.33 + 6.6, "", (units % 2L) == 1L);
        notes = notes + ("," + viewWorkPackageTowRes);
        String windowNowWorkPackageCabinRes = VTSWorkPackageSchedule.windowNowWorkPackageCabin(units * 3L + 9L, units * 6L + 26L);
        notes = notes + ("|" + windowNowWorkPackageCabinRes);
        long bestOfferWorkPackageRes = VTSWorkPackage.bestOfferWorkPackage(394L, 2311L, true);
        score += bestOfferWorkPackageRes;
        boolean validateWorkPackagePaxOkRes = VTSWorkPackageValidator.validateWorkPackagePaxOk((double) units * 1.41 + 15.7, units * 8L + 1L);
        if (validateWorkPackagePaxOkRes) score += 2L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountWorkPackageRampRes = VTSWorkPackageJob.batchCountWorkPackageRamp(new ArrayList<>(List.of(90L, 59L, 15L, 46L, 62L)), 1966L);
        score += batchCountWorkPackageRampRes;
        String receiveWorkPackageCargoRes = VTSWorkPackageHandler.receiveWorkPackageCargo("unknown", units * 9L + 8L);
        notes = notes + ("," + receiveWorkPackageCargoRes);
        long sampledSumWorkPackageHoldRes = VTSWorkPackageJob.sampledSumWorkPackageHold(new ArrayList<>(List.of(units * 8L + 29L, units * 2L + 1L, units * 5L + 24L, units * 9L + 15L)));
        score += sampledSumWorkPackageHoldRes;
        long spreadOfWorkPackageHangarRes = VTSWorkPackageJob.spreadOfWorkPackageHangar(new ArrayList<>(List.of(units * 8L + 13L, units * 2L + 5L, units * 3L + 15L, units * 6L + 10L)));
        score += spreadOfWorkPackageHangarRes;
        long apportionWorkPackageRes = VTSWorkPackage.apportionWorkPackage(756L, 2463L, 2733L);
        score += apportionWorkPackageRes;
        double ancillaryShareWorkPackageFareRes = VTSWorkPackageCalc.ancillaryShareWorkPackageFare((double) units * 1.68 + 4.8, (double) units * 2.01 + 19.5);
        score += (long) ancillaryShareWorkPackageFareRes;
        String checkpointWorkPackageRerouteRes = VTSWorkPackageAuditHook.checkpointWorkPackageReroute("ops", 718L);
        notes = notes + ("/" + checkpointWorkPackageRerouteRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageWorkPackageRes = VTSWorkPackage.trimmedAverageWorkPackage(new ArrayList<>(List.of(41L, 86L, 83L, 61L)), new ArrayList<>(List.of(37L, 39L, 57L)));
        score += trimmedAverageWorkPackageRes;
        String settledStateWorkPackageRes = VTSWorkPackage.settledStateWorkPackage(new ArrayList<>(List.of(units * 9L + 1L, units * 5L + 33L, units * 4L + 17L)));
        notes = notes + ("," + settledStateWorkPackageRes);
        long longestStreakWorkPackageUpliftRes = VTSWorkPackageJob.longestStreakWorkPackageUplift(new ArrayList<>(List.of(14L, 3L, 78L)), 694L);
        score += longestStreakWorkPackageUpliftRes;
        long missedRunsWorkPackageBagRes = VTSWorkPackageSchedule.missedRunsWorkPackageBag(units * 8L + 21L, units * 3L + 27L);
        score += missedRunsWorkPackageBagRes;
        boolean isDueWorkPackageCabinRes = VTSWorkPackageSchedule.isDueWorkPackageCabin(2882L, 2915L, 1047L);
        if (isDueWorkPackageCabinRes) score += 7L;
        long accrueLateWorkPackageRes = VTSWorkPackage.accrueLateWorkPackage(units * 8L + 10L, units * 2L + 29L);
        score += accrueLateWorkPackageRes;
        String vetWorkPackageManifestVerdictRes = VTSWorkPackageValidator.vetWorkPackageManifestVerdict(89.8, 2446L);
        notes = notes + (";" + vetWorkPackageManifestVerdictRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessWorkPackageStandRes = VTSWorkPackageJob.excessWorkPackageStand(new ArrayList<>(List.of(86L, 58L, 73L, 43L, 52L)), 1435L);
        score += excessWorkPackageStandRes;
        String gradeWorkPackageFareTreeRes = VTSWorkPackagePolicy.gradeWorkPackageFareTree(units * 4L + 29L, units * 9L + 26L, units * 3L + 35L);
        notes = notes + ("," + gradeWorkPackageFareTreeRes);
        double takeoffMassKgWorkPackageStandRes = VTSWorkPackageCalc.takeoffMassKgWorkPackageStand((double) units * 1.31 + 24.1, (double) units * 1.87 + 29.4, (double) units * 2.26 + 6.9, (double) units * 3.45 + 26.5);
        score += (long) takeoffMassKgWorkPackageStandRes;
        long weighWorkPackageAgingRes = VTSWorkPackage.weighWorkPackageAging(units * 2L + 40L, units * 7L + 40L);
        score += weighWorkPackageAgingRes;
        long nextRunWorkPackageGalleyRes = VTSWorkPackageSchedule.nextRunWorkPackageGalley(units * 2L + 24L);
        score += nextRunWorkPackageGalleyRes;
        long reactWorkPackageCouponAmountRes = VTSWorkPackageHandler.reactWorkPackageCouponAmount("slot", 1887L, 1546L);
        score += reactWorkPackageCouponAmountRes;
        long locateWorkPackageTwinRes = VTSWorkPackage.locateWorkPackageTwin(new ArrayList<>(List.of(units * 1L + 20L, units * 5L + 35L, units * 8L + 3L, units * 8L + 34L)), units * 1L + 18L, units * 5L + 26L);
        score += locateWorkPackageTwinRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceWorkPackageHangarRes = VTSWorkPackageJob.runningBalanceWorkPackageHangar(new ArrayList<>(List.of(20L, 72L, 14L)), 2515L);
        score += runningBalanceWorkPackageHangarRes;
        List<Long> chunkByLoadWorkPackageMileageRes = VTSWorkPackageJob.chunkByLoadWorkPackageMileage(new ArrayList<>(List.of(units * 4L + 29L, units * 2L + 5L, units * 3L + 20L, units * 4L + 24L)), units * 1L + 13L);
        score += chunkByLoadWorkPackageMileageRes.size();
        List<Long> chunkByLoadWorkPackageHangarRes = VTSWorkPackageJob.chunkByLoadWorkPackageHangar(new ArrayList<>(List.of(units * 3L + 15L, units * 6L + 39L, units * 7L + 27L, units * 2L + 10L)), units * 8L + 1L);
        score += chunkByLoadWorkPackageHangarRes.size();
        String encodeWorkPackageBlockRes = VTSWorkPackageAdapter.encodeWorkPackageBlock(units * 1L + 14L);
        notes = notes + ("/" + encodeWorkPackageBlockRes);
        String gradeWorkPackagePalletRes = VTSWorkPackagePolicy.gradeWorkPackagePallet(units * 9L + 13L, units * 5L + 19L, units * 5L + 5L);
        notes = notes + ("/" + gradeWorkPackagePalletRes);
        String rateWorkPackageApronMemberRes = VTSWorkPackagePolicy.rateWorkPackageApronMember(units * 7L + 4L, units * 4L + 40L, (units % 2L) == 0L);
        notes = notes + (";" + rateWorkPackageApronMemberRes);
        long stepsPassedWorkPackageRes = VTSWorkPackage.stepsPassedWorkPackage(127L, new ArrayList<>(List.of(62L, 62L, 87L, 49L, 90L)));
        score += stepsPassedWorkPackageRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumWorkPackageRadarRes = VTSWorkPackageAdapter.envelopeSumWorkPackageRadar(new ArrayList<>(List.of(units * 1L + 11L, units * 5L + 36L, units * 9L + 25L)));
        score += envelopeSumWorkPackageRadarRes;
        long missedRunsWorkPackageCouponRes = VTSWorkPackageSchedule.missedRunsWorkPackageCoupon(units * 9L + 18L, units * 9L + 10L);
        score += missedRunsWorkPackageCouponRes;
        long excessWorkPackageBoardingRes = VTSWorkPackageJob.excessWorkPackageBoarding(new ArrayList<>(List.of(units * 5L + 14L, units * 2L + 35L, units * 5L + 33L, units * 3L + 36L)), units * 3L + 10L);
        score += excessWorkPackageBoardingRes;
        long staggerWorkPackageRes = VTSWorkPackage.staggerWorkPackage(870L, 2718L, 315L);
        score += staggerWorkPackageRes;
        long validateWorkPackagePaxErrorsRes = VTSWorkPackageValidator.validateWorkPackagePaxErrors((double) units * 1.76 + 24.2, units * 7L + 4L);
        score += validateWorkPackagePaxErrorsRes;
        long steadyBandWorkPackageRes = VTSWorkPackage.steadyBandWorkPackage(306L, 84L);
        score += steadyBandWorkPackageRes;
        String snapshotWorkPackageBlockRes = VTSWorkPackageMapper.snapshotWorkPackageBlock("B2", (double) units * 3.44 + 29.1);
        notes = notes + (";" + snapshotWorkPackageBlockRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionWorkPackageLinesRes = VTSWorkPackage.apportionWorkPackageLines(2814L, new ArrayList<>(List.of(44L, 1L, 46L, 43L, 61L)));
        score += apportionWorkPackageLinesRes.size();
        String summaryWorkPackageCrewRes = VTSWorkPackageMapper.summaryWorkPackageCrew("B2", (double) units * 3.01 + 11.2, (units % 2L) == 0L);
        notes = notes + ("," + summaryWorkPackageCrewRes);
        List<Long> tallyBandsWorkPackageCabinRes = VTSWorkPackageJob.tallyBandsWorkPackageCabin(new ArrayList<>(List.of(units * 3L + 28L, units * 7L + 17L, units * 8L + 35L, units * 4L + 39L)));
        score += tallyBandsWorkPackageCabinRes.size();
        double ancillaryShareWorkPackageLoadRes = VTSWorkPackageCalc.ancillaryShareWorkPackageLoad((double) units * 1.68 + 3.9, (double) units * 1.29 + 12.5);
        score += (long) ancillaryShareWorkPackageLoadRes;
        double crewDutyHoursWorkPackageUpliftRes = VTSWorkPackageCalc.crewDutyHoursWorkPackageUplift((double) units * 3.91 + 23.9, (double) units * 3.92 + 17.5, (double) units * 1.62 + 8.8);
        score += (long) crewDutyHoursWorkPackageUpliftRes;
        String auditWorkPackageWeatherRes = VTSWorkPackageAuditHook.auditWorkPackageWeather("desk", "ops", 2039L, 2691L);
        notes = notes + ("," + auditWorkPackageWeatherRes);
        String windowForWorkPackageRes = VTSWorkPackage.windowForWorkPackage(816L, 4L);
        notes = notes + ("/" + windowForWorkPackageRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenWorkPackageHangarRes = VTSWorkPackageValidator.screenWorkPackageHangar(114.0, 2739L);
        if (screenWorkPackageHangarRes) score += 9L;
        String viewWorkPackageTowGateRes = VTSWorkPackageMapper.viewWorkPackageTowGate((units % 2L) == 0L, (double) units * 0.92 + 21.2);
        notes = notes + ("|" + viewWorkPackageTowGateRes);
        String summaryWorkPackageDeiceRes = VTSWorkPackageMapper.summaryWorkPackageDeice((units % 2L) == 1L, (double) units * 1.76 + 14.1, "");
        notes = notes + ("|" + summaryWorkPackageDeiceRes);
        long nextOpenDayWorkPackageDeiceRes = VTSWorkPackageSchedule.nextOpenDayWorkPackageDeice(units * 8L + 36L, new ArrayList<>(List.of(units * 8L + 12L, units * 8L + 39L, units * 2L + 30L)));
        score += nextOpenDayWorkPackageDeiceRes;
        List<Long> allocateWorkPackageRes = VTSWorkPackage.allocateWorkPackage(2218L, new ArrayList<>(List.of(35L, 2L, 35L, 62L, 6L)));
        score += allocateWorkPackageRes.size();
        String routeWorkPackageBeltMemberRes = VTSWorkPackagePolicy.routeWorkPackageBeltMember(1627L, 1114L, false);
        notes = notes + ("|" + routeWorkPackageBeltMemberRes);
        String classifyWorkPackageCabinRes = VTSWorkPackagePolicy.classifyWorkPackageCabin(242L, 1266L, 1259L);
        notes = notes + ("/" + classifyWorkPackageCabinRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotWorkPackageLoungeRes = VTSWorkPackageMapper.snapshotWorkPackageLounge("", (double) units * 1.88 + 6.4, (units % 2L) == 0L);
        notes = notes + ("/" + snapshotWorkPackageLoungeRes);
        long pointsLoadingWorkPackageRes = VTSWorkPackage.pointsLoadingWorkPackage(1860L, 2787L);
        score += pointsLoadingWorkPackageRes;
        String digestWorkPackageStandRes = VTSWorkPackageMapper.digestWorkPackageStand("A1", (units % 2L) == 1L);
        notes = notes + ("/" + digestWorkPackageStandRes);
        List<Long> tallyBandsWorkPackageSlotRes = VTSWorkPackageJob.tallyBandsWorkPackageSlot(new ArrayList<>(List.of(units * 5L + 32L, units * 2L + 33L, units * 8L + 36L)));
        score += tallyBandsWorkPackageSlotRes.size();
        long validateWorkPackageApronErrorsRes = VTSWorkPackageValidator.validateWorkPackageApronErrors(104.9, 1687L);
        score += validateWorkPackageApronErrorsRes;
        String judgeWorkPackageKioskRes = VTSWorkPackagePolicy.judgeWorkPackageKiosk(2964L, 1271L, 638L);
        notes = notes + ("," + judgeWorkPackageKioskRes);
        boolean isDueWorkPackageHangarRes = VTSWorkPackageSchedule.isDueWorkPackageHangar(units * 7L + 39L, units * 9L + 30L, units * 1L + 29L);
        if (isDueWorkPackageHangarRes) score += 5L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgWorkPackageCargoRes = VTSWorkPackageCalc.tripFuelKgWorkPackageCargo((double) units * 2.58 + 20.0, (double) units * 1.66 + 7.4, (double) units * 1.08 + 12.8, (double) units * 1.12 + 27.4);
        score += (long) tripFuelKgWorkPackageCargoRes;
        long envelopeSumWorkPackageSectorRes = VTSWorkPackageAdapter.envelopeSumWorkPackageSector(new ArrayList<>(List.of(units * 9L + 23L, units * 9L + 30L, units * 3L + 16L)));
        score += envelopeSumWorkPackageSectorRes;
        long nextRunWorkPackageGateRes = VTSWorkPackageSchedule.nextRunWorkPackageGate(2470L);
        score += nextRunWorkPackageGateRes;
        String rateWorkPackageCrewRes = VTSWorkPackagePolicy.rateWorkPackageCrew(units * 8L + 4L, units * 8L + 3L, units * 7L + 33L);
        notes = notes + (";" + rateWorkPackageCrewRes);
        String routeWorkPackageBeltScoreRes = VTSWorkPackagePolicy.routeWorkPackageBeltScore(612L, 455L, 1765L);
        notes = notes + ("/" + routeWorkPackageBeltScoreRes);
        double takeoffMassKgWorkPackageUpgradeRes = VTSWorkPackageCalc.takeoffMassKgWorkPackageUpgrade((double) units * 2.31 + 15.2, (double) units * 0.83 + 17.5, (double) units * 0.63 + 18.0, (double) units * 3.8 + 7.1);
        score += (long) takeoffMassKgWorkPackageUpgradeRes;
        long excessWorkPackagePushbackRes = VTSWorkPackageJob.excessWorkPackagePushback(new ArrayList<>(List.of(85L, 78L, 37L)), 2282L);
        score += excessWorkPackagePushbackRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkWorkPackageSlottingNotesRes = VTSWorkPackageValidator.checkWorkPackageSlottingNotes(62.0, 435L);
        notes = notes + ("|" + checkWorkPackageSlottingNotesRes);
        String classifyWorkPackageDispatchLadderRes = VTSWorkPackagePolicy.classifyWorkPackageDispatchLadder(1789L, 1521L);
        notes = notes + ("," + classifyWorkPackageDispatchLadderRes);
        String wrapWorkPackageCargoRes = VTSWorkPackageAdapter.wrapWorkPackageCargo("??", 22L);
        notes = notes + ("," + wrapWorkPackageCargoRes);
        boolean vetWorkPackageBagRes = VTSWorkPackageValidator.vetWorkPackageBag(92.8, 2943L);
        if (vetWorkPackageBagRes) score += 4L;
        String respondWorkPackageTaxiRes = VTSWorkPackageHandler.respondWorkPackageTaxi("apron", units * 9L + 3L);
        notes = notes + ("/" + respondWorkPackageTaxiRes);
        long collapseRepeatsWorkPackageUpgradeRes = VTSWorkPackageJob.collapseRepeatsWorkPackageUpgrade(new ArrayList<>(List.of(units * 8L + 5L, units * 7L + 14L, units * 2L + 25L, units * 5L + 17L)));
        score += collapseRepeatsWorkPackageUpgradeRes;
        long handleWorkPackageCrewAmountRes = VTSWorkPackageHandler.handleWorkPackageCrewAmount("shift", units * 2L + 5L, units * 8L + 33L);
        score += handleWorkPackageCrewAmountRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareWorkPackageRes = VTSWorkPackage.fairShareWorkPackage(2635L, 706L);
        score += fairShareWorkPackageRes;
        String negotiateWorkPackageMileageRes = VTSWorkPackageAdapter.negotiateWorkPackageMileage(2613L, "LOAD");
        notes = notes + ("," + negotiateWorkPackageMileageRes);
        String reactWorkPackageLoungeRes = VTSWorkPackageHandler.reactWorkPackageLounge("sign", 373L);
        notes = notes + (";" + reactWorkPackageLoungeRes);
        long weighWorkPackagePriorityRes = VTSWorkPackage.weighWorkPackagePriority(2832L, 1650L, 2563L, true);
        score += weighWorkPackagePriorityRes;
        long excessWorkPackageFareRes = VTSWorkPackageJob.excessWorkPackageFare(new ArrayList<>(List.of(55L, 8L, 69L, 5L, 78L)), 1383L);
        score += excessWorkPackageFareRes;
        long absorbWorkPackageWeatherAmountRes = VTSWorkPackageHandler.absorbWorkPackageWeatherAmount("unknown", 1501L, 1772L);
        score += absorbWorkPackageWeatherAmountRes;
        long carryOverWorkPackageRes = VTSWorkPackage.carryOverWorkPackage(1446L, 1382L, 2076L);
        score += carryOverWorkPackageRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbWorkPackageBlockWeightRes = VTSWorkPackageHandler.absorbWorkPackageBlockWeight("unknown", units * 6L + 30L, units * 8L + 33L);
        score += absorbWorkPackageBlockWeightRes;
        long nearestWorkPackagePointRes = VTSWorkPackage.nearestWorkPackagePoint(352L, new ArrayList<>(List.of(14L, 55L, 81L)));
        score += nearestWorkPackagePointRes;
        String digestWorkPackageApronRes = VTSWorkPackageMapper.digestWorkPackageApron("", (units % 2L) == 1L);
        notes = notes + (";" + digestWorkPackageApronRes);
        List<Long> spreadWorkPackageRes = VTSWorkPackage.spreadWorkPackage(969L, new ArrayList<>(List.of(88L, 82L, 75L, 3L, 78L)));
        score += spreadWorkPackageRes.size();
        long decodeWorkPackageLoungeRes = VTSWorkPackageAdapter.decodeWorkPackageLounge("LOUNGE");
        score += decodeWorkPackageLoungeRes;
        double loadFactorPctWorkPackageStandRes = VTSWorkPackageCalc.loadFactorPctWorkPackageStand((double) units * 3.87 + 6.8, (double) units * 3.39 + 2.5);
        score += (long) loadFactorPctWorkPackageStandRes;
        String summaryWorkPackageBlockRes = VTSWorkPackageMapper.summaryWorkPackageBlock("A1", (units % 2L) == 0L, (double) units * 1.09 + 24.6);
        notes = notes + ("," + summaryWorkPackageBlockRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessWorkPackageRes = VTSWorkPackage.canProcessWorkPackage(2487L, 917L, 2734L);
        if (canProcessWorkPackageRes) score += 7L;
        long sampledSumWorkPackageKioskRes = VTSWorkPackageJob.sampledSumWorkPackageKiosk(new ArrayList<>(List.of(units * 4L + 16L, units * 4L + 31L, units * 9L + 37L)));
        score += sampledSumWorkPackageKioskRes;
        long envelopeSumWorkPackageManifestSectorRes = VTSWorkPackageAdapter.envelopeSumWorkPackageManifestSector(new ArrayList<>(List.of(units * 5L + 27L, units * 1L + 13L, units * 6L + 25L, units * 3L + 32L)));
        score += envelopeSumWorkPackageManifestSectorRes;
        boolean screenWorkPackageLoungeOkRes = VTSWorkPackageValidator.screenWorkPackageLoungeOk(69.3, 1886L);
        if (screenWorkPackageLoungeOkRes) score += 7L;
        String checkpointWorkPackageGateRes = VTSWorkPackageAuditHook.checkpointWorkPackageGate("ops", 1920L);
        notes = notes + (";" + checkpointWorkPackageGateRes);
        long inspectWorkPackageHoldErrorsRes = VTSWorkPackageValidator.inspectWorkPackageHoldErrors(102.8, 1350L);
        score += inspectWorkPackageHoldErrorsRes;
        String trailWorkPackagePaxRes = VTSWorkPackageAuditHook.trailWorkPackagePax(caseId + "-c", caseId + "-c", units * 4L + 26L, units * 2L + 5L);
        notes = notes + ("/" + trailWorkPackagePaxRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectWorkPackageBoardingErrorsRes = VTSWorkPackageValidator.inspectWorkPackageBoardingErrors(79.1, 1521L);
        score += inspectWorkPackageBoardingErrorsRes;
        long backoffWorkPackageRes = VTSWorkPackage.backoffWorkPackage(2371L, 219L, 2190L);
        score += backoffWorkPackageRes;
        long nextRunWorkPackageApronRes = VTSWorkPackageSchedule.nextRunWorkPackageApron(units * 2L + 17L);
        score += nextRunWorkPackageApronRes;
        double tripFuelKgWorkPackageFareRes = VTSWorkPackageCalc.tripFuelKgWorkPackageFare((double) units * 2.69 + 20.9, (double) units * 1.84 + 24.1, (double) units * 1.66 + 27.3, (double) units * 3.69 + 29.7);
        score += (long) tripFuelKgWorkPackageFareRes;
        String judgeWorkPackageSectorRes = VTSWorkPackagePolicy.judgeWorkPackageSector(2769L, 2000L, 1583L);
        notes = notes + ("/" + judgeWorkPackageSectorRes);
        double bagExcessFeeWorkPackageMealRes = VTSWorkPackageCalc.bagExcessFeeWorkPackageMeal((double) units * 0.9 + 11.8, (double) units * 2.01 + 2.7, (double) units * 2.37 + 5.9, (double) units * 3.02 + 21.7);
        score += (long) bagExcessFeeWorkPackageMealRes;
        double yieldPerMileWorkPackageRerouteRes = VTSWorkPackageCalc.yieldPerMileWorkPackageReroute((double) units * 2.33 + 19.7, (double) units * 2.93 + 8.1);
        score += (long) yieldPerMileWorkPackageRerouteRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // WorkPackage review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisWorkPackageRes = VTSWorkPackage.hysteresisWorkPackage(653L, "ops");
        notes = notes + ("," + hysteresisWorkPackageRes);
        long parityWorkPackageRes = VTSWorkPackage.parityWorkPackage(units * 9L + 33L);
        score += parityWorkPackageRes;
        long nextOpenDayWorkPackageSlotRes = VTSWorkPackageSchedule.nextOpenDayWorkPackageSlot(1973L, new ArrayList<>(List.of(50L, 29L, 64L)));
        score += nextOpenDayWorkPackageSlotRes;
        long sampledSumWorkPackageBoardingRes = VTSWorkPackageJob.sampledSumWorkPackageBoarding(new ArrayList<>(List.of(units * 3L + 39L, units * 8L + 29L, units * 7L + 4L, units * 3L + 12L)));
        score += sampledSumWorkPackageBoardingRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewWorkPackage(String caseId, long units) {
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
