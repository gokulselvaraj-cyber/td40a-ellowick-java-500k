package com.vantersea.revenuecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoYieldTarget: runs every rule and layer of the entity in steps. */
public final class VTSCargoYieldTargetReview {
    private VTSCargoYieldTargetReview() {}

    // CargoYieldTarget review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoYieldTargetTaxiRes = VTSCargoYieldTargetCalc.delayCompensationCargoYieldTargetTaxi((double) units * 3.99 + 9.3, (double) units * 1.68 + 3.2, (double) units * 2.5 + 24.1, (double) units * 3.42 + 11.7, (double) units * 2.16 + 1.7);
        score += (long) delayCompensationCargoYieldTargetTaxiRes;
        long respondCargoYieldTargetManifestWeightRes = VTSCargoYieldTargetHandler.respondCargoYieldTargetManifestWeight("unknown", units * 3L + 38L, units * 7L + 34L);
        score += respondCargoYieldTargetManifestWeightRes;
        List<Long> rationCargoYieldTargetRes = VTSCargoYieldTarget.rationCargoYieldTarget(new ArrayList<>(List.of(60L, 3L, 59L, 74L)), 2354L);
        score += rationCargoYieldTargetRes.size();
        long backoffCargoYieldTargetRes = VTSCargoYieldTarget.backoffCargoYieldTarget(1080L, 871L, 2548L);
        score += backoffCargoYieldTargetRes;
        String rateCargoYieldTargetDeiceLadderRes = VTSCargoYieldTargetPolicy.rateCargoYieldTargetDeiceLadder(units * 6L + 3L, units * 7L + 15L);
        notes = notes + ("/" + rateCargoYieldTargetDeiceLadderRes);
        long receiveCargoYieldTargetStandWeightRes = VTSCargoYieldTargetHandler.receiveCargoYieldTargetStandWeight("adjust", units * 8L + 7L, units * 4L + 5L);
        score += receiveCargoYieldTargetStandWeightRes;
        long handleCargoYieldTargetDispatchWeightRes = VTSCargoYieldTargetHandler.handleCargoYieldTargetDispatchWeight("tail", units * 4L + 4L, units * 6L + 21L);
        score += handleCargoYieldTargetDispatchWeightRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoYieldTargetLoadStrictRes = VTSCargoYieldTargetHandler.handleCargoYieldTargetLoadStrict("slotting", 2442L, 41L);
        notes = notes + ("," + handleCargoYieldTargetLoadStrictRes);
        double bagExcessFeeCargoYieldTargetTowRes = VTSCargoYieldTargetCalc.bagExcessFeeCargoYieldTargetTow((double) units * 2.99 + 20.2, (double) units * 3.83 + 19.2, (double) units * 2.25 + 10.1, (double) units * 2.32 + 6.8);
        score += (long) bagExcessFeeCargoYieldTargetTowRes;
        long stepsPassedCargoYieldTargetRes = VTSCargoYieldTarget.stepsPassedCargoYieldTarget(units * 7L + 35L, new ArrayList<>(List.of(units * 1L + 31L, units * 3L + 5L, units * 8L + 30L, units * 3L + 36L)));
        score += stepsPassedCargoYieldTargetRes;
        long sampledSumCargoYieldTargetDispatchRes = VTSCargoYieldTargetJob.sampledSumCargoYieldTargetDispatch(new ArrayList<>(List.of(units * 3L + 1L, units * 9L + 37L, units * 4L + 11L, units * 5L + 29L, units * 5L + 26L)));
        score += sampledSumCargoYieldTargetDispatchRes;
        String routeCargoYieldTargetPaxRes = VTSCargoYieldTargetPolicy.routeCargoYieldTargetPax(528L, 1281L, 2828L);
        notes = notes + (";" + routeCargoYieldTargetPaxRes);
        long envelopeSumCargoYieldTargetBoardingRes = VTSCargoYieldTargetAdapter.envelopeSumCargoYieldTargetBoarding(new ArrayList<>(List.of(units * 4L + 7L, units * 5L + 39L, units * 8L + 5L, units * 2L + 15L)));
        score += envelopeSumCargoYieldTargetBoardingRes;
        String severityCargoYieldTargetLoadRes = VTSCargoYieldTargetAuditHook.severityCargoYieldTargetLoad("ops", 2355L, 668L);
        notes = notes + (";" + severityCargoYieldTargetLoadRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoYieldTargetDispatchTreeRes = VTSCargoYieldTargetPolicy.routeCargoYieldTargetDispatchTree(units * 9L + 13L, units * 3L + 36L, units * 6L + 20L);
        notes = notes + (";" + routeCargoYieldTargetDispatchTreeRes);
        boolean isDueCargoYieldTargetSectorRes = VTSCargoYieldTargetSchedule.isDueCargoYieldTargetSector(2903L, 1734L, 1673L);
        if (isDueCargoYieldTargetSectorRes) score += 4L;
        long fairShareCargoYieldTargetRes = VTSCargoYieldTarget.fairShareCargoYieldTarget(1639L, 244L);
        score += fairShareCargoYieldTargetRes;
        String windowNowCargoYieldTargetBagRes = VTSCargoYieldTargetSchedule.windowNowCargoYieldTargetBag(2062L, 2629L);
        notes = notes + ("|" + windowNowCargoYieldTargetBagRes);
        String screenCargoYieldTargetBlockVerdictRes = VTSCargoYieldTargetValidator.screenCargoYieldTargetBlockVerdict(1335L, 1422L);
        notes = notes + ("|" + screenCargoYieldTargetBlockVerdictRes);
        long validateCargoYieldTargetCargoErrorsRes = VTSCargoYieldTargetValidator.validateCargoYieldTargetCargoErrors(2138L, 2034L);
        score += validateCargoYieldTargetCargoErrorsRes;
        double delayCompensationCargoYieldTargetStandRes = VTSCargoYieldTargetCalc.delayCompensationCargoYieldTargetStand((double) units * 1.55 + 17.1, (double) units * 0.96 + 5.1, (double) units * 0.92 + 20.2, (double) units * 1.89 + 29.8, (double) units * 0.63 + 14.6);
        score += (long) delayCompensationCargoYieldTargetStandRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoYieldTargetApronRes = VTSCargoYieldTargetSchedule.nextRunCargoYieldTargetApron(units * 9L + 30L);
        score += nextRunCargoYieldTargetApronRes;
        String decideCargoYieldTargetConnectRes = VTSCargoYieldTargetPolicy.decideCargoYieldTargetConnect(units * 9L + 18L, units * 6L + 35L, units * 8L + 33L);
        notes = notes + ("/" + decideCargoYieldTargetConnectRes);
        String checkCargoYieldTargetFuelVerdictRes = VTSCargoYieldTargetValidator.checkCargoYieldTargetFuelVerdict(1348L, 2268L);
        notes = notes + ("/" + checkCargoYieldTargetFuelVerdictRes);
        String classifyCargoYieldTargetDeiceMemberRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetDeiceMember(units * 5L + 28L, units * 8L + 17L, (units % 2L) == 0L);
        notes = notes + (";" + classifyCargoYieldTargetDeiceMemberRes);
        boolean inspectCargoYieldTargetCabinOkRes = VTSCargoYieldTargetValidator.inspectCargoYieldTargetCabinOk(506L, 1217L);
        if (inspectCargoYieldTargetCabinOkRes) score += 1L;
        double tripFuelKgCargoYieldTargetUpliftRes = VTSCargoYieldTargetCalc.tripFuelKgCargoYieldTargetUplift((double) units * 0.81 + 12.6, (double) units * 3.24 + 7.4, (double) units * 0.8 + 11.5, (double) units * 1.71 + 20.8);
        score += (long) tripFuelKgCargoYieldTargetUpliftRes;
        String stampCargoYieldTargetRes = VTSCargoYieldTarget.stampCargoYieldTarget("desk", "ops", 1127L, 617L);
        notes = notes + ("|" + stampCargoYieldTargetRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoYieldTargetHoldRes = VTSCargoYieldTargetAdapter.decodeCargoYieldTargetHold("BAG");
        score += decodeCargoYieldTargetHoldRes;
        double yieldPerMileCargoYieldTargetPaxRes = VTSCargoYieldTargetCalc.yieldPerMileCargoYieldTargetPax((double) units * 1.47 + 27.6, (double) units * 3.51 + 25.5);
        score += (long) yieldPerMileCargoYieldTargetPaxRes;
        long carryOverCargoYieldTargetRes = VTSCargoYieldTarget.carryOverCargoYieldTarget(1338L, 1069L, 2856L);
        score += carryOverCargoYieldTargetRes;
        double takeoffMassKgCargoYieldTargetSlotRes = VTSCargoYieldTargetCalc.takeoffMassKgCargoYieldTargetSlot((double) units * 3.02 + 4.2, (double) units * 1.33 + 7.9, (double) units * 1.94 + 8.5, (double) units * 1.15 + 3.6);
        score += (long) takeoffMassKgCargoYieldTargetSlotRes;
        String wrapCargoYieldTargetBeltRes = VTSCargoYieldTargetAdapter.wrapCargoYieldTargetBelt("TURN", units * 5L + 13L);
        notes = notes + ("/" + wrapCargoYieldTargetBeltRes);
        long respondCargoYieldTargetBlockWeightRes = VTSCargoYieldTargetHandler.respondCargoYieldTargetBlockWeight("monitor", units * 4L + 10L, units * 5L + 33L);
        score += respondCargoYieldTargetBlockWeightRes;
        long trendCargoYieldTargetOutlookRes = VTSCargoYieldTarget.trendCargoYieldTargetOutlook(new ArrayList<>(List.of(34L, 55L, 44L, 12L)), 2515L);
        score += trendCargoYieldTargetOutlookRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoYieldTargetSectorRes = VTSCargoYieldTargetJob.excessCargoYieldTargetSector(new ArrayList<>(List.of(units * 3L + 4L, units * 7L + 4L, units * 3L + 9L, units * 2L + 28L, units * 4L + 33L)), units * 8L + 20L);
        score += excessCargoYieldTargetSectorRes;
        long excessCargoYieldTargetStandRes = VTSCargoYieldTargetJob.excessCargoYieldTargetStand(new ArrayList<>(List.of(75L, 18L, 3L, 78L, 12L)), 1843L);
        score += excessCargoYieldTargetStandRes;
        double turnBufferMinCargoYieldTargetDeiceRes = VTSCargoYieldTargetCalc.turnBufferMinCargoYieldTargetDeice((double) units * 1.98 + 29.5, (double) units * 3.1 + 24.4, (double) units * 0.64 + 26.4, (double) units * 2.26 + 2.3);
        score += (long) turnBufferMinCargoYieldTargetDeiceRes;
        List<Long> chunkByLoadCargoYieldTargetHoldRes = VTSCargoYieldTargetJob.chunkByLoadCargoYieldTargetHold(new ArrayList<>(List.of(units * 5L + 6L, units * 6L + 36L, units * 3L + 37L, units * 1L + 37L)), units * 7L + 24L);
        score += chunkByLoadCargoYieldTargetHoldRes.size();
        long missedRunsCargoYieldTargetPaxRes = VTSCargoYieldTargetSchedule.missedRunsCargoYieldTargetPax(units * 4L + 6L, units * 4L + 37L);
        score += missedRunsCargoYieldTargetPaxRes;
        long tallyCargoYieldTargetBeltRateRes = VTSCargoYieldTarget.tallyCargoYieldTargetBeltRate(578L);
        score += tallyCargoYieldTargetBeltRateRes;
        long approvalForCargoYieldTargetRes = VTSCargoYieldTarget.approvalForCargoYieldTarget(420L, 1224L);
        score += approvalForCargoYieldTargetRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCargoYieldTargetRes = VTSCargoYieldTarget.ageCargoYieldTarget(units * 9L + 29L, units * 1L + 31L);
        score += ageCargoYieldTargetRes;
        long parityCargoYieldTargetRes = VTSCargoYieldTarget.parityCargoYieldTarget(2744L);
        score += parityCargoYieldTargetRes;
        String snapshotCargoYieldTargetStandRes = VTSCargoYieldTargetMapper.snapshotCargoYieldTargetStand(units * 1L + 38L, units * 9L + 27L);
        notes = notes + (";" + snapshotCargoYieldTargetStandRes);
        String screenCargoYieldTargetHangarNotesRes = VTSCargoYieldTargetValidator.screenCargoYieldTargetHangarNotes(units * 5L + 11L, units * 3L + 21L, units * 4L + 11L);
        notes = notes + (";" + screenCargoYieldTargetHangarNotesRes);
        List<Long> chunkByLoadCargoYieldTargetWeatherRes = VTSCargoYieldTargetJob.chunkByLoadCargoYieldTargetWeather(new ArrayList<>(List.of(units * 2L + 23L, units * 2L + 36L, units * 8L + 38L, units * 9L + 12L)), units * 8L + 21L);
        score += chunkByLoadCargoYieldTargetWeatherRes.size();
        long decodeCargoYieldTargetRampRes = VTSCargoYieldTargetAdapter.decodeCargoYieldTargetRamp("LOAD");
        score += decodeCargoYieldTargetRampRes;
        long collapseRepeatsCargoYieldTargetSectorRes = VTSCargoYieldTargetJob.collapseRepeatsCargoYieldTargetSector(new ArrayList<>(List.of(units * 5L + 6L, units * 9L + 16L, units * 6L + 30L, units * 2L + 29L, units * 1L + 23L)));
        score += collapseRepeatsCargoYieldTargetSectorRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoYieldTargetLoadRes = VTSCargoYieldTarget.classifyCargoYieldTargetLoad((double) units * 2.31 + 9.6, (double) units * 3.04 + 3.8, (double) units * 2.45 + 20.9);
        notes = notes + ("/" + classifyCargoYieldTargetLoadRes);
        long sampledSumCargoYieldTargetBoardingRes = VTSCargoYieldTargetJob.sampledSumCargoYieldTargetBoarding(new ArrayList<>(List.of(units * 3L + 31L, units * 3L + 4L, units * 7L + 33L, units * 2L + 25L)));
        score += sampledSumCargoYieldTargetBoardingRes;
        long missedRunsCargoYieldTargetFareRes = VTSCargoYieldTargetSchedule.missedRunsCargoYieldTargetFare(units * 3L + 14L, units * 2L + 6L);
        score += missedRunsCargoYieldTargetFareRes;
        long batchCountCargoYieldTargetBagRes = VTSCargoYieldTargetJob.batchCountCargoYieldTargetBag(new ArrayList<>(List.of(18L, 18L, 1L, 60L)), 1859L);
        score += batchCountCargoYieldTargetBagRes;
        String digestCargoYieldTargetDispatchRes = VTSCargoYieldTargetMapper.digestCargoYieldTargetDispatch(units * 1L + 8L, units * 5L + 20L);
        notes = notes + ("," + digestCargoYieldTargetDispatchRes);
        long longestStreakCargoYieldTargetApronRes = VTSCargoYieldTargetJob.longestStreakCargoYieldTargetApron(new ArrayList<>(List.of(units * 4L + 8L, units * 3L + 6L, units * 5L + 12L)), units * 5L + 4L);
        score += longestStreakCargoYieldTargetApronRes;
        long nearestCargoYieldTargetPointRes = VTSCargoYieldTarget.nearestCargoYieldTargetPoint(units * 9L + 32L, new ArrayList<>(List.of(units * 7L + 37L, units * 5L + 5L, units * 8L + 27L, units * 6L + 23L)));
        score += nearestCargoYieldTargetPointRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactCargoYieldTargetFuelAcceptsRes = VTSCargoYieldTargetHandler.reactCargoYieldTargetFuelAccepts("monitor", 611L, 1449L);
        if (reactCargoYieldTargetFuelAcceptsRes) score += 6L;
        String wrapCargoYieldTargetLoungeRes = VTSCargoYieldTargetAdapter.wrapCargoYieldTargetLounge("SLOTTING", 1904L);
        notes = notes + ("/" + wrapCargoYieldTargetLoungeRes);
        long nextOpenDayCargoYieldTargetFuelRes = VTSCargoYieldTargetSchedule.nextOpenDayCargoYieldTargetFuel(1980L, new ArrayList<>(List.of(31L, 67L, 75L, 48L, 78L)));
        score += nextOpenDayCargoYieldTargetFuelRes;
        String classifyCargoYieldTargetConnectTreeRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetConnectTree(2466L, 2412L, 1760L);
        notes = notes + (";" + classifyCargoYieldTargetConnectTreeRes);
        double crewDutyHoursCargoYieldTargetMileageRes = VTSCargoYieldTargetCalc.crewDutyHoursCargoYieldTargetMileage((double) units * 0.74 + 7.4, (double) units * 3.27 + 29.6, (double) units * 0.79 + 22.4);
        score += (long) crewDutyHoursCargoYieldTargetMileageRes;
        String labelCargoYieldTargetFuelRes = VTSCargoYieldTargetMapper.labelCargoYieldTargetFuel(units * 3L + 34L, units * 9L + 40L);
        notes = notes + ("/" + labelCargoYieldTargetFuelRes);
        List<Long> chunkByLoadCargoYieldTargetDeiceRes = VTSCargoYieldTargetJob.chunkByLoadCargoYieldTargetDeice(new ArrayList<>(List.of(units * 1L + 28L, units * 1L + 38L, units * 2L + 7L, units * 4L + 23L)), units * 8L + 25L);
        score += chunkByLoadCargoYieldTargetDeiceRes.size();
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoYieldTargetTaxiRes = VTSCargoYieldTargetCalc.reserveFuelKgCargoYieldTargetTaxi((double) units * 2.92 + 13.2, (double) units * 2.58 + 25.5, (double) units * 0.87 + 22.8);
        score += (long) reserveFuelKgCargoYieldTargetTaxiRes;
        long vetCargoYieldTargetFareMaskRes = VTSCargoYieldTargetValidator.vetCargoYieldTargetFareMask(1333L, 504L);
        score += vetCargoYieldTargetFareMaskRes;
        long nextOpenDayCargoYieldTargetConnectRes = VTSCargoYieldTargetSchedule.nextOpenDayCargoYieldTargetConnect(units * 3L + 7L, new ArrayList<>(List.of(units * 8L + 7L, units * 4L + 17L, units * 6L + 38L, units * 2L + 39L, units * 6L + 2L)));
        score += nextOpenDayCargoYieldTargetConnectRes;
        long nextOpenDayCargoYieldTargetHangarRes = VTSCargoYieldTargetSchedule.nextOpenDayCargoYieldTargetHangar(2919L, new ArrayList<>(List.of(59L, 1L, 15L, 26L, 9L)));
        score += nextOpenDayCargoYieldTargetHangarRes;
        double bagExcessFeeCargoYieldTargetUpliftRes = VTSCargoYieldTargetCalc.bagExcessFeeCargoYieldTargetUplift((double) units * 3.3 + 14.9, (double) units * 0.98 + 9.2, (double) units * 2.96 + 29.0, (double) units * 1.03 + 18.6);
        score += (long) bagExcessFeeCargoYieldTargetUpliftRes;
        long unmatchedCargoYieldTargetRes = VTSCargoYieldTarget.unmatchedCargoYieldTarget(new ArrayList<>(List.of(79L, 24L, 46L, 42L)), new ArrayList<>(List.of(32L, 89L, 66L, 62L)), 1684L);
        score += unmatchedCargoYieldTargetRes;
        long sampledSumCargoYieldTargetMileageRes = VTSCargoYieldTargetJob.sampledSumCargoYieldTargetMileage(new ArrayList<>(List.of(units * 1L + 28L, units * 9L + 2L, units * 8L + 35L, units * 8L + 9L, units * 5L + 3L)));
        score += sampledSumCargoYieldTargetMileageRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoYieldTargetCabinRes = VTSCargoYieldTargetSchedule.nextOpenDayCargoYieldTargetCabin(units * 5L + 36L, new ArrayList<>(List.of(units * 3L + 4L, units * 7L + 20L, units * 6L + 23L, units * 6L + 12L)));
        score += nextOpenDayCargoYieldTargetCabinRes;
        String snapshotCargoYieldTargetSlotRes = VTSCargoYieldTargetMapper.snapshotCargoYieldTargetSlot(units * 1L + 13L, units * 3L + 35L, units * 3L + 10L);
        notes = notes + ("|" + snapshotCargoYieldTargetSlotRes);
        String auditCargoYieldTargetKioskRes = VTSCargoYieldTargetAuditHook.auditCargoYieldTargetKiosk("desk", "batch", 1227L, 613L);
        notes = notes + ("|" + auditCargoYieldTargetKioskRes);
        double bagExcessFeeCargoYieldTargetGateRes = VTSCargoYieldTargetCalc.bagExcessFeeCargoYieldTargetGate((double) units * 3.68 + 20.6, (double) units * 1.01 + 9.1, (double) units * 3.09 + 17.1, (double) units * 2.46 + 4.5);
        score += (long) bagExcessFeeCargoYieldTargetGateRes;
        String classifyCargoYieldTargetRerouteMemberRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetRerouteMember(units * 9L + 23L, units * 5L + 23L, (units % 2L) == 1L);
        notes = notes + ("/" + classifyCargoYieldTargetRerouteMemberRes);
        long sampledSumCargoYieldTargetApronRes = VTSCargoYieldTargetJob.sampledSumCargoYieldTargetApron(new ArrayList<>(List.of(units * 2L + 24L, units * 9L + 10L, units * 5L + 28L, units * 9L + 2L, units * 5L + 2L)));
        score += sampledSumCargoYieldTargetApronRes;
        String viewCargoYieldTargetGateRes = VTSCargoYieldTargetMapper.viewCargoYieldTargetGate(units * 9L + 23L, units * 6L + 26L);
        notes = notes + ("," + viewCargoYieldTargetGateRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCargoYieldTargetMealRes = VTSCargoYieldTargetCalc.deiceFluidLitresCargoYieldTargetMeal((double) units * 3.46 + 12.1, (double) units * 2.3 + 6.8, (double) units * 2.29 + 27.8);
        score += (long) deiceFluidLitresCargoYieldTargetMealRes;
        String gaugeCargoYieldTargetFillRes = VTSCargoYieldTarget.gaugeCargoYieldTargetFill(479L, 122L);
        notes = notes + ("," + gaugeCargoYieldTargetFillRes);
        long bucketCargoYieldTargetRes = VTSCargoYieldTarget.bucketCargoYieldTarget(units * 9L + 8L, units * 4L + 3L);
        score += bucketCargoYieldTargetRes;
        String trailCargoYieldTargetBagRes = VTSCargoYieldTargetAuditHook.trailCargoYieldTargetBag(caseId + "-b", caseId + "-b", units * 2L + 32L, units * 1L + 22L);
        notes = notes + ("/" + trailCargoYieldTargetBagRes);
        String checkpointCargoYieldTargetUpgradeRes = VTSCargoYieldTargetAuditHook.checkpointCargoYieldTargetUpgrade("ops", 820L);
        notes = notes + (";" + checkpointCargoYieldTargetUpgradeRes);
        long reactCargoYieldTargetBlockWeightRes = VTSCargoYieldTargetHandler.reactCargoYieldTargetBlockWeight("unknown", units * 7L + 17L, units * 6L + 1L);
        score += reactCargoYieldTargetBlockWeightRes;
        String stateOfServiceCargoYieldTargetRes = VTSCargoYieldTarget.stateOfServiceCargoYieldTarget(996L, 2356L);
        notes = notes + ("," + stateOfServiceCargoYieldTargetRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoYieldTargetKioskRes = VTSCargoYieldTargetJob.chunkByLoadCargoYieldTargetKiosk(new ArrayList<>(List.of(units * 1L + 17L, units * 1L + 32L, units * 1L + 19L, units * 8L + 20L, units * 5L + 7L)), units * 4L + 3L);
        score += chunkByLoadCargoYieldTargetKioskRes.size();
        String snapshotCargoYieldTargetTowRes = VTSCargoYieldTargetMapper.snapshotCargoYieldTargetTow(units * 2L + 36L, units * 3L + 35L);
        notes = notes + ("/" + snapshotCargoYieldTargetTowRes);
        String rateCargoYieldTargetCrewTreeRes = VTSCargoYieldTargetPolicy.rateCargoYieldTargetCrewTree(2878L, 574L, 2001L);
        notes = notes + (";" + rateCargoYieldTargetCrewTreeRes);
        long validateCargoYieldTargetCabinMaskRes = VTSCargoYieldTargetValidator.validateCargoYieldTargetCabinMask(units * 2L + 27L, units * 1L + 31L, units * 7L + 3L);
        score += validateCargoYieldTargetCabinMaskRes;
        long rankCargoYieldTargetRes = VTSCargoYieldTarget.rankCargoYieldTarget(2496L, 1245L, 125L, false);
        score += rankCargoYieldTargetRes;
        String vetCargoYieldTargetTurnNotesRes = VTSCargoYieldTargetValidator.vetCargoYieldTargetTurnNotes(units * 1L + 39L, units * 6L + 27L, units * 7L + 29L);
        notes = notes + ("|" + vetCargoYieldTargetTurnNotesRes);
        long penaltyCargoYieldTargetDelayRes = VTSCargoYieldTarget.penaltyCargoYieldTargetDelay(units * 7L + 32L, units * 5L + 7L);
        score += penaltyCargoYieldTargetDelayRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoYieldTargetTaxiRes = VTSCargoYieldTargetMapper.digestCargoYieldTargetTaxi(units * 3L + 21L, units * 9L + 14L, units * 4L + 17L);
        notes = notes + ("/" + digestCargoYieldTargetTaxiRes);
        long nextRunCargoYieldTargetConnectRes = VTSCargoYieldTargetSchedule.nextRunCargoYieldTargetConnect(2487L);
        score += nextRunCargoYieldTargetConnectRes;
        long compoundCargoYieldTargetPenaltyRes = VTSCargoYieldTarget.compoundCargoYieldTargetPenalty(units * 1L + 34L, units * 6L + 12L);
        score += compoundCargoYieldTargetPenaltyRes;
        String viewCargoYieldTargetRampRes = VTSCargoYieldTargetMapper.viewCargoYieldTargetRamp(units * 9L + 33L, units * 4L + 13L, units * 4L + 4L);
        notes = notes + ("," + viewCargoYieldTargetRampRes);
        String wrapCargoYieldTargetWeatherRes = VTSCargoYieldTargetAdapter.wrapCargoYieldTargetWeather("LOUNGE", 1369L);
        notes = notes + (";" + wrapCargoYieldTargetWeatherRes);
        long reconcileCargoYieldTargetRes = VTSCargoYieldTarget.reconcileCargoYieldTarget(new ArrayList<>(List.of(79L, 46L, 66L, 62L)), new ArrayList<>(List.of(5L, 21L, 9L, 65L)), 700L);
        score += reconcileCargoYieldTargetRes;
        long windowCargoYieldTargetMeanRes = VTSCargoYieldTarget.windowCargoYieldTargetMean(new ArrayList<>(List.of(45L, 36L, 62L, 66L)), 486L);
        score += windowCargoYieldTargetMeanRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoYieldTargetWeatherPalletRes = VTSCargoYieldTargetJob.chunkByLoadCargoYieldTargetWeatherPallet(new ArrayList<>(List.of(22L, 53L, 85L)), 1515L);
        score += chunkByLoadCargoYieldTargetWeatherPalletRes.size();
        long interpolateCargoYieldTargetRes = VTSCargoYieldTarget.interpolateCargoYieldTarget(units * 2L + 24L);
        score += interpolateCargoYieldTargetRes;
        String slotForCargoYieldTargetRes = VTSCargoYieldTarget.slotForCargoYieldTarget(1411L, 6L);
        notes = notes + (";" + slotForCargoYieldTargetRes);
        long reactCargoYieldTargetPaxWeightRes = VTSCargoYieldTargetHandler.reactCargoYieldTargetPaxWeight("unknown", 2991L, 2675L);
        score += reactCargoYieldTargetPaxWeightRes;
        long grantCargoYieldTargetWithinRes = VTSCargoYieldTarget.grantCargoYieldTargetWithin(758L, 1390L, 1684L);
        score += grantCargoYieldTargetWithinRes;
        boolean enforceCargoYieldTargetLimitRes = VTSCargoYieldTarget.enforceCargoYieldTargetLimit(21.2, 104.0, 112.1);
        if (enforceCargoYieldTargetLimitRes) score += 6L;
        String checkpointCargoYieldTargetHangarRes = VTSCargoYieldTargetAuditHook.checkpointCargoYieldTargetHangar("desk", 2663L);
        notes = notes + (";" + checkpointCargoYieldTargetHangarRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitCargoYieldTargetChargeRes = VTSCargoYieldTarget.splitCargoYieldTargetCharge(units * 8L + 24L, units * 9L + 39L, units * 6L + 9L);
        score += splitCargoYieldTargetChargeRes;
        String handleCargoYieldTargetSlottingRes = VTSCargoYieldTargetHandler.handleCargoYieldTargetSlotting("adjust", 1935L);
        notes = notes + ("/" + handleCargoYieldTargetSlottingRes);
        long runningBalanceCargoYieldTargetWeatherRes = VTSCargoYieldTargetJob.runningBalanceCargoYieldTargetWeather(new ArrayList<>(List.of(units * 7L + 5L, units * 3L + 16L, units * 7L + 38L, units * 1L + 2L, units * 4L + 6L)), units * 7L + 19L);
        score += runningBalanceCargoYieldTargetWeatherRes;
        String vetCargoYieldTargetManifestVerdictRes = VTSCargoYieldTargetValidator.vetCargoYieldTargetManifestVerdict(1181L, 59L);
        notes = notes + ("|" + vetCargoYieldTargetManifestVerdictRes);
        String viewCargoYieldTargetManifestRes = VTSCargoYieldTargetMapper.viewCargoYieldTargetManifest(units * 2L + 32L, units * 2L + 8L);
        notes = notes + ("/" + viewCargoYieldTargetManifestRes);
        boolean receiveCargoYieldTargetUpgradeAcceptsRes = VTSCargoYieldTargetHandler.receiveCargoYieldTargetUpgradeAccepts("unknown", units * 2L + 31L, units * 9L + 34L);
        if (receiveCargoYieldTargetUpgradeAcceptsRes) score += 6L;
        double ancillaryShareCargoYieldTargetMealRes = VTSCargoYieldTargetCalc.ancillaryShareCargoYieldTargetMeal((double) units * 1.25 + 20.3, (double) units * 2.9 + 21.2);
        score += (long) ancillaryShareCargoYieldTargetMealRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoYieldTargetMealRes = VTSCargoYieldTargetJob.longestStreakCargoYieldTargetMeal(new ArrayList<>(List.of(units * 3L + 38L, units * 1L + 17L, units * 8L + 15L, units * 1L + 22L)), units * 3L + 14L);
        score += longestStreakCargoYieldTargetMealRes;
        long spreadOfCargoYieldTargetDispatchRes = VTSCargoYieldTargetJob.spreadOfCargoYieldTargetDispatch(new ArrayList<>(List.of(units * 5L + 31L, units * 6L + 25L, units * 4L + 7L)));
        score += spreadOfCargoYieldTargetDispatchRes;
        List<Long> apportionCargoYieldTargetLinesRes = VTSCargoYieldTarget.apportionCargoYieldTargetLines(2804L, new ArrayList<>(List.of(49L, 33L, 22L)));
        score += apportionCargoYieldTargetLinesRes.size();
        String decideCargoYieldTargetCabinLadderRes = VTSCargoYieldTargetPolicy.decideCargoYieldTargetCabinLadder(2790L, 2644L);
        notes = notes + ("," + decideCargoYieldTargetCabinLadderRes);
        long overflowCostCargoYieldTargetRes = VTSCargoYieldTarget.overflowCostCargoYieldTarget(1223L, 178L);
        score += overflowCostCargoYieldTargetRes;
        String decideCargoYieldTargetHangarMemberRes = VTSCargoYieldTargetPolicy.decideCargoYieldTargetHangarMember(units * 1L + 28L, units * 1L + 10L, (units % 2L) == 0L);
        notes = notes + ("|" + decideCargoYieldTargetHangarMemberRes);
        long locateCargoYieldTargetTwinRes = VTSCargoYieldTarget.locateCargoYieldTargetTwin(new ArrayList<>(List.of(61L, 61L, 6L, 52L)), 2998L, 178L);
        score += locateCargoYieldTargetTwinRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCargoYieldTargetDispatchWeightRes = VTSCargoYieldTargetHandler.respondCargoYieldTargetDispatchWeight("slot", 1986L, 2635L);
        score += respondCargoYieldTargetDispatchWeightRes;
        long absorbCargoYieldTargetPalletWeightRes = VTSCargoYieldTargetHandler.absorbCargoYieldTargetPalletWeight("adjust", 1686L, 232L);
        score += absorbCargoYieldTargetPalletWeightRes;
        long decodeCargoYieldTargetCargoRes = VTSCargoYieldTargetAdapter.decodeCargoYieldTargetCargo("PUSHBACK");
        score += decodeCargoYieldTargetCargoRes;
        String trailCargoYieldTargetCrewRes = VTSCargoYieldTargetAuditHook.trailCargoYieldTargetCrew("batch", "agent", 2811L, 2917L);
        notes = notes + (";" + trailCargoYieldTargetCrewRes);
        boolean screenCargoYieldTargetLoungeOkRes = VTSCargoYieldTargetValidator.screenCargoYieldTargetLoungeOk(units * 7L + 7L, units * 3L + 10L);
        if (screenCargoYieldTargetLoungeOkRes) score += 4L;
        long batchCountCargoYieldTargetDispatchRes = VTSCargoYieldTargetJob.batchCountCargoYieldTargetDispatch(new ArrayList<>(List.of(3L, 57L, 82L, 61L, 14L)), 1653L);
        score += batchCountCargoYieldTargetDispatchRes;
        long averageCargoYieldTargetWeightedRes = VTSCargoYieldTarget.averageCargoYieldTargetWeighted(new ArrayList<>(List.of(4L, 75L, 44L)), new ArrayList<>(List.of(73L, 1L, 64L, 59L)));
        score += averageCargoYieldTargetWeightedRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoYieldTargetFareRes = VTSCargoYieldTargetAdapter.negotiateCargoYieldTargetFare(603L, "GATE");
        notes = notes + ("/" + negotiateCargoYieldTargetFareRes);
        String hysteresisCargoYieldTargetRes = VTSCargoYieldTarget.hysteresisCargoYieldTarget(2015L, "desk");
        notes = notes + (";" + hysteresisCargoYieldTargetRes);
        long excessCargoYieldTargetBagRes = VTSCargoYieldTargetJob.excessCargoYieldTargetBag(new ArrayList<>(List.of(66L, 33L, 74L)), 464L);
        score += excessCargoYieldTargetBagRes;
        long vetCargoYieldTargetUpliftMaskRes = VTSCargoYieldTargetValidator.vetCargoYieldTargetUpliftMask(units * 3L + 17L, units * 6L + 35L, units * 3L + 8L);
        score += vetCargoYieldTargetUpliftMaskRes;
        long nextRunCargoYieldTargetCouponRes = VTSCargoYieldTargetSchedule.nextRunCargoYieldTargetCoupon(units * 4L + 36L);
        score += nextRunCargoYieldTargetCouponRes;
        double reserveFuelKgCargoYieldTargetKioskRes = VTSCargoYieldTargetCalc.reserveFuelKgCargoYieldTargetKiosk((double) units * 3.31 + 21.7, (double) units * 2.67 + 26.5, (double) units * 2.27 + 15.9);
        score += (long) reserveFuelKgCargoYieldTargetKioskRes;
        long decodeCargoYieldTargetMileageRes = VTSCargoYieldTargetAdapter.decodeCargoYieldTargetMileage("CABIN");
        score += decodeCargoYieldTargetMileageRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoYieldTargetCouponRes = VTSCargoYieldTargetSchedule.isDueCargoYieldTargetCoupon(2349L, 574L, 992L);
        if (isDueCargoYieldTargetCouponRes) score += 7L;
        long validateCargoYieldTargetMealMaskRes = VTSCargoYieldTargetValidator.validateCargoYieldTargetMealMask(units * 3L + 30L, units * 5L + 15L, units * 1L + 20L);
        score += validateCargoYieldTargetMealMaskRes;
        String auditCargoYieldTargetRes = VTSCargoYieldTarget.auditCargoYieldTarget("ops", "agent", 2499L, 2074L);
        notes = notes + (";" + auditCargoYieldTargetRes);
        String checkpointCargoYieldTargetSectorRes = VTSCargoYieldTargetAuditHook.checkpointCargoYieldTargetSector("ops", 84L);
        notes = notes + ("," + checkpointCargoYieldTargetSectorRes);
        boolean canProcessCargoYieldTargetRes = VTSCargoYieldTarget.canProcessCargoYieldTarget(281L, 2538L, 2496L);
        if (canProcessCargoYieldTargetRes) score += 9L;
        String wrapCargoYieldTargetBlockRes = VTSCargoYieldTargetAdapter.wrapCargoYieldTargetBlock("DISPATCH", 1951L);
        notes = notes + ("/" + wrapCargoYieldTargetBlockRes);
        long spreadOfCargoYieldTargetTowRes = VTSCargoYieldTargetJob.spreadOfCargoYieldTargetTow(new ArrayList<>(List.of(82L, 19L, 54L)));
        score += spreadOfCargoYieldTargetTowRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoYieldTargetRerouteScoreRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetRerouteScore(units * 9L + 2L, units * 8L + 17L, units * 4L + 7L);
        notes = notes + ("/" + classifyCargoYieldTargetRerouteScoreRes);
        String snapshotCargoYieldTargetCouponRes = VTSCargoYieldTargetMapper.snapshotCargoYieldTargetCoupon(units * 3L + 19L, units * 2L + 11L, units * 5L + 12L);
        notes = notes + ("," + snapshotCargoYieldTargetCouponRes);
        long runningBalanceCargoYieldTargetBeltRes = VTSCargoYieldTargetJob.runningBalanceCargoYieldTargetBelt(new ArrayList<>(List.of(33L, 18L, 57L)), 2985L);
        score += runningBalanceCargoYieldTargetBeltRes;
        long discountCargoYieldTargetRes = VTSCargoYieldTarget.discountCargoYieldTarget(1715L, 1608L, true);
        score += discountCargoYieldTargetRes;
        double delayCompensationCargoYieldTargetGateRes = VTSCargoYieldTargetCalc.delayCompensationCargoYieldTargetGate((double) units * 3.67 + 28.3, (double) units * 0.64 + 10.1, (double) units * 1.06 + 9.7, (double) units * 1.21 + 4.9, (double) units * 2.57 + 12.6);
        score += (long) delayCompensationCargoYieldTargetGateRes;
        String routeCargoYieldTargetPaxLadderRes = VTSCargoYieldTargetPolicy.routeCargoYieldTargetPaxLadder(335L, 1076L);
        notes = notes + (";" + routeCargoYieldTargetPaxLadderRes);
        boolean validateCargoYieldTargetLoadOkRes = VTSCargoYieldTargetValidator.validateCargoYieldTargetLoadOk(units * 1L + 40L, units * 7L + 31L);
        if (validateCargoYieldTargetLoadOkRes) score += 6L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> spreadCargoYieldTargetRes = VTSCargoYieldTarget.spreadCargoYieldTarget(272L, new ArrayList<>(List.of(76L, 19L, 89L, 32L)));
        score += spreadCargoYieldTargetRes.size();
        String classifyCargoYieldTargetDispatchRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetDispatch(1704L, 2688L, 619L);
        notes = notes + ("|" + classifyCargoYieldTargetDispatchRes);
        long envelopeSumCargoYieldTargetTurnRes = VTSCargoYieldTargetAdapter.envelopeSumCargoYieldTargetTurn(new ArrayList<>(List.of(units * 7L + 10L, units * 8L + 37L, units * 7L + 24L, units * 5L + 40L)));
        score += envelopeSumCargoYieldTargetTurnRes;
        String auditCargoYieldTargetDispatchRes = VTSCargoYieldTargetAuditHook.auditCargoYieldTargetDispatch("batch", "agent", 2561L, 1016L);
        notes = notes + ("," + auditCargoYieldTargetDispatchRes);
        long prorateCargoYieldTargetDaysRes = VTSCargoYieldTarget.prorateCargoYieldTargetDays(units * 3L + 22L, units * 9L + 37L, units * 7L + 34L);
        score += prorateCargoYieldTargetDaysRes;
        String encodeCargoYieldTargetBoardingRes = VTSCargoYieldTargetAdapter.encodeCargoYieldTargetBoarding(units * 4L + 16L);
        notes = notes + (";" + encodeCargoYieldTargetBoardingRes);
        String classifyCargoYieldTargetBoardingMemberRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetBoardingMember(units * 8L + 38L, units * 1L + 22L, (units % 2L) == 0L);
        notes = notes + ("/" + classifyCargoYieldTargetBoardingMemberRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenCargoYieldTargetConnectOkRes = VTSCargoYieldTargetValidator.screenCargoYieldTargetConnectOk(2159L, 1263L, 505L);
        if (screenCargoYieldTargetConnectOkRes) score += 2L;
        long steppedPenaltyCargoYieldTargetRes = VTSCargoYieldTarget.steppedPenaltyCargoYieldTarget(units * 7L + 15L, units * 6L + 28L);
        score += steppedPenaltyCargoYieldTargetRes;
        String classifyCargoYieldTargetRadarRes = VTSCargoYieldTargetPolicy.classifyCargoYieldTargetRadar(954L, 431L, 2439L);
        notes = notes + (";" + classifyCargoYieldTargetRadarRes);
        double tripFuelKgCargoYieldTargetGalleyRes = VTSCargoYieldTargetCalc.tripFuelKgCargoYieldTargetGalley((double) units * 3.25 + 14.5, (double) units * 3.04 + 23.2, (double) units * 3.17 + 4.0, (double) units * 1.72 + 15.2);
        score += (long) tripFuelKgCargoYieldTargetGalleyRes;
        String receiveCargoYieldTargetRerouteStrictRes = VTSCargoYieldTargetHandler.receiveCargoYieldTargetRerouteStrict("monitor", 28L, 31L);
        notes = notes + ("|" + receiveCargoYieldTargetRerouteStrictRes);
        long vetCargoYieldTargetRerouteMaskRes = VTSCargoYieldTargetValidator.vetCargoYieldTargetRerouteMask(units * 1L + 8L, units * 5L + 18L);
        score += vetCargoYieldTargetRerouteMaskRes;
        String negotiateCargoYieldTargetCargoRes = VTSCargoYieldTargetAdapter.negotiateCargoYieldTargetCargo(2502L, "UPLIFT");
        notes = notes + ("/" + negotiateCargoYieldTargetCargoRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoYieldTargetTaxiRes = VTSCargoYieldTargetAdapter.wrapCargoYieldTargetTaxi("DISPATCH", units * 2L + 36L);
        notes = notes + ("," + wrapCargoYieldTargetTaxiRes);
        String snapshotCargoYieldTargetApronRes = VTSCargoYieldTargetMapper.snapshotCargoYieldTargetApron(units * 1L + 29L, units * 5L + 21L);
        notes = notes + (";" + snapshotCargoYieldTargetApronRes);
        String gradeCargoYieldTargetConnectLadderRes = VTSCargoYieldTargetPolicy.gradeCargoYieldTargetConnectLadder(units * 4L + 28L, units * 8L + 40L);
        notes = notes + ("|" + gradeCargoYieldTargetConnectLadderRes);
        boolean flagRepeatCargoYieldTargetRes = VTSCargoYieldTarget.flagRepeatCargoYieldTarget(new ArrayList<>(List.of(units * 4L + 23L, units * 7L + 37L, units * 4L + 34L, units * 3L + 2L)), units * 7L + 38L, units * 7L + 16L);
        if (flagRepeatCargoYieldTargetRes) score += 3L;
        String digestCargoYieldTargetMealRes = VTSCargoYieldTargetMapper.digestCargoYieldTargetMeal(units * 5L + 2L, units * 6L + 36L);
        notes = notes + ("," + digestCargoYieldTargetMealRes);
        long spreadOfCargoYieldTargetCabinRes = VTSCargoYieldTargetJob.spreadOfCargoYieldTargetCabin(new ArrayList<>(List.of(units * 5L + 7L, units * 5L + 38L, units * 8L + 32L)));
        score += spreadOfCargoYieldTargetCabinRes;
        double yieldPerMileCargoYieldTargetFareRes = VTSCargoYieldTargetCalc.yieldPerMileCargoYieldTargetFare((double) units * 3.79 + 13.8, (double) units * 3.54 + 16.7);
        score += (long) yieldPerMileCargoYieldTargetFareRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoYieldTarget review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoYieldTargetUpliftScoreRes = VTSCargoYieldTargetPolicy.judgeCargoYieldTargetUpliftScore(units * 2L + 30L, units * 2L + 8L, units * 9L + 27L);
        notes = notes + (";" + judgeCargoYieldTargetUpliftScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoYieldTarget(String caseId, long units) {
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
