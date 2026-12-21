package com.vantersea.loyaltycargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoFrequentFlyer: runs every rule and layer of the entity in steps. */
public final class VTSCargoFrequentFlyerReview {
    private VTSCargoFrequentFlyerReview() {}

    // CargoFrequentFlyer review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverCargoFrequentFlyerRes = VTSCargoFrequentFlyer.countOverCargoFrequentFlyer(new ArrayList<>(List.of(units * 2L + 5L, units * 5L + 33L, units * 5L + 24L, units * 5L + 30L)), units * 5L + 23L);
        score += countOverCargoFrequentFlyerRes;
        boolean inspectCargoFrequentFlyerHoldOkRes = VTSCargoFrequentFlyerValidator.inspectCargoFrequentFlyerHoldOk(units * 4L + 30L, units * 2L + 20L);
        if (inspectCargoFrequentFlyerHoldOkRes) score += 6L;
        String wrapCargoFrequentFlyerSlotRes = VTSCargoFrequentFlyerAdapter.wrapCargoFrequentFlyerSlot("RADAR", units * 8L + 20L);
        notes = notes + ("," + wrapCargoFrequentFlyerSlotRes);
        long delayCargoFrequentFlyerRetryRes = VTSCargoFrequentFlyer.delayCargoFrequentFlyerRetry(1942L, 2611L, 2829L);
        score += delayCargoFrequentFlyerRetryRes;
        String trailCargoFrequentFlyerTailRes = VTSCargoFrequentFlyerAuditHook.trailCargoFrequentFlyerTail("batch", "ops", 1532L, 1515L);
        notes = notes + ("|" + trailCargoFrequentFlyerTailRes);
        long longestStreakCargoFrequentFlyerBagRes = VTSCargoFrequentFlyerJob.longestStreakCargoFrequentFlyerBag(new ArrayList<>(List.of(48L, 44L, 1L, 46L, 18L)), 708L);
        score += longestStreakCargoFrequentFlyerBagRes;
        double bagExcessFeeCargoFrequentFlyerPushbackRes = VTSCargoFrequentFlyerCalc.bagExcessFeeCargoFrequentFlyerPushback((double) units * 1.05 + 18.0, (double) units * 0.92 + 27.2, (double) units * 0.75 + 8.1, (double) units * 2.58 + 21.4);
        score += (long) bagExcessFeeCargoFrequentFlyerPushbackRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCargoFrequentFlyerRadarMaskRes = VTSCargoFrequentFlyerValidator.validateCargoFrequentFlyerRadarMask(units * 9L + 40L, units * 8L + 31L);
        score += validateCargoFrequentFlyerRadarMaskRes;
        long nextRunCargoFrequentFlyerRadarRes = VTSCargoFrequentFlyerSchedule.nextRunCargoFrequentFlyerRadar(636L);
        score += nextRunCargoFrequentFlyerRadarRes;
        long collapseRepeatsCargoFrequentFlyerFuelRes = VTSCargoFrequentFlyerJob.collapseRepeatsCargoFrequentFlyerFuel(new ArrayList<>(List.of(units * 7L + 2L, units * 2L + 36L, units * 4L + 9L, units * 3L + 27L, units * 7L + 22L)));
        score += collapseRepeatsCargoFrequentFlyerFuelRes;
        String rateCargoFrequentFlyerMileageRes = VTSCargoFrequentFlyerPolicy.rateCargoFrequentFlyerMileage(29L, 1198L, 701L);
        notes = notes + (";" + rateCargoFrequentFlyerMileageRes);
        String trailCargoFrequentFlyerRes = VTSCargoFrequentFlyer.trailCargoFrequentFlyer(caseId + "-c", caseId + "-d", units * 8L + 2L, units * 1L + 38L);
        notes = notes + (";" + trailCargoFrequentFlyerRes);
        boolean vetCargoFrequentFlyerTaxiOkRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerTaxiOk(units * 9L + 27L, units * 2L + 10L);
        if (vetCargoFrequentFlyerTaxiOkRes) score += 9L;
        String settledStateCargoFrequentFlyerRes = VTSCargoFrequentFlyer.settledStateCargoFrequentFlyer(new ArrayList<>(List.of(units * 7L + 8L, units * 6L + 2L, units * 3L + 14L, units * 2L + 27L, units * 5L + 8L)));
        notes = notes + ("," + settledStateCargoFrequentFlyerRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCargoFrequentFlyerMeanRes = VTSCargoFrequentFlyer.windowCargoFrequentFlyerMean(new ArrayList<>(List.of(80L, 6L, 89L, 26L)), 736L);
        score += windowCargoFrequentFlyerMeanRes;
        long nextRunCargoFrequentFlyerGateRes = VTSCargoFrequentFlyerSchedule.nextRunCargoFrequentFlyerGate(2221L);
        score += nextRunCargoFrequentFlyerGateRes;
        double crewDutyHoursCargoFrequentFlyerSectorRes = VTSCargoFrequentFlyerCalc.crewDutyHoursCargoFrequentFlyerSector((double) units * 2.55 + 25.9, (double) units * 3.13 + 13.4, (double) units * 0.61 + 17.7);
        score += (long) crewDutyHoursCargoFrequentFlyerSectorRes;
        long vetCargoFrequentFlyerManifestErrorsRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerManifestErrors(2336L, 1647L);
        score += vetCargoFrequentFlyerManifestErrorsRes;
        long excessCargoFrequentFlyerCouponRes = VTSCargoFrequentFlyerJob.excessCargoFrequentFlyerCoupon(new ArrayList<>(List.of(85L, 85L, 77L, 8L, 75L)), 903L);
        score += excessCargoFrequentFlyerCouponRes;
        long screenCargoFrequentFlyerFuelErrorsRes = VTSCargoFrequentFlyerValidator.screenCargoFrequentFlyerFuelErrors(1611L, 84L);
        score += screenCargoFrequentFlyerFuelErrorsRes;
        String decideCargoFrequentFlyerGalleyMemberRes = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerGalleyMember(units * 1L + 38L, units * 7L + 10L, (units % 2L) == 1L);
        notes = notes + ("/" + decideCargoFrequentFlyerGalleyMemberRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCargoFrequentFlyerTowRes = VTSCargoFrequentFlyerMapper.labelCargoFrequentFlyerTow("B2", units * 9L + 29L);
        notes = notes + ("," + labelCargoFrequentFlyerTowRes);
        long collapseRepeatsCargoFrequentFlyerPalletRes = VTSCargoFrequentFlyerJob.collapseRepeatsCargoFrequentFlyerPallet(new ArrayList<>(List.of(units * 7L + 15L, units * 6L + 20L, units * 8L + 11L, units * 5L + 29L, units * 6L + 19L)));
        score += collapseRepeatsCargoFrequentFlyerPalletRes;
        String checkpointCargoFrequentFlyerBagRes = VTSCargoFrequentFlyerAuditHook.checkpointCargoFrequentFlyerBag("batch", 810L);
        notes = notes + ("|" + checkpointCargoFrequentFlyerBagRes);
        String auditCargoFrequentFlyerStandRes = VTSCargoFrequentFlyerAuditHook.auditCargoFrequentFlyerStand("agent", "ops", 2897L, 1023L);
        notes = notes + (";" + auditCargoFrequentFlyerStandRes);
        List<Long> chunkByLoadCargoFrequentFlyerRampRes = VTSCargoFrequentFlyerJob.chunkByLoadCargoFrequentFlyerRamp(new ArrayList<>(List.of(units * 9L + 26L, units * 8L + 8L, units * 9L + 14L)), units * 1L + 26L);
        score += chunkByLoadCargoFrequentFlyerRampRes.size();
        long apportionCargoFrequentFlyerRes = VTSCargoFrequentFlyer.apportionCargoFrequentFlyer(2716L, 1596L, 1791L);
        score += apportionCargoFrequentFlyerRes;
        String digestCargoFrequentFlyerSectorRes = VTSCargoFrequentFlyerMapper.digestCargoFrequentFlyerSector("A1", units * 5L + 4L);
        notes = notes + ("|" + digestCargoFrequentFlyerSectorRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoFrequentFlyerBeltMemberRes = VTSCargoFrequentFlyerPolicy.rateCargoFrequentFlyerBeltMember(units * 2L + 12L, units * 4L + 10L, (units % 2L) == 0L);
        notes = notes + ("/" + rateCargoFrequentFlyerBeltMemberRes);
        String classifyCargoFrequentFlyerCabinLadderRes = VTSCargoFrequentFlyerPolicy.classifyCargoFrequentFlyerCabinLadder(units * 3L + 24L, units * 3L + 37L);
        notes = notes + ("/" + classifyCargoFrequentFlyerCabinLadderRes);
        String wrapCargoFrequentFlyerSlottingRes = VTSCargoFrequentFlyerAdapter.wrapCargoFrequentFlyerSlotting("SLOT", 142L);
        notes = notes + ("|" + wrapCargoFrequentFlyerSlottingRes);
        long handleCargoFrequentFlyerSlottingWeightRes = VTSCargoFrequentFlyerHandler.handleCargoFrequentFlyerSlottingWeight("close", 375L, 1591L);
        score += handleCargoFrequentFlyerSlottingWeightRes;
        String severityCargoFrequentFlyerSlotRes = VTSCargoFrequentFlyerAuditHook.severityCargoFrequentFlyerSlot("desk", 639L, 83L);
        notes = notes + ("|" + severityCargoFrequentFlyerSlotRes);
        long vetCargoFrequentFlyerHangarMaskRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerHangarMask(1312L, 1606L);
        score += vetCargoFrequentFlyerHangarMaskRes;
        String windowNowCargoFrequentFlyerSectorRes = VTSCargoFrequentFlyerSchedule.windowNowCargoFrequentFlyerSector(517L, 798L);
        notes = notes + ("|" + windowNowCargoFrequentFlyerSectorRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeCargoFrequentFlyerFillRes = VTSCargoFrequentFlyer.gaugeCargoFrequentFlyerFill(1110L, 2523L);
        notes = notes + (";" + gaugeCargoFrequentFlyerFillRes);
        long bandIndexCargoFrequentFlyerRes = VTSCargoFrequentFlyer.bandIndexCargoFrequentFlyer(units * 8L + 11L, new ArrayList<>(List.of(units * 4L + 18L, units * 1L + 23L, units * 7L + 25L, units * 3L + 33L, units * 3L + 32L)));
        score += bandIndexCargoFrequentFlyerRes;
        long penaltyCargoFrequentFlyerDelayRes = VTSCargoFrequentFlyer.penaltyCargoFrequentFlyerDelay(1460L, 1013L);
        score += penaltyCargoFrequentFlyerDelayRes;
        double ancillaryShareCargoFrequentFlyerBeltRes = VTSCargoFrequentFlyerCalc.ancillaryShareCargoFrequentFlyerBelt((double) units * 3.52 + 11.0, (double) units * 2.94 + 10.3);
        score += (long) ancillaryShareCargoFrequentFlyerBeltRes;
        double yieldPerMileCargoFrequentFlyerTailRes = VTSCargoFrequentFlyerCalc.yieldPerMileCargoFrequentFlyerTail((double) units * 3.81 + 6.1, (double) units * 0.87 + 21.1);
        score += (long) yieldPerMileCargoFrequentFlyerTailRes;
        String auditCargoFrequentFlyerDispatchRes = VTSCargoFrequentFlyerAuditHook.auditCargoFrequentFlyerDispatch("desk", "agent", 527L, 1614L);
        notes = notes + ("," + auditCargoFrequentFlyerDispatchRes);
        long bucketCargoFrequentFlyerRes = VTSCargoFrequentFlyer.bucketCargoFrequentFlyer(units * 6L + 12L, units * 6L + 13L);
        score += bucketCargoFrequentFlyerRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoFrequentFlyerPaxRes = VTSCargoFrequentFlyerAdapter.envelopeSumCargoFrequentFlyerPax(new ArrayList<>(List.of(units * 2L + 33L, units * 4L + 6L, units * 9L + 21L, units * 8L + 35L)));
        score += envelopeSumCargoFrequentFlyerPaxRes;
        List<Long> tallyBandsCargoFrequentFlyerLoungeRes = VTSCargoFrequentFlyerJob.tallyBandsCargoFrequentFlyerLounge(new ArrayList<>(List.of(units * 9L + 25L, units * 6L + 14L, units * 5L + 18L, units * 3L + 14L)));
        score += tallyBandsCargoFrequentFlyerLoungeRes.size();
        double delayCompensationCargoFrequentFlyerCabinRes = VTSCargoFrequentFlyerCalc.delayCompensationCargoFrequentFlyerCabin((double) units * 2.6 + 4.0, (double) units * 1.49 + 23.5, (double) units * 2.64 + 2.7, (double) units * 3.36 + 26.0, (double) units * 3.86 + 14.8);
        score += (long) delayCompensationCargoFrequentFlyerCabinRes;
        List<Long> tallyBandsCargoFrequentFlyerConnectRes = VTSCargoFrequentFlyerJob.tallyBandsCargoFrequentFlyerConnect(new ArrayList<>(List.of(units * 1L + 28L, units * 3L + 1L, units * 6L + 12L)));
        score += tallyBandsCargoFrequentFlyerConnectRes.size();
        String rateCargoFrequentFlyerDispatchLadderRes = VTSCargoFrequentFlyerPolicy.rateCargoFrequentFlyerDispatchLadder(units * 4L + 27L, units * 7L + 33L);
        notes = notes + (";" + rateCargoFrequentFlyerDispatchLadderRes);
        long envelopeSumCargoFrequentFlyerUpliftRes = VTSCargoFrequentFlyerAdapter.envelopeSumCargoFrequentFlyerUplift(new ArrayList<>(List.of(units * 7L + 19L, units * 2L + 6L, units * 4L + 16L, units * 5L + 23L, units * 7L + 35L)));
        score += envelopeSumCargoFrequentFlyerUpliftRes;
        long roundedPriceCargoFrequentFlyerRes = VTSCargoFrequentFlyer.roundedPriceCargoFrequentFlyer(units * 8L + 39L, units * 9L + 35L, (units % 2L) == 0L);
        score += roundedPriceCargoFrequentFlyerRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoFrequentFlyerRadarRes = VTSCargoFrequentFlyerJob.chunkByLoadCargoFrequentFlyerRadar(new ArrayList<>(List.of(81L, 74L, 84L, 33L)), 1103L);
        score += chunkByLoadCargoFrequentFlyerRadarRes.size();
        String gradeCargoFrequentFlyerMileageTreeRes = VTSCargoFrequentFlyerPolicy.gradeCargoFrequentFlyerMileageTree(units * 3L + 18L, units * 3L + 14L, units * 6L + 13L);
        notes = notes + (";" + gradeCargoFrequentFlyerMileageTreeRes);
        String routeCargoFrequentFlyerMealMemberRes = VTSCargoFrequentFlyerPolicy.routeCargoFrequentFlyerMealMember(units * 4L + 1L, units * 6L + 8L, (units % 2L) == 1L);
        notes = notes + ("/" + routeCargoFrequentFlyerMealMemberRes);
        long sampledSumCargoFrequentFlyerMileageRes = VTSCargoFrequentFlyerJob.sampledSumCargoFrequentFlyerMileage(new ArrayList<>(List.of(units * 8L + 19L, units * 3L + 19L, units * 6L + 6L, units * 2L + 31L)));
        score += sampledSumCargoFrequentFlyerMileageRes;
        String reactCargoFrequentFlyerHoldRes = VTSCargoFrequentFlyerHandler.reactCargoFrequentFlyerHold("lapse", units * 7L + 12L);
        notes = notes + ("|" + reactCargoFrequentFlyerHoldRes);
        String windowForCargoFrequentFlyerRes = VTSCargoFrequentFlyer.windowForCargoFrequentFlyer(676L, 6L);
        notes = notes + (";" + windowForCargoFrequentFlyerRes);
        long excessCargoFrequentFlyerBlockRes = VTSCargoFrequentFlyerJob.excessCargoFrequentFlyerBlock(new ArrayList<>(List.of(52L, 41L, 68L)), 2339L);
        score += excessCargoFrequentFlyerBlockRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedCargoFrequentFlyerRes = VTSCargoFrequentFlyer.stepsPassedCargoFrequentFlyer(2449L, new ArrayList<>(List.of(2L, 87L, 2L, 23L, 22L)));
        score += stepsPassedCargoFrequentFlyerRes;
        String wrapCargoFrequentFlyerApronRes = VTSCargoFrequentFlyerAdapter.wrapCargoFrequentFlyerApron("UPLIFT", units * 9L + 18L);
        notes = notes + ("/" + wrapCargoFrequentFlyerApronRes);
        String routeCargoFrequentFlyerPaxMemberRes = VTSCargoFrequentFlyerPolicy.routeCargoFrequentFlyerPaxMember(units * 8L + 33L, units * 3L + 22L, (units % 2L) == 1L);
        notes = notes + ("|" + routeCargoFrequentFlyerPaxMemberRes);
        long pointsLoadingCargoFrequentFlyerRes = VTSCargoFrequentFlyer.pointsLoadingCargoFrequentFlyer(units * 5L + 36L, units * 2L + 9L);
        score += pointsLoadingCargoFrequentFlyerRes;
        long routeApprovalCargoFrequentFlyerRes = VTSCargoFrequentFlyer.routeApprovalCargoFrequentFlyer(1474L, 900L);
        score += routeApprovalCargoFrequentFlyerRes;
        long fairShareCargoFrequentFlyerRes = VTSCargoFrequentFlyer.fairShareCargoFrequentFlyer(units * 9L + 4L, units * 8L + 24L);
        score += fairShareCargoFrequentFlyerRes;
        double crewDutyHoursCargoFrequentFlyerGalleyRes = VTSCargoFrequentFlyerCalc.crewDutyHoursCargoFrequentFlyerGalley((double) units * 1.59 + 3.7, (double) units * 3.99 + 7.3, (double) units * 3.1 + 25.1);
        score += (long) crewDutyHoursCargoFrequentFlyerGalleyRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoFrequentFlyerMileageRes = VTSCargoFrequentFlyerAdapter.envelopeSumCargoFrequentFlyerMileage(new ArrayList<>(List.of(units * 6L + 38L, units * 1L + 39L, units * 3L + 2L)));
        score += envelopeSumCargoFrequentFlyerMileageRes;
        long missedRunsCargoFrequentFlyerLoungeRes = VTSCargoFrequentFlyerSchedule.missedRunsCargoFrequentFlyerLounge(units * 9L + 39L, units * 4L + 3L);
        score += missedRunsCargoFrequentFlyerLoungeRes;
        double deiceFluidLitresCargoFrequentFlyerTurnRes = VTSCargoFrequentFlyerCalc.deiceFluidLitresCargoFrequentFlyerTurn((double) units * 1.52 + 2.4, (double) units * 3.87 + 15.7, (double) units * 1.58 + 28.7);
        score += (long) deiceFluidLitresCargoFrequentFlyerTurnRes;
        String checkpointCargoFrequentFlyerBlockRes = VTSCargoFrequentFlyerAuditHook.checkpointCargoFrequentFlyerBlock("desk", 1466L);
        notes = notes + ("/" + checkpointCargoFrequentFlyerBlockRes);
        long weighCargoFrequentFlyerAgingRes = VTSCargoFrequentFlyer.weighCargoFrequentFlyerAging(2006L, 987L);
        score += weighCargoFrequentFlyerAgingRes;
        long missedRunsCargoFrequentFlyerDeiceRes = VTSCargoFrequentFlyerSchedule.missedRunsCargoFrequentFlyerDeice(units * 9L + 17L, units * 3L + 10L);
        score += missedRunsCargoFrequentFlyerDeiceRes;
        String classifyCargoFrequentFlyerUpgradeScoreRes = VTSCargoFrequentFlyerPolicy.classifyCargoFrequentFlyerUpgradeScore(859L, 459L, 1111L);
        notes = notes + ("," + classifyCargoFrequentFlyerUpgradeScoreRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountCargoFrequentFlyerRes = VTSCargoFrequentFlyer.discountCargoFrequentFlyer(units * 7L + 3L, units * 7L + 21L, (units % 2L) == 1L);
        score += discountCargoFrequentFlyerRes;
        long cappedAverageCargoFrequentFlyerRes = VTSCargoFrequentFlyer.cappedAverageCargoFrequentFlyer(new ArrayList<>(List.of(90L, 4L, 77L, 84L, 59L)), new ArrayList<>(List.of(49L, 28L, 27L, 85L, 60L)));
        score += cappedAverageCargoFrequentFlyerRes;
        boolean withinLimitCargoFrequentFlyerRes = VTSCargoFrequentFlyer.withinLimitCargoFrequentFlyer((double) units * 3.83 + 20.9, (double) units * 3.34 + 25.6, (double) units * 2.41 + 14.9);
        if (withinLimitCargoFrequentFlyerRes) score += 8L;
        String labelCargoFrequentFlyerUpliftRes = VTSCargoFrequentFlyerMapper.labelCargoFrequentFlyerUplift("A1", units * 4L + 26L);
        notes = notes + ("|" + labelCargoFrequentFlyerUpliftRes);
        double bagExcessFeeCargoFrequentFlyerBoardingRes = VTSCargoFrequentFlyerCalc.bagExcessFeeCargoFrequentFlyerBoarding((double) units * 3.01 + 9.4, (double) units * 1.65 + 13.0, (double) units * 0.68 + 9.4, (double) units * 2.93 + 4.4);
        score += (long) bagExcessFeeCargoFrequentFlyerBoardingRes;
        long respondCargoFrequentFlyerSectorWeightRes = VTSCargoFrequentFlyerHandler.respondCargoFrequentFlyerSectorWeight("slotting", units * 3L + 8L, units * 4L + 35L);
        score += respondCargoFrequentFlyerSectorWeightRes;
        String viewCargoFrequentFlyerLoungeRes = VTSCargoFrequentFlyerMapper.viewCargoFrequentFlyerLounge("A1", units * 8L + 38L);
        notes = notes + (";" + viewCargoFrequentFlyerLoungeRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoFrequentFlyerCouponRes = VTSCargoFrequentFlyerSchedule.isDueCargoFrequentFlyerCoupon(units * 6L + 39L, units * 8L + 33L, units * 1L + 17L);
        if (isDueCargoFrequentFlyerCouponRes) score += 8L;
        double bagExcessFeeCargoFrequentFlyerPaxRes = VTSCargoFrequentFlyerCalc.bagExcessFeeCargoFrequentFlyerPax((double) units * 1.52 + 8.7, (double) units * 3.54 + 17.2, (double) units * 1.06 + 14.4, (double) units * 2.9 + 29.0);
        score += (long) bagExcessFeeCargoFrequentFlyerPaxRes;
        long decodeCargoFrequentFlyerLoungeRes = VTSCargoFrequentFlyerAdapter.decodeCargoFrequentFlyerLounge("SLOTTING");
        score += decodeCargoFrequentFlyerLoungeRes;
        long decayedCargoFrequentFlyerBalanceRes = VTSCargoFrequentFlyer.decayedCargoFrequentFlyerBalance(1307L, 1302L);
        score += decayedCargoFrequentFlyerBalanceRes;
        long averageCargoFrequentFlyerWeightedRes = VTSCargoFrequentFlyer.averageCargoFrequentFlyerWeighted(new ArrayList<>(List.of(82L, 22L, 7L, 74L)), new ArrayList<>(List.of(89L, 58L, 51L, 89L, 36L)));
        score += averageCargoFrequentFlyerWeightedRes;
        String receiveCargoFrequentFlyerPushbackStrictRes = VTSCargoFrequentFlyerHandler.receiveCargoFrequentFlyerPushbackStrict("lapse", 1554L, 36L);
        notes = notes + (";" + receiveCargoFrequentFlyerPushbackStrictRes);
        String handleCargoFrequentFlyerHangarStrictRes = VTSCargoFrequentFlyerHandler.handleCargoFrequentFlyerHangarStrict("connect", 336L, 36L);
        notes = notes + ("|" + handleCargoFrequentFlyerHangarStrictRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoFrequentFlyerApronRes = VTSCargoFrequentFlyerAuditHook.stampCargoFrequentFlyerApron(caseId + "-d", caseId + "-a", units * 9L + 16L, units * 9L + 30L);
        notes = notes + (";" + stampCargoFrequentFlyerApronRes);
        String checkCargoFrequentFlyerApronVerdictRes = VTSCargoFrequentFlyerValidator.checkCargoFrequentFlyerApronVerdict(units * 3L + 3L, units * 2L + 8L);
        notes = notes + ("|" + checkCargoFrequentFlyerApronVerdictRes);
        String auditCargoFrequentFlyerTowRes = VTSCargoFrequentFlyerAuditHook.auditCargoFrequentFlyerTow(caseId + "-b", caseId + "-b", units * 2L + 16L, units * 9L + 26L);
        notes = notes + (";" + auditCargoFrequentFlyerTowRes);
        long nextOpenDayCargoFrequentFlyerTowRes = VTSCargoFrequentFlyerSchedule.nextOpenDayCargoFrequentFlyerTow(251L, new ArrayList<>(List.of(41L, 20L, 48L, 76L, 60L)));
        score += nextOpenDayCargoFrequentFlyerTowRes;
        long runningBalanceCargoFrequentFlyerApronRes = VTSCargoFrequentFlyerJob.runningBalanceCargoFrequentFlyerApron(new ArrayList<>(List.of(units * 8L + 11L, units * 9L + 32L, units * 4L + 11L, units * 6L + 27L)), units * 4L + 20L);
        score += runningBalanceCargoFrequentFlyerApronRes;
        long envelopeSumCargoFrequentFlyerDeiceRes = VTSCargoFrequentFlyerAdapter.envelopeSumCargoFrequentFlyerDeice(new ArrayList<>(List.of(units * 4L + 40L, units * 4L + 16L, units * 5L + 39L)));
        score += envelopeSumCargoFrequentFlyerDeiceRes;
        long sampledSumCargoFrequentFlyerGateRes = VTSCargoFrequentFlyerJob.sampledSumCargoFrequentFlyerGate(new ArrayList<>(List.of(units * 3L + 13L, units * 2L + 1L, units * 2L + 37L)));
        score += sampledSumCargoFrequentFlyerGateRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoFrequentFlyerConnectTreeRes = VTSCargoFrequentFlyerPolicy.gradeCargoFrequentFlyerConnectTree(units * 4L + 40L, units * 1L + 28L, units * 9L + 20L);
        notes = notes + ("/" + gradeCargoFrequentFlyerConnectTreeRes);
        long checkCargoFrequentFlyerPushbackMaskRes = VTSCargoFrequentFlyerValidator.checkCargoFrequentFlyerPushbackMask(1949L, 744L);
        score += checkCargoFrequentFlyerPushbackMaskRes;
        long rankCargoFrequentFlyerRes = VTSCargoFrequentFlyer.rankCargoFrequentFlyer(units * 5L + 10L, units * 3L + 6L, units * 2L + 2L, (units % 2L) == 0L);
        score += rankCargoFrequentFlyerRes;
        String viewCargoFrequentFlyerPaxRes = VTSCargoFrequentFlyerMapper.viewCargoFrequentFlyerPax("B2", units * 7L + 21L);
        notes = notes + ("/" + viewCargoFrequentFlyerPaxRes);
        String encodeCargoFrequentFlyerHoldRes = VTSCargoFrequentFlyerAdapter.encodeCargoFrequentFlyerHold(units * 2L + 2L);
        notes = notes + (";" + encodeCargoFrequentFlyerHoldRes);
        String summaryCargoFrequentFlyerPaxRes = VTSCargoFrequentFlyerMapper.summaryCargoFrequentFlyerPax("A1", units * 6L + 22L);
        notes = notes + ("," + summaryCargoFrequentFlyerPaxRes);
        boolean absorbCargoFrequentFlyerUpgradeAcceptsRes = VTSCargoFrequentFlyerHandler.absorbCargoFrequentFlyerUpgradeAccepts("upgrade", units * 1L + 24L, units * 4L + 38L);
        if (absorbCargoFrequentFlyerUpgradeAcceptsRes) score += 4L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoFrequentFlyerWeatherRes = VTSCargoFrequentFlyerJob.spreadOfCargoFrequentFlyerWeather(new ArrayList<>(List.of(units * 1L + 27L, units * 4L + 26L, units * 5L + 23L, units * 2L + 6L, units * 6L + 16L)));
        score += spreadOfCargoFrequentFlyerWeatherRes;
        String decideCargoFrequentFlyerLoadMemberRes = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerLoadMember(441L, 1693L, false);
        notes = notes + ("/" + decideCargoFrequentFlyerLoadMemberRes);
        boolean isDueCargoFrequentFlyerKioskRes = VTSCargoFrequentFlyerSchedule.isDueCargoFrequentFlyerKiosk(units * 2L + 26L, units * 5L + 37L, units * 9L + 3L);
        if (isDueCargoFrequentFlyerKioskRes) score += 3L;
        String decideCargoFrequentFlyerTailScoreRes = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerTailScore(units * 8L + 24L, units * 2L + 23L, units * 4L + 7L);
        notes = notes + ("/" + decideCargoFrequentFlyerTailScoreRes);
        long respondCargoFrequentFlyerHoldWeightRes = VTSCargoFrequentFlyerHandler.respondCargoFrequentFlyerHoldWeight("unknown", units * 2L + 3L, units * 7L + 40L);
        score += respondCargoFrequentFlyerHoldWeightRes;
        long envelopeSumCargoFrequentFlyerKioskRes = VTSCargoFrequentFlyerAdapter.envelopeSumCargoFrequentFlyerKiosk(new ArrayList<>(List.of(units * 9L + 29L, units * 4L + 24L, units * 4L + 38L, units * 2L + 28L)));
        score += envelopeSumCargoFrequentFlyerKioskRes;
        String decideCargoFrequentFlyerDeiceLadderRes = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerDeiceLadder(units * 9L + 9L, units * 6L + 14L);
        notes = notes + ("|" + decideCargoFrequentFlyerDeiceLadderRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCargoFrequentFlyerRerouteVerdictRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerRerouteVerdict(2881L, 2267L);
        notes = notes + ("|" + vetCargoFrequentFlyerRerouteVerdictRes);
        long collapseRepeatsCargoFrequentFlyerKioskRes = VTSCargoFrequentFlyerJob.collapseRepeatsCargoFrequentFlyerKiosk(new ArrayList<>(List.of(units * 1L + 34L, units * 7L + 20L, units * 9L + 13L, units * 9L + 40L)));
        score += collapseRepeatsCargoFrequentFlyerKioskRes;
        long locateCargoFrequentFlyerTwinRes = VTSCargoFrequentFlyer.locateCargoFrequentFlyerTwin(new ArrayList<>(List.of(units * 1L + 4L, units * 9L + 38L, units * 5L + 22L, units * 1L + 21L, units * 6L + 16L)), units * 7L + 33L, units * 6L + 2L);
        score += locateCargoFrequentFlyerTwinRes;
        double deiceFluidLitresCargoFrequentFlyerMealRes = VTSCargoFrequentFlyerCalc.deiceFluidLitresCargoFrequentFlyerMeal((double) units * 2.92 + 28.0, (double) units * 3.57 + 24.6, (double) units * 1.91 + 25.6);
        score += (long) deiceFluidLitresCargoFrequentFlyerMealRes;
        String encodeCargoFrequentFlyerWeatherRes = VTSCargoFrequentFlyerAdapter.encodeCargoFrequentFlyerWeather(units * 9L + 24L);
        notes = notes + ("/" + encodeCargoFrequentFlyerWeatherRes);
        String negotiateCargoFrequentFlyerGalleyRes = VTSCargoFrequentFlyerAdapter.negotiateCargoFrequentFlyerGalley(2215L, "APRON");
        notes = notes + ("," + negotiateCargoFrequentFlyerGalleyRes);
        long validateCargoFrequentFlyerManifestMaskRes = VTSCargoFrequentFlyerValidator.validateCargoFrequentFlyerManifestMask(units * 2L + 32L, units * 1L + 35L);
        score += validateCargoFrequentFlyerManifestMaskRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoFrequentFlyerHoldWeightRes = VTSCargoFrequentFlyerHandler.handleCargoFrequentFlyerHoldWeight("lapse", 1876L, 2941L);
        score += handleCargoFrequentFlyerHoldWeightRes;
        long grantCargoFrequentFlyerWithinRes = VTSCargoFrequentFlyer.grantCargoFrequentFlyerWithin(1651L, 1499L, 2050L);
        score += grantCargoFrequentFlyerWithinRes;
        String receiveCargoFrequentFlyerHoldRes = VTSCargoFrequentFlyerHandler.receiveCargoFrequentFlyerHold("close", units * 8L + 27L);
        notes = notes + ("," + receiveCargoFrequentFlyerHoldRes);
        long staggerCargoFrequentFlyerRes = VTSCargoFrequentFlyer.staggerCargoFrequentFlyer(units * 3L + 36L, units * 6L + 1L, units * 5L + 20L);
        score += staggerCargoFrequentFlyerRes;
        String snapshotCargoFrequentFlyerUpgradeRes = VTSCargoFrequentFlyerMapper.snapshotCargoFrequentFlyerUpgrade(units * 4L + 4L, "A1");
        notes = notes + ("," + snapshotCargoFrequentFlyerUpgradeRes);
        String digestCargoFrequentFlyerApronRes = VTSCargoFrequentFlyerMapper.digestCargoFrequentFlyerApron(units * 8L + 32L, "");
        notes = notes + (";" + digestCargoFrequentFlyerApronRes);
        long countSwitchesCargoFrequentFlyerRes = VTSCargoFrequentFlyer.countSwitchesCargoFrequentFlyer(new ArrayList<>(List.of(3L, 21L, 59L)));
        score += countSwitchesCargoFrequentFlyerRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCargoFrequentFlyerCouponRes = VTSCargoFrequentFlyerJob.batchCountCargoFrequentFlyerCoupon(new ArrayList<>(List.of(18L, 58L, 42L)), 2575L);
        score += batchCountCargoFrequentFlyerCouponRes;
        double reserveFuelKgCargoFrequentFlyerUpgradeRes = VTSCargoFrequentFlyerCalc.reserveFuelKgCargoFrequentFlyerUpgrade((double) units * 2.81 + 5.9, (double) units * 2.58 + 21.1, (double) units * 3.09 + 1.3);
        score += (long) reserveFuelKgCargoFrequentFlyerUpgradeRes;
        String stampCargoFrequentFlyerRes = VTSCargoFrequentFlyer.stampCargoFrequentFlyer("batch", "agent", 260L, 2626L);
        notes = notes + (";" + stampCargoFrequentFlyerRes);
        double reserveFuelKgCargoFrequentFlyerApronRes = VTSCargoFrequentFlyerCalc.reserveFuelKgCargoFrequentFlyerApron((double) units * 1.8 + 20.9, (double) units * 0.55 + 19.1, (double) units * 3.14 + 20.9);
        score += (long) reserveFuelKgCargoFrequentFlyerApronRes;
        double tripFuelKgCargoFrequentFlyerPushbackRes = VTSCargoFrequentFlyerCalc.tripFuelKgCargoFrequentFlyerPushback((double) units * 1.18 + 23.7, (double) units * 3.45 + 12.4, (double) units * 2.12 + 10.0, (double) units * 1.85 + 20.2);
        score += (long) tripFuelKgCargoFrequentFlyerPushbackRes;
        long inspectCargoFrequentFlyerFuelErrorsRes = VTSCargoFrequentFlyerValidator.inspectCargoFrequentFlyerFuelErrors(units * 7L + 4L, units * 9L + 12L);
        score += inspectCargoFrequentFlyerFuelErrorsRes;
        long escalateCargoFrequentFlyerRes = VTSCargoFrequentFlyer.escalateCargoFrequentFlyer(65L, 1671L);
        score += escalateCargoFrequentFlyerRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoFrequentFlyerBagRes = VTSCargoFrequentFlyerCalc.deiceFluidLitresCargoFrequentFlyerBag((double) units * 3.62 + 5.4, (double) units * 2.07 + 22.2, (double) units * 2.25 + 21.8);
        score += (long) deiceFluidLitresCargoFrequentFlyerBagRes;
        String routeCargoFrequentFlyerRerouteTreeRes = VTSCargoFrequentFlyerPolicy.routeCargoFrequentFlyerRerouteTree(185L, 1305L, 1411L);
        notes = notes + ("," + routeCargoFrequentFlyerRerouteTreeRes);
        boolean vetCargoFrequentFlyerMealOkRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerMealOk(units * 1L + 31L, units * 6L + 34L);
        if (vetCargoFrequentFlyerMealOkRes) score += 7L;
        String judgeCargoFrequentFlyerSlotRes = VTSCargoFrequentFlyerPolicy.judgeCargoFrequentFlyerSlot(2843L, 1944L, 1685L);
        notes = notes + ("|" + judgeCargoFrequentFlyerSlotRes);
        double yieldPerMileCargoFrequentFlyerBeltRes = VTSCargoFrequentFlyerCalc.yieldPerMileCargoFrequentFlyerBelt((double) units * 1.31 + 5.2, (double) units * 1.95 + 14.2);
        score += (long) yieldPerMileCargoFrequentFlyerBeltRes;
        long runningBalanceCargoFrequentFlyerRampRes = VTSCargoFrequentFlyerJob.runningBalanceCargoFrequentFlyerRamp(new ArrayList<>(List.of(46L, 82L, 9L, 60L, 39L)), 497L);
        score += runningBalanceCargoFrequentFlyerRampRes;
        long longestStreakCargoFrequentFlyerDispatchRes = VTSCargoFrequentFlyerJob.longestStreakCargoFrequentFlyerDispatch(new ArrayList<>(List.of(units * 1L + 4L, units * 3L + 18L, units * 4L + 12L, units * 1L + 4L)), units * 9L + 26L);
        score += longestStreakCargoFrequentFlyerDispatchRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreCargoFrequentFlyerRes = VTSCargoFrequentFlyer.scoreCargoFrequentFlyer(units * 3L + 9L, units * 8L + 21L, units * 7L + 40L, (units % 2L) == 1L);
        score += scoreCargoFrequentFlyerRes;
        double turnBufferMinCargoFrequentFlyerRadarRes = VTSCargoFrequentFlyerCalc.turnBufferMinCargoFrequentFlyerRadar((double) units * 2.26 + 20.2, (double) units * 3.91 + 26.4, (double) units * 3.25 + 3.6, (double) units * 2.03 + 1.9);
        score += (long) turnBufferMinCargoFrequentFlyerRadarRes;
        String inspectCargoFrequentFlyerLoungeVerdictRes = VTSCargoFrequentFlyerValidator.inspectCargoFrequentFlyerLoungeVerdict(911L, 2069L);
        notes = notes + ("|" + inspectCargoFrequentFlyerLoungeVerdictRes);
        String hysteresisCargoFrequentFlyerRes = VTSCargoFrequentFlyer.hysteresisCargoFrequentFlyer(units * 9L + 1L, caseId + "-b");
        notes = notes + (";" + hysteresisCargoFrequentFlyerRes);
        String encodeCargoFrequentFlyerHangarRes = VTSCargoFrequentFlyerAdapter.encodeCargoFrequentFlyerHangar(2504L);
        notes = notes + (";" + encodeCargoFrequentFlyerHangarRes);
        String routeCargoFrequentFlyerCabinMemberRes = VTSCargoFrequentFlyerPolicy.routeCargoFrequentFlyerCabinMember(643L, 111L, true);
        notes = notes + ("/" + routeCargoFrequentFlyerCabinMemberRes);
        long quoteCargoFrequentFlyerGateRatioRes = VTSCargoFrequentFlyer.quoteCargoFrequentFlyerGateRatio(units * 3L + 32L);
        score += quoteCargoFrequentFlyerGateRatioRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCargoFrequentFlyerLoadFactorRes = VTSCargoFrequentFlyer.tallyCargoFrequentFlyerLoadFactor(units * 3L + 38L);
        score += tallyCargoFrequentFlyerLoadFactorRes;
        String windowNowCargoFrequentFlyerTailRes = VTSCargoFrequentFlyerSchedule.windowNowCargoFrequentFlyerTail(458L, 834L);
        notes = notes + ("," + windowNowCargoFrequentFlyerTailRes);
        long batchCountCargoFrequentFlyerCabinRes = VTSCargoFrequentFlyerJob.batchCountCargoFrequentFlyerCabin(new ArrayList<>(List.of(68L, 45L, 20L)), 1688L);
        score += batchCountCargoFrequentFlyerCabinRes;
        long reactCargoFrequentFlyerHangarWeightRes = VTSCargoFrequentFlyerHandler.reactCargoFrequentFlyerHangarWeight("upgrade", units * 5L + 23L, units * 5L + 17L);
        score += reactCargoFrequentFlyerHangarWeightRes;
        long missedRunsCargoFrequentFlyerFuelRes = VTSCargoFrequentFlyerSchedule.missedRunsCargoFrequentFlyerFuel(179L, 2223L);
        score += missedRunsCargoFrequentFlyerFuelRes;
        String digestCargoFrequentFlyerSlottingRes = VTSCargoFrequentFlyerMapper.digestCargoFrequentFlyerSlotting(units * 8L + 9L, "B2");
        notes = notes + (";" + digestCargoFrequentFlyerSlottingRes);
        long headroomCargoFrequentFlyerRes = VTSCargoFrequentFlyer.headroomCargoFrequentFlyer(2547L, 1915L);
        score += headroomCargoFrequentFlyerRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCargoFrequentFlyerRes = VTSCargoFrequentFlyer.freeUnitCargoFrequentFlyer(units * 6L + 28L, units * 4L + 35L);
        score += freeUnitCargoFrequentFlyerRes;
        String digestCargoFrequentFlyerDispatchRes = VTSCargoFrequentFlyerMapper.digestCargoFrequentFlyerDispatch(units * 9L + 15L, "");
        notes = notes + (";" + digestCargoFrequentFlyerDispatchRes);
        String vetCargoFrequentFlyerBeltNotesRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerBeltNotes(units * 6L + 37L, units * 7L + 24L);
        notes = notes + ("|" + vetCargoFrequentFlyerBeltNotesRes);
        long nextRunCargoFrequentFlyerPalletRes = VTSCargoFrequentFlyerSchedule.nextRunCargoFrequentFlyerPallet(616L);
        score += nextRunCargoFrequentFlyerPalletRes;
        String encodeCargoFrequentFlyerCargoRes = VTSCargoFrequentFlyerAdapter.encodeCargoFrequentFlyerCargo(1891L);
        notes = notes + (";" + encodeCargoFrequentFlyerCargoRes);
        String decideCargoFrequentFlyerSectorMemberRes = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerSectorMember(2768L, 1692L, false);
        notes = notes + ("/" + decideCargoFrequentFlyerSectorMemberRes);
        String summaryCargoFrequentFlyerPalletRes = VTSCargoFrequentFlyerMapper.summaryCargoFrequentFlyerPallet(units * 2L + 35L, "");
        notes = notes + (";" + summaryCargoFrequentFlyerPalletRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCargoFrequentFlyerTailNotesRes = VTSCargoFrequentFlyerValidator.vetCargoFrequentFlyerTailNotes(2127L, 1232L);
        notes = notes + (";" + vetCargoFrequentFlyerTailNotesRes);
        double loadFactorPctCargoFrequentFlyerFuelRes = VTSCargoFrequentFlyerCalc.loadFactorPctCargoFrequentFlyerFuel((double) units * 1.91 + 26.9, (double) units * 0.7 + 7.6);
        score += (long) loadFactorPctCargoFrequentFlyerFuelRes;
        boolean handleCargoFrequentFlyerTowAcceptsRes = VTSCargoFrequentFlyerHandler.handleCargoFrequentFlyerTowAccepts("tail", 1506L, 247L);
        if (handleCargoFrequentFlyerTowAcceptsRes) score += 1L;
        long trimmedAverageCargoFrequentFlyerRes = VTSCargoFrequentFlyer.trimmedAverageCargoFrequentFlyer(new ArrayList<>(List.of(16L, 88L, 56L)), new ArrayList<>(List.of(49L, 56L, 36L)));
        score += trimmedAverageCargoFrequentFlyerRes;
        long excessCargoFrequentFlyerUpliftRes = VTSCargoFrequentFlyerJob.excessCargoFrequentFlyerUplift(new ArrayList<>(List.of(units * 5L + 26L, units * 3L + 23L, units * 7L + 8L)), units * 7L + 32L);
        score += excessCargoFrequentFlyerUpliftRes;
        long longestStreakCargoFrequentFlyerCrewRes = VTSCargoFrequentFlyerJob.longestStreakCargoFrequentFlyerCrew(new ArrayList<>(List.of(55L, 75L, 83L)), 1844L);
        score += longestStreakCargoFrequentFlyerCrewRes;
        String checkCargoFrequentFlyerBagVerdictRes = VTSCargoFrequentFlyerValidator.checkCargoFrequentFlyerBagVerdict(units * 1L + 39L, units * 9L + 21L);
        notes = notes + ("/" + checkCargoFrequentFlyerBagVerdictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCargoFrequentFlyerGateAmountRes = VTSCargoFrequentFlyerHandler.absorbCargoFrequentFlyerGateAmount("unknown", units * 1L + 27L, units * 3L + 16L);
        score += absorbCargoFrequentFlyerGateAmountRes;
        List<Long> tallyBandsCargoFrequentFlyerPushbackRes = VTSCargoFrequentFlyerJob.tallyBandsCargoFrequentFlyerPushback(new ArrayList<>(List.of(units * 7L + 28L, units * 9L + 27L, units * 3L + 29L, units * 2L + 19L)));
        score += tallyBandsCargoFrequentFlyerPushbackRes.size();
        long excessCargoFrequentFlyerTowRes = VTSCargoFrequentFlyerJob.excessCargoFrequentFlyerTow(new ArrayList<>(List.of(4L, 21L, 51L, 11L, 26L)), 2866L);
        score += excessCargoFrequentFlyerTowRes;
        long accrueLateCargoFrequentFlyerRes = VTSCargoFrequentFlyer.accrueLateCargoFrequentFlyer(units * 9L + 6L, units * 1L + 11L);
        score += accrueLateCargoFrequentFlyerRes;
        boolean isEligibleCargoFrequentFlyerRes = VTSCargoFrequentFlyer.isEligibleCargoFrequentFlyer(units * 3L + 39L, units * 6L + 11L, units * 2L + 2L);
        if (isEligibleCargoFrequentFlyerRes) score += 8L;
        long weighCargoFrequentFlyerPriorityRes = VTSCargoFrequentFlyer.weighCargoFrequentFlyerPriority(866L, 2628L, 2156L, false);
        score += weighCargoFrequentFlyerPriorityRes;
        String snapshotCargoFrequentFlyerKioskRes = VTSCargoFrequentFlyerMapper.snapshotCargoFrequentFlyerKiosk(units * 8L + 17L, "B2");
        notes = notes + (";" + snapshotCargoFrequentFlyerKioskRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoFrequentFlyer review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoFrequentFlyerTowRes = VTSCargoFrequentFlyerSchedule.nextRunCargoFrequentFlyerTow(2991L);
        score += nextRunCargoFrequentFlyerTowRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoFrequentFlyer(String caseId, long units) {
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
