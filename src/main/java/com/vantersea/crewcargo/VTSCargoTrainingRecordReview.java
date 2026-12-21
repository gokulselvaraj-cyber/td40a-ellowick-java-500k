package com.vantersea.crewcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoTrainingRecord: runs every rule and layer of the entity in steps. */
public final class VTSCargoTrainingRecordReview {
    private VTSCargoTrainingRecordReview() {}

    // CargoTrainingRecord review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoTrainingRecordMealLadderRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordMealLadder(units * 4L + 9L, units * 4L + 7L);
        notes = notes + ("|" + rateCargoTrainingRecordMealLadderRes);
        long absorbCargoTrainingRecordSlottingWeightRes = VTSCargoTrainingRecordHandler.absorbCargoTrainingRecordSlottingWeight("miss", units * 5L + 9L, units * 5L + 25L);
        score += absorbCargoTrainingRecordSlottingWeightRes;
        double crewDutyHoursCargoTrainingRecordCrewRes = VTSCargoTrainingRecordCalc.crewDutyHoursCargoTrainingRecordCrew((double) units * 1.36 + 13.0, (double) units * 1.66 + 16.4, (double) units * 1.72 + 9.5);
        score += (long) crewDutyHoursCargoTrainingRecordCrewRes;
        long receiveCargoTrainingRecordTailAmountRes = VTSCargoTrainingRecordHandler.receiveCargoTrainingRecordTailAmount("unknown", units * 6L + 10L, units * 4L + 11L);
        score += receiveCargoTrainingRecordTailAmountRes;
        String digestCargoTrainingRecordBoardingRes = VTSCargoTrainingRecordMapper.digestCargoTrainingRecordBoarding(units * 6L + 36L, "B2");
        notes = notes + (";" + digestCargoTrainingRecordBoardingRes);
        String decideCargoTrainingRecordSlottingLadderRes = VTSCargoTrainingRecordPolicy.decideCargoTrainingRecordSlottingLadder(233L, 800L);
        notes = notes + ("," + decideCargoTrainingRecordSlottingLadderRes);
        String stampCargoTrainingRecordTaxiRes = VTSCargoTrainingRecordAuditHook.stampCargoTrainingRecordTaxi(caseId + "-b", caseId + "-d", units * 7L + 34L, units * 7L + 32L);
        notes = notes + ("/" + stampCargoTrainingRecordTaxiRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean enforceCargoTrainingRecordLimitRes = VTSCargoTrainingRecord.enforceCargoTrainingRecordLimit(15.6, 55.2, 13.9);
        if (enforceCargoTrainingRecordLimitRes) score += 5L;
        String reactCargoTrainingRecordFuelRes = VTSCargoTrainingRecordHandler.reactCargoTrainingRecordFuel("miss", units * 5L + 1L);
        notes = notes + ("," + reactCargoTrainingRecordFuelRes);
        String windowNowCargoTrainingRecordBeltRes = VTSCargoTrainingRecordSchedule.windowNowCargoTrainingRecordBelt(137L, 1983L);
        notes = notes + (";" + windowNowCargoTrainingRecordBeltRes);
        String classifyCargoTrainingRecordTurnMemberRes = VTSCargoTrainingRecordPolicy.classifyCargoTrainingRecordTurnMember(units * 8L + 34L, units * 9L + 11L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCargoTrainingRecordTurnMemberRes);
        long missedRunsCargoTrainingRecordBoardingRes = VTSCargoTrainingRecordSchedule.missedRunsCargoTrainingRecordBoarding(44L, 2464L);
        score += missedRunsCargoTrainingRecordBoardingRes;
        double yieldPerMileCargoTrainingRecordGateRes = VTSCargoTrainingRecordCalc.yieldPerMileCargoTrainingRecordGate((double) units * 0.62 + 8.3, (double) units * 2.31 + 13.7);
        score += (long) yieldPerMileCargoTrainingRecordGateRes;
        String encodeCargoTrainingRecordSlotBeltRes = VTSCargoTrainingRecordAdapter.encodeCargoTrainingRecordSlotBelt(43L);
        notes = notes + ("|" + encodeCargoTrainingRecordSlotBeltRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCargoTrainingRecordRerouteRes = VTSCargoTrainingRecordCalc.yieldPerMileCargoTrainingRecordReroute((double) units * 2.2 + 12.2, (double) units * 2.63 + 18.3);
        score += (long) yieldPerMileCargoTrainingRecordRerouteRes;
        String labelCargoTrainingRecordRadarRes = VTSCargoTrainingRecordMapper.labelCargoTrainingRecordRadar("A1", units * 9L + 1L);
        notes = notes + (";" + labelCargoTrainingRecordRadarRes);
        double ancillaryShareCargoTrainingRecordStandRes = VTSCargoTrainingRecordCalc.ancillaryShareCargoTrainingRecordStand((double) units * 3.15 + 18.0, (double) units * 2.7 + 15.0);
        score += (long) ancillaryShareCargoTrainingRecordStandRes;
        double reserveFuelKgCargoTrainingRecordBlockRes = VTSCargoTrainingRecordCalc.reserveFuelKgCargoTrainingRecordBlock((double) units * 3.28 + 7.2, (double) units * 3.17 + 13.9, (double) units * 1.66 + 20.4);
        score += (long) reserveFuelKgCargoTrainingRecordBlockRes;
        String negotiateCargoTrainingRecordSlottingRes = VTSCargoTrainingRecordAdapter.negotiateCargoTrainingRecordSlotting(2099L, "BLOCK");
        notes = notes + (";" + negotiateCargoTrainingRecordSlottingRes);
        boolean isDueCargoTrainingRecordSlottingRes = VTSCargoTrainingRecordSchedule.isDueCargoTrainingRecordSlotting(1876L, 2057L, 647L);
        if (isDueCargoTrainingRecordSlottingRes) score += 2L;
        long weighCargoTrainingRecordPriorityRes = VTSCargoTrainingRecord.weighCargoTrainingRecordPriority(units * 8L + 3L, units * 8L + 18L, units * 3L + 28L, (units % 2L) == 0L);
        score += weighCargoTrainingRecordPriorityRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoTrainingRecordPalletRes = VTSCargoTrainingRecordJob.chunkByLoadCargoTrainingRecordPallet(new ArrayList<>(List.of(4L, 81L, 56L, 45L, 7L)), 2628L);
        score += chunkByLoadCargoTrainingRecordPalletRes.size();
        long decodeCargoTrainingRecordHangarRes = VTSCargoTrainingRecordAdapter.decodeCargoTrainingRecordHangar("STAND");
        score += decodeCargoTrainingRecordHangarRes;
        String stampCargoTrainingRecordRes = VTSCargoTrainingRecord.stampCargoTrainingRecord(caseId + "-b", caseId + "-d", units * 7L + 7L, units * 1L + 10L);
        notes = notes + ("|" + stampCargoTrainingRecordRes);
        long backoffCargoTrainingRecordRes = VTSCargoTrainingRecord.backoffCargoTrainingRecord(2460L, 1962L, 118L);
        score += backoffCargoTrainingRecordRes;
        long runningBalanceCargoTrainingRecordTaxiRes = VTSCargoTrainingRecordJob.runningBalanceCargoTrainingRecordTaxi(new ArrayList<>(List.of(60L, 15L, 79L, 63L, 45L)), 2483L);
        score += runningBalanceCargoTrainingRecordTaxiRes;
        String summaryCargoTrainingRecordKioskRes = VTSCargoTrainingRecordMapper.summaryCargoTrainingRecordKiosk(units * 6L + 1L, "B2");
        notes = notes + (";" + summaryCargoTrainingRecordKioskRes);
        long envelopeSumCargoTrainingRecordBoardingRes = VTSCargoTrainingRecordAdapter.envelopeSumCargoTrainingRecordBoarding(new ArrayList<>(List.of(units * 1L + 15L, units * 2L + 9L, units * 2L + 22L)));
        score += envelopeSumCargoTrainingRecordBoardingRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCargoTrainingRecordDelayRes = VTSCargoTrainingRecord.penaltyCargoTrainingRecordDelay(units * 5L + 18L, units * 4L + 5L);
        score += penaltyCargoTrainingRecordDelayRes;
        long cappedAverageCargoTrainingRecordRes = VTSCargoTrainingRecord.cappedAverageCargoTrainingRecord(new ArrayList<>(List.of(58L, 22L, 30L, 67L)), new ArrayList<>(List.of(77L, 1L, 10L, 77L, 59L)));
        score += cappedAverageCargoTrainingRecordRes;
        double yieldPerMileCargoTrainingRecordMileageRes = VTSCargoTrainingRecordCalc.yieldPerMileCargoTrainingRecordMileage((double) units * 2.03 + 7.2, (double) units * 1.16 + 4.9);
        score += (long) yieldPerMileCargoTrainingRecordMileageRes;
        long spreadOfCargoTrainingRecordPushbackRes = VTSCargoTrainingRecordJob.spreadOfCargoTrainingRecordPushback(new ArrayList<>(List.of(20L, 41L, 74L, 15L)));
        score += spreadOfCargoTrainingRecordPushbackRes;
        long decayedCargoTrainingRecordBalanceRes = VTSCargoTrainingRecord.decayedCargoTrainingRecordBalance(353L, 2051L);
        score += decayedCargoTrainingRecordBalanceRes;
        String classifyCargoTrainingRecordBlockLadderRes = VTSCargoTrainingRecordPolicy.classifyCargoTrainingRecordBlockLadder(units * 2L + 11L, units * 9L + 7L);
        notes = notes + ("," + classifyCargoTrainingRecordBlockLadderRes);
        String validateCargoTrainingRecordBagVerdictRes = VTSCargoTrainingRecordValidator.validateCargoTrainingRecordBagVerdict(969L, 2151L);
        notes = notes + ("," + validateCargoTrainingRecordBagVerdictRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCargoTrainingRecordRes = VTSCargoTrainingRecord.steppedPenaltyCargoTrainingRecord(2134L, 2841L);
        score += steppedPenaltyCargoTrainingRecordRes;
        List<Long> spreadCargoTrainingRecordRes = VTSCargoTrainingRecord.spreadCargoTrainingRecord(28L, new ArrayList<>(List.of(45L, 17L, 33L, 26L, 56L)));
        score += spreadCargoTrainingRecordRes.size();
        List<Long> rationCargoTrainingRecordRes = VTSCargoTrainingRecord.rationCargoTrainingRecord(new ArrayList<>(List.of(units * 3L + 8L, units * 7L + 37L, units * 1L + 33L, units * 3L + 40L)), units * 1L + 22L);
        score += rationCargoTrainingRecordRes.size();
        String rateCargoTrainingRecordMileageScoreRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordMileageScore(966L, 2507L, 552L);
        notes = notes + ("/" + rateCargoTrainingRecordMileageScoreRes);
        double yieldPerMileCargoTrainingRecordHangarRes = VTSCargoTrainingRecordCalc.yieldPerMileCargoTrainingRecordHangar((double) units * 2.7 + 29.4, (double) units * 3.39 + 19.0);
        score += (long) yieldPerMileCargoTrainingRecordHangarRes;
        String exportCargoTrainingRecordRampRes = VTSCargoTrainingRecordMapper.exportCargoTrainingRecordRamp("B2", units * 5L + 36L);
        notes = notes + (";" + exportCargoTrainingRecordRampRes);
        boolean inspectCargoTrainingRecordPaxOkRes = VTSCargoTrainingRecordValidator.inspectCargoTrainingRecordPaxOk(547L, 683L);
        if (inspectCargoTrainingRecordPaxOkRes) score += 2L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoTrainingRecordTowRes = VTSCargoTrainingRecordAuditHook.stampCargoTrainingRecordTow("batch", "ops", 830L, 239L);
        notes = notes + ("|" + stampCargoTrainingRecordTowRes);
        long missedRunsCargoTrainingRecordFareRes = VTSCargoTrainingRecordSchedule.missedRunsCargoTrainingRecordFare(units * 4L + 12L, units * 2L + 27L);
        score += missedRunsCargoTrainingRecordFareRes;
        List<Long> allocateCargoTrainingRecordRes = VTSCargoTrainingRecord.allocateCargoTrainingRecord(490L, new ArrayList<>(List.of(21L, 33L, 79L, 32L, 2L)));
        score += allocateCargoTrainingRecordRes.size();
        long sampledSumCargoTrainingRecordFareRes = VTSCargoTrainingRecordJob.sampledSumCargoTrainingRecordFare(new ArrayList<>(List.of(units * 1L + 5L, units * 4L + 5L, units * 5L + 39L)));
        score += sampledSumCargoTrainingRecordFareRes;
        double deiceFluidLitresCargoTrainingRecordPaxRes = VTSCargoTrainingRecordCalc.deiceFluidLitresCargoTrainingRecordPax((double) units * 3.76 + 21.3, (double) units * 0.59 + 17.8, (double) units * 2.42 + 21.4);
        score += (long) deiceFluidLitresCargoTrainingRecordPaxRes;
        String stampCargoTrainingRecordRadarRes = VTSCargoTrainingRecordAuditHook.stampCargoTrainingRecordRadar("ops", "agent", 1099L, 968L);
        notes = notes + ("|" + stampCargoTrainingRecordRadarRes);
        double crewDutyHoursCargoTrainingRecordBeltRes = VTSCargoTrainingRecordCalc.crewDutyHoursCargoTrainingRecordBelt((double) units * 0.75 + 29.5, (double) units * 0.91 + 27.5, (double) units * 1.17 + 7.6);
        score += (long) crewDutyHoursCargoTrainingRecordBeltRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCargoTrainingRecordTurnRes = VTSCargoTrainingRecordSchedule.missedRunsCargoTrainingRecordTurn(1156L, 2899L);
        score += missedRunsCargoTrainingRecordTurnRes;
        boolean canProcessCargoTrainingRecordRes = VTSCargoTrainingRecord.canProcessCargoTrainingRecord(2588L, 2803L, 849L);
        if (canProcessCargoTrainingRecordRes) score += 8L;
        double yieldPerMileCargoTrainingRecordFuelRes = VTSCargoTrainingRecordCalc.yieldPerMileCargoTrainingRecordFuel((double) units * 1.54 + 5.5, (double) units * 1.3 + 18.1);
        score += (long) yieldPerMileCargoTrainingRecordFuelRes;
        String gradeCargoTrainingRecordCabinTreeRes = VTSCargoTrainingRecordPolicy.gradeCargoTrainingRecordCabinTree(1369L, 2580L, 2953L);
        notes = notes + ("|" + gradeCargoTrainingRecordCabinTreeRes);
        long bucketCargoTrainingRecordRes = VTSCargoTrainingRecord.bucketCargoTrainingRecord(563L, 951L);
        score += bucketCargoTrainingRecordRes;
        long tallyCargoTrainingRecordCabinWeightRes = VTSCargoTrainingRecord.tallyCargoTrainingRecordCabinWeight(units * 4L + 14L);
        score += tallyCargoTrainingRecordCabinWeightRes;
        double bagExcessFeeCargoTrainingRecordMealRes = VTSCargoTrainingRecordCalc.bagExcessFeeCargoTrainingRecordMeal((double) units * 2.31 + 24.9, (double) units * 0.67 + 25.9, (double) units * 1.34 + 24.3, (double) units * 2.27 + 27.3);
        score += (long) bagExcessFeeCargoTrainingRecordMealRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoTrainingRecordBagRes = VTSCargoTrainingRecordJob.spreadOfCargoTrainingRecordBag(new ArrayList<>(List.of(units * 5L + 29L, units * 7L + 12L, units * 4L + 18L, units * 5L + 10L, units * 3L + 8L)));
        score += spreadOfCargoTrainingRecordBagRes;
        double ancillaryShareCargoTrainingRecordPushbackRes = VTSCargoTrainingRecordCalc.ancillaryShareCargoTrainingRecordPushback((double) units * 2.36 + 1.6, (double) units * 1.65 + 6.2);
        score += (long) ancillaryShareCargoTrainingRecordPushbackRes;
        String classifyCargoTrainingRecordBeltTreeRes = VTSCargoTrainingRecordPolicy.classifyCargoTrainingRecordBeltTree(units * 6L + 40L, units * 8L + 24L, units * 3L + 38L);
        notes = notes + ("|" + classifyCargoTrainingRecordBeltTreeRes);
        String inspectCargoTrainingRecordCrewVerdictRes = VTSCargoTrainingRecordValidator.inspectCargoTrainingRecordCrewVerdict(1743L, 435L);
        notes = notes + ("/" + inspectCargoTrainingRecordCrewVerdictRes);
        long trendCargoTrainingRecordOutlookRes = VTSCargoTrainingRecord.trendCargoTrainingRecordOutlook(new ArrayList<>(List.of(82L, 46L, 60L, 71L)), 937L);
        score += trendCargoTrainingRecordOutlookRes;
        String snapshotCargoTrainingRecordKioskRes = VTSCargoTrainingRecordMapper.snapshotCargoTrainingRecordKiosk("B2", units * 1L + 7L);
        notes = notes + ("," + snapshotCargoTrainingRecordKioskRes);
        long staggerCargoTrainingRecordRes = VTSCargoTrainingRecord.staggerCargoTrainingRecord(688L, 455L, 2901L);
        score += staggerCargoTrainingRecordRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCargoTrainingRecordRes = VTSCargoTrainingRecord.parityCargoTrainingRecord(2390L);
        score += parityCargoTrainingRecordRes;
        long missedRunsCargoTrainingRecordLoungeRes = VTSCargoTrainingRecordSchedule.missedRunsCargoTrainingRecordLounge(2786L, 1556L);
        score += missedRunsCargoTrainingRecordLoungeRes;
        long validateCargoTrainingRecordTailMaskRes = VTSCargoTrainingRecordValidator.validateCargoTrainingRecordTailMask(units * 9L + 35L, units * 7L + 21L);
        score += validateCargoTrainingRecordTailMaskRes;
        String summaryCargoTrainingRecordPalletRes = VTSCargoTrainingRecordMapper.summaryCargoTrainingRecordPallet("", units * 9L + 20L);
        notes = notes + ("|" + summaryCargoTrainingRecordPalletRes);
        String encodeCargoTrainingRecordBeltRes = VTSCargoTrainingRecordAdapter.encodeCargoTrainingRecordBelt(units * 2L + 40L);
        notes = notes + ("/" + encodeCargoTrainingRecordBeltRes);
        String windowNowCargoTrainingRecordRadarRes = VTSCargoTrainingRecordSchedule.windowNowCargoTrainingRecordRadar(2064L, 236L);
        notes = notes + ("," + windowNowCargoTrainingRecordRadarRes);
        double reserveFuelKgCargoTrainingRecordSlotRes = VTSCargoTrainingRecordCalc.reserveFuelKgCargoTrainingRecordSlot((double) units * 1.5 + 17.4, (double) units * 3.81 + 2.0, (double) units * 1.56 + 14.4);
        score += (long) reserveFuelKgCargoTrainingRecordSlotRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCargoTrainingRecordHangarRes = VTSCargoTrainingRecordAdapter.envelopeSumCargoTrainingRecordHangar(new ArrayList<>(List.of(36L, 66L, 68L)));
        score += envelopeSumCargoTrainingRecordHangarRes;
        String hysteresisCargoTrainingRecordRes = VTSCargoTrainingRecord.hysteresisCargoTrainingRecord(units * 3L + 19L, caseId + "-d");
        notes = notes + ("|" + hysteresisCargoTrainingRecordRes);
        long nearestCargoTrainingRecordPointRes = VTSCargoTrainingRecord.nearestCargoTrainingRecordPoint(units * 5L + 11L, new ArrayList<>(List.of(units * 8L + 2L, units * 7L + 29L, units * 9L + 6L, units * 3L + 25L)));
        score += nearestCargoTrainingRecordPointRes;
        String respondCargoTrainingRecordDeiceRes = VTSCargoTrainingRecordHandler.respondCargoTrainingRecordDeice("miss", 1812L);
        notes = notes + (";" + respondCargoTrainingRecordDeiceRes);
        long validateCargoTrainingRecordTurnMaskRes = VTSCargoTrainingRecordValidator.validateCargoTrainingRecordTurnMask(units * 8L + 19L, units * 2L + 10L);
        score += validateCargoTrainingRecordTurnMaskRes;
        String absorbCargoTrainingRecordHangarStrictRes = VTSCargoTrainingRecordHandler.absorbCargoTrainingRecordHangarStrict("attend", 1804L, 16L);
        notes = notes + ("," + absorbCargoTrainingRecordHangarStrictRes);
        boolean isDueCargoTrainingRecordLoadRes = VTSCargoTrainingRecordSchedule.isDueCargoTrainingRecordLoad(units * 6L + 4L, units * 5L + 11L, units * 7L + 34L);
        if (isDueCargoTrainingRecordLoadRes) score += 3L;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long prorateCargoTrainingRecordDaysRes = VTSCargoTrainingRecord.prorateCargoTrainingRecordDays(2932L, 590L, 1445L);
        score += prorateCargoTrainingRecordDaysRes;
        boolean isDueCargoTrainingRecordRerouteRes = VTSCargoTrainingRecordSchedule.isDueCargoTrainingRecordReroute(1554L, 1276L, 1696L);
        if (isDueCargoTrainingRecordRerouteRes) score += 2L;
        double takeoffMassKgCargoTrainingRecordBeltRes = VTSCargoTrainingRecordCalc.takeoffMassKgCargoTrainingRecordBelt((double) units * 3.24 + 19.9, (double) units * 2.41 + 4.1, (double) units * 2.29 + 28.3, (double) units * 3.59 + 21.3);
        score += (long) takeoffMassKgCargoTrainingRecordBeltRes;
        String labelCargoTrainingRecordConnectRes = VTSCargoTrainingRecordMapper.labelCargoTrainingRecordConnect("B2", units * 9L + 3L);
        notes = notes + ("/" + labelCargoTrainingRecordConnectRes);
        long checkDigitCargoTrainingRecordRes = VTSCargoTrainingRecord.checkDigitCargoTrainingRecord(186L);
        score += checkDigitCargoTrainingRecordRes;
        String viewCargoTrainingRecordBagRes = VTSCargoTrainingRecordMapper.viewCargoTrainingRecordBag("", units * 8L + 9L);
        notes = notes + (";" + viewCargoTrainingRecordBagRes);
        boolean isEligibleCargoTrainingRecordRes = VTSCargoTrainingRecord.isEligibleCargoTrainingRecord(units * 1L + 7L, units * 9L + 13L, units * 6L + 37L);
        if (isEligibleCargoTrainingRecordRes) score += 5L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCargoTrainingRecordTaxiMaskRes = VTSCargoTrainingRecordValidator.screenCargoTrainingRecordTaxiMask(2457L, 1181L);
        score += screenCargoTrainingRecordTaxiMaskRes;
        String gradeCargoTrainingRecordMealRes = VTSCargoTrainingRecordPolicy.gradeCargoTrainingRecordMeal(2417L, 1512L, 804L);
        notes = notes + ("/" + gradeCargoTrainingRecordMealRes);
        String respondCargoTrainingRecordHoldRes = VTSCargoTrainingRecordHandler.respondCargoTrainingRecordHold("expire", 2888L);
        notes = notes + (";" + respondCargoTrainingRecordHoldRes);
        String absorbCargoTrainingRecordManifestStrictRes = VTSCargoTrainingRecordHandler.absorbCargoTrainingRecordManifestStrict("miss", 447L, 37L);
        notes = notes + ("/" + absorbCargoTrainingRecordManifestStrictRes);
        long routeApprovalCargoTrainingRecordRes = VTSCargoTrainingRecord.routeApprovalCargoTrainingRecord(615L, 490L);
        score += routeApprovalCargoTrainingRecordRes;
        long runningBalanceCargoTrainingRecordTurnRes = VTSCargoTrainingRecordJob.runningBalanceCargoTrainingRecordTurn(new ArrayList<>(List.of(units * 8L + 37L, units * 7L + 33L, units * 4L + 39L, units * 8L + 5L, units * 2L + 38L)), units * 7L + 8L);
        score += runningBalanceCargoTrainingRecordTurnRes;
        boolean reactCargoTrainingRecordLoungeAcceptsRes = VTSCargoTrainingRecordHandler.reactCargoTrainingRecordLoungeAccepts("unknown", 27L, 2193L);
        if (reactCargoTrainingRecordLoungeAcceptsRes) score += 5L;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoTrainingRecordHoldRes = VTSCargoTrainingRecordAdapter.decodeCargoTrainingRecordHold("LOAD");
        score += decodeCargoTrainingRecordHoldRes;
        String gaugeCargoTrainingRecordFillRes = VTSCargoTrainingRecord.gaugeCargoTrainingRecordFill(units * 7L + 3L, units * 1L + 16L);
        notes = notes + ("|" + gaugeCargoTrainingRecordFillRes);
        String inspectCargoTrainingRecordSlottingNotesRes = VTSCargoTrainingRecordValidator.inspectCargoTrainingRecordSlottingNotes(1379L, 1056L);
        notes = notes + ("/" + inspectCargoTrainingRecordSlottingNotesRes);
        double turnBufferMinCargoTrainingRecordManifestRes = VTSCargoTrainingRecordCalc.turnBufferMinCargoTrainingRecordManifest((double) units * 1.87 + 2.0, (double) units * 3.77 + 6.7, (double) units * 1.27 + 29.2, (double) units * 2.91 + 20.2);
        score += (long) turnBufferMinCargoTrainingRecordManifestRes;
        long rankCargoTrainingRecordRes = VTSCargoTrainingRecord.rankCargoTrainingRecord(1004L, 928L, 1931L, false);
        score += rankCargoTrainingRecordRes;
        long spreadOfCargoTrainingRecordTowRes = VTSCargoTrainingRecordJob.spreadOfCargoTrainingRecordTow(new ArrayList<>(List.of(units * 1L + 24L, units * 8L + 27L, units * 6L + 26L)));
        score += spreadOfCargoTrainingRecordTowRes;
        long vetCargoTrainingRecordUpgradeErrorsRes = VTSCargoTrainingRecordValidator.vetCargoTrainingRecordUpgradeErrors(units * 5L + 21L, units * 9L + 21L);
        score += vetCargoTrainingRecordUpgradeErrorsRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoTrainingRecordTowRes = VTSCargoTrainingRecordJob.chunkByLoadCargoTrainingRecordTow(new ArrayList<>(List.of(13L, 41L, 60L)), 2814L);
        score += chunkByLoadCargoTrainingRecordTowRes.size();
        long missedRunsCargoTrainingRecordTaxiRes = VTSCargoTrainingRecordSchedule.missedRunsCargoTrainingRecordTaxi(units * 4L + 29L, units * 7L + 31L);
        score += missedRunsCargoTrainingRecordTaxiRes;
        long longestStreakCargoTrainingRecordConnectPalletRes = VTSCargoTrainingRecordJob.longestStreakCargoTrainingRecordConnectPallet(new ArrayList<>(List.of(units * 1L + 1L, units * 4L + 10L, units * 1L + 16L, units * 1L + 7L, units * 3L + 5L)), units * 2L + 8L);
        score += longestStreakCargoTrainingRecordConnectPalletRes;
        long runningBalanceCargoTrainingRecordConnectRes = VTSCargoTrainingRecordJob.runningBalanceCargoTrainingRecordConnect(new ArrayList<>(List.of(units * 9L + 6L, units * 4L + 10L, units * 9L + 27L, units * 2L + 38L)), units * 1L + 31L);
        score += runningBalanceCargoTrainingRecordConnectRes;
        long runningBalanceCargoTrainingRecordRerouteRes = VTSCargoTrainingRecordJob.runningBalanceCargoTrainingRecordReroute(new ArrayList<>(List.of(units * 9L + 21L, units * 8L + 23L, units * 9L + 5L, units * 4L + 32L, units * 1L + 30L)), units * 9L + 25L);
        score += runningBalanceCargoTrainingRecordRerouteRes;
        String trailCargoTrainingRecordKioskRes = VTSCargoTrainingRecordAuditHook.trailCargoTrainingRecordKiosk("ops", "batch", 2898L, 2956L);
        notes = notes + ("," + trailCargoTrainingRecordKioskRes);
        long unmatchedCargoTrainingRecordRes = VTSCargoTrainingRecord.unmatchedCargoTrainingRecord(new ArrayList<>(List.of(units * 6L + 10L, units * 9L + 17L, units * 4L + 39L, units * 6L + 16L)), new ArrayList<>(List.of(units * 5L + 39L, units * 6L + 38L, units * 4L + 18L, units * 7L + 16L, units * 2L + 12L)), units * 7L + 1L);
        score += unmatchedCargoTrainingRecordRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCargoTrainingRecordMileageTreeRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordMileageTree(110L, 2939L, 2903L);
        notes = notes + ("/" + rateCargoTrainingRecordMileageTreeRes);
        String rateCargoTrainingRecordLoungeLadderRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordLoungeLadder(1934L, 269L);
        notes = notes + ("|" + rateCargoTrainingRecordLoungeLadderRes);
        long longestStreakCargoTrainingRecordCabinRes = VTSCargoTrainingRecordJob.longestStreakCargoTrainingRecordCabin(new ArrayList<>(List.of(units * 5L + 20L, units * 8L + 35L, units * 4L + 34L, units * 2L + 38L, units * 9L + 32L)), units * 6L + 8L);
        score += longestStreakCargoTrainingRecordCabinRes;
        String negotiateCargoTrainingRecordWeatherRes = VTSCargoTrainingRecordAdapter.negotiateCargoTrainingRecordWeather(1551L, "CONNECT");
        notes = notes + ("|" + negotiateCargoTrainingRecordWeatherRes);
        long vetCargoTrainingRecordSlotErrorsRes = VTSCargoTrainingRecordValidator.vetCargoTrainingRecordSlotErrors(2522L, 2595L);
        score += vetCargoTrainingRecordSlotErrorsRes;
        List<Long> tallyBandsCargoTrainingRecordRadarRes = VTSCargoTrainingRecordJob.tallyBandsCargoTrainingRecordRadar(new ArrayList<>(List.of(75L, 74L, 11L, 40L)));
        score += tallyBandsCargoTrainingRecordRadarRes.size();
        boolean checkCargoTrainingRecordConnectOkRes = VTSCargoTrainingRecordValidator.checkCargoTrainingRecordConnectOk(819L, 1618L);
        if (checkCargoTrainingRecordConnectOkRes) score += 5L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoTrainingRecordCrewRes = VTSCargoTrainingRecordMapper.viewCargoTrainingRecordCrew(units * 3L + 35L, "A1");
        notes = notes + ("," + viewCargoTrainingRecordCrewRes);
        long collapseRepeatsCargoTrainingRecordBagRes = VTSCargoTrainingRecordJob.collapseRepeatsCargoTrainingRecordBag(new ArrayList<>(List.of(units * 8L + 29L, units * 5L + 34L, units * 3L + 6L)));
        score += collapseRepeatsCargoTrainingRecordBagRes;
        long checkCargoTrainingRecordLoungeErrorsRes = VTSCargoTrainingRecordValidator.checkCargoTrainingRecordLoungeErrors(units * 6L + 38L, units * 1L + 2L);
        score += checkCargoTrainingRecordLoungeErrorsRes;
        long excessCargoTrainingRecordRampRes = VTSCargoTrainingRecordJob.excessCargoTrainingRecordRamp(new ArrayList<>(List.of(units * 9L + 19L, units * 5L + 6L, units * 5L + 32L, units * 3L + 17L)), units * 2L + 22L);
        score += excessCargoTrainingRecordRampRes;
        long collapseRepeatsCargoTrainingRecordDispatchRes = VTSCargoTrainingRecordJob.collapseRepeatsCargoTrainingRecordDispatch(new ArrayList<>(List.of(units * 1L + 37L, units * 1L + 13L, units * 9L + 15L, units * 2L + 28L)));
        score += collapseRepeatsCargoTrainingRecordDispatchRes;
        long collapseRepeatsCargoTrainingRecordMileageRes = VTSCargoTrainingRecordJob.collapseRepeatsCargoTrainingRecordMileage(new ArrayList<>(List.of(units * 3L + 27L, units * 6L + 28L, units * 1L + 17L, units * 4L + 25L, units * 9L + 20L)));
        score += collapseRepeatsCargoTrainingRecordMileageRes;
        String handleCargoTrainingRecordPaxStrictRes = VTSCargoTrainingRecordHandler.handleCargoTrainingRecordPaxStrict("attend", 350L, 26L);
        notes = notes + ("/" + handleCargoTrainingRecordPaxStrictRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageCargoTrainingRecordWeightedRes = VTSCargoTrainingRecord.averageCargoTrainingRecordWeighted(new ArrayList<>(List.of(56L, 8L, 71L, 10L, 85L)), new ArrayList<>(List.of(10L, 4L, 40L, 61L, 14L)));
        score += averageCargoTrainingRecordWeightedRes;
        long handleCargoTrainingRecordCabinWeightRes = VTSCargoTrainingRecordHandler.handleCargoTrainingRecordCabinWeight("expire", 2500L, 994L);
        score += handleCargoTrainingRecordCabinWeightRes;
        long batchCountCargoTrainingRecordHoldRes = VTSCargoTrainingRecordJob.batchCountCargoTrainingRecordHold(new ArrayList<>(List.of(17L, 9L, 56L, 53L, 82L)), 2377L);
        score += batchCountCargoTrainingRecordHoldRes;
        String labelCargoTrainingRecordUpgradeRes = VTSCargoTrainingRecordMapper.labelCargoTrainingRecordUpgrade("", units * 7L + 10L);
        notes = notes + ("|" + labelCargoTrainingRecordUpgradeRes);
        String validateCargoTrainingRecordSlotNotesRes = VTSCargoTrainingRecordValidator.validateCargoTrainingRecordSlotNotes(1603L, 664L);
        notes = notes + ("/" + validateCargoTrainingRecordSlotNotesRes);
        long accrueLateCargoTrainingRecordRes = VTSCargoTrainingRecord.accrueLateCargoTrainingRecord(units * 8L + 28L, units * 7L + 36L);
        score += accrueLateCargoTrainingRecordRes;
        long weighCargoTrainingRecordAgingRes = VTSCargoTrainingRecord.weighCargoTrainingRecordAging(1976L, 2845L);
        score += weighCargoTrainingRecordAgingRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long splitCargoTrainingRecordFeeRes = VTSCargoTrainingRecord.splitCargoTrainingRecordFee(2741L, 1763L, 1007L);
        score += splitCargoTrainingRecordFeeRes;
        String gradeCargoTrainingRecordWeatherLadderRes = VTSCargoTrainingRecordPolicy.gradeCargoTrainingRecordWeatherLadder(units * 6L + 8L, units * 5L + 15L);
        notes = notes + ("," + gradeCargoTrainingRecordWeatherLadderRes);
        String classifyCargoTrainingRecordLoadRes = VTSCargoTrainingRecord.classifyCargoTrainingRecordLoad((double) units * 1.19 + 22.5, (double) units * 1.28 + 11.7, (double) units * 3.68 + 7.6);
        notes = notes + ("," + classifyCargoTrainingRecordLoadRes);
        double deiceFluidLitresCargoTrainingRecordCouponRes = VTSCargoTrainingRecordCalc.deiceFluidLitresCargoTrainingRecordCoupon((double) units * 3.78 + 5.6, (double) units * 3.36 + 13.6, (double) units * 3.65 + 2.0);
        score += (long) deiceFluidLitresCargoTrainingRecordCouponRes;
        String wrapCargoTrainingRecordGateRes = VTSCargoTrainingRecordAdapter.wrapCargoTrainingRecordGate("BLOCK", 1727L);
        notes = notes + ("," + wrapCargoTrainingRecordGateRes);
        String rateCargoTrainingRecordHoldScoreRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordHoldScore(179L, 2833L, 432L);
        notes = notes + ("," + rateCargoTrainingRecordHoldScoreRes);
        long excessCargoTrainingRecordTaxiRes = VTSCargoTrainingRecordJob.excessCargoTrainingRecordTaxi(new ArrayList<>(List.of(66L, 18L, 20L, 54L)), 521L);
        score += excessCargoTrainingRecordTaxiRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCargoTrainingRecordRes = VTSCargoTrainingRecord.withinLimitCargoTrainingRecord((double) units * 3.54 + 3.6, (double) units * 1.91 + 2.4, (double) units * 0.52 + 28.8);
        if (withinLimitCargoTrainingRecordRes) score += 5L;
        long respondCargoTrainingRecordRampWeightRes = VTSCargoTrainingRecordHandler.respondCargoTrainingRecordRampWeight("attend", 2228L, 86L);
        score += respondCargoTrainingRecordRampWeightRes;
        long bestOfferCargoTrainingRecordRes = VTSCargoTrainingRecord.bestOfferCargoTrainingRecord(units * 3L + 18L, units * 7L + 39L, (units % 2L) == 1L);
        score += bestOfferCargoTrainingRecordRes;
        long dominantCargoTrainingRecordLineRes = VTSCargoTrainingRecord.dominantCargoTrainingRecordLine(new ArrayList<>(List.of(units * 1L + 39L, units * 5L + 25L, units * 7L + 38L)), new ArrayList<>(List.of(units * 1L + 14L, units * 1L + 13L, units * 5L + 31L, units * 5L + 27L)));
        score += dominantCargoTrainingRecordLineRes;
        String encodeCargoTrainingRecordDeiceRes = VTSCargoTrainingRecordAdapter.encodeCargoTrainingRecordDeice(1438L);
        notes = notes + ("|" + encodeCargoTrainingRecordDeiceRes);
        String classifyCargoTrainingRecordApronTreeRes = VTSCargoTrainingRecordPolicy.classifyCargoTrainingRecordApronTree(2351L, 1400L, 631L);
        notes = notes + ("," + classifyCargoTrainingRecordApronTreeRes);
        String reactCargoTrainingRecordMealRes = VTSCargoTrainingRecordHandler.reactCargoTrainingRecordMeal("block", units * 6L + 39L);
        notes = notes + ("|" + reactCargoTrainingRecordMealRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoTrainingRecordRerouteRes = VTSCargoTrainingRecordAuditHook.stampCargoTrainingRecordReroute("batch", "agent", 1327L, 1955L);
        notes = notes + (";" + stampCargoTrainingRecordRerouteRes);
        String checkCargoTrainingRecordFuelNotesRes = VTSCargoTrainingRecordValidator.checkCargoTrainingRecordFuelNotes(units * 7L + 32L, units * 6L + 38L);
        notes = notes + ("|" + checkCargoTrainingRecordFuelNotesRes);
        String negotiateCargoTrainingRecordRampRes = VTSCargoTrainingRecordAdapter.negotiateCargoTrainingRecordRamp(2319L, "CARGO");
        notes = notes + ("/" + negotiateCargoTrainingRecordRampRes);
        long luhnCargoTrainingRecordReferenceRes = VTSCargoTrainingRecord.luhnCargoTrainingRecordReference(2264L);
        score += luhnCargoTrainingRecordReferenceRes;
        boolean inspectCargoTrainingRecordGateOkRes = VTSCargoTrainingRecordValidator.inspectCargoTrainingRecordGateOk(units * 7L + 11L, units * 9L + 16L);
        if (inspectCargoTrainingRecordGateOkRes) score += 8L;
        String windowForCargoTrainingRecordRes = VTSCargoTrainingRecord.windowForCargoTrainingRecord(units * 9L + 4L, units * 7L + 26L);
        notes = notes + ("|" + windowForCargoTrainingRecordRes);
        boolean screenCargoTrainingRecordCabinOkRes = VTSCargoTrainingRecordValidator.screenCargoTrainingRecordCabinOk(629L, 2534L);
        if (screenCargoTrainingRecordCabinOkRes) score += 6L;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoTrainingRecordBagRes = VTSCargoTrainingRecordAuditHook.auditCargoTrainingRecordBag(caseId + "-d", caseId + "-c", units * 6L + 12L, units * 7L + 4L);
        notes = notes + ("/" + auditCargoTrainingRecordBagRes);
        String digestCargoTrainingRecordMileageRes = VTSCargoTrainingRecordMapper.digestCargoTrainingRecordMileage(units * 8L + 33L, "");
        notes = notes + (";" + digestCargoTrainingRecordMileageRes);
        String rateCargoTrainingRecordDispatchLadderRes = VTSCargoTrainingRecordPolicy.rateCargoTrainingRecordDispatchLadder(units * 8L + 7L, units * 6L + 26L);
        notes = notes + ("/" + rateCargoTrainingRecordDispatchLadderRes);
        long nextOpenDayCargoTrainingRecordDispatchRes = VTSCargoTrainingRecordSchedule.nextOpenDayCargoTrainingRecordDispatch(units * 4L + 5L, new ArrayList<>(List.of(units * 5L + 7L, units * 1L + 18L, units * 3L + 14L)));
        score += nextOpenDayCargoTrainingRecordDispatchRes;
        boolean isDueCargoTrainingRecordGateRes = VTSCargoTrainingRecordSchedule.isDueCargoTrainingRecordGate(units * 9L + 14L, units * 5L + 1L, units * 2L + 27L);
        if (isDueCargoTrainingRecordGateRes) score += 1L;
        String classifyCargoTrainingRecordGalleyScoreRes = VTSCargoTrainingRecordPolicy.classifyCargoTrainingRecordGalleyScore(2004L, 2741L, 2046L);
        notes = notes + ("|" + classifyCargoTrainingRecordGalleyScoreRes);
        String checkCargoTrainingRecordTailVerdictRes = VTSCargoTrainingRecordValidator.checkCargoTrainingRecordTailVerdict(units * 5L + 1L, units * 1L + 26L);
        notes = notes + ("|" + checkCargoTrainingRecordTailVerdictRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoTrainingRecordTailRes = VTSCargoTrainingRecordAdapter.encodeCargoTrainingRecordTail(2704L);
        notes = notes + (";" + encodeCargoTrainingRecordTailRes);
        String routeCargoTrainingRecordRadarTreeRes = VTSCargoTrainingRecordPolicy.routeCargoTrainingRecordRadarTree(1612L, 690L, 2302L);
        notes = notes + ("," + routeCargoTrainingRecordRadarTreeRes);
        String routeCargoTrainingRecordHangarScoreRes = VTSCargoTrainingRecordPolicy.routeCargoTrainingRecordHangarScore(1157L, 1949L, 974L);
        notes = notes + ("/" + routeCargoTrainingRecordHangarScoreRes);
        long sampledSumCargoTrainingRecordDispatchRes = VTSCargoTrainingRecordJob.sampledSumCargoTrainingRecordDispatch(new ArrayList<>(List.of(units * 9L + 2L, units * 5L + 6L, units * 4L + 5L, units * 2L + 10L, units * 4L + 25L)));
        score += sampledSumCargoTrainingRecordDispatchRes;
        String respondCargoTrainingRecordDeiceStrictRes = VTSCargoTrainingRecordHandler.respondCargoTrainingRecordDeiceStrict("upgrade", 550L, 14L);
        notes = notes + ("," + respondCargoTrainingRecordDeiceStrictRes);
        String severityCargoTrainingRecordUpliftRes = VTSCargoTrainingRecordAuditHook.severityCargoTrainingRecordUplift("agent", 577L, 2624L);
        notes = notes + (";" + severityCargoTrainingRecordUpliftRes);
        double bagExcessFeeCargoTrainingRecordTurnRes = VTSCargoTrainingRecordCalc.bagExcessFeeCargoTrainingRecordTurn((double) units * 2.35 + 19.5, (double) units * 1.68 + 1.7, (double) units * 1.87 + 22.2, (double) units * 2.08 + 18.5);
        score += (long) bagExcessFeeCargoTrainingRecordTurnRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoTrainingRecordConnectRes = VTSCargoTrainingRecordJob.longestStreakCargoTrainingRecordConnect(new ArrayList<>(List.of(units * 4L + 12L, units * 7L + 27L, units * 9L + 11L)), units * 9L + 27L);
        score += longestStreakCargoTrainingRecordConnectRes;
        String inspectCargoTrainingRecordRadarNotesRes = VTSCargoTrainingRecordValidator.inspectCargoTrainingRecordRadarNotes(units * 1L + 30L, units * 9L + 40L);
        notes = notes + (";" + inspectCargoTrainingRecordRadarNotesRes);
        String snapshotCargoTrainingRecordLoadRes = VTSCargoTrainingRecordMapper.snapshotCargoTrainingRecordLoad(units * 1L + 36L, "B2");
        notes = notes + ("|" + snapshotCargoTrainingRecordLoadRes);
        String encodeCargoTrainingRecordSlotRes = VTSCargoTrainingRecordAdapter.encodeCargoTrainingRecordSlot(units * 4L + 9L);
        notes = notes + ("," + encodeCargoTrainingRecordSlotRes);
        long ageCargoTrainingRecordRes = VTSCargoTrainingRecord.ageCargoTrainingRecord(2317L, 2415L);
        score += ageCargoTrainingRecordRes;
        long forecastCargoTrainingRecordRecentRes = VTSCargoTrainingRecord.forecastCargoTrainingRecordRecent(new ArrayList<>(List.of(56L, 27L, 19L)));
        score += forecastCargoTrainingRecordRecentRes;
        String respondCargoTrainingRecordCrewRes = VTSCargoTrainingRecordHandler.respondCargoTrainingRecordCrew("meal", units * 6L + 31L);
        notes = notes + ("/" + respondCargoTrainingRecordCrewRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoTrainingRecord review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoTrainingRecordGateRes = VTSCargoTrainingRecordAdapter.decodeCargoTrainingRecordGate("COUPON");
        score += decodeCargoTrainingRecordGateRes;
        long ladderCargoTrainingRecordChargeRes = VTSCargoTrainingRecord.ladderCargoTrainingRecordCharge(2898L, 2148L);
        score += ladderCargoTrainingRecordChargeRes;
        long sampledSumCargoTrainingRecordHangarRes = VTSCargoTrainingRecordJob.sampledSumCargoTrainingRecordHangar(new ArrayList<>(List.of(units * 7L + 34L, units * 8L + 9L, units * 3L + 28L)));
        score += sampledSumCargoTrainingRecordHangarRes;
        String trailCargoTrainingRecordPaxRes = VTSCargoTrainingRecordAuditHook.trailCargoTrainingRecordPax(caseId + "-a", caseId + "-a", units * 9L + 7L, units * 9L + 4L);
        notes = notes + ("," + trailCargoTrainingRecordPaxRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoTrainingRecord(String caseId, long units) {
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
