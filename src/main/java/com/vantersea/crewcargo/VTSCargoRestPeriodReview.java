package com.vantersea.crewcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoRestPeriod: runs every rule and layer of the entity in steps. */
public final class VTSCargoRestPeriodReview {
    private VTSCargoRestPeriodReview() {}

    // CargoRestPeriod review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoRestPeriodBeltRes = VTSCargoRestPeriodPolicy.classifyCargoRestPeriodBelt(1950L, 2689L, 1184L);
        notes = notes + ("," + classifyCargoRestPeriodBeltRes);
        String receiveCargoRestPeriodFareRes = VTSCargoRestPeriodHandler.receiveCargoRestPeriodFare("interrupt", units * 4L + 30L);
        notes = notes + (";" + receiveCargoRestPeriodFareRes);
        long forecastCargoRestPeriodRecentRes = VTSCargoRestPeriod.forecastCargoRestPeriodRecent(new ArrayList<>(List.of(25L, 60L, 71L)));
        score += forecastCargoRestPeriodRecentRes;
        long netDifferenceCargoRestPeriodRes = VTSCargoRestPeriod.netDifferenceCargoRestPeriod(new ArrayList<>(List.of(45L, 26L, 88L, 24L)), new ArrayList<>(List.of(71L, 2L, 23L, 13L)), 638L);
        score += netDifferenceCargoRestPeriodRes;
        long excessCargoRestPeriodApronKioskRes = VTSCargoRestPeriodJob.excessCargoRestPeriodApronKiosk(new ArrayList<>(List.of(18L, 11L, 51L)), 200L);
        score += excessCargoRestPeriodApronKioskRes;
        double reserveFuelKgCargoRestPeriodHangarRes = VTSCargoRestPeriodCalc.reserveFuelKgCargoRestPeriodHangar((double) units * 2.12 + 2.6, (double) units * 2.62 + 16.5, (double) units * 1.85 + 7.4);
        score += (long) reserveFuelKgCargoRestPeriodHangarRes;
        boolean inspectCargoRestPeriodGateRes = VTSCargoRestPeriodValidator.inspectCargoRestPeriodGate(966L, 1862L);
        if (inspectCargoRestPeriodGateRes) score += 3L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoRestPeriodDispatchRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodDispatch("COUPON");
        score += decodeCargoRestPeriodDispatchRes;
        String stampCargoRestPeriodTowRes = VTSCargoRestPeriodAuditHook.stampCargoRestPeriodTow("desk", "agent", 937L, 1081L);
        notes = notes + ("|" + stampCargoRestPeriodTowRes);
        long excessCargoRestPeriodCouponRes = VTSCargoRestPeriodJob.excessCargoRestPeriodCoupon(new ArrayList<>(List.of(48L, 87L, 9L, 44L, 83L)), 1152L);
        score += excessCargoRestPeriodCouponRes;
        String checkpointCargoRestPeriodSlotRes = VTSCargoRestPeriodAuditHook.checkpointCargoRestPeriodSlot("agent", 1083L);
        notes = notes + (";" + checkpointCargoRestPeriodSlotRes);
        String routeCargoRestPeriodUpliftLadderRes = VTSCargoRestPeriodPolicy.routeCargoRestPeriodUpliftLadder(units * 3L + 32L, units * 8L + 2L);
        notes = notes + ("/" + routeCargoRestPeriodUpliftLadderRes);
        long dominantCargoRestPeriodLineRes = VTSCargoRestPeriod.dominantCargoRestPeriodLine(new ArrayList<>(List.of(units * 7L + 5L, units * 7L + 11L, units * 1L + 39L, units * 7L + 34L, units * 4L + 20L)), new ArrayList<>(List.of(units * 7L + 20L, units * 8L + 33L, units * 7L + 32L, units * 2L + 12L, units * 2L + 32L)));
        score += dominantCargoRestPeriodLineRes;
        long sampledSumCargoRestPeriodLoadRes = VTSCargoRestPeriodJob.sampledSumCargoRestPeriodLoad(new ArrayList<>(List.of(units * 7L + 19L, units * 8L + 8L, units * 1L + 30L)));
        score += sampledSumCargoRestPeriodLoadRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoRestPeriodLoungeRes = VTSCargoRestPeriodSchedule.isDueCargoRestPeriodLounge(1299L, 2841L, 1343L);
        if (isDueCargoRestPeriodLoungeRes) score += 8L;
        long fairShareCargoRestPeriodRes = VTSCargoRestPeriod.fairShareCargoRestPeriod(units * 9L + 38L, units * 9L + 28L);
        score += fairShareCargoRestPeriodRes;
        long missedRunsCargoRestPeriodCargoRes = VTSCargoRestPeriodSchedule.missedRunsCargoRestPeriodCargo(units * 1L + 13L, units * 1L + 19L);
        score += missedRunsCargoRestPeriodCargoRes;
        boolean checkCargoRestPeriodRadarRes = VTSCargoRestPeriodValidator.checkCargoRestPeriodRadar(2751L, 1362L);
        if (checkCargoRestPeriodRadarRes) score += 1L;
        boolean respondCargoRestPeriodGateAcceptsRes = VTSCargoRestPeriodHandler.respondCargoRestPeriodGateAccepts("unknown", units * 1L + 30L, units * 8L + 17L);
        if (respondCargoRestPeriodGateAcceptsRes) score += 5L;
        String judgeCargoRestPeriodConnectScoreRes = VTSCargoRestPeriodPolicy.judgeCargoRestPeriodConnectScore(units * 8L + 13L, units * 2L + 24L, units * 1L + 2L);
        notes = notes + ("|" + judgeCargoRestPeriodConnectScoreRes);
        String labelCargoRestPeriodFuelRes = VTSCargoRestPeriodMapper.labelCargoRestPeriodFuel("B2", units * 4L + 18L, units * 2L + 32L);
        notes = notes + (";" + labelCargoRestPeriodFuelRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCargoRestPeriodGalleyOkRes = VTSCargoRestPeriodValidator.inspectCargoRestPeriodGalleyOk(812L, 1587L);
        if (inspectCargoRestPeriodGalleyOkRes) score += 2L;
        String gradeCargoRestPeriodLoungeScoreRes = VTSCargoRestPeriodPolicy.gradeCargoRestPeriodLoungeScore(units * 4L + 6L, units * 1L + 38L, units * 7L + 22L);
        notes = notes + (";" + gradeCargoRestPeriodLoungeScoreRes);
        String respondCargoRestPeriodCargoStrictRes = VTSCargoRestPeriodHandler.respondCargoRestPeriodCargoStrict("end", 1078L, 12L);
        notes = notes + ("/" + respondCargoRestPeriodCargoStrictRes);
        String summaryCargoRestPeriodGalleyRes = VTSCargoRestPeriodMapper.summaryCargoRestPeriodGalley("B2", units * 8L + 28L, units * 9L + 12L);
        notes = notes + (";" + summaryCargoRestPeriodGalleyRes);
        String gradeCargoRestPeriodLoadMemberRes = VTSCargoRestPeriodPolicy.gradeCargoRestPeriodLoadMember(units * 1L + 17L, units * 1L + 28L, (units % 2L) == 0L);
        notes = notes + ("," + gradeCargoRestPeriodLoadMemberRes);
        boolean vetCargoRestPeriodSectorOkRes = VTSCargoRestPeriodValidator.vetCargoRestPeriodSectorOk(units * 4L + 14L, units * 9L + 24L);
        if (vetCargoRestPeriodSectorOkRes) score += 9L;
        String encodeCargoRestPeriodBeltRes = VTSCargoRestPeriodAdapter.encodeCargoRestPeriodBelt(2943L);
        notes = notes + (";" + encodeCargoRestPeriodBeltRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoRestPeriodRes = VTSCargoRestPeriod.isDuplicateCargoRestPeriod(new ArrayList<>(List.of(30L, 74L, 57L, 31L, 18L)), 585L, 2936L);
        if (isDuplicateCargoRestPeriodRes) score += 9L;
        long nextOpenDayCargoRestPeriodMealRes = VTSCargoRestPeriodSchedule.nextOpenDayCargoRestPeriodMeal(units * 2L + 37L, new ArrayList<>(List.of(units * 1L + 7L, units * 3L + 18L, units * 3L + 30L, units * 3L + 37L)));
        score += nextOpenDayCargoRestPeriodMealRes;
        long handleCargoRestPeriodCouponAmountRes = VTSCargoRestPeriodHandler.handleCargoRestPeriodCouponAmount("unknown", 1747L, 709L);
        score += handleCargoRestPeriodCouponAmountRes;
        String stampCargoRestPeriodGalleyRes = VTSCargoRestPeriodAuditHook.stampCargoRestPeriodGalley(caseId + "-d", caseId + "-b", units * 3L + 3L, units * 1L + 21L);
        notes = notes + ("|" + stampCargoRestPeriodGalleyRes);
        String vetCargoRestPeriodHoldVerdictRes = VTSCargoRestPeriodValidator.vetCargoRestPeriodHoldVerdict(516L, 2136L);
        notes = notes + ("/" + vetCargoRestPeriodHoldVerdictRes);
        long sampledSumCargoRestPeriodStandRes = VTSCargoRestPeriodJob.sampledSumCargoRestPeriodStand(new ArrayList<>(List.of(47L, 24L, 85L, 13L, 47L)));
        score += sampledSumCargoRestPeriodStandRes;
        String digestCargoRestPeriodDispatchRes = VTSCargoRestPeriodMapper.digestCargoRestPeriodDispatch("B2", units * 9L + 9L, units * 4L + 11L);
        notes = notes + ("|" + digestCargoRestPeriodDispatchRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoRestPeriodMealRes = VTSCargoRestPeriodCalc.delayCompensationCargoRestPeriodMeal((double) units * 3.31 + 7.0, (double) units * 3.92 + 8.3, (double) units * 1.91 + 18.1, (double) units * 0.87 + 6.5, (double) units * 1.44 + 28.3);
        score += (long) delayCompensationCargoRestPeriodMealRes;
        long excessCargoRestPeriodApronRes = VTSCargoRestPeriodJob.excessCargoRestPeriodApron(new ArrayList<>(List.of(70L, 74L, 20L)), 23L);
        score += excessCargoRestPeriodApronRes;
        String judgeCargoRestPeriodDispatchRes = VTSCargoRestPeriodPolicy.judgeCargoRestPeriodDispatch(units * 3L + 8L, units * 5L + 6L, units * 3L + 13L);
        notes = notes + ("|" + judgeCargoRestPeriodDispatchRes);
        String classifyCargoRestPeriodBeltTreeRes = VTSCargoRestPeriodPolicy.classifyCargoRestPeriodBeltTree(1011L, 2351L, 122L);
        notes = notes + ("|" + classifyCargoRestPeriodBeltTreeRes);
        String vetCargoRestPeriodRampNotesRes = VTSCargoRestPeriodValidator.vetCargoRestPeriodRampNotes(22L, 34L);
        notes = notes + ("/" + vetCargoRestPeriodRampNotesRes);
        long sampledSumCargoRestPeriodTailRes = VTSCargoRestPeriodJob.sampledSumCargoRestPeriodTail(new ArrayList<>(List.of(units * 5L + 15L, units * 6L + 35L, units * 3L + 35L)));
        score += sampledSumCargoRestPeriodTailRes;
        long delayCargoRestPeriodRetryRes = VTSCargoRestPeriod.delayCargoRestPeriodRetry(2790L, 2133L, 1350L);
        score += delayCargoRestPeriodRetryRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteCargoRestPeriodTowWeightRes = VTSCargoRestPeriod.quoteCargoRestPeriodTowWeight(2785L);
        score += quoteCargoRestPeriodTowWeightRes;
        long cappedAverageCargoRestPeriodRes = VTSCargoRestPeriod.cappedAverageCargoRestPeriod(new ArrayList<>(List.of(80L, 3L, 43L, 23L)), new ArrayList<>(List.of(49L, 11L, 15L)));
        score += cappedAverageCargoRestPeriodRes;
        long rankCargoRestPeriodRes = VTSCargoRestPeriod.rankCargoRestPeriod(units * 3L + 13L, units * 7L + 18L, units * 9L + 22L, (units % 2L) == 0L);
        score += rankCargoRestPeriodRes;
        long trimmedAverageCargoRestPeriodRes = VTSCargoRestPeriod.trimmedAverageCargoRestPeriod(new ArrayList<>(List.of(81L, 32L, 54L)), new ArrayList<>(List.of(45L, 9L, 25L, 19L)));
        score += trimmedAverageCargoRestPeriodRes;
        long envelopeSumCargoRestPeriodBlockRes = VTSCargoRestPeriodAdapter.envelopeSumCargoRestPeriodBlock(new ArrayList<>(List.of(units * 3L + 38L, units * 7L + 40L, units * 5L + 5L, units * 4L + 5L, units * 1L + 29L)));
        score += envelopeSumCargoRestPeriodBlockRes;
        String labelCargoRestPeriodSectorRes = VTSCargoRestPeriodMapper.labelCargoRestPeriodSector("", units * 2L + 22L, units * 6L + 28L);
        notes = notes + (";" + labelCargoRestPeriodSectorRes);
        boolean checkWindowCargoRestPeriodRes = VTSCargoRestPeriod.checkWindowCargoRestPeriod(1567L, 272L, 2284L);
        if (checkWindowCargoRestPeriodRes) score += 4L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoRestPeriodTurnRes = VTSCargoRestPeriodSchedule.nextOpenDayCargoRestPeriodTurn(2943L, new ArrayList<>(List.of(77L, 8L, 58L)));
        score += nextOpenDayCargoRestPeriodTurnRes;
        long sampledSumCargoRestPeriodDispatchRes = VTSCargoRestPeriodJob.sampledSumCargoRestPeriodDispatch(new ArrayList<>(List.of(77L, 82L, 21L)));
        score += sampledSumCargoRestPeriodDispatchRes;
        long decodeCargoRestPeriodCargoRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodCargo("CONNECT");
        score += decodeCargoRestPeriodCargoRes;
        String validateCargoRestPeriodSlottingNotesRes = VTSCargoRestPeriodValidator.validateCargoRestPeriodSlottingNotes(units * 9L + 30L, units * 2L + 22L);
        notes = notes + (";" + validateCargoRestPeriodSlottingNotesRes);
        long decodeCargoRestPeriodPalletRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodPallet("DEICE");
        score += decodeCargoRestPeriodPalletRes;
        double deiceFluidLitresCargoRestPeriodRerouteRes = VTSCargoRestPeriodCalc.deiceFluidLitresCargoRestPeriodReroute((double) units * 2.9 + 17.3, (double) units * 3.74 + 4.2, (double) units * 3.45 + 23.1);
        score += (long) deiceFluidLitresCargoRestPeriodRerouteRes;
        double turnBufferMinCargoRestPeriodBeltRes = VTSCargoRestPeriodCalc.turnBufferMinCargoRestPeriodBelt((double) units * 0.52 + 28.5, (double) units * 0.78 + 8.4, (double) units * 0.98 + 16.5, (double) units * 0.89 + 8.0);
        score += (long) turnBufferMinCargoRestPeriodBeltRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoRestPeriodDispatchRes = VTSCargoRestPeriodJob.chunkByLoadCargoRestPeriodDispatch(new ArrayList<>(List.of(units * 3L + 2L, units * 1L + 1L, units * 3L + 38L)), units * 1L + 34L);
        score += chunkByLoadCargoRestPeriodDispatchRes.size();
        long decodeCargoRestPeriodLoadRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodLoad("PAX");
        score += decodeCargoRestPeriodLoadRes;
        String reactCargoRestPeriodApronRes = VTSCargoRestPeriodHandler.reactCargoRestPeriodApron("coupon", units * 9L + 16L);
        notes = notes + (";" + reactCargoRestPeriodApronRes);
        String viewCargoRestPeriodCabinRes = VTSCargoRestPeriodMapper.viewCargoRestPeriodCabin("B2", units * 5L + 7L, units * 9L + 35L);
        notes = notes + ("/" + viewCargoRestPeriodCabinRes);
        double turnBufferMinCargoRestPeriodCabinRes = VTSCargoRestPeriodCalc.turnBufferMinCargoRestPeriodCabin((double) units * 3.95 + 24.0, (double) units * 2.44 + 25.2, (double) units * 2.57 + 4.7, (double) units * 2.12 + 20.5);
        score += (long) turnBufferMinCargoRestPeriodCabinRes;
        long priceCargoRestPeriodMileageRatioRes = VTSCargoRestPeriod.priceCargoRestPeriodMileageRatio(1391L);
        score += priceCargoRestPeriodMileageRatioRes;
        String auditCargoRestPeriodRes = VTSCargoRestPeriod.auditCargoRestPeriod("ops", "batch", 2094L, 1807L);
        notes = notes + ("," + auditCargoRestPeriodRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoRestPeriodStandRes = VTSCargoRestPeriodMapper.digestCargoRestPeriodStand("B2", units * 4L + 19L);
        notes = notes + (";" + digestCargoRestPeriodStandRes);
        long runningBalanceCargoRestPeriodTailRes = VTSCargoRestPeriodJob.runningBalanceCargoRestPeriodTail(new ArrayList<>(List.of(25L, 80L, 77L, 14L, 3L)), 1121L);
        score += runningBalanceCargoRestPeriodTailRes;
        long envelopeSumCargoRestPeriodCabinRes = VTSCargoRestPeriodAdapter.envelopeSumCargoRestPeriodCabin(new ArrayList<>(List.of(units * 3L + 34L, units * 9L + 37L, units * 7L + 28L, units * 8L + 26L, units * 2L + 15L)));
        score += envelopeSumCargoRestPeriodCabinRes;
        List<Long> chunkByLoadCargoRestPeriodSlottingRes = VTSCargoRestPeriodJob.chunkByLoadCargoRestPeriodSlotting(new ArrayList<>(List.of(71L, 55L, 5L, 26L)), 2635L);
        score += chunkByLoadCargoRestPeriodSlottingRes.size();
        long envelopeSumCargoRestPeriodLoungeRes = VTSCargoRestPeriodAdapter.envelopeSumCargoRestPeriodLounge(new ArrayList<>(List.of(units * 5L + 24L, units * 9L + 32L, units * 4L + 5L, units * 1L + 7L)));
        score += envelopeSumCargoRestPeriodLoungeRes;
        long ageCargoRestPeriodRes = VTSCargoRestPeriod.ageCargoRestPeriod(units * 4L + 36L, units * 1L + 11L);
        score += ageCargoRestPeriodRes;
        long averageCargoRestPeriodWeightedRes = VTSCargoRestPeriod.averageCargoRestPeriodWeighted(new ArrayList<>(List.of(7L, 72L, 1L)), new ArrayList<>(List.of(28L, 9L, 3L, 17L)));
        score += averageCargoRestPeriodWeightedRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoRestPeriodWeatherRes = VTSCargoRestPeriodCalc.turnBufferMinCargoRestPeriodWeather((double) units * 1.06 + 21.2, (double) units * 0.51 + 20.5, (double) units * 1.66 + 14.6, (double) units * 3.96 + 29.7);
        score += (long) turnBufferMinCargoRestPeriodWeatherRes;
        long handleCargoRestPeriodApronAmountRes = VTSCargoRestPeriodHandler.handleCargoRestPeriodApronAmount("interrupt", units * 2L + 29L, units * 8L + 31L);
        score += handleCargoRestPeriodApronAmountRes;
        long collapseRepeatsCargoRestPeriodStandRes = VTSCargoRestPeriodJob.collapseRepeatsCargoRestPeriodStand(new ArrayList<>(List.of(units * 6L + 24L, units * 6L + 4L, units * 7L + 19L, units * 6L + 29L, units * 9L + 18L)));
        score += collapseRepeatsCargoRestPeriodStandRes;
        long countSwitchesCargoRestPeriodRes = VTSCargoRestPeriod.countSwitchesCargoRestPeriod(new ArrayList<>(List.of(units * 9L + 21L, units * 9L + 2L, units * 1L + 33L, units * 4L + 18L)));
        score += countSwitchesCargoRestPeriodRes;
        long stepsPassedCargoRestPeriodRes = VTSCargoRestPeriod.stepsPassedCargoRestPeriod(1372L, new ArrayList<>(List.of(76L, 6L, 39L, 13L)));
        score += stepsPassedCargoRestPeriodRes;
        long apportionCargoRestPeriodRes = VTSCargoRestPeriod.apportionCargoRestPeriod(594L, 1117L, 2478L);
        score += apportionCargoRestPeriodRes;
        double takeoffMassKgCargoRestPeriodHoldRes = VTSCargoRestPeriodCalc.takeoffMassKgCargoRestPeriodHold((double) units * 1.77 + 14.4, (double) units * 1.0 + 11.6, (double) units * 3.75 + 28.3, (double) units * 2.27 + 6.9);
        score += (long) takeoffMassKgCargoRestPeriodHoldRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessCargoRestPeriodRes = VTSCargoRestPeriod.canProcessCargoRestPeriod(units * 4L + 6L, units * 3L + 11L, units * 8L + 19L);
        if (canProcessCargoRestPeriodRes) score += 5L;
        double ancillaryShareCargoRestPeriodSectorRes = VTSCargoRestPeriodCalc.ancillaryShareCargoRestPeriodSector((double) units * 3.59 + 27.3, (double) units * 3.17 + 21.9);
        score += (long) ancillaryShareCargoRestPeriodSectorRes;
        String inspectCargoRestPeriodHoldVerdictRes = VTSCargoRestPeriodValidator.inspectCargoRestPeriodHoldVerdict(2364L, 2277L);
        notes = notes + ("/" + inspectCargoRestPeriodHoldVerdictRes);
        String exportCargoRestPeriodBlockRes = VTSCargoRestPeriodMapper.exportCargoRestPeriodBlock(units * 3L + 7L, units * 4L + 5L, "");
        notes = notes + ("|" + exportCargoRestPeriodBlockRes);
        String decideCargoRestPeriodRadarLadderRes = VTSCargoRestPeriodPolicy.decideCargoRestPeriodRadarLadder(units * 1L + 28L, units * 5L + 32L);
        notes = notes + ("|" + decideCargoRestPeriodRadarLadderRes);
        long smoothCargoRestPeriodDemandRes = VTSCargoRestPeriod.smoothCargoRestPeriodDemand(new ArrayList<>(List.of(18L, 14L, 80L, 44L)));
        score += smoothCargoRestPeriodDemandRes;
        long weighCargoRestPeriodPriorityRes = VTSCargoRestPeriod.weighCargoRestPeriodPriority(1424L, 1586L, 1236L, true);
        score += weighCargoRestPeriodPriorityRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCargoRestPeriodUpliftMaskRes = VTSCargoRestPeriodValidator.screenCargoRestPeriodUpliftMask(units * 2L + 3L, units * 7L + 19L);
        score += screenCargoRestPeriodUpliftMaskRes;
        String decideCargoRestPeriodFuelLadderRes = VTSCargoRestPeriodPolicy.decideCargoRestPeriodFuelLadder(2356L, 2949L);
        notes = notes + (";" + decideCargoRestPeriodFuelLadderRes);
        long respondCargoRestPeriodRadarAmountRes = VTSCargoRestPeriodHandler.respondCargoRestPeriodRadarAmount("manifest", 35L, 1355L);
        score += respondCargoRestPeriodRadarAmountRes;
        long screenCargoRestPeriodDeiceErrorsRes = VTSCargoRestPeriodValidator.screenCargoRestPeriodDeiceErrors(1918L, 399L);
        score += screenCargoRestPeriodDeiceErrorsRes;
        long screenCargoRestPeriodMealMaskRes = VTSCargoRestPeriodValidator.screenCargoRestPeriodMealMask(2043L, 1040L);
        score += screenCargoRestPeriodMealMaskRes;
        long collapseRepeatsCargoRestPeriodMealRes = VTSCargoRestPeriodJob.collapseRepeatsCargoRestPeriodMeal(new ArrayList<>(List.of(49L, 13L, 45L)));
        score += collapseRepeatsCargoRestPeriodMealRes;
        long missedRunsCargoRestPeriodMealRes = VTSCargoRestPeriodSchedule.missedRunsCargoRestPeriodMeal(units * 3L + 33L, units * 5L + 8L);
        score += missedRunsCargoRestPeriodMealRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoRestPeriodTowRes = VTSCargoRestPeriodPolicy.classifyCargoRestPeriodTow(66L, 938L, 320L);
        notes = notes + ("," + classifyCargoRestPeriodTowRes);
        long batchCountCargoRestPeriodBoardingRes = VTSCargoRestPeriodJob.batchCountCargoRestPeriodBoarding(new ArrayList<>(List.of(33L, 6L, 76L, 35L, 10L)), 2901L);
        score += batchCountCargoRestPeriodBoardingRes;
        String encodeCargoRestPeriodMealRes = VTSCargoRestPeriodAdapter.encodeCargoRestPeriodMeal(2803L);
        notes = notes + ("|" + encodeCargoRestPeriodMealRes);
        String summaryCargoRestPeriodTaxiRes = VTSCargoRestPeriodMapper.summaryCargoRestPeriodTaxi(units * 1L + 35L, units * 4L + 23L, "B2");
        notes = notes + ("," + summaryCargoRestPeriodTaxiRes);
        String stampCargoRestPeriodSlotRes = VTSCargoRestPeriodAuditHook.stampCargoRestPeriodSlot(caseId + "-b", caseId + "-d", units * 3L + 3L, units * 6L + 6L);
        notes = notes + ("," + stampCargoRestPeriodSlotRes);
        long reactCargoRestPeriodDeiceWeightRes = VTSCargoRestPeriodHandler.reactCargoRestPeriodDeiceWeight("tow", units * 4L + 20L, units * 9L + 2L);
        score += reactCargoRestPeriodDeiceWeightRes;
        long decodeCargoRestPeriodLoadBagRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodLoadBag("LOUNGE");
        score += decodeCargoRestPeriodLoadBagRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoRestPeriodPushbackRes = VTSCargoRestPeriodAuditHook.stampCargoRestPeriodPushback("batch", "batch", 71L, 1413L);
        notes = notes + ("," + stampCargoRestPeriodPushbackRes);
        String summaryCargoRestPeriodPalletRes = VTSCargoRestPeriodMapper.summaryCargoRestPeriodPallet(units * 5L + 32L, units * 5L + 20L, "B2");
        notes = notes + ("/" + summaryCargoRestPeriodPalletRes);
        double reserveFuelKgCargoRestPeriodTowRes = VTSCargoRestPeriodCalc.reserveFuelKgCargoRestPeriodTow((double) units * 1.1 + 14.2, (double) units * 3.61 + 26.7, (double) units * 0.81 + 13.0);
        score += (long) reserveFuelKgCargoRestPeriodTowRes;
        long decodeCargoRestPeriodConnectRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodConnect("BELT");
        score += decodeCargoRestPeriodConnectRes;
        boolean validateCargoRestPeriodStandOkRes = VTSCargoRestPeriodValidator.validateCargoRestPeriodStandOk(units * 2L + 16L, units * 3L + 30L);
        if (validateCargoRestPeriodStandOkRes) score += 2L;
        String severityCargoRestPeriodConnectRes = VTSCargoRestPeriodAuditHook.severityCargoRestPeriodConnect("desk", 918L, 2759L);
        notes = notes + ("," + severityCargoRestPeriodConnectRes);
        long nextRunCargoRestPeriodCouponRes = VTSCargoRestPeriodSchedule.nextRunCargoRestPeriodCoupon(1898L);
        score += nextRunCargoRestPeriodCouponRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoRestPeriodSlotRes = VTSCargoRestPeriodJob.tallyBandsCargoRestPeriodSlot(new ArrayList<>(List.of(units * 7L + 16L, units * 1L + 9L, units * 4L + 31L)));
        score += tallyBandsCargoRestPeriodSlotRes.size();
        boolean checkCargoRestPeriodBagRes = VTSCargoRestPeriodValidator.checkCargoRestPeriodBag(1210L, 700L);
        if (checkCargoRestPeriodBagRes) score += 3L;
        boolean enforceCargoRestPeriodLimitRes = VTSCargoRestPeriod.enforceCargoRestPeriodLimit(28.3, 48.1, 70.5);
        if (enforceCargoRestPeriodLimitRes) score += 4L;
        long splitCargoRestPeriodChargeRes = VTSCargoRestPeriod.splitCargoRestPeriodCharge(2076L, 1148L, 2001L);
        score += splitCargoRestPeriodChargeRes;
        long nextRunCargoRestPeriodBoardingRes = VTSCargoRestPeriodSchedule.nextRunCargoRestPeriodBoarding(units * 3L + 19L);
        score += nextRunCargoRestPeriodBoardingRes;
        long penaltyCargoRestPeriodDelayRes = VTSCargoRestPeriod.penaltyCargoRestPeriodDelay(357L, 2893L);
        score += penaltyCargoRestPeriodDelayRes;
        String judgeCargoRestPeriodSectorLadderRes = VTSCargoRestPeriodPolicy.judgeCargoRestPeriodSectorLadder(189L, 2824L);
        notes = notes + ("," + judgeCargoRestPeriodSectorLadderRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoRestPeriodMileageRes = VTSCargoRestPeriodSchedule.missedRunsCargoRestPeriodMileage(559L, 976L);
        score += missedRunsCargoRestPeriodMileageRes;
        boolean reactCargoRestPeriodStandAcceptsRes = VTSCargoRestPeriodHandler.reactCargoRestPeriodStandAccepts("end", units * 5L + 3L, units * 4L + 7L);
        if (reactCargoRestPeriodStandAcceptsRes) score += 2L;
        long freeUnitCargoRestPeriodRes = VTSCargoRestPeriod.freeUnitCargoRestPeriod(units * 4L + 4L, units * 4L + 21L);
        score += freeUnitCargoRestPeriodRes;
        String gradeCargoRestPeriodDeiceTreeRes = VTSCargoRestPeriodPolicy.gradeCargoRestPeriodDeiceTree(units * 9L + 13L, units * 6L + 32L, units * 7L + 12L);
        notes = notes + ("/" + gradeCargoRestPeriodDeiceTreeRes);
        double delayCompensationCargoRestPeriodUpliftRes = VTSCargoRestPeriodCalc.delayCompensationCargoRestPeriodUplift((double) units * 2.1 + 26.1, (double) units * 0.75 + 18.0, (double) units * 1.09 + 5.5, (double) units * 0.65 + 8.1, (double) units * 3.68 + 12.9);
        score += (long) delayCompensationCargoRestPeriodUpliftRes;
        double yieldPerMileCargoRestPeriodMealRes = VTSCargoRestPeriodCalc.yieldPerMileCargoRestPeriodMeal((double) units * 2.66 + 2.0, (double) units * 1.67 + 14.3);
        score += (long) yieldPerMileCargoRestPeriodMealRes;
        long inspectCargoRestPeriodCouponMaskRes = VTSCargoRestPeriodValidator.inspectCargoRestPeriodCouponMask(units * 3L + 26L, units * 3L + 39L);
        score += inspectCargoRestPeriodCouponMaskRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoRestPeriodSlotRes = VTSCargoRestPeriodMapper.snapshotCargoRestPeriodSlot(units * 2L + 28L, "A1");
        notes = notes + ("/" + snapshotCargoRestPeriodSlotRes);
        String gradeCargoRestPeriodTowTreeRes = VTSCargoRestPeriodPolicy.gradeCargoRestPeriodTowTree(units * 9L + 35L, units * 2L + 30L, units * 6L + 24L);
        notes = notes + (";" + gradeCargoRestPeriodTowTreeRes);
        List<Long> apportionCargoRestPeriodLinesRes = VTSCargoRestPeriod.apportionCargoRestPeriodLines(1678L, new ArrayList<>(List.of(9L, 47L, 59L, 66L)));
        score += apportionCargoRestPeriodLinesRes.size();
        List<Long> tallyBandsCargoRestPeriodWeatherRes = VTSCargoRestPeriodJob.tallyBandsCargoRestPeriodWeather(new ArrayList<>(List.of(units * 6L + 17L, units * 2L + 19L, units * 4L + 37L, units * 3L + 11L, units * 5L + 20L)));
        score += tallyBandsCargoRestPeriodWeatherRes.size();
        String auditCargoRestPeriodStandRes = VTSCargoRestPeriodAuditHook.auditCargoRestPeriodStand("desk", "ops", 618L, 974L);
        notes = notes + ("|" + auditCargoRestPeriodStandRes);
        String severityCargoRestPeriodTurnRes = VTSCargoRestPeriodAuditHook.severityCargoRestPeriodTurn("ops", 393L, 1470L);
        notes = notes + ("|" + severityCargoRestPeriodTurnRes);
        long decodeCargoRestPeriodBeltRes = VTSCargoRestPeriodAdapter.decodeCargoRestPeriodBelt("TAIL");
        score += decodeCargoRestPeriodBeltRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long staggerCargoRestPeriodRes = VTSCargoRestPeriod.staggerCargoRestPeriod(339L, 2555L, 1189L);
        score += staggerCargoRestPeriodRes;
        long absorbCargoRestPeriodGalleyAmountRes = VTSCargoRestPeriodHandler.absorbCargoRestPeriodGalleyAmount("end", 2794L, 1791L);
        score += absorbCargoRestPeriodGalleyAmountRes;
        String gradeCargoRestPeriodRampRes = VTSCargoRestPeriodPolicy.gradeCargoRestPeriodRamp(1369L, 2738L, 760L);
        notes = notes + ("|" + gradeCargoRestPeriodRampRes);
        long nextOpenDayCargoRestPeriodCouponRes = VTSCargoRestPeriodSchedule.nextOpenDayCargoRestPeriodCoupon(2708L, new ArrayList<>(List.of(87L, 38L, 80L, 41L, 79L)));
        score += nextOpenDayCargoRestPeriodCouponRes;
        double crewDutyHoursCargoRestPeriodBagRes = VTSCargoRestPeriodCalc.crewDutyHoursCargoRestPeriodBag((double) units * 1.41 + 14.8, (double) units * 1.58 + 6.8, (double) units * 2.73 + 28.0);
        score += (long) crewDutyHoursCargoRestPeriodBagRes;
        long headroomCargoRestPeriodRes = VTSCargoRestPeriod.headroomCargoRestPeriod(units * 6L + 26L, units * 6L + 24L);
        score += headroomCargoRestPeriodRes;
        long envelopeSumCargoRestPeriodKioskRes = VTSCargoRestPeriodAdapter.envelopeSumCargoRestPeriodKiosk(new ArrayList<>(List.of(units * 9L + 16L, units * 2L + 4L, units * 5L + 5L)));
        score += envelopeSumCargoRestPeriodKioskRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoRestPeriodTailRes = VTSCargoRestPeriodCalc.crewDutyHoursCargoRestPeriodTail((double) units * 1.67 + 29.9, (double) units * 3.55 + 12.1, (double) units * 3.87 + 19.0);
        score += (long) crewDutyHoursCargoRestPeriodTailRes;
        long longestStreakCargoRestPeriodKioskRes = VTSCargoRestPeriodJob.longestStreakCargoRestPeriodKiosk(new ArrayList<>(List.of(46L, 33L, 21L, 46L)), 1252L);
        score += longestStreakCargoRestPeriodKioskRes;
        String encodeCargoRestPeriodSlottingRes = VTSCargoRestPeriodAdapter.encodeCargoRestPeriodSlotting(units * 7L + 17L);
        notes = notes + ("|" + encodeCargoRestPeriodSlottingRes);
        long longestStreakCargoRestPeriodPaxRes = VTSCargoRestPeriodJob.longestStreakCargoRestPeriodPax(new ArrayList<>(List.of(84L, 36L, 81L, 45L, 7L)), 1490L);
        score += longestStreakCargoRestPeriodPaxRes;
        boolean isEligibleCargoRestPeriodRes = VTSCargoRestPeriod.isEligibleCargoRestPeriod(units * 5L + 32L, units * 8L + 27L, units * 8L + 21L);
        if (isEligibleCargoRestPeriodRes) score += 7L;
        String judgeCargoRestPeriodBlockRes = VTSCargoRestPeriodPolicy.judgeCargoRestPeriodBlock(units * 8L + 40L, units * 1L + 26L, units * 7L + 11L);
        notes = notes + ("|" + judgeCargoRestPeriodBlockRes);
        long luhnCargoRestPeriodReferenceRes = VTSCargoRestPeriod.luhnCargoRestPeriodReference(264L);
        score += luhnCargoRestPeriodReferenceRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoRestPeriodLoadRes = VTSCargoRestPeriodCalc.turnBufferMinCargoRestPeriodLoad((double) units * 1.31 + 22.3, (double) units * 2.04 + 18.6, (double) units * 1.47 + 4.0, (double) units * 3.78 + 1.6);
        score += (long) turnBufferMinCargoRestPeriodLoadRes;
        double reserveFuelKgCargoRestPeriodPaxRes = VTSCargoRestPeriodCalc.reserveFuelKgCargoRestPeriodPax((double) units * 3.31 + 24.9, (double) units * 1.55 + 25.0, (double) units * 2.28 + 9.3);
        score += (long) reserveFuelKgCargoRestPeriodPaxRes;
        double reserveFuelKgCargoRestPeriodCouponRes = VTSCargoRestPeriodCalc.reserveFuelKgCargoRestPeriodCoupon((double) units * 3.56 + 19.0, (double) units * 0.7 + 19.3, (double) units * 1.05 + 2.3);
        score += (long) reserveFuelKgCargoRestPeriodCouponRes;
        long bestOfferCargoRestPeriodRes = VTSCargoRestPeriod.bestOfferCargoRestPeriod(units * 4L + 19L, units * 6L + 20L, (units % 2L) == 1L);
        score += bestOfferCargoRestPeriodRes;
        long longestStreakCargoRestPeriodRerouteRes = VTSCargoRestPeriodJob.longestStreakCargoRestPeriodReroute(new ArrayList<>(List.of(units * 6L + 38L, units * 6L + 3L, units * 4L + 22L, units * 4L + 23L)), units * 3L + 16L);
        score += longestStreakCargoRestPeriodRerouteRes;
        long reconcileCargoRestPeriodRes = VTSCargoRestPeriod.reconcileCargoRestPeriod(new ArrayList<>(List.of(65L, 73L, 37L, 70L, 83L)), new ArrayList<>(List.of(77L, 89L, 60L)), 1983L);
        score += reconcileCargoRestPeriodRes;
        String exportCargoRestPeriodCargoRes = VTSCargoRestPeriodMapper.exportCargoRestPeriodCargo(units * 2L + 20L, "B2");
        notes = notes + ("|" + exportCargoRestPeriodCargoRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoRestPeriodCrewRes = VTSCargoRestPeriodJob.sampledSumCargoRestPeriodCrew(new ArrayList<>(List.of(units * 9L + 12L, units * 1L + 3L, units * 8L + 39L, units * 1L + 23L)));
        score += sampledSumCargoRestPeriodCrewRes;
        long bandIndexCargoRestPeriodRes = VTSCargoRestPeriod.bandIndexCargoRestPeriod(1652L, new ArrayList<>(List.of(4L, 21L, 4L, 87L)));
        score += bandIndexCargoRestPeriodRes;
        long respondCargoRestPeriodHangarWeightRes = VTSCargoRestPeriodHandler.respondCargoRestPeriodHangarWeight("bag", 540L, 822L);
        score += respondCargoRestPeriodHangarWeightRes;
        String windowNowCargoRestPeriodHangarRes = VTSCargoRestPeriodSchedule.windowNowCargoRestPeriodHangar(units * 3L + 23L, units * 7L + 18L);
        notes = notes + ("/" + windowNowCargoRestPeriodHangarRes);
        String routeCargoRestPeriodUpgradeRes = VTSCargoRestPeriodPolicy.routeCargoRestPeriodUpgrade(units * 2L + 27L, units * 5L + 16L, units * 4L + 18L);
        notes = notes + (";" + routeCargoRestPeriodUpgradeRes);
        long respondCargoRestPeriodMealAmountRes = VTSCargoRestPeriodHandler.respondCargoRestPeriodMealAmount("start", 1841L, 2538L);
        score += respondCargoRestPeriodMealAmountRes;
        boolean isDueCargoRestPeriodDeiceRes = VTSCargoRestPeriodSchedule.isDueCargoRestPeriodDeice(232L, 2896L, 143L);
        if (isDueCargoRestPeriodDeiceRes) score += 3L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCargoRestPeriodGalleyRes = VTSCargoRestPeriodValidator.checkCargoRestPeriodGalley(909L, 141L);
        if (checkCargoRestPeriodGalleyRes) score += 8L;
        long scoreCargoRestPeriodRes = VTSCargoRestPeriod.scoreCargoRestPeriod(763L, 837L, 1255L, false);
        score += scoreCargoRestPeriodRes;
        long bucketCargoRestPeriodRes = VTSCargoRestPeriod.bucketCargoRestPeriod(2880L, 2761L);
        score += bucketCargoRestPeriodRes;
        long nextRunCargoRestPeriodGalleyRes = VTSCargoRestPeriodSchedule.nextRunCargoRestPeriodGalley(units * 8L + 36L);
        score += nextRunCargoRestPeriodGalleyRes;
        String trailCargoRestPeriodRes = VTSCargoRestPeriod.trailCargoRestPeriod(caseId + "-d", caseId + "-c", units * 7L + 3L, units * 2L + 22L);
        notes = notes + ("|" + trailCargoRestPeriodRes);
        boolean screenCargoRestPeriodMealOkRes = VTSCargoRestPeriodValidator.screenCargoRestPeriodMealOk(1278L, 1701L);
        if (screenCargoRestPeriodMealOkRes) score += 8L;
        String routeCargoRestPeriodSlottingLadderRes = VTSCargoRestPeriodPolicy.routeCargoRestPeriodSlottingLadder(1004L, 2638L);
        notes = notes + ("," + routeCargoRestPeriodSlottingLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCargoRestPeriodBoardingRes = VTSCargoRestPeriodJob.tallyBandsCargoRestPeriodBoarding(new ArrayList<>(List.of(units * 5L + 12L, units * 7L + 37L, units * 7L + 22L)));
        score += tallyBandsCargoRestPeriodBoardingRes.size();
        long checkDigitCargoRestPeriodRes = VTSCargoRestPeriod.checkDigitCargoRestPeriod(units * 9L + 37L);
        score += checkDigitCargoRestPeriodRes;
        boolean absorbCargoRestPeriodGateAcceptsRes = VTSCargoRestPeriodHandler.absorbCargoRestPeriodGateAccepts("pushback", 2255L, 684L);
        if (absorbCargoRestPeriodGateAcceptsRes) score += 8L;
        long excessCargoRestPeriodGalleyRes = VTSCargoRestPeriodJob.excessCargoRestPeriodGalley(new ArrayList<>(List.of(units * 6L + 8L, units * 5L + 27L, units * 1L + 28L)), units * 1L + 16L);
        score += excessCargoRestPeriodGalleyRes;
        long nearestCargoRestPeriodPointRes = VTSCargoRestPeriod.nearestCargoRestPeriodPoint(2220L, new ArrayList<>(List.of(58L, 50L, 29L)));
        score += nearestCargoRestPeriodPointRes;
        String stateOfServiceCargoRestPeriodRes = VTSCargoRestPeriod.stateOfServiceCargoRestPeriod(units * 9L + 7L, units * 9L + 34L);
        notes = notes + ("|" + stateOfServiceCargoRestPeriodRes);
        String validateCargoRestPeriodLoungeNotesRes = VTSCargoRestPeriodValidator.validateCargoRestPeriodLoungeNotes(1000L, 1576L);
        notes = notes + ("/" + validateCargoRestPeriodLoungeNotesRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoRestPeriod review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoRestPeriodDispatchRes = VTSCargoRestPeriodMapper.exportCargoRestPeriodDispatch(units * 6L + 32L, units * 5L + 26L, "B2");
        notes = notes + ("," + exportCargoRestPeriodDispatchRes);
        double turnBufferMinCargoRestPeriodBlockRes = VTSCargoRestPeriodCalc.turnBufferMinCargoRestPeriodBlock((double) units * 1.36 + 24.5, (double) units * 1.55 + 2.3, (double) units * 3.86 + 20.5, (double) units * 3.77 + 4.5);
        score += (long) turnBufferMinCargoRestPeriodBlockRes;
        long spreadOfCargoRestPeriodTaxiRes = VTSCargoRestPeriodJob.spreadOfCargoRestPeriodTaxi(new ArrayList<>(List.of(units * 1L + 3L, units * 8L + 36L, units * 1L + 25L, units * 3L + 11L)));
        score += spreadOfCargoRestPeriodTaxiRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoRestPeriod(String caseId, long units) {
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
