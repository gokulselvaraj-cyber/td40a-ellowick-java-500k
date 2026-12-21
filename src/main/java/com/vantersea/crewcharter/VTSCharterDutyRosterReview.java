package com.vantersea.crewcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterDutyRoster: runs every rule and layer of the entity in steps. */
public final class VTSCharterDutyRosterReview {
    private VTSCharterDutyRosterReview() {}

    // CharterDutyRoster review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterDutyRosterUpgradeRes = VTSCharterDutyRosterJob.spreadOfCharterDutyRosterUpgrade(new ArrayList<>(List.of(units * 3L + 29L, units * 3L + 13L, units * 3L + 18L, units * 5L + 13L, units * 9L + 14L)));
        score += spreadOfCharterDutyRosterUpgradeRes;
        String snapshotCharterDutyRosterHoldRes = VTSCharterDutyRosterMapper.snapshotCharterDutyRosterHold((double) units * 3.16 + 15.9, units * 9L + 24L);
        notes = notes + ("/" + snapshotCharterDutyRosterHoldRes);
        long countSwitchesCharterDutyRosterRes = VTSCharterDutyRoster.countSwitchesCharterDutyRoster(new ArrayList<>(List.of(units * 2L + 33L, units * 6L + 38L, units * 1L + 13L, units * 2L + 26L, units * 1L + 10L)));
        score += countSwitchesCharterDutyRosterRes;
        String exportCharterDutyRosterBeltRes = VTSCharterDutyRosterMapper.exportCharterDutyRosterBelt((double) units * 0.69 + 15.2, units * 5L + 37L);
        notes = notes + ("," + exportCharterDutyRosterBeltRes);
        long discountCharterDutyRosterRes = VTSCharterDutyRoster.discountCharterDutyRoster(units * 9L + 40L, units * 9L + 26L, (units % 2L) == 0L);
        score += discountCharterDutyRosterRes;
        long batchCountCharterDutyRosterLoungeRes = VTSCharterDutyRosterJob.batchCountCharterDutyRosterLounge(new ArrayList<>(List.of(75L, 85L, 56L)), 32L);
        score += batchCountCharterDutyRosterLoungeRes;
        boolean absorbCharterDutyRosterDeiceAcceptsRes = VTSCharterDutyRosterHandler.absorbCharterDutyRosterDeiceAccepts("amend", 121L, 42L);
        if (absorbCharterDutyRosterDeiceAcceptsRes) score += 6L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterDutyRosterApronRes = VTSCharterDutyRosterMapper.snapshotCharterDutyRosterApron((double) units * 2.71 + 3.8, units * 7L + 16L);
        notes = notes + (";" + snapshotCharterDutyRosterApronRes);
        String windowNowCharterDutyRosterLoungeRes = VTSCharterDutyRosterSchedule.windowNowCharterDutyRosterLounge(2832L, 1164L);
        notes = notes + ("/" + windowNowCharterDutyRosterLoungeRes);
        long nextRunCharterDutyRosterBlockRes = VTSCharterDutyRosterSchedule.nextRunCharterDutyRosterBlock(units * 7L + 27L);
        score += nextRunCharterDutyRosterBlockRes;
        long steadyBandCharterDutyRosterRes = VTSCharterDutyRoster.steadyBandCharterDutyRoster(1671L, 170L);
        score += steadyBandCharterDutyRosterRes;
        long collapseRepeatsCharterDutyRosterTaxiRes = VTSCharterDutyRosterJob.collapseRepeatsCharterDutyRosterTaxi(new ArrayList<>(List.of(units * 7L + 6L, units * 4L + 3L, units * 2L + 17L)));
        score += collapseRepeatsCharterDutyRosterTaxiRes;
        long runningBalanceCharterDutyRosterRampRes = VTSCharterDutyRosterJob.runningBalanceCharterDutyRosterRamp(new ArrayList<>(List.of(units * 1L + 32L, units * 2L + 33L, units * 4L + 24L, units * 9L + 3L, units * 1L + 22L)), units * 1L + 22L);
        score += runningBalanceCharterDutyRosterRampRes;
        boolean handleCharterDutyRosterDeiceAcceptsRes = VTSCharterDutyRosterHandler.handleCharterDutyRosterDeiceAccepts("gate", units * 9L + 16L, units * 7L + 11L);
        if (handleCharterDutyRosterDeiceAcceptsRes) score += 5L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterDutyRosterSectorScoreRes = VTSCharterDutyRosterPolicy.classifyCharterDutyRosterSectorScore(1560L, 2981L, 1315L);
        notes = notes + ("|" + classifyCharterDutyRosterSectorScoreRes);
        String stampCharterDutyRosterSlotRes = VTSCharterDutyRosterAuditHook.stampCharterDutyRosterSlot("ops", "batch", 2085L, 1837L);
        notes = notes + ("," + stampCharterDutyRosterSlotRes);
        String judgeCharterDutyRosterRerouteRes = VTSCharterDutyRosterPolicy.judgeCharterDutyRosterReroute(1125L, 336L, 2589L);
        notes = notes + ("/" + judgeCharterDutyRosterRerouteRes);
        double tripFuelKgCharterDutyRosterTurnRes = VTSCharterDutyRosterCalc.tripFuelKgCharterDutyRosterTurn((double) units * 1.25 + 3.8, (double) units * 0.67 + 17.8, (double) units * 1.9 + 8.6, (double) units * 2.81 + 9.4);
        score += (long) tripFuelKgCharterDutyRosterTurnRes;
        String checkCharterDutyRosterHangarVerdictRes = VTSCharterDutyRosterValidator.checkCharterDutyRosterHangarVerdict(units * 4L + 6L, (double) units * 2.33 + 15.2);
        notes = notes + ("," + checkCharterDutyRosterHangarVerdictRes);
        boolean inspectCharterDutyRosterFareRes = VTSCharterDutyRosterValidator.inspectCharterDutyRosterFare(44.9, 25L);
        if (inspectCharterDutyRosterFareRes) score += 1L;
        String negotiateCharterDutyRosterWeatherRes = VTSCharterDutyRosterAdapter.negotiateCharterDutyRosterWeather(1445L, "PUSHBACK");
        notes = notes + ("/" + negotiateCharterDutyRosterWeatherRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long routeApprovalCharterDutyRosterRes = VTSCharterDutyRoster.routeApprovalCharterDutyRoster(units * 4L + 17L, units * 8L + 36L);
        score += routeApprovalCharterDutyRosterRes;
        long nextOpenDayCharterDutyRosterCargoRes = VTSCharterDutyRosterSchedule.nextOpenDayCharterDutyRosterCargo(1031L, new ArrayList<>(List.of(2L, 42L, 77L)));
        score += nextOpenDayCharterDutyRosterCargoRes;
        long sampledSumCharterDutyRosterTowRes = VTSCharterDutyRosterJob.sampledSumCharterDutyRosterTow(new ArrayList<>(List.of(units * 8L + 19L, units * 6L + 7L, units * 1L + 24L, units * 3L + 26L)));
        score += sampledSumCharterDutyRosterTowRes;
        double bagExcessFeeCharterDutyRosterCargoRes = VTSCharterDutyRosterCalc.bagExcessFeeCharterDutyRosterCargo((double) units * 1.43 + 24.7, (double) units * 0.84 + 26.8, (double) units * 3.17 + 20.6, (double) units * 2.43 + 24.3);
        score += (long) bagExcessFeeCharterDutyRosterCargoRes;
        long tallyCharterDutyRosterDeiceRatioRes = VTSCharterDutyRoster.tallyCharterDutyRosterDeiceRatio(units * 8L + 33L);
        score += tallyCharterDutyRosterDeiceRatioRes;
        long receiveCharterDutyRosterRadarAmountRes = VTSCharterDutyRosterHandler.receiveCharterDutyRosterRadarAmount("load", 2929L, 790L);
        score += receiveCharterDutyRosterRadarAmountRes;
        long steppedPenaltyCharterDutyRosterRes = VTSCharterDutyRoster.steppedPenaltyCharterDutyRoster(2979L, 1883L);
        score += steppedPenaltyCharterDutyRosterRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCharterDutyRosterWeightedRes = VTSCharterDutyRoster.averageCharterDutyRosterWeighted(new ArrayList<>(List.of(29L, 87L, 1L)), new ArrayList<>(List.of(82L, 59L, 57L, 47L, 49L)));
        score += averageCharterDutyRosterWeightedRes;
        long fairShareCharterDutyRosterRes = VTSCharterDutyRoster.fairShareCharterDutyRoster(units * 1L + 36L, units * 3L + 19L);
        score += fairShareCharterDutyRosterRes;
        long sampledSumCharterDutyRosterGateRes = VTSCharterDutyRosterJob.sampledSumCharterDutyRosterGate(new ArrayList<>(List.of(units * 2L + 17L, units * 9L + 4L, units * 3L + 3L)));
        score += sampledSumCharterDutyRosterGateRes;
        String severityCharterDutyRosterMileageRes = VTSCharterDutyRosterAuditHook.severityCharterDutyRosterMileage("batch", 255L, 426L);
        notes = notes + ("," + severityCharterDutyRosterMileageRes);
        double reserveFuelKgCharterDutyRosterTowRes = VTSCharterDutyRosterCalc.reserveFuelKgCharterDutyRosterTow((double) units * 1.48 + 19.3, (double) units * 3.94 + 14.8, (double) units * 1.52 + 23.8);
        score += (long) reserveFuelKgCharterDutyRosterTowRes;
        double bagExcessFeeCharterDutyRosterApronRes = VTSCharterDutyRosterCalc.bagExcessFeeCharterDutyRosterApron((double) units * 2.33 + 11.7, (double) units * 0.89 + 18.5, (double) units * 1.93 + 11.4, (double) units * 1.85 + 12.0);
        score += (long) bagExcessFeeCharterDutyRosterApronRes;
        List<Long> chunkByLoadCharterDutyRosterStandRes = VTSCharterDutyRosterJob.chunkByLoadCharterDutyRosterStand(new ArrayList<>(List.of(units * 1L + 16L, units * 7L + 36L, units * 5L + 5L)), units * 8L + 22L);
        score += chunkByLoadCharterDutyRosterStandRes.size();
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long ladderCharterDutyRosterChargeRes = VTSCharterDutyRoster.ladderCharterDutyRosterCharge(212L, 2945L);
        score += ladderCharterDutyRosterChargeRes;
        String windowNowCharterDutyRosterFuelRes = VTSCharterDutyRosterSchedule.windowNowCharterDutyRosterFuel(1698L, 2029L);
        notes = notes + (";" + windowNowCharterDutyRosterFuelRes);
        double yieldPerMileCharterDutyRosterWeatherRes = VTSCharterDutyRosterCalc.yieldPerMileCharterDutyRosterWeather((double) units * 0.91 + 22.6, (double) units * 2.57 + 20.8);
        score += (long) yieldPerMileCharterDutyRosterWeatherRes;
        String handleCharterDutyRosterConnectRes = VTSCharterDutyRosterHandler.handleCharterDutyRosterConnect("mileage", units * 4L + 28L);
        notes = notes + ("/" + handleCharterDutyRosterConnectRes);
        String labelCharterDutyRosterBoardingRes = VTSCharterDutyRosterMapper.labelCharterDutyRosterBoarding((double) units * 3.58 + 17.6, units * 8L + 23L);
        notes = notes + ("/" + labelCharterDutyRosterBoardingRes);
        String rateCharterDutyRosterHangarMemberRes = VTSCharterDutyRosterPolicy.rateCharterDutyRosterHangarMember(units * 4L + 33L, units * 9L + 25L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterDutyRosterHangarMemberRes);
        String wrapCharterDutyRosterRerouteRes = VTSCharterDutyRosterAdapter.wrapCharterDutyRosterReroute("REROUTE", units * 1L + 13L);
        notes = notes + (";" + wrapCharterDutyRosterRerouteRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterDutyRosterOutlookRes = VTSCharterDutyRoster.trendCharterDutyRosterOutlook(new ArrayList<>(List.of(42L, 17L, 15L, 49L, 74L)), 629L);
        score += trendCharterDutyRosterOutlookRes;
        String gradeCharterDutyRosterSlotTreeRes = VTSCharterDutyRosterPolicy.gradeCharterDutyRosterSlotTree(2860L, 1440L, 2529L);
        notes = notes + (";" + gradeCharterDutyRosterSlotTreeRes);
        long pointsLoadingCharterDutyRosterRes = VTSCharterDutyRoster.pointsLoadingCharterDutyRoster(units * 6L + 33L, units * 3L + 22L);
        score += pointsLoadingCharterDutyRosterRes;
        String calendarCharterDutyRosterRes = VTSCharterDutyRoster.calendarCharterDutyRoster(110L, 0L);
        notes = notes + ("," + calendarCharterDutyRosterRes);
        long reactCharterDutyRosterBoardingAmountRes = VTSCharterDutyRosterHandler.reactCharterDutyRosterBoardingAmount("unknown", units * 7L + 15L, units * 4L + 10L);
        score += reactCharterDutyRosterBoardingAmountRes;
        double turnBufferMinCharterDutyRosterStandRes = VTSCharterDutyRosterCalc.turnBufferMinCharterDutyRosterStand((double) units * 0.96 + 4.1, (double) units * 1.17 + 24.8, (double) units * 0.57 + 16.8, (double) units * 3.24 + 19.8);
        score += (long) turnBufferMinCharterDutyRosterStandRes;
        double tripFuelKgCharterDutyRosterDeiceRes = VTSCharterDutyRosterCalc.tripFuelKgCharterDutyRosterDeice((double) units * 3.86 + 2.6, (double) units * 3.76 + 2.7, (double) units * 3.4 + 23.3, (double) units * 3.93 + 24.0);
        score += (long) tripFuelKgCharterDutyRosterDeiceRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterDutyRosterUpliftRes = VTSCharterDutyRosterAdapter.envelopeSumCharterDutyRosterUplift(new ArrayList<>(List.of(units * 6L + 8L, units * 9L + 13L, units * 2L + 32L)));
        score += envelopeSumCharterDutyRosterUpliftRes;
        String reactCharterDutyRosterCabinStrictRes = VTSCharterDutyRosterHandler.reactCharterDutyRosterCabinStrict("publish", 1869L, 15L);
        notes = notes + ("|" + reactCharterDutyRosterCabinStrictRes);
        double deiceFluidLitresCharterDutyRosterFareRes = VTSCharterDutyRosterCalc.deiceFluidLitresCharterDutyRosterFare((double) units * 1.5 + 11.4, (double) units * 2.73 + 16.6, (double) units * 2.37 + 25.1);
        score += (long) deiceFluidLitresCharterDutyRosterFareRes;
        long nextRunCharterDutyRosterHoldRes = VTSCharterDutyRosterSchedule.nextRunCharterDutyRosterHold(918L);
        score += nextRunCharterDutyRosterHoldRes;
        String absorbCharterDutyRosterStandRes = VTSCharterDutyRosterHandler.absorbCharterDutyRosterStand("weather", 2397L);
        notes = notes + ("," + absorbCharterDutyRosterStandRes);
        String encodeCharterDutyRosterGalleyRes = VTSCharterDutyRosterAdapter.encodeCharterDutyRosterGalley(2840L);
        notes = notes + ("/" + encodeCharterDutyRosterGalleyRes);
        long spreadOfCharterDutyRosterSectorRes = VTSCharterDutyRosterJob.spreadOfCharterDutyRosterSector(new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 32L, units * 9L + 20L, units * 5L + 14L)));
        score += spreadOfCharterDutyRosterSectorRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long windowCharterDutyRosterMeanRes = VTSCharterDutyRoster.windowCharterDutyRosterMean(new ArrayList<>(List.of(units * 1L + 28L, units * 3L + 34L, units * 5L + 15L, units * 5L + 16L, units * 2L + 15L)), units * 4L + 12L);
        score += windowCharterDutyRosterMeanRes;
        long bandIndexCharterDutyRosterRes = VTSCharterDutyRoster.bandIndexCharterDutyRoster(units * 8L + 32L, new ArrayList<>(List.of(units * 3L + 17L, units * 4L + 34L, units * 5L + 4L)));
        score += bandIndexCharterDutyRosterRes;
        long weighCharterDutyRosterPriorityRes = VTSCharterDutyRoster.weighCharterDutyRosterPriority(1282L, 1166L, 879L, true);
        score += weighCharterDutyRosterPriorityRes;
        long excessCharterDutyRosterMealRes = VTSCharterDutyRosterJob.excessCharterDutyRosterMeal(new ArrayList<>(List.of(48L, 74L, 52L, 24L)), 995L);
        score += excessCharterDutyRosterMealRes;
        long backoffCharterDutyRosterRes = VTSCharterDutyRoster.backoffCharterDutyRoster(484L, 2805L, 2777L);
        score += backoffCharterDutyRosterRes;
        long vetCharterDutyRosterRerouteMaskRes = VTSCharterDutyRosterValidator.vetCharterDutyRosterRerouteMask(105.5, 2799L);
        score += vetCharterDutyRosterRerouteMaskRes;
        String judgeCharterDutyRosterConnectLadderRes = VTSCharterDutyRosterPolicy.judgeCharterDutyRosterConnectLadder(units * 4L + 39L, units * 5L + 39L);
        notes = notes + ("|" + judgeCharterDutyRosterConnectLadderRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterDutyRosterLoadRes = VTSCharterDutyRosterAuditHook.stampCharterDutyRosterLoad(caseId + "-a", caseId + "-a", units * 2L + 30L, units * 1L + 2L);
        notes = notes + ("|" + stampCharterDutyRosterLoadRes);
        long interpolateCharterDutyRosterRes = VTSCharterDutyRoster.interpolateCharterDutyRoster(units * 3L + 9L);
        score += interpolateCharterDutyRosterRes;
        long spreadOfCharterDutyRosterRerouteRes = VTSCharterDutyRosterJob.spreadOfCharterDutyRosterReroute(new ArrayList<>(List.of(units * 9L + 19L, units * 6L + 2L, units * 7L + 7L)));
        score += spreadOfCharterDutyRosterRerouteRes;
        String validateCharterDutyRosterGateNotesRes = VTSCharterDutyRosterValidator.validateCharterDutyRosterGateNotes(2734L, 868L);
        notes = notes + ("," + validateCharterDutyRosterGateNotesRes);
        String decideCharterDutyRosterUpgradeTreeRes = VTSCharterDutyRosterPolicy.decideCharterDutyRosterUpgradeTree(units * 2L + 10L, units * 3L + 12L, units * 9L + 28L);
        notes = notes + ("|" + decideCharterDutyRosterUpgradeTreeRes);
        long headroomCharterDutyRosterRes = VTSCharterDutyRoster.headroomCharterDutyRoster(2619L, 1833L);
        score += headroomCharterDutyRosterRes;
        boolean isDueCharterDutyRosterManifestRes = VTSCharterDutyRosterSchedule.isDueCharterDutyRosterManifest(units * 5L + 36L, units * 1L + 5L, units * 1L + 4L);
        if (isDueCharterDutyRosterManifestRes) score += 7L;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterDutyRosterManifestTreeRes = VTSCharterDutyRosterPolicy.decideCharterDutyRosterManifestTree(669L, 2014L, 2205L);
        notes = notes + ("|" + decideCharterDutyRosterManifestTreeRes);
        String handleCharterDutyRosterFareStrictRes = VTSCharterDutyRosterHandler.handleCharterDutyRosterFareStrict("publish", 655L, 19L);
        notes = notes + ("," + handleCharterDutyRosterFareStrictRes);
        List<Long> chunkByLoadCharterDutyRosterFuelRes = VTSCharterDutyRosterJob.chunkByLoadCharterDutyRosterFuel(new ArrayList<>(List.of(50L, 5L, 60L, 67L, 56L)), 2978L);
        score += chunkByLoadCharterDutyRosterFuelRes.size();
        String auditCharterDutyRosterLoungeRes = VTSCharterDutyRosterAuditHook.auditCharterDutyRosterLounge("agent", "agent", 1633L, 2931L);
        notes = notes + ("," + auditCharterDutyRosterLoungeRes);
        boolean isDueCharterDutyRosterDispatchRes = VTSCharterDutyRosterSchedule.isDueCharterDutyRosterDispatch(units * 9L + 16L, units * 9L + 9L, units * 5L + 12L);
        if (isDueCharterDutyRosterDispatchRes) score += 4L;
        double deiceFluidLitresCharterDutyRosterUpliftRes = VTSCharterDutyRosterCalc.deiceFluidLitresCharterDutyRosterUplift((double) units * 2.58 + 2.3, (double) units * 2.37 + 5.1, (double) units * 2.91 + 4.1);
        score += (long) deiceFluidLitresCharterDutyRosterUpliftRes;
        double ancillaryShareCharterDutyRosterBlockRes = VTSCharterDutyRosterCalc.ancillaryShareCharterDutyRosterBlock((double) units * 2.38 + 22.8, (double) units * 0.63 + 12.7);
        score += (long) ancillaryShareCharterDutyRosterBlockRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterDutyRosterBeltAmountRes = VTSCharterDutyRosterHandler.reactCharterDutyRosterBeltAmount("unknown", 1156L, 812L);
        score += reactCharterDutyRosterBeltAmountRes;
        String labelCharterDutyRosterUpliftRes = VTSCharterDutyRosterMapper.labelCharterDutyRosterUplift((double) units * 1.46 + 27.5, units * 1L + 20L);
        notes = notes + ("|" + labelCharterDutyRosterUpliftRes);
        String rateCharterDutyRosterLoungeLadderRes = VTSCharterDutyRosterPolicy.rateCharterDutyRosterLoungeLadder(2269L, 973L);
        notes = notes + ("," + rateCharterDutyRosterLoungeLadderRes);
        long excessCharterDutyRosterLoadRes = VTSCharterDutyRosterJob.excessCharterDutyRosterLoad(new ArrayList<>(List.of(80L, 15L, 82L, 79L, 23L)), 1160L);
        score += excessCharterDutyRosterLoadRes;
        String windowNowCharterDutyRosterBeltRes = VTSCharterDutyRosterSchedule.windowNowCharterDutyRosterBelt(2947L, 2926L);
        notes = notes + ("/" + windowNowCharterDutyRosterBeltRes);
        String encodeCharterDutyRosterFuelRes = VTSCharterDutyRosterAdapter.encodeCharterDutyRosterFuel(2580L);
        notes = notes + ("/" + encodeCharterDutyRosterFuelRes);
        long scoreCharterDutyRosterRes = VTSCharterDutyRoster.scoreCharterDutyRoster(725L, 1149L, 2507L, false);
        score += scoreCharterDutyRosterRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterDutyRosterTaxiRes = VTSCharterDutyRosterPolicy.rateCharterDutyRosterTaxi(387L, 524L, 609L);
        notes = notes + ("," + rateCharterDutyRosterTaxiRes);
        long escalateCharterDutyRosterRes = VTSCharterDutyRoster.escalateCharterDutyRoster(units * 7L + 19L, units * 4L + 19L);
        score += escalateCharterDutyRosterRes;
        long excessCharterDutyRosterApronRes = VTSCharterDutyRosterJob.excessCharterDutyRosterApron(new ArrayList<>(List.of(22L, 56L, 58L, 80L)), 1656L);
        score += excessCharterDutyRosterApronRes;
        boolean checkCharterDutyRosterTailOkRes = VTSCharterDutyRosterValidator.checkCharterDutyRosterTailOk(units * 4L + 33L, (double) units * 1.28 + 29.3);
        if (checkCharterDutyRosterTailOkRes) score += 6L;
        String checkpointCharterDutyRosterUpliftRes = VTSCharterDutyRosterAuditHook.checkpointCharterDutyRosterUplift("agent", 1008L);
        notes = notes + ("/" + checkpointCharterDutyRosterUpliftRes);
        long missedRunsCharterDutyRosterRerouteRes = VTSCharterDutyRosterSchedule.missedRunsCharterDutyRosterReroute(2447L, 2692L);
        score += missedRunsCharterDutyRosterRerouteRes;
        double ancillaryShareCharterDutyRosterPushbackRes = VTSCharterDutyRosterCalc.ancillaryShareCharterDutyRosterPushback((double) units * 2.51 + 10.6, (double) units * 1.26 + 2.9);
        score += (long) ancillaryShareCharterDutyRosterPushbackRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterDutyRosterWeatherAmountRes = VTSCharterDutyRosterHandler.respondCharterDutyRosterWeatherAmount("kiosk", units * 2L + 28L, units * 4L + 33L);
        score += respondCharterDutyRosterWeatherAmountRes;
        long ageCharterDutyRosterRes = VTSCharterDutyRoster.ageCharterDutyRoster(333L, 594L);
        score += ageCharterDutyRosterRes;
        long envelopeSumCharterDutyRosterTaxiRes = VTSCharterDutyRosterAdapter.envelopeSumCharterDutyRosterTaxi(new ArrayList<>(List.of(27L, 83L, 81L)));
        score += envelopeSumCharterDutyRosterTaxiRes;
        boolean screenCharterDutyRosterLoadOkRes = VTSCharterDutyRosterValidator.screenCharterDutyRosterLoadOk(62.2, 1215L);
        if (screenCharterDutyRosterLoadOkRes) score += 8L;
        long vetCharterDutyRosterLoadErrorsRes = VTSCharterDutyRosterValidator.vetCharterDutyRosterLoadErrors(units * 2L + 27L, units * 3L + 39L);
        score += vetCharterDutyRosterLoadErrorsRes;
        double turnBufferMinCharterDutyRosterRampRes = VTSCharterDutyRosterCalc.turnBufferMinCharterDutyRosterRamp((double) units * 2.23 + 27.0, (double) units * 3.96 + 21.0, (double) units * 2.74 + 28.3, (double) units * 3.75 + 19.2);
        score += (long) turnBufferMinCharterDutyRosterRampRes;
        String validateCharterDutyRosterBoardingVerdictRes = VTSCharterDutyRosterValidator.validateCharterDutyRosterBoardingVerdict(2818L, 16.1);
        notes = notes + ("|" + validateCharterDutyRosterBoardingVerdictRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterDutyRosterPaxRes = VTSCharterDutyRosterAuditHook.stampCharterDutyRosterPax(caseId + "-a", caseId + "-d", units * 1L + 36L, units * 1L + 25L);
        notes = notes + (";" + stampCharterDutyRosterPaxRes);
        String decideCharterDutyRosterUpgradeScoreRes = VTSCharterDutyRosterPolicy.decideCharterDutyRosterUpgradeScore(390L, 2707L, 1742L);
        notes = notes + ("," + decideCharterDutyRosterUpgradeScoreRes);
        long spreadOfCharterDutyRosterSlotRes = VTSCharterDutyRosterJob.spreadOfCharterDutyRosterSlot(new ArrayList<>(List.of(units * 7L + 13L, units * 7L + 29L, units * 9L + 16L)));
        score += spreadOfCharterDutyRosterSlotRes;
        String screenCharterDutyRosterRadarNotesRes = VTSCharterDutyRosterValidator.screenCharterDutyRosterRadarNotes(units * 3L + 33L, units * 6L + 23L);
        notes = notes + ("|" + screenCharterDutyRosterRadarNotesRes);
        double reserveFuelKgCharterDutyRosterCargoRes = VTSCharterDutyRosterCalc.reserveFuelKgCharterDutyRosterCargo((double) units * 1.41 + 7.3, (double) units * 0.83 + 14.0, (double) units * 3.29 + 23.4);
        score += (long) reserveFuelKgCharterDutyRosterCargoRes;
        String exportCharterDutyRosterPalletRes = VTSCharterDutyRosterMapper.exportCharterDutyRosterPallet((double) units * 0.61 + 25.4, units * 8L + 37L);
        notes = notes + ("|" + exportCharterDutyRosterPalletRes);
        String classifyCharterDutyRosterHangarLadderRes = VTSCharterDutyRosterPolicy.classifyCharterDutyRosterHangarLadder(1235L, 689L);
        notes = notes + (";" + classifyCharterDutyRosterHangarLadderRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long nearestCharterDutyRosterPointRes = VTSCharterDutyRoster.nearestCharterDutyRosterPoint(719L, new ArrayList<>(List.of(64L, 68L, 23L, 73L, 60L)));
        score += nearestCharterDutyRosterPointRes;
        String classifyCharterDutyRosterLoadRes = VTSCharterDutyRoster.classifyCharterDutyRosterLoad((double) units * 2.82 + 11.6, (double) units * 2.74 + 21.5, (double) units * 3.57 + 2.3);
        notes = notes + (";" + classifyCharterDutyRosterLoadRes);
        List<Long> rationCharterDutyRosterRes = VTSCharterDutyRoster.rationCharterDutyRoster(new ArrayList<>(List.of(units * 4L + 24L, units * 8L + 27L, units * 9L + 14L, units * 6L + 23L, units * 7L + 17L)), units * 9L + 33L);
        score += rationCharterDutyRosterRes.size();
        long longestStreakCharterDutyRosterMileageRes = VTSCharterDutyRosterJob.longestStreakCharterDutyRosterMileage(new ArrayList<>(List.of(46L, 81L, 73L, 36L, 64L)), 2480L);
        score += longestStreakCharterDutyRosterMileageRes;
        String windowNowCharterDutyRosterSlottingRes = VTSCharterDutyRosterSchedule.windowNowCharterDutyRosterSlotting(2231L, 2642L);
        notes = notes + ("|" + windowNowCharterDutyRosterSlottingRes);
        String negotiateCharterDutyRosterSlotRes = VTSCharterDutyRosterAdapter.negotiateCharterDutyRosterSlot(743L, "RADAR");
        notes = notes + ("|" + negotiateCharterDutyRosterSlotRes);
        long envelopeSumCharterDutyRosterHangarRes = VTSCharterDutyRosterAdapter.envelopeSumCharterDutyRosterHangar(new ArrayList<>(List.of(units * 5L + 21L, units * 1L + 38L, units * 3L + 31L, units * 8L + 9L)));
        score += envelopeSumCharterDutyRosterHangarRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterDutyRosterLoadRes = VTSCharterDutyRosterMapper.digestCharterDutyRosterLoad((double) units * 2.67 + 28.5, units * 3L + 7L);
        notes = notes + (";" + digestCharterDutyRosterLoadRes);
        String exportCharterDutyRosterConnectRes = VTSCharterDutyRosterMapper.exportCharterDutyRosterConnect(units * 6L + 11L, (double) units * 1.97 + 23.5);
        notes = notes + (";" + exportCharterDutyRosterConnectRes);
        long collapseRepeatsCharterDutyRosterTowRes = VTSCharterDutyRosterJob.collapseRepeatsCharterDutyRosterTow(new ArrayList<>(List.of(units * 3L + 2L, units * 6L + 24L, units * 6L + 9L)));
        score += collapseRepeatsCharterDutyRosterTowRes;
        long runningBalanceCharterDutyRosterBoardingRes = VTSCharterDutyRosterJob.runningBalanceCharterDutyRosterBoarding(new ArrayList<>(List.of(54L, 50L, 50L, 2L, 31L)), 1777L);
        score += runningBalanceCharterDutyRosterBoardingRes;
        long sampledSumCharterDutyRosterRadarRes = VTSCharterDutyRosterJob.sampledSumCharterDutyRosterRadar(new ArrayList<>(List.of(50L, 32L, 12L, 25L)));
        score += sampledSumCharterDutyRosterRadarRes;
        String classifyCharterDutyRosterDeiceTreeRes = VTSCharterDutyRosterPolicy.classifyCharterDutyRosterDeiceTree(units * 6L + 33L, units * 3L + 28L, units * 8L + 11L);
        notes = notes + ("," + classifyCharterDutyRosterDeiceTreeRes);
        boolean checkCharterDutyRosterUpgradeOkRes = VTSCharterDutyRosterValidator.checkCharterDutyRosterUpgradeOk(29.6, 2877L);
        if (checkCharterDutyRosterUpgradeOkRes) score += 8L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterDutyRosterLoungeTreeRes = VTSCharterDutyRosterPolicy.decideCharterDutyRosterLoungeTree(units * 7L + 33L, units * 3L + 37L, units * 6L + 9L);
        notes = notes + ("|" + decideCharterDutyRosterLoungeTreeRes);
        String viewCharterDutyRosterCabinRes = VTSCharterDutyRosterMapper.viewCharterDutyRosterCabin(units * 3L + 15L, (double) units * 3.29 + 14.8);
        notes = notes + ("|" + viewCharterDutyRosterCabinRes);
        boolean withinLimitCharterDutyRosterRes = VTSCharterDutyRoster.withinLimitCharterDutyRoster((double) units * 2.83 + 10.4, (double) units * 3.27 + 21.4, (double) units * 2.5 + 4.1);
        if (withinLimitCharterDutyRosterRes) score += 2L;
        long respondCharterDutyRosterRadarWeightRes = VTSCharterDutyRosterHandler.respondCharterDutyRosterRadarWeight("publish", units * 5L + 8L, units * 3L + 16L);
        score += respondCharterDutyRosterRadarWeightRes;
        String summaryCharterDutyRosterKioskRes = VTSCharterDutyRosterMapper.summaryCharterDutyRosterKiosk((double) units * 2.0 + 15.5, units * 3L + 15L);
        notes = notes + (";" + summaryCharterDutyRosterKioskRes);
        long envelopeSumCharterDutyRosterTowRes = VTSCharterDutyRosterAdapter.envelopeSumCharterDutyRosterTow(new ArrayList<>(List.of(13L, 18L, 44L, 27L)));
        score += envelopeSumCharterDutyRosterTowRes;
        long vetCharterDutyRosterDeiceErrorsRes = VTSCharterDutyRosterValidator.vetCharterDutyRosterDeiceErrors(70.8, 282L);
        score += vetCharterDutyRosterDeiceErrorsRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long roundedPriceCharterDutyRosterRes = VTSCharterDutyRoster.roundedPriceCharterDutyRoster(1411L, 1613L, false);
        score += roundedPriceCharterDutyRosterRes;
        long compoundCharterDutyRosterPenaltyRes = VTSCharterDutyRoster.compoundCharterDutyRosterPenalty(1123L, 2578L);
        score += compoundCharterDutyRosterPenaltyRes;
        String routeCharterDutyRosterMileageRes = VTSCharterDutyRosterPolicy.routeCharterDutyRosterMileage(units * 7L + 12L, units * 9L + 23L, units * 1L + 20L);
        notes = notes + ("," + routeCharterDutyRosterMileageRes);
        long reactCharterDutyRosterMealWeightRes = VTSCharterDutyRosterHandler.reactCharterDutyRosterMealWeight("coupon", 2370L, 2674L);
        score += reactCharterDutyRosterMealWeightRes;
        double yieldPerMileCharterDutyRosterSectorRes = VTSCharterDutyRosterCalc.yieldPerMileCharterDutyRosterSector((double) units * 0.94 + 23.6, (double) units * 1.09 + 16.3);
        score += (long) yieldPerMileCharterDutyRosterSectorRes;
        long respondCharterDutyRosterTaxiWeightRes = VTSCharterDutyRosterHandler.respondCharterDutyRosterTaxiWeight("publish", 484L, 1066L);
        score += respondCharterDutyRosterTaxiWeightRes;
        double takeoffMassKgCharterDutyRosterHangarRes = VTSCharterDutyRosterCalc.takeoffMassKgCharterDutyRosterHangar((double) units * 1.22 + 3.2, (double) units * 1.52 + 17.6, (double) units * 2.05 + 27.8, (double) units * 2.14 + 3.7);
        score += (long) takeoffMassKgCharterDutyRosterHangarRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterDutyRosterFuelRes = VTSCharterDutyRosterAdapter.wrapCharterDutyRosterFuel("DRAFT", units * 6L + 19L);
        notes = notes + ("/" + wrapCharterDutyRosterFuelRes);
        boolean flagRepeatCharterDutyRosterRes = VTSCharterDutyRoster.flagRepeatCharterDutyRoster(new ArrayList<>(List.of(units * 8L + 40L, units * 2L + 38L, units * 2L + 11L, units * 1L + 10L)), units * 6L + 29L, units * 1L + 20L);
        if (flagRepeatCharterDutyRosterRes) score += 8L;
        String digestCharterDutyRosterPaxRes = VTSCharterDutyRosterMapper.digestCharterDutyRosterPax((double) units * 2.32 + 29.8, units * 7L + 25L);
        notes = notes + ("|" + digestCharterDutyRosterPaxRes);
        String wrapCharterDutyRosterStandRes = VTSCharterDutyRosterAdapter.wrapCharterDutyRosterStand("CABIN", units * 1L + 16L);
        notes = notes + (";" + wrapCharterDutyRosterStandRes);
        long penaltyCharterDutyRosterDelayRes = VTSCharterDutyRoster.penaltyCharterDutyRosterDelay(2997L, 189L);
        score += penaltyCharterDutyRosterDelayRes;
        String settledStateCharterDutyRosterRes = VTSCharterDutyRoster.settledStateCharterDutyRoster(new ArrayList<>(List.of(units * 9L + 40L, units * 4L + 7L, units * 8L + 4L, units * 5L + 31L, units * 3L + 2L)));
        notes = notes + ("|" + settledStateCharterDutyRosterRes);
        double reserveFuelKgCharterDutyRosterRadarRes = VTSCharterDutyRosterCalc.reserveFuelKgCharterDutyRosterRadar((double) units * 1.86 + 3.1, (double) units * 0.72 + 25.8, (double) units * 2.23 + 29.4);
        score += (long) reserveFuelKgCharterDutyRosterRadarRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterDutyRosterCargoErrorsRes = VTSCharterDutyRosterValidator.screenCharterDutyRosterCargoErrors(2676L, 42L);
        score += screenCharterDutyRosterCargoErrorsRes;
        String stampCharterDutyRosterMealRes = VTSCharterDutyRosterAuditHook.stampCharterDutyRosterMeal("desk", "desk", 214L, 1948L);
        notes = notes + ("/" + stampCharterDutyRosterMealRes);
        String wrapCharterDutyRosterCrewRes = VTSCharterDutyRosterAdapter.wrapCharterDutyRosterCrew("TAXI", units * 5L + 24L);
        notes = notes + ("/" + wrapCharterDutyRosterCrewRes);
        long validateCharterDutyRosterBagErrorsRes = VTSCharterDutyRosterValidator.validateCharterDutyRosterBagErrors(7.0, 2122L);
        score += validateCharterDutyRosterBagErrorsRes;
        String encodeCharterDutyRosterManifestRes = VTSCharterDutyRosterAdapter.encodeCharterDutyRosterManifest(512L);
        notes = notes + ("/" + encodeCharterDutyRosterManifestRes);
        String routeCharterDutyRosterSectorLadderRes = VTSCharterDutyRosterPolicy.routeCharterDutyRosterSectorLadder(1368L, 1912L);
        notes = notes + (";" + routeCharterDutyRosterSectorLadderRes);
        long cappedAverageCharterDutyRosterRes = VTSCharterDutyRoster.cappedAverageCharterDutyRoster(new ArrayList<>(List.of(8L, 87L, 51L, 65L, 45L)), new ArrayList<>(List.of(83L, 87L, 58L, 12L)));
        score += cappedAverageCharterDutyRosterRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterDutyRosterDispatchRes = VTSCharterDutyRosterJob.collapseRepeatsCharterDutyRosterDispatch(new ArrayList<>(List.of(units * 8L + 13L, units * 3L + 4L, units * 3L + 5L, units * 3L + 32L, units * 9L + 6L)));
        score += collapseRepeatsCharterDutyRosterDispatchRes;
        String routeCharterDutyRosterDeiceRes = VTSCharterDutyRosterPolicy.routeCharterDutyRosterDeice(units * 9L + 23L, units * 9L + 39L, units * 5L + 23L);
        notes = notes + ("/" + routeCharterDutyRosterDeiceRes);
        long trimmedAverageCharterDutyRosterRes = VTSCharterDutyRoster.trimmedAverageCharterDutyRoster(new ArrayList<>(List.of(76L, 83L, 24L)), new ArrayList<>(List.of(4L, 69L, 32L, 2L, 60L)));
        score += trimmedAverageCharterDutyRosterRes;
        long envelopeSumCharterDutyRosterWeatherRes = VTSCharterDutyRosterAdapter.envelopeSumCharterDutyRosterWeather(new ArrayList<>(List.of(units * 6L + 30L, units * 4L + 32L, units * 5L + 36L, units * 7L + 16L)));
        score += envelopeSumCharterDutyRosterWeatherRes;
        long nextOpenDayCharterDutyRosterBagRes = VTSCharterDutyRosterSchedule.nextOpenDayCharterDutyRosterBag(2407L, new ArrayList<>(List.of(55L, 13L, 82L, 39L)));
        score += nextOpenDayCharterDutyRosterBagRes;
        String respondCharterDutyRosterGateRes = VTSCharterDutyRosterHandler.respondCharterDutyRosterGate("mileage", units * 6L + 35L);
        notes = notes + ("|" + respondCharterDutyRosterGateRes);
        String classifyCharterDutyRosterCargoRes = VTSCharterDutyRosterPolicy.classifyCharterDutyRosterCargo(units * 6L + 20L, units * 7L + 3L, units * 7L + 37L);
        notes = notes + ("," + classifyCharterDutyRosterCargoRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterDutyRosterStandRes = VTSCharterDutyRosterJob.excessCharterDutyRosterStand(new ArrayList<>(List.of(37L, 67L, 81L)), 1671L);
        score += excessCharterDutyRosterStandRes;
        long longestStreakCharterDutyRosterCabinRes = VTSCharterDutyRosterJob.longestStreakCharterDutyRosterCabin(new ArrayList<>(List.of(7L, 76L, 75L, 63L, 33L)), 497L);
        score += longestStreakCharterDutyRosterCabinRes;
        long weighCharterDutyRosterAgingRes = VTSCharterDutyRoster.weighCharterDutyRosterAging(units * 9L + 22L, units * 1L + 36L);
        score += weighCharterDutyRosterAgingRes;
        long nextOpenDayCharterDutyRosterSlotRes = VTSCharterDutyRosterSchedule.nextOpenDayCharterDutyRosterSlot(units * 3L + 12L, new ArrayList<>(List.of(units * 1L + 31L, units * 2L + 25L, units * 9L + 38L, units * 7L + 12L)));
        score += nextOpenDayCharterDutyRosterSlotRes;
        String stampCharterDutyRosterUpliftRes = VTSCharterDutyRosterAuditHook.stampCharterDutyRosterUplift(caseId + "-d", caseId + "-d", units * 3L + 12L, units * 5L + 9L);
        notes = notes + ("|" + stampCharterDutyRosterUpliftRes);
        double delayCompensationCharterDutyRosterTaxiRes = VTSCharterDutyRosterCalc.delayCompensationCharterDutyRosterTaxi((double) units * 3.21 + 6.3, (double) units * 2.36 + 20.1, (double) units * 0.91 + 7.2, (double) units * 2.12 + 4.7, (double) units * 1.34 + 25.7);
        score += (long) delayCompensationCharterDutyRosterTaxiRes;
        boolean canProcessCharterDutyRosterRes = VTSCharterDutyRoster.canProcessCharterDutyRoster(units * 5L + 4L, units * 4L + 20L, units * 7L + 40L);
        if (canProcessCharterDutyRosterRes) score += 5L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterDutyRoster review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkDigitCharterDutyRosterRes = VTSCharterDutyRoster.checkDigitCharterDutyRoster(units * 2L + 31L);
        score += checkDigitCharterDutyRosterRes;
        String labelCharterDutyRosterKioskRes = VTSCharterDutyRosterMapper.labelCharterDutyRosterKiosk((double) units * 2.44 + 1.9, units * 7L + 38L);
        notes = notes + ("," + labelCharterDutyRosterKioskRes);
        String stampCharterDutyRosterRes = VTSCharterDutyRoster.stampCharterDutyRoster(caseId + "-d", caseId + "-b", units * 6L + 6L, units * 8L + 32L);
        notes = notes + ("/" + stampCharterDutyRosterRes);
        long smoothCharterDutyRosterDemandRes = VTSCharterDutyRoster.smoothCharterDutyRosterDemand(new ArrayList<>(List.of(30L, 8L, 82L, 6L, 13L)));
        score += smoothCharterDutyRosterDemandRes;
        long runningBalanceCharterDutyRosterLoungeRes = VTSCharterDutyRosterJob.runningBalanceCharterDutyRosterLounge(new ArrayList<>(List.of(56L, 83L, 62L, 4L)), 1115L);
        score += runningBalanceCharterDutyRosterLoungeRes;
        boolean enforceCharterDutyRosterLimitRes = VTSCharterDutyRoster.enforceCharterDutyRosterLimit(31.6, 65.0, 41.5);
        if (enforceCharterDutyRosterLimitRes) score += 3L;
        long modularCharterDutyRosterKeyRes = VTSCharterDutyRoster.modularCharterDutyRosterKey(1414L);
        score += modularCharterDutyRosterKeyRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterDutyRoster(String caseId, long units) {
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
