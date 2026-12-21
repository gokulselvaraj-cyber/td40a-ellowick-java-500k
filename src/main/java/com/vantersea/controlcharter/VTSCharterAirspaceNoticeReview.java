package com.vantersea.controlcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterAirspaceNotice: runs every rule and layer of the entity in steps. */
public final class VTSCharterAirspaceNoticeReview {
    private VTSCharterAirspaceNoticeReview() {}

    // CharterAirspaceNotice review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterAirspaceNoticeApronRes = VTSCharterAirspaceNoticeCalc.yieldPerMileCharterAirspaceNoticeApron((double) units * 3.76 + 22.8, (double) units * 1.08 + 13.7);
        score += (long) yieldPerMileCharterAirspaceNoticeApronRes;
        String screenCharterAirspaceNoticeFuelVerdictRes = VTSCharterAirspaceNoticeValidator.screenCharterAirspaceNoticeFuelVerdict(268L, 398L);
        notes = notes + ("," + screenCharterAirspaceNoticeFuelVerdictRes);
        String wrapCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeAdapter.wrapCharterAirspaceNoticeGate("BOARDING", units * 9L + 7L);
        notes = notes + ("/" + wrapCharterAirspaceNoticeGateRes);
        double reserveFuelKgCharterAirspaceNoticeBoardingRes = VTSCharterAirspaceNoticeCalc.reserveFuelKgCharterAirspaceNoticeBoarding((double) units * 2.35 + 4.3, (double) units * 3.63 + 21.1, (double) units * 1.78 + 9.9);
        score += (long) reserveFuelKgCharterAirspaceNoticeBoardingRes;
        long collapseRepeatsCharterAirspaceNoticeFareRes = VTSCharterAirspaceNoticeJob.collapseRepeatsCharterAirspaceNoticeFare(new ArrayList<>(List.of(units * 5L + 24L, units * 2L + 23L, units * 7L + 37L, units * 4L + 4L, units * 6L + 21L)));
        score += collapseRepeatsCharterAirspaceNoticeFareRes;
        String calendarCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.calendarCharterAirspaceNotice(units * 7L + 12L, units * 5L + 39L);
        notes = notes + ("," + calendarCharterAirspaceNoticeRes);
        long sampledSumCharterAirspaceNoticeSectorRes = VTSCharterAirspaceNoticeJob.sampledSumCharterAirspaceNoticeSector(new ArrayList<>(List.of(units * 1L + 38L, units * 9L + 13L, units * 8L + 37L, units * 8L + 13L, units * 1L + 6L)));
        score += sampledSumCharterAirspaceNoticeSectorRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterAirspaceNoticeWeatherRes = VTSCharterAirspaceNoticeCalc.ancillaryShareCharterAirspaceNoticeWeather((double) units * 1.68 + 16.9, (double) units * 3.25 + 2.5);
        score += (long) ancillaryShareCharterAirspaceNoticeWeatherRes;
        long decodeCharterAirspaceNoticeCargoRes = VTSCharterAirspaceNoticeAdapter.decodeCharterAirspaceNoticeCargo("DEICE");
        score += decodeCharterAirspaceNoticeCargoRes;
        long scoreCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.scoreCharterAirspaceNotice(units * 8L + 38L, units * 2L + 26L, units * 6L + 30L, (units % 2L) == 1L);
        score += scoreCharterAirspaceNoticeRes;
        String encodeCharterAirspaceNoticeLoungeRes = VTSCharterAirspaceNoticeAdapter.encodeCharterAirspaceNoticeLounge(units * 4L + 16L);
        notes = notes + ("/" + encodeCharterAirspaceNoticeLoungeRes);
        String gradeCharterAirspaceNoticeConnectMemberRes = VTSCharterAirspaceNoticePolicy.gradeCharterAirspaceNoticeConnectMember(units * 3L + 2L, units * 4L + 28L, (units % 2L) == 0L);
        notes = notes + (";" + gradeCharterAirspaceNoticeConnectMemberRes);
        String reactCharterAirspaceNoticeRerouteRes = VTSCharterAirspaceNoticeHandler.reactCharterAirspaceNoticeReroute("upgrade", units * 1L + 37L);
        notes = notes + ("," + reactCharterAirspaceNoticeRerouteRes);
        long priceCharterAirspaceNoticeCrewFactorRes = VTSCharterAirspaceNotice.priceCharterAirspaceNoticeCrewFactor(units * 1L + 30L);
        score += priceCharterAirspaceNoticeCrewFactorRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterAirspaceNoticeGalleyFuelRes = VTSCharterAirspaceNoticeAuditHook.trailCharterAirspaceNoticeGalleyFuel("ops", "agent", 2917L, 61L);
        notes = notes + ("|" + trailCharterAirspaceNoticeGalleyFuelRes);
        String snapshotCharterAirspaceNoticeGalleyRes = VTSCharterAirspaceNoticeMapper.snapshotCharterAirspaceNoticeGalley(units * 8L + 36L, "A1");
        notes = notes + (";" + snapshotCharterAirspaceNoticeGalleyRes);
        boolean isDueCharterAirspaceNoticeCargoRes = VTSCharterAirspaceNoticeSchedule.isDueCharterAirspaceNoticeCargo(units * 4L + 36L, units * 4L + 17L, units * 9L + 8L);
        if (isDueCharterAirspaceNoticeCargoRes) score += 3L;
        long batchCountCharterAirspaceNoticeSlottingRes = VTSCharterAirspaceNoticeJob.batchCountCharterAirspaceNoticeSlotting(new ArrayList<>(List.of(49L, 8L, 4L, 81L)), 2937L);
        score += batchCountCharterAirspaceNoticeSlottingRes;
        String classifyCharterAirspaceNoticePaxMemberRes = VTSCharterAirspaceNoticePolicy.classifyCharterAirspaceNoticePaxMember(2078L, 153L, true);
        notes = notes + ("|" + classifyCharterAirspaceNoticePaxMemberRes);
        long steppedPenaltyCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.steppedPenaltyCharterAirspaceNotice(2892L, 2436L);
        score += steppedPenaltyCharterAirspaceNoticeRes;
        String handleCharterAirspaceNoticeUpgradeStrictRes = VTSCharterAirspaceNoticeHandler.handleCharterAirspaceNoticeUpgradeStrict("ignore", 1808L, 11L);
        notes = notes + ("/" + handleCharterAirspaceNoticeUpgradeStrictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterAirspaceNoticePriorityRes = VTSCharterAirspaceNotice.weighCharterAirspaceNoticePriority(65L, 2443L, 1197L, true);
        score += weighCharterAirspaceNoticePriorityRes;
        double ancillaryShareCharterAirspaceNoticeSlottingRes = VTSCharterAirspaceNoticeCalc.ancillaryShareCharterAirspaceNoticeSlotting((double) units * 3.42 + 1.1, (double) units * 3.87 + 2.8);
        score += (long) ancillaryShareCharterAirspaceNoticeSlottingRes;
        long collapseRepeatsCharterAirspaceNoticeFuelRes = VTSCharterAirspaceNoticeJob.collapseRepeatsCharterAirspaceNoticeFuel(new ArrayList<>(List.of(units * 4L + 26L, units * 5L + 26L, units * 7L + 13L)));
        score += collapseRepeatsCharterAirspaceNoticeFuelRes;
        String wrapCharterAirspaceNoticeCouponRes = VTSCharterAirspaceNoticeAdapter.wrapCharterAirspaceNoticeCoupon("TAXI", 2628L);
        notes = notes + ("," + wrapCharterAirspaceNoticeCouponRes);
        String summaryCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeMapper.summaryCharterAirspaceNoticeGate("", units * 3L + 7L);
        notes = notes + ("/" + summaryCharterAirspaceNoticeGateRes);
        String labelCharterAirspaceNoticeTaxiRes = VTSCharterAirspaceNoticeMapper.labelCharterAirspaceNoticeTaxi("A1", units * 8L + 27L);
        notes = notes + ("|" + labelCharterAirspaceNoticeTaxiRes);
        long spreadOfCharterAirspaceNoticeSectorRes = VTSCharterAirspaceNoticeJob.spreadOfCharterAirspaceNoticeSector(new ArrayList<>(List.of(units * 6L + 3L, units * 9L + 22L, units * 7L + 8L)));
        score += spreadOfCharterAirspaceNoticeSectorRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterAirspaceNoticeHangarRes = VTSCharterAirspaceNoticeCalc.delayCompensationCharterAirspaceNoticeHangar((double) units * 0.78 + 20.3, (double) units * 3.6 + 9.6, (double) units * 1.85 + 13.8, (double) units * 3.14 + 14.7, (double) units * 0.77 + 27.8);
        score += (long) delayCompensationCharterAirspaceNoticeHangarRes;
        double delayCompensationCharterAirspaceNoticeTailRes = VTSCharterAirspaceNoticeCalc.delayCompensationCharterAirspaceNoticeTail((double) units * 3.99 + 18.6, (double) units * 1.8 + 25.7, (double) units * 3.02 + 8.1, (double) units * 0.51 + 17.0, (double) units * 3.48 + 18.6);
        score += (long) delayCompensationCharterAirspaceNoticeTailRes;
        String rateCharterAirspaceNoticeSectorScoreRes = VTSCharterAirspaceNoticePolicy.rateCharterAirspaceNoticeSectorScore(2549L, 1772L, 2999L);
        notes = notes + ("," + rateCharterAirspaceNoticeSectorScoreRes);
        String labelCharterAirspaceNoticeLoungeRes = VTSCharterAirspaceNoticeMapper.labelCharterAirspaceNoticeLounge(units * 8L + 35L, "");
        notes = notes + ("," + labelCharterAirspaceNoticeLoungeRes);
        List<Long> chunkByLoadCharterAirspaceNoticeSectorRes = VTSCharterAirspaceNoticeJob.chunkByLoadCharterAirspaceNoticeSector(new ArrayList<>(List.of(units * 2L + 35L, units * 4L + 36L, units * 1L + 40L, units * 8L + 10L, units * 9L + 2L)), units * 4L + 37L);
        score += chunkByLoadCharterAirspaceNoticeSectorRes.size();
        List<Long> chunkByLoadCharterAirspaceNoticeBlockRes = VTSCharterAirspaceNoticeJob.chunkByLoadCharterAirspaceNoticeBlock(new ArrayList<>(List.of(units * 2L + 30L, units * 7L + 12L, units * 6L + 32L, units * 4L + 35L)), units * 9L + 13L);
        score += chunkByLoadCharterAirspaceNoticeBlockRes.size();
        String screenCharterAirspaceNoticeTowNotesRes = VTSCharterAirspaceNoticeValidator.screenCharterAirspaceNoticeTowNotes(2519L, 122L);
        notes = notes + ("/" + screenCharterAirspaceNoticeTowNotesRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterAirspaceNoticeManifestRes = VTSCharterAirspaceNoticeAuditHook.stampCharterAirspaceNoticeManifest(caseId + "-b", caseId + "-c", units * 7L + 30L, units * 6L + 21L);
        notes = notes + ("," + stampCharterAirspaceNoticeManifestRes);
        String judgeCharterAirspaceNoticeTurnRes = VTSCharterAirspaceNoticePolicy.judgeCharterAirspaceNoticeTurn(286L, 1990L, 1464L);
        notes = notes + ("|" + judgeCharterAirspaceNoticeTurnRes);
        long splitCharterAirspaceNoticeCreditRes = VTSCharterAirspaceNotice.splitCharterAirspaceNoticeCredit(2286L, 253L, 39L);
        score += splitCharterAirspaceNoticeCreditRes;
        long checkCharterAirspaceNoticeBeltErrorsRes = VTSCharterAirspaceNoticeValidator.checkCharterAirspaceNoticeBeltErrors(units * 8L + 12L, units * 7L + 37L);
        score += checkCharterAirspaceNoticeBeltErrorsRes;
        long cappedAverageCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.cappedAverageCharterAirspaceNotice(new ArrayList<>(List.of(70L, 89L, 88L, 18L)), new ArrayList<>(List.of(7L, 52L, 81L, 53L, 58L)));
        score += cappedAverageCharterAirspaceNoticeRes;
        String viewCharterAirspaceNoticeUpliftRes = VTSCharterAirspaceNoticeMapper.viewCharterAirspaceNoticeUplift(units * 3L + 8L, "");
        notes = notes + ("/" + viewCharterAirspaceNoticeUpliftRes);
        String wrapCharterAirspaceNoticeManifestRes = VTSCharterAirspaceNoticeAdapter.wrapCharterAirspaceNoticeManifest("SLOT", units * 4L + 7L);
        notes = notes + (";" + wrapCharterAirspaceNoticeManifestRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterAirspaceNoticeBlockRes = VTSCharterAirspaceNoticeJob.batchCountCharterAirspaceNoticeBlock(new ArrayList<>(List.of(86L, 37L, 16L, 79L, 7L)), 865L);
        score += batchCountCharterAirspaceNoticeBlockRes;
        long overflowCostCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.overflowCostCharterAirspaceNotice(2555L, 2527L);
        score += overflowCostCharterAirspaceNoticeRes;
        boolean enforceCharterAirspaceNoticeLimitRes = VTSCharterAirspaceNotice.enforceCharterAirspaceNoticeLimit(58.5, 30.6, 37.5);
        if (enforceCharterAirspaceNoticeLimitRes) score += 6L;
        long missedRunsCharterAirspaceNoticeTaxiRes = VTSCharterAirspaceNoticeSchedule.missedRunsCharterAirspaceNoticeTaxi(2541L, 574L);
        score += missedRunsCharterAirspaceNoticeTaxiRes;
        String stampCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.stampCharterAirspaceNotice("agent", "agent", 2707L, 992L);
        notes = notes + ("," + stampCharterAirspaceNoticeRes);
        long freeUnitCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.freeUnitCharterAirspaceNotice(units * 9L + 25L, units * 7L + 29L);
        score += freeUnitCharterAirspaceNoticeRes;
        String encodeCharterAirspaceNoticeRerouteRes = VTSCharterAirspaceNoticeAdapter.encodeCharterAirspaceNoticeReroute(2567L);
        notes = notes + (";" + encodeCharterAirspaceNoticeRerouteRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCharterAirspaceNoticeReferenceRes = VTSCharterAirspaceNotice.luhnCharterAirspaceNoticeReference(2930L);
        score += luhnCharterAirspaceNoticeReferenceRes;
        long backoffCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.backoffCharterAirspaceNotice(units * 5L + 19L, units * 7L + 6L, units * 9L + 8L);
        score += backoffCharterAirspaceNoticeRes;
        long envelopeSumCharterAirspaceNoticeRampRes = VTSCharterAirspaceNoticeAdapter.envelopeSumCharterAirspaceNoticeRamp(new ArrayList<>(List.of(units * 9L + 35L, units * 3L + 22L, units * 8L + 26L)));
        score += envelopeSumCharterAirspaceNoticeRampRes;
        String rateCharterAirspaceNoticeDispatchMemberRes = VTSCharterAirspaceNoticePolicy.rateCharterAirspaceNoticeDispatchMember(units * 9L + 38L, units * 2L + 4L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterAirspaceNoticeDispatchMemberRes);
        long envelopeSumCharterAirspaceNoticeSlottingRes = VTSCharterAirspaceNoticeAdapter.envelopeSumCharterAirspaceNoticeSlotting(new ArrayList<>(List.of(units * 7L + 20L, units * 6L + 11L, units * 8L + 27L, units * 6L + 20L, units * 3L + 3L)));
        score += envelopeSumCharterAirspaceNoticeSlottingRes;
        boolean withinLimitCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.withinLimitCharterAirspaceNotice((double) units * 1.85 + 2.5, (double) units * 2.12 + 4.2, (double) units * 1.47 + 21.3);
        if (withinLimitCharterAirspaceNoticeRes) score += 1L;
        double reserveFuelKgCharterAirspaceNoticeWeatherRes = VTSCharterAirspaceNoticeCalc.reserveFuelKgCharterAirspaceNoticeWeather((double) units * 2.97 + 1.9, (double) units * 0.88 + 25.6, (double) units * 3.55 + 2.4);
        score += (long) reserveFuelKgCharterAirspaceNoticeWeatherRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterAirspaceNoticeGateNotesRes = VTSCharterAirspaceNoticeValidator.checkCharterAirspaceNoticeGateNotes(544L, 2915L);
        notes = notes + ("|" + checkCharterAirspaceNoticeGateNotesRes);
        String snapshotCharterAirspaceNoticeSlotRes = VTSCharterAirspaceNoticeMapper.snapshotCharterAirspaceNoticeSlot("A1", units * 4L + 7L);
        notes = notes + ("|" + snapshotCharterAirspaceNoticeSlotRes);
        double deiceFluidLitresCharterAirspaceNoticeHoldRes = VTSCharterAirspaceNoticeCalc.deiceFluidLitresCharterAirspaceNoticeHold((double) units * 1.1 + 24.2, (double) units * 2.39 + 3.8, (double) units * 2.95 + 17.8);
        score += (long) deiceFluidLitresCharterAirspaceNoticeHoldRes;
        long nextOpenDayCharterAirspaceNoticeUpliftRes = VTSCharterAirspaceNoticeSchedule.nextOpenDayCharterAirspaceNoticeUplift(1309L, new ArrayList<>(List.of(11L, 4L, 76L, 58L, 47L)));
        score += nextOpenDayCharterAirspaceNoticeUpliftRes;
        String trailCharterAirspaceNoticeDeiceRes = VTSCharterAirspaceNoticeAuditHook.trailCharterAirspaceNoticeDeice("batch", "batch", 334L, 1032L);
        notes = notes + (";" + trailCharterAirspaceNoticeDeiceRes);
        List<Long> apportionCharterAirspaceNoticeLinesRes = VTSCharterAirspaceNotice.apportionCharterAirspaceNoticeLines(251L, new ArrayList<>(List.of(41L, 73L, 6L, 20L, 70L)));
        score += apportionCharterAirspaceNoticeLinesRes.size();
        long averageCharterAirspaceNoticeWeightedRes = VTSCharterAirspaceNotice.averageCharterAirspaceNoticeWeighted(new ArrayList<>(List.of(61L, 79L, 62L)), new ArrayList<>(List.of(54L, 53L, 90L, 57L, 54L)));
        score += averageCharterAirspaceNoticeWeightedRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterAirspaceNoticeDispatchLadderRes = VTSCharterAirspaceNoticePolicy.classifyCharterAirspaceNoticeDispatchLadder(units * 3L + 8L, units * 6L + 37L);
        notes = notes + ("|" + classifyCharterAirspaceNoticeDispatchLadderRes);
        long parityCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.parityCharterAirspaceNotice(1951L);
        score += parityCharterAirspaceNoticeRes;
        String stampCharterAirspaceNoticeConnectRes = VTSCharterAirspaceNoticeAuditHook.stampCharterAirspaceNoticeConnect("batch", "agent", 347L, 472L);
        notes = notes + ("," + stampCharterAirspaceNoticeConnectRes);
        long excessCharterAirspaceNoticeSlotRes = VTSCharterAirspaceNoticeJob.excessCharterAirspaceNoticeSlot(new ArrayList<>(List.of(84L, 84L, 61L, 3L, 59L)), 2631L);
        score += excessCharterAirspaceNoticeSlotRes;
        boolean inspectCharterAirspaceNoticeBeltOkRes = VTSCharterAirspaceNoticeValidator.inspectCharterAirspaceNoticeBeltOk(1865L, 869L);
        if (inspectCharterAirspaceNoticeBeltOkRes) score += 1L;
        String reactCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeHandler.reactCharterAirspaceNoticeGate("unknown", units * 3L + 6L);
        notes = notes + ("/" + reactCharterAirspaceNoticeGateRes);
        String routeCharterAirspaceNoticeBeltScoreRes = VTSCharterAirspaceNoticePolicy.routeCharterAirspaceNoticeBeltScore(units * 3L + 40L, units * 2L + 4L, units * 1L + 2L);
        notes = notes + ("," + routeCharterAirspaceNoticeBeltScoreRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.hysteresisCharterAirspaceNotice(2274L, "ops");
        notes = notes + ("|" + hysteresisCharterAirspaceNoticeRes);
        String negotiateCharterAirspaceNoticeLoadPushbackRes = VTSCharterAirspaceNoticeAdapter.negotiateCharterAirspaceNoticeLoadPushback(133L, "FUEL");
        notes = notes + ("|" + negotiateCharterAirspaceNoticeLoadPushbackRes);
        String inspectCharterAirspaceNoticeWeatherNotesRes = VTSCharterAirspaceNoticeValidator.inspectCharterAirspaceNoticeWeatherNotes(2231L, 832L);
        notes = notes + ("|" + inspectCharterAirspaceNoticeWeatherNotesRes);
        boolean isDueCharterAirspaceNoticeSlottingRes = VTSCharterAirspaceNoticeSchedule.isDueCharterAirspaceNoticeSlotting(542L, 1144L, 381L);
        if (isDueCharterAirspaceNoticeSlottingRes) score += 9L;
        long bestOfferCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.bestOfferCharterAirspaceNotice(units * 2L + 36L, units * 7L + 37L, (units % 2L) == 1L);
        score += bestOfferCharterAirspaceNoticeRes;
        long decayedCharterAirspaceNoticeBalanceRes = VTSCharterAirspaceNotice.decayedCharterAirspaceNoticeBalance(2953L, 424L);
        score += decayedCharterAirspaceNoticeBalanceRes;
        long runningBalanceCharterAirspaceNoticeBeltRes = VTSCharterAirspaceNoticeJob.runningBalanceCharterAirspaceNoticeBelt(new ArrayList<>(List.of(87L, 29L, 23L, 75L)), 219L);
        score += runningBalanceCharterAirspaceNoticeBeltRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long staggerCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.staggerCharterAirspaceNotice(units * 6L + 8L, units * 2L + 37L, units * 8L + 11L);
        score += staggerCharterAirspaceNoticeRes;
        long nextRunCharterAirspaceNoticeHangarRes = VTSCharterAirspaceNoticeSchedule.nextRunCharterAirspaceNoticeHangar(units * 3L + 7L);
        score += nextRunCharterAirspaceNoticeHangarRes;
        long handleCharterAirspaceNoticeApronAmountRes = VTSCharterAirspaceNoticeHandler.handleCharterAirspaceNoticeApronAmount("expire", units * 9L + 15L, units * 2L + 7L);
        score += handleCharterAirspaceNoticeApronAmountRes;
        double takeoffMassKgCharterAirspaceNoticePaxRes = VTSCharterAirspaceNoticeCalc.takeoffMassKgCharterAirspaceNoticePax((double) units * 2.73 + 6.4, (double) units * 2.3 + 6.4, (double) units * 0.6 + 21.4, (double) units * 1.44 + 5.6);
        score += (long) takeoffMassKgCharterAirspaceNoticePaxRes;
        long collapseRepeatsCharterAirspaceNoticeTailRes = VTSCharterAirspaceNoticeJob.collapseRepeatsCharterAirspaceNoticeTail(new ArrayList<>(List.of(units * 5L + 15L, units * 9L + 19L, units * 4L + 39L, units * 7L + 35L, units * 7L + 6L)));
        score += collapseRepeatsCharterAirspaceNoticeTailRes;
        String windowForCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.windowForCharterAirspaceNotice(362L, 3L);
        notes = notes + (";" + windowForCharterAirspaceNoticeRes);
        long envelopeSumCharterAirspaceNoticeMileageRes = VTSCharterAirspaceNoticeAdapter.envelopeSumCharterAirspaceNoticeMileage(new ArrayList<>(List.of(units * 3L + 13L, units * 6L + 27L, units * 5L + 9L)));
        score += envelopeSumCharterAirspaceNoticeMileageRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.escalateCharterAirspaceNotice(1622L, 1308L);
        score += escalateCharterAirspaceNoticeRes;
        String windowNowCharterAirspaceNoticeBeltRes = VTSCharterAirspaceNoticeSchedule.windowNowCharterAirspaceNoticeBelt(units * 8L + 37L, units * 7L + 8L);
        notes = notes + ("|" + windowNowCharterAirspaceNoticeBeltRes);
        String routeCharterAirspaceNoticeCrewScoreRes = VTSCharterAirspaceNoticePolicy.routeCharterAirspaceNoticeCrewScore(682L, 2727L, 48L);
        notes = notes + ("|" + routeCharterAirspaceNoticeCrewScoreRes);
        double loadFactorPctCharterAirspaceNoticeUpliftRes = VTSCharterAirspaceNoticeCalc.loadFactorPctCharterAirspaceNoticeUplift((double) units * 0.66 + 3.4, (double) units * 1.53 + 3.1);
        score += (long) loadFactorPctCharterAirspaceNoticeUpliftRes;
        String encodeCharterAirspaceNoticeDispatchRes = VTSCharterAirspaceNoticeAdapter.encodeCharterAirspaceNoticeDispatch(1984L);
        notes = notes + ("," + encodeCharterAirspaceNoticeDispatchRes);
        String classifyCharterAirspaceNoticeCouponScoreRes = VTSCharterAirspaceNoticePolicy.classifyCharterAirspaceNoticeCouponScore(units * 2L + 11L, units * 3L + 27L, units * 6L + 15L);
        notes = notes + ("|" + classifyCharterAirspaceNoticeCouponScoreRes);
        String judgeCharterAirspaceNoticeStandRes = VTSCharterAirspaceNoticePolicy.judgeCharterAirspaceNoticeStand(units * 1L + 17L, units * 5L + 21L, units * 6L + 40L);
        notes = notes + ("|" + judgeCharterAirspaceNoticeStandRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterAirspaceNoticeGateMaskRes = VTSCharterAirspaceNoticeValidator.inspectCharterAirspaceNoticeGateMask(2376L, 1338L);
        score += inspectCharterAirspaceNoticeGateMaskRes;
        long grantCharterAirspaceNoticeWithinRes = VTSCharterAirspaceNotice.grantCharterAirspaceNoticeWithin(2974L, 1047L, 629L);
        score += grantCharterAirspaceNoticeWithinRes;
        long nextRunCharterAirspaceNoticeCargoRes = VTSCharterAirspaceNoticeSchedule.nextRunCharterAirspaceNoticeCargo(units * 7L + 7L);
        score += nextRunCharterAirspaceNoticeCargoRes;
        long nextRunCharterAirspaceNoticeRerouteRes = VTSCharterAirspaceNoticeSchedule.nextRunCharterAirspaceNoticeReroute(units * 8L + 31L);
        score += nextRunCharterAirspaceNoticeRerouteRes;
        long locateCharterAirspaceNoticeTwinRes = VTSCharterAirspaceNotice.locateCharterAirspaceNoticeTwin(new ArrayList<>(List.of(20L, 79L, 2L, 34L, 73L)), 214L, 1363L);
        score += locateCharterAirspaceNoticeTwinRes;
        String validateCharterAirspaceNoticeHoldNotesRes = VTSCharterAirspaceNoticeValidator.validateCharterAirspaceNoticeHoldNotes(units * 2L + 11L, units * 8L + 34L);
        notes = notes + ("," + validateCharterAirspaceNoticeHoldNotesRes);
        long sampledSumCharterAirspaceNoticePalletRes = VTSCharterAirspaceNoticeJob.sampledSumCharterAirspaceNoticePallet(new ArrayList<>(List.of(units * 2L + 7L, units * 1L + 37L, units * 5L + 40L)));
        score += sampledSumCharterAirspaceNoticePalletRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeJob.tallyBandsCharterAirspaceNoticeGate(new ArrayList<>(List.of(units * 7L + 18L, units * 3L + 27L, units * 6L + 26L, units * 5L + 33L)));
        score += tallyBandsCharterAirspaceNoticeGateRes.size();
        String slotForCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.slotForCharterAirspaceNotice(354L, 1L);
        notes = notes + ("/" + slotForCharterAirspaceNoticeRes);
        boolean vetCharterAirspaceNoticeUpliftOkRes = VTSCharterAirspaceNoticeValidator.vetCharterAirspaceNoticeUpliftOk(units * 8L + 33L, units * 3L + 23L);
        if (vetCharterAirspaceNoticeUpliftOkRes) score += 7L;
        String rateCharterAirspaceNoticeManifestMemberRes = VTSCharterAirspaceNoticePolicy.rateCharterAirspaceNoticeManifestMember(2642L, 2106L, true);
        notes = notes + ("/" + rateCharterAirspaceNoticeManifestMemberRes);
        long nextRunCharterAirspaceNoticeMileageRes = VTSCharterAirspaceNoticeSchedule.nextRunCharterAirspaceNoticeMileage(units * 7L + 35L);
        score += nextRunCharterAirspaceNoticeMileageRes;
        String decideCharterAirspaceNoticeKioskMemberRes = VTSCharterAirspaceNoticePolicy.decideCharterAirspaceNoticeKioskMember(2678L, 1794L, true);
        notes = notes + ("|" + decideCharterAirspaceNoticeKioskMemberRes);
        String labelCharterAirspaceNoticeBlockRes = VTSCharterAirspaceNoticeMapper.labelCharterAirspaceNoticeBlock(units * 4L + 10L, "B2");
        notes = notes + (";" + labelCharterAirspaceNoticeBlockRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterAirspaceNoticeSlottingTreeRes = VTSCharterAirspaceNoticePolicy.decideCharterAirspaceNoticeSlottingTree(2125L, 2287L, 1171L);
        notes = notes + (";" + decideCharterAirspaceNoticeSlottingTreeRes);
        String validateCharterAirspaceNoticePaxVerdictRes = VTSCharterAirspaceNoticeValidator.validateCharterAirspaceNoticePaxVerdict(units * 6L + 20L, units * 3L + 8L);
        notes = notes + ("," + validateCharterAirspaceNoticePaxVerdictRes);
        String gradeCharterAirspaceNoticeDispatchTreeRes = VTSCharterAirspaceNoticePolicy.gradeCharterAirspaceNoticeDispatchTree(units * 2L + 16L, units * 9L + 3L, units * 5L + 34L);
        notes = notes + ("," + gradeCharterAirspaceNoticeDispatchTreeRes);
        boolean respondCharterAirspaceNoticeApronAcceptsRes = VTSCharterAirspaceNoticeHandler.respondCharterAirspaceNoticeApronAccepts("apron", 144L, 188L);
        if (respondCharterAirspaceNoticeApronAcceptsRes) score += 6L;
        long unmatchedCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.unmatchedCharterAirspaceNotice(new ArrayList<>(List.of(71L, 7L, 11L, 20L)), new ArrayList<>(List.of(39L, 85L, 33L)), 463L);
        score += unmatchedCharterAirspaceNoticeRes;
        long screenCharterAirspaceNoticeFareErrorsRes = VTSCharterAirspaceNoticeValidator.screenCharterAirspaceNoticeFareErrors(2567L, 676L);
        score += screenCharterAirspaceNoticeFareErrorsRes;
        long excessCharterAirspaceNoticeSectorRes = VTSCharterAirspaceNoticeJob.excessCharterAirspaceNoticeSector(new ArrayList<>(List.of(72L, 19L, 18L, 12L)), 1783L);
        score += excessCharterAirspaceNoticeSectorRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long nearestCharterAirspaceNoticePointRes = VTSCharterAirspaceNotice.nearestCharterAirspaceNoticePoint(1155L, new ArrayList<>(List.of(33L, 46L, 32L, 8L, 63L)));
        score += nearestCharterAirspaceNoticePointRes;
        String respondCharterAirspaceNoticeTurnRes = VTSCharterAirspaceNoticeHandler.respondCharterAirspaceNoticeTurn("apply", 992L);
        notes = notes + ("/" + respondCharterAirspaceNoticeTurnRes);
        String negotiateCharterAirspaceNoticeSlotRes = VTSCharterAirspaceNoticeAdapter.negotiateCharterAirspaceNoticeSlot(1082L, "CREW");
        notes = notes + ("|" + negotiateCharterAirspaceNoticeSlotRes);
        String severityCharterAirspaceNoticePushbackRes = VTSCharterAirspaceNoticeAuditHook.severityCharterAirspaceNoticePushback("desk", 569L, 897L);
        notes = notes + (";" + severityCharterAirspaceNoticePushbackRes);
        double ancillaryShareCharterAirspaceNoticeDispatchRes = VTSCharterAirspaceNoticeCalc.ancillaryShareCharterAirspaceNoticeDispatch((double) units * 0.84 + 5.9, (double) units * 1.29 + 25.4);
        score += (long) ancillaryShareCharterAirspaceNoticeDispatchRes;
        long longestStreakCharterAirspaceNoticeBagRes = VTSCharterAirspaceNoticeJob.longestStreakCharterAirspaceNoticeBag(new ArrayList<>(List.of(30L, 52L, 8L, 64L, 61L)), 2404L);
        score += longestStreakCharterAirspaceNoticeBagRes;
        long excessCharterAirspaceNoticeSlottingRes = VTSCharterAirspaceNoticeJob.excessCharterAirspaceNoticeSlotting(new ArrayList<>(List.of(units * 6L + 26L, units * 3L + 16L, units * 2L + 7L, units * 7L + 11L)), units * 2L + 27L);
        score += excessCharterAirspaceNoticeSlottingRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCharterAirspaceNoticeKeyRes = VTSCharterAirspaceNotice.modularCharterAirspaceNoticeKey(1711L);
        score += modularCharterAirspaceNoticeKeyRes;
        long checkCharterAirspaceNoticeKioskErrorsRes = VTSCharterAirspaceNoticeValidator.checkCharterAirspaceNoticeKioskErrors(946L, 1531L);
        score += checkCharterAirspaceNoticeKioskErrorsRes;
        long longestStreakCharterAirspaceNoticeCargoRes = VTSCharterAirspaceNoticeJob.longestStreakCharterAirspaceNoticeCargo(new ArrayList<>(List.of(units * 2L + 30L, units * 3L + 25L, units * 4L + 13L, units * 5L + 5L)), units * 4L + 26L);
        score += longestStreakCharterAirspaceNoticeCargoRes;
        String judgeCharterAirspaceNoticeRadarTreeRes = VTSCharterAirspaceNoticePolicy.judgeCharterAirspaceNoticeRadarTree(units * 8L + 26L, units * 8L + 9L, units * 1L + 4L);
        notes = notes + ("," + judgeCharterAirspaceNoticeRadarTreeRes);
        String absorbCharterAirspaceNoticePalletRes = VTSCharterAirspaceNoticeHandler.absorbCharterAirspaceNoticePallet("pax", 1629L);
        notes = notes + ("/" + absorbCharterAirspaceNoticePalletRes);
        List<Long> spreadCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.spreadCharterAirspaceNotice(651L, new ArrayList<>(List.of(88L, 62L, 2L)));
        score += spreadCharterAirspaceNoticeRes.size();
        long handleCharterAirspaceNoticePalletWeightRes = VTSCharterAirspaceNoticeHandler.handleCharterAirspaceNoticePalletWeight("expire", units * 3L + 17L, units * 5L + 31L);
        score += handleCharterAirspaceNoticePalletWeightRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterAirspaceNoticeGalleyRes = VTSCharterAirspaceNoticeAuditHook.trailCharterAirspaceNoticeGalley("ops", "ops", 310L, 193L);
        notes = notes + (";" + trailCharterAirspaceNoticeGalleyRes);
        long sampledSumCharterAirspaceNoticeWeatherRes = VTSCharterAirspaceNoticeJob.sampledSumCharterAirspaceNoticeWeather(new ArrayList<>(List.of(units * 7L + 29L, units * 8L + 16L, units * 2L + 34L, units * 8L + 28L)));
        score += sampledSumCharterAirspaceNoticeWeatherRes;
        long missedRunsCharterAirspaceNoticeTowRes = VTSCharterAirspaceNoticeSchedule.missedRunsCharterAirspaceNoticeTow(units * 6L + 29L, units * 2L + 26L);
        score += missedRunsCharterAirspaceNoticeTowRes;
        String reactCharterAirspaceNoticeManifestStrictRes = VTSCharterAirspaceNoticeHandler.reactCharterAirspaceNoticeManifestStrict("apply", 899L, 43L);
        notes = notes + ("," + reactCharterAirspaceNoticeManifestStrictRes);
        long screenCharterAirspaceNoticeLoungeMaskRes = VTSCharterAirspaceNoticeValidator.screenCharterAirspaceNoticeLoungeMask(units * 2L + 34L, units * 3L + 35L);
        score += screenCharterAirspaceNoticeLoungeMaskRes;
        String exportCharterAirspaceNoticeKioskRes = VTSCharterAirspaceNoticeMapper.exportCharterAirspaceNoticeKiosk(units * 4L + 40L, "A1");
        notes = notes + (";" + exportCharterAirspaceNoticeKioskRes);
        boolean respondCharterAirspaceNoticeCouponAcceptsRes = VTSCharterAirspaceNoticeHandler.respondCharterAirspaceNoticeCouponAccepts("block", units * 6L + 20L, units * 7L + 21L);
        if (respondCharterAirspaceNoticeCouponAcceptsRes) score += 9L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isEligibleCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.isEligibleCharterAirspaceNotice(204L, 1259L, 2142L);
        if (isEligibleCharterAirspaceNoticeRes) score += 1L;
        String checkpointCharterAirspaceNoticeHangarRes = VTSCharterAirspaceNoticeAuditHook.checkpointCharterAirspaceNoticeHangar("desk", 1055L);
        notes = notes + (";" + checkpointCharterAirspaceNoticeHangarRes);
        double crewDutyHoursCharterAirspaceNoticeTurnRes = VTSCharterAirspaceNoticeCalc.crewDutyHoursCharterAirspaceNoticeTurn((double) units * 1.87 + 10.5, (double) units * 1.57 + 29.0, (double) units * 3.65 + 21.6);
        score += (long) crewDutyHoursCharterAirspaceNoticeTurnRes;
        String receiveCharterAirspaceNoticeConnectRes = VTSCharterAirspaceNoticeHandler.receiveCharterAirspaceNoticeConnect("expire", units * 2L + 35L);
        notes = notes + ("|" + receiveCharterAirspaceNoticeConnectRes);
        long interpolateCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.interpolateCharterAirspaceNotice(units * 5L + 9L);
        score += interpolateCharterAirspaceNoticeRes;
        long inspectCharterAirspaceNoticeUpliftMaskRes = VTSCharterAirspaceNoticeValidator.inspectCharterAirspaceNoticeUpliftMask(1239L, 2140L);
        score += inspectCharterAirspaceNoticeUpliftMaskRes;
        List<Long> chunkByLoadCharterAirspaceNoticeUpgradeRes = VTSCharterAirspaceNoticeJob.chunkByLoadCharterAirspaceNoticeUpgrade(new ArrayList<>(List.of(4L, 49L, 81L)), 1320L);
        score += chunkByLoadCharterAirspaceNoticeUpgradeRes.size();
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeMapper.viewCharterAirspaceNoticeGate(units * 6L + 17L, "A1");
        notes = notes + (";" + viewCharterAirspaceNoticeGateRes);
        String screenCharterAirspaceNoticeCargoVerdictRes = VTSCharterAirspaceNoticeValidator.screenCharterAirspaceNoticeCargoVerdict(776L, 1201L);
        notes = notes + ("," + screenCharterAirspaceNoticeCargoVerdictRes);
        long longestStreakCharterAirspaceNoticeRadarRes = VTSCharterAirspaceNoticeJob.longestStreakCharterAirspaceNoticeRadar(new ArrayList<>(List.of(84L, 38L, 11L)), 300L);
        score += longestStreakCharterAirspaceNoticeRadarRes;
        String trailCharterAirspaceNoticeGateRes = VTSCharterAirspaceNoticeAuditHook.trailCharterAirspaceNoticeGate("ops", "desk", 2286L, 1995L);
        notes = notes + ("," + trailCharterAirspaceNoticeGateRes);
        boolean validateCharterAirspaceNoticeUpgradeOkRes = VTSCharterAirspaceNoticeValidator.validateCharterAirspaceNoticeUpgradeOk(units * 6L + 6L, units * 3L + 24L);
        if (validateCharterAirspaceNoticeUpgradeOkRes) score += 8L;
        String negotiateCharterAirspaceNoticeBoardingRes = VTSCharterAirspaceNoticeAdapter.negotiateCharterAirspaceNoticeBoarding(844L, "CREW");
        notes = notes + (";" + negotiateCharterAirspaceNoticeBoardingRes);
        String digestCharterAirspaceNoticeLoadRes = VTSCharterAirspaceNoticeMapper.digestCharterAirspaceNoticeLoad(units * 9L + 28L, "");
        notes = notes + ("," + digestCharterAirspaceNoticeLoadRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterAirspaceNoticeCargoRes = VTSCharterAirspaceNoticePolicy.routeCharterAirspaceNoticeCargo(1306L, 2485L, 785L);
        notes = notes + ("/" + routeCharterAirspaceNoticeCargoRes);
        String gradeCharterAirspaceNoticeBeltLadderRes = VTSCharterAirspaceNoticePolicy.gradeCharterAirspaceNoticeBeltLadder(units * 4L + 15L, units * 2L + 3L);
        notes = notes + ("|" + gradeCharterAirspaceNoticeBeltLadderRes);
        long trendCharterAirspaceNoticeOutlookRes = VTSCharterAirspaceNotice.trendCharterAirspaceNoticeOutlook(new ArrayList<>(List.of(52L, 13L, 63L, 61L)), 2790L);
        score += trendCharterAirspaceNoticeOutlookRes;
        double reserveFuelKgCharterAirspaceNoticeBagRes = VTSCharterAirspaceNoticeCalc.reserveFuelKgCharterAirspaceNoticeBag((double) units * 1.96 + 29.4, (double) units * 1.11 + 4.6, (double) units * 2.93 + 14.3);
        score += (long) reserveFuelKgCharterAirspaceNoticeBagRes;
        long nextOpenDayCharterAirspaceNoticeLoadRes = VTSCharterAirspaceNoticeSchedule.nextOpenDayCharterAirspaceNoticeLoad(1420L, new ArrayList<>(List.of(24L, 4L, 42L)));
        score += nextOpenDayCharterAirspaceNoticeLoadRes;
        double yieldPerMileCharterAirspaceNoticeTaxiRes = VTSCharterAirspaceNoticeCalc.yieldPerMileCharterAirspaceNoticeTaxi((double) units * 1.12 + 9.3, (double) units * 2.48 + 6.8);
        score += (long) yieldPerMileCharterAirspaceNoticeTaxiRes;
        String exportCharterAirspaceNoticeBoardingRes = VTSCharterAirspaceNoticeMapper.exportCharterAirspaceNoticeBoarding("B2", units * 8L + 10L);
        notes = notes + ("|" + exportCharterAirspaceNoticeBoardingRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long roundedPriceCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.roundedPriceCharterAirspaceNotice(2547L, 235L, false);
        score += roundedPriceCharterAirspaceNoticeRes;
        long weighCharterAirspaceNoticeAgingRes = VTSCharterAirspaceNotice.weighCharterAirspaceNoticeAging(units * 8L + 29L, units * 2L + 15L);
        score += weighCharterAirspaceNoticeAgingRes;
        long runningBalanceCharterAirspaceNoticeFuelRes = VTSCharterAirspaceNoticeJob.runningBalanceCharterAirspaceNoticeFuel(new ArrayList<>(List.of(1L, 40L, 42L, 23L)), 30L);
        score += runningBalanceCharterAirspaceNoticeFuelRes;
        boolean canProcessCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.canProcessCharterAirspaceNotice(units * 3L + 21L, units * 3L + 5L, units * 5L + 39L);
        if (canProcessCharterAirspaceNoticeRes) score += 8L;
        String negotiateCharterAirspaceNoticeLoadRes = VTSCharterAirspaceNoticeAdapter.negotiateCharterAirspaceNoticeLoad(1493L, "LOAD");
        notes = notes + ("," + negotiateCharterAirspaceNoticeLoadRes);
        long longestStreakCharterAirspaceNoticeMileageRes = VTSCharterAirspaceNoticeJob.longestStreakCharterAirspaceNoticeMileage(new ArrayList<>(List.of(64L, 29L, 14L, 75L, 7L)), 2119L);
        score += longestStreakCharterAirspaceNoticeMileageRes;
        long countOverCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.countOverCharterAirspaceNotice(new ArrayList<>(List.of(23L, 58L, 86L, 47L)), 1386L);
        score += countOverCharterAirspaceNoticeRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> allocateCharterAirspaceNoticeRes = VTSCharterAirspaceNotice.allocateCharterAirspaceNotice(254L, new ArrayList<>(List.of(78L, 62L, 4L, 31L)));
        score += allocateCharterAirspaceNoticeRes.size();
        String summaryCharterAirspaceNoticeBoardingRes = VTSCharterAirspaceNoticeMapper.summaryCharterAirspaceNoticeBoarding("B2", units * 7L + 17L);
        notes = notes + ("|" + summaryCharterAirspaceNoticeBoardingRes);
        double turnBufferMinCharterAirspaceNoticeCrewRes = VTSCharterAirspaceNoticeCalc.turnBufferMinCharterAirspaceNoticeCrew((double) units * 3.91 + 29.7, (double) units * 0.83 + 20.0, (double) units * 3.79 + 23.6, (double) units * 2.99 + 18.6);
        score += (long) turnBufferMinCharterAirspaceNoticeCrewRes;
        String receiveCharterAirspaceNoticeSectorRes = VTSCharterAirspaceNoticeHandler.receiveCharterAirspaceNoticeSector("boarding", 1543L);
        notes = notes + (";" + receiveCharterAirspaceNoticeSectorRes);
        double deiceFluidLitresCharterAirspaceNoticeMealRes = VTSCharterAirspaceNoticeCalc.deiceFluidLitresCharterAirspaceNoticeMeal((double) units * 2.43 + 15.8, (double) units * 3.18 + 22.4, (double) units * 3.73 + 3.7);
        score += (long) deiceFluidLitresCharterAirspaceNoticeMealRes;
        String windowNowCharterAirspaceNoticeRerouteRes = VTSCharterAirspaceNoticeSchedule.windowNowCharterAirspaceNoticeReroute(1842L, 966L);
        notes = notes + ("|" + windowNowCharterAirspaceNoticeRerouteRes);
        long quoteCharterAirspaceNoticeHoldWeightRes = VTSCharterAirspaceNotice.quoteCharterAirspaceNoticeHoldWeight(2173L);
        score += quoteCharterAirspaceNoticeHoldWeightRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterAirspaceNotice review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterAirspaceNoticeFuelRes = VTSCharterAirspaceNoticeCalc.tripFuelKgCharterAirspaceNoticeFuel((double) units * 1.7 + 1.4, (double) units * 2.01 + 20.8, (double) units * 1.61 + 27.0, (double) units * 2.38 + 10.7);
        score += (long) tripFuelKgCharterAirspaceNoticeFuelRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterAirspaceNotice(String caseId, long units) {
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
