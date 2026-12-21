package com.vantersea.turnaround;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one GroundVehicle: runs every rule and layer of the entity in steps. */
public final class VTSGroundVehicleReview {
    private VTSGroundVehicleReview() {}

    // GroundVehicle review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountGroundVehicleTaxiRes = VTSGroundVehicleJob.batchCountGroundVehicleTaxi(new ArrayList<>(List.of(32L, 26L, 43L, 48L, 81L)), 1250L);
        score += batchCountGroundVehicleTaxiRes;
        String screenGroundVehicleRampNotesRes = VTSGroundVehicleValidator.screenGroundVehicleRampNotes(102L, 1649L);
        notes = notes + ("/" + screenGroundVehicleRampNotesRes);
        long nextRunGroundVehicleWeatherRes = VTSGroundVehicleSchedule.nextRunGroundVehicleWeather(158L);
        score += nextRunGroundVehicleWeatherRes;
        String gradeGroundVehicleMealScoreRes = VTSGroundVehiclePolicy.gradeGroundVehicleMealScore(913L, 1159L, 998L);
        notes = notes + ("|" + gradeGroundVehicleMealScoreRes);
        long excessGroundVehicleRadarRes = VTSGroundVehicleJob.excessGroundVehicleRadar(new ArrayList<>(List.of(77L, 26L, 27L, 49L, 12L)), 811L);
        score += excessGroundVehicleRadarRes;
        long excessGroundVehicleHoldRes = VTSGroundVehicleJob.excessGroundVehicleHold(new ArrayList<>(List.of(units * 2L + 40L, units * 4L + 19L, units * 9L + 40L)), units * 7L + 39L);
        score += excessGroundVehicleHoldRes;
        String rateGroundVehicleCabinLadderRes = VTSGroundVehiclePolicy.rateGroundVehicleCabinLadder(35L, 15L);
        notes = notes + ("/" + rateGroundVehicleCabinLadderRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueGroundVehicleGalleyRes = VTSGroundVehicleSchedule.isDueGroundVehicleGalley(2629L, 134L, 923L);
        if (isDueGroundVehicleGalleyRes) score += 4L;
        long batchCountGroundVehicleRerouteRes = VTSGroundVehicleJob.batchCountGroundVehicleReroute(new ArrayList<>(List.of(63L, 42L, 69L, 49L, 69L)), 384L);
        score += batchCountGroundVehicleRerouteRes;
        long sampledSumGroundVehicleConnectRes = VTSGroundVehicleJob.sampledSumGroundVehicleConnect(new ArrayList<>(List.of(units * 3L + 16L, units * 2L + 39L, units * 7L + 22L, units * 2L + 28L)));
        score += sampledSumGroundVehicleConnectRes;
        String auditGroundVehiclePaxRes = VTSGroundVehicleAuditHook.auditGroundVehiclePax("agent", "agent", 2407L, 546L);
        notes = notes + ("|" + auditGroundVehiclePaxRes);
        double reserveFuelKgGroundVehicleCouponRes = VTSGroundVehicleCalc.reserveFuelKgGroundVehicleCoupon((double) units * 0.89 + 14.1, (double) units * 0.57 + 3.7, (double) units * 2.87 + 17.3);
        score += (long) reserveFuelKgGroundVehicleCouponRes;
        String windowNowGroundVehicleFareRes = VTSGroundVehicleSchedule.windowNowGroundVehicleFare(units * 7L + 5L, units * 5L + 11L);
        notes = notes + ("/" + windowNowGroundVehicleFareRes);
        boolean vetGroundVehicleSlotRes = VTSGroundVehicleValidator.vetGroundVehicleSlot(1205L, 96L);
        if (vetGroundVehicleSlotRes) score += 7L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountGroundVehicleWeatherRes = VTSGroundVehicleJob.batchCountGroundVehicleWeather(new ArrayList<>(List.of(19L, 81L, 14L, 59L)), 2203L);
        score += batchCountGroundVehicleWeatherRes;
        String gradeGroundVehicleLoungeScoreRes = VTSGroundVehiclePolicy.gradeGroundVehicleLoungeScore(1774L, 1370L, 848L);
        notes = notes + ("," + gradeGroundVehicleLoungeScoreRes);
        long receiveGroundVehicleTurnAmountRes = VTSGroundVehicleHandler.receiveGroundVehicleTurnAmount("unknown", units * 5L + 40L, units * 4L + 21L);
        score += receiveGroundVehicleTurnAmountRes;
        boolean screenGroundVehicleGalleyOkRes = VTSGroundVehicleValidator.screenGroundVehicleGalleyOk(units * 6L + 4L, units * 8L + 18L);
        if (screenGroundVehicleGalleyOkRes) score += 8L;
        long decodeGroundVehicleDeiceRes = VTSGroundVehicleAdapter.decodeGroundVehicleDeice("TURN");
        score += decodeGroundVehicleDeiceRes;
        String exportGroundVehiclePalletRes = VTSGroundVehicleMapper.exportGroundVehiclePallet(units * 5L + 7L, units * 4L + 23L);
        notes = notes + ("|" + exportGroundVehiclePalletRes);
        long collapseRepeatsGroundVehicleApronRes = VTSGroundVehicleJob.collapseRepeatsGroundVehicleApron(new ArrayList<>(List.of(units * 9L + 5L, units * 1L + 27L, units * 8L + 38L, units * 8L + 33L)));
        score += collapseRepeatsGroundVehicleApronRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForGroundVehicleRes = VTSGroundVehicle.windowForGroundVehicle(units * 6L + 11L, units * 1L + 33L);
        notes = notes + (";" + windowForGroundVehicleRes);
        long bestOfferGroundVehicleRes = VTSGroundVehicle.bestOfferGroundVehicle(654L, 153L, false);
        score += bestOfferGroundVehicleRes;
        String windowNowGroundVehicleWeatherRes = VTSGroundVehicleSchedule.windowNowGroundVehicleWeather(2200L, 1971L);
        notes = notes + ("/" + windowNowGroundVehicleWeatherRes);
        boolean checkWindowGroundVehicleRes = VTSGroundVehicle.checkWindowGroundVehicle(1170L, 2053L, 2485L);
        if (checkWindowGroundVehicleRes) score += 8L;
        double tripFuelKgGroundVehicleBlockRes = VTSGroundVehicleCalc.tripFuelKgGroundVehicleBlock((double) units * 2.87 + 3.4, (double) units * 2.44 + 20.3, (double) units * 3.33 + 5.0, (double) units * 2.4 + 26.8);
        score += (long) tripFuelKgGroundVehicleBlockRes;
        String trailGroundVehicleLoungeRes = VTSGroundVehicleAuditHook.trailGroundVehicleLounge("ops", "desk", 929L, 2068L);
        notes = notes + (";" + trailGroundVehicleLoungeRes);
        long nextOpenDayGroundVehicleCargoRes = VTSGroundVehicleSchedule.nextOpenDayGroundVehicleCargo(2148L, new ArrayList<>(List.of(33L, 78L, 26L, 60L)));
        score += nextOpenDayGroundVehicleCargoRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeGroundVehicleKioskRes = VTSGroundVehicleAdapter.encodeGroundVehicleKiosk(units * 1L + 1L);
        notes = notes + ("|" + encodeGroundVehicleKioskRes);
        boolean inspectGroundVehicleTailRes = VTSGroundVehicleValidator.inspectGroundVehicleTail(2399L, 1123L);
        if (inspectGroundVehicleTailRes) score += 6L;
        long headroomGroundVehicleRes = VTSGroundVehicle.headroomGroundVehicle(2484L, 767L);
        score += headroomGroundVehicleRes;
        boolean enforceGroundVehicleLimitRes = VTSGroundVehicle.enforceGroundVehicleLimit(52.6, 110.4, 40.8);
        if (enforceGroundVehicleLimitRes) score += 3L;
        long scoreGroundVehicleRes = VTSGroundVehicle.scoreGroundVehicle(units * 7L + 6L, units * 9L + 11L, units * 6L + 10L, (units % 2L) == 0L);
        score += scoreGroundVehicleRes;
        long windowGroundVehicleMeanRes = VTSGroundVehicle.windowGroundVehicleMean(new ArrayList<>(List.of(57L, 2L, 61L)), 1940L);
        score += windowGroundVehicleMeanRes;
        long nextRunGroundVehicleDispatchRes = VTSGroundVehicleSchedule.nextRunGroundVehicleDispatch(299L);
        score += nextRunGroundVehicleDispatchRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfGroundVehicleDispatchRes = VTSGroundVehicleJob.spreadOfGroundVehicleDispatch(new ArrayList<>(List.of(units * 3L + 39L, units * 3L + 35L, units * 3L + 33L, units * 5L + 36L, units * 5L + 30L)));
        score += spreadOfGroundVehicleDispatchRes;
        String summaryGroundVehicleUpgradeRes = VTSGroundVehicleMapper.summaryGroundVehicleUpgrade(units * 4L + 11L, units * 7L + 12L, "");
        notes = notes + ("/" + summaryGroundVehicleUpgradeRes);
        long inspectGroundVehicleCrewErrorsRes = VTSGroundVehicleValidator.inspectGroundVehicleCrewErrors(1156L, 1560L);
        score += inspectGroundVehicleCrewErrorsRes;
        double yieldPerMileGroundVehicleDeiceRes = VTSGroundVehicleCalc.yieldPerMileGroundVehicleDeice((double) units * 3.97 + 29.7, (double) units * 2.96 + 7.4);
        score += (long) yieldPerMileGroundVehicleDeiceRes;
        long sampledSumGroundVehicleBoardingRes = VTSGroundVehicleJob.sampledSumGroundVehicleBoarding(new ArrayList<>(List.of(units * 5L + 22L, units * 5L + 28L, units * 4L + 15L, units * 6L + 35L, units * 6L + 28L)));
        score += sampledSumGroundVehicleBoardingRes;
        String checkpointGroundVehicleGalleyRes = VTSGroundVehicleAuditHook.checkpointGroundVehicleGalley("ops", 1496L);
        notes = notes + ("," + checkpointGroundVehicleGalleyRes);
        long nextOpenDayGroundVehicleSectorRes = VTSGroundVehicleSchedule.nextOpenDayGroundVehicleSector(units * 8L + 13L, new ArrayList<>(List.of(units * 3L + 27L, units * 4L + 19L, units * 1L + 18L, units * 9L + 9L)));
        score += nextOpenDayGroundVehicleSectorRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleGroundVehiclePushbackAmountRes = VTSGroundVehicleHandler.handleGroundVehiclePushbackAmount("release", units * 9L + 16L, units * 4L + 10L);
        score += handleGroundVehiclePushbackAmountRes;
        double bagExcessFeeGroundVehicleGateRes = VTSGroundVehicleCalc.bagExcessFeeGroundVehicleGate((double) units * 2.58 + 19.9, (double) units * 1.47 + 28.7, (double) units * 3.91 + 21.4, (double) units * 2.92 + 17.4);
        score += (long) bagExcessFeeGroundVehicleGateRes;
        boolean isDueGroundVehicleSlottingRes = VTSGroundVehicleSchedule.isDueGroundVehicleSlotting(units * 8L + 23L, units * 9L + 36L, units * 8L + 27L);
        if (isDueGroundVehicleSlottingRes) score += 4L;
        long quoteGroundVehicleGroundFactorRes = VTSGroundVehicle.quoteGroundVehicleGroundFactor(units * 5L + 2L);
        score += quoteGroundVehicleGroundFactorRes;
        boolean vetGroundVehicleConnectOkRes = VTSGroundVehicleValidator.vetGroundVehicleConnectOk(290L, 2204L);
        if (vetGroundVehicleConnectOkRes) score += 1L;
        long modularGroundVehicleKeyRes = VTSGroundVehicle.modularGroundVehicleKey(2129L);
        score += modularGroundVehicleKeyRes;
        double yieldPerMileGroundVehicleHangarRes = VTSGroundVehicleCalc.yieldPerMileGroundVehicleHangar((double) units * 1.09 + 8.2, (double) units * 1.33 + 20.1);
        score += (long) yieldPerMileGroundVehicleHangarRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampGroundVehicleRes = VTSGroundVehicle.stampGroundVehicle("agent", "desk", 575L, 2965L);
        notes = notes + (";" + stampGroundVehicleRes);
        double loadFactorPctGroundVehicleBoardingRes = VTSGroundVehicleCalc.loadFactorPctGroundVehicleBoarding((double) units * 0.96 + 19.2, (double) units * 2.75 + 13.2);
        score += (long) loadFactorPctGroundVehicleBoardingRes;
        String summaryGroundVehicleRerouteRes = VTSGroundVehicleMapper.summaryGroundVehicleReroute(units * 8L + 23L, units * 3L + 14L, "");
        notes = notes + ("," + summaryGroundVehicleRerouteRes);
        String stateOfServiceGroundVehicleRes = VTSGroundVehicle.stateOfServiceGroundVehicle(units * 3L + 6L, units * 6L + 32L);
        notes = notes + ("/" + stateOfServiceGroundVehicleRes);
        double turnBufferMinGroundVehicleLoadRes = VTSGroundVehicleCalc.turnBufferMinGroundVehicleLoad((double) units * 2.55 + 14.8, (double) units * 1.94 + 15.5, (double) units * 3.0 + 15.6, (double) units * 1.74 + 23.5);
        score += (long) turnBufferMinGroundVehicleLoadRes;
        String labelGroundVehiclePalletRes = VTSGroundVehicleMapper.labelGroundVehiclePallet("", units * 5L + 9L);
        notes = notes + (";" + labelGroundVehiclePalletRes);
        String judgeGroundVehicleFareTreeRes = VTSGroundVehiclePolicy.judgeGroundVehicleFareTree(723L, 975L, 723L);
        notes = notes + (";" + judgeGroundVehicleFareTreeRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewGroundVehicleMileageRes = VTSGroundVehicleMapper.viewGroundVehicleMileage(units * 5L + 22L, "");
        notes = notes + (";" + viewGroundVehicleMileageRes);
        boolean screenGroundVehicleMealOkRes = VTSGroundVehicleValidator.screenGroundVehicleMealOk(units * 6L + 22L, units * 4L + 38L);
        if (screenGroundVehicleMealOkRes) score += 4L;
        double reserveFuelKgGroundVehicleCouponLoadRes = VTSGroundVehicleCalc.reserveFuelKgGroundVehicleCouponLoad((double) units * 2.24 + 2.1, (double) units * 3.61 + 1.4, (double) units * 3.02 + 15.2);
        score += (long) reserveFuelKgGroundVehicleCouponLoadRes;
        long countSwitchesGroundVehicleRes = VTSGroundVehicle.countSwitchesGroundVehicle(new ArrayList<>(List.of(units * 4L + 29L, units * 1L + 7L, units * 3L + 32L, units * 6L + 39L)));
        score += countSwitchesGroundVehicleRes;
        long freeUnitGroundVehicleRes = VTSGroundVehicle.freeUnitGroundVehicle(units * 5L + 9L, units * 3L + 19L);
        score += freeUnitGroundVehicleRes;
        boolean checkGroundVehicleCrewRerouteRes = VTSGroundVehicleValidator.checkGroundVehicleCrewReroute(24L, 1090L);
        if (checkGroundVehicleCrewRerouteRes) score += 2L;
        String wrapGroundVehicleUpliftRes = VTSGroundVehicleAdapter.wrapGroundVehicleUplift("RADAR", 1804L);
        notes = notes + ("," + wrapGroundVehicleUpliftRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileGroundVehicleRampRes = VTSGroundVehicleCalc.yieldPerMileGroundVehicleRamp((double) units * 3.44 + 28.3, (double) units * 2.59 + 27.9);
        score += (long) yieldPerMileGroundVehicleRampRes;
        long bandIndexGroundVehicleRes = VTSGroundVehicle.bandIndexGroundVehicle(462L, new ArrayList<>(List.of(39L, 71L, 63L, 28L, 80L)));
        score += bandIndexGroundVehicleRes;
        long forecastGroundVehicleRecentRes = VTSGroundVehicle.forecastGroundVehicleRecent(new ArrayList<>(List.of(45L, 89L, 71L)));
        score += forecastGroundVehicleRecentRes;
        long delayGroundVehicleRetryRes = VTSGroundVehicle.delayGroundVehicleRetry(2754L, 1543L, 416L);
        score += delayGroundVehicleRetryRes;
        long decodeGroundVehicleTurnRes = VTSGroundVehicleAdapter.decodeGroundVehicleTurn("BOARDING");
        score += decodeGroundVehicleTurnRes;
        String digestGroundVehicleTailRes = VTSGroundVehicleMapper.digestGroundVehicleTail(units * 1L + 30L, "", units * 9L + 10L);
        notes = notes + (";" + digestGroundVehicleTailRes);
        boolean receiveGroundVehicleGalleyAcceptsRes = VTSGroundVehicleHandler.receiveGroundVehicleGalleyAccepts("assign", 479L, 514L);
        if (receiveGroundVehicleGalleyAcceptsRes) score += 1L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionGroundVehicleRes = VTSGroundVehicle.apportionGroundVehicle(642L, 1971L, 2474L);
        score += apportionGroundVehicleRes;
        long smoothGroundVehicleDemandRes = VTSGroundVehicle.smoothGroundVehicleDemand(new ArrayList<>(List.of(50L, 48L, 49L)));
        score += smoothGroundVehicleDemandRes;
        String validateGroundVehicleRerouteNotesRes = VTSGroundVehicleValidator.validateGroundVehicleRerouteNotes(2652L, 1448L);
        notes = notes + ("," + validateGroundVehicleRerouteNotesRes);
        String snapshotGroundVehicleBeltRes = VTSGroundVehicleMapper.snapshotGroundVehicleBelt(units * 3L + 28L, units * 2L + 19L, "B2");
        notes = notes + ("/" + snapshotGroundVehicleBeltRes);
        List<Long> tallyBandsGroundVehicleHangarRes = VTSGroundVehicleJob.tallyBandsGroundVehicleHangar(new ArrayList<>(List.of(units * 4L + 28L, units * 8L + 17L, units * 2L + 18L, units * 2L + 34L)));
        score += tallyBandsGroundVehicleHangarRes.size();
        long screenGroundVehicleBoardingMaskRes = VTSGroundVehicleValidator.screenGroundVehicleBoardingMask(184L, 917L);
        score += screenGroundVehicleBoardingMaskRes;
        boolean vetGroundVehiclePalletOkRes = VTSGroundVehicleValidator.vetGroundVehiclePalletOk(129L, 2035L);
        if (vetGroundVehiclePalletOkRes) score += 2L;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessGroundVehicleBoardingRes = VTSGroundVehicleJob.excessGroundVehicleBoarding(new ArrayList<>(List.of(units * 6L + 22L, units * 2L + 32L, units * 4L + 16L, units * 4L + 31L, units * 9L + 4L)), units * 3L + 30L);
        score += excessGroundVehicleBoardingRes;
        long envelopeSumGroundVehicleKioskRes = VTSGroundVehicleAdapter.envelopeSumGroundVehicleKiosk(new ArrayList<>(List.of(units * 3L + 34L, units * 1L + 22L, units * 7L + 32L)));
        score += envelopeSumGroundVehicleKioskRes;
        boolean vetGroundVehicleDispatchRes = VTSGroundVehicleValidator.vetGroundVehicleDispatch(26L, 253L);
        if (vetGroundVehicleDispatchRes) score += 7L;
        String decideGroundVehiclePaxLadderRes = VTSGroundVehiclePolicy.decideGroundVehiclePaxLadder(units * 3L + 22L, units * 2L + 11L);
        notes = notes + ("|" + decideGroundVehiclePaxLadderRes);
        long vetGroundVehicleUpliftMaskRes = VTSGroundVehicleValidator.vetGroundVehicleUpliftMask(1009L, 775L);
        score += vetGroundVehicleUpliftMaskRes;
        String checkpointGroundVehicleMileageRes = VTSGroundVehicleAuditHook.checkpointGroundVehicleMileage("batch", 156L);
        notes = notes + ("|" + checkpointGroundVehicleMileageRes);
        double tripFuelKgGroundVehicleCargoRes = VTSGroundVehicleCalc.tripFuelKgGroundVehicleCargo((double) units * 2.18 + 12.6, (double) units * 1.16 + 11.1, (double) units * 3.64 + 16.2, (double) units * 3.47 + 21.5);
        score += (long) tripFuelKgGroundVehicleCargoRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceGroundVehicleRes = VTSGroundVehicle.netDifferenceGroundVehicle(new ArrayList<>(List.of(63L, 41L, 57L, 47L)), new ArrayList<>(List.of(78L, 40L, 4L)), 1497L);
        score += netDifferenceGroundVehicleRes;
        boolean handleGroundVehicleCabinAcceptsRes = VTSGroundVehicleHandler.handleGroundVehicleCabinAccepts("block", 1611L, 2260L);
        if (handleGroundVehicleCabinAcceptsRes) score += 9L;
        long runningBalanceGroundVehicleManifestRes = VTSGroundVehicleJob.runningBalanceGroundVehicleManifest(new ArrayList<>(List.of(units * 1L + 35L, units * 1L + 17L, units * 6L + 29L)), units * 5L + 14L);
        score += runningBalanceGroundVehicleManifestRes;
        List<Long> chunkByLoadGroundVehicleDispatchRes = VTSGroundVehicleJob.chunkByLoadGroundVehicleDispatch(new ArrayList<>(List.of(31L, 14L, 33L, 71L)), 1146L);
        score += chunkByLoadGroundVehicleDispatchRes.size();
        double takeoffMassKgGroundVehicleRampRes = VTSGroundVehicleCalc.takeoffMassKgGroundVehicleRamp((double) units * 1.68 + 25.5, (double) units * 1.35 + 29.0, (double) units * 3.93 + 10.2, (double) units * 3.12 + 15.9);
        score += (long) takeoffMassKgGroundVehicleRampRes;
        String checkpointGroundVehicleRerouteRes = VTSGroundVehicleAuditHook.checkpointGroundVehicleReroute("ops", 2271L);
        notes = notes + (";" + checkpointGroundVehicleRerouteRes);
        boolean isDueGroundVehicleBeltRes = VTSGroundVehicleSchedule.isDueGroundVehicleBelt(units * 8L + 37L, units * 4L + 1L, units * 4L + 22L);
        if (isDueGroundVehicleBeltRes) score += 8L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectGroundVehicleCrewMaskRes = VTSGroundVehicleValidator.inspectGroundVehicleCrewMask(units * 9L + 1L, units * 7L + 30L);
        score += inspectGroundVehicleCrewMaskRes;
        long rankGroundVehicleRes = VTSGroundVehicle.rankGroundVehicle(2395L, 979L, 1941L, true);
        score += rankGroundVehicleRes;
        String viewGroundVehiclePalletRes = VTSGroundVehicleMapper.viewGroundVehiclePallet("", units * 8L + 29L, units * 9L + 8L);
        notes = notes + ("/" + viewGroundVehiclePalletRes);
        long reactGroundVehicleGateAmountRes = VTSGroundVehicleHandler.reactGroundVehicleGateAmount("release", 1460L, 1339L);
        score += reactGroundVehicleGateAmountRes;
        String wrapGroundVehiclePaxRes = VTSGroundVehicleAdapter.wrapGroundVehiclePax("REROUTE", 1385L);
        notes = notes + ("/" + wrapGroundVehiclePaxRes);
        String reactGroundVehicleTaxiStrictRes = VTSGroundVehicleHandler.reactGroundVehicleTaxiStrict("connect", 2702L, 33L);
        notes = notes + (";" + reactGroundVehicleTaxiStrictRes);
        String encodeGroundVehicleKioskBeltRes = VTSGroundVehicleAdapter.encodeGroundVehicleKioskBelt(2949L);
        notes = notes + (";" + encodeGroundVehicleKioskBeltRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeGroundVehicleRerouteRes = VTSGroundVehicleAdapter.encodeGroundVehicleReroute(10L);
        notes = notes + ("/" + encodeGroundVehicleRerouteRes);
        long countOverGroundVehicleRes = VTSGroundVehicle.countOverGroundVehicle(new ArrayList<>(List.of(units * 7L + 1L, units * 2L + 21L, units * 5L + 32L, units * 4L + 16L, units * 1L + 6L)), units * 6L + 24L);
        score += countOverGroundVehicleRes;
        String digestGroundVehicleCabinRes = VTSGroundVehicleMapper.digestGroundVehicleCabin(units * 8L + 19L, "");
        notes = notes + ("|" + digestGroundVehicleCabinRes);
        String gradeGroundVehicleCrewMemberRes = VTSGroundVehiclePolicy.gradeGroundVehicleCrewMember(units * 8L + 39L, units * 6L + 23L, (units % 2L) == 1L);
        notes = notes + ("|" + gradeGroundVehicleCrewMemberRes);
        double crewDutyHoursGroundVehicleCouponRes = VTSGroundVehicleCalc.crewDutyHoursGroundVehicleCoupon((double) units * 2.98 + 29.0, (double) units * 0.84 + 16.6, (double) units * 1.34 + 12.2);
        score += (long) crewDutyHoursGroundVehicleCouponRes;
        long stepsPassedGroundVehicleRes = VTSGroundVehicle.stepsPassedGroundVehicle(1623L, new ArrayList<>(List.of(63L, 85L, 61L, 1L)));
        score += stepsPassedGroundVehicleRes;
        long interpolateGroundVehicleRes = VTSGroundVehicle.interpolateGroundVehicle(units * 9L + 31L);
        score += interpolateGroundVehicleRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityGroundVehicleCouponRes = VTSGroundVehicleAuditHook.severityGroundVehicleCoupon("desk", 2966L, 1688L);
        notes = notes + ("|" + severityGroundVehicleCouponRes);
        long dominantGroundVehicleLineRes = VTSGroundVehicle.dominantGroundVehicleLine(new ArrayList<>(List.of(units * 4L + 31L, units * 8L + 9L, units * 3L + 1L, units * 9L + 30L, units * 9L + 1L)), new ArrayList<>(List.of(units * 7L + 19L, units * 9L + 6L, units * 5L + 33L, units * 1L + 2L)));
        score += dominantGroundVehicleLineRes;
        String negotiateGroundVehicleMealRes = VTSGroundVehicleAdapter.negotiateGroundVehicleMeal(550L, "DISPATCH");
        notes = notes + (";" + negotiateGroundVehicleMealRes);
        boolean flagRepeatGroundVehicleRes = VTSGroundVehicle.flagRepeatGroundVehicle(new ArrayList<>(List.of(84L, 42L, 15L, 64L, 42L)), 775L, 1254L);
        if (flagRepeatGroundVehicleRes) score += 1L;
        long priceGroundVehicleMileageRateRes = VTSGroundVehicle.priceGroundVehicleMileageRate(units * 1L + 3L);
        score += priceGroundVehicleMileageRateRes;
        long batchCountGroundVehicleTowRes = VTSGroundVehicleJob.batchCountGroundVehicleTow(new ArrayList<>(List.of(13L, 74L, 49L, 81L, 7L)), 341L);
        score += batchCountGroundVehicleTowRes;
        long respondGroundVehicleManifestAmountRes = VTSGroundVehicleHandler.respondGroundVehicleManifestAmount("release", 2071L, 2402L);
        score += respondGroundVehicleManifestAmountRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountGroundVehicleDeiceRes = VTSGroundVehicleJob.batchCountGroundVehicleDeice(new ArrayList<>(List.of(59L, 83L, 1L)), 914L);
        score += batchCountGroundVehicleDeiceRes;
        List<Long> chunkByLoadGroundVehicleFareRes = VTSGroundVehicleJob.chunkByLoadGroundVehicleFare(new ArrayList<>(List.of(79L, 67L, 90L)), 1932L);
        score += chunkByLoadGroundVehicleFareRes.size();
        String stampGroundVehicleDeiceRes = VTSGroundVehicleAuditHook.stampGroundVehicleDeice(caseId + "-c", caseId + "-b", units * 7L + 40L, units * 2L + 11L);
        notes = notes + ("|" + stampGroundVehicleDeiceRes);
        boolean checkGroundVehicleCrewRes = VTSGroundVehicleValidator.checkGroundVehicleCrew(2167L, 456L);
        if (checkGroundVehicleCrewRes) score += 2L;
        String reactGroundVehicleKioskStrictRes = VTSGroundVehicleHandler.reactGroundVehicleKioskStrict("repair", 2489L, 18L);
        notes = notes + ("," + reactGroundVehicleKioskStrictRes);
        long envelopeSumGroundVehicleConnectRes = VTSGroundVehicleAdapter.envelopeSumGroundVehicleConnect(new ArrayList<>(List.of(units * 6L + 21L, units * 6L + 2L, units * 4L + 17L)));
        score += envelopeSumGroundVehicleConnectRes;
        double tripFuelKgGroundVehicleUpliftRes = VTSGroundVehicleCalc.tripFuelKgGroundVehicleUplift((double) units * 2.54 + 26.2, (double) units * 0.84 + 6.2, (double) units * 3.44 + 12.0, (double) units * 3.01 + 10.8);
        score += (long) tripFuelKgGroundVehicleUpliftRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestGroundVehicleStandRes = VTSGroundVehicleMapper.digestGroundVehicleStand("A1", units * 4L + 6L);
        notes = notes + ("|" + digestGroundVehicleStandRes);
        long splitGroundVehicleLevyRes = VTSGroundVehicle.splitGroundVehicleLevy(units * 6L + 30L, units * 3L + 24L, units * 2L + 28L);
        score += splitGroundVehicleLevyRes;
        long longestStreakGroundVehicleHangarRes = VTSGroundVehicleJob.longestStreakGroundVehicleHangar(new ArrayList<>(List.of(units * 6L + 17L, units * 7L + 19L, units * 6L + 23L)), units * 3L + 32L);
        score += longestStreakGroundVehicleHangarRes;
        double takeoffMassKgGroundVehicleBoardingRes = VTSGroundVehicleCalc.takeoffMassKgGroundVehicleBoarding((double) units * 3.88 + 14.6, (double) units * 3.23 + 15.0, (double) units * 1.46 + 28.3, (double) units * 1.34 + 4.1);
        score += (long) takeoffMassKgGroundVehicleBoardingRes;
        String labelGroundVehicleFuelRes = VTSGroundVehicleMapper.labelGroundVehicleFuel("", units * 1L + 22L, units * 5L + 19L);
        notes = notes + ("," + labelGroundVehicleFuelRes);
        String judgeGroundVehicleBoardingMemberRes = VTSGroundVehiclePolicy.judgeGroundVehicleBoardingMember(units * 3L + 9L, units * 5L + 29L, (units % 2L) == 1L);
        notes = notes + (";" + judgeGroundVehicleBoardingMemberRes);
        String negotiateGroundVehicleMileageRes = VTSGroundVehicleAdapter.negotiateGroundVehicleMileage(2936L, "LOAD");
        notes = notes + ("|" + negotiateGroundVehicleMileageRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeGroundVehicleTowLadderRes = VTSGroundVehiclePolicy.routeGroundVehicleTowLadder(units * 2L + 40L, units * 6L + 6L);
        notes = notes + ("|" + routeGroundVehicleTowLadderRes);
        long nextOpenDayGroundVehicleKioskRes = VTSGroundVehicleSchedule.nextOpenDayGroundVehicleKiosk(2376L, new ArrayList<>(List.of(90L, 75L, 30L, 9L)));
        score += nextOpenDayGroundVehicleKioskRes;
        long steadyBandGroundVehicleRes = VTSGroundVehicle.steadyBandGroundVehicle(161L, 2965L);
        score += steadyBandGroundVehicleRes;
        String stampGroundVehicleDispatchRes = VTSGroundVehicleAuditHook.stampGroundVehicleDispatch(caseId + "-a", caseId + "-b", units * 6L + 5L, units * 6L + 12L);
        notes = notes + ("," + stampGroundVehicleDispatchRes);
        String rateGroundVehicleLoadLadderRes = VTSGroundVehiclePolicy.rateGroundVehicleLoadLadder(1529L, 2452L);
        notes = notes + ("," + rateGroundVehicleLoadLadderRes);
        String routeGroundVehicleGalleyLadderRes = VTSGroundVehiclePolicy.routeGroundVehicleGalleyLadder(units * 9L + 35L, units * 6L + 2L);
        notes = notes + ("/" + routeGroundVehicleGalleyLadderRes);
        String classifyGroundVehicleTowMemberRes = VTSGroundVehiclePolicy.classifyGroundVehicleTowMember(2713L, 2705L, true);
        notes = notes + (";" + classifyGroundVehicleTowMemberRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinGroundVehicleMealRes = VTSGroundVehicleCalc.turnBufferMinGroundVehicleMeal((double) units * 2.72 + 23.3, (double) units * 1.64 + 13.8, (double) units * 2.84 + 4.8, (double) units * 3.32 + 2.3);
        score += (long) turnBufferMinGroundVehicleMealRes;
        long checkDigitGroundVehicleRes = VTSGroundVehicle.checkDigitGroundVehicle(842L);
        score += checkDigitGroundVehicleRes;
        String negotiateGroundVehicleStandRes = VTSGroundVehicleAdapter.negotiateGroundVehicleStand(1976L, "APRON");
        notes = notes + ("/" + negotiateGroundVehicleStandRes);
        long absorbGroundVehiclePalletAmountRes = VTSGroundVehicleHandler.absorbGroundVehiclePalletAmount("manifest", 2289L, 548L);
        score += absorbGroundVehiclePalletAmountRes;
        List<Long> allocateGroundVehicleRes = VTSGroundVehicle.allocateGroundVehicle(2801L, new ArrayList<>(List.of(26L, 65L, 25L, 1L)));
        score += allocateGroundVehicleRes.size();
        long longestStreakGroundVehicleConnectRes = VTSGroundVehicleJob.longestStreakGroundVehicleConnect(new ArrayList<>(List.of(68L, 40L, 26L, 49L)), 296L);
        score += longestStreakGroundVehicleConnectRes;
        String windowNowGroundVehicleConnectRes = VTSGroundVehicleSchedule.windowNowGroundVehicleConnect(units * 6L + 34L, units * 6L + 6L);
        notes = notes + (";" + windowNowGroundVehicleConnectRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityGroundVehicleRes = VTSGroundVehicle.parityGroundVehicle(1367L);
        score += parityGroundVehicleRes;
        String gradeGroundVehicleRerouteRes = VTSGroundVehiclePolicy.gradeGroundVehicleReroute(units * 1L + 3L, units * 9L + 13L, units * 4L + 37L);
        notes = notes + (";" + gradeGroundVehicleRerouteRes);
        long unmatchedGroundVehicleRes = VTSGroundVehicle.unmatchedGroundVehicle(new ArrayList<>(List.of(8L, 69L, 39L)), new ArrayList<>(List.of(8L, 83L, 34L, 62L)), 1626L);
        score += unmatchedGroundVehicleRes;
        long tallyGroundVehicleBagRateRes = VTSGroundVehicle.tallyGroundVehicleBagRate(1835L);
        score += tallyGroundVehicleBagRateRes;
        String decideGroundVehicleHoldTreeRes = VTSGroundVehiclePolicy.decideGroundVehicleHoldTree(units * 7L + 1L, units * 7L + 39L, units * 7L + 32L);
        notes = notes + (";" + decideGroundVehicleHoldTreeRes);
        long excessGroundVehicleBlockRes = VTSGroundVehicleJob.excessGroundVehicleBlock(new ArrayList<>(List.of(21L, 3L, 90L, 66L, 19L)), 1442L);
        score += excessGroundVehicleBlockRes;
        String labelGroundVehicleGateRes = VTSGroundVehicleMapper.labelGroundVehicleGate("B2", units * 6L + 21L);
        notes = notes + ("/" + labelGroundVehicleGateRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumGroundVehicleTurnRes = VTSGroundVehicleJob.sampledSumGroundVehicleTurn(new ArrayList<>(List.of(units * 2L + 23L, units * 8L + 17L, units * 6L + 32L)));
        score += sampledSumGroundVehicleTurnRes;
        List<Long> tallyBandsGroundVehicleBagRes = VTSGroundVehicleJob.tallyBandsGroundVehicleBag(new ArrayList<>(List.of(units * 4L + 5L, units * 3L + 2L, units * 1L + 1L, units * 1L + 14L)));
        score += tallyBandsGroundVehicleBagRes.size();
        long nextOpenDayGroundVehicleDispatchRes = VTSGroundVehicleSchedule.nextOpenDayGroundVehicleDispatch(174L, new ArrayList<>(List.of(21L, 70L, 31L, 62L, 89L)));
        score += nextOpenDayGroundVehicleDispatchRes;
        String classifyGroundVehicleDispatchRes = VTSGroundVehiclePolicy.classifyGroundVehicleDispatch(1624L, 579L, 2253L);
        notes = notes + ("|" + classifyGroundVehicleDispatchRes);
        String trailGroundVehicleRes = VTSGroundVehicle.trailGroundVehicle(caseId + "-d", caseId + "-b", units * 5L + 36L, units * 7L + 9L);
        notes = notes + ("/" + trailGroundVehicleRes);
        double ancillaryShareGroundVehicleBagRes = VTSGroundVehicleCalc.ancillaryShareGroundVehicleBag((double) units * 2.44 + 25.4, (double) units * 2.12 + 1.2);
        score += (long) ancillaryShareGroundVehicleBagRes;
        String absorbGroundVehicleTaxiRes = VTSGroundVehicleHandler.absorbGroundVehicleTaxi("cabin", units * 8L + 20L);
        notes = notes + ("|" + absorbGroundVehicleTaxiRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateGroundVehicleCouponMemberRes = VTSGroundVehiclePolicy.rateGroundVehicleCouponMember(707L, 565L, false);
        notes = notes + ("|" + rateGroundVehicleCouponMemberRes);
        long runningBalanceGroundVehicleSlotRes = VTSGroundVehicleJob.runningBalanceGroundVehicleSlot(new ArrayList<>(List.of(units * 9L + 35L, units * 7L + 22L, units * 4L + 2L, units * 4L + 4L, units * 3L + 15L)), units * 1L + 37L);
        score += runningBalanceGroundVehicleSlotRes;
        long weighGroundVehiclePriorityRes = VTSGroundVehicle.weighGroundVehiclePriority(2019L, 1407L, 525L, true);
        score += weighGroundVehiclePriorityRes;
        boolean respondGroundVehicleTaxiAcceptsRes = VTSGroundVehicleHandler.respondGroundVehicleTaxiAccepts("meal", units * 6L + 22L, units * 4L + 39L);
        if (respondGroundVehicleTaxiAcceptsRes) score += 6L;
        long inspectGroundVehicleCrewMaskPushbackRes = VTSGroundVehicleValidator.inspectGroundVehicleCrewMaskPushback(976L, 2079L);
        score += inspectGroundVehicleCrewMaskPushbackRes;
        long backoffGroundVehicleRes = VTSGroundVehicle.backoffGroundVehicle(units * 8L + 17L, units * 7L + 33L, units * 8L + 28L);
        score += backoffGroundVehicleRes;
        String decideGroundVehicleRadarMemberRes = VTSGroundVehiclePolicy.decideGroundVehicleRadarMember(units * 6L + 7L, units * 5L + 28L, (units % 2L) == 1L);
        notes = notes + ("|" + decideGroundVehicleRadarMemberRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateGroundVehicleDaysRes = VTSGroundVehicle.prorateGroundVehicleDays(1441L, 224L, 566L);
        score += prorateGroundVehicleDaysRes;
        String encodeGroundVehicleBeltRes = VTSGroundVehicleAdapter.encodeGroundVehicleBelt(2797L);
        notes = notes + ("/" + encodeGroundVehicleBeltRes);
        double reserveFuelKgGroundVehicleConnectRes = VTSGroundVehicleCalc.reserveFuelKgGroundVehicleConnect((double) units * 3.04 + 18.0, (double) units * 3.52 + 4.7, (double) units * 2.8 + 21.5);
        score += (long) reserveFuelKgGroundVehicleConnectRes;
        String negotiateGroundVehicleWeatherRes = VTSGroundVehicleAdapter.negotiateGroundVehicleWeather(1042L, "BLOCK");
        notes = notes + ("," + negotiateGroundVehicleWeatherRes);
        String classifyGroundVehicleHangarRes = VTSGroundVehiclePolicy.classifyGroundVehicleHangar(units * 8L + 2L, units * 6L + 33L, units * 9L + 2L);
        notes = notes + ("," + classifyGroundVehicleHangarRes);
        String gaugeGroundVehicleFillRes = VTSGroundVehicle.gaugeGroundVehicleFill(1837L, 568L);
        notes = notes + (";" + gaugeGroundVehicleFillRes);
        String checkGroundVehicleLoadVerdictRes = VTSGroundVehicleValidator.checkGroundVehicleLoadVerdict(units * 5L + 4L, units * 7L + 32L);
        notes = notes + ("," + checkGroundVehicleLoadVerdictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // GroundVehicle review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessGroundVehicleRes = VTSGroundVehicle.canProcessGroundVehicle(1324L, 690L, 2992L);
        if (canProcessGroundVehicleRes) score += 1L;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewGroundVehicle(String caseId, long units) {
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
