package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterCrewMember: runs every rule and layer of the entity in steps. */
public final class VTSCharterCrewMemberReview {
    private VTSCharterCrewMemberReview() {}

    // CharterCrewMember review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterCrewMemberBagRes = VTSCharterCrewMemberSchedule.windowNowCharterCrewMemberBag(units * 1L + 7L, units * 2L + 24L);
        notes = notes + ("/" + windowNowCharterCrewMemberBagRes);
        long nextRunCharterCrewMemberUpgradeRes = VTSCharterCrewMemberSchedule.nextRunCharterCrewMemberUpgrade(36L);
        score += nextRunCharterCrewMemberUpgradeRes;
        boolean canProcessCharterCrewMemberRes = VTSCharterCrewMember.canProcessCharterCrewMember(units * 2L + 29L, units * 4L + 21L, units * 4L + 38L);
        if (canProcessCharterCrewMemberRes) score += 3L;
        long countOverCharterCrewMemberRes = VTSCharterCrewMember.countOverCharterCrewMember(new ArrayList<>(List.of(71L, 62L, 58L, 50L)), 538L);
        score += countOverCharterCrewMemberRes;
        long batchCountCharterCrewMemberTurnRes = VTSCharterCrewMemberJob.batchCountCharterCrewMemberTurn(new ArrayList<>(List.of(24L, 87L, 36L)), 662L);
        score += batchCountCharterCrewMemberTurnRes;
        String calendarCharterCrewMemberRes = VTSCharterCrewMember.calendarCharterCrewMember(964L, 5L);
        notes = notes + ("/" + calendarCharterCrewMemberRes);
        double crewDutyHoursCharterCrewMemberPaxRes = VTSCharterCrewMemberCalc.crewDutyHoursCharterCrewMemberPax((double) units * 3.44 + 22.9, (double) units * 0.62 + 1.8, (double) units * 0.84 + 25.8);
        score += (long) crewDutyHoursCharterCrewMemberPaxRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterCrewMemberHoldRes = VTSCharterCrewMemberMapper.viewCharterCrewMemberHold(units * 1L + 21L, "B2", units * 1L + 11L);
        notes = notes + ("|" + viewCharterCrewMemberHoldRes);
        String receiveCharterCrewMemberHangarRes = VTSCharterCrewMemberHandler.receiveCharterCrewMemberHangar("leave", 2449L);
        notes = notes + ("|" + receiveCharterCrewMemberHangarRes);
        boolean screenCharterCrewMemberSectorOkRes = VTSCharterCrewMemberValidator.screenCharterCrewMemberSectorOk(units * 5L + 8L, units * 6L + 6L);
        if (screenCharterCrewMemberSectorOkRes) score += 3L;
        String trailCharterCrewMemberHoldRes = VTSCharterCrewMemberAuditHook.trailCharterCrewMemberHold("agent", "agent", 1633L, 2857L);
        notes = notes + ("/" + trailCharterCrewMemberHoldRes);
        String checkCharterCrewMemberFareVerdictRes = VTSCharterCrewMemberValidator.checkCharterCrewMemberFareVerdict(2395L, 2763L);
        notes = notes + ("/" + checkCharterCrewMemberFareVerdictRes);
        long decayedCharterCrewMemberBalanceRes = VTSCharterCrewMember.decayedCharterCrewMemberBalance(1791L, 1800L);
        score += decayedCharterCrewMemberBalanceRes;
        String gaugeCharterCrewMemberFillRes = VTSCharterCrewMember.gaugeCharterCrewMemberFill(units * 1L + 36L, units * 2L + 36L);
        notes = notes + ("," + gaugeCharterCrewMemberFillRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterCrewMemberCrewWeightRes = VTSCharterCrewMemberHandler.receiveCharterCrewMemberCrewWeight("dispatch", 1920L, 1903L);
        score += receiveCharterCrewMemberCrewWeightRes;
        long escalateCharterCrewMemberRes = VTSCharterCrewMember.escalateCharterCrewMember(1986L, 2292L);
        score += escalateCharterCrewMemberRes;
        boolean withinLimitCharterCrewMemberRes = VTSCharterCrewMember.withinLimitCharterCrewMember((double) units * 1.7 + 1.3, (double) units * 1.78 + 7.7, (double) units * 2.08 + 24.3);
        if (withinLimitCharterCrewMemberRes) score += 1L;
        String stampCharterCrewMemberGalleyGateRes = VTSCharterCrewMemberAuditHook.stampCharterCrewMemberGalleyGate(caseId + "-b", caseId + "-d", units * 9L + 14L, units * 6L + 5L);
        notes = notes + (";" + stampCharterCrewMemberGalleyGateRes);
        String reactCharterCrewMemberSlotStrictRes = VTSCharterCrewMemberHandler.reactCharterCrewMemberSlotStrict("bag", 897L, 16L);
        notes = notes + (";" + reactCharterCrewMemberSlotStrictRes);
        long validateCharterCrewMemberBoardingErrorsRes = VTSCharterCrewMemberValidator.validateCharterCrewMemberBoardingErrors(765L, 2114L);
        score += validateCharterCrewMemberBoardingErrorsRes;
        long vetCharterCrewMemberKioskMaskRes = VTSCharterCrewMemberValidator.vetCharterCrewMemberKioskMask(1713L, 248L);
        score += vetCharterCrewMemberKioskMaskRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterCrewMemberMealRes = VTSCharterCrewMemberJob.longestStreakCharterCrewMemberMeal(new ArrayList<>(List.of(41L, 38L, 26L, 4L)), 189L);
        score += longestStreakCharterCrewMemberMealRes;
        String judgeCharterCrewMemberHoldRes = VTSCharterCrewMemberPolicy.judgeCharterCrewMemberHold(1549L, 1930L, 1632L);
        notes = notes + ("|" + judgeCharterCrewMemberHoldRes);
        boolean screenCharterCrewMemberUpgradeRes = VTSCharterCrewMemberValidator.screenCharterCrewMemberUpgrade(2121L, 31L);
        if (screenCharterCrewMemberUpgradeRes) score += 4L;
        long parityCharterCrewMemberRes = VTSCharterCrewMember.parityCharterCrewMember(735L);
        score += parityCharterCrewMemberRes;
        long nextRunCharterCrewMemberConnectRes = VTSCharterCrewMemberSchedule.nextRunCharterCrewMemberConnect(634L);
        score += nextRunCharterCrewMemberConnectRes;
        String wrapCharterCrewMemberCrewRes = VTSCharterCrewMemberAdapter.wrapCharterCrewMemberCrew("LOUNGE", 2526L);
        notes = notes + (";" + wrapCharterCrewMemberCrewRes);
        String rateCharterCrewMemberMealScoreRes = VTSCharterCrewMemberPolicy.rateCharterCrewMemberMealScore(2933L, 2985L, 2445L);
        notes = notes + ("|" + rateCharterCrewMemberMealScoreRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterCrewMemberBagRes = VTSCharterCrewMemberCalc.crewDutyHoursCharterCrewMemberBag((double) units * 1.91 + 15.8, (double) units * 1.89 + 3.8, (double) units * 3.25 + 3.2);
        score += (long) crewDutyHoursCharterCrewMemberBagRes;
        boolean isDueCharterCrewMemberDispatchRes = VTSCharterCrewMemberSchedule.isDueCharterCrewMemberDispatch(units * 1L + 29L, units * 8L + 9L, units * 4L + 12L);
        if (isDueCharterCrewMemberDispatchRes) score += 5L;
        long accrueLateCharterCrewMemberRes = VTSCharterCrewMember.accrueLateCharterCrewMember(246L, 2523L);
        score += accrueLateCharterCrewMemberRes;
        long bandIndexCharterCrewMemberRes = VTSCharterCrewMember.bandIndexCharterCrewMember(units * 9L + 4L, new ArrayList<>(List.of(units * 5L + 40L, units * 7L + 9L, units * 3L + 26L, units * 6L + 9L)));
        score += bandIndexCharterCrewMemberRes;
        String classifyCharterCrewMemberPushbackMemberRes = VTSCharterCrewMemberPolicy.classifyCharterCrewMemberPushbackMember(units * 4L + 2L, units * 6L + 29L, (units % 2L) == 0L);
        notes = notes + ("|" + classifyCharterCrewMemberPushbackMemberRes);
        String wrapCharterCrewMemberUpliftRes = VTSCharterCrewMemberAdapter.wrapCharterCrewMemberUplift("UPLIFT", units * 4L + 2L);
        notes = notes + ("/" + wrapCharterCrewMemberUpliftRes);
        String labelCharterCrewMemberFuelRes = VTSCharterCrewMemberMapper.labelCharterCrewMemberFuel("B2", units * 6L + 26L, units * 1L + 36L);
        notes = notes + ("," + labelCharterCrewMemberFuelRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCharterCrewMemberRes = VTSCharterCrewMember.apportionCharterCrewMember(63L, 1728L, 2327L);
        score += apportionCharterCrewMemberRes;
        long delayCharterCrewMemberRetryRes = VTSCharterCrewMember.delayCharterCrewMemberRetry(2229L, 931L, 1408L);
        score += delayCharterCrewMemberRetryRes;
        long excessCharterCrewMemberCargoRes = VTSCharterCrewMemberJob.excessCharterCrewMemberCargo(new ArrayList<>(List.of(42L, 49L, 20L)), 1153L);
        score += excessCharterCrewMemberCargoRes;
        String viewCharterCrewMemberCabinRes = VTSCharterCrewMemberMapper.viewCharterCrewMemberCabin(units * 9L + 39L, units * 7L + 12L);
        notes = notes + ("/" + viewCharterCrewMemberCabinRes);
        long handleCharterCrewMemberLoungeAmountRes = VTSCharterCrewMemberHandler.handleCharterCrewMemberLoungeAmount("unknown", 1621L, 471L);
        score += handleCharterCrewMemberLoungeAmountRes;
        String decideCharterCrewMemberBagTreeRes = VTSCharterCrewMemberPolicy.decideCharterCrewMemberBagTree(304L, 2741L, 1146L);
        notes = notes + (";" + decideCharterCrewMemberBagTreeRes);
        String stampCharterCrewMemberRes = VTSCharterCrewMember.stampCharterCrewMember("desk", "batch", 1473L, 2885L);
        notes = notes + ("," + stampCharterCrewMemberRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterCrewMemberRerouteRes = VTSCharterCrewMemberAdapter.wrapCharterCrewMemberReroute("SLOT", 1294L);
        notes = notes + ("," + wrapCharterCrewMemberRerouteRes);
        String routeCharterCrewMemberBagScoreRes = VTSCharterCrewMemberPolicy.routeCharterCrewMemberBagScore(units * 5L + 20L, units * 8L + 4L, units * 1L + 38L);
        notes = notes + ("|" + routeCharterCrewMemberBagScoreRes);
        long receiveCharterCrewMemberBlockWeightRes = VTSCharterCrewMemberHandler.receiveCharterCrewMemberBlockWeight("leave", 212L, 1738L);
        score += receiveCharterCrewMemberBlockWeightRes;
        String wrapCharterCrewMemberHangarRes = VTSCharterCrewMemberAdapter.wrapCharterCrewMemberHangar("MANIFEST", 1711L);
        notes = notes + (";" + wrapCharterCrewMemberHangarRes);
        List<Long> chunkByLoadCharterCrewMemberBoardingRes = VTSCharterCrewMemberJob.chunkByLoadCharterCrewMemberBoarding(new ArrayList<>(List.of(53L, 64L, 34L, 56L)), 2966L);
        score += chunkByLoadCharterCrewMemberBoardingRes.size();
        String summaryCharterCrewMemberSlottingRes = VTSCharterCrewMemberMapper.summaryCharterCrewMemberSlotting("", units * 4L + 24L);
        notes = notes + ("/" + summaryCharterCrewMemberSlottingRes);
        long checkDigitCharterCrewMemberRes = VTSCharterCrewMember.checkDigitCharterCrewMember(units * 9L + 40L);
        score += checkDigitCharterCrewMemberRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterCrewMemberRampAmountRes = VTSCharterCrewMemberHandler.absorbCharterCrewMemberRampAmount("unknown", units * 5L + 17L, units * 2L + 35L);
        score += absorbCharterCrewMemberRampAmountRes;
        long decodeCharterCrewMemberFuelRes = VTSCharterCrewMemberAdapter.decodeCharterCrewMemberFuel("CONNECT");
        score += decodeCharterCrewMemberFuelRes;
        boolean checkCharterCrewMemberBeltRes = VTSCharterCrewMemberValidator.checkCharterCrewMemberBelt(2922L, 134L);
        if (checkCharterCrewMemberBeltRes) score += 9L;
        String classifyCharterCrewMemberPaxMemberRes = VTSCharterCrewMemberPolicy.classifyCharterCrewMemberPaxMember(units * 5L + 20L, units * 5L + 15L, (units % 2L) == 1L);
        notes = notes + ("/" + classifyCharterCrewMemberPaxMemberRes);
        long dominantCharterCrewMemberLineRes = VTSCharterCrewMember.dominantCharterCrewMemberLine(new ArrayList<>(List.of(units * 8L + 18L, units * 2L + 37L, units * 2L + 8L, units * 3L + 20L)), new ArrayList<>(List.of(units * 4L + 35L, units * 9L + 21L, units * 8L + 37L, units * 5L + 31L)));
        score += dominantCharterCrewMemberLineRes;
        String digestCharterCrewMemberDeiceRes = VTSCharterCrewMemberMapper.digestCharterCrewMemberDeice("A1", units * 7L + 26L, units * 5L + 24L);
        notes = notes + (";" + digestCharterCrewMemberDeiceRes);
        long approvalForCharterCrewMemberRes = VTSCharterCrewMember.approvalForCharterCrewMember(624L, 1231L);
        score += approvalForCharterCrewMemberRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterCrewMemberManifestRes = VTSCharterCrewMemberAdapter.negotiateCharterCrewMemberManifest(2277L, "REROUTE");
        notes = notes + (";" + negotiateCharterCrewMemberManifestRes);
        boolean isDueCharterCrewMemberCargoRes = VTSCharterCrewMemberSchedule.isDueCharterCrewMemberCargo(1581L, 1030L, 643L);
        if (isDueCharterCrewMemberCargoRes) score += 5L;
        String settledStateCharterCrewMemberRes = VTSCharterCrewMember.settledStateCharterCrewMember(new ArrayList<>(List.of(units * 4L + 25L, units * 5L + 12L, units * 4L + 2L, units * 8L + 14L)));
        notes = notes + (";" + settledStateCharterCrewMemberRes);
        String rateCharterCrewMemberUpgradeMemberRes = VTSCharterCrewMemberPolicy.rateCharterCrewMemberUpgradeMember(units * 6L + 16L, units * 2L + 31L, (units % 2L) == 1L);
        notes = notes + (";" + rateCharterCrewMemberUpgradeMemberRes);
        double reserveFuelKgCharterCrewMemberTailRes = VTSCharterCrewMemberCalc.reserveFuelKgCharterCrewMemberTail((double) units * 1.41 + 15.5, (double) units * 3.83 + 13.7, (double) units * 1.41 + 11.5);
        score += (long) reserveFuelKgCharterCrewMemberTailRes;
        long overflowCostCharterCrewMemberRes = VTSCharterCrewMember.overflowCostCharterCrewMember(units * 4L + 13L, units * 4L + 9L);
        score += overflowCostCharterCrewMemberRes;
        String decideCharterCrewMemberTowLadderRes = VTSCharterCrewMemberPolicy.decideCharterCrewMemberTowLadder(units * 3L + 16L, units * 7L + 30L);
        notes = notes + ("|" + decideCharterCrewMemberTowLadderRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCharterCrewMemberRes = VTSCharterCrewMember.ageCharterCrewMember(units * 2L + 31L, units * 6L + 37L);
        score += ageCharterCrewMemberRes;
        long roundedPriceCharterCrewMemberRes = VTSCharterCrewMember.roundedPriceCharterCrewMember(units * 6L + 18L, units * 2L + 6L, (units % 2L) == 0L);
        score += roundedPriceCharterCrewMemberRes;
        String labelCharterCrewMemberBeltRes = VTSCharterCrewMemberMapper.labelCharterCrewMemberBelt(units * 9L + 14L, "");
        notes = notes + ("/" + labelCharterCrewMemberBeltRes);
        double takeoffMassKgCharterCrewMemberMileageRes = VTSCharterCrewMemberCalc.takeoffMassKgCharterCrewMemberMileage((double) units * 3.61 + 6.3, (double) units * 1.22 + 4.9, (double) units * 1.62 + 7.4, (double) units * 3.87 + 10.6);
        score += (long) takeoffMassKgCharterCrewMemberMileageRes;
        String stateOfServiceCharterCrewMemberRes = VTSCharterCrewMember.stateOfServiceCharterCrewMember(1470L, 2627L);
        notes = notes + ("/" + stateOfServiceCharterCrewMemberRes);
        String encodeCharterCrewMemberStandRes = VTSCharterCrewMemberAdapter.encodeCharterCrewMemberStand(355L);
        notes = notes + (";" + encodeCharterCrewMemberStandRes);
        String checkpointCharterCrewMemberApronRes = VTSCharterCrewMemberAuditHook.checkpointCharterCrewMemberApron("agent", 485L);
        notes = notes + (";" + checkpointCharterCrewMemberApronRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterCrewMemberDispatchMemberRes = VTSCharterCrewMemberPolicy.judgeCharterCrewMemberDispatchMember(units * 2L + 15L, units * 3L + 30L, (units % 2L) == 0L);
        notes = notes + ("," + judgeCharterCrewMemberDispatchMemberRes);
        long nextOpenDayCharterCrewMemberDeiceRes = VTSCharterCrewMemberSchedule.nextOpenDayCharterCrewMemberDeice(units * 7L + 4L, new ArrayList<>(List.of(units * 7L + 30L, units * 2L + 25L, units * 9L + 5L)));
        score += nextOpenDayCharterCrewMemberDeiceRes;
        String labelCharterCrewMemberBeltSlotRes = VTSCharterCrewMemberMapper.labelCharterCrewMemberBeltSlot("A1", units * 9L + 7L);
        notes = notes + (";" + labelCharterCrewMemberBeltSlotRes);
        long fairShareCharterCrewMemberRes = VTSCharterCrewMember.fairShareCharterCrewMember(1064L, 201L);
        score += fairShareCharterCrewMemberRes;
        String checkCharterCrewMemberHangarNotesRes = VTSCharterCrewMemberValidator.checkCharterCrewMemberHangarNotes(2225L, 2527L);
        notes = notes + ("/" + checkCharterCrewMemberHangarNotesRes);
        long collapseRepeatsCharterCrewMemberKioskRes = VTSCharterCrewMemberJob.collapseRepeatsCharterCrewMemberKiosk(new ArrayList<>(List.of(55L, 5L, 7L, 18L)));
        score += collapseRepeatsCharterCrewMemberKioskRes;
        long longestStreakCharterCrewMemberUpgradeRes = VTSCharterCrewMemberJob.longestStreakCharterCrewMemberUpgrade(new ArrayList<>(List.of(units * 5L + 31L, units * 2L + 2L, units * 4L + 27L, units * 5L + 23L)), units * 3L + 10L);
        score += longestStreakCharterCrewMemberUpgradeRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterCrewMemberRadarRes = VTSCharterCrewMemberCalc.turnBufferMinCharterCrewMemberRadar((double) units * 0.6 + 13.0, (double) units * 2.66 + 18.1, (double) units * 1.97 + 19.4, (double) units * 0.91 + 24.3);
        score += (long) turnBufferMinCharterCrewMemberRadarRes;
        long sampledSumCharterCrewMemberFuelRes = VTSCharterCrewMemberJob.sampledSumCharterCrewMemberFuel(new ArrayList<>(List.of(units * 6L + 9L, units * 6L + 15L, units * 5L + 31L, units * 8L + 36L)));
        score += sampledSumCharterCrewMemberFuelRes;
        String wrapCharterCrewMemberBlockRes = VTSCharterCrewMemberAdapter.wrapCharterCrewMemberBlock("BELT", units * 5L + 13L);
        notes = notes + ("/" + wrapCharterCrewMemberBlockRes);
        double turnBufferMinCharterCrewMemberTowRes = VTSCharterCrewMemberCalc.turnBufferMinCharterCrewMemberTow((double) units * 2.06 + 10.7, (double) units * 1.11 + 8.7, (double) units * 2.51 + 25.2, (double) units * 3.81 + 22.6);
        score += (long) turnBufferMinCharterCrewMemberTowRes;
        boolean vetCharterCrewMemberLoungeOkRes = VTSCharterCrewMemberValidator.vetCharterCrewMemberLoungeOk(2404L, 2926L);
        if (vetCharterCrewMemberLoungeOkRes) score += 4L;
        String encodeCharterCrewMemberDispatchRes = VTSCharterCrewMemberAdapter.encodeCharterCrewMemberDispatch(280L);
        notes = notes + (";" + encodeCharterCrewMemberDispatchRes);
        String routeCharterCrewMemberRadarMemberRes = VTSCharterCrewMemberPolicy.routeCharterCrewMemberRadarMember(1811L, 1776L, true);
        notes = notes + ("|" + routeCharterCrewMemberRadarMemberRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterCrewMemberKioskRes = VTSCharterCrewMemberMapper.labelCharterCrewMemberKiosk("B2", units * 8L + 1L);
        notes = notes + (";" + labelCharterCrewMemberKioskRes);
        long checkCharterCrewMemberFareErrorsRes = VTSCharterCrewMemberValidator.checkCharterCrewMemberFareErrors(units * 8L + 4L, units * 4L + 26L);
        score += checkCharterCrewMemberFareErrorsRes;
        boolean isDueCharterCrewMemberDeiceRes = VTSCharterCrewMemberSchedule.isDueCharterCrewMemberDeice(units * 8L + 39L, units * 7L + 19L, units * 5L + 16L);
        if (isDueCharterCrewMemberDeiceRes) score += 5L;
        String stampCharterCrewMemberGalleyRes = VTSCharterCrewMemberAuditHook.stampCharterCrewMemberGalley(caseId + "-a", caseId + "-a", units * 6L + 20L, units * 4L + 25L);
        notes = notes + ("/" + stampCharterCrewMemberGalleyRes);
        long excessCharterCrewMemberPaxRes = VTSCharterCrewMemberJob.excessCharterCrewMemberPax(new ArrayList<>(List.of(units * 1L + 6L, units * 9L + 6L, units * 5L + 30L)), units * 1L + 4L);
        score += excessCharterCrewMemberPaxRes;
        String negotiateCharterCrewMemberApronRes = VTSCharterCrewMemberAdapter.negotiateCharterCrewMemberApron(2736L, "SLOTTING");
        notes = notes + ("|" + negotiateCharterCrewMemberApronRes);
        boolean enforceCharterCrewMemberLimitRes = VTSCharterCrewMember.enforceCharterCrewMemberLimit(6.4, 78.7, 104.8);
        if (enforceCharterCrewMemberLimitRes) score += 2L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterCrewMemberPalletRes = VTSCharterCrewMemberCalc.loadFactorPctCharterCrewMemberPallet((double) units * 2.14 + 21.7, (double) units * 0.59 + 30.0);
        score += (long) loadFactorPctCharterCrewMemberPalletRes;
        String gradeCharterCrewMemberPushbackLadderRes = VTSCharterCrewMemberPolicy.gradeCharterCrewMemberPushbackLadder(990L, 595L);
        notes = notes + ("/" + gradeCharterCrewMemberPushbackLadderRes);
        long routeApprovalCharterCrewMemberRes = VTSCharterCrewMember.routeApprovalCharterCrewMember(520L, 1425L);
        score += routeApprovalCharterCrewMemberRes;
        double tripFuelKgCharterCrewMemberHoldRes = VTSCharterCrewMemberCalc.tripFuelKgCharterCrewMemberHold((double) units * 1.14 + 17.7, (double) units * 2.25 + 29.0, (double) units * 3.91 + 24.7, (double) units * 1.24 + 6.0);
        score += (long) tripFuelKgCharterCrewMemberHoldRes;
        double delayCompensationCharterCrewMemberBlockRes = VTSCharterCrewMemberCalc.delayCompensationCharterCrewMemberBlock((double) units * 2.54 + 16.5, (double) units * 1.4 + 17.9, (double) units * 3.66 + 8.0, (double) units * 0.56 + 24.7, (double) units * 0.66 + 5.1);
        score += (long) delayCompensationCharterCrewMemberBlockRes;
        boolean flagRepeatCharterCrewMemberRes = VTSCharterCrewMember.flagRepeatCharterCrewMember(new ArrayList<>(List.of(units * 4L + 16L, units * 8L + 23L, units * 1L + 39L)), units * 7L + 30L, units * 2L + 28L);
        if (flagRepeatCharterCrewMemberRes) score += 8L;
        String checkpointCharterCrewMemberHoldRes = VTSCharterCrewMemberAuditHook.checkpointCharterCrewMemberHold("agent", 2073L);
        notes = notes + (";" + checkpointCharterCrewMemberHoldRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterCrewMemberFuelMemberRes = VTSCharterCrewMemberPolicy.rateCharterCrewMemberFuelMember(2174L, 493L, false);
        notes = notes + (";" + rateCharterCrewMemberFuelMemberRes);
        String vetCharterCrewMemberDeiceVerdictRes = VTSCharterCrewMemberValidator.vetCharterCrewMemberDeiceVerdict(units * 7L + 14L, units * 9L + 37L);
        notes = notes + ("|" + vetCharterCrewMemberDeiceVerdictRes);
        String digestCharterCrewMemberUpgradeRes = VTSCharterCrewMemberMapper.digestCharterCrewMemberUpgrade(units * 2L + 34L, units * 4L + 19L);
        notes = notes + (";" + digestCharterCrewMemberUpgradeRes);
        long batchCountCharterCrewMemberDeiceRes = VTSCharterCrewMemberJob.batchCountCharterCrewMemberDeice(new ArrayList<>(List.of(28L, 82L, 52L)), 2880L);
        score += batchCountCharterCrewMemberDeiceRes;
        long spreadOfCharterCrewMemberTailRes = VTSCharterCrewMemberJob.spreadOfCharterCrewMemberTail(new ArrayList<>(List.of(units * 9L + 30L, units * 1L + 11L, units * 2L + 19L, units * 5L + 28L)));
        score += spreadOfCharterCrewMemberTailRes;
        List<Long> chunkByLoadCharterCrewMemberPalletRes = VTSCharterCrewMemberJob.chunkByLoadCharterCrewMemberPallet(new ArrayList<>(List.of(66L, 79L, 73L)), 1340L);
        score += chunkByLoadCharterCrewMemberPalletRes.size();
        String stampCharterCrewMemberLoadRes = VTSCharterCrewMemberAuditHook.stampCharterCrewMemberLoad(caseId + "-b", caseId + "-c", units * 6L + 29L, units * 3L + 2L);
        notes = notes + ("/" + stampCharterCrewMemberLoadRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long priceCharterCrewMemberManifestRatioRes = VTSCharterCrewMember.priceCharterCrewMemberManifestRatio(334L);
        score += priceCharterCrewMemberManifestRatioRes;
        long longestStreakCharterCrewMemberFuelRes = VTSCharterCrewMemberJob.longestStreakCharterCrewMemberFuel(new ArrayList<>(List.of(units * 7L + 12L, units * 9L + 3L, units * 6L + 37L)), units * 6L + 28L);
        score += longestStreakCharterCrewMemberFuelRes;
        String stampCharterCrewMemberSlotRes = VTSCharterCrewMemberAuditHook.stampCharterCrewMemberSlot("desk", "desk", 2212L, 2811L);
        notes = notes + ("/" + stampCharterCrewMemberSlotRes);
        long tallyCharterCrewMemberManifestRatioRes = VTSCharterCrewMember.tallyCharterCrewMemberManifestRatio(units * 6L + 12L);
        score += tallyCharterCrewMemberManifestRatioRes;
        long luhnCharterCrewMemberReferenceRes = VTSCharterCrewMember.luhnCharterCrewMemberReference(units * 2L + 24L);
        score += luhnCharterCrewMemberReferenceRes;
        long missedRunsCharterCrewMemberPushbackRes = VTSCharterCrewMemberSchedule.missedRunsCharterCrewMemberPushback(units * 4L + 40L, units * 3L + 10L);
        score += missedRunsCharterCrewMemberPushbackRes;
        boolean isDueCharterCrewMemberBlockRes = VTSCharterCrewMemberSchedule.isDueCharterCrewMemberBlock(units * 7L + 24L, units * 5L + 4L, units * 8L + 26L);
        if (isDueCharterCrewMemberBlockRes) score += 9L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterCrewMemberPalletMemberRes = VTSCharterCrewMemberPolicy.gradeCharterCrewMemberPalletMember(2999L, 2261L, true);
        notes = notes + ("," + gradeCharterCrewMemberPalletMemberRes);
        long absorbCharterCrewMemberBagAmountRes = VTSCharterCrewMemberHandler.absorbCharterCrewMemberBagAmount("deice", units * 6L + 30L, units * 1L + 29L);
        score += absorbCharterCrewMemberBagAmountRes;
        long longestStreakCharterCrewMemberGateRes = VTSCharterCrewMemberJob.longestStreakCharterCrewMemberGate(new ArrayList<>(List.of(88L, 26L, 13L, 59L)), 2473L);
        score += longestStreakCharterCrewMemberGateRes;
        double crewDutyHoursCharterCrewMemberCargoRes = VTSCharterCrewMemberCalc.crewDutyHoursCharterCrewMemberCargo((double) units * 3.7 + 18.6, (double) units * 1.21 + 25.0, (double) units * 0.84 + 20.6);
        score += (long) crewDutyHoursCharterCrewMemberCargoRes;
        double deiceFluidLitresCharterCrewMemberTaxiRes = VTSCharterCrewMemberCalc.deiceFluidLitresCharterCrewMemberTaxi((double) units * 2.83 + 23.4, (double) units * 2.52 + 19.1, (double) units * 3.1 + 5.1);
        score += (long) deiceFluidLitresCharterCrewMemberTaxiRes;
        long quoteCharterCrewMemberCharterWeightRes = VTSCharterCrewMember.quoteCharterCrewMemberCharterWeight(units * 1L + 30L);
        score += quoteCharterCrewMemberCharterWeightRes;
        long cappedAverageCharterCrewMemberRes = VTSCharterCrewMember.cappedAverageCharterCrewMember(new ArrayList<>(List.of(72L, 25L, 25L)), new ArrayList<>(List.of(31L, 57L, 26L, 89L, 69L)));
        score += cappedAverageCharterCrewMemberRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterCrewMemberBlockRes = VTSCharterCrewMemberJob.excessCharterCrewMemberBlock(new ArrayList<>(List.of(63L, 15L, 64L, 74L, 46L)), 110L);
        score += excessCharterCrewMemberBlockRes;
        String gradeCharterCrewMemberPalletRes = VTSCharterCrewMemberPolicy.gradeCharterCrewMemberPallet(637L, 210L, 1954L);
        notes = notes + (";" + gradeCharterCrewMemberPalletRes);
        boolean isEligibleCharterCrewMemberRes = VTSCharterCrewMember.isEligibleCharterCrewMember(units * 7L + 30L, units * 9L + 13L, units * 2L + 7L);
        if (isEligibleCharterCrewMemberRes) score += 4L;
        long compoundCharterCrewMemberPenaltyRes = VTSCharterCrewMember.compoundCharterCrewMemberPenalty(615L, 606L);
        score += compoundCharterCrewMemberPenaltyRes;
        long batchCountCharterCrewMemberCrewRes = VTSCharterCrewMemberJob.batchCountCharterCrewMemberCrew(new ArrayList<>(List.of(42L, 22L, 20L)), 439L);
        score += batchCountCharterCrewMemberCrewRes;
        long nextRunCharterCrewMemberApronRes = VTSCharterCrewMemberSchedule.nextRunCharterCrewMemberApron(units * 2L + 26L);
        score += nextRunCharterCrewMemberApronRes;
        double loadFactorPctCharterCrewMemberTowRes = VTSCharterCrewMemberCalc.loadFactorPctCharterCrewMemberTow((double) units * 3.81 + 3.2, (double) units * 1.82 + 1.4);
        score += (long) loadFactorPctCharterCrewMemberTowRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreCharterCrewMemberRes = VTSCharterCrewMember.scoreCharterCrewMember(1583L, 265L, 2995L, true);
        score += scoreCharterCrewMemberRes;
        double bagExcessFeeCharterCrewMemberBeltRes = VTSCharterCrewMemberCalc.bagExcessFeeCharterCrewMemberBelt((double) units * 3.71 + 24.8, (double) units * 2.97 + 3.9, (double) units * 1.26 + 17.1, (double) units * 0.94 + 8.1);
        score += (long) bagExcessFeeCharterCrewMemberBeltRes;
        long decodeCharterCrewMemberBagRes = VTSCharterCrewMemberAdapter.decodeCharterCrewMemberBag("HOLD");
        score += decodeCharterCrewMemberBagRes;
        String gradeCharterCrewMemberManifestLadderRes = VTSCharterCrewMemberPolicy.gradeCharterCrewMemberManifestLadder(320L, 1060L);
        notes = notes + ("|" + gradeCharterCrewMemberManifestLadderRes);
        String negotiateCharterCrewMemberTurnRes = VTSCharterCrewMemberAdapter.negotiateCharterCrewMemberTurn(2582L, "ON_LEAVE");
        notes = notes + ("/" + negotiateCharterCrewMemberTurnRes);
        long handleCharterCrewMemberBlockWeightRes = VTSCharterCrewMemberHandler.handleCharterCrewMemberBlockWeight("unknown", units * 4L + 37L, units * 1L + 17L);
        score += handleCharterCrewMemberBlockWeightRes;
        String routeCharterCrewMemberBoardingTreeRes = VTSCharterCrewMemberPolicy.routeCharterCrewMemberBoardingTree(1147L, 1026L, 883L);
        notes = notes + ("|" + routeCharterCrewMemberBoardingTreeRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterCrewMemberBoardingWeightRes = VTSCharterCrewMemberHandler.respondCharterCrewMemberBoardingWeight("suspend", 1138L, 1440L);
        score += respondCharterCrewMemberBoardingWeightRes;
        long checkCharterCrewMemberGateMaskRes = VTSCharterCrewMemberValidator.checkCharterCrewMemberGateMask(947L, 175L);
        score += checkCharterCrewMemberGateMaskRes;
        long screenCharterCrewMemberTailMaskRes = VTSCharterCrewMemberValidator.screenCharterCrewMemberTailMask(1136L, 1923L);
        score += screenCharterCrewMemberTailMaskRes;
        long collapseRepeatsCharterCrewMemberHoldRes = VTSCharterCrewMemberJob.collapseRepeatsCharterCrewMemberHold(new ArrayList<>(List.of(units * 5L + 35L, units * 9L + 3L, units * 2L + 16L)));
        score += collapseRepeatsCharterCrewMemberHoldRes;
        long runningBalanceCharterCrewMemberMileageRes = VTSCharterCrewMemberJob.runningBalanceCharterCrewMemberMileage(new ArrayList<>(List.of(22L, 48L, 79L)), 470L);
        score += runningBalanceCharterCrewMemberMileageRes;
        long nextOpenDayCharterCrewMemberDispatchRes = VTSCharterCrewMemberSchedule.nextOpenDayCharterCrewMemberDispatch(2310L, new ArrayList<>(List.of(55L, 54L, 22L, 36L, 69L)));
        score += nextOpenDayCharterCrewMemberDispatchRes;
        List<Long> tallyBandsCharterCrewMemberFareRes = VTSCharterCrewMemberJob.tallyBandsCharterCrewMemberFare(new ArrayList<>(List.of(9L, 9L, 11L, 82L)));
        score += tallyBandsCharterCrewMemberFareRes.size();
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterCrewMemberRadarWeightRes = VTSCharterCrewMemberHandler.absorbCharterCrewMemberRadarWeight("crew", units * 5L + 15L, units * 1L + 31L);
        score += absorbCharterCrewMemberRadarWeightRes;
        boolean inspectCharterCrewMemberTailRes = VTSCharterCrewMemberValidator.inspectCharterCrewMemberTail(2954L, 2488L);
        if (inspectCharterCrewMemberTailRes) score += 4L;
        long envelopeSumCharterCrewMemberHangarRes = VTSCharterCrewMemberAdapter.envelopeSumCharterCrewMemberHangar(new ArrayList<>(List.of(units * 2L + 17L, units * 3L + 19L, units * 8L + 8L)));
        score += envelopeSumCharterCrewMemberHangarRes;
        double turnBufferMinCharterCrewMemberManifestRes = VTSCharterCrewMemberCalc.turnBufferMinCharterCrewMemberManifest((double) units * 2.78 + 28.3, (double) units * 1.66 + 14.5, (double) units * 2.48 + 2.2, (double) units * 2.6 + 18.1);
        score += (long) turnBufferMinCharterCrewMemberManifestRes;
        String labelCharterCrewMemberUpliftRes = VTSCharterCrewMemberMapper.labelCharterCrewMemberUplift(units * 6L + 7L, units * 7L + 10L, "B2");
        notes = notes + (";" + labelCharterCrewMemberUpliftRes);
        long reactCharterCrewMemberCargoWeightRes = VTSCharterCrewMemberHandler.reactCharterCrewMemberCargoWeight("leave", units * 4L + 2L, units * 9L + 12L);
        score += reactCharterCrewMemberCargoWeightRes;
        long modularCharterCrewMemberKeyRes = VTSCharterCrewMember.modularCharterCrewMemberKey(22L);
        score += modularCharterCrewMemberKeyRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterCrewMemberMealRes = VTSCharterCrewMemberMapper.exportCharterCrewMemberMeal(units * 7L + 21L, "A1", units * 9L + 17L);
        notes = notes + ("/" + exportCharterCrewMemberMealRes);
        long batchCountCharterCrewMemberCabinRes = VTSCharterCrewMemberJob.batchCountCharterCrewMemberCabin(new ArrayList<>(List.of(16L, 51L, 68L, 55L, 15L)), 2265L);
        score += batchCountCharterCrewMemberCabinRes;
        long unmatchedCharterCrewMemberRes = VTSCharterCrewMember.unmatchedCharterCrewMember(new ArrayList<>(List.of(units * 9L + 12L, units * 9L + 5L, units * 1L + 18L, units * 5L + 6L)), new ArrayList<>(List.of(units * 6L + 8L, units * 7L + 19L, units * 4L + 40L, units * 1L + 18L)), units * 8L + 3L);
        score += unmatchedCharterCrewMemberRes;
        double reserveFuelKgCharterCrewMemberFareRes = VTSCharterCrewMemberCalc.reserveFuelKgCharterCrewMemberFare((double) units * 2.95 + 17.3, (double) units * 1.24 + 29.6, (double) units * 3.38 + 27.5);
        score += (long) reserveFuelKgCharterCrewMemberFareRes;
        long weighCharterCrewMemberAgingRes = VTSCharterCrewMember.weighCharterCrewMemberAging(2602L, 2045L);
        score += weighCharterCrewMemberAgingRes;
        String digestCharterCrewMemberBoardingRes = VTSCharterCrewMemberMapper.digestCharterCrewMemberBoarding(units * 9L + 16L, "");
        notes = notes + ("/" + digestCharterCrewMemberBoardingRes);
        long screenCharterCrewMemberTaxiErrorsRes = VTSCharterCrewMemberValidator.screenCharterCrewMemberTaxiErrors(units * 5L + 31L, units * 8L + 19L);
        score += screenCharterCrewMemberTaxiErrorsRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterCrewMemberUpliftRes = VTSCharterCrewMemberAuditHook.auditCharterCrewMemberUplift(caseId + "-a", caseId + "-d", units * 8L + 22L, units * 6L + 39L);
        notes = notes + ("," + auditCharterCrewMemberUpliftRes);
        long excessCharterCrewMemberCargoFuelRes = VTSCharterCrewMemberJob.excessCharterCrewMemberCargoFuel(new ArrayList<>(List.of(37L, 17L, 81L, 42L)), 380L);
        score += excessCharterCrewMemberCargoFuelRes;
        boolean handleCharterCrewMemberMileageAcceptsRes = VTSCharterCrewMemberHandler.handleCharterCrewMemberMileageAccepts("slot", units * 9L + 34L, units * 3L + 28L);
        if (handleCharterCrewMemberMileageAcceptsRes) score += 6L;
        boolean reactCharterCrewMemberSectorAcceptsRes = VTSCharterCrewMemberHandler.reactCharterCrewMemberSectorAccepts("tow", 2932L, 1572L);
        if (reactCharterCrewMemberSectorAcceptsRes) score += 9L;
        long stepsPassedCharterCrewMemberRes = VTSCharterCrewMember.stepsPassedCharterCrewMember(1153L, new ArrayList<>(List.of(19L, 48L, 79L, 22L)));
        score += stepsPassedCharterCrewMemberRes;
        double takeoffMassKgCharterCrewMemberRampRes = VTSCharterCrewMemberCalc.takeoffMassKgCharterCrewMemberRamp((double) units * 2.35 + 7.2, (double) units * 0.66 + 29.4, (double) units * 3.95 + 11.8, (double) units * 1.76 + 20.7);
        score += (long) takeoffMassKgCharterCrewMemberRampRes;
        long freeUnitCharterCrewMemberRes = VTSCharterCrewMember.freeUnitCharterCrewMember(units * 5L + 19L, units * 2L + 40L);
        score += freeUnitCharterCrewMemberRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterCrewMemberUpliftRes = VTSCharterCrewMemberJob.chunkByLoadCharterCrewMemberUplift(new ArrayList<>(List.of(65L, 72L, 37L)), 1298L);
        score += chunkByLoadCharterCrewMemberUpliftRes.size();
        double takeoffMassKgCharterCrewMemberStandRes = VTSCharterCrewMemberCalc.takeoffMassKgCharterCrewMemberStand((double) units * 2.87 + 27.5, (double) units * 2.54 + 26.6, (double) units * 1.89 + 5.1, (double) units * 1.93 + 24.8);
        score += (long) takeoffMassKgCharterCrewMemberStandRes;
        String windowNowCharterCrewMemberPaxRes = VTSCharterCrewMemberSchedule.windowNowCharterCrewMemberPax(units * 5L + 1L, units * 3L + 19L);
        notes = notes + ("/" + windowNowCharterCrewMemberPaxRes);
        String routeCharterCrewMemberPaxRes = VTSCharterCrewMemberPolicy.routeCharterCrewMemberPax(2712L, 187L, 1582L);
        notes = notes + ("," + routeCharterCrewMemberPaxRes);
        long vetCharterCrewMemberTowMaskRes = VTSCharterCrewMemberValidator.vetCharterCrewMemberTowMask(585L, 1697L);
        score += vetCharterCrewMemberTowMaskRes;
        long excessCharterCrewMemberMileageRes = VTSCharterCrewMemberJob.excessCharterCrewMemberMileage(new ArrayList<>(List.of(80L, 6L, 84L)), 2347L);
        score += excessCharterCrewMemberMileageRes;
        String windowForCharterCrewMemberRes = VTSCharterCrewMember.windowForCharterCrewMember(units * 7L + 26L, units * 4L + 5L);
        notes = notes + ("/" + windowForCharterCrewMemberRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterCrewMember review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterCrewMemberWeatherMaskRes = VTSCharterCrewMemberValidator.validateCharterCrewMemberWeatherMask(1649L, 886L);
        score += validateCharterCrewMemberWeatherMaskRes;
        String negotiateCharterCrewMemberFareRes = VTSCharterCrewMemberAdapter.negotiateCharterCrewMemberFare(2802L, "PUSHBACK");
        notes = notes + ("/" + negotiateCharterCrewMemberFareRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterCrewMember(String caseId, long units) {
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
