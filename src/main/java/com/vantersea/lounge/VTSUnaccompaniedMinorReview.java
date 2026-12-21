package com.vantersea.lounge;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one UnaccompaniedMinor: runs every rule and layer of the entity in steps. */
public final class VTSUnaccompaniedMinorReview {
    private VTSUnaccompaniedMinorReview() {}

    // UnaccompaniedMinor review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewUnaccompaniedMinorCargoRes = VTSUnaccompaniedMinorMapper.viewUnaccompaniedMinorCargo("", units * 4L + 28L, units * 5L + 21L);
        notes = notes + (";" + viewUnaccompaniedMinorCargoRes);
        String classifyUnaccompaniedMinorConnectRes = VTSUnaccompaniedMinorPolicy.classifyUnaccompaniedMinorConnect(units * 9L + 15L, units * 9L + 29L, units * 3L + 27L);
        notes = notes + (";" + classifyUnaccompaniedMinorConnectRes);
        long inspectUnaccompaniedMinorDeiceMaskRes = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorDeiceMask(2376L, 2069L);
        score += inspectUnaccompaniedMinorDeiceMaskRes;
        double deiceFluidLitresUnaccompaniedMinorLoadRes = VTSUnaccompaniedMinorCalc.deiceFluidLitresUnaccompaniedMinorLoad((double) units * 2.35 + 19.2, (double) units * 1.44 + 12.9, (double) units * 0.61 + 16.6);
        score += (long) deiceFluidLitresUnaccompaniedMinorLoadRes;
        List<Long> allocateUnaccompaniedMinorRes = VTSUnaccompaniedMinor.allocateUnaccompaniedMinor(1835L, new ArrayList<>(List.of(7L, 42L, 63L, 14L, 13L)));
        score += allocateUnaccompaniedMinorRes.size();
        boolean isDueUnaccompaniedMinorFuelRes = VTSUnaccompaniedMinorSchedule.isDueUnaccompaniedMinorFuel(units * 1L + 6L, units * 1L + 27L, units * 3L + 21L);
        if (isDueUnaccompaniedMinorFuelRes) score += 8L;
        long batchCountUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorJob.batchCountUnaccompaniedMinorGate(new ArrayList<>(List.of(39L, 82L, 19L, 32L, 27L)), 979L);
        score += batchCountUnaccompaniedMinorGateRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityUnaccompaniedMinorRes = VTSUnaccompaniedMinor.parityUnaccompaniedMinor(1520L);
        score += parityUnaccompaniedMinorRes;
        String absorbUnaccompaniedMinorTailRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorTail("crew", 2479L);
        notes = notes + ("," + absorbUnaccompaniedMinorTailRes);
        String windowNowUnaccompaniedMinorBagRes = VTSUnaccompaniedMinorSchedule.windowNowUnaccompaniedMinorBag(units * 6L + 36L, units * 9L + 4L);
        notes = notes + ("|" + windowNowUnaccompaniedMinorBagRes);
        long excessUnaccompaniedMinorBlockRes = VTSUnaccompaniedMinorJob.excessUnaccompaniedMinorBlock(new ArrayList<>(List.of(41L, 23L, 63L, 79L, 85L)), 1406L);
        score += excessUnaccompaniedMinorBlockRes;
        long nextOpenDayUnaccompaniedMinorTurnRes = VTSUnaccompaniedMinorSchedule.nextOpenDayUnaccompaniedMinorTurn(units * 8L + 9L, new ArrayList<>(List.of(units * 8L + 17L, units * 1L + 18L, units * 7L + 8L)));
        score += nextOpenDayUnaccompaniedMinorTurnRes;
        String rateUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorPolicy.rateUnaccompaniedMinorGate(1279L, 1142L, 35L);
        notes = notes + ("/" + rateUnaccompaniedMinorGateRes);
        String windowNowUnaccompaniedMinorRadarRes = VTSUnaccompaniedMinorSchedule.windowNowUnaccompaniedMinorRadar(units * 7L + 37L, units * 7L + 4L);
        notes = notes + ("," + windowNowUnaccompaniedMinorRadarRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampUnaccompaniedMinorTurnRes = VTSUnaccompaniedMinorAuditHook.stampUnaccompaniedMinorTurn(caseId + "-d", caseId + "-c", units * 5L + 39L, units * 1L + 27L);
        notes = notes + ("|" + stampUnaccompaniedMinorTurnRes);
        String windowNowUnaccompaniedMinorApronRes = VTSUnaccompaniedMinorSchedule.windowNowUnaccompaniedMinorApron(2633L, 2556L);
        notes = notes + ("|" + windowNowUnaccompaniedMinorApronRes);
        long vetUnaccompaniedMinorStandErrorsRes = VTSUnaccompaniedMinorValidator.vetUnaccompaniedMinorStandErrors(1702L, 993L);
        score += vetUnaccompaniedMinorStandErrorsRes;
        double ancillaryShareUnaccompaniedMinorDispatchRes = VTSUnaccompaniedMinorCalc.ancillaryShareUnaccompaniedMinorDispatch((double) units * 0.91 + 5.1, (double) units * 0.81 + 1.1);
        score += (long) ancillaryShareUnaccompaniedMinorDispatchRes;
        long absorbUnaccompaniedMinorRerouteAmountRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorRerouteAmount("sector", 659L, 2399L);
        score += absorbUnaccompaniedMinorRerouteAmountRes;
        boolean checkWindowUnaccompaniedMinorRes = VTSUnaccompaniedMinor.checkWindowUnaccompaniedMinor(360L, 2565L, 2746L);
        if (checkWindowUnaccompaniedMinorRes) score += 8L;
        long penaltyUnaccompaniedMinorDelayRes = VTSUnaccompaniedMinor.penaltyUnaccompaniedMinorDelay(500L, 280L);
        score += penaltyUnaccompaniedMinorDelayRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfUnaccompaniedMinorDispatchRes = VTSUnaccompaniedMinorJob.spreadOfUnaccompaniedMinorDispatch(new ArrayList<>(List.of(13L, 27L, 68L, 84L, 8L)));
        score += spreadOfUnaccompaniedMinorDispatchRes;
        long tallyUnaccompaniedMinorTailRateRes = VTSUnaccompaniedMinor.tallyUnaccompaniedMinorTailRate(2508L);
        score += tallyUnaccompaniedMinorTailRateRes;
        boolean canProcessUnaccompaniedMinorRes = VTSUnaccompaniedMinor.canProcessUnaccompaniedMinor(units * 5L + 16L, units * 6L + 38L, units * 1L + 31L);
        if (canProcessUnaccompaniedMinorRes) score += 9L;
        long locateUnaccompaniedMinorTwinRes = VTSUnaccompaniedMinor.locateUnaccompaniedMinorTwin(new ArrayList<>(List.of(units * 9L + 8L, units * 5L + 37L, units * 2L + 1L, units * 2L + 9L)), units * 3L + 22L, units * 7L + 32L);
        score += locateUnaccompaniedMinorTwinRes;
        String encodeUnaccompaniedMinorTailRes = VTSUnaccompaniedMinorAdapter.encodeUnaccompaniedMinorTail(units * 2L + 19L);
        notes = notes + (";" + encodeUnaccompaniedMinorTailRes);
        long sampledSumUnaccompaniedMinorFuelRes = VTSUnaccompaniedMinorJob.sampledSumUnaccompaniedMinorFuel(new ArrayList<>(List.of(units * 4L + 20L, units * 8L + 8L, units * 6L + 30L, units * 3L + 24L)));
        score += sampledSumUnaccompaniedMinorFuelRes;
        boolean vetUnaccompaniedMinorTowOkRes = VTSUnaccompaniedMinorValidator.vetUnaccompaniedMinorTowOk(units * 7L + 13L, units * 7L + 37L);
        if (vetUnaccompaniedMinorTowOkRes) score += 8L;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesUnaccompaniedMinorRes = VTSUnaccompaniedMinor.countSwitchesUnaccompaniedMinor(new ArrayList<>(List.of(units * 8L + 5L, units * 3L + 28L, units * 7L + 17L)));
        score += countSwitchesUnaccompaniedMinorRes;
        String rateUnaccompaniedMinorUpliftMemberRes = VTSUnaccompaniedMinorPolicy.rateUnaccompaniedMinorUpliftMember(1430L, 960L, true);
        notes = notes + ("/" + rateUnaccompaniedMinorUpliftMemberRes);
        List<Long> chunkByLoadUnaccompaniedMinorSlotRes = VTSUnaccompaniedMinorJob.chunkByLoadUnaccompaniedMinorSlot(new ArrayList<>(List.of(89L, 42L, 67L, 54L, 63L)), 740L);
        score += chunkByLoadUnaccompaniedMinorSlotRes.size();
        String windowForUnaccompaniedMinorRes = VTSUnaccompaniedMinor.windowForUnaccompaniedMinor(1405L, 5L);
        notes = notes + (";" + windowForUnaccompaniedMinorRes);
        long inspectUnaccompaniedMinorMealErrorsRes = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorMealErrors(units * 9L + 8L, units * 6L + 12L);
        score += inspectUnaccompaniedMinorMealErrorsRes;
        String decideUnaccompaniedMinorCabinRes = VTSUnaccompaniedMinorPolicy.decideUnaccompaniedMinorCabin(760L, 2349L, 1917L);
        notes = notes + ("/" + decideUnaccompaniedMinorCabinRes);
        String negotiateUnaccompaniedMinorTowRes = VTSUnaccompaniedMinorAdapter.negotiateUnaccompaniedMinorTow(1055L, "FUEL");
        notes = notes + ("," + negotiateUnaccompaniedMinorTowRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateUnaccompaniedMinorMileageRes = VTSUnaccompaniedMinorAdapter.negotiateUnaccompaniedMinorMileage(767L, "INCARE");
        notes = notes + ("/" + negotiateUnaccompaniedMinorMileageRes);
        String exportUnaccompaniedMinorMileageRes = VTSUnaccompaniedMinorMapper.exportUnaccompaniedMinorMileage("B2", units * 5L + 9L, units * 4L + 32L);
        notes = notes + ("|" + exportUnaccompaniedMinorMileageRes);
        long envelopeSumUnaccompaniedMinorCouponRes = VTSUnaccompaniedMinorAdapter.envelopeSumUnaccompaniedMinorCoupon(new ArrayList<>(List.of(units * 6L + 24L, units * 3L + 12L, units * 9L + 26L, units * 2L + 32L, units * 9L + 17L)));
        score += envelopeSumUnaccompaniedMinorCouponRes;
        String stampUnaccompaniedMinorPalletRes = VTSUnaccompaniedMinorAuditHook.stampUnaccompaniedMinorPallet(caseId + "-b", caseId + "-b", units * 7L + 20L, units * 1L + 24L);
        notes = notes + ("," + stampUnaccompaniedMinorPalletRes);
        String rateUnaccompaniedMinorConnectMemberRes = VTSUnaccompaniedMinorPolicy.rateUnaccompaniedMinorConnectMember(units * 2L + 13L, units * 5L + 35L, (units % 2L) == 0L);
        notes = notes + (";" + rateUnaccompaniedMinorConnectMemberRes);
        long trendUnaccompaniedMinorOutlookRes = VTSUnaccompaniedMinor.trendUnaccompaniedMinorOutlook(new ArrayList<>(List.of(32L, 65L, 53L)), 2402L);
        score += trendUnaccompaniedMinorOutlookRes;
        long bandIndexUnaccompaniedMinorRes = VTSUnaccompaniedMinor.bandIndexUnaccompaniedMinor(1406L, new ArrayList<>(List.of(71L, 75L, 48L, 9L)));
        score += bandIndexUnaccompaniedMinorRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreUnaccompaniedMinorRes = VTSUnaccompaniedMinor.scoreUnaccompaniedMinor(1633L, 823L, 2081L, false);
        score += scoreUnaccompaniedMinorRes;
        String exportUnaccompaniedMinorUpgradeRes = VTSUnaccompaniedMinorMapper.exportUnaccompaniedMinorUpgrade(units * 7L + 1L, units * 7L + 9L);
        notes = notes + ("," + exportUnaccompaniedMinorUpgradeRes);
        long collapseRepeatsUnaccompaniedMinorPaxRes = VTSUnaccompaniedMinorJob.collapseRepeatsUnaccompaniedMinorPax(new ArrayList<>(List.of(units * 6L + 23L, units * 5L + 11L, units * 5L + 31L)));
        score += collapseRepeatsUnaccompaniedMinorPaxRes;
        List<Long> chunkByLoadUnaccompaniedMinorDeiceRes = VTSUnaccompaniedMinorJob.chunkByLoadUnaccompaniedMinorDeice(new ArrayList<>(List.of(units * 5L + 12L, units * 9L + 34L, units * 7L + 33L, units * 7L + 22L, units * 5L + 13L)), units * 5L + 36L);
        score += chunkByLoadUnaccompaniedMinorDeiceRes.size();
        String routeUnaccompaniedMinorPushbackTreeRes = VTSUnaccompaniedMinorPolicy.routeUnaccompaniedMinorPushbackTree(2135L, 535L, 2329L);
        notes = notes + ("|" + routeUnaccompaniedMinorPushbackTreeRes);
        String wrapUnaccompaniedMinorHangarRes = VTSUnaccompaniedMinorAdapter.wrapUnaccompaniedMinorHangar("KIOSK", units * 8L + 19L);
        notes = notes + ("," + wrapUnaccompaniedMinorHangarRes);
        String screenUnaccompaniedMinorRerouteVerdictRes = VTSUnaccompaniedMinorValidator.screenUnaccompaniedMinorRerouteVerdict(units * 2L + 16L, units * 6L + 23L);
        notes = notes + ("|" + screenUnaccompaniedMinorRerouteVerdictRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityUnaccompaniedMinorCouponRes = VTSUnaccompaniedMinorAuditHook.severityUnaccompaniedMinorCoupon(caseId + "-a", units * 6L + 23L, units * 2L + 24L);
        notes = notes + ("|" + severityUnaccompaniedMinorCouponRes);
        String digestUnaccompaniedMinorBeltRes = VTSUnaccompaniedMinorMapper.digestUnaccompaniedMinorBelt(units * 2L + 1L, units * 3L + 3L, "");
        notes = notes + ("," + digestUnaccompaniedMinorBeltRes);
        long pointsLoadingUnaccompaniedMinorRes = VTSUnaccompaniedMinor.pointsLoadingUnaccompaniedMinor(units * 7L + 17L, units * 9L + 16L);
        score += pointsLoadingUnaccompaniedMinorRes;
        String rateUnaccompaniedMinorCabinScoreRes = VTSUnaccompaniedMinorPolicy.rateUnaccompaniedMinorCabinScore(2180L, 1850L, 425L);
        notes = notes + ("/" + rateUnaccompaniedMinorCabinScoreRes);
        long overflowCostUnaccompaniedMinorRes = VTSUnaccompaniedMinor.overflowCostUnaccompaniedMinor(2745L, 1649L);
        score += overflowCostUnaccompaniedMinorRes;
        long collapseRepeatsUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorJob.collapseRepeatsUnaccompaniedMinorGate(new ArrayList<>(List.of(units * 5L + 6L, units * 9L + 31L, units * 1L + 6L, units * 6L + 26L, units * 3L + 29L)));
        score += collapseRepeatsUnaccompaniedMinorGateRes;
        long trimmedAverageUnaccompaniedMinorRes = VTSUnaccompaniedMinor.trimmedAverageUnaccompaniedMinor(new ArrayList<>(List.of(65L, 70L, 19L, 57L, 49L)), new ArrayList<>(List.of(57L, 56L, 6L, 17L, 3L)));
        score += trimmedAverageUnaccompaniedMinorRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeUnaccompaniedMinorTowRes = VTSUnaccompaniedMinorAdapter.decodeUnaccompaniedMinorTow("CONNECT");
        score += decodeUnaccompaniedMinorTowRes;
        long handleUnaccompaniedMinorPalletAmountRes = VTSUnaccompaniedMinorHandler.handleUnaccompaniedMinorPalletAmount("handover", units * 7L + 34L, units * 3L + 19L);
        score += handleUnaccompaniedMinorPalletAmountRes;
        double crewDutyHoursUnaccompaniedMinorRadarRes = VTSUnaccompaniedMinorCalc.crewDutyHoursUnaccompaniedMinorRadar((double) units * 3.42 + 22.1, (double) units * 3.37 + 7.2, (double) units * 2.13 + 14.9);
        score += (long) crewDutyHoursUnaccompaniedMinorRadarRes;
        long batchCountUnaccompaniedMinorLoungeRes = VTSUnaccompaniedMinorJob.batchCountUnaccompaniedMinorLounge(new ArrayList<>(List.of(38L, 90L, 36L, 24L, 44L)), 2887L);
        score += batchCountUnaccompaniedMinorLoungeRes;
        double reserveFuelKgUnaccompaniedMinorManifestRes = VTSUnaccompaniedMinorCalc.reserveFuelKgUnaccompaniedMinorManifest((double) units * 2.79 + 4.8, (double) units * 2.33 + 18.8, (double) units * 3.31 + 11.2);
        score += (long) reserveFuelKgUnaccompaniedMinorManifestRes;
        double takeoffMassKgUnaccompaniedMinorHoldRes = VTSUnaccompaniedMinorCalc.takeoffMassKgUnaccompaniedMinorHold((double) units * 1.35 + 19.2, (double) units * 0.5 + 6.5, (double) units * 3.31 + 9.7, (double) units * 3.25 + 21.9);
        score += (long) takeoffMassKgUnaccompaniedMinorHoldRes;
        long checkUnaccompaniedMinorDispatchMaskRes = VTSUnaccompaniedMinorValidator.checkUnaccompaniedMinorDispatchMask(units * 5L + 19L, units * 7L + 36L);
        score += checkUnaccompaniedMinorDispatchMaskRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumUnaccompaniedMinorSectorRes = VTSUnaccompaniedMinorAdapter.envelopeSumUnaccompaniedMinorSector(new ArrayList<>(List.of(units * 8L + 12L, units * 6L + 6L, units * 1L + 22L, units * 7L + 11L)));
        score += envelopeSumUnaccompaniedMinorSectorRes;
        boolean isDueUnaccompaniedMinorPushbackRes = VTSUnaccompaniedMinorSchedule.isDueUnaccompaniedMinorPushback(units * 5L + 34L, units * 7L + 34L, units * 2L + 24L);
        if (isDueUnaccompaniedMinorPushbackRes) score += 4L;
        long longestStreakUnaccompaniedMinorMealRes = VTSUnaccompaniedMinorJob.longestStreakUnaccompaniedMinorMeal(new ArrayList<>(List.of(units * 1L + 1L, units * 6L + 36L, units * 8L + 20L, units * 9L + 27L)), units * 4L + 26L);
        score += longestStreakUnaccompaniedMinorMealRes;
        String respondUnaccompaniedMinorLoadRes = VTSUnaccompaniedMinorHandler.respondUnaccompaniedMinorLoad("mileage", units * 2L + 20L);
        notes = notes + ("," + respondUnaccompaniedMinorLoadRes);
        long backoffUnaccompaniedMinorRes = VTSUnaccompaniedMinor.backoffUnaccompaniedMinor(units * 4L + 34L, units * 6L + 16L, units * 4L + 26L);
        score += backoffUnaccompaniedMinorRes;
        long cappedAverageUnaccompaniedMinorRes = VTSUnaccompaniedMinor.cappedAverageUnaccompaniedMinor(new ArrayList<>(List.of(21L, 7L, 15L, 19L, 43L)), new ArrayList<>(List.of(4L, 65L, 90L, 82L, 8L)));
        score += cappedAverageUnaccompaniedMinorRes;
        long steadyBandUnaccompaniedMinorRes = VTSUnaccompaniedMinor.steadyBandUnaccompaniedMinor(209L, 1866L);
        score += steadyBandUnaccompaniedMinorRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeUnaccompaniedMinorFuelRes = VTSUnaccompaniedMinorAdapter.encodeUnaccompaniedMinorFuel(529L);
        notes = notes + (";" + encodeUnaccompaniedMinorFuelRes);
        String digestUnaccompaniedMinorStandRes = VTSUnaccompaniedMinorMapper.digestUnaccompaniedMinorStand(units * 3L + 5L, "", units * 6L + 10L);
        notes = notes + ("/" + digestUnaccompaniedMinorStandRes);
        double crewDutyHoursUnaccompaniedMinorConnectRes = VTSUnaccompaniedMinorCalc.crewDutyHoursUnaccompaniedMinorConnect((double) units * 2.15 + 14.3, (double) units * 1.63 + 6.1, (double) units * 2.62 + 13.6);
        score += (long) crewDutyHoursUnaccompaniedMinorConnectRes;
        long freeUnitUnaccompaniedMinorRes = VTSUnaccompaniedMinor.freeUnitUnaccompaniedMinor(940L, 2102L);
        score += freeUnitUnaccompaniedMinorRes;
        long validateUnaccompaniedMinorDispatchErrorsRes = VTSUnaccompaniedMinorValidator.validateUnaccompaniedMinorDispatchErrors(588L, 2968L);
        score += validateUnaccompaniedMinorDispatchErrorsRes;
        boolean isDueUnaccompaniedMinorConnectRes = VTSUnaccompaniedMinorSchedule.isDueUnaccompaniedMinorConnect(units * 7L + 29L, units * 7L + 29L, units * 5L + 13L);
        if (isDueUnaccompaniedMinorConnectRes) score += 7L;
        long batchCountUnaccompaniedMinorMileageRes = VTSUnaccompaniedMinorJob.batchCountUnaccompaniedMinorMileage(new ArrayList<>(List.of(36L, 12L, 12L)), 1101L);
        score += batchCountUnaccompaniedMinorMileageRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbUnaccompaniedMinorLoungeAmountRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorLoungeAmount("cancel", 123L, 1542L);
        score += absorbUnaccompaniedMinorLoungeAmountRes;
        long batchCountUnaccompaniedMinorBoardingRes = VTSUnaccompaniedMinorJob.batchCountUnaccompaniedMinorBoarding(new ArrayList<>(List.of(65L, 64L, 73L, 57L)), 624L);
        score += batchCountUnaccompaniedMinorBoardingRes;
        long longestStreakUnaccompaniedMinorDispatchRes = VTSUnaccompaniedMinorJob.longestStreakUnaccompaniedMinorDispatch(new ArrayList<>(List.of(30L, 54L, 45L, 67L, 18L)), 2341L);
        score += longestStreakUnaccompaniedMinorDispatchRes;
        long steppedPenaltyUnaccompaniedMinorRes = VTSUnaccompaniedMinor.steppedPenaltyUnaccompaniedMinor(1124L, 2073L);
        score += steppedPenaltyUnaccompaniedMinorRes;
        long runningBalanceUnaccompaniedMinorConnectRes = VTSUnaccompaniedMinorJob.runningBalanceUnaccompaniedMinorConnect(new ArrayList<>(List.of(units * 9L + 10L, units * 7L + 40L, units * 7L + 37L, units * 3L + 34L, units * 5L + 17L)), units * 9L + 21L);
        score += runningBalanceUnaccompaniedMinorConnectRes;
        long smoothUnaccompaniedMinorDemandRes = VTSUnaccompaniedMinor.smoothUnaccompaniedMinorDemand(new ArrayList<>(List.of(72L, 70L, 36L, 32L)));
        score += smoothUnaccompaniedMinorDemandRes;
        String judgeUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorPolicy.judgeUnaccompaniedMinorRamp(units * 9L + 14L, units * 2L + 15L, units * 9L + 25L);
        notes = notes + (";" + judgeUnaccompaniedMinorRampRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueUnaccompaniedMinorFareRes = VTSUnaccompaniedMinorSchedule.isDueUnaccompaniedMinorFare(2939L, 1965L, 699L);
        if (isDueUnaccompaniedMinorFareRes) score += 6L;
        String wrapUnaccompaniedMinorUpgradeRes = VTSUnaccompaniedMinorAdapter.wrapUnaccompaniedMinorUpgrade("DELIVERED", units * 8L + 40L);
        notes = notes + ("," + wrapUnaccompaniedMinorUpgradeRes);
        String auditUnaccompaniedMinorLoungeRes = VTSUnaccompaniedMinorAuditHook.auditUnaccompaniedMinorLounge(caseId + "-b", caseId + "-b", units * 5L + 17L, units * 1L + 1L);
        notes = notes + ("|" + auditUnaccompaniedMinorLoungeRes);
        String judgeUnaccompaniedMinorDispatchLadderRes = VTSUnaccompaniedMinorPolicy.judgeUnaccompaniedMinorDispatchLadder(2464L, 1790L);
        notes = notes + ("|" + judgeUnaccompaniedMinorDispatchLadderRes);
        long delayUnaccompaniedMinorRetryRes = VTSUnaccompaniedMinor.delayUnaccompaniedMinorRetry(1986L, 630L, 1297L);
        score += delayUnaccompaniedMinorRetryRes;
        String gradeUnaccompaniedMinorLoadMemberRes = VTSUnaccompaniedMinorPolicy.gradeUnaccompaniedMinorLoadMember(units * 4L + 34L, units * 5L + 24L, (units % 2L) == 1L);
        notes = notes + ("," + gradeUnaccompaniedMinorLoadMemberRes);
        String inspectUnaccompaniedMinorCabinNotesRes = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorCabinNotes(332L, 12L);
        notes = notes + ("," + inspectUnaccompaniedMinorCabinNotesRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinUnaccompaniedMinorBagRes = VTSUnaccompaniedMinorCalc.turnBufferMinUnaccompaniedMinorBag((double) units * 3.22 + 10.8, (double) units * 1.53 + 24.4, (double) units * 1.59 + 20.6, (double) units * 0.54 + 7.9);
        score += (long) turnBufferMinUnaccompaniedMinorBagRes;
        double yieldPerMileUnaccompaniedMinorCabinRes = VTSUnaccompaniedMinorCalc.yieldPerMileUnaccompaniedMinorCabin((double) units * 1.48 + 15.6, (double) units * 2.12 + 5.8);
        score += (long) yieldPerMileUnaccompaniedMinorCabinRes;
        String decideUnaccompaniedMinorRadarMemberRes = VTSUnaccompaniedMinorPolicy.decideUnaccompaniedMinorRadarMember(units * 1L + 3L, units * 3L + 39L, (units % 2L) == 1L);
        notes = notes + ("," + decideUnaccompaniedMinorRadarMemberRes);
        String routeUnaccompaniedMinorTowRes = VTSUnaccompaniedMinorPolicy.routeUnaccompaniedMinorTow(1389L, 1195L, 550L);
        notes = notes + ("|" + routeUnaccompaniedMinorTowRes);
        long runningBalanceUnaccompaniedMinorCrewRes = VTSUnaccompaniedMinorJob.runningBalanceUnaccompaniedMinorCrew(new ArrayList<>(List.of(units * 9L + 6L, units * 2L + 15L, units * 4L + 28L, units * 9L + 8L)), units * 2L + 22L);
        score += runningBalanceUnaccompaniedMinorCrewRes;
        String stampUnaccompaniedMinorCabinRes = VTSUnaccompaniedMinorAuditHook.stampUnaccompaniedMinorCabin("agent", "ops", 2687L, 1102L);
        notes = notes + ("/" + stampUnaccompaniedMinorCabinRes);
        String encodeUnaccompaniedMinorWeatherRes = VTSUnaccompaniedMinorAdapter.encodeUnaccompaniedMinorWeather(102L);
        notes = notes + ("|" + encodeUnaccompaniedMinorWeatherRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorMapper.summaryUnaccompaniedMinorRamp("", units * 3L + 16L);
        notes = notes + ("/" + summaryUnaccompaniedMinorRampRes);
        String classifyUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorPolicy.classifyUnaccompaniedMinorGate(units * 2L + 37L, units * 9L + 18L, units * 3L + 1L);
        notes = notes + ("/" + classifyUnaccompaniedMinorGateRes);
        long screenUnaccompaniedMinorMileageErrorsRes = VTSUnaccompaniedMinorValidator.screenUnaccompaniedMinorMileageErrors(2990L, 2295L);
        score += screenUnaccompaniedMinorMileageErrorsRes;
        long decodeUnaccompaniedMinorFuelRes = VTSUnaccompaniedMinorAdapter.decodeUnaccompaniedMinorFuel("PUSHBACK");
        score += decodeUnaccompaniedMinorFuelRes;
        boolean enforceUnaccompaniedMinorLimitRes = VTSUnaccompaniedMinor.enforceUnaccompaniedMinorLimit(5.4, 90.6, 37.4);
        if (enforceUnaccompaniedMinorLimitRes) score += 4L;
        boolean isDuplicateUnaccompaniedMinorRes = VTSUnaccompaniedMinor.isDuplicateUnaccompaniedMinor(new ArrayList<>(List.of(89L, 40L, 36L, 4L, 79L)), 2745L, 610L);
        if (isDuplicateUnaccompaniedMinorRes) score += 3L;
        double reserveFuelKgUnaccompaniedMinorCabinRes = VTSUnaccompaniedMinorCalc.reserveFuelKgUnaccompaniedMinorCabin((double) units * 3.61 + 28.9, (double) units * 2.73 + 16.1, (double) units * 3.21 + 13.2);
        score += (long) reserveFuelKgUnaccompaniedMinorCabinRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceUnaccompaniedMinorRes = VTSUnaccompaniedMinor.stateOfServiceUnaccompaniedMinor(units * 9L + 11L, units * 3L + 37L);
        notes = notes + ("/" + stateOfServiceUnaccompaniedMinorRes);
        long absorbUnaccompaniedMinorRampAmountRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorRampAmount("unknown", 2782L, 1906L);
        score += absorbUnaccompaniedMinorRampAmountRes;
        double ancillaryShareUnaccompaniedMinorCargoRes = VTSUnaccompaniedMinorCalc.ancillaryShareUnaccompaniedMinorCargo((double) units * 3.54 + 27.6, (double) units * 0.61 + 26.9);
        score += (long) ancillaryShareUnaccompaniedMinorCargoRes;
        String viewUnaccompaniedMinorLoadRes = VTSUnaccompaniedMinorMapper.viewUnaccompaniedMinorLoad(units * 2L + 19L, units * 9L + 27L, "B2");
        notes = notes + ("|" + viewUnaccompaniedMinorLoadRes);
        long batchCountUnaccompaniedMinorBeltRes = VTSUnaccompaniedMinorJob.batchCountUnaccompaniedMinorBelt(new ArrayList<>(List.of(69L, 32L, 54L, 36L)), 2116L);
        score += batchCountUnaccompaniedMinorBeltRes;
        long decayedUnaccompaniedMinorBalanceRes = VTSUnaccompaniedMinor.decayedUnaccompaniedMinorBalance(2161L, 580L);
        score += decayedUnaccompaniedMinorBalanceRes;
        String labelUnaccompaniedMinorSectorRes = VTSUnaccompaniedMinorMapper.labelUnaccompaniedMinorSector(units * 7L + 18L, units * 2L + 7L, "");
        notes = notes + ("|" + labelUnaccompaniedMinorSectorRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long compoundUnaccompaniedMinorPenaltyRes = VTSUnaccompaniedMinor.compoundUnaccompaniedMinorPenalty(units * 3L + 34L, units * 9L + 20L);
        score += compoundUnaccompaniedMinorPenaltyRes;
        long missedRunsUnaccompaniedMinorApronRes = VTSUnaccompaniedMinorSchedule.missedRunsUnaccompaniedMinorApron(2222L, 563L);
        score += missedRunsUnaccompaniedMinorApronRes;
        String validateUnaccompaniedMinorLoungeNotesRes = VTSUnaccompaniedMinorValidator.validateUnaccompaniedMinorLoungeNotes(units * 2L + 14L, units * 9L + 14L);
        notes = notes + ("|" + validateUnaccompaniedMinorLoungeNotesRes);
        String checkUnaccompaniedMinorHangarNotesRes = VTSUnaccompaniedMinorValidator.checkUnaccompaniedMinorHangarNotes(units * 3L + 12L, units * 7L + 3L);
        notes = notes + ("|" + checkUnaccompaniedMinorHangarNotesRes);
        long collapseRepeatsUnaccompaniedMinorCargoRes = VTSUnaccompaniedMinorJob.collapseRepeatsUnaccompaniedMinorCargo(new ArrayList<>(List.of(48L, 15L, 37L, 70L, 2L)));
        score += collapseRepeatsUnaccompaniedMinorCargoRes;
        String negotiateUnaccompaniedMinorConnectRes = VTSUnaccompaniedMinorAdapter.negotiateUnaccompaniedMinorConnect(1637L, "CARGO");
        notes = notes + ("|" + negotiateUnaccompaniedMinorConnectRes);
        long excessUnaccompaniedMinorCouponRes = VTSUnaccompaniedMinorJob.excessUnaccompaniedMinorCoupon(new ArrayList<>(List.of(31L, 49L, 82L, 66L, 57L)), 555L);
        score += excessUnaccompaniedMinorCouponRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionUnaccompaniedMinorRes = VTSUnaccompaniedMinor.apportionUnaccompaniedMinor(384L, 898L, 2559L);
        score += apportionUnaccompaniedMinorRes;
        double takeoffMassKgUnaccompaniedMinorTowRes = VTSUnaccompaniedMinorCalc.takeoffMassKgUnaccompaniedMinorTow((double) units * 2.48 + 8.9, (double) units * 0.73 + 24.1, (double) units * 3.4 + 3.6, (double) units * 3.37 + 25.7);
        score += (long) takeoffMassKgUnaccompaniedMinorTowRes;
        long approvalForUnaccompaniedMinorRes = VTSUnaccompaniedMinor.approvalForUnaccompaniedMinor(units * 5L + 26L, units * 9L + 3L);
        score += approvalForUnaccompaniedMinorRes;
        String summaryUnaccompaniedMinorBeltRes = VTSUnaccompaniedMinorMapper.summaryUnaccompaniedMinorBelt(units * 5L + 9L, "B2");
        notes = notes + ("/" + summaryUnaccompaniedMinorBeltRes);
        long envelopeSumUnaccompaniedMinorCrewRes = VTSUnaccompaniedMinorAdapter.envelopeSumUnaccompaniedMinorCrew(new ArrayList<>(List.of(units * 5L + 24L, units * 5L + 15L, units * 5L + 32L, units * 6L + 25L)));
        score += envelopeSumUnaccompaniedMinorCrewRes;
        long validateUnaccompaniedMinorWeatherErrorsRes = VTSUnaccompaniedMinorValidator.validateUnaccompaniedMinorWeatherErrors(2217L, 1732L);
        score += validateUnaccompaniedMinorWeatherErrorsRes;
        String slotForUnaccompaniedMinorRes = VTSUnaccompaniedMinor.slotForUnaccompaniedMinor(584L, 1L);
        notes = notes + (";" + slotForUnaccompaniedMinorRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbUnaccompaniedMinorSlotAmountRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorSlotAmount("cancel", 1200L, 2863L);
        score += absorbUnaccompaniedMinorSlotAmountRes;
        String routeUnaccompaniedMinorPaxMemberRes = VTSUnaccompaniedMinorPolicy.routeUnaccompaniedMinorPaxMember(2410L, 2914L, true);
        notes = notes + (";" + routeUnaccompaniedMinorPaxMemberRes);
        double ancillaryShareUnaccompaniedMinorRerouteRes = VTSUnaccompaniedMinorCalc.ancillaryShareUnaccompaniedMinorReroute((double) units * 1.17 + 16.4, (double) units * 3.86 + 28.1);
        score += (long) ancillaryShareUnaccompaniedMinorRerouteRes;
        long excessUnaccompaniedMinorStandRes = VTSUnaccompaniedMinorJob.excessUnaccompaniedMinorStand(new ArrayList<>(List.of(units * 6L + 9L, units * 8L + 15L, units * 3L + 17L, units * 8L + 39L, units * 3L + 12L)), units * 1L + 32L);
        score += excessUnaccompaniedMinorStandRes;
        long respondUnaccompaniedMinorFareWeightRes = VTSUnaccompaniedMinorHandler.respondUnaccompaniedMinorFareWeight("tail", units * 4L + 17L, units * 6L + 14L);
        score += respondUnaccompaniedMinorFareWeightRes;
        long vetUnaccompaniedMinorSectorMaskRes = VTSUnaccompaniedMinorValidator.vetUnaccompaniedMinorSectorMask(units * 7L + 35L, units * 4L + 26L);
        score += vetUnaccompaniedMinorSectorMaskRes;
        String digestUnaccompaniedMinorRadarRes = VTSUnaccompaniedMinorMapper.digestUnaccompaniedMinorRadar(units * 3L + 28L, units * 2L + 3L);
        notes = notes + ("," + digestUnaccompaniedMinorRadarRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestUnaccompaniedMinorApronRes = VTSUnaccompaniedMinorMapper.digestUnaccompaniedMinorApron(units * 7L + 33L, units * 3L + 32L, "");
        notes = notes + ("|" + digestUnaccompaniedMinorApronRes);
        String routeUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorPolicy.routeUnaccompaniedMinorRamp(units * 6L + 1L, units * 5L + 5L, units * 1L + 19L);
        notes = notes + ("|" + routeUnaccompaniedMinorRampRes);
        long nextRunUnaccompaniedMinorMealRes = VTSUnaccompaniedMinorSchedule.nextRunUnaccompaniedMinorMeal(1873L);
        score += nextRunUnaccompaniedMinorMealRes;
        double turnBufferMinUnaccompaniedMinorSectorRes = VTSUnaccompaniedMinorCalc.turnBufferMinUnaccompaniedMinorSector((double) units * 0.84 + 7.6, (double) units * 3.98 + 9.1, (double) units * 1.08 + 23.7, (double) units * 0.89 + 11.8);
        score += (long) turnBufferMinUnaccompaniedMinorSectorRes;
        long reactUnaccompaniedMinorSectorAmountRes = VTSUnaccompaniedMinorHandler.reactUnaccompaniedMinorSectorAmount("unknown", 1328L, 2673L);
        score += reactUnaccompaniedMinorSectorAmountRes;
        String trailUnaccompaniedMinorBagRes = VTSUnaccompaniedMinorAuditHook.trailUnaccompaniedMinorBag(caseId + "-c", caseId + "-c", units * 9L + 13L, units * 6L + 3L);
        notes = notes + ("|" + trailUnaccompaniedMinorBagRes);
        long inspectUnaccompaniedMinorWeatherErrorsRes = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorWeatherErrors(units * 6L + 25L, units * 1L + 36L);
        score += inspectUnaccompaniedMinorWeatherErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorJob.longestStreakUnaccompaniedMinorGate(new ArrayList<>(List.of(units * 9L + 37L, units * 5L + 9L, units * 9L + 23L)), units * 8L + 15L);
        score += longestStreakUnaccompaniedMinorGateRes;
        String judgeUnaccompaniedMinorBlockRes = VTSUnaccompaniedMinorPolicy.judgeUnaccompaniedMinorBlock(units * 4L + 36L, units * 7L + 6L, units * 7L + 10L);
        notes = notes + ("," + judgeUnaccompaniedMinorBlockRes);
        long handleUnaccompaniedMinorLoungeWeightRes = VTSUnaccompaniedMinorHandler.handleUnaccompaniedMinorLoungeWeight("collect", 2710L, 1927L);
        score += handleUnaccompaniedMinorLoungeWeightRes;
        long checkDigitUnaccompaniedMinorRes = VTSUnaccompaniedMinor.checkDigitUnaccompaniedMinor(1648L);
        score += checkDigitUnaccompaniedMinorRes;
        boolean isEligibleUnaccompaniedMinorRes = VTSUnaccompaniedMinor.isEligibleUnaccompaniedMinor(2237L, 232L, 2508L);
        if (isEligibleUnaccompaniedMinorRes) score += 6L;
        String routeUnaccompaniedMinorWeatherRes = VTSUnaccompaniedMinorPolicy.routeUnaccompaniedMinorWeather(1026L, 2066L, 394L);
        notes = notes + ("|" + routeUnaccompaniedMinorWeatherRes);
        double reserveFuelKgUnaccompaniedMinorLoungeRes = VTSUnaccompaniedMinorCalc.reserveFuelKgUnaccompaniedMinorLounge((double) units * 0.95 + 27.4, (double) units * 1.3 + 22.5, (double) units * 2.92 + 16.6);
        score += (long) reserveFuelKgUnaccompaniedMinorLoungeRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long forecastUnaccompaniedMinorRecentRes = VTSUnaccompaniedMinor.forecastUnaccompaniedMinorRecent(new ArrayList<>(List.of(27L, 6L, 50L, 46L)));
        score += forecastUnaccompaniedMinorRecentRes;
        long spreadOfUnaccompaniedMinorBoardingRes = VTSUnaccompaniedMinorJob.spreadOfUnaccompaniedMinorBoarding(new ArrayList<>(List.of(24L, 47L, 28L, 85L)));
        score += spreadOfUnaccompaniedMinorBoardingRes;
        long envelopeSumUnaccompaniedMinorDispatchRes = VTSUnaccompaniedMinorAdapter.envelopeSumUnaccompaniedMinorDispatch(new ArrayList<>(List.of(units * 5L + 19L, units * 2L + 22L, units * 4L + 13L)));
        score += envelopeSumUnaccompaniedMinorDispatchRes;
        long checkUnaccompaniedMinorSlotMaskRes = VTSUnaccompaniedMinorValidator.checkUnaccompaniedMinorSlotMask(1737L, 2123L);
        score += checkUnaccompaniedMinorSlotMaskRes;
        long respondUnaccompaniedMinorFareAmountRes = VTSUnaccompaniedMinorHandler.respondUnaccompaniedMinorFareAmount("cancel", 1745L, 2155L);
        score += respondUnaccompaniedMinorFareAmountRes;
        long inspectUnaccompaniedMinorGalleyErrorsRes = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorGalleyErrors(units * 4L + 5L, units * 4L + 3L);
        score += inspectUnaccompaniedMinorGalleyErrorsRes;
        long escalateUnaccompaniedMinorRes = VTSUnaccompaniedMinor.escalateUnaccompaniedMinor(units * 6L + 20L, units * 1L + 19L);
        score += escalateUnaccompaniedMinorRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointUnaccompaniedMinorGateRes = VTSUnaccompaniedMinorAuditHook.checkpointUnaccompaniedMinorGate("desk", 936L);
        notes = notes + ("," + checkpointUnaccompaniedMinorGateRes);
        boolean isDueUnaccompaniedMinorWeatherRes = VTSUnaccompaniedMinorSchedule.isDueUnaccompaniedMinorWeather(units * 3L + 16L, units * 4L + 27L, units * 4L + 19L);
        if (isDueUnaccompaniedMinorWeatherRes) score += 9L;
        long fairShareUnaccompaniedMinorRes = VTSUnaccompaniedMinor.fairShareUnaccompaniedMinor(181L, 819L);
        score += fairShareUnaccompaniedMinorRes;
        String windowNowUnaccompaniedMinorFuelRes = VTSUnaccompaniedMinorSchedule.windowNowUnaccompaniedMinorFuel(1376L, 1657L);
        notes = notes + ("/" + windowNowUnaccompaniedMinorFuelRes);
        long spreadOfUnaccompaniedMinorLoadRes = VTSUnaccompaniedMinorJob.spreadOfUnaccompaniedMinorLoad(new ArrayList<>(List.of(units * 8L + 17L, units * 4L + 28L, units * 6L + 14L, units * 4L + 29L)));
        score += spreadOfUnaccompaniedMinorLoadRes;
        double takeoffMassKgUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorCalc.takeoffMassKgUnaccompaniedMinorRamp((double) units * 3.41 + 2.8, (double) units * 1.95 + 9.7, (double) units * 0.79 + 1.8, (double) units * 1.75 + 4.3);
        score += (long) takeoffMassKgUnaccompaniedMinorRampRes;
        boolean absorbUnaccompaniedMinorLoungeAcceptsRes = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorLoungeAccepts("handover", units * 3L + 35L, units * 3L + 34L);
        if (absorbUnaccompaniedMinorLoungeAcceptsRes) score += 9L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorMapper.viewUnaccompaniedMinorRamp("A1", units * 7L + 26L);
        notes = notes + ("," + viewUnaccompaniedMinorRampRes);
        long grantUnaccompaniedMinorWithinRes = VTSUnaccompaniedMinor.grantUnaccompaniedMinorWithin(1512L, 1010L, 1114L);
        score += grantUnaccompaniedMinorWithinRes;
        String hysteresisUnaccompaniedMinorRes = VTSUnaccompaniedMinor.hysteresisUnaccompaniedMinor(218L, "batch");
        notes = notes + ("," + hysteresisUnaccompaniedMinorRes);
        boolean vetUnaccompaniedMinorMealRes = VTSUnaccompaniedMinorValidator.vetUnaccompaniedMinorMeal(775L, 1799L);
        if (vetUnaccompaniedMinorMealRes) score += 1L;
        double loadFactorPctUnaccompaniedMinorUpliftRes = VTSUnaccompaniedMinorCalc.loadFactorPctUnaccompaniedMinorUplift((double) units * 1.73 + 8.4, (double) units * 3.27 + 23.0);
        score += (long) loadFactorPctUnaccompaniedMinorUpliftRes;
        boolean reactUnaccompaniedMinorPaxAcceptsRes = VTSUnaccompaniedMinorHandler.reactUnaccompaniedMinorPaxAccepts("unknown", 2786L, 974L);
        if (reactUnaccompaniedMinorPaxAcceptsRes) score += 6L;
        String stampUnaccompaniedMinorDeiceRes = VTSUnaccompaniedMinorAuditHook.stampUnaccompaniedMinorDeice("agent", "batch", 1249L, 171L);
        notes = notes + (";" + stampUnaccompaniedMinorDeiceRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // UnaccompaniedMinor review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctUnaccompaniedMinorRampRes = VTSUnaccompaniedMinorCalc.loadFactorPctUnaccompaniedMinorRamp((double) units * 1.66 + 14.9, (double) units * 3.48 + 23.4);
        score += (long) loadFactorPctUnaccompaniedMinorRampRes;
        long weighUnaccompaniedMinorAgingRes = VTSUnaccompaniedMinor.weighUnaccompaniedMinorAging(units * 4L + 29L, units * 2L + 20L);
        score += weighUnaccompaniedMinorAgingRes;
        long priceUnaccompaniedMinorSlotWeightRes = VTSUnaccompaniedMinor.priceUnaccompaniedMinorSlotWeight(units * 3L + 1L);
        score += priceUnaccompaniedMinorSlotWeightRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewUnaccompaniedMinor(String caseId, long units) {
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
