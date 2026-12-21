package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterPartnerCredit: runs every rule and layer of the entity in steps. */
public final class VTSCharterPartnerCreditReview {
    private VTSCharterPartnerCreditReview() {}

    // CharterPartnerCredit review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long steadyBandCharterPartnerCreditRes = VTSCharterPartnerCredit.steadyBandCharterPartnerCredit(2487L, 431L);
        score += steadyBandCharterPartnerCreditRes;
        long ladderCharterPartnerCreditChargeRes = VTSCharterPartnerCredit.ladderCharterPartnerCreditCharge(units * 7L + 22L, units * 2L + 14L);
        score += ladderCharterPartnerCreditChargeRes;
        String calendarCharterPartnerCreditRes = VTSCharterPartnerCredit.calendarCharterPartnerCredit(83L, 1L);
        notes = notes + (";" + calendarCharterPartnerCreditRes);
        double bagExcessFeeCharterPartnerCreditBlockRes = VTSCharterPartnerCreditCalc.bagExcessFeeCharterPartnerCreditBlock((double) units * 2.42 + 13.6, (double) units * 1.26 + 1.3, (double) units * 3.3 + 11.1, (double) units * 2.66 + 16.5);
        score += (long) bagExcessFeeCharterPartnerCreditBlockRes;
        String labelCharterPartnerCreditSlottingRes = VTSCharterPartnerCreditMapper.labelCharterPartnerCreditSlotting((double) units * 3.39 + 23.8, units * 9L + 31L);
        notes = notes + ("," + labelCharterPartnerCreditSlottingRes);
        List<Long> tallyBandsCharterPartnerCreditGalleyRes = VTSCharterPartnerCreditJob.tallyBandsCharterPartnerCreditGalley(new ArrayList<>(List.of(units * 5L + 17L, units * 8L + 17L, units * 2L + 11L, units * 9L + 26L)));
        score += tallyBandsCharterPartnerCreditGalleyRes.size();
        boolean receiveCharterPartnerCreditTaxiAcceptsRes = VTSCharterPartnerCreditHandler.receiveCharterPartnerCreditTaxiAccepts("validate", 1966L, 1902L);
        if (receiveCharterPartnerCreditTaxiAcceptsRes) score += 6L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterPartnerCreditKioskTreeRes = VTSCharterPartnerCreditPolicy.routeCharterPartnerCreditKioskTree(1806L, 2705L, 1478L);
        notes = notes + ("/" + routeCharterPartnerCreditKioskTreeRes);
        long runningBalanceCharterPartnerCreditCargoRes = VTSCharterPartnerCreditJob.runningBalanceCharterPartnerCreditCargo(new ArrayList<>(List.of(units * 3L + 9L, units * 5L + 20L, units * 3L + 6L)), units * 8L + 32L);
        score += runningBalanceCharterPartnerCreditCargoRes;
        String settledStateCharterPartnerCreditRes = VTSCharterPartnerCredit.settledStateCharterPartnerCredit(new ArrayList<>(List.of(units * 9L + 33L, units * 1L + 36L, units * 2L + 32L, units * 4L + 24L)));
        notes = notes + ("," + settledStateCharterPartnerCreditRes);
        long inspectCharterPartnerCreditDispatchMaskRes = VTSCharterPartnerCreditValidator.inspectCharterPartnerCreditDispatchMask(22L, 88.0);
        score += inspectCharterPartnerCreditDispatchMaskRes;
        long delayCharterPartnerCreditRetryRes = VTSCharterPartnerCredit.delayCharterPartnerCreditRetry(1099L, 2589L, 1432L);
        score += delayCharterPartnerCreditRetryRes;
        String stampCharterPartnerCreditUpgradeRes = VTSCharterPartnerCreditAuditHook.stampCharterPartnerCreditUpgrade("desk", "desk", 2271L, 1235L);
        notes = notes + (";" + stampCharterPartnerCreditUpgradeRes);
        String encodeCharterPartnerCreditBeltRes = VTSCharterPartnerCreditAdapter.encodeCharterPartnerCreditBelt(units * 6L + 26L);
        notes = notes + ("|" + encodeCharterPartnerCreditBeltRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterPartnerCreditTailRes = VTSCharterPartnerCreditCalc.reserveFuelKgCharterPartnerCreditTail((double) units * 1.23 + 19.2, (double) units * 1.41 + 4.0, (double) units * 1.41 + 20.7);
        score += (long) reserveFuelKgCharterPartnerCreditTailRes;
        long reactCharterPartnerCreditDispatchAmountRes = VTSCharterPartnerCreditHandler.reactCharterPartnerCreditDispatchAmount("validate", units * 9L + 37L, units * 7L + 39L);
        score += reactCharterPartnerCreditDispatchAmountRes;
        long approvalForCharterPartnerCreditRes = VTSCharterPartnerCredit.approvalForCharterPartnerCredit(units * 8L + 36L, units * 1L + 2L);
        score += approvalForCharterPartnerCreditRes;
        long pointsLoadingCharterPartnerCreditRes = VTSCharterPartnerCredit.pointsLoadingCharterPartnerCredit(units * 7L + 15L, units * 3L + 5L);
        score += pointsLoadingCharterPartnerCreditRes;
        String exportCharterPartnerCreditHoldRes = VTSCharterPartnerCreditMapper.exportCharterPartnerCreditHold(units * 4L + 4L, (double) units * 2.33 + 28.0, "");
        notes = notes + ("," + exportCharterPartnerCreditHoldRes);
        String auditCharterPartnerCreditRes = VTSCharterPartnerCredit.auditCharterPartnerCredit("ops", "batch", 1871L, 2498L);
        notes = notes + ("," + auditCharterPartnerCreditRes);
        String viewCharterPartnerCreditHangarRes = VTSCharterPartnerCreditMapper.viewCharterPartnerCreditHangar(units * 6L + 28L, (double) units * 1.55 + 20.6);
        notes = notes + ("/" + viewCharterPartnerCreditHangarRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterPartnerCreditTailRes = VTSCharterPartnerCreditJob.chunkByLoadCharterPartnerCreditTail(new ArrayList<>(List.of(50L, 11L, 14L, 28L)), 2280L);
        score += chunkByLoadCharterPartnerCreditTailRes.size();
        double yieldPerMileCharterPartnerCreditLoungeRes = VTSCharterPartnerCreditCalc.yieldPerMileCharterPartnerCreditLounge((double) units * 3.97 + 19.0, (double) units * 1.22 + 16.3);
        score += (long) yieldPerMileCharterPartnerCreditLoungeRes;
        String severityCharterPartnerCreditStandRes = VTSCharterPartnerCreditAuditHook.severityCharterPartnerCreditStand("ops", 2878L, 1309L);
        notes = notes + (";" + severityCharterPartnerCreditStandRes);
        double loadFactorPctCharterPartnerCreditTurnRes = VTSCharterPartnerCreditCalc.loadFactorPctCharterPartnerCreditTurn((double) units * 0.74 + 14.2, (double) units * 1.73 + 12.5);
        score += (long) loadFactorPctCharterPartnerCreditTurnRes;
        String checkpointCharterPartnerCreditCrewRes = VTSCharterPartnerCreditAuditHook.checkpointCharterPartnerCreditCrew("desk", 1585L);
        notes = notes + ("/" + checkpointCharterPartnerCreditCrewRes);
        String classifyCharterPartnerCreditHoldLadderRes = VTSCharterPartnerCreditPolicy.classifyCharterPartnerCreditHoldLadder(units * 1L + 5L, units * 1L + 2L);
        notes = notes + ("," + classifyCharterPartnerCreditHoldLadderRes);
        String rateCharterPartnerCreditPaxScoreRes = VTSCharterPartnerCreditPolicy.rateCharterPartnerCreditPaxScore(units * 5L + 8L, units * 4L + 14L, units * 9L + 13L);
        notes = notes + ("/" + rateCharterPartnerCreditPaxScoreRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterPartnerCreditLoadNotesRes = VTSCharterPartnerCreditValidator.screenCharterPartnerCreditLoadNotes(units * 3L + 5L, units * 6L + 9L);
        notes = notes + ("/" + screenCharterPartnerCreditLoadNotesRes);
        String viewCharterPartnerCreditLoungeRes = VTSCharterPartnerCreditMapper.viewCharterPartnerCreditLounge((double) units * 3.69 + 29.6, units * 7L + 24L);
        notes = notes + ("|" + viewCharterPartnerCreditLoungeRes);
        String absorbCharterPartnerCreditCrewRes = VTSCharterPartnerCreditHandler.absorbCharterPartnerCreditCrew("unknown", units * 8L + 22L);
        notes = notes + (";" + absorbCharterPartnerCreditCrewRes);
        String gradeCharterPartnerCreditPaxLadderRes = VTSCharterPartnerCreditPolicy.gradeCharterPartnerCreditPaxLadder(units * 6L + 33L, units * 9L + 38L);
        notes = notes + (";" + gradeCharterPartnerCreditPaxLadderRes);
        String hysteresisCharterPartnerCreditRes = VTSCharterPartnerCredit.hysteresisCharterPartnerCredit(units * 5L + 28L, caseId + "-d");
        notes = notes + (";" + hysteresisCharterPartnerCreditRes);
        String auditCharterPartnerCreditPaxRes = VTSCharterPartnerCreditAuditHook.auditCharterPartnerCreditPax(caseId + "-d", caseId + "-a", units * 3L + 10L, units * 4L + 25L);
        notes = notes + ("," + auditCharterPartnerCreditPaxRes);
        double crewDutyHoursCharterPartnerCreditSlotRes = VTSCharterPartnerCreditCalc.crewDutyHoursCharterPartnerCreditSlot((double) units * 1.81 + 14.7, (double) units * 3.53 + 22.8, (double) units * 0.93 + 22.5);
        score += (long) crewDutyHoursCharterPartnerCreditSlotRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterPartnerCreditManifestRes = VTSCharterPartnerCreditAdapter.encodeCharterPartnerCreditManifest(units * 8L + 8L);
        notes = notes + ("|" + encodeCharterPartnerCreditManifestRes);
        long nextRunCharterPartnerCreditPalletRes = VTSCharterPartnerCreditSchedule.nextRunCharterPartnerCreditPallet(36L);
        score += nextRunCharterPartnerCreditPalletRes;
        double ancillaryShareCharterPartnerCreditSectorRes = VTSCharterPartnerCreditCalc.ancillaryShareCharterPartnerCreditSector((double) units * 1.99 + 15.4, (double) units * 3.66 + 13.9);
        score += (long) ancillaryShareCharterPartnerCreditSectorRes;
        List<Long> rationCharterPartnerCreditRes = VTSCharterPartnerCredit.rationCharterPartnerCredit(new ArrayList<>(List.of(20L, 57L, 50L, 58L, 85L)), 2189L);
        score += rationCharterPartnerCreditRes.size();
        long excessCharterPartnerCreditCabinRes = VTSCharterPartnerCreditJob.excessCharterPartnerCreditCabin(new ArrayList<>(List.of(41L, 81L, 75L, 66L, 43L)), 1652L);
        score += excessCharterPartnerCreditCabinRes;
        boolean handleCharterPartnerCreditSlotAcceptsRes = VTSCharterPartnerCreditHandler.handleCharterPartnerCreditSlotAccepts("coupon", 818L, 104L);
        if (handleCharterPartnerCreditSlotAcceptsRes) score += 3L;
        String wrapCharterPartnerCreditTowRes = VTSCharterPartnerCreditAdapter.wrapCharterPartnerCreditTow("TOW", units * 1L + 34L);
        notes = notes + ("/" + wrapCharterPartnerCreditTowRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long reconcileCharterPartnerCreditRes = VTSCharterPartnerCredit.reconcileCharterPartnerCredit(new ArrayList<>(List.of(4L, 88L, 77L, 48L, 74L)), new ArrayList<>(List.of(86L, 22L, 35L)), 1233L);
        score += reconcileCharterPartnerCreditRes;
        String decideCharterPartnerCreditFuelTreeRes = VTSCharterPartnerCreditPolicy.decideCharterPartnerCreditFuelTree(units * 3L + 27L, units * 4L + 6L, units * 6L + 36L);
        notes = notes + (";" + decideCharterPartnerCreditFuelTreeRes);
        long sampledSumCharterPartnerCreditRampRes = VTSCharterPartnerCreditJob.sampledSumCharterPartnerCreditRamp(new ArrayList<>(List.of(units * 1L + 4L, units * 9L + 18L, units * 3L + 37L)));
        score += sampledSumCharterPartnerCreditRampRes;
        List<Long> tallyBandsCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditJob.tallyBandsCharterPartnerCreditDispatch(new ArrayList<>(List.of(units * 2L + 22L, units * 5L + 32L, units * 9L + 7L, units * 8L + 30L, units * 7L + 13L)));
        score += tallyBandsCharterPartnerCreditDispatchRes.size();
        String stampCharterPartnerCreditDeiceRes = VTSCharterPartnerCreditAuditHook.stampCharterPartnerCreditDeice("ops", "batch", 2457L, 1996L);
        notes = notes + ("/" + stampCharterPartnerCreditDeiceRes);
        boolean isDueCharterPartnerCreditMealRes = VTSCharterPartnerCreditSchedule.isDueCharterPartnerCreditMeal(2392L, 2607L, 2840L);
        if (isDueCharterPartnerCreditMealRes) score += 5L;
        long dominantCharterPartnerCreditLineRes = VTSCharterPartnerCredit.dominantCharterPartnerCreditLine(new ArrayList<>(List.of(units * 7L + 31L, units * 5L + 4L, units * 2L + 5L)), new ArrayList<>(List.of(units * 9L + 29L, units * 1L + 37L, units * 6L + 35L)));
        score += dominantCharterPartnerCreditLineRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterPartnerCreditUpgradeRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditUpgrade(new ArrayList<>(List.of(units * 1L + 34L, units * 9L + 18L, units * 2L + 22L)));
        score += envelopeSumCharterPartnerCreditUpgradeRes;
        long unmatchedCharterPartnerCreditRes = VTSCharterPartnerCredit.unmatchedCharterPartnerCredit(new ArrayList<>(List.of(units * 7L + 30L, units * 3L + 27L, units * 6L + 35L, units * 2L + 38L, units * 3L + 24L)), new ArrayList<>(List.of(units * 2L + 24L, units * 3L + 17L, units * 1L + 23L, units * 5L + 35L, units * 5L + 17L)), units * 6L + 16L);
        score += unmatchedCharterPartnerCreditRes;
        boolean isDueCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditSchedule.isDueCharterPartnerCreditDispatch(units * 8L + 31L, units * 2L + 23L, units * 2L + 10L);
        if (isDueCharterPartnerCreditDispatchRes) score += 5L;
        long envelopeSumCharterPartnerCreditApronRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditApron(new ArrayList<>(List.of(units * 1L + 11L, units * 7L + 6L, units * 3L + 23L, units * 9L + 20L, units * 1L + 31L)));
        score += envelopeSumCharterPartnerCreditApronRes;
        List<Long> tallyBandsCharterPartnerCreditRampRes = VTSCharterPartnerCreditJob.tallyBandsCharterPartnerCreditRamp(new ArrayList<>(List.of(units * 3L + 10L, units * 2L + 37L, units * 4L + 27L, units * 7L + 27L, units * 6L + 20L)));
        score += tallyBandsCharterPartnerCreditRampRes.size();
        long decayedCharterPartnerCreditBalanceRes = VTSCharterPartnerCredit.decayedCharterPartnerCreditBalance(564L, 1988L);
        score += decayedCharterPartnerCreditBalanceRes;
        long excessCharterPartnerCreditGateRes = VTSCharterPartnerCreditJob.excessCharterPartnerCreditGate(new ArrayList<>(List.of(units * 4L + 15L, units * 9L + 22L, units * 3L + 28L, units * 8L + 29L)), units * 9L + 20L);
        score += excessCharterPartnerCreditGateRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterPartnerCreditTailVerdictRes = VTSCharterPartnerCreditValidator.screenCharterPartnerCreditTailVerdict(units * 5L + 16L, (double) units * 0.85 + 17.0);
        notes = notes + (";" + screenCharterPartnerCreditTailVerdictRes);
        long vetCharterPartnerCreditFuelErrorsRes = VTSCharterPartnerCreditValidator.vetCharterPartnerCreditFuelErrors(1887L, 45L);
        score += vetCharterPartnerCreditFuelErrorsRes;
        long averageCharterPartnerCreditWeightedRes = VTSCharterPartnerCredit.averageCharterPartnerCreditWeighted(new ArrayList<>(List.of(1L, 45L, 49L, 86L, 61L)), new ArrayList<>(List.of(61L, 28L, 57L, 46L)));
        score += averageCharterPartnerCreditWeightedRes;
        long receiveCharterPartnerCreditMealWeightRes = VTSCharterPartnerCreditHandler.receiveCharterPartnerCreditMealWeight("pay", 437L, 2451L);
        score += receiveCharterPartnerCreditMealWeightRes;
        long sampledSumCharterPartnerCreditPaxRes = VTSCharterPartnerCreditJob.sampledSumCharterPartnerCreditPax(new ArrayList<>(List.of(25L, 8L, 86L)));
        score += sampledSumCharterPartnerCreditPaxRes;
        String routeCharterPartnerCreditPushbackRes = VTSCharterPartnerCreditPolicy.routeCharterPartnerCreditPushback(2517L, 1786L, 1427L);
        notes = notes + ("," + routeCharterPartnerCreditPushbackRes);
        long accrueLateCharterPartnerCreditRes = VTSCharterPartnerCredit.accrueLateCharterPartnerCredit(1848L, 1669L);
        score += accrueLateCharterPartnerCreditRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterPartnerCreditCouponRes = VTSCharterPartnerCreditMapper.labelCharterPartnerCreditCoupon((double) units * 2.35 + 2.1, units * 7L + 15L);
        notes = notes + ("," + labelCharterPartnerCreditCouponRes);
        long vetCharterPartnerCreditApronErrorsRes = VTSCharterPartnerCreditValidator.vetCharterPartnerCreditApronErrors(499L, 111.7);
        score += vetCharterPartnerCreditApronErrorsRes;
        String negotiateCharterPartnerCreditHangarRes = VTSCharterPartnerCreditAdapter.negotiateCharterPartnerCreditHangar(508L, "MILEAGE");
        notes = notes + (";" + negotiateCharterPartnerCreditHangarRes);
        String snapshotCharterPartnerCreditCargoRes = VTSCharterPartnerCreditMapper.snapshotCharterPartnerCreditCargo("", units * 1L + 35L);
        notes = notes + (";" + snapshotCharterPartnerCreditCargoRes);
        String absorbCharterPartnerCreditGalleyStrictRes = VTSCharterPartnerCreditHandler.absorbCharterPartnerCreditGalleyStrict("pay", 1184L, 43L);
        notes = notes + (";" + absorbCharterPartnerCreditGalleyStrictRes);
        String decideCharterPartnerCreditApronTreeRes = VTSCharterPartnerCreditPolicy.decideCharterPartnerCreditApronTree(units * 7L + 2L, units * 6L + 30L, units * 3L + 31L);
        notes = notes + ("|" + decideCharterPartnerCreditApronTreeRes);
        long spreadOfCharterPartnerCreditDispatchManifestRes = VTSCharterPartnerCreditJob.spreadOfCharterPartnerCreditDispatchManifest(new ArrayList<>(List.of(units * 4L + 31L, units * 3L + 17L, units * 5L + 15L, units * 4L + 38L)));
        score += spreadOfCharterPartnerCreditDispatchManifestRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterPartnerCreditPaxLadderRes = VTSCharterPartnerCreditPolicy.classifyCharterPartnerCreditPaxLadder(units * 5L + 38L, units * 5L + 4L);
        notes = notes + ("," + classifyCharterPartnerCreditPaxLadderRes);
        long escalateCharterPartnerCreditRes = VTSCharterPartnerCredit.escalateCharterPartnerCredit(2580L, 1103L);
        score += escalateCharterPartnerCreditRes;
        boolean isDueCharterPartnerCreditGalleyRes = VTSCharterPartnerCreditSchedule.isDueCharterPartnerCreditGalley(units * 2L + 16L, units * 7L + 15L, units * 3L + 16L);
        if (isDueCharterPartnerCreditGalleyRes) score += 1L;
        String judgeCharterPartnerCreditPalletTreeRes = VTSCharterPartnerCreditPolicy.judgeCharterPartnerCreditPalletTree(913L, 2025L, 1320L);
        notes = notes + ("," + judgeCharterPartnerCreditPalletTreeRes);
        double turnBufferMinCharterPartnerCreditHangarRes = VTSCharterPartnerCreditCalc.turnBufferMinCharterPartnerCreditHangar((double) units * 1.89 + 6.6, (double) units * 1.69 + 4.7, (double) units * 0.93 + 20.6, (double) units * 3.71 + 15.7);
        score += (long) turnBufferMinCharterPartnerCreditHangarRes;
        long envelopeSumCharterPartnerCreditTailRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditTail(new ArrayList<>(List.of(units * 9L + 20L, units * 7L + 39L, units * 5L + 26L)));
        score += envelopeSumCharterPartnerCreditTailRes;
        String trailCharterPartnerCreditRampRes = VTSCharterPartnerCreditAuditHook.trailCharterPartnerCreditRamp(caseId + "-c", caseId + "-b", units * 8L + 12L, units * 6L + 36L);
        notes = notes + ("," + trailCharterPartnerCreditRampRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterPartnerCreditCouponRes = VTSCharterPartnerCreditSchedule.missedRunsCharterPartnerCreditCoupon(2188L, 1653L);
        score += missedRunsCharterPartnerCreditCouponRes;
        double delayCompensationCharterPartnerCreditWeatherRes = VTSCharterPartnerCreditCalc.delayCompensationCharterPartnerCreditWeather((double) units * 3.75 + 22.2, (double) units * 3.04 + 9.6, (double) units * 0.72 + 15.4, (double) units * 1.85 + 9.5, (double) units * 2.56 + 14.6);
        score += (long) delayCompensationCharterPartnerCreditWeatherRes;
        String trailCharterPartnerCreditRes = VTSCharterPartnerCredit.trailCharterPartnerCredit("batch", "desk", 557L, 1451L);
        notes = notes + (";" + trailCharterPartnerCreditRes);
        String windowForCharterPartnerCreditRes = VTSCharterPartnerCredit.windowForCharterPartnerCredit(units * 2L + 3L, units * 5L + 22L);
        notes = notes + ("," + windowForCharterPartnerCreditRes);
        long fairShareCharterPartnerCreditRes = VTSCharterPartnerCredit.fairShareCharterPartnerCredit(281L, 1325L);
        score += fairShareCharterPartnerCreditRes;
        String labelCharterPartnerCreditFuelRes = VTSCharterPartnerCreditMapper.labelCharterPartnerCreditFuel((double) units * 1.49 + 17.3, "B2", units * 1L + 30L);
        notes = notes + (";" + labelCharterPartnerCreditFuelRes);
        String classifyCharterPartnerCreditRerouteLadderRes = VTSCharterPartnerCreditPolicy.classifyCharterPartnerCreditRerouteLadder(units * 5L + 27L, units * 4L + 3L);
        notes = notes + ("|" + classifyCharterPartnerCreditRerouteLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterPartnerCreditSectorRes = VTSCharterPartnerCreditMapper.summaryCharterPartnerCreditSector("A1", units * 1L + 24L, (double) units * 1.87 + 13.3);
        notes = notes + ("|" + summaryCharterPartnerCreditSectorRes);
        String trailCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditAuditHook.trailCharterPartnerCreditDispatch("agent", "desk", 316L, 247L);
        notes = notes + ("|" + trailCharterPartnerCreditDispatchRes);
        long checkDigitCharterPartnerCreditRes = VTSCharterPartnerCredit.checkDigitCharterPartnerCredit(352L);
        score += checkDigitCharterPartnerCreditRes;
        long bandIndexCharterPartnerCreditRes = VTSCharterPartnerCredit.bandIndexCharterPartnerCredit(units * 6L + 4L, new ArrayList<>(List.of(units * 1L + 14L, units * 9L + 33L, units * 5L + 22L, units * 1L + 31L, units * 2L + 32L)));
        score += bandIndexCharterPartnerCreditRes;
        long prorateCharterPartnerCreditDaysRes = VTSCharterPartnerCredit.prorateCharterPartnerCreditDays(2160L, 47L, 828L);
        score += prorateCharterPartnerCreditDaysRes;
        double ancillaryShareCharterPartnerCreditMileageRes = VTSCharterPartnerCreditCalc.ancillaryShareCharterPartnerCreditMileage((double) units * 3.32 + 23.3, (double) units * 2.96 + 2.9);
        score += (long) ancillaryShareCharterPartnerCreditMileageRes;
        long trimmedAverageCharterPartnerCreditRes = VTSCharterPartnerCredit.trimmedAverageCharterPartnerCredit(new ArrayList<>(List.of(61L, 17L, 16L)), new ArrayList<>(List.of(50L, 80L, 66L, 13L, 45L)));
        score += trimmedAverageCharterPartnerCreditRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterPartnerCreditTailRes = VTSCharterPartnerCreditSchedule.isDueCharterPartnerCreditTail(434L, 1361L, 2455L);
        if (isDueCharterPartnerCreditTailRes) score += 2L;
        long respondCharterPartnerCreditCabinWeightRes = VTSCharterPartnerCreditHandler.respondCharterPartnerCreditCabinWeight("dispute", 800L, 624L);
        score += respondCharterPartnerCreditCabinWeightRes;
        long spreadOfCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditJob.spreadOfCharterPartnerCreditDispatch(new ArrayList<>(List.of(units * 2L + 12L, units * 2L + 32L, units * 6L + 24L)));
        score += spreadOfCharterPartnerCreditDispatchRes;
        String gradeCharterPartnerCreditRerouteRes = VTSCharterPartnerCreditPolicy.gradeCharterPartnerCreditReroute(2989L, 27L, 134L);
        notes = notes + (";" + gradeCharterPartnerCreditRerouteRes);
        long stepsPassedCharterPartnerCreditRes = VTSCharterPartnerCredit.stepsPassedCharterPartnerCredit(units * 3L + 6L, new ArrayList<>(List.of(units * 7L + 6L, units * 2L + 11L, units * 2L + 21L)));
        score += stepsPassedCharterPartnerCreditRes;
        String routeCharterPartnerCreditUpgradeTreeRes = VTSCharterPartnerCreditPolicy.routeCharterPartnerCreditUpgradeTree(units * 4L + 28L, units * 7L + 36L, units * 3L + 1L);
        notes = notes + ("|" + routeCharterPartnerCreditUpgradeTreeRes);
        long inspectCharterPartnerCreditLoungeMaskRes = VTSCharterPartnerCreditValidator.inspectCharterPartnerCreditLoungeMask(115.0, 1801L);
        score += inspectCharterPartnerCreditLoungeMaskRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterPartnerCreditManifestRes = VTSCharterPartnerCreditSchedule.isDueCharterPartnerCreditManifest(units * 3L + 37L, units * 2L + 29L, units * 8L + 29L);
        if (isDueCharterPartnerCreditManifestRes) score += 7L;
        long compoundCharterPartnerCreditPenaltyRes = VTSCharterPartnerCredit.compoundCharterPartnerCreditPenalty(503L, 2107L);
        score += compoundCharterPartnerCreditPenaltyRes;
        long excessCharterPartnerCreditTailRes = VTSCharterPartnerCreditJob.excessCharterPartnerCreditTail(new ArrayList<>(List.of(units * 7L + 9L, units * 9L + 17L, units * 4L + 25L, units * 6L + 22L)), units * 7L + 22L);
        score += excessCharterPartnerCreditTailRes;
        double bagExcessFeeCharterPartnerCreditFuelRes = VTSCharterPartnerCreditCalc.bagExcessFeeCharterPartnerCreditFuel((double) units * 2.72 + 18.9, (double) units * 1.13 + 17.8, (double) units * 1.08 + 24.4, (double) units * 3.88 + 20.6);
        score += (long) bagExcessFeeCharterPartnerCreditFuelRes;
        long longestStreakCharterPartnerCreditFuelRes = VTSCharterPartnerCreditJob.longestStreakCharterPartnerCreditFuel(new ArrayList<>(List.of(40L, 61L, 27L)), 2014L);
        score += longestStreakCharterPartnerCreditFuelRes;
        long splitCharterPartnerCreditFeeRes = VTSCharterPartnerCredit.splitCharterPartnerCreditFee(units * 4L + 16L, units * 8L + 34L, units * 1L + 8L);
        score += splitCharterPartnerCreditFeeRes;
        String rateCharterPartnerCreditTailTreeRes = VTSCharterPartnerCreditPolicy.rateCharterPartnerCreditTailTree(29L, 278L, 2984L);
        notes = notes + ("|" + rateCharterPartnerCreditTailTreeRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterPartnerCreditTowRes = VTSCharterPartnerCreditMapper.exportCharterPartnerCreditTow((double) units * 0.74 + 22.5, units * 6L + 26L);
        notes = notes + ("/" + exportCharterPartnerCreditTowRes);
        String negotiateCharterPartnerCreditSlotRes = VTSCharterPartnerCreditAdapter.negotiateCharterPartnerCreditSlot(2383L, "LOAD");
        notes = notes + ("|" + negotiateCharterPartnerCreditSlotRes);
        long countOverCharterPartnerCreditRes = VTSCharterPartnerCredit.countOverCharterPartnerCredit(new ArrayList<>(List.of(71L, 78L, 29L, 41L)), 2020L);
        score += countOverCharterPartnerCreditRes;
        String negotiateCharterPartnerCreditStandRes = VTSCharterPartnerCreditAdapter.negotiateCharterPartnerCreditStand(511L, "MEAL");
        notes = notes + ("|" + negotiateCharterPartnerCreditStandRes);
        double reserveFuelKgCharterPartnerCreditFareRes = VTSCharterPartnerCreditCalc.reserveFuelKgCharterPartnerCreditFare((double) units * 1.69 + 23.8, (double) units * 2.37 + 16.6, (double) units * 1.73 + 13.1);
        score += (long) reserveFuelKgCharterPartnerCreditFareRes;
        long nextRunCharterPartnerCreditUpliftRes = VTSCharterPartnerCreditSchedule.nextRunCharterPartnerCreditUplift(2441L);
        score += nextRunCharterPartnerCreditUpliftRes;
        String absorbCharterPartnerCreditTurnRes = VTSCharterPartnerCreditHandler.absorbCharterPartnerCreditTurn("dispute", 677L);
        notes = notes + ("/" + absorbCharterPartnerCreditTurnRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterPartnerCreditGalleyRes = VTSCharterPartnerCreditCalc.turnBufferMinCharterPartnerCreditGalley((double) units * 2.58 + 21.3, (double) units * 2.71 + 7.9, (double) units * 2.61 + 22.4, (double) units * 2.4 + 10.3);
        score += (long) turnBufferMinCharterPartnerCreditGalleyRes;
        String negotiateCharterPartnerCreditSlotFareRes = VTSCharterPartnerCreditAdapter.negotiateCharterPartnerCreditSlotFare(858L, "SLOT");
        notes = notes + (";" + negotiateCharterPartnerCreditSlotFareRes);
        String screenCharterPartnerCreditKioskNotesRes = VTSCharterPartnerCreditValidator.screenCharterPartnerCreditKioskNotes(148L, 61L);
        notes = notes + ("|" + screenCharterPartnerCreditKioskNotesRes);
        String handleCharterPartnerCreditFuelStrictRes = VTSCharterPartnerCreditHandler.handleCharterPartnerCreditFuelStrict("validate", 259L, 25L);
        notes = notes + ("," + handleCharterPartnerCreditFuelStrictRes);
        long envelopeSumCharterPartnerCreditFuelRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditFuel(new ArrayList<>(List.of(units * 8L + 14L, units * 1L + 16L, units * 9L + 27L, units * 3L + 38L)));
        score += envelopeSumCharterPartnerCreditFuelRes;
        String viewCharterPartnerCreditApronRes = VTSCharterPartnerCreditMapper.viewCharterPartnerCreditApron("B2", (double) units * 3.23 + 2.4, units * 6L + 6L);
        notes = notes + ("/" + viewCharterPartnerCreditApronRes);
        long roundedPriceCharterPartnerCreditRes = VTSCharterPartnerCredit.roundedPriceCharterPartnerCredit(12L, 1072L, true);
        score += roundedPriceCharterPartnerCreditRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterPartnerCreditUpliftRes = VTSCharterPartnerCreditJob.collapseRepeatsCharterPartnerCreditUplift(new ArrayList<>(List.of(41L, 21L, 30L, 17L, 79L)));
        score += collapseRepeatsCharterPartnerCreditUpliftRes;
        long envelopeSumCharterPartnerCreditBagRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditBag(new ArrayList<>(List.of(units * 2L + 28L, units * 4L + 24L, units * 1L + 13L, units * 9L + 40L)));
        score += envelopeSumCharterPartnerCreditBagRes;
        String decideCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditPolicy.decideCharterPartnerCreditDispatch(2305L, 2327L, 2317L);
        notes = notes + ("," + decideCharterPartnerCreditDispatchRes);
        String validateCharterPartnerCreditCabinVerdictRes = VTSCharterPartnerCreditValidator.validateCharterPartnerCreditCabinVerdict((double) units * 1.41 + 10.4, units * 2L + 14L);
        notes = notes + (";" + validateCharterPartnerCreditCabinVerdictRes);
        long handleCharterPartnerCreditGateAmountRes = VTSCharterPartnerCreditHandler.handleCharterPartnerCreditGateAmount("mileage", units * 6L + 29L, units * 3L + 29L);
        score += handleCharterPartnerCreditGateAmountRes;
        long bestOfferCharterPartnerCreditRes = VTSCharterPartnerCredit.bestOfferCharterPartnerCredit(units * 9L + 4L, units * 5L + 25L, (units % 2L) == 1L);
        score += bestOfferCharterPartnerCreditRes;
        String snapshotCharterPartnerCreditDispatchRes = VTSCharterPartnerCreditMapper.snapshotCharterPartnerCreditDispatch(units * 9L + 25L, "");
        notes = notes + ("," + snapshotCharterPartnerCreditDispatchRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterPartnerCreditMileageRes = VTSCharterPartnerCreditAdapter.encodeCharterPartnerCreditMileage(181L);
        notes = notes + ("|" + encodeCharterPartnerCreditMileageRes);
        double takeoffMassKgCharterPartnerCreditBlockRes = VTSCharterPartnerCreditCalc.takeoffMassKgCharterPartnerCreditBlock((double) units * 2.2 + 25.4, (double) units * 2.86 + 25.1, (double) units * 1.73 + 6.9, (double) units * 3.46 + 4.8);
        score += (long) takeoffMassKgCharterPartnerCreditBlockRes;
        long validateCharterPartnerCreditCabinErrorsRes = VTSCharterPartnerCreditValidator.validateCharterPartnerCreditCabinErrors(20.2, 2147L);
        score += validateCharterPartnerCreditCabinErrorsRes;
        long sampledSumCharterPartnerCreditCouponRes = VTSCharterPartnerCreditJob.sampledSumCharterPartnerCreditCoupon(new ArrayList<>(List.of(1L, 36L, 9L, 86L, 67L)));
        score += sampledSumCharterPartnerCreditCouponRes;
        String exportCharterPartnerCreditLoadRes = VTSCharterPartnerCreditMapper.exportCharterPartnerCreditLoad((double) units * 2.84 + 1.3, "A1");
        notes = notes + (";" + exportCharterPartnerCreditLoadRes);
        long vetCharterPartnerCreditSlotErrorsRes = VTSCharterPartnerCreditValidator.vetCharterPartnerCreditSlotErrors(units * 4L + 16L, (double) units * 2.65 + 6.9);
        score += vetCharterPartnerCreditSlotErrorsRes;
        long spreadOfCharterPartnerCreditTailRes = VTSCharterPartnerCreditJob.spreadOfCharterPartnerCreditTail(new ArrayList<>(List.of(units * 1L + 40L, units * 1L + 33L, units * 3L + 10L, units * 2L + 24L)));
        score += spreadOfCharterPartnerCreditTailRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterPartnerCreditCargoMaskRes = VTSCharterPartnerCreditValidator.vetCharterPartnerCreditCargoMask(units * 6L + 27L, units * 1L + 37L);
        score += vetCharterPartnerCreditCargoMaskRes;
        String screenCharterPartnerCreditPalletVerdictRes = VTSCharterPartnerCreditValidator.screenCharterPartnerCreditPalletVerdict(1947L, 44.8);
        notes = notes + ("/" + screenCharterPartnerCreditPalletVerdictRes);
        boolean canProcessCharterPartnerCreditRes = VTSCharterPartnerCredit.canProcessCharterPartnerCredit(1496L, 1302L, 497L);
        if (canProcessCharterPartnerCreditRes) score += 2L;
        long windowCharterPartnerCreditMeanRes = VTSCharterPartnerCredit.windowCharterPartnerCreditMean(new ArrayList<>(List.of(units * 5L + 21L, units * 5L + 17L, units * 4L + 10L)), units * 7L + 40L);
        score += windowCharterPartnerCreditMeanRes;
        String classifyCharterPartnerCreditTaxiTreeRes = VTSCharterPartnerCreditPolicy.classifyCharterPartnerCreditTaxiTree(1036L, 2646L, 2485L);
        notes = notes + ("/" + classifyCharterPartnerCreditTaxiTreeRes);
        long inspectCharterPartnerCreditHangarErrorsRes = VTSCharterPartnerCreditValidator.inspectCharterPartnerCreditHangarErrors(109.2, 1784L);
        score += inspectCharterPartnerCreditHangarErrorsRes;
        long quoteCharterPartnerCreditBlockWeightRes = VTSCharterPartnerCredit.quoteCharterPartnerCreditBlockWeight(962L);
        score += quoteCharterPartnerCreditBlockWeightRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterPartnerCreditDeiceRes = VTSCharterPartnerCreditJob.spreadOfCharterPartnerCreditDeice(new ArrayList<>(List.of(units * 6L + 20L, units * 4L + 37L, units * 8L + 36L, units * 3L + 20L, units * 9L + 4L)));
        score += spreadOfCharterPartnerCreditDeiceRes;
        long envelopeSumCharterPartnerCreditBlockRes = VTSCharterPartnerCreditAdapter.envelopeSumCharterPartnerCreditBlock(new ArrayList<>(List.of(units * 4L + 33L, units * 7L + 28L, units * 4L + 38L, units * 3L + 29L)));
        score += envelopeSumCharterPartnerCreditBlockRes;
        long nextRunCharterPartnerCreditBoardingRes = VTSCharterPartnerCreditSchedule.nextRunCharterPartnerCreditBoarding(units * 7L + 32L);
        score += nextRunCharterPartnerCreditBoardingRes;
        List<Long> chunkByLoadCharterPartnerCreditPalletRes = VTSCharterPartnerCreditJob.chunkByLoadCharterPartnerCreditPallet(new ArrayList<>(List.of(units * 5L + 20L, units * 4L + 25L, units * 3L + 5L)), units * 1L + 14L);
        score += chunkByLoadCharterPartnerCreditPalletRes.size();
        long penaltyCharterPartnerCreditDelayRes = VTSCharterPartnerCredit.penaltyCharterPartnerCreditDelay(units * 8L + 18L, units * 7L + 39L);
        score += penaltyCharterPartnerCreditDelayRes;
        String windowNowCharterPartnerCreditCouponRes = VTSCharterPartnerCreditSchedule.windowNowCharterPartnerCreditCoupon(2142L, 2789L);
        notes = notes + ("," + windowNowCharterPartnerCreditCouponRes);
        String auditCharterPartnerCreditSectorRes = VTSCharterPartnerCreditAuditHook.auditCharterPartnerCreditSector(caseId + "-a", caseId + "-a", units * 3L + 11L, units * 7L + 12L);
        notes = notes + ("|" + auditCharterPartnerCreditSectorRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long staggerCharterPartnerCreditRes = VTSCharterPartnerCredit.staggerCharterPartnerCredit(units * 6L + 8L, units * 4L + 24L, units * 5L + 24L);
        score += staggerCharterPartnerCreditRes;
        long cappedAverageCharterPartnerCreditRes = VTSCharterPartnerCredit.cappedAverageCharterPartnerCredit(new ArrayList<>(List.of(16L, 54L, 80L)), new ArrayList<>(List.of(33L, 29L, 81L)));
        score += cappedAverageCharterPartnerCreditRes;
        long collapseRepeatsCharterPartnerCreditTurnRes = VTSCharterPartnerCreditJob.collapseRepeatsCharterPartnerCreditTurn(new ArrayList<>(List.of(units * 9L + 8L, units * 9L + 25L, units * 5L + 10L)));
        score += collapseRepeatsCharterPartnerCreditTurnRes;
        long excessCharterPartnerCreditConnectRes = VTSCharterPartnerCreditJob.excessCharterPartnerCreditConnect(new ArrayList<>(List.of(units * 2L + 7L, units * 8L + 37L, units * 2L + 9L, units * 6L + 23L)), units * 3L + 6L);
        score += excessCharterPartnerCreditConnectRes;
        String handleCharterPartnerCreditLoungeRes = VTSCharterPartnerCreditHandler.handleCharterPartnerCreditLounge("dispute", 201L);
        notes = notes + (";" + handleCharterPartnerCreditLoungeRes);
        double yieldPerMileCharterPartnerCreditLoadRes = VTSCharterPartnerCreditCalc.yieldPerMileCharterPartnerCreditLoad((double) units * 3.72 + 16.1, (double) units * 2.58 + 4.5);
        score += (long) yieldPerMileCharterPartnerCreditLoadRes;
        boolean isEligibleCharterPartnerCreditRes = VTSCharterPartnerCredit.isEligibleCharterPartnerCredit(units * 7L + 28L, units * 9L + 16L, units * 5L + 40L);
        if (isEligibleCharterPartnerCreditRes) score += 5L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterPartnerCreditFuelMaskRes = VTSCharterPartnerCreditValidator.validateCharterPartnerCreditFuelMask(2234L, 1323L);
        score += validateCharterPartnerCreditFuelMaskRes;
        String validateCharterPartnerCreditTaxiNotesRes = VTSCharterPartnerCreditValidator.validateCharterPartnerCreditTaxiNotes(75.6, 1951L);
        notes = notes + ("/" + validateCharterPartnerCreditTaxiNotesRes);
        long longestStreakCharterPartnerCreditGateRes = VTSCharterPartnerCreditJob.longestStreakCharterPartnerCreditGate(new ArrayList<>(List.of(64L, 7L, 69L)), 217L);
        score += longestStreakCharterPartnerCreditGateRes;
        long missedRunsCharterPartnerCreditCabinRes = VTSCharterPartnerCreditSchedule.missedRunsCharterPartnerCreditCabin(units * 6L + 36L, units * 8L + 21L);
        score += missedRunsCharterPartnerCreditCabinRes;
        String absorbCharterPartnerCreditPushbackStrictRes = VTSCharterPartnerCreditHandler.absorbCharterPartnerCreditPushbackStrict("dispute", 1562L, 20L);
        notes = notes + (";" + absorbCharterPartnerCreditPushbackStrictRes);
        long scoreCharterPartnerCreditRes = VTSCharterPartnerCredit.scoreCharterPartnerCredit(1681L, 741L, 544L, false);
        score += scoreCharterPartnerCreditRes;
        String receiveCharterPartnerCreditBlockStrictRes = VTSCharterPartnerCreditHandler.receiveCharterPartnerCreditBlockStrict("validate", 568L, 14L);
        notes = notes + (";" + receiveCharterPartnerCreditBlockStrictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterPartnerCreditHoldMaskRes = VTSCharterPartnerCreditValidator.screenCharterPartnerCreditHoldMask(2535L, 107.8);
        score += screenCharterPartnerCreditHoldMaskRes;
        double reserveFuelKgCharterPartnerCreditBoardingRes = VTSCharterPartnerCreditCalc.reserveFuelKgCharterPartnerCreditBoarding((double) units * 2.72 + 22.4, (double) units * 2.93 + 13.6, (double) units * 2.22 + 21.0);
        score += (long) reserveFuelKgCharterPartnerCreditBoardingRes;
        long carryOverCharterPartnerCreditRes = VTSCharterPartnerCredit.carryOverCharterPartnerCredit(563L, 1381L, 2925L);
        score += carryOverCharterPartnerCreditRes;
        long respondCharterPartnerCreditApronAmountRes = VTSCharterPartnerCreditHandler.respondCharterPartnerCreditApronAmount("pay", units * 6L + 11L, units * 3L + 17L);
        score += respondCharterPartnerCreditApronAmountRes;
        String decideCharterPartnerCreditWeatherMemberRes = VTSCharterPartnerCreditPolicy.decideCharterPartnerCreditWeatherMember(1964L, 143L, false);
        notes = notes + ("," + decideCharterPartnerCreditWeatherMemberRes);
        long excessCharterPartnerCreditLoungeRes = VTSCharterPartnerCreditJob.excessCharterPartnerCreditLounge(new ArrayList<>(List.of(53L, 73L, 63L, 73L, 15L)), 994L);
        score += excessCharterPartnerCreditLoungeRes;
        double reserveFuelKgCharterPartnerCreditCrewRes = VTSCharterPartnerCreditCalc.reserveFuelKgCharterPartnerCreditCrew((double) units * 1.82 + 20.6, (double) units * 1.5 + 21.2, (double) units * 0.62 + 28.8);
        score += (long) reserveFuelKgCharterPartnerCreditCrewRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterPartnerCredit review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterPartnerCreditTaxiRes = VTSCharterPartnerCreditSchedule.windowNowCharterPartnerCreditTaxi(units * 5L + 17L, units * 4L + 14L);
        notes = notes + ("/" + windowNowCharterPartnerCreditTaxiRes);
        String routeCharterPartnerCreditFuelTreeRes = VTSCharterPartnerCreditPolicy.routeCharterPartnerCreditFuelTree(93L, 2040L, 1928L);
        notes = notes + (";" + routeCharterPartnerCreditFuelTreeRes);
        double crewDutyHoursCharterPartnerCreditTowRes = VTSCharterPartnerCreditCalc.crewDutyHoursCharterPartnerCreditTow((double) units * 3.0 + 21.0, (double) units * 0.93 + 24.7, (double) units * 2.24 + 14.4);
        score += (long) crewDutyHoursCharterPartnerCreditTowRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterPartnerCredit(String caseId, long units) {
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
