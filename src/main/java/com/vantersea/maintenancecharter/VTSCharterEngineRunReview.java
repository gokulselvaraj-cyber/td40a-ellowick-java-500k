package com.vantersea.maintenancecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterEngineRun: runs every rule and layer of the entity in steps. */
public final class VTSCharterEngineRunReview {
    private VTSCharterEngineRunReview() {}

    // CharterEngineRun review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactCharterEngineRunDispatchAcceptsRes = VTSCharterEngineRunHandler.reactCharterEngineRunDispatchAccepts("run", 272L, 1312L);
        if (reactCharterEngineRunDispatchAcceptsRes) score += 6L;
        double takeoffMassKgCharterEngineRunCrewRes = VTSCharterEngineRunCalc.takeoffMassKgCharterEngineRunCrew((double) units * 1.16 + 27.9, (double) units * 0.63 + 18.6, (double) units * 2.62 + 2.3, (double) units * 3.69 + 24.3);
        score += (long) takeoffMassKgCharterEngineRunCrewRes;
        String trailCharterEngineRunWeatherRes = VTSCharterEngineRunAuditHook.trailCharterEngineRunWeather("agent", "desk", 170L, 887L);
        notes = notes + ("/" + trailCharterEngineRunWeatherRes);
        long screenCharterEngineRunCabinMaskRes = VTSCharterEngineRunValidator.screenCharterEngineRunCabinMask(85.7, 2568L);
        score += screenCharterEngineRunCabinMaskRes;
        double turnBufferMinCharterEngineRunPalletRes = VTSCharterEngineRunCalc.turnBufferMinCharterEngineRunPallet((double) units * 2.74 + 13.5, (double) units * 2.33 + 27.6, (double) units * 3.11 + 14.6, (double) units * 2.98 + 4.3);
        score += (long) turnBufferMinCharterEngineRunPalletRes;
        boolean validateCharterEngineRunRampOkRes = VTSCharterEngineRunValidator.validateCharterEngineRunRampOk((double) units * 2.97 + 13.8, units * 7L + 37L);
        if (validateCharterEngineRunRampOkRes) score += 7L;
        long excessCharterEngineRunTaxiRes = VTSCharterEngineRunJob.excessCharterEngineRunTaxi(new ArrayList<>(List.of(units * 3L + 33L, units * 9L + 25L, units * 1L + 24L)), units * 6L + 17L);
        score += excessCharterEngineRunTaxiRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterEngineRunCabinRes = VTSCharterEngineRunMapper.summaryCharterEngineRunCabin((double) units * 1.17 + 21.4, (double) units * 3.73 + 28.2);
        notes = notes + ("|" + summaryCharterEngineRunCabinRes);
        String receiveCharterEngineRunWeatherRes = VTSCharterEngineRunHandler.receiveCharterEngineRunWeather("fail", units * 8L + 10L);
        notes = notes + (";" + receiveCharterEngineRunWeatherRes);
        long ladderCharterEngineRunChargeRes = VTSCharterEngineRun.ladderCharterEngineRunCharge(1138L, 612L);
        score += ladderCharterEngineRunChargeRes;
        boolean reactCharterEngineRunTaxiAcceptsRes = VTSCharterEngineRunHandler.reactCharterEngineRunTaxiAccepts("release", 1675L, 1117L);
        if (reactCharterEngineRunTaxiAcceptsRes) score += 5L;
        String summaryCharterEngineRunHangarRes = VTSCharterEngineRunMapper.summaryCharterEngineRunHangar((double) units * 1.46 + 13.9, (double) units * 1.96 + 28.1);
        notes = notes + ("/" + summaryCharterEngineRunHangarRes);
        long steadyBandCharterEngineRunRes = VTSCharterEngineRun.steadyBandCharterEngineRun(units * 2L + 6L, units * 9L + 5L);
        score += steadyBandCharterEngineRunRes;
        String checkpointCharterEngineRunDispatchRes = VTSCharterEngineRunAuditHook.checkpointCharterEngineRunDispatch("batch", 416L);
        notes = notes + (";" + checkpointCharterEngineRunDispatchRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterEngineRunSlotRes = VTSCharterEngineRunPolicy.decideCharterEngineRunSlot(units * 8L + 24L, units * 4L + 28L, units * 7L + 18L);
        notes = notes + ("," + decideCharterEngineRunSlotRes);
        String exportCharterEngineRunDispatchRes = VTSCharterEngineRunMapper.exportCharterEngineRunDispatch((double) units * 3.51 + 18.3, (double) units * 0.71 + 26.8, (double) units * 1.51 + 10.9);
        notes = notes + (";" + exportCharterEngineRunDispatchRes);
        boolean isDueCharterEngineRunTaxiRes = VTSCharterEngineRunSchedule.isDueCharterEngineRunTaxi(units * 7L + 22L, units * 6L + 3L, units * 6L + 28L);
        if (isDueCharterEngineRunTaxiRes) score += 6L;
        boolean withinLimitCharterEngineRunRes = VTSCharterEngineRun.withinLimitCharterEngineRun((double) units * 0.74 + 13.6, (double) units * 3.36 + 23.8, (double) units * 2.08 + 27.5);
        if (withinLimitCharterEngineRunRes) score += 6L;
        double bagExcessFeeCharterEngineRunBeltRes = VTSCharterEngineRunCalc.bagExcessFeeCharterEngineRunBelt((double) units * 2.34 + 10.0, (double) units * 3.37 + 5.0, (double) units * 2.19 + 7.5, (double) units * 2.09 + 12.8);
        score += (long) bagExcessFeeCharterEngineRunBeltRes;
        long reconcileCharterEngineRunRes = VTSCharterEngineRun.reconcileCharterEngineRun(new ArrayList<>(List.of(48L, 17L, 45L, 41L, 52L)), new ArrayList<>(List.of(73L, 3L, 84L, 45L, 24L)), 2456L);
        score += reconcileCharterEngineRunRes;
        double ancillaryShareCharterEngineRunWeatherRes = VTSCharterEngineRunCalc.ancillaryShareCharterEngineRunWeather((double) units * 3.73 + 16.5, (double) units * 2.5 + 1.5);
        score += (long) ancillaryShareCharterEngineRunWeatherRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterEngineRunRes = VTSCharterEngineRun.flagRepeatCharterEngineRun(new ArrayList<>(List.of(units * 8L + 3L, units * 5L + 11L, units * 1L + 32L)), units * 2L + 38L, units * 5L + 1L);
        if (flagRepeatCharterEngineRunRes) score += 3L;
        double tripFuelKgCharterEngineRunMealRes = VTSCharterEngineRunCalc.tripFuelKgCharterEngineRunMeal((double) units * 3.53 + 28.2, (double) units * 2.81 + 18.6, (double) units * 3.29 + 18.3, (double) units * 2.02 + 6.1);
        score += (long) tripFuelKgCharterEngineRunMealRes;
        long rankCharterEngineRunRes = VTSCharterEngineRun.rankCharterEngineRun(units * 3L + 21L, units * 1L + 30L, units * 3L + 35L, (units % 2L) == 1L);
        score += rankCharterEngineRunRes;
        long quoteCharterEngineRunBeltFactorRes = VTSCharterEngineRun.quoteCharterEngineRunBeltFactor(572L);
        score += quoteCharterEngineRunBeltFactorRes;
        String stateOfServiceCharterEngineRunRes = VTSCharterEngineRun.stateOfServiceCharterEngineRun(734L, 659L);
        notes = notes + (";" + stateOfServiceCharterEngineRunRes);
        boolean vetCharterEngineRunTaxiOkRes = VTSCharterEngineRunValidator.vetCharterEngineRunTaxiOk((double) units * 1.63 + 24.5, (double) units * 2.6 + 25.1, (double) units * 3.39 + 17.7);
        if (vetCharterEngineRunTaxiOkRes) score += 5L;
        String reactCharterEngineRunUpliftRes = VTSCharterEngineRunHandler.reactCharterEngineRunUplift("release", units * 1L + 14L);
        notes = notes + ("," + reactCharterEngineRunUpliftRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterEngineRunUpliftRes = VTSCharterEngineRunJob.runningBalanceCharterEngineRunUplift(new ArrayList<>(List.of(48L, 3L, 31L)), 1131L);
        score += runningBalanceCharterEngineRunUpliftRes;
        long envelopeSumCharterEngineRunRampRes = VTSCharterEngineRunAdapter.envelopeSumCharterEngineRunRamp(new ArrayList<>(List.of(units * 4L + 22L, units * 3L + 13L, units * 9L + 37L, units * 2L + 20L)));
        score += envelopeSumCharterEngineRunRampRes;
        long nextOpenDayCharterEngineRunManifestRes = VTSCharterEngineRunSchedule.nextOpenDayCharterEngineRunManifest(2830L, new ArrayList<>(List.of(77L, 63L, 88L, 61L)));
        score += nextOpenDayCharterEngineRunManifestRes;
        List<Long> tallyBandsCharterEngineRunApronRes = VTSCharterEngineRunJob.tallyBandsCharterEngineRunApron(new ArrayList<>(List.of(units * 9L + 28L, units * 1L + 39L, units * 2L + 33L, units * 3L + 11L, units * 7L + 29L)));
        score += tallyBandsCharterEngineRunApronRes.size();
        long bandIndexCharterEngineRunRes = VTSCharterEngineRun.bandIndexCharterEngineRun(2454L, new ArrayList<>(List.of(25L, 57L, 83L)));
        score += bandIndexCharterEngineRunRes;
        long nextOpenDayCharterEngineRunGalleyRes = VTSCharterEngineRunSchedule.nextOpenDayCharterEngineRunGalley(412L, new ArrayList<>(List.of(39L, 86L, 9L, 43L)));
        score += nextOpenDayCharterEngineRunGalleyRes;
        long sampledSumCharterEngineRunCrewRes = VTSCharterEngineRunJob.sampledSumCharterEngineRunCrew(new ArrayList<>(List.of(units * 3L + 17L, units * 5L + 2L, units * 5L + 9L, units * 2L + 2L, units * 1L + 15L)));
        score += sampledSumCharterEngineRunCrewRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterEngineRunRadarRes = VTSCharterEngineRunCalc.yieldPerMileCharterEngineRunRadar((double) units * 3.01 + 27.4, (double) units * 3.32 + 14.4);
        score += (long) yieldPerMileCharterEngineRunRadarRes;
        String judgeCharterEngineRunTurnLadderRes = VTSCharterEngineRunPolicy.judgeCharterEngineRunTurnLadder(1009L, 2984L);
        notes = notes + ("|" + judgeCharterEngineRunTurnLadderRes);
        long accrueLateCharterEngineRunRes = VTSCharterEngineRun.accrueLateCharterEngineRun(units * 6L + 23L, units * 6L + 28L);
        score += accrueLateCharterEngineRunRes;
        String judgeCharterEngineRunStandTreeRes = VTSCharterEngineRunPolicy.judgeCharterEngineRunStandTree(units * 6L + 16L, units * 7L + 11L, units * 5L + 37L);
        notes = notes + (";" + judgeCharterEngineRunStandTreeRes);
        long spreadOfCharterEngineRunHoldRes = VTSCharterEngineRunJob.spreadOfCharterEngineRunHold(new ArrayList<>(List.of(units * 6L + 40L, units * 4L + 18L, units * 7L + 19L, units * 7L + 22L, units * 3L + 31L)));
        score += spreadOfCharterEngineRunHoldRes;
        String severityCharterEngineRunUpliftRes = VTSCharterEngineRunAuditHook.severityCharterEngineRunUplift("batch", 2895L, 2437L);
        notes = notes + ("/" + severityCharterEngineRunUpliftRes);
        String receiveCharterEngineRunSlottingRes = VTSCharterEngineRunHandler.receiveCharterEngineRunSlotting("release", 2749L);
        notes = notes + ("," + receiveCharterEngineRunSlottingRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterEngineRunLoadRes = VTSCharterEngineRunMapper.viewCharterEngineRunLoad((double) units * 3.12 + 23.9, (double) units * 1.56 + 16.3, (double) units * 1.16 + 28.7);
        notes = notes + ("/" + viewCharterEngineRunLoadRes);
        String stampCharterEngineRunFareRes = VTSCharterEngineRunAuditHook.stampCharterEngineRunFare("agent", "agent", 440L, 2860L);
        notes = notes + ("|" + stampCharterEngineRunFareRes);
        long headroomCharterEngineRunRes = VTSCharterEngineRun.headroomCharterEngineRun(2884L, 2854L);
        score += headroomCharterEngineRunRes;
        long unmatchedCharterEngineRunRes = VTSCharterEngineRun.unmatchedCharterEngineRun(new ArrayList<>(List.of(units * 6L + 37L, units * 6L + 35L, units * 1L + 29L, units * 1L + 13L, units * 1L + 15L)), new ArrayList<>(List.of(units * 3L + 19L, units * 1L + 10L, units * 2L + 8L, units * 1L + 11L, units * 2L + 1L)), units * 8L + 9L);
        score += unmatchedCharterEngineRunRes;
        String exportCharterEngineRunBeltRes = VTSCharterEngineRunMapper.exportCharterEngineRunBelt((double) units * 1.46 + 27.0, (double) units * 2.62 + 25.3, (double) units * 3.74 + 25.0);
        notes = notes + ("|" + exportCharterEngineRunBeltRes);
        String handleCharterEngineRunRampRes = VTSCharterEngineRunHandler.handleCharterEngineRunRamp("turn", units * 6L + 8L);
        notes = notes + ("/" + handleCharterEngineRunRampRes);
        double reserveFuelKgCharterEngineRunLoungeRes = VTSCharterEngineRunCalc.reserveFuelKgCharterEngineRunLounge((double) units * 1.82 + 4.8, (double) units * 3.37 + 16.6, (double) units * 3.01 + 16.9);
        score += (long) reserveFuelKgCharterEngineRunLoungeRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterEngineRunPalletLadderRes = VTSCharterEngineRunPolicy.decideCharterEngineRunPalletLadder(1979L, 46L);
        notes = notes + ("," + decideCharterEngineRunPalletLadderRes);
        String digestCharterEngineRunCrewRes = VTSCharterEngineRunMapper.digestCharterEngineRunCrew((double) units * 3.43 + 15.0, (double) units * 1.42 + 3.8, (double) units * 3.87 + 25.2);
        notes = notes + (";" + digestCharterEngineRunCrewRes);
        long collapseRepeatsCharterEngineRunGalleyRes = VTSCharterEngineRunJob.collapseRepeatsCharterEngineRunGalley(new ArrayList<>(List.of(units * 9L + 40L, units * 7L + 35L, units * 6L + 6L, units * 8L + 4L, units * 3L + 21L)));
        score += collapseRepeatsCharterEngineRunGalleyRes;
        long scoreCharterEngineRunRes = VTSCharterEngineRun.scoreCharterEngineRun(units * 8L + 33L, units * 1L + 27L, units * 7L + 2L, (units % 2L) == 0L);
        score += scoreCharterEngineRunRes;
        String decideCharterEngineRunSlotMemberRes = VTSCharterEngineRunPolicy.decideCharterEngineRunSlotMember(1883L, 2517L, false);
        notes = notes + ("," + decideCharterEngineRunSlotMemberRes);
        long nextRunCharterEngineRunBagRes = VTSCharterEngineRunSchedule.nextRunCharterEngineRunBag(units * 2L + 36L);
        score += nextRunCharterEngineRunBagRes;
        long nextRunCharterEngineRunRadarRes = VTSCharterEngineRunSchedule.nextRunCharterEngineRunRadar(units * 3L + 15L);
        score += nextRunCharterEngineRunRadarRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterEngineRunRampRes = VTSCharterEngineRunAdapter.negotiateCharterEngineRunRamp(1112L, "BAG");
        notes = notes + ("/" + negotiateCharterEngineRunRampRes);
        boolean isDuplicateCharterEngineRunRes = VTSCharterEngineRun.isDuplicateCharterEngineRun(new ArrayList<>(List.of(units * 2L + 12L, units * 3L + 9L, units * 2L + 11L)), units * 9L + 38L, units * 8L + 28L);
        if (isDuplicateCharterEngineRunRes) score += 2L;
        long bucketCharterEngineRunRes = VTSCharterEngineRun.bucketCharterEngineRun(units * 9L + 34L, units * 6L + 38L);
        score += bucketCharterEngineRunRes;
        long decodeCharterEngineRunCouponRes = VTSCharterEngineRunAdapter.decodeCharterEngineRunCoupon("KIOSK");
        score += decodeCharterEngineRunCouponRes;
        List<Long> spreadCharterEngineRunRes = VTSCharterEngineRun.spreadCharterEngineRun(2960L, new ArrayList<>(List.of(68L, 74L, 56L)));
        score += spreadCharterEngineRunRes.size();
        List<Long> allocateCharterEngineRunRes = VTSCharterEngineRun.allocateCharterEngineRun(820L, new ArrayList<>(List.of(48L, 16L, 68L, 24L)));
        score += allocateCharterEngineRunRes.size();
        double delayCompensationCharterEngineRunPushbackRes = VTSCharterEngineRunCalc.delayCompensationCharterEngineRunPushback((double) units * 2.09 + 27.9, (double) units * 2.13 + 5.4, (double) units * 2.06 + 8.5, (double) units * 0.89 + 26.0, (double) units * 3.65 + 12.6);
        score += (long) delayCompensationCharterEngineRunPushbackRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterEngineRunRampLadderRes = VTSCharterEngineRunPolicy.gradeCharterEngineRunRampLadder(1702L, 1633L);
        notes = notes + ("|" + gradeCharterEngineRunRampLadderRes);
        long nextOpenDayCharterEngineRunGalleyStandRes = VTSCharterEngineRunSchedule.nextOpenDayCharterEngineRunGalleyStand(units * 5L + 16L, new ArrayList<>(List.of(units * 4L + 7L, units * 7L + 19L, units * 9L + 13L, units * 1L + 37L, units * 8L + 15L)));
        score += nextOpenDayCharterEngineRunGalleyStandRes;
        double tripFuelKgCharterEngineRunSectorRes = VTSCharterEngineRunCalc.tripFuelKgCharterEngineRunSector((double) units * 1.75 + 6.9, (double) units * 3.09 + 22.7, (double) units * 2.23 + 24.9, (double) units * 2.76 + 14.3);
        score += (long) tripFuelKgCharterEngineRunSectorRes;
        String exportCharterEngineRunMealRes = VTSCharterEngineRunMapper.exportCharterEngineRunMeal((double) units * 3.35 + 14.5, (double) units * 3.64 + 25.2, (double) units * 0.63 + 20.0);
        notes = notes + ("|" + exportCharterEngineRunMealRes);
        long decayedCharterEngineRunBalanceRes = VTSCharterEngineRun.decayedCharterEngineRunBalance(827L, 1880L);
        score += decayedCharterEngineRunBalanceRes;
        String vetCharterEngineRunTaxiNotesRes = VTSCharterEngineRunValidator.vetCharterEngineRunTaxiNotes((double) units * 2.65 + 21.9, units * 4L + 16L);
        notes = notes + (";" + vetCharterEngineRunTaxiNotesRes);
        long decodeCharterEngineRunSlottingRes = VTSCharterEngineRunAdapter.decodeCharterEngineRunSlotting("BELT");
        score += decodeCharterEngineRunSlottingRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterEngineRunTaxiErrorsRes = VTSCharterEngineRunValidator.screenCharterEngineRunTaxiErrors(84.1, 2155L);
        score += screenCharterEngineRunTaxiErrorsRes;
        String negotiateCharterEngineRunLoadRes = VTSCharterEngineRunAdapter.negotiateCharterEngineRunLoad(2775L, "GALLEY");
        notes = notes + ("|" + negotiateCharterEngineRunLoadRes);
        double loadFactorPctCharterEngineRunPalletRes = VTSCharterEngineRunCalc.loadFactorPctCharterEngineRunPallet((double) units * 3.63 + 29.7, (double) units * 2.32 + 23.2);
        score += (long) loadFactorPctCharterEngineRunPalletRes;
        String routeCharterEngineRunCargoTreeRes = VTSCharterEngineRunPolicy.routeCharterEngineRunCargoTree(units * 4L + 3L, units * 4L + 11L, units * 6L + 10L);
        notes = notes + ("," + routeCharterEngineRunCargoTreeRes);
        long respondCharterEngineRunStandWeightRes = VTSCharterEngineRunHandler.respondCharterEngineRunStandWeight("release", 2712L, 57L);
        score += respondCharterEngineRunStandWeightRes;
        long weighCharterEngineRunAgingRes = VTSCharterEngineRun.weighCharterEngineRunAging(2629L, 2560L);
        score += weighCharterEngineRunAgingRes;
        double takeoffMassKgCharterEngineRunPushbackRes = VTSCharterEngineRunCalc.takeoffMassKgCharterEngineRunPushback((double) units * 2.01 + 17.2, (double) units * 2.03 + 25.1, (double) units * 2.92 + 9.8, (double) units * 2.64 + 1.2);
        score += (long) takeoffMassKgCharterEngineRunPushbackRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterEngineRunTurnRes = VTSCharterEngineRunPolicy.routeCharterEngineRunTurn(units * 6L + 24L, units * 6L + 17L, units * 6L + 24L);
        notes = notes + ("|" + routeCharterEngineRunTurnRes);
        String screenCharterEngineRunGalleyNotesRes = VTSCharterEngineRunValidator.screenCharterEngineRunGalleyNotes((double) units * 3.92 + 3.7, units * 1L + 15L);
        notes = notes + (";" + screenCharterEngineRunGalleyNotesRes);
        long modularCharterEngineRunKeyRes = VTSCharterEngineRun.modularCharterEngineRunKey(2723L);
        score += modularCharterEngineRunKeyRes;
        double ancillaryShareCharterEngineRunBagRes = VTSCharterEngineRunCalc.ancillaryShareCharterEngineRunBag((double) units * 1.55 + 12.6, (double) units * 3.71 + 8.7);
        score += (long) ancillaryShareCharterEngineRunBagRes;
        long decodeCharterEngineRunTailRes = VTSCharterEngineRunAdapter.decodeCharterEngineRunTail("RELEASED");
        score += decodeCharterEngineRunTailRes;
        String classifyCharterEngineRunBeltMemberRes = VTSCharterEngineRunPolicy.classifyCharterEngineRunBeltMember(units * 8L + 7L, units * 2L + 17L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCharterEngineRunBeltMemberRes);
        String routeCharterEngineRunPushbackTreeRes = VTSCharterEngineRunPolicy.routeCharterEngineRunPushbackTree(units * 6L + 33L, units * 3L + 5L, units * 5L + 31L);
        notes = notes + ("|" + routeCharterEngineRunPushbackTreeRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterEngineRunBlockRes = VTSCharterEngineRunJob.batchCountCharterEngineRunBlock(new ArrayList<>(List.of(45L, 41L, 18L, 75L)), 1071L);
        score += batchCountCharterEngineRunBlockRes;
        boolean isDueCharterEngineRunCabinRes = VTSCharterEngineRunSchedule.isDueCharterEngineRunCabin(729L, 2823L, 551L);
        if (isDueCharterEngineRunCabinRes) score += 2L;
        String trailCharterEngineRunRerouteRes = VTSCharterEngineRunAuditHook.trailCharterEngineRunReroute("batch", "desk", 527L, 2270L);
        notes = notes + ("," + trailCharterEngineRunRerouteRes);
        long prorateCharterEngineRunDaysRes = VTSCharterEngineRun.prorateCharterEngineRunDays(900L, 1765L, 273L);
        score += prorateCharterEngineRunDaysRes;
        long backoffCharterEngineRunRes = VTSCharterEngineRun.backoffCharterEngineRun(2309L, 2163L, 904L);
        score += backoffCharterEngineRunRes;
        String viewCharterEngineRunDispatchRes = VTSCharterEngineRunMapper.viewCharterEngineRunDispatch((double) units * 2.01 + 24.0, (double) units * 3.35 + 23.1);
        notes = notes + ("/" + viewCharterEngineRunDispatchRes);
        List<Long> chunkByLoadCharterEngineRunRampRes = VTSCharterEngineRunJob.chunkByLoadCharterEngineRunRamp(new ArrayList<>(List.of(units * 7L + 25L, units * 1L + 24L, units * 2L + 34L, units * 8L + 26L, units * 4L + 14L)), units * 9L + 17L);
        score += chunkByLoadCharterEngineRunRampRes.size();
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterEngineRunBoardingOkRes = VTSCharterEngineRunValidator.checkCharterEngineRunBoardingOk((double) units * 3.17 + 20.2, (double) units * 3.47 + 28.0);
        if (checkCharterEngineRunBoardingOkRes) score += 6L;
        String labelCharterEngineRunKioskRes = VTSCharterEngineRunMapper.labelCharterEngineRunKiosk((double) units * 1.18 + 16.8, (double) units * 3.03 + 16.2, (double) units * 1.15 + 17.6);
        notes = notes + ("|" + labelCharterEngineRunKioskRes);
        long interpolateCharterEngineRunRes = VTSCharterEngineRun.interpolateCharterEngineRun(units * 6L + 22L);
        score += interpolateCharterEngineRunRes;
        List<Long> tallyBandsCharterEngineRunHangarRes = VTSCharterEngineRunJob.tallyBandsCharterEngineRunHangar(new ArrayList<>(List.of(units * 4L + 17L, units * 4L + 26L, units * 3L + 16L)));
        score += tallyBandsCharterEngineRunHangarRes.size();
        long escalateCharterEngineRunRes = VTSCharterEngineRun.escalateCharterEngineRun(736L, 764L);
        score += escalateCharterEngineRunRes;
        String windowForCharterEngineRunRes = VTSCharterEngineRun.windowForCharterEngineRun(units * 1L + 21L, units * 1L + 37L);
        notes = notes + ("/" + windowForCharterEngineRunRes);
        String classifyCharterEngineRunTurnLadderRes = VTSCharterEngineRunPolicy.classifyCharterEngineRunTurnLadder(units * 2L + 2L, units * 1L + 16L);
        notes = notes + ("," + classifyCharterEngineRunTurnLadderRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterEngineRunFareRes = VTSCharterEngineRunCalc.turnBufferMinCharterEngineRunFare((double) units * 2.97 + 6.2, (double) units * 2.47 + 8.4, (double) units * 1.12 + 20.1, (double) units * 1.88 + 29.9);
        score += (long) turnBufferMinCharterEngineRunFareRes;
        long staggerCharterEngineRunRes = VTSCharterEngineRun.staggerCharterEngineRun(472L, 1573L, 2929L);
        score += staggerCharterEngineRunRes;
        String vetCharterEngineRunRerouteNotesRes = VTSCharterEngineRunValidator.vetCharterEngineRunRerouteNotes((double) units * 2.17 + 18.4, (double) units * 0.97 + 15.6, (double) units * 3.14 + 4.8);
        notes = notes + ("/" + vetCharterEngineRunRerouteNotesRes);
        String wrapCharterEngineRunRadarRes = VTSCharterEngineRunAdapter.wrapCharterEngineRunRadar("HOLD", units * 8L + 30L);
        notes = notes + (";" + wrapCharterEngineRunRadarRes);
        boolean handleCharterEngineRunUpgradeAcceptsRes = VTSCharterEngineRunHandler.handleCharterEngineRunUpgradeAccepts("run", units * 5L + 20L, units * 2L + 37L);
        if (handleCharterEngineRunUpgradeAcceptsRes) score += 2L;
        boolean validateCharterEngineRunDeiceRes = VTSCharterEngineRunValidator.validateCharterEngineRunDeice(3.1, 1761L);
        if (validateCharterEngineRunDeiceRes) score += 8L;
        long spreadOfCharterEngineRunRampRes = VTSCharterEngineRunJob.spreadOfCharterEngineRunRamp(new ArrayList<>(List.of(units * 5L + 3L, units * 8L + 39L, units * 8L + 9L, units * 3L + 5L)));
        score += spreadOfCharterEngineRunRampRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterEngineRunDispatchMaskRes = VTSCharterEngineRunValidator.screenCharterEngineRunDispatchMask((double) units * 1.35 + 25.5, (double) units * 1.82 + 3.5);
        score += screenCharterEngineRunDispatchMaskRes;
        long decodeCharterEngineRunDeiceRes = VTSCharterEngineRunAdapter.decodeCharterEngineRunDeice("SLOT");
        score += decodeCharterEngineRunDeiceRes;
        long validateCharterEngineRunWeatherMaskRes = VTSCharterEngineRunValidator.validateCharterEngineRunWeatherMask((double) units * 1.83 + 17.7, units * 5L + 23L);
        score += validateCharterEngineRunWeatherMaskRes;
        String digestCharterEngineRunRampRes = VTSCharterEngineRunMapper.digestCharterEngineRunRamp((double) units * 1.85 + 11.4, (double) units * 1.53 + 13.5);
        notes = notes + ("/" + digestCharterEngineRunRampRes);
        long envelopeSumCharterEngineRunUpgradeRes = VTSCharterEngineRunAdapter.envelopeSumCharterEngineRunUpgrade(new ArrayList<>(List.of(22L, 88L, 46L, 43L)));
        score += envelopeSumCharterEngineRunUpgradeRes;
        long spreadOfCharterEngineRunBoardingRes = VTSCharterEngineRunJob.spreadOfCharterEngineRunBoarding(new ArrayList<>(List.of(5L, 8L, 8L)));
        score += spreadOfCharterEngineRunBoardingRes;
        List<Long> chunkByLoadCharterEngineRunLoungeRes = VTSCharterEngineRunJob.chunkByLoadCharterEngineRunLounge(new ArrayList<>(List.of(46L, 13L, 69L)), 137L);
        score += chunkByLoadCharterEngineRunLoungeRes.size();
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterEngineRunCrewRes = VTSCharterEngineRunCalc.loadFactorPctCharterEngineRunCrew((double) units * 0.95 + 1.5, (double) units * 1.13 + 29.9);
        score += (long) loadFactorPctCharterEngineRunCrewRes;
        String rateCharterEngineRunGateRes = VTSCharterEngineRunPolicy.rateCharterEngineRunGate(1660L, 1781L, 2716L);
        notes = notes + ("," + rateCharterEngineRunGateRes);
        long runningBalanceCharterEngineRunBlockRes = VTSCharterEngineRunJob.runningBalanceCharterEngineRunBlock(new ArrayList<>(List.of(44L, 80L, 74L, 51L)), 1641L);
        score += runningBalanceCharterEngineRunBlockRes;
        String viewCharterEngineRunDeiceRes = VTSCharterEngineRunMapper.viewCharterEngineRunDeice((double) units * 3.42 + 24.1, (double) units * 3.1 + 15.6);
        notes = notes + ("/" + viewCharterEngineRunDeiceRes);
        boolean respondCharterEngineRunFareAcceptsRes = VTSCharterEngineRunHandler.respondCharterEngineRunFareAccepts("pallet", units * 4L + 7L, units * 8L + 12L);
        if (respondCharterEngineRunFareAcceptsRes) score += 1L;
        long nextRunCharterEngineRunStandRes = VTSCharterEngineRunSchedule.nextRunCharterEngineRunStand(1588L);
        score += nextRunCharterEngineRunStandRes;
        String checkCharterEngineRunBoardingVerdictRes = VTSCharterEngineRunValidator.checkCharterEngineRunBoardingVerdict((double) units * 3.88 + 23.0, (double) units * 0.57 + 7.2);
        notes = notes + ("|" + checkCharterEngineRunBoardingVerdictRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterEngineRunHoldRes = VTSCharterEngineRunSchedule.nextOpenDayCharterEngineRunHold(2844L, new ArrayList<>(List.of(65L, 22L, 62L, 35L, 10L)));
        score += nextOpenDayCharterEngineRunHoldRes;
        long handleCharterEngineRunPalletAmountRes = VTSCharterEngineRunHandler.handleCharterEngineRunPalletAmount("release", units * 9L + 9L, units * 1L + 27L);
        score += handleCharterEngineRunPalletAmountRes;
        double deiceFluidLitresCharterEngineRunMealRes = VTSCharterEngineRunCalc.deiceFluidLitresCharterEngineRunMeal((double) units * 2.88 + 22.8, (double) units * 1.62 + 3.9, (double) units * 2.18 + 7.7);
        score += (long) deiceFluidLitresCharterEngineRunMealRes;
        String absorbCharterEngineRunBlockRes = VTSCharterEngineRunHandler.absorbCharterEngineRunBlock("run", 2641L);
        notes = notes + (";" + absorbCharterEngineRunBlockRes);
        String trailCharterEngineRunRes = VTSCharterEngineRun.trailCharterEngineRun(caseId + "-a", caseId + "-b", units * 9L + 6L, units * 5L + 15L);
        notes = notes + (";" + trailCharterEngineRunRes);
        String wrapCharterEngineRunGateRes = VTSCharterEngineRunAdapter.wrapCharterEngineRunGate("LOUNGE", units * 8L + 24L);
        notes = notes + (";" + wrapCharterEngineRunGateRes);
        long approvalForCharterEngineRunRes = VTSCharterEngineRun.approvalForCharterEngineRun(units * 7L + 18L, units * 6L + 10L);
        score += approvalForCharterEngineRunRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCharterEngineRunConnectAcceptsRes = VTSCharterEngineRunHandler.respondCharterEngineRunConnectAccepts("fail", 2258L, 2719L);
        if (respondCharterEngineRunConnectAcceptsRes) score += 7L;
        long collapseRepeatsCharterEngineRunKioskRes = VTSCharterEngineRunJob.collapseRepeatsCharterEngineRunKiosk(new ArrayList<>(List.of(units * 4L + 22L, units * 5L + 11L, units * 6L + 13L, units * 3L + 9L)));
        score += collapseRepeatsCharterEngineRunKioskRes;
        String encodeCharterEngineRunRadarRes = VTSCharterEngineRunAdapter.encodeCharterEngineRunRadar(units * 2L + 37L);
        notes = notes + ("/" + encodeCharterEngineRunRadarRes);
        String stampCharterEngineRunGateRes = VTSCharterEngineRunAuditHook.stampCharterEngineRunGate("ops", "agent", 1573L, 1819L);
        notes = notes + (";" + stampCharterEngineRunGateRes);
        long inspectCharterEngineRunHangarMaskRes = VTSCharterEngineRunValidator.inspectCharterEngineRunHangarMask((double) units * 2.24 + 5.2, (double) units * 2.87 + 21.0, (double) units * 1.8 + 18.7);
        score += inspectCharterEngineRunHangarMaskRes;
        String respondCharterEngineRunMileageRes = VTSCharterEngineRunHandler.respondCharterEngineRunMileage("coupon", units * 2L + 17L);
        notes = notes + ("|" + respondCharterEngineRunMileageRes);
        String severityCharterEngineRunCouponRes = VTSCharterEngineRunAuditHook.severityCharterEngineRunCoupon(caseId + "-b", units * 7L + 12L, units * 6L + 24L);
        notes = notes + ("/" + severityCharterEngineRunCouponRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterEngineRunRes = VTSCharterEngineRun.overflowCostCharterEngineRun(units * 5L + 28L, units * 6L + 21L);
        score += overflowCostCharterEngineRunRes;
        List<Long> tallyBandsCharterEngineRunDeiceRes = VTSCharterEngineRunJob.tallyBandsCharterEngineRunDeice(new ArrayList<>(List.of(units * 6L + 32L, units * 8L + 17L, units * 3L + 18L, units * 9L + 15L, units * 3L + 24L)));
        score += tallyBandsCharterEngineRunDeiceRes.size();
        String decideCharterEngineRunStandMemberRes = VTSCharterEngineRunPolicy.decideCharterEngineRunStandMember(2306L, 1776L, true);
        notes = notes + (";" + decideCharterEngineRunStandMemberRes);
        long nextOpenDayCharterEngineRunSlottingRes = VTSCharterEngineRunSchedule.nextOpenDayCharterEngineRunSlotting(units * 9L + 36L, new ArrayList<>(List.of(units * 7L + 5L, units * 6L + 11L, units * 9L + 27L, units * 9L + 15L)));
        score += nextOpenDayCharterEngineRunSlottingRes;
        long nextRunCharterEngineRunLoungeRes = VTSCharterEngineRunSchedule.nextRunCharterEngineRunLounge(444L);
        score += nextRunCharterEngineRunLoungeRes;
        double deiceFluidLitresCharterEngineRunBagRes = VTSCharterEngineRunCalc.deiceFluidLitresCharterEngineRunBag((double) units * 3.25 + 21.1, (double) units * 1.51 + 5.4, (double) units * 2.59 + 8.6);
        score += (long) deiceFluidLitresCharterEngineRunBagRes;
        long freeUnitCharterEngineRunRes = VTSCharterEngineRun.freeUnitCharterEngineRun(units * 6L + 5L, units * 4L + 17L);
        score += freeUnitCharterEngineRunRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterEngineRunDispatchTreeRes = VTSCharterEngineRunPolicy.gradeCharterEngineRunDispatchTree(2727L, 2644L, 1870L);
        notes = notes + ("|" + gradeCharterEngineRunDispatchTreeRes);
        long runningBalanceCharterEngineRunKioskRes = VTSCharterEngineRunJob.runningBalanceCharterEngineRunKiosk(new ArrayList<>(List.of(units * 3L + 6L, units * 7L + 24L, units * 5L + 22L, units * 2L + 20L, units * 4L + 31L)), units * 2L + 35L);
        score += runningBalanceCharterEngineRunKioskRes;
        List<Long> tallyBandsCharterEngineRunRadarRes = VTSCharterEngineRunJob.tallyBandsCharterEngineRunRadar(new ArrayList<>(List.of(units * 1L + 35L, units * 9L + 40L, units * 5L + 36L)));
        score += tallyBandsCharterEngineRunRadarRes.size();
        long compoundCharterEngineRunPenaltyRes = VTSCharterEngineRun.compoundCharterEngineRunPenalty(units * 4L + 27L, units * 8L + 29L);
        score += compoundCharterEngineRunPenaltyRes;
        long apportionCharterEngineRunRes = VTSCharterEngineRun.apportionCharterEngineRun(1455L, 845L, 1368L);
        score += apportionCharterEngineRunRes;
        long nearestCharterEngineRunPointRes = VTSCharterEngineRun.nearestCharterEngineRunPoint(units * 5L + 24L, new ArrayList<>(List.of(units * 5L + 10L, units * 9L + 4L, units * 4L + 40L, units * 2L + 6L)));
        score += nearestCharterEngineRunPointRes;
        String settledStateCharterEngineRunRes = VTSCharterEngineRun.settledStateCharterEngineRun(new ArrayList<>(List.of(units * 7L + 7L, units * 8L + 19L, units * 2L + 1L, units * 9L + 27L, units * 2L + 13L)));
        notes = notes + ("/" + settledStateCharterEngineRunRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterEngineRunRampRes = VTSCharterEngineRunAuditHook.auditCharterEngineRunRamp("batch", "batch", 2235L, 578L);
        notes = notes + ("/" + auditCharterEngineRunRampRes);
        List<Long> chunkByLoadCharterEngineRunConnectRes = VTSCharterEngineRunJob.chunkByLoadCharterEngineRunConnect(new ArrayList<>(List.of(units * 2L + 5L, units * 1L + 13L, units * 9L + 36L)), units * 3L + 12L);
        score += chunkByLoadCharterEngineRunConnectRes.size();
        long locateCharterEngineRunTwinRes = VTSCharterEngineRun.locateCharterEngineRunTwin(new ArrayList<>(List.of(units * 3L + 26L, units * 6L + 37L, units * 2L + 22L, units * 1L + 4L)), units * 9L + 6L, units * 2L + 14L);
        score += locateCharterEngineRunTwinRes;
        String rateCharterEngineRunLoungeScoreRes = VTSCharterEngineRunPolicy.rateCharterEngineRunLoungeScore(units * 8L + 37L, units * 4L + 4L, units * 6L + 20L);
        notes = notes + ("|" + rateCharterEngineRunLoungeScoreRes);
        long forecastCharterEngineRunRecentRes = VTSCharterEngineRun.forecastCharterEngineRunRecent(new ArrayList<>(List.of(82L, 60L, 43L, 37L, 31L)));
        score += forecastCharterEngineRunRecentRes;
        long longestStreakCharterEngineRunStandRes = VTSCharterEngineRunJob.longestStreakCharterEngineRunStand(new ArrayList<>(List.of(2L, 88L, 75L)), 1238L);
        score += longestStreakCharterEngineRunStandRes;
        long batchCountCharterEngineRunGateRes = VTSCharterEngineRunJob.batchCountCharterEngineRunGate(new ArrayList<>(List.of(65L, 45L, 43L)), 2712L);
        score += batchCountCharterEngineRunGateRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterEngineRunHangarErrorsRes = VTSCharterEngineRunValidator.validateCharterEngineRunHangarErrors((double) units * 0.52 + 20.0, (double) units * 1.28 + 23.3, (double) units * 2.3 + 18.5);
        score += validateCharterEngineRunHangarErrorsRes;
        double deiceFluidLitresCharterEngineRunTaxiRes = VTSCharterEngineRunCalc.deiceFluidLitresCharterEngineRunTaxi((double) units * 3.93 + 25.0, (double) units * 1.53 + 22.7, (double) units * 1.76 + 15.0);
        score += (long) deiceFluidLitresCharterEngineRunTaxiRes;
        String wrapCharterEngineRunRampRes = VTSCharterEngineRunAdapter.wrapCharterEngineRunRamp("BLOCK", units * 7L + 16L);
        notes = notes + ("," + wrapCharterEngineRunRampRes);
        String judgeCharterEngineRunDeiceTreeRes = VTSCharterEngineRunPolicy.judgeCharterEngineRunDeiceTree(units * 8L + 19L, units * 4L + 13L, units * 1L + 34L);
        notes = notes + ("," + judgeCharterEngineRunDeiceTreeRes);
        long spreadOfCharterEngineRunTailRes = VTSCharterEngineRunJob.spreadOfCharterEngineRunTail(new ArrayList<>(List.of(units * 6L + 9L, units * 3L + 22L, units * 1L + 30L)));
        score += spreadOfCharterEngineRunTailRes;
        long envelopeSumCharterEngineRunCabinRes = VTSCharterEngineRunAdapter.envelopeSumCharterEngineRunCabin(new ArrayList<>(List.of(units * 4L + 18L, units * 3L + 36L, units * 1L + 2L)));
        score += envelopeSumCharterEngineRunCabinRes;
        String routeCharterEngineRunDispatchLadderRes = VTSCharterEngineRunPolicy.routeCharterEngineRunDispatchLadder(1520L, 2445L);
        notes = notes + ("|" + routeCharterEngineRunDispatchLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterEngineRun review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCharterEngineRunCouponRateRes = VTSCharterEngineRun.tallyCharterEngineRunCouponRate(223L);
        score += tallyCharterEngineRunCouponRateRes;
        long batchCountCharterEngineRunUpliftRes = VTSCharterEngineRunJob.batchCountCharterEngineRunUplift(new ArrayList<>(List.of(52L, 33L, 49L)), 773L);
        score += batchCountCharterEngineRunUpliftRes;
        long envelopeSumCharterEngineRunUpgradeUpgradeRes = VTSCharterEngineRunAdapter.envelopeSumCharterEngineRunUpgradeUpgrade(new ArrayList<>(List.of(units * 4L + 21L, units * 9L + 11L, units * 1L + 15L, units * 5L + 11L)));
        score += envelopeSumCharterEngineRunUpgradeUpgradeRes;
        String snapshotCharterEngineRunStandRes = VTSCharterEngineRunMapper.snapshotCharterEngineRunStand((double) units * 2.2 + 7.3, (double) units * 1.56 + 6.3);
        notes = notes + ("|" + snapshotCharterEngineRunStandRes);
        long countSwitchesCharterEngineRunRes = VTSCharterEngineRun.countSwitchesCharterEngineRun(new ArrayList<>(List.of(units * 3L + 18L, units * 9L + 40L, units * 1L + 36L, units * 8L + 23L, units * 4L + 14L)));
        score += countSwitchesCharterEngineRunRes;
        long carryOverCharterEngineRunRes = VTSCharterEngineRun.carryOverCharterEngineRun(963L, 1066L, 2120L);
        score += carryOverCharterEngineRunRes;
        long nextRunCharterEngineRunCouponRes = VTSCharterEngineRunSchedule.nextRunCharterEngineRunCoupon(units * 6L + 25L);
        score += nextRunCharterEngineRunCouponRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterEngineRun(String caseId, long units) {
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
