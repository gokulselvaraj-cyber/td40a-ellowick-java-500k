package com.vantersea.flightopscharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterAircraft: runs every rule and layer of the entity in steps. */
public final class VTSCharterAircraftReview {
    private VTSCharterAircraftReview() {}

    // CharterAircraft review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterAircraftPushbackRes = VTSCharterAircraftAdapter.decodeCharterAircraftPushback("BLOCK");
        score += decodeCharterAircraftPushbackRes;
        double delayCompensationCharterAircraftApronRes = VTSCharterAircraftCalc.delayCompensationCharterAircraftApron((double) units * 1.83 + 8.0, (double) units * 3.77 + 1.9, (double) units * 2.19 + 25.0, (double) units * 1.28 + 24.4, (double) units * 2.1 + 10.0);
        score += (long) delayCompensationCharterAircraftApronRes;
        long bestOfferCharterAircraftRes = VTSCharterAircraft.bestOfferCharterAircraft(units * 8L + 31L, units * 8L + 24L, (units % 2L) == 0L);
        score += bestOfferCharterAircraftRes;
        double bagExcessFeeCharterAircraftPalletRes = VTSCharterAircraftCalc.bagExcessFeeCharterAircraftPallet((double) units * 0.66 + 12.3, (double) units * 3.63 + 10.3, (double) units * 2.63 + 17.8, (double) units * 2.81 + 14.5);
        score += (long) bagExcessFeeCharterAircraftPalletRes;
        boolean isDueCharterAircraftWeatherRes = VTSCharterAircraftSchedule.isDueCharterAircraftWeather(units * 1L + 24L, units * 3L + 12L, units * 9L + 32L);
        if (isDueCharterAircraftWeatherRes) score += 8L;
        String validateCharterAircraftStandVerdictRes = VTSCharterAircraftValidator.validateCharterAircraftStandVerdict(units * 1L + 40L, units * 5L + 18L);
        notes = notes + (";" + validateCharterAircraftStandVerdictRes);
        long collapseRepeatsCharterAircraftBoardingRes = VTSCharterAircraftJob.collapseRepeatsCharterAircraftBoarding(new ArrayList<>(List.of(61L, 48L, 57L)));
        score += collapseRepeatsCharterAircraftBoardingRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterAircraftUpgradeRes = VTSCharterAircraftSchedule.windowNowCharterAircraftUpgrade(2704L, 1155L);
        notes = notes + (";" + windowNowCharterAircraftUpgradeRes);
        String wrapCharterAircraftManifestRes = VTSCharterAircraftAdapter.wrapCharterAircraftManifest("??", 844L);
        notes = notes + ("|" + wrapCharterAircraftManifestRes);
        long pointsLoadingCharterAircraftRes = VTSCharterAircraft.pointsLoadingCharterAircraft(1718L, 2535L);
        score += pointsLoadingCharterAircraftRes;
        long envelopeSumCharterAircraftBeltRes = VTSCharterAircraftAdapter.envelopeSumCharterAircraftBelt(new ArrayList<>(List.of(units * 6L + 11L, units * 6L + 20L, units * 1L + 34L, units * 1L + 25L, units * 8L + 7L)));
        score += envelopeSumCharterAircraftBeltRes;
        long sampledSumCharterAircraftTailRes = VTSCharterAircraftJob.sampledSumCharterAircraftTail(new ArrayList<>(List.of(units * 8L + 21L, units * 8L + 33L, units * 4L + 7L, units * 3L + 1L, units * 7L + 5L)));
        score += sampledSumCharterAircraftTailRes;
        String handleCharterAircraftConnectRes = VTSCharterAircraftHandler.handleCharterAircraftConnect("unknown", 1600L);
        notes = notes + ("," + handleCharterAircraftConnectRes);
        double takeoffMassKgCharterAircraftDispatchRes = VTSCharterAircraftCalc.takeoffMassKgCharterAircraftDispatch((double) units * 2.18 + 19.2, (double) units * 2.84 + 12.1, (double) units * 2.92 + 19.7, (double) units * 3.65 + 24.4);
        score += (long) takeoffMassKgCharterAircraftDispatchRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterAircraftPaxRes = VTSCharterAircraftMapper.labelCharterAircraftPax(units * 1L + 20L, "", units * 9L + 3L);
        notes = notes + ("," + labelCharterAircraftPaxRes);
        long longestStreakCharterAircraftCrewRes = VTSCharterAircraftJob.longestStreakCharterAircraftCrew(new ArrayList<>(List.of(40L, 34L, 63L, 51L, 45L)), 1961L);
        score += longestStreakCharterAircraftCrewRes;
        long decodeCharterAircraftHangarRes = VTSCharterAircraftAdapter.decodeCharterAircraftHangar("COUPON");
        score += decodeCharterAircraftHangarRes;
        long excessCharterAircraftPaxRes = VTSCharterAircraftJob.excessCharterAircraftPax(new ArrayList<>(List.of(21L, 35L, 4L)), 1653L);
        score += excessCharterAircraftPaxRes;
        long cappedAverageCharterAircraftRes = VTSCharterAircraft.cappedAverageCharterAircraft(new ArrayList<>(List.of(86L, 31L, 32L, 90L)), new ArrayList<>(List.of(90L, 48L, 64L, 78L, 40L)));
        score += cappedAverageCharterAircraftRes;
        long priceCharterAircraftDispatchRateRes = VTSCharterAircraft.priceCharterAircraftDispatchRate(2517L);
        score += priceCharterAircraftDispatchRateRes;
        String classifyCharterAircraftCrewRes = VTSCharterAircraftPolicy.classifyCharterAircraftCrew(1266L, 998L, 1343L);
        notes = notes + ("," + classifyCharterAircraftCrewRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitCharterAircraftLevyRes = VTSCharterAircraft.splitCharterAircraftLevy(2594L, 2713L, 764L);
        score += splitCharterAircraftLevyRes;
        String judgeCharterAircraftCargoTreeRes = VTSCharterAircraftPolicy.judgeCharterAircraftCargoTree(1783L, 2815L, 2073L);
        notes = notes + ("," + judgeCharterAircraftCargoTreeRes);
        String encodeCharterAircraftHoldRadarRes = VTSCharterAircraftAdapter.encodeCharterAircraftHoldRadar(units * 3L + 13L);
        notes = notes + ("/" + encodeCharterAircraftHoldRadarRes);
        long collapseRepeatsCharterAircraftTailRes = VTSCharterAircraftJob.collapseRepeatsCharterAircraftTail(new ArrayList<>(List.of(units * 9L + 1L, units * 6L + 28L, units * 5L + 33L)));
        score += collapseRepeatsCharterAircraftTailRes;
        String rateCharterAircraftLoungeLadderRes = VTSCharterAircraftPolicy.rateCharterAircraftLoungeLadder(units * 2L + 15L, units * 6L + 9L);
        notes = notes + ("/" + rateCharterAircraftLoungeLadderRes);
        String summaryCharterAircraftCabinRes = VTSCharterAircraftMapper.summaryCharterAircraftCabin(units * 4L + 30L, "A1", units * 9L + 22L);
        notes = notes + (";" + summaryCharterAircraftCabinRes);
        long envelopeSumCharterAircraftHoldRes = VTSCharterAircraftAdapter.envelopeSumCharterAircraftHold(new ArrayList<>(List.of(units * 7L + 35L, units * 4L + 31L, units * 4L + 39L, units * 3L + 15L)));
        score += envelopeSumCharterAircraftHoldRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterAircraftMileageAmountRes = VTSCharterAircraftHandler.receiveCharterAircraftMileageAmount("mileage", units * 3L + 26L, units * 8L + 7L);
        score += receiveCharterAircraftMileageAmountRes;
        String judgeCharterAircraftSectorTreeRes = VTSCharterAircraftPolicy.judgeCharterAircraftSectorTree(units * 6L + 7L, units * 5L + 20L, units * 6L + 21L);
        notes = notes + ("," + judgeCharterAircraftSectorTreeRes);
        String validateCharterAircraftFuelVerdictRes = VTSCharterAircraftValidator.validateCharterAircraftFuelVerdict(units * 9L + 34L, units * 4L + 9L);
        notes = notes + ("," + validateCharterAircraftFuelVerdictRes);
        long sampledSumCharterAircraftHoldRes = VTSCharterAircraftJob.sampledSumCharterAircraftHold(new ArrayList<>(List.of(84L, 36L, 48L, 71L)));
        score += sampledSumCharterAircraftHoldRes;
        long stepsPassedCharterAircraftRes = VTSCharterAircraft.stepsPassedCharterAircraft(827L, new ArrayList<>(List.of(6L, 37L, 78L, 79L)));
        score += stepsPassedCharterAircraftRes;
        boolean withinLimitCharterAircraftRes = VTSCharterAircraft.withinLimitCharterAircraft((double) units * 1.72 + 17.9, (double) units * 3.15 + 17.4, (double) units * 0.57 + 8.3);
        if (withinLimitCharterAircraftRes) score += 9L;
        String negotiateCharterAircraftDispatchRes = VTSCharterAircraftAdapter.negotiateCharterAircraftDispatch(1610L, "STAND");
        notes = notes + ("," + negotiateCharterAircraftDispatchRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterAircraftGalleyRes = VTSCharterAircraftJob.batchCountCharterAircraftGalley(new ArrayList<>(List.of(86L, 7L, 71L)), 2024L);
        score += batchCountCharterAircraftGalleyRes;
        String auditCharterAircraftSlottingRes = VTSCharterAircraftAuditHook.auditCharterAircraftSlotting(caseId + "-a", caseId + "-c", units * 9L + 13L, units * 5L + 6L);
        notes = notes + ("," + auditCharterAircraftSlottingRes);
        long sampledSumCharterAircraftRadarRes = VTSCharterAircraftJob.sampledSumCharterAircraftRadar(new ArrayList<>(List.of(50L, 18L, 75L)));
        score += sampledSumCharterAircraftRadarRes;
        String validateCharterAircraftTurnNotesRes = VTSCharterAircraftValidator.validateCharterAircraftTurnNotes(units * 7L + 3L, units * 4L + 18L);
        notes = notes + ("|" + validateCharterAircraftTurnNotesRes);
        List<Long> tallyBandsCharterAircraftTowRes = VTSCharterAircraftJob.tallyBandsCharterAircraftTow(new ArrayList<>(List.of(units * 4L + 31L, units * 6L + 22L, units * 3L + 38L, units * 2L + 31L, units * 3L + 24L)));
        score += tallyBandsCharterAircraftTowRes.size();
        long luhnCharterAircraftReferenceRes = VTSCharterAircraft.luhnCharterAircraftReference(units * 3L + 28L);
        score += luhnCharterAircraftReferenceRes;
        double turnBufferMinCharterAircraftPalletRes = VTSCharterAircraftCalc.turnBufferMinCharterAircraftPallet((double) units * 0.63 + 21.5, (double) units * 2.99 + 20.2, (double) units * 3.77 + 1.1, (double) units * 2.37 + 9.6);
        score += (long) turnBufferMinCharterAircraftPalletRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterAircraftFuelRes = VTSCharterAircraftAdapter.envelopeSumCharterAircraftFuel(new ArrayList<>(List.of(units * 9L + 12L, units * 8L + 22L, units * 7L + 27L, units * 8L + 37L)));
        score += envelopeSumCharterAircraftFuelRes;
        String trailCharterAircraftFareRes = VTSCharterAircraftAuditHook.trailCharterAircraftFare(caseId + "-b", caseId + "-c", units * 3L + 38L, units * 8L + 35L);
        notes = notes + ("|" + trailCharterAircraftFareRes);
        String viewCharterAircraftCabinRes = VTSCharterAircraftMapper.viewCharterAircraftCabin("", units * 2L + 10L, units * 9L + 4L);
        notes = notes + ("|" + viewCharterAircraftCabinRes);
        long excessCharterAircraftMileageRes = VTSCharterAircraftJob.excessCharterAircraftMileage(new ArrayList<>(List.of(units * 3L + 35L, units * 3L + 25L, units * 7L + 34L, units * 3L + 39L, units * 1L + 17L)), units * 4L + 22L);
        score += excessCharterAircraftMileageRes;
        String trailCharterAircraftDeiceRes = VTSCharterAircraftAuditHook.trailCharterAircraftDeice("desk", "agent", 1610L, 2429L);
        notes = notes + ("/" + trailCharterAircraftDeiceRes);
        long trendCharterAircraftOutlookRes = VTSCharterAircraft.trendCharterAircraftOutlook(new ArrayList<>(List.of(39L, 28L, 46L)), 775L);
        score += trendCharterAircraftOutlookRes;
        long missedRunsCharterAircraftLoadRes = VTSCharterAircraftSchedule.missedRunsCharterAircraftLoad(units * 5L + 10L, units * 8L + 3L);
        score += missedRunsCharterAircraftLoadRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterAircraftBeltNotesRes = VTSCharterAircraftValidator.screenCharterAircraftBeltNotes(units * 2L + 18L, units * 9L + 40L);
        notes = notes + ("|" + screenCharterAircraftBeltNotesRes);
        long envelopeSumCharterAircraftMileageRes = VTSCharterAircraftAdapter.envelopeSumCharterAircraftMileage(new ArrayList<>(List.of(66L, 44L, 13L)));
        score += envelopeSumCharterAircraftMileageRes;
        long runningBalanceCharterAircraftLoungeRes = VTSCharterAircraftJob.runningBalanceCharterAircraftLounge(new ArrayList<>(List.of(48L, 26L, 78L, 72L, 22L)), 2029L);
        score += runningBalanceCharterAircraftLoungeRes;
        boolean reactCharterAircraftWeatherAcceptsRes = VTSCharterAircraftHandler.reactCharterAircraftWeatherAccepts("unknown", 871L, 1942L);
        if (reactCharterAircraftWeatherAcceptsRes) score += 1L;
        String gradeCharterAircraftTailScoreRes = VTSCharterAircraftPolicy.gradeCharterAircraftTailScore(65L, 854L, 829L);
        notes = notes + ("/" + gradeCharterAircraftTailScoreRes);
        boolean validateCharterAircraftPushbackOkRes = VTSCharterAircraftValidator.validateCharterAircraftPushbackOk(2325L, 2450L);
        if (validateCharterAircraftPushbackOkRes) score += 1L;
        String receiveCharterAircraftConnectRes = VTSCharterAircraftHandler.receiveCharterAircraftConnect("fuel", units * 7L + 16L);
        notes = notes + ("|" + receiveCharterAircraftConnectRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterAircraftBeltRes = VTSCharterAircraftJob.tallyBandsCharterAircraftBelt(new ArrayList<>(List.of(units * 7L + 13L, units * 9L + 35L, units * 3L + 7L, units * 1L + 5L, units * 8L + 25L)));
        score += tallyBandsCharterAircraftBeltRes.size();
        long backoffCharterAircraftRes = VTSCharterAircraft.backoffCharterAircraft(units * 8L + 31L, units * 9L + 5L, units * 7L + 30L);
        score += backoffCharterAircraftRes;
        long penaltyCharterAircraftDelayRes = VTSCharterAircraft.penaltyCharterAircraftDelay(1095L, 2047L);
        score += penaltyCharterAircraftDelayRes;
        long apportionCharterAircraftRes = VTSCharterAircraft.apportionCharterAircraft(2311L, 237L, 826L);
        score += apportionCharterAircraftRes;
        String settledStateCharterAircraftRes = VTSCharterAircraft.settledStateCharterAircraft(new ArrayList<>(List.of(units * 6L + 19L, units * 3L + 37L, units * 3L + 33L)));
        notes = notes + ("," + settledStateCharterAircraftRes);
        long scoreCharterAircraftRes = VTSCharterAircraft.scoreCharterAircraft(1595L, 2987L, 2902L, true);
        score += scoreCharterAircraftRes;
        long steppedPenaltyCharterAircraftRes = VTSCharterAircraft.steppedPenaltyCharterAircraft(220L, 2569L);
        score += steppedPenaltyCharterAircraftRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterAircraftManifestRes = VTSCharterAircraftMapper.snapshotCharterAircraftManifest("", units * 8L + 6L, units * 9L + 28L);
        notes = notes + ("/" + snapshotCharterAircraftManifestRes);
        String validateCharterAircraftPushbackNotesRes = VTSCharterAircraftValidator.validateCharterAircraftPushbackNotes(units * 8L + 7L, units * 2L + 21L);
        notes = notes + (";" + validateCharterAircraftPushbackNotesRes);
        boolean isDueCharterAircraftPaxRes = VTSCharterAircraftSchedule.isDueCharterAircraftPax(units * 8L + 36L, units * 5L + 15L, units * 5L + 39L);
        if (isDueCharterAircraftPaxRes) score += 4L;
        String handleCharterAircraftLoadRes = VTSCharterAircraftHandler.handleCharterAircraftLoad("galley", 2593L);
        notes = notes + ("/" + handleCharterAircraftLoadRes);
        boolean checkCharterAircraftHoldOkRes = VTSCharterAircraftValidator.checkCharterAircraftHoldOk(2892L, 1100L);
        if (checkCharterAircraftHoldOkRes) score += 5L;
        double turnBufferMinCharterAircraftSlotRes = VTSCharterAircraftCalc.turnBufferMinCharterAircraftSlot((double) units * 3.97 + 3.4, (double) units * 1.44 + 28.2, (double) units * 2.44 + 13.3, (double) units * 2.89 + 27.2);
        score += (long) turnBufferMinCharterAircraftSlotRes;
        long nextRunCharterAircraftSectorRes = VTSCharterAircraftSchedule.nextRunCharterAircraftSector(units * 9L + 28L);
        score += nextRunCharterAircraftSectorRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterAircraftKioskRes = VTSCharterAircraftCalc.yieldPerMileCharterAircraftKiosk((double) units * 3.96 + 27.4, (double) units * 1.35 + 7.9);
        score += (long) yieldPerMileCharterAircraftKioskRes;
        String routeCharterAircraftConnectScoreRes = VTSCharterAircraftPolicy.routeCharterAircraftConnectScore(1501L, 2406L, 776L);
        notes = notes + (";" + routeCharterAircraftConnectScoreRes);
        double tripFuelKgCharterAircraftHoldRes = VTSCharterAircraftCalc.tripFuelKgCharterAircraftHold((double) units * 1.08 + 28.9, (double) units * 1.73 + 7.8, (double) units * 0.74 + 20.5, (double) units * 1.69 + 10.8);
        score += (long) tripFuelKgCharterAircraftHoldRes;
        String classifyCharterAircraftTaxiRes = VTSCharterAircraftPolicy.classifyCharterAircraftTaxi(units * 6L + 20L, units * 2L + 35L, units * 5L + 22L);
        notes = notes + ("/" + classifyCharterAircraftTaxiRes);
        String exportCharterAircraftMealRes = VTSCharterAircraftMapper.exportCharterAircraftMeal(units * 5L + 4L, units * 2L + 17L);
        notes = notes + ("/" + exportCharterAircraftMealRes);
        String trailCharterAircraftSlotRes = VTSCharterAircraftAuditHook.trailCharterAircraftSlot(caseId + "-a", caseId + "-a", units * 8L + 24L, units * 5L + 7L);
        notes = notes + ("/" + trailCharterAircraftSlotRes);
        long envelopeSumCharterAircraftBeltMileageRes = VTSCharterAircraftAdapter.envelopeSumCharterAircraftBeltMileage(new ArrayList<>(List.of(68L, 90L, 89L, 33L)));
        score += envelopeSumCharterAircraftBeltMileageRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteCharterAircraftGalleyWeightRes = VTSCharterAircraft.quoteCharterAircraftGalleyWeight(1152L);
        score += quoteCharterAircraftGalleyWeightRes;
        double tripFuelKgCharterAircraftTaxiRes = VTSCharterAircraftCalc.tripFuelKgCharterAircraftTaxi((double) units * 2.63 + 17.7, (double) units * 2.88 + 10.7, (double) units * 1.6 + 16.3, (double) units * 3.1 + 20.9);
        score += (long) tripFuelKgCharterAircraftTaxiRes;
        String judgeCharterAircraftTaxiScoreRes = VTSCharterAircraftPolicy.judgeCharterAircraftTaxiScore(units * 4L + 39L, units * 3L + 17L, units * 9L + 12L);
        notes = notes + ("|" + judgeCharterAircraftTaxiScoreRes);
        long inspectCharterAircraftSectorMaskRes = VTSCharterAircraftValidator.inspectCharterAircraftSectorMask(units * 9L + 17L, units * 4L + 25L);
        score += inspectCharterAircraftSectorMaskRes;
        long nextOpenDayCharterAircraftHoldRes = VTSCharterAircraftSchedule.nextOpenDayCharterAircraftHold(1751L, new ArrayList<>(List.of(36L, 39L, 83L, 59L, 66L)));
        score += nextOpenDayCharterAircraftHoldRes;
        String snapshotCharterAircraftLoadRes = VTSCharterAircraftMapper.snapshotCharterAircraftLoad(units * 8L + 37L, "A1");
        notes = notes + ("," + snapshotCharterAircraftLoadRes);
        long handleCharterAircraftRadarAmountRes = VTSCharterAircraftHandler.handleCharterAircraftRadarAmount("ground", 217L, 108L);
        score += handleCharterAircraftRadarAmountRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterAircraftBagRes = VTSCharterAircraftJob.tallyBandsCharterAircraftBag(new ArrayList<>(List.of(units * 8L + 20L, units * 9L + 27L, units * 7L + 35L)));
        score += tallyBandsCharterAircraftBagRes.size();
        boolean checkCharterAircraftFuelOkRes = VTSCharterAircraftValidator.checkCharterAircraftFuelOk(units * 2L + 22L, units * 1L + 19L);
        if (checkCharterAircraftFuelOkRes) score += 7L;
        String respondCharterAircraftPaxStrictRes = VTSCharterAircraftHandler.respondCharterAircraftPaxStrict("clear", 1333L, 24L);
        notes = notes + ("|" + respondCharterAircraftPaxStrictRes);
        String viewCharterAircraftRampRes = VTSCharterAircraftMapper.viewCharterAircraftRamp(units * 7L + 13L, "A1", units * 1L + 35L);
        notes = notes + (";" + viewCharterAircraftRampRes);
        long headroomCharterAircraftRes = VTSCharterAircraft.headroomCharterAircraft(1239L, 1516L);
        score += headroomCharterAircraftRes;
        long collapseRepeatsCharterAircraftPaxRes = VTSCharterAircraftJob.collapseRepeatsCharterAircraftPax(new ArrayList<>(List.of(units * 4L + 5L, units * 1L + 9L, units * 5L + 11L, units * 2L + 34L, units * 5L + 27L)));
        score += collapseRepeatsCharterAircraftPaxRes;
        String labelCharterAircraftDispatchRes = VTSCharterAircraftMapper.labelCharterAircraftDispatch("B2", units * 2L + 7L);
        notes = notes + (";" + labelCharterAircraftDispatchRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterAircraftPalletRes = VTSCharterAircraftAdapter.negotiateCharterAircraftPallet(1075L, "SLOT");
        notes = notes + ("," + negotiateCharterAircraftPalletRes);
        double crewDutyHoursCharterAircraftTaxiRes = VTSCharterAircraftCalc.crewDutyHoursCharterAircraftTaxi((double) units * 1.14 + 23.6, (double) units * 3.7 + 2.3, (double) units * 3.85 + 20.2);
        score += (long) crewDutyHoursCharterAircraftTaxiRes;
        long vetCharterAircraftTowErrorsRes = VTSCharterAircraftValidator.vetCharterAircraftTowErrors(1338L, 1461L);
        score += vetCharterAircraftTowErrorsRes;
        long inspectCharterAircraftRampErrorsRes = VTSCharterAircraftValidator.inspectCharterAircraftRampErrors(units * 5L + 29L, units * 6L + 21L);
        score += inspectCharterAircraftRampErrorsRes;
        String wrapCharterAircraftTowRes = VTSCharterAircraftAdapter.wrapCharterAircraftTow("??", 1919L);
        notes = notes + ("/" + wrapCharterAircraftTowRes);
        String classifyCharterAircraftLoadRes = VTSCharterAircraft.classifyCharterAircraftLoad((double) units * 2.7 + 11.6, (double) units * 2.42 + 9.1, (double) units * 3.05 + 27.1);
        notes = notes + (";" + classifyCharterAircraftLoadRes);
        String gradeCharterAircraftSlotScoreRes = VTSCharterAircraftPolicy.gradeCharterAircraftSlotScore(2663L, 255L, 1616L);
        notes = notes + ("/" + gradeCharterAircraftSlotScoreRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterAircraftHangarRes = VTSCharterAircraftCalc.takeoffMassKgCharterAircraftHangar((double) units * 1.74 + 8.2, (double) units * 1.94 + 9.3, (double) units * 2.12 + 17.4, (double) units * 1.35 + 14.3);
        score += (long) takeoffMassKgCharterAircraftHangarRes;
        long staggerCharterAircraftRes = VTSCharterAircraft.staggerCharterAircraft(units * 1L + 29L, units * 9L + 14L, units * 3L + 18L);
        score += staggerCharterAircraftRes;
        String severityCharterAircraftDeiceRes = VTSCharterAircraftAuditHook.severityCharterAircraftDeice("agent", 2401L, 2634L);
        notes = notes + ("," + severityCharterAircraftDeiceRes);
        String digestCharterAircraftPalletRes = VTSCharterAircraftMapper.digestCharterAircraftPallet(units * 6L + 36L, "B2");
        notes = notes + (";" + digestCharterAircraftPalletRes);
        String windowNowCharterAircraftTailRes = VTSCharterAircraftSchedule.windowNowCharterAircraftTail(units * 7L + 31L, units * 6L + 3L);
        notes = notes + ("," + windowNowCharterAircraftTailRes);
        long steadyBandCharterAircraftRes = VTSCharterAircraft.steadyBandCharterAircraft(67L, 2175L);
        score += steadyBandCharterAircraftRes;
        String judgeCharterAircraftTailRes = VTSCharterAircraftPolicy.judgeCharterAircraftTail(units * 8L + 38L, units * 5L + 12L, units * 6L + 20L);
        notes = notes + ("/" + judgeCharterAircraftTailRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterAircraftDispatchLadderRes = VTSCharterAircraftPolicy.rateCharterAircraftDispatchLadder(units * 3L + 37L, units * 2L + 3L);
        notes = notes + ("/" + rateCharterAircraftDispatchLadderRes);
        long missedRunsCharterAircraftTurnRes = VTSCharterAircraftSchedule.missedRunsCharterAircraftTurn(units * 1L + 8L, units * 8L + 30L);
        score += missedRunsCharterAircraftTurnRes;
        long freeUnitCharterAircraftRes = VTSCharterAircraft.freeUnitCharterAircraft(units * 2L + 5L, units * 8L + 6L);
        score += freeUnitCharterAircraftRes;
        double ancillaryShareCharterAircraftSlottingRes = VTSCharterAircraftCalc.ancillaryShareCharterAircraftSlotting((double) units * 2.4 + 15.5, (double) units * 1.63 + 15.2);
        score += (long) ancillaryShareCharterAircraftSlottingRes;
        double loadFactorPctCharterAircraftBagRes = VTSCharterAircraftCalc.loadFactorPctCharterAircraftBag((double) units * 1.42 + 14.4, (double) units * 1.46 + 10.8);
        score += (long) loadFactorPctCharterAircraftBagRes;
        boolean isDueCharterAircraftTowRes = VTSCharterAircraftSchedule.isDueCharterAircraftTow(2732L, 2553L, 2995L);
        if (isDueCharterAircraftTowRes) score += 1L;
        String trailCharterAircraftRes = VTSCharterAircraft.trailCharterAircraft(caseId + "-a", caseId + "-c", units * 5L + 29L, units * 5L + 32L);
        notes = notes + ("," + trailCharterAircraftRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterAircraftApronRes = VTSCharterAircraftHandler.receiveCharterAircraftApron("retire", units * 9L + 22L);
        notes = notes + ("|" + receiveCharterAircraftApronRes);
        String gradeCharterAircraftConnectScoreRes = VTSCharterAircraftPolicy.gradeCharterAircraftConnectScore(units * 8L + 19L, units * 7L + 31L, units * 3L + 20L);
        notes = notes + (";" + gradeCharterAircraftConnectScoreRes);
        long delayCharterAircraftRetryRes = VTSCharterAircraft.delayCharterAircraftRetry(1092L, 2666L, 2884L);
        score += delayCharterAircraftRetryRes;
        String trailCharterAircraftCouponRes = VTSCharterAircraftAuditHook.trailCharterAircraftCoupon("ops", "batch", 2870L, 1894L);
        notes = notes + (";" + trailCharterAircraftCouponRes);
        String decideCharterAircraftCrewMemberRes = VTSCharterAircraftPolicy.decideCharterAircraftCrewMember(247L, 2783L, false);
        notes = notes + (";" + decideCharterAircraftCrewMemberRes);
        long excessCharterAircraftSlottingRes = VTSCharterAircraftJob.excessCharterAircraftSlotting(new ArrayList<>(List.of(11L, 14L, 65L, 76L, 28L)), 2044L);
        score += excessCharterAircraftSlottingRes;
        String trailCharterAircraftTurnRes = VTSCharterAircraftAuditHook.trailCharterAircraftTurn("desk", "agent", 965L, 1221L);
        notes = notes + ("," + trailCharterAircraftTurnRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterAircraftDispatchRes = VTSCharterAircraftJob.longestStreakCharterAircraftDispatch(new ArrayList<>(List.of(units * 9L + 40L, units * 9L + 3L, units * 5L + 23L, units * 6L + 12L)), units * 3L + 33L);
        score += longestStreakCharterAircraftDispatchRes;
        boolean respondCharterAircraftPaxAcceptsRes = VTSCharterAircraftHandler.respondCharterAircraftPaxAccepts("retire", 2403L, 1844L);
        if (respondCharterAircraftPaxAcceptsRes) score += 7L;
        boolean checkWindowCharterAircraftRes = VTSCharterAircraft.checkWindowCharterAircraft(1513L, 61L, 2054L);
        if (checkWindowCharterAircraftRes) score += 4L;
        long runningBalanceCharterAircraftBagRes = VTSCharterAircraftJob.runningBalanceCharterAircraftBag(new ArrayList<>(List.of(units * 9L + 22L, units * 1L + 10L, units * 4L + 34L)), units * 8L + 16L);
        score += runningBalanceCharterAircraftBagRes;
        String hysteresisCharterAircraftRes = VTSCharterAircraft.hysteresisCharterAircraft(units * 3L + 15L, caseId + "-a");
        notes = notes + ("," + hysteresisCharterAircraftRes);
        String reactCharterAircraftTaxiRes = VTSCharterAircraftHandler.reactCharterAircraftTaxi("clear", units * 1L + 17L);
        notes = notes + (";" + reactCharterAircraftTaxiRes);
        long windowCharterAircraftMeanRes = VTSCharterAircraft.windowCharterAircraftMean(new ArrayList<>(List.of(units * 4L + 15L, units * 2L + 26L, units * 3L + 33L, units * 6L + 20L, units * 3L + 26L)), units * 5L + 3L);
        score += windowCharterAircraftMeanRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterAircraftApronRes = VTSCharterAircraftMapper.summaryCharterAircraftApron(units * 5L + 4L, units * 1L + 7L, "A1");
        notes = notes + (";" + summaryCharterAircraftApronRes);
        String viewCharterAircraftTailRes = VTSCharterAircraftMapper.viewCharterAircraftTail(units * 6L + 22L, units * 1L + 38L, "");
        notes = notes + ("/" + viewCharterAircraftTailRes);
        String rateCharterAircraftCabinTreeRes = VTSCharterAircraftPolicy.rateCharterAircraftCabinTree(180L, 1960L, 2169L);
        notes = notes + ("," + rateCharterAircraftCabinTreeRes);
        long screenCharterAircraftHangarMaskRes = VTSCharterAircraftValidator.screenCharterAircraftHangarMask(1435L, 674L);
        score += screenCharterAircraftHangarMaskRes;
        double takeoffMassKgCharterAircraftWeatherRes = VTSCharterAircraftCalc.takeoffMassKgCharterAircraftWeather((double) units * 3.68 + 13.9, (double) units * 3.35 + 23.1, (double) units * 2.77 + 8.1, (double) units * 2.93 + 3.5);
        score += (long) takeoffMassKgCharterAircraftWeatherRes;
        long routeApprovalCharterAircraftRes = VTSCharterAircraft.routeApprovalCharterAircraft(units * 3L + 12L, units * 9L + 29L);
        score += routeApprovalCharterAircraftRes;
        long escalateCharterAircraftRes = VTSCharterAircraft.escalateCharterAircraft(units * 5L + 38L, units * 6L + 11L);
        score += escalateCharterAircraftRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterAircraftUpliftRes = VTSCharterAircraftSchedule.nextOpenDayCharterAircraftUplift(units * 9L + 1L, new ArrayList<>(List.of(units * 5L + 8L, units * 5L + 19L, units * 8L + 2L, units * 9L + 36L)));
        score += nextOpenDayCharterAircraftUpliftRes;
        long sampledSumCharterAircraftBagRes = VTSCharterAircraftJob.sampledSumCharterAircraftBag(new ArrayList<>(List.of(units * 5L + 22L, units * 4L + 31L, units * 3L + 35L, units * 8L + 30L, units * 9L + 25L)));
        score += sampledSumCharterAircraftBagRes;
        double reserveFuelKgCharterAircraftUpgradeRes = VTSCharterAircraftCalc.reserveFuelKgCharterAircraftUpgrade((double) units * 2.07 + 25.5, (double) units * 2.38 + 2.5, (double) units * 2.78 + 15.6);
        score += (long) reserveFuelKgCharterAircraftUpgradeRes;
        long longestStreakCharterAircraftCabinRes = VTSCharterAircraftJob.longestStreakCharterAircraftCabin(new ArrayList<>(List.of(57L, 71L, 40L)), 1369L);
        score += longestStreakCharterAircraftCabinRes;
        long discountCharterAircraftRes = VTSCharterAircraft.discountCharterAircraft(units * 8L + 26L, units * 8L + 7L, (units % 2L) == 0L);
        score += discountCharterAircraftRes;
        long handleCharterAircraftSlotWeightRes = VTSCharterAircraftHandler.handleCharterAircraftSlotWeight("clear", units * 7L + 10L, units * 9L + 28L);
        score += handleCharterAircraftSlotWeightRes;
        long tallyCharterAircraftFareRatioRes = VTSCharterAircraft.tallyCharterAircraftFareRatio(units * 8L + 22L);
        score += tallyCharterAircraftFareRatioRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterAircraftManifestRes = VTSCharterAircraftCalc.takeoffMassKgCharterAircraftManifest((double) units * 1.1 + 2.9, (double) units * 3.93 + 2.6, (double) units * 2.88 + 22.1, (double) units * 3.46 + 24.3);
        score += (long) takeoffMassKgCharterAircraftManifestRes;
        String stampCharterAircraftRes = VTSCharterAircraft.stampCharterAircraft("ops", "ops", 1150L, 2577L);
        notes = notes + ("," + stampCharterAircraftRes);
        double tripFuelKgCharterAircraftFareRes = VTSCharterAircraftCalc.tripFuelKgCharterAircraftFare((double) units * 1.01 + 9.9, (double) units * 2.03 + 20.8, (double) units * 0.75 + 13.5, (double) units * 2.96 + 20.9);
        score += (long) tripFuelKgCharterAircraftFareRes;
        List<Long> tallyBandsCharterAircraftLoadRes = VTSCharterAircraftJob.tallyBandsCharterAircraftLoad(new ArrayList<>(List.of(units * 8L + 5L, units * 8L + 40L, units * 8L + 33L, units * 2L + 23L)));
        score += tallyBandsCharterAircraftLoadRes.size();
        long inspectCharterAircraftMealErrorsRes = VTSCharterAircraftValidator.inspectCharterAircraftMealErrors(1198L, 2803L);
        score += inspectCharterAircraftMealErrorsRes;
        long compoundCharterAircraftPenaltyRes = VTSCharterAircraft.compoundCharterAircraftPenalty(units * 5L + 14L, units * 7L + 36L);
        score += compoundCharterAircraftPenaltyRes;
        long spreadOfCharterAircraftRerouteRes = VTSCharterAircraftJob.spreadOfCharterAircraftReroute(new ArrayList<>(List.of(17L, 71L, 4L, 22L)));
        score += spreadOfCharterAircraftRerouteRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterAircraftCabinVerdictRes = VTSCharterAircraftValidator.vetCharterAircraftCabinVerdict(units * 9L + 17L, units * 3L + 8L);
        notes = notes + ("|" + vetCharterAircraftCabinVerdictRes);
        String gaugeCharterAircraftFillRes = VTSCharterAircraft.gaugeCharterAircraftFill(units * 6L + 22L, units * 8L + 1L);
        notes = notes + ("," + gaugeCharterAircraftFillRes);
        String windowForCharterAircraftRes = VTSCharterAircraft.windowForCharterAircraft(units * 9L + 7L, units * 9L + 6L);
        notes = notes + ("," + windowForCharterAircraftRes);
        String severityCharterAircraftDeiceSectorRes = VTSCharterAircraftAuditHook.severityCharterAircraftDeiceSector("desk", 1837L, 1306L);
        notes = notes + ("|" + severityCharterAircraftDeiceSectorRes);
        long missedRunsCharterAircraftTurnStandRes = VTSCharterAircraftSchedule.missedRunsCharterAircraftTurnStand(1561L, 1650L);
        score += missedRunsCharterAircraftTurnStandRes;
        long roundedPriceCharterAircraftRes = VTSCharterAircraft.roundedPriceCharterAircraft(units * 5L + 30L, units * 9L + 29L, (units % 2L) == 0L);
        score += roundedPriceCharterAircraftRes;
        String handleCharterAircraftStandStrictRes = VTSCharterAircraftHandler.handleCharterAircraftStandStrict("clear", 712L, 23L);
        notes = notes + ("|" + handleCharterAircraftStandStrictRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCharterAircraftLinesRes = VTSCharterAircraft.apportionCharterAircraftLines(1608L, new ArrayList<>(List.of(87L, 36L, 34L)));
        score += apportionCharterAircraftLinesRes.size();
        String classifyCharterAircraftHoldScoreRes = VTSCharterAircraftPolicy.classifyCharterAircraftHoldScore(1720L, 530L, 1501L);
        notes = notes + ("," + classifyCharterAircraftHoldScoreRes);
        String inspectCharterAircraftDeiceVerdictRes = VTSCharterAircraftValidator.inspectCharterAircraftDeiceVerdict(2214L, 10L);
        notes = notes + (";" + inspectCharterAircraftDeiceVerdictRes);
        long validateCharterAircraftTaxiMaskRes = VTSCharterAircraftValidator.validateCharterAircraftTaxiMask(1582L, 2808L);
        score += validateCharterAircraftTaxiMaskRes;
        double turnBufferMinCharterAircraftFuelRes = VTSCharterAircraftCalc.turnBufferMinCharterAircraftFuel((double) units * 2.11 + 11.1, (double) units * 0.91 + 24.9, (double) units * 2.89 + 6.6, (double) units * 2.67 + 12.3);
        score += (long) turnBufferMinCharterAircraftFuelRes;
        String rateCharterAircraftDeiceScoreRes = VTSCharterAircraftPolicy.rateCharterAircraftDeiceScore(units * 7L + 39L, units * 9L + 13L, units * 9L + 28L);
        notes = notes + ("/" + rateCharterAircraftDeiceScoreRes);
        long decayedCharterAircraftBalanceRes = VTSCharterAircraft.decayedCharterAircraftBalance(1591L, 120L);
        score += decayedCharterAircraftBalanceRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterAircraftTaxiRes = VTSCharterAircraftJob.sampledSumCharterAircraftTaxi(new ArrayList<>(List.of(units * 2L + 3L, units * 1L + 10L, units * 9L + 32L, units * 9L + 38L, units * 3L + 12L)));
        score += sampledSumCharterAircraftTaxiRes;
        String snapshotCharterAircraftTurnRes = VTSCharterAircraftMapper.snapshotCharterAircraftTurn(units * 8L + 28L, units * 7L + 8L, "B2");
        notes = notes + ("|" + snapshotCharterAircraftTurnRes);
        String encodeCharterAircraftHoldRes = VTSCharterAircraftAdapter.encodeCharterAircraftHold(units * 9L + 22L);
        notes = notes + (";" + encodeCharterAircraftHoldRes);
        long missedRunsCharterAircraftSlotRes = VTSCharterAircraftSchedule.missedRunsCharterAircraftSlot(1548L, 2734L);
        score += missedRunsCharterAircraftSlotRes;
        long fairShareCharterAircraftRes = VTSCharterAircraft.fairShareCharterAircraft(1077L, 546L);
        score += fairShareCharterAircraftRes;
        String stateOfServiceCharterAircraftRes = VTSCharterAircraft.stateOfServiceCharterAircraft(1076L, 215L);
        notes = notes + (";" + stateOfServiceCharterAircraftRes);
        String wrapCharterAircraftSectorRes = VTSCharterAircraftAdapter.wrapCharterAircraftSector("ACTIVE", units * 2L + 17L);
        notes = notes + ("/" + wrapCharterAircraftSectorRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterAircraft review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long validateCharterAircraftTailErrorsRes = VTSCharterAircraftValidator.validateCharterAircraftTailErrors(units * 3L + 9L, units * 5L + 14L);
        score += validateCharterAircraftTailErrorsRes;
        String classifyCharterAircraftManifestTreeRes = VTSCharterAircraftPolicy.classifyCharterAircraftManifestTree(2257L, 241L, 1699L);
        notes = notes + (";" + classifyCharterAircraftManifestTreeRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterAircraft(String caseId, long units) {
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
