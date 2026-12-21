package com.vantersea.maintenancecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterComponentFit: runs every rule and layer of the entity in steps. */
public final class VTSCharterComponentFitReview {
    private VTSCharterComponentFitReview() {}

    // CharterComponentFit review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCharterComponentFitMeanRes = VTSCharterComponentFit.windowCharterComponentFitMean(new ArrayList<>(List.of(12L, 79L, 36L)), 80L);
        score += windowCharterComponentFitMeanRes;
        double crewDutyHoursCharterComponentFitMealRes = VTSCharterComponentFitCalc.crewDutyHoursCharterComponentFitMeal((double) units * 1.18 + 19.4, (double) units * 1.1 + 24.9, (double) units * 3.86 + 4.7);
        score += (long) crewDutyHoursCharterComponentFitMealRes;
        long penaltyCharterComponentFitDelayRes = VTSCharterComponentFit.penaltyCharterComponentFitDelay(446L, 2954L);
        score += penaltyCharterComponentFitDelayRes;
        long nearestCharterComponentFitPointRes = VTSCharterComponentFit.nearestCharterComponentFitPoint(units * 6L + 7L, new ArrayList<>(List.of(units * 2L + 27L, units * 4L + 27L, units * 9L + 1L, units * 5L + 31L)));
        score += nearestCharterComponentFitPointRes;
        double crewDutyHoursCharterComponentFitTurnRes = VTSCharterComponentFitCalc.crewDutyHoursCharterComponentFitTurn((double) units * 2.67 + 20.0, (double) units * 1.54 + 17.5, (double) units * 3.56 + 19.6);
        score += (long) crewDutyHoursCharterComponentFitTurnRes;
        String gradeCharterComponentFitTowMemberRes = VTSCharterComponentFitPolicy.gradeCharterComponentFitTowMember(units * 1L + 5L, units * 4L + 14L, (units % 2L) == 1L);
        notes = notes + ("/" + gradeCharterComponentFitTowMemberRes);
        long nextOpenDayCharterComponentFitRadarRes = VTSCharterComponentFitSchedule.nextOpenDayCharterComponentFitRadar(units * 9L + 38L, new ArrayList<>(List.of(units * 7L + 16L, units * 2L + 6L, units * 2L + 37L)));
        score += nextOpenDayCharterComponentFitRadarRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long interpolateCharterComponentFitRes = VTSCharterComponentFit.interpolateCharterComponentFit(units * 1L + 16L);
        score += interpolateCharterComponentFitRes;
        String gaugeCharterComponentFitFillRes = VTSCharterComponentFit.gaugeCharterComponentFitFill(860L, 311L);
        notes = notes + (";" + gaugeCharterComponentFitFillRes);
        List<Long> spreadCharterComponentFitRes = VTSCharterComponentFit.spreadCharterComponentFit(386L, new ArrayList<>(List.of(63L, 69L, 72L)));
        score += spreadCharterComponentFitRes.size();
        boolean handleCharterComponentFitTaxiAcceptsRes = VTSCharterComponentFitHandler.handleCharterComponentFitTaxiAccepts("unknown", 2105L, 2171L);
        if (handleCharterComponentFitTaxiAcceptsRes) score += 5L;
        double bagExcessFeeCharterComponentFitConnectRes = VTSCharterComponentFitCalc.bagExcessFeeCharterComponentFitConnect((double) units * 2.36 + 19.5, (double) units * 3.75 + 25.0, (double) units * 3.72 + 6.3, (double) units * 1.97 + 4.9);
        score += (long) bagExcessFeeCharterComponentFitConnectRes;
        String calendarCharterComponentFitRes = VTSCharterComponentFit.calendarCharterComponentFit(807L, 0L);
        notes = notes + ("," + calendarCharterComponentFitRes);
        long luhnCharterComponentFitReferenceRes = VTSCharterComponentFit.luhnCharterComponentFitReference(units * 9L + 38L);
        score += luhnCharterComponentFitReferenceRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCharterComponentFitRes = VTSCharterComponentFit.steadyBandCharterComponentFit(units * 4L + 2L, units * 6L + 29L);
        score += steadyBandCharterComponentFitRes;
        long reactCharterComponentFitBlockAmountRes = VTSCharterComponentFitHandler.reactCharterComponentFitBlockAmount("unknown", 1827L, 1770L);
        score += reactCharterComponentFitBlockAmountRes;
        String checkCharterComponentFitRerouteNotesRes = VTSCharterComponentFitValidator.checkCharterComponentFitRerouteNotes(units * 6L + 15L, units * 3L + 3L);
        notes = notes + ("|" + checkCharterComponentFitRerouteNotesRes);
        double loadFactorPctCharterComponentFitUpliftRes = VTSCharterComponentFitCalc.loadFactorPctCharterComponentFitUplift((double) units * 2.36 + 3.1, (double) units * 2.45 + 7.3);
        score += (long) loadFactorPctCharterComponentFitUpliftRes;
        long decodeCharterComponentFitTurnRes = VTSCharterComponentFitAdapter.decodeCharterComponentFitTurn("FITTED");
        score += decodeCharterComponentFitTurnRes;
        long screenCharterComponentFitMealMaskRes = VTSCharterComponentFitValidator.screenCharterComponentFitMealMask(970L, 849L);
        score += screenCharterComponentFitMealMaskRes;
        String stampCharterComponentFitMealRes = VTSCharterComponentFitAuditHook.stampCharterComponentFitMeal("batch", "ops", 641L, 1621L);
        notes = notes + ("|" + stampCharterComponentFitMealRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterComponentFitTailRes = VTSCharterComponentFitCalc.ancillaryShareCharterComponentFitTail((double) units * 2.06 + 4.8, (double) units * 1.06 + 22.4);
        score += (long) ancillaryShareCharterComponentFitTailRes;
        String wrapCharterComponentFitRerouteRes = VTSCharterComponentFitAdapter.wrapCharterComponentFitReroute("CARGO", 1500L);
        notes = notes + ("/" + wrapCharterComponentFitRerouteRes);
        long nextOpenDayCharterComponentFitGateRes = VTSCharterComponentFitSchedule.nextOpenDayCharterComponentFitGate(units * 4L + 2L, new ArrayList<>(List.of(units * 4L + 19L, units * 4L + 5L, units * 2L + 36L)));
        score += nextOpenDayCharterComponentFitGateRes;
        String judgeCharterComponentFitConnectLadderRes = VTSCharterComponentFitPolicy.judgeCharterComponentFitConnectLadder(units * 3L + 1L, units * 7L + 9L);
        notes = notes + ("," + judgeCharterComponentFitConnectLadderRes);
        String vetCharterComponentFitDispatchNotesRes = VTSCharterComponentFitValidator.vetCharterComponentFitDispatchNotes(units * 5L + 13L, units * 9L + 27L);
        notes = notes + ("," + vetCharterComponentFitDispatchNotesRes);
        long envelopeSumCharterComponentFitGateRes = VTSCharterComponentFitAdapter.envelopeSumCharterComponentFitGate(new ArrayList<>(List.of(units * 4L + 9L, units * 9L + 19L, units * 4L + 7L, units * 3L + 29L)));
        score += envelopeSumCharterComponentFitGateRes;
        String decideCharterComponentFitUpgradeLadderRes = VTSCharterComponentFitPolicy.decideCharterComponentFitUpgradeLadder(units * 5L + 2L, units * 3L + 14L);
        notes = notes + ("|" + decideCharterComponentFitUpgradeLadderRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterComponentFitWeatherRes = VTSCharterComponentFitJob.chunkByLoadCharterComponentFitWeather(new ArrayList<>(List.of(units * 3L + 16L, units * 2L + 7L, units * 7L + 34L)), units * 8L + 7L);
        score += chunkByLoadCharterComponentFitWeatherRes.size();
        String summaryCharterComponentFitHangarRes = VTSCharterComponentFitMapper.summaryCharterComponentFitHangar("B2", units * 7L + 24L);
        notes = notes + ("," + summaryCharterComponentFitHangarRes);
        double takeoffMassKgCharterComponentFitGalleyRes = VTSCharterComponentFitCalc.takeoffMassKgCharterComponentFitGalley((double) units * 2.09 + 19.4, (double) units * 2.74 + 7.3, (double) units * 3.05 + 24.5, (double) units * 3.9 + 11.5);
        score += (long) takeoffMassKgCharterComponentFitGalleyRes;
        long checkCharterComponentFitRerouteMaskRes = VTSCharterComponentFitValidator.checkCharterComponentFitRerouteMask(units * 1L + 3L, units * 8L + 5L);
        score += checkCharterComponentFitRerouteMaskRes;
        long reactCharterComponentFitMealWeightRes = VTSCharterComponentFitHandler.reactCharterComponentFitMealWeight("unknown", units * 9L + 35L, units * 9L + 12L);
        score += reactCharterComponentFitMealWeightRes;
        String receiveCharterComponentFitTowRes = VTSCharterComponentFitHandler.receiveCharterComponentFitTow("pallet", units * 2L + 38L);
        notes = notes + ("," + receiveCharterComponentFitTowRes);
        String digestCharterComponentFitSectorRes = VTSCharterComponentFitMapper.digestCharterComponentFitSector(units * 6L + 9L, "A1");
        notes = notes + ("/" + digestCharterComponentFitSectorRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterComponentFitPaxMaskRes = VTSCharterComponentFitValidator.vetCharterComponentFitPaxMask(units * 6L + 16L, units * 3L + 23L);
        score += vetCharterComponentFitPaxMaskRes;
        String negotiateCharterComponentFitCrewRes = VTSCharterComponentFitAdapter.negotiateCharterComponentFitCrew(772L, "BLOCK");
        notes = notes + ("|" + negotiateCharterComponentFitCrewRes);
        String checkpointCharterComponentFitTurnRes = VTSCharterComponentFitAuditHook.checkpointCharterComponentFitTurn("ops", 358L);
        notes = notes + (";" + checkpointCharterComponentFitTurnRes);
        long nextRunCharterComponentFitStandRes = VTSCharterComponentFitSchedule.nextRunCharterComponentFitStand(units * 4L + 14L);
        score += nextRunCharterComponentFitStandRes;
        String digestCharterComponentFitLoungeRes = VTSCharterComponentFitMapper.digestCharterComponentFitLounge(units * 2L + 18L, "");
        notes = notes + ("/" + digestCharterComponentFitLoungeRes);
        boolean flagRepeatCharterComponentFitRes = VTSCharterComponentFit.flagRepeatCharterComponentFit(new ArrayList<>(List.of(units * 4L + 40L, units * 1L + 6L, units * 8L + 39L)), units * 8L + 37L, units * 1L + 8L);
        if (flagRepeatCharterComponentFitRes) score += 5L;
        String classifyCharterComponentFitMealLadderRes = VTSCharterComponentFitPolicy.classifyCharterComponentFitMealLadder(2089L, 2028L);
        notes = notes + ("," + classifyCharterComponentFitMealLadderRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterComponentFitUpliftRes = VTSCharterComponentFitJob.longestStreakCharterComponentFitUplift(new ArrayList<>(List.of(units * 2L + 15L, units * 4L + 21L, units * 8L + 40L, units * 6L + 37L)), units * 8L + 40L);
        score += longestStreakCharterComponentFitUpliftRes;
        long tallyCharterComponentFitUpgradeRateRes = VTSCharterComponentFit.tallyCharterComponentFitUpgradeRate(2156L);
        score += tallyCharterComponentFitUpgradeRateRes;
        double tripFuelKgCharterComponentFitSectorRes = VTSCharterComponentFitCalc.tripFuelKgCharterComponentFitSector((double) units * 2.51 + 6.3, (double) units * 0.52 + 8.6, (double) units * 0.59 + 8.6, (double) units * 3.21 + 24.0);
        score += (long) tripFuelKgCharterComponentFitSectorRes;
        String classifyCharterComponentFitTowMemberRes = VTSCharterComponentFitPolicy.classifyCharterComponentFitTowMember(888L, 2184L, false);
        notes = notes + ("," + classifyCharterComponentFitTowMemberRes);
        long absorbCharterComponentFitRerouteAmountRes = VTSCharterComponentFitHandler.absorbCharterComponentFitRerouteAmount("overhaul", units * 6L + 37L, units * 9L + 15L);
        score += absorbCharterComponentFitRerouteAmountRes;
        String snapshotCharterComponentFitCouponRes = VTSCharterComponentFitMapper.snapshotCharterComponentFitCoupon(units * 4L + 32L, "A1");
        notes = notes + ("," + snapshotCharterComponentFitCouponRes);
        long checkDigitCharterComponentFitRes = VTSCharterComponentFit.checkDigitCharterComponentFit(units * 7L + 28L);
        score += checkDigitCharterComponentFitRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long priceCharterComponentFitBlockRateRes = VTSCharterComponentFit.priceCharterComponentFitBlockRate(2735L);
        score += priceCharterComponentFitBlockRateRes;
        String trailCharterComponentFitCrewRes = VTSCharterComponentFitAuditHook.trailCharterComponentFitCrew("ops", "agent", 594L, 2892L);
        notes = notes + ("|" + trailCharterComponentFitCrewRes);
        String exportCharterComponentFitPushbackRes = VTSCharterComponentFitMapper.exportCharterComponentFitPushback("", units * 5L + 7L);
        notes = notes + ("/" + exportCharterComponentFitPushbackRes);
        long reactCharterComponentFitMileageWeightRes = VTSCharterComponentFitHandler.reactCharterComponentFitMileageWeight("remove", units * 8L + 38L, units * 8L + 22L);
        score += reactCharterComponentFitMileageWeightRes;
        long averageCharterComponentFitWeightedRes = VTSCharterComponentFit.averageCharterComponentFitWeighted(new ArrayList<>(List.of(48L, 57L, 47L)), new ArrayList<>(List.of(45L, 79L, 15L, 86L, 21L)));
        score += averageCharterComponentFitWeightedRes;
        String judgeCharterComponentFitDeiceMemberRes = VTSCharterComponentFitPolicy.judgeCharterComponentFitDeiceMember(units * 3L + 35L, units * 6L + 10L, (units % 2L) == 1L);
        notes = notes + ("," + judgeCharterComponentFitDeiceMemberRes);
        boolean isDuplicateCharterComponentFitRes = VTSCharterComponentFit.isDuplicateCharterComponentFit(new ArrayList<>(List.of(32L, 58L, 6L, 76L, 5L)), 1308L, 2845L);
        if (isDuplicateCharterComponentFitRes) score += 4L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterComponentFitUpgradeRes = VTSCharterComponentFitJob.spreadOfCharterComponentFitUpgrade(new ArrayList<>(List.of(21L, 89L, 65L, 63L)));
        score += spreadOfCharterComponentFitUpgradeRes;
        long collapseRepeatsCharterComponentFitLoungeRes = VTSCharterComponentFitJob.collapseRepeatsCharterComponentFitLounge(new ArrayList<>(List.of(units * 4L + 28L, units * 1L + 21L, units * 2L + 15L, units * 1L + 1L)));
        score += collapseRepeatsCharterComponentFitLoungeRes;
        long checkCharterComponentFitDispatchErrorsRes = VTSCharterComponentFitValidator.checkCharterComponentFitDispatchErrors(units * 2L + 6L, units * 7L + 33L);
        score += checkCharterComponentFitDispatchErrorsRes;
        long apportionCharterComponentFitRes = VTSCharterComponentFit.apportionCharterComponentFit(852L, 438L, 1087L);
        score += apportionCharterComponentFitRes;
        String wrapCharterComponentFitRerouteCargoRes = VTSCharterComponentFitAdapter.wrapCharterComponentFitRerouteCargo("FITTED", units * 1L + 20L);
        notes = notes + ("/" + wrapCharterComponentFitRerouteCargoRes);
        List<Long> tallyBandsCharterComponentFitHangarRes = VTSCharterComponentFitJob.tallyBandsCharterComponentFitHangar(new ArrayList<>(List.of(units * 7L + 38L, units * 3L + 17L, units * 3L + 26L)));
        score += tallyBandsCharterComponentFitHangarRes.size();
        String viewCharterComponentFitCabinRes = VTSCharterComponentFitMapper.viewCharterComponentFitCabin("A1", units * 2L + 12L);
        notes = notes + ("," + viewCharterComponentFitCabinRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterComponentFitPaxRes = VTSCharterComponentFitAdapter.negotiateCharterComponentFitPax(2763L, "APRON");
        notes = notes + ("/" + negotiateCharterComponentFitPaxRes);
        boolean isDueCharterComponentFitUpliftRes = VTSCharterComponentFitSchedule.isDueCharterComponentFitUplift(units * 9L + 23L, units * 2L + 17L, units * 3L + 7L);
        if (isDueCharterComponentFitUpliftRes) score += 6L;
        long netDifferenceCharterComponentFitRes = VTSCharterComponentFit.netDifferenceCharterComponentFit(new ArrayList<>(List.of(units * 8L + 2L, units * 9L + 8L, units * 2L + 2L, units * 6L + 13L)), new ArrayList<>(List.of(units * 2L + 23L, units * 3L + 22L, units * 9L + 5L, units * 3L + 19L)), units * 7L + 28L);
        score += netDifferenceCharterComponentFitRes;
        String screenCharterComponentFitHangarVerdictRes = VTSCharterComponentFitValidator.screenCharterComponentFitHangarVerdict(units * 5L + 16L, units * 6L + 13L);
        notes = notes + ("," + screenCharterComponentFitHangarVerdictRes);
        String absorbCharterComponentFitPalletStrictRes = VTSCharterComponentFitHandler.absorbCharterComponentFitPalletStrict("remove", 248L, 33L);
        notes = notes + ("|" + absorbCharterComponentFitPalletStrictRes);
        String negotiateCharterComponentFitDeiceRes = VTSCharterComponentFitAdapter.negotiateCharterComponentFitDeice(1921L, "RADAR");
        notes = notes + ("/" + negotiateCharterComponentFitDeiceRes);
        long longestStreakCharterComponentFitMileageRes = VTSCharterComponentFitJob.longestStreakCharterComponentFitMileage(new ArrayList<>(List.of(31L, 76L, 81L, 23L, 81L)), 146L);
        score += longestStreakCharterComponentFitMileageRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterComponentFitSlotRes = VTSCharterComponentFitMapper.digestCharterComponentFitSlot(units * 9L + 40L, "A1");
        notes = notes + ("|" + digestCharterComponentFitSlotRes);
        boolean enforceCharterComponentFitLimitRes = VTSCharterComponentFit.enforceCharterComponentFitLimit(25.6, 63.6, 112.7);
        if (enforceCharterComponentFitLimitRes) score += 9L;
        long nextRunCharterComponentFitFareRes = VTSCharterComponentFitSchedule.nextRunCharterComponentFitFare(754L);
        score += nextRunCharterComponentFitFareRes;
        long collapseRepeatsCharterComponentFitLoadRes = VTSCharterComponentFitJob.collapseRepeatsCharterComponentFitLoad(new ArrayList<>(List.of(units * 8L + 9L, units * 1L + 40L, units * 4L + 37L, units * 1L + 27L)));
        score += collapseRepeatsCharterComponentFitLoadRes;
        String viewCharterComponentFitMealRes = VTSCharterComponentFitMapper.viewCharterComponentFitMeal(units * 5L + 15L, "");
        notes = notes + ("," + viewCharterComponentFitMealRes);
        long delayCharterComponentFitRetryRes = VTSCharterComponentFit.delayCharterComponentFitRetry(19L, 409L, 428L);
        score += delayCharterComponentFitRetryRes;
        long nextRunCharterComponentFitTaxiRes = VTSCharterComponentFitSchedule.nextRunCharterComponentFitTaxi(2796L);
        score += nextRunCharterComponentFitTaxiRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterComponentFitSlottingRes = VTSCharterComponentFitJob.batchCountCharterComponentFitSlotting(new ArrayList<>(List.of(83L, 76L, 49L, 38L)), 1753L);
        score += batchCountCharterComponentFitSlottingRes;
        long accrueLateCharterComponentFitRes = VTSCharterComponentFit.accrueLateCharterComponentFit(1341L, 2361L);
        score += accrueLateCharterComponentFitRes;
        String summaryCharterComponentFitSectorRes = VTSCharterComponentFitMapper.summaryCharterComponentFitSector("", units * 2L + 18L);
        notes = notes + ("|" + summaryCharterComponentFitSectorRes);
        double delayCompensationCharterComponentFitTailRes = VTSCharterComponentFitCalc.delayCompensationCharterComponentFitTail((double) units * 3.73 + 19.7, (double) units * 0.51 + 25.0, (double) units * 1.38 + 23.0, (double) units * 3.47 + 8.4, (double) units * 3.72 + 9.6);
        score += (long) delayCompensationCharterComponentFitTailRes;
        List<Long> tallyBandsCharterComponentFitMealRes = VTSCharterComponentFitJob.tallyBandsCharterComponentFitMeal(new ArrayList<>(List.of(units * 6L + 5L, units * 5L + 2L, units * 8L + 31L)));
        score += tallyBandsCharterComponentFitMealRes.size();
        long rankCharterComponentFitRes = VTSCharterComponentFit.rankCharterComponentFit(units * 2L + 15L, units * 8L + 8L, units * 3L + 38L, (units % 2L) == 0L);
        score += rankCharterComponentFitRes;
        List<Long> chunkByLoadCharterComponentFitDispatchRes = VTSCharterComponentFitJob.chunkByLoadCharterComponentFitDispatch(new ArrayList<>(List.of(units * 8L + 34L, units * 2L + 34L, units * 6L + 36L, units * 3L + 32L, units * 8L + 38L)), units * 1L + 15L);
        score += chunkByLoadCharterComponentFitDispatchRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterComponentFitWeatherLadderRes = VTSCharterComponentFitPolicy.rateCharterComponentFitWeatherLadder(units * 4L + 23L, units * 5L + 2L);
        notes = notes + ("," + rateCharterComponentFitWeatherLadderRes);
        boolean screenCharterComponentFitDispatchOkRes = VTSCharterComponentFitValidator.screenCharterComponentFitDispatchOk(477L, 1315L);
        if (screenCharterComponentFitDispatchOkRes) score += 9L;
        long runningBalanceCharterComponentFitStandRes = VTSCharterComponentFitJob.runningBalanceCharterComponentFitStand(new ArrayList<>(List.of(75L, 3L, 24L, 32L, 68L)), 2656L);
        score += runningBalanceCharterComponentFitStandRes;
        long trimmedAverageCharterComponentFitRes = VTSCharterComponentFit.trimmedAverageCharterComponentFit(new ArrayList<>(List.of(34L, 79L, 30L, 63L)), new ArrayList<>(List.of(82L, 16L, 35L)));
        score += trimmedAverageCharterComponentFitRes;
        long checkCharterComponentFitFuelErrorsRes = VTSCharterComponentFitValidator.checkCharterComponentFitFuelErrors(1906L, 1477L);
        score += checkCharterComponentFitFuelErrorsRes;
        long freeUnitCharterComponentFitRes = VTSCharterComponentFit.freeUnitCharterComponentFit(units * 8L + 26L, units * 1L + 34L);
        score += freeUnitCharterComponentFitRes;
        String routeCharterComponentFitMealRes = VTSCharterComponentFitPolicy.routeCharterComponentFitMeal(units * 5L + 8L, units * 9L + 26L, units * 4L + 25L);
        notes = notes + ("|" + routeCharterComponentFitMealRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterComponentFitBlockRes = VTSCharterComponentFitAdapter.negotiateCharterComponentFitBlock(2280L, "REMOVED");
        notes = notes + ("|" + negotiateCharterComponentFitBlockRes);
        long vetCharterComponentFitDeiceErrorsHoldRes = VTSCharterComponentFitValidator.vetCharterComponentFitDeiceErrorsHold(761L, 2746L);
        score += vetCharterComponentFitDeiceErrorsHoldRes;
        boolean isDueCharterComponentFitTaxiRes = VTSCharterComponentFitSchedule.isDueCharterComponentFitTaxi(103L, 2663L, 163L);
        if (isDueCharterComponentFitTaxiRes) score += 7L;
        long weighCharterComponentFitPriorityRes = VTSCharterComponentFit.weighCharterComponentFitPriority(1904L, 2693L, 615L, false);
        score += weighCharterComponentFitPriorityRes;
        List<Long> chunkByLoadCharterComponentFitBagRes = VTSCharterComponentFitJob.chunkByLoadCharterComponentFitBag(new ArrayList<>(List.of(units * 6L + 4L, units * 5L + 32L, units * 1L + 34L, units * 5L + 25L)), units * 1L + 18L);
        score += chunkByLoadCharterComponentFitBagRes.size();
        String exportCharterComponentFitTaxiRes = VTSCharterComponentFitMapper.exportCharterComponentFitTaxi("B2", units * 3L + 22L);
        notes = notes + ("," + exportCharterComponentFitTaxiRes);
        String gradeCharterComponentFitCrewTreeRes = VTSCharterComponentFitPolicy.gradeCharterComponentFitCrewTree(units * 7L + 31L, units * 2L + 29L, units * 4L + 32L);
        notes = notes + (";" + gradeCharterComponentFitCrewTreeRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterComponentFitPushbackTreeRes = VTSCharterComponentFitPolicy.rateCharterComponentFitPushbackTree(units * 6L + 9L, units * 9L + 27L, units * 3L + 36L);
        notes = notes + ("|" + rateCharterComponentFitPushbackTreeRes);
        long envelopeSumCharterComponentFitCabinRes = VTSCharterComponentFitAdapter.envelopeSumCharterComponentFitCabin(new ArrayList<>(List.of(units * 3L + 21L, units * 9L + 3L, units * 7L + 32L)));
        score += envelopeSumCharterComponentFitCabinRes;
        long nextOpenDayCharterComponentFitPushbackRes = VTSCharterComponentFitSchedule.nextOpenDayCharterComponentFitPushback(units * 5L + 35L, new ArrayList<>(List.of(units * 9L + 23L, units * 7L + 27L, units * 4L + 32L, units * 7L + 28L)));
        score += nextOpenDayCharterComponentFitPushbackRes;
        long sampledSumCharterComponentFitLoungeRes = VTSCharterComponentFitJob.sampledSumCharterComponentFitLounge(new ArrayList<>(List.of(units * 8L + 16L, units * 8L + 6L, units * 1L + 3L, units * 3L + 36L)));
        score += sampledSumCharterComponentFitLoungeRes;
        String slotForCharterComponentFitRes = VTSCharterComponentFit.slotForCharterComponentFit(units * 3L + 17L, units * 3L + 19L);
        notes = notes + ("," + slotForCharterComponentFitRes);
        boolean screenCharterComponentFitSlottingOkRes = VTSCharterComponentFitValidator.screenCharterComponentFitSlottingOk(1469L, 1750L);
        if (screenCharterComponentFitSlottingOkRes) score += 3L;
        String summaryCharterComponentFitWeatherRes = VTSCharterComponentFitMapper.summaryCharterComponentFitWeather(units * 9L + 20L, "A1");
        notes = notes + ("|" + summaryCharterComponentFitWeatherRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalCharterComponentFitRes = VTSCharterComponentFit.routeApprovalCharterComponentFit(310L, 2097L);
        score += routeApprovalCharterComponentFitRes;
        boolean reactCharterComponentFitHangarAcceptsRes = VTSCharterComponentFitHandler.reactCharterComponentFitHangarAccepts("unknown", 1281L, 1817L);
        if (reactCharterComponentFitHangarAcceptsRes) score += 7L;
        long decodeCharterComponentFitBagRes = VTSCharterComponentFitAdapter.decodeCharterComponentFitBag("LOAD");
        score += decodeCharterComponentFitBagRes;
        String judgeCharterComponentFitPalletScoreRes = VTSCharterComponentFitPolicy.judgeCharterComponentFitPalletScore(units * 1L + 27L, units * 1L + 24L, units * 1L + 18L);
        notes = notes + ("/" + judgeCharterComponentFitPalletScoreRes);
        String routeCharterComponentFitStandTreeRes = VTSCharterComponentFitPolicy.routeCharterComponentFitStandTree(320L, 2926L, 1764L);
        notes = notes + (";" + routeCharterComponentFitStandTreeRes);
        long missedRunsCharterComponentFitKioskRes = VTSCharterComponentFitSchedule.missedRunsCharterComponentFitKiosk(units * 6L + 29L, units * 5L + 19L);
        score += missedRunsCharterComponentFitKioskRes;
        long forecastCharterComponentFitRecentRes = VTSCharterComponentFit.forecastCharterComponentFitRecent(new ArrayList<>(List.of(51L, 52L, 3L, 24L)));
        score += forecastCharterComponentFitRecentRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterComponentFitUpliftRes = VTSCharterComponentFitCalc.ancillaryShareCharterComponentFitUplift((double) units * 1.76 + 12.3, (double) units * 0.55 + 7.2);
        score += (long) ancillaryShareCharterComponentFitUpliftRes;
        long absorbCharterComponentFitLoungeAmountRes = VTSCharterComponentFitHandler.absorbCharterComponentFitLoungeAmount("tail", units * 6L + 37L, units * 2L + 26L);
        score += absorbCharterComponentFitLoungeAmountRes;
        long collapseRepeatsCharterComponentFitMileageRes = VTSCharterComponentFitJob.collapseRepeatsCharterComponentFitMileage(new ArrayList<>(List.of(units * 8L + 17L, units * 1L + 8L, units * 6L + 39L)));
        score += collapseRepeatsCharterComponentFitMileageRes;
        long trendCharterComponentFitOutlookRes = VTSCharterComponentFit.trendCharterComponentFitOutlook(new ArrayList<>(List.of(53L, 24L, 22L, 33L)), 1785L);
        score += trendCharterComponentFitOutlookRes;
        boolean screenCharterComponentFitTaxiOkRes = VTSCharterComponentFitValidator.screenCharterComponentFitTaxiOk(302L, 513L);
        if (screenCharterComponentFitTaxiOkRes) score += 2L;
        long missedRunsCharterComponentFitPaxRes = VTSCharterComponentFitSchedule.missedRunsCharterComponentFitPax(units * 2L + 33L, units * 4L + 28L);
        score += missedRunsCharterComponentFitPaxRes;
        long longestStreakCharterComponentFitFareRes = VTSCharterComponentFitJob.longestStreakCharterComponentFitFare(new ArrayList<>(List.of(70L, 81L, 58L, 24L, 17L)), 1354L);
        score += longestStreakCharterComponentFitFareRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateCharterComponentFitDaysRes = VTSCharterComponentFit.prorateCharterComponentFitDays(1833L, 2972L, 1484L);
        score += prorateCharterComponentFitDaysRes;
        String severityCharterComponentFitGateRes = VTSCharterComponentFitAuditHook.severityCharterComponentFitGate(caseId + "-b", units * 8L + 10L, units * 7L + 27L);
        notes = notes + ("/" + severityCharterComponentFitGateRes);
        String wrapCharterComponentFitCabinRes = VTSCharterComponentFitAdapter.wrapCharterComponentFitCabin("CREW", 2614L);
        notes = notes + ("," + wrapCharterComponentFitCabinRes);
        long batchCountCharterComponentFitKioskRes = VTSCharterComponentFitJob.batchCountCharterComponentFitKiosk(new ArrayList<>(List.of(27L, 63L, 36L, 58L)), 218L);
        score += batchCountCharterComponentFitKioskRes;
        long screenCharterComponentFitLoadErrorsRes = VTSCharterComponentFitValidator.screenCharterComponentFitLoadErrors(units * 8L + 12L, units * 9L + 18L);
        score += screenCharterComponentFitLoadErrorsRes;
        long weighCharterComponentFitAgingRes = VTSCharterComponentFit.weighCharterComponentFitAging(units * 9L + 10L, units * 7L + 16L);
        score += weighCharterComponentFitAgingRes;
        double takeoffMassKgCharterComponentFitLoungeRes = VTSCharterComponentFitCalc.takeoffMassKgCharterComponentFitLounge((double) units * 0.65 + 13.2, (double) units * 2.71 + 10.0, (double) units * 3.63 + 27.2, (double) units * 0.97 + 11.8);
        score += (long) takeoffMassKgCharterComponentFitLoungeRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterComponentFitMealRes = VTSCharterComponentFitAdapter.envelopeSumCharterComponentFitMeal(new ArrayList<>(List.of(units * 4L + 1L, units * 6L + 9L, units * 5L + 37L)));
        score += envelopeSumCharterComponentFitMealRes;
        boolean receiveCharterComponentFitCargoAcceptsRes = VTSCharterComponentFitHandler.receiveCharterComponentFitCargoAccepts("remove", units * 5L + 3L, units * 8L + 32L);
        if (receiveCharterComponentFitCargoAcceptsRes) score += 1L;
        boolean checkWindowCharterComponentFitRes = VTSCharterComponentFit.checkWindowCharterComponentFit(2762L, 1788L, 2668L);
        if (checkWindowCharterComponentFitRes) score += 6L;
        String judgeCharterComponentFitSlotTreeRes = VTSCharterComponentFitPolicy.judgeCharterComponentFitSlotTree(units * 8L + 18L, units * 6L + 35L, units * 5L + 10L);
        notes = notes + ("/" + judgeCharterComponentFitSlotTreeRes);
        String respondCharterComponentFitRadarStrictRes = VTSCharterComponentFitHandler.respondCharterComponentFitRadarStrict("fit", 1860L, 10L);
        notes = notes + ("|" + respondCharterComponentFitRadarStrictRes);
        long envelopeSumCharterComponentFitDispatchRes = VTSCharterComponentFitAdapter.envelopeSumCharterComponentFitDispatch(new ArrayList<>(List.of(units * 8L + 22L, units * 8L + 28L, units * 2L + 23L, units * 4L + 31L)));
        score += envelopeSumCharterComponentFitDispatchRes;
        long sampledSumCharterComponentFitHangarRes = VTSCharterComponentFitJob.sampledSumCharterComponentFitHangar(new ArrayList<>(List.of(units * 5L + 36L, units * 8L + 12L, units * 2L + 5L)));
        score += sampledSumCharterComponentFitHangarRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterComponentFitRes = VTSCharterComponentFit.trailCharterComponentFit("desk", "ops", 188L, 1817L);
        notes = notes + ("|" + trailCharterComponentFitRes);
        String trailCharterComponentFitUpliftRes = VTSCharterComponentFitAuditHook.trailCharterComponentFitUplift(caseId + "-b", caseId + "-d", units * 3L + 40L, units * 6L + 11L);
        notes = notes + ("/" + trailCharterComponentFitUpliftRes);
        String gradeCharterComponentFitHangarRes = VTSCharterComponentFitPolicy.gradeCharterComponentFitHangar(units * 7L + 16L, units * 9L + 11L, units * 8L + 19L);
        notes = notes + ("|" + gradeCharterComponentFitHangarRes);
        long envelopeSumCharterComponentFitBeltRes = VTSCharterComponentFitAdapter.envelopeSumCharterComponentFitBelt(new ArrayList<>(List.of(units * 1L + 21L, units * 6L + 37L, units * 3L + 2L)));
        score += envelopeSumCharterComponentFitBeltRes;
        boolean withinLimitCharterComponentFitRes = VTSCharterComponentFit.withinLimitCharterComponentFit((double) units * 1.09 + 20.7, (double) units * 2.42 + 15.6, (double) units * 2.71 + 27.2);
        if (withinLimitCharterComponentFitRes) score += 5L;
        String viewCharterComponentFitRerouteRes = VTSCharterComponentFitMapper.viewCharterComponentFitReroute("B2", units * 4L + 25L);
        notes = notes + ("," + viewCharterComponentFitRerouteRes);
        String checkpointCharterComponentFitConnectRes = VTSCharterComponentFitAuditHook.checkpointCharterComponentFitConnect("desk", 1186L);
        notes = notes + ("/" + checkpointCharterComponentFitConnectRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateCharterComponentFitTwinRes = VTSCharterComponentFit.locateCharterComponentFitTwin(new ArrayList<>(List.of(79L, 70L, 2L, 3L, 33L)), 429L, 2989L);
        score += locateCharterComponentFitTwinRes;
        double bagExcessFeeCharterComponentFitMealRes = VTSCharterComponentFitCalc.bagExcessFeeCharterComponentFitMeal((double) units * 2.19 + 21.5, (double) units * 2.19 + 21.0, (double) units * 0.97 + 14.5, (double) units * 1.38 + 25.0);
        score += (long) bagExcessFeeCharterComponentFitMealRes;
        List<Long> tallyBandsCharterComponentFitWeatherRes = VTSCharterComponentFitJob.tallyBandsCharterComponentFitWeather(new ArrayList<>(List.of(units * 9L + 35L, units * 6L + 29L, units * 2L + 23L)));
        score += tallyBandsCharterComponentFitWeatherRes.size();
        String routeCharterComponentFitWeatherTreeRes = VTSCharterComponentFitPolicy.routeCharterComponentFitWeatherTree(1290L, 2843L, 2161L);
        notes = notes + ("|" + routeCharterComponentFitWeatherTreeRes);
        long nextRunCharterComponentFitBagRes = VTSCharterComponentFitSchedule.nextRunCharterComponentFitBag(units * 8L + 22L);
        score += nextRunCharterComponentFitBagRes;
        double takeoffMassKgCharterComponentFitBlockRes = VTSCharterComponentFitCalc.takeoffMassKgCharterComponentFitBlock((double) units * 3.44 + 9.6, (double) units * 1.79 + 25.0, (double) units * 3.27 + 28.9, (double) units * 0.61 + 25.4);
        score += (long) takeoffMassKgCharterComponentFitBlockRes;
        long handleCharterComponentFitPaxWeightRes = VTSCharterComponentFitHandler.handleCharterComponentFitPaxWeight("remove", 1382L, 938L);
        score += handleCharterComponentFitPaxWeightRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterComponentFitConnectRes = VTSCharterComponentFitJob.spreadOfCharterComponentFitConnect(new ArrayList<>(List.of(units * 2L + 2L, units * 5L + 33L, units * 5L + 33L, units * 7L + 12L)));
        score += spreadOfCharterComponentFitConnectRes;
        double deiceFluidLitresCharterComponentFitLoungeRes = VTSCharterComponentFitCalc.deiceFluidLitresCharterComponentFitLounge((double) units * 1.04 + 27.8, (double) units * 3.97 + 7.6, (double) units * 1.23 + 27.1);
        score += (long) deiceFluidLitresCharterComponentFitLoungeRes;
        double tripFuelKgCharterComponentFitHoldRes = VTSCharterComponentFitCalc.tripFuelKgCharterComponentFitHold((double) units * 2.93 + 25.0, (double) units * 3.14 + 16.1, (double) units * 1.54 + 17.8, (double) units * 3.04 + 1.4);
        score += (long) tripFuelKgCharterComponentFitHoldRes;
        double delayCompensationCharterComponentFitBlockRes = VTSCharterComponentFitCalc.delayCompensationCharterComponentFitBlock((double) units * 1.26 + 8.1, (double) units * 0.65 + 29.0, (double) units * 2.31 + 29.2, (double) units * 2.01 + 19.6, (double) units * 1.55 + 22.2);
        score += (long) delayCompensationCharterComponentFitBlockRes;
        long batchCountCharterComponentFitGateRes = VTSCharterComponentFitJob.batchCountCharterComponentFitGate(new ArrayList<>(List.of(65L, 25L, 41L, 88L)), 19L);
        score += batchCountCharterComponentFitGateRes;
        long decayedCharterComponentFitBalanceRes = VTSCharterComponentFit.decayedCharterComponentFitBalance(2800L, 2392L);
        score += decayedCharterComponentFitBalanceRes;
        String rateCharterComponentFitTaxiRes = VTSCharterComponentFitPolicy.rateCharterComponentFitTaxi(2093L, 559L, 1405L);
        notes = notes + ("," + rateCharterComponentFitTaxiRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterComponentFitDeiceErrorsRes = VTSCharterComponentFitValidator.vetCharterComponentFitDeiceErrors(units * 2L + 27L, units * 7L + 12L);
        score += vetCharterComponentFitDeiceErrorsRes;
        String inspectCharterComponentFitHangarVerdictRes = VTSCharterComponentFitValidator.inspectCharterComponentFitHangarVerdict(145L, 1968L);
        notes = notes + ("/" + inspectCharterComponentFitHangarVerdictRes);
        String windowNowCharterComponentFitStandRes = VTSCharterComponentFitSchedule.windowNowCharterComponentFitStand(units * 3L + 37L, units * 8L + 2L);
        notes = notes + (";" + windowNowCharterComponentFitStandRes);
        double crewDutyHoursCharterComponentFitSlotRes = VTSCharterComponentFitCalc.crewDutyHoursCharterComponentFitSlot((double) units * 2.37 + 26.1, (double) units * 1.31 + 26.5, (double) units * 2.79 + 27.3);
        score += (long) crewDutyHoursCharterComponentFitSlotRes;
        long runningBalanceCharterComponentFitTowRes = VTSCharterComponentFitJob.runningBalanceCharterComponentFitTow(new ArrayList<>(List.of(81L, 6L, 82L)), 1792L);
        score += runningBalanceCharterComponentFitTowRes;
        String severityCharterComponentFitHangarRes = VTSCharterComponentFitAuditHook.severityCharterComponentFitHangar("batch", 412L, 432L);
        notes = notes + ("," + severityCharterComponentFitHangarRes);
        List<Long> allocateCharterComponentFitRes = VTSCharterComponentFit.allocateCharterComponentFit(1490L, new ArrayList<>(List.of(61L, 12L, 21L, 35L, 87L)));
        score += allocateCharterComponentFitRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterComponentFitCouponErrorsRes = VTSCharterComponentFitValidator.screenCharterComponentFitCouponErrors(units * 5L + 7L, units * 1L + 29L);
        score += screenCharterComponentFitCouponErrorsRes;
        String validateCharterComponentFitCouponNotesRes = VTSCharterComponentFitValidator.validateCharterComponentFitCouponNotes(59L, 1315L);
        notes = notes + ("," + validateCharterComponentFitCouponNotesRes);
        List<Long> apportionCharterComponentFitLinesRes = VTSCharterComponentFit.apportionCharterComponentFitLines(1718L, new ArrayList<>(List.of(29L, 44L, 21L, 72L)));
        score += apportionCharterComponentFitLinesRes.size();
        long runningBalanceCharterComponentFitTurnRes = VTSCharterComponentFitJob.runningBalanceCharterComponentFitTurn(new ArrayList<>(List.of(61L, 18L, 68L, 23L)), 2500L);
        score += runningBalanceCharterComponentFitTurnRes;
        double loadFactorPctCharterComponentFitUpgradeRes = VTSCharterComponentFitCalc.loadFactorPctCharterComponentFitUpgrade((double) units * 2.41 + 19.1, (double) units * 1.74 + 9.0);
        score += (long) loadFactorPctCharterComponentFitUpgradeRes;
        long compoundCharterComponentFitPenaltyRes = VTSCharterComponentFit.compoundCharterComponentFitPenalty(1726L, 393L);
        score += compoundCharterComponentFitPenaltyRes;
        long approvalForCharterComponentFitRes = VTSCharterComponentFit.approvalForCharterComponentFit(units * 9L + 21L, units * 2L + 1L);
        score += approvalForCharterComponentFitRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterComponentFit review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterComponentFitRampLadderRes = VTSCharterComponentFitPolicy.judgeCharterComponentFitRampLadder(2623L, 2029L);
        notes = notes + ("/" + judgeCharterComponentFitRampLadderRes);
        String severityCharterComponentFitSlotRes = VTSCharterComponentFitAuditHook.severityCharterComponentFitSlot("desk", 2756L, 1540L);
        notes = notes + ("/" + severityCharterComponentFitSlotRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterComponentFit(String caseId, long units) {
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
