package com.vantersea.loyalty;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one AwardRedemption: runs every rule and layer of the entity in steps. */
public final class VTSAwardRedemptionReview {
    private VTSAwardRedemptionReview() {}

    // AwardRedemption review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileAwardRedemptionStandRes = VTSAwardRedemptionCalc.yieldPerMileAwardRedemptionStand((double) units * 1.64 + 26.6, (double) units * 2.75 + 11.5);
        score += (long) yieldPerMileAwardRedemptionStandRes;
        String routeAwardRedemptionPaxTreeRes = VTSAwardRedemptionPolicy.routeAwardRedemptionPaxTree(units * 1L + 30L, units * 7L + 25L, units * 6L + 25L);
        notes = notes + ("," + routeAwardRedemptionPaxTreeRes);
        String severityAwardRedemptionPalletRes = VTSAwardRedemptionAuditHook.severityAwardRedemptionPallet(caseId + "-b", units * 7L + 40L, units * 2L + 13L);
        notes = notes + ("|" + severityAwardRedemptionPalletRes);
        double loadFactorPctAwardRedemptionBlockRes = VTSAwardRedemptionCalc.loadFactorPctAwardRedemptionBlock((double) units * 3.68 + 11.5, (double) units * 0.62 + 27.8);
        score += (long) loadFactorPctAwardRedemptionBlockRes;
        String auditAwardRedemptionTaxiRes = VTSAwardRedemptionAuditHook.auditAwardRedemptionTaxi(caseId + "-d", caseId + "-c", units * 1L + 40L, units * 4L + 5L);
        notes = notes + (";" + auditAwardRedemptionTaxiRes);
        String windowNowAwardRedemptionBagRes = VTSAwardRedemptionSchedule.windowNowAwardRedemptionBag(units * 2L + 28L, units * 9L + 15L);
        notes = notes + ("|" + windowNowAwardRedemptionBagRes);
        double bagExcessFeeAwardRedemptionCabinRes = VTSAwardRedemptionCalc.bagExcessFeeAwardRedemptionCabin((double) units * 3.98 + 18.2, (double) units * 1.4 + 4.2, (double) units * 1.1 + 29.5, (double) units * 3.12 + 19.1);
        score += (long) bagExcessFeeAwardRedemptionCabinRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeAwardRedemptionUpliftRes = VTSAwardRedemptionAdapter.encodeAwardRedemptionUplift(1394L);
        notes = notes + ("|" + encodeAwardRedemptionUpliftRes);
        long decodeAwardRedemptionGalleyRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionGalley("UPLIFT");
        score += decodeAwardRedemptionGalleyRes;
        String encodeAwardRedemptionTurnRes = VTSAwardRedemptionAdapter.encodeAwardRedemptionTurn(1232L);
        notes = notes + (";" + encodeAwardRedemptionTurnRes);
        String rateAwardRedemptionDeiceRes = VTSAwardRedemptionPolicy.rateAwardRedemptionDeice(2747L, 2720L, 577L);
        notes = notes + ("," + rateAwardRedemptionDeiceRes);
        String gradeAwardRedemptionGalleyRes = VTSAwardRedemptionPolicy.gradeAwardRedemptionGalley(2010L, 1992L, 996L);
        notes = notes + ("," + gradeAwardRedemptionGalleyRes);
        double yieldPerMileAwardRedemptionFareRes = VTSAwardRedemptionCalc.yieldPerMileAwardRedemptionFare((double) units * 0.63 + 22.6, (double) units * 3.47 + 6.3);
        score += (long) yieldPerMileAwardRedemptionFareRes;
        long steadyBandAwardRedemptionRes = VTSAwardRedemption.steadyBandAwardRedemption(units * 8L + 11L, units * 6L + 15L);
        score += steadyBandAwardRedemptionRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenAwardRedemptionFuelRes = VTSAwardRedemptionValidator.screenAwardRedemptionFuel(184L, 2883L);
        if (screenAwardRedemptionFuelRes) score += 2L;
        double reserveFuelKgAwardRedemptionUpliftRes = VTSAwardRedemptionCalc.reserveFuelKgAwardRedemptionUplift((double) units * 2.03 + 6.0, (double) units * 2.9 + 4.0, (double) units * 2.93 + 21.2);
        score += (long) reserveFuelKgAwardRedemptionUpliftRes;
        long absorbAwardRedemptionPaxAmountRes = VTSAwardRedemptionHandler.absorbAwardRedemptionPaxAmount("fly", units * 6L + 34L, units * 3L + 8L);
        score += absorbAwardRedemptionPaxAmountRes;
        double deiceFluidLitresAwardRedemptionHangarRes = VTSAwardRedemptionCalc.deiceFluidLitresAwardRedemptionHangar((double) units * 1.78 + 10.2, (double) units * 1.34 + 10.7, (double) units * 2.35 + 11.1);
        score += (long) deiceFluidLitresAwardRedemptionHangarRes;
        long decodeAwardRedemptionCabinRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionCabin("PAX");
        score += decodeAwardRedemptionCabinRes;
        long routeApprovalAwardRedemptionRes = VTSAwardRedemption.routeApprovalAwardRedemption(units * 7L + 19L, units * 6L + 25L);
        score += routeApprovalAwardRedemptionRes;
        String snapshotAwardRedemptionMealRes = VTSAwardRedemptionMapper.snapshotAwardRedemptionMeal(units * 9L + 37L, (units % 2L) == 0L, units * 7L + 29L);
        notes = notes + ("/" + snapshotAwardRedemptionMealRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunAwardRedemptionSectorRes = VTSAwardRedemptionSchedule.nextRunAwardRedemptionSector(units * 2L + 37L);
        score += nextRunAwardRedemptionSectorRes;
        long smoothAwardRedemptionDemandRes = VTSAwardRedemption.smoothAwardRedemptionDemand(new ArrayList<>(List.of(20L, 1L, 62L)));
        score += smoothAwardRedemptionDemandRes;
        long stepsPassedAwardRedemptionRes = VTSAwardRedemption.stepsPassedAwardRedemption(428L, new ArrayList<>(List.of(83L, 88L, 29L, 35L, 68L)));
        score += stepsPassedAwardRedemptionRes;
        long backoffAwardRedemptionRes = VTSAwardRedemption.backoffAwardRedemption(1992L, 700L, 2369L);
        score += backoffAwardRedemptionRes;
        long averageAwardRedemptionWeightedRes = VTSAwardRedemption.averageAwardRedemptionWeighted(new ArrayList<>(List.of(5L, 83L, 83L, 24L)), new ArrayList<>(List.of(22L, 69L, 28L, 9L, 45L)));
        score += averageAwardRedemptionWeightedRes;
        String windowForAwardRedemptionRes = VTSAwardRedemption.windowForAwardRedemption(717L, 3L);
        notes = notes + ("|" + windowForAwardRedemptionRes);
        long nextRunAwardRedemptionDispatchCargoRes = VTSAwardRedemptionSchedule.nextRunAwardRedemptionDispatchCargo(units * 2L + 4L);
        score += nextRunAwardRedemptionDispatchCargoRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelAwardRedemptionApronRes = VTSAwardRedemptionMapper.labelAwardRedemptionApron(units * 8L + 16L, (units % 2L) == 0L);
        notes = notes + (";" + labelAwardRedemptionApronRes);
        long sampledSumAwardRedemptionTurnRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionTurn(new ArrayList<>(List.of(units * 2L + 27L, units * 6L + 15L, units * 7L + 16L)));
        score += sampledSumAwardRedemptionTurnRes;
        long missedRunsAwardRedemptionBoardingRes = VTSAwardRedemptionSchedule.missedRunsAwardRedemptionBoarding(units * 6L + 40L, units * 4L + 15L);
        score += missedRunsAwardRedemptionBoardingRes;
        String reactAwardRedemptionConnectRes = VTSAwardRedemptionHandler.reactAwardRedemptionConnect("release", 761L);
        notes = notes + (";" + reactAwardRedemptionConnectRes);
        String decideAwardRedemptionConnectRes = VTSAwardRedemptionPolicy.decideAwardRedemptionConnect(units * 5L + 27L, units * 4L + 8L, units * 2L + 40L);
        notes = notes + ("/" + decideAwardRedemptionConnectRes);
        boolean isDueAwardRedemptionPalletRes = VTSAwardRedemptionSchedule.isDueAwardRedemptionPallet(units * 7L + 23L, units * 9L + 3L, units * 9L + 24L);
        if (isDueAwardRedemptionPalletRes) score += 4L;
        String routeAwardRedemptionBagMemberRes = VTSAwardRedemptionPolicy.routeAwardRedemptionBagMember(625L, 1977L, false);
        notes = notes + ("|" + routeAwardRedemptionBagMemberRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> allocateAwardRedemptionRes = VTSAwardRedemption.allocateAwardRedemption(1864L, new ArrayList<>(List.of(12L, 27L, 78L, 37L, 66L)));
        score += allocateAwardRedemptionRes.size();
        String snapshotAwardRedemptionTowRes = VTSAwardRedemptionMapper.snapshotAwardRedemptionTow(units * 5L + 26L, (units % 2L) == 0L);
        notes = notes + ("|" + snapshotAwardRedemptionTowRes);
        long sampledSumAwardRedemptionUpgradeRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionUpgrade(new ArrayList<>(List.of(units * 7L + 39L, units * 8L + 4L, units * 4L + 11L, units * 7L + 16L, units * 3L + 24L)));
        score += sampledSumAwardRedemptionUpgradeRes;
        long nextRunAwardRedemptionDispatchRes = VTSAwardRedemptionSchedule.nextRunAwardRedemptionDispatch(1823L);
        score += nextRunAwardRedemptionDispatchRes;
        String stampAwardRedemptionRes = VTSAwardRedemption.stampAwardRedemption("ops", "agent", 2804L, 2949L);
        notes = notes + ("|" + stampAwardRedemptionRes);
        long runningBalanceAwardRedemptionCargoRes = VTSAwardRedemptionJob.runningBalanceAwardRedemptionCargo(new ArrayList<>(List.of(units * 7L + 25L, units * 2L + 10L, units * 8L + 36L)), units * 9L + 12L);
        score += runningBalanceAwardRedemptionCargoRes;
        long discountAwardRedemptionRes = VTSAwardRedemption.discountAwardRedemption(1319L, 642L, false);
        score += discountAwardRedemptionRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessAwardRedemptionCabinRes = VTSAwardRedemptionJob.excessAwardRedemptionCabin(new ArrayList<>(List.of(units * 2L + 9L, units * 9L + 28L, units * 6L + 37L, units * 4L + 7L)), units * 5L + 39L);
        score += excessAwardRedemptionCabinRes;
        String decideAwardRedemptionPalletScoreRes = VTSAwardRedemptionPolicy.decideAwardRedemptionPalletScore(2719L, 649L, 1761L);
        notes = notes + ("/" + decideAwardRedemptionPalletScoreRes);
        boolean isDuplicateAwardRedemptionRes = VTSAwardRedemption.isDuplicateAwardRedemption(new ArrayList<>(List.of(30L, 33L, 33L)), 387L, 980L);
        if (isDuplicateAwardRedemptionRes) score += 5L;
        String checkAwardRedemptionLoadNotesRes = VTSAwardRedemptionValidator.checkAwardRedemptionLoadNotes(2149L, 965L);
        notes = notes + ("," + checkAwardRedemptionLoadNotesRes);
        boolean isDueAwardRedemptionWeatherStandRes = VTSAwardRedemptionSchedule.isDueAwardRedemptionWeatherStand(units * 1L + 38L, units * 5L + 36L, units * 1L + 5L);
        if (isDueAwardRedemptionWeatherStandRes) score += 4L;
        double reserveFuelKgAwardRedemptionUpgradeRes = VTSAwardRedemptionCalc.reserveFuelKgAwardRedemptionUpgrade((double) units * 3.26 + 5.3, (double) units * 2.36 + 12.8, (double) units * 2.85 + 22.8);
        score += (long) reserveFuelKgAwardRedemptionUpgradeRes;
        List<Long> spreadAwardRedemptionRes = VTSAwardRedemption.spreadAwardRedemption(1398L, new ArrayList<>(List.of(65L, 6L, 46L)));
        score += spreadAwardRedemptionRes.size();
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenAwardRedemptionTailVerdictRes = VTSAwardRedemptionValidator.screenAwardRedemptionTailVerdict(980L, 557L);
        notes = notes + ("|" + screenAwardRedemptionTailVerdictRes);
        long collapseRepeatsAwardRedemptionBlockRes = VTSAwardRedemptionJob.collapseRepeatsAwardRedemptionBlock(new ArrayList<>(List.of(units * 9L + 6L, units * 7L + 14L, units * 5L + 22L, units * 1L + 10L)));
        score += collapseRepeatsAwardRedemptionBlockRes;
        long decodeAwardRedemptionRampRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionRamp("KIOSK");
        score += decodeAwardRedemptionRampRes;
        long excessAwardRedemptionBlockRes = VTSAwardRedemptionJob.excessAwardRedemptionBlock(new ArrayList<>(List.of(76L, 15L, 28L, 1L)), 2612L);
        score += excessAwardRedemptionBlockRes;
        String slotForAwardRedemptionRes = VTSAwardRedemption.slotForAwardRedemption(units * 6L + 20L, units * 1L + 34L);
        notes = notes + ("," + slotForAwardRedemptionRes);
        long countSwitchesAwardRedemptionRes = VTSAwardRedemption.countSwitchesAwardRedemption(new ArrayList<>(List.of(units * 5L + 26L, units * 9L + 31L, units * 5L + 35L, units * 6L + 24L)));
        score += countSwitchesAwardRedemptionRes;
        long reactAwardRedemptionPaxAmountRes = VTSAwardRedemptionHandler.reactAwardRedemptionPaxAmount("mileage", 1258L, 2079L);
        score += reactAwardRedemptionPaxAmountRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumAwardRedemptionCargoRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionCargo(new ArrayList<>(List.of(41L, 1L, 18L, 5L)));
        score += sampledSumAwardRedemptionCargoRes;
        long checkAwardRedemptionWeatherMaskRes = VTSAwardRedemptionValidator.checkAwardRedemptionWeatherMask(units * 6L + 6L, units * 4L + 35L);
        score += checkAwardRedemptionWeatherMaskRes;
        String trailAwardRedemptionDeiceRes = VTSAwardRedemptionAuditHook.trailAwardRedemptionDeice("batch", "agent", 2931L, 1739L);
        notes = notes + ("/" + trailAwardRedemptionDeiceRes);
        String auditAwardRedemptionRes = VTSAwardRedemption.auditAwardRedemption("ops", "agent", 414L, 1398L);
        notes = notes + ("/" + auditAwardRedemptionRes);
        String decideAwardRedemptionPaxTreeRes = VTSAwardRedemptionPolicy.decideAwardRedemptionPaxTree(units * 4L + 5L, units * 7L + 19L, units * 6L + 16L);
        notes = notes + (";" + decideAwardRedemptionPaxTreeRes);
        long staggerAwardRedemptionRes = VTSAwardRedemption.staggerAwardRedemption(units * 5L + 29L, units * 6L + 40L, units * 4L + 2L);
        score += staggerAwardRedemptionRes;
        boolean flagRepeatAwardRedemptionRes = VTSAwardRedemption.flagRepeatAwardRedemption(new ArrayList<>(List.of(units * 7L + 15L, units * 6L + 1L, units * 6L + 5L, units * 3L + 39L)), units * 6L + 26L, units * 8L + 8L);
        if (flagRepeatAwardRedemptionRes) score += 5L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinAwardRedemptionGalleyRes = VTSAwardRedemptionCalc.turnBufferMinAwardRedemptionGalley((double) units * 1.55 + 26.3, (double) units * 1.12 + 24.9, (double) units * 1.03 + 21.8, (double) units * 3.2 + 13.4);
        score += (long) turnBufferMinAwardRedemptionGalleyRes;
        long apportionAwardRedemptionRes = VTSAwardRedemption.apportionAwardRedemption(1718L, 651L, 2084L);
        score += apportionAwardRedemptionRes;
        double reserveFuelKgAwardRedemptionDispatchRes = VTSAwardRedemptionCalc.reserveFuelKgAwardRedemptionDispatch((double) units * 0.85 + 26.2, (double) units * 1.57 + 1.1, (double) units * 2.89 + 15.1);
        score += (long) reserveFuelKgAwardRedemptionDispatchRes;
        long inspectAwardRedemptionFareMaskRes = VTSAwardRedemptionValidator.inspectAwardRedemptionFareMask(units * 8L + 32L, units * 8L + 31L);
        score += inspectAwardRedemptionFareMaskRes;
        String encodeAwardRedemptionCabinRes = VTSAwardRedemptionAdapter.encodeAwardRedemptionCabin(units * 5L + 25L);
        notes = notes + ("," + encodeAwardRedemptionCabinRes);
        String routeAwardRedemptionGalleyLadderRes = VTSAwardRedemptionPolicy.routeAwardRedemptionGalleyLadder(units * 4L + 8L, units * 9L + 35L);
        notes = notes + (";" + routeAwardRedemptionGalleyLadderRes);
        long sampledSumAwardRedemptionWeatherRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionWeather(new ArrayList<>(List.of(units * 3L + 17L, units * 8L + 21L, units * 6L + 5L, units * 5L + 39L)));
        score += sampledSumAwardRedemptionWeatherRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountAwardRedemptionStandRes = VTSAwardRedemptionJob.batchCountAwardRedemptionStand(new ArrayList<>(List.of(6L, 76L, 82L, 74L, 18L)), 763L);
        score += batchCountAwardRedemptionStandRes;
        long sampledSumAwardRedemptionBlockRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionBlock(new ArrayList<>(List.of(units * 7L + 26L, units * 2L + 35L, units * 8L + 14L)));
        score += sampledSumAwardRedemptionBlockRes;
        long bandIndexAwardRedemptionRes = VTSAwardRedemption.bandIndexAwardRedemption(2748L, new ArrayList<>(List.of(45L, 78L, 57L, 25L)));
        score += bandIndexAwardRedemptionRes;
        List<Long> chunkByLoadAwardRedemptionDispatchRes = VTSAwardRedemptionJob.chunkByLoadAwardRedemptionDispatch(new ArrayList<>(List.of(65L, 13L, 32L, 28L, 64L)), 2914L);
        score += chunkByLoadAwardRedemptionDispatchRes.size();
        long dominantAwardRedemptionLineRes = VTSAwardRedemption.dominantAwardRedemptionLine(new ArrayList<>(List.of(units * 1L + 7L, units * 9L + 21L, units * 8L + 21L, units * 3L + 21L)), new ArrayList<>(List.of(units * 4L + 34L, units * 3L + 5L, units * 6L + 36L, units * 8L + 17L)));
        score += dominantAwardRedemptionLineRes;
        String validateAwardRedemptionUpgradeVerdictRes = VTSAwardRedemptionValidator.validateAwardRedemptionUpgradeVerdict(117L, 1041L);
        notes = notes + (";" + validateAwardRedemptionUpgradeVerdictRes);
        long nextRunAwardRedemptionTaxiRes = VTSAwardRedemptionSchedule.nextRunAwardRedemptionTaxi(775L);
        score += nextRunAwardRedemptionTaxiRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateAwardRedemptionBoardingRes = VTSAwardRedemptionAdapter.negotiateAwardRedemptionBoarding(1912L, "DISPATCH");
        notes = notes + (";" + negotiateAwardRedemptionBoardingRes);
        long sampledSumAwardRedemptionCouponRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionCoupon(new ArrayList<>(List.of(units * 8L + 27L, units * 4L + 29L, units * 6L + 14L, units * 6L + 31L)));
        score += sampledSumAwardRedemptionCouponRes;
        long decodeAwardRedemptionBeltRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionBelt("SECTOR");
        score += decodeAwardRedemptionBeltRes;
        String gaugeAwardRedemptionFillRes = VTSAwardRedemption.gaugeAwardRedemptionFill(1837L, 1087L);
        notes = notes + ("," + gaugeAwardRedemptionFillRes);
        long checkAwardRedemptionPaxErrorsRes = VTSAwardRedemptionValidator.checkAwardRedemptionPaxErrors(units * 3L + 8L, units * 9L + 29L);
        score += checkAwardRedemptionPaxErrorsRes;
        double delayCompensationAwardRedemptionSlotRes = VTSAwardRedemptionCalc.delayCompensationAwardRedemptionSlot((double) units * 3.44 + 19.8, (double) units * 1.66 + 13.7, (double) units * 0.86 + 12.5, (double) units * 3.78 + 11.6, (double) units * 3.56 + 14.0);
        score += (long) delayCompensationAwardRedemptionSlotRes;
        long screenAwardRedemptionHangarMaskRes = VTSAwardRedemptionValidator.screenAwardRedemptionHangarMask(units * 6L + 14L, units * 5L + 19L);
        score += screenAwardRedemptionHangarMaskRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomAwardRedemptionRes = VTSAwardRedemption.headroomAwardRedemption(units * 8L + 31L, units * 1L + 19L);
        score += headroomAwardRedemptionRes;
        long freeUnitAwardRedemptionRes = VTSAwardRedemption.freeUnitAwardRedemption(307L, 151L);
        score += freeUnitAwardRedemptionRes;
        long penaltyAwardRedemptionDelayRes = VTSAwardRedemption.penaltyAwardRedemptionDelay(929L, 2107L);
        score += penaltyAwardRedemptionDelayRes;
        String auditAwardRedemptionFuelRes = VTSAwardRedemptionAuditHook.auditAwardRedemptionFuel(caseId + "-b", caseId + "-b", units * 4L + 35L, units * 2L + 21L);
        notes = notes + (";" + auditAwardRedemptionFuelRes);
        long bestOfferAwardRedemptionRes = VTSAwardRedemption.bestOfferAwardRedemption(788L, 679L, true);
        score += bestOfferAwardRedemptionRes;
        String encodeAwardRedemptionFareRes = VTSAwardRedemptionAdapter.encodeAwardRedemptionFare(668L);
        notes = notes + (";" + encodeAwardRedemptionFareRes);
        long batchCountAwardRedemptionCrewRes = VTSAwardRedemptionJob.batchCountAwardRedemptionCrew(new ArrayList<>(List.of(55L, 46L, 17L, 57L)), 2748L);
        score += batchCountAwardRedemptionCrewRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewAwardRedemptionPaxRes = VTSAwardRedemptionMapper.viewAwardRedemptionPax(units * 4L + 38L, (units % 2L) == 1L, units * 1L + 4L);
        notes = notes + ("," + viewAwardRedemptionPaxRes);
        String classifyAwardRedemptionTaxiRes = VTSAwardRedemptionPolicy.classifyAwardRedemptionTaxi(units * 5L + 38L, units * 4L + 19L, units * 6L + 14L);
        notes = notes + ("|" + classifyAwardRedemptionTaxiRes);
        double takeoffMassKgAwardRedemptionConnectRes = VTSAwardRedemptionCalc.takeoffMassKgAwardRedemptionConnect((double) units * 0.52 + 27.8, (double) units * 3.25 + 8.4, (double) units * 2.4 + 23.0, (double) units * 1.31 + 8.4);
        score += (long) takeoffMassKgAwardRedemptionConnectRes;
        String gradeAwardRedemptionMileageRes = VTSAwardRedemptionPolicy.gradeAwardRedemptionMileage(units * 3L + 35L, units * 4L + 26L, units * 3L + 25L);
        notes = notes + ("," + gradeAwardRedemptionMileageRes);
        long overflowCostAwardRedemptionRes = VTSAwardRedemption.overflowCostAwardRedemption(units * 6L + 8L, units * 1L + 40L);
        score += overflowCostAwardRedemptionRes;
        String classifyAwardRedemptionLoadRes = VTSAwardRedemption.classifyAwardRedemptionLoad((double) units * 0.72 + 22.1, (double) units * 3.61 + 13.4, (double) units * 0.91 + 12.3);
        notes = notes + ("," + classifyAwardRedemptionLoadRes);
        long compoundAwardRedemptionPenaltyRes = VTSAwardRedemption.compoundAwardRedemptionPenalty(1223L, 2322L);
        score += compoundAwardRedemptionPenaltyRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgAwardRedemptionBlockRes = VTSAwardRedemptionCalc.tripFuelKgAwardRedemptionBlock((double) units * 1.25 + 19.6, (double) units * 2.91 + 6.5, (double) units * 3.52 + 13.6, (double) units * 2.31 + 8.4);
        score += (long) tripFuelKgAwardRedemptionBlockRes;
        String trailAwardRedemptionRadarRes = VTSAwardRedemptionAuditHook.trailAwardRedemptionRadar("ops", "batch", 2815L, 2170L);
        notes = notes + ("," + trailAwardRedemptionRadarRes);
        String exportAwardRedemptionDispatchRes = VTSAwardRedemptionMapper.exportAwardRedemptionDispatch(units * 5L + 15L, units * 1L + 36L, (units % 2L) == 0L);
        notes = notes + ("," + exportAwardRedemptionDispatchRes);
        long sampledSumAwardRedemptionGalleyRes = VTSAwardRedemptionJob.sampledSumAwardRedemptionGalley(new ArrayList<>(List.of(units * 4L + 35L, units * 4L + 28L, units * 1L + 29L, units * 7L + 8L)));
        score += sampledSumAwardRedemptionGalleyRes;
        long priceAwardRedemptionFuelRateRes = VTSAwardRedemption.priceAwardRedemptionFuelRate(units * 9L + 24L);
        score += priceAwardRedemptionFuelRateRes;
        long rankAwardRedemptionRes = VTSAwardRedemption.rankAwardRedemption(units * 7L + 23L, units * 6L + 18L, units * 3L + 38L, (units % 2L) == 1L);
        score += rankAwardRedemptionRes;
        double reserveFuelKgAwardRedemptionLoungeRes = VTSAwardRedemptionCalc.reserveFuelKgAwardRedemptionLounge((double) units * 3.68 + 17.5, (double) units * 1.03 + 14.8, (double) units * 2.02 + 26.9);
        score += (long) reserveFuelKgAwardRedemptionLoungeRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresAwardRedemptionApronRes = VTSAwardRedemptionCalc.deiceFluidLitresAwardRedemptionApron((double) units * 3.5 + 13.8, (double) units * 0.66 + 4.9, (double) units * 2.32 + 11.5);
        score += (long) deiceFluidLitresAwardRedemptionApronRes;
        String rateAwardRedemptionLoungeRes = VTSAwardRedemptionPolicy.rateAwardRedemptionLounge(units * 7L + 18L, units * 5L + 10L, units * 7L + 35L);
        notes = notes + ("/" + rateAwardRedemptionLoungeRes);
        String screenAwardRedemptionStandVerdictRes = VTSAwardRedemptionValidator.screenAwardRedemptionStandVerdict(2787L, 1814L);
        notes = notes + ("|" + screenAwardRedemptionStandVerdictRes);
        String routeAwardRedemptionCrewScoreRes = VTSAwardRedemptionPolicy.routeAwardRedemptionCrewScore(2808L, 1038L, 404L);
        notes = notes + (";" + routeAwardRedemptionCrewScoreRes);
        long ageAwardRedemptionRes = VTSAwardRedemption.ageAwardRedemption(2589L, 1724L);
        score += ageAwardRedemptionRes;
        long spreadOfAwardRedemptionGateRes = VTSAwardRedemptionJob.spreadOfAwardRedemptionGate(new ArrayList<>(List.of(19L, 20L, 77L, 56L)));
        score += spreadOfAwardRedemptionGateRes;
        String respondAwardRedemptionGateRes = VTSAwardRedemptionHandler.respondAwardRedemptionGate("fly", units * 9L + 37L);
        notes = notes + ("/" + respondAwardRedemptionGateRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceAwardRedemptionFuelRes = VTSAwardRedemptionJob.runningBalanceAwardRedemptionFuel(new ArrayList<>(List.of(units * 3L + 1L, units * 4L + 35L, units * 3L + 31L)), units * 1L + 31L);
        score += runningBalanceAwardRedemptionFuelRes;
        boolean validateAwardRedemptionTailRes = VTSAwardRedemptionValidator.validateAwardRedemptionTail(2509L, 2691L);
        if (validateAwardRedemptionTailRes) score += 2L;
        long checkDigitAwardRedemptionRes = VTSAwardRedemption.checkDigitAwardRedemption(units * 7L + 19L);
        score += checkDigitAwardRedemptionRes;
        String stampAwardRedemptionStandRes = VTSAwardRedemptionAuditHook.stampAwardRedemptionStand("desk", "batch", 2205L, 1040L);
        notes = notes + (";" + stampAwardRedemptionStandRes);
        String labelAwardRedemptionPushbackRes = VTSAwardRedemptionMapper.labelAwardRedemptionPushback((units % 2L) == 1L, units * 4L + 37L, units * 3L + 18L);
        notes = notes + ("|" + labelAwardRedemptionPushbackRes);
        long absorbAwardRedemptionSectorAmountRes = VTSAwardRedemptionHandler.absorbAwardRedemptionSectorAmount("unknown", units * 7L + 14L, units * 1L + 18L);
        score += absorbAwardRedemptionSectorAmountRes;
        long receiveAwardRedemptionConnectAmountRes = VTSAwardRedemptionHandler.receiveAwardRedemptionConnectAmount("fly", units * 4L + 10L, units * 8L + 31L);
        score += receiveAwardRedemptionConnectAmountRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetAwardRedemptionBlockNotesRes = VTSAwardRedemptionValidator.vetAwardRedemptionBlockNotes(535L, 2512L);
        notes = notes + ("|" + vetAwardRedemptionBlockNotesRes);
        String vetAwardRedemptionCouponVerdictRes = VTSAwardRedemptionValidator.vetAwardRedemptionCouponVerdict(2224L, 1347L);
        notes = notes + (";" + vetAwardRedemptionCouponVerdictRes);
        long spreadOfAwardRedemptionTaxiRes = VTSAwardRedemptionJob.spreadOfAwardRedemptionTaxi(new ArrayList<>(List.of(units * 8L + 4L, units * 2L + 29L, units * 3L + 16L, units * 9L + 2L, units * 4L + 40L)));
        score += spreadOfAwardRedemptionTaxiRes;
        String gradeAwardRedemptionFareLadderRes = VTSAwardRedemptionPolicy.gradeAwardRedemptionFareLadder(1644L, 2686L);
        notes = notes + (";" + gradeAwardRedemptionFareLadderRes);
        String snapshotAwardRedemptionDeiceRes = VTSAwardRedemptionMapper.snapshotAwardRedemptionDeice(units * 2L + 15L, units * 2L + 19L, (units % 2L) == 1L);
        notes = notes + ("," + snapshotAwardRedemptionDeiceRes);
        long receiveAwardRedemptionLoadWeightRes = VTSAwardRedemptionHandler.receiveAwardRedemptionLoadWeight("fly", units * 2L + 19L, units * 8L + 37L);
        score += receiveAwardRedemptionLoadWeightRes;
        long decodeAwardRedemptionBagRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionBag("DISPATCH");
        score += decodeAwardRedemptionBagRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceAwardRedemptionRes = VTSAwardRedemption.stateOfServiceAwardRedemption(units * 3L + 12L, units * 6L + 34L);
        notes = notes + (";" + stateOfServiceAwardRedemptionRes);
        long trendAwardRedemptionOutlookRes = VTSAwardRedemption.trendAwardRedemptionOutlook(new ArrayList<>(List.of(50L, 75L, 3L, 42L, 28L)), 607L);
        score += trendAwardRedemptionOutlookRes;
        double delayCompensationAwardRedemptionStandRes = VTSAwardRedemptionCalc.delayCompensationAwardRedemptionStand((double) units * 3.96 + 4.1, (double) units * 1.52 + 25.6, (double) units * 3.6 + 2.3, (double) units * 3.52 + 13.6, (double) units * 2.91 + 25.5);
        score += (long) delayCompensationAwardRedemptionStandRes;
        String decideAwardRedemptionUpgradeMemberRes = VTSAwardRedemptionPolicy.decideAwardRedemptionUpgradeMember(units * 5L + 29L, units * 3L + 31L, (units % 2L) == 0L);
        notes = notes + ("|" + decideAwardRedemptionUpgradeMemberRes);
        String auditAwardRedemptionLoadRes = VTSAwardRedemptionAuditHook.auditAwardRedemptionLoad("batch", "desk", 61L, 2961L);
        notes = notes + (";" + auditAwardRedemptionLoadRes);
        String reactAwardRedemptionGalleyRes = VTSAwardRedemptionHandler.reactAwardRedemptionGalley("unknown", units * 3L + 5L);
        notes = notes + ("/" + reactAwardRedemptionGalleyRes);
        boolean receiveAwardRedemptionSlottingAcceptsRes = VTSAwardRedemptionHandler.receiveAwardRedemptionSlottingAccepts("release", 2767L, 2122L);
        if (receiveAwardRedemptionSlottingAcceptsRes) score += 8L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeAwardRedemptionBlockMemberRes = VTSAwardRedemptionPolicy.gradeAwardRedemptionBlockMember(units * 4L + 16L, units * 3L + 22L, (units % 2L) == 0L);
        notes = notes + ("," + gradeAwardRedemptionBlockMemberRes);
        boolean isDueAwardRedemptionWeatherRes = VTSAwardRedemptionSchedule.isDueAwardRedemptionWeather(2164L, 1631L, 1657L);
        if (isDueAwardRedemptionWeatherRes) score += 9L;
        long trimmedAverageAwardRedemptionRes = VTSAwardRedemption.trimmedAverageAwardRedemption(new ArrayList<>(List.of(35L, 53L, 46L, 64L, 55L)), new ArrayList<>(List.of(76L, 45L, 41L, 18L, 41L)));
        score += trimmedAverageAwardRedemptionRes;
        String exportAwardRedemptionBlockRes = VTSAwardRedemptionMapper.exportAwardRedemptionBlock((units % 2L) == 1L, units * 9L + 33L, units * 7L + 38L);
        notes = notes + ("," + exportAwardRedemptionBlockRes);
        double tripFuelKgAwardRedemptionBeltRes = VTSAwardRedemptionCalc.tripFuelKgAwardRedemptionBelt((double) units * 3.14 + 13.3, (double) units * 3.11 + 11.7, (double) units * 2.55 + 9.9, (double) units * 1.58 + 16.4);
        score += (long) tripFuelKgAwardRedemptionBeltRes;
        long accrueLateAwardRedemptionRes = VTSAwardRedemption.accrueLateAwardRedemption(2598L, 482L);
        score += accrueLateAwardRedemptionRes;
        long runningBalanceAwardRedemptionLoadRes = VTSAwardRedemptionJob.runningBalanceAwardRedemptionLoad(new ArrayList<>(List.of(units * 6L + 36L, units * 8L + 36L, units * 5L + 20L, units * 5L + 4L)), units * 8L + 2L);
        score += runningBalanceAwardRedemptionLoadRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyAwardRedemptionMealTreeRes = VTSAwardRedemptionPolicy.classifyAwardRedemptionMealTree(705L, 1754L, 2161L);
        notes = notes + (";" + classifyAwardRedemptionMealTreeRes);
        String inspectAwardRedemptionHangarVerdictRes = VTSAwardRedemptionValidator.inspectAwardRedemptionHangarVerdict(1201L, 374L);
        notes = notes + (";" + inspectAwardRedemptionHangarVerdictRes);
        String digestAwardRedemptionPalletRes = VTSAwardRedemptionMapper.digestAwardRedemptionPallet((units % 2L) == 0L, units * 3L + 5L, units * 2L + 14L);
        notes = notes + (";" + digestAwardRedemptionPalletRes);
        long envelopeSumAwardRedemptionRadarRes = VTSAwardRedemptionAdapter.envelopeSumAwardRedemptionRadar(new ArrayList<>(List.of(85L, 6L, 5L, 78L, 54L)));
        score += envelopeSumAwardRedemptionRadarRes;
        long runningBalanceAwardRedemptionStandRes = VTSAwardRedemptionJob.runningBalanceAwardRedemptionStand(new ArrayList<>(List.of(units * 6L + 9L, units * 5L + 14L, units * 4L + 37L, units * 6L + 20L, units * 1L + 28L)), units * 1L + 20L);
        score += runningBalanceAwardRedemptionStandRes;
        String inspectAwardRedemptionMileageVerdictRes = VTSAwardRedemptionValidator.inspectAwardRedemptionMileageVerdict(units * 5L + 25L, units * 2L + 29L);
        notes = notes + (";" + inspectAwardRedemptionMileageVerdictRes);
        String exportAwardRedemptionCabinRes = VTSAwardRedemptionMapper.exportAwardRedemptionCabin((units % 2L) == 0L, units * 5L + 36L);
        notes = notes + (";" + exportAwardRedemptionCabinRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotAwardRedemptionCouponRes = VTSAwardRedemptionMapper.snapshotAwardRedemptionCoupon(units * 5L + 36L, units * 2L + 18L, (units % 2L) == 0L);
        notes = notes + ("," + snapshotAwardRedemptionCouponRes);
        String respondAwardRedemptionMealRes = VTSAwardRedemptionHandler.respondAwardRedemptionMeal("fly", units * 6L + 31L);
        notes = notes + (";" + respondAwardRedemptionMealRes);
        String rateAwardRedemptionGalleyTreeRes = VTSAwardRedemptionPolicy.rateAwardRedemptionGalleyTree(units * 4L + 3L, units * 3L + 38L, units * 1L + 34L);
        notes = notes + ("/" + rateAwardRedemptionGalleyTreeRes);
        long runningBalanceAwardRedemptionRerouteRes = VTSAwardRedemptionJob.runningBalanceAwardRedemptionReroute(new ArrayList<>(List.of(units * 4L + 15L, units * 2L + 32L, units * 3L + 14L)), units * 6L + 16L);
        score += runningBalanceAwardRedemptionRerouteRes;
        String absorbAwardRedemptionCabinRes = VTSAwardRedemptionHandler.absorbAwardRedemptionCabin("ticket", units * 5L + 14L);
        notes = notes + (";" + absorbAwardRedemptionCabinRes);
        long spreadOfAwardRedemptionSlottingRes = VTSAwardRedemptionJob.spreadOfAwardRedemptionSlotting(new ArrayList<>(List.of(units * 5L + 35L, units * 1L + 25L, units * 5L + 39L, units * 9L + 30L, units * 5L + 22L)));
        score += spreadOfAwardRedemptionSlottingRes;
        String windowNowAwardRedemptionKioskRes = VTSAwardRedemptionSchedule.windowNowAwardRedemptionKiosk(138L, 1786L);
        notes = notes + ("|" + windowNowAwardRedemptionKioskRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunAwardRedemptionPaxRes = VTSAwardRedemptionSchedule.nextRunAwardRedemptionPax(units * 1L + 2L);
        score += nextRunAwardRedemptionPaxRes;
        long envelopeSumAwardRedemptionKioskRes = VTSAwardRedemptionAdapter.envelopeSumAwardRedemptionKiosk(new ArrayList<>(List.of(units * 9L + 23L, units * 5L + 38L, units * 6L + 17L)));
        score += envelopeSumAwardRedemptionKioskRes;
        long excessAwardRedemptionManifestRes = VTSAwardRedemptionJob.excessAwardRedemptionManifest(new ArrayList<>(List.of(units * 5L + 20L, units * 4L + 40L, units * 8L + 3L, units * 8L + 16L)), units * 9L + 5L);
        score += excessAwardRedemptionManifestRes;
        long decodeAwardRedemptionTailRes = VTSAwardRedemptionAdapter.decodeAwardRedemptionTail("DISPATCH");
        score += decodeAwardRedemptionTailRes;
        long ladderAwardRedemptionChargeRes = VTSAwardRedemption.ladderAwardRedemptionCharge(774L, 2212L);
        score += ladderAwardRedemptionChargeRes;
        long interpolateAwardRedemptionRes = VTSAwardRedemption.interpolateAwardRedemption(units * 5L + 32L);
        score += interpolateAwardRedemptionRes;
        long modularAwardRedemptionKeyRes = VTSAwardRedemption.modularAwardRedemptionKey(1629L);
        score += modularAwardRedemptionKeyRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // AwardRedemption review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgAwardRedemptionUpgradeRes = VTSAwardRedemptionCalc.tripFuelKgAwardRedemptionUpgrade((double) units * 2.97 + 25.9, (double) units * 1.02 + 28.7, (double) units * 2.14 + 2.1, (double) units * 0.56 + 29.0);
        score += (long) tripFuelKgAwardRedemptionUpgradeRes;
        String viewAwardRedemptionBoardingRes = VTSAwardRedemptionMapper.viewAwardRedemptionBoarding(units * 2L + 19L, units * 4L + 30L, (units % 2L) == 1L);
        notes = notes + ("," + viewAwardRedemptionBoardingRes);
        long vetAwardRedemptionBlockMaskRes = VTSAwardRedemptionValidator.vetAwardRedemptionBlockMask(1130L, 1439L);
        score += vetAwardRedemptionBlockMaskRes;
        long envelopeSumAwardRedemptionGateRes = VTSAwardRedemptionAdapter.envelopeSumAwardRedemptionGate(new ArrayList<>(List.of(18L, 12L, 71L, 39L)));
        score += envelopeSumAwardRedemptionGateRes;
        String stampAwardRedemptionWeatherRes = VTSAwardRedemptionAuditHook.stampAwardRedemptionWeather("ops", "ops", 311L, 2636L);
        notes = notes + (";" + stampAwardRedemptionWeatherRes);
        long respondAwardRedemptionMileageAmountRes = VTSAwardRedemptionHandler.respondAwardRedemptionMileageAmount("release", 1331L, 1969L);
        score += respondAwardRedemptionMileageAmountRes;
        long nextOpenDayAwardRedemptionBeltRes = VTSAwardRedemptionSchedule.nextOpenDayAwardRedemptionBelt(1324L, new ArrayList<>(List.of(2L, 32L, 59L, 90L, 57L)));
        score += nextOpenDayAwardRedemptionBeltRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewAwardRedemption(String caseId, long units) {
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
