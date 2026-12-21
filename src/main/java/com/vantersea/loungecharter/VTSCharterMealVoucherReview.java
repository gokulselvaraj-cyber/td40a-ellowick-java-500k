package com.vantersea.loungecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterMealVoucher: runs every rule and layer of the entity in steps. */
public final class VTSCharterMealVoucherReview {
    private VTSCharterMealVoucherReview() {}

    // CharterMealVoucher review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterMealVoucherDispatchRes = VTSCharterMealVoucherJob.runningBalanceCharterMealVoucherDispatch(new ArrayList<>(List.of(26L, 45L, 68L, 82L, 17L)), 1952L);
        score += runningBalanceCharterMealVoucherDispatchRes;
        boolean checkWindowCharterMealVoucherRes = VTSCharterMealVoucher.checkWindowCharterMealVoucher(391L, 337L, 2194L);
        if (checkWindowCharterMealVoucherRes) score += 9L;
        long excessCharterMealVoucherLoadRes = VTSCharterMealVoucherJob.excessCharterMealVoucherLoad(new ArrayList<>(List.of(41L, 62L, 84L)), 534L);
        score += excessCharterMealVoucherLoadRes;
        boolean respondCharterMealVoucherStandAcceptsRes = VTSCharterMealVoucherHandler.respondCharterMealVoucherStandAccepts("redeem", units * 3L + 22L, units * 5L + 2L);
        if (respondCharterMealVoucherStandAcceptsRes) score += 7L;
        long quoteCharterMealVoucherMealRatioRes = VTSCharterMealVoucher.quoteCharterMealVoucherMealRatio(1877L);
        score += quoteCharterMealVoucherMealRatioRes;
        long nearestCharterMealVoucherPointRes = VTSCharterMealVoucher.nearestCharterMealVoucherPoint(units * 2L + 39L, new ArrayList<>(List.of(units * 3L + 19L, units * 6L + 4L, units * 3L + 7L)));
        score += nearestCharterMealVoucherPointRes;
        String rateCharterMealVoucherGateScoreRes = VTSCharterMealVoucherPolicy.rateCharterMealVoucherGateScore(units * 3L + 32L, units * 6L + 26L, units * 1L + 38L);
        notes = notes + ("/" + rateCharterMealVoucherGateScoreRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterMealVoucherBlockVerdictRes = VTSCharterMealVoucherValidator.checkCharterMealVoucherBlockVerdict(1377L, 273L);
        notes = notes + ("/" + checkCharterMealVoucherBlockVerdictRes);
        long scoreCharterMealVoucherRes = VTSCharterMealVoucher.scoreCharterMealVoucher(1886L, 1468L, 2785L, true);
        score += scoreCharterMealVoucherRes;
        long envelopeSumCharterMealVoucherMealRes = VTSCharterMealVoucherAdapter.envelopeSumCharterMealVoucherMeal(new ArrayList<>(List.of(units * 9L + 33L, units * 9L + 36L, units * 6L + 28L, units * 5L + 39L)));
        score += envelopeSumCharterMealVoucherMealRes;
        String vetCharterMealVoucherHangarVerdictRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherHangarVerdict(206L, 834L);
        notes = notes + ("|" + vetCharterMealVoucherHangarVerdictRes);
        String rateCharterMealVoucherStandLadderRes = VTSCharterMealVoucherPolicy.rateCharterMealVoucherStandLadder(units * 7L + 38L, units * 8L + 28L);
        notes = notes + ("," + rateCharterMealVoucherStandLadderRes);
        String screenCharterMealVoucherGateVerdictRes = VTSCharterMealVoucherValidator.screenCharterMealVoucherGateVerdict(510L, 2527L);
        notes = notes + ("/" + screenCharterMealVoucherGateVerdictRes);
        double ancillaryShareCharterMealVoucherCouponRes = VTSCharterMealVoucherCalc.ancillaryShareCharterMealVoucherCoupon((double) units * 3.12 + 19.0, (double) units * 2.21 + 19.9);
        score += (long) ancillaryShareCharterMealVoucherCouponRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitCharterMealVoucherFeeRes = VTSCharterMealVoucher.splitCharterMealVoucherFee(units * 8L + 10L, units * 6L + 8L, units * 5L + 16L);
        score += splitCharterMealVoucherFeeRes;
        boolean enforceCharterMealVoucherLimitRes = VTSCharterMealVoucher.enforceCharterMealVoucherLimit(14.4, 42.7, 1.7);
        if (enforceCharterMealVoucherLimitRes) score += 3L;
        List<Long> spreadCharterMealVoucherRes = VTSCharterMealVoucher.spreadCharterMealVoucher(2738L, new ArrayList<>(List.of(41L, 79L, 4L)));
        score += spreadCharterMealVoucherRes.size();
        String summaryCharterMealVoucherLoungeRes = VTSCharterMealVoucherMapper.summaryCharterMealVoucherLounge(units * 9L + 4L, units * 5L + 19L);
        notes = notes + (";" + summaryCharterMealVoucherLoungeRes);
        List<Long> tallyBandsCharterMealVoucherCouponRes = VTSCharterMealVoucherJob.tallyBandsCharterMealVoucherCoupon(new ArrayList<>(List.of(units * 2L + 39L, units * 6L + 11L, units * 2L + 23L, units * 1L + 31L, units * 3L + 22L)));
        score += tallyBandsCharterMealVoucherCouponRes.size();
        long headroomCharterMealVoucherRes = VTSCharterMealVoucher.headroomCharterMealVoucher(2867L, 553L);
        score += headroomCharterMealVoucherRes;
        boolean inspectCharterMealVoucherHoldOkRes = VTSCharterMealVoucherValidator.inspectCharterMealVoucherHoldOk(2843L, 159L);
        if (inspectCharterMealVoucherHoldOkRes) score += 7L;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterMealVoucherDispatchVerdictRes = VTSCharterMealVoucherValidator.screenCharterMealVoucherDispatchVerdict(518L, 1681L);
        notes = notes + (";" + screenCharterMealVoucherDispatchVerdictRes);
        String auditCharterMealVoucherHoldRes = VTSCharterMealVoucherAuditHook.auditCharterMealVoucherHold(caseId + "-a", caseId + "-c", units * 8L + 35L, units * 8L + 4L);
        notes = notes + ("|" + auditCharterMealVoucherHoldRes);
        String encodeCharterMealVoucherSectorRes = VTSCharterMealVoucherAdapter.encodeCharterMealVoucherSector(units * 1L + 15L);
        notes = notes + (";" + encodeCharterMealVoucherSectorRes);
        long batchCountCharterMealVoucherBagRes = VTSCharterMealVoucherJob.batchCountCharterMealVoucherBag(new ArrayList<>(List.of(17L, 54L, 84L)), 1908L);
        score += batchCountCharterMealVoucherBagRes;
        String decideCharterMealVoucherCabinTreeRes = VTSCharterMealVoucherPolicy.decideCharterMealVoucherCabinTree(1293L, 2568L, 28L);
        notes = notes + (";" + decideCharterMealVoucherCabinTreeRes);
        String handleCharterMealVoucherGateRes = VTSCharterMealVoucherHandler.handleCharterMealVoucherGate("coupon", units * 1L + 5L);
        notes = notes + ("," + handleCharterMealVoucherGateRes);
        String wrapCharterMealVoucherUpgradeRes = VTSCharterMealVoucherAdapter.wrapCharterMealVoucherUpgrade("??", 2945L);
        notes = notes + (";" + wrapCharterMealVoucherUpgradeRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateCharterMealVoucherTwinRes = VTSCharterMealVoucher.locateCharterMealVoucherTwin(new ArrayList<>(List.of(16L, 10L, 3L)), 2692L, 639L);
        score += locateCharterMealVoucherTwinRes;
        long netDifferenceCharterMealVoucherRes = VTSCharterMealVoucher.netDifferenceCharterMealVoucher(new ArrayList<>(List.of(75L, 8L, 17L, 17L)), new ArrayList<>(List.of(10L, 76L, 33L)), 648L);
        score += netDifferenceCharterMealVoucherRes;
        long nextRunCharterMealVoucherTaxiRes = VTSCharterMealVoucherSchedule.nextRunCharterMealVoucherTaxi(2576L);
        score += nextRunCharterMealVoucherTaxiRes;
        boolean isDueCharterMealVoucherLoungeRes = VTSCharterMealVoucherSchedule.isDueCharterMealVoucherLounge(1893L, 2112L, 43L);
        if (isDueCharterMealVoucherLoungeRes) score += 6L;
        long bandIndexCharterMealVoucherRes = VTSCharterMealVoucher.bandIndexCharterMealVoucher(units * 2L + 38L, new ArrayList<>(List.of(units * 3L + 21L, units * 6L + 4L, units * 7L + 14L)));
        score += bandIndexCharterMealVoucherRes;
        long longestStreakCharterMealVoucherSectorRes = VTSCharterMealVoucherJob.longestStreakCharterMealVoucherSector(new ArrayList<>(List.of(37L, 19L, 16L, 75L)), 1019L);
        score += longestStreakCharterMealVoucherSectorRes;
        String exportCharterMealVoucherGateRes = VTSCharterMealVoucherMapper.exportCharterMealVoucherGate(units * 8L + 40L, units * 9L + 10L);
        notes = notes + (";" + exportCharterMealVoucherGateRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterMealVoucherRerouteNotesRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherRerouteNotes(units * 1L + 17L, units * 5L + 13L);
        notes = notes + (";" + vetCharterMealVoucherRerouteNotesRes);
        String encodeCharterMealVoucherPushbackRes = VTSCharterMealVoucherAdapter.encodeCharterMealVoucherPushback(1457L);
        notes = notes + ("/" + encodeCharterMealVoucherPushbackRes);
        String stampCharterMealVoucherUpliftRes = VTSCharterMealVoucherAuditHook.stampCharterMealVoucherUplift("ops", "desk", 1602L, 478L);
        notes = notes + ("," + stampCharterMealVoucherUpliftRes);
        String classifyCharterMealVoucherConnectScoreRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherConnectScore(units * 9L + 18L, units * 6L + 2L, units * 4L + 5L);
        notes = notes + ("/" + classifyCharterMealVoucherConnectScoreRes);
        String receiveCharterMealVoucherMealStrictRes = VTSCharterMealVoucherHandler.receiveCharterMealVoucherMealStrict("block", 1780L, 15L);
        notes = notes + (";" + receiveCharterMealVoucherMealStrictRes);
        long pointsLoadingCharterMealVoucherRes = VTSCharterMealVoucher.pointsLoadingCharterMealVoucher(1789L, 1310L);
        score += pointsLoadingCharterMealVoucherRes;
        double reserveFuelKgCharterMealVoucherCouponRes = VTSCharterMealVoucherCalc.reserveFuelKgCharterMealVoucherCoupon((double) units * 1.7 + 1.1, (double) units * 2.23 + 6.0, (double) units * 2.19 + 27.9);
        score += (long) reserveFuelKgCharterMealVoucherCouponRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterMealVoucherApronAmountRes = VTSCharterMealVoucherHandler.receiveCharterMealVoucherApronAmount("upgrade", 1129L, 2396L);
        score += receiveCharterMealVoucherApronAmountRes;
        long countSwitchesCharterMealVoucherRes = VTSCharterMealVoucher.countSwitchesCharterMealVoucher(new ArrayList<>(List.of(units * 4L + 34L, units * 7L + 2L, units * 1L + 28L, units * 9L + 21L, units * 5L + 18L)));
        score += countSwitchesCharterMealVoucherRes;
        String reactCharterMealVoucherTailRes = VTSCharterMealVoucherHandler.reactCharterMealVoucherTail("meal", 756L);
        notes = notes + ("," + reactCharterMealVoucherTailRes);
        String classifyCharterMealVoucherDispatchLadderRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherDispatchLadder(2789L, 1018L);
        notes = notes + ("/" + classifyCharterMealVoucherDispatchLadderRes);
        long envelopeSumCharterMealVoucherHangarRes = VTSCharterMealVoucherAdapter.envelopeSumCharterMealVoucherHangar(new ArrayList<>(List.of(units * 4L + 22L, units * 2L + 14L, units * 1L + 19L, units * 5L + 12L, units * 6L + 26L)));
        score += envelopeSumCharterMealVoucherHangarRes;
        long runningBalanceCharterMealVoucherDispatchTaxiRes = VTSCharterMealVoucherJob.runningBalanceCharterMealVoucherDispatchTaxi(new ArrayList<>(List.of(units * 7L + 13L, units * 3L + 3L, units * 2L + 13L, units * 2L + 17L, units * 9L + 38L)), units * 4L + 30L);
        score += runningBalanceCharterMealVoucherDispatchTaxiRes;
        String routeCharterMealVoucherCabinMemberRes = VTSCharterMealVoucherPolicy.routeCharterMealVoucherCabinMember(867L, 1880L, false);
        notes = notes + (";" + routeCharterMealVoucherCabinMemberRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareCharterMealVoucherRes = VTSCharterMealVoucher.fairShareCharterMealVoucher(units * 4L + 1L, units * 7L + 21L);
        score += fairShareCharterMealVoucherRes;
        String snapshotCharterMealVoucherPushbackRes = VTSCharterMealVoucherMapper.snapshotCharterMealVoucherPushback(units * 4L + 14L, units * 8L + 40L);
        notes = notes + ("/" + snapshotCharterMealVoucherPushbackRes);
        long runningBalanceCharterMealVoucherManifestRes = VTSCharterMealVoucherJob.runningBalanceCharterMealVoucherManifest(new ArrayList<>(List.of(60L, 48L, 77L)), 2568L);
        score += runningBalanceCharterMealVoucherManifestRes;
        boolean vetCharterMealVoucherLoungeRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherLounge(1175L, 2104L);
        if (vetCharterMealVoucherLoungeRes) score += 8L;
        String negotiateCharterMealVoucherCrewRes = VTSCharterMealVoucherAdapter.negotiateCharterMealVoucherCrew(2147L, "PUSHBACK");
        notes = notes + ("/" + negotiateCharterMealVoucherCrewRes);
        long validateCharterMealVoucherTaxiErrorsRes = VTSCharterMealVoucherValidator.validateCharterMealVoucherTaxiErrors(1063L, 1527L);
        score += validateCharterMealVoucherTaxiErrorsRes;
        long luhnCharterMealVoucherReferenceRes = VTSCharterMealVoucher.luhnCharterMealVoucherReference(2557L);
        score += luhnCharterMealVoucherReferenceRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterMealVoucherStandRes = VTSCharterMealVoucherJob.collapseRepeatsCharterMealVoucherStand(new ArrayList<>(List.of(units * 1L + 38L, units * 6L + 34L, units * 3L + 16L)));
        score += collapseRepeatsCharterMealVoucherStandRes;
        String labelCharterMealVoucherTaxiRes = VTSCharterMealVoucherMapper.labelCharterMealVoucherTaxi(units * 5L + 30L, units * 8L + 33L);
        notes = notes + ("|" + labelCharterMealVoucherTaxiRes);
        long spreadOfCharterMealVoucherManifestRes = VTSCharterMealVoucherJob.spreadOfCharterMealVoucherManifest(new ArrayList<>(List.of(units * 3L + 14L, units * 9L + 16L, units * 8L + 15L)));
        score += spreadOfCharterMealVoucherManifestRes;
        long routeApprovalCharterMealVoucherRes = VTSCharterMealVoucher.routeApprovalCharterMealVoucher(units * 3L + 11L, units * 9L + 4L);
        score += routeApprovalCharterMealVoucherRes;
        long escalateCharterMealVoucherRes = VTSCharterMealVoucher.escalateCharterMealVoucher(units * 8L + 11L, units * 8L + 1L);
        score += escalateCharterMealVoucherRes;
        long handleCharterMealVoucherRampAmountRes = VTSCharterMealVoucherHandler.handleCharterMealVoucherRampAmount("redeem", units * 3L + 6L, units * 3L + 16L);
        score += handleCharterMealVoucherRampAmountRes;
        long averageCharterMealVoucherWeightedRes = VTSCharterMealVoucher.averageCharterMealVoucherWeighted(new ArrayList<>(List.of(67L, 4L, 71L, 22L)), new ArrayList<>(List.of(54L, 54L, 43L, 77L, 74L)));
        score += averageCharterMealVoucherWeightedRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCharterMealVoucherApronAcceptsRes = VTSCharterMealVoucherHandler.respondCharterMealVoucherApronAccepts("unknown", 736L, 1554L);
        if (respondCharterMealVoucherApronAcceptsRes) score += 5L;
        String vetCharterMealVoucherTurnVerdictRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherTurnVerdict(2269L, 2206L);
        notes = notes + ("|" + vetCharterMealVoucherTurnVerdictRes);
        long spreadOfCharterMealVoucherFareRes = VTSCharterMealVoucherJob.spreadOfCharterMealVoucherFare(new ArrayList<>(List.of(units * 2L + 7L, units * 1L + 8L, units * 8L + 11L)));
        score += spreadOfCharterMealVoucherFareRes;
        String negotiateCharterMealVoucherTowRes = VTSCharterMealVoucherAdapter.negotiateCharterMealVoucherTow(1062L, "SLOTTING");
        notes = notes + (";" + negotiateCharterMealVoucherTowRes);
        String absorbCharterMealVoucherKioskStrictRes = VTSCharterMealVoucherHandler.absorbCharterMealVoucherKioskStrict("pushback", 2603L, 51L);
        notes = notes + ("/" + absorbCharterMealVoucherKioskStrictRes);
        long missedRunsCharterMealVoucherHangarRes = VTSCharterMealVoucherSchedule.missedRunsCharterMealVoucherHangar(2684L, 1748L);
        score += missedRunsCharterMealVoucherHangarRes;
        String receiveCharterMealVoucherLoadRes = VTSCharterMealVoucherHandler.receiveCharterMealVoucherLoad("bag", 2819L);
        notes = notes + ("/" + receiveCharterMealVoucherLoadRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCharterMealVoucherRes = VTSCharterMealVoucher.settledStateCharterMealVoucher(new ArrayList<>(List.of(units * 2L + 28L, units * 4L + 37L, units * 8L + 30L)));
        notes = notes + ("|" + settledStateCharterMealVoucherRes);
        String routeCharterMealVoucherConnectLadderRes = VTSCharterMealVoucherPolicy.routeCharterMealVoucherConnectLadder(1113L, 1921L);
        notes = notes + ("," + routeCharterMealVoucherConnectLadderRes);
        long apportionCharterMealVoucherRes = VTSCharterMealVoucher.apportionCharterMealVoucher(1600L, 902L, 2238L);
        score += apportionCharterMealVoucherRes;
        long nextRunCharterMealVoucherStandRes = VTSCharterMealVoucherSchedule.nextRunCharterMealVoucherStand(units * 2L + 28L);
        score += nextRunCharterMealVoucherStandRes;
        long modularCharterMealVoucherKeyRes = VTSCharterMealVoucher.modularCharterMealVoucherKey(2005L);
        score += modularCharterMealVoucherKeyRes;
        String rateCharterMealVoucherWeatherTreeRes = VTSCharterMealVoucherPolicy.rateCharterMealVoucherWeatherTree(1485L, 2146L, 646L);
        notes = notes + ("/" + rateCharterMealVoucherWeatherTreeRes);
        double crewDutyHoursCharterMealVoucherMealRes = VTSCharterMealVoucherCalc.crewDutyHoursCharterMealVoucherMeal((double) units * 0.64 + 16.0, (double) units * 2.68 + 23.3, (double) units * 0.76 + 7.6);
        score += (long) crewDutyHoursCharterMealVoucherMealRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterMealVoucherPushbackRes = VTSCharterMealVoucherSchedule.nextOpenDayCharterMealVoucherPushback(units * 9L + 4L, new ArrayList<>(List.of(units * 7L + 5L, units * 3L + 10L, units * 5L + 26L)));
        score += nextOpenDayCharterMealVoucherPushbackRes;
        String classifyCharterMealVoucherBeltLadderRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherBeltLadder(1614L, 2167L);
        notes = notes + ("|" + classifyCharterMealVoucherBeltLadderRes);
        long accrueLateCharterMealVoucherRes = VTSCharterMealVoucher.accrueLateCharterMealVoucher(units * 5L + 13L, units * 4L + 9L);
        score += accrueLateCharterMealVoucherRes;
        long trimmedAverageCharterMealVoucherRes = VTSCharterMealVoucher.trimmedAverageCharterMealVoucher(new ArrayList<>(List.of(53L, 66L, 51L, 65L, 87L)), new ArrayList<>(List.of(66L, 6L, 78L, 69L, 4L)));
        score += trimmedAverageCharterMealVoucherRes;
        double yieldPerMileCharterMealVoucherSectorRes = VTSCharterMealVoucherCalc.yieldPerMileCharterMealVoucherSector((double) units * 1.41 + 1.4, (double) units * 3.0 + 23.4);
        score += (long) yieldPerMileCharterMealVoucherSectorRes;
        long nextRunCharterMealVoucherCabinRes = VTSCharterMealVoucherSchedule.nextRunCharterMealVoucherCabin(units * 3L + 3L);
        score += nextRunCharterMealVoucherCabinRes;
        String classifyCharterMealVoucherUpliftScoreRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherUpliftScore(2330L, 25L, 2616L);
        notes = notes + (";" + classifyCharterMealVoucherUpliftScoreRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterMealVoucherUpgradeVerdictRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherUpgradeVerdict(units * 2L + 20L, units * 6L + 31L);
        notes = notes + ("/" + vetCharterMealVoucherUpgradeVerdictRes);
        long excessCharterMealVoucherConnectRes = VTSCharterMealVoucherJob.excessCharterMealVoucherConnect(new ArrayList<>(List.of(89L, 52L, 58L, 86L, 57L)), 1399L);
        score += excessCharterMealVoucherConnectRes;
        String classifyCharterMealVoucherManifestScoreRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherManifestScore(units * 8L + 16L, units * 8L + 7L, units * 1L + 23L);
        notes = notes + ("|" + classifyCharterMealVoucherManifestScoreRes);
        long steppedPenaltyCharterMealVoucherRes = VTSCharterMealVoucher.steppedPenaltyCharterMealVoucher(units * 5L + 21L, units * 6L + 8L);
        score += steppedPenaltyCharterMealVoucherRes;
        List<Long> tallyBandsCharterMealVoucherRadarRes = VTSCharterMealVoucherJob.tallyBandsCharterMealVoucherRadar(new ArrayList<>(List.of(units * 2L + 5L, units * 8L + 22L, units * 2L + 24L)));
        score += tallyBandsCharterMealVoucherRadarRes.size();
        double loadFactorPctCharterMealVoucherUpgradeRes = VTSCharterMealVoucherCalc.loadFactorPctCharterMealVoucherUpgrade((double) units * 2.3 + 10.2, (double) units * 0.62 + 22.7);
        score += (long) loadFactorPctCharterMealVoucherUpgradeRes;
        String handleCharterMealVoucherSectorRes = VTSCharterMealVoucherHandler.handleCharterMealVoucherSector("cabin", 458L);
        notes = notes + (";" + handleCharterMealVoucherSectorRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterMealVoucherUpliftRes = VTSCharterMealVoucherCalc.yieldPerMileCharterMealVoucherUplift((double) units * 1.77 + 29.3, (double) units * 2.11 + 25.0);
        score += (long) yieldPerMileCharterMealVoucherUpliftRes;
        long longestStreakCharterMealVoucherGalleyRes = VTSCharterMealVoucherJob.longestStreakCharterMealVoucherGalley(new ArrayList<>(List.of(21L, 20L, 24L)), 1629L);
        score += longestStreakCharterMealVoucherGalleyRes;
        String viewCharterMealVoucherRadarDispatchRes = VTSCharterMealVoucherMapper.viewCharterMealVoucherRadarDispatch(units * 9L + 37L, units * 8L + 40L);
        notes = notes + ("/" + viewCharterMealVoucherRadarDispatchRes);
        String gradeCharterMealVoucherTaxiRes = VTSCharterMealVoucherPolicy.gradeCharterMealVoucherTaxi(units * 1L + 4L, units * 7L + 8L, units * 9L + 7L);
        notes = notes + ("/" + gradeCharterMealVoucherTaxiRes);
        String auditCharterMealVoucherBoardingRes = VTSCharterMealVoucherAuditHook.auditCharterMealVoucherBoarding("batch", "desk", 2822L, 1903L);
        notes = notes + (";" + auditCharterMealVoucherBoardingRes);
        long envelopeSumCharterMealVoucherTowRes = VTSCharterMealVoucherAdapter.envelopeSumCharterMealVoucherTow(new ArrayList<>(List.of(units * 4L + 24L, units * 6L + 6L, units * 4L + 27L)));
        score += envelopeSumCharterMealVoucherTowRes;
        long stepsPassedCharterMealVoucherRes = VTSCharterMealVoucher.stepsPassedCharterMealVoucher(units * 9L + 28L, new ArrayList<>(List.of(units * 9L + 7L, units * 1L + 9L, units * 3L + 30L, units * 7L + 18L)));
        score += stepsPassedCharterMealVoucherRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterMealVoucherBeltRes = VTSCharterMealVoucherAdapter.decodeCharterMealVoucherBelt("WEATHER");
        score += decodeCharterMealVoucherBeltRes;
        double turnBufferMinCharterMealVoucherDispatchRes = VTSCharterMealVoucherCalc.turnBufferMinCharterMealVoucherDispatch((double) units * 0.8 + 14.3, (double) units * 3.8 + 10.5, (double) units * 1.72 + 11.2, (double) units * 3.29 + 3.5);
        score += (long) turnBufferMinCharterMealVoucherDispatchRes;
        long unmatchedCharterMealVoucherRes = VTSCharterMealVoucher.unmatchedCharterMealVoucher(new ArrayList<>(List.of(78L, 79L, 67L, 1L, 68L)), new ArrayList<>(List.of(59L, 26L, 62L, 17L)), 997L);
        score += unmatchedCharterMealVoucherRes;
        double ancillaryShareCharterMealVoucherTurnRes = VTSCharterMealVoucherCalc.ancillaryShareCharterMealVoucherTurn((double) units * 1.4 + 29.8, (double) units * 0.69 + 29.5);
        score += (long) ancillaryShareCharterMealVoucherTurnRes;
        double delayCompensationCharterMealVoucherGateRes = VTSCharterMealVoucherCalc.delayCompensationCharterMealVoucherGate((double) units * 3.58 + 27.6, (double) units * 2.41 + 23.1, (double) units * 1.77 + 1.0, (double) units * 3.32 + 27.4, (double) units * 1.17 + 1.1);
        score += (long) delayCompensationCharterMealVoucherGateRes;
        long collapseRepeatsCharterMealVoucherTurnRes = VTSCharterMealVoucherJob.collapseRepeatsCharterMealVoucherTurn(new ArrayList<>(List.of(units * 2L + 25L, units * 1L + 4L, units * 7L + 36L)));
        score += collapseRepeatsCharterMealVoucherTurnRes;
        long sampledSumCharterMealVoucherBlockRes = VTSCharterMealVoucherJob.sampledSumCharterMealVoucherBlock(new ArrayList<>(List.of(units * 8L + 37L, units * 8L + 24L, units * 2L + 3L, units * 7L + 14L)));
        score += sampledSumCharterMealVoucherBlockRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterMealVoucherPaxRes = VTSCharterMealVoucherAuditHook.trailCharterMealVoucherPax("desk", "agent", 1620L, 2246L);
        notes = notes + ("," + trailCharterMealVoucherPaxRes);
        long tallyCharterMealVoucherManifestRateRes = VTSCharterMealVoucher.tallyCharterMealVoucherManifestRate(2294L);
        score += tallyCharterMealVoucherManifestRateRes;
        String digestCharterMealVoucherTailRes = VTSCharterMealVoucherMapper.digestCharterMealVoucherTail(units * 5L + 14L, units * 5L + 25L);
        notes = notes + ("," + digestCharterMealVoucherTailRes);
        double tripFuelKgCharterMealVoucherCouponRes = VTSCharterMealVoucherCalc.tripFuelKgCharterMealVoucherCoupon((double) units * 1.61 + 28.3, (double) units * 2.23 + 28.3, (double) units * 3.91 + 3.9, (double) units * 3.6 + 2.2);
        score += (long) tripFuelKgCharterMealVoucherCouponRes;
        long excessCharterMealVoucherUpgradeRes = VTSCharterMealVoucherJob.excessCharterMealVoucherUpgrade(new ArrayList<>(List.of(90L, 20L, 7L, 71L)), 917L);
        score += excessCharterMealVoucherUpgradeRes;
        long missedRunsCharterMealVoucherFuelRes = VTSCharterMealVoucherSchedule.missedRunsCharterMealVoucherFuel(397L, 2718L);
        score += missedRunsCharterMealVoucherFuelRes;
        long steadyBandCharterMealVoucherRes = VTSCharterMealVoucher.steadyBandCharterMealVoucher(units * 4L + 24L, units * 4L + 34L);
        score += steadyBandCharterMealVoucherRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterMealVoucherTurnNotesRes = VTSCharterMealVoucherValidator.vetCharterMealVoucherTurnNotes(1661L, 1126L);
        notes = notes + ("|" + vetCharterMealVoucherTurnNotesRes);
        long weighCharterMealVoucherPriorityRes = VTSCharterMealVoucher.weighCharterMealVoucherPriority(units * 6L + 23L, units * 1L + 22L, units * 6L + 16L, (units % 2L) == 0L);
        score += weighCharterMealVoucherPriorityRes;
        double bagExcessFeeCharterMealVoucherMileageRes = VTSCharterMealVoucherCalc.bagExcessFeeCharterMealVoucherMileage((double) units * 2.4 + 20.1, (double) units * 1.71 + 3.4, (double) units * 3.94 + 2.2, (double) units * 2.33 + 28.5);
        score += (long) bagExcessFeeCharterMealVoucherMileageRes;
        long interpolateCharterMealVoucherRes = VTSCharterMealVoucher.interpolateCharterMealVoucher(units * 1L + 9L);
        score += interpolateCharterMealVoucherRes;
        String viewCharterMealVoucherRadarRes = VTSCharterMealVoucherMapper.viewCharterMealVoucherRadar(units * 9L + 37L, units * 3L + 29L);
        notes = notes + ("," + viewCharterMealVoucherRadarRes);
        double takeoffMassKgCharterMealVoucherBlockRes = VTSCharterMealVoucherCalc.takeoffMassKgCharterMealVoucherBlock((double) units * 2.19 + 23.4, (double) units * 2.66 + 7.2, (double) units * 1.7 + 24.1, (double) units * 3.25 + 21.7);
        score += (long) takeoffMassKgCharterMealVoucherBlockRes;
        long respondCharterMealVoucherFareAmountRes = VTSCharterMealVoucherHandler.respondCharterMealVoucherFareAmount("unknown", units * 4L + 28L, units * 1L + 2L);
        score += respondCharterMealVoucherFareAmountRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterMealVoucherStandRes = VTSCharterMealVoucherSchedule.isDueCharterMealVoucherStand(units * 3L + 11L, units * 1L + 29L, units * 5L + 6L);
        if (isDueCharterMealVoucherStandRes) score += 1L;
        String viewCharterMealVoucherSlotRes = VTSCharterMealVoucherMapper.viewCharterMealVoucherSlot(units * 7L + 29L, units * 4L + 10L);
        notes = notes + ("|" + viewCharterMealVoucherSlotRes);
        String wrapCharterMealVoucherMealRes = VTSCharterMealVoucherAdapter.wrapCharterMealVoucherMeal("CREW", 1605L);
        notes = notes + (";" + wrapCharterMealVoucherMealRes);
        long validateCharterMealVoucherUpliftMaskRes = VTSCharterMealVoucherValidator.validateCharterMealVoucherUpliftMask(1629L, 1754L);
        score += validateCharterMealVoucherUpliftMaskRes;
        String checkCharterMealVoucherTaxiVerdictRes = VTSCharterMealVoucherValidator.checkCharterMealVoucherTaxiVerdict(1560L, 2230L);
        notes = notes + ("|" + checkCharterMealVoucherTaxiVerdictRes);
        long envelopeSumCharterMealVoucherMealMileageRes = VTSCharterMealVoucherAdapter.envelopeSumCharterMealVoucherMealMileage(new ArrayList<>(List.of(units * 8L + 14L, units * 3L + 14L, units * 5L + 8L)));
        score += envelopeSumCharterMealVoucherMealMileageRes;
        long handleCharterMealVoucherSlottingWeightRes = VTSCharterMealVoucherHandler.handleCharterMealVoucherSlottingWeight("tail", units * 2L + 24L, units * 8L + 20L);
        score += handleCharterMealVoucherSlottingWeightRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isEligibleCharterMealVoucherRes = VTSCharterMealVoucher.isEligibleCharterMealVoucher(units * 5L + 28L, units * 6L + 26L, units * 6L + 21L);
        if (isEligibleCharterMealVoucherRes) score += 2L;
        String classifyCharterMealVoucherSlottingRes = VTSCharterMealVoucherPolicy.classifyCharterMealVoucherSlotting(2793L, 58L, 1344L);
        notes = notes + ("/" + classifyCharterMealVoucherSlottingRes);
        long validateCharterMealVoucherManifestErrorsRes = VTSCharterMealVoucherValidator.validateCharterMealVoucherManifestErrors(1598L, 811L);
        score += validateCharterMealVoucherManifestErrorsRes;
        long ageCharterMealVoucherRes = VTSCharterMealVoucher.ageCharterMealVoucher(units * 5L + 16L, units * 9L + 23L);
        score += ageCharterMealVoucherRes;
        List<Long> tallyBandsCharterMealVoucherKioskRes = VTSCharterMealVoucherJob.tallyBandsCharterMealVoucherKiosk(new ArrayList<>(List.of(units * 1L + 26L, units * 9L + 18L, units * 3L + 1L, units * 1L + 27L)));
        score += tallyBandsCharterMealVoucherKioskRes.size();
        long approvalForCharterMealVoucherRes = VTSCharterMealVoucher.approvalForCharterMealVoucher(2305L, 1228L);
        score += approvalForCharterMealVoucherRes;
        String wrapCharterMealVoucherSlotRes = VTSCharterMealVoucherAdapter.wrapCharterMealVoucherSlot("??", 1887L);
        notes = notes + (";" + wrapCharterMealVoucherSlotRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterMealVoucherApronRes = VTSCharterMealVoucherJob.longestStreakCharterMealVoucherApron(new ArrayList<>(List.of(85L, 6L, 45L, 19L)), 276L);
        score += longestStreakCharterMealVoucherApronRes;
        String decideCharterMealVoucherDeiceScoreRes = VTSCharterMealVoucherPolicy.decideCharterMealVoucherDeiceScore(units * 4L + 34L, units * 7L + 12L, units * 3L + 25L);
        notes = notes + (";" + decideCharterMealVoucherDeiceScoreRes);
        long compoundCharterMealVoucherPenaltyRes = VTSCharterMealVoucher.compoundCharterMealVoucherPenalty(units * 5L + 14L, units * 6L + 34L);
        score += compoundCharterMealVoucherPenaltyRes;
        long spreadOfCharterMealVoucherTowRes = VTSCharterMealVoucherJob.spreadOfCharterMealVoucherTow(new ArrayList<>(List.of(units * 3L + 26L, units * 4L + 32L, units * 8L + 39L, units * 6L + 11L, units * 3L + 5L)));
        score += spreadOfCharterMealVoucherTowRes;
        String stampCharterMealVoucherCrewRes = VTSCharterMealVoucherAuditHook.stampCharterMealVoucherCrew("agent", "agent", 2345L, 818L);
        notes = notes + ("," + stampCharterMealVoucherCrewRes);
        String severityCharterMealVoucherBlockRes = VTSCharterMealVoucherAuditHook.severityCharterMealVoucherBlock(caseId + "-d", units * 5L + 29L, units * 6L + 31L);
        notes = notes + ("," + severityCharterMealVoucherBlockRes);
        String decideCharterMealVoucherDispatchRes = VTSCharterMealVoucherPolicy.decideCharterMealVoucherDispatch(units * 5L + 10L, units * 1L + 7L, units * 5L + 22L);
        notes = notes + ("/" + decideCharterMealVoucherDispatchRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCharterMealVoucherFuelRes = VTSCharterMealVoucherHandler.handleCharterMealVoucherFuel("unknown", units * 9L + 3L);
        notes = notes + ("/" + handleCharterMealVoucherFuelRes);
        String decideCharterMealVoucherTaxiTreeRes = VTSCharterMealVoucherPolicy.decideCharterMealVoucherTaxiTree(625L, 957L, 546L);
        notes = notes + ("," + decideCharterMealVoucherTaxiTreeRes);
        long backoffCharterMealVoucherRes = VTSCharterMealVoucher.backoffCharterMealVoucher(2364L, 2842L, 2279L);
        score += backoffCharterMealVoucherRes;
        boolean isDueCharterMealVoucherUpgradeRes = VTSCharterMealVoucherSchedule.isDueCharterMealVoucherUpgrade(2428L, 2629L, 1190L);
        if (isDueCharterMealVoucherUpgradeRes) score += 2L;
        String negotiateCharterMealVoucherDispatchRes = VTSCharterMealVoucherAdapter.negotiateCharterMealVoucherDispatch(838L, "PAX");
        notes = notes + (";" + negotiateCharterMealVoucherDispatchRes);
        long nextOpenDayCharterMealVoucherCouponRes = VTSCharterMealVoucherSchedule.nextOpenDayCharterMealVoucherCoupon(1369L, new ArrayList<>(List.of(86L, 62L, 28L, 53L, 49L)));
        score += nextOpenDayCharterMealVoucherCouponRes;
        String judgeCharterMealVoucherDispatchMemberRes = VTSCharterMealVoucherPolicy.judgeCharterMealVoucherDispatchMember(150L, 2480L, false);
        notes = notes + ("|" + judgeCharterMealVoucherDispatchMemberRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterMealVoucherRes = VTSCharterMealVoucher.parityCharterMealVoucher(675L);
        score += parityCharterMealVoucherRes;
        double yieldPerMileCharterMealVoucherManifestRes = VTSCharterMealVoucherCalc.yieldPerMileCharterMealVoucherManifest((double) units * 2.21 + 11.2, (double) units * 2.07 + 28.4);
        score += (long) yieldPerMileCharterMealVoucherManifestRes;
        long nextRunCharterMealVoucherUpgradeRes = VTSCharterMealVoucherSchedule.nextRunCharterMealVoucherUpgrade(664L);
        score += nextRunCharterMealVoucherUpgradeRes;
        boolean checkCharterMealVoucherFareOkRes = VTSCharterMealVoucherValidator.checkCharterMealVoucherFareOk(units * 8L + 19L, units * 2L + 3L);
        if (checkCharterMealVoucherFareOkRes) score += 3L;
        long checkCharterMealVoucherCouponMaskRes = VTSCharterMealVoucherValidator.checkCharterMealVoucherCouponMask(units * 7L + 2L, units * 8L + 8L);
        score += checkCharterMealVoucherCouponMaskRes;
        double loadFactorPctCharterMealVoucherDeiceRes = VTSCharterMealVoucherCalc.loadFactorPctCharterMealVoucherDeice((double) units * 0.58 + 9.3, (double) units * 2.69 + 16.1);
        score += (long) loadFactorPctCharterMealVoucherDeiceRes;
        String summaryCharterMealVoucherMealRes = VTSCharterMealVoucherMapper.summaryCharterMealVoucherMeal(units * 5L + 39L, units * 5L + 13L);
        notes = notes + ("|" + summaryCharterMealVoucherMealRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterMealVoucherApronRes = VTSCharterMealVoucherJob.collapseRepeatsCharterMealVoucherApron(new ArrayList<>(List.of(units * 2L + 24L, units * 1L + 17L, units * 8L + 7L, units * 8L + 21L, units * 9L + 16L)));
        score += collapseRepeatsCharterMealVoucherApronRes;
        String summaryCharterMealVoucherBlockRes = VTSCharterMealVoucherMapper.summaryCharterMealVoucherBlock(units * 9L + 33L, units * 6L + 21L);
        notes = notes + ("," + summaryCharterMealVoucherBlockRes);
        String severityCharterMealVoucherTowRes = VTSCharterMealVoucherAuditHook.severityCharterMealVoucherTow(caseId + "-c", units * 1L + 29L, units * 9L + 13L);
        notes = notes + (";" + severityCharterMealVoucherTowRes);
        List<Long> chunkByLoadCharterMealVoucherDispatchRes = VTSCharterMealVoucherJob.chunkByLoadCharterMealVoucherDispatch(new ArrayList<>(List.of(units * 9L + 31L, units * 9L + 20L, units * 5L + 3L)), units * 6L + 11L);
        score += chunkByLoadCharterMealVoucherDispatchRes.size();
        List<Long> tallyBandsCharterMealVoucherTailRes = VTSCharterMealVoucherJob.tallyBandsCharterMealVoucherTail(new ArrayList<>(List.of(units * 8L + 14L, units * 5L + 3L, units * 2L + 9L)));
        score += tallyBandsCharterMealVoucherTailRes.size();
        long delayCharterMealVoucherRetryRes = VTSCharterMealVoucher.delayCharterMealVoucherRetry(888L, 387L, 2450L);
        score += delayCharterMealVoucherRetryRes;
        double loadFactorPctCharterMealVoucherRerouteRes = VTSCharterMealVoucherCalc.loadFactorPctCharterMealVoucherReroute((double) units * 1.56 + 19.7, (double) units * 2.16 + 19.0);
        score += (long) loadFactorPctCharterMealVoucherRerouteRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterMealVoucherRampRes = VTSCharterMealVoucherAuditHook.checkpointCharterMealVoucherRamp("ops", 1698L);
        notes = notes + ("|" + checkpointCharterMealVoucherRampRes);
        double ancillaryShareCharterMealVoucherCabinRes = VTSCharterMealVoucherCalc.ancillaryShareCharterMealVoucherCabin((double) units * 3.92 + 29.6, (double) units * 2.76 + 24.9);
        score += (long) ancillaryShareCharterMealVoucherCabinRes;
        String encodeCharterMealVoucherDispatchRes = VTSCharterMealVoucherAdapter.encodeCharterMealVoucherDispatch(2644L);
        notes = notes + ("," + encodeCharterMealVoucherDispatchRes);
        long dominantCharterMealVoucherLineRes = VTSCharterMealVoucher.dominantCharterMealVoucherLine(new ArrayList<>(List.of(units * 1L + 16L, units * 9L + 19L, units * 5L + 22L, units * 1L + 35L, units * 2L + 12L)), new ArrayList<>(List.of(units * 1L + 9L, units * 3L + 12L, units * 4L + 22L, units * 1L + 9L)));
        score += dominantCharterMealVoucherLineRes;
        long missedRunsCharterMealVoucherUpgradeRes = VTSCharterMealVoucherSchedule.missedRunsCharterMealVoucherUpgrade(units * 3L + 26L, units * 9L + 5L);
        score += missedRunsCharterMealVoucherUpgradeRes;
        double tripFuelKgCharterMealVoucherGalleyRes = VTSCharterMealVoucherCalc.tripFuelKgCharterMealVoucherGalley((double) units * 1.99 + 26.7, (double) units * 3.53 + 4.4, (double) units * 2.86 + 12.8, (double) units * 1.56 + 18.0);
        score += (long) tripFuelKgCharterMealVoucherGalleyRes;
        long overflowCostCharterMealVoucherRes = VTSCharterMealVoucher.overflowCostCharterMealVoucher(units * 1L + 33L, units * 5L + 1L);
        score += overflowCostCharterMealVoucherRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterMealVoucher review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterMealVoucherTailRes = VTSCharterMealVoucherMapper.viewCharterMealVoucherTail(units * 5L + 12L, units * 9L + 14L);
        notes = notes + ("|" + viewCharterMealVoucherTailRes);
        String viewCharterMealVoucherConnectRes = VTSCharterMealVoucherMapper.viewCharterMealVoucherConnect(units * 2L + 29L, units * 6L + 34L);
        notes = notes + ("|" + viewCharterMealVoucherConnectRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterMealVoucher(String caseId, long units) {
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
