package com.vantersea.maintenance;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one EngineRun: runs every rule and layer of the entity in steps. */
public final class VTSEngineRunReview {
    private VTSEngineRunReview() {}

    // EngineRun review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectEngineRunConnectNotesRes = VTSEngineRunValidator.inspectEngineRunConnectNotes((double) units * 4.0 + 8.2, (double) units * 2.6 + 6.8);
        notes = notes + (";" + inspectEngineRunConnectNotesRes);
        String trailEngineRunCargoRes = VTSEngineRunAuditHook.trailEngineRunCargo(caseId + "-c", caseId + "-c", units * 6L + 34L, units * 3L + 6L);
        notes = notes + (";" + trailEngineRunCargoRes);
        String vetEngineRunFareNotesRes = VTSEngineRunValidator.vetEngineRunFareNotes((double) units * 0.88 + 14.3, (double) units * 0.94 + 13.8, (double) units * 2.25 + 18.7);
        notes = notes + ("," + vetEngineRunFareNotesRes);
        long excessEngineRunTowRes = VTSEngineRunJob.excessEngineRunTow(new ArrayList<>(List.of(2L, 87L, 23L, 32L, 14L)), 2132L);
        score += excessEngineRunTowRes;
        long checkEngineRunUpliftMaskRes = VTSEngineRunValidator.checkEngineRunUpliftMask((double) units * 3.46 + 8.8, (double) units * 3.4 + 22.8);
        score += checkEngineRunUpliftMaskRes;
        long runningBalanceEngineRunHangarRes = VTSEngineRunJob.runningBalanceEngineRunHangar(new ArrayList<>(List.of(8L, 76L, 12L, 43L, 79L)), 2764L);
        score += runningBalanceEngineRunHangarRes;
        boolean inspectEngineRunBoardingOkRes = VTSEngineRunValidator.inspectEngineRunBoardingOk((double) units * 1.62 + 1.7, (double) units * 2.33 + 5.0, (double) units * 1.34 + 19.0);
        if (inspectEngineRunBoardingOkRes) score += 4L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityEngineRunRes = VTSEngineRun.parityEngineRun(2872L);
        score += parityEngineRunRes;
        String digestEngineRunFareRes = VTSEngineRunMapper.digestEngineRunFare((double) units * 2.49 + 8.2, (double) units * 2.23 + 3.2, (double) units * 1.8 + 9.5);
        notes = notes + ("/" + digestEngineRunFareRes);
        String hysteresisEngineRunRes = VTSEngineRun.hysteresisEngineRun(2084L, "batch");
        notes = notes + ("/" + hysteresisEngineRunRes);
        List<Long> chunkByLoadEngineRunFareRes = VTSEngineRunJob.chunkByLoadEngineRunFare(new ArrayList<>(List.of(units * 3L + 8L, units * 4L + 27L, units * 9L + 6L, units * 8L + 32L, units * 8L + 18L)), units * 4L + 8L);
        score += chunkByLoadEngineRunFareRes.size();
        List<Long> chunkByLoadEngineRunLoadRes = VTSEngineRunJob.chunkByLoadEngineRunLoad(new ArrayList<>(List.of(60L, 16L, 15L, 80L, 14L)), 1888L);
        score += chunkByLoadEngineRunLoadRes.size();
        String auditEngineRunHangarRes = VTSEngineRunAuditHook.auditEngineRunHangar(caseId + "-b", caseId + "-d", units * 4L + 40L, units * 1L + 15L);
        notes = notes + ("|" + auditEngineRunHangarRes);
        long nextOpenDayEngineRunConnectRes = VTSEngineRunSchedule.nextOpenDayEngineRunConnect(units * 4L + 14L, new ArrayList<>(List.of(units * 5L + 27L, units * 3L + 38L, units * 1L + 4L, units * 6L + 20L, units * 2L + 26L)));
        score += nextOpenDayEngineRunConnectRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareEngineRunRes = VTSEngineRun.fairShareEngineRun(368L, 1475L);
        score += fairShareEngineRunRes;
        String encodeEngineRunSlotRes = VTSEngineRunAdapter.encodeEngineRunSlot(units * 6L + 18L);
        notes = notes + ("|" + encodeEngineRunSlotRes);
        String labelEngineRunSlotRes = VTSEngineRunMapper.labelEngineRunSlot((double) units * 0.68 + 9.2, (double) units * 0.82 + 14.6);
        notes = notes + ("|" + labelEngineRunSlotRes);
        boolean isDueEngineRunKioskRes = VTSEngineRunSchedule.isDueEngineRunKiosk(1873L, 2398L, 2091L);
        if (isDueEngineRunKioskRes) score += 8L;
        long modularEngineRunKeyRes = VTSEngineRun.modularEngineRunKey(289L);
        score += modularEngineRunKeyRes;
        long sampledSumEngineRunRadarRes = VTSEngineRunJob.sampledSumEngineRunRadar(new ArrayList<>(List.of(units * 7L + 10L, units * 6L + 35L, units * 2L + 31L, units * 1L + 40L)));
        score += sampledSumEngineRunRadarRes;
        double loadFactorPctEngineRunConnectRes = VTSEngineRunCalc.loadFactorPctEngineRunConnect((double) units * 1.82 + 18.2, (double) units * 2.3 + 2.5);
        score += (long) loadFactorPctEngineRunConnectRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateEngineRunDispatchRes = VTSEngineRunAdapter.negotiateEngineRunDispatch(2439L, "SECTOR");
        notes = notes + ("," + negotiateEngineRunDispatchRes);
        String snapshotEngineRunSlottingRes = VTSEngineRunMapper.snapshotEngineRunSlotting((double) units * 1.0 + 20.9, (double) units * 3.12 + 28.3, (double) units * 1.13 + 10.4);
        notes = notes + ("," + snapshotEngineRunSlottingRes);
        String classifyEngineRunRampLadderRes = VTSEngineRunPolicy.classifyEngineRunRampLadder(897L, 2349L);
        notes = notes + ("/" + classifyEngineRunRampLadderRes);
        String viewEngineRunHoldStandRes = VTSEngineRunMapper.viewEngineRunHoldStand((double) units * 2.07 + 29.5, (double) units * 2.09 + 22.7, (double) units * 1.68 + 14.5);
        notes = notes + (";" + viewEngineRunHoldStandRes);
        long screenEngineRunRerouteErrorsRes = VTSEngineRunValidator.screenEngineRunRerouteErrors((double) units * 2.46 + 16.5, units * 4L + 40L);
        score += screenEngineRunRerouteErrorsRes;
        long spreadOfEngineRunMealRes = VTSEngineRunJob.spreadOfEngineRunMeal(new ArrayList<>(List.of(units * 1L + 30L, units * 9L + 19L, units * 3L + 28L, units * 4L + 29L, units * 9L + 27L)));
        score += spreadOfEngineRunMealRes;
        long missedRunsEngineRunLoungeRes = VTSEngineRunSchedule.missedRunsEngineRunLounge(2797L, 1327L);
        score += missedRunsEngineRunLoungeRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotEngineRunDispatchRes = VTSEngineRunMapper.snapshotEngineRunDispatch((double) units * 2.72 + 4.2, (double) units * 1.91 + 17.9);
        notes = notes + ("|" + snapshotEngineRunDispatchRes);
        String vetEngineRunConnectNotesRes = VTSEngineRunValidator.vetEngineRunConnectNotes((double) units * 3.18 + 5.6, (double) units * 2.47 + 6.3, (double) units * 3.98 + 19.5);
        notes = notes + ("/" + vetEngineRunConnectNotesRes);
        String negotiateEngineRunStandRes = VTSEngineRunAdapter.negotiateEngineRunStand(130L, "DEICE");
        notes = notes + ("|" + negotiateEngineRunStandRes);
        long absorbEngineRunCabinAmountRes = VTSEngineRunHandler.absorbEngineRunCabinAmount("unknown", 2280L, 900L);
        score += absorbEngineRunCabinAmountRes;
        String decideEngineRunBagLadderRes = VTSEngineRunPolicy.decideEngineRunBagLadder(units * 6L + 7L, units * 2L + 26L);
        notes = notes + (";" + decideEngineRunBagLadderRes);
        long headroomEngineRunRes = VTSEngineRun.headroomEngineRun(units * 8L + 6L, units * 8L + 10L);
        score += headroomEngineRunRes;
        long reconcileEngineRunRes = VTSEngineRun.reconcileEngineRun(new ArrayList<>(List.of(units * 5L + 18L, units * 4L + 2L, units * 5L + 3L, units * 8L + 7L)), new ArrayList<>(List.of(units * 3L + 19L, units * 8L + 34L, units * 8L + 25L, units * 4L + 16L)), units * 7L + 2L);
        score += reconcileEngineRunRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankEngineRunRes = VTSEngineRun.rankEngineRun(760L, 1318L, 2057L, true);
        score += rankEngineRunRes;
        String classifyEngineRunLoadRes = VTSEngineRun.classifyEngineRunLoad((double) units * 3.53 + 9.3, (double) units * 0.89 + 1.4, (double) units * 1.86 + 27.5);
        notes = notes + ("," + classifyEngineRunLoadRes);
        double loadFactorPctEngineRunPalletRes = VTSEngineRunCalc.loadFactorPctEngineRunPallet((double) units * 3.27 + 10.2, (double) units * 2.91 + 22.0);
        score += (long) loadFactorPctEngineRunPalletRes;
        long sampledSumEngineRunUpliftRes = VTSEngineRunJob.sampledSumEngineRunUplift(new ArrayList<>(List.of(units * 4L + 6L, units * 8L + 13L, units * 4L + 28L)));
        score += sampledSumEngineRunUpliftRes;
        long nextOpenDayEngineRunMileageRes = VTSEngineRunSchedule.nextOpenDayEngineRunMileage(units * 5L + 37L, new ArrayList<>(List.of(units * 6L + 8L, units * 3L + 35L, units * 2L + 18L, units * 9L + 38L, units * 5L + 15L)));
        score += nextOpenDayEngineRunMileageRes;
        String auditEngineRunDeiceRes = VTSEngineRunAuditHook.auditEngineRunDeice("batch", "batch", 1764L, 492L);
        notes = notes + (";" + auditEngineRunDeiceRes);
        String windowNowEngineRunMealRes = VTSEngineRunSchedule.windowNowEngineRunMeal(1579L, 209L);
        notes = notes + (";" + windowNowEngineRunMealRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkEngineRunMileageOkRes = VTSEngineRunValidator.checkEngineRunMileageOk((double) units * 3.65 + 7.2, units * 9L + 22L);
        if (checkEngineRunMileageOkRes) score += 2L;
        long batchCountEngineRunLoungeRes = VTSEngineRunJob.batchCountEngineRunLounge(new ArrayList<>(List.of(46L, 13L, 17L)), 2687L);
        score += batchCountEngineRunLoungeRes;
        String auditEngineRunMileageRes = VTSEngineRunAuditHook.auditEngineRunMileage(caseId + "-b", caseId + "-a", units * 6L + 2L, units * 4L + 30L);
        notes = notes + ("|" + auditEngineRunMileageRes);
        double deiceFluidLitresEngineRunTaxiRes = VTSEngineRunCalc.deiceFluidLitresEngineRunTaxi((double) units * 2.58 + 12.5, (double) units * 2.48 + 25.0, (double) units * 2.27 + 16.9);
        score += (long) deiceFluidLitresEngineRunTaxiRes;
        long nextOpenDayEngineRunDispatchRes = VTSEngineRunSchedule.nextOpenDayEngineRunDispatch(units * 3L + 12L, new ArrayList<>(List.of(units * 8L + 12L, units * 5L + 35L, units * 2L + 5L, units * 8L + 12L, units * 3L + 23L)));
        score += nextOpenDayEngineRunDispatchRes;
        String respondEngineRunTailRes = VTSEngineRunHandler.respondEngineRunTail("belt", units * 2L + 39L);
        notes = notes + (";" + respondEngineRunTailRes);
        String inspectEngineRunUpgradeNotesRes = VTSEngineRunValidator.inspectEngineRunUpgradeNotes((double) units * 2.73 + 19.1, (double) units * 1.04 + 27.0);
        notes = notes + (";" + inspectEngineRunUpgradeNotesRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresEngineRunPushbackRes = VTSEngineRunCalc.deiceFluidLitresEngineRunPushback((double) units * 0.55 + 15.6, (double) units * 2.46 + 2.6, (double) units * 3.98 + 14.7);
        score += (long) deiceFluidLitresEngineRunPushbackRes;
        boolean withinLimitEngineRunRes = VTSEngineRun.withinLimitEngineRun((double) units * 1.61 + 25.0, (double) units * 1.34 + 5.4, (double) units * 1.24 + 25.1);
        if (withinLimitEngineRunRes) score += 7L;
        long prorateEngineRunDaysRes = VTSEngineRun.prorateEngineRunDays(units * 2L + 30L, units * 6L + 15L, units * 6L + 25L);
        score += prorateEngineRunDaysRes;
        long forecastEngineRunRecentRes = VTSEngineRun.forecastEngineRunRecent(new ArrayList<>(List.of(51L, 14L, 56L, 83L)));
        score += forecastEngineRunRecentRes;
        String negotiateEngineRunGateRes = VTSEngineRunAdapter.negotiateEngineRunGate(2303L, "HANGAR");
        notes = notes + ("/" + negotiateEngineRunGateRes);
        double bagExcessFeeEngineRunSectorRes = VTSEngineRunCalc.bagExcessFeeEngineRunSector((double) units * 1.38 + 6.0, (double) units * 0.9 + 23.1, (double) units * 0.84 + 6.3, (double) units * 1.19 + 12.2);
        score += (long) bagExcessFeeEngineRunSectorRes;
        String judgeEngineRunUpliftRes = VTSEngineRunPolicy.judgeEngineRunUplift(327L, 1401L, 714L);
        notes = notes + ("/" + judgeEngineRunUpliftRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveEngineRunDispatchRes = VTSEngineRunHandler.receiveEngineRunDispatch("fail", units * 8L + 20L);
        notes = notes + ("," + receiveEngineRunDispatchRes);
        long spreadOfEngineRunRampRes = VTSEngineRunJob.spreadOfEngineRunRamp(new ArrayList<>(List.of(units * 8L + 10L, units * 6L + 8L, units * 6L + 23L, units * 3L + 21L)));
        score += spreadOfEngineRunRampRes;
        long envelopeSumEngineRunWeatherRes = VTSEngineRunAdapter.envelopeSumEngineRunWeather(new ArrayList<>(List.of(units * 8L + 37L, units * 7L + 10L, units * 4L + 20L, units * 4L + 32L)));
        score += envelopeSumEngineRunWeatherRes;
        long nextRunEngineRunBeltRes = VTSEngineRunSchedule.nextRunEngineRunBelt(units * 9L + 40L);
        score += nextRunEngineRunBeltRes;
        String routeEngineRunSlottingTreeRes = VTSEngineRunPolicy.routeEngineRunSlottingTree(units * 5L + 17L, units * 1L + 28L, units * 6L + 24L);
        notes = notes + ("/" + routeEngineRunSlottingTreeRes);
        String wrapEngineRunDispatchRes = VTSEngineRunAdapter.wrapEngineRunDispatch("LOAD", 2231L);
        notes = notes + ("/" + wrapEngineRunDispatchRes);
        long carryOverEngineRunRes = VTSEngineRun.carryOverEngineRun(2080L, 2831L, 2412L);
        score += carryOverEngineRunRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunEngineRunFareRes = VTSEngineRunSchedule.nextRunEngineRunFare(units * 2L + 18L);
        score += nextRunEngineRunFareRes;
        long bandIndexEngineRunRes = VTSEngineRun.bandIndexEngineRun(1418L, new ArrayList<>(List.of(18L, 51L, 50L, 16L)));
        score += bandIndexEngineRunRes;
        long envelopeSumEngineRunKioskRes = VTSEngineRunAdapter.envelopeSumEngineRunKiosk(new ArrayList<>(List.of(units * 5L + 29L, units * 4L + 29L, units * 9L + 37L, units * 5L + 26L)));
        score += envelopeSumEngineRunKioskRes;
        boolean enforceEngineRunLimitRes = VTSEngineRun.enforceEngineRunLimit(1.1, 56.0, 57.8);
        if (enforceEngineRunLimitRes) score += 9L;
        long freeUnitEngineRunRes = VTSEngineRun.freeUnitEngineRun(2229L, 2525L);
        score += freeUnitEngineRunRes;
        String digestEngineRunBoardingRes = VTSEngineRunMapper.digestEngineRunBoarding((double) units * 1.71 + 5.6, (double) units * 1.52 + 14.0, (double) units * 0.88 + 2.2);
        notes = notes + (";" + digestEngineRunBoardingRes);
        boolean isDueEngineRunFareRes = VTSEngineRunSchedule.isDueEngineRunFare(units * 5L + 34L, units * 5L + 17L, units * 6L + 26L);
        if (isDueEngineRunFareRes) score += 1L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeEngineRunWeatherMemberRes = VTSEngineRunPolicy.gradeEngineRunWeatherMember(units * 8L + 31L, units * 9L + 4L, (units % 2L) == 0L);
        notes = notes + ("|" + gradeEngineRunWeatherMemberRes);
        boolean checkEngineRunTaxiOkRes = VTSEngineRunValidator.checkEngineRunTaxiOk((double) units * 2.12 + 29.7, (double) units * 0.8 + 24.6);
        if (checkEngineRunTaxiOkRes) score += 7L;
        String judgeEngineRunFuelRes = VTSEngineRunPolicy.judgeEngineRunFuel(units * 7L + 32L, units * 7L + 33L, units * 5L + 37L);
        notes = notes + ("|" + judgeEngineRunFuelRes);
        String routeEngineRunCargoScoreRes = VTSEngineRunPolicy.routeEngineRunCargoScore(816L, 1189L, 517L);
        notes = notes + ("," + routeEngineRunCargoScoreRes);
        String gradeEngineRunRadarRes = VTSEngineRunPolicy.gradeEngineRunRadar(1197L, 11L, 2978L);
        notes = notes + ("|" + gradeEngineRunRadarRes);
        String handleEngineRunFuelRes = VTSEngineRunHandler.handleEngineRunFuel("unknown", units * 6L + 11L);
        notes = notes + (";" + handleEngineRunFuelRes);
        String rateEngineRunPaxMemberRes = VTSEngineRunPolicy.rateEngineRunPaxMember(2080L, 400L, false);
        notes = notes + ("/" + rateEngineRunPaxMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetEngineRunKioskOkRes = VTSEngineRunValidator.vetEngineRunKioskOk((double) units * 1.22 + 19.2, (double) units * 1.52 + 24.7);
        if (vetEngineRunKioskOkRes) score += 4L;
        double turnBufferMinEngineRunRadarRes = VTSEngineRunCalc.turnBufferMinEngineRunRadar((double) units * 3.27 + 8.3, (double) units * 3.85 + 5.1, (double) units * 3.32 + 15.7, (double) units * 3.88 + 11.0);
        score += (long) turnBufferMinEngineRunRadarRes;
        long approvalForEngineRunRes = VTSEngineRun.approvalForEngineRun(1523L, 735L);
        score += approvalForEngineRunRes;
        String handleEngineRunFareStrictRes = VTSEngineRunHandler.handleEngineRunFareStrict("run", 2154L, 21L);
        notes = notes + ("|" + handleEngineRunFareStrictRes);
        String encodeEngineRunFuelRes = VTSEngineRunAdapter.encodeEngineRunFuel(2589L);
        notes = notes + ("|" + encodeEngineRunFuelRes);
        String summaryEngineRunCouponRes = VTSEngineRunMapper.summaryEngineRunCoupon((double) units * 2.2 + 25.4, (double) units * 3.7 + 29.5, (double) units * 3.64 + 18.8);
        notes = notes + ("," + summaryEngineRunCouponRes);
        double tripFuelKgEngineRunGalleyRes = VTSEngineRunCalc.tripFuelKgEngineRunGalley((double) units * 3.64 + 20.9, (double) units * 3.41 + 11.5, (double) units * 2.04 + 20.0, (double) units * 3.87 + 10.4);
        score += (long) tripFuelKgEngineRunGalleyRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeEngineRunFareTreeRes = VTSEngineRunPolicy.routeEngineRunFareTree(units * 7L + 28L, units * 2L + 8L, units * 7L + 37L);
        notes = notes + ("|" + routeEngineRunFareTreeRes);
        String decideEngineRunLoungeTreeRes = VTSEngineRunPolicy.decideEngineRunLoungeTree(2947L, 1480L, 1957L);
        notes = notes + ("|" + decideEngineRunLoungeTreeRes);
        double yieldPerMileEngineRunSectorRes = VTSEngineRunCalc.yieldPerMileEngineRunSector((double) units * 1.14 + 16.4, (double) units * 3.99 + 3.6);
        score += (long) yieldPerMileEngineRunSectorRes;
        boolean screenEngineRunCouponRes = VTSEngineRunValidator.screenEngineRunCoupon(2.0, 10.5);
        if (screenEngineRunCouponRes) score += 4L;
        String handleEngineRunFuelStrictRes = VTSEngineRunHandler.handleEngineRunFuelStrict("belt", 2586L, 23L);
        notes = notes + (";" + handleEngineRunFuelStrictRes);
        long luhnEngineRunReferenceRes = VTSEngineRun.luhnEngineRunReference(units * 2L + 29L);
        score += luhnEngineRunReferenceRes;
        long stepsPassedEngineRunRes = VTSEngineRun.stepsPassedEngineRun(units * 3L + 9L, new ArrayList<>(List.of(units * 1L + 4L, units * 2L + 40L, units * 4L + 2L)));
        score += stepsPassedEngineRunRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenEngineRunKioskErrorsRes = VTSEngineRunValidator.screenEngineRunKioskErrors((double) units * 2.06 + 5.4, (double) units * 3.13 + 2.0, (double) units * 2.97 + 14.3);
        score += screenEngineRunKioskErrorsRes;
        long accrueLateEngineRunRes = VTSEngineRun.accrueLateEngineRun(units * 1L + 38L, units * 2L + 9L);
        score += accrueLateEngineRunRes;
        long steppedPenaltyEngineRunRes = VTSEngineRun.steppedPenaltyEngineRun(1039L, 219L);
        score += steppedPenaltyEngineRunRes;
        boolean checkEngineRunSlottingOkRes = VTSEngineRunValidator.checkEngineRunSlottingOk((double) units * 1.47 + 19.9, (double) units * 0.89 + 15.5, (double) units * 1.94 + 11.6);
        if (checkEngineRunSlottingOkRes) score += 5L;
        String labelEngineRunRadarRes = VTSEngineRunMapper.labelEngineRunRadar((double) units * 2.63 + 9.3, (double) units * 2.32 + 26.4);
        notes = notes + ("," + labelEngineRunRadarRes);
        long receiveEngineRunDispatchAmountRes = VTSEngineRunHandler.receiveEngineRunDispatchAmount("meal", units * 5L + 11L, units * 5L + 33L);
        score += receiveEngineRunDispatchAmountRes;
        List<Long> spreadEngineRunRes = VTSEngineRun.spreadEngineRun(2315L, new ArrayList<>(List.of(48L, 7L, 89L)));
        score += spreadEngineRunRes.size();
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryEngineRunLoadRes = VTSEngineRunMapper.summaryEngineRunLoad((double) units * 1.98 + 21.6, (double) units * 1.3 + 27.0, (double) units * 0.78 + 7.8);
        notes = notes + ("," + summaryEngineRunLoadRes);
        boolean receiveEngineRunPalletAcceptsRes = VTSEngineRunHandler.receiveEngineRunPalletAccepts("unknown", 1692L, 2907L);
        if (receiveEngineRunPalletAcceptsRes) score += 9L;
        long checkEngineRunLoungeErrorsRes = VTSEngineRunValidator.checkEngineRunLoungeErrors((double) units * 0.62 + 3.7, (double) units * 2.91 + 21.7, (double) units * 1.12 + 6.6);
        score += checkEngineRunLoungeErrorsRes;
        long spreadOfEngineRunCrewRes = VTSEngineRunJob.spreadOfEngineRunCrew(new ArrayList<>(List.of(units * 6L + 31L, units * 5L + 3L, units * 4L + 13L)));
        score += spreadOfEngineRunCrewRes;
        long runningBalanceEngineRunStandRes = VTSEngineRunJob.runningBalanceEngineRunStand(new ArrayList<>(List.of(63L, 47L, 1L)), 387L);
        score += runningBalanceEngineRunStandRes;
        long steadyBandEngineRunRes = VTSEngineRun.steadyBandEngineRun(units * 3L + 33L, units * 2L + 21L);
        score += steadyBandEngineRunRes;
        long respondEngineRunRadarWeightRes = VTSEngineRunHandler.respondEngineRunRadarWeight("run", units * 8L + 9L, units * 8L + 31L);
        score += respondEngineRunRadarWeightRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatEngineRunRes = VTSEngineRun.flagRepeatEngineRun(new ArrayList<>(List.of(80L, 17L, 67L, 40L, 10L)), 841L, 2014L);
        if (flagRepeatEngineRunRes) score += 3L;
        long sampledSumEngineRunFuelRes = VTSEngineRunJob.sampledSumEngineRunFuel(new ArrayList<>(List.of(units * 7L + 28L, units * 9L + 36L, units * 8L + 9L, units * 3L + 30L, units * 2L + 17L)));
        score += sampledSumEngineRunFuelRes;
        List<Long> tallyBandsEngineRunKioskRes = VTSEngineRunJob.tallyBandsEngineRunKiosk(new ArrayList<>(List.of(units * 4L + 13L, units * 1L + 28L, units * 2L + 20L)));
        score += tallyBandsEngineRunKioskRes.size();
        String auditEngineRunMileageCabinRes = VTSEngineRunAuditHook.auditEngineRunMileageCabin("batch", "batch", 319L, 1495L);
        notes = notes + ("," + auditEngineRunMileageCabinRes);
        long spreadOfEngineRunGalleyRes = VTSEngineRunJob.spreadOfEngineRunGalley(new ArrayList<>(List.of(units * 4L + 21L, units * 5L + 20L, units * 3L + 9L)));
        score += spreadOfEngineRunGalleyRes;
        double loadFactorPctEngineRunDeiceRes = VTSEngineRunCalc.loadFactorPctEngineRunDeice((double) units * 3.78 + 19.2, (double) units * 1.14 + 13.7);
        score += (long) loadFactorPctEngineRunDeiceRes;
        long apportionEngineRunRes = VTSEngineRun.apportionEngineRun(222L, 498L, 721L);
        score += apportionEngineRunRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowEngineRunMeanRes = VTSEngineRun.windowEngineRunMean(new ArrayList<>(List.of(units * 2L + 20L, units * 1L + 39L, units * 6L + 13L, units * 8L + 27L, units * 3L + 26L)), units * 6L + 16L);
        score += windowEngineRunMeanRes;
        double deiceFluidLitresEngineRunConnectRes = VTSEngineRunCalc.deiceFluidLitresEngineRunConnect((double) units * 1.07 + 23.3, (double) units * 3.23 + 14.2, (double) units * 3.67 + 14.3);
        score += (long) deiceFluidLitresEngineRunConnectRes;
        double turnBufferMinEngineRunMileageRes = VTSEngineRunCalc.turnBufferMinEngineRunMileage((double) units * 1.9 + 21.8, (double) units * 2.42 + 19.1, (double) units * 3.16 + 6.0, (double) units * 3.14 + 14.9);
        score += (long) turnBufferMinEngineRunMileageRes;
        long screenEngineRunRerouteMaskRes = VTSEngineRunValidator.screenEngineRunRerouteMask((double) units * 0.65 + 12.0, (double) units * 3.81 + 6.8, (double) units * 1.32 + 22.0);
        score += screenEngineRunRerouteMaskRes;
        String inspectEngineRunBeltVerdictRes = VTSEngineRunValidator.inspectEngineRunBeltVerdict((double) units * 1.92 + 4.8, (double) units * 1.83 + 12.8);
        notes = notes + ("/" + inspectEngineRunBeltVerdictRes);
        long sampledSumEngineRunDispatchRes = VTSEngineRunJob.sampledSumEngineRunDispatch(new ArrayList<>(List.of(units * 9L + 9L, units * 8L + 27L, units * 9L + 11L)));
        score += sampledSumEngineRunDispatchRes;
        long excessEngineRunGateRes = VTSEngineRunJob.excessEngineRunGate(new ArrayList<>(List.of(units * 3L + 1L, units * 6L + 22L, units * 6L + 30L)), units * 6L + 33L);
        score += excessEngineRunGateRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewEngineRunHoldRes = VTSEngineRunMapper.viewEngineRunHold((double) units * 0.85 + 4.2, (double) units * 1.59 + 2.1);
        notes = notes + ("|" + viewEngineRunHoldRes);
        boolean isDueEngineRunBeltRes = VTSEngineRunSchedule.isDueEngineRunBelt(1695L, 2827L, 552L);
        if (isDueEngineRunBeltRes) score += 2L;
        boolean reactEngineRunBlockAcceptsRes = VTSEngineRunHandler.reactEngineRunBlockAccepts("fail", 1482L, 1318L);
        if (reactEngineRunBlockAcceptsRes) score += 9L;
        double reserveFuelKgEngineRunApronRes = VTSEngineRunCalc.reserveFuelKgEngineRunApron((double) units * 3.85 + 18.9, (double) units * 2.75 + 24.5, (double) units * 3.91 + 7.9);
        score += (long) reserveFuelKgEngineRunApronRes;
        String handleEngineRunRadarRes = VTSEngineRunHandler.handleEngineRunRadar("release", 2576L);
        notes = notes + ("|" + handleEngineRunRadarRes);
        double bagExcessFeeEngineRunCrewRes = VTSEngineRunCalc.bagExcessFeeEngineRunCrew((double) units * 1.92 + 6.7, (double) units * 3.72 + 23.5, (double) units * 1.62 + 1.6, (double) units * 1.43 + 8.4);
        score += (long) bagExcessFeeEngineRunCrewRes;
        long tallyEngineRunKioskFactorRes = VTSEngineRun.tallyEngineRunKioskFactor(units * 5L + 17L);
        score += tallyEngineRunKioskFactorRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeEngineRunRadarRes = VTSEngineRunAdapter.decodeEngineRunRadar("WEATHER");
        score += decodeEngineRunRadarRes;
        String snapshotEngineRunRerouteRes = VTSEngineRunMapper.snapshotEngineRunReroute((double) units * 3.58 + 9.9, (double) units * 1.51 + 20.8, (double) units * 1.19 + 10.2);
        notes = notes + ("," + snapshotEngineRunRerouteRes);
        String judgeEngineRunUpgradeLadderRes = VTSEngineRunPolicy.judgeEngineRunUpgradeLadder(units * 6L + 5L, units * 2L + 14L);
        notes = notes + ("/" + judgeEngineRunUpgradeLadderRes);
        String respondEngineRunManifestStrictRes = VTSEngineRunHandler.respondEngineRunManifestStrict("run", 501L, 22L);
        notes = notes + ("|" + respondEngineRunManifestStrictRes);
        long decayedEngineRunBalanceRes = VTSEngineRun.decayedEngineRunBalance(1357L, 1622L);
        score += decayedEngineRunBalanceRes;
        long bestOfferEngineRunRes = VTSEngineRun.bestOfferEngineRun(units * 5L + 20L, units * 9L + 4L, (units % 2L) == 0L);
        score += bestOfferEngineRunRes;
        String classifyEngineRunCrewScoreRes = VTSEngineRunPolicy.classifyEngineRunCrewScore(units * 5L + 11L, units * 3L + 36L, units * 3L + 6L);
        notes = notes + ("|" + classifyEngineRunCrewScoreRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverEngineRunRes = VTSEngineRun.countOverEngineRun(new ArrayList<>(List.of(units * 3L + 16L, units * 2L + 27L, units * 8L + 36L, units * 8L + 30L, units * 9L + 10L)), units * 8L + 34L);
        score += countOverEngineRunRes;
        String judgeEngineRunHoldMemberRes = VTSEngineRunPolicy.judgeEngineRunHoldMember(1297L, 2169L, false);
        notes = notes + ("," + judgeEngineRunHoldMemberRes);
        long decodeEngineRunDispatchRes = VTSEngineRunAdapter.decodeEngineRunDispatch("CARGO");
        score += decodeEngineRunDispatchRes;
        String wrapEngineRunLoungeRes = VTSEngineRunAdapter.wrapEngineRunLounge("??", 2836L);
        notes = notes + (";" + wrapEngineRunLoungeRes);
        long weighEngineRunAgingRes = VTSEngineRun.weighEngineRunAging(418L, 2811L);
        score += weighEngineRunAgingRes;
        long longestStreakEngineRunRadarRes = VTSEngineRunJob.longestStreakEngineRunRadar(new ArrayList<>(List.of(units * 4L + 34L, units * 9L + 33L, units * 9L + 26L, units * 8L + 37L, units * 8L + 40L)), units * 7L + 28L);
        score += longestStreakEngineRunRadarRes;
        long backoffEngineRunRes = VTSEngineRun.backoffEngineRun(units * 2L + 23L, units * 9L + 9L, units * 5L + 39L);
        score += backoffEngineRunRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesEngineRunRes = VTSEngineRun.countSwitchesEngineRun(new ArrayList<>(List.of(units * 4L + 40L, units * 3L + 36L, units * 4L + 29L, units * 3L + 21L, units * 6L + 16L)));
        score += countSwitchesEngineRunRes;
        long sampledSumEngineRunLoadRes = VTSEngineRunJob.sampledSumEngineRunLoad(new ArrayList<>(List.of(units * 5L + 28L, units * 4L + 31L, units * 5L + 4L, units * 2L + 19L)));
        score += sampledSumEngineRunLoadRes;
        String classifyEngineRunGateLadderRes = VTSEngineRunPolicy.classifyEngineRunGateLadder(1152L, 2655L);
        notes = notes + ("|" + classifyEngineRunGateLadderRes);
        String labelEngineRunCabinRes = VTSEngineRunMapper.labelEngineRunCabin((double) units * 2.48 + 17.1, (double) units * 3.6 + 19.0, (double) units * 2.72 + 4.5);
        notes = notes + ("," + labelEngineRunCabinRes);
        long runningBalanceEngineRunPalletRes = VTSEngineRunJob.runningBalanceEngineRunPallet(new ArrayList<>(List.of(units * 8L + 33L, units * 4L + 22L, units * 7L + 40L, units * 9L + 34L, units * 6L + 32L)), units * 7L + 23L);
        score += runningBalanceEngineRunPalletRes;
        long ageEngineRunRes = VTSEngineRun.ageEngineRun(units * 1L + 12L, units * 3L + 35L);
        score += ageEngineRunRes;
        String severityEngineRunLoungeRes = VTSEngineRunAuditHook.severityEngineRunLounge(caseId + "-b", units * 4L + 26L, units * 4L + 8L);
        notes = notes + ("|" + severityEngineRunLoungeRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointEngineRunBlockRes = VTSEngineRunAuditHook.checkpointEngineRunBlock("agent", 1852L);
        notes = notes + ("/" + checkpointEngineRunBlockRes);
        long longestStreakEngineRunCargoRes = VTSEngineRunJob.longestStreakEngineRunCargo(new ArrayList<>(List.of(units * 3L + 21L, units * 6L + 22L, units * 9L + 40L, units * 5L + 23L, units * 1L + 21L)), units * 5L + 38L);
        score += longestStreakEngineRunCargoRes;
        String auditEngineRunFareRes = VTSEngineRunAuditHook.auditEngineRunFare(caseId + "-b", caseId + "-c", units * 9L + 27L, units * 1L + 15L);
        notes = notes + ("," + auditEngineRunFareRes);
        String stampEngineRunRes = VTSEngineRun.stampEngineRun(caseId + "-a", caseId + "-a", units * 9L + 28L, units * 4L + 34L);
        notes = notes + ("/" + stampEngineRunRes);
        String routeEngineRunTailLadderRes = VTSEngineRunPolicy.routeEngineRunTailLadder(units * 3L + 6L, units * 9L + 19L);
        notes = notes + ("," + routeEngineRunTailLadderRes);
        long decodeEngineRunTowRes = VTSEngineRunAdapter.decodeEngineRunTow("HANGAR");
        score += decodeEngineRunTowRes;
        String wrapEngineRunApronRes = VTSEngineRunAdapter.wrapEngineRunApron("??", units * 7L + 31L);
        notes = notes + ("/" + wrapEngineRunApronRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareEngineRunBagRes = VTSEngineRunCalc.ancillaryShareEngineRunBag((double) units * 1.81 + 29.5, (double) units * 3.74 + 23.4);
        score += (long) ancillaryShareEngineRunBagRes;
        long grantEngineRunWithinRes = VTSEngineRun.grantEngineRunWithin(units * 4L + 31L, units * 7L + 6L, units * 1L + 17L);
        score += grantEngineRunWithinRes;
        long nextRunEngineRunRadarRes = VTSEngineRunSchedule.nextRunEngineRunRadar(units * 5L + 27L);
        score += nextRunEngineRunRadarRes;
        boolean respondEngineRunApronAcceptsRes = VTSEngineRunHandler.respondEngineRunApronAccepts("unknown", units * 3L + 19L, units * 5L + 8L);
        if (respondEngineRunApronAcceptsRes) score += 8L;
        String rateEngineRunCabinTreeRes = VTSEngineRunPolicy.rateEngineRunCabinTree(1264L, 2590L, 551L);
        notes = notes + ("|" + rateEngineRunCabinTreeRes);
        long delayEngineRunRetryRes = VTSEngineRun.delayEngineRunRetry(2217L, 54L, 325L);
        score += delayEngineRunRetryRes;
        double deiceFluidLitresEngineRunLoungeRes = VTSEngineRunCalc.deiceFluidLitresEngineRunLounge((double) units * 2.95 + 11.9, (double) units * 2.59 + 19.9, (double) units * 2.82 + 16.3);
        score += (long) deiceFluidLitresEngineRunLoungeRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long priceEngineRunCrewWeightRes = VTSEngineRun.priceEngineRunCrewWeight(units * 3L + 30L);
        score += priceEngineRunCrewWeightRes;
        long spreadOfEngineRunPushbackRes = VTSEngineRunJob.spreadOfEngineRunPushback(new ArrayList<>(List.of(units * 6L + 12L, units * 6L + 1L, units * 6L + 4L, units * 6L + 4L, units * 1L + 14L)));
        score += spreadOfEngineRunPushbackRes;
        long quoteEngineRunStandRatioRes = VTSEngineRun.quoteEngineRunStandRatio(2793L);
        score += quoteEngineRunStandRatioRes;
        double loadFactorPctEngineRunRadarRes = VTSEngineRunCalc.loadFactorPctEngineRunRadar((double) units * 1.27 + 22.8, (double) units * 3.6 + 11.4);
        score += (long) loadFactorPctEngineRunRadarRes;
        boolean canProcessEngineRunRes = VTSEngineRun.canProcessEngineRun(units * 2L + 11L, units * 8L + 26L, units * 2L + 23L);
        if (canProcessEngineRunRes) score += 5L;
        long nextRunEngineRunRerouteRes = VTSEngineRunSchedule.nextRunEngineRunReroute(2148L);
        score += nextRunEngineRunRerouteRes;
        String validateEngineRunTailVerdictRes = VTSEngineRunValidator.validateEngineRunTailVerdict(18.1, 1023L);
        notes = notes + ("," + validateEngineRunTailVerdictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // EngineRun review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapEngineRunStandRes = VTSEngineRunAdapter.wrapEngineRunStand("PUSHBACK", units * 5L + 3L);
        notes = notes + ("/" + wrapEngineRunStandRes);
        double yieldPerMileEngineRunSlotRes = VTSEngineRunCalc.yieldPerMileEngineRunSlot((double) units * 1.73 + 13.1, (double) units * 0.7 + 26.6);
        score += (long) yieldPerMileEngineRunSlotRes;
        List<Long> chunkByLoadEngineRunCabinRes = VTSEngineRunJob.chunkByLoadEngineRunCabin(new ArrayList<>(List.of(units * 2L + 28L, units * 7L + 4L, units * 2L + 34L, units * 5L + 35L)), units * 3L + 30L);
        score += chunkByLoadEngineRunCabinRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewEngineRun(String caseId, long units) {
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
