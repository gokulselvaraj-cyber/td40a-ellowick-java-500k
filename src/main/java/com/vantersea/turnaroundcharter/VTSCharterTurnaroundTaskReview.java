package com.vantersea.turnaroundcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterTurnaroundTask: runs every rule and layer of the entity in steps. */
public final class VTSCharterTurnaroundTaskReview {
    private VTSCharterTurnaroundTaskReview() {}

    // CharterTurnaroundTask review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterTurnaroundTaskApronAmountRes = VTSCharterTurnaroundTaskHandler.reactCharterTurnaroundTaskApronAmount("finish", 2478L, 2150L);
        score += reactCharterTurnaroundTaskApronAmountRes;
        long sampledSumCharterTurnaroundTaskPaxRes = VTSCharterTurnaroundTaskJob.sampledSumCharterTurnaroundTaskPax(new ArrayList<>(List.of(units * 2L + 24L, units * 8L + 40L, units * 8L + 38L)));
        score += sampledSumCharterTurnaroundTaskPaxRes;
        long excessCharterTurnaroundTaskApronRes = VTSCharterTurnaroundTaskJob.excessCharterTurnaroundTaskApron(new ArrayList<>(List.of(85L, 89L, 63L, 60L, 15L)), 1623L);
        score += excessCharterTurnaroundTaskApronRes;
        long sampledSumCharterTurnaroundTaskGalleyRes = VTSCharterTurnaroundTaskJob.sampledSumCharterTurnaroundTaskGalley(new ArrayList<>(List.of(units * 3L + 23L, units * 5L + 2L, units * 9L + 36L, units * 9L + 4L)));
        score += sampledSumCharterTurnaroundTaskGalleyRes;
        String respondCharterTurnaroundTaskHoldStrictRes = VTSCharterTurnaroundTaskHandler.respondCharterTurnaroundTaskHoldStrict("finish", 543L, 10L);
        notes = notes + ("/" + respondCharterTurnaroundTaskHoldStrictRes);
        boolean validateCharterTurnaroundTaskDispatchOkRes = VTSCharterTurnaroundTaskValidator.validateCharterTurnaroundTaskDispatchOk(2754L, 747L);
        if (validateCharterTurnaroundTaskDispatchOkRes) score += 4L;
        double turnBufferMinCharterTurnaroundTaskCabinRes = VTSCharterTurnaroundTaskCalc.turnBufferMinCharterTurnaroundTaskCabin((double) units * 3.68 + 28.8, (double) units * 2.19 + 9.4, (double) units * 1.17 + 26.6, (double) units * 3.48 + 20.2);
        score += (long) turnBufferMinCharterTurnaroundTaskCabinRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterTurnaroundTaskCouponLadderRes = VTSCharterTurnaroundTaskPolicy.rateCharterTurnaroundTaskCouponLadder(units * 4L + 8L, units * 2L + 21L);
        notes = notes + ("," + rateCharterTurnaroundTaskCouponLadderRes);
        long nextRunCharterTurnaroundTaskGateRes = VTSCharterTurnaroundTaskSchedule.nextRunCharterTurnaroundTaskGate(2102L);
        score += nextRunCharterTurnaroundTaskGateRes;
        List<Long> tallyBandsCharterTurnaroundTaskFuelRes = VTSCharterTurnaroundTaskJob.tallyBandsCharterTurnaroundTaskFuel(new ArrayList<>(List.of(units * 4L + 13L, units * 9L + 18L, units * 8L + 19L, units * 6L + 37L)));
        score += tallyBandsCharterTurnaroundTaskFuelRes.size();
        long carryOverCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.carryOverCharterTurnaroundTask(1500L, 1466L, 154L);
        score += carryOverCharterTurnaroundTaskRes;
        String gradeCharterTurnaroundTaskApronScoreRes = VTSCharterTurnaroundTaskPolicy.gradeCharterTurnaroundTaskApronScore(units * 2L + 37L, units * 1L + 31L, units * 8L + 25L);
        notes = notes + (";" + gradeCharterTurnaroundTaskApronScoreRes);
        long windowCharterTurnaroundTaskMeanRes = VTSCharterTurnaroundTask.windowCharterTurnaroundTaskMean(new ArrayList<>(List.of(24L, 50L, 72L, 17L, 23L)), 1299L);
        score += windowCharterTurnaroundTaskMeanRes;
        long steppedPenaltyCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.steppedPenaltyCharterTurnaroundTask(2719L, 786L);
        score += steppedPenaltyCharterTurnaroundTaskRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterTurnaroundTaskCargoRes = VTSCharterTurnaroundTaskSchedule.isDueCharterTurnaroundTaskCargo(1118L, 1076L, 765L);
        if (isDueCharterTurnaroundTaskCargoRes) score += 3L;
        String auditCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.auditCharterTurnaroundTask("agent", "batch", 731L, 973L);
        notes = notes + ("|" + auditCharterTurnaroundTaskRes);
        long receiveCharterTurnaroundTaskRampWeightRes = VTSCharterTurnaroundTaskHandler.receiveCharterTurnaroundTaskRampWeight("start", 2796L, 2888L);
        score += receiveCharterTurnaroundTaskRampWeightRes;
        boolean isDueCharterTurnaroundTaskBagRes = VTSCharterTurnaroundTaskSchedule.isDueCharterTurnaroundTaskBag(2518L, 1730L, 1088L);
        if (isDueCharterTurnaroundTaskBagRes) score += 8L;
        String gradeCharterTurnaroundTaskTaxiLadderRes = VTSCharterTurnaroundTaskPolicy.gradeCharterTurnaroundTaskTaxiLadder(1563L, 1754L);
        notes = notes + ("," + gradeCharterTurnaroundTaskTaxiLadderRes);
        String calendarCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.calendarCharterTurnaroundTask(1213L, 6L);
        notes = notes + ("|" + calendarCharterTurnaroundTaskRes);
        List<Long> tallyBandsCharterTurnaroundTaskTurnRes = VTSCharterTurnaroundTaskJob.tallyBandsCharterTurnaroundTaskTurn(new ArrayList<>(List.of(units * 5L + 23L, units * 6L + 9L, units * 7L + 27L)));
        score += tallyBandsCharterTurnaroundTaskTurnRes.size();
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCharterTurnaroundTaskReferenceRes = VTSCharterTurnaroundTask.luhnCharterTurnaroundTaskReference(units * 7L + 7L);
        score += luhnCharterTurnaroundTaskReferenceRes;
        String settledStateCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.settledStateCharterTurnaroundTask(new ArrayList<>(List.of(units * 2L + 33L, units * 7L + 4L, units * 4L + 5L, units * 9L + 10L, units * 7L + 9L)));
        notes = notes + ("," + settledStateCharterTurnaroundTaskRes);
        boolean reactCharterTurnaroundTaskConnectAcceptsRes = VTSCharterTurnaroundTaskHandler.reactCharterTurnaroundTaskConnectAccepts("start", units * 8L + 7L, units * 9L + 23L);
        if (reactCharterTurnaroundTaskConnectAcceptsRes) score += 1L;
        long envelopeSumCharterTurnaroundTaskManifestRes = VTSCharterTurnaroundTaskAdapter.envelopeSumCharterTurnaroundTaskManifest(new ArrayList<>(List.of(86L, 62L, 84L, 37L)));
        score += envelopeSumCharterTurnaroundTaskManifestRes;
        boolean receiveCharterTurnaroundTaskBeltAcceptsRes = VTSCharterTurnaroundTaskHandler.receiveCharterTurnaroundTaskBeltAccepts("finish", 638L, 1992L);
        if (receiveCharterTurnaroundTaskBeltAcceptsRes) score += 3L;
        double yieldPerMileCharterTurnaroundTaskTowRes = VTSCharterTurnaroundTaskCalc.yieldPerMileCharterTurnaroundTaskTow((double) units * 0.82 + 12.0, (double) units * 2.72 + 20.7);
        score += (long) yieldPerMileCharterTurnaroundTaskTowRes;
        long ladderCharterTurnaroundTaskChargeRes = VTSCharterTurnaroundTask.ladderCharterTurnaroundTaskCharge(1588L, 568L);
        score += ladderCharterTurnaroundTaskChargeRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.countSwitchesCharterTurnaroundTask(new ArrayList<>(List.of(units * 1L + 20L, units * 9L + 4L, units * 3L + 25L, units * 7L + 40L, units * 9L + 25L)));
        score += countSwitchesCharterTurnaroundTaskRes;
        String labelCharterTurnaroundTaskHangarRes = VTSCharterTurnaroundTaskMapper.labelCharterTurnaroundTaskHangar("A1", units * 8L + 28L);
        notes = notes + (";" + labelCharterTurnaroundTaskHangarRes);
        String summaryCharterTurnaroundTaskCrewRes = VTSCharterTurnaroundTaskMapper.summaryCharterTurnaroundTaskCrew("", units * 3L + 27L);
        notes = notes + ("/" + summaryCharterTurnaroundTaskCrewRes);
        String slotForCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.slotForCharterTurnaroundTask(units * 7L + 18L, units * 6L + 23L);
        notes = notes + ("/" + slotForCharterTurnaroundTaskRes);
        long discountCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.discountCharterTurnaroundTask(1422L, 918L, true);
        score += discountCharterTurnaroundTaskRes;
        long envelopeSumCharterTurnaroundTaskBoardingRes = VTSCharterTurnaroundTaskAdapter.envelopeSumCharterTurnaroundTaskBoarding(new ArrayList<>(List.of(42L, 22L, 6L)));
        score += envelopeSumCharterTurnaroundTaskBoardingRes;
        long batchCountCharterTurnaroundTaskHoldRes = VTSCharterTurnaroundTaskJob.batchCountCharterTurnaroundTaskHold(new ArrayList<>(List.of(61L, 42L, 9L, 1L, 15L)), 2433L);
        score += batchCountCharterTurnaroundTaskHoldRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterTurnaroundTaskApronWeightRes = VTSCharterTurnaroundTaskHandler.reactCharterTurnaroundTaskApronWeight("start", units * 3L + 4L, units * 2L + 23L);
        score += reactCharterTurnaroundTaskApronWeightRes;
        String auditCharterTurnaroundTaskSectorRes = VTSCharterTurnaroundTaskAuditHook.auditCharterTurnaroundTaskSector("desk", "agent", 1408L, 2994L);
        notes = notes + ("," + auditCharterTurnaroundTaskSectorRes);
        String snapshotCharterTurnaroundTaskTaxiRes = VTSCharterTurnaroundTaskMapper.snapshotCharterTurnaroundTaskTaxi(units * 9L + 25L, units * 2L + 35L, "A1");
        notes = notes + (";" + snapshotCharterTurnaroundTaskTaxiRes);
        double crewDutyHoursCharterTurnaroundTaskBagRes = VTSCharterTurnaroundTaskCalc.crewDutyHoursCharterTurnaroundTaskBag((double) units * 3.71 + 15.5, (double) units * 1.44 + 10.0, (double) units * 1.41 + 13.0);
        score += (long) crewDutyHoursCharterTurnaroundTaskBagRes;
        long handleCharterTurnaroundTaskSlotWeightRes = VTSCharterTurnaroundTaskHandler.handleCharterTurnaroundTaskSlotWeight("finish", 2197L, 196L);
        score += handleCharterTurnaroundTaskSlotWeightRes;
        long reconcileCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.reconcileCharterTurnaroundTask(new ArrayList<>(List.of(38L, 82L, 88L, 32L, 45L)), new ArrayList<>(List.of(63L, 25L, 56L)), 829L);
        score += reconcileCharterTurnaroundTaskRes;
        String severityCharterTurnaroundTaskBlockRes = VTSCharterTurnaroundTaskAuditHook.severityCharterTurnaroundTaskBlock(caseId + "-c", units * 2L + 34L, units * 2L + 40L);
        notes = notes + ("," + severityCharterTurnaroundTaskBlockRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterTurnaroundTaskRampRes = VTSCharterTurnaroundTaskCalc.loadFactorPctCharterTurnaroundTaskRamp((double) units * 1.63 + 20.3, (double) units * 2.6 + 24.7);
        score += (long) loadFactorPctCharterTurnaroundTaskRampRes;
        long decodeCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskAdapter.decodeCharterTurnaroundTaskBelt("REROUTE");
        score += decodeCharterTurnaroundTaskBeltRes;
        long unmatchedCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.unmatchedCharterTurnaroundTask(new ArrayList<>(List.of(50L, 82L, 34L, 62L)), new ArrayList<>(List.of(16L, 42L, 61L, 60L, 27L)), 2334L);
        score += unmatchedCharterTurnaroundTaskRes;
        String summaryCharterTurnaroundTaskSlotRes = VTSCharterTurnaroundTaskMapper.summaryCharterTurnaroundTaskSlot(units * 1L + 11L, units * 2L + 27L);
        notes = notes + (";" + summaryCharterTurnaroundTaskSlotRes);
        String vetCharterTurnaroundTaskRampVerdictRes = VTSCharterTurnaroundTaskValidator.vetCharterTurnaroundTaskRampVerdict(838L, 515L);
        notes = notes + ("|" + vetCharterTurnaroundTaskRampVerdictRes);
        String classifyCharterTurnaroundTaskHangarScoreRes = VTSCharterTurnaroundTaskPolicy.classifyCharterTurnaroundTaskHangarScore(1773L, 2470L, 2171L);
        notes = notes + ("," + classifyCharterTurnaroundTaskHangarScoreRes);
        String classifyCharterTurnaroundTaskCabinLadderRes = VTSCharterTurnaroundTaskPolicy.classifyCharterTurnaroundTaskCabinLadder(2684L, 2586L);
        notes = notes + ("/" + classifyCharterTurnaroundTaskCabinLadderRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterTurnaroundTaskPushbackRes = VTSCharterTurnaroundTaskJob.spreadOfCharterTurnaroundTaskPushback(new ArrayList<>(List.of(units * 6L + 19L, units * 6L + 40L, units * 6L + 31L, units * 7L + 36L)));
        score += spreadOfCharterTurnaroundTaskPushbackRes;
        List<Long> tallyBandsCharterTurnaroundTaskPalletRes = VTSCharterTurnaroundTaskJob.tallyBandsCharterTurnaroundTaskPallet(new ArrayList<>(List.of(units * 3L + 34L, units * 6L + 18L, units * 7L + 10L, units * 4L + 37L, units * 2L + 6L)));
        score += tallyBandsCharterTurnaroundTaskPalletRes.size();
        long missedRunsCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskSchedule.missedRunsCharterTurnaroundTaskBelt(units * 7L + 29L, units * 8L + 11L);
        score += missedRunsCharterTurnaroundTaskBeltRes;
        boolean withinLimitCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.withinLimitCharterTurnaroundTask((double) units * 1.5 + 10.6, (double) units * 1.98 + 12.5, (double) units * 1.7 + 26.8);
        if (withinLimitCharterTurnaroundTaskRes) score += 1L;
        double reserveFuelKgCharterTurnaroundTaskCargoRes = VTSCharterTurnaroundTaskCalc.reserveFuelKgCharterTurnaroundTaskCargo((double) units * 0.7 + 25.0, (double) units * 0.95 + 27.8, (double) units * 1.7 + 7.0);
        score += (long) reserveFuelKgCharterTurnaroundTaskCargoRes;
        String decideCharterTurnaroundTaskBlockMemberRes = VTSCharterTurnaroundTaskPolicy.decideCharterTurnaroundTaskBlockMember(units * 3L + 33L, units * 9L + 36L, (units % 2L) == 1L);
        notes = notes + ("/" + decideCharterTurnaroundTaskBlockMemberRes);
        long sampledSumCharterTurnaroundTaskCabinRes = VTSCharterTurnaroundTaskJob.sampledSumCharterTurnaroundTaskCabin(new ArrayList<>(List.of(31L, 32L, 20L, 5L, 35L)));
        score += sampledSumCharterTurnaroundTaskCabinRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterTurnaroundTaskSectorRes = VTSCharterTurnaroundTaskCalc.loadFactorPctCharterTurnaroundTaskSector((double) units * 1.74 + 22.9, (double) units * 2.6 + 2.3);
        score += (long) loadFactorPctCharterTurnaroundTaskSectorRes;
        long nearestCharterTurnaroundTaskPointRes = VTSCharterTurnaroundTask.nearestCharterTurnaroundTaskPoint(units * 9L + 12L, new ArrayList<>(List.of(units * 6L + 16L, units * 7L + 26L, units * 9L + 37L, units * 6L + 14L)));
        score += nearestCharterTurnaroundTaskPointRes;
        String hysteresisCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.hysteresisCharterTurnaroundTask(359L, "desk");
        notes = notes + (";" + hysteresisCharterTurnaroundTaskRes);
        long screenCharterTurnaroundTaskCabinMaskRes = VTSCharterTurnaroundTaskValidator.screenCharterTurnaroundTaskCabinMask(2878L, 2343L);
        score += screenCharterTurnaroundTaskCabinMaskRes;
        long interpolateCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.interpolateCharterTurnaroundTask(units * 7L + 40L);
        score += interpolateCharterTurnaroundTaskRes;
        long handleCharterTurnaroundTaskPaxWeightRes = VTSCharterTurnaroundTaskHandler.handleCharterTurnaroundTaskPaxWeight("unknown", 2189L, 2302L);
        score += handleCharterTurnaroundTaskPaxWeightRes;
        long averageCharterTurnaroundTaskWeightedRes = VTSCharterTurnaroundTask.averageCharterTurnaroundTaskWeighted(new ArrayList<>(List.of(43L, 15L, 5L, 19L, 24L)), new ArrayList<>(List.of(87L, 39L, 58L, 23L)));
        score += averageCharterTurnaroundTaskWeightedRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterTurnaroundTaskCargoRes = VTSCharterTurnaroundTaskSchedule.nextRunCharterTurnaroundTaskCargo(units * 4L + 37L);
        score += nextRunCharterTurnaroundTaskCargoRes;
        long sampledSumCharterTurnaroundTaskGalleyMileageRes = VTSCharterTurnaroundTaskJob.sampledSumCharterTurnaroundTaskGalleyMileage(new ArrayList<>(List.of(units * 3L + 14L, units * 8L + 3L, units * 2L + 23L)));
        score += sampledSumCharterTurnaroundTaskGalleyMileageRes;
        boolean respondCharterTurnaroundTaskApronAcceptsRes = VTSCharterTurnaroundTaskHandler.respondCharterTurnaroundTaskApronAccepts("boarding", 1597L, 1100L);
        if (respondCharterTurnaroundTaskApronAcceptsRes) score += 4L;
        String encodeCharterTurnaroundTaskHoldRes = VTSCharterTurnaroundTaskAdapter.encodeCharterTurnaroundTaskHold(1453L);
        notes = notes + ("|" + encodeCharterTurnaroundTaskHoldRes);
        String encodeCharterTurnaroundTaskGalleyRes = VTSCharterTurnaroundTaskAdapter.encodeCharterTurnaroundTaskGalley(1044L);
        notes = notes + ("|" + encodeCharterTurnaroundTaskGalleyRes);
        String decideCharterTurnaroundTaskUpliftTreeRes = VTSCharterTurnaroundTaskPolicy.decideCharterTurnaroundTaskUpliftTree(units * 8L + 28L, units * 1L + 16L, units * 9L + 30L);
        notes = notes + ("/" + decideCharterTurnaroundTaskUpliftTreeRes);
        long routeApprovalCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.routeApprovalCharterTurnaroundTask(units * 7L + 34L, units * 6L + 26L);
        score += routeApprovalCharterTurnaroundTaskRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterTurnaroundTaskSlottingMemberRes = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskSlottingMember(764L, 2717L, true);
        notes = notes + ("," + routeCharterTurnaroundTaskSlottingMemberRes);
        double crewDutyHoursCharterTurnaroundTaskBagHangarRes = VTSCharterTurnaroundTaskCalc.crewDutyHoursCharterTurnaroundTaskBagHangar((double) units * 3.18 + 22.5, (double) units * 0.6 + 16.9, (double) units * 3.91 + 21.4);
        score += (long) crewDutyHoursCharterTurnaroundTaskBagHangarRes;
        String windowNowCharterTurnaroundTaskBagRes = VTSCharterTurnaroundTaskSchedule.windowNowCharterTurnaroundTaskBag(665L, 861L);
        notes = notes + (";" + windowNowCharterTurnaroundTaskBagRes);
        boolean respondCharterTurnaroundTaskUpgradeAcceptsRes = VTSCharterTurnaroundTaskHandler.respondCharterTurnaroundTaskUpgradeAccepts("mileage", 2628L, 428L);
        if (respondCharterTurnaroundTaskUpgradeAcceptsRes) score += 1L;
        long batchCountCharterTurnaroundTaskMealRes = VTSCharterTurnaroundTaskJob.batchCountCharterTurnaroundTaskMeal(new ArrayList<>(List.of(62L, 48L, 68L, 84L)), 492L);
        score += batchCountCharterTurnaroundTaskMealRes;
        String negotiateCharterTurnaroundTaskTowRes = VTSCharterTurnaroundTaskAdapter.negotiateCharterTurnaroundTaskTow(2553L, "DEICE");
        notes = notes + ("," + negotiateCharterTurnaroundTaskTowRes);
        List<Long> tallyBandsCharterTurnaroundTaskBlockRes = VTSCharterTurnaroundTaskJob.tallyBandsCharterTurnaroundTaskBlock(new ArrayList<>(List.of(units * 5L + 40L, units * 7L + 7L, units * 1L + 36L)));
        score += tallyBandsCharterTurnaroundTaskBlockRes.size();
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterTurnaroundTaskUpgradeRes = VTSCharterTurnaroundTaskJob.chunkByLoadCharterTurnaroundTaskUpgrade(new ArrayList<>(List.of(49L, 28L, 63L, 77L, 75L)), 2669L);
        score += chunkByLoadCharterTurnaroundTaskUpgradeRes.size();
        double deiceFluidLitresCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskCalc.deiceFluidLitresCharterTurnaroundTaskBelt((double) units * 3.29 + 8.0, (double) units * 2.9 + 4.8, (double) units * 2.15 + 17.9);
        score += (long) deiceFluidLitresCharterTurnaroundTaskBeltRes;
        long quoteCharterTurnaroundTaskTaskFactorRes = VTSCharterTurnaroundTask.quoteCharterTurnaroundTaskTaskFactor(2796L);
        score += quoteCharterTurnaroundTaskTaskFactorRes;
        String encodeCharterTurnaroundTaskSectorConnectRes = VTSCharterTurnaroundTaskAdapter.encodeCharterTurnaroundTaskSectorConnect(1356L);
        notes = notes + ("," + encodeCharterTurnaroundTaskSectorConnectRes);
        long parityCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.parityCharterTurnaroundTask(units * 9L + 25L);
        score += parityCharterTurnaroundTaskRes;
        String vetCharterTurnaroundTaskCouponVerdictRes = VTSCharterTurnaroundTaskValidator.vetCharterTurnaroundTaskCouponVerdict(units * 4L + 29L, units * 8L + 2L);
        notes = notes + (";" + vetCharterTurnaroundTaskCouponVerdictRes);
        String negotiateCharterTurnaroundTaskPalletRes = VTSCharterTurnaroundTaskAdapter.negotiateCharterTurnaroundTaskPallet(962L, "CREW");
        notes = notes + ("/" + negotiateCharterTurnaroundTaskPalletRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterTurnaroundTaskLoungeRes = VTSCharterTurnaroundTaskJob.sampledSumCharterTurnaroundTaskLounge(new ArrayList<>(List.of(units * 1L + 17L, units * 5L + 40L, units * 2L + 13L, units * 3L + 7L, units * 7L + 40L)));
        score += sampledSumCharterTurnaroundTaskLoungeRes;
        long prorateCharterTurnaroundTaskDaysRes = VTSCharterTurnaroundTask.prorateCharterTurnaroundTaskDays(units * 1L + 2L, units * 4L + 25L, units * 7L + 13L);
        score += prorateCharterTurnaroundTaskDaysRes;
        String routeCharterTurnaroundTaskGateLadderRes = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskGateLadder(1109L, 1548L);
        notes = notes + ("," + routeCharterTurnaroundTaskGateLadderRes);
        long vetCharterTurnaroundTaskTowMaskRes = VTSCharterTurnaroundTaskValidator.vetCharterTurnaroundTaskTowMask(1574L, 2014L);
        score += vetCharterTurnaroundTaskTowMaskRes;
        String trailCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskAuditHook.trailCharterTurnaroundTaskBelt(caseId + "-c", caseId + "-a", units * 4L + 30L, units * 4L + 25L);
        notes = notes + ("|" + trailCharterTurnaroundTaskBeltRes);
        String digestCharterTurnaroundTaskApronRes = VTSCharterTurnaroundTaskMapper.digestCharterTurnaroundTaskApron("A1", units * 2L + 40L);
        notes = notes + (";" + digestCharterTurnaroundTaskApronRes);
        String gradeCharterTurnaroundTaskDeiceScoreRes = VTSCharterTurnaroundTaskPolicy.gradeCharterTurnaroundTaskDeiceScore(304L, 2988L, 2077L);
        notes = notes + ("|" + gradeCharterTurnaroundTaskDeiceScoreRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterTurnaroundTaskMealRes = VTSCharterTurnaroundTaskJob.chunkByLoadCharterTurnaroundTaskMeal(new ArrayList<>(List.of(58L, 44L, 25L, 14L, 23L)), 1794L);
        score += chunkByLoadCharterTurnaroundTaskMealRes.size();
        long bestOfferCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.bestOfferCharterTurnaroundTask(1969L, 2732L, false);
        score += bestOfferCharterTurnaroundTaskRes;
        String snapshotCharterTurnaroundTaskDispatchRes = VTSCharterTurnaroundTaskMapper.snapshotCharterTurnaroundTaskDispatch(units * 7L + 29L, "");
        notes = notes + (";" + snapshotCharterTurnaroundTaskDispatchRes);
        long nextRunCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskSchedule.nextRunCharterTurnaroundTaskBelt(2153L);
        score += nextRunCharterTurnaroundTaskBeltRes;
        String labelCharterTurnaroundTaskKioskRes = VTSCharterTurnaroundTaskMapper.labelCharterTurnaroundTaskKiosk(units * 2L + 24L, units * 2L + 35L, "A1");
        notes = notes + ("," + labelCharterTurnaroundTaskKioskRes);
        double delayCompensationCharterTurnaroundTaskManifestRes = VTSCharterTurnaroundTaskCalc.delayCompensationCharterTurnaroundTaskManifest((double) units * 3.76 + 26.0, (double) units * 0.99 + 22.4, (double) units * 3.58 + 22.7, (double) units * 2.95 + 29.6, (double) units * 1.71 + 22.7);
        score += (long) delayCompensationCharterTurnaroundTaskManifestRes;
        List<Long> rationCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.rationCharterTurnaroundTask(new ArrayList<>(List.of(52L, 71L, 55L)), 862L);
        score += rationCharterTurnaroundTaskRes.size();
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskCalc.crewDutyHoursCharterTurnaroundTaskBelt((double) units * 2.69 + 26.7, (double) units * 2.76 + 21.2, (double) units * 2.59 + 14.7);
        score += (long) crewDutyHoursCharterTurnaroundTaskBeltRes;
        boolean isDueCharterTurnaroundTaskStandRes = VTSCharterTurnaroundTaskSchedule.isDueCharterTurnaroundTaskStand(1244L, 507L, 2123L);
        if (isDueCharterTurnaroundTaskStandRes) score += 6L;
        String checkpointCharterTurnaroundTaskTailRes = VTSCharterTurnaroundTaskAuditHook.checkpointCharterTurnaroundTaskTail("desk", 188L);
        notes = notes + ("," + checkpointCharterTurnaroundTaskTailRes);
        long envelopeSumCharterTurnaroundTaskTowRes = VTSCharterTurnaroundTaskAdapter.envelopeSumCharterTurnaroundTaskTow(new ArrayList<>(List.of(units * 5L + 5L, units * 2L + 34L, units * 4L + 26L)));
        score += envelopeSumCharterTurnaroundTaskTowRes;
        double reserveFuelKgCharterTurnaroundTaskRerouteRes = VTSCharterTurnaroundTaskCalc.reserveFuelKgCharterTurnaroundTaskReroute((double) units * 3.57 + 3.2, (double) units * 3.95 + 3.8, (double) units * 0.8 + 12.1);
        score += (long) reserveFuelKgCharterTurnaroundTaskRerouteRes;
        long inspectCharterTurnaroundTaskBlockErrorsRes = VTSCharterTurnaroundTaskValidator.inspectCharterTurnaroundTaskBlockErrors(486L, 1785L);
        score += inspectCharterTurnaroundTaskBlockErrorsRes;
        long checkCharterTurnaroundTaskWeatherMaskRes = VTSCharterTurnaroundTaskValidator.checkCharterTurnaroundTaskWeatherMask(1937L, 978L);
        score += checkCharterTurnaroundTaskWeatherMaskRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterTurnaroundTaskConnectRes = VTSCharterTurnaroundTaskMapper.snapshotCharterTurnaroundTaskConnect(units * 8L + 23L, "");
        notes = notes + ("|" + snapshotCharterTurnaroundTaskConnectRes);
        boolean isEligibleCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.isEligibleCharterTurnaroundTask(371L, 611L, 1070L);
        if (isEligibleCharterTurnaroundTaskRes) score += 8L;
        long batchCountCharterTurnaroundTaskUpgradeRes = VTSCharterTurnaroundTaskJob.batchCountCharterTurnaroundTaskUpgrade(new ArrayList<>(List.of(47L, 41L, 88L)), 2756L);
        score += batchCountCharterTurnaroundTaskUpgradeRes;
        boolean checkCharterTurnaroundTaskPalletOkRes = VTSCharterTurnaroundTaskValidator.checkCharterTurnaroundTaskPalletOk(units * 8L + 37L, units * 1L + 12L);
        if (checkCharterTurnaroundTaskPalletOkRes) score += 3L;
        String rateCharterTurnaroundTaskBoardingScoreRes = VTSCharterTurnaroundTaskPolicy.rateCharterTurnaroundTaskBoardingScore(units * 1L + 29L, units * 5L + 29L, units * 7L + 22L);
        notes = notes + ("|" + rateCharterTurnaroundTaskBoardingScoreRes);
        String auditCharterTurnaroundTaskGateRes = VTSCharterTurnaroundTaskAuditHook.auditCharterTurnaroundTaskGate("ops", "ops", 2976L, 1853L);
        notes = notes + (";" + auditCharterTurnaroundTaskGateRes);
        double deiceFluidLitresCharterTurnaroundTaskCouponRes = VTSCharterTurnaroundTaskCalc.deiceFluidLitresCharterTurnaroundTaskCoupon((double) units * 2.43 + 1.6, (double) units * 1.94 + 18.4, (double) units * 2.34 + 24.6);
        score += (long) deiceFluidLitresCharterTurnaroundTaskCouponRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.steadyBandCharterTurnaroundTask(units * 9L + 2L, units * 9L + 38L);
        score += steadyBandCharterTurnaroundTaskRes;
        String absorbCharterTurnaroundTaskConnectStrictRes = VTSCharterTurnaroundTaskHandler.absorbCharterTurnaroundTaskConnectStrict("start", 213L, 56L);
        notes = notes + ("/" + absorbCharterTurnaroundTaskConnectStrictRes);
        long collapseRepeatsCharterTurnaroundTaskStandRes = VTSCharterTurnaroundTaskJob.collapseRepeatsCharterTurnaroundTaskStand(new ArrayList<>(List.of(units * 4L + 10L, units * 1L + 16L, units * 7L + 17L)));
        score += collapseRepeatsCharterTurnaroundTaskStandRes;
        long apportionCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.apportionCharterTurnaroundTask(1171L, 1089L, 1872L);
        score += apportionCharterTurnaroundTaskRes;
        long runningBalanceCharterTurnaroundTaskRerouteRes = VTSCharterTurnaroundTaskJob.runningBalanceCharterTurnaroundTaskReroute(new ArrayList<>(List.of(1L, 82L, 54L, 26L, 77L)), 1259L);
        score += runningBalanceCharterTurnaroundTaskRerouteRes;
        String decideCharterTurnaroundTaskBlockScoreRes = VTSCharterTurnaroundTaskPolicy.decideCharterTurnaroundTaskBlockScore(units * 9L + 20L, units * 1L + 24L, units * 8L + 29L);
        notes = notes + ("/" + decideCharterTurnaroundTaskBlockScoreRes);
        long backoffCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.backoffCharterTurnaroundTask(units * 9L + 33L, units * 8L + 6L, units * 5L + 13L);
        score += backoffCharterTurnaroundTaskRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterTurnaroundTaskPaxRes = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskPax(627L, 988L, 1419L);
        notes = notes + ("|" + routeCharterTurnaroundTaskPaxRes);
        double ancillaryShareCharterTurnaroundTaskRampRes = VTSCharterTurnaroundTaskCalc.ancillaryShareCharterTurnaroundTaskRamp((double) units * 2.05 + 13.9, (double) units * 2.91 + 6.0);
        score += (long) ancillaryShareCharterTurnaroundTaskRampRes;
        long bandIndexCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.bandIndexCharterTurnaroundTask(2679L, new ArrayList<>(List.of(47L, 10L, 14L, 10L, 59L)));
        score += bandIndexCharterTurnaroundTaskRes;
        boolean checkCharterTurnaroundTaskFuelOkRes = VTSCharterTurnaroundTaskValidator.checkCharterTurnaroundTaskFuelOk(801L, 2896L);
        if (checkCharterTurnaroundTaskFuelOkRes) score += 3L;
        String gaugeCharterTurnaroundTaskFillRes = VTSCharterTurnaroundTask.gaugeCharterTurnaroundTaskFill(units * 8L + 31L, units * 6L + 27L);
        notes = notes + ("/" + gaugeCharterTurnaroundTaskFillRes);
        long nextRunCharterTurnaroundTaskConnectRes = VTSCharterTurnaroundTaskSchedule.nextRunCharterTurnaroundTaskConnect(units * 7L + 7L);
        score += nextRunCharterTurnaroundTaskConnectRes;
        String digestCharterTurnaroundTaskWeatherRes = VTSCharterTurnaroundTaskMapper.digestCharterTurnaroundTaskWeather(units * 8L + 28L, units * 9L + 12L);
        notes = notes + ("|" + digestCharterTurnaroundTaskWeatherRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterTurnaroundTaskLoadTreeRes = VTSCharterTurnaroundTaskPolicy.decideCharterTurnaroundTaskLoadTree(units * 8L + 8L, units * 1L + 23L, units * 4L + 10L);
        notes = notes + (";" + decideCharterTurnaroundTaskLoadTreeRes);
        String snapshotCharterTurnaroundTaskCouponRes = VTSCharterTurnaroundTaskMapper.snapshotCharterTurnaroundTaskCoupon(units * 2L + 7L, "B2", units * 8L + 28L);
        notes = notes + (";" + snapshotCharterTurnaroundTaskCouponRes);
        long penaltyCharterTurnaroundTaskDelayRes = VTSCharterTurnaroundTask.penaltyCharterTurnaroundTaskDelay(1818L, 921L);
        score += penaltyCharterTurnaroundTaskDelayRes;
        boolean reactCharterTurnaroundTaskCabinAcceptsRes = VTSCharterTurnaroundTaskHandler.reactCharterTurnaroundTaskCabinAccepts("slot", 677L, 11L);
        if (reactCharterTurnaroundTaskCabinAcceptsRes) score += 7L;
        long missedRunsCharterTurnaroundTaskGalleyRes = VTSCharterTurnaroundTaskSchedule.missedRunsCharterTurnaroundTaskGalley(1417L, 1976L);
        score += missedRunsCharterTurnaroundTaskGalleyRes;
        boolean isDueCharterTurnaroundTaskBeltRes = VTSCharterTurnaroundTaskSchedule.isDueCharterTurnaroundTaskBelt(813L, 2848L, 1895L);
        if (isDueCharterTurnaroundTaskBeltRes) score += 6L;
        long collapseRepeatsCharterTurnaroundTaskWeatherRes = VTSCharterTurnaroundTaskJob.collapseRepeatsCharterTurnaroundTaskWeather(new ArrayList<>(List.of(units * 6L + 16L, units * 9L + 18L, units * 1L + 29L, units * 6L + 40L, units * 5L + 28L)));
        score += collapseRepeatsCharterTurnaroundTaskWeatherRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterTurnaroundTaskMealTreeRes = VTSCharterTurnaroundTaskPolicy.classifyCharterTurnaroundTaskMealTree(2426L, 498L, 2212L);
        notes = notes + ("|" + classifyCharterTurnaroundTaskMealTreeRes);
        long screenCharterTurnaroundTaskTaxiErrorsRes = VTSCharterTurnaroundTaskValidator.screenCharterTurnaroundTaskTaxiErrors(1248L, 1697L);
        score += screenCharterTurnaroundTaskTaxiErrorsRes;
        double delayCompensationCharterTurnaroundTaskBlockRes = VTSCharterTurnaroundTaskCalc.delayCompensationCharterTurnaroundTaskBlock((double) units * 0.66 + 12.6, (double) units * 0.8 + 10.3, (double) units * 2.7 + 11.3, (double) units * 2.13 + 13.7, (double) units * 1.78 + 28.5);
        score += (long) delayCompensationCharterTurnaroundTaskBlockRes;
        long delayCharterTurnaroundTaskRetryRes = VTSCharterTurnaroundTask.delayCharterTurnaroundTaskRetry(2276L, 775L, 108L);
        score += delayCharterTurnaroundTaskRetryRes;
        double bagExcessFeeCharterTurnaroundTaskManifestRes = VTSCharterTurnaroundTaskCalc.bagExcessFeeCharterTurnaroundTaskManifest((double) units * 1.94 + 27.1, (double) units * 2.19 + 2.9, (double) units * 1.76 + 7.9, (double) units * 3.99 + 28.8);
        score += (long) bagExcessFeeCharterTurnaroundTaskManifestRes;
        String auditCharterTurnaroundTaskKioskRes = VTSCharterTurnaroundTaskAuditHook.auditCharterTurnaroundTaskKiosk(caseId + "-d", caseId + "-b", units * 3L + 33L, units * 9L + 20L);
        notes = notes + ("/" + auditCharterTurnaroundTaskKioskRes);
        String negotiateCharterTurnaroundTaskUpliftRes = VTSCharterTurnaroundTaskAdapter.negotiateCharterTurnaroundTaskUplift(353L, "FARE");
        notes = notes + ("/" + negotiateCharterTurnaroundTaskUpliftRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterTurnaroundTaskFareRes = VTSCharterTurnaroundTaskAdapter.decodeCharterTurnaroundTaskFare("TAIL");
        score += decodeCharterTurnaroundTaskFareRes;
        String routeCharterTurnaroundTaskSectorTreeRes = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskSectorTree(units * 4L + 22L, units * 7L + 1L, units * 7L + 1L);
        notes = notes + ("/" + routeCharterTurnaroundTaskSectorTreeRes);
        String screenCharterTurnaroundTaskPalletVerdictRes = VTSCharterTurnaroundTaskValidator.screenCharterTurnaroundTaskPalletVerdict(units * 4L + 11L, units * 1L + 21L);
        notes = notes + ("/" + screenCharterTurnaroundTaskPalletVerdictRes);
        double yieldPerMileCharterTurnaroundTaskUpgradeRes = VTSCharterTurnaroundTaskCalc.yieldPerMileCharterTurnaroundTaskUpgrade((double) units * 2.44 + 24.0, (double) units * 1.68 + 3.6);
        score += (long) yieldPerMileCharterTurnaroundTaskUpgradeRes;
        String encodeCharterTurnaroundTaskSectorRes = VTSCharterTurnaroundTaskAdapter.encodeCharterTurnaroundTaskSector(units * 7L + 22L);
        notes = notes + (";" + encodeCharterTurnaroundTaskSectorRes);
        long excessCharterTurnaroundTaskTaxiRes = VTSCharterTurnaroundTaskJob.excessCharterTurnaroundTaskTaxi(new ArrayList<>(List.of(29L, 15L, 12L)), 2336L);
        score += excessCharterTurnaroundTaskTaxiRes;
        long excessCharterTurnaroundTaskLoadRes = VTSCharterTurnaroundTaskJob.excessCharterTurnaroundTaskLoad(new ArrayList<>(List.of(14L, 67L, 87L, 80L)), 341L);
        score += excessCharterTurnaroundTaskLoadRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterTurnaroundTaskCrewRes = VTSCharterTurnaroundTaskCalc.delayCompensationCharterTurnaroundTaskCrew((double) units * 1.53 + 6.1, (double) units * 1.11 + 18.2, (double) units * 3.38 + 20.5, (double) units * 0.53 + 29.4, (double) units * 2.3 + 1.9);
        score += (long) delayCompensationCharterTurnaroundTaskCrewRes;
        long dominantCharterTurnaroundTaskLineRes = VTSCharterTurnaroundTask.dominantCharterTurnaroundTaskLine(new ArrayList<>(List.of(units * 8L + 10L, units * 8L + 21L, units * 4L + 20L, units * 5L + 13L, units * 9L + 6L)), new ArrayList<>(List.of(units * 3L + 27L, units * 8L + 21L, units * 9L + 40L, units * 4L + 38L, units * 5L + 30L)));
        score += dominantCharterTurnaroundTaskLineRes;
        long collapseRepeatsCharterTurnaroundTaskBoardingRes = VTSCharterTurnaroundTaskJob.collapseRepeatsCharterTurnaroundTaskBoarding(new ArrayList<>(List.of(units * 4L + 12L, units * 3L + 31L, units * 8L + 5L, units * 8L + 37L, units * 1L + 5L)));
        score += collapseRepeatsCharterTurnaroundTaskBoardingRes;
        long freeUnitCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.freeUnitCharterTurnaroundTask(2304L, 79L);
        score += freeUnitCharterTurnaroundTaskRes;
        String viewCharterTurnaroundTaskBagRes = VTSCharterTurnaroundTaskMapper.viewCharterTurnaroundTaskBag("B2", units * 7L + 38L);
        notes = notes + ("|" + viewCharterTurnaroundTaskBagRes);
        long scoreCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.scoreCharterTurnaroundTask(268L, 2819L, 2679L, true);
        score += scoreCharterTurnaroundTaskRes;
        long tallyCharterTurnaroundTaskFareWeightRes = VTSCharterTurnaroundTask.tallyCharterTurnaroundTaskFareWeight(1069L);
        score += tallyCharterTurnaroundTaskFareWeightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterTurnaroundTaskWeatherMemberRes = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskWeatherMember(units * 6L + 20L, units * 3L + 34L, (units % 2L) == 1L);
        notes = notes + ("|" + routeCharterTurnaroundTaskWeatherMemberRes);
        String negotiateCharterTurnaroundTaskGalleyRes = VTSCharterTurnaroundTaskAdapter.negotiateCharterTurnaroundTaskGalley(1179L, "HOLD");
        notes = notes + ("," + negotiateCharterTurnaroundTaskGalleyRes);
        long envelopeSumCharterTurnaroundTaskCargoRes = VTSCharterTurnaroundTaskAdapter.envelopeSumCharterTurnaroundTaskCargo(new ArrayList<>(List.of(units * 3L + 10L, units * 5L + 15L, units * 7L + 37L, units * 4L + 7L, units * 6L + 33L)));
        score += envelopeSumCharterTurnaroundTaskCargoRes;
        long cappedAverageCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.cappedAverageCharterTurnaroundTask(new ArrayList<>(List.of(10L, 27L, 14L, 53L, 42L)), new ArrayList<>(List.of(5L, 38L, 75L, 58L)));
        score += cappedAverageCharterTurnaroundTaskRes;
        String validateCharterTurnaroundTaskDispatchNotesRes = VTSCharterTurnaroundTaskValidator.validateCharterTurnaroundTaskDispatchNotes(units * 8L + 7L, units * 1L + 2L);
        notes = notes + (";" + validateCharterTurnaroundTaskDispatchNotesRes);
        long nextRunCharterTurnaroundTaskBeltRerouteRes = VTSCharterTurnaroundTaskSchedule.nextRunCharterTurnaroundTaskBeltReroute(units * 3L + 33L);
        score += nextRunCharterTurnaroundTaskBeltRerouteRes;
        long fairShareCharterTurnaroundTaskRes = VTSCharterTurnaroundTask.fairShareCharterTurnaroundTask(297L, 735L);
        score += fairShareCharterTurnaroundTaskRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterTurnaroundTask review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterTurnaroundTaskConnectRes = VTSCharterTurnaroundTaskMapper.digestCharterTurnaroundTaskConnect("", units * 4L + 24L);
        notes = notes + ("|" + digestCharterTurnaroundTaskConnectRes);
        String trailCharterTurnaroundTaskPalletRes = VTSCharterTurnaroundTaskAuditHook.trailCharterTurnaroundTaskPallet(caseId + "-c", caseId + "-a", units * 2L + 3L, units * 3L + 7L);
        notes = notes + ("|" + trailCharterTurnaroundTaskPalletRes);
        String trailCharterTurnaroundTaskApronRes = VTSCharterTurnaroundTaskAuditHook.trailCharterTurnaroundTaskApron("batch", "batch", 661L, 823L);
        notes = notes + ("/" + trailCharterTurnaroundTaskApronRes);
        long trendCharterTurnaroundTaskOutlookRes = VTSCharterTurnaroundTask.trendCharterTurnaroundTaskOutlook(new ArrayList<>(List.of(10L, 15L, 25L, 13L)), 2628L);
        score += trendCharterTurnaroundTaskOutlookRes;
        long receiveCharterTurnaroundTaskHangarWeightRes = VTSCharterTurnaroundTaskHandler.receiveCharterTurnaroundTaskHangarWeight("galley", units * 4L + 23L, units * 2L + 15L);
        score += receiveCharterTurnaroundTaskHangarWeightRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterTurnaroundTask(String caseId, long units) {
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
