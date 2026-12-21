package com.vantersea.baggage;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one Container: runs every rule and layer of the entity in steps. */
public final class VTSContainerReview {
    private VTSContainerReview() {}

    // Container review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountContainerTaxiRes = VTSContainerJob.batchCountContainerTaxi(new ArrayList<>(List.of(6L, 51L, 33L)), 1107L);
        score += batchCountContainerTaxiRes;
        String decideContainerLoadTreeRes = VTSContainerPolicy.decideContainerLoadTree(2012L, 959L, 1136L);
        notes = notes + (";" + decideContainerLoadTreeRes);
        String trailContainerRadarRes = VTSContainerAuditHook.trailContainerRadar("batch", "ops", 1668L, 1404L);
        notes = notes + ("|" + trailContainerRadarRes);
        String judgeContainerGalleyMemberRes = VTSContainerPolicy.judgeContainerGalleyMember(units * 8L + 18L, units * 4L + 11L, (units % 2L) == 0L);
        notes = notes + ("/" + judgeContainerGalleyMemberRes);
        long longestStreakContainerPushbackRes = VTSContainerJob.longestStreakContainerPushback(new ArrayList<>(List.of(15L, 11L, 22L, 69L)), 562L);
        score += longestStreakContainerPushbackRes;
        long decodeContainerApronRes = VTSContainerAdapter.decodeContainerApron("CABIN");
        score += decodeContainerApronRes;
        String screenContainerConnectVerdictRes = VTSContainerValidator.screenContainerConnectVerdict(units * 7L + 33L, units * 6L + 22L);
        notes = notes + ("/" + screenContainerConnectVerdictRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // Container review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateContainerBagGateRes = VTSContainerAdapter.negotiateContainerBagGate(1297L, "BAG");
        notes = notes + ("/" + negotiateContainerBagGateRes);
        long routeApprovalContainerRes = VTSContainer.routeApprovalContainer(units * 8L + 28L, units * 8L + 40L);
        score += routeApprovalContainerRes;
        String labelContainerCabinRes = VTSContainerMapper.labelContainerCabin("B2", units * 9L + 9L, units * 4L + 5L);
        notes = notes + (";" + labelContainerCabinRes);
        long nextOpenDayContainerGalleyRes = VTSContainerSchedule.nextOpenDayContainerGalley(1004L, new ArrayList<>(List.of(4L, 49L, 27L)));
        score += nextOpenDayContainerGalleyRes;
        List<Long> apportionContainerLinesRes = VTSContainer.apportionContainerLines(529L, new ArrayList<>(List.of(23L, 19L, 19L)));
        score += apportionContainerLinesRes.size();
        List<Long> chunkByLoadContainerDispatchRes = VTSContainerJob.chunkByLoadContainerDispatch(new ArrayList<>(List.of(units * 7L + 22L, units * 6L + 4L, units * 5L + 13L)), units * 2L + 26L);
        score += chunkByLoadContainerDispatchRes.size();
        String checkpointContainerFareRes = VTSContainerAuditHook.checkpointContainerFare("ops", 2366L);
        notes = notes + ("," + checkpointContainerFareRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // Container review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageContainerRes = VTSContainer.ageContainer(158L, 783L);
        score += ageContainerRes;
        String digestContainerPushbackRes = VTSContainerMapper.digestContainerPushback(units * 9L + 5L, units * 4L + 38L, "B2");
        notes = notes + ("|" + digestContainerPushbackRes);
        long nextRunContainerMileageRes = VTSContainerSchedule.nextRunContainerMileage(units * 6L + 17L);
        score += nextRunContainerMileageRes;
        String encodeContainerUpliftRes = VTSContainerAdapter.encodeContainerUplift(units * 6L + 29L);
        notes = notes + ("/" + encodeContainerUpliftRes);
        long decodeContainerStandRes = VTSContainerAdapter.decodeContainerStand("MANIFEST");
        score += decodeContainerStandRes;
        long missedRunsContainerTurnRes = VTSContainerSchedule.missedRunsContainerTurn(units * 5L + 16L, units * 3L + 1L);
        score += missedRunsContainerTurnRes;
        String digestContainerMileageRes = VTSContainerMapper.digestContainerMileage("B2", units * 6L + 27L, units * 5L + 7L);
        notes = notes + ("|" + digestContainerMileageRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // Container review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkContainerTailVerdictRes = VTSContainerValidator.checkContainerTailVerdict(units * 1L + 19L, units * 7L + 38L);
        notes = notes + ("," + checkContainerTailVerdictRes);
        long inspectContainerPushbackErrorsRes = VTSContainerValidator.inspectContainerPushbackErrors(units * 7L + 19L, units * 2L + 37L);
        score += inspectContainerPushbackErrorsRes;
        long excessContainerKioskRes = VTSContainerJob.excessContainerKiosk(new ArrayList<>(List.of(35L, 70L, 36L, 33L, 19L)), 207L);
        score += excessContainerKioskRes;
        boolean respondContainerPushbackAcceptsRes = VTSContainerHandler.respondContainerPushbackAccepts("unknown", units * 1L + 1L, units * 5L + 40L);
        if (respondContainerPushbackAcceptsRes) score += 9L;
        double turnBufferMinContainerFuelRes = VTSContainerCalc.turnBufferMinContainerFuel((double) units * 1.1 + 27.7, (double) units * 1.46 + 4.3, (double) units * 3.2 + 28.4, (double) units * 1.85 + 15.8);
        score += (long) turnBufferMinContainerFuelRes;
        String snapshotContainerCabinRes = VTSContainerMapper.snapshotContainerCabin("", units * 8L + 21L);
        notes = notes + ("," + snapshotContainerCabinRes);
        long steadyBandContainerRes = VTSContainer.steadyBandContainer(units * 2L + 36L, units * 7L + 17L);
        score += steadyBandContainerRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // Container review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactContainerUpgradeAcceptsRes = VTSContainerHandler.reactContainerUpgradeAccepts("apron", 2716L, 160L);
        if (reactContainerUpgradeAcceptsRes) score += 2L;
        String summaryContainerSlottingRes = VTSContainerMapper.summaryContainerSlotting(units * 3L + 33L, units * 2L + 16L, "");
        notes = notes + (";" + summaryContainerSlottingRes);
        String summaryContainerLoungeRes = VTSContainerMapper.summaryContainerLounge("B2", units * 8L + 1L);
        notes = notes + (";" + summaryContainerLoungeRes);
        long quoteContainerDispatchFactorRes = VTSContainer.quoteContainerDispatchFactor(units * 2L + 16L);
        score += quoteContainerDispatchFactorRes;
        List<Long> rationContainerRes = VTSContainer.rationContainer(new ArrayList<>(List.of(63L, 10L, 42L)), 964L);
        score += rationContainerRes.size();
        String handleContainerPaxRes = VTSContainerHandler.handleContainerPax("unknown", 501L);
        notes = notes + ("," + handleContainerPaxRes);
        long rankContainerRes = VTSContainer.rankContainer(units * 3L + 39L, units * 6L + 18L, units * 7L + 28L, (units % 2L) == 1L);
        score += rankContainerRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // Container review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetContainerMealRes = VTSContainerValidator.vetContainerMeal(2552L, 541L);
        if (vetContainerMealRes) score += 7L;
        String handleContainerHangarStrictRes = VTSContainerHandler.handleContainerHangarStrict("meal", 2218L, 18L);
        notes = notes + ("," + handleContainerHangarStrictRes);
        long checkDigitContainerRes = VTSContainer.checkDigitContainer(units * 1L + 17L);
        score += checkDigitContainerRes;
        String windowNowContainerTailRes = VTSContainerSchedule.windowNowContainerTail(units * 8L + 13L, units * 2L + 3L);
        notes = notes + ("," + windowNowContainerTailRes);
        double ancillaryShareContainerHangarRes = VTSContainerCalc.ancillaryShareContainerHangar((double) units * 1.4 + 29.3, (double) units * 2.26 + 22.6);
        score += (long) ancillaryShareContainerHangarRes;
        long batchCountContainerHangarRes = VTSContainerJob.batchCountContainerHangar(new ArrayList<>(List.of(54L, 28L, 61L)), 2688L);
        score += batchCountContainerHangarRes;
        boolean validateContainerBeltRes = VTSContainerValidator.validateContainerBelt(56L, 503L);
        if (validateContainerBeltRes) score += 2L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // Container review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadContainerFuelRes = VTSContainerJob.chunkByLoadContainerFuel(new ArrayList<>(List.of(units * 7L + 32L, units * 2L + 25L, units * 2L + 7L)), units * 9L + 13L);
        score += chunkByLoadContainerFuelRes.size();
        List<Long> chunkByLoadContainerGalleyRes = VTSContainerJob.chunkByLoadContainerGalley(new ArrayList<>(List.of(units * 1L + 21L, units * 5L + 37L, units * 4L + 28L)), units * 7L + 7L);
        score += chunkByLoadContainerGalleyRes.size();
        String classifyContainerDispatchMemberRes = VTSContainerPolicy.classifyContainerDispatchMember(1122L, 467L, true);
        notes = notes + ("," + classifyContainerDispatchMemberRes);
        String rateContainerUpliftLadderRes = VTSContainerPolicy.rateContainerUpliftLadder(1748L, 182L);
        notes = notes + ("," + rateContainerUpliftLadderRes);
        boolean receiveContainerTailAcceptsRes = VTSContainerHandler.receiveContainerTailAccepts("unknown", units * 9L + 6L, units * 3L + 16L);
        if (receiveContainerTailAcceptsRes) score += 6L;
        List<Long> chunkByLoadContainerLoadRes = VTSContainerJob.chunkByLoadContainerLoad(new ArrayList<>(List.of(units * 8L + 3L, units * 6L + 36L, units * 2L + 25L, units * 8L + 34L, units * 5L + 1L)), units * 6L + 7L);
        score += chunkByLoadContainerLoadRes.size();
        String windowNowContainerTaxiRes = VTSContainerSchedule.windowNowContainerTaxi(units * 9L + 32L, units * 6L + 29L);
        notes = notes + (";" + windowNowContainerTaxiRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // Container review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapContainerUpliftRes = VTSContainerAdapter.wrapContainerUplift("LOUNGE", 1211L);
        notes = notes + ("|" + wrapContainerUpliftRes);
        String stampContainerTurnRes = VTSContainerAuditHook.stampContainerTurn("agent", "batch", 2192L, 1820L);
        notes = notes + ("|" + stampContainerTurnRes);
        String negotiateContainerBagRes = VTSContainerAdapter.negotiateContainerBag(2231L, "UPGRADE");
        notes = notes + (";" + negotiateContainerBagRes);
        String judgeContainerCrewScoreRes = VTSContainerPolicy.judgeContainerCrewScore(units * 8L + 39L, units * 8L + 40L, units * 3L + 2L);
        notes = notes + ("," + judgeContainerCrewScoreRes);
        double bagExcessFeeContainerCrewRes = VTSContainerCalc.bagExcessFeeContainerCrew((double) units * 2.13 + 6.1, (double) units * 3.16 + 21.9, (double) units * 2.64 + 20.8, (double) units * 3.18 + 21.4);
        score += (long) bagExcessFeeContainerCrewRes;
        long tallyContainerConnectRateRes = VTSContainer.tallyContainerConnectRate(units * 9L + 23L);
        score += tallyContainerConnectRateRes;
        String settledStateContainerRes = VTSContainer.settledStateContainer(new ArrayList<>(List.of(units * 8L + 5L, units * 2L + 14L, units * 1L + 28L, units * 3L + 13L, units * 6L + 15L)));
        notes = notes + (";" + settledStateContainerRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // Container review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeContainerPaxRes = VTSContainerAdapter.decodeContainerPax("COUPON");
        score += decodeContainerPaxRes;
        String exportContainerUpgradeRes = VTSContainerMapper.exportContainerUpgrade(units * 8L + 22L, "", units * 5L + 24L);
        notes = notes + ("/" + exportContainerUpgradeRes);
        String checkContainerSectorNotesRes = VTSContainerValidator.checkContainerSectorNotes(units * 9L + 15L, units * 4L + 40L);
        notes = notes + (";" + checkContainerSectorNotesRes);
        List<Long> spreadContainerRes = VTSContainer.spreadContainer(1677L, new ArrayList<>(List.of(85L, 23L, 57L, 1L, 34L)));
        score += spreadContainerRes.size();
        String decideContainerTurnTreeRes = VTSContainerPolicy.decideContainerTurnTree(115L, 2235L, 1132L);
        notes = notes + ("," + decideContainerTurnTreeRes);
        long nextOpenDayContainerWeatherRes = VTSContainerSchedule.nextOpenDayContainerWeather(2486L, new ArrayList<>(List.of(80L, 15L, 55L, 70L, 32L)));
        score += nextOpenDayContainerWeatherRes;
        boolean respondContainerUpgradeAcceptsRes = VTSContainerHandler.respondContainerUpgradeAccepts("unload", units * 6L + 38L, units * 9L + 22L);
        if (respondContainerUpgradeAcceptsRes) score += 2L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // Container review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationContainerCabinRes = VTSContainerCalc.delayCompensationContainerCabin((double) units * 1.34 + 28.2, (double) units * 1.07 + 18.1, (double) units * 2.19 + 25.4, (double) units * 3.75 + 17.1, (double) units * 2.95 + 30.0);
        score += (long) delayCompensationContainerCabinRes;
        double delayCompensationContainerPushbackRes = VTSContainerCalc.delayCompensationContainerPushback((double) units * 3.57 + 4.3, (double) units * 0.75 + 15.6, (double) units * 3.37 + 25.5, (double) units * 0.87 + 3.0, (double) units * 2.91 + 27.8);
        score += (long) delayCompensationContainerPushbackRes;
        long inspectContainerSlotErrorsRes = VTSContainerValidator.inspectContainerSlotErrors(units * 5L + 5L, units * 8L + 27L);
        score += inspectContainerSlotErrorsRes;
        long bandIndexContainerRes = VTSContainer.bandIndexContainer(2197L, new ArrayList<>(List.of(74L, 65L, 63L, 24L, 34L)));
        score += bandIndexContainerRes;
        double yieldPerMileContainerHoldRes = VTSContainerCalc.yieldPerMileContainerHold((double) units * 3.97 + 13.3, (double) units * 0.77 + 17.9);
        score += (long) yieldPerMileContainerHoldRes;
        double tripFuelKgContainerDeiceRes = VTSContainerCalc.tripFuelKgContainerDeice((double) units * 1.88 + 14.9, (double) units * 2.05 + 19.3, (double) units * 2.7 + 11.2, (double) units * 2.18 + 14.6);
        score += (long) tripFuelKgContainerDeiceRes;
        long weighContainerAgingRes = VTSContainer.weighContainerAging(348L, 1704L);
        score += weighContainerAgingRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // Container review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueContainerCargoRes = VTSContainerSchedule.isDueContainerCargo(units * 2L + 10L, units * 7L + 2L, units * 6L + 32L);
        if (isDueContainerCargoRes) score += 6L;
        long excessContainerGateRes = VTSContainerJob.excessContainerGate(new ArrayList<>(List.of(37L, 17L, 60L, 54L, 51L)), 2764L);
        score += excessContainerGateRes;
        boolean inspectContainerLoungeRes = VTSContainerValidator.inspectContainerLounge(1179L, 110L);
        if (inspectContainerLoungeRes) score += 6L;
        long nearestContainerPointRes = VTSContainer.nearestContainerPoint(209L, new ArrayList<>(List.of(4L, 16L, 57L)));
        score += nearestContainerPointRes;
        double reserveFuelKgContainerRadarRes = VTSContainerCalc.reserveFuelKgContainerRadar((double) units * 2.2 + 12.8, (double) units * 1.2 + 10.8, (double) units * 1.29 + 8.6);
        score += (long) reserveFuelKgContainerRadarRes;
        String windowNowContainerFareRes = VTSContainerSchedule.windowNowContainerFare(units * 8L + 11L, units * 6L + 21L);
        notes = notes + ("/" + windowNowContainerFareRes);
        String auditContainerRampRes = VTSContainerAuditHook.auditContainerRamp("agent", "ops", 1344L, 1255L);
        notes = notes + ("/" + auditContainerRampRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // Container review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresContainerTurnRes = VTSContainerCalc.deiceFluidLitresContainerTurn((double) units * 1.75 + 25.3, (double) units * 2.62 + 29.6, (double) units * 2.55 + 11.7);
        score += (long) deiceFluidLitresContainerTurnRes;
        String viewContainerTailRes = VTSContainerMapper.viewContainerTail(units * 3L + 20L, "B2");
        notes = notes + ("," + viewContainerTailRes);
        long reactContainerCrewWeightRes = VTSContainerHandler.reactContainerCrewWeight("seal", units * 6L + 38L, units * 3L + 6L);
        score += reactContainerCrewWeightRes;
        List<Long> chunkByLoadContainerApronRes = VTSContainerJob.chunkByLoadContainerApron(new ArrayList<>(List.of(14L, 65L, 24L, 13L)), 2311L);
        score += chunkByLoadContainerApronRes.size();
        String receiveContainerUpliftStrictRes = VTSContainerHandler.receiveContainerUpliftStrict("pack", 2076L, 39L);
        notes = notes + ("|" + receiveContainerUpliftStrictRes);
        String decideContainerMealTreeRes = VTSContainerPolicy.decideContainerMealTree(units * 9L + 18L, units * 4L + 23L, units * 1L + 14L);
        notes = notes + ("/" + decideContainerMealTreeRes);
        boolean validateContainerStandOkRes = VTSContainerValidator.validateContainerStandOk(units * 5L + 25L, units * 5L + 1L);
        if (validateContainerStandOkRes) score += 8L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // Container review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditContainerTowRes = VTSContainerAuditHook.auditContainerTow("batch", "ops", 1574L, 1042L);
        notes = notes + (";" + auditContainerTowRes);
        boolean vetContainerLoadRes = VTSContainerValidator.vetContainerLoad(58L, 1035L);
        if (vetContainerLoadRes) score += 2L;
        long reactContainerSlottingWeightRes = VTSContainerHandler.reactContainerSlottingWeight("slot", units * 6L + 18L, units * 9L + 35L);
        score += reactContainerSlottingWeightRes;
        long grantContainerWithinRes = VTSContainer.grantContainerWithin(1399L, 241L, 665L);
        score += grantContainerWithinRes;
        boolean isEligibleContainerRes = VTSContainer.isEligibleContainer(2672L, 502L, 956L);
        if (isEligibleContainerRes) score += 4L;
        boolean isDuplicateContainerRes = VTSContainer.isDuplicateContainer(new ArrayList<>(List.of(units * 1L + 20L, units * 3L + 26L, units * 6L + 40L, units * 4L + 1L)), units * 1L + 26L, units * 7L + 7L);
        if (isDuplicateContainerRes) score += 4L;
        long envelopeSumContainerPushbackRes = VTSContainerAdapter.envelopeSumContainerPushback(new ArrayList<>(List.of(units * 4L + 4L, units * 7L + 1L, units * 5L + 36L)));
        score += envelopeSumContainerPushbackRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // Container review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyContainerHangarLadderRes = VTSContainerPolicy.classifyContainerHangarLadder(units * 7L + 37L, units * 7L + 10L);
        notes = notes + (";" + classifyContainerHangarLadderRes);
        long overflowCostContainerRes = VTSContainer.overflowCostContainer(units * 9L + 17L, units * 2L + 20L);
        score += overflowCostContainerRes;
        String summaryContainerWeatherRes = VTSContainerMapper.summaryContainerWeather(units * 3L + 13L, units * 1L + 24L, "B2");
        notes = notes + ("/" + summaryContainerWeatherRes);
        String trailContainerRes = VTSContainer.trailContainer("agent", "desk", 1520L, 2570L);
        notes = notes + (";" + trailContainerRes);
        boolean receiveContainerBlockAcceptsRes = VTSContainerHandler.receiveContainerBlockAccepts("pack", units * 7L + 33L, units * 4L + 2L);
        if (receiveContainerBlockAcceptsRes) score += 4L;
        long splitContainerFeeRes = VTSContainer.splitContainerFee(1720L, 208L, 997L);
        score += splitContainerFeeRes;
        double takeoffMassKgContainerPushbackRes = VTSContainerCalc.takeoffMassKgContainerPushback((double) units * 2.6 + 18.6, (double) units * 0.97 + 15.7, (double) units * 2.3 + 21.6, (double) units * 2.41 + 13.1);
        score += (long) takeoffMassKgContainerPushbackRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // Container review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyContainerRes = VTSContainer.steppedPenaltyContainer(1091L, 898L);
        score += steppedPenaltyContainerRes;
        double turnBufferMinContainerUpgradeRes = VTSContainerCalc.turnBufferMinContainerUpgrade((double) units * 3.45 + 21.2, (double) units * 1.07 + 5.0, (double) units * 2.01 + 12.3, (double) units * 3.15 + 11.6);
        score += (long) turnBufferMinContainerUpgradeRes;
        boolean withinLimitContainerRes = VTSContainer.withinLimitContainer((double) units * 1.69 + 21.6, (double) units * 1.87 + 7.8, (double) units * 2.09 + 27.9);
        if (withinLimitContainerRes) score += 8L;
        String severityContainerBlockRes = VTSContainerAuditHook.severityContainerBlock(caseId + "-c", units * 5L + 24L, units * 1L + 37L);
        notes = notes + ("," + severityContainerBlockRes);
        long locateContainerTwinRes = VTSContainer.locateContainerTwin(new ArrayList<>(List.of(units * 9L + 4L, units * 6L + 11L, units * 6L + 36L, units * 3L + 12L, units * 9L + 26L)), units * 7L + 28L, units * 4L + 19L);
        score += locateContainerTwinRes;
        long penaltyContainerDelayRes = VTSContainer.penaltyContainerDelay(2694L, 890L);
        score += penaltyContainerDelayRes;
        double bagExcessFeeContainerCouponRes = VTSContainerCalc.bagExcessFeeContainerCoupon((double) units * 3.32 + 24.0, (double) units * 0.75 + 15.8, (double) units * 1.37 + 8.6, (double) units * 2.13 + 28.3);
        score += (long) bagExcessFeeContainerCouponRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // Container review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeContainerHangarLadderRes = VTSContainerPolicy.routeContainerHangarLadder(2425L, 2727L);
        notes = notes + (";" + routeContainerHangarLadderRes);
        List<Long> allocateContainerRes = VTSContainer.allocateContainer(679L, new ArrayList<>(List.of(62L, 19L, 86L, 14L, 65L)));
        score += allocateContainerRes.size();
        String wrapContainerGateRes = VTSContainerAdapter.wrapContainerGate("UPLIFT", 1023L);
        notes = notes + ("/" + wrapContainerGateRes);
        String gaugeContainerFillRes = VTSContainer.gaugeContainerFill(units * 9L + 36L, units * 3L + 37L);
        notes = notes + ("," + gaugeContainerFillRes);
        boolean isDueContainerGalleyRes = VTSContainerSchedule.isDueContainerGalley(units * 5L + 24L, units * 7L + 27L, units * 2L + 24L);
        if (isDueContainerGalleyRes) score += 1L;
        String checkContainerSectorVerdictRes = VTSContainerValidator.checkContainerSectorVerdict(1833L, 2935L);
        notes = notes + (";" + checkContainerSectorVerdictRes);
        boolean checkContainerLoadRes = VTSContainerValidator.checkContainerLoad(1453L, 67L);
        if (checkContainerLoadRes) score += 7L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // Container review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfContainerDispatchRes = VTSContainerJob.spreadOfContainerDispatch(new ArrayList<>(List.of(units * 6L + 26L, units * 2L + 11L, units * 8L + 21L, units * 7L + 40L, units * 8L + 32L)));
        score += spreadOfContainerDispatchRes;
        long collapseRepeatsContainerRadarRes = VTSContainerJob.collapseRepeatsContainerRadar(new ArrayList<>(List.of(69L, 23L, 44L)));
        score += collapseRepeatsContainerRadarRes;
        double tripFuelKgContainerApronRes = VTSContainerCalc.tripFuelKgContainerApron((double) units * 1.18 + 11.0, (double) units * 1.31 + 10.4, (double) units * 1.87 + 25.6, (double) units * 3.5 + 21.5);
        score += (long) tripFuelKgContainerApronRes;
        String severityContainerPaxRes = VTSContainerAuditHook.severityContainerPax(caseId + "-b", units * 7L + 36L, units * 7L + 40L);
        notes = notes + ("|" + severityContainerPaxRes);
        String gradeContainerManifestMemberRes = VTSContainerPolicy.gradeContainerManifestMember(units * 9L + 6L, units * 3L + 1L, (units % 2L) == 1L);
        notes = notes + ("/" + gradeContainerManifestMemberRes);
        String gradeContainerKioskLadderRes = VTSContainerPolicy.gradeContainerKioskLadder(1740L, 2916L);
        notes = notes + (";" + gradeContainerKioskLadderRes);
        long nextOpenDayContainerSectorRes = VTSContainerSchedule.nextOpenDayContainerSector(units * 8L + 5L, new ArrayList<>(List.of(units * 6L + 32L, units * 8L + 35L, units * 1L + 1L, units * 7L + 40L, units * 6L + 27L)));
        score += nextOpenDayContainerSectorRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // Container review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountContainerCargoRes = VTSContainerJob.batchCountContainerCargo(new ArrayList<>(List.of(73L, 11L, 5L, 50L, 3L)), 770L);
        score += batchCountContainerCargoRes;
        long excessContainerPushbackRes = VTSContainerJob.excessContainerPushback(new ArrayList<>(List.of(20L, 25L, 48L, 8L)), 1631L);
        score += excessContainerPushbackRes;
        double takeoffMassKgContainerStandRes = VTSContainerCalc.takeoffMassKgContainerStand((double) units * 1.88 + 29.2, (double) units * 1.62 + 6.9, (double) units * 3.21 + 29.4, (double) units * 3.64 + 7.1);
        score += (long) takeoffMassKgContainerStandRes;
        long luhnContainerReferenceRes = VTSContainer.luhnContainerReference(units * 7L + 25L);
        score += luhnContainerReferenceRes;
        long screenContainerTaxiMaskRes = VTSContainerValidator.screenContainerTaxiMask(714L, 2892L);
        score += screenContainerTaxiMaskRes;
        String decideContainerGateRes = VTSContainerPolicy.decideContainerGate(units * 6L + 17L, units * 2L + 18L, units * 4L + 24L);
        notes = notes + ("," + decideContainerGateRes);
        long backoffContainerRes = VTSContainer.backoffContainer(1007L, 1300L, 2757L);
        score += backoffContainerRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // Container review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityContainerTailRes = VTSContainerAuditHook.severityContainerTail("ops", 1639L, 646L);
        notes = notes + (";" + severityContainerTailRes);
        String reactContainerStandStrictRes = VTSContainerHandler.reactContainerStandStrict("coupon", 1965L, 12L);
        notes = notes + (";" + reactContainerStandStrictRes);
        String routeContainerKioskTreeRes = VTSContainerPolicy.routeContainerKioskTree(1045L, 949L, 1638L);
        notes = notes + (";" + routeContainerKioskTreeRes);
        long handleContainerHangarWeightRes = VTSContainerHandler.handleContainerHangarWeight("unload", 1221L, 2100L);
        score += handleContainerHangarWeightRes;
        String encodeContainerBlockRes = VTSContainerAdapter.encodeContainerBlock(units * 9L + 25L);
        notes = notes + ("," + encodeContainerBlockRes);
        String classifyContainerMealTreeRes = VTSContainerPolicy.classifyContainerMealTree(1364L, 2545L, 2880L);
        notes = notes + ("/" + classifyContainerMealTreeRes);
        long apportionContainerRes = VTSContainer.apportionContainer(936L, 333L, 1127L);
        score += apportionContainerRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // Container review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatContainerRes = VTSContainer.flagRepeatContainer(new ArrayList<>(List.of(38L, 87L, 69L)), 571L, 1737L);
        if (flagRepeatContainerRes) score += 4L;
        long collapseRepeatsContainerDispatchRes = VTSContainerJob.collapseRepeatsContainerDispatch(new ArrayList<>(List.of(units * 1L + 7L, units * 1L + 4L, units * 6L + 14L, units * 4L + 18L, units * 3L + 28L)));
        score += collapseRepeatsContainerDispatchRes;
        long unmatchedContainerRes = VTSContainer.unmatchedContainer(new ArrayList<>(List.of(units * 6L + 23L, units * 6L + 29L, units * 2L + 12L, units * 5L + 22L, units * 8L + 37L)), new ArrayList<>(List.of(units * 8L + 11L, units * 1L + 36L, units * 1L + 32L, units * 7L + 31L, units * 4L + 15L)), units * 6L + 13L);
        score += unmatchedContainerRes;
        String summaryContainerMileageRes = VTSContainerMapper.summaryContainerMileage(units * 6L + 36L, "");
        notes = notes + ("|" + summaryContainerMileageRes);
        boolean checkContainerBagRes = VTSContainerValidator.checkContainerBag(470L, 2524L);
        if (checkContainerBagRes) score += 3L;
        String gradeContainerBoardingRes = VTSContainerPolicy.gradeContainerBoarding(1734L, 2333L, 2912L);
        notes = notes + ("/" + gradeContainerBoardingRes);
        String encodeContainerRampRes = VTSContainerAdapter.encodeContainerRamp(1517L);
        notes = notes + (";" + encodeContainerRampRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // Container review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long compoundContainerPenaltyRes = VTSContainer.compoundContainerPenalty(2812L, 1346L);
        score += compoundContainerPenaltyRes;
        long bucketContainerRes = VTSContainer.bucketContainer(units * 4L + 17L, units * 8L + 5L);
        score += bucketContainerRes;
        boolean isDueContainerBlockRes = VTSContainerSchedule.isDueContainerBlock(units * 9L + 29L, units * 2L + 30L, units * 7L + 28L);
        if (isDueContainerBlockRes) score += 5L;
        long collapseRepeatsContainerMileageRes = VTSContainerJob.collapseRepeatsContainerMileage(new ArrayList<>(List.of(units * 1L + 2L, units * 3L + 28L, units * 6L + 37L, units * 3L + 17L)));
        score += collapseRepeatsContainerMileageRes;
        long spreadOfContainerTaxiRes = VTSContainerJob.spreadOfContainerTaxi(new ArrayList<>(List.of(units * 3L + 15L, units * 4L + 35L, units * 4L + 40L, units * 7L + 10L, units * 2L + 11L)));
        score += spreadOfContainerTaxiRes;
        String snapshotContainerWeatherRes = VTSContainerMapper.snapshotContainerWeather(units * 2L + 24L, "", units * 6L + 9L);
        notes = notes + ("/" + snapshotContainerWeatherRes);
        String classifyContainerMealRes = VTSContainerPolicy.classifyContainerMeal(286L, 821L, 1590L);
        notes = notes + (";" + classifyContainerMealRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // Container review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateContainerKioskRes = VTSContainerAdapter.negotiateContainerKiosk(1671L, "SLOT");
        notes = notes + ("/" + negotiateContainerKioskRes);
        long decodeContainerConnectRes = VTSContainerAdapter.decodeContainerConnect("SECTOR");
        score += decodeContainerConnectRes;
        double delayCompensationContainerGalleyRes = VTSContainerCalc.delayCompensationContainerGalley((double) units * 2.43 + 17.7, (double) units * 2.6 + 28.9, (double) units * 2.81 + 9.7, (double) units * 0.53 + 25.0, (double) units * 0.99 + 14.1);
        score += (long) delayCompensationContainerGalleyRes;
        long spreadOfContainerUpgradeRes = VTSContainerJob.spreadOfContainerUpgrade(new ArrayList<>(List.of(units * 6L + 28L, units * 9L + 18L, units * 6L + 40L, units * 1L + 8L)));
        score += spreadOfContainerUpgradeRes;
        String digestContainerSlottingRes = VTSContainerMapper.digestContainerSlotting("A1", units * 1L + 13L, units * 8L + 37L);
        notes = notes + ("|" + digestContainerSlottingRes);
        long decayedContainerBalanceRes = VTSContainer.decayedContainerBalance(2783L, 2682L);
        score += decayedContainerBalanceRes;
        long weighContainerPriorityRes = VTSContainer.weighContainerPriority(2129L, 549L, 61L, true);
        score += weighContainerPriorityRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // Container review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadContainerSlottingRes = VTSContainerJob.chunkByLoadContainerSlotting(new ArrayList<>(List.of(units * 4L + 14L, units * 9L + 36L, units * 1L + 13L, units * 1L + 1L, units * 2L + 33L)), units * 3L + 4L);
        score += chunkByLoadContainerSlottingRes.size();
        long inspectContainerStandMaskRes = VTSContainerValidator.inspectContainerStandMask(1860L, 2620L);
        score += inspectContainerStandMaskRes;
        long countSwitchesContainerRes = VTSContainer.countSwitchesContainer(new ArrayList<>(List.of(units * 8L + 6L, units * 7L + 1L, units * 1L + 36L)));
        score += countSwitchesContainerRes;
        String routeContainerGalleyRes = VTSContainerPolicy.routeContainerGalley(1075L, 1371L, 1407L);
        notes = notes + ("|" + routeContainerGalleyRes);
        long excessContainerSectorRes = VTSContainerJob.excessContainerSector(new ArrayList<>(List.of(units * 5L + 30L, units * 9L + 30L, units * 8L + 6L, units * 9L + 21L)), units * 3L + 32L);
        score += excessContainerSectorRes;
        double turnBufferMinContainerBlockRes = VTSContainerCalc.turnBufferMinContainerBlock((double) units * 2.58 + 25.5, (double) units * 1.64 + 28.4, (double) units * 3.98 + 25.1, (double) units * 3.16 + 5.6);
        score += (long) turnBufferMinContainerBlockRes;
        long respondContainerSlotWeightRes = VTSContainerHandler.respondContainerSlotWeight("seal", units * 9L + 4L, units * 1L + 35L);
        score += respondContainerSlotWeightRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // Container review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunContainerTurnRes = VTSContainerSchedule.nextRunContainerTurn(2056L);
        score += nextRunContainerTurnRes;
        long excessContainerCrewRes = VTSContainerJob.excessContainerCrew(new ArrayList<>(List.of(units * 4L + 5L, units * 1L + 25L, units * 6L + 31L, units * 2L + 30L)), units * 9L + 39L);
        score += excessContainerCrewRes;
        String respondContainerCabinRes = VTSContainerHandler.respondContainerCabin("unknown", units * 7L + 13L);
        notes = notes + ("," + respondContainerCabinRes);
        long priceContainerSlotFactorRes = VTSContainer.priceContainerSlotFactor(units * 1L + 26L);
        score += priceContainerSlotFactorRes;
        double takeoffMassKgContainerMealRes = VTSContainerCalc.takeoffMassKgContainerMeal((double) units * 3.78 + 1.5, (double) units * 3.31 + 19.8, (double) units * 2.19 + 25.0, (double) units * 3.04 + 7.7);
        score += (long) takeoffMassKgContainerMealRes;
        boolean checkContainerFuelOkRes = VTSContainerValidator.checkContainerFuelOk(1682L, 936L);
        if (checkContainerFuelOkRes) score += 1L;
        String wrapContainerRerouteRes = VTSContainerAdapter.wrapContainerReroute("HANGAR", units * 4L + 28L);
        notes = notes + ("/" + wrapContainerRerouteRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // Container review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectContainerBlockRes = VTSContainerValidator.inspectContainerBlock(81L, 144L);
        if (inspectContainerBlockRes) score += 3L;
        long sampledSumContainerCrewRes = VTSContainerJob.sampledSumContainerCrew(new ArrayList<>(List.of(units * 4L + 20L, units * 4L + 28L, units * 9L + 26L)));
        score += sampledSumContainerCrewRes;
        long bestOfferContainerRes = VTSContainer.bestOfferContainer(2609L, 300L, true);
        score += bestOfferContainerRes;
        String classifyContainerLoadRes = VTSContainer.classifyContainerLoad((double) units * 2.45 + 25.3, (double) units * 3.08 + 22.8, (double) units * 2.74 + 9.4);
        notes = notes + (";" + classifyContainerLoadRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewContainer(String caseId, long units) {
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
