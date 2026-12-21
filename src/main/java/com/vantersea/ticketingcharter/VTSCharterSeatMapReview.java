package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterSeatMap: runs every rule and layer of the entity in steps. */
public final class VTSCharterSeatMapReview {
    private VTSCharterSeatMapReview() {}

    // CharterSeatMap review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterSeatMapGalleyRes = VTSCharterSeatMapCalc.turnBufferMinCharterSeatMapGalley((double) units * 0.8 + 8.7, (double) units * 3.26 + 12.6, (double) units * 3.3 + 13.6, (double) units * 3.89 + 25.0);
        score += (long) turnBufferMinCharterSeatMapGalleyRes;
        String wrapCharterSeatMapPushbackRes = VTSCharterSeatMapAdapter.wrapCharterSeatMapPushback("CREW", 383L);
        notes = notes + ("|" + wrapCharterSeatMapPushbackRes);
        boolean checkCharterSeatMapFareRes = VTSCharterSeatMapValidator.checkCharterSeatMapFare(2893L, 1230L);
        if (checkCharterSeatMapFareRes) score += 7L;
        String gradeCharterSeatMapTailRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapTail(1265L, 2868L, 1250L);
        notes = notes + ("," + gradeCharterSeatMapTailRes);
        long nearestCharterSeatMapPointRes = VTSCharterSeatMap.nearestCharterSeatMapPoint(784L, new ArrayList<>(List.of(79L, 44L, 18L, 5L, 51L)));
        score += nearestCharterSeatMapPointRes;
        String gradeCharterSeatMapWeatherScoreRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapWeatherScore(units * 4L + 3L, units * 5L + 31L, units * 3L + 35L);
        notes = notes + ("," + gradeCharterSeatMapWeatherScoreRes);
        boolean receiveCharterSeatMapSlottingAcceptsRes = VTSCharterSeatMapHandler.receiveCharterSeatMapSlottingAccepts("lock", 853L, 1166L);
        if (receiveCharterSeatMapSlottingAcceptsRes) score += 9L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterSeatMapMealAmountRes = VTSCharterSeatMapHandler.respondCharterSeatMapMealAmount("dispatch", units * 4L + 28L, units * 1L + 25L);
        score += respondCharterSeatMapMealAmountRes;
        double crewDutyHoursCharterSeatMapTailRes = VTSCharterSeatMapCalc.crewDutyHoursCharterSeatMapTail((double) units * 3.16 + 22.9, (double) units * 2.07 + 11.4, (double) units * 2.97 + 25.9);
        score += (long) crewDutyHoursCharterSeatMapTailRes;
        double bagExcessFeeCharterSeatMapDispatchRes = VTSCharterSeatMapCalc.bagExcessFeeCharterSeatMapDispatch((double) units * 1.37 + 25.7, (double) units * 2.09 + 24.6, (double) units * 1.6 + 9.5, (double) units * 0.89 + 24.0);
        score += (long) bagExcessFeeCharterSeatMapDispatchRes;
        String digestCharterSeatMapFareRes = VTSCharterSeatMapMapper.digestCharterSeatMapFare(units * 5L + 18L, units * 9L + 1L, "WIDE");
        notes = notes + (";" + digestCharterSeatMapFareRes);
        long routeApprovalCharterSeatMapRes = VTSCharterSeatMap.routeApprovalCharterSeatMap(2837L, 1814L);
        score += routeApprovalCharterSeatMapRes;
        long respondCharterSeatMapCouponAmountRes = VTSCharterSeatMapHandler.respondCharterSeatMapCouponAmount("unknown", units * 2L + 8L, units * 3L + 40L);
        score += respondCharterSeatMapCouponAmountRes;
        String wrapCharterSeatMapCrewRes = VTSCharterSeatMapAdapter.wrapCharterSeatMapCrew("UPLIFT", units * 9L + 35L);
        notes = notes + ("," + wrapCharterSeatMapCrewRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterSeatMapUpliftRes = VTSCharterSeatMapMapper.viewCharterSeatMapUplift("WIDE", units * 1L + 11L);
        notes = notes + ("," + viewCharterSeatMapUpliftRes);
        String gradeCharterSeatMapDispatchScoreRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapDispatchScore(units * 7L + 38L, units * 7L + 10L, units * 9L + 2L);
        notes = notes + ("|" + gradeCharterSeatMapDispatchScoreRes);
        long bucketCharterSeatMapRes = VTSCharterSeatMap.bucketCharterSeatMap(units * 3L + 20L, units * 6L + 32L);
        score += bucketCharterSeatMapRes;
        long stepsPassedCharterSeatMapRes = VTSCharterSeatMap.stepsPassedCharterSeatMap(1478L, new ArrayList<>(List.of(88L, 62L, 49L, 18L, 64L)));
        score += stepsPassedCharterSeatMapRes;
        List<Long> tallyBandsCharterSeatMapMealRes = VTSCharterSeatMapJob.tallyBandsCharterSeatMapMeal(new ArrayList<>(List.of(units * 7L + 36L, units * 2L + 25L, units * 1L + 12L, units * 1L + 18L, units * 4L + 23L)));
        score += tallyBandsCharterSeatMapMealRes.size();
        String stampCharterSeatMapUpliftRes = VTSCharterSeatMapAuditHook.stampCharterSeatMapUplift("ops", "agent", 1524L, 595L);
        notes = notes + ("," + stampCharterSeatMapUpliftRes);
        String receiveCharterSeatMapWeatherRes = VTSCharterSeatMapHandler.receiveCharterSeatMapWeather("unknown", 2395L);
        notes = notes + ("/" + receiveCharterSeatMapWeatherRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterSeatMapLoadRes = VTSCharterSeatMapCalc.turnBufferMinCharterSeatMapLoad((double) units * 2.63 + 3.0, (double) units * 1.18 + 5.7, (double) units * 3.23 + 8.0, (double) units * 3.77 + 19.6);
        score += (long) turnBufferMinCharterSeatMapLoadRes;
        long receiveCharterSeatMapConnectAmountRes = VTSCharterSeatMapHandler.receiveCharterSeatMapConnectAmount("unknown", units * 4L + 28L, units * 3L + 40L);
        score += receiveCharterSeatMapConnectAmountRes;
        String routeCharterSeatMapFuelLadderRes = VTSCharterSeatMapPolicy.routeCharterSeatMapFuelLadder(2216L, 2535L);
        notes = notes + (";" + routeCharterSeatMapFuelLadderRes);
        String windowForCharterSeatMapRes = VTSCharterSeatMap.windowForCharterSeatMap(units * 8L + 33L, units * 3L + 3L);
        notes = notes + ("/" + windowForCharterSeatMapRes);
        String snapshotCharterSeatMapRampRes = VTSCharterSeatMapMapper.snapshotCharterSeatMapRamp(units * 4L + 19L, units * 4L + 33L, "WIDE");
        notes = notes + (";" + snapshotCharterSeatMapRampRes);
        long envelopeSumCharterSeatMapCargoRes = VTSCharterSeatMapAdapter.envelopeSumCharterSeatMapCargo(new ArrayList<>(List.of(units * 2L + 4L, units * 9L + 30L, units * 2L + 36L, units * 6L + 16L, units * 8L + 23L)));
        score += envelopeSumCharterSeatMapCargoRes;
        boolean respondCharterSeatMapSlotAcceptsRes = VTSCharterSeatMapHandler.respondCharterSeatMapSlotAccepts("lock", units * 3L + 19L, units * 6L + 1L);
        if (respondCharterSeatMapSlotAcceptsRes) score += 5L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterSeatMapRes = VTSCharterSeatMap.overflowCostCharterSeatMap(units * 1L + 2L, units * 3L + 5L);
        score += overflowCostCharterSeatMapRes;
        String snapshotCharterSeatMapKioskRes = VTSCharterSeatMapMapper.snapshotCharterSeatMapKiosk(units * 3L + 35L, "WIDE", units * 8L + 18L);
        notes = notes + ("/" + snapshotCharterSeatMapKioskRes);
        String decideCharterSeatMapGateTreeRes = VTSCharterSeatMapPolicy.decideCharterSeatMapGateTree(1601L, 1525L, 2497L);
        notes = notes + (";" + decideCharterSeatMapGateTreeRes);
        long accrueLateCharterSeatMapRes = VTSCharterSeatMap.accrueLateCharterSeatMap(1586L, 1882L);
        score += accrueLateCharterSeatMapRes;
        List<Long> chunkByLoadCharterSeatMapDispatchRes = VTSCharterSeatMapJob.chunkByLoadCharterSeatMapDispatch(new ArrayList<>(List.of(24L, 89L, 77L, 23L, 70L)), 152L);
        score += chunkByLoadCharterSeatMapDispatchRes.size();
        double yieldPerMileCharterSeatMapBagRes = VTSCharterSeatMapCalc.yieldPerMileCharterSeatMapBag((double) units * 3.12 + 27.9, (double) units * 2.84 + 19.1);
        score += (long) yieldPerMileCharterSeatMapBagRes;
        String routeCharterSeatMapTailTreeRes = VTSCharterSeatMapPolicy.routeCharterSeatMapTailTree(1230L, 599L, 2159L);
        notes = notes + (";" + routeCharterSeatMapTailTreeRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterSeatMapApronRes = VTSCharterSeatMapAuditHook.auditCharterSeatMapApron(caseId + "-d", caseId + "-c", units * 1L + 21L, units * 9L + 4L);
        notes = notes + ("/" + auditCharterSeatMapApronRes);
        String decideCharterSeatMapWeatherMemberRes = VTSCharterSeatMapPolicy.decideCharterSeatMapWeatherMember(units * 6L + 2L, units * 6L + 36L, (units % 2L) == 0L);
        notes = notes + ("/" + decideCharterSeatMapWeatherMemberRes);
        long batchCountCharterSeatMapUpliftRes = VTSCharterSeatMapJob.batchCountCharterSeatMapUplift(new ArrayList<>(List.of(65L, 77L, 62L, 63L)), 1201L);
        score += batchCountCharterSeatMapUpliftRes;
        long missedRunsCharterSeatMapCrewRes = VTSCharterSeatMapSchedule.missedRunsCharterSeatMapCrew(1002L, 2913L);
        score += missedRunsCharterSeatMapCrewRes;
        long nextRunCharterSeatMapHoldRes = VTSCharterSeatMapSchedule.nextRunCharterSeatMapHold(1087L);
        score += nextRunCharterSeatMapHoldRes;
        boolean flagRepeatCharterSeatMapRes = VTSCharterSeatMap.flagRepeatCharterSeatMap(new ArrayList<>(List.of(units * 1L + 4L, units * 2L + 15L, units * 1L + 27L)), units * 8L + 40L, units * 7L + 8L);
        if (flagRepeatCharterSeatMapRes) score += 7L;
        String classifyCharterSeatMapKioskScoreRes = VTSCharterSeatMapPolicy.classifyCharterSeatMapKioskScore(units * 3L + 1L, units * 9L + 36L, units * 5L + 16L);
        notes = notes + ("|" + classifyCharterSeatMapKioskScoreRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterSeatMapPaxRes = VTSCharterSeatMapAdapter.encodeCharterSeatMapPax(units * 1L + 26L);
        notes = notes + (";" + encodeCharterSeatMapPaxRes);
        String validateCharterSeatMapTaxiVerdictRes = VTSCharterSeatMapValidator.validateCharterSeatMapTaxiVerdict(units * 8L + 29L, units * 9L + 38L, "WIDE");
        notes = notes + ("/" + validateCharterSeatMapTaxiVerdictRes);
        long validateCharterSeatMapBlockErrorsRes = VTSCharterSeatMapValidator.validateCharterSeatMapBlockErrors(units * 3L + 35L, "??");
        score += validateCharterSeatMapBlockErrorsRes;
        long screenCharterSeatMapSlottingMaskRes = VTSCharterSeatMapValidator.screenCharterSeatMapSlottingMask(265L, "??");
        score += screenCharterSeatMapSlottingMaskRes;
        double loadFactorPctCharterSeatMapSlottingRes = VTSCharterSeatMapCalc.loadFactorPctCharterSeatMapSlotting((double) units * 3.56 + 13.1, (double) units * 0.65 + 12.8);
        score += (long) loadFactorPctCharterSeatMapSlottingRes;
        long nextOpenDayCharterSeatMapRerouteRes = VTSCharterSeatMapSchedule.nextOpenDayCharterSeatMapReroute(2078L, new ArrayList<>(List.of(22L, 45L, 3L, 52L, 78L)));
        score += nextOpenDayCharterSeatMapRerouteRes;
        String auditCharterSeatMapCargoRes = VTSCharterSeatMapAuditHook.auditCharterSeatMapCargo("batch", "agent", 1292L, 1090L);
        notes = notes + ("|" + auditCharterSeatMapCargoRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterSeatMapWithinRes = VTSCharterSeatMap.grantCharterSeatMapWithin(units * 1L + 11L, units * 2L + 19L, units * 6L + 17L);
        score += grantCharterSeatMapWithinRes;
        double delayCompensationCharterSeatMapPalletRes = VTSCharterSeatMapCalc.delayCompensationCharterSeatMapPallet((double) units * 2.71 + 22.5, (double) units * 1.23 + 13.7, (double) units * 1.08 + 29.0, (double) units * 2.55 + 23.4, (double) units * 3.72 + 4.6);
        score += (long) delayCompensationCharterSeatMapPalletRes;
        long spreadOfCharterSeatMapUpgradeRes = VTSCharterSeatMapJob.spreadOfCharterSeatMapUpgrade(new ArrayList<>(List.of(units * 9L + 11L, units * 2L + 9L, units * 5L + 19L)));
        score += spreadOfCharterSeatMapUpgradeRes;
        String settledStateCharterSeatMapRes = VTSCharterSeatMap.settledStateCharterSeatMap(new ArrayList<>(List.of(units * 3L + 21L, units * 3L + 2L, units * 8L + 23L, units * 8L + 27L)));
        notes = notes + (";" + settledStateCharterSeatMapRes);
        String hysteresisCharterSeatMapRes = VTSCharterSeatMap.hysteresisCharterSeatMap(units * 2L + 38L, caseId + "-c");
        notes = notes + ("," + hysteresisCharterSeatMapRes);
        long collapseRepeatsCharterSeatMapRadarRes = VTSCharterSeatMapJob.collapseRepeatsCharterSeatMapRadar(new ArrayList<>(List.of(units * 4L + 7L, units * 3L + 26L, units * 2L + 16L, units * 1L + 12L)));
        score += collapseRepeatsCharterSeatMapRadarRes;
        boolean validateCharterSeatMapMileageRes = VTSCharterSeatMapValidator.validateCharterSeatMapMileage(1325L, 1695L);
        if (validateCharterSeatMapMileageRes) score += 2L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterSeatMapRes = VTSCharterSeatMap.parityCharterSeatMap(units * 4L + 2L);
        score += parityCharterSeatMapRes;
        long sampledSumCharterSeatMapSlotRes = VTSCharterSeatMapJob.sampledSumCharterSeatMapSlot(new ArrayList<>(List.of(units * 1L + 39L, units * 1L + 38L, units * 1L + 31L, units * 3L + 23L)));
        score += sampledSumCharterSeatMapSlotRes;
        List<Long> chunkByLoadCharterSeatMapHoldRes = VTSCharterSeatMapJob.chunkByLoadCharterSeatMapHold(new ArrayList<>(List.of(12L, 74L, 44L)), 2089L);
        score += chunkByLoadCharterSeatMapHoldRes.size();
        String rateCharterSeatMapCrewLadderRes = VTSCharterSeatMapPolicy.rateCharterSeatMapCrewLadder(2324L, 2380L);
        notes = notes + ("/" + rateCharterSeatMapCrewLadderRes);
        String decideCharterSeatMapUpgradeTreeRes = VTSCharterSeatMapPolicy.decideCharterSeatMapUpgradeTree(units * 9L + 37L, units * 6L + 19L, units * 2L + 40L);
        notes = notes + (";" + decideCharterSeatMapUpgradeTreeRes);
        long delayCharterSeatMapRetryRes = VTSCharterSeatMap.delayCharterSeatMapRetry(2371L, 1434L, 1095L);
        score += delayCharterSeatMapRetryRes;
        String handleCharterSeatMapGalleyRes = VTSCharterSeatMapHandler.handleCharterSeatMapGalley("unknown", 2278L);
        notes = notes + (";" + handleCharterSeatMapGalleyRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String absorbCharterSeatMapSlotRes = VTSCharterSeatMapHandler.absorbCharterSeatMapSlot("unknown", 391L);
        notes = notes + ("/" + absorbCharterSeatMapSlotRes);
        boolean withinLimitCharterSeatMapRes = VTSCharterSeatMap.withinLimitCharterSeatMap((double) units * 1.14 + 6.8, (double) units * 2.34 + 10.1, (double) units * 1.54 + 16.6);
        if (withinLimitCharterSeatMapRes) score += 9L;
        boolean reactCharterSeatMapSlotAcceptsRes = VTSCharterSeatMapHandler.reactCharterSeatMapSlotAccepts("pax", units * 6L + 7L, units * 6L + 4L);
        if (reactCharterSeatMapSlotAcceptsRes) score += 2L;
        long spreadOfCharterSeatMapConnectRes = VTSCharterSeatMapJob.spreadOfCharterSeatMapConnect(new ArrayList<>(List.of(units * 9L + 33L, units * 1L + 10L, units * 2L + 18L)));
        score += spreadOfCharterSeatMapConnectRes;
        String handleCharterSeatMapManifestStrictRes = VTSCharterSeatMapHandler.handleCharterSeatMapManifestStrict("hangar", 1354L, 40L);
        notes = notes + ("|" + handleCharterSeatMapManifestStrictRes);
        long netDifferenceCharterSeatMapRes = VTSCharterSeatMap.netDifferenceCharterSeatMap(new ArrayList<>(List.of(units * 5L + 1L, units * 9L + 33L, units * 3L + 32L, units * 1L + 13L, units * 9L + 16L)), new ArrayList<>(List.of(units * 9L + 37L, units * 3L + 40L, units * 3L + 15L, units * 5L + 11L)), units * 3L + 30L);
        score += netDifferenceCharterSeatMapRes;
        long batchCountCharterSeatMapTaxiRes = VTSCharterSeatMapJob.batchCountCharterSeatMapTaxi(new ArrayList<>(List.of(61L, 6L, 66L)), 263L);
        score += batchCountCharterSeatMapTaxiRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterSeatMapMileageErrorsRes = VTSCharterSeatMapValidator.validateCharterSeatMapMileageErrors(units * 8L + 30L, units * 2L + 36L, "WIDE");
        score += validateCharterSeatMapMileageErrorsRes;
        String stampCharterSeatMapPaxRes = VTSCharterSeatMapAuditHook.stampCharterSeatMapPax("agent", "desk", 2993L, 1022L);
        notes = notes + (";" + stampCharterSeatMapPaxRes);
        long reconcileCharterSeatMapRes = VTSCharterSeatMap.reconcileCharterSeatMap(new ArrayList<>(List.of(63L, 75L, 23L, 45L)), new ArrayList<>(List.of(9L, 90L, 42L, 84L, 86L)), 2941L);
        score += reconcileCharterSeatMapRes;
        boolean handleCharterSeatMapFuelAcceptsRes = VTSCharterSeatMapHandler.handleCharterSeatMapFuelAccepts("fare", 962L, 2941L);
        if (handleCharterSeatMapFuelAcceptsRes) score += 6L;
        double takeoffMassKgCharterSeatMapBlockRes = VTSCharterSeatMapCalc.takeoffMassKgCharterSeatMapBlock((double) units * 2.32 + 6.7, (double) units * 3.56 + 2.4, (double) units * 2.22 + 13.6, (double) units * 1.65 + 11.3);
        score += (long) takeoffMassKgCharterSeatMapBlockRes;
        boolean inspectCharterSeatMapStandOkRes = VTSCharterSeatMapValidator.inspectCharterSeatMapStandOk(units * 9L + 32L, units * 4L + 4L);
        if (inspectCharterSeatMapStandOkRes) score += 1L;
        String screenCharterSeatMapLoadVerdictRes = VTSCharterSeatMapValidator.screenCharterSeatMapLoadVerdict(units * 8L + 35L, units * 5L + 37L, "??");
        notes = notes + ("/" + screenCharterSeatMapLoadVerdictRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterSeatMapBagRes = VTSCharterSeatMapCalc.delayCompensationCharterSeatMapBag((double) units * 0.92 + 17.3, (double) units * 3.1 + 25.9, (double) units * 3.42 + 23.3, (double) units * 1.11 + 12.7, (double) units * 2.72 + 11.6);
        score += (long) delayCompensationCharterSeatMapBagRes;
        long luhnCharterSeatMapReferenceRes = VTSCharterSeatMap.luhnCharterSeatMapReference(2641L);
        score += luhnCharterSeatMapReferenceRes;
        List<Long> spreadCharterSeatMapRes = VTSCharterSeatMap.spreadCharterSeatMap(1908L, new ArrayList<>(List.of(31L, 46L, 34L, 12L, 73L)));
        score += spreadCharterSeatMapRes.size();
        String inspectCharterSeatMapCrewVerdictRes = VTSCharterSeatMapValidator.inspectCharterSeatMapCrewVerdict(1789L, 1005L, "??");
        notes = notes + ("|" + inspectCharterSeatMapCrewVerdictRes);
        long longestStreakCharterSeatMapUpgradeRes = VTSCharterSeatMapJob.longestStreakCharterSeatMapUpgrade(new ArrayList<>(List.of(86L, 34L, 30L, 14L)), 2239L);
        score += longestStreakCharterSeatMapUpgradeRes;
        long spreadOfCharterSeatMapRampRes = VTSCharterSeatMapJob.spreadOfCharterSeatMapRamp(new ArrayList<>(List.of(68L, 67L, 40L, 71L)));
        score += spreadOfCharterSeatMapRampRes;
        long vetCharterSeatMapApronMaskRes = VTSCharterSeatMapValidator.vetCharterSeatMapApronMask(2851L, "NARROW");
        score += vetCharterSeatMapApronMaskRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterSeatMapGateRes = VTSCharterSeatMapSchedule.isDueCharterSeatMapGate(units * 8L + 30L, units * 1L + 12L, units * 2L + 36L);
        if (isDueCharterSeatMapGateRes) score += 9L;
        String judgeCharterSeatMapRerouteRes = VTSCharterSeatMapPolicy.judgeCharterSeatMapReroute(units * 2L + 20L, units * 2L + 3L, units * 2L + 9L);
        notes = notes + (";" + judgeCharterSeatMapRerouteRes);
        long backoffCharterSeatMapRes = VTSCharterSeatMap.backoffCharterSeatMap(1300L, 2122L, 1627L);
        score += backoffCharterSeatMapRes;
        boolean isDueCharterSeatMapSectorRes = VTSCharterSeatMapSchedule.isDueCharterSeatMapSector(2022L, 2310L, 2232L);
        if (isDueCharterSeatMapSectorRes) score += 7L;
        String negotiateCharterSeatMapFuelRes = VTSCharterSeatMapAdapter.negotiateCharterSeatMapFuel(582L, "WEATHER");
        notes = notes + (";" + negotiateCharterSeatMapFuelRes);
        double crewDutyHoursCharterSeatMapCabinRes = VTSCharterSeatMapCalc.crewDutyHoursCharterSeatMapCabin((double) units * 2.1 + 2.0, (double) units * 1.61 + 9.3, (double) units * 3.81 + 20.3);
        score += (long) crewDutyHoursCharterSeatMapCabinRes;
        long modularCharterSeatMapKeyRes = VTSCharterSeatMap.modularCharterSeatMapKey(995L);
        score += modularCharterSeatMapKeyRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterSeatMapBagRes = VTSCharterSeatMapJob.batchCountCharterSeatMapBag(new ArrayList<>(List.of(44L, 37L, 45L, 11L)), 276L);
        score += batchCountCharterSeatMapBagRes;
        long splitCharterSeatMapLevyRes = VTSCharterSeatMap.splitCharterSeatMapLevy(units * 3L + 24L, units * 1L + 5L, units * 8L + 17L);
        score += splitCharterSeatMapLevyRes;
        List<Long> allocateCharterSeatMapRes = VTSCharterSeatMap.allocateCharterSeatMap(2555L, new ArrayList<>(List.of(1L, 54L, 40L)));
        score += allocateCharterSeatMapRes.size();
        String validateCharterSeatMapSlotVerdictRes = VTSCharterSeatMapValidator.validateCharterSeatMapSlotVerdict(720L, "WIDE");
        notes = notes + ("," + validateCharterSeatMapSlotVerdictRes);
        long tallyCharterSeatMapLoungeRateRes = VTSCharterSeatMap.tallyCharterSeatMapLoungeRate(units * 6L + 26L);
        score += tallyCharterSeatMapLoungeRateRes;
        String gradeCharterSeatMapApronRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapApron(units * 9L + 16L, units * 4L + 10L, units * 8L + 21L);
        notes = notes + ("|" + gradeCharterSeatMapApronRes);
        String labelCharterSeatMapPaxRes = VTSCharterSeatMapMapper.labelCharterSeatMapPax(units * 1L + 22L, "WIDE", units * 7L + 40L);
        notes = notes + (";" + labelCharterSeatMapPaxRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterSeatMapDeiceMemberRes = VTSCharterSeatMapPolicy.classifyCharterSeatMapDeiceMember(units * 7L + 30L, units * 6L + 20L, (units % 2L) == 0L);
        notes = notes + (";" + classifyCharterSeatMapDeiceMemberRes);
        long envelopeSumCharterSeatMapRerouteRes = VTSCharterSeatMapAdapter.envelopeSumCharterSeatMapReroute(new ArrayList<>(List.of(units * 9L + 24L, units * 1L + 35L, units * 7L + 16L, units * 9L + 18L, units * 3L + 25L)));
        score += envelopeSumCharterSeatMapRerouteRes;
        long bandIndexCharterSeatMapRes = VTSCharterSeatMap.bandIndexCharterSeatMap(964L, new ArrayList<>(List.of(82L, 31L, 75L, 80L, 15L)));
        score += bandIndexCharterSeatMapRes;
        long steadyBandCharterSeatMapRes = VTSCharterSeatMap.steadyBandCharterSeatMap(697L, 2146L);
        score += steadyBandCharterSeatMapRes;
        long checkCharterSeatMapPushbackMaskRes = VTSCharterSeatMapValidator.checkCharterSeatMapPushbackMask(2508L, "NARROW");
        score += checkCharterSeatMapPushbackMaskRes;
        long nextRunCharterSeatMapSlottingRes = VTSCharterSeatMapSchedule.nextRunCharterSeatMapSlotting(538L);
        score += nextRunCharterSeatMapSlottingRes;
        long escalateCharterSeatMapRes = VTSCharterSeatMap.escalateCharterSeatMap(units * 3L + 25L, units * 8L + 1L);
        score += escalateCharterSeatMapRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterSeatMapKioskRes = VTSCharterSeatMapAdapter.wrapCharterSeatMapKiosk("SLOT", units * 4L + 14L);
        notes = notes + ("/" + wrapCharterSeatMapKioskRes);
        String summaryCharterSeatMapRadarRes = VTSCharterSeatMapMapper.summaryCharterSeatMapRadar("WIDE", units * 5L + 34L);
        notes = notes + ("|" + summaryCharterSeatMapRadarRes);
        long sampledSumCharterSeatMapUpliftRes = VTSCharterSeatMapJob.sampledSumCharterSeatMapUplift(new ArrayList<>(List.of(units * 9L + 1L, units * 1L + 27L, units * 6L + 8L, units * 5L + 35L)));
        score += sampledSumCharterSeatMapUpliftRes;
        String negotiateCharterSeatMapDeiceRes = VTSCharterSeatMapAdapter.negotiateCharterSeatMapDeice(475L, "STAND");
        notes = notes + (";" + negotiateCharterSeatMapDeiceRes);
        boolean checkWindowCharterSeatMapRes = VTSCharterSeatMap.checkWindowCharterSeatMap(1836L, 79L, 2592L);
        if (checkWindowCharterSeatMapRes) score += 7L;
        long spreadOfCharterSeatMapConnectCabinRes = VTSCharterSeatMapJob.spreadOfCharterSeatMapConnectCabin(new ArrayList<>(List.of(units * 1L + 9L, units * 3L + 27L, units * 3L + 25L)));
        score += spreadOfCharterSeatMapConnectCabinRes;
        double yieldPerMileCharterSeatMapPaxRes = VTSCharterSeatMapCalc.yieldPerMileCharterSeatMapPax((double) units * 0.66 + 14.0, (double) units * 3.88 + 8.9);
        score += (long) yieldPerMileCharterSeatMapPaxRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCharterSeatMapTailAmountRes = VTSCharterSeatMapHandler.handleCharterSeatMapTailAmount("lock", 1340L, 610L);
        score += handleCharterSeatMapTailAmountRes;
        String inspectCharterSeatMapDispatchVerdictRes = VTSCharterSeatMapValidator.inspectCharterSeatMapDispatchVerdict(419L, "NARROW");
        notes = notes + (";" + inspectCharterSeatMapDispatchVerdictRes);
        long ladderCharterSeatMapChargeRes = VTSCharterSeatMap.ladderCharterSeatMapCharge(units * 5L + 10L, units * 5L + 18L);
        score += ladderCharterSeatMapChargeRes;
        String routeCharterSeatMapApronMemberRes = VTSCharterSeatMapPolicy.routeCharterSeatMapApronMember(1237L, 168L, false);
        notes = notes + ("|" + routeCharterSeatMapApronMemberRes);
        String handleCharterSeatMapLoadRes = VTSCharterSeatMapHandler.handleCharterSeatMapLoad("tail", 1627L);
        notes = notes + ("," + handleCharterSeatMapLoadRes);
        long smoothCharterSeatMapDemandRes = VTSCharterSeatMap.smoothCharterSeatMapDemand(new ArrayList<>(List.of(13L, 6L, 62L)));
        score += smoothCharterSeatMapDemandRes;
        long roundedPriceCharterSeatMapRes = VTSCharterSeatMap.roundedPriceCharterSeatMap(units * 7L + 4L, units * 3L + 14L, (units % 2L) == 1L);
        score += roundedPriceCharterSeatMapRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCharterSeatMapRes = VTSCharterSeatMap.apportionCharterSeatMap(1846L, 993L, 2454L);
        score += apportionCharterSeatMapRes;
        String windowNowCharterSeatMapTurnRes = VTSCharterSeatMapSchedule.windowNowCharterSeatMapTurn(2962L, 861L);
        notes = notes + ("," + windowNowCharterSeatMapTurnRes);
        String severityCharterSeatMapDeiceRes = VTSCharterSeatMapAuditHook.severityCharterSeatMapDeice(caseId + "-a", units * 9L + 8L, units * 3L + 15L);
        notes = notes + ("," + severityCharterSeatMapDeiceRes);
        long envelopeSumCharterSeatMapHoldRes = VTSCharterSeatMapAdapter.envelopeSumCharterSeatMapHold(new ArrayList<>(List.of(units * 4L + 40L, units * 1L + 26L, units * 9L + 28L, units * 4L + 28L, units * 3L + 23L)));
        score += envelopeSumCharterSeatMapHoldRes;
        String auditCharterSeatMapWeatherRes = VTSCharterSeatMapAuditHook.auditCharterSeatMapWeather("agent", "agent", 1977L, 1761L);
        notes = notes + ("/" + auditCharterSeatMapWeatherRes);
        long batchCountCharterSeatMapRerouteRes = VTSCharterSeatMapJob.batchCountCharterSeatMapReroute(new ArrayList<>(List.of(20L, 32L, 65L)), 1073L);
        score += batchCountCharterSeatMapRerouteRes;
        long ageCharterSeatMapRes = VTSCharterSeatMap.ageCharterSeatMap(units * 9L + 27L, units * 3L + 4L);
        score += ageCharterSeatMapRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterSeatMapPaxRes = VTSCharterSeatMapJob.excessCharterSeatMapPax(new ArrayList<>(List.of(43L, 67L, 53L, 24L)), 2571L);
        score += excessCharterSeatMapPaxRes;
        double ancillaryShareCharterSeatMapPaxRes = VTSCharterSeatMapCalc.ancillaryShareCharterSeatMapPax((double) units * 0.89 + 29.8, (double) units * 0.88 + 26.0);
        score += (long) ancillaryShareCharterSeatMapPaxRes;
        double loadFactorPctCharterSeatMapBeltRes = VTSCharterSeatMapCalc.loadFactorPctCharterSeatMapBelt((double) units * 0.8 + 21.1, (double) units * 3.76 + 26.9);
        score += (long) loadFactorPctCharterSeatMapBeltRes;
        long decodeCharterSeatMapPushbackRes = VTSCharterSeatMapAdapter.decodeCharterSeatMapPushback("DEICE");
        score += decodeCharterSeatMapPushbackRes;
        long steppedPenaltyCharterSeatMapRes = VTSCharterSeatMap.steppedPenaltyCharterSeatMap(291L, 1469L);
        score += steppedPenaltyCharterSeatMapRes;
        String auditCharterSeatMapRes = VTSCharterSeatMap.auditCharterSeatMap(caseId + "-d", caseId + "-b", units * 6L + 38L, units * 9L + 6L);
        notes = notes + ("," + auditCharterSeatMapRes);
        String trailCharterSeatMapRes = VTSCharterSeatMap.trailCharterSeatMap("ops", "ops", 2028L, 198L);
        notes = notes + ("," + trailCharterSeatMapRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterSeatMapMealRes = VTSCharterSeatMapMapper.viewCharterSeatMapMeal(units * 4L + 34L, units * 9L + 16L, "WIDE");
        notes = notes + ("|" + viewCharterSeatMapMealRes);
        double delayCompensationCharterSeatMapSlotRes = VTSCharterSeatMapCalc.delayCompensationCharterSeatMapSlot((double) units * 3.37 + 28.1, (double) units * 0.55 + 10.6, (double) units * 2.45 + 2.7, (double) units * 2.17 + 6.6, (double) units * 1.85 + 27.0);
        score += (long) delayCompensationCharterSeatMapSlotRes;
        long averageCharterSeatMapWeightedRes = VTSCharterSeatMap.averageCharterSeatMapWeighted(new ArrayList<>(List.of(24L, 16L, 79L)), new ArrayList<>(List.of(80L, 11L, 6L)));
        score += averageCharterSeatMapWeightedRes;
        String auditCharterSeatMapCabinRes = VTSCharterSeatMapAuditHook.auditCharterSeatMapCabin(caseId + "-d", caseId + "-a", units * 1L + 14L, units * 2L + 17L);
        notes = notes + (";" + auditCharterSeatMapCabinRes);
        String gradeCharterSeatMapDeiceTreeRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapDeiceTree(units * 1L + 39L, units * 7L + 9L, units * 8L + 27L);
        notes = notes + ("|" + gradeCharterSeatMapDeiceTreeRes);
        double loadFactorPctCharterSeatMapBoardingRes = VTSCharterSeatMapCalc.loadFactorPctCharterSeatMapBoarding((double) units * 0.6 + 12.4, (double) units * 2.24 + 22.2);
        score += (long) loadFactorPctCharterSeatMapBoardingRes;
        long nextOpenDayCharterSeatMapSlottingRes = VTSCharterSeatMapSchedule.nextOpenDayCharterSeatMapSlotting(1155L, new ArrayList<>(List.of(31L, 70L, 19L)));
        score += nextOpenDayCharterSeatMapSlottingRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCharterSeatMapRes = VTSCharterSeatMap.freeUnitCharterSeatMap(1360L, 1930L);
        score += freeUnitCharterSeatMapRes;
        double loadFactorPctCharterSeatMapTurnRes = VTSCharterSeatMapCalc.loadFactorPctCharterSeatMapTurn((double) units * 2.86 + 20.9, (double) units * 2.92 + 28.4);
        score += (long) loadFactorPctCharterSeatMapTurnRes;
        long decodeCharterSeatMapConnectRes = VTSCharterSeatMapAdapter.decodeCharterSeatMapConnect("MEAL");
        score += decodeCharterSeatMapConnectRes;
        String checkpointCharterSeatMapTowRes = VTSCharterSeatMapAuditHook.checkpointCharterSeatMapTow("agent", 2113L);
        notes = notes + ("/" + checkpointCharterSeatMapTowRes);
        long decodeCharterSeatMapTurnRes = VTSCharterSeatMapAdapter.decodeCharterSeatMapTurn("GATE");
        score += decodeCharterSeatMapTurnRes;
        long vetCharterSeatMapDispatchMaskRes = VTSCharterSeatMapValidator.vetCharterSeatMapDispatchMask(units * 7L + 23L, units * 4L + 36L, "NARROW");
        score += vetCharterSeatMapDispatchMaskRes;
        long excessCharterSeatMapTailRes = VTSCharterSeatMapJob.excessCharterSeatMapTail(new ArrayList<>(List.of(80L, 74L, 57L, 61L)), 2112L);
        score += excessCharterSeatMapTailRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterSeatMapWeatherRes = VTSCharterSeatMapJob.excessCharterSeatMapWeather(new ArrayList<>(List.of(units * 9L + 1L, units * 8L + 2L, units * 6L + 31L)), units * 5L + 20L);
        score += excessCharterSeatMapWeatherRes;
        long excessCharterSeatMapRampRes = VTSCharterSeatMapJob.excessCharterSeatMapRamp(new ArrayList<>(List.of(units * 7L + 15L, units * 5L + 6L, units * 7L + 2L)), units * 8L + 11L);
        score += excessCharterSeatMapRampRes;
        long envelopeSumCharterSeatMapMealRes = VTSCharterSeatMapAdapter.envelopeSumCharterSeatMapMeal(new ArrayList<>(List.of(units * 7L + 30L, units * 7L + 30L, units * 2L + 7L, units * 1L + 14L, units * 3L + 21L)));
        score += envelopeSumCharterSeatMapMealRes;
        String exportCharterSeatMapBeltRes = VTSCharterSeatMapMapper.exportCharterSeatMapBelt(units * 2L + 1L, units * 8L + 13L, "WIDE");
        notes = notes + (";" + exportCharterSeatMapBeltRes);
        String exportCharterSeatMapRampRes = VTSCharterSeatMapMapper.exportCharterSeatMapRamp(units * 9L + 31L, "NARROW");
        notes = notes + ("," + exportCharterSeatMapRampRes);
        long runningBalanceCharterSeatMapTowRes = VTSCharterSeatMapJob.runningBalanceCharterSeatMapTow(new ArrayList<>(List.of(55L, 73L, 50L, 2L, 56L)), 1638L);
        score += runningBalanceCharterSeatMapTowRes;
        String digestCharterSeatMapSlottingRes = VTSCharterSeatMapMapper.digestCharterSeatMapSlotting(units * 1L + 14L, units * 2L + 39L, "NARROW");
        notes = notes + ("|" + digestCharterSeatMapSlottingRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long dominantCharterSeatMapLineRes = VTSCharterSeatMap.dominantCharterSeatMapLine(new ArrayList<>(List.of(70L, 19L, 85L)), new ArrayList<>(List.of(4L, 76L, 41L)));
        score += dominantCharterSeatMapLineRes;
        long nextOpenDayCharterSeatMapCouponRes = VTSCharterSeatMapSchedule.nextOpenDayCharterSeatMapCoupon(2832L, new ArrayList<>(List.of(74L, 52L, 30L, 21L)));
        score += nextOpenDayCharterSeatMapCouponRes;
        boolean checkCharterSeatMapLoungeOkRes = VTSCharterSeatMapValidator.checkCharterSeatMapLoungeOk(1277L, 571L);
        if (checkCharterSeatMapLoungeOkRes) score += 5L;
        double takeoffMassKgCharterSeatMapPaxRes = VTSCharterSeatMapCalc.takeoffMassKgCharterSeatMapPax((double) units * 3.33 + 1.8, (double) units * 1.13 + 14.7, (double) units * 2.89 + 23.6, (double) units * 1.38 + 8.6);
        score += (long) takeoffMassKgCharterSeatMapPaxRes;
        long excessCharterSeatMapTurnRes = VTSCharterSeatMapJob.excessCharterSeatMapTurn(new ArrayList<>(List.of(units * 8L + 9L, units * 2L + 34L, units * 8L + 31L, units * 5L + 29L, units * 4L + 35L)), units * 6L + 6L);
        score += excessCharterSeatMapTurnRes;
        String labelCharterSeatMapCabinRes = VTSCharterSeatMapMapper.labelCharterSeatMapCabin(units * 4L + 35L, units * 9L + 14L, "WIDE");
        notes = notes + (";" + labelCharterSeatMapCabinRes);
        long spreadOfCharterSeatMapSectorRes = VTSCharterSeatMapJob.spreadOfCharterSeatMapSector(new ArrayList<>(List.of(units * 5L + 32L, units * 7L + 29L, units * 1L + 5L, units * 6L + 24L, units * 5L + 8L)));
        score += spreadOfCharterSeatMapSectorRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterSeatMapRadarRes = VTSCharterSeatMapSchedule.nextRunCharterSeatMapRadar(213L);
        score += nextRunCharterSeatMapRadarRes;
        long nextRunCharterSeatMapCrewRes = VTSCharterSeatMapSchedule.nextRunCharterSeatMapCrew(units * 3L + 10L);
        score += nextRunCharterSeatMapCrewRes;
        String validateCharterSeatMapTailVerdictRes = VTSCharterSeatMapValidator.validateCharterSeatMapTailVerdict(1824L, 938L);
        notes = notes + (";" + validateCharterSeatMapTailVerdictRes);
        long missedRunsCharterSeatMapLoadRes = VTSCharterSeatMapSchedule.missedRunsCharterSeatMapLoad(units * 6L + 20L, units * 1L + 27L);
        score += missedRunsCharterSeatMapLoadRes;
        String judgeCharterSeatMapCouponLadderRes = VTSCharterSeatMapPolicy.judgeCharterSeatMapCouponLadder(849L, 161L);
        notes = notes + ("/" + judgeCharterSeatMapCouponLadderRes);
        String wrapCharterSeatMapTaxiRes = VTSCharterSeatMapAdapter.wrapCharterSeatMapTaxi("CARGO", units * 2L + 26L);
        notes = notes + ("," + wrapCharterSeatMapTaxiRes);
        String gradeCharterSeatMapTurnTreeRes = VTSCharterSeatMapPolicy.gradeCharterSeatMapTurnTree(1199L, 969L, 956L);
        notes = notes + (";" + gradeCharterSeatMapTurnTreeRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterSeatMap review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterSeatMapDispatchRes = VTSCharterSeatMapMapper.digestCharterSeatMapDispatch(units * 3L + 18L, units * 2L + 29L, "NARROW");
        notes = notes + ("/" + digestCharterSeatMapDispatchRes);
        String checkCharterSeatMapLoungeVerdictRes = VTSCharterSeatMapValidator.checkCharterSeatMapLoungeVerdict(865L, 162L, "WIDE");
        notes = notes + ("," + checkCharterSeatMapLoungeVerdictRes);
        long windowCharterSeatMapMeanRes = VTSCharterSeatMap.windowCharterSeatMapMean(new ArrayList<>(List.of(units * 7L + 8L, units * 9L + 38L, units * 6L + 9L, units * 2L + 19L)), units * 3L + 21L);
        score += windowCharterSeatMapMeanRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterSeatMap(String caseId, long units) {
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
