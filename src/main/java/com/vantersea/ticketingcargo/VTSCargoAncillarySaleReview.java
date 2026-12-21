package com.vantersea.ticketingcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoAncillarySale: runs every rule and layer of the entity in steps. */
public final class VTSCargoAncillarySaleReview {
    private VTSCargoAncillarySaleReview() {}

    // CargoAncillarySale review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoAncillarySaleMealRes = VTSCargoAncillarySaleAuditHook.trailCargoAncillarySaleMeal(caseId + "-a", caseId + "-b", units * 3L + 18L, units * 9L + 4L);
        notes = notes + ("/" + trailCargoAncillarySaleMealRes);
        long discountCargoAncillarySaleRes = VTSCargoAncillarySale.discountCargoAncillarySale(units * 3L + 33L, units * 2L + 15L, (units % 2L) == 0L);
        score += discountCargoAncillarySaleRes;
        long envelopeSumCargoAncillarySaleRampRes = VTSCargoAncillarySaleAdapter.envelopeSumCargoAncillarySaleRamp(new ArrayList<>(List.of(units * 5L + 26L, units * 9L + 6L, units * 2L + 19L)));
        score += envelopeSumCargoAncillarySaleRampRes;
        String vetCargoAncillarySaleSlotNotesRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleSlotNotes(units * 1L + 15L, units * 4L + 40L);
        notes = notes + ("/" + vetCargoAncillarySaleSlotNotesRes);
        String judgeCargoAncillarySalePalletMemberRes = VTSCargoAncillarySalePolicy.judgeCargoAncillarySalePalletMember(2120L, 1110L, true);
        notes = notes + ("|" + judgeCargoAncillarySalePalletMemberRes);
        String windowForCargoAncillarySaleRes = VTSCargoAncillarySale.windowForCargoAncillarySale(1024L, 4L);
        notes = notes + ("," + windowForCargoAncillarySaleRes);
        String auditCargoAncillarySaleTailRes = VTSCargoAncillarySaleAuditHook.auditCargoAncillarySaleTail("batch", "batch", 671L, 460L);
        notes = notes + (";" + auditCargoAncillarySaleTailRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoAncillarySaleLoadRes = VTSCargoAncillarySaleSchedule.isDueCargoAncillarySaleLoad(2210L, 2073L, 2462L);
        if (isDueCargoAncillarySaleLoadRes) score += 3L;
        long handleCargoAncillarySaleRampWeightRes = VTSCargoAncillarySaleHandler.handleCargoAncillarySaleRampWeight("charge", units * 8L + 17L, units * 7L + 18L);
        score += handleCargoAncillarySaleRampWeightRes;
        String classifyCargoAncillarySaleTaxiMemberRes = VTSCargoAncillarySalePolicy.classifyCargoAncillarySaleTaxiMember(units * 1L + 37L, units * 6L + 11L, (units % 2L) == 1L);
        notes = notes + (";" + classifyCargoAncillarySaleTaxiMemberRes);
        long spreadOfCargoAncillarySaleKioskRes = VTSCargoAncillarySaleJob.spreadOfCargoAncillarySaleKiosk(new ArrayList<>(List.of(units * 5L + 5L, units * 1L + 30L, units * 6L + 24L, units * 4L + 33L, units * 7L + 7L)));
        score += spreadOfCargoAncillarySaleKioskRes;
        long handleCargoAncillarySalePalletWeightRes = VTSCargoAncillarySaleHandler.handleCargoAncillarySalePalletWeight("unknown", 101L, 1792L);
        score += handleCargoAncillarySalePalletWeightRes;
        long pointsLoadingCargoAncillarySaleRes = VTSCargoAncillarySale.pointsLoadingCargoAncillarySale(576L, 2864L);
        score += pointsLoadingCargoAncillarySaleRes;
        boolean respondCargoAncillarySaleHoldAcceptsRes = VTSCargoAncillarySaleHandler.respondCargoAncillarySaleHoldAccepts("weather", 1154L, 1974L);
        if (respondCargoAncillarySaleHoldAcceptsRes) score += 1L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoAncillarySaleUpliftRes = VTSCargoAncillarySaleAdapter.envelopeSumCargoAncillarySaleUplift(new ArrayList<>(List.of(units * 8L + 2L, units * 9L + 34L, units * 1L + 12L, units * 1L + 35L)));
        score += envelopeSumCargoAncillarySaleUpliftRes;
        long screenCargoAncillarySalePaxMaskRes = VTSCargoAncillarySaleValidator.screenCargoAncillarySalePaxMask(units * 4L + 8L, units * 2L + 25L);
        score += screenCargoAncillarySalePaxMaskRes;
        String routeCargoAncillarySaleBoardingScoreRes = VTSCargoAncillarySalePolicy.routeCargoAncillarySaleBoardingScore(993L, 752L, 2360L);
        notes = notes + ("/" + routeCargoAncillarySaleBoardingScoreRes);
        long vetCargoAncillarySaleMealErrorsRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleMealErrors(2322L, 2930L);
        score += vetCargoAncillarySaleMealErrorsRes;
        long apportionCargoAncillarySaleRes = VTSCargoAncillarySale.apportionCargoAncillarySale(1442L, 95L, 2099L);
        score += apportionCargoAncillarySaleRes;
        long nextOpenDayCargoAncillarySaleRadarRes = VTSCargoAncillarySaleSchedule.nextOpenDayCargoAncillarySaleRadar(910L, new ArrayList<>(List.of(40L, 43L, 43L, 59L, 30L)));
        score += nextOpenDayCargoAncillarySaleRadarRes;
        long validateCargoAncillarySaleLoadMaskRes = VTSCargoAncillarySaleValidator.validateCargoAncillarySaleLoadMask(1253L, 2611L);
        score += validateCargoAncillarySaleLoadMaskRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCargoAncillarySalePushbackRes = VTSCargoAncillarySaleMapper.labelCargoAncillarySalePushback(units * 5L + 10L, "A1");
        notes = notes + ("," + labelCargoAncillarySalePushbackRes);
        boolean flagRepeatCargoAncillarySaleRes = VTSCargoAncillarySale.flagRepeatCargoAncillarySale(new ArrayList<>(List.of(60L, 73L, 49L)), 1345L, 2981L);
        if (flagRepeatCargoAncillarySaleRes) score += 4L;
        long averageCargoAncillarySaleWeightedRes = VTSCargoAncillarySale.averageCargoAncillarySaleWeighted(new ArrayList<>(List.of(80L, 71L, 12L)), new ArrayList<>(List.of(50L, 43L, 47L, 30L)));
        score += averageCargoAncillarySaleWeightedRes;
        long compoundCargoAncillarySalePenaltyRes = VTSCargoAncillarySale.compoundCargoAncillarySalePenalty(units * 2L + 14L, units * 6L + 32L);
        score += compoundCargoAncillarySalePenaltyRes;
        String handleCargoAncillarySaleUpliftRes = VTSCargoAncillarySaleHandler.handleCargoAncillarySaleUplift("coupon", 1853L);
        notes = notes + (";" + handleCargoAncillarySaleUpliftRes);
        double reserveFuelKgCargoAncillarySaleBeltRes = VTSCargoAncillarySaleCalc.reserveFuelKgCargoAncillarySaleBelt((double) units * 0.7 + 14.6, (double) units * 0.54 + 1.7, (double) units * 3.36 + 1.9);
        score += (long) reserveFuelKgCargoAncillarySaleBeltRes;
        long fairShareCargoAncillarySaleRes = VTSCargoAncillarySale.fairShareCargoAncillarySale(1872L, 93L);
        score += fairShareCargoAncillarySaleRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoAncillarySaleBoardingTreeRes = VTSCargoAncillarySalePolicy.routeCargoAncillarySaleBoardingTree(units * 9L + 28L, units * 2L + 7L, units * 3L + 29L);
        notes = notes + ("," + routeCargoAncillarySaleBoardingTreeRes);
        String encodeCargoAncillarySaleFuelRes = VTSCargoAncillarySaleAdapter.encodeCargoAncillarySaleFuel(2663L);
        notes = notes + ("|" + encodeCargoAncillarySaleFuelRes);
        long parityCargoAncillarySaleRes = VTSCargoAncillarySale.parityCargoAncillarySale(units * 2L + 28L);
        score += parityCargoAncillarySaleRes;
        String labelCargoAncillarySaleGateRes = VTSCargoAncillarySaleMapper.labelCargoAncillarySaleGate(units * 5L + 28L, "B2");
        notes = notes + ("/" + labelCargoAncillarySaleGateRes);
        String gradeCargoAncillarySaleDispatchTreeRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySaleDispatchTree(units * 1L + 10L, units * 3L + 11L, units * 7L + 21L);
        notes = notes + ("," + gradeCargoAncillarySaleDispatchTreeRes);
        long interpolateCargoAncillarySaleRes = VTSCargoAncillarySale.interpolateCargoAncillarySale(units * 6L + 30L);
        score += interpolateCargoAncillarySaleRes;
        String snapshotCargoAncillarySaleWeatherRes = VTSCargoAncillarySaleMapper.snapshotCargoAncillarySaleWeather(units * 6L + 17L, "B2");
        notes = notes + ("/" + snapshotCargoAncillarySaleWeatherRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCargoAncillarySaleOutlookRes = VTSCargoAncillarySale.trendCargoAncillarySaleOutlook(new ArrayList<>(List.of(28L, 42L, 51L, 19L, 62L)), 1546L);
        score += trendCargoAncillarySaleOutlookRes;
        long roundedPriceCargoAncillarySaleRes = VTSCargoAncillarySale.roundedPriceCargoAncillarySale(1522L, 473L, false);
        score += roundedPriceCargoAncillarySaleRes;
        long sampledSumCargoAncillarySaleFuelRes = VTSCargoAncillarySaleJob.sampledSumCargoAncillarySaleFuel(new ArrayList<>(List.of(units * 5L + 21L, units * 7L + 2L, units * 5L + 6L, units * 6L + 30L)));
        score += sampledSumCargoAncillarySaleFuelRes;
        String viewCargoAncillarySaleRerouteRes = VTSCargoAncillarySaleMapper.viewCargoAncillarySaleReroute("", units * 3L + 19L);
        notes = notes + ("," + viewCargoAncillarySaleRerouteRes);
        String decideCargoAncillarySaleStandScoreRes = VTSCargoAncillarySalePolicy.decideCargoAncillarySaleStandScore(units * 8L + 18L, units * 8L + 37L, units * 8L + 12L);
        notes = notes + ("|" + decideCargoAncillarySaleStandScoreRes);
        long validateCargoAncillarySaleMealErrorsRes = VTSCargoAncillarySaleValidator.validateCargoAncillarySaleMealErrors(units * 3L + 31L, units * 2L + 34L);
        score += validateCargoAncillarySaleMealErrorsRes;
        long runningBalanceCargoAncillarySaleTaxiRes = VTSCargoAncillarySaleJob.runningBalanceCargoAncillarySaleTaxi(new ArrayList<>(List.of(84L, 84L, 35L, 79L, 72L)), 2746L);
        score += runningBalanceCargoAncillarySaleTaxiRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoAncillarySaleDeiceMaskRes = VTSCargoAncillarySaleValidator.inspectCargoAncillarySaleDeiceMask(units * 7L + 38L, units * 4L + 19L);
        score += inspectCargoAncillarySaleDeiceMaskRes;
        String negotiateCargoAncillarySaleMealRes = VTSCargoAncillarySaleAdapter.negotiateCargoAncillarySaleMeal(1045L, "FARE");
        notes = notes + ("/" + negotiateCargoAncillarySaleMealRes);
        boolean isDueCargoAncillarySaleHangarRes = VTSCargoAncillarySaleSchedule.isDueCargoAncillarySaleHangar(units * 7L + 13L, units * 3L + 9L, units * 2L + 17L);
        if (isDueCargoAncillarySaleHangarRes) score += 8L;
        String reactCargoAncillarySaleBoardingRes = VTSCargoAncillarySaleHandler.reactCargoAncillarySaleBoarding("radar", units * 3L + 39L);
        notes = notes + ("/" + reactCargoAncillarySaleBoardingRes);
        double turnBufferMinCargoAncillarySaleUpgradeRes = VTSCargoAncillarySaleCalc.turnBufferMinCargoAncillarySaleUpgrade((double) units * 2.15 + 4.9, (double) units * 2.53 + 25.7, (double) units * 1.66 + 1.0, (double) units * 2.67 + 16.7);
        score += (long) turnBufferMinCargoAncillarySaleUpgradeRes;
        String auditCargoAncillarySaleGalleyRes = VTSCargoAncillarySaleAuditHook.auditCargoAncillarySaleGalley(caseId + "-a", caseId + "-a", units * 2L + 22L, units * 5L + 34L);
        notes = notes + (";" + auditCargoAncillarySaleGalleyRes);
        boolean checkCargoAncillarySaleRampOkRes = VTSCargoAncillarySaleValidator.checkCargoAncillarySaleRampOk(1296L, 113L);
        if (checkCargoAncillarySaleRampOkRes) score += 5L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAncillarySalePushbackRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySalePushback(units * 9L + 14L, units * 1L + 8L, units * 5L + 12L);
        notes = notes + ("/" + gradeCargoAncillarySalePushbackRes);
        String encodeCargoAncillarySaleGalleyRes = VTSCargoAncillarySaleAdapter.encodeCargoAncillarySaleGalley(units * 7L + 30L);
        notes = notes + ("," + encodeCargoAncillarySaleGalleyRes);
        String respondCargoAncillarySaleTaxiRes = VTSCargoAncillarySaleHandler.respondCargoAncillarySaleTaxi("fulfil", 1240L);
        notes = notes + ("|" + respondCargoAncillarySaleTaxiRes);
        long splitCargoAncillarySaleChargeRes = VTSCargoAncillarySale.splitCargoAncillarySaleCharge(383L, 2593L, 400L);
        score += splitCargoAncillarySaleChargeRes;
        String slotForCargoAncillarySaleRes = VTSCargoAncillarySale.slotForCargoAncillarySale(633L, 2L);
        notes = notes + ("/" + slotForCargoAncillarySaleRes);
        long backoffCargoAncillarySaleRes = VTSCargoAncillarySale.backoffCargoAncillarySale(units * 4L + 6L, units * 4L + 14L, units * 7L + 16L);
        score += backoffCargoAncillarySaleRes;
        double loadFactorPctCargoAncillarySaleLoungeRes = VTSCargoAncillarySaleCalc.loadFactorPctCargoAncillarySaleLounge((double) units * 1.69 + 2.6, (double) units * 2.01 + 13.8);
        score += (long) loadFactorPctCargoAncillarySaleLoungeRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoAncillarySaleMileageRes = VTSCargoAncillarySaleSchedule.windowNowCargoAncillarySaleMileage(1545L, 1122L);
        notes = notes + ("," + windowNowCargoAncillarySaleMileageRes);
        long longestStreakCargoAncillarySaleTurnRes = VTSCargoAncillarySaleJob.longestStreakCargoAncillarySaleTurn(new ArrayList<>(List.of(66L, 22L, 20L)), 1799L);
        score += longestStreakCargoAncillarySaleTurnRes;
        double takeoffMassKgCargoAncillarySaleMealRes = VTSCargoAncillarySaleCalc.takeoffMassKgCargoAncillarySaleMeal((double) units * 2.53 + 25.7, (double) units * 2.7 + 21.6, (double) units * 1.89 + 4.0, (double) units * 3.16 + 12.8);
        score += (long) takeoffMassKgCargoAncillarySaleMealRes;
        String encodeCargoAncillarySalePalletRes = VTSCargoAncillarySaleAdapter.encodeCargoAncillarySalePallet(1467L);
        notes = notes + ("/" + encodeCargoAncillarySalePalletRes);
        long steadyBandCargoAncillarySaleRes = VTSCargoAncillarySale.steadyBandCargoAncillarySale(units * 2L + 38L, units * 2L + 14L);
        score += steadyBandCargoAncillarySaleRes;
        double crewDutyHoursCargoAncillarySalePushbackRes = VTSCargoAncillarySaleCalc.crewDutyHoursCargoAncillarySalePushback((double) units * 2.25 + 27.6, (double) units * 1.12 + 22.2, (double) units * 2.65 + 3.1);
        score += (long) crewDutyHoursCargoAncillarySalePushbackRes;
        List<Long> chunkByLoadCargoAncillarySaleTailRes = VTSCargoAncillarySaleJob.chunkByLoadCargoAncillarySaleTail(new ArrayList<>(List.of(7L, 41L, 84L, 12L, 83L)), 1421L);
        score += chunkByLoadCargoAncillarySaleTailRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoAncillarySaleAgingRes = VTSCargoAncillarySale.weighCargoAncillarySaleAging(units * 6L + 23L, units * 8L + 34L);
        score += weighCargoAncillarySaleAgingRes;
        long batchCountCargoAncillarySaleMealRes = VTSCargoAncillarySaleJob.batchCountCargoAncillarySaleMeal(new ArrayList<>(List.of(21L, 13L, 81L, 67L)), 851L);
        score += batchCountCargoAncillarySaleMealRes;
        double takeoffMassKgCargoAncillarySalePushbackRes = VTSCargoAncillarySaleCalc.takeoffMassKgCargoAncillarySalePushback((double) units * 1.2 + 10.8, (double) units * 0.5 + 15.2, (double) units * 3.89 + 13.7, (double) units * 2.02 + 3.8);
        score += (long) takeoffMassKgCargoAncillarySalePushbackRes;
        long reactCargoAncillarySaleHangarWeightRes = VTSCargoAncillarySaleHandler.reactCargoAncillarySaleHangarWeight("manifest", 2294L, 391L);
        score += reactCargoAncillarySaleHangarWeightRes;
        long spreadOfCargoAncillarySaleSectorRes = VTSCargoAncillarySaleJob.spreadOfCargoAncillarySaleSector(new ArrayList<>(List.of(units * 1L + 17L, units * 6L + 19L, units * 7L + 17L, units * 7L + 25L, units * 5L + 31L)));
        score += spreadOfCargoAncillarySaleSectorRes;
        long sampledSumCargoAncillarySaleDeiceRes = VTSCargoAncillarySaleJob.sampledSumCargoAncillarySaleDeice(new ArrayList<>(List.of(29L, 56L, 30L, 51L, 65L)));
        score += sampledSumCargoAncillarySaleDeiceRes;
        String receiveCargoAncillarySaleSlottingStrictRes = VTSCargoAncillarySaleHandler.receiveCargoAncillarySaleSlottingStrict("hold", 1318L, 31L);
        notes = notes + ("," + receiveCargoAncillarySaleSlottingStrictRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoAncillarySaleTaxiRes = VTSCargoAncillarySaleAuditHook.checkpointCargoAncillarySaleTaxi("agent", 902L);
        notes = notes + (";" + checkpointCargoAncillarySaleTaxiRes);
        boolean checkCargoAncillarySalePaxRes = VTSCargoAncillarySaleValidator.checkCargoAncillarySalePax(2812L, 1966L);
        if (checkCargoAncillarySalePaxRes) score += 5L;
        long prorateCargoAncillarySaleDaysRes = VTSCargoAncillarySale.prorateCargoAncillarySaleDays(2814L, 2838L, 1291L);
        score += prorateCargoAncillarySaleDaysRes;
        boolean inspectCargoAncillarySaleHangarRes = VTSCargoAncillarySaleValidator.inspectCargoAncillarySaleHangar(2969L, 761L);
        if (inspectCargoAncillarySaleHangarRes) score += 1L;
        long nextRunCargoAncillarySaleHoldRes = VTSCargoAncillarySaleSchedule.nextRunCargoAncillarySaleHold(2545L);
        score += nextRunCargoAncillarySaleHoldRes;
        long longestStreakCargoAncillarySaleSectorRes = VTSCargoAncillarySaleJob.longestStreakCargoAncillarySaleSector(new ArrayList<>(List.of(units * 8L + 12L, units * 8L + 16L, units * 2L + 18L, units * 1L + 17L, units * 1L + 9L)), units * 5L + 14L);
        score += longestStreakCargoAncillarySaleSectorRes;
        List<Long> tallyBandsCargoAncillarySaleWeatherRes = VTSCargoAncillarySaleJob.tallyBandsCargoAncillarySaleWeather(new ArrayList<>(List.of(units * 8L + 30L, units * 7L + 23L, units * 4L + 3L)));
        score += tallyBandsCargoAncillarySaleWeatherRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoAncillarySaleBlockErrorsRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleBlockErrors(units * 5L + 11L, units * 9L + 22L);
        score += vetCargoAncillarySaleBlockErrorsRes;
        double reserveFuelKgCargoAncillarySaleSlottingRes = VTSCargoAncillarySaleCalc.reserveFuelKgCargoAncillarySaleSlotting((double) units * 0.51 + 4.8, (double) units * 3.57 + 24.7, (double) units * 2.21 + 17.0);
        score += (long) reserveFuelKgCargoAncillarySaleSlottingRes;
        String gradeCargoAncillarySaleBlockRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySaleBlock(units * 3L + 30L, units * 5L + 15L, units * 9L + 40L);
        notes = notes + ("|" + gradeCargoAncillarySaleBlockRes);
        double ancillaryShareCargoAncillarySaleLoadRes = VTSCargoAncillarySaleCalc.ancillaryShareCargoAncillarySaleLoad((double) units * 1.6 + 6.1, (double) units * 2.07 + 25.9);
        score += (long) ancillaryShareCargoAncillarySaleLoadRes;
        String summaryCargoAncillarySaleCabinRes = VTSCargoAncillarySaleMapper.summaryCargoAncillarySaleCabin(units * 2L + 31L, "");
        notes = notes + ("|" + summaryCargoAncillarySaleCabinRes);
        long ladderCargoAncillarySaleChargeRes = VTSCargoAncillarySale.ladderCargoAncillarySaleCharge(units * 8L + 28L, units * 3L + 15L);
        score += ladderCargoAncillarySaleChargeRes;
        String labelCargoAncillarySaleDispatchRes = VTSCargoAncillarySaleMapper.labelCargoAncillarySaleDispatch("", units * 3L + 39L);
        notes = notes + ("/" + labelCargoAncillarySaleDispatchRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long smoothCargoAncillarySaleDemandRes = VTSCargoAncillarySale.smoothCargoAncillarySaleDemand(new ArrayList<>(List.of(60L, 33L, 12L, 55L)));
        score += smoothCargoAncillarySaleDemandRes;
        long longestStreakCargoAncillarySaleBeltRes = VTSCargoAncillarySaleJob.longestStreakCargoAncillarySaleBelt(new ArrayList<>(List.of(39L, 77L, 52L, 5L, 17L)), 111L);
        score += longestStreakCargoAncillarySaleBeltRes;
        long missedRunsCargoAncillarySaleKioskRes = VTSCargoAncillarySaleSchedule.missedRunsCargoAncillarySaleKiosk(units * 6L + 6L, units * 8L + 26L);
        score += missedRunsCargoAncillarySaleKioskRes;
        long bestOfferCargoAncillarySaleRes = VTSCargoAncillarySale.bestOfferCargoAncillarySale(units * 7L + 34L, units * 6L + 15L, (units % 2L) == 1L);
        score += bestOfferCargoAncillarySaleRes;
        String checkpointCargoAncillarySaleKioskRes = VTSCargoAncillarySaleAuditHook.checkpointCargoAncillarySaleKiosk("batch", 1529L);
        notes = notes + ("/" + checkpointCargoAncillarySaleKioskRes);
        String viewCargoAncillarySaleTaxiRes = VTSCargoAncillarySaleMapper.viewCargoAncillarySaleTaxi(units * 4L + 13L, "A1");
        notes = notes + ("|" + viewCargoAncillarySaleTaxiRes);
        String encodeCargoAncillarySaleHangarRes = VTSCargoAncillarySaleAdapter.encodeCargoAncillarySaleHangar(2188L);
        notes = notes + (";" + encodeCargoAncillarySaleHangarRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoAncillarySaleUpgradeRes = VTSCargoAncillarySaleMapper.digestCargoAncillarySaleUpgrade(units * 6L + 36L, "B2");
        notes = notes + (";" + digestCargoAncillarySaleUpgradeRes);
        String checkpointCargoAncillarySaleKioskPaxRes = VTSCargoAncillarySaleAuditHook.checkpointCargoAncillarySaleKioskPax("desk", 2167L);
        notes = notes + ("|" + checkpointCargoAncillarySaleKioskPaxRes);
        long checkDigitCargoAncillarySaleRes = VTSCargoAncillarySale.checkDigitCargoAncillarySale(units * 8L + 26L);
        score += checkDigitCargoAncillarySaleRes;
        List<Long> allocateCargoAncillarySaleRes = VTSCargoAncillarySale.allocateCargoAncillarySale(619L, new ArrayList<>(List.of(70L, 84L, 50L, 22L)));
        score += allocateCargoAncillarySaleRes.size();
        String viewCargoAncillarySaleCouponRes = VTSCargoAncillarySaleMapper.viewCargoAncillarySaleCoupon(units * 2L + 8L, "");
        notes = notes + ("|" + viewCargoAncillarySaleCouponRes);
        boolean isDueCargoAncillarySaleDispatchRes = VTSCargoAncillarySaleSchedule.isDueCargoAncillarySaleDispatch(units * 7L + 14L, units * 3L + 2L, units * 3L + 7L);
        if (isDueCargoAncillarySaleDispatchRes) score += 8L;
        List<Long> tallyBandsCargoAncillarySaleTurnRes = VTSCargoAncillarySaleJob.tallyBandsCargoAncillarySaleTurn(new ArrayList<>(List.of(units * 2L + 37L, units * 9L + 20L, units * 2L + 19L, units * 7L + 5L, units * 7L + 12L)));
        score += tallyBandsCargoAncillarySaleTurnRes.size();
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoAncillarySaleDispatchRes = VTSCargoAncillarySaleJob.sampledSumCargoAncillarySaleDispatch(new ArrayList<>(List.of(units * 3L + 10L, units * 9L + 3L, units * 9L + 6L)));
        score += sampledSumCargoAncillarySaleDispatchRes;
        long excessCargoAncillarySaleTowRes = VTSCargoAncillarySaleJob.excessCargoAncillarySaleTow(new ArrayList<>(List.of(units * 3L + 38L, units * 6L + 28L, units * 4L + 16L, units * 8L + 5L, units * 8L + 8L)), units * 7L + 40L);
        score += excessCargoAncillarySaleTowRes;
        List<Long> chunkByLoadCargoAncillarySaleCargoRes = VTSCargoAncillarySaleJob.chunkByLoadCargoAncillarySaleCargo(new ArrayList<>(List.of(57L, 48L, 29L, 88L, 46L)), 1606L);
        score += chunkByLoadCargoAncillarySaleCargoRes.size();
        String decideCargoAncillarySaleTurnScoreRes = VTSCargoAncillarySalePolicy.decideCargoAncillarySaleTurnScore(139L, 292L, 151L);
        notes = notes + ("," + decideCargoAncillarySaleTurnScoreRes);
        String receiveCargoAncillarySaleTaxiRes = VTSCargoAncillarySaleHandler.receiveCargoAncillarySaleTaxi("fulfil", units * 7L + 26L);
        notes = notes + ("/" + receiveCargoAncillarySaleTaxiRes);
        long priceCargoAncillarySaleAncillaryWeightRes = VTSCargoAncillarySale.priceCargoAncillarySaleAncillaryWeight(units * 6L + 9L);
        score += priceCargoAncillarySaleAncillaryWeightRes;
        long envelopeSumCargoAncillarySaleMileageRes = VTSCargoAncillarySaleAdapter.envelopeSumCargoAncillarySaleMileage(new ArrayList<>(List.of(24L, 39L, 23L)));
        score += envelopeSumCargoAncillarySaleMileageRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoAncillarySaleRes = VTSCargoAncillarySale.trimmedAverageCargoAncillarySale(new ArrayList<>(List.of(81L, 20L, 18L, 14L)), new ArrayList<>(List.of(37L, 24L, 78L, 24L, 87L)));
        score += trimmedAverageCargoAncillarySaleRes;
        long longestStreakCargoAncillarySaleLoadRes = VTSCargoAncillarySaleJob.longestStreakCargoAncillarySaleLoad(new ArrayList<>(List.of(14L, 19L, 40L)), 1265L);
        score += longestStreakCargoAncillarySaleLoadRes;
        long validateCargoAncillarySaleStandMaskRes = VTSCargoAncillarySaleValidator.validateCargoAncillarySaleStandMask(units * 5L + 9L, units * 6L + 12L);
        score += validateCargoAncillarySaleStandMaskRes;
        List<Long> rationCargoAncillarySaleRes = VTSCargoAncillarySale.rationCargoAncillarySale(new ArrayList<>(List.of(67L, 60L, 51L)), 543L);
        score += rationCargoAncillarySaleRes.size();
        String respondCargoAncillarySalePalletStrictRes = VTSCargoAncillarySaleHandler.respondCargoAncillarySalePalletStrict("kiosk", 2163L, 24L);
        notes = notes + ("|" + respondCargoAncillarySalePalletStrictRes);
        double turnBufferMinCargoAncillarySalePaxCargoRes = VTSCargoAncillarySaleCalc.turnBufferMinCargoAncillarySalePaxCargo((double) units * 2.81 + 26.2, (double) units * 2.83 + 22.9, (double) units * 3.61 + 13.6, (double) units * 2.42 + 17.1);
        score += (long) turnBufferMinCargoAncillarySalePaxCargoRes;
        String windowNowCargoAncillarySaleBagRes = VTSCargoAncillarySaleSchedule.windowNowCargoAncillarySaleBag(2562L, 105L);
        notes = notes + (";" + windowNowCargoAncillarySaleBagRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoAncillarySaleUpliftMaskRes = VTSCargoAncillarySaleValidator.inspectCargoAncillarySaleUpliftMask(units * 2L + 16L, units * 2L + 24L);
        score += inspectCargoAncillarySaleUpliftMaskRes;
        boolean isDuplicateCargoAncillarySaleRes = VTSCargoAncillarySale.isDuplicateCargoAncillarySale(new ArrayList<>(List.of(51L, 33L, 6L)), 2826L, 658L);
        if (isDuplicateCargoAncillarySaleRes) score += 2L;
        String auditCargoAncillarySaleRes = VTSCargoAncillarySale.auditCargoAncillarySale("agent", "batch", 2970L, 773L);
        notes = notes + ("," + auditCargoAncillarySaleRes);
        String judgeCargoAncillarySaleManifestRes = VTSCargoAncillarySalePolicy.judgeCargoAncillarySaleManifest(units * 6L + 26L, units * 7L + 26L, units * 7L + 30L);
        notes = notes + (";" + judgeCargoAncillarySaleManifestRes);
        long longestStreakCargoAncillarySalePalletRes = VTSCargoAncillarySaleJob.longestStreakCargoAncillarySalePallet(new ArrayList<>(List.of(units * 7L + 36L, units * 4L + 31L, units * 5L + 6L, units * 7L + 32L, units * 5L + 33L)), units * 6L + 31L);
        score += longestStreakCargoAncillarySalePalletRes;
        double ancillaryShareCargoAncillarySaleMileageRes = VTSCargoAncillarySaleCalc.ancillaryShareCargoAncillarySaleMileage((double) units * 1.21 + 7.8, (double) units * 3.56 + 20.4);
        score += (long) ancillaryShareCargoAncillarySaleMileageRes;
        double crewDutyHoursCargoAncillarySaleLoadRes = VTSCargoAncillarySaleCalc.crewDutyHoursCargoAncillarySaleLoad((double) units * 3.94 + 5.0, (double) units * 2.12 + 2.3, (double) units * 3.14 + 24.8);
        score += (long) crewDutyHoursCargoAncillarySaleLoadRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoAncillarySalePaxRes = VTSCargoAncillarySaleCalc.turnBufferMinCargoAncillarySalePax((double) units * 1.63 + 6.6, (double) units * 1.47 + 29.2, (double) units * 2.73 + 21.3, (double) units * 1.46 + 10.9);
        score += (long) turnBufferMinCargoAncillarySalePaxRes;
        String auditCargoAncillarySalePaxRes = VTSCargoAncillarySaleAuditHook.auditCargoAncillarySalePax(caseId + "-d", caseId + "-d", units * 4L + 37L, units * 7L + 12L);
        notes = notes + (";" + auditCargoAncillarySalePaxRes);
        long nearestCargoAncillarySalePointRes = VTSCargoAncillarySale.nearestCargoAncillarySalePoint(units * 8L + 39L, new ArrayList<>(List.of(units * 5L + 28L, units * 3L + 40L, units * 2L + 21L, units * 1L + 36L, units * 9L + 28L)));
        score += nearestCargoAncillarySalePointRes;
        String negotiateCargoAncillarySaleDeiceRes = VTSCargoAncillarySaleAdapter.negotiateCargoAncillarySaleDeice(90L, "BLOCK");
        notes = notes + ("," + negotiateCargoAncillarySaleDeiceRes);
        List<Long> tallyBandsCargoAncillarySaleDispatchRes = VTSCargoAncillarySaleJob.tallyBandsCargoAncillarySaleDispatch(new ArrayList<>(List.of(units * 7L + 18L, units * 9L + 22L, units * 4L + 1L)));
        score += tallyBandsCargoAncillarySaleDispatchRes.size();
        String trailCargoAncillarySaleTurnRes = VTSCargoAncillarySaleAuditHook.trailCargoAncillarySaleTurn("ops", "ops", 1636L, 1431L);
        notes = notes + ("/" + trailCargoAncillarySaleTurnRes);
        String windowNowCargoAncillarySalePalletRes = VTSCargoAncillarySaleSchedule.windowNowCargoAncillarySalePallet(510L, 2841L);
        notes = notes + ("/" + windowNowCargoAncillarySalePalletRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoAncillarySaleGateErrorsRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleGateErrors(2980L, 92L);
        score += vetCargoAncillarySaleGateErrorsRes;
        long cappedAverageCargoAncillarySaleRes = VTSCargoAncillarySale.cappedAverageCargoAncillarySale(new ArrayList<>(List.of(45L, 42L, 70L, 29L)), new ArrayList<>(List.of(42L, 60L, 21L, 43L, 11L)));
        score += cappedAverageCargoAncillarySaleRes;
        String judgeCargoAncillarySaleDispatchRes = VTSCargoAncillarySalePolicy.judgeCargoAncillarySaleDispatch(units * 7L + 9L, units * 2L + 4L, units * 5L + 10L);
        notes = notes + ("/" + judgeCargoAncillarySaleDispatchRes);
        boolean vetCargoAncillarySaleBagOkRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleBagOk(2930L, 2549L);
        if (vetCargoAncillarySaleBagOkRes) score += 8L;
        String stampCargoAncillarySaleRes = VTSCargoAncillarySale.stampCargoAncillarySale("desk", "desk", 1361L, 1818L);
        notes = notes + ("/" + stampCargoAncillarySaleRes);
        String wrapCargoAncillarySaleFuelRes = VTSCargoAncillarySaleAdapter.wrapCargoAncillarySaleFuel("??", units * 3L + 5L);
        notes = notes + ("|" + wrapCargoAncillarySaleFuelRes);
        String classifyCargoAncillarySaleFuelLadderRes = VTSCargoAncillarySalePolicy.classifyCargoAncillarySaleFuelLadder(30L, 206L);
        notes = notes + ("," + classifyCargoAncillarySaleFuelLadderRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoAncillarySaleLoadRes = VTSCargoAncillarySale.classifyCargoAncillarySaleLoad((double) units * 3.9 + 27.4, (double) units * 2.65 + 1.9, (double) units * 3.8 + 22.6);
        notes = notes + ("/" + classifyCargoAncillarySaleLoadRes);
        long runningBalanceCargoAncillarySaleRerouteRes = VTSCargoAncillarySaleJob.runningBalanceCargoAncillarySaleReroute(new ArrayList<>(List.of(65L, 55L, 70L)), 1850L);
        score += runningBalanceCargoAncillarySaleRerouteRes;
        long decodeCargoAncillarySaleConnectRes = VTSCargoAncillarySaleAdapter.decodeCargoAncillarySaleConnect("PAX");
        score += decodeCargoAncillarySaleConnectRes;
        long nextRunCargoAncillarySaleHangarRes = VTSCargoAncillarySaleSchedule.nextRunCargoAncillarySaleHangar(2711L);
        score += nextRunCargoAncillarySaleHangarRes;
        double yieldPerMileCargoAncillarySaleSlotRes = VTSCargoAncillarySaleCalc.yieldPerMileCargoAncillarySaleSlot((double) units * 0.96 + 10.0, (double) units * 2.82 + 11.8);
        score += (long) yieldPerMileCargoAncillarySaleSlotRes;
        String viewCargoAncillarySalePaxRes = VTSCargoAncillarySaleMapper.viewCargoAncillarySalePax(units * 5L + 2L, "B2");
        notes = notes + ("/" + viewCargoAncillarySalePaxRes);
        String snapshotCargoAncillarySaleConnectRes = VTSCargoAncillarySaleMapper.snapshotCargoAncillarySaleConnect(units * 1L + 17L, "");
        notes = notes + ("|" + snapshotCargoAncillarySaleConnectRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoAncillarySaleCabinRes = VTSCargoAncillarySaleCalc.tripFuelKgCargoAncillarySaleCabin((double) units * 2.79 + 13.0, (double) units * 0.99 + 11.9, (double) units * 1.02 + 18.2, (double) units * 2.22 + 21.6);
        score += (long) tripFuelKgCargoAncillarySaleCabinRes;
        long spreadOfCargoAncillarySaleCouponRes = VTSCargoAncillarySaleJob.spreadOfCargoAncillarySaleCoupon(new ArrayList<>(List.of(units * 8L + 3L, units * 2L + 11L, units * 7L + 30L)));
        score += spreadOfCargoAncillarySaleCouponRes;
        String judgeCargoAncillarySaleMealTreeRes = VTSCargoAncillarySalePolicy.judgeCargoAncillarySaleMealTree(206L, 878L, 1946L);
        notes = notes + ("/" + judgeCargoAncillarySaleMealTreeRes);
        String routeCargoAncillarySaleTurnTreeRes = VTSCargoAncillarySalePolicy.routeCargoAncillarySaleTurnTree(units * 4L + 32L, units * 3L + 5L, units * 5L + 26L);
        notes = notes + ("," + routeCargoAncillarySaleTurnTreeRes);
        long reactCargoAncillarySaleBagWeightRes = VTSCargoAncillarySaleHandler.reactCargoAncillarySaleBagWeight("charge", units * 6L + 34L, units * 4L + 38L);
        score += reactCargoAncillarySaleBagWeightRes;
        long weighCargoAncillarySalePriorityRes = VTSCargoAncillarySale.weighCargoAncillarySalePriority(859L, 2638L, 1594L, false);
        score += weighCargoAncillarySalePriorityRes;
        String summaryCargoAncillarySaleRampRes = VTSCargoAncillarySaleMapper.summaryCargoAncillarySaleRamp(units * 4L + 25L, "");
        notes = notes + ("|" + summaryCargoAncillarySaleRampRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAncillarySaleSlottingRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySaleSlotting(units * 5L + 16L, units * 4L + 10L, units * 2L + 6L);
        notes = notes + ("/" + gradeCargoAncillarySaleSlottingRes);
        long spreadOfCargoAncillarySaleConnectRes = VTSCargoAncillarySaleJob.spreadOfCargoAncillarySaleConnect(new ArrayList<>(List.of(units * 3L + 8L, units * 8L + 32L, units * 5L + 19L, units * 4L + 17L, units * 7L + 16L)));
        score += spreadOfCargoAncillarySaleConnectRes;
        String gradeCargoAncillarySaleWeatherMemberRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySaleWeatherMember(180L, 2599L, false);
        notes = notes + ("|" + gradeCargoAncillarySaleWeatherMemberRes);
        String windowNowCargoAncillarySaleSectorRes = VTSCargoAncillarySaleSchedule.windowNowCargoAncillarySaleSector(48L, 211L);
        notes = notes + ("," + windowNowCargoAncillarySaleSectorRes);
        long countOverCargoAncillarySaleRes = VTSCargoAncillarySale.countOverCargoAncillarySale(new ArrayList<>(List.of(units * 6L + 26L, units * 2L + 25L, units * 5L + 33L, units * 1L + 26L)), units * 6L + 17L);
        score += countOverCargoAncillarySaleRes;
        long absorbCargoAncillarySaleCrewAmountRes = VTSCargoAncillarySaleHandler.absorbCargoAncillarySaleCrewAmount("fulfil", units * 8L + 40L, units * 1L + 5L);
        score += absorbCargoAncillarySaleCrewAmountRes;
        boolean vetCargoAncillarySaleBagOkBoardingRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleBagOkBoarding(units * 6L + 34L, units * 8L + 5L);
        if (vetCargoAncillarySaleBagOkBoardingRes) score += 6L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long forecastCargoAncillarySaleRecentRes = VTSCargoAncillarySale.forecastCargoAncillarySaleRecent(new ArrayList<>(List.of(48L, 57L, 64L, 44L)));
        score += forecastCargoAncillarySaleRecentRes;
        String encodeCargoAncillarySaleWeatherRes = VTSCargoAncillarySaleAdapter.encodeCargoAncillarySaleWeather(units * 1L + 35L);
        notes = notes + ("/" + encodeCargoAncillarySaleWeatherRes);
        double deiceFluidLitresCargoAncillarySaleUpliftRes = VTSCargoAncillarySaleCalc.deiceFluidLitresCargoAncillarySaleUplift((double) units * 0.55 + 14.5, (double) units * 2.48 + 28.5, (double) units * 3.03 + 17.1);
        score += (long) deiceFluidLitresCargoAncillarySaleUpliftRes;
        boolean canProcessCargoAncillarySaleRes = VTSCargoAncillarySale.canProcessCargoAncillarySale(units * 5L + 8L, units * 7L + 5L, units * 4L + 13L);
        if (canProcessCargoAncillarySaleRes) score += 2L;
        long locateCargoAncillarySaleTwinRes = VTSCargoAncillarySale.locateCargoAncillarySaleTwin(new ArrayList<>(List.of(56L, 30L, 33L, 83L, 3L)), 2348L, 2540L);
        score += locateCargoAncillarySaleTwinRes;
        long screenCargoAncillarySaleWeatherErrorsRes = VTSCargoAncillarySaleValidator.screenCargoAncillarySaleWeatherErrors(2733L, 63L);
        score += screenCargoAncillarySaleWeatherErrorsRes;
        long handleCargoAncillarySaleFareAmountRes = VTSCargoAncillarySaleHandler.handleCargoAncillarySaleFareAmount("cabin", units * 4L + 40L, units * 5L + 36L);
        score += handleCargoAncillarySaleFareAmountRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoAncillarySaleCargoRes = VTSCargoAncillarySaleJob.batchCountCargoAncillarySaleCargo(new ArrayList<>(List.of(24L, 89L, 44L, 68L, 16L)), 1901L);
        score += batchCountCargoAncillarySaleCargoRes;
        double turnBufferMinCargoAncillarySaleBlockRes = VTSCargoAncillarySaleCalc.turnBufferMinCargoAncillarySaleBlock((double) units * 0.91 + 2.8, (double) units * 2.64 + 13.2, (double) units * 3.15 + 26.0, (double) units * 1.27 + 24.7);
        score += (long) turnBufferMinCargoAncillarySaleBlockRes;
        long bandIndexCargoAncillarySaleRes = VTSCargoAncillarySale.bandIndexCargoAncillarySale(units * 4L + 12L, new ArrayList<>(List.of(units * 3L + 24L, units * 3L + 26L, units * 5L + 35L, units * 1L + 33L, units * 9L + 5L)));
        score += bandIndexCargoAncillarySaleRes;
        double bagExcessFeeCargoAncillarySaleCouponRes = VTSCargoAncillarySaleCalc.bagExcessFeeCargoAncillarySaleCoupon((double) units * 3.05 + 3.3, (double) units * 1.8 + 17.4, (double) units * 0.86 + 22.1, (double) units * 0.54 + 16.9);
        score += (long) bagExcessFeeCargoAncillarySaleCouponRes;
        long decodeCargoAncillarySaleCrewRes = VTSCargoAncillarySaleAdapter.decodeCargoAncillarySaleCrew("CHARGED");
        score += decodeCargoAncillarySaleCrewRes;
        long vetCargoAncillarySaleLoadErrorsRes = VTSCargoAncillarySaleValidator.vetCargoAncillarySaleLoadErrors(units * 7L + 35L, units * 1L + 27L);
        score += vetCargoAncillarySaleLoadErrorsRes;
        long envelopeSumCargoAncillarySaleGateRes = VTSCargoAncillarySaleAdapter.envelopeSumCargoAncillarySaleGate(new ArrayList<>(List.of(units * 5L + 28L, units * 2L + 9L, units * 1L + 24L)));
        score += envelopeSumCargoAncillarySaleGateRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoAncillarySale review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAncillarySaleUpliftScoreRes = VTSCargoAncillarySalePolicy.gradeCargoAncillarySaleUpliftScore(units * 1L + 29L, units * 2L + 38L, units * 6L + 21L);
        notes = notes + (";" + gradeCargoAncillarySaleUpliftScoreRes);
        long staggerCargoAncillarySaleRes = VTSCargoAncillarySale.staggerCargoAncillarySale(1399L, 664L, 2233L);
        score += staggerCargoAncillarySaleRes;
        long nextRunCargoAncillarySaleSlottingRes = VTSCargoAncillarySaleSchedule.nextRunCargoAncillarySaleSlotting(2539L);
        score += nextRunCargoAncillarySaleSlottingRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoAncillarySale(String caseId, long units) {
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
