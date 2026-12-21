package com.vantersea.loyaltycharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterFrequentFlyer: runs every rule and layer of the entity in steps. */
public final class VTSCharterFrequentFlyerReview {
    private VTSCharterFrequentFlyerReview() {}

    // CharterFrequentFlyer review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long bestOfferCharterFrequentFlyerRes = VTSCharterFrequentFlyer.bestOfferCharterFrequentFlyer(units * 6L + 39L, units * 8L + 15L, (units % 2L) == 0L);
        score += bestOfferCharterFrequentFlyerRes;
        String summaryCharterFrequentFlyerLoadRes = VTSCharterFrequentFlyerMapper.summaryCharterFrequentFlyerLoad(units * 1L + 12L, "A1");
        notes = notes + ("|" + summaryCharterFrequentFlyerLoadRes);
        double crewDutyHoursCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerCalc.crewDutyHoursCharterFrequentFlyerRamp((double) units * 1.36 + 23.8, (double) units * 1.24 + 21.9, (double) units * 2.53 + 5.4);
        score += (long) crewDutyHoursCharterFrequentFlyerRampRes;
        long collapseRepeatsCharterFrequentFlyerApronRes = VTSCharterFrequentFlyerJob.collapseRepeatsCharterFrequentFlyerApron(new ArrayList<>(List.of(units * 3L + 13L, units * 1L + 32L, units * 7L + 6L)));
        score += collapseRepeatsCharterFrequentFlyerApronRes;
        String decideCharterFrequentFlyerBlockTreeRes = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerBlockTree(units * 1L + 17L, units * 4L + 6L, units * 8L + 8L);
        notes = notes + (";" + decideCharterFrequentFlyerBlockTreeRes);
        List<Long> rationCharterFrequentFlyerRes = VTSCharterFrequentFlyer.rationCharterFrequentFlyer(new ArrayList<>(List.of(units * 5L + 26L, units * 6L + 30L, units * 9L + 10L, units * 9L + 9L, units * 3L + 39L)), units * 1L + 39L);
        score += rationCharterFrequentFlyerRes.size();
        List<Long> tallyBandsCharterFrequentFlyerBagRes = VTSCharterFrequentFlyerJob.tallyBandsCharterFrequentFlyerBag(new ArrayList<>(List.of(9L, 26L, 32L, 66L, 79L)));
        score += tallyBandsCharterFrequentFlyerBagRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFrequentFlyerPaxRes = VTSCharterFrequentFlyerCalc.yieldPerMileCharterFrequentFlyerPax((double) units * 1.53 + 14.5, (double) units * 3.68 + 13.6);
        score += (long) yieldPerMileCharterFrequentFlyerPaxRes;
        boolean enforceCharterFrequentFlyerLimitRes = VTSCharterFrequentFlyer.enforceCharterFrequentFlyerLimit(21.8, 34.5, 85.3);
        if (enforceCharterFrequentFlyerLimitRes) score += 1L;
        long envelopeSumCharterFrequentFlyerWeatherDispatchRes = VTSCharterFrequentFlyerAdapter.envelopeSumCharterFrequentFlyerWeatherDispatch(new ArrayList<>(List.of(units * 9L + 19L, units * 2L + 26L, units * 1L + 1L)));
        score += envelopeSumCharterFrequentFlyerWeatherDispatchRes;
        long collapseRepeatsCharterFrequentFlyerDeiceRes = VTSCharterFrequentFlyerJob.collapseRepeatsCharterFrequentFlyerDeice(new ArrayList<>(List.of(units * 8L + 17L, units * 5L + 3L, units * 8L + 34L)));
        score += collapseRepeatsCharterFrequentFlyerDeiceRes;
        boolean reactCharterFrequentFlyerTurnAcceptsRes = VTSCharterFrequentFlyerHandler.reactCharterFrequentFlyerTurnAccepts("gate", units * 7L + 33L, units * 2L + 15L);
        if (reactCharterFrequentFlyerTurnAcceptsRes) score += 1L;
        List<Long> tallyBandsCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerJob.tallyBandsCharterFrequentFlyerRamp(new ArrayList<>(List.of(units * 6L + 11L, units * 1L + 9L, units * 4L + 12L, units * 6L + 31L, units * 6L + 30L)));
        score += tallyBandsCharterFrequentFlyerRampRes.size();
        String wrapCharterFrequentFlyerStandRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerStand("HOLD", 2330L);
        notes = notes + ("/" + wrapCharterFrequentFlyerStandRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFrequentFlyerSectorRes = VTSCharterFrequentFlyerCalc.yieldPerMileCharterFrequentFlyerSector((double) units * 2.4 + 13.1, (double) units * 1.27 + 3.3);
        score += (long) yieldPerMileCharterFrequentFlyerSectorRes;
        long receiveCharterFrequentFlyerBoardingWeightRes = VTSCharterFrequentFlyerHandler.receiveCharterFrequentFlyerBoardingWeight("load", 1101L, 2575L);
        score += receiveCharterFrequentFlyerBoardingWeightRes;
        long spreadOfCharterFrequentFlyerConnectRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerConnect(new ArrayList<>(List.of(units * 4L + 34L, units * 9L + 9L, units * 3L + 39L, units * 1L + 4L, units * 2L + 32L)));
        score += spreadOfCharterFrequentFlyerConnectRes;
        String negotiateCharterFrequentFlyerCabinRes = VTSCharterFrequentFlyerAdapter.negotiateCharterFrequentFlyerCabin(584L, "LOUNGE");
        notes = notes + ("," + negotiateCharterFrequentFlyerCabinRes);
        boolean checkWindowCharterFrequentFlyerRes = VTSCharterFrequentFlyer.checkWindowCharterFrequentFlyer(1370L, 704L, 1836L);
        if (checkWindowCharterFrequentFlyerRes) score += 8L;
        long dominantCharterFrequentFlyerLineRes = VTSCharterFrequentFlyer.dominantCharterFrequentFlyerLine(new ArrayList<>(List.of(units * 2L + 10L, units * 6L + 13L, units * 4L + 19L)), new ArrayList<>(List.of(units * 7L + 10L, units * 3L + 34L, units * 7L + 15L, units * 8L + 17L)));
        score += dominantCharterFrequentFlyerLineRes;
        String judgeCharterFrequentFlyerRampTreeRes = VTSCharterFrequentFlyerPolicy.judgeCharterFrequentFlyerRampTree(1360L, 2053L, 274L);
        notes = notes + ("," + judgeCharterFrequentFlyerRampTreeRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterFrequentFlyerGateRes = VTSCharterFrequentFlyerMapper.exportCharterFrequentFlyerGate(units * 7L + 31L, "A1");
        notes = notes + ("|" + exportCharterFrequentFlyerGateRes);
        long spreadOfCharterFrequentFlyerKioskRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerKiosk(new ArrayList<>(List.of(units * 7L + 40L, units * 9L + 31L, units * 8L + 8L)));
        score += spreadOfCharterFrequentFlyerKioskRes;
        long nextRunCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerSchedule.nextRunCharterFrequentFlyerRamp(1004L);
        score += nextRunCharterFrequentFlyerRampRes;
        double bagExcessFeeCharterFrequentFlyerCabinRes = VTSCharterFrequentFlyerCalc.bagExcessFeeCharterFrequentFlyerCabin((double) units * 0.99 + 14.1, (double) units * 2.77 + 3.0, (double) units * 2.88 + 27.8, (double) units * 2.42 + 19.9);
        score += (long) bagExcessFeeCharterFrequentFlyerCabinRes;
        double delayCompensationCharterFrequentFlyerRerouteRes = VTSCharterFrequentFlyerCalc.delayCompensationCharterFrequentFlyerReroute((double) units * 0.54 + 9.7, (double) units * 2.06 + 24.3, (double) units * 2.25 + 7.7, (double) units * 2.87 + 19.1, (double) units * 2.5 + 8.4);
        score += (long) delayCompensationCharterFrequentFlyerRerouteRes;
        String respondCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerHandler.respondCharterFrequentFlyerRamp("upgrade", units * 4L + 34L);
        notes = notes + ("," + respondCharterFrequentFlyerRampRes);
        boolean inspectCharterFrequentFlyerTailOkRes = VTSCharterFrequentFlyerValidator.inspectCharterFrequentFlyerTailOk(1923L, 2710L);
        if (inspectCharterFrequentFlyerTailOkRes) score += 7L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterFrequentFlyerRadarMaskRes = VTSCharterFrequentFlyerValidator.checkCharterFrequentFlyerRadarMask(1599L, 2593L);
        score += checkCharterFrequentFlyerRadarMaskRes;
        long runningBalanceCharterFrequentFlyerBlockRes = VTSCharterFrequentFlyerJob.runningBalanceCharterFrequentFlyerBlock(new ArrayList<>(List.of(units * 1L + 7L, units * 6L + 23L, units * 4L + 33L)), units * 8L + 9L);
        score += runningBalanceCharterFrequentFlyerBlockRes;
        String windowNowCharterFrequentFlyerApronRes = VTSCharterFrequentFlyerSchedule.windowNowCharterFrequentFlyerApron(units * 6L + 20L, units * 2L + 9L);
        notes = notes + ("/" + windowNowCharterFrequentFlyerApronRes);
        String decideCharterFrequentFlyerKioskMemberTaxiRes = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerKioskMemberTaxi(1843L, 427L, false);
        notes = notes + ("/" + decideCharterFrequentFlyerKioskMemberTaxiRes);
        String gradeCharterFrequentFlyerCouponTreeRes = VTSCharterFrequentFlyerPolicy.gradeCharterFrequentFlyerCouponTree(units * 8L + 23L, units * 2L + 37L, units * 5L + 5L);
        notes = notes + ("|" + gradeCharterFrequentFlyerCouponTreeRes);
        String encodeCharterFrequentFlyerBagRes = VTSCharterFrequentFlyerAdapter.encodeCharterFrequentFlyerBag(942L);
        notes = notes + (";" + encodeCharterFrequentFlyerBagRes);
        long bandIndexCharterFrequentFlyerRes = VTSCharterFrequentFlyer.bandIndexCharterFrequentFlyer(units * 2L + 12L, new ArrayList<>(List.of(units * 1L + 9L, units * 5L + 37L, units * 6L + 10L)));
        score += bandIndexCharterFrequentFlyerRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterFrequentFlyerMileageRes = VTSCharterFrequentFlyerCalc.deiceFluidLitresCharterFrequentFlyerMileage((double) units * 2.01 + 27.0, (double) units * 0.69 + 8.0, (double) units * 2.31 + 23.0);
        score += (long) deiceFluidLitresCharterFrequentFlyerMileageRes;
        List<Long> chunkByLoadCharterFrequentFlyerUpliftRes = VTSCharterFrequentFlyerJob.chunkByLoadCharterFrequentFlyerUplift(new ArrayList<>(List.of(43L, 43L, 33L, 14L)), 1711L);
        score += chunkByLoadCharterFrequentFlyerUpliftRes.size();
        String trailCharterFrequentFlyerPushbackRes = VTSCharterFrequentFlyerAuditHook.trailCharterFrequentFlyerPushback(caseId + "-c", caseId + "-c", units * 7L + 11L, units * 6L + 35L);
        notes = notes + ("," + trailCharterFrequentFlyerPushbackRes);
        List<Long> chunkByLoadCharterFrequentFlyerSlottingRes = VTSCharterFrequentFlyerJob.chunkByLoadCharterFrequentFlyerSlotting(new ArrayList<>(List.of(units * 7L + 7L, units * 6L + 36L, units * 6L + 40L, units * 8L + 18L, units * 6L + 16L)), units * 3L + 4L);
        score += chunkByLoadCharterFrequentFlyerSlottingRes.size();
        String wrapCharterFrequentFlyerSlottingRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerSlotting("TOW", 270L);
        notes = notes + (";" + wrapCharterFrequentFlyerSlottingRes);
        boolean canProcessCharterFrequentFlyerRes = VTSCharterFrequentFlyer.canProcessCharterFrequentFlyer(units * 6L + 27L, units * 5L + 27L, units * 6L + 31L);
        if (canProcessCharterFrequentFlyerRes) score += 7L;
        long envelopeSumCharterFrequentFlyerTaxiRes = VTSCharterFrequentFlyerAdapter.envelopeSumCharterFrequentFlyerTaxi(new ArrayList<>(List.of(units * 5L + 36L, units * 5L + 38L, units * 7L + 35L, units * 9L + 16L)));
        score += envelopeSumCharterFrequentFlyerTaxiRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterFrequentFlyerCouponTreeUpgradeRes = VTSCharterFrequentFlyerPolicy.gradeCharterFrequentFlyerCouponTreeUpgrade(2394L, 1415L, 1119L);
        notes = notes + ("|" + gradeCharterFrequentFlyerCouponTreeUpgradeRes);
        long spreadOfCharterFrequentFlyerLoungeRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerLounge(new ArrayList<>(List.of(units * 3L + 40L, units * 1L + 20L, units * 9L + 15L, units * 4L + 19L)));
        score += spreadOfCharterFrequentFlyerLoungeRes;
        long spreadOfCharterFrequentFlyerFuelRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerFuel(new ArrayList<>(List.of(units * 3L + 17L, units * 1L + 13L, units * 3L + 39L, units * 8L + 30L)));
        score += spreadOfCharterFrequentFlyerFuelRes;
        long collapseRepeatsCharterFrequentFlyerBlockRes = VTSCharterFrequentFlyerJob.collapseRepeatsCharterFrequentFlyerBlock(new ArrayList<>(List.of(units * 7L + 38L, units * 4L + 19L, units * 6L + 35L, units * 3L + 21L, units * 5L + 7L)));
        score += collapseRepeatsCharterFrequentFlyerBlockRes;
        long vetCharterFrequentFlyerBoardingMaskRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerBoardingMask(1508L, 1076L);
        score += vetCharterFrequentFlyerBoardingMaskRes;
        boolean reactCharterFrequentFlyerFareAcceptsRes = VTSCharterFrequentFlyerHandler.reactCharterFrequentFlyerFareAccepts("upgrade", 1475L, 826L);
        if (reactCharterFrequentFlyerFareAcceptsRes) score += 5L;
        long spreadOfCharterFrequentFlyerTailRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerTail(new ArrayList<>(List.of(units * 5L + 22L, units * 7L + 21L, units * 1L + 38L, units * 7L + 22L, units * 7L + 18L)));
        score += spreadOfCharterFrequentFlyerTailRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long bucketCharterFrequentFlyerRes = VTSCharterFrequentFlyer.bucketCharterFrequentFlyer(units * 5L + 9L, units * 1L + 3L);
        score += bucketCharterFrequentFlyerRes;
        long nextOpenDayCharterFrequentFlyerDispatchRes = VTSCharterFrequentFlyerSchedule.nextOpenDayCharterFrequentFlyerDispatch(1930L, new ArrayList<>(List.of(6L, 22L, 17L)));
        score += nextOpenDayCharterFrequentFlyerDispatchRes;
        double reserveFuelKgCharterFrequentFlyerUpliftRes = VTSCharterFrequentFlyerCalc.reserveFuelKgCharterFrequentFlyerUplift((double) units * 1.02 + 11.1, (double) units * 3.51 + 11.2, (double) units * 2.11 + 8.6);
        score += (long) reserveFuelKgCharterFrequentFlyerUpliftRes;
        long quoteCharterFrequentFlyerFuelWeightRes = VTSCharterFrequentFlyer.quoteCharterFrequentFlyerFuelWeight(1162L);
        score += quoteCharterFrequentFlyerFuelWeightRes;
        long receiveCharterFrequentFlyerConnectAmountRes = VTSCharterFrequentFlyerHandler.receiveCharterFrequentFlyerConnectAmount("stand", 1659L, 2305L);
        score += receiveCharterFrequentFlyerConnectAmountRes;
        String negotiateCharterFrequentFlyerKioskRes = VTSCharterFrequentFlyerAdapter.negotiateCharterFrequentFlyerKiosk(792L, "LOUNGE");
        notes = notes + (";" + negotiateCharterFrequentFlyerKioskRes);
        long inspectCharterFrequentFlyerBeltMaskRes = VTSCharterFrequentFlyerValidator.inspectCharterFrequentFlyerBeltMask(units * 2L + 2L, units * 1L + 16L);
        score += inspectCharterFrequentFlyerBeltMaskRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long decayedCharterFrequentFlyerBalanceRes = VTSCharterFrequentFlyer.decayedCharterFrequentFlyerBalance(650L, 2817L);
        score += decayedCharterFrequentFlyerBalanceRes;
        String decideCharterFrequentFlyerWeatherTreeRes = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerWeatherTree(1503L, 863L, 2502L);
        notes = notes + ("|" + decideCharterFrequentFlyerWeatherTreeRes);
        boolean inspectCharterFrequentFlyerRerouteRes = VTSCharterFrequentFlyerValidator.inspectCharterFrequentFlyerReroute(1941L, 2144L);
        if (inspectCharterFrequentFlyerRerouteRes) score += 1L;
        String summaryCharterFrequentFlyerBagRes = VTSCharterFrequentFlyerMapper.summaryCharterFrequentFlyerBag(units * 9L + 36L, "B2");
        notes = notes + ("," + summaryCharterFrequentFlyerBagRes);
        String wrapCharterFrequentFlyerFuelRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerFuel("MILEAGE", 1824L);
        notes = notes + ("," + wrapCharterFrequentFlyerFuelRes);
        double reserveFuelKgCharterFrequentFlyerManifestRes = VTSCharterFrequentFlyerCalc.reserveFuelKgCharterFrequentFlyerManifest((double) units * 3.45 + 1.2, (double) units * 2.04 + 22.3, (double) units * 1.88 + 15.2);
        score += (long) reserveFuelKgCharterFrequentFlyerManifestRes;
        boolean isDueCharterFrequentFlyerLoadRes = VTSCharterFrequentFlyerSchedule.isDueCharterFrequentFlyerLoad(units * 5L + 36L, units * 1L + 9L, units * 6L + 21L);
        if (isDueCharterFrequentFlyerLoadRes) score += 9L;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterFrequentFlyerHoldRes = VTSCharterFrequentFlyerJob.tallyBandsCharterFrequentFlyerHold(new ArrayList<>(List.of(units * 4L + 30L, units * 4L + 7L, units * 2L + 14L, units * 2L + 24L, units * 1L + 32L)));
        score += tallyBandsCharterFrequentFlyerHoldRes.size();
        double bagExcessFeeCharterFrequentFlyerWeatherRes = VTSCharterFrequentFlyerCalc.bagExcessFeeCharterFrequentFlyerWeather((double) units * 2.37 + 9.0, (double) units * 3.65 + 3.5, (double) units * 1.07 + 18.8, (double) units * 0.89 + 5.1);
        score += (long) bagExcessFeeCharterFrequentFlyerWeatherRes;
        boolean inspectCharterFrequentFlyerTurnOkRes = VTSCharterFrequentFlyerValidator.inspectCharterFrequentFlyerTurnOk(2980L, 2340L);
        if (inspectCharterFrequentFlyerTurnOkRes) score += 6L;
        String checkpointCharterFrequentFlyerMealRes = VTSCharterFrequentFlyerAuditHook.checkpointCharterFrequentFlyerMeal("agent", 2634L);
        notes = notes + ("|" + checkpointCharterFrequentFlyerMealRes);
        String summaryCharterFrequentFlyerConnectRes = VTSCharterFrequentFlyerMapper.summaryCharterFrequentFlyerConnect(units * 5L + 34L, "A1");
        notes = notes + ("|" + summaryCharterFrequentFlyerConnectRes);
        double reserveFuelKgCharterFrequentFlyerCargoRes = VTSCharterFrequentFlyerCalc.reserveFuelKgCharterFrequentFlyerCargo((double) units * 2.64 + 11.6, (double) units * 2.92 + 22.8, (double) units * 0.64 + 18.4);
        score += (long) reserveFuelKgCharterFrequentFlyerCargoRes;
        long validateCharterFrequentFlyerLoungeMaskRes = VTSCharterFrequentFlyerValidator.validateCharterFrequentFlyerLoungeMask(514L, 155L);
        score += validateCharterFrequentFlyerLoungeMaskRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularCharterFrequentFlyerKeyRes = VTSCharterFrequentFlyer.modularCharterFrequentFlyerKey(1112L);
        score += modularCharterFrequentFlyerKeyRes;
        long nextRunCharterFrequentFlyerMealRes = VTSCharterFrequentFlyerSchedule.nextRunCharterFrequentFlyerMeal(1551L);
        score += nextRunCharterFrequentFlyerMealRes;
        long batchCountCharterFrequentFlyerTowRes = VTSCharterFrequentFlyerJob.batchCountCharterFrequentFlyerTow(new ArrayList<>(List.of(72L, 5L, 79L)), 889L);
        score += batchCountCharterFrequentFlyerTowRes;
        boolean isDueCharterFrequentFlyerGateRes = VTSCharterFrequentFlyerSchedule.isDueCharterFrequentFlyerGate(units * 9L + 1L, units * 4L + 22L, units * 9L + 4L);
        if (isDueCharterFrequentFlyerGateRes) score += 7L;
        String classifyCharterFrequentFlyerCouponMemberRes = VTSCharterFrequentFlyerPolicy.classifyCharterFrequentFlyerCouponMember(units * 8L + 38L, units * 6L + 9L, (units % 2L) == 1L);
        notes = notes + ("|" + classifyCharterFrequentFlyerCouponMemberRes);
        long reconcileCharterFrequentFlyerRes = VTSCharterFrequentFlyer.reconcileCharterFrequentFlyer(new ArrayList<>(List.of(48L, 4L, 8L)), new ArrayList<>(List.of(73L, 51L, 65L, 50L, 51L)), 707L);
        score += reconcileCharterFrequentFlyerRes;
        double yieldPerMileCharterFrequentFlyerMileageRes = VTSCharterFrequentFlyerCalc.yieldPerMileCharterFrequentFlyerMileage((double) units * 3.4 + 12.3, (double) units * 0.84 + 8.8);
        score += (long) yieldPerMileCharterFrequentFlyerMileageRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbCharterFrequentFlyerDispatchAcceptsRes = VTSCharterFrequentFlyerHandler.absorbCharterFrequentFlyerDispatchAccepts("unknown", units * 2L + 6L, units * 3L + 5L);
        if (absorbCharterFrequentFlyerDispatchAcceptsRes) score += 3L;
        long excessCharterFrequentFlyerLoungeRes = VTSCharterFrequentFlyerJob.excessCharterFrequentFlyerLounge(new ArrayList<>(List.of(48L, 9L, 2L, 31L)), 727L);
        score += excessCharterFrequentFlyerLoungeRes;
        String auditCharterFrequentFlyerRadarRes = VTSCharterFrequentFlyerAuditHook.auditCharterFrequentFlyerRadar("batch", "batch", 1747L, 458L);
        notes = notes + ("|" + auditCharterFrequentFlyerRadarRes);
        long overflowCostCharterFrequentFlyerRes = VTSCharterFrequentFlyer.overflowCostCharterFrequentFlyer(871L, 2584L);
        score += overflowCostCharterFrequentFlyerRes;
        String snapshotCharterFrequentFlyerConnectRes = VTSCharterFrequentFlyerMapper.snapshotCharterFrequentFlyerConnect(units * 4L + 26L, "A1");
        notes = notes + ("/" + snapshotCharterFrequentFlyerConnectRes);
        long stepsPassedCharterFrequentFlyerRes = VTSCharterFrequentFlyer.stepsPassedCharterFrequentFlyer(units * 2L + 10L, new ArrayList<>(List.of(units * 1L + 15L, units * 2L + 5L, units * 9L + 31L, units * 4L + 37L, units * 6L + 3L)));
        score += stepsPassedCharterFrequentFlyerRes;
        String judgeCharterFrequentFlyerCargoRes = VTSCharterFrequentFlyerPolicy.judgeCharterFrequentFlyerCargo(units * 6L + 10L, units * 8L + 38L, units * 9L + 26L);
        notes = notes + (";" + judgeCharterFrequentFlyerCargoRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterFrequentFlyerWeatherMemberRes = VTSCharterFrequentFlyerPolicy.gradeCharterFrequentFlyerWeatherMember(units * 2L + 11L, units * 4L + 18L, (units % 2L) == 1L);
        notes = notes + ("|" + gradeCharterFrequentFlyerWeatherMemberRes);
        long vetCharterFrequentFlyerMileageMaskRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerMileageMask(681L, 1505L);
        score += vetCharterFrequentFlyerMileageMaskRes;
        String auditCharterFrequentFlyerSectorRes = VTSCharterFrequentFlyerAuditHook.auditCharterFrequentFlyerSector(caseId + "-a", caseId + "-b", units * 1L + 23L, units * 4L + 19L);
        notes = notes + ("," + auditCharterFrequentFlyerSectorRes);
        long parityCharterFrequentFlyerRes = VTSCharterFrequentFlyer.parityCharterFrequentFlyer(1089L);
        score += parityCharterFrequentFlyerRes;
        long weighCharterFrequentFlyerPriorityRes = VTSCharterFrequentFlyer.weighCharterFrequentFlyerPriority(units * 5L + 40L, units * 6L + 28L, units * 9L + 24L, (units % 2L) == 0L);
        score += weighCharterFrequentFlyerPriorityRes;
        long absorbCharterFrequentFlyerHangarWeightRes = VTSCharterFrequentFlyerHandler.absorbCharterFrequentFlyerHangarWeight("load", units * 9L + 32L, units * 1L + 36L);
        score += absorbCharterFrequentFlyerHangarWeightRes;
        long longestStreakCharterFrequentFlyerMealRes = VTSCharterFrequentFlyerJob.longestStreakCharterFrequentFlyerMeal(new ArrayList<>(List.of(38L, 89L, 50L)), 64L);
        score += longestStreakCharterFrequentFlyerMealRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterFrequentFlyerManifestLadderRes = VTSCharterFrequentFlyerPolicy.routeCharterFrequentFlyerManifestLadder(972L, 2929L);
        notes = notes + ("|" + routeCharterFrequentFlyerManifestLadderRes);
        String classifyCharterFrequentFlyerApronTreeRes = VTSCharterFrequentFlyerPolicy.classifyCharterFrequentFlyerApronTree(1606L, 950L, 1525L);
        notes = notes + (";" + classifyCharterFrequentFlyerApronTreeRes);
        long cappedAverageCharterFrequentFlyerRes = VTSCharterFrequentFlyer.cappedAverageCharterFrequentFlyer(new ArrayList<>(List.of(30L, 74L, 53L, 35L, 82L)), new ArrayList<>(List.of(87L, 90L, 50L, 38L)));
        score += cappedAverageCharterFrequentFlyerRes;
        long prorateCharterFrequentFlyerDaysRes = VTSCharterFrequentFlyer.prorateCharterFrequentFlyerDays(units * 9L + 1L, units * 7L + 12L, units * 6L + 19L);
        score += prorateCharterFrequentFlyerDaysRes;
        long envelopeSumCharterFrequentFlyerWeatherRes = VTSCharterFrequentFlyerAdapter.envelopeSumCharterFrequentFlyerWeather(new ArrayList<>(List.of(units * 4L + 19L, units * 3L + 22L, units * 4L + 21L, units * 3L + 34L)));
        score += envelopeSumCharterFrequentFlyerWeatherRes;
        long fairShareCharterFrequentFlyerRes = VTSCharterFrequentFlyer.fairShareCharterFrequentFlyer(units * 1L + 18L, units * 3L + 37L);
        score += fairShareCharterFrequentFlyerRes;
        long roundedPriceCharterFrequentFlyerRes = VTSCharterFrequentFlyer.roundedPriceCharterFrequentFlyer(units * 3L + 24L, units * 6L + 39L, (units % 2L) == 1L);
        score += roundedPriceCharterFrequentFlyerRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterFrequentFlyerRampMemberRes = VTSCharterFrequentFlyerPolicy.gradeCharterFrequentFlyerRampMember(1567L, 1873L, true);
        notes = notes + ("|" + gradeCharterFrequentFlyerRampMemberRes);
        double turnBufferMinCharterFrequentFlyerFareRes = VTSCharterFrequentFlyerCalc.turnBufferMinCharterFrequentFlyerFare((double) units * 1.66 + 9.1, (double) units * 3.28 + 4.6, (double) units * 2.73 + 12.3, (double) units * 1.71 + 24.6);
        score += (long) turnBufferMinCharterFrequentFlyerFareRes;
        List<Long> spreadCharterFrequentFlyerRes = VTSCharterFrequentFlyer.spreadCharterFrequentFlyer(1954L, new ArrayList<>(List.of(75L, 7L, 58L, 35L, 72L)));
        score += spreadCharterFrequentFlyerRes.size();
        long steppedPenaltyCharterFrequentFlyerRes = VTSCharterFrequentFlyer.steppedPenaltyCharterFrequentFlyer(2725L, 1426L);
        score += steppedPenaltyCharterFrequentFlyerRes;
        String wrapCharterFrequentFlyerDispatchRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerDispatch("CABIN", 637L);
        notes = notes + ("|" + wrapCharterFrequentFlyerDispatchRes);
        String severityCharterFrequentFlyerBoardingRes = VTSCharterFrequentFlyerAuditHook.severityCharterFrequentFlyerBoarding("desk", 2186L, 2335L);
        notes = notes + ("/" + severityCharterFrequentFlyerBoardingRes);
        double deiceFluidLitresCharterFrequentFlyerTailRes = VTSCharterFrequentFlyerCalc.deiceFluidLitresCharterFrequentFlyerTail((double) units * 3.84 + 26.8, (double) units * 0.81 + 17.9, (double) units * 3.73 + 17.6);
        score += (long) deiceFluidLitresCharterFrequentFlyerTailRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCharterFrequentFlyerCargoRes = VTSCharterFrequentFlyerMapper.snapshotCharterFrequentFlyerCargo(units * 5L + 37L, "");
        notes = notes + ("/" + snapshotCharterFrequentFlyerCargoRes);
        long missedRunsCharterFrequentFlyerWeatherRes = VTSCharterFrequentFlyerSchedule.missedRunsCharterFrequentFlyerWeather(units * 3L + 37L, units * 2L + 29L);
        score += missedRunsCharterFrequentFlyerWeatherRes;
        long trimmedAverageCharterFrequentFlyerRes = VTSCharterFrequentFlyer.trimmedAverageCharterFrequentFlyer(new ArrayList<>(List.of(24L, 75L, 67L, 50L, 61L)), new ArrayList<>(List.of(2L, 8L, 69L, 34L)));
        score += trimmedAverageCharterFrequentFlyerRes;
        String checkpointCharterFrequentFlyerSlotRes = VTSCharterFrequentFlyerAuditHook.checkpointCharterFrequentFlyerSlot("ops", 2860L);
        notes = notes + ("," + checkpointCharterFrequentFlyerSlotRes);
        boolean isEligibleCharterFrequentFlyerRes = VTSCharterFrequentFlyer.isEligibleCharterFrequentFlyer(308L, 2904L, 1300L);
        if (isEligibleCharterFrequentFlyerRes) score += 2L;
        long nextRunCharterFrequentFlyerTaxiRes = VTSCharterFrequentFlyerSchedule.nextRunCharterFrequentFlyerTaxi(256L);
        score += nextRunCharterFrequentFlyerTaxiRes;
        long headroomCharterFrequentFlyerRes = VTSCharterFrequentFlyer.headroomCharterFrequentFlyer(units * 7L + 29L, units * 6L + 19L);
        score += headroomCharterFrequentFlyerRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterFrequentFlyerGalleyAmountRes = VTSCharterFrequentFlyerHandler.respondCharterFrequentFlyerGalleyAmount("unknown", units * 2L + 20L, units * 6L + 27L);
        score += respondCharterFrequentFlyerGalleyAmountRes;
        String windowForCharterFrequentFlyerRes = VTSCharterFrequentFlyer.windowForCharterFrequentFlyer(units * 7L + 19L, units * 7L + 5L);
        notes = notes + ("," + windowForCharterFrequentFlyerRes);
        boolean screenCharterFrequentFlyerTowOkRes = VTSCharterFrequentFlyerValidator.screenCharterFrequentFlyerTowOk(units * 8L + 2L, units * 1L + 24L);
        if (screenCharterFrequentFlyerTowOkRes) score += 6L;
        String digestCharterFrequentFlyerPushbackRes = VTSCharterFrequentFlyerMapper.digestCharterFrequentFlyerPushback("", units * 5L + 19L);
        notes = notes + ("/" + digestCharterFrequentFlyerPushbackRes);
        String screenCharterFrequentFlyerKioskNotesRes = VTSCharterFrequentFlyerValidator.screenCharterFrequentFlyerKioskNotes(2498L, 870L);
        notes = notes + ("," + screenCharterFrequentFlyerKioskNotesRes);
        long netDifferenceCharterFrequentFlyerRes = VTSCharterFrequentFlyer.netDifferenceCharterFrequentFlyer(new ArrayList<>(List.of(25L, 55L, 24L)), new ArrayList<>(List.of(29L, 90L, 62L, 32L, 11L)), 1386L);
        score += netDifferenceCharterFrequentFlyerRes;
        long missedRunsCharterFrequentFlyerStandRes = VTSCharterFrequentFlyerSchedule.missedRunsCharterFrequentFlyerStand(units * 4L + 34L, units * 5L + 6L);
        score += missedRunsCharterFrequentFlyerStandRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterFrequentFlyerLoungeRes = VTSCharterFrequentFlyerValidator.checkCharterFrequentFlyerLounge(1047L, 2561L);
        if (checkCharterFrequentFlyerLoungeRes) score += 8L;
        String digestCharterFrequentFlyerFareRes = VTSCharterFrequentFlyerMapper.digestCharterFrequentFlyerFare(units * 4L + 11L, "B2");
        notes = notes + ("/" + digestCharterFrequentFlyerFareRes);
        String negotiateCharterFrequentFlyerTurnRes = VTSCharterFrequentFlyerAdapter.negotiateCharterFrequentFlyerTurn(771L, "CREW");
        notes = notes + ("|" + negotiateCharterFrequentFlyerTurnRes);
        String inspectCharterFrequentFlyerStandVerdictRes = VTSCharterFrequentFlyerValidator.inspectCharterFrequentFlyerStandVerdict(1696L, 1750L);
        notes = notes + ("|" + inspectCharterFrequentFlyerStandVerdictRes);
        String decideCharterFrequentFlyerKioskMemberRes = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerKioskMember(1307L, 2396L, false);
        notes = notes + ("," + decideCharterFrequentFlyerKioskMemberRes);
        String absorbCharterFrequentFlyerFareStrictRes = VTSCharterFrequentFlyerHandler.absorbCharterFrequentFlyerFareStrict("meal", 2828L, 21L);
        notes = notes + (";" + absorbCharterFrequentFlyerFareStrictRes);
        long absorbCharterFrequentFlyerDispatchAmountRes = VTSCharterFrequentFlyerHandler.absorbCharterFrequentFlyerDispatchAmount("unknown", 165L, 2357L);
        score += absorbCharterFrequentFlyerDispatchAmountRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterFrequentFlyerSectorScoreRes = VTSCharterFrequentFlyerPolicy.routeCharterFrequentFlyerSectorScore(958L, 772L, 769L);
        notes = notes + ("|" + routeCharterFrequentFlyerSectorScoreRes);
        String stampCharterFrequentFlyerRes = VTSCharterFrequentFlyer.stampCharterFrequentFlyer(caseId + "-d", caseId + "-c", units * 5L + 35L, units * 3L + 33L);
        notes = notes + (";" + stampCharterFrequentFlyerRes);
        boolean flagRepeatCharterFrequentFlyerRes = VTSCharterFrequentFlyer.flagRepeatCharterFrequentFlyer(new ArrayList<>(List.of(52L, 59L, 32L, 34L, 57L)), 284L, 228L);
        if (flagRepeatCharterFrequentFlyerRes) score += 9L;
        String routeCharterFrequentFlyerApronTreeRes = VTSCharterFrequentFlyerPolicy.routeCharterFrequentFlyerApronTree(units * 3L + 40L, units * 6L + 22L, units * 3L + 39L);
        notes = notes + ("/" + routeCharterFrequentFlyerApronTreeRes);
        long luhnCharterFrequentFlyerReferenceRes = VTSCharterFrequentFlyer.luhnCharterFrequentFlyerReference(1677L);
        score += luhnCharterFrequentFlyerReferenceRes;
        long pointsLoadingCharterFrequentFlyerRes = VTSCharterFrequentFlyer.pointsLoadingCharterFrequentFlyer(2751L, 2983L);
        score += pointsLoadingCharterFrequentFlyerRes;
        long batchCountCharterFrequentFlyerDeiceRes = VTSCharterFrequentFlyerJob.batchCountCharterFrequentFlyerDeice(new ArrayList<>(List.of(67L, 82L, 14L, 21L)), 1314L);
        score += batchCountCharterFrequentFlyerDeiceRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterFrequentFlyerTailRes = VTSCharterFrequentFlyerJob.longestStreakCharterFrequentFlyerTail(new ArrayList<>(List.of(55L, 55L, 38L, 71L)), 2106L);
        score += longestStreakCharterFrequentFlyerTailRes;
        double loadFactorPctCharterFrequentFlyerPushbackRes = VTSCharterFrequentFlyerCalc.loadFactorPctCharterFrequentFlyerPushback((double) units * 3.26 + 17.4, (double) units * 1.3 + 12.3);
        score += (long) loadFactorPctCharterFrequentFlyerPushbackRes;
        String digestCharterFrequentFlyerRadarRes = VTSCharterFrequentFlyerMapper.digestCharterFrequentFlyerRadar("B2", units * 8L + 26L);
        notes = notes + ("," + digestCharterFrequentFlyerRadarRes);
        double yieldPerMileCharterFrequentFlyerTailRes = VTSCharterFrequentFlyerCalc.yieldPerMileCharterFrequentFlyerTail((double) units * 2.57 + 5.5, (double) units * 0.92 + 25.1);
        score += (long) yieldPerMileCharterFrequentFlyerTailRes;
        boolean isDueCharterFrequentFlyerBoardingRes = VTSCharterFrequentFlyerSchedule.isDueCharterFrequentFlyerBoarding(2298L, 1769L, 920L);
        if (isDueCharterFrequentFlyerBoardingRes) score += 1L;
        long countSwitchesCharterFrequentFlyerRes = VTSCharterFrequentFlyer.countSwitchesCharterFrequentFlyer(new ArrayList<>(List.of(9L, 75L, 17L)));
        score += countSwitchesCharterFrequentFlyerRes;
        long vetCharterFrequentFlyerTowErrorsRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerTowErrors(2443L, 1170L);
        score += vetCharterFrequentFlyerTowErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetCharterFrequentFlyerFareOkRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerFareOk(units * 7L + 1L, units * 6L + 12L);
        if (vetCharterFrequentFlyerFareOkRes) score += 2L;
        double turnBufferMinCharterFrequentFlyerSectorRes = VTSCharterFrequentFlyerCalc.turnBufferMinCharterFrequentFlyerSector((double) units * 0.64 + 17.7, (double) units * 1.55 + 8.6, (double) units * 2.35 + 29.4, (double) units * 3.38 + 20.9);
        score += (long) turnBufferMinCharterFrequentFlyerSectorRes;
        String wrapCharterFrequentFlyerCabinRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerCabin("REROUTE", units * 6L + 13L);
        notes = notes + (";" + wrapCharterFrequentFlyerCabinRes);
        String exportCharterFrequentFlyerCrewRes = VTSCharterFrequentFlyerMapper.exportCharterFrequentFlyerCrew(units * 3L + 5L, "");
        notes = notes + ("/" + exportCharterFrequentFlyerCrewRes);
        long vetCharterFrequentFlyerApronMaskRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerApronMask(units * 4L + 25L, units * 5L + 35L);
        score += vetCharterFrequentFlyerApronMaskRes;
        String digestCharterFrequentFlyerUpliftRes = VTSCharterFrequentFlyerMapper.digestCharterFrequentFlyerUplift("B2", units * 5L + 30L);
        notes = notes + (";" + digestCharterFrequentFlyerUpliftRes);
        long spreadOfCharterFrequentFlyerSlotRes = VTSCharterFrequentFlyerJob.spreadOfCharterFrequentFlyerSlot(new ArrayList<>(List.of(units * 8L + 27L, units * 9L + 17L, units * 3L + 7L, units * 6L + 4L)));
        score += spreadOfCharterFrequentFlyerSlotRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterFrequentFlyerDeiceRes = VTSCharterFrequentFlyerSchedule.windowNowCharterFrequentFlyerDeice(units * 5L + 37L, units * 3L + 39L);
        notes = notes + ("|" + windowNowCharterFrequentFlyerDeiceRes);
        String digestCharterFrequentFlyerTaxiRes = VTSCharterFrequentFlyerMapper.digestCharterFrequentFlyerTaxi("B2", units * 1L + 34L);
        notes = notes + ("/" + digestCharterFrequentFlyerTaxiRes);
        boolean respondCharterFrequentFlyerRerouteAcceptsRes = VTSCharterFrequentFlyerHandler.respondCharterFrequentFlyerRerouteAccepts("close", 1860L, 988L);
        if (respondCharterFrequentFlyerRerouteAcceptsRes) score += 6L;
        long runningBalanceCharterFrequentFlyerPaxRes = VTSCharterFrequentFlyerJob.runningBalanceCharterFrequentFlyerPax(new ArrayList<>(List.of(units * 9L + 32L, units * 8L + 4L, units * 8L + 7L)), units * 1L + 2L);
        score += runningBalanceCharterFrequentFlyerPaxRes;
        long scoreCharterFrequentFlyerRes = VTSCharterFrequentFlyer.scoreCharterFrequentFlyer(units * 1L + 37L, units * 5L + 29L, units * 8L + 17L, (units % 2L) == 0L);
        score += scoreCharterFrequentFlyerRes;
        String trailCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerAuditHook.trailCharterFrequentFlyerRamp(caseId + "-d", caseId + "-d", units * 2L + 25L, units * 6L + 3L);
        notes = notes + ("|" + trailCharterFrequentFlyerRampRes);
        long countOverCharterFrequentFlyerRes = VTSCharterFrequentFlyer.countOverCharterFrequentFlyer(new ArrayList<>(List.of(units * 4L + 30L, units * 7L + 38L, units * 4L + 14L, units * 7L + 17L)), units * 9L + 31L);
        score += countOverCharterFrequentFlyerRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCharterFrequentFlyerLoungeErrorsRes = VTSCharterFrequentFlyerValidator.checkCharterFrequentFlyerLoungeErrors(units * 3L + 4L, units * 7L + 14L);
        score += checkCharterFrequentFlyerLoungeErrorsRes;
        String wrapCharterFrequentFlyerLoadRes = VTSCharterFrequentFlyerAdapter.wrapCharterFrequentFlyerLoad("TAXI", units * 9L + 29L);
        notes = notes + ("/" + wrapCharterFrequentFlyerLoadRes);
        long unmatchedCharterFrequentFlyerRes = VTSCharterFrequentFlyer.unmatchedCharterFrequentFlyer(new ArrayList<>(List.of(60L, 13L, 44L)), new ArrayList<>(List.of(57L, 9L, 39L, 8L)), 1012L);
        score += unmatchedCharterFrequentFlyerRes;
        String classifyCharterFrequentFlyerDispatchTreeRes = VTSCharterFrequentFlyerPolicy.classifyCharterFrequentFlyerDispatchTree(1280L, 1181L, 2731L);
        notes = notes + (";" + classifyCharterFrequentFlyerDispatchTreeRes);
        long nextOpenDayCharterFrequentFlyerHangarRes = VTSCharterFrequentFlyerSchedule.nextOpenDayCharterFrequentFlyerHangar(units * 7L + 14L, new ArrayList<>(List.of(units * 6L + 2L, units * 3L + 35L, units * 6L + 16L, units * 4L + 19L, units * 4L + 14L)));
        score += nextOpenDayCharterFrequentFlyerHangarRes;
        List<Long> chunkByLoadCharterFrequentFlyerRampRes = VTSCharterFrequentFlyerJob.chunkByLoadCharterFrequentFlyerRamp(new ArrayList<>(List.of(47L, 12L, 12L, 50L)), 1676L);
        score += chunkByLoadCharterFrequentFlyerRampRes.size();
        String checkpointCharterFrequentFlyerCargoRes = VTSCharterFrequentFlyerAuditHook.checkpointCharterFrequentFlyerCargo("agent", 1633L);
        notes = notes + ("|" + checkpointCharterFrequentFlyerCargoRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactCharterFrequentFlyerDispatchRes = VTSCharterFrequentFlyerHandler.reactCharterFrequentFlyerDispatch("lapse", units * 3L + 32L);
        notes = notes + ("," + reactCharterFrequentFlyerDispatchRes);
        String decideCharterFrequentFlyerApronTreeRes = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerApronTree(units * 9L + 28L, units * 4L + 31L, units * 3L + 7L);
        notes = notes + ("," + decideCharterFrequentFlyerApronTreeRes);
        String slotForCharterFrequentFlyerRes = VTSCharterFrequentFlyer.slotForCharterFrequentFlyer(948L, 3L);
        notes = notes + ("," + slotForCharterFrequentFlyerRes);
        long carryOverCharterFrequentFlyerRes = VTSCharterFrequentFlyer.carryOverCharterFrequentFlyer(872L, 1130L, 2423L);
        score += carryOverCharterFrequentFlyerRes;
        long vetCharterFrequentFlyerCrewErrorsRes = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerCrewErrors(units * 7L + 25L, units * 4L + 18L);
        score += vetCharterFrequentFlyerCrewErrorsRes;
        long tallyCharterFrequentFlyerSlotFactorRes = VTSCharterFrequentFlyer.tallyCharterFrequentFlyerSlotFactor(209L);
        score += tallyCharterFrequentFlyerSlotFactorRes;
        double bagExcessFeeCharterFrequentFlyerMileageRes = VTSCharterFrequentFlyerCalc.bagExcessFeeCharterFrequentFlyerMileage((double) units * 2.04 + 9.4, (double) units * 0.85 + 29.5, (double) units * 1.6 + 28.0, (double) units * 1.17 + 4.5);
        score += (long) bagExcessFeeCharterFrequentFlyerMileageRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterFrequentFlyer review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCharterFrequentFlyerRes = VTSCharterFrequentFlyer.stateOfServiceCharterFrequentFlyer(2328L, 1993L);
        notes = notes + (";" + stateOfServiceCharterFrequentFlyerRes);
        long decodeCharterFrequentFlyerDispatchRes = VTSCharterFrequentFlyerAdapter.decodeCharterFrequentFlyerDispatch("RADAR");
        score += decodeCharterFrequentFlyerDispatchRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterFrequentFlyer(String caseId, long units) {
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
