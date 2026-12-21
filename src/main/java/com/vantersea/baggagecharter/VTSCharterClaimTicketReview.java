package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterClaimTicket: runs every rule and layer of the entity in steps. */
public final class VTSCharterClaimTicketReview {
    private VTSCharterClaimTicketReview() {}

    // CharterClaimTicket review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterClaimTicketTaxiRes = VTSCharterClaimTicketJob.chunkByLoadCharterClaimTicketTaxi(new ArrayList<>(List.of(units * 8L + 36L, units * 8L + 10L, units * 1L + 27L, units * 5L + 11L)), units * 1L + 10L);
        score += chunkByLoadCharterClaimTicketTaxiRes.size();
        String rateCharterClaimTicketRerouteRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketReroute(units * 9L + 23L, units * 6L + 14L, units * 8L + 30L);
        notes = notes + (";" + rateCharterClaimTicketRerouteRes);
        String encodeCharterClaimTicketPushbackRes = VTSCharterClaimTicketAdapter.encodeCharterClaimTicketPushback(2106L);
        notes = notes + (";" + encodeCharterClaimTicketPushbackRes);
        long spreadOfCharterClaimTicketLoadRes = VTSCharterClaimTicketJob.spreadOfCharterClaimTicketLoad(new ArrayList<>(List.of(82L, 56L, 88L)));
        score += spreadOfCharterClaimTicketLoadRes;
        long missedRunsCharterClaimTicketHoldRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketHold(units * 6L + 9L, units * 5L + 21L);
        score += missedRunsCharterClaimTicketHoldRes;
        long decodeCharterClaimTicketSectorRes = VTSCharterClaimTicketAdapter.decodeCharterClaimTicketSector("HOLD");
        score += decodeCharterClaimTicketSectorRes;
        long decodeCharterClaimTicketHoldRes = VTSCharterClaimTicketAdapter.decodeCharterClaimTicketHold("PALLET");
        score += decodeCharterClaimTicketHoldRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterClaimTicketCargoRes = VTSCharterClaimTicketCalc.tripFuelKgCharterClaimTicketCargo((double) units * 0.53 + 18.4, (double) units * 3.07 + 4.4, (double) units * 1.53 + 7.3, (double) units * 3.72 + 27.6);
        score += (long) tripFuelKgCharterClaimTicketCargoRes;
        String snapshotCharterClaimTicketTurnRes = VTSCharterClaimTicketMapper.snapshotCharterClaimTicketTurn(units * 6L + 26L, "");
        notes = notes + ("/" + snapshotCharterClaimTicketTurnRes);
        double deiceFluidLitresCharterClaimTicketDispatchRes = VTSCharterClaimTicketCalc.deiceFluidLitresCharterClaimTicketDispatch((double) units * 1.39 + 9.6, (double) units * 3.48 + 10.7, (double) units * 2.06 + 7.4);
        score += (long) deiceFluidLitresCharterClaimTicketDispatchRes;
        long respondCharterClaimTicketUpliftWeightRes = VTSCharterClaimTicketHandler.respondCharterClaimTicketUpliftWeight("inspect", 825L, 2630L);
        score += respondCharterClaimTicketUpliftWeightRes;
        long apportionCharterClaimTicketRes = VTSCharterClaimTicket.apportionCharterClaimTicket(2458L, 774L, 2369L);
        score += apportionCharterClaimTicketRes;
        long steppedPenaltyCharterClaimTicketRes = VTSCharterClaimTicket.steppedPenaltyCharterClaimTicket(520L, 786L);
        score += steppedPenaltyCharterClaimTicketRes;
        long cappedAverageCharterClaimTicketRes = VTSCharterClaimTicket.cappedAverageCharterClaimTicket(new ArrayList<>(List.of(35L, 73L, 62L)), new ArrayList<>(List.of(37L, 76L, 1L, 4L)));
        score += cappedAverageCharterClaimTicketRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterClaimTicketPalletRes = VTSCharterClaimTicketJob.sampledSumCharterClaimTicketPallet(new ArrayList<>(List.of(units * 6L + 39L, units * 8L + 15L, units * 4L + 13L)));
        score += sampledSumCharterClaimTicketPalletRes;
        long runningBalanceCharterClaimTicketBoardingRes = VTSCharterClaimTicketJob.runningBalanceCharterClaimTicketBoarding(new ArrayList<>(List.of(9L, 72L, 51L)), 2755L);
        score += runningBalanceCharterClaimTicketBoardingRes;
        String auditCharterClaimTicketFareRes = VTSCharterClaimTicketAuditHook.auditCharterClaimTicketFare(caseId + "-a", caseId + "-b", units * 9L + 26L, units * 8L + 22L);
        notes = notes + ("," + auditCharterClaimTicketFareRes);
        String calendarCharterClaimTicketRes = VTSCharterClaimTicket.calendarCharterClaimTicket(16L, 4L);
        notes = notes + ("/" + calendarCharterClaimTicketRes);
        String rateCharterClaimTicketCouponMemberRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketCouponMember(2496L, 1496L, true);
        notes = notes + ("," + rateCharterClaimTicketCouponMemberRes);
        long nextRunCharterClaimTicketTurnRes = VTSCharterClaimTicketSchedule.nextRunCharterClaimTicketTurn(units * 1L + 39L);
        score += nextRunCharterClaimTicketTurnRes;
        long collapseRepeatsCharterClaimTicketPalletRes = VTSCharterClaimTicketJob.collapseRepeatsCharterClaimTicketPallet(new ArrayList<>(List.of(units * 1L + 11L, units * 7L + 18L, units * 4L + 8L, units * 6L + 38L)));
        score += collapseRepeatsCharterClaimTicketPalletRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankCharterClaimTicketRes = VTSCharterClaimTicket.rankCharterClaimTicket(333L, 651L, 2289L, false);
        score += rankCharterClaimTicketRes;
        long sampledSumCharterClaimTicketCargoRes = VTSCharterClaimTicketJob.sampledSumCharterClaimTicketCargo(new ArrayList<>(List.of(units * 8L + 33L, units * 1L + 26L, units * 8L + 7L, units * 7L + 14L, units * 6L + 4L)));
        score += sampledSumCharterClaimTicketCargoRes;
        String severityCharterClaimTicketTailRes = VTSCharterClaimTicketAuditHook.severityCharterClaimTicketTail("ops", 821L, 420L);
        notes = notes + (";" + severityCharterClaimTicketTailRes);
        List<Long> tallyBandsCharterClaimTicketHoldRes = VTSCharterClaimTicketJob.tallyBandsCharterClaimTicketHold(new ArrayList<>(List.of(units * 1L + 22L, units * 7L + 2L, units * 8L + 15L)));
        score += tallyBandsCharterClaimTicketHoldRes.size();
        long receiveCharterClaimTicketPalletAmountRes = VTSCharterClaimTicketHandler.receiveCharterClaimTicketPalletAmount("pushback", units * 5L + 4L, units * 4L + 39L);
        score += receiveCharterClaimTicketPalletAmountRes;
        String decideCharterClaimTicketPushbackTreeRes = VTSCharterClaimTicketPolicy.decideCharterClaimTicketPushbackTree(2137L, 2870L, 16L);
        notes = notes + ("/" + decideCharterClaimTicketPushbackTreeRes);
        String checkCharterClaimTicketApronNotesRes = VTSCharterClaimTicketValidator.checkCharterClaimTicketApronNotes(1030L, 41L);
        notes = notes + ("|" + checkCharterClaimTicketApronNotesRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterClaimTicketGateRes = VTSCharterClaimTicketMapper.exportCharterClaimTicketGate("A1", units * 7L + 11L);
        notes = notes + ("/" + exportCharterClaimTicketGateRes);
        String stampCharterClaimTicketManifestRes = VTSCharterClaimTicketAuditHook.stampCharterClaimTicketManifest("batch", "agent", 1546L, 254L);
        notes = notes + ("," + stampCharterClaimTicketManifestRes);
        long sampledSumCharterClaimTicketWeatherRes = VTSCharterClaimTicketJob.sampledSumCharterClaimTicketWeather(new ArrayList<>(List.of(units * 5L + 29L, units * 3L + 39L, units * 4L + 36L, units * 2L + 14L, units * 1L + 34L)));
        score += sampledSumCharterClaimTicketWeatherRes;
        double tripFuelKgCharterClaimTicketLoadRes = VTSCharterClaimTicketCalc.tripFuelKgCharterClaimTicketLoad((double) units * 1.11 + 28.1, (double) units * 2.57 + 14.9, (double) units * 0.57 + 2.8, (double) units * 3.83 + 21.4);
        score += (long) tripFuelKgCharterClaimTicketLoadRes;
        String receiveCharterClaimTicketMealRes = VTSCharterClaimTicketHandler.receiveCharterClaimTicketMeal("pay", 1190L);
        notes = notes + ("|" + receiveCharterClaimTicketMealRes);
        String rateCharterClaimTicketHoldScoreRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketHoldScore(1263L, 1773L, 1379L);
        notes = notes + ("," + rateCharterClaimTicketHoldScoreRes);
        double deiceFluidLitresCharterClaimTicketManifestRes = VTSCharterClaimTicketCalc.deiceFluidLitresCharterClaimTicketManifest((double) units * 0.95 + 19.8, (double) units * 2.32 + 1.3, (double) units * 3.14 + 4.1);
        score += (long) deiceFluidLitresCharterClaimTicketManifestRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterClaimTicketHoldRes = VTSCharterClaimTicketMapper.snapshotCharterClaimTicketHold("A1", units * 7L + 1L);
        notes = notes + ("|" + snapshotCharterClaimTicketHoldRes);
        String viewCharterClaimTicketKioskRes = VTSCharterClaimTicketMapper.viewCharterClaimTicketKiosk("A1", units * 5L + 6L);
        notes = notes + ("/" + viewCharterClaimTicketKioskRes);
        String encodeCharterClaimTicketRampRes = VTSCharterClaimTicketAdapter.encodeCharterClaimTicketRamp(2364L);
        notes = notes + ("|" + encodeCharterClaimTicketRampRes);
        long longestStreakCharterClaimTicketTailRes = VTSCharterClaimTicketJob.longestStreakCharterClaimTicketTail(new ArrayList<>(List.of(83L, 70L, 39L, 4L, 60L)), 1457L);
        score += longestStreakCharterClaimTicketTailRes;
        long envelopeSumCharterClaimTicketApronRes = VTSCharterClaimTicketAdapter.envelopeSumCharterClaimTicketApron(new ArrayList<>(List.of(35L, 5L, 12L)));
        score += envelopeSumCharterClaimTicketApronRes;
        double delayCompensationCharterClaimTicketApronRes = VTSCharterClaimTicketCalc.delayCompensationCharterClaimTicketApron((double) units * 3.63 + 23.7, (double) units * 2.16 + 22.8, (double) units * 0.7 + 8.4, (double) units * 0.76 + 13.0, (double) units * 3.09 + 16.6);
        score += (long) delayCompensationCharterClaimTicketApronRes;
        boolean checkCharterClaimTicketCrewOkRes = VTSCharterClaimTicketValidator.checkCharterClaimTicketCrewOk(2625L, 916L);
        if (checkCharterClaimTicketCrewOkRes) score += 9L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCharterClaimTicketKeyRes = VTSCharterClaimTicket.modularCharterClaimTicketKey(1150L);
        score += modularCharterClaimTicketKeyRes;
        String auditCharterClaimTicketBagRes = VTSCharterClaimTicketAuditHook.auditCharterClaimTicketBag("batch", "desk", 2221L, 1993L);
        notes = notes + (";" + auditCharterClaimTicketBagRes);
        double delayCompensationCharterClaimTicketApronCabinRes = VTSCharterClaimTicketCalc.delayCompensationCharterClaimTicketApronCabin((double) units * 1.23 + 17.3, (double) units * 3.3 + 6.9, (double) units * 2.82 + 24.7, (double) units * 3.26 + 4.9, (double) units * 2.92 + 17.8);
        score += (long) delayCompensationCharterClaimTicketApronCabinRes;
        double turnBufferMinCharterClaimTicketMealRes = VTSCharterClaimTicketCalc.turnBufferMinCharterClaimTicketMeal((double) units * 2.12 + 13.7, (double) units * 0.72 + 24.5, (double) units * 0.73 + 6.8, (double) units * 2.19 + 3.8);
        score += (long) turnBufferMinCharterClaimTicketMealRes;
        double reserveFuelKgCharterClaimTicketBlockRes = VTSCharterClaimTicketCalc.reserveFuelKgCharterClaimTicketBlock((double) units * 1.65 + 12.6, (double) units * 2.64 + 6.3, (double) units * 3.09 + 22.9);
        score += (long) reserveFuelKgCharterClaimTicketBlockRes;
        String absorbCharterClaimTicketStandRes = VTSCharterClaimTicketHandler.absorbCharterClaimTicketStand("pay", units * 9L + 34L);
        notes = notes + ("," + absorbCharterClaimTicketStandRes);
        long missedRunsCharterClaimTicketBoardingRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketBoarding(996L, 2523L);
        score += missedRunsCharterClaimTicketBoardingRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterClaimTicketWeatherRes = VTSCharterClaimTicketCalc.turnBufferMinCharterClaimTicketWeather((double) units * 1.12 + 1.9, (double) units * 3.24 + 27.2, (double) units * 1.17 + 27.2, (double) units * 3.55 + 16.2);
        score += (long) turnBufferMinCharterClaimTicketWeatherRes;
        List<Long> chunkByLoadCharterClaimTicketKioskRes = VTSCharterClaimTicketJob.chunkByLoadCharterClaimTicketKiosk(new ArrayList<>(List.of(units * 5L + 35L, units * 8L + 12L, units * 1L + 21L)), units * 5L + 2L);
        score += chunkByLoadCharterClaimTicketKioskRes.size();
        long averageCharterClaimTicketWeightedRes = VTSCharterClaimTicket.averageCharterClaimTicketWeighted(new ArrayList<>(List.of(10L, 78L, 65L, 58L)), new ArrayList<>(List.of(31L, 78L, 68L, 18L, 74L)));
        score += averageCharterClaimTicketWeightedRes;
        long nextRunCharterClaimTicketBoardingRes = VTSCharterClaimTicketSchedule.nextRunCharterClaimTicketBoarding(2733L);
        score += nextRunCharterClaimTicketBoardingRes;
        boolean isDueCharterClaimTicketApronRes = VTSCharterClaimTicketSchedule.isDueCharterClaimTicketApron(2118L, 949L, 560L);
        if (isDueCharterClaimTicketApronRes) score += 8L;
        long excessCharterClaimTicketRerouteRes = VTSCharterClaimTicketJob.excessCharterClaimTicketReroute(new ArrayList<>(List.of(units * 4L + 13L, units * 3L + 28L, units * 2L + 21L, units * 7L + 33L)), units * 7L + 8L);
        score += excessCharterClaimTicketRerouteRes;
        double reserveFuelKgCharterClaimTicketBeltRes = VTSCharterClaimTicketCalc.reserveFuelKgCharterClaimTicketBelt((double) units * 3.19 + 9.6, (double) units * 3.5 + 24.1, (double) units * 0.89 + 9.0);
        score += (long) reserveFuelKgCharterClaimTicketBeltRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterClaimTicketTowRes = VTSCharterClaimTicketSchedule.isDueCharterClaimTicketTow(units * 9L + 11L, units * 1L + 38L, units * 3L + 12L);
        if (isDueCharterClaimTicketTowRes) score += 3L;
        boolean handleCharterClaimTicketDispatchAcceptsRes = VTSCharterClaimTicketHandler.handleCharterClaimTicketDispatchAccepts("pay", units * 8L + 12L, units * 5L + 23L);
        if (handleCharterClaimTicketDispatchAcceptsRes) score += 3L;
        boolean isDuplicateCharterClaimTicketRes = VTSCharterClaimTicket.isDuplicateCharterClaimTicket(new ArrayList<>(List.of(units * 5L + 29L, units * 7L + 24L, units * 3L + 1L, units * 7L + 17L, units * 7L + 33L)), units * 7L + 24L, units * 5L + 7L);
        if (isDuplicateCharterClaimTicketRes) score += 5L;
        long envelopeSumCharterClaimTicketManifestRes = VTSCharterClaimTicketAdapter.envelopeSumCharterClaimTicketManifest(new ArrayList<>(List.of(units * 8L + 39L, units * 3L + 39L, units * 6L + 15L)));
        score += envelopeSumCharterClaimTicketManifestRes;
        String classifyCharterClaimTicketBeltMemberRes = VTSCharterClaimTicketPolicy.classifyCharterClaimTicketBeltMember(units * 4L + 4L, units * 3L + 15L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterClaimTicketBeltMemberRes);
        String labelCharterClaimTicketCargoRes = VTSCharterClaimTicketMapper.labelCharterClaimTicketCargo("A1", units * 2L + 27L);
        notes = notes + ("," + labelCharterClaimTicketCargoRes);
        String vetCharterClaimTicketCabinNotesRes = VTSCharterClaimTicketValidator.vetCharterClaimTicketCabinNotes(units * 1L + 27L, units * 9L + 20L);
        notes = notes + ("/" + vetCharterClaimTicketCabinNotesRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterClaimTicketBagRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketBag(units * 1L + 27L, units * 6L + 33L);
        score += missedRunsCharterClaimTicketBagRes;
        long locateCharterClaimTicketTwinRes = VTSCharterClaimTicket.locateCharterClaimTicketTwin(new ArrayList<>(List.of(units * 8L + 39L, units * 1L + 22L, units * 8L + 19L, units * 7L + 20L)), units * 9L + 36L, units * 3L + 8L);
        score += locateCharterClaimTicketTwinRes;
        String exportCharterClaimTicketBoardingRes = VTSCharterClaimTicketMapper.exportCharterClaimTicketBoarding("A1", units * 4L + 30L);
        notes = notes + ("/" + exportCharterClaimTicketBoardingRes);
        long unmatchedCharterClaimTicketRes = VTSCharterClaimTicket.unmatchedCharterClaimTicket(new ArrayList<>(List.of(54L, 61L, 26L, 41L)), new ArrayList<>(List.of(8L, 42L, 81L, 3L)), 2359L);
        score += unmatchedCharterClaimTicketRes;
        String validateCharterClaimTicketLoungeVerdictRes = VTSCharterClaimTicketValidator.validateCharterClaimTicketLoungeVerdict(1823L, 1590L);
        notes = notes + ("|" + validateCharterClaimTicketLoungeVerdictRes);
        long collapseRepeatsCharterClaimTicketRampRes = VTSCharterClaimTicketJob.collapseRepeatsCharterClaimTicketRamp(new ArrayList<>(List.of(units * 4L + 13L, units * 8L + 37L, units * 8L + 26L)));
        score += collapseRepeatsCharterClaimTicketRampRes;
        String classifyCharterClaimTicketCargoScoreRes = VTSCharterClaimTicketPolicy.classifyCharterClaimTicketCargoScore(units * 1L + 20L, units * 7L + 25L, units * 3L + 22L);
        notes = notes + ("," + classifyCharterClaimTicketCargoScoreRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterClaimTicketRampRes = VTSCharterClaimTicketJob.excessCharterClaimTicketRamp(new ArrayList<>(List.of(units * 8L + 36L, units * 7L + 11L, units * 3L + 20L)), units * 6L + 31L);
        score += excessCharterClaimTicketRampRes;
        List<Long> tallyBandsCharterClaimTicketBoardingRes = VTSCharterClaimTicketJob.tallyBandsCharterClaimTicketBoarding(new ArrayList<>(List.of(units * 9L + 21L, units * 3L + 3L, units * 5L + 3L, units * 4L + 12L, units * 7L + 29L)));
        score += tallyBandsCharterClaimTicketBoardingRes.size();
        boolean reactCharterClaimTicketApronAcceptsRes = VTSCharterClaimTicketHandler.reactCharterClaimTicketApronAccepts("inspect", units * 5L + 32L, units * 6L + 34L);
        if (reactCharterClaimTicketApronAcceptsRes) score += 1L;
        String vetCharterClaimTicketTailVerdictRes = VTSCharterClaimTicketValidator.vetCharterClaimTicketTailVerdict(240L, 450L);
        notes = notes + ("," + vetCharterClaimTicketTailVerdictRes);
        long escalateCharterClaimTicketRes = VTSCharterClaimTicket.escalateCharterClaimTicket(1183L, 718L);
        score += escalateCharterClaimTicketRes;
        long quoteCharterClaimTicketDispatchRatioRes = VTSCharterClaimTicket.quoteCharterClaimTicketDispatchRatio(units * 5L + 22L);
        score += quoteCharterClaimTicketDispatchRatioRes;
        long stepsPassedCharterClaimTicketRes = VTSCharterClaimTicket.stepsPassedCharterClaimTicket(176L, new ArrayList<>(List.of(81L, 5L, 69L)));
        score += stepsPassedCharterClaimTicketRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterClaimTicketRampRes = VTSCharterClaimTicketAuditHook.trailCharterClaimTicketRamp(caseId + "-d", caseId + "-b", units * 1L + 30L, units * 2L + 5L);
        notes = notes + ("," + trailCharterClaimTicketRampRes);
        String wrapCharterClaimTicketCouponRes = VTSCharterClaimTicketAdapter.wrapCharterClaimTicketCoupon("SLOT", units * 4L + 40L);
        notes = notes + ("/" + wrapCharterClaimTicketCouponRes);
        String routeCharterClaimTicketSlottingTreeRes = VTSCharterClaimTicketPolicy.routeCharterClaimTicketSlottingTree(units * 3L + 33L, units * 3L + 23L, units * 3L + 22L);
        notes = notes + ("|" + routeCharterClaimTicketSlottingTreeRes);
        long routeApprovalCharterClaimTicketRes = VTSCharterClaimTicket.routeApprovalCharterClaimTicket(units * 9L + 5L, units * 4L + 25L);
        score += routeApprovalCharterClaimTicketRes;
        long excessCharterClaimTicketHoldRes = VTSCharterClaimTicketJob.excessCharterClaimTicketHold(new ArrayList<>(List.of(units * 8L + 18L, units * 2L + 30L, units * 5L + 40L, units * 1L + 21L, units * 5L + 5L)), units * 6L + 24L);
        score += excessCharterClaimTicketHoldRes;
        String routeCharterClaimTicketRerouteMemberRes = VTSCharterClaimTicketPolicy.routeCharterClaimTicketRerouteMember(units * 8L + 36L, units * 5L + 11L, (units % 2L) == 0L);
        notes = notes + ("," + routeCharterClaimTicketRerouteMemberRes);
        String negotiateCharterClaimTicketBlockRes = VTSCharterClaimTicketAdapter.negotiateCharterClaimTicketBlock(457L, "TOW");
        notes = notes + (";" + negotiateCharterClaimTicketBlockRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCharterClaimTicketPaxWeightRes = VTSCharterClaimTicketHandler.handleCharterClaimTicketPaxWeight("boarding", 2166L, 746L);
        score += handleCharterClaimTicketPaxWeightRes;
        long decodeCharterClaimTicketFuelRes = VTSCharterClaimTicketAdapter.decodeCharterClaimTicketFuel("RAMP");
        score += decodeCharterClaimTicketFuelRes;
        String inspectCharterClaimTicketConnectNotesRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketConnectNotes(2116L, 2667L);
        notes = notes + ("|" + inspectCharterClaimTicketConnectNotesRes);
        String snapshotCharterClaimTicketFuelRes = VTSCharterClaimTicketMapper.snapshotCharterClaimTicketFuel("", units * 7L + 28L);
        notes = notes + (";" + snapshotCharterClaimTicketFuelRes);
        List<Long> apportionCharterClaimTicketLinesRes = VTSCharterClaimTicket.apportionCharterClaimTicketLines(2877L, new ArrayList<>(List.of(33L, 4L, 41L, 38L)));
        score += apportionCharterClaimTicketLinesRes.size();
        String gradeCharterClaimTicketCargoTreeRes = VTSCharterClaimTicketPolicy.gradeCharterClaimTicketCargoTree(units * 2L + 32L, units * 7L + 9L, units * 3L + 2L);
        notes = notes + ("/" + gradeCharterClaimTicketCargoTreeRes);
        String exportCharterClaimTicketSectorRes = VTSCharterClaimTicketMapper.exportCharterClaimTicketSector(units * 3L + 4L, "B2");
        notes = notes + ("|" + exportCharterClaimTicketSectorRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterClaimTicketPaxRes = VTSCharterClaimTicketValidator.checkCharterClaimTicketPax(557L, 1362L);
        if (checkCharterClaimTicketPaxRes) score += 4L;
        double takeoffMassKgCharterClaimTicketBagRes = VTSCharterClaimTicketCalc.takeoffMassKgCharterClaimTicketBag((double) units * 2.16 + 6.9, (double) units * 2.25 + 6.1, (double) units * 1.44 + 22.7, (double) units * 1.3 + 4.8);
        score += (long) takeoffMassKgCharterClaimTicketBagRes;
        String labelCharterClaimTicketStandRes = VTSCharterClaimTicketMapper.labelCharterClaimTicketStand(units * 8L + 25L, "A1");
        notes = notes + ("," + labelCharterClaimTicketStandRes);
        String gradeCharterClaimTicketWeatherMemberRes = VTSCharterClaimTicketPolicy.gradeCharterClaimTicketWeatherMember(2734L, 323L, true);
        notes = notes + ("," + gradeCharterClaimTicketWeatherMemberRes);
        double bagExcessFeeCharterClaimTicketTailRes = VTSCharterClaimTicketCalc.bagExcessFeeCharterClaimTicketTail((double) units * 2.21 + 20.3, (double) units * 2.86 + 8.5, (double) units * 3.99 + 2.7, (double) units * 2.44 + 21.4);
        score += (long) bagExcessFeeCharterClaimTicketTailRes;
        List<Long> chunkByLoadCharterClaimTicketDispatchRes = VTSCharterClaimTicketJob.chunkByLoadCharterClaimTicketDispatch(new ArrayList<>(List.of(60L, 17L, 53L)), 2321L);
        score += chunkByLoadCharterClaimTicketDispatchRes.size();
        String rateCharterClaimTicketSlotLadderRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketSlotLadder(units * 1L + 2L, units * 5L + 34L);
        notes = notes + ("|" + rateCharterClaimTicketSlotLadderRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCharterClaimTicketTailVerdictRes = VTSCharterClaimTicketValidator.validateCharterClaimTicketTailVerdict(units * 7L + 29L, units * 2L + 37L);
        notes = notes + ("|" + validateCharterClaimTicketTailVerdictRes);
        String gradeCharterClaimTicketStandLadderRes = VTSCharterClaimTicketPolicy.gradeCharterClaimTicketStandLadder(2461L, 2145L);
        notes = notes + (";" + gradeCharterClaimTicketStandLadderRes);
        long approvalForCharterClaimTicketRes = VTSCharterClaimTicket.approvalForCharterClaimTicket(2663L, 239L);
        score += approvalForCharterClaimTicketRes;
        boolean reactCharterClaimTicketBoardingAcceptsRes = VTSCharterClaimTicketHandler.reactCharterClaimTicketBoardingAccepts("void", 2571L, 1747L);
        if (reactCharterClaimTicketBoardingAcceptsRes) score += 1L;
        String rateCharterClaimTicketMealMemberRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketMealMember(2868L, 2609L, false);
        notes = notes + ("," + rateCharterClaimTicketMealMemberRes);
        boolean reactCharterClaimTicketMileageAcceptsRes = VTSCharterClaimTicketHandler.reactCharterClaimTicketMileageAccepts("inspect", 1649L, 2447L);
        if (reactCharterClaimTicketMileageAcceptsRes) score += 8L;
        String screenCharterClaimTicketTaxiNotesRes = VTSCharterClaimTicketValidator.screenCharterClaimTicketTaxiNotes(2261L, 234L);
        notes = notes + ("|" + screenCharterClaimTicketTaxiNotesRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterClaimTicketRerouteRes = VTSCharterClaimTicketAdapter.decodeCharterClaimTicketReroute("CREW");
        score += decodeCharterClaimTicketRerouteRes;
        long ladderCharterClaimTicketChargeRes = VTSCharterClaimTicket.ladderCharterClaimTicketCharge(units * 7L + 30L, units * 7L + 34L);
        score += ladderCharterClaimTicketChargeRes;
        String inspectCharterClaimTicketConnectNotesTowRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketConnectNotesTow(units * 2L + 6L, units * 8L + 9L);
        notes = notes + (";" + inspectCharterClaimTicketConnectNotesTowRes);
        String judgeCharterClaimTicketKioskScoreRes = VTSCharterClaimTicketPolicy.judgeCharterClaimTicketKioskScore(1603L, 835L, 2278L);
        notes = notes + ("/" + judgeCharterClaimTicketKioskScoreRes);
        String receiveCharterClaimTicketLoungeRes = VTSCharterClaimTicketHandler.receiveCharterClaimTicketLounge("void", units * 8L + 19L);
        notes = notes + ("," + receiveCharterClaimTicketLoungeRes);
        long staggerCharterClaimTicketRes = VTSCharterClaimTicket.staggerCharterClaimTicket(units * 7L + 5L, units * 6L + 38L, units * 3L + 11L);
        score += staggerCharterClaimTicketRes;
        double deiceFluidLitresCharterClaimTicketCargoRes = VTSCharterClaimTicketCalc.deiceFluidLitresCharterClaimTicketCargo((double) units * 3.03 + 19.2, (double) units * 2.61 + 6.6, (double) units * 3.94 + 22.7);
        score += (long) deiceFluidLitresCharterClaimTicketCargoRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterClaimTicketSlottingRes = VTSCharterClaimTicketAdapter.wrapCharterClaimTicketSlotting("??", units * 1L + 6L);
        notes = notes + ("," + wrapCharterClaimTicketSlottingRes);
        String receiveCharterClaimTicketSectorStrictRes = VTSCharterClaimTicketHandler.receiveCharterClaimTicketSectorStrict("void", 673L, 17L);
        notes = notes + ("|" + receiveCharterClaimTicketSectorStrictRes);
        List<Long> allocateCharterClaimTicketRes = VTSCharterClaimTicket.allocateCharterClaimTicket(2453L, new ArrayList<>(List.of(60L, 5L, 70L, 54L)));
        score += allocateCharterClaimTicketRes.size();
        long respondCharterClaimTicketBagWeightRes = VTSCharterClaimTicketHandler.respondCharterClaimTicketBagWeight("unknown", units * 1L + 14L, units * 6L + 33L);
        score += respondCharterClaimTicketBagWeightRes;
        long vetCharterClaimTicketSlottingErrorsRes = VTSCharterClaimTicketValidator.vetCharterClaimTicketSlottingErrors(units * 1L + 38L, units * 8L + 33L);
        score += vetCharterClaimTicketSlottingErrorsRes;
        String rateCharterClaimTicketBlockRes = VTSCharterClaimTicketPolicy.rateCharterClaimTicketBlock(2121L, 901L, 1619L);
        notes = notes + ("|" + rateCharterClaimTicketBlockRes);
        String stampCharterClaimTicketRes = VTSCharterClaimTicket.stampCharterClaimTicket(caseId + "-d", caseId + "-d", units * 9L + 35L, units * 3L + 33L);
        notes = notes + (";" + stampCharterClaimTicketRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCharterClaimTicketRes = VTSCharterClaimTicket.trimmedAverageCharterClaimTicket(new ArrayList<>(List.of(36L, 39L, 84L, 56L, 21L)), new ArrayList<>(List.of(28L, 79L, 18L, 90L, 57L)));
        score += trimmedAverageCharterClaimTicketRes;
        long forecastCharterClaimTicketRecentRes = VTSCharterClaimTicket.forecastCharterClaimTicketRecent(new ArrayList<>(List.of(49L, 35L, 35L, 60L)));
        score += forecastCharterClaimTicketRecentRes;
        String negotiateCharterClaimTicketSlotRes = VTSCharterClaimTicketAdapter.negotiateCharterClaimTicketSlot(1872L, "PALLET");
        notes = notes + ("," + negotiateCharterClaimTicketSlotRes);
        double crewDutyHoursCharterClaimTicketBagRes = VTSCharterClaimTicketCalc.crewDutyHoursCharterClaimTicketBag((double) units * 1.71 + 10.3, (double) units * 3.7 + 18.8, (double) units * 3.51 + 10.3);
        score += (long) crewDutyHoursCharterClaimTicketBagRes;
        long inspectCharterClaimTicketWeatherMaskRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketWeatherMask(2733L, 1849L);
        score += inspectCharterClaimTicketWeatherMaskRes;
        double crewDutyHoursCharterClaimTicketBeltRes = VTSCharterClaimTicketCalc.crewDutyHoursCharterClaimTicketBelt((double) units * 0.87 + 7.1, (double) units * 1.74 + 3.2, (double) units * 2.5 + 9.0);
        score += (long) crewDutyHoursCharterClaimTicketBeltRes;
        boolean inspectCharterClaimTicketCabinRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketCabin(2992L, 1991L);
        if (inspectCharterClaimTicketCabinRes) score += 2L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterClaimTicketWeatherRes = VTSCharterClaimTicketAuditHook.auditCharterClaimTicketWeather(caseId + "-b", caseId + "-a", units * 6L + 7L, units * 6L + 24L);
        notes = notes + (";" + auditCharterClaimTicketWeatherRes);
        long missedRunsCharterClaimTicketRerouteRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketReroute(units * 8L + 29L, units * 9L + 19L);
        score += missedRunsCharterClaimTicketRerouteRes;
        String vetCharterClaimTicketGalleyNotesRes = VTSCharterClaimTicketValidator.vetCharterClaimTicketGalleyNotes(617L, 1858L);
        notes = notes + ("/" + vetCharterClaimTicketGalleyNotesRes);
        long missedRunsCharterClaimTicketRadarRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketRadar(units * 4L + 21L, units * 3L + 18L);
        score += missedRunsCharterClaimTicketRadarRes;
        long decodeCharterClaimTicketSlottingRes = VTSCharterClaimTicketAdapter.decodeCharterClaimTicketSlotting("DISPATCH");
        score += decodeCharterClaimTicketSlottingRes;
        double tripFuelKgCharterClaimTicketUpgradeRes = VTSCharterClaimTicketCalc.tripFuelKgCharterClaimTicketUpgrade((double) units * 0.82 + 3.2, (double) units * 2.97 + 23.0, (double) units * 0.99 + 12.3, (double) units * 0.98 + 5.9);
        score += (long) tripFuelKgCharterClaimTicketUpgradeRes;
        long envelopeSumCharterClaimTicketGalleyRes = VTSCharterClaimTicketAdapter.envelopeSumCharterClaimTicketGalley(new ArrayList<>(List.of(units * 2L + 5L, units * 7L + 36L, units * 4L + 28L, units * 7L + 8L, units * 9L + 5L)));
        score += envelopeSumCharterClaimTicketGalleyRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCharterClaimTicketRampNotesRes = VTSCharterClaimTicketValidator.checkCharterClaimTicketRampNotes(530L, 722L);
        notes = notes + ("/" + checkCharterClaimTicketRampNotesRes);
        boolean isEligibleCharterClaimTicketRes = VTSCharterClaimTicket.isEligibleCharterClaimTicket(units * 2L + 15L, units * 1L + 17L, units * 4L + 39L);
        if (isEligibleCharterClaimTicketRes) score += 4L;
        boolean isDueCharterClaimTicketFuelRes = VTSCharterClaimTicketSchedule.isDueCharterClaimTicketFuel(units * 7L + 20L, units * 1L + 36L, units * 3L + 16L);
        if (isDueCharterClaimTicketFuelRes) score += 2L;
        List<Long> tallyBandsCharterClaimTicketGalleyRes = VTSCharterClaimTicketJob.tallyBandsCharterClaimTicketGalley(new ArrayList<>(List.of(units * 5L + 6L, units * 6L + 17L, units * 1L + 40L)));
        score += tallyBandsCharterClaimTicketGalleyRes.size();
        long longestStreakCharterClaimTicketUpgradeRes = VTSCharterClaimTicketJob.longestStreakCharterClaimTicketUpgrade(new ArrayList<>(List.of(68L, 44L, 79L)), 2104L);
        score += longestStreakCharterClaimTicketUpgradeRes;
        long ageCharterClaimTicketRes = VTSCharterClaimTicket.ageCharterClaimTicket(2499L, 1389L);
        score += ageCharterClaimTicketRes;
        String viewCharterClaimTicketBoardingRes = VTSCharterClaimTicketMapper.viewCharterClaimTicketBoarding(units * 6L + 35L, "");
        notes = notes + ("," + viewCharterClaimTicketBoardingRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterClaimTicketUpgradeRes = VTSCharterClaimTicketJob.batchCountCharterClaimTicketUpgrade(new ArrayList<>(List.of(20L, 87L, 15L, 58L)), 2451L);
        score += batchCountCharterClaimTicketUpgradeRes;
        long collapseRepeatsCharterClaimTicketRampFuelRes = VTSCharterClaimTicketJob.collapseRepeatsCharterClaimTicketRampFuel(new ArrayList<>(List.of(44L, 87L, 84L)));
        score += collapseRepeatsCharterClaimTicketRampFuelRes;
        long absorbCharterClaimTicketGalleyWeightRes = VTSCharterClaimTicketHandler.absorbCharterClaimTicketGalleyWeight("unknown", units * 9L + 1L, units * 7L + 17L);
        score += absorbCharterClaimTicketGalleyWeightRes;
        long countSwitchesCharterClaimTicketRes = VTSCharterClaimTicket.countSwitchesCharterClaimTicket(new ArrayList<>(List.of(units * 2L + 12L, units * 7L + 36L, units * 6L + 8L)));
        score += countSwitchesCharterClaimTicketRes;
        long missedRunsCharterClaimTicketBeltRes = VTSCharterClaimTicketSchedule.missedRunsCharterClaimTicketBelt(171L, 1121L);
        score += missedRunsCharterClaimTicketBeltRes;
        long runningBalanceCharterClaimTicketPushbackRes = VTSCharterClaimTicketJob.runningBalanceCharterClaimTicketPushback(new ArrayList<>(List.of(2L, 26L, 63L, 52L)), 2878L);
        score += runningBalanceCharterClaimTicketPushbackRes;
        long nextRunCharterClaimTicketRadarRes = VTSCharterClaimTicketSchedule.nextRunCharterClaimTicketRadar(738L);
        score += nextRunCharterClaimTicketRadarRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedCharterClaimTicketBalanceRes = VTSCharterClaimTicket.decayedCharterClaimTicketBalance(2235L, 2067L);
        score += decayedCharterClaimTicketBalanceRes;
        long bucketCharterClaimTicketRes = VTSCharterClaimTicket.bucketCharterClaimTicket(units * 7L + 12L, units * 1L + 4L);
        score += bucketCharterClaimTicketRes;
        long nearestCharterClaimTicketPointRes = VTSCharterClaimTicket.nearestCharterClaimTicketPoint(552L, new ArrayList<>(List.of(4L, 42L, 47L, 65L, 29L)));
        score += nearestCharterClaimTicketPointRes;
        boolean withinLimitCharterClaimTicketRes = VTSCharterClaimTicket.withinLimitCharterClaimTicket((double) units * 0.59 + 19.3, (double) units * 3.39 + 29.2, (double) units * 0.94 + 13.5);
        if (withinLimitCharterClaimTicketRes) score += 4L;
        String classifyCharterClaimTicketDispatchScoreRes = VTSCharterClaimTicketPolicy.classifyCharterClaimTicketDispatchScore(2122L, 346L, 2852L);
        notes = notes + ("/" + classifyCharterClaimTicketDispatchScoreRes);
        boolean checkWindowCharterClaimTicketRes = VTSCharterClaimTicket.checkWindowCharterClaimTicket(220L, 428L, 859L);
        if (checkWindowCharterClaimTicketRes) score += 1L;
        long batchCountCharterClaimTicketPaxRes = VTSCharterClaimTicketJob.batchCountCharterClaimTicketPax(new ArrayList<>(List.of(31L, 63L, 50L, 54L)), 1202L);
        score += batchCountCharterClaimTicketPaxRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCharterClaimTicketRes = VTSCharterClaimTicket.accrueLateCharterClaimTicket(45L, 2847L);
        score += accrueLateCharterClaimTicketRes;
        long roundedPriceCharterClaimTicketRes = VTSCharterClaimTicket.roundedPriceCharterClaimTicket(units * 3L + 29L, units * 8L + 34L, (units % 2L) == 0L);
        score += roundedPriceCharterClaimTicketRes;
        String judgeCharterClaimTicketHoldScoreRes = VTSCharterClaimTicketPolicy.judgeCharterClaimTicketHoldScore(1934L, 2673L, 1211L);
        notes = notes + ("," + judgeCharterClaimTicketHoldScoreRes);
        String snapshotCharterClaimTicketTowRes = VTSCharterClaimTicketMapper.snapshotCharterClaimTicketTow("A1", units * 3L + 18L);
        notes = notes + ("|" + snapshotCharterClaimTicketTowRes);
        String stateOfServiceCharterClaimTicketRes = VTSCharterClaimTicket.stateOfServiceCharterClaimTicket(units * 7L + 35L, units * 3L + 29L);
        notes = notes + ("/" + stateOfServiceCharterClaimTicketRes);
        boolean inspectCharterClaimTicketFuelOkRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketFuelOk(units * 2L + 6L, units * 4L + 21L);
        if (inspectCharterClaimTicketFuelOkRes) score += 2L;
        long smoothCharterClaimTicketDemandRes = VTSCharterClaimTicket.smoothCharterClaimTicketDemand(new ArrayList<>(List.of(6L, 45L, 16L, 46L, 83L)));
        score += smoothCharterClaimTicketDemandRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterClaimTicketUpgradeRes = VTSCharterClaimTicketCalc.yieldPerMileCharterClaimTicketUpgrade((double) units * 3.04 + 13.5, (double) units * 2.41 + 11.6);
        score += (long) yieldPerMileCharterClaimTicketUpgradeRes;
        long countOverCharterClaimTicketRes = VTSCharterClaimTicket.countOverCharterClaimTicket(new ArrayList<>(List.of(90L, 89L, 14L)), 132L);
        score += countOverCharterClaimTicketRes;
        long interpolateCharterClaimTicketRes = VTSCharterClaimTicket.interpolateCharterClaimTicket(units * 5L + 20L);
        score += interpolateCharterClaimTicketRes;
        long dominantCharterClaimTicketLineRes = VTSCharterClaimTicket.dominantCharterClaimTicketLine(new ArrayList<>(List.of(units * 2L + 18L, units * 4L + 9L, units * 1L + 33L, units * 8L + 25L, units * 4L + 37L)), new ArrayList<>(List.of(units * 2L + 1L, units * 3L + 38L, units * 6L + 30L, units * 5L + 36L, units * 2L + 13L)));
        score += dominantCharterClaimTicketLineRes;
        String reactCharterClaimTicketTaxiRes = VTSCharterClaimTicketHandler.reactCharterClaimTicketTaxi("tow", units * 6L + 17L);
        notes = notes + ("," + reactCharterClaimTicketTaxiRes);
        boolean inspectCharterClaimTicketApronOkRes = VTSCharterClaimTicketValidator.inspectCharterClaimTicketApronOk(2382L, 2320L);
        if (inspectCharterClaimTicketApronOkRes) score += 7L;
        String viewCharterClaimTicketBagRes = VTSCharterClaimTicketMapper.viewCharterClaimTicketBag(units * 1L + 1L, "A1");
        notes = notes + ("|" + viewCharterClaimTicketBagRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterClaimTicket review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterClaimTicketUpliftRes = VTSCharterClaimTicketAuditHook.severityCharterClaimTicketUplift("desk", 2194L, 1352L);
        notes = notes + ("|" + severityCharterClaimTicketUpliftRes);
        long luhnCharterClaimTicketReferenceRes = VTSCharterClaimTicket.luhnCharterClaimTicketReference(1963L);
        score += luhnCharterClaimTicketReferenceRes;
        String severityCharterClaimTicketFareRes = VTSCharterClaimTicketAuditHook.severityCharterClaimTicketFare("desk", 1606L, 1336L);
        notes = notes + ("," + severityCharterClaimTicketFareRes);
        long windowCharterClaimTicketMeanRes = VTSCharterClaimTicket.windowCharterClaimTicketMean(new ArrayList<>(List.of(units * 8L + 21L, units * 2L + 37L, units * 9L + 4L, units * 3L + 8L, units * 4L + 1L)), units * 5L + 18L);
        score += windowCharterClaimTicketMeanRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterClaimTicket(String caseId, long units) {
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
