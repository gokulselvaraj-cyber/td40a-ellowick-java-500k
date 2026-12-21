package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterTierReview: runs every rule and layer of the entity in steps. */
public final class VTSCharterTierReviewReview {
    private VTSCharterTierReviewReview() {}

    // CharterTierReview review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterTierReviewBagScoreRes = VTSCharterTierReviewPolicy.classifyCharterTierReviewBagScore(952L, 51L, 1215L);
        notes = notes + ("/" + classifyCharterTierReviewBagScoreRes);
        boolean withinLimitCharterTierReviewRes = VTSCharterTierReview.withinLimitCharterTierReview((double) units * 1.23 + 2.2, (double) units * 1.51 + 23.6, (double) units * 1.62 + 1.9);
        if (withinLimitCharterTierReviewRes) score += 1L;
        double reserveFuelKgCharterTierReviewCrewRes = VTSCharterTierReviewCalc.reserveFuelKgCharterTierReviewCrew((double) units * 2.62 + 18.8, (double) units * 0.91 + 28.6, (double) units * 2.1 + 9.5);
        score += (long) reserveFuelKgCharterTierReviewCrewRes;
        String judgeCharterTierReviewSlottingLadderRes = VTSCharterTierReviewPolicy.judgeCharterTierReviewSlottingLadder(units * 6L + 40L, units * 7L + 35L);
        notes = notes + ("|" + judgeCharterTierReviewSlottingLadderRes);
        long steppedPenaltyCharterTierReviewRes = VTSCharterTierReview.steppedPenaltyCharterTierReview(units * 2L + 14L, units * 1L + 22L);
        score += steppedPenaltyCharterTierReviewRes;
        long absorbCharterTierReviewRadarAmountRes = VTSCharterTierReviewHandler.absorbCharterTierReviewRadarAmount("block", units * 9L + 39L, units * 7L + 22L);
        score += absorbCharterTierReviewRadarAmountRes;
        long nextRunCharterTierReviewBagRes = VTSCharterTierReviewSchedule.nextRunCharterTierReviewBag(1786L);
        score += nextRunCharterTierReviewBagRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterTierReviewSectorRes = VTSCharterTierReviewAuditHook.auditCharterTierReviewSector("agent", "desk", 2501L, 2049L);
        notes = notes + (";" + auditCharterTierReviewSectorRes);
        long accrueLateCharterTierReviewRes = VTSCharterTierReview.accrueLateCharterTierReview(1036L, 515L);
        score += accrueLateCharterTierReviewRes;
        String wrapCharterTierReviewBagRes = VTSCharterTierReviewAdapter.wrapCharterTierReviewBag("??", units * 6L + 15L);
        notes = notes + (";" + wrapCharterTierReviewBagRes);
        String severityCharterTierReviewConnectRes = VTSCharterTierReviewAuditHook.severityCharterTierReviewConnect(caseId + "-c", units * 3L + 27L, units * 1L + 38L);
        notes = notes + ("|" + severityCharterTierReviewConnectRes);
        double tripFuelKgCharterTierReviewHoldRes = VTSCharterTierReviewCalc.tripFuelKgCharterTierReviewHold((double) units * 3.91 + 24.5, (double) units * 3.95 + 25.7, (double) units * 2.94 + 18.3, (double) units * 2.34 + 17.6);
        score += (long) tripFuelKgCharterTierReviewHoldRes;
        double bagExcessFeeCharterTierReviewDispatchRes = VTSCharterTierReviewCalc.bagExcessFeeCharterTierReviewDispatch((double) units * 1.37 + 3.0, (double) units * 2.19 + 5.6, (double) units * 1.07 + 6.6, (double) units * 3.43 + 10.0);
        score += (long) bagExcessFeeCharterTierReviewDispatchRes;
        boolean absorbCharterTierReviewPushbackAcceptsRes = VTSCharterTierReviewHandler.absorbCharterTierReviewPushbackAccepts("unknown", units * 7L + 31L, units * 1L + 10L);
        if (absorbCharterTierReviewPushbackAcceptsRes) score += 6L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterTierReviewWeatherErrorsRes = VTSCharterTierReviewValidator.screenCharterTierReviewWeatherErrors(units * 8L + 7L, units * 2L + 15L);
        score += screenCharterTierReviewWeatherErrorsRes;
        long spreadOfCharterTierReviewSlotRes = VTSCharterTierReviewJob.spreadOfCharterTierReviewSlot(new ArrayList<>(List.of(units * 5L + 33L, units * 2L + 3L, units * 8L + 7L, units * 3L + 7L)));
        score += spreadOfCharterTierReviewSlotRes;
        List<Long> allocateCharterTierReviewRes = VTSCharterTierReview.allocateCharterTierReview(2575L, new ArrayList<>(List.of(88L, 65L, 33L)));
        score += allocateCharterTierReviewRes.size();
        long runningBalanceCharterTierReviewSectorRes = VTSCharterTierReviewJob.runningBalanceCharterTierReviewSector(new ArrayList<>(List.of(units * 7L + 30L, units * 2L + 16L, units * 9L + 1L, units * 6L + 2L, units * 4L + 22L)), units * 4L + 10L);
        score += runningBalanceCharterTierReviewSectorRes;
        double bagExcessFeeCharterTierReviewBlockRes = VTSCharterTierReviewCalc.bagExcessFeeCharterTierReviewBlock((double) units * 2.23 + 2.2, (double) units * 1.85 + 14.5, (double) units * 0.7 + 26.3, (double) units * 3.21 + 20.6);
        score += (long) bagExcessFeeCharterTierReviewBlockRes;
        long envelopeSumCharterTierReviewLoadRes = VTSCharterTierReviewAdapter.envelopeSumCharterTierReviewLoad(new ArrayList<>(List.of(units * 2L + 10L, units * 7L + 12L, units * 6L + 2L, units * 1L + 16L, units * 9L + 23L)));
        score += envelopeSumCharterTierReviewLoadRes;
        String absorbCharterTierReviewLoadStrictRes = VTSCharterTierReviewHandler.absorbCharterTierReviewLoadStrict("mileage", 64L, 21L);
        notes = notes + ("/" + absorbCharterTierReviewLoadStrictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterTierReviewRes = VTSCharterTierReview.checkWindowCharterTierReview(1225L, 1017L, 1636L);
        if (checkWindowCharterTierReviewRes) score += 4L;
        long carryOverCharterTierReviewRes = VTSCharterTierReview.carryOverCharterTierReview(943L, 1361L, 2940L);
        score += carryOverCharterTierReviewRes;
        String classifyCharterTierReviewWeatherScoreRes = VTSCharterTierReviewPolicy.classifyCharterTierReviewWeatherScore(units * 4L + 33L, units * 5L + 27L, units * 4L + 32L);
        notes = notes + ("," + classifyCharterTierReviewWeatherScoreRes);
        List<Long> chunkByLoadCharterTierReviewDeiceRes = VTSCharterTierReviewJob.chunkByLoadCharterTierReviewDeice(new ArrayList<>(List.of(22L, 73L, 21L)), 2649L);
        score += chunkByLoadCharterTierReviewDeiceRes.size();
        long excessCharterTierReviewConnectRes = VTSCharterTierReviewJob.excessCharterTierReviewConnect(new ArrayList<>(List.of(units * 6L + 7L, units * 2L + 10L, units * 5L + 23L, units * 4L + 21L)), units * 7L + 22L);
        score += excessCharterTierReviewConnectRes;
        long windowCharterTierReviewMeanRes = VTSCharterTierReview.windowCharterTierReviewMean(new ArrayList<>(List.of(3L, 76L, 47L)), 717L);
        score += windowCharterTierReviewMeanRes;
        long nextRunCharterTierReviewBlockRes = VTSCharterTierReviewSchedule.nextRunCharterTierReviewBlock(735L);
        score += nextRunCharterTierReviewBlockRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteCharterTierReviewBagRateRes = VTSCharterTierReview.quoteCharterTierReviewBagRate(units * 5L + 40L);
        score += quoteCharterTierReviewBagRateRes;
        String gradeCharterTierReviewBlockMemberRes = VTSCharterTierReviewPolicy.gradeCharterTierReviewBlockMember(633L, 1079L, false);
        notes = notes + ("|" + gradeCharterTierReviewBlockMemberRes);
        long longestStreakCharterTierReviewDispatchRes = VTSCharterTierReviewJob.longestStreakCharterTierReviewDispatch(new ArrayList<>(List.of(50L, 55L, 7L, 35L, 4L)), 958L);
        score += longestStreakCharterTierReviewDispatchRes;
        double reserveFuelKgCharterTierReviewFuelRes = VTSCharterTierReviewCalc.reserveFuelKgCharterTierReviewFuel((double) units * 2.97 + 19.8, (double) units * 1.78 + 4.8, (double) units * 3.79 + 4.9);
        score += (long) reserveFuelKgCharterTierReviewFuelRes;
        String exportCharterTierReviewRerouteRes = VTSCharterTierReviewMapper.exportCharterTierReviewReroute(units * 7L + 4L, units * 5L + 38L);
        notes = notes + ("," + exportCharterTierReviewRerouteRes);
        String snapshotCharterTierReviewTowRes = VTSCharterTierReviewMapper.snapshotCharterTierReviewTow(units * 2L + 27L, units * 8L + 1L);
        notes = notes + (";" + snapshotCharterTierReviewTowRes);
        long receiveCharterTierReviewUpgradeAmountRes = VTSCharterTierReviewHandler.receiveCharterTierReviewUpgradeAmount("defer", 1582L, 1063L);
        score += receiveCharterTierReviewUpgradeAmountRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterTierReviewGalleyRes = VTSCharterTierReviewSchedule.nextOpenDayCharterTierReviewGalley(units * 6L + 22L, new ArrayList<>(List.of(units * 2L + 31L, units * 8L + 31L, units * 1L + 16L, units * 1L + 13L, units * 2L + 7L)));
        score += nextOpenDayCharterTierReviewGalleyRes;
        long decodeCharterTierReviewRerouteRes = VTSCharterTierReviewAdapter.decodeCharterTierReviewReroute("FARE");
        score += decodeCharterTierReviewRerouteRes;
        String wrapCharterTierReviewGateRes = VTSCharterTierReviewAdapter.wrapCharterTierReviewGate("SLOTTING", 996L);
        notes = notes + (";" + wrapCharterTierReviewGateRes);
        String snapshotCharterTierReviewCargoRes = VTSCharterTierReviewMapper.snapshotCharterTierReviewCargo(units * 8L + 20L, units * 3L + 33L);
        notes = notes + ("," + snapshotCharterTierReviewCargoRes);
        String labelCharterTierReviewGateRes = VTSCharterTierReviewMapper.labelCharterTierReviewGate(units * 1L + 35L, units * 9L + 26L);
        notes = notes + ("," + labelCharterTierReviewGateRes);
        String viewCharterTierReviewCrewRes = VTSCharterTierReviewMapper.viewCharterTierReviewCrew(units * 4L + 23L, units * 6L + 4L);
        notes = notes + ("/" + viewCharterTierReviewCrewRes);
        long backoffCharterTierReviewRes = VTSCharterTierReview.backoffCharterTierReview(2105L, 1751L, 2699L);
        score += backoffCharterTierReviewRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterTierReviewHangarRes = VTSCharterTierReviewAdapter.encodeCharterTierReviewHangar(275L);
        notes = notes + ("|" + encodeCharterTierReviewHangarRes);
        String checkpointCharterTierReviewPushbackRes = VTSCharterTierReviewAuditHook.checkpointCharterTierReviewPushback("desk", 896L);
        notes = notes + ("," + checkpointCharterTierReviewPushbackRes);
        String labelCharterTierReviewLoungeRes = VTSCharterTierReviewMapper.labelCharterTierReviewLounge(units * 4L + 34L, units * 5L + 18L);
        notes = notes + ("/" + labelCharterTierReviewLoungeRes);
        String decideCharterTierReviewDispatchRes = VTSCharterTierReviewPolicy.decideCharterTierReviewDispatch(2753L, 2411L, 2252L);
        notes = notes + ("," + decideCharterTierReviewDispatchRes);
        long decodeCharterTierReviewStandRes = VTSCharterTierReviewAdapter.decodeCharterTierReviewStand("PAX");
        score += decodeCharterTierReviewStandRes;
        long reactCharterTierReviewTowWeightRes = VTSCharterTierReviewHandler.reactCharterTierReviewTowWeight("unknown", 967L, 2721L);
        score += reactCharterTierReviewTowWeightRes;
        long dominantCharterTierReviewLineRes = VTSCharterTierReview.dominantCharterTierReviewLine(new ArrayList<>(List.of(units * 7L + 21L, units * 5L + 14L, units * 8L + 8L, units * 8L + 5L, units * 9L + 25L)), new ArrayList<>(List.of(units * 1L + 31L, units * 2L + 32L, units * 9L + 25L, units * 4L + 11L)));
        score += dominantCharterTierReviewLineRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterTierReviewTaxiRes = VTSCharterTierReviewCalc.ancillaryShareCharterTierReviewTaxi((double) units * 0.88 + 22.5, (double) units * 1.05 + 12.8);
        score += (long) ancillaryShareCharterTierReviewTaxiRes;
        String judgeCharterTierReviewTailRes = VTSCharterTierReviewPolicy.judgeCharterTierReviewTail(2501L, 469L, 820L);
        notes = notes + ("|" + judgeCharterTierReviewTailRes);
        long nextRunCharterTierReviewKioskRes = VTSCharterTierReviewSchedule.nextRunCharterTierReviewKiosk(units * 9L + 20L);
        score += nextRunCharterTierReviewKioskRes;
        long countOverCharterTierReviewRes = VTSCharterTierReview.countOverCharterTierReview(new ArrayList<>(List.of(units * 6L + 7L, units * 7L + 11L, units * 2L + 24L, units * 2L + 14L)), units * 7L + 40L);
        score += countOverCharterTierReviewRes;
        long longestStreakCharterTierReviewConnectRes = VTSCharterTierReviewJob.longestStreakCharterTierReviewConnect(new ArrayList<>(List.of(units * 3L + 25L, units * 8L + 1L, units * 8L + 24L, units * 4L + 34L, units * 6L + 12L)), units * 4L + 6L);
        score += longestStreakCharterTierReviewConnectRes;
        String severityCharterTierReviewCouponRes = VTSCharterTierReviewAuditHook.severityCharterTierReviewCoupon(caseId + "-d", units * 7L + 18L, units * 7L + 21L);
        notes = notes + ("," + severityCharterTierReviewCouponRes);
        String reactCharterTierReviewDispatchStrictRes = VTSCharterTierReviewHandler.reactCharterTierReviewDispatchStrict("upgrade", 2778L, 33L);
        notes = notes + ("," + reactCharterTierReviewDispatchStrictRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterTierReviewSlottingRes = VTSCharterTierReviewJob.spreadOfCharterTierReviewSlotting(new ArrayList<>(List.of(units * 4L + 21L, units * 2L + 2L, units * 5L + 3L, units * 4L + 36L, units * 8L + 2L)));
        score += spreadOfCharterTierReviewSlottingRes;
        long excessCharterTierReviewManifestRes = VTSCharterTierReviewJob.excessCharterTierReviewManifest(new ArrayList<>(List.of(60L, 4L, 20L, 87L)), 2886L);
        score += excessCharterTierReviewManifestRes;
        long decodeCharterTierReviewBlockRes = VTSCharterTierReviewAdapter.decodeCharterTierReviewBlock("TAXI");
        score += decodeCharterTierReviewBlockRes;
        long absorbCharterTierReviewStandAmountRes = VTSCharterTierReviewHandler.absorbCharterTierReviewStandAmount("notify", units * 4L + 38L, units * 3L + 31L);
        score += absorbCharterTierReviewStandAmountRes;
        long nextOpenDayCharterTierReviewHoldRes = VTSCharterTierReviewSchedule.nextOpenDayCharterTierReviewHold(111L, new ArrayList<>(List.of(67L, 19L, 55L, 13L, 44L)));
        score += nextOpenDayCharterTierReviewHoldRes;
        double crewDutyHoursCharterTierReviewStandRes = VTSCharterTierReviewCalc.crewDutyHoursCharterTierReviewStand((double) units * 2.24 + 17.5, (double) units * 1.49 + 29.8, (double) units * 3.81 + 7.8);
        score += (long) crewDutyHoursCharterTierReviewStandRes;
        long collapseRepeatsCharterTierReviewConnectRes = VTSCharterTierReviewJob.collapseRepeatsCharterTierReviewConnect(new ArrayList<>(List.of(units * 3L + 9L, units * 2L + 30L, units * 5L + 14L, units * 2L + 22L)));
        score += collapseRepeatsCharterTierReviewConnectRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterTierReviewBlockRes = VTSCharterTierReviewSchedule.isDueCharterTierReviewBlock(2972L, 1993L, 1163L);
        if (isDueCharterTierReviewBlockRes) score += 1L;
        double tripFuelKgCharterTierReviewBagRes = VTSCharterTierReviewCalc.tripFuelKgCharterTierReviewBag((double) units * 0.89 + 26.8, (double) units * 2.94 + 10.7, (double) units * 3.64 + 1.0, (double) units * 2.78 + 29.3);
        score += (long) tripFuelKgCharterTierReviewBagRes;
        long cappedAverageCharterTierReviewRes = VTSCharterTierReview.cappedAverageCharterTierReview(new ArrayList<>(List.of(63L, 13L, 76L, 11L, 64L)), new ArrayList<>(List.of(1L, 60L, 48L, 85L, 43L)));
        score += cappedAverageCharterTierReviewRes;
        String trailCharterTierReviewRampRes = VTSCharterTierReviewAuditHook.trailCharterTierReviewRamp(caseId + "-b", caseId + "-b", units * 3L + 26L, units * 3L + 29L);
        notes = notes + ("/" + trailCharterTierReviewRampRes);
        double takeoffMassKgCharterTierReviewBlockRes = VTSCharterTierReviewCalc.takeoffMassKgCharterTierReviewBlock((double) units * 1.23 + 9.5, (double) units * 1.18 + 6.4, (double) units * 2.0 + 19.5, (double) units * 2.87 + 13.7);
        score += (long) takeoffMassKgCharterTierReviewBlockRes;
        double takeoffMassKgCharterTierReviewLoungeRes = VTSCharterTierReviewCalc.takeoffMassKgCharterTierReviewLounge((double) units * 3.34 + 7.3, (double) units * 3.08 + 9.7, (double) units * 3.31 + 15.9, (double) units * 1.41 + 23.3);
        score += (long) takeoffMassKgCharterTierReviewLoungeRes;
        long screenCharterTierReviewPushbackMaskRes = VTSCharterTierReviewValidator.screenCharterTierReviewPushbackMask(2890L, 428L);
        score += screenCharterTierReviewPushbackMaskRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterTierReviewTurnRes = VTSCharterTierReviewJob.longestStreakCharterTierReviewTurn(new ArrayList<>(List.of(85L, 46L, 56L, 75L, 73L)), 2960L);
        score += longestStreakCharterTierReviewTurnRes;
        double tripFuelKgCharterTierReviewTurnRes = VTSCharterTierReviewCalc.tripFuelKgCharterTierReviewTurn((double) units * 1.92 + 25.5, (double) units * 0.54 + 16.4, (double) units * 2.73 + 20.5, (double) units * 2.04 + 5.2);
        score += (long) tripFuelKgCharterTierReviewTurnRes;
        long inspectCharterTierReviewRadarErrorsRes = VTSCharterTierReviewValidator.inspectCharterTierReviewRadarErrors(378L, 1261L);
        score += inspectCharterTierReviewRadarErrorsRes;
        long sampledSumCharterTierReviewDispatchRes = VTSCharterTierReviewJob.sampledSumCharterTierReviewDispatch(new ArrayList<>(List.of(units * 8L + 18L, units * 3L + 7L, units * 8L + 6L, units * 1L + 40L)));
        score += sampledSumCharterTierReviewDispatchRes;
        long batchCountCharterTierReviewKioskRes = VTSCharterTierReviewJob.batchCountCharterTierReviewKiosk(new ArrayList<>(List.of(62L, 86L, 49L, 9L, 40L)), 1641L);
        score += batchCountCharterTierReviewKioskRes;
        long smoothCharterTierReviewDemandRes = VTSCharterTierReview.smoothCharterTierReviewDemand(new ArrayList<>(List.of(22L, 37L, 40L, 2L)));
        score += smoothCharterTierReviewDemandRes;
        String rateCharterTierReviewDispatchMemberRes = VTSCharterTierReviewPolicy.rateCharterTierReviewDispatchMember(746L, 2267L, false);
        notes = notes + ("," + rateCharterTierReviewDispatchMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterTierReviewGateRes = VTSCharterTierReviewJob.batchCountCharterTierReviewGate(new ArrayList<>(List.of(83L, 51L, 11L, 9L, 58L)), 881L);
        score += batchCountCharterTierReviewGateRes;
        long scoreCharterTierReviewRes = VTSCharterTierReview.scoreCharterTierReview(units * 9L + 1L, units * 1L + 15L, units * 9L + 35L, (units % 2L) == 0L);
        score += scoreCharterTierReviewRes;
        long envelopeSumCharterTierReviewDispatchRes = VTSCharterTierReviewAdapter.envelopeSumCharterTierReviewDispatch(new ArrayList<>(List.of(units * 2L + 19L, units * 2L + 14L, units * 4L + 15L, units * 3L + 17L)));
        score += envelopeSumCharterTierReviewDispatchRes;
        List<Long> apportionCharterTierReviewLinesRes = VTSCharterTierReview.apportionCharterTierReviewLines(1249L, new ArrayList<>(List.of(29L, 55L, 73L, 90L)));
        score += apportionCharterTierReviewLinesRes.size();
        String respondCharterTierReviewGateStrictRes = VTSCharterTierReviewHandler.respondCharterTierReviewGateStrict("block", 2526L, 46L);
        notes = notes + ("/" + respondCharterTierReviewGateStrictRes);
        long sampledSumCharterTierReviewKioskRes = VTSCharterTierReviewJob.sampledSumCharterTierReviewKiosk(new ArrayList<>(List.of(units * 2L + 25L, units * 2L + 33L, units * 2L + 20L)));
        score += sampledSumCharterTierReviewKioskRes;
        String routeCharterTierReviewMileageScoreRes = VTSCharterTierReviewPolicy.routeCharterTierReviewMileageScore(units * 1L + 15L, units * 8L + 25L, units * 2L + 26L);
        notes = notes + ("," + routeCharterTierReviewMileageScoreRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCharterTierReviewRes = VTSCharterTierReview.rankCharterTierReview(units * 9L + 8L, units * 1L + 38L, units * 6L + 15L, (units % 2L) == 0L);
        score += rankCharterTierReviewRes;
        double reserveFuelKgCharterTierReviewLoadRes = VTSCharterTierReviewCalc.reserveFuelKgCharterTierReviewLoad((double) units * 3.66 + 11.2, (double) units * 3.93 + 10.4, (double) units * 1.0 + 6.1);
        score += (long) reserveFuelKgCharterTierReviewLoadRes;
        long prorateCharterTierReviewDaysRes = VTSCharterTierReview.prorateCharterTierReviewDays(units * 2L + 24L, units * 4L + 37L, units * 3L + 33L);
        score += prorateCharterTierReviewDaysRes;
        String handleCharterTierReviewSlotRes = VTSCharterTierReviewHandler.handleCharterTierReviewSlot("slot", units * 8L + 30L);
        notes = notes + ("|" + handleCharterTierReviewSlotRes);
        String trailCharterTierReviewStandRes = VTSCharterTierReviewAuditHook.trailCharterTierReviewStand(caseId + "-d", caseId + "-d", units * 4L + 3L, units * 2L + 35L);
        notes = notes + (";" + trailCharterTierReviewStandRes);
        long reconcileCharterTierReviewRes = VTSCharterTierReview.reconcileCharterTierReview(new ArrayList<>(List.of(25L, 90L, 51L, 29L)), new ArrayList<>(List.of(34L, 54L, 57L)), 522L);
        score += reconcileCharterTierReviewRes;
        long nextOpenDayCharterTierReviewUpliftRes = VTSCharterTierReviewSchedule.nextOpenDayCharterTierReviewUplift(2968L, new ArrayList<>(List.of(72L, 1L, 2L, 88L, 76L)));
        score += nextOpenDayCharterTierReviewUpliftRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterTierReviewSectorRes = VTSCharterTierReviewSchedule.nextRunCharterTierReviewSector(units * 4L + 17L);
        score += nextRunCharterTierReviewSectorRes;
        double turnBufferMinCharterTierReviewCargoRes = VTSCharterTierReviewCalc.turnBufferMinCharterTierReviewCargo((double) units * 1.4 + 3.9, (double) units * 1.23 + 12.7, (double) units * 2.74 + 27.3, (double) units * 3.72 + 24.3);
        score += (long) turnBufferMinCharterTierReviewCargoRes;
        boolean canProcessCharterTierReviewRes = VTSCharterTierReview.canProcessCharterTierReview(units * 8L + 30L, units * 2L + 38L, units * 5L + 5L);
        if (canProcessCharterTierReviewRes) score += 7L;
        double reserveFuelKgCharterTierReviewBeltRes = VTSCharterTierReviewCalc.reserveFuelKgCharterTierReviewBelt((double) units * 3.35 + 14.4, (double) units * 1.61 + 17.3, (double) units * 1.09 + 2.3);
        score += (long) reserveFuelKgCharterTierReviewBeltRes;
        String exportCharterTierReviewUpliftRes = VTSCharterTierReviewMapper.exportCharterTierReviewUplift(units * 7L + 34L, units * 1L + 34L);
        notes = notes + ("," + exportCharterTierReviewUpliftRes);
        String gradeCharterTierReviewManifestScoreRes = VTSCharterTierReviewPolicy.gradeCharterTierReviewManifestScore(units * 6L + 21L, units * 2L + 1L, units * 5L + 4L);
        notes = notes + ("," + gradeCharterTierReviewManifestScoreRes);
        long apportionCharterTierReviewRes = VTSCharterTierReview.apportionCharterTierReview(89L, 1165L, 1449L);
        score += apportionCharterTierReviewRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterTierReviewUpliftLadderRes = VTSCharterTierReviewPolicy.routeCharterTierReviewUpliftLadder(units * 4L + 8L, units * 8L + 6L);
        notes = notes + ("," + routeCharterTierReviewUpliftLadderRes);
        long missedRunsCharterTierReviewManifestRes = VTSCharterTierReviewSchedule.missedRunsCharterTierReviewManifest(units * 3L + 19L, units * 4L + 16L);
        score += missedRunsCharterTierReviewManifestRes;
        long batchCountCharterTierReviewHoldRes = VTSCharterTierReviewJob.batchCountCharterTierReviewHold(new ArrayList<>(List.of(14L, 4L, 58L)), 1987L);
        score += batchCountCharterTierReviewHoldRes;
        String inspectCharterTierReviewSlottingVerdictRes = VTSCharterTierReviewValidator.inspectCharterTierReviewSlottingVerdict(1440L, 2602L);
        notes = notes + ("," + inspectCharterTierReviewSlottingVerdictRes);
        String negotiateCharterTierReviewRadarRes = VTSCharterTierReviewAdapter.negotiateCharterTierReviewRadar(2922L, "BOARDING");
        notes = notes + ("," + negotiateCharterTierReviewRadarRes);
        String digestCharterTierReviewDispatchRes = VTSCharterTierReviewMapper.digestCharterTierReviewDispatch(units * 4L + 9L, units * 3L + 20L);
        notes = notes + (";" + digestCharterTierReviewDispatchRes);
        double loadFactorPctCharterTierReviewApronRes = VTSCharterTierReviewCalc.loadFactorPctCharterTierReviewApron((double) units * 1.51 + 3.4, (double) units * 0.68 + 19.0);
        score += (long) loadFactorPctCharterTierReviewApronRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterTierReviewSlotRes = VTSCharterTierReviewJob.longestStreakCharterTierReviewSlot(new ArrayList<>(List.of(15L, 16L, 55L, 40L, 46L)), 758L);
        score += longestStreakCharterTierReviewSlotRes;
        String trailCharterTierReviewRes = VTSCharterTierReview.trailCharterTierReview(caseId + "-b", caseId + "-b", units * 8L + 26L, units * 1L + 5L);
        notes = notes + ("/" + trailCharterTierReviewRes);
        long fairShareCharterTierReviewRes = VTSCharterTierReview.fairShareCharterTierReview(1748L, 493L);
        score += fairShareCharterTierReviewRes;
        long interpolateCharterTierReviewRes = VTSCharterTierReview.interpolateCharterTierReview(units * 9L + 7L);
        score += interpolateCharterTierReviewRes;
        long locateCharterTierReviewTwinRes = VTSCharterTierReview.locateCharterTierReviewTwin(new ArrayList<>(List.of(76L, 37L, 90L)), 1047L, 172L);
        score += locateCharterTierReviewTwinRes;
        String negotiateCharterTierReviewRampRes = VTSCharterTierReviewAdapter.negotiateCharterTierReviewRamp(145L, "APRON");
        notes = notes + ("|" + negotiateCharterTierReviewRampRes);
        long handleCharterTierReviewBlockAmountRes = VTSCharterTierReviewHandler.handleCharterTierReviewBlockAmount("belt", 1324L, 210L);
        score += handleCharterTierReviewBlockAmountRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterTierReviewRes = VTSCharterTierReview.flagRepeatCharterTierReview(new ArrayList<>(List.of(27L, 35L, 85L, 61L, 71L)), 1073L, 1156L);
        if (flagRepeatCharterTierReviewRes) score += 6L;
        long validateCharterTierReviewRampErrorsRes = VTSCharterTierReviewValidator.validateCharterTierReviewRampErrors(units * 9L + 27L, units * 8L + 21L);
        score += validateCharterTierReviewRampErrorsRes;
        long ladderCharterTierReviewChargeRes = VTSCharterTierReview.ladderCharterTierReviewCharge(units * 3L + 29L, units * 2L + 34L);
        score += ladderCharterTierReviewChargeRes;
        String exportCharterTierReviewRerouteCabinRes = VTSCharterTierReviewMapper.exportCharterTierReviewRerouteCabin(units * 9L + 36L, units * 1L + 19L);
        notes = notes + ("|" + exportCharterTierReviewRerouteCabinRes);
        long absorbCharterTierReviewCargoWeightRes = VTSCharterTierReviewHandler.absorbCharterTierReviewCargoWeight("assess", units * 1L + 40L, units * 9L + 15L);
        score += absorbCharterTierReviewCargoWeightRes;
        String classifyCharterTierReviewPushbackMemberRes = VTSCharterTierReviewPolicy.classifyCharterTierReviewPushbackMember(units * 7L + 28L, units * 7L + 36L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCharterTierReviewPushbackMemberRes);
        boolean reactCharterTierReviewCabinAcceptsRes = VTSCharterTierReviewHandler.reactCharterTierReviewCabinAccepts("assess", 485L, 1016L);
        if (reactCharterTierReviewCabinAcceptsRes) score += 6L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterTierReviewWithinRes = VTSCharterTierReview.grantCharterTierReviewWithin(units * 6L + 21L, units * 9L + 23L, units * 2L + 11L);
        score += grantCharterTierReviewWithinRes;
        String vetCharterTierReviewCouponNotesRes = VTSCharterTierReviewValidator.vetCharterTierReviewCouponNotes(units * 2L + 33L, units * 7L + 26L);
        notes = notes + ("|" + vetCharterTierReviewCouponNotesRes);
        double ancillaryShareCharterTierReviewRerouteRes = VTSCharterTierReviewCalc.ancillaryShareCharterTierReviewReroute((double) units * 0.55 + 25.7, (double) units * 1.67 + 4.7);
        score += (long) ancillaryShareCharterTierReviewRerouteRes;
        boolean screenCharterTierReviewRadarOkRes = VTSCharterTierReviewValidator.screenCharterTierReviewRadarOk(units * 2L + 19L, units * 4L + 13L);
        if (screenCharterTierReviewRadarOkRes) score += 5L;
        String labelCharterTierReviewTowRes = VTSCharterTierReviewMapper.labelCharterTierReviewTow(units * 8L + 28L, units * 9L + 29L);
        notes = notes + ("|" + labelCharterTierReviewTowRes);
        long missedRunsCharterTierReviewPushbackRes = VTSCharterTierReviewSchedule.missedRunsCharterTierReviewPushback(units * 1L + 9L, units * 4L + 23L);
        score += missedRunsCharterTierReviewPushbackRes;
        List<Long> chunkByLoadCharterTierReviewBagRes = VTSCharterTierReviewJob.chunkByLoadCharterTierReviewBag(new ArrayList<>(List.of(units * 7L + 16L, units * 1L + 26L, units * 2L + 21L, units * 7L + 35L, units * 4L + 6L)), units * 7L + 32L);
        score += chunkByLoadCharterTierReviewBagRes.size();
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterTierReviewManifestRes = VTSCharterTierReviewAdapter.negotiateCharterTierReviewManifest(1423L, "DEFERRED");
        notes = notes + ("|" + negotiateCharterTierReviewManifestRes);
        long parityCharterTierReviewRes = VTSCharterTierReview.parityCharterTierReview(2396L);
        score += parityCharterTierReviewRes;
        long priceCharterTierReviewLoadRatioRes = VTSCharterTierReview.priceCharterTierReviewLoadRatio(units * 5L + 23L);
        score += priceCharterTierReviewLoadRatioRes;
        long decayedCharterTierReviewBalanceRes = VTSCharterTierReview.decayedCharterTierReviewBalance(1198L, 2258L);
        score += decayedCharterTierReviewBalanceRes;
        long delayCharterTierReviewRetryRes = VTSCharterTierReview.delayCharterTierReviewRetry(406L, 388L, 1304L);
        score += delayCharterTierReviewRetryRes;
        String rateCharterTierReviewMealScoreRes = VTSCharterTierReviewPolicy.rateCharterTierReviewMealScore(1317L, 1241L, 193L);
        notes = notes + ("|" + rateCharterTierReviewMealScoreRes);
        String severityCharterTierReviewHoldRes = VTSCharterTierReviewAuditHook.severityCharterTierReviewHold("batch", 280L, 2035L);
        notes = notes + ("|" + severityCharterTierReviewHoldRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterTierReviewTowErrorsRes = VTSCharterTierReviewValidator.inspectCharterTierReviewTowErrors(482L, 2200L);
        score += inspectCharterTierReviewTowErrorsRes;
        List<Long> chunkByLoadCharterTierReviewSlotRes = VTSCharterTierReviewJob.chunkByLoadCharterTierReviewSlot(new ArrayList<>(List.of(57L, 70L, 45L, 72L)), 352L);
        score += chunkByLoadCharterTierReviewSlotRes.size();
        long screenCharterTierReviewBagMaskRes = VTSCharterTierReviewValidator.screenCharterTierReviewBagMask(units * 1L + 17L, units * 6L + 33L);
        score += screenCharterTierReviewBagMaskRes;
        String negotiateCharterTierReviewUpgradeRes = VTSCharterTierReviewAdapter.negotiateCharterTierReviewUpgrade(2784L, "WEATHER");
        notes = notes + ("," + negotiateCharterTierReviewUpgradeRes);
        String windowForCharterTierReviewRes = VTSCharterTierReview.windowForCharterTierReview(units * 8L + 13L, units * 4L + 22L);
        notes = notes + ("/" + windowForCharterTierReviewRes);
        String viewCharterTierReviewFareRes = VTSCharterTierReviewMapper.viewCharterTierReviewFare(units * 1L + 21L, units * 2L + 9L);
        notes = notes + (";" + viewCharterTierReviewFareRes);
        long collapseRepeatsCharterTierReviewWeatherRes = VTSCharterTierReviewJob.collapseRepeatsCharterTierReviewWeather(new ArrayList<>(List.of(units * 2L + 39L, units * 9L + 3L, units * 4L + 33L, units * 3L + 2L)));
        score += collapseRepeatsCharterTierReviewWeatherRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterTierReviewSlotRes = VTSCharterTierReviewHandler.absorbCharterTierReviewSlot("deice", units * 2L + 37L);
        notes = notes + ("|" + absorbCharterTierReviewSlotRes);
        String gradeCharterTierReviewDispatchLadderRes = VTSCharterTierReviewPolicy.gradeCharterTierReviewDispatchLadder(units * 4L + 37L, units * 4L + 36L);
        notes = notes + ("|" + gradeCharterTierReviewDispatchLadderRes);
        long vetCharterTierReviewRampMaskRes = VTSCharterTierReviewValidator.vetCharterTierReviewRampMask(units * 7L + 8L, units * 3L + 6L);
        score += vetCharterTierReviewRampMaskRes;
        double delayCompensationCharterTierReviewConnectRes = VTSCharterTierReviewCalc.delayCompensationCharterTierReviewConnect((double) units * 3.86 + 19.2, (double) units * 3.39 + 27.3, (double) units * 2.91 + 23.3, (double) units * 1.02 + 28.7, (double) units * 3.79 + 12.1);
        score += (long) delayCompensationCharterTierReviewConnectRes;
        String decideCharterTierReviewHoldScoreRes = VTSCharterTierReviewPolicy.decideCharterTierReviewHoldScore(units * 1L + 18L, units * 3L + 32L, units * 7L + 9L);
        notes = notes + ("/" + decideCharterTierReviewHoldScoreRes);
        long luhnCharterTierReviewReferenceRes = VTSCharterTierReview.luhnCharterTierReviewReference(units * 3L + 33L);
        score += luhnCharterTierReviewReferenceRes;
        String gradeCharterTierReviewTaxiTreeRes = VTSCharterTierReviewPolicy.gradeCharterTierReviewTaxiTree(units * 6L + 7L, units * 9L + 33L, units * 4L + 29L);
        notes = notes + ("|" + gradeCharterTierReviewTaxiTreeRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketCharterTierReviewRes = VTSCharterTierReview.bucketCharterTierReview(units * 9L + 5L, units * 3L + 36L);
        score += bucketCharterTierReviewRes;
        String negotiateCharterTierReviewBeltRes = VTSCharterTierReviewAdapter.negotiateCharterTierReviewBelt(940L, "PUSHBACK");
        notes = notes + ("|" + negotiateCharterTierReviewBeltRes);
        long trimmedAverageCharterTierReviewRes = VTSCharterTierReview.trimmedAverageCharterTierReview(new ArrayList<>(List.of(34L, 73L, 61L)), new ArrayList<>(List.of(73L, 73L, 72L, 74L, 62L)));
        score += trimmedAverageCharterTierReviewRes;
        long nextOpenDayCharterTierReviewApronRes = VTSCharterTierReviewSchedule.nextOpenDayCharterTierReviewApron(2855L, new ArrayList<>(List.of(49L, 41L, 37L, 47L)));
        score += nextOpenDayCharterTierReviewApronRes;
        long bandIndexCharterTierReviewRes = VTSCharterTierReview.bandIndexCharterTierReview(923L, new ArrayList<>(List.of(55L, 19L, 56L)));
        score += bandIndexCharterTierReviewRes;
        boolean validateCharterTierReviewKioskOkRes = VTSCharterTierReviewValidator.validateCharterTierReviewKioskOk(919L, 2814L);
        if (validateCharterTierReviewKioskOkRes) score += 1L;
        long screenCharterTierReviewFuelMaskRes = VTSCharterTierReviewValidator.screenCharterTierReviewFuelMask(57L, 1072L);
        score += screenCharterTierReviewFuelMaskRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterTierReviewGateSectorRes = VTSCharterTierReviewAdapter.wrapCharterTierReviewGateSector("ASSESSED", 2024L);
        notes = notes + ("," + wrapCharterTierReviewGateSectorRes);
        long sampledSumCharterTierReviewRampRes = VTSCharterTierReviewJob.sampledSumCharterTierReviewRamp(new ArrayList<>(List.of(units * 6L + 9L, units * 2L + 36L, units * 3L + 26L, units * 6L + 6L, units * 3L + 18L)));
        score += sampledSumCharterTierReviewRampRes;
        long longestStreakCharterTierReviewCabinRes = VTSCharterTierReviewJob.longestStreakCharterTierReviewCabin(new ArrayList<>(List.of(88L, 52L, 89L)), 299L);
        score += longestStreakCharterTierReviewCabinRes;
        String decideCharterTierReviewPalletLadderRes = VTSCharterTierReviewPolicy.decideCharterTierReviewPalletLadder(units * 9L + 37L, units * 7L + 7L);
        notes = notes + (";" + decideCharterTierReviewPalletLadderRes);
        List<Long> spreadCharterTierReviewRes = VTSCharterTierReview.spreadCharterTierReview(2206L, new ArrayList<>(List.of(44L, 82L, 77L)));
        score += spreadCharterTierReviewRes.size();
        long penaltyCharterTierReviewDelayRes = VTSCharterTierReview.penaltyCharterTierReviewDelay(units * 7L + 19L, units * 8L + 19L);
        score += penaltyCharterTierReviewDelayRes;
        String snapshotCharterTierReviewUpliftRes = VTSCharterTierReviewMapper.snapshotCharterTierReviewUplift(units * 2L + 32L, units * 1L + 20L);
        notes = notes + ("|" + snapshotCharterTierReviewUpliftRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterTierReview review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterTierReviewRerouteRes = VTSCharterTierReviewJob.collapseRepeatsCharterTierReviewReroute(new ArrayList<>(List.of(units * 6L + 23L, units * 7L + 17L, units * 9L + 6L)));
        score += collapseRepeatsCharterTierReviewRerouteRes;
        long countSwitchesCharterTierReviewRes = VTSCharterTierReview.countSwitchesCharterTierReview(new ArrayList<>(List.of(units * 9L + 36L, units * 9L + 8L, units * 4L + 27L, units * 5L + 18L, units * 9L + 38L)));
        score += countSwitchesCharterTierReviewRes;
        boolean isDueCharterTierReviewPushbackRes = VTSCharterTierReviewSchedule.isDueCharterTierReviewPushback(2140L, 2863L, 2011L);
        if (isDueCharterTierReviewPushbackRes) score += 5L;
        String auditCharterTierReviewDispatchRes = VTSCharterTierReviewAuditHook.auditCharterTierReviewDispatch("desk", "desk", 227L, 2801L);
        notes = notes + (";" + auditCharterTierReviewDispatchRes);
        String routeCharterTierReviewHoldRes = VTSCharterTierReviewPolicy.routeCharterTierReviewHold(1830L, 2133L, 556L);
        notes = notes + ("," + routeCharterTierReviewHoldRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterTierReview(String caseId, long units) {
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
