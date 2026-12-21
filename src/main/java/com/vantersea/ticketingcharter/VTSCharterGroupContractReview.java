package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterGroupContract: runs every rule and layer of the entity in steps. */
public final class VTSCharterGroupContractReview {
    private VTSCharterGroupContractReview() {}

    // CharterGroupContract review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterGroupContractTaxiRes = VTSCharterGroupContractSchedule.isDueCharterGroupContractTaxi(units * 3L + 31L, units * 6L + 16L, units * 6L + 23L);
        if (isDueCharterGroupContractTaxiRes) score += 1L;
        long missedRunsCharterGroupContractBeltRes = VTSCharterGroupContractSchedule.missedRunsCharterGroupContractBelt(1512L, 2540L);
        score += missedRunsCharterGroupContractBeltRes;
        List<Long> spreadCharterGroupContractRes = VTSCharterGroupContract.spreadCharterGroupContract(1068L, new ArrayList<>(List.of(48L, 67L, 80L, 26L, 75L)));
        score += spreadCharterGroupContractRes.size();
        String checkpointCharterGroupContractGateRes = VTSCharterGroupContractAuditHook.checkpointCharterGroupContractGate("agent", 449L);
        notes = notes + (";" + checkpointCharterGroupContractGateRes);
        long nextRunCharterGroupContractTailRes = VTSCharterGroupContractSchedule.nextRunCharterGroupContractTail(units * 4L + 1L);
        score += nextRunCharterGroupContractTailRes;
        long countOverCharterGroupContractRes = VTSCharterGroupContract.countOverCharterGroupContract(new ArrayList<>(List.of(units * 8L + 33L, units * 3L + 12L, units * 5L + 10L, units * 6L + 7L)), units * 5L + 12L);
        score += countOverCharterGroupContractRes;
        List<Long> tallyBandsCharterGroupContractRampRes = VTSCharterGroupContractJob.tallyBandsCharterGroupContractRamp(new ArrayList<>(List.of(units * 2L + 34L, units * 6L + 2L, units * 9L + 2L)));
        score += tallyBandsCharterGroupContractRampRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterGroupContractUpgradeRes = VTSCharterGroupContractCalc.turnBufferMinCharterGroupContractUpgrade((double) units * 2.75 + 13.8, (double) units * 2.61 + 11.0, (double) units * 3.8 + 9.1, (double) units * 3.38 + 10.1);
        score += (long) turnBufferMinCharterGroupContractUpgradeRes;
        long runningBalanceCharterGroupContractUpgradeRes = VTSCharterGroupContractJob.runningBalanceCharterGroupContractUpgrade(new ArrayList<>(List.of(9L, 44L, 82L, 88L)), 2893L);
        score += runningBalanceCharterGroupContractUpgradeRes;
        String wrapCharterGroupContractSlotRes = VTSCharterGroupContractAdapter.wrapCharterGroupContractSlot("TAIL", 217L);
        notes = notes + (";" + wrapCharterGroupContractSlotRes);
        double bagExcessFeeCharterGroupContractDispatchRes = VTSCharterGroupContractCalc.bagExcessFeeCharterGroupContractDispatch((double) units * 0.58 + 29.0, (double) units * 2.26 + 10.1, (double) units * 2.11 + 27.8, (double) units * 3.51 + 28.7);
        score += (long) bagExcessFeeCharterGroupContractDispatchRes;
        String slotForCharterGroupContractRes = VTSCharterGroupContract.slotForCharterGroupContract(676L, 2L);
        notes = notes + ("/" + slotForCharterGroupContractRes);
        long checkCharterGroupContractSectorMaskRes = VTSCharterGroupContractValidator.checkCharterGroupContractSectorMask(units * 1L + 27L, units * 1L + 33L);
        score += checkCharterGroupContractSectorMaskRes;
        String stampCharterGroupContractRes = VTSCharterGroupContract.stampCharterGroupContract("agent", "ops", 870L, 1545L);
        notes = notes + ("|" + stampCharterGroupContractRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterGroupContractUpliftRes = VTSCharterGroupContractAuditHook.checkpointCharterGroupContractUplift("batch", 1071L);
        notes = notes + ("|" + checkpointCharterGroupContractUpliftRes);
        String windowNowCharterGroupContractTurnRes = VTSCharterGroupContractSchedule.windowNowCharterGroupContractTurn(715L, 2054L);
        notes = notes + (";" + windowNowCharterGroupContractTurnRes);
        String judgeCharterGroupContractConnectMemberRes = VTSCharterGroupContractPolicy.judgeCharterGroupContractConnectMember(1513L, 1459L, false);
        notes = notes + ("|" + judgeCharterGroupContractConnectMemberRes);
        long envelopeSumCharterGroupContractSlotRes = VTSCharterGroupContractAdapter.envelopeSumCharterGroupContractSlot(new ArrayList<>(List.of(units * 1L + 35L, units * 9L + 22L, units * 5L + 23L, units * 1L + 29L, units * 3L + 38L)));
        score += envelopeSumCharterGroupContractSlotRes;
        long validateCharterGroupContractPaxErrorsRes = VTSCharterGroupContractValidator.validateCharterGroupContractPaxErrors(units * 4L + 17L, units * 6L + 16L);
        score += validateCharterGroupContractPaxErrorsRes;
        String checkpointCharterGroupContractCabinRes = VTSCharterGroupContractAuditHook.checkpointCharterGroupContractCabin("agent", 515L);
        notes = notes + (";" + checkpointCharterGroupContractCabinRes);
        String receiveCharterGroupContractRampStrictRes = VTSCharterGroupContractHandler.receiveCharterGroupContractRampStrict("decline", 2846L, 16L);
        notes = notes + ("/" + receiveCharterGroupContractRampStrictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCharterGroupContractManifestOkRes = VTSCharterGroupContractValidator.validateCharterGroupContractManifestOk(units * 2L + 23L, units * 1L + 37L, units * 1L + 6L);
        if (validateCharterGroupContractManifestOkRes) score += 1L;
        String classifyCharterGroupContractLoadRes = VTSCharterGroupContract.classifyCharterGroupContractLoad((double) units * 0.86 + 10.5, (double) units * 1.71 + 3.0, (double) units * 0.99 + 19.7);
        notes = notes + ("," + classifyCharterGroupContractLoadRes);
        List<Long> apportionCharterGroupContractLinesRes = VTSCharterGroupContract.apportionCharterGroupContractLines(2633L, new ArrayList<>(List.of(12L, 47L, 79L, 72L, 12L)));
        score += apportionCharterGroupContractLinesRes.size();
        long absorbCharterGroupContractWeatherWeightRes = VTSCharterGroupContractHandler.absorbCharterGroupContractWeatherWeight("name", units * 5L + 4L, units * 1L + 17L);
        score += absorbCharterGroupContractWeatherWeightRes;
        long locateCharterGroupContractTwinRes = VTSCharterGroupContract.locateCharterGroupContractTwin(new ArrayList<>(List.of(20L, 78L, 63L)), 2122L, 1754L);
        score += locateCharterGroupContractTwinRes;
        long vetCharterGroupContractTurnMaskRes = VTSCharterGroupContractValidator.vetCharterGroupContractTurnMask(2598L, 256L, 2152L);
        score += vetCharterGroupContractTurnMaskRes;
        boolean canProcessCharterGroupContractRes = VTSCharterGroupContract.canProcessCharterGroupContract(2835L, 1055L, 742L);
        if (canProcessCharterGroupContractRes) score += 1L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterGroupContractGateRes = VTSCharterGroupContractCalc.takeoffMassKgCharterGroupContractGate((double) units * 0.88 + 25.5, (double) units * 1.71 + 7.7, (double) units * 2.35 + 16.7, (double) units * 1.96 + 20.7);
        score += (long) takeoffMassKgCharterGroupContractGateRes;
        long forecastCharterGroupContractRecentRes = VTSCharterGroupContract.forecastCharterGroupContractRecent(new ArrayList<>(List.of(32L, 44L, 11L, 46L, 41L)));
        score += forecastCharterGroupContractRecentRes;
        String windowNowCharterGroupContractCouponRes = VTSCharterGroupContractSchedule.windowNowCharterGroupContractCoupon(units * 1L + 6L, units * 1L + 2L);
        notes = notes + ("|" + windowNowCharterGroupContractCouponRes);
        long longestStreakCharterGroupContractDispatchRes = VTSCharterGroupContractJob.longestStreakCharterGroupContractDispatch(new ArrayList<>(List.of(79L, 72L, 69L)), 2169L);
        score += longestStreakCharterGroupContractDispatchRes;
        String inspectCharterGroupContractSectorNotesRes = VTSCharterGroupContractValidator.inspectCharterGroupContractSectorNotes(units * 4L + 18L, units * 6L + 6L);
        notes = notes + ("/" + inspectCharterGroupContractSectorNotesRes);
        long windowCharterGroupContractMeanRes = VTSCharterGroupContract.windowCharterGroupContractMean(new ArrayList<>(List.of(units * 1L + 27L, units * 1L + 22L, units * 7L + 13L)), units * 4L + 36L);
        score += windowCharterGroupContractMeanRes;
        long receiveCharterGroupContractDispatchAmountRes = VTSCharterGroupContractHandler.receiveCharterGroupContractDispatchAmount("unknown", units * 1L + 24L, units * 5L + 9L);
        score += receiveCharterGroupContractDispatchAmountRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterGroupContractBeltRes = VTSCharterGroupContractMapper.summaryCharterGroupContractBelt(units * 4L + 36L, units * 7L + 19L, units * 6L + 18L);
        notes = notes + (";" + summaryCharterGroupContractBeltRes);
        long screenCharterGroupContractRadarMaskRes = VTSCharterGroupContractValidator.screenCharterGroupContractRadarMask(2525L, 141L);
        score += screenCharterGroupContractRadarMaskRes;
        String encodeCharterGroupContractRadarRes = VTSCharterGroupContractAdapter.encodeCharterGroupContractRadar(1713L);
        notes = notes + (";" + encodeCharterGroupContractRadarRes);
        double tripFuelKgCharterGroupContractTurnRes = VTSCharterGroupContractCalc.tripFuelKgCharterGroupContractTurn((double) units * 3.07 + 15.7, (double) units * 2.35 + 15.5, (double) units * 0.64 + 23.3, (double) units * 1.79 + 6.1);
        score += (long) tripFuelKgCharterGroupContractTurnRes;
        long netDifferenceCharterGroupContractRes = VTSCharterGroupContract.netDifferenceCharterGroupContract(new ArrayList<>(List.of(5L, 49L, 44L, 25L, 31L)), new ArrayList<>(List.of(6L, 47L, 20L, 60L, 54L)), 2294L);
        score += netDifferenceCharterGroupContractRes;
        double loadFactorPctCharterGroupContractLoungeRes = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractLounge((double) units * 0.56 + 6.4, (double) units * 2.21 + 6.7);
        score += (long) loadFactorPctCharterGroupContractLoungeRes;
        double turnBufferMinCharterGroupContractFareRes = VTSCharterGroupContractCalc.turnBufferMinCharterGroupContractFare((double) units * 2.19 + 11.4, (double) units * 3.81 + 21.8, (double) units * 1.59 + 18.6, (double) units * 3.13 + 12.2);
        score += (long) turnBufferMinCharterGroupContractFareRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCharterGroupContractApronAcceptsRes = VTSCharterGroupContractHandler.respondCharterGroupContractApronAccepts("name", units * 7L + 19L, units * 7L + 5L);
        if (respondCharterGroupContractApronAcceptsRes) score += 2L;
        long decodeCharterGroupContractFareRes = VTSCharterGroupContractAdapter.decodeCharterGroupContractFare("HANGAR");
        score += decodeCharterGroupContractFareRes;
        String judgeCharterGroupContractRadarLadderRes = VTSCharterGroupContractPolicy.judgeCharterGroupContractRadarLadder(units * 3L + 23L, units * 3L + 34L);
        notes = notes + ("," + judgeCharterGroupContractRadarLadderRes);
        String summaryCharterGroupContractUpgradeRes = VTSCharterGroupContractMapper.summaryCharterGroupContractUpgrade(units * 2L + 11L, units * 1L + 20L, units * 9L + 4L);
        notes = notes + ("|" + summaryCharterGroupContractUpgradeRes);
        String calendarCharterGroupContractRes = VTSCharterGroupContract.calendarCharterGroupContract(units * 2L + 39L, units * 2L + 30L);
        notes = notes + ("/" + calendarCharterGroupContractRes);
        long trimmedAverageCharterGroupContractRes = VTSCharterGroupContract.trimmedAverageCharterGroupContract(new ArrayList<>(List.of(47L, 52L, 1L, 17L, 16L)), new ArrayList<>(List.of(53L, 4L, 57L)));
        score += trimmedAverageCharterGroupContractRes;
        String digestCharterGroupContractFareRes = VTSCharterGroupContractMapper.digestCharterGroupContractFare(units * 2L + 14L, units * 7L + 34L, units * 3L + 18L);
        notes = notes + ("," + digestCharterGroupContractFareRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterGroupContractCrewRes = VTSCharterGroupContractMapper.summaryCharterGroupContractCrew(units * 6L + 39L, units * 5L + 11L);
        notes = notes + ("|" + summaryCharterGroupContractCrewRes);
        String decideCharterGroupContractDeiceScoreRes = VTSCharterGroupContractPolicy.decideCharterGroupContractDeiceScore(689L, 1715L, 603L);
        notes = notes + ("/" + decideCharterGroupContractDeiceScoreRes);
        double loadFactorPctCharterGroupContractBlockRes = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractBlock((double) units * 0.94 + 14.9, (double) units * 2.27 + 23.4);
        score += (long) loadFactorPctCharterGroupContractBlockRes;
        double bagExcessFeeCharterGroupContractPalletRes = VTSCharterGroupContractCalc.bagExcessFeeCharterGroupContractPallet((double) units * 3.1 + 10.5, (double) units * 1.95 + 13.9, (double) units * 1.94 + 21.9, (double) units * 1.83 + 4.8);
        score += (long) bagExcessFeeCharterGroupContractPalletRes;
        String receiveCharterGroupContractHangarRes = VTSCharterGroupContractHandler.receiveCharterGroupContractHangar("unknown", units * 2L + 19L);
        notes = notes + (";" + receiveCharterGroupContractHangarRes);
        List<Long> tallyBandsCharterGroupContractDispatchRes = VTSCharterGroupContractJob.tallyBandsCharterGroupContractDispatch(new ArrayList<>(List.of(units * 9L + 4L, units * 3L + 25L, units * 9L + 28L, units * 1L + 10L, units * 4L + 15L)));
        score += tallyBandsCharterGroupContractDispatchRes.size();
        String gradeCharterGroupContractRampLadderRes = VTSCharterGroupContractPolicy.gradeCharterGroupContractRampLadder(units * 6L + 38L, units * 7L + 27L);
        notes = notes + (";" + gradeCharterGroupContractRampLadderRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterGroupContractBagNotesRes = VTSCharterGroupContractValidator.checkCharterGroupContractBagNotes(1762L, 465L);
        notes = notes + (";" + checkCharterGroupContractBagNotesRes);
        String rateCharterGroupContractStandLadderRes = VTSCharterGroupContractPolicy.rateCharterGroupContractStandLadder(2890L, 1550L);
        notes = notes + ("/" + rateCharterGroupContractStandLadderRes);
        String snapshotCharterGroupContractHangarRes = VTSCharterGroupContractMapper.snapshotCharterGroupContractHangar(units * 3L + 8L, units * 2L + 22L, units * 7L + 23L);
        notes = notes + ("/" + snapshotCharterGroupContractHangarRes);
        long batchCountCharterGroupContractApronRes = VTSCharterGroupContractJob.batchCountCharterGroupContractApron(new ArrayList<>(List.of(69L, 55L, 64L)), 74L);
        score += batchCountCharterGroupContractApronRes;
        boolean isEligibleCharterGroupContractRes = VTSCharterGroupContract.isEligibleCharterGroupContract(units * 6L + 15L, units * 4L + 9L, units * 7L + 34L);
        if (isEligibleCharterGroupContractRes) score += 7L;
        double loadFactorPctCharterGroupContractHoldRes = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractHold((double) units * 0.7 + 7.4, (double) units * 2.56 + 17.9);
        score += (long) loadFactorPctCharterGroupContractHoldRes;
        long modularCharterGroupContractKeyRes = VTSCharterGroupContract.modularCharterGroupContractKey(2056L);
        score += modularCharterGroupContractKeyRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCharterGroupContractRes = VTSCharterGroupContract.withinLimitCharterGroupContract((double) units * 3.9 + 18.7, (double) units * 3.26 + 24.7, (double) units * 2.25 + 20.5);
        if (withinLimitCharterGroupContractRes) score += 1L;
        List<Long> allocateCharterGroupContractRes = VTSCharterGroupContract.allocateCharterGroupContract(429L, new ArrayList<>(List.of(51L, 83L, 14L)));
        score += allocateCharterGroupContractRes.size();
        long scoreCharterGroupContractRes = VTSCharterGroupContract.scoreCharterGroupContract(units * 3L + 15L, units * 7L + 1L, units * 4L + 37L, (units % 2L) == 1L);
        score += scoreCharterGroupContractRes;
        double bagExcessFeeCharterGroupContractTaxiRes = VTSCharterGroupContractCalc.bagExcessFeeCharterGroupContractTaxi((double) units * 1.0 + 5.6, (double) units * 1.56 + 21.6, (double) units * 1.04 + 4.1, (double) units * 3.03 + 28.3);
        score += (long) bagExcessFeeCharterGroupContractTaxiRes;
        boolean receiveCharterGroupContractLoungeAcceptsRes = VTSCharterGroupContractHandler.receiveCharterGroupContractLoungeAccepts("decline", 314L, 1900L);
        if (receiveCharterGroupContractLoungeAcceptsRes) score += 2L;
        String stampCharterGroupContractWeatherRes = VTSCharterGroupContractAuditHook.stampCharterGroupContractWeather(caseId + "-c", caseId + "-b", units * 5L + 36L, units * 7L + 31L);
        notes = notes + ("," + stampCharterGroupContractWeatherRes);
        long ladderCharterGroupContractChargeRes = VTSCharterGroupContract.ladderCharterGroupContractCharge(units * 2L + 3L, units * 7L + 7L);
        score += ladderCharterGroupContractChargeRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterGroupContractRerouteRes = VTSCharterGroupContractJob.sampledSumCharterGroupContractReroute(new ArrayList<>(List.of(units * 2L + 34L, units * 2L + 32L, units * 4L + 36L)));
        score += sampledSumCharterGroupContractRerouteRes;
        String reactCharterGroupContractMileageRes = VTSCharterGroupContractHandler.reactCharterGroupContractMileage("mileage", 1017L);
        notes = notes + ("," + reactCharterGroupContractMileageRes);
        long decodeCharterGroupContractUpliftRes = VTSCharterGroupContractAdapter.decodeCharterGroupContractUplift("GATE");
        score += decodeCharterGroupContractUpliftRes;
        boolean isDueCharterGroupContractRadarRes = VTSCharterGroupContractSchedule.isDueCharterGroupContractRadar(units * 9L + 39L, units * 6L + 28L, units * 9L + 18L);
        if (isDueCharterGroupContractRadarRes) score += 9L;
        String summaryCharterGroupContractRadarRes = VTSCharterGroupContractMapper.summaryCharterGroupContractRadar(units * 9L + 31L, units * 1L + 23L);
        notes = notes + ("|" + summaryCharterGroupContractRadarRes);
        String checkpointCharterGroupContractTowRes = VTSCharterGroupContractAuditHook.checkpointCharterGroupContractTow("agent", 1505L);
        notes = notes + ("," + checkpointCharterGroupContractTowRes);
        double tripFuelKgCharterGroupContractMealRes = VTSCharterGroupContractCalc.tripFuelKgCharterGroupContractMeal((double) units * 0.61 + 21.5, (double) units * 2.63 + 7.3, (double) units * 3.17 + 12.4, (double) units * 2.29 + 21.4);
        score += (long) tripFuelKgCharterGroupContractMealRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterGroupContractFuelRes = VTSCharterGroupContractHandler.absorbCharterGroupContractFuel("sign", 1393L);
        notes = notes + ("," + absorbCharterGroupContractFuelRes);
        long screenCharterGroupContractBoardingMaskRes = VTSCharterGroupContractValidator.screenCharterGroupContractBoardingMask(945L, 1033L);
        score += screenCharterGroupContractBoardingMaskRes;
        String handleCharterGroupContractLoungeStrictRes = VTSCharterGroupContractHandler.handleCharterGroupContractLoungeStrict("decline", 501L, 29L);
        notes = notes + ("," + handleCharterGroupContractLoungeStrictRes);
        String stampCharterGroupContractFareRes = VTSCharterGroupContractAuditHook.stampCharterGroupContractFare("ops", "agent", 2698L, 2123L);
        notes = notes + (";" + stampCharterGroupContractFareRes);
        String summaryCharterGroupContractMealRes = VTSCharterGroupContractMapper.summaryCharterGroupContractMeal(units * 4L + 26L, units * 4L + 34L);
        notes = notes + ("/" + summaryCharterGroupContractMealRes);
        double reserveFuelKgCharterGroupContractBagRes = VTSCharterGroupContractCalc.reserveFuelKgCharterGroupContractBag((double) units * 1.84 + 11.8, (double) units * 1.91 + 4.9, (double) units * 1.85 + 19.9);
        score += (long) reserveFuelKgCharterGroupContractBagRes;
        long batchCountCharterGroupContractStandRes = VTSCharterGroupContractJob.batchCountCharterGroupContractStand(new ArrayList<>(List.of(26L, 9L, 61L)), 21L);
        score += batchCountCharterGroupContractStandRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterGroupContractGateRes = VTSCharterGroupContractJob.excessCharterGroupContractGate(new ArrayList<>(List.of(56L, 48L, 43L, 52L)), 734L);
        score += excessCharterGroupContractGateRes;
        String summaryCharterGroupContractCabinRes = VTSCharterGroupContractMapper.summaryCharterGroupContractCabin(units * 8L + 3L, units * 2L + 6L, units * 4L + 22L);
        notes = notes + ("|" + summaryCharterGroupContractCabinRes);
        long rankCharterGroupContractRes = VTSCharterGroupContract.rankCharterGroupContract(2710L, 745L, 360L, false);
        score += rankCharterGroupContractRes;
        long averageCharterGroupContractWeightedRes = VTSCharterGroupContract.averageCharterGroupContractWeighted(new ArrayList<>(List.of(50L, 66L, 80L, 12L, 33L)), new ArrayList<>(List.of(77L, 84L, 6L)));
        score += averageCharterGroupContractWeightedRes;
        long envelopeSumCharterGroupContractApronRes = VTSCharterGroupContractAdapter.envelopeSumCharterGroupContractApron(new ArrayList<>(List.of(units * 2L + 20L, units * 6L + 19L, units * 9L + 6L)));
        score += envelopeSumCharterGroupContractApronRes;
        long validateCharterGroupContractGalleyErrorsRes = VTSCharterGroupContractValidator.validateCharterGroupContractGalleyErrors(units * 8L + 24L, units * 8L + 26L);
        score += validateCharterGroupContractGalleyErrorsRes;
        long sampledSumCharterGroupContractHangarRes = VTSCharterGroupContractJob.sampledSumCharterGroupContractHangar(new ArrayList<>(List.of(39L, 2L, 23L, 38L, 63L)));
        score += sampledSumCharterGroupContractHangarRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterGroupContractBeltRes = VTSCharterGroupContractJob.collapseRepeatsCharterGroupContractBelt(new ArrayList<>(List.of(units * 9L + 40L, units * 5L + 7L, units * 7L + 3L, units * 8L + 38L, units * 1L + 20L)));
        score += collapseRepeatsCharterGroupContractBeltRes;
        boolean validateCharterGroupContractCouponRes = VTSCharterGroupContractValidator.validateCharterGroupContractCoupon(1482L, 640L);
        if (validateCharterGroupContractCouponRes) score += 3L;
        String windowForCharterGroupContractRes = VTSCharterGroupContract.windowForCharterGroupContract(units * 9L + 27L, units * 5L + 20L);
        notes = notes + ("," + windowForCharterGroupContractRes);
        String trailCharterGroupContractHangarRes = VTSCharterGroupContractAuditHook.trailCharterGroupContractHangar(caseId + "-b", caseId + "-d", units * 6L + 40L, units * 3L + 36L);
        notes = notes + ("|" + trailCharterGroupContractHangarRes);
        String judgeCharterGroupContractSectorRes = VTSCharterGroupContractPolicy.judgeCharterGroupContractSector(283L, 2093L, 719L);
        notes = notes + ("," + judgeCharterGroupContractSectorRes);
        List<Long> chunkByLoadCharterGroupContractKioskRes = VTSCharterGroupContractJob.chunkByLoadCharterGroupContractKiosk(new ArrayList<>(List.of(units * 3L + 3L, units * 1L + 9L, units * 2L + 13L)), units * 8L + 19L);
        score += chunkByLoadCharterGroupContractKioskRes.size();
        String negotiateCharterGroupContractDispatchRes = VTSCharterGroupContractAdapter.negotiateCharterGroupContractDispatch(74L, "TAXI");
        notes = notes + (";" + negotiateCharterGroupContractDispatchRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterGroupContractFareRes = VTSCharterGroupContractMapper.snapshotCharterGroupContractFare(units * 6L + 27L, units * 6L + 33L, units * 5L + 19L);
        notes = notes + ("|" + snapshotCharterGroupContractFareRes);
        boolean vetCharterGroupContractTailRes = VTSCharterGroupContractValidator.vetCharterGroupContractTail(158L, 2435L);
        if (vetCharterGroupContractTailRes) score += 5L;
        String gradeCharterGroupContractCrewMemberRes = VTSCharterGroupContractPolicy.gradeCharterGroupContractCrewMember(508L, 2398L, false);
        notes = notes + (";" + gradeCharterGroupContractCrewMemberRes);
        String gradeCharterGroupContractStandRes = VTSCharterGroupContractPolicy.gradeCharterGroupContractStand(units * 6L + 36L, units * 3L + 17L, units * 7L + 36L);
        notes = notes + ("|" + gradeCharterGroupContractStandRes);
        String checkpointCharterGroupContractRadarRes = VTSCharterGroupContractAuditHook.checkpointCharterGroupContractRadar("ops", 2879L);
        notes = notes + ("|" + checkpointCharterGroupContractRadarRes);
        long nextOpenDayCharterGroupContractRadarRes = VTSCharterGroupContractSchedule.nextOpenDayCharterGroupContractRadar(2684L, new ArrayList<>(List.of(39L, 89L, 32L, 54L)));
        score += nextOpenDayCharterGroupContractRadarRes;
        long dominantCharterGroupContractLineRes = VTSCharterGroupContract.dominantCharterGroupContractLine(new ArrayList<>(List.of(units * 9L + 2L, units * 2L + 8L, units * 5L + 27L, units * 4L + 12L, units * 8L + 21L)), new ArrayList<>(List.of(units * 3L + 23L, units * 1L + 2L, units * 6L + 8L)));
        score += dominantCharterGroupContractLineRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesCharterGroupContractRes = VTSCharterGroupContract.countSwitchesCharterGroupContract(new ArrayList<>(List.of(units * 9L + 22L, units * 8L + 40L, units * 3L + 24L)));
        score += countSwitchesCharterGroupContractRes;
        String negotiateCharterGroupContractDispatchHangarRes = VTSCharterGroupContractAdapter.negotiateCharterGroupContractDispatchHangar(2591L, "REROUTE");
        notes = notes + (";" + negotiateCharterGroupContractDispatchHangarRes);
        String judgeCharterGroupContractFuelTreeRes = VTSCharterGroupContractPolicy.judgeCharterGroupContractFuelTree(units * 8L + 2L, units * 9L + 11L, units * 2L + 10L);
        notes = notes + ("|" + judgeCharterGroupContractFuelTreeRes);
        long delayCharterGroupContractRetryRes = VTSCharterGroupContract.delayCharterGroupContractRetry(2591L, 94L, 301L);
        score += delayCharterGroupContractRetryRes;
        long sampledSumCharterGroupContractLoadRes = VTSCharterGroupContractJob.sampledSumCharterGroupContractLoad(new ArrayList<>(List.of(units * 2L + 33L, units * 1L + 37L, units * 7L + 38L)));
        score += sampledSumCharterGroupContractLoadRes;
        long longestStreakCharterGroupContractDeiceRes = VTSCharterGroupContractJob.longestStreakCharterGroupContractDeice(new ArrayList<>(List.of(70L, 20L, 15L, 73L)), 550L);
        score += longestStreakCharterGroupContractDeiceRes;
        long cappedAverageCharterGroupContractRes = VTSCharterGroupContract.cappedAverageCharterGroupContract(new ArrayList<>(List.of(27L, 29L, 79L)), new ArrayList<>(List.of(35L, 75L, 77L, 59L, 22L)));
        score += cappedAverageCharterGroupContractRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterGroupContractRampRes = VTSCharterGroupContractSchedule.windowNowCharterGroupContractRamp(2023L, 1782L);
        notes = notes + ("/" + windowNowCharterGroupContractRampRes);
        long batchCountCharterGroupContractWeatherRes = VTSCharterGroupContractJob.batchCountCharterGroupContractWeather(new ArrayList<>(List.of(84L, 55L, 80L, 15L)), 529L);
        score += batchCountCharterGroupContractWeatherRes;
        long vetCharterGroupContractUpliftMaskRes = VTSCharterGroupContractValidator.vetCharterGroupContractUpliftMask(36L, 2284L);
        score += vetCharterGroupContractUpliftMaskRes;
        long inspectCharterGroupContractCouponErrorsRes = VTSCharterGroupContractValidator.inspectCharterGroupContractCouponErrors(units * 3L + 6L, units * 9L + 15L);
        score += inspectCharterGroupContractCouponErrorsRes;
        String wrapCharterGroupContractDeiceRes = VTSCharterGroupContractAdapter.wrapCharterGroupContractDeice("??", units * 3L + 4L);
        notes = notes + (";" + wrapCharterGroupContractDeiceRes);
        double bagExcessFeeCharterGroupContractWeatherRes = VTSCharterGroupContractCalc.bagExcessFeeCharterGroupContractWeather((double) units * 1.11 + 13.3, (double) units * 3.27 + 13.5, (double) units * 1.91 + 12.0, (double) units * 1.63 + 20.7);
        score += (long) bagExcessFeeCharterGroupContractWeatherRes;
        long overflowCostCharterGroupContractRes = VTSCharterGroupContract.overflowCostCharterGroupContract(units * 3L + 32L, units * 5L + 21L);
        score += overflowCostCharterGroupContractRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterGroupContractTaxiRes = VTSCharterGroupContractJob.longestStreakCharterGroupContractTaxi(new ArrayList<>(List.of(units * 5L + 25L, units * 3L + 15L, units * 1L + 32L, units * 3L + 13L, units * 1L + 7L)), units * 6L + 25L);
        score += longestStreakCharterGroupContractTaxiRes;
        boolean isDueCharterGroupContractBoardingRes = VTSCharterGroupContractSchedule.isDueCharterGroupContractBoarding(units * 3L + 4L, units * 4L + 40L, units * 1L + 34L);
        if (isDueCharterGroupContractBoardingRes) score += 4L;
        long quoteCharterGroupContractSlottingFactorRes = VTSCharterGroupContract.quoteCharterGroupContractSlottingFactor(units * 4L + 23L);
        score += quoteCharterGroupContractSlottingFactorRes;
        String routeCharterGroupContractTailScoreRes = VTSCharterGroupContractPolicy.routeCharterGroupContractTailScore(units * 4L + 11L, units * 6L + 28L, units * 6L + 11L);
        notes = notes + ("|" + routeCharterGroupContractTailScoreRes);
        String checkCharterGroupContractBagNotesKioskRes = VTSCharterGroupContractValidator.checkCharterGroupContractBagNotesKiosk(units * 3L + 40L, units * 9L + 8L);
        notes = notes + ("/" + checkCharterGroupContractBagNotesKioskRes);
        long excessCharterGroupContractDeiceRes = VTSCharterGroupContractJob.excessCharterGroupContractDeice(new ArrayList<>(List.of(69L, 21L, 48L)), 925L);
        score += excessCharterGroupContractDeiceRes;
        String routeCharterGroupContractHoldScoreRes = VTSCharterGroupContractPolicy.routeCharterGroupContractHoldScore(units * 9L + 11L, units * 3L + 26L, units * 3L + 19L);
        notes = notes + ("/" + routeCharterGroupContractHoldScoreRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverCharterGroupContractRes = VTSCharterGroupContract.carryOverCharterGroupContract(33L, 875L, 606L);
        score += carryOverCharterGroupContractRes;
        String viewCharterGroupContractUpliftRes = VTSCharterGroupContractMapper.viewCharterGroupContractUplift(units * 3L + 16L, units * 9L + 24L);
        notes = notes + ("," + viewCharterGroupContractUpliftRes);
        long envelopeSumCharterGroupContractCabinRes = VTSCharterGroupContractAdapter.envelopeSumCharterGroupContractCabin(new ArrayList<>(List.of(units * 6L + 14L, units * 8L + 28L, units * 9L + 17L, units * 5L + 9L)));
        score += envelopeSumCharterGroupContractCabinRes;
        double ancillaryShareCharterGroupContractDispatchRes = VTSCharterGroupContractCalc.ancillaryShareCharterGroupContractDispatch((double) units * 2.44 + 22.2, (double) units * 3.51 + 7.2);
        score += (long) ancillaryShareCharterGroupContractDispatchRes;
        String receiveCharterGroupContractTaxiRes = VTSCharterGroupContractHandler.receiveCharterGroupContractTaxi("hangar", units * 8L + 11L);
        notes = notes + ("|" + receiveCharterGroupContractTaxiRes);
        String rateCharterGroupContractRadarMemberRes = VTSCharterGroupContractPolicy.rateCharterGroupContractRadarMember(1522L, 2517L, false);
        notes = notes + ("|" + rateCharterGroupContractRadarMemberRes);
        String negotiateCharterGroupContractRadarRes = VTSCharterGroupContractAdapter.negotiateCharterGroupContractRadar(2079L, "LOUNGE");
        notes = notes + ("|" + negotiateCharterGroupContractRadarRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterGroupContractPushbackWeightRes = VTSCharterGroupContractHandler.respondCharterGroupContractPushbackWeight("sign", 669L, 1675L);
        score += respondCharterGroupContractPushbackWeightRes;
        String judgeCharterGroupContractMileageTreeRes = VTSCharterGroupContractPolicy.judgeCharterGroupContractMileageTree(70L, 2001L, 2080L);
        notes = notes + (";" + judgeCharterGroupContractMileageTreeRes);
        double tripFuelKgCharterGroupContractTaxiRes = VTSCharterGroupContractCalc.tripFuelKgCharterGroupContractTaxi((double) units * 3.52 + 6.5, (double) units * 1.25 + 8.4, (double) units * 2.77 + 23.9, (double) units * 3.59 + 21.7);
        score += (long) tripFuelKgCharterGroupContractTaxiRes;
        String reactCharterGroupContractPaxStrictRes = VTSCharterGroupContractHandler.reactCharterGroupContractPaxStrict("pallet", 2740L, 18L);
        notes = notes + ("|" + reactCharterGroupContractPaxStrictRes);
        long splitCharterGroupContractFeeRes = VTSCharterGroupContract.splitCharterGroupContractFee(782L, 1444L, 2950L);
        score += splitCharterGroupContractFeeRes;
        long bandIndexCharterGroupContractRes = VTSCharterGroupContract.bandIndexCharterGroupContract(706L, new ArrayList<>(List.of(68L, 53L, 58L, 36L)));
        score += bandIndexCharterGroupContractRes;
        long collapseRepeatsCharterGroupContractApronRes = VTSCharterGroupContractJob.collapseRepeatsCharterGroupContractApron(new ArrayList<>(List.of(units * 6L + 11L, units * 5L + 5L, units * 6L + 33L)));
        score += collapseRepeatsCharterGroupContractApronRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterGroupContractRes = VTSCharterGroupContract.auditCharterGroupContract("ops", "ops", 2602L, 1377L);
        notes = notes + (";" + auditCharterGroupContractRes);
        long smoothCharterGroupContractDemandRes = VTSCharterGroupContract.smoothCharterGroupContractDemand(new ArrayList<>(List.of(4L, 86L, 20L, 20L)));
        score += smoothCharterGroupContractDemandRes;
        String gradeCharterGroupContractPaxLadderRes = VTSCharterGroupContractPolicy.gradeCharterGroupContractPaxLadder(units * 1L + 32L, units * 1L + 3L);
        notes = notes + ("|" + gradeCharterGroupContractPaxLadderRes);
        String rateCharterGroupContractFareRes = VTSCharterGroupContractPolicy.rateCharterGroupContractFare(units * 8L + 33L, units * 6L + 16L, units * 3L + 40L);
        notes = notes + ("/" + rateCharterGroupContractFareRes);
        boolean isDueCharterGroupContractRerouteRes = VTSCharterGroupContractSchedule.isDueCharterGroupContractReroute(units * 4L + 2L, units * 5L + 6L, units * 5L + 33L);
        if (isDueCharterGroupContractRerouteRes) score += 7L;
        long sampledSumCharterGroupContractStandRes = VTSCharterGroupContractJob.sampledSumCharterGroupContractStand(new ArrayList<>(List.of(units * 1L + 12L, units * 1L + 36L, units * 5L + 36L, units * 5L + 7L)));
        score += sampledSumCharterGroupContractStandRes;
        String hysteresisCharterGroupContractRes = VTSCharterGroupContract.hysteresisCharterGroupContract(1660L, "batch");
        notes = notes + (";" + hysteresisCharterGroupContractRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterGroupContractDeiceRes = VTSCharterGroupContractSchedule.isDueCharterGroupContractDeice(1853L, 360L, 2904L);
        if (isDueCharterGroupContractDeiceRes) score += 9L;
        String wrapCharterGroupContractCrewRes = VTSCharterGroupContractAdapter.wrapCharterGroupContractCrew("CONNECT", 2357L);
        notes = notes + (";" + wrapCharterGroupContractCrewRes);
        long headroomCharterGroupContractRes = VTSCharterGroupContract.headroomCharterGroupContract(1229L, 1958L);
        score += headroomCharterGroupContractRes;
        long inspectCharterGroupContractGalleyErrorsRes = VTSCharterGroupContractValidator.inspectCharterGroupContractGalleyErrors(units * 3L + 23L, units * 8L + 37L);
        score += inspectCharterGroupContractGalleyErrorsRes;
        long reactCharterGroupContractFareWeightRes = VTSCharterGroupContractHandler.reactCharterGroupContractFareWeight("name", units * 8L + 32L, units * 8L + 34L);
        score += reactCharterGroupContractFareWeightRes;
        long accrueLateCharterGroupContractRes = VTSCharterGroupContract.accrueLateCharterGroupContract(units * 3L + 25L, units * 4L + 28L);
        score += accrueLateCharterGroupContractRes;
        double loadFactorPctCharterGroupContractDeiceRes = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractDeice((double) units * 3.53 + 20.2, (double) units * 1.42 + 19.4);
        score += (long) loadFactorPctCharterGroupContractDeiceRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterGroupContractTowRes = VTSCharterGroupContractHandler.absorbCharterGroupContractTow("decline", units * 7L + 21L);
        notes = notes + ("," + absorbCharterGroupContractTowRes);
        long runningBalanceCharterGroupContractRampRes = VTSCharterGroupContractJob.runningBalanceCharterGroupContractRamp(new ArrayList<>(List.of(units * 1L + 32L, units * 2L + 16L, units * 3L + 2L, units * 2L + 7L, units * 2L + 6L)), units * 1L + 16L);
        score += runningBalanceCharterGroupContractRampRes;
        String vetCharterGroupContractHangarVerdictRes = VTSCharterGroupContractValidator.vetCharterGroupContractHangarVerdict(507L, 2620L);
        notes = notes + (";" + vetCharterGroupContractHangarVerdictRes);
        String negotiateCharterGroupContractApronRes = VTSCharterGroupContractAdapter.negotiateCharterGroupContractApron(454L, "RAMP");
        notes = notes + ("," + negotiateCharterGroupContractApronRes);
        long longestStreakCharterGroupContractGateRes = VTSCharterGroupContractJob.longestStreakCharterGroupContractGate(new ArrayList<>(List.of(units * 4L + 5L, units * 7L + 6L, units * 1L + 23L, units * 4L + 38L, units * 5L + 1L)), units * 9L + 25L);
        score += longestStreakCharterGroupContractGateRes;
        String snapshotCharterGroupContractLoungeRes = VTSCharterGroupContractMapper.snapshotCharterGroupContractLounge(units * 1L + 25L, units * 1L + 10L, units * 5L + 5L);
        notes = notes + ("/" + snapshotCharterGroupContractLoungeRes);
        double loadFactorPctCharterGroupContractTailRes = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractTail((double) units * 3.06 + 19.6, (double) units * 2.81 + 27.6);
        score += (long) loadFactorPctCharterGroupContractTailRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCharterGroupContractRes = VTSCharterGroupContract.ageCharterGroupContract(338L, 884L);
        score += ageCharterGroupContractRes;
        long parityCharterGroupContractRes = VTSCharterGroupContract.parityCharterGroupContract(602L);
        score += parityCharterGroupContractRes;
        long collapseRepeatsCharterGroupContractLoungeRes = VTSCharterGroupContractJob.collapseRepeatsCharterGroupContractLounge(new ArrayList<>(List.of(units * 8L + 24L, units * 6L + 3L, units * 6L + 5L, units * 2L + 39L, units * 8L + 30L)));
        score += collapseRepeatsCharterGroupContractLoungeRes;
        String windowNowCharterGroupContractStandRes = VTSCharterGroupContractSchedule.windowNowCharterGroupContractStand(units * 9L + 9L, units * 2L + 13L);
        notes = notes + (";" + windowNowCharterGroupContractStandRes);
        String viewCharterGroupContractDispatchRes = VTSCharterGroupContractMapper.viewCharterGroupContractDispatch(units * 9L + 21L, units * 3L + 18L);
        notes = notes + ("|" + viewCharterGroupContractDispatchRes);
        long apportionCharterGroupContractRes = VTSCharterGroupContract.apportionCharterGroupContract(1176L, 1466L, 1755L);
        score += apportionCharterGroupContractRes;
        boolean validateCharterGroupContractKioskOkRes = VTSCharterGroupContractValidator.validateCharterGroupContractKioskOk(1759L, 2424L);
        if (validateCharterGroupContractKioskOkRes) score += 9L;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterGroupContract review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterGroupContractBagRes = VTSCharterGroupContractJob.excessCharterGroupContractBag(new ArrayList<>(List.of(units * 7L + 19L, units * 1L + 19L, units * 7L + 39L)), units * 6L + 1L);
        score += excessCharterGroupContractBagRes;
        String decideCharterGroupContractPushbackLadderRes = VTSCharterGroupContractPolicy.decideCharterGroupContractPushbackLadder(units * 6L + 35L, units * 8L + 4L);
        notes = notes + ("/" + decideCharterGroupContractPushbackLadderRes);
        String wrapCharterGroupContractHangarRes = VTSCharterGroupContractAdapter.wrapCharterGroupContractHangar("WEATHER", units * 6L + 20L);
        notes = notes + ("/" + wrapCharterGroupContractHangarRes);
        String decideCharterGroupContractStandScoreRes = VTSCharterGroupContractPolicy.decideCharterGroupContractStandScore(units * 6L + 36L, units * 8L + 28L, units * 7L + 5L);
        notes = notes + (";" + decideCharterGroupContractStandScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterGroupContract(String caseId, long units) {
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
