package com.vantersea.revenuecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterRefundRequest: runs every rule and layer of the entity in steps. */
public final class VTSCharterRefundRequestReview {
    private VTSCharterRefundRequestReview() {}

    // CharterRefundRequest review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterRefundRequestSlottingRes = VTSCharterRefundRequestJob.tallyBandsCharterRefundRequestSlotting(new ArrayList<>(List.of(units * 4L + 37L, units * 3L + 35L, units * 4L + 14L, units * 5L + 16L)));
        score += tallyBandsCharterRefundRequestSlottingRes.size();
        String classifyCharterRefundRequestSectorMemberRes = VTSCharterRefundRequestPolicy.classifyCharterRefundRequestSectorMember(units * 9L + 15L, units * 1L + 4L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterRefundRequestSectorMemberRes);
        long spreadOfCharterRefundRequestMealRes = VTSCharterRefundRequestJob.spreadOfCharterRefundRequestMeal(new ArrayList<>(List.of(units * 8L + 17L, units * 5L + 5L, units * 1L + 24L)));
        score += spreadOfCharterRefundRequestMealRes;
        long runningBalanceCharterRefundRequestDispatchRes = VTSCharterRefundRequestJob.runningBalanceCharterRefundRequestDispatch(new ArrayList<>(List.of(18L, 18L, 70L, 4L)), 348L);
        score += runningBalanceCharterRefundRequestDispatchRes;
        boolean isDueCharterRefundRequestSectorRes = VTSCharterRefundRequestSchedule.isDueCharterRefundRequestSector(units * 7L + 24L, units * 7L + 2L, units * 5L + 1L);
        if (isDueCharterRefundRequestSectorRes) score += 7L;
        long tallyCharterRefundRequestTaxiRateRes = VTSCharterRefundRequest.tallyCharterRefundRequestTaxiRate(758L);
        score += tallyCharterRefundRequestTaxiRateRes;
        long respondCharterRefundRequestTurnAmountRes = VTSCharterRefundRequestHandler.respondCharterRefundRequestTurnAmount("approve", units * 4L + 35L, units * 5L + 22L);
        score += respondCharterRefundRequestTurnAmountRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCharterRefundRequestRes = VTSCharterRefundRequest.reconcileCharterRefundRequest(new ArrayList<>(List.of(35L, 29L, 81L, 56L)), new ArrayList<>(List.of(45L, 24L, 13L, 7L, 32L)), 761L);
        score += reconcileCharterRefundRequestRes;
        String classifyCharterRefundRequestConnectLadderRes = VTSCharterRefundRequestPolicy.classifyCharterRefundRequestConnectLadder(units * 2L + 23L, units * 1L + 21L);
        notes = notes + ("," + classifyCharterRefundRequestConnectLadderRes);
        String trailCharterRefundRequestTaxiRes = VTSCharterRefundRequestAuditHook.trailCharterRefundRequestTaxi("desk", "ops", 353L, 2704L);
        notes = notes + ("," + trailCharterRefundRequestTaxiRes);
        String screenCharterRefundRequestFareVerdictRes = VTSCharterRefundRequestValidator.screenCharterRefundRequestFareVerdict(units * 3L + 14L, units * 1L + 11L, units * 9L + 22L);
        notes = notes + ("|" + screenCharterRefundRequestFareVerdictRes);
        double ancillaryShareCharterRefundRequestFuelRes = VTSCharterRefundRequestCalc.ancillaryShareCharterRefundRequestFuel((double) units * 2.47 + 7.3, (double) units * 1.35 + 29.2);
        score += (long) ancillaryShareCharterRefundRequestFuelRes;
        String exportCharterRefundRequestTaxiRes = VTSCharterRefundRequestMapper.exportCharterRefundRequestTaxi(units * 9L + 25L, units * 6L + 37L, units * 6L + 23L);
        notes = notes + ("/" + exportCharterRefundRequestTaxiRes);
        long modularCharterRefundRequestKeyRes = VTSCharterRefundRequest.modularCharterRefundRequestKey(575L);
        score += modularCharterRefundRequestKeyRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterRefundRequestManifestRes = VTSCharterRefundRequestCalc.yieldPerMileCharterRefundRequestManifest((double) units * 1.57 + 20.0, (double) units * 2.85 + 20.0);
        score += (long) yieldPerMileCharterRefundRequestManifestRes;
        String encodeCharterRefundRequestHoldRes = VTSCharterRefundRequestAdapter.encodeCharterRefundRequestHold(857L);
        notes = notes + ("|" + encodeCharterRefundRequestHoldRes);
        String rateCharterRefundRequestWeatherTreeRes = VTSCharterRefundRequestPolicy.rateCharterRefundRequestWeatherTree(units * 1L + 16L, units * 9L + 10L, units * 8L + 15L);
        notes = notes + ("|" + rateCharterRefundRequestWeatherTreeRes);
        String snapshotCharterRefundRequestGalleyRes = VTSCharterRefundRequestMapper.snapshotCharterRefundRequestGalley(units * 4L + 14L, units * 3L + 20L, units * 5L + 20L);
        notes = notes + ("|" + snapshotCharterRefundRequestGalleyRes);
        long staggerCharterRefundRequestRes = VTSCharterRefundRequest.staggerCharterRefundRequest(1213L, 551L, 476L);
        score += staggerCharterRefundRequestRes;
        String gradeCharterRefundRequestHoldTreeRes = VTSCharterRefundRequestPolicy.gradeCharterRefundRequestHoldTree(units * 2L + 2L, units * 2L + 14L, units * 4L + 28L);
        notes = notes + ("," + gradeCharterRefundRequestHoldTreeRes);
        boolean isDueCharterRefundRequestDispatchRes = VTSCharterRefundRequestSchedule.isDueCharterRefundRequestDispatch(620L, 2879L, 2525L);
        if (isDueCharterRefundRequestDispatchRes) score += 5L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterRefundRequestPalletAmountRes = VTSCharterRefundRequestHandler.receiveCharterRefundRequestPalletAmount("deny", 1883L, 775L);
        score += receiveCharterRefundRequestPalletAmountRes;
        double bagExcessFeeCharterRefundRequestTowRes = VTSCharterRefundRequestCalc.bagExcessFeeCharterRefundRequestTow((double) units * 0.69 + 7.5, (double) units * 3.26 + 17.6, (double) units * 3.54 + 15.5, (double) units * 2.97 + 23.4);
        score += (long) bagExcessFeeCharterRefundRequestTowRes;
        String decideCharterRefundRequestBoardingTreeRes = VTSCharterRefundRequestPolicy.decideCharterRefundRequestBoardingTree(units * 8L + 17L, units * 8L + 28L, units * 1L + 14L);
        notes = notes + ("|" + decideCharterRefundRequestBoardingTreeRes);
        long handleCharterRefundRequestGateWeightRes = VTSCharterRefundRequestHandler.handleCharterRefundRequestGateWeight("unknown", units * 9L + 33L, units * 7L + 20L);
        score += handleCharterRefundRequestGateWeightRes;
        long runningBalanceCharterRefundRequestSlottingRes = VTSCharterRefundRequestJob.runningBalanceCharterRefundRequestSlotting(new ArrayList<>(List.of(units * 2L + 35L, units * 6L + 1L, units * 5L + 24L, units * 6L + 35L)), units * 1L + 21L);
        score += runningBalanceCharterRefundRequestSlottingRes;
        long checkDigitCharterRefundRequestRes = VTSCharterRefundRequest.checkDigitCharterRefundRequest(units * 7L + 2L);
        score += checkDigitCharterRefundRequestRes;
        long nextRunCharterRefundRequestCouponRes = VTSCharterRefundRequestSchedule.nextRunCharterRefundRequestCoupon(units * 8L + 36L);
        score += nextRunCharterRefundRequestCouponRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterRefundRequestCargoRes = VTSCharterRefundRequestMapper.snapshotCharterRefundRequestCargo(units * 4L + 7L, units * 3L + 18L, units * 1L + 8L);
        notes = notes + ("|" + snapshotCharterRefundRequestCargoRes);
        long longestStreakCharterRefundRequestManifestRes = VTSCharterRefundRequestJob.longestStreakCharterRefundRequestManifest(new ArrayList<>(List.of(units * 7L + 11L, units * 2L + 40L, units * 8L + 7L)), units * 4L + 24L);
        score += longestStreakCharterRefundRequestManifestRes;
        long countSwitchesCharterRefundRequestRes = VTSCharterRefundRequest.countSwitchesCharterRefundRequest(new ArrayList<>(List.of(units * 4L + 31L, units * 2L + 17L, units * 4L + 14L)));
        score += countSwitchesCharterRefundRequestRes;
        long parityCharterRefundRequestRes = VTSCharterRefundRequest.parityCharterRefundRequest(2190L);
        score += parityCharterRefundRequestRes;
        long batchCountCharterRefundRequestCargoRes = VTSCharterRefundRequestJob.batchCountCharterRefundRequestCargo(new ArrayList<>(List.of(60L, 2L, 22L, 35L)), 1683L);
        score += batchCountCharterRefundRequestCargoRes;
        boolean canProcessCharterRefundRequestRes = VTSCharterRefundRequest.canProcessCharterRefundRequest(938L, 2502L, 2674L);
        if (canProcessCharterRefundRequestRes) score += 6L;
        long bucketCharterRefundRequestRes = VTSCharterRefundRequest.bucketCharterRefundRequest(units * 8L + 14L, units * 3L + 34L);
        score += bucketCharterRefundRequestRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long smoothCharterRefundRequestDemandRes = VTSCharterRefundRequest.smoothCharterRefundRequestDemand(new ArrayList<>(List.of(10L, 27L, 81L, 2L)));
        score += smoothCharterRefundRequestDemandRes;
        List<Long> chunkByLoadCharterRefundRequestUpgradeRes = VTSCharterRefundRequestJob.chunkByLoadCharterRefundRequestUpgrade(new ArrayList<>(List.of(20L, 34L, 68L, 53L, 45L)), 1414L);
        score += chunkByLoadCharterRefundRequestUpgradeRes.size();
        String wrapCharterRefundRequestTurnRes = VTSCharterRefundRequestAdapter.wrapCharterRefundRequestTurn("??", units * 6L + 21L);
        notes = notes + ("," + wrapCharterRefundRequestTurnRes);
        long interpolateCharterRefundRequestRes = VTSCharterRefundRequest.interpolateCharterRefundRequest(units * 2L + 40L);
        score += interpolateCharterRefundRequestRes;
        String severityCharterRefundRequestStandRes = VTSCharterRefundRequestAuditHook.severityCharterRefundRequestStand("desk", 1860L, 1901L);
        notes = notes + ("|" + severityCharterRefundRequestStandRes);
        List<Long> chunkByLoadCharterRefundRequestUpliftRes = VTSCharterRefundRequestJob.chunkByLoadCharterRefundRequestUplift(new ArrayList<>(List.of(83L, 31L, 89L, 28L)), 1575L);
        score += chunkByLoadCharterRefundRequestUpliftRes.size();
        long carryOverCharterRefundRequestRes = VTSCharterRefundRequest.carryOverCharterRefundRequest(344L, 1212L, 1530L);
        score += carryOverCharterRefundRequestRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterRefundRequestRes = VTSCharterRefundRequest.checkWindowCharterRefundRequest(476L, 855L, 2423L);
        if (checkWindowCharterRefundRequestRes) score += 4L;
        String summaryCharterRefundRequestPalletRes = VTSCharterRefundRequestMapper.summaryCharterRefundRequestPallet(units * 9L + 28L, units * 9L + 34L, units * 6L + 40L);
        notes = notes + (";" + summaryCharterRefundRequestPalletRes);
        String screenCharterRefundRequestPaxVerdictRes = VTSCharterRefundRequestValidator.screenCharterRefundRequestPaxVerdict(1046L, 1056L, 543L);
        notes = notes + ("/" + screenCharterRefundRequestPaxVerdictRes);
        long decodeCharterRefundRequestFuelRes = VTSCharterRefundRequestAdapter.decodeCharterRefundRequestFuel("CARGO");
        score += decodeCharterRefundRequestFuelRes;
        double crewDutyHoursCharterRefundRequestCargoRes = VTSCharterRefundRequestCalc.crewDutyHoursCharterRefundRequestCargo((double) units * 3.5 + 12.5, (double) units * 0.81 + 11.0, (double) units * 3.5 + 9.2);
        score += (long) crewDutyHoursCharterRefundRequestCargoRes;
        String trailCharterRefundRequestBoardingRes = VTSCharterRefundRequestAuditHook.trailCharterRefundRequestBoarding("agent", "desk", 2401L, 1646L);
        notes = notes + ("|" + trailCharterRefundRequestBoardingRes);
        long validateCharterRefundRequestManifestErrorsRes = VTSCharterRefundRequestValidator.validateCharterRefundRequestManifestErrors(1044L, 203L);
        score += validateCharterRefundRequestManifestErrorsRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterRefundRequestTailRes = VTSCharterRefundRequestJob.longestStreakCharterRefundRequestTail(new ArrayList<>(List.of(units * 4L + 32L, units * 3L + 26L, units * 6L + 4L, units * 6L + 11L)), units * 2L + 29L);
        score += longestStreakCharterRefundRequestTailRes;
        long nextRunCharterRefundRequestManifestRes = VTSCharterRefundRequestSchedule.nextRunCharterRefundRequestManifest(998L);
        score += nextRunCharterRefundRequestManifestRes;
        String routeCharterRefundRequestBlockLadderRes = VTSCharterRefundRequestPolicy.routeCharterRefundRequestBlockLadder(units * 4L + 32L, units * 1L + 39L);
        notes = notes + ("|" + routeCharterRefundRequestBlockLadderRes);
        long collapseRepeatsCharterRefundRequestUpliftRes = VTSCharterRefundRequestJob.collapseRepeatsCharterRefundRequestUplift(new ArrayList<>(List.of(units * 2L + 27L, units * 4L + 11L, units * 8L + 35L)));
        score += collapseRepeatsCharterRefundRequestUpliftRes;
        long steadyBandCharterRefundRequestRes = VTSCharterRefundRequest.steadyBandCharterRefundRequest(2122L, 1607L);
        score += steadyBandCharterRefundRequestRes;
        String stampCharterRefundRequestSlotRes = VTSCharterRefundRequestAuditHook.stampCharterRefundRequestSlot(caseId + "-c", caseId + "-a", units * 9L + 21L, units * 4L + 32L);
        notes = notes + ("|" + stampCharterRefundRequestSlotRes);
        long apportionCharterRefundRequestRes = VTSCharterRefundRequest.apportionCharterRefundRequest(1857L, 2405L, 2888L);
        score += apportionCharterRefundRequestRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterRefundRequestBagRes = VTSCharterRefundRequestJob.collapseRepeatsCharterRefundRequestBag(new ArrayList<>(List.of(units * 1L + 29L, units * 2L + 26L, units * 4L + 14L)));
        score += collapseRepeatsCharterRefundRequestBagRes;
        double turnBufferMinCharterRefundRequestRadarRes = VTSCharterRefundRequestCalc.turnBufferMinCharterRefundRequestRadar((double) units * 2.07 + 26.1, (double) units * 0.75 + 18.1, (double) units * 3.75 + 14.9, (double) units * 3.83 + 10.1);
        score += (long) turnBufferMinCharterRefundRequestRadarRes;
        String gaugeCharterRefundRequestFillRes = VTSCharterRefundRequest.gaugeCharterRefundRequestFill(280L, 1457L);
        notes = notes + ("/" + gaugeCharterRefundRequestFillRes);
        String gradeCharterRefundRequestBoardingMemberRes = VTSCharterRefundRequestPolicy.gradeCharterRefundRequestBoardingMember(units * 2L + 32L, units * 9L + 6L, (units % 2L) == 0L);
        notes = notes + ("/" + gradeCharterRefundRequestBoardingMemberRes);
        String reactCharterRefundRequestApronRes = VTSCharterRefundRequestHandler.reactCharterRefundRequestApron("taxi", 2552L);
        notes = notes + ("|" + reactCharterRefundRequestApronRes);
        String labelCharterRefundRequestSlottingRes = VTSCharterRefundRequestMapper.labelCharterRefundRequestSlotting(units * 7L + 35L, units * 8L + 19L);
        notes = notes + ("|" + labelCharterRefundRequestSlottingRes);
        long spreadOfCharterRefundRequestUpgradeRes = VTSCharterRefundRequestJob.spreadOfCharterRefundRequestUpgrade(new ArrayList<>(List.of(43L, 37L, 25L, 32L, 15L)));
        score += spreadOfCharterRefundRequestUpgradeRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterRefundRequestMileageRes = VTSCharterRefundRequestAdapter.decodeCharterRefundRequestMileage("RADAR");
        score += decodeCharterRefundRequestMileageRes;
        String classifyCharterRefundRequestLoadRes = VTSCharterRefundRequest.classifyCharterRefundRequestLoad((double) units * 1.77 + 4.2, (double) units * 2.79 + 20.7, (double) units * 3.27 + 1.1);
        notes = notes + ("," + classifyCharterRefundRequestLoadRes);
        boolean withinLimitCharterRefundRequestRes = VTSCharterRefundRequest.withinLimitCharterRefundRequest((double) units * 2.65 + 5.3, (double) units * 3.37 + 25.3, (double) units * 3.4 + 28.2);
        if (withinLimitCharterRefundRequestRes) score += 9L;
        long countOverCharterRefundRequestRes = VTSCharterRefundRequest.countOverCharterRefundRequest(new ArrayList<>(List.of(units * 4L + 27L, units * 5L + 32L, units * 7L + 32L, units * 1L + 36L)), units * 9L + 6L);
        score += countOverCharterRefundRequestRes;
        boolean checkCharterRefundRequestPaxOkRes = VTSCharterRefundRequestValidator.checkCharterRefundRequestPaxOk(1319L, 1762L, 440L);
        if (checkCharterRefundRequestPaxOkRes) score += 3L;
        double ancillaryShareCharterRefundRequestGalleyRes = VTSCharterRefundRequestCalc.ancillaryShareCharterRefundRequestGalley((double) units * 2.67 + 16.3, (double) units * 3.4 + 19.0);
        score += (long) ancillaryShareCharterRefundRequestGalleyRes;
        String routeCharterRefundRequestSectorMemberRes = VTSCharterRefundRequestPolicy.routeCharterRefundRequestSectorMember(units * 7L + 13L, units * 3L + 27L, (units % 2L) == 1L);
        notes = notes + (";" + routeCharterRefundRequestSectorMemberRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterRefundRequestApronRes = VTSCharterRefundRequestCalc.reserveFuelKgCharterRefundRequestApron((double) units * 2.8 + 13.2, (double) units * 1.84 + 9.1, (double) units * 3.41 + 18.4);
        score += (long) reserveFuelKgCharterRefundRequestApronRes;
        List<Long> tallyBandsCharterRefundRequestKioskRes = VTSCharterRefundRequestJob.tallyBandsCharterRefundRequestKiosk(new ArrayList<>(List.of(units * 4L + 11L, units * 4L + 30L, units * 9L + 24L, units * 8L + 40L)));
        score += tallyBandsCharterRefundRequestKioskRes.size();
        String auditCharterRefundRequestRes = VTSCharterRefundRequest.auditCharterRefundRequest("desk", "agent", 250L, 1940L);
        notes = notes + (";" + auditCharterRefundRequestRes);
        long nextOpenDayCharterRefundRequestFuelRes = VTSCharterRefundRequestSchedule.nextOpenDayCharterRefundRequestFuel(units * 8L + 31L, new ArrayList<>(List.of(units * 2L + 39L, units * 1L + 28L, units * 9L + 15L)));
        score += nextOpenDayCharterRefundRequestFuelRes;
        String screenCharterRefundRequestRampNotesRes = VTSCharterRefundRequestValidator.screenCharterRefundRequestRampNotes(2258L, 2028L);
        notes = notes + ("," + screenCharterRefundRequestRampNotesRes);
        double loadFactorPctCharterRefundRequestConnectRes = VTSCharterRefundRequestCalc.loadFactorPctCharterRefundRequestConnect((double) units * 2.33 + 15.1, (double) units * 1.76 + 18.8);
        score += (long) loadFactorPctCharterRefundRequestConnectRes;
        String receiveCharterRefundRequestWeatherRes = VTSCharterRefundRequestHandler.receiveCharterRefundRequestWeather("sector", units * 4L + 19L);
        notes = notes + (";" + receiveCharterRefundRequestWeatherRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterRefundRequestLoadRes = VTSCharterRefundRequestAdapter.negotiateCharterRefundRequestLoad(2784L, "UPGRADE");
        notes = notes + ("," + negotiateCharterRefundRequestLoadRes);
        String auditCharterRefundRequestSlotRes = VTSCharterRefundRequestAuditHook.auditCharterRefundRequestSlot(caseId + "-a", caseId + "-d", units * 3L + 21L, units * 9L + 31L);
        notes = notes + ("|" + auditCharterRefundRequestSlotRes);
        String gradeCharterRefundRequestHangarLadderRes = VTSCharterRefundRequestPolicy.gradeCharterRefundRequestHangarLadder(2961L, 2294L);
        notes = notes + ("|" + gradeCharterRefundRequestHangarLadderRes);
        long runningBalanceCharterRefundRequestKioskRes = VTSCharterRefundRequestJob.runningBalanceCharterRefundRequestKiosk(new ArrayList<>(List.of(57L, 87L, 44L, 53L)), 2263L);
        score += runningBalanceCharterRefundRequestKioskRes;
        String rateCharterRefundRequestWeatherScoreRes = VTSCharterRefundRequestPolicy.rateCharterRefundRequestWeatherScore(units * 2L + 25L, units * 6L + 8L, units * 9L + 19L);
        notes = notes + ("," + rateCharterRefundRequestWeatherScoreRes);
        String snapshotCharterRefundRequestHoldRes = VTSCharterRefundRequestMapper.snapshotCharterRefundRequestHold(units * 7L + 20L, units * 8L + 30L);
        notes = notes + ("," + snapshotCharterRefundRequestHoldRes);
        long decayedCharterRefundRequestBalanceRes = VTSCharterRefundRequest.decayedCharterRefundRequestBalance(1670L, 2900L);
        score += decayedCharterRefundRequestBalanceRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCharterRefundRequestUpliftRes = VTSCharterRefundRequestValidator.inspectCharterRefundRequestUplift(527L, 2747L);
        if (inspectCharterRefundRequestUpliftRes) score += 1L;
        String encodeCharterRefundRequestSectorRes = VTSCharterRefundRequestAdapter.encodeCharterRefundRequestSector(2288L);
        notes = notes + ("/" + encodeCharterRefundRequestSectorRes);
        String checkCharterRefundRequestDeiceNotesRes = VTSCharterRefundRequestValidator.checkCharterRefundRequestDeiceNotes(units * 9L + 9L, units * 9L + 21L, units * 3L + 38L);
        notes = notes + ("," + checkCharterRefundRequestDeiceNotesRes);
        String receiveCharterRefundRequestHangarRes = VTSCharterRefundRequestHandler.receiveCharterRefundRequestHangar("hangar", units * 7L + 21L);
        notes = notes + ("/" + receiveCharterRefundRequestHangarRes);
        double tripFuelKgCharterRefundRequestHoldRes = VTSCharterRefundRequestCalc.tripFuelKgCharterRefundRequestHold((double) units * 1.16 + 28.0, (double) units * 0.58 + 1.6, (double) units * 3.03 + 29.9, (double) units * 3.84 + 29.4);
        score += (long) tripFuelKgCharterRefundRequestHoldRes;
        List<Long> tallyBandsCharterRefundRequestCabinRes = VTSCharterRefundRequestJob.tallyBandsCharterRefundRequestCabin(new ArrayList<>(List.of(units * 8L + 18L, units * 9L + 27L, units * 6L + 33L, units * 7L + 29L)));
        score += tallyBandsCharterRefundRequestCabinRes.size();
        String encodeCharterRefundRequestDispatchRes = VTSCharterRefundRequestAdapter.encodeCharterRefundRequestDispatch(units * 8L + 31L);
        notes = notes + (";" + encodeCharterRefundRequestDispatchRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCharterRefundRequestRes = VTSCharterRefundRequest.freeUnitCharterRefundRequest(2910L, 2980L);
        score += freeUnitCharterRefundRequestRes;
        long approvalForCharterRefundRequestRes = VTSCharterRefundRequest.approvalForCharterRefundRequest(2825L, 2453L);
        score += approvalForCharterRefundRequestRes;
        double yieldPerMileCharterRefundRequestWeatherRes = VTSCharterRefundRequestCalc.yieldPerMileCharterRefundRequestWeather((double) units * 0.54 + 18.9, (double) units * 3.42 + 2.1);
        score += (long) yieldPerMileCharterRefundRequestWeatherRes;
        String trailCharterRefundRequestLoungeRes = VTSCharterRefundRequestAuditHook.trailCharterRefundRequestLounge("desk", "batch", 1325L, 600L);
        notes = notes + (";" + trailCharterRefundRequestLoungeRes);
        String slotForCharterRefundRequestRes = VTSCharterRefundRequest.slotForCharterRefundRequest(units * 2L + 26L, units * 7L + 5L);
        notes = notes + ("/" + slotForCharterRefundRequestRes);
        String checkpointCharterRefundRequestMealRes = VTSCharterRefundRequestAuditHook.checkpointCharterRefundRequestMeal("ops", 2248L);
        notes = notes + ("|" + checkpointCharterRefundRequestMealRes);
        String absorbCharterRefundRequestGalleyRes = VTSCharterRefundRequestHandler.absorbCharterRefundRequestGalley("pushback", 2172L);
        notes = notes + (";" + absorbCharterRefundRequestGalleyRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterRefundRequestDispatchRes = VTSCharterRefundRequestAdapter.negotiateCharterRefundRequestDispatch(613L, "RAMP");
        notes = notes + ("|" + negotiateCharterRefundRequestDispatchRes);
        String routeCharterRefundRequestFareMemberRes = VTSCharterRefundRequestPolicy.routeCharterRefundRequestFareMember(2158L, 1466L, false);
        notes = notes + (";" + routeCharterRefundRequestFareMemberRes);
        String checkCharterRefundRequestManifestNotesRes = VTSCharterRefundRequestValidator.checkCharterRefundRequestManifestNotes(1709L, 2592L);
        notes = notes + ("," + checkCharterRefundRequestManifestNotesRes);
        String decideCharterRefundRequestApronRes = VTSCharterRefundRequestPolicy.decideCharterRefundRequestApron(units * 8L + 30L, units * 4L + 23L, units * 9L + 22L);
        notes = notes + (";" + decideCharterRefundRequestApronRes);
        String windowNowCharterRefundRequestBagRes = VTSCharterRefundRequestSchedule.windowNowCharterRefundRequestBag(1948L, 2642L);
        notes = notes + (";" + windowNowCharterRefundRequestBagRes);
        long weighCharterRefundRequestAgingRes = VTSCharterRefundRequest.weighCharterRefundRequestAging(2865L, 2395L);
        score += weighCharterRefundRequestAgingRes;
        long envelopeSumCharterRefundRequestRerouteRes = VTSCharterRefundRequestAdapter.envelopeSumCharterRefundRequestReroute(new ArrayList<>(List.of(units * 4L + 22L, units * 3L + 3L, units * 1L + 22L)));
        score += envelopeSumCharterRefundRequestRerouteRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterRefundRequestCabinOkRes = VTSCharterRefundRequestValidator.validateCharterRefundRequestCabinOk(1781L, 508L);
        if (validateCharterRefundRequestCabinOkRes) score += 5L;
        long handleCharterRefundRequestCouponAmountRes = VTSCharterRefundRequestHandler.handleCharterRefundRequestCouponAmount("tow", units * 4L + 24L, units * 4L + 37L);
        score += handleCharterRefundRequestCouponAmountRes;
        String hysteresisCharterRefundRequestRes = VTSCharterRefundRequest.hysteresisCharterRefundRequest(units * 5L + 25L, caseId + "-a");
        notes = notes + ("/" + hysteresisCharterRefundRequestRes);
        String rateCharterRefundRequestSlotMemberRes = VTSCharterRefundRequestPolicy.rateCharterRefundRequestSlotMember(2036L, 2196L, false);
        notes = notes + ("/" + rateCharterRefundRequestSlotMemberRes);
        long nextRunCharterRefundRequestLoungeRes = VTSCharterRefundRequestSchedule.nextRunCharterRefundRequestLounge(2786L);
        score += nextRunCharterRefundRequestLoungeRes;
        long excessCharterRefundRequestLoadRes = VTSCharterRefundRequestJob.excessCharterRefundRequestLoad(new ArrayList<>(List.of(units * 7L + 1L, units * 8L + 18L, units * 9L + 20L)), units * 8L + 20L);
        score += excessCharterRefundRequestLoadRes;
        double yieldPerMileCharterRefundRequestBoardingRes = VTSCharterRefundRequestCalc.yieldPerMileCharterRefundRequestBoarding((double) units * 1.82 + 8.1, (double) units * 1.19 + 6.3);
        score += (long) yieldPerMileCharterRefundRequestBoardingRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterRefundRequestFuelRes = VTSCharterRefundRequestCalc.takeoffMassKgCharterRefundRequestFuel((double) units * 1.49 + 4.3, (double) units * 2.78 + 28.2, (double) units * 2.36 + 15.6, (double) units * 0.58 + 25.5);
        score += (long) takeoffMassKgCharterRefundRequestFuelRes;
        String gradeCharterRefundRequestFareMemberRes = VTSCharterRefundRequestPolicy.gradeCharterRefundRequestFareMember(units * 6L + 22L, units * 7L + 6L, (units % 2L) == 1L);
        notes = notes + ("|" + gradeCharterRefundRequestFareMemberRes);
        List<Long> apportionCharterRefundRequestLinesRes = VTSCharterRefundRequest.apportionCharterRefundRequestLines(1336L, new ArrayList<>(List.of(5L, 86L, 65L, 11L, 24L)));
        score += apportionCharterRefundRequestLinesRes.size();
        String snapshotCharterRefundRequestDispatchRes = VTSCharterRefundRequestMapper.snapshotCharterRefundRequestDispatch(units * 5L + 11L, units * 5L + 21L, units * 7L + 22L);
        notes = notes + ("," + snapshotCharterRefundRequestDispatchRes);
        long decodeCharterRefundRequestBlockRes = VTSCharterRefundRequestAdapter.decodeCharterRefundRequestBlock("FILED");
        score += decodeCharterRefundRequestBlockRes;
        long netDifferenceCharterRefundRequestRes = VTSCharterRefundRequest.netDifferenceCharterRefundRequest(new ArrayList<>(List.of(44L, 29L, 25L)), new ArrayList<>(List.of(71L, 69L, 30L, 60L, 16L)), 1717L);
        score += netDifferenceCharterRefundRequestRes;
        String stampCharterRefundRequestMileageRes = VTSCharterRefundRequestAuditHook.stampCharterRefundRequestMileage("agent", "desk", 296L, 1415L);
        notes = notes + ("/" + stampCharterRefundRequestMileageRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterRefundRequestSectorRes = VTSCharterRefundRequestJob.collapseRepeatsCharterRefundRequestSector(new ArrayList<>(List.of(units * 1L + 4L, units * 4L + 23L, units * 8L + 16L)));
        score += collapseRepeatsCharterRefundRequestSectorRes;
        long splitCharterRefundRequestChargeRes = VTSCharterRefundRequest.splitCharterRefundRequestCharge(units * 5L + 26L, units * 7L + 21L, units * 7L + 33L);
        score += splitCharterRefundRequestChargeRes;
        long missedRunsCharterRefundRequestBoardingRes = VTSCharterRefundRequestSchedule.missedRunsCharterRefundRequestBoarding(1645L, 618L);
        score += missedRunsCharterRefundRequestBoardingRes;
        boolean isDueCharterRefundRequestLoungeRes = VTSCharterRefundRequestSchedule.isDueCharterRefundRequestLounge(units * 1L + 9L, units * 5L + 40L, units * 5L + 5L);
        if (isDueCharterRefundRequestLoungeRes) score += 9L;
        long missedRunsCharterRefundRequestCargoRes = VTSCharterRefundRequestSchedule.missedRunsCharterRefundRequestCargo(units * 7L + 4L, units * 6L + 12L);
        score += missedRunsCharterRefundRequestCargoRes;
        long rankCharterRefundRequestRes = VTSCharterRefundRequest.rankCharterRefundRequest(2060L, 2483L, 1120L, false);
        score += rankCharterRefundRequestRes;
        boolean isDueCharterRefundRequestHoldRes = VTSCharterRefundRequestSchedule.isDueCharterRefundRequestHold(2883L, 2850L, 2685L);
        if (isDueCharterRefundRequestHoldRes) score += 4L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean enforceCharterRefundRequestLimitRes = VTSCharterRefundRequest.enforceCharterRefundRequestLimit(2.6, 43.5, 66.7);
        if (enforceCharterRefundRequestLimitRes) score += 5L;
        boolean absorbCharterRefundRequestGalleyAcceptsRes = VTSCharterRefundRequestHandler.absorbCharterRefundRequestGalleyAccepts("approve", 2891L, 535L);
        if (absorbCharterRefundRequestGalleyAcceptsRes) score += 7L;
        long missedRunsCharterRefundRequestWeatherRes = VTSCharterRefundRequestSchedule.missedRunsCharterRefundRequestWeather(338L, 1900L);
        score += missedRunsCharterRefundRequestWeatherRes;
        long vetCharterRefundRequestSlotMaskRes = VTSCharterRefundRequestValidator.vetCharterRefundRequestSlotMask(units * 1L + 20L, units * 2L + 27L);
        score += vetCharterRefundRequestSlotMaskRes;
        String summaryCharterRefundRequestMealRes = VTSCharterRefundRequestMapper.summaryCharterRefundRequestMeal(units * 3L + 4L, units * 3L + 38L);
        notes = notes + (";" + summaryCharterRefundRequestMealRes);
        double deiceFluidLitresCharterRefundRequestFareRes = VTSCharterRefundRequestCalc.deiceFluidLitresCharterRefundRequestFare((double) units * 3.17 + 3.6, (double) units * 1.36 + 10.3, (double) units * 0.86 + 12.4);
        score += (long) deiceFluidLitresCharterRefundRequestFareRes;
        double loadFactorPctCharterRefundRequestWeatherRes = VTSCharterRefundRequestCalc.loadFactorPctCharterRefundRequestWeather((double) units * 2.49 + 1.8, (double) units * 2.56 + 10.7);
        score += (long) loadFactorPctCharterRefundRequestWeatherRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterRefundRequestTowRes = VTSCharterRefundRequestMapper.labelCharterRefundRequestTow(units * 3L + 6L, units * 8L + 7L);
        notes = notes + ("|" + labelCharterRefundRequestTowRes);
        long luhnCharterRefundRequestReferenceRes = VTSCharterRefundRequest.luhnCharterRefundRequestReference(units * 9L + 37L);
        score += luhnCharterRefundRequestReferenceRes;
        List<Long> rationCharterRefundRequestRes = VTSCharterRefundRequest.rationCharterRefundRequest(new ArrayList<>(List.of(units * 6L + 10L, units * 8L + 34L, units * 9L + 36L, units * 8L + 4L)), units * 1L + 38L);
        score += rationCharterRefundRequestRes.size();
        long envelopeSumCharterRefundRequestStandRes = VTSCharterRefundRequestAdapter.envelopeSumCharterRefundRequestStand(new ArrayList<>(List.of(units * 6L + 10L, units * 5L + 21L, units * 6L + 39L)));
        score += envelopeSumCharterRefundRequestStandRes;
        long screenCharterRefundRequestCargoErrorsRes = VTSCharterRefundRequestValidator.screenCharterRefundRequestCargoErrors(units * 2L + 7L, units * 1L + 39L, units * 8L + 21L);
        score += screenCharterRefundRequestCargoErrorsRes;
        long respondCharterRefundRequestDispatchWeightRes = VTSCharterRefundRequestHandler.respondCharterRefundRequestDispatchWeight("remit", units * 5L + 2L, units * 9L + 9L);
        score += respondCharterRefundRequestDispatchWeightRes;
        long runningBalanceCharterRefundRequestBlockRes = VTSCharterRefundRequestJob.runningBalanceCharterRefundRequestBlock(new ArrayList<>(List.of(50L, 48L, 24L, 21L)), 1266L);
        score += runningBalanceCharterRefundRequestBlockRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterRefundRequestSlotRes = VTSCharterRefundRequestAdapter.negotiateCharterRefundRequestSlot(2756L, "GALLEY");
        notes = notes + ("," + negotiateCharterRefundRequestSlotRes);
        long dominantCharterRefundRequestLineRes = VTSCharterRefundRequest.dominantCharterRefundRequestLine(new ArrayList<>(List.of(units * 4L + 4L, units * 2L + 8L, units * 9L + 1L, units * 5L + 2L)), new ArrayList<>(List.of(units * 5L + 15L, units * 9L + 28L, units * 7L + 32L, units * 9L + 30L)));
        score += dominantCharterRefundRequestLineRes;
        String judgeCharterRefundRequestCrewRes = VTSCharterRefundRequestPolicy.judgeCharterRefundRequestCrew(units * 3L + 13L, units * 8L + 33L, units * 1L + 27L);
        notes = notes + (";" + judgeCharterRefundRequestCrewRes);
        List<Long> chunkByLoadCharterRefundRequestRampRes = VTSCharterRefundRequestJob.chunkByLoadCharterRefundRequestRamp(new ArrayList<>(List.of(units * 4L + 17L, units * 9L + 13L, units * 4L + 17L, units * 9L + 28L, units * 1L + 31L)), units * 8L + 38L);
        score += chunkByLoadCharterRefundRequestRampRes.size();
        long screenCharterRefundRequestDeiceErrorsRes = VTSCharterRefundRequestValidator.screenCharterRefundRequestDeiceErrors(808L, 410L);
        score += screenCharterRefundRequestDeiceErrorsRes;
        long grantCharterRefundRequestWithinRes = VTSCharterRefundRequest.grantCharterRefundRequestWithin(units * 5L + 10L, units * 2L + 21L, units * 3L + 9L);
        score += grantCharterRefundRequestWithinRes;
        String snapshotCharterRefundRequestBagRes = VTSCharterRefundRequestMapper.snapshotCharterRefundRequestBag(units * 8L + 2L, units * 3L + 35L, units * 6L + 18L);
        notes = notes + (";" + snapshotCharterRefundRequestBagRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterRefundRequestPalletRes = VTSCharterRefundRequestPolicy.classifyCharterRefundRequestPallet(269L, 1407L, 1229L);
        notes = notes + ("/" + classifyCharterRefundRequestPalletRes);
        double tripFuelKgCharterRefundRequestFuelBeltRes = VTSCharterRefundRequestCalc.tripFuelKgCharterRefundRequestFuelBelt((double) units * 0.97 + 6.4, (double) units * 3.92 + 20.9, (double) units * 2.75 + 28.3, (double) units * 2.59 + 22.5);
        score += (long) tripFuelKgCharterRefundRequestFuelBeltRes;
        long bestOfferCharterRefundRequestRes = VTSCharterRefundRequest.bestOfferCharterRefundRequest(units * 4L + 15L, units * 1L + 20L, (units % 2L) == 1L);
        score += bestOfferCharterRefundRequestRes;
        String exportCharterRefundRequestWeatherRes = VTSCharterRefundRequestMapper.exportCharterRefundRequestWeather(units * 2L + 32L, units * 3L + 40L, units * 9L + 13L);
        notes = notes + ("," + exportCharterRefundRequestWeatherRes);
        long trendCharterRefundRequestOutlookRes = VTSCharterRefundRequest.trendCharterRefundRequestOutlook(new ArrayList<>(List.of(59L, 59L, 65L)), 1122L);
        score += trendCharterRefundRequestOutlookRes;
        double takeoffMassKgCharterRefundRequestLoungeRes = VTSCharterRefundRequestCalc.takeoffMassKgCharterRefundRequestLounge((double) units * 0.53 + 25.0, (double) units * 0.72 + 19.4, (double) units * 1.99 + 29.3, (double) units * 1.67 + 24.7);
        score += (long) takeoffMassKgCharterRefundRequestLoungeRes;
        long cappedAverageCharterRefundRequestRes = VTSCharterRefundRequest.cappedAverageCharterRefundRequest(new ArrayList<>(List.of(88L, 1L, 65L, 48L, 14L)), new ArrayList<>(List.of(88L, 28L, 36L, 76L)));
        score += cappedAverageCharterRefundRequestRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterRefundRequestFuelRes = VTSCharterRefundRequestCalc.tripFuelKgCharterRefundRequestFuel((double) units * 1.31 + 24.1, (double) units * 3.31 + 27.5, (double) units * 2.3 + 18.1, (double) units * 1.49 + 15.3);
        score += (long) tripFuelKgCharterRefundRequestFuelRes;
        String judgeCharterRefundRequestTaxiLadderRes = VTSCharterRefundRequestPolicy.judgeCharterRefundRequestTaxiLadder(1641L, 980L);
        notes = notes + (";" + judgeCharterRefundRequestTaxiLadderRes);
        long spreadOfCharterRefundRequestPalletRes = VTSCharterRefundRequestJob.spreadOfCharterRefundRequestPallet(new ArrayList<>(List.of(units * 6L + 13L, units * 5L + 11L, units * 3L + 7L, units * 4L + 22L, units * 2L + 6L)));
        score += spreadOfCharterRefundRequestPalletRes;
        long inspectCharterRefundRequestUpliftMaskRes = VTSCharterRefundRequestValidator.inspectCharterRefundRequestUpliftMask(units * 9L + 35L, units * 9L + 24L, units * 6L + 24L);
        score += inspectCharterRefundRequestUpliftMaskRes;
        long longestStreakCharterRefundRequestCabinRes = VTSCharterRefundRequestJob.longestStreakCharterRefundRequestCabin(new ArrayList<>(List.of(71L, 86L, 30L)), 2920L);
        score += longestStreakCharterRefundRequestCabinRes;
        String encodeCharterRefundRequestFareRes = VTSCharterRefundRequestAdapter.encodeCharterRefundRequestFare(562L);
        notes = notes + (";" + encodeCharterRefundRequestFareRes);
        long reactCharterRefundRequestMealWeightRes = VTSCharterRefundRequestHandler.reactCharterRefundRequestMealWeight("load", units * 1L + 17L, units * 1L + 4L);
        score += reactCharterRefundRequestMealWeightRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterRefundRequest review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterRefundRequestConnectRes = VTSCharterRefundRequestJob.longestStreakCharterRefundRequestConnect(new ArrayList<>(List.of(units * 4L + 15L, units * 6L + 19L, units * 7L + 36L)), units * 2L + 11L);
        score += longestStreakCharterRefundRequestConnectRes;
        long respondCharterRefundRequestBeltWeightRes = VTSCharterRefundRequestHandler.respondCharterRefundRequestBeltWeight("boarding", 141L, 700L);
        score += respondCharterRefundRequestBeltWeightRes;
        String digestCharterRefundRequestRampRes = VTSCharterRefundRequestMapper.digestCharterRefundRequestRamp(units * 4L + 29L, units * 1L + 8L);
        notes = notes + ("/" + digestCharterRefundRequestRampRes);
        long scoreCharterRefundRequestRes = VTSCharterRefundRequest.scoreCharterRefundRequest(603L, 2042L, 1131L, true);
        score += scoreCharterRefundRequestRes;
        long decodeCharterRefundRequestTurnRes = VTSCharterRefundRequestAdapter.decodeCharterRefundRequestTurn("HOLD");
        score += decodeCharterRefundRequestTurnRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterRefundRequest(String caseId, long units) {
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
