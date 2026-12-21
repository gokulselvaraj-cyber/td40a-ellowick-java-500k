package com.vantersea.flightops;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one Flight: runs every rule and layer of the entity in steps. */
public final class VTSFlightReview {
    private VTSFlightReview() {}

    // Flight review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceFlightRes = VTSFlight.stateOfServiceFlight(2523L, 962L);
        notes = notes + ("/" + stateOfServiceFlightRes);
        String handleFlightCargoRes = VTSFlightHandler.handleFlightCargo("board", 1452L);
        notes = notes + ("," + handleFlightCargoRes);
        boolean screenFlightSlottingOkRes = VTSFlightValidator.screenFlightSlottingOk(units * 7L + 26L, units * 1L + 6L);
        if (screenFlightSlottingOkRes) score += 5L;
        String routeFlightApronMemberRes = VTSFlightPolicy.routeFlightApronMember(units * 2L + 4L, units * 9L + 33L, (units % 2L) == 0L);
        notes = notes + ("|" + routeFlightApronMemberRes);
        long batchCountFlightKioskRes = VTSFlightJob.batchCountFlightKiosk(new ArrayList<>(List.of(66L, 7L, 20L, 26L, 36L)), 219L);
        score += batchCountFlightKioskRes;
        boolean reactFlightTaxiAcceptsRes = VTSFlightHandler.reactFlightTaxiAccepts("land", units * 1L + 23L, units * 3L + 34L);
        if (reactFlightTaxiAcceptsRes) score += 4L;
        String classifyFlightConnectRes = VTSFlightPolicy.classifyFlightConnect(2406L, 2323L, 849L);
        notes = notes + (";" + classifyFlightConnectRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateFlightHoldLadderRes = VTSFlightPolicy.rateFlightHoldLadder(757L, 2102L);
        notes = notes + ("," + rateFlightHoldLadderRes);
        String stampFlightGalleyRes = VTSFlightAuditHook.stampFlightGalley("ops", "batch", 2573L, 2976L);
        notes = notes + (";" + stampFlightGalleyRes);
        String snapshotFlightRadarRes = VTSFlightMapper.snapshotFlightRadar("Y", units * 9L + 37L, units * 1L + 39L);
        notes = notes + ("," + snapshotFlightRadarRes);
        long bandIndexFlightRes = VTSFlight.bandIndexFlight(256L, new ArrayList<>(List.of(85L, 64L, 20L, 42L, 16L)));
        score += bandIndexFlightRes;
        double yieldPerMileFlightUpliftRes = VTSFlightCalc.yieldPerMileFlightUplift((double) units * 1.99 + 12.2, (double) units * 3.14 + 25.9);
        score += (long) yieldPerMileFlightUpliftRes;
        double crewDutyHoursFlightPushbackRes = VTSFlightCalc.crewDutyHoursFlightPushback((double) units * 2.21 + 28.2, (double) units * 2.86 + 27.0, (double) units * 0.86 + 3.7);
        score += (long) crewDutyHoursFlightPushbackRes;
        long decodeFlightFareRes = VTSFlightAdapter.decodeFlightFare("COUPON");
        score += decodeFlightFareRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateFlightPaxVerdictRes = VTSFlightValidator.validateFlightPaxVerdict(1346L, 2484L);
        notes = notes + ("|" + validateFlightPaxVerdictRes);
        long excessFlightPaxRes = VTSFlightJob.excessFlightPax(new ArrayList<>(List.of(units * 2L + 28L, units * 2L + 36L, units * 3L + 6L)), units * 4L + 25L);
        score += excessFlightPaxRes;
        boolean isEligibleFlightRes = VTSFlight.isEligibleFlight(units * 3L + 3L, units * 8L + 25L, units * 1L + 36L);
        if (isEligibleFlightRes) score += 9L;
        long countSwitchesFlightRes = VTSFlight.countSwitchesFlight(new ArrayList<>(List.of(2L, 31L, 81L)));
        score += countSwitchesFlightRes;
        double ancillaryShareFlightPaxRes = VTSFlightCalc.ancillaryShareFlightPax((double) units * 2.5 + 2.6, (double) units * 0.77 + 24.8);
        score += (long) ancillaryShareFlightPaxRes;
        long collapseRepeatsFlightUpliftRes = VTSFlightJob.collapseRepeatsFlightUplift(new ArrayList<>(List.of(units * 5L + 29L, units * 3L + 25L, units * 6L + 16L, units * 2L + 40L)));
        score += collapseRepeatsFlightUpliftRes;
        long countOverFlightRes = VTSFlight.countOverFlight(new ArrayList<>(List.of(54L, 41L, 53L, 6L)), 2526L);
        score += countOverFlightRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectFlightLoadNotesRes = VTSFlightValidator.inspectFlightLoadNotes(11L, 1216L);
        notes = notes + ("," + inspectFlightLoadNotesRes);
        String exportFlightWeatherRes = VTSFlightMapper.exportFlightWeather("", units * 3L + 3L);
        notes = notes + (";" + exportFlightWeatherRes);
        String exportFlightManifestRes = VTSFlightMapper.exportFlightManifest(units * 1L + 19L, units * 8L + 8L, "Y", "B2");
        notes = notes + ("," + exportFlightManifestRes);
        long longestStreakFlightRerouteRes = VTSFlightJob.longestStreakFlightReroute(new ArrayList<>(List.of(32L, 5L, 37L)), 263L);
        score += longestStreakFlightRerouteRes;
        long spreadOfFlightRadarRes = VTSFlightJob.spreadOfFlightRadar(new ArrayList<>(List.of(75L, 72L, 4L, 36L, 51L)));
        score += spreadOfFlightRadarRes;
        long missedRunsFlightGateRes = VTSFlightSchedule.missedRunsFlightGate(2166L, 2871L);
        score += missedRunsFlightGateRes;
        long inspectFlightPushbackErrorsRes = VTSFlightValidator.inspectFlightPushbackErrors(units * 9L + 26L, units * 4L + 35L);
        score += inspectFlightPushbackErrorsRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryFlightPaxRes = VTSFlightMapper.summaryFlightPax(units * 8L + 7L, "Y", "A1", units * 5L + 25L);
        notes = notes + ("|" + summaryFlightPaxRes);
        String summaryFlightPalletRes = VTSFlightMapper.summaryFlightPallet("", "J");
        notes = notes + ("," + summaryFlightPalletRes);
        String rateFlightTailMemberRes = VTSFlightPolicy.rateFlightTailMember(units * 7L + 13L, units * 9L + 10L, (units % 2L) == 1L);
        notes = notes + ("," + rateFlightTailMemberRes);
        long spreadOfFlightBoardingRes = VTSFlightJob.spreadOfFlightBoarding(new ArrayList<>(List.of(units * 8L + 22L, units * 1L + 4L, units * 6L + 9L, units * 2L + 27L, units * 7L + 33L)));
        score += spreadOfFlightBoardingRes;
        double takeoffMassKgFlightGateRes = VTSFlightCalc.takeoffMassKgFlightGate((double) units * 1.09 + 11.3, (double) units * 2.43 + 14.3, (double) units * 1.82 + 11.6, (double) units * 1.7 + 12.6);
        score += (long) takeoffMassKgFlightGateRes;
        String windowForFlightRes = VTSFlight.windowForFlight(1176L, 2L);
        notes = notes + ("/" + windowForFlightRes);
        long inspectFlightBoardingErrorsRes = VTSFlightValidator.inspectFlightBoardingErrors(units * 4L + 2L, units * 9L + 8L, "??");
        score += inspectFlightBoardingErrorsRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetFlightSectorRes = VTSFlightValidator.vetFlightSector(350L, "Y");
        if (vetFlightSectorRes) score += 2L;
        long absorbFlightTurnAmountRes = VTSFlightHandler.absorbFlightTurnAmount("sector", 1520L, 1217L);
        score += absorbFlightTurnAmountRes;
        String vetFlightRerouteNotesRes = VTSFlightValidator.vetFlightRerouteNotes(units * 5L + 31L, "Y");
        notes = notes + ("/" + vetFlightRerouteNotesRes);
        long handleFlightConnectWeightRes = VTSFlightHandler.handleFlightConnectWeight("depart", 257L, 1345L);
        score += handleFlightConnectWeightRes;
        String routeFlightSectorScoreRes = VTSFlightPolicy.routeFlightSectorScore(units * 4L + 20L, units * 5L + 22L, units * 2L + 12L);
        notes = notes + ("," + routeFlightSectorScoreRes);
        String severityFlightCouponRes = VTSFlightAuditHook.severityFlightCoupon(caseId + "-a", units * 5L + 25L, units * 4L + 16L);
        notes = notes + (";" + severityFlightCouponRes);
        long longestStreakFlightTailRes = VTSFlightJob.longestStreakFlightTail(new ArrayList<>(List.of(66L, 61L, 22L, 86L, 54L)), 2573L);
        score += longestStreakFlightTailRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgFlightFuelRes = VTSFlightCalc.tripFuelKgFlightFuel((double) units * 2.59 + 29.9, (double) units * 2.83 + 3.0, (double) units * 3.09 + 29.8, (double) units * 1.84 + 8.0);
        score += (long) tripFuelKgFlightFuelRes;
        String classifyFlightLoadRes = VTSFlight.classifyFlightLoad((double) units * 1.64 + 5.1, (double) units * 3.23 + 9.7, (double) units * 2.88 + 6.2);
        notes = notes + (";" + classifyFlightLoadRes);
        String snapshotFlightFareRes = VTSFlightMapper.snapshotFlightFare(units * 8L + 12L, units * 3L + 9L);
        notes = notes + (";" + snapshotFlightFareRes);
        boolean inspectFlightLoadOkRes = VTSFlightValidator.inspectFlightLoadOk(290L, 2821L);
        if (inspectFlightLoadOkRes) score += 1L;
        String classifyFlightUpliftScoreRes = VTSFlightPolicy.classifyFlightUpliftScore(442L, 2656L, 1879L);
        notes = notes + ("," + classifyFlightUpliftScoreRes);
        long screenFlightBagErrorsRes = VTSFlightValidator.screenFlightBagErrors(667L, 2297L);
        score += screenFlightBagErrorsRes;
        double ancillaryShareFlightBlockRes = VTSFlightCalc.ancillaryShareFlightBlock((double) units * 0.9 + 10.5, (double) units * 3.82 + 6.4);
        score += (long) ancillaryShareFlightBlockRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageFlightRes = VTSFlight.trimmedAverageFlight(new ArrayList<>(List.of(59L, 79L, 34L, 37L, 25L)), new ArrayList<>(List.of(54L, 87L, 60L)));
        score += trimmedAverageFlightRes;
        long checkFlightSectorErrorsRes = VTSFlightValidator.checkFlightSectorErrors(2356L, 2772L, "F");
        score += checkFlightSectorErrorsRes;
        String negotiateFlightTowRes = VTSFlightAdapter.negotiateFlightTow(2864L, "HANGAR");
        notes = notes + ("|" + negotiateFlightTowRes);
        long missedRunsFlightWeatherRes = VTSFlightSchedule.missedRunsFlightWeather(units * 6L + 32L, units * 6L + 33L);
        score += missedRunsFlightWeatherRes;
        long excessFlightSlotRes = VTSFlightJob.excessFlightSlot(new ArrayList<>(List.of(62L, 41L, 54L, 60L)), 2617L);
        score += excessFlightSlotRes;
        double loadFactorPctFlightPalletRes = VTSFlightCalc.loadFactorPctFlightPallet((double) units * 2.93 + 20.0, (double) units * 0.58 + 22.9);
        score += (long) loadFactorPctFlightPalletRes;
        long scoreFlightRes = VTSFlight.scoreFlight(units * 4L + 35L, units * 2L + 36L, units * 5L + 3L, (units % 2L) == 1L);
        score += scoreFlightRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditFlightRes = VTSFlight.auditFlight("agent", "batch", 963L, 1626L);
        notes = notes + ("/" + auditFlightRes);
        long headroomFlightRes = VTSFlight.headroomFlight(227L, 2792L);
        score += headroomFlightRes;
        long penaltyFlightDelayRes = VTSFlight.penaltyFlightDelay(units * 2L + 7L, units * 5L + 8L);
        score += penaltyFlightDelayRes;
        long absorbFlightKioskAmountRes = VTSFlightHandler.absorbFlightKioskAmount("assign", units * 2L + 32L, units * 9L + 25L);
        score += absorbFlightKioskAmountRes;
        long steadyBandFlightRes = VTSFlight.steadyBandFlight(units * 4L + 8L, units * 2L + 3L);
        score += steadyBandFlightRes;
        long excessFlightRampRes = VTSFlightJob.excessFlightRamp(new ArrayList<>(List.of(37L, 43L, 36L, 82L)), 2428L);
        score += excessFlightRampRes;
        boolean flagRepeatFlightRes = VTSFlight.flagRepeatFlight(new ArrayList<>(List.of(units * 5L + 19L, units * 3L + 22L, units * 6L + 26L, units * 3L + 26L, units * 1L + 1L)), units * 4L + 18L, units * 1L + 35L);
        if (flagRepeatFlightRes) score += 8L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean screenFlightLoadRes = VTSFlightValidator.screenFlightLoad(172L, 424L, "J");
        if (screenFlightLoadRes) score += 9L;
        long checkDigitFlightRes = VTSFlight.checkDigitFlight(1514L);
        score += checkDigitFlightRes;
        String classifyFlightRadarScoreRes = VTSFlightPolicy.classifyFlightRadarScore(1647L, 184L, 2870L);
        notes = notes + ("/" + classifyFlightRadarScoreRes);
        long nextRunFlightRadarRes = VTSFlightSchedule.nextRunFlightRadar(2322L);
        score += nextRunFlightRadarRes;
        String absorbFlightDeiceStrictRes = VTSFlightHandler.absorbFlightDeiceStrict("assign", 2315L, 11L);
        notes = notes + ("|" + absorbFlightDeiceStrictRes);
        long batchCountFlightMealRes = VTSFlightJob.batchCountFlightMeal(new ArrayList<>(List.of(41L, 83L, 56L)), 2603L);
        score += batchCountFlightMealRes;
        String decideFlightCabinScoreRes = VTSFlightPolicy.decideFlightCabinScore(2233L, 2749L, 2086L);
        notes = notes + ("|" + decideFlightCabinScoreRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideFlightBlockLadderRes = VTSFlightPolicy.decideFlightBlockLadder(units * 8L + 29L, units * 9L + 28L);
        notes = notes + (";" + decideFlightBlockLadderRes);
        String classifyFlightTaxiLadderRes = VTSFlightPolicy.classifyFlightTaxiLadder(units * 7L + 17L, units * 9L + 16L);
        notes = notes + ("," + classifyFlightTaxiLadderRes);
        String wrapFlightBlockRes = VTSFlightAdapter.wrapFlightBlock("??", units * 8L + 39L);
        notes = notes + ("," + wrapFlightBlockRes);
        long collapseRepeatsFlightPaxRes = VTSFlightJob.collapseRepeatsFlightPax(new ArrayList<>(List.of(units * 7L + 18L, units * 6L + 33L, units * 6L + 15L, units * 6L + 36L)));
        score += collapseRepeatsFlightPaxRes;
        String severityFlightBagRes = VTSFlightAuditHook.severityFlightBag(caseId + "-c", units * 3L + 36L, units * 8L + 25L);
        notes = notes + ("/" + severityFlightBagRes);
        String severityFlightCabinRes = VTSFlightAuditHook.severityFlightCabin("desk", 2128L, 438L);
        notes = notes + ("," + severityFlightCabinRes);
        long receiveFlightBeltAmountRes = VTSFlightHandler.receiveFlightBeltAmount("cancel", 502L, 1334L);
        score += receiveFlightBeltAmountRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctFlightLoungeRes = VTSFlightCalc.loadFactorPctFlightLounge((double) units * 1.75 + 29.4, (double) units * 2.4 + 4.7);
        score += (long) loadFactorPctFlightLoungeRes;
        String slotForFlightRes = VTSFlight.slotForFlight(units * 1L + 9L, units * 9L + 6L);
        notes = notes + ("," + slotForFlightRes);
        String encodeFlightWeatherRes = VTSFlightAdapter.encodeFlightWeather(units * 8L + 11L);
        notes = notes + ("/" + encodeFlightWeatherRes);
        long decodeFlightPushbackRes = VTSFlightAdapter.decodeFlightPushback("APRON");
        score += decodeFlightPushbackRes;
        String calendarFlightRes = VTSFlight.calendarFlight(1120L, 3L);
        notes = notes + (";" + calendarFlightRes);
        boolean validateFlightCrewRes = VTSFlightValidator.validateFlightCrew(2711L, 14L, "Y");
        if (validateFlightCrewRes) score += 5L;
        long decodeFlightGateRes = VTSFlightAdapter.decodeFlightGate("BELT");
        score += decodeFlightGateRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunFlightGateRes = VTSFlightSchedule.nextRunFlightGate(units * 6L + 16L);
        score += nextRunFlightGateRes;
        String negotiateFlightGalleyRes = VTSFlightAdapter.negotiateFlightGalley(582L, "MANIFEST");
        notes = notes + ("," + negotiateFlightGalleyRes);
        String windowNowFlightCabinRes = VTSFlightSchedule.windowNowFlightCabin(2758L, 189L);
        notes = notes + ("," + windowNowFlightCabinRes);
        double takeoffMassKgFlightUpgradeRes = VTSFlightCalc.takeoffMassKgFlightUpgrade((double) units * 3.39 + 25.6, (double) units * 2.39 + 6.3, (double) units * 3.84 + 23.9, (double) units * 1.26 + 21.3);
        score += (long) takeoffMassKgFlightUpgradeRes;
        String classifyFlightStandLadderRes = VTSFlightPolicy.classifyFlightStandLadder(units * 7L + 4L, units * 6L + 10L);
        notes = notes + ("/" + classifyFlightStandLadderRes);
        boolean canProcessFlightRes = VTSFlight.canProcessFlight(units * 8L + 14L, units * 9L + 21L, units * 7L + 21L);
        if (canProcessFlightRes) score += 8L;
        String classifyFlightSlottingMemberRes = VTSFlightPolicy.classifyFlightSlottingMember(756L, 2410L, false);
        notes = notes + ("/" + classifyFlightSlottingMemberRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayFlightMealRes = VTSFlightSchedule.nextOpenDayFlightMeal(546L, new ArrayList<>(List.of(21L, 79L, 60L, 16L)));
        score += nextOpenDayFlightMealRes;
        long vetFlightManifestMaskRes = VTSFlightValidator.vetFlightManifestMask(524L, 2262L, "J");
        score += vetFlightManifestMaskRes;
        double tripFuelKgFlightCrewRes = VTSFlightCalc.tripFuelKgFlightCrew((double) units * 1.03 + 5.0, (double) units * 2.42 + 21.1, (double) units * 2.78 + 2.2, (double) units * 1.12 + 10.9);
        score += (long) tripFuelKgFlightCrewRes;
        long batchCountFlightTurnRes = VTSFlightJob.batchCountFlightTurn(new ArrayList<>(List.of(24L, 45L, 54L)), 2924L);
        score += batchCountFlightTurnRes;
        List<Long> tallyBandsFlightBagRes = VTSFlightJob.tallyBandsFlightBag(new ArrayList<>(List.of(units * 8L + 30L, units * 7L + 28L, units * 7L + 5L, units * 7L + 22L, units * 6L + 30L)));
        score += tallyBandsFlightBagRes.size();
        long missedRunsFlightRadarRes = VTSFlightSchedule.missedRunsFlightRadar(1489L, 1087L);
        score += missedRunsFlightRadarRes;
        String checkpointFlightDispatchRes = VTSFlightAuditHook.checkpointFlightDispatch("agent", 1016L);
        notes = notes + ("|" + checkpointFlightDispatchRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctFlightDeiceRes = VTSFlightCalc.loadFactorPctFlightDeice((double) units * 2.07 + 26.1, (double) units * 1.37 + 12.5);
        score += (long) loadFactorPctFlightDeiceRes;
        double takeoffMassKgFlightManifestRes = VTSFlightCalc.takeoffMassKgFlightManifest((double) units * 1.89 + 19.0, (double) units * 2.29 + 15.3, (double) units * 3.38 + 23.1, (double) units * 2.29 + 8.5);
        score += (long) takeoffMassKgFlightManifestRes;
        long approvalForFlightRes = VTSFlight.approvalForFlight(2251L, 968L);
        score += approvalForFlightRes;
        long delayFlightRetryRes = VTSFlight.delayFlightRetry(358L, 1318L, 2976L);
        score += delayFlightRetryRes;
        String encodeFlightLoadRes = VTSFlightAdapter.encodeFlightLoad(units * 9L + 26L);
        notes = notes + ("|" + encodeFlightLoadRes);
        long dominantFlightLineRes = VTSFlight.dominantFlightLine(new ArrayList<>(List.of(units * 9L + 6L, units * 3L + 10L, units * 9L + 4L)), new ArrayList<>(List.of(units * 9L + 26L, units * 5L + 12L, units * 5L + 20L)));
        score += dominantFlightLineRes;
        boolean isDuplicateFlightRes = VTSFlight.isDuplicateFlight(new ArrayList<>(List.of(23L, 27L, 83L, 1L)), 352L, 37L);
        if (isDuplicateFlightRes) score += 2L;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> rationFlightRes = VTSFlight.rationFlight(new ArrayList<>(List.of(units * 1L + 30L, units * 4L + 38L, units * 9L + 23L)), units * 8L + 15L);
        score += rationFlightRes.size();
        long fairShareFlightRes = VTSFlight.fairShareFlight(1918L, 235L);
        score += fairShareFlightRes;
        double delayCompensationFlightMealRes = VTSFlightCalc.delayCompensationFlightMeal((double) units * 1.15 + 26.2, (double) units * 3.4 + 29.9, (double) units * 0.83 + 4.0, (double) units * 2.41 + 27.4, (double) units * 1.66 + 6.7);
        score += (long) delayCompensationFlightMealRes;
        String gaugeFlightFillRes = VTSFlight.gaugeFlightFill(2524L, 330L);
        notes = notes + (";" + gaugeFlightFillRes);
        long longestStreakFlightSectorRes = VTSFlightJob.longestStreakFlightSector(new ArrayList<>(List.of(78L, 26L, 70L)), 676L);
        score += longestStreakFlightSectorRes;
        long nextOpenDayFlightTaxiRes = VTSFlightSchedule.nextOpenDayFlightTaxi(441L, new ArrayList<>(List.of(2L, 12L, 70L, 17L, 44L)));
        score += nextOpenDayFlightTaxiRes;
        boolean isDueFlightGateRes = VTSFlightSchedule.isDueFlightGate(units * 7L + 9L, units * 1L + 19L, units * 7L + 7L);
        if (isDueFlightGateRes) score += 7L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessFlightStandRes = VTSFlightJob.excessFlightStand(new ArrayList<>(List.of(6L, 12L, 64L, 35L)), 2799L);
        score += excessFlightStandRes;
        String checkFlightHangarNotesRes = VTSFlightValidator.checkFlightHangarNotes(units * 4L + 38L, "F");
        notes = notes + (";" + checkFlightHangarNotesRes);
        long steppedPenaltyFlightRes = VTSFlight.steppedPenaltyFlight(units * 4L + 24L, units * 5L + 26L);
        score += steppedPenaltyFlightRes;
        String respondFlightFareRes = VTSFlightHandler.respondFlightFare("assign", 1430L);
        notes = notes + ("/" + respondFlightFareRes);
        long nextOpenDayFlightDeiceRes = VTSFlightSchedule.nextOpenDayFlightDeice(2174L, new ArrayList<>(List.of(53L, 86L, 8L, 65L)));
        score += nextOpenDayFlightDeiceRes;
        boolean receiveFlightDispatchAcceptsRes = VTSFlightHandler.receiveFlightDispatchAccepts("depart", 1570L, 1590L);
        if (receiveFlightDispatchAcceptsRes) score += 6L;
        double reserveFuelKgFlightApronRes = VTSFlightCalc.reserveFuelKgFlightApron((double) units * 3.27 + 22.2, (double) units * 3.76 + 11.0, (double) units * 3.56 + 20.8);
        score += (long) reserveFuelKgFlightApronRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenFlightBoardingErrorsRes = VTSFlightValidator.screenFlightBoardingErrors(825L, 1935L);
        score += screenFlightBoardingErrorsRes;
        String wrapFlightConnectRes = VTSFlightAdapter.wrapFlightConnect("??", units * 8L + 6L);
        notes = notes + ("/" + wrapFlightConnectRes);
        long prorateFlightDaysRes = VTSFlight.prorateFlightDays(units * 2L + 9L, units * 3L + 2L, units * 1L + 4L);
        score += prorateFlightDaysRes;
        long missedRunsFlightCrewRes = VTSFlightSchedule.missedRunsFlightCrew(2939L, 2894L);
        score += missedRunsFlightCrewRes;
        String rateFlightTowTreeRes = VTSFlightPolicy.rateFlightTowTree(711L, 1776L, 2018L);
        notes = notes + (";" + rateFlightTowTreeRes);
        long compoundFlightPenaltyRes = VTSFlight.compoundFlightPenalty(606L, 669L);
        score += compoundFlightPenaltyRes;
        long ageFlightRes = VTSFlight.ageFlight(units * 1L + 17L, units * 3L + 39L);
        score += ageFlightRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelFlightStandRes = VTSFlightMapper.labelFlightStand("A1", "J");
        notes = notes + ("/" + labelFlightStandRes);
        long carryOverFlightRes = VTSFlight.carryOverFlight(2021L, 2686L, 173L);
        score += carryOverFlightRes;
        long batchCountFlightFuelRes = VTSFlightJob.batchCountFlightFuel(new ArrayList<>(List.of(59L, 68L, 71L)), 2357L);
        score += batchCountFlightFuelRes;
        String summaryFlightLoadRes = VTSFlightMapper.summaryFlightLoad(units * 8L + 39L, "A1", units * 4L + 23L);
        notes = notes + ("," + summaryFlightLoadRes);
        long priceFlightFareRateRes = VTSFlight.priceFlightFareRate(2121L);
        score += priceFlightFareRateRes;
        long longestStreakFlightBlockRes = VTSFlightJob.longestStreakFlightBlock(new ArrayList<>(List.of(79L, 52L, 16L, 49L)), 2629L);
        score += longestStreakFlightBlockRes;
        long handleFlightDispatchAmountRes = VTSFlightHandler.handleFlightDispatchAmount("fuel", units * 9L + 29L, units * 2L + 8L);
        score += handleFlightDispatchAmountRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondFlightBeltWeightRes = VTSFlightHandler.respondFlightBeltWeight("cancel", units * 8L + 16L, units * 8L + 13L);
        score += respondFlightBeltWeightRes;
        String routeFlightHoldMemberRes = VTSFlightPolicy.routeFlightHoldMember(1980L, 1533L, true);
        notes = notes + (";" + routeFlightHoldMemberRes);
        String auditFlightLoungeRes = VTSFlightAuditHook.auditFlightLounge("desk", "batch", 2213L, 754L);
        notes = notes + ("," + auditFlightLoungeRes);
        long envelopeSumFlightHangarRes = VTSFlightAdapter.envelopeSumFlightHangar(new ArrayList<>(List.of(units * 5L + 30L, units * 3L + 2L, units * 9L + 19L, units * 1L + 38L, units * 5L + 1L)));
        score += envelopeSumFlightHangarRes;
        double yieldPerMileFlightTurnRes = VTSFlightCalc.yieldPerMileFlightTurn((double) units * 2.35 + 16.0, (double) units * 2.11 + 4.4);
        score += (long) yieldPerMileFlightTurnRes;
        long luhnFlightReferenceRes = VTSFlight.luhnFlightReference(2379L);
        score += luhnFlightReferenceRes;
        String exportFlightCargoRes = VTSFlightMapper.exportFlightCargo("Y", units * 3L + 9L, "A1", units * 4L + 8L);
        notes = notes + (";" + exportFlightCargoRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailFlightStandRes = VTSFlightAuditHook.trailFlightStand(caseId + "-b", caseId + "-a", units * 3L + 9L, units * 1L + 16L);
        notes = notes + ("/" + trailFlightStandRes);
        double bagExcessFeeFlightBeltRes = VTSFlightCalc.bagExcessFeeFlightBelt((double) units * 3.15 + 19.7, (double) units * 0.53 + 18.5, (double) units * 0.93 + 13.4, (double) units * 2.94 + 19.2);
        score += (long) bagExcessFeeFlightBeltRes;
        String screenFlightLoadNotesRes = VTSFlightValidator.screenFlightLoadNotes(units * 7L + 17L, units * 1L + 30L, "F");
        notes = notes + ("|" + screenFlightLoadNotesRes);
        String severityFlightGateRes = VTSFlightAuditHook.severityFlightGate("agent", 420L, 2918L);
        notes = notes + ("|" + severityFlightGateRes);
        long handleFlightTaxiAmountRes = VTSFlightHandler.handleFlightTaxiAmount("land", 1688L, 416L);
        score += handleFlightTaxiAmountRes;
        String encodeFlightRampRes = VTSFlightAdapter.encodeFlightRamp(units * 3L + 26L);
        notes = notes + ("/" + encodeFlightRampRes);
        long batchCountFlightRampRes = VTSFlightJob.batchCountFlightRamp(new ArrayList<>(List.of(32L, 83L, 67L, 12L)), 1177L);
        score += batchCountFlightRampRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsFlightSlotRes = VTSFlightJob.collapseRepeatsFlightSlot(new ArrayList<>(List.of(units * 4L + 5L, units * 6L + 22L, units * 2L + 22L, units * 2L + 35L, units * 3L + 1L)));
        score += collapseRepeatsFlightSlotRes;
        List<Long> chunkByLoadFlightDeiceRes = VTSFlightJob.chunkByLoadFlightDeice(new ArrayList<>(List.of(37L, 22L, 85L, 76L, 8L)), 2111L);
        score += chunkByLoadFlightDeiceRes.size();
        long screenFlightBeltMaskRes = VTSFlightValidator.screenFlightBeltMask(units * 7L + 31L, units * 6L + 16L);
        score += screenFlightBeltMaskRes;
        long decodeFlightUpliftRes = VTSFlightAdapter.decodeFlightUplift("UPLIFT");
        score += decodeFlightUpliftRes;
        String trailFlightRes = VTSFlight.trailFlight(caseId + "-c", caseId + "-a", units * 9L + 13L, units * 2L + 22L);
        notes = notes + ("|" + trailFlightRes);
        String exportFlightCabinRes = VTSFlightMapper.exportFlightCabin(units * 3L + 34L, "");
        notes = notes + ("," + exportFlightCabinRes);
        long freeUnitFlightRes = VTSFlight.freeUnitFlight(2149L, 722L);
        score += freeUnitFlightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumFlightBagRes = VTSFlightAdapter.envelopeSumFlightBag(new ArrayList<>(List.of(units * 2L + 16L, units * 8L + 34L, units * 7L + 39L)));
        score += envelopeSumFlightBagRes;
        double tripFuelKgFlightApronRes = VTSFlightCalc.tripFuelKgFlightApron((double) units * 3.09 + 5.5, (double) units * 1.29 + 18.2, (double) units * 0.91 + 19.4, (double) units * 2.78 + 7.0);
        score += (long) tripFuelKgFlightApronRes;
        long nextOpenDayFlightBagRes = VTSFlightSchedule.nextOpenDayFlightBag(units * 9L + 17L, new ArrayList<>(List.of(units * 5L + 34L, units * 4L + 31L, units * 2L + 35L, units * 9L + 33L, units * 8L + 3L)));
        score += nextOpenDayFlightBagRes;
        long longestStreakFlightStandRes = VTSFlightJob.longestStreakFlightStand(new ArrayList<>(List.of(28L, 44L, 24L, 60L)), 1858L);
        score += longestStreakFlightStandRes;
        boolean withinLimitFlightRes = VTSFlight.withinLimitFlight((double) units * 2.23 + 18.0, (double) units * 0.92 + 13.4, (double) units * 3.04 + 19.0);
        if (withinLimitFlightRes) score += 4L;
        List<Long> chunkByLoadFlightFuelRes = VTSFlightJob.chunkByLoadFlightFuel(new ArrayList<>(List.of(units * 9L + 2L, units * 9L + 17L, units * 5L + 2L, units * 9L + 15L)), units * 4L + 19L);
        score += chunkByLoadFlightFuelRes.size();
        String absorbFlightBlockRes = VTSFlightHandler.absorbFlightBlock("assign", 777L);
        notes = notes + ("/" + absorbFlightBlockRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketFlightRes = VTSFlight.bucketFlight(2882L, 1457L);
        score += bucketFlightRes;
        String routeFlightCabinLadderRes = VTSFlightPolicy.routeFlightCabinLadder(352L, 761L);
        notes = notes + ("," + routeFlightCabinLadderRes);
        String digestFlightSectorRes = VTSFlightMapper.digestFlightSector("A1", units * 2L + 8L);
        notes = notes + ("/" + digestFlightSectorRes);
        String gradeFlightFuelRes = VTSFlightPolicy.gradeFlightFuel(units * 4L + 26L, units * 4L + 3L, units * 9L + 39L);
        notes = notes + ("/" + gradeFlightFuelRes);
        String receiveFlightRampRes = VTSFlightHandler.receiveFlightRamp("pax", units * 1L + 16L);
        notes = notes + ("|" + receiveFlightRampRes);
        String routeFlightBagRes = VTSFlightPolicy.routeFlightBag(1156L, 2544L, 1100L);
        notes = notes + ("|" + routeFlightBagRes);
        String digestFlightDispatchRes = VTSFlightMapper.digestFlightDispatch("", units * 5L + 13L, units * 8L + 4L);
        notes = notes + ("|" + digestFlightDispatchRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // Flight review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowFlightRes = VTSFlight.checkWindowFlight(2533L, 1549L, 1828L);
        if (checkWindowFlightRes) score += 1L;
        String hysteresisFlightRes = VTSFlight.hysteresisFlight(units * 7L + 19L, caseId + "-c");
        notes = notes + ("/" + hysteresisFlightRes);
        long locateFlightTwinRes = VTSFlight.locateFlightTwin(new ArrayList<>(List.of(74L, 72L, 53L, 4L)), 2631L, 1270L);
        score += locateFlightTwinRes;
        String encodeFlightRadarRes = VTSFlightAdapter.encodeFlightRadar(units * 3L + 23L);
        notes = notes + ("|" + encodeFlightRadarRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewFlight(String caseId, long units) {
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
