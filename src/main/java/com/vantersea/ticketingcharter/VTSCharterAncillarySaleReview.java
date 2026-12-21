package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterAncillarySale: runs every rule and layer of the entity in steps. */
public final class VTSCharterAncillarySaleReview {
    private VTSCharterAncillarySaleReview() {}

    // CharterAncillarySale review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterAncillarySaleOutlookRes = VTSCharterAncillarySale.trendCharterAncillarySaleOutlook(new ArrayList<>(List.of(43L, 11L, 29L, 49L, 82L)), 408L);
        score += trendCharterAncillarySaleOutlookRes;
        String rateCharterAncillarySaleCabinMemberRes = VTSCharterAncillarySalePolicy.rateCharterAncillarySaleCabinMember(10L, 446L, false);
        notes = notes + ("|" + rateCharterAncillarySaleCabinMemberRes);
        long longestStreakCharterAncillarySaleUpgradeRes = VTSCharterAncillarySaleJob.longestStreakCharterAncillarySaleUpgrade(new ArrayList<>(List.of(9L, 9L, 66L, 30L)), 1518L);
        score += longestStreakCharterAncillarySaleUpgradeRes;
        long routeApprovalCharterAncillarySaleRes = VTSCharterAncillarySale.routeApprovalCharterAncillarySale(614L, 833L);
        score += routeApprovalCharterAncillarySaleRes;
        String encodeCharterAncillarySaleFareRes = VTSCharterAncillarySaleAdapter.encodeCharterAncillarySaleFare(units * 3L + 16L);
        notes = notes + ("|" + encodeCharterAncillarySaleFareRes);
        long batchCountCharterAncillarySaleBlockRes = VTSCharterAncillarySaleJob.batchCountCharterAncillarySaleBlock(new ArrayList<>(List.of(70L, 38L, 2L, 62L)), 2599L);
        score += batchCountCharterAncillarySaleBlockRes;
        String viewCharterAncillarySaleHoldRes = VTSCharterAncillarySaleMapper.viewCharterAncillarySaleHold(units * 4L + 25L, "");
        notes = notes + ("/" + viewCharterAncillarySaleHoldRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterAncillarySaleManifestMaskRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleManifestMask(units * 5L + 37L, units * 9L + 24L);
        score += validateCharterAncillarySaleManifestMaskRes;
        String rateCharterAncillarySaleDispatchMemberRes = VTSCharterAncillarySalePolicy.rateCharterAncillarySaleDispatchMember(units * 7L + 30L, units * 6L + 16L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterAncillarySaleDispatchMemberRes);
        String checkpointCharterAncillarySaleKioskCrewRes = VTSCharterAncillarySaleAuditHook.checkpointCharterAncillarySaleKioskCrew("ops", 2756L);
        notes = notes + ("/" + checkpointCharterAncillarySaleKioskCrewRes);
        boolean handleCharterAncillarySaleUpgradeAcceptsRes = VTSCharterAncillarySaleHandler.handleCharterAncillarySaleUpgradeAccepts("charge", units * 8L + 12L, units * 9L + 37L);
        if (handleCharterAncillarySaleUpgradeAcceptsRes) score += 2L;
        double delayCompensationCharterAncillarySaleTaxiRes = VTSCharterAncillarySaleCalc.delayCompensationCharterAncillarySaleTaxi((double) units * 2.7 + 19.9, (double) units * 3.9 + 29.5, (double) units * 2.39 + 7.4, (double) units * 0.7 + 24.8, (double) units * 3.17 + 6.5);
        score += (long) delayCompensationCharterAncillarySaleTaxiRes;
        long spreadOfCharterAncillarySaleTurnRes = VTSCharterAncillarySaleJob.spreadOfCharterAncillarySaleTurn(new ArrayList<>(List.of(units * 1L + 35L, units * 3L + 30L, units * 5L + 36L)));
        score += spreadOfCharterAncillarySaleTurnRes;
        long validateCharterAncillarySaleTurnMaskRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleTurnMask(2607L, 1126L);
        score += validateCharterAncillarySaleTurnMaskRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterAncillarySaleCargoOkRes = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleCargoOk(2605L, 1527L);
        if (vetCharterAncillarySaleCargoOkRes) score += 3L;
        String decideCharterAncillarySaleMileageTreeRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleMileageTree(1955L, 19L, 1995L);
        notes = notes + ("," + decideCharterAncillarySaleMileageTreeRes);
        String viewCharterAncillarySaleUpliftRes = VTSCharterAncillarySaleMapper.viewCharterAncillarySaleUplift("A1", units * 2L + 36L);
        notes = notes + ("," + viewCharterAncillarySaleUpliftRes);
        String settledStateCharterAncillarySaleRes = VTSCharterAncillarySale.settledStateCharterAncillarySale(new ArrayList<>(List.of(units * 2L + 3L, units * 4L + 37L, units * 6L + 3L, units * 4L + 7L)));
        notes = notes + ("|" + settledStateCharterAncillarySaleRes);
        String checkpointCharterAncillarySaleStandRes = VTSCharterAncillarySaleAuditHook.checkpointCharterAncillarySaleStand("batch", 1660L);
        notes = notes + ("," + checkpointCharterAncillarySaleStandRes);
        double delayCompensationCharterAncillarySaleTowRes = VTSCharterAncillarySaleCalc.delayCompensationCharterAncillarySaleTow((double) units * 2.47 + 16.5, (double) units * 2.5 + 20.5, (double) units * 0.81 + 26.0, (double) units * 0.78 + 10.0, (double) units * 2.6 + 22.2);
        score += (long) delayCompensationCharterAncillarySaleTowRes;
        String inspectCharterAncillarySaleDeiceVerdictRes = VTSCharterAncillarySaleValidator.inspectCharterAncillarySaleDeiceVerdict(units * 7L + 4L, units * 7L + 38L);
        notes = notes + ("|" + inspectCharterAncillarySaleDeiceVerdictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterAncillarySaleKioskRes = VTSCharterAncillarySalePolicy.judgeCharterAncillarySaleKiosk(2456L, 237L, 2459L);
        notes = notes + ("/" + judgeCharterAncillarySaleKioskRes);
        long nextRunCharterAncillarySaleLoungeRes = VTSCharterAncillarySaleSchedule.nextRunCharterAncillarySaleLounge(1254L);
        score += nextRunCharterAncillarySaleLoungeRes;
        long validateCharterAncillarySaleSlottingMaskRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleSlottingMask(units * 8L + 17L, units * 5L + 10L);
        score += validateCharterAncillarySaleSlottingMaskRes;
        long unmatchedCharterAncillarySaleRes = VTSCharterAncillarySale.unmatchedCharterAncillarySale(new ArrayList<>(List.of(units * 9L + 26L, units * 2L + 16L, units * 2L + 6L, units * 2L + 28L)), new ArrayList<>(List.of(units * 7L + 7L, units * 4L + 30L, units * 4L + 3L)), units * 5L + 6L);
        score += unmatchedCharterAncillarySaleRes;
        String handleCharterAncillarySaleRampRes = VTSCharterAncillarySaleHandler.handleCharterAncillarySaleRamp("remove", 1048L);
        notes = notes + (";" + handleCharterAncillarySaleRampRes);
        String stampCharterAncillarySaleRes = VTSCharterAncillarySale.stampCharterAncillarySale(caseId + "-b", caseId + "-b", units * 1L + 28L, units * 5L + 12L);
        notes = notes + ("/" + stampCharterAncillarySaleRes);
        long splitCharterAncillarySaleCreditRes = VTSCharterAncillarySale.splitCharterAncillarySaleCredit(387L, 2694L, 602L);
        score += splitCharterAncillarySaleCreditRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterAncillarySaleCargoRes = VTSCharterAncillarySaleMapper.exportCharterAncillarySaleCargo(units * 1L + 26L, "A1");
        notes = notes + ("," + exportCharterAncillarySaleCargoRes);
        String gradeCharterAncillarySaleApronScoreRes = VTSCharterAncillarySalePolicy.gradeCharterAncillarySaleApronScore(units * 8L + 12L, units * 7L + 32L, units * 7L + 2L);
        notes = notes + ("," + gradeCharterAncillarySaleApronScoreRes);
        String wrapCharterAncillarySaleFareRes = VTSCharterAncillarySaleAdapter.wrapCharterAncillarySaleFare("??", units * 6L + 12L);
        notes = notes + ("/" + wrapCharterAncillarySaleFareRes);
        List<Long> tallyBandsCharterAncillarySaleBlockRes = VTSCharterAncillarySaleJob.tallyBandsCharterAncillarySaleBlock(new ArrayList<>(List.of(units * 1L + 3L, units * 9L + 6L, units * 4L + 12L)));
        score += tallyBandsCharterAncillarySaleBlockRes.size();
        String gradeCharterAncillarySaleTurnRes = VTSCharterAncillarySalePolicy.gradeCharterAncillarySaleTurn(1485L, 868L, 2029L);
        notes = notes + ("," + gradeCharterAncillarySaleTurnRes);
        long checkCharterAncillarySaleTailMaskRes = VTSCharterAncillarySaleValidator.checkCharterAncillarySaleTailMask(1664L, 2502L);
        score += checkCharterAncillarySaleTailMaskRes;
        String decideCharterAncillarySaleHoldRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleHold(2787L, 1441L, 2620L);
        notes = notes + ("," + decideCharterAncillarySaleHoldRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteCharterAncillarySaleRerouteRateRes = VTSCharterAncillarySale.quoteCharterAncillarySaleRerouteRate(units * 6L + 31L);
        score += quoteCharterAncillarySaleRerouteRateRes;
        long nextOpenDayCharterAncillarySalePushbackRes = VTSCharterAncillarySaleSchedule.nextOpenDayCharterAncillarySalePushback(911L, new ArrayList<>(List.of(14L, 63L, 65L, 54L, 29L)));
        score += nextOpenDayCharterAncillarySalePushbackRes;
        long nextOpenDayCharterAncillarySaleSectorRes = VTSCharterAncillarySaleSchedule.nextOpenDayCharterAncillarySaleSector(units * 5L + 7L, new ArrayList<>(List.of(units * 1L + 23L, units * 8L + 19L, units * 8L + 1L, units * 3L + 10L, units * 4L + 26L)));
        score += nextOpenDayCharterAncillarySaleSectorRes;
        String wrapCharterAncillarySaleHangarFareRes = VTSCharterAncillarySaleAdapter.wrapCharterAncillarySaleHangarFare("SLOT", units * 6L + 15L);
        notes = notes + ("|" + wrapCharterAncillarySaleHangarFareRes);
        String auditCharterAncillarySalePalletRes = VTSCharterAncillarySaleAuditHook.auditCharterAncillarySalePallet("ops", "batch", 253L, 758L);
        notes = notes + ("|" + auditCharterAncillarySalePalletRes);
        double ancillaryShareCharterAncillarySalePalletRes = VTSCharterAncillarySaleCalc.ancillaryShareCharterAncillarySalePallet((double) units * 0.54 + 21.8, (double) units * 2.19 + 9.8);
        score += (long) ancillaryShareCharterAncillarySalePalletRes;
        List<Long> chunkByLoadCharterAncillarySaleBeltRes = VTSCharterAncillarySaleJob.chunkByLoadCharterAncillarySaleBelt(new ArrayList<>(List.of(64L, 81L, 81L)), 445L);
        score += chunkByLoadCharterAncillarySaleBeltRes.size();
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCharterAncillarySaleRes = VTSCharterAncillarySale.steadyBandCharterAncillarySale(units * 3L + 1L, units * 4L + 30L);
        score += steadyBandCharterAncillarySaleRes;
        String calendarCharterAncillarySaleRes = VTSCharterAncillarySale.calendarCharterAncillarySale(units * 7L + 3L, units * 4L + 32L);
        notes = notes + ("," + calendarCharterAncillarySaleRes);
        String decideCharterAncillarySaleMealMemberRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleMealMember(2602L, 2660L, false);
        notes = notes + ("/" + decideCharterAncillarySaleMealMemberRes);
        String gradeCharterAncillarySaleRadarLadderRes = VTSCharterAncillarySalePolicy.gradeCharterAncillarySaleRadarLadder(1359L, 1150L);
        notes = notes + (";" + gradeCharterAncillarySaleRadarLadderRes);
        long envelopeSumCharterAncillarySaleDispatchRes = VTSCharterAncillarySaleAdapter.envelopeSumCharterAncillarySaleDispatch(new ArrayList<>(List.of(units * 6L + 7L, units * 1L + 23L, units * 8L + 26L)));
        score += envelopeSumCharterAncillarySaleDispatchRes;
        String judgeCharterAncillarySaleHoldScoreRes = VTSCharterAncillarySalePolicy.judgeCharterAncillarySaleHoldScore(units * 3L + 1L, units * 3L + 30L, units * 9L + 22L);
        notes = notes + ("," + judgeCharterAncillarySaleHoldScoreRes);
        String trailCharterAncillarySaleFareRes = VTSCharterAncillarySaleAuditHook.trailCharterAncillarySaleFare(caseId + "-b", caseId + "-d", units * 8L + 11L, units * 5L + 21L);
        notes = notes + ("|" + trailCharterAncillarySaleFareRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterAncillarySaleConnectRes = VTSCharterAncillarySaleMapper.digestCharterAncillarySaleConnect("A1", units * 9L + 27L);
        notes = notes + ("|" + digestCharterAncillarySaleConnectRes);
        String decideCharterAncillarySaleKioskRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleKiosk(units * 6L + 27L, units * 1L + 18L, units * 5L + 23L);
        notes = notes + ("," + decideCharterAncillarySaleKioskRes);
        double deiceFluidLitresCharterAncillarySaleStandRes = VTSCharterAncillarySaleCalc.deiceFluidLitresCharterAncillarySaleStand((double) units * 1.12 + 28.8, (double) units * 2.79 + 22.9, (double) units * 3.19 + 20.9);
        score += (long) deiceFluidLitresCharterAncillarySaleStandRes;
        String reactCharterAncillarySaleRerouteRes = VTSCharterAncillarySaleHandler.reactCharterAncillarySaleReroute("deice", 1137L);
        notes = notes + ("/" + reactCharterAncillarySaleRerouteRes);
        String wrapCharterAncillarySaleCrewRes = VTSCharterAncillarySaleAdapter.wrapCharterAncillarySaleCrew("RAMP", 2060L);
        notes = notes + ("|" + wrapCharterAncillarySaleCrewRes);
        List<Long> spreadCharterAncillarySaleRes = VTSCharterAncillarySale.spreadCharterAncillarySale(2224L, new ArrayList<>(List.of(46L, 11L, 85L, 37L)));
        score += spreadCharterAncillarySaleRes.size();
        boolean isDueCharterAncillarySaleGalleyRes = VTSCharterAncillarySaleSchedule.isDueCharterAncillarySaleGalley(units * 2L + 3L, units * 5L + 19L, units * 8L + 32L);
        if (isDueCharterAncillarySaleGalleyRes) score += 5L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterAncillarySaleDispatchWeightRes = VTSCharterAncillarySaleHandler.absorbCharterAncillarySaleDispatchWeight("kiosk", 1809L, 1572L);
        score += absorbCharterAncillarySaleDispatchWeightRes;
        long pointsLoadingCharterAncillarySaleRes = VTSCharterAncillarySale.pointsLoadingCharterAncillarySale(336L, 2921L);
        score += pointsLoadingCharterAncillarySaleRes;
        long delayCharterAncillarySaleRetryRes = VTSCharterAncillarySale.delayCharterAncillarySaleRetry(102L, 379L, 2812L);
        score += delayCharterAncillarySaleRetryRes;
        String exportCharterAncillarySaleUpliftRes = VTSCharterAncillarySaleMapper.exportCharterAncillarySaleUplift("A1", units * 6L + 12L);
        notes = notes + ("/" + exportCharterAncillarySaleUpliftRes);
        double tripFuelKgCharterAncillarySaleFuelTowRes = VTSCharterAncillarySaleCalc.tripFuelKgCharterAncillarySaleFuelTow((double) units * 1.83 + 12.6, (double) units * 3.11 + 11.5, (double) units * 3.61 + 29.4, (double) units * 1.94 + 9.1);
        score += (long) tripFuelKgCharterAncillarySaleFuelTowRes;
        String validateCharterAncillarySaleFareVerdictRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleFareVerdict(2956L, 346L);
        notes = notes + ("|" + validateCharterAncillarySaleFareVerdictRes);
        long reconcileCharterAncillarySaleRes = VTSCharterAncillarySale.reconcileCharterAncillarySale(new ArrayList<>(List.of(units * 1L + 28L, units * 6L + 34L, units * 7L + 38L)), new ArrayList<>(List.of(units * 4L + 20L, units * 7L + 9L, units * 2L + 29L, units * 8L + 8L)), units * 2L + 9L);
        score += reconcileCharterAncillarySaleRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterAncillarySaleBoardingRes = VTSCharterAncillarySaleSchedule.windowNowCharterAncillarySaleBoarding(48L, 750L);
        notes = notes + ("/" + windowNowCharterAncillarySaleBoardingRes);
        long reactCharterAncillarySaleHangarAmountRes = VTSCharterAncillarySaleHandler.reactCharterAncillarySaleHangarAmount("fulfil", units * 5L + 4L, units * 6L + 26L);
        score += reactCharterAncillarySaleHangarAmountRes;
        long checkCharterAncillarySaleLoadMaskRes = VTSCharterAncillarySaleValidator.checkCharterAncillarySaleLoadMask(units * 6L + 4L, units * 3L + 13L);
        score += checkCharterAncillarySaleLoadMaskRes;
        String labelCharterAncillarySaleSlotRes = VTSCharterAncillarySaleMapper.labelCharterAncillarySaleSlot(units * 6L + 6L, "");
        notes = notes + ("," + labelCharterAncillarySaleSlotRes);
        long envelopeSumCharterAncillarySaleRerouteRes = VTSCharterAncillarySaleAdapter.envelopeSumCharterAncillarySaleReroute(new ArrayList<>(List.of(units * 4L + 39L, units * 4L + 27L, units * 2L + 23L, units * 6L + 38L, units * 7L + 13L)));
        score += envelopeSumCharterAncillarySaleRerouteRes;
        String exportCharterAncillarySaleFareRes = VTSCharterAncillarySaleMapper.exportCharterAncillarySaleFare("B2", units * 4L + 16L);
        notes = notes + ("," + exportCharterAncillarySaleFareRes);
        String windowNowCharterAncillarySaleRampRes = VTSCharterAncillarySaleSchedule.windowNowCharterAncillarySaleRamp(856L, 2991L);
        notes = notes + (";" + windowNowCharterAncillarySaleRampRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterAncillarySaleMileageRes = VTSCharterAncillarySaleSchedule.nextOpenDayCharterAncillarySaleMileage(units * 7L + 38L, new ArrayList<>(List.of(units * 8L + 33L, units * 9L + 26L, units * 3L + 13L, units * 1L + 39L, units * 7L + 19L)));
        score += nextOpenDayCharterAncillarySaleMileageRes;
        boolean enforceCharterAncillarySaleLimitRes = VTSCharterAncillarySale.enforceCharterAncillarySaleLimit(13.4, 105.7, 90.4);
        if (enforceCharterAncillarySaleLimitRes) score += 3L;
        double tripFuelKgCharterAncillarySaleFuelRes = VTSCharterAncillarySaleCalc.tripFuelKgCharterAncillarySaleFuel((double) units * 2.71 + 3.4, (double) units * 2.25 + 2.9, (double) units * 1.13 + 2.8, (double) units * 2.61 + 29.3);
        score += (long) tripFuelKgCharterAncillarySaleFuelRes;
        boolean vetCharterAncillarySaleUpgradeOkRes = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleUpgradeOk(units * 6L + 17L, units * 4L + 26L);
        if (vetCharterAncillarySaleUpgradeOkRes) score += 2L;
        double loadFactorPctCharterAncillarySaleTaxiRes = VTSCharterAncillarySaleCalc.loadFactorPctCharterAncillarySaleTaxi((double) units * 2.31 + 10.6, (double) units * 1.12 + 15.9);
        score += (long) loadFactorPctCharterAncillarySaleTaxiRes;
        long accrueLateCharterAncillarySaleRes = VTSCharterAncillarySale.accrueLateCharterAncillarySale(units * 1L + 19L, units * 9L + 39L);
        score += accrueLateCharterAncillarySaleRes;
        long averageCharterAncillarySaleWeightedRes = VTSCharterAncillarySale.averageCharterAncillarySaleWeighted(new ArrayList<>(List.of(79L, 81L, 71L)), new ArrayList<>(List.of(55L, 36L, 40L)));
        score += averageCharterAncillarySaleWeightedRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterAncillarySaleTailRes = VTSCharterAncillarySaleJob.chunkByLoadCharterAncillarySaleTail(new ArrayList<>(List.of(87L, 78L, 54L, 28L, 61L)), 550L);
        score += chunkByLoadCharterAncillarySaleTailRes.size();
        long freeUnitCharterAncillarySaleRes = VTSCharterAncillarySale.freeUnitCharterAncillarySale(units * 6L + 29L, units * 1L + 3L);
        score += freeUnitCharterAncillarySaleRes;
        double tripFuelKgCharterAncillarySaleKioskRes = VTSCharterAncillarySaleCalc.tripFuelKgCharterAncillarySaleKiosk((double) units * 1.54 + 17.9, (double) units * 0.53 + 4.7, (double) units * 1.8 + 22.3, (double) units * 3.37 + 13.2);
        score += (long) tripFuelKgCharterAncillarySaleKioskRes;
        long envelopeSumCharterAncillarySaleRerouteDeiceRes = VTSCharterAncillarySaleAdapter.envelopeSumCharterAncillarySaleRerouteDeice(new ArrayList<>(List.of(units * 9L + 20L, units * 8L + 21L, units * 2L + 28L)));
        score += envelopeSumCharterAncillarySaleRerouteDeiceRes;
        String windowNowCharterAncillarySaleTowRes = VTSCharterAncillarySaleSchedule.windowNowCharterAncillarySaleTow(units * 6L + 14L, units * 5L + 32L);
        notes = notes + ("/" + windowNowCharterAncillarySaleTowRes);
        boolean receiveCharterAncillarySaleFareAcceptsRes = VTSCharterAncillarySaleHandler.receiveCharterAncillarySaleFareAccepts("charge", 1948L, 2769L);
        if (receiveCharterAncillarySaleFareAcceptsRes) score += 2L;
        boolean reactCharterAncillarySaleManifestAcceptsRes = VTSCharterAncillarySaleHandler.reactCharterAncillarySaleManifestAccepts("charge", 2339L, 1004L);
        if (reactCharterAncillarySaleManifestAcceptsRes) score += 9L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterAncillarySaleRes = VTSCharterAncillarySale.auditCharterAncillarySale("ops", "batch", 1167L, 1600L);
        notes = notes + ("," + auditCharterAncillarySaleRes);
        double tripFuelKgCharterAncillarySaleApronRes = VTSCharterAncillarySaleCalc.tripFuelKgCharterAncillarySaleApron((double) units * 2.23 + 26.7, (double) units * 1.15 + 7.9, (double) units * 2.4 + 9.3, (double) units * 1.46 + 22.2);
        score += (long) tripFuelKgCharterAncillarySaleApronRes;
        long inspectCharterAncillarySaleStandErrorsRes = VTSCharterAncillarySaleValidator.inspectCharterAncillarySaleStandErrors(480L, 139L);
        score += inspectCharterAncillarySaleStandErrorsRes;
        double bagExcessFeeCharterAncillarySaleBlockRes = VTSCharterAncillarySaleCalc.bagExcessFeeCharterAncillarySaleBlock((double) units * 3.84 + 29.3, (double) units * 0.91 + 9.0, (double) units * 3.71 + 6.0, (double) units * 3.31 + 7.0);
        score += (long) bagExcessFeeCharterAncillarySaleBlockRes;
        long vetCharterAncillarySaleCrewMaskRes = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleCrewMask(2246L, 2095L);
        score += vetCharterAncillarySaleCrewMaskRes;
        long sampledSumCharterAncillarySaleGalleyRes = VTSCharterAncillarySaleJob.sampledSumCharterAncillarySaleGalley(new ArrayList<>(List.of(31L, 37L, 52L, 7L, 88L)));
        score += sampledSumCharterAncillarySaleGalleyRes;
        long checkDigitCharterAncillarySaleRes = VTSCharterAncillarySale.checkDigitCharterAncillarySale(units * 7L + 11L);
        score += checkDigitCharterAncillarySaleRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterAncillarySaleMealRes = VTSCharterAncillarySaleAdapter.negotiateCharterAncillarySaleMeal(936L, "MEAL");
        notes = notes + ("|" + negotiateCharterAncillarySaleMealRes);
        long carryOverCharterAncillarySaleRes = VTSCharterAncillarySale.carryOverCharterAncillarySale(1483L, 2815L, 43L);
        score += carryOverCharterAncillarySaleRes;
        String windowNowCharterAncillarySaleFareRes = VTSCharterAncillarySaleSchedule.windowNowCharterAncillarySaleFare(306L, 1934L);
        notes = notes + ("," + windowNowCharterAncillarySaleFareRes);
        long collapseRepeatsCharterAncillarySaleLoadRes = VTSCharterAncillarySaleJob.collapseRepeatsCharterAncillarySaleLoad(new ArrayList<>(List.of(units * 3L + 27L, units * 3L + 24L, units * 2L + 18L)));
        score += collapseRepeatsCharterAncillarySaleLoadRes;
        long locateCharterAncillarySaleTwinRes = VTSCharterAncillarySale.locateCharterAncillarySaleTwin(new ArrayList<>(List.of(46L, 26L, 35L, 73L)), 1703L, 188L);
        score += locateCharterAncillarySaleTwinRes;
        List<Long> chunkByLoadCharterAncillarySaleFareRes = VTSCharterAncillarySaleJob.chunkByLoadCharterAncillarySaleFare(new ArrayList<>(List.of(units * 5L + 25L, units * 6L + 27L, units * 4L + 17L, units * 5L + 29L, units * 9L + 9L)), units * 6L + 21L);
        score += chunkByLoadCharterAncillarySaleFareRes.size();
        String summaryCharterAncillarySaleDispatchRes = VTSCharterAncillarySaleMapper.summaryCharterAncillarySaleDispatch("A1", units * 1L + 12L);
        notes = notes + (";" + summaryCharterAncillarySaleDispatchRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterAncillarySalePriorityRes = VTSCharterAncillarySale.weighCharterAncillarySalePriority(905L, 849L, 1108L, false);
        score += weighCharterAncillarySalePriorityRes;
        String labelCharterAncillarySaleRampRes = VTSCharterAncillarySaleMapper.labelCharterAncillarySaleRamp(units * 8L + 12L, "B2");
        notes = notes + ("|" + labelCharterAncillarySaleRampRes);
        String negotiateCharterAncillarySalePushbackRes = VTSCharterAncillarySaleAdapter.negotiateCharterAncillarySalePushback(1503L, "UPGRADE");
        notes = notes + ("|" + negotiateCharterAncillarySalePushbackRes);
        String inspectCharterAncillarySaleCargoNotesRes = VTSCharterAncillarySaleValidator.inspectCharterAncillarySaleCargoNotes(2841L, 1480L);
        notes = notes + ("|" + inspectCharterAncillarySaleCargoNotesRes);
        long reactCharterAncillarySaleGalleyAmountRes = VTSCharterAncillarySaleHandler.reactCharterAncillarySaleGalleyAmount("charge", units * 2L + 2L, units * 2L + 33L);
        score += reactCharterAncillarySaleGalleyAmountRes;
        String wrapCharterAncillarySaleLoadRes = VTSCharterAncillarySaleAdapter.wrapCharterAncillarySaleLoad("??", 1487L);
        notes = notes + (";" + wrapCharterAncillarySaleLoadRes);
        long decodeCharterAncillarySaleGateRes = VTSCharterAncillarySaleAdapter.decodeCharterAncillarySaleGate("HOLD");
        score += decodeCharterAncillarySaleGateRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterAncillarySaleBagRes = VTSCharterAncillarySaleJob.runningBalanceCharterAncillarySaleBag(new ArrayList<>(List.of(38L, 40L, 45L, 57L)), 420L);
        score += runningBalanceCharterAncillarySaleBagRes;
        long decodeCharterAncillarySaleGateBlockRes = VTSCharterAncillarySaleAdapter.decodeCharterAncillarySaleGateBlock("PAX");
        score += decodeCharterAncillarySaleGateBlockRes;
        double delayCompensationCharterAncillarySaleCrewRes = VTSCharterAncillarySaleCalc.delayCompensationCharterAncillarySaleCrew((double) units * 2.85 + 3.5, (double) units * 2.25 + 22.3, (double) units * 3.39 + 25.5, (double) units * 3.2 + 22.8, (double) units * 1.5 + 22.3);
        score += (long) delayCompensationCharterAncillarySaleCrewRes;
        String decideCharterAncillarySaleDeiceTreeRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleDeiceTree(2648L, 74L, 1846L);
        notes = notes + ("," + decideCharterAncillarySaleDeiceTreeRes);
        long envelopeSumCharterAncillarySalePalletRes = VTSCharterAncillarySaleAdapter.envelopeSumCharterAncillarySalePallet(new ArrayList<>(List.of(units * 6L + 4L, units * 1L + 2L, units * 4L + 40L, units * 1L + 18L, units * 6L + 25L)));
        score += envelopeSumCharterAncillarySalePalletRes;
        String classifyCharterAncillarySaleApronRes = VTSCharterAncillarySalePolicy.classifyCharterAncillarySaleApron(1403L, 1372L, 249L);
        notes = notes + ("|" + classifyCharterAncillarySaleApronRes);
        long windowCharterAncillarySaleMeanRes = VTSCharterAncillarySale.windowCharterAncillarySaleMean(new ArrayList<>(List.of(19L, 21L, 10L, 25L, 68L)), 1153L);
        score += windowCharterAncillarySaleMeanRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterAncillarySaleRes = VTSCharterAncillarySale.flagRepeatCharterAncillarySale(new ArrayList<>(List.of(units * 4L + 17L, units * 7L + 20L, units * 9L + 18L, units * 3L + 3L, units * 7L + 6L)), units * 1L + 34L, units * 6L + 38L);
        if (flagRepeatCharterAncillarySaleRes) score += 8L;
        long longestStreakCharterAncillarySaleTailRes = VTSCharterAncillarySaleJob.longestStreakCharterAncillarySaleTail(new ArrayList<>(List.of(77L, 76L, 73L, 66L)), 422L);
        score += longestStreakCharterAncillarySaleTailRes;
        long nextOpenDayCharterAncillarySaleCouponRes = VTSCharterAncillarySaleSchedule.nextOpenDayCharterAncillarySaleCoupon(2822L, new ArrayList<>(List.of(79L, 50L, 84L, 89L, 35L)));
        score += nextOpenDayCharterAncillarySaleCouponRes;
        long validateCharterAncillarySaleHoldErrorsRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleHoldErrors(1177L, 1024L);
        score += validateCharterAncillarySaleHoldErrorsRes;
        long respondCharterAncillarySaleHangarWeightRes = VTSCharterAncillarySaleHandler.respondCharterAncillarySaleHangarWeight("remove", units * 2L + 10L, units * 9L + 27L);
        score += respondCharterAncillarySaleHangarWeightRes;
        long excessCharterAncillarySaleMealRes = VTSCharterAncillarySaleJob.excessCharterAncillarySaleMeal(new ArrayList<>(List.of(71L, 40L, 10L)), 1988L);
        score += excessCharterAncillarySaleMealRes;
        double takeoffMassKgCharterAncillarySaleCrewRes = VTSCharterAncillarySaleCalc.takeoffMassKgCharterAncillarySaleCrew((double) units * 0.65 + 29.1, (double) units * 2.03 + 20.9, (double) units * 1.46 + 22.7, (double) units * 2.71 + 2.8);
        score += (long) takeoffMassKgCharterAncillarySaleCrewRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterAncillarySaleRerouteMaskRes = VTSCharterAncillarySaleValidator.validateCharterAncillarySaleRerouteMask(units * 2L + 11L, units * 2L + 3L);
        score += validateCharterAncillarySaleRerouteMaskRes;
        long receiveCharterAncillarySalePushbackWeightRes = VTSCharterAncillarySaleHandler.receiveCharterAncillarySalePushbackWeight("unknown", 2312L, 2332L);
        score += receiveCharterAncillarySalePushbackWeightRes;
        long cappedAverageCharterAncillarySaleRes = VTSCharterAncillarySale.cappedAverageCharterAncillarySale(new ArrayList<>(List.of(42L, 15L, 83L, 31L)), new ArrayList<>(List.of(42L, 33L, 27L, 66L, 37L)));
        score += cappedAverageCharterAncillarySaleRes;
        long parityCharterAncillarySaleRes = VTSCharterAncillarySale.parityCharterAncillarySale(2879L);
        score += parityCharterAncillarySaleRes;
        boolean checkCharterAncillarySaleHangarRes = VTSCharterAncillarySaleValidator.checkCharterAncillarySaleHangar(696L, 2634L);
        if (checkCharterAncillarySaleHangarRes) score += 1L;
        String windowNowCharterAncillarySaleBagRes = VTSCharterAncillarySaleSchedule.windowNowCharterAncillarySaleBag(2250L, 2271L);
        notes = notes + ("," + windowNowCharterAncillarySaleBagRes);
        double ancillaryShareCharterAncillarySalePushbackRes = VTSCharterAncillarySaleCalc.ancillaryShareCharterAncillarySalePushback((double) units * 2.66 + 26.9, (double) units * 0.94 + 9.6);
        score += (long) ancillaryShareCharterAncillarySalePushbackRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterAncillarySaleTailScoreRes = VTSCharterAncillarySalePolicy.gradeCharterAncillarySaleTailScore(497L, 2057L, 1408L);
        notes = notes + ("/" + gradeCharterAncillarySaleTailScoreRes);
        long collapseRepeatsCharterAncillarySaleHoldRes = VTSCharterAncillarySaleJob.collapseRepeatsCharterAncillarySaleHold(new ArrayList<>(List.of(36L, 1L, 5L, 51L)));
        score += collapseRepeatsCharterAncillarySaleHoldRes;
        long longestStreakCharterAncillarySaleGalleyRes = VTSCharterAncillarySaleJob.longestStreakCharterAncillarySaleGalley(new ArrayList<>(List.of(13L, 58L, 66L, 47L, 81L)), 1755L);
        score += longestStreakCharterAncillarySaleGalleyRes;
        String checkpointCharterAncillarySaleKioskRes = VTSCharterAncillarySaleAuditHook.checkpointCharterAncillarySaleKiosk("batch", 2652L);
        notes = notes + ("," + checkpointCharterAncillarySaleKioskRes);
        List<Long> chunkByLoadCharterAncillarySalePalletRes = VTSCharterAncillarySaleJob.chunkByLoadCharterAncillarySalePallet(new ArrayList<>(List.of(73L, 87L, 14L, 76L, 59L)), 966L);
        score += chunkByLoadCharterAncillarySalePalletRes.size();
        long receiveCharterAncillarySaleHangarAmountRes = VTSCharterAncillarySaleHandler.receiveCharterAncillarySaleHangarAmount("cabin", 2530L, 2388L);
        score += receiveCharterAncillarySaleHangarAmountRes;
        String exportCharterAncillarySaleTaxiRes = VTSCharterAncillarySaleMapper.exportCharterAncillarySaleTaxi("", units * 7L + 1L);
        notes = notes + ("/" + exportCharterAncillarySaleTaxiRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterAncillarySaleCabinRes = VTSCharterAncillarySaleJob.runningBalanceCharterAncillarySaleCabin(new ArrayList<>(List.of(29L, 49L, 42L, 89L, 84L)), 2343L);
        score += runningBalanceCharterAncillarySaleCabinRes;
        long decayedCharterAncillarySaleBalanceRes = VTSCharterAncillarySale.decayedCharterAncillarySaleBalance(1292L, 1568L);
        score += decayedCharterAncillarySaleBalanceRes;
        List<Long> apportionCharterAncillarySaleLinesRes = VTSCharterAncillarySale.apportionCharterAncillarySaleLines(1275L, new ArrayList<>(List.of(6L, 55L, 7L, 69L, 70L)));
        score += apportionCharterAncillarySaleLinesRes.size();
        String viewCharterAncillarySaleMealRes = VTSCharterAncillarySaleMapper.viewCharterAncillarySaleMeal(units * 9L + 23L, "A1");
        notes = notes + ("/" + viewCharterAncillarySaleMealRes);
        List<Long> chunkByLoadCharterAncillarySaleCargoRes = VTSCharterAncillarySaleJob.chunkByLoadCharterAncillarySaleCargo(new ArrayList<>(List.of(84L, 14L, 78L, 50L, 87L)), 1250L);
        score += chunkByLoadCharterAncillarySaleCargoRes.size();
        boolean vetCharterAncillarySaleFuelRes = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleFuel(1086L, 2387L);
        if (vetCharterAncillarySaleFuelRes) score += 4L;
        long backoffCharterAncillarySaleRes = VTSCharterAncillarySale.backoffCharterAncillarySale(589L, 2191L, 151L);
        score += backoffCharterAncillarySaleRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterAncillarySaleDispatchRes = VTSCharterAncillarySaleAuditHook.auditCharterAncillarySaleDispatch("desk", "batch", 1420L, 2345L);
        notes = notes + ("|" + auditCharterAncillarySaleDispatchRes);
        String vetCharterAncillarySaleHangarVerdictRes = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleHangarVerdict(2067L, 1032L);
        notes = notes + ("|" + vetCharterAncillarySaleHangarVerdictRes);
        long excessCharterAncillarySaleBagRes = VTSCharterAncillarySaleJob.excessCharterAncillarySaleBag(new ArrayList<>(List.of(53L, 48L, 74L, 6L)), 2294L);
        score += excessCharterAncillarySaleBagRes;
        double turnBufferMinCharterAncillarySaleFuelRes = VTSCharterAncillarySaleCalc.turnBufferMinCharterAncillarySaleFuel((double) units * 0.8 + 1.1, (double) units * 1.18 + 19.6, (double) units * 1.23 + 9.4, (double) units * 2.83 + 7.0);
        score += (long) turnBufferMinCharterAncillarySaleFuelRes;
        String trailCharterAncillarySaleConnectRes = VTSCharterAncillarySaleAuditHook.trailCharterAncillarySaleConnect("ops", "agent", 1908L, 375L);
        notes = notes + ("/" + trailCharterAncillarySaleConnectRes);
        long penaltyCharterAncillarySaleDelayRes = VTSCharterAncillarySale.penaltyCharterAncillarySaleDelay(units * 9L + 35L, units * 5L + 15L);
        score += penaltyCharterAncillarySaleDelayRes;
        long spreadOfCharterAncillarySaleManifestRes = VTSCharterAncillarySaleJob.spreadOfCharterAncillarySaleManifest(new ArrayList<>(List.of(units * 3L + 27L, units * 5L + 21L, units * 3L + 12L)));
        score += spreadOfCharterAncillarySaleManifestRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCharterAncillarySaleRes = VTSCharterAncillarySale.netDifferenceCharterAncillarySale(new ArrayList<>(List.of(7L, 20L, 31L)), new ArrayList<>(List.of(11L, 89L, 3L)), 1562L);
        score += netDifferenceCharterAncillarySaleRes;
        String wrapCharterAncillarySaleHangarRes = VTSCharterAncillarySaleAdapter.wrapCharterAncillarySaleHangar("FUEL", units * 4L + 36L);
        notes = notes + ("," + wrapCharterAncillarySaleHangarRes);
        boolean checkWindowCharterAncillarySaleRes = VTSCharterAncillarySale.checkWindowCharterAncillarySale(2797L, 847L, 2262L);
        if (checkWindowCharterAncillarySaleRes) score += 2L;
        boolean canProcessCharterAncillarySaleRes = VTSCharterAncillarySale.canProcessCharterAncillarySale(2210L, 2447L, 2140L);
        if (canProcessCharterAncillarySaleRes) score += 8L;
        long missedRunsCharterAncillarySaleManifestRes = VTSCharterAncillarySaleSchedule.missedRunsCharterAncillarySaleManifest(498L, 1347L);
        score += missedRunsCharterAncillarySaleManifestRes;
        List<Long> allocateCharterAncillarySaleRes = VTSCharterAncillarySale.allocateCharterAncillarySale(2606L, new ArrayList<>(List.of(33L, 35L, 21L, 83L)));
        score += allocateCharterAncillarySaleRes.size();
        long handleCharterAncillarySaleRadarWeightRes = VTSCharterAncillarySaleHandler.handleCharterAncillarySaleRadarWeight("unknown", 1300L, 2950L);
        score += handleCharterAncillarySaleRadarWeightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterAncillarySaleCabinRes = VTSCharterAncillarySaleJob.sampledSumCharterAncillarySaleCabin(new ArrayList<>(List.of(units * 1L + 5L, units * 3L + 21L, units * 3L + 11L, units * 7L + 1L, units * 1L + 36L)));
        score += sampledSumCharterAncillarySaleCabinRes;
        long sampledSumCharterAncillarySaleBagRes = VTSCharterAncillarySaleJob.sampledSumCharterAncillarySaleBag(new ArrayList<>(List.of(53L, 42L, 27L)));
        score += sampledSumCharterAncillarySaleBagRes;
        double takeoffMassKgCharterAncillarySaleStandRes = VTSCharterAncillarySaleCalc.takeoffMassKgCharterAncillarySaleStand((double) units * 3.87 + 27.8, (double) units * 1.41 + 21.0, (double) units * 3.34 + 1.2, (double) units * 0.71 + 26.3);
        score += (long) takeoffMassKgCharterAncillarySaleStandRes;
        long receiveCharterAncillarySaleSlottingWeightRes = VTSCharterAncillarySaleHandler.receiveCharterAncillarySaleSlottingWeight("unknown", units * 4L + 27L, units * 9L + 5L);
        score += receiveCharterAncillarySaleSlottingWeightRes;
        String summaryCharterAncillarySaleCargoRes = VTSCharterAncillarySaleMapper.summaryCharterAncillarySaleCargo(units * 8L + 39L, "A1");
        notes = notes + ("," + summaryCharterAncillarySaleCargoRes);
        String classifyCharterAncillarySaleLoadLadderRes = VTSCharterAncillarySalePolicy.classifyCharterAncillarySaleLoadLadder(2736L, 2271L);
        notes = notes + ("/" + classifyCharterAncillarySaleLoadLadderRes);
        List<Long> rationCharterAncillarySaleRes = VTSCharterAncillarySale.rationCharterAncillarySale(new ArrayList<>(List.of(6L, 33L, 53L, 42L)), 1790L);
        score += rationCharterAncillarySaleRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterAncillarySaleRadarRes = VTSCharterAncillarySaleCalc.crewDutyHoursCharterAncillarySaleRadar((double) units * 2.03 + 13.1, (double) units * 3.04 + 12.6, (double) units * 3.9 + 4.7);
        score += (long) crewDutyHoursCharterAncillarySaleRadarRes;
        double bagExcessFeeCharterAncillarySaleRerouteRes = VTSCharterAncillarySaleCalc.bagExcessFeeCharterAncillarySaleReroute((double) units * 3.61 + 7.6, (double) units * 3.54 + 27.0, (double) units * 3.06 + 28.0, (double) units * 1.72 + 15.9);
        score += (long) bagExcessFeeCharterAncillarySaleRerouteRes;
        String reactCharterAncillarySaleFuelStrictRes = VTSCharterAncillarySaleHandler.reactCharterAncillarySaleFuelStrict("crew", 2693L, 18L);
        notes = notes + (";" + reactCharterAncillarySaleFuelStrictRes);
        long longestStreakCharterAncillarySaleBeltRes = VTSCharterAncillarySaleJob.longestStreakCharterAncillarySaleBelt(new ArrayList<>(List.of(68L, 26L, 47L)), 291L);
        score += longestStreakCharterAncillarySaleBeltRes;
        String classifyCharterAncillarySaleHangarScoreRes = VTSCharterAncillarySalePolicy.classifyCharterAncillarySaleHangarScore(1603L, 1666L, 153L);
        notes = notes + ("," + classifyCharterAncillarySaleHangarScoreRes);
        String gaugeCharterAncillarySaleFillRes = VTSCharterAncillarySale.gaugeCharterAncillarySaleFill(562L, 854L);
        notes = notes + ("|" + gaugeCharterAncillarySaleFillRes);
        long discountCharterAncillarySaleRes = VTSCharterAncillarySale.discountCharterAncillarySale(1697L, 354L, false);
        score += discountCharterAncillarySaleRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterAncillarySale review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterAncillarySaleManifestTreeRes = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleManifestTree(1164L, 2192L, 539L);
        notes = notes + ("|" + decideCharterAncillarySaleManifestTreeRes);
        String auditCharterAncillarySaleLoungeRes = VTSCharterAncillarySaleAuditHook.auditCharterAncillarySaleLounge(caseId + "-c", caseId + "-c", units * 3L + 34L, units * 3L + 32L);
        notes = notes + ("/" + auditCharterAncillarySaleLoungeRes);
        long luhnCharterAncillarySaleReferenceRes = VTSCharterAncillarySale.luhnCharterAncillarySaleReference(2412L);
        score += luhnCharterAncillarySaleReferenceRes;
        long compoundCharterAncillarySalePenaltyRes = VTSCharterAncillarySale.compoundCharterAncillarySalePenalty(units * 3L + 9L, units * 1L + 39L);
        score += compoundCharterAncillarySalePenaltyRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterAncillarySale(String caseId, long units) {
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
