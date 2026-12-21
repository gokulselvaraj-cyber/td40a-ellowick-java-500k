package com.vantersea.loyaltycargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoAwardRedemption: runs every rule and layer of the entity in steps. */
public final class VTSCargoAwardRedemptionReview {
    private VTSCargoAwardRedemptionReview() {}

    // CargoAwardRedemption review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionBag((units % 2L) == 0L, units * 8L + 5L);
        notes = notes + (";" + viewCargoAwardRedemptionBagRes);
        String receiveCargoAwardRedemptionTurnRes = VTSCargoAwardRedemptionHandler.receiveCargoAwardRedemptionTurn("fly", units * 7L + 33L);
        notes = notes + ("|" + receiveCargoAwardRedemptionTurnRes);
        long approvalForCargoAwardRedemptionRes = VTSCargoAwardRedemption.approvalForCargoAwardRedemption(2885L, 166L);
        score += approvalForCargoAwardRedemptionRes;
        long unmatchedCargoAwardRedemptionRes = VTSCargoAwardRedemption.unmatchedCargoAwardRedemption(new ArrayList<>(List.of(53L, 10L, 1L)), new ArrayList<>(List.of(17L, 61L, 20L, 68L, 3L)), 1899L);
        score += unmatchedCargoAwardRedemptionRes;
        long apportionCargoAwardRedemptionRes = VTSCargoAwardRedemption.apportionCargoAwardRedemption(1142L, 1092L, 1873L);
        score += apportionCargoAwardRedemptionRes;
        String vetCargoAwardRedemptionPushbackVerdictRes = VTSCargoAwardRedemptionValidator.vetCargoAwardRedemptionPushbackVerdict(units * 3L + 29L, units * 4L + 39L);
        notes = notes + ("," + vetCargoAwardRedemptionPushbackVerdictRes);
        long decodeCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionAdapter.decodeCargoAwardRedemptionBag("TOW");
        score += decodeCargoAwardRedemptionBagRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAwardRedemptionApronRes = VTSCargoAwardRedemptionPolicy.gradeCargoAwardRedemptionApron(2778L, 2802L, 612L);
        notes = notes + (";" + gradeCargoAwardRedemptionApronRes);
        String inspectCargoAwardRedemptionTowVerdictRes = VTSCargoAwardRedemptionValidator.inspectCargoAwardRedemptionTowVerdict(1528L, 437L);
        notes = notes + (";" + inspectCargoAwardRedemptionTowVerdictRes);
        long spreadOfCargoAwardRedemptionLoungeRes = VTSCargoAwardRedemptionJob.spreadOfCargoAwardRedemptionLounge(new ArrayList<>(List.of(units * 7L + 3L, units * 8L + 23L, units * 2L + 23L)));
        score += spreadOfCargoAwardRedemptionLoungeRes;
        String decideCargoAwardRedemptionKioskLadderRes = VTSCargoAwardRedemptionPolicy.decideCargoAwardRedemptionKioskLadder(2981L, 2022L);
        notes = notes + ("," + decideCargoAwardRedemptionKioskLadderRes);
        long screenCargoAwardRedemptionLoadErrorsRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionLoadErrors(175L, 604L);
        score += screenCargoAwardRedemptionLoadErrorsRes;
        double turnBufferMinCargoAwardRedemptionHangarRes = VTSCargoAwardRedemptionCalc.turnBufferMinCargoAwardRedemptionHangar((double) units * 0.73 + 28.0, (double) units * 2.65 + 2.3, (double) units * 2.12 + 17.3, (double) units * 3.0 + 19.6);
        score += (long) turnBufferMinCargoAwardRedemptionHangarRes;
        long countOverCargoAwardRedemptionRes = VTSCargoAwardRedemption.countOverCargoAwardRedemption(new ArrayList<>(List.of(units * 1L + 17L, units * 8L + 3L, units * 7L + 5L)), units * 5L + 29L);
        score += countOverCargoAwardRedemptionRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoAwardRedemptionDispatchRes = VTSCargoAwardRedemptionJob.sampledSumCargoAwardRedemptionDispatch(new ArrayList<>(List.of(units * 1L + 14L, units * 3L + 16L, units * 5L + 25L, units * 1L + 8L, units * 4L + 14L)));
        score += sampledSumCargoAwardRedemptionDispatchRes;
        String exportCargoAwardRedemptionCargoRes = VTSCargoAwardRedemptionMapper.exportCargoAwardRedemptionCargo(units * 1L + 11L, (units % 2L) == 0L);
        notes = notes + (";" + exportCargoAwardRedemptionCargoRes);
        String screenCargoAwardRedemptionSlottingVerdictRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionSlottingVerdict(153L, 2835L);
        notes = notes + (";" + screenCargoAwardRedemptionSlottingVerdictRes);
        long nextRunCargoAwardRedemptionFuelRes = VTSCargoAwardRedemptionSchedule.nextRunCargoAwardRedemptionFuel(units * 7L + 36L);
        score += nextRunCargoAwardRedemptionFuelRes;
        String checkpointCargoAwardRedemptionLoadRes = VTSCargoAwardRedemptionAuditHook.checkpointCargoAwardRedemptionLoad("ops", 1366L);
        notes = notes + ("/" + checkpointCargoAwardRedemptionLoadRes);
        String negotiateCargoAwardRedemptionHangarRes = VTSCargoAwardRedemptionAdapter.negotiateCargoAwardRedemptionHangar(2943L, "MEAL");
        notes = notes + (";" + negotiateCargoAwardRedemptionHangarRes);
        boolean reactCargoAwardRedemptionSlottingAcceptsRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionSlottingAccepts("dispatch", units * 2L + 8L, units * 7L + 33L);
        if (reactCargoAwardRedemptionSlottingAcceptsRes) score += 6L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoAwardRedemptionSectorRes = VTSCargoAwardRedemptionAdapter.envelopeSumCargoAwardRedemptionSector(new ArrayList<>(List.of(units * 1L + 36L, units * 9L + 11L, units * 1L + 22L, units * 8L + 25L, units * 4L + 34L)));
        score += envelopeSumCargoAwardRedemptionSectorRes;
        long sampledSumCargoAwardRedemptionFuelRes = VTSCargoAwardRedemptionJob.sampledSumCargoAwardRedemptionFuel(new ArrayList<>(List.of(units * 3L + 23L, units * 5L + 37L, units * 5L + 9L, units * 7L + 7L, units * 7L + 13L)));
        score += sampledSumCargoAwardRedemptionFuelRes;
        double crewDutyHoursCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionCalc.crewDutyHoursCargoAwardRedemptionBag((double) units * 2.44 + 23.2, (double) units * 2.39 + 6.8, (double) units * 2.13 + 29.8);
        score += (long) crewDutyHoursCargoAwardRedemptionBagRes;
        long reactCargoAwardRedemptionBagWeightRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionBagWeight("fly", units * 2L + 18L, units * 7L + 34L);
        score += reactCargoAwardRedemptionBagWeightRes;
        List<Long> apportionCargoAwardRedemptionLinesRes = VTSCargoAwardRedemption.apportionCargoAwardRedemptionLines(2581L, new ArrayList<>(List.of(54L, 58L, 70L)));
        score += apportionCargoAwardRedemptionLinesRes.size();
        String windowNowCargoAwardRedemptionCrewRes = VTSCargoAwardRedemptionSchedule.windowNowCargoAwardRedemptionCrew(units * 8L + 8L, units * 6L + 27L);
        notes = notes + ("|" + windowNowCargoAwardRedemptionCrewRes);
        String gradeCargoAwardRedemptionBagMemberRes = VTSCargoAwardRedemptionPolicy.gradeCargoAwardRedemptionBagMember(1114L, 2870L, false);
        notes = notes + (";" + gradeCargoAwardRedemptionBagMemberRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoAwardRedemptionRes = VTSCargoAwardRedemption.isDuplicateCargoAwardRedemption(new ArrayList<>(List.of(units * 1L + 31L, units * 9L + 29L, units * 6L + 2L, units * 9L + 36L)), units * 6L + 36L, units * 8L + 30L);
        if (isDuplicateCargoAwardRedemptionRes) score += 5L;
        String classifyCargoAwardRedemptionConnectRes = VTSCargoAwardRedemptionPolicy.classifyCargoAwardRedemptionConnect(units * 3L + 33L, units * 9L + 39L, units * 5L + 17L);
        notes = notes + ("/" + classifyCargoAwardRedemptionConnectRes);
        List<Long> tallyBandsCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionJob.tallyBandsCargoAwardRedemptionTail(new ArrayList<>(List.of(units * 5L + 37L, units * 5L + 7L, units * 7L + 37L, units * 9L + 13L)));
        score += tallyBandsCargoAwardRedemptionTailRes.size();
        String viewCargoAwardRedemptionGateRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionGate((units % 2L) == 0L, units * 6L + 7L);
        notes = notes + ("," + viewCargoAwardRedemptionGateRes);
        boolean screenCargoAwardRedemptionRampRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionRamp(2892L, 233L);
        if (screenCargoAwardRedemptionRampRes) score += 9L;
        long freeUnitCargoAwardRedemptionRes = VTSCargoAwardRedemption.freeUnitCargoAwardRedemption(units * 9L + 26L, units * 1L + 22L);
        score += freeUnitCargoAwardRedemptionRes;
        List<Long> rationCargoAwardRedemptionRes = VTSCargoAwardRedemption.rationCargoAwardRedemption(new ArrayList<>(List.of(31L, 27L, 6L, 42L)), 2594L);
        score += rationCargoAwardRedemptionRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoAwardRedemptionStandLoadRes = VTSCargoAwardRedemptionAdapter.negotiateCargoAwardRedemptionStandLoad(2774L, "LOUNGE");
        notes = notes + ("|" + negotiateCargoAwardRedemptionStandLoadRes);
        long ladderCargoAwardRedemptionChargeRes = VTSCargoAwardRedemption.ladderCargoAwardRedemptionCharge(units * 3L + 25L, units * 6L + 2L);
        score += ladderCargoAwardRedemptionChargeRes;
        long checkCargoAwardRedemptionPalletErrorsRes = VTSCargoAwardRedemptionValidator.checkCargoAwardRedemptionPalletErrors(239L, 1434L);
        score += checkCargoAwardRedemptionPalletErrorsRes;
        List<Long> allocateCargoAwardRedemptionRes = VTSCargoAwardRedemption.allocateCargoAwardRedemption(1534L, new ArrayList<>(List.of(59L, 16L, 81L)));
        score += allocateCargoAwardRedemptionRes.size();
        long reconcileCargoAwardRedemptionRes = VTSCargoAwardRedemption.reconcileCargoAwardRedemption(new ArrayList<>(List.of(units * 1L + 8L, units * 9L + 35L, units * 8L + 35L, units * 4L + 29L, units * 6L + 34L)), new ArrayList<>(List.of(units * 3L + 12L, units * 5L + 1L, units * 6L + 40L, units * 4L + 35L)), units * 3L + 35L);
        score += reconcileCargoAwardRedemptionRes;
        long smoothCargoAwardRedemptionDemandRes = VTSCargoAwardRedemption.smoothCargoAwardRedemptionDemand(new ArrayList<>(List.of(1L, 52L, 67L, 62L, 57L)));
        score += smoothCargoAwardRedemptionDemandRes;
        long longestStreakCargoAwardRedemptionPaxRes = VTSCargoAwardRedemptionJob.longestStreakCargoAwardRedemptionPax(new ArrayList<>(List.of(8L, 14L, 9L, 13L)), 987L);
        score += longestStreakCargoAwardRedemptionPaxRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoAwardRedemptionBlockStrictRes = VTSCargoAwardRedemptionHandler.handleCargoAwardRedemptionBlockStrict("ticket", 1097L, 29L);
        notes = notes + ("/" + handleCargoAwardRedemptionBlockStrictRes);
        long screenCargoAwardRedemptionBagErrorsRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionBagErrors(units * 2L + 6L, units * 3L + 38L);
        score += screenCargoAwardRedemptionBagErrorsRes;
        double yieldPerMileCargoAwardRedemptionCargoRes = VTSCargoAwardRedemptionCalc.yieldPerMileCargoAwardRedemptionCargo((double) units * 3.26 + 11.0, (double) units * 2.16 + 5.7);
        score += (long) yieldPerMileCargoAwardRedemptionCargoRes;
        long staggerCargoAwardRedemptionRes = VTSCargoAwardRedemption.staggerCargoAwardRedemption(units * 7L + 8L, units * 1L + 39L, units * 2L + 38L);
        score += staggerCargoAwardRedemptionRes;
        long ageCargoAwardRedemptionRes = VTSCargoAwardRedemption.ageCargoAwardRedemption(724L, 2441L);
        score += ageCargoAwardRedemptionRes;
        double takeoffMassKgCargoAwardRedemptionBlockRes = VTSCargoAwardRedemptionCalc.takeoffMassKgCargoAwardRedemptionBlock((double) units * 1.41 + 20.2, (double) units * 3.54 + 25.1, (double) units * 2.25 + 11.8, (double) units * 3.56 + 25.7);
        score += (long) takeoffMassKgCargoAwardRedemptionBlockRes;
        long handleCargoAwardRedemptionUpgradeWeightRes = VTSCargoAwardRedemptionHandler.handleCargoAwardRedemptionUpgradeWeight("ticket", units * 8L + 31L, units * 8L + 16L);
        score += handleCargoAwardRedemptionUpgradeWeightRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoAwardRedemptionManifestRes = VTSCargoAwardRedemptionJob.spreadOfCargoAwardRedemptionManifest(new ArrayList<>(List.of(units * 5L + 15L, units * 2L + 31L, units * 9L + 3L, units * 6L + 20L, units * 4L + 38L)));
        score += spreadOfCargoAwardRedemptionManifestRes;
        long inspectCargoAwardRedemptionBeltMaskRes = VTSCargoAwardRedemptionValidator.inspectCargoAwardRedemptionBeltMask(units * 5L + 5L, units * 9L + 12L);
        score += inspectCargoAwardRedemptionBeltMaskRes;
        long missedRunsCargoAwardRedemptionTaxiRes = VTSCargoAwardRedemptionSchedule.missedRunsCargoAwardRedemptionTaxi(2080L, 2696L);
        score += missedRunsCargoAwardRedemptionTaxiRes;
        String negotiateCargoAwardRedemptionFuelRes = VTSCargoAwardRedemptionAdapter.negotiateCargoAwardRedemptionFuel(2013L, "HELD");
        notes = notes + ("," + negotiateCargoAwardRedemptionFuelRes);
        String judgeCargoAwardRedemptionTurnTreeRes = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionTurnTree(854L, 604L, 227L);
        notes = notes + ("|" + judgeCargoAwardRedemptionTurnTreeRes);
        long accrueLateCargoAwardRedemptionRes = VTSCargoAwardRedemption.accrueLateCargoAwardRedemption(units * 9L + 11L, units * 3L + 31L);
        score += accrueLateCargoAwardRedemptionRes;
        long splitCargoAwardRedemptionFeeRes = VTSCargoAwardRedemption.splitCargoAwardRedemptionFee(2571L, 1323L, 2415L);
        score += splitCargoAwardRedemptionFeeRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoAwardRedemptionBlockRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionBlock(units * 3L + 31L, (units % 2L) == 0L);
        notes = notes + ("," + viewCargoAwardRedemptionBlockRes);
        String gradeCargoAwardRedemptionManifestScoreRes = VTSCargoAwardRedemptionPolicy.gradeCargoAwardRedemptionManifestScore(units * 9L + 28L, units * 5L + 37L, units * 3L + 21L);
        notes = notes + ("/" + gradeCargoAwardRedemptionManifestScoreRes);
        String judgeCargoAwardRedemptionSlotScoreRes = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionSlotScore(1935L, 2365L, 2226L);
        notes = notes + (";" + judgeCargoAwardRedemptionSlotScoreRes);
        String classifyCargoAwardRedemptionLoadRes = VTSCargoAwardRedemption.classifyCargoAwardRedemptionLoad((double) units * 0.87 + 9.8, (double) units * 1.95 + 24.1, (double) units * 3.36 + 12.8);
        notes = notes + ("/" + classifyCargoAwardRedemptionLoadRes);
        double takeoffMassKgCargoAwardRedemptionCabinRes = VTSCargoAwardRedemptionCalc.takeoffMassKgCargoAwardRedemptionCabin((double) units * 3.84 + 9.7, (double) units * 3.91 + 3.2, (double) units * 1.24 + 13.2, (double) units * 0.98 + 16.5);
        score += (long) takeoffMassKgCargoAwardRedemptionCabinRes;
        double takeoffMassKgCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionCalc.takeoffMassKgCargoAwardRedemptionTail((double) units * 3.23 + 25.2, (double) units * 3.87 + 24.2, (double) units * 1.48 + 25.1, (double) units * 0.51 + 14.4);
        score += (long) takeoffMassKgCargoAwardRedemptionTailRes;
        boolean receiveCargoAwardRedemptionCrewAcceptsRes = VTSCargoAwardRedemptionHandler.receiveCargoAwardRedemptionCrewAccepts("unknown", 243L, 764L);
        if (receiveCargoAwardRedemptionCrewAcceptsRes) score += 9L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoAwardRedemptionLoungeRes = VTSCargoAwardRedemptionJob.sampledSumCargoAwardRedemptionLounge(new ArrayList<>(List.of(units * 1L + 37L, units * 7L + 17L, units * 5L + 1L, units * 1L + 12L, units * 1L + 20L)));
        score += sampledSumCargoAwardRedemptionLoungeRes;
        long missedRunsCargoAwardRedemptionHoldRes = VTSCargoAwardRedemptionSchedule.missedRunsCargoAwardRedemptionHold(832L, 2023L);
        score += missedRunsCargoAwardRedemptionHoldRes;
        String hysteresisCargoAwardRedemptionRes = VTSCargoAwardRedemption.hysteresisCargoAwardRedemption(334L, "batch");
        notes = notes + ("/" + hysteresisCargoAwardRedemptionRes);
        long nearestCargoAwardRedemptionPointRes = VTSCargoAwardRedemption.nearestCargoAwardRedemptionPoint(1747L, new ArrayList<>(List.of(12L, 23L, 49L, 86L)));
        score += nearestCargoAwardRedemptionPointRes;
        String trailCargoAwardRedemptionStandRes = VTSCargoAwardRedemptionAuditHook.trailCargoAwardRedemptionStand(caseId + "-d", caseId + "-d", units * 6L + 20L, units * 2L + 38L);
        notes = notes + ("/" + trailCargoAwardRedemptionStandRes);
        double tripFuelKgCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionCalc.tripFuelKgCargoAwardRedemptionBag((double) units * 2.43 + 18.7, (double) units * 3.48 + 20.4, (double) units * 3.36 + 23.4, (double) units * 3.01 + 25.2);
        score += (long) tripFuelKgCargoAwardRedemptionBagRes;
        String judgeCargoAwardRedemptionDispatchLadderRes = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionDispatchLadder(1514L, 2271L);
        notes = notes + ("/" + judgeCargoAwardRedemptionDispatchLadderRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoAwardRedemptionRerouteRes = VTSCargoAwardRedemptionSchedule.nextRunCargoAwardRedemptionReroute(2306L);
        score += nextRunCargoAwardRedemptionRerouteRes;
        long nextOpenDayCargoAwardRedemptionMealRes = VTSCargoAwardRedemptionSchedule.nextOpenDayCargoAwardRedemptionMeal(2304L, new ArrayList<>(List.of(62L, 72L, 62L)));
        score += nextOpenDayCargoAwardRedemptionMealRes;
        long decodeCargoAwardRedemptionSlottingRes = VTSCargoAwardRedemptionAdapter.decodeCargoAwardRedemptionSlotting("CABIN");
        score += decodeCargoAwardRedemptionSlottingRes;
        String decideCargoAwardRedemptionBlockRes = VTSCargoAwardRedemptionPolicy.decideCargoAwardRedemptionBlock(153L, 110L, 2965L);
        notes = notes + ("/" + decideCargoAwardRedemptionBlockRes);
        long collapseRepeatsCargoAwardRedemptionHoldRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionHold(new ArrayList<>(List.of(units * 9L + 23L, units * 7L + 19L, units * 1L + 15L, units * 5L + 33L)));
        score += collapseRepeatsCargoAwardRedemptionHoldRes;
        long countSwitchesCargoAwardRedemptionRes = VTSCargoAwardRedemption.countSwitchesCargoAwardRedemption(new ArrayList<>(List.of(61L, 56L, 16L, 89L)));
        score += countSwitchesCargoAwardRedemptionRes;
        long collapseRepeatsCargoAwardRedemptionRampRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionRamp(new ArrayList<>(List.of(units * 8L + 40L, units * 3L + 36L, units * 1L + 39L, units * 2L + 37L, units * 6L + 21L)));
        score += collapseRepeatsCargoAwardRedemptionRampRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexCargoAwardRedemptionRes = VTSCargoAwardRedemption.bandIndexCargoAwardRedemption(21L, new ArrayList<>(List.of(15L, 15L, 65L, 19L, 53L)));
        score += bandIndexCargoAwardRedemptionRes;
        long batchCountCargoAwardRedemptionRampRes = VTSCargoAwardRedemptionJob.batchCountCargoAwardRedemptionRamp(new ArrayList<>(List.of(61L, 12L, 59L, 81L, 15L)), 2520L);
        score += batchCountCargoAwardRedemptionRampRes;
        long decodeCargoAwardRedemptionSectorRes = VTSCargoAwardRedemptionAdapter.decodeCargoAwardRedemptionSector("KIOSK");
        score += decodeCargoAwardRedemptionSectorRes;
        long roundedPriceCargoAwardRedemptionRes = VTSCargoAwardRedemption.roundedPriceCargoAwardRedemption(units * 2L + 35L, units * 6L + 38L, (units % 2L) == 0L);
        score += roundedPriceCargoAwardRedemptionRes;
        String judgeCargoAwardRedemptionPaxMemberRes = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionPaxMember(1685L, 1517L, true);
        notes = notes + ("|" + judgeCargoAwardRedemptionPaxMemberRes);
        String summaryCargoAwardRedemptionSlottingRes = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionSlotting(units * 3L + 18L, (units % 2L) == 0L);
        notes = notes + ("|" + summaryCargoAwardRedemptionSlottingRes);
        long fairShareCargoAwardRedemptionRes = VTSCargoAwardRedemption.fairShareCargoAwardRedemption(units * 3L + 25L, units * 3L + 35L);
        score += fairShareCargoAwardRedemptionRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCargoAwardRedemptionKeyRes = VTSCargoAwardRedemption.modularCargoAwardRedemptionKey(1638L);
        score += modularCargoAwardRedemptionKeyRes;
        long collapseRepeatsCargoAwardRedemptionFuelRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionFuel(new ArrayList<>(List.of(units * 1L + 3L, units * 1L + 9L, units * 3L + 23L)));
        score += collapseRepeatsCargoAwardRedemptionFuelRes;
        long collapseRepeatsCargoAwardRedemptionTowRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionTow(new ArrayList<>(List.of(units * 9L + 3L, units * 1L + 35L, units * 8L + 23L, units * 8L + 25L, units * 3L + 3L)));
        score += collapseRepeatsCargoAwardRedemptionTowRes;
        long batchCountCargoAwardRedemptionHangarRes = VTSCargoAwardRedemptionJob.batchCountCargoAwardRedemptionHangar(new ArrayList<>(List.of(82L, 86L, 38L, 64L, 86L)), 2763L);
        score += batchCountCargoAwardRedemptionHangarRes;
        double turnBufferMinCargoAwardRedemptionSectorRes = VTSCargoAwardRedemptionCalc.turnBufferMinCargoAwardRedemptionSector((double) units * 1.18 + 17.3, (double) units * 2.86 + 26.5, (double) units * 1.27 + 3.3, (double) units * 2.68 + 8.7);
        score += (long) turnBufferMinCargoAwardRedemptionSectorRes;
        String classifyCargoAwardRedemptionGalleyScoreRes = VTSCargoAwardRedemptionPolicy.classifyCargoAwardRedemptionGalleyScore(2951L, 245L, 1646L);
        notes = notes + (";" + classifyCargoAwardRedemptionGalleyScoreRes);
        boolean validateCargoAwardRedemptionConnectRes = VTSCargoAwardRedemptionValidator.validateCargoAwardRedemptionConnect(331L, 1729L);
        if (validateCargoAwardRedemptionConnectRes) score += 9L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionJob.longestStreakCargoAwardRedemptionTail(new ArrayList<>(List.of(units * 9L + 19L, units * 4L + 16L, units * 8L + 6L, units * 5L + 3L, units * 4L + 6L)), units * 2L + 21L);
        score += longestStreakCargoAwardRedemptionTailRes;
        String classifyCargoAwardRedemptionTaxiMemberRes = VTSCargoAwardRedemptionPolicy.classifyCargoAwardRedemptionTaxiMember(2776L, 1489L, true);
        notes = notes + ("/" + classifyCargoAwardRedemptionTaxiMemberRes);
        String encodeCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionAdapter.encodeCargoAwardRedemptionTail(1934L);
        notes = notes + (";" + encodeCargoAwardRedemptionTailRes);
        String judgeCargoAwardRedemptionSectorLadderRes = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionSectorLadder(units * 5L + 6L, units * 7L + 24L);
        notes = notes + ("/" + judgeCargoAwardRedemptionSectorLadderRes);
        String receiveCargoAwardRedemptionApronRes = VTSCargoAwardRedemptionHandler.receiveCargoAwardRedemptionApron("fly", 700L);
        notes = notes + ("," + receiveCargoAwardRedemptionApronRes);
        boolean reactCargoAwardRedemptionLoadAcceptsRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionLoadAccepts("release", units * 8L + 25L, units * 5L + 36L);
        if (reactCargoAwardRedemptionLoadAcceptsRes) score += 3L;
        double yieldPerMileCargoAwardRedemptionStandRes = VTSCargoAwardRedemptionCalc.yieldPerMileCargoAwardRedemptionStand((double) units * 3.07 + 14.9, (double) units * 3.18 + 4.9);
        score += (long) yieldPerMileCargoAwardRedemptionStandRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionCalc.delayCompensationCargoAwardRedemptionTail((double) units * 0.92 + 30.0, (double) units * 3.65 + 16.3, (double) units * 0.73 + 7.1, (double) units * 3.65 + 4.5, (double) units * 3.55 + 28.9);
        score += (long) delayCompensationCargoAwardRedemptionTailRes;
        double ancillaryShareCargoAwardRedemptionWeatherRes = VTSCargoAwardRedemptionCalc.ancillaryShareCargoAwardRedemptionWeather((double) units * 0.89 + 25.8, (double) units * 3.05 + 13.1);
        score += (long) ancillaryShareCargoAwardRedemptionWeatherRes;
        long steppedPenaltyCargoAwardRedemptionRes = VTSCargoAwardRedemption.steppedPenaltyCargoAwardRedemption(1233L, 2482L);
        score += steppedPenaltyCargoAwardRedemptionRes;
        long spreadOfCargoAwardRedemptionFuelRes = VTSCargoAwardRedemptionJob.spreadOfCargoAwardRedemptionFuel(new ArrayList<>(List.of(units * 7L + 18L, units * 9L + 13L, units * 4L + 27L)));
        score += spreadOfCargoAwardRedemptionFuelRes;
        String summaryCargoAwardRedemptionCargoRes = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionCargo((units % 2L) == 0L, units * 4L + 40L);
        notes = notes + ("/" + summaryCargoAwardRedemptionCargoRes);
        String rateCargoAwardRedemptionTowRes = VTSCargoAwardRedemptionPolicy.rateCargoAwardRedemptionTow(496L, 1560L, 1834L);
        notes = notes + ("/" + rateCargoAwardRedemptionTowRes);
        String reactCargoAwardRedemptionSlotRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionSlot("release", units * 4L + 6L);
        notes = notes + (";" + reactCargoAwardRedemptionSlotRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoAwardRedemptionRes = VTSCargoAwardRedemption.trimmedAverageCargoAwardRedemption(new ArrayList<>(List.of(53L, 30L, 84L)), new ArrayList<>(List.of(65L, 8L, 44L, 7L)));
        score += trimmedAverageCargoAwardRedemptionRes;
        List<Long> tallyBandsCargoAwardRedemptionPalletRes = VTSCargoAwardRedemptionJob.tallyBandsCargoAwardRedemptionPallet(new ArrayList<>(List.of(units * 8L + 19L, units * 4L + 18L, units * 8L + 31L)));
        score += tallyBandsCargoAwardRedemptionPalletRes.size();
        boolean canProcessCargoAwardRedemptionRes = VTSCargoAwardRedemption.canProcessCargoAwardRedemption(units * 6L + 7L, units * 5L + 27L, units * 1L + 15L);
        if (canProcessCargoAwardRedemptionRes) score += 2L;
        String stampCargoAwardRedemptionDispatchRes = VTSCargoAwardRedemptionAuditHook.stampCargoAwardRedemptionDispatch(caseId + "-c", caseId + "-a", units * 5L + 22L, units * 9L + 36L);
        notes = notes + (";" + stampCargoAwardRedemptionDispatchRes);
        long escalateCargoAwardRedemptionRes = VTSCargoAwardRedemption.escalateCargoAwardRedemption(units * 4L + 39L, units * 8L + 40L);
        score += escalateCargoAwardRedemptionRes;
        double bagExcessFeeCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionCalc.bagExcessFeeCargoAwardRedemptionBag((double) units * 3.95 + 13.7, (double) units * 3.6 + 15.7, (double) units * 1.93 + 26.5, (double) units * 3.94 + 29.9);
        score += (long) bagExcessFeeCargoAwardRedemptionBagRes;
        String reactCargoAwardRedemptionSlottingStrictRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionSlottingStrict("uplift", 2874L, 12L);
        notes = notes + (";" + reactCargoAwardRedemptionSlottingStrictRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionTail(new ArrayList<>(List.of(units * 4L + 17L, units * 4L + 40L, units * 2L + 34L, units * 4L + 22L)));
        score += collapseRepeatsCargoAwardRedemptionTailRes;
        String handleCargoAwardRedemptionGateRes = VTSCargoAwardRedemptionHandler.handleCargoAwardRedemptionGate("unknown", units * 9L + 40L);
        notes = notes + (";" + handleCargoAwardRedemptionGateRes);
        String stampCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionAuditHook.stampCargoAwardRedemptionBag(caseId + "-b", caseId + "-c", units * 1L + 17L, units * 2L + 23L);
        notes = notes + ("," + stampCargoAwardRedemptionBagRes);
        long nextOpenDayCargoAwardRedemptionStandRes = VTSCargoAwardRedemptionSchedule.nextOpenDayCargoAwardRedemptionStand(1907L, new ArrayList<>(List.of(55L, 18L, 18L)));
        score += nextOpenDayCargoAwardRedemptionStandRes;
        long collapseRepeatsCargoAwardRedemptionSlotRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionSlot(new ArrayList<>(List.of(units * 2L + 32L, units * 6L + 28L, units * 4L + 13L)));
        score += collapseRepeatsCargoAwardRedemptionSlotRes;
        String viewCargoAwardRedemptionBeltRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionBelt(units * 9L + 4L, (units % 2L) == 1L);
        notes = notes + ("|" + viewCargoAwardRedemptionBeltRes);
        List<Long> tallyBandsCargoAwardRedemptionPalletTurnRes = VTSCargoAwardRedemptionJob.tallyBandsCargoAwardRedemptionPalletTurn(new ArrayList<>(List.of(units * 5L + 32L, units * 7L + 32L, units * 6L + 22L, units * 3L + 33L, units * 6L + 38L)));
        score += tallyBandsCargoAwardRedemptionPalletTurnRes.size();
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoAwardRedemptionBoardingRes = VTSCargoAwardRedemptionAdapter.encodeCargoAwardRedemptionBoarding(2189L);
        notes = notes + (";" + encodeCargoAwardRedemptionBoardingRes);
        String handleCargoAwardRedemptionPaxRes = VTSCargoAwardRedemptionHandler.handleCargoAwardRedemptionPax("dispatch", 2699L);
        notes = notes + ("/" + handleCargoAwardRedemptionPaxRes);
        String auditCargoAwardRedemptionStandRes = VTSCargoAwardRedemptionAuditHook.auditCargoAwardRedemptionStand(caseId + "-d", caseId + "-a", units * 1L + 11L, units * 9L + 27L);
        notes = notes + ("," + auditCargoAwardRedemptionStandRes);
        String encodeCargoAwardRedemptionRerouteRes = VTSCargoAwardRedemptionAdapter.encodeCargoAwardRedemptionReroute(975L);
        notes = notes + ("," + encodeCargoAwardRedemptionRerouteRes);
        boolean isDueCargoAwardRedemptionBoardingRes = VTSCargoAwardRedemptionSchedule.isDueCargoAwardRedemptionBoarding(651L, 636L, 2293L);
        if (isDueCargoAwardRedemptionBoardingRes) score += 3L;
        boolean screenCargoAwardRedemptionPalletOkRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionPalletOk(331L, 1886L);
        if (screenCargoAwardRedemptionPalletOkRes) score += 2L;
        String negotiateCargoAwardRedemptionStandRes = VTSCargoAwardRedemptionAdapter.negotiateCargoAwardRedemptionStand(2255L, "PALLET");
        notes = notes + ("|" + negotiateCargoAwardRedemptionStandRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoAwardRedemptionSectorRes = VTSCargoAwardRedemptionSchedule.missedRunsCargoAwardRedemptionSector(1422L, 2397L);
        score += missedRunsCargoAwardRedemptionSectorRes;
        double loadFactorPctCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionCalc.loadFactorPctCargoAwardRedemptionTail((double) units * 1.44 + 21.2, (double) units * 1.57 + 3.4);
        score += (long) loadFactorPctCargoAwardRedemptionTailRes;
        long vetCargoAwardRedemptionMileageMaskRes = VTSCargoAwardRedemptionValidator.vetCargoAwardRedemptionMileageMask(units * 3L + 26L, units * 2L + 12L);
        score += vetCargoAwardRedemptionMileageMaskRes;
        String routeCargoAwardRedemptionTowTreeRes = VTSCargoAwardRedemptionPolicy.routeCargoAwardRedemptionTowTree(units * 4L + 33L, units * 2L + 29L, units * 7L + 26L);
        notes = notes + ("," + routeCargoAwardRedemptionTowTreeRes);
        double tripFuelKgCargoAwardRedemptionMileageRes = VTSCargoAwardRedemptionCalc.tripFuelKgCargoAwardRedemptionMileage((double) units * 0.68 + 17.1, (double) units * 1.11 + 28.9, (double) units * 2.29 + 5.0, (double) units * 1.11 + 16.2);
        score += (long) tripFuelKgCargoAwardRedemptionMileageRes;
        String summaryCargoAwardRedemptionPushbackRes = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionPushback(units * 7L + 37L, (units % 2L) == 1L);
        notes = notes + ("|" + summaryCargoAwardRedemptionPushbackRes);
        long decodeCargoAwardRedemptionPaxRes = VTSCargoAwardRedemptionAdapter.decodeCargoAwardRedemptionPax("CREW");
        score += decodeCargoAwardRedemptionPaxRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoAwardRedemptionRes = VTSCargoAwardRedemption.trailCargoAwardRedemption("desk", "desk", 2660L, 1352L);
        notes = notes + ("/" + trailCargoAwardRedemptionRes);
        boolean enforceCargoAwardRedemptionLimitRes = VTSCargoAwardRedemption.enforceCargoAwardRedemptionLimit(112.0, 55.4, 37.2);
        if (enforceCargoAwardRedemptionLimitRes) score += 6L;
        double reserveFuelKgCargoAwardRedemptionBagRes = VTSCargoAwardRedemptionCalc.reserveFuelKgCargoAwardRedemptionBag((double) units * 3.85 + 11.5, (double) units * 1.58 + 26.7, (double) units * 1.02 + 6.0);
        score += (long) reserveFuelKgCargoAwardRedemptionBagRes;
        String wrapCargoAwardRedemptionSlotRes = VTSCargoAwardRedemptionAdapter.wrapCargoAwardRedemptionSlot("MEAL", units * 8L + 14L);
        notes = notes + (";" + wrapCargoAwardRedemptionSlotRes);
        String viewCargoAwardRedemptionUpliftRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionUplift((units % 2L) == 1L, units * 2L + 1L);
        notes = notes + ("/" + viewCargoAwardRedemptionUpliftRes);
        String viewCargoAwardRedemptionLoungeRes = VTSCargoAwardRedemptionMapper.viewCargoAwardRedemptionLounge(units * 7L + 27L, (units % 2L) == 1L);
        notes = notes + (";" + viewCargoAwardRedemptionLoungeRes);
        long nextOpenDayCargoAwardRedemptionTowRes = VTSCargoAwardRedemptionSchedule.nextOpenDayCargoAwardRedemptionTow(2159L, new ArrayList<>(List.of(74L, 59L, 83L, 64L, 5L)));
        score += nextOpenDayCargoAwardRedemptionTowRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCargoAwardRedemptionReferenceRes = VTSCargoAwardRedemption.luhnCargoAwardRedemptionReference(842L);
        score += luhnCargoAwardRedemptionReferenceRes;
        long averageCargoAwardRedemptionWeightedRes = VTSCargoAwardRedemption.averageCargoAwardRedemptionWeighted(new ArrayList<>(List.of(78L, 46L, 53L, 65L)), new ArrayList<>(List.of(41L, 2L, 10L, 18L)));
        score += averageCargoAwardRedemptionWeightedRes;
        long reactCargoAwardRedemptionDispatchWeightRes = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionDispatchWeight("pallet", 2499L, 1898L);
        score += reactCargoAwardRedemptionDispatchWeightRes;
        String summaryCargoAwardRedemptionRadarRes = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionRadar((units % 2L) == 1L, units * 4L + 4L);
        notes = notes + ("," + summaryCargoAwardRedemptionRadarRes);
        long pointsLoadingCargoAwardRedemptionRes = VTSCargoAwardRedemption.pointsLoadingCargoAwardRedemption(units * 3L + 40L, units * 4L + 2L);
        score += pointsLoadingCargoAwardRedemptionRes;
        double tripFuelKgCargoAwardRedemptionPalletRes = VTSCargoAwardRedemptionCalc.tripFuelKgCargoAwardRedemptionPallet((double) units * 1.29 + 4.0, (double) units * 2.14 + 19.0, (double) units * 3.68 + 24.4, (double) units * 0.6 + 8.1);
        score += (long) tripFuelKgCargoAwardRedemptionPalletRes;
        String summaryCargoAwardRedemptionGateRes = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionGate((units % 2L) == 0L, units * 4L + 4L);
        notes = notes + ("|" + summaryCargoAwardRedemptionGateRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoAwardRedemptionLoadRes = VTSCargoAwardRedemptionSchedule.missedRunsCargoAwardRedemptionLoad(units * 7L + 5L, units * 8L + 13L);
        score += missedRunsCargoAwardRedemptionLoadRes;
        long cappedAverageCargoAwardRedemptionRes = VTSCargoAwardRedemption.cappedAverageCargoAwardRedemption(new ArrayList<>(List.of(2L, 74L, 51L, 12L, 67L)), new ArrayList<>(List.of(13L, 86L, 17L, 39L)));
        score += cappedAverageCargoAwardRedemptionRes;
        long nextOpenDayCargoAwardRedemptionDispatchRes = VTSCargoAwardRedemptionSchedule.nextOpenDayCargoAwardRedemptionDispatch(units * 4L + 26L, new ArrayList<>(List.of(units * 9L + 21L, units * 6L + 35L, units * 2L + 7L, units * 7L + 20L, units * 5L + 18L)));
        score += nextOpenDayCargoAwardRedemptionDispatchRes;
        String gradeCargoAwardRedemptionUpgradeScoreRes = VTSCargoAwardRedemptionPolicy.gradeCargoAwardRedemptionUpgradeScore(units * 3L + 11L, units * 7L + 23L, units * 1L + 2L);
        notes = notes + ("|" + gradeCargoAwardRedemptionUpgradeScoreRes);
        String auditCargoAwardRedemptionManifestRes = VTSCargoAwardRedemptionAuditHook.auditCargoAwardRedemptionManifest("agent", "batch", 960L, 2998L);
        notes = notes + (";" + auditCargoAwardRedemptionManifestRes);
        long excessCargoAwardRedemptionApronRes = VTSCargoAwardRedemptionJob.excessCargoAwardRedemptionApron(new ArrayList<>(List.of(32L, 12L, 17L)), 2290L);
        score += excessCargoAwardRedemptionApronRes;
        long stepsPassedCargoAwardRedemptionRes = VTSCargoAwardRedemption.stepsPassedCargoAwardRedemption(units * 5L + 36L, new ArrayList<>(List.of(units * 6L + 12L, units * 8L + 36L, units * 2L + 27L, units * 9L + 9L, units * 1L + 19L)));
        score += stepsPassedCargoAwardRedemptionRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoAwardRedemptionLoungeRes = VTSCargoAwardRedemptionJob.collapseRepeatsCargoAwardRedemptionLounge(new ArrayList<>(List.of(units * 3L + 14L, units * 1L + 6L, units * 3L + 7L, units * 3L + 39L)));
        score += collapseRepeatsCargoAwardRedemptionLoungeRes;
        long netDifferenceCargoAwardRedemptionRes = VTSCargoAwardRedemption.netDifferenceCargoAwardRedemption(new ArrayList<>(List.of(units * 8L + 36L, units * 7L + 33L, units * 1L + 23L, units * 9L + 8L)), new ArrayList<>(List.of(units * 4L + 33L, units * 6L + 19L, units * 6L + 19L, units * 8L + 12L, units * 4L + 2L)), units * 7L + 35L);
        score += netDifferenceCargoAwardRedemptionRes;
        boolean checkWindowCargoAwardRedemptionRes = VTSCargoAwardRedemption.checkWindowCargoAwardRedemption(392L, 2846L, 2943L);
        if (checkWindowCargoAwardRedemptionRes) score += 4L;
        long scoreCargoAwardRedemptionRes = VTSCargoAwardRedemption.scoreCargoAwardRedemption(units * 1L + 21L, units * 1L + 37L, units * 4L + 10L, (units % 2L) == 0L);
        score += scoreCargoAwardRedemptionRes;
        long envelopeSumCargoAwardRedemptionDispatchRes = VTSCargoAwardRedemptionAdapter.envelopeSumCargoAwardRedemptionDispatch(new ArrayList<>(List.of(units * 4L + 12L, units * 3L + 23L, units * 1L + 28L)));
        score += envelopeSumCargoAwardRedemptionDispatchRes;
        String stampCargoAwardRedemptionGalleyRes = VTSCargoAwardRedemptionAuditHook.stampCargoAwardRedemptionGalley(caseId + "-b", caseId + "-c", units * 4L + 40L, units * 4L + 15L);
        notes = notes + ("/" + stampCargoAwardRedemptionGalleyRes);
        String validateCargoAwardRedemptionGateVerdictRes = VTSCargoAwardRedemptionValidator.validateCargoAwardRedemptionGateVerdict(2086L, 1785L);
        notes = notes + (";" + validateCargoAwardRedemptionGateVerdictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCargoAwardRedemptionTailRes = VTSCargoAwardRedemptionCalc.ancillaryShareCargoAwardRedemptionTail((double) units * 3.55 + 21.3, (double) units * 2.28 + 27.6);
        score += (long) ancillaryShareCargoAwardRedemptionTailRes;
        String validateCargoAwardRedemptionLoungeVerdictRes = VTSCargoAwardRedemptionValidator.validateCargoAwardRedemptionLoungeVerdict(units * 5L + 29L, units * 2L + 15L);
        notes = notes + ("/" + validateCargoAwardRedemptionLoungeVerdictRes);
        String screenCargoAwardRedemptionTailNotesRes = VTSCargoAwardRedemptionValidator.screenCargoAwardRedemptionTailNotes(2153L, 2993L);
        notes = notes + (";" + screenCargoAwardRedemptionTailNotesRes);
        String checkCargoAwardRedemptionRampNotesRes = VTSCargoAwardRedemptionValidator.checkCargoAwardRedemptionRampNotes(units * 5L + 34L, units * 5L + 37L);
        notes = notes + ("/" + checkCargoAwardRedemptionRampNotesRes);
        long checkCargoAwardRedemptionSlotMaskRes = VTSCargoAwardRedemptionValidator.checkCargoAwardRedemptionSlotMask(units * 5L + 15L, units * 6L + 40L);
        score += checkCargoAwardRedemptionSlotMaskRes;
        String stampCargoAwardRedemptionLoungeRes = VTSCargoAwardRedemptionAuditHook.stampCargoAwardRedemptionLounge(caseId + "-a", caseId + "-b", units * 3L + 10L, units * 7L + 20L);
        notes = notes + ("|" + stampCargoAwardRedemptionLoungeRes);
        long windowCargoAwardRedemptionMeanRes = VTSCargoAwardRedemption.windowCargoAwardRedemptionMean(new ArrayList<>(List.of(66L, 88L, 7L)), 1129L);
        score += windowCargoAwardRedemptionMeanRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoAwardRedemption review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoAwardRedemptionMealScoreRes = VTSCargoAwardRedemptionPolicy.routeCargoAwardRedemptionMealScore(units * 8L + 24L, units * 4L + 33L, units * 2L + 30L);
        notes = notes + ("/" + routeCargoAwardRedemptionMealScoreRes);
        long longestStreakCargoAwardRedemptionPalletRes = VTSCargoAwardRedemptionJob.longestStreakCargoAwardRedemptionPallet(new ArrayList<>(List.of(10L, 76L, 32L, 85L)), 351L);
        score += longestStreakCargoAwardRedemptionPalletRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoAwardRedemption(String caseId, long units) {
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
