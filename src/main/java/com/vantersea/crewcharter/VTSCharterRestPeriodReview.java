package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterRestPeriod: runs every rule and layer of the entity in steps. */
public final class VTSCharterRestPeriodReview {
    private VTSCharterRestPeriodReview() {}

    // CharterRestPeriod review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterRestPeriodMealLadderRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodMealLadder(1999L, 137L);
        notes = notes + ("|" + classifyCharterRestPeriodMealLadderRes);
        List<Long> chunkByLoadCharterRestPeriodCrewRes = VTSCharterRestPeriodJob.chunkByLoadCharterRestPeriodCrew(new ArrayList<>(List.of(34L, 13L, 60L, 65L, 22L)), 2263L);
        score += chunkByLoadCharterRestPeriodCrewRes.size();
        long smoothCharterRestPeriodDemandRes = VTSCharterRestPeriod.smoothCharterRestPeriodDemand(new ArrayList<>(List.of(1L, 11L, 3L)));
        score += smoothCharterRestPeriodDemandRes;
        List<Long> spreadCharterRestPeriodRes = VTSCharterRestPeriod.spreadCharterRestPeriod(1703L, new ArrayList<>(List.of(9L, 33L, 49L, 58L, 51L)));
        score += spreadCharterRestPeriodRes.size();
        long receiveCharterRestPeriodPaxWeightRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodPaxWeight("start", 2185L, 1272L);
        score += receiveCharterRestPeriodPaxWeightRes;
        long sampledSumCharterRestPeriodFareRes = VTSCharterRestPeriodJob.sampledSumCharterRestPeriodFare(new ArrayList<>(List.of(units * 2L + 19L, units * 1L + 2L, units * 5L + 29L)));
        score += sampledSumCharterRestPeriodFareRes;
        long decodeCharterRestPeriodRadarRes = VTSCharterRestPeriodAdapter.decodeCharterRestPeriodRadar("COUPON");
        score += decodeCharterRestPeriodRadarRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterRestPeriodTowRes = VTSCharterRestPeriodAdapter.envelopeSumCharterRestPeriodTow(new ArrayList<>(List.of(units * 9L + 34L, units * 3L + 38L, units * 1L + 34L)));
        score += envelopeSumCharterRestPeriodTowRes;
        long parityCharterRestPeriodRes = VTSCharterRestPeriod.parityCharterRestPeriod(units * 8L + 12L);
        score += parityCharterRestPeriodRes;
        long nextOpenDayCharterRestPeriodDispatchRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodDispatch(696L, new ArrayList<>(List.of(53L, 50L, 61L, 68L, 43L)));
        score += nextOpenDayCharterRestPeriodDispatchRes;
        String checkpointCharterRestPeriodGalleyRes = VTSCharterRestPeriodAuditHook.checkpointCharterRestPeriodGalley("agent", 2135L);
        notes = notes + ("," + checkpointCharterRestPeriodGalleyRes);
        String windowNowCharterRestPeriodManifestRes = VTSCharterRestPeriodSchedule.windowNowCharterRestPeriodManifest(units * 9L + 13L, units * 1L + 21L);
        notes = notes + ("|" + windowNowCharterRestPeriodManifestRes);
        List<Long> chunkByLoadCharterRestPeriodHoldRes = VTSCharterRestPeriodJob.chunkByLoadCharterRestPeriodHold(new ArrayList<>(List.of(61L, 1L, 20L, 46L)), 1780L);
        score += chunkByLoadCharterRestPeriodHoldRes.size();
        long longestStreakCharterRestPeriodStandRes = VTSCharterRestPeriodJob.longestStreakCharterRestPeriodStand(new ArrayList<>(List.of(units * 6L + 29L, units * 5L + 12L, units * 8L + 4L)), units * 7L + 39L);
        score += longestStreakCharterRestPeriodStandRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterRestPeriodTowMemberRes = VTSCharterRestPeriodPolicy.decideCharterRestPeriodTowMember(1684L, 2400L, false);
        notes = notes + (";" + decideCharterRestPeriodTowMemberRes);
        long weighCharterRestPeriodAgingRes = VTSCharterRestPeriod.weighCharterRestPeriodAging(2614L, 1734L);
        score += weighCharterRestPeriodAgingRes;
        long receiveCharterRestPeriodFareWeightRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodFareWeight("sector", units * 8L + 25L, units * 5L + 15L);
        score += receiveCharterRestPeriodFareWeightRes;
        double reserveFuelKgCharterRestPeriodSlottingRes = VTSCharterRestPeriodCalc.reserveFuelKgCharterRestPeriodSlotting((double) units * 0.87 + 18.4, (double) units * 3.69 + 1.4, (double) units * 0.69 + 27.1);
        score += (long) reserveFuelKgCharterRestPeriodSlottingRes;
        String rateCharterRestPeriodBagScoreRes = VTSCharterRestPeriodPolicy.rateCharterRestPeriodBagScore(units * 1L + 9L, units * 4L + 6L, units * 3L + 9L);
        notes = notes + ("|" + rateCharterRestPeriodBagScoreRes);
        List<Long> tallyBandsCharterRestPeriodApronRes = VTSCharterRestPeriodJob.tallyBandsCharterRestPeriodApron(new ArrayList<>(List.of(units * 6L + 4L, units * 6L + 3L, units * 2L + 26L)));
        score += tallyBandsCharterRestPeriodApronRes.size();
        long roundedPriceCharterRestPeriodRes = VTSCharterRestPeriod.roundedPriceCharterRestPeriod(1099L, 2553L, false);
        score += roundedPriceCharterRestPeriodRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterRestPeriodCabinRes = VTSCharterRestPeriodCalc.turnBufferMinCharterRestPeriodCabin((double) units * 2.66 + 3.9, (double) units * 3.15 + 18.3, (double) units * 2.52 + 10.6, (double) units * 2.77 + 28.2);
        score += (long) turnBufferMinCharterRestPeriodCabinRes;
        long inspectCharterRestPeriodCrewMaskRes = VTSCharterRestPeriodValidator.inspectCharterRestPeriodCrewMask(2380L, 451L);
        score += inspectCharterRestPeriodCrewMaskRes;
        long receiveCharterRestPeriodGateAmountRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodGateAmount("crew", 2929L, 2413L);
        score += receiveCharterRestPeriodGateAmountRes;
        long screenCharterRestPeriodLoungeMaskRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodLoungeMask(2622L, 688L);
        score += screenCharterRestPeriodLoungeMaskRes;
        String stateOfServiceCharterRestPeriodRes = VTSCharterRestPeriod.stateOfServiceCharterRestPeriod(2156L, 46L);
        notes = notes + ("|" + stateOfServiceCharterRestPeriodRes);
        long nextOpenDayCharterRestPeriodPaxRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodPax(units * 1L + 38L, new ArrayList<>(List.of(units * 2L + 29L, units * 4L + 20L, units * 7L + 15L, units * 2L + 24L, units * 3L + 26L)));
        score += nextOpenDayCharterRestPeriodPaxRes;
        long decayedCharterRestPeriodBalanceRes = VTSCharterRestPeriod.decayedCharterRestPeriodBalance(2936L, 2021L);
        score += decayedCharterRestPeriodBalanceRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterRestPeriodCargoErrorsRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodCargoErrors(2658L, 2469L);
        score += screenCharterRestPeriodCargoErrorsRes;
        String viewCharterRestPeriodBagRes = VTSCharterRestPeriodMapper.viewCharterRestPeriodBag(units * 9L + 30L, "A1");
        notes = notes + (";" + viewCharterRestPeriodBagRes);
        String windowForCharterRestPeriodRes = VTSCharterRestPeriod.windowForCharterRestPeriod(261L, 2L);
        notes = notes + ("," + windowForCharterRestPeriodRes);
        long compoundCharterRestPeriodPenaltyRes = VTSCharterRestPeriod.compoundCharterRestPeriodPenalty(2433L, 1609L);
        score += compoundCharterRestPeriodPenaltyRes;
        double loadFactorPctCharterRestPeriodBagRes = VTSCharterRestPeriodCalc.loadFactorPctCharterRestPeriodBag((double) units * 0.73 + 27.0, (double) units * 2.99 + 3.9);
        score += (long) loadFactorPctCharterRestPeriodBagRes;
        double yieldPerMileCharterRestPeriodDispatchRes = VTSCharterRestPeriodCalc.yieldPerMileCharterRestPeriodDispatch((double) units * 2.19 + 26.7, (double) units * 1.27 + 21.6);
        score += (long) yieldPerMileCharterRestPeriodDispatchRes;
        long spreadOfCharterRestPeriodRerouteRes = VTSCharterRestPeriodJob.spreadOfCharterRestPeriodReroute(new ArrayList<>(List.of(units * 9L + 27L, units * 8L + 35L, units * 4L + 34L, units * 8L + 21L, units * 5L + 14L)));
        score += spreadOfCharterRestPeriodRerouteRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterRestPeriodDeiceRes = VTSCharterRestPeriodCalc.crewDutyHoursCharterRestPeriodDeice((double) units * 3.07 + 18.7, (double) units * 1.11 + 7.0, (double) units * 1.08 + 4.2);
        score += (long) crewDutyHoursCharterRestPeriodDeiceRes;
        long longestStreakCharterRestPeriodCrewRes = VTSCharterRestPeriodJob.longestStreakCharterRestPeriodCrew(new ArrayList<>(List.of(49L, 13L, 36L, 33L, 25L)), 1628L);
        score += longestStreakCharterRestPeriodCrewRes;
        long runningBalanceCharterRestPeriodTowRes = VTSCharterRestPeriodJob.runningBalanceCharterRestPeriodTow(new ArrayList<>(List.of(19L, 20L, 63L)), 1910L);
        score += runningBalanceCharterRestPeriodTowRes;
        long fairShareCharterRestPeriodRes = VTSCharterRestPeriod.fairShareCharterRestPeriod(1309L, 930L);
        score += fairShareCharterRestPeriodRes;
        long dominantCharterRestPeriodLineRes = VTSCharterRestPeriod.dominantCharterRestPeriodLine(new ArrayList<>(List.of(units * 6L + 24L, units * 7L + 29L, units * 3L + 35L, units * 9L + 7L)), new ArrayList<>(List.of(units * 7L + 9L, units * 5L + 32L, units * 7L + 22L, units * 9L + 30L, units * 3L + 40L)));
        score += dominantCharterRestPeriodLineRes;
        String encodeCharterRestPeriodBeltRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodBelt(778L);
        notes = notes + ("|" + encodeCharterRestPeriodBeltRes);
        long screenCharterRestPeriodCrewMaskRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodCrewMask(units * 7L + 21L, units * 9L + 24L);
        score += screenCharterRestPeriodCrewMaskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long priceCharterRestPeriodDeiceRateRes = VTSCharterRestPeriod.priceCharterRestPeriodDeiceRate(429L);
        score += priceCharterRestPeriodDeiceRateRes;
        double loadFactorPctCharterRestPeriodHangarRes = VTSCharterRestPeriodCalc.loadFactorPctCharterRestPeriodHangar((double) units * 2.48 + 12.2, (double) units * 2.58 + 20.3);
        score += (long) loadFactorPctCharterRestPeriodHangarRes;
        String inspectCharterRestPeriodMealNotesRes = VTSCharterRestPeriodValidator.inspectCharterRestPeriodMealNotes(719L, 695L);
        notes = notes + ("|" + inspectCharterRestPeriodMealNotesRes);
        long receiveCharterRestPeriodDispatchWeightRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodDispatchWeight("stand", 2532L, 2995L);
        score += receiveCharterRestPeriodDispatchWeightRes;
        String wrapCharterRestPeriodMileageRes = VTSCharterRestPeriodAdapter.wrapCharterRestPeriodMileage("RAMP", units * 2L + 12L);
        notes = notes + ("/" + wrapCharterRestPeriodMileageRes);
        List<Long> allocateCharterRestPeriodRes = VTSCharterRestPeriod.allocateCharterRestPeriod(970L, new ArrayList<>(List.of(4L, 89L, 54L)));
        score += allocateCharterRestPeriodRes.size();
        double loadFactorPctCharterRestPeriodTailRes = VTSCharterRestPeriodCalc.loadFactorPctCharterRestPeriodTail((double) units * 1.11 + 17.6, (double) units * 1.77 + 1.2);
        score += (long) loadFactorPctCharterRestPeriodTailRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterRestPeriodCargoRes = VTSCharterRestPeriodMapper.labelCharterRestPeriodCargo(units * 2L + 22L, "");
        notes = notes + (";" + labelCharterRestPeriodCargoRes);
        boolean checkWindowCharterRestPeriodRes = VTSCharterRestPeriod.checkWindowCharterRestPeriod(2072L, 227L, 716L);
        if (checkWindowCharterRestPeriodRes) score += 4L;
        String decideCharterRestPeriodLoungeMemberRes = VTSCharterRestPeriodPolicy.decideCharterRestPeriodLoungeMember(2707L, 1661L, true);
        notes = notes + (";" + decideCharterRestPeriodLoungeMemberRes);
        String labelCharterRestPeriodWeatherRes = VTSCharterRestPeriodMapper.labelCharterRestPeriodWeather("B2", units * 6L + 36L, units * 7L + 2L);
        notes = notes + ("/" + labelCharterRestPeriodWeatherRes);
        List<Long> chunkByLoadCharterRestPeriodRadarRes = VTSCharterRestPeriodJob.chunkByLoadCharterRestPeriodRadar(new ArrayList<>(List.of(88L, 15L, 79L, 83L)), 634L);
        score += chunkByLoadCharterRestPeriodRadarRes.size();
        long collapseRepeatsCharterRestPeriodRadarRes = VTSCharterRestPeriodJob.collapseRepeatsCharterRestPeriodRadar(new ArrayList<>(List.of(units * 9L + 9L, units * 3L + 8L, units * 8L + 14L)));
        score += collapseRepeatsCharterRestPeriodRadarRes;
        long envelopeSumCharterRestPeriodFareRes = VTSCharterRestPeriodAdapter.envelopeSumCharterRestPeriodFare(new ArrayList<>(List.of(units * 9L + 12L, units * 9L + 7L, units * 6L + 29L, units * 5L + 30L)));
        score += envelopeSumCharterRestPeriodFareRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterRestPeriodUpliftScoreRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodUpliftScore(units * 5L + 14L, units * 5L + 5L, units * 2L + 15L);
        notes = notes + (";" + classifyCharterRestPeriodUpliftScoreRes);
        String classifyCharterRestPeriodLoadRes = VTSCharterRestPeriod.classifyCharterRestPeriodLoad((double) units * 2.75 + 23.2, (double) units * 3.72 + 19.3, (double) units * 1.43 + 19.2);
        notes = notes + ("," + classifyCharterRestPeriodLoadRes);
        long bucketCharterRestPeriodRes = VTSCharterRestPeriod.bucketCharterRestPeriod(units * 1L + 20L, units * 6L + 27L);
        score += bucketCharterRestPeriodRes;
        double delayCompensationCharterRestPeriodMealRes = VTSCharterRestPeriodCalc.delayCompensationCharterRestPeriodMeal((double) units * 1.75 + 28.5, (double) units * 1.39 + 11.4, (double) units * 2.04 + 13.6, (double) units * 1.49 + 6.3, (double) units * 2.85 + 27.0);
        score += (long) delayCompensationCharterRestPeriodMealRes;
        long nextOpenDayCharterRestPeriodUpliftRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodUplift(units * 2L + 36L, new ArrayList<>(List.of(units * 3L + 12L, units * 1L + 25L, units * 7L + 9L, units * 8L + 16L)));
        score += nextOpenDayCharterRestPeriodUpliftRes;
        long receiveCharterRestPeriodSlotAmountRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodSlotAmount("unknown", units * 3L + 22L, units * 5L + 27L);
        score += receiveCharterRestPeriodSlotAmountRes;
        String exportCharterRestPeriodHoldRes = VTSCharterRestPeriodMapper.exportCharterRestPeriodHold("B2", units * 6L + 28L);
        notes = notes + (";" + exportCharterRestPeriodHoldRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterRestPeriodCouponRes = VTSCharterRestPeriodCalc.crewDutyHoursCharterRestPeriodCoupon((double) units * 1.93 + 6.3, (double) units * 1.62 + 4.4, (double) units * 2.41 + 27.9);
        score += (long) crewDutyHoursCharterRestPeriodCouponRes;
        String classifyCharterRestPeriodTaxiLadderRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodTaxiLadder(units * 9L + 12L, units * 3L + 37L);
        notes = notes + (";" + classifyCharterRestPeriodTaxiLadderRes);
        double bagExcessFeeCharterRestPeriodCrewRes = VTSCharterRestPeriodCalc.bagExcessFeeCharterRestPeriodCrew((double) units * 1.87 + 13.5, (double) units * 2.77 + 15.3, (double) units * 1.77 + 7.5, (double) units * 1.0 + 10.1);
        score += (long) bagExcessFeeCharterRestPeriodCrewRes;
        long collapseRepeatsCharterRestPeriodMealRes = VTSCharterRestPeriodJob.collapseRepeatsCharterRestPeriodMeal(new ArrayList<>(List.of(units * 3L + 14L, units * 9L + 22L, units * 5L + 39L, units * 1L + 25L)));
        score += collapseRepeatsCharterRestPeriodMealRes;
        String checkpointCharterRestPeriodSlottingRes = VTSCharterRestPeriodAuditHook.checkpointCharterRestPeriodSlotting("batch", 2873L);
        notes = notes + ("/" + checkpointCharterRestPeriodSlottingRes);
        boolean screenCharterRestPeriodLoungeRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodLounge(1919L, 2690L);
        if (screenCharterRestPeriodLoungeRes) score += 2L;
        long countSwitchesCharterRestPeriodRes = VTSCharterRestPeriod.countSwitchesCharterRestPeriod(new ArrayList<>(List.of(61L, 31L, 70L, 19L)));
        score += countSwitchesCharterRestPeriodRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterRestPeriodTowErrorsRes = VTSCharterRestPeriodValidator.vetCharterRestPeriodTowErrors(units * 5L + 25L, units * 2L + 18L);
        score += vetCharterRestPeriodTowErrorsRes;
        long handleCharterRestPeriodTowWeightRes = VTSCharterRestPeriodHandler.handleCharterRestPeriodTowWeight("weather", units * 6L + 24L, units * 2L + 39L);
        score += handleCharterRestPeriodTowWeightRes;
        String decideCharterRestPeriodSectorTreeRes = VTSCharterRestPeriodPolicy.decideCharterRestPeriodSectorTree(units * 4L + 1L, units * 6L + 10L, units * 4L + 7L);
        notes = notes + (";" + decideCharterRestPeriodSectorTreeRes);
        String judgeCharterRestPeriodSlotMemberRes = VTSCharterRestPeriodPolicy.judgeCharterRestPeriodSlotMember(1339L, 1666L, false);
        notes = notes + ("|" + judgeCharterRestPeriodSlotMemberRes);
        String encodeCharterRestPeriodRadarRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodRadar(2521L);
        notes = notes + ("|" + encodeCharterRestPeriodRadarRes);
        String respondCharterRestPeriodDispatchStrictRes = VTSCharterRestPeriodHandler.respondCharterRestPeriodDispatchStrict("end", 2867L, 50L);
        notes = notes + ("|" + respondCharterRestPeriodDispatchStrictRes);
        long steadyBandCharterRestPeriodRes = VTSCharterRestPeriod.steadyBandCharterRestPeriod(2508L, 304L);
        score += steadyBandCharterRestPeriodRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterRestPeriodStandRes = VTSCharterRestPeriodCalc.ancillaryShareCharterRestPeriodStand((double) units * 1.97 + 2.4, (double) units * 2.52 + 9.2);
        score += (long) ancillaryShareCharterRestPeriodStandRes;
        String encodeCharterRestPeriodDeiceRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodDeice(units * 5L + 8L);
        notes = notes + ("|" + encodeCharterRestPeriodDeiceRes);
        long penaltyCharterRestPeriodDelayRes = VTSCharterRestPeriod.penaltyCharterRestPeriodDelay(1667L, 719L);
        score += penaltyCharterRestPeriodDelayRes;
        String severityCharterRestPeriodLoadRes = VTSCharterRestPeriodAuditHook.severityCharterRestPeriodLoad("batch", 2189L, 1100L);
        notes = notes + ("|" + severityCharterRestPeriodLoadRes);
        String checkpointCharterRestPeriodDispatchRes = VTSCharterRestPeriodAuditHook.checkpointCharterRestPeriodDispatch("batch", 713L);
        notes = notes + ("," + checkpointCharterRestPeriodDispatchRes);
        String classifyCharterRestPeriodMealMemberRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodMealMember(units * 8L + 15L, units * 5L + 33L, (units % 2L) == 0L);
        notes = notes + ("/" + classifyCharterRestPeriodMealMemberRes);
        long splitCharterRestPeriodCreditRes = VTSCharterRestPeriod.splitCharterRestPeriodCredit(29L, 1591L, 1816L);
        score += splitCharterRestPeriodCreditRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterRestPeriodCouponRes = VTSCharterRestPeriodSchedule.windowNowCharterRestPeriodCoupon(2808L, 2845L);
        notes = notes + (";" + windowNowCharterRestPeriodCouponRes);
        long bandIndexCharterRestPeriodRes = VTSCharterRestPeriod.bandIndexCharterRestPeriod(2247L, new ArrayList<>(List.of(9L, 87L, 46L, 73L)));
        score += bandIndexCharterRestPeriodRes;
        long sampledSumCharterRestPeriodStandRes = VTSCharterRestPeriodJob.sampledSumCharterRestPeriodStand(new ArrayList<>(List.of(units * 3L + 16L, units * 4L + 34L, units * 8L + 23L)));
        score += sampledSumCharterRestPeriodStandRes;
        long vetCharterRestPeriodDeiceErrorsRes = VTSCharterRestPeriodValidator.vetCharterRestPeriodDeiceErrors(2609L, 1133L);
        score += vetCharterRestPeriodDeiceErrorsRes;
        long vetCharterRestPeriodPushbackMaskRes = VTSCharterRestPeriodValidator.vetCharterRestPeriodPushbackMask(units * 9L + 10L, units * 9L + 11L);
        score += vetCharterRestPeriodPushbackMaskRes;
        String negotiateCharterRestPeriodCouponRes = VTSCharterRestPeriodAdapter.negotiateCharterRestPeriodCoupon(2059L, "DISPATCH");
        notes = notes + ("," + negotiateCharterRestPeriodCouponRes);
        String snapshotCharterRestPeriodLoungeRes = VTSCharterRestPeriodMapper.snapshotCharterRestPeriodLounge(units * 9L + 3L, units * 2L + 39L);
        notes = notes + ("," + snapshotCharterRestPeriodLoungeRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String calendarCharterRestPeriodRes = VTSCharterRestPeriod.calendarCharterRestPeriod(212L, 2L);
        notes = notes + ("|" + calendarCharterRestPeriodRes);
        long handleCharterRestPeriodDeiceWeightRes = VTSCharterRestPeriodHandler.handleCharterRestPeriodDeiceWeight("cargo", units * 7L + 2L, units * 1L + 25L);
        score += handleCharterRestPeriodDeiceWeightRes;
        String routeCharterRestPeriodStandRes = VTSCharterRestPeriodPolicy.routeCharterRestPeriodStand(units * 1L + 3L, units * 3L + 18L, units * 8L + 8L);
        notes = notes + (";" + routeCharterRestPeriodStandRes);
        String labelCharterRestPeriodMileageRes = VTSCharterRestPeriodMapper.labelCharterRestPeriodMileage("B2", units * 6L + 31L);
        notes = notes + ("|" + labelCharterRestPeriodMileageRes);
        String handleCharterRestPeriodCabinRes = VTSCharterRestPeriodHandler.handleCharterRestPeriodCabin("start", units * 8L + 30L);
        notes = notes + ("," + handleCharterRestPeriodCabinRes);
        long nextOpenDayCharterRestPeriodPalletRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodPallet(2969L, new ArrayList<>(List.of(32L, 6L, 19L, 65L, 50L)));
        score += nextOpenDayCharterRestPeriodPalletRes;
        String classifyCharterRestPeriodSlotMemberRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodSlotMember(1157L, 2868L, false);
        notes = notes + (";" + classifyCharterRestPeriodSlotMemberRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCharterRestPeriodRes = VTSCharterRestPeriod.headroomCharterRestPeriod(802L, 988L);
        score += headroomCharterRestPeriodRes;
        String negotiateCharterRestPeriodUpgradeRes = VTSCharterRestPeriodAdapter.negotiateCharterRestPeriodUpgrade(1996L, "TAXI");
        notes = notes + ("|" + negotiateCharterRestPeriodUpgradeRes);
        List<Long> chunkByLoadCharterRestPeriodDispatchRes = VTSCharterRestPeriodJob.chunkByLoadCharterRestPeriodDispatch(new ArrayList<>(List.of(units * 4L + 26L, units * 7L + 17L, units * 4L + 33L, units * 1L + 12L)), units * 5L + 31L);
        score += chunkByLoadCharterRestPeriodDispatchRes.size();
        long interpolateCharterRestPeriodRes = VTSCharterRestPeriod.interpolateCharterRestPeriod(2519L);
        score += interpolateCharterRestPeriodRes;
        long spreadOfCharterRestPeriodGateRes = VTSCharterRestPeriodJob.spreadOfCharterRestPeriodGate(new ArrayList<>(List.of(units * 9L + 13L, units * 6L + 2L, units * 1L + 4L, units * 4L + 18L)));
        score += spreadOfCharterRestPeriodGateRes;
        long luhnCharterRestPeriodReferenceRes = VTSCharterRestPeriod.luhnCharterRestPeriodReference(units * 6L + 32L);
        score += luhnCharterRestPeriodReferenceRes;
        String exportCharterRestPeriodRerouteRes = VTSCharterRestPeriodMapper.exportCharterRestPeriodReroute(units * 2L + 24L, "A1", units * 8L + 11L);
        notes = notes + ("/" + exportCharterRestPeriodRerouteRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterRestPeriodRerouteRes = VTSCharterRestPeriodAdapter.decodeCharterRestPeriodReroute("WEATHER");
        score += decodeCharterRestPeriodRerouteRes;
        String encodeCharterRestPeriodLoadRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodLoad(units * 2L + 37L);
        notes = notes + ("," + encodeCharterRestPeriodLoadRes);
        String windowNowCharterRestPeriodMileageRes = VTSCharterRestPeriodSchedule.windowNowCharterRestPeriodMileage(1366L, 2231L);
        notes = notes + ("," + windowNowCharterRestPeriodMileageRes);
        String rateCharterRestPeriodHoldLadderRes = VTSCharterRestPeriodPolicy.rateCharterRestPeriodHoldLadder(units * 8L + 1L, units * 4L + 22L);
        notes = notes + ("|" + rateCharterRestPeriodHoldLadderRes);
        String severityCharterRestPeriodCabinRes = VTSCharterRestPeriodAuditHook.severityCharterRestPeriodCabin("batch", 2150L, 406L);
        notes = notes + (";" + severityCharterRestPeriodCabinRes);
        String labelCharterRestPeriodBoardingRes = VTSCharterRestPeriodMapper.labelCharterRestPeriodBoarding("A1", units * 3L + 35L);
        notes = notes + ("|" + labelCharterRestPeriodBoardingRes);
        List<Long> tallyBandsCharterRestPeriodUpgradeRes = VTSCharterRestPeriodJob.tallyBandsCharterRestPeriodUpgrade(new ArrayList<>(List.of(units * 4L + 1L, units * 6L + 15L, units * 6L + 38L, units * 2L + 24L)));
        score += tallyBandsCharterRestPeriodUpgradeRes.size();
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterRestPeriodHangarWeightRes = VTSCharterRestPeriodHandler.reactCharterRestPeriodHangarWeight("unknown", 2500L, 1731L);
        score += reactCharterRestPeriodHangarWeightRes;
        long missedRunsCharterRestPeriodCrewRes = VTSCharterRestPeriodSchedule.missedRunsCharterRestPeriodCrew(689L, 977L);
        score += missedRunsCharterRestPeriodCrewRes;
        String encodeCharterRestPeriodMileageRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodMileage(units * 8L + 39L);
        notes = notes + ("|" + encodeCharterRestPeriodMileageRes);
        String checkpointCharterRestPeriodGalleyDispatchRes = VTSCharterRestPeriodAuditHook.checkpointCharterRestPeriodGalleyDispatch("agent", 2747L);
        notes = notes + ("," + checkpointCharterRestPeriodGalleyDispatchRes);
        String hysteresisCharterRestPeriodRes = VTSCharterRestPeriod.hysteresisCharterRestPeriod(units * 3L + 33L, caseId + "-a");
        notes = notes + ("/" + hysteresisCharterRestPeriodRes);
        long staggerCharterRestPeriodRes = VTSCharterRestPeriod.staggerCharterRestPeriod(units * 3L + 8L, units * 5L + 9L, units * 5L + 38L);
        score += staggerCharterRestPeriodRes;
        long nextOpenDayCharterRestPeriodBeltRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodBelt(units * 5L + 19L, new ArrayList<>(List.of(units * 5L + 37L, units * 8L + 13L, units * 2L + 6L, units * 1L + 36L)));
        score += nextOpenDayCharterRestPeriodBeltRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterRestPeriodManifestRes = VTSCharterRestPeriodMapper.exportCharterRestPeriodManifest(units * 3L + 31L, units * 8L + 30L, "B2");
        notes = notes + ("|" + exportCharterRestPeriodManifestRes);
        long batchCountCharterRestPeriodCouponRes = VTSCharterRestPeriodJob.batchCountCharterRestPeriodCoupon(new ArrayList<>(List.of(13L, 16L, 41L, 47L, 83L)), 2743L);
        score += batchCountCharterRestPeriodCouponRes;
        long vetCharterRestPeriodTailMaskRes = VTSCharterRestPeriodValidator.vetCharterRestPeriodTailMask(715L, 955L);
        score += vetCharterRestPeriodTailMaskRes;
        long ageCharterRestPeriodRes = VTSCharterRestPeriod.ageCharterRestPeriod(units * 5L + 39L, units * 6L + 11L);
        score += ageCharterRestPeriodRes;
        String checkCharterRestPeriodFareVerdictRes = VTSCharterRestPeriodValidator.checkCharterRestPeriodFareVerdict(2188L, 482L);
        notes = notes + ("," + checkCharterRestPeriodFareVerdictRes);
        boolean validateCharterRestPeriodPaxRes = VTSCharterRestPeriodValidator.validateCharterRestPeriodPax(87L, 818L);
        if (validateCharterRestPeriodPaxRes) score += 1L;
        boolean respondCharterRestPeriodDispatchAcceptsRes = VTSCharterRestPeriodHandler.respondCharterRestPeriodDispatchAccepts("start", 1704L, 1134L);
        if (respondCharterRestPeriodDispatchAcceptsRes) score += 2L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterRestPeriodCrewScoreRes = VTSCharterRestPeriodPolicy.gradeCharterRestPeriodCrewScore(599L, 1805L, 2215L);
        notes = notes + (";" + gradeCharterRestPeriodCrewScoreRes);
        double reserveFuelKgCharterRestPeriodConnectRes = VTSCharterRestPeriodCalc.reserveFuelKgCharterRestPeriodConnect((double) units * 1.05 + 14.6, (double) units * 3.74 + 1.8, (double) units * 1.49 + 2.0);
        score += (long) reserveFuelKgCharterRestPeriodConnectRes;
        boolean enforceCharterRestPeriodLimitRes = VTSCharterRestPeriod.enforceCharterRestPeriodLimit(74.1, 77.4, 1.2);
        if (enforceCharterRestPeriodLimitRes) score += 3L;
        long missedRunsCharterRestPeriodSectorRes = VTSCharterRestPeriodSchedule.missedRunsCharterRestPeriodSector(units * 8L + 6L, units * 4L + 18L);
        score += missedRunsCharterRestPeriodSectorRes;
        double turnBufferMinCharterRestPeriodTailRes = VTSCharterRestPeriodCalc.turnBufferMinCharterRestPeriodTail((double) units * 1.72 + 15.3, (double) units * 3.09 + 17.3, (double) units * 2.41 + 16.3, (double) units * 3.45 + 28.4);
        score += (long) turnBufferMinCharterRestPeriodTailRes;
        long nextRunCharterRestPeriodDispatchRes = VTSCharterRestPeriodSchedule.nextRunCharterRestPeriodDispatch(1738L);
        score += nextRunCharterRestPeriodDispatchRes;
        double bagExcessFeeCharterRestPeriodTurnRes = VTSCharterRestPeriodCalc.bagExcessFeeCharterRestPeriodTurn((double) units * 1.08 + 4.6, (double) units * 1.37 + 2.5, (double) units * 3.01 + 16.3, (double) units * 1.79 + 4.1);
        score += (long) bagExcessFeeCharterRestPeriodTurnRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterRestPeriodBoardingRes = VTSCharterRestPeriodAdapter.envelopeSumCharterRestPeriodBoarding(new ArrayList<>(List.of(units * 6L + 38L, units * 6L + 23L, units * 2L + 34L, units * 7L + 16L)));
        score += envelopeSumCharterRestPeriodBoardingRes;
        String severityCharterRestPeriodHoldRes = VTSCharterRestPeriodAuditHook.severityCharterRestPeriodHold("desk", 1142L, 2483L);
        notes = notes + (";" + severityCharterRestPeriodHoldRes);
        String summaryCharterRestPeriodDispatchRes = VTSCharterRestPeriodMapper.summaryCharterRestPeriodDispatch(units * 7L + 10L, units * 4L + 33L, "B2");
        notes = notes + ("," + summaryCharterRestPeriodDispatchRes);
        String encodeCharterRestPeriodMileageSlottingRes = VTSCharterRestPeriodAdapter.encodeCharterRestPeriodMileageSlotting(units * 8L + 35L);
        notes = notes + ("|" + encodeCharterRestPeriodMileageSlottingRes);
        boolean validateCharterRestPeriodMealOkRes = VTSCharterRestPeriodValidator.validateCharterRestPeriodMealOk(2487L, 2831L);
        if (validateCharterRestPeriodMealOkRes) score += 4L;
        String auditCharterRestPeriodBeltRes = VTSCharterRestPeriodAuditHook.auditCharterRestPeriodBelt(caseId + "-a", caseId + "-c", units * 6L + 13L, units * 5L + 12L);
        notes = notes + ("," + auditCharterRestPeriodBeltRes);
        long batchCountCharterRestPeriodBagRes = VTSCharterRestPeriodJob.batchCountCharterRestPeriodBag(new ArrayList<>(List.of(15L, 13L, 47L, 82L)), 792L);
        score += batchCountCharterRestPeriodBagRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterRestPeriodRerouteRes = VTSCharterRestPeriodCalc.reserveFuelKgCharterRestPeriodReroute((double) units * 3.89 + 25.8, (double) units * 3.06 + 7.3, (double) units * 0.93 + 10.2);
        score += (long) reserveFuelKgCharterRestPeriodRerouteRes;
        boolean validateCharterRestPeriodGateRes = VTSCharterRestPeriodValidator.validateCharterRestPeriodGate(2037L, 719L);
        if (validateCharterRestPeriodGateRes) score += 9L;
        long sampledSumCharterRestPeriodTailRes = VTSCharterRestPeriodJob.sampledSumCharterRestPeriodTail(new ArrayList<>(List.of(33L, 42L, 81L, 82L, 89L)));
        score += sampledSumCharterRestPeriodTailRes;
        long delayCharterRestPeriodRetryRes = VTSCharterRestPeriod.delayCharterRestPeriodRetry(1478L, 2650L, 2248L);
        score += delayCharterRestPeriodRetryRes;
        String receiveCharterRestPeriodBlockStrictRes = VTSCharterRestPeriodHandler.receiveCharterRestPeriodBlockStrict("tow", 1387L, 37L);
        notes = notes + (";" + receiveCharterRestPeriodBlockStrictRes);
        String rateCharterRestPeriodBlockMemberRes = VTSCharterRestPeriodPolicy.rateCharterRestPeriodBlockMember(units * 3L + 34L, units * 8L + 6L, (units % 2L) == 0L);
        notes = notes + ("|" + rateCharterRestPeriodBlockMemberRes);
        String screenCharterRestPeriodKioskVerdictRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodKioskVerdict(2803L, 966L);
        notes = notes + ("/" + screenCharterRestPeriodKioskVerdictRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterRestPeriodWithinRes = VTSCharterRestPeriod.grantCharterRestPeriodWithin(units * 6L + 36L, units * 5L + 6L, units * 4L + 23L);
        score += grantCharterRestPeriodWithinRes;
        long trendCharterRestPeriodOutlookRes = VTSCharterRestPeriod.trendCharterRestPeriodOutlook(new ArrayList<>(List.of(65L, 1L, 74L, 86L, 44L)), 828L);
        score += trendCharterRestPeriodOutlookRes;
        String routeCharterRestPeriodRadarRes = VTSCharterRestPeriodPolicy.routeCharterRestPeriodRadar(units * 6L + 27L, units * 5L + 22L, units * 9L + 22L);
        notes = notes + (";" + routeCharterRestPeriodRadarRes);
        String snapshotCharterRestPeriodUpgradeRes = VTSCharterRestPeriodMapper.snapshotCharterRestPeriodUpgrade(units * 2L + 18L, units * 8L + 12L);
        notes = notes + ("," + snapshotCharterRestPeriodUpgradeRes);
        long excessCharterRestPeriodLoungeRes = VTSCharterRestPeriodJob.excessCharterRestPeriodLounge(new ArrayList<>(List.of(11L, 90L, 66L, 30L, 52L)), 923L);
        score += excessCharterRestPeriodLoungeRes;
        long nearestCharterRestPeriodPointRes = VTSCharterRestPeriod.nearestCharterRestPeriodPoint(1136L, new ArrayList<>(List.of(48L, 41L, 43L, 50L, 64L)));
        score += nearestCharterRestPeriodPointRes;
        long collapseRepeatsCharterRestPeriodDispatchRes = VTSCharterRestPeriodJob.collapseRepeatsCharterRestPeriodDispatch(new ArrayList<>(List.of(units * 4L + 20L, units * 1L + 14L, units * 6L + 28L)));
        score += collapseRepeatsCharterRestPeriodDispatchRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterRestPeriodSectorScoreRes = VTSCharterRestPeriodPolicy.rateCharterRestPeriodSectorScore(173L, 561L, 998L);
        notes = notes + ("/" + rateCharterRestPeriodSectorScoreRes);
        String trailCharterRestPeriodRes = VTSCharterRestPeriod.trailCharterRestPeriod(caseId + "-a", caseId + "-d", units * 9L + 2L, units * 5L + 38L);
        notes = notes + (";" + trailCharterRestPeriodRes);
        boolean checkCharterRestPeriodTailOkRes = VTSCharterRestPeriodValidator.checkCharterRestPeriodTailOk(987L, 618L);
        if (checkCharterRestPeriodTailOkRes) score += 3L;
        String screenCharterRestPeriodApronNotesRes = VTSCharterRestPeriodValidator.screenCharterRestPeriodApronNotes(units * 4L + 15L, units * 2L + 30L);
        notes = notes + ("/" + screenCharterRestPeriodApronNotesRes);
        long carryOverCharterRestPeriodRes = VTSCharterRestPeriod.carryOverCharterRestPeriod(1075L, 2611L, 1533L);
        score += carryOverCharterRestPeriodRes;
        String exportCharterRestPeriodKioskRes = VTSCharterRestPeriodMapper.exportCharterRestPeriodKiosk(units * 5L + 11L, units * 3L + 8L, "B2");
        notes = notes + (";" + exportCharterRestPeriodKioskRes);
        double bagExcessFeeCharterRestPeriodFareRes = VTSCharterRestPeriodCalc.bagExcessFeeCharterRestPeriodFare((double) units * 2.76 + 14.0, (double) units * 3.83 + 10.2, (double) units * 1.81 + 2.9, (double) units * 2.05 + 10.5);
        score += (long) bagExcessFeeCharterRestPeriodFareRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterRestPeriodRes = VTSCharterRestPeriod.isDuplicateCharterRestPeriod(new ArrayList<>(List.of(units * 2L + 14L, units * 6L + 13L, units * 4L + 27L)), units * 4L + 32L, units * 5L + 31L);
        if (isDuplicateCharterRestPeriodRes) score += 8L;
        long batchCountCharterRestPeriodRadarRes = VTSCharterRestPeriodJob.batchCountCharterRestPeriodRadar(new ArrayList<>(List.of(84L, 76L, 71L)), 1189L);
        score += batchCountCharterRestPeriodRadarRes;
        long reconcileCharterRestPeriodRes = VTSCharterRestPeriod.reconcileCharterRestPeriod(new ArrayList<>(List.of(units * 6L + 21L, units * 7L + 17L, units * 9L + 36L)), new ArrayList<>(List.of(units * 8L + 18L, units * 9L + 17L, units * 2L + 5L, units * 7L + 24L)), units * 5L + 32L);
        score += reconcileCharterRestPeriodRes;
        long nextOpenDayCharterRestPeriodRerouteRes = VTSCharterRestPeriodSchedule.nextOpenDayCharterRestPeriodReroute(519L, new ArrayList<>(List.of(42L, 72L, 67L, 9L, 2L)));
        score += nextOpenDayCharterRestPeriodRerouteRes;
        String stampCharterRestPeriodRes = VTSCharterRestPeriod.stampCharterRestPeriod(caseId + "-d", caseId + "-a", units * 8L + 18L, units * 2L + 9L);
        notes = notes + ("/" + stampCharterRestPeriodRes);
        long bestOfferCharterRestPeriodRes = VTSCharterRestPeriod.bestOfferCharterRestPeriod(units * 2L + 27L, units * 6L + 35L, (units % 2L) == 0L);
        score += bestOfferCharterRestPeriodRes;
        List<Long> tallyBandsCharterRestPeriodCouponRes = VTSCharterRestPeriodJob.tallyBandsCharterRestPeriodCoupon(new ArrayList<>(List.of(units * 9L + 39L, units * 8L + 6L, units * 3L + 38L, units * 2L + 39L)));
        score += tallyBandsCharterRestPeriodCouponRes.size();
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterRestPeriod review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterRestPeriodRampMemberRes = VTSCharterRestPeriodPolicy.classifyCharterRestPeriodRampMember(units * 4L + 24L, units * 7L + 30L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterRestPeriodRampMemberRes);
        double tripFuelKgCharterRestPeriodFuelRes = VTSCharterRestPeriodCalc.tripFuelKgCharterRestPeriodFuel((double) units * 2.26 + 26.7, (double) units * 0.98 + 7.1, (double) units * 0.58 + 25.0, (double) units * 1.05 + 4.1);
        score += (long) tripFuelKgCharterRestPeriodFuelRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterRestPeriod(String caseId, long units) {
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
