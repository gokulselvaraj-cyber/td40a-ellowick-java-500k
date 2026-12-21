package com.vantersea.loungecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoSpecialAssistance: runs every rule and layer of the entity in steps. */
public final class VTSCargoSpecialAssistanceReview {
    private VTSCargoSpecialAssistanceReview() {}

    // CargoSpecialAssistance review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCargoSpecialAssistanceTowNotesRes = VTSCargoSpecialAssistanceValidator.validateCargoSpecialAssistanceTowNotes(units * 8L + 38L, units * 1L + 22L);
        notes = notes + (";" + validateCargoSpecialAssistanceTowNotesRes);
        String windowNowCargoSpecialAssistanceFareRes = VTSCargoSpecialAssistanceSchedule.windowNowCargoSpecialAssistanceFare(units * 6L + 11L, units * 2L + 9L);
        notes = notes + ("/" + windowNowCargoSpecialAssistanceFareRes);
        String labelCargoSpecialAssistanceCabinRes = VTSCargoSpecialAssistanceMapper.labelCargoSpecialAssistanceCabin("", units * 3L + 22L);
        notes = notes + ("," + labelCargoSpecialAssistanceCabinRes);
        String judgeCargoSpecialAssistanceRerouteMemberRes = VTSCargoSpecialAssistancePolicy.judgeCargoSpecialAssistanceRerouteMember(2885L, 114L, false);
        notes = notes + ("/" + judgeCargoSpecialAssistanceRerouteMemberRes);
        long decayedCargoSpecialAssistanceBalanceRes = VTSCargoSpecialAssistance.decayedCargoSpecialAssistanceBalance(1051L, 2942L);
        score += decayedCargoSpecialAssistanceBalanceRes;
        long receiveCargoSpecialAssistanceSectorAmountRes = VTSCargoSpecialAssistanceHandler.receiveCargoSpecialAssistanceSectorAmount("unknown", 464L, 1181L);
        score += receiveCargoSpecialAssistanceSectorAmountRes;
        long runningBalanceCargoSpecialAssistanceBeltRes = VTSCargoSpecialAssistanceJob.runningBalanceCargoSpecialAssistanceBelt(new ArrayList<>(List.of(11L, 2L, 63L, 3L, 14L)), 750L);
        score += runningBalanceCargoSpecialAssistanceBeltRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCargoSpecialAssistanceReferenceRes = VTSCargoSpecialAssistance.luhnCargoSpecialAssistanceReference(units * 6L + 13L);
        score += luhnCargoSpecialAssistanceReferenceRes;
        String exportCargoSpecialAssistancePushbackRes = VTSCargoSpecialAssistanceMapper.exportCargoSpecialAssistancePushback((units % 2L) == 0L, units * 4L + 23L);
        notes = notes + ("," + exportCargoSpecialAssistancePushbackRes);
        boolean respondCargoSpecialAssistanceStandAcceptsRes = VTSCargoSpecialAssistanceHandler.respondCargoSpecialAssistanceStandAccepts("slot", 1646L, 2501L);
        if (respondCargoSpecialAssistanceStandAcceptsRes) score += 6L;
        long receiveCargoSpecialAssistanceBeltAmountRes = VTSCargoSpecialAssistanceHandler.receiveCargoSpecialAssistanceBeltAmount("hold", 1594L, 559L);
        score += receiveCargoSpecialAssistanceBeltAmountRes;
        String auditCargoSpecialAssistanceCabinRes = VTSCargoSpecialAssistanceAuditHook.auditCargoSpecialAssistanceCabin("ops", "batch", 599L, 773L);
        notes = notes + (";" + auditCargoSpecialAssistanceCabinRes);
        double tripFuelKgCargoSpecialAssistanceGateRes = VTSCargoSpecialAssistanceCalc.tripFuelKgCargoSpecialAssistanceGate((double) units * 2.48 + 4.0, (double) units * 3.82 + 26.9, (double) units * 3.82 + 6.4, (double) units * 1.1 + 9.2);
        score += (long) tripFuelKgCargoSpecialAssistanceGateRes;
        List<Long> chunkByLoadCargoSpecialAssistanceCouponRes = VTSCargoSpecialAssistanceJob.chunkByLoadCargoSpecialAssistanceCoupon(new ArrayList<>(List.of(11L, 35L, 66L, 35L)), 2892L);
        score += chunkByLoadCargoSpecialAssistanceCouponRes.size();
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoSpecialAssistanceTaxiRes = VTSCargoSpecialAssistanceCalc.turnBufferMinCargoSpecialAssistanceTaxi((double) units * 3.22 + 20.1, (double) units * 2.36 + 19.1, (double) units * 3.31 + 22.4, (double) units * 3.26 + 6.2);
        score += (long) turnBufferMinCargoSpecialAssistanceTaxiRes;
        List<Long> spreadCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.spreadCargoSpecialAssistance(2010L, new ArrayList<>(List.of(21L, 24L, 87L, 8L, 43L)));
        score += spreadCargoSpecialAssistanceRes.size();
        long nextOpenDayCargoSpecialAssistanceGateRes = VTSCargoSpecialAssistanceSchedule.nextOpenDayCargoSpecialAssistanceGate(1460L, new ArrayList<>(List.of(16L, 43L, 43L)));
        score += nextOpenDayCargoSpecialAssistanceGateRes;
        boolean screenCargoSpecialAssistanceUpliftRes = VTSCargoSpecialAssistanceValidator.screenCargoSpecialAssistanceUplift(63L, 2578L);
        if (screenCargoSpecialAssistanceUpliftRes) score += 3L;
        String negotiateCargoSpecialAssistanceDeiceRes = VTSCargoSpecialAssistanceAdapter.negotiateCargoSpecialAssistanceDeice(1529L, "COMPLETE");
        notes = notes + (";" + negotiateCargoSpecialAssistanceDeiceRes);
        String wrapCargoSpecialAssistanceCouponRes = VTSCargoSpecialAssistanceAdapter.wrapCargoSpecialAssistanceCoupon("BAG", 1763L);
        notes = notes + ("|" + wrapCargoSpecialAssistanceCouponRes);
        String wrapCargoSpecialAssistanceCrewRes = VTSCargoSpecialAssistanceAdapter.wrapCargoSpecialAssistanceCrew("??", 2582L);
        notes = notes + ("/" + wrapCargoSpecialAssistanceCrewRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoSpecialAssistanceConnectRes = VTSCargoSpecialAssistanceSchedule.isDueCargoSpecialAssistanceConnect(1889L, 2176L, 1435L);
        if (isDueCargoSpecialAssistanceConnectRes) score += 1L;
        long decodeCargoSpecialAssistanceDispatchRes = VTSCargoSpecialAssistanceAdapter.decodeCargoSpecialAssistanceDispatch("PALLET");
        score += decodeCargoSpecialAssistanceDispatchRes;
        boolean checkCargoSpecialAssistanceBlockRes = VTSCargoSpecialAssistanceValidator.checkCargoSpecialAssistanceBlock(66L, 150L);
        if (checkCargoSpecialAssistanceBlockRes) score += 6L;
        double takeoffMassKgCargoSpecialAssistanceDispatchRes = VTSCargoSpecialAssistanceCalc.takeoffMassKgCargoSpecialAssistanceDispatch((double) units * 2.29 + 3.9, (double) units * 1.78 + 22.9, (double) units * 2.18 + 24.2, (double) units * 3.27 + 3.1);
        score += (long) takeoffMassKgCargoSpecialAssistanceDispatchRes;
        long spreadOfCargoSpecialAssistanceMealRes = VTSCargoSpecialAssistanceJob.spreadOfCargoSpecialAssistanceMeal(new ArrayList<>(List.of(units * 7L + 18L, units * 2L + 3L, units * 6L + 34L, units * 1L + 37L, units * 4L + 20L)));
        score += spreadOfCargoSpecialAssistanceMealRes;
        long envelopeSumCargoSpecialAssistanceDispatchRes = VTSCargoSpecialAssistanceAdapter.envelopeSumCargoSpecialAssistanceDispatch(new ArrayList<>(List.of(units * 4L + 40L, units * 8L + 9L, units * 1L + 26L)));
        score += envelopeSumCargoSpecialAssistanceDispatchRes;
        double turnBufferMinCargoSpecialAssistanceTowRes = VTSCargoSpecialAssistanceCalc.turnBufferMinCargoSpecialAssistanceTow((double) units * 2.58 + 3.0, (double) units * 1.21 + 8.3, (double) units * 0.6 + 7.1, (double) units * 1.97 + 23.3);
        score += (long) turnBufferMinCargoSpecialAssistanceTowRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long cappedAverageCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.cappedAverageCargoSpecialAssistance(new ArrayList<>(List.of(43L, 72L, 14L)), new ArrayList<>(List.of(27L, 26L, 66L, 22L)));
        score += cappedAverageCargoSpecialAssistanceRes;
        String windowNowCargoSpecialAssistanceCrewRes = VTSCargoSpecialAssistanceSchedule.windowNowCargoSpecialAssistanceCrew(units * 3L + 29L, units * 3L + 28L);
        notes = notes + ("|" + windowNowCargoSpecialAssistanceCrewRes);
        String routeCargoSpecialAssistanceDispatchRes = VTSCargoSpecialAssistancePolicy.routeCargoSpecialAssistanceDispatch(units * 7L + 16L, units * 9L + 12L, units * 3L + 3L);
        notes = notes + ("," + routeCargoSpecialAssistanceDispatchRes);
        String negotiateCargoSpecialAssistanceRampRes = VTSCargoSpecialAssistanceAdapter.negotiateCargoSpecialAssistanceRamp(2722L, "CARGO");
        notes = notes + ("|" + negotiateCargoSpecialAssistanceRampRes);
        long spreadOfCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceJob.spreadOfCargoSpecialAssistanceGalley(new ArrayList<>(List.of(units * 9L + 28L, units * 7L + 4L, units * 6L + 11L, units * 8L + 6L)));
        score += spreadOfCargoSpecialAssistanceGalleyRes;
        double crewDutyHoursCargoSpecialAssistanceCouponRes = VTSCargoSpecialAssistanceCalc.crewDutyHoursCargoSpecialAssistanceCoupon((double) units * 2.85 + 7.0, (double) units * 2.29 + 23.3, (double) units * 1.83 + 9.1);
        score += (long) crewDutyHoursCargoSpecialAssistanceCouponRes;
        List<Long> chunkByLoadCargoSpecialAssistanceBlockRes = VTSCargoSpecialAssistanceJob.chunkByLoadCargoSpecialAssistanceBlock(new ArrayList<>(List.of(units * 7L + 7L, units * 9L + 1L, units * 1L + 2L, units * 4L + 13L)), units * 8L + 20L);
        score += chunkByLoadCargoSpecialAssistanceBlockRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoSpecialAssistancePriorityRes = VTSCargoSpecialAssistance.weighCargoSpecialAssistancePriority(38L, 1962L, 1968L, true);
        score += weighCargoSpecialAssistancePriorityRes;
        long excessCargoSpecialAssistanceDeiceRes = VTSCargoSpecialAssistanceJob.excessCargoSpecialAssistanceDeice(new ArrayList<>(List.of(units * 7L + 10L, units * 3L + 10L, units * 8L + 27L)), units * 7L + 5L);
        score += excessCargoSpecialAssistanceDeiceRes;
        long roundedPriceCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.roundedPriceCargoSpecialAssistance(1972L, 2882L, true);
        score += roundedPriceCargoSpecialAssistanceRes;
        String windowNowCargoSpecialAssistanceFuelRes = VTSCargoSpecialAssistanceSchedule.windowNowCargoSpecialAssistanceFuel(1696L, 613L);
        notes = notes + (";" + windowNowCargoSpecialAssistanceFuelRes);
        long locateCargoSpecialAssistanceTwinRes = VTSCargoSpecialAssistance.locateCargoSpecialAssistanceTwin(new ArrayList<>(List.of(units * 6L + 18L, units * 9L + 25L, units * 3L + 38L)), units * 2L + 34L, units * 1L + 22L);
        score += locateCargoSpecialAssistanceTwinRes;
        long countOverCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.countOverCargoSpecialAssistance(new ArrayList<>(List.of(units * 3L + 6L, units * 7L + 2L, units * 1L + 8L, units * 5L + 30L)), units * 9L + 22L);
        score += countOverCargoSpecialAssistanceRes;
        String wrapCargoSpecialAssistanceKioskRes = VTSCargoSpecialAssistanceAdapter.wrapCargoSpecialAssistanceKiosk("FARE", units * 2L + 23L);
        notes = notes + ("|" + wrapCargoSpecialAssistanceKioskRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoSpecialAssistanceLoadRes = VTSCargoSpecialAssistancePolicy.decideCargoSpecialAssistanceLoad(units * 4L + 33L, units * 4L + 34L, units * 3L + 39L);
        notes = notes + ("," + decideCargoSpecialAssistanceLoadRes);
        String stampCargoSpecialAssistanceHangarRes = VTSCargoSpecialAssistanceAuditHook.stampCargoSpecialAssistanceHangar(caseId + "-d", caseId + "-d", units * 7L + 5L, units * 8L + 12L);
        notes = notes + ("," + stampCargoSpecialAssistanceHangarRes);
        long nextOpenDayCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceSchedule.nextOpenDayCargoSpecialAssistanceGalley(237L, new ArrayList<>(List.of(48L, 30L, 7L)));
        score += nextOpenDayCargoSpecialAssistanceGalleyRes;
        String stampCargoSpecialAssistanceTowRes = VTSCargoSpecialAssistanceAuditHook.stampCargoSpecialAssistanceTow("agent", "batch", 1863L, 1830L);
        notes = notes + (";" + stampCargoSpecialAssistanceTowRes);
        long handleCargoSpecialAssistanceTurnWeightRes = VTSCargoSpecialAssistanceHandler.handleCargoSpecialAssistanceTurnWeight("taxi", units * 8L + 16L, units * 9L + 40L);
        score += handleCargoSpecialAssistanceTurnWeightRes;
        String exportCargoSpecialAssistanceTailRes = VTSCargoSpecialAssistanceMapper.exportCargoSpecialAssistanceTail("B2", (units % 2L) == 1L);
        notes = notes + ("|" + exportCargoSpecialAssistanceTailRes);
        long checkDigitCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.checkDigitCargoSpecialAssistance(units * 3L + 27L);
        score += checkDigitCargoSpecialAssistanceRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoSpecialAssistanceTailMemberRes = VTSCargoSpecialAssistancePolicy.routeCargoSpecialAssistanceTailMember(2432L, 1427L, true);
        notes = notes + ("/" + routeCargoSpecialAssistanceTailMemberRes);
        boolean vetCargoSpecialAssistanceTailOkRes = VTSCargoSpecialAssistanceValidator.vetCargoSpecialAssistanceTailOk(units * 6L + 26L, units * 8L + 29L);
        if (vetCargoSpecialAssistanceTailOkRes) score += 1L;
        String vetCargoSpecialAssistanceRampVerdictRes = VTSCargoSpecialAssistanceValidator.vetCargoSpecialAssistanceRampVerdict(units * 2L + 26L, units * 2L + 35L);
        notes = notes + (";" + vetCargoSpecialAssistanceRampVerdictRes);
        String inspectCargoSpecialAssistanceKioskVerdictRes = VTSCargoSpecialAssistanceValidator.inspectCargoSpecialAssistanceKioskVerdict(2396L, 1666L);
        notes = notes + ("," + inspectCargoSpecialAssistanceKioskVerdictRes);
        boolean validateCargoSpecialAssistanceCouponRes = VTSCargoSpecialAssistanceValidator.validateCargoSpecialAssistanceCoupon(1743L, 2375L);
        if (validateCargoSpecialAssistanceCouponRes) score += 7L;
        String handleCargoSpecialAssistanceDispatchRes = VTSCargoSpecialAssistanceHandler.handleCargoSpecialAssistanceDispatch("unknown", 736L);
        notes = notes + (";" + handleCargoSpecialAssistanceDispatchRes);
        long missedRunsCargoSpecialAssistanceApronRes = VTSCargoSpecialAssistanceSchedule.missedRunsCargoSpecialAssistanceApron(units * 2L + 2L, units * 2L + 16L);
        score += missedRunsCargoSpecialAssistanceApronRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoSpecialAssistanceMileageRes = VTSCargoSpecialAssistanceJob.longestStreakCargoSpecialAssistanceMileage(new ArrayList<>(List.of(2L, 45L, 53L, 45L, 2L)), 1179L);
        score += longestStreakCargoSpecialAssistanceMileageRes;
        double turnBufferMinCargoSpecialAssistanceFuelRes = VTSCargoSpecialAssistanceCalc.turnBufferMinCargoSpecialAssistanceFuel((double) units * 3.82 + 27.8, (double) units * 1.88 + 3.0, (double) units * 2.96 + 24.8, (double) units * 2.86 + 21.6);
        score += (long) turnBufferMinCargoSpecialAssistanceFuelRes;
        long headroomCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.headroomCargoSpecialAssistance(units * 5L + 19L, units * 3L + 35L);
        score += headroomCargoSpecialAssistanceRes;
        long batchCountCargoSpecialAssistanceFuelRes = VTSCargoSpecialAssistanceJob.batchCountCargoSpecialAssistanceFuel(new ArrayList<>(List.of(56L, 68L, 17L)), 526L);
        score += batchCountCargoSpecialAssistanceFuelRes;
        double bagExcessFeeCargoSpecialAssistanceFareCabinRes = VTSCargoSpecialAssistanceCalc.bagExcessFeeCargoSpecialAssistanceFareCabin((double) units * 3.49 + 10.7, (double) units * 2.47 + 28.9, (double) units * 2.32 + 2.1, (double) units * 1.36 + 10.4);
        score += (long) bagExcessFeeCargoSpecialAssistanceFareCabinRes;
        long penaltyCargoSpecialAssistanceDelayRes = VTSCargoSpecialAssistance.penaltyCargoSpecialAssistanceDelay(units * 7L + 29L, units * 1L + 3L);
        score += penaltyCargoSpecialAssistanceDelayRes;
        boolean absorbCargoSpecialAssistanceGalleyAcceptsRes = VTSCargoSpecialAssistanceHandler.absorbCargoSpecialAssistanceGalleyAccepts("escort", units * 8L + 27L, units * 6L + 32L);
        if (absorbCargoSpecialAssistanceGalleyAcceptsRes) score += 7L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoSpecialAssistanceLoungeLadderRes = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceLoungeLadder(1061L, 1259L);
        notes = notes + (";" + classifyCargoSpecialAssistanceLoungeLadderRes);
        double bagExcessFeeCargoSpecialAssistanceFareRes = VTSCargoSpecialAssistanceCalc.bagExcessFeeCargoSpecialAssistanceFare((double) units * 1.17 + 11.3, (double) units * 3.19 + 9.6, (double) units * 1.97 + 20.6, (double) units * 3.05 + 21.6);
        score += (long) bagExcessFeeCargoSpecialAssistanceFareRes;
        String validateCargoSpecialAssistanceGateNotesRes = VTSCargoSpecialAssistanceValidator.validateCargoSpecialAssistanceGateNotes(units * 3L + 20L, units * 4L + 25L);
        notes = notes + ("/" + validateCargoSpecialAssistanceGateNotesRes);
        long delayCargoSpecialAssistanceRetryRes = VTSCargoSpecialAssistance.delayCargoSpecialAssistanceRetry(2131L, 2574L, 2410L);
        score += delayCargoSpecialAssistanceRetryRes;
        long collapseRepeatsCargoSpecialAssistancePalletRes = VTSCargoSpecialAssistanceJob.collapseRepeatsCargoSpecialAssistancePallet(new ArrayList<>(List.of(units * 2L + 38L, units * 3L + 1L, units * 4L + 22L, units * 4L + 22L)));
        score += collapseRepeatsCargoSpecialAssistancePalletRes;
        String trailCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.trailCargoSpecialAssistance("desk", "batch", 2274L, 182L);
        notes = notes + ("/" + trailCargoSpecialAssistanceRes);
        long approvalForCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.approvalForCargoSpecialAssistance(units * 8L + 33L, units * 1L + 36L);
        score += approvalForCargoSpecialAssistanceRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCargoSpecialAssistanceUpliftRes = VTSCargoSpecialAssistanceAuditHook.severityCargoSpecialAssistanceUplift(caseId + "-a", units * 6L + 13L, units * 3L + 28L);
        notes = notes + ("/" + severityCargoSpecialAssistanceUpliftRes);
        double bagExcessFeeCargoSpecialAssistanceFuelRes = VTSCargoSpecialAssistanceCalc.bagExcessFeeCargoSpecialAssistanceFuel((double) units * 2.4 + 24.0, (double) units * 3.69 + 12.1, (double) units * 3.58 + 18.5, (double) units * 1.8 + 6.0);
        score += (long) bagExcessFeeCargoSpecialAssistanceFuelRes;
        double reserveFuelKgCargoSpecialAssistancePushbackRes = VTSCargoSpecialAssistanceCalc.reserveFuelKgCargoSpecialAssistancePushback((double) units * 3.74 + 8.9, (double) units * 2.35 + 19.8, (double) units * 3.51 + 20.2);
        score += (long) reserveFuelKgCargoSpecialAssistancePushbackRes;
        long envelopeSumCargoSpecialAssistanceTurnRes = VTSCargoSpecialAssistanceAdapter.envelopeSumCargoSpecialAssistanceTurn(new ArrayList<>(List.of(units * 7L + 28L, units * 1L + 36L, units * 8L + 8L, units * 8L + 19L)));
        score += envelopeSumCargoSpecialAssistanceTurnRes;
        List<Long> allocateCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.allocateCargoSpecialAssistance(61L, new ArrayList<>(List.of(21L, 21L, 34L, 53L, 49L)));
        score += allocateCargoSpecialAssistanceRes.size();
        double ancillaryShareCargoSpecialAssistanceBeltRes = VTSCargoSpecialAssistanceCalc.ancillaryShareCargoSpecialAssistanceBelt((double) units * 3.4 + 2.4, (double) units * 2.48 + 29.0);
        score += (long) ancillaryShareCargoSpecialAssistanceBeltRes;
        String digestCargoSpecialAssistanceCabinRes = VTSCargoSpecialAssistanceMapper.digestCargoSpecialAssistanceCabin("", (units % 2L) == 1L);
        notes = notes + ("|" + digestCargoSpecialAssistanceCabinRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCargoSpecialAssistanceWeightedRes = VTSCargoSpecialAssistance.averageCargoSpecialAssistanceWeighted(new ArrayList<>(List.of(35L, 61L, 58L, 77L)), new ArrayList<>(List.of(60L, 77L, 13L)));
        score += averageCargoSpecialAssistanceWeightedRes;
        String encodeCargoSpecialAssistanceSectorRes = VTSCargoSpecialAssistanceAdapter.encodeCargoSpecialAssistanceSector(1335L);
        notes = notes + ("," + encodeCargoSpecialAssistanceSectorRes);
        long screenCargoSpecialAssistanceTurnErrorsRes = VTSCargoSpecialAssistanceValidator.screenCargoSpecialAssistanceTurnErrors(units * 3L + 15L, units * 9L + 2L);
        score += screenCargoSpecialAssistanceTurnErrorsRes;
        String routeCargoSpecialAssistanceBlockLadderRes = VTSCargoSpecialAssistancePolicy.routeCargoSpecialAssistanceBlockLadder(2571L, 1860L);
        notes = notes + (";" + routeCargoSpecialAssistanceBlockLadderRes);
        long validateCargoSpecialAssistanceFareErrorsRes = VTSCargoSpecialAssistanceValidator.validateCargoSpecialAssistanceFareErrors(units * 8L + 3L, units * 1L + 11L);
        score += validateCargoSpecialAssistanceFareErrorsRes;
        String gradeCargoSpecialAssistanceBlockRes = VTSCargoSpecialAssistancePolicy.gradeCargoSpecialAssistanceBlock(units * 4L + 21L, units * 9L + 8L, units * 5L + 28L);
        notes = notes + (";" + gradeCargoSpecialAssistanceBlockRes);
        long rankCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.rankCargoSpecialAssistance(1651L, 1393L, 1871L, false);
        score += rankCargoSpecialAssistanceRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceJob.runningBalanceCargoSpecialAssistanceGalley(new ArrayList<>(List.of(41L, 66L, 10L, 20L)), 149L);
        score += runningBalanceCargoSpecialAssistanceGalleyRes;
        long ladderCargoSpecialAssistanceChargeRes = VTSCargoSpecialAssistance.ladderCargoSpecialAssistanceCharge(340L, 2111L);
        score += ladderCargoSpecialAssistanceChargeRes;
        double reserveFuelKgCargoSpecialAssistanceCrewRes = VTSCargoSpecialAssistanceCalc.reserveFuelKgCargoSpecialAssistanceCrew((double) units * 1.15 + 24.6, (double) units * 3.66 + 25.2, (double) units * 1.49 + 7.7);
        score += (long) reserveFuelKgCargoSpecialAssistanceCrewRes;
        List<Long> chunkByLoadCargoSpecialAssistanceApronRes = VTSCargoSpecialAssistanceJob.chunkByLoadCargoSpecialAssistanceApron(new ArrayList<>(List.of(78L, 87L, 57L, 41L)), 688L);
        score += chunkByLoadCargoSpecialAssistanceApronRes.size();
        long batchCountCargoSpecialAssistanceRampRes = VTSCargoSpecialAssistanceJob.batchCountCargoSpecialAssistanceRamp(new ArrayList<>(List.of(65L, 30L, 40L)), 2044L);
        score += batchCountCargoSpecialAssistanceRampRes;
        long staggerCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.staggerCargoSpecialAssistance(units * 4L + 8L, units * 8L + 4L, units * 3L + 37L);
        score += staggerCargoSpecialAssistanceRes;
        long longestStreakCargoSpecialAssistanceRadarRes = VTSCargoSpecialAssistanceJob.longestStreakCargoSpecialAssistanceRadar(new ArrayList<>(List.of(63L, 78L, 37L)), 971L);
        score += longestStreakCargoSpecialAssistanceRadarRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceCalc.reserveFuelKgCargoSpecialAssistanceGalley((double) units * 0.51 + 7.6, (double) units * 3.92 + 15.6, (double) units * 0.94 + 16.3);
        score += (long) reserveFuelKgCargoSpecialAssistanceGalleyRes;
        long vetCargoSpecialAssistanceCabinErrorsRes = VTSCargoSpecialAssistanceValidator.vetCargoSpecialAssistanceCabinErrors(811L, 1754L);
        score += vetCargoSpecialAssistanceCabinErrorsRes;
        String rateCargoSpecialAssistanceGalleyLadderRes = VTSCargoSpecialAssistancePolicy.rateCargoSpecialAssistanceGalleyLadder(360L, 1086L);
        notes = notes + ("|" + rateCargoSpecialAssistanceGalleyLadderRes);
        String receiveCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceHandler.receiveCargoSpecialAssistanceGalley("drop", 43L);
        notes = notes + (";" + receiveCargoSpecialAssistanceGalleyRes);
        boolean flagRepeatCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.flagRepeatCargoSpecialAssistance(new ArrayList<>(List.of(units * 5L + 28L, units * 7L + 37L, units * 2L + 13L)), units * 7L + 38L, units * 3L + 17L);
        if (flagRepeatCargoSpecialAssistanceRes) score += 7L;
        long overflowCostCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.overflowCostCargoSpecialAssistance(units * 9L + 20L, units * 9L + 18L);
        score += overflowCostCargoSpecialAssistanceRes;
        String auditCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.auditCargoSpecialAssistance("batch", "desk", 2671L, 1692L);
        notes = notes + ("," + auditCargoSpecialAssistanceRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoSpecialAssistanceLoadRes = VTSCargoSpecialAssistanceJob.runningBalanceCargoSpecialAssistanceLoad(new ArrayList<>(List.of(units * 4L + 33L, units * 9L + 26L, units * 1L + 23L)), units * 2L + 19L);
        score += runningBalanceCargoSpecialAssistanceLoadRes;
        List<Long> rationCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.rationCargoSpecialAssistance(new ArrayList<>(List.of(units * 8L + 21L, units * 5L + 29L, units * 5L + 23L, units * 7L + 27L)), units * 5L + 21L);
        score += rationCargoSpecialAssistanceRes.size();
        String negotiateCargoSpecialAssistanceTaxiRes = VTSCargoSpecialAssistanceAdapter.negotiateCargoSpecialAssistanceTaxi(1103L, "STAND");
        notes = notes + ("/" + negotiateCargoSpecialAssistanceTaxiRes);
        String wrapCargoSpecialAssistanceTailRes = VTSCargoSpecialAssistanceAdapter.wrapCargoSpecialAssistanceTail("MEAL", units * 8L + 22L);
        notes = notes + ("|" + wrapCargoSpecialAssistanceTailRes);
        String judgeCargoSpecialAssistanceDispatchScoreRes = VTSCargoSpecialAssistancePolicy.judgeCargoSpecialAssistanceDispatchScore(units * 7L + 20L, units * 8L + 38L, units * 6L + 1L);
        notes = notes + (";" + judgeCargoSpecialAssistanceDispatchScoreRes);
        List<Long> apportionCargoSpecialAssistanceLinesRes = VTSCargoSpecialAssistance.apportionCargoSpecialAssistanceLines(1480L, new ArrayList<>(List.of(41L, 25L, 12L)));
        score += apportionCargoSpecialAssistanceLinesRes.size();
        String classifyCargoSpecialAssistanceRampScoreRes = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceRampScore(units * 9L + 23L, units * 4L + 38L, units * 8L + 17L);
        notes = notes + ("/" + classifyCargoSpecialAssistanceRampScoreRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoSpecialAssistanceKioskRes = VTSCargoSpecialAssistanceAuditHook.stampCargoSpecialAssistanceKiosk("agent", "agent", 1998L, 2039L);
        notes = notes + ("|" + stampCargoSpecialAssistanceKioskRes);
        List<Long> chunkByLoadCargoSpecialAssistanceFuelRes = VTSCargoSpecialAssistanceJob.chunkByLoadCargoSpecialAssistanceFuel(new ArrayList<>(List.of(units * 4L + 22L, units * 3L + 28L, units * 6L + 26L, units * 7L + 26L, units * 5L + 40L)), units * 5L + 32L);
        score += chunkByLoadCargoSpecialAssistanceFuelRes.size();
        String summaryCargoSpecialAssistanceHangarRes = VTSCargoSpecialAssistanceMapper.summaryCargoSpecialAssistanceHangar(units * 7L + 39L, "");
        notes = notes + ("," + summaryCargoSpecialAssistanceHangarRes);
        String respondCargoSpecialAssistanceTowRes = VTSCargoSpecialAssistanceHandler.respondCargoSpecialAssistanceTow("escort", 1149L);
        notes = notes + ("," + respondCargoSpecialAssistanceTowRes);
        long longestStreakCargoSpecialAssistanceKioskRes = VTSCargoSpecialAssistanceJob.longestStreakCargoSpecialAssistanceKiosk(new ArrayList<>(List.of(units * 2L + 36L, units * 5L + 20L, units * 4L + 35L, units * 9L + 33L, units * 9L + 7L)), units * 6L + 15L);
        score += longestStreakCargoSpecialAssistanceKioskRes;
        boolean vetCargoSpecialAssistanceManifestRes = VTSCargoSpecialAssistanceValidator.vetCargoSpecialAssistanceManifest(40L, 2713L);
        if (vetCargoSpecialAssistanceManifestRes) score += 7L;
        long absorbCargoSpecialAssistanceBlockWeightRes = VTSCargoSpecialAssistanceHandler.absorbCargoSpecialAssistanceBlockWeight("escort", 2237L, 2150L);
        score += absorbCargoSpecialAssistanceBlockWeightRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCargoSpecialAssistanceBeltVerdictRes = VTSCargoSpecialAssistanceValidator.screenCargoSpecialAssistanceBeltVerdict(1387L, 2529L);
        notes = notes + ("|" + screenCargoSpecialAssistanceBeltVerdictRes);
        String judgeCargoSpecialAssistanceDeiceScoreRes = VTSCargoSpecialAssistancePolicy.judgeCargoSpecialAssistanceDeiceScore(817L, 935L, 2716L);
        notes = notes + ("|" + judgeCargoSpecialAssistanceDeiceScoreRes);
        double loadFactorPctCargoSpecialAssistanceStandRes = VTSCargoSpecialAssistanceCalc.loadFactorPctCargoSpecialAssistanceStand((double) units * 2.22 + 2.6, (double) units * 2.6 + 11.7);
        score += (long) loadFactorPctCargoSpecialAssistanceStandRes;
        long quoteCargoSpecialAssistancePalletRatioRes = VTSCargoSpecialAssistance.quoteCargoSpecialAssistancePalletRatio(units * 5L + 21L);
        score += quoteCargoSpecialAssistancePalletRatioRes;
        long bandIndexCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.bandIndexCargoSpecialAssistance(605L, new ArrayList<>(List.of(72L, 39L, 77L, 3L)));
        score += bandIndexCargoSpecialAssistanceRes;
        String labelCargoSpecialAssistanceRampRes = VTSCargoSpecialAssistanceMapper.labelCargoSpecialAssistanceRamp((units % 2L) == 0L, units * 7L + 33L, "");
        notes = notes + (";" + labelCargoSpecialAssistanceRampRes);
        long excessCargoSpecialAssistanceGalleyRes = VTSCargoSpecialAssistanceJob.excessCargoSpecialAssistanceGalley(new ArrayList<>(List.of(units * 1L + 20L, units * 1L + 17L, units * 5L + 21L)), units * 1L + 6L);
        score += excessCargoSpecialAssistanceGalleyRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoSpecialAssistanceCargoRes = VTSCargoSpecialAssistanceJob.spreadOfCargoSpecialAssistanceCargo(new ArrayList<>(List.of(units * 5L + 12L, units * 1L + 18L, units * 6L + 17L, units * 8L + 19L, units * 3L + 10L)));
        score += spreadOfCargoSpecialAssistanceCargoRes;
        String viewCargoSpecialAssistanceRerouteRes = VTSCargoSpecialAssistanceMapper.viewCargoSpecialAssistanceReroute((units % 2L) == 0L, units * 2L + 18L, "");
        notes = notes + ("|" + viewCargoSpecialAssistanceRerouteRes);
        long grantCargoSpecialAssistanceWithinRes = VTSCargoSpecialAssistance.grantCargoSpecialAssistanceWithin(units * 6L + 14L, units * 8L + 18L, units * 4L + 19L);
        score += grantCargoSpecialAssistanceWithinRes;
        boolean isDueCargoSpecialAssistanceManifestRes = VTSCargoSpecialAssistanceSchedule.isDueCargoSpecialAssistanceManifest(units * 6L + 34L, units * 8L + 2L, units * 7L + 38L);
        if (isDueCargoSpecialAssistanceManifestRes) score += 7L;
        long decodeCargoSpecialAssistanceCrewRes = VTSCargoSpecialAssistanceAdapter.decodeCargoSpecialAssistanceCrew("WEATHER");
        score += decodeCargoSpecialAssistanceCrewRes;
        String classifyCargoSpecialAssistanceDispatchLadderRes = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceDispatchLadder(308L, 2801L);
        notes = notes + ("|" + classifyCargoSpecialAssistanceDispatchLadderRes);
        String absorbCargoSpecialAssistanceGateStrictRes = VTSCargoSpecialAssistanceHandler.absorbCargoSpecialAssistanceGateStrict("escort", 1246L, 50L);
        notes = notes + ("/" + absorbCargoSpecialAssistanceGateStrictRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.hysteresisCargoSpecialAssistance(units * 4L + 37L, caseId + "-b");
        notes = notes + ("," + hysteresisCargoSpecialAssistanceRes);
        String auditCargoSpecialAssistanceLoadRes = VTSCargoSpecialAssistanceAuditHook.auditCargoSpecialAssistanceLoad("ops", "desk", 1050L, 2006L);
        notes = notes + ("|" + auditCargoSpecialAssistanceLoadRes);
        double loadFactorPctCargoSpecialAssistanceTowRes = VTSCargoSpecialAssistanceCalc.loadFactorPctCargoSpecialAssistanceTow((double) units * 3.26 + 10.5, (double) units * 3.01 + 15.7);
        score += (long) loadFactorPctCargoSpecialAssistanceTowRes;
        String judgeCargoSpecialAssistancePalletScoreRes = VTSCargoSpecialAssistancePolicy.judgeCargoSpecialAssistancePalletScore(2514L, 856L, 316L);
        notes = notes + ("|" + judgeCargoSpecialAssistancePalletScoreRes);
        long trendCargoSpecialAssistanceOutlookRes = VTSCargoSpecialAssistance.trendCargoSpecialAssistanceOutlook(new ArrayList<>(List.of(88L, 77L, 70L)), 961L);
        score += trendCargoSpecialAssistanceOutlookRes;
        long nextOpenDayCargoSpecialAssistanceBoardingRes = VTSCargoSpecialAssistanceSchedule.nextOpenDayCargoSpecialAssistanceBoarding(units * 9L + 3L, new ArrayList<>(List.of(units * 9L + 16L, units * 1L + 5L, units * 7L + 9L, units * 6L + 2L, units * 9L + 8L)));
        score += nextOpenDayCargoSpecialAssistanceBoardingRes;
        long priceCargoSpecialAssistanceBoardingRatioRes = VTSCargoSpecialAssistance.priceCargoSpecialAssistanceBoardingRatio(units * 7L + 40L);
        score += priceCargoSpecialAssistanceBoardingRatioRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoSpecialAssistanceDeiceNotesRes = VTSCargoSpecialAssistanceValidator.checkCargoSpecialAssistanceDeiceNotes(374L, 614L);
        notes = notes + ("/" + checkCargoSpecialAssistanceDeiceNotesRes);
        boolean withinLimitCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.withinLimitCargoSpecialAssistance((double) units * 3.5 + 20.1, (double) units * 1.47 + 15.9, (double) units * 2.13 + 10.5);
        if (withinLimitCargoSpecialAssistanceRes) score += 7L;
        long dominantCargoSpecialAssistanceLineRes = VTSCargoSpecialAssistance.dominantCargoSpecialAssistanceLine(new ArrayList<>(List.of(units * 2L + 7L, units * 7L + 23L, units * 6L + 36L, units * 8L + 36L)), new ArrayList<>(List.of(units * 2L + 25L, units * 2L + 8L, units * 5L + 5L)));
        score += dominantCargoSpecialAssistanceLineRes;
        String classifyCargoSpecialAssistanceStandTreeRes = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceStandTree(units * 3L + 33L, units * 3L + 25L, units * 1L + 16L);
        notes = notes + ("/" + classifyCargoSpecialAssistanceStandTreeRes);
        long smoothCargoSpecialAssistanceDemandRes = VTSCargoSpecialAssistance.smoothCargoSpecialAssistanceDemand(new ArrayList<>(List.of(77L, 40L, 3L, 57L, 69L)));
        score += smoothCargoSpecialAssistanceDemandRes;
        long batchCountCargoSpecialAssistanceRerouteRes = VTSCargoSpecialAssistanceJob.batchCountCargoSpecialAssistanceReroute(new ArrayList<>(List.of(78L, 80L, 66L, 22L, 31L)), 60L);
        score += batchCountCargoSpecialAssistanceRerouteRes;
        long collapseRepeatsCargoSpecialAssistanceTurnRes = VTSCargoSpecialAssistanceJob.collapseRepeatsCargoSpecialAssistanceTurn(new ArrayList<>(List.of(29L, 19L, 41L, 80L, 11L)));
        score += collapseRepeatsCargoSpecialAssistanceTurnRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoSpecialAssistanceBoardingTreeRes = VTSCargoSpecialAssistancePolicy.judgeCargoSpecialAssistanceBoardingTree(942L, 703L, 950L);
        notes = notes + ("|" + judgeCargoSpecialAssistanceBoardingTreeRes);
        String exportCargoSpecialAssistanceSlotRes = VTSCargoSpecialAssistanceMapper.exportCargoSpecialAssistanceSlot((units % 2L) == 0L, units * 2L + 14L, "B2");
        notes = notes + ("," + exportCargoSpecialAssistanceSlotRes);
        String labelCargoSpecialAssistanceLoadRes = VTSCargoSpecialAssistanceMapper.labelCargoSpecialAssistanceLoad("B2", (units % 2L) == 1L);
        notes = notes + ("|" + labelCargoSpecialAssistanceLoadRes);
        String severityCargoSpecialAssistanceTowRes = VTSCargoSpecialAssistanceAuditHook.severityCargoSpecialAssistanceTow(caseId + "-b", units * 4L + 33L, units * 2L + 12L);
        notes = notes + ("," + severityCargoSpecialAssistanceTowRes);
        String exportCargoSpecialAssistanceTurnRes = VTSCargoSpecialAssistanceMapper.exportCargoSpecialAssistanceTurn((units % 2L) == 0L, units * 2L + 28L, "");
        notes = notes + (";" + exportCargoSpecialAssistanceTurnRes);
        long decodeCargoSpecialAssistanceRampRes = VTSCargoSpecialAssistanceAdapter.decodeCargoSpecialAssistanceRamp("MILEAGE");
        score += decodeCargoSpecialAssistanceRampRes;
        long receiveCargoSpecialAssistanceDispatchAmountRes = VTSCargoSpecialAssistanceHandler.receiveCargoSpecialAssistanceDispatchAmount("unknown", 1311L, 1977L);
        score += receiveCargoSpecialAssistanceDispatchAmountRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long compoundCargoSpecialAssistancePenaltyRes = VTSCargoSpecialAssistance.compoundCargoSpecialAssistancePenalty(2385L, 420L);
        score += compoundCargoSpecialAssistancePenaltyRes;
        long excessCargoSpecialAssistanceDeiceCouponRes = VTSCargoSpecialAssistanceJob.excessCargoSpecialAssistanceDeiceCoupon(new ArrayList<>(List.of(16L, 28L, 85L)), 172L);
        score += excessCargoSpecialAssistanceDeiceCouponRes;
        boolean isDueCargoSpecialAssistanceFareRes = VTSCargoSpecialAssistanceSchedule.isDueCargoSpecialAssistanceFare(units * 9L + 24L, units * 5L + 3L, units * 5L + 29L);
        if (isDueCargoSpecialAssistanceFareRes) score += 2L;
        String stampCargoSpecialAssistanceBagRes = VTSCargoSpecialAssistanceAuditHook.stampCargoSpecialAssistanceBag("batch", "batch", 1633L, 360L);
        notes = notes + (";" + stampCargoSpecialAssistanceBagRes);
        long nextRunCargoSpecialAssistanceHoldRes = VTSCargoSpecialAssistanceSchedule.nextRunCargoSpecialAssistanceHold(units * 5L + 11L);
        score += nextRunCargoSpecialAssistanceHoldRes;
        String slotForCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.slotForCargoSpecialAssistance(units * 1L + 2L, units * 2L + 33L);
        notes = notes + ("," + slotForCargoSpecialAssistanceRes);
        long screenCargoSpecialAssistanceMileageMaskRes = VTSCargoSpecialAssistanceValidator.screenCargoSpecialAssistanceMileageMask(2661L, 2207L);
        score += screenCargoSpecialAssistanceMileageMaskRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoSpecialAssistanceTaxiRes = VTSCargoSpecialAssistanceMapper.summaryCargoSpecialAssistanceTaxi(units * 3L + 9L, "");
        notes = notes + ("/" + summaryCargoSpecialAssistanceTaxiRes);
        boolean isDueCargoSpecialAssistanceConnectTailRes = VTSCargoSpecialAssistanceSchedule.isDueCargoSpecialAssistanceConnectTail(units * 7L + 21L, units * 5L + 7L, units * 7L + 19L);
        if (isDueCargoSpecialAssistanceConnectTailRes) score += 4L;
        String classifyCargoSpecialAssistanceWeatherScoreRes = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceWeatherScore(units * 7L + 32L, units * 4L + 30L, units * 3L + 10L);
        notes = notes + (";" + classifyCargoSpecialAssistanceWeatherScoreRes);
        String settledStateCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.settledStateCargoSpecialAssistance(new ArrayList<>(List.of(units * 6L + 15L, units * 5L + 20L, units * 1L + 2L, units * 6L + 15L, units * 4L + 19L)));
        notes = notes + (";" + settledStateCargoSpecialAssistanceRes);
        long envelopeSumCargoSpecialAssistancePaxRes = VTSCargoSpecialAssistanceAdapter.envelopeSumCargoSpecialAssistancePax(new ArrayList<>(List.of(units * 8L + 15L, units * 9L + 11L, units * 6L + 23L, units * 6L + 9L)));
        score += envelopeSumCargoSpecialAssistancePaxRes;
        String inspectCargoSpecialAssistanceTaxiNotesRes = VTSCargoSpecialAssistanceValidator.inspectCargoSpecialAssistanceTaxiNotes(units * 1L + 14L, units * 4L + 31L);
        notes = notes + ("|" + inspectCargoSpecialAssistanceTaxiNotesRes);
        String gradeCargoSpecialAssistanceHoldScoreRes = VTSCargoSpecialAssistancePolicy.gradeCargoSpecialAssistanceHoldScore(2878L, 1716L, 1574L);
        notes = notes + ("," + gradeCargoSpecialAssistanceHoldScoreRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCargoSpecialAssistanceBlockRes = VTSCargoSpecialAssistanceCalc.bagExcessFeeCargoSpecialAssistanceBlock((double) units * 2.8 + 14.8, (double) units * 1.11 + 10.7, (double) units * 0.59 + 6.9, (double) units * 2.08 + 10.0);
        score += (long) bagExcessFeeCargoSpecialAssistanceBlockRes;
        List<Long> chunkByLoadCargoSpecialAssistanceWeatherRes = VTSCargoSpecialAssistanceJob.chunkByLoadCargoSpecialAssistanceWeather(new ArrayList<>(List.of(units * 3L + 19L, units * 7L + 29L, units * 5L + 1L, units * 7L + 14L, units * 9L + 9L)), units * 8L + 28L);
        score += chunkByLoadCargoSpecialAssistanceWeatherRes.size();
        long reconcileCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.reconcileCargoSpecialAssistance(new ArrayList<>(List.of(units * 2L + 14L, units * 3L + 7L, units * 4L + 29L, units * 5L + 37L, units * 8L + 28L)), new ArrayList<>(List.of(units * 8L + 39L, units * 6L + 22L, units * 5L + 27L)), units * 7L + 4L);
        score += reconcileCargoSpecialAssistanceRes;
        double reserveFuelKgCargoSpecialAssistanceHoldRes = VTSCargoSpecialAssistanceCalc.reserveFuelKgCargoSpecialAssistanceHold((double) units * 3.86 + 25.6, (double) units * 0.63 + 25.5, (double) units * 3.21 + 1.5);
        score += (long) reserveFuelKgCargoSpecialAssistanceHoldRes;
        long prorateCargoSpecialAssistanceDaysRes = VTSCargoSpecialAssistance.prorateCargoSpecialAssistanceDays(units * 3L + 16L, units * 1L + 37L, units * 1L + 30L);
        score += prorateCargoSpecialAssistanceDaysRes;
        boolean screenCargoSpecialAssistanceMealOkRes = VTSCargoSpecialAssistanceValidator.screenCargoSpecialAssistanceMealOk(units * 3L + 5L, units * 9L + 2L);
        if (screenCargoSpecialAssistanceMealOkRes) score += 5L;
        String digestCargoSpecialAssistanceLoadRes = VTSCargoSpecialAssistanceMapper.digestCargoSpecialAssistanceLoad(units * 6L + 29L, (units % 2L) == 0L);
        notes = notes + ("|" + digestCargoSpecialAssistanceLoadRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoSpecialAssistance review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForCargoSpecialAssistanceRes = VTSCargoSpecialAssistance.windowForCargoSpecialAssistance(units * 8L + 35L, units * 8L + 26L);
        notes = notes + ("/" + windowForCargoSpecialAssistanceRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoSpecialAssistance(String caseId, long units) {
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
