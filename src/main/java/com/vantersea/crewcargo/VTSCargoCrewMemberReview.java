package com.vantersea.crewcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoCrewMember: runs every rule and layer of the entity in steps. */
public final class VTSCargoCrewMemberReview {
    private VTSCargoCrewMemberReview() {}

    // CargoCrewMember review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoCrewMemberDispatchRes = VTSCargoCrewMemberCalc.delayCompensationCargoCrewMemberDispatch((double) units * 3.09 + 8.9, (double) units * 3.67 + 19.9, (double) units * 0.93 + 11.3, (double) units * 2.47 + 3.8, (double) units * 3.05 + 29.8);
        score += (long) delayCompensationCargoCrewMemberDispatchRes;
        boolean flagRepeatCargoCrewMemberRes = VTSCargoCrewMember.flagRepeatCargoCrewMember(new ArrayList<>(List.of(54L, 58L, 67L, 43L)), 2104L, 140L);
        if (flagRepeatCargoCrewMemberRes) score += 2L;
        String auditCargoCrewMemberLoungeRes = VTSCargoCrewMemberAuditHook.auditCargoCrewMemberLounge("agent", "ops", 2706L, 2985L);
        notes = notes + (";" + auditCargoCrewMemberLoungeRes);
        List<Long> tallyBandsCargoCrewMemberCrewRes = VTSCargoCrewMemberJob.tallyBandsCargoCrewMemberCrew(new ArrayList<>(List.of(units * 2L + 16L, units * 5L + 17L, units * 3L + 36L, units * 4L + 22L, units * 5L + 21L)));
        score += tallyBandsCargoCrewMemberCrewRes.size();
        String labelCargoCrewMemberTurnRes = VTSCargoCrewMemberMapper.labelCargoCrewMemberTurn(units * 3L + 15L, units * 9L + 7L);
        notes = notes + ("|" + labelCargoCrewMemberTurnRes);
        long decodeCargoCrewMemberManifestRes = VTSCargoCrewMemberAdapter.decodeCargoCrewMemberManifest("ACTIVE");
        score += decodeCargoCrewMemberManifestRes;
        long splitCargoCrewMemberLevyRes = VTSCargoCrewMember.splitCargoCrewMemberLevy(1531L, 1969L, 1197L);
        score += splitCargoCrewMemberLevyRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoCrewMemberCabinLadderRes = VTSCargoCrewMemberPolicy.classifyCargoCrewMemberCabinLadder(891L, 2076L);
        notes = notes + ("|" + classifyCargoCrewMemberCabinLadderRes);
        long nextOpenDayCargoCrewMemberBeltRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberBelt(units * 9L + 31L, new ArrayList<>(List.of(units * 9L + 21L, units * 5L + 18L, units * 1L + 17L, units * 6L + 30L)));
        score += nextOpenDayCargoCrewMemberBeltRes;
        long spreadOfCargoCrewMemberManifestRes = VTSCargoCrewMemberJob.spreadOfCargoCrewMemberManifest(new ArrayList<>(List.of(units * 9L + 34L, units * 4L + 34L, units * 9L + 39L, units * 9L + 29L, units * 9L + 30L)));
        score += spreadOfCargoCrewMemberManifestRes;
        long trendCargoCrewMemberOutlookRes = VTSCargoCrewMember.trendCargoCrewMemberOutlook(new ArrayList<>(List.of(72L, 19L, 24L, 13L)), 2620L);
        score += trendCargoCrewMemberOutlookRes;
        String judgeCargoCrewMemberLoungeLadderRes = VTSCargoCrewMemberPolicy.judgeCargoCrewMemberLoungeLadder(units * 4L + 34L, units * 8L + 16L);
        notes = notes + ("|" + judgeCargoCrewMemberLoungeLadderRes);
        String gradeCargoCrewMemberBeltMemberRes = VTSCargoCrewMemberPolicy.gradeCargoCrewMemberBeltMember(units * 7L + 15L, units * 7L + 24L, (units % 2L) == 1L);
        notes = notes + (";" + gradeCargoCrewMemberBeltMemberRes);
        String stampCargoCrewMemberHangarRes = VTSCargoCrewMemberAuditHook.stampCargoCrewMemberHangar("agent", "desk", 847L, 985L);
        notes = notes + ("," + stampCargoCrewMemberHangarRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCargoCrewMemberMeanRes = VTSCargoCrewMember.windowCargoCrewMemberMean(new ArrayList<>(List.of(units * 8L + 23L, units * 2L + 30L, units * 8L + 16L, units * 5L + 9L, units * 6L + 2L)), units * 8L + 12L);
        score += windowCargoCrewMemberMeanRes;
        String encodeCargoCrewMemberSlotRes = VTSCargoCrewMemberAdapter.encodeCargoCrewMemberSlot(units * 9L + 22L);
        notes = notes + ("," + encodeCargoCrewMemberSlotRes);
        String auditCargoCrewMemberStandRes = VTSCargoCrewMemberAuditHook.auditCargoCrewMemberStand(caseId + "-b", caseId + "-b", units * 9L + 7L, units * 2L + 13L);
        notes = notes + ("/" + auditCargoCrewMemberStandRes);
        String stampCargoCrewMemberDeiceRes = VTSCargoCrewMemberAuditHook.stampCargoCrewMemberDeice("ops", "desk", 2806L, 708L);
        notes = notes + ("," + stampCargoCrewMemberDeiceRes);
        long pointsLoadingCargoCrewMemberRes = VTSCargoCrewMember.pointsLoadingCargoCrewMember(units * 6L + 6L, units * 1L + 4L);
        score += pointsLoadingCargoCrewMemberRes;
        long averageCargoCrewMemberWeightedRes = VTSCargoCrewMember.averageCargoCrewMemberWeighted(new ArrayList<>(List.of(21L, 9L, 71L, 50L)), new ArrayList<>(List.of(19L, 2L, 81L, 43L, 17L)));
        score += averageCargoCrewMemberWeightedRes;
        String exportCargoCrewMemberTurnRes = VTSCargoCrewMemberMapper.exportCargoCrewMemberTurn("A1", units * 8L + 4L);
        notes = notes + ("|" + exportCargoCrewMemberTurnRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoCrewMemberHoldRes = VTSCargoCrewMemberJob.runningBalanceCargoCrewMemberHold(new ArrayList<>(List.of(28L, 37L, 17L)), 2369L);
        score += runningBalanceCargoCrewMemberHoldRes;
        long handleCargoCrewMemberTaxiWeightRes = VTSCargoCrewMemberHandler.handleCargoCrewMemberTaxiWeight("unknown", 1444L, 1269L);
        score += handleCargoCrewMemberTaxiWeightRes;
        String encodeCargoCrewMemberDispatchRes = VTSCargoCrewMemberAdapter.encodeCargoCrewMemberDispatch(units * 9L + 28L);
        notes = notes + ("," + encodeCargoCrewMemberDispatchRes);
        boolean handleCargoCrewMemberTailAcceptsRes = VTSCargoCrewMemberHandler.handleCargoCrewMemberTailAccepts("suspend", 1878L, 2569L);
        if (handleCargoCrewMemberTailAcceptsRes) score += 1L;
        boolean isDueCargoCrewMemberBoardingRes = VTSCargoCrewMemberSchedule.isDueCargoCrewMemberBoarding(units * 8L + 15L, units * 3L + 26L, units * 4L + 4L);
        if (isDueCargoCrewMemberBoardingRes) score += 4L;
        long validateCargoCrewMemberMealErrorsRes = VTSCargoCrewMemberValidator.validateCargoCrewMemberMealErrors(units * 4L + 31L, units * 3L + 35L);
        score += validateCargoCrewMemberMealErrorsRes;
        String screenCargoCrewMemberBoardingVerdictRes = VTSCargoCrewMemberValidator.screenCargoCrewMemberBoardingVerdict(units * 8L + 32L, units * 7L + 12L);
        notes = notes + ("/" + screenCargoCrewMemberBoardingVerdictRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoCrewMemberRerouteRes = VTSCargoCrewMemberCalc.takeoffMassKgCargoCrewMemberReroute((double) units * 2.12 + 24.3, (double) units * 3.9 + 14.6, (double) units * 2.89 + 15.6, (double) units * 1.76 + 17.7);
        score += (long) takeoffMassKgCargoCrewMemberRerouteRes;
        long handleCargoCrewMemberHoldWeightRes = VTSCargoCrewMemberHandler.handleCargoCrewMemberHoldWeight("apron", 672L, 1869L);
        score += handleCargoCrewMemberHoldWeightRes;
        List<Long> tallyBandsCargoCrewMemberUpgradeRes = VTSCargoCrewMemberJob.tallyBandsCargoCrewMemberUpgrade(new ArrayList<>(List.of(units * 1L + 1L, units * 1L + 35L, units * 4L + 7L, units * 5L + 5L)));
        score += tallyBandsCargoCrewMemberUpgradeRes.size();
        boolean receiveCargoCrewMemberDeiceAcceptsRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberDeiceAccepts("pallet", units * 3L + 1L, units * 7L + 26L);
        if (receiveCargoCrewMemberDeiceAcceptsRes) score += 8L;
        String gradeCargoCrewMemberSlotRes = VTSCargoCrewMemberPolicy.gradeCargoCrewMemberSlot(2556L, 321L, 860L);
        notes = notes + ("/" + gradeCargoCrewMemberSlotRes);
        long runningBalanceCargoCrewMemberSlottingRes = VTSCargoCrewMemberJob.runningBalanceCargoCrewMemberSlotting(new ArrayList<>(List.of(37L, 27L, 65L, 38L, 22L)), 363L);
        score += runningBalanceCargoCrewMemberSlottingRes;
        long headroomCargoCrewMemberRes = VTSCargoCrewMember.headroomCargoCrewMember(units * 8L + 11L, units * 7L + 26L);
        score += headroomCargoCrewMemberRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoCrewMemberTailRes = VTSCargoCrewMemberCalc.crewDutyHoursCargoCrewMemberTail((double) units * 1.18 + 2.3, (double) units * 2.77 + 19.5, (double) units * 1.3 + 20.5);
        score += (long) crewDutyHoursCargoCrewMemberTailRes;
        long excessCargoCrewMemberCabinRes = VTSCargoCrewMemberJob.excessCargoCrewMemberCabin(new ArrayList<>(List.of(79L, 22L, 41L, 34L)), 219L);
        score += excessCargoCrewMemberCabinRes;
        long fairShareCargoCrewMemberRes = VTSCargoCrewMember.fairShareCargoCrewMember(units * 9L + 33L, units * 3L + 32L);
        score += fairShareCargoCrewMemberRes;
        long decodeCargoCrewMemberHoldRes = VTSCargoCrewMemberAdapter.decodeCargoCrewMemberHold("FUEL");
        score += decodeCargoCrewMemberHoldRes;
        boolean checkCargoCrewMemberTaxiOkRes = VTSCargoCrewMemberValidator.checkCargoCrewMemberTaxiOk(units * 8L + 12L, units * 2L + 7L);
        if (checkCargoCrewMemberTaxiOkRes) score += 2L;
        String decideCargoCrewMemberTailTreeRes = VTSCargoCrewMemberPolicy.decideCargoCrewMemberTailTree(243L, 240L, 1495L);
        notes = notes + ("|" + decideCargoCrewMemberTailTreeRes);
        long excessCargoCrewMemberTaxiRes = VTSCargoCrewMemberJob.excessCargoCrewMemberTaxi(new ArrayList<>(List.of(87L, 55L, 21L, 33L)), 2746L);
        score += excessCargoCrewMemberTaxiRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoCrewMemberLoungeLadderRes = VTSCargoCrewMemberPolicy.gradeCargoCrewMemberLoungeLadder(1705L, 1537L);
        notes = notes + (";" + gradeCargoCrewMemberLoungeLadderRes);
        long nextOpenDayCargoCrewMemberUpgradeRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberUpgrade(1727L, new ArrayList<>(List.of(12L, 66L, 22L, 16L, 57L)));
        score += nextOpenDayCargoCrewMemberUpgradeRes;
        String exportCargoCrewMemberTowRes = VTSCargoCrewMemberMapper.exportCargoCrewMemberTow(units * 7L + 19L, units * 6L + 27L, "B2");
        notes = notes + ("," + exportCargoCrewMemberTowRes);
        String validateCargoCrewMemberManifestVerdictRes = VTSCargoCrewMemberValidator.validateCargoCrewMemberManifestVerdict(1059L, 523L);
        notes = notes + ("," + validateCargoCrewMemberManifestVerdictRes);
        String rateCargoCrewMemberLoungeLadderRes = VTSCargoCrewMemberPolicy.rateCargoCrewMemberLoungeLadder(units * 4L + 17L, units * 8L + 27L);
        notes = notes + (";" + rateCargoCrewMemberLoungeLadderRes);
        String judgeCargoCrewMemberDispatchMemberRes = VTSCargoCrewMemberPolicy.judgeCargoCrewMemberDispatchMember(units * 2L + 4L, units * 7L + 25L, (units % 2L) == 0L);
        notes = notes + ("/" + judgeCargoCrewMemberDispatchMemberRes);
        String viewCargoCrewMemberBoardingRes = VTSCargoCrewMemberMapper.viewCargoCrewMemberBoarding(units * 5L + 39L, units * 3L + 2L);
        notes = notes + ("|" + viewCargoCrewMemberBoardingRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoCrewMemberCrewRes = VTSCargoCrewMemberPolicy.classifyCargoCrewMemberCrew(units * 7L + 39L, units * 4L + 17L, units * 2L + 40L);
        notes = notes + ("/" + classifyCargoCrewMemberCrewRes);
        String encodeCargoCrewMemberTurnRes = VTSCargoCrewMemberAdapter.encodeCargoCrewMemberTurn(units * 2L + 10L);
        notes = notes + ("," + encodeCargoCrewMemberTurnRes);
        long checkDigitCargoCrewMemberRes = VTSCargoCrewMember.checkDigitCargoCrewMember(643L);
        score += checkDigitCargoCrewMemberRes;
        long envelopeSumCargoCrewMemberManifestRes = VTSCargoCrewMemberAdapter.envelopeSumCargoCrewMemberManifest(new ArrayList<>(List.of(units * 8L + 39L, units * 2L + 24L, units * 6L + 33L)));
        score += envelopeSumCargoCrewMemberManifestRes;
        String rateCargoCrewMemberUpgradeRes = VTSCargoCrewMemberPolicy.rateCargoCrewMemberUpgrade(887L, 1362L, 389L);
        notes = notes + ("," + rateCargoCrewMemberUpgradeRes);
        long runningBalanceCargoCrewMemberConnectRes = VTSCargoCrewMemberJob.runningBalanceCargoCrewMemberConnect(new ArrayList<>(List.of(68L, 10L, 68L, 90L)), 2960L);
        score += runningBalanceCargoCrewMemberConnectRes;
        String vetCargoCrewMemberBlockNotesRes = VTSCargoCrewMemberValidator.vetCargoCrewMemberBlockNotes(units * 3L + 12L, units * 1L + 11L);
        notes = notes + (";" + vetCargoCrewMemberBlockNotesRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long smoothCargoCrewMemberDemandRes = VTSCargoCrewMember.smoothCargoCrewMemberDemand(new ArrayList<>(List.of(71L, 5L, 9L, 44L, 40L)));
        score += smoothCargoCrewMemberDemandRes;
        String rateCargoCrewMemberStandLadderRes = VTSCargoCrewMemberPolicy.rateCargoCrewMemberStandLadder(units * 9L + 14L, units * 3L + 34L);
        notes = notes + (";" + rateCargoCrewMemberStandLadderRes);
        long compoundCargoCrewMemberPenaltyRes = VTSCargoCrewMember.compoundCargoCrewMemberPenalty(2240L, 1854L);
        score += compoundCargoCrewMemberPenaltyRes;
        long validateCargoCrewMemberDispatchErrorsRes = VTSCargoCrewMemberValidator.validateCargoCrewMemberDispatchErrors(units * 3L + 37L, units * 1L + 23L);
        score += validateCargoCrewMemberDispatchErrorsRes;
        long apportionCargoCrewMemberRes = VTSCargoCrewMember.apportionCargoCrewMember(1891L, 2316L, 2570L);
        score += apportionCargoCrewMemberRes;
        double deiceFluidLitresCargoCrewMemberRampRes = VTSCargoCrewMemberCalc.deiceFluidLitresCargoCrewMemberRamp((double) units * 3.42 + 24.7, (double) units * 0.67 + 29.1, (double) units * 2.48 + 26.7);
        score += (long) deiceFluidLitresCargoCrewMemberRampRes;
        long sampledSumCargoCrewMemberCouponRes = VTSCargoCrewMemberJob.sampledSumCargoCrewMemberCoupon(new ArrayList<>(List.of(62L, 85L, 38L)));
        score += sampledSumCargoCrewMemberCouponRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoCrewMemberLoungeMaskRes = VTSCargoCrewMemberValidator.vetCargoCrewMemberLoungeMask(1913L, 1383L);
        score += vetCargoCrewMemberLoungeMaskRes;
        long spreadOfCargoCrewMemberPalletRes = VTSCargoCrewMemberJob.spreadOfCargoCrewMemberPallet(new ArrayList<>(List.of(units * 3L + 16L, units * 7L + 26L, units * 5L + 29L, units * 1L + 30L, units * 2L + 30L)));
        score += spreadOfCargoCrewMemberPalletRes;
        long nextOpenDayCargoCrewMemberCrewRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberCrew(units * 3L + 18L, new ArrayList<>(List.of(units * 6L + 27L, units * 2L + 31L, units * 2L + 34L)));
        score += nextOpenDayCargoCrewMemberCrewRes;
        boolean checkCargoCrewMemberCargoRes = VTSCargoCrewMemberValidator.checkCargoCrewMemberCargo(1041L, 1925L);
        if (checkCargoCrewMemberCargoRes) score += 5L;
        String calendarCargoCrewMemberRes = VTSCargoCrewMember.calendarCargoCrewMember(507L, 0L);
        notes = notes + ("," + calendarCargoCrewMemberRes);
        String trailCargoCrewMemberHoldRes = VTSCargoCrewMemberAuditHook.trailCargoCrewMemberHold("batch", "batch", 1006L, 2492L);
        notes = notes + ("/" + trailCargoCrewMemberHoldRes);
        long respondCargoCrewMemberManifestAmountRes = VTSCargoCrewMemberHandler.respondCargoCrewMemberManifestAmount("belt", units * 8L + 3L, units * 2L + 29L);
        score += respondCargoCrewMemberManifestAmountRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoCrewMemberApronRes = VTSCargoCrewMemberCalc.tripFuelKgCargoCrewMemberApron((double) units * 3.03 + 29.9, (double) units * 3.24 + 26.2, (double) units * 1.09 + 4.6, (double) units * 0.96 + 2.8);
        score += (long) tripFuelKgCargoCrewMemberApronRes;
        boolean inspectCargoCrewMemberBoardingOkRes = VTSCargoCrewMemberValidator.inspectCargoCrewMemberBoardingOk(units * 8L + 21L, units * 1L + 4L);
        if (inspectCargoCrewMemberBoardingOkRes) score += 4L;
        double loadFactorPctCargoCrewMemberGalleyRes = VTSCargoCrewMemberCalc.loadFactorPctCargoCrewMemberGalley((double) units * 3.73 + 8.8, (double) units * 2.32 + 12.6);
        score += (long) loadFactorPctCargoCrewMemberGalleyRes;
        String routeCargoCrewMemberWeatherScoreRes = VTSCargoCrewMemberPolicy.routeCargoCrewMemberWeatherScore(1700L, 1852L, 1918L);
        notes = notes + ("/" + routeCargoCrewMemberWeatherScoreRes);
        String viewCargoCrewMemberCrewRes = VTSCargoCrewMemberMapper.viewCargoCrewMemberCrew("A1", units * 7L + 21L, units * 6L + 27L);
        notes = notes + (";" + viewCargoCrewMemberCrewRes);
        long checkCargoCrewMemberTurnMaskRes = VTSCargoCrewMemberValidator.checkCargoCrewMemberTurnMask(units * 6L + 13L, units * 5L + 8L);
        score += checkCargoCrewMemberTurnMaskRes;
        long longestStreakCargoCrewMemberCrewRes = VTSCargoCrewMemberJob.longestStreakCargoCrewMemberCrew(new ArrayList<>(List.of(units * 6L + 33L, units * 8L + 40L, units * 2L + 21L)), units * 1L + 26L);
        score += longestStreakCargoCrewMemberCrewRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoCrewMemberHangarRes = VTSCargoCrewMemberAdapter.wrapCargoCrewMemberHangar("??", 1615L);
        notes = notes + ("/" + wrapCargoCrewMemberHangarRes);
        boolean isDueCargoCrewMemberBlockRes = VTSCargoCrewMemberSchedule.isDueCargoCrewMemberBlock(units * 5L + 28L, units * 7L + 35L, units * 3L + 39L);
        if (isDueCargoCrewMemberBlockRes) score += 3L;
        long bestOfferCargoCrewMemberRes = VTSCargoCrewMember.bestOfferCargoCrewMember(units * 4L + 37L, units * 3L + 15L, (units % 2L) == 1L);
        score += bestOfferCargoCrewMemberRes;
        long decodeCargoCrewMemberUpliftRes = VTSCargoCrewMemberAdapter.decodeCargoCrewMemberUplift("ACTIVE");
        score += decodeCargoCrewMemberUpliftRes;
        long nextOpenDayCargoCrewMemberTailRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberTail(2738L, new ArrayList<>(List.of(70L, 78L, 82L, 88L, 11L)));
        score += nextOpenDayCargoCrewMemberTailRes;
        long longestStreakCargoCrewMemberCrewWeatherRes = VTSCargoCrewMemberJob.longestStreakCargoCrewMemberCrewWeather(new ArrayList<>(List.of(units * 5L + 4L, units * 1L + 16L, units * 6L + 25L)), units * 4L + 3L);
        score += longestStreakCargoCrewMemberCrewWeatherRes;
        long decodeCargoCrewMemberCargoRes = VTSCargoCrewMemberAdapter.decodeCargoCrewMemberCargo("RAMP");
        score += decodeCargoCrewMemberCargoRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoCrewMemberRes = VTSCargoCrewMember.trimmedAverageCargoCrewMember(new ArrayList<>(List.of(1L, 90L, 67L, 8L, 58L)), new ArrayList<>(List.of(85L, 20L, 87L)));
        score += trimmedAverageCargoCrewMemberRes;
        String labelCargoCrewMemberApronRes = VTSCargoCrewMemberMapper.labelCargoCrewMemberApron("", units * 6L + 27L);
        notes = notes + (";" + labelCargoCrewMemberApronRes);
        boolean screenCargoCrewMemberGateOkRes = VTSCargoCrewMemberValidator.screenCargoCrewMemberGateOk(569L, 977L);
        if (screenCargoCrewMemberGateOkRes) score += 6L;
        String routeCargoCrewMemberSlotTreeRes = VTSCargoCrewMemberPolicy.routeCargoCrewMemberSlotTree(units * 5L + 36L, units * 4L + 16L, units * 2L + 10L);
        notes = notes + (";" + routeCargoCrewMemberSlotTreeRes);
        long scoreCargoCrewMemberRes = VTSCargoCrewMember.scoreCargoCrewMember(2052L, 644L, 775L, true);
        score += scoreCargoCrewMemberRes;
        String inspectCargoCrewMemberManifestNotesRes = VTSCargoCrewMemberValidator.inspectCargoCrewMemberManifestNotes(units * 3L + 31L, units * 2L + 38L);
        notes = notes + (";" + inspectCargoCrewMemberManifestNotesRes);
        String vetCargoCrewMemberFareNotesRes = VTSCargoCrewMemberValidator.vetCargoCrewMemberFareNotes(units * 4L + 34L, units * 8L + 10L);
        notes = notes + ("/" + vetCargoCrewMemberFareNotesRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoCrewMemberCouponRes = VTSCargoCrewMemberMapper.exportCargoCrewMemberCoupon(units * 7L + 37L, units * 7L + 19L, "B2");
        notes = notes + ("," + exportCargoCrewMemberCouponRes);
        long bandIndexCargoCrewMemberRes = VTSCargoCrewMember.bandIndexCargoCrewMember(585L, new ArrayList<>(List.of(85L, 10L, 33L, 64L)));
        score += bandIndexCargoCrewMemberRes;
        long unmatchedCargoCrewMemberRes = VTSCargoCrewMember.unmatchedCargoCrewMember(new ArrayList<>(List.of(42L, 41L, 36L, 3L)), new ArrayList<>(List.of(88L, 47L, 9L)), 342L);
        score += unmatchedCargoCrewMemberRes;
        double tripFuelKgCargoCrewMemberPaxRes = VTSCargoCrewMemberCalc.tripFuelKgCargoCrewMemberPax((double) units * 1.88 + 13.8, (double) units * 2.4 + 17.5, (double) units * 2.18 + 28.8, (double) units * 1.12 + 7.4);
        score += (long) tripFuelKgCargoCrewMemberPaxRes;
        String windowNowCargoCrewMemberApronRes = VTSCargoCrewMemberSchedule.windowNowCargoCrewMemberApron(653L, 1294L);
        notes = notes + ("|" + windowNowCargoCrewMemberApronRes);
        String receiveCargoCrewMemberStandRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberStand("stand", units * 7L + 7L);
        notes = notes + ("," + receiveCargoCrewMemberStandRes);
        double bagExcessFeeCargoCrewMemberBlockRes = VTSCargoCrewMemberCalc.bagExcessFeeCargoCrewMemberBlock((double) units * 2.44 + 4.8, (double) units * 2.68 + 19.2, (double) units * 1.2 + 7.3, (double) units * 3.45 + 11.7);
        score += (long) bagExcessFeeCargoCrewMemberBlockRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoCrewMemberCabinRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberCabin(294L, new ArrayList<>(List.of(9L, 65L, 50L)));
        score += nextOpenDayCargoCrewMemberCabinRes;
        String judgeCargoCrewMemberTailLadderRes = VTSCargoCrewMemberPolicy.judgeCargoCrewMemberTailLadder(104L, 1600L);
        notes = notes + ("/" + judgeCargoCrewMemberTailLadderRes);
        String negotiateCargoCrewMemberLoadRes = VTSCargoCrewMemberAdapter.negotiateCargoCrewMemberLoad(1306L, "WEATHER");
        notes = notes + ("/" + negotiateCargoCrewMemberLoadRes);
        long weighCargoCrewMemberAgingRes = VTSCargoCrewMember.weighCargoCrewMemberAging(170L, 2432L);
        score += weighCargoCrewMemberAgingRes;
        double loadFactorPctCargoCrewMemberMealRes = VTSCargoCrewMemberCalc.loadFactorPctCargoCrewMemberMeal((double) units * 3.68 + 21.4, (double) units * 2.26 + 28.9);
        score += (long) loadFactorPctCargoCrewMemberMealRes;
        long spreadOfCargoCrewMemberSlotRes = VTSCargoCrewMemberJob.spreadOfCargoCrewMemberSlot(new ArrayList<>(List.of(units * 2L + 13L, units * 2L + 38L, units * 9L + 15L)));
        score += spreadOfCargoCrewMemberSlotRes;
        String viewCargoCrewMemberRampRes = VTSCargoCrewMemberMapper.viewCargoCrewMemberRamp(units * 4L + 30L, "B2");
        notes = notes + ("|" + viewCargoCrewMemberRampRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoCrewMemberTailRes = VTSCargoCrewMemberJob.tallyBandsCargoCrewMemberTail(new ArrayList<>(List.of(units * 4L + 23L, units * 6L + 23L, units * 3L + 29L, units * 6L + 17L)));
        score += tallyBandsCargoCrewMemberTailRes.size();
        long backoffCargoCrewMemberRes = VTSCargoCrewMember.backoffCargoCrewMember(669L, 2715L, 1354L);
        score += backoffCargoCrewMemberRes;
        long escalateCargoCrewMemberRes = VTSCargoCrewMember.escalateCargoCrewMember(2190L, 1909L);
        score += escalateCargoCrewMemberRes;
        long handleCargoCrewMemberPushbackAmountRes = VTSCargoCrewMemberHandler.handleCargoCrewMemberPushbackAmount("reinstate", 2331L, 2428L);
        score += handleCargoCrewMemberPushbackAmountRes;
        String classifyCargoCrewMemberGalleyScoreRes = VTSCargoCrewMemberPolicy.classifyCargoCrewMemberGalleyScore(units * 7L + 17L, units * 4L + 29L, units * 4L + 29L);
        notes = notes + ("/" + classifyCargoCrewMemberGalleyScoreRes);
        String severityCargoCrewMemberLoungeRes = VTSCargoCrewMemberAuditHook.severityCargoCrewMemberLounge("batch", 244L, 983L);
        notes = notes + ("|" + severityCargoCrewMemberLoungeRes);
        long reactCargoCrewMemberTowWeightRes = VTSCargoCrewMemberHandler.reactCargoCrewMemberTowWeight("slot", 1978L, 2662L);
        score += reactCargoCrewMemberTowWeightRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCargoCrewMemberLoadNotesRes = VTSCargoCrewMemberValidator.inspectCargoCrewMemberLoadNotes(953L, 1937L);
        notes = notes + ("/" + inspectCargoCrewMemberLoadNotesRes);
        long nextRunCargoCrewMemberLoungeRes = VTSCargoCrewMemberSchedule.nextRunCargoCrewMemberLounge(326L);
        score += nextRunCargoCrewMemberLoungeRes;
        boolean absorbCargoCrewMemberDispatchAcceptsRes = VTSCargoCrewMemberHandler.absorbCargoCrewMemberDispatchAccepts("cabin", 1057L, 1762L);
        if (absorbCargoCrewMemberDispatchAcceptsRes) score += 8L;
        long freeUnitCargoCrewMemberRes = VTSCargoCrewMember.freeUnitCargoCrewMember(units * 2L + 21L, units * 7L + 31L);
        score += freeUnitCargoCrewMemberRes;
        boolean isDueCargoCrewMemberSectorRes = VTSCargoCrewMemberSchedule.isDueCargoCrewMemberSector(2635L, 1762L, 325L);
        if (isDueCargoCrewMemberSectorRes) score += 4L;
        long routeApprovalCargoCrewMemberRes = VTSCargoCrewMember.routeApprovalCargoCrewMember(units * 3L + 34L, units * 6L + 9L);
        score += routeApprovalCargoCrewMemberRes;
        long handleCargoCrewMemberRadarWeightRes = VTSCargoCrewMemberHandler.handleCargoCrewMemberRadarWeight("unknown", 1617L, 1455L);
        score += handleCargoCrewMemberRadarWeightRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoCrewMemberRadarWeightRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberRadarWeight("unknown", 2309L, 1226L);
        score += receiveCargoCrewMemberRadarWeightRes;
        double crewDutyHoursCargoCrewMemberFareRes = VTSCargoCrewMemberCalc.crewDutyHoursCargoCrewMemberFare((double) units * 3.29 + 22.9, (double) units * 1.03 + 4.8, (double) units * 1.12 + 24.4);
        score += (long) crewDutyHoursCargoCrewMemberFareRes;
        String trailCargoCrewMemberHoldRadarRes = VTSCargoCrewMemberAuditHook.trailCargoCrewMemberHoldRadar(caseId + "-b", caseId + "-b", units * 6L + 20L, units * 1L + 15L);
        notes = notes + ("|" + trailCargoCrewMemberHoldRadarRes);
        long overflowCostCargoCrewMemberRes = VTSCargoCrewMember.overflowCostCargoCrewMember(units * 2L + 36L, units * 7L + 10L);
        score += overflowCostCargoCrewMemberRes;
        double deiceFluidLitresCargoCrewMemberLoungeRes = VTSCargoCrewMemberCalc.deiceFluidLitresCargoCrewMemberLounge((double) units * 2.03 + 26.3, (double) units * 1.69 + 11.6, (double) units * 3.63 + 23.0);
        score += (long) deiceFluidLitresCargoCrewMemberLoungeRes;
        long stepsPassedCargoCrewMemberRes = VTSCargoCrewMember.stepsPassedCargoCrewMember(units * 5L + 22L, new ArrayList<>(List.of(units * 3L + 14L, units * 6L + 33L, units * 7L + 23L, units * 1L + 30L, units * 4L + 31L)));
        score += stepsPassedCargoCrewMemberRes;
        long luhnCargoCrewMemberReferenceRes = VTSCargoCrewMember.luhnCargoCrewMemberReference(836L);
        score += luhnCargoCrewMemberReferenceRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCargoCrewMemberWithinRes = VTSCargoCrewMember.grantCargoCrewMemberWithin(1177L, 1284L, 1935L);
        score += grantCargoCrewMemberWithinRes;
        String viewCargoCrewMemberPaxRes = VTSCargoCrewMemberMapper.viewCargoCrewMemberPax(units * 9L + 1L, "A1");
        notes = notes + (";" + viewCargoCrewMemberPaxRes);
        long quoteCargoCrewMemberSlotRateRes = VTSCargoCrewMember.quoteCargoCrewMemberSlotRate(units * 8L + 23L);
        score += quoteCargoCrewMemberSlotRateRes;
        String receiveCargoCrewMemberUpliftRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberUplift("suspend", units * 6L + 9L);
        notes = notes + ("," + receiveCargoCrewMemberUpliftRes);
        String stampCargoCrewMemberGalleyRes = VTSCargoCrewMemberAuditHook.stampCargoCrewMemberGalley(caseId + "-a", caseId + "-d", units * 1L + 39L, units * 5L + 35L);
        notes = notes + ("," + stampCargoCrewMemberGalleyRes);
        boolean inspectCargoCrewMemberWeatherOkRes = VTSCargoCrewMemberValidator.inspectCargoCrewMemberWeatherOk(units * 2L + 33L, units * 1L + 34L);
        if (inspectCargoCrewMemberWeatherOkRes) score += 9L;
        String negotiateCargoCrewMemberDispatchRes = VTSCargoCrewMemberAdapter.negotiateCargoCrewMemberDispatch(1550L, "PUSHBACK");
        notes = notes + ("," + negotiateCargoCrewMemberDispatchRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCargoCrewMemberUpgradeRes = VTSCargoCrewMemberCalc.ancillaryShareCargoCrewMemberUpgrade((double) units * 1.13 + 21.4, (double) units * 3.79 + 15.5);
        score += (long) ancillaryShareCargoCrewMemberUpgradeRes;
        List<Long> allocateCargoCrewMemberRes = VTSCargoCrewMember.allocateCargoCrewMember(148L, new ArrayList<>(List.of(69L, 14L, 20L)));
        score += allocateCargoCrewMemberRes.size();
        List<Long> chunkByLoadCargoCrewMemberFuelRes = VTSCargoCrewMemberJob.chunkByLoadCargoCrewMemberFuel(new ArrayList<>(List.of(61L, 9L, 12L, 58L, 56L)), 2473L);
        score += chunkByLoadCargoCrewMemberFuelRes.size();
        long collapseRepeatsCargoCrewMemberGalleyRes = VTSCargoCrewMemberJob.collapseRepeatsCargoCrewMemberGalley(new ArrayList<>(List.of(units * 6L + 36L, units * 9L + 14L, units * 4L + 15L)));
        score += collapseRepeatsCargoCrewMemberGalleyRes;
        double deiceFluidLitresCargoCrewMemberBoardingRes = VTSCargoCrewMemberCalc.deiceFluidLitresCargoCrewMemberBoarding((double) units * 1.22 + 10.5, (double) units * 3.47 + 20.0, (double) units * 1.19 + 6.3);
        score += (long) deiceFluidLitresCargoCrewMemberBoardingRes;
        boolean isDuplicateCargoCrewMemberRes = VTSCargoCrewMember.isDuplicateCargoCrewMember(new ArrayList<>(List.of(units * 6L + 21L, units * 6L + 4L, units * 1L + 36L, units * 1L + 38L, units * 8L + 30L)), units * 1L + 17L, units * 8L + 26L);
        if (isDuplicateCargoCrewMemberRes) score += 9L;
        long roundedPriceCargoCrewMemberRes = VTSCargoCrewMember.roundedPriceCargoCrewMember(units * 5L + 34L, units * 4L + 11L, (units % 2L) == 0L);
        score += roundedPriceCargoCrewMemberRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCargoCrewMemberTailRes = VTSCargoCrewMemberCalc.bagExcessFeeCargoCrewMemberTail((double) units * 1.63 + 19.2, (double) units * 1.33 + 22.6, (double) units * 3.38 + 19.1, (double) units * 3.96 + 3.4);
        score += (long) bagExcessFeeCargoCrewMemberTailRes;
        String wrapCargoCrewMemberRerouteRes = VTSCargoCrewMemberAdapter.wrapCargoCrewMemberReroute("BELT", units * 5L + 10L);
        notes = notes + (";" + wrapCargoCrewMemberRerouteRes);
        boolean enforceCargoCrewMemberLimitRes = VTSCargoCrewMember.enforceCargoCrewMemberLimit(40.8, 43.4, 13.3);
        if (enforceCargoCrewMemberLimitRes) score += 8L;
        String encodeCargoCrewMemberFuelRes = VTSCargoCrewMemberAdapter.encodeCargoCrewMemberFuel(units * 2L + 5L);
        notes = notes + (";" + encodeCargoCrewMemberFuelRes);
        List<Long> chunkByLoadCargoCrewMemberPaxRes = VTSCargoCrewMemberJob.chunkByLoadCargoCrewMemberPax(new ArrayList<>(List.of(73L, 18L, 18L)), 549L);
        score += chunkByLoadCargoCrewMemberPaxRes.size();
        long excessCargoCrewMemberPushbackRes = VTSCargoCrewMemberJob.excessCargoCrewMemberPushback(new ArrayList<>(List.of(units * 9L + 20L, units * 3L + 15L, units * 8L + 8L)), units * 8L + 34L);
        score += excessCargoCrewMemberPushbackRes;
        double ancillaryShareCargoCrewMemberTowRes = VTSCargoCrewMemberCalc.ancillaryShareCargoCrewMemberTow((double) units * 3.57 + 21.7, (double) units * 2.6 + 14.9);
        score += (long) ancillaryShareCargoCrewMemberTowRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCargoCrewMemberRampRes = VTSCargoCrewMemberCalc.loadFactorPctCargoCrewMemberRamp((double) units * 2.19 + 5.1, (double) units * 2.84 + 17.5);
        score += (long) loadFactorPctCargoCrewMemberRampRes;
        long decodeCargoCrewMemberPalletRes = VTSCargoCrewMemberAdapter.decodeCargoCrewMemberPallet("TOW");
        score += decodeCargoCrewMemberPalletRes;
        String receiveCargoCrewMemberCabinRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberCabin("leave", 2244L);
        notes = notes + (";" + receiveCargoCrewMemberCabinRes);
        long excessCargoCrewMemberRadarRes = VTSCargoCrewMemberJob.excessCargoCrewMemberRadar(new ArrayList<>(List.of(9L, 3L, 72L)), 714L);
        score += excessCargoCrewMemberRadarRes;
        String summaryCargoCrewMemberPaxRes = VTSCargoCrewMemberMapper.summaryCargoCrewMemberPax(units * 3L + 36L, units * 2L + 40L);
        notes = notes + ("|" + summaryCargoCrewMemberPaxRes);
        boolean checkWindowCargoCrewMemberRes = VTSCargoCrewMember.checkWindowCargoCrewMember(1284L, 382L, 426L);
        if (checkWindowCargoCrewMemberRes) score += 5L;
        String windowNowCargoCrewMemberHoldRes = VTSCargoCrewMemberSchedule.windowNowCargoCrewMemberHold(1678L, 2407L);
        notes = notes + ("/" + windowNowCargoCrewMemberHoldRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCargoCrewMemberRes = VTSCargoCrewMember.netDifferenceCargoCrewMember(new ArrayList<>(List.of(44L, 36L, 24L)), new ArrayList<>(List.of(79L, 3L, 68L)), 1653L);
        score += netDifferenceCargoCrewMemberRes;
        long dominantCargoCrewMemberLineRes = VTSCargoCrewMember.dominantCargoCrewMemberLine(new ArrayList<>(List.of(units * 2L + 5L, units * 5L + 25L, units * 3L + 15L, units * 6L + 25L, units * 5L + 27L)), new ArrayList<>(List.of(units * 8L + 39L, units * 9L + 22L, units * 7L + 14L, units * 9L + 6L)));
        score += dominantCargoCrewMemberLineRes;
        List<Long> chunkByLoadCargoCrewMemberUpliftRes = VTSCargoCrewMemberJob.chunkByLoadCargoCrewMemberUplift(new ArrayList<>(List.of(83L, 43L, 12L)), 705L);
        score += chunkByLoadCargoCrewMemberUpliftRes.size();
        List<Long> chunkByLoadCargoCrewMemberApronRes = VTSCargoCrewMemberJob.chunkByLoadCargoCrewMemberApron(new ArrayList<>(List.of(20L, 2L, 38L, 90L)), 1951L);
        score += chunkByLoadCargoCrewMemberApronRes.size();
        boolean validateCargoCrewMemberManifestRes = VTSCargoCrewMemberValidator.validateCargoCrewMemberManifest(726L, 1967L);
        if (validateCargoCrewMemberManifestRes) score += 9L;
        long spreadOfCargoCrewMemberTurnRes = VTSCargoCrewMemberJob.spreadOfCargoCrewMemberTurn(new ArrayList<>(List.of(units * 4L + 32L, units * 1L + 38L, units * 6L + 39L, units * 4L + 23L)));
        score += spreadOfCargoCrewMemberTurnRes;
        boolean canProcessCargoCrewMemberRes = VTSCargoCrewMember.canProcessCargoCrewMember(818L, 733L, 1864L);
        if (canProcessCargoCrewMemberRes) score += 2L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCargoCrewMemberRes = VTSCargoCrewMember.rationCargoCrewMember(new ArrayList<>(List.of(units * 8L + 21L, units * 3L + 22L, units * 6L + 27L, units * 2L + 5L, units * 7L + 6L)), units * 5L + 8L);
        score += rationCargoCrewMemberRes.size();
        double tripFuelKgCargoCrewMemberDeiceRes = VTSCargoCrewMemberCalc.tripFuelKgCargoCrewMemberDeice((double) units * 3.67 + 29.4, (double) units * 1.83 + 7.9, (double) units * 3.94 + 25.7, (double) units * 3.11 + 3.9);
        score += (long) tripFuelKgCargoCrewMemberDeiceRes;
        String rateCargoCrewMemberConnectRes = VTSCargoCrewMemberPolicy.rateCargoCrewMemberConnect(units * 2L + 6L, units * 6L + 17L, units * 6L + 4L);
        notes = notes + (";" + rateCargoCrewMemberConnectRes);
        String digestCargoCrewMemberPaxRes = VTSCargoCrewMemberMapper.digestCargoCrewMemberPax(units * 5L + 20L, "A1", units * 1L + 28L);
        notes = notes + ("|" + digestCargoCrewMemberPaxRes);
        String rateCargoCrewMemberApronMemberRes = VTSCargoCrewMemberPolicy.rateCargoCrewMemberApronMember(521L, 1367L, true);
        notes = notes + ("|" + rateCargoCrewMemberApronMemberRes);
        List<Long> spreadCargoCrewMemberRes = VTSCargoCrewMember.spreadCargoCrewMember(428L, new ArrayList<>(List.of(28L, 37L, 65L, 86L)));
        score += spreadCargoCrewMemberRes.size();
        String vetCargoCrewMemberBoardingNotesRes = VTSCargoCrewMemberValidator.vetCargoCrewMemberBoardingNotes(2809L, 2071L);
        notes = notes + ("|" + vetCargoCrewMemberBoardingNotesRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoCrewMember review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoCrewMemberRerouteRes = VTSCargoCrewMemberSchedule.nextOpenDayCargoCrewMemberReroute(1206L, new ArrayList<>(List.of(71L, 66L, 14L, 43L)));
        score += nextOpenDayCargoCrewMemberRerouteRes;
        String exportCargoCrewMemberBoardingRes = VTSCargoCrewMemberMapper.exportCargoCrewMemberBoarding(units * 4L + 23L, "");
        notes = notes + ("," + exportCargoCrewMemberBoardingRes);
        long receiveCargoCrewMemberSlottingAmountRes = VTSCargoCrewMemberHandler.receiveCargoCrewMemberSlottingAmount("pax", units * 7L + 16L, units * 5L + 22L);
        score += receiveCargoCrewMemberSlottingAmountRes;
        long reconcileCargoCrewMemberRes = VTSCargoCrewMember.reconcileCargoCrewMember(new ArrayList<>(List.of(units * 8L + 40L, units * 4L + 8L, units * 2L + 2L, units * 9L + 24L)), new ArrayList<>(List.of(units * 9L + 21L, units * 9L + 29L, units * 1L + 25L)), units * 3L + 11L);
        score += reconcileCargoCrewMemberRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoCrewMember(String caseId, long units) {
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
