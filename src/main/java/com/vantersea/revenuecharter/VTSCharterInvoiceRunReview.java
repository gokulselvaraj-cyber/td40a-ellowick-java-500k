package com.vantersea.revenuecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterInvoiceRun: runs every rule and layer of the entity in steps. */
public final class VTSCharterInvoiceRunReview {
    private VTSCharterInvoiceRunReview() {}

    // CharterInvoiceRun review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCharterInvoiceRunStandAmountRes = VTSCharterInvoiceRunHandler.handleCharterInvoiceRunStandAmount("fuel", units * 7L + 23L, units * 5L + 29L);
        score += handleCharterInvoiceRunStandAmountRes;
        long routeApprovalCharterInvoiceRunRes = VTSCharterInvoiceRun.routeApprovalCharterInvoiceRun(units * 5L + 17L, units * 9L + 6L);
        score += routeApprovalCharterInvoiceRunRes;
        String classifyCharterInvoiceRunUpliftRes = VTSCharterInvoiceRunPolicy.classifyCharterInvoiceRunUplift(units * 7L + 11L, units * 6L + 12L, units * 3L + 22L);
        notes = notes + ("," + classifyCharterInvoiceRunUpliftRes);
        String routeCharterInvoiceRunTowRes = VTSCharterInvoiceRunPolicy.routeCharterInvoiceRunTow(780L, 1520L, 192L);
        notes = notes + ("," + routeCharterInvoiceRunTowRes);
        long respondCharterInvoiceRunDispatchWeightRes = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunDispatchWeight("load", units * 9L + 5L, units * 4L + 39L);
        score += respondCharterInvoiceRunDispatchWeightRes;
        double deiceFluidLitresCharterInvoiceRunCrewRes = VTSCharterInvoiceRunCalc.deiceFluidLitresCharterInvoiceRunCrew((double) units * 1.52 + 18.8, (double) units * 2.21 + 7.1, (double) units * 2.2 + 17.2);
        score += (long) deiceFluidLitresCharterInvoiceRunCrewRes;
        boolean handleCharterInvoiceRunUpgradeAcceptsRes = VTSCharterInvoiceRunHandler.handleCharterInvoiceRunUpgradeAccepts("check", 1027L, 803L);
        if (handleCharterInvoiceRunUpgradeAcceptsRes) score += 3L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitCharterInvoiceRunRes = VTSCharterInvoiceRun.freeUnitCharterInvoiceRun(2681L, 726L);
        score += freeUnitCharterInvoiceRunRes;
        long spreadOfCharterInvoiceRunKioskRes = VTSCharterInvoiceRunJob.spreadOfCharterInvoiceRunKiosk(new ArrayList<>(List.of(units * 8L + 32L, units * 8L + 2L, units * 9L + 7L)));
        score += spreadOfCharterInvoiceRunKioskRes;
        long priceCharterInvoiceRunSlottingWeightRes = VTSCharterInvoiceRun.priceCharterInvoiceRunSlottingWeight(units * 6L + 5L);
        score += priceCharterInvoiceRunSlottingWeightRes;
        String screenCharterInvoiceRunUpliftVerdictRes = VTSCharterInvoiceRunValidator.screenCharterInvoiceRunUpliftVerdict(854L, 214L, 2623L);
        notes = notes + ("/" + screenCharterInvoiceRunUpliftVerdictRes);
        List<Long> chunkByLoadCharterInvoiceRunUpgradeRes = VTSCharterInvoiceRunJob.chunkByLoadCharterInvoiceRunUpgrade(new ArrayList<>(List.of(19L, 83L, 19L)), 2102L);
        score += chunkByLoadCharterInvoiceRunUpgradeRes.size();
        String classifyCharterInvoiceRunLoadRes = VTSCharterInvoiceRun.classifyCharterInvoiceRunLoad((double) units * 3.26 + 6.0, (double) units * 1.37 + 28.5, (double) units * 1.04 + 15.8);
        notes = notes + ("|" + classifyCharterInvoiceRunLoadRes);
        long netDifferenceCharterInvoiceRunRes = VTSCharterInvoiceRun.netDifferenceCharterInvoiceRun(new ArrayList<>(List.of(units * 9L + 9L, units * 5L + 3L, units * 4L + 27L, units * 6L + 4L)), new ArrayList<>(List.of(units * 9L + 30L, units * 2L + 37L, units * 7L + 3L)), units * 7L + 16L);
        score += netDifferenceCharterInvoiceRunRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterInvoiceRunHoldRes = VTSCharterInvoiceRunAdapter.encodeCharterInvoiceRunHold(971L);
        notes = notes + ("/" + encodeCharterInvoiceRunHoldRes);
        String stampCharterInvoiceRunRes = VTSCharterInvoiceRun.stampCharterInvoiceRun("desk", "batch", 2788L, 1372L);
        notes = notes + ("," + stampCharterInvoiceRunRes);
        long sampledSumCharterInvoiceRunTurnRes = VTSCharterInvoiceRunJob.sampledSumCharterInvoiceRunTurn(new ArrayList<>(List.of(units * 2L + 12L, units * 6L + 10L, units * 8L + 32L)));
        score += sampledSumCharterInvoiceRunTurnRes;
        long excessCharterInvoiceRunMealRes = VTSCharterInvoiceRunJob.excessCharterInvoiceRunMeal(new ArrayList<>(List.of(units * 1L + 22L, units * 4L + 11L, units * 5L + 28L, units * 6L + 36L, units * 8L + 36L)), units * 8L + 39L);
        score += excessCharterInvoiceRunMealRes;
        double tripFuelKgCharterInvoiceRunSectorRes = VTSCharterInvoiceRunCalc.tripFuelKgCharterInvoiceRunSector((double) units * 2.73 + 29.9, (double) units * 0.56 + 15.4, (double) units * 0.78 + 17.8, (double) units * 1.66 + 13.4);
        score += (long) tripFuelKgCharterInvoiceRunSectorRes;
        boolean screenCharterInvoiceRunGateOkRes = VTSCharterInvoiceRunValidator.screenCharterInvoiceRunGateOk(1191L, 1171L);
        if (screenCharterInvoiceRunGateOkRes) score += 2L;
        double delayCompensationCharterInvoiceRunBagRes = VTSCharterInvoiceRunCalc.delayCompensationCharterInvoiceRunBag((double) units * 2.9 + 21.6, (double) units * 3.44 + 15.1, (double) units * 2.18 + 15.2, (double) units * 1.13 + 1.6, (double) units * 0.9 + 18.0);
        score += (long) delayCompensationCharterInvoiceRunBagRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterInvoiceRunRampRes = VTSCharterInvoiceRunMapper.summaryCharterInvoiceRunRamp(units * 8L + 17L, units * 6L + 17L, units * 2L + 16L);
        notes = notes + (";" + summaryCharterInvoiceRunRampRes);
        long spreadOfCharterInvoiceRunBeltRes = VTSCharterInvoiceRunJob.spreadOfCharterInvoiceRunBelt(new ArrayList<>(List.of(units * 1L + 26L, units * 5L + 25L, units * 7L + 17L, units * 3L + 21L, units * 9L + 40L)));
        score += spreadOfCharterInvoiceRunBeltRes;
        boolean respondCharterInvoiceRunTailAcceptsRes = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunTailAccepts("hangar", 2165L, 2912L);
        if (respondCharterInvoiceRunTailAcceptsRes) score += 3L;
        String judgeCharterInvoiceRunTowRes = VTSCharterInvoiceRunPolicy.judgeCharterInvoiceRunTow(units * 1L + 38L, units * 5L + 7L, units * 2L + 10L);
        notes = notes + ("/" + judgeCharterInvoiceRunTowRes);
        String labelCharterInvoiceRunCabinRes = VTSCharterInvoiceRunMapper.labelCharterInvoiceRunCabin(units * 4L + 14L, units * 7L + 2L);
        notes = notes + ("," + labelCharterInvoiceRunCabinRes);
        String windowNowCharterInvoiceRunPaxRes = VTSCharterInvoiceRunSchedule.windowNowCharterInvoiceRunPax(units * 1L + 16L, units * 3L + 38L);
        notes = notes + ("|" + windowNowCharterInvoiceRunPaxRes);
        String respondCharterInvoiceRunTurnStrictRes = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunTurnStrict("sector", 2316L, 12L);
        notes = notes + (";" + respondCharterInvoiceRunTurnStrictRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterInvoiceRunCargoRes = VTSCharterInvoiceRunJob.batchCountCharterInvoiceRunCargo(new ArrayList<>(List.of(6L, 82L, 61L)), 1664L);
        score += batchCountCharterInvoiceRunCargoRes;
        String gradeCharterInvoiceRunMileageScoreRes = VTSCharterInvoiceRunPolicy.gradeCharterInvoiceRunMileageScore(units * 8L + 20L, units * 9L + 25L, units * 5L + 4L);
        notes = notes + (";" + gradeCharterInvoiceRunMileageScoreRes);
        String rateCharterInvoiceRunManifestLadderRes = VTSCharterInvoiceRunPolicy.rateCharterInvoiceRunManifestLadder(units * 8L + 15L, units * 8L + 22L);
        notes = notes + ("|" + rateCharterInvoiceRunManifestLadderRes);
        String trailCharterInvoiceRunRes = VTSCharterInvoiceRun.trailCharterInvoiceRun(caseId + "-a", caseId + "-c", units * 1L + 27L, units * 6L + 23L);
        notes = notes + ("|" + trailCharterInvoiceRunRes);
        long runningBalanceCharterInvoiceRunCabinRes = VTSCharterInvoiceRunJob.runningBalanceCharterInvoiceRunCabin(new ArrayList<>(List.of(units * 8L + 34L, units * 5L + 39L, units * 7L + 12L, units * 5L + 6L, units * 2L + 32L)), units * 4L + 40L);
        score += runningBalanceCharterInvoiceRunCabinRes;
        boolean screenCharterInvoiceRunKioskOkRes = VTSCharterInvoiceRunValidator.screenCharterInvoiceRunKioskOk(1852L, 2224L);
        if (screenCharterInvoiceRunKioskOkRes) score += 5L;
        double deiceFluidLitresCharterInvoiceRunTowRes = VTSCharterInvoiceRunCalc.deiceFluidLitresCharterInvoiceRunTow((double) units * 3.92 + 28.8, (double) units * 3.96 + 8.4, (double) units * 0.55 + 18.9);
        score += (long) deiceFluidLitresCharterInvoiceRunTowRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterInvoiceRunCrewRes = VTSCharterInvoiceRunAuditHook.stampCharterInvoiceRunCrew(caseId + "-b", caseId + "-d", units * 7L + 28L, units * 7L + 30L);
        notes = notes + ("|" + stampCharterInvoiceRunCrewRes);
        List<Long> tallyBandsCharterInvoiceRunDeiceRes = VTSCharterInvoiceRunJob.tallyBandsCharterInvoiceRunDeice(new ArrayList<>(List.of(24L, 82L, 23L)));
        score += tallyBandsCharterInvoiceRunDeiceRes.size();
        String trailCharterInvoiceRunStandRes = VTSCharterInvoiceRunAuditHook.trailCharterInvoiceRunStand(caseId + "-d", caseId + "-c", units * 3L + 27L, units * 2L + 31L);
        notes = notes + (";" + trailCharterInvoiceRunStandRes);
        long roundedPriceCharterInvoiceRunRes = VTSCharterInvoiceRun.roundedPriceCharterInvoiceRun(units * 7L + 39L, units * 4L + 33L, (units % 2L) == 1L);
        score += roundedPriceCharterInvoiceRunRes;
        String wrapCharterInvoiceRunLoungeRes = VTSCharterInvoiceRunAdapter.wrapCharterInvoiceRunLounge("APRON", 23L);
        notes = notes + ("," + wrapCharterInvoiceRunLoungeRes);
        long decodeCharterInvoiceRunLoadRes = VTSCharterInvoiceRunAdapter.decodeCharterInvoiceRunLoad("BAG");
        score += decodeCharterInvoiceRunLoadRes;
        long ageCharterInvoiceRunRes = VTSCharterInvoiceRun.ageCharterInvoiceRun(units * 2L + 27L, units * 9L + 7L);
        score += ageCharterInvoiceRunRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCharterInvoiceRunWeightedRes = VTSCharterInvoiceRun.averageCharterInvoiceRunWeighted(new ArrayList<>(List.of(79L, 70L, 64L, 89L, 17L)), new ArrayList<>(List.of(11L, 30L, 28L, 19L, 57L)));
        score += averageCharterInvoiceRunWeightedRes;
        long reactCharterInvoiceRunFareWeightRes = VTSCharterInvoiceRunHandler.reactCharterInvoiceRunFareWeight("reroute", units * 6L + 20L, units * 2L + 6L);
        score += reactCharterInvoiceRunFareWeightRes;
        String negotiateCharterInvoiceRunConnectRes = VTSCharterInvoiceRunAdapter.negotiateCharterInvoiceRunConnect(1483L, "CHECKED");
        notes = notes + ("|" + negotiateCharterInvoiceRunConnectRes);
        String rateCharterInvoiceRunCargoMemberRes = VTSCharterInvoiceRunPolicy.rateCharterInvoiceRunCargoMember(units * 6L + 2L, units * 1L + 20L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterInvoiceRunCargoMemberRes);
        String negotiateCharterInvoiceRunFareRes = VTSCharterInvoiceRunAdapter.negotiateCharterInvoiceRunFare(1780L, "UPGRADE");
        notes = notes + (";" + negotiateCharterInvoiceRunFareRes);
        String windowForCharterInvoiceRunRes = VTSCharterInvoiceRun.windowForCharterInvoiceRun(units * 4L + 5L, units * 9L + 31L);
        notes = notes + ("|" + windowForCharterInvoiceRunRes);
        long pointsLoadingCharterInvoiceRunRes = VTSCharterInvoiceRun.pointsLoadingCharterInvoiceRun(874L, 1799L);
        score += pointsLoadingCharterInvoiceRunRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterInvoiceRunFuelRadarRes = VTSCharterInvoiceRunJob.runningBalanceCharterInvoiceRunFuelRadar(new ArrayList<>(List.of(3L, 55L, 60L)), 1012L);
        score += runningBalanceCharterInvoiceRunFuelRadarRes;
        String reactCharterInvoiceRunMileageRes = VTSCharterInvoiceRunHandler.reactCharterInvoiceRunMileage("send", units * 9L + 22L);
        notes = notes + ("," + reactCharterInvoiceRunMileageRes);
        boolean isDuplicateCharterInvoiceRunRes = VTSCharterInvoiceRun.isDuplicateCharterInvoiceRun(new ArrayList<>(List.of(50L, 43L, 81L, 43L, 34L)), 2368L, 349L);
        if (isDuplicateCharterInvoiceRunRes) score += 7L;
        String snapshotCharterInvoiceRunDispatchRes = VTSCharterInvoiceRunMapper.snapshotCharterInvoiceRunDispatch(units * 6L + 27L, units * 2L + 17L, units * 4L + 1L);
        notes = notes + ("," + snapshotCharterInvoiceRunDispatchRes);
        String wrapCharterInvoiceRunDispatchRes = VTSCharterInvoiceRunAdapter.wrapCharterInvoiceRunDispatch("DISPATCH", units * 5L + 20L);
        notes = notes + ("|" + wrapCharterInvoiceRunDispatchRes);
        String snapshotCharterInvoiceRunLoungeRes = VTSCharterInvoiceRunMapper.snapshotCharterInvoiceRunLounge(units * 4L + 32L, units * 2L + 18L, units * 2L + 20L);
        notes = notes + (";" + snapshotCharterInvoiceRunLoungeRes);
        String decideCharterInvoiceRunCabinRes = VTSCharterInvoiceRunPolicy.decideCharterInvoiceRunCabin(2045L, 259L, 2956L);
        notes = notes + ("," + decideCharterInvoiceRunCabinRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterInvoiceRunPaxRes = VTSCharterInvoiceRunAuditHook.stampCharterInvoiceRunPax(caseId + "-b", caseId + "-a", units * 8L + 6L, units * 4L + 17L);
        notes = notes + (";" + stampCharterInvoiceRunPaxRes);
        long nextOpenDayCharterInvoiceRunMileageRes = VTSCharterInvoiceRunSchedule.nextOpenDayCharterInvoiceRunMileage(units * 1L + 36L, new ArrayList<>(List.of(units * 3L + 12L, units * 5L + 5L, units * 9L + 20L, units * 9L + 10L)));
        score += nextOpenDayCharterInvoiceRunMileageRes;
        List<Long> tallyBandsCharterInvoiceRunTowRes = VTSCharterInvoiceRunJob.tallyBandsCharterInvoiceRunTow(new ArrayList<>(List.of(units * 9L + 11L, units * 2L + 7L, units * 4L + 7L, units * 6L + 12L, units * 9L + 24L)));
        score += tallyBandsCharterInvoiceRunTowRes.size();
        String wrapCharterInvoiceRunDispatchKioskRes = VTSCharterInvoiceRunAdapter.wrapCharterInvoiceRunDispatchKiosk("FUEL", units * 1L + 37L);
        notes = notes + ("|" + wrapCharterInvoiceRunDispatchKioskRes);
        String settledStateCharterInvoiceRunRes = VTSCharterInvoiceRun.settledStateCharterInvoiceRun(new ArrayList<>(List.of(units * 4L + 3L, units * 7L + 33L, units * 9L + 26L, units * 6L + 3L, units * 4L + 24L)));
        notes = notes + (";" + settledStateCharterInvoiceRunRes);
        long decayedCharterInvoiceRunBalanceRes = VTSCharterInvoiceRun.decayedCharterInvoiceRunBalance(756L, 1340L);
        score += decayedCharterInvoiceRunBalanceRes;
        String viewCharterInvoiceRunManifestRes = VTSCharterInvoiceRunMapper.viewCharterInvoiceRunManifest(units * 1L + 40L, units * 5L + 28L);
        notes = notes + ("|" + viewCharterInvoiceRunManifestRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterInvoiceRunMileageLadderRes = VTSCharterInvoiceRunPolicy.routeCharterInvoiceRunMileageLadder(units * 8L + 11L, units * 2L + 25L);
        notes = notes + ("/" + routeCharterInvoiceRunMileageLadderRes);
        double yieldPerMileCharterInvoiceRunMileageRes = VTSCharterInvoiceRunCalc.yieldPerMileCharterInvoiceRunMileage((double) units * 3.57 + 18.8, (double) units * 2.07 + 18.1);
        score += (long) yieldPerMileCharterInvoiceRunMileageRes;
        double reserveFuelKgCharterInvoiceRunCrewRes = VTSCharterInvoiceRunCalc.reserveFuelKgCharterInvoiceRunCrew((double) units * 0.91 + 8.7, (double) units * 2.28 + 27.5, (double) units * 3.71 + 16.6);
        score += (long) reserveFuelKgCharterInvoiceRunCrewRes;
        boolean vetCharterInvoiceRunSlottingOkRes = VTSCharterInvoiceRunValidator.vetCharterInvoiceRunSlottingOk(units * 9L + 35L, units * 1L + 6L, units * 5L + 6L);
        if (vetCharterInvoiceRunSlottingOkRes) score += 5L;
        String negotiateCharterInvoiceRunManifestRes = VTSCharterInvoiceRunAdapter.negotiateCharterInvoiceRunManifest(2079L, "UPGRADE");
        notes = notes + ("/" + negotiateCharterInvoiceRunManifestRes);
        long trimmedAverageCharterInvoiceRunRes = VTSCharterInvoiceRun.trimmedAverageCharterInvoiceRun(new ArrayList<>(List.of(76L, 6L, 49L, 81L, 54L)), new ArrayList<>(List.of(66L, 52L, 23L, 77L)));
        score += trimmedAverageCharterInvoiceRunRes;
        long validateCharterInvoiceRunPaxErrorsRes = VTSCharterInvoiceRunValidator.validateCharterInvoiceRunPaxErrors(units * 3L + 6L, units * 3L + 12L, units * 6L + 35L);
        score += validateCharterInvoiceRunPaxErrorsRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterInvoiceRunPaxRes = VTSCharterInvoiceRunJob.chunkByLoadCharterInvoiceRunPax(new ArrayList<>(List.of(2L, 83L, 46L)), 2006L);
        score += chunkByLoadCharterInvoiceRunPaxRes.size();
        long escalateCharterInvoiceRunRes = VTSCharterInvoiceRun.escalateCharterInvoiceRun(1908L, 2197L);
        score += escalateCharterInvoiceRunRes;
        long nextOpenDayCharterInvoiceRunWeatherRes = VTSCharterInvoiceRunSchedule.nextOpenDayCharterInvoiceRunWeather(2935L, new ArrayList<>(List.of(10L, 55L, 18L, 87L, 46L)));
        score += nextOpenDayCharterInvoiceRunWeatherRes;
        String windowNowCharterInvoiceRunTaxiRes = VTSCharterInvoiceRunSchedule.windowNowCharterInvoiceRunTaxi(units * 1L + 33L, units * 6L + 29L);
        notes = notes + ("/" + windowNowCharterInvoiceRunTaxiRes);
        boolean isDueCharterInvoiceRunTaxiRes = VTSCharterInvoiceRunSchedule.isDueCharterInvoiceRunTaxi(2240L, 1226L, 2019L);
        if (isDueCharterInvoiceRunTaxiRes) score += 7L;
        long splitCharterInvoiceRunFeeRes = VTSCharterInvoiceRun.splitCharterInvoiceRunFee(1500L, 2388L, 2251L);
        score += splitCharterInvoiceRunFeeRes;
        long nearestCharterInvoiceRunPointRes = VTSCharterInvoiceRun.nearestCharterInvoiceRunPoint(1080L, new ArrayList<>(List.of(15L, 5L, 71L)));
        score += nearestCharterInvoiceRunPointRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctCharterInvoiceRunCouponRes = VTSCharterInvoiceRunCalc.loadFactorPctCharterInvoiceRunCoupon((double) units * 1.47 + 6.7, (double) units * 2.05 + 20.0);
        score += (long) loadFactorPctCharterInvoiceRunCouponRes;
        long staggerCharterInvoiceRunRes = VTSCharterInvoiceRun.staggerCharterInvoiceRun(588L, 2803L, 2186L);
        score += staggerCharterInvoiceRunRes;
        String summaryCharterInvoiceRunGalleyRes = VTSCharterInvoiceRunMapper.summaryCharterInvoiceRunGalley(units * 8L + 4L, units * 8L + 18L, units * 8L + 29L);
        notes = notes + ("," + summaryCharterInvoiceRunGalleyRes);
        String routeCharterInvoiceRunBagMemberRes = VTSCharterInvoiceRunPolicy.routeCharterInvoiceRunBagMember(units * 6L + 33L, units * 6L + 27L, (units % 2L) == 1L);
        notes = notes + ("," + routeCharterInvoiceRunBagMemberRes);
        long smoothCharterInvoiceRunDemandRes = VTSCharterInvoiceRun.smoothCharterInvoiceRunDemand(new ArrayList<>(List.of(55L, 50L, 28L)));
        score += smoothCharterInvoiceRunDemandRes;
        long longestStreakCharterInvoiceRunBagRes = VTSCharterInvoiceRunJob.longestStreakCharterInvoiceRunBag(new ArrayList<>(List.of(units * 4L + 24L, units * 7L + 3L, units * 8L + 14L, units * 1L + 19L, units * 4L + 11L)), units * 9L + 29L);
        score += longestStreakCharterInvoiceRunBagRes;
        boolean absorbCharterInvoiceRunHoldAcceptsRes = VTSCharterInvoiceRunHandler.absorbCharterInvoiceRunHoldAccepts("abort", 1541L, 2567L);
        if (absorbCharterInvoiceRunHoldAcceptsRes) score += 7L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterInvoiceRunApronRes = VTSCharterInvoiceRunAdapter.decodeCharterInvoiceRunApron("TOW");
        score += decodeCharterInvoiceRunApronRes;
        long prorateCharterInvoiceRunDaysRes = VTSCharterInvoiceRun.prorateCharterInvoiceRunDays(units * 5L + 14L, units * 1L + 21L, units * 2L + 19L);
        score += prorateCharterInvoiceRunDaysRes;
        long nextOpenDayCharterInvoiceRunGateRes = VTSCharterInvoiceRunSchedule.nextOpenDayCharterInvoiceRunGate(units * 4L + 3L, new ArrayList<>(List.of(units * 3L + 16L, units * 3L + 16L, units * 1L + 31L, units * 1L + 19L, units * 9L + 33L)));
        score += nextOpenDayCharterInvoiceRunGateRes;
        double yieldPerMileCharterInvoiceRunDispatchRes = VTSCharterInvoiceRunCalc.yieldPerMileCharterInvoiceRunDispatch((double) units * 1.5 + 18.5, (double) units * 3.77 + 7.1);
        score += (long) yieldPerMileCharterInvoiceRunDispatchRes;
        boolean canProcessCharterInvoiceRunRes = VTSCharterInvoiceRun.canProcessCharterInvoiceRun(1688L, 1758L, 77L);
        if (canProcessCharterInvoiceRunRes) score += 5L;
        long nextRunCharterInvoiceRunCargoRes = VTSCharterInvoiceRunSchedule.nextRunCharterInvoiceRunCargo(units * 6L + 9L);
        score += nextRunCharterInvoiceRunCargoRes;
        double ancillaryShareCharterInvoiceRunSectorRes = VTSCharterInvoiceRunCalc.ancillaryShareCharterInvoiceRunSector((double) units * 2.93 + 27.7, (double) units * 3.87 + 17.3);
        score += (long) ancillaryShareCharterInvoiceRunSectorRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterInvoiceRunPaxTreeRes = VTSCharterInvoiceRunPolicy.decideCharterInvoiceRunPaxTree(790L, 1405L, 2939L);
        notes = notes + (";" + decideCharterInvoiceRunPaxTreeRes);
        long nextRunCharterInvoiceRunFareRes = VTSCharterInvoiceRunSchedule.nextRunCharterInvoiceRunFare(1268L);
        score += nextRunCharterInvoiceRunFareRes;
        long sampledSumCharterInvoiceRunSlottingRes = VTSCharterInvoiceRunJob.sampledSumCharterInvoiceRunSlotting(new ArrayList<>(List.of(units * 2L + 40L, units * 7L + 30L, units * 1L + 24L, units * 9L + 25L, units * 4L + 23L)));
        score += sampledSumCharterInvoiceRunSlottingRes;
        String snapshotCharterInvoiceRunConnectRes = VTSCharterInvoiceRunMapper.snapshotCharterInvoiceRunConnect(units * 1L + 27L, units * 4L + 18L);
        notes = notes + ("|" + snapshotCharterInvoiceRunConnectRes);
        String stampCharterInvoiceRunRadarRes = VTSCharterInvoiceRunAuditHook.stampCharterInvoiceRunRadar("ops", "batch", 2235L, 1388L);
        notes = notes + ("/" + stampCharterInvoiceRunRadarRes);
        String checkCharterInvoiceRunKioskVerdictRes = VTSCharterInvoiceRunValidator.checkCharterInvoiceRunKioskVerdict(2916L, 2556L, 2900L);
        notes = notes + (";" + checkCharterInvoiceRunKioskVerdictRes);
        long inspectCharterInvoiceRunSectorMaskRes = VTSCharterInvoiceRunValidator.inspectCharterInvoiceRunSectorMask(units * 6L + 5L, units * 8L + 6L);
        score += inspectCharterInvoiceRunSectorMaskRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterInvoiceRunCrewMaskRes = VTSCharterInvoiceRunValidator.vetCharterInvoiceRunCrewMask(980L, 1022L, 156L);
        score += vetCharterInvoiceRunCrewMaskRes;
        long sampledSumCharterInvoiceRunTaxiRes = VTSCharterInvoiceRunJob.sampledSumCharterInvoiceRunTaxi(new ArrayList<>(List.of(units * 9L + 30L, units * 2L + 19L, units * 2L + 14L, units * 9L + 27L)));
        score += sampledSumCharterInvoiceRunTaxiRes;
        long decodeCharterInvoiceRunSectorRes = VTSCharterInvoiceRunAdapter.decodeCharterInvoiceRunSector("CHECKED");
        score += decodeCharterInvoiceRunSectorRes;
        long missedRunsCharterInvoiceRunGateRes = VTSCharterInvoiceRunSchedule.missedRunsCharterInvoiceRunGate(2265L, 2895L);
        score += missedRunsCharterInvoiceRunGateRes;
        String vetCharterInvoiceRunDeiceVerdictRes = VTSCharterInvoiceRunValidator.vetCharterInvoiceRunDeiceVerdict(units * 1L + 19L, units * 1L + 25L);
        notes = notes + (";" + vetCharterInvoiceRunDeiceVerdictRes);
        String severityCharterInvoiceRunPushbackRes = VTSCharterInvoiceRunAuditHook.severityCharterInvoiceRunPushback("desk", 1031L, 915L);
        notes = notes + ("," + severityCharterInvoiceRunPushbackRes);
        long countOverCharterInvoiceRunRes = VTSCharterInvoiceRun.countOverCharterInvoiceRun(new ArrayList<>(List.of(73L, 46L, 7L, 3L)), 180L);
        score += countOverCharterInvoiceRunRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCharterInvoiceRunRes = VTSCharterInvoiceRun.steppedPenaltyCharterInvoiceRun(174L, 1689L);
        score += steppedPenaltyCharterInvoiceRunRes;
        String checkCharterInvoiceRunCabinNotesRes = VTSCharterInvoiceRunValidator.checkCharterInvoiceRunCabinNotes(units * 1L + 13L, units * 4L + 6L, units * 3L + 25L);
        notes = notes + ("/" + checkCharterInvoiceRunCabinNotesRes);
        String checkpointCharterInvoiceRunTailRes = VTSCharterInvoiceRunAuditHook.checkpointCharterInvoiceRunTail("ops", 2188L);
        notes = notes + (";" + checkpointCharterInvoiceRunTailRes);
        double yieldPerMileCharterInvoiceRunBlockRes = VTSCharterInvoiceRunCalc.yieldPerMileCharterInvoiceRunBlock((double) units * 1.55 + 8.3, (double) units * 1.3 + 19.4);
        score += (long) yieldPerMileCharterInvoiceRunBlockRes;
        boolean isDueCharterInvoiceRunFareRes = VTSCharterInvoiceRunSchedule.isDueCharterInvoiceRunFare(1493L, 837L, 1445L);
        if (isDueCharterInvoiceRunFareRes) score += 2L;
        long unmatchedCharterInvoiceRunRes = VTSCharterInvoiceRun.unmatchedCharterInvoiceRun(new ArrayList<>(List.of(units * 8L + 29L, units * 8L + 25L, units * 8L + 37L, units * 4L + 29L, units * 3L + 27L)), new ArrayList<>(List.of(units * 9L + 6L, units * 4L + 26L, units * 6L + 33L, units * 4L + 23L)), units * 7L + 30L);
        score += unmatchedCharterInvoiceRunRes;
        long cappedAverageCharterInvoiceRunRes = VTSCharterInvoiceRun.cappedAverageCharterInvoiceRun(new ArrayList<>(List.of(12L, 55L, 53L)), new ArrayList<>(List.of(21L, 44L, 79L, 75L)));
        score += cappedAverageCharterInvoiceRunRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterInvoiceRunBlockRes = VTSCharterInvoiceRunCalc.deiceFluidLitresCharterInvoiceRunBlock((double) units * 0.52 + 4.3, (double) units * 3.88 + 7.3, (double) units * 3.91 + 3.2);
        score += (long) deiceFluidLitresCharterInvoiceRunBlockRes;
        List<Long> tallyBandsCharterInvoiceRunSlottingRes = VTSCharterInvoiceRunJob.tallyBandsCharterInvoiceRunSlotting(new ArrayList<>(List.of(units * 1L + 34L, units * 6L + 32L, units * 9L + 25L, units * 9L + 16L)));
        score += tallyBandsCharterInvoiceRunSlottingRes.size();
        String digestCharterInvoiceRunConnectRes = VTSCharterInvoiceRunMapper.digestCharterInvoiceRunConnect(units * 6L + 34L, units * 9L + 3L);
        notes = notes + ("/" + digestCharterInvoiceRunConnectRes);
        String snapshotCharterInvoiceRunMileageRes = VTSCharterInvoiceRunMapper.snapshotCharterInvoiceRunMileage(units * 7L + 39L, units * 5L + 30L, units * 7L + 35L);
        notes = notes + (";" + snapshotCharterInvoiceRunMileageRes);
        boolean respondCharterInvoiceRunSectorAcceptsRes = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunSectorAccepts("send", units * 9L + 18L, units * 2L + 6L);
        if (respondCharterInvoiceRunSectorAcceptsRes) score += 6L;
        long modularCharterInvoiceRunKeyRes = VTSCharterInvoiceRun.modularCharterInvoiceRunKey(170L);
        score += modularCharterInvoiceRunKeyRes;
        String routeCharterInvoiceRunTowMemberRes = VTSCharterInvoiceRunPolicy.routeCharterInvoiceRunTowMember(units * 8L + 3L, units * 6L + 5L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCharterInvoiceRunTowMemberRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterInvoiceRunCrewRes = VTSCharterInvoiceRunJob.runningBalanceCharterInvoiceRunCrew(new ArrayList<>(List.of(units * 9L + 1L, units * 3L + 23L, units * 6L + 13L, units * 9L + 5L)), units * 6L + 2L);
        score += runningBalanceCharterInvoiceRunCrewRes;
        long decodeCharterInvoiceRunRerouteRes = VTSCharterInvoiceRunAdapter.decodeCharterInvoiceRunReroute("PALLET");
        score += decodeCharterInvoiceRunRerouteRes;
        long batchCountCharterInvoiceRunPushbackRes = VTSCharterInvoiceRunJob.batchCountCharterInvoiceRunPushback(new ArrayList<>(List.of(37L, 56L, 63L, 24L, 71L)), 2099L);
        score += batchCountCharterInvoiceRunPushbackRes;
        String exportCharterInvoiceRunSectorRes = VTSCharterInvoiceRunMapper.exportCharterInvoiceRunSector(units * 3L + 2L, units * 6L + 27L, units * 1L + 30L);
        notes = notes + ("|" + exportCharterInvoiceRunSectorRes);
        long dominantCharterInvoiceRunLineRes = VTSCharterInvoiceRun.dominantCharterInvoiceRunLine(new ArrayList<>(List.of(units * 4L + 1L, units * 8L + 12L, units * 1L + 6L)), new ArrayList<>(List.of(units * 4L + 28L, units * 9L + 13L, units * 3L + 16L, units * 3L + 20L)));
        score += dominantCharterInvoiceRunLineRes;
        long handleCharterInvoiceRunGateWeightRes = VTSCharterInvoiceRunHandler.handleCharterInvoiceRunGateWeight("unknown", 1192L, 1212L);
        score += handleCharterInvoiceRunGateWeightRes;
        long respondCharterInvoiceRunApronAmountRes = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunApronAmount("check", 1986L, 645L);
        score += respondCharterInvoiceRunApronAmountRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterInvoiceRunUpliftRes = VTSCharterInvoiceRunAdapter.envelopeSumCharterInvoiceRunUplift(new ArrayList<>(List.of(84L, 33L, 62L, 37L, 30L)));
        score += envelopeSumCharterInvoiceRunUpliftRes;
        long compoundCharterInvoiceRunPenaltyRes = VTSCharterInvoiceRun.compoundCharterInvoiceRunPenalty(units * 4L + 39L, units * 9L + 6L);
        score += compoundCharterInvoiceRunPenaltyRes;
        double deiceFluidLitresCharterInvoiceRunDeiceRes = VTSCharterInvoiceRunCalc.deiceFluidLitresCharterInvoiceRunDeice((double) units * 3.72 + 1.6, (double) units * 1.58 + 10.2, (double) units * 1.39 + 15.6);
        score += (long) deiceFluidLitresCharterInvoiceRunDeiceRes;
        String auditCharterInvoiceRunBeltRes = VTSCharterInvoiceRunAuditHook.auditCharterInvoiceRunBelt("batch", "desk", 2583L, 181L);
        notes = notes + (";" + auditCharterInvoiceRunBeltRes);
        long scoreCharterInvoiceRunRes = VTSCharterInvoiceRun.scoreCharterInvoiceRun(units * 8L + 28L, units * 7L + 20L, units * 8L + 14L, (units % 2L) == 0L);
        score += scoreCharterInvoiceRunRes;
        List<Long> spreadCharterInvoiceRunRes = VTSCharterInvoiceRun.spreadCharterInvoiceRun(642L, new ArrayList<>(List.of(80L, 52L, 42L, 64L, 23L)));
        score += spreadCharterInvoiceRunRes.size();
        String encodeCharterInvoiceRunBoardingRes = VTSCharterInvoiceRunAdapter.encodeCharterInvoiceRunBoarding(units * 5L + 11L);
        notes = notes + ("," + encodeCharterInvoiceRunBoardingRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterInvoiceRunKioskScoreRes = VTSCharterInvoiceRunPolicy.rateCharterInvoiceRunKioskScore(units * 6L + 8L, units * 2L + 23L, units * 7L + 14L);
        notes = notes + ("," + rateCharterInvoiceRunKioskScoreRes);
        boolean inspectCharterInvoiceRunBagRes = VTSCharterInvoiceRunValidator.inspectCharterInvoiceRunBag(210L, 1539L);
        if (inspectCharterInvoiceRunBagRes) score += 9L;
        long longestStreakCharterInvoiceRunRerouteRes = VTSCharterInvoiceRunJob.longestStreakCharterInvoiceRunReroute(new ArrayList<>(List.of(units * 2L + 25L, units * 2L + 31L, units * 8L + 5L)), units * 1L + 11L);
        score += longestStreakCharterInvoiceRunRerouteRes;
        long missedRunsCharterInvoiceRunDeiceRes = VTSCharterInvoiceRunSchedule.missedRunsCharterInvoiceRunDeice(345L, 993L);
        score += missedRunsCharterInvoiceRunDeiceRes;
        boolean checkWindowCharterInvoiceRunRes = VTSCharterInvoiceRun.checkWindowCharterInvoiceRun(1563L, 223L, 2052L);
        if (checkWindowCharterInvoiceRunRes) score += 6L;
        boolean absorbCharterInvoiceRunTailAcceptsRes = VTSCharterInvoiceRunHandler.absorbCharterInvoiceRunTailAccepts("unknown", units * 1L + 8L, units * 1L + 31L);
        if (absorbCharterInvoiceRunTailAcceptsRes) score += 9L;
        String windowNowCharterInvoiceRunMealRes = VTSCharterInvoiceRunSchedule.windowNowCharterInvoiceRunMeal(units * 1L + 40L, units * 9L + 27L);
        notes = notes + ("|" + windowNowCharterInvoiceRunMealRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkDigitCharterInvoiceRunRes = VTSCharterInvoiceRun.checkDigitCharterInvoiceRun(units * 8L + 29L);
        score += checkDigitCharterInvoiceRunRes;
        String rateCharterInvoiceRunSlotLadderRes = VTSCharterInvoiceRunPolicy.rateCharterInvoiceRunSlotLadder(units * 4L + 6L, units * 5L + 18L);
        notes = notes + ("," + rateCharterInvoiceRunSlotLadderRes);
        String stateOfServiceCharterInvoiceRunRes = VTSCharterInvoiceRun.stateOfServiceCharterInvoiceRun(units * 6L + 15L, units * 9L + 26L);
        notes = notes + ("/" + stateOfServiceCharterInvoiceRunRes);
        String routeCharterInvoiceRunRampTreeRes = VTSCharterInvoiceRunPolicy.routeCharterInvoiceRunRampTree(2070L, 1907L, 2608L);
        notes = notes + ("|" + routeCharterInvoiceRunRampTreeRes);
        long overflowCostCharterInvoiceRunRes = VTSCharterInvoiceRun.overflowCostCharterInvoiceRun(units * 3L + 28L, units * 9L + 31L);
        score += overflowCostCharterInvoiceRunRes;
        long discountCharterInvoiceRunRes = VTSCharterInvoiceRun.discountCharterInvoiceRun(1420L, 1946L, true);
        score += discountCharterInvoiceRunRes;
        double tripFuelKgCharterInvoiceRunGalleyRes = VTSCharterInvoiceRunCalc.tripFuelKgCharterInvoiceRunGalley((double) units * 0.81 + 8.5, (double) units * 0.62 + 9.9, (double) units * 3.25 + 3.5, (double) units * 0.76 + 9.8);
        score += (long) tripFuelKgCharterInvoiceRunGalleyRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterInvoiceRunKioskRes = VTSCharterInvoiceRunCalc.takeoffMassKgCharterInvoiceRunKiosk((double) units * 3.6 + 19.5, (double) units * 1.36 + 1.1, (double) units * 2.06 + 4.5, (double) units * 0.91 + 26.8);
        score += (long) takeoffMassKgCharterInvoiceRunKioskRes;
        boolean checkCharterInvoiceRunBeltOkRes = VTSCharterInvoiceRunValidator.checkCharterInvoiceRunBeltOk(units * 9L + 21L, units * 9L + 13L, units * 5L + 13L);
        if (checkCharterInvoiceRunBeltOkRes) score += 7L;
        String auditCharterInvoiceRunRes = VTSCharterInvoiceRun.auditCharterInvoiceRun(caseId + "-c", caseId + "-c", units * 4L + 37L, units * 7L + 25L);
        notes = notes + ("|" + auditCharterInvoiceRunRes);
        boolean screenCharterInvoiceRunSlotOkRes = VTSCharterInvoiceRunValidator.screenCharterInvoiceRunSlotOk(units * 6L + 2L, units * 9L + 3L, units * 3L + 34L);
        if (screenCharterInvoiceRunSlotOkRes) score += 9L;
        long receiveCharterInvoiceRunCargoWeightRes = VTSCharterInvoiceRunHandler.receiveCharterInvoiceRunCargoWeight("tail", 65L, 759L);
        score += receiveCharterInvoiceRunCargoWeightRes;
        String gradeCharterInvoiceRunSectorRes = VTSCharterInvoiceRunPolicy.gradeCharterInvoiceRunSector(units * 6L + 26L, units * 7L + 29L, units * 1L + 26L);
        notes = notes + ("/" + gradeCharterInvoiceRunSectorRes);
        String summaryCharterInvoiceRunSlottingRes = VTSCharterInvoiceRunMapper.summaryCharterInvoiceRunSlotting(units * 4L + 14L, units * 9L + 35L);
        notes = notes + ("," + summaryCharterInvoiceRunSlottingRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterInvoiceRunDispatchRes = VTSCharterInvoiceRunMapper.digestCharterInvoiceRunDispatch(units * 7L + 19L, units * 3L + 36L);
        notes = notes + (";" + digestCharterInvoiceRunDispatchRes);
        List<Long> chunkByLoadCharterInvoiceRunTurnRes = VTSCharterInvoiceRunJob.chunkByLoadCharterInvoiceRunTurn(new ArrayList<>(List.of(units * 8L + 21L, units * 3L + 5L, units * 2L + 29L)), units * 1L + 20L);
        score += chunkByLoadCharterInvoiceRunTurnRes.size();
        double reserveFuelKgCharterInvoiceRunPalletRes = VTSCharterInvoiceRunCalc.reserveFuelKgCharterInvoiceRunPallet((double) units * 2.76 + 1.8, (double) units * 0.65 + 14.5, (double) units * 3.57 + 29.7);
        score += (long) reserveFuelKgCharterInvoiceRunPalletRes;
        long decodeCharterInvoiceRunHangarRes = VTSCharterInvoiceRunAdapter.decodeCharterInvoiceRunHangar("CARGO");
        score += decodeCharterInvoiceRunHangarRes;
        long runningBalanceCharterInvoiceRunFuelRes = VTSCharterInvoiceRunJob.runningBalanceCharterInvoiceRunFuel(new ArrayList<>(List.of(units * 8L + 11L, units * 8L + 10L, units * 5L + 18L, units * 3L + 15L)), units * 6L + 8L);
        score += runningBalanceCharterInvoiceRunFuelRes;
        String stampCharterInvoiceRunLoungeRes = VTSCharterInvoiceRunAuditHook.stampCharterInvoiceRunLounge("batch", "ops", 605L, 2849L);
        notes = notes + ("," + stampCharterInvoiceRunLoungeRes);
        List<Long> tallyBandsCharterInvoiceRunHoldRes = VTSCharterInvoiceRunJob.tallyBandsCharterInvoiceRunHold(new ArrayList<>(List.of(units * 6L + 11L, units * 2L + 9L, units * 7L + 29L, units * 1L + 38L, units * 5L + 3L)));
        score += tallyBandsCharterInvoiceRunHoldRes.size();
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterInvoiceRunWeatherRes = VTSCharterInvoiceRunJob.tallyBandsCharterInvoiceRunWeather(new ArrayList<>(List.of(units * 5L + 11L, units * 9L + 6L, units * 1L + 23L, units * 9L + 6L)));
        score += tallyBandsCharterInvoiceRunWeatherRes.size();
        String screenCharterInvoiceRunPalletNotesRes = VTSCharterInvoiceRunValidator.screenCharterInvoiceRunPalletNotes(units * 4L + 40L, units * 8L + 31L);
        notes = notes + ("/" + screenCharterInvoiceRunPalletNotesRes);
        long handleCharterInvoiceRunLoadAmountRes = VTSCharterInvoiceRunHandler.handleCharterInvoiceRunLoadAmount("crew", 2045L, 2510L);
        score += handleCharterInvoiceRunLoadAmountRes;
        String gradeCharterInvoiceRunLoadRes = VTSCharterInvoiceRunPolicy.gradeCharterInvoiceRunLoad(units * 8L + 35L, units * 7L + 17L, units * 3L + 30L);
        notes = notes + ("," + gradeCharterInvoiceRunLoadRes);
        String classifyCharterInvoiceRunTurnTreeRes = VTSCharterInvoiceRunPolicy.classifyCharterInvoiceRunTurnTree(2717L, 1418L, 2600L);
        notes = notes + (";" + classifyCharterInvoiceRunTurnTreeRes);
        long accrueLateCharterInvoiceRunRes = VTSCharterInvoiceRun.accrueLateCharterInvoiceRun(2084L, 2792L);
        score += accrueLateCharterInvoiceRunRes;
        double delayCompensationCharterInvoiceRunWeatherRes = VTSCharterInvoiceRunCalc.delayCompensationCharterInvoiceRunWeather((double) units * 2.26 + 27.7, (double) units * 3.54 + 1.5, (double) units * 3.15 + 17.7, (double) units * 3.71 + 15.9, (double) units * 1.3 + 28.3);
        score += (long) delayCompensationCharterInvoiceRunWeatherRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterInvoiceRun review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterInvoiceRunSectorRes = VTSCharterInvoiceRunCalc.reserveFuelKgCharterInvoiceRunSector((double) units * 0.9 + 1.2, (double) units * 3.65 + 25.4, (double) units * 2.56 + 4.5);
        score += (long) reserveFuelKgCharterInvoiceRunSectorRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterInvoiceRun(String caseId, long units) {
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
