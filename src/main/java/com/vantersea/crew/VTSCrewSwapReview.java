package com.vantersea.crew;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CrewSwap: runs every rule and layer of the entity in steps. */
public final class VTSCrewSwapReview {
    private VTSCrewSwapReview() {}

    // CrewSwap review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCrewSwapManifestRes = VTSCrewSwapPolicy.decideCrewSwapManifest(1848L, 1884L, 79L);
        notes = notes + ("," + decideCrewSwapManifestRes);
        double deiceFluidLitresCrewSwapManifestRes = VTSCrewSwapCalc.deiceFluidLitresCrewSwapManifest((double) units * 3.85 + 20.2, (double) units * 3.21 + 8.8, (double) units * 3.92 + 20.7);
        score += (long) deiceFluidLitresCrewSwapManifestRes;
        long collapseRepeatsCrewSwapPaxRes = VTSCrewSwapJob.collapseRepeatsCrewSwapPax(new ArrayList<>(List.of(units * 2L + 37L, units * 9L + 24L, units * 4L + 27L)));
        score += collapseRepeatsCrewSwapPaxRes;
        long missedRunsCrewSwapCouponRes = VTSCrewSwapSchedule.missedRunsCrewSwapCoupon(1609L, 741L);
        score += missedRunsCrewSwapCouponRes;
        String windowNowCrewSwapGateRes = VTSCrewSwapSchedule.windowNowCrewSwapGate(2425L, 2289L);
        notes = notes + (";" + windowNowCrewSwapGateRes);
        String validateCrewSwapGateNotesRes = VTSCrewSwapValidator.validateCrewSwapGateNotes(2567L, 2715L);
        notes = notes + ("|" + validateCrewSwapGateNotesRes);
        long runningBalanceCrewSwapTaxiRes = VTSCrewSwapJob.runningBalanceCrewSwapTaxi(new ArrayList<>(List.of(units * 1L + 28L, units * 8L + 2L, units * 3L + 28L)), units * 6L + 40L);
        score += runningBalanceCrewSwapTaxiRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateCrewSwapDaysRes = VTSCrewSwap.prorateCrewSwapDays(units * 7L + 32L, units * 8L + 10L, units * 3L + 11L);
        score += prorateCrewSwapDaysRes;
        String respondCrewSwapBoardingStrictRes = VTSCrewSwapHandler.respondCrewSwapBoardingStrict("approve", 67L, 28L);
        notes = notes + ("|" + respondCrewSwapBoardingStrictRes);
        String settledStateCrewSwapRes = VTSCrewSwap.settledStateCrewSwap(new ArrayList<>(List.of(units * 6L + 37L, units * 5L + 26L, units * 7L + 17L)));
        notes = notes + ("|" + settledStateCrewSwapRes);
        long longestStreakCrewSwapSlotRes = VTSCrewSwapJob.longestStreakCrewSwapSlot(new ArrayList<>(List.of(11L, 78L, 4L, 70L)), 359L);
        score += longestStreakCrewSwapSlotRes;
        long spreadOfCrewSwapLoungeRes = VTSCrewSwapJob.spreadOfCrewSwapLounge(new ArrayList<>(List.of(units * 4L + 36L, units * 3L + 39L, units * 5L + 3L, units * 4L + 37L, units * 2L + 39L)));
        score += spreadOfCrewSwapLoungeRes;
        boolean screenCrewSwapPalletRes = VTSCrewSwapValidator.screenCrewSwapPallet(1558L, 91L);
        if (screenCrewSwapPalletRes) score += 7L;
        List<Long> chunkByLoadCrewSwapTaxiRes = VTSCrewSwapJob.chunkByLoadCrewSwapTaxi(new ArrayList<>(List.of(30L, 50L, 49L, 16L)), 2751L);
        score += chunkByLoadCrewSwapTaxiRes.size();
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCrewSwapRes = VTSCrewSwap.escalateCrewSwap(2815L, 1204L);
        score += escalateCrewSwapRes;
        String receiveCrewSwapDeiceStrictRes = VTSCrewSwapHandler.receiveCrewSwapDeiceStrict("approve", 1777L, 48L);
        notes = notes + (";" + receiveCrewSwapDeiceStrictRes);
        String rateCrewSwapPushbackLadderRes = VTSCrewSwapPolicy.rateCrewSwapPushbackLadder(units * 6L + 23L, units * 9L + 16L);
        notes = notes + ("," + rateCrewSwapPushbackLadderRes);
        String trailCrewSwapRampRes = VTSCrewSwapAuditHook.trailCrewSwapRamp(caseId + "-c", caseId + "-a", units * 9L + 33L, units * 6L + 17L);
        notes = notes + ("," + trailCrewSwapRampRes);
        boolean validateCrewSwapRampOkRes = VTSCrewSwapValidator.validateCrewSwapRampOk(units * 8L + 24L, units * 8L + 28L);
        if (validateCrewSwapRampOkRes) score += 7L;
        String digestCrewSwapTaxiRes = VTSCrewSwapMapper.digestCrewSwapTaxi(units * 7L + 1L, units * 9L + 15L, units * 6L + 25L);
        notes = notes + ("," + digestCrewSwapTaxiRes);
        String decideCrewSwapHangarMemberRes = VTSCrewSwapPolicy.decideCrewSwapHangarMember(2953L, 366L, false);
        notes = notes + ("|" + decideCrewSwapHangarMemberRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCrewSwapCargoRes = VTSCrewSwapHandler.handleCrewSwapCargo("hold", units * 2L + 30L);
        notes = notes + ("/" + handleCrewSwapCargoRes);
        long decodeCrewSwapWeatherRes = VTSCrewSwapAdapter.decodeCrewSwapWeather("MILEAGE");
        score += decodeCrewSwapWeatherRes;
        long nearestCrewSwapPointRes = VTSCrewSwap.nearestCrewSwapPoint(units * 8L + 18L, new ArrayList<>(List.of(units * 8L + 2L, units * 2L + 7L, units * 4L + 32L)));
        score += nearestCrewSwapPointRes;
        long collapseRepeatsCrewSwapDeiceRes = VTSCrewSwapJob.collapseRepeatsCrewSwapDeice(new ArrayList<>(List.of(units * 7L + 40L, units * 1L + 13L, units * 6L + 18L, units * 9L + 40L)));
        score += collapseRepeatsCrewSwapDeiceRes;
        boolean isDueCrewSwapTurnRes = VTSCrewSwapSchedule.isDueCrewSwapTurn(928L, 1940L, 719L);
        if (isDueCrewSwapTurnRes) score += 9L;
        List<Long> tallyBandsCrewSwapTaxiRes = VTSCrewSwapJob.tallyBandsCrewSwapTaxi(new ArrayList<>(List.of(units * 8L + 37L, units * 9L + 15L, units * 4L + 32L, units * 1L + 6L)));
        score += tallyBandsCrewSwapTaxiRes.size();
        long nextOpenDayCrewSwapSectorRes = VTSCrewSwapSchedule.nextOpenDayCrewSwapSector(units * 2L + 2L, new ArrayList<>(List.of(units * 7L + 27L, units * 5L + 8L, units * 1L + 19L, units * 8L + 1L)));
        score += nextOpenDayCrewSwapSectorRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCrewSwapCargoRes = VTSCrewSwapJob.collapseRepeatsCrewSwapCargo(new ArrayList<>(List.of(units * 5L + 33L, units * 7L + 30L, units * 9L + 34L, units * 3L + 8L)));
        score += collapseRepeatsCrewSwapCargoRes;
        long rankCrewSwapRes = VTSCrewSwap.rankCrewSwap(818L, 1521L, 338L, false);
        score += rankCrewSwapRes;
        long roundedPriceCrewSwapRes = VTSCrewSwap.roundedPriceCrewSwap(units * 4L + 4L, units * 6L + 23L, (units % 2L) == 1L);
        score += roundedPriceCrewSwapRes;
        long netDifferenceCrewSwapRes = VTSCrewSwap.netDifferenceCrewSwap(new ArrayList<>(List.of(58L, 2L, 32L)), new ArrayList<>(List.of(84L, 19L, 63L)), 208L);
        score += netDifferenceCrewSwapRes;
        String gradeCrewSwapBlockLadderRes = VTSCrewSwapPolicy.gradeCrewSwapBlockLadder(units * 7L + 34L, units * 5L + 21L);
        notes = notes + ("/" + gradeCrewSwapBlockLadderRes);
        long priceCrewSwapLoadRateRes = VTSCrewSwap.priceCrewSwapLoadRate(units * 1L + 25L);
        score += priceCrewSwapLoadRateRes;
        String validateCrewSwapBoardingNotesRes = VTSCrewSwapValidator.validateCrewSwapBoardingNotes(units * 7L + 26L, units * 4L + 31L);
        notes = notes + (";" + validateCrewSwapBoardingNotesRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCrewSwapRadarScoreMileageRes = VTSCrewSwapPolicy.judgeCrewSwapRadarScoreMileage(2535L, 2325L, 2437L);
        notes = notes + ("," + judgeCrewSwapRadarScoreMileageRes);
        long runningBalanceCrewSwapApronRes = VTSCrewSwapJob.runningBalanceCrewSwapApron(new ArrayList<>(List.of(units * 5L + 20L, units * 4L + 15L, units * 4L + 19L, units * 8L + 19L)), units * 7L + 10L);
        score += runningBalanceCrewSwapApronRes;
        String encodeCrewSwapRerouteRes = VTSCrewSwapAdapter.encodeCrewSwapReroute(1841L);
        notes = notes + ("/" + encodeCrewSwapRerouteRes);
        long weighCrewSwapAgingRes = VTSCrewSwap.weighCrewSwapAging(units * 6L + 4L, units * 9L + 38L);
        score += weighCrewSwapAgingRes;
        long bestOfferCrewSwapRes = VTSCrewSwap.bestOfferCrewSwap(units * 8L + 1L, units * 5L + 16L, (units % 2L) == 1L);
        score += bestOfferCrewSwapRes;
        long countSwitchesCrewSwapRes = VTSCrewSwap.countSwitchesCrewSwap(new ArrayList<>(List.of(units * 7L + 26L, units * 7L + 7L, units * 2L + 2L)));
        score += countSwitchesCrewSwapRes;
        String classifyCrewSwapFuelRes = VTSCrewSwapPolicy.classifyCrewSwapFuel(351L, 2134L, 1850L);
        notes = notes + ("/" + classifyCrewSwapFuelRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCrewSwapRes = VTSCrewSwap.slotForCrewSwap(1028L, 0L);
        notes = notes + ("," + slotForCrewSwapRes);
        String digestCrewSwapBoardingRes = VTSCrewSwapMapper.digestCrewSwapBoarding(units * 8L + 22L, units * 6L + 28L);
        notes = notes + ("," + digestCrewSwapBoardingRes);
        long decodeCrewSwapDeiceRes = VTSCrewSwapAdapter.decodeCrewSwapDeice("APRON");
        score += decodeCrewSwapDeiceRes;
        long nextOpenDayCrewSwapKioskRes = VTSCrewSwapSchedule.nextOpenDayCrewSwapKiosk(units * 1L + 18L, new ArrayList<>(List.of(units * 1L + 20L, units * 2L + 34L, units * 8L + 7L, units * 3L + 11L)));
        score += nextOpenDayCrewSwapKioskRes;
        long inspectCrewSwapCabinErrorsRes = VTSCrewSwapValidator.inspectCrewSwapCabinErrors(units * 2L + 40L, units * 4L + 24L);
        score += inspectCrewSwapCabinErrorsRes;
        boolean isDueCrewSwapCrewRes = VTSCrewSwapSchedule.isDueCrewSwapCrew(2610L, 721L, 1478L);
        if (isDueCrewSwapCrewRes) score += 6L;
        double turnBufferMinCrewSwapUpgradeRes = VTSCrewSwapCalc.turnBufferMinCrewSwapUpgrade((double) units * 3.1 + 15.9, (double) units * 1.74 + 9.3, (double) units * 0.7 + 3.4, (double) units * 1.57 + 18.5);
        score += (long) turnBufferMinCrewSwapUpgradeRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCrewSwapDispatchScoreRes = VTSCrewSwapPolicy.judgeCrewSwapDispatchScore(units * 4L + 19L, units * 5L + 15L, units * 8L + 22L);
        notes = notes + ("/" + judgeCrewSwapDispatchScoreRes);
        long missedRunsCrewSwapUpgradeRes = VTSCrewSwapSchedule.missedRunsCrewSwapUpgrade(units * 8L + 1L, units * 7L + 38L);
        score += missedRunsCrewSwapUpgradeRes;
        boolean vetCrewSwapMileageOkRes = VTSCrewSwapValidator.vetCrewSwapMileageOk(1523L, 1258L);
        if (vetCrewSwapMileageOkRes) score += 5L;
        long trimmedAverageCrewSwapRes = VTSCrewSwap.trimmedAverageCrewSwap(new ArrayList<>(List.of(11L, 16L, 46L, 16L, 64L)), new ArrayList<>(List.of(39L, 52L, 61L, 72L, 29L)));
        score += trimmedAverageCrewSwapRes;
        String inspectCrewSwapBlockVerdictRes = VTSCrewSwapValidator.inspectCrewSwapBlockVerdict(2067L, 2257L, 1243L);
        notes = notes + ("/" + inspectCrewSwapBlockVerdictRes);
        String severityCrewSwapTaxiRes = VTSCrewSwapAuditHook.severityCrewSwapTaxi("agent", 161L, 2745L);
        notes = notes + ("|" + severityCrewSwapTaxiRes);
        long handleCrewSwapTowAmountRes = VTSCrewSwapHandler.handleCrewSwapTowAmount("accept", 424L, 272L);
        score += handleCrewSwapTowAmountRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCrewSwapRes = VTSCrewSwap.accrueLateCrewSwap(units * 3L + 26L, units * 5L + 27L);
        score += accrueLateCrewSwapRes;
        long handleCrewSwapPalletWeightRes = VTSCrewSwapHandler.handleCrewSwapPalletWeight("withdraw", 441L, 343L);
        score += handleCrewSwapPalletWeightRes;
        double turnBufferMinCrewSwapSectorRes = VTSCrewSwapCalc.turnBufferMinCrewSwapSector((double) units * 1.82 + 3.7, (double) units * 1.82 + 8.3, (double) units * 1.27 + 12.3, (double) units * 3.34 + 29.4);
        score += (long) turnBufferMinCrewSwapSectorRes;
        long nextRunCrewSwapSectorRes = VTSCrewSwapSchedule.nextRunCrewSwapSector(1881L);
        score += nextRunCrewSwapSectorRes;
        List<Long> spreadCrewSwapRes = VTSCrewSwap.spreadCrewSwap(1119L, new ArrayList<>(List.of(64L, 72L, 14L, 48L)));
        score += spreadCrewSwapRes.size();
        String wrapCrewSwapSectorRes = VTSCrewSwapAdapter.wrapCrewSwapSector("??", units * 8L + 6L);
        notes = notes + ("|" + wrapCrewSwapSectorRes);
        long spreadOfCrewSwapBoardingRes = VTSCrewSwapJob.spreadOfCrewSwapBoarding(new ArrayList<>(List.of(units * 8L + 9L, units * 5L + 26L, units * 5L + 34L, units * 8L + 5L, units * 3L + 28L)));
        score += spreadOfCrewSwapBoardingRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCrewSwapTowRes = VTSCrewSwapCalc.delayCompensationCrewSwapTow((double) units * 3.17 + 3.6, (double) units * 1.35 + 6.8, (double) units * 1.86 + 26.2, (double) units * 3.5 + 23.4, (double) units * 3.67 + 22.9);
        score += (long) delayCompensationCrewSwapTowRes;
        long apportionCrewSwapRes = VTSCrewSwap.apportionCrewSwap(2306L, 403L, 1395L);
        score += apportionCrewSwapRes;
        String windowForCrewSwapRes = VTSCrewSwap.windowForCrewSwap(units * 7L + 26L, units * 6L + 16L);
        notes = notes + ("|" + windowForCrewSwapRes);
        String absorbCrewSwapRadarStrictRes = VTSCrewSwapHandler.absorbCrewSwapRadarStrict("accept", 2014L, 31L);
        notes = notes + ("," + absorbCrewSwapRadarStrictRes);
        long bucketCrewSwapRes = VTSCrewSwap.bucketCrewSwap(1815L, 1640L);
        score += bucketCrewSwapRes;
        long nextRunCrewSwapManifestRes = VTSCrewSwapSchedule.nextRunCrewSwapManifest(2251L);
        score += nextRunCrewSwapManifestRes;
        double deiceFluidLitresCrewSwapSlottingRes = VTSCrewSwapCalc.deiceFluidLitresCrewSwapSlotting((double) units * 1.8 + 29.5, (double) units * 2.19 + 17.1, (double) units * 0.68 + 26.5);
        score += (long) deiceFluidLitresCrewSwapSlottingRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCrewSwapRes = VTSCrewSwap.overflowCostCrewSwap(2363L, 11L);
        score += overflowCostCrewSwapRes;
        String wrapCrewSwapDeiceRes = VTSCrewSwapAdapter.wrapCrewSwapDeice("SECTOR", 2245L);
        notes = notes + ("|" + wrapCrewSwapDeiceRes);
        long staggerCrewSwapRes = VTSCrewSwap.staggerCrewSwap(units * 7L + 4L, units * 1L + 12L, units * 8L + 12L);
        score += staggerCrewSwapRes;
        long longestStreakCrewSwapHangarRes = VTSCrewSwapJob.longestStreakCrewSwapHangar(new ArrayList<>(List.of(units * 8L + 39L, units * 8L + 23L, units * 2L + 34L, units * 7L + 28L, units * 5L + 23L)), units * 3L + 16L);
        score += longestStreakCrewSwapHangarRes;
        String judgeCrewSwapDeiceTreeRes = VTSCrewSwapPolicy.judgeCrewSwapDeiceTree(units * 8L + 28L, units * 7L + 28L, units * 1L + 33L);
        notes = notes + (";" + judgeCrewSwapDeiceTreeRes);
        long checkCrewSwapPaxErrorsRes = VTSCrewSwapValidator.checkCrewSwapPaxErrors(2862L, 636L);
        score += checkCrewSwapPaxErrorsRes;
        long nextRunCrewSwapTurnRes = VTSCrewSwapSchedule.nextRunCrewSwapTurn(361L);
        score += nextRunCrewSwapTurnRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCrewSwapGalleyRes = VTSCrewSwapAdapter.wrapCrewSwapGalley("OFFERED", units * 7L + 24L);
        notes = notes + ("|" + wrapCrewSwapGalleyRes);
        String severityCrewSwapApronRes = VTSCrewSwapAuditHook.severityCrewSwapApron("agent", 1654L, 2047L);
        notes = notes + ("," + severityCrewSwapApronRes);
        String absorbCrewSwapPalletRes = VTSCrewSwapHandler.absorbCrewSwapPallet("unknown", units * 3L + 20L);
        notes = notes + ("/" + absorbCrewSwapPalletRes);
        long bandIndexCrewSwapRes = VTSCrewSwap.bandIndexCrewSwap(71L, new ArrayList<>(List.of(6L, 69L, 69L, 10L)));
        score += bandIndexCrewSwapRes;
        long nextOpenDayCrewSwapManifestRes = VTSCrewSwapSchedule.nextOpenDayCrewSwapManifest(units * 3L + 29L, new ArrayList<>(List.of(units * 4L + 17L, units * 5L + 28L, units * 8L + 37L, units * 2L + 8L)));
        score += nextOpenDayCrewSwapManifestRes;
        String stampCrewSwapTaxiRes = VTSCrewSwapAuditHook.stampCrewSwapTaxi("batch", "batch", 1117L, 1217L);
        notes = notes + ("," + stampCrewSwapTaxiRes);
        long headroomCrewSwapRes = VTSCrewSwap.headroomCrewSwap(1590L, 2593L);
        score += headroomCrewSwapRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageCrewSwapRes = VTSCrewSwap.cappedAverageCrewSwap(new ArrayList<>(List.of(90L, 23L, 26L)), new ArrayList<>(List.of(63L, 38L, 35L)));
        score += cappedAverageCrewSwapRes;
        long screenCrewSwapManifestErrorsRes = VTSCrewSwapValidator.screenCrewSwapManifestErrors(units * 6L + 4L, units * 3L + 34L, units * 2L + 3L);
        score += screenCrewSwapManifestErrorsRes;
        String rateCrewSwapGalleyTreeRes = VTSCrewSwapPolicy.rateCrewSwapGalleyTree(1752L, 2461L, 1793L);
        notes = notes + ("|" + rateCrewSwapGalleyTreeRes);
        String auditCrewSwapManifestRes = VTSCrewSwapAuditHook.auditCrewSwapManifest("agent", "agent", 2231L, 1395L);
        notes = notes + ("|" + auditCrewSwapManifestRes);
        String classifyCrewSwapLoadRes = VTSCrewSwap.classifyCrewSwapLoad((double) units * 3.29 + 5.1, (double) units * 1.94 + 24.1, (double) units * 2.39 + 21.2);
        notes = notes + ("|" + classifyCrewSwapLoadRes);
        String auditCrewSwapBlockRes = VTSCrewSwapAuditHook.auditCrewSwapBlock(caseId + "-a", caseId + "-a", units * 3L + 27L, units * 3L + 35L);
        notes = notes + ("/" + auditCrewSwapBlockRes);
        double crewDutyHoursCrewSwapMealRes = VTSCrewSwapCalc.crewDutyHoursCrewSwapMeal((double) units * 4.0 + 7.4, (double) units * 2.47 + 3.9, (double) units * 1.66 + 25.0);
        score += (long) crewDutyHoursCrewSwapMealRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCrewSwapBeltTreeRes = VTSCrewSwapPolicy.routeCrewSwapBeltTree(units * 6L + 9L, units * 4L + 34L, units * 6L + 20L);
        notes = notes + ("|" + routeCrewSwapBeltTreeRes);
        long receiveCrewSwapBoardingAmountRes = VTSCrewSwapHandler.receiveCrewSwapBoardingAmount("accept", 2497L, 568L);
        score += receiveCrewSwapBoardingAmountRes;
        long respondCrewSwapPalletWeightRes = VTSCrewSwapHandler.respondCrewSwapPalletWeight("withdraw", 2223L, 1191L);
        score += respondCrewSwapPalletWeightRes;
        double loadFactorPctCrewSwapConnectRes = VTSCrewSwapCalc.loadFactorPctCrewSwapConnect((double) units * 2.45 + 21.6, (double) units * 2.95 + 27.2);
        score += (long) loadFactorPctCrewSwapConnectRes;
        long approvalForCrewSwapRes = VTSCrewSwap.approvalForCrewSwap(414L, 2000L);
        score += approvalForCrewSwapRes;
        long screenCrewSwapUpliftErrorsRes = VTSCrewSwapValidator.screenCrewSwapUpliftErrors(587L, 1324L);
        score += screenCrewSwapUpliftErrorsRes;
        long weighCrewSwapPriorityRes = VTSCrewSwap.weighCrewSwapPriority(220L, 2024L, 1693L, true);
        score += weighCrewSwapPriorityRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCrewSwapRadarAmountRes = VTSCrewSwapHandler.handleCrewSwapRadarAmount("block", 1334L, 725L);
        score += handleCrewSwapRadarAmountRes;
        String judgeCrewSwapWeatherScoreRes = VTSCrewSwapPolicy.judgeCrewSwapWeatherScore(2118L, 2044L, 418L);
        notes = notes + ("," + judgeCrewSwapWeatherScoreRes);
        double turnBufferMinCrewSwapKioskRes = VTSCrewSwapCalc.turnBufferMinCrewSwapKiosk((double) units * 1.69 + 10.2, (double) units * 3.95 + 25.5, (double) units * 2.12 + 24.2, (double) units * 2.76 + 17.9);
        score += (long) turnBufferMinCrewSwapKioskRes;
        long handleCrewSwapManifestAmountRes = VTSCrewSwapHandler.handleCrewSwapManifestAmount("approve", 912L, 2922L);
        score += handleCrewSwapManifestAmountRes;
        List<Long> chunkByLoadCrewSwapWeatherRes = VTSCrewSwapJob.chunkByLoadCrewSwapWeather(new ArrayList<>(List.of(69L, 67L, 24L)), 1209L);
        score += chunkByLoadCrewSwapWeatherRes.size();
        long receiveCrewSwapDeiceAmountRes = VTSCrewSwapHandler.receiveCrewSwapDeiceAmount("approve", 1810L, 2078L);
        score += receiveCrewSwapDeiceAmountRes;
        long countOverCrewSwapRes = VTSCrewSwap.countOverCrewSwap(new ArrayList<>(List.of(units * 7L + 29L, units * 4L + 27L, units * 2L + 26L)), units * 1L + 13L);
        score += countOverCrewSwapRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCrewSwapGalleyRes = VTSCrewSwapAuditHook.severityCrewSwapGalley(caseId + "-a", units * 7L + 18L, units * 5L + 30L);
        notes = notes + ("|" + severityCrewSwapGalleyRes);
        long stepsPassedCrewSwapRes = VTSCrewSwap.stepsPassedCrewSwap(units * 2L + 21L, new ArrayList<>(List.of(units * 1L + 12L, units * 8L + 6L, units * 8L + 11L, units * 7L + 13L)));
        score += stepsPassedCrewSwapRes;
        boolean checkCrewSwapDispatchRes = VTSCrewSwapValidator.checkCrewSwapDispatch(64L, 265L, 550L);
        if (checkCrewSwapDispatchRes) score += 9L;
        boolean canProcessCrewSwapRes = VTSCrewSwap.canProcessCrewSwap(units * 5L + 1L, units * 3L + 6L, units * 5L + 5L);
        if (canProcessCrewSwapRes) score += 8L;
        String summaryCrewSwapCrewRes = VTSCrewSwapMapper.summaryCrewSwapCrew(units * 1L + 31L, units * 5L + 24L, units * 7L + 26L);
        notes = notes + ("|" + summaryCrewSwapCrewRes);
        String wrapCrewSwapStandRes = VTSCrewSwapAdapter.wrapCrewSwapStand("??", 1394L);
        notes = notes + ("/" + wrapCrewSwapStandRes);
        String checkCrewSwapUpliftNotesRes = VTSCrewSwapValidator.checkCrewSwapUpliftNotes(units * 9L + 16L, units * 2L + 36L);
        notes = notes + ("," + checkCrewSwapUpliftNotesRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCrewSwapApronRes = VTSCrewSwapSchedule.windowNowCrewSwapApron(1319L, 2310L);
        notes = notes + ("," + windowNowCrewSwapApronRes);
        double bagExcessFeeCrewSwapCargoRes = VTSCrewSwapCalc.bagExcessFeeCrewSwapCargo((double) units * 0.7 + 13.8, (double) units * 2.47 + 17.2, (double) units * 3.21 + 27.3, (double) units * 0.91 + 10.9);
        score += (long) bagExcessFeeCrewSwapCargoRes;
        String judgeCrewSwapRadarScoreRes = VTSCrewSwapPolicy.judgeCrewSwapRadarScore(units * 9L + 37L, units * 2L + 5L, units * 8L + 16L);
        notes = notes + ("," + judgeCrewSwapRadarScoreRes);
        long longestStreakCrewSwapBeltRes = VTSCrewSwapJob.longestStreakCrewSwapBelt(new ArrayList<>(List.of(units * 6L + 5L, units * 9L + 1L, units * 3L + 31L, units * 9L + 28L)), units * 4L + 39L);
        score += longestStreakCrewSwapBeltRes;
        String stampCrewSwapRampRes = VTSCrewSwapAuditHook.stampCrewSwapRamp(caseId + "-c", caseId + "-b", units * 8L + 1L, units * 7L + 8L);
        notes = notes + ("," + stampCrewSwapRampRes);
        long longestStreakCrewSwapBagRes = VTSCrewSwapJob.longestStreakCrewSwapBag(new ArrayList<>(List.of(units * 4L + 5L, units * 9L + 29L, units * 1L + 39L, units * 8L + 21L, units * 4L + 3L)), units * 7L + 7L);
        score += longestStreakCrewSwapBagRes;
        double yieldPerMileCrewSwapHangarRes = VTSCrewSwapCalc.yieldPerMileCrewSwapHangar((double) units * 1.83 + 17.1, (double) units * 3.52 + 15.3);
        score += (long) yieldPerMileCrewSwapHangarRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCrewSwapLoungeRes = VTSCrewSwapAdapter.encodeCrewSwapLounge(88L);
        notes = notes + ("," + encodeCrewSwapLoungeRes);
        long receiveCrewSwapCabinAmountRes = VTSCrewSwapHandler.receiveCrewSwapCabinAmount("approve", units * 3L + 36L, units * 1L + 39L);
        score += receiveCrewSwapCabinAmountRes;
        double ancillaryShareCrewSwapBagRes = VTSCrewSwapCalc.ancillaryShareCrewSwapBag((double) units * 0.88 + 7.2, (double) units * 1.61 + 6.2);
        score += (long) ancillaryShareCrewSwapBagRes;
        String stampCrewSwapRes = VTSCrewSwap.stampCrewSwap("agent", "batch", 860L, 1744L);
        notes = notes + ("/" + stampCrewSwapRes);
        String digestCrewSwapMealRes = VTSCrewSwapMapper.digestCrewSwapMeal(units * 5L + 3L, units * 7L + 6L);
        notes = notes + (";" + digestCrewSwapMealRes);
        String wrapCrewSwapTaxiRes = VTSCrewSwapAdapter.wrapCrewSwapTaxi("OFFERED", 1376L);
        notes = notes + (";" + wrapCrewSwapTaxiRes);
        long forecastCrewSwapRecentRes = VTSCrewSwap.forecastCrewSwapRecent(new ArrayList<>(List.of(1L, 72L, 41L)));
        score += forecastCrewSwapRecentRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCrewSwapHoldRes = VTSCrewSwapPolicy.gradeCrewSwapHold(units * 7L + 9L, units * 2L + 34L, units * 8L + 21L);
        notes = notes + (";" + gradeCrewSwapHoldRes);
        long validateCrewSwapRerouteErrorsRes = VTSCrewSwapValidator.validateCrewSwapRerouteErrors(1177L, 837L, 1732L);
        score += validateCrewSwapRerouteErrorsRes;
        long batchCountCrewSwapFareRes = VTSCrewSwapJob.batchCountCrewSwapFare(new ArrayList<>(List.of(80L, 77L, 55L)), 1645L);
        score += batchCountCrewSwapFareRes;
        boolean checkWindowCrewSwapRes = VTSCrewSwap.checkWindowCrewSwap(2612L, 288L, 2298L);
        if (checkWindowCrewSwapRes) score += 2L;
        double deiceFluidLitresCrewSwapBlockRes = VTSCrewSwapCalc.deiceFluidLitresCrewSwapBlock((double) units * 3.13 + 2.0, (double) units * 0.99 + 3.6, (double) units * 2.55 + 25.5);
        score += (long) deiceFluidLitresCrewSwapBlockRes;
        double loadFactorPctCrewSwapLoungeRes = VTSCrewSwapCalc.loadFactorPctCrewSwapLounge((double) units * 3.09 + 7.4, (double) units * 2.05 + 15.6);
        score += (long) loadFactorPctCrewSwapLoungeRes;
        double turnBufferMinCrewSwapMealRes = VTSCrewSwapCalc.turnBufferMinCrewSwapMeal((double) units * 2.37 + 26.8, (double) units * 1.22 + 4.6, (double) units * 3.15 + 11.5, (double) units * 1.24 + 11.2);
        score += (long) turnBufferMinCrewSwapMealRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCrewSwapRadarRes = VTSCrewSwapMapper.exportCrewSwapRadar(units * 5L + 36L, units * 4L + 19L, units * 6L + 22L);
        notes = notes + ("," + exportCrewSwapRadarRes);
        long delayCrewSwapRetryRes = VTSCrewSwap.delayCrewSwapRetry(1139L, 1922L, 2739L);
        score += delayCrewSwapRetryRes;
        double turnBufferMinCrewSwapMealTurnRes = VTSCrewSwapCalc.turnBufferMinCrewSwapMealTurn((double) units * 1.18 + 18.9, (double) units * 2.65 + 10.4, (double) units * 3.63 + 19.3, (double) units * 1.45 + 7.5);
        score += (long) turnBufferMinCrewSwapMealTurnRes;
        String rateCrewSwapSlottingMemberRes = VTSCrewSwapPolicy.rateCrewSwapSlottingMember(815L, 253L, true);
        notes = notes + ("|" + rateCrewSwapSlottingMemberRes);
        long decodeCrewSwapCargoRes = VTSCrewSwapAdapter.decodeCrewSwapCargo("WITHDRAWN");
        score += decodeCrewSwapCargoRes;
        long splitCrewSwapFeeRes = VTSCrewSwap.splitCrewSwapFee(units * 2L + 26L, units * 3L + 37L, units * 1L + 37L);
        score += splitCrewSwapFeeRes;
        long runningBalanceCrewSwapMealRes = VTSCrewSwapJob.runningBalanceCrewSwapMeal(new ArrayList<>(List.of(units * 8L + 36L, units * 8L + 28L, units * 6L + 9L)), units * 1L + 35L);
        score += runningBalanceCrewSwapMealRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCrewSwapSlotRes = VTSCrewSwapMapper.snapshotCrewSwapSlot(units * 1L + 4L, units * 4L + 9L);
        notes = notes + ("/" + snapshotCrewSwapSlotRes);
        String encodeCrewSwapManifestRes = VTSCrewSwapAdapter.encodeCrewSwapManifest(1300L);
        notes = notes + (";" + encodeCrewSwapManifestRes);
        List<Long> allocateCrewSwapRes = VTSCrewSwap.allocateCrewSwap(930L, new ArrayList<>(List.of(19L, 60L, 41L, 83L)));
        score += allocateCrewSwapRes.size();
        String decideCrewSwapRerouteTreeRes = VTSCrewSwapPolicy.decideCrewSwapRerouteTree(2440L, 2607L, 1513L);
        notes = notes + ("/" + decideCrewSwapRerouteTreeRes);
        List<Long> chunkByLoadCrewSwapSectorUpliftRes = VTSCrewSwapJob.chunkByLoadCrewSwapSectorUplift(new ArrayList<>(List.of(64L, 13L, 24L, 21L)), 1119L);
        score += chunkByLoadCrewSwapSectorUpliftRes.size();
        long excessCrewSwapDispatchRes = VTSCrewSwapJob.excessCrewSwapDispatch(new ArrayList<>(List.of(units * 9L + 5L, units * 6L + 33L, units * 6L + 19L, units * 5L + 7L)), units * 3L + 15L);
        score += excessCrewSwapDispatchRes;
        String summaryCrewSwapApronRes = VTSCrewSwapMapper.summaryCrewSwapApron(units * 1L + 37L, units * 1L + 40L);
        notes = notes + ("|" + summaryCrewSwapApronRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCrewSwapMealRes = VTSCrewSwapMapper.viewCrewSwapMeal(units * 3L + 35L, units * 9L + 12L);
        notes = notes + ("," + viewCrewSwapMealRes);
        double tripFuelKgCrewSwapTowRes = VTSCrewSwapCalc.tripFuelKgCrewSwapTow((double) units * 2.14 + 1.4, (double) units * 3.19 + 7.3, (double) units * 3.88 + 14.0, (double) units * 1.44 + 19.0);
        score += (long) tripFuelKgCrewSwapTowRes;
        List<Long> chunkByLoadCrewSwapFuelRes = VTSCrewSwapJob.chunkByLoadCrewSwapFuel(new ArrayList<>(List.of(40L, 9L, 10L)), 2650L);
        score += chunkByLoadCrewSwapFuelRes.size();
        String judgeCrewSwapDeiceTreeCabinRes = VTSCrewSwapPolicy.judgeCrewSwapDeiceTreeCabin(1972L, 2754L, 1840L);
        notes = notes + (";" + judgeCrewSwapDeiceTreeCabinRes);
        String exportCrewSwapPaxRes = VTSCrewSwapMapper.exportCrewSwapPax(units * 3L + 27L, units * 8L + 23L);
        notes = notes + ("|" + exportCrewSwapPaxRes);
        long screenCrewSwapMealMaskRes = VTSCrewSwapValidator.screenCrewSwapMealMask(1847L, 1587L);
        score += screenCrewSwapMealMaskRes;
        String inspectCrewSwapHangarVerdictRes = VTSCrewSwapValidator.inspectCrewSwapHangarVerdict(2867L, 2630L, 2433L);
        notes = notes + ("," + inspectCrewSwapHangarVerdictRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalCrewSwapRes = VTSCrewSwap.routeApprovalCrewSwap(1043L, 2353L);
        score += routeApprovalCrewSwapRes;
        double deiceFluidLitresCrewSwapDispatchRes = VTSCrewSwapCalc.deiceFluidLitresCrewSwapDispatch((double) units * 1.9 + 11.1, (double) units * 1.73 + 17.1, (double) units * 2.1 + 18.3);
        score += (long) deiceFluidLitresCrewSwapDispatchRes;
        String exportCrewSwapTurnRes = VTSCrewSwapMapper.exportCrewSwapTurn(units * 6L + 11L, units * 5L + 3L);
        notes = notes + (";" + exportCrewSwapTurnRes);
        boolean absorbCrewSwapTurnAcceptsRes = VTSCrewSwapHandler.absorbCrewSwapTurnAccepts("approve", units * 8L + 1L, units * 9L + 3L);
        if (absorbCrewSwapTurnAcceptsRes) score += 9L;
        String judgeCrewSwapBlockTreeRes = VTSCrewSwapPolicy.judgeCrewSwapBlockTree(1358L, 2926L, 2690L);
        notes = notes + ("/" + judgeCrewSwapBlockTreeRes);
        boolean checkCrewSwapPalletRes = VTSCrewSwapValidator.checkCrewSwapPallet(14L, 2308L, 1972L);
        if (checkCrewSwapPalletRes) score += 1L;
        long sampledSumCrewSwapGalleyRes = VTSCrewSwapJob.sampledSumCrewSwapGalley(new ArrayList<>(List.of(units * 5L + 23L, units * 3L + 14L, units * 6L + 10L, units * 2L + 22L, units * 2L + 23L)));
        score += sampledSumCrewSwapGalleyRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long ladderCrewSwapChargeRes = VTSCrewSwap.ladderCrewSwapCharge(units * 4L + 13L, units * 4L + 5L);
        score += ladderCrewSwapChargeRes;
        String snapshotCrewSwapDispatchRes = VTSCrewSwapMapper.snapshotCrewSwapDispatch(units * 4L + 8L, units * 5L + 37L);
        notes = notes + ("/" + snapshotCrewSwapDispatchRes);
        long decodeCrewSwapRadarRes = VTSCrewSwapAdapter.decodeCrewSwapRadar("GATE");
        score += decodeCrewSwapRadarRes;
        String negotiateCrewSwapDispatchRes = VTSCrewSwapAdapter.negotiateCrewSwapDispatch(616L, "DEICE");
        notes = notes + ("/" + negotiateCrewSwapDispatchRes);
        String digestCrewSwapBeltRes = VTSCrewSwapMapper.digestCrewSwapBelt(units * 5L + 16L, units * 3L + 12L, units * 8L + 37L);
        notes = notes + ("/" + digestCrewSwapBeltRes);
        String inspectCrewSwapCabinVerdictRes = VTSCrewSwapValidator.inspectCrewSwapCabinVerdict(units * 1L + 19L, units * 6L + 21L);
        notes = notes + ("|" + inspectCrewSwapCabinVerdictRes);
        List<Long> tallyBandsCrewSwapTowRes = VTSCrewSwapJob.tallyBandsCrewSwapTow(new ArrayList<>(List.of(units * 5L + 12L, units * 6L + 26L, units * 3L + 35L, units * 1L + 31L, units * 9L + 7L)));
        score += tallyBandsCrewSwapTowRes.size();
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CrewSwap review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCrewSwapRes = VTSCrewSwap.unmatchedCrewSwap(new ArrayList<>(List.of(10L, 40L, 44L, 78L, 61L)), new ArrayList<>(List.of(20L, 56L, 33L, 11L, 53L)), 1580L);
        score += unmatchedCrewSwapRes;
        String encodeCrewSwapPalletRes = VTSCrewSwapAdapter.encodeCrewSwapPallet(841L);
        notes = notes + ("/" + encodeCrewSwapPalletRes);
        List<Long> chunkByLoadCrewSwapSectorRes = VTSCrewSwapJob.chunkByLoadCrewSwapSector(new ArrayList<>(List.of(89L, 15L, 20L, 14L, 76L)), 751L);
        score += chunkByLoadCrewSwapSectorRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCrewSwap(String caseId, long units) {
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
