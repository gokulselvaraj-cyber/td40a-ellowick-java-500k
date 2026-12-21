package com.vantersea.turnaroundcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoDeicingJob: runs every rule and layer of the entity in steps. */
public final class VTSCargoDeicingJobReview {
    private VTSCargoDeicingJobReview() {}

    // CargoDeicingJob review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoDeicingJobKioskRes = VTSCargoDeicingJobCalc.takeoffMassKgCargoDeicingJobKiosk((double) units * 2.14 + 14.2, (double) units * 2.41 + 3.7, (double) units * 1.88 + 19.1, (double) units * 1.19 + 9.8);
        score += (long) takeoffMassKgCargoDeicingJobKioskRes;
        double bagExcessFeeCargoDeicingJobUpgradeRes = VTSCargoDeicingJobCalc.bagExcessFeeCargoDeicingJobUpgrade((double) units * 2.13 + 18.2, (double) units * 1.24 + 13.7, (double) units * 1.59 + 24.5, (double) units * 3.87 + 10.0);
        score += (long) bagExcessFeeCargoDeicingJobUpgradeRes;
        long envelopeSumCargoDeicingJobPushbackRes = VTSCargoDeicingJobAdapter.envelopeSumCargoDeicingJobPushback(new ArrayList<>(List.of(65L, 50L, 42L, 1L, 58L)));
        score += envelopeSumCargoDeicingJobPushbackRes;
        long nextRunCargoDeicingJobMealRes = VTSCargoDeicingJobSchedule.nextRunCargoDeicingJobMeal(units * 1L + 8L);
        score += nextRunCargoDeicingJobMealRes;
        String vetCargoDeicingJobCargoNotesRes = VTSCargoDeicingJobValidator.vetCargoDeicingJobCargoNotes(2529L, 2364L, 1634L);
        notes = notes + ("/" + vetCargoDeicingJobCargoNotesRes);
        double ancillaryShareCargoDeicingJobPaxRes = VTSCargoDeicingJobCalc.ancillaryShareCargoDeicingJobPax((double) units * 2.89 + 17.8, (double) units * 3.49 + 23.3);
        score += (long) ancillaryShareCargoDeicingJobPaxRes;
        String screenCargoDeicingJobPalletNotesRes = VTSCargoDeicingJobValidator.screenCargoDeicingJobPalletNotes(units * 4L + 21L, units * 9L + 3L);
        notes = notes + ("," + screenCargoDeicingJobPalletNotesRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoDeicingJobRes = VTSCargoDeicingJob.auditCargoDeicingJob("agent", "agent", 2731L, 2059L);
        notes = notes + ("," + auditCargoDeicingJobRes);
        long excessCargoDeicingJobGalleyRes = VTSCargoDeicingJobJob.excessCargoDeicingJobGalley(new ArrayList<>(List.of(32L, 66L, 34L, 67L, 48L)), 89L);
        score += excessCargoDeicingJobGalleyRes;
        String judgeCargoDeicingJobCrewTreeRes = VTSCargoDeicingJobPolicy.judgeCargoDeicingJobCrewTree(units * 5L + 19L, units * 3L + 32L, units * 1L + 9L);
        notes = notes + ("|" + judgeCargoDeicingJobCrewTreeRes);
        String auditCargoDeicingJobFuelRes = VTSCargoDeicingJobAuditHook.auditCargoDeicingJobFuel("ops", "desk", 1140L, 2250L);
        notes = notes + ("," + auditCargoDeicingJobFuelRes);
        String encodeCargoDeicingJobDeiceRes = VTSCargoDeicingJobAdapter.encodeCargoDeicingJobDeice(units * 8L + 4L);
        notes = notes + ("|" + encodeCargoDeicingJobDeiceRes);
        String digestCargoDeicingJobBoardingRes = VTSCargoDeicingJobMapper.digestCargoDeicingJobBoarding(units * 6L + 33L, units * 3L + 24L);
        notes = notes + ("," + digestCargoDeicingJobBoardingRes);
        long handleCargoDeicingJobCouponWeightRes = VTSCargoDeicingJobHandler.handleCargoDeicingJobCouponWeight("unknown", units * 7L + 33L, units * 2L + 33L);
        score += handleCargoDeicingJobCouponWeightRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoDeicingJobRampRes = VTSCargoDeicingJobMapper.summaryCargoDeicingJobRamp(units * 2L + 10L, units * 4L + 36L);
        notes = notes + ("|" + summaryCargoDeicingJobRampRes);
        long stepsPassedCargoDeicingJobRes = VTSCargoDeicingJob.stepsPassedCargoDeicingJob(1983L, new ArrayList<>(List.of(83L, 85L, 90L)));
        score += stepsPassedCargoDeicingJobRes;
        String labelCargoDeicingJobRadarRes = VTSCargoDeicingJobMapper.labelCargoDeicingJobRadar(units * 6L + 3L, units * 1L + 31L, units * 4L + 28L);
        notes = notes + ("/" + labelCargoDeicingJobRadarRes);
        long backoffCargoDeicingJobRes = VTSCargoDeicingJob.backoffCargoDeicingJob(1703L, 2900L, 2497L);
        score += backoffCargoDeicingJobRes;
        double takeoffMassKgCargoDeicingJobGalleyRes = VTSCargoDeicingJobCalc.takeoffMassKgCargoDeicingJobGalley((double) units * 0.66 + 4.4, (double) units * 3.36 + 12.3, (double) units * 1.92 + 9.2, (double) units * 2.77 + 24.3);
        score += (long) takeoffMassKgCargoDeicingJobGalleyRes;
        long compoundCargoDeicingJobPenaltyRes = VTSCargoDeicingJob.compoundCargoDeicingJobPenalty(units * 2L + 16L, units * 2L + 4L);
        score += compoundCargoDeicingJobPenaltyRes;
        String handleCargoDeicingJobBoardingRes = VTSCargoDeicingJobHandler.handleCargoDeicingJobBoarding("spray", units * 4L + 10L);
        notes = notes + ("," + handleCargoDeicingJobBoardingRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoDeicingJobCargoRes = VTSCargoDeicingJobJob.sampledSumCargoDeicingJobCargo(new ArrayList<>(List.of(units * 3L + 2L, units * 6L + 39L, units * 2L + 38L, units * 4L + 25L, units * 6L + 28L)));
        score += sampledSumCargoDeicingJobCargoRes;
        String inspectCargoDeicingJobCargoNotesRes = VTSCargoDeicingJobValidator.inspectCargoDeicingJobCargoNotes(2074L, 2155L, 2531L);
        notes = notes + ("/" + inspectCargoDeicingJobCargoNotesRes);
        boolean absorbCargoDeicingJobTaxiAcceptsRes = VTSCargoDeicingJobHandler.absorbCargoDeicingJobTaxiAccepts("unknown", units * 9L + 6L, units * 8L + 2L);
        if (absorbCargoDeicingJobTaxiAcceptsRes) score += 7L;
        String receiveCargoDeicingJobTowStrictRes = VTSCargoDeicingJobHandler.receiveCargoDeicingJobTowStrict("galley", 811L, 53L);
        notes = notes + ("|" + receiveCargoDeicingJobTowStrictRes);
        boolean screenCargoDeicingJobCabinOkRes = VTSCargoDeicingJobValidator.screenCargoDeicingJobCabinOk(421L, 1825L);
        if (screenCargoDeicingJobCabinOkRes) score += 1L;
        long nextOpenDayCargoDeicingJobLoungeRes = VTSCargoDeicingJobSchedule.nextOpenDayCargoDeicingJobLounge(1867L, new ArrayList<>(List.of(35L, 57L, 56L, 37L)));
        score += nextOpenDayCargoDeicingJobLoungeRes;
        long averageCargoDeicingJobWeightedRes = VTSCargoDeicingJob.averageCargoDeicingJobWeighted(new ArrayList<>(List.of(12L, 16L, 71L)), new ArrayList<>(List.of(45L, 47L, 14L, 55L)));
        score += averageCargoDeicingJobWeightedRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCargoDeicingJobStandAmountRes = VTSCargoDeicingJobHandler.reactCargoDeicingJobStandAmount("expire", 1214L, 2598L);
        score += reactCargoDeicingJobStandAmountRes;
        String absorbCargoDeicingJobApronRes = VTSCargoDeicingJobHandler.absorbCargoDeicingJobApron("unknown", units * 9L + 34L);
        notes = notes + ("/" + absorbCargoDeicingJobApronRes);
        long runningBalanceCargoDeicingJobDispatchRes = VTSCargoDeicingJobJob.runningBalanceCargoDeicingJobDispatch(new ArrayList<>(List.of(46L, 84L, 73L)), 378L);
        score += runningBalanceCargoDeicingJobDispatchRes;
        String rateCargoDeicingJobManifestLadderRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobManifestLadder(2205L, 84L);
        notes = notes + ("|" + rateCargoDeicingJobManifestLadderRes);
        long longestStreakCargoDeicingJobBlockRes = VTSCargoDeicingJobJob.longestStreakCargoDeicingJobBlock(new ArrayList<>(List.of(89L, 10L, 86L, 25L, 90L)), 2841L);
        score += longestStreakCargoDeicingJobBlockRes;
        String decideCargoDeicingJobFareLadderRes = VTSCargoDeicingJobPolicy.decideCargoDeicingJobFareLadder(units * 6L + 25L, units * 5L + 19L);
        notes = notes + ("," + decideCargoDeicingJobFareLadderRes);
        String wrapCargoDeicingJobMileageRes = VTSCargoDeicingJobAdapter.wrapCargoDeicingJobMileage("KIOSK", units * 1L + 12L);
        notes = notes + ("|" + wrapCargoDeicingJobMileageRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoDeicingJobFareMemberRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobFareMember(units * 3L + 14L, units * 5L + 29L, (units % 2L) == 1L);
        notes = notes + ("|" + rateCargoDeicingJobFareMemberRes);
        long escalateCargoDeicingJobRes = VTSCargoDeicingJob.escalateCargoDeicingJob(912L, 900L);
        score += escalateCargoDeicingJobRes;
        double reserveFuelKgCargoDeicingJobFareRes = VTSCargoDeicingJobCalc.reserveFuelKgCargoDeicingJobFare((double) units * 3.76 + 15.9, (double) units * 1.44 + 8.1, (double) units * 2.95 + 5.1);
        score += (long) reserveFuelKgCargoDeicingJobFareRes;
        long absorbCargoDeicingJobLoadAmountRes = VTSCargoDeicingJobHandler.absorbCargoDeicingJobLoadAmount("cabin", units * 1L + 31L, units * 2L + 10L);
        score += absorbCargoDeicingJobLoadAmountRes;
        String severityCargoDeicingJobUpliftRes = VTSCargoDeicingJobAuditHook.severityCargoDeicingJobUplift(caseId + "-a", units * 5L + 28L, units * 9L + 8L);
        notes = notes + (";" + severityCargoDeicingJobUpliftRes);
        long steadyBandCargoDeicingJobRes = VTSCargoDeicingJob.steadyBandCargoDeicingJob(units * 1L + 13L, units * 2L + 2L);
        score += steadyBandCargoDeicingJobRes;
        String classifyCargoDeicingJobLoadRes = VTSCargoDeicingJob.classifyCargoDeicingJobLoad((double) units * 1.61 + 11.0, (double) units * 3.92 + 29.6, (double) units * 0.82 + 3.3);
        notes = notes + (";" + classifyCargoDeicingJobLoadRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCargoDeicingJobOutlookRes = VTSCargoDeicingJob.trendCargoDeicingJobOutlook(new ArrayList<>(List.of(48L, 3L, 53L, 83L)), 2839L);
        score += trendCargoDeicingJobOutlookRes;
        String reactCargoDeicingJobCouponStrictRes = VTSCargoDeicingJobHandler.reactCargoDeicingJobCouponStrict("spray", 2512L, 28L);
        notes = notes + ("," + reactCargoDeicingJobCouponStrictRes);
        String classifyCargoDeicingJobManifestRes = VTSCargoDeicingJobPolicy.classifyCargoDeicingJobManifest(97L, 2336L, 149L);
        notes = notes + ("|" + classifyCargoDeicingJobManifestRes);
        boolean canProcessCargoDeicingJobRes = VTSCargoDeicingJob.canProcessCargoDeicingJob(2461L, 369L, 2413L);
        if (canProcessCargoDeicingJobRes) score += 7L;
        boolean isDueCargoDeicingJobFuelRes = VTSCargoDeicingJobSchedule.isDueCargoDeicingJobFuel(855L, 369L, 2554L);
        if (isDueCargoDeicingJobFuelRes) score += 1L;
        long modularCargoDeicingJobKeyRes = VTSCargoDeicingJob.modularCargoDeicingJobKey(834L);
        score += modularCargoDeicingJobKeyRes;
        long receiveCargoDeicingJobFareWeightRes = VTSCargoDeicingJobHandler.receiveCargoDeicingJobFareWeight("inspect", 2859L, 2286L);
        score += receiveCargoDeicingJobFareWeightRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCargoDeicingJobRerouteNotesRes = VTSCargoDeicingJobValidator.inspectCargoDeicingJobRerouteNotes(units * 7L + 5L, units * 4L + 25L);
        notes = notes + (";" + inspectCargoDeicingJobRerouteNotesRes);
        String summaryCargoDeicingJobWeatherRes = VTSCargoDeicingJobMapper.summaryCargoDeicingJobWeather(units * 1L + 5L, units * 5L + 21L, units * 8L + 7L);
        notes = notes + ("/" + summaryCargoDeicingJobWeatherRes);
        double turnBufferMinCargoDeicingJobTowRes = VTSCargoDeicingJobCalc.turnBufferMinCargoDeicingJobTow((double) units * 3.33 + 13.4, (double) units * 2.87 + 11.6, (double) units * 1.36 + 4.0, (double) units * 2.36 + 5.0);
        score += (long) turnBufferMinCargoDeicingJobTowRes;
        long ageCargoDeicingJobRes = VTSCargoDeicingJob.ageCargoDeicingJob(2158L, 1925L);
        score += ageCargoDeicingJobRes;
        String decideCargoDeicingJobStandMemberRes = VTSCargoDeicingJobPolicy.decideCargoDeicingJobStandMember(516L, 1973L, false);
        notes = notes + ("," + decideCargoDeicingJobStandMemberRes);
        long forecastCargoDeicingJobRecentRes = VTSCargoDeicingJob.forecastCargoDeicingJobRecent(new ArrayList<>(List.of(35L, 82L, 38L)));
        score += forecastCargoDeicingJobRecentRes;
        boolean screenCargoDeicingJobLoadOkRes = VTSCargoDeicingJobValidator.screenCargoDeicingJobLoadOk(units * 7L + 17L, units * 3L + 3L);
        if (screenCargoDeicingJobLoadOkRes) score += 7L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoDeicingJobKioskRes = VTSCargoDeicingJobJob.tallyBandsCargoDeicingJobKiosk(new ArrayList<>(List.of(units * 3L + 16L, units * 1L + 5L, units * 7L + 28L, units * 2L + 14L)));
        score += tallyBandsCargoDeicingJobKioskRes.size();
        String windowNowCargoDeicingJobDispatchTurnRes = VTSCargoDeicingJobSchedule.windowNowCargoDeicingJobDispatchTurn(1639L, 2577L);
        notes = notes + ("/" + windowNowCargoDeicingJobDispatchTurnRes);
        double delayCompensationCargoDeicingJobCargoRes = VTSCargoDeicingJobCalc.delayCompensationCargoDeicingJobCargo((double) units * 0.57 + 12.7, (double) units * 1.41 + 28.1, (double) units * 1.4 + 29.2, (double) units * 3.36 + 5.3, (double) units * 3.58 + 1.9);
        score += (long) delayCompensationCargoDeicingJobCargoRes;
        long envelopeSumCargoDeicingJobHoldRes = VTSCargoDeicingJobAdapter.envelopeSumCargoDeicingJobHold(new ArrayList<>(List.of(units * 2L + 38L, units * 1L + 35L, units * 6L + 26L)));
        score += envelopeSumCargoDeicingJobHoldRes;
        long collapseRepeatsCargoDeicingJobBoardingRes = VTSCargoDeicingJobJob.collapseRepeatsCargoDeicingJobBoarding(new ArrayList<>(List.of(units * 5L + 22L, units * 3L + 3L, units * 7L + 11L, units * 6L + 33L, units * 9L + 24L)));
        score += collapseRepeatsCargoDeicingJobBoardingRes;
        List<Long> rationCargoDeicingJobRes = VTSCargoDeicingJob.rationCargoDeicingJob(new ArrayList<>(List.of(16L, 20L, 41L, 26L, 22L)), 115L);
        score += rationCargoDeicingJobRes.size();
        long reactCargoDeicingJobGalleyAmountRes = VTSCargoDeicingJobHandler.reactCargoDeicingJobGalleyAmount("expire", 2921L, 451L);
        score += reactCargoDeicingJobGalleyAmountRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoDeicingJobUpgradeRes = VTSCargoDeicingJobJob.spreadOfCargoDeicingJobUpgrade(new ArrayList<>(List.of(units * 7L + 2L, units * 7L + 3L, units * 2L + 23L, units * 5L + 9L, units * 4L + 3L)));
        score += spreadOfCargoDeicingJobUpgradeRes;
        String rateCargoDeicingJobCargoMemberRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobCargoMember(2878L, 402L, true);
        notes = notes + (";" + rateCargoDeicingJobCargoMemberRes);
        String encodeCargoDeicingJobTowRes = VTSCargoDeicingJobAdapter.encodeCargoDeicingJobTow(units * 9L + 10L);
        notes = notes + ("," + encodeCargoDeicingJobTowRes);
        String gradeCargoDeicingJobTailRes = VTSCargoDeicingJobPolicy.gradeCargoDeicingJobTail(2635L, 1572L, 314L);
        notes = notes + ("|" + gradeCargoDeicingJobTailRes);
        long penaltyCargoDeicingJobDelayRes = VTSCargoDeicingJob.penaltyCargoDeicingJobDelay(1704L, 2269L);
        score += penaltyCargoDeicingJobDelayRes;
        double delayCompensationCargoDeicingJobTurnRes = VTSCargoDeicingJobCalc.delayCompensationCargoDeicingJobTurn((double) units * 3.39 + 13.4, (double) units * 3.02 + 15.6, (double) units * 3.1 + 2.3, (double) units * 2.6 + 11.5, (double) units * 2.21 + 23.3);
        score += (long) delayCompensationCargoDeicingJobTurnRes;
        long envelopeSumCargoDeicingJobUpliftRes = VTSCargoDeicingJobAdapter.envelopeSumCargoDeicingJobUplift(new ArrayList<>(List.of(90L, 43L, 54L, 36L)));
        score += envelopeSumCargoDeicingJobUpliftRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoDeicingJobCrewRes = VTSCargoDeicingJobAdapter.negotiateCargoDeicingJobCrew(1815L, "PUSHBACK");
        notes = notes + ("," + negotiateCargoDeicingJobCrewRes);
        double turnBufferMinCargoDeicingJobDispatchRes = VTSCargoDeicingJobCalc.turnBufferMinCargoDeicingJobDispatch((double) units * 1.77 + 9.4, (double) units * 2.89 + 7.0, (double) units * 3.02 + 16.8, (double) units * 3.0 + 26.4);
        score += (long) turnBufferMinCargoDeicingJobDispatchRes;
        String stampCargoDeicingJobDispatchRes = VTSCargoDeicingJobAuditHook.stampCargoDeicingJobDispatch("desk", "batch", 2068L, 33L);
        notes = notes + ("|" + stampCargoDeicingJobDispatchRes);
        long decayedCargoDeicingJobBalanceRes = VTSCargoDeicingJob.decayedCargoDeicingJobBalance(1602L, 770L);
        score += decayedCargoDeicingJobBalanceRes;
        String classifyCargoDeicingJobDispatchScoreRes = VTSCargoDeicingJobPolicy.classifyCargoDeicingJobDispatchScore(1430L, 1222L, 1819L);
        notes = notes + (";" + classifyCargoDeicingJobDispatchScoreRes);
        long batchCountCargoDeicingJobCouponRes = VTSCargoDeicingJobJob.batchCountCargoDeicingJobCoupon(new ArrayList<>(List.of(4L, 78L, 26L)), 67L);
        score += batchCountCargoDeicingJobCouponRes;
        String encodeCargoDeicingJobUpgradeRes = VTSCargoDeicingJobAdapter.encodeCargoDeicingJobUpgrade(units * 7L + 20L);
        notes = notes + (";" + encodeCargoDeicingJobUpgradeRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoDeicingJobHoldTreeRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobHoldTree(units * 1L + 1L, units * 3L + 30L, units * 3L + 27L);
        notes = notes + ("," + rateCargoDeicingJobHoldTreeRes);
        long countSwitchesCargoDeicingJobRes = VTSCargoDeicingJob.countSwitchesCargoDeicingJob(new ArrayList<>(List.of(units * 6L + 20L, units * 3L + 37L, units * 6L + 39L, units * 1L + 3L, units * 6L + 26L)));
        score += countSwitchesCargoDeicingJobRes;
        String wrapCargoDeicingJobUpgradeRes = VTSCargoDeicingJobAdapter.wrapCargoDeicingJobUpgrade("??", 862L);
        notes = notes + ("/" + wrapCargoDeicingJobUpgradeRes);
        String digestCargoDeicingJobKioskRes = VTSCargoDeicingJobMapper.digestCargoDeicingJobKiosk(units * 8L + 32L, units * 3L + 17L);
        notes = notes + ("," + digestCargoDeicingJobKioskRes);
        String checkpointCargoDeicingJobUpliftRes = VTSCargoDeicingJobAuditHook.checkpointCargoDeicingJobUplift("desk", 2959L);
        notes = notes + ("|" + checkpointCargoDeicingJobUpliftRes);
        long screenCargoDeicingJobUpliftMaskRes = VTSCargoDeicingJobValidator.screenCargoDeicingJobUpliftMask(1706L, 221L);
        score += screenCargoDeicingJobUpliftMaskRes;
        long spreadOfCargoDeicingJobCargoRes = VTSCargoDeicingJobJob.spreadOfCargoDeicingJobCargo(new ArrayList<>(List.of(units * 8L + 8L, units * 3L + 27L, units * 6L + 22L, units * 7L + 40L, units * 8L + 4L)));
        score += spreadOfCargoDeicingJobCargoRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoDeicingJobRadarRes = VTSCargoDeicingJobCalc.crewDutyHoursCargoDeicingJobRadar((double) units * 0.71 + 6.2, (double) units * 1.8 + 18.1, (double) units * 1.4 + 11.2);
        score += (long) crewDutyHoursCargoDeicingJobRadarRes;
        double bagExcessFeeCargoDeicingJobManifestRes = VTSCargoDeicingJobCalc.bagExcessFeeCargoDeicingJobManifest((double) units * 1.97 + 1.6, (double) units * 3.47 + 5.0, (double) units * 1.23 + 14.5, (double) units * 3.98 + 11.8);
        score += (long) bagExcessFeeCargoDeicingJobManifestRes;
        double turnBufferMinCargoDeicingJobSlotRes = VTSCargoDeicingJobCalc.turnBufferMinCargoDeicingJobSlot((double) units * 2.82 + 1.6, (double) units * 0.94 + 10.0, (double) units * 1.38 + 15.0, (double) units * 3.64 + 16.5);
        score += (long) turnBufferMinCargoDeicingJobSlotRes;
        String stampCargoDeicingJobConnectRes = VTSCargoDeicingJobAuditHook.stampCargoDeicingJobConnect(caseId + "-d", caseId + "-d", units * 1L + 20L, units * 7L + 4L);
        notes = notes + ("/" + stampCargoDeicingJobConnectRes);
        long sampledSumCargoDeicingJobKioskRes = VTSCargoDeicingJobJob.sampledSumCargoDeicingJobKiosk(new ArrayList<>(List.of(units * 7L + 27L, units * 5L + 14L, units * 5L + 10L, units * 1L + 27L)));
        score += sampledSumCargoDeicingJobKioskRes;
        String stateOfServiceCargoDeicingJobRes = VTSCargoDeicingJob.stateOfServiceCargoDeicingJob(2603L, 600L);
        notes = notes + ("/" + stateOfServiceCargoDeicingJobRes);
        long sampledSumCargoDeicingJobBoardingRes = VTSCargoDeicingJobJob.sampledSumCargoDeicingJobBoarding(new ArrayList<>(List.of(units * 7L + 9L, units * 5L + 38L, units * 4L + 30L)));
        score += sampledSumCargoDeicingJobBoardingRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoDeicingJobTailRes = VTSCargoDeicingJobJob.collapseRepeatsCargoDeicingJobTail(new ArrayList<>(List.of(69L, 34L, 19L, 15L, 54L)));
        score += collapseRepeatsCargoDeicingJobTailRes;
        String wrapCargoDeicingJobHangarRes = VTSCargoDeicingJobAdapter.wrapCargoDeicingJobHangar("MANIFEST", 989L);
        notes = notes + (";" + wrapCargoDeicingJobHangarRes);
        long nextRunCargoDeicingJobDeiceRes = VTSCargoDeicingJobSchedule.nextRunCargoDeicingJobDeice(units * 5L + 4L);
        score += nextRunCargoDeicingJobDeiceRes;
        List<Long> tallyBandsCargoDeicingJobApronRes = VTSCargoDeicingJobJob.tallyBandsCargoDeicingJobApron(new ArrayList<>(List.of(65L, 13L, 89L, 3L)));
        score += tallyBandsCargoDeicingJobApronRes.size();
        String snapshotCargoDeicingJobBagRes = VTSCargoDeicingJobMapper.snapshotCargoDeicingJobBag(units * 5L + 37L, units * 6L + 35L);
        notes = notes + ("|" + snapshotCargoDeicingJobBagRes);
        List<Long> chunkByLoadCargoDeicingJobTurnRes = VTSCargoDeicingJobJob.chunkByLoadCargoDeicingJobTurn(new ArrayList<>(List.of(units * 2L + 27L, units * 1L + 26L, units * 8L + 1L)), units * 7L + 19L);
        score += chunkByLoadCargoDeicingJobTurnRes.size();
        String exportCargoDeicingJobFuelRes = VTSCargoDeicingJobMapper.exportCargoDeicingJobFuel(units * 2L + 8L, units * 4L + 36L);
        notes = notes + ("," + exportCargoDeicingJobFuelRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverCargoDeicingJobRes = VTSCargoDeicingJob.countOverCargoDeicingJob(new ArrayList<>(List.of(units * 1L + 10L, units * 2L + 7L, units * 2L + 1L, units * 4L + 33L)), units * 5L + 7L);
        score += countOverCargoDeicingJobRes;
        long absorbCargoDeicingJobMealAmountRes = VTSCargoDeicingJobHandler.absorbCargoDeicingJobMealAmount("expire", 2771L, 2986L);
        score += absorbCargoDeicingJobMealAmountRes;
        long batchCountCargoDeicingJobTurnRes = VTSCargoDeicingJobJob.batchCountCargoDeicingJobTurn(new ArrayList<>(List.of(54L, 85L, 46L, 65L)), 224L);
        score += batchCountCargoDeicingJobTurnRes;
        long runningBalanceCargoDeicingJobSlotRes = VTSCargoDeicingJobJob.runningBalanceCargoDeicingJobSlot(new ArrayList<>(List.of(76L, 3L, 84L, 14L, 27L)), 1550L);
        score += runningBalanceCargoDeicingJobSlotRes;
        String gradeCargoDeicingJobHangarMemberRes = VTSCargoDeicingJobPolicy.gradeCargoDeicingJobHangarMember(2076L, 1964L, false);
        notes = notes + ("," + gradeCargoDeicingJobHangarMemberRes);
        long vetCargoDeicingJobTaxiMaskRes = VTSCargoDeicingJobValidator.vetCargoDeicingJobTaxiMask(1338L, 842L, 1087L);
        score += vetCargoDeicingJobTaxiMaskRes;
        long missedRunsCargoDeicingJobMealRes = VTSCargoDeicingJobSchedule.missedRunsCargoDeicingJobMeal(units * 7L + 23L, units * 2L + 20L);
        score += missedRunsCargoDeicingJobMealRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoDeicingJobHangarMemberRes = VTSCargoDeicingJobPolicy.routeCargoDeicingJobHangarMember(355L, 1872L, true);
        notes = notes + (";" + routeCargoDeicingJobHangarMemberRes);
        String classifyCargoDeicingJobTailLadderRes = VTSCargoDeicingJobPolicy.classifyCargoDeicingJobTailLadder(units * 5L + 39L, units * 4L + 37L);
        notes = notes + ("," + classifyCargoDeicingJobTailLadderRes);
        long fairShareCargoDeicingJobRes = VTSCargoDeicingJob.fairShareCargoDeicingJob(units * 2L + 8L, units * 1L + 31L);
        score += fairShareCargoDeicingJobRes;
        String vetCargoDeicingJobHoldVerdictRes = VTSCargoDeicingJobValidator.vetCargoDeicingJobHoldVerdict(units * 8L + 38L, units * 2L + 27L);
        notes = notes + ("/" + vetCargoDeicingJobHoldVerdictRes);
        String routeCargoDeicingJobHoldRes = VTSCargoDeicingJobPolicy.routeCargoDeicingJobHold(2133L, 855L, 1035L);
        notes = notes + ("/" + routeCargoDeicingJobHoldRes);
        long roundedPriceCargoDeicingJobRes = VTSCargoDeicingJob.roundedPriceCargoDeicingJob(units * 2L + 39L, units * 8L + 6L, (units % 2L) == 0L);
        score += roundedPriceCargoDeicingJobRes;
        String summaryCargoDeicingJobFareRes = VTSCargoDeicingJobMapper.summaryCargoDeicingJobFare(units * 9L + 18L, units * 8L + 28L);
        notes = notes + (";" + summaryCargoDeicingJobFareRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoDeicingJobCabinRes = VTSCargoDeicingJobAdapter.encodeCargoDeicingJobCabin(165L);
        notes = notes + (";" + encodeCargoDeicingJobCabinRes);
        long screenCargoDeicingJobCrewMaskRes = VTSCargoDeicingJobValidator.screenCargoDeicingJobCrewMask(units * 9L + 31L, units * 4L + 35L, units * 4L + 28L);
        score += screenCargoDeicingJobCrewMaskRes;
        long unmatchedCargoDeicingJobRes = VTSCargoDeicingJob.unmatchedCargoDeicingJob(new ArrayList<>(List.of(units * 5L + 31L, units * 2L + 10L, units * 4L + 15L, units * 8L + 36L)), new ArrayList<>(List.of(units * 2L + 14L, units * 5L + 29L, units * 1L + 3L, units * 7L + 26L, units * 4L + 11L)), units * 5L + 33L);
        score += unmatchedCargoDeicingJobRes;
        String checkpointCargoDeicingJobTowRes = VTSCargoDeicingJobAuditHook.checkpointCargoDeicingJobTow("desk", 2860L);
        notes = notes + ("," + checkpointCargoDeicingJobTowRes);
        long splitCargoDeicingJobLevyRes = VTSCargoDeicingJob.splitCargoDeicingJobLevy(2346L, 850L, 60L);
        score += splitCargoDeicingJobLevyRes;
        long inspectCargoDeicingJobSlottingMaskRes = VTSCargoDeicingJobValidator.inspectCargoDeicingJobSlottingMask(1916L, 2042L);
        score += inspectCargoDeicingJobSlottingMaskRes;
        String trailCargoDeicingJobRes = VTSCargoDeicingJob.trailCargoDeicingJob("ops", "desk", 762L, 1066L);
        notes = notes + ("," + trailCargoDeicingJobRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoDeicingJobTailRes = VTSCargoDeicingJobMapper.summaryCargoDeicingJobTail(units * 1L + 6L, units * 3L + 14L, units * 7L + 23L);
        notes = notes + ("," + summaryCargoDeicingJobTailRes);
        String rateCargoDeicingJobPaxTreeRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobPaxTree(units * 9L + 11L, units * 4L + 13L, units * 6L + 8L);
        notes = notes + ("/" + rateCargoDeicingJobPaxTreeRes);
        boolean validateCargoDeicingJobLoungeGateRes = VTSCargoDeicingJobValidator.validateCargoDeicingJobLoungeGate(986L, 706L);
        if (validateCargoDeicingJobLoungeGateRes) score += 7L;
        String wrapCargoDeicingJobBoardingRes = VTSCargoDeicingJobAdapter.wrapCargoDeicingJobBoarding("LOUNGE", units * 6L + 25L);
        notes = notes + (";" + wrapCargoDeicingJobBoardingRes);
        long missedRunsCargoDeicingJobBeltRes = VTSCargoDeicingJobSchedule.missedRunsCargoDeicingJobBelt(units * 9L + 33L, units * 3L + 24L);
        score += missedRunsCargoDeicingJobBeltRes;
        boolean isDueCargoDeicingJobRerouteRes = VTSCargoDeicingJobSchedule.isDueCargoDeicingJobReroute(503L, 1554L, 1450L);
        if (isDueCargoDeicingJobRerouteRes) score += 9L;
        long interpolateCargoDeicingJobRes = VTSCargoDeicingJob.interpolateCargoDeicingJob(units * 5L + 3L);
        score += interpolateCargoDeicingJobRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoDeicingJobGateScoreRes = VTSCargoDeicingJobPolicy.rateCargoDeicingJobGateScore(2998L, 1829L, 2474L);
        notes = notes + ("|" + rateCargoDeicingJobGateScoreRes);
        boolean checkCargoDeicingJobFuelOkRes = VTSCargoDeicingJobValidator.checkCargoDeicingJobFuelOk(2038L, 2591L);
        if (checkCargoDeicingJobFuelOkRes) score += 4L;
        long steppedPenaltyCargoDeicingJobRes = VTSCargoDeicingJob.steppedPenaltyCargoDeicingJob(1345L, 2326L);
        score += steppedPenaltyCargoDeicingJobRes;
        long overflowCostCargoDeicingJobRes = VTSCargoDeicingJob.overflowCostCargoDeicingJob(1738L, 2573L);
        score += overflowCostCargoDeicingJobRes;
        long rankCargoDeicingJobRes = VTSCargoDeicingJob.rankCargoDeicingJob(units * 5L + 21L, units * 6L + 21L, units * 8L + 29L, (units % 2L) == 0L);
        score += rankCargoDeicingJobRes;
        String digestCargoDeicingJobCrewRes = VTSCargoDeicingJobMapper.digestCargoDeicingJobCrew(units * 8L + 2L, units * 5L + 19L, units * 8L + 23L);
        notes = notes + ("/" + digestCargoDeicingJobCrewRes);
        String auditCargoDeicingJobDispatchRes = VTSCargoDeicingJobAuditHook.auditCargoDeicingJobDispatch(caseId + "-b", caseId + "-d", units * 7L + 18L, units * 4L + 22L);
        notes = notes + ("|" + auditCargoDeicingJobDispatchRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCargoDeicingJobRes = VTSCargoDeicingJob.headroomCargoDeicingJob(1844L, 414L);
        score += headroomCargoDeicingJobRes;
        String slotForCargoDeicingJobRes = VTSCargoDeicingJob.slotForCargoDeicingJob(1430L, 3L);
        notes = notes + ("|" + slotForCargoDeicingJobRes);
        boolean validateCargoDeicingJobSectorOkRes = VTSCargoDeicingJobValidator.validateCargoDeicingJobSectorOk(units * 7L + 18L, units * 7L + 17L);
        if (validateCargoDeicingJobSectorOkRes) score += 4L;
        boolean isDueCargoDeicingJobDeiceRes = VTSCargoDeicingJobSchedule.isDueCargoDeicingJobDeice(1369L, 1241L, 1635L);
        if (isDueCargoDeicingJobDeiceRes) score += 5L;
        long carryOverCargoDeicingJobRes = VTSCargoDeicingJob.carryOverCargoDeicingJob(172L, 1568L, 1819L);
        score += carryOverCargoDeicingJobRes;
        long nearestCargoDeicingJobPointRes = VTSCargoDeicingJob.nearestCargoDeicingJobPoint(units * 6L + 25L, new ArrayList<>(List.of(units * 3L + 5L, units * 3L + 35L, units * 8L + 14L, units * 3L + 21L)));
        score += nearestCargoDeicingJobPointRes;
        double loadFactorPctCargoDeicingJobTowRes = VTSCargoDeicingJobCalc.loadFactorPctCargoDeicingJobTow((double) units * 3.91 + 2.7, (double) units * 3.21 + 15.5);
        score += (long) loadFactorPctCargoDeicingJobTowRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoDeicingJobFareRes = VTSCargoDeicingJobSchedule.nextRunCargoDeicingJobFare(units * 9L + 23L);
        score += nextRunCargoDeicingJobFareRes;
        String digestCargoDeicingJobCargoRes = VTSCargoDeicingJobMapper.digestCargoDeicingJobCargo(units * 3L + 7L, units * 4L + 32L);
        notes = notes + ("," + digestCargoDeicingJobCargoRes);
        String reactCargoDeicingJobPalletRes = VTSCargoDeicingJobHandler.reactCargoDeicingJobPallet("unknown", 674L);
        notes = notes + (";" + reactCargoDeicingJobPalletRes);
        double delayCompensationCargoDeicingJobDispatchRes = VTSCargoDeicingJobCalc.delayCompensationCargoDeicingJobDispatch((double) units * 2.27 + 13.3, (double) units * 3.44 + 22.7, (double) units * 3.0 + 15.0, (double) units * 2.1 + 17.1, (double) units * 0.84 + 26.6);
        score += (long) delayCompensationCargoDeicingJobDispatchRes;
        List<Long> chunkByLoadCargoDeicingJobRampRes = VTSCargoDeicingJobJob.chunkByLoadCargoDeicingJobRamp(new ArrayList<>(List.of(units * 8L + 31L, units * 5L + 34L, units * 9L + 16L)), units * 6L + 34L);
        score += chunkByLoadCargoDeicingJobRampRes.size();
        String trailCargoDeicingJobSectorRes = VTSCargoDeicingJobAuditHook.trailCargoDeicingJobSector("desk", "ops", 232L, 998L);
        notes = notes + (";" + trailCargoDeicingJobSectorRes);
        long grantCargoDeicingJobWithinRes = VTSCargoDeicingJob.grantCargoDeicingJobWithin(517L, 2777L, 1536L);
        score += grantCargoDeicingJobWithinRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoDeicingJobDeiceRes = VTSCargoDeicingJobJob.spreadOfCargoDeicingJobDeice(new ArrayList<>(List.of(units * 2L + 8L, units * 6L + 28L, units * 9L + 11L)));
        score += spreadOfCargoDeicingJobDeiceRes;
        List<Long> tallyBandsCargoDeicingJobHangarRes = VTSCargoDeicingJobJob.tallyBandsCargoDeicingJobHangar(new ArrayList<>(List.of(units * 3L + 35L, units * 1L + 15L, units * 2L + 2L, units * 1L + 5L, units * 6L + 2L)));
        score += tallyBandsCargoDeicingJobHangarRes.size();
        long envelopeSumCargoDeicingJobSlottingRes = VTSCargoDeicingJobAdapter.envelopeSumCargoDeicingJobSlotting(new ArrayList<>(List.of(units * 5L + 11L, units * 7L + 29L, units * 8L + 35L, units * 6L + 18L)));
        score += envelopeSumCargoDeicingJobSlottingRes;
        long reconcileCargoDeicingJobRes = VTSCargoDeicingJob.reconcileCargoDeicingJob(new ArrayList<>(List.of(10L, 61L, 41L)), new ArrayList<>(List.of(61L, 69L, 48L, 71L)), 2905L);
        score += reconcileCargoDeicingJobRes;
        long missedRunsCargoDeicingJobCrewRes = VTSCargoDeicingJobSchedule.missedRunsCargoDeicingJobCrew(2811L, 1738L);
        score += missedRunsCargoDeicingJobCrewRes;
        String absorbCargoDeicingJobFareRes = VTSCargoDeicingJobHandler.absorbCargoDeicingJobFare("dispatch", 2816L);
        notes = notes + ("," + absorbCargoDeicingJobFareRes);
        long reactCargoDeicingJobManifestWeightRes = VTSCargoDeicingJobHandler.reactCargoDeicingJobManifestWeight("unknown", units * 4L + 22L, units * 1L + 17L);
        score += reactCargoDeicingJobManifestWeightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCargoDeicingJobPushbackOkRes = VTSCargoDeicingJobValidator.vetCargoDeicingJobPushbackOk(2916L, 1879L);
        if (vetCargoDeicingJobPushbackOkRes) score += 5L;
        String decideCargoDeicingJobDispatchScoreRes = VTSCargoDeicingJobPolicy.decideCargoDeicingJobDispatchScore(2129L, 2485L, 1427L);
        notes = notes + (";" + decideCargoDeicingJobDispatchScoreRes);
        double crewDutyHoursCargoDeicingJobLoungeRes = VTSCargoDeicingJobCalc.crewDutyHoursCargoDeicingJobLounge((double) units * 2.31 + 9.0, (double) units * 2.33 + 11.1, (double) units * 1.8 + 1.6);
        score += (long) crewDutyHoursCargoDeicingJobLoungeRes;
        long runningBalanceCargoDeicingJobPalletRes = VTSCargoDeicingJobJob.runningBalanceCargoDeicingJobPallet(new ArrayList<>(List.of(units * 9L + 15L, units * 8L + 19L, units * 1L + 5L)), units * 2L + 29L);
        score += runningBalanceCargoDeicingJobPalletRes;
        long quoteCargoDeicingJobBlockFactorRes = VTSCargoDeicingJob.quoteCargoDeicingJobBlockFactor(671L);
        score += quoteCargoDeicingJobBlockFactorRes;
        long delayCargoDeicingJobRetryRes = VTSCargoDeicingJob.delayCargoDeicingJobRetry(2368L, 474L, 2950L);
        score += delayCargoDeicingJobRetryRes;
        List<Long> chunkByLoadCargoDeicingJobDispatchRes = VTSCargoDeicingJobJob.chunkByLoadCargoDeicingJobDispatch(new ArrayList<>(List.of(units * 9L + 11L, units * 4L + 39L, units * 1L + 39L, units * 8L + 9L, units * 3L + 5L)), units * 4L + 17L);
        score += chunkByLoadCargoDeicingJobDispatchRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoDeicingJobRerouteRes = VTSCargoDeicingJobJob.runningBalanceCargoDeicingJobReroute(new ArrayList<>(List.of(75L, 3L, 10L, 84L)), 2660L);
        score += runningBalanceCargoDeicingJobRerouteRes;
        long luhnCargoDeicingJobReferenceRes = VTSCargoDeicingJob.luhnCargoDeicingJobReference(2751L);
        score += luhnCargoDeicingJobReferenceRes;
        double yieldPerMileCargoDeicingJobGateRes = VTSCargoDeicingJobCalc.yieldPerMileCargoDeicingJobGate((double) units * 1.5 + 27.8, (double) units * 0.98 + 23.2);
        score += (long) yieldPerMileCargoDeicingJobGateRes;
        String summaryCargoDeicingJobManifestRes = VTSCargoDeicingJobMapper.summaryCargoDeicingJobManifest(units * 7L + 23L, units * 2L + 26L);
        notes = notes + (";" + summaryCargoDeicingJobManifestRes);
        List<Long> apportionCargoDeicingJobLinesRes = VTSCargoDeicingJob.apportionCargoDeicingJobLines(632L, new ArrayList<>(List.of(18L, 28L, 31L, 14L)));
        score += apportionCargoDeicingJobLinesRes.size();
        String encodeCargoDeicingJobFuelRes = VTSCargoDeicingJobAdapter.encodeCargoDeicingJobFuel(316L);
        notes = notes + ("/" + encodeCargoDeicingJobFuelRes);
        String windowNowCargoDeicingJobDispatchRes = VTSCargoDeicingJobSchedule.windowNowCargoDeicingJobDispatch(2440L, 1543L);
        notes = notes + ("," + windowNowCargoDeicingJobDispatchRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoDeicingJob review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoDeicingJobAgingRes = VTSCargoDeicingJob.weighCargoDeicingJobAging(333L, 1264L);
        score += weighCargoDeicingJobAgingRes;
        double bagExcessFeeCargoDeicingJobPalletRes = VTSCargoDeicingJobCalc.bagExcessFeeCargoDeicingJobPallet((double) units * 3.64 + 12.1, (double) units * 3.01 + 8.0, (double) units * 2.44 + 2.3, (double) units * 2.33 + 29.2);
        score += (long) bagExcessFeeCargoDeicingJobPalletRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoDeicingJob(String caseId, long units) {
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
