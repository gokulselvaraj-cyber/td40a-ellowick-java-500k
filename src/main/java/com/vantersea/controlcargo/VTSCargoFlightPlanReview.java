package com.vantersea.controlcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoFlightPlan: runs every rule and layer of the entity in steps. */
public final class VTSCargoFlightPlanReview {
    private VTSCargoFlightPlanReview() {}

    // CargoFlightPlan review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoFlightPlanHoldScoreRes = VTSCargoFlightPlanPolicy.decideCargoFlightPlanHoldScore(units * 5L + 17L, units * 8L + 13L, units * 3L + 6L);
        notes = notes + ("|" + decideCargoFlightPlanHoldScoreRes);
        long carryOverCargoFlightPlanRes = VTSCargoFlightPlan.carryOverCargoFlightPlan(153L, 2176L, 2626L);
        score += carryOverCargoFlightPlanRes;
        long bandIndexCargoFlightPlanRes = VTSCargoFlightPlan.bandIndexCargoFlightPlan(units * 5L + 38L, new ArrayList<>(List.of(units * 8L + 22L, units * 2L + 4L, units * 9L + 39L, units * 2L + 1L)));
        score += bandIndexCargoFlightPlanRes;
        String negotiateCargoFlightPlanSlotRes = VTSCargoFlightPlanAdapter.negotiateCargoFlightPlanSlot(940L, "APRON");
        notes = notes + ("/" + negotiateCargoFlightPlanSlotRes);
        String wrapCargoFlightPlanTaxiRes = VTSCargoFlightPlanAdapter.wrapCargoFlightPlanTaxi("??", units * 9L + 22L);
        notes = notes + ("/" + wrapCargoFlightPlanTaxiRes);
        String stateOfServiceCargoFlightPlanRes = VTSCargoFlightPlan.stateOfServiceCargoFlightPlan(2010L, 116L);
        notes = notes + ("," + stateOfServiceCargoFlightPlanRes);
        long priceCargoFlightPlanPlanRatioRes = VTSCargoFlightPlan.priceCargoFlightPlanPlanRatio(1329L);
        score += priceCargoFlightPlanPlanRatioRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoFlightPlanMileageRes = VTSCargoFlightPlanJob.longestStreakCargoFlightPlanMileage(new ArrayList<>(List.of(units * 2L + 11L, units * 2L + 8L, units * 4L + 27L)), units * 7L + 18L);
        score += longestStreakCargoFlightPlanMileageRes;
        boolean isDueCargoFlightPlanTailRes = VTSCargoFlightPlanSchedule.isDueCargoFlightPlanTail(units * 1L + 27L, units * 4L + 21L, units * 1L + 3L);
        if (isDueCargoFlightPlanTailRes) score += 9L;
        String viewCargoFlightPlanRampRes = VTSCargoFlightPlanMapper.viewCargoFlightPlanRamp(units * 3L + 7L, units * 3L + 12L);
        notes = notes + ("/" + viewCargoFlightPlanRampRes);
        String checkpointCargoFlightPlanTowRes = VTSCargoFlightPlanAuditHook.checkpointCargoFlightPlanTow("ops", 105L);
        notes = notes + (";" + checkpointCargoFlightPlanTowRes);
        String handleCargoFlightPlanRampRes = VTSCargoFlightPlanHandler.handleCargoFlightPlanRamp("accept", 503L);
        notes = notes + ("/" + handleCargoFlightPlanRampRes);
        long longestStreakCargoFlightPlanSlottingRes = VTSCargoFlightPlanJob.longestStreakCargoFlightPlanSlotting(new ArrayList<>(List.of(5L, 84L, 33L)), 1695L);
        score += longestStreakCargoFlightPlanSlottingRes;
        double ancillaryShareCargoFlightPlanGateRes = VTSCargoFlightPlanCalc.ancillaryShareCargoFlightPlanGate((double) units * 1.76 + 10.5, (double) units * 3.37 + 18.6);
        score += (long) ancillaryShareCargoFlightPlanGateRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoFlightPlanLoungeLadderRes = VTSCargoFlightPlanPolicy.classifyCargoFlightPlanLoungeLadder(units * 1L + 39L, units * 1L + 24L);
        notes = notes + ("/" + classifyCargoFlightPlanLoungeLadderRes);
        boolean isDueCargoFlightPlanStandRes = VTSCargoFlightPlanSchedule.isDueCargoFlightPlanStand(2675L, 1407L, 424L);
        if (isDueCargoFlightPlanStandRes) score += 7L;
        String auditCargoFlightPlanHangarRes = VTSCargoFlightPlanAuditHook.auditCargoFlightPlanHangar("desk", "desk", 1412L, 535L);
        notes = notes + ("|" + auditCargoFlightPlanHangarRes);
        String hysteresisCargoFlightPlanRes = VTSCargoFlightPlan.hysteresisCargoFlightPlan(110L, "ops");
        notes = notes + ("," + hysteresisCargoFlightPlanRes);
        long countOverCargoFlightPlanRes = VTSCargoFlightPlan.countOverCargoFlightPlan(new ArrayList<>(List.of(25L, 51L, 8L)), 2006L);
        score += countOverCargoFlightPlanRes;
        String absorbCargoFlightPlanDispatchStrictRes = VTSCargoFlightPlanHandler.absorbCargoFlightPlanDispatchStrict("slot", 1533L, 18L);
        notes = notes + ("," + absorbCargoFlightPlanDispatchStrictRes);
        long weighCargoFlightPlanAgingRes = VTSCargoFlightPlan.weighCargoFlightPlanAging(units * 7L + 10L, units * 8L + 8L);
        score += weighCargoFlightPlanAgingRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoFlightPlanMealRes = VTSCargoFlightPlanJob.tallyBandsCargoFlightPlanMeal(new ArrayList<>(List.of(units * 8L + 27L, units * 4L + 35L, units * 3L + 39L, units * 1L + 3L)));
        score += tallyBandsCargoFlightPlanMealRes.size();
        long envelopeSumCargoFlightPlanMileageRes = VTSCargoFlightPlanAdapter.envelopeSumCargoFlightPlanMileage(new ArrayList<>(List.of(units * 5L + 4L, units * 7L + 4L, units * 4L + 40L, units * 6L + 25L)));
        score += envelopeSumCargoFlightPlanMileageRes;
        long splitCargoFlightPlanCreditRes = VTSCargoFlightPlan.splitCargoFlightPlanCredit(units * 9L + 20L, units * 6L + 20L, units * 2L + 11L);
        score += splitCargoFlightPlanCreditRes;
        String digestCargoFlightPlanWeatherRes = VTSCargoFlightPlanMapper.digestCargoFlightPlanWeather("", units * 6L + 37L, units * 3L + 11L);
        notes = notes + ("|" + digestCargoFlightPlanWeatherRes);
        boolean checkCargoFlightPlanFuelRes = VTSCargoFlightPlanValidator.checkCargoFlightPlanFuel(1872L, 1869L);
        if (checkCargoFlightPlanFuelRes) score += 8L;
        String stampCargoFlightPlanFareRes = VTSCargoFlightPlanAuditHook.stampCargoFlightPlanFare("desk", "agent", 1542L, 705L);
        notes = notes + ("," + stampCargoFlightPlanFareRes);
        String digestCargoFlightPlanLoadRes = VTSCargoFlightPlanMapper.digestCargoFlightPlanLoad(units * 3L + 29L, "A1", units * 1L + 14L);
        notes = notes + ("," + digestCargoFlightPlanLoadRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoFlightPlanPushbackRes = VTSCargoFlightPlanCalc.crewDutyHoursCargoFlightPlanPushback((double) units * 2.6 + 20.4, (double) units * 2.92 + 23.6, (double) units * 0.83 + 17.3);
        score += (long) crewDutyHoursCargoFlightPlanPushbackRes;
        long averageCargoFlightPlanWeightedRes = VTSCargoFlightPlan.averageCargoFlightPlanWeighted(new ArrayList<>(List.of(25L, 11L, 38L)), new ArrayList<>(List.of(22L, 70L, 32L)));
        score += averageCargoFlightPlanWeightedRes;
        double delayCompensationCargoFlightPlanHoldRes = VTSCargoFlightPlanCalc.delayCompensationCargoFlightPlanHold((double) units * 2.41 + 14.5, (double) units * 1.08 + 21.0, (double) units * 2.83 + 13.3, (double) units * 2.76 + 14.7, (double) units * 2.1 + 15.5);
        score += (long) delayCompensationCargoFlightPlanHoldRes;
        boolean validateCargoFlightPlanCrewOkRes = VTSCargoFlightPlanValidator.validateCargoFlightPlanCrewOk(2676L, 1568L);
        if (validateCargoFlightPlanCrewOkRes) score += 3L;
        double loadFactorPctCargoFlightPlanDispatchRes = VTSCargoFlightPlanCalc.loadFactorPctCargoFlightPlanDispatch((double) units * 2.28 + 3.0, (double) units * 2.11 + 30.0);
        score += (long) loadFactorPctCargoFlightPlanDispatchRes;
        long smoothCargoFlightPlanDemandRes = VTSCargoFlightPlan.smoothCargoFlightPlanDemand(new ArrayList<>(List.of(33L, 67L, 85L)));
        score += smoothCargoFlightPlanDemandRes;
        double crewDutyHoursCargoFlightPlanUpliftRes = VTSCargoFlightPlanCalc.crewDutyHoursCargoFlightPlanUplift((double) units * 1.5 + 26.5, (double) units * 2.42 + 11.1, (double) units * 2.59 + 20.0);
        score += (long) crewDutyHoursCargoFlightPlanUpliftRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoFlightPlanLoadRes = VTSCargoFlightPlanJob.sampledSumCargoFlightPlanLoad(new ArrayList<>(List.of(units * 8L + 35L, units * 7L + 5L, units * 9L + 35L, units * 9L + 10L)));
        score += sampledSumCargoFlightPlanLoadRes;
        String inspectCargoFlightPlanBeltNotesRes = VTSCargoFlightPlanValidator.inspectCargoFlightPlanBeltNotes(units * 1L + 11L, units * 2L + 34L);
        notes = notes + (";" + inspectCargoFlightPlanBeltNotesRes);
        long trendCargoFlightPlanOutlookRes = VTSCargoFlightPlan.trendCargoFlightPlanOutlook(new ArrayList<>(List.of(61L, 28L, 62L, 72L, 81L)), 414L);
        score += trendCargoFlightPlanOutlookRes;
        String rateCargoFlightPlanGalleyScoreRes = VTSCargoFlightPlanPolicy.rateCargoFlightPlanGalleyScore(units * 7L + 20L, units * 1L + 4L, units * 8L + 11L);
        notes = notes + ("/" + rateCargoFlightPlanGalleyScoreRes);
        double bagExcessFeeCargoFlightPlanCabinRes = VTSCargoFlightPlanCalc.bagExcessFeeCargoFlightPlanCabin((double) units * 3.18 + 17.4, (double) units * 1.95 + 15.2, (double) units * 0.62 + 24.1, (double) units * 2.29 + 10.6);
        score += (long) bagExcessFeeCargoFlightPlanCabinRes;
        long runningBalanceCargoFlightPlanGateRes = VTSCargoFlightPlanJob.runningBalanceCargoFlightPlanGate(new ArrayList<>(List.of(1L, 81L, 28L)), 2359L);
        score += runningBalanceCargoFlightPlanGateRes;
        String windowForCargoFlightPlanRes = VTSCargoFlightPlan.windowForCargoFlightPlan(1110L, 4L);
        notes = notes + ("," + windowForCargoFlightPlanRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoFlightPlanWeatherRes = VTSCargoFlightPlanPolicy.classifyCargoFlightPlanWeather(units * 3L + 13L, units * 5L + 26L, units * 2L + 9L);
        notes = notes + (";" + classifyCargoFlightPlanWeatherRes);
        long excessCargoFlightPlanFuelRes = VTSCargoFlightPlanJob.excessCargoFlightPlanFuel(new ArrayList<>(List.of(units * 8L + 16L, units * 1L + 17L, units * 2L + 26L)), units * 9L + 34L);
        score += excessCargoFlightPlanFuelRes;
        long decodeCargoFlightPlanSectorRes = VTSCargoFlightPlanAdapter.decodeCargoFlightPlanSector("TAIL");
        score += decodeCargoFlightPlanSectorRes;
        long luhnCargoFlightPlanReferenceRes = VTSCargoFlightPlan.luhnCargoFlightPlanReference(units * 2L + 31L);
        score += luhnCargoFlightPlanReferenceRes;
        String settledStateCargoFlightPlanRes = VTSCargoFlightPlan.settledStateCargoFlightPlan(new ArrayList<>(List.of(units * 5L + 2L, units * 2L + 29L, units * 5L + 29L, units * 3L + 9L)));
        notes = notes + (";" + settledStateCargoFlightPlanRes);
        String exportCargoFlightPlanLoadRes = VTSCargoFlightPlanMapper.exportCargoFlightPlanLoad(units * 5L + 30L, "B2");
        notes = notes + ("/" + exportCargoFlightPlanLoadRes);
        long dominantCargoFlightPlanLineRes = VTSCargoFlightPlan.dominantCargoFlightPlanLine(new ArrayList<>(List.of(20L, 71L, 55L, 71L, 4L)), new ArrayList<>(List.of(54L, 17L, 47L)));
        score += dominantCargoFlightPlanLineRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoFlightPlanLoadRes = VTSCargoFlightPlanCalc.delayCompensationCargoFlightPlanLoad((double) units * 3.28 + 3.7, (double) units * 2.28 + 7.7, (double) units * 2.79 + 23.2, (double) units * 3.09 + 18.5, (double) units * 0.8 + 2.1);
        score += (long) delayCompensationCargoFlightPlanLoadRes;
        List<Long> apportionCargoFlightPlanLinesRes = VTSCargoFlightPlan.apportionCargoFlightPlanLines(2724L, new ArrayList<>(List.of(57L, 49L, 74L, 85L)));
        score += apportionCargoFlightPlanLinesRes.size();
        double tripFuelKgCargoFlightPlanMealRes = VTSCargoFlightPlanCalc.tripFuelKgCargoFlightPlanMeal((double) units * 1.94 + 3.4, (double) units * 0.6 + 8.7, (double) units * 3.21 + 3.4, (double) units * 3.41 + 21.1);
        score += (long) tripFuelKgCargoFlightPlanMealRes;
        long roundedPriceCargoFlightPlanRes = VTSCargoFlightPlan.roundedPriceCargoFlightPlan(427L, 2246L, false);
        score += roundedPriceCargoFlightPlanRes;
        long absorbCargoFlightPlanRampWeightRes = VTSCargoFlightPlanHandler.absorbCargoFlightPlanRampWeight("close", 2149L, 945L);
        score += absorbCargoFlightPlanRampWeightRes;
        String negotiateCargoFlightPlanTurnRes = VTSCargoFlightPlanAdapter.negotiateCargoFlightPlanTurn(2558L, "FUEL");
        notes = notes + (";" + negotiateCargoFlightPlanTurnRes);
        double loadFactorPctCargoFlightPlanLoungeRes = VTSCargoFlightPlanCalc.loadFactorPctCargoFlightPlanLounge((double) units * 3.15 + 5.7, (double) units * 2.26 + 22.1);
        score += (long) loadFactorPctCargoFlightPlanLoungeRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoFlightPlanManifestRes = VTSCargoFlightPlanJob.sampledSumCargoFlightPlanManifest(new ArrayList<>(List.of(units * 2L + 27L, units * 4L + 8L, units * 9L + 17L, units * 9L + 29L, units * 6L + 31L)));
        score += sampledSumCargoFlightPlanManifestRes;
        long unmatchedCargoFlightPlanRes = VTSCargoFlightPlan.unmatchedCargoFlightPlan(new ArrayList<>(List.of(49L, 22L, 39L)), new ArrayList<>(List.of(78L, 60L, 38L, 1L)), 2539L);
        score += unmatchedCargoFlightPlanRes;
        double takeoffMassKgCargoFlightPlanLoungeRes = VTSCargoFlightPlanCalc.takeoffMassKgCargoFlightPlanLounge((double) units * 1.72 + 17.5, (double) units * 2.76 + 27.1, (double) units * 3.37 + 4.7, (double) units * 3.38 + 9.6);
        score += (long) takeoffMassKgCargoFlightPlanLoungeRes;
        long respondCargoFlightPlanMileageWeightRes = VTSCargoFlightPlanHandler.respondCargoFlightPlanMileageWeight("amend", 2010L, 902L);
        score += respondCargoFlightPlanMileageWeightRes;
        long bucketCargoFlightPlanRes = VTSCargoFlightPlan.bucketCargoFlightPlan(1230L, 2335L);
        score += bucketCargoFlightPlanRes;
        String classifyCargoFlightPlanMealScoreRes = VTSCargoFlightPlanPolicy.classifyCargoFlightPlanMealScore(273L, 78L, 2168L);
        notes = notes + ("," + classifyCargoFlightPlanMealScoreRes);
        boolean absorbCargoFlightPlanBagAcceptsRes = VTSCargoFlightPlanHandler.absorbCargoFlightPlanBagAccepts("accept", 1037L, 3000L);
        if (absorbCargoFlightPlanBagAcceptsRes) score += 9L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoFlightPlanRerouteRes = VTSCargoFlightPlanAuditHook.checkpointCargoFlightPlanReroute("ops", 838L);
        notes = notes + ("|" + checkpointCargoFlightPlanRerouteRes);
        long longestStreakCargoFlightPlanSlotRes = VTSCargoFlightPlanJob.longestStreakCargoFlightPlanSlot(new ArrayList<>(List.of(units * 9L + 29L, units * 1L + 2L, units * 9L + 10L, units * 4L + 27L, units * 7L + 24L)), units * 4L + 17L);
        score += longestStreakCargoFlightPlanSlotRes;
        String digestCargoFlightPlanCabinRes = VTSCargoFlightPlanMapper.digestCargoFlightPlanCabin(units * 8L + 30L, "");
        notes = notes + ("|" + digestCargoFlightPlanCabinRes);
        double ancillaryShareCargoFlightPlanConnectRes = VTSCargoFlightPlanCalc.ancillaryShareCargoFlightPlanConnect((double) units * 2.44 + 3.0, (double) units * 3.93 + 9.2);
        score += (long) ancillaryShareCargoFlightPlanConnectRes;
        long nextRunCargoFlightPlanPushbackRes = VTSCargoFlightPlanSchedule.nextRunCargoFlightPlanPushback(262L);
        score += nextRunCargoFlightPlanPushbackRes;
        String viewCargoFlightPlanApronRes = VTSCargoFlightPlanMapper.viewCargoFlightPlanApron(units * 1L + 20L, units * 2L + 10L, "A1");
        notes = notes + ("/" + viewCargoFlightPlanApronRes);
        long checkCargoFlightPlanDispatchErrorsRes = VTSCargoFlightPlanValidator.checkCargoFlightPlanDispatchErrors(units * 8L + 27L, units * 9L + 28L);
        score += checkCargoFlightPlanDispatchErrorsRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoFlightPlanHoldScoreRes = VTSCargoFlightPlanPolicy.judgeCargoFlightPlanHoldScore(units * 8L + 18L, units * 7L + 1L, units * 2L + 16L);
        notes = notes + ("|" + judgeCargoFlightPlanHoldScoreRes);
        String reactCargoFlightPlanApronStrictRes = VTSCargoFlightPlanHandler.reactCargoFlightPlanApronStrict("close", 1537L, 22L);
        notes = notes + ("|" + reactCargoFlightPlanApronStrictRes);
        long inspectCargoFlightPlanPalletErrorsRes = VTSCargoFlightPlanValidator.inspectCargoFlightPlanPalletErrors(units * 7L + 20L, units * 7L + 8L);
        score += inspectCargoFlightPlanPalletErrorsRes;
        long respondCargoFlightPlanRampWeightRes = VTSCargoFlightPlanHandler.respondCargoFlightPlanRampWeight("uplift", units * 8L + 28L, units * 4L + 23L);
        score += respondCargoFlightPlanRampWeightRes;
        boolean screenCargoFlightPlanFareOkRes = VTSCargoFlightPlanValidator.screenCargoFlightPlanFareOk(units * 9L + 9L, units * 5L + 1L);
        if (screenCargoFlightPlanFareOkRes) score += 6L;
        long screenCargoFlightPlanPaxErrorsRes = VTSCargoFlightPlanValidator.screenCargoFlightPlanPaxErrors(units * 4L + 14L, units * 4L + 21L);
        score += screenCargoFlightPlanPaxErrorsRes;
        long absorbCargoFlightPlanTowAmountRes = VTSCargoFlightPlanHandler.absorbCargoFlightPlanTowAmount("accept", units * 1L + 27L, units * 3L + 3L);
        score += absorbCargoFlightPlanTowAmountRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoFlightPlanFuelRes = VTSCargoFlightPlanAdapter.negotiateCargoFlightPlanFuel(423L, "BLOCK");
        notes = notes + ("/" + negotiateCargoFlightPlanFuelRes);
        long spreadOfCargoFlightPlanConnectHoldRes = VTSCargoFlightPlanJob.spreadOfCargoFlightPlanConnectHold(new ArrayList<>(List.of(units * 7L + 4L, units * 8L + 5L, units * 2L + 20L)));
        score += spreadOfCargoFlightPlanConnectHoldRes;
        String vetCargoFlightPlanConnectVerdictRes = VTSCargoFlightPlanValidator.vetCargoFlightPlanConnectVerdict(2334L, 2189L);
        notes = notes + ("/" + vetCargoFlightPlanConnectVerdictRes);
        String inspectCargoFlightPlanMealVerdictRes = VTSCargoFlightPlanValidator.inspectCargoFlightPlanMealVerdict(1347L, 2419L);
        notes = notes + ("," + inspectCargoFlightPlanMealVerdictRes);
        String decideCargoFlightPlanTailMemberRes = VTSCargoFlightPlanPolicy.decideCargoFlightPlanTailMember(554L, 706L, true);
        notes = notes + ("|" + decideCargoFlightPlanTailMemberRes);
        long spreadOfCargoFlightPlanSlotRes = VTSCargoFlightPlanJob.spreadOfCargoFlightPlanSlot(new ArrayList<>(List.of(49L, 22L, 18L, 74L)));
        score += spreadOfCargoFlightPlanSlotRes;
        long decodeCargoFlightPlanBlockRes = VTSCargoFlightPlanAdapter.decodeCargoFlightPlanBlock("TAIL");
        score += decodeCargoFlightPlanBlockRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoFlightPlanRerouteRes = VTSCargoFlightPlanCalc.turnBufferMinCargoFlightPlanReroute((double) units * 1.97 + 24.6, (double) units * 1.9 + 3.0, (double) units * 2.95 + 20.0, (double) units * 0.75 + 25.7);
        score += (long) turnBufferMinCargoFlightPlanRerouteRes;
        long nextRunCargoFlightPlanTowRes = VTSCargoFlightPlanSchedule.nextRunCargoFlightPlanTow(1195L);
        score += nextRunCargoFlightPlanTowRes;
        String encodeCargoFlightPlanRampRes = VTSCargoFlightPlanAdapter.encodeCargoFlightPlanRamp(units * 9L + 1L);
        notes = notes + ("/" + encodeCargoFlightPlanRampRes);
        long cappedAverageCargoFlightPlanRes = VTSCargoFlightPlan.cappedAverageCargoFlightPlan(new ArrayList<>(List.of(71L, 19L, 63L)), new ArrayList<>(List.of(71L, 49L, 14L, 20L)));
        score += cappedAverageCargoFlightPlanRes;
        String routeCargoFlightPlanUpgradeRes = VTSCargoFlightPlanPolicy.routeCargoFlightPlanUpgrade(1268L, 1732L, 224L);
        notes = notes + ("|" + routeCargoFlightPlanUpgradeRes);
        double ancillaryShareCargoFlightPlanTaxiRes = VTSCargoFlightPlanCalc.ancillaryShareCargoFlightPlanTaxi((double) units * 2.33 + 19.6, (double) units * 3.62 + 25.2);
        score += (long) ancillaryShareCargoFlightPlanTaxiRes;
        boolean reactCargoFlightPlanDeiceAcceptsRes = VTSCargoFlightPlanHandler.reactCargoFlightPlanDeiceAccepts("bag", 2839L, 2795L);
        if (reactCargoFlightPlanDeiceAcceptsRes) score += 1L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoFlightPlanHangarRes = VTSCargoFlightPlanMapper.digestCargoFlightPlanHangar("A1", units * 1L + 27L, units * 1L + 22L);
        notes = notes + (";" + digestCargoFlightPlanHangarRes);
        long longestStreakCargoFlightPlanManifestRes = VTSCargoFlightPlanJob.longestStreakCargoFlightPlanManifest(new ArrayList<>(List.of(22L, 88L, 36L)), 1122L);
        score += longestStreakCargoFlightPlanManifestRes;
        long reconcileCargoFlightPlanRes = VTSCargoFlightPlan.reconcileCargoFlightPlan(new ArrayList<>(List.of(units * 2L + 1L, units * 2L + 26L, units * 4L + 36L, units * 3L + 10L, units * 6L + 33L)), new ArrayList<>(List.of(units * 7L + 2L, units * 1L + 10L, units * 4L + 24L)), units * 4L + 2L);
        score += reconcileCargoFlightPlanRes;
        List<Long> tallyBandsCargoFlightPlanWeatherRes = VTSCargoFlightPlanJob.tallyBandsCargoFlightPlanWeather(new ArrayList<>(List.of(units * 8L + 36L, units * 4L + 22L, units * 1L + 13L, units * 9L + 18L, units * 6L + 20L)));
        score += tallyBandsCargoFlightPlanWeatherRes.size();
        long quoteCargoFlightPlanFlightRatioRes = VTSCargoFlightPlan.quoteCargoFlightPlanFlightRatio(units * 4L + 5L);
        score += quoteCargoFlightPlanFlightRatioRes;
        String rateCargoFlightPlanTowLadderRes = VTSCargoFlightPlanPolicy.rateCargoFlightPlanTowLadder(441L, 977L);
        notes = notes + ("/" + rateCargoFlightPlanTowLadderRes);
        long batchCountCargoFlightPlanBoardingRes = VTSCargoFlightPlanJob.batchCountCargoFlightPlanBoarding(new ArrayList<>(List.of(81L, 73L, 25L, 73L, 71L)), 2678L);
        score += batchCountCargoFlightPlanBoardingRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoFlightPlanBoardingRes = VTSCargoFlightPlanAuditHook.auditCargoFlightPlanBoarding(caseId + "-c", caseId + "-a", units * 3L + 11L, units * 8L + 38L);
        notes = notes + ("/" + auditCargoFlightPlanBoardingRes);
        long decayedCargoFlightPlanBalanceRes = VTSCargoFlightPlan.decayedCargoFlightPlanBalance(2513L, 2704L);
        score += decayedCargoFlightPlanBalanceRes;
        String checkCargoFlightPlanGateVerdictRes = VTSCargoFlightPlanValidator.checkCargoFlightPlanGateVerdict(2011L, 989L);
        notes = notes + ("/" + checkCargoFlightPlanGateVerdictRes);
        long absorbCargoFlightPlanGateAmountRes = VTSCargoFlightPlanHandler.absorbCargoFlightPlanGateAmount("unknown", 2487L, 595L);
        score += absorbCargoFlightPlanGateAmountRes;
        String rateCargoFlightPlanPushbackTreeRes = VTSCargoFlightPlanPolicy.rateCargoFlightPlanPushbackTree(units * 7L + 25L, units * 2L + 39L, units * 9L + 38L);
        notes = notes + (";" + rateCargoFlightPlanPushbackTreeRes);
        String checkCargoFlightPlanTurnNotesRes = VTSCargoFlightPlanValidator.checkCargoFlightPlanTurnNotes(1935L, 103L);
        notes = notes + ("|" + checkCargoFlightPlanTurnNotesRes);
        String decideCargoFlightPlanHangarMemberRes = VTSCargoFlightPlanPolicy.decideCargoFlightPlanHangarMember(units * 6L + 17L, units * 8L + 23L, (units % 2L) == 1L);
        notes = notes + ("," + decideCargoFlightPlanHangarMemberRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoFlightPlanRampRes = VTSCargoFlightPlanCalc.crewDutyHoursCargoFlightPlanRamp((double) units * 3.3 + 23.2, (double) units * 1.45 + 13.2, (double) units * 3.2 + 6.7);
        score += (long) crewDutyHoursCargoFlightPlanRampRes;
        List<Long> tallyBandsCargoFlightPlanStandRes = VTSCargoFlightPlanJob.tallyBandsCargoFlightPlanStand(new ArrayList<>(List.of(units * 2L + 26L, units * 9L + 34L, units * 1L + 19L, units * 1L + 28L)));
        score += tallyBandsCargoFlightPlanStandRes.size();
        String encodeCargoFlightPlanTailRes = VTSCargoFlightPlanAdapter.encodeCargoFlightPlanTail(units * 3L + 40L);
        notes = notes + ("," + encodeCargoFlightPlanTailRes);
        String checkpointCargoFlightPlanMileageRes = VTSCargoFlightPlanAuditHook.checkpointCargoFlightPlanMileage("ops", 2065L);
        notes = notes + ("," + checkpointCargoFlightPlanMileageRes);
        String screenCargoFlightPlanSlotNotesRes = VTSCargoFlightPlanValidator.screenCargoFlightPlanSlotNotes(units * 6L + 16L, units * 4L + 4L);
        notes = notes + ("|" + screenCargoFlightPlanSlotNotesRes);
        String windowNowCargoFlightPlanStandRes = VTSCargoFlightPlanSchedule.windowNowCargoFlightPlanStand(units * 7L + 20L, units * 5L + 19L);
        notes = notes + ("," + windowNowCargoFlightPlanStandRes);
        boolean isDueCargoFlightPlanSlottingRes = VTSCargoFlightPlanSchedule.isDueCargoFlightPlanSlotting(units * 9L + 28L, units * 6L + 15L, units * 9L + 5L);
        if (isDueCargoFlightPlanSlottingRes) score += 2L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoFlightPlanRadarAmountRes = VTSCargoFlightPlanHandler.handleCargoFlightPlanRadarAmount("accept", 634L, 277L);
        score += handleCargoFlightPlanRadarAmountRes;
        List<Long> tallyBandsCargoFlightPlanCouponRes = VTSCargoFlightPlanJob.tallyBandsCargoFlightPlanCoupon(new ArrayList<>(List.of(units * 2L + 24L, units * 5L + 24L, units * 7L + 32L, units * 1L + 31L)));
        score += tallyBandsCargoFlightPlanCouponRes.size();
        long freeUnitCargoFlightPlanRes = VTSCargoFlightPlan.freeUnitCargoFlightPlan(units * 7L + 8L, units * 8L + 20L);
        score += freeUnitCargoFlightPlanRes;
        String viewCargoFlightPlanMealRes = VTSCargoFlightPlanMapper.viewCargoFlightPlanMeal("A1", units * 7L + 2L);
        notes = notes + ("|" + viewCargoFlightPlanMealRes);
        String slotForCargoFlightPlanRes = VTSCargoFlightPlan.slotForCargoFlightPlan(1091L, 6L);
        notes = notes + (";" + slotForCargoFlightPlanRes);
        long decodeCargoFlightPlanBeltRes = VTSCargoFlightPlanAdapter.decodeCargoFlightPlanBelt("CLOSED");
        score += decodeCargoFlightPlanBeltRes;
        String decideCargoFlightPlanGalleyLadderRes = VTSCargoFlightPlanPolicy.decideCargoFlightPlanGalleyLadder(1650L, 2647L);
        notes = notes + ("|" + decideCargoFlightPlanGalleyLadderRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long delayCargoFlightPlanRetryRes = VTSCargoFlightPlan.delayCargoFlightPlanRetry(2758L, 2270L, 2524L);
        score += delayCargoFlightPlanRetryRes;
        long spreadOfCargoFlightPlanPushbackRes = VTSCargoFlightPlanJob.spreadOfCargoFlightPlanPushback(new ArrayList<>(List.of(88L, 90L, 53L, 22L)));
        score += spreadOfCargoFlightPlanPushbackRes;
        String trailCargoFlightPlanHoldRes = VTSCargoFlightPlanAuditHook.trailCargoFlightPlanHold("desk", "ops", 2890L, 1556L);
        notes = notes + ("/" + trailCargoFlightPlanHoldRes);
        String judgeCargoFlightPlanTowTreeRes = VTSCargoFlightPlanPolicy.judgeCargoFlightPlanTowTree(units * 5L + 27L, units * 2L + 40L, units * 5L + 21L);
        notes = notes + ("," + judgeCargoFlightPlanTowTreeRes);
        long tallyCargoFlightPlanFareRateRes = VTSCargoFlightPlan.tallyCargoFlightPlanFareRate(537L);
        score += tallyCargoFlightPlanFareRateRes;
        List<Long> allocateCargoFlightPlanRes = VTSCargoFlightPlan.allocateCargoFlightPlan(1566L, new ArrayList<>(List.of(11L, 51L, 47L)));
        score += allocateCargoFlightPlanRes.size();
        long escalateCargoFlightPlanRes = VTSCargoFlightPlan.escalateCargoFlightPlan(963L, 299L);
        score += escalateCargoFlightPlanRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCargoFlightPlanApronRes = VTSCargoFlightPlanCalc.yieldPerMileCargoFlightPlanApron((double) units * 0.71 + 15.9, (double) units * 2.88 + 14.2);
        score += (long) yieldPerMileCargoFlightPlanApronRes;
        long missedRunsCargoFlightPlanLoadRes = VTSCargoFlightPlanSchedule.missedRunsCargoFlightPlanLoad(units * 6L + 28L, units * 7L + 32L);
        score += missedRunsCargoFlightPlanLoadRes;
        long decodeCargoFlightPlanSlotRes = VTSCargoFlightPlanAdapter.decodeCargoFlightPlanSlot("BELT");
        score += decodeCargoFlightPlanSlotRes;
        long longestStreakCargoFlightPlanTowRes = VTSCargoFlightPlanJob.longestStreakCargoFlightPlanTow(new ArrayList<>(List.of(units * 3L + 7L, units * 5L + 20L, units * 6L + 35L, units * 2L + 16L)), units * 6L + 11L);
        score += longestStreakCargoFlightPlanTowRes;
        boolean isDueCargoFlightPlanGateRes = VTSCargoFlightPlanSchedule.isDueCargoFlightPlanGate(units * 1L + 25L, units * 8L + 3L, units * 6L + 32L);
        if (isDueCargoFlightPlanGateRes) score += 4L;
        String windowNowCargoFlightPlanTaxiRes = VTSCargoFlightPlanSchedule.windowNowCargoFlightPlanTaxi(2442L, 2296L);
        notes = notes + (";" + windowNowCargoFlightPlanTaxiRes);
        boolean checkWindowCargoFlightPlanRes = VTSCargoFlightPlan.checkWindowCargoFlightPlan(846L, 2129L, 2338L);
        if (checkWindowCargoFlightPlanRes) score += 4L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoFlightPlanTailRes = VTSCargoFlightPlanAdapter.decodeCargoFlightPlanTail("SLOT");
        score += decodeCargoFlightPlanTailRes;
        long scoreCargoFlightPlanRes = VTSCargoFlightPlan.scoreCargoFlightPlan(units * 4L + 12L, units * 8L + 8L, units * 7L + 28L, (units % 2L) == 0L);
        score += scoreCargoFlightPlanRes;
        String snapshotCargoFlightPlanGateRes = VTSCargoFlightPlanMapper.snapshotCargoFlightPlanGate(units * 4L + 14L, units * 6L + 17L, "B2");
        notes = notes + ("/" + snapshotCargoFlightPlanGateRes);
        long spreadOfCargoFlightPlanConnectRes = VTSCargoFlightPlanJob.spreadOfCargoFlightPlanConnect(new ArrayList<>(List.of(units * 5L + 20L, units * 1L + 17L, units * 4L + 2L)));
        score += spreadOfCargoFlightPlanConnectRes;
        long nextOpenDayCargoFlightPlanPushbackRes = VTSCargoFlightPlanSchedule.nextOpenDayCargoFlightPlanPushback(1707L, new ArrayList<>(List.of(88L, 43L, 19L, 30L)));
        score += nextOpenDayCargoFlightPlanPushbackRes;
        List<Long> rationCargoFlightPlanRes = VTSCargoFlightPlan.rationCargoFlightPlan(new ArrayList<>(List.of(units * 7L + 32L, units * 9L + 18L, units * 2L + 36L, units * 9L + 15L)), units * 6L + 4L);
        score += rationCargoFlightPlanRes.size();
        List<Long> chunkByLoadCargoFlightPlanKioskRes = VTSCargoFlightPlanJob.chunkByLoadCargoFlightPlanKiosk(new ArrayList<>(List.of(units * 6L + 5L, units * 3L + 28L, units * 9L + 32L, units * 6L + 6L, units * 9L + 37L)), units * 7L + 15L);
        score += chunkByLoadCargoFlightPlanKioskRes.size();
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoFlightPlanDeiceRes = VTSCargoFlightPlanAdapter.encodeCargoFlightPlanDeice(units * 5L + 15L);
        notes = notes + (";" + encodeCargoFlightPlanDeiceRes);
        String wrapCargoFlightPlanSectorRes = VTSCargoFlightPlanAdapter.wrapCargoFlightPlanSector("??", 365L);
        notes = notes + ("," + wrapCargoFlightPlanSectorRes);
        String rateCargoFlightPlanFuelMemberRes = VTSCargoFlightPlanPolicy.rateCargoFlightPlanFuelMember(1998L, 2932L, false);
        notes = notes + ("|" + rateCargoFlightPlanFuelMemberRes);
        long checkDigitCargoFlightPlanRes = VTSCargoFlightPlan.checkDigitCargoFlightPlan(351L);
        score += checkDigitCargoFlightPlanRes;
        boolean checkCargoFlightPlanGateOkRes = VTSCargoFlightPlanValidator.checkCargoFlightPlanGateOk(units * 2L + 31L, units * 1L + 1L);
        if (checkCargoFlightPlanGateOkRes) score += 6L;
        long routeApprovalCargoFlightPlanRes = VTSCargoFlightPlan.routeApprovalCargoFlightPlan(599L, 2415L);
        score += routeApprovalCargoFlightPlanRes;
        long inspectCargoFlightPlanManifestMaskRes = VTSCargoFlightPlanValidator.inspectCargoFlightPlanManifestMask(units * 9L + 16L, units * 9L + 15L);
        score += inspectCargoFlightPlanManifestMaskRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoFlightPlanBagRes = VTSCargoFlightPlanJob.collapseRepeatsCargoFlightPlanBag(new ArrayList<>(List.of(units * 2L + 14L, units * 6L + 8L, units * 7L + 14L, units * 1L + 20L, units * 2L + 4L)));
        score += collapseRepeatsCargoFlightPlanBagRes;
        long excessCargoFlightPlanUpliftRes = VTSCargoFlightPlanJob.excessCargoFlightPlanUplift(new ArrayList<>(List.of(13L, 23L, 72L, 50L, 30L)), 1004L);
        score += excessCargoFlightPlanUpliftRes;
        long penaltyCargoFlightPlanDelayRes = VTSCargoFlightPlan.penaltyCargoFlightPlanDelay(2697L, 474L);
        score += penaltyCargoFlightPlanDelayRes;
        long runningBalanceCargoFlightPlanDispatchRes = VTSCargoFlightPlanJob.runningBalanceCargoFlightPlanDispatch(new ArrayList<>(List.of(30L, 17L, 72L, 32L, 12L)), 2684L);
        score += runningBalanceCargoFlightPlanDispatchRes;
        String routeCargoFlightPlanStandScoreRes = VTSCargoFlightPlanPolicy.routeCargoFlightPlanStandScore(units * 5L + 7L, units * 1L + 22L, units * 1L + 12L);
        notes = notes + ("|" + routeCargoFlightPlanStandScoreRes);
        long respondCargoFlightPlanUpgradeWeightRes = VTSCargoFlightPlanHandler.respondCargoFlightPlanUpgradeWeight("accept", 964L, 1448L);
        score += respondCargoFlightPlanUpgradeWeightRes;
        long weighCargoFlightPlanPriorityRes = VTSCargoFlightPlan.weighCargoFlightPlanPriority(1718L, 2780L, 1996L, false);
        score += weighCargoFlightPlanPriorityRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCargoFlightPlanKeyRes = VTSCargoFlightPlan.modularCargoFlightPlanKey(167L);
        score += modularCargoFlightPlanKeyRes;
        String exportCargoFlightPlanWeatherRes = VTSCargoFlightPlanMapper.exportCargoFlightPlanWeather("A1", units * 9L + 30L, units * 6L + 31L);
        notes = notes + ("|" + exportCargoFlightPlanWeatherRes);
        long forecastCargoFlightPlanRecentRes = VTSCargoFlightPlan.forecastCargoFlightPlanRecent(new ArrayList<>(List.of(21L, 33L, 89L, 5L, 60L)));
        score += forecastCargoFlightPlanRecentRes;
        String trailCargoFlightPlanConnectRes = VTSCargoFlightPlanAuditHook.trailCargoFlightPlanConnect(caseId + "-d", caseId + "-d", units * 5L + 16L, units * 2L + 14L);
        notes = notes + ("/" + trailCargoFlightPlanConnectRes);
        double ancillaryShareCargoFlightPlanPushbackRes = VTSCargoFlightPlanCalc.ancillaryShareCargoFlightPlanPushback((double) units * 3.65 + 5.2, (double) units * 2.96 + 21.6);
        score += (long) ancillaryShareCargoFlightPlanPushbackRes;
        long nextRunCargoFlightPlanWeatherRes = VTSCargoFlightPlanSchedule.nextRunCargoFlightPlanWeather(961L);
        score += nextRunCargoFlightPlanWeatherRes;
        String viewCargoFlightPlanSlotRes = VTSCargoFlightPlanMapper.viewCargoFlightPlanSlot(units * 6L + 14L, units * 9L + 17L);
        notes = notes + ("|" + viewCargoFlightPlanSlotRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoFlightPlan review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoFlightPlanPushbackRes = VTSCargoFlightPlanPolicy.rateCargoFlightPlanPushback(units * 7L + 14L, units * 2L + 5L, units * 4L + 36L);
        notes = notes + ("|" + rateCargoFlightPlanPushbackRes);
        boolean vetCargoFlightPlanTailOkRes = VTSCargoFlightPlanValidator.vetCargoFlightPlanTailOk(units * 6L + 11L, units * 1L + 21L);
        if (vetCargoFlightPlanTailOkRes) score += 4L;
        boolean canProcessCargoFlightPlanRes = VTSCargoFlightPlan.canProcessCargoFlightPlan(units * 3L + 22L, units * 2L + 40L, units * 9L + 11L);
        if (canProcessCargoFlightPlanRes) score += 1L;
        String gradeCargoFlightPlanRadarLadderRes = VTSCargoFlightPlanPolicy.gradeCargoFlightPlanRadarLadder(units * 1L + 22L, units * 9L + 38L);
        notes = notes + (";" + gradeCargoFlightPlanRadarLadderRes);
        String windowNowCargoFlightPlanHoldRes = VTSCargoFlightPlanSchedule.windowNowCargoFlightPlanHold(2904L, 571L);
        notes = notes + ("," + windowNowCargoFlightPlanHoldRes);
        double deiceFluidLitresCargoFlightPlanSlottingRes = VTSCargoFlightPlanCalc.deiceFluidLitresCargoFlightPlanSlotting((double) units * 2.95 + 9.4, (double) units * 1.9 + 8.2, (double) units * 0.73 + 7.9);
        score += (long) deiceFluidLitresCargoFlightPlanSlottingRes;
        String summaryCargoFlightPlanManifestRes = VTSCargoFlightPlanMapper.summaryCargoFlightPlanManifest(units * 1L + 34L, "", units * 7L + 23L);
        notes = notes + ("|" + summaryCargoFlightPlanManifestRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoFlightPlan(String caseId, long units) {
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
