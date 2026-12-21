package com.vantersea.loungecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoLoungeVisit: runs every rule and layer of the entity in steps. */
public final class VTSCargoLoungeVisitReview {
    private VTSCargoLoungeVisitReview() {}

    // CargoLoungeVisit review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String slotForCargoLoungeVisitRes = VTSCargoLoungeVisit.slotForCargoLoungeVisit(1416L, 5L);
        notes = notes + ("|" + slotForCargoLoungeVisitRes);
        long envelopeSumCargoLoungeVisitTailRes = VTSCargoLoungeVisitAdapter.envelopeSumCargoLoungeVisitTail(new ArrayList<>(List.of(units * 6L + 20L, units * 6L + 28L, units * 3L + 25L, units * 6L + 25L)));
        score += envelopeSumCargoLoungeVisitTailRes;
        long missedRunsCargoLoungeVisitStandRes = VTSCargoLoungeVisitSchedule.missedRunsCargoLoungeVisitStand(units * 3L + 2L, units * 1L + 13L);
        score += missedRunsCargoLoungeVisitStandRes;
        String severityCargoLoungeVisitTaxiRes = VTSCargoLoungeVisitAuditHook.severityCargoLoungeVisitTaxi(caseId + "-d", units * 6L + 39L, units * 3L + 39L);
        notes = notes + ("|" + severityCargoLoungeVisitTaxiRes);
        double ancillaryShareCargoLoungeVisitSlottingRes = VTSCargoLoungeVisitCalc.ancillaryShareCargoLoungeVisitSlotting((double) units * 2.67 + 19.6, (double) units * 2.59 + 19.3);
        score += (long) ancillaryShareCargoLoungeVisitSlottingRes;
        long spreadOfCargoLoungeVisitMileageRes = VTSCargoLoungeVisitJob.spreadOfCargoLoungeVisitMileage(new ArrayList<>(List.of(units * 5L + 35L, units * 7L + 17L, units * 9L + 33L)));
        score += spreadOfCargoLoungeVisitMileageRes;
        String checkpointCargoLoungeVisitRadarRes = VTSCargoLoungeVisitAuditHook.checkpointCargoLoungeVisitRadar("batch", 2283L);
        notes = notes + ("/" + checkpointCargoLoungeVisitRadarRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoLoungeVisitCouponRes = VTSCargoLoungeVisitAdapter.decodeCargoLoungeVisitCoupon("BOARDING");
        score += decodeCargoLoungeVisitCouponRes;
        double yieldPerMileCargoLoungeVisitBoardingRes = VTSCargoLoungeVisitCalc.yieldPerMileCargoLoungeVisitBoarding((double) units * 2.77 + 29.2, (double) units * 2.28 + 15.2);
        score += (long) yieldPerMileCargoLoungeVisitBoardingRes;
        long weighCargoLoungeVisitPriorityRes = VTSCargoLoungeVisit.weighCargoLoungeVisitPriority(1983L, 159L, 2964L, false);
        score += weighCargoLoungeVisitPriorityRes;
        long freeUnitCargoLoungeVisitRes = VTSCargoLoungeVisit.freeUnitCargoLoungeVisit(units * 8L + 16L, units * 2L + 28L);
        score += freeUnitCargoLoungeVisitRes;
        String receiveCargoLoungeVisitFuelRes = VTSCargoLoungeVisitHandler.receiveCargoLoungeVisitFuel("admit", 2346L);
        notes = notes + ("|" + receiveCargoLoungeVisitFuelRes);
        String checkpointCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitAuditHook.checkpointCargoLoungeVisitDispatch("desk", 2961L);
        notes = notes + ("," + checkpointCargoLoungeVisitDispatchRes);
        String rateCargoLoungeVisitUpliftMemberRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitUpliftMember(2542L, 2299L, false);
        notes = notes + ("|" + rateCargoLoungeVisitUpliftMemberRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCargoLoungeVisitMeanRes = VTSCargoLoungeVisit.windowCargoLoungeVisitMean(new ArrayList<>(List.of(units * 5L + 35L, units * 5L + 16L, units * 6L + 39L)), units * 9L + 8L);
        score += windowCargoLoungeVisitMeanRes;
        long reconcileCargoLoungeVisitRes = VTSCargoLoungeVisit.reconcileCargoLoungeVisit(new ArrayList<>(List.of(units * 1L + 36L, units * 3L + 25L, units * 9L + 29L, units * 6L + 39L)), new ArrayList<>(List.of(units * 5L + 11L, units * 2L + 16L, units * 9L + 7L)), units * 1L + 37L);
        score += reconcileCargoLoungeVisitRes;
        String trailCargoLoungeVisitUpliftRes = VTSCargoLoungeVisitAuditHook.trailCargoLoungeVisitUplift("desk", "ops", 666L, 990L);
        notes = notes + ("/" + trailCargoLoungeVisitUpliftRes);
        String validateCargoLoungeVisitSlottingNotesRes = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitSlottingNotes(units * 9L + 26L, units * 6L + 30L);
        notes = notes + (";" + validateCargoLoungeVisitSlottingNotesRes);
        String gradeCargoLoungeVisitHangarScoreRes = VTSCargoLoungeVisitPolicy.gradeCargoLoungeVisitHangarScore(units * 7L + 32L, units * 6L + 14L, units * 3L + 11L);
        notes = notes + ("|" + gradeCargoLoungeVisitHangarScoreRes);
        long sampledSumCargoLoungeVisitFuelRes = VTSCargoLoungeVisitJob.sampledSumCargoLoungeVisitFuel(new ArrayList<>(List.of(units * 4L + 19L, units * 2L + 36L, units * 1L + 26L, units * 8L + 28L)));
        score += sampledSumCargoLoungeVisitFuelRes;
        double takeoffMassKgCargoLoungeVisitWeatherRes = VTSCargoLoungeVisitCalc.takeoffMassKgCargoLoungeVisitWeather((double) units * 2.61 + 5.6, (double) units * 0.79 + 24.1, (double) units * 1.07 + 22.5, (double) units * 0.63 + 8.2);
        score += (long) takeoffMassKgCargoLoungeVisitWeatherRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoLoungeVisitSlottingMemberRes = VTSCargoLoungeVisitPolicy.classifyCargoLoungeVisitSlottingMember(40L, 2962L, true);
        notes = notes + ("/" + classifyCargoLoungeVisitSlottingMemberRes);
        long decodeCargoLoungeVisitCargoRes = VTSCargoLoungeVisitAdapter.decodeCargoLoungeVisitCargo("UPGRADE");
        score += decodeCargoLoungeVisitCargoRes;
        List<Long> chunkByLoadCargoLoungeVisitRampRes = VTSCargoLoungeVisitJob.chunkByLoadCargoLoungeVisitRamp(new ArrayList<>(List.of(87L, 90L, 23L, 75L, 87L)), 110L);
        score += chunkByLoadCargoLoungeVisitRampRes.size();
        String routeCargoLoungeVisitCabinTreeRes = VTSCargoLoungeVisitPolicy.routeCargoLoungeVisitCabinTree(units * 7L + 14L, units * 9L + 32L, units * 6L + 37L);
        notes = notes + ("/" + routeCargoLoungeVisitCabinTreeRes);
        long nextOpenDayCargoLoungeVisitUpgradeRes = VTSCargoLoungeVisitSchedule.nextOpenDayCargoLoungeVisitUpgrade(2247L, new ArrayList<>(List.of(84L, 44L, 16L, 8L, 63L)));
        score += nextOpenDayCargoLoungeVisitUpgradeRes;
        long escalateCargoLoungeVisitRes = VTSCargoLoungeVisit.escalateCargoLoungeVisit(2830L, 835L);
        score += escalateCargoLoungeVisitRes;
        List<Long> allocateCargoLoungeVisitRes = VTSCargoLoungeVisit.allocateCargoLoungeVisit(2173L, new ArrayList<>(List.of(71L, 86L, 80L, 46L)));
        score += allocateCargoLoungeVisitRes.size();
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoLoungeVisitRes = VTSCargoLoungeVisit.stampCargoLoungeVisit("desk", "agent", 1115L, 308L);
        notes = notes + ("/" + stampCargoLoungeVisitRes);
        long nearestCargoLoungeVisitPointRes = VTSCargoLoungeVisit.nearestCargoLoungeVisitPoint(224L, new ArrayList<>(List.of(65L, 21L, 46L)));
        score += nearestCargoLoungeVisitPointRes;
        String snapshotCargoLoungeVisitWeatherRes = VTSCargoLoungeVisitMapper.snapshotCargoLoungeVisitWeather((units % 2L) == 0L, units * 1L + 27L);
        notes = notes + (";" + snapshotCargoLoungeVisitWeatherRes);
        String absorbCargoLoungeVisitRampRes = VTSCargoLoungeVisitHandler.absorbCargoLoungeVisitRamp("depart", units * 6L + 7L);
        notes = notes + ("/" + absorbCargoLoungeVisitRampRes);
        String encodeCargoLoungeVisitBagRes = VTSCargoLoungeVisitAdapter.encodeCargoLoungeVisitBag(units * 1L + 5L);
        notes = notes + (";" + encodeCargoLoungeVisitBagRes);
        long nextOpenDayCargoLoungeVisitWeatherRes = VTSCargoLoungeVisitSchedule.nextOpenDayCargoLoungeVisitWeather(units * 6L + 9L, new ArrayList<>(List.of(units * 6L + 13L, units * 1L + 29L, units * 9L + 22L, units * 3L + 19L, units * 9L + 25L)));
        score += nextOpenDayCargoLoungeVisitWeatherRes;
        String classifyCargoLoungeVisitLoungeMemberRes = VTSCargoLoungeVisitPolicy.classifyCargoLoungeVisitLoungeMember(units * 7L + 24L, units * 1L + 31L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCargoLoungeVisitLoungeMemberRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoLoungeVisitTaxiHangarRes = VTSCargoLoungeVisitJob.longestStreakCargoLoungeVisitTaxiHangar(new ArrayList<>(List.of(units * 4L + 7L, units * 6L + 23L, units * 6L + 33L, units * 4L + 2L)), units * 5L + 31L);
        score += longestStreakCargoLoungeVisitTaxiHangarRes;
        String summaryCargoLoungeVisitTaxiRes = VTSCargoLoungeVisitMapper.summaryCargoLoungeVisitTaxi(units * 7L + 8L, units * 8L + 21L, (units % 2L) == 0L);
        notes = notes + ("|" + summaryCargoLoungeVisitTaxiRes);
        String validateCargoLoungeVisitTurnNotesRes = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitTurnNotes(1040L, 748L);
        notes = notes + (";" + validateCargoLoungeVisitTurnNotesRes);
        long carryOverCargoLoungeVisitRes = VTSCargoLoungeVisit.carryOverCargoLoungeVisit(1128L, 2733L, 2270L);
        score += carryOverCargoLoungeVisitRes;
        double deiceFluidLitresCargoLoungeVisitPushbackRes = VTSCargoLoungeVisitCalc.deiceFluidLitresCargoLoungeVisitPushback((double) units * 2.24 + 20.8, (double) units * 1.85 + 3.1, (double) units * 1.14 + 28.9);
        score += (long) deiceFluidLitresCargoLoungeVisitPushbackRes;
        String respondCargoLoungeVisitSlottingRes = VTSCargoLoungeVisitHandler.respondCargoLoungeVisitSlotting("upgrade", units * 4L + 22L);
        notes = notes + (";" + respondCargoLoungeVisitSlottingRes);
        String handleCargoLoungeVisitFuelBlockRes = VTSCargoLoungeVisitHandler.handleCargoLoungeVisitFuelBlock("slot", units * 7L + 22L);
        notes = notes + ("|" + handleCargoLoungeVisitFuelBlockRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoLoungeVisitRes = VTSCargoLoungeVisit.trailCargoLoungeVisit(caseId + "-a", caseId + "-d", units * 2L + 31L, units * 1L + 11L);
        notes = notes + ("|" + trailCargoLoungeVisitRes);
        String encodeCargoLoungeVisitRampRes = VTSCargoLoungeVisitAdapter.encodeCargoLoungeVisitRamp(1120L);
        notes = notes + (";" + encodeCargoLoungeVisitRampRes);
        long netDifferenceCargoLoungeVisitRes = VTSCargoLoungeVisit.netDifferenceCargoLoungeVisit(new ArrayList<>(List.of(51L, 10L, 64L, 59L, 64L)), new ArrayList<>(List.of(51L, 65L, 41L)), 670L);
        score += netDifferenceCargoLoungeVisitRes;
        long decodeCargoLoungeVisitRadarRes = VTSCargoLoungeVisitAdapter.decodeCargoLoungeVisitRadar("SLOTTING");
        score += decodeCargoLoungeVisitRadarRes;
        long bestOfferCargoLoungeVisitRes = VTSCargoLoungeVisit.bestOfferCargoLoungeVisit(units * 4L + 26L, units * 5L + 22L, (units % 2L) == 0L);
        score += bestOfferCargoLoungeVisitRes;
        long checkCargoLoungeVisitGalleyMaskRes = VTSCargoLoungeVisitValidator.checkCargoLoungeVisitGalleyMask(637L, 837L);
        score += checkCargoLoungeVisitGalleyMaskRes;
        long sampledSumCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitJob.sampledSumCargoLoungeVisitDispatch(new ArrayList<>(List.of(units * 9L + 40L, units * 3L + 18L, units * 5L + 26L, units * 1L + 1L)));
        score += sampledSumCargoLoungeVisitDispatchRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoLoungeVisitLoungeRes = VTSCargoLoungeVisitJob.sampledSumCargoLoungeVisitLounge(new ArrayList<>(List.of(units * 5L + 28L, units * 8L + 36L, units * 7L + 23L, units * 9L + 10L, units * 5L + 15L)));
        score += sampledSumCargoLoungeVisitLoungeRes;
        long envelopeSumCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitAdapter.envelopeSumCargoLoungeVisitDispatch(new ArrayList<>(List.of(units * 3L + 33L, units * 8L + 11L, units * 5L + 8L)));
        score += envelopeSumCargoLoungeVisitDispatchRes;
        long priceCargoLoungeVisitMealFactorRes = VTSCargoLoungeVisit.priceCargoLoungeVisitMealFactor(798L);
        score += priceCargoLoungeVisitMealFactorRes;
        long missedRunsCargoLoungeVisitTurnRes = VTSCargoLoungeVisitSchedule.missedRunsCargoLoungeVisitTurn(units * 3L + 33L, units * 2L + 30L);
        score += missedRunsCargoLoungeVisitTurnRes;
        boolean reactCargoLoungeVisitBlockAcceptsRes = VTSCargoLoungeVisitHandler.reactCargoLoungeVisitBlockAccepts("depart", 2180L, 433L);
        if (reactCargoLoungeVisitBlockAcceptsRes) score += 9L;
        double reserveFuelKgCargoLoungeVisitBagRes = VTSCargoLoungeVisitCalc.reserveFuelKgCargoLoungeVisitBag((double) units * 2.76 + 16.2, (double) units * 2.01 + 23.7, (double) units * 3.16 + 5.0);
        score += (long) reserveFuelKgCargoLoungeVisitBagRes;
        long delayCargoLoungeVisitRetryRes = VTSCargoLoungeVisit.delayCargoLoungeVisitRetry(2854L, 612L, 235L);
        score += delayCargoLoungeVisitRetryRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoLoungeVisitDeiceRes = VTSCargoLoungeVisitAdapter.negotiateCargoLoungeVisitDeice(1701L, "FARE");
        notes = notes + ("," + negotiateCargoLoungeVisitDeiceRes);
        double loadFactorPctCargoLoungeVisitRadarRes = VTSCargoLoungeVisitCalc.loadFactorPctCargoLoungeVisitRadar((double) units * 0.78 + 26.0, (double) units * 0.63 + 8.4);
        score += (long) loadFactorPctCargoLoungeVisitRadarRes;
        long runningBalanceCargoLoungeVisitBlockRes = VTSCargoLoungeVisitJob.runningBalanceCargoLoungeVisitBlock(new ArrayList<>(List.of(11L, 24L, 38L, 66L, 11L)), 2511L);
        score += runningBalanceCargoLoungeVisitBlockRes;
        List<Long> chunkByLoadCargoLoungeVisitTaxiRes = VTSCargoLoungeVisitJob.chunkByLoadCargoLoungeVisitTaxi(new ArrayList<>(List.of(67L, 4L, 5L)), 1945L);
        score += chunkByLoadCargoLoungeVisitTaxiRes.size();
        String checkCargoLoungeVisitPalletNotesRes = VTSCargoLoungeVisitValidator.checkCargoLoungeVisitPalletNotes(1579L, 1557L);
        notes = notes + ("/" + checkCargoLoungeVisitPalletNotesRes);
        boolean canProcessCargoLoungeVisitRes = VTSCargoLoungeVisit.canProcessCargoLoungeVisit(576L, 501L, 985L);
        if (canProcessCargoLoungeVisitRes) score += 4L;
        long locateCargoLoungeVisitTwinRes = VTSCargoLoungeVisit.locateCargoLoungeVisitTwin(new ArrayList<>(List.of(73L, 79L, 39L)), 238L, 1470L);
        score += locateCargoLoungeVisitTwinRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCargoLoungeVisitLoadRes = VTSCargoLoungeVisitAuditHook.severityCargoLoungeVisitLoad(caseId + "-a", units * 3L + 18L, units * 7L + 4L);
        notes = notes + ("|" + severityCargoLoungeVisitLoadRes);
        String settledStateCargoLoungeVisitRes = VTSCargoLoungeVisit.settledStateCargoLoungeVisit(new ArrayList<>(List.of(units * 5L + 39L, units * 8L + 16L, units * 3L + 34L, units * 8L + 5L)));
        notes = notes + ("/" + settledStateCargoLoungeVisitRes);
        String rateCargoLoungeVisitCargoTreeRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitCargoTree(1581L, 1688L, 1996L);
        notes = notes + ("|" + rateCargoLoungeVisitCargoTreeRes);
        String exportCargoLoungeVisitUpgradeRes = VTSCargoLoungeVisitMapper.exportCargoLoungeVisitUpgrade((units % 2L) == 1L, units * 7L + 25L);
        notes = notes + ("/" + exportCargoLoungeVisitUpgradeRes);
        String gradeCargoLoungeVisitLoungeScoreRes = VTSCargoLoungeVisitPolicy.gradeCargoLoungeVisitLoungeScore(units * 3L + 3L, units * 3L + 30L, units * 9L + 38L);
        notes = notes + (";" + gradeCargoLoungeVisitLoungeScoreRes);
        long headroomCargoLoungeVisitRes = VTSCargoLoungeVisit.headroomCargoLoungeVisit(units * 7L + 1L, units * 1L + 34L);
        score += headroomCargoLoungeVisitRes;
        long runningBalanceCargoLoungeVisitWeatherRes = VTSCargoLoungeVisitJob.runningBalanceCargoLoungeVisitWeather(new ArrayList<>(List.of(57L, 48L, 64L, 14L, 69L)), 1544L);
        score += runningBalanceCargoLoungeVisitWeatherRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long luhnCargoLoungeVisitReferenceRes = VTSCargoLoungeVisit.luhnCargoLoungeVisitReference(2789L);
        score += luhnCargoLoungeVisitReferenceRes;
        boolean vetCargoLoungeVisitTailOkRes = VTSCargoLoungeVisitValidator.vetCargoLoungeVisitTailOk(units * 2L + 15L, units * 2L + 35L);
        if (vetCargoLoungeVisitTailOkRes) score += 7L;
        String vetCargoLoungeVisitGateNotesRes = VTSCargoLoungeVisitValidator.vetCargoLoungeVisitGateNotes(2203L, 195L);
        notes = notes + ("," + vetCargoLoungeVisitGateNotesRes);
        List<Long> chunkByLoadCargoLoungeVisitGalleyRes = VTSCargoLoungeVisitJob.chunkByLoadCargoLoungeVisitGalley(new ArrayList<>(List.of(27L, 75L, 32L, 13L)), 1916L);
        score += chunkByLoadCargoLoungeVisitGalleyRes.size();
        String trailCargoLoungeVisitSlotRes = VTSCargoLoungeVisitAuditHook.trailCargoLoungeVisitSlot("batch", "agent", 2223L, 692L);
        notes = notes + ("|" + trailCargoLoungeVisitSlotRes);
        long collapseRepeatsCargoLoungeVisitSlottingRes = VTSCargoLoungeVisitJob.collapseRepeatsCargoLoungeVisitSlotting(new ArrayList<>(List.of(units * 3L + 14L, units * 7L + 19L, units * 3L + 3L)));
        score += collapseRepeatsCargoLoungeVisitSlottingRes;
        String windowNowCargoLoungeVisitBagRes = VTSCargoLoungeVisitSchedule.windowNowCargoLoungeVisitBag(1600L, 680L);
        notes = notes + ("|" + windowNowCargoLoungeVisitBagRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoLoungeVisitCouponRes = VTSCargoLoungeVisitMapper.exportCargoLoungeVisitCoupon(units * 5L + 18L, units * 6L + 28L, (units % 2L) == 0L);
        notes = notes + (";" + exportCargoLoungeVisitCouponRes);
        long checkDigitCargoLoungeVisitRes = VTSCargoLoungeVisit.checkDigitCargoLoungeVisit(1021L);
        score += checkDigitCargoLoungeVisitRes;
        String calendarCargoLoungeVisitRes = VTSCargoLoungeVisit.calendarCargoLoungeVisit(units * 9L + 8L, units * 9L + 25L);
        notes = notes + ("/" + calendarCargoLoungeVisitRes);
        long collapseRepeatsCargoLoungeVisitBoardingRes = VTSCargoLoungeVisitJob.collapseRepeatsCargoLoungeVisitBoarding(new ArrayList<>(List.of(68L, 26L, 61L)));
        score += collapseRepeatsCargoLoungeVisitBoardingRes;
        List<Long> rationCargoLoungeVisitRes = VTSCargoLoungeVisit.rationCargoLoungeVisit(new ArrayList<>(List.of(47L, 83L, 76L, 3L)), 300L);
        score += rationCargoLoungeVisitRes.size();
        double takeoffMassKgCargoLoungeVisitGateRes = VTSCargoLoungeVisitCalc.takeoffMassKgCargoLoungeVisitGate((double) units * 2.94 + 10.0, (double) units * 1.97 + 10.3, (double) units * 0.84 + 8.7, (double) units * 3.83 + 23.5);
        score += (long) takeoffMassKgCargoLoungeVisitGateRes;
        String validateCargoLoungeVisitCrewVerdictRes = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitCrewVerdict(units * 4L + 24L, units * 1L + 20L);
        notes = notes + ("|" + validateCargoLoungeVisitCrewVerdictRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoLoungeVisitPalletRes = VTSCargoLoungeVisitMapper.snapshotCargoLoungeVisitPallet(units * 4L + 21L, units * 4L + 36L, (units % 2L) == 1L);
        notes = notes + ("|" + snapshotCargoLoungeVisitPalletRes);
        long reactCargoLoungeVisitCrewAmountRes = VTSCargoLoungeVisitHandler.reactCargoLoungeVisitCrewAmount("depart", units * 3L + 20L, units * 8L + 17L);
        score += reactCargoLoungeVisitCrewAmountRes;
        long inspectCargoLoungeVisitUpliftMaskRes = VTSCargoLoungeVisitValidator.inspectCargoLoungeVisitUpliftMask(2226L, 426L);
        score += inspectCargoLoungeVisitUpliftMaskRes;
        String validateCargoLoungeVisitStandVerdictRes = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitStandVerdict(units * 1L + 7L, units * 4L + 24L);
        notes = notes + (";" + validateCargoLoungeVisitStandVerdictRes);
        long envelopeSumCargoLoungeVisitManifestRes = VTSCargoLoungeVisitAdapter.envelopeSumCargoLoungeVisitManifest(new ArrayList<>(List.of(units * 3L + 35L, units * 1L + 28L, units * 4L + 12L, units * 2L + 12L, units * 6L + 11L)));
        score += envelopeSumCargoLoungeVisitManifestRes;
        long decodeCargoLoungeVisitSectorRes = VTSCargoLoungeVisitAdapter.decodeCargoLoungeVisitSector("INSIDE");
        score += decodeCargoLoungeVisitSectorRes;
        long averageCargoLoungeVisitWeightedRes = VTSCargoLoungeVisit.averageCargoLoungeVisitWeighted(new ArrayList<>(List.of(42L, 31L, 57L, 71L)), new ArrayList<>(List.of(69L, 90L, 83L, 10L)));
        score += averageCargoLoungeVisitWeightedRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoLoungeVisitBoardingTreeRes = VTSCargoLoungeVisitPolicy.gradeCargoLoungeVisitBoardingTree(units * 3L + 21L, units * 4L + 33L, units * 6L + 24L);
        notes = notes + (";" + gradeCargoLoungeVisitBoardingTreeRes);
        boolean isEligibleCargoLoungeVisitRes = VTSCargoLoungeVisit.isEligibleCargoLoungeVisit(units * 6L + 15L, units * 5L + 25L, units * 8L + 1L);
        if (isEligibleCargoLoungeVisitRes) score += 3L;
        long longestStreakCargoLoungeVisitTaxiRes = VTSCargoLoungeVisitJob.longestStreakCargoLoungeVisitTaxi(new ArrayList<>(List.of(10L, 52L, 38L)), 576L);
        score += longestStreakCargoLoungeVisitTaxiRes;
        boolean vetCargoLoungeVisitBeltRes = VTSCargoLoungeVisitValidator.vetCargoLoungeVisitBelt(250L, 1031L);
        if (vetCargoLoungeVisitBeltRes) score += 5L;
        List<Long> tallyBandsCargoLoungeVisitConnectRes = VTSCargoLoungeVisitJob.tallyBandsCargoLoungeVisitConnect(new ArrayList<>(List.of(units * 6L + 8L, units * 9L + 19L, units * 1L + 3L, units * 7L + 39L)));
        score += tallyBandsCargoLoungeVisitConnectRes.size();
        String decideCargoLoungeVisitKioskScoreRes = VTSCargoLoungeVisitPolicy.decideCargoLoungeVisitKioskScore(1885L, 831L, 1105L);
        notes = notes + ("/" + decideCargoLoungeVisitKioskScoreRes);
        String checkpointCargoLoungeVisitKioskRes = VTSCargoLoungeVisitAuditHook.checkpointCargoLoungeVisitKiosk("batch", 2634L);
        notes = notes + ("," + checkpointCargoLoungeVisitKioskRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoLoungeVisitLoungeLadderRes = VTSCargoLoungeVisitPolicy.classifyCargoLoungeVisitLoungeLadder(units * 5L + 3L, units * 7L + 36L);
        notes = notes + ("," + classifyCargoLoungeVisitLoungeLadderRes);
        String digestCargoLoungeVisitFareRes = VTSCargoLoungeVisitMapper.digestCargoLoungeVisitFare((units % 2L) == 0L, units * 6L + 31L);
        notes = notes + (";" + digestCargoLoungeVisitFareRes);
        long vetCargoLoungeVisitSectorErrorsRes = VTSCargoLoungeVisitValidator.vetCargoLoungeVisitSectorErrors(2812L, 642L);
        score += vetCargoLoungeVisitSectorErrorsRes;
        String encodeCargoLoungeVisitLoadRes = VTSCargoLoungeVisitAdapter.encodeCargoLoungeVisitLoad(units * 2L + 16L);
        notes = notes + ("/" + encodeCargoLoungeVisitLoadRes);
        long vetCargoLoungeVisitCouponMaskRes = VTSCargoLoungeVisitValidator.vetCargoLoungeVisitCouponMask(1727L, 2324L);
        score += vetCargoLoungeVisitCouponMaskRes;
        String snapshotCargoLoungeVisitGalleyRes = VTSCargoLoungeVisitMapper.snapshotCargoLoungeVisitGalley((units % 2L) == 0L, units * 3L + 1L, units * 6L + 27L);
        notes = notes + ("," + snapshotCargoLoungeVisitGalleyRes);
        String rateCargoLoungeVisitRampLadderRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitRampLadder(2511L, 15L);
        notes = notes + (";" + rateCargoLoungeVisitRampLadderRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoLoungeVisitFuelRes = VTSCargoLoungeVisitHandler.handleCargoLoungeVisitFuel("unknown", units * 8L + 29L);
        notes = notes + ("|" + handleCargoLoungeVisitFuelRes);
        long steadyBandCargoLoungeVisitRes = VTSCargoLoungeVisit.steadyBandCargoLoungeVisit(2406L, 389L);
        score += steadyBandCargoLoungeVisitRes;
        String viewCargoLoungeVisitFuelRes = VTSCargoLoungeVisitMapper.viewCargoLoungeVisitFuel((units % 2L) == 0L, units * 3L + 28L, units * 1L + 27L);
        notes = notes + ("/" + viewCargoLoungeVisitFuelRes);
        long prorateCargoLoungeVisitDaysRes = VTSCargoLoungeVisit.prorateCargoLoungeVisitDays(1957L, 2213L, 816L);
        score += prorateCargoLoungeVisitDaysRes;
        long dominantCargoLoungeVisitLineRes = VTSCargoLoungeVisit.dominantCargoLoungeVisitLine(new ArrayList<>(List.of(units * 8L + 34L, units * 7L + 39L, units * 3L + 16L)), new ArrayList<>(List.of(units * 5L + 13L, units * 1L + 33L, units * 9L + 1L)));
        score += dominantCargoLoungeVisitLineRes;
        String validateCargoLoungeVisitGateVerdictRes = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitGateVerdict(units * 4L + 19L, units * 5L + 15L);
        notes = notes + ("," + validateCargoLoungeVisitGateVerdictRes);
        double tripFuelKgCargoLoungeVisitLoadRes = VTSCargoLoungeVisitCalc.tripFuelKgCargoLoungeVisitLoad((double) units * 1.04 + 10.2, (double) units * 1.58 + 1.6, (double) units * 1.69 + 3.0, (double) units * 2.48 + 19.6);
        score += (long) tripFuelKgCargoLoungeVisitLoadRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoLoungeVisitFuelRes = VTSCargoLoungeVisitJob.collapseRepeatsCargoLoungeVisitFuel(new ArrayList<>(List.of(units * 1L + 34L, units * 1L + 12L, units * 6L + 26L, units * 8L + 30L, units * 6L + 22L)));
        score += collapseRepeatsCargoLoungeVisitFuelRes;
        long sampledSumCargoLoungeVisitUpliftRes = VTSCargoLoungeVisitJob.sampledSumCargoLoungeVisitUplift(new ArrayList<>(List.of(units * 3L + 2L, units * 4L + 37L, units * 2L + 5L)));
        score += sampledSumCargoLoungeVisitUpliftRes;
        long modularCargoLoungeVisitKeyRes = VTSCargoLoungeVisit.modularCargoLoungeVisitKey(2888L);
        score += modularCargoLoungeVisitKeyRes;
        String auditCargoLoungeVisitTurnRes = VTSCargoLoungeVisitAuditHook.auditCargoLoungeVisitTurn(caseId + "-c", caseId + "-a", units * 2L + 17L, units * 1L + 20L);
        notes = notes + (";" + auditCargoLoungeVisitTurnRes);
        boolean withinLimitCargoLoungeVisitRes = VTSCargoLoungeVisit.withinLimitCargoLoungeVisit((double) units * 0.61 + 19.3, (double) units * 0.57 + 12.3, (double) units * 1.46 + 18.4);
        if (withinLimitCargoLoungeVisitRes) score += 3L;
        String snapshotCargoLoungeVisitUpgradeRes = VTSCargoLoungeVisitMapper.snapshotCargoLoungeVisitUpgrade(units * 5L + 29L, (units % 2L) == 0L, units * 5L + 22L);
        notes = notes + ("," + snapshotCargoLoungeVisitUpgradeRes);
        long nextOpenDayCargoLoungeVisitTurnRes = VTSCargoLoungeVisitSchedule.nextOpenDayCargoLoungeVisitTurn(units * 4L + 26L, new ArrayList<>(List.of(units * 8L + 2L, units * 9L + 11L, units * 6L + 2L)));
        score += nextOpenDayCargoLoungeVisitTurnRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitCalc.deiceFluidLitresCargoLoungeVisitDispatch((double) units * 3.4 + 23.3, (double) units * 1.11 + 5.7, (double) units * 1.18 + 5.8);
        score += (long) deiceFluidLitresCargoLoungeVisitDispatchRes;
        String negotiateCargoLoungeVisitStandRes = VTSCargoLoungeVisitAdapter.negotiateCargoLoungeVisitStand(285L, "PALLET");
        notes = notes + (";" + negotiateCargoLoungeVisitStandRes);
        long handleCargoLoungeVisitCouponAmountRes = VTSCargoLoungeVisitHandler.handleCargoLoungeVisitCouponAmount("pallet", units * 4L + 8L, units * 1L + 10L);
        score += handleCargoLoungeVisitCouponAmountRes;
        String windowNowCargoLoungeVisitPushbackRes = VTSCargoLoungeVisitSchedule.windowNowCargoLoungeVisitPushback(units * 4L + 12L, units * 7L + 28L);
        notes = notes + ("|" + windowNowCargoLoungeVisitPushbackRes);
        String snapshotCargoLoungeVisitTurnRes = VTSCargoLoungeVisitMapper.snapshotCargoLoungeVisitTurn(units * 6L + 4L, (units % 2L) == 0L, units * 2L + 3L);
        notes = notes + ("," + snapshotCargoLoungeVisitTurnRes);
        boolean isDueCargoLoungeVisitFuelRes = VTSCargoLoungeVisitSchedule.isDueCargoLoungeVisitFuel(units * 8L + 29L, units * 1L + 14L, units * 2L + 40L);
        if (isDueCargoLoungeVisitFuelRes) score += 2L;
        long screenCargoLoungeVisitCargoMaskRes = VTSCargoLoungeVisitValidator.screenCargoLoungeVisitCargoMask(units * 5L + 33L, units * 8L + 40L);
        score += screenCargoLoungeVisitCargoMaskRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoLoungeVisitRes = VTSCargoLoungeVisit.isDuplicateCargoLoungeVisit(new ArrayList<>(List.of(units * 2L + 28L, units * 9L + 11L, units * 4L + 32L)), units * 2L + 21L, units * 8L + 6L);
        if (isDuplicateCargoLoungeVisitRes) score += 6L;
        String classifyCargoLoungeVisitLoadRes = VTSCargoLoungeVisit.classifyCargoLoungeVisitLoad((double) units * 3.69 + 14.8, (double) units * 3.57 + 18.4, (double) units * 3.6 + 26.7);
        notes = notes + ("/" + classifyCargoLoungeVisitLoadRes);
        long batchCountCargoLoungeVisitCrewRes = VTSCargoLoungeVisitJob.batchCountCargoLoungeVisitCrew(new ArrayList<>(List.of(77L, 57L, 33L, 68L)), 2500L);
        score += batchCountCargoLoungeVisitCrewRes;
        long trimmedAverageCargoLoungeVisitRes = VTSCargoLoungeVisit.trimmedAverageCargoLoungeVisit(new ArrayList<>(List.of(43L, 56L, 57L, 10L)), new ArrayList<>(List.of(10L, 3L, 26L)));
        score += trimmedAverageCargoLoungeVisitRes;
        boolean inspectCargoLoungeVisitSectorOkRes = VTSCargoLoungeVisitValidator.inspectCargoLoungeVisitSectorOk(1719L, 1422L);
        if (inspectCargoLoungeVisitSectorOkRes) score += 3L;
        long receiveCargoLoungeVisitUpgradeWeightRes = VTSCargoLoungeVisitHandler.receiveCargoLoungeVisitUpgradeWeight("unknown", units * 8L + 11L, units * 6L + 9L);
        score += receiveCargoLoungeVisitUpgradeWeightRes;
        long envelopeSumCargoLoungeVisitTailBlockRes = VTSCargoLoungeVisitAdapter.envelopeSumCargoLoungeVisitTailBlock(new ArrayList<>(List.of(units * 3L + 35L, units * 6L + 39L, units * 3L + 33L)));
        score += envelopeSumCargoLoungeVisitTailBlockRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoLoungeVisitUpliftRes = VTSCargoLoungeVisitMapper.exportCargoLoungeVisitUplift(units * 9L + 6L, units * 6L + 2L, (units % 2L) == 0L);
        notes = notes + ("|" + exportCargoLoungeVisitUpliftRes);
        List<Long> tallyBandsCargoLoungeVisitUpliftRes = VTSCargoLoungeVisitJob.tallyBandsCargoLoungeVisitUplift(new ArrayList<>(List.of(units * 3L + 37L, units * 2L + 6L, units * 8L + 7L)));
        score += tallyBandsCargoLoungeVisitUpliftRes.size();
        String windowNowCargoLoungeVisitTailRes = VTSCargoLoungeVisitSchedule.windowNowCargoLoungeVisitTail(520L, 2702L);
        notes = notes + (";" + windowNowCargoLoungeVisitTailRes);
        String decideCargoLoungeVisitCabinScoreRes = VTSCargoLoungeVisitPolicy.decideCargoLoungeVisitCabinScore(1310L, 814L, 1129L);
        notes = notes + (";" + decideCargoLoungeVisitCabinScoreRes);
        String handleCargoLoungeVisitLoungeRes = VTSCargoLoungeVisitHandler.handleCargoLoungeVisitLounge("unknown", 380L);
        notes = notes + ("|" + handleCargoLoungeVisitLoungeRes);
        String decideCargoLoungeVisitRadarRes = VTSCargoLoungeVisitPolicy.decideCargoLoungeVisitRadar(712L, 470L, 297L);
        notes = notes + ("," + decideCargoLoungeVisitRadarRes);
        long weighCargoLoungeVisitAgingRes = VTSCargoLoungeVisit.weighCargoLoungeVisitAging(units * 2L + 15L, units * 1L + 10L);
        score += weighCargoLoungeVisitAgingRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCargoLoungeVisitRes = VTSCargoLoungeVisit.apportionCargoLoungeVisit(181L, 2019L, 2272L);
        score += apportionCargoLoungeVisitRes;
        double tripFuelKgCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitCalc.tripFuelKgCargoLoungeVisitDispatch((double) units * 3.88 + 12.7, (double) units * 3.84 + 24.9, (double) units * 1.52 + 8.8, (double) units * 3.51 + 19.1);
        score += (long) tripFuelKgCargoLoungeVisitDispatchRes;
        long nextRunCargoLoungeVisitBagRes = VTSCargoLoungeVisitSchedule.nextRunCargoLoungeVisitBag(units * 2L + 14L);
        score += nextRunCargoLoungeVisitBagRes;
        String digestCargoLoungeVisitRadarRes = VTSCargoLoungeVisitMapper.digestCargoLoungeVisitRadar((units % 2L) == 1L, units * 3L + 12L);
        notes = notes + (";" + digestCargoLoungeVisitRadarRes);
        double takeoffMassKgCargoLoungeVisitMileageRes = VTSCargoLoungeVisitCalc.takeoffMassKgCargoLoungeVisitMileage((double) units * 3.28 + 21.3, (double) units * 1.51 + 21.8, (double) units * 0.94 + 14.9, (double) units * 0.55 + 3.8);
        score += (long) takeoffMassKgCargoLoungeVisitMileageRes;
        long batchCountCargoLoungeVisitConnectRes = VTSCargoLoungeVisitJob.batchCountCargoLoungeVisitConnect(new ArrayList<>(List.of(22L, 18L, 43L, 52L)), 2262L);
        score += batchCountCargoLoungeVisitConnectRes;
        long collapseRepeatsCargoLoungeVisitKioskRes = VTSCargoLoungeVisitJob.collapseRepeatsCargoLoungeVisitKiosk(new ArrayList<>(List.of(units * 5L + 16L, units * 6L + 18L, units * 6L + 19L, units * 3L + 14L)));
        score += collapseRepeatsCargoLoungeVisitKioskRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCargoLoungeVisitWithinRes = VTSCargoLoungeVisit.grantCargoLoungeVisitWithin(1114L, 973L, 2159L);
        score += grantCargoLoungeVisitWithinRes;
        double deiceFluidLitresCargoLoungeVisitConnectRes = VTSCargoLoungeVisitCalc.deiceFluidLitresCargoLoungeVisitConnect((double) units * 2.77 + 9.1, (double) units * 3.21 + 26.7, (double) units * 1.27 + 28.8);
        score += (long) deiceFluidLitresCargoLoungeVisitConnectRes;
        String rateCargoLoungeVisitMileageLadderRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitMileageLadder(2300L, 2982L);
        notes = notes + ("/" + rateCargoLoungeVisitMileageLadderRes);
        String checkCargoLoungeVisitRadarNotesRes = VTSCargoLoungeVisitValidator.checkCargoLoungeVisitRadarNotes(2306L, 245L);
        notes = notes + ("/" + checkCargoLoungeVisitRadarNotesRes);
        long batchCountCargoLoungeVisitTurnRes = VTSCargoLoungeVisitJob.batchCountCargoLoungeVisitTurn(new ArrayList<>(List.of(80L, 22L, 12L)), 2999L);
        score += batchCountCargoLoungeVisitTurnRes;
        long batchCountCargoLoungeVisitConnectBagRes = VTSCargoLoungeVisitJob.batchCountCargoLoungeVisitConnectBag(new ArrayList<>(List.of(28L, 31L, 39L, 56L, 23L)), 65L);
        score += batchCountCargoLoungeVisitConnectBagRes;
        long cappedAverageCargoLoungeVisitRes = VTSCargoLoungeVisit.cappedAverageCargoLoungeVisit(new ArrayList<>(List.of(13L, 33L, 79L, 35L)), new ArrayList<>(List.of(44L, 54L, 59L)));
        score += cappedAverageCargoLoungeVisitRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCargoLoungeVisitRes = VTSCargoLoungeVisit.checkWindowCargoLoungeVisit(2652L, 304L, 724L);
        if (checkWindowCargoLoungeVisitRes) score += 2L;
        String windowNowCargoLoungeVisitGateRes = VTSCargoLoungeVisitSchedule.windowNowCargoLoungeVisitGate(2762L, 1660L);
        notes = notes + ("," + windowNowCargoLoungeVisitGateRes);
        String wrapCargoLoungeVisitTowRes = VTSCargoLoungeVisitAdapter.wrapCargoLoungeVisitTow("PALLET", units * 1L + 8L);
        notes = notes + ("|" + wrapCargoLoungeVisitTowRes);
        double crewDutyHoursCargoLoungeVisitDispatchRes = VTSCargoLoungeVisitCalc.crewDutyHoursCargoLoungeVisitDispatch((double) units * 1.38 + 14.3, (double) units * 0.61 + 3.2, (double) units * 3.14 + 13.7);
        score += (long) crewDutyHoursCargoLoungeVisitDispatchRes;
        String absorbCargoLoungeVisitBagStrictRes = VTSCargoLoungeVisitHandler.absorbCargoLoungeVisitBagStrict("admit", 891L, 14L);
        notes = notes + ("," + absorbCargoLoungeVisitBagStrictRes);
        double bagExcessFeeCargoLoungeVisitBoardingRes = VTSCargoLoungeVisitCalc.bagExcessFeeCargoLoungeVisitBoarding((double) units * 3.48 + 25.0, (double) units * 1.0 + 4.7, (double) units * 0.64 + 3.1, (double) units * 2.79 + 13.3);
        score += (long) bagExcessFeeCargoLoungeVisitBoardingRes;
        long scoreCargoLoungeVisitRes = VTSCargoLoungeVisit.scoreCargoLoungeVisit(2446L, 2839L, 1851L, false);
        score += scoreCargoLoungeVisitRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoLoungeVisitMealTreeRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitMealTree(units * 6L + 31L, units * 5L + 28L, units * 4L + 19L);
        notes = notes + (";" + rateCargoLoungeVisitMealTreeRes);
        long receiveCargoLoungeVisitDispatchWeightRes = VTSCargoLoungeVisitHandler.receiveCargoLoungeVisitDispatchWeight("admit", units * 3L + 32L, units * 5L + 5L);
        score += receiveCargoLoungeVisitDispatchWeightRes;
        double ancillaryShareCargoLoungeVisitUpgradeRes = VTSCargoLoungeVisitCalc.ancillaryShareCargoLoungeVisitUpgrade((double) units * 0.78 + 21.9, (double) units * 3.69 + 13.8);
        score += (long) ancillaryShareCargoLoungeVisitUpgradeRes;
        double yieldPerMileCargoLoungeVisitTurnRes = VTSCargoLoungeVisitCalc.yieldPerMileCargoLoungeVisitTurn((double) units * 2.52 + 14.9, (double) units * 1.03 + 27.0);
        score += (long) yieldPerMileCargoLoungeVisitTurnRes;
        long nextRunCargoLoungeVisitRadarRes = VTSCargoLoungeVisitSchedule.nextRunCargoLoungeVisitRadar(545L);
        score += nextRunCargoLoungeVisitRadarRes;
        String decideCargoLoungeVisitFuelScoreRes = VTSCargoLoungeVisitPolicy.decideCargoLoungeVisitFuelScore(units * 8L + 34L, units * 3L + 40L, units * 8L + 15L);
        notes = notes + ("/" + decideCargoLoungeVisitFuelScoreRes);
        double deiceFluidLitresCargoLoungeVisitApronRes = VTSCargoLoungeVisitCalc.deiceFluidLitresCargoLoungeVisitApron((double) units * 1.42 + 12.9, (double) units * 0.87 + 29.2, (double) units * 3.0 + 25.4);
        score += (long) deiceFluidLitresCargoLoungeVisitApronRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoLoungeVisit review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoLoungeVisitTaxiScoreRes = VTSCargoLoungeVisitPolicy.rateCargoLoungeVisitTaxiScore(units * 4L + 18L, units * 2L + 30L, units * 9L + 35L);
        notes = notes + ("/" + rateCargoLoungeVisitTaxiScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoLoungeVisit(String caseId, long units) {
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
