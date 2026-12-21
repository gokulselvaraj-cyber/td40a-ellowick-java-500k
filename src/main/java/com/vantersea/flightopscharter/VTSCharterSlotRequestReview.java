package com.vantersea.flightopscharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterSlotRequest: runs every rule and layer of the entity in steps. */
public final class VTSCharterSlotRequestReview {
    private VTSCharterSlotRequestReview() {}

    // CharterSlotRequest review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterSlotRequestCrewRes = VTSCharterSlotRequestJob.excessCharterSlotRequestCrew(new ArrayList<>(List.of(units * 2L + 12L, units * 3L + 28L, units * 4L + 20L, units * 8L + 16L, units * 2L + 3L)), units * 3L + 30L);
        score += excessCharterSlotRequestCrewRes;
        List<Long> chunkByLoadCharterSlotRequestCabinRes = VTSCharterSlotRequestJob.chunkByLoadCharterSlotRequestCabin(new ArrayList<>(List.of(55L, 75L, 83L, 8L)), 933L);
        score += chunkByLoadCharterSlotRequestCabinRes.size();
        String stampCharterSlotRequestBagRes = VTSCharterSlotRequestAuditHook.stampCharterSlotRequestBag("batch", "ops", 1543L, 2057L);
        notes = notes + ("," + stampCharterSlotRequestBagRes);
        long penaltyCharterSlotRequestDelayRes = VTSCharterSlotRequest.penaltyCharterSlotRequestDelay(units * 2L + 7L, units * 9L + 30L);
        score += penaltyCharterSlotRequestDelayRes;
        long netDifferenceCharterSlotRequestRes = VTSCharterSlotRequest.netDifferenceCharterSlotRequest(new ArrayList<>(List.of(47L, 76L, 43L)), new ArrayList<>(List.of(39L, 41L, 9L, 4L)), 2529L);
        score += netDifferenceCharterSlotRequestRes;
        String vetCharterSlotRequestUpliftVerdictRes = VTSCharterSlotRequestValidator.vetCharterSlotRequestUpliftVerdict(units * 9L + 38L, units * 4L + 19L);
        notes = notes + ("," + vetCharterSlotRequestUpliftVerdictRes);
        long spreadOfCharterSlotRequestBeltRes = VTSCharterSlotRequestJob.spreadOfCharterSlotRequestBelt(new ArrayList<>(List.of(units * 9L + 20L, units * 1L + 18L, units * 5L + 37L)));
        score += spreadOfCharterSlotRequestBeltRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterSlotRequestLoungeRes = VTSCharterSlotRequestJob.chunkByLoadCharterSlotRequestLounge(new ArrayList<>(List.of(units * 3L + 25L, units * 2L + 33L, units * 3L + 14L, units * 1L + 11L)), units * 6L + 9L);
        score += chunkByLoadCharterSlotRequestLoungeRes.size();
        boolean vetCharterSlotRequestBoardingOkRes = VTSCharterSlotRequestValidator.vetCharterSlotRequestBoardingOk(2584L, 841L);
        if (vetCharterSlotRequestBoardingOkRes) score += 4L;
        double tripFuelKgCharterSlotRequestConnectRes = VTSCharterSlotRequestCalc.tripFuelKgCharterSlotRequestConnect((double) units * 1.01 + 8.4, (double) units * 0.52 + 4.2, (double) units * 3.15 + 17.2, (double) units * 0.51 + 2.2);
        score += (long) tripFuelKgCharterSlotRequestConnectRes;
        double turnBufferMinCharterSlotRequestApronRes = VTSCharterSlotRequestCalc.turnBufferMinCharterSlotRequestApron((double) units * 0.86 + 25.7, (double) units * 1.0 + 21.1, (double) units * 2.3 + 5.1, (double) units * 2.16 + 2.4);
        score += (long) turnBufferMinCharterSlotRequestApronRes;
        String exportCharterSlotRequestFuelRes = VTSCharterSlotRequestMapper.exportCharterSlotRequestFuel("", units * 3L + 21L);
        notes = notes + (";" + exportCharterSlotRequestFuelRes);
        double yieldPerMileCharterSlotRequestGateRes = VTSCharterSlotRequestCalc.yieldPerMileCharterSlotRequestGate((double) units * 2.03 + 26.7, (double) units * 2.11 + 5.4);
        score += (long) yieldPerMileCharterSlotRequestGateRes;
        String windowNowCharterSlotRequestTailRes = VTSCharterSlotRequestSchedule.windowNowCharterSlotRequestTail(units * 9L + 17L, units * 5L + 14L);
        notes = notes + ("|" + windowNowCharterSlotRequestTailRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterSlotRequestUpliftErrorsRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestUpliftErrors(1121L, 2255L);
        score += checkCharterSlotRequestUpliftErrorsRes;
        String labelCharterSlotRequestTaxiRes = VTSCharterSlotRequestMapper.labelCharterSlotRequestTaxi("B2", units * 5L + 7L);
        notes = notes + ("," + labelCharterSlotRequestTaxiRes);
        String labelCharterSlotRequestHoldRes = VTSCharterSlotRequestMapper.labelCharterSlotRequestHold("B2", units * 3L + 11L);
        notes = notes + ("|" + labelCharterSlotRequestHoldRes);
        boolean isDueCharterSlotRequestBoardingRes = VTSCharterSlotRequestSchedule.isDueCharterSlotRequestBoarding(1212L, 2760L, 456L);
        if (isDueCharterSlotRequestBoardingRes) score += 4L;
        long apportionCharterSlotRequestRes = VTSCharterSlotRequest.apportionCharterSlotRequest(1208L, 476L, 626L);
        score += apportionCharterSlotRequestRes;
        String respondCharterSlotRequestBlockStrictRes = VTSCharterSlotRequestHandler.respondCharterSlotRequestBlockStrict("reroute", 1154L, 16L);
        notes = notes + (";" + respondCharterSlotRequestBlockStrictRes);
        String gradeCharterSlotRequestCargoLadderRes = VTSCharterSlotRequestPolicy.gradeCharterSlotRequestCargoLadder(986L, 2464L);
        notes = notes + ("|" + gradeCharterSlotRequestCargoLadderRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCharterSlotRequestRes = VTSCharterSlotRequest.escalateCharterSlotRequest(722L, 692L);
        score += escalateCharterSlotRequestRes;
        long batchCountCharterSlotRequestRadarRes = VTSCharterSlotRequestJob.batchCountCharterSlotRequestRadar(new ArrayList<>(List.of(27L, 43L, 25L)), 2374L);
        score += batchCountCharterSlotRequestRadarRes;
        long excessCharterSlotRequestBoardingRes = VTSCharterSlotRequestJob.excessCharterSlotRequestBoarding(new ArrayList<>(List.of(units * 9L + 18L, units * 7L + 22L, units * 7L + 11L, units * 3L + 8L, units * 4L + 14L)), units * 6L + 37L);
        score += excessCharterSlotRequestBoardingRes;
        long overflowCostCharterSlotRequestRes = VTSCharterSlotRequest.overflowCostCharterSlotRequest(2718L, 842L);
        score += overflowCostCharterSlotRequestRes;
        String rateCharterSlotRequestPalletMemberRes = VTSCharterSlotRequestPolicy.rateCharterSlotRequestPalletMember(1795L, 1365L, true);
        notes = notes + ("/" + rateCharterSlotRequestPalletMemberRes);
        long bucketCharterSlotRequestRes = VTSCharterSlotRequest.bucketCharterSlotRequest(1535L, 805L);
        score += bucketCharterSlotRequestRes;
        long reactCharterSlotRequestTailAmountRes = VTSCharterSlotRequestHandler.reactCharterSlotRequestTailAmount("pax", 2472L, 2672L);
        score += reactCharterSlotRequestTailAmountRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSlotRequestGalleyScoreRes = VTSCharterSlotRequestPolicy.classifyCharterSlotRequestGalleyScore(110L, 2975L, 2330L);
        notes = notes + ("/" + classifyCharterSlotRequestGalleyScoreRes);
        String classifyCharterSlotRequestSectorLadderRes = VTSCharterSlotRequestPolicy.classifyCharterSlotRequestSectorLadder(units * 2L + 16L, units * 1L + 40L);
        notes = notes + ("/" + classifyCharterSlotRequestSectorLadderRes);
        String wrapCharterSlotRequestCouponBoardingRes = VTSCharterSlotRequestAdapter.wrapCharterSlotRequestCouponBoarding("MILEAGE", 2840L);
        notes = notes + ("," + wrapCharterSlotRequestCouponBoardingRes);
        String wrapCharterSlotRequestCargoRes = VTSCharterSlotRequestAdapter.wrapCharterSlotRequestCargo("BAG", units * 5L + 13L);
        notes = notes + ("/" + wrapCharterSlotRequestCargoRes);
        long nextOpenDayCharterSlotRequestBagRes = VTSCharterSlotRequestSchedule.nextOpenDayCharterSlotRequestBag(2067L, new ArrayList<>(List.of(30L, 73L, 2L, 50L, 60L)));
        score += nextOpenDayCharterSlotRequestBagRes;
        long parityCharterSlotRequestRes = VTSCharterSlotRequest.parityCharterSlotRequest(2318L);
        score += parityCharterSlotRequestRes;
        double reserveFuelKgCharterSlotRequestConnectRes = VTSCharterSlotRequestCalc.reserveFuelKgCharterSlotRequestConnect((double) units * 1.69 + 4.5, (double) units * 3.23 + 19.9, (double) units * 1.58 + 17.8);
        score += (long) reserveFuelKgCharterSlotRequestConnectRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterSlotRequestHoldWeightRes = VTSCharterSlotRequestHandler.reactCharterSlotRequestHoldWeight("grant", units * 8L + 25L, units * 6L + 39L);
        score += reactCharterSlotRequestHoldWeightRes;
        boolean canProcessCharterSlotRequestRes = VTSCharterSlotRequest.canProcessCharterSlotRequest(2176L, 735L, 1826L);
        if (canProcessCharterSlotRequestRes) score += 5L;
        String stampCharterSlotRequestRes = VTSCharterSlotRequest.stampCharterSlotRequest(caseId + "-a", caseId + "-b", units * 4L + 13L, units * 4L + 17L);
        notes = notes + ("|" + stampCharterSlotRequestRes);
        double takeoffMassKgCharterSlotRequestDispatchRes = VTSCharterSlotRequestCalc.takeoffMassKgCharterSlotRequestDispatch((double) units * 1.61 + 4.2, (double) units * 0.87 + 16.6, (double) units * 2.31 + 1.4, (double) units * 0.62 + 9.8);
        score += (long) takeoffMassKgCharterSlotRequestDispatchRes;
        List<Long> spreadCharterSlotRequestRes = VTSCharterSlotRequest.spreadCharterSlotRequest(1383L, new ArrayList<>(List.of(51L, 77L, 70L)));
        score += spreadCharterSlotRequestRes.size();
        long reconcileCharterSlotRequestRes = VTSCharterSlotRequest.reconcileCharterSlotRequest(new ArrayList<>(List.of(5L, 63L, 63L, 1L, 52L)), new ArrayList<>(List.of(20L, 68L, 85L)), 997L);
        score += reconcileCharterSlotRequestRes;
        long envelopeSumCharterSlotRequestDispatchRes = VTSCharterSlotRequestAdapter.envelopeSumCharterSlotRequestDispatch(new ArrayList<>(List.of(units * 1L + 7L, units * 3L + 29L, units * 7L + 32L, units * 1L + 27L, units * 4L + 6L)));
        score += envelopeSumCharterSlotRequestDispatchRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterSlotRequestBlockRes = VTSCharterSlotRequestSchedule.missedRunsCharterSlotRequestBlock(2744L, 2490L);
        score += missedRunsCharterSlotRequestBlockRes;
        long sampledSumCharterSlotRequestTowRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestTow(new ArrayList<>(List.of(units * 9L + 4L, units * 4L + 39L, units * 1L + 17L, units * 8L + 5L)));
        score += sampledSumCharterSlotRequestTowRes;
        String negotiateCharterSlotRequestKioskRes = VTSCharterSlotRequestAdapter.negotiateCharterSlotRequestKiosk(1311L, "BELT");
        notes = notes + ("," + negotiateCharterSlotRequestKioskRes);
        String rateCharterSlotRequestTowMemberRes = VTSCharterSlotRequestPolicy.rateCharterSlotRequestTowMember(2975L, 1272L, false);
        notes = notes + ("," + rateCharterSlotRequestTowMemberRes);
        long longestStreakCharterSlotRequestRadarRes = VTSCharterSlotRequestJob.longestStreakCharterSlotRequestRadar(new ArrayList<>(List.of(76L, 67L, 50L, 82L)), 1312L);
        score += longestStreakCharterSlotRequestRadarRes;
        long vetCharterSlotRequestLoadErrorsRes = VTSCharterSlotRequestValidator.vetCharterSlotRequestLoadErrors(units * 5L + 38L, units * 8L + 28L);
        score += vetCharterSlotRequestLoadErrorsRes;
        long bandIndexCharterSlotRequestRes = VTSCharterSlotRequest.bandIndexCharterSlotRequest(units * 7L + 26L, new ArrayList<>(List.of(units * 7L + 39L, units * 2L + 21L, units * 3L + 29L, units * 5L + 1L, units * 7L + 29L)));
        score += bandIndexCharterSlotRequestRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSlotRequestWeatherRes = VTSCharterSlotRequestPolicy.classifyCharterSlotRequestWeather(units * 1L + 31L, units * 7L + 5L, units * 1L + 16L);
        notes = notes + ("/" + classifyCharterSlotRequestWeatherRes);
        long sampledSumCharterSlotRequestBagRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestBag(new ArrayList<>(List.of(units * 8L + 38L, units * 6L + 9L, units * 1L + 33L)));
        score += sampledSumCharterSlotRequestBagRes;
        long envelopeSumCharterSlotRequestDispatchWeatherRes = VTSCharterSlotRequestAdapter.envelopeSumCharterSlotRequestDispatchWeather(new ArrayList<>(List.of(58L, 73L, 79L, 21L)));
        score += envelopeSumCharterSlotRequestDispatchWeatherRes;
        String rateCharterSlotRequestGalleyRes = VTSCharterSlotRequestPolicy.rateCharterSlotRequestGalley(1022L, 12L, 1086L);
        notes = notes + ("|" + rateCharterSlotRequestGalleyRes);
        String wrapCharterSlotRequestCouponRes = VTSCharterSlotRequestAdapter.wrapCharterSlotRequestCoupon("??", 759L);
        notes = notes + ("/" + wrapCharterSlotRequestCouponRes);
        long collapseRepeatsCharterSlotRequestBlockRes = VTSCharterSlotRequestJob.collapseRepeatsCharterSlotRequestBlock(new ArrayList<>(List.of(units * 8L + 30L, units * 9L + 33L, units * 7L + 13L, units * 5L + 40L)));
        score += collapseRepeatsCharterSlotRequestBlockRes;
        double ancillaryShareCharterSlotRequestStandRes = VTSCharterSlotRequestCalc.ancillaryShareCharterSlotRequestStand((double) units * 3.53 + 14.8, (double) units * 3.17 + 2.7);
        score += (long) ancillaryShareCharterSlotRequestStandRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterSlotRequestRampRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestRamp(new ArrayList<>(List.of(80L, 18L, 58L)));
        score += sampledSumCharterSlotRequestRampRes;
        double reserveFuelKgCharterSlotRequestDispatchRes = VTSCharterSlotRequestCalc.reserveFuelKgCharterSlotRequestDispatch((double) units * 1.21 + 21.5, (double) units * 0.72 + 22.1, (double) units * 3.41 + 18.7);
        score += (long) reserveFuelKgCharterSlotRequestDispatchRes;
        long countOverCharterSlotRequestRes = VTSCharterSlotRequest.countOverCharterSlotRequest(new ArrayList<>(List.of(units * 6L + 5L, units * 3L + 32L, units * 9L + 39L, units * 6L + 11L)), units * 1L + 17L);
        score += countOverCharterSlotRequestRes;
        long discountCharterSlotRequestRes = VTSCharterSlotRequest.discountCharterSlotRequest(617L, 1843L, true);
        score += discountCharterSlotRequestRes;
        long sampledSumCharterSlotRequestCouponRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestCoupon(new ArrayList<>(List.of(units * 8L + 1L, units * 8L + 17L, units * 9L + 10L, units * 1L + 5L, units * 5L + 22L)));
        score += sampledSumCharterSlotRequestCouponRes;
        String checkCharterSlotRequestLoadNotesRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestLoadNotes(units * 6L + 20L, units * 6L + 23L);
        notes = notes + (";" + checkCharterSlotRequestLoadNotesRes);
        String viewCharterSlotRequestBoardingRes = VTSCharterSlotRequestMapper.viewCharterSlotRequestBoarding(units * 1L + 10L, "B2");
        notes = notes + ("," + viewCharterSlotRequestBoardingRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterSlotRequestDispatchRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestDispatch(95L, 253L);
        if (checkCharterSlotRequestDispatchRes) score += 8L;
        String labelCharterSlotRequestSlottingRes = VTSCharterSlotRequestMapper.labelCharterSlotRequestSlotting(units * 1L + 9L, "A1");
        notes = notes + ("/" + labelCharterSlotRequestSlottingRes);
        String auditCharterSlotRequestRes = VTSCharterSlotRequest.auditCharterSlotRequest(caseId + "-a", caseId + "-d", units * 2L + 27L, units * 3L + 21L);
        notes = notes + ("," + auditCharterSlotRequestRes);
        long weighCharterSlotRequestPriorityRes = VTSCharterSlotRequest.weighCharterSlotRequestPriority(units * 3L + 15L, units * 9L + 17L, units * 7L + 6L, (units % 2L) == 0L);
        score += weighCharterSlotRequestPriorityRes;
        boolean screenCharterSlotRequestCargoOkRes = VTSCharterSlotRequestValidator.screenCharterSlotRequestCargoOk(421L, 2814L);
        if (screenCharterSlotRequestCargoOkRes) score += 8L;
        boolean inspectCharterSlotRequestPushbackRes = VTSCharterSlotRequestValidator.inspectCharterSlotRequestPushback(171L, 762L);
        if (inspectCharterSlotRequestPushbackRes) score += 3L;
        boolean validateCharterSlotRequestPalletOkRes = VTSCharterSlotRequestValidator.validateCharterSlotRequestPalletOk(1355L, 2397L);
        if (validateCharterSlotRequestPalletOkRes) score += 7L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterSlotRequestCabinVerdictRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestCabinVerdict(units * 1L + 15L, units * 4L + 9L);
        notes = notes + ("," + checkCharterSlotRequestCabinVerdictRes);
        long receiveCharterSlotRequestPushbackAmountRes = VTSCharterSlotRequestHandler.receiveCharterSlotRequestPushbackAmount("grant", units * 7L + 38L, units * 6L + 39L);
        score += receiveCharterSlotRequestPushbackAmountRes;
        boolean screenCharterSlotRequestRadarOkRes = VTSCharterSlotRequestValidator.screenCharterSlotRequestRadarOk(units * 1L + 33L, units * 6L + 40L);
        if (screenCharterSlotRequestRadarOkRes) score += 7L;
        String labelCharterSlotRequestPaxRes = VTSCharterSlotRequestMapper.labelCharterSlotRequestPax("B2", units * 5L + 13L);
        notes = notes + ("|" + labelCharterSlotRequestPaxRes);
        long spreadOfCharterSlotRequestSlotRes = VTSCharterSlotRequestJob.spreadOfCharterSlotRequestSlot(new ArrayList<>(List.of(units * 7L + 32L, units * 1L + 11L, units * 2L + 31L, units * 6L + 28L)));
        score += spreadOfCharterSlotRequestSlotRes;
        List<Long> tallyBandsCharterSlotRequestPalletRes = VTSCharterSlotRequestJob.tallyBandsCharterSlotRequestPallet(new ArrayList<>(List.of(units * 2L + 40L, units * 5L + 13L, units * 7L + 23L, units * 8L + 1L, units * 9L + 14L)));
        score += tallyBandsCharterSlotRequestPalletRes.size();
        long modularCharterSlotRequestKeyRes = VTSCharterSlotRequest.modularCharterSlotRequestKey(2248L);
        score += modularCharterSlotRequestKeyRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterSlotRequestRes = VTSCharterSlotRequest.checkWindowCharterSlotRequest(1352L, 415L, 2031L);
        if (checkWindowCharterSlotRequestRes) score += 5L;
        List<Long> rationCharterSlotRequestRes = VTSCharterSlotRequest.rationCharterSlotRequest(new ArrayList<>(List.of(22L, 9L, 6L, 38L, 4L)), 449L);
        score += rationCharterSlotRequestRes.size();
        String classifyCharterSlotRequestManifestRes = VTSCharterSlotRequestPolicy.classifyCharterSlotRequestManifest(2827L, 2117L, 1470L);
        notes = notes + ("/" + classifyCharterSlotRequestManifestRes);
        String encodeCharterSlotRequestUpgradeRes = VTSCharterSlotRequestAdapter.encodeCharterSlotRequestUpgrade(1133L);
        notes = notes + ("/" + encodeCharterSlotRequestUpgradeRes);
        String gradeCharterSlotRequestBeltTreeRes = VTSCharterSlotRequestPolicy.gradeCharterSlotRequestBeltTree(1645L, 2267L, 1381L);
        notes = notes + ("/" + gradeCharterSlotRequestBeltTreeRes);
        String auditCharterSlotRequestConnectRes = VTSCharterSlotRequestAuditHook.auditCharterSlotRequestConnect("batch", "batch", 2244L, 1814L);
        notes = notes + (";" + auditCharterSlotRequestConnectRes);
        String digestCharterSlotRequestPaxRes = VTSCharterSlotRequestMapper.digestCharterSlotRequestPax(units * 2L + 7L, "A1");
        notes = notes + ("/" + digestCharterSlotRequestPaxRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCharterSlotRequestRes = VTSCharterSlotRequest.accrueLateCharterSlotRequest(54L, 27L);
        score += accrueLateCharterSlotRequestRes;
        String routeCharterSlotRequestDeiceTreeRes = VTSCharterSlotRequestPolicy.routeCharterSlotRequestDeiceTree(865L, 2004L, 1106L);
        notes = notes + (";" + routeCharterSlotRequestDeiceTreeRes);
        String windowNowCharterSlotRequestKioskRes = VTSCharterSlotRequestSchedule.windowNowCharterSlotRequestKiosk(units * 2L + 1L, units * 4L + 40L);
        notes = notes + ("," + windowNowCharterSlotRequestKioskRes);
        String judgeCharterSlotRequestUpliftMemberLoadRes = VTSCharterSlotRequestPolicy.judgeCharterSlotRequestUpliftMemberLoad(units * 6L + 17L, units * 3L + 29L, (units % 2L) == 1L);
        notes = notes + ("," + judgeCharterSlotRequestUpliftMemberLoadRes);
        String negotiateCharterSlotRequestTowRes = VTSCharterSlotRequestAdapter.negotiateCharterSlotRequestTow(2027L, "DRAFT");
        notes = notes + ("/" + negotiateCharterSlotRequestTowRes);
        String windowNowCharterSlotRequestPalletRes = VTSCharterSlotRequestSchedule.windowNowCharterSlotRequestPallet(units * 4L + 20L, units * 3L + 7L);
        notes = notes + (";" + windowNowCharterSlotRequestPalletRes);
        String windowNowCharterSlotRequestHoldRes = VTSCharterSlotRequestSchedule.windowNowCharterSlotRequestHold(units * 4L + 7L, units * 3L + 15L);
        notes = notes + (";" + windowNowCharterSlotRequestHoldRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long ladderCharterSlotRequestChargeRes = VTSCharterSlotRequest.ladderCharterSlotRequestCharge(211L, 761L);
        score += ladderCharterSlotRequestChargeRes;
        long decayedCharterSlotRequestBalanceRes = VTSCharterSlotRequest.decayedCharterSlotRequestBalance(530L, 2263L);
        score += decayedCharterSlotRequestBalanceRes;
        String decideCharterSlotRequestBlockRes = VTSCharterSlotRequestPolicy.decideCharterSlotRequestBlock(units * 3L + 22L, units * 4L + 14L, units * 1L + 18L);
        notes = notes + ("|" + decideCharterSlotRequestBlockRes);
        String judgeCharterSlotRequestUpliftMemberRes = VTSCharterSlotRequestPolicy.judgeCharterSlotRequestUpliftMember(units * 5L + 38L, units * 7L + 37L, (units % 2L) == 0L);
        notes = notes + (";" + judgeCharterSlotRequestUpliftMemberRes);
        long headroomCharterSlotRequestRes = VTSCharterSlotRequest.headroomCharterSlotRequest(2866L, 260L);
        score += headroomCharterSlotRequestRes;
        double bagExcessFeeCharterSlotRequestPaxRes = VTSCharterSlotRequestCalc.bagExcessFeeCharterSlotRequestPax((double) units * 1.18 + 6.7, (double) units * 1.04 + 28.6, (double) units * 1.35 + 2.4, (double) units * 2.59 + 14.4);
        score += (long) bagExcessFeeCharterSlotRequestPaxRes;
        boolean receiveCharterSlotRequestDispatchAcceptsRes = VTSCharterSlotRequestHandler.receiveCharterSlotRequestDispatchAccepts("grant", 2693L, 722L);
        if (receiveCharterSlotRequestDispatchAcceptsRes) score += 4L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterSlotRequestStandRes = VTSCharterSlotRequestAuditHook.trailCharterSlotRequestStand("agent", "desk", 652L, 2654L);
        notes = notes + (";" + trailCharterSlotRequestStandRes);
        long receiveCharterSlotRequestConnectWeightRes = VTSCharterSlotRequestHandler.receiveCharterSlotRequestConnectWeight("unknown", units * 7L + 28L, units * 9L + 1L);
        score += receiveCharterSlotRequestConnectWeightRes;
        long quoteCharterSlotRequestConnectWeightRes = VTSCharterSlotRequest.quoteCharterSlotRequestConnectWeight(units * 6L + 16L);
        score += quoteCharterSlotRequestConnectWeightRes;
        String hysteresisCharterSlotRequestRes = VTSCharterSlotRequest.hysteresisCharterSlotRequest(2239L, "ops");
        notes = notes + ("," + hysteresisCharterSlotRequestRes);
        String encodeCharterSlotRequestRerouteRes = VTSCharterSlotRequestAdapter.encodeCharterSlotRequestReroute(71L);
        notes = notes + ("," + encodeCharterSlotRequestRerouteRes);
        String severityCharterSlotRequestHoldRes = VTSCharterSlotRequestAuditHook.severityCharterSlotRequestHold(caseId + "-d", units * 1L + 23L, units * 4L + 2L);
        notes = notes + (";" + severityCharterSlotRequestHoldRes);
        long sampledSumCharterSlotRequestMileageBagRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestMileageBag(new ArrayList<>(List.of(units * 6L + 20L, units * 2L + 18L, units * 3L + 11L, units * 8L + 28L, units * 6L + 6L)));
        score += sampledSumCharterSlotRequestMileageBagRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterSlotRequestStandLadderRes = VTSCharterSlotRequestPolicy.rateCharterSlotRequestStandLadder(1701L, 2273L);
        notes = notes + (";" + rateCharterSlotRequestStandLadderRes);
        long unmatchedCharterSlotRequestRes = VTSCharterSlotRequest.unmatchedCharterSlotRequest(new ArrayList<>(List.of(units * 4L + 25L, units * 7L + 16L, units * 6L + 11L, units * 2L + 19L, units * 3L + 38L)), new ArrayList<>(List.of(units * 4L + 30L, units * 9L + 4L, units * 2L + 1L, units * 2L + 4L, units * 2L + 25L)), units * 6L + 12L);
        score += unmatchedCharterSlotRequestRes;
        String rateCharterSlotRequestDeiceTreeRes = VTSCharterSlotRequestPolicy.rateCharterSlotRequestDeiceTree(64L, 2234L, 1833L);
        notes = notes + ("/" + rateCharterSlotRequestDeiceTreeRes);
        String wrapCharterSlotRequestGateRes = VTSCharterSlotRequestAdapter.wrapCharterSlotRequestGate("WEATHER", 1835L);
        notes = notes + ("/" + wrapCharterSlotRequestGateRes);
        String viewCharterSlotRequestSlotRes = VTSCharterSlotRequestMapper.viewCharterSlotRequestSlot(units * 1L + 15L, "A1");
        notes = notes + ("|" + viewCharterSlotRequestSlotRes);
        String trailCharterSlotRequestDispatchRes = VTSCharterSlotRequestAuditHook.trailCharterSlotRequestDispatch(caseId + "-d", caseId + "-b", units * 2L + 11L, units * 7L + 3L);
        notes = notes + ("/" + trailCharterSlotRequestDispatchRes);
        long respondCharterSlotRequestRampWeightRes = VTSCharterSlotRequestHandler.respondCharterSlotRequestRampWeight("unknown", 306L, 504L);
        score += respondCharterSlotRequestRampWeightRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterSlotRequestPaxRes = VTSCharterSlotRequestAdapter.negotiateCharterSlotRequestPax(2083L, "TOW");
        notes = notes + (";" + negotiateCharterSlotRequestPaxRes);
        boolean isDueCharterSlotRequestManifestRes = VTSCharterSlotRequestSchedule.isDueCharterSlotRequestManifest(1179L, 1424L, 2561L);
        if (isDueCharterSlotRequestManifestRes) score += 9L;
        String digestCharterSlotRequestHangarRes = VTSCharterSlotRequestMapper.digestCharterSlotRequestHangar("A1", units * 8L + 20L);
        notes = notes + ("," + digestCharterSlotRequestHangarRes);
        long staggerCharterSlotRequestRes = VTSCharterSlotRequest.staggerCharterSlotRequest(2545L, 1582L, 2898L);
        score += staggerCharterSlotRequestRes;
        long splitCharterSlotRequestChargeRes = VTSCharterSlotRequest.splitCharterSlotRequestCharge(units * 7L + 3L, units * 2L + 28L, units * 8L + 20L);
        score += splitCharterSlotRequestChargeRes;
        double reserveFuelKgCharterSlotRequestCrewRes = VTSCharterSlotRequestCalc.reserveFuelKgCharterSlotRequestCrew((double) units * 0.75 + 27.9, (double) units * 0.96 + 29.3, (double) units * 3.76 + 15.7);
        score += (long) reserveFuelKgCharterSlotRequestCrewRes;
        long excessCharterSlotRequestBagRes = VTSCharterSlotRequestJob.excessCharterSlotRequestBag(new ArrayList<>(List.of(84L, 41L, 51L)), 1904L);
        score += excessCharterSlotRequestBagRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCharterSlotRequestDispatchRatioRes = VTSCharterSlotRequest.tallyCharterSlotRequestDispatchRatio(units * 8L + 25L);
        score += tallyCharterSlotRequestDispatchRatioRes;
        long screenCharterSlotRequestTailMaskRes = VTSCharterSlotRequestValidator.screenCharterSlotRequestTailMask(units * 6L + 13L, units * 4L + 5L);
        score += screenCharterSlotRequestTailMaskRes;
        String auditCharterSlotRequestApronRes = VTSCharterSlotRequestAuditHook.auditCharterSlotRequestApron("ops", "desk", 1008L, 1340L);
        notes = notes + ("|" + auditCharterSlotRequestApronRes);
        double yieldPerMileCharterSlotRequestRampRes = VTSCharterSlotRequestCalc.yieldPerMileCharterSlotRequestRamp((double) units * 3.98 + 25.3, (double) units * 2.95 + 15.5);
        score += (long) yieldPerMileCharterSlotRequestRampRes;
        long countSwitchesCharterSlotRequestRes = VTSCharterSlotRequest.countSwitchesCharterSlotRequest(new ArrayList<>(List.of(units * 2L + 26L, units * 7L + 23L, units * 3L + 18L, units * 7L + 20L)));
        score += countSwitchesCharterSlotRequestRes;
        boolean receiveCharterSlotRequestFareAcceptsRes = VTSCharterSlotRequestHandler.receiveCharterSlotRequestFareAccepts("unknown", units * 1L + 7L, units * 7L + 16L);
        if (receiveCharterSlotRequestFareAcceptsRes) score += 7L;
        String negotiateCharterSlotRequestConnectRes = VTSCharterSlotRequestAdapter.negotiateCharterSlotRequestConnect(1188L, "TURN");
        notes = notes + ("|" + negotiateCharterSlotRequestConnectRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeCharterSlotRequestFillRes = VTSCharterSlotRequest.gaugeCharterSlotRequestFill(units * 6L + 2L, units * 8L + 35L);
        notes = notes + ("|" + gaugeCharterSlotRequestFillRes);
        double reserveFuelKgCharterSlotRequestDispatchSlottingRes = VTSCharterSlotRequestCalc.reserveFuelKgCharterSlotRequestDispatchSlotting((double) units * 1.7 + 8.3, (double) units * 2.93 + 20.8, (double) units * 2.79 + 16.5);
        score += (long) reserveFuelKgCharterSlotRequestDispatchSlottingRes;
        String gradeCharterSlotRequestCargoMemberRes = VTSCharterSlotRequestPolicy.gradeCharterSlotRequestCargoMember(units * 9L + 20L, units * 2L + 38L, (units % 2L) == 0L);
        notes = notes + ("/" + gradeCharterSlotRequestCargoMemberRes);
        long vetCharterSlotRequestStandMaskRes = VTSCharterSlotRequestValidator.vetCharterSlotRequestStandMask(units * 7L + 9L, units * 5L + 3L);
        score += vetCharterSlotRequestStandMaskRes;
        long collapseRepeatsCharterSlotRequestBagRes = VTSCharterSlotRequestJob.collapseRepeatsCharterSlotRequestBag(new ArrayList<>(List.of(units * 5L + 9L, units * 1L + 8L, units * 9L + 29L)));
        score += collapseRepeatsCharterSlotRequestBagRes;
        double crewDutyHoursCharterSlotRequestHoldRes = VTSCharterSlotRequestCalc.crewDutyHoursCharterSlotRequestHold((double) units * 1.13 + 24.9, (double) units * 3.92 + 2.0, (double) units * 3.91 + 18.5);
        score += (long) crewDutyHoursCharterSlotRequestHoldRes;
        long grantCharterSlotRequestWithinRes = VTSCharterSlotRequest.grantCharterSlotRequestWithin(2682L, 2768L, 664L);
        score += grantCharterSlotRequestWithinRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterSlotRequestUpgradeRes = VTSCharterSlotRequestCalc.crewDutyHoursCharterSlotRequestUpgrade((double) units * 3.05 + 4.5, (double) units * 2.35 + 14.1, (double) units * 1.14 + 12.8);
        score += (long) crewDutyHoursCharterSlotRequestUpgradeRes;
        String encodeCharterSlotRequestHoldRes = VTSCharterSlotRequestAdapter.encodeCharterSlotRequestHold(units * 6L + 36L);
        notes = notes + (";" + encodeCharterSlotRequestHoldRes);
        String checkCharterSlotRequestTowVerdictRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestTowVerdict(units * 1L + 18L, units * 9L + 20L);
        notes = notes + ("|" + checkCharterSlotRequestTowVerdictRes);
        boolean vetCharterSlotRequestRampRes = VTSCharterSlotRequestValidator.vetCharterSlotRequestRamp(1715L, 2552L);
        if (vetCharterSlotRequestRampRes) score += 1L;
        long nextRunCharterSlotRequestUpgradeRes = VTSCharterSlotRequestSchedule.nextRunCharterSlotRequestUpgrade(1742L);
        score += nextRunCharterSlotRequestUpgradeRes;
        long spreadOfCharterSlotRequestDispatchRes = VTSCharterSlotRequestJob.spreadOfCharterSlotRequestDispatch(new ArrayList<>(List.of(units * 5L + 20L, units * 5L + 20L, units * 2L + 17L, units * 8L + 17L, units * 3L + 24L)));
        score += spreadOfCharterSlotRequestDispatchRes;
        String stampCharterSlotRequestPushbackRes = VTSCharterSlotRequestAuditHook.stampCharterSlotRequestPushback("ops", "desk", 1416L, 1342L);
        notes = notes + ("," + stampCharterSlotRequestPushbackRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterSlotRequestUpgradeRes = VTSCharterSlotRequestCalc.delayCompensationCharterSlotRequestUpgrade((double) units * 3.44 + 24.4, (double) units * 0.98 + 26.9, (double) units * 0.9 + 5.1, (double) units * 2.38 + 5.1, (double) units * 1.75 + 7.3);
        score += (long) delayCompensationCharterSlotRequestUpgradeRes;
        String wrapCharterSlotRequestSlottingRes = VTSCharterSlotRequestAdapter.wrapCharterSlotRequestSlotting("KIOSK", 1345L);
        notes = notes + ("|" + wrapCharterSlotRequestSlottingRes);
        boolean withinLimitCharterSlotRequestRes = VTSCharterSlotRequest.withinLimitCharterSlotRequest((double) units * 2.67 + 23.7, (double) units * 2.06 + 23.2, (double) units * 3.65 + 12.6);
        if (withinLimitCharterSlotRequestRes) score += 8L;
        String decideCharterSlotRequestGateLadderRes = VTSCharterSlotRequestPolicy.decideCharterSlotRequestGateLadder(units * 1L + 27L, units * 4L + 10L);
        notes = notes + ("|" + decideCharterSlotRequestGateLadderRes);
        long compoundCharterSlotRequestPenaltyRes = VTSCharterSlotRequest.compoundCharterSlotRequestPenalty(535L, 2220L);
        score += compoundCharterSlotRequestPenaltyRes;
        List<Long> apportionCharterSlotRequestLinesRes = VTSCharterSlotRequest.apportionCharterSlotRequestLines(2933L, new ArrayList<>(List.of(44L, 43L, 67L)));
        score += apportionCharterSlotRequestLinesRes.size();
        boolean isDueCharterSlotRequestCabinRes = VTSCharterSlotRequestSchedule.isDueCharterSlotRequestCabin(units * 8L + 27L, units * 6L + 40L, units * 4L + 10L);
        if (isDueCharterSlotRequestCabinRes) score += 2L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterSlotRequestPushbackRes = VTSCharterSlotRequestCalc.deiceFluidLitresCharterSlotRequestPushback((double) units * 2.1 + 18.0, (double) units * 1.72 + 19.4, (double) units * 1.12 + 19.8);
        score += (long) deiceFluidLitresCharterSlotRequestPushbackRes;
        boolean reactCharterSlotRequestManifestAcceptsRes = VTSCharterSlotRequestHandler.reactCharterSlotRequestManifestAccepts("submit", units * 8L + 26L, units * 7L + 2L);
        if (reactCharterSlotRequestManifestAcceptsRes) score += 4L;
        String severityCharterSlotRequestManifestRes = VTSCharterSlotRequestAuditHook.severityCharterSlotRequestManifest("ops", 530L, 2878L);
        notes = notes + ("|" + severityCharterSlotRequestManifestRes);
        long interpolateCharterSlotRequestRes = VTSCharterSlotRequest.interpolateCharterSlotRequest(1236L);
        score += interpolateCharterSlotRequestRes;
        long checkCharterSlotRequestLoungeMaskRes = VTSCharterSlotRequestValidator.checkCharterSlotRequestLoungeMask(units * 6L + 10L, units * 9L + 5L);
        score += checkCharterSlotRequestLoungeMaskRes;
        String reactCharterSlotRequestTowStrictRes = VTSCharterSlotRequestHandler.reactCharterSlotRequestTowStrict("taxi", 688L, 13L);
        notes = notes + ("/" + reactCharterSlotRequestTowStrictRes);
        long runningBalanceCharterSlotRequestStandRes = VTSCharterSlotRequestJob.runningBalanceCharterSlotRequestStand(new ArrayList<>(List.of(units * 4L + 16L, units * 2L + 31L, units * 5L + 1L, units * 9L + 13L)), units * 1L + 31L);
        score += runningBalanceCharterSlotRequestStandRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterSlotRequestSectorRes = VTSCharterSlotRequestCalc.turnBufferMinCharterSlotRequestSector((double) units * 1.62 + 13.5, (double) units * 2.98 + 24.2, (double) units * 0.7 + 21.0, (double) units * 0.78 + 28.0);
        score += (long) turnBufferMinCharterSlotRequestSectorRes;
        long sampledSumCharterSlotRequestMileageRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestMileage(new ArrayList<>(List.of(units * 1L + 29L, units * 2L + 35L, units * 1L + 12L)));
        score += sampledSumCharterSlotRequestMileageRes;
        double bagExcessFeeCharterSlotRequestGateRes = VTSCharterSlotRequestCalc.bagExcessFeeCharterSlotRequestGate((double) units * 1.34 + 11.5, (double) units * 2.9 + 7.8, (double) units * 3.76 + 6.1, (double) units * 0.8 + 16.7);
        score += (long) bagExcessFeeCharterSlotRequestGateRes;
        String viewCharterSlotRequestWeatherRes = VTSCharterSlotRequestMapper.viewCharterSlotRequestWeather(units * 4L + 1L, "A1");
        notes = notes + (";" + viewCharterSlotRequestWeatherRes);
        String classifyCharterSlotRequestLoadRes = VTSCharterSlotRequest.classifyCharterSlotRequestLoad((double) units * 1.33 + 8.1, (double) units * 1.14 + 23.8, (double) units * 0.95 + 27.3);
        notes = notes + ("," + classifyCharterSlotRequestLoadRes);
        long respondCharterSlotRequestBlockWeightRes = VTSCharterSlotRequestHandler.respondCharterSlotRequestBlockWeight("grant", 586L, 1364L);
        score += respondCharterSlotRequestBlockWeightRes;
        String respondCharterSlotRequestMileageStrictRes = VTSCharterSlotRequestHandler.respondCharterSlotRequestMileageStrict("stand", 200L, 19L);
        notes = notes + ("|" + respondCharterSlotRequestMileageStrictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCharterSlotRequestRes = VTSCharterSlotRequest.stateOfServiceCharterSlotRequest(units * 3L + 9L, units * 4L + 38L);
        notes = notes + ("|" + stateOfServiceCharterSlotRequestRes);
        long nextRunCharterSlotRequestStandRes = VTSCharterSlotRequestSchedule.nextRunCharterSlotRequestStand(698L);
        score += nextRunCharterSlotRequestStandRes;
        List<Long> tallyBandsCharterSlotRequestApronRes = VTSCharterSlotRequestJob.tallyBandsCharterSlotRequestApron(new ArrayList<>(List.of(73L, 22L, 47L, 47L, 63L)));
        score += tallyBandsCharterSlotRequestApronRes.size();
        String summaryCharterSlotRequestRadarRes = VTSCharterSlotRequestMapper.summaryCharterSlotRequestRadar(units * 3L + 34L, "B2");
        notes = notes + ("/" + summaryCharterSlotRequestRadarRes);
        String labelCharterSlotRequestConnectRes = VTSCharterSlotRequestMapper.labelCharterSlotRequestConnect("B2", units * 2L + 40L);
        notes = notes + ("," + labelCharterSlotRequestConnectRes);
        boolean isDueCharterSlotRequestMileageRes = VTSCharterSlotRequestSchedule.isDueCharterSlotRequestMileage(units * 2L + 13L, units * 8L + 28L, units * 9L + 14L);
        if (isDueCharterSlotRequestMileageRes) score += 4L;
        String absorbCharterSlotRequestGateRes = VTSCharterSlotRequestHandler.absorbCharterSlotRequestGate("unknown", units * 9L + 33L);
        notes = notes + ("/" + absorbCharterSlotRequestGateRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterSlotRequest review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterSlotRequestUpgradeRes = VTSCharterSlotRequestJob.sampledSumCharterSlotRequestUpgrade(new ArrayList<>(List.of(units * 2L + 27L, units * 2L + 15L, units * 4L + 11L, units * 2L + 14L, units * 8L + 33L)));
        score += sampledSumCharterSlotRequestUpgradeRes;
        String receiveCharterSlotRequestFareRes = VTSCharterSlotRequestHandler.receiveCharterSlotRequestFare("grant", units * 5L + 22L);
        notes = notes + ("|" + receiveCharterSlotRequestFareRes);
        long trimmedAverageCharterSlotRequestRes = VTSCharterSlotRequest.trimmedAverageCharterSlotRequest(new ArrayList<>(List.of(78L, 76L, 9L, 67L, 68L)), new ArrayList<>(List.of(12L, 44L, 33L, 2L, 34L)));
        score += trimmedAverageCharterSlotRequestRes;
        long inspectCharterSlotRequestRampMaskRes = VTSCharterSlotRequestValidator.inspectCharterSlotRequestRampMask(units * 7L + 14L, units * 1L + 20L);
        score += inspectCharterSlotRequestRampMaskRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterSlotRequest(String caseId, long units) {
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
