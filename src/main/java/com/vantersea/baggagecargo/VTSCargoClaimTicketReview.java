package com.vantersea.baggagecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoClaimTicket: runs every rule and layer of the entity in steps. */
public final class VTSCargoClaimTicketReview {
    private VTSCargoClaimTicketReview() {}

    // CargoClaimTicket review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCargoClaimTicketSlottingWeightRes = VTSCargoClaimTicketHandler.absorbCargoClaimTicketSlottingWeight("unknown", units * 7L + 6L, units * 9L + 26L);
        score += absorbCargoClaimTicketSlottingWeightRes;
        String encodeCargoClaimTicketTaxiRes = VTSCargoClaimTicketAdapter.encodeCargoClaimTicketTaxi(726L);
        notes = notes + (";" + encodeCargoClaimTicketTaxiRes);
        long rankCargoClaimTicketRes = VTSCargoClaimTicket.rankCargoClaimTicket(units * 9L + 10L, units * 8L + 19L, units * 1L + 27L, (units % 2L) == 0L);
        score += rankCargoClaimTicketRes;
        String vetCargoClaimTicketTowNotesRes = VTSCargoClaimTicketValidator.vetCargoClaimTicketTowNotes(2922L, 856L);
        notes = notes + ("," + vetCargoClaimTicketTowNotesRes);
        String checkpointCargoClaimTicketGalleyRes = VTSCargoClaimTicketAuditHook.checkpointCargoClaimTicketGalley("desk", 1675L);
        notes = notes + ("," + checkpointCargoClaimTicketGalleyRes);
        long bandIndexCargoClaimTicketRes = VTSCargoClaimTicket.bandIndexCargoClaimTicket(units * 8L + 13L, new ArrayList<>(List.of(units * 5L + 37L, units * 3L + 12L, units * 8L + 20L)));
        score += bandIndexCargoClaimTicketRes;
        String wrapCargoClaimTicketBeltRes = VTSCargoClaimTicketAdapter.wrapCargoClaimTicketBelt("CARGO", 10L);
        notes = notes + ("," + wrapCargoClaimTicketBeltRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCargoClaimTicketLinesRes = VTSCargoClaimTicket.apportionCargoClaimTicketLines(114L, new ArrayList<>(List.of(20L, 3L, 39L, 34L, 6L)));
        score += apportionCargoClaimTicketLinesRes.size();
        long longestStreakCargoClaimTicketDeiceRes = VTSCargoClaimTicketJob.longestStreakCargoClaimTicketDeice(new ArrayList<>(List.of(units * 6L + 34L, units * 1L + 20L, units * 3L + 40L, units * 7L + 2L)), units * 6L + 37L);
        score += longestStreakCargoClaimTicketDeiceRes;
        long windowCargoClaimTicketMeanRes = VTSCargoClaimTicket.windowCargoClaimTicketMean(new ArrayList<>(List.of(units * 6L + 21L, units * 1L + 27L, units * 6L + 37L, units * 4L + 11L)), units * 1L + 23L);
        score += windowCargoClaimTicketMeanRes;
        long sampledSumCargoClaimTicketFuelRes = VTSCargoClaimTicketJob.sampledSumCargoClaimTicketFuel(new ArrayList<>(List.of(units * 8L + 15L, units * 7L + 37L, units * 5L + 30L, units * 6L + 5L, units * 5L + 20L)));
        score += sampledSumCargoClaimTicketFuelRes;
        String gradeCargoClaimTicketBoardingMemberRes = VTSCargoClaimTicketPolicy.gradeCargoClaimTicketBoardingMember(units * 1L + 36L, units * 3L + 17L, (units % 2L) == 0L);
        notes = notes + ("," + gradeCargoClaimTicketBoardingMemberRes);
        String checkCargoClaimTicketDispatchNotesRes = VTSCargoClaimTicketValidator.checkCargoClaimTicketDispatchNotes(units * 6L + 25L, units * 7L + 15L);
        notes = notes + ("/" + checkCargoClaimTicketDispatchNotesRes);
        String handleCargoClaimTicketTurnStrictRes = VTSCargoClaimTicketHandler.handleCargoClaimTicketTurnStrict("void", 40L, 14L);
        notes = notes + (";" + handleCargoClaimTicketTurnStrictRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoClaimTicketGateRes = VTSCargoClaimTicketJob.tallyBandsCargoClaimTicketGate(new ArrayList<>(List.of(units * 9L + 24L, units * 3L + 29L, units * 7L + 2L)));
        score += tallyBandsCargoClaimTicketGateRes.size();
        long spreadOfCargoClaimTicketWeatherRes = VTSCargoClaimTicketJob.spreadOfCargoClaimTicketWeather(new ArrayList<>(List.of(65L, 85L, 50L)));
        score += spreadOfCargoClaimTicketWeatherRes;
        String summaryCargoClaimTicketSlotRes = VTSCargoClaimTicketMapper.summaryCargoClaimTicketSlot("B2", units * 6L + 24L, units * 6L + 34L);
        notes = notes + ("," + summaryCargoClaimTicketSlotRes);
        long decodeCargoClaimTicketBlockRes = VTSCargoClaimTicketAdapter.decodeCargoClaimTicketBlock("REROUTE");
        score += decodeCargoClaimTicketBlockRes;
        String decideCargoClaimTicketBoardingScoreRes = VTSCargoClaimTicketPolicy.decideCargoClaimTicketBoardingScore(461L, 1130L, 910L);
        notes = notes + ("/" + decideCargoClaimTicketBoardingScoreRes);
        long sampledSumCargoClaimTicketBagRes = VTSCargoClaimTicketJob.sampledSumCargoClaimTicketBag(new ArrayList<>(List.of(units * 3L + 37L, units * 8L + 34L, units * 3L + 16L, units * 8L + 8L, units * 3L + 10L)));
        score += sampledSumCargoClaimTicketBagRes;
        long envelopeSumCargoClaimTicketBlockRes = VTSCargoClaimTicketAdapter.envelopeSumCargoClaimTicketBlock(new ArrayList<>(List.of(units * 9L + 8L, units * 2L + 6L, units * 8L + 28L)));
        score += envelopeSumCargoClaimTicketBlockRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCargoClaimTicketRes = VTSCargoClaimTicket.headroomCargoClaimTicket(2007L, 1257L);
        score += headroomCargoClaimTicketRes;
        long modularCargoClaimTicketKeyRes = VTSCargoClaimTicket.modularCargoClaimTicketKey(1682L);
        score += modularCargoClaimTicketKeyRes;
        long nextRunCargoClaimTicketMileageRes = VTSCargoClaimTicketSchedule.nextRunCargoClaimTicketMileage(units * 5L + 4L);
        score += nextRunCargoClaimTicketMileageRes;
        double deiceFluidLitresCargoClaimTicketKioskRes = VTSCargoClaimTicketCalc.deiceFluidLitresCargoClaimTicketKiosk((double) units * 2.18 + 13.9, (double) units * 3.09 + 11.9, (double) units * 3.7 + 19.4);
        score += (long) deiceFluidLitresCargoClaimTicketKioskRes;
        long sampledSumCargoClaimTicketMealRes = VTSCargoClaimTicketJob.sampledSumCargoClaimTicketMeal(new ArrayList<>(List.of(units * 5L + 24L, units * 7L + 15L, units * 4L + 1L)));
        score += sampledSumCargoClaimTicketMealRes;
        double bagExcessFeeCargoClaimTicketUpliftRes = VTSCargoClaimTicketCalc.bagExcessFeeCargoClaimTicketUplift((double) units * 1.39 + 12.2, (double) units * 1.95 + 2.9, (double) units * 3.27 + 20.1, (double) units * 1.21 + 2.4);
        score += (long) bagExcessFeeCargoClaimTicketUpliftRes;
        String decideCargoClaimTicketMealLadderRes = VTSCargoClaimTicketPolicy.decideCargoClaimTicketMealLadder(units * 7L + 15L, units * 2L + 36L);
        notes = notes + (";" + decideCargoClaimTicketMealLadderRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoClaimTicketBagMemberRes = VTSCargoClaimTicketPolicy.routeCargoClaimTicketBagMember(1654L, 385L, true);
        notes = notes + ("/" + routeCargoClaimTicketBagMemberRes);
        long overflowCostCargoClaimTicketRes = VTSCargoClaimTicket.overflowCostCargoClaimTicket(units * 8L + 4L, units * 1L + 28L);
        score += overflowCostCargoClaimTicketRes;
        boolean isDueCargoClaimTicketCrewRes = VTSCargoClaimTicketSchedule.isDueCargoClaimTicketCrew(units * 8L + 10L, units * 7L + 35L, units * 1L + 23L);
        if (isDueCargoClaimTicketCrewRes) score += 1L;
        String classifyCargoClaimTicketGateTreeRes = VTSCargoClaimTicketPolicy.classifyCargoClaimTicketGateTree(units * 4L + 25L, units * 4L + 37L, units * 5L + 18L);
        notes = notes + ("/" + classifyCargoClaimTicketGateTreeRes);
        double loadFactorPctCargoClaimTicketSlottingRes = VTSCargoClaimTicketCalc.loadFactorPctCargoClaimTicketSlotting((double) units * 1.19 + 19.7, (double) units * 2.11 + 21.1);
        score += (long) loadFactorPctCargoClaimTicketSlottingRes;
        long parityCargoClaimTicketRes = VTSCargoClaimTicket.parityCargoClaimTicket(units * 7L + 32L);
        score += parityCargoClaimTicketRes;
        double bagExcessFeeCargoClaimTicketStandRes = VTSCargoClaimTicketCalc.bagExcessFeeCargoClaimTicketStand((double) units * 1.18 + 9.4, (double) units * 0.69 + 8.5, (double) units * 2.37 + 28.2, (double) units * 2.62 + 6.9);
        score += (long) bagExcessFeeCargoClaimTicketStandRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoClaimTicketCargoMaskRes = VTSCargoClaimTicketValidator.vetCargoClaimTicketCargoMask(units * 8L + 12L, units * 2L + 26L);
        score += vetCargoClaimTicketCargoMaskRes;
        long longestStreakCargoClaimTicketStandRes = VTSCargoClaimTicketJob.longestStreakCargoClaimTicketStand(new ArrayList<>(List.of(52L, 72L, 36L, 90L, 24L)), 2125L);
        score += longestStreakCargoClaimTicketStandRes;
        boolean reactCargoClaimTicketWeatherAcceptsRes = VTSCargoClaimTicketHandler.reactCargoClaimTicketWeatherAccepts("pay", units * 7L + 20L, units * 4L + 19L);
        if (reactCargoClaimTicketWeatherAcceptsRes) score += 2L;
        long grantCargoClaimTicketWithinRes = VTSCargoClaimTicket.grantCargoClaimTicketWithin(units * 8L + 21L, units * 7L + 3L, units * 4L + 40L);
        score += grantCargoClaimTicketWithinRes;
        long missedRunsCargoClaimTicketDispatchRes = VTSCargoClaimTicketSchedule.missedRunsCargoClaimTicketDispatch(393L, 2183L);
        score += missedRunsCargoClaimTicketDispatchRes;
        boolean isDueCargoClaimTicketHangarRes = VTSCargoClaimTicketSchedule.isDueCargoClaimTicketHangar(81L, 149L, 496L);
        if (isDueCargoClaimTicketHangarRes) score += 8L;
        long batchCountCargoClaimTicketLoungeRes = VTSCargoClaimTicketJob.batchCountCargoClaimTicketLounge(new ArrayList<>(List.of(49L, 47L, 10L, 49L, 72L)), 107L);
        score += batchCountCargoClaimTicketLoungeRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoClaimTicketTowRes = VTSCargoClaimTicketJob.sampledSumCargoClaimTicketTow(new ArrayList<>(List.of(units * 7L + 25L, units * 5L + 21L, units * 4L + 23L)));
        score += sampledSumCargoClaimTicketTowRes;
        String checkCargoClaimTicketSlotVerdictRes = VTSCargoClaimTicketValidator.checkCargoClaimTicketSlotVerdict(2877L, 2824L);
        notes = notes + ("|" + checkCargoClaimTicketSlotVerdictRes);
        boolean isDueCargoClaimTicketWeatherRes = VTSCargoClaimTicketSchedule.isDueCargoClaimTicketWeather(1755L, 2498L, 1141L);
        if (isDueCargoClaimTicketWeatherRes) score += 5L;
        long ladderCargoClaimTicketChargeRes = VTSCargoClaimTicket.ladderCargoClaimTicketCharge(767L, 1645L);
        score += ladderCargoClaimTicketChargeRes;
        String snapshotCargoClaimTicketCouponRes = VTSCargoClaimTicketMapper.snapshotCargoClaimTicketCoupon("", units * 4L + 5L, units * 7L + 34L);
        notes = notes + ("|" + snapshotCargoClaimTicketCouponRes);
        long weighCargoClaimTicketPriorityRes = VTSCargoClaimTicket.weighCargoClaimTicketPriority(444L, 2082L, 2167L, true);
        score += weighCargoClaimTicketPriorityRes;
        long envelopeSumCargoClaimTicketStandRes = VTSCargoClaimTicketAdapter.envelopeSumCargoClaimTicketStand(new ArrayList<>(List.of(74L, 1L, 88L, 87L, 5L)));
        score += envelopeSumCargoClaimTicketStandRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long tallyCargoClaimTicketSlottingWeightRes = VTSCargoClaimTicket.tallyCargoClaimTicketSlottingWeight(units * 7L + 37L);
        score += tallyCargoClaimTicketSlottingWeightRes;
        long discountCargoClaimTicketRes = VTSCargoClaimTicket.discountCargoClaimTicket(units * 5L + 38L, units * 9L + 37L, (units % 2L) == 1L);
        score += discountCargoClaimTicketRes;
        double reserveFuelKgCargoClaimTicketCouponRes = VTSCargoClaimTicketCalc.reserveFuelKgCargoClaimTicketCoupon((double) units * 2.95 + 4.3, (double) units * 1.69 + 24.3, (double) units * 2.04 + 3.7);
        score += (long) reserveFuelKgCargoClaimTicketCouponRes;
        double delayCompensationCargoClaimTicketBlockRes = VTSCargoClaimTicketCalc.delayCompensationCargoClaimTicketBlock((double) units * 3.78 + 23.4, (double) units * 2.12 + 29.0, (double) units * 0.8 + 29.1, (double) units * 0.91 + 7.0, (double) units * 1.0 + 14.4);
        score += (long) delayCompensationCargoClaimTicketBlockRes;
        String windowNowCargoClaimTicketMileageRes = VTSCargoClaimTicketSchedule.windowNowCargoClaimTicketMileage(2452L, 547L);
        notes = notes + ("|" + windowNowCargoClaimTicketMileageRes);
        long collapseRepeatsCargoClaimTicketCouponRes = VTSCargoClaimTicketJob.collapseRepeatsCargoClaimTicketCoupon(new ArrayList<>(List.of(8L, 41L, 14L, 88L)));
        score += collapseRepeatsCargoClaimTicketCouponRes;
        String stampCargoClaimTicketRes = VTSCargoClaimTicket.stampCargoClaimTicket(caseId + "-b", caseId + "-d", units * 5L + 36L, units * 1L + 28L);
        notes = notes + (";" + stampCargoClaimTicketRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoClaimTicketSlotRes = VTSCargoClaimTicketMapper.viewCargoClaimTicketSlot("A1", units * 9L + 21L, units * 6L + 10L);
        notes = notes + ("/" + viewCargoClaimTicketSlotRes);
        long screenCargoClaimTicketKioskMaskRes = VTSCargoClaimTicketValidator.screenCargoClaimTicketKioskMask(586L, 1457L);
        score += screenCargoClaimTicketKioskMaskRes;
        boolean flagRepeatCargoClaimTicketRes = VTSCargoClaimTicket.flagRepeatCargoClaimTicket(new ArrayList<>(List.of(units * 2L + 22L, units * 3L + 4L, units * 1L + 39L)), units * 9L + 33L, units * 3L + 38L);
        if (flagRepeatCargoClaimTicketRes) score += 5L;
        String handleCargoClaimTicketSlotStrictRes = VTSCargoClaimTicketHandler.handleCargoClaimTicketSlotStrict("void", 964L, 54L);
        notes = notes + ("|" + handleCargoClaimTicketSlotStrictRes);
        String decideCargoClaimTicketLoungeScoreRes = VTSCargoClaimTicketPolicy.decideCargoClaimTicketLoungeScore(2345L, 619L, 434L);
        notes = notes + ("/" + decideCargoClaimTicketLoungeScoreRes);
        long longestStreakCargoClaimTicketUpliftRes = VTSCargoClaimTicketJob.longestStreakCargoClaimTicketUplift(new ArrayList<>(List.of(2L, 45L, 60L, 21L, 87L)), 1305L);
        score += longestStreakCargoClaimTicketUpliftRes;
        long envelopeSumCargoClaimTicketSectorRes = VTSCargoClaimTicketAdapter.envelopeSumCargoClaimTicketSector(new ArrayList<>(List.of(units * 7L + 22L, units * 9L + 15L, units * 2L + 23L, units * 1L + 7L)));
        score += envelopeSumCargoClaimTicketSectorRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCargoClaimTicketRes = VTSCargoClaimTicket.accrueLateCargoClaimTicket(units * 3L + 16L, units * 3L + 18L);
        score += accrueLateCargoClaimTicketRes;
        String wrapCargoClaimTicketGateRes = VTSCargoClaimTicketAdapter.wrapCargoClaimTicketGate("SLOTTING", units * 9L + 4L);
        notes = notes + (";" + wrapCargoClaimTicketGateRes);
        String rateCargoClaimTicketBagLadderRes = VTSCargoClaimTicketPolicy.rateCargoClaimTicketBagLadder(825L, 1647L);
        notes = notes + ("/" + rateCargoClaimTicketBagLadderRes);
        String screenCargoClaimTicketLoungeVerdictRes = VTSCargoClaimTicketValidator.screenCargoClaimTicketLoungeVerdict(2813L, 1513L);
        notes = notes + (";" + screenCargoClaimTicketLoungeVerdictRes);
        String checkpointCargoClaimTicketPalletRes = VTSCargoClaimTicketAuditHook.checkpointCargoClaimTicketPallet("batch", 2619L);
        notes = notes + ("," + checkpointCargoClaimTicketPalletRes);
        long runningBalanceCargoClaimTicketTurnRes = VTSCargoClaimTicketJob.runningBalanceCargoClaimTicketTurn(new ArrayList<>(List.of(87L, 5L, 89L, 78L)), 1985L);
        score += runningBalanceCargoClaimTicketTurnRes;
        long decodeCargoClaimTicketLoungeRes = VTSCargoClaimTicketAdapter.decodeCargoClaimTicketLounge("FUEL");
        score += decodeCargoClaimTicketLoungeRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoClaimTicketUpliftDeiceRes = VTSCargoClaimTicketJob.spreadOfCargoClaimTicketUpliftDeice(new ArrayList<>(List.of(units * 1L + 26L, units * 3L + 23L, units * 7L + 15L)));
        score += spreadOfCargoClaimTicketUpliftDeiceRes;
        long receiveCargoClaimTicketBoardingAmountRes = VTSCargoClaimTicketHandler.receiveCargoClaimTicketBoardingAmount("turn", 1016L, 377L);
        score += receiveCargoClaimTicketBoardingAmountRes;
        double delayCompensationCargoClaimTicketDispatchRes = VTSCargoClaimTicketCalc.delayCompensationCargoClaimTicketDispatch((double) units * 3.03 + 27.6, (double) units * 2.57 + 15.4, (double) units * 3.83 + 4.2, (double) units * 1.18 + 13.6, (double) units * 1.93 + 19.7);
        score += (long) delayCompensationCargoClaimTicketDispatchRes;
        long nextOpenDayCargoClaimTicketCargoRes = VTSCargoClaimTicketSchedule.nextOpenDayCargoClaimTicketCargo(852L, new ArrayList<>(List.of(20L, 30L, 46L, 86L)));
        score += nextOpenDayCargoClaimTicketCargoRes;
        String exportCargoClaimTicketTowRes = VTSCargoClaimTicketMapper.exportCargoClaimTicketTow(units * 6L + 16L, units * 8L + 26L, "B2");
        notes = notes + ("," + exportCargoClaimTicketTowRes);
        long countSwitchesCargoClaimTicketRes = VTSCargoClaimTicket.countSwitchesCargoClaimTicket(new ArrayList<>(List.of(units * 6L + 4L, units * 8L + 19L, units * 2L + 37L, units * 3L + 28L, units * 2L + 2L)));
        score += countSwitchesCargoClaimTicketRes;
        long spreadOfCargoClaimTicketUpliftRes = VTSCargoClaimTicketJob.spreadOfCargoClaimTicketUplift(new ArrayList<>(List.of(units * 1L + 4L, units * 5L + 3L, units * 9L + 32L, units * 3L + 4L)));
        score += spreadOfCargoClaimTicketUpliftRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondCargoClaimTicketRadarAcceptsRes = VTSCargoClaimTicketHandler.respondCargoClaimTicketRadarAccepts("void", units * 3L + 11L, units * 9L + 32L);
        if (respondCargoClaimTicketRadarAcceptsRes) score += 2L;
        double reserveFuelKgCargoClaimTicketCrewRes = VTSCargoClaimTicketCalc.reserveFuelKgCargoClaimTicketCrew((double) units * 1.54 + 1.4, (double) units * 0.54 + 3.5, (double) units * 1.95 + 27.5);
        score += (long) reserveFuelKgCargoClaimTicketCrewRes;
        boolean enforceCargoClaimTicketLimitRes = VTSCargoClaimTicket.enforceCargoClaimTicketLimit(28.2, 72.3, 117.7);
        if (enforceCargoClaimTicketLimitRes) score += 6L;
        long excessCargoClaimTicketHangarRes = VTSCargoClaimTicketJob.excessCargoClaimTicketHangar(new ArrayList<>(List.of(85L, 59L, 6L)), 2449L);
        score += excessCargoClaimTicketHangarRes;
        double reserveFuelKgCargoClaimTicketConnectRes = VTSCargoClaimTicketCalc.reserveFuelKgCargoClaimTicketConnect((double) units * 0.58 + 26.5, (double) units * 0.69 + 25.6, (double) units * 2.33 + 6.1);
        score += (long) reserveFuelKgCargoClaimTicketConnectRes;
        String classifyCargoClaimTicketCargoScoreRes = VTSCargoClaimTicketPolicy.classifyCargoClaimTicketCargoScore(units * 4L + 1L, units * 2L + 11L, units * 6L + 5L);
        notes = notes + (";" + classifyCargoClaimTicketCargoScoreRes);
        double ancillaryShareCargoClaimTicketDeiceRes = VTSCargoClaimTicketCalc.ancillaryShareCargoClaimTicketDeice((double) units * 1.77 + 1.2, (double) units * 2.96 + 7.2);
        score += (long) ancillaryShareCargoClaimTicketDeiceRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoClaimTicketManifestRes = VTSCargoClaimTicketJob.tallyBandsCargoClaimTicketManifest(new ArrayList<>(List.of(units * 7L + 37L, units * 6L + 12L, units * 3L + 10L, units * 1L + 34L)));
        score += tallyBandsCargoClaimTicketManifestRes.size();
        String stateOfServiceCargoClaimTicketRes = VTSCargoClaimTicket.stateOfServiceCargoClaimTicket(units * 1L + 21L, units * 5L + 39L);
        notes = notes + (";" + stateOfServiceCargoClaimTicketRes);
        long scoreCargoClaimTicketRes = VTSCargoClaimTicket.scoreCargoClaimTicket(units * 9L + 39L, units * 7L + 27L, units * 1L + 18L, (units % 2L) == 1L);
        score += scoreCargoClaimTicketRes;
        List<Long> rationCargoClaimTicketRes = VTSCargoClaimTicket.rationCargoClaimTicket(new ArrayList<>(List.of(units * 3L + 18L, units * 4L + 24L, units * 7L + 18L, units * 5L + 15L, units * 3L + 36L)), units * 7L + 15L);
        score += rationCargoClaimTicketRes.size();
        List<Long> tallyBandsCargoClaimTicketStandRes = VTSCargoClaimTicketJob.tallyBandsCargoClaimTicketStand(new ArrayList<>(List.of(units * 2L + 34L, units * 5L + 22L, units * 8L + 20L, units * 1L + 38L, units * 3L + 32L)));
        score += tallyBandsCargoClaimTicketStandRes.size();
        long compoundCargoClaimTicketPenaltyRes = VTSCargoClaimTicket.compoundCargoClaimTicketPenalty(481L, 1506L);
        score += compoundCargoClaimTicketPenaltyRes;
        String rateCargoClaimTicketKioskLadderRes = VTSCargoClaimTicketPolicy.rateCargoClaimTicketKioskLadder(units * 5L + 16L, units * 3L + 16L);
        notes = notes + ("/" + rateCargoClaimTicketKioskLadderRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCargoClaimTicketRes = VTSCargoClaimTicket.apportionCargoClaimTicket(1150L, 128L, 1669L);
        score += apportionCargoClaimTicketRes;
        String routeCargoClaimTicketTaxiTreeRes = VTSCargoClaimTicketPolicy.routeCargoClaimTicketTaxiTree(units * 9L + 12L, units * 3L + 19L, units * 8L + 26L);
        notes = notes + ("/" + routeCargoClaimTicketTaxiTreeRes);
        boolean checkCargoClaimTicketBlockRes = VTSCargoClaimTicketValidator.checkCargoClaimTicketBlock(1712L, 2167L);
        if (checkCargoClaimTicketBlockRes) score += 3L;
        long excessCargoClaimTicketGalleyRes = VTSCargoClaimTicketJob.excessCargoClaimTicketGalley(new ArrayList<>(List.of(52L, 24L, 57L, 23L)), 141L);
        score += excessCargoClaimTicketGalleyRes;
        String windowNowCargoClaimTicketBeltRes = VTSCargoClaimTicketSchedule.windowNowCargoClaimTicketBelt(1211L, 96L);
        notes = notes + ("," + windowNowCargoClaimTicketBeltRes);
        long respondCargoClaimTicketMealAmountRes = VTSCargoClaimTicketHandler.respondCargoClaimTicketMealAmount("uplift", 1478L, 2516L);
        score += respondCargoClaimTicketMealAmountRes;
        String rateCargoClaimTicketPalletMemberRes = VTSCargoClaimTicketPolicy.rateCargoClaimTicketPalletMember(1471L, 2194L, true);
        notes = notes + ("," + rateCargoClaimTicketPalletMemberRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoClaimTicketStandRes = VTSCargoClaimTicketCalc.takeoffMassKgCargoClaimTicketStand((double) units * 3.86 + 9.7, (double) units * 2.19 + 7.1, (double) units * 2.65 + 19.1, (double) units * 2.25 + 26.5);
        score += (long) takeoffMassKgCargoClaimTicketStandRes;
        String handleCargoClaimTicketBlockRes = VTSCargoClaimTicketHandler.handleCargoClaimTicketBlock("crew", units * 6L + 40L);
        notes = notes + ("," + handleCargoClaimTicketBlockRes);
        String windowNowCargoClaimTicketApronRes = VTSCargoClaimTicketSchedule.windowNowCargoClaimTicketApron(814L, 327L);
        notes = notes + ("|" + windowNowCargoClaimTicketApronRes);
        long prorateCargoClaimTicketDaysRes = VTSCargoClaimTicket.prorateCargoClaimTicketDays(2900L, 127L, 367L);
        score += prorateCargoClaimTicketDaysRes;
        long excessCargoClaimTicketLoungeRes = VTSCargoClaimTicketJob.excessCargoClaimTicketLounge(new ArrayList<>(List.of(units * 8L + 31L, units * 8L + 37L, units * 8L + 25L)), units * 1L + 26L);
        score += excessCargoClaimTicketLoungeRes;
        long staggerCargoClaimTicketRes = VTSCargoClaimTicket.staggerCargoClaimTicket(1976L, 423L, 2050L);
        score += staggerCargoClaimTicketRes;
        String auditCargoClaimTicketBoardingRes = VTSCargoClaimTicketAuditHook.auditCargoClaimTicketBoarding(caseId + "-a", caseId + "-c", units * 4L + 33L, units * 4L + 33L);
        notes = notes + (";" + auditCargoClaimTicketBoardingRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoClaimTicketRes = VTSCargoClaimTicket.trailCargoClaimTicket(caseId + "-c", caseId + "-b", units * 8L + 8L, units * 3L + 2L);
        notes = notes + (";" + trailCargoClaimTicketRes);
        boolean absorbCargoClaimTicketTowAcceptsRes = VTSCargoClaimTicketHandler.absorbCargoClaimTicketTowAccepts("unknown", 1053L, 2158L);
        if (absorbCargoClaimTicketTowAcceptsRes) score += 7L;
        long respondCargoClaimTicketCabinAmountRes = VTSCargoClaimTicketHandler.respondCargoClaimTicketCabinAmount("pay", 2394L, 1865L);
        score += respondCargoClaimTicketCabinAmountRes;
        String classifyCargoClaimTicketCargoRes = VTSCargoClaimTicketPolicy.classifyCargoClaimTicketCargo(units * 7L + 2L, units * 7L + 15L, units * 8L + 22L);
        notes = notes + ("," + classifyCargoClaimTicketCargoRes);
        String judgeCargoClaimTicketFuelLadderRes = VTSCargoClaimTicketPolicy.judgeCargoClaimTicketFuelLadder(2432L, 560L);
        notes = notes + ("," + judgeCargoClaimTicketFuelLadderRes);
        String calendarCargoClaimTicketRes = VTSCargoClaimTicket.calendarCargoClaimTicket(1391L, 5L);
        notes = notes + (";" + calendarCargoClaimTicketRes);
        String snapshotCargoClaimTicketFareRes = VTSCargoClaimTicketMapper.snapshotCargoClaimTicketFare(units * 5L + 38L, "B2");
        notes = notes + (";" + snapshotCargoClaimTicketFareRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCargoClaimTicketGateNotesRes = VTSCargoClaimTicketValidator.validateCargoClaimTicketGateNotes(units * 1L + 3L, units * 7L + 32L);
        notes = notes + (";" + validateCargoClaimTicketGateNotesRes);
        String classifyCargoClaimTicketPushbackScoreRes = VTSCargoClaimTicketPolicy.classifyCargoClaimTicketPushbackScore(units * 4L + 3L, units * 5L + 22L, units * 4L + 17L);
        notes = notes + (";" + classifyCargoClaimTicketPushbackScoreRes);
        boolean validateCargoClaimTicketKioskOkRes = VTSCargoClaimTicketValidator.validateCargoClaimTicketKioskOk(units * 5L + 34L, units * 4L + 37L);
        if (validateCargoClaimTicketKioskOkRes) score += 8L;
        long runningBalanceCargoClaimTicketManifestRes = VTSCargoClaimTicketJob.runningBalanceCargoClaimTicketManifest(new ArrayList<>(List.of(64L, 79L, 24L)), 2418L);
        score += runningBalanceCargoClaimTicketManifestRes;
        long splitCargoClaimTicketChargeRes = VTSCargoClaimTicket.splitCargoClaimTicketCharge(units * 8L + 25L, units * 3L + 13L, units * 5L + 38L);
        score += splitCargoClaimTicketChargeRes;
        double deiceFluidLitresCargoClaimTicketFuelRes = VTSCargoClaimTicketCalc.deiceFluidLitresCargoClaimTicketFuel((double) units * 3.31 + 14.0, (double) units * 3.94 + 3.2, (double) units * 0.74 + 12.8);
        score += (long) deiceFluidLitresCargoClaimTicketFuelRes;
        String viewCargoClaimTicketCabinRes = VTSCargoClaimTicketMapper.viewCargoClaimTicketCabin(units * 7L + 18L, "", units * 5L + 10L);
        notes = notes + ("/" + viewCargoClaimTicketCabinRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoClaimTicketHangarRes = VTSCargoClaimTicketAdapter.wrapCargoClaimTicketHangar("BOARDING", 451L);
        notes = notes + (";" + wrapCargoClaimTicketHangarRes);
        String summaryCargoClaimTicketHangarRes = VTSCargoClaimTicketMapper.summaryCargoClaimTicketHangar("", units * 7L + 26L, units * 5L + 7L);
        notes = notes + (";" + summaryCargoClaimTicketHangarRes);
        List<Long> tallyBandsCargoClaimTicketRerouteRes = VTSCargoClaimTicketJob.tallyBandsCargoClaimTicketReroute(new ArrayList<>(List.of(units * 7L + 19L, units * 2L + 13L, units * 6L + 15L, units * 2L + 35L)));
        score += tallyBandsCargoClaimTicketRerouteRes.size();
        String decideCargoClaimTicketUpliftMemberRes = VTSCargoClaimTicketPolicy.decideCargoClaimTicketUpliftMember(484L, 2917L, true);
        notes = notes + ("/" + decideCargoClaimTicketUpliftMemberRes);
        String snapshotCargoClaimTicketTailRes = VTSCargoClaimTicketMapper.snapshotCargoClaimTicketTail("", units * 7L + 40L, units * 9L + 32L);
        notes = notes + ("/" + snapshotCargoClaimTicketTailRes);
        String auditCargoClaimTicketTowRes = VTSCargoClaimTicketAuditHook.auditCargoClaimTicketTow("batch", "desk", 2554L, 874L);
        notes = notes + (";" + auditCargoClaimTicketTowRes);
        String checkpointCargoClaimTicketUpgradeRes = VTSCargoClaimTicketAuditHook.checkpointCargoClaimTicketUpgrade("batch", 2067L);
        notes = notes + (";" + checkpointCargoClaimTicketUpgradeRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoClaimTicketDispatchAmountRes = VTSCargoClaimTicketHandler.handleCargoClaimTicketDispatchAmount("void", units * 1L + 30L, units * 3L + 29L);
        score += handleCargoClaimTicketDispatchAmountRes;
        String hysteresisCargoClaimTicketRes = VTSCargoClaimTicket.hysteresisCargoClaimTicket(units * 3L + 29L, caseId + "-c");
        notes = notes + (";" + hysteresisCargoClaimTicketRes);
        long dominantCargoClaimTicketLineRes = VTSCargoClaimTicket.dominantCargoClaimTicketLine(new ArrayList<>(List.of(44L, 73L, 68L, 8L, 24L)), new ArrayList<>(List.of(64L, 77L, 2L, 59L)));
        score += dominantCargoClaimTicketLineRes;
        String classifyCargoClaimTicketStandRes = VTSCargoClaimTicketPolicy.classifyCargoClaimTicketStand(units * 4L + 21L, units * 6L + 10L, units * 4L + 11L);
        notes = notes + ("," + classifyCargoClaimTicketStandRes);
        String negotiateCargoClaimTicketLoungeRes = VTSCargoClaimTicketAdapter.negotiateCargoClaimTicketLounge(351L, "OPENED");
        notes = notes + ("|" + negotiateCargoClaimTicketLoungeRes);
        long decodeCargoClaimTicketCrewRes = VTSCargoClaimTicketAdapter.decodeCargoClaimTicketCrew("DEICE");
        score += decodeCargoClaimTicketCrewRes;
        String absorbCargoClaimTicketCabinStrictRes = VTSCargoClaimTicketHandler.absorbCargoClaimTicketCabinStrict("inspect", 941L, 36L);
        notes = notes + ("/" + absorbCargoClaimTicketCabinStrictRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCargoClaimTicketUpliftOkRes = VTSCargoClaimTicketValidator.vetCargoClaimTicketUpliftOk(units * 9L + 22L, units * 9L + 3L);
        if (vetCargoClaimTicketUpliftOkRes) score += 2L;
        long decodeCargoClaimTicketDispatchRes = VTSCargoClaimTicketAdapter.decodeCargoClaimTicketDispatch("PUSHBACK");
        score += decodeCargoClaimTicketDispatchRes;
        double ancillaryShareCargoClaimTicketTaxiRes = VTSCargoClaimTicketCalc.ancillaryShareCargoClaimTicketTaxi((double) units * 3.27 + 5.3, (double) units * 0.74 + 22.5);
        score += (long) ancillaryShareCargoClaimTicketTaxiRes;
        long vetCargoClaimTicketCouponMaskRes = VTSCargoClaimTicketValidator.vetCargoClaimTicketCouponMask(187L, 1017L);
        score += vetCargoClaimTicketCouponMaskRes;
        String wrapCargoClaimTicketUpgradeRes = VTSCargoClaimTicketAdapter.wrapCargoClaimTicketUpgrade("??", units * 1L + 4L);
        notes = notes + ("/" + wrapCargoClaimTicketUpgradeRes);
        boolean isEligibleCargoClaimTicketRes = VTSCargoClaimTicket.isEligibleCargoClaimTicket(1499L, 2940L, 938L);
        if (isEligibleCargoClaimTicketRes) score += 7L;
        String checkpointCargoClaimTicketLoungeRes = VTSCargoClaimTicketAuditHook.checkpointCargoClaimTicketLounge("batch", 856L);
        notes = notes + (";" + checkpointCargoClaimTicketLoungeRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCargoClaimTicketRes = VTSCargoClaimTicket.withinLimitCargoClaimTicket((double) units * 1.59 + 13.2, (double) units * 2.85 + 18.7, (double) units * 1.63 + 21.9);
        if (withinLimitCargoClaimTicketRes) score += 4L;
        double bagExcessFeeCargoClaimTicketCrewRes = VTSCargoClaimTicketCalc.bagExcessFeeCargoClaimTicketCrew((double) units * 1.1 + 1.6, (double) units * 1.49 + 2.6, (double) units * 3.93 + 16.6, (double) units * 3.74 + 12.1);
        score += (long) bagExcessFeeCargoClaimTicketCrewRes;
        long fairShareCargoClaimTicketRes = VTSCargoClaimTicket.fairShareCargoClaimTicket(units * 7L + 24L, units * 3L + 23L);
        score += fairShareCargoClaimTicketRes;
        String snapshotCargoClaimTicketMealRes = VTSCargoClaimTicketMapper.snapshotCargoClaimTicketMeal(units * 3L + 38L, units * 4L + 7L, "A1");
        notes = notes + (";" + snapshotCargoClaimTicketMealRes);
        double bagExcessFeeCargoClaimTicketPalletRes = VTSCargoClaimTicketCalc.bagExcessFeeCargoClaimTicketPallet((double) units * 3.45 + 17.8, (double) units * 2.73 + 12.8, (double) units * 2.23 + 1.7, (double) units * 1.42 + 3.5);
        score += (long) bagExcessFeeCargoClaimTicketPalletRes;
        String vetCargoClaimTicketBeltNotesRes = VTSCargoClaimTicketValidator.vetCargoClaimTicketBeltNotes(units * 7L + 38L, units * 6L + 6L);
        notes = notes + (";" + vetCargoClaimTicketBeltNotesRes);
        long steppedPenaltyCargoClaimTicketRes = VTSCargoClaimTicket.steppedPenaltyCargoClaimTicket(2302L, 2703L);
        score += steppedPenaltyCargoClaimTicketRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoClaimTicketBlockRes = VTSCargoClaimTicketSchedule.missedRunsCargoClaimTicketBlock(units * 3L + 36L, units * 4L + 16L);
        score += missedRunsCargoClaimTicketBlockRes;
        String respondCargoClaimTicketMileageStrictRes = VTSCargoClaimTicketHandler.respondCargoClaimTicketMileageStrict("boarding", 1336L, 35L);
        notes = notes + (";" + respondCargoClaimTicketMileageStrictRes);
        String exportCargoClaimTicketHoldRes = VTSCargoClaimTicketMapper.exportCargoClaimTicketHold(units * 8L + 21L, "");
        notes = notes + ("/" + exportCargoClaimTicketHoldRes);
        String labelCargoClaimTicketCargoRes = VTSCargoClaimTicketMapper.labelCargoClaimTicketCargo("B2", units * 4L + 24L, units * 4L + 8L);
        notes = notes + ("/" + labelCargoClaimTicketCargoRes);
        String decideCargoClaimTicketDispatchRes = VTSCargoClaimTicketPolicy.decideCargoClaimTicketDispatch(2822L, 138L, 1027L);
        notes = notes + ("," + decideCargoClaimTicketDispatchRes);
        String windowNowCargoClaimTicketPaxRes = VTSCargoClaimTicketSchedule.windowNowCargoClaimTicketPax(2103L, 42L);
        notes = notes + ("," + windowNowCargoClaimTicketPaxRes);
        String trailCargoClaimTicketCargoRes = VTSCargoClaimTicketAuditHook.trailCargoClaimTicketCargo("desk", "agent", 2657L, 2476L);
        notes = notes + (";" + trailCargoClaimTicketCargoRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingCargoClaimTicketRes = VTSCargoClaimTicket.pointsLoadingCargoClaimTicket(units * 3L + 5L, units * 4L + 6L);
        score += pointsLoadingCargoClaimTicketRes;
        double tripFuelKgCargoClaimTicketSlotRes = VTSCargoClaimTicketCalc.tripFuelKgCargoClaimTicketSlot((double) units * 3.67 + 13.7, (double) units * 2.86 + 19.0, (double) units * 1.76 + 6.2, (double) units * 3.16 + 25.4);
        score += (long) tripFuelKgCargoClaimTicketSlotRes;
        String summaryCargoClaimTicketUpgradeRes = VTSCargoClaimTicketMapper.summaryCargoClaimTicketUpgrade(units * 7L + 28L, "A1", units * 9L + 10L);
        notes = notes + ("," + summaryCargoClaimTicketUpgradeRes);
        long checkCargoClaimTicketSlottingMaskRes = VTSCargoClaimTicketValidator.checkCargoClaimTicketSlottingMask(1208L, 418L);
        score += checkCargoClaimTicketSlottingMaskRes;
        long netDifferenceCargoClaimTicketRes = VTSCargoClaimTicket.netDifferenceCargoClaimTicket(new ArrayList<>(List.of(units * 9L + 4L, units * 3L + 21L, units * 2L + 9L)), new ArrayList<>(List.of(units * 9L + 19L, units * 2L + 29L, units * 3L + 16L, units * 4L + 2L, units * 7L + 30L)), units * 8L + 6L);
        score += netDifferenceCargoClaimTicketRes;
        long stepsPassedCargoClaimTicketRes = VTSCargoClaimTicket.stepsPassedCargoClaimTicket(600L, new ArrayList<>(List.of(31L, 78L, 12L, 79L, 59L)));
        score += stepsPassedCargoClaimTicketRes;
        long smoothCargoClaimTicketDemandRes = VTSCargoClaimTicket.smoothCargoClaimTicketDemand(new ArrayList<>(List.of(34L, 29L, 24L, 11L, 45L)));
        score += smoothCargoClaimTicketDemandRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCargoClaimTicketCabinOkRes = VTSCargoClaimTicketValidator.checkCargoClaimTicketCabinOk(units * 8L + 14L, units * 6L + 24L);
        if (checkCargoClaimTicketCabinOkRes) score += 9L;
        String validateCargoClaimTicketBagVerdictRes = VTSCargoClaimTicketValidator.validateCargoClaimTicketBagVerdict(2487L, 2519L);
        notes = notes + ("|" + validateCargoClaimTicketBagVerdictRes);
        double reserveFuelKgCargoClaimTicketRerouteRes = VTSCargoClaimTicketCalc.reserveFuelKgCargoClaimTicketReroute((double) units * 3.51 + 19.8, (double) units * 1.47 + 26.1, (double) units * 3.91 + 24.3);
        score += (long) reserveFuelKgCargoClaimTicketRerouteRes;
        String negotiateCargoClaimTicketCouponRes = VTSCargoClaimTicketAdapter.negotiateCargoClaimTicketCoupon(860L, "MANIFEST");
        notes = notes + ("|" + negotiateCargoClaimTicketCouponRes);
        long weighCargoClaimTicketAgingRes = VTSCargoClaimTicket.weighCargoClaimTicketAging(units * 8L + 28L, units * 8L + 17L);
        score += weighCargoClaimTicketAgingRes;
        String trailCargoClaimTicketLoungeRes = VTSCargoClaimTicketAuditHook.trailCargoClaimTicketLounge("ops", "batch", 954L, 333L);
        notes = notes + (";" + trailCargoClaimTicketLoungeRes);
        String windowNowCargoClaimTicketWeatherRes = VTSCargoClaimTicketSchedule.windowNowCargoClaimTicketWeather(units * 4L + 4L, units * 7L + 24L);
        notes = notes + ("," + windowNowCargoClaimTicketWeatherRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoClaimTicket review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoClaimTicketFareRes = VTSCargoClaimTicketJob.excessCargoClaimTicketFare(new ArrayList<>(List.of(units * 2L + 39L, units * 2L + 30L, units * 6L + 11L)), units * 4L + 25L);
        score += excessCargoClaimTicketFareRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoClaimTicket(String caseId, long units) {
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
