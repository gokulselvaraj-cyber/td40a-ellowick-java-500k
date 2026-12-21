package com.vantersea.controlcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterDutyLog: runs every rule and layer of the entity in steps. */
public final class VTSCharterDutyLogReview {
    private VTSCharterDutyLogReview() {}

    // CharterDutyLog review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterDutyLogMileageRes = VTSCharterDutyLogCalc.loadFactorPctCharterDutyLogMileage((double) units * 3.27 + 18.7, (double) units * 0.57 + 7.1);
        score += (long) loadFactorPctCharterDutyLogMileageRes;
        double yieldPerMileCharterDutyLogTailRes = VTSCharterDutyLogCalc.yieldPerMileCharterDutyLogTail((double) units * 3.14 + 14.4, (double) units * 3.13 + 19.7);
        score += (long) yieldPerMileCharterDutyLogTailRes;
        boolean handleCharterDutyLogDispatchAcceptsRes = VTSCharterDutyLogHandler.handleCharterDutyLogDispatchAccepts("confirm", units * 9L + 23L, units * 1L + 1L);
        if (handleCharterDutyLogDispatchAcceptsRes) score += 1L;
        String encodeCharterDutyLogFuelRes = VTSCharterDutyLogAdapter.encodeCharterDutyLogFuel(units * 5L + 39L);
        notes = notes + (";" + encodeCharterDutyLogFuelRes);
        long splitCharterDutyLogLevyRes = VTSCharterDutyLog.splitCharterDutyLogLevy(1241L, 331L, 1889L);
        score += splitCharterDutyLogLevyRes;
        String snapshotCharterDutyLogFuelRes = VTSCharterDutyLogMapper.snapshotCharterDutyLogFuel(units * 7L + 8L, units * 9L + 27L);
        notes = notes + ("," + snapshotCharterDutyLogFuelRes);
        String decideCharterDutyLogLoadLadderRes = VTSCharterDutyLogPolicy.decideCharterDutyLogLoadLadder(186L, 2390L);
        notes = notes + ("," + decideCharterDutyLogLoadLadderRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterDutyLogTurnRes = VTSCharterDutyLogValidator.checkCharterDutyLogTurn(34L, 2463L);
        if (checkCharterDutyLogTurnRes) score += 6L;
        double yieldPerMileCharterDutyLogSectorRes = VTSCharterDutyLogCalc.yieldPerMileCharterDutyLogSector((double) units * 2.35 + 6.5, (double) units * 2.34 + 17.9);
        score += (long) yieldPerMileCharterDutyLogSectorRes;
        long nextOpenDayCharterDutyLogSectorRes = VTSCharterDutyLogSchedule.nextOpenDayCharterDutyLogSector(units * 3L + 20L, new ArrayList<>(List.of(units * 6L + 1L, units * 9L + 15L, units * 9L + 30L, units * 8L + 14L)));
        score += nextOpenDayCharterDutyLogSectorRes;
        String classifyCharterDutyLogDispatchTreeRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogDispatchTree(2283L, 823L, 2577L);
        notes = notes + ("|" + classifyCharterDutyLogDispatchTreeRes);
        String absorbCharterDutyLogFareRes = VTSCharterDutyLogHandler.absorbCharterDutyLogFare("stand", units * 5L + 2L);
        notes = notes + (";" + absorbCharterDutyLogFareRes);
        String checkpointCharterDutyLogLoadRes = VTSCharterDutyLogAuditHook.checkpointCharterDutyLogLoad("desk", 2683L);
        notes = notes + ("/" + checkpointCharterDutyLogLoadRes);
        double ancillaryShareCharterDutyLogRampRes = VTSCharterDutyLogCalc.ancillaryShareCharterDutyLogRamp((double) units * 2.7 + 28.4, (double) units * 3.89 + 13.2);
        score += (long) ancillaryShareCharterDutyLogRampRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterDutyLogDeiceRes = VTSCharterDutyLogJob.spreadOfCharterDutyLogDeice(new ArrayList<>(List.of(units * 8L + 36L, units * 1L + 37L, units * 6L + 14L)));
        score += spreadOfCharterDutyLogDeiceRes;
        double turnBufferMinCharterDutyLogSlotRes = VTSCharterDutyLogCalc.turnBufferMinCharterDutyLogSlot((double) units * 3.08 + 13.7, (double) units * 1.57 + 6.3, (double) units * 2.51 + 7.2, (double) units * 1.78 + 9.4);
        score += (long) turnBufferMinCharterDutyLogSlotRes;
        String labelCharterDutyLogStandRes = VTSCharterDutyLogMapper.labelCharterDutyLogStand(units * 5L + 26L, units * 1L + 31L, units * 5L + 22L);
        notes = notes + ("," + labelCharterDutyLogStandRes);
        boolean checkWindowCharterDutyLogRes = VTSCharterDutyLog.checkWindowCharterDutyLog(885L, 1105L, 2656L);
        if (checkWindowCharterDutyLogRes) score += 4L;
        long runningBalanceCharterDutyLogPaxRes = VTSCharterDutyLogJob.runningBalanceCharterDutyLogPax(new ArrayList<>(List.of(units * 3L + 4L, units * 4L + 16L, units * 4L + 7L)), units * 6L + 5L);
        score += runningBalanceCharterDutyLogPaxRes;
        String viewCharterDutyLogSectorRes = VTSCharterDutyLogMapper.viewCharterDutyLogSector(units * 7L + 31L, units * 2L + 23L, units * 4L + 12L);
        notes = notes + ("," + viewCharterDutyLogSectorRes);
        boolean screenCharterDutyLogGateOkRes = VTSCharterDutyLogValidator.screenCharterDutyLogGateOk(units * 7L + 4L, units * 5L + 17L, units * 4L + 4L);
        if (screenCharterDutyLogGateOkRes) score += 1L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterDutyLogUpgradeRes = VTSCharterDutyLogAdapter.decodeCharterDutyLogUpgrade("FUEL");
        score += decodeCharterDutyLogUpgradeRes;
        String receiveCharterDutyLogGateStrictRes = VTSCharterDutyLogHandler.receiveCharterDutyLogGateStrict("handover", 1844L, 16L);
        notes = notes + ("," + receiveCharterDutyLogGateStrictRes);
        String reactCharterDutyLogMealStrictRes = VTSCharterDutyLogHandler.reactCharterDutyLogMealStrict("handover", 1745L, 55L);
        notes = notes + ("/" + reactCharterDutyLogMealStrictRes);
        boolean respondCharterDutyLogRadarAcceptsRes = VTSCharterDutyLogHandler.respondCharterDutyLogRadarAccepts("flag", units * 9L + 26L, units * 1L + 35L);
        if (respondCharterDutyLogRadarAcceptsRes) score += 4L;
        String auditCharterDutyLogUpliftRes = VTSCharterDutyLogAuditHook.auditCharterDutyLogUplift(caseId + "-c", caseId + "-c", units * 9L + 40L, units * 8L + 33L);
        notes = notes + ("|" + auditCharterDutyLogUpliftRes);
        long batchCountCharterDutyLogMealRes = VTSCharterDutyLogJob.batchCountCharterDutyLogMeal(new ArrayList<>(List.of(88L, 35L, 21L, 31L, 34L)), 146L);
        score += batchCountCharterDutyLogMealRes;
        long trendCharterDutyLogOutlookRes = VTSCharterDutyLog.trendCharterDutyLogOutlook(new ArrayList<>(List.of(79L, 33L, 73L, 16L, 11L)), 1465L);
        score += trendCharterDutyLogOutlookRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterDutyLogMealScoreRes = VTSCharterDutyLogPolicy.judgeCharterDutyLogMealScore(619L, 2268L, 629L);
        notes = notes + ("/" + judgeCharterDutyLogMealScoreRes);
        String encodeCharterDutyLogLoadRes = VTSCharterDutyLogAdapter.encodeCharterDutyLogLoad(2799L);
        notes = notes + (";" + encodeCharterDutyLogLoadRes);
        double delayCompensationCharterDutyLogLoadRes = VTSCharterDutyLogCalc.delayCompensationCharterDutyLogLoad((double) units * 1.72 + 2.1, (double) units * 3.64 + 2.6, (double) units * 2.25 + 4.0, (double) units * 1.94 + 10.6, (double) units * 3.98 + 25.4);
        score += (long) delayCompensationCharterDutyLogLoadRes;
        long forecastCharterDutyLogRecentRes = VTSCharterDutyLog.forecastCharterDutyLogRecent(new ArrayList<>(List.of(28L, 79L, 71L, 86L, 48L)));
        score += forecastCharterDutyLogRecentRes;
        long smoothCharterDutyLogDemandRes = VTSCharterDutyLog.smoothCharterDutyLogDemand(new ArrayList<>(List.of(22L, 63L, 42L, 60L)));
        score += smoothCharterDutyLogDemandRes;
        long envelopeSumCharterDutyLogSlottingRes = VTSCharterDutyLogAdapter.envelopeSumCharterDutyLogSlotting(new ArrayList<>(List.of(units * 3L + 21L, units * 8L + 27L, units * 6L + 38L)));
        score += envelopeSumCharterDutyLogSlottingRes;
        long respondCharterDutyLogConnectAmountRes = VTSCharterDutyLogHandler.respondCharterDutyLogConnectAmount("uplift", 2967L, 1514L);
        score += respondCharterDutyLogConnectAmountRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterDutyLogPalletRes = VTSCharterDutyLogMapper.viewCharterDutyLogPallet(units * 9L + 13L, units * 1L + 23L);
        notes = notes + ("|" + viewCharterDutyLogPalletRes);
        long spreadOfCharterDutyLogPalletRes = VTSCharterDutyLogJob.spreadOfCharterDutyLogPallet(new ArrayList<>(List.of(units * 1L + 13L, units * 6L + 29L, units * 9L + 23L, units * 1L + 37L, units * 8L + 20L)));
        score += spreadOfCharterDutyLogPalletRes;
        String encodeCharterDutyLogBoardingRes = VTSCharterDutyLogAdapter.encodeCharterDutyLogBoarding(units * 5L + 6L);
        notes = notes + ("|" + encodeCharterDutyLogBoardingRes);
        List<Long> rationCharterDutyLogRes = VTSCharterDutyLog.rationCharterDutyLog(new ArrayList<>(List.of(84L, 7L, 81L, 8L, 2L)), 2640L);
        score += rationCharterDutyLogRes.size();
        List<Long> tallyBandsCharterDutyLogDeiceRes = VTSCharterDutyLogJob.tallyBandsCharterDutyLogDeice(new ArrayList<>(List.of(73L, 56L, 53L, 46L)));
        score += tallyBandsCharterDutyLogDeiceRes.size();
        long vetCharterDutyLogBeltErrorsRes = VTSCharterDutyLogValidator.vetCharterDutyLogBeltErrors(units * 2L + 32L, units * 2L + 28L, units * 1L + 39L);
        score += vetCharterDutyLogBeltErrorsRes;
        long decodeCharterDutyLogBagRes = VTSCharterDutyLogAdapter.decodeCharterDutyLogBag("BAG");
        score += decodeCharterDutyLogBagRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterDutyLogLoungeRes = VTSCharterDutyLogJob.collapseRepeatsCharterDutyLogLounge(new ArrayList<>(List.of(units * 5L + 4L, units * 8L + 37L, units * 5L + 27L, units * 7L + 2L, units * 2L + 28L)));
        score += collapseRepeatsCharterDutyLogLoungeRes;
        String exportCharterDutyLogFareRes = VTSCharterDutyLogMapper.exportCharterDutyLogFare(units * 3L + 29L, units * 8L + 7L, units * 8L + 13L);
        notes = notes + ("|" + exportCharterDutyLogFareRes);
        double ancillaryShareCharterDutyLogLoadRes = VTSCharterDutyLogCalc.ancillaryShareCharterDutyLogLoad((double) units * 2.44 + 20.6, (double) units * 3.38 + 5.3);
        score += (long) ancillaryShareCharterDutyLogLoadRes;
        String checkpointCharterDutyLogCouponRes = VTSCharterDutyLogAuditHook.checkpointCharterDutyLogCoupon("agent", 2470L);
        notes = notes + ("|" + checkpointCharterDutyLogCouponRes);
        long carryOverCharterDutyLogRes = VTSCharterDutyLog.carryOverCharterDutyLog(837L, 816L, 2156L);
        score += carryOverCharterDutyLogRes;
        String labelCharterDutyLogTailRes = VTSCharterDutyLogMapper.labelCharterDutyLogTail(units * 9L + 24L, units * 3L + 21L);
        notes = notes + ("," + labelCharterDutyLogTailRes);
        String encodeCharterDutyLogCrewRes = VTSCharterDutyLogAdapter.encodeCharterDutyLogCrew(units * 8L + 40L);
        notes = notes + ("/" + encodeCharterDutyLogCrewRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCharterDutyLogMeanRes = VTSCharterDutyLog.windowCharterDutyLogMean(new ArrayList<>(List.of(26L, 67L, 90L)), 562L);
        score += windowCharterDutyLogMeanRes;
        String rateCharterDutyLogMealLadderRes = VTSCharterDutyLogPolicy.rateCharterDutyLogMealLadder(units * 1L + 30L, units * 9L + 33L);
        notes = notes + ("|" + rateCharterDutyLogMealLadderRes);
        double delayCompensationCharterDutyLogRerouteRes = VTSCharterDutyLogCalc.delayCompensationCharterDutyLogReroute((double) units * 3.77 + 17.3, (double) units * 2.45 + 26.5, (double) units * 3.85 + 29.1, (double) units * 0.94 + 17.4, (double) units * 2.09 + 27.7);
        score += (long) delayCompensationCharterDutyLogRerouteRes;
        String routeCharterDutyLogRadarScoreRes = VTSCharterDutyLogPolicy.routeCharterDutyLogRadarScore(units * 8L + 19L, units * 6L + 36L, units * 9L + 12L);
        notes = notes + ("|" + routeCharterDutyLogRadarScoreRes);
        long spreadOfCharterDutyLogSlotRes = VTSCharterDutyLogJob.spreadOfCharterDutyLogSlot(new ArrayList<>(List.of(units * 8L + 7L, units * 6L + 26L, units * 8L + 30L, units * 1L + 32L)));
        score += spreadOfCharterDutyLogSlotRes;
        long compoundCharterDutyLogPenaltyRes = VTSCharterDutyLog.compoundCharterDutyLogPenalty(2082L, 1631L);
        score += compoundCharterDutyLogPenaltyRes;
        long collapseRepeatsCharterDutyLogPushbackRes = VTSCharterDutyLogJob.collapseRepeatsCharterDutyLogPushback(new ArrayList<>(List.of(34L, 30L, 81L, 56L, 63L)));
        score += collapseRepeatsCharterDutyLogPushbackRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterDutyLogLoadVerdictRes = VTSCharterDutyLogValidator.vetCharterDutyLogLoadVerdict(units * 1L + 35L, units * 2L + 24L);
        notes = notes + ("/" + vetCharterDutyLogLoadVerdictRes);
        String exportCharterDutyLogLoungeRes = VTSCharterDutyLogMapper.exportCharterDutyLogLounge(units * 6L + 28L, units * 7L + 1L, units * 5L + 20L);
        notes = notes + ("/" + exportCharterDutyLogLoungeRes);
        String wrapCharterDutyLogPaxRes = VTSCharterDutyLogAdapter.wrapCharterDutyLogPax("RAMP", 1694L);
        notes = notes + (";" + wrapCharterDutyLogPaxRes);
        List<Long> chunkByLoadCharterDutyLogDeiceRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogDeice(new ArrayList<>(List.of(14L, 3L, 64L)), 1409L);
        score += chunkByLoadCharterDutyLogDeiceRes.size();
        String routeCharterDutyLogTowRes = VTSCharterDutyLogPolicy.routeCharterDutyLogTow(1448L, 1412L, 794L);
        notes = notes + ("/" + routeCharterDutyLogTowRes);
        long nextRunCharterDutyLogManifestRes = VTSCharterDutyLogSchedule.nextRunCharterDutyLogManifest(1249L);
        score += nextRunCharterDutyLogManifestRes;
        long priceCharterDutyLogHoldRatioRes = VTSCharterDutyLog.priceCharterDutyLogHoldRatio(units * 1L + 24L);
        score += priceCharterDutyLogHoldRatioRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterDutyLogStandRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogStand(new ArrayList<>(List.of(units * 3L + 34L, units * 8L + 27L, units * 7L + 27L, units * 7L + 17L, units * 5L + 25L)), units * 2L + 21L);
        score += chunkByLoadCharterDutyLogStandRes.size();
        String viewCharterDutyLogRadarRes = VTSCharterDutyLogMapper.viewCharterDutyLogRadar(units * 1L + 18L, units * 5L + 3L);
        notes = notes + ("|" + viewCharterDutyLogRadarRes);
        boolean receiveCharterDutyLogUpliftAcceptsRes = VTSCharterDutyLogHandler.receiveCharterDutyLogUpliftAccepts("hangar", 1637L, 982L);
        if (receiveCharterDutyLogUpliftAcceptsRes) score += 3L;
        boolean withinLimitCharterDutyLogRes = VTSCharterDutyLog.withinLimitCharterDutyLog((double) units * 3.34 + 14.8, (double) units * 2.16 + 5.6, (double) units * 2.98 + 8.8);
        if (withinLimitCharterDutyLogRes) score += 3L;
        String windowNowCharterDutyLogCabinRes = VTSCharterDutyLogSchedule.windowNowCharterDutyLogCabin(2008L, 1406L);
        notes = notes + ("/" + windowNowCharterDutyLogCabinRes);
        String auditCharterDutyLogWeatherRes = VTSCharterDutyLogAuditHook.auditCharterDutyLogWeather("batch", "batch", 2185L, 798L);
        notes = notes + ("/" + auditCharterDutyLogWeatherRes);
        long validateCharterDutyLogGalleyErrorsRes = VTSCharterDutyLogValidator.validateCharterDutyLogGalleyErrors(units * 5L + 16L, units * 8L + 37L, units * 9L + 27L);
        score += validateCharterDutyLogGalleyErrorsRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterDutyLogRes = VTSCharterDutyLog.isDuplicateCharterDutyLog(new ArrayList<>(List.of(52L, 18L, 77L, 18L, 76L)), 1170L, 1118L);
        if (isDuplicateCharterDutyLogRes) score += 5L;
        long nextRunCharterDutyLogUpgradeHangarRes = VTSCharterDutyLogSchedule.nextRunCharterDutyLogUpgradeHangar(1407L);
        score += nextRunCharterDutyLogUpgradeHangarRes;
        List<Long> spreadCharterDutyLogRes = VTSCharterDutyLog.spreadCharterDutyLog(1557L, new ArrayList<>(List.of(30L, 19L, 4L)));
        score += spreadCharterDutyLogRes.size();
        long excessCharterDutyLogRampRes = VTSCharterDutyLogJob.excessCharterDutyLogRamp(new ArrayList<>(List.of(38L, 82L, 15L, 85L, 89L)), 338L);
        score += excessCharterDutyLogRampRes;
        double yieldPerMileCharterDutyLogTaxiRes = VTSCharterDutyLogCalc.yieldPerMileCharterDutyLogTaxi((double) units * 3.11 + 1.6, (double) units * 1.66 + 21.4);
        score += (long) yieldPerMileCharterDutyLogTaxiRes;
        long receiveCharterDutyLogBagWeightRes = VTSCharterDutyLogHandler.receiveCharterDutyLogBagWeight("handover", 1501L, 2126L);
        score += receiveCharterDutyLogBagWeightRes;
        long pointsLoadingCharterDutyLogRes = VTSCharterDutyLog.pointsLoadingCharterDutyLog(1286L, 1409L);
        score += pointsLoadingCharterDutyLogRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCharterDutyLogRes = VTSCharterDutyLog.slotForCharterDutyLog(486L, 4L);
        notes = notes + (";" + slotForCharterDutyLogRes);
        String inspectCharterDutyLogBagNotesRes = VTSCharterDutyLogValidator.inspectCharterDutyLogBagNotes(units * 2L + 25L, units * 8L + 35L, units * 2L + 8L);
        notes = notes + (";" + inspectCharterDutyLogBagNotesRes);
        long decodeCharterDutyLogFuelRes = VTSCharterDutyLogAdapter.decodeCharterDutyLogFuel("PAX");
        score += decodeCharterDutyLogFuelRes;
        String auditCharterDutyLogGateRes = VTSCharterDutyLogAuditHook.auditCharterDutyLogGate("desk", "agent", 2341L, 1795L);
        notes = notes + ("/" + auditCharterDutyLogGateRes);
        boolean isDueCharterDutyLogDeiceRes = VTSCharterDutyLogSchedule.isDueCharterDutyLogDeice(units * 2L + 7L, units * 7L + 34L, units * 8L + 27L);
        if (isDueCharterDutyLogDeiceRes) score += 2L;
        boolean screenCharterDutyLogCargoRes = VTSCharterDutyLogValidator.screenCharterDutyLogCargo(26L, 1885L);
        if (screenCharterDutyLogCargoRes) score += 8L;
        long missedRunsCharterDutyLogCrewRes = VTSCharterDutyLogSchedule.missedRunsCharterDutyLogCrew(1395L, 2554L);
        score += missedRunsCharterDutyLogCrewRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterDutyLogCabinRes = VTSCharterDutyLogHandler.receiveCharterDutyLogCabin("radar", 257L);
        notes = notes + (";" + receiveCharterDutyLogCabinRes);
        List<Long> chunkByLoadCharterDutyLogSectorRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogSector(new ArrayList<>(List.of(14L, 58L, 33L, 80L)), 1043L);
        score += chunkByLoadCharterDutyLogSectorRes.size();
        double tripFuelKgCharterDutyLogBeltRes = VTSCharterDutyLogCalc.tripFuelKgCharterDutyLogBelt((double) units * 1.5 + 8.5, (double) units * 0.93 + 27.9, (double) units * 2.12 + 6.3, (double) units * 2.44 + 25.2);
        score += (long) tripFuelKgCharterDutyLogBeltRes;
        boolean flagRepeatCharterDutyLogRes = VTSCharterDutyLog.flagRepeatCharterDutyLog(new ArrayList<>(List.of(units * 6L + 5L, units * 6L + 21L, units * 7L + 19L, units * 6L + 31L, units * 1L + 30L)), units * 9L + 40L, units * 2L + 36L);
        if (flagRepeatCharterDutyLogRes) score += 6L;
        long checkCharterDutyLogCouponErrorsRes = VTSCharterDutyLogValidator.checkCharterDutyLogCouponErrors(2324L, 534L, 2506L);
        score += checkCharterDutyLogCouponErrorsRes;
        String wrapCharterDutyLogLoadRes = VTSCharterDutyLogAdapter.wrapCharterDutyLogLoad("COUPON", 1868L);
        notes = notes + ("," + wrapCharterDutyLogLoadRes);
        String stampCharterDutyLogCargoRes = VTSCharterDutyLogAuditHook.stampCharterDutyLogCargo("agent", "agent", 1466L, 2374L);
        notes = notes + (";" + stampCharterDutyLogCargoRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterDutyLogWeatherRes = VTSCharterDutyLogCalc.turnBufferMinCharterDutyLogWeather((double) units * 3.41 + 11.3, (double) units * 2.07 + 12.4, (double) units * 3.48 + 11.5, (double) units * 3.39 + 8.5);
        score += (long) turnBufferMinCharterDutyLogWeatherRes;
        long steppedPenaltyCharterDutyLogRes = VTSCharterDutyLog.steppedPenaltyCharterDutyLog(807L, 2668L);
        score += steppedPenaltyCharterDutyLogRes;
        String hysteresisCharterDutyLogRes = VTSCharterDutyLog.hysteresisCharterDutyLog(1361L, "ops");
        notes = notes + (";" + hysteresisCharterDutyLogRes);
        long missedRunsCharterDutyLogFuelRes = VTSCharterDutyLogSchedule.missedRunsCharterDutyLogFuel(1857L, 2505L);
        score += missedRunsCharterDutyLogFuelRes;
        String decideCharterDutyLogCargoTreeRes = VTSCharterDutyLogPolicy.decideCharterDutyLogCargoTree(1328L, 727L, 2269L);
        notes = notes + (";" + decideCharterDutyLogCargoTreeRes);
        String stateOfServiceCharterDutyLogRes = VTSCharterDutyLog.stateOfServiceCharterDutyLog(units * 2L + 21L, units * 8L + 6L);
        notes = notes + ("," + stateOfServiceCharterDutyLogRes);
        long nextOpenDayCharterDutyLogWeatherRes = VTSCharterDutyLogSchedule.nextOpenDayCharterDutyLogWeather(units * 8L + 18L, new ArrayList<>(List.of(units * 7L + 22L, units * 1L + 2L, units * 9L + 18L, units * 4L + 8L, units * 8L + 24L)));
        score += nextOpenDayCharterDutyLogWeatherRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterDutyLogBlockRes = VTSCharterDutyLogCalc.delayCompensationCharterDutyLogBlock((double) units * 2.01 + 24.5, (double) units * 1.41 + 3.5, (double) units * 1.94 + 19.5, (double) units * 3.96 + 5.6, (double) units * 0.92 + 25.1);
        score += (long) delayCompensationCharterDutyLogBlockRes;
        long reactCharterDutyLogGalleyAmountRes = VTSCharterDutyLogHandler.reactCharterDutyLogGalleyAmount("unknown", units * 9L + 8L, units * 9L + 23L);
        score += reactCharterDutyLogGalleyAmountRes;
        long bucketCharterDutyLogRes = VTSCharterDutyLog.bucketCharterDutyLog(units * 7L + 27L, units * 4L + 6L);
        score += bucketCharterDutyLogRes;
        long bandIndexCharterDutyLogRes = VTSCharterDutyLog.bandIndexCharterDutyLog(1098L, new ArrayList<>(List.of(14L, 5L, 35L)));
        score += bandIndexCharterDutyLogRes;
        List<Long> chunkByLoadCharterDutyLogTailRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogTail(new ArrayList<>(List.of(17L, 51L, 27L, 69L, 22L)), 2941L);
        score += chunkByLoadCharterDutyLogTailRes.size();
        double bagExcessFeeCharterDutyLogConnectRes = VTSCharterDutyLogCalc.bagExcessFeeCharterDutyLogConnect((double) units * 2.84 + 7.2, (double) units * 1.4 + 11.0, (double) units * 1.98 + 22.8, (double) units * 1.04 + 22.8);
        score += (long) bagExcessFeeCharterDutyLogConnectRes;
        boolean isDueCharterDutyLogConnectRes = VTSCharterDutyLogSchedule.isDueCharterDutyLogConnect(units * 1L + 6L, units * 1L + 37L, units * 6L + 15L);
        if (isDueCharterDutyLogConnectRes) score += 3L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterDutyLogRes = VTSCharterDutyLog.approvalForCharterDutyLog(230L, 2245L);
        score += approvalForCharterDutyLogRes;
        String labelCharterDutyLogHoldRes = VTSCharterDutyLogMapper.labelCharterDutyLogHold(units * 3L + 1L, units * 8L + 40L);
        notes = notes + ("," + labelCharterDutyLogHoldRes);
        long countSwitchesCharterDutyLogRes = VTSCharterDutyLog.countSwitchesCharterDutyLog(new ArrayList<>(List.of(units * 2L + 28L, units * 7L + 16L, units * 5L + 2L, units * 6L + 8L, units * 2L + 32L)));
        score += countSwitchesCharterDutyLogRes;
        long dominantCharterDutyLogLineRes = VTSCharterDutyLog.dominantCharterDutyLogLine(new ArrayList<>(List.of(units * 1L + 36L, units * 9L + 16L, units * 7L + 30L, units * 6L + 21L)), new ArrayList<>(List.of(units * 8L + 24L, units * 1L + 26L, units * 7L + 37L, units * 8L + 6L, units * 3L + 2L)));
        score += dominantCharterDutyLogLineRes;
        double bagExcessFeeCharterDutyLogPaxRes = VTSCharterDutyLogCalc.bagExcessFeeCharterDutyLogPax((double) units * 2.13 + 12.9, (double) units * 1.75 + 28.6, (double) units * 2.5 + 29.7, (double) units * 3.94 + 5.0);
        score += (long) bagExcessFeeCharterDutyLogPaxRes;
        long decodeCharterDutyLogGateRes = VTSCharterDutyLogAdapter.decodeCharterDutyLogGate("MANIFEST");
        score += decodeCharterDutyLogGateRes;
        long runningBalanceCharterDutyLogGateRes = VTSCharterDutyLogJob.runningBalanceCharterDutyLogGate(new ArrayList<>(List.of(31L, 21L, 85L, 1L, 17L)), 2382L);
        score += runningBalanceCharterDutyLogGateRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCharterDutyLogRes = VTSCharterDutyLog.reconcileCharterDutyLog(new ArrayList<>(List.of(85L, 26L, 62L, 44L, 30L)), new ArrayList<>(List.of(29L, 8L, 54L, 51L, 43L)), 2753L);
        score += reconcileCharterDutyLogRes;
        long countOverCharterDutyLogRes = VTSCharterDutyLog.countOverCharterDutyLog(new ArrayList<>(List.of(units * 7L + 37L, units * 8L + 3L, units * 9L + 36L, units * 3L + 10L, units * 1L + 23L)), units * 6L + 15L);
        score += countOverCharterDutyLogRes;
        long interpolateCharterDutyLogRes = VTSCharterDutyLog.interpolateCharterDutyLog(824L);
        score += interpolateCharterDutyLogRes;
        double crewDutyHoursCharterDutyLogMileageRes = VTSCharterDutyLogCalc.crewDutyHoursCharterDutyLogMileage((double) units * 0.77 + 10.9, (double) units * 1.65 + 10.9, (double) units * 2.8 + 27.3);
        score += (long) crewDutyHoursCharterDutyLogMileageRes;
        long headroomCharterDutyLogRes = VTSCharterDutyLog.headroomCharterDutyLog(units * 7L + 34L, units * 2L + 39L);
        score += headroomCharterDutyLogRes;
        boolean inspectCharterDutyLogDispatchOkRes = VTSCharterDutyLogValidator.inspectCharterDutyLogDispatchOk(2429L, 221L, 2380L);
        if (inspectCharterDutyLogDispatchOkRes) score += 4L;
        String classifyCharterDutyLogCouponRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogCoupon(2553L, 2470L, 2339L);
        notes = notes + ("|" + classifyCharterDutyLogCouponRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterDutyLogDispatchRes = VTSCharterDutyLogMapper.snapshotCharterDutyLogDispatch(units * 8L + 33L, units * 2L + 33L);
        notes = notes + (";" + snapshotCharterDutyLogDispatchRes);
        long respondCharterDutyLogBagWeightRes = VTSCharterDutyLogHandler.respondCharterDutyLogBagWeight("pushback", 1997L, 2348L);
        score += respondCharterDutyLogBagWeightRes;
        boolean receiveCharterDutyLogSlotAcceptsRes = VTSCharterDutyLogHandler.receiveCharterDutyLogSlotAccepts("unknown", 2547L, 259L);
        if (receiveCharterDutyLogSlotAcceptsRes) score += 2L;
        long nextRunCharterDutyLogUpgradeRes = VTSCharterDutyLogSchedule.nextRunCharterDutyLogUpgrade(2523L);
        score += nextRunCharterDutyLogUpgradeRes;
        long parityCharterDutyLogRes = VTSCharterDutyLog.parityCharterDutyLog(units * 4L + 35L);
        score += parityCharterDutyLogRes;
        String gradeCharterDutyLogHoldRes = VTSCharterDutyLogPolicy.gradeCharterDutyLogHold(1479L, 2307L, 2672L);
        notes = notes + ("," + gradeCharterDutyLogHoldRes);
        long nextOpenDayCharterDutyLogWeatherHangarRes = VTSCharterDutyLogSchedule.nextOpenDayCharterDutyLogWeatherHangar(1588L, new ArrayList<>(List.of(36L, 52L, 18L, 73L)));
        score += nextOpenDayCharterDutyLogWeatherHangarRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDutyLogFuelLadderRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogFuelLadder(337L, 909L);
        notes = notes + ("|" + classifyCharterDutyLogFuelLadderRes);
        String validateCharterDutyLogCrewNotesRes = VTSCharterDutyLogValidator.validateCharterDutyLogCrewNotes(units * 9L + 22L, units * 9L + 36L);
        notes = notes + ("," + validateCharterDutyLogCrewNotesRes);
        long scoreCharterDutyLogRes = VTSCharterDutyLog.scoreCharterDutyLog(units * 8L + 32L, units * 3L + 33L, units * 5L + 15L, (units % 2L) == 0L);
        score += scoreCharterDutyLogRes;
        long weighCharterDutyLogAgingRes = VTSCharterDutyLog.weighCharterDutyLogAging(units * 9L + 23L, units * 7L + 11L);
        score += weighCharterDutyLogAgingRes;
        String screenCharterDutyLogHangarNotesRes = VTSCharterDutyLogValidator.screenCharterDutyLogHangarNotes(2610L, 2289L);
        notes = notes + ("|" + screenCharterDutyLogHangarNotesRes);
        String windowNowCharterDutyLogCargoRes = VTSCharterDutyLogSchedule.windowNowCharterDutyLogCargo(units * 7L + 26L, units * 7L + 4L);
        notes = notes + ("," + windowNowCharterDutyLogCargoRes);
        long handleCharterDutyLogWeatherWeightRes = VTSCharterDutyLogHandler.handleCharterDutyLogWeatherWeight("unknown", 1954L, 2493L);
        score += handleCharterDutyLogWeatherWeightRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDutyLogCargoTreeRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogCargoTree(378L, 1989L, 566L);
        notes = notes + ("|" + classifyCharterDutyLogCargoTreeRes);
        double tripFuelKgCharterDutyLogPaxRes = VTSCharterDutyLogCalc.tripFuelKgCharterDutyLogPax((double) units * 3.38 + 27.5, (double) units * 0.86 + 3.8, (double) units * 3.7 + 4.6, (double) units * 3.31 + 23.6);
        score += (long) tripFuelKgCharterDutyLogPaxRes;
        String classifyCharterDutyLogBagMemberRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogBagMember(units * 5L + 27L, units * 4L + 16L, (units % 2L) == 0L);
        notes = notes + (";" + classifyCharterDutyLogBagMemberRes);
        String classifyCharterDutyLogManifestRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogManifest(units * 4L + 3L, units * 3L + 17L, units * 2L + 35L);
        notes = notes + ("|" + classifyCharterDutyLogManifestRes);
        long decodeCharterDutyLogBlockRes = VTSCharterDutyLogAdapter.decodeCharterDutyLogBlock("SECTOR");
        score += decodeCharterDutyLogBlockRes;
        long longestStreakCharterDutyLogHangarRes = VTSCharterDutyLogJob.longestStreakCharterDutyLogHangar(new ArrayList<>(List.of(52L, 16L, 65L, 35L, 83L)), 2780L);
        score += longestStreakCharterDutyLogHangarRes;
        String exportCharterDutyLogMealRes = VTSCharterDutyLogMapper.exportCharterDutyLogMeal(units * 2L + 33L, units * 3L + 5L);
        notes = notes + ("," + exportCharterDutyLogMealRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long nearestCharterDutyLogPointRes = VTSCharterDutyLog.nearestCharterDutyLogPoint(136L, new ArrayList<>(List.of(57L, 22L, 7L)));
        score += nearestCharterDutyLogPointRes;
        List<Long> chunkByLoadCharterDutyLogManifestRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogManifest(new ArrayList<>(List.of(units * 5L + 38L, units * 3L + 19L, units * 1L + 7L, units * 4L + 10L)), units * 6L + 4L);
        score += chunkByLoadCharterDutyLogManifestRes.size();
        List<Long> chunkByLoadCharterDutyLogCargoRes = VTSCharterDutyLogJob.chunkByLoadCharterDutyLogCargo(new ArrayList<>(List.of(89L, 58L, 16L)), 2040L);
        score += chunkByLoadCharterDutyLogCargoRes.size();
        String decideCharterDutyLogHoldMemberRes = VTSCharterDutyLogPolicy.decideCharterDutyLogHoldMember(2926L, 2919L, false);
        notes = notes + (";" + decideCharterDutyLogHoldMemberRes);
        double bagExcessFeeCharterDutyLogBoardingRes = VTSCharterDutyLogCalc.bagExcessFeeCharterDutyLogBoarding((double) units * 3.64 + 9.1, (double) units * 2.69 + 22.3, (double) units * 1.13 + 5.3, (double) units * 1.72 + 18.2);
        score += (long) bagExcessFeeCharterDutyLogBoardingRes;
        String negotiateCharterDutyLogFuelRes = VTSCharterDutyLogAdapter.negotiateCharterDutyLogFuel(1607L, "FARE");
        notes = notes + ("|" + negotiateCharterDutyLogFuelRes);
        long prorateCharterDutyLogDaysRes = VTSCharterDutyLog.prorateCharterDutyLogDays(units * 3L + 27L, units * 2L + 23L, units * 5L + 22L);
        score += prorateCharterDutyLogDaysRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterDutyLogGateRes = VTSCharterDutyLogMapper.viewCharterDutyLogGate(units * 7L + 26L, units * 2L + 12L, units * 6L + 8L);
        notes = notes + ("|" + viewCharterDutyLogGateRes);
        String trailCharterDutyLogRerouteRes = VTSCharterDutyLogAuditHook.trailCharterDutyLogReroute("ops", "batch", 1249L, 2513L);
        notes = notes + ("|" + trailCharterDutyLogRerouteRes);
        long penaltyCharterDutyLogDelayRes = VTSCharterDutyLog.penaltyCharterDutyLogDelay(units * 1L + 20L, units * 4L + 1L);
        score += penaltyCharterDutyLogDelayRes;
        String routeCharterDutyLogPalletMemberRes = VTSCharterDutyLogPolicy.routeCharterDutyLogPalletMember(units * 1L + 25L, units * 1L + 36L, (units % 2L) == 1L);
        notes = notes + ("/" + routeCharterDutyLogPalletMemberRes);
        String checkpointCharterDutyLogManifestRes = VTSCharterDutyLogAuditHook.checkpointCharterDutyLogManifest("batch", 2682L);
        notes = notes + ("|" + checkpointCharterDutyLogManifestRes);
        long spreadOfCharterDutyLogLoadRes = VTSCharterDutyLogJob.spreadOfCharterDutyLogLoad(new ArrayList<>(List.of(units * 7L + 17L, units * 9L + 14L, units * 1L + 14L, units * 6L + 19L, units * 4L + 18L)));
        score += spreadOfCharterDutyLogLoadRes;
        long vetCharterDutyLogUpliftMaskRes = VTSCharterDutyLogValidator.vetCharterDutyLogUpliftMask(535L, 589L, 766L);
        score += vetCharterDutyLogUpliftMaskRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterDutyLogGalleyRes = VTSCharterDutyLogJob.longestStreakCharterDutyLogGalley(new ArrayList<>(List.of(48L, 50L, 33L)), 1280L);
        score += longestStreakCharterDutyLogGalleyRes;
        long checkDigitCharterDutyLogRes = VTSCharterDutyLog.checkDigitCharterDutyLog(1045L);
        score += checkDigitCharterDutyLogRes;
        String validateCharterDutyLogHangarVerdictRes = VTSCharterDutyLogValidator.validateCharterDutyLogHangarVerdict(units * 2L + 26L, units * 8L + 29L);
        notes = notes + ("|" + validateCharterDutyLogHangarVerdictRes);
        String wrapCharterDutyLogMileageRes = VTSCharterDutyLogAdapter.wrapCharterDutyLogMileage("??", 2216L);
        notes = notes + (";" + wrapCharterDutyLogMileageRes);
        long absorbCharterDutyLogBoardingAmountRes = VTSCharterDutyLogHandler.absorbCharterDutyLogBoardingAmount("slot", units * 4L + 5L, units * 5L + 12L);
        score += absorbCharterDutyLogBoardingAmountRes;
        List<Long> allocateCharterDutyLogRes = VTSCharterDutyLog.allocateCharterDutyLog(2296L, new ArrayList<>(List.of(35L, 13L, 73L)));
        score += allocateCharterDutyLogRes.size();
        long longestStreakCharterDutyLogLoadRes = VTSCharterDutyLogJob.longestStreakCharterDutyLogLoad(new ArrayList<>(List.of(29L, 59L, 45L)), 1675L);
        score += longestStreakCharterDutyLogLoadRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCharterDutyLogRes = VTSCharterDutyLog.rankCharterDutyLog(units * 3L + 3L, units * 6L + 1L, units * 3L + 11L, (units % 2L) == 0L);
        score += rankCharterDutyLogRes;
        String classifyCharterDutyLogSlottingMemberRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogSlottingMember(units * 4L + 40L, units * 7L + 1L, (units % 2L) == 0L);
        notes = notes + ("/" + classifyCharterDutyLogSlottingMemberRes);
        List<Long> tallyBandsCharterDutyLogUpliftRes = VTSCharterDutyLogJob.tallyBandsCharterDutyLogUplift(new ArrayList<>(List.of(units * 3L + 18L, units * 6L + 37L, units * 6L + 4L, units * 8L + 23L)));
        score += tallyBandsCharterDutyLogUpliftRes.size();
        String calendarCharterDutyLogRes = VTSCharterDutyLog.calendarCharterDutyLog(313L, 4L);
        notes = notes + (";" + calendarCharterDutyLogRes);
        long validateCharterDutyLogMealErrorsRes = VTSCharterDutyLogValidator.validateCharterDutyLogMealErrors(units * 7L + 7L, units * 1L + 20L);
        score += validateCharterDutyLogMealErrorsRes;
        long inspectCharterDutyLogHoldMaskRes = VTSCharterDutyLogValidator.inspectCharterDutyLogHoldMask(571L, 2299L);
        score += inspectCharterDutyLogHoldMaskRes;
        long screenCharterDutyLogBeltErrorsRes = VTSCharterDutyLogValidator.screenCharterDutyLogBeltErrors(2482L, 192L);
        score += screenCharterDutyLogBeltErrorsRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterDutyLog review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCharterDutyLogRes = VTSCharterDutyLog.trimmedAverageCharterDutyLog(new ArrayList<>(List.of(54L, 69L, 79L, 53L)), new ArrayList<>(List.of(60L, 76L, 44L)));
        score += trimmedAverageCharterDutyLogRes;
        long longestStreakCharterDutyLogLoungeRes = VTSCharterDutyLogJob.longestStreakCharterDutyLogLounge(new ArrayList<>(List.of(units * 6L + 26L, units * 6L + 38L, units * 9L + 34L, units * 9L + 32L)), units * 3L + 21L);
        score += longestStreakCharterDutyLogLoungeRes;
        String classifyCharterDutyLogFareLadderRes = VTSCharterDutyLogPolicy.classifyCharterDutyLogFareLadder(446L, 2540L);
        notes = notes + ("/" + classifyCharterDutyLogFareLadderRes);
        String inspectCharterDutyLogPushbackNotesRes = VTSCharterDutyLogValidator.inspectCharterDutyLogPushbackNotes(1238L, 1451L);
        notes = notes + ("," + inspectCharterDutyLogPushbackNotesRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterDutyLog(String caseId, long units) {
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
