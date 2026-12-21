package com.vantersea.flightopscargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoAircraft: runs every rule and layer of the entity in steps. */
public final class VTSCargoAircraftReview {
    private VTSCargoAircraftReview() {}

    // CargoAircraft review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCargoAircraftBagNotesRes = VTSCargoAircraftValidator.validateCargoAircraftBagNotes(units * 5L + 31L, units * 7L + 34L);
        notes = notes + (";" + validateCargoAircraftBagNotesRes);
        long spreadOfCargoAircraftDispatchRes = VTSCargoAircraftJob.spreadOfCargoAircraftDispatch(new ArrayList<>(List.of(units * 5L + 11L, units * 4L + 17L, units * 8L + 23L, units * 1L + 14L, units * 8L + 16L)));
        score += spreadOfCargoAircraftDispatchRes;
        String trailCargoAircraftPushbackRes = VTSCargoAircraftAuditHook.trailCargoAircraftPushback(caseId + "-c", caseId + "-b", units * 7L + 35L, units * 4L + 33L);
        notes = notes + (";" + trailCargoAircraftPushbackRes);
        long missedRunsCargoAircraftFuelRes = VTSCargoAircraftSchedule.missedRunsCargoAircraftFuel(2129L, 2197L);
        score += missedRunsCargoAircraftFuelRes;
        long rankCargoAircraftRes = VTSCargoAircraft.rankCargoAircraft(392L, 271L, 1696L, false);
        score += rankCargoAircraftRes;
        long discountCargoAircraftRes = VTSCargoAircraft.discountCargoAircraft(721L, 1899L, true);
        score += discountCargoAircraftRes;
        String vetCargoAircraftUpliftNotesRes = VTSCargoAircraftValidator.vetCargoAircraftUpliftNotes(1401L, 1210L);
        notes = notes + ("," + vetCargoAircraftUpliftNotesRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoAircraftUpgradeRes = VTSCargoAircraftMapper.digestCargoAircraftUpgrade("B2", units * 3L + 17L, units * 3L + 22L);
        notes = notes + (";" + digestCargoAircraftUpgradeRes);
        List<Long> chunkByLoadCargoAircraftManifestRes = VTSCargoAircraftJob.chunkByLoadCargoAircraftManifest(new ArrayList<>(List.of(53L, 20L, 15L, 36L)), 1947L);
        score += chunkByLoadCargoAircraftManifestRes.size();
        List<Long> tallyBandsCargoAircraftStandRes = VTSCargoAircraftJob.tallyBandsCargoAircraftStand(new ArrayList<>(List.of(units * 9L + 22L, units * 7L + 22L, units * 3L + 2L, units * 6L + 23L, units * 8L + 26L)));
        score += tallyBandsCargoAircraftStandRes.size();
        String vetCargoAircraftWeatherVerdictRes = VTSCargoAircraftValidator.vetCargoAircraftWeatherVerdict(2010L, 1474L);
        notes = notes + ("|" + vetCargoAircraftWeatherVerdictRes);
        List<Long> apportionCargoAircraftLinesRes = VTSCargoAircraft.apportionCargoAircraftLines(146L, new ArrayList<>(List.of(62L, 55L, 81L, 63L, 37L)));
        score += apportionCargoAircraftLinesRes.size();
        long sampledSumCargoAircraftDeiceRes = VTSCargoAircraftJob.sampledSumCargoAircraftDeice(new ArrayList<>(List.of(units * 7L + 1L, units * 5L + 29L, units * 7L + 21L)));
        score += sampledSumCargoAircraftDeiceRes;
        String summaryCargoAircraftRerouteRes = VTSCargoAircraftMapper.summaryCargoAircraftReroute("A1", units * 3L + 32L, units * 4L + 17L);
        notes = notes + ("," + summaryCargoAircraftRerouteRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCargoAircraftCouponRes = VTSCargoAircraftCalc.yieldPerMileCargoAircraftCoupon((double) units * 2.02 + 16.5, (double) units * 3.78 + 25.1);
        score += (long) yieldPerMileCargoAircraftCouponRes;
        String absorbCargoAircraftCabinRes = VTSCargoAircraftHandler.absorbCargoAircraftCabin("clear", 1513L);
        notes = notes + ("|" + absorbCargoAircraftCabinRes);
        long batchCountCargoAircraftDispatchRes = VTSCargoAircraftJob.batchCountCargoAircraftDispatch(new ArrayList<>(List.of(66L, 77L, 82L, 68L, 73L)), 1529L);
        score += batchCountCargoAircraftDispatchRes;
        String gradeCargoAircraftLoadMemberRes = VTSCargoAircraftPolicy.gradeCargoAircraftLoadMember(1039L, 2230L, true);
        notes = notes + ("/" + gradeCargoAircraftLoadMemberRes);
        long weighCargoAircraftAgingRes = VTSCargoAircraft.weighCargoAircraftAging(2116L, 1547L);
        score += weighCargoAircraftAgingRes;
        String digestCargoAircraftSectorRes = VTSCargoAircraftMapper.digestCargoAircraftSector(units * 7L + 8L, units * 9L + 4L, "A1");
        notes = notes + ("," + digestCargoAircraftSectorRes);
        long tallyCargoAircraftRadarFactorRes = VTSCargoAircraft.tallyCargoAircraftRadarFactor(2789L);
        score += tallyCargoAircraftRadarFactorRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCargoAircraftRes = VTSCargoAircraft.steppedPenaltyCargoAircraft(2120L, 947L);
        score += steppedPenaltyCargoAircraftRes;
        long checkDigitCargoAircraftRes = VTSCargoAircraft.checkDigitCargoAircraft(1056L);
        score += checkDigitCargoAircraftRes;
        String snapshotCargoAircraftWeatherRes = VTSCargoAircraftMapper.snapshotCargoAircraftWeather(units * 1L + 27L, units * 2L + 17L);
        notes = notes + (";" + snapshotCargoAircraftWeatherRes);
        long reconcileCargoAircraftRes = VTSCargoAircraft.reconcileCargoAircraft(new ArrayList<>(List.of(77L, 90L, 6L)), new ArrayList<>(List.of(57L, 1L, 36L, 6L)), 2855L);
        score += reconcileCargoAircraftRes;
        String judgeCargoAircraftCouponScoreRes = VTSCargoAircraftPolicy.judgeCargoAircraftCouponScore(122L, 1563L, 1096L);
        notes = notes + ("/" + judgeCargoAircraftCouponScoreRes);
        String hysteresisCargoAircraftRes = VTSCargoAircraft.hysteresisCargoAircraft(2409L, "ops");
        notes = notes + ("/" + hysteresisCargoAircraftRes);
        long batchCountCargoAircraftDispatchBlockRes = VTSCargoAircraftJob.batchCountCargoAircraftDispatchBlock(new ArrayList<>(List.of(82L, 28L, 90L)), 2679L);
        score += batchCountCargoAircraftDispatchBlockRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoAircraftPaxRes = VTSCargoAircraftAdapter.negotiateCargoAircraftPax(658L, "STAND");
        notes = notes + (";" + negotiateCargoAircraftPaxRes);
        long longestStreakCargoAircraftStandRes = VTSCargoAircraftJob.longestStreakCargoAircraftStand(new ArrayList<>(List.of(77L, 24L, 43L, 9L)), 27L);
        score += longestStreakCargoAircraftStandRes;
        boolean reactCargoAircraftCrewAcceptsRes = VTSCargoAircraftHandler.reactCargoAircraftCrewAccepts("taxi", 2039L, 176L);
        if (reactCargoAircraftCrewAcceptsRes) score += 4L;
        long absorbCargoAircraftRadarAmountRes = VTSCargoAircraftHandler.absorbCargoAircraftRadarAmount("clear", 2064L, 2090L);
        score += absorbCargoAircraftRadarAmountRes;
        double ancillaryShareCargoAircraftRampRes = VTSCargoAircraftCalc.ancillaryShareCargoAircraftRamp((double) units * 1.24 + 11.4, (double) units * 3.1 + 11.9);
        score += (long) ancillaryShareCargoAircraftRampRes;
        String negotiateCargoAircraftCargoRes = VTSCargoAircraftAdapter.negotiateCargoAircraftCargo(1237L, "TOW");
        notes = notes + ("/" + negotiateCargoAircraftCargoRes);
        long overflowCostCargoAircraftRes = VTSCargoAircraft.overflowCostCargoAircraft(2997L, 2500L);
        score += overflowCostCargoAircraftRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoAircraftMealRes = VTSCargoAircraftAdapter.wrapCargoAircraftMeal("LOAD", units * 9L + 4L);
        notes = notes + ("|" + wrapCargoAircraftMealRes);
        String negotiateCargoAircraftWeatherRes = VTSCargoAircraftAdapter.negotiateCargoAircraftWeather(1240L, "DEICE");
        notes = notes + (";" + negotiateCargoAircraftWeatherRes);
        long nextOpenDayCargoAircraftPaxRes = VTSCargoAircraftSchedule.nextOpenDayCargoAircraftPax(839L, new ArrayList<>(List.of(43L, 80L, 88L, 72L, 61L)));
        score += nextOpenDayCargoAircraftPaxRes;
        String labelCargoAircraftTailRes = VTSCargoAircraftMapper.labelCargoAircraftTail("B2", units * 8L + 3L, units * 8L + 18L);
        notes = notes + ("|" + labelCargoAircraftTailRes);
        long collapseRepeatsCargoAircraftCargoRes = VTSCargoAircraftJob.collapseRepeatsCargoAircraftCargo(new ArrayList<>(List.of(units * 4L + 3L, units * 9L + 9L, units * 9L + 1L, units * 5L + 4L, units * 9L + 3L)));
        score += collapseRepeatsCargoAircraftCargoRes;
        String decideCargoAircraftPalletRes = VTSCargoAircraftPolicy.decideCargoAircraftPallet(units * 8L + 19L, units * 6L + 31L, units * 2L + 38L);
        notes = notes + ("," + decideCargoAircraftPalletRes);
        String windowNowCargoAircraftRadarRes = VTSCargoAircraftSchedule.windowNowCargoAircraftRadar(1051L, 610L);
        notes = notes + (";" + windowNowCargoAircraftRadarRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoAircraftManifestTreeRes = VTSCargoAircraftPolicy.judgeCargoAircraftManifestTree(1135L, 835L, 685L);
        notes = notes + ("|" + judgeCargoAircraftManifestTreeRes);
        String negotiateCargoAircraftGalleyRes = VTSCargoAircraftAdapter.negotiateCargoAircraftGalley(2661L, "BOARDING");
        notes = notes + ("/" + negotiateCargoAircraftGalleyRes);
        long approvalForCargoAircraftRes = VTSCargoAircraft.approvalForCargoAircraft(units * 1L + 16L, units * 9L + 24L);
        score += approvalForCargoAircraftRes;
        String windowNowCargoAircraftHangarRes = VTSCargoAircraftSchedule.windowNowCargoAircraftHangar(1537L, 653L);
        notes = notes + ("|" + windowNowCargoAircraftHangarRes);
        long netDifferenceCargoAircraftRes = VTSCargoAircraft.netDifferenceCargoAircraft(new ArrayList<>(List.of(62L, 8L, 43L, 33L, 56L)), new ArrayList<>(List.of(78L, 9L, 18L, 29L)), 727L);
        score += netDifferenceCargoAircraftRes;
        boolean isDueCargoAircraftSectorRes = VTSCargoAircraftSchedule.isDueCargoAircraftSector(2938L, 310L, 1755L);
        if (isDueCargoAircraftSectorRes) score += 4L;
        long sampledSumCargoAircraftBeltRes = VTSCargoAircraftJob.sampledSumCargoAircraftBelt(new ArrayList<>(List.of(units * 2L + 5L, units * 5L + 7L, units * 5L + 5L, units * 9L + 40L, units * 2L + 20L)));
        score += sampledSumCargoAircraftBeltRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoAircraftMileageTreeRes = VTSCargoAircraftPolicy.judgeCargoAircraftMileageTree(units * 7L + 23L, units * 1L + 35L, units * 8L + 3L);
        notes = notes + ("|" + judgeCargoAircraftMileageTreeRes);
        String stampCargoAircraftRes = VTSCargoAircraft.stampCargoAircraft(caseId + "-c", caseId + "-a", units * 4L + 11L, units * 4L + 32L);
        notes = notes + ("," + stampCargoAircraftRes);
        long spreadOfCargoAircraftMealRes = VTSCargoAircraftJob.spreadOfCargoAircraftMeal(new ArrayList<>(List.of(units * 3L + 1L, units * 4L + 13L, units * 2L + 25L, units * 6L + 26L)));
        score += spreadOfCargoAircraftMealRes;
        boolean withinLimitCargoAircraftRes = VTSCargoAircraft.withinLimitCargoAircraft((double) units * 1.52 + 14.2, (double) units * 2.69 + 14.3, (double) units * 0.92 + 5.0);
        if (withinLimitCargoAircraftRes) score += 3L;
        String labelCargoAircraftHangarRes = VTSCargoAircraftMapper.labelCargoAircraftHangar(units * 6L + 20L, units * 6L + 36L);
        notes = notes + ("/" + labelCargoAircraftHangarRes);
        boolean reactCargoAircraftPaxAcceptsRes = VTSCargoAircraftHandler.reactCargoAircraftPaxAccepts("load", units * 9L + 27L, units * 4L + 3L);
        if (reactCargoAircraftPaxAcceptsRes) score += 8L;
        long spreadOfCargoAircraftRerouteRes = VTSCargoAircraftJob.spreadOfCargoAircraftReroute(new ArrayList<>(List.of(units * 7L + 35L, units * 8L + 16L, units * 1L + 39L, units * 4L + 14L, units * 5L + 40L)));
        score += spreadOfCargoAircraftRerouteRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoAircraftSlottingRes = VTSCargoAircraftSchedule.nextOpenDayCargoAircraftSlotting(2978L, new ArrayList<>(List.of(29L, 85L, 77L, 61L)));
        score += nextOpenDayCargoAircraftSlottingRes;
        String exportCargoAircraftPalletRes = VTSCargoAircraftMapper.exportCargoAircraftPallet("A1", units * 9L + 34L, units * 9L + 8L);
        notes = notes + (";" + exportCargoAircraftPalletRes);
        String rateCargoAircraftTaxiTreeRes = VTSCargoAircraftPolicy.rateCargoAircraftTaxiTree(2669L, 692L, 1442L);
        notes = notes + ("|" + rateCargoAircraftTaxiTreeRes);
        long decodeCargoAircraftCargoRes = VTSCargoAircraftAdapter.decodeCargoAircraftCargo("COUPON");
        score += decodeCargoAircraftCargoRes;
        String routeCargoAircraftGalleyScoreRes = VTSCargoAircraftPolicy.routeCargoAircraftGalleyScore(1599L, 2123L, 660L);
        notes = notes + ("/" + routeCargoAircraftGalleyScoreRes);
        String judgeCargoAircraftCargoLadderRes = VTSCargoAircraftPolicy.judgeCargoAircraftCargoLadder(2614L, 213L);
        notes = notes + ("|" + judgeCargoAircraftCargoLadderRes);
        long inspectCargoAircraftApronErrorsRes = VTSCargoAircraftValidator.inspectCargoAircraftApronErrors(units * 2L + 20L, units * 2L + 28L);
        score += inspectCargoAircraftApronErrorsRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoAircraftGateRes = VTSCargoAircraftPolicy.gradeCargoAircraftGate(units * 6L + 25L, units * 5L + 25L, units * 6L + 6L);
        notes = notes + ("/" + gradeCargoAircraftGateRes);
        long checkCargoAircraftUpgradeMaskRes = VTSCargoAircraftValidator.checkCargoAircraftUpgradeMask(units * 5L + 32L, units * 7L + 21L);
        score += checkCargoAircraftUpgradeMaskRes;
        long countOverCargoAircraftRes = VTSCargoAircraft.countOverCargoAircraft(new ArrayList<>(List.of(33L, 9L, 27L)), 434L);
        score += countOverCargoAircraftRes;
        boolean handleCargoAircraftHoldAcceptsRes = VTSCargoAircraftHandler.handleCargoAircraftHoldAccepts("ground", 1083L, 2946L);
        if (handleCargoAircraftHoldAcceptsRes) score += 4L;
        String routeCargoAircraftApronLadderRes = VTSCargoAircraftPolicy.routeCargoAircraftApronLadder(2940L, 1519L);
        notes = notes + ("|" + routeCargoAircraftApronLadderRes);
        long penaltyCargoAircraftDelayRes = VTSCargoAircraft.penaltyCargoAircraftDelay(466L, 76L);
        score += penaltyCargoAircraftDelayRes;
        double reserveFuelKgCargoAircraftHangarRes = VTSCargoAircraftCalc.reserveFuelKgCargoAircraftHangar((double) units * 3.33 + 8.8, (double) units * 1.6 + 24.0, (double) units * 1.71 + 28.0);
        score += (long) reserveFuelKgCargoAircraftHangarRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateCargoAircraftTwinRes = VTSCargoAircraft.locateCargoAircraftTwin(new ArrayList<>(List.of(units * 7L + 28L, units * 8L + 8L, units * 4L + 17L, units * 5L + 35L)), units * 1L + 37L, units * 6L + 27L);
        score += locateCargoAircraftTwinRes;
        double turnBufferMinCargoAircraftRerouteRes = VTSCargoAircraftCalc.turnBufferMinCargoAircraftReroute((double) units * 3.41 + 9.9, (double) units * 1.13 + 1.4, (double) units * 2.42 + 16.9, (double) units * 1.68 + 19.0);
        score += (long) turnBufferMinCargoAircraftRerouteRes;
        String rateCargoAircraftSectorMemberRes = VTSCargoAircraftPolicy.rateCargoAircraftSectorMember(units * 1L + 4L, units * 7L + 28L, (units % 2L) == 0L);
        notes = notes + ("/" + rateCargoAircraftSectorMemberRes);
        double delayCompensationCargoAircraftRampRes = VTSCargoAircraftCalc.delayCompensationCargoAircraftRamp((double) units * 3.27 + 17.4, (double) units * 1.84 + 19.9, (double) units * 3.63 + 1.3, (double) units * 3.24 + 23.5, (double) units * 3.78 + 7.4);
        score += (long) delayCompensationCargoAircraftRampRes;
        double crewDutyHoursCargoAircraftSlotRes = VTSCargoAircraftCalc.crewDutyHoursCargoAircraftSlot((double) units * 1.4 + 6.4, (double) units * 3.05 + 22.9, (double) units * 1.78 + 9.0);
        score += (long) crewDutyHoursCargoAircraftSlotRes;
        long smoothCargoAircraftDemandRes = VTSCargoAircraft.smoothCargoAircraftDemand(new ArrayList<>(List.of(76L, 68L, 4L, 8L)));
        score += smoothCargoAircraftDemandRes;
        long envelopeSumCargoAircraftRerouteRes = VTSCargoAircraftAdapter.envelopeSumCargoAircraftReroute(new ArrayList<>(List.of(units * 1L + 3L, units * 6L + 10L, units * 4L + 21L, units * 6L + 2L, units * 8L + 31L)));
        score += envelopeSumCargoAircraftRerouteRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long staggerCargoAircraftRes = VTSCargoAircraft.staggerCargoAircraft(2376L, 2735L, 1212L);
        score += staggerCargoAircraftRes;
        String labelCargoAircraftMileageRes = VTSCargoAircraftMapper.labelCargoAircraftMileage(units * 6L + 17L, units * 3L + 34L, "A1");
        notes = notes + ("," + labelCargoAircraftMileageRes);
        double deiceFluidLitresCargoAircraftSlottingRes = VTSCargoAircraftCalc.deiceFluidLitresCargoAircraftSlotting((double) units * 2.97 + 6.4, (double) units * 1.75 + 23.2, (double) units * 3.92 + 21.3);
        score += (long) deiceFluidLitresCargoAircraftSlottingRes;
        long receiveCargoAircraftTurnWeightRes = VTSCargoAircraftHandler.receiveCargoAircraftTurnWeight("clear", units * 8L + 34L, units * 8L + 28L);
        score += receiveCargoAircraftTurnWeightRes;
        String snapshotCargoAircraftTowRes = VTSCargoAircraftMapper.snapshotCargoAircraftTow(units * 1L + 13L, units * 4L + 28L, "");
        notes = notes + ("," + snapshotCargoAircraftTowRes);
        long longestStreakCargoAircraftCabinRes = VTSCargoAircraftJob.longestStreakCargoAircraftCabin(new ArrayList<>(List.of(53L, 4L, 84L, 33L, 16L)), 683L);
        score += longestStreakCargoAircraftCabinRes;
        double delayCompensationCargoAircraftRampGalleyRes = VTSCargoAircraftCalc.delayCompensationCargoAircraftRampGalley((double) units * 0.83 + 2.5, (double) units * 2.11 + 23.6, (double) units * 3.85 + 8.6, (double) units * 2.01 + 10.0, (double) units * 3.88 + 30.0);
        score += (long) delayCompensationCargoAircraftRampGalleyRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoAircraftConnectRes = VTSCargoAircraftCalc.crewDutyHoursCargoAircraftConnect((double) units * 2.59 + 20.0, (double) units * 2.18 + 9.8, (double) units * 1.73 + 11.5);
        score += (long) crewDutyHoursCargoAircraftConnectRes;
        String snapshotCargoAircraftMealRes = VTSCargoAircraftMapper.snapshotCargoAircraftMeal("A1", units * 2L + 39L);
        notes = notes + ("," + snapshotCargoAircraftMealRes);
        String judgeCargoAircraftSlotTreeRes = VTSCargoAircraftPolicy.judgeCargoAircraftSlotTree(292L, 2347L, 2398L);
        notes = notes + ("|" + judgeCargoAircraftSlotTreeRes);
        boolean isDueCargoAircraftRampRes = VTSCargoAircraftSchedule.isDueCargoAircraftRamp(units * 9L + 29L, units * 5L + 32L, units * 1L + 17L);
        if (isDueCargoAircraftRampRes) score += 2L;
        boolean screenCargoAircraftTailOkRes = VTSCargoAircraftValidator.screenCargoAircraftTailOk(units * 3L + 15L, units * 8L + 27L);
        if (screenCargoAircraftTailOkRes) score += 7L;
        String snapshotCargoAircraftMealBagRes = VTSCargoAircraftMapper.snapshotCargoAircraftMealBag("A1", units * 2L + 14L, units * 7L + 36L);
        notes = notes + ("/" + snapshotCargoAircraftMealBagRes);
        long batchCountCargoAircraftPushbackRes = VTSCargoAircraftJob.batchCountCargoAircraftPushback(new ArrayList<>(List.of(23L, 6L, 19L, 3L, 80L)), 1421L);
        score += batchCountCargoAircraftPushbackRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoAircraftHangarRes = VTSCargoAircraftCalc.takeoffMassKgCargoAircraftHangar((double) units * 2.96 + 28.8, (double) units * 1.99 + 30.0, (double) units * 3.86 + 24.6, (double) units * 3.91 + 27.9);
        score += (long) takeoffMassKgCargoAircraftHangarRes;
        String reactCargoAircraftRampRes = VTSCargoAircraftHandler.reactCargoAircraftRamp("ground", units * 7L + 26L);
        notes = notes + ("|" + reactCargoAircraftRampRes);
        double ancillaryShareCargoAircraftFareRes = VTSCargoAircraftCalc.ancillaryShareCargoAircraftFare((double) units * 0.59 + 5.4, (double) units * 2.33 + 26.1);
        score += (long) ancillaryShareCargoAircraftFareRes;
        String severityCargoAircraftDeiceRes = VTSCargoAircraftAuditHook.severityCargoAircraftDeice(caseId + "-b", units * 6L + 5L, units * 1L + 21L);
        notes = notes + ("," + severityCargoAircraftDeiceRes);
        long grantCargoAircraftWithinRes = VTSCargoAircraft.grantCargoAircraftWithin(units * 8L + 40L, units * 4L + 29L, units * 7L + 28L);
        score += grantCargoAircraftWithinRes;
        String decideCargoAircraftCouponRes = VTSCargoAircraftPolicy.decideCargoAircraftCoupon(897L, 2904L, 2471L);
        notes = notes + ("|" + decideCargoAircraftCouponRes);
        String stampCargoAircraftStandRes = VTSCargoAircraftAuditHook.stampCargoAircraftStand(caseId + "-d", caseId + "-c", units * 1L + 20L, units * 6L + 29L);
        notes = notes + ("/" + stampCargoAircraftStandRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoAircraftCargoLadderRes = VTSCargoAircraftPolicy.routeCargoAircraftCargoLadder(units * 3L + 6L, units * 8L + 19L);
        notes = notes + (";" + routeCargoAircraftCargoLadderRes);
        String encodeCargoAircraftSlottingRes = VTSCargoAircraftAdapter.encodeCargoAircraftSlotting(740L);
        notes = notes + ("," + encodeCargoAircraftSlottingRes);
        boolean screenCargoAircraftTaxiOkRes = VTSCargoAircraftValidator.screenCargoAircraftTaxiOk(2831L, 1710L);
        if (screenCargoAircraftTaxiOkRes) score += 6L;
        long spreadOfCargoAircraftPalletRes = VTSCargoAircraftJob.spreadOfCargoAircraftPallet(new ArrayList<>(List.of(10L, 81L, 28L, 64L)));
        score += spreadOfCargoAircraftPalletRes;
        List<Long> allocateCargoAircraftRes = VTSCargoAircraft.allocateCargoAircraft(2204L, new ArrayList<>(List.of(60L, 6L, 73L, 46L)));
        score += allocateCargoAircraftRes.size();
        String severityCargoAircraftPaxRes = VTSCargoAircraftAuditHook.severityCargoAircraftPax("ops", 791L, 1042L);
        notes = notes + ("/" + severityCargoAircraftPaxRes);
        long windowCargoAircraftMeanRes = VTSCargoAircraft.windowCargoAircraftMean(new ArrayList<>(List.of(units * 5L + 14L, units * 9L + 21L, units * 9L + 20L, units * 7L + 14L, units * 1L + 5L)), units * 7L + 33L);
        score += windowCargoAircraftMeanRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoAircraftBoardingLadderRes = VTSCargoAircraftPolicy.rateCargoAircraftBoardingLadder(2971L, 981L);
        notes = notes + ("|" + rateCargoAircraftBoardingLadderRes);
        String handleCargoAircraftHangarStrictRes = VTSCargoAircraftHandler.handleCargoAircraftHangarStrict("ground", 2905L, 28L);
        notes = notes + ("|" + handleCargoAircraftHangarStrictRes);
        boolean isEligibleCargoAircraftRes = VTSCargoAircraft.isEligibleCargoAircraft(762L, 2216L, 2486L);
        if (isEligibleCargoAircraftRes) score += 4L;
        List<Long> chunkByLoadCargoAircraftSectorRes = VTSCargoAircraftJob.chunkByLoadCargoAircraftSector(new ArrayList<>(List.of(4L, 57L, 31L)), 2456L);
        score += chunkByLoadCargoAircraftSectorRes.size();
        long nextOpenDayCargoAircraftTurnRes = VTSCargoAircraftSchedule.nextOpenDayCargoAircraftTurn(2915L, new ArrayList<>(List.of(12L, 40L, 63L)));
        score += nextOpenDayCargoAircraftTurnRes;
        String inspectCargoAircraftManifestVerdictRes = VTSCargoAircraftValidator.inspectCargoAircraftManifestVerdict(units * 9L + 1L, units * 8L + 17L);
        notes = notes + ("|" + inspectCargoAircraftManifestVerdictRes);
        boolean reactCargoAircraftTaxiAcceptsRes = VTSCargoAircraftHandler.reactCargoAircraftTaxiAccepts("ramp", 958L, 2338L);
        if (reactCargoAircraftTaxiAcceptsRes) score += 8L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCargoAircraftRes = VTSCargoAircraft.isDuplicateCargoAircraft(new ArrayList<>(List.of(units * 7L + 20L, units * 9L + 35L, units * 2L + 19L, units * 4L + 18L, units * 9L + 20L)), units * 3L + 10L, units * 4L + 30L);
        if (isDuplicateCargoAircraftRes) score += 9L;
        String auditCargoAircraftLoungeSlotRes = VTSCargoAircraftAuditHook.auditCargoAircraftLoungeSlot(caseId + "-d", caseId + "-c", units * 7L + 26L, units * 6L + 31L);
        notes = notes + ("/" + auditCargoAircraftLoungeSlotRes);
        long batchCountCargoAircraftMileageRes = VTSCargoAircraftJob.batchCountCargoAircraftMileage(new ArrayList<>(List.of(36L, 29L, 56L, 70L)), 188L);
        score += batchCountCargoAircraftMileageRes;
        double yieldPerMileCargoAircraftBagRes = VTSCargoAircraftCalc.yieldPerMileCargoAircraftBag((double) units * 2.27 + 20.6, (double) units * 0.54 + 13.6);
        score += (long) yieldPerMileCargoAircraftBagRes;
        long apportionCargoAircraftRes = VTSCargoAircraft.apportionCargoAircraft(352L, 2562L, 2990L);
        score += apportionCargoAircraftRes;
        String windowNowCargoAircraftManifestRes = VTSCargoAircraftSchedule.windowNowCargoAircraftManifest(843L, 1887L);
        notes = notes + ("," + windowNowCargoAircraftManifestRes);
        boolean flagRepeatCargoAircraftRes = VTSCargoAircraft.flagRepeatCargoAircraft(new ArrayList<>(List.of(1L, 51L, 72L, 58L)), 1963L, 2554L);
        if (flagRepeatCargoAircraftRes) score += 3L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean canProcessCargoAircraftRes = VTSCargoAircraft.canProcessCargoAircraft(1825L, 875L, 2470L);
        if (canProcessCargoAircraftRes) score += 6L;
        boolean inspectCargoAircraftDeiceOkRes = VTSCargoAircraftValidator.inspectCargoAircraftDeiceOk(1154L, 1952L);
        if (inspectCargoAircraftDeiceOkRes) score += 1L;
        String negotiateCargoAircraftPushbackRes = VTSCargoAircraftAdapter.negotiateCargoAircraftPushback(2967L, "TAXI");
        notes = notes + ("|" + negotiateCargoAircraftPushbackRes);
        double crewDutyHoursCargoAircraftHangarRes = VTSCargoAircraftCalc.crewDutyHoursCargoAircraftHangar((double) units * 2.31 + 26.2, (double) units * 3.73 + 3.7, (double) units * 0.66 + 15.0);
        score += (long) crewDutyHoursCargoAircraftHangarRes;
        boolean reactCargoAircraftBagAcceptsRes = VTSCargoAircraftHandler.reactCargoAircraftBagAccepts("hangar", units * 6L + 2L, units * 9L + 19L);
        if (reactCargoAircraftBagAcceptsRes) score += 9L;
        boolean absorbCargoAircraftGalleyAcceptsRes = VTSCargoAircraftHandler.absorbCargoAircraftGalleyAccepts("unknown", units * 5L + 33L, units * 8L + 26L);
        if (absorbCargoAircraftGalleyAcceptsRes) score += 7L;
        long envelopeSumCargoAircraftStandRes = VTSCargoAircraftAdapter.envelopeSumCargoAircraftStand(new ArrayList<>(List.of(units * 1L + 15L, units * 7L + 19L, units * 3L + 39L)));
        score += envelopeSumCargoAircraftStandRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCargoAircraftRes = VTSCargoAircraft.trailCargoAircraft(caseId + "-a", caseId + "-d", units * 9L + 40L, units * 8L + 38L);
        notes = notes + ("/" + trailCargoAircraftRes);
        double loadFactorPctCargoAircraftBlockRes = VTSCargoAircraftCalc.loadFactorPctCargoAircraftBlock((double) units * 0.81 + 4.5, (double) units * 2.82 + 25.4);
        score += (long) loadFactorPctCargoAircraftBlockRes;
        long spreadOfCargoAircraftUpliftRes = VTSCargoAircraftJob.spreadOfCargoAircraftUplift(new ArrayList<>(List.of(74L, 16L, 40L)));
        score += spreadOfCargoAircraftUpliftRes;
        long prorateCargoAircraftDaysRes = VTSCargoAircraft.prorateCargoAircraftDays(units * 4L + 26L, units * 9L + 31L, units * 4L + 8L);
        score += prorateCargoAircraftDaysRes;
        long longestStreakCargoAircraftSlotRes = VTSCargoAircraftJob.longestStreakCargoAircraftSlot(new ArrayList<>(List.of(56L, 47L, 25L, 13L)), 1669L);
        score += longestStreakCargoAircraftSlotRes;
        double reserveFuelKgCargoAircraftTurnRes = VTSCargoAircraftCalc.reserveFuelKgCargoAircraftTurn((double) units * 2.97 + 23.8, (double) units * 0.89 + 25.5, (double) units * 0.75 + 24.1);
        score += (long) reserveFuelKgCargoAircraftTurnRes;
        String exportCargoAircraftSlottingRes = VTSCargoAircraftMapper.exportCargoAircraftSlotting(units * 6L + 12L, "B2", units * 9L + 16L);
        notes = notes + (";" + exportCargoAircraftSlottingRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCargoAircraftRampErrorsRes = VTSCargoAircraftValidator.vetCargoAircraftRampErrors(2971L, 778L);
        score += vetCargoAircraftRampErrorsRes;
        boolean vetCargoAircraftRerouteOkRes = VTSCargoAircraftValidator.vetCargoAircraftRerouteOk(1451L, 1158L);
        if (vetCargoAircraftRerouteOkRes) score += 9L;
        long collapseRepeatsCargoAircraftPushbackRes = VTSCargoAircraftJob.collapseRepeatsCargoAircraftPushback(new ArrayList<>(List.of(units * 4L + 18L, units * 2L + 23L, units * 2L + 22L, units * 1L + 1L, units * 9L + 23L)));
        score += collapseRepeatsCargoAircraftPushbackRes;
        String severityCargoAircraftGalleyRes = VTSCargoAircraftAuditHook.severityCargoAircraftGalley(caseId + "-c", units * 8L + 1L, units * 2L + 21L);
        notes = notes + (";" + severityCargoAircraftGalleyRes);
        long runningBalanceCargoAircraftHangarRes = VTSCargoAircraftJob.runningBalanceCargoAircraftHangar(new ArrayList<>(List.of(units * 4L + 23L, units * 5L + 17L, units * 5L + 37L, units * 7L + 7L)), units * 5L + 25L);
        score += runningBalanceCargoAircraftHangarRes;
        long nextOpenDayCargoAircraftTailRes = VTSCargoAircraftSchedule.nextOpenDayCargoAircraftTail(units * 2L + 27L, new ArrayList<>(List.of(units * 9L + 30L, units * 3L + 1L, units * 3L + 15L, units * 5L + 4L)));
        score += nextOpenDayCargoAircraftTailRes;
        String absorbCargoAircraftRadarRes = VTSCargoAircraftHandler.absorbCargoAircraftRadar("ground", units * 6L + 26L);
        notes = notes + ("|" + absorbCargoAircraftRadarRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCargoAircraftPaxNotesRes = VTSCargoAircraftValidator.validateCargoAircraftPaxNotes(units * 7L + 35L, units * 2L + 20L);
        notes = notes + ("|" + validateCargoAircraftPaxNotesRes);
        long headroomCargoAircraftRes = VTSCargoAircraft.headroomCargoAircraft(2138L, 1254L);
        score += headroomCargoAircraftRes;
        long validateCargoAircraftSlottingErrorsRes = VTSCargoAircraftValidator.validateCargoAircraftSlottingErrors(units * 3L + 25L, units * 6L + 40L);
        score += validateCargoAircraftSlottingErrorsRes;
        double takeoffMassKgCargoAircraftGateRes = VTSCargoAircraftCalc.takeoffMassKgCargoAircraftGate((double) units * 2.57 + 15.4, (double) units * 1.61 + 8.4, (double) units * 2.3 + 17.4, (double) units * 3.24 + 23.9);
        score += (long) takeoffMassKgCargoAircraftGateRes;
        long scoreCargoAircraftRes = VTSCargoAircraft.scoreCargoAircraft(units * 3L + 2L, units * 2L + 21L, units * 8L + 7L, (units % 2L) == 1L);
        score += scoreCargoAircraftRes;
        long bandIndexCargoAircraftRes = VTSCargoAircraft.bandIndexCargoAircraft(42L, new ArrayList<>(List.of(73L, 26L, 58L)));
        score += bandIndexCargoAircraftRes;
        boolean absorbCargoAircraftHangarAcceptsRes = VTSCargoAircraftHandler.absorbCargoAircraftHangarAccepts("unknown", 1771L, 1725L);
        if (absorbCargoAircraftHangarAcceptsRes) score += 9L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoAircraftTowRes = VTSCargoAircraftSchedule.nextRunCargoAircraftTow(units * 7L + 40L);
        score += nextRunCargoAircraftTowRes;
        boolean vetCargoAircraftPalletOkRes = VTSCargoAircraftValidator.vetCargoAircraftPalletOk(96L, 2320L);
        if (vetCargoAircraftPalletOkRes) score += 6L;
        long carryOverCargoAircraftRes = VTSCargoAircraft.carryOverCargoAircraft(2075L, 2337L, 66L);
        score += carryOverCargoAircraftRes;
        String trailCargoAircraftDispatchRes = VTSCargoAircraftAuditHook.trailCargoAircraftDispatch("desk", "ops", 836L, 1925L);
        notes = notes + ("|" + trailCargoAircraftDispatchRes);
        String gaugeCargoAircraftFillRes = VTSCargoAircraft.gaugeCargoAircraftFill(1407L, 1200L);
        notes = notes + ("|" + gaugeCargoAircraftFillRes);
        long unmatchedCargoAircraftRes = VTSCargoAircraft.unmatchedCargoAircraft(new ArrayList<>(List.of(74L, 74L, 56L, 23L)), new ArrayList<>(List.of(89L, 89L, 82L, 87L, 70L)), 1227L);
        score += unmatchedCargoAircraftRes;
        double yieldPerMileCargoAircraftMealRes = VTSCargoAircraftCalc.yieldPerMileCargoAircraftMeal((double) units * 1.17 + 4.5, (double) units * 1.38 + 2.7);
        score += (long) yieldPerMileCargoAircraftMealRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoAircraftFuelRes = VTSCargoAircraftJob.runningBalanceCargoAircraftFuel(new ArrayList<>(List.of(units * 7L + 16L, units * 3L + 21L, units * 8L + 26L, units * 7L + 4L, units * 4L + 10L)), units * 9L + 35L);
        score += runningBalanceCargoAircraftFuelRes;
        String absorbCargoAircraftTurnStrictRes = VTSCargoAircraftHandler.absorbCargoAircraftTurnStrict("clear", 97L, 16L);
        notes = notes + (";" + absorbCargoAircraftTurnStrictRes);
        long inspectCargoAircraftTurnMaskRes = VTSCargoAircraftValidator.inspectCargoAircraftTurnMask(2912L, 2227L);
        score += inspectCargoAircraftTurnMaskRes;
        String judgeCargoAircraftKioskMemberRes = VTSCargoAircraftPolicy.judgeCargoAircraftKioskMember(1192L, 782L, true);
        notes = notes + ("," + judgeCargoAircraftKioskMemberRes);
        String classifyCargoAircraftLoadRes = VTSCargoAircraft.classifyCargoAircraftLoad((double) units * 2.48 + 2.1, (double) units * 2.2 + 18.6, (double) units * 1.96 + 22.7);
        notes = notes + ("/" + classifyCargoAircraftLoadRes);
        long envelopeSumCargoAircraftSlottingRes = VTSCargoAircraftAdapter.envelopeSumCargoAircraftSlotting(new ArrayList<>(List.of(units * 3L + 22L, units * 3L + 11L, units * 9L + 18L, units * 8L + 22L)));
        score += envelopeSumCargoAircraftSlottingRes;
        long envelopeSumCargoAircraftTurnRes = VTSCargoAircraftAdapter.envelopeSumCargoAircraftTurn(new ArrayList<>(List.of(units * 3L + 21L, units * 9L + 26L, units * 3L + 33L, units * 9L + 32L)));
        score += envelopeSumCargoAircraftTurnRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoAircraftPushbackRes = VTSCargoAircraftAdapter.envelopeSumCargoAircraftPushback(new ArrayList<>(List.of(units * 8L + 7L, units * 4L + 8L, units * 1L + 14L, units * 9L + 17L)));
        score += envelopeSumCargoAircraftPushbackRes;
        long ageCargoAircraftRes = VTSCargoAircraft.ageCargoAircraft(1551L, 1124L);
        score += ageCargoAircraftRes;
        String decideCargoAircraftDeiceRes = VTSCargoAircraftPolicy.decideCargoAircraftDeice(units * 2L + 39L, units * 6L + 8L, units * 5L + 17L);
        notes = notes + (";" + decideCargoAircraftDeiceRes);
        String auditCargoAircraftLoungeRes = VTSCargoAircraftAuditHook.auditCargoAircraftLounge(caseId + "-d", caseId + "-b", units * 7L + 21L, units * 9L + 7L);
        notes = notes + ("," + auditCargoAircraftLoungeRes);
        long nextRunCargoAircraftCabinRes = VTSCargoAircraftSchedule.nextRunCargoAircraftCabin(113L);
        score += nextRunCargoAircraftCabinRes;
        String encodeCargoAircraftCabinRes = VTSCargoAircraftAdapter.encodeCargoAircraftCabin(2942L);
        notes = notes + ("," + encodeCargoAircraftCabinRes);
        long collapseRepeatsCargoAircraftUpgradeRes = VTSCargoAircraftJob.collapseRepeatsCargoAircraftUpgrade(new ArrayList<>(List.of(units * 4L + 32L, units * 3L + 8L, units * 4L + 18L, units * 3L + 2L)));
        score += collapseRepeatsCargoAircraftUpgradeRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoAircraft review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long roundedPriceCargoAircraftRes = VTSCargoAircraft.roundedPriceCargoAircraft(509L, 1702L, false);
        score += roundedPriceCargoAircraftRes;
        long nearestCargoAircraftPointRes = VTSCargoAircraft.nearestCargoAircraftPoint(2642L, new ArrayList<>(List.of(22L, 40L, 26L, 59L)));
        score += nearestCargoAircraftPointRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoAircraft(String caseId, long units) {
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
