package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterLostReport: runs every rule and layer of the entity in steps. */
public final class VTSCharterLostReportReview {
    private VTSCharterLostReportReview() {}

    // CharterLostReport review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterLostReportGalleyRes = VTSCharterLostReportValidator.validateCharterLostReportGalley(62L, 20L);
        if (validateCharterLostReportGalleyRes) score += 9L;
        long nextOpenDayCharterLostReportRampRes = VTSCharterLostReportSchedule.nextOpenDayCharterLostReportRamp(units * 8L + 34L, new ArrayList<>(List.of(units * 2L + 19L, units * 9L + 40L, units * 7L + 14L, units * 1L + 18L, units * 4L + 40L)));
        score += nextOpenDayCharterLostReportRampRes;
        List<Long> chunkByLoadCharterLostReportSlottingRes = VTSCharterLostReportJob.chunkByLoadCharterLostReportSlotting(new ArrayList<>(List.of(70L, 17L, 62L, 47L, 51L)), 2868L);
        score += chunkByLoadCharterLostReportSlottingRes.size();
        double loadFactorPctCharterLostReportWeatherRes = VTSCharterLostReportCalc.loadFactorPctCharterLostReportWeather((double) units * 1.97 + 11.6, (double) units * 1.21 + 1.5);
        score += (long) loadFactorPctCharterLostReportWeatherRes;
        String wrapCharterLostReportRerouteRes = VTSCharterLostReportAdapter.wrapCharterLostReportReroute("TAXI", units * 3L + 1L);
        notes = notes + ("," + wrapCharterLostReportRerouteRes);
        long reactCharterLostReportUpliftAmountRes = VTSCharterLostReportHandler.reactCharterLostReportUpliftAmount("found", 2988L, 256L);
        score += reactCharterLostReportUpliftAmountRes;
        long envelopeSumCharterLostReportDeiceRes = VTSCharterLostReportAdapter.envelopeSumCharterLostReportDeice(new ArrayList<>(List.of(units * 3L + 33L, units * 8L + 5L, units * 4L + 38L)));
        score += envelopeSumCharterLostReportDeiceRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterLostReportUpgradeNotesRes = VTSCharterLostReportValidator.vetCharterLostReportUpgradeNotes(434L, 1185L);
        notes = notes + ("|" + vetCharterLostReportUpgradeNotesRes);
        long nextOpenDayCharterLostReportWeatherRes = VTSCharterLostReportSchedule.nextOpenDayCharterLostReportWeather(units * 3L + 7L, new ArrayList<>(List.of(units * 4L + 9L, units * 2L + 6L, units * 6L + 40L, units * 5L + 18L)));
        score += nextOpenDayCharterLostReportWeatherRes;
        boolean respondCharterLostReportFuelAcceptsRes = VTSCharterLostReportHandler.respondCharterLostReportFuelAccepts("unknown", units * 7L + 4L, units * 3L + 30L);
        if (respondCharterLostReportFuelAcceptsRes) score += 9L;
        long reactCharterLostReportTurnAmountRes = VTSCharterLostReportHandler.reactCharterLostReportTurnAmount("unknown", 1256L, 1898L);
        score += reactCharterLostReportTurnAmountRes;
        String wrapCharterLostReportApronRes = VTSCharterLostReportAdapter.wrapCharterLostReportApron("CLOSED", 2782L);
        notes = notes + (";" + wrapCharterLostReportApronRes);
        String encodeCharterLostReportTurnRes = VTSCharterLostReportAdapter.encodeCharterLostReportTurn(1314L);
        notes = notes + ("," + encodeCharterLostReportTurnRes);
        long decodeCharterLostReportTowUpliftRes = VTSCharterLostReportAdapter.decodeCharterLostReportTowUplift("CABIN");
        score += decodeCharterLostReportTowUpliftRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalCharterLostReportRes = VTSCharterLostReport.routeApprovalCharterLostReport(144L, 941L);
        score += routeApprovalCharterLostReportRes;
        String decideCharterLostReportSlottingLadderRes = VTSCharterLostReportPolicy.decideCharterLostReportSlottingLadder(units * 8L + 11L, units * 9L + 8L);
        notes = notes + (";" + decideCharterLostReportSlottingLadderRes);
        long batchCountCharterLostReportManifestRes = VTSCharterLostReportJob.batchCountCharterLostReportManifest(new ArrayList<>(List.of(43L, 29L, 31L, 65L)), 904L);
        score += batchCountCharterLostReportManifestRes;
        String trailCharterLostReportRes = VTSCharterLostReport.trailCharterLostReport("ops", "batch", 126L, 926L);
        notes = notes + ("," + trailCharterLostReportRes);
        String windowNowCharterLostReportHoldRes = VTSCharterLostReportSchedule.windowNowCharterLostReportHold(units * 7L + 13L, units * 6L + 1L);
        notes = notes + (";" + windowNowCharterLostReportHoldRes);
        double takeoffMassKgCharterLostReportCargoRes = VTSCharterLostReportCalc.takeoffMassKgCharterLostReportCargo((double) units * 2.78 + 6.3, (double) units * 1.9 + 14.8, (double) units * 3.56 + 20.2, (double) units * 3.52 + 18.6);
        score += (long) takeoffMassKgCharterLostReportCargoRes;
        String viewCharterLostReportDispatchRes = VTSCharterLostReportMapper.viewCharterLostReportDispatch(units * 4L + 17L, units * 9L + 20L);
        notes = notes + ("," + viewCharterLostReportDispatchRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterLostReportSlottingRes = VTSCharterLostReportMapper.labelCharterLostReportSlotting(units * 8L + 14L, units * 4L + 35L);
        notes = notes + ("/" + labelCharterLostReportSlottingRes);
        String severityCharterLostReportSlotRes = VTSCharterLostReportAuditHook.severityCharterLostReportSlot(caseId + "-a", units * 1L + 3L, units * 9L + 27L);
        notes = notes + ("," + severityCharterLostReportSlotRes);
        String windowForCharterLostReportRes = VTSCharterLostReport.windowForCharterLostReport(units * 2L + 21L, units * 9L + 29L);
        notes = notes + ("/" + windowForCharterLostReportRes);
        long headroomCharterLostReportRes = VTSCharterLostReport.headroomCharterLostReport(1857L, 1684L);
        score += headroomCharterLostReportRes;
        String snapshotCharterLostReportMealRes = VTSCharterLostReportMapper.snapshotCharterLostReportMeal(units * 5L + 11L, units * 4L + 9L);
        notes = notes + (";" + snapshotCharterLostReportMealRes);
        long stepsPassedCharterLostReportRes = VTSCharterLostReport.stepsPassedCharterLostReport(units * 8L + 27L, new ArrayList<>(List.of(units * 5L + 11L, units * 3L + 28L, units * 1L + 19L, units * 6L + 4L)));
        score += stepsPassedCharterLostReportRes;
        long decodeCharterLostReportRadarRes = VTSCharterLostReportAdapter.decodeCharterLostReportRadar("BOARDING");
        score += decodeCharterLostReportRadarRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterLostReportMealRes = VTSCharterLostReportJob.spreadOfCharterLostReportMeal(new ArrayList<>(List.of(units * 8L + 9L, units * 9L + 20L, units * 6L + 30L)));
        score += spreadOfCharterLostReportMealRes;
        String viewCharterLostReportKioskRes = VTSCharterLostReportMapper.viewCharterLostReportKiosk(units * 2L + 4L, units * 2L + 25L);
        notes = notes + (";" + viewCharterLostReportKioskRes);
        String snapshotCharterLostReportHoldRes = VTSCharterLostReportMapper.snapshotCharterLostReportHold(units * 9L + 6L, units * 9L + 28L);
        notes = notes + ("/" + snapshotCharterLostReportHoldRes);
        String routeCharterLostReportHoldMemberRes = VTSCharterLostReportPolicy.routeCharterLostReportHoldMember(811L, 2363L, true);
        notes = notes + ("|" + routeCharterLostReportHoldMemberRes);
        boolean screenCharterLostReportGateOkRes = VTSCharterLostReportValidator.screenCharterLostReportGateOk(2608L, 1285L);
        if (screenCharterLostReportGateOkRes) score += 9L;
        long longestStreakCharterLostReportGalleyRes = VTSCharterLostReportJob.longestStreakCharterLostReportGalley(new ArrayList<>(List.of(units * 2L + 28L, units * 7L + 35L, units * 1L + 33L, units * 1L + 14L)), units * 8L + 35L);
        score += longestStreakCharterLostReportGalleyRes;
        boolean flagRepeatCharterLostReportRes = VTSCharterLostReport.flagRepeatCharterLostReport(new ArrayList<>(List.of(units * 1L + 13L, units * 8L + 36L, units * 1L + 8L, units * 6L + 7L, units * 8L + 40L)), units * 8L + 23L, units * 6L + 23L);
        if (flagRepeatCharterLostReportRes) score += 9L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterLostReportSlotRes = VTSCharterLostReportSchedule.nextOpenDayCharterLostReportSlot(1344L, new ArrayList<>(List.of(54L, 59L, 26L, 80L, 28L)));
        score += nextOpenDayCharterLostReportSlotRes;
        long checkCharterLostReportSlotMaskRes = VTSCharterLostReportValidator.checkCharterLostReportSlotMask(911L, 2466L);
        score += checkCharterLostReportSlotMaskRes;
        double crewDutyHoursCharterLostReportMealRes = VTSCharterLostReportCalc.crewDutyHoursCharterLostReportMeal((double) units * 1.69 + 28.7, (double) units * 2.42 + 23.1, (double) units * 1.76 + 29.5);
        score += (long) crewDutyHoursCharterLostReportMealRes;
        long respondCharterLostReportApronAmountRes = VTSCharterLostReportHandler.respondCharterLostReportApronAmount("radar", 974L, 1641L);
        score += respondCharterLostReportApronAmountRes;
        String classifyCharterLostReportCrewLadderRes = VTSCharterLostReportPolicy.classifyCharterLostReportCrewLadder(units * 6L + 25L, units * 2L + 28L);
        notes = notes + ("/" + classifyCharterLostReportCrewLadderRes);
        long excessCharterLostReportRampRes = VTSCharterLostReportJob.excessCharterLostReportRamp(new ArrayList<>(List.of(units * 9L + 8L, units * 3L + 9L, units * 2L + 28L, units * 8L + 8L)), units * 9L + 1L);
        score += excessCharterLostReportRampRes;
        long apportionCharterLostReportRes = VTSCharterLostReport.apportionCharterLostReport(873L, 1774L, 2645L);
        score += apportionCharterLostReportRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterLostReportLoungeRes = VTSCharterLostReportCalc.tripFuelKgCharterLostReportLounge((double) units * 2.19 + 6.6, (double) units * 3.29 + 19.3, (double) units * 0.66 + 18.4, (double) units * 3.37 + 9.0);
        score += (long) tripFuelKgCharterLostReportLoungeRes;
        String gaugeCharterLostReportFillRes = VTSCharterLostReport.gaugeCharterLostReportFill(units * 5L + 3L, units * 8L + 22L);
        notes = notes + ("/" + gaugeCharterLostReportFillRes);
        long modularCharterLostReportKeyRes = VTSCharterLostReport.modularCharterLostReportKey(23L);
        score += modularCharterLostReportKeyRes;
        long screenCharterLostReportMealErrorsRes = VTSCharterLostReportValidator.screenCharterLostReportMealErrors(363L, 2979L);
        score += screenCharterLostReportMealErrorsRes;
        String encodeCharterLostReportBeltRes = VTSCharterLostReportAdapter.encodeCharterLostReportBelt(1177L);
        notes = notes + ("," + encodeCharterLostReportBeltRes);
        double crewDutyHoursCharterLostReportDeiceRes = VTSCharterLostReportCalc.crewDutyHoursCharterLostReportDeice((double) units * 2.56 + 16.6, (double) units * 1.18 + 3.7, (double) units * 1.11 + 14.2);
        score += (long) crewDutyHoursCharterLostReportDeiceRes;
        long validateCharterLostReportGalleyErrorsRes = VTSCharterLostReportValidator.validateCharterLostReportGalleyErrors(units * 5L + 40L, units * 3L + 14L);
        score += validateCharterLostReportGalleyErrorsRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterLostReportBagRes = VTSCharterLostReportSchedule.windowNowCharterLostReportBag(units * 3L + 14L, units * 7L + 3L);
        notes = notes + ("/" + windowNowCharterLostReportBagRes);
        long longestStreakCharterLostReportHoldRes = VTSCharterLostReportJob.longestStreakCharterLostReportHold(new ArrayList<>(List.of(77L, 84L, 60L)), 1277L);
        score += longestStreakCharterLostReportHoldRes;
        String encodeCharterLostReportMealRes = VTSCharterLostReportAdapter.encodeCharterLostReportMeal(units * 8L + 25L);
        notes = notes + ("/" + encodeCharterLostReportMealRes);
        long quoteCharterLostReportReportRateRes = VTSCharterLostReport.quoteCharterLostReportReportRate(units * 3L + 22L);
        score += quoteCharterLostReportReportRateRes;
        String rateCharterLostReportFareMemberRes = VTSCharterLostReportPolicy.rateCharterLostReportFareMember(1257L, 2904L, true);
        notes = notes + (";" + rateCharterLostReportFareMemberRes);
        String encodeCharterLostReportCabinRes = VTSCharterLostReportAdapter.encodeCharterLostReportCabin(units * 9L + 21L);
        notes = notes + ("/" + encodeCharterLostReportCabinRes);
        String classifyCharterLostReportLoadRes = VTSCharterLostReport.classifyCharterLostReportLoad((double) units * 1.25 + 25.5, (double) units * 2.66 + 17.2, (double) units * 3.73 + 23.2);
        notes = notes + ("|" + classifyCharterLostReportLoadRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterLostReportMileageOkRes = VTSCharterLostReportValidator.checkCharterLostReportMileageOk(2265L, 1196L);
        if (checkCharterLostReportMileageOkRes) score += 6L;
        double delayCompensationCharterLostReportDispatchRes = VTSCharterLostReportCalc.delayCompensationCharterLostReportDispatch((double) units * 3.55 + 25.9, (double) units * 3.89 + 1.6, (double) units * 1.66 + 11.8, (double) units * 0.93 + 26.7, (double) units * 3.79 + 5.2);
        score += (long) delayCompensationCharterLostReportDispatchRes;
        long cappedAverageCharterLostReportRes = VTSCharterLostReport.cappedAverageCharterLostReport(new ArrayList<>(List.of(7L, 16L, 51L, 27L, 45L)), new ArrayList<>(List.of(9L, 65L, 56L)));
        score += cappedAverageCharterLostReportRes;
        boolean enforceCharterLostReportLimitRes = VTSCharterLostReport.enforceCharterLostReportLimit(47.8, 88.4, 86.9);
        if (enforceCharterLostReportLimitRes) score += 1L;
        String checkpointCharterLostReportTowRes = VTSCharterLostReportAuditHook.checkpointCharterLostReportTow("desk", 2583L);
        notes = notes + ("|" + checkpointCharterLostReportTowRes);
        String labelCharterLostReportCrewRes = VTSCharterLostReportMapper.labelCharterLostReportCrew(units * 4L + 22L, units * 2L + 15L);
        notes = notes + (";" + labelCharterLostReportCrewRes);
        List<Long> spreadCharterLostReportRes = VTSCharterLostReport.spreadCharterLostReport(2357L, new ArrayList<>(List.of(64L, 10L, 81L, 87L, 49L)));
        score += spreadCharterLostReportRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterLostReportRes = VTSCharterLostReport.parityCharterLostReport(units * 7L + 13L);
        score += parityCharterLostReportRes;
        String auditCharterLostReportRes = VTSCharterLostReport.auditCharterLostReport("batch", "ops", 2690L, 1896L);
        notes = notes + ("/" + auditCharterLostReportRes);
        long batchCountCharterLostReportRerouteRes = VTSCharterLostReportJob.batchCountCharterLostReportReroute(new ArrayList<>(List.of(32L, 47L, 36L, 15L, 41L)), 762L);
        score += batchCountCharterLostReportRerouteRes;
        String summaryCharterLostReportPaxRes = VTSCharterLostReportMapper.summaryCharterLostReportPax(units * 6L + 20L, units * 7L + 13L);
        notes = notes + ("," + summaryCharterLostReportPaxRes);
        String snapshotCharterLostReportRadarRes = VTSCharterLostReportMapper.snapshotCharterLostReportRadar(units * 3L + 1L, units * 6L + 6L);
        notes = notes + ("|" + snapshotCharterLostReportRadarRes);
        double turnBufferMinCharterLostReportManifestRes = VTSCharterLostReportCalc.turnBufferMinCharterLostReportManifest((double) units * 0.71 + 10.4, (double) units * 3.22 + 9.0, (double) units * 0.83 + 10.1, (double) units * 3.29 + 7.8);
        score += (long) turnBufferMinCharterLostReportManifestRes;
        String rateCharterLostReportUpliftTreeRes = VTSCharterLostReportPolicy.rateCharterLostReportUpliftTree(units * 2L + 39L, units * 8L + 15L, units * 3L + 15L);
        notes = notes + (";" + rateCharterLostReportUpliftTreeRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterLostReportTaxiRes = VTSCharterLostReportJob.sampledSumCharterLostReportTaxi(new ArrayList<>(List.of(units * 6L + 32L, units * 2L + 31L, units * 5L + 24L, units * 5L + 3L)));
        score += sampledSumCharterLostReportTaxiRes;
        List<Long> rationCharterLostReportRes = VTSCharterLostReport.rationCharterLostReport(new ArrayList<>(List.of(37L, 16L, 37L, 77L, 24L)), 671L);
        score += rationCharterLostReportRes.size();
        long sampledSumCharterLostReportPalletRes = VTSCharterLostReportJob.sampledSumCharterLostReportPallet(new ArrayList<>(List.of(units * 8L + 30L, units * 3L + 33L, units * 5L + 3L, units * 6L + 13L)));
        score += sampledSumCharterLostReportPalletRes;
        String validateCharterLostReportDeiceVerdictRes = VTSCharterLostReportValidator.validateCharterLostReportDeiceVerdict(707L, 1040L);
        notes = notes + ("|" + validateCharterLostReportDeiceVerdictRes);
        String routeCharterLostReportSlotMemberRes = VTSCharterLostReportPolicy.routeCharterLostReportSlotMember(192L, 1214L, false);
        notes = notes + ("," + routeCharterLostReportSlotMemberRes);
        long excessCharterLostReportTowRes = VTSCharterLostReportJob.excessCharterLostReportTow(new ArrayList<>(List.of(units * 3L + 36L, units * 2L + 14L, units * 9L + 4L, units * 5L + 28L, units * 3L + 14L)), units * 3L + 10L);
        score += excessCharterLostReportTowRes;
        String routeCharterLostReportSlottingScoreRes = VTSCharterLostReportPolicy.routeCharterLostReportSlottingScore(units * 9L + 37L, units * 4L + 38L, units * 1L + 26L);
        notes = notes + (";" + routeCharterLostReportSlottingScoreRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterLostReportConnectRes = VTSCharterLostReportCalc.reserveFuelKgCharterLostReportConnect((double) units * 3.03 + 16.5, (double) units * 3.46 + 4.6, (double) units * 0.65 + 2.1);
        score += (long) reserveFuelKgCharterLostReportConnectRes;
        String negotiateCharterLostReportFareRes = VTSCharterLostReportAdapter.negotiateCharterLostReportFare(1850L, "PAX");
        notes = notes + ("|" + negotiateCharterLostReportFareRes);
        long bucketCharterLostReportRes = VTSCharterLostReport.bucketCharterLostReport(units * 1L + 4L, units * 3L + 7L);
        score += bucketCharterLostReportRes;
        double loadFactorPctCharterLostReportPaxRes = VTSCharterLostReportCalc.loadFactorPctCharterLostReportPax((double) units * 1.6 + 23.2, (double) units * 2.98 + 9.0);
        score += (long) loadFactorPctCharterLostReportPaxRes;
        String handleCharterLostReportFareRes = VTSCharterLostReportHandler.handleCharterLostReportFare("found", 1751L);
        notes = notes + ("|" + handleCharterLostReportFareRes);
        String routeCharterLostReportFuelScoreRes = VTSCharterLostReportPolicy.routeCharterLostReportFuelScore(2128L, 34L, 2428L);
        notes = notes + ("," + routeCharterLostReportFuelScoreRes);
        long batchCountCharterLostReportBoardingRes = VTSCharterLostReportJob.batchCountCharterLostReportBoarding(new ArrayList<>(List.of(17L, 24L, 84L, 4L, 90L)), 1823L);
        score += batchCountCharterLostReportBoardingRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterLostReportRadarMaskRes = VTSCharterLostReportValidator.vetCharterLostReportRadarMask(units * 8L + 35L, units * 3L + 34L);
        score += vetCharterLostReportRadarMaskRes;
        String rateCharterLostReportFuelMemberRes = VTSCharterLostReportPolicy.rateCharterLostReportFuelMember(units * 8L + 39L, units * 4L + 15L, (units % 2L) == 0L);
        notes = notes + ("," + rateCharterLostReportFuelMemberRes);
        String summaryCharterLostReportRadarRes = VTSCharterLostReportMapper.summaryCharterLostReportRadar(units * 9L + 15L, units * 5L + 38L);
        notes = notes + (";" + summaryCharterLostReportRadarRes);
        long sampledSumCharterLostReportSectorRes = VTSCharterLostReportJob.sampledSumCharterLostReportSector(new ArrayList<>(List.of(62L, 67L, 81L, 13L, 2L)));
        score += sampledSumCharterLostReportSectorRes;
        String gradeCharterLostReportTaxiScoreRes = VTSCharterLostReportPolicy.gradeCharterLostReportTaxiScore(units * 3L + 39L, units * 6L + 34L, units * 4L + 28L);
        notes = notes + (";" + gradeCharterLostReportTaxiScoreRes);
        long nextRunCharterLostReportRadarRes = VTSCharterLostReportSchedule.nextRunCharterLostReportRadar(units * 1L + 2L);
        score += nextRunCharterLostReportRadarRes;
        long scoreCharterLostReportRes = VTSCharterLostReport.scoreCharterLostReport(1599L, 60L, 227L, false);
        score += scoreCharterLostReportRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterLostReportPaxTreeRes = VTSCharterLostReportPolicy.judgeCharterLostReportPaxTree(696L, 515L, 180L);
        notes = notes + (";" + judgeCharterLostReportPaxTreeRes);
        String checkCharterLostReportApronNotesRes = VTSCharterLostReportValidator.checkCharterLostReportApronNotes(1128L, 488L);
        notes = notes + (";" + checkCharterLostReportApronNotesRes);
        String receiveCharterLostReportManifestStrictRes = VTSCharterLostReportHandler.receiveCharterLostReportManifestStrict("weather", 513L, 24L);
        notes = notes + ("/" + receiveCharterLostReportManifestStrictRes);
        String gradeCharterLostReportRerouteLadderRes = VTSCharterLostReportPolicy.gradeCharterLostReportRerouteLadder(units * 8L + 25L, units * 3L + 37L);
        notes = notes + (";" + gradeCharterLostReportRerouteLadderRes);
        long bandIndexCharterLostReportRes = VTSCharterLostReport.bandIndexCharterLostReport(2617L, new ArrayList<>(List.of(19L, 62L, 33L, 7L)));
        score += bandIndexCharterLostReportRes;
        boolean isDueCharterLostReportMealRes = VTSCharterLostReportSchedule.isDueCharterLostReportMeal(301L, 2791L, 1996L);
        if (isDueCharterLostReportMealRes) score += 8L;
        long sampledSumCharterLostReportBeltRes = VTSCharterLostReportJob.sampledSumCharterLostReportBelt(new ArrayList<>(List.of(units * 7L + 3L, units * 7L + 32L, units * 2L + 11L, units * 4L + 5L)));
        score += sampledSumCharterLostReportBeltRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterLostReportRadarRes = VTSCharterLostReportAuditHook.stampCharterLostReportRadar("batch", "desk", 418L, 1882L);
        notes = notes + ("," + stampCharterLostReportRadarRes);
        long nextOpenDayCharterLostReportDispatchRes = VTSCharterLostReportSchedule.nextOpenDayCharterLostReportDispatch(571L, new ArrayList<>(List.of(23L, 4L, 39L, 23L)));
        score += nextOpenDayCharterLostReportDispatchRes;
        String gradeCharterLostReportHangarLadderRes = VTSCharterLostReportPolicy.gradeCharterLostReportHangarLadder(1205L, 2333L);
        notes = notes + ("," + gradeCharterLostReportHangarLadderRes);
        long nextOpenDayCharterLostReportCargoRes = VTSCharterLostReportSchedule.nextOpenDayCharterLostReportCargo(units * 3L + 38L, new ArrayList<>(List.of(units * 5L + 6L, units * 5L + 27L, units * 1L + 19L, units * 3L + 32L)));
        score += nextOpenDayCharterLostReportCargoRes;
        long freeUnitCharterLostReportRes = VTSCharterLostReport.freeUnitCharterLostReport(units * 9L + 29L, units * 4L + 38L);
        score += freeUnitCharterLostReportRes;
        String severityCharterLostReportCabinRes = VTSCharterLostReportAuditHook.severityCharterLostReportCabin("desk", 2773L, 1079L);
        notes = notes + (";" + severityCharterLostReportCabinRes);
        double delayCompensationCharterLostReportBlockRes = VTSCharterLostReportCalc.delayCompensationCharterLostReportBlock((double) units * 0.69 + 28.7, (double) units * 3.27 + 5.1, (double) units * 1.31 + 26.0, (double) units * 2.65 + 2.8, (double) units * 2.07 + 2.9);
        score += (long) delayCompensationCharterLostReportBlockRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long forecastCharterLostReportRecentRes = VTSCharterLostReport.forecastCharterLostReportRecent(new ArrayList<>(List.of(66L, 50L, 36L)));
        score += forecastCharterLostReportRecentRes;
        double takeoffMassKgCharterLostReportPaxRes = VTSCharterLostReportCalc.takeoffMassKgCharterLostReportPax((double) units * 2.22 + 23.1, (double) units * 0.81 + 27.9, (double) units * 1.09 + 8.9, (double) units * 2.69 + 8.4);
        score += (long) takeoffMassKgCharterLostReportPaxRes;
        String respondCharterLostReportCargoStrictRes = VTSCharterLostReportHandler.respondCharterLostReportCargoStrict("fuel", 2570L, 54L);
        notes = notes + (";" + respondCharterLostReportCargoStrictRes);
        long longestStreakCharterLostReportCabinRes = VTSCharterLostReportJob.longestStreakCharterLostReportCabin(new ArrayList<>(List.of(units * 5L + 18L, units * 7L + 32L, units * 5L + 2L, units * 6L + 21L, units * 4L + 31L)), units * 2L + 28L);
        score += longestStreakCharterLostReportCabinRes;
        long longestStreakCharterLostReportDispatchRes = VTSCharterLostReportJob.longestStreakCharterLostReportDispatch(new ArrayList<>(List.of(units * 8L + 29L, units * 3L + 17L, units * 4L + 13L)), units * 7L + 18L);
        score += longestStreakCharterLostReportDispatchRes;
        String inspectCharterLostReportTaxiVerdictRes = VTSCharterLostReportValidator.inspectCharterLostReportTaxiVerdict(64L, 766L);
        notes = notes + (";" + inspectCharterLostReportTaxiVerdictRes);
        String labelCharterLostReportRerouteRes = VTSCharterLostReportMapper.labelCharterLostReportReroute(units * 8L + 14L, units * 1L + 39L);
        notes = notes + ("," + labelCharterLostReportRerouteRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterLostReportRerouteErrorsRes = VTSCharterLostReportValidator.vetCharterLostReportRerouteErrors(2328L, 608L);
        score += vetCharterLostReportRerouteErrorsRes;
        long longestStreakCharterLostReportDispatchBlockRes = VTSCharterLostReportJob.longestStreakCharterLostReportDispatchBlock(new ArrayList<>(List.of(37L, 71L, 79L, 33L, 75L)), 353L);
        score += longestStreakCharterLostReportDispatchBlockRes;
        long delayCharterLostReportRetryRes = VTSCharterLostReport.delayCharterLostReportRetry(971L, 2558L, 2008L);
        score += delayCharterLostReportRetryRes;
        double yieldPerMileCharterLostReportCouponRes = VTSCharterLostReportCalc.yieldPerMileCharterLostReportCoupon((double) units * 2.67 + 26.8, (double) units * 3.48 + 3.1);
        score += (long) yieldPerMileCharterLostReportCouponRes;
        long receiveCharterLostReportRadarAmountRes = VTSCharterLostReportHandler.receiveCharterLostReportRadarAmount("meal", units * 4L + 11L, units * 9L + 14L);
        score += receiveCharterLostReportRadarAmountRes;
        String wrapCharterLostReportCrewRes = VTSCharterLostReportAdapter.wrapCharterLostReportCrew("DISPATCH", 1868L);
        notes = notes + (";" + wrapCharterLostReportCrewRes);
        long averageCharterLostReportWeightedRes = VTSCharterLostReport.averageCharterLostReportWeighted(new ArrayList<>(List.of(23L, 35L, 8L, 4L, 4L)), new ArrayList<>(List.of(46L, 40L, 55L, 76L, 22L)));
        score += averageCharterLostReportWeightedRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterLostReportStandWeightRes = VTSCharterLostReportHandler.reactCharterLostReportStandWeight("unknown", units * 3L + 12L, units * 5L + 19L);
        score += reactCharterLostReportStandWeightRes;
        String routeCharterLostReportBoardingScoreRes = VTSCharterLostReportPolicy.routeCharterLostReportBoardingScore(1351L, 2835L, 1167L);
        notes = notes + ("/" + routeCharterLostReportBoardingScoreRes);
        long compoundCharterLostReportPenaltyRes = VTSCharterLostReport.compoundCharterLostReportPenalty(367L, 1093L);
        score += compoundCharterLostReportPenaltyRes;
        long dominantCharterLostReportLineRes = VTSCharterLostReport.dominantCharterLostReportLine(new ArrayList<>(List.of(units * 4L + 17L, units * 5L + 7L, units * 2L + 27L)), new ArrayList<>(List.of(units * 8L + 11L, units * 6L + 16L, units * 4L + 37L, units * 1L + 16L, units * 9L + 34L)));
        score += dominantCharterLostReportLineRes;
        double deiceFluidLitresCharterLostReportHoldRes = VTSCharterLostReportCalc.deiceFluidLitresCharterLostReportHold((double) units * 3.59 + 2.5, (double) units * 3.19 + 14.0, (double) units * 2.55 + 25.4);
        score += (long) deiceFluidLitresCharterLostReportHoldRes;
        long escalateCharterLostReportRes = VTSCharterLostReport.escalateCharterLostReport(2783L, 10L);
        score += escalateCharterLostReportRes;
        long decodeCharterLostReportCabinRes = VTSCharterLostReportAdapter.decodeCharterLostReportCabin("LOAD");
        score += decodeCharterLostReportCabinRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterLostReportTaxiMaskRes = VTSCharterLostReportValidator.checkCharterLostReportTaxiMask(2875L, 476L);
        score += checkCharterLostReportTaxiMaskRes;
        long sampledSumCharterLostReportTailRes = VTSCharterLostReportJob.sampledSumCharterLostReportTail(new ArrayList<>(List.of(units * 8L + 13L, units * 2L + 14L, units * 9L + 13L)));
        score += sampledSumCharterLostReportTailRes;
        String labelCharterLostReportMileageRes = VTSCharterLostReportMapper.labelCharterLostReportMileage(units * 8L + 20L, units * 1L + 11L);
        notes = notes + ("|" + labelCharterLostReportMileageRes);
        long longestStreakCharterLostReportCargoRes = VTSCharterLostReportJob.longestStreakCharterLostReportCargo(new ArrayList<>(List.of(87L, 65L, 21L, 28L, 20L)), 1905L);
        score += longestStreakCharterLostReportCargoRes;
        long missedRunsCharterLostReportUpgradeRes = VTSCharterLostReportSchedule.missedRunsCharterLostReportUpgrade(2488L, 2843L);
        score += missedRunsCharterLostReportUpgradeRes;
        long checkCharterLostReportRampMaskRes = VTSCharterLostReportValidator.checkCharterLostReportRampMask(2004L, 2696L);
        score += checkCharterLostReportRampMaskRes;
        String routeCharterLostReportMealRes = VTSCharterLostReportPolicy.routeCharterLostReportMeal(2702L, 898L, 2400L);
        notes = notes + ("/" + routeCharterLostReportMealRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCharterLostReportConnectAcceptsRes = VTSCharterLostReportHandler.receiveCharterLostReportConnectAccepts("unknown", units * 4L + 5L, units * 2L + 5L);
        if (receiveCharterLostReportConnectAcceptsRes) score += 8L;
        long decodeCharterLostReportRerouteRes = VTSCharterLostReportAdapter.decodeCharterLostReportReroute("MILEAGE");
        score += decodeCharterLostReportRerouteRes;
        long excessCharterLostReportTurnRes = VTSCharterLostReportJob.excessCharterLostReportTurn(new ArrayList<>(List.of(87L, 16L, 78L)), 353L);
        score += excessCharterLostReportTurnRes;
        long countOverCharterLostReportRes = VTSCharterLostReport.countOverCharterLostReport(new ArrayList<>(List.of(62L, 1L, 72L, 48L, 73L)), 797L);
        score += countOverCharterLostReportRes;
        double takeoffMassKgCharterLostReportMileageRes = VTSCharterLostReportCalc.takeoffMassKgCharterLostReportMileage((double) units * 3.77 + 12.6, (double) units * 3.41 + 21.0, (double) units * 1.74 + 16.5, (double) units * 2.22 + 6.9);
        score += (long) takeoffMassKgCharterLostReportMileageRes;
        String checkpointCharterLostReportMealRes = VTSCharterLostReportAuditHook.checkpointCharterLostReportMeal("ops", 784L);
        notes = notes + ("/" + checkpointCharterLostReportMealRes);
        long locateCharterLostReportTwinRes = VTSCharterLostReport.locateCharterLostReportTwin(new ArrayList<>(List.of(42L, 68L, 55L)), 2416L, 160L);
        score += locateCharterLostReportTwinRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterLostReportDeiceTurnRes = VTSCharterLostReportAuditHook.severityCharterLostReportDeiceTurn("desk", 1180L, 890L);
        notes = notes + ("," + severityCharterLostReportDeiceTurnRes);
        double turnBufferMinCharterLostReportStandRes = VTSCharterLostReportCalc.turnBufferMinCharterLostReportStand((double) units * 2.4 + 8.0, (double) units * 1.29 + 17.1, (double) units * 3.29 + 8.4, (double) units * 2.82 + 3.0);
        score += (long) turnBufferMinCharterLostReportStandRes;
        long trendCharterLostReportOutlookRes = VTSCharterLostReport.trendCharterLostReportOutlook(new ArrayList<>(List.of(12L, 83L, 9L)), 1553L);
        score += trendCharterLostReportOutlookRes;
        long steppedPenaltyCharterLostReportRes = VTSCharterLostReport.steppedPenaltyCharterLostReport(units * 2L + 12L, units * 1L + 16L);
        score += steppedPenaltyCharterLostReportRes;
        double delayCompensationCharterLostReportUpgradeRes = VTSCharterLostReportCalc.delayCompensationCharterLostReportUpgrade((double) units * 2.94 + 17.8, (double) units * 1.85 + 3.5, (double) units * 0.64 + 13.1, (double) units * 3.53 + 13.9, (double) units * 3.47 + 23.0);
        score += (long) delayCompensationCharterLostReportUpgradeRes;
        String slotForCharterLostReportRes = VTSCharterLostReport.slotForCharterLostReport(units * 2L + 20L, units * 9L + 18L);
        notes = notes + (";" + slotForCharterLostReportRes);
        long runningBalanceCharterLostReportMileageRes = VTSCharterLostReportJob.runningBalanceCharterLostReportMileage(new ArrayList<>(List.of(47L, 66L, 13L, 67L, 37L)), 95L);
        score += runningBalanceCharterLostReportMileageRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterLostReportDispatchRes = VTSCharterLostReportAuditHook.auditCharterLostReportDispatch("batch", "agent", 19L, 814L);
        notes = notes + ("/" + auditCharterLostReportDispatchRes);
        long unmatchedCharterLostReportRes = VTSCharterLostReport.unmatchedCharterLostReport(new ArrayList<>(List.of(85L, 71L, 35L, 35L)), new ArrayList<>(List.of(27L, 22L, 73L)), 396L);
        score += unmatchedCharterLostReportRes;
        long nextRunCharterLostReportManifestRes = VTSCharterLostReportSchedule.nextRunCharterLostReportManifest(units * 2L + 6L);
        score += nextRunCharterLostReportManifestRes;
        boolean respondCharterLostReportMileageAcceptsRes = VTSCharterLostReportHandler.respondCharterLostReportMileageAccepts("unknown", units * 9L + 3L, units * 5L + 32L);
        if (respondCharterLostReportMileageAcceptsRes) score += 2L;
        long bestOfferCharterLostReportRes = VTSCharterLostReport.bestOfferCharterLostReport(2811L, 1297L, false);
        score += bestOfferCharterLostReportRes;
        long inspectCharterLostReportStandMaskRes = VTSCharterLostReportValidator.inspectCharterLostReportStandMask(2336L, 1849L);
        score += inspectCharterLostReportStandMaskRes;
        List<Long> apportionCharterLostReportLinesRes = VTSCharterLostReport.apportionCharterLostReportLines(1637L, new ArrayList<>(List.of(30L, 36L, 23L, 34L)));
        score += apportionCharterLostReportLinesRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondCharterLostReportPalletRes = VTSCharterLostReportHandler.respondCharterLostReportPallet("close", 1222L);
        notes = notes + ("/" + respondCharterLostReportPalletRes);
        double loadFactorPctCharterLostReportCouponRes = VTSCharterLostReportCalc.loadFactorPctCharterLostReportCoupon((double) units * 1.82 + 27.0, (double) units * 1.63 + 19.3);
        score += (long) loadFactorPctCharterLostReportCouponRes;
        String calendarCharterLostReportRes = VTSCharterLostReport.calendarCharterLostReport(units * 2L + 5L, units * 6L + 12L);
        notes = notes + ("|" + calendarCharterLostReportRes);
        String severityCharterLostReportDeiceRes = VTSCharterLostReportAuditHook.severityCharterLostReportDeice("agent", 108L, 2907L);
        notes = notes + (";" + severityCharterLostReportDeiceRes);
        String classifyCharterLostReportPushbackScoreRes = VTSCharterLostReportPolicy.classifyCharterLostReportPushbackScore(units * 7L + 32L, units * 5L + 28L, units * 8L + 8L);
        notes = notes + ("," + classifyCharterLostReportPushbackScoreRes);
        String exportCharterLostReportCargoRes = VTSCharterLostReportMapper.exportCharterLostReportCargo(units * 2L + 37L, units * 2L + 1L);
        notes = notes + ("," + exportCharterLostReportCargoRes);
        String windowNowCharterLostReportTowRes = VTSCharterLostReportSchedule.windowNowCharterLostReportTow(189L, 737L);
        notes = notes + ("/" + windowNowCharterLostReportTowRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterLostReportBoardingScoreRes = VTSCharterLostReportPolicy.classifyCharterLostReportBoardingScore(units * 8L + 13L, units * 8L + 7L, units * 3L + 40L);
        notes = notes + ("," + classifyCharterLostReportBoardingScoreRes);
        String receiveCharterLostReportBagRes = VTSCharterLostReportHandler.receiveCharterLostReportBag("unknown", units * 6L + 23L);
        notes = notes + ("," + receiveCharterLostReportBagRes);
        long roundedPriceCharterLostReportRes = VTSCharterLostReport.roundedPriceCharterLostReport(2587L, 1125L, true);
        score += roundedPriceCharterLostReportRes;
        long vetCharterLostReportPaxMaskRes = VTSCharterLostReportValidator.vetCharterLostReportPaxMask(units * 8L + 22L, units * 6L + 3L);
        score += vetCharterLostReportPaxMaskRes;
        long longestStreakCharterLostReportCouponRes = VTSCharterLostReportJob.longestStreakCharterLostReportCoupon(new ArrayList<>(List.of(units * 7L + 38L, units * 8L + 17L, units * 1L + 19L, units * 2L + 21L, units * 7L + 10L)), units * 9L + 28L);
        score += longestStreakCharterLostReportCouponRes;
        boolean isEligibleCharterLostReportRes = VTSCharterLostReport.isEligibleCharterLostReport(units * 2L + 17L, units * 2L + 33L, units * 2L + 16L);
        if (isEligibleCharterLostReportRes) score += 9L;
        long decodeCharterLostReportTowRes = VTSCharterLostReportAdapter.decodeCharterLostReportTow("SECTOR");
        score += decodeCharterLostReportTowRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterLostReport review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCharterLostReportRes = VTSCharterLostReport.netDifferenceCharterLostReport(new ArrayList<>(List.of(units * 3L + 14L, units * 1L + 7L, units * 2L + 9L, units * 9L + 20L)), new ArrayList<>(List.of(units * 9L + 20L, units * 3L + 10L, units * 4L + 2L)), units * 3L + 16L);
        score += netDifferenceCharterLostReportRes;
        List<Long> chunkByLoadCharterLostReportCouponRes = VTSCharterLostReportJob.chunkByLoadCharterLostReportCoupon(new ArrayList<>(List.of(19L, 32L, 22L)), 2794L);
        score += chunkByLoadCharterLostReportCouponRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterLostReport(String caseId, long units) {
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
