package com.vantersea.baggagecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoScreeningScan: runs every rule and layer of the entity in steps. */
public final class VTSCargoScreeningScanReview {
    private VTSCargoScreeningScanReview() {}

    // CargoScreeningScan review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoScreeningScanCargoRes = VTSCargoScreeningScanSchedule.missedRunsCargoScreeningScanCargo(units * 6L + 33L, units * 5L + 11L);
        score += missedRunsCargoScreeningScanCargoRes;
        long checkCargoScreeningScanSlottingErrorsRes = VTSCargoScreeningScanValidator.checkCargoScreeningScanSlottingErrors(525L, 2798L);
        score += checkCargoScreeningScanSlottingErrorsRes;
        String snapshotCargoScreeningScanTurnRes = VTSCargoScreeningScanMapper.snapshotCargoScreeningScanTurn(units * 5L + 22L, units * 6L + 15L, units * 1L + 24L);
        notes = notes + ("/" + snapshotCargoScreeningScanTurnRes);
        long staggerCargoScreeningScanRes = VTSCargoScreeningScan.staggerCargoScreeningScan(units * 3L + 12L, units * 3L + 21L, units * 1L + 37L);
        score += staggerCargoScreeningScanRes;
        double delayCompensationCargoScreeningScanPushbackRes = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanPushback((double) units * 1.37 + 29.8, (double) units * 1.82 + 18.3, (double) units * 2.54 + 20.5, (double) units * 3.07 + 1.3, (double) units * 3.17 + 1.3);
        score += (long) delayCompensationCargoScreeningScanPushbackRes;
        long collapseRepeatsCargoScreeningScanLoadRes = VTSCargoScreeningScanJob.collapseRepeatsCargoScreeningScanLoad(new ArrayList<>(List.of(units * 1L + 6L, units * 7L + 4L, units * 4L + 21L, units * 7L + 6L)));
        score += collapseRepeatsCargoScreeningScanLoadRes;
        List<Long> tallyBandsCargoScreeningScanUpgradeRes = VTSCargoScreeningScanJob.tallyBandsCargoScreeningScanUpgrade(new ArrayList<>(List.of(units * 5L + 19L, units * 3L + 34L, units * 7L + 18L, units * 1L + 1L, units * 5L + 7L)));
        score += tallyBandsCargoScreeningScanUpgradeRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoScreeningScanCouponRes = VTSCargoScreeningScanAdapter.decodeCargoScreeningScanCoupon("BELT");
        score += decodeCargoScreeningScanCouponRes;
        double delayCompensationCargoScreeningScanStandRes = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanStand((double) units * 2.97 + 9.1, (double) units * 2.74 + 28.5, (double) units * 3.12 + 27.6, (double) units * 1.48 + 18.7, (double) units * 1.57 + 24.7);
        score += (long) delayCompensationCargoScreeningScanStandRes;
        boolean isDueCargoScreeningScanMealRes = VTSCargoScreeningScanSchedule.isDueCargoScreeningScanMeal(412L, 2486L, 1745L);
        if (isDueCargoScreeningScanMealRes) score += 5L;
        String decideCargoScreeningScanCrewLadderRes = VTSCargoScreeningScanPolicy.decideCargoScreeningScanCrewLadder(units * 4L + 29L, units * 6L + 13L);
        notes = notes + ("|" + decideCargoScreeningScanCrewLadderRes);
        String checkpointCargoScreeningScanGateRes = VTSCargoScreeningScanAuditHook.checkpointCargoScreeningScanGate("batch", 46L);
        notes = notes + ("," + checkpointCargoScreeningScanGateRes);
        long nextOpenDayCargoScreeningScanSlotRes = VTSCargoScreeningScanSchedule.nextOpenDayCargoScreeningScanSlot(2558L, new ArrayList<>(List.of(51L, 82L, 52L)));
        score += nextOpenDayCargoScreeningScanSlotRes;
        long excessCargoScreeningScanApronRes = VTSCargoScreeningScanJob.excessCargoScreeningScanApron(new ArrayList<>(List.of(units * 9L + 26L, units * 8L + 33L, units * 5L + 2L, units * 9L + 28L, units * 3L + 32L)), units * 7L + 26L);
        score += excessCargoScreeningScanApronRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCargoScreeningScanMealRes = VTSCargoScreeningScanAuditHook.severityCargoScreeningScanMeal("agent", 2676L, 719L);
        notes = notes + ("," + severityCargoScreeningScanMealRes);
        long nextOpenDayCargoScreeningScanConnectRes = VTSCargoScreeningScanSchedule.nextOpenDayCargoScreeningScanConnect(2164L, new ArrayList<>(List.of(53L, 67L, 1L, 79L, 6L)));
        score += nextOpenDayCargoScreeningScanConnectRes;
        long excessCargoScreeningScanRampRes = VTSCargoScreeningScanJob.excessCargoScreeningScanRamp(new ArrayList<>(List.of(units * 3L + 6L, units * 9L + 4L, units * 6L + 21L)), units * 8L + 34L);
        score += excessCargoScreeningScanRampRes;
        String stampCargoScreeningScanDispatchLoungeRes = VTSCargoScreeningScanAuditHook.stampCargoScreeningScanDispatchLounge(caseId + "-b", caseId + "-c", units * 8L + 25L, units * 7L + 12L);
        notes = notes + ("," + stampCargoScreeningScanDispatchLoungeRes);
        String wrapCargoScreeningScanBagRes = VTSCargoScreeningScanAdapter.wrapCargoScreeningScanBag("UPLIFT", units * 5L + 19L);
        notes = notes + ("|" + wrapCargoScreeningScanBagRes);
        List<Long> spreadCargoScreeningScanRes = VTSCargoScreeningScan.spreadCargoScreeningScan(683L, new ArrayList<>(List.of(28L, 38L, 19L, 87L, 78L)));
        score += spreadCargoScreeningScanRes.size();
        long reconcileCargoScreeningScanRes = VTSCargoScreeningScan.reconcileCargoScreeningScan(new ArrayList<>(List.of(47L, 64L, 54L, 8L)), new ArrayList<>(List.of(74L, 46L, 73L)), 2716L);
        score += reconcileCargoScreeningScanRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCargoScreeningScanRes = VTSCargoScreeningScan.escalateCargoScreeningScan(1796L, 1254L);
        score += escalateCargoScreeningScanRes;
        String decideCargoScreeningScanHangarTreeRes = VTSCargoScreeningScanPolicy.decideCargoScreeningScanHangarTree(units * 6L + 27L, units * 1L + 22L, units * 4L + 36L);
        notes = notes + ("|" + decideCargoScreeningScanHangarTreeRes);
        boolean validateCargoScreeningScanTurnOkRes = VTSCargoScreeningScanValidator.validateCargoScreeningScanTurnOk(404L, 848L, 259L);
        if (validateCargoScreeningScanTurnOkRes) score += 9L;
        String wrapCargoScreeningScanTaxiRes = VTSCargoScreeningScanAdapter.wrapCargoScreeningScanTaxi("KIOSK", units * 5L + 10L);
        notes = notes + ("|" + wrapCargoScreeningScanTaxiRes);
        String checkpointCargoScreeningScanTurnRes = VTSCargoScreeningScanAuditHook.checkpointCargoScreeningScanTurn("ops", 1295L);
        notes = notes + (";" + checkpointCargoScreeningScanTurnRes);
        boolean isDueCargoScreeningScanFuelRes = VTSCargoScreeningScanSchedule.isDueCargoScreeningScanFuel(units * 1L + 29L, units * 5L + 32L, units * 2L + 26L);
        if (isDueCargoScreeningScanFuelRes) score += 3L;
        long handleCargoScreeningScanDispatchWeightRes = VTSCargoScreeningScanHandler.handleCargoScreeningScanDispatchWeight("lounge", units * 5L + 9L, units * 9L + 30L);
        score += handleCargoScreeningScanDispatchWeightRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCargoScreeningScanRes = VTSCargoScreeningScan.steadyBandCargoScreeningScan(units * 6L + 31L, units * 3L + 32L);
        score += steadyBandCargoScreeningScanRes;
        long spreadOfCargoScreeningScanBoardingRes = VTSCargoScreeningScanJob.spreadOfCargoScreeningScanBoarding(new ArrayList<>(List.of(units * 8L + 38L, units * 2L + 17L, units * 7L + 25L, units * 5L + 33L)));
        score += spreadOfCargoScreeningScanBoardingRes;
        String negotiateCargoScreeningScanBlockRes = VTSCargoScreeningScanAdapter.negotiateCargoScreeningScanBlock(2276L, "DISPATCH");
        notes = notes + ("/" + negotiateCargoScreeningScanBlockRes);
        long inspectCargoScreeningScanSlotMaskRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanSlotMask(units * 7L + 18L, units * 1L + 18L);
        score += inspectCargoScreeningScanSlotMaskRes;
        String stateOfServiceCargoScreeningScanRes = VTSCargoScreeningScan.stateOfServiceCargoScreeningScan(2315L, 482L);
        notes = notes + ("," + stateOfServiceCargoScreeningScanRes);
        List<Long> chunkByLoadCargoScreeningScanMileageRes = VTSCargoScreeningScanJob.chunkByLoadCargoScreeningScanMileage(new ArrayList<>(List.of(units * 4L + 39L, units * 8L + 20L, units * 1L + 2L)), units * 6L + 29L);
        score += chunkByLoadCargoScreeningScanMileageRes.size();
        List<Long> tallyBandsCargoScreeningScanApronRes = VTSCargoScreeningScanJob.tallyBandsCargoScreeningScanApron(new ArrayList<>(List.of(units * 7L + 1L, units * 7L + 6L, units * 1L + 40L)));
        score += tallyBandsCargoScreeningScanApronRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateCargoScreeningScanDaysRes = VTSCargoScreeningScan.prorateCargoScreeningScanDays(units * 3L + 33L, units * 5L + 20L, units * 3L + 9L);
        score += prorateCargoScreeningScanDaysRes;
        long batchCountCargoScreeningScanUpgradeRes = VTSCargoScreeningScanJob.batchCountCargoScreeningScanUpgrade(new ArrayList<>(List.of(38L, 83L, 6L, 75L, 46L)), 1318L);
        score += batchCountCargoScreeningScanUpgradeRes;
        String gradeCargoScreeningScanCouponTreeRes = VTSCargoScreeningScanPolicy.gradeCargoScreeningScanCouponTree(units * 7L + 1L, units * 7L + 13L, units * 8L + 4L);
        notes = notes + ("/" + gradeCargoScreeningScanCouponTreeRes);
        long decodeCargoScreeningScanUpgradeRes = VTSCargoScreeningScanAdapter.decodeCargoScreeningScanUpgrade("CONNECT");
        score += decodeCargoScreeningScanUpgradeRes;
        String encodeCargoScreeningScanSlotRes = VTSCargoScreeningScanAdapter.encodeCargoScreeningScanSlot(units * 9L + 37L);
        notes = notes + (";" + encodeCargoScreeningScanSlotRes);
        String inspectCargoScreeningScanCrewVerdictRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanCrewVerdict(units * 7L + 40L, units * 8L + 21L, units * 8L + 13L);
        notes = notes + ("," + inspectCargoScreeningScanCrewVerdictRes);
        long longestStreakCargoScreeningScanManifestRes = VTSCargoScreeningScanJob.longestStreakCargoScreeningScanManifest(new ArrayList<>(List.of(units * 9L + 18L, units * 2L + 20L, units * 3L + 5L)), units * 3L + 26L);
        score += longestStreakCargoScreeningScanManifestRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoScreeningScanWeatherScoreRes = VTSCargoScreeningScanPolicy.classifyCargoScreeningScanWeatherScore(1522L, 2268L, 2770L);
        notes = notes + ("/" + classifyCargoScreeningScanWeatherScoreRes);
        long grantCargoScreeningScanWithinRes = VTSCargoScreeningScan.grantCargoScreeningScanWithin(units * 2L + 10L, units * 8L + 15L, units * 4L + 30L);
        score += grantCargoScreeningScanWithinRes;
        double reserveFuelKgCargoScreeningScanCouponRes = VTSCargoScreeningScanCalc.reserveFuelKgCargoScreeningScanCoupon((double) units * 3.13 + 24.7, (double) units * 1.91 + 15.0, (double) units * 2.62 + 25.1);
        score += (long) reserveFuelKgCargoScreeningScanCouponRes;
        long nextRunCargoScreeningScanBlockRes = VTSCargoScreeningScanSchedule.nextRunCargoScreeningScanBlock(261L);
        score += nextRunCargoScreeningScanBlockRes;
        boolean isEligibleCargoScreeningScanRes = VTSCargoScreeningScan.isEligibleCargoScreeningScan(units * 6L + 13L, units * 4L + 15L, units * 4L + 18L);
        if (isEligibleCargoScreeningScanRes) score += 4L;
        String classifyCargoScreeningScanConnectTreeRes = VTSCargoScreeningScanPolicy.classifyCargoScreeningScanConnectTree(units * 2L + 9L, units * 6L + 32L, units * 5L + 28L);
        notes = notes + ("|" + classifyCargoScreeningScanConnectTreeRes);
        String snapshotCargoScreeningScanWeatherFuelRes = VTSCargoScreeningScanMapper.snapshotCargoScreeningScanWeatherFuel(units * 3L + 3L, units * 7L + 37L);
        notes = notes + ("," + snapshotCargoScreeningScanWeatherFuelRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoScreeningScanKioskRes = VTSCargoScreeningScanMapper.viewCargoScreeningScanKiosk(units * 9L + 40L, units * 8L + 14L);
        notes = notes + ("|" + viewCargoScreeningScanKioskRes);
        String rateCargoScreeningScanPaxLadderRes = VTSCargoScreeningScanPolicy.rateCargoScreeningScanPaxLadder(2831L, 1576L);
        notes = notes + ("/" + rateCargoScreeningScanPaxLadderRes);
        long modularCargoScreeningScanKeyRes = VTSCargoScreeningScan.modularCargoScreeningScanKey(135L);
        score += modularCargoScreeningScanKeyRes;
        double crewDutyHoursCargoScreeningScanMileageRes = VTSCargoScreeningScanCalc.crewDutyHoursCargoScreeningScanMileage((double) units * 0.69 + 18.7, (double) units * 2.48 + 6.4, (double) units * 0.74 + 5.1);
        score += (long) crewDutyHoursCargoScreeningScanMileageRes;
        boolean enforceCargoScreeningScanLimitRes = VTSCargoScreeningScan.enforceCargoScreeningScanLimit(43.9, 91.3, 65.2);
        if (enforceCargoScreeningScanLimitRes) score += 9L;
        double ancillaryShareCargoScreeningScanRadarRes = VTSCargoScreeningScanCalc.ancillaryShareCargoScreeningScanRadar((double) units * 2.6 + 3.9, (double) units * 1.07 + 3.4);
        score += (long) ancillaryShareCargoScreeningScanRadarRes;
        String routeCargoScreeningScanMealScoreRes = VTSCargoScreeningScanPolicy.routeCargoScreeningScanMealScore(292L, 436L, 1240L);
        notes = notes + ("/" + routeCargoScreeningScanMealScoreRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCargoScreeningScanRes = VTSCargoScreeningScan.ageCargoScreeningScan(units * 9L + 29L, units * 7L + 27L);
        score += ageCargoScreeningScanRes;
        long tallyCargoScreeningScanCrewFactorRes = VTSCargoScreeningScan.tallyCargoScreeningScanCrewFactor(units * 3L + 24L);
        score += tallyCargoScreeningScanCrewFactorRes;
        double delayCompensationCargoScreeningScanTaxiRes = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanTaxi((double) units * 3.62 + 27.3, (double) units * 1.18 + 16.7, (double) units * 1.48 + 7.2, (double) units * 1.21 + 27.1, (double) units * 0.64 + 25.8);
        score += (long) delayCompensationCargoScreeningScanTaxiRes;
        String wrapCargoScreeningScanPushbackRes = VTSCargoScreeningScanAdapter.wrapCargoScreeningScanPushback("FUEL", 930L);
        notes = notes + (";" + wrapCargoScreeningScanPushbackRes);
        double yieldPerMileCargoScreeningScanBeltRes = VTSCargoScreeningScanCalc.yieldPerMileCargoScreeningScanBelt((double) units * 0.91 + 5.8, (double) units * 2.11 + 12.5);
        score += (long) yieldPerMileCargoScreeningScanBeltRes;
        String snapshotCargoScreeningScanWeatherRes = VTSCargoScreeningScanMapper.snapshotCargoScreeningScanWeather(units * 9L + 6L, units * 3L + 17L);
        notes = notes + ("/" + snapshotCargoScreeningScanWeatherRes);
        String checkCargoScreeningScanCouponVerdictRes = VTSCargoScreeningScanValidator.checkCargoScreeningScanCouponVerdict(2785L, 358L);
        notes = notes + (";" + checkCargoScreeningScanCouponVerdictRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessCargoScreeningScanRes = VTSCargoScreeningScan.canProcessCargoScreeningScan(units * 3L + 33L, units * 9L + 13L, units * 9L + 34L);
        if (canProcessCargoScreeningScanRes) score += 6L;
        String windowNowCargoScreeningScanStandRes = VTSCargoScreeningScanSchedule.windowNowCargoScreeningScanStand(480L, 2364L);
        notes = notes + ("," + windowNowCargoScreeningScanStandRes);
        long excessCargoScreeningScanBlockRes = VTSCargoScreeningScanJob.excessCargoScreeningScanBlock(new ArrayList<>(List.of(40L, 38L, 90L, 33L, 67L)), 2894L);
        score += excessCargoScreeningScanBlockRes;
        String encodeCargoScreeningScanUpliftRes = VTSCargoScreeningScanAdapter.encodeCargoScreeningScanUplift(units * 8L + 3L);
        notes = notes + ("," + encodeCargoScreeningScanUpliftRes);
        long parityCargoScreeningScanRes = VTSCargoScreeningScan.parityCargoScreeningScan(1381L);
        score += parityCargoScreeningScanRes;
        String receiveCargoScreeningScanTaxiRes = VTSCargoScreeningScanHandler.receiveCargoScreeningScanTaxi("unknown", 151L);
        notes = notes + ("," + receiveCargoScreeningScanTaxiRes);
        boolean absorbCargoScreeningScanRadarAcceptsRes = VTSCargoScreeningScanHandler.absorbCargoScreeningScanRadarAccepts("unknown", units * 1L + 39L, units * 6L + 20L);
        if (absorbCargoScreeningScanRadarAcceptsRes) score += 2L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCargoScreeningScanMealAcceptsRes = VTSCargoScreeningScanHandler.respondCargoScreeningScanMealAccepts("scan", 84L, 2470L);
        if (respondCargoScreeningScanMealAcceptsRes) score += 3L;
        String negotiateCargoScreeningScanTailRes = VTSCargoScreeningScanAdapter.negotiateCargoScreeningScanTail(1234L, "PALLET");
        notes = notes + ("|" + negotiateCargoScreeningScanTailRes);
        long vetCargoScreeningScanRampMaskRes = VTSCargoScreeningScanValidator.vetCargoScreeningScanRampMask(units * 8L + 34L, units * 4L + 20L, units * 4L + 40L);
        score += vetCargoScreeningScanRampMaskRes;
        long quoteCargoScreeningScanLoungeFactorRes = VTSCargoScreeningScan.quoteCargoScreeningScanLoungeFactor(2481L);
        score += quoteCargoScreeningScanLoungeFactorRes;
        String windowForCargoScreeningScanRes = VTSCargoScreeningScan.windowForCargoScreeningScan(units * 8L + 10L, units * 8L + 1L);
        notes = notes + ("," + windowForCargoScreeningScanRes);
        double tripFuelKgCargoScreeningScanLoungeRes = VTSCargoScreeningScanCalc.tripFuelKgCargoScreeningScanLounge((double) units * 1.15 + 17.9, (double) units * 3.96 + 8.7, (double) units * 2.09 + 8.2, (double) units * 0.78 + 29.7);
        score += (long) tripFuelKgCargoScreeningScanLoungeRes;
        String summaryCargoScreeningScanGalleyRes = VTSCargoScreeningScanMapper.summaryCargoScreeningScanGalley(units * 4L + 14L, units * 1L + 36L, units * 8L + 30L);
        notes = notes + ("/" + summaryCargoScreeningScanGalleyRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCargoScreeningScanRes = VTSCargoScreeningScan.freeUnitCargoScreeningScan(18L, 956L);
        score += freeUnitCargoScreeningScanRes;
        String inspectCargoScreeningScanPushbackNotesRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanPushbackNotes(units * 9L + 9L, units * 3L + 5L, units * 9L + 20L);
        notes = notes + ("/" + inspectCargoScreeningScanPushbackNotesRes);
        long missedRunsCargoScreeningScanBlockRes = VTSCargoScreeningScanSchedule.missedRunsCargoScreeningScanBlock(422L, 1372L);
        score += missedRunsCargoScreeningScanBlockRes;
        long discountCargoScreeningScanRes = VTSCargoScreeningScan.discountCargoScreeningScan(units * 9L + 9L, units * 4L + 16L, (units % 2L) == 0L);
        score += discountCargoScreeningScanRes;
        String routeCargoScreeningScanPalletScoreRes = VTSCargoScreeningScanPolicy.routeCargoScreeningScanPalletScore(units * 8L + 12L, units * 3L + 13L, units * 4L + 29L);
        notes = notes + ("," + routeCargoScreeningScanPalletScoreRes);
        boolean validateCargoScreeningScanWeatherOkRes = VTSCargoScreeningScanValidator.validateCargoScreeningScanWeatherOk(units * 3L + 32L, units * 6L + 26L);
        if (validateCargoScreeningScanWeatherOkRes) score += 7L;
        long dominantCargoScreeningScanLineRes = VTSCargoScreeningScan.dominantCargoScreeningScanLine(new ArrayList<>(List.of(units * 9L + 35L, units * 1L + 27L, units * 7L + 15L, units * 4L + 22L, units * 6L + 4L)), new ArrayList<>(List.of(units * 9L + 30L, units * 7L + 21L, units * 3L + 11L, units * 8L + 31L, units * 3L + 3L)));
        score += dominantCargoScreeningScanLineRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCargoScreeningScanRes = VTSCargoScreeningScan.withinLimitCargoScreeningScan((double) units * 2.36 + 19.5, (double) units * 3.56 + 22.4, (double) units * 2.57 + 7.7);
        if (withinLimitCargoScreeningScanRes) score += 6L;
        long receiveCargoScreeningScanLoadAmountRes = VTSCargoScreeningScanHandler.receiveCargoScreeningScanLoadAmount("scan", 1061L, 2941L);
        score += receiveCargoScreeningScanLoadAmountRes;
        long inspectCargoScreeningScanTowMaskRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanTowMask(units * 6L + 5L, units * 6L + 5L);
        score += inspectCargoScreeningScanTowMaskRes;
        String stampCargoScreeningScanConnectRes = VTSCargoScreeningScanAuditHook.stampCargoScreeningScanConnect(caseId + "-d", caseId + "-b", units * 6L + 3L, units * 9L + 16L);
        notes = notes + ("," + stampCargoScreeningScanConnectRes);
        double delayCompensationCargoScreeningScanMealRes = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanMeal((double) units * 2.28 + 5.6, (double) units * 0.71 + 24.9, (double) units * 1.13 + 5.1, (double) units * 0.65 + 7.9, (double) units * 2.24 + 5.8);
        score += (long) delayCompensationCargoScreeningScanMealRes;
        double crewDutyHoursCargoScreeningScanLoungeRes = VTSCargoScreeningScanCalc.crewDutyHoursCargoScreeningScanLounge((double) units * 0.59 + 27.1, (double) units * 2.52 + 8.7, (double) units * 0.54 + 23.3);
        score += (long) crewDutyHoursCargoScreeningScanLoungeRes;
        boolean isDuplicateCargoScreeningScanRes = VTSCargoScreeningScan.isDuplicateCargoScreeningScan(new ArrayList<>(List.of(53L, 67L, 39L, 34L, 13L)), 2936L, 2365L);
        if (isDuplicateCargoScreeningScanRes) score += 1L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCargoScreeningScanDispatchNotesRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanDispatchNotes(units * 4L + 1L, units * 7L + 1L);
        notes = notes + ("," + inspectCargoScreeningScanDispatchNotesRes);
        long sampledSumCargoScreeningScanHangarRes = VTSCargoScreeningScanJob.sampledSumCargoScreeningScanHangar(new ArrayList<>(List.of(36L, 67L, 74L)));
        score += sampledSumCargoScreeningScanHangarRes;
        String slotForCargoScreeningScanRes = VTSCargoScreeningScan.slotForCargoScreeningScan(units * 6L + 16L, units * 5L + 8L);
        notes = notes + ("," + slotForCargoScreeningScanRes);
        String checkpointCargoScreeningScanConnectRes = VTSCargoScreeningScanAuditHook.checkpointCargoScreeningScanConnect("batch", 2785L);
        notes = notes + ("," + checkpointCargoScreeningScanConnectRes);
        long spreadOfCargoScreeningScanStandRes = VTSCargoScreeningScanJob.spreadOfCargoScreeningScanStand(new ArrayList<>(List.of(units * 8L + 19L, units * 2L + 32L, units * 5L + 35L, units * 9L + 23L, units * 1L + 30L)));
        score += spreadOfCargoScreeningScanStandRes;
        double deiceFluidLitresCargoScreeningScanUpliftRes = VTSCargoScreeningScanCalc.deiceFluidLitresCargoScreeningScanUplift((double) units * 3.06 + 2.3, (double) units * 1.52 + 14.3, (double) units * 2.25 + 12.8);
        score += (long) deiceFluidLitresCargoScreeningScanUpliftRes;
        long nextRunCargoScreeningScanMealRes = VTSCargoScreeningScanSchedule.nextRunCargoScreeningScanMeal(2406L);
        score += nextRunCargoScreeningScanMealRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoScreeningScanGalleyScoreRes = VTSCargoScreeningScanPolicy.judgeCargoScreeningScanGalleyScore(695L, 715L, 2447L);
        notes = notes + ("|" + judgeCargoScreeningScanGalleyScoreRes);
        double crewDutyHoursCargoScreeningScanCabinRes = VTSCargoScreeningScanCalc.crewDutyHoursCargoScreeningScanCabin((double) units * 3.94 + 29.3, (double) units * 3.96 + 5.2, (double) units * 2.92 + 10.1);
        score += (long) crewDutyHoursCargoScreeningScanCabinRes;
        long penaltyCargoScreeningScanDelayRes = VTSCargoScreeningScan.penaltyCargoScreeningScanDelay(2896L, 957L);
        score += penaltyCargoScreeningScanDelayRes;
        double ancillaryShareCargoScreeningScanDispatchRes = VTSCargoScreeningScanCalc.ancillaryShareCargoScreeningScanDispatch((double) units * 1.44 + 29.0, (double) units * 3.96 + 18.8);
        score += (long) ancillaryShareCargoScreeningScanDispatchRes;
        String encodeCargoScreeningScanRerouteRes = VTSCargoScreeningScanAdapter.encodeCargoScreeningScanReroute(1586L);
        notes = notes + ("|" + encodeCargoScreeningScanRerouteRes);
        String viewCargoScreeningScanDispatchRes = VTSCargoScreeningScanMapper.viewCargoScreeningScanDispatch(units * 2L + 10L, units * 8L + 5L);
        notes = notes + ("/" + viewCargoScreeningScanDispatchRes);
        long spreadOfCargoScreeningScanPushbackRes = VTSCargoScreeningScanJob.spreadOfCargoScreeningScanPushback(new ArrayList<>(List.of(units * 5L + 35L, units * 5L + 35L, units * 8L + 14L, units * 4L + 19L, units * 3L + 32L)));
        score += spreadOfCargoScreeningScanPushbackRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoScreeningScanFareRes = VTSCargoScreeningScanMapper.summaryCargoScreeningScanFare(units * 8L + 28L, units * 4L + 5L, units * 6L + 22L);
        notes = notes + ("," + summaryCargoScreeningScanFareRes);
        long collapseRepeatsCargoScreeningScanDispatchRes = VTSCargoScreeningScanJob.collapseRepeatsCargoScreeningScanDispatch(new ArrayList<>(List.of(32L, 10L, 55L, 89L)));
        score += collapseRepeatsCargoScreeningScanDispatchRes;
        String routeCargoScreeningScanCrewLadderRes = VTSCargoScreeningScanPolicy.routeCargoScreeningScanCrewLadder(753L, 487L);
        notes = notes + ("/" + routeCargoScreeningScanCrewLadderRes);
        String snapshotCargoScreeningScanPushbackRes = VTSCargoScreeningScanMapper.snapshotCargoScreeningScanPushback(units * 2L + 12L, units * 6L + 28L);
        notes = notes + ("|" + snapshotCargoScreeningScanPushbackRes);
        String trailCargoScreeningScanCargoRes = VTSCargoScreeningScanAuditHook.trailCargoScreeningScanCargo(caseId + "-d", caseId + "-d", units * 8L + 3L, units * 4L + 9L);
        notes = notes + ("|" + trailCargoScreeningScanCargoRes);
        long receiveCargoScreeningScanPalletAmountRes = VTSCargoScreeningScanHandler.receiveCargoScreeningScanPalletAmount("scan", units * 8L + 5L, units * 4L + 4L);
        score += receiveCargoScreeningScanPalletAmountRes;
        String digestCargoScreeningScanPalletRes = VTSCargoScreeningScanMapper.digestCargoScreeningScanPallet(units * 1L + 17L, units * 1L + 22L, units * 1L + 17L);
        notes = notes + (";" + digestCargoScreeningScanPalletRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoScreeningScanRampRes = VTSCargoScreeningScanCalc.tripFuelKgCargoScreeningScanRamp((double) units * 3.67 + 13.8, (double) units * 2.97 + 23.4, (double) units * 1.26 + 2.1, (double) units * 2.41 + 25.3);
        score += (long) tripFuelKgCargoScreeningScanRampRes;
        boolean flagRepeatCargoScreeningScanRes = VTSCargoScreeningScan.flagRepeatCargoScreeningScan(new ArrayList<>(List.of(37L, 84L, 62L, 36L)), 2612L, 1997L);
        if (flagRepeatCargoScreeningScanRes) score += 4L;
        long reactCargoScreeningScanPalletAmountRes = VTSCargoScreeningScanHandler.reactCargoScreeningScanPalletAmount("unknown", 328L, 667L);
        score += reactCargoScreeningScanPalletAmountRes;
        String routeCargoScreeningScanPaxLadderRes = VTSCargoScreeningScanPolicy.routeCargoScreeningScanPaxLadder(1540L, 1465L);
        notes = notes + ("/" + routeCargoScreeningScanPaxLadderRes);
        long decodeCargoScreeningScanGateRes = VTSCargoScreeningScanAdapter.decodeCargoScreeningScanGate("QUEUED");
        score += decodeCargoScreeningScanGateRes;
        String judgeCargoScreeningScanSlotRes = VTSCargoScreeningScanPolicy.judgeCargoScreeningScanSlot(1817L, 2590L, 1778L);
        notes = notes + (";" + judgeCargoScreeningScanSlotRes);
        long absorbCargoScreeningScanSlotAmountRes = VTSCargoScreeningScanHandler.absorbCargoScreeningScanSlotAmount("clear", units * 1L + 3L, units * 6L + 29L);
        score += absorbCargoScreeningScanSlotAmountRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCargoScreeningScanOutlookRes = VTSCargoScreeningScan.trendCargoScreeningScanOutlook(new ArrayList<>(List.of(56L, 37L, 64L)), 593L);
        score += trendCargoScreeningScanOutlookRes;
        double reserveFuelKgCargoScreeningScanRampRes = VTSCargoScreeningScanCalc.reserveFuelKgCargoScreeningScanRamp((double) units * 2.7 + 3.4, (double) units * 2.72 + 28.9, (double) units * 3.63 + 22.6);
        score += (long) reserveFuelKgCargoScreeningScanRampRes;
        double delayCompensationCargoScreeningScanSlottingRes = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanSlotting((double) units * 1.26 + 28.1, (double) units * 2.43 + 22.3, (double) units * 1.16 + 8.9, (double) units * 1.61 + 29.9, (double) units * 3.95 + 20.0);
        score += (long) delayCompensationCargoScreeningScanSlottingRes;
        String rateCargoScreeningScanBagScoreRes = VTSCargoScreeningScanPolicy.rateCargoScreeningScanBagScore(units * 1L + 32L, units * 3L + 18L, units * 5L + 21L);
        notes = notes + (";" + rateCargoScreeningScanBagScoreRes);
        String snapshotCargoScreeningScanBlockRes = VTSCargoScreeningScanMapper.snapshotCargoScreeningScanBlock(units * 8L + 6L, units * 5L + 12L);
        notes = notes + ("/" + snapshotCargoScreeningScanBlockRes);
        boolean respondCargoScreeningScanBlockAcceptsRes = VTSCargoScreeningScanHandler.respondCargoScreeningScanBlockAccepts("cabin", units * 1L + 6L, units * 4L + 2L);
        if (respondCargoScreeningScanBlockAcceptsRes) score += 8L;
        long apportionCargoScreeningScanRes = VTSCargoScreeningScan.apportionCargoScreeningScan(2318L, 1286L, 1978L);
        score += apportionCargoScreeningScanRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoScreeningScanKioskRes = VTSCargoScreeningScanJob.batchCountCargoScreeningScanKiosk(new ArrayList<>(List.of(74L, 64L, 51L, 84L)), 2913L);
        score += batchCountCargoScreeningScanKioskRes;
        String decideCargoScreeningScanKioskLadderRes = VTSCargoScreeningScanPolicy.decideCargoScreeningScanKioskLadder(units * 8L + 30L, units * 6L + 9L);
        notes = notes + ("," + decideCargoScreeningScanKioskLadderRes);
        long inspectCargoScreeningScanRerouteErrorsRes = VTSCargoScreeningScanValidator.inspectCargoScreeningScanRerouteErrors(units * 8L + 27L, units * 2L + 39L, units * 4L + 32L);
        score += inspectCargoScreeningScanRerouteErrorsRes;
        String decideCargoScreeningScanCrewMemberRes = VTSCargoScreeningScanPolicy.decideCargoScreeningScanCrewMember(units * 9L + 24L, units * 2L + 36L, (units % 2L) == 0L);
        notes = notes + (";" + decideCargoScreeningScanCrewMemberRes);
        String classifyCargoScreeningScanRampScoreRes = VTSCargoScreeningScanPolicy.classifyCargoScreeningScanRampScore(2798L, 323L, 430L);
        notes = notes + ("|" + classifyCargoScreeningScanRampScoreRes);
        String digestCargoScreeningScanPaxRes = VTSCargoScreeningScanMapper.digestCargoScreeningScanPax(units * 9L + 3L, units * 5L + 30L);
        notes = notes + (";" + digestCargoScreeningScanPaxRes);
        long luhnCargoScreeningScanReferenceRes = VTSCargoScreeningScan.luhnCargoScreeningScanReference(units * 1L + 38L);
        score += luhnCargoScreeningScanReferenceRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoScreeningScanBlockRes = VTSCargoScreeningScanAdapter.decodeCargoScreeningScanBlock("DISPATCH");
        score += decodeCargoScreeningScanBlockRes;
        long countOverCargoScreeningScanRes = VTSCargoScreeningScan.countOverCargoScreeningScan(new ArrayList<>(List.of(24L, 57L, 50L)), 1790L);
        score += countOverCargoScreeningScanRes;
        long backoffCargoScreeningScanRes = VTSCargoScreeningScan.backoffCargoScreeningScan(574L, 2081L, 1481L);
        score += backoffCargoScreeningScanRes;
        long scoreCargoScreeningScanRes = VTSCargoScreeningScan.scoreCargoScreeningScan(1947L, 2851L, 194L, true);
        score += scoreCargoScreeningScanRes;
        String negotiateCargoScreeningScanFareRes = VTSCargoScreeningScanAdapter.negotiateCargoScreeningScanFare(2166L, "MEAL");
        notes = notes + ("|" + negotiateCargoScreeningScanFareRes);
        long longestStreakCargoScreeningScanPushbackRes = VTSCargoScreeningScanJob.longestStreakCargoScreeningScanPushback(new ArrayList<>(List.of(units * 2L + 10L, units * 3L + 40L, units * 9L + 9L, units * 6L + 13L)), units * 1L + 36L);
        score += longestStreakCargoScreeningScanPushbackRes;
        long absorbCargoScreeningScanUpliftWeightRes = VTSCargoScreeningScanHandler.absorbCargoScreeningScanUpliftWeight("crew", 28L, 2243L);
        score += absorbCargoScreeningScanUpliftWeightRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoScreeningScanDispatchRes = VTSCargoScreeningScanAuditHook.stampCargoScreeningScanDispatch("agent", "desk", 751L, 1086L);
        notes = notes + (";" + stampCargoScreeningScanDispatchRes);
        long spreadOfCargoScreeningScanTowRes = VTSCargoScreeningScanJob.spreadOfCargoScreeningScanTow(new ArrayList<>(List.of(units * 4L + 4L, units * 9L + 17L, units * 1L + 1L, units * 7L + 13L)));
        score += spreadOfCargoScreeningScanTowRes;
        long accrueLateCargoScreeningScanRes = VTSCargoScreeningScan.accrueLateCargoScreeningScan(811L, 1018L);
        score += accrueLateCargoScreeningScanRes;
        long longestStreakCargoScreeningScanBlockRes = VTSCargoScreeningScanJob.longestStreakCargoScreeningScanBlock(new ArrayList<>(List.of(units * 3L + 10L, units * 2L + 21L, units * 9L + 10L, units * 4L + 31L, units * 6L + 20L)), units * 4L + 29L);
        score += longestStreakCargoScreeningScanBlockRes;
        long decayedCargoScreeningScanBalanceRes = VTSCargoScreeningScan.decayedCargoScreeningScanBalance(2056L, 824L);
        score += decayedCargoScreeningScanBalanceRes;
        long priceCargoScreeningScanPalletRatioRes = VTSCargoScreeningScan.priceCargoScreeningScanPalletRatio(units * 6L + 25L);
        score += priceCargoScreeningScanPalletRatioRes;
        String stampCargoScreeningScanRes = VTSCargoScreeningScan.stampCargoScreeningScan("batch", "desk", 1900L, 1429L);
        notes = notes + (";" + stampCargoScreeningScanRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoScreeningScanCabinRes = VTSCargoScreeningScanCalc.deiceFluidLitresCargoScreeningScanCabin((double) units * 0.91 + 19.9, (double) units * 3.1 + 20.2, (double) units * 1.11 + 23.9);
        score += (long) deiceFluidLitresCargoScreeningScanCabinRes;
        String windowNowCargoScreeningScanHoldRes = VTSCargoScreeningScanSchedule.windowNowCargoScreeningScanHold(1197L, 1958L);
        notes = notes + ("," + windowNowCargoScreeningScanHoldRes);
        String viewCargoScreeningScanApronRes = VTSCargoScreeningScanMapper.viewCargoScreeningScanApron(units * 6L + 13L, units * 9L + 14L);
        notes = notes + ("|" + viewCargoScreeningScanApronRes);
        String handleCargoScreeningScanDeiceStrictRes = VTSCargoScreeningScanHandler.handleCargoScreeningScanDeiceStrict("clear", 1935L, 43L);
        notes = notes + ("/" + handleCargoScreeningScanDeiceStrictRes);
        long smoothCargoScreeningScanDemandRes = VTSCargoScreeningScan.smoothCargoScreeningScanDemand(new ArrayList<>(List.of(62L, 31L, 46L)));
        score += smoothCargoScreeningScanDemandRes;
        long checkCargoScreeningScanUpgradeMaskRes = VTSCargoScreeningScanValidator.checkCargoScreeningScanUpgradeMask(units * 6L + 25L, units * 4L + 30L);
        score += checkCargoScreeningScanUpgradeMaskRes;
        long runningBalanceCargoScreeningScanConnectRes = VTSCargoScreeningScanJob.runningBalanceCargoScreeningScanConnect(new ArrayList<>(List.of(38L, 79L, 12L, 60L, 4L)), 311L);
        score += runningBalanceCargoScreeningScanConnectRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCargoScreeningScanRes = VTSCargoScreeningScan.netDifferenceCargoScreeningScan(new ArrayList<>(List.of(6L, 21L, 50L, 2L, 28L)), new ArrayList<>(List.of(54L, 48L, 82L)), 2485L);
        score += netDifferenceCargoScreeningScanRes;
        long batchCountCargoScreeningScanTailRes = VTSCargoScreeningScanJob.batchCountCargoScreeningScanTail(new ArrayList<>(List.of(87L, 31L, 6L)), 1368L);
        score += batchCountCargoScreeningScanTailRes;
        String handleCargoScreeningScanDispatchRes = VTSCargoScreeningScanHandler.handleCargoScreeningScanDispatch("clear", units * 8L + 2L);
        notes = notes + ("/" + handleCargoScreeningScanDispatchRes);
        long batchCountCargoScreeningScanGateRes = VTSCargoScreeningScanJob.batchCountCargoScreeningScanGate(new ArrayList<>(List.of(83L, 6L, 86L)), 820L);
        score += batchCountCargoScreeningScanGateRes;
        long nextOpenDayCargoScreeningScanSlottingRes = VTSCargoScreeningScanSchedule.nextOpenDayCargoScreeningScanSlotting(1354L, new ArrayList<>(List.of(51L, 35L, 53L)));
        score += nextOpenDayCargoScreeningScanSlottingRes;
        long carryOverCargoScreeningScanRes = VTSCargoScreeningScan.carryOverCargoScreeningScan(1429L, 1859L, 1690L);
        score += carryOverCargoScreeningScanRes;
        long bestOfferCargoScreeningScanRes = VTSCargoScreeningScan.bestOfferCargoScreeningScan(2008L, 2320L, false);
        score += bestOfferCargoScreeningScanRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoScreeningScan review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoScreeningScanLoungeRes = VTSCargoScreeningScanPolicy.classifyCargoScreeningScanLounge(809L, 2368L, 2072L);
        notes = notes + ("/" + classifyCargoScreeningScanLoungeRes);
        long missedRunsCargoScreeningScanHoldRes = VTSCargoScreeningScanSchedule.missedRunsCargoScreeningScanHold(2133L, 159L);
        score += missedRunsCargoScreeningScanHoldRes;
        String encodeCargoScreeningScanGalleyRes = VTSCargoScreeningScanAdapter.encodeCargoScreeningScanGalley(units * 9L + 10L);
        notes = notes + ("," + encodeCargoScreeningScanGalleyRes);
        long longestStreakCargoScreeningScanMealRes = VTSCargoScreeningScanJob.longestStreakCargoScreeningScanMeal(new ArrayList<>(List.of(units * 8L + 6L, units * 9L + 26L, units * 2L + 35L, units * 7L + 37L, units * 9L + 38L)), units * 8L + 39L);
        score += longestStreakCargoScreeningScanMealRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoScreeningScan(String caseId, long units) {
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
