package com.vantersea.turnaroundcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterDeicingJob: runs every rule and layer of the entity in steps. */
public final class VTSCharterDeicingJobReview {
    private VTSCharterDeicingJobReview() {}

    // CharterDeicingJob review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterDeicingJobBlockRes = VTSCharterDeicingJobJob.spreadOfCharterDeicingJobBlock(new ArrayList<>(List.of(units * 5L + 25L, units * 6L + 15L, units * 6L + 14L)));
        score += spreadOfCharterDeicingJobBlockRes;
        String absorbCharterDeicingJobDeiceRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobDeice("unknown", 1032L);
        notes = notes + ("," + absorbCharterDeicingJobDeiceRes);
        boolean receiveCharterDeicingJobManifestAcceptsRes = VTSCharterDeicingJobHandler.receiveCharterDeicingJobManifestAccepts("unknown", 2269L, 1228L);
        if (receiveCharterDeicingJobManifestAcceptsRes) score += 4L;
        long luhnCharterDeicingJobReferenceRes = VTSCharterDeicingJob.luhnCharterDeicingJobReference(1508L);
        score += luhnCharterDeicingJobReferenceRes;
        String checkCharterDeicingJobHoldVerdictRes = VTSCharterDeicingJobValidator.checkCharterDeicingJobHoldVerdict(2752L, 1798L);
        notes = notes + ("," + checkCharterDeicingJobHoldVerdictRes);
        long screenCharterDeicingJobLoungeMaskRes = VTSCharterDeicingJobValidator.screenCharterDeicingJobLoungeMask(1684L, 1012L);
        score += screenCharterDeicingJobLoungeMaskRes;
        String viewCharterDeicingJobPushbackRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobPushback(units * 6L + 13L, units * 8L + 35L, units * 3L + 23L);
        notes = notes + (";" + viewCharterDeicingJobPushbackRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCharterDeicingJobRes = VTSCharterDeicingJob.settledStateCharterDeicingJob(new ArrayList<>(List.of(units * 5L + 10L, units * 7L + 38L, units * 9L + 39L, units * 6L + 5L, units * 4L + 27L)));
        notes = notes + (";" + settledStateCharterDeicingJobRes);
        long batchCountCharterDeicingJobConnectRes = VTSCharterDeicingJobJob.batchCountCharterDeicingJobConnect(new ArrayList<>(List.of(32L, 21L, 79L)), 177L);
        score += batchCountCharterDeicingJobConnectRes;
        long sampledSumCharterDeicingJobUpliftRes = VTSCharterDeicingJobJob.sampledSumCharterDeicingJobUplift(new ArrayList<>(List.of(16L, 48L, 6L, 59L)));
        score += sampledSumCharterDeicingJobUpliftRes;
        long validateCharterDeicingJobKioskMaskRes = VTSCharterDeicingJobValidator.validateCharterDeicingJobKioskMask(1308L, 2331L);
        score += validateCharterDeicingJobKioskMaskRes;
        String judgeCharterDeicingJobPushbackTreeRes = VTSCharterDeicingJobPolicy.judgeCharterDeicingJobPushbackTree(units * 7L + 11L, units * 1L + 31L, units * 6L + 14L);
        notes = notes + ("|" + judgeCharterDeicingJobPushbackTreeRes);
        String respondCharterDeicingJobWeatherRes = VTSCharterDeicingJobHandler.respondCharterDeicingJobWeather("load", units * 6L + 13L);
        notes = notes + ("/" + respondCharterDeicingJobWeatherRes);
        String windowNowCharterDeicingJobPalletRes = VTSCharterDeicingJobSchedule.windowNowCharterDeicingJobPallet(1716L, 495L);
        notes = notes + ("/" + windowNowCharterDeicingJobPalletRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterDeicingJobPriorityRes = VTSCharterDeicingJob.weighCharterDeicingJobPriority(units * 5L + 18L, units * 6L + 21L, units * 6L + 37L, (units % 2L) == 0L);
        score += weighCharterDeicingJobPriorityRes;
        List<Long> tallyBandsCharterDeicingJobFuelRes = VTSCharterDeicingJobJob.tallyBandsCharterDeicingJobFuel(new ArrayList<>(List.of(units * 4L + 30L, units * 6L + 8L, units * 6L + 38L, units * 6L + 36L)));
        score += tallyBandsCharterDeicingJobFuelRes.size();
        long envelopeSumCharterDeicingJobWeatherRes = VTSCharterDeicingJobAdapter.envelopeSumCharterDeicingJobWeather(new ArrayList<>(List.of(units * 3L + 31L, units * 9L + 4L, units * 4L + 8L)));
        score += envelopeSumCharterDeicingJobWeatherRes;
        long bandIndexCharterDeicingJobRes = VTSCharterDeicingJob.bandIndexCharterDeicingJob(units * 3L + 13L, new ArrayList<>(List.of(units * 6L + 36L, units * 9L + 35L, units * 1L + 16L)));
        score += bandIndexCharterDeicingJobRes;
        double reserveFuelKgCharterDeicingJobRadarRes = VTSCharterDeicingJobCalc.reserveFuelKgCharterDeicingJobRadar((double) units * 3.81 + 24.7, (double) units * 3.42 + 25.6, (double) units * 0.59 + 3.7);
        score += (long) reserveFuelKgCharterDeicingJobRadarRes;
        List<Long> tallyBandsCharterDeicingJobDispatchRes = VTSCharterDeicingJobJob.tallyBandsCharterDeicingJobDispatch(new ArrayList<>(List.of(units * 5L + 21L, units * 6L + 31L, units * 4L + 17L)));
        score += tallyBandsCharterDeicingJobDispatchRes.size();
        long missedRunsCharterDeicingJobTaxiRes = VTSCharterDeicingJobSchedule.missedRunsCharterDeicingJobTaxi(2140L, 1175L);
        score += missedRunsCharterDeicingJobTaxiRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterDeicingJobTowRes = VTSCharterDeicingJobAuditHook.checkpointCharterDeicingJobTow("ops", 2682L);
        notes = notes + ("/" + checkpointCharterDeicingJobTowRes);
        boolean handleCharterDeicingJobRadarAcceptsRes = VTSCharterDeicingJobHandler.handleCharterDeicingJobRadarAccepts("expire", 2981L, 804L);
        if (handleCharterDeicingJobRadarAcceptsRes) score += 5L;
        boolean withinLimitCharterDeicingJobRes = VTSCharterDeicingJob.withinLimitCharterDeicingJob((double) units * 2.4 + 8.2, (double) units * 0.56 + 15.5, (double) units * 1.19 + 23.9);
        if (withinLimitCharterDeicingJobRes) score += 8L;
        String encodeCharterDeicingJobTailSlotRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobTailSlot(1335L);
        notes = notes + ("|" + encodeCharterDeicingJobTailSlotRes);
        String screenCharterDeicingJobUpliftVerdictRes = VTSCharterDeicingJobValidator.screenCharterDeicingJobUpliftVerdict(1527L, 2336L);
        notes = notes + ("," + screenCharterDeicingJobUpliftVerdictRes);
        String decideCharterDeicingJobManifestRes = VTSCharterDeicingJobPolicy.decideCharterDeicingJobManifest(units * 9L + 23L, units * 9L + 17L, units * 6L + 3L);
        notes = notes + ("/" + decideCharterDeicingJobManifestRes);
        String encodeCharterDeicingJobCabinRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobCabin(2939L);
        notes = notes + ("/" + encodeCharterDeicingJobCabinRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDeicingJobDispatchTreeRes = VTSCharterDeicingJobPolicy.classifyCharterDeicingJobDispatchTree(units * 5L + 1L, units * 2L + 19L, units * 8L + 26L);
        notes = notes + ("/" + classifyCharterDeicingJobDispatchTreeRes);
        long freeUnitCharterDeicingJobRes = VTSCharterDeicingJob.freeUnitCharterDeicingJob(2770L, 1749L);
        score += freeUnitCharterDeicingJobRes;
        List<Long> apportionCharterDeicingJobLinesRes = VTSCharterDeicingJob.apportionCharterDeicingJobLines(2330L, new ArrayList<>(List.of(55L, 72L, 82L)));
        score += apportionCharterDeicingJobLinesRes.size();
        String gradeCharterDeicingJobBlockTreeRes = VTSCharterDeicingJobPolicy.gradeCharterDeicingJobBlockTree(468L, 1299L, 2788L);
        notes = notes + (";" + gradeCharterDeicingJobBlockTreeRes);
        long sampledSumCharterDeicingJobBoardingRes = VTSCharterDeicingJobJob.sampledSumCharterDeicingJobBoarding(new ArrayList<>(List.of(units * 9L + 22L, units * 9L + 3L, units * 4L + 37L)));
        score += sampledSumCharterDeicingJobBoardingRes;
        double deiceFluidLitresCharterDeicingJobLoadRes = VTSCharterDeicingJobCalc.deiceFluidLitresCharterDeicingJobLoad((double) units * 3.73 + 19.7, (double) units * 2.27 + 5.7, (double) units * 3.36 + 7.1);
        score += (long) deiceFluidLitresCharterDeicingJobLoadRes;
        String reactCharterDeicingJobTurnStrictRes = VTSCharterDeicingJobHandler.reactCharterDeicingJobTurnStrict("inspect", 1145L, 42L);
        notes = notes + ("," + reactCharterDeicingJobTurnStrictRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCharterDeicingJobRes = VTSCharterDeicingJob.reconcileCharterDeicingJob(new ArrayList<>(List.of(units * 5L + 6L, units * 1L + 40L, units * 8L + 36L, units * 9L + 34L, units * 7L + 25L)), new ArrayList<>(List.of(units * 9L + 13L, units * 3L + 15L, units * 7L + 20L)), units * 7L + 27L);
        score += reconcileCharterDeicingJobRes;
        List<Long> chunkByLoadCharterDeicingJobApronRes = VTSCharterDeicingJobJob.chunkByLoadCharterDeicingJobApron(new ArrayList<>(List.of(79L, 45L, 63L, 3L, 78L)), 719L);
        score += chunkByLoadCharterDeicingJobApronRes.size();
        List<Long> allocateCharterDeicingJobRes = VTSCharterDeicingJob.allocateCharterDeicingJob(1117L, new ArrayList<>(List.of(40L, 30L, 15L)));
        score += allocateCharterDeicingJobRes.size();
        long nextOpenDayCharterDeicingJobTaxiRes = VTSCharterDeicingJobSchedule.nextOpenDayCharterDeicingJobTaxi(1653L, new ArrayList<>(List.of(50L, 1L, 67L, 19L, 90L)));
        score += nextOpenDayCharterDeicingJobTaxiRes;
        long netDifferenceCharterDeicingJobRes = VTSCharterDeicingJob.netDifferenceCharterDeicingJob(new ArrayList<>(List.of(units * 9L + 36L, units * 9L + 27L, units * 7L + 13L)), new ArrayList<>(List.of(units * 9L + 18L, units * 9L + 13L, units * 1L + 22L)), units * 6L + 22L);
        score += netDifferenceCharterDeicingJobRes;
        String wrapCharterDeicingJobCouponCargoRes = VTSCharterDeicingJobAdapter.wrapCharterDeicingJobCouponCargo("KIOSK", 114L);
        notes = notes + (";" + wrapCharterDeicingJobCouponCargoRes);
        String encodeCharterDeicingJobRerouteRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobReroute(2271L);
        notes = notes + ("|" + encodeCharterDeicingJobRerouteRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterDeicingJobStandRes = VTSCharterDeicingJobMapper.labelCharterDeicingJobStand(units * 3L + 11L, units * 2L + 34L);
        notes = notes + ("/" + labelCharterDeicingJobStandRes);
        String checkpointCharterDeicingJobCouponRes = VTSCharterDeicingJobAuditHook.checkpointCharterDeicingJobCoupon("ops", 821L);
        notes = notes + ("," + checkpointCharterDeicingJobCouponRes);
        long delayCharterDeicingJobRetryRes = VTSCharterDeicingJob.delayCharterDeicingJobRetry(258L, 2127L, 363L);
        score += delayCharterDeicingJobRetryRes;
        String negotiateCharterDeicingJobBeltRes = VTSCharterDeicingJobAdapter.negotiateCharterDeicingJobBelt(273L, "CONNECT");
        notes = notes + ("|" + negotiateCharterDeicingJobBeltRes);
        long decodeCharterDeicingJobSlottingWeatherRes = VTSCharterDeicingJobAdapter.decodeCharterDeicingJobSlottingWeather("HOLD");
        score += decodeCharterDeicingJobSlottingWeatherRes;
        String exportCharterDeicingJobConnectRes = VTSCharterDeicingJobMapper.exportCharterDeicingJobConnect(units * 3L + 17L, units * 9L + 38L);
        notes = notes + ("/" + exportCharterDeicingJobConnectRes);
        double reserveFuelKgCharterDeicingJobTurnRes = VTSCharterDeicingJobCalc.reserveFuelKgCharterDeicingJobTurn((double) units * 1.64 + 18.1, (double) units * 1.69 + 5.6, (double) units * 1.28 + 7.6);
        score += (long) reserveFuelKgCharterDeicingJobTurnRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCharterDeicingJobBeltOkRes = VTSCharterDeicingJobValidator.inspectCharterDeicingJobBeltOk(2535L, 1089L);
        if (inspectCharterDeicingJobBeltOkRes) score += 4L;
        long steppedPenaltyCharterDeicingJobRes = VTSCharterDeicingJob.steppedPenaltyCharterDeicingJob(2035L, 2974L);
        score += steppedPenaltyCharterDeicingJobRes;
        String encodeCharterDeicingJobDispatchRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobDispatch(448L);
        notes = notes + ("/" + encodeCharterDeicingJobDispatchRes);
        long receiveCharterDeicingJobApronAmountRes = VTSCharterDeicingJobHandler.receiveCharterDeicingJobApronAmount("inspect", 2087L, 1295L);
        score += receiveCharterDeicingJobApronAmountRes;
        String stateOfServiceCharterDeicingJobRes = VTSCharterDeicingJob.stateOfServiceCharterDeicingJob(1125L, 864L);
        notes = notes + ("|" + stateOfServiceCharterDeicingJobRes);
        double tripFuelKgCharterDeicingJobTaxiRes = VTSCharterDeicingJobCalc.tripFuelKgCharterDeicingJobTaxi((double) units * 1.73 + 18.0, (double) units * 1.49 + 14.4, (double) units * 2.54 + 22.4, (double) units * 3.32 + 23.0);
        score += (long) tripFuelKgCharterDeicingJobTaxiRes;
        long averageCharterDeicingJobWeightedRes = VTSCharterDeicingJob.averageCharterDeicingJobWeighted(new ArrayList<>(List.of(24L, 54L, 24L, 59L)), new ArrayList<>(List.of(63L, 23L, 27L, 81L)));
        score += averageCharterDeicingJobWeightedRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterDeicingJobUpliftNotesRes = VTSCharterDeicingJobValidator.screenCharterDeicingJobUpliftNotes(653L, 1041L);
        notes = notes + ("," + screenCharterDeicingJobUpliftNotesRes);
        long nextRunCharterDeicingJobBeltRes = VTSCharterDeicingJobSchedule.nextRunCharterDeicingJobBelt(units * 4L + 15L);
        score += nextRunCharterDeicingJobBeltRes;
        long decodeCharterDeicingJobPaxRes = VTSCharterDeicingJobAdapter.decodeCharterDeicingJobPax("UPGRADE");
        score += decodeCharterDeicingJobPaxRes;
        long collapseRepeatsCharterDeicingJobFuelRes = VTSCharterDeicingJobJob.collapseRepeatsCharterDeicingJobFuel(new ArrayList<>(List.of(units * 5L + 22L, units * 5L + 31L, units * 9L + 11L, units * 6L + 6L, units * 8L + 32L)));
        score += collapseRepeatsCharterDeicingJobFuelRes;
        double ancillaryShareCharterDeicingJobUpgradeRes = VTSCharterDeicingJobCalc.ancillaryShareCharterDeicingJobUpgrade((double) units * 1.63 + 9.3, (double) units * 1.17 + 15.1);
        score += (long) ancillaryShareCharterDeicingJobUpgradeRes;
        String trailCharterDeicingJobLoadRes = VTSCharterDeicingJobAuditHook.trailCharterDeicingJobLoad("batch", "ops", 649L, 2818L);
        notes = notes + (";" + trailCharterDeicingJobLoadRes);
        long validateCharterDeicingJobUpgradeMaskRes = VTSCharterDeicingJobValidator.validateCharterDeicingJobUpgradeMask(1792L, 1368L);
        score += validateCharterDeicingJobUpgradeMaskRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterDeicingJobBlockTreeRes = VTSCharterDeicingJobPolicy.judgeCharterDeicingJobBlockTree(172L, 1909L, 805L);
        notes = notes + (";" + judgeCharterDeicingJobBlockTreeRes);
        long bestOfferCharterDeicingJobRes = VTSCharterDeicingJob.bestOfferCharterDeicingJob(1574L, 636L, true);
        score += bestOfferCharterDeicingJobRes;
        double reserveFuelKgCharterDeicingJobBlockRes = VTSCharterDeicingJobCalc.reserveFuelKgCharterDeicingJobBlock((double) units * 2.9 + 29.0, (double) units * 0.83 + 6.9, (double) units * 3.51 + 23.5);
        score += (long) reserveFuelKgCharterDeicingJobBlockRes;
        double crewDutyHoursCharterDeicingJobPaxRes = VTSCharterDeicingJobCalc.crewDutyHoursCharterDeicingJobPax((double) units * 3.46 + 14.1, (double) units * 2.89 + 20.4, (double) units * 1.39 + 10.3);
        score += (long) crewDutyHoursCharterDeicingJobPaxRes;
        List<Long> tallyBandsCharterDeicingJobMealRes = VTSCharterDeicingJobJob.tallyBandsCharterDeicingJobMeal(new ArrayList<>(List.of(units * 6L + 16L, units * 8L + 8L, units * 5L + 2L)));
        score += tallyBandsCharterDeicingJobMealRes.size();
        double bagExcessFeeCharterDeicingJobWeatherRes = VTSCharterDeicingJobCalc.bagExcessFeeCharterDeicingJobWeather((double) units * 3.82 + 1.7, (double) units * 3.66 + 10.0, (double) units * 3.41 + 8.7, (double) units * 2.07 + 16.7);
        score += (long) bagExcessFeeCharterDeicingJobWeatherRes;
        String hysteresisCharterDeicingJobRes = VTSCharterDeicingJob.hysteresisCharterDeicingJob(units * 3L + 34L, caseId + "-d");
        notes = notes + (";" + hysteresisCharterDeicingJobRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterDeicingJobSlottingRes = VTSCharterDeicingJobMapper.exportCharterDeicingJobSlotting(units * 5L + 39L, units * 7L + 22L, units * 8L + 14L);
        notes = notes + ("|" + exportCharterDeicingJobSlottingRes);
        String labelCharterDeicingJobDispatchRes = VTSCharterDeicingJobMapper.labelCharterDeicingJobDispatch(units * 3L + 38L, units * 2L + 26L);
        notes = notes + ("/" + labelCharterDeicingJobDispatchRes);
        String trailCharterDeicingJobPalletRes = VTSCharterDeicingJobAuditHook.trailCharterDeicingJobPallet("desk", "desk", 1742L, 481L);
        notes = notes + ("/" + trailCharterDeicingJobPalletRes);
        String checkCharterDeicingJobUpgradeNotesRes = VTSCharterDeicingJobValidator.checkCharterDeicingJobUpgradeNotes(units * 4L + 31L, units * 5L + 18L);
        notes = notes + ("/" + checkCharterDeicingJobUpgradeNotesRes);
        long cappedAverageCharterDeicingJobRes = VTSCharterDeicingJob.cappedAverageCharterDeicingJob(new ArrayList<>(List.of(51L, 11L, 29L, 39L, 87L)), new ArrayList<>(List.of(39L, 38L, 2L, 63L)));
        score += cappedAverageCharterDeicingJobRes;
        boolean isDueCharterDeicingJobBeltRes = VTSCharterDeicingJobSchedule.isDueCharterDeicingJobBelt(units * 2L + 22L, units * 1L + 19L, units * 6L + 18L);
        if (isDueCharterDeicingJobBeltRes) score += 6L;
        List<Long> rationCharterDeicingJobRes = VTSCharterDeicingJob.rationCharterDeicingJob(new ArrayList<>(List.of(69L, 64L, 90L)), 2432L);
        score += rationCharterDeicingJobRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCharterDeicingJobSlotRes = VTSCharterDeicingJobValidator.inspectCharterDeicingJobSlot(975L, 11L, 632L);
        if (inspectCharterDeicingJobSlotRes) score += 5L;
        boolean flagRepeatCharterDeicingJobRes = VTSCharterDeicingJob.flagRepeatCharterDeicingJob(new ArrayList<>(List.of(20L, 36L, 76L, 6L)), 2394L, 2283L);
        if (flagRepeatCharterDeicingJobRes) score += 8L;
        long nextRunCharterDeicingJobMileageRes = VTSCharterDeicingJobSchedule.nextRunCharterDeicingJobMileage(units * 3L + 34L);
        score += nextRunCharterDeicingJobMileageRes;
        long respondCharterDeicingJobKioskWeightRes = VTSCharterDeicingJobHandler.respondCharterDeicingJobKioskWeight("slot", 2115L, 1062L);
        score += respondCharterDeicingJobKioskWeightRes;
        double yieldPerMileCharterDeicingJobGateRes = VTSCharterDeicingJobCalc.yieldPerMileCharterDeicingJobGate((double) units * 0.92 + 16.3, (double) units * 2.3 + 29.1);
        score += (long) yieldPerMileCharterDeicingJobGateRes;
        long missedRunsCharterDeicingJobGalleyRes = VTSCharterDeicingJobSchedule.missedRunsCharterDeicingJobGalley(units * 2L + 34L, units * 9L + 36L);
        score += missedRunsCharterDeicingJobGalleyRes;
        boolean vetCharterDeicingJobPaxOkRes = VTSCharterDeicingJobValidator.vetCharterDeicingJobPaxOk(units * 8L + 2L, units * 6L + 30L, units * 4L + 19L);
        if (vetCharterDeicingJobPaxOkRes) score += 5L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterDeicingJobSlotRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobSlot(units * 6L + 5L, units * 6L + 7L, units * 2L + 40L);
        notes = notes + ("," + viewCharterDeicingJobSlotRes);
        boolean checkCharterDeicingJobUpliftRes = VTSCharterDeicingJobValidator.checkCharterDeicingJobUplift(2670L, 2807L);
        if (checkCharterDeicingJobUpliftRes) score += 7L;
        String wrapCharterDeicingJobCouponRes = VTSCharterDeicingJobAdapter.wrapCharterDeicingJobCoupon("DISPATCH", 546L);
        notes = notes + ("/" + wrapCharterDeicingJobCouponRes);
        long excessCharterDeicingJobTowRes = VTSCharterDeicingJobJob.excessCharterDeicingJobTow(new ArrayList<>(List.of(units * 3L + 16L, units * 4L + 34L, units * 8L + 4L, units * 4L + 32L, units * 6L + 38L)), units * 6L + 2L);
        score += excessCharterDeicingJobTowRes;
        String encodeCharterDeicingJobTailRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobTail(units * 5L + 25L);
        notes = notes + (";" + encodeCharterDeicingJobTailRes);
        double ancillaryShareCharterDeicingJobGateRes = VTSCharterDeicingJobCalc.ancillaryShareCharterDeicingJobGate((double) units * 1.92 + 21.8, (double) units * 1.76 + 20.3);
        score += (long) ancillaryShareCharterDeicingJobGateRes;
        long runningBalanceCharterDeicingJobCrewRes = VTSCharterDeicingJobJob.runningBalanceCharterDeicingJobCrew(new ArrayList<>(List.of(17L, 29L, 82L)), 1717L);
        score += runningBalanceCharterDeicingJobCrewRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterDeicingJobHangarRes = VTSCharterDeicingJobJob.sampledSumCharterDeicingJobHangar(new ArrayList<>(List.of(units * 2L + 14L, units * 3L + 36L, units * 2L + 4L, units * 7L + 1L)));
        score += sampledSumCharterDeicingJobHangarRes;
        double takeoffMassKgCharterDeicingJobDeiceRes = VTSCharterDeicingJobCalc.takeoffMassKgCharterDeicingJobDeice((double) units * 1.44 + 23.2, (double) units * 0.89 + 19.9, (double) units * 2.09 + 10.4, (double) units * 1.36 + 19.8);
        score += (long) takeoffMassKgCharterDeicingJobDeiceRes;
        String viewCharterDeicingJobBoardingRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobBoarding(units * 5L + 4L, units * 6L + 10L);
        notes = notes + (";" + viewCharterDeicingJobBoardingRes);
        double yieldPerMileCharterDeicingJobUpliftRes = VTSCharterDeicingJobCalc.yieldPerMileCharterDeicingJobUplift((double) units * 3.06 + 3.0, (double) units * 2.0 + 5.4);
        score += (long) yieldPerMileCharterDeicingJobUpliftRes;
        long inspectCharterDeicingJobKioskMaskRes = VTSCharterDeicingJobValidator.inspectCharterDeicingJobKioskMask(1831L, 1913L);
        score += inspectCharterDeicingJobKioskMaskRes;
        boolean enforceCharterDeicingJobLimitRes = VTSCharterDeicingJob.enforceCharterDeicingJobLimit(83.3, 33.8, 52.9);
        if (enforceCharterDeicingJobLimitRes) score += 8L;
        String gradeCharterDeicingJobSectorMemberRes = VTSCharterDeicingJobPolicy.gradeCharterDeicingJobSectorMember(493L, 2396L, true);
        notes = notes + ("|" + gradeCharterDeicingJobSectorMemberRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterDeicingJobManifestRes = VTSCharterDeicingJobJob.batchCountCharterDeicingJobManifest(new ArrayList<>(List.of(23L, 84L, 82L, 1L)), 2121L);
        score += batchCountCharterDeicingJobManifestRes;
        String classifyCharterDeicingJobLoadRes = VTSCharterDeicingJob.classifyCharterDeicingJobLoad((double) units * 2.0 + 16.9, (double) units * 0.54 + 22.4, (double) units * 3.25 + 1.9);
        notes = notes + ("/" + classifyCharterDeicingJobLoadRes);
        long collapseRepeatsCharterDeicingJobUpgradeRes = VTSCharterDeicingJobJob.collapseRepeatsCharterDeicingJobUpgrade(new ArrayList<>(List.of(units * 5L + 6L, units * 5L + 33L, units * 5L + 14L, units * 2L + 11L, units * 4L + 14L)));
        score += collapseRepeatsCharterDeicingJobUpgradeRes;
        long interpolateCharterDeicingJobRes = VTSCharterDeicingJob.interpolateCharterDeicingJob(units * 9L + 12L);
        score += interpolateCharterDeicingJobRes;
        long runningBalanceCharterDeicingJobUpliftRes = VTSCharterDeicingJobJob.runningBalanceCharterDeicingJobUplift(new ArrayList<>(List.of(65L, 24L, 82L, 18L, 76L)), 1673L);
        score += runningBalanceCharterDeicingJobUpliftRes;
        double bagExcessFeeCharterDeicingJobFuelRes = VTSCharterDeicingJobCalc.bagExcessFeeCharterDeicingJobFuel((double) units * 3.17 + 9.8, (double) units * 2.05 + 18.5, (double) units * 2.02 + 21.0, (double) units * 2.02 + 7.8);
        score += (long) bagExcessFeeCharterDeicingJobFuelRes;
        boolean handleCharterDeicingJobWeatherAcceptsRes = VTSCharterDeicingJobHandler.handleCharterDeicingJobWeatherAccepts("inspect", 525L, 589L);
        if (handleCharterDeicingJobWeatherAcceptsRes) score += 8L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterDeicingJobRes = VTSCharterDeicingJob.isDuplicateCharterDeicingJob(new ArrayList<>(List.of(65L, 84L, 81L)), 141L, 2914L);
        if (isDuplicateCharterDeicingJobRes) score += 4L;
        double bagExcessFeeCharterDeicingJobDeiceRes = VTSCharterDeicingJobCalc.bagExcessFeeCharterDeicingJobDeice((double) units * 0.53 + 20.8, (double) units * 3.51 + 25.9, (double) units * 0.87 + 14.9, (double) units * 1.17 + 13.1);
        score += (long) bagExcessFeeCharterDeicingJobDeiceRes;
        long trimmedAverageCharterDeicingJobRes = VTSCharterDeicingJob.trimmedAverageCharterDeicingJob(new ArrayList<>(List.of(34L, 67L, 40L, 53L)), new ArrayList<>(List.of(86L, 72L, 54L, 22L, 84L)));
        score += trimmedAverageCharterDeicingJobRes;
        String viewCharterDeicingJobTowRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobTow(units * 4L + 6L, units * 9L + 9L);
        notes = notes + ("|" + viewCharterDeicingJobTowRes);
        String viewCharterDeicingJobKioskRerouteRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobKioskReroute(units * 7L + 29L, units * 3L + 21L, units * 8L + 5L);
        notes = notes + (";" + viewCharterDeicingJobKioskRerouteRes);
        String gradeCharterDeicingJobCabinLadderRes = VTSCharterDeicingJobPolicy.gradeCharterDeicingJobCabinLadder(units * 9L + 23L, units * 5L + 21L);
        notes = notes + ("," + gradeCharterDeicingJobCabinLadderRes);
        long scoreCharterDeicingJobRes = VTSCharterDeicingJob.scoreCharterDeicingJob(346L, 2578L, 316L, true);
        score += scoreCharterDeicingJobRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterDeicingJobTurnRes = VTSCharterDeicingJobJob.spreadOfCharterDeicingJobTurn(new ArrayList<>(List.of(33L, 39L, 84L, 37L, 30L)));
        score += spreadOfCharterDeicingJobTurnRes;
        String rateCharterDeicingJobLoadScoreRes = VTSCharterDeicingJobPolicy.rateCharterDeicingJobLoadScore(units * 5L + 6L, units * 2L + 17L, units * 8L + 28L);
        notes = notes + ("/" + rateCharterDeicingJobLoadScoreRes);
        String stampCharterDeicingJobGateRes = VTSCharterDeicingJobAuditHook.stampCharterDeicingJobGate("batch", "desk", 1633L, 320L);
        notes = notes + (";" + stampCharterDeicingJobGateRes);
        String auditCharterDeicingJobCargoRes = VTSCharterDeicingJobAuditHook.auditCharterDeicingJobCargo(caseId + "-c", caseId + "-d", units * 3L + 37L, units * 1L + 5L);
        notes = notes + ("|" + auditCharterDeicingJobCargoRes);
        long headroomCharterDeicingJobRes = VTSCharterDeicingJob.headroomCharterDeicingJob(58L, 645L);
        score += headroomCharterDeicingJobRes;
        String snapshotCharterDeicingJobPalletRes = VTSCharterDeicingJobMapper.snapshotCharterDeicingJobPallet(units * 5L + 12L, units * 9L + 20L, units * 9L + 22L);
        notes = notes + ("|" + snapshotCharterDeicingJobPalletRes);
        long staggerCharterDeicingJobRes = VTSCharterDeicingJob.staggerCharterDeicingJob(units * 7L + 9L, units * 5L + 2L, units * 4L + 35L);
        score += staggerCharterDeicingJobRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterDeicingJobBagScoreRes = VTSCharterDeicingJobPolicy.decideCharterDeicingJobBagScore(766L, 740L, 142L);
        notes = notes + ("|" + decideCharterDeicingJobBagScoreRes);
        String screenCharterDeicingJobRadarVerdictRes = VTSCharterDeicingJobValidator.screenCharterDeicingJobRadarVerdict(units * 3L + 4L, units * 1L + 37L);
        notes = notes + ("/" + screenCharterDeicingJobRadarVerdictRes);
        String calendarCharterDeicingJobRes = VTSCharterDeicingJob.calendarCharterDeicingJob(1353L, 1L);
        notes = notes + (";" + calendarCharterDeicingJobRes);
        String gradeCharterDeicingJobGateLadderRes = VTSCharterDeicingJobPolicy.gradeCharterDeicingJobGateLadder(1999L, 554L);
        notes = notes + ("," + gradeCharterDeicingJobGateLadderRes);
        long collapseRepeatsCharterDeicingJobSectorRes = VTSCharterDeicingJobJob.collapseRepeatsCharterDeicingJobSector(new ArrayList<>(List.of(units * 4L + 15L, units * 3L + 28L, units * 4L + 7L, units * 4L + 2L, units * 2L + 15L)));
        score += collapseRepeatsCharterDeicingJobSectorRes;
        double yieldPerMileCharterDeicingJobSlotRes = VTSCharterDeicingJobCalc.yieldPerMileCharterDeicingJobSlot((double) units * 3.72 + 8.7, (double) units * 2.74 + 19.9);
        score += (long) yieldPerMileCharterDeicingJobSlotRes;
        long vetCharterDeicingJobCabinErrorsRes = VTSCharterDeicingJobValidator.vetCharterDeicingJobCabinErrors(2742L, 1281L);
        score += vetCharterDeicingJobCabinErrorsRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterDeicingJobSlottingRes = VTSCharterDeicingJobAuditHook.stampCharterDeicingJobSlotting("desk", "desk", 262L, 1544L);
        notes = notes + ("|" + stampCharterDeicingJobSlottingRes);
        String snapshotCharterDeicingJobRampRes = VTSCharterDeicingJobMapper.snapshotCharterDeicingJobRamp(units * 6L + 25L, units * 6L + 2L, units * 2L + 23L);
        notes = notes + ("," + snapshotCharterDeicingJobRampRes);
        long missedRunsCharterDeicingJobMileageRes = VTSCharterDeicingJobSchedule.missedRunsCharterDeicingJobMileage(1385L, 2070L);
        score += missedRunsCharterDeicingJobMileageRes;
        boolean absorbCharterDeicingJobHoldAcceptsRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobHoldAccepts("spray", 577L, 1291L);
        if (absorbCharterDeicingJobHoldAcceptsRes) score += 8L;
        String absorbCharterDeicingJobRerouteRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobReroute("deice", units * 3L + 20L);
        notes = notes + ("," + absorbCharterDeicingJobRerouteRes);
        long decayedCharterDeicingJobBalanceRes = VTSCharterDeicingJob.decayedCharterDeicingJobBalance(1170L, 2652L);
        score += decayedCharterDeicingJobBalanceRes;
        String routeCharterDeicingJobDeiceLadderRes = VTSCharterDeicingJobPolicy.routeCharterDeicingJobDeiceLadder(632L, 2956L);
        notes = notes + ("," + routeCharterDeicingJobDeiceLadderRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterDeicingJobRes = VTSCharterDeicingJob.checkWindowCharterDeicingJob(2326L, 1193L, 2564L);
        if (checkWindowCharterDeicingJobRes) score += 2L;
        long decodeCharterDeicingJobSlottingRes = VTSCharterDeicingJobAdapter.decodeCharterDeicingJobSlotting("FUEL");
        score += decodeCharterDeicingJobSlottingRes;
        String rateCharterDeicingJobApronTreeRes = VTSCharterDeicingJobPolicy.rateCharterDeicingJobApronTree(units * 7L + 32L, units * 8L + 32L, units * 6L + 29L);
        notes = notes + ("/" + rateCharterDeicingJobApronTreeRes);
        String encodeCharterDeicingJobBeltRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobBelt(units * 8L + 1L);
        notes = notes + ("|" + encodeCharterDeicingJobBeltRes);
        String gradeCharterDeicingJobUpgradeLadderRes = VTSCharterDeicingJobPolicy.gradeCharterDeicingJobUpgradeLadder(1071L, 2790L);
        notes = notes + ("," + gradeCharterDeicingJobUpgradeLadderRes);
        double bagExcessFeeCharterDeicingJobConnectRes = VTSCharterDeicingJobCalc.bagExcessFeeCharterDeicingJobConnect((double) units * 2.39 + 11.9, (double) units * 0.66 + 24.7, (double) units * 1.41 + 18.6, (double) units * 2.55 + 23.0);
        score += (long) bagExcessFeeCharterDeicingJobConnectRes;
        long validateCharterDeicingJobFareMaskRes = VTSCharterDeicingJobValidator.validateCharterDeicingJobFareMask(242L, 2060L);
        score += validateCharterDeicingJobFareMaskRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterDeicingJobMileageMaskRes = VTSCharterDeicingJobValidator.screenCharterDeicingJobMileageMask(units * 2L + 8L, units * 1L + 32L);
        score += screenCharterDeicingJobMileageMaskRes;
        long sampledSumCharterDeicingJobBeltRes = VTSCharterDeicingJobJob.sampledSumCharterDeicingJobBelt(new ArrayList<>(List.of(units * 5L + 7L, units * 8L + 32L, units * 7L + 39L, units * 9L + 40L, units * 4L + 21L)));
        score += sampledSumCharterDeicingJobBeltRes;
        long modularCharterDeicingJobKeyRes = VTSCharterDeicingJob.modularCharterDeicingJobKey(793L);
        score += modularCharterDeicingJobKeyRes;
        long longestStreakCharterDeicingJobHoldRes = VTSCharterDeicingJobJob.longestStreakCharterDeicingJobHold(new ArrayList<>(List.of(units * 1L + 31L, units * 2L + 17L, units * 8L + 38L)), units * 7L + 28L);
        score += longestStreakCharterDeicingJobHoldRes;
        long penaltyCharterDeicingJobDelayRes = VTSCharterDeicingJob.penaltyCharterDeicingJobDelay(units * 3L + 24L, units * 8L + 32L);
        score += penaltyCharterDeicingJobDelayRes;
        long missedRunsCharterDeicingJobBeltRes = VTSCharterDeicingJobSchedule.missedRunsCharterDeicingJobBelt(units * 5L + 30L, units * 8L + 10L);
        score += missedRunsCharterDeicingJobBeltRes;
        long escalateCharterDeicingJobRes = VTSCharterDeicingJob.escalateCharterDeicingJob(units * 4L + 10L, units * 3L + 2L);
        score += escalateCharterDeicingJobRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterDeicingJobFareRes = VTSCharterDeicingJobAuditHook.checkpointCharterDeicingJobFare("ops", 2766L);
        notes = notes + ("|" + checkpointCharterDeicingJobFareRes);
        String routeCharterDeicingJobHoldScoreRes = VTSCharterDeicingJobPolicy.routeCharterDeicingJobHoldScore(1363L, 2110L, 2356L);
        notes = notes + ("/" + routeCharterDeicingJobHoldScoreRes);
        String classifyCharterDeicingJobPaxMemberRes = VTSCharterDeicingJobPolicy.classifyCharterDeicingJobPaxMember(units * 9L + 10L, units * 1L + 11L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCharterDeicingJobPaxMemberRes);
        long routeApprovalCharterDeicingJobRes = VTSCharterDeicingJob.routeApprovalCharterDeicingJob(2189L, 1384L);
        score += routeApprovalCharterDeicingJobRes;
        long windowCharterDeicingJobMeanRes = VTSCharterDeicingJob.windowCharterDeicingJobMean(new ArrayList<>(List.of(23L, 80L, 2L, 17L, 31L)), 1419L);
        score += windowCharterDeicingJobMeanRes;
        String absorbCharterDeicingJobGalleyStrictRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobGalleyStrict("spray", 2034L, 15L);
        notes = notes + (";" + absorbCharterDeicingJobGalleyStrictRes);
        double reserveFuelKgCharterDeicingJobGalleyRes = VTSCharterDeicingJobCalc.reserveFuelKgCharterDeicingJobGalley((double) units * 3.8 + 12.1, (double) units * 2.89 + 25.6, (double) units * 1.73 + 8.6);
        score += (long) reserveFuelKgCharterDeicingJobGalleyRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterDeicingJobGalleyAmountRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobGalleyAmount("inspect", units * 2L + 38L, units * 5L + 29L);
        score += absorbCharterDeicingJobGalleyAmountRes;
        String windowNowCharterDeicingJobKioskRes = VTSCharterDeicingJobSchedule.windowNowCharterDeicingJobKiosk(units * 9L + 24L, units * 2L + 26L);
        notes = notes + ("/" + windowNowCharterDeicingJobKioskRes);
        long spreadOfCharterDeicingJobCrewRes = VTSCharterDeicingJobJob.spreadOfCharterDeicingJobCrew(new ArrayList<>(List.of(units * 4L + 39L, units * 4L + 16L, units * 5L + 31L, units * 2L + 11L, units * 7L + 10L)));
        score += spreadOfCharterDeicingJobCrewRes;
        long approvalForCharterDeicingJobRes = VTSCharterDeicingJob.approvalForCharterDeicingJob(414L, 2615L);
        score += approvalForCharterDeicingJobRes;
        long batchCountCharterDeicingJobGateRes = VTSCharterDeicingJobJob.batchCountCharterDeicingJobGate(new ArrayList<>(List.of(36L, 41L, 73L)), 2431L);
        score += batchCountCharterDeicingJobGateRes;
        String viewCharterDeicingJobKioskRes = VTSCharterDeicingJobMapper.viewCharterDeicingJobKiosk(units * 6L + 30L, units * 2L + 23L, units * 2L + 2L);
        notes = notes + ("/" + viewCharterDeicingJobKioskRes);
        String windowForCharterDeicingJobRes = VTSCharterDeicingJob.windowForCharterDeicingJob(173L, 2L);
        notes = notes + ("," + windowForCharterDeicingJobRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterDeicingJobGateAmountRes = VTSCharterDeicingJobHandler.absorbCharterDeicingJobGateAmount("unknown", 2780L, 2983L);
        score += absorbCharterDeicingJobGateAmountRes;
        String encodeCharterDeicingJobMealRes = VTSCharterDeicingJobAdapter.encodeCharterDeicingJobMeal(397L);
        notes = notes + ("|" + encodeCharterDeicingJobMealRes);
        String judgeCharterDeicingJobCrewLadderRes = VTSCharterDeicingJobPolicy.judgeCharterDeicingJobCrewLadder(units * 7L + 6L, units * 4L + 27L);
        notes = notes + ("," + judgeCharterDeicingJobCrewLadderRes);
        long roundedPriceCharterDeicingJobRes = VTSCharterDeicingJob.roundedPriceCharterDeicingJob(units * 3L + 9L, units * 4L + 7L, (units % 2L) == 1L);
        score += roundedPriceCharterDeicingJobRes;
        String rateCharterDeicingJobDeiceMemberRes = VTSCharterDeicingJobPolicy.rateCharterDeicingJobDeiceMember(units * 7L + 7L, units * 7L + 38L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterDeicingJobDeiceMemberRes);
        long nextRunCharterDeicingJobBoardingRes = VTSCharterDeicingJobSchedule.nextRunCharterDeicingJobBoarding(units * 7L + 36L);
        score += nextRunCharterDeicingJobBoardingRes;
        long grantCharterDeicingJobWithinRes = VTSCharterDeicingJob.grantCharterDeicingJobWithin(1725L, 2969L, 708L);
        score += grantCharterDeicingJobWithinRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterDeicingJob review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterDeicingJobGateRes = VTSCharterDeicingJobJob.excessCharterDeicingJobGate(new ArrayList<>(List.of(16L, 35L, 48L)), 2777L);
        score += excessCharterDeicingJobGateRes;
        long nextOpenDayCharterDeicingJobRadarRes = VTSCharterDeicingJobSchedule.nextOpenDayCharterDeicingJobRadar(units * 1L + 4L, new ArrayList<>(List.of(units * 3L + 23L, units * 6L + 36L, units * 9L + 23L, units * 2L + 19L)));
        score += nextOpenDayCharterDeicingJobRadarRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterDeicingJob(String caseId, long units) {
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
