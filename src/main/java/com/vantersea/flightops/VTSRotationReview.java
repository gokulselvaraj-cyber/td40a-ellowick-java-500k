package com.vantersea.flightops;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one Rotation: runs every rule and layer of the entity in steps. */
public final class VTSRotationReview {
    private VTSRotationReview() {}

    // Rotation review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceRotationTowRes = VTSRotationJob.runningBalanceRotationTow(new ArrayList<>(List.of(46L, 61L, 4L, 28L)), 318L);
        score += runningBalanceRotationTowRes;
        boolean inspectRotationSlotOkRes = VTSRotationValidator.inspectRotationSlotOk(1581L, 890L);
        if (inspectRotationSlotOkRes) score += 5L;
        String exportRotationUpgradeRes = VTSRotationMapper.exportRotationUpgrade("B2", units * 1L + 37L);
        notes = notes + (";" + exportRotationUpgradeRes);
        String gradeRotationHangarScoreRes = VTSRotationPolicy.gradeRotationHangarScore(2070L, 2795L, 2377L);
        notes = notes + ("|" + gradeRotationHangarScoreRes);
        String hysteresisRotationRes = VTSRotation.hysteresisRotation(146L, "batch");
        notes = notes + ("," + hysteresisRotationRes);
        String windowNowRotationBeltRes = VTSRotationSchedule.windowNowRotationBelt(2622L, 2823L);
        notes = notes + ("," + windowNowRotationBeltRes);
        long nextRunRotationSlotRes = VTSRotationSchedule.nextRunRotationSlot(units * 5L + 16L);
        score += nextRunRotationSlotRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateRotationLoungeTreeRes = VTSRotationPolicy.rateRotationLoungeTree(786L, 1762L, 208L);
        notes = notes + (";" + rateRotationLoungeTreeRes);
        double ancillaryShareRotationRampRes = VTSRotationCalc.ancillaryShareRotationRamp((double) units * 3.49 + 17.3, (double) units * 2.17 + 7.6);
        score += (long) ancillaryShareRotationRampRes;
        String rateRotationPaxTreeRes = VTSRotationPolicy.rateRotationPaxTree(1935L, 1514L, 1093L);
        notes = notes + ("/" + rateRotationPaxTreeRes);
        long roundedPriceRotationRes = VTSRotation.roundedPriceRotation(units * 6L + 22L, units * 7L + 36L, (units % 2L) == 1L);
        score += roundedPriceRotationRes;
        String gaugeRotationFillRes = VTSRotation.gaugeRotationFill(units * 2L + 35L, units * 3L + 16L);
        notes = notes + ("," + gaugeRotationFillRes);
        String labelRotationPalletRes = VTSRotationMapper.labelRotationPallet((units % 2L) == 0L, "B2");
        notes = notes + ("," + labelRotationPalletRes);
        String validateRotationCrewNotesRes = VTSRotationValidator.validateRotationCrewNotes(1494L, 2298L);
        notes = notes + ("/" + validateRotationCrewNotesRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeRotationPushbackScoreRes = VTSRotationPolicy.routeRotationPushbackScore(units * 2L + 11L, units * 4L + 30L, units * 6L + 19L);
        notes = notes + ("|" + routeRotationPushbackScoreRes);
        String inspectRotationHangarNotesRes = VTSRotationValidator.inspectRotationHangarNotes(units * 4L + 34L, units * 3L + 30L);
        notes = notes + ("," + inspectRotationHangarNotesRes);
        String rateRotationTurnRes = VTSRotationPolicy.rateRotationTurn(units * 1L + 27L, units * 9L + 1L, units * 3L + 28L);
        notes = notes + (";" + rateRotationTurnRes);
        List<Long> chunkByLoadRotationHoldRes = VTSRotationJob.chunkByLoadRotationHold(new ArrayList<>(List.of(13L, 63L, 14L, 68L)), 1078L);
        score += chunkByLoadRotationHoldRes.size();
        long approvalForRotationRes = VTSRotation.approvalForRotation(units * 8L + 3L, units * 5L + 31L);
        score += approvalForRotationRes;
        String encodeRotationManifestRes = VTSRotationAdapter.encodeRotationManifest(55L);
        notes = notes + ("/" + encodeRotationManifestRes);
        long runningBalanceRotationSlottingRes = VTSRotationJob.runningBalanceRotationSlotting(new ArrayList<>(List.of(89L, 63L, 82L, 90L)), 234L);
        score += runningBalanceRotationSlottingRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkRotationRadarOkRes = VTSRotationValidator.checkRotationRadarOk(units * 6L + 35L, units * 5L + 27L);
        if (checkRotationRadarOkRes) score += 6L;
        double tripFuelKgRotationDispatchRes = VTSRotationCalc.tripFuelKgRotationDispatch((double) units * 3.74 + 15.7, (double) units * 3.33 + 22.0, (double) units * 1.6 + 1.3, (double) units * 2.31 + 10.8);
        score += (long) tripFuelKgRotationDispatchRes;
        long routeApprovalRotationRes = VTSRotation.routeApprovalRotation(839L, 985L);
        score += routeApprovalRotationRes;
        String severityRotationDeiceRes = VTSRotationAuditHook.severityRotationDeice(caseId + "-a", units * 8L + 19L, units * 5L + 22L);
        notes = notes + ("/" + severityRotationDeiceRes);
        long bucketRotationRes = VTSRotation.bucketRotation(units * 6L + 3L, units * 5L + 16L);
        score += bucketRotationRes;
        String viewRotationBlockRes = VTSRotationMapper.viewRotationBlock((units % 2L) == 0L, "B2");
        notes = notes + (";" + viewRotationBlockRes);
        long netDifferenceRotationRes = VTSRotation.netDifferenceRotation(new ArrayList<>(List.of(19L, 1L, 82L)), new ArrayList<>(List.of(70L, 65L, 20L, 55L)), 1505L);
        score += netDifferenceRotationRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapRotationRadarRes = VTSRotationAdapter.wrapRotationRadar("CARGO", units * 1L + 27L);
        notes = notes + ("," + wrapRotationRadarRes);
        String viewRotationTowRes = VTSRotationMapper.viewRotationTow(units * 7L + 14L, "B2", (units % 2L) == 0L);
        notes = notes + ("/" + viewRotationTowRes);
        long decodeRotationConnectRes = VTSRotationAdapter.decodeRotationConnect("TOW");
        score += decodeRotationConnectRes;
        long collapseRepeatsRotationSectorRes = VTSRotationJob.collapseRepeatsRotationSector(new ArrayList<>(List.of(units * 9L + 26L, units * 8L + 26L, units * 7L + 26L)));
        score += collapseRepeatsRotationSectorRes;
        List<Long> chunkByLoadRotationCouponRes = VTSRotationJob.chunkByLoadRotationCoupon(new ArrayList<>(List.of(42L, 88L, 62L, 84L)), 423L);
        score += chunkByLoadRotationCouponRes.size();
        String auditRotationRadarRes = VTSRotationAuditHook.auditRotationRadar(caseId + "-c", caseId + "-b", units * 9L + 37L, units * 6L + 4L);
        notes = notes + (";" + auditRotationRadarRes);
        long excessRotationDeiceRes = VTSRotationJob.excessRotationDeice(new ArrayList<>(List.of(5L, 7L, 38L)), 1005L);
        score += excessRotationDeiceRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> spreadRotationRes = VTSRotation.spreadRotation(2888L, new ArrayList<>(List.of(59L, 79L, 68L, 52L, 67L)));
        score += spreadRotationRes.size();
        boolean inspectRotationKioskOkRes = VTSRotationValidator.inspectRotationKioskOk(2670L, 1052L);
        if (inspectRotationKioskOkRes) score += 1L;
        long excessRotationDispatchRes = VTSRotationJob.excessRotationDispatch(new ArrayList<>(List.of(78L, 61L, 7L, 3L)), 2447L);
        score += excessRotationDispatchRes;
        String wrapRotationCargoRes = VTSRotationAdapter.wrapRotationCargo("CABIN", units * 6L + 7L);
        notes = notes + ("/" + wrapRotationCargoRes);
        double yieldPerMileRotationCouponRes = VTSRotationCalc.yieldPerMileRotationCoupon((double) units * 2.42 + 3.2, (double) units * 0.69 + 2.0);
        score += (long) yieldPerMileRotationCouponRes;
        long bandIndexRotationRes = VTSRotation.bandIndexRotation(units * 1L + 19L, new ArrayList<>(List.of(units * 1L + 5L, units * 1L + 20L, units * 9L + 20L)));
        score += bandIndexRotationRes;
        String encodeRotationPushbackRes = VTSRotationAdapter.encodeRotationPushback(units * 2L + 27L);
        notes = notes + ("/" + encodeRotationPushbackRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatRotationRes = VTSRotation.flagRepeatRotation(new ArrayList<>(List.of(34L, 87L, 57L, 16L)), 1764L, 499L);
        if (flagRepeatRotationRes) score += 7L;
        double yieldPerMileRotationUpgradeRes = VTSRotationCalc.yieldPerMileRotationUpgrade((double) units * 2.04 + 6.5, (double) units * 0.54 + 28.8);
        score += (long) yieldPerMileRotationUpgradeRes;
        long respondRotationCabinAmountRes = VTSRotationHandler.respondRotationCabinAmount("release", units * 5L + 29L, units * 6L + 16L);
        score += respondRotationCabinAmountRes;
        boolean isDueRotationStandRes = VTSRotationSchedule.isDueRotationStand(units * 9L + 35L, units * 9L + 24L, units * 1L + 39L);
        if (isDueRotationStandRes) score += 9L;
        String windowNowRotationFuelRes = VTSRotationSchedule.windowNowRotationFuel(units * 3L + 18L, units * 6L + 32L);
        notes = notes + ("," + windowNowRotationFuelRes);
        long backoffRotationRes = VTSRotation.backoffRotation(units * 1L + 31L, units * 8L + 6L, units * 3L + 29L);
        score += backoffRotationRes;
        long fairShareRotationRes = VTSRotation.fairShareRotation(1665L, 1787L);
        score += fairShareRotationRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectRotationGalleyMaskRes = VTSRotationValidator.inspectRotationGalleyMask(2159L, 1470L);
        score += inspectRotationGalleyMaskRes;
        String viewRotationGateRes = VTSRotationMapper.viewRotationGate(units * 9L + 40L, "");
        notes = notes + (";" + viewRotationGateRes);
        String exportRotationConnectRes = VTSRotationMapper.exportRotationConnect((units % 2L) == 0L, "A1", units * 9L + 27L);
        notes = notes + ("," + exportRotationConnectRes);
        String wrapRotationHangarRes = VTSRotationAdapter.wrapRotationHangar("RAMP", units * 4L + 34L);
        notes = notes + (";" + wrapRotationHangarRes);
        long headroomRotationRes = VTSRotation.headroomRotation(1122L, 2953L);
        score += headroomRotationRes;
        List<Long> allocateRotationRes = VTSRotation.allocateRotation(2690L, new ArrayList<>(List.of(21L, 24L, 17L)));
        score += allocateRotationRes.size();
        String windowNowRotationRadarRes = VTSRotationSchedule.windowNowRotationRadar(units * 7L + 29L, units * 5L + 34L);
        notes = notes + ("|" + windowNowRotationRadarRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfRotationGateRes = VTSRotationJob.spreadOfRotationGate(new ArrayList<>(List.of(units * 4L + 39L, units * 1L + 17L, units * 1L + 15L, units * 4L + 24L, units * 7L + 33L)));
        score += spreadOfRotationGateRes;
        long windowRotationMeanRes = VTSRotation.windowRotationMean(new ArrayList<>(List.of(80L, 90L, 86L, 60L, 81L)), 2556L);
        score += windowRotationMeanRes;
        String checkRotationWeatherVerdictRes = VTSRotationValidator.checkRotationWeatherVerdict(1507L, 713L);
        notes = notes + ("," + checkRotationWeatherVerdictRes);
        long absorbRotationTailAmountRes = VTSRotationHandler.absorbRotationTailAmount("release", units * 5L + 31L, units * 5L + 27L);
        score += absorbRotationTailAmountRes;
        long runningBalanceRotationMealRes = VTSRotationJob.runningBalanceRotationMeal(new ArrayList<>(List.of(90L, 12L, 10L, 65L, 58L)), 1349L);
        score += runningBalanceRotationMealRes;
        String judgeRotationPaxMemberRes = VTSRotationPolicy.judgeRotationPaxMember(units * 8L + 36L, units * 7L + 25L, (units % 2L) == 1L);
        notes = notes + ("," + judgeRotationPaxMemberRes);
        long accrueLateRotationRes = VTSRotation.accrueLateRotation(units * 4L + 26L, units * 7L + 15L);
        score += accrueLateRotationRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesRotationRes = VTSRotation.countSwitchesRotation(new ArrayList<>(List.of(units * 1L + 31L, units * 3L + 5L, units * 2L + 18L)));
        score += countSwitchesRotationRes;
        double delayCompensationRotationTowRes = VTSRotationCalc.delayCompensationRotationTow((double) units * 1.17 + 6.7, (double) units * 2.39 + 15.7, (double) units * 3.63 + 25.5, (double) units * 3.45 + 27.6, (double) units * 1.31 + 16.6);
        score += (long) delayCompensationRotationTowRes;
        long runningBalanceRotationTaxiRes = VTSRotationJob.runningBalanceRotationTaxi(new ArrayList<>(List.of(22L, 28L, 57L)), 2961L);
        score += runningBalanceRotationTaxiRes;
        String encodeRotationTaxiRes = VTSRotationAdapter.encodeRotationTaxi(2568L);
        notes = notes + (";" + encodeRotationTaxiRes);
        long nextOpenDayRotationPaxRes = VTSRotationSchedule.nextOpenDayRotationPax(units * 5L + 17L, new ArrayList<>(List.of(units * 1L + 18L, units * 9L + 27L, units * 9L + 24L, units * 2L + 32L)));
        score += nextOpenDayRotationPaxRes;
        String rateRotationKioskRes = VTSRotationPolicy.rateRotationKiosk(2168L, 1088L, 1041L);
        notes = notes + ("|" + rateRotationKioskRes);
        long overflowCostRotationRes = VTSRotation.overflowCostRotation(2116L, 350L);
        score += overflowCostRotationRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyRotationMileageRes = VTSRotationPolicy.classifyRotationMileage(units * 7L + 11L, units * 4L + 14L, units * 5L + 1L);
        notes = notes + ("|" + classifyRotationMileageRes);
        String snapshotRotationLoungeRes = VTSRotationMapper.snapshotRotationLounge(units * 6L + 38L, (units % 2L) == 1L);
        notes = notes + ("/" + snapshotRotationLoungeRes);
        long dominantRotationLineRes = VTSRotation.dominantRotationLine(new ArrayList<>(List.of(units * 6L + 38L, units * 4L + 15L, units * 1L + 24L, units * 3L + 24L, units * 1L + 35L)), new ArrayList<>(List.of(units * 1L + 14L, units * 3L + 5L, units * 5L + 40L)));
        score += dominantRotationLineRes;
        long envelopeSumRotationTaxiRes = VTSRotationAdapter.envelopeSumRotationTaxi(new ArrayList<>(List.of(units * 5L + 5L, units * 5L + 36L, units * 9L + 10L)));
        score += envelopeSumRotationTaxiRes;
        String classifyRotationPushbackMemberRes = VTSRotationPolicy.classifyRotationPushbackMember(464L, 2712L, true);
        notes = notes + ("|" + classifyRotationPushbackMemberRes);
        String classifyRotationLoadRes = VTSRotation.classifyRotationLoad((double) units * 2.31 + 6.9, (double) units * 3.73 + 28.0, (double) units * 3.12 + 26.2);
        notes = notes + ("," + classifyRotationLoadRes);
        long trendRotationOutlookRes = VTSRotation.trendRotationOutlook(new ArrayList<>(List.of(22L, 2L, 63L)), 1822L);
        score += trendRotationOutlookRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverRotationRes = VTSRotation.carryOverRotation(485L, 1575L, 1671L);
        score += carryOverRotationRes;
        boolean handleRotationPalletAcceptsRes = VTSRotationHandler.handleRotationPalletAccepts("unknown", units * 3L + 32L, units * 9L + 33L);
        if (handleRotationPalletAcceptsRes) score += 8L;
        List<Long> tallyBandsRotationDispatchRes = VTSRotationJob.tallyBandsRotationDispatch(new ArrayList<>(List.of(units * 1L + 32L, units * 6L + 5L, units * 6L + 4L, units * 9L + 14L)));
        score += tallyBandsRotationDispatchRes.size();
        double crewDutyHoursRotationHoldRes = VTSRotationCalc.crewDutyHoursRotationHold((double) units * 2.76 + 10.8, (double) units * 0.73 + 16.2, (double) units * 0.57 + 28.0);
        score += (long) crewDutyHoursRotationHoldRes;
        double bagExcessFeeRotationMileageRes = VTSRotationCalc.bagExcessFeeRotationMileage((double) units * 3.66 + 11.4, (double) units * 1.01 + 18.7, (double) units * 2.23 + 18.4, (double) units * 1.58 + 6.2);
        score += (long) bagExcessFeeRotationMileageRes;
        long handleRotationManifestWeightRes = VTSRotationHandler.handleRotationManifestWeight("unknown", units * 6L + 2L, units * 4L + 33L);
        score += handleRotationManifestWeightRes;
        long ageRotationRes = VTSRotation.ageRotation(units * 9L + 36L, units * 9L + 29L);
        score += ageRotationRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String settledStateRotationRes = VTSRotation.settledStateRotation(new ArrayList<>(List.of(11L, 57L, 81L)));
        notes = notes + (";" + settledStateRotationRes);
        long collapseRepeatsRotationLoungeRes = VTSRotationJob.collapseRepeatsRotationLounge(new ArrayList<>(List.of(units * 7L + 2L, units * 7L + 39L, units * 7L + 24L, units * 4L + 19L)));
        score += collapseRepeatsRotationLoungeRes;
        long absorbRotationUpliftWeightRes = VTSRotationHandler.absorbRotationUpliftWeight("fly", 2237L, 499L);
        score += absorbRotationUpliftWeightRes;
        long delayRotationRetryRes = VTSRotation.delayRotationRetry(735L, 1939L, 1964L);
        score += delayRotationRetryRes;
        long validateRotationHangarMaskRes = VTSRotationValidator.validateRotationHangarMask(units * 5L + 6L, units * 1L + 21L);
        score += validateRotationHangarMaskRes;
        String encodeRotationUpgradeRes = VTSRotationAdapter.encodeRotationUpgrade(1689L);
        notes = notes + ("/" + encodeRotationUpgradeRes);
        String stateOfServiceRotationRes = VTSRotation.stateOfServiceRotation(2118L, 57L);
        notes = notes + (";" + stateOfServiceRotationRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantRotationWithinRes = VTSRotation.grantRotationWithin(1010L, 2985L, 2160L);
        score += grantRotationWithinRes;
        long decodeRotationRadarRes = VTSRotationAdapter.decodeRotationRadar("TOW");
        score += decodeRotationRadarRes;
        long collapseRepeatsRotationSlottingRes = VTSRotationJob.collapseRepeatsRotationSlotting(new ArrayList<>(List.of(54L, 26L, 3L, 54L)));
        score += collapseRepeatsRotationSlottingRes;
        long collapseRepeatsRotationSlottingCargoRes = VTSRotationJob.collapseRepeatsRotationSlottingCargo(new ArrayList<>(List.of(units * 9L + 22L, units * 1L + 24L, units * 5L + 30L, units * 9L + 18L, units * 9L + 14L)));
        score += collapseRepeatsRotationSlottingCargoRes;
        long cappedAverageRotationRes = VTSRotation.cappedAverageRotation(new ArrayList<>(List.of(48L, 43L, 42L)), new ArrayList<>(List.of(80L, 40L, 59L, 25L)));
        score += cappedAverageRotationRes;
        double takeoffMassKgRotationLoadRes = VTSRotationCalc.takeoffMassKgRotationLoad((double) units * 1.0 + 11.2, (double) units * 2.63 + 16.2, (double) units * 1.78 + 20.4, (double) units * 2.47 + 13.1);
        score += (long) takeoffMassKgRotationLoadRes;
        long luhnRotationReferenceRes = VTSRotation.luhnRotationReference(2872L);
        score += luhnRotationReferenceRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationRotationApronRes = VTSRotationCalc.delayCompensationRotationApron((double) units * 3.58 + 10.9, (double) units * 2.61 + 9.8, (double) units * 0.57 + 16.0, (double) units * 3.96 + 20.6, (double) units * 3.85 + 21.5);
        score += (long) delayCompensationRotationApronRes;
        boolean inspectRotationLoungeOkRes = VTSRotationValidator.inspectRotationLoungeOk(2710L, 2037L);
        if (inspectRotationLoungeOkRes) score += 6L;
        boolean isEligibleRotationRes = VTSRotation.isEligibleRotation(units * 2L + 17L, units * 9L + 39L, units * 3L + 19L);
        if (isEligibleRotationRes) score += 3L;
        String checkRotationLoadVerdictRes = VTSRotationValidator.checkRotationLoadVerdict(2672L, 510L);
        notes = notes + ("|" + checkRotationLoadVerdictRes);
        String validateRotationSectorNotesRes = VTSRotationValidator.validateRotationSectorNotes(95L, 1830L);
        notes = notes + ("," + validateRotationSectorNotesRes);
        String screenRotationPushbackVerdictRes = VTSRotationValidator.screenRotationPushbackVerdict(133L, 2182L);
        notes = notes + ("|" + screenRotationPushbackVerdictRes);
        long checkRotationCargoMaskRes = VTSRotationValidator.checkRotationCargoMask(units * 4L + 17L, units * 8L + 16L);
        score += checkRotationCargoMaskRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForRotationRes = VTSRotation.windowForRotation(424L, 3L);
        notes = notes + ("," + windowForRotationRes);
        String routeRotationMealRes = VTSRotationPolicy.routeRotationMeal(1234L, 1430L, 177L);
        notes = notes + ("/" + routeRotationMealRes);
        long envelopeSumRotationFuelRes = VTSRotationAdapter.envelopeSumRotationFuel(new ArrayList<>(List.of(units * 9L + 2L, units * 8L + 14L, units * 3L + 26L)));
        score += envelopeSumRotationFuelRes;
        long batchCountRotationManifestRes = VTSRotationJob.batchCountRotationManifest(new ArrayList<>(List.of(67L, 20L, 11L)), 1247L);
        score += batchCountRotationManifestRes;
        String absorbRotationLoungeRes = VTSRotationHandler.absorbRotationLounge("unknown", units * 4L + 17L);
        notes = notes + (";" + absorbRotationLoungeRes);
        List<Long> chunkByLoadRotationLoungeRes = VTSRotationJob.chunkByLoadRotationLounge(new ArrayList<>(List.of(69L, 2L, 77L)), 2913L);
        score += chunkByLoadRotationLoungeRes.size();
        double loadFactorPctRotationDeiceRes = VTSRotationCalc.loadFactorPctRotationDeice((double) units * 1.63 + 1.8, (double) units * 1.48 + 26.9);
        score += (long) loadFactorPctRotationDeiceRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeRotationPushbackBeltRes = VTSRotationAdapter.encodeRotationPushbackBelt(582L);
        notes = notes + ("," + encodeRotationPushbackBeltRes);
        String digestRotationPushbackRes = VTSRotationMapper.digestRotationPushback(units * 4L + 26L, "B2");
        notes = notes + ("," + digestRotationPushbackRes);
        long longestStreakRotationHoldRes = VTSRotationJob.longestStreakRotationHold(new ArrayList<>(List.of(42L, 30L, 68L, 17L, 11L)), 811L);
        score += longestStreakRotationHoldRes;
        long spreadOfRotationGatePaxRes = VTSRotationJob.spreadOfRotationGatePax(new ArrayList<>(List.of(units * 4L + 39L, units * 2L + 33L, units * 3L + 6L, units * 8L + 28L)));
        score += spreadOfRotationGatePaxRes;
        List<Long> chunkByLoadRotationTurnRes = VTSRotationJob.chunkByLoadRotationTurn(new ArrayList<>(List.of(71L, 22L, 1L)), 1525L);
        score += chunkByLoadRotationTurnRes.size();
        String routeRotationCrewRes = VTSRotationPolicy.routeRotationCrew(1676L, 1114L, 53L);
        notes = notes + ("," + routeRotationCrewRes);
        boolean screenRotationPushbackRes = VTSRotationValidator.screenRotationPushback(1728L, 999L);
        if (screenRotationPushbackRes) score += 7L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueRotationCabinRes = VTSRotationSchedule.isDueRotationCabin(units * 1L + 10L, units * 6L + 5L, units * 2L + 25L);
        if (isDueRotationCabinRes) score += 7L;
        long tallyRotationLoungeFactorRes = VTSRotation.tallyRotationLoungeFactor(1051L);
        score += tallyRotationLoungeFactorRes;
        double loadFactorPctRotationRerouteRes = VTSRotationCalc.loadFactorPctRotationReroute((double) units * 1.54 + 4.0, (double) units * 2.28 + 4.3);
        score += (long) loadFactorPctRotationRerouteRes;
        double loadFactorPctRotationSlottingRes = VTSRotationCalc.loadFactorPctRotationSlotting((double) units * 2.88 + 18.8, (double) units * 3.71 + 3.9);
        score += (long) loadFactorPctRotationSlottingRes;
        String stampRotationFareRampRes = VTSRotationAuditHook.stampRotationFareRamp("desk", "agent", 2093L, 1285L);
        notes = notes + ("/" + stampRotationFareRampRes);
        double turnBufferMinRotationSectorRes = VTSRotationCalc.turnBufferMinRotationSector((double) units * 2.18 + 9.9, (double) units * 2.13 + 6.6, (double) units * 2.49 + 5.1, (double) units * 3.62 + 7.5);
        score += (long) turnBufferMinRotationSectorRes;
        double ancillaryShareRotationBagRes = VTSRotationCalc.ancillaryShareRotationBag((double) units * 2.28 + 1.4, (double) units * 1.07 + 17.1);
        score += (long) ancillaryShareRotationBagRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampRotationHoldRes = VTSRotationAuditHook.stampRotationHold("agent", "agent", 2215L, 98L);
        notes = notes + ("," + stampRotationHoldRes);
        String routeRotationWeatherMemberRes = VTSRotationPolicy.routeRotationWeatherMember(units * 2L + 23L, units * 5L + 40L, (units % 2L) == 0L);
        notes = notes + ("|" + routeRotationWeatherMemberRes);
        long weighRotationAgingRes = VTSRotation.weighRotationAging(units * 5L + 7L, units * 9L + 37L);
        score += weighRotationAgingRes;
        String routeRotationUpgradeMemberRes = VTSRotationPolicy.routeRotationUpgradeMember(units * 2L + 23L, units * 6L + 10L, (units % 2L) == 1L);
        notes = notes + ("/" + routeRotationUpgradeMemberRes);
        String windowNowRotationGalleyRes = VTSRotationSchedule.windowNowRotationGalley(1273L, 1777L);
        notes = notes + (";" + windowNowRotationGalleyRes);
        String checkpointRotationConnectRes = VTSRotationAuditHook.checkpointRotationConnect("batch", 1475L);
        notes = notes + ("," + checkpointRotationConnectRes);
        long countOverRotationRes = VTSRotation.countOverRotation(new ArrayList<>(List.of(61L, 64L, 16L, 34L, 76L)), 2585L);
        score += countOverRotationRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateRotationRes = VTSRotation.escalateRotation(units * 2L + 31L, units * 7L + 39L);
        score += escalateRotationRes;
        double delayCompensationRotationPushbackRes = VTSRotationCalc.delayCompensationRotationPushback((double) units * 0.96 + 3.2, (double) units * 3.04 + 8.8, (double) units * 3.9 + 19.3, (double) units * 0.82 + 8.5, (double) units * 3.45 + 5.5);
        score += (long) delayCompensationRotationPushbackRes;
        List<Long> tallyBandsRotationManifestRes = VTSRotationJob.tallyBandsRotationManifest(new ArrayList<>(List.of(88L, 51L, 90L)));
        score += tallyBandsRotationManifestRes.size();
        String stampRotationFareRes = VTSRotationAuditHook.stampRotationFare("agent", "agent", 1283L, 159L);
        notes = notes + ("," + stampRotationFareRes);
        long absorbRotationPalletAmountRes = VTSRotationHandler.absorbRotationPalletAmount("release", units * 9L + 32L, units * 6L + 20L);
        score += absorbRotationPalletAmountRes;
        long vetRotationKioskMaskRes = VTSRotationValidator.vetRotationKioskMask(units * 1L + 37L, units * 1L + 24L);
        score += vetRotationKioskMaskRes;
        String viewRotationConnectRes = VTSRotationMapper.viewRotationConnect("", (units % 2L) == 1L);
        notes = notes + ("|" + viewRotationConnectRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondRotationBagRes = VTSRotationHandler.respondRotationBag("fly", units * 3L + 3L);
        notes = notes + (";" + respondRotationBagRes);
        double loadFactorPctRotationLoungeRes = VTSRotationCalc.loadFactorPctRotationLounge((double) units * 1.08 + 13.7, (double) units * 0.96 + 24.9);
        score += (long) loadFactorPctRotationLoungeRes;
        String negotiateRotationTaxiRes = VTSRotationAdapter.negotiateRotationTaxi(2241L, "HANGAR");
        notes = notes + (";" + negotiateRotationTaxiRes);
        String checkpointRotationTailRes = VTSRotationAuditHook.checkpointRotationTail("batch", 1805L);
        notes = notes + ("," + checkpointRotationTailRes);
        String decideRotationMileageScoreRes = VTSRotationPolicy.decideRotationMileageScore(units * 9L + 22L, units * 4L + 25L, units * 7L + 9L);
        notes = notes + ("/" + decideRotationMileageScoreRes);
        List<Long> tallyBandsRotationGalleyRes = VTSRotationJob.tallyBandsRotationGalley(new ArrayList<>(List.of(units * 6L + 4L, units * 5L + 33L, units * 8L + 39L, units * 9L + 17L)));
        score += tallyBandsRotationGalleyRes.size();
        long reactRotationConnectWeightRes = VTSRotationHandler.reactRotationConnectWeight("fly", units * 8L + 33L, units * 5L + 11L);
        score += reactRotationConnectWeightRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryRotationLoungeRes = VTSRotationMapper.summaryRotationLounge(units * 1L + 24L, (units % 2L) == 0L, "A1");
        notes = notes + (";" + summaryRotationLoungeRes);
        String vetRotationRadarVerdictRes = VTSRotationValidator.vetRotationRadarVerdict(units * 3L + 8L, units * 2L + 22L);
        notes = notes + (";" + vetRotationRadarVerdictRes);
        long trimmedAverageRotationRes = VTSRotation.trimmedAverageRotation(new ArrayList<>(List.of(50L, 17L, 87L, 53L)), new ArrayList<>(List.of(20L, 72L, 12L)));
        score += trimmedAverageRotationRes;
        long prorateRotationDaysRes = VTSRotation.prorateRotationDays(units * 7L + 30L, units * 8L + 33L, units * 1L + 12L);
        score += prorateRotationDaysRes;
        String routeRotationFareTreeRes = VTSRotationPolicy.routeRotationFareTree(2636L, 1112L, 2675L);
        notes = notes + ("/" + routeRotationFareTreeRes);
        String auditRotationDispatchRes = VTSRotationAuditHook.auditRotationDispatch("desk", "batch", 882L, 2780L);
        notes = notes + ("," + auditRotationDispatchRes);
        long nextRunRotationWeatherRes = VTSRotationSchedule.nextRunRotationWeather(units * 4L + 15L);
        score += nextRunRotationWeatherRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactRotationTailAcceptsRes = VTSRotationHandler.reactRotationTailAccepts("fly", 1552L, 1718L);
        if (reactRotationTailAcceptsRes) score += 4L;
        List<Long> chunkByLoadRotationRampRes = VTSRotationJob.chunkByLoadRotationRamp(new ArrayList<>(List.of(22L, 2L, 43L, 61L)), 1424L);
        score += chunkByLoadRotationRampRes.size();
        long nextOpenDayRotationApronRes = VTSRotationSchedule.nextOpenDayRotationApron(units * 3L + 7L, new ArrayList<>(List.of(units * 1L + 1L, units * 8L + 14L, units * 9L + 30L, units * 2L + 21L)));
        score += nextOpenDayRotationApronRes;
        boolean absorbRotationBlockAcceptsRes = VTSRotationHandler.absorbRotationBlockAccepts("drop", 910L, 2239L);
        if (absorbRotationBlockAcceptsRes) score += 7L;
        String screenRotationRampVerdictRes = VTSRotationValidator.screenRotationRampVerdict(230L, 697L);
        notes = notes + ("," + screenRotationRampVerdictRes);
        long nextRunRotationConnectRes = VTSRotationSchedule.nextRunRotationConnect(1410L);
        score += nextRunRotationConnectRes;
        double bagExcessFeeRotationWeatherRes = VTSRotationCalc.bagExcessFeeRotationWeather((double) units * 3.39 + 2.6, (double) units * 2.24 + 25.8, (double) units * 2.08 + 16.8, (double) units * 1.88 + 2.6);
        score += (long) bagExcessFeeRotationWeatherRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean respondRotationManifestAcceptsRes = VTSRotationHandler.respondRotationManifestAccepts("drop", 1311L, 213L);
        if (respondRotationManifestAcceptsRes) score += 8L;
        long ladderRotationChargeRes = VTSRotation.ladderRotationCharge(1823L, 1644L);
        score += ladderRotationChargeRes;
        long freeUnitRotationRes = VTSRotation.freeUnitRotation(646L, 955L);
        score += freeUnitRotationRes;
        String judgeRotationManifestLadderRes = VTSRotationPolicy.judgeRotationManifestLadder(units * 6L + 30L, units * 6L + 31L);
        notes = notes + ("|" + judgeRotationManifestLadderRes);
        String digestRotationDispatchRes = VTSRotationMapper.digestRotationDispatch((units % 2L) == 1L, "A1");
        notes = notes + ("|" + digestRotationDispatchRes);
        long handleRotationTaxiAmountRes = VTSRotationHandler.handleRotationTaxiAmount("drop", units * 4L + 37L, units * 5L + 16L);
        score += handleRotationTaxiAmountRes;
        String viewRotationCrewRes = VTSRotationMapper.viewRotationCrew((units % 2L) == 1L, "B2");
        notes = notes + ("/" + viewRotationCrewRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // Rotation review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsRotationPushbackRes = VTSRotationSchedule.missedRunsRotationPushback(17L, 1703L);
        score += missedRunsRotationPushbackRes;
        long decodeRotationRadarSectorRes = VTSRotationAdapter.decodeRotationRadarSector("APRON");
        score += decodeRotationRadarSectorRes;
        String decideRotationPushbackScoreRes = VTSRotationPolicy.decideRotationPushbackScore(units * 1L + 36L, units * 4L + 28L, units * 6L + 9L);
        notes = notes + ("|" + decideRotationPushbackScoreRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewRotation(String caseId, long units) {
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
