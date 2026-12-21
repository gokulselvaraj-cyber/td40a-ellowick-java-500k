package com.vantersea.loungecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoUnaccompaniedMinor: runs every rule and layer of the entity in steps. */
public final class VTSCargoUnaccompaniedMinorReview {
    private VTSCargoUnaccompaniedMinorReview() {}

    // CargoUnaccompaniedMinor review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoUnaccompaniedMinorTowRes = VTSCargoUnaccompaniedMinorSchedule.isDueCargoUnaccompaniedMinorTow(units * 5L + 16L, units * 3L + 19L, units * 3L + 27L);
        if (isDueCargoUnaccompaniedMinorTowRes) score += 2L;
        String snapshotCargoUnaccompaniedMinorSlotRes = VTSCargoUnaccompaniedMinorMapper.snapshotCargoUnaccompaniedMinorSlot(units * 1L + 40L, "B2");
        notes = notes + ("/" + snapshotCargoUnaccompaniedMinorSlotRes);
        long sampledSumCargoUnaccompaniedMinorManifestRes = VTSCargoUnaccompaniedMinorJob.sampledSumCargoUnaccompaniedMinorManifest(new ArrayList<>(List.of(units * 3L + 6L, units * 1L + 10L, units * 6L + 35L, units * 4L + 29L)));
        score += sampledSumCargoUnaccompaniedMinorManifestRes;
        String inspectCargoUnaccompaniedMinorCrewNotesRes = VTSCargoUnaccompaniedMinorValidator.inspectCargoUnaccompaniedMinorCrewNotes(1838L, 2191L);
        notes = notes + (";" + inspectCargoUnaccompaniedMinorCrewNotesRes);
        long envelopeSumCargoUnaccompaniedMinorCrewRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorCrew(new ArrayList<>(List.of(units * 6L + 14L, units * 9L + 30L, units * 2L + 8L, units * 5L + 20L, units * 5L + 36L)));
        score += envelopeSumCargoUnaccompaniedMinorCrewRes;
        String judgeCargoUnaccompaniedMinorGateMemberRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorGateMember(units * 8L + 33L, units * 5L + 34L, (units % 2L) == 0L);
        notes = notes + ("/" + judgeCargoUnaccompaniedMinorGateMemberRes);
        long runningBalanceCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorJob.runningBalanceCargoUnaccompaniedMinorDispatch(new ArrayList<>(List.of(30L, 72L, 30L, 9L, 59L)), 2959L);
        score += runningBalanceCargoUnaccompaniedMinorDispatchRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoUnaccompaniedMinorRadarScoreRes = VTSCargoUnaccompaniedMinorPolicy.routeCargoUnaccompaniedMinorRadarScore(units * 2L + 16L, units * 7L + 25L, units * 9L + 36L);
        notes = notes + ("," + routeCargoUnaccompaniedMinorRadarScoreRes);
        long envelopeSumCargoUnaccompaniedMinorTailRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorTail(new ArrayList<>(List.of(units * 8L + 6L, units * 4L + 13L, units * 7L + 1L, units * 7L + 16L, units * 3L + 25L)));
        score += envelopeSumCargoUnaccompaniedMinorTailRes;
        long overflowCostCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.overflowCostCargoUnaccompaniedMinor(units * 5L + 39L, units * 7L + 16L);
        score += overflowCostCargoUnaccompaniedMinorRes;
        String trailCargoUnaccompaniedMinorKioskRes = VTSCargoUnaccompaniedMinorAuditHook.trailCargoUnaccompaniedMinorKiosk("desk", "desk", 902L, 1027L);
        notes = notes + (";" + trailCargoUnaccompaniedMinorKioskRes);
        double turnBufferMinCargoUnaccompaniedMinorHangarRes = VTSCargoUnaccompaniedMinorCalc.turnBufferMinCargoUnaccompaniedMinorHangar((double) units * 1.27 + 4.2, (double) units * 2.24 + 22.1, (double) units * 2.78 + 16.2, (double) units * 3.38 + 23.9);
        score += (long) turnBufferMinCargoUnaccompaniedMinorHangarRes;
        List<Long> allocateCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.allocateCargoUnaccompaniedMinor(2209L, new ArrayList<>(List.of(13L, 40L, 71L)));
        score += allocateCargoUnaccompaniedMinorRes.size();
        boolean vetCargoUnaccompaniedMinorFareOkRes = VTSCargoUnaccompaniedMinorValidator.vetCargoUnaccompaniedMinorFareOk(1020L, 600L);
        if (vetCargoUnaccompaniedMinorFareOkRes) score += 1L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long backoffCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.backoffCargoUnaccompaniedMinor(units * 5L + 31L, units * 1L + 13L, units * 6L + 36L);
        score += backoffCargoUnaccompaniedMinorRes;
        long collapseRepeatsCargoUnaccompaniedMinorApronRes = VTSCargoUnaccompaniedMinorJob.collapseRepeatsCargoUnaccompaniedMinorApron(new ArrayList<>(List.of(units * 5L + 36L, units * 1L + 12L, units * 6L + 20L, units * 6L + 10L, units * 7L + 27L)));
        score += collapseRepeatsCargoUnaccompaniedMinorApronRes;
        String rateCargoUnaccompaniedMinorCabinMemberRes = VTSCargoUnaccompaniedMinorPolicy.rateCargoUnaccompaniedMinorCabinMember(units * 7L + 17L, units * 9L + 29L, (units % 2L) == 0L);
        notes = notes + ("/" + rateCargoUnaccompaniedMinorCabinMemberRes);
        String judgeCargoUnaccompaniedMinorCargoScoreRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorCargoScore(206L, 314L, 2415L);
        notes = notes + ("|" + judgeCargoUnaccompaniedMinorCargoScoreRes);
        boolean isEligibleCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.isEligibleCargoUnaccompaniedMinor(units * 9L + 38L, units * 2L + 6L, units * 9L + 6L);
        if (isEligibleCargoUnaccompaniedMinorRes) score += 2L;
        String checkCargoUnaccompaniedMinorGateNotesRes = VTSCargoUnaccompaniedMinorValidator.checkCargoUnaccompaniedMinorGateNotes(units * 5L + 26L, units * 5L + 11L);
        notes = notes + (";" + checkCargoUnaccompaniedMinorGateNotesRes);
        String auditCargoUnaccompaniedMinorSlotRes = VTSCargoUnaccompaniedMinorAuditHook.auditCargoUnaccompaniedMinorSlot(caseId + "-b", caseId + "-a", units * 4L + 34L, units * 1L + 25L);
        notes = notes + (";" + auditCargoUnaccompaniedMinorSlotRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCargoUnaccompaniedMinorGalleyRes = VTSCargoUnaccompaniedMinorJob.runningBalanceCargoUnaccompaniedMinorGalley(new ArrayList<>(List.of(15L, 3L, 22L, 30L)), 936L);
        score += runningBalanceCargoUnaccompaniedMinorGalleyRes;
        boolean screenCargoUnaccompaniedMinorTaxiRes = VTSCargoUnaccompaniedMinorValidator.screenCargoUnaccompaniedMinorTaxi(534L, 2299L);
        if (screenCargoUnaccompaniedMinorTaxiRes) score += 1L;
        long excessCargoUnaccompaniedMinorApronRes = VTSCargoUnaccompaniedMinorJob.excessCargoUnaccompaniedMinorApron(new ArrayList<>(List.of(units * 6L + 19L, units * 3L + 5L, units * 2L + 34L, units * 8L + 28L, units * 6L + 19L)), units * 8L + 31L);
        score += excessCargoUnaccompaniedMinorApronRes;
        String trailCargoUnaccompaniedMinorTaxiRes = VTSCargoUnaccompaniedMinorAuditHook.trailCargoUnaccompaniedMinorTaxi(caseId + "-d", caseId + "-d", units * 5L + 4L, units * 8L + 2L);
        notes = notes + (";" + trailCargoUnaccompaniedMinorTaxiRes);
        long vetCargoUnaccompaniedMinorLoadErrorsRes = VTSCargoUnaccompaniedMinorValidator.vetCargoUnaccompaniedMinorLoadErrors(2841L, 2252L);
        score += vetCargoUnaccompaniedMinorLoadErrorsRes;
        String judgeCargoUnaccompaniedMinorSlotTreeRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorSlotTree(189L, 116L, 1831L);
        notes = notes + ("," + judgeCargoUnaccompaniedMinorSlotTreeRes);
        long bestOfferCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.bestOfferCargoUnaccompaniedMinor(1880L, 1283L, true);
        score += bestOfferCargoUnaccompaniedMinorRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoUnaccompaniedMinorTowRes = VTSCargoUnaccompaniedMinorSchedule.windowNowCargoUnaccompaniedMinorTow(units * 8L + 3L, units * 8L + 7L);
        notes = notes + ("|" + windowNowCargoUnaccompaniedMinorTowRes);
        List<Long> apportionCargoUnaccompaniedMinorLinesRes = VTSCargoUnaccompaniedMinor.apportionCargoUnaccompaniedMinorLines(1955L, new ArrayList<>(List.of(73L, 13L, 79L, 37L, 15L)));
        score += apportionCargoUnaccompaniedMinorLinesRes.size();
        long envelopeSumCargoUnaccompaniedMinorStandRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorStand(new ArrayList<>(List.of(units * 7L + 26L, units * 6L + 14L, units * 3L + 40L, units * 8L + 35L)));
        score += envelopeSumCargoUnaccompaniedMinorStandRes;
        double yieldPerMileCargoUnaccompaniedMinorUpliftRes = VTSCargoUnaccompaniedMinorCalc.yieldPerMileCargoUnaccompaniedMinorUplift((double) units * 2.97 + 10.2, (double) units * 2.78 + 13.5);
        score += (long) yieldPerMileCargoUnaccompaniedMinorUpliftRes;
        String validateCargoUnaccompaniedMinorHangarNotesRes = VTSCargoUnaccompaniedMinorValidator.validateCargoUnaccompaniedMinorHangarNotes(units * 4L + 24L, units * 5L + 16L);
        notes = notes + ("|" + validateCargoUnaccompaniedMinorHangarNotesRes);
        double deiceFluidLitresCargoUnaccompaniedMinorUpliftRes = VTSCargoUnaccompaniedMinorCalc.deiceFluidLitresCargoUnaccompaniedMinorUplift((double) units * 1.89 + 1.5, (double) units * 2.35 + 6.7, (double) units * 2.21 + 1.4);
        score += (long) deiceFluidLitresCargoUnaccompaniedMinorUpliftRes;
        long nextOpenDayCargoUnaccompaniedMinorCrewRes = VTSCargoUnaccompaniedMinorSchedule.nextOpenDayCargoUnaccompaniedMinorCrew(1115L, new ArrayList<>(List.of(15L, 51L, 44L, 68L)));
        score += nextOpenDayCargoUnaccompaniedMinorCrewRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCargoUnaccompaniedMinorLoadRes = VTSCargoUnaccompaniedMinorCalc.crewDutyHoursCargoUnaccompaniedMinorLoad((double) units * 2.56 + 8.6, (double) units * 1.4 + 9.3, (double) units * 2.14 + 14.9);
        score += (long) crewDutyHoursCargoUnaccompaniedMinorLoadRes;
        long steadyBandCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.steadyBandCargoUnaccompaniedMinor(units * 7L + 23L, units * 8L + 11L);
        score += steadyBandCargoUnaccompaniedMinorRes;
        double turnBufferMinCargoUnaccompaniedMinorBeltRes = VTSCargoUnaccompaniedMinorCalc.turnBufferMinCargoUnaccompaniedMinorBelt((double) units * 2.79 + 24.6, (double) units * 1.46 + 23.5, (double) units * 1.85 + 23.8, (double) units * 3.79 + 18.6);
        score += (long) turnBufferMinCargoUnaccompaniedMinorBeltRes;
        long nextRunCargoUnaccompaniedMinorWeatherRes = VTSCargoUnaccompaniedMinorSchedule.nextRunCargoUnaccompaniedMinorWeather(1973L);
        score += nextRunCargoUnaccompaniedMinorWeatherRes;
        long escalateCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.escalateCargoUnaccompaniedMinor(units * 7L + 34L, units * 4L + 11L);
        score += escalateCargoUnaccompaniedMinorRes;
        long handleCargoUnaccompaniedMinorWeatherWeightRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorWeatherWeight("reroute", 954L, 944L);
        score += handleCargoUnaccompaniedMinorWeatherWeightRes;
        long checkCargoUnaccompaniedMinorTowMaskRes = VTSCargoUnaccompaniedMinorValidator.checkCargoUnaccompaniedMinorTowMask(2398L, 349L);
        score += checkCargoUnaccompaniedMinorTowMaskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoUnaccompaniedMinorUpliftRes = VTSCargoUnaccompaniedMinorMapper.exportCargoUnaccompaniedMinorUplift(units * 2L + 19L, "A1");
        notes = notes + ("/" + exportCargoUnaccompaniedMinorUpliftRes);
        String auditCargoUnaccompaniedMinorRadarRes = VTSCargoUnaccompaniedMinorAuditHook.auditCargoUnaccompaniedMinorRadar("desk", "agent", 821L, 1366L);
        notes = notes + (";" + auditCargoUnaccompaniedMinorRadarRes);
        boolean vetCargoUnaccompaniedMinorKioskOkRes = VTSCargoUnaccompaniedMinorValidator.vetCargoUnaccompaniedMinorKioskOk(42L, 2435L);
        if (vetCargoUnaccompaniedMinorKioskOkRes) score += 2L;
        boolean isDuplicateCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.isDuplicateCargoUnaccompaniedMinor(new ArrayList<>(List.of(units * 9L + 36L, units * 8L + 5L, units * 3L + 34L, units * 2L + 14L)), units * 5L + 3L, units * 1L + 37L);
        if (isDuplicateCargoUnaccompaniedMinorRes) score += 9L;
        String severityCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorAuditHook.severityCargoUnaccompaniedMinorDispatch(caseId + "-b", units * 8L + 4L, units * 2L + 11L);
        notes = notes + ("|" + severityCargoUnaccompaniedMinorDispatchRes);
        String gaugeCargoUnaccompaniedMinorFillRes = VTSCargoUnaccompaniedMinor.gaugeCargoUnaccompaniedMinorFill(2554L, 716L);
        notes = notes + ("/" + gaugeCargoUnaccompaniedMinorFillRes);
        long collapseRepeatsCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorJob.collapseRepeatsCargoUnaccompaniedMinorDispatch(new ArrayList<>(List.of(units * 9L + 39L, units * 7L + 17L, units * 5L + 26L, units * 3L + 40L, units * 5L + 1L)));
        score += collapseRepeatsCargoUnaccompaniedMinorDispatchRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoUnaccompaniedMinorLoadRes = VTSCargoUnaccompaniedMinorJob.chunkByLoadCargoUnaccompaniedMinorLoad(new ArrayList<>(List.of(54L, 47L, 86L)), 2720L);
        score += chunkByLoadCargoUnaccompaniedMinorLoadRes.size();
        String handleCargoUnaccompaniedMinorRadarLoungeRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorRadarLounge("collect", 2513L);
        notes = notes + ("," + handleCargoUnaccompaniedMinorRadarLoungeRes);
        long roundedPriceCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.roundedPriceCargoUnaccompaniedMinor(2037L, 1124L, true);
        score += roundedPriceCargoUnaccompaniedMinorRes;
        long nearestCargoUnaccompaniedMinorPointRes = VTSCargoUnaccompaniedMinor.nearestCargoUnaccompaniedMinorPoint(742L, new ArrayList<>(List.of(54L, 7L, 39L, 59L)));
        score += nearestCargoUnaccompaniedMinorPointRes;
        String handleCargoUnaccompaniedMinorRadarRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorRadar("handover", units * 2L + 37L);
        notes = notes + (";" + handleCargoUnaccompaniedMinorRadarRes);
        String windowNowCargoUnaccompaniedMinorLoungeRes = VTSCargoUnaccompaniedMinorSchedule.windowNowCargoUnaccompaniedMinorLounge(1820L, 497L);
        notes = notes + ("/" + windowNowCargoUnaccompaniedMinorLoungeRes);
        String routeCargoUnaccompaniedMinorDispatchTreeRes = VTSCargoUnaccompaniedMinorPolicy.routeCargoUnaccompaniedMinorDispatchTree(205L, 2747L, 193L);
        notes = notes + (";" + routeCargoUnaccompaniedMinorDispatchTreeRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoUnaccompaniedMinorManifestTreeRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorManifestTree(units * 5L + 34L, units * 9L + 8L, units * 5L + 10L);
        notes = notes + (";" + judgeCargoUnaccompaniedMinorManifestTreeRes);
        String routeCargoUnaccompaniedMinorTowMemberRes = VTSCargoUnaccompaniedMinorPolicy.routeCargoUnaccompaniedMinorTowMember(units * 2L + 12L, units * 4L + 40L, (units % 2L) == 0L);
        notes = notes + ("/" + routeCargoUnaccompaniedMinorTowMemberRes);
        String routeCargoUnaccompaniedMinorLoungeTreeRes = VTSCargoUnaccompaniedMinorPolicy.routeCargoUnaccompaniedMinorLoungeTree(2074L, 1921L, 24L);
        notes = notes + ("|" + routeCargoUnaccompaniedMinorLoungeTreeRes);
        String labelCargoUnaccompaniedMinorBoardingRes = VTSCargoUnaccompaniedMinorMapper.labelCargoUnaccompaniedMinorBoarding("A1", units * 9L + 14L);
        notes = notes + ("," + labelCargoUnaccompaniedMinorBoardingRes);
        long sampledSumCargoUnaccompaniedMinorTailRes = VTSCargoUnaccompaniedMinorJob.sampledSumCargoUnaccompaniedMinorTail(new ArrayList<>(List.of(units * 7L + 32L, units * 5L + 20L, units * 5L + 29L, units * 2L + 2L, units * 8L + 32L)));
        score += sampledSumCargoUnaccompaniedMinorTailRes;
        String handleCargoUnaccompaniedMinorBoardingRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorBoarding("reroute", 2640L);
        notes = notes + ("|" + handleCargoUnaccompaniedMinorBoardingRes);
        boolean isDueCargoUnaccompaniedMinorFareRes = VTSCargoUnaccompaniedMinorSchedule.isDueCargoUnaccompaniedMinorFare(641L, 29L, 1589L);
        if (isDueCargoUnaccompaniedMinorFareRes) score += 9L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoUnaccompaniedMinorBeltRes = VTSCargoUnaccompaniedMinorJob.excessCargoUnaccompaniedMinorBelt(new ArrayList<>(List.of(74L, 22L, 12L, 40L)), 550L);
        score += excessCargoUnaccompaniedMinorBeltRes;
        String auditCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.auditCargoUnaccompaniedMinor("ops", "ops", 1026L, 2297L);
        notes = notes + ("|" + auditCargoUnaccompaniedMinorRes);
        double reserveFuelKgCargoUnaccompaniedMinorRampRes = VTSCargoUnaccompaniedMinorCalc.reserveFuelKgCargoUnaccompaniedMinorRamp((double) units * 2.48 + 8.9, (double) units * 0.89 + 10.3, (double) units * 1.58 + 9.0);
        score += (long) reserveFuelKgCargoUnaccompaniedMinorRampRes;
        long missedRunsCargoUnaccompaniedMinorUpliftRes = VTSCargoUnaccompaniedMinorSchedule.missedRunsCargoUnaccompaniedMinorUplift(1727L, 468L);
        score += missedRunsCargoUnaccompaniedMinorUpliftRes;
        String judgeCargoUnaccompaniedMinorBeltMemberRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorBeltMember(1199L, 2704L, false);
        notes = notes + ("/" + judgeCargoUnaccompaniedMinorBeltMemberRes);
        boolean reactCargoUnaccompaniedMinorLoadAcceptsRes = VTSCargoUnaccompaniedMinorHandler.reactCargoUnaccompaniedMinorLoadAccepts("apron", units * 7L + 26L, units * 6L + 27L);
        if (reactCargoUnaccompaniedMinorLoadAcceptsRes) score += 3L;
        String wrapCargoUnaccompaniedMinorRerouteRes = VTSCargoUnaccompaniedMinorAdapter.wrapCargoUnaccompaniedMinorReroute("??", 880L);
        notes = notes + ("/" + wrapCargoUnaccompaniedMinorRerouteRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCargoUnaccompaniedMinorTailRes = VTSCargoUnaccompaniedMinorCalc.delayCompensationCargoUnaccompaniedMinorTail((double) units * 3.85 + 12.3, (double) units * 0.65 + 2.0, (double) units * 1.11 + 10.9, (double) units * 3.49 + 18.5, (double) units * 3.05 + 6.5);
        score += (long) delayCompensationCargoUnaccompaniedMinorTailRes;
        long unmatchedCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.unmatchedCargoUnaccompaniedMinor(new ArrayList<>(List.of(26L, 11L, 59L, 11L)), new ArrayList<>(List.of(89L, 63L, 4L, 69L, 30L)), 2709L);
        score += unmatchedCargoUnaccompaniedMinorRes;
        long spreadOfCargoUnaccompaniedMinorTailRes = VTSCargoUnaccompaniedMinorJob.spreadOfCargoUnaccompaniedMinorTail(new ArrayList<>(List.of(units * 8L + 16L, units * 9L + 14L, units * 1L + 34L, units * 9L + 24L)));
        score += spreadOfCargoUnaccompaniedMinorTailRes;
        long cappedAverageCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.cappedAverageCargoUnaccompaniedMinor(new ArrayList<>(List.of(27L, 8L, 44L)), new ArrayList<>(List.of(36L, 50L, 64L, 8L, 39L)));
        score += cappedAverageCargoUnaccompaniedMinorRes;
        double takeoffMassKgCargoUnaccompaniedMinorKioskRes = VTSCargoUnaccompaniedMinorCalc.takeoffMassKgCargoUnaccompaniedMinorKiosk((double) units * 1.51 + 21.0, (double) units * 0.51 + 4.3, (double) units * 3.35 + 7.1, (double) units * 2.94 + 4.0);
        score += (long) takeoffMassKgCargoUnaccompaniedMinorKioskRes;
        String snapshotCargoUnaccompaniedMinorBagRes = VTSCargoUnaccompaniedMinorMapper.snapshotCargoUnaccompaniedMinorBag(units * 3L + 2L, "B2");
        notes = notes + ("/" + snapshotCargoUnaccompaniedMinorBagRes);
        long envelopeSumCargoUnaccompaniedMinorMileageRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorMileage(new ArrayList<>(List.of(24L, 84L, 80L, 41L, 9L)));
        score += envelopeSumCargoUnaccompaniedMinorMileageRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoUnaccompaniedMinorManifestCrewRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorManifestCrew(new ArrayList<>(List.of(units * 3L + 11L, units * 7L + 20L, units * 1L + 8L, units * 4L + 2L, units * 2L + 32L)));
        score += envelopeSumCargoUnaccompaniedMinorManifestCrewRes;
        String checkCargoUnaccompaniedMinorDeiceNotesRes = VTSCargoUnaccompaniedMinorValidator.checkCargoUnaccompaniedMinorDeiceNotes(2068L, 2177L);
        notes = notes + ("/" + checkCargoUnaccompaniedMinorDeiceNotesRes);
        long netDifferenceCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.netDifferenceCargoUnaccompaniedMinor(new ArrayList<>(List.of(59L, 30L, 14L, 14L, 65L)), new ArrayList<>(List.of(14L, 56L, 41L)), 1961L);
        score += netDifferenceCargoUnaccompaniedMinorRes;
        long validateCargoUnaccompaniedMinorCargoMaskRes = VTSCargoUnaccompaniedMinorValidator.validateCargoUnaccompaniedMinorCargoMask(units * 9L + 6L, units * 2L + 7L);
        score += validateCargoUnaccompaniedMinorCargoMaskRes;
        String judgeCargoUnaccompaniedMinorWeatherMemberRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorWeatherMember(2791L, 1203L, false);
        notes = notes + ("/" + judgeCargoUnaccompaniedMinorWeatherMemberRes);
        double yieldPerMileCargoUnaccompaniedMinorWeatherRes = VTSCargoUnaccompaniedMinorCalc.yieldPerMileCargoUnaccompaniedMinorWeather((double) units * 1.7 + 15.9, (double) units * 3.38 + 19.2);
        score += (long) yieldPerMileCargoUnaccompaniedMinorWeatherRes;
        String handleCargoUnaccompaniedMinorCrewRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorCrew("handover", 2904L);
        notes = notes + ("/" + handleCargoUnaccompaniedMinorCrewRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCargoUnaccompaniedMinorFuelOkRes = VTSCargoUnaccompaniedMinorValidator.checkCargoUnaccompaniedMinorFuelOk(2343L, 125L);
        if (checkCargoUnaccompaniedMinorFuelOkRes) score += 4L;
        double deiceFluidLitresCargoUnaccompaniedMinorPalletRes = VTSCargoUnaccompaniedMinorCalc.deiceFluidLitresCargoUnaccompaniedMinorPallet((double) units * 3.03 + 28.7, (double) units * 2.89 + 12.3, (double) units * 0.89 + 9.9);
        score += (long) deiceFluidLitresCargoUnaccompaniedMinorPalletRes;
        String viewCargoUnaccompaniedMinorConnectRes = VTSCargoUnaccompaniedMinorMapper.viewCargoUnaccompaniedMinorConnect(units * 2L + 7L, "A1");
        notes = notes + ("|" + viewCargoUnaccompaniedMinorConnectRes);
        String judgeCargoUnaccompaniedMinorHangarLadderRes = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorHangarLadder(2202L, 2027L);
        notes = notes + ("/" + judgeCargoUnaccompaniedMinorHangarLadderRes);
        long checkCargoUnaccompaniedMinorDispatchMaskRes = VTSCargoUnaccompaniedMinorValidator.checkCargoUnaccompaniedMinorDispatchMask(units * 8L + 5L, units * 1L + 7L);
        score += checkCargoUnaccompaniedMinorDispatchMaskRes;
        long spreadOfCargoUnaccompaniedMinorTowRes = VTSCargoUnaccompaniedMinorJob.spreadOfCargoUnaccompaniedMinorTow(new ArrayList<>(List.of(units * 1L + 20L, units * 3L + 18L, units * 6L + 13L, units * 5L + 16L, units * 4L + 20L)));
        score += spreadOfCargoUnaccompaniedMinorTowRes;
        long batchCountCargoUnaccompaniedMinorTaxiRes = VTSCargoUnaccompaniedMinorJob.batchCountCargoUnaccompaniedMinorTaxi(new ArrayList<>(List.of(10L, 61L, 22L)), 2108L);
        score += batchCountCargoUnaccompaniedMinorTaxiRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoUnaccompaniedMinorHoldRes = VTSCargoUnaccompaniedMinorMapper.snapshotCargoUnaccompaniedMinorHold(units * 3L + 24L, "A1");
        notes = notes + (";" + snapshotCargoUnaccompaniedMinorHoldRes);
        long locateCargoUnaccompaniedMinorTwinRes = VTSCargoUnaccompaniedMinor.locateCargoUnaccompaniedMinorTwin(new ArrayList<>(List.of(59L, 46L, 77L, 77L)), 1227L, 2118L);
        score += locateCargoUnaccompaniedMinorTwinRes;
        String exportCargoUnaccompaniedMinorStandRes = VTSCargoUnaccompaniedMinorMapper.exportCargoUnaccompaniedMinorStand("", units * 9L + 7L);
        notes = notes + ("|" + exportCargoUnaccompaniedMinorStandRes);
        long luhnCargoUnaccompaniedMinorReferenceRes = VTSCargoUnaccompaniedMinor.luhnCargoUnaccompaniedMinorReference(2660L);
        score += luhnCargoUnaccompaniedMinorReferenceRes;
        String windowNowCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorSchedule.windowNowCargoUnaccompaniedMinorDispatch(units * 2L + 6L, units * 6L + 32L);
        notes = notes + ("," + windowNowCargoUnaccompaniedMinorDispatchRes);
        String gradeCargoUnaccompaniedMinorStandRes = VTSCargoUnaccompaniedMinorPolicy.gradeCargoUnaccompaniedMinorStand(2502L, 100L, 311L);
        notes = notes + ("/" + gradeCargoUnaccompaniedMinorStandRes);
        long sampledSumCargoUnaccompaniedMinorPushbackRes = VTSCargoUnaccompaniedMinorJob.sampledSumCargoUnaccompaniedMinorPushback(new ArrayList<>(List.of(units * 5L + 6L, units * 8L + 10L, units * 7L + 5L, units * 5L + 1L, units * 9L + 22L)));
        score += sampledSumCargoUnaccompaniedMinorPushbackRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoUnaccompaniedMinorDeiceRes = VTSCargoUnaccompaniedMinorAuditHook.auditCargoUnaccompaniedMinorDeice("ops", "ops", 2280L, 1495L);
        notes = notes + ("/" + auditCargoUnaccompaniedMinorDeiceRes);
        String handleCargoUnaccompaniedMinorManifestStrictRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorManifestStrict("stand", 464L, 15L);
        notes = notes + ("/" + handleCargoUnaccompaniedMinorManifestStrictRes);
        List<Long> tallyBandsCargoUnaccompaniedMinorGalleyRes = VTSCargoUnaccompaniedMinorJob.tallyBandsCargoUnaccompaniedMinorGalley(new ArrayList<>(List.of(units * 8L + 13L, units * 2L + 1L, units * 5L + 29L)));
        score += tallyBandsCargoUnaccompaniedMinorGalleyRes.size();
        String decideCargoUnaccompaniedMinorRerouteRes = VTSCargoUnaccompaniedMinorPolicy.decideCargoUnaccompaniedMinorReroute(905L, 319L, 1948L);
        notes = notes + ("," + decideCargoUnaccompaniedMinorRerouteRes);
        long batchCountCargoUnaccompaniedMinorPaxRes = VTSCargoUnaccompaniedMinorJob.batchCountCargoUnaccompaniedMinorPax(new ArrayList<>(List.of(2L, 4L, 17L, 85L, 87L)), 998L);
        score += batchCountCargoUnaccompaniedMinorPaxRes;
        long spreadOfCargoUnaccompaniedMinorPalletRes = VTSCargoUnaccompaniedMinorJob.spreadOfCargoUnaccompaniedMinorPallet(new ArrayList<>(List.of(units * 8L + 21L, units * 7L + 5L, units * 4L + 7L)));
        score += spreadOfCargoUnaccompaniedMinorPalletRes;
        boolean checkWindowCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.checkWindowCargoUnaccompaniedMinor(2302L, 516L, 2705L);
        if (checkWindowCargoUnaccompaniedMinorRes) score += 1L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.ageCargoUnaccompaniedMinor(537L, 1684L);
        score += ageCargoUnaccompaniedMinorRes;
        String checkpointCargoUnaccompaniedMinorTurnRes = VTSCargoUnaccompaniedMinorAuditHook.checkpointCargoUnaccompaniedMinorTurn("batch", 2807L);
        notes = notes + ("/" + checkpointCargoUnaccompaniedMinorTurnRes);
        long missedRunsCargoUnaccompaniedMinorPaxRes = VTSCargoUnaccompaniedMinorSchedule.missedRunsCargoUnaccompaniedMinorPax(units * 9L + 18L, units * 1L + 8L);
        score += missedRunsCargoUnaccompaniedMinorPaxRes;
        String trailCargoUnaccompaniedMinorLoungeRes = VTSCargoUnaccompaniedMinorAuditHook.trailCargoUnaccompaniedMinorLounge(caseId + "-d", caseId + "-b", units * 4L + 12L, units * 3L + 7L);
        notes = notes + ("," + trailCargoUnaccompaniedMinorLoungeRes);
        long interpolateCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.interpolateCargoUnaccompaniedMinor(1218L);
        score += interpolateCargoUnaccompaniedMinorRes;
        long decodeCargoUnaccompaniedMinorSectorRes = VTSCargoUnaccompaniedMinorAdapter.decodeCargoUnaccompaniedMinorSector("BAG");
        score += decodeCargoUnaccompaniedMinorSectorRes;
        long runningBalanceCargoUnaccompaniedMinorHoldRes = VTSCargoUnaccompaniedMinorJob.runningBalanceCargoUnaccompaniedMinorHold(new ArrayList<>(List.of(38L, 2L, 35L)), 1914L);
        score += runningBalanceCargoUnaccompaniedMinorHoldRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long fairShareCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.fairShareCargoUnaccompaniedMinor(units * 8L + 24L, units * 4L + 4L);
        score += fairShareCargoUnaccompaniedMinorRes;
        long nextRunCargoUnaccompaniedMinorPushbackRes = VTSCargoUnaccompaniedMinorSchedule.nextRunCargoUnaccompaniedMinorPushback(2563L);
        score += nextRunCargoUnaccompaniedMinorPushbackRes;
        long spreadOfCargoUnaccompaniedMinorUpgradeRes = VTSCargoUnaccompaniedMinorJob.spreadOfCargoUnaccompaniedMinorUpgrade(new ArrayList<>(List.of(units * 4L + 9L, units * 1L + 12L, units * 6L + 16L)));
        score += spreadOfCargoUnaccompaniedMinorUpgradeRes;
        String slotForCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.slotForCargoUnaccompaniedMinor(units * 5L + 31L, units * 1L + 17L);
        notes = notes + ("/" + slotForCargoUnaccompaniedMinorRes);
        String rateCargoUnaccompaniedMinorPushbackLadderRes = VTSCargoUnaccompaniedMinorPolicy.rateCargoUnaccompaniedMinorPushbackLadder(2474L, 2174L);
        notes = notes + (";" + rateCargoUnaccompaniedMinorPushbackLadderRes);
        long envelopeSumCargoUnaccompaniedMinorLoungeRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorLounge(new ArrayList<>(List.of(units * 3L + 3L, units * 6L + 19L, units * 8L + 35L)));
        score += envelopeSumCargoUnaccompaniedMinorLoungeRes;
        String viewCargoUnaccompaniedMinorRadarRes = VTSCargoUnaccompaniedMinorMapper.viewCargoUnaccompaniedMinorRadar("B2", units * 3L + 31L);
        notes = notes + ("," + viewCargoUnaccompaniedMinorRadarRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoUnaccompaniedMinorFuelWeightRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorFuelWeight("collect", 1718L, 2688L);
        score += handleCargoUnaccompaniedMinorFuelWeightRes;
        long envelopeSumCargoUnaccompaniedMinorManifestRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorManifest(new ArrayList<>(List.of(26L, 2L, 40L)));
        score += envelopeSumCargoUnaccompaniedMinorManifestRes;
        double yieldPerMileCargoUnaccompaniedMinorFareRes = VTSCargoUnaccompaniedMinorCalc.yieldPerMileCargoUnaccompaniedMinorFare((double) units * 1.53 + 14.8, (double) units * 1.75 + 2.3);
        score += (long) yieldPerMileCargoUnaccompaniedMinorFareRes;
        double tripFuelKgCargoUnaccompaniedMinorKioskRes = VTSCargoUnaccompaniedMinorCalc.tripFuelKgCargoUnaccompaniedMinorKiosk((double) units * 2.35 + 10.4, (double) units * 2.17 + 18.0, (double) units * 3.48 + 8.9, (double) units * 1.88 + 24.3);
        score += (long) tripFuelKgCargoUnaccompaniedMinorKioskRes;
        double reserveFuelKgCargoUnaccompaniedMinorCargoRes = VTSCargoUnaccompaniedMinorCalc.reserveFuelKgCargoUnaccompaniedMinorCargo((double) units * 2.74 + 1.4, (double) units * 2.37 + 29.6, (double) units * 3.0 + 18.1);
        score += (long) reserveFuelKgCargoUnaccompaniedMinorCargoRes;
        String handleCargoUnaccompaniedMinorSlottingRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorSlotting("unknown", 2972L);
        notes = notes + ("/" + handleCargoUnaccompaniedMinorSlottingRes);
        String encodeCargoUnaccompaniedMinorSectorRes = VTSCargoUnaccompaniedMinorAdapter.encodeCargoUnaccompaniedMinorSector(1587L);
        notes = notes + ("/" + encodeCargoUnaccompaniedMinorSectorRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.scoreCargoUnaccompaniedMinor(units * 5L + 11L, units * 4L + 20L, units * 7L + 30L, (units % 2L) == 0L);
        score += scoreCargoUnaccompaniedMinorRes;
        long decayedCargoUnaccompaniedMinorBalanceRes = VTSCargoUnaccompaniedMinor.decayedCargoUnaccompaniedMinorBalance(1897L, 1034L);
        score += decayedCargoUnaccompaniedMinorBalanceRes;
        boolean isDueCargoUnaccompaniedMinorHangarRes = VTSCargoUnaccompaniedMinorSchedule.isDueCargoUnaccompaniedMinorHangar(422L, 1142L, 2817L);
        if (isDueCargoUnaccompaniedMinorHangarRes) score += 2L;
        String encodeCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorAdapter.encodeCargoUnaccompaniedMinorDispatch(units * 5L + 34L);
        notes = notes + (";" + encodeCargoUnaccompaniedMinorDispatchRes);
        String snapshotCargoUnaccompaniedMinorGalleyRes = VTSCargoUnaccompaniedMinorMapper.snapshotCargoUnaccompaniedMinorGalley(units * 2L + 40L, "");
        notes = notes + (";" + snapshotCargoUnaccompaniedMinorGalleyRes);
        String screenCargoUnaccompaniedMinorLoungeVerdictRes = VTSCargoUnaccompaniedMinorValidator.screenCargoUnaccompaniedMinorLoungeVerdict(units * 6L + 18L, units * 3L + 1L);
        notes = notes + ("|" + screenCargoUnaccompaniedMinorLoungeVerdictRes);
        long spreadOfCargoUnaccompaniedMinorMileageRes = VTSCargoUnaccompaniedMinorJob.spreadOfCargoUnaccompaniedMinorMileage(new ArrayList<>(List.of(units * 7L + 23L, units * 7L + 2L, units * 4L + 22L)));
        score += spreadOfCargoUnaccompaniedMinorMileageRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoUnaccompaniedMinorTaxiTreeRes = VTSCargoUnaccompaniedMinorPolicy.classifyCargoUnaccompaniedMinorTaxiTree(units * 9L + 4L, units * 1L + 4L, units * 9L + 33L);
        notes = notes + ("/" + classifyCargoUnaccompaniedMinorTaxiTreeRes);
        long staggerCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.staggerCargoUnaccompaniedMinor(840L, 1684L, 1770L);
        score += staggerCargoUnaccompaniedMinorRes;
        long steppedPenaltyCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.steppedPenaltyCargoUnaccompaniedMinor(units * 3L + 10L, units * 3L + 35L);
        score += steppedPenaltyCargoUnaccompaniedMinorRes;
        long sampledSumCargoUnaccompaniedMinorLoadRes = VTSCargoUnaccompaniedMinorJob.sampledSumCargoUnaccompaniedMinorLoad(new ArrayList<>(List.of(units * 8L + 21L, units * 7L + 23L, units * 1L + 29L, units * 8L + 40L)));
        score += sampledSumCargoUnaccompaniedMinorLoadRes;
        String exportCargoUnaccompaniedMinorTurnRes = VTSCargoUnaccompaniedMinorMapper.exportCargoUnaccompaniedMinorTurn(units * 9L + 21L, "B2");
        notes = notes + (";" + exportCargoUnaccompaniedMinorTurnRes);
        String calendarCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.calendarCargoUnaccompaniedMinor(311L, 4L);
        notes = notes + ("," + calendarCargoUnaccompaniedMinorRes);
        double yieldPerMileCargoUnaccompaniedMinorDispatchRes = VTSCargoUnaccompaniedMinorCalc.yieldPerMileCargoUnaccompaniedMinorDispatch((double) units * 1.02 + 26.0, (double) units * 0.84 + 18.9);
        score += (long) yieldPerMileCargoUnaccompaniedMinorDispatchRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCargoUnaccompaniedMinorGalleyWeightRes = VTSCargoUnaccompaniedMinorHandler.respondCargoUnaccompaniedMinorGalleyWeight("collect", units * 9L + 4L, units * 9L + 29L);
        score += respondCargoUnaccompaniedMinorGalleyWeightRes;
        long grantCargoUnaccompaniedMinorWithinRes = VTSCargoUnaccompaniedMinor.grantCargoUnaccompaniedMinorWithin(units * 1L + 22L, units * 5L + 16L, units * 7L + 30L);
        score += grantCargoUnaccompaniedMinorWithinRes;
        long routeApprovalCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.routeApprovalCargoUnaccompaniedMinor(units * 8L + 5L, units * 1L + 2L);
        score += routeApprovalCargoUnaccompaniedMinorRes;
        long envelopeSumCargoUnaccompaniedMinorFuelRes = VTSCargoUnaccompaniedMinorAdapter.envelopeSumCargoUnaccompaniedMinorFuel(new ArrayList<>(List.of(units * 2L + 21L, units * 1L + 5L, units * 1L + 5L, units * 8L + 29L)));
        score += envelopeSumCargoUnaccompaniedMinorFuelRes;
        String gradeCargoUnaccompaniedMinorPushbackLadderRes = VTSCargoUnaccompaniedMinorPolicy.gradeCargoUnaccompaniedMinorPushbackLadder(units * 2L + 1L, units * 2L + 3L);
        notes = notes + (";" + gradeCargoUnaccompaniedMinorPushbackLadderRes);
        double loadFactorPctCargoUnaccompaniedMinorHoldRes = VTSCargoUnaccompaniedMinorCalc.loadFactorPctCargoUnaccompaniedMinorHold((double) units * 3.23 + 9.9, (double) units * 1.13 + 5.0);
        score += (long) loadFactorPctCargoUnaccompaniedMinorHoldRes;
        String negotiateCargoUnaccompaniedMinorRadarRes = VTSCargoUnaccompaniedMinorAdapter.negotiateCargoUnaccompaniedMinorRadar(1438L, "GATE");
        notes = notes + ("," + negotiateCargoUnaccompaniedMinorRadarRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCargoUnaccompaniedMinorFareRes = VTSCargoUnaccompaniedMinorAdapter.wrapCargoUnaccompaniedMinorFare("SLOTTING", 239L);
        notes = notes + ("|" + wrapCargoUnaccompaniedMinorFareRes);
        long bandIndexCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.bandIndexCargoUnaccompaniedMinor(694L, new ArrayList<>(List.of(31L, 89L, 7L, 83L)));
        score += bandIndexCargoUnaccompaniedMinorRes;
        long compoundCargoUnaccompaniedMinorPenaltyRes = VTSCargoUnaccompaniedMinor.compoundCargoUnaccompaniedMinorPenalty(1278L, 1360L);
        score += compoundCargoUnaccompaniedMinorPenaltyRes;
        long splitCargoUnaccompaniedMinorFeeRes = VTSCargoUnaccompaniedMinor.splitCargoUnaccompaniedMinorFee(2128L, 1412L, 2277L);
        score += splitCargoUnaccompaniedMinorFeeRes;
        long collapseRepeatsCargoUnaccompaniedMinorCabinRes = VTSCargoUnaccompaniedMinorJob.collapseRepeatsCargoUnaccompaniedMinorCabin(new ArrayList<>(List.of(17L, 61L, 49L, 60L)));
        score += collapseRepeatsCargoUnaccompaniedMinorCabinRes;
        List<Long> spreadCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.spreadCargoUnaccompaniedMinor(956L, new ArrayList<>(List.of(89L, 72L, 44L)));
        score += spreadCargoUnaccompaniedMinorRes.size();
        double takeoffMassKgCargoUnaccompaniedMinorApronRes = VTSCargoUnaccompaniedMinorCalc.takeoffMassKgCargoUnaccompaniedMinorApron((double) units * 0.69 + 17.8, (double) units * 1.49 + 8.1, (double) units * 1.65 + 10.5, (double) units * 0.7 + 14.2);
        score += (long) takeoffMassKgCargoUnaccompaniedMinorApronRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCargoUnaccompaniedMinorKeyRes = VTSCargoUnaccompaniedMinor.modularCargoUnaccompaniedMinorKey(2489L);
        score += modularCargoUnaccompaniedMinorKeyRes;
        double takeoffMassKgCargoUnaccompaniedMinorBlockRes = VTSCargoUnaccompaniedMinorCalc.takeoffMassKgCargoUnaccompaniedMinorBlock((double) units * 2.03 + 27.3, (double) units * 3.93 + 2.7, (double) units * 2.86 + 17.0, (double) units * 1.56 + 25.9);
        score += (long) takeoffMassKgCargoUnaccompaniedMinorBlockRes;
        long missedRunsCargoUnaccompaniedMinorLoungeRes = VTSCargoUnaccompaniedMinorSchedule.missedRunsCargoUnaccompaniedMinorLounge(units * 1L + 35L, units * 7L + 11L);
        score += missedRunsCargoUnaccompaniedMinorLoungeRes;
        String snapshotCargoUnaccompaniedMinorBeltRes = VTSCargoUnaccompaniedMinorMapper.snapshotCargoUnaccompaniedMinorBelt(units * 5L + 2L, "");
        notes = notes + ("|" + snapshotCargoUnaccompaniedMinorBeltRes);
        long delayCargoUnaccompaniedMinorRetryRes = VTSCargoUnaccompaniedMinor.delayCargoUnaccompaniedMinorRetry(1743L, 2471L, 20L);
        score += delayCargoUnaccompaniedMinorRetryRes;
        boolean handleCargoUnaccompaniedMinorBagAcceptsRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorBagAccepts("handover", 2859L, 939L);
        if (handleCargoUnaccompaniedMinorBagAcceptsRes) score += 9L;
        String inspectCargoUnaccompaniedMinorBeltVerdictRes = VTSCargoUnaccompaniedMinorValidator.inspectCargoUnaccompaniedMinorBeltVerdict(1564L, 1119L);
        notes = notes + ("/" + inspectCargoUnaccompaniedMinorBeltVerdictRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoUnaccompaniedMinor review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoUnaccompaniedMinorCouponRes = VTSCargoUnaccompaniedMinorJob.sampledSumCargoUnaccompaniedMinorCoupon(new ArrayList<>(List.of(units * 4L + 23L, units * 9L + 28L, units * 7L + 25L, units * 9L + 33L)));
        score += sampledSumCargoUnaccompaniedMinorCouponRes;
        String digestCargoUnaccompaniedMinorCrewRes = VTSCargoUnaccompaniedMinorMapper.digestCargoUnaccompaniedMinorCrew(units * 2L + 18L, "B2");
        notes = notes + ("," + digestCargoUnaccompaniedMinorCrewRes);
        boolean handleCargoUnaccompaniedMinorPalletAcceptsRes = VTSCargoUnaccompaniedMinorHandler.handleCargoUnaccompaniedMinorPalletAccepts("unknown", 2537L, 70L);
        if (handleCargoUnaccompaniedMinorPalletAcceptsRes) score += 2L;
        long apportionCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.apportionCargoUnaccompaniedMinor(2444L, 1502L, 2023L);
        score += apportionCargoUnaccompaniedMinorRes;
        String reactCargoUnaccompaniedMinorLoadRes = VTSCargoUnaccompaniedMinorHandler.reactCargoUnaccompaniedMinorLoad("handover", units * 8L + 7L);
        notes = notes + (";" + reactCargoUnaccompaniedMinorLoadRes);
        long pointsLoadingCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.pointsLoadingCargoUnaccompaniedMinor(888L, 924L);
        score += pointsLoadingCargoUnaccompaniedMinorRes;
        long freeUnitCargoUnaccompaniedMinorRes = VTSCargoUnaccompaniedMinor.freeUnitCargoUnaccompaniedMinor(255L, 1233L);
        score += freeUnitCargoUnaccompaniedMinorRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoUnaccompaniedMinor(String caseId, long units) {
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
        return trail;
    }
}
