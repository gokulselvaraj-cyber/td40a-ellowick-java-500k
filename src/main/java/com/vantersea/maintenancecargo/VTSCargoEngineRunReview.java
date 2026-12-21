package com.vantersea.maintenancecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoEngineRun: runs every rule and layer of the entity in steps. */
public final class VTSCargoEngineRunReview {
    private VTSCargoEngineRunReview() {}

    // CargoEngineRun review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoEngineRunKioskRes = VTSCargoEngineRunPolicy.judgeCargoEngineRunKiosk(units * 7L + 22L, units * 1L + 21L, units * 7L + 9L);
        notes = notes + (";" + judgeCargoEngineRunKioskRes);
        String checkCargoEngineRunTowVerdictRes = VTSCargoEngineRunValidator.checkCargoEngineRunTowVerdict((double) units * 0.74 + 6.2, (double) units * 1.09 + 23.6);
        notes = notes + ("," + checkCargoEngineRunTowVerdictRes);
        long decodeCargoEngineRunMealRes = VTSCargoEngineRunAdapter.decodeCargoEngineRunMeal("CREW");
        score += decodeCargoEngineRunMealRes;
        String checkpointCargoEngineRunFareRes = VTSCargoEngineRunAuditHook.checkpointCargoEngineRunFare("desk", 828L);
        notes = notes + ("," + checkpointCargoEngineRunFareRes);
        long reactCargoEngineRunGateWeightRes = VTSCargoEngineRunHandler.reactCargoEngineRunGateWeight("release", 1731L, 214L);
        score += reactCargoEngineRunGateWeightRes;
        long trendCargoEngineRunOutlookRes = VTSCargoEngineRun.trendCargoEngineRunOutlook(new ArrayList<>(List.of(51L, 5L, 15L, 16L, 10L)), 2767L);
        score += trendCargoEngineRunOutlookRes;
        String gradeCargoEngineRunDispatchTreeRes = VTSCargoEngineRunPolicy.gradeCargoEngineRunDispatchTree(units * 7L + 9L, units * 6L + 1L, units * 9L + 27L);
        notes = notes + ("," + gradeCargoEngineRunDispatchTreeRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoEngineRunBagRes = VTSCargoEngineRunAuditHook.stampCargoEngineRunBag(caseId + "-d", caseId + "-c", units * 3L + 25L, units * 4L + 12L);
        notes = notes + ("," + stampCargoEngineRunBagRes);
        String snapshotCargoEngineRunDeiceRes = VTSCargoEngineRunMapper.snapshotCargoEngineRunDeice((double) units * 3.4 + 17.0, (double) units * 1.2 + 14.8);
        notes = notes + ("/" + snapshotCargoEngineRunDeiceRes);
        double delayCompensationCargoEngineRunManifestRes = VTSCargoEngineRunCalc.delayCompensationCargoEngineRunManifest((double) units * 1.74 + 8.6, (double) units * 2.93 + 22.1, (double) units * 2.12 + 16.5, (double) units * 1.54 + 17.7, (double) units * 1.03 + 26.6);
        score += (long) delayCompensationCargoEngineRunManifestRes;
        String wrapCargoEngineRunBlockRes = VTSCargoEngineRunAdapter.wrapCargoEngineRunBlock("??", units * 6L + 40L);
        notes = notes + ("|" + wrapCargoEngineRunBlockRes);
        long spreadOfCargoEngineRunHoldRes = VTSCargoEngineRunJob.spreadOfCargoEngineRunHold(new ArrayList<>(List.of(units * 7L + 7L, units * 8L + 40L, units * 1L + 21L, units * 4L + 17L, units * 7L + 18L)));
        score += spreadOfCargoEngineRunHoldRes;
        double delayCompensationCargoEngineRunCargoRes = VTSCargoEngineRunCalc.delayCompensationCargoEngineRunCargo((double) units * 0.77 + 5.0, (double) units * 3.93 + 7.9, (double) units * 1.11 + 20.1, (double) units * 2.35 + 18.3, (double) units * 2.97 + 21.8);
        score += (long) delayCompensationCargoEngineRunCargoRes;
        boolean isDueCargoEngineRunRampRes = VTSCargoEngineRunSchedule.isDueCargoEngineRunRamp(units * 8L + 35L, units * 6L + 17L, units * 8L + 26L);
        if (isDueCargoEngineRunRampRes) score += 4L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoEngineRunMealRes = VTSCargoEngineRunMapper.digestCargoEngineRunMeal((double) units * 2.83 + 6.8, (double) units * 3.06 + 1.4);
        notes = notes + (";" + digestCargoEngineRunMealRes);
        String stampCargoEngineRunFareRes = VTSCargoEngineRunAuditHook.stampCargoEngineRunFare("ops", "ops", 29L, 1312L);
        notes = notes + (";" + stampCargoEngineRunFareRes);
        long nearestCargoEngineRunPointRes = VTSCargoEngineRun.nearestCargoEngineRunPoint(1487L, new ArrayList<>(List.of(89L, 4L, 67L, 17L, 48L)));
        score += nearestCargoEngineRunPointRes;
        long staggerCargoEngineRunRes = VTSCargoEngineRun.staggerCargoEngineRun(units * 5L + 33L, units * 5L + 10L, units * 9L + 6L);
        score += staggerCargoEngineRunRes;
        long envelopeSumCargoEngineRunFuelRes = VTSCargoEngineRunAdapter.envelopeSumCargoEngineRunFuel(new ArrayList<>(List.of(units * 8L + 36L, units * 1L + 34L, units * 9L + 5L, units * 2L + 11L, units * 2L + 14L)));
        score += envelopeSumCargoEngineRunFuelRes;
        boolean reactCargoEngineRunBoardingAcceptsRes = VTSCargoEngineRunHandler.reactCargoEngineRunBoardingAccepts("radar", 2703L, 1724L);
        if (reactCargoEngineRunBoardingAcceptsRes) score += 6L;
        String respondCargoEngineRunTailStrictRes = VTSCargoEngineRunHandler.respondCargoEngineRunTailStrict("run", 2030L, 36L);
        notes = notes + ("|" + respondCargoEngineRunTailStrictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoEngineRunSlotAmountRes = VTSCargoEngineRunHandler.receiveCargoEngineRunSlotAmount("slotting", units * 1L + 11L, units * 4L + 6L);
        score += receiveCargoEngineRunSlotAmountRes;
        double crewDutyHoursCargoEngineRunPalletRes = VTSCargoEngineRunCalc.crewDutyHoursCargoEngineRunPallet((double) units * 0.72 + 19.0, (double) units * 3.19 + 4.8, (double) units * 1.64 + 28.9);
        score += (long) crewDutyHoursCargoEngineRunPalletRes;
        String windowNowCargoEngineRunConnectRes = VTSCargoEngineRunSchedule.windowNowCargoEngineRunConnect(130L, 2467L);
        notes = notes + ("/" + windowNowCargoEngineRunConnectRes);
        long bandIndexCargoEngineRunRes = VTSCargoEngineRun.bandIndexCargoEngineRun(units * 2L + 23L, new ArrayList<>(List.of(units * 9L + 5L, units * 7L + 17L, units * 5L + 4L)));
        score += bandIndexCargoEngineRunRes;
        String gradeCargoEngineRunPushbackLadderRes = VTSCargoEngineRunPolicy.gradeCargoEngineRunPushbackLadder(817L, 1712L);
        notes = notes + (";" + gradeCargoEngineRunPushbackLadderRes);
        long countSwitchesCargoEngineRunRes = VTSCargoEngineRun.countSwitchesCargoEngineRun(new ArrayList<>(List.of(units * 6L + 20L, units * 3L + 30L, units * 3L + 11L, units * 6L + 31L)));
        score += countSwitchesCargoEngineRunRes;
        long absorbCargoEngineRunCabinAmountRes = VTSCargoEngineRunHandler.absorbCargoEngineRunCabinAmount("unknown", 271L, 692L);
        score += absorbCargoEngineRunCabinAmountRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoEngineRunDeiceRes = VTSCargoEngineRunJob.spreadOfCargoEngineRunDeice(new ArrayList<>(List.of(units * 8L + 23L, units * 4L + 34L, units * 8L + 8L, units * 3L + 32L, units * 7L + 25L)));
        score += spreadOfCargoEngineRunDeiceRes;
        long nextRunCargoEngineRunDispatchRes = VTSCargoEngineRunSchedule.nextRunCargoEngineRunDispatch(870L);
        score += nextRunCargoEngineRunDispatchRes;
        List<Long> allocateCargoEngineRunRes = VTSCargoEngineRun.allocateCargoEngineRun(417L, new ArrayList<>(List.of(17L, 78L, 48L)));
        score += allocateCargoEngineRunRes.size();
        double bagExcessFeeCargoEngineRunStandRes = VTSCargoEngineRunCalc.bagExcessFeeCargoEngineRunStand((double) units * 1.08 + 16.8, (double) units * 1.44 + 11.7, (double) units * 1.42 + 29.0, (double) units * 3.91 + 29.3);
        score += (long) bagExcessFeeCargoEngineRunStandRes;
        String checkpointCargoEngineRunSlottingRes = VTSCargoEngineRunAuditHook.checkpointCargoEngineRunSlotting("desk", 252L);
        notes = notes + ("," + checkpointCargoEngineRunSlottingRes);
        long spreadOfCargoEngineRunPalletRes = VTSCargoEngineRunJob.spreadOfCargoEngineRunPallet(new ArrayList<>(List.of(units * 3L + 8L, units * 9L + 13L, units * 4L + 28L, units * 6L + 40L, units * 4L + 36L)));
        score += spreadOfCargoEngineRunPalletRes;
        long netDifferenceCargoEngineRunRes = VTSCargoEngineRun.netDifferenceCargoEngineRun(new ArrayList<>(List.of(units * 5L + 34L, units * 9L + 37L, units * 6L + 8L, units * 1L + 35L, units * 4L + 11L)), new ArrayList<>(List.of(units * 8L + 8L, units * 1L + 5L, units * 7L + 12L, units * 1L + 23L, units * 3L + 9L)), units * 7L + 29L);
        score += netDifferenceCargoEngineRunRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCargoEngineRunPaxOkRes = VTSCargoEngineRunValidator.screenCargoEngineRunPaxOk((double) units * 2.23 + 19.2, (double) units * 2.75 + 10.8);
        if (screenCargoEngineRunPaxOkRes) score += 1L;
        double loadFactorPctCargoEngineRunCrewRes = VTSCargoEngineRunCalc.loadFactorPctCargoEngineRunCrew((double) units * 3.44 + 22.7, (double) units * 1.93 + 22.3);
        score += (long) loadFactorPctCargoEngineRunCrewRes;
        boolean vetCargoEngineRunWeatherOkRes = VTSCargoEngineRunValidator.vetCargoEngineRunWeatherOk((double) units * 3.8 + 13.0, (double) units * 1.1 + 27.5);
        if (vetCargoEngineRunWeatherOkRes) score += 2L;
        String encodeCargoEngineRunDeiceRes = VTSCargoEngineRunAdapter.encodeCargoEngineRunDeice(units * 3L + 13L);
        notes = notes + ("," + encodeCargoEngineRunDeiceRes);
        long rankCargoEngineRunRes = VTSCargoEngineRun.rankCargoEngineRun(units * 2L + 18L, units * 9L + 3L, units * 3L + 3L, (units % 2L) == 0L);
        score += rankCargoEngineRunRes;
        double turnBufferMinCargoEngineRunUpliftRes = VTSCargoEngineRunCalc.turnBufferMinCargoEngineRunUplift((double) units * 3.79 + 16.7, (double) units * 0.67 + 6.0, (double) units * 0.87 + 2.7, (double) units * 0.98 + 15.5);
        score += (long) turnBufferMinCargoEngineRunUpliftRes;
        String summaryCargoEngineRunCrewRes = VTSCargoEngineRunMapper.summaryCargoEngineRunCrew((double) units * 3.54 + 9.8, (double) units * 2.31 + 12.3);
        notes = notes + (";" + summaryCargoEngineRunCrewRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoEngineRunSlottingLadderRes = VTSCargoEngineRunPolicy.rateCargoEngineRunSlottingLadder(1798L, 362L);
        notes = notes + ("," + rateCargoEngineRunSlottingLadderRes);
        String settledStateCargoEngineRunRes = VTSCargoEngineRun.settledStateCargoEngineRun(new ArrayList<>(List.of(50L, 63L, 85L)));
        notes = notes + (";" + settledStateCargoEngineRunRes);
        boolean checkCargoEngineRunLoadRes = VTSCargoEngineRunValidator.checkCargoEngineRunLoad(116.0, 64.7);
        if (checkCargoEngineRunLoadRes) score += 4L;
        long longestStreakCargoEngineRunTurnRes = VTSCargoEngineRunJob.longestStreakCargoEngineRunTurn(new ArrayList<>(List.of(units * 4L + 12L, units * 7L + 30L, units * 7L + 13L)), units * 2L + 25L);
        score += longestStreakCargoEngineRunTurnRes;
        long checkCargoEngineRunDeiceErrorsRes = VTSCargoEngineRunValidator.checkCargoEngineRunDeiceErrors(19.2, 2888L);
        score += checkCargoEngineRunDeiceErrorsRes;
        double crewDutyHoursCargoEngineRunMealRes = VTSCargoEngineRunCalc.crewDutyHoursCargoEngineRunMeal((double) units * 3.42 + 22.1, (double) units * 2.51 + 20.0, (double) units * 1.02 + 26.1);
        score += (long) crewDutyHoursCargoEngineRunMealRes;
        String hysteresisCargoEngineRunRes = VTSCargoEngineRun.hysteresisCargoEngineRun(2821L, "ops");
        notes = notes + ("|" + hysteresisCargoEngineRunRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedCargoEngineRunRes = VTSCargoEngineRun.stepsPassedCargoEngineRun(units * 5L + 6L, new ArrayList<>(List.of(units * 2L + 8L, units * 5L + 17L, units * 6L + 36L)));
        score += stepsPassedCargoEngineRunRes;
        long averageCargoEngineRunWeightedRes = VTSCargoEngineRun.averageCargoEngineRunWeighted(new ArrayList<>(List.of(81L, 85L, 31L, 25L, 66L)), new ArrayList<>(List.of(27L, 67L, 7L, 44L, 38L)));
        score += averageCargoEngineRunWeightedRes;
        boolean reactCargoEngineRunBeltAcceptsRes = VTSCargoEngineRunHandler.reactCargoEngineRunBeltAccepts("radar", 1097L, 1578L);
        if (reactCargoEngineRunBeltAcceptsRes) score += 9L;
        String judgeCargoEngineRunBeltRes = VTSCargoEngineRunPolicy.judgeCargoEngineRunBelt(units * 9L + 8L, units * 9L + 20L, units * 5L + 1L);
        notes = notes + (";" + judgeCargoEngineRunBeltRes);
        boolean canProcessCargoEngineRunRes = VTSCargoEngineRun.canProcessCargoEngineRun(units * 8L + 38L, units * 1L + 15L, units * 6L + 40L);
        if (canProcessCargoEngineRunRes) score += 2L;
        boolean inspectCargoEngineRunBagOkRes = VTSCargoEngineRunValidator.inspectCargoEngineRunBagOk((double) units * 2.35 + 18.0, (double) units * 3.68 + 4.4);
        if (inspectCargoEngineRunBagOkRes) score += 3L;
        String judgeCargoEngineRunLoadScoreRes = VTSCargoEngineRunPolicy.judgeCargoEngineRunLoadScore(units * 4L + 24L, units * 9L + 31L, units * 3L + 18L);
        notes = notes + ("|" + judgeCargoEngineRunLoadScoreRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoEngineRunTowRes = VTSCargoEngineRunAdapter.wrapCargoEngineRunTow("KIOSK", 2053L);
        notes = notes + ("|" + wrapCargoEngineRunTowRes);
        long parityCargoEngineRunRes = VTSCargoEngineRun.parityCargoEngineRun(1734L);
        score += parityCargoEngineRunRes;
        String viewCargoEngineRunCabinRes = VTSCargoEngineRunMapper.viewCargoEngineRunCabin((double) units * 2.24 + 23.9, (double) units * 1.86 + 26.5);
        notes = notes + ("/" + viewCargoEngineRunCabinRes);
        String auditCargoEngineRunRes = VTSCargoEngineRun.auditCargoEngineRun("ops", "ops", 2342L, 1578L);
        notes = notes + ("," + auditCargoEngineRunRes);
        String encodeCargoEngineRunRerouteRes = VTSCargoEngineRunAdapter.encodeCargoEngineRunReroute(units * 7L + 19L);
        notes = notes + ("," + encodeCargoEngineRunRerouteRes);
        boolean validateCargoEngineRunCargoOkRes = VTSCargoEngineRunValidator.validateCargoEngineRunCargoOk((double) units * 3.76 + 17.2, (double) units * 3.41 + 13.4);
        if (validateCargoEngineRunCargoOkRes) score += 5L;
        String digestCargoEngineRunPalletRes = VTSCargoEngineRunMapper.digestCargoEngineRunPallet((double) units * 2.58 + 2.7, (double) units * 3.75 + 2.1);
        notes = notes + ("," + digestCargoEngineRunPalletRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoEngineRunCargoRes = VTSCargoEngineRunSchedule.windowNowCargoEngineRunCargo(1899L, 31L);
        notes = notes + (";" + windowNowCargoEngineRunCargoRes);
        long longestStreakCargoEngineRunRerouteRes = VTSCargoEngineRunJob.longestStreakCargoEngineRunReroute(new ArrayList<>(List.of(units * 9L + 16L, units * 6L + 22L, units * 3L + 15L, units * 7L + 39L, units * 8L + 11L)), units * 8L + 1L);
        score += longestStreakCargoEngineRunRerouteRes;
        long envelopeSumCargoEngineRunBoardingRes = VTSCargoEngineRunAdapter.envelopeSumCargoEngineRunBoarding(new ArrayList<>(List.of(units * 4L + 5L, units * 7L + 34L, units * 7L + 5L)));
        score += envelopeSumCargoEngineRunBoardingRes;
        long modularCargoEngineRunKeyRes = VTSCargoEngineRun.modularCargoEngineRunKey(2551L);
        score += modularCargoEngineRunKeyRes;
        String windowNowCargoEngineRunCargoRerouteRes = VTSCargoEngineRunSchedule.windowNowCargoEngineRunCargoReroute(2442L, 2559L);
        notes = notes + ("/" + windowNowCargoEngineRunCargoRerouteRes);
        long reactCargoEngineRunConnectWeightRes = VTSCargoEngineRunHandler.reactCargoEngineRunConnectWeight("unknown", 1756L, 2454L);
        score += reactCargoEngineRunConnectWeightRes;
        String severityCargoEngineRunBoardingRes = VTSCargoEngineRunAuditHook.severityCargoEngineRunBoarding("desk", 1220L, 2665L);
        notes = notes + (";" + severityCargoEngineRunBoardingRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageCargoEngineRunRes = VTSCargoEngineRun.cappedAverageCargoEngineRun(new ArrayList<>(List.of(73L, 31L, 7L, 48L, 29L)), new ArrayList<>(List.of(23L, 51L, 75L)));
        score += cappedAverageCargoEngineRunRes;
        long excessCargoEngineRunRadarRes = VTSCargoEngineRunJob.excessCargoEngineRunRadar(new ArrayList<>(List.of(units * 3L + 15L, units * 9L + 23L, units * 2L + 35L, units * 4L + 28L, units * 7L + 6L)), units * 9L + 10L);
        score += excessCargoEngineRunRadarRes;
        long splitCargoEngineRunCreditRes = VTSCargoEngineRun.splitCargoEngineRunCredit(2969L, 1630L, 1556L);
        score += splitCargoEngineRunCreditRes;
        long batchCountCargoEngineRunKioskRes = VTSCargoEngineRunJob.batchCountCargoEngineRunKiosk(new ArrayList<>(List.of(16L, 25L, 70L)), 2171L);
        score += batchCountCargoEngineRunKioskRes;
        long priceCargoEngineRunBagWeightRes = VTSCargoEngineRun.priceCargoEngineRunBagWeight(units * 9L + 27L);
        score += priceCargoEngineRunBagWeightRes;
        String wrapCargoEngineRunCrewRes = VTSCargoEngineRunAdapter.wrapCargoEngineRunCrew("DISPATCH", 428L);
        notes = notes + ("|" + wrapCargoEngineRunCrewRes);
        long spreadOfCargoEngineRunSectorRes = VTSCargoEngineRunJob.spreadOfCargoEngineRunSector(new ArrayList<>(List.of(units * 9L + 17L, units * 9L + 28L, units * 9L + 5L, units * 3L + 5L, units * 9L + 7L)));
        score += spreadOfCargoEngineRunSectorRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoEngineRunGalleyLadderRes = VTSCargoEngineRunPolicy.rateCargoEngineRunGalleyLadder(2825L, 2130L);
        notes = notes + ("/" + rateCargoEngineRunGalleyLadderRes);
        List<Long> chunkByLoadCargoEngineRunFuelRes = VTSCargoEngineRunJob.chunkByLoadCargoEngineRunFuel(new ArrayList<>(List.of(units * 1L + 23L, units * 5L + 2L, units * 5L + 13L)), units * 5L + 27L);
        score += chunkByLoadCargoEngineRunFuelRes.size();
        String gradeCargoEngineRunBagLadderRes = VTSCargoEngineRunPolicy.gradeCargoEngineRunBagLadder(2222L, 1271L);
        notes = notes + ("," + gradeCargoEngineRunBagLadderRes);
        long tallyCargoEngineRunBoardingRatioRes = VTSCargoEngineRun.tallyCargoEngineRunBoardingRatio(units * 5L + 28L);
        score += tallyCargoEngineRunBoardingRatioRes;
        long scoreCargoEngineRunRes = VTSCargoEngineRun.scoreCargoEngineRun(units * 6L + 12L, units * 3L + 15L, units * 4L + 10L, (units % 2L) == 1L);
        score += scoreCargoEngineRunRes;
        long dominantCargoEngineRunLineRes = VTSCargoEngineRun.dominantCargoEngineRunLine(new ArrayList<>(List.of(units * 8L + 23L, units * 9L + 17L, units * 8L + 36L, units * 7L + 12L)), new ArrayList<>(List.of(units * 3L + 15L, units * 2L + 12L, units * 3L + 33L, units * 6L + 19L)));
        score += dominantCargoEngineRunLineRes;
        long envelopeSumCargoEngineRunMealRes = VTSCargoEngineRunAdapter.envelopeSumCargoEngineRunMeal(new ArrayList<>(List.of(units * 8L + 33L, units * 9L + 4L, units * 1L + 21L)));
        score += envelopeSumCargoEngineRunMealRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoEngineRunDispatchRes = VTSCargoEngineRunAdapter.negotiateCargoEngineRunDispatch(1285L, "BELT");
        notes = notes + ("|" + negotiateCargoEngineRunDispatchRes);
        String trailCargoEngineRunHoldRes = VTSCargoEngineRunAuditHook.trailCargoEngineRunHold("batch", "ops", 2250L, 1570L);
        notes = notes + ("/" + trailCargoEngineRunHoldRes);
        String checkCargoEngineRunCabinVerdictRes = VTSCargoEngineRunValidator.checkCargoEngineRunCabinVerdict((double) units * 3.45 + 23.3, (double) units * 2.9 + 24.5);
        notes = notes + (";" + checkCargoEngineRunCabinVerdictRes);
        long missedRunsCargoEngineRunBlockRes = VTSCargoEngineRunSchedule.missedRunsCargoEngineRunBlock(units * 9L + 26L, units * 7L + 22L);
        score += missedRunsCargoEngineRunBlockRes;
        String summaryCargoEngineRunDispatchRes = VTSCargoEngineRunMapper.summaryCargoEngineRunDispatch((double) units * 2.75 + 1.8, (double) units * 3.92 + 13.7);
        notes = notes + ("|" + summaryCargoEngineRunDispatchRes);
        double turnBufferMinCargoEngineRunKioskRes = VTSCargoEngineRunCalc.turnBufferMinCargoEngineRunKiosk((double) units * 1.36 + 7.7, (double) units * 2.98 + 17.0, (double) units * 0.75 + 7.7, (double) units * 3.3 + 11.6);
        score += (long) turnBufferMinCargoEngineRunKioskRes;
        double crewDutyHoursCargoEngineRunKioskRes = VTSCargoEngineRunCalc.crewDutyHoursCargoEngineRunKiosk((double) units * 2.14 + 8.0, (double) units * 0.66 + 7.2, (double) units * 1.5 + 14.6);
        score += (long) crewDutyHoursCargoEngineRunKioskRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoEngineRunPaxRes = VTSCargoEngineRunMapper.exportCargoEngineRunPax((double) units * 0.58 + 28.6, (double) units * 3.9 + 20.6);
        notes = notes + ("," + exportCargoEngineRunPaxRes);
        boolean isDueCargoEngineRunCrewRes = VTSCargoEngineRunSchedule.isDueCargoEngineRunCrew(1389L, 303L, 495L);
        if (isDueCargoEngineRunCrewRes) score += 7L;
        long receiveCargoEngineRunSlotWeightRes = VTSCargoEngineRunHandler.receiveCargoEngineRunSlotWeight("cargo", units * 5L + 39L, units * 2L + 35L);
        score += receiveCargoEngineRunSlotWeightRes;
        long validateCargoEngineRunMileageErrorsRes = VTSCargoEngineRunValidator.validateCargoEngineRunMileageErrors((double) units * 3.12 + 6.5, (double) units * 3.9 + 2.3);
        score += validateCargoEngineRunMileageErrorsRes;
        String slotForCargoEngineRunRes = VTSCargoEngineRun.slotForCargoEngineRun(1270L, 2L);
        notes = notes + (";" + slotForCargoEngineRunRes);
        long overflowCostCargoEngineRunRes = VTSCargoEngineRun.overflowCostCargoEngineRun(1041L, 2173L);
        score += overflowCostCargoEngineRunRes;
        String decideCargoEngineRunBeltScoreRes = VTSCargoEngineRunPolicy.decideCargoEngineRunBeltScore(units * 2L + 21L, units * 6L + 33L, units * 7L + 14L);
        notes = notes + (";" + decideCargoEngineRunBeltScoreRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbCargoEngineRunUpgradeAcceptsRes = VTSCargoEngineRunHandler.absorbCargoEngineRunUpgradeAccepts("galley", 1896L, 2852L);
        if (absorbCargoEngineRunUpgradeAcceptsRes) score += 5L;
        String encodeCargoEngineRunBlockRes = VTSCargoEngineRunAdapter.encodeCargoEngineRunBlock(units * 3L + 15L);
        notes = notes + ("|" + encodeCargoEngineRunBlockRes);
        String classifyCargoEngineRunRadarLadderRes = VTSCargoEngineRunPolicy.classifyCargoEngineRunRadarLadder(units * 7L + 38L, units * 4L + 10L);
        notes = notes + ("|" + classifyCargoEngineRunRadarLadderRes);
        long nextOpenDayCargoEngineRunHoldRes = VTSCargoEngineRunSchedule.nextOpenDayCargoEngineRunHold(units * 8L + 35L, new ArrayList<>(List.of(units * 5L + 7L, units * 3L + 5L, units * 7L + 36L)));
        score += nextOpenDayCargoEngineRunHoldRes;
        long interpolateCargoEngineRunRes = VTSCargoEngineRun.interpolateCargoEngineRun(2298L);
        score += interpolateCargoEngineRunRes;
        double tripFuelKgCargoEngineRunTurnRes = VTSCargoEngineRunCalc.tripFuelKgCargoEngineRunTurn((double) units * 2.31 + 5.9, (double) units * 1.09 + 1.9, (double) units * 3.3 + 1.9, (double) units * 3.9 + 8.7);
        score += (long) tripFuelKgCargoEngineRunTurnRes;
        long nextOpenDayCargoEngineRunBoardingRes = VTSCargoEngineRunSchedule.nextOpenDayCargoEngineRunBoarding(units * 3L + 32L, new ArrayList<>(List.of(units * 5L + 10L, units * 5L + 15L, units * 2L + 31L, units * 2L + 12L)));
        score += nextOpenDayCargoEngineRunBoardingRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoEngineRunTaxiRes = VTSCargoEngineRunMapper.summaryCargoEngineRunTaxi((double) units * 0.57 + 10.7, (double) units * 3.31 + 5.3);
        notes = notes + ("|" + summaryCargoEngineRunTaxiRes);
        long checkCargoEngineRunSectorMaskRes = VTSCargoEngineRunValidator.checkCargoEngineRunSectorMask((double) units * 3.86 + 22.7, units * 4L + 14L);
        score += checkCargoEngineRunSectorMaskRes;
        boolean respondCargoEngineRunBeltAcceptsRes = VTSCargoEngineRunHandler.respondCargoEngineRunBeltAccepts("run", 2880L, 1844L);
        if (respondCargoEngineRunBeltAcceptsRes) score += 1L;
        String viewCargoEngineRunUpliftRes = VTSCargoEngineRunMapper.viewCargoEngineRunUplift((double) units * 2.41 + 4.6, (double) units * 2.84 + 15.1);
        notes = notes + ("," + viewCargoEngineRunUpliftRes);
        long windowCargoEngineRunMeanRes = VTSCargoEngineRun.windowCargoEngineRunMean(new ArrayList<>(List.of(units * 3L + 14L, units * 9L + 40L, units * 7L + 37L, units * 9L + 17L)), units * 1L + 12L);
        score += windowCargoEngineRunMeanRes;
        boolean validateCargoEngineRunSlottingOkRes = VTSCargoEngineRunValidator.validateCargoEngineRunSlottingOk((double) units * 0.71 + 5.8, units * 5L + 8L);
        if (validateCargoEngineRunSlottingOkRes) score += 7L;
        long bestOfferCargoEngineRunRes = VTSCargoEngineRun.bestOfferCargoEngineRun(2021L, 428L, true);
        score += bestOfferCargoEngineRunRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoEngineRunDispatchRes = VTSCargoEngineRunCalc.turnBufferMinCargoEngineRunDispatch((double) units * 3.65 + 5.0, (double) units * 0.9 + 29.2, (double) units * 2.15 + 2.8, (double) units * 1.42 + 14.1);
        score += (long) turnBufferMinCargoEngineRunDispatchRes;
        long longestStreakCargoEngineRunBoardingRes = VTSCargoEngineRunJob.longestStreakCargoEngineRunBoarding(new ArrayList<>(List.of(units * 3L + 11L, units * 4L + 21L, units * 3L + 35L, units * 5L + 26L, units * 6L + 30L)), units * 4L + 38L);
        score += longestStreakCargoEngineRunBoardingRes;
        String gradeCargoEngineRunApronRes = VTSCargoEngineRunPolicy.gradeCargoEngineRunApron(units * 6L + 18L, units * 8L + 34L, units * 1L + 12L);
        notes = notes + ("/" + gradeCargoEngineRunApronRes);
        String stateOfServiceCargoEngineRunRes = VTSCargoEngineRun.stateOfServiceCargoEngineRun(1743L, 498L);
        notes = notes + ("|" + stateOfServiceCargoEngineRunRes);
        long inspectCargoEngineRunApronErrorsRes = VTSCargoEngineRunValidator.inspectCargoEngineRunApronErrors((double) units * 2.18 + 6.3, (double) units * 3.93 + 9.8);
        score += inspectCargoEngineRunApronErrorsRes;
        long runningBalanceCargoEngineRunDeiceRes = VTSCargoEngineRunJob.runningBalanceCargoEngineRunDeice(new ArrayList<>(List.of(16L, 62L, 64L, 87L, 1L)), 1250L);
        score += runningBalanceCargoEngineRunDeiceRes;
        String windowNowCargoEngineRunBeltRes = VTSCargoEngineRunSchedule.windowNowCargoEngineRunBelt(units * 5L + 36L, units * 4L + 19L);
        notes = notes + (";" + windowNowCargoEngineRunBeltRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoEngineRunRerouteTreeRes = VTSCargoEngineRunPolicy.judgeCargoEngineRunRerouteTree(units * 6L + 4L, units * 3L + 3L, units * 3L + 13L);
        notes = notes + ("/" + judgeCargoEngineRunRerouteTreeRes);
        long bucketCargoEngineRunRes = VTSCargoEngineRun.bucketCargoEngineRun(units * 3L + 30L, units * 3L + 26L);
        score += bucketCargoEngineRunRes;
        long decodeCargoEngineRunSlottingRes = VTSCargoEngineRunAdapter.decodeCargoEngineRunSlotting("GALLEY");
        score += decodeCargoEngineRunSlottingRes;
        String rateCargoEngineRunDeiceRes = VTSCargoEngineRunPolicy.rateCargoEngineRunDeice(560L, 777L, 54L);
        notes = notes + (";" + rateCargoEngineRunDeiceRes);
        long roundedPriceCargoEngineRunRes = VTSCargoEngineRun.roundedPriceCargoEngineRun(units * 4L + 15L, units * 6L + 8L, (units % 2L) == 1L);
        score += roundedPriceCargoEngineRunRes;
        double deiceFluidLitresCargoEngineRunTowRes = VTSCargoEngineRunCalc.deiceFluidLitresCargoEngineRunTow((double) units * 1.22 + 21.4, (double) units * 3.07 + 15.6, (double) units * 0.61 + 9.8);
        score += (long) deiceFluidLitresCargoEngineRunTowRes;
        long decodeCargoEngineRunConnectRes = VTSCargoEngineRunAdapter.decodeCargoEngineRunConnect("LOAD");
        score += decodeCargoEngineRunConnectRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoEngineRunBagRes = VTSCargoEngineRunJob.chunkByLoadCargoEngineRunBag(new ArrayList<>(List.of(74L, 61L, 2L)), 588L);
        score += chunkByLoadCargoEngineRunBagRes.size();
        long missedRunsCargoEngineRunDispatchRes = VTSCargoEngineRunSchedule.missedRunsCargoEngineRunDispatch(535L, 165L);
        score += missedRunsCargoEngineRunDispatchRes;
        double loadFactorPctCargoEngineRunApronRes = VTSCargoEngineRunCalc.loadFactorPctCargoEngineRunApron((double) units * 1.6 + 21.2, (double) units * 2.63 + 21.9);
        score += (long) loadFactorPctCargoEngineRunApronRes;
        String screenCargoEngineRunRerouteNotesRes = VTSCargoEngineRunValidator.screenCargoEngineRunRerouteNotes((double) units * 3.43 + 17.1, (double) units * 0.98 + 29.1);
        notes = notes + (";" + screenCargoEngineRunRerouteNotesRes);
        boolean checkWindowCargoEngineRunRes = VTSCargoEngineRun.checkWindowCargoEngineRun(2858L, 320L, 2193L);
        if (checkWindowCargoEngineRunRes) score += 8L;
        long decodeCargoEngineRunCouponRes = VTSCargoEngineRunAdapter.decodeCargoEngineRunCoupon("RAMP");
        score += decodeCargoEngineRunCouponRes;
        double crewDutyHoursCargoEngineRunBoardingRes = VTSCargoEngineRunCalc.crewDutyHoursCargoEngineRunBoarding((double) units * 2.84 + 7.8, (double) units * 1.87 + 25.5, (double) units * 2.4 + 17.7);
        score += (long) crewDutyHoursCargoEngineRunBoardingRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoEngineRunBagWeightRes = VTSCargoEngineRunHandler.handleCargoEngineRunBagWeight("unknown", units * 9L + 1L, units * 8L + 10L);
        score += handleCargoEngineRunBagWeightRes;
        String inspectCargoEngineRunFuelVerdictRes = VTSCargoEngineRunValidator.inspectCargoEngineRunFuelVerdict((double) units * 3.71 + 13.8, units * 9L + 31L);
        notes = notes + ("|" + inspectCargoEngineRunFuelVerdictRes);
        String routeCargoEngineRunTowMemberRes = VTSCargoEngineRunPolicy.routeCargoEngineRunTowMember(units * 5L + 8L, units * 3L + 32L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCargoEngineRunTowMemberRes);
        boolean flagRepeatCargoEngineRunRes = VTSCargoEngineRun.flagRepeatCargoEngineRun(new ArrayList<>(List.of(units * 5L + 4L, units * 2L + 3L, units * 6L + 35L)), units * 8L + 10L, units * 8L + 2L);
        if (flagRepeatCargoEngineRunRes) score += 3L;
        List<Long> tallyBandsCargoEngineRunPalletRes = VTSCargoEngineRunJob.tallyBandsCargoEngineRunPallet(new ArrayList<>(List.of(units * 6L + 22L, units * 6L + 13L, units * 5L + 13L, units * 1L + 10L, units * 6L + 15L)));
        score += tallyBandsCargoEngineRunPalletRes.size();
        String decideCargoEngineRunBagMemberRes = VTSCargoEngineRunPolicy.decideCargoEngineRunBagMember(2552L, 1596L, false);
        notes = notes + ("|" + decideCargoEngineRunBagMemberRes);
        long batchCountCargoEngineRunBeltRes = VTSCargoEngineRunJob.batchCountCargoEngineRunBelt(new ArrayList<>(List.of(23L, 32L, 84L, 90L)), 1780L);
        score += batchCountCargoEngineRunBeltRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedCargoEngineRunBalanceRes = VTSCargoEngineRun.decayedCargoEngineRunBalance(2027L, 1234L);
        score += decayedCargoEngineRunBalanceRes;
        String reactCargoEngineRunSlottingStrictRes = VTSCargoEngineRunHandler.reactCargoEngineRunSlottingStrict("run", 870L, 22L);
        notes = notes + (";" + reactCargoEngineRunSlottingStrictRes);
        long spreadOfCargoEngineRunTailRes = VTSCargoEngineRunJob.spreadOfCargoEngineRunTail(new ArrayList<>(List.of(units * 5L + 30L, units * 8L + 33L, units * 3L + 10L)));
        score += spreadOfCargoEngineRunTailRes;
        long runningBalanceCargoEngineRunTailRes = VTSCargoEngineRunJob.runningBalanceCargoEngineRunTail(new ArrayList<>(List.of(46L, 34L, 54L, 21L, 76L)), 1737L);
        score += runningBalanceCargoEngineRunTailRes;
        String labelCargoEngineRunFareRes = VTSCargoEngineRunMapper.labelCargoEngineRunFare((double) units * 3.32 + 3.3, (double) units * 3.43 + 22.2);
        notes = notes + ("," + labelCargoEngineRunFareRes);
        long carryOverCargoEngineRunRes = VTSCargoEngineRun.carryOverCargoEngineRun(1917L, 1590L, 2359L);
        score += carryOverCargoEngineRunRes;
        long batchCountCargoEngineRunCrewRes = VTSCargoEngineRunJob.batchCountCargoEngineRunCrew(new ArrayList<>(List.of(47L, 57L, 59L)), 128L);
        score += batchCountCargoEngineRunCrewRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCargoEngineRunRes = VTSCargoEngineRun.unmatchedCargoEngineRun(new ArrayList<>(List.of(units * 4L + 14L, units * 1L + 9L, units * 3L + 31L, units * 3L + 12L)), new ArrayList<>(List.of(units * 6L + 6L, units * 3L + 32L, units * 2L + 3L)), units * 7L + 9L);
        score += unmatchedCargoEngineRunRes;
        long longestStreakCargoEngineRunConnectRes = VTSCargoEngineRunJob.longestStreakCargoEngineRunConnect(new ArrayList<>(List.of(51L, 10L, 66L, 18L, 51L)), 1373L);
        score += longestStreakCargoEngineRunConnectRes;
        long handleCargoEngineRunTurnAmountRes = VTSCargoEngineRunHandler.handleCargoEngineRunTurnAmount("release", 344L, 2374L);
        score += handleCargoEngineRunTurnAmountRes;
        String validateCargoEngineRunRadarVerdictRes = VTSCargoEngineRunValidator.validateCargoEngineRunRadarVerdict((double) units * 1.49 + 26.7, (double) units * 3.22 + 1.5);
        notes = notes + ("/" + validateCargoEngineRunRadarVerdictRes);
        List<Long> chunkByLoadCargoEngineRunWeatherRes = VTSCargoEngineRunJob.chunkByLoadCargoEngineRunWeather(new ArrayList<>(List.of(60L, 57L, 23L)), 1334L);
        score += chunkByLoadCargoEngineRunWeatherRes.size();
        long discountCargoEngineRunRes = VTSCargoEngineRun.discountCargoEngineRun(828L, 967L, false);
        score += discountCargoEngineRunRes;
        String rateCargoEngineRunPalletRes = VTSCargoEngineRunPolicy.rateCargoEngineRunPallet(2751L, 1556L, 952L);
        notes = notes + (";" + rateCargoEngineRunPalletRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoEngineRunRes = VTSCargoEngineRun.isDuplicateCargoEngineRun(new ArrayList<>(List.of(56L, 79L, 31L)), 2940L, 2550L);
        if (isDuplicateCargoEngineRunRes) score += 3L;
        String viewCargoEngineRunRerouteRes = VTSCargoEngineRunMapper.viewCargoEngineRunReroute((double) units * 1.34 + 9.2, (double) units * 1.05 + 27.0);
        notes = notes + ("," + viewCargoEngineRunRerouteRes);
        double yieldPerMileCargoEngineRunCrewRes = VTSCargoEngineRunCalc.yieldPerMileCargoEngineRunCrew((double) units * 2.78 + 10.4, (double) units * 2.03 + 23.2);
        score += (long) yieldPerMileCargoEngineRunCrewRes;
        String stampCargoEngineRunFareDispatchRes = VTSCargoEngineRunAuditHook.stampCargoEngineRunFareDispatch(caseId + "-a", caseId + "-b", units * 8L + 3L, units * 6L + 16L);
        notes = notes + (";" + stampCargoEngineRunFareDispatchRes);
        double tripFuelKgCargoEngineRunDispatchRes = VTSCargoEngineRunCalc.tripFuelKgCargoEngineRunDispatch((double) units * 2.2 + 2.7, (double) units * 3.25 + 19.3, (double) units * 2.53 + 23.0, (double) units * 3.46 + 10.8);
        score += (long) tripFuelKgCargoEngineRunDispatchRes;
        String checkpointCargoEngineRunTowRes = VTSCargoEngineRunAuditHook.checkpointCargoEngineRunTow("ops", 739L);
        notes = notes + ("/" + checkpointCargoEngineRunTowRes);
        long batchCountCargoEngineRunRampRes = VTSCargoEngineRunJob.batchCountCargoEngineRunRamp(new ArrayList<>(List.of(31L, 52L, 14L)), 2237L);
        score += batchCountCargoEngineRunRampRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoEngineRunTowRes = VTSCargoEngineRunJob.excessCargoEngineRunTow(new ArrayList<>(List.of(22L, 54L, 49L, 17L, 24L)), 1433L);
        score += excessCargoEngineRunTowRes;
        long forecastCargoEngineRunRecentRes = VTSCargoEngineRun.forecastCargoEngineRunRecent(new ArrayList<>(List.of(30L, 34L, 13L, 2L, 56L)));
        score += forecastCargoEngineRunRecentRes;
        double takeoffMassKgCargoEngineRunTowRes = VTSCargoEngineRunCalc.takeoffMassKgCargoEngineRunTow((double) units * 0.81 + 17.5, (double) units * 3.51 + 24.2, (double) units * 2.49 + 2.8, (double) units * 2.25 + 6.6);
        score += (long) takeoffMassKgCargoEngineRunTowRes;
        long reactCargoEngineRunGalleyWeightRes = VTSCargoEngineRunHandler.reactCargoEngineRunGalleyWeight("gate", 1133L, 2124L);
        score += reactCargoEngineRunGalleyWeightRes;
        long longestStreakCargoEngineRunLoungeRes = VTSCargoEngineRunJob.longestStreakCargoEngineRunLounge(new ArrayList<>(List.of(27L, 54L, 10L)), 910L);
        score += longestStreakCargoEngineRunLoungeRes;
        String rateCargoEngineRunSlottingTreeRes = VTSCargoEngineRunPolicy.rateCargoEngineRunSlottingTree(29L, 1646L, 1625L);
        notes = notes + ("|" + rateCargoEngineRunSlottingTreeRes);
        boolean isDueCargoEngineRunSectorRes = VTSCargoEngineRunSchedule.isDueCargoEngineRunSector(2850L, 2130L, 74L);
        if (isDueCargoEngineRunSectorRes) score += 7L;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoEngineRun review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoEngineRunBlockRes = VTSCargoEngineRunMapper.exportCargoEngineRunBlock((double) units * 1.19 + 8.4, (double) units * 0.72 + 27.7);
        notes = notes + (";" + exportCargoEngineRunBlockRes);
        String gaugeCargoEngineRunFillRes = VTSCargoEngineRun.gaugeCargoEngineRunFill(644L, 1106L);
        notes = notes + ("/" + gaugeCargoEngineRunFillRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoEngineRun(String caseId, long units) {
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
