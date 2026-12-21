package com.vantersea.ticketingcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoSeatMap: runs every rule and layer of the entity in steps. */
public final class VTSCargoSeatMapReview {
    private VTSCargoSeatMapReview() {}

    // CargoSeatMap review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoSeatMapPriorityRes = VTSCargoSeatMap.weighCargoSeatMapPriority(1782L, 284L, 1880L, false);
        score += weighCargoSeatMapPriorityRes;
        long runningBalanceCargoSeatMapManifestRes = VTSCargoSeatMapJob.runningBalanceCargoSeatMapManifest(new ArrayList<>(List.of(63L, 38L, 64L, 17L, 4L)), 1055L);
        score += runningBalanceCargoSeatMapManifestRes;
        long nextOpenDayCargoSeatMapSectorRes = VTSCargoSeatMapSchedule.nextOpenDayCargoSeatMapSector(644L, new ArrayList<>(List.of(67L, 44L, 87L, 47L, 84L)));
        score += nextOpenDayCargoSeatMapSectorRes;
        String stampCargoSeatMapRadarMealRes = VTSCargoSeatMapAuditHook.stampCargoSeatMapRadarMeal("ops", "agent", 137L, 2627L);
        notes = notes + ("," + stampCargoSeatMapRadarMealRes);
        String routeCargoSeatMapTaxiRes = VTSCargoSeatMapPolicy.routeCargoSeatMapTaxi(units * 8L + 6L, units * 9L + 31L, units * 5L + 22L);
        notes = notes + (";" + routeCargoSeatMapTaxiRes);
        long nextOpenDayCargoSeatMapApronRes = VTSCargoSeatMapSchedule.nextOpenDayCargoSeatMapApron(units * 3L + 20L, new ArrayList<>(List.of(units * 7L + 36L, units * 8L + 30L, units * 9L + 12L)));
        score += nextOpenDayCargoSeatMapApronRes;
        String negotiateCargoSeatMapKioskRes = VTSCargoSeatMapAdapter.negotiateCargoSeatMapKiosk(92L, "LIVE");
        notes = notes + (";" + negotiateCargoSeatMapKioskRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoSeatMapCabinRes = VTSCargoSeatMapAuditHook.stampCargoSeatMapCabin("batch", "desk", 238L, 880L);
        notes = notes + ("," + stampCargoSeatMapCabinRes);
        long windowCargoSeatMapMeanRes = VTSCargoSeatMap.windowCargoSeatMapMean(new ArrayList<>(List.of(51L, 19L, 61L, 14L, 53L)), 2430L);
        score += windowCargoSeatMapMeanRes;
        boolean screenCargoSeatMapApronOkRes = VTSCargoSeatMapValidator.screenCargoSeatMapApronOk(750L, 826L);
        if (screenCargoSeatMapApronOkRes) score += 2L;
        long netDifferenceCargoSeatMapRes = VTSCargoSeatMap.netDifferenceCargoSeatMap(new ArrayList<>(List.of(units * 2L + 8L, units * 3L + 11L, units * 7L + 24L, units * 7L + 22L)), new ArrayList<>(List.of(units * 7L + 33L, units * 7L + 32L, units * 2L + 4L)), units * 5L + 32L);
        score += netDifferenceCargoSeatMapRes;
        long validateCargoSeatMapBlockErrorsRes = VTSCargoSeatMapValidator.validateCargoSeatMapBlockErrors(1638L, "WIDE");
        score += validateCargoSeatMapBlockErrorsRes;
        String severityCargoSeatMapTailRes = VTSCargoSeatMapAuditHook.severityCargoSeatMapTail("desk", 590L, 855L);
        notes = notes + ("|" + severityCargoSeatMapTailRes);
        long trendCargoSeatMapOutlookRes = VTSCargoSeatMap.trendCargoSeatMapOutlook(new ArrayList<>(List.of(77L, 88L, 7L)), 258L);
        score += trendCargoSeatMapOutlookRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoSeatMapRadarRes = VTSCargoSeatMapAuditHook.stampCargoSeatMapRadar(caseId + "-b", caseId + "-b", units * 1L + 14L, units * 7L + 27L);
        notes = notes + ("," + stampCargoSeatMapRadarRes);
        String routeCargoSeatMapPushbackTreeRes = VTSCargoSeatMapPolicy.routeCargoSeatMapPushbackTree(1217L, 1526L, 1486L);
        notes = notes + ("|" + routeCargoSeatMapPushbackTreeRes);
        String reactCargoSeatMapFuelStrictRes = VTSCargoSeatMapHandler.reactCargoSeatMapFuelStrict("kiosk", 1523L, 11L);
        notes = notes + ("|" + reactCargoSeatMapFuelStrictRes);
        double loadFactorPctCargoSeatMapWeatherRes = VTSCargoSeatMapCalc.loadFactorPctCargoSeatMapWeather((double) units * 2.58 + 5.1, (double) units * 0.6 + 26.5);
        score += (long) loadFactorPctCargoSeatMapWeatherRes;
        List<Long> chunkByLoadCargoSeatMapTowRes = VTSCargoSeatMapJob.chunkByLoadCargoSeatMapTow(new ArrayList<>(List.of(3L, 28L, 1L)), 812L);
        score += chunkByLoadCargoSeatMapTowRes.size();
        String snapshotCargoSeatMapRerouteRes = VTSCargoSeatMapMapper.snapshotCargoSeatMapReroute("WIDE", units * 9L + 22L);
        notes = notes + ("/" + snapshotCargoSeatMapRerouteRes);
        double crewDutyHoursCargoSeatMapSectorRes = VTSCargoSeatMapCalc.crewDutyHoursCargoSeatMapSector((double) units * 1.89 + 11.2, (double) units * 1.53 + 20.6, (double) units * 3.8 + 12.6);
        score += (long) crewDutyHoursCargoSeatMapSectorRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoSeatMapGateRes = VTSCargoSeatMapSchedule.nextRunCargoSeatMapGate(2144L);
        score += nextRunCargoSeatMapGateRes;
        String windowForCargoSeatMapRes = VTSCargoSeatMap.windowForCargoSeatMap(1297L, 5L);
        notes = notes + ("," + windowForCargoSeatMapRes);
        long unmatchedCargoSeatMapRes = VTSCargoSeatMap.unmatchedCargoSeatMap(new ArrayList<>(List.of(82L, 33L, 61L, 39L)), new ArrayList<>(List.of(81L, 67L, 58L)), 1234L);
        score += unmatchedCargoSeatMapRes;
        long countSwitchesCargoSeatMapRes = VTSCargoSeatMap.countSwitchesCargoSeatMap(new ArrayList<>(List.of(units * 5L + 37L, units * 9L + 29L, units * 5L + 11L)));
        score += countSwitchesCargoSeatMapRes;
        long inspectCargoSeatMapSectorErrorsRes = VTSCargoSeatMapValidator.inspectCargoSeatMapSectorErrors(units * 3L + 8L, "NARROW");
        score += inspectCargoSeatMapSectorErrorsRes;
        double delayCompensationCargoSeatMapFareRes = VTSCargoSeatMapCalc.delayCompensationCargoSeatMapFare((double) units * 1.0 + 10.2, (double) units * 3.48 + 7.8, (double) units * 2.77 + 6.5, (double) units * 1.21 + 21.7, (double) units * 1.54 + 20.2);
        score += (long) delayCompensationCargoSeatMapFareRes;
        boolean inspectCargoSeatMapStandRes = VTSCargoSeatMapValidator.inspectCargoSeatMapStand(21L, "NARROW");
        if (inspectCargoSeatMapStandRes) score += 1L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoSeatMapUpgradeRes = VTSCargoSeatMapJob.longestStreakCargoSeatMapUpgrade(new ArrayList<>(List.of(units * 4L + 22L, units * 7L + 27L, units * 1L + 30L, units * 8L + 21L)), units * 6L + 32L);
        score += longestStreakCargoSeatMapUpgradeRes;
        long spreadOfCargoSeatMapMileageRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapMileage(new ArrayList<>(List.of(units * 9L + 32L, units * 6L + 28L, units * 1L + 10L, units * 1L + 10L, units * 3L + 28L)));
        score += spreadOfCargoSeatMapMileageRes;
        String vetCargoSeatMapKioskNotesRes = VTSCargoSeatMapValidator.vetCargoSeatMapKioskNotes(1132L, "NARROW");
        notes = notes + ("/" + vetCargoSeatMapKioskNotesRes);
        double reserveFuelKgCargoSeatMapCrewStandRes = VTSCargoSeatMapCalc.reserveFuelKgCargoSeatMapCrewStand((double) units * 0.8 + 3.5, (double) units * 2.01 + 3.9, (double) units * 1.46 + 3.5);
        score += (long) reserveFuelKgCargoSeatMapCrewStandRes;
        String exportCargoSeatMapMileageRes = VTSCargoSeatMapMapper.exportCargoSeatMapMileage("WIDE", units * 1L + 36L);
        notes = notes + ("|" + exportCargoSeatMapMileageRes);
        List<Long> apportionCargoSeatMapLinesRes = VTSCargoSeatMap.apportionCargoSeatMapLines(2427L, new ArrayList<>(List.of(43L, 45L, 56L)));
        score += apportionCargoSeatMapLinesRes.size();
        long headroomCargoSeatMapRes = VTSCargoSeatMap.headroomCargoSeatMap(units * 4L + 8L, units * 9L + 22L);
        score += headroomCargoSeatMapRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCargoSeatMapPushbackRes = VTSCargoSeatMapMapper.summaryCargoSeatMapPushback(units * 6L + 6L, "NARROW");
        notes = notes + (";" + summaryCargoSeatMapPushbackRes);
        boolean absorbCargoSeatMapConnectAcceptsRes = VTSCargoSeatMapHandler.absorbCargoSeatMapConnectAccepts("publish", units * 6L + 7L, units * 8L + 6L);
        if (absorbCargoSeatMapConnectAcceptsRes) score += 7L;
        long missedRunsCargoSeatMapBlockRes = VTSCargoSeatMapSchedule.missedRunsCargoSeatMapBlock(1792L, 1199L);
        score += missedRunsCargoSeatMapBlockRes;
        boolean canProcessCargoSeatMapRes = VTSCargoSeatMap.canProcessCargoSeatMap(units * 4L + 18L, units * 2L + 34L, units * 1L + 28L);
        if (canProcessCargoSeatMapRes) score += 7L;
        String receiveCargoSeatMapBagStrictRes = VTSCargoSeatMapHandler.receiveCargoSeatMapBagStrict("publish", 1857L, 17L);
        notes = notes + ("," + receiveCargoSeatMapBagStrictRes);
        String encodeCargoSeatMapTailRes = VTSCargoSeatMapAdapter.encodeCargoSeatMapTail(units * 3L + 29L);
        notes = notes + (";" + encodeCargoSeatMapTailRes);
        String absorbCargoSeatMapCouponStrictRes = VTSCargoSeatMapHandler.absorbCargoSeatMapCouponStrict("swap", 721L, 14L);
        notes = notes + ("|" + absorbCargoSeatMapCouponStrictRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactCargoSeatMapSlotAcceptsRes = VTSCargoSeatMapHandler.reactCargoSeatMapSlotAccepts("gate", 112L, 1281L);
        if (reactCargoSeatMapSlotAcceptsRes) score += 6L;
        boolean inspectCargoSeatMapTurnOkRes = VTSCargoSeatMapValidator.inspectCargoSeatMapTurnOk(2319L, "??");
        if (inspectCargoSeatMapTurnOkRes) score += 9L;
        String decideCargoSeatMapHoldTreeRes = VTSCargoSeatMapPolicy.decideCargoSeatMapHoldTree(1290L, 1397L, 1404L);
        notes = notes + ("/" + decideCargoSeatMapHoldTreeRes);
        String encodeCargoSeatMapCabinRes = VTSCargoSeatMapAdapter.encodeCargoSeatMapCabin(2840L);
        notes = notes + ("|" + encodeCargoSeatMapCabinRes);
        String decideCargoSeatMapUpgradeRes = VTSCargoSeatMapPolicy.decideCargoSeatMapUpgrade(1911L, 1589L, 715L);
        notes = notes + (";" + decideCargoSeatMapUpgradeRes);
        String snapshotCargoSeatMapDeiceRes = VTSCargoSeatMapMapper.snapshotCargoSeatMapDeice("NARROW", units * 4L + 28L);
        notes = notes + ("/" + snapshotCargoSeatMapDeiceRes);
        boolean vetCargoSeatMapBeltOkRes = VTSCargoSeatMapValidator.vetCargoSeatMapBeltOk(2722L, 976L);
        if (vetCargoSeatMapBeltOkRes) score += 4L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoSeatMapCargoTreeRes = VTSCargoSeatMapPolicy.decideCargoSeatMapCargoTree(2535L, 1437L, 813L);
        notes = notes + ("," + decideCargoSeatMapCargoTreeRes);
        long bandIndexCargoSeatMapRes = VTSCargoSeatMap.bandIndexCargoSeatMap(477L, new ArrayList<>(List.of(37L, 69L, 78L, 16L)));
        score += bandIndexCargoSeatMapRes;
        long nextRunCargoSeatMapFuelRes = VTSCargoSeatMapSchedule.nextRunCargoSeatMapFuel(units * 8L + 39L);
        score += nextRunCargoSeatMapFuelRes;
        long sampledSumCargoSeatMapBeltRes = VTSCargoSeatMapJob.sampledSumCargoSeatMapBelt(new ArrayList<>(List.of(units * 9L + 14L, units * 3L + 25L, units * 8L + 23L)));
        score += sampledSumCargoSeatMapBeltRes;
        long runningBalanceCargoSeatMapBagRes = VTSCargoSeatMapJob.runningBalanceCargoSeatMapBag(new ArrayList<>(List.of(48L, 52L, 3L, 28L)), 40L);
        score += runningBalanceCargoSeatMapBagRes;
        List<Long> tallyBandsCargoSeatMapStandRes = VTSCargoSeatMapJob.tallyBandsCargoSeatMapStand(new ArrayList<>(List.of(units * 6L + 29L, units * 9L + 9L, units * 7L + 5L, units * 7L + 40L, units * 7L + 24L)));
        score += tallyBandsCargoSeatMapStandRes.size();
        long sampledSumCargoSeatMapWeatherRes = VTSCargoSeatMapJob.sampledSumCargoSeatMapWeather(new ArrayList<>(List.of(units * 8L + 30L, units * 3L + 11L, units * 3L + 35L, units * 5L + 5L)));
        score += sampledSumCargoSeatMapWeatherRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoSeatMapPaxRes = VTSCargoSeatMapSchedule.missedRunsCargoSeatMapPax(units * 8L + 1L, units * 7L + 16L);
        score += missedRunsCargoSeatMapPaxRes;
        String auditCargoSeatMapCabinRes = VTSCargoSeatMapAuditHook.auditCargoSeatMapCabin(caseId + "-d", caseId + "-a", units * 1L + 14L, units * 1L + 30L);
        notes = notes + ("," + auditCargoSeatMapCabinRes);
        long discountCargoSeatMapRes = VTSCargoSeatMap.discountCargoSeatMap(2814L, 2941L, false);
        score += discountCargoSeatMapRes;
        double takeoffMassKgCargoSeatMapRadarRes = VTSCargoSeatMapCalc.takeoffMassKgCargoSeatMapRadar((double) units * 0.52 + 9.8, (double) units * 1.72 + 11.1, (double) units * 2.08 + 12.9, (double) units * 2.35 + 15.9);
        score += (long) takeoffMassKgCargoSeatMapRadarRes;
        double deiceFluidLitresCargoSeatMapRampRes = VTSCargoSeatMapCalc.deiceFluidLitresCargoSeatMapRamp((double) units * 3.1 + 7.1, (double) units * 2.91 + 4.8, (double) units * 0.9 + 11.2);
        score += (long) deiceFluidLitresCargoSeatMapRampRes;
        long smoothCargoSeatMapDemandRes = VTSCargoSeatMap.smoothCargoSeatMapDemand(new ArrayList<>(List.of(10L, 31L, 62L, 7L, 33L)));
        score += smoothCargoSeatMapDemandRes;
        String slotForCargoSeatMapRes = VTSCargoSeatMap.slotForCargoSeatMap(units * 5L + 31L, units * 4L + 15L);
        notes = notes + ("|" + slotForCargoSeatMapRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String calendarCargoSeatMapRes = VTSCargoSeatMap.calendarCargoSeatMap(units * 3L + 15L, units * 2L + 22L);
        notes = notes + ("|" + calendarCargoSeatMapRes);
        boolean flagRepeatCargoSeatMapRes = VTSCargoSeatMap.flagRepeatCargoSeatMap(new ArrayList<>(List.of(units * 1L + 4L, units * 1L + 16L, units * 7L + 11L, units * 5L + 3L, units * 9L + 15L)), units * 8L + 37L, units * 3L + 2L);
        if (flagRepeatCargoSeatMapRes) score += 6L;
        long priceCargoSeatMapBlockWeightRes = VTSCargoSeatMap.priceCargoSeatMapBlockWeight(191L);
        score += priceCargoSeatMapBlockWeightRes;
        String negotiateCargoSeatMapSlottingRes = VTSCargoSeatMapAdapter.negotiateCargoSeatMapSlotting(1081L, "PAX");
        notes = notes + ("/" + negotiateCargoSeatMapSlottingRes);
        long excessCargoSeatMapRerouteRes = VTSCargoSeatMapJob.excessCargoSeatMapReroute(new ArrayList<>(List.of(units * 9L + 33L, units * 8L + 14L, units * 9L + 11L)), units * 1L + 26L);
        score += excessCargoSeatMapRerouteRes;
        long compoundCargoSeatMapPenaltyRes = VTSCargoSeatMap.compoundCargoSeatMapPenalty(1205L, 1407L);
        score += compoundCargoSeatMapPenaltyRes;
        String summaryCargoSeatMapWeatherRes = VTSCargoSeatMapMapper.summaryCargoSeatMapWeather("NARROW", units * 3L + 26L);
        notes = notes + ("," + summaryCargoSeatMapWeatherRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoSeatMapBagRes = VTSCargoSeatMapJob.excessCargoSeatMapBag(new ArrayList<>(List.of(42L, 53L, 66L, 69L, 10L)), 113L);
        score += excessCargoSeatMapBagRes;
        String negotiateCargoSeatMapUpliftRes = VTSCargoSeatMapAdapter.negotiateCargoSeatMapUplift(2128L, "CARGO");
        notes = notes + (";" + negotiateCargoSeatMapUpliftRes);
        double yieldPerMileCargoSeatMapTowRes = VTSCargoSeatMapCalc.yieldPerMileCargoSeatMapTow((double) units * 2.01 + 28.5, (double) units * 1.69 + 14.8);
        score += (long) yieldPerMileCargoSeatMapTowRes;
        long spreadOfCargoSeatMapStandRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapStand(new ArrayList<>(List.of(54L, 50L, 52L)));
        score += spreadOfCargoSeatMapStandRes;
        double reserveFuelKgCargoSeatMapCrewRes = VTSCargoSeatMapCalc.reserveFuelKgCargoSeatMapCrew((double) units * 3.52 + 22.9, (double) units * 2.06 + 26.5, (double) units * 1.18 + 1.3);
        score += (long) reserveFuelKgCargoSeatMapCrewRes;
        List<Long> tallyBandsCargoSeatMapLoungeRes = VTSCargoSeatMapJob.tallyBandsCargoSeatMapLounge(new ArrayList<>(List.of(units * 5L + 27L, units * 2L + 7L, units * 6L + 28L, units * 8L + 29L)));
        score += tallyBandsCargoSeatMapLoungeRes.size();
        long decodeCargoSeatMapGateRes = VTSCargoSeatMapAdapter.decodeCargoSeatMapGate("PUSHBACK");
        score += decodeCargoSeatMapGateRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoSeatMapGateRes = VTSCargoSeatMapSchedule.windowNowCargoSeatMapGate(2431L, 640L);
        notes = notes + ("/" + windowNowCargoSeatMapGateRes);
        long nextOpenDayCargoSeatMapMileageRes = VTSCargoSeatMapSchedule.nextOpenDayCargoSeatMapMileage(units * 2L + 7L, new ArrayList<>(List.of(units * 3L + 25L, units * 6L + 15L, units * 6L + 19L, units * 4L + 12L)));
        score += nextOpenDayCargoSeatMapMileageRes;
        String decideCargoSeatMapBlockMemberRes = VTSCargoSeatMapPolicy.decideCargoSeatMapBlockMember(431L, 1821L, true);
        notes = notes + ("/" + decideCargoSeatMapBlockMemberRes);
        long checkCargoSeatMapLoadErrorsRes = VTSCargoSeatMapValidator.checkCargoSeatMapLoadErrors(1404L, "NARROW");
        score += checkCargoSeatMapLoadErrorsRes;
        long decayedCargoSeatMapBalanceRes = VTSCargoSeatMap.decayedCargoSeatMapBalance(2308L, 2103L);
        score += decayedCargoSeatMapBalanceRes;
        long stepsPassedCargoSeatMapRes = VTSCargoSeatMap.stepsPassedCargoSeatMap(744L, new ArrayList<>(List.of(39L, 79L, 24L)));
        score += stepsPassedCargoSeatMapRes;
        String classifyCargoSeatMapLoadRes = VTSCargoSeatMap.classifyCargoSeatMapLoad((double) units * 1.15 + 16.4, (double) units * 3.52 + 2.9, (double) units * 0.93 + 1.9);
        notes = notes + (";" + classifyCargoSeatMapLoadRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoSeatMapGalleyRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapGalley(new ArrayList<>(List.of(units * 1L + 25L, units * 8L + 5L, units * 5L + 3L, units * 8L + 2L, units * 6L + 24L)));
        score += spreadOfCargoSeatMapGalleyRes;
        long envelopeSumCargoSeatMapPalletRes = VTSCargoSeatMapAdapter.envelopeSumCargoSeatMapPallet(new ArrayList<>(List.of(units * 5L + 30L, units * 2L + 28L, units * 3L + 23L, units * 8L + 4L)));
        score += envelopeSumCargoSeatMapPalletRes;
        String rateCargoSeatMapKioskMemberRes = VTSCargoSeatMapPolicy.rateCargoSeatMapKioskMember(2613L, 1489L, false);
        notes = notes + ("|" + rateCargoSeatMapKioskMemberRes);
        double deiceFluidLitresCargoSeatMapTowRes = VTSCargoSeatMapCalc.deiceFluidLitresCargoSeatMapTow((double) units * 2.7 + 4.3, (double) units * 3.32 + 27.9, (double) units * 1.98 + 26.9);
        score += (long) deiceFluidLitresCargoSeatMapTowRes;
        String exportCargoSeatMapPaxRes = VTSCargoSeatMapMapper.exportCargoSeatMapPax(units * 4L + 8L, "WIDE");
        notes = notes + (";" + exportCargoSeatMapPaxRes);
        double deiceFluidLitresCargoSeatMapMealRes = VTSCargoSeatMapCalc.deiceFluidLitresCargoSeatMapMeal((double) units * 2.05 + 6.2, (double) units * 0.8 + 5.1, (double) units * 3.28 + 17.1);
        score += (long) deiceFluidLitresCargoSeatMapMealRes;
        long spreadOfCargoSeatMapPaxRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapPax(new ArrayList<>(List.of(units * 7L + 17L, units * 6L + 7L, units * 8L + 4L)));
        score += spreadOfCargoSeatMapPaxRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoSeatMapStandRes = VTSCargoSeatMapCalc.turnBufferMinCargoSeatMapStand((double) units * 3.13 + 22.6, (double) units * 0.97 + 2.8, (double) units * 1.32 + 24.2, (double) units * 2.55 + 12.6);
        score += (long) turnBufferMinCargoSeatMapStandRes;
        String hysteresisCargoSeatMapRes = VTSCargoSeatMap.hysteresisCargoSeatMap(343L, "desk");
        notes = notes + ("|" + hysteresisCargoSeatMapRes);
        String rateCargoSeatMapTailScoreRes = VTSCargoSeatMapPolicy.rateCargoSeatMapTailScore(units * 1L + 30L, units * 8L + 25L, units * 4L + 39L);
        notes = notes + ("," + rateCargoSeatMapTailScoreRes);
        String wrapCargoSeatMapCrewRes = VTSCargoSeatMapAdapter.wrapCargoSeatMapCrew("HANGAR", 1556L);
        notes = notes + ("/" + wrapCargoSeatMapCrewRes);
        long decodeCargoSeatMapRampRes = VTSCargoSeatMapAdapter.decodeCargoSeatMapRamp("DEICE");
        score += decodeCargoSeatMapRampRes;
        long vetCargoSeatMapManifestErrorsRes = VTSCargoSeatMapValidator.vetCargoSeatMapManifestErrors(units * 8L + 36L, units * 8L + 15L);
        score += vetCargoSeatMapManifestErrorsRes;
        long spreadOfCargoSeatMapCargoRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapCargo(new ArrayList<>(List.of(52L, 67L, 19L)));
        score += spreadOfCargoSeatMapCargoRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoSeatMapCabinRes = VTSCargoSeatMapHandler.handleCargoSeatMapCabin("swap", units * 1L + 27L);
        notes = notes + ("," + handleCargoSeatMapCabinRes);
        String screenCargoSeatMapPaxNotesRes = VTSCargoSeatMapValidator.screenCargoSeatMapPaxNotes(585L, 2737L);
        notes = notes + ("|" + screenCargoSeatMapPaxNotesRes);
        String wrapCargoSeatMapPaxRes = VTSCargoSeatMapAdapter.wrapCargoSeatMapPax("MILEAGE", units * 4L + 2L);
        notes = notes + (";" + wrapCargoSeatMapPaxRes);
        boolean inspectCargoSeatMapDispatchRes = VTSCargoSeatMapValidator.inspectCargoSeatMapDispatch(21L, "NARROW");
        if (inspectCargoSeatMapDispatchRes) score += 8L;
        double tripFuelKgCargoSeatMapLoungeRes = VTSCargoSeatMapCalc.tripFuelKgCargoSeatMapLounge((double) units * 1.35 + 5.4, (double) units * 3.04 + 7.0, (double) units * 1.16 + 2.1, (double) units * 0.77 + 5.3);
        score += (long) tripFuelKgCargoSeatMapLoungeRes;
        String judgeCargoSeatMapCouponScoreRes = VTSCargoSeatMapPolicy.judgeCargoSeatMapCouponScore(843L, 481L, 297L);
        notes = notes + ("," + judgeCargoSeatMapCouponScoreRes);
        long escalateCargoSeatMapRes = VTSCargoSeatMap.escalateCargoSeatMap(units * 4L + 1L, units * 4L + 26L);
        score += escalateCargoSeatMapRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCargoSeatMapTaxiRes = VTSCargoSeatMapHandler.handleCargoSeatMapTaxi("unknown", 661L);
        notes = notes + (";" + handleCargoSeatMapTaxiRes);
        long receiveCargoSeatMapGalleyWeightRes = VTSCargoSeatMapHandler.receiveCargoSeatMapGalleyWeight("unknown", units * 6L + 8L, units * 1L + 24L);
        score += receiveCargoSeatMapGalleyWeightRes;
        String exportCargoSeatMapConnectRes = VTSCargoSeatMapMapper.exportCargoSeatMapConnect(units * 1L + 15L, "WIDE");
        notes = notes + ("," + exportCargoSeatMapConnectRes);
        String exportCargoSeatMapFareRes = VTSCargoSeatMapMapper.exportCargoSeatMapFare("NARROW", units * 5L + 34L);
        notes = notes + ("," + exportCargoSeatMapFareRes);
        long batchCountCargoSeatMapHoldRes = VTSCargoSeatMapJob.batchCountCargoSeatMapHold(new ArrayList<>(List.of(58L, 71L, 58L, 82L, 50L)), 44L);
        score += batchCountCargoSeatMapHoldRes;
        String checkCargoSeatMapTailVerdictRes = VTSCargoSeatMapValidator.checkCargoSeatMapTailVerdict(480L, "NARROW");
        notes = notes + ("/" + checkCargoSeatMapTailVerdictRes);
        long freeUnitCargoSeatMapRes = VTSCargoSeatMap.freeUnitCargoSeatMap(1153L, 899L);
        score += freeUnitCargoSeatMapRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isEligibleCargoSeatMapRes = VTSCargoSeatMap.isEligibleCargoSeatMap(1646L, 1885L, 1608L);
        if (isEligibleCargoSeatMapRes) score += 4L;
        String snapshotCargoSeatMapTaxiRes = VTSCargoSeatMapMapper.snapshotCargoSeatMapTaxi("NARROW", units * 8L + 31L);
        notes = notes + ("/" + snapshotCargoSeatMapTaxiRes);
        double deiceFluidLitresCargoSeatMapDeiceRes = VTSCargoSeatMapCalc.deiceFluidLitresCargoSeatMapDeice((double) units * 1.02 + 26.1, (double) units * 2.79 + 25.8, (double) units * 2.26 + 1.8);
        score += (long) deiceFluidLitresCargoSeatMapDeiceRes;
        long runningBalanceCargoSeatMapBeltRes = VTSCargoSeatMapJob.runningBalanceCargoSeatMapBelt(new ArrayList<>(List.of(81L, 21L, 3L)), 1115L);
        score += runningBalanceCargoSeatMapBeltRes;
        long spreadOfCargoSeatMapTowRes = VTSCargoSeatMapJob.spreadOfCargoSeatMapTow(new ArrayList<>(List.of(units * 7L + 2L, units * 4L + 35L, units * 7L + 25L)));
        score += spreadOfCargoSeatMapTowRes;
        boolean isDueCargoSeatMapDeiceRes = VTSCargoSeatMapSchedule.isDueCargoSeatMapDeice(units * 3L + 24L, units * 3L + 13L, units * 5L + 12L);
        if (isDueCargoSeatMapDeiceRes) score += 1L;
        boolean inspectCargoSeatMapMileageOkRes = VTSCargoSeatMapValidator.inspectCargoSeatMapMileageOk(units * 3L + 40L, "WIDE");
        if (inspectCargoSeatMapMileageOkRes) score += 5L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoSeatMapRes = VTSCargoSeatMap.trimmedAverageCargoSeatMap(new ArrayList<>(List.of(31L, 46L, 68L)), new ArrayList<>(List.of(85L, 56L, 87L, 62L)));
        score += trimmedAverageCargoSeatMapRes;
        long backoffCargoSeatMapRes = VTSCargoSeatMap.backoffCargoSeatMap(344L, 1714L, 1399L);
        score += backoffCargoSeatMapRes;
        String gradeCargoSeatMapStandMemberRes = VTSCargoSeatMapPolicy.gradeCargoSeatMapStandMember(2808L, 1638L, false);
        notes = notes + ("," + gradeCargoSeatMapStandMemberRes);
        String summaryCargoSeatMapLoungeRes = VTSCargoSeatMapMapper.summaryCargoSeatMapLounge("NARROW", units * 2L + 25L);
        notes = notes + ("|" + summaryCargoSeatMapLoungeRes);
        String routeCargoSeatMapCabinMemberRes = VTSCargoSeatMapPolicy.routeCargoSeatMapCabinMember(units * 1L + 27L, units * 9L + 38L, (units % 2L) == 1L);
        notes = notes + ("/" + routeCargoSeatMapCabinMemberRes);
        String classifyCargoSeatMapCargoMemberRes = VTSCargoSeatMapPolicy.classifyCargoSeatMapCargoMember(units * 5L + 39L, units * 1L + 9L, (units % 2L) == 0L);
        notes = notes + ("|" + classifyCargoSeatMapCargoMemberRes);
        String negotiateCargoSeatMapWeatherRes = VTSCargoSeatMapAdapter.negotiateCargoSeatMapWeather(1093L, "LIVE");
        notes = notes + ("," + negotiateCargoSeatMapWeatherRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean validateCargoSeatMapPaxRes = VTSCargoSeatMapValidator.validateCargoSeatMapPax(707L, "NARROW");
        if (validateCargoSeatMapPaxRes) score += 3L;
        String auditCargoSeatMapRes = VTSCargoSeatMap.auditCargoSeatMap(caseId + "-a", caseId + "-a", units * 4L + 11L, units * 5L + 22L);
        notes = notes + ("," + auditCargoSeatMapRes);
        boolean receiveCargoSeatMapCargoAcceptsRes = VTSCargoSeatMapHandler.receiveCargoSeatMapCargoAccepts("unknown", units * 9L + 10L, units * 5L + 28L);
        if (receiveCargoSeatMapCargoAcceptsRes) score += 7L;
        long decodeCargoSeatMapLoadRes = VTSCargoSeatMapAdapter.decodeCargoSeatMapLoad("CARGO");
        score += decodeCargoSeatMapLoadRes;
        double bagExcessFeeCargoSeatMapSlottingRes = VTSCargoSeatMapCalc.bagExcessFeeCargoSeatMapSlotting((double) units * 2.63 + 16.2, (double) units * 2.11 + 26.3, (double) units * 3.09 + 13.7, (double) units * 3.95 + 9.9);
        score += (long) bagExcessFeeCargoSeatMapSlottingRes;
        boolean isDueCargoSeatMapUpgradeRes = VTSCargoSeatMapSchedule.isDueCargoSeatMapUpgrade(units * 5L + 24L, units * 1L + 22L, units * 9L + 4L);
        if (isDueCargoSeatMapUpgradeRes) score += 5L;
        String screenCargoSeatMapLoungeNotesRes = VTSCargoSeatMapValidator.screenCargoSeatMapLoungeNotes(units * 5L + 39L, "NARROW");
        notes = notes + ("/" + screenCargoSeatMapLoungeNotesRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoSeatMapRadarRes = VTSCargoSeatMapJob.sampledSumCargoSeatMapRadar(new ArrayList<>(List.of(88L, 72L, 73L)));
        score += sampledSumCargoSeatMapRadarRes;
        double reserveFuelKgCargoSeatMapDeiceCargoRes = VTSCargoSeatMapCalc.reserveFuelKgCargoSeatMapDeiceCargo((double) units * 0.85 + 21.1, (double) units * 0.87 + 8.4, (double) units * 1.24 + 7.3);
        score += (long) reserveFuelKgCargoSeatMapDeiceCargoRes;
        long runningBalanceCargoSeatMapHangarRes = VTSCargoSeatMapJob.runningBalanceCargoSeatMapHangar(new ArrayList<>(List.of(24L, 31L, 44L, 15L, 70L)), 911L);
        score += runningBalanceCargoSeatMapHangarRes;
        boolean checkWindowCargoSeatMapRes = VTSCargoSeatMap.checkWindowCargoSeatMap(346L, 392L, 1986L);
        if (checkWindowCargoSeatMapRes) score += 8L;
        String decideCargoSeatMapKioskRes = VTSCargoSeatMapPolicy.decideCargoSeatMapKiosk(992L, 343L, 247L);
        notes = notes + ("," + decideCargoSeatMapKioskRes);
        boolean screenCargoSeatMapTailOkRes = VTSCargoSeatMapValidator.screenCargoSeatMapTailOk(units * 6L + 25L, "??");
        if (screenCargoSeatMapTailOkRes) score += 2L;
        String snapshotCargoSeatMapTurnRes = VTSCargoSeatMapMapper.snapshotCargoSeatMapTurn("NARROW", units * 5L + 17L);
        notes = notes + ("," + snapshotCargoSeatMapTurnRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoSeatMapTailMemberRes = VTSCargoSeatMapPolicy.classifyCargoSeatMapTailMember(units * 7L + 34L, units * 3L + 32L, (units % 2L) == 0L);
        notes = notes + ("|" + classifyCargoSeatMapTailMemberRes);
        List<Long> chunkByLoadCargoSeatMapCargoRes = VTSCargoSeatMapJob.chunkByLoadCargoSeatMapCargo(new ArrayList<>(List.of(units * 1L + 29L, units * 3L + 34L, units * 3L + 24L, units * 7L + 24L, units * 5L + 3L)), units * 4L + 14L);
        score += chunkByLoadCargoSeatMapCargoRes.size();
        long parityCargoSeatMapRes = VTSCargoSeatMap.parityCargoSeatMap(units * 6L + 8L);
        score += parityCargoSeatMapRes;
        double reserveFuelKgCargoSeatMapDeiceRes = VTSCargoSeatMapCalc.reserveFuelKgCargoSeatMapDeice((double) units * 3.4 + 10.5, (double) units * 0.82 + 15.3, (double) units * 3.02 + 8.2);
        score += (long) reserveFuelKgCargoSeatMapDeiceRes;
        String severityCargoSeatMapTaxiRes = VTSCargoSeatMapAuditHook.severityCargoSeatMapTaxi("ops", 1619L, 2041L);
        notes = notes + ("|" + severityCargoSeatMapTaxiRes);
        long staggerCargoSeatMapRes = VTSCargoSeatMap.staggerCargoSeatMap(units * 7L + 8L, units * 5L + 25L, units * 8L + 10L);
        score += staggerCargoSeatMapRes;
        long missedRunsCargoSeatMapWeatherRes = VTSCargoSeatMapSchedule.missedRunsCargoSeatMapWeather(666L, 647L);
        score += missedRunsCargoSeatMapWeatherRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCargoSeatMapRes = VTSCargoSeatMap.ageCargoSeatMap(units * 1L + 26L, units * 1L + 37L);
        score += ageCargoSeatMapRes;
        long locateCargoSeatMapTwinRes = VTSCargoSeatMap.locateCargoSeatMapTwin(new ArrayList<>(List.of(units * 3L + 27L, units * 7L + 11L, units * 1L + 29L, units * 8L + 40L, units * 3L + 12L)), units * 8L + 23L, units * 2L + 37L);
        score += locateCargoSeatMapTwinRes;
        long nearestCargoSeatMapPointRes = VTSCargoSeatMap.nearestCargoSeatMapPoint(units * 5L + 12L, new ArrayList<>(List.of(units * 9L + 23L, units * 7L + 4L, units * 5L + 31L)));
        score += nearestCargoSeatMapPointRes;
        double deiceFluidLitresCargoSeatMapFareRes = VTSCargoSeatMapCalc.deiceFluidLitresCargoSeatMapFare((double) units * 1.82 + 4.5, (double) units * 2.03 + 23.5, (double) units * 3.4 + 12.8);
        score += (long) deiceFluidLitresCargoSeatMapFareRes;
        String settledStateCargoSeatMapRes = VTSCargoSeatMap.settledStateCargoSeatMap(new ArrayList<>(List.of(units * 7L + 34L, units * 3L + 14L, units * 2L + 16L, units * 7L + 8L, units * 4L + 22L)));
        notes = notes + (";" + settledStateCargoSeatMapRes);
        boolean isDueCargoSeatMapPalletRes = VTSCargoSeatMapSchedule.isDueCargoSeatMapPallet(units * 2L + 15L, units * 9L + 20L, units * 3L + 39L);
        if (isDueCargoSeatMapPalletRes) score += 5L;
        long receiveCargoSeatMapHangarWeightRes = VTSCargoSeatMapHandler.receiveCargoSeatMapHangarWeight("pushback", units * 9L + 13L, units * 8L + 40L);
        score += receiveCargoSeatMapHangarWeightRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCargoSeatMapWeatherAmountRes = VTSCargoSeatMapHandler.reactCargoSeatMapWeatherAmount("unknown", units * 6L + 20L, units * 4L + 14L);
        score += reactCargoSeatMapWeatherAmountRes;
        boolean validateCargoSeatMapDispatchOkRes = VTSCargoSeatMapValidator.validateCargoSeatMapDispatchOk(1166L, 1475L);
        if (validateCargoSeatMapDispatchOkRes) score += 5L;
        String checkpointCargoSeatMapSlottingRes = VTSCargoSeatMapAuditHook.checkpointCargoSeatMapSlotting("ops", 2459L);
        notes = notes + ("," + checkpointCargoSeatMapSlottingRes);
        String summaryCargoSeatMapSectorRes = VTSCargoSeatMapMapper.summaryCargoSeatMapSector(units * 7L + 28L, "WIDE");
        notes = notes + ("," + summaryCargoSeatMapSectorRes);
        long countOverCargoSeatMapRes = VTSCargoSeatMap.countOverCargoSeatMap(new ArrayList<>(List.of(units * 8L + 18L, units * 1L + 7L, units * 2L + 1L, units * 7L + 8L)), units * 9L + 22L);
        score += countOverCargoSeatMapRes;
        long ladderCargoSeatMapChargeRes = VTSCargoSeatMap.ladderCargoSeatMapCharge(944L, 775L);
        score += ladderCargoSeatMapChargeRes;
        String decideCargoSeatMapMileageLadderRes = VTSCargoSeatMapPolicy.decideCargoSeatMapMileageLadder(1822L, 38L);
        notes = notes + (";" + decideCargoSeatMapMileageLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCargoSeatMapAgingRes = VTSCargoSeatMap.weighCargoSeatMapAging(937L, 1293L);
        score += weighCargoSeatMapAgingRes;
        String respondCargoSeatMapMileageStrictRes = VTSCargoSeatMapHandler.respondCargoSeatMapMileageStrict("publish", 1257L, 11L);
        notes = notes + (";" + respondCargoSeatMapMileageStrictRes);
        long tallyCargoSeatMapBoardingFactorRes = VTSCargoSeatMap.tallyCargoSeatMapBoardingFactor(units * 5L + 16L);
        score += tallyCargoSeatMapBoardingFactorRes;
        String negotiateCargoSeatMapDeiceRes = VTSCargoSeatMapAdapter.negotiateCargoSeatMapDeice(95L, "DEICE");
        notes = notes + (";" + negotiateCargoSeatMapDeiceRes);
        String encodeCargoSeatMapPushbackRes = VTSCargoSeatMapAdapter.encodeCargoSeatMapPushback(290L);
        notes = notes + (";" + encodeCargoSeatMapPushbackRes);
        long longestStreakCargoSeatMapBoardingRes = VTSCargoSeatMapJob.longestStreakCargoSeatMapBoarding(new ArrayList<>(List.of(units * 9L + 21L, units * 6L + 17L, units * 2L + 16L)), units * 2L + 11L);
        score += longestStreakCargoSeatMapBoardingRes;
        long absorbCargoSeatMapHoldWeightRes = VTSCargoSeatMapHandler.absorbCargoSeatMapHoldWeight("swap", units * 9L + 5L, units * 6L + 7L);
        score += absorbCargoSeatMapHoldWeightRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoSeatMap review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoSeatMapConnectTreeRes = VTSCargoSeatMapPolicy.routeCargoSeatMapConnectTree(1461L, 1838L, 433L);
        notes = notes + ("|" + routeCargoSeatMapConnectTreeRes);
        String gradeCargoSeatMapMealTreeRes = VTSCargoSeatMapPolicy.gradeCargoSeatMapMealTree(442L, 1571L, 494L);
        notes = notes + (";" + gradeCargoSeatMapMealTreeRes);
        String auditCargoSeatMapRadarRes = VTSCargoSeatMapAuditHook.auditCargoSeatMapRadar("ops", "ops", 1282L, 1747L);
        notes = notes + ("|" + auditCargoSeatMapRadarRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoSeatMap(String caseId, long units) {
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
