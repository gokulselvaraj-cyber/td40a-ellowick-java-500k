package com.vantersea.crew;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one DutyRoster: runs every rule and layer of the entity in steps. */
public final class VTSDutyRosterReview {
    private VTSDutyRosterReview() {}

    // DutyRoster review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendDutyRosterOutlookRes = VTSDutyRoster.trendDutyRosterOutlook(new ArrayList<>(List.of(38L, 89L, 84L, 51L, 39L)), 2599L);
        score += trendDutyRosterOutlookRes;
        String stampDutyRosterRes = VTSDutyRoster.stampDutyRoster(caseId + "-d", caseId + "-d", units * 6L + 34L, units * 8L + 6L);
        notes = notes + ("|" + stampDutyRosterRes);
        String auditDutyRosterRes = VTSDutyRoster.auditDutyRoster("ops", "desk", 641L, 2063L);
        notes = notes + ("/" + auditDutyRosterRes);
        String exportDutyRosterUpgradeRes = VTSDutyRosterMapper.exportDutyRosterUpgrade(units * 6L + 33L, (double) units * 3.04 + 11.0);
        notes = notes + (";" + exportDutyRosterUpgradeRes);
        long envelopeSumDutyRosterTaxiRes = VTSDutyRosterAdapter.envelopeSumDutyRosterTaxi(new ArrayList<>(List.of(units * 7L + 31L, units * 5L + 22L, units * 1L + 7L)));
        score += envelopeSumDutyRosterTaxiRes;
        String wrapDutyRosterTailRes = VTSDutyRosterAdapter.wrapDutyRosterTail("CARGO", 1220L);
        notes = notes + ("," + wrapDutyRosterTailRes);
        long nextRunDutyRosterManifestRes = VTSDutyRosterSchedule.nextRunDutyRosterManifest(2540L);
        score += nextRunDutyRosterManifestRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointDutyRosterConnectRes = VTSDutyRosterAuditHook.checkpointDutyRosterConnect("desk", 852L);
        notes = notes + ("," + checkpointDutyRosterConnectRes);
        String windowNowDutyRosterDispatchRes = VTSDutyRosterSchedule.windowNowDutyRosterDispatch(2009L, 935L);
        notes = notes + ("|" + windowNowDutyRosterDispatchRes);
        double takeoffMassKgDutyRosterUpliftRes = VTSDutyRosterCalc.takeoffMassKgDutyRosterUplift((double) units * 3.76 + 29.8, (double) units * 2.2 + 23.7, (double) units * 2.61 + 18.1, (double) units * 0.84 + 23.9);
        score += (long) takeoffMassKgDutyRosterUpliftRes;
        String routeDutyRosterSectorScoreRes = VTSDutyRosterPolicy.routeDutyRosterSectorScore(953L, 468L, 652L);
        notes = notes + (";" + routeDutyRosterSectorScoreRes);
        long dominantDutyRosterLineRes = VTSDutyRoster.dominantDutyRosterLine(new ArrayList<>(List.of(units * 8L + 28L, units * 9L + 1L, units * 7L + 35L, units * 4L + 30L, units * 7L + 9L)), new ArrayList<>(List.of(units * 5L + 9L, units * 9L + 26L, units * 3L + 19L, units * 1L + 38L, units * 5L + 37L)));
        score += dominantDutyRosterLineRes;
        double deiceFluidLitresDutyRosterSlottingRes = VTSDutyRosterCalc.deiceFluidLitresDutyRosterSlotting((double) units * 2.29 + 10.8, (double) units * 3.1 + 14.6, (double) units * 3.1 + 20.8);
        score += (long) deiceFluidLitresDutyRosterSlottingRes;
        long absorbDutyRosterMileageAmountRes = VTSDutyRosterHandler.absorbDutyRosterMileageAmount("lounge", units * 9L + 14L, units * 6L + 18L);
        score += absorbDutyRosterMileageAmountRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingDutyRosterRes = VTSDutyRoster.pointsLoadingDutyRoster(135L, 950L);
        score += pointsLoadingDutyRosterRes;
        List<Long> allocateDutyRosterRes = VTSDutyRoster.allocateDutyRoster(571L, new ArrayList<>(List.of(80L, 10L, 78L, 28L, 53L)));
        score += allocateDutyRosterRes.size();
        long nextRunDutyRosterKioskRes = VTSDutyRosterSchedule.nextRunDutyRosterKiosk(795L);
        score += nextRunDutyRosterKioskRes;
        long nextRunDutyRosterTurnRes = VTSDutyRosterSchedule.nextRunDutyRosterTurn(2468L);
        score += nextRunDutyRosterTurnRes;
        boolean canProcessDutyRosterRes = VTSDutyRoster.canProcessDutyRoster(units * 1L + 4L, units * 6L + 11L, units * 7L + 38L);
        if (canProcessDutyRosterRes) score += 2L;
        long sampledSumDutyRosterTowRes = VTSDutyRosterJob.sampledSumDutyRosterTow(new ArrayList<>(List.of(56L, 53L, 68L)));
        score += sampledSumDutyRosterTowRes;
        boolean flagRepeatDutyRosterRes = VTSDutyRoster.flagRepeatDutyRoster(new ArrayList<>(List.of(18L, 44L, 68L)), 2246L, 284L);
        if (flagRepeatDutyRosterRes) score += 9L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumDutyRosterHangarRes = VTSDutyRosterAdapter.envelopeSumDutyRosterHangar(new ArrayList<>(List.of(units * 4L + 25L, units * 4L + 12L, units * 5L + 1L)));
        score += envelopeSumDutyRosterHangarRes;
        boolean enforceDutyRosterLimitRes = VTSDutyRoster.enforceDutyRosterLimit(114.8, 82.1, 98.2);
        if (enforceDutyRosterLimitRes) score += 3L;
        double reserveFuelKgDutyRosterTurnRes = VTSDutyRosterCalc.reserveFuelKgDutyRosterTurn((double) units * 2.6 + 27.8, (double) units * 1.32 + 13.7, (double) units * 1.4 + 15.2);
        score += (long) reserveFuelKgDutyRosterTurnRes;
        double yieldPerMileDutyRosterCabinRes = VTSDutyRosterCalc.yieldPerMileDutyRosterCabin((double) units * 3.81 + 14.1, (double) units * 1.5 + 9.4);
        score += (long) yieldPerMileDutyRosterCabinRes;
        long cappedAverageDutyRosterRes = VTSDutyRoster.cappedAverageDutyRoster(new ArrayList<>(List.of(64L, 29L, 38L)), new ArrayList<>(List.of(6L, 72L, 16L, 80L)));
        score += cappedAverageDutyRosterRes;
        List<Long> spreadDutyRosterRes = VTSDutyRoster.spreadDutyRoster(536L, new ArrayList<>(List.of(45L, 20L, 69L, 58L)));
        score += spreadDutyRosterRes.size();
        boolean isDueDutyRosterLoadRes = VTSDutyRosterSchedule.isDueDutyRosterLoad(2944L, 2476L, 1105L);
        if (isDueDutyRosterLoadRes) score += 4L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long roundedPriceDutyRosterRes = VTSDutyRoster.roundedPriceDutyRoster(459L, 2911L, false);
        score += roundedPriceDutyRosterRes;
        long ageDutyRosterRes = VTSDutyRoster.ageDutyRoster(532L, 2484L);
        score += ageDutyRosterRes;
        String judgeDutyRosterFareScoreRes = VTSDutyRosterPolicy.judgeDutyRosterFareScore(215L, 2837L, 1027L);
        notes = notes + ("|" + judgeDutyRosterFareScoreRes);
        String rateDutyRosterRadarLadderRes = VTSDutyRosterPolicy.rateDutyRosterRadarLadder(units * 8L + 11L, units * 2L + 5L);
        notes = notes + ("|" + rateDutyRosterRadarLadderRes);
        String labelDutyRosterRampRes = VTSDutyRosterMapper.labelDutyRosterRamp((double) units * 3.29 + 26.0, units * 7L + 7L);
        notes = notes + (";" + labelDutyRosterRampRes);
        long validateDutyRosterTaxiMaskRes = VTSDutyRosterValidator.validateDutyRosterTaxiMask(2165L, 1879L);
        score += validateDutyRosterTaxiMaskRes;
        String digestDutyRosterBagRes = VTSDutyRosterMapper.digestDutyRosterBag(units * 6L + 9L, (double) units * 3.81 + 14.8, units * 4L + 19L);
        notes = notes + ("|" + digestDutyRosterBagRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long staggerDutyRosterRes = VTSDutyRoster.staggerDutyRoster(284L, 1598L, 2393L);
        score += staggerDutyRosterRes;
        String settledStateDutyRosterRes = VTSDutyRoster.settledStateDutyRoster(new ArrayList<>(List.of(units * 2L + 25L, units * 1L + 26L, units * 4L + 21L, units * 7L + 22L, units * 4L + 15L)));
        notes = notes + ("," + settledStateDutyRosterRes);
        String snapshotDutyRosterBagRes = VTSDutyRosterMapper.snapshotDutyRosterBag((double) units * 2.74 + 14.5, units * 3L + 39L);
        notes = notes + ("|" + snapshotDutyRosterBagRes);
        String severityDutyRosterMileageRes = VTSDutyRosterAuditHook.severityDutyRosterMileage("desk", 2159L, 148L);
        notes = notes + ("," + severityDutyRosterMileageRes);
        boolean checkDutyRosterPalletOkRes = VTSDutyRosterValidator.checkDutyRosterPalletOk(2973L, 1563L);
        if (checkDutyRosterPalletOkRes) score += 4L;
        long nextRunDutyRosterCargoRes = VTSDutyRosterSchedule.nextRunDutyRosterCargo(units * 2L + 26L);
        score += nextRunDutyRosterCargoRes;
        String auditDutyRosterTaxiRes = VTSDutyRosterAuditHook.auditDutyRosterTaxi(caseId + "-d", caseId + "-d", units * 3L + 37L, units * 1L + 40L);
        notes = notes + (";" + auditDutyRosterTaxiRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampDutyRosterCargoRes = VTSDutyRosterAuditHook.stampDutyRosterCargo("batch", "ops", 1546L, 1758L);
        notes = notes + ("," + stampDutyRosterCargoRes);
        long collapseRepeatsDutyRosterFuelRes = VTSDutyRosterJob.collapseRepeatsDutyRosterFuel(new ArrayList<>(List.of(units * 9L + 3L, units * 5L + 21L, units * 4L + 39L)));
        score += collapseRepeatsDutyRosterFuelRes;
        String viewDutyRosterDeiceRes = VTSDutyRosterMapper.viewDutyRosterDeice(units * 4L + 21L, (double) units * 1.23 + 3.5, units * 7L + 40L);
        notes = notes + ("/" + viewDutyRosterDeiceRes);
        long spreadOfDutyRosterCargoRes = VTSDutyRosterJob.spreadOfDutyRosterCargo(new ArrayList<>(List.of(units * 3L + 27L, units * 5L + 26L, units * 5L + 23L, units * 3L + 26L)));
        score += spreadOfDutyRosterCargoRes;
        long weighDutyRosterPriorityRes = VTSDutyRoster.weighDutyRosterPriority(units * 8L + 19L, units * 1L + 5L, units * 9L + 4L, (units % 2L) == 0L);
        score += weighDutyRosterPriorityRes;
        String judgeDutyRosterTurnTreeRes = VTSDutyRosterPolicy.judgeDutyRosterTurnTree(1082L, 1734L, 916L);
        notes = notes + ("," + judgeDutyRosterTurnTreeRes);
        String rateDutyRosterApronLadderRes = VTSDutyRosterPolicy.rateDutyRosterApronLadder(units * 1L + 27L, units * 8L + 20L);
        notes = notes + ("|" + rateDutyRosterApronLadderRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenDutyRosterTowOkRes = VTSDutyRosterValidator.screenDutyRosterTowOk(81.9, 456L, 234L);
        if (screenDutyRosterTowOkRes) score += 5L;
        String routeDutyRosterFareLadderRes = VTSDutyRosterPolicy.routeDutyRosterFareLadder(1130L, 1387L);
        notes = notes + ("|" + routeDutyRosterFareLadderRes);
        String gradeDutyRosterPushbackRes = VTSDutyRosterPolicy.gradeDutyRosterPushback(261L, 70L, 1715L);
        notes = notes + ("," + gradeDutyRosterPushbackRes);
        long compoundDutyRosterPenaltyRes = VTSDutyRoster.compoundDutyRosterPenalty(1415L, 1535L);
        score += compoundDutyRosterPenaltyRes;
        long weighDutyRosterAgingRes = VTSDutyRoster.weighDutyRosterAging(296L, 51L);
        score += weighDutyRosterAgingRes;
        boolean isDueDutyRosterManifestRes = VTSDutyRosterSchedule.isDueDutyRosterManifest(2588L, 745L, 2120L);
        if (isDueDutyRosterManifestRes) score += 1L;
        String snapshotDutyRosterCrewRes = VTSDutyRosterMapper.snapshotDutyRosterCrew((double) units * 3.92 + 25.9, units * 4L + 20L, units * 3L + 14L);
        notes = notes + ("|" + snapshotDutyRosterCrewRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedDutyRosterRes = VTSDutyRoster.unmatchedDutyRoster(new ArrayList<>(List.of(units * 5L + 21L, units * 5L + 23L, units * 9L + 40L, units * 8L + 25L, units * 1L + 14L)), new ArrayList<>(List.of(units * 8L + 18L, units * 3L + 24L, units * 3L + 32L, units * 3L + 37L, units * 7L + 25L)), units * 1L + 17L);
        score += unmatchedDutyRosterRes;
        String decideDutyRosterBeltTreeRes = VTSDutyRosterPolicy.decideDutyRosterBeltTree(771L, 934L, 1278L);
        notes = notes + ("/" + decideDutyRosterBeltTreeRes);
        double tripFuelKgDutyRosterPalletRes = VTSDutyRosterCalc.tripFuelKgDutyRosterPallet((double) units * 1.0 + 19.8, (double) units * 2.3 + 28.1, (double) units * 2.09 + 21.5, (double) units * 2.13 + 11.8);
        score += (long) tripFuelKgDutyRosterPalletRes;
        long runningBalanceDutyRosterHoldRes = VTSDutyRosterJob.runningBalanceDutyRosterHold(new ArrayList<>(List.of(units * 4L + 11L, units * 3L + 36L, units * 7L + 34L, units * 1L + 29L, units * 3L + 25L)), units * 3L + 17L);
        score += runningBalanceDutyRosterHoldRes;
        long stepsPassedDutyRosterRes = VTSDutyRoster.stepsPassedDutyRoster(units * 8L + 39L, new ArrayList<>(List.of(units * 8L + 3L, units * 3L + 31L, units * 2L + 2L, units * 1L + 28L, units * 5L + 19L)));
        score += stepsPassedDutyRosterRes;
        String encodeDutyRosterCouponRes = VTSDutyRosterAdapter.encodeDutyRosterCoupon(units * 7L + 36L);
        notes = notes + ("|" + encodeDutyRosterCouponRes);
        double yieldPerMileDutyRosterTurnRes = VTSDutyRosterCalc.yieldPerMileDutyRosterTurn((double) units * 1.23 + 22.2, (double) units * 0.95 + 18.5);
        score += (long) yieldPerMileDutyRosterTurnRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateDutyRosterHoldVerdictRes = VTSDutyRosterValidator.validateDutyRosterHoldVerdict(827L, 716L);
        notes = notes + ("/" + validateDutyRosterHoldVerdictRes);
        long screenDutyRosterTailMaskRes = VTSDutyRosterValidator.screenDutyRosterTailMask(2953L, 2930L);
        score += screenDutyRosterTailMaskRes;
        double turnBufferMinDutyRosterDispatchRes = VTSDutyRosterCalc.turnBufferMinDutyRosterDispatch((double) units * 1.08 + 29.5, (double) units * 2.09 + 10.2, (double) units * 0.52 + 12.1, (double) units * 3.07 + 11.8);
        score += (long) turnBufferMinDutyRosterDispatchRes;
        long envelopeSumDutyRosterDispatchRes = VTSDutyRosterAdapter.envelopeSumDutyRosterDispatch(new ArrayList<>(List.of(units * 2L + 1L, units * 8L + 5L, units * 3L + 13L)));
        score += envelopeSumDutyRosterDispatchRes;
        String viewDutyRosterKioskRes = VTSDutyRosterMapper.viewDutyRosterKiosk((double) units * 2.76 + 1.2, units * 8L + 23L, units * 4L + 13L);
        notes = notes + ("," + viewDutyRosterKioskRes);
        String reactDutyRosterDispatchStrictRes = VTSDutyRosterHandler.reactDutyRosterDispatchStrict("amend", 224L, 26L);
        notes = notes + ("/" + reactDutyRosterDispatchStrictRes);
        long modularDutyRosterKeyRes = VTSDutyRoster.modularDutyRosterKey(465L);
        score += modularDutyRosterKeyRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactDutyRosterRerouteAcceptsRes = VTSDutyRosterHandler.reactDutyRosterRerouteAccepts("amend", units * 8L + 3L, units * 1L + 5L);
        if (reactDutyRosterRerouteAcceptsRes) score += 8L;
        long countOverDutyRosterRes = VTSDutyRoster.countOverDutyRoster(new ArrayList<>(List.of(units * 8L + 10L, units * 9L + 37L, units * 1L + 10L, units * 4L + 36L)), units * 3L + 21L);
        score += countOverDutyRosterRes;
        boolean reactDutyRosterBoardingAcceptsRes = VTSDutyRosterHandler.reactDutyRosterBoardingAccepts("publish", units * 2L + 7L, units * 7L + 39L);
        if (reactDutyRosterBoardingAcceptsRes) score += 5L;
        String hysteresisDutyRosterRes = VTSDutyRoster.hysteresisDutyRoster(units * 9L + 3L, caseId + "-d");
        notes = notes + ("," + hysteresisDutyRosterRes);
        String classifyDutyRosterSlotLadderRes = VTSDutyRosterPolicy.classifyDutyRosterSlotLadder(2240L, 381L);
        notes = notes + ("/" + classifyDutyRosterSlotLadderRes);
        long longestStreakDutyRosterCouponRes = VTSDutyRosterJob.longestStreakDutyRosterCoupon(new ArrayList<>(List.of(units * 6L + 20L, units * 4L + 4L, units * 6L + 12L, units * 5L + 40L)), units * 1L + 7L);
        score += longestStreakDutyRosterCouponRes;
        String classifyDutyRosterSectorMemberRes = VTSDutyRosterPolicy.classifyDutyRosterSectorMember(1506L, 1949L, true);
        notes = notes + ("/" + classifyDutyRosterSectorMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgDutyRosterDispatchRes = VTSDutyRosterCalc.takeoffMassKgDutyRosterDispatch((double) units * 3.15 + 26.3, (double) units * 1.77 + 15.8, (double) units * 1.25 + 20.8, (double) units * 3.62 + 26.6);
        score += (long) takeoffMassKgDutyRosterDispatchRes;
        long reactDutyRosterBlockWeightRes = VTSDutyRosterHandler.reactDutyRosterBlockWeight("amend", 805L, 1682L);
        score += reactDutyRosterBlockWeightRes;
        long longestStreakDutyRosterTurnRes = VTSDutyRosterJob.longestStreakDutyRosterTurn(new ArrayList<>(List.of(units * 1L + 37L, units * 7L + 36L, units * 9L + 17L, units * 6L + 20L, units * 5L + 40L)), units * 3L + 27L);
        score += longestStreakDutyRosterTurnRes;
        long missedRunsDutyRosterWeatherRes = VTSDutyRosterSchedule.missedRunsDutyRosterWeather(units * 8L + 35L, units * 6L + 15L);
        score += missedRunsDutyRosterWeatherRes;
        boolean isDueDutyRosterCouponRes = VTSDutyRosterSchedule.isDueDutyRosterCoupon(2437L, 105L, 337L);
        if (isDueDutyRosterCouponRes) score += 7L;
        String decideDutyRosterRerouteLadderRes = VTSDutyRosterPolicy.decideDutyRosterRerouteLadder(2584L, 2053L);
        notes = notes + ("," + decideDutyRosterRerouteLadderRes);
        long delayDutyRosterRetryRes = VTSDutyRoster.delayDutyRosterRetry(199L, 477L, 1350L);
        score += delayDutyRosterRetryRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeDutyRosterPushbackRes = VTSDutyRosterCalc.bagExcessFeeDutyRosterPushback((double) units * 3.44 + 24.9, (double) units * 1.61 + 21.0, (double) units * 1.64 + 14.4, (double) units * 2.89 + 20.3);
        score += (long) bagExcessFeeDutyRosterPushbackRes;
        String screenDutyRosterFareNotesRes = VTSDutyRosterValidator.screenDutyRosterFareNotes(1666L, 2513L);
        notes = notes + ("," + screenDutyRosterFareNotesRes);
        String negotiateDutyRosterGateRes = VTSDutyRosterAdapter.negotiateDutyRosterGate(798L, "MANIFEST");
        notes = notes + ("," + negotiateDutyRosterGateRes);
        double tripFuelKgDutyRosterLoadRes = VTSDutyRosterCalc.tripFuelKgDutyRosterLoad((double) units * 2.86 + 12.8, (double) units * 2.82 + 1.8, (double) units * 3.36 + 22.5, (double) units * 1.72 + 23.4);
        score += (long) tripFuelKgDutyRosterLoadRes;
        double loadFactorPctDutyRosterStandRes = VTSDutyRosterCalc.loadFactorPctDutyRosterStand((double) units * 3.56 + 25.0, (double) units * 0.56 + 15.9);
        score += (long) loadFactorPctDutyRosterStandRes;
        String negotiateDutyRosterManifestRes = VTSDutyRosterAdapter.negotiateDutyRosterManifest(56L, "DISPATCH");
        notes = notes + ("|" + negotiateDutyRosterManifestRes);
        String decideDutyRosterSlottingTreeRes = VTSDutyRosterPolicy.decideDutyRosterSlottingTree(units * 2L + 10L, units * 2L + 32L, units * 4L + 1L);
        notes = notes + ("," + decideDutyRosterSlottingTreeRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceDutyRosterRes = VTSDutyRoster.stateOfServiceDutyRoster(385L, 2611L);
        notes = notes + (";" + stateOfServiceDutyRosterRes);
        long spreadOfDutyRosterRampRes = VTSDutyRosterJob.spreadOfDutyRosterRamp(new ArrayList<>(List.of(units * 9L + 32L, units * 4L + 20L, units * 6L + 35L, units * 2L + 7L)));
        score += spreadOfDutyRosterRampRes;
        String auditDutyRosterMileageRes = VTSDutyRosterAuditHook.auditDutyRosterMileage(caseId + "-a", caseId + "-c", units * 8L + 7L, units * 4L + 18L);
        notes = notes + ("/" + auditDutyRosterMileageRes);
        long batchCountDutyRosterDispatchRes = VTSDutyRosterJob.batchCountDutyRosterDispatch(new ArrayList<>(List.of(59L, 60L, 8L, 69L, 25L)), 1176L);
        score += batchCountDutyRosterDispatchRes;
        boolean screenDutyRosterDispatchOkRes = VTSDutyRosterValidator.screenDutyRosterDispatchOk(units * 2L + 6L, units * 2L + 34L);
        if (screenDutyRosterDispatchOkRes) score += 4L;
        String judgeDutyRosterRadarMemberRes = VTSDutyRosterPolicy.judgeDutyRosterRadarMember(units * 1L + 9L, units * 9L + 5L, (units % 2L) == 0L);
        notes = notes + ("|" + judgeDutyRosterRadarMemberRes);
        long collapseRepeatsDutyRosterLoungeRerouteRes = VTSDutyRosterJob.collapseRepeatsDutyRosterLoungeReroute(new ArrayList<>(List.of(units * 2L + 34L, units * 9L + 34L, units * 1L + 17L, units * 7L + 5L)));
        score += collapseRepeatsDutyRosterLoungeRerouteRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunDutyRosterUpgradeRes = VTSDutyRosterSchedule.nextRunDutyRosterUpgrade(1033L);
        score += nextRunDutyRosterUpgradeRes;
        long decodeDutyRosterPalletRes = VTSDutyRosterAdapter.decodeDutyRosterPallet("STAND");
        score += decodeDutyRosterPalletRes;
        long handleDutyRosterBeltWeightRes = VTSDutyRosterHandler.handleDutyRosterBeltWeight("dispatch", units * 2L + 9L, units * 6L + 40L);
        score += handleDutyRosterBeltWeightRes;
        long spreadOfDutyRosterLoungeRes = VTSDutyRosterJob.spreadOfDutyRosterLounge(new ArrayList<>(List.of(25L, 50L, 60L, 6L)));
        score += spreadOfDutyRosterLoungeRes;
        String exportDutyRosterBeltRes = VTSDutyRosterMapper.exportDutyRosterBelt(units * 2L + 39L, (double) units * 1.53 + 16.8);
        notes = notes + ("/" + exportDutyRosterBeltRes);
        String encodeDutyRosterSectorRes = VTSDutyRosterAdapter.encodeDutyRosterSector(units * 1L + 16L);
        notes = notes + ("|" + encodeDutyRosterSectorRes);
        String absorbDutyRosterRadarStrictRes = VTSDutyRosterHandler.absorbDutyRosterRadarStrict("hangar", 1950L, 11L);
        notes = notes + (";" + absorbDutyRosterRadarStrictRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfDutyRosterDispatchRes = VTSDutyRosterJob.spreadOfDutyRosterDispatch(new ArrayList<>(List.of(units * 3L + 37L, units * 2L + 22L, units * 8L + 6L, units * 2L + 23L, units * 8L + 39L)));
        score += spreadOfDutyRosterDispatchRes;
        double yieldPerMileDutyRosterKioskRes = VTSDutyRosterCalc.yieldPerMileDutyRosterKiosk((double) units * 0.53 + 17.5, (double) units * 3.02 + 2.3);
        score += (long) yieldPerMileDutyRosterKioskRes;
        String encodeDutyRosterManifestRes = VTSDutyRosterAdapter.encodeDutyRosterManifest(1048L);
        notes = notes + ("|" + encodeDutyRosterManifestRes);
        long batchCountDutyRosterTurnRes = VTSDutyRosterJob.batchCountDutyRosterTurn(new ArrayList<>(List.of(60L, 37L, 74L, 87L)), 1147L);
        score += batchCountDutyRosterTurnRes;
        String absorbDutyRosterHoldRes = VTSDutyRosterHandler.absorbDutyRosterHold("unknown", 862L);
        notes = notes + ("/" + absorbDutyRosterHoldRes);
        boolean checkDutyRosterCargoRes = VTSDutyRosterValidator.checkDutyRosterCargo(1399L, 45.3, 2064L);
        if (checkDutyRosterCargoRes) score += 2L;
        List<Long> tallyBandsDutyRosterLoadRes = VTSDutyRosterJob.tallyBandsDutyRosterLoad(new ArrayList<>(List.of(units * 5L + 11L, units * 8L + 29L, units * 5L + 26L, units * 3L + 39L, units * 9L + 2L)));
        score += tallyBandsDutyRosterLoadRes.size();
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveDutyRosterHoldAcceptsRes = VTSDutyRosterHandler.receiveDutyRosterHoldAccepts("publish", units * 9L + 9L, units * 8L + 23L);
        if (receiveDutyRosterHoldAcceptsRes) score += 2L;
        long checkDutyRosterTailMaskRes = VTSDutyRosterValidator.checkDutyRosterTailMask(2012L, 849L);
        score += checkDutyRosterTailMaskRes;
        long collapseRepeatsDutyRosterLoungeRes = VTSDutyRosterJob.collapseRepeatsDutyRosterLounge(new ArrayList<>(List.of(units * 4L + 22L, units * 7L + 25L, units * 2L + 9L)));
        score += collapseRepeatsDutyRosterLoungeRes;
        long priceDutyRosterRampWeightRes = VTSDutyRoster.priceDutyRosterRampWeight(857L);
        score += priceDutyRosterRampWeightRes;
        long quoteDutyRosterPaxRateRes = VTSDutyRoster.quoteDutyRosterPaxRate(1686L);
        score += quoteDutyRosterPaxRateRes;
        String gradeDutyRosterBlockMemberRes = VTSDutyRosterPolicy.gradeDutyRosterBlockMember(units * 3L + 38L, units * 4L + 18L, (units % 2L) == 0L);
        notes = notes + ("|" + gradeDutyRosterBlockMemberRes);
        String rateDutyRosterCabinMemberRes = VTSDutyRosterPolicy.rateDutyRosterCabinMember(units * 5L + 29L, units * 7L + 26L, (units % 2L) == 0L);
        notes = notes + (";" + rateDutyRosterCabinMemberRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsDutyRosterRampRes = VTSDutyRosterJob.tallyBandsDutyRosterRamp(new ArrayList<>(List.of(units * 6L + 3L, units * 9L + 2L, units * 9L + 16L)));
        score += tallyBandsDutyRosterRampRes.size();
        long spreadOfDutyRosterTowRes = VTSDutyRosterJob.spreadOfDutyRosterTow(new ArrayList<>(List.of(units * 2L + 10L, units * 7L + 39L, units * 4L + 13L, units * 6L + 26L)));
        score += spreadOfDutyRosterTowRes;
        long missedRunsDutyRosterSlotRes = VTSDutyRosterSchedule.missedRunsDutyRosterSlot(units * 6L + 30L, units * 5L + 12L);
        score += missedRunsDutyRosterSlotRes;
        long spreadOfDutyRosterDeiceRes = VTSDutyRosterJob.spreadOfDutyRosterDeice(new ArrayList<>(List.of(units * 7L + 29L, units * 4L + 39L, units * 4L + 10L, units * 3L + 20L, units * 4L + 34L)));
        score += spreadOfDutyRosterDeiceRes;
        String rateDutyRosterLoadScoreRes = VTSDutyRosterPolicy.rateDutyRosterLoadScore(2661L, 819L, 908L);
        notes = notes + ("|" + rateDutyRosterLoadScoreRes);
        double tripFuelKgDutyRosterMealRes = VTSDutyRosterCalc.tripFuelKgDutyRosterMeal((double) units * 1.97 + 12.6, (double) units * 1.61 + 16.4, (double) units * 2.92 + 8.9, (double) units * 2.99 + 27.8);
        score += (long) tripFuelKgDutyRosterMealRes;
        String summaryDutyRosterCrewRes = VTSDutyRosterMapper.summaryDutyRosterCrew((double) units * 1.22 + 2.1, units * 3L + 14L);
        notes = notes + ("|" + summaryDutyRosterCrewRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectDutyRosterLoungeMaskRes = VTSDutyRosterValidator.inspectDutyRosterLoungeMask(units * 4L + 29L, (double) units * 3.69 + 9.0);
        score += inspectDutyRosterLoungeMaskRes;
        double delayCompensationDutyRosterTaxiRes = VTSDutyRosterCalc.delayCompensationDutyRosterTaxi((double) units * 0.88 + 10.9, (double) units * 2.77 + 17.4, (double) units * 0.81 + 24.2, (double) units * 3.54 + 8.2, (double) units * 0.97 + 22.9);
        score += (long) delayCompensationDutyRosterTaxiRes;
        boolean checkWindowDutyRosterRes = VTSDutyRoster.checkWindowDutyRoster(1592L, 2248L, 2537L);
        if (checkWindowDutyRosterRes) score += 2L;
        long ladderDutyRosterChargeRes = VTSDutyRoster.ladderDutyRosterCharge(1295L, 380L);
        score += ladderDutyRosterChargeRes;
        boolean isDuplicateDutyRosterRes = VTSDutyRoster.isDuplicateDutyRoster(new ArrayList<>(List.of(units * 2L + 14L, units * 2L + 22L, units * 6L + 34L)), units * 5L + 34L, units * 8L + 11L);
        if (isDuplicateDutyRosterRes) score += 7L;
        List<Long> chunkByLoadDutyRosterRampRes = VTSDutyRosterJob.chunkByLoadDutyRosterRamp(new ArrayList<>(List.of(units * 9L + 18L, units * 5L + 2L, units * 6L + 20L, units * 8L + 31L)), units * 7L + 21L);
        score += chunkByLoadDutyRosterRampRes.size();
        long respondDutyRosterSectorAmountRes = VTSDutyRosterHandler.respondDutyRosterSectorAmount("unknown", units * 8L + 38L, units * 5L + 3L);
        score += respondDutyRosterSectorAmountRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationDutyRosterRes = VTSDutyRoster.rationDutyRoster(new ArrayList<>(List.of(units * 3L + 9L, units * 6L + 12L, units * 6L + 25L, units * 8L + 20L, units * 6L + 35L)), units * 2L + 27L);
        score += rationDutyRosterRes.size();
        String trailDutyRosterBoardingRes = VTSDutyRosterAuditHook.trailDutyRosterBoarding(caseId + "-d", caseId + "-d", units * 6L + 39L, units * 1L + 21L);
        notes = notes + ("," + trailDutyRosterBoardingRes);
        long inspectDutyRosterCargoMaskRes = VTSDutyRosterValidator.inspectDutyRosterCargoMask(1905L, 25.8);
        score += inspectDutyRosterCargoMaskRes;
        long smoothDutyRosterDemandRes = VTSDutyRoster.smoothDutyRosterDemand(new ArrayList<>(List.of(53L, 26L, 52L, 89L, 24L)));
        score += smoothDutyRosterDemandRes;
        String labelDutyRosterPalletRes = VTSDutyRosterMapper.labelDutyRosterPallet((double) units * 1.83 + 14.4, units * 1L + 7L, units * 1L + 38L);
        notes = notes + ("," + labelDutyRosterPalletRes);
        long reactDutyRosterCrewWeightRes = VTSDutyRosterHandler.reactDutyRosterCrewWeight("publish", units * 1L + 2L, units * 1L + 1L);
        score += reactDutyRosterCrewWeightRes;
        boolean handleDutyRosterGalleyAcceptsRes = VTSDutyRosterHandler.handleDutyRosterGalleyAccepts("unknown", 639L, 53L);
        if (handleDutyRosterGalleyAcceptsRes) score += 7L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgDutyRosterManifestRes = VTSDutyRosterCalc.reserveFuelKgDutyRosterManifest((double) units * 1.83 + 29.8, (double) units * 3.47 + 4.0, (double) units * 0.73 + 18.1);
        score += (long) reserveFuelKgDutyRosterManifestRes;
        long windowDutyRosterMeanRes = VTSDutyRoster.windowDutyRosterMean(new ArrayList<>(List.of(29L, 88L, 34L, 45L, 50L)), 1654L);
        score += windowDutyRosterMeanRes;
        long decodeDutyRosterBoardingRes = VTSDutyRosterAdapter.decodeDutyRosterBoarding("UPGRADE");
        score += decodeDutyRosterBoardingRes;
        List<Long> chunkByLoadDutyRosterCouponRes = VTSDutyRosterJob.chunkByLoadDutyRosterCoupon(new ArrayList<>(List.of(30L, 47L, 56L, 16L)), 1339L);
        score += chunkByLoadDutyRosterCouponRes.size();
        long decodeDutyRosterTailRes = VTSDutyRosterAdapter.decodeDutyRosterTail("HANGAR");
        score += decodeDutyRosterTailRes;
        String slotForDutyRosterRes = VTSDutyRoster.slotForDutyRoster(489L, 2L);
        notes = notes + ("|" + slotForDutyRosterRes);
        long checkDigitDutyRosterRes = VTSDutyRoster.checkDigitDutyRoster(units * 1L + 23L);
        score += checkDigitDutyRosterRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateDutyRosterLoadRes = VTSDutyRosterAdapter.negotiateDutyRosterLoad(1949L, "MILEAGE");
        notes = notes + ("/" + negotiateDutyRosterLoadRes);
        long longestStreakDutyRosterHangarRes = VTSDutyRosterJob.longestStreakDutyRosterHangar(new ArrayList<>(List.of(39L, 12L, 46L, 81L, 8L)), 2316L);
        score += longestStreakDutyRosterHangarRes;
        boolean isEligibleDutyRosterRes = VTSDutyRoster.isEligibleDutyRoster(2817L, 696L, 1412L);
        if (isEligibleDutyRosterRes) score += 2L;
        long nextRunDutyRosterMealRes = VTSDutyRosterSchedule.nextRunDutyRosterMeal(units * 1L + 8L);
        score += nextRunDutyRosterMealRes;
        long absorbDutyRosterPaxWeightRes = VTSDutyRosterHandler.absorbDutyRosterPaxWeight("publish", units * 4L + 36L, units * 3L + 28L);
        score += absorbDutyRosterPaxWeightRes;
        long validateDutyRosterBoardingErrorsRes = VTSDutyRosterValidator.validateDutyRosterBoardingErrors(41.8, 678L);
        score += validateDutyRosterBoardingErrorsRes;
        String calendarDutyRosterRes = VTSDutyRoster.calendarDutyRoster(444L, 4L);
        notes = notes + ("/" + calendarDutyRosterRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeDutyRosterWeatherMemberRes = VTSDutyRosterPolicy.routeDutyRosterWeatherMember(units * 3L + 5L, units * 7L + 19L, (units % 2L) == 0L);
        notes = notes + ("/" + routeDutyRosterWeatherMemberRes);
        String labelDutyRosterRerouteRes = VTSDutyRosterMapper.labelDutyRosterReroute((double) units * 0.78 + 29.1, units * 9L + 18L, units * 5L + 9L);
        notes = notes + (";" + labelDutyRosterRerouteRes);
        String auditDutyRosterSlotRes = VTSDutyRosterAuditHook.auditDutyRosterSlot(caseId + "-a", caseId + "-d", units * 4L + 17L, units * 4L + 18L);
        notes = notes + ("," + auditDutyRosterSlotRes);
        long nearestDutyRosterPointRes = VTSDutyRoster.nearestDutyRosterPoint(units * 7L + 8L, new ArrayList<>(List.of(units * 7L + 11L, units * 2L + 29L, units * 6L + 34L)));
        score += nearestDutyRosterPointRes;
        List<Long> chunkByLoadDutyRosterFareRes = VTSDutyRosterJob.chunkByLoadDutyRosterFare(new ArrayList<>(List.of(44L, 71L, 15L, 21L, 48L)), 861L);
        score += chunkByLoadDutyRosterFareRes.size();
        String negotiateDutyRosterDispatchRes = VTSDutyRosterAdapter.negotiateDutyRosterDispatch(708L, "CABIN");
        notes = notes + ("," + negotiateDutyRosterDispatchRes);
        long validateDutyRosterCabinMaskRes = VTSDutyRosterValidator.validateDutyRosterCabinMask(units * 4L + 34L, units * 9L + 23L);
        score += validateDutyRosterCabinMaskRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactDutyRosterSlotAmountRes = VTSDutyRosterHandler.reactDutyRosterSlotAmount("dispatch", units * 7L + 22L, units * 5L + 6L);
        score += reactDutyRosterSlotAmountRes;
        long screenDutyRosterRerouteErrorsRes = VTSDutyRosterValidator.screenDutyRosterRerouteErrors(units * 7L + 9L, (double) units * 2.98 + 27.4);
        score += screenDutyRosterRerouteErrorsRes;
        long longestStreakDutyRosterPaxRes = VTSDutyRosterJob.longestStreakDutyRosterPax(new ArrayList<>(List.of(74L, 13L, 8L, 55L, 28L)), 2091L);
        score += longestStreakDutyRosterPaxRes;
        double turnBufferMinDutyRosterRadarRes = VTSDutyRosterCalc.turnBufferMinDutyRosterRadar((double) units * 1.65 + 26.1, (double) units * 2.88 + 14.4, (double) units * 3.05 + 15.8, (double) units * 1.02 + 18.0);
        score += (long) turnBufferMinDutyRosterRadarRes;
        long bestOfferDutyRosterRes = VTSDutyRoster.bestOfferDutyRoster(1237L, 895L, false);
        score += bestOfferDutyRosterRes;
        double reserveFuelKgDutyRosterBoardingRes = VTSDutyRosterCalc.reserveFuelKgDutyRosterBoarding((double) units * 1.67 + 26.8, (double) units * 2.59 + 29.3, (double) units * 3.6 + 1.1);
        score += (long) reserveFuelKgDutyRosterBoardingRes;
        String severityDutyRosterBoardingRes = VTSDutyRosterAuditHook.severityDutyRosterBoarding(caseId + "-c", units * 6L + 23L, units * 1L + 7L);
        notes = notes + ("/" + severityDutyRosterBoardingRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // DutyRoster review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotDutyRosterRerouteRes = VTSDutyRosterMapper.snapshotDutyRosterReroute(units * 1L + 40L, (double) units * 3.64 + 22.2);
        notes = notes + ("|" + snapshotDutyRosterRerouteRes);
        long inspectDutyRosterStandMaskRes = VTSDutyRosterValidator.inspectDutyRosterStandMask(units * 7L + 39L, units * 6L + 6L);
        score += inspectDutyRosterStandMaskRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewDutyRoster(String caseId, long units) {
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
