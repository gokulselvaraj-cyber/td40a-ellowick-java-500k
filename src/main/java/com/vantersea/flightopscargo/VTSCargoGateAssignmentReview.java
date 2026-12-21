package com.vantersea.flightopscargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoGateAssignment: runs every rule and layer of the entity in steps. */
public final class VTSCargoGateAssignmentReview {
    private VTSCargoGateAssignmentReview() {}

    // CargoGateAssignment review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoGateAssignmentDeiceRes = VTSCargoGateAssignmentJob.longestStreakCargoGateAssignmentDeice(new ArrayList<>(List.of(units * 8L + 6L, units * 8L + 28L, units * 8L + 35L)), units * 2L + 15L);
        score += longestStreakCargoGateAssignmentDeiceRes;
        long excessCargoGateAssignmentPaxRes = VTSCargoGateAssignmentJob.excessCargoGateAssignmentPax(new ArrayList<>(List.of(47L, 82L, 52L, 45L)), 1152L);
        score += excessCargoGateAssignmentPaxRes;
        double bagExcessFeeCargoGateAssignmentBeltRes = VTSCargoGateAssignmentCalc.bagExcessFeeCargoGateAssignmentBelt((double) units * 0.84 + 10.8, (double) units * 3.61 + 9.1, (double) units * 3.31 + 21.5, (double) units * 2.85 + 4.1);
        score += (long) bagExcessFeeCargoGateAssignmentBeltRes;
        String decideCargoGateAssignmentBeltTreeRes = VTSCargoGateAssignmentPolicy.decideCargoGateAssignmentBeltTree(1052L, 103L, 923L);
        notes = notes + ("|" + decideCargoGateAssignmentBeltTreeRes);
        double yieldPerMileCargoGateAssignmentCouponRes = VTSCargoGateAssignmentCalc.yieldPerMileCargoGateAssignmentCoupon((double) units * 3.7 + 29.6, (double) units * 1.84 + 17.8);
        score += (long) yieldPerMileCargoGateAssignmentCouponRes;
        long excessCargoGateAssignmentCouponRes = VTSCargoGateAssignmentJob.excessCargoGateAssignmentCoupon(new ArrayList<>(List.of(34L, 64L, 90L, 46L, 78L)), 1942L);
        score += excessCargoGateAssignmentCouponRes;
        String reactCargoGateAssignmentHangarStrictRes = VTSCargoGateAssignmentHandler.reactCargoGateAssignmentHangarStrict("swap", 2083L, 45L);
        notes = notes + ("," + reactCargoGateAssignmentHangarStrictRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCargoGateAssignmentMealVerdictRes = VTSCargoGateAssignmentValidator.inspectCargoGateAssignmentMealVerdict(494L, 2558L);
        notes = notes + ("|" + inspectCargoGateAssignmentMealVerdictRes);
        String checkpointCargoGateAssignmentCouponRes = VTSCargoGateAssignmentAuditHook.checkpointCargoGateAssignmentCoupon("desk", 1090L);
        notes = notes + ("|" + checkpointCargoGateAssignmentCouponRes);
        String negotiateCargoGateAssignmentCouponRes = VTSCargoGateAssignmentAdapter.negotiateCargoGateAssignmentCoupon(2548L, "LOAD");
        notes = notes + ("/" + negotiateCargoGateAssignmentCouponRes);
        long steadyBandCargoGateAssignmentRes = VTSCargoGateAssignment.steadyBandCargoGateAssignment(2896L, 853L);
        score += steadyBandCargoGateAssignmentRes;
        long ageCargoGateAssignmentRes = VTSCargoGateAssignment.ageCargoGateAssignment(units * 7L + 8L, units * 9L + 37L);
        score += ageCargoGateAssignmentRes;
        String windowNowCargoGateAssignmentBlockRes = VTSCargoGateAssignmentSchedule.windowNowCargoGateAssignmentBlock(341L, 2516L);
        notes = notes + ("|" + windowNowCargoGateAssignmentBlockRes);
        long averageCargoGateAssignmentWeightedRes = VTSCargoGateAssignment.averageCargoGateAssignmentWeighted(new ArrayList<>(List.of(3L, 80L, 66L)), new ArrayList<>(List.of(4L, 53L, 39L, 61L)));
        score += averageCargoGateAssignmentWeightedRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCargoGateAssignmentRampAmountRes = VTSCargoGateAssignmentHandler.respondCargoGateAssignmentRampAmount("confirm", 2951L, 2913L);
        score += respondCargoGateAssignmentRampAmountRes;
        long vetCargoGateAssignmentBoardingErrorsRes = VTSCargoGateAssignmentValidator.vetCargoGateAssignmentBoardingErrors(units * 1L + 4L, units * 2L + 33L);
        score += vetCargoGateAssignmentBoardingErrorsRes;
        String wrapCargoGateAssignmentGateRes = VTSCargoGateAssignmentAdapter.wrapCargoGateAssignmentGate("WEATHER", units * 9L + 21L);
        notes = notes + ("," + wrapCargoGateAssignmentGateRes);
        String labelCargoGateAssignmentUpliftRes = VTSCargoGateAssignmentMapper.labelCargoGateAssignmentUplift(units * 8L + 5L, "A1");
        notes = notes + ("/" + labelCargoGateAssignmentUpliftRes);
        String gradeCargoGateAssignmentBoardingScoreRes = VTSCargoGateAssignmentPolicy.gradeCargoGateAssignmentBoardingScore(345L, 2571L, 1749L);
        notes = notes + ("," + gradeCargoGateAssignmentBoardingScoreRes);
        long bestOfferCargoGateAssignmentRes = VTSCargoGateAssignment.bestOfferCargoGateAssignment(2361L, 1767L, false);
        score += bestOfferCargoGateAssignmentRes;
        long quoteCargoGateAssignmentConnectWeightRes = VTSCargoGateAssignment.quoteCargoGateAssignmentConnectWeight(units * 1L + 26L);
        score += quoteCargoGateAssignmentConnectWeightRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoGateAssignmentGalleyMemberRes = VTSCargoGateAssignmentPolicy.gradeCargoGateAssignmentGalleyMember(units * 7L + 29L, units * 7L + 9L, (units % 2L) == 1L);
        notes = notes + ("," + gradeCargoGateAssignmentGalleyMemberRes);
        long runningBalanceCargoGateAssignmentGalleyRes = VTSCargoGateAssignmentJob.runningBalanceCargoGateAssignmentGalley(new ArrayList<>(List.of(61L, 3L, 64L, 23L, 22L)), 1682L);
        score += runningBalanceCargoGateAssignmentGalleyRes;
        String validateCargoGateAssignmentTowVerdictRes = VTSCargoGateAssignmentValidator.validateCargoGateAssignmentTowVerdict(units * 1L + 19L, units * 1L + 12L);
        notes = notes + ("," + validateCargoGateAssignmentTowVerdictRes);
        String viewCargoGateAssignmentRerouteRes = VTSCargoGateAssignmentMapper.viewCargoGateAssignmentReroute("A1", units * 3L + 17L);
        notes = notes + ("," + viewCargoGateAssignmentRerouteRes);
        boolean vetCargoGateAssignmentMealOkRes = VTSCargoGateAssignmentValidator.vetCargoGateAssignmentMealOk(596L, 2709L);
        if (vetCargoGateAssignmentMealOkRes) score += 9L;
        boolean checkCargoGateAssignmentGateRes = VTSCargoGateAssignmentValidator.checkCargoGateAssignmentGate(35L, 224L);
        if (checkCargoGateAssignmentGateRes) score += 9L;
        boolean checkWindowCargoGateAssignmentRes = VTSCargoGateAssignment.checkWindowCargoGateAssignment(959L, 1506L, 1805L);
        if (checkWindowCargoGateAssignmentRes) score += 3L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoGateAssignmentMealRes = VTSCargoGateAssignmentJob.sampledSumCargoGateAssignmentMeal(new ArrayList<>(List.of(units * 4L + 18L, units * 1L + 5L, units * 1L + 17L, units * 1L + 26L)));
        score += sampledSumCargoGateAssignmentMealRes;
        long handleCargoGateAssignmentBoardingWeightRes = VTSCargoGateAssignmentHandler.handleCargoGateAssignmentBoardingWeight("ramp", units * 4L + 8L, units * 8L + 31L);
        score += handleCargoGateAssignmentBoardingWeightRes;
        String settledStateCargoGateAssignmentRes = VTSCargoGateAssignment.settledStateCargoGateAssignment(new ArrayList<>(List.of(units * 6L + 40L, units * 5L + 22L, units * 3L + 23L, units * 5L + 18L, units * 2L + 24L)));
        notes = notes + ("/" + settledStateCargoGateAssignmentRes);
        long nextOpenDayCargoGateAssignmentCabinRes = VTSCargoGateAssignmentSchedule.nextOpenDayCargoGateAssignmentCabin(1920L, new ArrayList<>(List.of(69L, 35L, 60L, 64L, 67L)));
        score += nextOpenDayCargoGateAssignmentCabinRes;
        long freeUnitCargoGateAssignmentRes = VTSCargoGateAssignment.freeUnitCargoGateAssignment(157L, 2258L);
        score += freeUnitCargoGateAssignmentRes;
        long batchCountCargoGateAssignmentConnectRes = VTSCargoGateAssignmentJob.batchCountCargoGateAssignmentConnect(new ArrayList<>(List.of(18L, 67L, 87L)), 1206L);
        score += batchCountCargoGateAssignmentConnectRes;
        long routeApprovalCargoGateAssignmentRes = VTSCargoGateAssignment.routeApprovalCargoGateAssignment(273L, 2942L);
        score += routeApprovalCargoGateAssignmentRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoGateAssignmentTowLadderRes = VTSCargoGateAssignmentPolicy.routeCargoGateAssignmentTowLadder(units * 9L + 1L, units * 2L + 8L);
        notes = notes + (";" + routeCargoGateAssignmentTowLadderRes);
        List<Long> chunkByLoadCargoGateAssignmentSlotRes = VTSCargoGateAssignmentJob.chunkByLoadCargoGateAssignmentSlot(new ArrayList<>(List.of(2L, 16L, 68L, 33L)), 2685L);
        score += chunkByLoadCargoGateAssignmentSlotRes.size();
        boolean reactCargoGateAssignmentGalleyAcceptsRes = VTSCargoGateAssignmentHandler.reactCargoGateAssignmentGalleyAccepts("apron", 1083L, 2479L);
        if (reactCargoGateAssignmentGalleyAcceptsRes) score += 1L;
        String viewCargoGateAssignmentHoldRes = VTSCargoGateAssignmentMapper.viewCargoGateAssignmentHold(units * 1L + 22L, "B2");
        notes = notes + ("/" + viewCargoGateAssignmentHoldRes);
        boolean isDueCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentSchedule.isDueCargoGateAssignmentDispatch(263L, 608L, 1345L);
        if (isDueCargoGateAssignmentDispatchRes) score += 3L;
        String judgeCargoGateAssignmentCabinRes = VTSCargoGateAssignmentPolicy.judgeCargoGateAssignmentCabin(2355L, 2217L, 564L);
        notes = notes + ("," + judgeCargoGateAssignmentCabinRes);
        String viewCargoGateAssignmentCrewRes = VTSCargoGateAssignmentMapper.viewCargoGateAssignmentCrew(units * 9L + 19L, "B2");
        notes = notes + ("," + viewCargoGateAssignmentCrewRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoGateAssignmentBoardingRes = VTSCargoGateAssignmentAdapter.envelopeSumCargoGateAssignmentBoarding(new ArrayList<>(List.of(units * 1L + 19L, units * 8L + 13L, units * 1L + 40L, units * 1L + 30L, units * 9L + 32L)));
        score += envelopeSumCargoGateAssignmentBoardingRes;
        long longestStreakCargoGateAssignmentFareRes = VTSCargoGateAssignmentJob.longestStreakCargoGateAssignmentFare(new ArrayList<>(List.of(72L, 90L, 69L)), 1104L);
        score += longestStreakCargoGateAssignmentFareRes;
        long sampledSumCargoGateAssignmentApronRes = VTSCargoGateAssignmentJob.sampledSumCargoGateAssignmentApron(new ArrayList<>(List.of(units * 4L + 3L, units * 6L + 3L, units * 9L + 33L)));
        score += sampledSumCargoGateAssignmentApronRes;
        long decodeCargoGateAssignmentStandRes = VTSCargoGateAssignmentAdapter.decodeCargoGateAssignmentStand("BOARDING");
        score += decodeCargoGateAssignmentStandRes;
        long checkCargoGateAssignmentMealErrorsRes = VTSCargoGateAssignmentValidator.checkCargoGateAssignmentMealErrors(units * 7L + 19L, units * 7L + 20L);
        score += checkCargoGateAssignmentMealErrorsRes;
        List<Long> tallyBandsCargoGateAssignmentHoldRes = VTSCargoGateAssignmentJob.tallyBandsCargoGateAssignmentHold(new ArrayList<>(List.of(units * 4L + 24L, units * 6L + 28L, units * 4L + 35L, units * 9L + 6L, units * 1L + 8L)));
        score += tallyBandsCargoGateAssignmentHoldRes.size();
        long collapseRepeatsCargoGateAssignmentHangarRes = VTSCargoGateAssignmentJob.collapseRepeatsCargoGateAssignmentHangar(new ArrayList<>(List.of(units * 8L + 3L, units * 8L + 17L, units * 1L + 7L, units * 8L + 1L, units * 8L + 35L)));
        score += collapseRepeatsCargoGateAssignmentHangarRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCargoGateAssignmentGalleyRes = VTSCargoGateAssignmentAuditHook.severityCargoGateAssignmentGalley(caseId + "-a", units * 3L + 32L, units * 9L + 23L);
        notes = notes + ("|" + severityCargoGateAssignmentGalleyRes);
        String screenCargoGateAssignmentLoungeNotesRes = VTSCargoGateAssignmentValidator.screenCargoGateAssignmentLoungeNotes(2548L, 1136L);
        notes = notes + ("|" + screenCargoGateAssignmentLoungeNotesRes);
        boolean isDueCargoGateAssignmentWeatherRes = VTSCargoGateAssignmentSchedule.isDueCargoGateAssignmentWeather(units * 4L + 7L, units * 1L + 8L, units * 5L + 13L);
        if (isDueCargoGateAssignmentWeatherRes) score += 2L;
        String digestCargoGateAssignmentSectorRes = VTSCargoGateAssignmentMapper.digestCargoGateAssignmentSector("A1", units * 9L + 35L);
        notes = notes + ("/" + digestCargoGateAssignmentSectorRes);
        boolean isDueCargoGateAssignmentBoardingRes = VTSCargoGateAssignmentSchedule.isDueCargoGateAssignmentBoarding(units * 7L + 1L, units * 5L + 31L, units * 7L + 14L);
        if (isDueCargoGateAssignmentBoardingRes) score += 4L;
        String encodeCargoGateAssignmentGateRes = VTSCargoGateAssignmentAdapter.encodeCargoGateAssignmentGate(units * 4L + 28L);
        notes = notes + ("|" + encodeCargoGateAssignmentGateRes);
        long envelopeSumCargoGateAssignmentConnectRes = VTSCargoGateAssignmentAdapter.envelopeSumCargoGateAssignmentConnect(new ArrayList<>(List.of(units * 7L + 6L, units * 6L + 2L, units * 4L + 14L, units * 9L + 33L, units * 5L + 36L)));
        score += envelopeSumCargoGateAssignmentConnectRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCargoGateAssignmentRes = VTSCargoGateAssignment.reconcileCargoGateAssignment(new ArrayList<>(List.of(units * 2L + 37L, units * 8L + 16L, units * 9L + 16L)), new ArrayList<>(List.of(units * 1L + 1L, units * 6L + 13L, units * 1L + 39L, units * 8L + 21L)), units * 3L + 15L);
        score += reconcileCargoGateAssignmentRes;
        String windowNowCargoGateAssignmentTurnRes = VTSCargoGateAssignmentSchedule.windowNowCargoGateAssignmentTurn(units * 4L + 2L, units * 8L + 30L);
        notes = notes + ("," + windowNowCargoGateAssignmentTurnRes);
        long collapseRepeatsCargoGateAssignmentLoadRes = VTSCargoGateAssignmentJob.collapseRepeatsCargoGateAssignmentLoad(new ArrayList<>(List.of(units * 5L + 4L, units * 4L + 26L, units * 7L + 8L)));
        score += collapseRepeatsCargoGateAssignmentLoadRes;
        long decodeCargoGateAssignmentTurnRes = VTSCargoGateAssignmentAdapter.decodeCargoGateAssignmentTurn("BOARDING");
        score += decodeCargoGateAssignmentTurnRes;
        boolean vetCargoGateAssignmentKioskOkRes = VTSCargoGateAssignmentValidator.vetCargoGateAssignmentKioskOk(units * 6L + 20L, units * 2L + 5L);
        if (vetCargoGateAssignmentKioskOkRes) score += 8L;
        long validateCargoGateAssignmentDispatchErrorsRes = VTSCargoGateAssignmentValidator.validateCargoGateAssignmentDispatchErrors(80L, 1734L);
        score += validateCargoGateAssignmentDispatchErrorsRes;
        String rateCargoGateAssignmentConnectScoreRes = VTSCargoGateAssignmentPolicy.rateCargoGateAssignmentConnectScore(units * 1L + 4L, units * 8L + 17L, units * 4L + 15L);
        notes = notes + ("," + rateCargoGateAssignmentConnectScoreRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessCargoGateAssignmentRes = VTSCargoGateAssignment.canProcessCargoGateAssignment(units * 4L + 36L, units * 4L + 3L, units * 9L + 28L);
        if (canProcessCargoGateAssignmentRes) score += 9L;
        String digestCargoGateAssignmentUpliftRes = VTSCargoGateAssignmentMapper.digestCargoGateAssignmentUplift(units * 9L + 13L, "B2");
        notes = notes + ("," + digestCargoGateAssignmentUpliftRes);
        boolean checkCargoGateAssignmentKioskOkRes = VTSCargoGateAssignmentValidator.checkCargoGateAssignmentKioskOk(132L, 2194L);
        if (checkCargoGateAssignmentKioskOkRes) score += 7L;
        String respondCargoGateAssignmentSlottingRes = VTSCargoGateAssignmentHandler.respondCargoGateAssignmentSlotting("unknown", 2875L);
        notes = notes + ("," + respondCargoGateAssignmentSlottingRes);
        String checkCargoGateAssignmentDispatchVerdictRes = VTSCargoGateAssignmentValidator.checkCargoGateAssignmentDispatchVerdict(units * 4L + 4L, units * 9L + 27L);
        notes = notes + ("|" + checkCargoGateAssignmentDispatchVerdictRes);
        double loadFactorPctCargoGateAssignmentFareRes = VTSCargoGateAssignmentCalc.loadFactorPctCargoGateAssignmentFare((double) units * 1.54 + 11.9, (double) units * 1.78 + 28.7);
        score += (long) loadFactorPctCargoGateAssignmentFareRes;
        String exportCargoGateAssignmentDeiceRes = VTSCargoGateAssignmentMapper.exportCargoGateAssignmentDeice("B2", units * 6L + 39L);
        notes = notes + (";" + exportCargoGateAssignmentDeiceRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoGateAssignmentBeltRes = VTSCargoGateAssignmentAdapter.negotiateCargoGateAssignmentBelt(1129L, "FUEL");
        notes = notes + ("/" + negotiateCargoGateAssignmentBeltRes);
        long sampledSumCargoGateAssignmentTaxiRes = VTSCargoGateAssignmentJob.sampledSumCargoGateAssignmentTaxi(new ArrayList<>(List.of(57L, 71L, 69L, 3L)));
        score += sampledSumCargoGateAssignmentTaxiRes;
        long validateCargoGateAssignmentSlottingMaskRes = VTSCargoGateAssignmentValidator.validateCargoGateAssignmentSlottingMask(189L, 2411L);
        score += validateCargoGateAssignmentSlottingMaskRes;
        String gradeCargoGateAssignmentCabinTreeRes = VTSCargoGateAssignmentPolicy.gradeCargoGateAssignmentCabinTree(390L, 853L, 2859L);
        notes = notes + ("," + gradeCargoGateAssignmentCabinTreeRes);
        long fairShareCargoGateAssignmentRes = VTSCargoGateAssignment.fairShareCargoGateAssignment(1216L, 1346L);
        score += fairShareCargoGateAssignmentRes;
        List<Long> rationCargoGateAssignmentRes = VTSCargoGateAssignment.rationCargoGateAssignment(new ArrayList<>(List.of(units * 6L + 10L, units * 5L + 7L, units * 8L + 6L, units * 5L + 14L)), units * 1L + 36L);
        score += rationCargoGateAssignmentRes.size();
        long accrueLateCargoGateAssignmentRes = VTSCargoGateAssignment.accrueLateCargoGateAssignment(units * 3L + 34L, units * 8L + 8L);
        score += accrueLateCargoGateAssignmentRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoGateAssignmentHangarRes = VTSCargoGateAssignmentAdapter.decodeCargoGateAssignmentHangar("MILEAGE");
        score += decodeCargoGateAssignmentHangarRes;
        double takeoffMassKgCargoGateAssignmentGateRes = VTSCargoGateAssignmentCalc.takeoffMassKgCargoGateAssignmentGate((double) units * 3.79 + 11.7, (double) units * 2.81 + 16.7, (double) units * 1.85 + 13.5, (double) units * 3.77 + 14.9);
        score += (long) takeoffMassKgCargoGateAssignmentGateRes;
        long longestStreakCargoGateAssignmentRampRes = VTSCargoGateAssignmentJob.longestStreakCargoGateAssignmentRamp(new ArrayList<>(List.of(33L, 49L, 57L, 45L, 57L)), 1787L);
        score += longestStreakCargoGateAssignmentRampRes;
        List<Long> tallyBandsCargoGateAssignmentTowRes = VTSCargoGateAssignmentJob.tallyBandsCargoGateAssignmentTow(new ArrayList<>(List.of(units * 4L + 33L, units * 8L + 23L, units * 6L + 9L, units * 6L + 11L, units * 1L + 35L)));
        score += tallyBandsCargoGateAssignmentTowRes.size();
        long spreadOfCargoGateAssignmentKioskRes = VTSCargoGateAssignmentJob.spreadOfCargoGateAssignmentKiosk(new ArrayList<>(List.of(8L, 82L, 1L, 48L, 21L)));
        score += spreadOfCargoGateAssignmentKioskRes;
        long steppedPenaltyCargoGateAssignmentRes = VTSCargoGateAssignment.steppedPenaltyCargoGateAssignment(544L, 1087L);
        score += steppedPenaltyCargoGateAssignmentRes;
        String trailCargoGateAssignmentApronRes = VTSCargoGateAssignmentAuditHook.trailCargoGateAssignmentApron(caseId + "-a", caseId + "-d", units * 5L + 36L, units * 5L + 1L);
        notes = notes + ("|" + trailCargoGateAssignmentApronRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoGateAssignmentRadarRes = VTSCargoGateAssignmentMapper.summaryCargoGateAssignmentRadar("", units * 6L + 2L);
        notes = notes + ("/" + summaryCargoGateAssignmentRadarRes);
        long parityCargoGateAssignmentRes = VTSCargoGateAssignment.parityCargoGateAssignment(2711L);
        score += parityCargoGateAssignmentRes;
        String decideCargoGateAssignmentRadarScoreRes = VTSCargoGateAssignmentPolicy.decideCargoGateAssignmentRadarScore(916L, 884L, 2455L);
        notes = notes + ("|" + decideCargoGateAssignmentRadarScoreRes);
        boolean isDueCargoGateAssignmentLoungeRes = VTSCargoGateAssignmentSchedule.isDueCargoGateAssignmentLounge(units * 4L + 25L, units * 2L + 20L, units * 2L + 15L);
        if (isDueCargoGateAssignmentLoungeRes) score += 9L;
        long carryOverCargoGateAssignmentRes = VTSCargoGateAssignment.carryOverCargoGateAssignment(1077L, 1157L, 657L);
        score += carryOverCargoGateAssignmentRes;
        String judgeCargoGateAssignmentLoadScoreRes = VTSCargoGateAssignmentPolicy.judgeCargoGateAssignmentLoadScore(units * 3L + 26L, units * 1L + 29L, units * 5L + 29L);
        notes = notes + ("," + judgeCargoGateAssignmentLoadScoreRes);
        List<Long> spreadCargoGateAssignmentRes = VTSCargoGateAssignment.spreadCargoGateAssignment(2202L, new ArrayList<>(List.of(82L, 74L, 45L)));
        score += spreadCargoGateAssignmentRes.size();
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoGateAssignmentPriorityRes = VTSCargoGateAssignment.weighCargoGateAssignmentPriority(2195L, 865L, 2972L, true);
        score += weighCargoGateAssignmentPriorityRes;
        double deiceFluidLitresCargoGateAssignmentTowRes = VTSCargoGateAssignmentCalc.deiceFluidLitresCargoGateAssignmentTow((double) units * 3.12 + 27.8, (double) units * 2.12 + 2.7, (double) units * 1.15 + 2.7);
        score += (long) deiceFluidLitresCargoGateAssignmentTowRes;
        long grantCargoGateAssignmentWithinRes = VTSCargoGateAssignment.grantCargoGateAssignmentWithin(740L, 1862L, 2276L);
        score += grantCargoGateAssignmentWithinRes;
        long pointsLoadingCargoGateAssignmentRes = VTSCargoGateAssignment.pointsLoadingCargoGateAssignment(1273L, 1882L);
        score += pointsLoadingCargoGateAssignmentRes;
        boolean isDueCargoGateAssignmentCargoRes = VTSCargoGateAssignmentSchedule.isDueCargoGateAssignmentCargo(76L, 2944L, 1645L);
        if (isDueCargoGateAssignmentCargoRes) score += 3L;
        long decodeCargoGateAssignmentTowRes = VTSCargoGateAssignmentAdapter.decodeCargoGateAssignmentTow("FARE");
        score += decodeCargoGateAssignmentTowRes;
        long weighCargoGateAssignmentAgingRes = VTSCargoGateAssignment.weighCargoGateAssignmentAging(units * 4L + 28L, units * 4L + 34L);
        score += weighCargoGateAssignmentAgingRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoGateAssignmentRes = VTSCargoGateAssignment.isDuplicateCargoGateAssignment(new ArrayList<>(List.of(32L, 23L, 9L, 4L)), 1935L, 223L);
        if (isDuplicateCargoGateAssignmentRes) score += 4L;
        String inspectCargoGateAssignmentDispatchNotesRes = VTSCargoGateAssignmentValidator.inspectCargoGateAssignmentDispatchNotes(1537L, 1755L);
        notes = notes + ("|" + inspectCargoGateAssignmentDispatchNotesRes);
        String routeCargoGateAssignmentKioskLadderRes = VTSCargoGateAssignmentPolicy.routeCargoGateAssignmentKioskLadder(units * 5L + 13L, units * 5L + 39L);
        notes = notes + ("," + routeCargoGateAssignmentKioskLadderRes);
        long spreadOfCargoGateAssignmentHangarRes = VTSCargoGateAssignmentJob.spreadOfCargoGateAssignmentHangar(new ArrayList<>(List.of(units * 2L + 32L, units * 7L + 15L, units * 8L + 17L, units * 6L + 21L, units * 7L + 25L)));
        score += spreadOfCargoGateAssignmentHangarRes;
        long roundedPriceCargoGateAssignmentRes = VTSCargoGateAssignment.roundedPriceCargoGateAssignment(873L, 1535L, false);
        score += roundedPriceCargoGateAssignmentRes;
        long excessCargoGateAssignmentBlockRes = VTSCargoGateAssignmentJob.excessCargoGateAssignmentBlock(new ArrayList<>(List.of(units * 1L + 34L, units * 1L + 8L, units * 5L + 16L, units * 7L + 23L)), units * 5L + 4L);
        score += excessCargoGateAssignmentBlockRes;
        String gradeCargoGateAssignmentDeiceMemberRes = VTSCargoGateAssignmentPolicy.gradeCargoGateAssignmentDeiceMember(592L, 869L, false);
        notes = notes + ("," + gradeCargoGateAssignmentDeiceMemberRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCargoGateAssignmentCrewRes = VTSCargoGateAssignmentCalc.ancillaryShareCargoGateAssignmentCrew((double) units * 2.12 + 9.8, (double) units * 2.69 + 22.3);
        score += (long) ancillaryShareCargoGateAssignmentCrewRes;
        String reactCargoGateAssignmentFuelStrictRes = VTSCargoGateAssignmentHandler.reactCargoGateAssignmentFuelStrict("radar", 1597L, 17L);
        notes = notes + ("/" + reactCargoGateAssignmentFuelStrictRes);
        double deiceFluidLitresCargoGateAssignmentKioskRes = VTSCargoGateAssignmentCalc.deiceFluidLitresCargoGateAssignmentKiosk((double) units * 3.41 + 22.0, (double) units * 0.61 + 5.6, (double) units * 2.65 + 22.8);
        score += (long) deiceFluidLitresCargoGateAssignmentKioskRes;
        String snapshotCargoGateAssignmentUpgradeRes = VTSCargoGateAssignmentMapper.snapshotCargoGateAssignmentUpgrade(units * 4L + 25L, "A1");
        notes = notes + ("," + snapshotCargoGateAssignmentUpgradeRes);
        long nextRunCargoGateAssignmentSectorRes = VTSCargoGateAssignmentSchedule.nextRunCargoGateAssignmentSector(1403L);
        score += nextRunCargoGateAssignmentSectorRes;
        String summaryCargoGateAssignmentPushbackRes = VTSCargoGateAssignmentMapper.summaryCargoGateAssignmentPushback(units * 4L + 27L, "");
        notes = notes + ("," + summaryCargoGateAssignmentPushbackRes);
        String windowNowCargoGateAssignmentTaxiRes = VTSCargoGateAssignmentSchedule.windowNowCargoGateAssignmentTaxi(735L, 1867L);
        notes = notes + ("|" + windowNowCargoGateAssignmentTaxiRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondCargoGateAssignmentCabinRes = VTSCargoGateAssignmentHandler.respondCargoGateAssignmentCabin("unknown", units * 8L + 36L);
        notes = notes + ("|" + respondCargoGateAssignmentCabinRes);
        long smoothCargoGateAssignmentDemandRes = VTSCargoGateAssignment.smoothCargoGateAssignmentDemand(new ArrayList<>(List.of(87L, 64L, 57L, 69L)));
        score += smoothCargoGateAssignmentDemandRes;
        double crewDutyHoursCargoGateAssignmentStandRes = VTSCargoGateAssignmentCalc.crewDutyHoursCargoGateAssignmentStand((double) units * 3.84 + 19.8, (double) units * 2.26 + 18.2, (double) units * 3.56 + 29.1);
        score += (long) crewDutyHoursCargoGateAssignmentStandRes;
        String routeCargoGateAssignmentWeatherLadderRes = VTSCargoGateAssignmentPolicy.routeCargoGateAssignmentWeatherLadder(units * 4L + 19L, units * 9L + 8L);
        notes = notes + ("," + routeCargoGateAssignmentWeatherLadderRes);
        String severityCargoGateAssignmentTailRes = VTSCargoGateAssignmentAuditHook.severityCargoGateAssignmentTail(caseId + "-b", units * 8L + 24L, units * 2L + 9L);
        notes = notes + ("|" + severityCargoGateAssignmentTailRes);
        String judgeCargoGateAssignmentSectorLadderRes = VTSCargoGateAssignmentPolicy.judgeCargoGateAssignmentSectorLadder(units * 4L + 26L, units * 1L + 20L);
        notes = notes + ("/" + judgeCargoGateAssignmentSectorLadderRes);
        double takeoffMassKgCargoGateAssignmentRadarRes = VTSCargoGateAssignmentCalc.takeoffMassKgCargoGateAssignmentRadar((double) units * 3.36 + 18.0, (double) units * 3.55 + 26.4, (double) units * 2.0 + 10.5, (double) units * 2.82 + 25.9);
        score += (long) takeoffMassKgCargoGateAssignmentRadarRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoGateAssignmentKioskRes = VTSCargoGateAssignmentCalc.turnBufferMinCargoGateAssignmentKiosk((double) units * 1.12 + 6.4, (double) units * 1.1 + 25.8, (double) units * 1.35 + 15.2, (double) units * 3.75 + 12.4);
        score += (long) turnBufferMinCargoGateAssignmentKioskRes;
        long screenCargoGateAssignmentTaxiErrorsRes = VTSCargoGateAssignmentValidator.screenCargoGateAssignmentTaxiErrors(1858L, 2371L);
        score += screenCargoGateAssignmentTaxiErrorsRes;
        long trimmedAverageCargoGateAssignmentRes = VTSCargoGateAssignment.trimmedAverageCargoGateAssignment(new ArrayList<>(List.of(32L, 15L, 50L)), new ArrayList<>(List.of(43L, 57L, 86L)));
        score += trimmedAverageCargoGateAssignmentRes;
        String exportCargoGateAssignmentApronRes = VTSCargoGateAssignmentMapper.exportCargoGateAssignmentApron(units * 3L + 9L, "B2");
        notes = notes + ("/" + exportCargoGateAssignmentApronRes);
        long receiveCargoGateAssignmentConnectAmountRes = VTSCargoGateAssignmentHandler.receiveCargoGateAssignmentConnectAmount("confirm", 2450L, 2417L);
        score += receiveCargoGateAssignmentConnectAmountRes;
        double bagExcessFeeCargoGateAssignmentRampRes = VTSCargoGateAssignmentCalc.bagExcessFeeCargoGateAssignmentRamp((double) units * 0.53 + 29.2, (double) units * 3.46 + 29.6, (double) units * 1.12 + 10.6, (double) units * 1.98 + 29.6);
        score += (long) bagExcessFeeCargoGateAssignmentRampRes;
        long respondCargoGateAssignmentDispatchAmountRes = VTSCargoGateAssignmentHandler.respondCargoGateAssignmentDispatchAmount("unknown", units * 8L + 7L, units * 9L + 25L);
        score += respondCargoGateAssignmentDispatchAmountRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoGateAssignmentStandMaskRes = VTSCargoGateAssignmentValidator.inspectCargoGateAssignmentStandMask(480L, 530L);
        score += inspectCargoGateAssignmentStandMaskRes;
        List<Long> tallyBandsCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentJob.tallyBandsCargoGateAssignmentDispatch(new ArrayList<>(List.of(units * 2L + 24L, units * 2L + 24L, units * 5L + 25L, units * 2L + 37L, units * 6L + 7L)));
        score += tallyBandsCargoGateAssignmentDispatchRes.size();
        String decideCargoGateAssignmentPalletRes = VTSCargoGateAssignmentPolicy.decideCargoGateAssignmentPallet(units * 3L + 11L, units * 9L + 32L, units * 7L + 2L);
        notes = notes + ("|" + decideCargoGateAssignmentPalletRes);
        String wrapCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentAdapter.wrapCargoGateAssignmentDispatch("CABIN", 474L);
        notes = notes + (";" + wrapCargoGateAssignmentDispatchRes);
        double reserveFuelKgCargoGateAssignmentCargoRes = VTSCargoGateAssignmentCalc.reserveFuelKgCargoGateAssignmentCargo((double) units * 1.27 + 19.7, (double) units * 0.82 + 17.8, (double) units * 2.95 + 19.6);
        score += (long) reserveFuelKgCargoGateAssignmentCargoRes;
        long absorbCargoGateAssignmentPushbackWeightRes = VTSCargoGateAssignmentHandler.absorbCargoGateAssignmentPushbackWeight("swap", 2503L, 62L);
        score += absorbCargoGateAssignmentPushbackWeightRes;
        long receiveCargoGateAssignmentMealAmountRes = VTSCargoGateAssignmentHandler.receiveCargoGateAssignmentMealAmount("confirm", 2944L, 955L);
        score += receiveCargoGateAssignmentMealAmountRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCargoGateAssignmentSlotAmountRes = VTSCargoGateAssignmentHandler.absorbCargoGateAssignmentSlotAmount("kiosk", 495L, 2903L);
        score += absorbCargoGateAssignmentSlotAmountRes;
        boolean isEligibleCargoGateAssignmentRes = VTSCargoGateAssignment.isEligibleCargoGateAssignment(1096L, 397L, 1210L);
        if (isEligibleCargoGateAssignmentRes) score += 1L;
        boolean inspectCargoGateAssignmentGateOkRes = VTSCargoGateAssignmentValidator.inspectCargoGateAssignmentGateOk(units * 9L + 9L, units * 7L + 18L);
        if (inspectCargoGateAssignmentGateOkRes) score += 3L;
        String gradeCargoGateAssignmentDispatchScoreRes = VTSCargoGateAssignmentPolicy.gradeCargoGateAssignmentDispatchScore(1947L, 23L, 620L);
        notes = notes + ("," + gradeCargoGateAssignmentDispatchScoreRes);
        double bagExcessFeeCargoGateAssignmentTailRes = VTSCargoGateAssignmentCalc.bagExcessFeeCargoGateAssignmentTail((double) units * 2.84 + 24.6, (double) units * 3.85 + 13.8, (double) units * 2.09 + 28.4, (double) units * 3.04 + 2.7);
        score += (long) bagExcessFeeCargoGateAssignmentTailRes;
        long envelopeSumCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentAdapter.envelopeSumCargoGateAssignmentDispatch(new ArrayList<>(List.of(units * 5L + 10L, units * 2L + 9L, units * 9L + 25L)));
        score += envelopeSumCargoGateAssignmentDispatchRes;
        String hysteresisCargoGateAssignmentRes = VTSCargoGateAssignment.hysteresisCargoGateAssignment(1199L, "agent");
        notes = notes + ("/" + hysteresisCargoGateAssignmentRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoGateAssignmentUpgradeRes = VTSCargoGateAssignmentAuditHook.stampCargoGateAssignmentUpgrade("ops", "batch", 2904L, 2342L);
        notes = notes + (";" + stampCargoGateAssignmentUpgradeRes);
        long cappedAverageCargoGateAssignmentRes = VTSCargoGateAssignment.cappedAverageCargoGateAssignment(new ArrayList<>(List.of(26L, 68L, 45L)), new ArrayList<>(List.of(75L, 64L, 3L)));
        score += cappedAverageCargoGateAssignmentRes;
        long longestStreakCargoGateAssignmentCabinRes = VTSCargoGateAssignmentJob.longestStreakCargoGateAssignmentCabin(new ArrayList<>(List.of(19L, 53L, 85L, 11L)), 2922L);
        score += longestStreakCargoGateAssignmentCabinRes;
        boolean withinLimitCargoGateAssignmentRes = VTSCargoGateAssignment.withinLimitCargoGateAssignment((double) units * 2.14 + 12.6, (double) units * 1.51 + 23.2, (double) units * 2.87 + 8.9);
        if (withinLimitCargoGateAssignmentRes) score += 7L;
        long missedRunsCargoGateAssignmentLoadRes = VTSCargoGateAssignmentSchedule.missedRunsCargoGateAssignmentLoad(units * 6L + 4L, units * 8L + 35L);
        score += missedRunsCargoGateAssignmentLoadRes;
        long runningBalanceCargoGateAssignmentDeiceRes = VTSCargoGateAssignmentJob.runningBalanceCargoGateAssignmentDeice(new ArrayList<>(List.of(62L, 62L, 86L)), 90L);
        score += runningBalanceCargoGateAssignmentDeiceRes;
        String viewCargoGateAssignmentConnectRes = VTSCargoGateAssignmentMapper.viewCargoGateAssignmentConnect(units * 3L + 30L, "B2");
        notes = notes + (";" + viewCargoGateAssignmentConnectRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCargoGateAssignmentRes = VTSCargoGateAssignment.stateOfServiceCargoGateAssignment(units * 5L + 35L, units * 6L + 25L);
        notes = notes + ("/" + stateOfServiceCargoGateAssignmentRes);
        long apportionCargoGateAssignmentRes = VTSCargoGateAssignment.apportionCargoGateAssignment(1573L, 2781L, 2823L);
        score += apportionCargoGateAssignmentRes;
        long discountCargoGateAssignmentRes = VTSCargoGateAssignment.discountCargoGateAssignment(units * 2L + 1L, units * 1L + 11L, (units % 2L) == 0L);
        score += discountCargoGateAssignmentRes;
        String inspectCargoGateAssignmentHangarVerdictRes = VTSCargoGateAssignmentValidator.inspectCargoGateAssignmentHangarVerdict(units * 5L + 38L, units * 4L + 26L);
        notes = notes + ("/" + inspectCargoGateAssignmentHangarVerdictRes);
        double takeoffMassKgCargoGateAssignmentTailRes = VTSCargoGateAssignmentCalc.takeoffMassKgCargoGateAssignmentTail((double) units * 0.88 + 4.2, (double) units * 2.94 + 13.8, (double) units * 1.11 + 26.0, (double) units * 2.64 + 6.6);
        score += (long) takeoffMassKgCargoGateAssignmentTailRes;
        String wrapCargoGateAssignmentCrewRes = VTSCargoGateAssignmentAdapter.wrapCargoGateAssignmentCrew("??", 59L);
        notes = notes + ("," + wrapCargoGateAssignmentCrewRes);
        double takeoffMassKgCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentCalc.takeoffMassKgCargoGateAssignmentDispatch((double) units * 2.29 + 1.3, (double) units * 0.76 + 28.8, (double) units * 2.02 + 6.6, (double) units * 1.64 + 11.9);
        score += (long) takeoffMassKgCargoGateAssignmentDispatchRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long countOverCargoGateAssignmentRes = VTSCargoGateAssignment.countOverCargoGateAssignment(new ArrayList<>(List.of(units * 7L + 19L, units * 9L + 10L, units * 7L + 29L)), units * 1L + 37L);
        score += countOverCargoGateAssignmentRes;
        long escalateCargoGateAssignmentRes = VTSCargoGateAssignment.escalateCargoGateAssignment(899L, 2585L);
        score += escalateCargoGateAssignmentRes;
        String calendarCargoGateAssignmentRes = VTSCargoGateAssignment.calendarCargoGateAssignment(679L, 2L);
        notes = notes + (";" + calendarCargoGateAssignmentRes);
        String checkpointCargoGateAssignmentMileageRes = VTSCargoGateAssignmentAuditHook.checkpointCargoGateAssignmentMileage("batch", 467L);
        notes = notes + ("/" + checkpointCargoGateAssignmentMileageRes);
        long longestStreakCargoGateAssignmentHangarRes = VTSCargoGateAssignmentJob.longestStreakCargoGateAssignmentHangar(new ArrayList<>(List.of(units * 2L + 22L, units * 6L + 35L, units * 8L + 21L, units * 1L + 30L)), units * 9L + 34L);
        score += longestStreakCargoGateAssignmentHangarRes;
        long decodeCargoGateAssignmentSlotRes = VTSCargoGateAssignmentAdapter.decodeCargoGateAssignmentSlot("BLOCK");
        score += decodeCargoGateAssignmentSlotRes;
        String severityCargoGateAssignmentHangarRes = VTSCargoGateAssignmentAuditHook.severityCargoGateAssignmentHangar("desk", 1897L, 523L);
        notes = notes + ("|" + severityCargoGateAssignmentHangarRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoGateAssignmentBagRes = VTSCargoGateAssignmentAuditHook.checkpointCargoGateAssignmentBag("ops", 1862L);
        notes = notes + ("," + checkpointCargoGateAssignmentBagRes);
        long nextOpenDayCargoGateAssignmentDispatchRes = VTSCargoGateAssignmentSchedule.nextOpenDayCargoGateAssignmentDispatch(units * 1L + 10L, new ArrayList<>(List.of(units * 7L + 24L, units * 8L + 29L, units * 9L + 24L)));
        score += nextOpenDayCargoGateAssignmentDispatchRes;
        long tallyCargoGateAssignmentFareRatioRes = VTSCargoGateAssignment.tallyCargoGateAssignmentFareRatio(1007L);
        score += tallyCargoGateAssignmentFareRatioRes;
        double crewDutyHoursCargoGateAssignmentWeatherRes = VTSCargoGateAssignmentCalc.crewDutyHoursCargoGateAssignmentWeather((double) units * 1.69 + 28.0, (double) units * 1.86 + 18.5, (double) units * 2.17 + 26.3);
        score += (long) crewDutyHoursCargoGateAssignmentWeatherRes;
        long forecastCargoGateAssignmentRecentRes = VTSCargoGateAssignment.forecastCargoGateAssignmentRecent(new ArrayList<>(List.of(81L, 41L, 71L, 31L, 26L)));
        score += forecastCargoGateAssignmentRecentRes;
        double deiceFluidLitresCargoGateAssignmentPaxRes = VTSCargoGateAssignmentCalc.deiceFluidLitresCargoGateAssignmentPax((double) units * 2.72 + 24.6, (double) units * 2.29 + 2.0, (double) units * 3.19 + 21.2);
        score += (long) deiceFluidLitresCargoGateAssignmentPaxRes;
        String decideCargoGateAssignmentUpgradeMemberRes = VTSCargoGateAssignmentPolicy.decideCargoGateAssignmentUpgradeMember(units * 2L + 4L, units * 9L + 12L, (units % 2L) == 1L);
        notes = notes + ("|" + decideCargoGateAssignmentUpgradeMemberRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoGateAssignment review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeCargoGateAssignmentFillRes = VTSCargoGateAssignment.gaugeCargoGateAssignmentFill(1285L, 726L);
        notes = notes + ("/" + gaugeCargoGateAssignmentFillRes);
        String judgeCargoGateAssignmentFareMemberRes = VTSCargoGateAssignmentPolicy.judgeCargoGateAssignmentFareMember(units * 1L + 32L, units * 7L + 39L, (units % 2L) == 1L);
        notes = notes + ("|" + judgeCargoGateAssignmentFareMemberRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoGateAssignment(String caseId, long units) {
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
