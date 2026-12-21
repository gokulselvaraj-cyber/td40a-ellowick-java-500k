package com.vantersea.loungecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterUnaccompaniedMinor: runs every rule and layer of the entity in steps. */
public final class VTSCharterUnaccompaniedMinorReview {
    private VTSCharterUnaccompaniedMinorReview() {}

    // CharterUnaccompaniedMinor review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterUnaccompaniedMinorGateRes = VTSCharterUnaccompaniedMinorJob.longestStreakCharterUnaccompaniedMinorGate(new ArrayList<>(List.of(units * 7L + 2L, units * 8L + 10L, units * 5L + 6L)), units * 4L + 22L);
        score += longestStreakCharterUnaccompaniedMinorGateRes;
        double reserveFuelKgCharterUnaccompaniedMinorMileageRes = VTSCharterUnaccompaniedMinorCalc.reserveFuelKgCharterUnaccompaniedMinorMileage((double) units * 2.25 + 17.4, (double) units * 3.68 + 27.2, (double) units * 1.93 + 28.1);
        score += (long) reserveFuelKgCharterUnaccompaniedMinorMileageRes;
        double yieldPerMileCharterUnaccompaniedMinorCargoRes = VTSCharterUnaccompaniedMinorCalc.yieldPerMileCharterUnaccompaniedMinorCargo((double) units * 0.77 + 5.7, (double) units * 2.13 + 22.9);
        score += (long) yieldPerMileCharterUnaccompaniedMinorCargoRes;
        String respondCharterUnaccompaniedMinorConnectStrictRes = VTSCharterUnaccompaniedMinorHandler.respondCharterUnaccompaniedMinorConnectStrict("cancel", 2776L, 12L);
        notes = notes + (";" + respondCharterUnaccompaniedMinorConnectStrictRes);
        boolean absorbCharterUnaccompaniedMinorPaxAcceptsRes = VTSCharterUnaccompaniedMinorHandler.absorbCharterUnaccompaniedMinorPaxAccepts("block", 2188L, 1119L);
        if (absorbCharterUnaccompaniedMinorPaxAcceptsRes) score += 7L;
        boolean checkCharterUnaccompaniedMinorManifestRes = VTSCharterUnaccompaniedMinorValidator.checkCharterUnaccompaniedMinorManifest(1525L, 1787L);
        if (checkCharterUnaccompaniedMinorManifestRes) score += 5L;
        boolean isDueCharterUnaccompaniedMinorBagRes = VTSCharterUnaccompaniedMinorSchedule.isDueCharterUnaccompaniedMinorBag(units * 5L + 4L, units * 5L + 32L, units * 7L + 13L);
        if (isDueCharterUnaccompaniedMinorBagRes) score += 9L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterUnaccompaniedMinorPaxRes = VTSCharterUnaccompaniedMinorMapper.digestCharterUnaccompaniedMinorPax(units * 6L + 37L, units * 8L + 20L);
        notes = notes + ("|" + digestCharterUnaccompaniedMinorPaxRes);
        long envelopeSumCharterUnaccompaniedMinorCargoRes = VTSCharterUnaccompaniedMinorAdapter.envelopeSumCharterUnaccompaniedMinorCargo(new ArrayList<>(List.of(70L, 66L, 16L)));
        score += envelopeSumCharterUnaccompaniedMinorCargoRes;
        boolean checkCharterUnaccompaniedMinorTurnOkRes = VTSCharterUnaccompaniedMinorValidator.checkCharterUnaccompaniedMinorTurnOk(1731L, 95L);
        if (checkCharterUnaccompaniedMinorTurnOkRes) score += 7L;
        List<Long> tallyBandsCharterUnaccompaniedMinorPaxRes = VTSCharterUnaccompaniedMinorJob.tallyBandsCharterUnaccompaniedMinorPax(new ArrayList<>(List.of(units * 8L + 35L, units * 8L + 2L, units * 1L + 13L, units * 1L + 17L, units * 3L + 4L)));
        score += tallyBandsCharterUnaccompaniedMinorPaxRes.size();
        long spreadOfCharterUnaccompaniedMinorKioskRes = VTSCharterUnaccompaniedMinorJob.spreadOfCharterUnaccompaniedMinorKiosk(new ArrayList<>(List.of(units * 2L + 34L, units * 2L + 15L, units * 2L + 15L, units * 4L + 35L)));
        score += spreadOfCharterUnaccompaniedMinorKioskRes;
        String viewCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorMapper.viewCharterUnaccompaniedMinorTaxi(units * 4L + 25L, "", units * 5L + 16L);
        notes = notes + ("/" + viewCharterUnaccompaniedMinorTaxiRes);
        long sampledSumCharterUnaccompaniedMinorCargoRes = VTSCharterUnaccompaniedMinorJob.sampledSumCharterUnaccompaniedMinorCargo(new ArrayList<>(List.of(units * 6L + 24L, units * 7L + 16L, units * 8L + 6L, units * 7L + 26L)));
        score += sampledSumCharterUnaccompaniedMinorCargoRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> apportionCharterUnaccompaniedMinorLinesRes = VTSCharterUnaccompaniedMinor.apportionCharterUnaccompaniedMinorLines(2356L, new ArrayList<>(List.of(7L, 52L, 4L, 50L, 46L)));
        score += apportionCharterUnaccompaniedMinorLinesRes.size();
        boolean isEligibleCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.isEligibleCharterUnaccompaniedMinor(522L, 750L, 1077L);
        if (isEligibleCharterUnaccompaniedMinorRes) score += 8L;
        long missedRunsCharterUnaccompaniedMinorBoardingRes = VTSCharterUnaccompaniedMinorSchedule.missedRunsCharterUnaccompaniedMinorBoarding(2595L, 1751L);
        score += missedRunsCharterUnaccompaniedMinorBoardingRes;
        String wrapCharterUnaccompaniedMinorBlockRes = VTSCharterUnaccompaniedMinorAdapter.wrapCharterUnaccompaniedMinorBlock("TAXI", 2632L);
        notes = notes + ("|" + wrapCharterUnaccompaniedMinorBlockRes);
        long weighCharterUnaccompaniedMinorPriorityRes = VTSCharterUnaccompaniedMinor.weighCharterUnaccompaniedMinorPriority(2203L, 2242L, 2631L, false);
        score += weighCharterUnaccompaniedMinorPriorityRes;
        String digestCharterUnaccompaniedMinorRerouteRes = VTSCharterUnaccompaniedMinorMapper.digestCharterUnaccompaniedMinorReroute(units * 4L + 27L, "B2", units * 5L + 18L);
        notes = notes + ("|" + digestCharterUnaccompaniedMinorRerouteRes);
        String encodeCharterUnaccompaniedMinorSlotRes = VTSCharterUnaccompaniedMinorAdapter.encodeCharterUnaccompaniedMinorSlot(units * 9L + 15L);
        notes = notes + ("," + encodeCharterUnaccompaniedMinorSlotRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.isDuplicateCharterUnaccompaniedMinor(new ArrayList<>(List.of(units * 7L + 12L, units * 2L + 3L, units * 6L + 26L, units * 2L + 3L)), units * 5L + 25L, units * 9L + 28L);
        if (isDuplicateCharterUnaccompaniedMinorRes) score += 7L;
        double takeoffMassKgCharterUnaccompaniedMinorRampRes = VTSCharterUnaccompaniedMinorCalc.takeoffMassKgCharterUnaccompaniedMinorRamp((double) units * 1.0 + 5.4, (double) units * 1.41 + 10.2, (double) units * 1.55 + 12.3, (double) units * 1.03 + 20.1);
        score += (long) takeoffMassKgCharterUnaccompaniedMinorRampRes;
        String auditCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorAuditHook.auditCharterUnaccompaniedMinorTaxi("ops", "ops", 122L, 753L);
        notes = notes + (";" + auditCharterUnaccompaniedMinorTaxiRes);
        double tripFuelKgCharterUnaccompaniedMinorRerouteRes = VTSCharterUnaccompaniedMinorCalc.tripFuelKgCharterUnaccompaniedMinorReroute((double) units * 3.26 + 17.3, (double) units * 1.43 + 14.4, (double) units * 1.28 + 1.3, (double) units * 3.0 + 16.4);
        score += (long) tripFuelKgCharterUnaccompaniedMinorRerouteRes;
        long excessCharterUnaccompaniedMinorDeiceRes = VTSCharterUnaccompaniedMinorJob.excessCharterUnaccompaniedMinorDeice(new ArrayList<>(List.of(56L, 42L, 85L)), 2640L);
        score += excessCharterUnaccompaniedMinorDeiceRes;
        String inspectCharterUnaccompaniedMinorManifestVerdictRes = VTSCharterUnaccompaniedMinorValidator.inspectCharterUnaccompaniedMinorManifestVerdict(units * 9L + 17L, units * 8L + 19L);
        notes = notes + ("," + inspectCharterUnaccompaniedMinorManifestVerdictRes);
        String encodeCharterUnaccompaniedMinorGateRes = VTSCharterUnaccompaniedMinorAdapter.encodeCharterUnaccompaniedMinorGate(811L);
        notes = notes + (";" + encodeCharterUnaccompaniedMinorGateRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long quoteCharterUnaccompaniedMinorApronFactorRes = VTSCharterUnaccompaniedMinor.quoteCharterUnaccompaniedMinorApronFactor(units * 6L + 9L);
        score += quoteCharterUnaccompaniedMinorApronFactorRes;
        long nextOpenDayCharterUnaccompaniedMinorHoldRes = VTSCharterUnaccompaniedMinorSchedule.nextOpenDayCharterUnaccompaniedMinorHold(655L, new ArrayList<>(List.of(16L, 71L, 61L, 6L)));
        score += nextOpenDayCharterUnaccompaniedMinorHoldRes;
        String stampCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.stampCharterUnaccompaniedMinor("batch", "batch", 1994L, 863L);
        notes = notes + ("|" + stampCharterUnaccompaniedMinorRes);
        long absorbCharterUnaccompaniedMinorKioskWeightRes = VTSCharterUnaccompaniedMinorHandler.absorbCharterUnaccompaniedMinorKioskWeight("unknown", units * 5L + 6L, units * 7L + 2L);
        score += absorbCharterUnaccompaniedMinorKioskWeightRes;
        String classifyCharterUnaccompaniedMinorTurnMemberRes = VTSCharterUnaccompaniedMinorPolicy.classifyCharterUnaccompaniedMinorTurnMember(284L, 1499L, false);
        notes = notes + ("/" + classifyCharterUnaccompaniedMinorTurnMemberRes);
        String windowForCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.windowForCharterUnaccompaniedMinor(654L, 1L);
        notes = notes + (";" + windowForCharterUnaccompaniedMinorRes);
        String decideCharterUnaccompaniedMinorApronScoreRes = VTSCharterUnaccompaniedMinorPolicy.decideCharterUnaccompaniedMinorApronScore(1029L, 1689L, 191L);
        notes = notes + ("," + decideCharterUnaccompaniedMinorApronScoreRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterUnaccompaniedMinorTowRes = VTSCharterUnaccompaniedMinorAdapter.negotiateCharterUnaccompaniedMinorTow(883L, "CANCELLED");
        notes = notes + ("|" + negotiateCharterUnaccompaniedMinorTowRes);
        String trailCharterUnaccompaniedMinorKioskRes = VTSCharterUnaccompaniedMinorAuditHook.trailCharterUnaccompaniedMinorKiosk(caseId + "-b", caseId + "-a", units * 2L + 30L, units * 3L + 20L);
        notes = notes + ("|" + trailCharterUnaccompaniedMinorKioskRes);
        double yieldPerMileCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorCalc.yieldPerMileCharterUnaccompaniedMinorTaxi((double) units * 2.56 + 28.6, (double) units * 0.58 + 11.7);
        score += (long) yieldPerMileCharterUnaccompaniedMinorTaxiRes;
        long decodeCharterUnaccompaniedMinorManifestRes = VTSCharterUnaccompaniedMinorAdapter.decodeCharterUnaccompaniedMinorManifest("BELT");
        score += decodeCharterUnaccompaniedMinorManifestRes;
        List<Long> chunkByLoadCharterUnaccompaniedMinorUpliftRes = VTSCharterUnaccompaniedMinorJob.chunkByLoadCharterUnaccompaniedMinorUplift(new ArrayList<>(List.of(units * 9L + 24L, units * 5L + 32L, units * 9L + 16L)), units * 3L + 9L);
        score += chunkByLoadCharterUnaccompaniedMinorUpliftRes.size();
        String decideCharterUnaccompaniedMinorHoldRes = VTSCharterUnaccompaniedMinorPolicy.decideCharterUnaccompaniedMinorHold(775L, 2766L, 2482L);
        notes = notes + ("/" + decideCharterUnaccompaniedMinorHoldRes);
        long compoundCharterUnaccompaniedMinorPenaltyRes = VTSCharterUnaccompaniedMinor.compoundCharterUnaccompaniedMinorPenalty(units * 2L + 27L, units * 3L + 39L);
        score += compoundCharterUnaccompaniedMinorPenaltyRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterUnaccompaniedMinorDeiceRes = VTSCharterUnaccompaniedMinorMapper.summaryCharterUnaccompaniedMinorDeice(units * 2L + 34L, units * 5L + 38L);
        notes = notes + (";" + summaryCharterUnaccompaniedMinorDeiceRes);
        List<Long> chunkByLoadCharterUnaccompaniedMinorCrewRes = VTSCharterUnaccompaniedMinorJob.chunkByLoadCharterUnaccompaniedMinorCrew(new ArrayList<>(List.of(45L, 44L, 89L)), 1779L);
        score += chunkByLoadCharterUnaccompaniedMinorCrewRes.size();
        String validateCharterUnaccompaniedMinorDispatchNotesRes = VTSCharterUnaccompaniedMinorValidator.validateCharterUnaccompaniedMinorDispatchNotes(1132L, 1474L);
        notes = notes + ("," + validateCharterUnaccompaniedMinorDispatchNotesRes);
        long overflowCostCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.overflowCostCharterUnaccompaniedMinor(971L, 1778L);
        score += overflowCostCharterUnaccompaniedMinorRes;
        long pointsLoadingCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.pointsLoadingCharterUnaccompaniedMinor(1735L, 854L);
        score += pointsLoadingCharterUnaccompaniedMinorRes;
        boolean screenCharterUnaccompaniedMinorUpliftRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorUplift(1560L, 527L);
        if (screenCharterUnaccompaniedMinorUpliftRes) score += 9L;
        long batchCountCharterUnaccompaniedMinorLoungeRes = VTSCharterUnaccompaniedMinorJob.batchCountCharterUnaccompaniedMinorLounge(new ArrayList<>(List.of(27L, 44L, 36L)), 206L);
        score += batchCountCharterUnaccompaniedMinorLoungeRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterUnaccompaniedMinorTailLadderRes = VTSCharterUnaccompaniedMinorPolicy.gradeCharterUnaccompaniedMinorTailLadder(792L, 1168L);
        notes = notes + (";" + gradeCharterUnaccompaniedMinorTailLadderRes);
        long decodeCharterUnaccompaniedMinorWeatherRes = VTSCharterUnaccompaniedMinorAdapter.decodeCharterUnaccompaniedMinorWeather("GALLEY");
        score += decodeCharterUnaccompaniedMinorWeatherRes;
        String reactCharterUnaccompaniedMinorDeiceStrictRes = VTSCharterUnaccompaniedMinorHandler.reactCharterUnaccompaniedMinorDeiceStrict("handover", 506L, 36L);
        notes = notes + ("|" + reactCharterUnaccompaniedMinorDeiceStrictRes);
        String screenCharterUnaccompaniedMinorBeltNotesRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorBeltNotes(2906L, 451L);
        notes = notes + ("|" + screenCharterUnaccompaniedMinorBeltNotesRes);
        String snapshotCharterUnaccompaniedMinorMileageRes = VTSCharterUnaccompaniedMinorMapper.snapshotCharterUnaccompaniedMinorMileage("A1", units * 5L + 25L, units * 7L + 14L);
        notes = notes + ("," + snapshotCharterUnaccompaniedMinorMileageRes);
        long smoothCharterUnaccompaniedMinorDemandRes = VTSCharterUnaccompaniedMinor.smoothCharterUnaccompaniedMinorDemand(new ArrayList<>(List.of(62L, 8L, 70L, 67L)));
        score += smoothCharterUnaccompaniedMinorDemandRes;
        long luhnCharterUnaccompaniedMinorReferenceRes = VTSCharterUnaccompaniedMinor.luhnCharterUnaccompaniedMinorReference(1043L);
        score += luhnCharterUnaccompaniedMinorReferenceRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterUnaccompaniedMinorLoungeScoreRes = VTSCharterUnaccompaniedMinorPolicy.routeCharterUnaccompaniedMinorLoungeScore(units * 2L + 29L, units * 9L + 10L, units * 3L + 18L);
        notes = notes + ("," + routeCharterUnaccompaniedMinorLoungeScoreRes);
        long netDifferenceCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.netDifferenceCharterUnaccompaniedMinor(new ArrayList<>(List.of(90L, 26L, 56L, 26L, 1L)), new ArrayList<>(List.of(24L, 76L, 75L, 26L)), 674L);
        score += netDifferenceCharterUnaccompaniedMinorRes;
        long nearestCharterUnaccompaniedMinorPointRes = VTSCharterUnaccompaniedMinor.nearestCharterUnaccompaniedMinorPoint(units * 4L + 4L, new ArrayList<>(List.of(units * 5L + 5L, units * 3L + 16L, units * 2L + 3L)));
        score += nearestCharterUnaccompaniedMinorPointRes;
        long decayedCharterUnaccompaniedMinorBalanceRes = VTSCharterUnaccompaniedMinor.decayedCharterUnaccompaniedMinorBalance(514L, 1531L);
        score += decayedCharterUnaccompaniedMinorBalanceRes;
        long countSwitchesCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.countSwitchesCharterUnaccompaniedMinor(new ArrayList<>(List.of(units * 2L + 20L, units * 3L + 37L, units * 3L + 30L, units * 5L + 10L, units * 5L + 35L)));
        score += countSwitchesCharterUnaccompaniedMinorRes;
        String settledStateCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.settledStateCharterUnaccompaniedMinor(new ArrayList<>(List.of(units * 7L + 29L, units * 2L + 3L, units * 9L + 11L)));
        notes = notes + ("|" + settledStateCharterUnaccompaniedMinorRes);
        long nextRunCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorSchedule.nextRunCharterUnaccompaniedMinorTaxi(2000L);
        score += nextRunCharterUnaccompaniedMinorTaxiRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterUnaccompaniedMinorSlottingRes = VTSCharterUnaccompaniedMinorJob.tallyBandsCharterUnaccompaniedMinorSlotting(new ArrayList<>(List.of(units * 3L + 30L, units * 7L + 26L, units * 4L + 20L)));
        score += tallyBandsCharterUnaccompaniedMinorSlottingRes.size();
        boolean receiveCharterUnaccompaniedMinorRampAcceptsRes = VTSCharterUnaccompaniedMinorHandler.receiveCharterUnaccompaniedMinorRampAccepts("collect", units * 9L + 21L, units * 8L + 34L);
        if (receiveCharterUnaccompaniedMinorRampAcceptsRes) score += 3L;
        long backoffCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.backoffCharterUnaccompaniedMinor(units * 4L + 27L, units * 8L + 22L, units * 3L + 37L);
        score += backoffCharterUnaccompaniedMinorRes;
        String severityCharterUnaccompaniedMinorTurnRes = VTSCharterUnaccompaniedMinorAuditHook.severityCharterUnaccompaniedMinorTurn("agent", 1363L, 1078L);
        notes = notes + (";" + severityCharterUnaccompaniedMinorTurnRes);
        boolean vetCharterUnaccompaniedMinorCargoOkRes = VTSCharterUnaccompaniedMinorValidator.vetCharterUnaccompaniedMinorCargoOk(units * 3L + 36L, units * 1L + 33L);
        if (vetCharterUnaccompaniedMinorCargoOkRes) score += 2L;
        long apportionCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.apportionCharterUnaccompaniedMinor(1571L, 810L, 1733L);
        score += apportionCharterUnaccompaniedMinorRes;
        long sampledSumCharterUnaccompaniedMinorStandRes = VTSCharterUnaccompaniedMinorJob.sampledSumCharterUnaccompaniedMinorStand(new ArrayList<>(List.of(units * 2L + 39L, units * 9L + 39L, units * 8L + 22L, units * 4L + 29L, units * 7L + 27L)));
        score += sampledSumCharterUnaccompaniedMinorStandRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long respondCharterUnaccompaniedMinorHangarWeightRes = VTSCharterUnaccompaniedMinorHandler.respondCharterUnaccompaniedMinorHangarWeight("unknown", units * 7L + 34L, units * 5L + 27L);
        score += respondCharterUnaccompaniedMinorHangarWeightRes;
        long reconcileCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.reconcileCharterUnaccompaniedMinor(new ArrayList<>(List.of(77L, 39L, 86L, 71L)), new ArrayList<>(List.of(86L, 3L, 15L, 10L, 87L)), 177L);
        score += reconcileCharterUnaccompaniedMinorRes;
        long decodeCharterUnaccompaniedMinorPaxRes = VTSCharterUnaccompaniedMinorAdapter.decodeCharterUnaccompaniedMinorPax("DELIVERED");
        score += decodeCharterUnaccompaniedMinorPaxRes;
        String summaryCharterUnaccompaniedMinorMealRes = VTSCharterUnaccompaniedMinorMapper.summaryCharterUnaccompaniedMinorMeal("B2", units * 1L + 30L, units * 5L + 16L);
        notes = notes + ("|" + summaryCharterUnaccompaniedMinorMealRes);
        long screenCharterUnaccompaniedMinorApronErrorsRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorApronErrors(units * 6L + 13L, units * 8L + 7L);
        score += screenCharterUnaccompaniedMinorApronErrorsRes;
        long roundedPriceCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.roundedPriceCharterUnaccompaniedMinor(units * 1L + 10L, units * 2L + 1L, (units % 2L) == 0L);
        score += roundedPriceCharterUnaccompaniedMinorRes;
        long envelopeSumCharterUnaccompaniedMinorFareRes = VTSCharterUnaccompaniedMinorAdapter.envelopeSumCharterUnaccompaniedMinorFare(new ArrayList<>(List.of(units * 1L + 40L, units * 1L + 37L, units * 8L + 36L)));
        score += envelopeSumCharterUnaccompaniedMinorFareRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.hysteresisCharterUnaccompaniedMinor(2512L, "ops");
        notes = notes + ("|" + hysteresisCharterUnaccompaniedMinorRes);
        long nextRunCharterUnaccompaniedMinorCargoRes = VTSCharterUnaccompaniedMinorSchedule.nextRunCharterUnaccompaniedMinorCargo(units * 5L + 7L);
        score += nextRunCharterUnaccompaniedMinorCargoRes;
        List<Long> chunkByLoadCharterUnaccompaniedMinorRadarRes = VTSCharterUnaccompaniedMinorJob.chunkByLoadCharterUnaccompaniedMinorRadar(new ArrayList<>(List.of(49L, 71L, 83L, 22L)), 810L);
        score += chunkByLoadCharterUnaccompaniedMinorRadarRes.size();
        String judgeCharterUnaccompaniedMinorLoadScoreRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorLoadScore(2271L, 358L, 1958L);
        notes = notes + ("|" + judgeCharterUnaccompaniedMinorLoadScoreRes);
        long tallyCharterUnaccompaniedMinorTowFactorRes = VTSCharterUnaccompaniedMinor.tallyCharterUnaccompaniedMinorTowFactor(2638L);
        score += tallyCharterUnaccompaniedMinorTowFactorRes;
        double tripFuelKgCharterUnaccompaniedMinorLoadRes = VTSCharterUnaccompaniedMinorCalc.tripFuelKgCharterUnaccompaniedMinorLoad((double) units * 1.13 + 13.8, (double) units * 3.44 + 12.3, (double) units * 3.15 + 5.8, (double) units * 2.82 + 23.7);
        score += (long) tripFuelKgCharterUnaccompaniedMinorLoadRes;
        boolean flagRepeatCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.flagRepeatCharterUnaccompaniedMinor(new ArrayList<>(List.of(60L, 21L, 43L, 29L)), 1800L, 1393L);
        if (flagRepeatCharterUnaccompaniedMinorRes) score += 2L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterUnaccompaniedMinorHoldRes = VTSCharterUnaccompaniedMinorAuditHook.trailCharterUnaccompaniedMinorHold("agent", "agent", 2853L, 21L);
        notes = notes + ("|" + trailCharterUnaccompaniedMinorHoldRes);
        String viewCharterUnaccompaniedMinorPaxRes = VTSCharterUnaccompaniedMinorMapper.viewCharterUnaccompaniedMinorPax(units * 9L + 7L, "", units * 9L + 17L);
        notes = notes + ("," + viewCharterUnaccompaniedMinorPaxRes);
        double deiceFluidLitresCharterUnaccompaniedMinorUpgradeRes = VTSCharterUnaccompaniedMinorCalc.deiceFluidLitresCharterUnaccompaniedMinorUpgrade((double) units * 1.03 + 24.4, (double) units * 3.92 + 17.1, (double) units * 2.29 + 20.7);
        score += (long) deiceFluidLitresCharterUnaccompaniedMinorUpgradeRes;
        long freeUnitCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.freeUnitCharterUnaccompaniedMinor(units * 9L + 1L, units * 8L + 12L);
        score += freeUnitCharterUnaccompaniedMinorRes;
        boolean handleCharterUnaccompaniedMinorRadarAcceptsRes = VTSCharterUnaccompaniedMinorHandler.handleCharterUnaccompaniedMinorRadarAccepts("handover", 2729L, 2835L);
        if (handleCharterUnaccompaniedMinorRadarAcceptsRes) score += 6L;
        long checkDigitCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.checkDigitCharterUnaccompaniedMinor(2667L);
        score += checkDigitCharterUnaccompaniedMinorRes;
        String wrapCharterUnaccompaniedMinorUpliftRes = VTSCharterUnaccompaniedMinorAdapter.wrapCharterUnaccompaniedMinorUplift("PAX", units * 9L + 27L);
        notes = notes + ("," + wrapCharterUnaccompaniedMinorUpliftRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCharterUnaccompaniedMinorDelayRes = VTSCharterUnaccompaniedMinor.penaltyCharterUnaccompaniedMinorDelay(units * 3L + 23L, units * 2L + 4L);
        score += penaltyCharterUnaccompaniedMinorDelayRes;
        long bandIndexCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.bandIndexCharterUnaccompaniedMinor(2584L, new ArrayList<>(List.of(76L, 72L, 78L)));
        score += bandIndexCharterUnaccompaniedMinorRes;
        String stateOfServiceCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.stateOfServiceCharterUnaccompaniedMinor(179L, 1604L);
        notes = notes + ("," + stateOfServiceCharterUnaccompaniedMinorRes);
        String judgeCharterUnaccompaniedMinorSlottingTreeRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorSlottingTree(1101L, 2826L, 535L);
        notes = notes + ("," + judgeCharterUnaccompaniedMinorSlottingTreeRes);
        String gradeCharterUnaccompaniedMinorPushbackRes = VTSCharterUnaccompaniedMinorPolicy.gradeCharterUnaccompaniedMinorPushback(units * 9L + 32L, units * 8L + 33L, units * 3L + 26L);
        notes = notes + ("|" + gradeCharterUnaccompaniedMinorPushbackRes);
        String judgeCharterUnaccompaniedMinorRampScoreRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorRampScore(units * 8L + 34L, units * 8L + 25L, units * 5L + 33L);
        notes = notes + ("," + judgeCharterUnaccompaniedMinorRampScoreRes);
        long discountCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.discountCharterUnaccompaniedMinor(units * 3L + 16L, units * 2L + 5L, (units % 2L) == 0L);
        score += discountCharterUnaccompaniedMinorRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long accrueLateCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.accrueLateCharterUnaccompaniedMinor(1529L, 2078L);
        score += accrueLateCharterUnaccompaniedMinorRes;
        long approvalForCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.approvalForCharterUnaccompaniedMinor(2822L, 472L);
        score += approvalForCharterUnaccompaniedMinorRes;
        String decideCharterUnaccompaniedMinorStandLadderRes = VTSCharterUnaccompaniedMinorPolicy.decideCharterUnaccompaniedMinorStandLadder(138L, 2657L);
        notes = notes + ("," + decideCharterUnaccompaniedMinorStandLadderRes);
        String exportCharterUnaccompaniedMinorTurnRes = VTSCharterUnaccompaniedMinorMapper.exportCharterUnaccompaniedMinorTurn("B2", units * 9L + 36L, units * 1L + 22L);
        notes = notes + (";" + exportCharterUnaccompaniedMinorTurnRes);
        String judgeCharterUnaccompaniedMinorSlottingScoreRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorSlottingScore(units * 9L + 17L, units * 7L + 28L, units * 1L + 8L);
        notes = notes + ("/" + judgeCharterUnaccompaniedMinorSlottingScoreRes);
        String gaugeCharterUnaccompaniedMinorFillRes = VTSCharterUnaccompaniedMinor.gaugeCharterUnaccompaniedMinorFill(units * 6L + 22L, units * 8L + 3L);
        notes = notes + ("|" + gaugeCharterUnaccompaniedMinorFillRes);
        long runningBalanceCharterUnaccompaniedMinorDeiceRes = VTSCharterUnaccompaniedMinorJob.runningBalanceCharterUnaccompaniedMinorDeice(new ArrayList<>(List.of(units * 6L + 21L, units * 4L + 18L, units * 5L + 38L)), units * 2L + 2L);
        score += runningBalanceCharterUnaccompaniedMinorDeiceRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailCharterUnaccompaniedMinorSectorRes = VTSCharterUnaccompaniedMinorAuditHook.trailCharterUnaccompaniedMinorSector("batch", "agent", 2190L, 1358L);
        notes = notes + ("|" + trailCharterUnaccompaniedMinorSectorRes);
        double turnBufferMinCharterUnaccompaniedMinorUpgradeRes = VTSCharterUnaccompaniedMinorCalc.turnBufferMinCharterUnaccompaniedMinorUpgrade((double) units * 2.84 + 2.7, (double) units * 1.79 + 24.8, (double) units * 1.81 + 5.5, (double) units * 0.63 + 15.6);
        score += (long) turnBufferMinCharterUnaccompaniedMinorUpgradeRes;
        long batchCountCharterUnaccompaniedMinorRampRes = VTSCharterUnaccompaniedMinorJob.batchCountCharterUnaccompaniedMinorRamp(new ArrayList<>(List.of(7L, 45L, 35L, 17L)), 2001L);
        score += batchCountCharterUnaccompaniedMinorRampRes;
        double crewDutyHoursCharterUnaccompaniedMinorCouponRes = VTSCharterUnaccompaniedMinorCalc.crewDutyHoursCharterUnaccompaniedMinorCoupon((double) units * 1.04 + 18.7, (double) units * 0.68 + 1.2, (double) units * 2.51 + 14.0);
        score += (long) crewDutyHoursCharterUnaccompaniedMinorCouponRes;
        String snapshotCharterUnaccompaniedMinorConnectRes = VTSCharterUnaccompaniedMinorMapper.snapshotCharterUnaccompaniedMinorConnect(units * 6L + 4L, units * 4L + 17L, "B2");
        notes = notes + (";" + snapshotCharterUnaccompaniedMinorConnectRes);
        long bestOfferCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.bestOfferCharterUnaccompaniedMinor(932L, 881L, false);
        score += bestOfferCharterUnaccompaniedMinorRes;
        long screenCharterUnaccompaniedMinorMileageMaskRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorMileageMask(units * 3L + 34L, units * 8L + 26L);
        score += screenCharterUnaccompaniedMinorMileageMaskRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterUnaccompaniedMinorRampVerdictRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorRampVerdict(units * 3L + 16L, units * 6L + 13L);
        notes = notes + ("," + screenCharterUnaccompaniedMinorRampVerdictRes);
        long longestStreakCharterUnaccompaniedMinorPaxRes = VTSCharterUnaccompaniedMinorJob.longestStreakCharterUnaccompaniedMinorPax(new ArrayList<>(List.of(45L, 33L, 54L, 71L)), 2489L);
        score += longestStreakCharterUnaccompaniedMinorPaxRes;
        long checkCharterUnaccompaniedMinorLoungeMaskRes = VTSCharterUnaccompaniedMinorValidator.checkCharterUnaccompaniedMinorLoungeMask(77L, 603L);
        score += checkCharterUnaccompaniedMinorLoungeMaskRes;
        long modularCharterUnaccompaniedMinorKeyRes = VTSCharterUnaccompaniedMinor.modularCharterUnaccompaniedMinorKey(1372L);
        score += modularCharterUnaccompaniedMinorKeyRes;
        double yieldPerMileCharterUnaccompaniedMinorCrewRes = VTSCharterUnaccompaniedMinorCalc.yieldPerMileCharterUnaccompaniedMinorCrew((double) units * 3.46 + 26.9, (double) units * 3.55 + 23.3);
        score += (long) yieldPerMileCharterUnaccompaniedMinorCrewRes;
        long sampledSumCharterUnaccompaniedMinorFareUpgradeRes = VTSCharterUnaccompaniedMinorJob.sampledSumCharterUnaccompaniedMinorFareUpgrade(new ArrayList<>(List.of(units * 7L + 25L, units * 2L + 34L, units * 3L + 33L, units * 1L + 19L)));
        score += sampledSumCharterUnaccompaniedMinorFareUpgradeRes;
        long missedRunsCharterUnaccompaniedMinorManifestRes = VTSCharterUnaccompaniedMinorSchedule.missedRunsCharterUnaccompaniedMinorManifest(1818L, 2624L);
        score += missedRunsCharterUnaccompaniedMinorManifestRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorSchedule.missedRunsCharterUnaccompaniedMinorTaxi(1861L, 2404L);
        score += missedRunsCharterUnaccompaniedMinorTaxiRes;
        double loadFactorPctCharterUnaccompaniedMinorTurnRes = VTSCharterUnaccompaniedMinorCalc.loadFactorPctCharterUnaccompaniedMinorTurn((double) units * 3.01 + 15.5, (double) units * 1.91 + 1.4);
        score += (long) loadFactorPctCharterUnaccompaniedMinorTurnRes;
        double deiceFluidLitresCharterUnaccompaniedMinorBlockRes = VTSCharterUnaccompaniedMinorCalc.deiceFluidLitresCharterUnaccompaniedMinorBlock((double) units * 2.38 + 23.6, (double) units * 1.48 + 20.8, (double) units * 1.77 + 7.2);
        score += (long) deiceFluidLitresCharterUnaccompaniedMinorBlockRes;
        String inspectCharterUnaccompaniedMinorRadarNotesRes = VTSCharterUnaccompaniedMinorValidator.inspectCharterUnaccompaniedMinorRadarNotes(689L, 2410L);
        notes = notes + (";" + inspectCharterUnaccompaniedMinorRadarNotesRes);
        String judgeCharterUnaccompaniedMinorRadarRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorRadar(920L, 270L, 2360L);
        notes = notes + ("/" + judgeCharterUnaccompaniedMinorRadarRes);
        String checkpointCharterUnaccompaniedMinorPalletRes = VTSCharterUnaccompaniedMinorAuditHook.checkpointCharterUnaccompaniedMinorPallet("desk", 2693L);
        notes = notes + (";" + checkpointCharterUnaccompaniedMinorPalletRes);
        List<Long> tallyBandsCharterUnaccompaniedMinorMileageRes = VTSCharterUnaccompaniedMinorJob.tallyBandsCharterUnaccompaniedMinorMileage(new ArrayList<>(List.of(units * 9L + 31L, units * 3L + 39L, units * 2L + 10L, units * 5L + 32L)));
        score += tallyBandsCharterUnaccompaniedMinorMileageRes.size();
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterUnaccompaniedMinorDispatchRes = VTSCharterUnaccompaniedMinorSchedule.windowNowCharterUnaccompaniedMinorDispatch(321L, 1353L);
        notes = notes + ("," + windowNowCharterUnaccompaniedMinorDispatchRes);
        long splitCharterUnaccompaniedMinorLevyRes = VTSCharterUnaccompaniedMinor.splitCharterUnaccompaniedMinorLevy(units * 1L + 40L, units * 8L + 33L, units * 5L + 13L);
        score += splitCharterUnaccompaniedMinorLevyRes;
        String handleCharterUnaccompaniedMinorApronStrictRes = VTSCharterUnaccompaniedMinorHandler.handleCharterUnaccompaniedMinorApronStrict("cancel", 974L, 44L);
        notes = notes + (";" + handleCharterUnaccompaniedMinorApronStrictRes);
        long sampledSumCharterUnaccompaniedMinorFareRes = VTSCharterUnaccompaniedMinorJob.sampledSumCharterUnaccompaniedMinorFare(new ArrayList<>(List.of(units * 7L + 18L, units * 6L + 5L, units * 2L + 39L, units * 7L + 36L)));
        score += sampledSumCharterUnaccompaniedMinorFareRes;
        String handleCharterUnaccompaniedMinorBoardingRes = VTSCharterUnaccompaniedMinorHandler.handleCharterUnaccompaniedMinorBoarding("unknown", 2268L);
        notes = notes + ("/" + handleCharterUnaccompaniedMinorBoardingRes);
        long missedRunsCharterUnaccompaniedMinorDispatchRes = VTSCharterUnaccompaniedMinorSchedule.missedRunsCharterUnaccompaniedMinorDispatch(1631L, 114L);
        score += missedRunsCharterUnaccompaniedMinorDispatchRes;
        boolean handleCharterUnaccompaniedMinorKioskAcceptsRes = VTSCharterUnaccompaniedMinorHandler.handleCharterUnaccompaniedMinorKioskAccepts("tow", 851L, 2854L);
        if (handleCharterUnaccompaniedMinorKioskAcceptsRes) score += 5L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCharterUnaccompaniedMinorRadarRes = VTSCharterUnaccompaniedMinorMapper.labelCharterUnaccompaniedMinorRadar(units * 7L + 9L, "");
        notes = notes + ("|" + labelCharterUnaccompaniedMinorRadarRes);
        double reserveFuelKgCharterUnaccompaniedMinorTurnRes = VTSCharterUnaccompaniedMinorCalc.reserveFuelKgCharterUnaccompaniedMinorTurn((double) units * 1.54 + 20.9, (double) units * 1.93 + 21.0, (double) units * 0.54 + 24.5);
        score += (long) reserveFuelKgCharterUnaccompaniedMinorTurnRes;
        long longestStreakCharterUnaccompaniedMinorLoungeRes = VTSCharterUnaccompaniedMinorJob.longestStreakCharterUnaccompaniedMinorLounge(new ArrayList<>(List.of(23L, 18L, 86L, 64L)), 1609L);
        score += longestStreakCharterUnaccompaniedMinorLoungeRes;
        String auditCharterUnaccompaniedMinorBoardingRes = VTSCharterUnaccompaniedMinorAuditHook.auditCharterUnaccompaniedMinorBoarding("desk", "batch", 668L, 1454L);
        notes = notes + ("," + auditCharterUnaccompaniedMinorBoardingRes);
        String judgeCharterUnaccompaniedMinorPalletRes = VTSCharterUnaccompaniedMinorPolicy.judgeCharterUnaccompaniedMinorPallet(1775L, 473L, 2382L);
        notes = notes + ("," + judgeCharterUnaccompaniedMinorPalletRes);
        String screenCharterUnaccompaniedMinorSectorNotesRes = VTSCharterUnaccompaniedMinorValidator.screenCharterUnaccompaniedMinorSectorNotes(units * 3L + 24L, units * 8L + 39L);
        notes = notes + ("/" + screenCharterUnaccompaniedMinorSectorNotesRes);
        List<Long> tallyBandsCharterUnaccompaniedMinorPushbackRes = VTSCharterUnaccompaniedMinorJob.tallyBandsCharterUnaccompaniedMinorPushback(new ArrayList<>(List.of(units * 1L + 31L, units * 4L + 26L, units * 2L + 28L, units * 2L + 10L)));
        score += tallyBandsCharterUnaccompaniedMinorPushbackRes.size();
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorAdapter.decodeCharterUnaccompaniedMinorTaxi("SECTOR");
        score += decodeCharterUnaccompaniedMinorTaxiRes;
        String decideCharterUnaccompaniedMinorFuelTreeRes = VTSCharterUnaccompaniedMinorPolicy.decideCharterUnaccompaniedMinorFuelTree(780L, 19L, 2530L);
        notes = notes + ("/" + decideCharterUnaccompaniedMinorFuelTreeRes);
        String stampCharterUnaccompaniedMinorHangarRes = VTSCharterUnaccompaniedMinorAuditHook.stampCharterUnaccompaniedMinorHangar("desk", "desk", 2925L, 2832L);
        notes = notes + ("|" + stampCharterUnaccompaniedMinorHangarRes);
        String digestCharterUnaccompaniedMinorRampRes = VTSCharterUnaccompaniedMinorMapper.digestCharterUnaccompaniedMinorRamp(units * 5L + 32L, "A1");
        notes = notes + ("|" + digestCharterUnaccompaniedMinorRampRes);
        long ageCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.ageCharterUnaccompaniedMinor(1909L, 2165L);
        score += ageCharterUnaccompaniedMinorRes;
        long cappedAverageCharterUnaccompaniedMinorRes = VTSCharterUnaccompaniedMinor.cappedAverageCharterUnaccompaniedMinor(new ArrayList<>(List.of(45L, 77L, 34L, 65L, 5L)), new ArrayList<>(List.of(70L, 30L, 69L)));
        score += cappedAverageCharterUnaccompaniedMinorRes;
        String windowNowCharterUnaccompaniedMinorUpgradeRes = VTSCharterUnaccompaniedMinorSchedule.windowNowCharterUnaccompaniedMinorUpgrade(2711L, 2538L);
        notes = notes + (";" + windowNowCharterUnaccompaniedMinorUpgradeRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String receiveCharterUnaccompaniedMinorFareRes = VTSCharterUnaccompaniedMinorHandler.receiveCharterUnaccompaniedMinorFare("cancel", units * 5L + 26L);
        notes = notes + ("|" + receiveCharterUnaccompaniedMinorFareRes);
        double reserveFuelKgCharterUnaccompaniedMinorPushbackRes = VTSCharterUnaccompaniedMinorCalc.reserveFuelKgCharterUnaccompaniedMinorPushback((double) units * 1.56 + 4.7, (double) units * 3.53 + 1.1, (double) units * 3.25 + 24.7);
        score += (long) reserveFuelKgCharterUnaccompaniedMinorPushbackRes;
        String negotiateCharterUnaccompaniedMinorGateRes = VTSCharterUnaccompaniedMinorAdapter.negotiateCharterUnaccompaniedMinorGate(793L, "UPLIFT");
        notes = notes + ("," + negotiateCharterUnaccompaniedMinorGateRes);
        String summaryCharterUnaccompaniedMinorStandRes = VTSCharterUnaccompaniedMinorMapper.summaryCharterUnaccompaniedMinorStand(units * 8L + 16L, "A1");
        notes = notes + (";" + summaryCharterUnaccompaniedMinorStandRes);
        String gradeCharterUnaccompaniedMinorBeltScoreRes = VTSCharterUnaccompaniedMinorPolicy.gradeCharterUnaccompaniedMinorBeltScore(2485L, 25L, 1211L);
        notes = notes + ("/" + gradeCharterUnaccompaniedMinorBeltScoreRes);
        String routeCharterUnaccompaniedMinorCrewScoreRes = VTSCharterUnaccompaniedMinorPolicy.routeCharterUnaccompaniedMinorCrewScore(units * 6L + 17L, units * 7L + 15L, units * 4L + 18L);
        notes = notes + ("/" + routeCharterUnaccompaniedMinorCrewScoreRes);
        long sampledSumCharterUnaccompaniedMinorKioskRes = VTSCharterUnaccompaniedMinorJob.sampledSumCharterUnaccompaniedMinorKiosk(new ArrayList<>(List.of(units * 2L + 36L, units * 3L + 26L, units * 4L + 19L)));
        score += sampledSumCharterUnaccompaniedMinorKioskRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterUnaccompaniedMinorManifestRes = VTSCharterUnaccompaniedMinorCalc.crewDutyHoursCharterUnaccompaniedMinorManifest((double) units * 2.88 + 9.0, (double) units * 3.01 + 21.4, (double) units * 2.26 + 4.2);
        score += (long) crewDutyHoursCharterUnaccompaniedMinorManifestRes;
        long decodeCharterUnaccompaniedMinorCrewRes = VTSCharterUnaccompaniedMinorAdapter.decodeCharterUnaccompaniedMinorCrew("BOARDING");
        score += decodeCharterUnaccompaniedMinorCrewRes;
        boolean isDueCharterUnaccompaniedMinorRampRes = VTSCharterUnaccompaniedMinorSchedule.isDueCharterUnaccompaniedMinorRamp(1651L, 1256L, 902L);
        if (isDueCharterUnaccompaniedMinorRampRes) score += 2L;
        String inspectCharterUnaccompaniedMinorPalletNotesRes = VTSCharterUnaccompaniedMinorValidator.inspectCharterUnaccompaniedMinorPalletNotes(2762L, 329L);
        notes = notes + (";" + inspectCharterUnaccompaniedMinorPalletNotesRes);
        List<Long> tallyBandsCharterUnaccompaniedMinorMealRes = VTSCharterUnaccompaniedMinorJob.tallyBandsCharterUnaccompaniedMinorMeal(new ArrayList<>(List.of(units * 1L + 19L, units * 7L + 29L, units * 7L + 3L, units * 7L + 35L)));
        score += tallyBandsCharterUnaccompaniedMinorMealRes.size();
        double yieldPerMileCharterUnaccompaniedMinorBlockRes = VTSCharterUnaccompaniedMinorCalc.yieldPerMileCharterUnaccompaniedMinorBlock((double) units * 2.62 + 13.5, (double) units * 3.49 + 4.3);
        score += (long) yieldPerMileCharterUnaccompaniedMinorBlockRes;
        String classifyCharterUnaccompaniedMinorCargoMemberRes = VTSCharterUnaccompaniedMinorPolicy.classifyCharterUnaccompaniedMinorCargoMember(units * 3L + 12L, units * 5L + 19L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterUnaccompaniedMinorCargoMemberRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterUnaccompaniedMinor review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterUnaccompaniedMinorMileageRes = VTSCharterUnaccompaniedMinorAdapter.wrapCharterUnaccompaniedMinorMileage("UPLIFT", units * 3L + 9L);
        notes = notes + (";" + wrapCharterUnaccompaniedMinorMileageRes);
        String windowNowCharterUnaccompaniedMinorTaxiRes = VTSCharterUnaccompaniedMinorSchedule.windowNowCharterUnaccompaniedMinorTaxi(1184L, 316L);
        notes = notes + ("/" + windowNowCharterUnaccompaniedMinorTaxiRes);
        long grantCharterUnaccompaniedMinorWithinRes = VTSCharterUnaccompaniedMinor.grantCharterUnaccompaniedMinorWithin(2088L, 2533L, 213L);
        score += grantCharterUnaccompaniedMinorWithinRes;
        double bagExcessFeeCharterUnaccompaniedMinorPushbackRes = VTSCharterUnaccompaniedMinorCalc.bagExcessFeeCharterUnaccompaniedMinorPushback((double) units * 1.05 + 26.4, (double) units * 1.04 + 17.1, (double) units * 3.17 + 28.9, (double) units * 3.09 + 13.1);
        score += (long) bagExcessFeeCharterUnaccompaniedMinorPushbackRes;
        boolean respondCharterUnaccompaniedMinorDispatchAcceptsRes = VTSCharterUnaccompaniedMinorHandler.respondCharterUnaccompaniedMinorDispatchAccepts("unknown", units * 6L + 27L, units * 2L + 38L);
        if (respondCharterUnaccompaniedMinorDispatchAcceptsRes) score += 2L;
        long runningBalanceCharterUnaccompaniedMinorBlockRes = VTSCharterUnaccompaniedMinorJob.runningBalanceCharterUnaccompaniedMinorBlock(new ArrayList<>(List.of(units * 2L + 2L, units * 2L + 28L, units * 6L + 9L, units * 8L + 7L, units * 4L + 28L)), units * 2L + 7L);
        score += runningBalanceCharterUnaccompaniedMinorBlockRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterUnaccompaniedMinor(String caseId, long units) {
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
