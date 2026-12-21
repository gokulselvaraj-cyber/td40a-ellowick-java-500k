package com.vantersea.maintenance;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one DefectReport: runs every rule and layer of the entity in steps. */
public final class VTSDefectReportReview {
    private VTSDefectReportReview() {}

    // DefectReport review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewDefectReportCargoRes = VTSDefectReportMapper.viewDefectReportCargo(units * 2L + 10L, units * 1L + 12L);
        notes = notes + ("/" + viewDefectReportCargoRes);
        String handleDefectReportGalleyRes = VTSDefectReportHandler.handleDefectReportGalley("tow", 778L);
        notes = notes + ("|" + handleDefectReportGalleyRes);
        long batchCountDefectReportTailRes = VTSDefectReportJob.batchCountDefectReportTail(new ArrayList<>(List.of(66L, 20L, 35L, 36L, 55L)), 1813L);
        score += batchCountDefectReportTailRes;
        long batchCountDefectReportCabinRes = VTSDefectReportJob.batchCountDefectReportCabin(new ArrayList<>(List.of(52L, 4L, 48L, 35L, 74L)), 2515L);
        score += batchCountDefectReportCabinRes;
        String snapshotDefectReportRadarRes = VTSDefectReportMapper.snapshotDefectReportRadar(units * 2L + 31L, units * 3L + 37L);
        notes = notes + (";" + snapshotDefectReportRadarRes);
        long nextRunDefectReportHoldRes = VTSDefectReportSchedule.nextRunDefectReportHold(units * 6L + 10L);
        score += nextRunDefectReportHoldRes;
        long checkDefectReportPaxErrorsRes = VTSDefectReportValidator.checkDefectReportPaxErrors(2829L, 326L);
        score += checkDefectReportPaxErrorsRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageDefectReportRes = VTSDefectReport.cappedAverageDefectReport(new ArrayList<>(List.of(32L, 84L, 52L, 49L)), new ArrayList<>(List.of(36L, 20L, 63L, 72L)));
        score += cappedAverageDefectReportRes;
        double ancillaryShareDefectReportLoungeRes = VTSDefectReportCalc.ancillaryShareDefectReportLounge((double) units * 3.75 + 3.8, (double) units * 2.32 + 7.5);
        score += (long) ancillaryShareDefectReportLoungeRes;
        long envelopeSumDefectReportPalletRes = VTSDefectReportAdapter.envelopeSumDefectReportPallet(new ArrayList<>(List.of(units * 6L + 22L, units * 4L + 15L, units * 7L + 13L, units * 6L + 22L, units * 4L + 3L)));
        score += envelopeSumDefectReportPalletRes;
        long steadyBandDefectReportRes = VTSDefectReport.steadyBandDefectReport(2281L, 904L);
        score += steadyBandDefectReportRes;
        String labelDefectReportBeltRes = VTSDefectReportMapper.labelDefectReportBelt(units * 9L + 26L, units * 6L + 15L, units * 7L + 25L);
        notes = notes + ("/" + labelDefectReportBeltRes);
        long missedRunsDefectReportRadarRes = VTSDefectReportSchedule.missedRunsDefectReportRadar(1470L, 1663L);
        score += missedRunsDefectReportRadarRes;
        String rateDefectReportTaxiLadderRes = VTSDefectReportPolicy.rateDefectReportTaxiLadder(units * 7L + 39L, units * 5L + 37L);
        notes = notes + ("," + rateDefectReportTaxiLadderRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateDefectReportConnectLadderRes = VTSDefectReportPolicy.rateDefectReportConnectLadder(units * 4L + 2L, units * 4L + 30L);
        notes = notes + (";" + rateDefectReportConnectLadderRes);
        long luhnDefectReportReferenceRes = VTSDefectReport.luhnDefectReportReference(935L);
        score += luhnDefectReportReferenceRes;
        long countOverDefectReportRes = VTSDefectReport.countOverDefectReport(new ArrayList<>(List.of(units * 8L + 34L, units * 7L + 33L, units * 9L + 6L, units * 4L + 30L, units * 2L + 32L)), units * 1L + 31L);
        score += countOverDefectReportRes;
        List<Long> apportionDefectReportLinesRes = VTSDefectReport.apportionDefectReportLines(1380L, new ArrayList<>(List.of(33L, 9L, 17L, 47L, 79L)));
        score += apportionDefectReportLinesRes.size();
        String classifyDefectReportRadarScoreRes = VTSDefectReportPolicy.classifyDefectReportRadarScore(units * 8L + 6L, units * 2L + 31L, units * 5L + 10L);
        notes = notes + ("/" + classifyDefectReportRadarScoreRes);
        boolean isDueDefectReportSectorRes = VTSDefectReportSchedule.isDueDefectReportSector(1181L, 1774L, 1699L);
        if (isDueDefectReportSectorRes) score += 2L;
        String judgeDefectReportDispatchScoreRes = VTSDefectReportPolicy.judgeDefectReportDispatchScore(units * 9L + 32L, units * 8L + 20L, units * 3L + 29L);
        notes = notes + ("," + judgeDefectReportDispatchScoreRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumDefectReportRadarRes = VTSDefectReportJob.sampledSumDefectReportRadar(new ArrayList<>(List.of(units * 5L + 37L, units * 8L + 11L, units * 7L + 7L, units * 8L + 6L, units * 2L + 23L)));
        score += sampledSumDefectReportRadarRes;
        long nearestDefectReportPointRes = VTSDefectReport.nearestDefectReportPoint(1720L, new ArrayList<>(List.of(34L, 66L, 49L, 5L, 31L)));
        score += nearestDefectReportPointRes;
        String rateDefectReportBlockLadderRes = VTSDefectReportPolicy.rateDefectReportBlockLadder(units * 9L + 37L, units * 8L + 29L);
        notes = notes + ("," + rateDefectReportBlockLadderRes);
        double loadFactorPctDefectReportTowRes = VTSDefectReportCalc.loadFactorPctDefectReportTow((double) units * 3.76 + 21.7, (double) units * 3.64 + 14.5);
        score += (long) loadFactorPctDefectReportTowRes;
        long envelopeSumDefectReportSlotRes = VTSDefectReportAdapter.envelopeSumDefectReportSlot(new ArrayList<>(List.of(units * 5L + 17L, units * 2L + 10L, units * 5L + 11L)));
        score += envelopeSumDefectReportSlotRes;
        String decideDefectReportUpgradeLadderRes = VTSDefectReportPolicy.decideDefectReportUpgradeLadder(units * 4L + 7L, units * 6L + 4L);
        notes = notes + ("|" + decideDefectReportUpgradeLadderRes);
        boolean reactDefectReportRampAcceptsRes = VTSDefectReportHandler.reactDefectReportRampAccepts("triage", 1069L, 2436L);
        if (reactDefectReportRampAcceptsRes) score += 7L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long backoffDefectReportRes = VTSDefectReport.backoffDefectReport(1449L, 103L, 178L);
        score += backoffDefectReportRes;
        long carryOverDefectReportRes = VTSDefectReport.carryOverDefectReport(611L, 2051L, 929L);
        score += carryOverDefectReportRes;
        String validateDefectReportCouponVerdictRes = VTSDefectReportValidator.validateDefectReportCouponVerdict(2006L, 1226L);
        notes = notes + (";" + validateDefectReportCouponVerdictRes);
        long steppedPenaltyDefectReportRes = VTSDefectReport.steppedPenaltyDefectReport(2486L, 259L);
        score += steppedPenaltyDefectReportRes;
        boolean vetDefectReportCrewOkRes = VTSDefectReportValidator.vetDefectReportCrewOk(units * 6L + 2L, units * 6L + 14L, units * 5L + 34L);
        if (vetDefectReportCrewOkRes) score += 5L;
        long trendDefectReportOutlookRes = VTSDefectReport.trendDefectReportOutlook(new ArrayList<>(List.of(85L, 69L, 36L)), 2319L);
        score += trendDefectReportOutlookRes;
        String summaryDefectReportSlotRes = VTSDefectReportMapper.summaryDefectReportSlot(units * 7L + 11L, units * 5L + 21L, units * 2L + 1L);
        notes = notes + ("/" + summaryDefectReportSlotRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateDefectReportRes = VTSDefectReport.isDuplicateDefectReport(new ArrayList<>(List.of(units * 7L + 9L, units * 3L + 11L, units * 1L + 7L, units * 4L + 10L)), units * 1L + 10L, units * 6L + 4L);
        if (isDuplicateDefectReportRes) score += 9L;
        double takeoffMassKgDefectReportStandRes = VTSDefectReportCalc.takeoffMassKgDefectReportStand((double) units * 3.16 + 20.0, (double) units * 1.81 + 15.7, (double) units * 1.79 + 12.5, (double) units * 0.84 + 23.0);
        score += (long) takeoffMassKgDefectReportStandRes;
        double turnBufferMinDefectReportTurnRes = VTSDefectReportCalc.turnBufferMinDefectReportTurn((double) units * 0.64 + 16.6, (double) units * 3.39 + 26.6, (double) units * 1.0 + 22.2, (double) units * 1.49 + 29.1);
        score += (long) turnBufferMinDefectReportTurnRes;
        List<Long> tallyBandsDefectReportBlockRes = VTSDefectReportJob.tallyBandsDefectReportBlock(new ArrayList<>(List.of(units * 6L + 28L, units * 3L + 6L, units * 3L + 11L, units * 7L + 33L, units * 4L + 24L)));
        score += tallyBandsDefectReportBlockRes.size();
        String inspectDefectReportCargoNotesRes = VTSDefectReportValidator.inspectDefectReportCargoNotes(units * 5L + 36L, units * 9L + 39L);
        notes = notes + (";" + inspectDefectReportCargoNotesRes);
        String negotiateDefectReportBeltRes = VTSDefectReportAdapter.negotiateDefectReportBelt(62L, "CARGO");
        notes = notes + ("," + negotiateDefectReportBeltRes);
        long unmatchedDefectReportRes = VTSDefectReport.unmatchedDefectReport(new ArrayList<>(List.of(units * 2L + 29L, units * 8L + 16L, units * 7L + 8L, units * 7L + 10L)), new ArrayList<>(List.of(units * 3L + 19L, units * 3L + 4L, units * 8L + 7L)), units * 7L + 39L);
        score += unmatchedDefectReportRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexDefectReportRes = VTSDefectReport.bandIndexDefectReport(units * 1L + 40L, new ArrayList<>(List.of(units * 4L + 17L, units * 8L + 23L, units * 2L + 24L, units * 7L + 21L, units * 8L + 23L)));
        score += bandIndexDefectReportRes;
        String wrapDefectReportLoadRes = VTSDefectReportAdapter.wrapDefectReportLoad("UPLIFT", 1350L);
        notes = notes + ("|" + wrapDefectReportLoadRes);
        long nextRunDefectReportDeiceRes = VTSDefectReportSchedule.nextRunDefectReportDeice(units * 9L + 26L);
        score += nextRunDefectReportDeiceRes;
        List<Long> tallyBandsDefectReportRadarRes = VTSDefectReportJob.tallyBandsDefectReportRadar(new ArrayList<>(List.of(units * 5L + 18L, units * 9L + 3L, units * 6L + 14L)));
        score += tallyBandsDefectReportRadarRes.size();
        long roundedPriceDefectReportRes = VTSDefectReport.roundedPriceDefectReport(364L, 2454L, true);
        score += roundedPriceDefectReportRes;
        long envelopeSumDefectReportTaxiRes = VTSDefectReportAdapter.envelopeSumDefectReportTaxi(new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 5L, units * 5L + 31L)));
        score += envelopeSumDefectReportTaxiRes;
        long weighDefectReportPriorityRes = VTSDefectReport.weighDefectReportPriority(2788L, 1393L, 881L, true);
        score += weighDefectReportPriorityRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumDefectReportSectorRes = VTSDefectReportAdapter.envelopeSumDefectReportSector(new ArrayList<>(List.of(units * 5L + 33L, units * 5L + 3L, units * 5L + 28L)));
        score += envelopeSumDefectReportSectorRes;
        long pointsLoadingDefectReportRes = VTSDefectReport.pointsLoadingDefectReport(2921L, 455L);
        score += pointsLoadingDefectReportRes;
        long accrueLateDefectReportRes = VTSDefectReport.accrueLateDefectReport(2889L, 750L);
        score += accrueLateDefectReportRes;
        String stampDefectReportGalleyRes = VTSDefectReportAuditHook.stampDefectReportGalley("desk", "agent", 371L, 162L);
        notes = notes + ("/" + stampDefectReportGalleyRes);
        long spreadOfDefectReportLoungeRes = VTSDefectReportJob.spreadOfDefectReportLounge(new ArrayList<>(List.of(units * 7L + 11L, units * 4L + 13L, units * 4L + 32L)));
        score += spreadOfDefectReportLoungeRes;
        String encodeDefectReportRadarRes = VTSDefectReportAdapter.encodeDefectReportRadar(units * 7L + 26L);
        notes = notes + ("," + encodeDefectReportRadarRes);
        String labelDefectReportTailRes = VTSDefectReportMapper.labelDefectReportTail(units * 7L + 10L, units * 3L + 24L, units * 6L + 17L);
        notes = notes + ("/" + labelDefectReportTailRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestDefectReportBeltRes = VTSDefectReportMapper.digestDefectReportBelt(units * 4L + 34L, units * 7L + 15L);
        notes = notes + (";" + digestDefectReportBeltRes);
        String exportDefectReportManifestRes = VTSDefectReportMapper.exportDefectReportManifest(units * 5L + 9L, units * 3L + 10L, units * 7L + 25L);
        notes = notes + ("," + exportDefectReportManifestRes);
        long envelopeSumDefectReportApronRes = VTSDefectReportAdapter.envelopeSumDefectReportApron(new ArrayList<>(List.of(units * 8L + 23L, units * 3L + 26L, units * 7L + 2L, units * 3L + 40L, units * 5L + 14L)));
        score += envelopeSumDefectReportApronRes;
        long excessDefectReportDispatchRes = VTSDefectReportJob.excessDefectReportDispatch(new ArrayList<>(List.of(22L, 13L, 20L, 39L, 71L)), 2295L);
        score += excessDefectReportDispatchRes;
        long runningBalanceDefectReportSlottingRes = VTSDefectReportJob.runningBalanceDefectReportSlotting(new ArrayList<>(List.of(units * 9L + 36L, units * 5L + 16L, units * 3L + 1L, units * 4L + 1L, units * 4L + 3L)), units * 7L + 38L);
        score += runningBalanceDefectReportSlottingRes;
        String checkpointDefectReportTurnRes = VTSDefectReportAuditHook.checkpointDefectReportTurn("batch", 1674L);
        notes = notes + ("," + checkpointDefectReportTurnRes);
        long freeUnitDefectReportRes = VTSDefectReport.freeUnitDefectReport(units * 1L + 1L, units * 5L + 22L);
        score += freeUnitDefectReportRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageDefectReportRes = VTSDefectReport.ageDefectReport(units * 9L + 18L, units * 1L + 32L);
        score += ageDefectReportRes;
        String stampDefectReportBoardingRes = VTSDefectReportAuditHook.stampDefectReportBoarding(caseId + "-c", caseId + "-a", units * 2L + 31L, units * 1L + 9L);
        notes = notes + (";" + stampDefectReportBoardingRes);
        String calendarDefectReportRes = VTSDefectReport.calendarDefectReport(units * 1L + 19L, units * 8L + 28L);
        notes = notes + ("/" + calendarDefectReportRes);
        long ladderDefectReportChargeRes = VTSDefectReport.ladderDefectReportCharge(1719L, 1239L);
        score += ladderDefectReportChargeRes;
        String checkpointDefectReportMealRes = VTSDefectReportAuditHook.checkpointDefectReportMeal("agent", 1057L);
        notes = notes + ("/" + checkpointDefectReportMealRes);
        String routeDefectReportLoadMemberRes = VTSDefectReportPolicy.routeDefectReportLoadMember(units * 6L + 5L, units * 7L + 29L, (units % 2L) == 1L);
        notes = notes + ("," + routeDefectReportLoadMemberRes);
        long locateDefectReportTwinRes = VTSDefectReport.locateDefectReportTwin(new ArrayList<>(List.of(units * 5L + 33L, units * 2L + 30L, units * 7L + 35L)), units * 6L + 20L, units * 7L + 32L);
        score += locateDefectReportTwinRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgDefectReportStandTaxiRes = VTSDefectReportCalc.takeoffMassKgDefectReportStandTaxi((double) units * 1.64 + 12.6, (double) units * 3.3 + 19.0, (double) units * 3.66 + 28.7, (double) units * 3.57 + 9.1);
        score += (long) takeoffMassKgDefectReportStandTaxiRes;
        String routeDefectReportBagTreeRes = VTSDefectReportPolicy.routeDefectReportBagTree(units * 4L + 19L, units * 9L + 24L, units * 7L + 33L);
        notes = notes + ("/" + routeDefectReportBagTreeRes);
        long approvalForDefectReportRes = VTSDefectReport.approvalForDefectReport(units * 3L + 9L, units * 5L + 38L);
        score += approvalForDefectReportRes;
        String trailDefectReportMealRes = VTSDefectReportAuditHook.trailDefectReportMeal("agent", "desk", 1281L, 1928L);
        notes = notes + ("|" + trailDefectReportMealRes);
        long longestStreakDefectReportSlotRes = VTSDefectReportJob.longestStreakDefectReportSlot(new ArrayList<>(List.of(11L, 44L, 61L, 20L, 25L)), 1696L);
        score += longestStreakDefectReportSlotRes;
        double deiceFluidLitresDefectReportDispatchRes = VTSDefectReportCalc.deiceFluidLitresDefectReportDispatch((double) units * 2.65 + 24.8, (double) units * 1.85 + 13.0, (double) units * 1.34 + 8.2);
        score += (long) deiceFluidLitresDefectReportDispatchRes;
        String severityDefectReportHoldRes = VTSDefectReportAuditHook.severityDefectReportHold(caseId + "-a", units * 1L + 35L, units * 7L + 8L);
        notes = notes + ("," + severityDefectReportHoldRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateDefectReportHoldOkRes = VTSDefectReportValidator.validateDefectReportHoldOk(units * 5L + 31L, units * 9L + 32L, units * 5L + 5L);
        if (validateDefectReportHoldOkRes) score += 4L;
        double ancillaryShareDefectReportStandRes = VTSDefectReportCalc.ancillaryShareDefectReportStand((double) units * 3.64 + 21.7, (double) units * 2.25 + 26.2);
        score += (long) ancillaryShareDefectReportStandRes;
        long reconcileDefectReportRes = VTSDefectReport.reconcileDefectReport(new ArrayList<>(List.of(64L, 65L, 76L, 55L, 45L)), new ArrayList<>(List.of(29L, 65L, 12L, 55L)), 2665L);
        score += reconcileDefectReportRes;
        String summaryDefectReportFareRes = VTSDefectReportMapper.summaryDefectReportFare(units * 5L + 40L, units * 1L + 28L, units * 5L + 3L);
        notes = notes + ("|" + summaryDefectReportFareRes);
        long decodeDefectReportFuelRes = VTSDefectReportAdapter.decodeDefectReportFuel("WEATHER");
        score += decodeDefectReportFuelRes;
        long runningBalanceDefectReportPushbackRes = VTSDefectReportJob.runningBalanceDefectReportPushback(new ArrayList<>(List.of(units * 1L + 18L, units * 2L + 24L, units * 4L + 24L, units * 5L + 11L)), units * 4L + 9L);
        score += runningBalanceDefectReportPushbackRes;
        long nextRunDefectReportPalletRes = VTSDefectReportSchedule.nextRunDefectReportPallet(2340L);
        score += nextRunDefectReportPalletRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularDefectReportKeyRes = VTSDefectReport.modularDefectReportKey(288L);
        score += modularDefectReportKeyRes;
        String gradeDefectReportRerouteMemberRes = VTSDefectReportPolicy.gradeDefectReportRerouteMember(1684L, 63L, true);
        notes = notes + ("," + gradeDefectReportRerouteMemberRes);
        long sampledSumDefectReportDeiceRes = VTSDefectReportJob.sampledSumDefectReportDeice(new ArrayList<>(List.of(units * 7L + 6L, units * 8L + 13L, units * 6L + 18L)));
        score += sampledSumDefectReportDeiceRes;
        long penaltyDefectReportDelayRes = VTSDefectReport.penaltyDefectReportDelay(55L, 669L);
        score += penaltyDefectReportDelayRes;
        long vetDefectReportLoungeMaskRes = VTSDefectReportValidator.vetDefectReportLoungeMask(1638L, 684L);
        score += vetDefectReportLoungeMaskRes;
        String labelDefectReportLoungeRes = VTSDefectReportMapper.labelDefectReportLounge(units * 6L + 25L, units * 4L + 11L, units * 7L + 35L);
        notes = notes + (";" + labelDefectReportLoungeRes);
        long sampledSumDefectReportManifestRes = VTSDefectReportJob.sampledSumDefectReportManifest(new ArrayList<>(List.of(units * 2L + 29L, units * 7L + 5L, units * 1L + 31L, units * 9L + 1L, units * 4L + 21L)));
        score += sampledSumDefectReportManifestRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkDefectReportFuelVerdictRes = VTSDefectReportValidator.checkDefectReportFuelVerdict(units * 8L + 35L, units * 8L + 30L);
        notes = notes + ("|" + checkDefectReportFuelVerdictRes);
        String respondDefectReportDispatchStrictRes = VTSDefectReportHandler.respondDefectReportDispatchStrict("triage", 600L, 40L);
        notes = notes + ("|" + respondDefectReportDispatchStrictRes);
        long missedRunsDefectReportFuelRes = VTSDefectReportSchedule.missedRunsDefectReportFuel(units * 9L + 26L, units * 6L + 33L);
        score += missedRunsDefectReportFuelRes;
        String stampDefectReportHoldRes = VTSDefectReportAuditHook.stampDefectReportHold(caseId + "-b", caseId + "-c", units * 6L + 30L, units * 5L + 7L);
        notes = notes + ("," + stampDefectReportHoldRes);
        String windowNowDefectReportWeatherRes = VTSDefectReportSchedule.windowNowDefectReportWeather(units * 4L + 9L, units * 7L + 16L);
        notes = notes + ("/" + windowNowDefectReportWeatherRes);
        long countSwitchesDefectReportRes = VTSDefectReport.countSwitchesDefectReport(new ArrayList<>(List.of(units * 1L + 29L, units * 6L + 36L, units * 3L + 22L, units * 9L + 24L, units * 3L + 13L)));
        score += countSwitchesDefectReportRes;
        long batchCountDefectReportCabinUpgradeRes = VTSDefectReportJob.batchCountDefectReportCabinUpgrade(new ArrayList<>(List.of(77L, 73L, 49L, 7L)), 563L);
        score += batchCountDefectReportCabinUpgradeRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketDefectReportRes = VTSDefectReport.bucketDefectReport(972L, 2245L);
        score += bucketDefectReportRes;
        long screenDefectReportCargoMaskRes = VTSDefectReportValidator.screenDefectReportCargoMask(894L, 810L);
        score += screenDefectReportCargoMaskRes;
        String gradeDefectReportRampScoreRes = VTSDefectReportPolicy.gradeDefectReportRampScore(2007L, 1714L, 2425L);
        notes = notes + ("," + gradeDefectReportRampScoreRes);
        String routeDefectReportMileageRes = VTSDefectReportPolicy.routeDefectReportMileage(units * 6L + 28L, units * 2L + 18L, units * 9L + 18L);
        notes = notes + ("/" + routeDefectReportMileageRes);
        long envelopeSumDefectReportCargoRes = VTSDefectReportAdapter.envelopeSumDefectReportCargo(new ArrayList<>(List.of(units * 4L + 20L, units * 7L + 3L, units * 7L + 29L, units * 2L + 31L, units * 4L + 11L)));
        score += envelopeSumDefectReportCargoRes;
        double ancillaryShareDefectReportWeatherRes = VTSDefectReportCalc.ancillaryShareDefectReportWeather((double) units * 3.7 + 7.8, (double) units * 3.34 + 27.7);
        score += (long) ancillaryShareDefectReportWeatherRes;
        long nextRunDefectReportBlockRes = VTSDefectReportSchedule.nextRunDefectReportBlock(units * 2L + 12L);
        score += nextRunDefectReportBlockRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondDefectReportStandStrictRes = VTSDefectReportHandler.respondDefectReportStandStrict("reroute", 445L, 11L);
        notes = notes + ("/" + respondDefectReportStandStrictRes);
        String windowNowDefectReportBlockRes = VTSDefectReportSchedule.windowNowDefectReportBlock(528L, 359L);
        notes = notes + ("," + windowNowDefectReportBlockRes);
        String wrapDefectReportGateRes = VTSDefectReportAdapter.wrapDefectReportGate("??", 1015L);
        notes = notes + ("," + wrapDefectReportGateRes);
        boolean isDueDefectReportCouponRes = VTSDefectReportSchedule.isDueDefectReportCoupon(1824L, 278L, 1707L);
        if (isDueDefectReportCouponRes) score += 4L;
        double reserveFuelKgDefectReportCargoRes = VTSDefectReportCalc.reserveFuelKgDefectReportCargo((double) units * 2.28 + 21.5, (double) units * 3.59 + 1.1, (double) units * 3.08 + 10.7);
        score += (long) reserveFuelKgDefectReportCargoRes;
        String negotiateDefectReportUpgradeRes = VTSDefectReportAdapter.negotiateDefectReportUpgrade(1734L, "LOUNGE");
        notes = notes + (";" + negotiateDefectReportUpgradeRes);
        String screenDefectReportGateVerdictRes = VTSDefectReportValidator.screenDefectReportGateVerdict(1644L, 2181L, 198L);
        notes = notes + (";" + screenDefectReportGateVerdictRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationDefectReportDispatchRes = VTSDefectReportCalc.delayCompensationDefectReportDispatch((double) units * 1.91 + 6.5, (double) units * 1.67 + 10.4, (double) units * 2.69 + 20.7, (double) units * 1.4 + 26.7, (double) units * 1.19 + 21.0);
        score += (long) delayCompensationDefectReportDispatchRes;
        long tallyDefectReportFuelRateRes = VTSDefectReport.tallyDefectReportFuelRate(2157L);
        score += tallyDefectReportFuelRateRes;
        boolean isEligibleDefectReportRes = VTSDefectReport.isEligibleDefectReport(1735L, 2237L, 2687L);
        if (isEligibleDefectReportRes) score += 3L;
        double crewDutyHoursDefectReportBlockRes = VTSDefectReportCalc.crewDutyHoursDefectReportBlock((double) units * 3.1 + 23.9, (double) units * 2.16 + 11.8, (double) units * 1.3 + 17.9);
        score += (long) crewDutyHoursDefectReportBlockRes;
        long longestStreakDefectReportPaxRes = VTSDefectReportJob.longestStreakDefectReportPax(new ArrayList<>(List.of(58L, 76L, 38L)), 1570L);
        score += longestStreakDefectReportPaxRes;
        long spreadOfDefectReportFareRes = VTSDefectReportJob.spreadOfDefectReportFare(new ArrayList<>(List.of(units * 1L + 29L, units * 4L + 14L, units * 7L + 22L)));
        score += spreadOfDefectReportFareRes;
        long reactDefectReportLoadWeightRes = VTSDefectReportHandler.reactDefectReportLoadWeight("unknown", 1545L, 1652L);
        score += reactDefectReportLoadWeightRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumDefectReportStandRes = VTSDefectReportJob.sampledSumDefectReportStand(new ArrayList<>(List.of(units * 2L + 13L, units * 4L + 11L, units * 8L + 34L, units * 4L + 35L)));
        score += sampledSumDefectReportStandRes;
        double turnBufferMinDefectReportBoardingRes = VTSDefectReportCalc.turnBufferMinDefectReportBoarding((double) units * 0.56 + 18.7, (double) units * 1.2 + 1.8, (double) units * 3.55 + 1.2, (double) units * 0.51 + 8.1);
        score += (long) turnBufferMinDefectReportBoardingRes;
        String wrapDefectReportTurnRes = VTSDefectReportAdapter.wrapDefectReportTurn("TAIL", 612L);
        notes = notes + ("|" + wrapDefectReportTurnRes);
        String respondDefectReportFareStrictRes = VTSDefectReportHandler.respondDefectReportFareStrict("rectify", 2162L, 41L);
        notes = notes + ("|" + respondDefectReportFareStrictRes);
        long missedRunsDefectReportRampRes = VTSDefectReportSchedule.missedRunsDefectReportRamp(units * 5L + 21L, units * 7L + 31L);
        score += missedRunsDefectReportRampRes;
        long batchCountDefectReportCabinPaxRes = VTSDefectReportJob.batchCountDefectReportCabinPax(new ArrayList<>(List.of(90L, 49L, 45L, 47L, 10L)), 2654L);
        score += batchCountDefectReportCabinPaxRes;
        String decideDefectReportGalleyScoreRes = VTSDefectReportPolicy.decideDefectReportGalleyScore(634L, 59L, 851L);
        notes = notes + (";" + decideDefectReportGalleyScoreRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgDefectReportPaxRes = VTSDefectReportCalc.tripFuelKgDefectReportPax((double) units * 1.85 + 11.9, (double) units * 3.3 + 29.0, (double) units * 1.08 + 2.2, (double) units * 2.68 + 21.9);
        score += (long) tripFuelKgDefectReportPaxRes;
        String rateDefectReportGateScoreRes = VTSDefectReportPolicy.rateDefectReportGateScore(units * 8L + 27L, units * 9L + 5L, units * 8L + 26L);
        notes = notes + ("|" + rateDefectReportGateScoreRes);
        long averageDefectReportWeightedRes = VTSDefectReport.averageDefectReportWeighted(new ArrayList<>(List.of(4L, 21L, 1L)), new ArrayList<>(List.of(4L, 69L, 27L, 30L, 9L)));
        score += averageDefectReportWeightedRes;
        boolean canProcessDefectReportRes = VTSDefectReport.canProcessDefectReport(units * 7L + 8L, units * 5L + 34L, units * 3L + 1L);
        if (canProcessDefectReportRes) score += 1L;
        long prorateDefectReportDaysRes = VTSDefectReport.prorateDefectReportDays(units * 6L + 15L, units * 8L + 12L, units * 4L + 5L);
        score += prorateDefectReportDaysRes;
        double ancillaryShareDefectReportGalleyRes = VTSDefectReportCalc.ancillaryShareDefectReportGalley((double) units * 1.25 + 9.5, (double) units * 3.59 + 13.6);
        score += (long) ancillaryShareDefectReportGalleyRes;
        long excessDefectReportGalleyRes = VTSDefectReportJob.excessDefectReportGalley(new ArrayList<>(List.of(units * 5L + 22L, units * 1L + 5L, units * 6L + 8L)), units * 4L + 2L);
        score += excessDefectReportGalleyRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayDefectReportGalleyRes = VTSDefectReportSchedule.nextOpenDayDefectReportGalley(707L, new ArrayList<>(List.of(62L, 16L, 4L, 48L, 70L)));
        score += nextOpenDayDefectReportGalleyRes;
        String summaryDefectReportGateRes = VTSDefectReportMapper.summaryDefectReportGate(units * 7L + 25L, units * 1L + 24L);
        notes = notes + ("," + summaryDefectReportGateRes);
        String vetDefectReportTaxiNotesRes = VTSDefectReportValidator.vetDefectReportTaxiNotes(308L, 1318L);
        notes = notes + ("," + vetDefectReportTaxiNotesRes);
        long vetDefectReportCouponMaskRes = VTSDefectReportValidator.vetDefectReportCouponMask(2749L, 2163L);
        score += vetDefectReportCouponMaskRes;
        boolean handleDefectReportLoungeAcceptsRes = VTSDefectReportHandler.handleDefectReportLoungeAccepts("rectify", units * 5L + 12L, units * 9L + 40L);
        if (handleDefectReportLoungeAcceptsRes) score += 3L;
        String inspectDefectReportFuelNotesRes = VTSDefectReportValidator.inspectDefectReportFuelNotes(2442L, 1330L, 1840L);
        notes = notes + ("|" + inspectDefectReportFuelNotesRes);
        String routeDefectReportUpgradeMemberRes = VTSDefectReportPolicy.routeDefectReportUpgradeMember(units * 9L + 40L, units * 2L + 23L, (units % 2L) == 1L);
        notes = notes + ("/" + routeDefectReportUpgradeMemberRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkDefectReportTaxiOkRes = VTSDefectReportValidator.checkDefectReportTaxiOk(307L, 458L, 2167L);
        if (checkDefectReportTaxiOkRes) score += 4L;
        String stampDefectReportRes = VTSDefectReport.stampDefectReport("batch", "desk", 1003L, 530L);
        notes = notes + ("," + stampDefectReportRes);
        long batchCountDefectReportApronRes = VTSDefectReportJob.batchCountDefectReportApron(new ArrayList<>(List.of(2L, 90L, 44L, 68L, 54L)), 215L);
        score += batchCountDefectReportApronRes;
        String classifyDefectReportLoadRes = VTSDefectReport.classifyDefectReportLoad((double) units * 3.52 + 5.5, (double) units * 3.57 + 26.5, (double) units * 1.27 + 13.5);
        notes = notes + ("|" + classifyDefectReportLoadRes);
        long priceDefectReportStandWeightRes = VTSDefectReport.priceDefectReportStandWeight(units * 2L + 2L);
        score += priceDefectReportStandWeightRes;
        String hysteresisDefectReportRes = VTSDefectReport.hysteresisDefectReport(850L, "batch");
        notes = notes + ("|" + hysteresisDefectReportRes);
        String vetDefectReportStandNotesRes = VTSDefectReportValidator.vetDefectReportStandNotes(1859L, 2215L, 474L);
        notes = notes + ("|" + vetDefectReportStandNotesRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenDefectReportDispatchVerdictRes = VTSDefectReportValidator.screenDefectReportDispatchVerdict(units * 7L + 27L, units * 5L + 19L);
        notes = notes + ("|" + screenDefectReportDispatchVerdictRes);
        double ancillaryShareDefectReportStandTailRes = VTSDefectReportCalc.ancillaryShareDefectReportStandTail((double) units * 2.36 + 17.5, (double) units * 1.11 + 22.2);
        score += (long) ancillaryShareDefectReportStandTailRes;
        String classifyDefectReportSlotMemberRes = VTSDefectReportPolicy.classifyDefectReportSlotMember(1972L, 1973L, true);
        notes = notes + ("," + classifyDefectReportSlotMemberRes);
        double turnBufferMinDefectReportRampRes = VTSDefectReportCalc.turnBufferMinDefectReportRamp((double) units * 0.75 + 25.4, (double) units * 2.53 + 20.1, (double) units * 2.76 + 27.8, (double) units * 1.15 + 4.5);
        score += (long) turnBufferMinDefectReportRampRes;
        long excessDefectReportHangarRes = VTSDefectReportJob.excessDefectReportHangar(new ArrayList<>(List.of(34L, 49L, 36L, 4L, 43L)), 893L);
        score += excessDefectReportHangarRes;
        String routeDefectReportBagLadderRes = VTSDefectReportPolicy.routeDefectReportBagLadder(1045L, 1186L);
        notes = notes + ("/" + routeDefectReportBagLadderRes);
        String auditDefectReportUpliftRes = VTSDefectReportAuditHook.auditDefectReportUplift(caseId + "-b", caseId + "-b", units * 9L + 17L, units * 7L + 16L);
        notes = notes + (";" + auditDefectReportUpliftRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleDefectReportSlotAmountRes = VTSDefectReportHandler.handleDefectReportSlotAmount("coupon", units * 7L + 4L, units * 4L + 34L);
        score += handleDefectReportSlotAmountRes;
        String digestDefectReportUpliftRes = VTSDefectReportMapper.digestDefectReportUplift(units * 5L + 37L, units * 4L + 5L);
        notes = notes + (";" + digestDefectReportUpliftRes);
        long excessDefectReportGateRes = VTSDefectReportJob.excessDefectReportGate(new ArrayList<>(List.of(units * 2L + 12L, units * 7L + 20L, units * 4L + 29L)), units * 4L + 19L);
        score += excessDefectReportGateRes;
        String labelDefectReportHangarRes = VTSDefectReportMapper.labelDefectReportHangar(units * 1L + 19L, units * 4L + 17L, units * 3L + 11L);
        notes = notes + (";" + labelDefectReportHangarRes);
        boolean handleDefectReportUpgradeAcceptsRes = VTSDefectReportHandler.handleDefectReportUpgradeAccepts("rectify", 1692L, 1961L);
        if (handleDefectReportUpgradeAcceptsRes) score += 9L;
        boolean handleDefectReportHangarAcceptsRes = VTSDefectReportHandler.handleDefectReportHangarAccepts("rectify", 2675L, 1698L);
        if (handleDefectReportHangarAcceptsRes) score += 6L;
        long inspectDefectReportDispatchErrorsRes = VTSDefectReportValidator.inspectDefectReportDispatchErrors(678L, 2615L);
        score += inspectDefectReportDispatchErrorsRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitDefectReportCreditRes = VTSDefectReport.splitDefectReportCredit(1438L, 2855L, 1433L);
        score += splitDefectReportCreditRes;
        String receiveDefectReportTailStrictRes = VTSDefectReportHandler.receiveDefectReportTailStrict("crew", 463L, 59L);
        notes = notes + (";" + receiveDefectReportTailStrictRes);
        List<Long> spreadDefectReportRes = VTSDefectReport.spreadDefectReport(37L, new ArrayList<>(List.of(55L, 72L, 29L, 80L, 63L)));
        score += spreadDefectReportRes.size();
        long receiveDefectReportDeiceWeightRes = VTSDefectReportHandler.receiveDefectReportDeiceWeight("defer", 935L, 2411L);
        score += receiveDefectReportDeiceWeightRes;
        long runningBalanceDefectReportDeiceRes = VTSDefectReportJob.runningBalanceDefectReportDeice(new ArrayList<>(List.of(units * 7L + 39L, units * 3L + 3L, units * 8L + 26L, units * 4L + 3L)), units * 2L + 18L);
        score += runningBalanceDefectReportDeiceRes;
        String receiveDefectReportDeiceRes = VTSDefectReportHandler.receiveDefectReportDeice("triage", 1349L);
        notes = notes + ("," + receiveDefectReportDeiceRes);
        String rateDefectReportUpliftScoreRes = VTSDefectReportPolicy.rateDefectReportUpliftScore(1290L, 2541L, 2516L);
        notes = notes + (";" + rateDefectReportUpliftScoreRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // DefectReport review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateDefectReportLoadRes = VTSDefectReportAdapter.negotiateDefectReportLoad(1534L, "UPLIFT");
        notes = notes + ("," + negotiateDefectReportLoadRes);
        double yieldPerMileDefectReportKioskRes = VTSDefectReportCalc.yieldPerMileDefectReportKiosk((double) units * 3.67 + 20.6, (double) units * 1.29 + 18.8);
        score += (long) yieldPerMileDefectReportKioskRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewDefectReport(String caseId, long units) {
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
