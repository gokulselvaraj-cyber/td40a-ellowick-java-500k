package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterContainer: runs every rule and layer of the entity in steps. */
public final class VTSCharterContainerReview {
    private VTSCharterContainerReview() {}

    // CharterContainer review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterContainerKioskRes = VTSCharterContainerJob.tallyBandsCharterContainerKiosk(new ArrayList<>(List.of(units * 9L + 3L, units * 4L + 18L, units * 7L + 10L, units * 3L + 18L)));
        score += tallyBandsCharterContainerKioskRes.size();
        boolean respondCharterContainerDispatchAcceptsRes = VTSCharterContainerHandler.respondCharterContainerDispatchAccepts("pack", units * 2L + 10L, units * 2L + 10L);
        if (respondCharterContainerDispatchAcceptsRes) score += 8L;
        String rateCharterContainerSlottingRes = VTSCharterContainerPolicy.rateCharterContainerSlotting(1120L, 1519L, 1120L);
        notes = notes + (";" + rateCharterContainerSlottingRes);
        String stampCharterContainerFuelRes = VTSCharterContainerAuditHook.stampCharterContainerFuel("ops", "desk", 1340L, 1279L);
        notes = notes + ("," + stampCharterContainerFuelRes);
        long averageCharterContainerWeightedRes = VTSCharterContainer.averageCharterContainerWeighted(new ArrayList<>(List.of(57L, 26L, 38L)), new ArrayList<>(List.of(89L, 29L, 13L, 74L, 87L)));
        score += averageCharterContainerWeightedRes;
        long nextRunCharterContainerMileageRes = VTSCharterContainerSchedule.nextRunCharterContainerMileage(units * 1L + 38L);
        score += nextRunCharterContainerMileageRes;
        List<Long> chunkByLoadCharterContainerRadarRes = VTSCharterContainerJob.chunkByLoadCharterContainerRadar(new ArrayList<>(List.of(62L, 9L, 19L, 54L, 28L)), 1096L);
        score += chunkByLoadCharterContainerRadarRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCharterContainerDispatchRes = VTSCharterContainerCalc.bagExcessFeeCharterContainerDispatch((double) units * 1.91 + 29.5, (double) units * 1.39 + 11.6, (double) units * 2.34 + 2.4, (double) units * 3.48 + 5.0);
        score += (long) bagExcessFeeCharterContainerDispatchRes;
        long splitCharterContainerFeeRes = VTSCharterContainer.splitCharterContainerFee(units * 9L + 8L, units * 3L + 10L, units * 9L + 20L);
        score += splitCharterContainerFeeRes;
        long validateCharterContainerFareMaskRes = VTSCharterContainerValidator.validateCharterContainerFareMask(1362L, 2724L);
        score += validateCharterContainerFareMaskRes;
        long validateCharterContainerMileageMaskRes = VTSCharterContainerValidator.validateCharterContainerMileageMask(1071L, 740L);
        score += validateCharterContainerMileageMaskRes;
        double ancillaryShareCharterContainerCargoRes = VTSCharterContainerCalc.ancillaryShareCharterContainerCargo((double) units * 3.41 + 2.3, (double) units * 2.65 + 17.9);
        score += (long) ancillaryShareCharterContainerCargoRes;
        long sampledSumCharterContainerBoardingRes = VTSCharterContainerJob.sampledSumCharterContainerBoarding(new ArrayList<>(List.of(units * 6L + 22L, units * 5L + 14L, units * 8L + 1L, units * 3L + 26L, units * 4L + 39L)));
        score += sampledSumCharterContainerBoardingRes;
        long missedRunsCharterContainerBoardingRes = VTSCharterContainerSchedule.missedRunsCharterContainerBoarding(units * 9L + 16L, units * 8L + 11L);
        score += missedRunsCharterContainerBoardingRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCharterContainerMealRes = VTSCharterContainerSchedule.nextRunCharterContainerMeal(2714L);
        score += nextRunCharterContainerMealRes;
        long pointsLoadingCharterContainerRes = VTSCharterContainer.pointsLoadingCharterContainer(2980L, 2568L);
        score += pointsLoadingCharterContainerRes;
        long unmatchedCharterContainerRes = VTSCharterContainer.unmatchedCharterContainer(new ArrayList<>(List.of(30L, 42L, 59L, 77L)), new ArrayList<>(List.of(86L, 75L, 58L)), 1014L);
        score += unmatchedCharterContainerRes;
        double ancillaryShareCharterContainerPushbackRes = VTSCharterContainerCalc.ancillaryShareCharterContainerPushback((double) units * 0.93 + 17.4, (double) units * 1.98 + 9.6);
        score += (long) ancillaryShareCharterContainerPushbackRes;
        long runningBalanceCharterContainerRerouteRes = VTSCharterContainerJob.runningBalanceCharterContainerReroute(new ArrayList<>(List.of(82L, 88L, 12L)), 777L);
        score += runningBalanceCharterContainerRerouteRes;
        boolean flagRepeatCharterContainerRes = VTSCharterContainer.flagRepeatCharterContainer(new ArrayList<>(List.of(34L, 24L, 74L, 15L, 39L)), 2204L, 2350L);
        if (flagRepeatCharterContainerRes) score += 1L;
        long decodeCharterContainerDeiceRes = VTSCharterContainerAdapter.decodeCharterContainerDeice("LOUNGE");
        score += decodeCharterContainerDeiceRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterContainerBeltRes = VTSCharterContainerJob.runningBalanceCharterContainerBelt(new ArrayList<>(List.of(units * 9L + 2L, units * 6L + 40L, units * 1L + 20L)), units * 5L + 7L);
        score += runningBalanceCharterContainerBeltRes;
        long envelopeSumCharterContainerBlockRes = VTSCharterContainerAdapter.envelopeSumCharterContainerBlock(new ArrayList<>(List.of(units * 6L + 4L, units * 3L + 23L, units * 2L + 27L)));
        score += envelopeSumCharterContainerBlockRes;
        String screenCharterContainerBeltVerdictRes = VTSCharterContainerValidator.screenCharterContainerBeltVerdict(2624L, 1383L);
        notes = notes + ("|" + screenCharterContainerBeltVerdictRes);
        String severityCharterContainerHangarRes = VTSCharterContainerAuditHook.severityCharterContainerHangar(caseId + "-b", units * 3L + 15L, units * 7L + 38L);
        notes = notes + ("/" + severityCharterContainerHangarRes);
        String stateOfServiceCharterContainerRes = VTSCharterContainer.stateOfServiceCharterContainer(984L, 377L);
        notes = notes + (";" + stateOfServiceCharterContainerRes);
        double deiceFluidLitresCharterContainerTurnRes = VTSCharterContainerCalc.deiceFluidLitresCharterContainerTurn((double) units * 3.37 + 28.6, (double) units * 1.56 + 23.2, (double) units * 3.11 + 12.3);
        score += (long) deiceFluidLitresCharterContainerTurnRes;
        String absorbCharterContainerGateRes = VTSCharterContainerHandler.absorbCharterContainerGate("pack", 1884L);
        notes = notes + (";" + absorbCharterContainerGateRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterContainerTaxiWeightRes = VTSCharterContainerHandler.receiveCharterContainerTaxiWeight("hold", units * 9L + 38L, units * 6L + 32L);
        score += receiveCharterContainerTaxiWeightRes;
        String judgeCharterContainerRerouteScoreRes = VTSCharterContainerPolicy.judgeCharterContainerRerouteScore(111L, 1295L, 606L);
        notes = notes + ("/" + judgeCharterContainerRerouteScoreRes);
        long batchCountCharterContainerTowRes = VTSCharterContainerJob.batchCountCharterContainerTow(new ArrayList<>(List.of(17L, 76L, 14L, 44L)), 767L);
        score += batchCountCharterContainerTowRes;
        String decideCharterContainerTowTreeRes = VTSCharterContainerPolicy.decideCharterContainerTowTree(units * 9L + 10L, units * 8L + 19L, units * 6L + 8L);
        notes = notes + (";" + decideCharterContainerTowTreeRes);
        long reactCharterContainerKioskAmountRes = VTSCharterContainerHandler.reactCharterContainerKioskAmount("pack", 906L, 1896L);
        score += reactCharterContainerKioskAmountRes;
        long windowCharterContainerMeanRes = VTSCharterContainer.windowCharterContainerMean(new ArrayList<>(List.of(81L, 27L, 48L)), 2895L);
        score += windowCharterContainerMeanRes;
        String encodeCharterContainerTowRes = VTSCharterContainerAdapter.encodeCharterContainerTow(units * 7L + 31L);
        notes = notes + ("/" + encodeCharterContainerTowRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterContainerBagRes = VTSCharterContainerSchedule.isDueCharterContainerBag(units * 8L + 26L, units * 5L + 40L, units * 9L + 34L);
        if (isDueCharterContainerBagRes) score += 3L;
        String labelCharterContainerCrewRes = VTSCharterContainerMapper.labelCharterContainerCrew(units * 8L + 18L, units * 5L + 36L, "A1");
        notes = notes + ("/" + labelCharterContainerCrewRes);
        long longestStreakCharterContainerUpliftRes = VTSCharterContainerJob.longestStreakCharterContainerUplift(new ArrayList<>(List.of(54L, 48L, 25L)), 1552L);
        score += longestStreakCharterContainerUpliftRes;
        long screenCharterContainerRerouteMaskRes = VTSCharterContainerValidator.screenCharterContainerRerouteMask(units * 2L + 22L, units * 5L + 15L);
        score += screenCharterContainerRerouteMaskRes;
        String negotiateCharterContainerLoungeRes = VTSCharterContainerAdapter.negotiateCharterContainerLounge(68L, "HANGAR");
        notes = notes + (";" + negotiateCharterContainerLoungeRes);
        long weighCharterContainerPriorityRes = VTSCharterContainer.weighCharterContainerPriority(841L, 2584L, 2658L, true);
        score += weighCharterContainerPriorityRes;
        String auditCharterContainerRes = VTSCharterContainer.auditCharterContainer(caseId + "-d", caseId + "-d", units * 3L + 8L, units * 2L + 11L);
        notes = notes + ("," + auditCharterContainerRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterContainerGalleyRes = VTSCharterContainerMapper.snapshotCharterContainerGalley("B2", units * 5L + 3L);
        notes = notes + ("/" + snapshotCharterContainerGalleyRes);
        long inspectCharterContainerWeatherMaskRes = VTSCharterContainerValidator.inspectCharterContainerWeatherMask(635L, 258L);
        score += inspectCharterContainerWeatherMaskRes;
        long nextRunCharterContainerWeatherRes = VTSCharterContainerSchedule.nextRunCharterContainerWeather(1116L);
        score += nextRunCharterContainerWeatherRes;
        List<Long> apportionCharterContainerLinesRes = VTSCharterContainer.apportionCharterContainerLines(2166L, new ArrayList<>(List.of(16L, 16L, 50L, 60L, 85L)));
        score += apportionCharterContainerLinesRes.size();
        String routeCharterContainerLoadScoreRes = VTSCharterContainerPolicy.routeCharterContainerLoadScore(units * 7L + 29L, units * 1L + 36L, units * 5L + 17L);
        notes = notes + ("/" + routeCharterContainerLoadScoreRes);
        long nextRunCharterContainerFareRes = VTSCharterContainerSchedule.nextRunCharterContainerFare(268L);
        score += nextRunCharterContainerFareRes;
        long reconcileCharterContainerRes = VTSCharterContainer.reconcileCharterContainer(new ArrayList<>(List.of(34L, 14L, 46L, 74L, 29L)), new ArrayList<>(List.of(53L, 83L, 15L)), 1009L);
        score += reconcileCharterContainerRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterContainerGalleyOkRes = VTSCharterContainerValidator.vetCharterContainerGalleyOk(1123L, 2689L);
        if (vetCharterContainerGalleyOkRes) score += 5L;
        long sampledSumCharterContainerStandRes = VTSCharterContainerJob.sampledSumCharterContainerStand(new ArrayList<>(List.of(30L, 12L, 3L, 59L, 78L)));
        score += sampledSumCharterContainerStandRes;
        String negotiateCharterContainerPaxRes = VTSCharterContainerAdapter.negotiateCharterContainerPax(1026L, "COUPON");
        notes = notes + ("/" + negotiateCharterContainerPaxRes);
        String classifyCharterContainerFareMemberRes = VTSCharterContainerPolicy.classifyCharterContainerFareMember(units * 6L + 26L, units * 9L + 13L, (units % 2L) == 0L);
        notes = notes + (";" + classifyCharterContainerFareMemberRes);
        String routeCharterContainerLoadTreeRes = VTSCharterContainerPolicy.routeCharterContainerLoadTree(1658L, 42L, 447L);
        notes = notes + ("/" + routeCharterContainerLoadTreeRes);
        boolean handleCharterContainerMealAcceptsRes = VTSCharterContainerHandler.handleCharterContainerMealAccepts("meal", units * 2L + 23L, units * 9L + 13L);
        if (handleCharterContainerMealAcceptsRes) score += 2L;
        List<Long> chunkByLoadCharterContainerSlottingRes = VTSCharterContainerJob.chunkByLoadCharterContainerSlotting(new ArrayList<>(List.of(units * 5L + 30L, units * 2L + 12L, units * 1L + 38L, units * 2L + 8L)), units * 1L + 4L);
        score += chunkByLoadCharterContainerSlottingRes.size();
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterContainerLoungeRes = VTSCharterContainerAuditHook.auditCharterContainerLounge("batch", "agent", 72L, 330L);
        notes = notes + ("|" + auditCharterContainerLoungeRes);
        long escalateCharterContainerRes = VTSCharterContainer.escalateCharterContainer(79L, 1899L);
        score += escalateCharterContainerRes;
        long countSwitchesCharterContainerRes = VTSCharterContainer.countSwitchesCharterContainer(new ArrayList<>(List.of(units * 7L + 1L, units * 9L + 19L, units * 9L + 25L, units * 5L + 21L, units * 9L + 34L)));
        score += countSwitchesCharterContainerRes;
        String negotiateCharterContainerApronRes = VTSCharterContainerAdapter.negotiateCharterContainerApron(2001L, "APRON");
        notes = notes + ("|" + negotiateCharterContainerApronRes);
        long priceCharterContainerFuelRateRes = VTSCharterContainer.priceCharterContainerFuelRate(units * 5L + 24L);
        score += priceCharterContainerFuelRateRes;
        long spreadOfCharterContainerWeatherRes = VTSCharterContainerJob.spreadOfCharterContainerWeather(new ArrayList<>(List.of(units * 4L + 39L, units * 8L + 10L, units * 3L + 35L, units * 6L + 4L, units * 5L + 15L)));
        score += spreadOfCharterContainerWeatherRes;
        long bucketCharterContainerRes = VTSCharterContainer.bucketCharterContainer(units * 3L + 11L, units * 2L + 5L);
        score += bucketCharterContainerRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterContainerBeltNotesRes = VTSCharterContainerValidator.screenCharterContainerBeltNotes(units * 3L + 20L, units * 6L + 25L);
        notes = notes + ("|" + screenCharterContainerBeltNotesRes);
        long spreadOfCharterContainerKioskRes = VTSCharterContainerJob.spreadOfCharterContainerKiosk(new ArrayList<>(List.of(19L, 59L, 67L, 85L, 56L)));
        score += spreadOfCharterContainerKioskRes;
        long locateCharterContainerTwinRes = VTSCharterContainer.locateCharterContainerTwin(new ArrayList<>(List.of(units * 4L + 37L, units * 2L + 1L, units * 9L + 38L, units * 5L + 36L, units * 5L + 38L)), units * 7L + 16L, units * 4L + 3L);
        score += locateCharterContainerTwinRes;
        long collapseRepeatsCharterContainerPaxRes = VTSCharterContainerJob.collapseRepeatsCharterContainerPax(new ArrayList<>(List.of(units * 1L + 34L, units * 1L + 22L, units * 9L + 13L)));
        score += collapseRepeatsCharterContainerPaxRes;
        boolean checkWindowCharterContainerRes = VTSCharterContainer.checkWindowCharterContainer(2767L, 1139L, 1976L);
        if (checkWindowCharterContainerRes) score += 1L;
        String gradeCharterContainerRampRes = VTSCharterContainerPolicy.gradeCharterContainerRamp(841L, 2141L, 1818L);
        notes = notes + ("|" + gradeCharterContainerRampRes);
        String screenCharterContainerDispatchVerdictRes = VTSCharterContainerValidator.screenCharterContainerDispatchVerdict(2012L, 595L);
        notes = notes + ("|" + screenCharterContainerDispatchVerdictRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterContainerMileageRes = VTSCharterContainerMapper.snapshotCharterContainerMileage("B2", units * 1L + 32L);
        notes = notes + (";" + snapshotCharterContainerMileageRes);
        String rateCharterContainerPushbackMemberRes = VTSCharterContainerPolicy.rateCharterContainerPushbackMember(units * 7L + 37L, units * 4L + 31L, (units % 2L) == 1L);
        notes = notes + ("," + rateCharterContainerPushbackMemberRes);
        long freeUnitCharterContainerRes = VTSCharterContainer.freeUnitCharterContainer(units * 1L + 12L, units * 8L + 18L);
        score += freeUnitCharterContainerRes;
        long nextOpenDayCharterContainerStandRes = VTSCharterContainerSchedule.nextOpenDayCharterContainerStand(units * 6L + 28L, new ArrayList<>(List.of(units * 7L + 29L, units * 2L + 16L, units * 9L + 32L, units * 5L + 14L, units * 9L + 34L)));
        score += nextOpenDayCharterContainerStandRes;
        long receiveCharterContainerPushbackAmountRes = VTSCharterContainerHandler.receiveCharterContainerPushbackAmount("unknown", units * 7L + 20L, units * 8L + 13L);
        score += receiveCharterContainerPushbackAmountRes;
        boolean isDuplicateCharterContainerRes = VTSCharterContainer.isDuplicateCharterContainer(new ArrayList<>(List.of(43L, 10L, 70L, 29L)), 2818L, 156L);
        if (isDuplicateCharterContainerRes) score += 2L;
        long collapseRepeatsCharterContainerLoungeRes = VTSCharterContainerJob.collapseRepeatsCharterContainerLounge(new ArrayList<>(List.of(units * 2L + 7L, units * 2L + 37L, units * 1L + 26L)));
        score += collapseRepeatsCharterContainerLoungeRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterContainerCabinMemberRes = VTSCharterContainerPolicy.judgeCharterContainerCabinMember(2810L, 1307L, false);
        notes = notes + ("|" + judgeCharterContainerCabinMemberRes);
        String respondCharterContainerSectorRes = VTSCharterContainerHandler.respondCharterContainerSector("connect", units * 4L + 32L);
        notes = notes + ("|" + respondCharterContainerSectorRes);
        long handleCharterContainerConnectWeightRes = VTSCharterContainerHandler.handleCharterContainerConnectWeight("seal", 872L, 1566L);
        score += handleCharterContainerConnectWeightRes;
        double bagExcessFeeCharterContainerRadarRes = VTSCharterContainerCalc.bagExcessFeeCharterContainerRadar((double) units * 1.13 + 8.4, (double) units * 3.18 + 28.4, (double) units * 1.11 + 6.1, (double) units * 1.58 + 23.7);
        score += (long) bagExcessFeeCharterContainerRadarRes;
        boolean isDueCharterContainerDispatchRes = VTSCharterContainerSchedule.isDueCharterContainerDispatch(1856L, 1767L, 1561L);
        if (isDueCharterContainerDispatchRes) score += 5L;
        String decideCharterContainerRerouteScoreRes = VTSCharterContainerPolicy.decideCharterContainerRerouteScore(units * 8L + 1L, units * 3L + 29L, units * 8L + 10L);
        notes = notes + ("/" + decideCharterContainerRerouteScoreRes);
        String summaryCharterContainerLoungeRes = VTSCharterContainerMapper.summaryCharterContainerLounge(units * 4L + 15L, units * 4L + 36L);
        notes = notes + ("/" + summaryCharterContainerLoungeRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterContainerLoadRes = VTSCharterContainerCalc.delayCompensationCharterContainerLoad((double) units * 3.57 + 16.9, (double) units * 1.4 + 22.2, (double) units * 2.09 + 8.0, (double) units * 3.37 + 14.9, (double) units * 0.51 + 8.9);
        score += (long) delayCompensationCharterContainerLoadRes;
        long handleCharterContainerManifestAmountRes = VTSCharterContainerHandler.handleCharterContainerManifestAmount("pack", 984L, 1739L);
        score += handleCharterContainerManifestAmountRes;
        String trailCharterContainerKioskRes = VTSCharterContainerAuditHook.trailCharterContainerKiosk("agent", "ops", 1032L, 467L);
        notes = notes + ("," + trailCharterContainerKioskRes);
        boolean vetCharterContainerManifestOkRes = VTSCharterContainerValidator.vetCharterContainerManifestOk(1969L, 2749L);
        if (vetCharterContainerManifestOkRes) score += 1L;
        String slotForCharterContainerRes = VTSCharterContainer.slotForCharterContainer(820L, 0L);
        notes = notes + (";" + slotForCharterContainerRes);
        String trailCharterContainerSlottingRes = VTSCharterContainerAuditHook.trailCharterContainerSlotting(caseId + "-a", caseId + "-a", units * 7L + 17L, units * 1L + 36L);
        notes = notes + ("," + trailCharterContainerSlottingRes);
        String checkpointCharterContainerGalleyRes = VTSCharterContainerAuditHook.checkpointCharterContainerGalley("agent", 2371L);
        notes = notes + (";" + checkpointCharterContainerGalleyRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterContainerCabinRes = VTSCharterContainerJob.runningBalanceCharterContainerCabin(new ArrayList<>(List.of(units * 3L + 31L, units * 8L + 37L, units * 4L + 21L, units * 3L + 2L)), units * 1L + 7L);
        score += runningBalanceCharterContainerCabinRes;
        String decideCharterContainerApronTreeRes = VTSCharterContainerPolicy.decideCharterContainerApronTree(units * 6L + 34L, units * 1L + 26L, units * 1L + 10L);
        notes = notes + ("|" + decideCharterContainerApronTreeRes);
        long steppedPenaltyCharterContainerRes = VTSCharterContainer.steppedPenaltyCharterContainer(2411L, 2356L);
        score += steppedPenaltyCharterContainerRes;
        long validateCharterContainerDispatchErrorsRes = VTSCharterContainerValidator.validateCharterContainerDispatchErrors(2938L, 363L);
        score += validateCharterContainerDispatchErrorsRes;
        long screenCharterContainerManifestErrorsRes = VTSCharterContainerValidator.screenCharterContainerManifestErrors(units * 1L + 19L, units * 2L + 39L);
        score += screenCharterContainerManifestErrorsRes;
        List<Long> tallyBandsCharterContainerGalleyRes = VTSCharterContainerJob.tallyBandsCharterContainerGalley(new ArrayList<>(List.of(units * 4L + 3L, units * 8L + 16L, units * 2L + 6L)));
        score += tallyBandsCharterContainerGalleyRes.size();
        double takeoffMassKgCharterContainerPaxRes = VTSCharterContainerCalc.takeoffMassKgCharterContainerPax((double) units * 3.97 + 5.0, (double) units * 1.44 + 24.0, (double) units * 1.73 + 19.8, (double) units * 1.99 + 25.2);
        score += (long) takeoffMassKgCharterContainerPaxRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterContainerApronRes = VTSCharterContainerMapper.snapshotCharterContainerApron("B2", units * 7L + 9L);
        notes = notes + ("|" + snapshotCharterContainerApronRes);
        boolean validateCharterContainerConnectOkRes = VTSCharterContainerValidator.validateCharterContainerConnectOk(971L, 1706L);
        if (validateCharterContainerConnectOkRes) score += 9L;
        double yieldPerMileCharterContainerBlockRes = VTSCharterContainerCalc.yieldPerMileCharterContainerBlock((double) units * 0.71 + 7.9, (double) units * 3.87 + 3.7);
        score += (long) yieldPerMileCharterContainerBlockRes;
        String gaugeCharterContainerFillRes = VTSCharterContainer.gaugeCharterContainerFill(2270L, 2575L);
        notes = notes + ("," + gaugeCharterContainerFillRes);
        long missedRunsCharterContainerFareRes = VTSCharterContainerSchedule.missedRunsCharterContainerFare(1953L, 1209L);
        score += missedRunsCharterContainerFareRes;
        long vetCharterContainerManifestMaskRes = VTSCharterContainerValidator.vetCharterContainerManifestMask(2901L, 2124L);
        score += vetCharterContainerManifestMaskRes;
        long countOverCharterContainerRes = VTSCharterContainer.countOverCharterContainer(new ArrayList<>(List.of(46L, 67L, 41L, 55L, 32L)), 2721L);
        score += countOverCharterContainerRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterContainerUpgradeRes = VTSCharterContainerJob.spreadOfCharterContainerUpgrade(new ArrayList<>(List.of(units * 1L + 18L, units * 9L + 30L, units * 7L + 34L)));
        score += spreadOfCharterContainerUpgradeRes;
        long sampledSumCharterContainerSlotRes = VTSCharterContainerJob.sampledSumCharterContainerSlot(new ArrayList<>(List.of(units * 7L + 40L, units * 7L + 19L, units * 3L + 12L)));
        score += sampledSumCharterContainerSlotRes;
        String negotiateCharterContainerHangarRes = VTSCharterContainerAdapter.negotiateCharterContainerHangar(1933L, "SECTOR");
        notes = notes + (";" + negotiateCharterContainerHangarRes);
        String handleCharterContainerRadarRes = VTSCharterContainerHandler.handleCharterContainerRadar("unload", 408L);
        notes = notes + ("," + handleCharterContainerRadarRes);
        long apportionCharterContainerRes = VTSCharterContainer.apportionCharterContainer(910L, 34L, 1954L);
        score += apportionCharterContainerRes;
        String encodeCharterContainerMileageRes = VTSCharterContainerAdapter.encodeCharterContainerMileage(units * 8L + 35L);
        notes = notes + ("/" + encodeCharterContainerMileageRes);
        String viewCharterContainerCrewRes = VTSCharterContainerMapper.viewCharterContainerCrew(units * 2L + 13L, "B2", units * 8L + 25L);
        notes = notes + ("|" + viewCharterContainerCrewRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterContainerDispatchMemberRes = VTSCharterContainerPolicy.classifyCharterContainerDispatchMember(2859L, 891L, false);
        notes = notes + (";" + classifyCharterContainerDispatchMemberRes);
        long ladderCharterContainerChargeRes = VTSCharterContainer.ladderCharterContainerCharge(units * 2L + 32L, units * 8L + 23L);
        score += ladderCharterContainerChargeRes;
        String reactCharterContainerStandRes = VTSCharterContainerHandler.reactCharterContainerStand("unload", 840L);
        notes = notes + ("/" + reactCharterContainerStandRes);
        long handleCharterContainerUpliftAmountRes = VTSCharterContainerHandler.handleCharterContainerUpliftAmount("upgrade", 116L, 1687L);
        score += handleCharterContainerUpliftAmountRes;
        long quoteCharterContainerApronFactorRes = VTSCharterContainer.quoteCharterContainerApronFactor(719L);
        score += quoteCharterContainerApronFactorRes;
        String snapshotCharterContainerCouponRes = VTSCharterContainerMapper.snapshotCharterContainerCoupon(units * 6L + 11L, "B2", units * 8L + 18L);
        notes = notes + (";" + snapshotCharterContainerCouponRes);
        long steadyBandCharterContainerRes = VTSCharterContainer.steadyBandCharterContainer(units * 2L + 35L, units * 7L + 28L);
        score += steadyBandCharterContainerRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterContainerGateRes = VTSCharterContainerSchedule.isDueCharterContainerGate(174L, 45L, 643L);
        if (isDueCharterContainerGateRes) score += 7L;
        String checkpointCharterContainerPushbackRes = VTSCharterContainerAuditHook.checkpointCharterContainerPushback("desk", 2085L);
        notes = notes + ("," + checkpointCharterContainerPushbackRes);
        long weighCharterContainerAgingRes = VTSCharterContainer.weighCharterContainerAging(1018L, 300L);
        score += weighCharterContainerAgingRes;
        long collapseRepeatsCharterContainerRadarRes = VTSCharterContainerJob.collapseRepeatsCharterContainerRadar(new ArrayList<>(List.of(units * 9L + 4L, units * 2L + 25L, units * 9L + 20L, units * 3L + 39L, units * 5L + 13L)));
        score += collapseRepeatsCharterContainerRadarRes;
        double takeoffMassKgCharterContainerGateRes = VTSCharterContainerCalc.takeoffMassKgCharterContainerGate((double) units * 1.26 + 3.2, (double) units * 3.05 + 26.6, (double) units * 1.77 + 10.4, (double) units * 1.15 + 2.8);
        score += (long) takeoffMassKgCharterContainerGateRes;
        double reserveFuelKgCharterContainerBlockRes = VTSCharterContainerCalc.reserveFuelKgCharterContainerBlock((double) units * 2.44 + 2.4, (double) units * 1.41 + 6.9, (double) units * 3.73 + 22.1);
        score += (long) reserveFuelKgCharterContainerBlockRes;
        String windowNowCharterContainerDispatchRes = VTSCharterContainerSchedule.windowNowCharterContainerDispatch(1578L, 1898L);
        notes = notes + ("/" + windowNowCharterContainerDispatchRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterContainerTurnRes = VTSCharterContainerMapper.exportCharterContainerTurn(units * 6L + 17L, "A1");
        notes = notes + ("," + exportCharterContainerTurnRes);
        double deiceFluidLitresCharterContainerBoardingRes = VTSCharterContainerCalc.deiceFluidLitresCharterContainerBoarding((double) units * 2.86 + 5.5, (double) units * 3.76 + 24.0, (double) units * 2.06 + 7.6);
        score += (long) deiceFluidLitresCharterContainerBoardingRes;
        String rateCharterContainerKioskRes = VTSCharterContainerPolicy.rateCharterContainerKiosk(1219L, 16L, 2806L);
        notes = notes + ("," + rateCharterContainerKioskRes);
        String classifyCharterContainerLoadRes = VTSCharterContainer.classifyCharterContainerLoad((double) units * 1.92 + 11.2, (double) units * 3.97 + 24.2, (double) units * 1.7 + 18.8);
        notes = notes + (";" + classifyCharterContainerLoadRes);
        boolean validateCharterContainerPushbackRes = VTSCharterContainerValidator.validateCharterContainerPushback(863L, 694L);
        if (validateCharterContainerPushbackRes) score += 1L;
        String viewCharterContainerLoadRes = VTSCharterContainerMapper.viewCharterContainerLoad("", units * 1L + 40L);
        notes = notes + (";" + viewCharterContainerLoadRes);
        String decideCharterContainerCrewRes = VTSCharterContainerPolicy.decideCharterContainerCrew(units * 4L + 20L, units * 1L + 18L, units * 9L + 15L);
        notes = notes + ("/" + decideCharterContainerCrewRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterContainerRes = VTSCharterContainer.approvalForCharterContainer(1922L, 1170L);
        score += approvalForCharterContainerRes;
        long trimmedAverageCharterContainerRes = VTSCharterContainer.trimmedAverageCharterContainer(new ArrayList<>(List.of(56L, 7L, 54L, 56L, 82L)), new ArrayList<>(List.of(42L, 80L, 88L, 59L)));
        score += trimmedAverageCharterContainerRes;
        String wrapCharterContainerRerouteDispatchRes = VTSCharterContainerAdapter.wrapCharterContainerRerouteDispatch("REROUTE", units * 9L + 9L);
        notes = notes + ("," + wrapCharterContainerRerouteDispatchRes);
        long accrueLateCharterContainerRes = VTSCharterContainer.accrueLateCharterContainer(664L, 484L);
        score += accrueLateCharterContainerRes;
        String wrapCharterContainerRerouteRes = VTSCharterContainerAdapter.wrapCharterContainerReroute("UPGRADE", units * 7L + 19L);
        notes = notes + ("|" + wrapCharterContainerRerouteRes);
        long discountCharterContainerRes = VTSCharterContainer.discountCharterContainer(units * 9L + 27L, units * 4L + 38L, (units % 2L) == 0L);
        score += discountCharterContainerRes;
        boolean vetCharterContainerSectorOkRes = VTSCharterContainerValidator.vetCharterContainerSectorOk(1369L, 630L);
        if (vetCharterContainerSectorOkRes) score += 4L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterContainerSlotRes = VTSCharterContainerCalc.yieldPerMileCharterContainerSlot((double) units * 2.3 + 17.0, (double) units * 1.52 + 6.0);
        score += (long) yieldPerMileCharterContainerSlotRes;
        double delayCompensationCharterContainerTailRes = VTSCharterContainerCalc.delayCompensationCharterContainerTail((double) units * 3.19 + 22.8, (double) units * 3.79 + 27.8, (double) units * 1.54 + 15.0, (double) units * 1.81 + 23.3, (double) units * 2.48 + 23.6);
        score += (long) delayCompensationCharterContainerTailRes;
        List<Long> allocateCharterContainerRes = VTSCharterContainer.allocateCharterContainer(2189L, new ArrayList<>(List.of(29L, 90L, 47L, 25L)));
        score += allocateCharterContainerRes.size();
        long envelopeSumCharterContainerDeiceRes = VTSCharterContainerAdapter.envelopeSumCharterContainerDeice(new ArrayList<>(List.of(units * 9L + 13L, units * 9L + 7L, units * 1L + 6L, units * 1L + 39L)));
        score += envelopeSumCharterContainerDeiceRes;
        long collapseRepeatsCharterContainerHoldRes = VTSCharterContainerJob.collapseRepeatsCharterContainerHold(new ArrayList<>(List.of(units * 9L + 33L, units * 7L + 4L, units * 6L + 26L, units * 4L + 13L)));
        score += collapseRepeatsCharterContainerHoldRes;
        String wrapCharterContainerHoldRes = VTSCharterContainerAdapter.wrapCharterContainerHold("RAMP", 1236L);
        notes = notes + ("|" + wrapCharterContainerHoldRes);
        String windowNowCharterContainerSectorRes = VTSCharterContainerSchedule.windowNowCharterContainerSector(2612L, 786L);
        notes = notes + (";" + windowNowCharterContainerSectorRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCharterContainerSlottingNotesRes = VTSCharterContainerValidator.inspectCharterContainerSlottingNotes(units * 5L + 3L, units * 9L + 36L);
        notes = notes + ("|" + inspectCharterContainerSlottingNotesRes);
        long reactCharterContainerTailWeightRes = VTSCharterContainerHandler.reactCharterContainerTailWeight("seal", units * 9L + 18L, units * 4L + 24L);
        score += reactCharterContainerTailWeightRes;
        long decodeCharterContainerTaxiRes = VTSCharterContainerAdapter.decodeCharterContainerTaxi("EMPTY");
        score += decodeCharterContainerTaxiRes;
        String classifyCharterContainerDispatchMemberMealRes = VTSCharterContainerPolicy.classifyCharterContainerDispatchMemberMeal(2055L, 644L, true);
        notes = notes + ("|" + classifyCharterContainerDispatchMemberMealRes);
        String severityCharterContainerPalletRes = VTSCharterContainerAuditHook.severityCharterContainerPallet(caseId + "-b", units * 5L + 14L, units * 2L + 37L);
        notes = notes + ("/" + severityCharterContainerPalletRes);
        boolean checkCharterContainerSectorRes = VTSCharterContainerValidator.checkCharterContainerSector(353L, 2917L);
        if (checkCharterContainerSectorRes) score += 2L;
        String viewCharterContainerHangarRes = VTSCharterContainerMapper.viewCharterContainerHangar(units * 6L + 27L, "B2", units * 3L + 9L);
        notes = notes + ("|" + viewCharterContainerHangarRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostCharterContainerRes = VTSCharterContainer.overflowCostCharterContainer(units * 7L + 7L, units * 8L + 36L);
        score += overflowCostCharterContainerRes;
        long compoundCharterContainerPenaltyRes = VTSCharterContainer.compoundCharterContainerPenalty(units * 9L + 16L, units * 5L + 15L);
        score += compoundCharterContainerPenaltyRes;
        double bagExcessFeeCharterContainerTurnRes = VTSCharterContainerCalc.bagExcessFeeCharterContainerTurn((double) units * 2.28 + 19.3, (double) units * 2.96 + 27.2, (double) units * 2.6 + 6.1, (double) units * 2.91 + 4.8);
        score += (long) bagExcessFeeCharterContainerTurnRes;
        long runningBalanceCharterContainerFuelRes = VTSCharterContainerJob.runningBalanceCharterContainerFuel(new ArrayList<>(List.of(13L, 28L, 1L, 39L, 19L)), 847L);
        score += runningBalanceCharterContainerFuelRes;
        String judgeCharterContainerMileageRes = VTSCharterContainerPolicy.judgeCharterContainerMileage(units * 3L + 19L, units * 3L + 30L, units * 7L + 10L);
        notes = notes + ("/" + judgeCharterContainerMileageRes);
        String labelCharterContainerMealRes = VTSCharterContainerMapper.labelCharterContainerMeal(units * 4L + 29L, units * 6L + 6L, "A1");
        notes = notes + ("|" + labelCharterContainerMealRes);
        double delayCompensationCharterContainerHoldRes = VTSCharterContainerCalc.delayCompensationCharterContainerHold((double) units * 0.53 + 14.0, (double) units * 1.51 + 4.7, (double) units * 2.66 + 15.7, (double) units * 3.32 + 29.0, (double) units * 2.49 + 23.4);
        score += (long) delayCompensationCharterContainerHoldRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterContainerFuelRes = VTSCharterContainerJob.tallyBandsCharterContainerFuel(new ArrayList<>(List.of(20L, 27L, 11L, 50L)));
        score += tallyBandsCharterContainerFuelRes.size();
        double crewDutyHoursCharterContainerDispatchRes = VTSCharterContainerCalc.crewDutyHoursCharterContainerDispatch((double) units * 1.29 + 11.8, (double) units * 3.64 + 9.5, (double) units * 1.1 + 15.8);
        score += (long) crewDutyHoursCharterContainerDispatchRes;
        double loadFactorPctCharterContainerDispatchRes = VTSCharterContainerCalc.loadFactorPctCharterContainerDispatch((double) units * 2.95 + 13.5, (double) units * 2.44 + 25.0);
        score += (long) loadFactorPctCharterContainerDispatchRes;
        String classifyCharterContainerPalletTreeRes = VTSCharterContainerPolicy.classifyCharterContainerPalletTree(units * 1L + 11L, units * 4L + 24L, units * 5L + 12L);
        notes = notes + (";" + classifyCharterContainerPalletTreeRes);
        String snapshotCharterContainerSlottingRes = VTSCharterContainerMapper.snapshotCharterContainerSlotting(units * 2L + 34L, units * 1L + 40L);
        notes = notes + ("|" + snapshotCharterContainerSlottingRes);
        boolean enforceCharterContainerLimitRes = VTSCharterContainer.enforceCharterContainerLimit(87.0, 68.2, 53.2);
        if (enforceCharterContainerLimitRes) score += 3L;
        long stepsPassedCharterContainerRes = VTSCharterContainer.stepsPassedCharterContainer(1548L, new ArrayList<>(List.of(69L, 35L, 41L)));
        score += stepsPassedCharterContainerRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterContainer review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterContainerFuelRes = VTSCharterContainerAdapter.wrapCharterContainerFuel("COUPON", units * 7L + 21L);
        notes = notes + ("/" + wrapCharterContainerFuelRes);
        long runningBalanceCharterContainerRadarRes = VTSCharterContainerJob.runningBalanceCharterContainerRadar(new ArrayList<>(List.of(units * 7L + 35L, units * 1L + 34L, units * 6L + 24L)), units * 2L + 25L);
        score += runningBalanceCharterContainerRadarRes;
        String hysteresisCharterContainerRes = VTSCharterContainer.hysteresisCharterContainer(units * 1L + 40L, caseId + "-a");
        notes = notes + ("," + hysteresisCharterContainerRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterContainer(String caseId, long units) {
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
