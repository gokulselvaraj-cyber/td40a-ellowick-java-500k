package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterScreeningScan: runs every rule and layer of the entity in steps. */
public final class VTSCharterScreeningScanReview {
    private VTSCharterScreeningScanReview() {}

    // CharterScreeningScan review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterScreeningScanCrewRes = VTSCharterScreeningScanCalc.yieldPerMileCharterScreeningScanCrew((double) units * 1.14 + 12.1, (double) units * 3.53 + 19.1);
        score += (long) yieldPerMileCharterScreeningScanCrewRes;
        String stampCharterScreeningScanPushbackRes = VTSCharterScreeningScanAuditHook.stampCharterScreeningScanPushback("agent", "batch", 1550L, 572L);
        notes = notes + ("|" + stampCharterScreeningScanPushbackRes);
        String inspectCharterScreeningScanPushbackNotesRes = VTSCharterScreeningScanValidator.inspectCharterScreeningScanPushbackNotes(2931L, 915L);
        notes = notes + ("|" + inspectCharterScreeningScanPushbackNotesRes);
        String decideCharterScreeningScanUpliftLadderRes = VTSCharterScreeningScanPolicy.decideCharterScreeningScanUpliftLadder(units * 4L + 24L, units * 9L + 33L);
        notes = notes + ("|" + decideCharterScreeningScanUpliftLadderRes);
        long receiveCharterScreeningScanApronWeightRes = VTSCharterScreeningScanHandler.receiveCharterScreeningScanApronWeight("clear", units * 7L + 32L, units * 1L + 31L);
        score += receiveCharterScreeningScanApronWeightRes;
        long vetCharterScreeningScanBlockMaskRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanBlockMask(units * 9L + 35L, units * 7L + 31L);
        score += vetCharterScreeningScanBlockMaskRes;
        long sampledSumCharterScreeningScanTaxiRes = VTSCharterScreeningScanJob.sampledSumCharterScreeningScanTaxi(new ArrayList<>(List.of(units * 7L + 22L, units * 7L + 37L, units * 7L + 6L, units * 6L + 27L)));
        score += sampledSumCharterScreeningScanTaxiRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterScreeningScanStandRes = VTSCharterScreeningScanAuditHook.checkpointCharterScreeningScanStand("agent", 2334L);
        notes = notes + ("|" + checkpointCharterScreeningScanStandRes);
        boolean isDueCharterScreeningScanBoardingRes = VTSCharterScreeningScanSchedule.isDueCharterScreeningScanBoarding(2122L, 1830L, 817L);
        if (isDueCharterScreeningScanBoardingRes) score += 4L;
        long splitCharterScreeningScanCreditRes = VTSCharterScreeningScan.splitCharterScreeningScanCredit(units * 4L + 12L, units * 1L + 16L, units * 7L + 25L);
        score += splitCharterScreeningScanCreditRes;
        boolean checkWindowCharterScreeningScanRes = VTSCharterScreeningScan.checkWindowCharterScreeningScan(485L, 393L, 949L);
        if (checkWindowCharterScreeningScanRes) score += 5L;
        boolean reactCharterScreeningScanSectorAcceptsRes = VTSCharterScreeningScanHandler.reactCharterScreeningScanSectorAccepts("apron", 535L, 1560L);
        if (reactCharterScreeningScanSectorAcceptsRes) score += 4L;
        boolean respondCharterScreeningScanSectorAcceptsRes = VTSCharterScreeningScanHandler.respondCharterScreeningScanSectorAccepts("unknown", units * 7L + 21L, units * 7L + 33L);
        if (respondCharterScreeningScanSectorAcceptsRes) score += 2L;
        String routeCharterScreeningScanDeiceScoreRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanDeiceScore(1745L, 321L, 2714L);
        notes = notes + ("/" + routeCharterScreeningScanDeiceScoreRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterScreeningScanGateScoreRes = VTSCharterScreeningScanPolicy.classifyCharterScreeningScanGateScore(877L, 2836L, 2567L);
        notes = notes + ("|" + classifyCharterScreeningScanGateScoreRes);
        long weighCharterScreeningScanPriorityRes = VTSCharterScreeningScan.weighCharterScreeningScanPriority(1209L, 676L, 162L, false);
        score += weighCharterScreeningScanPriorityRes;
        String stampCharterScreeningScanRes = VTSCharterScreeningScan.stampCharterScreeningScan("ops", "agent", 2493L, 355L);
        notes = notes + ("/" + stampCharterScreeningScanRes);
        long prorateCharterScreeningScanDaysRes = VTSCharterScreeningScan.prorateCharterScreeningScanDays(units * 7L + 9L, units * 7L + 14L, units * 2L + 37L);
        score += prorateCharterScreeningScanDaysRes;
        long modularCharterScreeningScanKeyRes = VTSCharterScreeningScan.modularCharterScreeningScanKey(550L);
        score += modularCharterScreeningScanKeyRes;
        String vetCharterScreeningScanSlottingNotesRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanSlottingNotes(1704L, 19L);
        notes = notes + ("/" + vetCharterScreeningScanSlottingNotesRes);
        String viewCharterScreeningScanFuelRes = VTSCharterScreeningScanMapper.viewCharterScreeningScanFuel(units * 8L + 12L, units * 5L + 7L);
        notes = notes + ("/" + viewCharterScreeningScanFuelRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterScreeningScanCouponRes = VTSCharterScreeningScanJob.runningBalanceCharterScreeningScanCoupon(new ArrayList<>(List.of(units * 5L + 27L, units * 9L + 3L, units * 9L + 11L)), units * 9L + 29L);
        score += runningBalanceCharterScreeningScanCouponRes;
        boolean checkCharterScreeningScanFareOkRes = VTSCharterScreeningScanValidator.checkCharterScreeningScanFareOk(1281L, 2382L);
        if (checkCharterScreeningScanFareOkRes) score += 2L;
        boolean isDueCharterScreeningScanBlockRes = VTSCharterScreeningScanSchedule.isDueCharterScreeningScanBlock(2648L, 1309L, 788L);
        if (isDueCharterScreeningScanBlockRes) score += 1L;
        String receiveCharterScreeningScanSlottingStrictRes = VTSCharterScreeningScanHandler.receiveCharterScreeningScanSlottingStrict("hold", 740L, 12L);
        notes = notes + ("/" + receiveCharterScreeningScanSlottingStrictRes);
        String receiveCharterScreeningScanManifestRes = VTSCharterScreeningScanHandler.receiveCharterScreeningScanManifest("pallet", 938L);
        notes = notes + ("|" + receiveCharterScreeningScanManifestRes);
        boolean isDuplicateCharterScreeningScanRes = VTSCharterScreeningScan.isDuplicateCharterScreeningScan(new ArrayList<>(List.of(43L, 85L, 85L)), 1257L, 1079L);
        if (isDuplicateCharterScreeningScanRes) score += 5L;
        double delayCompensationCharterScreeningScanTowRes = VTSCharterScreeningScanCalc.delayCompensationCharterScreeningScanTow((double) units * 2.93 + 2.0, (double) units * 1.96 + 27.6, (double) units * 3.04 + 25.2, (double) units * 3.66 + 6.3, (double) units * 3.53 + 23.2);
        score += (long) delayCompensationCharterScreeningScanTowRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterScreeningScanFareRes = VTSCharterScreeningScanJob.longestStreakCharterScreeningScanFare(new ArrayList<>(List.of(units * 1L + 36L, units * 9L + 5L, units * 5L + 9L, units * 2L + 5L, units * 5L + 30L)), units * 7L + 39L);
        score += longestStreakCharterScreeningScanFareRes;
        long sampledSumCharterScreeningScanFareRes = VTSCharterScreeningScanJob.sampledSumCharterScreeningScanFare(new ArrayList<>(List.of(units * 5L + 38L, units * 3L + 3L, units * 7L + 6L)));
        score += sampledSumCharterScreeningScanFareRes;
        double takeoffMassKgCharterScreeningScanPalletRes = VTSCharterScreeningScanCalc.takeoffMassKgCharterScreeningScanPallet((double) units * 2.36 + 7.6, (double) units * 2.19 + 14.9, (double) units * 2.77 + 17.8, (double) units * 3.8 + 5.0);
        score += (long) takeoffMassKgCharterScreeningScanPalletRes;
        String wrapCharterScreeningScanPushbackRes = VTSCharterScreeningScanAdapter.wrapCharterScreeningScanPushback("CARGO", 1713L);
        notes = notes + (";" + wrapCharterScreeningScanPushbackRes);
        String calendarCharterScreeningScanRes = VTSCharterScreeningScan.calendarCharterScreeningScan(units * 4L + 27L, units * 6L + 32L);
        notes = notes + ("/" + calendarCharterScreeningScanRes);
        List<Long> chunkByLoadCharterScreeningScanSectorRes = VTSCharterScreeningScanJob.chunkByLoadCharterScreeningScanSector(new ArrayList<>(List.of(units * 5L + 13L, units * 1L + 25L, units * 9L + 30L, units * 3L + 23L, units * 2L + 27L)), units * 2L + 34L);
        score += chunkByLoadCharterScreeningScanSectorRes.size();
        double crewDutyHoursCharterScreeningScanCargoRes = VTSCharterScreeningScanCalc.crewDutyHoursCharterScreeningScanCargo((double) units * 0.7 + 25.6, (double) units * 3.48 + 28.1, (double) units * 3.9 + 29.4);
        score += (long) crewDutyHoursCharterScreeningScanCargoRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterScreeningScanAgingRes = VTSCharterScreeningScan.weighCharterScreeningScanAging(2857L, 815L);
        score += weighCharterScreeningScanAgingRes;
        String auditCharterScreeningScanRes = VTSCharterScreeningScan.auditCharterScreeningScan(caseId + "-a", caseId + "-a", units * 2L + 14L, units * 4L + 35L);
        notes = notes + ("," + auditCharterScreeningScanRes);
        String windowNowCharterScreeningScanConnectRes = VTSCharterScreeningScanSchedule.windowNowCharterScreeningScanConnect(1353L, 2683L);
        notes = notes + ("/" + windowNowCharterScreeningScanConnectRes);
        long nextRunCharterScreeningScanTowRes = VTSCharterScreeningScanSchedule.nextRunCharterScreeningScanTow(353L);
        score += nextRunCharterScreeningScanTowRes;
        long roundedPriceCharterScreeningScanRes = VTSCharterScreeningScan.roundedPriceCharterScreeningScan(1415L, 1249L, true);
        score += roundedPriceCharterScreeningScanRes;
        String decideCharterScreeningScanMileageScoreRes = VTSCharterScreeningScanPolicy.decideCharterScreeningScanMileageScore(2772L, 1829L, 2602L);
        notes = notes + (";" + decideCharterScreeningScanMileageScoreRes);
        String summaryCharterScreeningScanStandRes = VTSCharterScreeningScanMapper.summaryCharterScreeningScanStand(units * 1L + 18L, units * 9L + 24L);
        notes = notes + ("|" + summaryCharterScreeningScanStandRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterScreeningScanSlottingVerdictRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanSlottingVerdict(2551L, 1652L);
        notes = notes + ("|" + vetCharterScreeningScanSlottingVerdictRes);
        boolean isDueCharterScreeningScanCrewRes = VTSCharterScreeningScanSchedule.isDueCharterScreeningScanCrew(1466L, 1381L, 2120L);
        if (isDueCharterScreeningScanCrewRes) score += 9L;
        long excessCharterScreeningScanFuelRes = VTSCharterScreeningScanJob.excessCharterScreeningScanFuel(new ArrayList<>(List.of(units * 6L + 22L, units * 1L + 20L, units * 3L + 1L, units * 4L + 28L)), units * 3L + 32L);
        score += excessCharterScreeningScanFuelRes;
        long runningBalanceCharterScreeningScanPaxRes = VTSCharterScreeningScanJob.runningBalanceCharterScreeningScanPax(new ArrayList<>(List.of(54L, 39L, 83L)), 1218L);
        score += runningBalanceCharterScreeningScanPaxRes;
        long collapseRepeatsCharterScreeningScanSectorRes = VTSCharterScreeningScanJob.collapseRepeatsCharterScreeningScanSector(new ArrayList<>(List.of(units * 9L + 1L, units * 1L + 34L, units * 9L + 21L)));
        score += collapseRepeatsCharterScreeningScanSectorRes;
        long interpolateCharterScreeningScanRes = VTSCharterScreeningScan.interpolateCharterScreeningScan(units * 3L + 10L);
        score += interpolateCharterScreeningScanRes;
        String hysteresisCharterScreeningScanRes = VTSCharterScreeningScan.hysteresisCharterScreeningScan(43L, "ops");
        notes = notes + ("|" + hysteresisCharterScreeningScanRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterScreeningScanSectorRes = VTSCharterScreeningScanSchedule.nextOpenDayCharterScreeningScanSector(2268L, new ArrayList<>(List.of(64L, 64L, 15L, 76L, 44L)));
        score += nextOpenDayCharterScreeningScanSectorRes;
        List<Long> chunkByLoadCharterScreeningScanHoldRes = VTSCharterScreeningScanJob.chunkByLoadCharterScreeningScanHold(new ArrayList<>(List.of(units * 2L + 24L, units * 1L + 40L, units * 1L + 30L, units * 5L + 3L)), units * 9L + 25L);
        score += chunkByLoadCharterScreeningScanHoldRes.size();
        double bagExcessFeeCharterScreeningScanRerouteRes = VTSCharterScreeningScanCalc.bagExcessFeeCharterScreeningScanReroute((double) units * 2.81 + 11.6, (double) units * 1.26 + 22.5, (double) units * 2.11 + 24.4, (double) units * 0.99 + 4.9);
        score += (long) bagExcessFeeCharterScreeningScanRerouteRes;
        String viewCharterScreeningScanCargoRes = VTSCharterScreeningScanMapper.viewCharterScreeningScanCargo(units * 3L + 19L, units * 6L + 33L);
        notes = notes + ("|" + viewCharterScreeningScanCargoRes);
        long excessCharterScreeningScanPaxRes = VTSCharterScreeningScanJob.excessCharterScreeningScanPax(new ArrayList<>(List.of(82L, 28L, 29L, 48L, 20L)), 1143L);
        score += excessCharterScreeningScanPaxRes;
        long countOverCharterScreeningScanRes = VTSCharterScreeningScan.countOverCharterScreeningScan(new ArrayList<>(List.of(26L, 4L, 44L, 35L, 67L)), 2238L);
        score += countOverCharterScreeningScanRes;
        List<Long> tallyBandsCharterScreeningScanCargoRes = VTSCharterScreeningScanJob.tallyBandsCharterScreeningScanCargo(new ArrayList<>(List.of(units * 7L + 30L, units * 5L + 14L, units * 5L + 27L, units * 2L + 2L)));
        score += tallyBandsCharterScreeningScanCargoRes.size();
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long nearestCharterScreeningScanPointRes = VTSCharterScreeningScan.nearestCharterScreeningScanPoint(units * 8L + 16L, new ArrayList<>(List.of(units * 9L + 25L, units * 2L + 11L, units * 9L + 8L, units * 9L + 12L, units * 6L + 29L)));
        score += nearestCharterScreeningScanPointRes;
        long reactCharterScreeningScanFuelWeightRes = VTSCharterScreeningScanHandler.reactCharterScreeningScanFuelWeight("unknown", units * 7L + 22L, units * 8L + 24L);
        score += reactCharterScreeningScanFuelWeightRes;
        String routeCharterScreeningScanTailLadderRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanTailLadder(398L, 2964L);
        notes = notes + ("|" + routeCharterScreeningScanTailLadderRes);
        String labelCharterScreeningScanManifestRes = VTSCharterScreeningScanMapper.labelCharterScreeningScanManifest(units * 5L + 36L, units * 9L + 4L);
        notes = notes + (";" + labelCharterScreeningScanManifestRes);
        String routeCharterScreeningScanApronTreeRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanApronTree(1265L, 873L, 1231L);
        notes = notes + ("," + routeCharterScreeningScanApronTreeRes);
        String rateCharterScreeningScanKioskScoreRes = VTSCharterScreeningScanPolicy.rateCharterScreeningScanKioskScore(2430L, 1303L, 2208L);
        notes = notes + (";" + rateCharterScreeningScanKioskScoreRes);
        long overflowCostCharterScreeningScanRes = VTSCharterScreeningScan.overflowCostCharterScreeningScan(units * 9L + 11L, units * 1L + 27L);
        score += overflowCostCharterScreeningScanRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterScreeningScanRerouteRes = VTSCharterScreeningScanJob.runningBalanceCharterScreeningScanReroute(new ArrayList<>(List.of(27L, 76L, 66L)), 1594L);
        score += runningBalanceCharterScreeningScanRerouteRes;
        long sampledSumCharterScreeningScanMileageRes = VTSCharterScreeningScanJob.sampledSumCharterScreeningScanMileage(new ArrayList<>(List.of(units * 7L + 35L, units * 5L + 40L, units * 6L + 5L)));
        score += sampledSumCharterScreeningScanMileageRes;
        String severityCharterScreeningScanGateRes = VTSCharterScreeningScanAuditHook.severityCharterScreeningScanGate("agent", 1004L, 2090L);
        notes = notes + (";" + severityCharterScreeningScanGateRes);
        double turnBufferMinCharterScreeningScanLoadRes = VTSCharterScreeningScanCalc.turnBufferMinCharterScreeningScanLoad((double) units * 3.47 + 11.6, (double) units * 2.36 + 1.5, (double) units * 1.31 + 27.9, (double) units * 3.84 + 28.5);
        score += (long) turnBufferMinCharterScreeningScanLoadRes;
        String labelCharterScreeningScanHoldRes = VTSCharterScreeningScanMapper.labelCharterScreeningScanHold(units * 9L + 7L, units * 9L + 10L);
        notes = notes + ("|" + labelCharterScreeningScanHoldRes);
        String digestCharterScreeningScanTaxiRes = VTSCharterScreeningScanMapper.digestCharterScreeningScanTaxi(units * 9L + 3L, units * 9L + 27L);
        notes = notes + ("|" + digestCharterScreeningScanTaxiRes);
        String labelCharterScreeningScanBagRes = VTSCharterScreeningScanMapper.labelCharterScreeningScanBag(units * 5L + 1L, units * 8L + 29L);
        notes = notes + (";" + labelCharterScreeningScanBagRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterScreeningScanLoadRes = VTSCharterScreeningScanJob.batchCountCharterScreeningScanLoad(new ArrayList<>(List.of(25L, 25L, 10L, 27L)), 221L);
        score += batchCountCharterScreeningScanLoadRes;
        long nextOpenDayCharterScreeningScanHoldRes = VTSCharterScreeningScanSchedule.nextOpenDayCharterScreeningScanHold(2893L, new ArrayList<>(List.of(46L, 14L, 65L, 11L)));
        score += nextOpenDayCharterScreeningScanHoldRes;
        long envelopeSumCharterScreeningScanDeiceRes = VTSCharterScreeningScanAdapter.envelopeSumCharterScreeningScanDeice(new ArrayList<>(List.of(units * 7L + 17L, units * 2L + 20L, units * 3L + 14L, units * 6L + 26L, units * 6L + 37L)));
        score += envelopeSumCharterScreeningScanDeiceRes;
        boolean vetCharterScreeningScanTowOkRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanTowOk(2187L, 1518L);
        if (vetCharterScreeningScanTowOkRes) score += 9L;
        String judgeCharterScreeningScanConnectLadderRes = VTSCharterScreeningScanPolicy.judgeCharterScreeningScanConnectLadder(536L, 2986L);
        notes = notes + (";" + judgeCharterScreeningScanConnectLadderRes);
        String viewCharterScreeningScanMileageRes = VTSCharterScreeningScanMapper.viewCharterScreeningScanMileage(units * 7L + 31L, units * 4L + 21L);
        notes = notes + ("/" + viewCharterScreeningScanMileageRes);
        List<Long> tallyBandsCharterScreeningScanDispatchDispatchRes = VTSCharterScreeningScanJob.tallyBandsCharterScreeningScanDispatchDispatch(new ArrayList<>(List.of(units * 5L + 9L, units * 9L + 36L, units * 6L + 12L, units * 4L + 16L, units * 6L + 14L)));
        score += tallyBandsCharterScreeningScanDispatchDispatchRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterScreeningScanTurnRes = VTSCharterScreeningScanCalc.ancillaryShareCharterScreeningScanTurn((double) units * 0.58 + 25.3, (double) units * 1.58 + 6.2);
        score += (long) ancillaryShareCharterScreeningScanTurnRes;
        long collapseRepeatsCharterScreeningScanDispatchRes = VTSCharterScreeningScanJob.collapseRepeatsCharterScreeningScanDispatch(new ArrayList<>(List.of(units * 2L + 28L, units * 2L + 30L, units * 5L + 31L, units * 1L + 24L, units * 2L + 21L)));
        score += collapseRepeatsCharterScreeningScanDispatchRes;
        long vetCharterScreeningScanCrewMaskRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanCrewMask(752L, 607L);
        score += vetCharterScreeningScanCrewMaskRes;
        long ageCharterScreeningScanRes = VTSCharterScreeningScan.ageCharterScreeningScan(units * 5L + 5L, units * 3L + 27L);
        score += ageCharterScreeningScanRes;
        boolean canProcessCharterScreeningScanRes = VTSCharterScreeningScan.canProcessCharterScreeningScan(2641L, 2296L, 1044L);
        if (canProcessCharterScreeningScanRes) score += 6L;
        String classifyCharterScreeningScanLoadRes = VTSCharterScreeningScan.classifyCharterScreeningScanLoad((double) units * 3.33 + 12.0, (double) units * 0.69 + 17.8, (double) units * 1.21 + 19.3);
        notes = notes + (";" + classifyCharterScreeningScanLoadRes);
        String gradeCharterScreeningScanWeatherLadderRes = VTSCharterScreeningScanPolicy.gradeCharterScreeningScanWeatherLadder(units * 9L + 40L, units * 9L + 27L);
        notes = notes + ("," + gradeCharterScreeningScanWeatherLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleCharterScreeningScanCouponAcceptsRes = VTSCharterScreeningScanHandler.handleCharterScreeningScanCouponAccepts("hold", 1122L, 1336L);
        if (handleCharterScreeningScanCouponAcceptsRes) score += 3L;
        long freeUnitCharterScreeningScanRes = VTSCharterScreeningScan.freeUnitCharterScreeningScan(units * 9L + 6L, units * 7L + 38L);
        score += freeUnitCharterScreeningScanRes;
        double tripFuelKgCharterScreeningScanCrewRes = VTSCharterScreeningScanCalc.tripFuelKgCharterScreeningScanCrew((double) units * 0.54 + 4.6, (double) units * 2.07 + 28.1, (double) units * 1.64 + 2.9, (double) units * 2.8 + 29.8);
        score += (long) tripFuelKgCharterScreeningScanCrewRes;
        double crewDutyHoursCharterScreeningScanTurnRes = VTSCharterScreeningScanCalc.crewDutyHoursCharterScreeningScanTurn((double) units * 2.69 + 24.1, (double) units * 2.12 + 12.9, (double) units * 3.53 + 4.5);
        score += (long) crewDutyHoursCharterScreeningScanTurnRes;
        double deiceFluidLitresCharterScreeningScanManifestRes = VTSCharterScreeningScanCalc.deiceFluidLitresCharterScreeningScanManifest((double) units * 1.8 + 9.9, (double) units * 2.05 + 20.7, (double) units * 2.58 + 14.5);
        score += (long) deiceFluidLitresCharterScreeningScanManifestRes;
        String classifyCharterScreeningScanBagRes = VTSCharterScreeningScanPolicy.classifyCharterScreeningScanBag(units * 5L + 34L, units * 8L + 30L, units * 3L + 26L);
        notes = notes + ("," + classifyCharterScreeningScanBagRes);
        List<Long> allocateCharterScreeningScanRes = VTSCharterScreeningScan.allocateCharterScreeningScan(17L, new ArrayList<>(List.of(48L, 75L, 51L)));
        score += allocateCharterScreeningScanRes.size();
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterScreeningScanRes = VTSCharterScreeningScan.trailCharterScreeningScan("desk", "ops", 197L, 2521L);
        notes = notes + (";" + trailCharterScreeningScanRes);
        double bagExcessFeeCharterScreeningScanDeiceRes = VTSCharterScreeningScanCalc.bagExcessFeeCharterScreeningScanDeice((double) units * 3.61 + 28.6, (double) units * 2.87 + 5.0, (double) units * 0.73 + 10.9, (double) units * 1.52 + 29.7);
        score += (long) bagExcessFeeCharterScreeningScanDeiceRes;
        String severityCharterScreeningScanRadarRes = VTSCharterScreeningScanAuditHook.severityCharterScreeningScanRadar(caseId + "-c", units * 1L + 5L, units * 2L + 40L);
        notes = notes + ("," + severityCharterScreeningScanRadarRes);
        String routeCharterScreeningScanLoungeMemberRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanLoungeMember(2777L, 1980L, true);
        notes = notes + ("," + routeCharterScreeningScanLoungeMemberRes);
        double delayCompensationCharterScreeningScanSlotRes = VTSCharterScreeningScanCalc.delayCompensationCharterScreeningScanSlot((double) units * 3.55 + 8.0, (double) units * 2.83 + 29.2, (double) units * 2.94 + 29.0, (double) units * 2.8 + 21.8, (double) units * 3.96 + 24.1);
        score += (long) delayCompensationCharterScreeningScanSlotRes;
        long reconcileCharterScreeningScanRes = VTSCharterScreeningScan.reconcileCharterScreeningScan(new ArrayList<>(List.of(79L, 51L, 75L)), new ArrayList<>(List.of(75L, 42L, 90L)), 834L);
        score += reconcileCharterScreeningScanRes;
        String routeCharterScreeningScanDispatchMemberRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanDispatchMember(1014L, 2295L, false);
        notes = notes + ("," + routeCharterScreeningScanDispatchMemberRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterScreeningScanWithinRes = VTSCharterScreeningScan.grantCharterScreeningScanWithin(units * 6L + 39L, units * 2L + 34L, units * 9L + 1L);
        score += grantCharterScreeningScanWithinRes;
        long priceCharterScreeningScanCharterWeightRes = VTSCharterScreeningScan.priceCharterScreeningScanCharterWeight(2968L);
        score += priceCharterScreeningScanCharterWeightRes;
        long longestStreakCharterScreeningScanBagRes = VTSCharterScreeningScanJob.longestStreakCharterScreeningScanBag(new ArrayList<>(List.of(77L, 47L, 67L)), 1874L);
        score += longestStreakCharterScreeningScanBagRes;
        long nextRunCharterScreeningScanTaxiRes = VTSCharterScreeningScanSchedule.nextRunCharterScreeningScanTaxi(2562L);
        score += nextRunCharterScreeningScanTaxiRes;
        long steadyBandCharterScreeningScanRes = VTSCharterScreeningScan.steadyBandCharterScreeningScan(units * 6L + 39L, units * 8L + 36L);
        score += steadyBandCharterScreeningScanRes;
        long ladderCharterScreeningScanChargeRes = VTSCharterScreeningScan.ladderCharterScreeningScanCharge(units * 7L + 10L, units * 9L + 11L);
        score += ladderCharterScreeningScanChargeRes;
        long missedRunsCharterScreeningScanDispatchRes = VTSCharterScreeningScanSchedule.missedRunsCharterScreeningScanDispatch(units * 4L + 36L, units * 3L + 34L);
        score += missedRunsCharterScreeningScanDispatchRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterScreeningScanRerouteMaskRes = VTSCharterScreeningScanValidator.checkCharterScreeningScanRerouteMask(392L, 1812L);
        score += checkCharterScreeningScanRerouteMaskRes;
        double turnBufferMinCharterScreeningScanManifestRes = VTSCharterScreeningScanCalc.turnBufferMinCharterScreeningScanManifest((double) units * 0.88 + 19.4, (double) units * 1.12 + 18.5, (double) units * 2.92 + 11.3, (double) units * 2.31 + 24.0);
        score += (long) turnBufferMinCharterScreeningScanManifestRes;
        long nextRunCharterScreeningScanPalletRes = VTSCharterScreeningScanSchedule.nextRunCharterScreeningScanPallet(units * 3L + 12L);
        score += nextRunCharterScreeningScanPalletRes;
        String windowNowCharterScreeningScanManifestRes = VTSCharterScreeningScanSchedule.windowNowCharterScreeningScanManifest(2045L, 1725L);
        notes = notes + ("/" + windowNowCharterScreeningScanManifestRes);
        String severityCharterScreeningScanSectorRes = VTSCharterScreeningScanAuditHook.severityCharterScreeningScanSector("desk", 1633L, 2033L);
        notes = notes + ("," + severityCharterScreeningScanSectorRes);
        boolean enforceCharterScreeningScanLimitRes = VTSCharterScreeningScan.enforceCharterScreeningScanLimit(59.7, 20.3, 19.8);
        if (enforceCharterScreeningScanLimitRes) score += 5L;
        String severityCharterScreeningScanHoldRes = VTSCharterScreeningScanAuditHook.severityCharterScreeningScanHold(caseId + "-c", units * 5L + 5L, units * 2L + 21L);
        notes = notes + ("|" + severityCharterScreeningScanHoldRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterScreeningScanFuelPalletRes = VTSCharterScreeningScanAdapter.envelopeSumCharterScreeningScanFuelPallet(new ArrayList<>(List.of(units * 3L + 28L, units * 1L + 34L, units * 7L + 38L)));
        score += envelopeSumCharterScreeningScanFuelPalletRes;
        long absorbCharterScreeningScanWeatherAmountRes = VTSCharterScreeningScanHandler.absorbCharterScreeningScanWeatherAmount("clear", units * 8L + 1L, units * 1L + 16L);
        score += absorbCharterScreeningScanWeatherAmountRes;
        String routeCharterScreeningScanHangarRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanHangar(units * 3L + 26L, units * 4L + 4L, units * 3L + 36L);
        notes = notes + ("/" + routeCharterScreeningScanHangarRes);
        long nextRunCharterScreeningScanCrewRes = VTSCharterScreeningScanSchedule.nextRunCharterScreeningScanCrew(2720L);
        score += nextRunCharterScreeningScanCrewRes;
        long averageCharterScreeningScanWeightedRes = VTSCharterScreeningScan.averageCharterScreeningScanWeighted(new ArrayList<>(List.of(24L, 39L, 61L)), new ArrayList<>(List.of(62L, 21L, 77L, 17L)));
        score += averageCharterScreeningScanWeightedRes;
        String stampCharterScreeningScanRerouteRes = VTSCharterScreeningScanAuditHook.stampCharterScreeningScanReroute("batch", "batch", 732L, 1603L);
        notes = notes + ("," + stampCharterScreeningScanRerouteRes);
        String summaryCharterScreeningScanCabinRes = VTSCharterScreeningScanMapper.summaryCharterScreeningScanCabin(units * 6L + 3L, units * 1L + 26L);
        notes = notes + ("/" + summaryCharterScreeningScanCabinRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterScreeningScanSlotRes = VTSCharterScreeningScanAdapter.encodeCharterScreeningScanSlot(1175L);
        notes = notes + ("|" + encodeCharterScreeningScanSlotRes);
        double turnBufferMinCharterScreeningScanFareRes = VTSCharterScreeningScanCalc.turnBufferMinCharterScreeningScanFare((double) units * 3.33 + 10.2, (double) units * 0.85 + 19.1, (double) units * 3.53 + 2.1, (double) units * 3.42 + 3.0);
        score += (long) turnBufferMinCharterScreeningScanFareRes;
        String validateCharterScreeningScanHangarVerdictRes = VTSCharterScreeningScanValidator.validateCharterScreeningScanHangarVerdict(2721L, 1349L);
        notes = notes + (";" + validateCharterScreeningScanHangarVerdictRes);
        long decodeCharterScreeningScanTurnRes = VTSCharterScreeningScanAdapter.decodeCharterScreeningScanTurn("TURN");
        score += decodeCharterScreeningScanTurnRes;
        boolean inspectCharterScreeningScanFareOkRes = VTSCharterScreeningScanValidator.inspectCharterScreeningScanFareOk(551L, 127L);
        if (inspectCharterScreeningScanFareOkRes) score += 8L;
        String checkpointCharterScreeningScanApronRes = VTSCharterScreeningScanAuditHook.checkpointCharterScreeningScanApron("agent", 245L);
        notes = notes + ("/" + checkpointCharterScreeningScanApronRes);
        double bagExcessFeeCharterScreeningScanWeatherRes = VTSCharterScreeningScanCalc.bagExcessFeeCharterScreeningScanWeather((double) units * 2.48 + 27.2, (double) units * 0.96 + 18.5, (double) units * 0.84 + 28.1, (double) units * 1.0 + 16.5);
        score += (long) bagExcessFeeCharterScreeningScanWeatherRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterScreeningScanConnectRes = VTSCharterScreeningScanMapper.labelCharterScreeningScanConnect(units * 9L + 27L, units * 1L + 7L);
        notes = notes + (";" + labelCharterScreeningScanConnectRes);
        long parityCharterScreeningScanRes = VTSCharterScreeningScan.parityCharterScreeningScan(2323L);
        score += parityCharterScreeningScanRes;
        long decodeCharterScreeningScanSectorRes = VTSCharterScreeningScanAdapter.decodeCharterScreeningScanSector("TAXI");
        score += decodeCharterScreeningScanSectorRes;
        String summaryCharterScreeningScanDeiceRes = VTSCharterScreeningScanMapper.summaryCharterScreeningScanDeice(units * 8L + 32L, units * 4L + 24L);
        notes = notes + ("|" + summaryCharterScreeningScanDeiceRes);
        String screenCharterScreeningScanTaxiNotesRes = VTSCharterScreeningScanValidator.screenCharterScreeningScanTaxiNotes(1349L, 2267L);
        notes = notes + ("," + screenCharterScreeningScanTaxiNotesRes);
        String judgeCharterScreeningScanDispatchLadderRes = VTSCharterScreeningScanPolicy.judgeCharterScreeningScanDispatchLadder(units * 1L + 33L, units * 3L + 31L);
        notes = notes + ("/" + judgeCharterScreeningScanDispatchLadderRes);
        long envelopeSumCharterScreeningScanMealRes = VTSCharterScreeningScanAdapter.envelopeSumCharterScreeningScanMeal(new ArrayList<>(List.of(units * 4L + 3L, units * 6L + 21L, units * 4L + 39L)));
        score += envelopeSumCharterScreeningScanMealRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterScreeningScanApronRes = VTSCharterScreeningScanPolicy.routeCharterScreeningScanApron(918L, 1042L, 925L);
        notes = notes + ("/" + routeCharterScreeningScanApronRes);
        long decodeCharterScreeningScanTaxiRes = VTSCharterScreeningScanAdapter.decodeCharterScreeningScanTaxi("UPLIFT");
        score += decodeCharterScreeningScanTaxiRes;
        long validateCharterScreeningScanBoardingErrorsRes = VTSCharterScreeningScanValidator.validateCharterScreeningScanBoardingErrors(2499L, 2378L);
        score += validateCharterScreeningScanBoardingErrorsRes;
        String wrapCharterScreeningScanDeiceRes = VTSCharterScreeningScanAdapter.wrapCharterScreeningScanDeice("SCANNED", units * 9L + 25L);
        notes = notes + ("/" + wrapCharterScreeningScanDeiceRes);
        long tallyCharterScreeningScanBagRatioRes = VTSCharterScreeningScan.tallyCharterScreeningScanBagRatio(2859L);
        score += tallyCharterScreeningScanBagRatioRes;
        List<Long> chunkByLoadCharterScreeningScanBlockRes = VTSCharterScreeningScanJob.chunkByLoadCharterScreeningScanBlock(new ArrayList<>(List.of(83L, 51L, 62L, 27L)), 1822L);
        score += chunkByLoadCharterScreeningScanBlockRes.size();
        String viewCharterScreeningScanApronRes = VTSCharterScreeningScanMapper.viewCharterScreeningScanApron(units * 1L + 35L, units * 6L + 16L);
        notes = notes + (";" + viewCharterScreeningScanApronRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterScreeningScanSectorRes = VTSCharterScreeningScanCalc.ancillaryShareCharterScreeningScanSector((double) units * 0.9 + 15.2, (double) units * 3.1 + 27.0);
        score += (long) ancillaryShareCharterScreeningScanSectorRes;
        List<Long> tallyBandsCharterScreeningScanDispatchRes = VTSCharterScreeningScanJob.tallyBandsCharterScreeningScanDispatch(new ArrayList<>(List.of(units * 2L + 34L, units * 8L + 36L, units * 7L + 12L, units * 1L + 34L, units * 4L + 5L)));
        score += tallyBandsCharterScreeningScanDispatchRes.size();
        boolean absorbCharterScreeningScanConnectAcceptsRes = VTSCharterScreeningScanHandler.absorbCharterScreeningScanConnectAccepts("hold", 289L, 65L);
        if (absorbCharterScreeningScanConnectAcceptsRes) score += 8L;
        long fairShareCharterScreeningScanRes = VTSCharterScreeningScan.fairShareCharterScreeningScan(units * 3L + 26L, units * 6L + 13L);
        score += fairShareCharterScreeningScanRes;
        long headroomCharterScreeningScanRes = VTSCharterScreeningScan.headroomCharterScreeningScan(units * 4L + 35L, units * 5L + 37L);
        score += headroomCharterScreeningScanRes;
        String negotiateCharterScreeningScanSlottingRes = VTSCharterScreeningScanAdapter.negotiateCharterScreeningScanSlotting(1931L, "QUEUED");
        notes = notes + ("," + negotiateCharterScreeningScanSlottingRes);
        long longestStreakCharterScreeningScanMealRes = VTSCharterScreeningScanJob.longestStreakCharterScreeningScanMeal(new ArrayList<>(List.of(units * 3L + 39L, units * 2L + 16L, units * 5L + 28L)), units * 6L + 28L);
        score += longestStreakCharterScreeningScanMealRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCharterScreeningScanRes = VTSCharterScreeningScan.rationCharterScreeningScan(new ArrayList<>(List.of(46L, 41L, 5L)), 1855L);
        score += rationCharterScreeningScanRes.size();
        String respondCharterScreeningScanWeatherStrictRes = VTSCharterScreeningScanHandler.respondCharterScreeningScanWeatherStrict("hold", 2921L, 11L);
        notes = notes + ("," + respondCharterScreeningScanWeatherStrictRes);
        long absorbCharterScreeningScanBagAmountRes = VTSCharterScreeningScanHandler.absorbCharterScreeningScanBagAmount("hold", units * 3L + 12L, units * 2L + 25L);
        score += absorbCharterScreeningScanBagAmountRes;
        long rankCharterScreeningScanRes = VTSCharterScreeningScan.rankCharterScreeningScan(1850L, 581L, 461L, false);
        score += rankCharterScreeningScanRes;
        boolean validateCharterScreeningScanFareOkRes = VTSCharterScreeningScanValidator.validateCharterScreeningScanFareOk(2284L, 2253L);
        if (validateCharterScreeningScanFareOkRes) score += 5L;
        String judgeCharterScreeningScanMileageTreeRes = VTSCharterScreeningScanPolicy.judgeCharterScreeningScanMileageTree(units * 7L + 27L, units * 6L + 3L, units * 6L + 39L);
        notes = notes + ("|" + judgeCharterScreeningScanMileageTreeRes);
        long spreadOfCharterScreeningScanRerouteRes = VTSCharterScreeningScanJob.spreadOfCharterScreeningScanReroute(new ArrayList<>(List.of(units * 4L + 2L, units * 8L + 17L, units * 7L + 34L)));
        score += spreadOfCharterScreeningScanRerouteRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterScreeningScanLoadRes = VTSCharterScreeningScanAdapter.envelopeSumCharterScreeningScanLoad(new ArrayList<>(List.of(2L, 10L, 29L, 44L, 33L)));
        score += envelopeSumCharterScreeningScanLoadRes;
        String wrapCharterScreeningScanSectorRes = VTSCharterScreeningScanAdapter.wrapCharterScreeningScanSector("QUEUED", units * 3L + 32L);
        notes = notes + ("," + wrapCharterScreeningScanSectorRes);
        long screenCharterScreeningScanRampMaskRes = VTSCharterScreeningScanValidator.screenCharterScreeningScanRampMask(2746L, 1613L);
        score += screenCharterScreeningScanRampMaskRes;
        boolean vetCharterScreeningScanBagOkRes = VTSCharterScreeningScanValidator.vetCharterScreeningScanBagOk(units * 4L + 15L, units * 6L + 34L);
        if (vetCharterScreeningScanBagOkRes) score += 1L;
        List<Long> apportionCharterScreeningScanLinesRes = VTSCharterScreeningScan.apportionCharterScreeningScanLines(2160L, new ArrayList<>(List.of(35L, 56L, 2L)));
        score += apportionCharterScreeningScanLinesRes.size();
        String judgeCharterScreeningScanPalletLadderRes = VTSCharterScreeningScanPolicy.judgeCharterScreeningScanPalletLadder(units * 5L + 8L, units * 4L + 2L);
        notes = notes + ("|" + judgeCharterScreeningScanPalletLadderRes);
        long apportionCharterScreeningScanRes = VTSCharterScreeningScan.apportionCharterScreeningScan(74L, 26L, 2860L);
        score += apportionCharterScreeningScanRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterScreeningScan review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactCharterScreeningScanRadarRes = VTSCharterScreeningScanHandler.reactCharterScreeningScanRadar("clear", 1838L);
        notes = notes + ("," + reactCharterScreeningScanRadarRes);
        long checkDigitCharterScreeningScanRes = VTSCharterScreeningScan.checkDigitCharterScreeningScan(2605L);
        score += checkDigitCharterScreeningScanRes;
        long spreadOfCharterScreeningScanSlotRes = VTSCharterScreeningScanJob.spreadOfCharterScreeningScanSlot(new ArrayList<>(List.of(units * 1L + 3L, units * 3L + 35L, units * 4L + 2L, units * 1L + 10L)));
        score += spreadOfCharterScreeningScanSlotRes;
        double takeoffMassKgCharterScreeningScanMealRes = VTSCharterScreeningScanCalc.takeoffMassKgCharterScreeningScanMeal((double) units * 2.64 + 8.4, (double) units * 2.25 + 21.6, (double) units * 2.86 + 29.2, (double) units * 3.16 + 3.6);
        score += (long) takeoffMassKgCharterScreeningScanMealRes;
        String wrapCharterScreeningScanFuelRes = VTSCharterScreeningScanAdapter.wrapCharterScreeningScanFuel("PALLET", 1797L);
        notes = notes + ("," + wrapCharterScreeningScanFuelRes);
        long envelopeSumCharterScreeningScanFuelRes = VTSCharterScreeningScanAdapter.envelopeSumCharterScreeningScanFuel(new ArrayList<>(List.of(units * 2L + 39L, units * 2L + 25L, units * 8L + 3L, units * 8L + 13L, units * 4L + 26L)));
        score += envelopeSumCharterScreeningScanFuelRes;
        long accrueLateCharterScreeningScanRes = VTSCharterScreeningScan.accrueLateCharterScreeningScan(1467L, 272L);
        score += accrueLateCharterScreeningScanRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterScreeningScan(String caseId, long units) {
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
        return trail;
    }
}
