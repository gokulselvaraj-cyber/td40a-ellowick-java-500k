package com.vantersea.turnaroundcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoGroundVehicle: runs every rule and layer of the entity in steps. */
public final class VTSCargoGroundVehicleReview {
    private VTSCargoGroundVehicleReview() {}

    // CargoGroundVehicle review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoGroundVehicleRadarErrorsRes = VTSCargoGroundVehicleValidator.inspectCargoGroundVehicleRadarErrors(1609L, 1687L);
        score += inspectCargoGroundVehicleRadarErrorsRes;
        String windowNowCargoGroundVehicleLoungeRes = VTSCargoGroundVehicleSchedule.windowNowCargoGroundVehicleLounge(units * 8L + 13L, units * 3L + 38L);
        notes = notes + ("/" + windowNowCargoGroundVehicleLoungeRes);
        String encodeCargoGroundVehicleCrewRes = VTSCargoGroundVehicleAdapter.encodeCargoGroundVehicleCrew(units * 8L + 30L);
        notes = notes + ("," + encodeCargoGroundVehicleCrewRes);
        long nextOpenDayCargoGroundVehicleUpgradeRes = VTSCargoGroundVehicleSchedule.nextOpenDayCargoGroundVehicleUpgrade(units * 8L + 25L, new ArrayList<>(List.of(units * 7L + 9L, units * 6L + 6L, units * 9L + 24L, units * 9L + 22L, units * 4L + 24L)));
        score += nextOpenDayCargoGroundVehicleUpgradeRes;
        String stampCargoGroundVehicleRerouteRes = VTSCargoGroundVehicleAuditHook.stampCargoGroundVehicleReroute(caseId + "-a", caseId + "-c", units * 6L + 33L, units * 8L + 4L);
        notes = notes + ("," + stampCargoGroundVehicleRerouteRes);
        double takeoffMassKgCargoGroundVehicleDispatchRes = VTSCargoGroundVehicleCalc.takeoffMassKgCargoGroundVehicleDispatch((double) units * 3.17 + 11.5, (double) units * 2.09 + 10.0, (double) units * 0.6 + 14.6, (double) units * 3.86 + 18.3);
        score += (long) takeoffMassKgCargoGroundVehicleDispatchRes;
        String checkpointCargoGroundVehicleBlockRes = VTSCargoGroundVehicleAuditHook.checkpointCargoGroundVehicleBlock("batch", 2666L);
        notes = notes + ("," + checkpointCargoGroundVehicleBlockRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCargoGroundVehicleRes = VTSCargoGroundVehicle.unmatchedCargoGroundVehicle(new ArrayList<>(List.of(units * 8L + 6L, units * 6L + 40L, units * 3L + 26L, units * 3L + 40L, units * 5L + 33L)), new ArrayList<>(List.of(units * 2L + 2L, units * 7L + 33L, units * 2L + 22L, units * 6L + 27L, units * 2L + 4L)), units * 4L + 24L);
        score += unmatchedCargoGroundVehicleRes;
        List<Long> tallyBandsCargoGroundVehicleCouponRes = VTSCargoGroundVehicleJob.tallyBandsCargoGroundVehicleCoupon(new ArrayList<>(List.of(units * 9L + 18L, units * 9L + 14L, units * 8L + 37L, units * 3L + 23L, units * 2L + 22L)));
        score += tallyBandsCargoGroundVehicleCouponRes.size();
        String decideCargoGroundVehicleRerouteScoreRes = VTSCargoGroundVehiclePolicy.decideCargoGroundVehicleRerouteScore(units * 4L + 12L, units * 1L + 40L, units * 2L + 8L);
        notes = notes + ("|" + decideCargoGroundVehicleRerouteScoreRes);
        long batchCountCargoGroundVehicleWeatherRes = VTSCargoGroundVehicleJob.batchCountCargoGroundVehicleWeather(new ArrayList<>(List.of(89L, 21L, 80L)), 970L);
        score += batchCountCargoGroundVehicleWeatherRes;
        double yieldPerMileCargoGroundVehicleCrewRes = VTSCargoGroundVehicleCalc.yieldPerMileCargoGroundVehicleCrew((double) units * 0.9 + 2.4, (double) units * 3.95 + 3.1);
        score += (long) yieldPerMileCargoGroundVehicleCrewRes;
        long missedRunsCargoGroundVehicleTurnRes = VTSCargoGroundVehicleSchedule.missedRunsCargoGroundVehicleTurn(1259L, 1720L);
        score += missedRunsCargoGroundVehicleTurnRes;
        double crewDutyHoursCargoGroundVehicleLoungeRes = VTSCargoGroundVehicleCalc.crewDutyHoursCargoGroundVehicleLounge((double) units * 2.32 + 25.3, (double) units * 2.53 + 11.6, (double) units * 2.69 + 1.2);
        score += (long) crewDutyHoursCargoGroundVehicleLoungeRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long bandIndexCargoGroundVehicleRes = VTSCargoGroundVehicle.bandIndexCargoGroundVehicle(units * 6L + 24L, new ArrayList<>(List.of(units * 4L + 37L, units * 1L + 20L, units * 5L + 33L, units * 8L + 40L, units * 7L + 5L)));
        score += bandIndexCargoGroundVehicleRes;
        long missedRunsCargoGroundVehicleDeiceRes = VTSCargoGroundVehicleSchedule.missedRunsCargoGroundVehicleDeice(2794L, 1478L);
        score += missedRunsCargoGroundVehicleDeiceRes;
        long sampledSumCargoGroundVehicleLoungeRes = VTSCargoGroundVehicleJob.sampledSumCargoGroundVehicleLounge(new ArrayList<>(List.of(units * 4L + 25L, units * 1L + 7L, units * 4L + 1L)));
        score += sampledSumCargoGroundVehicleLoungeRes;
        long nextRunCargoGroundVehicleTurnRes = VTSCargoGroundVehicleSchedule.nextRunCargoGroundVehicleTurn(units * 1L + 7L);
        score += nextRunCargoGroundVehicleTurnRes;
        String slotForCargoGroundVehicleRes = VTSCargoGroundVehicle.slotForCargoGroundVehicle(1032L, 2L);
        notes = notes + ("," + slotForCargoGroundVehicleRes);
        long reactCargoGroundVehicleKioskWeightRes = VTSCargoGroundVehicleHandler.reactCargoGroundVehicleKioskWeight("release", units * 2L + 5L, units * 1L + 7L);
        score += reactCargoGroundVehicleKioskWeightRes;
        String vetCargoGroundVehiclePaxVerdictRes = VTSCargoGroundVehicleValidator.vetCargoGroundVehiclePaxVerdict(units * 2L + 10L, units * 2L + 40L);
        notes = notes + ("|" + vetCargoGroundVehiclePaxVerdictRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCargoGroundVehiclePushbackMaskRes = VTSCargoGroundVehicleValidator.validateCargoGroundVehiclePushbackMask(2542L, 237L);
        score += validateCargoGroundVehiclePushbackMaskRes;
        String wrapCargoGroundVehicleKioskRes = VTSCargoGroundVehicleAdapter.wrapCargoGroundVehicleKiosk("PUSHBACK", units * 6L + 37L);
        notes = notes + ("/" + wrapCargoGroundVehicleKioskRes);
        String validateCargoGroundVehiclePaxVerdictRes = VTSCargoGroundVehicleValidator.validateCargoGroundVehiclePaxVerdict(units * 4L + 18L, units * 4L + 39L);
        notes = notes + (";" + validateCargoGroundVehiclePaxVerdictRes);
        long ageCargoGroundVehicleRes = VTSCargoGroundVehicle.ageCargoGroundVehicle(550L, 301L);
        score += ageCargoGroundVehicleRes;
        long nextRunCargoGroundVehicleSlotRes = VTSCargoGroundVehicleSchedule.nextRunCargoGroundVehicleSlot(units * 5L + 20L);
        score += nextRunCargoGroundVehicleSlotRes;
        double reserveFuelKgCargoGroundVehicleWeatherRes = VTSCargoGroundVehicleCalc.reserveFuelKgCargoGroundVehicleWeather((double) units * 2.07 + 25.6, (double) units * 3.03 + 5.5, (double) units * 2.12 + 11.1);
        score += (long) reserveFuelKgCargoGroundVehicleWeatherRes;
        double delayCompensationCargoGroundVehiclePalletRes = VTSCargoGroundVehicleCalc.delayCompensationCargoGroundVehiclePallet((double) units * 2.88 + 28.8, (double) units * 2.5 + 27.0, (double) units * 3.4 + 28.8, (double) units * 3.38 + 20.3, (double) units * 0.51 + 11.4);
        score += (long) delayCompensationCargoGroundVehiclePalletRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoGroundVehicleRampWeightRes = VTSCargoGroundVehicleHandler.receiveCargoGroundVehicleRampWeight("unknown", units * 2L + 14L, units * 2L + 4L);
        score += receiveCargoGroundVehicleRampWeightRes;
        String labelCargoGroundVehicleGalleyRes = VTSCargoGroundVehicleMapper.labelCargoGroundVehicleGalley(units * 5L + 14L, "");
        notes = notes + ("," + labelCargoGroundVehicleGalleyRes);
        String handleCargoGroundVehicleBlockRes = VTSCargoGroundVehicleHandler.handleCargoGroundVehicleBlock("lounge", units * 4L + 36L);
        notes = notes + ("|" + handleCargoGroundVehicleBlockRes);
        long carryOverCargoGroundVehicleRes = VTSCargoGroundVehicle.carryOverCargoGroundVehicle(1936L, 2728L, 397L);
        score += carryOverCargoGroundVehicleRes;
        String screenCargoGroundVehicleSlotVerdictRes = VTSCargoGroundVehicleValidator.screenCargoGroundVehicleSlotVerdict(units * 8L + 28L, units * 8L + 2L);
        notes = notes + ("/" + screenCargoGroundVehicleSlotVerdictRes);
        String judgeCargoGroundVehicleApronRes = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehicleApron(2639L, 567L, 2090L);
        notes = notes + ("|" + judgeCargoGroundVehicleApronRes);
        String labelCargoGroundVehicleLoadRes = VTSCargoGroundVehicleMapper.labelCargoGroundVehicleLoad(units * 3L + 20L, "B2");
        notes = notes + ("|" + labelCargoGroundVehicleLoadRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoGroundVehicleHangarRes = VTSCargoGroundVehicleAdapter.negotiateCargoGroundVehicleHangar(33L, "BUSY");
        notes = notes + (";" + negotiateCargoGroundVehicleHangarRes);
        double bagExcessFeeCargoGroundVehicleGalleyRes = VTSCargoGroundVehicleCalc.bagExcessFeeCargoGroundVehicleGalley((double) units * 1.38 + 27.5, (double) units * 1.47 + 12.8, (double) units * 1.16 + 21.5, (double) units * 2.4 + 13.7);
        score += (long) bagExcessFeeCargoGroundVehicleGalleyRes;
        String inspectCargoGroundVehicleHoldNotesRes = VTSCargoGroundVehicleValidator.inspectCargoGroundVehicleHoldNotes(units * 2L + 7L, units * 1L + 8L);
        notes = notes + (";" + inspectCargoGroundVehicleHoldNotesRes);
        long routeApprovalCargoGroundVehicleRes = VTSCargoGroundVehicle.routeApprovalCargoGroundVehicle(units * 2L + 22L, units * 8L + 5L);
        score += routeApprovalCargoGroundVehicleRes;
        String viewCargoGroundVehicleBeltRes = VTSCargoGroundVehicleMapper.viewCargoGroundVehicleBelt(units * 8L + 8L, "B2");
        notes = notes + ("|" + viewCargoGroundVehicleBeltRes);
        long pointsLoadingCargoGroundVehicleRes = VTSCargoGroundVehicle.pointsLoadingCargoGroundVehicle(2138L, 86L);
        score += pointsLoadingCargoGroundVehicleRes;
        String judgeCargoGroundVehicleSlottingMemberRes = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehicleSlottingMember(1519L, 1124L, false);
        notes = notes + ("," + judgeCargoGroundVehicleSlottingMemberRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoGroundVehicleGateRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehicleGate(new ArrayList<>(List.of(units * 2L + 36L, units * 1L + 19L, units * 2L + 22L, units * 7L + 25L)));
        score += envelopeSumCargoGroundVehicleGateRes;
        List<Long> chunkByLoadCargoGroundVehicleHangarLoadRes = VTSCargoGroundVehicleJob.chunkByLoadCargoGroundVehicleHangarLoad(new ArrayList<>(List.of(90L, 3L, 89L, 67L, 53L)), 713L);
        score += chunkByLoadCargoGroundVehicleHangarLoadRes.size();
        boolean screenCargoGroundVehicleCouponOkRes = VTSCargoGroundVehicleValidator.screenCargoGroundVehicleCouponOk(1803L, 2817L);
        if (screenCargoGroundVehicleCouponOkRes) score += 8L;
        String negotiateCargoGroundVehicleTailRes = VTSCargoGroundVehicleAdapter.negotiateCargoGroundVehicleTail(1742L, "MEAL");
        notes = notes + ("|" + negotiateCargoGroundVehicleTailRes);
        boolean inspectCargoGroundVehiclePalletRes = VTSCargoGroundVehicleValidator.inspectCargoGroundVehiclePallet(88L, 2762L);
        if (inspectCargoGroundVehiclePalletRes) score += 9L;
        long headroomCargoGroundVehicleRes = VTSCargoGroundVehicle.headroomCargoGroundVehicle(1946L, 2187L);
        score += headroomCargoGroundVehicleRes;
        String judgeCargoGroundVehicleMileageLadderRes = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehicleMileageLadder(2273L, 1097L);
        notes = notes + ("," + judgeCargoGroundVehicleMileageLadderRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoGroundVehicleLoadRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehicleLoad(new ArrayList<>(List.of(units * 5L + 25L, units * 7L + 17L, units * 7L + 15L, units * 5L + 21L)));
        score += envelopeSumCargoGroundVehicleLoadRes;
        String summaryCargoGroundVehicleWeatherRes = VTSCargoGroundVehicleMapper.summaryCargoGroundVehicleWeather(units * 8L + 28L, "B2");
        notes = notes + (";" + summaryCargoGroundVehicleWeatherRes);
        long ladderCargoGroundVehicleChargeRes = VTSCargoGroundVehicle.ladderCargoGroundVehicleCharge(units * 3L + 10L, units * 6L + 5L);
        score += ladderCargoGroundVehicleChargeRes;
        long roundedPriceCargoGroundVehicleRes = VTSCargoGroundVehicle.roundedPriceCargoGroundVehicle(units * 7L + 1L, units * 7L + 28L, (units % 2L) == 0L);
        score += roundedPriceCargoGroundVehicleRes;
        String judgeCargoGroundVehiclePushbackScoreRes = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehiclePushbackScore(1636L, 1297L, 311L);
        notes = notes + ("/" + judgeCargoGroundVehiclePushbackScoreRes);
        long prorateCargoGroundVehicleDaysRes = VTSCargoGroundVehicle.prorateCargoGroundVehicleDays(units * 3L + 33L, units * 9L + 30L, units * 5L + 12L);
        score += prorateCargoGroundVehicleDaysRes;
        long respondCargoGroundVehicleUpliftAmountRes = VTSCargoGroundVehicleHandler.respondCargoGroundVehicleUpliftAmount("unknown", 2409L, 1128L);
        score += respondCargoGroundVehicleUpliftAmountRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoGroundVehicleWeatherRes = VTSCargoGroundVehicleJob.chunkByLoadCargoGroundVehicleWeather(new ArrayList<>(List.of(90L, 82L, 38L, 67L, 57L)), 2145L);
        score += chunkByLoadCargoGroundVehicleWeatherRes.size();
        long luhnCargoGroundVehicleReferenceRes = VTSCargoGroundVehicle.luhnCargoGroundVehicleReference(units * 2L + 13L);
        score += luhnCargoGroundVehicleReferenceRes;
        long sampledSumCargoGroundVehicleRadarRes = VTSCargoGroundVehicleJob.sampledSumCargoGroundVehicleRadar(new ArrayList<>(List.of(units * 7L + 14L, units * 9L + 25L, units * 2L + 17L)));
        score += sampledSumCargoGroundVehicleRadarRes;
        String wrapCargoGroundVehicleGateRes = VTSCargoGroundVehicleAdapter.wrapCargoGroundVehicleGate("CABIN", units * 3L + 18L);
        notes = notes + (";" + wrapCargoGroundVehicleGateRes);
        double delayCompensationCargoGroundVehicleSlotRes = VTSCargoGroundVehicleCalc.delayCompensationCargoGroundVehicleSlot((double) units * 1.95 + 19.1, (double) units * 2.05 + 29.8, (double) units * 3.51 + 24.7, (double) units * 0.62 + 17.2, (double) units * 1.14 + 9.2);
        score += (long) delayCompensationCargoGroundVehicleSlotRes;
        long sampledSumCargoGroundVehicleUpgradeRes = VTSCargoGroundVehicleJob.sampledSumCargoGroundVehicleUpgrade(new ArrayList<>(List.of(units * 6L + 26L, units * 9L + 6L, units * 6L + 7L, units * 7L + 6L, units * 8L + 14L)));
        score += sampledSumCargoGroundVehicleUpgradeRes;
        String auditCargoGroundVehicleRes = VTSCargoGroundVehicle.auditCargoGroundVehicle(caseId + "-a", caseId + "-d", units * 5L + 16L, units * 4L + 15L);
        notes = notes + ("/" + auditCargoGroundVehicleRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoGroundVehicleMileageRes = VTSCargoGroundVehicleAdapter.negotiateCargoGroundVehicleMileage(1717L, "HANGAR");
        notes = notes + ("/" + negotiateCargoGroundVehicleMileageRes);
        String viewCargoGroundVehicleSlottingRes = VTSCargoGroundVehicleMapper.viewCargoGroundVehicleSlotting(units * 4L + 27L, "B2");
        notes = notes + (";" + viewCargoGroundVehicleSlottingRes);
        long collapseRepeatsCargoGroundVehicleBeltRes = VTSCargoGroundVehicleJob.collapseRepeatsCargoGroundVehicleBelt(new ArrayList<>(List.of(units * 3L + 8L, units * 3L + 5L, units * 6L + 25L, units * 2L + 25L)));
        score += collapseRepeatsCargoGroundVehicleBeltRes;
        long envelopeSumCargoGroundVehicleCouponRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehicleCoupon(new ArrayList<>(List.of(units * 6L + 15L, units * 4L + 32L, units * 4L + 21L, units * 8L + 10L)));
        score += envelopeSumCargoGroundVehicleCouponRes;
        String labelCargoGroundVehicleRampRes = VTSCargoGroundVehicleMapper.labelCargoGroundVehicleRamp("A1", units * 8L + 30L);
        notes = notes + ("," + labelCargoGroundVehicleRampRes);
        boolean vetCargoGroundVehicleDispatchOkRes = VTSCargoGroundVehicleValidator.vetCargoGroundVehicleDispatchOk(178L, 644L);
        if (vetCargoGroundVehicleDispatchOkRes) score += 3L;
        String trailCargoGroundVehicleDispatchRes = VTSCargoGroundVehicleAuditHook.trailCargoGroundVehicleDispatch("ops", "ops", 1833L, 203L);
        notes = notes + ("|" + trailCargoGroundVehicleDispatchRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationCargoGroundVehicleRes = VTSCargoGroundVehicle.rationCargoGroundVehicle(new ArrayList<>(List.of(17L, 24L, 17L, 59L, 87L)), 1839L);
        score += rationCargoGroundVehicleRes.size();
        boolean validateCargoGroundVehicleTailOkRes = VTSCargoGroundVehicleValidator.validateCargoGroundVehicleTailOk(units * 2L + 38L, units * 1L + 21L);
        if (validateCargoGroundVehicleTailOkRes) score += 9L;
        long nearestCargoGroundVehiclePointRes = VTSCargoGroundVehicle.nearestCargoGroundVehiclePoint(308L, new ArrayList<>(List.of(73L, 87L, 70L)));
        score += nearestCargoGroundVehiclePointRes;
        long apportionCargoGroundVehicleRes = VTSCargoGroundVehicle.apportionCargoGroundVehicle(816L, 2584L, 2794L);
        score += apportionCargoGroundVehicleRes;
        long absorbCargoGroundVehicleTurnAmountRes = VTSCargoGroundVehicleHandler.absorbCargoGroundVehicleTurnAmount("assign", units * 9L + 24L, units * 5L + 40L);
        score += absorbCargoGroundVehicleTurnAmountRes;
        long decodeCargoGroundVehicleBagRes = VTSCargoGroundVehicleAdapter.decodeCargoGroundVehicleBag("FUEL");
        score += decodeCargoGroundVehicleBagRes;
        String decideCargoGroundVehicleApronRes = VTSCargoGroundVehiclePolicy.decideCargoGroundVehicleApron(1756L, 1222L, 424L);
        notes = notes + ("," + decideCargoGroundVehicleApronRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCargoGroundVehicleFuelMaskRes = VTSCargoGroundVehicleValidator.checkCargoGroundVehicleFuelMask(units * 7L + 23L, units * 9L + 15L);
        score += checkCargoGroundVehicleFuelMaskRes;
        long collapseRepeatsCargoGroundVehicleSlotRes = VTSCargoGroundVehicleJob.collapseRepeatsCargoGroundVehicleSlot(new ArrayList<>(List.of(24L, 33L, 77L, 65L)));
        score += collapseRepeatsCargoGroundVehicleSlotRes;
        long parityCargoGroundVehicleRes = VTSCargoGroundVehicle.parityCargoGroundVehicle(units * 9L + 16L);
        score += parityCargoGroundVehicleRes;
        long bucketCargoGroundVehicleRes = VTSCargoGroundVehicle.bucketCargoGroundVehicle(2866L, 1881L);
        score += bucketCargoGroundVehicleRes;
        long trendCargoGroundVehicleOutlookRes = VTSCargoGroundVehicle.trendCargoGroundVehicleOutlook(new ArrayList<>(List.of(27L, 25L, 65L, 58L)), 2341L);
        score += trendCargoGroundVehicleOutlookRes;
        String auditCargoGroundVehicleGateRes = VTSCargoGroundVehicleAuditHook.auditCargoGroundVehicleGate("batch", "desk", 1400L, 1692L);
        notes = notes + (";" + auditCargoGroundVehicleGateRes);
        List<Long> tallyBandsCargoGroundVehicleTowRes = VTSCargoGroundVehicleJob.tallyBandsCargoGroundVehicleTow(new ArrayList<>(List.of(units * 1L + 22L, units * 3L + 32L, units * 5L + 3L)));
        score += tallyBandsCargoGroundVehicleTowRes.size();
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoGroundVehicleMealRes = VTSCargoGroundVehicleCalc.reserveFuelKgCargoGroundVehicleMeal((double) units * 1.56 + 20.4, (double) units * 1.75 + 2.8, (double) units * 3.17 + 6.9);
        score += (long) reserveFuelKgCargoGroundVehicleMealRes;
        String reactCargoGroundVehicleCrewRes = VTSCargoGroundVehicleHandler.reactCargoGroundVehicleCrew("bag", units * 8L + 29L);
        notes = notes + (";" + reactCargoGroundVehicleCrewRes);
        String routeCargoGroundVehicleTaxiScoreRes = VTSCargoGroundVehiclePolicy.routeCargoGroundVehicleTaxiScore(582L, 553L, 957L);
        notes = notes + (";" + routeCargoGroundVehicleTaxiScoreRes);
        double turnBufferMinCargoGroundVehicleRampRes = VTSCargoGroundVehicleCalc.turnBufferMinCargoGroundVehicleRamp((double) units * 3.36 + 11.5, (double) units * 3.17 + 26.9, (double) units * 0.6 + 26.3, (double) units * 1.84 + 23.3);
        score += (long) turnBufferMinCargoGroundVehicleRampRes;
        long batchCountCargoGroundVehicleBeltRes = VTSCargoGroundVehicleJob.batchCountCargoGroundVehicleBelt(new ArrayList<>(List.of(53L, 39L, 89L)), 2706L);
        score += batchCountCargoGroundVehicleBeltRes;
        String stampCargoGroundVehicleMileageRes = VTSCargoGroundVehicleAuditHook.stampCargoGroundVehicleMileage(caseId + "-a", caseId + "-d", units * 1L + 34L, units * 3L + 2L);
        notes = notes + ("," + stampCargoGroundVehicleMileageRes);
        long overflowCostCargoGroundVehicleRes = VTSCargoGroundVehicle.overflowCostCargoGroundVehicle(units * 2L + 14L, units * 6L + 35L);
        score += overflowCostCargoGroundVehicleRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoGroundVehicleRadarRes = VTSCargoGroundVehiclePolicy.decideCargoGroundVehicleRadar(1851L, 2630L, 991L);
        notes = notes + (";" + decideCargoGroundVehicleRadarRes);
        long netDifferenceCargoGroundVehicleRes = VTSCargoGroundVehicle.netDifferenceCargoGroundVehicle(new ArrayList<>(List.of(60L, 73L, 62L, 71L, 75L)), new ArrayList<>(List.of(66L, 72L, 25L, 71L, 52L)), 761L);
        score += netDifferenceCargoGroundVehicleRes;
        long steppedPenaltyCargoGroundVehicleRes = VTSCargoGroundVehicle.steppedPenaltyCargoGroundVehicle(1093L, 560L);
        score += steppedPenaltyCargoGroundVehicleRes;
        long checkCargoGroundVehicleDispatchErrorsRes = VTSCargoGroundVehicleValidator.checkCargoGroundVehicleDispatchErrors(units * 6L + 16L, units * 7L + 24L);
        score += checkCargoGroundVehicleDispatchErrorsRes;
        long sampledSumCargoGroundVehicleSlotRes = VTSCargoGroundVehicleJob.sampledSumCargoGroundVehicleSlot(new ArrayList<>(List.of(units * 2L + 34L, units * 8L + 37L, units * 3L + 28L, units * 9L + 11L)));
        score += sampledSumCargoGroundVehicleSlotRes;
        String decideCargoGroundVehicleDeiceScoreRes = VTSCargoGroundVehiclePolicy.decideCargoGroundVehicleDeiceScore(1107L, 2008L, 2642L);
        notes = notes + ("/" + decideCargoGroundVehicleDeiceScoreRes);
        double bagExcessFeeCargoGroundVehicleRampRes = VTSCargoGroundVehicleCalc.bagExcessFeeCargoGroundVehicleRamp((double) units * 0.71 + 21.1, (double) units * 3.73 + 23.6, (double) units * 3.94 + 22.8, (double) units * 1.84 + 5.6);
        score += (long) bagExcessFeeCargoGroundVehicleRampRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCargoGroundVehicleCargoRes = VTSCargoGroundVehicleCalc.yieldPerMileCargoGroundVehicleCargo((double) units * 2.65 + 15.3, (double) units * 1.44 + 29.6);
        score += (long) yieldPerMileCargoGroundVehicleCargoRes;
        String hysteresisCargoGroundVehicleRes = VTSCargoGroundVehicle.hysteresisCargoGroundVehicle(2161L, "desk");
        notes = notes + ("," + hysteresisCargoGroundVehicleRes);
        boolean reactCargoGroundVehicleSlottingAcceptsRes = VTSCargoGroundVehicleHandler.reactCargoGroundVehicleSlottingAccepts("release", units * 6L + 19L, units * 2L + 11L);
        if (reactCargoGroundVehicleSlottingAcceptsRes) score += 8L;
        String summaryCargoGroundVehicleGateRes = VTSCargoGroundVehicleMapper.summaryCargoGroundVehicleGate("B2", units * 4L + 34L);
        notes = notes + ("," + summaryCargoGroundVehicleGateRes);
        long sampledSumCargoGroundVehicleFareRes = VTSCargoGroundVehicleJob.sampledSumCargoGroundVehicleFare(new ArrayList<>(List.of(70L, 87L, 73L, 29L, 77L)));
        score += sampledSumCargoGroundVehicleFareRes;
        String severityCargoGroundVehicleUpgradeRes = VTSCargoGroundVehicleAuditHook.severityCargoGroundVehicleUpgrade("batch", 1330L, 2084L);
        notes = notes + ("," + severityCargoGroundVehicleUpgradeRes);
        boolean isEligibleCargoGroundVehicleRes = VTSCargoGroundVehicle.isEligibleCargoGroundVehicle(2803L, 397L, 1347L);
        if (isEligibleCargoGroundVehicleRes) score += 5L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoGroundVehiclePaxRes = VTSCargoGroundVehicleSchedule.isDueCargoGroundVehiclePax(units * 1L + 14L, units * 4L + 29L, units * 1L + 40L);
        if (isDueCargoGroundVehiclePaxRes) score += 7L;
        String respondCargoGroundVehicleWeatherStrictRes = VTSCargoGroundVehicleHandler.respondCargoGroundVehicleWeatherStrict("repair", 774L, 30L);
        notes = notes + ("," + respondCargoGroundVehicleWeatherStrictRes);
        long validateCargoGroundVehicleRerouteMaskRes = VTSCargoGroundVehicleValidator.validateCargoGroundVehicleRerouteMask(1566L, 1782L);
        score += validateCargoGroundVehicleRerouteMaskRes;
        long fairShareCargoGroundVehicleRes = VTSCargoGroundVehicle.fairShareCargoGroundVehicle(2905L, 2613L);
        score += fairShareCargoGroundVehicleRes;
        long envelopeSumCargoGroundVehiclePaxRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehiclePax(new ArrayList<>(List.of(54L, 46L, 40L, 14L)));
        score += envelopeSumCargoGroundVehiclePaxRes;
        long decodeCargoGroundVehicleDispatchRes = VTSCargoGroundVehicleAdapter.decodeCargoGroundVehicleDispatch("TURN");
        score += decodeCargoGroundVehicleDispatchRes;
        String exportCargoGroundVehicleRampRes = VTSCargoGroundVehicleMapper.exportCargoGroundVehicleRamp("A1", units * 6L + 26L);
        notes = notes + ("," + exportCargoGroundVehicleRampRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoGroundVehicleGateRes = VTSCargoGroundVehicleJob.excessCargoGroundVehicleGate(new ArrayList<>(List.of(51L, 83L, 57L, 38L)), 909L);
        score += excessCargoGroundVehicleGateRes;
        long priceCargoGroundVehicleApronFactorRes = VTSCargoGroundVehicle.priceCargoGroundVehicleApronFactor(2737L);
        score += priceCargoGroundVehicleApronFactorRes;
        String routeCargoGroundVehicleHangarMemberRes = VTSCargoGroundVehiclePolicy.routeCargoGroundVehicleHangarMember(240L, 2817L, true);
        notes = notes + ("|" + routeCargoGroundVehicleHangarMemberRes);
        long quoteCargoGroundVehicleMealRateRes = VTSCargoGroundVehicle.quoteCargoGroundVehicleMealRate(units * 8L + 24L);
        score += quoteCargoGroundVehicleMealRateRes;
        long batchCountCargoGroundVehicleRerouteRes = VTSCargoGroundVehicleJob.batchCountCargoGroundVehicleReroute(new ArrayList<>(List.of(13L, 25L, 25L, 3L)), 2152L);
        score += batchCountCargoGroundVehicleRerouteRes;
        List<Long> chunkByLoadCargoGroundVehicleHangarRes = VTSCargoGroundVehicleJob.chunkByLoadCargoGroundVehicleHangar(new ArrayList<>(List.of(78L, 37L, 16L)), 17L);
        score += chunkByLoadCargoGroundVehicleHangarRes.size();
        long steadyBandCargoGroundVehicleRes = VTSCargoGroundVehicle.steadyBandCargoGroundVehicle(units * 4L + 9L, units * 5L + 25L);
        score += steadyBandCargoGroundVehicleRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoGroundVehicleTaxiRes = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehicleTaxi(1663L, 741L, 1845L);
        notes = notes + ("|" + judgeCargoGroundVehicleTaxiRes);
        String gradeCargoGroundVehicleBeltScoreRes = VTSCargoGroundVehiclePolicy.gradeCargoGroundVehicleBeltScore(units * 9L + 14L, units * 9L + 26L, units * 4L + 27L);
        notes = notes + ("/" + gradeCargoGroundVehicleBeltScoreRes);
        double takeoffMassKgCargoGroundVehicleLoungeRes = VTSCargoGroundVehicleCalc.takeoffMassKgCargoGroundVehicleLounge((double) units * 2.04 + 8.0, (double) units * 2.25 + 16.8, (double) units * 3.62 + 21.1, (double) units * 0.59 + 10.9);
        score += (long) takeoffMassKgCargoGroundVehicleLoungeRes;
        long staggerCargoGroundVehicleRes = VTSCargoGroundVehicle.staggerCargoGroundVehicle(2708L, 437L, 1455L);
        score += staggerCargoGroundVehicleRes;
        long spreadOfCargoGroundVehicleUpliftRes = VTSCargoGroundVehicleJob.spreadOfCargoGroundVehicleUplift(new ArrayList<>(List.of(units * 4L + 40L, units * 6L + 26L, units * 3L + 11L, units * 9L + 36L, units * 8L + 4L)));
        score += spreadOfCargoGroundVehicleUpliftRes;
        double ancillaryShareCargoGroundVehiclePaxRes = VTSCargoGroundVehicleCalc.ancillaryShareCargoGroundVehiclePax((double) units * 3.73 + 27.2, (double) units * 3.46 + 15.6);
        score += (long) ancillaryShareCargoGroundVehiclePaxRes;
        boolean checkWindowCargoGroundVehicleRes = VTSCargoGroundVehicle.checkWindowCargoGroundVehicle(1101L, 1551L, 2811L);
        if (checkWindowCargoGroundVehicleRes) score += 3L;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoGroundVehicleLoadRes = VTSCargoGroundVehicle.classifyCargoGroundVehicleLoad((double) units * 2.82 + 12.2, (double) units * 1.35 + 23.3, (double) units * 2.25 + 5.4);
        notes = notes + (";" + classifyCargoGroundVehicleLoadRes);
        long envelopeSumCargoGroundVehicleSectorRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehicleSector(new ArrayList<>(List.of(units * 7L + 38L, units * 1L + 27L, units * 1L + 2L, units * 9L + 21L, units * 3L + 35L)));
        score += envelopeSumCargoGroundVehicleSectorRes;
        long checkCargoGroundVehicleUpgradeMaskRes = VTSCargoGroundVehicleValidator.checkCargoGroundVehicleUpgradeMask(1377L, 1622L);
        score += checkCargoGroundVehicleUpgradeMaskRes;
        List<Long> chunkByLoadCargoGroundVehicleGalleyRes = VTSCargoGroundVehicleJob.chunkByLoadCargoGroundVehicleGalley(new ArrayList<>(List.of(units * 6L + 36L, units * 2L + 21L, units * 5L + 7L, units * 9L + 23L, units * 6L + 4L)), units * 3L + 16L);
        score += chunkByLoadCargoGroundVehicleGalleyRes.size();
        boolean receiveCargoGroundVehicleStandAcceptsRes = VTSCargoGroundVehicleHandler.receiveCargoGroundVehicleStandAccepts("hold", units * 1L + 17L, units * 5L + 40L);
        if (receiveCargoGroundVehicleStandAcceptsRes) score += 9L;
        long envelopeSumCargoGroundVehicleHoldRes = VTSCargoGroundVehicleAdapter.envelopeSumCargoGroundVehicleHold(new ArrayList<>(List.of(units * 2L + 25L, units * 2L + 21L, units * 5L + 2L, units * 1L + 9L, units * 3L + 38L)));
        score += envelopeSumCargoGroundVehicleHoldRes;
        long longestStreakCargoGroundVehicleManifestRes = VTSCargoGroundVehicleJob.longestStreakCargoGroundVehicleManifest(new ArrayList<>(List.of(5L, 39L, 38L, 85L, 2L)), 2342L);
        score += longestStreakCargoGroundVehicleManifestRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCargoGroundVehicleRerouteRes = VTSCargoGroundVehicleAuditHook.severityCargoGroundVehicleReroute("batch", 161L, 698L);
        notes = notes + ("," + severityCargoGroundVehicleRerouteRes);
        double takeoffMassKgCargoGroundVehicleBlockRes = VTSCargoGroundVehicleCalc.takeoffMassKgCargoGroundVehicleBlock((double) units * 3.38 + 23.7, (double) units * 3.79 + 29.5, (double) units * 1.51 + 21.3, (double) units * 1.29 + 11.6);
        score += (long) takeoffMassKgCargoGroundVehicleBlockRes;
        String summaryCargoGroundVehicleManifestRes = VTSCargoGroundVehicleMapper.summaryCargoGroundVehicleManifest(units * 5L + 37L, "B2");
        notes = notes + ("/" + summaryCargoGroundVehicleManifestRes);
        String routeCargoGroundVehicleApronRes = VTSCargoGroundVehiclePolicy.routeCargoGroundVehicleApron(units * 8L + 36L, units * 6L + 30L, units * 7L + 33L);
        notes = notes + ("/" + routeCargoGroundVehicleApronRes);
        long batchCountCargoGroundVehicleCabinRes = VTSCargoGroundVehicleJob.batchCountCargoGroundVehicleCabin(new ArrayList<>(List.of(27L, 15L, 42L)), 407L);
        score += batchCountCargoGroundVehicleCabinRes;
        boolean reactCargoGroundVehicleUpgradeAcceptsRes = VTSCargoGroundVehicleHandler.reactCargoGroundVehicleUpgradeAccepts("repair", 1285L, 64L);
        if (reactCargoGroundVehicleUpgradeAcceptsRes) score += 7L;
        boolean isDueCargoGroundVehicleMealRes = VTSCargoGroundVehicleSchedule.isDueCargoGroundVehicleMeal(1053L, 1055L, 2798L);
        if (isDueCargoGroundVehicleMealRes) score += 1L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoGroundVehicleTaxiTreeRes = VTSCargoGroundVehiclePolicy.gradeCargoGroundVehicleTaxiTree(units * 6L + 10L, units * 8L + 36L, units * 5L + 22L);
        notes = notes + ("/" + gradeCargoGroundVehicleTaxiTreeRes);
        double ancillaryShareCargoGroundVehicleTurnRes = VTSCargoGroundVehicleCalc.ancillaryShareCargoGroundVehicleTurn((double) units * 3.36 + 25.2, (double) units * 2.49 + 9.7);
        score += (long) ancillaryShareCargoGroundVehicleTurnRes;
        String gradeCargoGroundVehicleDispatchScoreRes = VTSCargoGroundVehiclePolicy.gradeCargoGroundVehicleDispatchScore(432L, 2235L, 1595L);
        notes = notes + (";" + gradeCargoGroundVehicleDispatchScoreRes);
        String severityCargoGroundVehicleTowRes = VTSCargoGroundVehicleAuditHook.severityCargoGroundVehicleTow("ops", 526L, 1790L);
        notes = notes + ("," + severityCargoGroundVehicleTowRes);
        String summaryCargoGroundVehicleRadarRes = VTSCargoGroundVehicleMapper.summaryCargoGroundVehicleRadar(units * 3L + 26L, "B2");
        notes = notes + (";" + summaryCargoGroundVehicleRadarRes);
        boolean isDueCargoGroundVehicleCouponRes = VTSCargoGroundVehicleSchedule.isDueCargoGroundVehicleCoupon(2030L, 1297L, 2687L);
        if (isDueCargoGroundVehicleCouponRes) score += 4L;
        long spreadOfCargoGroundVehicleApronRes = VTSCargoGroundVehicleJob.spreadOfCargoGroundVehicleApron(new ArrayList<>(List.of(units * 8L + 19L, units * 5L + 26L, units * 9L + 12L, units * 6L + 17L)));
        score += spreadOfCargoGroundVehicleApronRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateCargoGroundVehicleRes = VTSCargoGroundVehicle.settledStateCargoGroundVehicle(new ArrayList<>(List.of(units * 8L + 25L, units * 6L + 5L, units * 7L + 31L, units * 3L + 26L)));
        notes = notes + (";" + settledStateCargoGroundVehicleRes);
        long batchCountCargoGroundVehicleBagRes = VTSCargoGroundVehicleJob.batchCountCargoGroundVehicleBag(new ArrayList<>(List.of(65L, 45L, 84L, 37L)), 2486L);
        score += batchCountCargoGroundVehicleBagRes;
        long missedRunsCargoGroundVehiclePaxRes = VTSCargoGroundVehicleSchedule.missedRunsCargoGroundVehiclePax(1613L, 643L);
        score += missedRunsCargoGroundVehiclePaxRes;
        boolean checkCargoGroundVehicleBlockOkRes = VTSCargoGroundVehicleValidator.checkCargoGroundVehicleBlockOk(units * 9L + 20L, units * 8L + 11L);
        if (checkCargoGroundVehicleBlockOkRes) score += 5L;
        String gradeCargoGroundVehiclePalletScoreRes = VTSCargoGroundVehiclePolicy.gradeCargoGroundVehiclePalletScore(1908L, 1225L, 1438L);
        notes = notes + ("/" + gradeCargoGroundVehiclePalletScoreRes);
        String exportCargoGroundVehicleTowRes = VTSCargoGroundVehicleMapper.exportCargoGroundVehicleTow(units * 9L + 16L, "");
        notes = notes + (";" + exportCargoGroundVehicleTowRes);
        long respondCargoGroundVehiclePalletWeightRes = VTSCargoGroundVehicleHandler.respondCargoGroundVehiclePalletWeight("slotting", 1516L, 867L);
        score += respondCargoGroundVehiclePalletWeightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCargoGroundVehicleRes = VTSCargoGroundVehicle.freeUnitCargoGroundVehicle(2969L, 235L);
        score += freeUnitCargoGroundVehicleRes;
        String validateCargoGroundVehicleTurnNotesRes = VTSCargoGroundVehicleValidator.validateCargoGroundVehicleTurnNotes(1769L, 1865L);
        notes = notes + ("," + validateCargoGroundVehicleTurnNotesRes);
        String handleCargoGroundVehicleBoardingStrictRes = VTSCargoGroundVehicleHandler.handleCargoGroundVehicleBoardingStrict("assign", 2683L, 18L);
        notes = notes + ("/" + handleCargoGroundVehicleBoardingStrictRes);
        long bestOfferCargoGroundVehicleRes = VTSCargoGroundVehicle.bestOfferCargoGroundVehicle(2137L, 1370L, true);
        score += bestOfferCargoGroundVehicleRes;
        long forecastCargoGroundVehicleRecentRes = VTSCargoGroundVehicle.forecastCargoGroundVehicleRecent(new ArrayList<>(List.of(16L, 85L, 74L, 25L, 21L)));
        score += forecastCargoGroundVehicleRecentRes;
        long nextRunCargoGroundVehicleFareRes = VTSCargoGroundVehicleSchedule.nextRunCargoGroundVehicleFare(units * 3L + 5L);
        score += nextRunCargoGroundVehicleFareRes;
        List<Long> allocateCargoGroundVehicleRes = VTSCargoGroundVehicle.allocateCargoGroundVehicle(1947L, new ArrayList<>(List.of(25L, 69L, 56L, 24L)));
        score += allocateCargoGroundVehicleRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkDigitCargoGroundVehicleRes = VTSCargoGroundVehicle.checkDigitCargoGroundVehicle(units * 4L + 20L);
        score += checkDigitCargoGroundVehicleRes;
        long absorbCargoGroundVehicleStandAmountRes = VTSCargoGroundVehicleHandler.absorbCargoGroundVehicleStandAmount("unknown", units * 5L + 29L, units * 7L + 34L);
        score += absorbCargoGroundVehicleStandAmountRes;
        double delayCompensationCargoGroundVehicleBagRes = VTSCargoGroundVehicleCalc.delayCompensationCargoGroundVehicleBag((double) units * 2.6 + 8.4, (double) units * 3.88 + 12.7, (double) units * 2.13 + 14.1, (double) units * 1.06 + 5.7, (double) units * 2.31 + 2.8);
        score += (long) delayCompensationCargoGroundVehicleBagRes;
        boolean flagRepeatCargoGroundVehicleRes = VTSCargoGroundVehicle.flagRepeatCargoGroundVehicle(new ArrayList<>(List.of(units * 4L + 2L, units * 4L + 9L, units * 1L + 11L, units * 8L + 26L)), units * 4L + 5L, units * 3L + 29L);
        if (flagRepeatCargoGroundVehicleRes) score += 5L;
        double deiceFluidLitresCargoGroundVehicleCargoRes = VTSCargoGroundVehicleCalc.deiceFluidLitresCargoGroundVehicleCargo((double) units * 1.45 + 19.2, (double) units * 0.7 + 24.9, (double) units * 1.61 + 8.9);
        score += (long) deiceFluidLitresCargoGroundVehicleCargoRes;
        long tallyCargoGroundVehicleVehicleWeightRes = VTSCargoGroundVehicle.tallyCargoGroundVehicleVehicleWeight(1143L);
        score += tallyCargoGroundVehicleVehicleWeightRes;
        long vetCargoGroundVehiclePalletErrorsRes = VTSCargoGroundVehicleValidator.vetCargoGroundVehiclePalletErrors(units * 9L + 14L, units * 6L + 11L);
        score += vetCargoGroundVehiclePalletErrorsRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoGroundVehicle review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoGroundVehicleRadarStrictRes = VTSCargoGroundVehicleHandler.handleCargoGroundVehicleRadarStrict("assign", 2755L, 37L);
        notes = notes + ("/" + handleCargoGroundVehicleRadarStrictRes);
        String exportCargoGroundVehicleCabinRes = VTSCargoGroundVehicleMapper.exportCargoGroundVehicleCabin("B2", units * 8L + 35L);
        notes = notes + ("/" + exportCargoGroundVehicleCabinRes);
        String gradeCargoGroundVehicleMealScoreRes = VTSCargoGroundVehiclePolicy.gradeCargoGroundVehicleMealScore(1421L, 1084L, 1322L);
        notes = notes + (";" + gradeCargoGroundVehicleMealScoreRes);
        long nextOpenDayCargoGroundVehicleBlockRes = VTSCargoGroundVehicleSchedule.nextOpenDayCargoGroundVehicleBlock(1179L, new ArrayList<>(List.of(83L, 69L, 33L, 11L, 27L)));
        score += nextOpenDayCargoGroundVehicleBlockRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoGroundVehicle(String caseId, long units) {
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
