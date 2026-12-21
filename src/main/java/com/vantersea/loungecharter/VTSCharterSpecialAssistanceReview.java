package com.vantersea.loungecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterSpecialAssistance: runs every rule and layer of the entity in steps. */
public final class VTSCharterSpecialAssistanceReview {
    private VTSCharterSpecialAssistanceReview() {}

    // CharterSpecialAssistance review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterSpecialAssistanceCrewScoreRes = VTSCharterSpecialAssistancePolicy.judgeCharterSpecialAssistanceCrewScore(units * 1L + 23L, units * 7L + 27L, units * 1L + 23L);
        notes = notes + (";" + judgeCharterSpecialAssistanceCrewScoreRes);
        long delayCharterSpecialAssistanceRetryRes = VTSCharterSpecialAssistance.delayCharterSpecialAssistanceRetry(1738L, 524L, 1610L);
        score += delayCharterSpecialAssistanceRetryRes;
        long sampledSumCharterSpecialAssistanceSlottingRes = VTSCharterSpecialAssistanceJob.sampledSumCharterSpecialAssistanceSlotting(new ArrayList<>(List.of(units * 2L + 11L, units * 9L + 30L, units * 4L + 31L, units * 3L + 14L, units * 5L + 14L)));
        score += sampledSumCharterSpecialAssistanceSlottingRes;
        long collapseRepeatsCharterSpecialAssistanceDispatchRes = VTSCharterSpecialAssistanceJob.collapseRepeatsCharterSpecialAssistanceDispatch(new ArrayList<>(List.of(units * 5L + 14L, units * 1L + 16L, units * 3L + 8L)));
        score += collapseRepeatsCharterSpecialAssistanceDispatchRes;
        boolean absorbCharterSpecialAssistanceHoldAcceptsRes = VTSCharterSpecialAssistanceHandler.absorbCharterSpecialAssistanceHoldAccepts("lounge", 2796L, 2645L);
        if (absorbCharterSpecialAssistanceHoldAcceptsRes) score += 2L;
        String encodeCharterSpecialAssistanceTailBlockRes = VTSCharterSpecialAssistanceAdapter.encodeCharterSpecialAssistanceTailBlock(2356L);
        notes = notes + ("/" + encodeCharterSpecialAssistanceTailBlockRes);
        String respondCharterSpecialAssistanceSlottingStrictRes = VTSCharterSpecialAssistanceHandler.respondCharterSpecialAssistanceSlottingStrict("assign", 2538L, 38L);
        notes = notes + (";" + respondCharterSpecialAssistanceSlottingStrictRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterSpecialAssistancePaxRes = VTSCharterSpecialAssistanceMapper.viewCharterSpecialAssistancePax("B2", units * 2L + 34L);
        notes = notes + ("," + viewCharterSpecialAssistancePaxRes);
        long cappedAverageCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.cappedAverageCharterSpecialAssistance(new ArrayList<>(List.of(44L, 46L, 54L, 52L)), new ArrayList<>(List.of(83L, 12L, 15L)));
        score += cappedAverageCharterSpecialAssistanceRes;
        String validateCharterSpecialAssistanceMileageNotesRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceMileageNotes(1260L, 1259L);
        notes = notes + ("/" + validateCharterSpecialAssistanceMileageNotesRes);
        String respondCharterSpecialAssistanceDispatchStrictRes = VTSCharterSpecialAssistanceHandler.respondCharterSpecialAssistanceDispatchStrict("slotting", 1635L, 28L);
        notes = notes + ("|" + respondCharterSpecialAssistanceDispatchStrictRes);
        String digestCharterSpecialAssistanceConnectRes = VTSCharterSpecialAssistanceMapper.digestCharterSpecialAssistanceConnect("B2", units * 4L + 17L);
        notes = notes + (";" + digestCharterSpecialAssistanceConnectRes);
        long nextOpenDayCharterSpecialAssistanceCouponRes = VTSCharterSpecialAssistanceSchedule.nextOpenDayCharterSpecialAssistanceCoupon(units * 3L + 31L, new ArrayList<>(List.of(units * 6L + 23L, units * 7L + 6L, units * 1L + 26L, units * 5L + 30L, units * 6L + 24L)));
        score += nextOpenDayCharterSpecialAssistanceCouponRes;
        String severityCharterSpecialAssistanceGalleyRes = VTSCharterSpecialAssistanceAuditHook.severityCharterSpecialAssistanceGalley(caseId + "-d", units * 6L + 8L, units * 6L + 37L);
        notes = notes + ("," + severityCharterSpecialAssistanceGalleyRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterSpecialAssistanceUpgradeRes = VTSCharterSpecialAssistanceJob.collapseRepeatsCharterSpecialAssistanceUpgrade(new ArrayList<>(List.of(units * 9L + 6L, units * 5L + 30L, units * 7L + 29L, units * 4L + 39L)));
        score += collapseRepeatsCharterSpecialAssistanceUpgradeRes;
        String encodeCharterSpecialAssistanceTailRes = VTSCharterSpecialAssistanceAdapter.encodeCharterSpecialAssistanceTail(421L);
        notes = notes + ("/" + encodeCharterSpecialAssistanceTailRes);
        String exportCharterSpecialAssistanceHangarRes = VTSCharterSpecialAssistanceMapper.exportCharterSpecialAssistanceHangar(units * 8L + 2L, "B2", (units % 2L) == 0L);
        notes = notes + ("/" + exportCharterSpecialAssistanceHangarRes);
        long runningBalanceCharterSpecialAssistanceCabinRes = VTSCharterSpecialAssistanceJob.runningBalanceCharterSpecialAssistanceCabin(new ArrayList<>(List.of(units * 6L + 29L, units * 5L + 21L, units * 2L + 21L, units * 7L + 36L, units * 7L + 36L)), units * 7L + 8L);
        score += runningBalanceCharterSpecialAssistanceCabinRes;
        long decodeCharterSpecialAssistanceUpliftRes = VTSCharterSpecialAssistanceAdapter.decodeCharterSpecialAssistanceUplift("GALLEY");
        score += decodeCharterSpecialAssistanceUpliftRes;
        String encodeCharterSpecialAssistanceConnectRes = VTSCharterSpecialAssistanceAdapter.encodeCharterSpecialAssistanceConnect(807L);
        notes = notes + ("," + encodeCharterSpecialAssistanceConnectRes);
        String snapshotCharterSpecialAssistanceSlottingRes = VTSCharterSpecialAssistanceMapper.snapshotCharterSpecialAssistanceSlotting((units % 2L) == 0L, "B2");
        notes = notes + ("/" + snapshotCharterSpecialAssistanceSlottingRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.countOverCharterSpecialAssistance(new ArrayList<>(List.of(87L, 15L, 79L)), 966L);
        score += countOverCharterSpecialAssistanceRes;
        String gradeCharterSpecialAssistanceHoldRes = VTSCharterSpecialAssistancePolicy.gradeCharterSpecialAssistanceHold(2326L, 237L, 1273L);
        notes = notes + ("/" + gradeCharterSpecialAssistanceHoldRes);
        String windowForCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.windowForCharterSpecialAssistance(611L, 0L);
        notes = notes + ("/" + windowForCharterSpecialAssistanceRes);
        String reactCharterSpecialAssistanceRerouteRes = VTSCharterSpecialAssistanceHandler.reactCharterSpecialAssistanceReroute("crew", units * 6L + 11L);
        notes = notes + ("|" + reactCharterSpecialAssistanceRerouteRes);
        String judgeCharterSpecialAssistanceFareScoreRes = VTSCharterSpecialAssistancePolicy.judgeCharterSpecialAssistanceFareScore(2842L, 1487L, 884L);
        notes = notes + ("/" + judgeCharterSpecialAssistanceFareScoreRes);
        String classifyCharterSpecialAssistanceLoadRes = VTSCharterSpecialAssistance.classifyCharterSpecialAssistanceLoad((double) units * 1.76 + 23.2, (double) units * 3.87 + 21.2, (double) units * 3.74 + 29.8);
        notes = notes + ("," + classifyCharterSpecialAssistanceLoadRes);
        List<Long> chunkByLoadCharterSpecialAssistanceApronRes = VTSCharterSpecialAssistanceJob.chunkByLoadCharterSpecialAssistanceApron(new ArrayList<>(List.of(80L, 23L, 47L)), 1130L);
        score += chunkByLoadCharterSpecialAssistanceApronRes.size();
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterSpecialAssistanceOutlookRes = VTSCharterSpecialAssistance.trendCharterSpecialAssistanceOutlook(new ArrayList<>(List.of(57L, 83L, 78L, 88L, 78L)), 2953L);
        score += trendCharterSpecialAssistanceOutlookRes;
        double yieldPerMileCharterSpecialAssistanceFareRes = VTSCharterSpecialAssistanceCalc.yieldPerMileCharterSpecialAssistanceFare((double) units * 0.86 + 1.4, (double) units * 0.8 + 7.7);
        score += (long) yieldPerMileCharterSpecialAssistanceFareRes;
        long respondCharterSpecialAssistanceRadarWeightRes = VTSCharterSpecialAssistanceHandler.respondCharterSpecialAssistanceRadarWeight("hangar", 226L, 632L);
        score += respondCharterSpecialAssistanceRadarWeightRes;
        long netDifferenceCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.netDifferenceCharterSpecialAssistance(new ArrayList<>(List.of(units * 5L + 14L, units * 2L + 9L, units * 1L + 27L)), new ArrayList<>(List.of(units * 1L + 2L, units * 7L + 34L, units * 6L + 25L, units * 2L + 16L)), units * 7L + 28L);
        score += netDifferenceCharterSpecialAssistanceRes;
        boolean inspectCharterSpecialAssistanceLoungeRes = VTSCharterSpecialAssistanceValidator.inspectCharterSpecialAssistanceLounge(52L, 1008L);
        if (inspectCharterSpecialAssistanceLoungeRes) score += 3L;
        long longestStreakCharterSpecialAssistanceTailRes = VTSCharterSpecialAssistanceJob.longestStreakCharterSpecialAssistanceTail(new ArrayList<>(List.of(42L, 42L, 33L)), 1388L);
        score += longestStreakCharterSpecialAssistanceTailRes;
        String severityCharterSpecialAssistanceSlotRes = VTSCharterSpecialAssistanceAuditHook.severityCharterSpecialAssistanceSlot(caseId + "-d", units * 9L + 20L, units * 7L + 12L);
        notes = notes + ("/" + severityCharterSpecialAssistanceSlotRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterSpecialAssistanceBlockRes = VTSCharterSpecialAssistanceAdapter.negotiateCharterSpecialAssistanceBlock(2034L, "HOLD");
        notes = notes + ("|" + negotiateCharterSpecialAssistanceBlockRes);
        boolean vetCharterSpecialAssistanceApronOkRes = VTSCharterSpecialAssistanceValidator.vetCharterSpecialAssistanceApronOk(2249L, 575L);
        if (vetCharterSpecialAssistanceApronOkRes) score += 3L;
        long runningBalanceCharterSpecialAssistancePaxRes = VTSCharterSpecialAssistanceJob.runningBalanceCharterSpecialAssistancePax(new ArrayList<>(List.of(units * 3L + 2L, units * 2L + 18L, units * 9L + 38L, units * 7L + 27L)), units * 5L + 18L);
        score += runningBalanceCharterSpecialAssistancePaxRes;
        String viewCharterSpecialAssistanceFareRes = VTSCharterSpecialAssistanceMapper.viewCharterSpecialAssistanceFare((units % 2L) == 0L, units * 1L + 14L, "");
        notes = notes + ("/" + viewCharterSpecialAssistanceFareRes);
        String vetCharterSpecialAssistanceUpgradeNotesRes = VTSCharterSpecialAssistanceValidator.vetCharterSpecialAssistanceUpgradeNotes(units * 4L + 39L, units * 1L + 30L);
        notes = notes + (";" + vetCharterSpecialAssistanceUpgradeNotesRes);
        String wrapCharterSpecialAssistanceMealRes = VTSCharterSpecialAssistanceAdapter.wrapCharterSpecialAssistanceMeal("CONNECT", 1034L);
        notes = notes + ("|" + wrapCharterSpecialAssistanceMealRes);
        long runningBalanceCharterSpecialAssistanceKioskRes = VTSCharterSpecialAssistanceJob.runningBalanceCharterSpecialAssistanceKiosk(new ArrayList<>(List.of(units * 8L + 12L, units * 9L + 21L, units * 2L + 27L, units * 8L + 3L)), units * 2L + 7L);
        score += runningBalanceCharterSpecialAssistanceKioskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterSpecialAssistancePalletRes = VTSCharterSpecialAssistanceAdapter.wrapCharterSpecialAssistancePallet("CARGO", units * 4L + 30L);
        notes = notes + (";" + wrapCharterSpecialAssistancePalletRes);
        long decodeCharterSpecialAssistanceManifestRes = VTSCharterSpecialAssistanceAdapter.decodeCharterSpecialAssistanceManifest("MANIFEST");
        score += decodeCharterSpecialAssistanceManifestRes;
        long envelopeSumCharterSpecialAssistanceDispatchRes = VTSCharterSpecialAssistanceAdapter.envelopeSumCharterSpecialAssistanceDispatch(new ArrayList<>(List.of(33L, 20L, 12L, 69L, 69L)));
        score += envelopeSumCharterSpecialAssistanceDispatchRes;
        boolean inspectCharterSpecialAssistanceRerouteOkRes = VTSCharterSpecialAssistanceValidator.inspectCharterSpecialAssistanceRerouteOk(2686L, 76L);
        if (inspectCharterSpecialAssistanceRerouteOkRes) score += 1L;
        String validateCharterSpecialAssistanceSlottingVerdictRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceSlottingVerdict(1620L, 756L);
        notes = notes + ("|" + validateCharterSpecialAssistanceSlottingVerdictRes);
        double yieldPerMileCharterSpecialAssistanceBeltRes = VTSCharterSpecialAssistanceCalc.yieldPerMileCharterSpecialAssistanceBelt((double) units * 2.42 + 24.6, (double) units * 3.11 + 1.5);
        score += (long) yieldPerMileCharterSpecialAssistanceBeltRes;
        double crewDutyHoursCharterSpecialAssistanceBagRes = VTSCharterSpecialAssistanceCalc.crewDutyHoursCharterSpecialAssistanceBag((double) units * 1.29 + 16.8, (double) units * 1.35 + 15.5, (double) units * 2.27 + 14.7);
        score += (long) crewDutyHoursCharterSpecialAssistanceBagRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterSpecialAssistanceWeatherRes = VTSCharterSpecialAssistanceMapper.summaryCharterSpecialAssistanceWeather("B2", (units % 2L) == 0L);
        notes = notes + ("," + summaryCharterSpecialAssistanceWeatherRes);
        long missedRunsCharterSpecialAssistanceDispatchRes = VTSCharterSpecialAssistanceSchedule.missedRunsCharterSpecialAssistanceDispatch(units * 2L + 12L, units * 7L + 6L);
        score += missedRunsCharterSpecialAssistanceDispatchRes;
        String stampCharterSpecialAssistanceTaxiRes = VTSCharterSpecialAssistanceAuditHook.stampCharterSpecialAssistanceTaxi("batch", "agent", 1789L, 565L);
        notes = notes + ("|" + stampCharterSpecialAssistanceTaxiRes);
        List<Long> chunkByLoadCharterSpecialAssistanceRadarRes = VTSCharterSpecialAssistanceJob.chunkByLoadCharterSpecialAssistanceRadar(new ArrayList<>(List.of(units * 1L + 40L, units * 8L + 18L, units * 7L + 31L, units * 2L + 16L, units * 4L + 20L)), units * 1L + 19L);
        score += chunkByLoadCharterSpecialAssistanceRadarRes.size();
        long bandIndexCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.bandIndexCharterSpecialAssistance(1788L, new ArrayList<>(List.of(73L, 55L, 70L)));
        score += bandIndexCharterSpecialAssistanceRes;
        String wrapCharterSpecialAssistanceSlottingRes = VTSCharterSpecialAssistanceAdapter.wrapCharterSpecialAssistanceSlotting("CABIN", 890L);
        notes = notes + (";" + wrapCharterSpecialAssistanceSlottingRes);
        String labelCharterSpecialAssistanceFuelRes = VTSCharterSpecialAssistanceMapper.labelCharterSpecialAssistanceFuel(units * 1L + 12L, (units % 2L) == 0L);
        notes = notes + ("|" + labelCharterSpecialAssistanceFuelRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterSpecialAssistanceHoldRes = VTSCharterSpecialAssistanceMapper.viewCharterSpecialAssistanceHold((units % 2L) == 1L, "A1");
        notes = notes + ("," + viewCharterSpecialAssistanceHoldRes);
        long longestStreakCharterSpecialAssistanceKioskRes = VTSCharterSpecialAssistanceJob.longestStreakCharterSpecialAssistanceKiosk(new ArrayList<>(List.of(69L, 28L, 78L, 59L)), 1573L);
        score += longestStreakCharterSpecialAssistanceKioskRes;
        String routeCharterSpecialAssistanceRadarScoreRes = VTSCharterSpecialAssistancePolicy.routeCharterSpecialAssistanceRadarScore(1283L, 1203L, 1285L);
        notes = notes + ("/" + routeCharterSpecialAssistanceRadarScoreRes);
        String trailCharterSpecialAssistanceRerouteRes = VTSCharterSpecialAssistanceAuditHook.trailCharterSpecialAssistanceReroute(caseId + "-c", caseId + "-d", units * 7L + 31L, units * 7L + 39L);
        notes = notes + ("|" + trailCharterSpecialAssistanceRerouteRes);
        List<Long> tallyBandsCharterSpecialAssistancePaxRes = VTSCharterSpecialAssistanceJob.tallyBandsCharterSpecialAssistancePax(new ArrayList<>(List.of(units * 3L + 1L, units * 5L + 22L, units * 3L + 24L)));
        score += tallyBandsCharterSpecialAssistancePaxRes.size();
        boolean checkCharterSpecialAssistanceRampOkRes = VTSCharterSpecialAssistanceValidator.checkCharterSpecialAssistanceRampOk(units * 6L + 27L, units * 3L + 38L);
        if (checkCharterSpecialAssistanceRampOkRes) score += 2L;
        String stampCharterSpecialAssistanceDispatchRes = VTSCharterSpecialAssistanceAuditHook.stampCharterSpecialAssistanceDispatch("agent", "ops", 338L, 89L);
        notes = notes + ("/" + stampCharterSpecialAssistanceDispatchRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.trimmedAverageCharterSpecialAssistance(new ArrayList<>(List.of(48L, 2L, 52L, 23L)), new ArrayList<>(List.of(6L, 61L, 85L, 72L)));
        score += trimmedAverageCharterSpecialAssistanceRes;
        String classifyCharterSpecialAssistanceDeiceMemberRes = VTSCharterSpecialAssistancePolicy.classifyCharterSpecialAssistanceDeiceMember(units * 7L + 13L, units * 6L + 11L, (units % 2L) == 1L);
        notes = notes + ("/" + classifyCharterSpecialAssistanceDeiceMemberRes);
        long dominantCharterSpecialAssistanceLineRes = VTSCharterSpecialAssistance.dominantCharterSpecialAssistanceLine(new ArrayList<>(List.of(76L, 41L, 16L, 76L)), new ArrayList<>(List.of(62L, 43L, 42L, 31L)));
        score += dominantCharterSpecialAssistanceLineRes;
        String validateCharterSpecialAssistanceMileageVerdictRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceMileageVerdict(units * 8L + 32L, units * 8L + 34L);
        notes = notes + (";" + validateCharterSpecialAssistanceMileageVerdictRes);
        String checkCharterSpecialAssistanceWeatherNotesRes = VTSCharterSpecialAssistanceValidator.checkCharterSpecialAssistanceWeatherNotes(1903L, 1251L);
        notes = notes + ("|" + checkCharterSpecialAssistanceWeatherNotesRes);
        long nextOpenDayCharterSpecialAssistanceKioskRes = VTSCharterSpecialAssistanceSchedule.nextOpenDayCharterSpecialAssistanceKiosk(1628L, new ArrayList<>(List.of(39L, 17L, 31L, 52L)));
        score += nextOpenDayCharterSpecialAssistanceKioskRes;
        double crewDutyHoursCharterSpecialAssistanceApronRes = VTSCharterSpecialAssistanceCalc.crewDutyHoursCharterSpecialAssistanceApron((double) units * 1.13 + 26.7, (double) units * 3.93 + 21.4, (double) units * 3.18 + 6.1);
        score += (long) crewDutyHoursCharterSpecialAssistanceApronRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterSpecialAssistanceRampRes = VTSCharterSpecialAssistanceSchedule.isDueCharterSpecialAssistanceRamp(2944L, 2066L, 847L);
        if (isDueCharterSpecialAssistanceRampRes) score += 9L;
        long unmatchedCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.unmatchedCharterSpecialAssistance(new ArrayList<>(List.of(units * 4L + 30L, units * 8L + 34L, units * 5L + 4L)), new ArrayList<>(List.of(units * 7L + 13L, units * 9L + 6L, units * 8L + 40L, units * 1L + 1L, units * 8L + 39L)), units * 2L + 7L);
        score += unmatchedCharterSpecialAssistanceRes;
        long spreadOfCharterSpecialAssistanceMealRes = VTSCharterSpecialAssistanceJob.spreadOfCharterSpecialAssistanceMeal(new ArrayList<>(List.of(units * 9L + 22L, units * 1L + 39L, units * 5L + 4L)));
        score += spreadOfCharterSpecialAssistanceMealRes;
        String wrapCharterSpecialAssistanceHoldRes = VTSCharterSpecialAssistanceAdapter.wrapCharterSpecialAssistanceHold("KIOSK", units * 5L + 34L);
        notes = notes + ("|" + wrapCharterSpecialAssistanceHoldRes);
        long bestOfferCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.bestOfferCharterSpecialAssistance(units * 2L + 36L, units * 5L + 28L, (units % 2L) == 1L);
        score += bestOfferCharterSpecialAssistanceRes;
        long windowCharterSpecialAssistanceMeanRes = VTSCharterSpecialAssistance.windowCharterSpecialAssistanceMean(new ArrayList<>(List.of(units * 3L + 37L, units * 7L + 19L, units * 3L + 33L)), units * 7L + 34L);
        score += windowCharterSpecialAssistanceMeanRes;
        String calendarCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.calendarCharterSpecialAssistance(1260L, 0L);
        notes = notes + ("," + calendarCharterSpecialAssistanceRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterSpecialAssistanceSlottingTreeRes = VTSCharterSpecialAssistancePolicy.rateCharterSpecialAssistanceSlottingTree(units * 5L + 18L, units * 6L + 34L, units * 9L + 19L);
        notes = notes + (";" + rateCharterSpecialAssistanceSlottingTreeRes);
        String trailCharterSpecialAssistanceCouponRes = VTSCharterSpecialAssistanceAuditHook.trailCharterSpecialAssistanceCoupon(caseId + "-d", caseId + "-b", units * 2L + 37L, units * 5L + 35L);
        notes = notes + ("/" + trailCharterSpecialAssistanceCouponRes);
        String validateCharterSpecialAssistanceFuelVerdictRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceFuelVerdict(699L, 1639L);
        notes = notes + ("|" + validateCharterSpecialAssistanceFuelVerdictRes);
        String judgeCharterSpecialAssistanceCargoTreeRes = VTSCharterSpecialAssistancePolicy.judgeCharterSpecialAssistanceCargoTree(1923L, 1467L, 479L);
        notes = notes + ("/" + judgeCharterSpecialAssistanceCargoTreeRes);
        boolean receiveCharterSpecialAssistanceSlottingAcceptsRes = VTSCharterSpecialAssistanceHandler.receiveCharterSpecialAssistanceSlottingAccepts("turn", 551L, 1265L);
        if (receiveCharterSpecialAssistanceSlottingAcceptsRes) score += 7L;
        long nextRunCharterSpecialAssistanceCabinRes = VTSCharterSpecialAssistanceSchedule.nextRunCharterSpecialAssistanceCabin(2194L);
        score += nextRunCharterSpecialAssistanceCabinRes;
        long validateCharterSpecialAssistanceGalleyMaskRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceGalleyMask(1051L, 37L);
        score += validateCharterSpecialAssistanceGalleyMaskRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterSpecialAssistanceCabinRes = VTSCharterSpecialAssistanceSchedule.nextOpenDayCharterSpecialAssistanceCabin(units * 8L + 25L, new ArrayList<>(List.of(units * 9L + 9L, units * 1L + 38L, units * 2L + 37L, units * 3L + 40L)));
        score += nextOpenDayCharterSpecialAssistanceCabinRes;
        String handleCharterSpecialAssistanceTurnRes = VTSCharterSpecialAssistanceHandler.handleCharterSpecialAssistanceTurn("load", 541L);
        notes = notes + ("," + handleCharterSpecialAssistanceTurnRes);
        long headroomCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.headroomCharterSpecialAssistance(units * 8L + 36L, units * 9L + 37L);
        score += headroomCharterSpecialAssistanceRes;
        long interpolateCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.interpolateCharterSpecialAssistance(128L);
        score += interpolateCharterSpecialAssistanceRes;
        long backoffCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.backoffCharterSpecialAssistance(2388L, 2764L, 788L);
        score += backoffCharterSpecialAssistanceRes;
        String vetCharterSpecialAssistanceHoldVerdictRes = VTSCharterSpecialAssistanceValidator.vetCharterSpecialAssistanceHoldVerdict(units * 5L + 5L, units * 7L + 25L);
        notes = notes + ("/" + vetCharterSpecialAssistanceHoldVerdictRes);
        long accrueLateCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.accrueLateCharterSpecialAssistance(units * 8L + 3L, units * 3L + 16L);
        score += accrueLateCharterSpecialAssistanceRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterSpecialAssistanceCargoRes = VTSCharterSpecialAssistanceHandler.absorbCharterSpecialAssistanceCargo("assign", units * 5L + 31L);
        notes = notes + ("|" + absorbCharterSpecialAssistanceCargoRes);
        String labelCharterSpecialAssistanceBlockRes = VTSCharterSpecialAssistanceMapper.labelCharterSpecialAssistanceBlock((units % 2L) == 0L, units * 8L + 5L);
        notes = notes + ("/" + labelCharterSpecialAssistanceBlockRes);
        long receiveCharterSpecialAssistanceLoadWeightRes = VTSCharterSpecialAssistanceHandler.receiveCharterSpecialAssistanceLoadWeight("escort", 1720L, 2221L);
        score += receiveCharterSpecialAssistanceLoadWeightRes;
        String auditCharterSpecialAssistanceLoungeRes = VTSCharterSpecialAssistanceAuditHook.auditCharterSpecialAssistanceLounge(caseId + "-a", caseId + "-a", units * 2L + 12L, units * 2L + 23L);
        notes = notes + ("/" + auditCharterSpecialAssistanceLoungeRes);
        String stampCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.stampCharterSpecialAssistance("agent", "ops", 1145L, 1315L);
        notes = notes + ("," + stampCharterSpecialAssistanceRes);
        List<Long> tallyBandsCharterSpecialAssistanceUpgradeRes = VTSCharterSpecialAssistanceJob.tallyBandsCharterSpecialAssistanceUpgrade(new ArrayList<>(List.of(units * 8L + 28L, units * 8L + 7L, units * 6L + 6L, units * 1L + 29L)));
        score += tallyBandsCharterSpecialAssistanceUpgradeRes.size();
        long nextOpenDayCharterSpecialAssistanceTaxiRes = VTSCharterSpecialAssistanceSchedule.nextOpenDayCharterSpecialAssistanceTaxi(1838L, new ArrayList<>(List.of(46L, 78L, 55L)));
        score += nextOpenDayCharterSpecialAssistanceTaxiRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterSpecialAssistanceCrewRes = VTSCharterSpecialAssistanceAdapter.encodeCharterSpecialAssistanceCrew(1817L);
        notes = notes + ("," + encodeCharterSpecialAssistanceCrewRes);
        double tripFuelKgCharterSpecialAssistanceGateRes = VTSCharterSpecialAssistanceCalc.tripFuelKgCharterSpecialAssistanceGate((double) units * 3.01 + 22.6, (double) units * 1.05 + 5.7, (double) units * 2.81 + 5.8, (double) units * 0.6 + 28.5);
        score += (long) tripFuelKgCharterSpecialAssistanceGateRes;
        long apportionCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.apportionCharterSpecialAssistance(2229L, 2946L, 2984L);
        score += apportionCharterSpecialAssistanceRes;
        String routeCharterSpecialAssistanceCrewTreeRes = VTSCharterSpecialAssistancePolicy.routeCharterSpecialAssistanceCrewTree(units * 8L + 35L, units * 7L + 6L, units * 2L + 21L);
        notes = notes + ("|" + routeCharterSpecialAssistanceCrewTreeRes);
        long longestStreakCharterSpecialAssistanceRadarRes = VTSCharterSpecialAssistanceJob.longestStreakCharterSpecialAssistanceRadar(new ArrayList<>(List.of(37L, 41L, 79L)), 1703L);
        score += longestStreakCharterSpecialAssistanceRadarRes;
        boolean screenCharterSpecialAssistanceMileageOkRes = VTSCharterSpecialAssistanceValidator.screenCharterSpecialAssistanceMileageOk(units * 9L + 22L, units * 4L + 31L);
        if (screenCharterSpecialAssistanceMileageOkRes) score += 4L;
        long modularCharterSpecialAssistanceKeyRes = VTSCharterSpecialAssistance.modularCharterSpecialAssistanceKey(1602L);
        score += modularCharterSpecialAssistanceKeyRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCharterSpecialAssistanceCouponVerdictRes = VTSCharterSpecialAssistanceValidator.inspectCharterSpecialAssistanceCouponVerdict(units * 3L + 32L, units * 5L + 12L);
        notes = notes + ("," + inspectCharterSpecialAssistanceCouponVerdictRes);
        long nearestCharterSpecialAssistancePointRes = VTSCharterSpecialAssistance.nearestCharterSpecialAssistancePoint(351L, new ArrayList<>(List.of(8L, 78L, 35L, 62L)));
        score += nearestCharterSpecialAssistancePointRes;
        String gradeCharterSpecialAssistanceDeiceTreeRes = VTSCharterSpecialAssistancePolicy.gradeCharterSpecialAssistanceDeiceTree(units * 1L + 5L, units * 9L + 2L, units * 4L + 12L);
        notes = notes + ("," + gradeCharterSpecialAssistanceDeiceTreeRes);
        long tallyCharterSpecialAssistanceBagFactorRes = VTSCharterSpecialAssistance.tallyCharterSpecialAssistanceBagFactor(units * 1L + 8L);
        score += tallyCharterSpecialAssistanceBagFactorRes;
        double loadFactorPctCharterSpecialAssistanceLoungeRes = VTSCharterSpecialAssistanceCalc.loadFactorPctCharterSpecialAssistanceLounge((double) units * 1.9 + 6.8, (double) units * 1.6 + 10.6);
        score += (long) loadFactorPctCharterSpecialAssistanceLoungeRes;
        long luhnCharterSpecialAssistanceReferenceRes = VTSCharterSpecialAssistance.luhnCharterSpecialAssistanceReference(units * 9L + 26L);
        score += luhnCharterSpecialAssistanceReferenceRes;
        long scoreCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.scoreCharterSpecialAssistance(1384L, 763L, 1626L, false);
        score += scoreCharterSpecialAssistanceRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterSpecialAssistancePalletRes = VTSCharterSpecialAssistanceJob.spreadOfCharterSpecialAssistancePallet(new ArrayList<>(List.of(units * 5L + 22L, units * 4L + 21L, units * 7L + 39L)));
        score += spreadOfCharterSpecialAssistancePalletRes;
        long batchCountCharterSpecialAssistanceFuelRes = VTSCharterSpecialAssistanceJob.batchCountCharterSpecialAssistanceFuel(new ArrayList<>(List.of(6L, 42L, 64L, 35L, 37L)), 255L);
        score += batchCountCharterSpecialAssistanceFuelRes;
        List<Long> rationCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.rationCharterSpecialAssistance(new ArrayList<>(List.of(73L, 41L, 67L, 7L)), 78L);
        score += rationCharterSpecialAssistanceRes.size();
        long sampledSumCharterSpecialAssistanceMileageRes = VTSCharterSpecialAssistanceJob.sampledSumCharterSpecialAssistanceMileage(new ArrayList<>(List.of(units * 4L + 15L, units * 5L + 23L, units * 4L + 11L)));
        score += sampledSumCharterSpecialAssistanceMileageRes;
        double tripFuelKgCharterSpecialAssistanceFareRes = VTSCharterSpecialAssistanceCalc.tripFuelKgCharterSpecialAssistanceFare((double) units * 0.73 + 8.5, (double) units * 2.41 + 18.7, (double) units * 3.2 + 1.4, (double) units * 2.25 + 25.0);
        score += (long) tripFuelKgCharterSpecialAssistanceFareRes;
        String validateCharterSpecialAssistanceConnectNotesRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceConnectNotes(2658L, 2870L);
        notes = notes + ("/" + validateCharterSpecialAssistanceConnectNotesRes);
        String wrapCharterSpecialAssistanceSlotRes = VTSCharterSpecialAssistanceAdapter.wrapCharterSpecialAssistanceSlot("MEAL", units * 3L + 33L);
        notes = notes + ("/" + wrapCharterSpecialAssistanceSlotRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.trailCharterSpecialAssistance(caseId + "-c", caseId + "-b", units * 3L + 40L, units * 4L + 1L);
        notes = notes + ("|" + trailCharterSpecialAssistanceRes);
        String judgeCharterSpecialAssistanceCrewMemberRes = VTSCharterSpecialAssistancePolicy.judgeCharterSpecialAssistanceCrewMember(2467L, 957L, true);
        notes = notes + ("," + judgeCharterSpecialAssistanceCrewMemberRes);
        List<Long> spreadCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.spreadCharterSpecialAssistance(402L, new ArrayList<>(List.of(5L, 67L, 63L, 79L, 58L)));
        score += spreadCharterSpecialAssistanceRes.size();
        double deiceFluidLitresCharterSpecialAssistanceBlockRes = VTSCharterSpecialAssistanceCalc.deiceFluidLitresCharterSpecialAssistanceBlock((double) units * 0.5 + 1.3, (double) units * 3.2 + 8.4, (double) units * 2.3 + 6.0);
        score += (long) deiceFluidLitresCharterSpecialAssistanceBlockRes;
        String windowNowCharterSpecialAssistanceBagRes = VTSCharterSpecialAssistanceSchedule.windowNowCharterSpecialAssistanceBag(units * 9L + 40L, units * 1L + 14L);
        notes = notes + ("," + windowNowCharterSpecialAssistanceBagRes);
        String screenCharterSpecialAssistanceRampVerdictRes = VTSCharterSpecialAssistanceValidator.screenCharterSpecialAssistanceRampVerdict(units * 5L + 31L, units * 4L + 36L);
        notes = notes + (";" + screenCharterSpecialAssistanceRampVerdictRes);
        String trailCharterSpecialAssistanceUpgradeRes = VTSCharterSpecialAssistanceAuditHook.trailCharterSpecialAssistanceUpgrade(caseId + "-a", caseId + "-b", units * 1L + 31L, units * 1L + 32L);
        notes = notes + ("," + trailCharterSpecialAssistanceUpgradeRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterSpecialAssistancePaxMemberRes = VTSCharterSpecialAssistancePolicy.decideCharterSpecialAssistancePaxMember(2483L, 1460L, true);
        notes = notes + ("|" + decideCharterSpecialAssistancePaxMemberRes);
        long missedRunsCharterSpecialAssistanceTurnRes = VTSCharterSpecialAssistanceSchedule.missedRunsCharterSpecialAssistanceTurn(2105L, 1336L);
        score += missedRunsCharterSpecialAssistanceTurnRes;
        double deiceFluidLitresCharterSpecialAssistanceFuelRes = VTSCharterSpecialAssistanceCalc.deiceFluidLitresCharterSpecialAssistanceFuel((double) units * 1.85 + 18.1, (double) units * 0.9 + 6.3, (double) units * 2.27 + 20.3);
        score += (long) deiceFluidLitresCharterSpecialAssistanceFuelRes;
        String summaryCharterSpecialAssistanceGalleyRes = VTSCharterSpecialAssistanceMapper.summaryCharterSpecialAssistanceGalley((units % 2L) == 1L, units * 6L + 25L, "B2");
        notes = notes + ("|" + summaryCharterSpecialAssistanceGalleyRes);
        long compoundCharterSpecialAssistancePenaltyRes = VTSCharterSpecialAssistance.compoundCharterSpecialAssistancePenalty(units * 4L + 5L, units * 8L + 9L);
        score += compoundCharterSpecialAssistancePenaltyRes;
        double crewDutyHoursCharterSpecialAssistanceConnectRes = VTSCharterSpecialAssistanceCalc.crewDutyHoursCharterSpecialAssistanceConnect((double) units * 1.41 + 11.8, (double) units * 3.87 + 10.9, (double) units * 0.74 + 2.9);
        score += (long) crewDutyHoursCharterSpecialAssistanceConnectRes;
        long weighCharterSpecialAssistanceAgingRes = VTSCharterSpecialAssistance.weighCharterSpecialAssistanceAging(1127L, 2998L);
        score += weighCharterSpecialAssistanceAgingRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterSpecialAssistanceWeatherRes = VTSCharterSpecialAssistanceAdapter.decodeCharterSpecialAssistanceWeather("REROUTE");
        score += decodeCharterSpecialAssistanceWeatherRes;
        long checkDigitCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.checkDigitCharterSpecialAssistance(1054L);
        score += checkDigitCharterSpecialAssistanceRes;
        String viewCharterSpecialAssistanceManifestRes = VTSCharterSpecialAssistanceMapper.viewCharterSpecialAssistanceManifest(units * 7L + 36L, (units % 2L) == 1L);
        notes = notes + (";" + viewCharterSpecialAssistanceManifestRes);
        long priceCharterSpecialAssistanceTailRateRes = VTSCharterSpecialAssistance.priceCharterSpecialAssistanceTailRate(779L);
        score += priceCharterSpecialAssistanceTailRateRes;
        String routeCharterSpecialAssistanceStandScoreRes = VTSCharterSpecialAssistancePolicy.routeCharterSpecialAssistanceStandScore(488L, 531L, 1261L);
        notes = notes + ("/" + routeCharterSpecialAssistanceStandScoreRes);
        boolean validateCharterSpecialAssistanceGateOkRes = VTSCharterSpecialAssistanceValidator.validateCharterSpecialAssistanceGateOk(1690L, 2630L);
        if (validateCharterSpecialAssistanceGateOkRes) score += 8L;
        long batchCountCharterSpecialAssistanceHangarRes = VTSCharterSpecialAssistanceJob.batchCountCharterSpecialAssistanceHangar(new ArrayList<>(List.of(67L, 64L, 63L, 62L, 57L)), 2913L);
        score += batchCountCharterSpecialAssistanceHangarRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterSpecialAssistanceLoadWeightApronRes = VTSCharterSpecialAssistanceHandler.receiveCharterSpecialAssistanceLoadWeightApron("assign", 1182L, 354L);
        score += receiveCharterSpecialAssistanceLoadWeightApronRes;
        long nextOpenDayCharterSpecialAssistanceLoadRes = VTSCharterSpecialAssistanceSchedule.nextOpenDayCharterSpecialAssistanceLoad(units * 4L + 18L, new ArrayList<>(List.of(units * 1L + 13L, units * 5L + 17L, units * 8L + 23L)));
        score += nextOpenDayCharterSpecialAssistanceLoadRes;
        double yieldPerMileCharterSpecialAssistanceWeatherRes = VTSCharterSpecialAssistanceCalc.yieldPerMileCharterSpecialAssistanceWeather((double) units * 1.72 + 2.1, (double) units * 3.44 + 24.8);
        score += (long) yieldPerMileCharterSpecialAssistanceWeatherRes;
        String decideCharterSpecialAssistanceMileageLadderRes = VTSCharterSpecialAssistancePolicy.decideCharterSpecialAssistanceMileageLadder(22L, 143L);
        notes = notes + ("," + decideCharterSpecialAssistanceMileageLadderRes);
        double turnBufferMinCharterSpecialAssistanceTowRes = VTSCharterSpecialAssistanceCalc.turnBufferMinCharterSpecialAssistanceTow((double) units * 1.5 + 18.3, (double) units * 3.76 + 20.4, (double) units * 1.98 + 25.2, (double) units * 1.73 + 6.5);
        score += (long) turnBufferMinCharterSpecialAssistanceTowRes;
        long respondCharterSpecialAssistanceSlottingWeightRes = VTSCharterSpecialAssistanceHandler.respondCharterSpecialAssistanceSlottingWeight("assign", 1883L, 1858L);
        score += respondCharterSpecialAssistanceSlottingWeightRes;
        long handleCharterSpecialAssistanceDispatchAmountRes = VTSCharterSpecialAssistanceHandler.handleCharterSpecialAssistanceDispatchAmount("load", 911L, 2964L);
        score += handleCharterSpecialAssistanceDispatchAmountRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSpecialAssistancePalletMemberRes = VTSCharterSpecialAssistancePolicy.classifyCharterSpecialAssistancePalletMember(940L, 1612L, true);
        notes = notes + ("|" + classifyCharterSpecialAssistancePalletMemberRes);
        String digestCharterSpecialAssistanceMealRes = VTSCharterSpecialAssistanceMapper.digestCharterSpecialAssistanceMeal("B2", units * 1L + 4L, (units % 2L) == 1L);
        notes = notes + (";" + digestCharterSpecialAssistanceMealRes);
        String windowNowCharterSpecialAssistanceTaxiRes = VTSCharterSpecialAssistanceSchedule.windowNowCharterSpecialAssistanceTaxi(units * 5L + 19L, units * 4L + 29L);
        notes = notes + ("/" + windowNowCharterSpecialAssistanceTaxiRes);
        long batchCountCharterSpecialAssistanceSlotRes = VTSCharterSpecialAssistanceJob.batchCountCharterSpecialAssistanceSlot(new ArrayList<>(List.of(22L, 5L, 46L, 4L, 19L)), 2281L);
        score += batchCountCharterSpecialAssistanceSlotRes;
        long excessCharterSpecialAssistanceManifestRes = VTSCharterSpecialAssistanceJob.excessCharterSpecialAssistanceManifest(new ArrayList<>(List.of(25L, 19L, 79L, 82L, 56L)), 1898L);
        score += excessCharterSpecialAssistanceManifestRes;
        long missedRunsCharterSpecialAssistanceRadarRes = VTSCharterSpecialAssistanceSchedule.missedRunsCharterSpecialAssistanceRadar(units * 7L + 8L, units * 1L + 40L);
        score += missedRunsCharterSpecialAssistanceRadarRes;
        String routeCharterSpecialAssistanceRampTreeRes = VTSCharterSpecialAssistancePolicy.routeCharterSpecialAssistanceRampTree(870L, 2673L, 2804L);
        notes = notes + ("," + routeCharterSpecialAssistanceRampTreeRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.hysteresisCharterSpecialAssistance(57L, "agent");
        notes = notes + ("," + hysteresisCharterSpecialAssistanceRes);
        long spreadOfCharterSpecialAssistanceTurnRes = VTSCharterSpecialAssistanceJob.spreadOfCharterSpecialAssistanceTurn(new ArrayList<>(List.of(45L, 8L, 2L, 16L)));
        score += spreadOfCharterSpecialAssistanceTurnRes;
        List<Long> tallyBandsCharterSpecialAssistanceCouponRes = VTSCharterSpecialAssistanceJob.tallyBandsCharterSpecialAssistanceCoupon(new ArrayList<>(List.of(units * 7L + 33L, units * 1L + 18L, units * 4L + 22L, units * 9L + 29L, units * 9L + 16L)));
        score += tallyBandsCharterSpecialAssistanceCouponRes.size();
        long approvalForCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.approvalForCharterSpecialAssistance(1023L, 1726L);
        score += approvalForCharterSpecialAssistanceRes;
        long smoothCharterSpecialAssistanceDemandRes = VTSCharterSpecialAssistance.smoothCharterSpecialAssistanceDemand(new ArrayList<>(List.of(2L, 24L, 27L, 82L)));
        score += smoothCharterSpecialAssistanceDemandRes;
        String absorbCharterSpecialAssistanceKioskRes = VTSCharterSpecialAssistanceHandler.absorbCharterSpecialAssistanceKiosk("escort", units * 5L + 16L);
        notes = notes + ("/" + absorbCharterSpecialAssistanceKioskRes);
        double reserveFuelKgCharterSpecialAssistanceTailRes = VTSCharterSpecialAssistanceCalc.reserveFuelKgCharterSpecialAssistanceTail((double) units * 2.28 + 7.3, (double) units * 1.61 + 5.7, (double) units * 1.82 + 17.9);
        score += (long) reserveFuelKgCharterSpecialAssistanceTailRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterSpecialAssistanceRadarRes = VTSCharterSpecialAssistanceCalc.loadFactorPctCharterSpecialAssistanceRadar((double) units * 0.76 + 21.2, (double) units * 3.17 + 12.1);
        score += (long) loadFactorPctCharterSpecialAssistanceRadarRes;
        long ladderCharterSpecialAssistanceChargeRes = VTSCharterSpecialAssistance.ladderCharterSpecialAssistanceCharge(units * 8L + 2L, units * 3L + 4L);
        score += ladderCharterSpecialAssistanceChargeRes;
        double loadFactorPctCharterSpecialAssistancePalletRes = VTSCharterSpecialAssistanceCalc.loadFactorPctCharterSpecialAssistancePallet((double) units * 1.05 + 21.3, (double) units * 3.17 + 29.3);
        score += (long) loadFactorPctCharterSpecialAssistancePalletRes;
        long receiveCharterSpecialAssistanceSlotWeightRes = VTSCharterSpecialAssistanceHandler.receiveCharterSpecialAssistanceSlotWeight("apron", 2324L, 2006L);
        score += receiveCharterSpecialAssistanceSlotWeightRes;
        long ageCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.ageCharterSpecialAssistance(1448L, 796L);
        score += ageCharterSpecialAssistanceRes;
        long freeUnitCharterSpecialAssistanceRes = VTSCharterSpecialAssistance.freeUnitCharterSpecialAssistance(2581L, 2150L);
        score += freeUnitCharterSpecialAssistanceRes;
        String gradeCharterSpecialAssistanceSlottingTreeRes = VTSCharterSpecialAssistancePolicy.gradeCharterSpecialAssistanceSlottingTree(units * 7L + 8L, units * 2L + 22L, units * 6L + 6L);
        notes = notes + ("/" + gradeCharterSpecialAssistanceSlottingTreeRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterSpecialAssistance review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCharterSpecialAssistanceHoldRes = VTSCharterSpecialAssistanceCalc.bagExcessFeeCharterSpecialAssistanceHold((double) units * 3.88 + 11.6, (double) units * 0.77 + 10.8, (double) units * 2.52 + 29.9, (double) units * 3.46 + 25.1);
        score += (long) bagExcessFeeCharterSpecialAssistanceHoldRes;
        double yieldPerMileCharterSpecialAssistancePushbackRes = VTSCharterSpecialAssistanceCalc.yieldPerMileCharterSpecialAssistancePushback((double) units * 3.36 + 12.5, (double) units * 0.81 + 18.0);
        score += (long) yieldPerMileCharterSpecialAssistancePushbackRes;
        long quoteCharterSpecialAssistanceTurnFactorRes = VTSCharterSpecialAssistance.quoteCharterSpecialAssistanceTurnFactor(1179L);
        score += quoteCharterSpecialAssistanceTurnFactorRes;
        String judgeCharterSpecialAssistanceDispatchScoreRes = VTSCharterSpecialAssistancePolicy.judgeCharterSpecialAssistanceDispatchScore(47L, 2386L, 238L);
        notes = notes + ("/" + judgeCharterSpecialAssistanceDispatchScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterSpecialAssistance(String caseId, long units) {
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
