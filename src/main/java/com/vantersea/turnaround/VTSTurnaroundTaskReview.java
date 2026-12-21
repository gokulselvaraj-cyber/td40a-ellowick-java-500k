package com.vantersea.turnaround;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one TurnaroundTask: runs every rule and layer of the entity in steps. */
public final class VTSTurnaroundTaskReview {
    private VTSTurnaroundTaskReview() {}

    // TurnaroundTask review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsTurnaroundTaskGalleyRes = VTSTurnaroundTaskJob.tallyBandsTurnaroundTaskGalley(new ArrayList<>(List.of(42L, 80L, 12L, 45L, 68L)));
        score += tallyBandsTurnaroundTaskGalleyRes.size();
        long screenTurnaroundTaskTailErrorsRes = VTSTurnaroundTaskValidator.screenTurnaroundTaskTailErrors(2390L, 2107L);
        score += screenTurnaroundTaskTailErrorsRes;
        long penaltyTurnaroundTaskDelayRes = VTSTurnaroundTask.penaltyTurnaroundTaskDelay(units * 2L + 33L, units * 6L + 21L);
        score += penaltyTurnaroundTaskDelayRes;
        String rateTurnaroundTaskBoardingRes = VTSTurnaroundTaskPolicy.rateTurnaroundTaskBoarding(620L, 758L, 685L);
        notes = notes + ("/" + rateTurnaroundTaskBoardingRes);
        long runningBalanceTurnaroundTaskTurnRes = VTSTurnaroundTaskJob.runningBalanceTurnaroundTaskTurn(new ArrayList<>(List.of(69L, 13L, 63L)), 2714L);
        score += runningBalanceTurnaroundTaskTurnRes;
        String handleTurnaroundTaskTowRes = VTSTurnaroundTaskHandler.handleTurnaroundTaskTow("unknown", 2135L);
        notes = notes + ("/" + handleTurnaroundTaskTowRes);
        long collapseRepeatsTurnaroundTaskHangarRes = VTSTurnaroundTaskJob.collapseRepeatsTurnaroundTaskHangar(new ArrayList<>(List.of(1L, 82L, 32L)));
        score += collapseRepeatsTurnaroundTaskHangarRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingTurnaroundTaskRes = VTSTurnaroundTask.pointsLoadingTurnaroundTask(2791L, 860L);
        score += pointsLoadingTurnaroundTaskRes;
        String gradeTurnaroundTaskApronTreeRes = VTSTurnaroundTaskPolicy.gradeTurnaroundTaskApronTree(units * 9L + 15L, units * 4L + 5L, units * 8L + 3L);
        notes = notes + ("/" + gradeTurnaroundTaskApronTreeRes);
        double ancillaryShareTurnaroundTaskSlottingRes = VTSTurnaroundTaskCalc.ancillaryShareTurnaroundTaskSlotting((double) units * 0.5 + 25.5, (double) units * 1.81 + 21.6);
        score += (long) ancillaryShareTurnaroundTaskSlottingRes;
        String snapshotTurnaroundTaskDispatchRes = VTSTurnaroundTaskMapper.snapshotTurnaroundTaskDispatch(units * 5L + 2L, units * 3L + 31L, "A1");
        notes = notes + ("," + snapshotTurnaroundTaskDispatchRes);
        String checkpointTurnaroundTaskConnectRes = VTSTurnaroundTaskAuditHook.checkpointTurnaroundTaskConnect("batch", 717L);
        notes = notes + ("|" + checkpointTurnaroundTaskConnectRes);
        long collapseRepeatsTurnaroundTaskFareRes = VTSTurnaroundTaskJob.collapseRepeatsTurnaroundTaskFare(new ArrayList<>(List.of(units * 9L + 39L, units * 7L + 15L, units * 8L + 14L)));
        score += collapseRepeatsTurnaroundTaskFareRes;
        boolean checkTurnaroundTaskCargoRes = VTSTurnaroundTaskValidator.checkTurnaroundTaskCargo(401L, 2557L);
        if (checkTurnaroundTaskCargoRes) score += 3L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailTurnaroundTaskRes = VTSTurnaroundTask.trailTurnaroundTask("desk", "ops", 1191L, 2695L);
        notes = notes + ("," + trailTurnaroundTaskRes);
        double takeoffMassKgTurnaroundTaskRampRes = VTSTurnaroundTaskCalc.takeoffMassKgTurnaroundTaskRamp((double) units * 1.81 + 19.5, (double) units * 2.93 + 14.8, (double) units * 3.41 + 23.8, (double) units * 2.7 + 27.8);
        score += (long) takeoffMassKgTurnaroundTaskRampRes;
        long countSwitchesTurnaroundTaskRes = VTSTurnaroundTask.countSwitchesTurnaroundTask(new ArrayList<>(List.of(units * 7L + 40L, units * 1L + 38L, units * 7L + 36L)));
        score += countSwitchesTurnaroundTaskRes;
        double turnBufferMinTurnaroundTaskDeiceRes = VTSTurnaroundTaskCalc.turnBufferMinTurnaroundTaskDeice((double) units * 2.94 + 21.8, (double) units * 1.89 + 4.8, (double) units * 1.28 + 22.9, (double) units * 2.93 + 10.5);
        score += (long) turnBufferMinTurnaroundTaskDeiceRes;
        long decodeTurnaroundTaskUpliftRes = VTSTurnaroundTaskAdapter.decodeTurnaroundTaskUplift("TAXI");
        score += decodeTurnaroundTaskUpliftRes;
        double reserveFuelKgTurnaroundTaskBeltRes = VTSTurnaroundTaskCalc.reserveFuelKgTurnaroundTaskBelt((double) units * 3.63 + 20.6, (double) units * 1.98 + 29.2, (double) units * 2.74 + 7.9);
        score += (long) reserveFuelKgTurnaroundTaskBeltRes;
        long nextRunTurnaroundTaskStandRes = VTSTurnaroundTaskSchedule.nextRunTurnaroundTaskStand(units * 5L + 23L);
        score += nextRunTurnaroundTaskStandRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondTurnaroundTaskDispatchAmountRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskDispatchAmount("meal", units * 7L + 17L, units * 7L + 36L);
        score += respondTurnaroundTaskDispatchAmountRes;
        long headroomTurnaroundTaskRes = VTSTurnaroundTask.headroomTurnaroundTask(units * 7L + 15L, units * 3L + 36L);
        score += headroomTurnaroundTaskRes;
        boolean isDuplicateTurnaroundTaskRes = VTSTurnaroundTask.isDuplicateTurnaroundTask(new ArrayList<>(List.of(units * 3L + 10L, units * 3L + 10L, units * 7L + 12L, units * 5L + 13L, units * 5L + 8L)), units * 4L + 27L, units * 1L + 33L);
        if (isDuplicateTurnaroundTaskRes) score += 6L;
        String decideTurnaroundTaskHangarRes = VTSTurnaroundTaskPolicy.decideTurnaroundTaskHangar(1031L, 1219L, 1356L);
        notes = notes + ("," + decideTurnaroundTaskHangarRes);
        double crewDutyHoursTurnaroundTaskApronRes = VTSTurnaroundTaskCalc.crewDutyHoursTurnaroundTaskApron((double) units * 2.28 + 13.8, (double) units * 3.11 + 16.5, (double) units * 3.95 + 2.6);
        score += (long) crewDutyHoursTurnaroundTaskApronRes;
        double takeoffMassKgTurnaroundTaskUpliftRes = VTSTurnaroundTaskCalc.takeoffMassKgTurnaroundTaskUplift((double) units * 3.29 + 16.3, (double) units * 0.79 + 10.1, (double) units * 1.76 + 3.0, (double) units * 1.11 + 5.2);
        score += (long) takeoffMassKgTurnaroundTaskUpliftRes;
        double tripFuelKgTurnaroundTaskTailRes = VTSTurnaroundTaskCalc.tripFuelKgTurnaroundTaskTail((double) units * 1.71 + 6.7, (double) units * 3.73 + 11.6, (double) units * 3.67 + 10.9, (double) units * 1.23 + 28.2);
        score += (long) tripFuelKgTurnaroundTaskTailRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelTurnaroundTaskCabinRes = VTSTurnaroundTaskMapper.labelTurnaroundTaskCabin(units * 7L + 5L, units * 3L + 34L);
        notes = notes + (";" + labelTurnaroundTaskCabinRes);
        String routeTurnaroundTaskDeiceLadderRes = VTSTurnaroundTaskPolicy.routeTurnaroundTaskDeiceLadder(2135L, 2049L);
        notes = notes + (";" + routeTurnaroundTaskDeiceLadderRes);
        List<Long> tallyBandsTurnaroundTaskHangarRes = VTSTurnaroundTaskJob.tallyBandsTurnaroundTaskHangar(new ArrayList<>(List.of(units * 9L + 16L, units * 9L + 9L, units * 5L + 36L, units * 5L + 2L)));
        score += tallyBandsTurnaroundTaskHangarRes.size();
        String digestTurnaroundTaskSlottingRes = VTSTurnaroundTaskMapper.digestTurnaroundTaskSlotting("A1", units * 4L + 17L);
        notes = notes + (";" + digestTurnaroundTaskSlottingRes);
        double delayCompensationTurnaroundTaskCabinRes = VTSTurnaroundTaskCalc.delayCompensationTurnaroundTaskCabin((double) units * 0.6 + 25.2, (double) units * 3.3 + 2.5, (double) units * 0.86 + 7.7, (double) units * 2.9 + 10.5, (double) units * 1.07 + 13.3);
        score += (long) delayCompensationTurnaroundTaskCabinRes;
        long prorateTurnaroundTaskDaysRes = VTSTurnaroundTask.prorateTurnaroundTaskDays(units * 6L + 38L, units * 5L + 29L, units * 4L + 34L);
        score += prorateTurnaroundTaskDaysRes;
        long spreadOfTurnaroundTaskFuelRes = VTSTurnaroundTaskJob.spreadOfTurnaroundTaskFuel(new ArrayList<>(List.of(19L, 56L, 14L, 1L, 82L)));
        score += spreadOfTurnaroundTaskFuelRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionTurnaroundTaskLinesRes = VTSTurnaroundTask.apportionTurnaroundTaskLines(2935L, new ArrayList<>(List.of(78L, 28L, 7L, 90L, 2L)));
        score += apportionTurnaroundTaskLinesRes.size();
        long quoteTurnaroundTaskKioskRateRes = VTSTurnaroundTask.quoteTurnaroundTaskKioskRate(units * 1L + 2L);
        score += quoteTurnaroundTaskKioskRateRes;
        long respondTurnaroundTaskDispatchAmountRadarRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskDispatchAmountRadar("hold", 1006L, 2360L);
        score += respondTurnaroundTaskDispatchAmountRadarRes;
        long collapseRepeatsTurnaroundTaskMileageRes = VTSTurnaroundTaskJob.collapseRepeatsTurnaroundTaskMileage(new ArrayList<>(List.of(units * 3L + 4L, units * 4L + 31L, units * 6L + 37L)));
        score += collapseRepeatsTurnaroundTaskMileageRes;
        boolean validateTurnaroundTaskHoldOkRes = VTSTurnaroundTaskValidator.validateTurnaroundTaskHoldOk(158L, 1393L);
        if (validateTurnaroundTaskHoldOkRes) score += 1L;
        List<Long> chunkByLoadTurnaroundTaskHoldRes = VTSTurnaroundTaskJob.chunkByLoadTurnaroundTaskHold(new ArrayList<>(List.of(units * 2L + 11L, units * 4L + 11L, units * 6L + 14L, units * 6L + 33L)), units * 1L + 9L);
        score += chunkByLoadTurnaroundTaskHoldRes.size();
        double reserveFuelKgTurnaroundTaskPaxRes = VTSTurnaroundTaskCalc.reserveFuelKgTurnaroundTaskPax((double) units * 0.92 + 15.1, (double) units * 3.65 + 13.3, (double) units * 2.54 + 14.8);
        score += (long) reserveFuelKgTurnaroundTaskPaxRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleTurnaroundTaskPalletRes = VTSTurnaroundTaskHandler.handleTurnaroundTaskPallet("finish", 284L);
        notes = notes + ("|" + handleTurnaroundTaskPalletRes);
        long checkTurnaroundTaskHoldErrorsRes = VTSTurnaroundTaskValidator.checkTurnaroundTaskHoldErrors(units * 2L + 3L, units * 4L + 20L);
        score += checkTurnaroundTaskHoldErrorsRes;
        long parityTurnaroundTaskRes = VTSTurnaroundTask.parityTurnaroundTask(units * 2L + 8L);
        score += parityTurnaroundTaskRes;
        String severityTurnaroundTaskManifestRes = VTSTurnaroundTaskAuditHook.severityTurnaroundTaskManifest(caseId + "-a", units * 2L + 30L, units * 4L + 12L);
        notes = notes + ("," + severityTurnaroundTaskManifestRes);
        boolean validateTurnaroundTaskMileageOkRes = VTSTurnaroundTaskValidator.validateTurnaroundTaskMileageOk(516L, 104L);
        if (validateTurnaroundTaskMileageOkRes) score += 6L;
        boolean receiveTurnaroundTaskMealAcceptsRes = VTSTurnaroundTaskHandler.receiveTurnaroundTaskMealAccepts("slotting", 316L, 248L);
        if (receiveTurnaroundTaskMealAcceptsRes) score += 9L;
        long longestStreakTurnaroundTaskGalleyRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskGalley(new ArrayList<>(List.of(units * 7L + 20L, units * 1L + 1L, units * 7L + 15L, units * 3L + 10L, units * 9L + 5L)), units * 2L + 2L);
        score += longestStreakTurnaroundTaskGalleyRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedTurnaroundTaskBalanceRes = VTSTurnaroundTask.decayedTurnaroundTaskBalance(1692L, 851L);
        score += decayedTurnaroundTaskBalanceRes;
        boolean respondTurnaroundTaskUpgradeAcceptsRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskUpgradeAccepts("finish", units * 2L + 8L, units * 3L + 6L);
        if (respondTurnaroundTaskUpgradeAcceptsRes) score += 3L;
        long bucketTurnaroundTaskRes = VTSTurnaroundTask.bucketTurnaroundTask(units * 1L + 33L, units * 1L + 30L);
        score += bucketTurnaroundTaskRes;
        String gradeTurnaroundTaskBagTreeRes = VTSTurnaroundTaskPolicy.gradeTurnaroundTaskBagTree(units * 2L + 38L, units * 7L + 20L, units * 5L + 15L);
        notes = notes + ("/" + gradeTurnaroundTaskBagTreeRes);
        boolean isDueTurnaroundTaskLoadRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskLoad(1819L, 489L, 2821L);
        if (isDueTurnaroundTaskLoadRes) score += 3L;
        long longestStreakTurnaroundTaskPushbackRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskPushback(new ArrayList<>(List.of(88L, 56L, 66L, 34L)), 1566L);
        score += longestStreakTurnaroundTaskPushbackRes;
        String viewTurnaroundTaskCabinRes = VTSTurnaroundTaskMapper.viewTurnaroundTaskCabin("", units * 9L + 23L);
        notes = notes + ("|" + viewTurnaroundTaskCabinRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeTurnaroundTaskTurnRes = VTSTurnaroundTaskPolicy.routeTurnaroundTaskTurn(1612L, 1767L, 100L);
        notes = notes + (";" + routeTurnaroundTaskTurnRes);
        double bagExcessFeeTurnaroundTaskRerouteRes = VTSTurnaroundTaskCalc.bagExcessFeeTurnaroundTaskReroute((double) units * 1.33 + 16.6, (double) units * 1.58 + 1.3, (double) units * 2.19 + 8.0, (double) units * 2.72 + 29.5);
        score += (long) bagExcessFeeTurnaroundTaskRerouteRes;
        String decideTurnaroundTaskBoardingTreeRes = VTSTurnaroundTaskPolicy.decideTurnaroundTaskBoardingTree(1214L, 1243L, 2821L);
        notes = notes + ("|" + decideTurnaroundTaskBoardingTreeRes);
        double turnBufferMinTurnaroundTaskBlockRes = VTSTurnaroundTaskCalc.turnBufferMinTurnaroundTaskBlock((double) units * 3.84 + 5.3, (double) units * 1.2 + 27.0, (double) units * 0.69 + 3.5, (double) units * 1.75 + 15.9);
        score += (long) turnBufferMinTurnaroundTaskBlockRes;
        long respondTurnaroundTaskFuelAmountRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskFuelAmount("belt", units * 2L + 9L, units * 6L + 31L);
        score += respondTurnaroundTaskFuelAmountRes;
        String screenTurnaroundTaskDeiceVerdictRes = VTSTurnaroundTaskValidator.screenTurnaroundTaskDeiceVerdict(units * 2L + 8L, units * 6L + 31L);
        notes = notes + ("/" + screenTurnaroundTaskDeiceVerdictRes);
        String wrapTurnaroundTaskDispatchRes = VTSTurnaroundTaskAdapter.wrapTurnaroundTaskDispatch("TAIL", 1411L);
        notes = notes + ("," + wrapTurnaroundTaskDispatchRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighTurnaroundTaskAgingRes = VTSTurnaroundTask.weighTurnaroundTaskAging(205L, 810L);
        score += weighTurnaroundTaskAgingRes;
        double takeoffMassKgTurnaroundTaskFareRes = VTSTurnaroundTaskCalc.takeoffMassKgTurnaroundTaskFare((double) units * 1.46 + 26.0, (double) units * 3.71 + 14.8, (double) units * 2.89 + 15.2, (double) units * 0.97 + 1.2);
        score += (long) takeoffMassKgTurnaroundTaskFareRes;
        long ladderTurnaroundTaskChargeRes = VTSTurnaroundTask.ladderTurnaroundTaskCharge(units * 9L + 15L, units * 8L + 21L);
        score += ladderTurnaroundTaskChargeRes;
        String digestTurnaroundTaskConnectRes = VTSTurnaroundTaskMapper.digestTurnaroundTaskConnect(units * 1L + 2L, "A1");
        notes = notes + ("," + digestTurnaroundTaskConnectRes);
        long batchCountTurnaroundTaskTurnRes = VTSTurnaroundTaskJob.batchCountTurnaroundTaskTurn(new ArrayList<>(List.of(68L, 28L, 73L)), 2819L);
        score += batchCountTurnaroundTaskTurnRes;
        long nextOpenDayTurnaroundTaskHangarRes = VTSTurnaroundTaskSchedule.nextOpenDayTurnaroundTaskHangar(units * 3L + 10L, new ArrayList<>(List.of(units * 8L + 11L, units * 4L + 30L, units * 6L + 26L)));
        score += nextOpenDayTurnaroundTaskHangarRes;
        String negotiateTurnaroundTaskUpliftRes = VTSTurnaroundTaskAdapter.negotiateTurnaroundTaskUplift(480L, "PAX");
        notes = notes + ("/" + negotiateTurnaroundTaskUpliftRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateTurnaroundTaskMealVerdictRes = VTSTurnaroundTaskValidator.validateTurnaroundTaskMealVerdict(1363L, 572L);
        notes = notes + ("," + validateTurnaroundTaskMealVerdictRes);
        long grantTurnaroundTaskWithinRes = VTSTurnaroundTask.grantTurnaroundTaskWithin(units * 3L + 5L, units * 6L + 15L, units * 6L + 3L);
        score += grantTurnaroundTaskWithinRes;
        long overflowCostTurnaroundTaskRes = VTSTurnaroundTask.overflowCostTurnaroundTask(2582L, 1073L);
        score += overflowCostTurnaroundTaskRes;
        long envelopeSumTurnaroundTaskDispatchRes = VTSTurnaroundTaskAdapter.envelopeSumTurnaroundTaskDispatch(new ArrayList<>(List.of(units * 9L + 34L, units * 7L + 23L, units * 9L + 14L, units * 8L + 10L)));
        score += envelopeSumTurnaroundTaskDispatchRes;
        long inspectTurnaroundTaskTaxiErrorsRes = VTSTurnaroundTaskValidator.inspectTurnaroundTaskTaxiErrors(units * 5L + 29L, units * 1L + 6L);
        score += inspectTurnaroundTaskTaxiErrorsRes;
        long freeUnitTurnaroundTaskRes = VTSTurnaroundTask.freeUnitTurnaroundTask(units * 1L + 2L, units * 9L + 4L);
        score += freeUnitTurnaroundTaskRes;
        String classifyTurnaroundTaskGateMemberRes = VTSTurnaroundTaskPolicy.classifyTurnaroundTaskGateMember(units * 5L + 20L, units * 7L + 1L, (units % 2L) == 1L);
        notes = notes + ("|" + classifyTurnaroundTaskGateMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfTurnaroundTaskLoadRes = VTSTurnaroundTaskJob.spreadOfTurnaroundTaskLoad(new ArrayList<>(List.of(units * 4L + 12L, units * 9L + 1L, units * 8L + 30L, units * 9L + 36L, units * 7L + 1L)));
        score += spreadOfTurnaroundTaskLoadRes;
        String routeTurnaroundTaskLoungeLadderRes = VTSTurnaroundTaskPolicy.routeTurnaroundTaskLoungeLadder(1088L, 1099L);
        notes = notes + (";" + routeTurnaroundTaskLoungeLadderRes);
        String gradeTurnaroundTaskLoadMemberRes = VTSTurnaroundTaskPolicy.gradeTurnaroundTaskLoadMember(units * 8L + 20L, units * 5L + 1L, (units % 2L) == 0L);
        notes = notes + ("," + gradeTurnaroundTaskLoadMemberRes);
        double takeoffMassKgTurnaroundTaskMileageRes = VTSTurnaroundTaskCalc.takeoffMassKgTurnaroundTaskMileage((double) units * 1.15 + 4.1, (double) units * 2.12 + 18.3, (double) units * 3.7 + 21.2, (double) units * 3.28 + 7.9);
        score += (long) takeoffMassKgTurnaroundTaskMileageRes;
        long longestStreakTurnaroundTaskTowRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskTow(new ArrayList<>(List.of(52L, 51L, 86L, 78L, 54L)), 2775L);
        score += longestStreakTurnaroundTaskTowRes;
        String rateTurnaroundTaskUpliftTreeRes = VTSTurnaroundTaskPolicy.rateTurnaroundTaskUpliftTree(1421L, 1216L, 2052L);
        notes = notes + ("," + rateTurnaroundTaskUpliftTreeRes);
        long decodeTurnaroundTaskSlotRes = VTSTurnaroundTaskAdapter.decodeTurnaroundTaskSlot("UPLIFT");
        score += decodeTurnaroundTaskSlotRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryTurnaroundTaskLoungeRes = VTSTurnaroundTaskMapper.summaryTurnaroundTaskLounge(units * 5L + 14L, "", units * 1L + 31L);
        notes = notes + ("|" + summaryTurnaroundTaskLoungeRes);
        long excessTurnaroundTaskMealRes = VTSTurnaroundTaskJob.excessTurnaroundTaskMeal(new ArrayList<>(List.of(70L, 31L, 25L)), 2565L);
        score += excessTurnaroundTaskMealRes;
        long dominantTurnaroundTaskLineRes = VTSTurnaroundTask.dominantTurnaroundTaskLine(new ArrayList<>(List.of(units * 4L + 34L, units * 5L + 1L, units * 3L + 20L, units * 1L + 17L, units * 8L + 40L)), new ArrayList<>(List.of(units * 5L + 3L, units * 1L + 5L, units * 3L + 36L, units * 7L + 5L, units * 2L + 22L)));
        score += dominantTurnaroundTaskLineRes;
        String routeTurnaroundTaskHangarRes = VTSTurnaroundTaskPolicy.routeTurnaroundTaskHangar(units * 9L + 25L, units * 5L + 38L, units * 2L + 23L);
        notes = notes + ("|" + routeTurnaroundTaskHangarRes);
        long longestStreakTurnaroundTaskFuelRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskFuel(new ArrayList<>(List.of(units * 1L + 11L, units * 3L + 13L, units * 9L + 2L)), units * 5L + 36L);
        score += longestStreakTurnaroundTaskFuelRes;
        long envelopeSumTurnaroundTaskTaxiRes = VTSTurnaroundTaskAdapter.envelopeSumTurnaroundTaskTaxi(new ArrayList<>(List.of(units * 8L + 16L, units * 1L + 31L, units * 2L + 39L)));
        score += envelopeSumTurnaroundTaskTaxiRes;
        String negotiateTurnaroundTaskBagRes = VTSTurnaroundTaskAdapter.negotiateTurnaroundTaskBag(2151L, "GALLEY");
        notes = notes + ("," + negotiateTurnaroundTaskBagRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveTurnaroundTaskSlotRes = VTSTurnaroundTaskHandler.receiveTurnaroundTaskSlot("finish", 1364L);
        notes = notes + (";" + receiveTurnaroundTaskSlotRes);
        long apportionTurnaroundTaskRes = VTSTurnaroundTask.apportionTurnaroundTask(556L, 1168L, 1423L);
        score += apportionTurnaroundTaskRes;
        long steppedPenaltyTurnaroundTaskRes = VTSTurnaroundTask.steppedPenaltyTurnaroundTask(1508L, 2856L);
        score += steppedPenaltyTurnaroundTaskRes;
        boolean absorbTurnaroundTaskBoardingAcceptsRes = VTSTurnaroundTaskHandler.absorbTurnaroundTaskBoardingAccepts("coupon", 652L, 2832L);
        if (absorbTurnaroundTaskBoardingAcceptsRes) score += 5L;
        String vetTurnaroundTaskGalleyVerdictRes = VTSTurnaroundTaskValidator.vetTurnaroundTaskGalleyVerdict(units * 1L + 16L, units * 6L + 13L);
        notes = notes + ("/" + vetTurnaroundTaskGalleyVerdictRes);
        long discountTurnaroundTaskRes = VTSTurnaroundTask.discountTurnaroundTask(684L, 2220L, false);
        score += discountTurnaroundTaskRes;
        String validateTurnaroundTaskBoardingVerdictRes = VTSTurnaroundTaskValidator.validateTurnaroundTaskBoardingVerdict(2832L, 91L);
        notes = notes + ("," + validateTurnaroundTaskBoardingVerdictRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitTurnaroundTaskRes = VTSTurnaroundTask.withinLimitTurnaroundTask((double) units * 2.83 + 7.7, (double) units * 3.09 + 3.9, (double) units * 3.07 + 29.8);
        if (withinLimitTurnaroundTaskRes) score += 5L;
        String routeTurnaroundTaskHoldTreeRes = VTSTurnaroundTaskPolicy.routeTurnaroundTaskHoldTree(1459L, 323L, 2400L);
        notes = notes + ("|" + routeTurnaroundTaskHoldTreeRes);
        long decodeTurnaroundTaskCabinRes = VTSTurnaroundTaskAdapter.decodeTurnaroundTaskCabin("DISPATCH");
        score += decodeTurnaroundTaskCabinRes;
        long locateTurnaroundTaskTwinRes = VTSTurnaroundTask.locateTurnaroundTaskTwin(new ArrayList<>(List.of(units * 1L + 19L, units * 4L + 5L, units * 6L + 29L)), units * 8L + 3L, units * 4L + 30L);
        score += locateTurnaroundTaskTwinRes;
        String digestTurnaroundTaskGalleyRes = VTSTurnaroundTaskMapper.digestTurnaroundTaskGalley(units * 3L + 25L, "B2", units * 4L + 22L);
        notes = notes + (";" + digestTurnaroundTaskGalleyRes);
        List<Long> rationTurnaroundTaskRes = VTSTurnaroundTask.rationTurnaroundTask(new ArrayList<>(List.of(14L, 5L, 57L, 54L)), 2983L);
        score += rationTurnaroundTaskRes.size();
        boolean checkTurnaroundTaskUpliftRes = VTSTurnaroundTaskValidator.checkTurnaroundTaskUplift(48L, 416L);
        if (checkTurnaroundTaskUpliftRes) score += 3L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueTurnaroundTaskSlottingPaxRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskSlottingPax(units * 3L + 31L, units * 5L + 35L, units * 1L + 18L);
        if (isDueTurnaroundTaskSlottingPaxRes) score += 9L;
        long screenTurnaroundTaskSlotMaskRes = VTSTurnaroundTaskValidator.screenTurnaroundTaskSlotMask(units * 6L + 2L, units * 3L + 28L);
        score += screenTurnaroundTaskSlotMaskRes;
        long inspectTurnaroundTaskHoldErrorsRes = VTSTurnaroundTaskValidator.inspectTurnaroundTaskHoldErrors(units * 9L + 10L, units * 1L + 17L);
        score += inspectTurnaroundTaskHoldErrorsRes;
        boolean isEligibleTurnaroundTaskRes = VTSTurnaroundTask.isEligibleTurnaroundTask(units * 9L + 21L, units * 9L + 10L, units * 7L + 1L);
        if (isEligibleTurnaroundTaskRes) score += 1L;
        String inspectTurnaroundTaskBeltVerdictRes = VTSTurnaroundTaskValidator.inspectTurnaroundTaskBeltVerdict(2904L, 2753L);
        notes = notes + ("/" + inspectTurnaroundTaskBeltVerdictRes);
        String reactTurnaroundTaskStandStrictRes = VTSTurnaroundTaskHandler.reactTurnaroundTaskStandStrict("start", 2196L, 12L);
        notes = notes + ("/" + reactTurnaroundTaskStandStrictRes);
        String severityTurnaroundTaskLoadRes = VTSTurnaroundTaskAuditHook.severityTurnaroundTaskLoad(caseId + "-a", units * 6L + 34L, units * 9L + 10L);
        notes = notes + ("," + severityTurnaroundTaskLoadRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverTurnaroundTaskRes = VTSTurnaroundTask.carryOverTurnaroundTask(887L, 949L, 2704L);
        score += carryOverTurnaroundTaskRes;
        String gaugeTurnaroundTaskFillRes = VTSTurnaroundTask.gaugeTurnaroundTaskFill(units * 3L + 29L, units * 3L + 34L);
        notes = notes + ("/" + gaugeTurnaroundTaskFillRes);
        long fairShareTurnaroundTaskRes = VTSTurnaroundTask.fairShareTurnaroundTask(2653L, 1049L);
        score += fairShareTurnaroundTaskRes;
        double crewDutyHoursTurnaroundTaskUpliftRes = VTSTurnaroundTaskCalc.crewDutyHoursTurnaroundTaskUplift((double) units * 3.82 + 25.9, (double) units * 3.82 + 19.3, (double) units * 2.71 + 10.7);
        score += (long) crewDutyHoursTurnaroundTaskUpliftRes;
        String settledStateTurnaroundTaskRes = VTSTurnaroundTask.settledStateTurnaroundTask(new ArrayList<>(List.of(units * 7L + 27L, units * 3L + 40L, units * 8L + 25L, units * 4L + 35L, units * 7L + 25L)));
        notes = notes + ("|" + settledStateTurnaroundTaskRes);
        long luhnTurnaroundTaskReferenceRes = VTSTurnaroundTask.luhnTurnaroundTaskReference(963L);
        score += luhnTurnaroundTaskReferenceRes;
        String snapshotTurnaroundTaskStandRes = VTSTurnaroundTaskMapper.snapshotTurnaroundTaskStand(units * 6L + 2L, units * 3L + 19L, "");
        notes = notes + ("/" + snapshotTurnaroundTaskStandRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateTurnaroundTaskMealRes = VTSTurnaroundTaskAdapter.negotiateTurnaroundTaskMeal(1125L, "DISPATCH");
        notes = notes + ("|" + negotiateTurnaroundTaskMealRes);
        String respondTurnaroundTaskHangarRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskHangar("pallet", 692L);
        notes = notes + ("|" + respondTurnaroundTaskHangarRes);
        long sampledSumTurnaroundTaskBeltRes = VTSTurnaroundTaskJob.sampledSumTurnaroundTaskBelt(new ArrayList<>(List.of(units * 4L + 15L, units * 8L + 29L, units * 1L + 13L, units * 5L + 38L, units * 1L + 29L)));
        score += sampledSumTurnaroundTaskBeltRes;
        String classifyTurnaroundTaskFuelPaxRes = VTSTurnaroundTaskPolicy.classifyTurnaroundTaskFuelPax(units * 1L + 33L, units * 8L + 7L, units * 5L + 2L);
        notes = notes + (";" + classifyTurnaroundTaskFuelPaxRes);
        double delayCompensationTurnaroundTaskTurnRes = VTSTurnaroundTaskCalc.delayCompensationTurnaroundTaskTurn((double) units * 3.89 + 22.5, (double) units * 2.36 + 10.2, (double) units * 1.56 + 26.5, (double) units * 2.46 + 15.7, (double) units * 0.74 + 15.0);
        score += (long) delayCompensationTurnaroundTaskTurnRes;
        long missedRunsTurnaroundTaskManifestRes = VTSTurnaroundTaskSchedule.missedRunsTurnaroundTaskManifest(158L, 2050L);
        score += missedRunsTurnaroundTaskManifestRes;
        String auditTurnaroundTaskCargoRes = VTSTurnaroundTaskAuditHook.auditTurnaroundTaskCargo("desk", "desk", 2660L, 1820L);
        notes = notes + (";" + auditTurnaroundTaskCargoRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailTurnaroundTaskCargoRes = VTSTurnaroundTaskAuditHook.trailTurnaroundTaskCargo("batch", "ops", 390L, 2388L);
        notes = notes + ("|" + trailTurnaroundTaskCargoRes);
        long staggerTurnaroundTaskRes = VTSTurnaroundTask.staggerTurnaroundTask(2719L, 1394L, 2328L);
        score += staggerTurnaroundTaskRes;
        boolean isDueTurnaroundTaskPushbackRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskPushback(units * 9L + 13L, units * 4L + 27L, units * 7L + 5L);
        if (isDueTurnaroundTaskPushbackRes) score += 3L;
        String exportTurnaroundTaskRampRes = VTSTurnaroundTaskMapper.exportTurnaroundTaskRamp(units * 5L + 39L, units * 4L + 27L);
        notes = notes + ("|" + exportTurnaroundTaskRampRes);
        long approvalForTurnaroundTaskRes = VTSTurnaroundTask.approvalForTurnaroundTask(units * 3L + 10L, units * 2L + 2L);
        score += approvalForTurnaroundTaskRes;
        long receiveTurnaroundTaskPushbackWeightRes = VTSTurnaroundTaskHandler.receiveTurnaroundTaskPushbackWeight("mileage", units * 3L + 22L, units * 5L + 34L);
        score += receiveTurnaroundTaskPushbackWeightRes;
        String stampTurnaroundTaskPushbackRes = VTSTurnaroundTaskAuditHook.stampTurnaroundTaskPushback(caseId + "-a", caseId + "-a", units * 4L + 25L, units * 6L + 14L);
        notes = notes + (";" + stampTurnaroundTaskPushbackRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueTurnaroundTaskWeatherRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskWeather(units * 8L + 33L, units * 8L + 35L, units * 7L + 29L);
        if (isDueTurnaroundTaskWeatherRes) score += 7L;
        long collapseRepeatsTurnaroundTaskUpliftRes = VTSTurnaroundTaskJob.collapseRepeatsTurnaroundTaskUplift(new ArrayList<>(List.of(units * 1L + 2L, units * 4L + 36L, units * 3L + 14L)));
        score += collapseRepeatsTurnaroundTaskUpliftRes;
        long sampledSumTurnaroundTaskLoadRes = VTSTurnaroundTaskJob.sampledSumTurnaroundTaskLoad(new ArrayList<>(List.of(units * 5L + 31L, units * 9L + 26L, units * 4L + 5L, units * 6L + 16L, units * 1L + 20L)));
        score += sampledSumTurnaroundTaskLoadRes;
        String negotiateTurnaroundTaskLoungeRes = VTSTurnaroundTaskAdapter.negotiateTurnaroundTaskLounge(1090L, "PALLET");
        notes = notes + (";" + negotiateTurnaroundTaskLoungeRes);
        long nextOpenDayTurnaroundTaskTurnRes = VTSTurnaroundTaskSchedule.nextOpenDayTurnaroundTaskTurn(1257L, new ArrayList<>(List.of(84L, 76L, 40L)));
        score += nextOpenDayTurnaroundTaskTurnRes;
        String auditTurnaroundTaskHangarRes = VTSTurnaroundTaskAuditHook.auditTurnaroundTaskHangar(caseId + "-c", caseId + "-a", units * 1L + 11L, units * 8L + 22L);
        notes = notes + ("|" + auditTurnaroundTaskHangarRes);
        long nextRunTurnaroundTaskPalletRes = VTSTurnaroundTaskSchedule.nextRunTurnaroundTaskPallet(units * 3L + 37L);
        score += nextRunTurnaroundTaskPalletRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageTurnaroundTaskWeightedRes = VTSTurnaroundTask.averageTurnaroundTaskWeighted(new ArrayList<>(List.of(5L, 76L, 69L)), new ArrayList<>(List.of(71L, 19L, 90L)));
        score += averageTurnaroundTaskWeightedRes;
        long tallyTurnaroundTaskRerouteWeightRes = VTSTurnaroundTask.tallyTurnaroundTaskRerouteWeight(2626L);
        score += tallyTurnaroundTaskRerouteWeightRes;
        String exportTurnaroundTaskConnectRes = VTSTurnaroundTaskMapper.exportTurnaroundTaskConnect("A1", units * 5L + 25L, units * 2L + 29L);
        notes = notes + ("|" + exportTurnaroundTaskConnectRes);
        String negotiateTurnaroundTaskPalletRes = VTSTurnaroundTaskAdapter.negotiateTurnaroundTaskPallet(2999L, "TURN");
        notes = notes + ("/" + negotiateTurnaroundTaskPalletRes);
        boolean isDueTurnaroundTaskSlottingRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskSlotting(units * 3L + 31L, units * 5L + 36L, units * 1L + 31L);
        if (isDueTurnaroundTaskSlottingRes) score += 9L;
        String judgeTurnaroundTaskHoldMemberRes = VTSTurnaroundTaskPolicy.judgeTurnaroundTaskHoldMember(1853L, 122L, false);
        notes = notes + (";" + judgeTurnaroundTaskHoldMemberRes);
        long ageTurnaroundTaskRes = VTSTurnaroundTask.ageTurnaroundTask(units * 3L + 14L, units * 8L + 17L);
        score += ageTurnaroundTaskRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursTurnaroundTaskRerouteRes = VTSTurnaroundTaskCalc.crewDutyHoursTurnaroundTaskReroute((double) units * 1.73 + 5.9, (double) units * 3.15 + 21.5, (double) units * 2.16 + 3.5);
        score += (long) crewDutyHoursTurnaroundTaskRerouteRes;
        String classifyTurnaroundTaskFuelRes = VTSTurnaroundTaskPolicy.classifyTurnaroundTaskFuel(503L, 723L, 2108L);
        notes = notes + ("/" + classifyTurnaroundTaskFuelRes);
        long longestStreakTurnaroundTaskRerouteRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskReroute(new ArrayList<>(List.of(units * 6L + 21L, units * 2L + 28L, units * 8L + 14L, units * 6L + 10L)), units * 1L + 1L);
        score += longestStreakTurnaroundTaskRerouteRes;
        long delayTurnaroundTaskRetryRes = VTSTurnaroundTask.delayTurnaroundTaskRetry(273L, 1822L, 950L);
        score += delayTurnaroundTaskRetryRes;
        String gradeTurnaroundTaskDispatchRes = VTSTurnaroundTaskPolicy.gradeTurnaroundTaskDispatch(1792L, 1165L, 1735L);
        notes = notes + ("," + gradeTurnaroundTaskDispatchRes);
        long decodeTurnaroundTaskMileageRes = VTSTurnaroundTaskAdapter.decodeTurnaroundTaskMileage("BLOCK");
        score += decodeTurnaroundTaskMileageRes;
        String severityTurnaroundTaskCouponRes = VTSTurnaroundTaskAuditHook.severityTurnaroundTaskCoupon("desk", 1509L, 95L);
        notes = notes + ("/" + severityTurnaroundTaskCouponRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondTurnaroundTaskTowAcceptsRes = VTSTurnaroundTaskHandler.respondTurnaroundTaskTowAccepts("start", units * 8L + 33L, units * 9L + 22L);
        if (respondTurnaroundTaskTowAcceptsRes) score += 5L;
        long weighTurnaroundTaskPriorityRes = VTSTurnaroundTask.weighTurnaroundTaskPriority(1859L, 2916L, 2978L, false);
        score += weighTurnaroundTaskPriorityRes;
        long reactTurnaroundTaskApronWeightRes = VTSTurnaroundTaskHandler.reactTurnaroundTaskApronWeight("skip", units * 2L + 33L, units * 2L + 6L);
        score += reactTurnaroundTaskApronWeightRes;
        long longestStreakTurnaroundTaskWeatherRes = VTSTurnaroundTaskJob.longestStreakTurnaroundTaskWeather(new ArrayList<>(List.of(3L, 43L, 16L, 67L, 45L)), 1837L);
        score += longestStreakTurnaroundTaskWeatherRes;
        boolean isDueTurnaroundTaskConnectRes = VTSTurnaroundTaskSchedule.isDueTurnaroundTaskConnect(455L, 857L, 875L);
        if (isDueTurnaroundTaskConnectRes) score += 3L;
        String windowNowTurnaroundTaskTowRes = VTSTurnaroundTaskSchedule.windowNowTurnaroundTaskTow(2668L, 1448L);
        notes = notes + ("|" + windowNowTurnaroundTaskTowRes);
        long countOverTurnaroundTaskRes = VTSTurnaroundTask.countOverTurnaroundTask(new ArrayList<>(List.of(units * 1L + 29L, units * 7L + 11L, units * 2L + 16L, units * 4L + 23L, units * 9L + 10L)), units * 9L + 10L);
        score += countOverTurnaroundTaskRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeTurnaroundTaskBlockRes = VTSTurnaroundTaskAdapter.decodeTurnaroundTaskBlock("PAX");
        score += decodeTurnaroundTaskBlockRes;
        long excessTurnaroundTaskHoldRes = VTSTurnaroundTaskJob.excessTurnaroundTaskHold(new ArrayList<>(List.of(63L, 25L, 22L, 9L, 51L)), 1468L);
        score += excessTurnaroundTaskHoldRes;
        String summaryTurnaroundTaskApronRes = VTSTurnaroundTaskMapper.summaryTurnaroundTaskApron(units * 9L + 14L, "B2");
        notes = notes + ("/" + summaryTurnaroundTaskApronRes);
        long excessTurnaroundTaskMileageRes = VTSTurnaroundTaskJob.excessTurnaroundTaskMileage(new ArrayList<>(List.of(14L, 45L, 3L)), 2131L);
        score += excessTurnaroundTaskMileageRes;
        long nearestTurnaroundTaskPointRes = VTSTurnaroundTask.nearestTurnaroundTaskPoint(1824L, new ArrayList<>(List.of(21L, 87L, 81L, 52L, 19L)));
        score += nearestTurnaroundTaskPointRes;
        long envelopeSumTurnaroundTaskGalleyRes = VTSTurnaroundTaskAdapter.envelopeSumTurnaroundTaskGalley(new ArrayList<>(List.of(units * 6L + 23L, units * 8L + 4L, units * 6L + 5L)));
        score += envelopeSumTurnaroundTaskGalleyRes;
        String labelTurnaroundTaskLoungeRes = VTSTurnaroundTaskMapper.labelTurnaroundTaskLounge(units * 5L + 6L, units * 9L + 17L);
        notes = notes + ("," + labelTurnaroundTaskLoungeRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // TurnaroundTask review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgTurnaroundTaskSectorRes = VTSTurnaroundTaskCalc.tripFuelKgTurnaroundTaskSector((double) units * 2.65 + 5.6, (double) units * 0.87 + 17.5, (double) units * 1.55 + 22.8, (double) units * 1.13 + 10.7);
        score += (long) tripFuelKgTurnaroundTaskSectorRes;
        long vetTurnaroundTaskDispatchMaskRes = VTSTurnaroundTaskValidator.vetTurnaroundTaskDispatchMask(units * 4L + 5L, units * 2L + 21L);
        score += vetTurnaroundTaskDispatchMaskRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewTurnaroundTask(String caseId, long units) {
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
