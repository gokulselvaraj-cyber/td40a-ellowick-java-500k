package com.vantersea.revenue;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one InvoiceRun: runs every rule and layer of the entity in steps. */
public final class VTSInvoiceRunReview {
    private VTSInvoiceRunReview() {}

    // InvoiceRun review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfInvoiceRunBagRes = VTSInvoiceRunJob.spreadOfInvoiceRunBag(new ArrayList<>(List.of(units * 1L + 29L, units * 7L + 40L, units * 6L + 32L, units * 1L + 3L, units * 9L + 20L)));
        score += spreadOfInvoiceRunBagRes;
        String exportInvoiceRunRadarRes = VTSInvoiceRunMapper.exportInvoiceRunRadar(units * 4L + 15L, units * 6L + 6L);
        notes = notes + ("|" + exportInvoiceRunRadarRes);
        boolean checkInvoiceRunHangarOkRes = VTSInvoiceRunValidator.checkInvoiceRunHangarOk(550L, 2053L);
        if (checkInvoiceRunHangarOkRes) score += 3L;
        String classifyInvoiceRunLoungeScoreRes = VTSInvoiceRunPolicy.classifyInvoiceRunLoungeScore(units * 8L + 9L, units * 4L + 13L, units * 9L + 20L);
        notes = notes + ("|" + classifyInvoiceRunLoungeScoreRes);
        String checkpointInvoiceRunSlotRes = VTSInvoiceRunAuditHook.checkpointInvoiceRunSlot("batch", 2036L);
        notes = notes + ("," + checkpointInvoiceRunSlotRes);
        boolean screenInvoiceRunSectorRes = VTSInvoiceRunValidator.screenInvoiceRunSector(2472L, 140L, 53L);
        if (screenInvoiceRunSectorRes) score += 5L;
        long collapseRepeatsInvoiceRunPalletRes = VTSInvoiceRunJob.collapseRepeatsInvoiceRunPallet(new ArrayList<>(List.of(units * 1L + 37L, units * 8L + 6L, units * 6L + 10L, units * 2L + 21L)));
        score += collapseRepeatsInvoiceRunPalletRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryInvoiceRunSlotRes = VTSInvoiceRunMapper.summaryInvoiceRunSlot(units * 3L + 3L, units * 5L + 32L);
        notes = notes + (";" + summaryInvoiceRunSlotRes);
        String digestInvoiceRunApronRes = VTSInvoiceRunMapper.digestInvoiceRunApron(units * 2L + 31L, units * 4L + 36L, units * 2L + 28L);
        notes = notes + ("/" + digestInvoiceRunApronRes);
        String checkpointInvoiceRunWeatherRes = VTSInvoiceRunAuditHook.checkpointInvoiceRunWeather("ops", 1554L);
        notes = notes + ("/" + checkpointInvoiceRunWeatherRes);
        long nextOpenDayInvoiceRunBagRes = VTSInvoiceRunSchedule.nextOpenDayInvoiceRunBag(569L, new ArrayList<>(List.of(81L, 29L, 1L, 41L)));
        score += nextOpenDayInvoiceRunBagRes;
        String negotiateInvoiceRunConnectRes = VTSInvoiceRunAdapter.negotiateInvoiceRunConnect(2260L, "TAIL");
        notes = notes + (";" + negotiateInvoiceRunConnectRes);
        String snapshotInvoiceRunTaxiRes = VTSInvoiceRunMapper.snapshotInvoiceRunTaxi(units * 9L + 35L, units * 2L + 36L, units * 8L + 36L);
        notes = notes + (";" + snapshotInvoiceRunTaxiRes);
        boolean inspectInvoiceRunGateOkRes = VTSInvoiceRunValidator.inspectInvoiceRunGateOk(2875L, 246L, 2967L);
        if (inspectInvoiceRunGateOkRes) score += 1L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetInvoiceRunManifestMaskRes = VTSInvoiceRunValidator.vetInvoiceRunManifestMask(units * 8L + 3L, units * 1L + 35L);
        score += vetInvoiceRunManifestMaskRes;
        boolean withinLimitInvoiceRunRes = VTSInvoiceRun.withinLimitInvoiceRun((double) units * 2.63 + 11.9, (double) units * 2.27 + 5.4, (double) units * 3.27 + 19.9);
        if (withinLimitInvoiceRunRes) score += 2L;
        long sampledSumInvoiceRunDispatchRes = VTSInvoiceRunJob.sampledSumInvoiceRunDispatch(new ArrayList<>(List.of(units * 4L + 19L, units * 2L + 28L, units * 6L + 4L, units * 8L + 27L)));
        score += sampledSumInvoiceRunDispatchRes;
        long reactInvoiceRunWeatherAmountRes = VTSInvoiceRunHandler.reactInvoiceRunWeatherAmount("unknown", 1756L, 2324L);
        score += reactInvoiceRunWeatherAmountRes;
        long bestOfferInvoiceRunRes = VTSInvoiceRun.bestOfferInvoiceRun(1582L, 463L, false);
        score += bestOfferInvoiceRunRes;
        String gradeInvoiceRunLoadScoreRes = VTSInvoiceRunPolicy.gradeInvoiceRunLoadScore(2062L, 1269L, 53L);
        notes = notes + (";" + gradeInvoiceRunLoadScoreRes);
        boolean isDuplicateInvoiceRunRes = VTSInvoiceRun.isDuplicateInvoiceRun(new ArrayList<>(List.of(71L, 63L, 89L, 36L)), 32L, 531L);
        if (isDuplicateInvoiceRunRes) score += 3L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForInvoiceRunRes = VTSInvoiceRun.approvalForInvoiceRun(units * 7L + 24L, units * 3L + 14L);
        score += approvalForInvoiceRunRes;
        double bagExcessFeeInvoiceRunGateRes = VTSInvoiceRunCalc.bagExcessFeeInvoiceRunGate((double) units * 1.59 + 29.4, (double) units * 3.07 + 25.8, (double) units * 2.02 + 7.4, (double) units * 0.96 + 23.4);
        score += (long) bagExcessFeeInvoiceRunGateRes;
        double crewDutyHoursInvoiceRunPaxRes = VTSInvoiceRunCalc.crewDutyHoursInvoiceRunPax((double) units * 2.84 + 5.9, (double) units * 1.26 + 25.0, (double) units * 1.91 + 25.5);
        score += (long) crewDutyHoursInvoiceRunPaxRes;
        long netDifferenceInvoiceRunRes = VTSInvoiceRun.netDifferenceInvoiceRun(new ArrayList<>(List.of(units * 4L + 21L, units * 6L + 29L, units * 5L + 30L, units * 2L + 11L, units * 8L + 37L)), new ArrayList<>(List.of(units * 6L + 9L, units * 1L + 40L, units * 8L + 13L, units * 7L + 29L, units * 4L + 32L)), units * 9L + 21L);
        score += netDifferenceInvoiceRunRes;
        String snapshotInvoiceRunUpliftRes = VTSInvoiceRunMapper.snapshotInvoiceRunUplift(units * 4L + 37L, units * 3L + 17L);
        notes = notes + (";" + snapshotInvoiceRunUpliftRes);
        String stampInvoiceRunRes = VTSInvoiceRun.stampInvoiceRun(caseId + "-c", caseId + "-d", units * 5L + 38L, units * 4L + 23L);
        notes = notes + (";" + stampInvoiceRunRes);
        String wrapInvoiceRunUpliftRes = VTSInvoiceRunAdapter.wrapInvoiceRunUplift("??", 660L);
        notes = notes + ("|" + wrapInvoiceRunUpliftRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long backoffInvoiceRunRes = VTSInvoiceRun.backoffInvoiceRun(units * 1L + 17L, units * 5L + 29L, units * 2L + 33L);
        score += backoffInvoiceRunRes;
        long trendInvoiceRunOutlookRes = VTSInvoiceRun.trendInvoiceRunOutlook(new ArrayList<>(List.of(6L, 18L, 77L)), 2692L);
        score += trendInvoiceRunOutlookRes;
        long decodeInvoiceRunHoldRes = VTSInvoiceRunAdapter.decodeInvoiceRunHold("GALLEY");
        score += decodeInvoiceRunHoldRes;
        long receiveInvoiceRunTurnAmountRes = VTSInvoiceRunHandler.receiveInvoiceRunTurnAmount("load", units * 8L + 38L, units * 3L + 33L);
        score += receiveInvoiceRunTurnAmountRes;
        long longestStreakInvoiceRunTurnRes = VTSInvoiceRunJob.longestStreakInvoiceRunTurn(new ArrayList<>(List.of(units * 9L + 10L, units * 6L + 28L, units * 1L + 31L, units * 6L + 33L)), units * 6L + 29L);
        score += longestStreakInvoiceRunTurnRes;
        long inspectInvoiceRunDeiceErrorsRes = VTSInvoiceRunValidator.inspectInvoiceRunDeiceErrors(units * 6L + 1L, units * 7L + 34L);
        score += inspectInvoiceRunDeiceErrorsRes;
        String hysteresisInvoiceRunRes = VTSInvoiceRun.hysteresisInvoiceRun(681L, "desk");
        notes = notes + ("," + hysteresisInvoiceRunRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueInvoiceRunRadarRes = VTSInvoiceRunSchedule.isDueInvoiceRunRadar(units * 9L + 14L, units * 5L + 24L, units * 1L + 22L);
        if (isDueInvoiceRunRadarRes) score += 8L;
        String gradeInvoiceRunTaxiTreeRes = VTSInvoiceRunPolicy.gradeInvoiceRunTaxiTree(units * 9L + 23L, units * 8L + 20L, units * 1L + 30L);
        notes = notes + ("," + gradeInvoiceRunTaxiTreeRes);
        double crewDutyHoursInvoiceRunRadarRes = VTSInvoiceRunCalc.crewDutyHoursInvoiceRunRadar((double) units * 2.39 + 16.9, (double) units * 1.12 + 9.3, (double) units * 0.99 + 29.2);
        score += (long) crewDutyHoursInvoiceRunRadarRes;
        String decideInvoiceRunApronRes = VTSInvoiceRunPolicy.decideInvoiceRunApron(193L, 346L, 973L);
        notes = notes + ("|" + decideInvoiceRunApronRes);
        long vetInvoiceRunLoadMaskRes = VTSInvoiceRunValidator.vetInvoiceRunLoadMask(units * 8L + 10L, units * 1L + 36L);
        score += vetInvoiceRunLoadMaskRes;
        String classifyInvoiceRunCrewTreeRes = VTSInvoiceRunPolicy.classifyInvoiceRunCrewTree(units * 4L + 31L, units * 5L + 37L, units * 7L + 12L);
        notes = notes + (";" + classifyInvoiceRunCrewTreeRes);
        String labelInvoiceRunBoardingRes = VTSInvoiceRunMapper.labelInvoiceRunBoarding(units * 4L + 14L, units * 7L + 2L);
        notes = notes + ("|" + labelInvoiceRunBoardingRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostInvoiceRunRes = VTSInvoiceRun.overflowCostInvoiceRun(units * 2L + 7L, units * 4L + 20L);
        score += overflowCostInvoiceRunRes;
        long dominantInvoiceRunLineRes = VTSInvoiceRun.dominantInvoiceRunLine(new ArrayList<>(List.of(units * 6L + 5L, units * 5L + 37L, units * 1L + 3L, units * 3L + 40L)), new ArrayList<>(List.of(units * 2L + 35L, units * 7L + 37L, units * 7L + 29L)));
        score += dominantInvoiceRunLineRes;
        String encodeInvoiceRunSlotRes = VTSInvoiceRunAdapter.encodeInvoiceRunSlot(units * 5L + 29L);
        notes = notes + ("|" + encodeInvoiceRunSlotRes);
        long excessInvoiceRunApronRes = VTSInvoiceRunJob.excessInvoiceRunApron(new ArrayList<>(List.of(17L, 66L, 71L)), 2976L);
        score += excessInvoiceRunApronRes;
        List<Long> tallyBandsInvoiceRunSectorRes = VTSInvoiceRunJob.tallyBandsInvoiceRunSector(new ArrayList<>(List.of(units * 2L + 31L, units * 9L + 12L, units * 3L + 32L, units * 4L + 30L, units * 3L + 31L)));
        score += tallyBandsInvoiceRunSectorRes.size();
        boolean validateInvoiceRunDispatchOkRes = VTSInvoiceRunValidator.validateInvoiceRunDispatchOk(units * 1L + 34L, units * 2L + 3L);
        if (validateInvoiceRunDispatchOkRes) score += 2L;
        String encodeInvoiceRunFuelRes = VTSInvoiceRunAdapter.encodeInvoiceRunFuel(136L);
        notes = notes + ("," + encodeInvoiceRunFuelRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowInvoiceRunRes = VTSInvoiceRun.checkWindowInvoiceRun(144L, 1052L, 2072L);
        if (checkWindowInvoiceRunRes) score += 6L;
        long freeUnitInvoiceRunRes = VTSInvoiceRun.freeUnitInvoiceRun(2331L, 2822L);
        score += freeUnitInvoiceRunRes;
        long inspectInvoiceRunDispatchErrorsRes = VTSInvoiceRunValidator.inspectInvoiceRunDispatchErrors(289L, 2468L);
        score += inspectInvoiceRunDispatchErrorsRes;
        double ancillaryShareInvoiceRunBeltRes = VTSInvoiceRunCalc.ancillaryShareInvoiceRunBelt((double) units * 0.9 + 18.4, (double) units * 2.11 + 5.6);
        score += (long) ancillaryShareInvoiceRunBeltRes;
        long longestStreakInvoiceRunSlotRes = VTSInvoiceRunJob.longestStreakInvoiceRunSlot(new ArrayList<>(List.of(units * 6L + 18L, units * 1L + 12L, units * 8L + 13L, units * 3L + 34L)), units * 1L + 34L);
        score += longestStreakInvoiceRunSlotRes;
        double bagExcessFeeInvoiceRunTowRes = VTSInvoiceRunCalc.bagExcessFeeInvoiceRunTow((double) units * 1.98 + 21.0, (double) units * 1.44 + 11.3, (double) units * 2.86 + 21.0, (double) units * 0.81 + 2.5);
        score += (long) bagExcessFeeInvoiceRunTowRes;
        long receiveInvoiceRunCabinAmountRes = VTSInvoiceRunHandler.receiveInvoiceRunCabinAmount("send", units * 8L + 37L, units * 5L + 30L);
        score += receiveInvoiceRunCabinAmountRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularInvoiceRunKeyRes = VTSInvoiceRun.modularInvoiceRunKey(1666L);
        score += modularInvoiceRunKeyRes;
        double tripFuelKgInvoiceRunConnectRes = VTSInvoiceRunCalc.tripFuelKgInvoiceRunConnect((double) units * 2.83 + 5.1, (double) units * 3.52 + 2.4, (double) units * 3.61 + 17.3, (double) units * 2.68 + 27.9);
        score += (long) tripFuelKgInvoiceRunConnectRes;
        long vetInvoiceRunMealMaskRes = VTSInvoiceRunValidator.vetInvoiceRunMealMask(2833L, 117L);
        score += vetInvoiceRunMealMaskRes;
        List<Long> tallyBandsInvoiceRunConnectRes = VTSInvoiceRunJob.tallyBandsInvoiceRunConnect(new ArrayList<>(List.of(units * 6L + 2L, units * 6L + 19L, units * 6L + 32L, units * 3L + 19L)));
        score += tallyBandsInvoiceRunConnectRes.size();
        List<Long> spreadInvoiceRunRes = VTSInvoiceRun.spreadInvoiceRun(1827L, new ArrayList<>(List.of(13L, 18L, 22L)));
        score += spreadInvoiceRunRes.size();
        String auditInvoiceRunSlotRes = VTSInvoiceRunAuditHook.auditInvoiceRunSlot(caseId + "-d", caseId + "-a", units * 1L + 1L, units * 9L + 8L);
        notes = notes + ("|" + auditInvoiceRunSlotRes);
        boolean flagRepeatInvoiceRunRes = VTSInvoiceRun.flagRepeatInvoiceRun(new ArrayList<>(List.of(86L, 30L, 63L)), 390L, 2259L);
        if (flagRepeatInvoiceRunRes) score += 7L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumInvoiceRunBlockRes = VTSInvoiceRunAdapter.envelopeSumInvoiceRunBlock(new ArrayList<>(List.of(units * 3L + 26L, units * 8L + 14L, units * 1L + 5L)));
        score += envelopeSumInvoiceRunBlockRes;
        List<Long> apportionInvoiceRunLinesRes = VTSInvoiceRun.apportionInvoiceRunLines(1195L, new ArrayList<>(List.of(68L, 6L, 81L, 71L, 47L)));
        score += apportionInvoiceRunLinesRes.size();
        String reactInvoiceRunPushbackStrictRes = VTSInvoiceRunHandler.reactInvoiceRunPushbackStrict("send", 445L, 14L);
        notes = notes + ("|" + reactInvoiceRunPushbackStrictRes);
        long cappedAverageInvoiceRunRes = VTSInvoiceRun.cappedAverageInvoiceRun(new ArrayList<>(List.of(8L, 8L, 13L, 6L)), new ArrayList<>(List.of(65L, 33L, 88L, 77L, 10L)));
        score += cappedAverageInvoiceRunRes;
        double loadFactorPctInvoiceRunLoungeRes = VTSInvoiceRunCalc.loadFactorPctInvoiceRunLounge((double) units * 1.8 + 8.7, (double) units * 1.96 + 27.7);
        score += (long) loadFactorPctInvoiceRunLoungeRes;
        boolean respondInvoiceRunTowAcceptsRes = VTSInvoiceRunHandler.respondInvoiceRunTowAccepts("unknown", 2763L, 1501L);
        if (respondInvoiceRunTowAcceptsRes) score += 6L;
        long compoundInvoiceRunPenaltyRes = VTSInvoiceRun.compoundInvoiceRunPenalty(366L, 1148L);
        score += compoundInvoiceRunPenaltyRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetInvoiceRunDispatchErrorsRes = VTSInvoiceRunValidator.vetInvoiceRunDispatchErrors(1442L, 48L);
        score += vetInvoiceRunDispatchErrorsRes;
        double yieldPerMileInvoiceRunDeiceRes = VTSInvoiceRunCalc.yieldPerMileInvoiceRunDeice((double) units * 3.04 + 29.4, (double) units * 1.41 + 15.3);
        score += (long) yieldPerMileInvoiceRunDeiceRes;
        long sampledSumInvoiceRunLoungeRes = VTSInvoiceRunJob.sampledSumInvoiceRunLounge(new ArrayList<>(List.of(units * 5L + 38L, units * 9L + 10L, units * 7L + 22L, units * 5L + 3L, units * 4L + 16L)));
        score += sampledSumInvoiceRunLoungeRes;
        long validateInvoiceRunPaxErrorsRes = VTSInvoiceRunValidator.validateInvoiceRunPaxErrors(units * 9L + 26L, units * 2L + 23L, units * 8L + 28L);
        score += validateInvoiceRunPaxErrorsRes;
        long weighInvoiceRunPriorityRes = VTSInvoiceRun.weighInvoiceRunPriority(2259L, 1389L, 1432L, false);
        score += weighInvoiceRunPriorityRes;
        String judgeInvoiceRunManifestRes = VTSInvoiceRunPolicy.judgeInvoiceRunManifest(2610L, 2617L, 2763L);
        notes = notes + (";" + judgeInvoiceRunManifestRes);
        String encodeInvoiceRunTurnRes = VTSInvoiceRunAdapter.encodeInvoiceRunTurn(units * 9L + 40L);
        notes = notes + ("|" + encodeInvoiceRunTurnRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketInvoiceRunRes = VTSInvoiceRun.bucketInvoiceRun(units * 9L + 38L, units * 8L + 22L);
        score += bucketInvoiceRunRes;
        String checkpointInvoiceRunLoungeRes = VTSInvoiceRunAuditHook.checkpointInvoiceRunLounge("batch", 1980L);
        notes = notes + ("," + checkpointInvoiceRunLoungeRes);
        long sampledSumInvoiceRunPaxRes = VTSInvoiceRunJob.sampledSumInvoiceRunPax(new ArrayList<>(List.of(units * 3L + 34L, units * 8L + 16L, units * 9L + 14L, units * 4L + 9L)));
        score += sampledSumInvoiceRunPaxRes;
        String inspectInvoiceRunDispatchVerdictRes = VTSInvoiceRunValidator.inspectInvoiceRunDispatchVerdict(units * 1L + 10L, units * 2L + 27L);
        notes = notes + ("/" + inspectInvoiceRunDispatchVerdictRes);
        String stateOfServiceInvoiceRunRes = VTSInvoiceRun.stateOfServiceInvoiceRun(1835L, 2810L);
        notes = notes + ("/" + stateOfServiceInvoiceRunRes);
        long batchCountInvoiceRunPushbackRes = VTSInvoiceRunJob.batchCountInvoiceRunPushback(new ArrayList<>(List.of(66L, 72L, 55L, 7L, 60L)), 261L);
        score += batchCountInvoiceRunPushbackRes;
        String severityInvoiceRunBagRes = VTSInvoiceRunAuditHook.severityInvoiceRunBag(caseId + "-a", units * 2L + 18L, units * 3L + 16L);
        notes = notes + (";" + severityInvoiceRunBagRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinInvoiceRunBoardingRes = VTSInvoiceRunCalc.turnBufferMinInvoiceRunBoarding((double) units * 2.34 + 11.3, (double) units * 2.76 + 6.3, (double) units * 2.13 + 2.1, (double) units * 2.6 + 22.5);
        score += (long) turnBufferMinInvoiceRunBoardingRes;
        String encodeInvoiceRunCabinRes = VTSInvoiceRunAdapter.encodeInvoiceRunCabin(units * 4L + 23L);
        notes = notes + ("|" + encodeInvoiceRunCabinRes);
        String rateInvoiceRunDispatchScoreRes = VTSInvoiceRunPolicy.rateInvoiceRunDispatchScore(units * 9L + 6L, units * 1L + 8L, units * 3L + 33L);
        notes = notes + (";" + rateInvoiceRunDispatchScoreRes);
        long routeApprovalInvoiceRunRes = VTSInvoiceRun.routeApprovalInvoiceRun(194L, 929L);
        score += routeApprovalInvoiceRunRes;
        String windowNowInvoiceRunApronRes = VTSInvoiceRunSchedule.windowNowInvoiceRunApron(1705L, 475L);
        notes = notes + ("," + windowNowInvoiceRunApronRes);
        String judgeInvoiceRunRerouteScoreRes = VTSInvoiceRunPolicy.judgeInvoiceRunRerouteScore(units * 4L + 12L, units * 4L + 5L, units * 7L + 9L);
        notes = notes + ("|" + judgeInvoiceRunRerouteScoreRes);
        List<Long> tallyBandsInvoiceRunApronRes = VTSInvoiceRunJob.tallyBandsInvoiceRunApron(new ArrayList<>(List.of(units * 2L + 11L, units * 2L + 27L, units * 4L + 2L, units * 2L + 39L, units * 6L + 11L)));
        score += tallyBandsInvoiceRunApronRes.size();
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareInvoiceRunRes = VTSInvoiceRun.fairShareInvoiceRun(units * 4L + 18L, units * 6L + 26L);
        score += fairShareInvoiceRunRes;
        long runningBalanceInvoiceRunManifestRes = VTSInvoiceRunJob.runningBalanceInvoiceRunManifest(new ArrayList<>(List.of(units * 4L + 29L, units * 2L + 26L, units * 5L + 28L, units * 4L + 29L)), units * 5L + 33L);
        score += runningBalanceInvoiceRunManifestRes;
        String encodeInvoiceRunSectorRes = VTSInvoiceRunAdapter.encodeInvoiceRunSector(1375L);
        notes = notes + ("/" + encodeInvoiceRunSectorRes);
        long pointsLoadingInvoiceRunRes = VTSInvoiceRun.pointsLoadingInvoiceRun(units * 7L + 13L, units * 3L + 27L);
        score += pointsLoadingInvoiceRunRes;
        String gradeInvoiceRunGateTreeRes = VTSInvoiceRunPolicy.gradeInvoiceRunGateTree(1343L, 1799L, 1130L);
        notes = notes + ("|" + gradeInvoiceRunGateTreeRes);
        long collapseRepeatsInvoiceRunFareRes = VTSInvoiceRunJob.collapseRepeatsInvoiceRunFare(new ArrayList<>(List.of(units * 2L + 7L, units * 4L + 24L, units * 5L + 32L, units * 9L + 13L, units * 3L + 30L)));
        score += collapseRepeatsInvoiceRunFareRes;
        long decodeInvoiceRunSlottingRes = VTSInvoiceRunAdapter.decodeInvoiceRunSlotting("PUSHBACK");
        score += decodeInvoiceRunSlottingRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationInvoiceRunBeltRes = VTSInvoiceRunCalc.delayCompensationInvoiceRunBelt((double) units * 3.96 + 5.2, (double) units * 0.66 + 16.8, (double) units * 2.27 + 8.0, (double) units * 3.98 + 24.7, (double) units * 1.38 + 19.5);
        score += (long) delayCompensationInvoiceRunBeltRes;
        long missedRunsInvoiceRunHangarRes = VTSInvoiceRunSchedule.missedRunsInvoiceRunHangar(units * 4L + 24L, units * 6L + 23L);
        score += missedRunsInvoiceRunHangarRes;
        String digestInvoiceRunMileageRes = VTSInvoiceRunMapper.digestInvoiceRunMileage(units * 8L + 12L, units * 4L + 37L);
        notes = notes + (";" + digestInvoiceRunMileageRes);
        long runningBalanceInvoiceRunStandRes = VTSInvoiceRunJob.runningBalanceInvoiceRunStand(new ArrayList<>(List.of(units * 1L + 25L, units * 5L + 32L, units * 6L + 5L, units * 6L + 4L, units * 2L + 17L)), units * 6L + 31L);
        score += runningBalanceInvoiceRunStandRes;
        String decideInvoiceRunDeiceLadderRes = VTSInvoiceRunPolicy.decideInvoiceRunDeiceLadder(units * 3L + 6L, units * 5L + 34L);
        notes = notes + (";" + decideInvoiceRunDeiceLadderRes);
        boolean isDueInvoiceRunTowRes = VTSInvoiceRunSchedule.isDueInvoiceRunTow(1347L, 1296L, 1246L);
        if (isDueInvoiceRunTowRes) score += 7L;
        String routeInvoiceRunMealTreeRes = VTSInvoiceRunPolicy.routeInvoiceRunMealTree(units * 9L + 8L, units * 1L + 7L, units * 6L + 9L);
        notes = notes + (";" + routeInvoiceRunMealTreeRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampInvoiceRunBoardingRes = VTSInvoiceRunAuditHook.stampInvoiceRunBoarding(caseId + "-d", caseId + "-c", units * 8L + 8L, units * 8L + 26L);
        notes = notes + (";" + stampInvoiceRunBoardingRes);
        String gradeInvoiceRunConnectTreeRes = VTSInvoiceRunPolicy.gradeInvoiceRunConnectTree(91L, 2793L, 2991L);
        notes = notes + ("/" + gradeInvoiceRunConnectTreeRes);
        long longestStreakInvoiceRunKioskRes = VTSInvoiceRunJob.longestStreakInvoiceRunKiosk(new ArrayList<>(List.of(90L, 72L, 40L, 70L, 32L)), 2031L);
        score += longestStreakInvoiceRunKioskRes;
        double ancillaryShareInvoiceRunDeiceRes = VTSInvoiceRunCalc.ancillaryShareInvoiceRunDeice((double) units * 2.19 + 16.5, (double) units * 3.95 + 1.9);
        score += (long) ancillaryShareInvoiceRunDeiceRes;
        String negotiateInvoiceRunSlotRes = VTSInvoiceRunAdapter.negotiateInvoiceRunSlot(2546L, "PALLET");
        notes = notes + ("|" + negotiateInvoiceRunSlotRes);
        String receiveInvoiceRunRadarStrictRes = VTSInvoiceRunHandler.receiveInvoiceRunRadarStrict("abort", 1412L, 36L);
        notes = notes + ("|" + receiveInvoiceRunRadarStrictRes);
        long receiveInvoiceRunTailWeightRes = VTSInvoiceRunHandler.receiveInvoiceRunTailWeight("check", units * 1L + 24L, units * 2L + 28L);
        score += receiveInvoiceRunTailWeightRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetInvoiceRunHangarMaskRes = VTSInvoiceRunValidator.vetInvoiceRunHangarMask(units * 7L + 3L, units * 2L + 27L);
        score += vetInvoiceRunHangarMaskRes;
        String classifyInvoiceRunWeatherMemberRes = VTSInvoiceRunPolicy.classifyInvoiceRunWeatherMember(1430L, 850L, false);
        notes = notes + (";" + classifyInvoiceRunWeatherMemberRes);
        String classifyInvoiceRunLoadRes = VTSInvoiceRun.classifyInvoiceRunLoad((double) units * 1.96 + 16.6, (double) units * 1.29 + 10.1, (double) units * 2.47 + 7.1);
        notes = notes + (";" + classifyInvoiceRunLoadRes);
        double tripFuelKgInvoiceRunManifestRes = VTSInvoiceRunCalc.tripFuelKgInvoiceRunManifest((double) units * 2.02 + 18.3, (double) units * 1.43 + 1.7, (double) units * 0.75 + 15.7, (double) units * 3.56 + 16.2);
        score += (long) tripFuelKgInvoiceRunManifestRes;
        String validateInvoiceRunTurnNotesRes = VTSInvoiceRunValidator.validateInvoiceRunTurnNotes(units * 9L + 19L, units * 2L + 29L);
        notes = notes + ("," + validateInvoiceRunTurnNotesRes);
        String handleInvoiceRunSectorStrictRes = VTSInvoiceRunHandler.handleInvoiceRunSectorStrict("sector", 126L, 35L);
        notes = notes + (";" + handleInvoiceRunSectorStrictRes);
        long nextRunInvoiceRunApronRes = VTSInvoiceRunSchedule.nextRunInvoiceRunApron(units * 5L + 28L);
        score += nextRunInvoiceRunApronRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForInvoiceRunRes = VTSInvoiceRun.slotForInvoiceRun(units * 7L + 18L, units * 3L + 29L);
        notes = notes + (";" + slotForInvoiceRunRes);
        String windowNowInvoiceRunUpliftRes = VTSInvoiceRunSchedule.windowNowInvoiceRunUplift(units * 5L + 20L, units * 6L + 22L);
        notes = notes + ("," + windowNowInvoiceRunUpliftRes);
        long receiveInvoiceRunSlottingWeightRes = VTSInvoiceRunHandler.receiveInvoiceRunSlottingWeight("abort", units * 3L + 5L, units * 5L + 10L);
        score += receiveInvoiceRunSlottingWeightRes;
        long spreadOfInvoiceRunSlotRes = VTSInvoiceRunJob.spreadOfInvoiceRunSlot(new ArrayList<>(List.of(units * 4L + 21L, units * 9L + 13L, units * 1L + 30L, units * 3L + 19L)));
        score += spreadOfInvoiceRunSlotRes;
        List<Long> chunkByLoadInvoiceRunGalleyRes = VTSInvoiceRunJob.chunkByLoadInvoiceRunGalley(new ArrayList<>(List.of(71L, 32L, 53L)), 2505L);
        score += chunkByLoadInvoiceRunGalleyRes.size();
        long reconcileInvoiceRunRes = VTSInvoiceRun.reconcileInvoiceRun(new ArrayList<>(List.of(84L, 70L, 54L, 57L, 86L)), new ArrayList<>(List.of(61L, 27L, 77L)), 1836L);
        score += reconcileInvoiceRunRes;
        double turnBufferMinInvoiceRunGateRes = VTSInvoiceRunCalc.turnBufferMinInvoiceRunGate((double) units * 1.73 + 8.2, (double) units * 2.26 + 15.8, (double) units * 3.89 + 23.7, (double) units * 1.31 + 23.6);
        score += (long) turnBufferMinInvoiceRunGateRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayInvoiceRunRerouteRes = VTSInvoiceRunSchedule.nextOpenDayInvoiceRunReroute(units * 2L + 30L, new ArrayList<>(List.of(units * 7L + 3L, units * 1L + 9L, units * 2L + 16L, units * 3L + 18L, units * 3L + 22L)));
        score += nextOpenDayInvoiceRunRerouteRes;
        long envelopeSumInvoiceRunRerouteRes = VTSInvoiceRunAdapter.envelopeSumInvoiceRunReroute(new ArrayList<>(List.of(units * 9L + 9L, units * 1L + 21L, units * 6L + 36L, units * 9L + 16L)));
        score += envelopeSumInvoiceRunRerouteRes;
        long staggerInvoiceRunRes = VTSInvoiceRun.staggerInvoiceRun(661L, 2533L, 2557L);
        score += staggerInvoiceRunRes;
        long collapseRepeatsInvoiceRunTurnRes = VTSInvoiceRunJob.collapseRepeatsInvoiceRunTurn(new ArrayList<>(List.of(units * 9L + 29L, units * 2L + 39L, units * 6L + 26L, units * 7L + 29L)));
        score += collapseRepeatsInvoiceRunTurnRes;
        boolean screenInvoiceRunHoldOkRes = VTSInvoiceRunValidator.screenInvoiceRunHoldOk(2717L, 1336L, 537L);
        if (screenInvoiceRunHoldOkRes) score += 3L;
        String severityInvoiceRunManifestRes = VTSInvoiceRunAuditHook.severityInvoiceRunManifest("ops", 2841L, 711L);
        notes = notes + ("/" + severityInvoiceRunManifestRes);
        String judgeInvoiceRunPushbackMemberRes = VTSInvoiceRunPolicy.judgeInvoiceRunPushbackMember(2768L, 1440L, false);
        notes = notes + ("|" + judgeInvoiceRunPushbackMemberRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateInvoiceRunDaysRes = VTSInvoiceRun.prorateInvoiceRunDays(units * 7L + 15L, units * 3L + 23L, units * 5L + 16L);
        score += prorateInvoiceRunDaysRes;
        String judgeInvoiceRunTowLadderRes = VTSInvoiceRunPolicy.judgeInvoiceRunTowLadder(1959L, 2941L);
        notes = notes + ("," + judgeInvoiceRunTowLadderRes);
        String snapshotInvoiceRunGateRes = VTSInvoiceRunMapper.snapshotInvoiceRunGate(units * 6L + 30L, units * 8L + 19L, units * 4L + 24L);
        notes = notes + ("|" + snapshotInvoiceRunGateRes);
        String viewInvoiceRunPushbackRes = VTSInvoiceRunMapper.viewInvoiceRunPushback(units * 9L + 27L, units * 5L + 7L, units * 9L + 25L);
        notes = notes + ("," + viewInvoiceRunPushbackRes);
        long absorbInvoiceRunUpliftAmountRes = VTSInvoiceRunHandler.absorbInvoiceRunUpliftAmount("check", 599L, 629L);
        score += absorbInvoiceRunUpliftAmountRes;
        String summaryInvoiceRunStandRes = VTSInvoiceRunMapper.summaryInvoiceRunStand(units * 5L + 16L, units * 8L + 29L);
        notes = notes + ("/" + summaryInvoiceRunStandRes);
        long nearestInvoiceRunPointRes = VTSInvoiceRun.nearestInvoiceRunPoint(units * 3L + 32L, new ArrayList<>(List.of(units * 3L + 14L, units * 3L + 9L, units * 8L + 12L, units * 6L + 6L)));
        score += nearestInvoiceRunPointRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueInvoiceRunCabinRes = VTSInvoiceRunSchedule.isDueInvoiceRunCabin(1142L, 119L, 1877L);
        if (isDueInvoiceRunCabinRes) score += 1L;
        double takeoffMassKgInvoiceRunRerouteRes = VTSInvoiceRunCalc.takeoffMassKgInvoiceRunReroute((double) units * 0.57 + 15.9, (double) units * 3.34 + 4.0, (double) units * 2.07 + 21.7, (double) units * 3.17 + 27.8);
        score += (long) takeoffMassKgInvoiceRunRerouteRes;
        long quoteInvoiceRunRunFactorRes = VTSInvoiceRun.quoteInvoiceRunRunFactor(units * 3L + 33L);
        score += quoteInvoiceRunRunFactorRes;
        long ladderInvoiceRunChargeRes = VTSInvoiceRun.ladderInvoiceRunCharge(units * 6L + 35L, units * 9L + 23L);
        score += ladderInvoiceRunChargeRes;
        long countSwitchesInvoiceRunRes = VTSInvoiceRun.countSwitchesInvoiceRun(new ArrayList<>(List.of(65L, 87L, 9L, 51L)));
        score += countSwitchesInvoiceRunRes;
        long handleInvoiceRunHangarWeightRes = VTSInvoiceRunHandler.handleInvoiceRunHangarWeight("abort", units * 5L + 35L, units * 5L + 37L);
        score += handleInvoiceRunHangarWeightRes;
        long checkDigitInvoiceRunRes = VTSInvoiceRun.checkDigitInvoiceRun(675L);
        score += checkDigitInvoiceRunRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursInvoiceRunDispatchRes = VTSInvoiceRunCalc.crewDutyHoursInvoiceRunDispatch((double) units * 3.72 + 18.9, (double) units * 1.93 + 4.4, (double) units * 2.33 + 28.5);
        score += (long) crewDutyHoursInvoiceRunDispatchRes;
        List<Long> allocateInvoiceRunRes = VTSInvoiceRun.allocateInvoiceRun(393L, new ArrayList<>(List.of(62L, 67L, 50L)));
        score += allocateInvoiceRunRes.size();
        boolean isDueInvoiceRunSlotRes = VTSInvoiceRunSchedule.isDueInvoiceRunSlot(821L, 2205L, 508L);
        if (isDueInvoiceRunSlotRes) score += 1L;
        String windowNowInvoiceRunTaxiRes = VTSInvoiceRunSchedule.windowNowInvoiceRunTaxi(units * 5L + 5L, units * 2L + 3L);
        notes = notes + ("|" + windowNowInvoiceRunTaxiRes);
        String settledStateInvoiceRunRes = VTSInvoiceRun.settledStateInvoiceRun(new ArrayList<>(List.of(units * 5L + 34L, units * 2L + 19L, units * 3L + 40L, units * 9L + 38L, units * 4L + 29L)));
        notes = notes + ("," + settledStateInvoiceRunRes);
        double bagExcessFeeInvoiceRunCabinRes = VTSInvoiceRunCalc.bagExcessFeeInvoiceRunCabin((double) units * 1.43 + 16.8, (double) units * 3.94 + 1.7, (double) units * 1.86 + 13.3, (double) units * 2.6 + 9.1);
        score += (long) bagExcessFeeInvoiceRunCabinRes;
        String judgeInvoiceRunMealTreeRes = VTSInvoiceRunPolicy.judgeInvoiceRunMealTree(units * 9L + 10L, units * 1L + 12L, units * 5L + 39L);
        notes = notes + ("|" + judgeInvoiceRunMealTreeRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsInvoiceRunUpliftRes = VTSInvoiceRunJob.collapseRepeatsInvoiceRunUplift(new ArrayList<>(List.of(units * 2L + 27L, units * 8L + 3L, units * 4L + 40L, units * 2L + 4L)));
        score += collapseRepeatsInvoiceRunUpliftRes;
        String exportInvoiceRunFareRes = VTSInvoiceRunMapper.exportInvoiceRunFare(units * 9L + 9L, units * 7L + 26L, units * 8L + 36L);
        notes = notes + (";" + exportInvoiceRunFareRes);
        long priceInvoiceRunFareRatioRes = VTSInvoiceRun.priceInvoiceRunFareRatio(256L);
        score += priceInvoiceRunFareRatioRes;
        long longestStreakInvoiceRunStandRes = VTSInvoiceRunJob.longestStreakInvoiceRunStand(new ArrayList<>(List.of(units * 2L + 30L, units * 1L + 18L, units * 9L + 35L, units * 6L + 36L, units * 6L + 3L)), units * 7L + 36L);
        score += longestStreakInvoiceRunStandRes;
        long steppedPenaltyInvoiceRunRes = VTSInvoiceRun.steppedPenaltyInvoiceRun(units * 4L + 28L, units * 7L + 12L);
        score += steppedPenaltyInvoiceRunRes;
        String respondInvoiceRunPushbackRes = VTSInvoiceRunHandler.respondInvoiceRunPushback("unknown", units * 3L + 17L);
        notes = notes + ("|" + respondInvoiceRunPushbackRes);
        String gradeInvoiceRunDeiceLadderRes = VTSInvoiceRunPolicy.gradeInvoiceRunDeiceLadder(1240L, 1217L);
        notes = notes + ("," + gradeInvoiceRunDeiceLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumInvoiceRunHangarRes = VTSInvoiceRunJob.sampledSumInvoiceRunHangar(new ArrayList<>(List.of(units * 4L + 15L, units * 3L + 5L, units * 7L + 38L)));
        score += sampledSumInvoiceRunHangarRes;
        String snapshotInvoiceRunCouponRes = VTSInvoiceRunMapper.snapshotInvoiceRunCoupon(units * 6L + 39L, units * 6L + 16L, units * 7L + 27L);
        notes = notes + ("," + snapshotInvoiceRunCouponRes);
        String auditInvoiceRunDeiceRes = VTSInvoiceRunAuditHook.auditInvoiceRunDeice(caseId + "-a", caseId + "-a", units * 1L + 7L, units * 7L + 5L);
        notes = notes + ("|" + auditInvoiceRunDeiceRes);
        String negotiateInvoiceRunTailRes = VTSInvoiceRunAdapter.negotiateInvoiceRunTail(513L, "MEAL");
        notes = notes + (";" + negotiateInvoiceRunTailRes);
        String validateInvoiceRunLoadNotesRes = VTSInvoiceRunValidator.validateInvoiceRunLoadNotes(399L, 1380L, 2809L);
        notes = notes + ("," + validateInvoiceRunLoadNotesRes);
        long receiveInvoiceRunBeltWeightRes = VTSInvoiceRunHandler.receiveInvoiceRunBeltWeight("send", units * 4L + 21L, units * 6L + 36L);
        score += receiveInvoiceRunBeltWeightRes;
        long missedRunsInvoiceRunDeiceRes = VTSInvoiceRunSchedule.missedRunsInvoiceRunDeice(1894L, 2215L);
        score += missedRunsInvoiceRunDeiceRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // InvoiceRun review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumInvoiceRunTowRes = VTSInvoiceRunAdapter.envelopeSumInvoiceRunTow(new ArrayList<>(List.of(units * 6L + 22L, units * 9L + 22L, units * 1L + 3L)));
        score += envelopeSumInvoiceRunTowRes;
        double deiceFluidLitresInvoiceRunPalletRes = VTSInvoiceRunCalc.deiceFluidLitresInvoiceRunPallet((double) units * 3.08 + 18.4, (double) units * 3.7 + 11.3, (double) units * 3.46 + 18.9);
        score += (long) deiceFluidLitresInvoiceRunPalletRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewInvoiceRun(String caseId, long units) {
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
