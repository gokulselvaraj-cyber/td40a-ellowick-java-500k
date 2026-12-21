package com.vantersea.flightopscharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterGateAssignment: runs every rule and layer of the entity in steps. */
public final class VTSCharterGateAssignmentReview {
    private VTSCharterGateAssignmentReview() {}

    // CharterGateAssignment review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterGateAssignmentLoadRes = VTSCharterGateAssignmentSchedule.isDueCharterGateAssignmentLoad(units * 9L + 29L, units * 9L + 37L, units * 8L + 6L);
        if (isDueCharterGateAssignmentLoadRes) score += 6L;
        String gradeCharterGateAssignmentKioskLadderRes = VTSCharterGateAssignmentPolicy.gradeCharterGateAssignmentKioskLadder(units * 7L + 35L, units * 6L + 17L);
        notes = notes + ("/" + gradeCharterGateAssignmentKioskLadderRes);
        double deiceFluidLitresCharterGateAssignmentStandRes = VTSCharterGateAssignmentCalc.deiceFluidLitresCharterGateAssignmentStand((double) units * 2.36 + 20.5, (double) units * 3.86 + 5.8, (double) units * 0.7 + 3.5);
        score += (long) deiceFluidLitresCharterGateAssignmentStandRes;
        long penaltyCharterGateAssignmentDelayRes = VTSCharterGateAssignment.penaltyCharterGateAssignmentDelay(2112L, 605L);
        score += penaltyCharterGateAssignmentDelayRes;
        String inspectCharterGateAssignmentTailVerdictRes = VTSCharterGateAssignmentValidator.inspectCharterGateAssignmentTailVerdict(units * 1L + 40L, units * 9L + 18L);
        notes = notes + ("," + inspectCharterGateAssignmentTailVerdictRes);
        long excessCharterGateAssignmentPalletRes = VTSCharterGateAssignmentJob.excessCharterGateAssignmentPallet(new ArrayList<>(List.of(38L, 85L, 6L)), 2739L);
        score += excessCharterGateAssignmentPalletRes;
        long interpolateCharterGateAssignmentRes = VTSCharterGateAssignment.interpolateCharterGateAssignment(1888L);
        score += interpolateCharterGateAssignmentRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterGateAssignmentBeltRes = VTSCharterGateAssignmentJob.longestStreakCharterGateAssignmentBelt(new ArrayList<>(List.of(units * 2L + 5L, units * 5L + 1L, units * 5L + 29L, units * 5L + 33L, units * 7L + 24L)), units * 9L + 26L);
        score += longestStreakCharterGateAssignmentBeltRes;
        long sampledSumCharterGateAssignmentKioskRes = VTSCharterGateAssignmentJob.sampledSumCharterGateAssignmentKiosk(new ArrayList<>(List.of(units * 6L + 16L, units * 6L + 15L, units * 9L + 11L)));
        score += sampledSumCharterGateAssignmentKioskRes;
        String windowNowCharterGateAssignmentLoungeRes = VTSCharterGateAssignmentSchedule.windowNowCharterGateAssignmentLounge(2713L, 2843L);
        notes = notes + ("/" + windowNowCharterGateAssignmentLoungeRes);
        boolean isDueCharterGateAssignmentGalleyRes = VTSCharterGateAssignmentSchedule.isDueCharterGateAssignmentGalley(units * 6L + 37L, units * 3L + 38L, units * 5L + 8L);
        if (isDueCharterGateAssignmentGalleyRes) score += 3L;
        long respondCharterGateAssignmentGateAmountRes = VTSCharterGateAssignmentHandler.respondCharterGateAssignmentGateAmount("gate", units * 3L + 34L, units * 4L + 7L);
        score += respondCharterGateAssignmentGateAmountRes;
        String checkpointCharterGateAssignmentApronRes = VTSCharterGateAssignmentAuditHook.checkpointCharterGateAssignmentApron("batch", 2444L);
        notes = notes + ("," + checkpointCharterGateAssignmentApronRes);
        long steppedPenaltyCharterGateAssignmentRes = VTSCharterGateAssignment.steppedPenaltyCharterGateAssignment(916L, 68L);
        score += steppedPenaltyCharterGateAssignmentRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentMapper.viewCharterGateAssignmentDispatch("B2", units * 1L + 38L);
        notes = notes + ("/" + viewCharterGateAssignmentDispatchRes);
        long headroomCharterGateAssignmentRes = VTSCharterGateAssignment.headroomCharterGateAssignment(1783L, 1168L);
        score += headroomCharterGateAssignmentRes;
        long accrueLateCharterGateAssignmentRes = VTSCharterGateAssignment.accrueLateCharterGateAssignment(1787L, 2643L);
        score += accrueLateCharterGateAssignmentRes;
        long missedRunsCharterGateAssignmentBlockRes = VTSCharterGateAssignmentSchedule.missedRunsCharterGateAssignmentBlock(1404L, 2265L);
        score += missedRunsCharterGateAssignmentBlockRes;
        String digestCharterGateAssignmentRerouteRes = VTSCharterGateAssignmentMapper.digestCharterGateAssignmentReroute("A1", units * 5L + 20L);
        notes = notes + ("," + digestCharterGateAssignmentRerouteRes);
        double delayCompensationCharterGateAssignmentUpliftRes = VTSCharterGateAssignmentCalc.delayCompensationCharterGateAssignmentUplift((double) units * 1.57 + 24.4, (double) units * 2.05 + 5.3, (double) units * 3.29 + 19.1, (double) units * 3.11 + 10.1, (double) units * 1.8 + 27.1);
        score += (long) delayCompensationCharterGateAssignmentUpliftRes;
        double yieldPerMileCharterGateAssignmentFareRes = VTSCharterGateAssignmentCalc.yieldPerMileCharterGateAssignmentFare((double) units * 2.75 + 26.4, (double) units * 3.03 + 5.2);
        score += (long) yieldPerMileCharterGateAssignmentFareRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterGateAssignmentManifestRes = VTSCharterGateAssignmentCalc.tripFuelKgCharterGateAssignmentManifest((double) units * 1.01 + 15.9, (double) units * 0.7 + 12.5, (double) units * 1.65 + 27.2, (double) units * 1.38 + 21.9);
        score += (long) tripFuelKgCharterGateAssignmentManifestRes;
        String gradeCharterGateAssignmentTailTreeRes = VTSCharterGateAssignmentPolicy.gradeCharterGateAssignmentTailTree(units * 2L + 4L, units * 1L + 39L, units * 7L + 29L);
        notes = notes + (";" + gradeCharterGateAssignmentTailTreeRes);
        long freeUnitCharterGateAssignmentRes = VTSCharterGateAssignment.freeUnitCharterGateAssignment(2434L, 225L);
        score += freeUnitCharterGateAssignmentRes;
        long missedRunsCharterGateAssignmentFuelRes = VTSCharterGateAssignmentSchedule.missedRunsCharterGateAssignmentFuel(units * 4L + 5L, units * 6L + 3L);
        score += missedRunsCharterGateAssignmentFuelRes;
        String exportCharterGateAssignmentBeltRes = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentBelt(units * 8L + 17L, "B2");
        notes = notes + ("|" + exportCharterGateAssignmentBeltRes);
        List<Long> allocateCharterGateAssignmentRes = VTSCharterGateAssignment.allocateCharterGateAssignment(296L, new ArrayList<>(List.of(55L, 10L, 55L, 74L, 13L)));
        score += allocateCharterGateAssignmentRes.size();
        String screenCharterGateAssignmentManifestNotesRes = VTSCharterGateAssignmentValidator.screenCharterGateAssignmentManifestNotes(units * 8L + 1L, units * 6L + 6L);
        notes = notes + (";" + screenCharterGateAssignmentManifestNotesRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbCharterGateAssignmentBlockAcceptsRes = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentBlockAccepts("free", 619L, 333L);
        if (absorbCharterGateAssignmentBlockAcceptsRes) score += 4L;
        String gradeCharterGateAssignmentStandMemberRes = VTSCharterGateAssignmentPolicy.gradeCharterGateAssignmentStandMember(units * 7L + 27L, units * 4L + 9L, (units % 2L) == 1L);
        notes = notes + ("," + gradeCharterGateAssignmentStandMemberRes);
        String reactCharterGateAssignmentWeatherRes = VTSCharterGateAssignmentHandler.reactCharterGateAssignmentWeather("galley", 425L);
        notes = notes + ("|" + reactCharterGateAssignmentWeatherRes);
        String judgeCharterGateAssignmentTaxiLadderRes = VTSCharterGateAssignmentPolicy.judgeCharterGateAssignmentTaxiLadder(units * 8L + 15L, units * 1L + 14L);
        notes = notes + ("," + judgeCharterGateAssignmentTaxiLadderRes);
        List<Long> tallyBandsCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentJob.tallyBandsCharterGateAssignmentDispatch(new ArrayList<>(List.of(units * 7L + 22L, units * 9L + 16L, units * 1L + 32L)));
        score += tallyBandsCharterGateAssignmentDispatchRes.size();
        String decideCharterGateAssignmentSlottingTreeRes = VTSCharterGateAssignmentPolicy.decideCharterGateAssignmentSlottingTree(units * 6L + 7L, units * 3L + 6L, units * 1L + 20L);
        notes = notes + (";" + decideCharterGateAssignmentSlottingTreeRes);
        long checkCharterGateAssignmentUpliftMaskRes = VTSCharterGateAssignmentValidator.checkCharterGateAssignmentUpliftMask(units * 4L + 35L, units * 6L + 36L);
        score += checkCharterGateAssignmentUpliftMaskRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCharterGateAssignmentWeightedRes = VTSCharterGateAssignment.averageCharterGateAssignmentWeighted(new ArrayList<>(List.of(74L, 18L, 23L, 81L, 38L)), new ArrayList<>(List.of(58L, 56L, 18L, 24L, 80L)));
        score += averageCharterGateAssignmentWeightedRes;
        String routeCharterGateAssignmentDispatchScoreRes = VTSCharterGateAssignmentPolicy.routeCharterGateAssignmentDispatchScore(1688L, 2925L, 1982L);
        notes = notes + (";" + routeCharterGateAssignmentDispatchScoreRes);
        long excessCharterGateAssignmentRerouteRes = VTSCharterGateAssignmentJob.excessCharterGateAssignmentReroute(new ArrayList<>(List.of(69L, 80L, 80L, 16L, 61L)), 2939L);
        score += excessCharterGateAssignmentRerouteRes;
        double takeoffMassKgCharterGateAssignmentGalleyRes = VTSCharterGateAssignmentCalc.takeoffMassKgCharterGateAssignmentGalley((double) units * 2.04 + 12.8, (double) units * 2.24 + 19.9, (double) units * 1.46 + 1.5, (double) units * 1.88 + 6.6);
        score += (long) takeoffMassKgCharterGateAssignmentGalleyRes;
        double deiceFluidLitresCharterGateAssignmentRampRes = VTSCharterGateAssignmentCalc.deiceFluidLitresCharterGateAssignmentRamp((double) units * 0.91 + 22.7, (double) units * 1.32 + 17.6, (double) units * 2.46 + 10.7);
        score += (long) deiceFluidLitresCharterGateAssignmentRampRes;
        String hysteresisCharterGateAssignmentRes = VTSCharterGateAssignment.hysteresisCharterGateAssignment(units * 7L + 29L, caseId + "-d");
        notes = notes + (";" + hysteresisCharterGateAssignmentRes);
        long unmatchedCharterGateAssignmentRes = VTSCharterGateAssignment.unmatchedCharterGateAssignment(new ArrayList<>(List.of(51L, 10L, 88L, 55L)), new ArrayList<>(List.of(75L, 65L, 51L)), 229L);
        score += unmatchedCharterGateAssignmentRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterGateAssignmentSlotRes = VTSCharterGateAssignmentAdapter.encodeCharterGateAssignmentSlot(291L);
        notes = notes + ("/" + encodeCharterGateAssignmentSlotRes);
        String viewCharterGateAssignmentPushbackRes = VTSCharterGateAssignmentMapper.viewCharterGateAssignmentPushback("A1", units * 9L + 31L);
        notes = notes + ("," + viewCharterGateAssignmentPushbackRes);
        String receiveCharterGateAssignmentDeiceStrictRes = VTSCharterGateAssignmentHandler.receiveCharterGateAssignmentDeiceStrict("confirm", 2944L, 11L);
        notes = notes + (";" + receiveCharterGateAssignmentDeiceStrictRes);
        long countSwitchesCharterGateAssignmentRes = VTSCharterGateAssignment.countSwitchesCharterGateAssignment(new ArrayList<>(List.of(units * 7L + 19L, units * 7L + 3L, units * 3L + 1L, units * 4L + 15L)));
        score += countSwitchesCharterGateAssignmentRes;
        long spreadOfCharterGateAssignmentLoadRes = VTSCharterGateAssignmentJob.spreadOfCharterGateAssignmentLoad(new ArrayList<>(List.of(32L, 46L, 62L, 34L)));
        score += spreadOfCharterGateAssignmentLoadRes;
        boolean inspectCharterGateAssignmentPushbackRes = VTSCharterGateAssignmentValidator.inspectCharterGateAssignmentPushback(44L, 1276L);
        if (inspectCharterGateAssignmentPushbackRes) score += 5L;
        long nextRunCharterGateAssignmentPaxRes = VTSCharterGateAssignmentSchedule.nextRunCharterGateAssignmentPax(units * 7L + 5L);
        score += nextRunCharterGateAssignmentPaxRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterGateAssignmentCargoRes = VTSCharterGateAssignmentAuditHook.checkpointCharterGateAssignmentCargo("ops", 344L);
        notes = notes + ("," + checkpointCharterGateAssignmentCargoRes);
        String classifyCharterGateAssignmentLoadRes = VTSCharterGateAssignment.classifyCharterGateAssignmentLoad((double) units * 1.8 + 23.0, (double) units * 2.55 + 9.4, (double) units * 2.21 + 27.8);
        notes = notes + ("," + classifyCharterGateAssignmentLoadRes);
        long nextRunCharterGateAssignmentMileageRes = VTSCharterGateAssignmentSchedule.nextRunCharterGateAssignmentMileage(613L);
        score += nextRunCharterGateAssignmentMileageRes;
        long excessCharterGateAssignmentPaxRes = VTSCharterGateAssignmentJob.excessCharterGateAssignmentPax(new ArrayList<>(List.of(units * 6L + 25L, units * 8L + 34L, units * 4L + 23L)), units * 6L + 20L);
        score += excessCharterGateAssignmentPaxRes;
        String exportCharterGateAssignmentBoardingRes = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentBoarding(units * 6L + 39L, "");
        notes = notes + ("/" + exportCharterGateAssignmentBoardingRes);
        long decodeCharterGateAssignmentPaxRes = VTSCharterGateAssignmentAdapter.decodeCharterGateAssignmentPax("BAG");
        score += decodeCharterGateAssignmentPaxRes;
        double crewDutyHoursCharterGateAssignmentLoadStandRes = VTSCharterGateAssignmentCalc.crewDutyHoursCharterGateAssignmentLoadStand((double) units * 2.56 + 13.8, (double) units * 3.5 + 13.0, (double) units * 3.56 + 1.5);
        score += (long) crewDutyHoursCharterGateAssignmentLoadStandRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean inspectCharterGateAssignmentSlotOkRes = VTSCharterGateAssignmentValidator.inspectCharterGateAssignmentSlotOk(2949L, 776L);
        if (inspectCharterGateAssignmentSlotOkRes) score += 2L;
        long receiveCharterGateAssignmentStandAmountRes = VTSCharterGateAssignmentHandler.receiveCharterGateAssignmentStandAmount("swap", units * 6L + 29L, units * 7L + 39L);
        score += receiveCharterGateAssignmentStandAmountRes;
        long vetCharterGateAssignmentWeatherMaskRes = VTSCharterGateAssignmentValidator.vetCharterGateAssignmentWeatherMask(units * 8L + 11L, units * 1L + 27L);
        score += vetCharterGateAssignmentWeatherMaskRes;
        long inspectCharterGateAssignmentDeiceMaskRes = VTSCharterGateAssignmentValidator.inspectCharterGateAssignmentDeiceMask(1313L, 521L);
        score += inspectCharterGateAssignmentDeiceMaskRes;
        double takeoffMassKgCharterGateAssignmentRerouteRes = VTSCharterGateAssignmentCalc.takeoffMassKgCharterGateAssignmentReroute((double) units * 1.37 + 12.9, (double) units * 1.45 + 16.4, (double) units * 3.27 + 18.2, (double) units * 1.2 + 26.0);
        score += (long) takeoffMassKgCharterGateAssignmentRerouteRes;
        long nextRunCharterGateAssignmentTailRes = VTSCharterGateAssignmentSchedule.nextRunCharterGateAssignmentTail(units * 9L + 22L);
        score += nextRunCharterGateAssignmentTailRes;
        String decideCharterGateAssignmentUpliftScoreRes = VTSCharterGateAssignmentPolicy.decideCharterGateAssignmentUpliftScore(units * 1L + 10L, units * 5L + 11L, units * 9L + 19L);
        notes = notes + ("|" + decideCharterGateAssignmentUpliftScoreRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleCharterGateAssignmentWeatherStrictRes = VTSCharterGateAssignmentHandler.handleCharterGateAssignmentWeatherStrict("swap", 2972L, 29L);
        notes = notes + ("/" + handleCharterGateAssignmentWeatherStrictRes);
        long validateCharterGateAssignmentStandMaskRes = VTSCharterGateAssignmentValidator.validateCharterGateAssignmentStandMask(units * 6L + 18L, units * 5L + 31L);
        score += validateCharterGateAssignmentStandMaskRes;
        long nextOpenDayCharterGateAssignmentPushbackRes = VTSCharterGateAssignmentSchedule.nextOpenDayCharterGateAssignmentPushback(units * 8L + 4L, new ArrayList<>(List.of(units * 9L + 24L, units * 7L + 6L, units * 2L + 9L, units * 4L + 8L, units * 6L + 32L)));
        score += nextOpenDayCharterGateAssignmentPushbackRes;
        long bandIndexCharterGateAssignmentRes = VTSCharterGateAssignment.bandIndexCharterGateAssignment(units * 7L + 26L, new ArrayList<>(List.of(units * 5L + 18L, units * 3L + 32L, units * 9L + 24L, units * 8L + 5L, units * 9L + 12L)));
        score += bandIndexCharterGateAssignmentRes;
        double tripFuelKgCharterGateAssignmentBeltRes = VTSCharterGateAssignmentCalc.tripFuelKgCharterGateAssignmentBelt((double) units * 1.78 + 29.0, (double) units * 3.42 + 2.4, (double) units * 1.51 + 9.4, (double) units * 2.37 + 10.0);
        score += (long) tripFuelKgCharterGateAssignmentBeltRes;
        long nextRunCharterGateAssignmentApronRes = VTSCharterGateAssignmentSchedule.nextRunCharterGateAssignmentApron(1486L);
        score += nextRunCharterGateAssignmentApronRes;
        long escalateCharterGateAssignmentRes = VTSCharterGateAssignment.escalateCharterGateAssignment(units * 6L + 18L, units * 5L + 29L);
        score += escalateCharterGateAssignmentRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterGateAssignmentFareTreeRes = VTSCharterGateAssignmentPolicy.rateCharterGateAssignmentFareTree(units * 3L + 11L, units * 2L + 9L, units * 2L + 40L);
        notes = notes + (";" + rateCharterGateAssignmentFareTreeRes);
        long netDifferenceCharterGateAssignmentRes = VTSCharterGateAssignment.netDifferenceCharterGateAssignment(new ArrayList<>(List.of(units * 9L + 20L, units * 3L + 17L, units * 3L + 38L)), new ArrayList<>(List.of(units * 3L + 39L, units * 8L + 9L, units * 7L + 22L)), units * 6L + 19L);
        score += netDifferenceCharterGateAssignmentRes;
        double deiceFluidLitresCharterGateAssignmentSectorRes = VTSCharterGateAssignmentCalc.deiceFluidLitresCharterGateAssignmentSector((double) units * 3.95 + 17.2, (double) units * 2.83 + 26.0, (double) units * 3.26 + 7.3);
        score += (long) deiceFluidLitresCharterGateAssignmentSectorRes;
        boolean isDuplicateCharterGateAssignmentRes = VTSCharterGateAssignment.isDuplicateCharterGateAssignment(new ArrayList<>(List.of(units * 8L + 5L, units * 9L + 36L, units * 5L + 12L)), units * 7L + 14L, units * 3L + 4L);
        if (isDuplicateCharterGateAssignmentRes) score += 9L;
        String negotiateCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentAdapter.negotiateCharterGateAssignmentDispatch(2339L, "LOUNGE");
        notes = notes + ("|" + negotiateCharterGateAssignmentDispatchRes);
        double turnBufferMinCharterGateAssignmentSectorRes = VTSCharterGateAssignmentCalc.turnBufferMinCharterGateAssignmentSector((double) units * 2.41 + 15.5, (double) units * 1.56 + 20.8, (double) units * 2.82 + 4.3, (double) units * 1.96 + 25.9);
        score += (long) turnBufferMinCharterGateAssignmentSectorRes;
        long longestStreakCharterGateAssignmentPalletRes = VTSCharterGateAssignmentJob.longestStreakCharterGateAssignmentPallet(new ArrayList<>(List.of(units * 3L + 19L, units * 3L + 19L, units * 9L + 15L, units * 6L + 20L, units * 5L + 35L)), units * 1L + 13L);
        score += longestStreakCharterGateAssignmentPalletRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterGateAssignmentTowRes = VTSCharterGateAssignmentCalc.reserveFuelKgCharterGateAssignmentTow((double) units * 3.43 + 13.1, (double) units * 1.37 + 7.3, (double) units * 0.8 + 28.5);
        score += (long) reserveFuelKgCharterGateAssignmentTowRes;
        String gaugeCharterGateAssignmentFillRes = VTSCharterGateAssignment.gaugeCharterGateAssignmentFill(925L, 1322L);
        notes = notes + ("|" + gaugeCharterGateAssignmentFillRes);
        double turnBufferMinCharterGateAssignmentWeatherRes = VTSCharterGateAssignmentCalc.turnBufferMinCharterGateAssignmentWeather((double) units * 1.5 + 15.9, (double) units * 1.26 + 17.5, (double) units * 1.96 + 24.4, (double) units * 2.16 + 26.3);
        score += (long) turnBufferMinCharterGateAssignmentWeatherRes;
        long excessCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentJob.excessCharterGateAssignmentDispatch(new ArrayList<>(List.of(9L, 44L, 11L, 51L, 14L)), 2561L);
        score += excessCharterGateAssignmentDispatchRes;
        long cappedAverageCharterGateAssignmentRes = VTSCharterGateAssignment.cappedAverageCharterGateAssignment(new ArrayList<>(List.of(42L, 12L, 77L)), new ArrayList<>(List.of(45L, 80L, 61L, 6L, 74L)));
        score += cappedAverageCharterGateAssignmentRes;
        boolean screenCharterGateAssignmentLoadRes = VTSCharterGateAssignmentValidator.screenCharterGateAssignmentLoad(45L, 680L);
        if (screenCharterGateAssignmentLoadRes) score += 8L;
        long envelopeSumCharterGateAssignmentHoldRes = VTSCharterGateAssignmentAdapter.envelopeSumCharterGateAssignmentHold(new ArrayList<>(List.of(units * 3L + 28L, units * 7L + 20L, units * 9L + 14L, units * 3L + 8L, units * 1L + 20L)));
        score += envelopeSumCharterGateAssignmentHoldRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterGateAssignmentDispatchNotesRes = VTSCharterGateAssignmentValidator.vetCharterGateAssignmentDispatchNotes(2349L, 2596L);
        notes = notes + ("," + vetCharterGateAssignmentDispatchNotesRes);
        boolean checkWindowCharterGateAssignmentRes = VTSCharterGateAssignment.checkWindowCharterGateAssignment(843L, 2417L, 2858L);
        if (checkWindowCharterGateAssignmentRes) score += 2L;
        long quoteCharterGateAssignmentTurnRatioRes = VTSCharterGateAssignment.quoteCharterGateAssignmentTurnRatio(1129L);
        score += quoteCharterGateAssignmentTurnRatioRes;
        String wrapCharterGateAssignmentMealRes = VTSCharterGateAssignmentAdapter.wrapCharterGateAssignmentMeal("PALLET", 1343L);
        notes = notes + (";" + wrapCharterGateAssignmentMealRes);
        String handleCharterGateAssignmentFuelRes = VTSCharterGateAssignmentHandler.handleCharterGateAssignmentFuel("unknown", units * 5L + 10L);
        notes = notes + (";" + handleCharterGateAssignmentFuelRes);
        long longestStreakCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentJob.longestStreakCharterGateAssignmentDispatch(new ArrayList<>(List.of(units * 5L + 25L, units * 2L + 35L, units * 9L + 35L, units * 3L + 3L, units * 5L + 7L)), units * 9L + 20L);
        score += longestStreakCharterGateAssignmentDispatchRes;
        long ladderCharterGateAssignmentChargeRes = VTSCharterGateAssignment.ladderCharterGateAssignmentCharge(units * 2L + 22L, units * 1L + 11L);
        score += ladderCharterGateAssignmentChargeRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterGateAssignmentTurnRes = VTSCharterGateAssignmentAdapter.envelopeSumCharterGateAssignmentTurn(new ArrayList<>(List.of(units * 9L + 22L, units * 1L + 5L, units * 5L + 32L, units * 2L + 19L, units * 3L + 30L)));
        score += envelopeSumCharterGateAssignmentTurnRes;
        boolean vetCharterGateAssignmentCargoRes = VTSCharterGateAssignmentValidator.vetCharterGateAssignmentCargo(34L, 1909L);
        if (vetCharterGateAssignmentCargoRes) score += 2L;
        String summaryCharterGateAssignmentStandRes = VTSCharterGateAssignmentMapper.summaryCharterGateAssignmentStand("", units * 2L + 21L);
        notes = notes + ("/" + summaryCharterGateAssignmentStandRes);
        long absorbCharterGateAssignmentBagAmountRes = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentBagAmount("unknown", 2012L, 1722L);
        score += absorbCharterGateAssignmentBagAmountRes;
        String rateCharterGateAssignmentRerouteMemberRes = VTSCharterGateAssignmentPolicy.rateCharterGateAssignmentRerouteMember(units * 1L + 12L, units * 8L + 13L, (units % 2L) == 0L);
        notes = notes + (";" + rateCharterGateAssignmentRerouteMemberRes);
        long batchCountCharterGateAssignmentLoadRes = VTSCharterGateAssignmentJob.batchCountCharterGateAssignmentLoad(new ArrayList<>(List.of(2L, 26L, 87L)), 332L);
        score += batchCountCharterGateAssignmentLoadRes;
        String negotiateCharterGateAssignmentBagRes = VTSCharterGateAssignmentAdapter.negotiateCharterGateAssignmentBag(647L, "FUEL");
        notes = notes + ("/" + negotiateCharterGateAssignmentBagRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterGateAssignmentLoadRes = VTSCharterGateAssignmentCalc.crewDutyHoursCharterGateAssignmentLoad((double) units * 1.27 + 29.0, (double) units * 0.65 + 13.2, (double) units * 1.25 + 9.5);
        score += (long) crewDutyHoursCharterGateAssignmentLoadRes;
        List<Long> apportionCharterGateAssignmentLinesRes = VTSCharterGateAssignment.apportionCharterGateAssignmentLines(1622L, new ArrayList<>(List.of(26L, 25L, 61L)));
        score += apportionCharterGateAssignmentLinesRes.size();
        long tallyCharterGateAssignmentUpliftRateRes = VTSCharterGateAssignment.tallyCharterGateAssignmentUpliftRate(1821L);
        score += tallyCharterGateAssignmentUpliftRateRes;
        String auditCharterGateAssignmentBoardingRes = VTSCharterGateAssignmentAuditHook.auditCharterGateAssignmentBoarding(caseId + "-a", caseId + "-d", units * 9L + 20L, units * 9L + 12L);
        notes = notes + ("|" + auditCharterGateAssignmentBoardingRes);
        long decodeCharterGateAssignmentDispatchRes = VTSCharterGateAssignmentAdapter.decodeCharterGateAssignmentDispatch("STAND");
        score += decodeCharterGateAssignmentDispatchRes;
        String exportCharterGateAssignmentGateRes = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentGate(units * 9L + 29L, "B2");
        notes = notes + (";" + exportCharterGateAssignmentGateRes);
        String absorbCharterGateAssignmentDeiceRes = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentDeice("lounge", 842L);
        notes = notes + (";" + absorbCharterGateAssignmentDeiceRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterGateAssignmentTurnRes = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentTurn(units * 2L + 23L, "B2");
        notes = notes + ("|" + exportCharterGateAssignmentTurnRes);
        long checkDigitCharterGateAssignmentRes = VTSCharterGateAssignment.checkDigitCharterGateAssignment(1662L);
        score += checkDigitCharterGateAssignmentRes;
        String labelCharterGateAssignmentSlottingRes = VTSCharterGateAssignmentMapper.labelCharterGateAssignmentSlotting(units * 1L + 11L, "A1");
        notes = notes + ("," + labelCharterGateAssignmentSlottingRes);
        String absorbCharterGateAssignmentManifestStrictRes = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentManifestStrict("free", 676L, 18L);
        notes = notes + ("," + absorbCharterGateAssignmentManifestStrictRes);
        String inspectCharterGateAssignmentPushbackNotesRes = VTSCharterGateAssignmentValidator.inspectCharterGateAssignmentPushbackNotes(779L, 1706L);
        notes = notes + ("," + inspectCharterGateAssignmentPushbackNotesRes);
        String rateCharterGateAssignmentKioskScoreRes = VTSCharterGateAssignmentPolicy.rateCharterGateAssignmentKioskScore(units * 7L + 29L, units * 9L + 4L, units * 7L + 31L);
        notes = notes + ("|" + rateCharterGateAssignmentKioskScoreRes);
        double crewDutyHoursCharterGateAssignmentCargoRes = VTSCharterGateAssignmentCalc.crewDutyHoursCharterGateAssignmentCargo((double) units * 0.96 + 8.0, (double) units * 0.57 + 24.4, (double) units * 3.0 + 13.6);
        score += (long) crewDutyHoursCharterGateAssignmentCargoRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountCharterGateAssignmentRes = VTSCharterGateAssignment.discountCharterGateAssignment(1065L, 1323L, false);
        score += discountCharterGateAssignmentRes;
        String windowNowCharterGateAssignmentSlottingRes = VTSCharterGateAssignmentSchedule.windowNowCharterGateAssignmentSlotting(1417L, 2616L);
        notes = notes + (";" + windowNowCharterGateAssignmentSlottingRes);
        long steadyBandCharterGateAssignmentRes = VTSCharterGateAssignment.steadyBandCharterGateAssignment(units * 6L + 20L, units * 5L + 33L);
        score += steadyBandCharterGateAssignmentRes;
        String snapshotCharterGateAssignmentUpliftRes = VTSCharterGateAssignmentMapper.snapshotCharterGateAssignmentUplift("B2", units * 9L + 30L);
        notes = notes + ("|" + snapshotCharterGateAssignmentUpliftRes);
        String settledStateCharterGateAssignmentRes = VTSCharterGateAssignment.settledStateCharterGateAssignment(new ArrayList<>(List.of(units * 3L + 35L, units * 5L + 28L, units * 7L + 28L, units * 2L + 28L)));
        notes = notes + ("," + settledStateCharterGateAssignmentRes);
        String screenCharterGateAssignmentPalletVerdictRes = VTSCharterGateAssignmentValidator.screenCharterGateAssignmentPalletVerdict(units * 6L + 1L, units * 8L + 12L);
        notes = notes + ("/" + screenCharterGateAssignmentPalletVerdictRes);
        String judgeCharterGateAssignmentDeiceScoreRes = VTSCharterGateAssignmentPolicy.judgeCharterGateAssignmentDeiceScore(2574L, 2582L, 1346L);
        notes = notes + ("|" + judgeCharterGateAssignmentDeiceScoreRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterGateAssignmentPalletRes = VTSCharterGateAssignmentSchedule.windowNowCharterGateAssignmentPallet(units * 1L + 20L, units * 8L + 33L);
        notes = notes + ("|" + windowNowCharterGateAssignmentPalletRes);
        List<Long> tallyBandsCharterGateAssignmentRampRes = VTSCharterGateAssignmentJob.tallyBandsCharterGateAssignmentRamp(new ArrayList<>(List.of(units * 1L + 13L, units * 9L + 28L, units * 8L + 23L, units * 7L + 29L, units * 5L + 13L)));
        score += tallyBandsCharterGateAssignmentRampRes.size();
        long modularCharterGateAssignmentKeyRes = VTSCharterGateAssignment.modularCharterGateAssignmentKey(1174L);
        score += modularCharterGateAssignmentKeyRes;
        boolean screenCharterGateAssignmentUpgradeOkRes = VTSCharterGateAssignmentValidator.screenCharterGateAssignmentUpgradeOk(units * 4L + 8L, units * 9L + 28L);
        if (screenCharterGateAssignmentUpgradeOkRes) score += 1L;
        String gradeCharterGateAssignmentRerouteLadderRes = VTSCharterGateAssignmentPolicy.gradeCharterGateAssignmentRerouteLadder(128L, 122L);
        notes = notes + ("/" + gradeCharterGateAssignmentRerouteLadderRes);
        long pointsLoadingCharterGateAssignmentRes = VTSCharterGateAssignment.pointsLoadingCharterGateAssignment(2732L, 2324L);
        score += pointsLoadingCharterGateAssignmentRes;
        List<Long> tallyBandsCharterGateAssignmentBeltRes = VTSCharterGateAssignmentJob.tallyBandsCharterGateAssignmentBelt(new ArrayList<>(List.of(units * 6L + 30L, units * 7L + 16L, units * 4L + 28L)));
        score += tallyBandsCharterGateAssignmentBeltRes.size();
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterGateAssignmentCrewAmountRes = VTSCharterGateAssignmentHandler.reactCharterGateAssignmentCrewAmount("confirm", 1751L, 1752L);
        score += reactCharterGateAssignmentCrewAmountRes;
        String severityCharterGateAssignmentWeatherRes = VTSCharterGateAssignmentAuditHook.severityCharterGateAssignmentWeather(caseId + "-b", units * 6L + 27L, units * 1L + 23L);
        notes = notes + (";" + severityCharterGateAssignmentWeatherRes);
        long batchCountCharterGateAssignmentGalleyRes = VTSCharterGateAssignmentJob.batchCountCharterGateAssignmentGalley(new ArrayList<>(List.of(67L, 84L, 43L, 83L, 29L)), 959L);
        score += batchCountCharterGateAssignmentGalleyRes;
        String negotiateCharterGateAssignmentTurnRes = VTSCharterGateAssignmentAdapter.negotiateCharterGateAssignmentTurn(534L, "RADAR");
        notes = notes + ("|" + negotiateCharterGateAssignmentTurnRes);
        String validateCharterGateAssignmentFareNotesRes = VTSCharterGateAssignmentValidator.validateCharterGateAssignmentFareNotes(units * 5L + 12L, units * 6L + 20L);
        notes = notes + (";" + validateCharterGateAssignmentFareNotesRes);
        long envelopeSumCharterGateAssignmentLoadRes = VTSCharterGateAssignmentAdapter.envelopeSumCharterGateAssignmentLoad(new ArrayList<>(List.of(31L, 40L, 55L, 82L, 87L)));
        score += envelopeSumCharterGateAssignmentLoadRes;
        String calendarCharterGateAssignmentRes = VTSCharterGateAssignment.calendarCharterGateAssignment(416L, 2L);
        notes = notes + ("/" + calendarCharterGateAssignmentRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterGateAssignmentSlottingRes = VTSCharterGateAssignmentCalc.tripFuelKgCharterGateAssignmentSlotting((double) units * 3.59 + 27.5, (double) units * 0.82 + 18.9, (double) units * 1.2 + 20.7, (double) units * 3.74 + 10.9);
        score += (long) tripFuelKgCharterGateAssignmentSlottingRes;
        String negotiateCharterGateAssignmentPalletRes = VTSCharterGateAssignmentAdapter.negotiateCharterGateAssignmentPallet(2931L, "TOW");
        notes = notes + ("|" + negotiateCharterGateAssignmentPalletRes);
        long bucketCharterGateAssignmentRes = VTSCharterGateAssignment.bucketCharterGateAssignment(units * 5L + 29L, units * 7L + 3L);
        score += bucketCharterGateAssignmentRes;
        String exportCharterGateAssignmentUpgradeRes = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentUpgrade("B2", units * 2L + 21L);
        notes = notes + (";" + exportCharterGateAssignmentUpgradeRes);
        String stampCharterGateAssignmentRes = VTSCharterGateAssignment.stampCharterGateAssignment("ops", "ops", 168L, 1176L);
        notes = notes + ("|" + stampCharterGateAssignmentRes);
        long collapseRepeatsCharterGateAssignmentSlotRes = VTSCharterGateAssignmentJob.collapseRepeatsCharterGateAssignmentSlot(new ArrayList<>(List.of(units * 7L + 13L, units * 4L + 29L, units * 1L + 12L)));
        score += collapseRepeatsCharterGateAssignmentSlotRes;
        long validateCharterGateAssignmentHoldErrorsRes = VTSCharterGateAssignmentValidator.validateCharterGateAssignmentHoldErrors(units * 4L + 5L, units * 5L + 29L);
        score += validateCharterGateAssignmentHoldErrorsRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterGateAssignmentBlockRes = VTSCharterGateAssignmentJob.batchCountCharterGateAssignmentBlock(new ArrayList<>(List.of(28L, 59L, 85L, 4L, 89L)), 1145L);
        score += batchCountCharterGateAssignmentBlockRes;
        String summaryCharterGateAssignmentHangarRes = VTSCharterGateAssignmentMapper.summaryCharterGateAssignmentHangar(units * 8L + 29L, "A1");
        notes = notes + ("/" + summaryCharterGateAssignmentHangarRes);
        String auditCharterGateAssignmentRadarRes = VTSCharterGateAssignmentAuditHook.auditCharterGateAssignmentRadar("batch", "ops", 591L, 1528L);
        notes = notes + ("/" + auditCharterGateAssignmentRadarRes);
        String routeCharterGateAssignmentTurnTreeRes = VTSCharterGateAssignmentPolicy.routeCharterGateAssignmentTurnTree(984L, 244L, 326L);
        notes = notes + ("|" + routeCharterGateAssignmentTurnTreeRes);
        List<Long> tallyBandsCharterGateAssignmentBagRes = VTSCharterGateAssignmentJob.tallyBandsCharterGateAssignmentBag(new ArrayList<>(List.of(units * 1L + 17L, units * 7L + 14L, units * 2L + 4L)));
        score += tallyBandsCharterGateAssignmentBagRes.size();
        long respondCharterGateAssignmentRerouteWeightRes = VTSCharterGateAssignmentHandler.respondCharterGateAssignmentRerouteWeight("swap", units * 3L + 5L, units * 6L + 21L);
        score += respondCharterGateAssignmentRerouteWeightRes;
        String routeCharterGateAssignmentPaxLadderRes = VTSCharterGateAssignmentPolicy.routeCharterGateAssignmentPaxLadder(2700L, 761L);
        notes = notes + (";" + routeCharterGateAssignmentPaxLadderRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForCharterGateAssignmentRes = VTSCharterGateAssignment.approvalForCharterGateAssignment(units * 2L + 33L, units * 2L + 26L);
        score += approvalForCharterGateAssignmentRes;
        long absorbCharterGateAssignmentCabinAmountRes = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentCabinAmount("swap", 1176L, 1128L);
        score += absorbCharterGateAssignmentCabinAmountRes;
        String stateOfServiceCharterGateAssignmentRes = VTSCharterGateAssignment.stateOfServiceCharterGateAssignment(units * 4L + 3L, units * 4L + 33L);
        notes = notes + ("|" + stateOfServiceCharterGateAssignmentRes);
        String stampCharterGateAssignmentSlottingRes = VTSCharterGateAssignmentAuditHook.stampCharterGateAssignmentSlotting(caseId + "-c", caseId + "-a", units * 3L + 35L, units * 7L + 9L);
        notes = notes + ("/" + stampCharterGateAssignmentSlottingRes);
        long checkCharterGateAssignmentBoardingMaskRes = VTSCharterGateAssignmentValidator.checkCharterGateAssignmentBoardingMask(units * 2L + 28L, units * 1L + 2L);
        score += checkCharterGateAssignmentBoardingMaskRes;
        long longestStreakCharterGateAssignmentCrewRes = VTSCharterGateAssignmentJob.longestStreakCharterGateAssignmentCrew(new ArrayList<>(List.of(51L, 70L, 74L, 29L)), 1073L);
        score += longestStreakCharterGateAssignmentCrewRes;
        String routeCharterGateAssignmentTurnScoreRes = VTSCharterGateAssignmentPolicy.routeCharterGateAssignmentTurnScore(519L, 2887L, 1985L);
        notes = notes + ("/" + routeCharterGateAssignmentTurnScoreRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterGateAssignmentPaxRes = VTSCharterGateAssignmentAdapter.wrapCharterGateAssignmentPax("??", 2523L);
        notes = notes + (";" + wrapCharterGateAssignmentPaxRes);
        String trailCharterGateAssignmentGalleyRes = VTSCharterGateAssignmentAuditHook.trailCharterGateAssignmentGalley("agent", "desk", 758L, 562L);
        notes = notes + (";" + trailCharterGateAssignmentGalleyRes);
        String windowForCharterGateAssignmentRes = VTSCharterGateAssignment.windowForCharterGateAssignment(432L, 4L);
        notes = notes + ("/" + windowForCharterGateAssignmentRes);
        String slotForCharterGateAssignmentRes = VTSCharterGateAssignment.slotForCharterGateAssignment(422L, 5L);
        notes = notes + ("/" + slotForCharterGateAssignmentRes);
        long envelopeSumCharterGateAssignmentPaxRes = VTSCharterGateAssignmentAdapter.envelopeSumCharterGateAssignmentPax(new ArrayList<>(List.of(units * 5L + 35L, units * 9L + 5L, units * 7L + 5L, units * 3L + 29L)));
        score += envelopeSumCharterGateAssignmentPaxRes;
        long windowCharterGateAssignmentMeanRes = VTSCharterGateAssignment.windowCharterGateAssignmentMean(new ArrayList<>(List.of(units * 8L + 27L, units * 4L + 24L, units * 4L + 27L, units * 9L + 16L)), units * 4L + 30L);
        score += windowCharterGateAssignmentMeanRes;
        String decideCharterGateAssignmentConnectLadderRes = VTSCharterGateAssignmentPolicy.decideCharterGateAssignmentConnectLadder(1630L, 150L);
        notes = notes + ("," + decideCharterGateAssignmentConnectLadderRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterGateAssignmentRadarRes = VTSCharterGateAssignmentCalc.takeoffMassKgCharterGateAssignmentRadar((double) units * 1.93 + 26.7, (double) units * 2.77 + 17.6, (double) units * 1.65 + 8.0, (double) units * 1.78 + 27.1);
        score += (long) takeoffMassKgCharterGateAssignmentRadarRes;
        long decayedCharterGateAssignmentBalanceRes = VTSCharterGateAssignment.decayedCharterGateAssignmentBalance(1312L, 2995L);
        score += decayedCharterGateAssignmentBalanceRes;
        long spreadOfCharterGateAssignmentBlockRes = VTSCharterGateAssignmentJob.spreadOfCharterGateAssignmentBlock(new ArrayList<>(List.of(units * 6L + 37L, units * 6L + 16L, units * 2L + 9L, units * 8L + 2L, units * 5L + 24L)));
        score += spreadOfCharterGateAssignmentBlockRes;
        String auditCharterGateAssignmentWeatherRes = VTSCharterGateAssignmentAuditHook.auditCharterGateAssignmentWeather(caseId + "-a", caseId + "-a", units * 8L + 39L, units * 9L + 10L);
        notes = notes + ("," + auditCharterGateAssignmentWeatherRes);
        String negotiateCharterGateAssignmentFuelRes = VTSCharterGateAssignmentAdapter.negotiateCharterGateAssignmentFuel(1156L, "MANIFEST");
        notes = notes + (";" + negotiateCharterGateAssignmentFuelRes);
        long staggerCharterGateAssignmentRes = VTSCharterGateAssignment.staggerCharterGateAssignment(units * 7L + 40L, units * 5L + 33L, units * 8L + 21L);
        score += staggerCharterGateAssignmentRes;
        long collapseRepeatsCharterGateAssignmentCrewRes = VTSCharterGateAssignmentJob.collapseRepeatsCharterGateAssignmentCrew(new ArrayList<>(List.of(units * 4L + 29L, units * 8L + 24L, units * 4L + 33L)));
        score += collapseRepeatsCharterGateAssignmentCrewRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterGateAssignment review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCharterGateAssignmentGalleyScoreRes = VTSCharterGateAssignmentPolicy.judgeCharterGateAssignmentGalleyScore(units * 9L + 3L, units * 2L + 5L, units * 7L + 9L);
        notes = notes + ("," + judgeCharterGateAssignmentGalleyScoreRes);
        long batchCountCharterGateAssignmentBagRes = VTSCharterGateAssignmentJob.batchCountCharterGateAssignmentBag(new ArrayList<>(List.of(29L, 9L, 59L, 80L)), 538L);
        score += batchCountCharterGateAssignmentBagRes;
        long runningBalanceCharterGateAssignmentPaxRes = VTSCharterGateAssignmentJob.runningBalanceCharterGateAssignmentPax(new ArrayList<>(List.of(85L, 60L, 7L, 52L, 29L)), 1794L);
        score += runningBalanceCharterGateAssignmentPaxRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterGateAssignment(String caseId, long units) {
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
