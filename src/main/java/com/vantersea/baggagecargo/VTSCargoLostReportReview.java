package com.vantersea.baggagecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoLostReport: runs every rule and layer of the entity in steps. */
public final class VTSCargoLostReportReview {
    private VTSCargoLostReportReview() {}

    // CargoLostReport review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoLostReportTailRes = VTSCargoLostReportHandler.handleCargoLostReportTail("trace", units * 4L + 26L);
        notes = notes + ("/" + handleCargoLostReportTailRes);
        long backoffCargoLostReportRes = VTSCargoLostReport.backoffCargoLostReport(1593L, 2564L, 1043L);
        score += backoffCargoLostReportRes;
        long collapseRepeatsCargoLostReportMealRes = VTSCargoLostReportJob.collapseRepeatsCargoLostReportMeal(new ArrayList<>(List.of(units * 9L + 33L, units * 8L + 11L, units * 2L + 5L, units * 7L + 35L, units * 8L + 3L)));
        score += collapseRepeatsCargoLostReportMealRes;
        long envelopeSumCargoLostReportTaxiRes = VTSCargoLostReportAdapter.envelopeSumCargoLostReportTaxi(new ArrayList<>(List.of(units * 3L + 5L, units * 5L + 10L, units * 5L + 27L, units * 3L + 30L, units * 8L + 24L)));
        score += envelopeSumCargoLostReportTaxiRes;
        String windowForCargoLostReportRes = VTSCargoLostReport.windowForCargoLostReport(units * 6L + 28L, units * 3L + 4L);
        notes = notes + ("," + windowForCargoLostReportRes);
        boolean isDueCargoLostReportTailRes = VTSCargoLostReportSchedule.isDueCargoLostReportTail(1556L, 1067L, 2908L);
        if (isDueCargoLostReportTailRes) score += 7L;
        boolean isDueCargoLostReportSlotRes = VTSCargoLostReportSchedule.isDueCargoLostReportSlot(370L, 607L, 539L);
        if (isDueCargoLostReportSlotRes) score += 7L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoLostReportBagRes = VTSCargoLostReportSchedule.missedRunsCargoLostReportBag(units * 3L + 7L, units * 1L + 34L);
        score += missedRunsCargoLostReportBagRes;
        String exportCargoLostReportLoadRes = VTSCargoLostReportMapper.exportCargoLostReportLoad("", units * 4L + 13L, units * 9L + 1L);
        notes = notes + ("/" + exportCargoLostReportLoadRes);
        long sampledSumCargoLostReportHangarRes = VTSCargoLostReportJob.sampledSumCargoLostReportHangar(new ArrayList<>(List.of(units * 2L + 24L, units * 6L + 25L, units * 7L + 34L, units * 2L + 8L, units * 8L + 18L)));
        score += sampledSumCargoLostReportHangarRes;
        String digestCargoLostReportMealRes = VTSCargoLostReportMapper.digestCargoLostReportMeal(units * 9L + 16L, units * 4L + 24L);
        notes = notes + (";" + digestCargoLostReportMealRes);
        long checkCargoLostReportFareErrorsRes = VTSCargoLostReportValidator.checkCargoLostReportFareErrors(units * 7L + 27L, units * 1L + 35L);
        score += checkCargoLostReportFareErrorsRes;
        long spreadOfCargoLostReportGalleyRes = VTSCargoLostReportJob.spreadOfCargoLostReportGalley(new ArrayList<>(List.of(units * 4L + 32L, units * 4L + 27L, units * 7L + 12L, units * 7L + 13L, units * 5L + 4L)));
        score += spreadOfCargoLostReportGalleyRes;
        String classifyCargoLostReportMileageRes = VTSCargoLostReportPolicy.classifyCargoLostReportMileage(units * 7L + 23L, units * 7L + 34L, units * 6L + 12L);
        notes = notes + ("|" + classifyCargoLostReportMileageRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverCargoLostReportRes = VTSCargoLostReport.countOverCargoLostReport(new ArrayList<>(List.of(38L, 50L, 50L, 10L, 40L)), 1349L);
        score += countOverCargoLostReportRes;
        String trailCargoLostReportCrewRes = VTSCargoLostReportAuditHook.trailCargoLostReportCrew("ops", "batch", 979L, 84L);
        notes = notes + ("," + trailCargoLostReportCrewRes);
        String summaryCargoLostReportStandRes = VTSCargoLostReportMapper.summaryCargoLostReportStand("B2", units * 2L + 32L, units * 1L + 30L);
        notes = notes + (";" + summaryCargoLostReportStandRes);
        String calendarCargoLostReportRes = VTSCargoLostReport.calendarCargoLostReport(units * 3L + 14L, units * 8L + 3L);
        notes = notes + ("|" + calendarCargoLostReportRes);
        String encodeCargoLostReportPalletRes = VTSCargoLostReportAdapter.encodeCargoLostReportPallet(units * 1L + 29L);
        notes = notes + ("," + encodeCargoLostReportPalletRes);
        long screenCargoLostReportSlotMaskRes = VTSCargoLostReportValidator.screenCargoLostReportSlotMask(2100L, 327L);
        score += screenCargoLostReportSlotMaskRes;
        String negotiateCargoLostReportMealRes = VTSCargoLostReportAdapter.negotiateCargoLostReportMeal(1995L, "TAIL");
        notes = notes + ("/" + negotiateCargoLostReportMealRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> spreadCargoLostReportRes = VTSCargoLostReport.spreadCargoLostReport(186L, new ArrayList<>(List.of(84L, 50L, 72L)));
        score += spreadCargoLostReportRes.size();
        long interpolateCargoLostReportRes = VTSCargoLostReport.interpolateCargoLostReport(1783L);
        score += interpolateCargoLostReportRes;
        long averageCargoLostReportWeightedRes = VTSCargoLostReport.averageCargoLostReportWeighted(new ArrayList<>(List.of(57L, 25L, 8L, 67L, 62L)), new ArrayList<>(List.of(52L, 85L, 8L)));
        score += averageCargoLostReportWeightedRes;
        double takeoffMassKgCargoLostReportHoldRes = VTSCargoLostReportCalc.takeoffMassKgCargoLostReportHold((double) units * 3.48 + 7.5, (double) units * 2.64 + 29.8, (double) units * 2.67 + 29.1, (double) units * 3.29 + 3.9);
        score += (long) takeoffMassKgCargoLostReportHoldRes;
        String trailCargoLostReportBagRes = VTSCargoLostReportAuditHook.trailCargoLostReportBag("ops", "batch", 2159L, 1196L);
        notes = notes + ("/" + trailCargoLostReportBagRes);
        String wrapCargoLostReportKioskRes = VTSCargoLostReportAdapter.wrapCargoLostReportKiosk("CLOSED", 603L);
        notes = notes + ("|" + wrapCargoLostReportKioskRes);
        boolean absorbCargoLostReportWeatherAcceptsRes = VTSCargoLostReportHandler.absorbCargoLostReportWeatherAccepts("bag", units * 9L + 1L, units * 1L + 9L);
        if (absorbCargoLostReportWeatherAcceptsRes) score += 8L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoLostReportTaxiTreeRes = VTSCargoLostReportPolicy.rateCargoLostReportTaxiTree(2076L, 111L, 939L);
        notes = notes + ("|" + rateCargoLostReportTaxiTreeRes);
        double loadFactorPctCargoLostReportSectorRes = VTSCargoLostReportCalc.loadFactorPctCargoLostReportSector((double) units * 2.98 + 28.8, (double) units * 1.46 + 16.1);
        score += (long) loadFactorPctCargoLostReportSectorRes;
        long spreadOfCargoLostReportConnectRes = VTSCargoLostReportJob.spreadOfCargoLostReportConnect(new ArrayList<>(List.of(units * 9L + 19L, units * 4L + 30L, units * 3L + 7L, units * 1L + 28L)));
        score += spreadOfCargoLostReportConnectRes;
        List<Long> tallyBandsCargoLostReportKioskRes = VTSCargoLostReportJob.tallyBandsCargoLostReportKiosk(new ArrayList<>(List.of(units * 6L + 8L, units * 4L + 1L, units * 5L + 23L)));
        score += tallyBandsCargoLostReportKioskRes.size();
        long batchCountCargoLostReportApronRes = VTSCargoLostReportJob.batchCountCargoLostReportApron(new ArrayList<>(List.of(49L, 74L, 13L, 32L)), 1232L);
        score += batchCountCargoLostReportApronRes;
        String handleCargoLostReportPaxStrictRes = VTSCargoLostReportHandler.handleCargoLostReportPaxStrict("trace", 770L, 15L);
        notes = notes + ("," + handleCargoLostReportPaxStrictRes);
        long receiveCargoLostReportBeltWeightRes = VTSCargoLostReportHandler.receiveCargoLostReportBeltWeight("fuel", 2901L, 946L);
        score += receiveCargoLostReportBeltWeightRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoLostReportMileageRes = VTSCargoLostReportAdapter.encodeCargoLostReportMileage(555L);
        notes = notes + ("/" + encodeCargoLostReportMileageRes);
        double crewDutyHoursCargoLostReportSectorRes = VTSCargoLostReportCalc.crewDutyHoursCargoLostReportSector((double) units * 0.98 + 9.7, (double) units * 3.82 + 24.1, (double) units * 2.06 + 12.9);
        score += (long) crewDutyHoursCargoLostReportSectorRes;
        long fairShareCargoLostReportRes = VTSCargoLostReport.fairShareCargoLostReport(units * 8L + 26L, units * 3L + 9L);
        score += fairShareCargoLostReportRes;
        long headroomCargoLostReportRes = VTSCargoLostReport.headroomCargoLostReport(733L, 1429L);
        score += headroomCargoLostReportRes;
        String encodeCargoLostReportGalleyRes = VTSCargoLostReportAdapter.encodeCargoLostReportGalley(1875L);
        notes = notes + ("/" + encodeCargoLostReportGalleyRes);
        long checkCargoLostReportPalletErrorsRes = VTSCargoLostReportValidator.checkCargoLostReportPalletErrors(1784L, 2397L);
        score += checkCargoLostReportPalletErrorsRes;
        long unmatchedCargoLostReportRes = VTSCargoLostReport.unmatchedCargoLostReport(new ArrayList<>(List.of(38L, 61L, 10L)), new ArrayList<>(List.of(56L, 69L, 69L, 90L)), 2007L);
        score += unmatchedCargoLostReportRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoLostReportFareRes = VTSCargoLostReportPolicy.decideCargoLostReportFare(units * 3L + 34L, units * 8L + 29L, units * 7L + 6L);
        notes = notes + ("/" + decideCargoLostReportFareRes);
        String gaugeCargoLostReportFillRes = VTSCargoLostReport.gaugeCargoLostReportFill(1262L, 1221L);
        notes = notes + ("," + gaugeCargoLostReportFillRes);
        long collapseRepeatsCargoLostReportTaxiRes = VTSCargoLostReportJob.collapseRepeatsCargoLostReportTaxi(new ArrayList<>(List.of(units * 3L + 28L, units * 1L + 34L, units * 7L + 5L, units * 8L + 28L)));
        score += collapseRepeatsCargoLostReportTaxiRes;
        String judgeCargoLostReportTaxiMemberRes = VTSCargoLostReportPolicy.judgeCargoLostReportTaxiMember(units * 6L + 12L, units * 2L + 21L, (units % 2L) == 0L);
        notes = notes + (";" + judgeCargoLostReportTaxiMemberRes);
        String negotiateCargoLostReportSlottingRes = VTSCargoLostReportAdapter.negotiateCargoLostReportSlotting(2124L, "RAMP");
        notes = notes + ("," + negotiateCargoLostReportSlottingRes);
        long nextRunCargoLostReportTowRes = VTSCargoLostReportSchedule.nextRunCargoLostReportTow(units * 8L + 21L);
        score += nextRunCargoLostReportTowRes;
        String gradeCargoLostReportGateRes = VTSCargoLostReportPolicy.gradeCargoLostReportGate(655L, 803L, 2111L);
        notes = notes + (";" + gradeCargoLostReportGateRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCargoLostReportRes = VTSCargoLostReport.reconcileCargoLostReport(new ArrayList<>(List.of(90L, 5L, 77L, 32L)), new ArrayList<>(List.of(1L, 20L, 23L)), 406L);
        score += reconcileCargoLostReportRes;
        long sampledSumCargoLostReportStandRes = VTSCargoLostReportJob.sampledSumCargoLostReportStand(new ArrayList<>(List.of(units * 2L + 15L, units * 6L + 27L, units * 9L + 32L)));
        score += sampledSumCargoLostReportStandRes;
        String judgeCargoLostReportCargoLadderRes = VTSCargoLostReportPolicy.judgeCargoLostReportCargoLadder(units * 6L + 24L, units * 3L + 37L);
        notes = notes + ("/" + judgeCargoLostReportCargoLadderRes);
        List<Long> tallyBandsCargoLostReportTailUpgradeRes = VTSCargoLostReportJob.tallyBandsCargoLostReportTailUpgrade(new ArrayList<>(List.of(units * 2L + 19L, units * 5L + 9L, units * 1L + 39L)));
        score += tallyBandsCargoLostReportTailUpgradeRes.size();
        String trailCargoLostReportRes = VTSCargoLostReport.trailCargoLostReport("ops", "desk", 62L, 949L);
        notes = notes + ("|" + trailCargoLostReportRes);
        boolean withinLimitCargoLostReportRes = VTSCargoLostReport.withinLimitCargoLostReport((double) units * 0.68 + 25.8, (double) units * 2.97 + 6.5, (double) units * 1.49 + 27.7);
        if (withinLimitCargoLostReportRes) score += 4L;
        long screenCargoLostReportApronErrorsRes = VTSCargoLostReportValidator.screenCargoLostReportApronErrors(639L, 2745L);
        score += screenCargoLostReportApronErrorsRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoLostReportSlotRes = VTSCargoLostReportCalc.tripFuelKgCargoLostReportSlot((double) units * 1.78 + 7.5, (double) units * 2.89 + 13.7, (double) units * 2.58 + 7.2, (double) units * 3.21 + 11.0);
        score += (long) tripFuelKgCargoLostReportSlotRes;
        boolean handleCargoLostReportTowAcceptsRes = VTSCargoLostReportHandler.handleCargoLostReportTowAccepts("close", 330L, 1209L);
        if (handleCargoLostReportTowAcceptsRes) score += 4L;
        double turnBufferMinCargoLostReportUpliftRes = VTSCargoLostReportCalc.turnBufferMinCargoLostReportUplift((double) units * 2.57 + 30.0, (double) units * 3.73 + 17.3, (double) units * 3.93 + 1.8, (double) units * 0.54 + 26.9);
        score += (long) turnBufferMinCargoLostReportUpliftRes;
        long collapseRepeatsCargoLostReportPalletRes = VTSCargoLostReportJob.collapseRepeatsCargoLostReportPallet(new ArrayList<>(List.of(units * 5L + 10L, units * 9L + 40L, units * 6L + 27L)));
        score += collapseRepeatsCargoLostReportPalletRes;
        long sampledSumCargoLostReportKioskRes = VTSCargoLostReportJob.sampledSumCargoLostReportKiosk(new ArrayList<>(List.of(units * 6L + 8L, units * 3L + 6L, units * 7L + 22L, units * 7L + 15L, units * 6L + 8L)));
        score += sampledSumCargoLostReportKioskRes;
        long forecastCargoLostReportRecentRes = VTSCargoLostReport.forecastCargoLostReportRecent(new ArrayList<>(List.of(65L, 55L, 64L, 28L)));
        score += forecastCargoLostReportRecentRes;
        String judgeCargoLostReportCabinLadderRes = VTSCargoLostReportPolicy.judgeCargoLostReportCabinLadder(units * 1L + 23L, units * 2L + 32L);
        notes = notes + ("|" + judgeCargoLostReportCabinLadderRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoLostReportRadarRes = VTSCargoLostReportMapper.snapshotCargoLostReportRadar("B2", units * 5L + 40L);
        notes = notes + ("|" + snapshotCargoLostReportRadarRes);
        String encodeCargoLostReportCrewRes = VTSCargoLostReportAdapter.encodeCargoLostReportCrew(units * 3L + 20L);
        notes = notes + ("/" + encodeCargoLostReportCrewRes);
        long trendCargoLostReportOutlookRes = VTSCargoLostReport.trendCargoLostReportOutlook(new ArrayList<>(List.of(6L, 86L, 78L, 89L, 50L)), 251L);
        score += trendCargoLostReportOutlookRes;
        String routeCargoLostReportGalleyScoreRes = VTSCargoLostReportPolicy.routeCargoLostReportGalleyScore(units * 2L + 4L, units * 3L + 19L, units * 2L + 20L);
        notes = notes + ("|" + routeCargoLostReportGalleyScoreRes);
        long batchCountCargoLostReportMealRes = VTSCargoLostReportJob.batchCountCargoLostReportMeal(new ArrayList<>(List.of(71L, 21L, 60L, 75L, 88L)), 2610L);
        score += batchCountCargoLostReportMealRes;
        List<Long> rationCargoLostReportRes = VTSCargoLostReport.rationCargoLostReport(new ArrayList<>(List.of(units * 6L + 27L, units * 5L + 40L, units * 6L + 23L, units * 7L + 16L)), units * 2L + 29L);
        score += rationCargoLostReportRes.size();
        double delayCompensationCargoLostReportRampRes = VTSCargoLostReportCalc.delayCompensationCargoLostReportRamp((double) units * 1.69 + 22.9, (double) units * 2.28 + 4.6, (double) units * 0.71 + 8.9, (double) units * 0.61 + 19.4, (double) units * 3.55 + 28.3);
        score += (long) delayCompensationCargoLostReportRampRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoLostReportLoadRes = VTSCargoLostReportAuditHook.stampCargoLostReportLoad("ops", "batch", 473L, 1822L);
        notes = notes + ("," + stampCargoLostReportLoadRes);
        List<Long> chunkByLoadCargoLostReportFuelRes = VTSCargoLostReportJob.chunkByLoadCargoLostReportFuel(new ArrayList<>(List.of(68L, 84L, 87L)), 997L);
        score += chunkByLoadCargoLostReportFuelRes.size();
        String digestCargoLostReportCouponRes = VTSCargoLostReportMapper.digestCargoLostReportCoupon("", units * 3L + 35L, units * 4L + 27L);
        notes = notes + ("|" + digestCargoLostReportCouponRes);
        String screenCargoLostReportCrewVerdictRes = VTSCargoLostReportValidator.screenCargoLostReportCrewVerdict(units * 3L + 19L, units * 3L + 12L);
        notes = notes + ("/" + screenCargoLostReportCrewVerdictRes);
        long delayCargoLostReportRetryRes = VTSCargoLostReport.delayCargoLostReportRetry(774L, 883L, 1501L);
        score += delayCargoLostReportRetryRes;
        String auditCargoLostReportUpliftRes = VTSCargoLostReportAuditHook.auditCargoLostReportUplift("batch", "agent", 585L, 786L);
        notes = notes + (";" + auditCargoLostReportUpliftRes);
        double crewDutyHoursCargoLostReportRerouteRes = VTSCargoLostReportCalc.crewDutyHoursCargoLostReportReroute((double) units * 1.62 + 21.3, (double) units * 3.9 + 24.2, (double) units * 1.27 + 1.4);
        score += (long) crewDutyHoursCargoLostReportRerouteRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoLostReportAgingRes = VTSCargoLostReport.weighCargoLostReportAging(units * 4L + 17L, units * 6L + 26L);
        score += weighCargoLostReportAgingRes;
        String stampCargoLostReportRes = VTSCargoLostReport.stampCargoLostReport("ops", "ops", 1867L, 847L);
        notes = notes + ("," + stampCargoLostReportRes);
        String settledStateCargoLostReportRes = VTSCargoLostReport.settledStateCargoLostReport(new ArrayList<>(List.of(units * 1L + 5L, units * 6L + 18L, units * 5L + 18L)));
        notes = notes + ("," + settledStateCargoLostReportRes);
        String reactCargoLostReportRerouteStrictRes = VTSCargoLostReportHandler.reactCargoLostReportRerouteStrict("close", 1534L, 17L);
        notes = notes + ("|" + reactCargoLostReportRerouteStrictRes);
        long checkCargoLostReportCouponMaskRes = VTSCargoLostReportValidator.checkCargoLostReportCouponMask(2567L, 827L);
        score += checkCargoLostReportCouponMaskRes;
        long absorbCargoLostReportBlockWeightRes = VTSCargoLostReportHandler.absorbCargoLostReportBlockWeight("unknown", units * 4L + 23L, units * 1L + 40L);
        score += absorbCargoLostReportBlockWeightRes;
        boolean canProcessCargoLostReportRes = VTSCargoLostReport.canProcessCargoLostReport(units * 3L + 16L, units * 7L + 7L, units * 2L + 12L);
        if (canProcessCargoLostReportRes) score += 9L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoLostReportBeltRes = VTSCargoLostReportJob.sampledSumCargoLostReportBelt(new ArrayList<>(List.of(25L, 47L, 12L, 87L, 30L)));
        score += sampledSumCargoLostReportBeltRes;
        String handleCargoLostReportHangarStrictRes = VTSCargoLostReportHandler.handleCargoLostReportHangarStrict("close", 2619L, 17L);
        notes = notes + ("," + handleCargoLostReportHangarStrictRes);
        String inspectCargoLostReportGalleyVerdictRes = VTSCargoLostReportValidator.inspectCargoLostReportGalleyVerdict(2931L, 1734L);
        notes = notes + ("/" + inspectCargoLostReportGalleyVerdictRes);
        long missedRunsCargoLostReportTaxiRes = VTSCargoLostReportSchedule.missedRunsCargoLostReportTaxi(1223L, 2129L);
        score += missedRunsCargoLostReportTaxiRes;
        String viewCargoLostReportDeiceRes = VTSCargoLostReportMapper.viewCargoLostReportDeice(units * 4L + 8L, "A1", units * 5L + 33L);
        notes = notes + ("," + viewCargoLostReportDeiceRes);
        double takeoffMassKgCargoLostReportDeiceRes = VTSCargoLostReportCalc.takeoffMassKgCargoLostReportDeice((double) units * 2.46 + 7.0, (double) units * 3.3 + 29.6, (double) units * 1.19 + 28.3, (double) units * 1.54 + 23.2);
        score += (long) takeoffMassKgCargoLostReportDeiceRes;
        boolean isDueCargoLostReportRampRes = VTSCargoLostReportSchedule.isDueCargoLostReportRamp(units * 6L + 24L, units * 6L + 12L, units * 6L + 22L);
        if (isDueCargoLostReportRampRes) score += 4L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoLostReportPriorityRes = VTSCargoLostReport.weighCargoLostReportPriority(units * 3L + 36L, units * 3L + 16L, units * 5L + 6L, (units % 2L) == 0L);
        score += weighCargoLostReportPriorityRes;
        long receiveCargoLostReportBlockWeightRes = VTSCargoLostReportHandler.receiveCargoLostReportBlockWeight("fare", units * 6L + 33L, units * 2L + 9L);
        score += receiveCargoLostReportBlockWeightRes;
        long spreadOfCargoLostReportTurnRes = VTSCargoLostReportJob.spreadOfCargoLostReportTurn(new ArrayList<>(List.of(units * 9L + 23L, units * 5L + 13L, units * 1L + 12L, units * 8L + 33L, units * 9L + 6L)));
        score += spreadOfCargoLostReportTurnRes;
        long envelopeSumCargoLostReportPaxRes = VTSCargoLostReportAdapter.envelopeSumCargoLostReportPax(new ArrayList<>(List.of(units * 9L + 27L, units * 9L + 8L, units * 1L + 24L, units * 2L + 30L, units * 5L + 22L)));
        score += envelopeSumCargoLostReportPaxRes;
        String encodeCargoLostReportTurnRes = VTSCargoLostReportAdapter.encodeCargoLostReportTurn(2583L);
        notes = notes + ("," + encodeCargoLostReportTurnRes);
        String routeCargoLostReportTaxiScoreRes = VTSCargoLostReportPolicy.routeCargoLostReportTaxiScore(1730L, 2652L, 1808L);
        notes = notes + ("|" + routeCargoLostReportTaxiScoreRes);
        boolean enforceCargoLostReportLimitRes = VTSCargoLostReport.enforceCargoLostReportLimit(48.3, 79.9, 53.2);
        if (enforceCargoLostReportLimitRes) score += 3L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCargoLostReportRes = VTSCargoLostReport.apportionCargoLostReport(1408L, 51L, 1224L);
        score += apportionCargoLostReportRes;
        String rateCargoLostReportApronMemberRes = VTSCargoLostReportPolicy.rateCargoLostReportApronMember(units * 7L + 36L, units * 9L + 2L, (units % 2L) == 1L);
        notes = notes + ("|" + rateCargoLostReportApronMemberRes);
        long nextRunCargoLostReportSectorRes = VTSCargoLostReportSchedule.nextRunCargoLostReportSector(units * 2L + 36L);
        score += nextRunCargoLostReportSectorRes;
        double turnBufferMinCargoLostReportBagRes = VTSCargoLostReportCalc.turnBufferMinCargoLostReportBag((double) units * 1.27 + 19.6, (double) units * 0.98 + 6.8, (double) units * 3.33 + 24.5, (double) units * 3.45 + 17.9);
        score += (long) turnBufferMinCargoLostReportBagRes;
        long routeApprovalCargoLostReportRes = VTSCargoLostReport.routeApprovalCargoLostReport(units * 4L + 3L, units * 6L + 16L);
        score += routeApprovalCargoLostReportRes;
        String trailCargoLostReportRerouteRes = VTSCargoLostReportAuditHook.trailCargoLostReportReroute("ops", "ops", 2957L, 274L);
        notes = notes + ("," + trailCargoLostReportRerouteRes);
        String labelCargoLostReportSlotRes = VTSCargoLostReportMapper.labelCargoLostReportSlot(units * 4L + 36L, units * 2L + 35L, "B2");
        notes = notes + ("," + labelCargoLostReportSlotRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoLostReportSectorRes = VTSCargoLostReportSchedule.nextOpenDayCargoLostReportSector(908L, new ArrayList<>(List.of(53L, 11L, 35L, 10L)));
        score += nextOpenDayCargoLostReportSectorRes;
        double crewDutyHoursCargoLostReportTowRes = VTSCargoLostReportCalc.crewDutyHoursCargoLostReportTow((double) units * 3.49 + 5.7, (double) units * 2.63 + 23.1, (double) units * 0.95 + 3.8);
        score += (long) crewDutyHoursCargoLostReportTowRes;
        long discountCargoLostReportRes = VTSCargoLostReport.discountCargoLostReport(units * 4L + 33L, units * 8L + 24L, (units % 2L) == 0L);
        score += discountCargoLostReportRes;
        long validateCargoLostReportManifestMaskRes = VTSCargoLostReportValidator.validateCargoLostReportManifestMask(units * 4L + 12L, units * 2L + 30L);
        score += validateCargoLostReportManifestMaskRes;
        String decideCargoLostReportHoldScoreRes = VTSCargoLostReportPolicy.decideCargoLostReportHoldScore(units * 4L + 13L, units * 2L + 1L, units * 8L + 18L);
        notes = notes + ("," + decideCargoLostReportHoldScoreRes);
        String decideCargoLostReportGateTreeRes = VTSCargoLostReportPolicy.decideCargoLostReportGateTree(659L, 1460L, 231L);
        notes = notes + (";" + decideCargoLostReportGateTreeRes);
        String classifyCargoLostReportPalletMemberRes = VTSCargoLostReportPolicy.classifyCargoLostReportPalletMember(units * 2L + 24L, units * 2L + 38L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCargoLostReportPalletMemberRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoLostReportSlottingTreeRes = VTSCargoLostReportPolicy.rateCargoLostReportSlottingTree(units * 1L + 2L, units * 6L + 4L, units * 6L + 2L);
        notes = notes + (";" + rateCargoLostReportSlottingTreeRes);
        String gradeCargoLostReportDeiceScoreRes = VTSCargoLostReportPolicy.gradeCargoLostReportDeiceScore(355L, 1505L, 1524L);
        notes = notes + ("," + gradeCargoLostReportDeiceScoreRes);
        long validateCargoLostReportBagMaskRes = VTSCargoLostReportValidator.validateCargoLostReportBagMask(2153L, 2110L);
        score += validateCargoLostReportBagMaskRes;
        String checkpointCargoLostReportPushbackRes = VTSCargoLostReportAuditHook.checkpointCargoLostReportPushback("ops", 2775L);
        notes = notes + ("|" + checkpointCargoLostReportPushbackRes);
        long checkCargoLostReportBlockErrorsRes = VTSCargoLostReportValidator.checkCargoLostReportBlockErrors(2056L, 541L);
        score += checkCargoLostReportBlockErrorsRes;
        String wrapCargoLostReportCouponRes = VTSCargoLostReportAdapter.wrapCargoLostReportCoupon("MEAL", units * 4L + 18L);
        notes = notes + ("," + wrapCargoLostReportCouponRes);
        String viewCargoLostReportCargoRes = VTSCargoLostReportMapper.viewCargoLostReportCargo(units * 2L + 22L, units * 9L + 15L);
        notes = notes + (";" + viewCargoLostReportCargoRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoLostReportCrewWeightRes = VTSCargoLostReportHandler.handleCargoLostReportCrewWeight("unknown", 1352L, 901L);
        score += handleCargoLostReportCrewWeightRes;
        String stateOfServiceCargoLostReportRes = VTSCargoLostReport.stateOfServiceCargoLostReport(units * 5L + 33L, units * 7L + 38L);
        notes = notes + ("/" + stateOfServiceCargoLostReportRes);
        String wrapCargoLostReportMileageRes = VTSCargoLostReportAdapter.wrapCargoLostReportMileage("??", 454L);
        notes = notes + ("," + wrapCargoLostReportMileageRes);
        String summaryCargoLostReportManifestRes = VTSCargoLostReportMapper.summaryCargoLostReportManifest("A1", units * 8L + 35L);
        notes = notes + ("|" + summaryCargoLostReportManifestRes);
        String negotiateCargoLostReportCargoRes = VTSCargoLostReportAdapter.negotiateCargoLostReportCargo(1734L, "WEATHER");
        notes = notes + (";" + negotiateCargoLostReportCargoRes);
        String reactCargoLostReportSlotRes = VTSCargoLostReportHandler.reactCargoLostReportSlot("reroute", units * 2L + 40L);
        notes = notes + ("|" + reactCargoLostReportSlotRes);
        double delayCompensationCargoLostReportStandRes = VTSCargoLostReportCalc.delayCompensationCargoLostReportStand((double) units * 0.7 + 17.4, (double) units * 3.85 + 9.1, (double) units * 1.91 + 24.1, (double) units * 2.9 + 17.9, (double) units * 0.69 + 19.8);
        score += (long) delayCompensationCargoLostReportStandRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedCargoLostReportRes = VTSCargoLostReport.stepsPassedCargoLostReport(units * 7L + 22L, new ArrayList<>(List.of(units * 9L + 31L, units * 5L + 24L, units * 5L + 23L)));
        score += stepsPassedCargoLostReportRes;
        String auditCargoLostReportMealRes = VTSCargoLostReportAuditHook.auditCargoLostReportMeal(caseId + "-b", caseId + "-a", units * 4L + 1L, units * 7L + 22L);
        notes = notes + ("/" + auditCargoLostReportMealRes);
        long decodeCargoLostReportCouponRes = VTSCargoLostReportAdapter.decodeCargoLostReportCoupon("TAIL");
        score += decodeCargoLostReportCouponRes;
        long locateCargoLostReportTwinRes = VTSCargoLostReport.locateCargoLostReportTwin(new ArrayList<>(List.of(83L, 48L, 1L, 71L)), 296L, 2113L);
        score += locateCargoLostReportTwinRes;
        String receiveCargoLostReportDeiceRes = VTSCargoLostReportHandler.receiveCargoLostReportDeice("unknown", units * 1L + 1L);
        notes = notes + (";" + receiveCargoLostReportDeiceRes);
        String screenCargoLostReportUpliftNotesRes = VTSCargoLostReportValidator.screenCargoLostReportUpliftNotes(1064L, 1227L);
        notes = notes + ("," + screenCargoLostReportUpliftNotesRes);
        String digestCargoLostReportFareRes = VTSCargoLostReportMapper.digestCargoLostReportFare("B2", units * 8L + 36L, units * 6L + 37L);
        notes = notes + ("|" + digestCargoLostReportFareRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCargoLostReportMeanRes = VTSCargoLostReport.windowCargoLostReportMean(new ArrayList<>(List.of(units * 9L + 27L, units * 4L + 16L, units * 4L + 25L, units * 7L + 21L, units * 1L + 37L)), units * 4L + 34L);
        score += windowCargoLostReportMeanRes;
        String checkCargoLostReportLoungeNotesRes = VTSCargoLostReportValidator.checkCargoLostReportLoungeNotes(units * 2L + 1L, units * 7L + 12L);
        notes = notes + ("|" + checkCargoLostReportLoungeNotesRes);
        long bestOfferCargoLostReportRes = VTSCargoLostReport.bestOfferCargoLostReport(units * 7L + 20L, units * 9L + 25L, (units % 2L) == 0L);
        score += bestOfferCargoLostReportRes;
        long collapseRepeatsCargoLostReportSlottingRes = VTSCargoLostReportJob.collapseRepeatsCargoLostReportSlotting(new ArrayList<>(List.of(units * 4L + 23L, units * 5L + 36L, units * 8L + 19L, units * 7L + 31L)));
        score += collapseRepeatsCargoLostReportSlottingRes;
        double tripFuelKgCargoLostReportBagRes = VTSCargoLostReportCalc.tripFuelKgCargoLostReportBag((double) units * 2.71 + 1.6, (double) units * 2.97 + 10.0, (double) units * 0.66 + 1.8, (double) units * 1.99 + 22.1);
        score += (long) tripFuelKgCargoLostReportBagRes;
        double ancillaryShareCargoLostReportTaxiRes = VTSCargoLostReportCalc.ancillaryShareCargoLostReportTaxi((double) units * 3.05 + 14.5, (double) units * 2.3 + 14.7);
        score += (long) ancillaryShareCargoLostReportTaxiRes;
        String vetCargoLostReportBeltNotesRes = VTSCargoLostReportValidator.vetCargoLostReportBeltNotes(units * 1L + 27L, units * 6L + 24L);
        notes = notes + (";" + vetCargoLostReportBeltNotesRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoLostReportCouponRes = VTSCargoLostReportJob.longestStreakCargoLostReportCoupon(new ArrayList<>(List.of(85L, 67L, 13L)), 2001L);
        score += longestStreakCargoLostReportCouponRes;
        long nextRunCargoLostReportBoardingRes = VTSCargoLostReportSchedule.nextRunCargoLostReportBoarding(units * 8L + 17L);
        score += nextRunCargoLostReportBoardingRes;
        long collapseRepeatsCargoLostReportRadarRes = VTSCargoLostReportJob.collapseRepeatsCargoLostReportRadar(new ArrayList<>(List.of(units * 7L + 15L, units * 4L + 10L, units * 8L + 9L, units * 5L + 16L, units * 3L + 26L)));
        score += collapseRepeatsCargoLostReportRadarRes;
        String exportCargoLostReportRampRes = VTSCargoLostReportMapper.exportCargoLostReportRamp("A1", units * 6L + 38L, units * 9L + 37L);
        notes = notes + ("|" + exportCargoLostReportRampRes);
        long compoundCargoLostReportPenaltyRes = VTSCargoLostReport.compoundCargoLostReportPenalty(1078L, 2958L);
        score += compoundCargoLostReportPenaltyRes;
        long excessCargoLostReportPalletRes = VTSCargoLostReportJob.excessCargoLostReportPallet(new ArrayList<>(List.of(units * 7L + 33L, units * 1L + 34L, units * 7L + 1L)), units * 6L + 5L);
        score += excessCargoLostReportPalletRes;
        double deiceFluidLitresCargoLostReportTurnRes = VTSCargoLostReportCalc.deiceFluidLitresCargoLostReportTurn((double) units * 3.52 + 19.2, (double) units * 1.88 + 29.4, (double) units * 3.03 + 6.0);
        score += (long) deiceFluidLitresCargoLostReportTurnRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long ladderCargoLostReportChargeRes = VTSCargoLostReport.ladderCargoLostReportCharge(units * 7L + 16L, units * 8L + 23L);
        score += ladderCargoLostReportChargeRes;
        boolean isDuplicateCargoLostReportRes = VTSCargoLostReport.isDuplicateCargoLostReport(new ArrayList<>(List.of(units * 1L + 13L, units * 3L + 20L, units * 7L + 4L, units * 6L + 40L)), units * 5L + 16L, units * 8L + 19L);
        if (isDuplicateCargoLostReportRes) score += 1L;
        String checkpointCargoLostReportHoldRes = VTSCargoLostReportAuditHook.checkpointCargoLostReportHold("agent", 33L);
        notes = notes + ("|" + checkpointCargoLostReportHoldRes);
        String decideCargoLostReportBlockMemberRes = VTSCargoLostReportPolicy.decideCargoLostReportBlockMember(units * 2L + 13L, units * 7L + 21L, (units % 2L) == 0L);
        notes = notes + (";" + decideCargoLostReportBlockMemberRes);
        boolean flagRepeatCargoLostReportRes = VTSCargoLostReport.flagRepeatCargoLostReport(new ArrayList<>(List.of(3L, 1L, 85L)), 2674L, 1156L);
        if (flagRepeatCargoLostReportRes) score += 3L;
        String rateCargoLostReportTailTreeRes = VTSCargoLostReportPolicy.rateCargoLostReportTailTree(2748L, 2510L, 2213L);
        notes = notes + ("|" + rateCargoLostReportTailTreeRes);
        String screenCargoLostReportSectorNotesRes = VTSCargoLostReportValidator.screenCargoLostReportSectorNotes(171L, 830L);
        notes = notes + ("," + screenCargoLostReportSectorNotesRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoLostReportLoungeRes = VTSCargoLostReportSchedule.nextRunCargoLostReportLounge(1370L);
        score += nextRunCargoLostReportLoungeRes;
        String labelCargoLostReportGalleyRes = VTSCargoLostReportMapper.labelCargoLostReportGalley(units * 6L + 24L, "", units * 9L + 37L);
        notes = notes + ("|" + labelCargoLostReportGalleyRes);
        long quoteCargoLostReportMealFactorRes = VTSCargoLostReport.quoteCargoLostReportMealFactor(1130L);
        score += quoteCargoLostReportMealFactorRes;
        double takeoffMassKgCargoLostReportBeltRes = VTSCargoLostReportCalc.takeoffMassKgCargoLostReportBelt((double) units * 1.13 + 16.9, (double) units * 2.18 + 29.1, (double) units * 1.15 + 5.5, (double) units * 1.39 + 26.1);
        score += (long) takeoffMassKgCargoLostReportBeltRes;
        String checkCargoLostReportBoardingNotesRes = VTSCargoLostReportValidator.checkCargoLostReportBoardingNotes(365L, 285L);
        notes = notes + ("|" + checkCargoLostReportBoardingNotesRes);
        long smoothCargoLostReportDemandRes = VTSCargoLostReport.smoothCargoLostReportDemand(new ArrayList<>(List.of(56L, 10L, 46L, 18L, 87L)));
        score += smoothCargoLostReportDemandRes;
        double ancillaryShareCargoLostReportTurnRes = VTSCargoLostReportCalc.ancillaryShareCargoLostReportTurn((double) units * 3.7 + 17.2, (double) units * 1.84 + 19.0);
        score += (long) ancillaryShareCargoLostReportTurnRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoLostReportTailRes = VTSCargoLostReportJob.tallyBandsCargoLostReportTail(new ArrayList<>(List.of(89L, 13L, 54L, 80L, 85L)));
        score += tallyBandsCargoLostReportTailRes.size();
        double crewDutyHoursCargoLostReportSlotRes = VTSCargoLostReportCalc.crewDutyHoursCargoLostReportSlot((double) units * 1.98 + 18.7, (double) units * 3.99 + 15.8, (double) units * 3.85 + 29.0);
        score += (long) crewDutyHoursCargoLostReportSlotRes;
        String windowNowCargoLostReportRadarRes = VTSCargoLostReportSchedule.windowNowCargoLostReportRadar(1175L, 260L);
        notes = notes + ("/" + windowNowCargoLostReportRadarRes);
        long nextOpenDayCargoLostReportUpgradeRes = VTSCargoLostReportSchedule.nextOpenDayCargoLostReportUpgrade(1373L, new ArrayList<>(List.of(23L, 90L, 31L)));
        score += nextOpenDayCargoLostReportUpgradeRes;
        long runningBalanceCargoLostReportFareRes = VTSCargoLostReportJob.runningBalanceCargoLostReportFare(new ArrayList<>(List.of(69L, 3L, 42L, 65L, 51L)), 1761L);
        score += runningBalanceCargoLostReportFareRes;
        long spreadOfCargoLostReportSlotRes = VTSCargoLostReportJob.spreadOfCargoLostReportSlot(new ArrayList<>(List.of(units * 6L + 38L, units * 5L + 16L, units * 7L + 9L, units * 8L + 3L, units * 3L + 31L)));
        score += spreadOfCargoLostReportSlotRes;
        long receiveCargoLostReportCrewAmountRes = VTSCargoLostReportHandler.receiveCargoLostReportCrewAmount("trace", 2424L, 77L);
        score += receiveCargoLostReportCrewAmountRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoLostReport review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCargoLostReportRes = VTSCargoLostReport.slotForCargoLostReport(767L, 2L);
        notes = notes + ("|" + slotForCargoLostReportRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoLostReport(String caseId, long units) {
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
