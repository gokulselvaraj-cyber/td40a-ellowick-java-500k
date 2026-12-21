package com.vantersea.loungecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoDeniedBoarding: runs every rule and layer of the entity in steps. */
public final class VTSCargoDeniedBoardingReview {
    private VTSCargoDeniedBoardingReview() {}

    // CargoDeniedBoarding review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCargoDeniedBoardingFuelOkRes = VTSCargoDeniedBoardingValidator.inspectCargoDeniedBoardingFuelOk(units * 1L + 26L, units * 1L + 22L);
        if (inspectCargoDeniedBoardingFuelOkRes) score += 5L;
        long missedRunsCargoDeniedBoardingRadarRes = VTSCargoDeniedBoardingSchedule.missedRunsCargoDeniedBoardingRadar(units * 1L + 4L, units * 9L + 39L);
        score += missedRunsCargoDeniedBoardingRadarRes;
        String snapshotCargoDeniedBoardingMealRes = VTSCargoDeniedBoardingMapper.snapshotCargoDeniedBoardingMeal(units * 9L + 22L, units * 6L + 7L, units * 4L + 22L);
        notes = notes + (";" + snapshotCargoDeniedBoardingMealRes);
        long collapseRepeatsCargoDeniedBoardingUpgradeRes = VTSCargoDeniedBoardingJob.collapseRepeatsCargoDeniedBoardingUpgrade(new ArrayList<>(List.of(units * 7L + 38L, units * 6L + 2L, units * 4L + 27L, units * 8L + 39L, units * 6L + 4L)));
        score += collapseRepeatsCargoDeniedBoardingUpgradeRes;
        String judgeCargoDeniedBoardingTurnLadderRes = VTSCargoDeniedBoardingPolicy.judgeCargoDeniedBoardingTurnLadder(1237L, 2389L);
        notes = notes + ("," + judgeCargoDeniedBoardingTurnLadderRes);
        String trailCargoDeniedBoardingGalleyRes = VTSCargoDeniedBoardingAuditHook.trailCargoDeniedBoardingGalley("desk", "ops", 1446L, 2861L);
        notes = notes + (";" + trailCargoDeniedBoardingGalleyRes);
        long nextRunCargoDeniedBoardingTailRes = VTSCargoDeniedBoardingSchedule.nextRunCargoDeniedBoardingTail(826L);
        score += nextRunCargoDeniedBoardingTailRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoDeniedBoardingSlottingRes = VTSCargoDeniedBoardingMapper.digestCargoDeniedBoardingSlotting(units * 5L + 40L, units * 2L + 18L, units * 7L + 39L);
        notes = notes + (";" + digestCargoDeniedBoardingSlottingRes);
        String wrapCargoDeniedBoardingSlottingRes = VTSCargoDeniedBoardingAdapter.wrapCargoDeniedBoardingSlotting("MILEAGE", units * 5L + 38L);
        notes = notes + ("|" + wrapCargoDeniedBoardingSlottingRes);
        String calendarCargoDeniedBoardingRes = VTSCargoDeniedBoarding.calendarCargoDeniedBoarding(units * 1L + 39L, units * 2L + 33L);
        notes = notes + ("," + calendarCargoDeniedBoardingRes);
        long inspectCargoDeniedBoardingTowErrorsRes = VTSCargoDeniedBoardingValidator.inspectCargoDeniedBoardingTowErrors(705L, 1912L, 680L);
        score += inspectCargoDeniedBoardingTowErrorsRes;
        long averageCargoDeniedBoardingWeightedRes = VTSCargoDeniedBoarding.averageCargoDeniedBoardingWeighted(new ArrayList<>(List.of(31L, 16L, 61L)), new ArrayList<>(List.of(80L, 88L, 70L, 65L)));
        score += averageCargoDeniedBoardingWeightedRes;
        long nextOpenDayCargoDeniedBoardingMealRes = VTSCargoDeniedBoardingSchedule.nextOpenDayCargoDeniedBoardingMeal(145L, new ArrayList<>(List.of(45L, 78L, 2L, 4L)));
        score += nextOpenDayCargoDeniedBoardingMealRes;
        boolean canProcessCargoDeniedBoardingRes = VTSCargoDeniedBoarding.canProcessCargoDeniedBoarding(1618L, 1260L, 2569L);
        if (canProcessCargoDeniedBoardingRes) score += 3L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoDeniedBoardingUpliftRes = VTSCargoDeniedBoardingCalc.tripFuelKgCargoDeniedBoardingUplift((double) units * 1.41 + 11.7, (double) units * 3.85 + 12.5, (double) units * 1.82 + 12.0, (double) units * 2.38 + 21.5);
        score += (long) tripFuelKgCargoDeniedBoardingUpliftRes;
        long modularCargoDeniedBoardingKeyRes = VTSCargoDeniedBoarding.modularCargoDeniedBoardingKey(1014L);
        score += modularCargoDeniedBoardingKeyRes;
        double deiceFluidLitresCargoDeniedBoardingLoungeRes = VTSCargoDeniedBoardingCalc.deiceFluidLitresCargoDeniedBoardingLounge((double) units * 2.34 + 8.2, (double) units * 2.37 + 28.0, (double) units * 3.16 + 3.1);
        score += (long) deiceFluidLitresCargoDeniedBoardingLoungeRes;
        long carryOverCargoDeniedBoardingRes = VTSCargoDeniedBoarding.carryOverCargoDeniedBoarding(743L, 2539L, 2386L);
        score += carryOverCargoDeniedBoardingRes;
        long collapseRepeatsCargoDeniedBoardingMileageRes = VTSCargoDeniedBoardingJob.collapseRepeatsCargoDeniedBoardingMileage(new ArrayList<>(List.of(units * 9L + 38L, units * 5L + 8L, units * 5L + 31L, units * 2L + 9L, units * 8L + 14L)));
        score += collapseRepeatsCargoDeniedBoardingMileageRes;
        long reconcileCargoDeniedBoardingRes = VTSCargoDeniedBoarding.reconcileCargoDeniedBoarding(new ArrayList<>(List.of(34L, 89L, 17L, 10L, 66L)), new ArrayList<>(List.of(84L, 1L, 9L, 37L, 34L)), 549L);
        score += reconcileCargoDeniedBoardingRes;
        long handleCargoDeniedBoardingPushbackAmountRes = VTSCargoDeniedBoardingHandler.handleCargoDeniedBoardingPushbackAmount("unknown", units * 4L + 28L, units * 2L + 38L);
        score += handleCargoDeniedBoardingPushbackAmountRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactCargoDeniedBoardingSlottingStrictRes = VTSCargoDeniedBoardingHandler.reactCargoDeniedBoardingSlottingStrict("load", 1658L, 39L);
        notes = notes + (";" + reactCargoDeniedBoardingSlottingStrictRes);
        long interpolateCargoDeniedBoardingRes = VTSCargoDeniedBoarding.interpolateCargoDeniedBoarding(68L);
        score += interpolateCargoDeniedBoardingRes;
        long receiveCargoDeniedBoardingBeltWeightRes = VTSCargoDeniedBoardingHandler.receiveCargoDeniedBoardingBeltWeight("unknown", 142L, 2267L);
        score += receiveCargoDeniedBoardingBeltWeightRes;
        String digestCargoDeniedBoardingWeatherRes = VTSCargoDeniedBoardingMapper.digestCargoDeniedBoardingWeather(units * 9L + 32L, units * 6L + 10L);
        notes = notes + (";" + digestCargoDeniedBoardingWeatherRes);
        boolean inspectCargoDeniedBoardingCargoOkRes = VTSCargoDeniedBoardingValidator.inspectCargoDeniedBoardingCargoOk(units * 6L + 17L, units * 6L + 31L, units * 8L + 15L);
        if (inspectCargoDeniedBoardingCargoOkRes) score += 3L;
        String summaryCargoDeniedBoardingTurnRes = VTSCargoDeniedBoardingMapper.summaryCargoDeniedBoardingTurn(units * 6L + 31L, units * 3L + 24L, units * 9L + 32L);
        notes = notes + ("/" + summaryCargoDeniedBoardingTurnRes);
        String negotiateCargoDeniedBoardingDispatchRes = VTSCargoDeniedBoardingAdapter.negotiateCargoDeniedBoardingDispatch(450L, "TOW");
        notes = notes + ("|" + negotiateCargoDeniedBoardingDispatchRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoDeniedBoardingBlockRes = VTSCargoDeniedBoardingJob.collapseRepeatsCargoDeniedBoardingBlock(new ArrayList<>(List.of(units * 8L + 26L, units * 4L + 5L, units * 7L + 12L, units * 1L + 12L)));
        score += collapseRepeatsCargoDeniedBoardingBlockRes;
        String vetCargoDeniedBoardingTurnVerdictRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingTurnVerdict(units * 7L + 15L, units * 3L + 11L, units * 4L + 2L);
        notes = notes + ("|" + vetCargoDeniedBoardingTurnVerdictRes);
        long bandIndexCargoDeniedBoardingRes = VTSCargoDeniedBoarding.bandIndexCargoDeniedBoarding(units * 3L + 24L, new ArrayList<>(List.of(units * 6L + 17L, units * 3L + 36L, units * 9L + 11L)));
        score += bandIndexCargoDeniedBoardingRes;
        long sampledSumCargoDeniedBoardingHangarRes = VTSCargoDeniedBoardingJob.sampledSumCargoDeniedBoardingHangar(new ArrayList<>(List.of(units * 1L + 3L, units * 1L + 39L, units * 8L + 24L, units * 8L + 18L, units * 4L + 8L)));
        score += sampledSumCargoDeniedBoardingHangarRes;
        double yieldPerMileCargoDeniedBoardingRerouteRes = VTSCargoDeniedBoardingCalc.yieldPerMileCargoDeniedBoardingReroute((double) units * 0.94 + 4.1, (double) units * 3.65 + 3.2);
        score += (long) yieldPerMileCargoDeniedBoardingRerouteRes;
        String classifyCargoDeniedBoardingPushbackMemberRes = VTSCargoDeniedBoardingPolicy.classifyCargoDeniedBoardingPushbackMember(1256L, 2535L, false);
        notes = notes + (";" + classifyCargoDeniedBoardingPushbackMemberRes);
        String slotForCargoDeniedBoardingRes = VTSCargoDeniedBoarding.slotForCargoDeniedBoarding(851L, 6L);
        notes = notes + ("|" + slotForCargoDeniedBoardingRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCargoDeniedBoardingRes = VTSCargoDeniedBoarding.withinLimitCargoDeniedBoarding((double) units * 3.49 + 9.3, (double) units * 1.43 + 9.7, (double) units * 2.5 + 11.9);
        if (withinLimitCargoDeniedBoardingRes) score += 3L;
        List<Long> tallyBandsCargoDeniedBoardingUpliftRes = VTSCargoDeniedBoardingJob.tallyBandsCargoDeniedBoardingUplift(new ArrayList<>(List.of(units * 1L + 30L, units * 8L + 5L, units * 7L + 32L, units * 3L + 40L, units * 2L + 32L)));
        score += tallyBandsCargoDeniedBoardingUpliftRes.size();
        long ladderCargoDeniedBoardingChargeRes = VTSCargoDeniedBoarding.ladderCargoDeniedBoardingCharge(2282L, 693L);
        score += ladderCargoDeniedBoardingChargeRes;
        boolean respondCargoDeniedBoardingBoardingAcceptsRes = VTSCargoDeniedBoardingHandler.respondCargoDeniedBoardingBoardingAccepts("volunteer", 1542L, 565L);
        if (respondCargoDeniedBoardingBoardingAcceptsRes) score += 7L;
        List<Long> chunkByLoadCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingJob.chunkByLoadCargoDeniedBoardingBag(new ArrayList<>(List.of(units * 5L + 18L, units * 3L + 1L, units * 8L + 37L)), units * 6L + 4L);
        score += chunkByLoadCargoDeniedBoardingBagRes.size();
        long sampledSumCargoDeniedBoardingMileageRes = VTSCargoDeniedBoardingJob.sampledSumCargoDeniedBoardingMileage(new ArrayList<>(List.of(units * 4L + 6L, units * 3L + 25L, units * 5L + 34L, units * 4L + 38L, units * 5L + 33L)));
        score += sampledSumCargoDeniedBoardingMileageRes;
        long excessCargoDeniedBoardingUpgradeRes = VTSCargoDeniedBoardingJob.excessCargoDeniedBoardingUpgrade(new ArrayList<>(List.of(units * 2L + 17L, units * 7L + 31L, units * 4L + 35L)), units * 6L + 2L);
        score += excessCargoDeniedBoardingUpgradeRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoDeniedBoardingFuelRes = VTSCargoDeniedBoardingSchedule.nextRunCargoDeniedBoardingFuel(2997L);
        score += nextRunCargoDeniedBoardingFuelRes;
        String snapshotCargoDeniedBoardingMileageRes = VTSCargoDeniedBoardingMapper.snapshotCargoDeniedBoardingMileage(units * 3L + 26L, units * 1L + 24L);
        notes = notes + ("," + snapshotCargoDeniedBoardingMileageRes);
        double yieldPerMileCargoDeniedBoardingGateRes = VTSCargoDeniedBoardingCalc.yieldPerMileCargoDeniedBoardingGate((double) units * 2.25 + 2.0, (double) units * 3.71 + 7.3);
        score += (long) yieldPerMileCargoDeniedBoardingGateRes;
        String snapshotCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingMapper.snapshotCargoDeniedBoardingBag(units * 5L + 36L, units * 4L + 6L);
        notes = notes + ("|" + snapshotCargoDeniedBoardingBagRes);
        String snapshotCargoDeniedBoardingGalleyRes = VTSCargoDeniedBoardingMapper.snapshotCargoDeniedBoardingGalley(units * 2L + 10L, units * 9L + 11L, units * 4L + 29L);
        notes = notes + ("|" + snapshotCargoDeniedBoardingGalleyRes);
        String classifyCargoDeniedBoardingGalleyTreeRes = VTSCargoDeniedBoardingPolicy.classifyCargoDeniedBoardingGalleyTree(units * 3L + 38L, units * 6L + 24L, units * 6L + 4L);
        notes = notes + ("/" + classifyCargoDeniedBoardingGalleyTreeRes);
        long absorbCargoDeniedBoardingManifestWeightRes = VTSCargoDeniedBoardingHandler.absorbCargoDeniedBoardingManifestWeight("rebook", units * 7L + 28L, units * 6L + 9L);
        score += absorbCargoDeniedBoardingManifestWeightRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingAdapter.decodeCargoDeniedBoardingBag("CALLED");
        score += decodeCargoDeniedBoardingBagRes;
        boolean isDueCargoDeniedBoardingPushbackRes = VTSCargoDeniedBoardingSchedule.isDueCargoDeniedBoardingPushback(603L, 2317L, 1090L);
        if (isDueCargoDeniedBoardingPushbackRes) score += 6L;
        double turnBufferMinCargoDeniedBoardingGalleyRes = VTSCargoDeniedBoardingCalc.turnBufferMinCargoDeniedBoardingGalley((double) units * 3.28 + 21.4, (double) units * 1.62 + 15.9, (double) units * 3.26 + 17.0, (double) units * 0.75 + 15.3);
        score += (long) turnBufferMinCargoDeniedBoardingGalleyRes;
        long missedRunsCargoDeniedBoardingDispatchRes = VTSCargoDeniedBoardingSchedule.missedRunsCargoDeniedBoardingDispatch(2361L, 2442L);
        score += missedRunsCargoDeniedBoardingDispatchRes;
        long sampledSumCargoDeniedBoardingUpgradeRes = VTSCargoDeniedBoardingJob.sampledSumCargoDeniedBoardingUpgrade(new ArrayList<>(List.of(units * 7L + 32L, units * 6L + 20L, units * 6L + 7L)));
        score += sampledSumCargoDeniedBoardingUpgradeRes;
        List<Long> allocateCargoDeniedBoardingRes = VTSCargoDeniedBoarding.allocateCargoDeniedBoarding(2735L, new ArrayList<>(List.of(83L, 58L, 2L, 17L, 12L)));
        score += allocateCargoDeniedBoardingRes.size();
        String wrapCargoDeniedBoardingUpgradeRes = VTSCargoDeniedBoardingAdapter.wrapCargoDeniedBoardingUpgrade("WEATHER", 1561L);
        notes = notes + ("," + wrapCargoDeniedBoardingUpgradeRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCargoDeniedBoardingOutlookRes = VTSCargoDeniedBoarding.trendCargoDeniedBoardingOutlook(new ArrayList<>(List.of(50L, 20L, 75L)), 2963L);
        score += trendCargoDeniedBoardingOutlookRes;
        boolean receiveCargoDeniedBoardingLoadAcceptsRes = VTSCargoDeniedBoardingHandler.receiveCargoDeniedBoardingLoadAccepts("unknown", 2535L, 2970L);
        if (receiveCargoDeniedBoardingLoadAcceptsRes) score += 4L;
        double deiceFluidLitresCargoDeniedBoardingTurnRes = VTSCargoDeniedBoardingCalc.deiceFluidLitresCargoDeniedBoardingTurn((double) units * 1.84 + 9.9, (double) units * 3.94 + 7.3, (double) units * 3.51 + 26.6);
        score += (long) deiceFluidLitresCargoDeniedBoardingTurnRes;
        long rankCargoDeniedBoardingRes = VTSCargoDeniedBoarding.rankCargoDeniedBoarding(units * 5L + 17L, units * 1L + 17L, units * 9L + 31L, (units % 2L) == 0L);
        score += rankCargoDeniedBoardingRes;
        boolean vetCargoDeniedBoardingLoadOkRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingLoadOk(units * 1L + 25L, units * 8L + 7L, units * 3L + 35L);
        if (vetCargoDeniedBoardingLoadOkRes) score += 5L;
        String inspectCargoDeniedBoardingDeiceVerdictRes = VTSCargoDeniedBoardingValidator.inspectCargoDeniedBoardingDeiceVerdict(241L, 1629L, 2866L);
        notes = notes + (";" + inspectCargoDeniedBoardingDeiceVerdictRes);
        long absorbCargoDeniedBoardingTailWeightRes = VTSCargoDeniedBoardingHandler.absorbCargoDeniedBoardingTailWeight("cabin", units * 5L + 17L, units * 1L + 15L);
        score += absorbCargoDeniedBoardingTailWeightRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreCargoDeniedBoardingRes = VTSCargoDeniedBoarding.scoreCargoDeniedBoarding(units * 3L + 27L, units * 3L + 7L, units * 1L + 7L, (units % 2L) == 1L);
        score += scoreCargoDeniedBoardingRes;
        List<Long> apportionCargoDeniedBoardingLinesRes = VTSCargoDeniedBoarding.apportionCargoDeniedBoardingLines(1731L, new ArrayList<>(List.of(19L, 67L, 48L, 72L, 49L)));
        score += apportionCargoDeniedBoardingLinesRes.size();
        long pointsLoadingCargoDeniedBoardingRes = VTSCargoDeniedBoarding.pointsLoadingCargoDeniedBoarding(2725L, 936L);
        score += pointsLoadingCargoDeniedBoardingRes;
        long steppedPenaltyCargoDeniedBoardingRes = VTSCargoDeniedBoarding.steppedPenaltyCargoDeniedBoarding(2895L, 2645L);
        score += steppedPenaltyCargoDeniedBoardingRes;
        String decideCargoDeniedBoardingTaxiScoreRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingTaxiScore(units * 3L + 5L, units * 3L + 35L, units * 6L + 31L);
        notes = notes + ("/" + decideCargoDeniedBoardingTaxiScoreRes);
        boolean screenCargoDeniedBoardingPushbackRes = VTSCargoDeniedBoardingValidator.screenCargoDeniedBoardingPushback(546L, 351L);
        if (screenCargoDeniedBoardingPushbackRes) score += 6L;
        long nextOpenDayCargoDeniedBoardingTurnRes = VTSCargoDeniedBoardingSchedule.nextOpenDayCargoDeniedBoardingTurn(units * 1L + 26L, new ArrayList<>(List.of(units * 2L + 24L, units * 8L + 25L, units * 4L + 2L)));
        score += nextOpenDayCargoDeniedBoardingTurnRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoDeniedBoardingGateRes = VTSCargoDeniedBoardingCalc.deiceFluidLitresCargoDeniedBoardingGate((double) units * 2.71 + 7.5, (double) units * 3.55 + 17.2, (double) units * 0.77 + 2.9);
        score += (long) deiceFluidLitresCargoDeniedBoardingGateRes;
        String encodeCargoDeniedBoardingDispatchRerouteRes = VTSCargoDeniedBoardingAdapter.encodeCargoDeniedBoardingDispatchReroute(units * 6L + 17L);
        notes = notes + ("," + encodeCargoDeniedBoardingDispatchRerouteRes);
        String wrapCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingAdapter.wrapCargoDeniedBoardingBag("APRON", 430L);
        notes = notes + ("," + wrapCargoDeniedBoardingBagRes);
        double yieldPerMileCargoDeniedBoardingTowRes = VTSCargoDeniedBoardingCalc.yieldPerMileCargoDeniedBoardingTow((double) units * 3.63 + 28.4, (double) units * 0.54 + 5.8);
        score += (long) yieldPerMileCargoDeniedBoardingTowRes;
        long prorateCargoDeniedBoardingDaysRes = VTSCargoDeniedBoarding.prorateCargoDeniedBoardingDays(2873L, 293L, 2020L);
        score += prorateCargoDeniedBoardingDaysRes;
        String vetCargoDeniedBoardingGalleyNotesRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingGalleyNotes(966L, 1501L);
        notes = notes + (";" + vetCargoDeniedBoardingGalleyNotesRes);
        long nextOpenDayCargoDeniedBoardingHoldRes = VTSCargoDeniedBoardingSchedule.nextOpenDayCargoDeniedBoardingHold(535L, new ArrayList<>(List.of(72L, 80L, 31L, 12L)));
        score += nextOpenDayCargoDeniedBoardingHoldRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoDeniedBoardingPriorityRes = VTSCargoDeniedBoarding.weighCargoDeniedBoardingPriority(units * 8L + 10L, units * 8L + 23L, units * 1L + 14L, (units % 2L) == 0L);
        score += weighCargoDeniedBoardingPriorityRes;
        String exportCargoDeniedBoardingApronRes = VTSCargoDeniedBoardingMapper.exportCargoDeniedBoardingApron(units * 3L + 18L, units * 7L + 36L);
        notes = notes + ("|" + exportCargoDeniedBoardingApronRes);
        String decideCargoDeniedBoardingWeatherMemberRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingWeatherMember(units * 2L + 39L, units * 3L + 5L, (units % 2L) == 0L);
        notes = notes + ("," + decideCargoDeniedBoardingWeatherMemberRes);
        String classifyCargoDeniedBoardingRampLadderRes = VTSCargoDeniedBoardingPolicy.classifyCargoDeniedBoardingRampLadder(units * 5L + 34L, units * 2L + 2L);
        notes = notes + ("|" + classifyCargoDeniedBoardingRampLadderRes);
        String decideCargoDeniedBoardingHoldScoreRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingHoldScore(2460L, 847L, 1654L);
        notes = notes + (";" + decideCargoDeniedBoardingHoldScoreRes);
        long accrueLateCargoDeniedBoardingRes = VTSCargoDeniedBoarding.accrueLateCargoDeniedBoarding(units * 4L + 29L, units * 6L + 37L);
        score += accrueLateCargoDeniedBoardingRes;
        long excessCargoDeniedBoardingApronRes = VTSCargoDeniedBoardingJob.excessCargoDeniedBoardingApron(new ArrayList<>(List.of(units * 5L + 8L, units * 6L + 3L, units * 1L + 34L, units * 5L + 30L)), units * 8L + 25L);
        score += excessCargoDeniedBoardingApronRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoDeniedBoardingDeiceRes = VTSCargoDeniedBoardingJob.excessCargoDeniedBoardingDeice(new ArrayList<>(List.of(units * 2L + 13L, units * 3L + 29L, units * 9L + 9L, units * 5L + 39L)), units * 7L + 23L);
        score += excessCargoDeniedBoardingDeiceRes;
        String gradeCargoDeniedBoardingHoldLadderRes = VTSCargoDeniedBoardingPolicy.gradeCargoDeniedBoardingHoldLadder(1749L, 1353L);
        notes = notes + ("|" + gradeCargoDeniedBoardingHoldLadderRes);
        double ancillaryShareCargoDeniedBoardingHoldRes = VTSCargoDeniedBoardingCalc.ancillaryShareCargoDeniedBoardingHold((double) units * 1.27 + 14.9, (double) units * 1.16 + 7.5);
        score += (long) ancillaryShareCargoDeniedBoardingHoldRes;
        String negotiateCargoDeniedBoardingPaxRes = VTSCargoDeniedBoardingAdapter.negotiateCargoDeniedBoardingPax(255L, "UPLIFT");
        notes = notes + (";" + negotiateCargoDeniedBoardingPaxRes);
        String exportCargoDeniedBoardingTailRes = VTSCargoDeniedBoardingMapper.exportCargoDeniedBoardingTail(units * 2L + 35L, units * 5L + 8L);
        notes = notes + ("/" + exportCargoDeniedBoardingTailRes);
        String encodeCargoDeniedBoardingDispatchRes = VTSCargoDeniedBoardingAdapter.encodeCargoDeniedBoardingDispatch(units * 8L + 14L);
        notes = notes + (";" + encodeCargoDeniedBoardingDispatchRes);
        long collapseRepeatsCargoDeniedBoardingKioskRes = VTSCargoDeniedBoardingJob.collapseRepeatsCargoDeniedBoardingKiosk(new ArrayList<>(List.of(units * 2L + 4L, units * 6L + 30L, units * 4L + 4L, units * 4L + 9L)));
        score += collapseRepeatsCargoDeniedBoardingKioskRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCargoDeniedBoardingGalleyRes = VTSCargoDeniedBoardingCalc.bagExcessFeeCargoDeniedBoardingGalley((double) units * 1.38 + 18.2, (double) units * 3.45 + 9.2, (double) units * 2.43 + 15.1, (double) units * 3.29 + 13.3);
        score += (long) bagExcessFeeCargoDeniedBoardingGalleyRes;
        long screenCargoDeniedBoardingDispatchErrorsRes = VTSCargoDeniedBoardingValidator.screenCargoDeniedBoardingDispatchErrors(units * 4L + 21L, units * 2L + 39L);
        score += screenCargoDeniedBoardingDispatchErrorsRes;
        long freeUnitCargoDeniedBoardingRes = VTSCargoDeniedBoarding.freeUnitCargoDeniedBoarding(units * 9L + 36L, units * 7L + 4L);
        score += freeUnitCargoDeniedBoardingRes;
        long envelopeSumCargoDeniedBoardingTowRes = VTSCargoDeniedBoardingAdapter.envelopeSumCargoDeniedBoardingTow(new ArrayList<>(List.of(units * 7L + 12L, units * 1L + 26L, units * 3L + 34L)));
        score += envelopeSumCargoDeniedBoardingTowRes;
        List<Long> tallyBandsCargoDeniedBoardingStandRes = VTSCargoDeniedBoardingJob.tallyBandsCargoDeniedBoardingStand(new ArrayList<>(List.of(units * 7L + 28L, units * 4L + 37L, units * 1L + 36L)));
        score += tallyBandsCargoDeniedBoardingStandRes.size();
        long runningBalanceCargoDeniedBoardingSectorRes = VTSCargoDeniedBoardingJob.runningBalanceCargoDeniedBoardingSector(new ArrayList<>(List.of(units * 2L + 20L, units * 2L + 1L, units * 6L + 10L, units * 6L + 6L)), units * 4L + 19L);
        score += runningBalanceCargoDeniedBoardingSectorRes;
        boolean vetCargoDeniedBoardingDispatchRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingDispatch(1884L, 33L);
        if (vetCargoDeniedBoardingDispatchRes) score += 9L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoDeniedBoardingSectorRes = VTSCargoDeniedBoardingAdapter.negotiateCargoDeniedBoardingSector(2101L, "UPGRADE");
        notes = notes + (";" + negotiateCargoDeniedBoardingSectorRes);
        boolean reactCargoDeniedBoardingSlottingAcceptsRes = VTSCargoDeniedBoardingHandler.reactCargoDeniedBoardingSlottingAccepts("rebook", 1491L, 1798L);
        if (reactCargoDeniedBoardingSlottingAcceptsRes) score += 3L;
        long sampledSumCargoDeniedBoardingTailRes = VTSCargoDeniedBoardingJob.sampledSumCargoDeniedBoardingTail(new ArrayList<>(List.of(4L, 16L, 15L, 15L, 74L)));
        score += sampledSumCargoDeniedBoardingTailRes;
        String digestCargoDeniedBoardingLoungeRes = VTSCargoDeniedBoardingMapper.digestCargoDeniedBoardingLounge(units * 5L + 14L, units * 1L + 36L);
        notes = notes + ("/" + digestCargoDeniedBoardingLoungeRes);
        String checkpointCargoDeniedBoardingHangarRes = VTSCargoDeniedBoardingAuditHook.checkpointCargoDeniedBoardingHangar("ops", 2231L);
        notes = notes + ("|" + checkpointCargoDeniedBoardingHangarRes);
        String absorbCargoDeniedBoardingDeiceRes = VTSCargoDeniedBoardingHandler.absorbCargoDeniedBoardingDeice("unknown", 1407L);
        notes = notes + ("|" + absorbCargoDeniedBoardingDeiceRes);
        long staggerCargoDeniedBoardingRes = VTSCargoDeniedBoarding.staggerCargoDeniedBoarding(units * 1L + 10L, units * 7L + 14L, units * 2L + 5L);
        score += staggerCargoDeniedBoardingRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingAuditHook.auditCargoDeniedBoardingBag(caseId + "-b", caseId + "-a", units * 6L + 27L, units * 2L + 28L);
        notes = notes + ("," + auditCargoDeniedBoardingBagRes);
        String snapshotCargoDeniedBoardingTaxiRes = VTSCargoDeniedBoardingMapper.snapshotCargoDeniedBoardingTaxi(units * 9L + 36L, units * 3L + 22L, units * 8L + 24L);
        notes = notes + (";" + snapshotCargoDeniedBoardingTaxiRes);
        String decideCargoDeniedBoardingUpgradeScoreRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingUpgradeScore(units * 3L + 30L, units * 3L + 4L, units * 9L + 2L);
        notes = notes + ("/" + decideCargoDeniedBoardingUpgradeScoreRes);
        double reserveFuelKgCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingCalc.reserveFuelKgCargoDeniedBoardingBag((double) units * 2.43 + 5.3, (double) units * 0.68 + 23.6, (double) units * 2.42 + 26.2);
        score += (long) reserveFuelKgCargoDeniedBoardingBagRes;
        String validateCargoDeniedBoardingStandVerdictRes = VTSCargoDeniedBoardingValidator.validateCargoDeniedBoardingStandVerdict(units * 2L + 7L, units * 8L + 26L);
        notes = notes + (";" + validateCargoDeniedBoardingStandVerdictRes);
        String decideCargoDeniedBoardingStandLadderRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingStandLadder(units * 4L + 25L, units * 9L + 40L);
        notes = notes + (";" + decideCargoDeniedBoardingStandLadderRes);
        long bucketCargoDeniedBoardingRes = VTSCargoDeniedBoarding.bucketCargoDeniedBoarding(848L, 85L);
        score += bucketCargoDeniedBoardingRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoDeniedBoardingDeiceRes = VTSCargoDeniedBoardingJob.tallyBandsCargoDeniedBoardingDeice(new ArrayList<>(List.of(units * 5L + 34L, units * 4L + 8L, units * 1L + 8L, units * 8L + 32L)));
        score += tallyBandsCargoDeniedBoardingDeiceRes.size();
        boolean flagRepeatCargoDeniedBoardingRes = VTSCargoDeniedBoarding.flagRepeatCargoDeniedBoarding(new ArrayList<>(List.of(units * 9L + 8L, units * 7L + 32L, units * 8L + 29L)), units * 9L + 6L, units * 5L + 20L);
        if (flagRepeatCargoDeniedBoardingRes) score += 4L;
        String checkpointCargoDeniedBoardingRerouteRes = VTSCargoDeniedBoardingAuditHook.checkpointCargoDeniedBoardingReroute("ops", 489L);
        notes = notes + ("," + checkpointCargoDeniedBoardingRerouteRes);
        double deiceFluidLitresCargoDeniedBoardingGateBoardingRes = VTSCargoDeniedBoardingCalc.deiceFluidLitresCargoDeniedBoardingGateBoarding((double) units * 3.09 + 19.7, (double) units * 1.78 + 2.7, (double) units * 1.62 + 14.3);
        score += (long) deiceFluidLitresCargoDeniedBoardingGateBoardingRes;
        long fairShareCargoDeniedBoardingRes = VTSCargoDeniedBoarding.fairShareCargoDeniedBoarding(201L, 409L);
        score += fairShareCargoDeniedBoardingRes;
        String negotiateCargoDeniedBoardingRadarRes = VTSCargoDeniedBoardingAdapter.negotiateCargoDeniedBoardingRadar(2987L, "HOLD");
        notes = notes + ("|" + negotiateCargoDeniedBoardingRadarRes);
        double takeoffMassKgCargoDeniedBoardingCabinRes = VTSCargoDeniedBoardingCalc.takeoffMassKgCargoDeniedBoardingCabin((double) units * 2.36 + 3.0, (double) units * 3.91 + 18.1, (double) units * 3.58 + 19.1, (double) units * 3.59 + 18.3);
        score += (long) takeoffMassKgCargoDeniedBoardingCabinRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoDeniedBoardingLoadRes = VTSCargoDeniedBoardingMapper.digestCargoDeniedBoardingLoad(units * 3L + 36L, units * 5L + 30L, units * 8L + 12L);
        notes = notes + (";" + digestCargoDeniedBoardingLoadRes);
        double loadFactorPctCargoDeniedBoardingCargoRes = VTSCargoDeniedBoardingCalc.loadFactorPctCargoDeniedBoardingCargo((double) units * 3.37 + 15.3, (double) units * 1.59 + 8.9);
        score += (long) loadFactorPctCargoDeniedBoardingCargoRes;
        long nextOpenDayCargoDeniedBoardingBoardingRes = VTSCargoDeniedBoardingSchedule.nextOpenDayCargoDeniedBoardingBoarding(1556L, new ArrayList<>(List.of(39L, 76L, 24L)));
        score += nextOpenDayCargoDeniedBoardingBoardingRes;
        List<Long> chunkByLoadCargoDeniedBoardingDispatchRes = VTSCargoDeniedBoardingJob.chunkByLoadCargoDeniedBoardingDispatch(new ArrayList<>(List.of(units * 8L + 7L, units * 2L + 40L, units * 2L + 22L, units * 4L + 23L)), units * 4L + 34L);
        score += chunkByLoadCargoDeniedBoardingDispatchRes.size();
        long splitCargoDeniedBoardingChargeRes = VTSCargoDeniedBoarding.splitCargoDeniedBoardingCharge(1780L, 1109L, 2472L);
        score += splitCargoDeniedBoardingChargeRes;
        long tallyCargoDeniedBoardingTailRateRes = VTSCargoDeniedBoarding.tallyCargoDeniedBoardingTailRate(units * 3L + 18L);
        score += tallyCargoDeniedBoardingTailRateRes;
        long collapseRepeatsCargoDeniedBoardingGalleyRes = VTSCargoDeniedBoardingJob.collapseRepeatsCargoDeniedBoardingGalley(new ArrayList<>(List.of(units * 4L + 40L, units * 7L + 36L, units * 8L + 28L, units * 7L + 8L)));
        score += collapseRepeatsCargoDeniedBoardingGalleyRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoDeniedBoardingLoungeRes = VTSCargoDeniedBoardingAdapter.envelopeSumCargoDeniedBoardingLounge(new ArrayList<>(List.of(units * 9L + 40L, units * 7L + 38L, units * 2L + 14L, units * 2L + 20L, units * 1L + 34L)));
        score += envelopeSumCargoDeniedBoardingLoungeRes;
        long checkCargoDeniedBoardingFareMaskRes = VTSCargoDeniedBoardingValidator.checkCargoDeniedBoardingFareMask(552L, 724L);
        score += checkCargoDeniedBoardingFareMaskRes;
        long nextRunCargoDeniedBoardingGateRes = VTSCargoDeniedBoardingSchedule.nextRunCargoDeniedBoardingGate(units * 6L + 34L);
        score += nextRunCargoDeniedBoardingGateRes;
        long absorbCargoDeniedBoardingRadarWeightRes = VTSCargoDeniedBoardingHandler.absorbCargoDeniedBoardingRadarWeight("bag", 1964L, 2658L);
        score += absorbCargoDeniedBoardingRadarWeightRes;
        String windowNowCargoDeniedBoardingTaxiRes = VTSCargoDeniedBoardingSchedule.windowNowCargoDeniedBoardingTaxi(2078L, 1509L);
        notes = notes + (";" + windowNowCargoDeniedBoardingTaxiRes);
        String rateCargoDeniedBoardingRerouteLadderRes = VTSCargoDeniedBoardingPolicy.rateCargoDeniedBoardingRerouteLadder(1223L, 2777L);
        notes = notes + ("/" + rateCargoDeniedBoardingRerouteLadderRes);
        String decideCargoDeniedBoardingBeltRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingBelt(units * 9L + 27L, units * 3L + 9L, units * 5L + 21L);
        notes = notes + ("/" + decideCargoDeniedBoardingBeltRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoDeniedBoardingApronRes = VTSCargoDeniedBoardingAuditHook.auditCargoDeniedBoardingApron(caseId + "-b", caseId + "-b", units * 3L + 20L, units * 9L + 21L);
        notes = notes + ("/" + auditCargoDeniedBoardingApronRes);
        double yieldPerMileCargoDeniedBoardingTailRes = VTSCargoDeniedBoardingCalc.yieldPerMileCargoDeniedBoardingTail((double) units * 1.46 + 14.8, (double) units * 3.54 + 22.3);
        score += (long) yieldPerMileCargoDeniedBoardingTailRes;
        long ageCargoDeniedBoardingRes = VTSCargoDeniedBoarding.ageCargoDeniedBoarding(1990L, 161L);
        score += ageCargoDeniedBoardingRes;
        long sampledSumCargoDeniedBoardingGateRes = VTSCargoDeniedBoardingJob.sampledSumCargoDeniedBoardingGate(new ArrayList<>(List.of(units * 3L + 36L, units * 4L + 37L, units * 7L + 12L, units * 7L + 28L, units * 5L + 14L)));
        score += sampledSumCargoDeniedBoardingGateRes;
        String decideCargoDeniedBoardingTurnRes = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingTurn(296L, 621L, 1265L);
        notes = notes + ("|" + decideCargoDeniedBoardingTurnRes);
        String encodeCargoDeniedBoardingDispatchPushbackRes = VTSCargoDeniedBoardingAdapter.encodeCargoDeniedBoardingDispatchPushback(units * 5L + 2L);
        notes = notes + (";" + encodeCargoDeniedBoardingDispatchPushbackRes);
        long vetCargoDeniedBoardingFuelErrorsRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingFuelErrors(2387L, 273L, 2905L);
        score += vetCargoDeniedBoardingFuelErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoDeniedBoardingTurnRes = VTSCargoDeniedBoardingJob.chunkByLoadCargoDeniedBoardingTurn(new ArrayList<>(List.of(units * 5L + 37L, units * 9L + 18L, units * 4L + 1L)), units * 2L + 26L);
        score += chunkByLoadCargoDeniedBoardingTurnRes.size();
        String routeCargoDeniedBoardingBagLadderRes = VTSCargoDeniedBoardingPolicy.routeCargoDeniedBoardingBagLadder(units * 5L + 10L, units * 1L + 6L);
        notes = notes + (";" + routeCargoDeniedBoardingBagLadderRes);
        long countSwitchesCargoDeniedBoardingRes = VTSCargoDeniedBoarding.countSwitchesCargoDeniedBoarding(new ArrayList<>(List.of(units * 1L + 32L, units * 8L + 7L, units * 9L + 3L, units * 6L + 39L)));
        score += countSwitchesCargoDeniedBoardingRes;
        String trailCargoDeniedBoardingRampRes = VTSCargoDeniedBoardingAuditHook.trailCargoDeniedBoardingRamp("agent", "batch", 2368L, 299L);
        notes = notes + ("," + trailCargoDeniedBoardingRampRes);
        long penaltyCargoDeniedBoardingDelayRes = VTSCargoDeniedBoarding.penaltyCargoDeniedBoardingDelay(957L, 2934L);
        score += penaltyCargoDeniedBoardingDelayRes;
        long netDifferenceCargoDeniedBoardingRes = VTSCargoDeniedBoarding.netDifferenceCargoDeniedBoarding(new ArrayList<>(List.of(2L, 19L, 56L)), new ArrayList<>(List.of(85L, 41L, 67L, 88L, 20L)), 2980L);
        score += netDifferenceCargoDeniedBoardingRes;
        String classifyCargoDeniedBoardingHoldTreeRes = VTSCargoDeniedBoardingPolicy.classifyCargoDeniedBoardingHoldTree(283L, 2735L, 1167L);
        notes = notes + ("/" + classifyCargoDeniedBoardingHoldTreeRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCargoDeniedBoardingRes = VTSCargoDeniedBoarding.apportionCargoDeniedBoarding(60L, 502L, 2617L);
        score += apportionCargoDeniedBoardingRes;
        long receiveCargoDeniedBoardingDeiceWeightRes = VTSCargoDeniedBoardingHandler.receiveCargoDeniedBoardingDeiceWeight("rebook", units * 2L + 3L, units * 8L + 40L);
        score += receiveCargoDeniedBoardingDeiceWeightRes;
        long overflowCostCargoDeniedBoardingRes = VTSCargoDeniedBoarding.overflowCostCargoDeniedBoarding(units * 1L + 7L, units * 2L + 20L);
        score += overflowCostCargoDeniedBoardingRes;
        long excessCargoDeniedBoardingCargoRes = VTSCargoDeniedBoardingJob.excessCargoDeniedBoardingCargo(new ArrayList<>(List.of(72L, 58L, 54L)), 1122L);
        score += excessCargoDeniedBoardingCargoRes;
        long spreadOfCargoDeniedBoardingBagRes = VTSCargoDeniedBoardingJob.spreadOfCargoDeniedBoardingBag(new ArrayList<>(List.of(77L, 31L, 17L, 75L, 80L)));
        score += spreadOfCargoDeniedBoardingBagRes;
        String gradeCargoDeniedBoardingManifestLadderRes = VTSCargoDeniedBoardingPolicy.gradeCargoDeniedBoardingManifestLadder(units * 8L + 8L, units * 8L + 29L);
        notes = notes + ("|" + gradeCargoDeniedBoardingManifestLadderRes);
        long backoffCargoDeniedBoardingRes = VTSCargoDeniedBoarding.backoffCargoDeniedBoarding(238L, 2552L, 711L);
        score += backoffCargoDeniedBoardingRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoDeniedBoardingKioskRes = VTSCargoDeniedBoardingCalc.reserveFuelKgCargoDeniedBoardingKiosk((double) units * 3.17 + 4.0, (double) units * 0.54 + 26.8, (double) units * 1.14 + 8.2);
        score += (long) reserveFuelKgCargoDeniedBoardingKioskRes;
        boolean validateCargoDeniedBoardingKioskOkRes = VTSCargoDeniedBoardingValidator.validateCargoDeniedBoardingKioskOk(units * 2L + 33L, units * 1L + 40L);
        if (validateCargoDeniedBoardingKioskOkRes) score += 3L;
        long stepsPassedCargoDeniedBoardingRes = VTSCargoDeniedBoarding.stepsPassedCargoDeniedBoarding(1338L, new ArrayList<>(List.of(26L, 75L, 16L)));
        score += stepsPassedCargoDeniedBoardingRes;
        String stateOfServiceCargoDeniedBoardingRes = VTSCargoDeniedBoarding.stateOfServiceCargoDeniedBoarding(units * 2L + 15L, units * 7L + 30L);
        notes = notes + ("/" + stateOfServiceCargoDeniedBoardingRes);
        double loadFactorPctCargoDeniedBoardingMealRes = VTSCargoDeniedBoardingCalc.loadFactorPctCargoDeniedBoardingMeal((double) units * 2.13 + 16.0, (double) units * 2.55 + 8.7);
        score += (long) loadFactorPctCargoDeniedBoardingMealRes;
        long trimmedAverageCargoDeniedBoardingRes = VTSCargoDeniedBoarding.trimmedAverageCargoDeniedBoarding(new ArrayList<>(List.of(10L, 51L, 64L, 40L, 76L)), new ArrayList<>(List.of(48L, 66L, 59L, 84L, 19L)));
        score += trimmedAverageCargoDeniedBoardingRes;
        long reactCargoDeniedBoardingCabinAmountRes = VTSCargoDeniedBoardingHandler.reactCargoDeniedBoardingCabinAmount("rebook", 2336L, 366L);
        score += reactCargoDeniedBoardingCabinAmountRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoDeniedBoardingStandMemberRes = VTSCargoDeniedBoardingPolicy.rateCargoDeniedBoardingStandMember(771L, 2687L, false);
        notes = notes + ("," + rateCargoDeniedBoardingStandMemberRes);
        String inspectCargoDeniedBoardingRadarVerdictRes = VTSCargoDeniedBoardingValidator.inspectCargoDeniedBoardingRadarVerdict(2665L, 799L, 2917L);
        notes = notes + ("," + inspectCargoDeniedBoardingRadarVerdictRes);
        String severityCargoDeniedBoardingConnectRes = VTSCargoDeniedBoardingAuditHook.severityCargoDeniedBoardingConnect(caseId + "-c", units * 5L + 15L, units * 7L + 4L);
        notes = notes + ("|" + severityCargoDeniedBoardingConnectRes);
        String trailCargoDeniedBoardingManifestRes = VTSCargoDeniedBoardingAuditHook.trailCargoDeniedBoardingManifest("ops", "agent", 1208L, 1377L);
        notes = notes + ("/" + trailCargoDeniedBoardingManifestRes);
        boolean vetCargoDeniedBoardingBeltRes = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingBelt(1476L, 37L);
        if (vetCargoDeniedBoardingBeltRes) score += 4L;
        long handleCargoDeniedBoardingGateAmountRes = VTSCargoDeniedBoardingHandler.handleCargoDeniedBoardingGateAmount("unknown", units * 9L + 10L, units * 2L + 37L);
        score += handleCargoDeniedBoardingGateAmountRes;
        long delayCargoDeniedBoardingRetryRes = VTSCargoDeniedBoarding.delayCargoDeniedBoardingRetry(2207L, 866L, 2329L);
        score += delayCargoDeniedBoardingRetryRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoDeniedBoarding review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoDeniedBoardingFareRes = VTSCargoDeniedBoardingAdapter.negotiateCargoDeniedBoardingFare(2475L, "FUEL");
        notes = notes + ("/" + negotiateCargoDeniedBoardingFareRes);
        long nextOpenDayCargoDeniedBoardingTaxiRes = VTSCargoDeniedBoardingSchedule.nextOpenDayCargoDeniedBoardingTaxi(786L, new ArrayList<>(List.of(78L, 13L, 31L, 72L)));
        score += nextOpenDayCargoDeniedBoardingTaxiRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoDeniedBoarding(String caseId, long units) {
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
