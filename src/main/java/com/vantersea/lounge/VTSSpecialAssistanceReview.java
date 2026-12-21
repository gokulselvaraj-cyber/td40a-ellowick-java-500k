package com.vantersea.lounge;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one SpecialAssistance: runs every rule and layer of the entity in steps. */
public final class VTSSpecialAssistanceReview {
    private VTSSpecialAssistanceReview() {}

    // SpecialAssistance review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctSpecialAssistanceTaxiRes = VTSSpecialAssistanceCalc.loadFactorPctSpecialAssistanceTaxi((double) units * 3.61 + 9.0, (double) units * 3.81 + 10.3);
        score += (long) loadFactorPctSpecialAssistanceTaxiRes;
        String judgeSpecialAssistanceCargoTreeRes = VTSSpecialAssistancePolicy.judgeSpecialAssistanceCargoTree(units * 1L + 38L, units * 1L + 12L, units * 6L + 18L);
        notes = notes + ("," + judgeSpecialAssistanceCargoTreeRes);
        String calendarSpecialAssistanceRes = VTSSpecialAssistance.calendarSpecialAssistance(708L, 5L);
        notes = notes + ("/" + calendarSpecialAssistanceRes);
        List<Long> apportionSpecialAssistanceLinesRes = VTSSpecialAssistance.apportionSpecialAssistanceLines(1260L, new ArrayList<>(List.of(20L, 59L, 58L)));
        score += apportionSpecialAssistanceLinesRes.size();
        boolean receiveSpecialAssistanceMileageAcceptsRes = VTSSpecialAssistanceHandler.receiveSpecialAssistanceMileageAccepts("meal", units * 4L + 37L, units * 4L + 17L);
        if (receiveSpecialAssistanceMileageAcceptsRes) score += 9L;
        long decodeSpecialAssistanceFareRes = VTSSpecialAssistanceAdapter.decodeSpecialAssistanceFare("REROUTE");
        score += decodeSpecialAssistanceFareRes;
        double turnBufferMinSpecialAssistanceDispatchUpgradeRes = VTSSpecialAssistanceCalc.turnBufferMinSpecialAssistanceDispatchUpgrade((double) units * 3.89 + 26.2, (double) units * 2.24 + 18.2, (double) units * 2.5 + 4.2, (double) units * 1.19 + 9.2);
        score += (long) turnBufferMinSpecialAssistanceDispatchUpgradeRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForSpecialAssistanceRes = VTSSpecialAssistance.slotForSpecialAssistance(units * 8L + 20L, units * 4L + 4L);
        notes = notes + ("/" + slotForSpecialAssistanceRes);
        long approvalForSpecialAssistanceRes = VTSSpecialAssistance.approvalForSpecialAssistance(units * 9L + 34L, units * 7L + 24L);
        score += approvalForSpecialAssistanceRes;
        String decideSpecialAssistancePalletTreeRes = VTSSpecialAssistancePolicy.decideSpecialAssistancePalletTree(31L, 385L, 2552L);
        notes = notes + ("," + decideSpecialAssistancePalletTreeRes);
        long smoothSpecialAssistanceDemandRes = VTSSpecialAssistance.smoothSpecialAssistanceDemand(new ArrayList<>(List.of(7L, 18L, 31L, 47L)));
        score += smoothSpecialAssistanceDemandRes;
        String validateSpecialAssistanceRerouteNotesRes = VTSSpecialAssistanceValidator.validateSpecialAssistanceRerouteNotes(2680L, 1682L);
        notes = notes + ("|" + validateSpecialAssistanceRerouteNotesRes);
        long longestStreakSpecialAssistanceFareRes = VTSSpecialAssistanceJob.longestStreakSpecialAssistanceFare(new ArrayList<>(List.of(units * 9L + 30L, units * 8L + 33L, units * 9L + 3L, units * 4L + 16L, units * 4L + 33L)), units * 2L + 26L);
        score += longestStreakSpecialAssistanceFareRes;
        long receiveSpecialAssistanceMealWeightRes = VTSSpecialAssistanceHandler.receiveSpecialAssistanceMealWeight("fare", units * 8L + 35L, units * 3L + 14L);
        score += receiveSpecialAssistanceMealWeightRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateSpecialAssistanceRes = VTSSpecialAssistance.settledStateSpecialAssistance(new ArrayList<>(List.of(units * 5L + 16L, units * 9L + 10L, units * 7L + 28L, units * 9L + 3L, units * 1L + 23L)));
        notes = notes + ("|" + settledStateSpecialAssistanceRes);
        String checkpointSpecialAssistanceHoldRes = VTSSpecialAssistanceAuditHook.checkpointSpecialAssistanceHold("ops", 1939L);
        notes = notes + ("/" + checkpointSpecialAssistanceHoldRes);
        String judgeSpecialAssistanceLoadLadderRes = VTSSpecialAssistancePolicy.judgeSpecialAssistanceLoadLadder(units * 6L + 35L, units * 5L + 15L);
        notes = notes + ("|" + judgeSpecialAssistanceLoadLadderRes);
        String negotiateSpecialAssistanceDeiceRes = VTSSpecialAssistanceAdapter.negotiateSpecialAssistanceDeice(2383L, "BAG");
        notes = notes + (";" + negotiateSpecialAssistanceDeiceRes);
        boolean screenSpecialAssistanceHoldOkUpliftRes = VTSSpecialAssistanceValidator.screenSpecialAssistanceHoldOkUplift(units * 3L + 28L, units * 5L + 18L);
        if (screenSpecialAssistanceHoldOkUpliftRes) score += 7L;
        long paritySpecialAssistanceRes = VTSSpecialAssistance.paritySpecialAssistance(units * 1L + 25L);
        score += paritySpecialAssistanceRes;
        String stampSpecialAssistanceLoadRes = VTSSpecialAssistanceAuditHook.stampSpecialAssistanceLoad("batch", "agent", 1169L, 1008L);
        notes = notes + ("/" + stampSpecialAssistanceLoadRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactSpecialAssistanceApronAmountRes = VTSSpecialAssistanceHandler.reactSpecialAssistanceApronAmount("drop", units * 9L + 31L, units * 7L + 1L);
        score += reactSpecialAssistanceApronAmountRes;
        double ancillaryShareSpecialAssistanceTaxiRes = VTSSpecialAssistanceCalc.ancillaryShareSpecialAssistanceTaxi((double) units * 1.29 + 1.8, (double) units * 1.67 + 13.0);
        score += (long) ancillaryShareSpecialAssistanceTaxiRes;
        String rateSpecialAssistanceDispatchMemberRes = VTSSpecialAssistancePolicy.rateSpecialAssistanceDispatchMember(units * 7L + 31L, units * 2L + 1L, (units % 2L) == 0L);
        notes = notes + ("/" + rateSpecialAssistanceDispatchMemberRes);
        long spreadOfSpecialAssistanceUpgradeRes = VTSSpecialAssistanceJob.spreadOfSpecialAssistanceUpgrade(new ArrayList<>(List.of(units * 8L + 33L, units * 4L + 15L, units * 3L + 1L, units * 7L + 7L)));
        score += spreadOfSpecialAssistanceUpgradeRes;
        long longestStreakSpecialAssistanceHoldRes = VTSSpecialAssistanceJob.longestStreakSpecialAssistanceHold(new ArrayList<>(List.of(77L, 71L, 64L)), 2685L);
        score += longestStreakSpecialAssistanceHoldRes;
        boolean screenSpecialAssistanceHoldOkRes = VTSSpecialAssistanceValidator.screenSpecialAssistanceHoldOk(1668L, 694L);
        if (screenSpecialAssistanceHoldOkRes) score += 3L;
        String windowNowSpecialAssistanceGateRes = VTSSpecialAssistanceSchedule.windowNowSpecialAssistanceGate(1227L, 979L);
        notes = notes + ("," + windowNowSpecialAssistanceGateRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursSpecialAssistanceLoadRes = VTSSpecialAssistanceCalc.crewDutyHoursSpecialAssistanceLoad((double) units * 2.48 + 14.5, (double) units * 1.09 + 18.7, (double) units * 0.64 + 23.0);
        score += (long) crewDutyHoursSpecialAssistanceLoadRes;
        long overflowCostSpecialAssistanceRes = VTSSpecialAssistance.overflowCostSpecialAssistance(units * 4L + 30L, units * 3L + 27L);
        score += overflowCostSpecialAssistanceRes;
        boolean inspectSpecialAssistanceGalleyOkRes = VTSSpecialAssistanceValidator.inspectSpecialAssistanceGalleyOk(units * 3L + 30L, units * 5L + 28L);
        if (inspectSpecialAssistanceGalleyOkRes) score += 5L;
        String encodeSpecialAssistanceDispatchRes = VTSSpecialAssistanceAdapter.encodeSpecialAssistanceDispatch(493L);
        notes = notes + ("," + encodeSpecialAssistanceDispatchRes);
        long cappedAverageSpecialAssistanceRes = VTSSpecialAssistance.cappedAverageSpecialAssistance(new ArrayList<>(List.of(44L, 34L, 43L)), new ArrayList<>(List.of(75L, 55L, 51L, 28L)));
        score += cappedAverageSpecialAssistanceRes;
        long decodeSpecialAssistanceCabinRes = VTSSpecialAssistanceAdapter.decodeSpecialAssistanceCabin("UPLIFT");
        score += decodeSpecialAssistanceCabinRes;
        long missedRunsSpecialAssistanceUpgradeRes = VTSSpecialAssistanceSchedule.missedRunsSpecialAssistanceUpgrade(197L, 1086L);
        score += missedRunsSpecialAssistanceUpgradeRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountSpecialAssistanceBagRes = VTSSpecialAssistanceJob.batchCountSpecialAssistanceBag(new ArrayList<>(List.of(4L, 55L, 83L)), 1112L);
        score += batchCountSpecialAssistanceBagRes;
        long nextOpenDaySpecialAssistanceHoldRes = VTSSpecialAssistanceSchedule.nextOpenDaySpecialAssistanceHold(2505L, new ArrayList<>(List.of(73L, 5L, 7L, 1L, 33L)));
        score += nextOpenDaySpecialAssistanceHoldRes;
        long reconcileSpecialAssistanceRes = VTSSpecialAssistance.reconcileSpecialAssistance(new ArrayList<>(List.of(units * 8L + 15L, units * 8L + 25L, units * 2L + 32L, units * 1L + 12L)), new ArrayList<>(List.of(units * 2L + 25L, units * 1L + 12L, units * 8L + 33L)), units * 1L + 12L);
        score += reconcileSpecialAssistanceRes;
        String handleSpecialAssistanceCargoRes = VTSSpecialAssistanceHandler.handleSpecialAssistanceCargo("escort", 1497L);
        notes = notes + ("," + handleSpecialAssistanceCargoRes);
        long splitSpecialAssistanceChargeRes = VTSSpecialAssistance.splitSpecialAssistanceCharge(units * 5L + 29L, units * 1L + 29L, units * 8L + 16L);
        score += splitSpecialAssistanceChargeRes;
        String summarySpecialAssistanceCargoRes = VTSSpecialAssistanceMapper.summarySpecialAssistanceCargo(units * 6L + 29L, "A1", (units % 2L) == 1L);
        notes = notes + ("|" + summarySpecialAssistanceCargoRes);
        String absorbSpecialAssistanceBeltStrictRes = VTSSpecialAssistanceHandler.absorbSpecialAssistanceBeltStrict("drop", 2155L, 12L);
        notes = notes + ("," + absorbSpecialAssistanceBeltStrictRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumSpecialAssistanceStandRes = VTSSpecialAssistanceAdapter.envelopeSumSpecialAssistanceStand(new ArrayList<>(List.of(units * 5L + 33L, units * 9L + 31L, units * 9L + 15L, units * 1L + 40L, units * 3L + 40L)));
        score += envelopeSumSpecialAssistanceStandRes;
        boolean checkWindowSpecialAssistanceRes = VTSSpecialAssistance.checkWindowSpecialAssistance(1122L, 891L, 1306L);
        if (checkWindowSpecialAssistanceRes) score += 7L;
        double tripFuelKgSpecialAssistanceFareRes = VTSSpecialAssistanceCalc.tripFuelKgSpecialAssistanceFare((double) units * 2.1 + 24.2, (double) units * 0.57 + 18.4, (double) units * 2.73 + 10.8, (double) units * 2.28 + 27.2);
        score += (long) tripFuelKgSpecialAssistanceFareRes;
        long runningBalanceSpecialAssistancePaxRes = VTSSpecialAssistanceJob.runningBalanceSpecialAssistancePax(new ArrayList<>(List.of(69L, 89L, 9L, 27L)), 2926L);
        score += runningBalanceSpecialAssistancePaxRes;
        boolean handleSpecialAssistanceBagAcceptsRes = VTSSpecialAssistanceHandler.handleSpecialAssistanceBagAccepts("dispatch", 2642L, 637L);
        if (handleSpecialAssistanceBagAcceptsRes) score += 9L;
        String checkSpecialAssistanceFuelVerdictRes = VTSSpecialAssistanceValidator.checkSpecialAssistanceFuelVerdict(units * 8L + 19L, units * 6L + 32L);
        notes = notes + (";" + checkSpecialAssistanceFuelVerdictRes);
        String routeSpecialAssistanceCargoMemberRes = VTSSpecialAssistancePolicy.routeSpecialAssistanceCargoMember(units * 5L + 28L, units * 1L + 24L, (units % 2L) == 0L);
        notes = notes + ("," + routeSpecialAssistanceCargoMemberRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgSpecialAssistanceBoardingRes = VTSSpecialAssistanceCalc.reserveFuelKgSpecialAssistanceBoarding((double) units * 2.37 + 9.0, (double) units * 2.98 + 12.5, (double) units * 2.32 + 20.5);
        score += (long) reserveFuelKgSpecialAssistanceBoardingRes;
        double ancillaryShareSpecialAssistanceCabinRes = VTSSpecialAssistanceCalc.ancillaryShareSpecialAssistanceCabin((double) units * 3.79 + 21.9, (double) units * 1.27 + 6.9);
        score += (long) ancillaryShareSpecialAssistanceCabinRes;
        String exportSpecialAssistanceMileageRes = VTSSpecialAssistanceMapper.exportSpecialAssistanceMileage((units % 2L) == 0L, "");
        notes = notes + ("," + exportSpecialAssistanceMileageRes);
        boolean receiveSpecialAssistanceStandAcceptsRes = VTSSpecialAssistanceHandler.receiveSpecialAssistanceStandAccepts("unknown", units * 1L + 39L, units * 3L + 21L);
        if (receiveSpecialAssistanceStandAcceptsRes) score += 4L;
        long collapseRepeatsSpecialAssistanceApronRes = VTSSpecialAssistanceJob.collapseRepeatsSpecialAssistanceApron(new ArrayList<>(List.of(units * 5L + 38L, units * 6L + 3L, units * 4L + 20L)));
        score += collapseRepeatsSpecialAssistanceApronRes;
        long checkSpecialAssistancePushbackMaskRes = VTSSpecialAssistanceValidator.checkSpecialAssistancePushbackMask(units * 1L + 40L, units * 1L + 36L);
        score += checkSpecialAssistancePushbackMaskRes;
        long compoundSpecialAssistancePenaltyRes = VTSSpecialAssistance.compoundSpecialAssistancePenalty(2444L, 2842L);
        score += compoundSpecialAssistancePenaltyRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingSpecialAssistanceRes = VTSSpecialAssistance.pointsLoadingSpecialAssistance(units * 1L + 10L, units * 1L + 6L);
        score += pointsLoadingSpecialAssistanceRes;
        String inspectSpecialAssistanceRampNotesRes = VTSSpecialAssistanceValidator.inspectSpecialAssistanceRampNotes(units * 2L + 21L, units * 2L + 27L);
        notes = notes + ("|" + inspectSpecialAssistanceRampNotesRes);
        long envelopeSumSpecialAssistanceDispatchRes = VTSSpecialAssistanceAdapter.envelopeSumSpecialAssistanceDispatch(new ArrayList<>(List.of(units * 8L + 33L, units * 8L + 30L, units * 5L + 26L, units * 2L + 7L, units * 8L + 39L)));
        score += envelopeSumSpecialAssistanceDispatchRes;
        boolean inspectSpecialAssistanceTaxiOkRes = VTSSpecialAssistanceValidator.inspectSpecialAssistanceTaxiOk(501L, 279L);
        if (inspectSpecialAssistanceTaxiOkRes) score += 7L;
        String classifySpecialAssistanceFareMemberRes = VTSSpecialAssistancePolicy.classifySpecialAssistanceFareMember(1933L, 1406L, true);
        notes = notes + ("/" + classifySpecialAssistanceFareMemberRes);
        String summarySpecialAssistanceRampRes = VTSSpecialAssistanceMapper.summarySpecialAssistanceRamp((units % 2L) == 1L, "", units * 4L + 16L);
        notes = notes + ("/" + summarySpecialAssistanceRampRes);
        boolean flagRepeatSpecialAssistanceRes = VTSSpecialAssistance.flagRepeatSpecialAssistance(new ArrayList<>(List.of(77L, 74L, 62L, 64L, 30L)), 1402L, 2409L);
        if (flagRepeatSpecialAssistanceRes) score += 3L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountSpecialAssistanceFareRes = VTSSpecialAssistanceJob.batchCountSpecialAssistanceFare(new ArrayList<>(List.of(7L, 83L, 65L, 41L)), 1322L);
        score += batchCountSpecialAssistanceFareRes;
        String checkSpecialAssistanceKioskNotesRes = VTSSpecialAssistanceValidator.checkSpecialAssistanceKioskNotes(units * 4L + 32L, units * 8L + 16L);
        notes = notes + ("/" + checkSpecialAssistanceKioskNotesRes);
        long netDifferenceSpecialAssistanceRes = VTSSpecialAssistance.netDifferenceSpecialAssistance(new ArrayList<>(List.of(45L, 24L, 47L, 65L)), new ArrayList<>(List.of(53L, 5L, 50L, 9L)), 1803L);
        score += netDifferenceSpecialAssistanceRes;
        String encodeSpecialAssistanceConnectRes = VTSSpecialAssistanceAdapter.encodeSpecialAssistanceConnect(1261L);
        notes = notes + ("," + encodeSpecialAssistanceConnectRes);
        String trailSpecialAssistanceTaxiRes = VTSSpecialAssistanceAuditHook.trailSpecialAssistanceTaxi("desk", "agent", 12L, 54L);
        notes = notes + ("|" + trailSpecialAssistanceTaxiRes);
        String judgeSpecialAssistanceDispatchRes = VTSSpecialAssistancePolicy.judgeSpecialAssistanceDispatch(201L, 880L, 423L);
        notes = notes + ("/" + judgeSpecialAssistanceDispatchRes);
        double takeoffMassKgSpecialAssistanceUpgradeRes = VTSSpecialAssistanceCalc.takeoffMassKgSpecialAssistanceUpgrade((double) units * 3.2 + 8.4, (double) units * 2.56 + 24.9, (double) units * 2.68 + 22.0, (double) units * 0.56 + 23.1);
        score += (long) takeoffMassKgSpecialAssistanceUpgradeRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifySpecialAssistanceDispatchTreeRes = VTSSpecialAssistancePolicy.classifySpecialAssistanceDispatchTree(2535L, 1063L, 926L);
        notes = notes + ("/" + classifySpecialAssistanceDispatchTreeRes);
        long luhnSpecialAssistanceReferenceRes = VTSSpecialAssistance.luhnSpecialAssistanceReference(341L);
        score += luhnSpecialAssistanceReferenceRes;
        long inspectSpecialAssistanceGateMaskRes = VTSSpecialAssistanceValidator.inspectSpecialAssistanceGateMask(1041L, 1313L);
        score += inspectSpecialAssistanceGateMaskRes;
        String stampSpecialAssistanceRes = VTSSpecialAssistance.stampSpecialAssistance(caseId + "-c", caseId + "-d", units * 8L + 24L, units * 5L + 26L);
        notes = notes + ("," + stampSpecialAssistanceRes);
        long grantSpecialAssistanceWithinRes = VTSSpecialAssistance.grantSpecialAssistanceWithin(1120L, 1732L, 1673L);
        score += grantSpecialAssistanceWithinRes;
        long penaltySpecialAssistanceDelayRes = VTSSpecialAssistance.penaltySpecialAssistanceDelay(units * 1L + 6L, units * 6L + 33L);
        score += penaltySpecialAssistanceDelayRes;
        String windowNowSpecialAssistanceWeatherRes = VTSSpecialAssistanceSchedule.windowNowSpecialAssistanceWeather(114L, 2535L);
        notes = notes + ("/" + windowNowSpecialAssistanceWeatherRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeSpecialAssistanceDeiceRes = VTSSpecialAssistanceAdapter.decodeSpecialAssistanceDeice("LOAD");
        score += decodeSpecialAssistanceDeiceRes;
        String summarySpecialAssistanceRerouteRes = VTSSpecialAssistanceMapper.summarySpecialAssistanceReroute(units * 7L + 38L, "", (units % 2L) == 0L);
        notes = notes + ("/" + summarySpecialAssistanceRerouteRes);
        List<Long> tallyBandsSpecialAssistanceMileageRes = VTSSpecialAssistanceJob.tallyBandsSpecialAssistanceMileage(new ArrayList<>(List.of(units * 2L + 5L, units * 9L + 19L, units * 4L + 17L, units * 8L + 8L, units * 2L + 15L)));
        score += tallyBandsSpecialAssistanceMileageRes.size();
        long interpolateSpecialAssistanceRes = VTSSpecialAssistance.interpolateSpecialAssistance(1829L);
        score += interpolateSpecialAssistanceRes;
        String wrapSpecialAssistanceBlockRes = VTSSpecialAssistanceAdapter.wrapSpecialAssistanceBlock("MEAL", units * 7L + 12L);
        notes = notes + ("|" + wrapSpecialAssistanceBlockRes);
        String stampSpecialAssistanceBoardingRes = VTSSpecialAssistanceAuditHook.stampSpecialAssistanceBoarding("agent", "batch", 1034L, 684L);
        notes = notes + ("," + stampSpecialAssistanceBoardingRes);
        double tripFuelKgSpecialAssistanceHangarRes = VTSSpecialAssistanceCalc.tripFuelKgSpecialAssistanceHangar((double) units * 2.95 + 18.5, (double) units * 3.69 + 3.4, (double) units * 1.58 + 10.7, (double) units * 2.12 + 1.6);
        score += (long) tripFuelKgSpecialAssistanceHangarRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfSpecialAssistanceTaxiRes = VTSSpecialAssistanceJob.spreadOfSpecialAssistanceTaxi(new ArrayList<>(List.of(units * 6L + 34L, units * 6L + 28L, units * 5L + 16L, units * 3L + 9L, units * 6L + 30L)));
        score += spreadOfSpecialAssistanceTaxiRes;
        double bagExcessFeeSpecialAssistanceBlockRes = VTSSpecialAssistanceCalc.bagExcessFeeSpecialAssistanceBlock((double) units * 0.57 + 17.1, (double) units * 1.16 + 27.0, (double) units * 2.07 + 21.7, (double) units * 3.99 + 1.5);
        score += (long) bagExcessFeeSpecialAssistanceBlockRes;
        long collapseRepeatsSpecialAssistanceFareRes = VTSSpecialAssistanceJob.collapseRepeatsSpecialAssistanceFare(new ArrayList<>(List.of(units * 7L + 31L, units * 3L + 20L, units * 5L + 17L)));
        score += collapseRepeatsSpecialAssistanceFareRes;
        String viewSpecialAssistanceCouponRes = VTSSpecialAssistanceMapper.viewSpecialAssistanceCoupon((units % 2L) == 0L, "A1", units * 7L + 35L);
        notes = notes + ("," + viewSpecialAssistanceCouponRes);
        long collapseRepeatsSpecialAssistancePushbackRes = VTSSpecialAssistanceJob.collapseRepeatsSpecialAssistancePushback(new ArrayList<>(List.of(units * 8L + 14L, units * 1L + 9L, units * 8L + 12L, units * 2L + 9L, units * 8L + 22L)));
        score += collapseRepeatsSpecialAssistancePushbackRes;
        String classifySpecialAssistanceTowScoreRes = VTSSpecialAssistancePolicy.classifySpecialAssistanceTowScore(units * 7L + 20L, units * 2L + 31L, units * 8L + 11L);
        notes = notes + ("|" + classifySpecialAssistanceTowScoreRes);
        long nextRunSpecialAssistanceApronRes = VTSSpecialAssistanceSchedule.nextRunSpecialAssistanceApron(457L);
        score += nextRunSpecialAssistanceApronRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakSpecialAssistanceMealRes = VTSSpecialAssistanceJob.longestStreakSpecialAssistanceMeal(new ArrayList<>(List.of(units * 7L + 21L, units * 4L + 21L, units * 1L + 28L, units * 5L + 3L)), units * 9L + 38L);
        score += longestStreakSpecialAssistanceMealRes;
        double tripFuelKgSpecialAssistanceBagRes = VTSSpecialAssistanceCalc.tripFuelKgSpecialAssistanceBag((double) units * 1.5 + 20.6, (double) units * 0.65 + 1.8, (double) units * 3.5 + 23.7, (double) units * 2.67 + 15.9);
        score += (long) tripFuelKgSpecialAssistanceBagRes;
        long missedRunsSpecialAssistanceRampRes = VTSSpecialAssistanceSchedule.missedRunsSpecialAssistanceRamp(units * 7L + 38L, units * 1L + 4L);
        score += missedRunsSpecialAssistanceRampRes;
        boolean isDueSpecialAssistanceTailRes = VTSSpecialAssistanceSchedule.isDueSpecialAssistanceTail(units * 3L + 9L, units * 3L + 21L, units * 6L + 27L);
        if (isDueSpecialAssistanceTailRes) score += 4L;
        List<Long> chunkByLoadSpecialAssistancePaxRes = VTSSpecialAssistanceJob.chunkByLoadSpecialAssistancePax(new ArrayList<>(List.of(units * 8L + 34L, units * 1L + 37L, units * 9L + 14L, units * 3L + 15L, units * 7L + 39L)), units * 2L + 22L);
        score += chunkByLoadSpecialAssistancePaxRes.size();
        List<Long> chunkByLoadSpecialAssistanceManifestRes = VTSSpecialAssistanceJob.chunkByLoadSpecialAssistanceManifest(new ArrayList<>(List.of(11L, 64L, 2L, 8L)), 1974L);
        score += chunkByLoadSpecialAssistanceManifestRes.size();
        long missedRunsSpecialAssistanceHangarRes = VTSSpecialAssistanceSchedule.missedRunsSpecialAssistanceHangar(units * 3L + 9L, units * 2L + 34L);
        score += missedRunsSpecialAssistanceHangarRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomSpecialAssistanceRes = VTSSpecialAssistance.headroomSpecialAssistance(2914L, 2670L);
        score += headroomSpecialAssistanceRes;
        long validateSpecialAssistanceCargoMaskRes = VTSSpecialAssistanceValidator.validateSpecialAssistanceCargoMask(units * 8L + 29L, units * 6L + 39L);
        score += validateSpecialAssistanceCargoMaskRes;
        long escalateSpecialAssistanceRes = VTSSpecialAssistance.escalateSpecialAssistance(units * 2L + 21L, units * 5L + 31L);
        score += escalateSpecialAssistanceRes;
        boolean receiveSpecialAssistanceApronAcceptsRes = VTSSpecialAssistanceHandler.receiveSpecialAssistanceApronAccepts("deice", units * 2L + 18L, units * 1L + 27L);
        if (receiveSpecialAssistanceApronAcceptsRes) score += 1L;
        long freeUnitSpecialAssistanceRes = VTSSpecialAssistance.freeUnitSpecialAssistance(1789L, 114L);
        score += freeUnitSpecialAssistanceRes;
        boolean validateSpecialAssistanceBlockOkRes = VTSSpecialAssistanceValidator.validateSpecialAssistanceBlockOk(2890L, 496L);
        if (validateSpecialAssistanceBlockOkRes) score += 4L;
        long modularSpecialAssistanceKeyRes = VTSSpecialAssistance.modularSpecialAssistanceKey(847L);
        score += modularSpecialAssistanceKeyRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditSpecialAssistanceGalleyRes = VTSSpecialAssistanceAuditHook.auditSpecialAssistanceGalley("agent", "batch", 2411L, 2071L);
        notes = notes + ("|" + auditSpecialAssistanceGalleyRes);
        String stampSpecialAssistanceBlockRes = VTSSpecialAssistanceAuditHook.stampSpecialAssistanceBlock("agent", "batch", 1828L, 670L);
        notes = notes + ("/" + stampSpecialAssistanceBlockRes);
        String wrapSpecialAssistanceUpgradeRes = VTSSpecialAssistanceAdapter.wrapSpecialAssistanceUpgrade("HOLD", 1156L);
        notes = notes + (";" + wrapSpecialAssistanceUpgradeRes);
        long nextRunSpecialAssistanceApronDispatchRes = VTSSpecialAssistanceSchedule.nextRunSpecialAssistanceApronDispatch(units * 6L + 18L);
        score += nextRunSpecialAssistanceApronDispatchRes;
        String rateSpecialAssistanceCrewRes = VTSSpecialAssistancePolicy.rateSpecialAssistanceCrew(2335L, 331L, 2342L);
        notes = notes + (";" + rateSpecialAssistanceCrewRes);
        long screenSpecialAssistancePaxErrorsRes = VTSSpecialAssistanceValidator.screenSpecialAssistancePaxErrors(units * 1L + 9L, units * 2L + 24L);
        score += screenSpecialAssistancePaxErrorsRes;
        long routeApprovalSpecialAssistanceRes = VTSSpecialAssistance.routeApprovalSpecialAssistance(units * 3L + 39L, units * 5L + 31L);
        score += routeApprovalSpecialAssistanceRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateSpecialAssistanceRerouteRes = VTSSpecialAssistanceAdapter.negotiateSpecialAssistanceReroute(2878L, "APRON");
        notes = notes + ("," + negotiateSpecialAssistanceRerouteRes);
        String validateSpecialAssistanceGalleyNotesRes = VTSSpecialAssistanceValidator.validateSpecialAssistanceGalleyNotes(361L, 1716L);
        notes = notes + ("," + validateSpecialAssistanceGalleyNotesRes);
        String gradeSpecialAssistanceSlotLadderRes = VTSSpecialAssistancePolicy.gradeSpecialAssistanceSlotLadder(units * 4L + 5L, units * 8L + 37L);
        notes = notes + ("/" + gradeSpecialAssistanceSlotLadderRes);
        String decideSpecialAssistancePaxTreeRes = VTSSpecialAssistancePolicy.decideSpecialAssistancePaxTree(2950L, 1366L, 2324L);
        notes = notes + (";" + decideSpecialAssistancePaxTreeRes);
        String digestSpecialAssistanceRampRes = VTSSpecialAssistanceMapper.digestSpecialAssistanceRamp("A1", (units % 2L) == 1L);
        notes = notes + ("/" + digestSpecialAssistanceRampRes);
        long checkDigitSpecialAssistanceRes = VTSSpecialAssistance.checkDigitSpecialAssistance(1014L);
        score += checkDigitSpecialAssistanceRes;
        String summarySpecialAssistanceSectorRes = VTSSpecialAssistanceMapper.summarySpecialAssistanceSector((units % 2L) == 1L, units * 1L + 23L, "A1");
        notes = notes + (";" + summarySpecialAssistanceSectorRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportSpecialAssistanceKioskRes = VTSSpecialAssistanceMapper.exportSpecialAssistanceKiosk(units * 9L + 9L, (units % 2L) == 1L, "B2");
        notes = notes + ("|" + exportSpecialAssistanceKioskRes);
        String windowNowSpecialAssistanceGalleyRes = VTSSpecialAssistanceSchedule.windowNowSpecialAssistanceGalley(1086L, 2832L);
        notes = notes + (";" + windowNowSpecialAssistanceGalleyRes);
        double yieldPerMileSpecialAssistancePalletRes = VTSSpecialAssistanceCalc.yieldPerMileSpecialAssistancePallet((double) units * 2.4 + 12.4, (double) units * 1.73 + 1.9);
        score += (long) yieldPerMileSpecialAssistancePalletRes;
        long excessSpecialAssistanceGateRes = VTSSpecialAssistanceJob.excessSpecialAssistanceGate(new ArrayList<>(List.of(units * 4L + 39L, units * 3L + 35L, units * 6L + 15L, units * 5L + 4L, units * 8L + 21L)), units * 8L + 5L);
        score += excessSpecialAssistanceGateRes;
        String decideSpecialAssistancePaxScoreRes = VTSSpecialAssistancePolicy.decideSpecialAssistancePaxScore(2789L, 2922L, 2629L);
        notes = notes + ("/" + decideSpecialAssistancePaxScoreRes);
        long spreadOfSpecialAssistanceBeltRes = VTSSpecialAssistanceJob.spreadOfSpecialAssistanceBelt(new ArrayList<>(List.of(units * 5L + 1L, units * 6L + 40L, units * 4L + 22L, units * 2L + 29L)));
        score += spreadOfSpecialAssistanceBeltRes;
        long collapseRepeatsSpecialAssistanceMealRes = VTSSpecialAssistanceJob.collapseRepeatsSpecialAssistanceMeal(new ArrayList<>(List.of(units * 6L + 19L, units * 4L + 34L, units * 3L + 26L, units * 7L + 37L, units * 3L + 10L)));
        score += collapseRepeatsSpecialAssistanceMealRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactSpecialAssistanceConnectWeightRes = VTSSpecialAssistanceHandler.reactSpecialAssistanceConnectWeight("escort", 2414L, 854L);
        score += reactSpecialAssistanceConnectWeightRes;
        double bagExcessFeeSpecialAssistancePaxRes = VTSSpecialAssistanceCalc.bagExcessFeeSpecialAssistancePax((double) units * 1.23 + 10.6, (double) units * 1.35 + 23.3, (double) units * 1.89 + 14.6, (double) units * 3.86 + 23.8);
        score += (long) bagExcessFeeSpecialAssistancePaxRes;
        long ageSpecialAssistanceRes = VTSSpecialAssistance.ageSpecialAssistance(units * 1L + 2L, units * 8L + 39L);
        score += ageSpecialAssistanceRes;
        String digestSpecialAssistanceUpliftRes = VTSSpecialAssistanceMapper.digestSpecialAssistanceUplift((units % 2L) == 1L, "A1", units * 8L + 5L);
        notes = notes + ("," + digestSpecialAssistanceUpliftRes);
        long absorbSpecialAssistanceCouponWeightRes = VTSSpecialAssistanceHandler.absorbSpecialAssistanceCouponWeight("escort", units * 2L + 15L, units * 4L + 26L);
        score += absorbSpecialAssistanceCouponWeightRes;
        boolean isEligibleSpecialAssistanceRes = VTSSpecialAssistance.isEligibleSpecialAssistance(360L, 2463L, 1095L);
        if (isEligibleSpecialAssistanceRes) score += 8L;
        long stepsPassedSpecialAssistanceRes = VTSSpecialAssistance.stepsPassedSpecialAssistance(297L, new ArrayList<>(List.of(89L, 32L, 71L)));
        score += stepsPassedSpecialAssistanceRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondSpecialAssistancePaxAcceptsRes = VTSSpecialAssistanceHandler.respondSpecialAssistancePaxAccepts("assign", units * 4L + 16L, units * 4L + 39L);
        if (respondSpecialAssistancePaxAcceptsRes) score += 4L;
        String encodeSpecialAssistanceFareRes = VTSSpecialAssistanceAdapter.encodeSpecialAssistanceFare(units * 7L + 31L);
        notes = notes + ("|" + encodeSpecialAssistanceFareRes);
        String windowNowSpecialAssistanceMealRes = VTSSpecialAssistanceSchedule.windowNowSpecialAssistanceMeal(units * 2L + 30L, units * 8L + 23L);
        notes = notes + (";" + windowNowSpecialAssistanceMealRes);
        long averageSpecialAssistanceWeightedRes = VTSSpecialAssistance.averageSpecialAssistanceWeighted(new ArrayList<>(List.of(71L, 46L, 14L, 5L)), new ArrayList<>(List.of(37L, 50L, 42L, 14L, 83L)));
        score += averageSpecialAssistanceWeightedRes;
        long unmatchedSpecialAssistanceRes = VTSSpecialAssistance.unmatchedSpecialAssistance(new ArrayList<>(List.of(units * 1L + 2L, units * 2L + 18L, units * 8L + 19L, units * 7L + 4L)), new ArrayList<>(List.of(units * 9L + 35L, units * 7L + 34L, units * 1L + 19L, units * 8L + 31L, units * 2L + 29L)), units * 1L + 3L);
        score += unmatchedSpecialAssistanceRes;
        long excessSpecialAssistanceGalleyRes = VTSSpecialAssistanceJob.excessSpecialAssistanceGalley(new ArrayList<>(List.of(51L, 68L, 50L, 23L)), 699L);
        score += excessSpecialAssistanceGalleyRes;
        long collapseRepeatsSpecialAssistanceCabinRes = VTSSpecialAssistanceJob.collapseRepeatsSpecialAssistanceCabin(new ArrayList<>(List.of(units * 2L + 30L, units * 8L + 11L, units * 7L + 17L)));
        score += collapseRepeatsSpecialAssistanceCabinRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportSpecialAssistanceUpliftRes = VTSSpecialAssistanceMapper.exportSpecialAssistanceUplift((units % 2L) == 0L, "");
        notes = notes + ("|" + exportSpecialAssistanceUpliftRes);
        String checkSpecialAssistanceTaxiNotesRes = VTSSpecialAssistanceValidator.checkSpecialAssistanceTaxiNotes(432L, 968L);
        notes = notes + ("|" + checkSpecialAssistanceTaxiNotesRes);
        long runningBalanceSpecialAssistanceMealRes = VTSSpecialAssistanceJob.runningBalanceSpecialAssistanceMeal(new ArrayList<>(List.of(units * 4L + 40L, units * 6L + 19L, units * 5L + 23L, units * 7L + 4L, units * 9L + 12L)), units * 5L + 32L);
        score += runningBalanceSpecialAssistanceMealRes;
        long nextRunSpecialAssistanceTaxiRes = VTSSpecialAssistanceSchedule.nextRunSpecialAssistanceTaxi(units * 1L + 30L);
        score += nextRunSpecialAssistanceTaxiRes;
        String classifySpecialAssistanceCouponTreeRes = VTSSpecialAssistancePolicy.classifySpecialAssistanceCouponTree(2576L, 2879L, 2295L);
        notes = notes + ("|" + classifySpecialAssistanceCouponTreeRes);
        String stampSpecialAssistanceMileageRes = VTSSpecialAssistanceAuditHook.stampSpecialAssistanceMileage(caseId + "-c", caseId + "-c", units * 6L + 17L, units * 1L + 13L);
        notes = notes + ("|" + stampSpecialAssistanceMileageRes);
        long ladderSpecialAssistanceChargeRes = VTSSpecialAssistance.ladderSpecialAssistanceCharge(1541L, 729L);
        score += ladderSpecialAssistanceChargeRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinSpecialAssistanceDispatchRes = VTSSpecialAssistanceCalc.turnBufferMinSpecialAssistanceDispatch((double) units * 2.57 + 8.9, (double) units * 1.24 + 15.3, (double) units * 2.0 + 8.0, (double) units * 2.6 + 15.6);
        score += (long) turnBufferMinSpecialAssistanceDispatchRes;
        String classifySpecialAssistanceCargoTreeRes = VTSSpecialAssistancePolicy.classifySpecialAssistanceCargoTree(units * 9L + 30L, units * 3L + 36L, units * 4L + 10L);
        notes = notes + (";" + classifySpecialAssistanceCargoTreeRes);
        double turnBufferMinSpecialAssistancePaxRes = VTSSpecialAssistanceCalc.turnBufferMinSpecialAssistancePax((double) units * 1.3 + 25.8, (double) units * 2.61 + 20.8, (double) units * 1.32 + 27.5, (double) units * 2.69 + 17.0);
        score += (long) turnBufferMinSpecialAssistancePaxRes;
        long steadyBandSpecialAssistanceRes = VTSSpecialAssistance.steadyBandSpecialAssistance(1304L, 1340L);
        score += steadyBandSpecialAssistanceRes;
        boolean inspectSpecialAssistanceDispatchOkRes = VTSSpecialAssistanceValidator.inspectSpecialAssistanceDispatchOk(units * 4L + 10L, units * 2L + 13L);
        if (inspectSpecialAssistanceDispatchOkRes) score += 4L;
        double tripFuelKgSpecialAssistanceHoldRes = VTSSpecialAssistanceCalc.tripFuelKgSpecialAssistanceHold((double) units * 3.68 + 22.7, (double) units * 2.93 + 26.1, (double) units * 1.66 + 27.9, (double) units * 1.87 + 7.0);
        score += (long) tripFuelKgSpecialAssistanceHoldRes;
        long spreadOfSpecialAssistanceApronRes = VTSSpecialAssistanceJob.spreadOfSpecialAssistanceApron(new ArrayList<>(List.of(units * 2L + 4L, units * 2L + 3L, units * 7L + 23L, units * 8L + 6L, units * 6L + 23L)));
        score += spreadOfSpecialAssistanceApronRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportSpecialAssistanceApronRes = VTSSpecialAssistanceMapper.exportSpecialAssistanceApron("", (units % 2L) == 1L, units * 1L + 17L);
        notes = notes + (";" + exportSpecialAssistanceApronRes);
        long inspectSpecialAssistancePaxErrorsRes = VTSSpecialAssistanceValidator.inspectSpecialAssistancePaxErrors(46L, 21L);
        score += inspectSpecialAssistancePaxErrorsRes;
        String respondSpecialAssistanceApronRes = VTSSpecialAssistanceHandler.respondSpecialAssistanceApron("escort", 2673L);
        notes = notes + ("|" + respondSpecialAssistanceApronRes);
        String encodeSpecialAssistanceLoungeRes = VTSSpecialAssistanceAdapter.encodeSpecialAssistanceLounge(units * 6L + 10L);
        notes = notes + ("|" + encodeSpecialAssistanceLoungeRes);
        long batchCountSpecialAssistanceGalleyRes = VTSSpecialAssistanceJob.batchCountSpecialAssistanceGalley(new ArrayList<>(List.of(58L, 12L, 6L, 64L)), 2141L);
        score += batchCountSpecialAssistanceGalleyRes;
        String snapshotSpecialAssistanceMealRes = VTSSpecialAssistanceMapper.snapshotSpecialAssistanceMeal(units * 2L + 38L, "A1");
        notes = notes + ("|" + snapshotSpecialAssistanceMealRes);
        boolean enforceSpecialAssistanceLimitRes = VTSSpecialAssistance.enforceSpecialAssistanceLimit(119.4, 108.4, 65.1);
        if (enforceSpecialAssistanceLimitRes) score += 4L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgSpecialAssistanceLoungeRes = VTSSpecialAssistanceCalc.takeoffMassKgSpecialAssistanceLounge((double) units * 1.2 + 4.5, (double) units * 2.84 + 14.9, (double) units * 2.62 + 21.7, (double) units * 2.83 + 13.2);
        score += (long) takeoffMassKgSpecialAssistanceLoungeRes;
        String rateSpecialAssistanceWeatherTreeRes = VTSSpecialAssistancePolicy.rateSpecialAssistanceWeatherTree(85L, 2735L, 761L);
        notes = notes + ("|" + rateSpecialAssistanceWeatherTreeRes);
        String gradeSpecialAssistanceConnectMemberRes = VTSSpecialAssistancePolicy.gradeSpecialAssistanceConnectMember(875L, 1425L, false);
        notes = notes + ("/" + gradeSpecialAssistanceConnectMemberRes);
        String severitySpecialAssistanceCouponRes = VTSSpecialAssistanceAuditHook.severitySpecialAssistanceCoupon(caseId + "-d", units * 4L + 10L, units * 3L + 16L);
        notes = notes + ("/" + severitySpecialAssistanceCouponRes);
        String receiveSpecialAssistanceCargoStrictRes = VTSSpecialAssistanceHandler.receiveSpecialAssistanceCargoStrict("escort", 117L, 13L);
        notes = notes + ("|" + receiveSpecialAssistanceCargoStrictRes);
        long priceSpecialAssistanceMileageFactorRes = VTSSpecialAssistance.priceSpecialAssistanceMileageFactor(units * 3L + 32L);
        score += priceSpecialAssistanceMileageFactorRes;
        String wrapSpecialAssistanceRerouteRes = VTSSpecialAssistanceAdapter.wrapSpecialAssistanceReroute("??", 2285L);
        notes = notes + (";" + wrapSpecialAssistanceRerouteRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // SpecialAssistance review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesSpecialAssistanceRes = VTSSpecialAssistance.countSwitchesSpecialAssistance(new ArrayList<>(List.of(units * 2L + 25L, units * 8L + 5L, units * 4L + 26L, units * 1L + 25L)));
        score += countSwitchesSpecialAssistanceRes;
        long accrueLateSpecialAssistanceRes = VTSSpecialAssistance.accrueLateSpecialAssistance(units * 3L + 28L, units * 3L + 27L);
        score += accrueLateSpecialAssistanceRes;
        long forecastSpecialAssistanceRecentRes = VTSSpecialAssistance.forecastSpecialAssistanceRecent(new ArrayList<>(List.of(50L, 74L, 73L, 47L)));
        score += forecastSpecialAssistanceRecentRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewSpecialAssistance(String caseId, long units) {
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
