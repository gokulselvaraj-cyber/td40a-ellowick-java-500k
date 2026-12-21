package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterCrewSwap: runs every rule and layer of the entity in steps. */
public final class VTSCharterCrewSwapReview {
    private VTSCharterCrewSwapReview() {}

    // CharterCrewSwap review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterCrewSwapStandRes = VTSCharterCrewSwapSchedule.nextRunCharterCrewSwapStand(1408L);
        score += nextRunCharterCrewSwapStandRes;
        long forecastCharterCrewSwapRecentRes = VTSCharterCrewSwap.forecastCharterCrewSwapRecent(new ArrayList<>(List.of(6L, 25L, 31L)));
        score += forecastCharterCrewSwapRecentRes;
        double loadFactorPctCharterCrewSwapBoardingRes = VTSCharterCrewSwapCalc.loadFactorPctCharterCrewSwapBoarding((double) units * 1.45 + 8.7, (double) units * 0.76 + 20.2);
        score += (long) loadFactorPctCharterCrewSwapBoardingRes;
        long inspectCharterCrewSwapConnectErrorsRes = VTSCharterCrewSwapValidator.inspectCharterCrewSwapConnectErrors(units * 7L + 13L, units * 5L + 2L);
        score += inspectCharterCrewSwapConnectErrorsRes;
        long checkCharterCrewSwapBlockErrorsRes = VTSCharterCrewSwapValidator.checkCharterCrewSwapBlockErrors(1172L, 2841L);
        score += checkCharterCrewSwapBlockErrorsRes;
        double takeoffMassKgCharterCrewSwapRadarRes = VTSCharterCrewSwapCalc.takeoffMassKgCharterCrewSwapRadar((double) units * 3.24 + 19.5, (double) units * 2.07 + 23.9, (double) units * 1.99 + 17.4, (double) units * 1.3 + 30.0);
        score += (long) takeoffMassKgCharterCrewSwapRadarRes;
        String routeCharterCrewSwapPushbackMemberRes = VTSCharterCrewSwapPolicy.routeCharterCrewSwapPushbackMember(units * 7L + 16L, units * 3L + 36L, (units % 2L) == 1L);
        notes = notes + (";" + routeCharterCrewSwapPushbackMemberRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCharterCrewSwapBoardingRatioRes = VTSCharterCrewSwap.tallyCharterCrewSwapBoardingRatio(2237L);
        score += tallyCharterCrewSwapBoardingRatioRes;
        String classifyCharterCrewSwapTailRes = VTSCharterCrewSwapPolicy.classifyCharterCrewSwapTail(units * 3L + 1L, units * 5L + 23L, units * 6L + 4L);
        notes = notes + ("/" + classifyCharterCrewSwapTailRes);
        List<Long> chunkByLoadCharterCrewSwapUpgradeRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapUpgrade(new ArrayList<>(List.of(78L, 42L, 57L)), 2860L);
        score += chunkByLoadCharterCrewSwapUpgradeRes.size();
        long checkCharterCrewSwapGateMaskRes = VTSCharterCrewSwapValidator.checkCharterCrewSwapGateMask(units * 3L + 20L, units * 5L + 29L);
        score += checkCharterCrewSwapGateMaskRes;
        String auditCharterCrewSwapRes = VTSCharterCrewSwap.auditCharterCrewSwap("desk", "ops", 2402L, 2481L);
        notes = notes + ("|" + auditCharterCrewSwapRes);
        long bandIndexCharterCrewSwapRes = VTSCharterCrewSwap.bandIndexCharterCrewSwap(1684L, new ArrayList<>(List.of(42L, 53L, 84L, 79L, 17L)));
        score += bandIndexCharterCrewSwapRes;
        String inspectCharterCrewSwapTaxiVerdictKioskRes = VTSCharterCrewSwapValidator.inspectCharterCrewSwapTaxiVerdictKiosk(1679L, 209L);
        notes = notes + ("/" + inspectCharterCrewSwapTaxiVerdictKioskRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCharterCrewSwapWeightedRes = VTSCharterCrewSwap.averageCharterCrewSwapWeighted(new ArrayList<>(List.of(7L, 37L, 56L)), new ArrayList<>(List.of(34L, 89L, 53L)));
        score += averageCharterCrewSwapWeightedRes;
        List<Long> chunkByLoadCharterCrewSwapRadarStandRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapRadarStand(new ArrayList<>(List.of(units * 6L + 29L, units * 9L + 37L, units * 7L + 1L, units * 5L + 40L, units * 6L + 12L)), units * 9L + 36L);
        score += chunkByLoadCharterCrewSwapRadarStandRes.size();
        String inspectCharterCrewSwapTaxiVerdictRes = VTSCharterCrewSwapValidator.inspectCharterCrewSwapTaxiVerdict(2395L, 2230L);
        notes = notes + (";" + inspectCharterCrewSwapTaxiVerdictRes);
        long envelopeSumCharterCrewSwapDispatchRes = VTSCharterCrewSwapAdapter.envelopeSumCharterCrewSwapDispatch(new ArrayList<>(List.of(units * 2L + 6L, units * 1L + 4L, units * 4L + 24L, units * 3L + 37L)));
        score += envelopeSumCharterCrewSwapDispatchRes;
        String summaryCharterCrewSwapKioskRes = VTSCharterCrewSwapMapper.summaryCharterCrewSwapKiosk(units * 1L + 1L, units * 4L + 17L);
        notes = notes + ("," + summaryCharterCrewSwapKioskRes);
        String gradeCharterCrewSwapDispatchScoreRes = VTSCharterCrewSwapPolicy.gradeCharterCrewSwapDispatchScore(1183L, 2153L, 1346L);
        notes = notes + ("," + gradeCharterCrewSwapDispatchScoreRes);
        String digestCharterCrewSwapTurnRes = VTSCharterCrewSwapMapper.digestCharterCrewSwapTurn(units * 5L + 35L, units * 9L + 32L);
        notes = notes + ("," + digestCharterCrewSwapTurnRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterCrewSwapKioskRes = VTSCharterCrewSwapJob.spreadOfCharterCrewSwapKiosk(new ArrayList<>(List.of(units * 8L + 31L, units * 3L + 26L, units * 6L + 23L, units * 7L + 4L)));
        score += spreadOfCharterCrewSwapKioskRes;
        String negotiateCharterCrewSwapHangarRes = VTSCharterCrewSwapAdapter.negotiateCharterCrewSwapHangar(2170L, "LOAD");
        notes = notes + ("," + negotiateCharterCrewSwapHangarRes);
        String severityCharterCrewSwapDispatchRes = VTSCharterCrewSwapAuditHook.severityCharterCrewSwapDispatch("batch", 2362L, 1346L);
        notes = notes + (";" + severityCharterCrewSwapDispatchRes);
        long parityCharterCrewSwapRes = VTSCharterCrewSwap.parityCharterCrewSwap(141L);
        score += parityCharterCrewSwapRes;
        double takeoffMassKgCharterCrewSwapGateRes = VTSCharterCrewSwapCalc.takeoffMassKgCharterCrewSwapGate((double) units * 2.52 + 1.2, (double) units * 1.68 + 2.1, (double) units * 2.75 + 9.2, (double) units * 1.32 + 7.7);
        score += (long) takeoffMassKgCharterCrewSwapGateRes;
        String vetCharterCrewSwapApronNotesRes = VTSCharterCrewSwapValidator.vetCharterCrewSwapApronNotes(2687L, 1724L);
        notes = notes + ("," + vetCharterCrewSwapApronNotesRes);
        String viewCharterCrewSwapBoardingRes = VTSCharterCrewSwapMapper.viewCharterCrewSwapBoarding(units * 5L + 13L, units * 2L + 15L);
        notes = notes + ("/" + viewCharterCrewSwapBoardingRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterCrewSwapRes = VTSCharterCrewSwap.flagRepeatCharterCrewSwap(new ArrayList<>(List.of(units * 6L + 15L, units * 6L + 17L, units * 6L + 19L, units * 5L + 7L)), units * 6L + 23L, units * 6L + 10L);
        if (flagRepeatCharterCrewSwapRes) score += 6L;
        long missedRunsCharterCrewSwapRadarRes = VTSCharterCrewSwapSchedule.missedRunsCharterCrewSwapRadar(557L, 2380L);
        score += missedRunsCharterCrewSwapRadarRes;
        long batchCountCharterCrewSwapPalletRes = VTSCharterCrewSwapJob.batchCountCharterCrewSwapPallet(new ArrayList<>(List.of(57L, 6L, 18L, 35L, 20L)), 2987L);
        score += batchCountCharterCrewSwapPalletRes;
        String receiveCharterCrewSwapPushbackRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapPushback("approve", units * 1L + 22L);
        notes = notes + ("," + receiveCharterCrewSwapPushbackRes);
        boolean withinLimitCharterCrewSwapRes = VTSCharterCrewSwap.withinLimitCharterCrewSwap((double) units * 1.02 + 21.5, (double) units * 1.86 + 2.0, (double) units * 0.52 + 16.9);
        if (withinLimitCharterCrewSwapRes) score += 9L;
        String labelCharterCrewSwapWeatherRes = VTSCharterCrewSwapMapper.labelCharterCrewSwapWeather(units * 8L + 39L, units * 1L + 32L);
        notes = notes + ("/" + labelCharterCrewSwapWeatherRes);
        List<Long> tallyBandsCharterCrewSwapLoungeRes = VTSCharterCrewSwapJob.tallyBandsCharterCrewSwapLounge(new ArrayList<>(List.of(45L, 65L, 71L, 50L, 19L)));
        score += tallyBandsCharterCrewSwapLoungeRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterCrewSwapPushbackRes = VTSCharterCrewSwapAdapter.wrapCharterCrewSwapPushback("BELT", 2344L);
        notes = notes + ("|" + wrapCharterCrewSwapPushbackRes);
        List<Long> rationCharterCrewSwapRes = VTSCharterCrewSwap.rationCharterCrewSwap(new ArrayList<>(List.of(units * 2L + 33L, units * 5L + 23L, units * 7L + 17L, units * 4L + 15L)), units * 6L + 17L);
        score += rationCharterCrewSwapRes.size();
        List<Long> allocateCharterCrewSwapRes = VTSCharterCrewSwap.allocateCharterCrewSwap(637L, new ArrayList<>(List.of(75L, 87L, 18L)));
        score += allocateCharterCrewSwapRes.size();
        long excessCharterCrewSwapFareRes = VTSCharterCrewSwapJob.excessCharterCrewSwapFare(new ArrayList<>(List.of(19L, 55L, 88L, 1L, 21L)), 678L);
        score += excessCharterCrewSwapFareRes;
        String judgeCharterCrewSwapBeltLadderRes = VTSCharterCrewSwapPolicy.judgeCharterCrewSwapBeltLadder(units * 4L + 15L, units * 5L + 22L);
        notes = notes + ("/" + judgeCharterCrewSwapBeltLadderRes);
        boolean respondCharterCrewSwapTailAcceptsRes = VTSCharterCrewSwapHandler.respondCharterCrewSwapTailAccepts("accept", units * 8L + 35L, units * 2L + 40L);
        if (respondCharterCrewSwapTailAcceptsRes) score += 1L;
        long handleCharterCrewSwapTurnWeightRes = VTSCharterCrewSwapHandler.handleCharterCrewSwapTurnWeight("approve", 2622L, 2965L);
        score += handleCharterCrewSwapTurnWeightRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCharterCrewSwapRes = VTSCharterCrewSwap.ageCharterCrewSwap(units * 3L + 2L, units * 3L + 4L);
        score += ageCharterCrewSwapRes;
        long nearestCharterCrewSwapPointRes = VTSCharterCrewSwap.nearestCharterCrewSwapPoint(1191L, new ArrayList<>(List.of(28L, 28L, 56L)));
        score += nearestCharterCrewSwapPointRes;
        String stampCharterCrewSwapTailRes = VTSCharterCrewSwapAuditHook.stampCharterCrewSwapTail(caseId + "-d", caseId + "-d", units * 6L + 26L, units * 9L + 17L);
        notes = notes + ("," + stampCharterCrewSwapTailRes);
        String exportCharterCrewSwapGalleyRes = VTSCharterCrewSwapMapper.exportCharterCrewSwapGalley(units * 5L + 32L, units * 2L + 34L);
        notes = notes + ("|" + exportCharterCrewSwapGalleyRes);
        String gradeCharterCrewSwapMileageMemberRes = VTSCharterCrewSwapPolicy.gradeCharterCrewSwapMileageMember(1273L, 709L, true);
        notes = notes + ("," + gradeCharterCrewSwapMileageMemberRes);
        double delayCompensationCharterCrewSwapTaxiRes = VTSCharterCrewSwapCalc.delayCompensationCharterCrewSwapTaxi((double) units * 1.27 + 11.6, (double) units * 0.99 + 20.7, (double) units * 2.78 + 24.1, (double) units * 0.59 + 14.3, (double) units * 3.95 + 4.6);
        score += (long) delayCompensationCharterCrewSwapTaxiRes;
        double delayCompensationCharterCrewSwapCabinRes = VTSCharterCrewSwapCalc.delayCompensationCharterCrewSwapCabin((double) units * 1.35 + 9.4, (double) units * 3.4 + 6.3, (double) units * 1.76 + 12.5, (double) units * 0.6 + 15.2, (double) units * 1.87 + 8.8);
        score += (long) delayCompensationCharterCrewSwapCabinRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterCrewSwapRerouteRes = VTSCharterCrewSwapMapper.labelCharterCrewSwapReroute(units * 3L + 5L, units * 1L + 34L);
        notes = notes + ("|" + labelCharterCrewSwapRerouteRes);
        long nextRunCharterCrewSwapPalletRes = VTSCharterCrewSwapSchedule.nextRunCharterCrewSwapPallet(1306L);
        score += nextRunCharterCrewSwapPalletRes;
        String negotiateCharterCrewSwapBeltRes = VTSCharterCrewSwapAdapter.negotiateCharterCrewSwapBelt(2362L, "MANIFEST");
        notes = notes + (";" + negotiateCharterCrewSwapBeltRes);
        String classifyCharterCrewSwapPalletTreeRes = VTSCharterCrewSwapPolicy.classifyCharterCrewSwapPalletTree(units * 8L + 6L, units * 7L + 36L, units * 5L + 10L);
        notes = notes + ("|" + classifyCharterCrewSwapPalletTreeRes);
        String calendarCharterCrewSwapRes = VTSCharterCrewSwap.calendarCharterCrewSwap(5L, 5L);
        notes = notes + ("|" + calendarCharterCrewSwapRes);
        long weighCharterCrewSwapPriorityRes = VTSCharterCrewSwap.weighCharterCrewSwapPriority(164L, 878L, 952L, false);
        score += weighCharterCrewSwapPriorityRes;
        long receiveCharterCrewSwapStandAmountRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapStandAmount("accept", 2789L, 1112L);
        score += receiveCharterCrewSwapStandAmountRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterCrewSwapMileageRes = VTSCharterCrewSwapAuditHook.auditCharterCrewSwapMileage("batch", "desk", 2402L, 1140L);
        notes = notes + ("/" + auditCharterCrewSwapMileageRes);
        List<Long> chunkByLoadCharterCrewSwapMealRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapMeal(new ArrayList<>(List.of(units * 8L + 35L, units * 9L + 36L, units * 6L + 26L, units * 3L + 28L, units * 8L + 38L)), units * 2L + 24L);
        score += chunkByLoadCharterCrewSwapMealRes.size();
        String exportCharterCrewSwapBlockRes = VTSCharterCrewSwapMapper.exportCharterCrewSwapBlock(units * 2L + 25L, units * 4L + 2L);
        notes = notes + (";" + exportCharterCrewSwapBlockRes);
        long priceCharterCrewSwapWeatherFactorRes = VTSCharterCrewSwap.priceCharterCrewSwapWeatherFactor(612L);
        score += priceCharterCrewSwapWeatherFactorRes;
        double ancillaryShareCharterCrewSwapFuelRes = VTSCharterCrewSwapCalc.ancillaryShareCharterCrewSwapFuel((double) units * 1.35 + 11.4, (double) units * 2.36 + 21.5);
        score += (long) ancillaryShareCharterCrewSwapFuelRes;
        boolean screenCharterCrewSwapDispatchRes = VTSCharterCrewSwapValidator.screenCharterCrewSwapDispatch(679L, 563L);
        if (screenCharterCrewSwapDispatchRes) score += 9L;
        String severityCharterCrewSwapTaxiRes = VTSCharterCrewSwapAuditHook.severityCharterCrewSwapTaxi(caseId + "-c", units * 6L + 32L, units * 3L + 12L);
        notes = notes + (";" + severityCharterCrewSwapTaxiRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterCrewSwapLoungeRes = VTSCharterCrewSwapJob.excessCharterCrewSwapLounge(new ArrayList<>(List.of(16L, 46L, 66L, 82L)), 2013L);
        score += excessCharterCrewSwapLoungeRes;
        String receiveCharterCrewSwapBoardingStrictRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapBoardingStrict("approve", 1251L, 10L);
        notes = notes + ("/" + receiveCharterCrewSwapBoardingStrictRes);
        List<Long> chunkByLoadCharterCrewSwapRadarRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapRadar(new ArrayList<>(List.of(units * 9L + 8L, units * 8L + 20L, units * 3L + 9L, units * 6L + 6L)), units * 5L + 40L);
        score += chunkByLoadCharterCrewSwapRadarRes.size();
        String screenCharterCrewSwapTaxiVerdictRes = VTSCharterCrewSwapValidator.screenCharterCrewSwapTaxiVerdict(331L, 526L);
        notes = notes + ("/" + screenCharterCrewSwapTaxiVerdictRes);
        long missedRunsCharterCrewSwapGateRes = VTSCharterCrewSwapSchedule.missedRunsCharterCrewSwapGate(1292L, 1038L);
        score += missedRunsCharterCrewSwapGateRes;
        long checkCharterCrewSwapMileageErrorsRes = VTSCharterCrewSwapValidator.checkCharterCrewSwapMileageErrors(2468L, 2895L);
        score += checkCharterCrewSwapMileageErrorsRes;
        String windowNowCharterCrewSwapHangarRes = VTSCharterCrewSwapSchedule.windowNowCharterCrewSwapHangar(units * 9L + 19L, units * 6L + 38L);
        notes = notes + ("," + windowNowCharterCrewSwapHangarRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterCrewSwapMealRes = VTSCharterCrewSwapJob.runningBalanceCharterCrewSwapMeal(new ArrayList<>(List.of(67L, 84L, 83L)), 62L);
        score += runningBalanceCharterCrewSwapMealRes;
        long spreadOfCharterCrewSwapCargoRes = VTSCharterCrewSwapJob.spreadOfCharterCrewSwapCargo(new ArrayList<>(List.of(units * 8L + 1L, units * 8L + 37L, units * 6L + 15L, units * 7L + 25L)));
        score += spreadOfCharterCrewSwapCargoRes;
        String classifyCharterCrewSwapManifestTreeRes = VTSCharterCrewSwapPolicy.classifyCharterCrewSwapManifestTree(units * 1L + 29L, units * 4L + 2L, units * 3L + 35L);
        notes = notes + ("/" + classifyCharterCrewSwapManifestTreeRes);
        String encodeCharterCrewSwapSlotRes = VTSCharterCrewSwapAdapter.encodeCharterCrewSwapSlot(units * 4L + 21L);
        notes = notes + ("|" + encodeCharterCrewSwapSlotRes);
        long validateCharterCrewSwapUpliftMaskRes = VTSCharterCrewSwapValidator.validateCharterCrewSwapUpliftMask(117L, 1335L);
        score += validateCharterCrewSwapUpliftMaskRes;
        long unmatchedCharterCrewSwapRes = VTSCharterCrewSwap.unmatchedCharterCrewSwap(new ArrayList<>(List.of(units * 7L + 22L, units * 5L + 36L, units * 5L + 25L, units * 6L + 39L, units * 3L + 30L)), new ArrayList<>(List.of(units * 7L + 7L, units * 4L + 33L, units * 8L + 20L)), units * 6L + 24L);
        score += unmatchedCharterCrewSwapRes;
        long freeUnitCharterCrewSwapRes = VTSCharterCrewSwap.freeUnitCharterCrewSwap(2935L, 850L);
        score += freeUnitCharterCrewSwapRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterCrewSwapBeltRes = VTSCharterCrewSwapCalc.ancillaryShareCharterCrewSwapBelt((double) units * 3.67 + 24.2, (double) units * 0.84 + 25.6);
        score += (long) ancillaryShareCharterCrewSwapBeltRes;
        String judgeCharterCrewSwapHoldLadderRes = VTSCharterCrewSwapPolicy.judgeCharterCrewSwapHoldLadder(798L, 316L);
        notes = notes + (";" + judgeCharterCrewSwapHoldLadderRes);
        double loadFactorPctCharterCrewSwapDispatchRes = VTSCharterCrewSwapCalc.loadFactorPctCharterCrewSwapDispatch((double) units * 3.24 + 11.1, (double) units * 1.37 + 28.8);
        score += (long) loadFactorPctCharterCrewSwapDispatchRes;
        String classifyCharterCrewSwapGateTreeRes = VTSCharterCrewSwapPolicy.classifyCharterCrewSwapGateTree(553L, 1932L, 2846L);
        notes = notes + ("/" + classifyCharterCrewSwapGateTreeRes);
        long missedRunsCharterCrewSwapSlotRes = VTSCharterCrewSwapSchedule.missedRunsCharterCrewSwapSlot(units * 5L + 37L, units * 2L + 26L);
        score += missedRunsCharterCrewSwapSlotRes;
        String labelCharterCrewSwapUpgradeRes = VTSCharterCrewSwapMapper.labelCharterCrewSwapUpgrade(units * 2L + 6L, units * 8L + 5L);
        notes = notes + (";" + labelCharterCrewSwapUpgradeRes);
        long modularCharterCrewSwapKeyRes = VTSCharterCrewSwap.modularCharterCrewSwapKey(1019L);
        score += modularCharterCrewSwapKeyRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterCrewSwapPushbackTreeRes = VTSCharterCrewSwapPolicy.routeCharterCrewSwapPushbackTree(units * 2L + 15L, units * 1L + 15L, units * 3L + 13L);
        notes = notes + ("|" + routeCharterCrewSwapPushbackTreeRes);
        long decodeCharterCrewSwapMileageRes = VTSCharterCrewSwapAdapter.decodeCharterCrewSwapMileage("BLOCK");
        score += decodeCharterCrewSwapMileageRes;
        long excessCharterCrewSwapDispatchRes = VTSCharterCrewSwapJob.excessCharterCrewSwapDispatch(new ArrayList<>(List.of(units * 3L + 22L, units * 3L + 33L, units * 6L + 25L, units * 9L + 23L, units * 9L + 5L)), units * 9L + 32L);
        score += excessCharterCrewSwapDispatchRes;
        String rateCharterCrewSwapMileageTreeRes = VTSCharterCrewSwapPolicy.rateCharterCrewSwapMileageTree(units * 3L + 21L, units * 6L + 16L, units * 6L + 36L);
        notes = notes + ("|" + rateCharterCrewSwapMileageTreeRes);
        String hysteresisCharterCrewSwapRes = VTSCharterCrewSwap.hysteresisCharterCrewSwap(units * 2L + 36L, caseId + "-c");
        notes = notes + (";" + hysteresisCharterCrewSwapRes);
        String screenCharterCrewSwapSlotNotesRes = VTSCharterCrewSwapValidator.screenCharterCrewSwapSlotNotes(units * 4L + 13L, units * 9L + 35L);
        notes = notes + ("/" + screenCharterCrewSwapSlotNotesRes);
        long collapseRepeatsCharterCrewSwapHangarRes = VTSCharterCrewSwapJob.collapseRepeatsCharterCrewSwapHangar(new ArrayList<>(List.of(38L, 45L, 34L, 50L)));
        score += collapseRepeatsCharterCrewSwapHangarRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterCrewSwapRerouteRes = VTSCharterCrewSwapSchedule.nextOpenDayCharterCrewSwapReroute(units * 2L + 16L, new ArrayList<>(List.of(units * 1L + 21L, units * 2L + 30L, units * 1L + 18L)));
        score += nextOpenDayCharterCrewSwapRerouteRes;
        long inspectCharterCrewSwapBeltErrorsRes = VTSCharterCrewSwapValidator.inspectCharterCrewSwapBeltErrors(units * 6L + 26L, units * 8L + 20L);
        score += inspectCharterCrewSwapBeltErrorsRes;
        long trendCharterCrewSwapOutlookRes = VTSCharterCrewSwap.trendCharterCrewSwapOutlook(new ArrayList<>(List.of(24L, 36L, 1L, 3L)), 1296L);
        score += trendCharterCrewSwapOutlookRes;
        long validateCharterCrewSwapRadarErrorsRes = VTSCharterCrewSwapValidator.validateCharterCrewSwapRadarErrors(units * 4L + 10L, units * 7L + 30L);
        score += validateCharterCrewSwapRadarErrorsRes;
        String classifyCharterCrewSwapLoadRes = VTSCharterCrewSwap.classifyCharterCrewSwapLoad((double) units * 3.22 + 6.6, (double) units * 1.99 + 12.7, (double) units * 0.64 + 23.1);
        notes = notes + ("/" + classifyCharterCrewSwapLoadRes);
        String gradeCharterCrewSwapSlottingLadderRes = VTSCharterCrewSwapPolicy.gradeCharterCrewSwapSlottingLadder(2599L, 2052L);
        notes = notes + ("," + gradeCharterCrewSwapSlottingLadderRes);
        long backoffCharterCrewSwapRes = VTSCharterCrewSwap.backoffCharterCrewSwap(2890L, 2707L, 1628L);
        score += backoffCharterCrewSwapRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterCrewSwapUpliftVerdictRes = VTSCharterCrewSwapValidator.vetCharterCrewSwapUpliftVerdict(2576L, 1569L);
        notes = notes + ("," + vetCharterCrewSwapUpliftVerdictRes);
        double delayCompensationCharterCrewSwapBeltRes = VTSCharterCrewSwapCalc.delayCompensationCharterCrewSwapBelt((double) units * 3.05 + 5.5, (double) units * 2.26 + 11.2, (double) units * 2.31 + 27.1, (double) units * 1.99 + 5.7, (double) units * 1.81 + 1.7);
        score += (long) delayCompensationCharterCrewSwapBeltRes;
        String decideCharterCrewSwapGateScoreRes = VTSCharterCrewSwapPolicy.decideCharterCrewSwapGateScore(1968L, 725L, 2636L);
        notes = notes + (";" + decideCharterCrewSwapGateScoreRes);
        boolean isDueCharterCrewSwapMileageRes = VTSCharterCrewSwapSchedule.isDueCharterCrewSwapMileage(1103L, 916L, 2551L);
        if (isDueCharterCrewSwapMileageRes) score += 5L;
        String stampCharterCrewSwapGalleyRes = VTSCharterCrewSwapAuditHook.stampCharterCrewSwapGalley("batch", "ops", 1415L, 1305L);
        notes = notes + ("|" + stampCharterCrewSwapGalleyRes);
        String snapshotCharterCrewSwapTailRes = VTSCharterCrewSwapMapper.snapshotCharterCrewSwapTail(units * 4L + 3L, units * 8L + 24L);
        notes = notes + ("," + snapshotCharterCrewSwapTailRes);
        long decodeCharterCrewSwapCargoRes = VTSCharterCrewSwapAdapter.decodeCharterCrewSwapCargo("STAND");
        score += decodeCharterCrewSwapCargoRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterCrewSwapConnectRes = VTSCharterCrewSwapCalc.delayCompensationCharterCrewSwapConnect((double) units * 1.96 + 6.3, (double) units * 1.39 + 26.8, (double) units * 3.42 + 26.3, (double) units * 1.41 + 13.8, (double) units * 3.35 + 17.7);
        score += (long) delayCompensationCharterCrewSwapConnectRes;
        long steadyBandCharterCrewSwapRes = VTSCharterCrewSwap.steadyBandCharterCrewSwap(units * 5L + 21L, units * 6L + 4L);
        score += steadyBandCharterCrewSwapRes;
        double ancillaryShareCharterCrewSwapTurnRes = VTSCharterCrewSwapCalc.ancillaryShareCharterCrewSwapTurn((double) units * 3.81 + 19.8, (double) units * 3.12 + 29.5);
        score += (long) ancillaryShareCharterCrewSwapTurnRes;
        long dominantCharterCrewSwapLineRes = VTSCharterCrewSwap.dominantCharterCrewSwapLine(new ArrayList<>(List.of(units * 1L + 12L, units * 7L + 34L, units * 7L + 27L, units * 9L + 15L)), new ArrayList<>(List.of(units * 1L + 34L, units * 4L + 9L, units * 4L + 29L, units * 9L + 4L, units * 9L + 28L)));
        score += dominantCharterCrewSwapLineRes;
        double tripFuelKgCharterCrewSwapSectorRes = VTSCharterCrewSwapCalc.tripFuelKgCharterCrewSwapSector((double) units * 3.04 + 8.1, (double) units * 2.51 + 22.9, (double) units * 2.23 + 9.2, (double) units * 0.94 + 19.2);
        score += (long) tripFuelKgCharterCrewSwapSectorRes;
        String negotiateCharterCrewSwapGateRes = VTSCharterCrewSwapAdapter.negotiateCharterCrewSwapGate(2521L, "BELT");
        notes = notes + ("|" + negotiateCharterCrewSwapGateRes);
        String checkCharterCrewSwapPalletNotesRes = VTSCharterCrewSwapValidator.checkCharterCrewSwapPalletNotes(1512L, 756L);
        notes = notes + ("/" + checkCharterCrewSwapPalletNotesRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterCrewSwapApronRes = VTSCharterCrewSwapMapper.labelCharterCrewSwapApron(units * 4L + 38L, units * 1L + 21L);
        notes = notes + ("|" + labelCharterCrewSwapApronRes);
        long sampledSumCharterCrewSwapTaxiRes = VTSCharterCrewSwapJob.sampledSumCharterCrewSwapTaxi(new ArrayList<>(List.of(units * 4L + 4L, units * 1L + 16L, units * 9L + 40L)));
        score += sampledSumCharterCrewSwapTaxiRes;
        long rankCharterCrewSwapRes = VTSCharterCrewSwap.rankCharterCrewSwap(832L, 2809L, 1752L, true);
        score += rankCharterCrewSwapRes;
        boolean reactCharterCrewSwapCabinAcceptsRes = VTSCharterCrewSwapHandler.reactCharterCrewSwapCabinAccepts("unknown", units * 1L + 26L, units * 7L + 9L);
        if (reactCharterCrewSwapCabinAcceptsRes) score += 8L;
        long apportionCharterCrewSwapRes = VTSCharterCrewSwap.apportionCharterCrewSwap(2371L, 2661L, 2961L);
        score += apportionCharterCrewSwapRes;
        boolean isDueCharterCrewSwapConnectRes = VTSCharterCrewSwapSchedule.isDueCharterCrewSwapConnect(units * 4L + 6L, units * 4L + 18L, units * 6L + 2L);
        if (isDueCharterCrewSwapConnectRes) score += 4L;
        long bestOfferCharterCrewSwapRes = VTSCharterCrewSwap.bestOfferCharterCrewSwap(2468L, 2559L, true);
        score += bestOfferCharterCrewSwapRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterCrewSwapGalleyLadderRes = VTSCharterCrewSwapPolicy.routeCharterCrewSwapGalleyLadder(units * 9L + 35L, units * 3L + 39L);
        notes = notes + ("/" + routeCharterCrewSwapGalleyLadderRes);
        String negotiateCharterCrewSwapSectorRes = VTSCharterCrewSwapAdapter.negotiateCharterCrewSwapSector(2648L, "OFFERED");
        notes = notes + ("/" + negotiateCharterCrewSwapSectorRes);
        String respondCharterCrewSwapDispatchRes = VTSCharterCrewSwapHandler.respondCharterCrewSwapDispatch("coupon", 1585L);
        notes = notes + ("/" + respondCharterCrewSwapDispatchRes);
        String settledStateCharterCrewSwapRes = VTSCharterCrewSwap.settledStateCharterCrewSwap(new ArrayList<>(List.of(units * 8L + 20L, units * 7L + 29L, units * 3L + 30L)));
        notes = notes + (";" + settledStateCharterCrewSwapRes);
        boolean isDueCharterCrewSwapDispatchRes = VTSCharterCrewSwapSchedule.isDueCharterCrewSwapDispatch(2242L, 2468L, 1027L);
        if (isDueCharterCrewSwapDispatchRes) score += 7L;
        long quoteCharterCrewSwapCargoRateRes = VTSCharterCrewSwap.quoteCharterCrewSwapCargoRate(1276L);
        score += quoteCharterCrewSwapCargoRateRes;
        long envelopeSumCharterCrewSwapBagRes = VTSCharterCrewSwapAdapter.envelopeSumCharterCrewSwapBag(new ArrayList<>(List.of(units * 9L + 6L, units * 7L + 36L, units * 7L + 23L, units * 9L + 11L, units * 5L + 32L)));
        score += envelopeSumCharterCrewSwapBagRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterCrewSwapDispatchRes = VTSCharterCrewSwapCalc.yieldPerMileCharterCrewSwapDispatch((double) units * 3.97 + 9.2, (double) units * 1.47 + 9.6);
        score += (long) yieldPerMileCharterCrewSwapDispatchRes;
        List<Long> chunkByLoadCharterCrewSwapUpgradeManifestRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapUpgradeManifest(new ArrayList<>(List.of(42L, 72L, 83L, 7L)), 1199L);
        score += chunkByLoadCharterCrewSwapUpgradeManifestRes.size();
        long roundedPriceCharterCrewSwapRes = VTSCharterCrewSwap.roundedPriceCharterCrewSwap(units * 9L + 2L, units * 1L + 9L, (units % 2L) == 0L);
        score += roundedPriceCharterCrewSwapRes;
        String routeCharterCrewSwapPaxLadderRes = VTSCharterCrewSwapPolicy.routeCharterCrewSwapPaxLadder(25L, 1892L);
        notes = notes + ("/" + routeCharterCrewSwapPaxLadderRes);
        List<Long> tallyBandsCharterCrewSwapFareSectorRes = VTSCharterCrewSwapJob.tallyBandsCharterCrewSwapFareSector(new ArrayList<>(List.of(units * 2L + 30L, units * 5L + 33L, units * 3L + 1L, units * 8L + 6L, units * 7L + 17L)));
        score += tallyBandsCharterCrewSwapFareSectorRes.size();
        String receiveCharterCrewSwapFuelFareRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapFuelFare("accept", 2286L);
        notes = notes + (";" + receiveCharterCrewSwapFuelFareRes);
        long pointsLoadingCharterCrewSwapRes = VTSCharterCrewSwap.pointsLoadingCharterCrewSwap(749L, 698L);
        score += pointsLoadingCharterCrewSwapRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterCrewSwapFuelAmountRes = VTSCharterCrewSwapHandler.absorbCharterCrewSwapFuelAmount("unknown", 1080L, 486L);
        score += absorbCharterCrewSwapFuelAmountRes;
        String wrapCharterCrewSwapSlotRes = VTSCharterCrewSwapAdapter.wrapCharterCrewSwapSlot("FUEL", 1746L);
        notes = notes + (";" + wrapCharterCrewSwapSlotRes);
        String windowForCharterCrewSwapRes = VTSCharterCrewSwap.windowForCharterCrewSwap(1015L, 0L);
        notes = notes + (";" + windowForCharterCrewSwapRes);
        long batchCountCharterCrewSwapGateRes = VTSCharterCrewSwapJob.batchCountCharterCrewSwapGate(new ArrayList<>(List.of(20L, 60L, 64L, 75L)), 1818L);
        score += batchCountCharterCrewSwapGateRes;
        String viewCharterCrewSwapFareRes = VTSCharterCrewSwapMapper.viewCharterCrewSwapFare(units * 6L + 13L, units * 1L + 28L);
        notes = notes + (";" + viewCharterCrewSwapFareRes);
        long collapseRepeatsCharterCrewSwapKioskRes = VTSCharterCrewSwapJob.collapseRepeatsCharterCrewSwapKiosk(new ArrayList<>(List.of(units * 2L + 31L, units * 4L + 28L, units * 3L + 32L, units * 6L + 18L, units * 2L + 27L)));
        score += collapseRepeatsCharterCrewSwapKioskRes;
        String gradeCharterCrewSwapDeiceScoreRes = VTSCharterCrewSwapPolicy.gradeCharterCrewSwapDeiceScore(132L, 873L, 677L);
        notes = notes + ("/" + gradeCharterCrewSwapDeiceScoreRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterCrewSwapRerouteRes = VTSCharterCrewSwapJob.sampledSumCharterCrewSwapReroute(new ArrayList<>(List.of(units * 7L + 4L, units * 7L + 13L, units * 5L + 30L)));
        score += sampledSumCharterCrewSwapRerouteRes;
        double turnBufferMinCharterCrewSwapRerouteRes = VTSCharterCrewSwapCalc.turnBufferMinCharterCrewSwapReroute((double) units * 0.78 + 25.8, (double) units * 1.66 + 19.2, (double) units * 1.16 + 19.1, (double) units * 1.43 + 7.6);
        score += (long) turnBufferMinCharterCrewSwapRerouteRes;
        long approvalForCharterCrewSwapRes = VTSCharterCrewSwap.approvalForCharterCrewSwap(75L, 171L);
        score += approvalForCharterCrewSwapRes;
        String checkpointCharterCrewSwapPalletRes = VTSCharterCrewSwapAuditHook.checkpointCharterCrewSwapPallet("agent", 20L);
        notes = notes + ("/" + checkpointCharterCrewSwapPalletRes);
        long handleCharterCrewSwapHangarWeightRes = VTSCharterCrewSwapHandler.handleCharterCrewSwapHangarWeight("accept", units * 7L + 9L, units * 1L + 23L);
        score += handleCharterCrewSwapHangarWeightRes;
        double reserveFuelKgCharterCrewSwapHoldRes = VTSCharterCrewSwapCalc.reserveFuelKgCharterCrewSwapHold((double) units * 2.48 + 17.8, (double) units * 1.02 + 2.3, (double) units * 3.04 + 25.3);
        score += (long) reserveFuelKgCharterCrewSwapHoldRes;
        long staggerCharterCrewSwapRes = VTSCharterCrewSwap.staggerCharterCrewSwap(426L, 2484L, 2561L);
        score += staggerCharterCrewSwapRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterCrewSwapBlockRadarRes = VTSCharterCrewSwapMapper.exportCharterCrewSwapBlockRadar(units * 2L + 17L, units * 5L + 26L);
        notes = notes + (";" + exportCharterCrewSwapBlockRadarRes);
        long receiveCharterCrewSwapGateWeightRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapGateWeight("uplift", 2098L, 386L);
        score += receiveCharterCrewSwapGateWeightRes;
        boolean vetCharterCrewSwapUpgradeRes = VTSCharterCrewSwapValidator.vetCharterCrewSwapUpgrade(470L, 1372L);
        if (vetCharterCrewSwapUpgradeRes) score += 7L;
        String negotiateCharterCrewSwapTurnRes = VTSCharterCrewSwapAdapter.negotiateCharterCrewSwapTurn(2978L, "MILEAGE");
        notes = notes + (";" + negotiateCharterCrewSwapTurnRes);
        long envelopeSumCharterCrewSwapLoadRes = VTSCharterCrewSwapAdapter.envelopeSumCharterCrewSwapLoad(new ArrayList<>(List.of(8L, 13L, 84L, 13L, 87L)));
        score += envelopeSumCharterCrewSwapLoadRes;
        String receiveCharterCrewSwapFuelRes = VTSCharterCrewSwapHandler.receiveCharterCrewSwapFuel("approve", 107L);
        notes = notes + ("," + receiveCharterCrewSwapFuelRes);
        List<Long> chunkByLoadCharterCrewSwapDispatchRes = VTSCharterCrewSwapJob.chunkByLoadCharterCrewSwapDispatch(new ArrayList<>(List.of(88L, 57L, 86L)), 25L);
        score += chunkByLoadCharterCrewSwapDispatchRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCharterCrewSwapLinesRes = VTSCharterCrewSwap.apportionCharterCrewSwapLines(2201L, new ArrayList<>(List.of(48L, 19L, 73L)));
        score += apportionCharterCrewSwapLinesRes.size();
        String validateCharterCrewSwapBoardingVerdictRes = VTSCharterCrewSwapValidator.validateCharterCrewSwapBoardingVerdict(units * 8L + 24L, units * 4L + 3L);
        notes = notes + ("," + validateCharterCrewSwapBoardingVerdictRes);
        List<Long> tallyBandsCharterCrewSwapSlottingRes = VTSCharterCrewSwapJob.tallyBandsCharterCrewSwapSlotting(new ArrayList<>(List.of(units * 9L + 20L, units * 9L + 29L, units * 8L + 25L)));
        score += tallyBandsCharterCrewSwapSlottingRes.size();
        List<Long> tallyBandsCharterCrewSwapFareRes = VTSCharterCrewSwapJob.tallyBandsCharterCrewSwapFare(new ArrayList<>(List.of(units * 8L + 17L, units * 7L + 1L, units * 1L + 37L, units * 3L + 2L, units * 2L + 10L)));
        score += tallyBandsCharterCrewSwapFareRes.size();
        long missedRunsCharterCrewSwapWeatherRes = VTSCharterCrewSwapSchedule.missedRunsCharterCrewSwapWeather(2171L, 88L);
        score += missedRunsCharterCrewSwapWeatherRes;
        long nextOpenDayCharterCrewSwapBeltRes = VTSCharterCrewSwapSchedule.nextOpenDayCharterCrewSwapBelt(units * 1L + 5L, new ArrayList<>(List.of(units * 3L + 6L, units * 4L + 37L, units * 2L + 2L, units * 2L + 28L, units * 4L + 1L)));
        score += nextOpenDayCharterCrewSwapBeltRes;
        String rateCharterCrewSwapSectorScoreRes = VTSCharterCrewSwapPolicy.rateCharterCrewSwapSectorScore(2253L, 2487L, 302L);
        notes = notes + ("|" + rateCharterCrewSwapSectorScoreRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCharterCrewSwapMeanRes = VTSCharterCrewSwap.windowCharterCrewSwapMean(new ArrayList<>(List.of(9L, 68L, 14L, 74L, 63L)), 1574L);
        score += windowCharterCrewSwapMeanRes;
        long smoothCharterCrewSwapDemandRes = VTSCharterCrewSwap.smoothCharterCrewSwapDemand(new ArrayList<>(List.of(3L, 47L, 88L)));
        score += smoothCharterCrewSwapDemandRes;
        String wrapCharterCrewSwapDispatchRes = VTSCharterCrewSwapAdapter.wrapCharterCrewSwapDispatch("REROUTE", units * 1L + 19L);
        notes = notes + ("," + wrapCharterCrewSwapDispatchRes);
        String stateOfServiceCharterCrewSwapRes = VTSCharterCrewSwap.stateOfServiceCharterCrewSwap(units * 1L + 32L, units * 1L + 29L);
        notes = notes + (";" + stateOfServiceCharterCrewSwapRes);
        String auditCharterCrewSwapBoardingRes = VTSCharterCrewSwapAuditHook.auditCharterCrewSwapBoarding("desk", "ops", 1893L, 2351L);
        notes = notes + (";" + auditCharterCrewSwapBoardingRes);
        long prorateCharterCrewSwapDaysRes = VTSCharterCrewSwap.prorateCharterCrewSwapDays(units * 2L + 30L, units * 6L + 39L, units * 7L + 10L);
        score += prorateCharterCrewSwapDaysRes;
        double tripFuelKgCharterCrewSwapGalleyRes = VTSCharterCrewSwapCalc.tripFuelKgCharterCrewSwapGalley((double) units * 3.84 + 14.8, (double) units * 1.92 + 13.1, (double) units * 2.58 + 12.1, (double) units * 2.68 + 2.9);
        score += (long) tripFuelKgCharterCrewSwapGalleyRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterCrewSwap review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterCrewSwapCouponRes = VTSCharterCrewSwapAuditHook.stampCharterCrewSwapCoupon(caseId + "-a", caseId + "-d", units * 9L + 24L, units * 7L + 23L);
        notes = notes + ("," + stampCharterCrewSwapCouponRes);
        double delayCompensationCharterCrewSwapTurnRes = VTSCharterCrewSwapCalc.delayCompensationCharterCrewSwapTurn((double) units * 3.41 + 5.3, (double) units * 3.77 + 29.4, (double) units * 1.36 + 4.7, (double) units * 0.68 + 16.4, (double) units * 1.56 + 27.6);
        score += (long) delayCompensationCharterCrewSwapTurnRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterCrewSwap(String caseId, long units) {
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
