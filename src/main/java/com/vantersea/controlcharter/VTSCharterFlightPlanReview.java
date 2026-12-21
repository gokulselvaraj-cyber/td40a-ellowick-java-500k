package com.vantersea.controlcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterFlightPlan: runs every rule and layer of the entity in steps. */
public final class VTSCharterFlightPlanReview {
    private VTSCharterFlightPlanReview() {}

    // CharterFlightPlan review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterFlightPlanApronRes = VTSCharterFlightPlanAuditHook.trailCharterFlightPlanApron(caseId + "-a", caseId + "-d", units * 7L + 19L, units * 1L + 2L);
        notes = notes + ("," + trailCharterFlightPlanApronRes);
        long bandIndexCharterFlightPlanRes = VTSCharterFlightPlan.bandIndexCharterFlightPlan(1201L, new ArrayList<>(List.of(73L, 24L, 55L, 43L, 88L)));
        score += bandIndexCharterFlightPlanRes;
        List<Long> chunkByLoadCharterFlightPlanBoardingRes = VTSCharterFlightPlanJob.chunkByLoadCharterFlightPlanBoarding(new ArrayList<>(List.of(89L, 34L, 4L, 49L)), 2956L);
        score += chunkByLoadCharterFlightPlanBoardingRes.size();
        String handleCharterFlightPlanFuelStrictRes = VTSCharterFlightPlanHandler.handleCharterFlightPlanFuelStrict("amend", 2186L, 23L);
        notes = notes + ("/" + handleCharterFlightPlanFuelStrictRes);
        List<Long> apportionCharterFlightPlanLinesRes = VTSCharterFlightPlan.apportionCharterFlightPlanLines(845L, new ArrayList<>(List.of(43L, 40L, 78L)));
        score += apportionCharterFlightPlanLinesRes.size();
        long spreadOfCharterFlightPlanCrewRes = VTSCharterFlightPlanJob.spreadOfCharterFlightPlanCrew(new ArrayList<>(List.of(units * 5L + 20L, units * 4L + 39L, units * 4L + 28L, units * 3L + 20L)));
        score += spreadOfCharterFlightPlanCrewRes;
        long nearestCharterFlightPlanPointRes = VTSCharterFlightPlan.nearestCharterFlightPlanPoint(666L, new ArrayList<>(List.of(49L, 43L, 44L)));
        score += nearestCharterFlightPlanPointRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterFlightPlanRampRes = VTSCharterFlightPlanJob.sampledSumCharterFlightPlanRamp(new ArrayList<>(List.of(units * 7L + 31L, units * 3L + 8L, units * 5L + 8L, units * 2L + 11L)));
        score += sampledSumCharterFlightPlanRampRes;
        long tallyCharterFlightPlanSlottingRateRes = VTSCharterFlightPlan.tallyCharterFlightPlanSlottingRate(units * 8L + 38L);
        score += tallyCharterFlightPlanSlottingRateRes;
        String screenCharterFlightPlanUpliftNotesRes = VTSCharterFlightPlanValidator.screenCharterFlightPlanUpliftNotes(2650L, 227L);
        notes = notes + (";" + screenCharterFlightPlanUpliftNotesRes);
        double loadFactorPctCharterFlightPlanConnectRes = VTSCharterFlightPlanCalc.loadFactorPctCharterFlightPlanConnect((double) units * 3.37 + 15.8, (double) units * 2.71 + 28.2);
        score += (long) loadFactorPctCharterFlightPlanConnectRes;
        long dominantCharterFlightPlanLineRes = VTSCharterFlightPlan.dominantCharterFlightPlanLine(new ArrayList<>(List.of(units * 4L + 17L, units * 1L + 34L, units * 6L + 40L, units * 4L + 14L, units * 9L + 31L)), new ArrayList<>(List.of(units * 4L + 11L, units * 8L + 5L, units * 2L + 16L, units * 1L + 5L)));
        score += dominantCharterFlightPlanLineRes;
        String wrapCharterFlightPlanGateRes = VTSCharterFlightPlanAdapter.wrapCharterFlightPlanGate("FARE", units * 2L + 16L);
        notes = notes + ("/" + wrapCharterFlightPlanGateRes);
        long vetCharterFlightPlanCouponErrorsRes = VTSCharterFlightPlanValidator.vetCharterFlightPlanCouponErrors(units * 5L + 14L, units * 1L + 20L);
        score += vetCharterFlightPlanCouponErrorsRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketCharterFlightPlanRes = VTSCharterFlightPlan.bucketCharterFlightPlan(units * 7L + 32L, units * 7L + 4L);
        score += bucketCharterFlightPlanRes;
        double deiceFluidLitresCharterFlightPlanCargoRes = VTSCharterFlightPlanCalc.deiceFluidLitresCharterFlightPlanCargo((double) units * 1.18 + 29.6, (double) units * 3.29 + 7.9, (double) units * 3.25 + 7.2);
        score += (long) deiceFluidLitresCharterFlightPlanCargoRes;
        String exportCharterFlightPlanGalleyRes = VTSCharterFlightPlanMapper.exportCharterFlightPlanGalley("B2", units * 8L + 30L, units * 4L + 4L);
        notes = notes + ("|" + exportCharterFlightPlanGalleyRes);
        String inspectCharterFlightPlanWeatherNotesRes = VTSCharterFlightPlanValidator.inspectCharterFlightPlanWeatherNotes(units * 3L + 16L, units * 3L + 29L);
        notes = notes + ("|" + inspectCharterFlightPlanWeatherNotesRes);
        String windowNowCharterFlightPlanDispatchRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanDispatch(units * 4L + 30L, units * 7L + 18L);
        notes = notes + (";" + windowNowCharterFlightPlanDispatchRes);
        String settledStateCharterFlightPlanRes = VTSCharterFlightPlan.settledStateCharterFlightPlan(new ArrayList<>(List.of(40L, 71L, 68L)));
        notes = notes + ("," + settledStateCharterFlightPlanRes);
        long screenCharterFlightPlanHoldErrorsRes = VTSCharterFlightPlanValidator.screenCharterFlightPlanHoldErrors(2937L, 183L);
        score += screenCharterFlightPlanHoldErrorsRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterFlightPlanHangarRes = VTSCharterFlightPlanAdapter.wrapCharterFlightPlanHangar("??", 2843L);
        notes = notes + ("," + wrapCharterFlightPlanHangarRes);
        long spreadOfCharterFlightPlanApronRes = VTSCharterFlightPlanJob.spreadOfCharterFlightPlanApron(new ArrayList<>(List.of(units * 7L + 5L, units * 6L + 11L, units * 1L + 7L)));
        score += spreadOfCharterFlightPlanApronRes;
        List<Long> chunkByLoadCharterFlightPlanDispatchRes = VTSCharterFlightPlanJob.chunkByLoadCharterFlightPlanDispatch(new ArrayList<>(List.of(64L, 54L, 15L)), 1097L);
        score += chunkByLoadCharterFlightPlanDispatchRes.size();
        long backoffCharterFlightPlanRes = VTSCharterFlightPlan.backoffCharterFlightPlan(units * 9L + 23L, units * 7L + 1L, units * 7L + 18L);
        score += backoffCharterFlightPlanRes;
        String receiveCharterFlightPlanCargoRes = VTSCharterFlightPlanHandler.receiveCharterFlightPlanCargo("apron", 2517L);
        notes = notes + ("," + receiveCharterFlightPlanCargoRes);
        long collapseRepeatsCharterFlightPlanTailRes = VTSCharterFlightPlanJob.collapseRepeatsCharterFlightPlanTail(new ArrayList<>(List.of(units * 8L + 16L, units * 7L + 6L, units * 8L + 17L, units * 7L + 31L)));
        score += collapseRepeatsCharterFlightPlanTailRes;
        long sampledSumCharterFlightPlanBoardingRes = VTSCharterFlightPlanJob.sampledSumCharterFlightPlanBoarding(new ArrayList<>(List.of(units * 2L + 12L, units * 9L + 29L, units * 7L + 31L, units * 7L + 18L)));
        score += sampledSumCharterFlightPlanBoardingRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterFlightPlanTowRes = VTSCharterFlightPlanPolicy.rateCharterFlightPlanTow(units * 1L + 35L, units * 2L + 15L, units * 3L + 25L);
        notes = notes + (";" + rateCharterFlightPlanTowRes);
        String wrapCharterFlightPlanRadarRes = VTSCharterFlightPlanAdapter.wrapCharterFlightPlanRadar("BLOCK", 1627L);
        notes = notes + ("|" + wrapCharterFlightPlanRadarRes);
        String judgeCharterFlightPlanUpgradeLadderRes = VTSCharterFlightPlanPolicy.judgeCharterFlightPlanUpgradeLadder(units * 5L + 5L, units * 7L + 23L);
        notes = notes + (";" + judgeCharterFlightPlanUpgradeLadderRes);
        String gaugeCharterFlightPlanFillRes = VTSCharterFlightPlan.gaugeCharterFlightPlanFill(1288L, 426L);
        notes = notes + ("|" + gaugeCharterFlightPlanFillRes);
        String judgeCharterFlightPlanSectorTreeRes = VTSCharterFlightPlanPolicy.judgeCharterFlightPlanSectorTree(units * 5L + 24L, units * 9L + 36L, units * 6L + 19L);
        notes = notes + ("/" + judgeCharterFlightPlanSectorTreeRes);
        long excessCharterFlightPlanUpgradeRes = VTSCharterFlightPlanJob.excessCharterFlightPlanUpgrade(new ArrayList<>(List.of(4L, 42L, 41L)), 2147L);
        score += excessCharterFlightPlanUpgradeRes;
        String digestCharterFlightPlanPalletSlotRes = VTSCharterFlightPlanMapper.digestCharterFlightPlanPalletSlot("A1", units * 1L + 15L);
        notes = notes + ("," + digestCharterFlightPlanPalletSlotRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterFlightPlanFuelWeightRes = VTSCharterFlightPlanHandler.reactCharterFlightPlanFuelWeight("accept", units * 7L + 40L, units * 6L + 8L);
        score += reactCharterFlightPlanFuelWeightRes;
        long discountCharterFlightPlanRes = VTSCharterFlightPlan.discountCharterFlightPlan(units * 4L + 34L, units * 7L + 10L, (units % 2L) == 0L);
        score += discountCharterFlightPlanRes;
        long screenCharterFlightPlanConnectMaskRes = VTSCharterFlightPlanValidator.screenCharterFlightPlanConnectMask(2840L, 615L);
        score += screenCharterFlightPlanConnectMaskRes;
        long receiveCharterFlightPlanCargoAmountRes = VTSCharterFlightPlanHandler.receiveCharterFlightPlanCargoAmount("close", units * 8L + 34L, units * 7L + 17L);
        score += receiveCharterFlightPlanCargoAmountRes;
        long longestStreakCharterFlightPlanSectorRes = VTSCharterFlightPlanJob.longestStreakCharterFlightPlanSector(new ArrayList<>(List.of(42L, 13L, 34L, 42L, 40L)), 1151L);
        score += longestStreakCharterFlightPlanSectorRes;
        long carryOverCharterFlightPlanRes = VTSCharterFlightPlan.carryOverCharterFlightPlan(575L, 1991L, 2700L);
        score += carryOverCharterFlightPlanRes;
        long runningBalanceCharterFlightPlanUpgradeRes = VTSCharterFlightPlanJob.runningBalanceCharterFlightPlanUpgrade(new ArrayList<>(List.of(units * 4L + 17L, units * 6L + 16L, units * 2L + 36L, units * 7L + 31L)), units * 5L + 37L);
        score += runningBalanceCharterFlightPlanUpgradeRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFlightPlanWeatherRes = VTSCharterFlightPlanCalc.yieldPerMileCharterFlightPlanWeather((double) units * 3.24 + 12.8, (double) units * 2.04 + 13.4);
        score += (long) yieldPerMileCharterFlightPlanWeatherRes;
        long windowCharterFlightPlanMeanRes = VTSCharterFlightPlan.windowCharterFlightPlanMean(new ArrayList<>(List.of(81L, 30L, 31L, 66L, 43L)), 2491L);
        score += windowCharterFlightPlanMeanRes;
        boolean reactCharterFlightPlanMealAcceptsRes = VTSCharterFlightPlanHandler.reactCharterFlightPlanMealAccepts("amend", units * 1L + 4L, units * 7L + 18L);
        if (reactCharterFlightPlanMealAcceptsRes) score += 6L;
        List<Long> spreadCharterFlightPlanRes = VTSCharterFlightPlan.spreadCharterFlightPlan(1674L, new ArrayList<>(List.of(55L, 72L, 19L, 46L)));
        score += spreadCharterFlightPlanRes.size();
        long countOverCharterFlightPlanRes = VTSCharterFlightPlan.countOverCharterFlightPlan(new ArrayList<>(List.of(35L, 50L, 89L, 61L, 25L)), 1983L);
        score += countOverCharterFlightPlanRes;
        String negotiateCharterFlightPlanCouponRes = VTSCharterFlightPlanAdapter.negotiateCharterFlightPlanCoupon(2152L, "DISPATCH");
        notes = notes + (";" + negotiateCharterFlightPlanCouponRes);
        long trimmedAverageCharterFlightPlanRes = VTSCharterFlightPlan.trimmedAverageCharterFlightPlan(new ArrayList<>(List.of(34L, 60L, 83L, 14L)), new ArrayList<>(List.of(88L, 63L, 46L, 86L)));
        score += trimmedAverageCharterFlightPlanRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterFlightPlanRes = VTSCharterFlightPlan.overflowCostCharterFlightPlan(units * 6L + 25L, units * 5L + 35L);
        score += overflowCostCharterFlightPlanRes;
        String auditCharterFlightPlanDispatchRes = VTSCharterFlightPlanAuditHook.auditCharterFlightPlanDispatch(caseId + "-a", caseId + "-b", units * 9L + 15L, units * 8L + 5L);
        notes = notes + ("," + auditCharterFlightPlanDispatchRes);
        String exportCharterFlightPlanCabinRes = VTSCharterFlightPlanMapper.exportCharterFlightPlanCabin(units * 4L + 17L, "B2");
        notes = notes + ("," + exportCharterFlightPlanCabinRes);
        String classifyCharterFlightPlanLoadRes = VTSCharterFlightPlan.classifyCharterFlightPlanLoad((double) units * 3.44 + 11.9, (double) units * 1.29 + 25.2, (double) units * 2.0 + 25.2);
        notes = notes + ("/" + classifyCharterFlightPlanLoadRes);
        String windowForCharterFlightPlanRes = VTSCharterFlightPlan.windowForCharterFlightPlan(units * 4L + 30L, units * 2L + 27L);
        notes = notes + ("/" + windowForCharterFlightPlanRes);
        long netDifferenceCharterFlightPlanRes = VTSCharterFlightPlan.netDifferenceCharterFlightPlan(new ArrayList<>(List.of(17L, 17L, 33L, 35L, 47L)), new ArrayList<>(List.of(5L, 12L, 27L, 74L, 44L)), 1092L);
        score += netDifferenceCharterFlightPlanRes;
        String auditCharterFlightPlanHoldRes = VTSCharterFlightPlanAuditHook.auditCharterFlightPlanHold(caseId + "-d", caseId + "-a", units * 3L + 17L, units * 7L + 23L);
        notes = notes + ("," + auditCharterFlightPlanHoldRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterFlightPlanRes = VTSCharterFlightPlan.approvalForCharterFlightPlan(1758L, 128L);
        score += approvalForCharterFlightPlanRes;
        String trailCharterFlightPlanManifestRes = VTSCharterFlightPlanAuditHook.trailCharterFlightPlanManifest(caseId + "-c", caseId + "-a", units * 2L + 31L, units * 7L + 23L);
        notes = notes + ("|" + trailCharterFlightPlanManifestRes);
        long staggerCharterFlightPlanRes = VTSCharterFlightPlan.staggerCharterFlightPlan(units * 5L + 10L, units * 5L + 22L, units * 8L + 11L);
        score += staggerCharterFlightPlanRes;
        String auditCharterFlightPlanRes = VTSCharterFlightPlan.auditCharterFlightPlan("ops", "ops", 2133L, 1614L);
        notes = notes + ("," + auditCharterFlightPlanRes);
        String wrapCharterFlightPlanPaxRes = VTSCharterFlightPlanAdapter.wrapCharterFlightPlanPax("UPLIFT", 1761L);
        notes = notes + ("|" + wrapCharterFlightPlanPaxRes);
        String labelCharterFlightPlanHangarRes = VTSCharterFlightPlanMapper.labelCharterFlightPlanHangar(units * 3L + 30L, "");
        notes = notes + ("|" + labelCharterFlightPlanHangarRes);
        long longestStreakCharterFlightPlanBlockRes = VTSCharterFlightPlanJob.longestStreakCharterFlightPlanBlock(new ArrayList<>(List.of(43L, 24L, 54L)), 88L);
        score += longestStreakCharterFlightPlanBlockRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterFlightPlanSlotNotesRes = VTSCharterFlightPlanValidator.checkCharterFlightPlanSlotNotes(1389L, 123L);
        notes = notes + ("|" + checkCharterFlightPlanSlotNotesRes);
        long runningBalanceCharterFlightPlanWeatherRes = VTSCharterFlightPlanJob.runningBalanceCharterFlightPlanWeather(new ArrayList<>(List.of(units * 2L + 12L, units * 5L + 11L, units * 9L + 2L, units * 5L + 15L)), units * 4L + 25L);
        score += runningBalanceCharterFlightPlanWeatherRes;
        long luhnCharterFlightPlanReferenceRes = VTSCharterFlightPlan.luhnCharterFlightPlanReference(764L);
        score += luhnCharterFlightPlanReferenceRes;
        String checkCharterFlightPlanApronVerdictRes = VTSCharterFlightPlanValidator.checkCharterFlightPlanApronVerdict(1231L, 304L);
        notes = notes + ("/" + checkCharterFlightPlanApronVerdictRes);
        String judgeCharterFlightPlanRerouteScoreRes = VTSCharterFlightPlanPolicy.judgeCharterFlightPlanRerouteScore(1623L, 1560L, 2095L);
        notes = notes + (";" + judgeCharterFlightPlanRerouteScoreRes);
        String windowNowCharterFlightPlanBlockRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanBlock(2875L, 1581L);
        notes = notes + ("/" + windowNowCharterFlightPlanBlockRes);
        long reconcileCharterFlightPlanRes = VTSCharterFlightPlan.reconcileCharterFlightPlan(new ArrayList<>(List.of(units * 3L + 5L, units * 9L + 20L, units * 3L + 19L)), new ArrayList<>(List.of(units * 4L + 5L, units * 4L + 24L, units * 1L + 24L, units * 5L + 3L, units * 4L + 27L)), units * 2L + 13L);
        score += reconcileCharterFlightPlanRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterFlightPlanConnectRes = VTSCharterFlightPlanMapper.labelCharterFlightPlanConnect(units * 9L + 1L, "", units * 2L + 19L);
        notes = notes + ("|" + labelCharterFlightPlanConnectRes);
        long grantCharterFlightPlanWithinRes = VTSCharterFlightPlan.grantCharterFlightPlanWithin(units * 9L + 28L, units * 7L + 32L, units * 8L + 22L);
        score += grantCharterFlightPlanWithinRes;
        String rateCharterFlightPlanPushbackMemberRes = VTSCharterFlightPlanPolicy.rateCharterFlightPlanPushbackMember(units * 1L + 12L, units * 7L + 16L, (units % 2L) == 0L);
        notes = notes + ("," + rateCharterFlightPlanPushbackMemberRes);
        double loadFactorPctCharterFlightPlanTurnRes = VTSCharterFlightPlanCalc.loadFactorPctCharterFlightPlanTurn((double) units * 2.03 + 19.4, (double) units * 3.35 + 4.0);
        score += (long) loadFactorPctCharterFlightPlanTurnRes;
        String summaryCharterFlightPlanBeltRes = VTSCharterFlightPlanMapper.summaryCharterFlightPlanBelt(units * 2L + 20L, "");
        notes = notes + ("|" + summaryCharterFlightPlanBeltRes);
        String respondCharterFlightPlanDispatchRes = VTSCharterFlightPlanHandler.respondCharterFlightPlanDispatch("amend", units * 1L + 22L);
        notes = notes + ("," + respondCharterFlightPlanDispatchRes);
        String gradeCharterFlightPlanLoadMemberRes = VTSCharterFlightPlanPolicy.gradeCharterFlightPlanLoadMember(units * 7L + 12L, units * 5L + 36L, (units % 2L) == 0L);
        notes = notes + (";" + gradeCharterFlightPlanLoadMemberRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterFlightPlanDispatchRes = VTSCharterFlightPlanCalc.turnBufferMinCharterFlightPlanDispatch((double) units * 3.58 + 8.5, (double) units * 2.72 + 14.8, (double) units * 2.42 + 1.7, (double) units * 1.28 + 15.0);
        score += (long) turnBufferMinCharterFlightPlanDispatchRes;
        String decideCharterFlightPlanApronScoreRes = VTSCharterFlightPlanPolicy.decideCharterFlightPlanApronScore(1731L, 2322L, 2831L);
        notes = notes + ("/" + decideCharterFlightPlanApronScoreRes);
        long priceCharterFlightPlanRampWeightRes = VTSCharterFlightPlan.priceCharterFlightPlanRampWeight(2931L);
        score += priceCharterFlightPlanRampWeightRes;
        String digestCharterFlightPlanConnectRes = VTSCharterFlightPlanMapper.digestCharterFlightPlanConnect(units * 5L + 24L, units * 4L + 25L, "A1");
        notes = notes + ("/" + digestCharterFlightPlanConnectRes);
        long collapseRepeatsCharterFlightPlanBlockRes = VTSCharterFlightPlanJob.collapseRepeatsCharterFlightPlanBlock(new ArrayList<>(List.of(units * 4L + 19L, units * 2L + 20L, units * 4L + 27L, units * 8L + 3L, units * 4L + 14L)));
        score += collapseRepeatsCharterFlightPlanBlockRes;
        double takeoffMassKgCharterFlightPlanBeltRes = VTSCharterFlightPlanCalc.takeoffMassKgCharterFlightPlanBelt((double) units * 0.6 + 17.0, (double) units * 3.55 + 12.1, (double) units * 2.39 + 5.0, (double) units * 3.61 + 11.9);
        score += (long) takeoffMassKgCharterFlightPlanBeltRes;
        List<Long> rationCharterFlightPlanRes = VTSCharterFlightPlan.rationCharterFlightPlan(new ArrayList<>(List.of(84L, 72L, 13L, 45L)), 884L);
        score += rationCharterFlightPlanRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterFlightPlanHoldRes = VTSCharterFlightPlanJob.excessCharterFlightPlanHold(new ArrayList<>(List.of(59L, 21L, 49L, 40L, 29L)), 2004L);
        score += excessCharterFlightPlanHoldRes;
        String judgeCharterFlightPlanPalletTreeRes = VTSCharterFlightPlanPolicy.judgeCharterFlightPlanPalletTree(units * 9L + 6L, units * 2L + 16L, units * 7L + 24L);
        notes = notes + ("/" + judgeCharterFlightPlanPalletTreeRes);
        long missedRunsCharterFlightPlanHoldRes = VTSCharterFlightPlanSchedule.missedRunsCharterFlightPlanHold(2075L, 1726L);
        score += missedRunsCharterFlightPlanHoldRes;
        double crewDutyHoursCharterFlightPlanDispatchRes = VTSCharterFlightPlanCalc.crewDutyHoursCharterFlightPlanDispatch((double) units * 2.47 + 6.0, (double) units * 2.18 + 14.0, (double) units * 3.41 + 19.4);
        score += (long) crewDutyHoursCharterFlightPlanDispatchRes;
        double yieldPerMileCharterFlightPlanTowRes = VTSCharterFlightPlanCalc.yieldPerMileCharterFlightPlanTow((double) units * 2.0 + 27.0, (double) units * 0.78 + 18.9);
        score += (long) yieldPerMileCharterFlightPlanTowRes;
        String windowNowCharterFlightPlanGalleyPushbackRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanGalleyPushback(1159L, 137L);
        notes = notes + ("|" + windowNowCharterFlightPlanGalleyPushbackRes);
        double crewDutyHoursCharterFlightPlanBagRes = VTSCharterFlightPlanCalc.crewDutyHoursCharterFlightPlanBag((double) units * 1.9 + 6.8, (double) units * 2.91 + 1.2, (double) units * 1.04 + 23.4);
        score += (long) crewDutyHoursCharterFlightPlanBagRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterFlightPlanSlottingVerdictRes = VTSCharterFlightPlanValidator.screenCharterFlightPlanSlottingVerdict(1421L, 2710L);
        notes = notes + ("|" + screenCharterFlightPlanSlottingVerdictRes);
        long envelopeSumCharterFlightPlanUpliftRes = VTSCharterFlightPlanAdapter.envelopeSumCharterFlightPlanUplift(new ArrayList<>(List.of(units * 3L + 3L, units * 9L + 15L, units * 5L + 6L, units * 2L + 21L)));
        score += envelopeSumCharterFlightPlanUpliftRes;
        String routeCharterFlightPlanMealRes = VTSCharterFlightPlanPolicy.routeCharterFlightPlanMeal(405L, 1253L, 2423L);
        notes = notes + ("/" + routeCharterFlightPlanMealRes);
        boolean validateCharterFlightPlanPalletOkRes = VTSCharterFlightPlanValidator.validateCharterFlightPlanPalletOk(units * 9L + 1L, units * 3L + 38L);
        if (validateCharterFlightPlanPalletOkRes) score += 6L;
        String negotiateCharterFlightPlanDeiceRes = VTSCharterFlightPlanAdapter.negotiateCharterFlightPlanDeice(2874L, "BELT");
        notes = notes + ("," + negotiateCharterFlightPlanDeiceRes);
        String auditCharterFlightPlanCargoRes = VTSCharterFlightPlanAuditHook.auditCharterFlightPlanCargo("ops", "ops", 1888L, 1182L);
        notes = notes + ("/" + auditCharterFlightPlanCargoRes);
        String exportCharterFlightPlanBagRes = VTSCharterFlightPlanMapper.exportCharterFlightPlanBag(units * 1L + 5L, units * 2L + 9L);
        notes = notes + (";" + exportCharterFlightPlanBagRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterFlightPlanTailLadderRes = VTSCharterFlightPlanPolicy.classifyCharterFlightPlanTailLadder(units * 4L + 4L, units * 5L + 27L);
        notes = notes + ("|" + classifyCharterFlightPlanTailLadderRes);
        long envelopeSumCharterFlightPlanLoadRes = VTSCharterFlightPlanAdapter.envelopeSumCharterFlightPlanLoad(new ArrayList<>(List.of(units * 3L + 31L, units * 7L + 10L, units * 8L + 39L, units * 1L + 23L)));
        score += envelopeSumCharterFlightPlanLoadRes;
        double loadFactorPctCharterFlightPlanBoardingRes = VTSCharterFlightPlanCalc.loadFactorPctCharterFlightPlanBoarding((double) units * 2.58 + 21.6, (double) units * 2.22 + 7.3);
        score += (long) loadFactorPctCharterFlightPlanBoardingRes;
        String gradeCharterFlightPlanManifestLadderRes = VTSCharterFlightPlanPolicy.gradeCharterFlightPlanManifestLadder(units * 3L + 33L, units * 2L + 10L);
        notes = notes + (";" + gradeCharterFlightPlanManifestLadderRes);
        long vetCharterFlightPlanBlockMaskRes = VTSCharterFlightPlanValidator.vetCharterFlightPlanBlockMask(1232L, 951L);
        score += vetCharterFlightPlanBlockMaskRes;
        boolean isDueCharterFlightPlanCabinRes = VTSCharterFlightPlanSchedule.isDueCharterFlightPlanCabin(units * 8L + 22L, units * 6L + 21L, units * 9L + 15L);
        if (isDueCharterFlightPlanCabinRes) score += 7L;
        String negotiateCharterFlightPlanCouponBoardingRes = VTSCharterFlightPlanAdapter.negotiateCharterFlightPlanCouponBoarding(1450L, "DISPATCH");
        notes = notes + ("|" + negotiateCharterFlightPlanCouponBoardingRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean handleCharterFlightPlanApronAcceptsRes = VTSCharterFlightPlanHandler.handleCharterFlightPlanApronAccepts("unknown", 1681L, 998L);
        if (handleCharterFlightPlanApronAcceptsRes) score += 8L;
        long sampledSumCharterFlightPlanPaxRes = VTSCharterFlightPlanJob.sampledSumCharterFlightPlanPax(new ArrayList<>(List.of(units * 9L + 19L, units * 1L + 38L, units * 9L + 10L)));
        score += sampledSumCharterFlightPlanPaxRes;
        String trailCharterFlightPlanRes = VTSCharterFlightPlan.trailCharterFlightPlan(caseId + "-a", caseId + "-c", units * 9L + 32L, units * 7L + 4L);
        notes = notes + ("|" + trailCharterFlightPlanRes);
        long missedRunsCharterFlightPlanManifestRes = VTSCharterFlightPlanSchedule.missedRunsCharterFlightPlanManifest(2651L, 629L);
        score += missedRunsCharterFlightPlanManifestRes;
        long envelopeSumCharterFlightPlanSlottingRes = VTSCharterFlightPlanAdapter.envelopeSumCharterFlightPlanSlotting(new ArrayList<>(List.of(units * 3L + 36L, units * 7L + 1L, units * 9L + 38L, units * 5L + 6L)));
        score += envelopeSumCharterFlightPlanSlottingRes;
        String severityCharterFlightPlanDispatchRes = VTSCharterFlightPlanAuditHook.severityCharterFlightPlanDispatch("desk", 2729L, 243L);
        notes = notes + (";" + severityCharterFlightPlanDispatchRes);
        String exportCharterFlightPlanManifestRes = VTSCharterFlightPlanMapper.exportCharterFlightPlanManifest(units * 6L + 1L, "A1", units * 6L + 26L);
        notes = notes + ("|" + exportCharterFlightPlanManifestRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterFlightPlanDeiceRes = VTSCharterFlightPlanAdapter.envelopeSumCharterFlightPlanDeice(new ArrayList<>(List.of(units * 3L + 4L, units * 9L + 35L, units * 1L + 18L, units * 1L + 32L)));
        score += envelopeSumCharterFlightPlanDeiceRes;
        String encodeCharterFlightPlanBoardingRes = VTSCharterFlightPlanAdapter.encodeCharterFlightPlanBoarding(571L);
        notes = notes + ("|" + encodeCharterFlightPlanBoardingRes);
        long weighCharterFlightPlanPriorityRes = VTSCharterFlightPlan.weighCharterFlightPlanPriority(578L, 1587L, 2756L, true);
        score += weighCharterFlightPlanPriorityRes;
        String snapshotCharterFlightPlanWeatherRes = VTSCharterFlightPlanMapper.snapshotCharterFlightPlanWeather(units * 8L + 33L, units * 6L + 29L);
        notes = notes + ("/" + snapshotCharterFlightPlanWeatherRes);
        double loadFactorPctCharterFlightPlanCabinRes = VTSCharterFlightPlanCalc.loadFactorPctCharterFlightPlanCabin((double) units * 0.63 + 26.8, (double) units * 3.98 + 6.1);
        score += (long) loadFactorPctCharterFlightPlanCabinRes;
        boolean reactCharterFlightPlanConnectAcceptsRes = VTSCharterFlightPlanHandler.reactCharterFlightPlanConnectAccepts("unknown", 2414L, 1757L);
        if (reactCharterFlightPlanConnectAcceptsRes) score += 6L;
        String validateCharterFlightPlanPaxNotesRes = VTSCharterFlightPlanValidator.validateCharterFlightPlanPaxNotes(2325L, 1674L);
        notes = notes + ("|" + validateCharterFlightPlanPaxNotesRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareCharterFlightPlanRes = VTSCharterFlightPlan.fairShareCharterFlightPlan(units * 6L + 7L, units * 5L + 18L);
        score += fairShareCharterFlightPlanRes;
        double reserveFuelKgCharterFlightPlanSlottingRes = VTSCharterFlightPlanCalc.reserveFuelKgCharterFlightPlanSlotting((double) units * 3.92 + 26.1, (double) units * 1.04 + 6.9, (double) units * 1.91 + 27.7);
        score += (long) reserveFuelKgCharterFlightPlanSlottingRes;
        String windowNowCharterFlightPlanMileageRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanMileage(2351L, 1109L);
        notes = notes + ("/" + windowNowCharterFlightPlanMileageRes);
        List<Long> chunkByLoadCharterFlightPlanDispatchConnectRes = VTSCharterFlightPlanJob.chunkByLoadCharterFlightPlanDispatchConnect(new ArrayList<>(List.of(units * 5L + 22L, units * 9L + 40L, units * 8L + 21L)), units * 6L + 15L);
        score += chunkByLoadCharterFlightPlanDispatchConnectRes.size();
        long stepsPassedCharterFlightPlanRes = VTSCharterFlightPlan.stepsPassedCharterFlightPlan(units * 8L + 20L, new ArrayList<>(List.of(units * 6L + 14L, units * 9L + 3L, units * 8L + 7L, units * 6L + 14L, units * 5L + 8L)));
        score += stepsPassedCharterFlightPlanRes;
        long decodeCharterFlightPlanSlottingRes = VTSCharterFlightPlanAdapter.decodeCharterFlightPlanSlotting("LOUNGE");
        score += decodeCharterFlightPlanSlottingRes;
        boolean canProcessCharterFlightPlanRes = VTSCharterFlightPlan.canProcessCharterFlightPlan(units * 6L + 37L, units * 5L + 25L, units * 6L + 5L);
        if (canProcessCharterFlightPlanRes) score += 7L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFlightPlanTurnRes = VTSCharterFlightPlanCalc.yieldPerMileCharterFlightPlanTurn((double) units * 0.87 + 24.2, (double) units * 2.88 + 8.9);
        score += (long) yieldPerMileCharterFlightPlanTurnRes;
        long runningBalanceCharterFlightPlanDispatchRes = VTSCharterFlightPlanJob.runningBalanceCharterFlightPlanDispatch(new ArrayList<>(List.of(9L, 4L, 64L, 89L)), 1615L);
        score += runningBalanceCharterFlightPlanDispatchRes;
        long excessCharterFlightPlanGateRes = VTSCharterFlightPlanJob.excessCharterFlightPlanGate(new ArrayList<>(List.of(40L, 53L, 51L)), 991L);
        score += excessCharterFlightPlanGateRes;
        long spreadOfCharterFlightPlanWeatherRes = VTSCharterFlightPlanJob.spreadOfCharterFlightPlanWeather(new ArrayList<>(List.of(units * 7L + 20L, units * 5L + 6L, units * 2L + 24L)));
        score += spreadOfCharterFlightPlanWeatherRes;
        long freeUnitCharterFlightPlanRes = VTSCharterFlightPlan.freeUnitCharterFlightPlan(units * 3L + 40L, units * 6L + 8L);
        score += freeUnitCharterFlightPlanRes;
        long missedRunsCharterFlightPlanWeatherRes = VTSCharterFlightPlanSchedule.missedRunsCharterFlightPlanWeather(units * 1L + 20L, units * 2L + 19L);
        score += missedRunsCharterFlightPlanWeatherRes;
        long nextOpenDayCharterFlightPlanGalleyRes = VTSCharterFlightPlanSchedule.nextOpenDayCharterFlightPlanGalley(831L, new ArrayList<>(List.of(67L, 81L, 42L, 74L, 1L)));
        score += nextOpenDayCharterFlightPlanGalleyRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterFlightPlanApronRes = VTSCharterFlightPlanAuditHook.auditCharterFlightPlanApron(caseId + "-c", caseId + "-a", units * 6L + 26L, units * 2L + 32L);
        notes = notes + ("|" + auditCharterFlightPlanApronRes);
        String windowNowCharterFlightPlanManifestRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanManifest(1544L, 2155L);
        notes = notes + ("/" + windowNowCharterFlightPlanManifestRes);
        boolean respondCharterFlightPlanMealAcceptsRes = VTSCharterFlightPlanHandler.respondCharterFlightPlanMealAccepts("unknown", 1752L, 37L);
        if (respondCharterFlightPlanMealAcceptsRes) score += 6L;
        long batchCountCharterFlightPlanConnectRes = VTSCharterFlightPlanJob.batchCountCharterFlightPlanConnect(new ArrayList<>(List.of(65L, 55L, 4L, 30L, 31L)), 1736L);
        score += batchCountCharterFlightPlanConnectRes;
        String rateCharterFlightPlanBeltTreeRes = VTSCharterFlightPlanPolicy.rateCharterFlightPlanBeltTree(1062L, 580L, 2236L);
        notes = notes + (";" + rateCharterFlightPlanBeltTreeRes);
        String judgeCharterFlightPlanPushbackTreeRes = VTSCharterFlightPlanPolicy.judgeCharterFlightPlanPushbackTree(2549L, 1666L, 2883L);
        notes = notes + ("|" + judgeCharterFlightPlanPushbackTreeRes);
        double takeoffMassKgCharterFlightPlanPaxRes = VTSCharterFlightPlanCalc.takeoffMassKgCharterFlightPlanPax((double) units * 3.39 + 17.4, (double) units * 3.11 + 15.5, (double) units * 2.75 + 26.6, (double) units * 3.49 + 1.4);
        score += (long) takeoffMassKgCharterFlightPlanPaxRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCharterFlightPlanHangarOkRes = VTSCharterFlightPlanValidator.screenCharterFlightPlanHangarOk(units * 7L + 3L, units * 2L + 25L);
        if (screenCharterFlightPlanHangarOkRes) score += 2L;
        long interpolateCharterFlightPlanRes = VTSCharterFlightPlan.interpolateCharterFlightPlan(units * 4L + 27L);
        score += interpolateCharterFlightPlanRes;
        boolean enforceCharterFlightPlanLimitRes = VTSCharterFlightPlan.enforceCharterFlightPlanLimit(53.6, 88.4, 81.8);
        if (enforceCharterFlightPlanLimitRes) score += 5L;
        long ageCharterFlightPlanRes = VTSCharterFlightPlan.ageCharterFlightPlan(1793L, 88L);
        score += ageCharterFlightPlanRes;
        String windowNowCharterFlightPlanGalleyRes = VTSCharterFlightPlanSchedule.windowNowCharterFlightPlanGalley(2952L, 612L);
        notes = notes + ("|" + windowNowCharterFlightPlanGalleyRes);
        boolean isDueCharterFlightPlanDispatchRes = VTSCharterFlightPlanSchedule.isDueCharterFlightPlanDispatch(2989L, 1967L, 628L);
        if (isDueCharterFlightPlanDispatchRes) score += 4L;
        double crewDutyHoursCharterFlightPlanBagWeatherRes = VTSCharterFlightPlanCalc.crewDutyHoursCharterFlightPlanBagWeather((double) units * 2.15 + 19.0, (double) units * 2.28 + 3.2, (double) units * 3.29 + 23.5);
        score += (long) crewDutyHoursCharterFlightPlanBagWeatherRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFlightPlanRampRes = VTSCharterFlightPlanCalc.yieldPerMileCharterFlightPlanRamp((double) units * 2.42 + 25.7, (double) units * 1.19 + 15.0);
        score += (long) yieldPerMileCharterFlightPlanRampRes;
        long delayCharterFlightPlanRetryRes = VTSCharterFlightPlan.delayCharterFlightPlanRetry(1670L, 760L, 2212L);
        score += delayCharterFlightPlanRetryRes;
        String labelCharterFlightPlanUpliftRes = VTSCharterFlightPlanMapper.labelCharterFlightPlanUplift(units * 1L + 28L, "", units * 6L + 32L);
        notes = notes + ("/" + labelCharterFlightPlanUpliftRes);
        String rateCharterFlightPlanCargoRes = VTSCharterFlightPlanPolicy.rateCharterFlightPlanCargo(1513L, 651L, 1394L);
        notes = notes + ("," + rateCharterFlightPlanCargoRes);
        List<Long> allocateCharterFlightPlanRes = VTSCharterFlightPlan.allocateCharterFlightPlan(2110L, new ArrayList<>(List.of(40L, 17L, 35L, 12L)));
        score += allocateCharterFlightPlanRes.size();
        String decideCharterFlightPlanSlottingScoreRes = VTSCharterFlightPlanPolicy.decideCharterFlightPlanSlottingScore(units * 5L + 23L, units * 4L + 3L, units * 4L + 16L);
        notes = notes + (";" + decideCharterFlightPlanSlottingScoreRes);
        double bagExcessFeeCharterFlightPlanMileageRes = VTSCharterFlightPlanCalc.bagExcessFeeCharterFlightPlanMileage((double) units * 1.42 + 12.1, (double) units * 3.08 + 13.9, (double) units * 3.99 + 9.7, (double) units * 1.53 + 16.8);
        score += (long) bagExcessFeeCharterFlightPlanMileageRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterFlightPlanMileageTreeRes = VTSCharterFlightPlanPolicy.routeCharterFlightPlanMileageTree(2025L, 1686L, 1340L);
        notes = notes + ("/" + routeCharterFlightPlanMileageTreeRes);
        String negotiateCharterFlightPlanRampRes = VTSCharterFlightPlanAdapter.negotiateCharterFlightPlanRamp(1375L, "DISPATCH");
        notes = notes + (";" + negotiateCharterFlightPlanRampRes);
        long validateCharterFlightPlanPushbackMaskRes = VTSCharterFlightPlanValidator.validateCharterFlightPlanPushbackMask(2400L, 2205L);
        score += validateCharterFlightPlanPushbackMaskRes;
        boolean vetCharterFlightPlanRampOkRes = VTSCharterFlightPlanValidator.vetCharterFlightPlanRampOk(2498L, 2069L);
        if (vetCharterFlightPlanRampOkRes) score += 7L;
        String severityCharterFlightPlanUpgradeRes = VTSCharterFlightPlanAuditHook.severityCharterFlightPlanUpgrade(caseId + "-d", units * 9L + 3L, units * 5L + 32L);
        notes = notes + ("," + severityCharterFlightPlanUpgradeRes);
        String digestCharterFlightPlanPalletRes = VTSCharterFlightPlanMapper.digestCharterFlightPlanPallet("", units * 2L + 30L, units * 1L + 14L);
        notes = notes + (";" + digestCharterFlightPlanPalletRes);
        long modularCharterFlightPlanKeyRes = VTSCharterFlightPlan.modularCharterFlightPlanKey(1377L);
        score += modularCharterFlightPlanKeyRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterFlightPlan review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterFlightPlanCabinVerdictRes = VTSCharterFlightPlanValidator.checkCharterFlightPlanCabinVerdict(2776L, 1871L);
        notes = notes + (";" + checkCharterFlightPlanCabinVerdictRes);
        boolean handleCharterFlightPlanGateAcceptsRes = VTSCharterFlightPlanHandler.handleCharterFlightPlanGateAccepts("accept", 973L, 2879L);
        if (handleCharterFlightPlanGateAcceptsRes) score += 7L;
        long sampledSumCharterFlightPlanApronRes = VTSCharterFlightPlanJob.sampledSumCharterFlightPlanApron(new ArrayList<>(List.of(units * 9L + 4L, units * 7L + 2L, units * 3L + 36L)));
        score += sampledSumCharterFlightPlanApronRes;
        long runningBalanceCharterFlightPlanSlottingRes = VTSCharterFlightPlanJob.runningBalanceCharterFlightPlanSlotting(new ArrayList<>(List.of(units * 4L + 33L, units * 2L + 17L, units * 9L + 24L)), units * 3L + 13L);
        score += runningBalanceCharterFlightPlanSlottingRes;
        String classifyCharterFlightPlanSectorMemberRes = VTSCharterFlightPlanPolicy.classifyCharterFlightPlanSectorMember(units * 1L + 11L, units * 6L + 30L, (units % 2L) == 0L);
        notes = notes + ("|" + classifyCharterFlightPlanSectorMemberRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterFlightPlan(String caseId, long units) {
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
