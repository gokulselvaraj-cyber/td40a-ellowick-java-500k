package com.vantersea.crewcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoDutyRoster: runs every rule and layer of the entity in steps. */
public final class VTSCargoDutyRosterReview {
    private VTSCargoDutyRosterReview() {}

    // CargoDutyRoster review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoDutyRosterGateRes = VTSCargoDutyRosterSchedule.windowNowCargoDutyRosterGate(1772L, 1096L);
        notes = notes + ("/" + windowNowCargoDutyRosterGateRes);
        long priceCargoDutyRosterBlockFactorRes = VTSCargoDutyRoster.priceCargoDutyRosterBlockFactor(25L);
        score += priceCargoDutyRosterBlockFactorRes;
        long nextRunCargoDutyRosterManifestRes = VTSCargoDutyRosterSchedule.nextRunCargoDutyRosterManifest(units * 7L + 27L);
        score += nextRunCargoDutyRosterManifestRes;
        String trailCargoDutyRosterTowRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterTow(caseId + "-a", caseId + "-d", units * 1L + 9L, units * 1L + 16L);
        notes = notes + ("," + trailCargoDutyRosterTowRes);
        boolean inspectCargoDutyRosterBoardingRes = VTSCargoDutyRosterValidator.inspectCargoDutyRosterBoarding(106.4, 1525L);
        if (inspectCargoDutyRosterBoardingRes) score += 8L;
        String routeCargoDutyRosterRadarRes = VTSCargoDutyRosterPolicy.routeCargoDutyRosterRadar(2271L, 736L, 525L);
        notes = notes + ("," + routeCargoDutyRosterRadarRes);
        String wrapCargoDutyRosterGalleyRes = VTSCargoDutyRosterAdapter.wrapCargoDutyRosterGalley("DEICE", units * 2L + 6L);
        notes = notes + ("|" + wrapCargoDutyRosterGalleyRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCargoDutyRosterStandOkRes = VTSCargoDutyRosterValidator.screenCargoDutyRosterStandOk(700L, 36.4);
        if (screenCargoDutyRosterStandOkRes) score += 5L;
        String classifyCargoDutyRosterLoadRes = VTSCargoDutyRoster.classifyCargoDutyRosterLoad((double) units * 1.44 + 28.5, (double) units * 3.11 + 12.8, (double) units * 3.36 + 16.8);
        notes = notes + ("," + classifyCargoDutyRosterLoadRes);
        String wrapCargoDutyRosterPushbackRes = VTSCargoDutyRosterAdapter.wrapCargoDutyRosterPushback("TOW", units * 4L + 17L);
        notes = notes + ("," + wrapCargoDutyRosterPushbackRes);
        long longestStreakCargoDutyRosterRerouteRes = VTSCargoDutyRosterJob.longestStreakCargoDutyRosterReroute(new ArrayList<>(List.of(89L, 11L, 85L, 31L)), 1247L);
        score += longestStreakCargoDutyRosterRerouteRes;
        List<Long> tallyBandsCargoDutyRosterUpgradeRes = VTSCargoDutyRosterJob.tallyBandsCargoDutyRosterUpgrade(new ArrayList<>(List.of(units * 3L + 18L, units * 1L + 35L, units * 6L + 38L)));
        score += tallyBandsCargoDutyRosterUpgradeRes.size();
        String rateCargoDutyRosterWeatherLadderRes = VTSCargoDutyRosterPolicy.rateCargoDutyRosterWeatherLadder(1815L, 458L);
        notes = notes + ("|" + rateCargoDutyRosterWeatherLadderRes);
        String classifyCargoDutyRosterDispatchLadderRes = VTSCargoDutyRosterPolicy.classifyCargoDutyRosterDispatchLadder(208L, 521L);
        notes = notes + ("," + classifyCargoDutyRosterDispatchLadderRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCargoDutyRosterRadarRes = VTSCargoDutyRosterCalc.loadFactorPctCargoDutyRosterRadar((double) units * 2.81 + 21.6, (double) units * 0.85 + 24.7);
        score += (long) loadFactorPctCargoDutyRosterRadarRes;
        long batchCountCargoDutyRosterMealRes = VTSCargoDutyRosterJob.batchCountCargoDutyRosterMeal(new ArrayList<>(List.of(4L, 8L, 85L, 41L)), 1749L);
        score += batchCountCargoDutyRosterMealRes;
        double turnBufferMinCargoDutyRosterDispatchRes = VTSCargoDutyRosterCalc.turnBufferMinCargoDutyRosterDispatch((double) units * 3.53 + 4.2, (double) units * 2.41 + 9.2, (double) units * 3.46 + 19.4, (double) units * 1.38 + 23.0);
        score += (long) turnBufferMinCargoDutyRosterDispatchRes;
        double delayCompensationCargoDutyRosterKioskRes = VTSCargoDutyRosterCalc.delayCompensationCargoDutyRosterKiosk((double) units * 2.69 + 16.5, (double) units * 3.48 + 2.1, (double) units * 0.57 + 8.7, (double) units * 0.78 + 17.4, (double) units * 2.1 + 25.0);
        score += (long) delayCompensationCargoDutyRosterKioskRes;
        long checkDigitCargoDutyRosterRes = VTSCargoDutyRoster.checkDigitCargoDutyRoster(1632L);
        score += checkDigitCargoDutyRosterRes;
        long stepsPassedCargoDutyRosterRes = VTSCargoDutyRoster.stepsPassedCargoDutyRoster(units * 6L + 24L, new ArrayList<>(List.of(units * 1L + 14L, units * 7L + 27L, units * 1L + 14L, units * 9L + 15L, units * 6L + 4L)));
        score += stepsPassedCargoDutyRosterRes;
        long sampledSumCargoDutyRosterPaxRes = VTSCargoDutyRosterJob.sampledSumCargoDutyRosterPax(new ArrayList<>(List.of(units * 4L + 6L, units * 1L + 6L, units * 3L + 18L, units * 7L + 21L)));
        score += sampledSumCargoDutyRosterPaxRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long ladderCargoDutyRosterChargeRes = VTSCargoDutyRoster.ladderCargoDutyRosterCharge(units * 9L + 4L, units * 5L + 22L);
        score += ladderCargoDutyRosterChargeRes;
        String trailCargoDutyRosterCrewRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterCrew(caseId + "-a", caseId + "-d", units * 2L + 37L, units * 7L + 26L);
        notes = notes + ("/" + trailCargoDutyRosterCrewRes);
        long handleCargoDutyRosterHangarAmountRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterHangarAmount("unknown", 59L, 1108L);
        score += handleCargoDutyRosterHangarAmountRes;
        boolean isEligibleCargoDutyRosterRes = VTSCargoDutyRoster.isEligibleCargoDutyRoster(units * 1L + 27L, units * 7L + 1L, units * 3L + 19L);
        if (isEligibleCargoDutyRosterRes) score += 5L;
        boolean checkCargoDutyRosterTowRes = VTSCargoDutyRosterValidator.checkCargoDutyRosterTow(1267L, 45.8);
        if (checkCargoDutyRosterTowRes) score += 6L;
        String windowNowCargoDutyRosterBeltRes = VTSCargoDutyRosterSchedule.windowNowCargoDutyRosterBelt(units * 8L + 19L, units * 8L + 37L);
        notes = notes + ("/" + windowNowCargoDutyRosterBeltRes);
        String windowForCargoDutyRosterRes = VTSCargoDutyRoster.windowForCargoDutyRoster(145L, 4L);
        notes = notes + ("," + windowForCargoDutyRosterRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoDutyRosterBlockRes = VTSCargoDutyRosterSchedule.nextRunCargoDutyRosterBlock(1291L);
        score += nextRunCargoDutyRosterBlockRes;
        List<Long> tallyBandsCargoDutyRosterKioskRes = VTSCargoDutyRosterJob.tallyBandsCargoDutyRosterKiosk(new ArrayList<>(List.of(units * 8L + 37L, units * 1L + 17L, units * 1L + 16L)));
        score += tallyBandsCargoDutyRosterKioskRes.size();
        String wrapCargoDutyRosterSlottingRes = VTSCargoDutyRosterAdapter.wrapCargoDutyRosterSlotting("TAIL", units * 5L + 8L);
        notes = notes + ("|" + wrapCargoDutyRosterSlottingRes);
        String trailCargoDutyRosterDispatchRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterDispatch(caseId + "-d", caseId + "-c", units * 7L + 24L, units * 1L + 30L);
        notes = notes + (";" + trailCargoDutyRosterDispatchRes);
        String checkCargoDutyRosterTailNotesRes = VTSCargoDutyRosterValidator.checkCargoDutyRosterTailNotes((double) units * 1.6 + 26.1, units * 7L + 11L);
        notes = notes + ("," + checkCargoDutyRosterTailNotesRes);
        long ageCargoDutyRosterRes = VTSCargoDutyRoster.ageCargoDutyRoster(206L, 1786L);
        score += ageCargoDutyRosterRes;
        String decideCargoDutyRosterBlockScoreRes = VTSCargoDutyRosterPolicy.decideCargoDutyRosterBlockScore(units * 3L + 24L, units * 6L + 20L, units * 2L + 2L);
        notes = notes + ("," + decideCargoDutyRosterBlockScoreRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverCargoDutyRosterRes = VTSCargoDutyRoster.carryOverCargoDutyRoster(119L, 1714L, 1762L);
        score += carryOverCargoDutyRosterRes;
        boolean receiveCargoDutyRosterCargoAcceptsRes = VTSCargoDutyRosterHandler.receiveCargoDutyRosterCargoAccepts("amend", 885L, 1681L);
        if (receiveCargoDutyRosterCargoAcceptsRes) score += 5L;
        String wrapCargoDutyRosterBoardingRes = VTSCargoDutyRosterAdapter.wrapCargoDutyRosterBoarding("GALLEY", units * 7L + 15L);
        notes = notes + ("," + wrapCargoDutyRosterBoardingRes);
        long collapseRepeatsCargoDutyRosterCabinRes = VTSCargoDutyRosterJob.collapseRepeatsCargoDutyRosterCabin(new ArrayList<>(List.of(units * 6L + 8L, units * 4L + 29L, units * 6L + 8L)));
        score += collapseRepeatsCargoDutyRosterCabinRes;
        List<Long> rationCargoDutyRosterRes = VTSCargoDutyRoster.rationCargoDutyRoster(new ArrayList<>(List.of(65L, 62L, 10L, 7L)), 1587L);
        score += rationCargoDutyRosterRes.size();
        String trailCargoDutyRosterRes = VTSCargoDutyRoster.trailCargoDutyRoster("agent", "batch", 664L, 340L);
        notes = notes + ("/" + trailCargoDutyRosterRes);
        long handleCargoDutyRosterBlockWeightRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterBlockWeight("mileage", 351L, 537L);
        score += handleCargoDutyRosterBlockWeightRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoDutyRosterPushbackRes = VTSCargoDutyRosterAdapter.decodeCargoDutyRosterPushback("HOLD");
        score += decodeCargoDutyRosterPushbackRes;
        long penaltyCargoDutyRosterDelayRes = VTSCargoDutyRoster.penaltyCargoDutyRosterDelay(units * 3L + 18L, units * 3L + 12L);
        score += penaltyCargoDutyRosterDelayRes;
        String screenCargoDutyRosterDispatchVerdictRes = VTSCargoDutyRosterValidator.screenCargoDutyRosterDispatchVerdict(units * 5L + 9L, (double) units * 2.77 + 8.3);
        notes = notes + ("/" + screenCargoDutyRosterDispatchVerdictRes);
        long spreadOfCargoDutyRosterDispatchRes = VTSCargoDutyRosterJob.spreadOfCargoDutyRosterDispatch(new ArrayList<>(List.of(units * 3L + 13L, units * 8L + 35L, units * 3L + 20L, units * 7L + 7L, units * 6L + 33L)));
        score += spreadOfCargoDutyRosterDispatchRes;
        long approvalForCargoDutyRosterRes = VTSCargoDutyRoster.approvalForCargoDutyRoster(units * 5L + 27L, units * 4L + 14L);
        score += approvalForCargoDutyRosterRes;
        String snapshotCargoDutyRosterSlotRes = VTSCargoDutyRosterMapper.snapshotCargoDutyRosterSlot(units * 7L + 17L, (double) units * 1.29 + 20.4);
        notes = notes + ("|" + snapshotCargoDutyRosterSlotRes);
        double loadFactorPctCargoDutyRosterPalletRes = VTSCargoDutyRosterCalc.loadFactorPctCargoDutyRosterPallet((double) units * 2.73 + 29.3, (double) units * 2.1 + 15.5);
        score += (long) loadFactorPctCargoDutyRosterPalletRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoDutyRosterStandRes = VTSCargoDutyRosterCalc.takeoffMassKgCargoDutyRosterStand((double) units * 3.52 + 5.4, (double) units * 1.0 + 24.9, (double) units * 2.06 + 29.2, (double) units * 1.19 + 13.3);
        score += (long) takeoffMassKgCargoDutyRosterStandRes;
        long unmatchedCargoDutyRosterRes = VTSCargoDutyRoster.unmatchedCargoDutyRoster(new ArrayList<>(List.of(units * 7L + 24L, units * 2L + 30L, units * 1L + 18L, units * 6L + 13L, units * 5L + 3L)), new ArrayList<>(List.of(units * 2L + 36L, units * 4L + 19L, units * 1L + 12L, units * 5L + 30L)), units * 5L + 15L);
        score += unmatchedCargoDutyRosterRes;
        String encodeCargoDutyRosterPushbackRes = VTSCargoDutyRosterAdapter.encodeCargoDutyRosterPushback(1814L);
        notes = notes + ("/" + encodeCargoDutyRosterPushbackRes);
        String labelCargoDutyRosterPushbackRes = VTSCargoDutyRosterMapper.labelCargoDutyRosterPushback(units * 8L + 25L, (double) units * 0.66 + 28.6);
        notes = notes + ("|" + labelCargoDutyRosterPushbackRes);
        long decayedCargoDutyRosterBalanceRes = VTSCargoDutyRoster.decayedCargoDutyRosterBalance(617L, 110L);
        score += decayedCargoDutyRosterBalanceRes;
        String exportCargoDutyRosterStandRes = VTSCargoDutyRosterMapper.exportCargoDutyRosterStand(units * 5L + 36L, (double) units * 1.76 + 5.2);
        notes = notes + (";" + exportCargoDutyRosterStandRes);
        long nearestCargoDutyRosterPointRes = VTSCargoDutyRoster.nearestCargoDutyRosterPoint(units * 3L + 18L, new ArrayList<>(List.of(units * 3L + 31L, units * 4L + 13L, units * 7L + 5L, units * 1L + 12L, units * 3L + 16L)));
        score += nearestCargoDutyRosterPointRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCargoDutyRosterRes = VTSCargoDutyRoster.headroomCargoDutyRoster(units * 9L + 14L, units * 4L + 16L);
        score += headroomCargoDutyRosterRes;
        String snapshotCargoDutyRosterCargoRes = VTSCargoDutyRosterMapper.snapshotCargoDutyRosterCargo((double) units * 0.72 + 1.8, units * 5L + 35L);
        notes = notes + ("|" + snapshotCargoDutyRosterCargoRes);
        long reconcileCargoDutyRosterRes = VTSCargoDutyRoster.reconcileCargoDutyRoster(new ArrayList<>(List.of(units * 3L + 14L, units * 4L + 19L, units * 3L + 15L, units * 5L + 11L, units * 2L + 35L)), new ArrayList<>(List.of(units * 7L + 14L, units * 1L + 12L, units * 8L + 33L, units * 4L + 15L)), units * 9L + 7L);
        score += reconcileCargoDutyRosterRes;
        String decideCargoDutyRosterCabinMemberRes = VTSCargoDutyRosterPolicy.decideCargoDutyRosterCabinMember(1640L, 2284L, true);
        notes = notes + ("/" + decideCargoDutyRosterCabinMemberRes);
        long runningBalanceCargoDutyRosterUpliftRes = VTSCargoDutyRosterJob.runningBalanceCargoDutyRosterUplift(new ArrayList<>(List.of(43L, 40L, 27L)), 1232L);
        score += runningBalanceCargoDutyRosterUpliftRes;
        boolean reactCargoDutyRosterRampAcceptsRes = VTSCargoDutyRosterHandler.reactCargoDutyRosterRampAccepts("publish", 774L, 2722L);
        if (reactCargoDutyRosterRampAcceptsRes) score += 6L;
        String stampCargoDutyRosterRes = VTSCargoDutyRoster.stampCargoDutyRoster("desk", "ops", 2661L, 2034L);
        notes = notes + ("/" + stampCargoDutyRosterRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCargoDutyRosterUpgradeStrictRes = VTSCargoDutyRosterHandler.receiveCargoDutyRosterUpgradeStrict("amend", 1404L, 46L);
        notes = notes + ("/" + receiveCargoDutyRosterUpgradeStrictRes);
        boolean isDueCargoDutyRosterUpgradeRes = VTSCargoDutyRosterSchedule.isDueCargoDutyRosterUpgrade(units * 9L + 29L, units * 6L + 33L, units * 8L + 15L);
        if (isDueCargoDutyRosterUpgradeRes) score += 7L;
        long modularCargoDutyRosterKeyRes = VTSCargoDutyRoster.modularCargoDutyRosterKey(574L);
        score += modularCargoDutyRosterKeyRes;
        long nextOpenDayCargoDutyRosterFareRes = VTSCargoDutyRosterSchedule.nextOpenDayCargoDutyRosterFare(2331L, new ArrayList<>(List.of(34L, 17L, 13L)));
        score += nextOpenDayCargoDutyRosterFareRes;
        String routeCargoDutyRosterCouponScoreRes = VTSCargoDutyRosterPolicy.routeCargoDutyRosterCouponScore(units * 7L + 39L, units * 5L + 37L, units * 3L + 26L);
        notes = notes + ("/" + routeCargoDutyRosterCouponScoreRes);
        String vetCargoDutyRosterStandVerdictRes = VTSCargoDutyRosterValidator.vetCargoDutyRosterStandVerdict(70.1, 1517L);
        notes = notes + ("," + vetCargoDutyRosterStandVerdictRes);
        String exportCargoDutyRosterUpgradeRes = VTSCargoDutyRosterMapper.exportCargoDutyRosterUpgrade((double) units * 0.61 + 8.3, units * 9L + 37L);
        notes = notes + (";" + exportCargoDutyRosterUpgradeRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoDutyRosterCouponRes = VTSCargoDutyRosterMapper.snapshotCargoDutyRosterCoupon((double) units * 1.06 + 22.2, units * 4L + 17L);
        notes = notes + ("|" + snapshotCargoDutyRosterCouponRes);
        boolean handleCargoDutyRosterBagAcceptsRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterBagAccepts("freeze", 1118L, 639L);
        if (handleCargoDutyRosterBagAcceptsRes) score += 9L;
        boolean vetCargoDutyRosterFareOkRes = VTSCargoDutyRosterValidator.vetCargoDutyRosterFareOk((double) units * 1.59 + 29.7, units * 2L + 16L);
        if (vetCargoDutyRosterFareOkRes) score += 3L;
        double delayCompensationCargoDutyRosterRampRes = VTSCargoDutyRosterCalc.delayCompensationCargoDutyRosterRamp((double) units * 2.46 + 4.6, (double) units * 2.12 + 2.8, (double) units * 2.59 + 27.6, (double) units * 3.07 + 30.0, (double) units * 3.03 + 4.3);
        score += (long) delayCompensationCargoDutyRosterRampRes;
        String gradeCargoDutyRosterHangarRes = VTSCargoDutyRosterPolicy.gradeCargoDutyRosterHangar(units * 4L + 36L, units * 4L + 21L, units * 9L + 10L);
        notes = notes + (";" + gradeCargoDutyRosterHangarRes);
        long splitCargoDutyRosterCreditRes = VTSCargoDutyRoster.splitCargoDutyRosterCredit(units * 6L + 18L, units * 4L + 9L, units * 7L + 40L);
        score += splitCargoDutyRosterCreditRes;
        long vetCargoDutyRosterCrewErrorsRes = VTSCargoDutyRosterValidator.vetCargoDutyRosterCrewErrors(units * 4L + 40L, (double) units * 2.1 + 19.4);
        score += vetCargoDutyRosterCrewErrorsRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageCargoDutyRosterRes = VTSCargoDutyRoster.cappedAverageCargoDutyRoster(new ArrayList<>(List.of(7L, 81L, 67L, 6L)), new ArrayList<>(List.of(53L, 7L, 23L)));
        score += cappedAverageCargoDutyRosterRes;
        String summaryCargoDutyRosterFareRes = VTSCargoDutyRosterMapper.summaryCargoDutyRosterFare(units * 2L + 33L, (double) units * 3.14 + 8.0);
        notes = notes + ("/" + summaryCargoDutyRosterFareRes);
        long nextOpenDayCargoDutyRosterCargoRes = VTSCargoDutyRosterSchedule.nextOpenDayCargoDutyRosterCargo(2959L, new ArrayList<>(List.of(4L, 54L, 9L, 21L)));
        score += nextOpenDayCargoDutyRosterCargoRes;
        long bandIndexCargoDutyRosterRes = VTSCargoDutyRoster.bandIndexCargoDutyRoster(2172L, new ArrayList<>(List.of(2L, 35L, 2L, 85L, 25L)));
        score += bandIndexCargoDutyRosterRes;
        List<Long> tallyBandsCargoDutyRosterCouponRes = VTSCargoDutyRosterJob.tallyBandsCargoDutyRosterCoupon(new ArrayList<>(List.of(units * 5L + 19L, units * 7L + 23L, units * 7L + 5L)));
        score += tallyBandsCargoDutyRosterCouponRes.size();
        long inspectCargoDutyRosterLoadMaskRes = VTSCargoDutyRosterValidator.inspectCargoDutyRosterLoadMask(2635L, 27L);
        score += inspectCargoDutyRosterLoadMaskRes;
        String viewCargoDutyRosterCouponRes = VTSCargoDutyRosterMapper.viewCargoDutyRosterCoupon(units * 1L + 1L, (double) units * 3.45 + 6.9);
        notes = notes + ("," + viewCargoDutyRosterCouponRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoDutyRosterRerouteMemberRes = VTSCargoDutyRosterPolicy.routeCargoDutyRosterRerouteMember(units * 3L + 12L, units * 3L + 11L, (units % 2L) == 0L);
        notes = notes + ("/" + routeCargoDutyRosterRerouteMemberRes);
        double tripFuelKgCargoDutyRosterFuelRes = VTSCargoDutyRosterCalc.tripFuelKgCargoDutyRosterFuel((double) units * 2.71 + 16.0, (double) units * 2.29 + 7.4, (double) units * 3.68 + 18.6, (double) units * 2.08 + 20.9);
        score += (long) tripFuelKgCargoDutyRosterFuelRes;
        String gaugeCargoDutyRosterFillRes = VTSCargoDutyRoster.gaugeCargoDutyRosterFill(units * 9L + 16L, units * 3L + 36L);
        notes = notes + ("," + gaugeCargoDutyRosterFillRes);
        double turnBufferMinCargoDutyRosterKioskRes = VTSCargoDutyRosterCalc.turnBufferMinCargoDutyRosterKiosk((double) units * 2.31 + 24.6, (double) units * 3.64 + 16.1, (double) units * 0.66 + 17.0, (double) units * 0.68 + 9.2);
        score += (long) turnBufferMinCargoDutyRosterKioskRes;
        String hysteresisCargoDutyRosterRes = VTSCargoDutyRoster.hysteresisCargoDutyRoster(1730L, "ops");
        notes = notes + ("|" + hysteresisCargoDutyRosterRes);
        long excessCargoDutyRosterCouponRes = VTSCargoDutyRosterJob.excessCargoDutyRosterCoupon(new ArrayList<>(List.of(units * 7L + 39L, units * 6L + 36L, units * 8L + 18L)), units * 8L + 12L);
        score += excessCargoDutyRosterCouponRes;
        long spreadOfCargoDutyRosterSlotRes = VTSCargoDutyRosterJob.spreadOfCargoDutyRosterSlot(new ArrayList<>(List.of(1L, 31L, 51L, 71L, 52L)));
        score += spreadOfCargoDutyRosterSlotRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCargoDutyRosterGalleyRes = VTSCargoDutyRosterValidator.checkCargoDutyRosterGalley(777L, 15.7);
        if (checkCargoDutyRosterGalleyRes) score += 6L;
        boolean handleCargoDutyRosterTowAcceptsRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterTowAccepts("apron", units * 5L + 2L, units * 7L + 29L);
        if (handleCargoDutyRosterTowAcceptsRes) score += 6L;
        String judgeCargoDutyRosterDispatchTreeRes = VTSCargoDutyRosterPolicy.judgeCargoDutyRosterDispatchTree(units * 9L + 10L, units * 6L + 29L, units * 4L + 36L);
        notes = notes + ("/" + judgeCargoDutyRosterDispatchTreeRes);
        List<Long> allocateCargoDutyRosterRes = VTSCargoDutyRoster.allocateCargoDutyRoster(2128L, new ArrayList<>(List.of(23L, 63L, 84L)));
        score += allocateCargoDutyRosterRes.size();
        double reserveFuelKgCargoDutyRosterUpliftRes = VTSCargoDutyRosterCalc.reserveFuelKgCargoDutyRosterUplift((double) units * 1.93 + 3.7, (double) units * 0.68 + 11.6, (double) units * 0.68 + 29.7);
        score += (long) reserveFuelKgCargoDutyRosterUpliftRes;
        double takeoffMassKgCargoDutyRosterBoardingRes = VTSCargoDutyRosterCalc.takeoffMassKgCargoDutyRosterBoarding((double) units * 1.37 + 16.7, (double) units * 1.84 + 2.7, (double) units * 0.78 + 3.9, (double) units * 3.08 + 2.6);
        score += (long) takeoffMassKgCargoDutyRosterBoardingRes;
        double loadFactorPctCargoDutyRosterCouponRes = VTSCargoDutyRosterCalc.loadFactorPctCargoDutyRosterCoupon((double) units * 1.96 + 25.6, (double) units * 2.24 + 5.0);
        score += (long) loadFactorPctCargoDutyRosterCouponRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCargoDutyRosterRadarOkRes = VTSCargoDutyRosterValidator.screenCargoDutyRosterRadarOk(units * 6L + 2L, (double) units * 2.81 + 16.8);
        if (screenCargoDutyRosterRadarOkRes) score += 7L;
        String summaryCargoDutyRosterCrewRes = VTSCargoDutyRosterMapper.summaryCargoDutyRosterCrew((double) units * 3.39 + 14.8, units * 4L + 10L);
        notes = notes + ("/" + summaryCargoDutyRosterCrewRes);
        long absorbCargoDutyRosterHoldWeightRes = VTSCargoDutyRosterHandler.absorbCargoDutyRosterHoldWeight("radar", 2910L, 1638L);
        score += absorbCargoDutyRosterHoldWeightRes;
        String auditCargoDutyRosterRadarRes = VTSCargoDutyRosterAuditHook.auditCargoDutyRosterRadar(caseId + "-b", caseId + "-a", units * 2L + 40L, units * 9L + 26L);
        notes = notes + ("/" + auditCargoDutyRosterRadarRes);
        long sampledSumCargoDutyRosterWeatherRes = VTSCargoDutyRosterJob.sampledSumCargoDutyRosterWeather(new ArrayList<>(List.of(units * 2L + 8L, units * 5L + 20L, units * 3L + 36L)));
        score += sampledSumCargoDutyRosterWeatherRes;
        long longestStreakCargoDutyRosterGalleyRes = VTSCargoDutyRosterJob.longestStreakCargoDutyRosterGalley(new ArrayList<>(List.of(79L, 43L, 88L, 72L)), 2149L);
        score += longestStreakCargoDutyRosterGalleyRes;
        String checkCargoDutyRosterMealVerdictRes = VTSCargoDutyRosterValidator.checkCargoDutyRosterMealVerdict((double) units * 0.68 + 9.1, units * 2L + 33L);
        notes = notes + ("/" + checkCargoDutyRosterMealVerdictRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCargoDutyRosterPalletMaskRes = VTSCargoDutyRosterValidator.checkCargoDutyRosterPalletMask((double) units * 3.62 + 6.4, units * 2L + 20L);
        score += checkCargoDutyRosterPalletMaskRes;
        long parityCargoDutyRosterRes = VTSCargoDutyRoster.parityCargoDutyRoster(units * 7L + 1L);
        score += parityCargoDutyRosterRes;
        String trailCargoDutyRosterApronRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterApron("desk", "agent", 618L, 1081L);
        notes = notes + ("," + trailCargoDutyRosterApronRes);
        String rateCargoDutyRosterWeatherTreeRes = VTSCargoDutyRosterPolicy.rateCargoDutyRosterWeatherTree(units * 9L + 32L, units * 9L + 28L, units * 5L + 7L);
        notes = notes + ("|" + rateCargoDutyRosterWeatherTreeRes);
        long collapseRepeatsCargoDutyRosterUpliftRes = VTSCargoDutyRosterJob.collapseRepeatsCargoDutyRosterUplift(new ArrayList<>(List.of(66L, 35L, 36L)));
        score += collapseRepeatsCargoDutyRosterUpliftRes;
        long respondCargoDutyRosterPaxWeightRes = VTSCargoDutyRosterHandler.respondCargoDutyRosterPaxWeight("unknown", 1695L, 2296L);
        score += respondCargoDutyRosterPaxWeightRes;
        double takeoffMassKgCargoDutyRosterCrewRes = VTSCargoDutyRosterCalc.takeoffMassKgCargoDutyRosterCrew((double) units * 2.14 + 11.7, (double) units * 3.36 + 10.3, (double) units * 2.05 + 5.9, (double) units * 1.09 + 18.6);
        score += (long) takeoffMassKgCargoDutyRosterCrewRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoDutyRosterStandBoardingRes = VTSCargoDutyRosterJob.batchCountCargoDutyRosterStandBoarding(new ArrayList<>(List.of(85L, 71L, 18L, 52L, 46L)), 1447L);
        score += batchCountCargoDutyRosterStandBoardingRes;
        long interpolateCargoDutyRosterRes = VTSCargoDutyRoster.interpolateCargoDutyRoster(1594L);
        score += interpolateCargoDutyRosterRes;
        boolean screenCargoDutyRosterSlottingOkRes = VTSCargoDutyRosterValidator.screenCargoDutyRosterSlottingOk(50.8, 2139L);
        if (screenCargoDutyRosterSlottingOkRes) score += 7L;
        long windowCargoDutyRosterMeanRes = VTSCargoDutyRoster.windowCargoDutyRosterMean(new ArrayList<>(List.of(units * 9L + 1L, units * 8L + 12L, units * 2L + 13L)), units * 4L + 19L);
        score += windowCargoDutyRosterMeanRes;
        String decideCargoDutyRosterStandLadderRes = VTSCargoDutyRosterPolicy.decideCargoDutyRosterStandLadder(units * 5L + 7L, units * 9L + 12L);
        notes = notes + ("/" + decideCargoDutyRosterStandLadderRes);
        String gradeCargoDutyRosterLoungeRes = VTSCargoDutyRosterPolicy.gradeCargoDutyRosterLounge(units * 7L + 36L, units * 7L + 15L, units * 4L + 20L);
        notes = notes + (";" + gradeCargoDutyRosterLoungeRes);
        double yieldPerMileCargoDutyRosterCrewRes = VTSCargoDutyRosterCalc.yieldPerMileCargoDutyRosterCrew((double) units * 3.78 + 17.2, (double) units * 2.44 + 6.5);
        score += (long) yieldPerMileCargoDutyRosterCrewRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoDutyRosterBagRes = VTSCargoDutyRosterSchedule.windowNowCargoDutyRosterBag(1626L, 1320L);
        notes = notes + ("/" + windowNowCargoDutyRosterBagRes);
        long longestStreakCargoDutyRosterGateRes = VTSCargoDutyRosterJob.longestStreakCargoDutyRosterGate(new ArrayList<>(List.of(units * 3L + 39L, units * 6L + 5L, units * 9L + 7L, units * 1L + 11L, units * 8L + 24L)), units * 7L + 3L);
        score += longestStreakCargoDutyRosterGateRes;
        String auditCargoDutyRosterDeiceRes = VTSCargoDutyRosterAuditHook.auditCargoDutyRosterDeice("desk", "ops", 1193L, 2145L);
        notes = notes + ("|" + auditCargoDutyRosterDeiceRes);
        String decideCargoDutyRosterDeiceRes = VTSCargoDutyRosterPolicy.decideCargoDutyRosterDeice(units * 7L + 21L, units * 9L + 33L, units * 5L + 35L);
        notes = notes + ("/" + decideCargoDutyRosterDeiceRes);
        boolean isDueCargoDutyRosterFuelRes = VTSCargoDutyRosterSchedule.isDueCargoDutyRosterFuel(1707L, 2818L, 1233L);
        if (isDueCargoDutyRosterFuelRes) score += 6L;
        long collapseRepeatsCargoDutyRosterTowRes = VTSCargoDutyRosterJob.collapseRepeatsCargoDutyRosterTow(new ArrayList<>(List.of(units * 8L + 37L, units * 7L + 36L, units * 2L + 15L, units * 3L + 28L)));
        score += collapseRepeatsCargoDutyRosterTowRes;
        String encodeCargoDutyRosterManifestRes = VTSCargoDutyRosterAdapter.encodeCargoDutyRosterManifest(units * 9L + 22L);
        notes = notes + (";" + encodeCargoDutyRosterManifestRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoDutyRosterMealRes = VTSCargoDutyRosterAdapter.wrapCargoDutyRosterMeal("??", units * 4L + 36L);
        notes = notes + ("," + wrapCargoDutyRosterMealRes);
        long routeApprovalCargoDutyRosterRes = VTSCargoDutyRoster.routeApprovalCargoDutyRoster(units * 6L + 1L, units * 6L + 31L);
        score += routeApprovalCargoDutyRosterRes;
        String encodeCargoDutyRosterCabinRes = VTSCargoDutyRosterAdapter.encodeCargoDutyRosterCabin(units * 7L + 14L);
        notes = notes + ("/" + encodeCargoDutyRosterCabinRes);
        long reactCargoDutyRosterManifestAmountRes = VTSCargoDutyRosterHandler.reactCargoDutyRosterManifestAmount("boarding", units * 5L + 4L, units * 2L + 10L);
        score += reactCargoDutyRosterManifestAmountRes;
        long apportionCargoDutyRosterRes = VTSCargoDutyRoster.apportionCargoDutyRoster(553L, 194L, 716L);
        score += apportionCargoDutyRosterRes;
        long vetCargoDutyRosterTowErrorsRes = VTSCargoDutyRosterValidator.vetCargoDutyRosterTowErrors(units * 3L + 11L, (double) units * 2.23 + 10.8);
        score += vetCargoDutyRosterTowErrorsRes;
        String trailCargoDutyRosterSectorRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterSector("desk", "agent", 1860L, 2991L);
        notes = notes + ("|" + trailCargoDutyRosterSectorRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoDutyRosterRerouteMemberRes = VTSCargoDutyRosterPolicy.decideCargoDutyRosterRerouteMember(2483L, 1822L, false);
        notes = notes + (";" + decideCargoDutyRosterRerouteMemberRes);
        long handleCargoDutyRosterManifestAmountRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterManifestAmount("amend", units * 1L + 3L, units * 5L + 3L);
        score += handleCargoDutyRosterManifestAmountRes;
        String digestCargoDutyRosterTaxiRes = VTSCargoDutyRosterMapper.digestCargoDutyRosterTaxi(units * 2L + 32L, (double) units * 3.83 + 11.0);
        notes = notes + ("," + digestCargoDutyRosterTaxiRes);
        long sampledSumCargoDutyRosterDeiceRes = VTSCargoDutyRosterJob.sampledSumCargoDutyRosterDeice(new ArrayList<>(List.of(units * 5L + 34L, units * 1L + 9L, units * 4L + 17L, units * 1L + 23L, units * 1L + 5L)));
        score += sampledSumCargoDutyRosterDeiceRes;
        String encodeCargoDutyRosterWeatherRes = VTSCargoDutyRosterAdapter.encodeCargoDutyRosterWeather(units * 6L + 17L);
        notes = notes + ("/" + encodeCargoDutyRosterWeatherRes);
        String negotiateCargoDutyRosterRadarRes = VTSCargoDutyRosterAdapter.negotiateCargoDutyRosterRadar(1621L, "BLOCK");
        notes = notes + ("," + negotiateCargoDutyRosterRadarRes);
        double yieldPerMileCargoDutyRosterCrewMileageRes = VTSCargoDutyRosterCalc.yieldPerMileCargoDutyRosterCrewMileage((double) units * 1.86 + 25.0, (double) units * 1.91 + 25.5);
        score += (long) yieldPerMileCargoDutyRosterCrewMileageRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingCargoDutyRosterRes = VTSCargoDutyRoster.pointsLoadingCargoDutyRoster(units * 3L + 28L, units * 6L + 38L);
        score += pointsLoadingCargoDutyRosterRes;
        long decodeCargoDutyRosterHangarRes = VTSCargoDutyRosterAdapter.decodeCargoDutyRosterHangar("PALLET");
        score += decodeCargoDutyRosterHangarRes;
        double ancillaryShareCargoDutyRosterApronRes = VTSCargoDutyRosterCalc.ancillaryShareCargoDutyRosterApron((double) units * 1.17 + 27.4, (double) units * 2.31 + 22.5);
        score += (long) ancillaryShareCargoDutyRosterApronRes;
        long batchCountCargoDutyRosterStandRes = VTSCargoDutyRosterJob.batchCountCargoDutyRosterStand(new ArrayList<>(List.of(21L, 30L, 55L, 72L, 60L)), 259L);
        score += batchCountCargoDutyRosterStandRes;
        long discountCargoDutyRosterRes = VTSCargoDutyRoster.discountCargoDutyRoster(units * 8L + 19L, units * 6L + 2L, (units % 2L) == 0L);
        score += discountCargoDutyRosterRes;
        double takeoffMassKgCargoDutyRosterTurnRes = VTSCargoDutyRosterCalc.takeoffMassKgCargoDutyRosterTurn((double) units * 2.16 + 4.7, (double) units * 2.91 + 8.2, (double) units * 1.54 + 24.8, (double) units * 1.35 + 4.9);
        score += (long) takeoffMassKgCargoDutyRosterTurnRes;
        long handleCargoDutyRosterLoadAmountRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterLoadAmount("unknown", units * 6L + 14L, units * 3L + 24L);
        score += handleCargoDutyRosterLoadAmountRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCargoDutyRosterLinesRes = VTSCargoDutyRoster.apportionCargoDutyRosterLines(34L, new ArrayList<>(List.of(37L, 36L, 18L)));
        score += apportionCargoDutyRosterLinesRes.size();
        String slotForCargoDutyRosterRes = VTSCargoDutyRoster.slotForCargoDutyRoster(477L, 2L);
        notes = notes + (";" + slotForCargoDutyRosterRes);
        long nextRunCargoDutyRosterDeiceRes = VTSCargoDutyRosterSchedule.nextRunCargoDutyRosterDeice(1839L);
        score += nextRunCargoDutyRosterDeiceRes;
        double deiceFluidLitresCargoDutyRosterCabinRes = VTSCargoDutyRosterCalc.deiceFluidLitresCargoDutyRosterCabin((double) units * 3.56 + 21.6, (double) units * 1.67 + 7.3, (double) units * 3.67 + 13.9);
        score += (long) deiceFluidLitresCargoDutyRosterCabinRes;
        String windowNowCargoDutyRosterStandRes = VTSCargoDutyRosterSchedule.windowNowCargoDutyRosterStand(2015L, 2518L);
        notes = notes + ("," + windowNowCargoDutyRosterStandRes);
        long envelopeSumCargoDutyRosterCrewRes = VTSCargoDutyRosterAdapter.envelopeSumCargoDutyRosterCrew(new ArrayList<>(List.of(units * 8L + 36L, units * 9L + 25L, units * 2L + 27L, units * 1L + 21L, units * 8L + 2L)));
        score += envelopeSumCargoDutyRosterCrewRes;
        long vetCargoDutyRosterCargoErrorsRes = VTSCargoDutyRosterValidator.vetCargoDutyRosterCargoErrors(1357L, 84.4);
        score += vetCargoDutyRosterCargoErrorsRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoDutyRosterLoadScoreRes = VTSCargoDutyRosterPolicy.classifyCargoDutyRosterLoadScore(units * 5L + 31L, units * 2L + 24L, units * 9L + 24L);
        notes = notes + ("|" + classifyCargoDutyRosterLoadScoreRes);
        String trailCargoDutyRosterHoldRes = VTSCargoDutyRosterAuditHook.trailCargoDutyRosterHold(caseId + "-d", caseId + "-a", units * 6L + 21L, units * 4L + 11L);
        notes = notes + ("," + trailCargoDutyRosterHoldRes);
        long batchCountCargoDutyRosterTowRes = VTSCargoDutyRosterJob.batchCountCargoDutyRosterTow(new ArrayList<>(List.of(51L, 76L, 51L, 47L, 18L)), 976L);
        score += batchCountCargoDutyRosterTowRes;
        long accrueLateCargoDutyRosterRes = VTSCargoDutyRoster.accrueLateCargoDutyRoster(units * 7L + 9L, units * 3L + 7L);
        score += accrueLateCargoDutyRosterRes;
        long handleCargoDutyRosterLoungeAmountRes = VTSCargoDutyRosterHandler.handleCargoDutyRosterLoungeAmount("freeze", 1781L, 70L);
        score += handleCargoDutyRosterLoungeAmountRes;
        long reactCargoDutyRosterDispatchAmountRes = VTSCargoDutyRosterHandler.reactCargoDutyRosterDispatchAmount("unknown", 97L, 1927L);
        score += reactCargoDutyRosterDispatchAmountRes;
        long collapseRepeatsCargoDutyRosterCouponRes = VTSCargoDutyRosterJob.collapseRepeatsCargoDutyRosterCoupon(new ArrayList<>(List.of(units * 3L + 37L, units * 8L + 18L, units * 7L + 17L, units * 2L + 27L, units * 5L + 22L)));
        score += collapseRepeatsCargoDutyRosterCouponRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCargoDutyRosterRes = VTSCargoDutyRoster.escalateCargoDutyRoster(units * 3L + 21L, units * 8L + 26L);
        score += escalateCargoDutyRosterRes;
        String summaryCargoDutyRosterRampRes = VTSCargoDutyRosterMapper.summaryCargoDutyRosterRamp((double) units * 3.38 + 26.1, units * 9L + 35L);
        notes = notes + ("/" + summaryCargoDutyRosterRampRes);
        String snapshotCargoDutyRosterConnectRes = VTSCargoDutyRosterMapper.snapshotCargoDutyRosterConnect(units * 2L + 23L, (double) units * 2.18 + 10.3);
        notes = notes + ("/" + snapshotCargoDutyRosterConnectRes);
        String classifyCargoDutyRosterGateRes = VTSCargoDutyRosterPolicy.classifyCargoDutyRosterGate(190L, 122L, 1233L);
        notes = notes + (";" + classifyCargoDutyRosterGateRes);
        long tallyCargoDutyRosterMileageWeightRes = VTSCargoDutyRoster.tallyCargoDutyRosterMileageWeight(units * 6L + 33L);
        score += tallyCargoDutyRosterMileageWeightRes;
        boolean isDuplicateCargoDutyRosterRes = VTSCargoDutyRoster.isDuplicateCargoDutyRoster(new ArrayList<>(List.of(67L, 10L, 25L, 36L, 42L)), 879L, 956L);
        if (isDuplicateCargoDutyRosterRes) score += 1L;
        long collapseRepeatsCargoDutyRosterMileageRes = VTSCargoDutyRosterJob.collapseRepeatsCargoDutyRosterMileage(new ArrayList<>(List.of(units * 9L + 10L, units * 7L + 33L, units * 7L + 14L, units * 9L + 9L)));
        score += collapseRepeatsCargoDutyRosterMileageRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoDutyRoster review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoDutyRosterUpgradeRes = VTSCargoDutyRosterAdapter.negotiateCargoDutyRosterUpgrade(1633L, "LOAD");
        notes = notes + ("|" + negotiateCargoDutyRosterUpgradeRes);
        long nextRunCargoDutyRosterKioskRes = VTSCargoDutyRosterSchedule.nextRunCargoDutyRosterKiosk(404L);
        score += nextRunCargoDutyRosterKioskRes;
        String validateCargoDutyRosterBoardingVerdictRes = VTSCargoDutyRosterValidator.validateCargoDutyRosterBoardingVerdict(110.9, 922L);
        notes = notes + ("," + validateCargoDutyRosterBoardingVerdictRes);
        String judgeCargoDutyRosterCouponScoreRes = VTSCargoDutyRosterPolicy.judgeCargoDutyRosterCouponScore(1773L, 2294L, 2236L);
        notes = notes + (";" + judgeCargoDutyRosterCouponScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoDutyRoster(String caseId, long units) {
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
