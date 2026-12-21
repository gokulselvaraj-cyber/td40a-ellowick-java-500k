package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterFareQuote: runs every rule and layer of the entity in steps. */
public final class VTSCharterFareQuoteReview {
    private VTSCharterFareQuoteReview() {}

    // CharterFareQuote review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterFareQuoteRampAmountRes = VTSCharterFareQuoteHandler.reactCharterFareQuoteRampAmount("accept", 307L, 100L);
        score += reactCharterFareQuoteRampAmountRes;
        String decideCharterFareQuoteCouponMemberRes = VTSCharterFareQuotePolicy.decideCharterFareQuoteCouponMember(1854L, 1757L, false);
        notes = notes + (";" + decideCharterFareQuoteCouponMemberRes);
        long batchCountCharterFareQuoteTurnRes = VTSCharterFareQuoteJob.batchCountCharterFareQuoteTurn(new ArrayList<>(List.of(55L, 23L, 29L)), 1720L);
        score += batchCountCharterFareQuoteTurnRes;
        long inspectCharterFareQuoteHangarErrorsRes = VTSCharterFareQuoteValidator.inspectCharterFareQuoteHangarErrors(units * 5L + 34L, units * 6L + 35L);
        score += inspectCharterFareQuoteHangarErrorsRes;
        long collapseRepeatsCharterFareQuoteRerouteRes = VTSCharterFareQuoteJob.collapseRepeatsCharterFareQuoteReroute(new ArrayList<>(List.of(units * 6L + 40L, units * 4L + 15L, units * 9L + 28L, units * 5L + 13L, units * 9L + 1L)));
        score += collapseRepeatsCharterFareQuoteRerouteRes;
        long checkDigitCharterFareQuoteRes = VTSCharterFareQuote.checkDigitCharterFareQuote(335L);
        score += checkDigitCharterFareQuoteRes;
        String auditCharterFareQuoteDeiceRes = VTSCharterFareQuoteAuditHook.auditCharterFareQuoteDeice("ops", "batch", 2840L, 2403L);
        notes = notes + ("/" + auditCharterFareQuoteDeiceRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterFareQuoteKioskRes = VTSCharterFareQuoteJob.batchCountCharterFareQuoteKiosk(new ArrayList<>(List.of(80L, 8L, 87L)), 1820L);
        score += batchCountCharterFareQuoteKioskRes;
        long collapseRepeatsCharterFareQuoteStandDispatchRes = VTSCharterFareQuoteJob.collapseRepeatsCharterFareQuoteStandDispatch(new ArrayList<>(List.of(14L, 85L, 63L)));
        score += collapseRepeatsCharterFareQuoteStandDispatchRes;
        String snapshotCharterFareQuoteBagGalleyRes = VTSCharterFareQuoteMapper.snapshotCharterFareQuoteBagGalley(units * 2L + 11L, units * 5L + 19L);
        notes = notes + ("|" + snapshotCharterFareQuoteBagGalleyRes);
        List<Long> chunkByLoadCharterFareQuoteUpliftRes = VTSCharterFareQuoteJob.chunkByLoadCharterFareQuoteUplift(new ArrayList<>(List.of(43L, 38L, 34L, 67L)), 659L);
        score += chunkByLoadCharterFareQuoteUpliftRes.size();
        String gradeCharterFareQuoteSlotMemberRes = VTSCharterFareQuotePolicy.gradeCharterFareQuoteSlotMember(units * 5L + 30L, units * 8L + 24L, (units % 2L) == 1L);
        notes = notes + ("/" + gradeCharterFareQuoteSlotMemberRes);
        String inspectCharterFareQuoteBeltVerdictRes = VTSCharterFareQuoteValidator.inspectCharterFareQuoteBeltVerdict(904L, 1857L);
        notes = notes + ("|" + inspectCharterFareQuoteBeltVerdictRes);
        String severityCharterFareQuoteGalleyRes = VTSCharterFareQuoteAuditHook.severityCharterFareQuoteGalley("desk", 273L, 2870L);
        notes = notes + (";" + severityCharterFareQuoteGalleyRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterFareQuoteCargoRes = VTSCharterFareQuoteMapper.viewCharterFareQuoteCargo(units * 1L + 21L, units * 4L + 33L);
        notes = notes + ("|" + viewCharterFareQuoteCargoRes);
        long vetCharterFareQuoteKioskMaskRes = VTSCharterFareQuoteValidator.vetCharterFareQuoteKioskMask(units * 3L + 24L, units * 2L + 7L);
        score += vetCharterFareQuoteKioskMaskRes;
        String screenCharterFareQuoteBlockVerdictRes = VTSCharterFareQuoteValidator.screenCharterFareQuoteBlockVerdict(2015L, 997L);
        notes = notes + ("|" + screenCharterFareQuoteBlockVerdictRes);
        double ancillaryShareCharterFareQuoteHangarRes = VTSCharterFareQuoteCalc.ancillaryShareCharterFareQuoteHangar((double) units * 0.73 + 19.0, (double) units * 3.87 + 28.8);
        score += (long) ancillaryShareCharterFareQuoteHangarRes;
        double bagExcessFeeCharterFareQuoteBeltRes = VTSCharterFareQuoteCalc.bagExcessFeeCharterFareQuoteBelt((double) units * 3.54 + 26.0, (double) units * 1.01 + 14.1, (double) units * 1.67 + 18.2, (double) units * 2.22 + 1.2);
        score += (long) bagExcessFeeCharterFareQuoteBeltRes;
        String negotiateCharterFareQuoteSlottingRes = VTSCharterFareQuoteAdapter.negotiateCharterFareQuoteSlotting(2153L, "MANIFEST");
        notes = notes + ("/" + negotiateCharterFareQuoteSlottingRes);
        String judgeCharterFareQuoteFareLadderRes = VTSCharterFareQuotePolicy.judgeCharterFareQuoteFareLadder(511L, 1893L);
        notes = notes + ("|" + judgeCharterFareQuoteFareLadderRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterFareQuoteMealRes = VTSCharterFareQuoteAdapter.negotiateCharterFareQuoteMeal(2928L, "LAPSED");
        notes = notes + ("|" + negotiateCharterFareQuoteMealRes);
        long locateCharterFareQuoteTwinRes = VTSCharterFareQuote.locateCharterFareQuoteTwin(new ArrayList<>(List.of(83L, 48L, 74L, 72L)), 1035L, 695L);
        score += locateCharterFareQuoteTwinRes;
        String encodeCharterFareQuoteLoadRes = VTSCharterFareQuoteAdapter.encodeCharterFareQuoteLoad(units * 1L + 30L);
        notes = notes + ("|" + encodeCharterFareQuoteLoadRes);
        long nearestCharterFareQuotePointRes = VTSCharterFareQuote.nearestCharterFareQuotePoint(1724L, new ArrayList<>(List.of(81L, 25L, 4L)));
        score += nearestCharterFareQuotePointRes;
        double loadFactorPctCharterFareQuoteSectorRes = VTSCharterFareQuoteCalc.loadFactorPctCharterFareQuoteSector((double) units * 1.73 + 21.1, (double) units * 1.03 + 25.6);
        score += (long) loadFactorPctCharterFareQuoteSectorRes;
        String snapshotCharterFareQuoteDeiceRes = VTSCharterFareQuoteMapper.snapshotCharterFareQuoteDeice(units * 6L + 33L, units * 2L + 20L);
        notes = notes + (";" + snapshotCharterFareQuoteDeiceRes);
        long cappedAverageCharterFareQuoteRes = VTSCharterFareQuote.cappedAverageCharterFareQuote(new ArrayList<>(List.of(24L, 48L, 56L, 67L)), new ArrayList<>(List.of(60L, 68L, 32L, 54L)));
        score += cappedAverageCharterFareQuoteRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterFareQuoteFuelWeightRes = VTSCharterFareQuoteHandler.respondCharterFareQuoteFuelWeight("weather", 1589L, 1691L);
        score += respondCharterFareQuoteFuelWeightRes;
        long scoreCharterFareQuoteRes = VTSCharterFareQuote.scoreCharterFareQuote(1520L, 1677L, 1571L, false);
        score += scoreCharterFareQuoteRes;
        long respondCharterFareQuoteMileageWeightRes = VTSCharterFareQuoteHandler.respondCharterFareQuoteMileageWeight("accept", units * 2L + 24L, units * 3L + 6L);
        score += respondCharterFareQuoteMileageWeightRes;
        long validateCharterFareQuoteRadarErrorsRes = VTSCharterFareQuoteValidator.validateCharterFareQuoteRadarErrors(1000L, 365L);
        score += validateCharterFareQuoteRadarErrorsRes;
        List<Long> chunkByLoadCharterFareQuoteBoardingRes = VTSCharterFareQuoteJob.chunkByLoadCharterFareQuoteBoarding(new ArrayList<>(List.of(86L, 60L, 53L, 86L, 86L)), 101L);
        score += chunkByLoadCharterFareQuoteBoardingRes.size();
        double bagExcessFeeCharterFareQuoteCouponRes = VTSCharterFareQuoteCalc.bagExcessFeeCharterFareQuoteCoupon((double) units * 3.21 + 27.7, (double) units * 3.84 + 26.0, (double) units * 2.64 + 13.7, (double) units * 0.53 + 25.5);
        score += (long) bagExcessFeeCharterFareQuoteCouponRes;
        String digestCharterFareQuoteKioskRes = VTSCharterFareQuoteMapper.digestCharterFareQuoteKiosk(units * 9L + 6L, units * 7L + 39L);
        notes = notes + ("|" + digestCharterFareQuoteKioskRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterFareQuoteSectorRes = VTSCharterFareQuotePolicy.routeCharterFareQuoteSector(1166L, 2321L, 1371L);
        notes = notes + ("," + routeCharterFareQuoteSectorRes);
        String stampCharterFareQuoteLoadRes = VTSCharterFareQuoteAuditHook.stampCharterFareQuoteLoad(caseId + "-d", caseId + "-d", units * 6L + 11L, units * 8L + 32L);
        notes = notes + ("," + stampCharterFareQuoteLoadRes);
        double reserveFuelKgCharterFareQuoteDispatchRes = VTSCharterFareQuoteCalc.reserveFuelKgCharterFareQuoteDispatch((double) units * 2.52 + 18.2, (double) units * 0.53 + 2.2, (double) units * 2.5 + 10.9);
        score += (long) reserveFuelKgCharterFareQuoteDispatchRes;
        String snapshotCharterFareQuoteSlotRes = VTSCharterFareQuoteMapper.snapshotCharterFareQuoteSlot(units * 5L + 28L, units * 9L + 20L);
        notes = notes + ("," + snapshotCharterFareQuoteSlotRes);
        long splitCharterFareQuoteFeeRes = VTSCharterFareQuote.splitCharterFareQuoteFee(units * 5L + 30L, units * 7L + 32L, units * 4L + 26L);
        score += splitCharterFareQuoteFeeRes;
        long prorateCharterFareQuoteDaysRes = VTSCharterFareQuote.prorateCharterFareQuoteDays(units * 6L + 38L, units * 7L + 8L, units * 9L + 38L);
        score += prorateCharterFareQuoteDaysRes;
        String checkCharterFareQuoteKioskVerdictRes = VTSCharterFareQuoteValidator.checkCharterFareQuoteKioskVerdict(99L, 1563L);
        notes = notes + (";" + checkCharterFareQuoteKioskVerdictRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterFareQuoteStandRes = VTSCharterFareQuoteJob.collapseRepeatsCharterFareQuoteStand(new ArrayList<>(List.of(65L, 66L, 81L)));
        score += collapseRepeatsCharterFareQuoteStandRes;
        String viewCharterFareQuoteManifestRes = VTSCharterFareQuoteMapper.viewCharterFareQuoteManifest(units * 9L + 10L, units * 6L + 25L);
        notes = notes + ("," + viewCharterFareQuoteManifestRes);
        long nextRunCharterFareQuoteCrewRes = VTSCharterFareQuoteSchedule.nextRunCharterFareQuoteCrew(units * 5L + 19L);
        score += nextRunCharterFareQuoteCrewRes;
        long missedRunsCharterFareQuoteWeatherRes = VTSCharterFareQuoteSchedule.missedRunsCharterFareQuoteWeather(1648L, 1051L);
        score += missedRunsCharterFareQuoteWeatherRes;
        String digestCharterFareQuoteTaxiRes = VTSCharterFareQuoteMapper.digestCharterFareQuoteTaxi(units * 2L + 8L, units * 1L + 11L);
        notes = notes + ("|" + digestCharterFareQuoteTaxiRes);
        String encodeCharterFareQuoteUpliftRes = VTSCharterFareQuoteAdapter.encodeCharterFareQuoteUplift(units * 4L + 17L);
        notes = notes + ("/" + encodeCharterFareQuoteUpliftRes);
        String slotForCharterFareQuoteRes = VTSCharterFareQuote.slotForCharterFareQuote(375L, 3L);
        notes = notes + ("|" + slotForCharterFareQuoteRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterFareQuotePalletRes = VTSCharterFareQuoteJob.collapseRepeatsCharterFareQuotePallet(new ArrayList<>(List.of(units * 2L + 17L, units * 3L + 25L, units * 6L + 32L)));
        score += collapseRepeatsCharterFareQuotePalletRes;
        String encodeCharterFareQuoteTaxiRes = VTSCharterFareQuoteAdapter.encodeCharterFareQuoteTaxi(units * 5L + 2L);
        notes = notes + ("," + encodeCharterFareQuoteTaxiRes);
        long trimmedAverageCharterFareQuoteRes = VTSCharterFareQuote.trimmedAverageCharterFareQuote(new ArrayList<>(List.of(37L, 33L, 12L)), new ArrayList<>(List.of(63L, 83L, 35L, 72L, 75L)));
        score += trimmedAverageCharterFareQuoteRes;
        double yieldPerMileCharterFareQuoteCargoRes = VTSCharterFareQuoteCalc.yieldPerMileCharterFareQuoteCargo((double) units * 2.76 + 12.6, (double) units * 2.33 + 17.3);
        score += (long) yieldPerMileCharterFareQuoteCargoRes;
        String summaryCharterFareQuoteDispatchRes = VTSCharterFareQuoteMapper.summaryCharterFareQuoteDispatch(units * 2L + 10L, units * 6L + 33L);
        notes = notes + (";" + summaryCharterFareQuoteDispatchRes);
        long countSwitchesCharterFareQuoteRes = VTSCharterFareQuote.countSwitchesCharterFareQuote(new ArrayList<>(List.of(units * 7L + 22L, units * 4L + 33L, units * 1L + 39L, units * 1L + 7L)));
        score += countSwitchesCharterFareQuoteRes;
        String snapshotCharterFareQuoteKioskRes = VTSCharterFareQuoteMapper.snapshotCharterFareQuoteKiosk(units * 1L + 24L, units * 7L + 15L);
        notes = notes + ("/" + snapshotCharterFareQuoteKioskRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterFareQuoteTaxiNotesRes = VTSCharterFareQuoteValidator.screenCharterFareQuoteTaxiNotes(2616L, 1254L);
        notes = notes + ("/" + screenCharterFareQuoteTaxiNotesRes);
        long windowCharterFareQuoteMeanRes = VTSCharterFareQuote.windowCharterFareQuoteMean(new ArrayList<>(List.of(units * 6L + 18L, units * 3L + 37L, units * 2L + 25L, units * 5L + 24L)), units * 6L + 35L);
        score += windowCharterFareQuoteMeanRes;
        long decodeCharterFareQuoteSlotRes = VTSCharterFareQuoteAdapter.decodeCharterFareQuoteSlot("TOW");
        score += decodeCharterFareQuoteSlotRes;
        long quoteCharterFareQuoteCouponFactorRes = VTSCharterFareQuote.quoteCharterFareQuoteCouponFactor(2308L);
        score += quoteCharterFareQuoteCouponFactorRes;
        long absorbCharterFareQuoteCabinAmountRes = VTSCharterFareQuoteHandler.absorbCharterFareQuoteCabinAmount("lounge", 1825L, 2236L);
        score += absorbCharterFareQuoteCabinAmountRes;
        long compoundCharterFareQuotePenaltyRes = VTSCharterFareQuote.compoundCharterFareQuotePenalty(842L, 958L);
        score += compoundCharterFareQuotePenaltyRes;
        double ancillaryShareCharterFareQuoteTaxiRes = VTSCharterFareQuoteCalc.ancillaryShareCharterFareQuoteTaxi((double) units * 3.94 + 21.7, (double) units * 1.54 + 29.8);
        score += (long) ancillaryShareCharterFareQuoteTaxiRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterFareQuoteRadarScoreRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteRadarScore(units * 1L + 12L, units * 5L + 37L, units * 3L + 19L);
        notes = notes + ("|" + rateCharterFareQuoteRadarScoreRes);
        boolean isDueCharterFareQuoteManifestRes = VTSCharterFareQuoteSchedule.isDueCharterFareQuoteManifest(2740L, 350L, 2896L);
        if (isDueCharterFareQuoteManifestRes) score += 5L;
        long checkCharterFareQuoteWeatherErrorsRes = VTSCharterFareQuoteValidator.checkCharterFareQuoteWeatherErrors(1539L, 1983L);
        score += checkCharterFareQuoteWeatherErrorsRes;
        long envelopeSumCharterFareQuoteBagRes = VTSCharterFareQuoteAdapter.envelopeSumCharterFareQuoteBag(new ArrayList<>(List.of(units * 2L + 13L, units * 8L + 25L, units * 6L + 31L, units * 7L + 21L, units * 1L + 1L)));
        score += envelopeSumCharterFareQuoteBagRes;
        String negotiateCharterFareQuoteSlottingStandRes = VTSCharterFareQuoteAdapter.negotiateCharterFareQuoteSlottingStand(519L, "DISPATCH");
        notes = notes + ("|" + negotiateCharterFareQuoteSlottingStandRes);
        String routeCharterFareQuoteCabinTreeRes = VTSCharterFareQuotePolicy.routeCharterFareQuoteCabinTree(2304L, 2540L, 1365L);
        notes = notes + ("|" + routeCharterFareQuoteCabinTreeRes);
        long headroomCharterFareQuoteRes = VTSCharterFareQuote.headroomCharterFareQuote(75L, 2490L);
        score += headroomCharterFareQuoteRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCharterFareQuoteTowRes = VTSCharterFareQuoteValidator.screenCharterFareQuoteTow(23L, 1725L);
        if (screenCharterFareQuoteTowRes) score += 2L;
        long longestStreakCharterFareQuoteTailRes = VTSCharterFareQuoteJob.longestStreakCharterFareQuoteTail(new ArrayList<>(List.of(90L, 79L, 63L)), 2275L);
        score += longestStreakCharterFareQuoteTailRes;
        boolean isDueCharterFareQuotePaxRes = VTSCharterFareQuoteSchedule.isDueCharterFareQuotePax(units * 4L + 29L, units * 9L + 2L, units * 5L + 2L);
        if (isDueCharterFareQuotePaxRes) score += 5L;
        long decodeCharterFareQuoteMileageRes = VTSCharterFareQuoteAdapter.decodeCharterFareQuoteMileage("GATE");
        score += decodeCharterFareQuoteMileageRes;
        long longestStreakCharterFareQuoteMealRes = VTSCharterFareQuoteJob.longestStreakCharterFareQuoteMeal(new ArrayList<>(List.of(66L, 41L, 47L)), 390L);
        score += longestStreakCharterFareQuoteMealRes;
        long nextRunCharterFareQuoteUpgradeRes = VTSCharterFareQuoteSchedule.nextRunCharterFareQuoteUpgrade(units * 3L + 18L);
        score += nextRunCharterFareQuoteUpgradeRes;
        double deiceFluidLitresCharterFareQuoteTurnRes = VTSCharterFareQuoteCalc.deiceFluidLitresCharterFareQuoteTurn((double) units * 1.26 + 16.5, (double) units * 2.99 + 4.6, (double) units * 1.84 + 21.7);
        score += (long) deiceFluidLitresCharterFareQuoteTurnRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCharterFareQuotePushbackAcceptsRes = VTSCharterFareQuoteHandler.receiveCharterFareQuotePushbackAccepts("lapse", 972L, 1498L);
        if (receiveCharterFareQuotePushbackAcceptsRes) score += 7L;
        long nextRunCharterFareQuotePalletRes = VTSCharterFareQuoteSchedule.nextRunCharterFareQuotePallet(units * 6L + 16L);
        score += nextRunCharterFareQuotePalletRes;
        double bagExcessFeeCharterFareQuoteKioskRes = VTSCharterFareQuoteCalc.bagExcessFeeCharterFareQuoteKiosk((double) units * 2.21 + 16.3, (double) units * 3.85 + 15.2, (double) units * 3.49 + 12.9, (double) units * 1.48 + 14.1);
        score += (long) bagExcessFeeCharterFareQuoteKioskRes;
        long inspectCharterFareQuoteCrewErrorsRes = VTSCharterFareQuoteValidator.inspectCharterFareQuoteCrewErrors(units * 8L + 6L, units * 6L + 40L);
        score += inspectCharterFareQuoteCrewErrorsRes;
        double crewDutyHoursCharterFareQuoteTurnRes = VTSCharterFareQuoteCalc.crewDutyHoursCharterFareQuoteTurn((double) units * 3.48 + 2.7, (double) units * 1.86 + 26.6, (double) units * 1.35 + 16.9);
        score += (long) crewDutyHoursCharterFareQuoteTurnRes;
        long spreadOfCharterFareQuoteBlockRes = VTSCharterFareQuoteJob.spreadOfCharterFareQuoteBlock(new ArrayList<>(List.of(units * 9L + 32L, units * 5L + 2L, units * 5L + 32L)));
        score += spreadOfCharterFareQuoteBlockRes;
        String rateCharterFareQuoteTailRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteTail(1635L, 2740L, 789L);
        notes = notes + ("/" + rateCharterFareQuoteTailRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterFareQuoteStandRes = VTSCharterFareQuoteMapper.exportCharterFareQuoteStand(units * 2L + 31L, units * 6L + 40L);
        notes = notes + ("|" + exportCharterFareQuoteStandRes);
        long batchCountCharterFareQuoteCargoRes = VTSCharterFareQuoteJob.batchCountCharterFareQuoteCargo(new ArrayList<>(List.of(74L, 3L, 47L, 64L, 36L)), 238L);
        score += batchCountCharterFareQuoteCargoRes;
        List<Long> chunkByLoadCharterFareQuoteFuelRes = VTSCharterFareQuoteJob.chunkByLoadCharterFareQuoteFuel(new ArrayList<>(List.of(units * 8L + 37L, units * 9L + 40L, units * 6L + 18L, units * 9L + 40L)), units * 7L + 23L);
        score += chunkByLoadCharterFareQuoteFuelRes.size();
        String rateCharterFareQuoteSlotTreeRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteSlotTree(1826L, 1426L, 324L);
        notes = notes + ("," + rateCharterFareQuoteSlotTreeRes);
        String windowForCharterFareQuoteRes = VTSCharterFareQuote.windowForCharterFareQuote(units * 5L + 6L, units * 9L + 18L);
        notes = notes + ("|" + windowForCharterFareQuoteRes);
        String stampCharterFareQuoteBoardingRes = VTSCharterFareQuoteAuditHook.stampCharterFareQuoteBoarding("ops", "ops", 2964L, 2211L);
        notes = notes + ("|" + stampCharterFareQuoteBoardingRes);
        String negotiateCharterFareQuoteCouponRes = VTSCharterFareQuoteAdapter.negotiateCharterFareQuoteCoupon(1762L, "COUPON");
        notes = notes + ("|" + negotiateCharterFareQuoteCouponRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCharterFareQuoteGalleyRes = VTSCharterFareQuoteCalc.bagExcessFeeCharterFareQuoteGalley((double) units * 2.9 + 1.4, (double) units * 1.58 + 24.0, (double) units * 3.1 + 22.3, (double) units * 3.55 + 17.6);
        score += (long) bagExcessFeeCharterFareQuoteGalleyRes;
        long spreadOfCharterFareQuoteBlockCouponRes = VTSCharterFareQuoteJob.spreadOfCharterFareQuoteBlockCoupon(new ArrayList<>(List.of(72L, 22L, 8L, 6L)));
        score += spreadOfCharterFareQuoteBlockCouponRes;
        String encodeCharterFareQuoteUpliftStandRes = VTSCharterFareQuoteAdapter.encodeCharterFareQuoteUpliftStand(1151L);
        notes = notes + (";" + encodeCharterFareQuoteUpliftStandRes);
        boolean withinLimitCharterFareQuoteRes = VTSCharterFareQuote.withinLimitCharterFareQuote((double) units * 1.23 + 19.4, (double) units * 3.84 + 17.4, (double) units * 2.21 + 3.2);
        if (withinLimitCharterFareQuoteRes) score += 2L;
        double ancillaryShareCharterFareQuoteUpliftRes = VTSCharterFareQuoteCalc.ancillaryShareCharterFareQuoteUplift((double) units * 1.33 + 29.3, (double) units * 2.42 + 26.6);
        score += (long) ancillaryShareCharterFareQuoteUpliftRes;
        String stampCharterFareQuotePalletRes = VTSCharterFareQuoteAuditHook.stampCharterFareQuotePallet(caseId + "-a", caseId + "-d", units * 5L + 36L, units * 2L + 10L);
        notes = notes + (";" + stampCharterFareQuotePalletRes);
        long pointsLoadingCharterFareQuoteRes = VTSCharterFareQuote.pointsLoadingCharterFareQuote(2869L, 959L);
        score += pointsLoadingCharterFareQuoteRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterFareQuoteCargoRes = VTSCharterFareQuoteHandler.receiveCharterFareQuoteCargo("accept", units * 5L + 28L);
        notes = notes + (";" + receiveCharterFareQuoteCargoRes);
        String rateCharterFareQuoteDispatchMemberRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteDispatchMember(2930L, 2949L, false);
        notes = notes + ("," + rateCharterFareQuoteDispatchMemberRes);
        long forecastCharterFareQuoteRecentRes = VTSCharterFareQuote.forecastCharterFareQuoteRecent(new ArrayList<>(List.of(77L, 25L, 66L, 40L)));
        score += forecastCharterFareQuoteRecentRes;
        long nextOpenDayCharterFareQuoteSlotRes = VTSCharterFareQuoteSchedule.nextOpenDayCharterFareQuoteSlot(1352L, new ArrayList<>(List.of(9L, 71L, 70L, 13L)));
        score += nextOpenDayCharterFareQuoteSlotRes;
        long sampledSumCharterFareQuoteMealRes = VTSCharterFareQuoteJob.sampledSumCharterFareQuoteMeal(new ArrayList<>(List.of(units * 7L + 13L, units * 1L + 25L, units * 4L + 8L)));
        score += sampledSumCharterFareQuoteMealRes;
        long inspectCharterFareQuoteGateMaskRes = VTSCharterFareQuoteValidator.inspectCharterFareQuoteGateMask(1166L, 793L);
        score += inspectCharterFareQuoteGateMaskRes;
        String trailCharterFareQuoteSlotRes = VTSCharterFareQuoteAuditHook.trailCharterFareQuoteSlot(caseId + "-a", caseId + "-d", units * 1L + 13L, units * 5L + 13L);
        notes = notes + ("/" + trailCharterFareQuoteSlotRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterFareQuoteRes = VTSCharterFareQuote.checkWindowCharterFareQuote(280L, 872L, 2840L);
        if (checkWindowCharterFareQuoteRes) score += 3L;
        double reserveFuelKgCharterFareQuoteMileageRes = VTSCharterFareQuoteCalc.reserveFuelKgCharterFareQuoteMileage((double) units * 2.6 + 3.7, (double) units * 3.97 + 15.9, (double) units * 3.05 + 2.1);
        score += (long) reserveFuelKgCharterFareQuoteMileageRes;
        String stampCharterFareQuoteTowRes = VTSCharterFareQuoteAuditHook.stampCharterFareQuoteTow("agent", "desk", 2934L, 1984L);
        notes = notes + ("/" + stampCharterFareQuoteTowRes);
        String auditCharterFareQuoteRes = VTSCharterFareQuote.auditCharterFareQuote(caseId + "-b", caseId + "-a", units * 9L + 21L, units * 4L + 3L);
        notes = notes + ("/" + auditCharterFareQuoteRes);
        long nextOpenDayCharterFareQuoteTaxiRes = VTSCharterFareQuoteSchedule.nextOpenDayCharterFareQuoteTaxi(units * 5L + 14L, new ArrayList<>(List.of(units * 4L + 16L, units * 3L + 21L, units * 8L + 1L, units * 6L + 38L, units * 1L + 22L)));
        score += nextOpenDayCharterFareQuoteTaxiRes;
        List<Long> rationCharterFareQuoteRes = VTSCharterFareQuote.rationCharterFareQuote(new ArrayList<>(List.of(units * 9L + 13L, units * 9L + 12L, units * 6L + 22L)), units * 5L + 22L);
        score += rationCharterFareQuoteRes.size();
        long steppedPenaltyCharterFareQuoteRes = VTSCharterFareQuote.steppedPenaltyCharterFareQuote(351L, 2558L);
        score += steppedPenaltyCharterFareQuoteRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterFareQuotePushbackRes = VTSCharterFareQuoteSchedule.nextOpenDayCharterFareQuotePushback(units * 9L + 33L, new ArrayList<>(List.of(units * 9L + 8L, units * 7L + 19L, units * 9L + 18L, units * 3L + 5L, units * 7L + 36L)));
        score += nextOpenDayCharterFareQuotePushbackRes;
        double reserveFuelKgCharterFareQuoteApronRes = VTSCharterFareQuoteCalc.reserveFuelKgCharterFareQuoteApron((double) units * 3.79 + 7.9, (double) units * 1.63 + 2.0, (double) units * 1.64 + 29.2);
        score += (long) reserveFuelKgCharterFareQuoteApronRes;
        long escalateCharterFareQuoteRes = VTSCharterFareQuote.escalateCharterFareQuote(units * 3L + 15L, units * 5L + 6L);
        score += escalateCharterFareQuoteRes;
        long longestStreakCharterFareQuoteDeiceRes = VTSCharterFareQuoteJob.longestStreakCharterFareQuoteDeice(new ArrayList<>(List.of(2L, 50L, 28L, 51L)), 924L);
        score += longestStreakCharterFareQuoteDeiceRes;
        long envelopeSumCharterFareQuoteDeiceRes = VTSCharterFareQuoteAdapter.envelopeSumCharterFareQuoteDeice(new ArrayList<>(List.of(units * 3L + 28L, units * 2L + 27L, units * 7L + 14L, units * 1L + 24L)));
        score += envelopeSumCharterFareQuoteDeiceRes;
        List<Long> tallyBandsCharterFareQuoteFareRes = VTSCharterFareQuoteJob.tallyBandsCharterFareQuoteFare(new ArrayList<>(List.of(units * 3L + 20L, units * 3L + 19L, units * 8L + 7L, units * 7L + 30L, units * 4L + 38L)));
        score += tallyBandsCharterFareQuoteFareRes.size();
        long batchCountCharterFareQuoteRerouteRes = VTSCharterFareQuoteJob.batchCountCharterFareQuoteReroute(new ArrayList<>(List.of(67L, 47L, 14L, 36L)), 1114L);
        score += batchCountCharterFareQuoteRerouteRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterFareQuoteTurnRes = VTSCharterFareQuoteSchedule.nextRunCharterFareQuoteTurn(1854L);
        score += nextRunCharterFareQuoteTurnRes;
        long modularCharterFareQuoteKeyRes = VTSCharterFareQuote.modularCharterFareQuoteKey(2927L);
        score += modularCharterFareQuoteKeyRes;
        long receiveCharterFareQuoteCrewAmountRes = VTSCharterFareQuoteHandler.receiveCharterFareQuoteCrewAmount("pax", units * 3L + 16L, units * 5L + 18L);
        score += receiveCharterFareQuoteCrewAmountRes;
        long runningBalanceCharterFareQuoteFareRes = VTSCharterFareQuoteJob.runningBalanceCharterFareQuoteFare(new ArrayList<>(List.of(14L, 47L, 31L)), 2029L);
        score += runningBalanceCharterFareQuoteFareRes;
        long vetCharterFareQuoteApronMaskRes = VTSCharterFareQuoteValidator.vetCharterFareQuoteApronMask(1276L, 2467L);
        score += vetCharterFareQuoteApronMaskRes;
        double bagExcessFeeCharterFareQuoteRampRes = VTSCharterFareQuoteCalc.bagExcessFeeCharterFareQuoteRamp((double) units * 1.47 + 1.2, (double) units * 0.8 + 13.4, (double) units * 3.52 + 3.7, (double) units * 1.41 + 14.8);
        score += (long) bagExcessFeeCharterFareQuoteRampRes;
        String encodeCharterFareQuoteUpgradeRes = VTSCharterFareQuoteAdapter.encodeCharterFareQuoteUpgrade(units * 4L + 33L);
        notes = notes + (";" + encodeCharterFareQuoteUpgradeRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterFareQuoteRerouteRes = VTSCharterFareQuoteSchedule.isDueCharterFareQuoteReroute(units * 2L + 38L, units * 7L + 18L, units * 8L + 19L);
        if (isDueCharterFareQuoteRerouteRes) score += 7L;
        long respondCharterFareQuoteBagWeightRes = VTSCharterFareQuoteHandler.respondCharterFareQuoteBagWeight("unknown", 356L, 661L);
        score += respondCharterFareQuoteBagWeightRes;
        long ladderCharterFareQuoteChargeRes = VTSCharterFareQuote.ladderCharterFareQuoteCharge(1486L, 274L);
        score += ladderCharterFareQuoteChargeRes;
        long sampledSumCharterFareQuoteTowRes = VTSCharterFareQuoteJob.sampledSumCharterFareQuoteTow(new ArrayList<>(List.of(units * 5L + 25L, units * 8L + 26L, units * 8L + 19L, units * 8L + 37L)));
        score += sampledSumCharterFareQuoteTowRes;
        String hysteresisCharterFareQuoteRes = VTSCharterFareQuote.hysteresisCharterFareQuote(1412L, "agent");
        notes = notes + ("," + hysteresisCharterFareQuoteRes);
        long penaltyCharterFareQuoteDelayRes = VTSCharterFareQuote.penaltyCharterFareQuoteDelay(2219L, 1118L);
        score += penaltyCharterFareQuoteDelayRes;
        long handleCharterFareQuoteWeatherAmountRes = VTSCharterFareQuoteHandler.handleCharterFareQuoteWeatherAmount("unknown", units * 6L + 35L, units * 8L + 27L);
        score += handleCharterFareQuoteWeatherAmountRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterFareQuoteSlottingWeightRes = VTSCharterFareQuoteHandler.absorbCharterFareQuoteSlottingWeight("unknown", units * 7L + 7L, units * 8L + 3L);
        score += absorbCharterFareQuoteSlottingWeightRes;
        String auditCharterFareQuoteRerouteRes = VTSCharterFareQuoteAuditHook.auditCharterFareQuoteReroute(caseId + "-a", caseId + "-d", units * 6L + 9L, units * 5L + 27L);
        notes = notes + ("," + auditCharterFareQuoteRerouteRes);
        double takeoffMassKgCharterFareQuotePalletRes = VTSCharterFareQuoteCalc.takeoffMassKgCharterFareQuotePallet((double) units * 2.27 + 28.4, (double) units * 1.81 + 24.8, (double) units * 3.09 + 20.2, (double) units * 3.57 + 6.5);
        score += (long) takeoffMassKgCharterFareQuotePalletRes;
        String judgeCharterFareQuoteHangarLadderRes = VTSCharterFareQuotePolicy.judgeCharterFareQuoteHangarLadder(units * 7L + 21L, units * 2L + 18L);
        notes = notes + ("|" + judgeCharterFareQuoteHangarLadderRes);
        boolean canProcessCharterFareQuoteRes = VTSCharterFareQuote.canProcessCharterFareQuote(332L, 2293L, 292L);
        if (canProcessCharterFareQuoteRes) score += 9L;
        double deiceFluidLitresCharterFareQuoteMileageRes = VTSCharterFareQuoteCalc.deiceFluidLitresCharterFareQuoteMileage((double) units * 1.84 + 15.6, (double) units * 3.85 + 16.5, (double) units * 3.84 + 18.0);
        score += (long) deiceFluidLitresCharterFareQuoteMileageRes;
        String routeCharterFareQuoteSlotMemberRes = VTSCharterFareQuotePolicy.routeCharterFareQuoteSlotMember(1360L, 2167L, false);
        notes = notes + (";" + routeCharterFareQuoteSlotMemberRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterFareQuoteGalleyMemberRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteGalleyMember(units * 6L + 5L, units * 9L + 27L, (units % 2L) == 1L);
        notes = notes + ("/" + rateCharterFareQuoteGalleyMemberRes);
        long parityCharterFareQuoteRes = VTSCharterFareQuote.parityCharterFareQuote(units * 1L + 9L);
        score += parityCharterFareQuoteRes;
        long luhnCharterFareQuoteReferenceRes = VTSCharterFareQuote.luhnCharterFareQuoteReference(1618L);
        score += luhnCharterFareQuoteReferenceRes;
        long overflowCostCharterFareQuoteRes = VTSCharterFareQuote.overflowCostCharterFareQuote(units * 7L + 33L, units * 3L + 24L);
        score += overflowCostCharterFareQuoteRes;
        long nextOpenDayCharterFareQuoteSlotPaxRes = VTSCharterFareQuoteSchedule.nextOpenDayCharterFareQuoteSlotPax(2372L, new ArrayList<>(List.of(37L, 82L, 78L, 68L)));
        score += nextOpenDayCharterFareQuoteSlotPaxRes;
        long smoothCharterFareQuoteDemandRes = VTSCharterFareQuote.smoothCharterFareQuoteDemand(new ArrayList<>(List.of(53L, 45L, 74L)));
        score += smoothCharterFareQuoteDemandRes;
        String stateOfServiceCharterFareQuoteRes = VTSCharterFareQuote.stateOfServiceCharterFareQuote(units * 9L + 38L, units * 5L + 2L);
        notes = notes + ("|" + stateOfServiceCharterFareQuoteRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterFareQuoteDeiceTreeRes = VTSCharterFareQuotePolicy.routeCharterFareQuoteDeiceTree(1193L, 2824L, 2181L);
        notes = notes + ("/" + routeCharterFareQuoteDeiceTreeRes);
        String summaryCharterFareQuoteSlottingRes = VTSCharterFareQuoteMapper.summaryCharterFareQuoteSlotting(units * 3L + 34L, units * 1L + 6L);
        notes = notes + ("/" + summaryCharterFareQuoteSlottingRes);
        long handleCharterFareQuoteTailAmountRes = VTSCharterFareQuoteHandler.handleCharterFareQuoteTailAmount("unknown", units * 3L + 5L, units * 9L + 5L);
        score += handleCharterFareQuoteTailAmountRes;
        String reactCharterFareQuoteWeatherRes = VTSCharterFareQuoteHandler.reactCharterFareQuoteWeather("unknown", 2583L);
        notes = notes + (";" + reactCharterFareQuoteWeatherRes);
        long bestOfferCharterFareQuoteRes = VTSCharterFareQuote.bestOfferCharterFareQuote(2179L, 1281L, false);
        score += bestOfferCharterFareQuoteRes;
        long freeUnitCharterFareQuoteRes = VTSCharterFareQuote.freeUnitCharterFareQuote(2731L, 1324L);
        score += freeUnitCharterFareQuoteRes;
        boolean checkCharterFareQuoteApronOkRes = VTSCharterFareQuoteValidator.checkCharterFareQuoteApronOk(units * 3L + 6L, units * 3L + 20L);
        if (checkCharterFareQuoteApronOkRes) score += 5L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterFareQuoteDispatchRes = VTSCharterFareQuotePolicy.judgeCharterFareQuoteDispatch(940L, 768L, 1102L);
        notes = notes + ("," + judgeCharterFareQuoteDispatchRes);
        List<Long> spreadCharterFareQuoteRes = VTSCharterFareQuote.spreadCharterFareQuote(318L, new ArrayList<>(List.of(85L, 56L, 59L)));
        score += spreadCharterFareQuoteRes.size();
        String snapshotCharterFareQuoteBagRes = VTSCharterFareQuoteMapper.snapshotCharterFareQuoteBag(units * 2L + 26L, units * 8L + 28L);
        notes = notes + ("/" + snapshotCharterFareQuoteBagRes);
        String stampCharterFareQuoteRes = VTSCharterFareQuote.stampCharterFareQuote("desk", "ops", 434L, 1581L);
        notes = notes + ("/" + stampCharterFareQuoteRes);
        String rateCharterFareQuoteUpliftRes = VTSCharterFareQuotePolicy.rateCharterFareQuoteUplift(1247L, 1123L, 1798L);
        notes = notes + ("," + rateCharterFareQuoteUpliftRes);
        List<Long> chunkByLoadCharterFareQuoteRampRes = VTSCharterFareQuoteJob.chunkByLoadCharterFareQuoteRamp(new ArrayList<>(List.of(83L, 20L, 7L, 12L)), 654L);
        score += chunkByLoadCharterFareQuoteRampRes.size();
        long steadyBandCharterFareQuoteRes = VTSCharterFareQuote.steadyBandCharterFareQuote(2618L, 211L);
        score += steadyBandCharterFareQuoteRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCharterFareQuoteRes = VTSCharterFareQuote.settledStateCharterFareQuote(new ArrayList<>(List.of(units * 7L + 13L, units * 3L + 12L, units * 5L + 10L)));
        notes = notes + ("/" + settledStateCharterFareQuoteRes);
        long absorbCharterFareQuoteGalleyAmountRes = VTSCharterFareQuoteHandler.absorbCharterFareQuoteGalleyAmount("accept", units * 8L + 30L, units * 5L + 27L);
        score += absorbCharterFareQuoteGalleyAmountRes;
        String wrapCharterFareQuoteKioskRes = VTSCharterFareQuoteAdapter.wrapCharterFareQuoteKiosk("??", 1030L);
        notes = notes + (";" + wrapCharterFareQuoteKioskRes);
        String decideCharterFareQuoteRerouteTreeRes = VTSCharterFareQuotePolicy.decideCharterFareQuoteRerouteTree(2496L, 208L, 2528L);
        notes = notes + ("|" + decideCharterFareQuoteRerouteTreeRes);
        String respondCharterFareQuoteTailRes = VTSCharterFareQuoteHandler.respondCharterFareQuoteTail("turn", units * 2L + 14L);
        notes = notes + (";" + respondCharterFareQuoteTailRes);
        String routeCharterFareQuoteWeatherTreeRes = VTSCharterFareQuotePolicy.routeCharterFareQuoteWeatherTree(2714L, 1307L, 2807L);
        notes = notes + (";" + routeCharterFareQuoteWeatherTreeRes);
        boolean inspectCharterFareQuoteMealRes = VTSCharterFareQuoteValidator.inspectCharterFareQuoteMeal(60L, 2383L);
        if (inspectCharterFareQuoteMealRes) score += 1L;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterFareQuote review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterFareQuoteWeatherRes = VTSCharterFareQuoteJob.batchCountCharterFareQuoteWeather(new ArrayList<>(List.of(52L, 10L, 64L, 37L, 83L)), 2441L);
        score += batchCountCharterFareQuoteWeatherRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterFareQuote(String caseId, long units) {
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
