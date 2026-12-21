package com.vantersea.ticketingcargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoBooking: runs every rule and layer of the entity in steps. */
public final class VTSCargoBookingReview {
    private VTSCargoBookingReview() {}

    // CargoBooking review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCargoBookingUpgradeRes = VTSCargoBookingAdapter.encodeCargoBookingUpgrade(units * 7L + 19L);
        notes = notes + ("," + encodeCargoBookingUpgradeRes);
        String summaryCargoBookingBeltRes = VTSCargoBookingMapper.summaryCargoBookingBelt("A1", units * 6L + 38L);
        notes = notes + ("|" + summaryCargoBookingBeltRes);
        long collapseRepeatsCargoBookingHoldRes = VTSCargoBookingJob.collapseRepeatsCargoBookingHold(new ArrayList<>(List.of(units * 3L + 13L, units * 2L + 13L, units * 8L + 31L, units * 4L + 6L, units * 1L + 25L)));
        score += collapseRepeatsCargoBookingHoldRes;
        long handleCargoBookingCouponWeightRes = VTSCargoBookingHandler.handleCargoBookingCouponWeight("galley", 2770L, 1532L);
        score += handleCargoBookingCouponWeightRes;
        long excessCargoBookingUpgradeRes = VTSCargoBookingJob.excessCargoBookingUpgrade(new ArrayList<>(List.of(1L, 64L, 47L)), 1024L);
        score += excessCargoBookingUpgradeRes;
        long runningBalanceCargoBookingHangarRes = VTSCargoBookingJob.runningBalanceCargoBookingHangar(new ArrayList<>(List.of(units * 1L + 14L, units * 4L + 28L, units * 2L + 16L)), units * 6L + 8L);
        score += runningBalanceCargoBookingHangarRes;
        long inspectCargoBookingTailErrorsRes = VTSCargoBookingValidator.inspectCargoBookingTailErrors(954L, 325L);
        score += inspectCargoBookingTailErrorsRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoBookingApronScoreRes = VTSCargoBookingPolicy.classifyCargoBookingApronScore(2777L, 1713L, 1043L);
        notes = notes + ("/" + classifyCargoBookingApronScoreRes);
        long weighCargoBookingPriorityRes = VTSCargoBooking.weighCargoBookingPriority(units * 9L + 15L, units * 8L + 11L, units * 1L + 15L, (units % 2L) == 0L);
        score += weighCargoBookingPriorityRes;
        boolean screenCargoBookingHangarOkRes = VTSCargoBookingValidator.screenCargoBookingHangarOk(units * 7L + 37L, units * 9L + 8L);
        if (screenCargoBookingHangarOkRes) score += 3L;
        long absorbCargoBookingPalletWeightRes = VTSCargoBookingHandler.absorbCargoBookingPalletWeight("unknown", units * 7L + 18L, units * 9L + 12L);
        score += absorbCargoBookingPalletWeightRes;
        String gradeCargoBookingBeltMemberRes = VTSCargoBookingPolicy.gradeCargoBookingBeltMember(units * 8L + 17L, units * 4L + 11L, (units % 2L) == 0L);
        notes = notes + ("|" + gradeCargoBookingBeltMemberRes);
        long decayedCargoBookingBalanceRes = VTSCargoBooking.decayedCargoBookingBalance(1516L, 850L);
        score += decayedCargoBookingBalanceRes;
        String viewCargoBookingSectorRes = VTSCargoBookingMapper.viewCargoBookingSector(units * 8L + 23L, "B2");
        notes = notes + (";" + viewCargoBookingSectorRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoBookingPaxRes = VTSCargoBookingJob.spreadOfCargoBookingPax(new ArrayList<>(List.of(30L, 57L, 64L, 22L, 26L)));
        score += spreadOfCargoBookingPaxRes;
        String exportCargoBookingLoungeSlotRes = VTSCargoBookingMapper.exportCargoBookingLoungeSlot("A1", units * 1L + 19L);
        notes = notes + (";" + exportCargoBookingLoungeSlotRes);
        long apportionCargoBookingRes = VTSCargoBooking.apportionCargoBooking(2984L, 844L, 1458L);
        score += apportionCargoBookingRes;
        long interpolateCargoBookingRes = VTSCargoBooking.interpolateCargoBooking(981L);
        score += interpolateCargoBookingRes;
        long parityCargoBookingRes = VTSCargoBooking.parityCargoBooking(2560L);
        score += parityCargoBookingRes;
        boolean canProcessCargoBookingRes = VTSCargoBooking.canProcessCargoBooking(units * 5L + 18L, units * 6L + 10L, units * 3L + 9L);
        if (canProcessCargoBookingRes) score += 2L;
        long batchCountCargoBookingLoadRes = VTSCargoBookingJob.batchCountCargoBookingLoad(new ArrayList<>(List.of(77L, 15L, 79L)), 987L);
        score += batchCountCargoBookingLoadRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCargoBookingDispatchRes = VTSCargoBookingAuditHook.auditCargoBookingDispatch("desk", "batch", 2432L, 1209L);
        notes = notes + (";" + auditCargoBookingDispatchRes);
        long nextRunCargoBookingTaxiRes = VTSCargoBookingSchedule.nextRunCargoBookingTaxi(units * 9L + 21L);
        score += nextRunCargoBookingTaxiRes;
        String receiveCargoBookingSlottingRes = VTSCargoBookingHandler.receiveCargoBookingSlotting("unknown", 2863L);
        notes = notes + ("|" + receiveCargoBookingSlottingRes);
        long excessCargoBookingLoungeRes = VTSCargoBookingJob.excessCargoBookingLounge(new ArrayList<>(List.of(37L, 19L, 9L)), 1357L);
        score += excessCargoBookingLoungeRes;
        long splitCargoBookingChargeRes = VTSCargoBooking.splitCargoBookingCharge(units * 1L + 1L, units * 1L + 13L, units * 7L + 13L);
        score += splitCargoBookingChargeRes;
        long validateCargoBookingTowMaskRes = VTSCargoBookingValidator.validateCargoBookingTowMask(units * 3L + 34L, units * 1L + 26L);
        score += validateCargoBookingTowMaskRes;
        long accrueLateCargoBookingRes = VTSCargoBooking.accrueLateCargoBooking(2803L, 48L);
        score += accrueLateCargoBookingRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCargoBookingManifestRes = VTSCargoBookingAuditHook.stampCargoBookingManifest("batch", "agent", 939L, 2755L);
        notes = notes + ("," + stampCargoBookingManifestRes);
        String checkCargoBookingFuelVerdictRes = VTSCargoBookingValidator.checkCargoBookingFuelVerdict(units * 6L + 37L, units * 4L + 16L);
        notes = notes + ("," + checkCargoBookingFuelVerdictRes);
        long priceCargoBookingApronFactorRes = VTSCargoBooking.priceCargoBookingApronFactor(2020L);
        score += priceCargoBookingApronFactorRes;
        double turnBufferMinCargoBookingSlottingRes = VTSCargoBookingCalc.turnBufferMinCargoBookingSlotting((double) units * 2.71 + 28.9, (double) units * 1.83 + 18.1, (double) units * 2.34 + 3.8, (double) units * 2.06 + 18.6);
        score += (long) turnBufferMinCargoBookingSlottingRes;
        String labelCargoBookingTailRes = VTSCargoBookingMapper.labelCargoBookingTail(units * 3L + 24L, "");
        notes = notes + ("," + labelCargoBookingTailRes);
        long overflowCostCargoBookingRes = VTSCargoBooking.overflowCostCargoBooking(units * 8L + 24L, units * 3L + 24L);
        score += overflowCostCargoBookingRes;
        String gradeCargoBookingGateScoreRes = VTSCargoBookingPolicy.gradeCargoBookingGateScore(1851L, 891L, 1254L);
        notes = notes + ("," + gradeCargoBookingGateScoreRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCargoBookingMileageRes = VTSCargoBookingCalc.takeoffMassKgCargoBookingMileage((double) units * 3.35 + 23.3, (double) units * 2.67 + 11.6, (double) units * 1.63 + 2.4, (double) units * 1.98 + 7.0);
        score += (long) takeoffMassKgCargoBookingMileageRes;
        long missedRunsCargoBookingGalleyRes = VTSCargoBookingSchedule.missedRunsCargoBookingGalley(2789L, 2656L);
        score += missedRunsCargoBookingGalleyRes;
        boolean handleCargoBookingDeiceAcceptsRes = VTSCargoBookingHandler.handleCargoBookingDeiceAccepts("slotting", 112L, 2935L);
        if (handleCargoBookingDeiceAcceptsRes) score += 2L;
        long discountCargoBookingRes = VTSCargoBooking.discountCargoBooking(2771L, 2985L, true);
        score += discountCargoBookingRes;
        long nearestCargoBookingPointRes = VTSCargoBooking.nearestCargoBookingPoint(units * 4L + 5L, new ArrayList<>(List.of(units * 8L + 25L, units * 5L + 1L, units * 7L + 3L)));
        score += nearestCargoBookingPointRes;
        long prorateCargoBookingDaysRes = VTSCargoBooking.prorateCargoBookingDays(1721L, 1655L, 181L);
        score += prorateCargoBookingDaysRes;
        long spreadOfCargoBookingKioskRes = VTSCargoBookingJob.spreadOfCargoBookingKiosk(new ArrayList<>(List.of(units * 3L + 35L, units * 5L + 40L, units * 4L + 7L, units * 9L + 28L)));
        score += spreadOfCargoBookingKioskRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCargoBookingRes = VTSCargoBooking.headroomCargoBooking(610L, 832L);
        score += headroomCargoBookingRes;
        double crewDutyHoursCargoBookingBeltRes = VTSCargoBookingCalc.crewDutyHoursCargoBookingBelt((double) units * 1.22 + 28.5, (double) units * 2.95 + 14.2, (double) units * 0.85 + 25.4);
        score += (long) crewDutyHoursCargoBookingBeltRes;
        long escalateCargoBookingRes = VTSCargoBooking.escalateCargoBooking(units * 9L + 27L, units * 4L + 40L);
        score += escalateCargoBookingRes;
        long sampledSumCargoBookingCargoRes = VTSCargoBookingJob.sampledSumCargoBookingCargo(new ArrayList<>(List.of(85L, 82L, 42L, 55L, 28L)));
        score += sampledSumCargoBookingCargoRes;
        long checkCargoBookingLoadMaskRes = VTSCargoBookingValidator.checkCargoBookingLoadMask(units * 5L + 28L, units * 7L + 36L);
        score += checkCargoBookingLoadMaskRes;
        long receiveCargoBookingUpgradeAmountRes = VTSCargoBookingHandler.receiveCargoBookingUpgradeAmount("unknown", units * 8L + 12L, units * 3L + 21L);
        score += receiveCargoBookingUpgradeAmountRes;
        long carryOverCargoBookingRes = VTSCargoBooking.carryOverCargoBooking(164L, 1151L, 2006L);
        score += carryOverCargoBookingRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoBookingLoadTreeRes = VTSCargoBookingPolicy.gradeCargoBookingLoadTree(units * 1L + 35L, units * 6L + 9L, units * 3L + 14L);
        notes = notes + ("|" + gradeCargoBookingLoadTreeRes);
        long decodeCargoBookingUpgradeRes = VTSCargoBookingAdapter.decodeCargoBookingUpgrade("KIOSK");
        score += decodeCargoBookingUpgradeRes;
        long vetCargoBookingCabinErrorsRes = VTSCargoBookingValidator.vetCargoBookingCabinErrors(units * 8L + 5L, units * 3L + 40L);
        score += vetCargoBookingCabinErrorsRes;
        String exportCargoBookingLoungeRes = VTSCargoBookingMapper.exportCargoBookingLounge(units * 4L + 18L, "");
        notes = notes + (";" + exportCargoBookingLoungeRes);
        String rateCargoBookingPushbackTreeRes = VTSCargoBookingPolicy.rateCargoBookingPushbackTree(units * 6L + 16L, units * 1L + 8L, units * 4L + 35L);
        notes = notes + ("|" + rateCargoBookingPushbackTreeRes);
        long missedRunsCargoBookingDeiceRes = VTSCargoBookingSchedule.missedRunsCargoBookingDeice(units * 8L + 28L, units * 9L + 39L);
        score += missedRunsCargoBookingDeiceRes;
        long staggerCargoBookingRes = VTSCargoBooking.staggerCargoBooking(units * 5L + 35L, units * 7L + 34L, units * 1L + 38L);
        score += staggerCargoBookingRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowForCargoBookingRes = VTSCargoBooking.windowForCargoBooking(units * 7L + 10L, units * 4L + 34L);
        notes = notes + (";" + windowForCargoBookingRes);
        long inspectCargoBookingBeltMaskRes = VTSCargoBookingValidator.inspectCargoBookingBeltMask(units * 1L + 27L, units * 2L + 24L);
        score += inspectCargoBookingBeltMaskRes;
        long excessCargoBookingPalletRes = VTSCargoBookingJob.excessCargoBookingPallet(new ArrayList<>(List.of(units * 5L + 28L, units * 9L + 25L, units * 9L + 9L, units * 3L + 15L, units * 1L + 39L)), units * 6L + 14L);
        score += excessCargoBookingPalletRes;
        long batchCountCargoBookingRadarRes = VTSCargoBookingJob.batchCountCargoBookingRadar(new ArrayList<>(List.of(49L, 24L, 80L)), 2218L);
        score += batchCountCargoBookingRadarRes;
        long decodeCargoBookingCabinRes = VTSCargoBookingAdapter.decodeCargoBookingCabin("CONNECT");
        score += decodeCargoBookingCabinRes;
        long locateCargoBookingTwinRes = VTSCargoBooking.locateCargoBookingTwin(new ArrayList<>(List.of(79L, 82L, 16L, 86L, 30L)), 576L, 1822L);
        score += locateCargoBookingTwinRes;
        long bucketCargoBookingRes = VTSCargoBooking.bucketCargoBooking(units * 6L + 4L, units * 2L + 30L);
        score += bucketCargoBookingRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCargoBookingManifestRes = VTSCargoBookingAdapter.negotiateCargoBookingManifest(2778L, "HANGAR");
        notes = notes + ("|" + negotiateCargoBookingManifestRes);
        String exportCargoBookingRadarRes = VTSCargoBookingMapper.exportCargoBookingRadar("", units * 5L + 9L);
        notes = notes + (";" + exportCargoBookingRadarRes);
        boolean isEligibleCargoBookingRes = VTSCargoBooking.isEligibleCargoBooking(units * 6L + 24L, units * 9L + 12L, units * 9L + 27L);
        if (isEligibleCargoBookingRes) score += 3L;
        long runningBalanceCargoBookingBeltRes = VTSCargoBookingJob.runningBalanceCargoBookingBelt(new ArrayList<>(List.of(4L, 34L, 15L, 55L, 6L)), 2307L);
        score += runningBalanceCargoBookingBeltRes;
        long decodeCargoBookingKioskRes = VTSCargoBookingAdapter.decodeCargoBookingKiosk("RAMP");
        score += decodeCargoBookingKioskRes;
        String inspectCargoBookingUpgradeVerdictRes = VTSCargoBookingValidator.inspectCargoBookingUpgradeVerdict(units * 4L + 30L, units * 6L + 7L);
        notes = notes + ("|" + inspectCargoBookingUpgradeVerdictRes);
        long nextOpenDayCargoBookingApronRes = VTSCargoBookingSchedule.nextOpenDayCargoBookingApron(228L, new ArrayList<>(List.of(71L, 32L, 11L)));
        score += nextOpenDayCargoBookingApronRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double bagExcessFeeCargoBookingFuelRes = VTSCargoBookingCalc.bagExcessFeeCargoBookingFuel((double) units * 3.42 + 8.1, (double) units * 2.21 + 5.6, (double) units * 1.69 + 27.2, (double) units * 3.98 + 4.3);
        score += (long) bagExcessFeeCargoBookingFuelRes;
        boolean validateCargoBookingHoldRes = VTSCargoBookingValidator.validateCargoBookingHold(10L, 2433L);
        if (validateCargoBookingHoldRes) score += 2L;
        String stampCargoBookingRes = VTSCargoBooking.stampCargoBooking(caseId + "-b", caseId + "-c", units * 3L + 9L, units * 5L + 17L);
        notes = notes + (";" + stampCargoBookingRes);
        String routeCargoBookingHangarRes = VTSCargoBookingPolicy.routeCargoBookingHangar(units * 2L + 27L, units * 2L + 9L, units * 7L + 11L);
        notes = notes + ("," + routeCargoBookingHangarRes);
        double crewDutyHoursCargoBookingHoldRes = VTSCargoBookingCalc.crewDutyHoursCargoBookingHold((double) units * 3.05 + 23.1, (double) units * 1.42 + 20.5, (double) units * 2.37 + 23.6);
        score += (long) crewDutyHoursCargoBookingHoldRes;
        long receiveCargoBookingTaxiWeightRes = VTSCargoBookingHandler.receiveCargoBookingTaxiWeight("unknown", units * 5L + 8L, units * 8L + 22L);
        score += receiveCargoBookingTaxiWeightRes;
        long missedRunsCargoBookingStandRes = VTSCargoBookingSchedule.missedRunsCargoBookingStand(units * 4L + 37L, units * 7L + 13L);
        score += missedRunsCargoBookingStandRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoBookingBagRes = VTSCargoBookingSchedule.nextRunCargoBookingBag(units * 1L + 11L);
        score += nextRunCargoBookingBagRes;
        String stampCargoBookingRadarRes = VTSCargoBookingAuditHook.stampCargoBookingRadar("agent", "ops", 2426L, 2268L);
        notes = notes + ("|" + stampCargoBookingRadarRes);
        boolean checkWindowCargoBookingRes = VTSCargoBooking.checkWindowCargoBooking(1878L, 2583L, 2994L);
        if (checkWindowCargoBookingRes) score += 7L;
        String snapshotCargoBookingBoardingRes = VTSCargoBookingMapper.snapshotCargoBookingBoarding("A1", units * 4L + 7L);
        notes = notes + ("|" + snapshotCargoBookingBoardingRes);
        long unmatchedCargoBookingRes = VTSCargoBooking.unmatchedCargoBooking(new ArrayList<>(List.of(78L, 68L, 79L)), new ArrayList<>(List.of(71L, 36L, 77L, 44L, 48L)), 425L);
        score += unmatchedCargoBookingRes;
        String routeCargoBookingHoldTreeRes = VTSCargoBookingPolicy.routeCargoBookingHoldTree(units * 6L + 12L, units * 1L + 21L, units * 8L + 20L);
        notes = notes + (";" + routeCargoBookingHoldTreeRes);
        String checkpointCargoBookingMileageRes = VTSCargoBookingAuditHook.checkpointCargoBookingMileage("batch", 632L);
        notes = notes + ("/" + checkpointCargoBookingMileageRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingCargoBookingRes = VTSCargoBooking.pointsLoadingCargoBooking(2650L, 2581L);
        score += pointsLoadingCargoBookingRes;
        long checkCargoBookingApronMaskRes = VTSCargoBookingValidator.checkCargoBookingApronMask(units * 7L + 35L, units * 5L + 11L);
        score += checkCargoBookingApronMaskRes;
        String negotiateCargoBookingDeiceRes = VTSCargoBookingAdapter.negotiateCargoBookingDeice(2370L, "DISPATCH");
        notes = notes + ("/" + negotiateCargoBookingDeiceRes);
        List<Long> spreadCargoBookingRes = VTSCargoBooking.spreadCargoBooking(2424L, new ArrayList<>(List.of(23L, 13L, 79L)));
        score += spreadCargoBookingRes.size();
        String auditCargoBookingRes = VTSCargoBooking.auditCargoBooking(caseId + "-b", caseId + "-c", units * 1L + 35L, units * 9L + 3L);
        notes = notes + (";" + auditCargoBookingRes);
        String wrapCargoBookingSectorRes = VTSCargoBookingAdapter.wrapCargoBookingSector("GALLEY", 1350L);
        notes = notes + ("|" + wrapCargoBookingSectorRes);
        double ancillaryShareCargoBookingBoardingRes = VTSCargoBookingCalc.ancillaryShareCargoBookingBoarding((double) units * 1.34 + 4.3, (double) units * 0.67 + 2.0);
        score += (long) ancillaryShareCargoBookingBoardingRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunCargoBookingHoldRes = VTSCargoBookingSchedule.nextRunCargoBookingHold(units * 9L + 28L);
        score += nextRunCargoBookingHoldRes;
        String stampCargoBookingConnectRes = VTSCargoBookingAuditHook.stampCargoBookingConnect("ops", "batch", 1024L, 1404L);
        notes = notes + ("/" + stampCargoBookingConnectRes);
        long spreadOfCargoBookingBeltRes = VTSCargoBookingJob.spreadOfCargoBookingBelt(new ArrayList<>(List.of(units * 4L + 34L, units * 5L + 23L, units * 4L + 20L, units * 9L + 25L)));
        score += spreadOfCargoBookingBeltRes;
        double reserveFuelKgCargoBookingRadarRes = VTSCargoBookingCalc.reserveFuelKgCargoBookingRadar((double) units * 0.92 + 19.6, (double) units * 2.14 + 16.6, (double) units * 0.75 + 24.4);
        score += (long) reserveFuelKgCargoBookingRadarRes;
        long missedRunsCargoBookingKioskRes = VTSCargoBookingSchedule.missedRunsCargoBookingKiosk(units * 7L + 14L, units * 9L + 36L);
        score += missedRunsCargoBookingKioskRes;
        double loadFactorPctCargoBookingBlockRes = VTSCargoBookingCalc.loadFactorPctCargoBookingBlock((double) units * 1.91 + 29.5, (double) units * 1.96 + 15.3);
        score += (long) loadFactorPctCargoBookingBlockRes;
        double reserveFuelKgCargoBookingMileageRes = VTSCargoBookingCalc.reserveFuelKgCargoBookingMileage((double) units * 1.45 + 9.8, (double) units * 1.71 + 19.4, (double) units * 1.2 + 12.6);
        score += (long) reserveFuelKgCargoBookingMileageRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long trimmedAverageCargoBookingRes = VTSCargoBooking.trimmedAverageCargoBooking(new ArrayList<>(List.of(70L, 68L, 11L, 39L, 31L)), new ArrayList<>(List.of(46L, 88L, 1L, 69L)));
        score += trimmedAverageCargoBookingRes;
        double ancillaryShareCargoBookingBagRes = VTSCargoBookingCalc.ancillaryShareCargoBookingBag((double) units * 2.79 + 3.0, (double) units * 1.76 + 11.5);
        score += (long) ancillaryShareCargoBookingBagRes;
        double reserveFuelKgCargoBookingMealRes = VTSCargoBookingCalc.reserveFuelKgCargoBookingMeal((double) units * 3.02 + 4.8, (double) units * 3.05 + 27.9, (double) units * 1.29 + 20.6);
        score += (long) reserveFuelKgCargoBookingMealRes;
        String routeCargoBookingKioskRes = VTSCargoBookingPolicy.routeCargoBookingKiosk(units * 3L + 33L, units * 6L + 36L, units * 9L + 27L);
        notes = notes + ("|" + routeCargoBookingKioskRes);
        String inspectCargoBookingApronVerdictRes = VTSCargoBookingValidator.inspectCargoBookingApronVerdict(units * 6L + 23L, units * 5L + 36L);
        notes = notes + ("/" + inspectCargoBookingApronVerdictRes);
        long checkCargoBookingBlockErrorsRes = VTSCargoBookingValidator.checkCargoBookingBlockErrors(units * 8L + 28L, units * 1L + 34L);
        score += checkCargoBookingBlockErrorsRes;
        long roundedPriceCargoBookingRes = VTSCargoBooking.roundedPriceCargoBooking(units * 5L + 2L, units * 9L + 32L, (units % 2L) == 0L);
        score += roundedPriceCargoBookingRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCargoBookingCargoRes = VTSCargoBookingJob.collapseRepeatsCargoBookingCargo(new ArrayList<>(List.of(units * 2L + 40L, units * 7L + 22L, units * 4L + 26L)));
        score += collapseRepeatsCargoBookingCargoRes;
        long longestStreakCargoBookingPaxRes = VTSCargoBookingJob.longestStreakCargoBookingPax(new ArrayList<>(List.of(units * 5L + 17L, units * 8L + 38L, units * 7L + 34L)), units * 5L + 29L);
        score += longestStreakCargoBookingPaxRes;
        String classifyCargoBookingRadarTreeRes = VTSCargoBookingPolicy.classifyCargoBookingRadarTree(2822L, 1975L, 137L);
        notes = notes + ("|" + classifyCargoBookingRadarTreeRes);
        String classifyCargoBookingDispatchLadderRes = VTSCargoBookingPolicy.classifyCargoBookingDispatchLadder(units * 9L + 33L, units * 5L + 20L);
        notes = notes + ("|" + classifyCargoBookingDispatchLadderRes);
        long inspectCargoBookingHoldMaskRes = VTSCargoBookingValidator.inspectCargoBookingHoldMask(861L, 398L);
        score += inspectCargoBookingHoldMaskRes;
        long receiveCargoBookingPaxWeightRes = VTSCargoBookingHandler.receiveCargoBookingPaxWeight("meal", 2076L, 146L);
        score += receiveCargoBookingPaxWeightRes;
        boolean reactCargoBookingTailAcceptsRes = VTSCargoBookingHandler.reactCargoBookingTailAccepts("pay", units * 9L + 8L, units * 8L + 10L);
        if (reactCargoBookingTailAcceptsRes) score += 1L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCargoBookingCrewAmountRes = VTSCargoBookingHandler.handleCargoBookingCrewAmount("kiosk", units * 4L + 15L, units * 8L + 24L);
        score += handleCargoBookingCrewAmountRes;
        String classifyCargoBookingGateMemberRes = VTSCargoBookingPolicy.classifyCargoBookingGateMember(units * 5L + 26L, units * 2L + 18L, (units % 2L) == 1L);
        notes = notes + ("|" + classifyCargoBookingGateMemberRes);
        double ancillaryShareCargoBookingGateRes = VTSCargoBookingCalc.ancillaryShareCargoBookingGate((double) units * 2.03 + 21.6, (double) units * 3.65 + 29.8);
        score += (long) ancillaryShareCargoBookingGateRes;
        String trailCargoBookingHangarRes = VTSCargoBookingAuditHook.trailCargoBookingHangar("ops", "desk", 2139L, 2460L);
        notes = notes + ("," + trailCargoBookingHangarRes);
        long missedRunsCargoBookingBoardingRes = VTSCargoBookingSchedule.missedRunsCargoBookingBoarding(2340L, 29L);
        score += missedRunsCargoBookingBoardingRes;
        long checkDigitCargoBookingRes = VTSCargoBooking.checkDigitCargoBooking(units * 6L + 7L);
        score += checkDigitCargoBookingRes;
        String encodeCargoBookingManifestRes = VTSCargoBookingAdapter.encodeCargoBookingManifest(1346L);
        notes = notes + ("/" + encodeCargoBookingManifestRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCargoBookingBoardingRes = VTSCargoBookingJob.excessCargoBookingBoarding(new ArrayList<>(List.of(70L, 83L, 67L, 31L, 70L)), 2092L);
        score += excessCargoBookingBoardingRes;
        boolean flagRepeatCargoBookingRes = VTSCargoBooking.flagRepeatCargoBooking(new ArrayList<>(List.of(21L, 6L, 80L)), 969L, 2970L);
        if (flagRepeatCargoBookingRes) score += 2L;
        boolean enforceCargoBookingLimitRes = VTSCargoBooking.enforceCargoBookingLimit(37.2, 114.1, 36.4);
        if (enforceCargoBookingLimitRes) score += 2L;
        long missedRunsCargoBookingPaxRes = VTSCargoBookingSchedule.missedRunsCargoBookingPax(units * 9L + 6L, units * 1L + 34L);
        score += missedRunsCargoBookingPaxRes;
        String classifyCargoBookingCrewTreeRes = VTSCargoBookingPolicy.classifyCargoBookingCrewTree(21L, 77L, 1109L);
        notes = notes + ("," + classifyCargoBookingCrewTreeRes);
        long nextOpenDayCargoBookingUpliftRes = VTSCargoBookingSchedule.nextOpenDayCargoBookingUplift(units * 7L + 2L, new ArrayList<>(List.of(units * 3L + 28L, units * 2L + 8L, units * 4L + 19L)));
        score += nextOpenDayCargoBookingUpliftRes;
        double bagExcessFeeCargoBookingPushbackRes = VTSCargoBookingCalc.bagExcessFeeCargoBookingPushback((double) units * 3.45 + 9.5, (double) units * 1.98 + 19.1, (double) units * 1.98 + 21.9, (double) units * 1.06 + 26.4);
        score += (long) bagExcessFeeCargoBookingPushbackRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCargoBookingMealRes = VTSCargoBookingJob.chunkByLoadCargoBookingMeal(new ArrayList<>(List.of(1L, 16L, 39L)), 2626L);
        score += chunkByLoadCargoBookingMealRes.size();
        long averageCargoBookingWeightedRes = VTSCargoBooking.averageCargoBookingWeighted(new ArrayList<>(List.of(50L, 80L, 14L, 80L)), new ArrayList<>(List.of(40L, 25L, 81L, 51L)));
        score += averageCargoBookingWeightedRes;
        long grantCargoBookingWithinRes = VTSCargoBooking.grantCargoBookingWithin(units * 9L + 3L, units * 4L + 27L, units * 6L + 8L);
        score += grantCargoBookingWithinRes;
        String decideCargoBookingSectorScoreRes = VTSCargoBookingPolicy.decideCargoBookingSectorScore(900L, 616L, 2781L);
        notes = notes + (";" + decideCargoBookingSectorScoreRes);
        List<Long> tallyBandsCargoBookingUpgradeRes = VTSCargoBookingJob.tallyBandsCargoBookingUpgrade(new ArrayList<>(List.of(units * 5L + 29L, units * 4L + 13L, units * 7L + 28L)));
        score += tallyBandsCargoBookingUpgradeRes.size();
        String negotiateCargoBookingKioskRes = VTSCargoBookingAdapter.negotiateCargoBookingKiosk(1691L, "APRON");
        notes = notes + ("/" + negotiateCargoBookingKioskRes);
        long decodeCargoBookingRadarRes = VTSCargoBookingAdapter.decodeCargoBookingRadar("TICKETED");
        score += decodeCargoBookingRadarRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCargoBookingMileageRes = VTSCargoBookingJob.longestStreakCargoBookingMileage(new ArrayList<>(List.of(units * 4L + 17L, units * 7L + 35L, units * 2L + 28L)), units * 7L + 14L);
        score += longestStreakCargoBookingMileageRes;
        long ageCargoBookingRes = VTSCargoBooking.ageCargoBooking(units * 9L + 31L, units * 7L + 29L);
        score += ageCargoBookingRes;
        double reserveFuelKgCargoBookingRadarRampRes = VTSCargoBookingCalc.reserveFuelKgCargoBookingRadarRamp((double) units * 2.34 + 16.4, (double) units * 1.7 + 26.3, (double) units * 2.67 + 10.5);
        score += (long) reserveFuelKgCargoBookingRadarRampRes;
        long excessCargoBookingDispatchRes = VTSCargoBookingJob.excessCargoBookingDispatch(new ArrayList<>(List.of(15L, 77L, 62L, 53L)), 458L);
        score += excessCargoBookingDispatchRes;
        String exportCargoBookingBlockRes = VTSCargoBookingMapper.exportCargoBookingBlock("A1", units * 7L + 38L);
        notes = notes + ("/" + exportCargoBookingBlockRes);
        long excessCargoBookingWeatherRes = VTSCargoBookingJob.excessCargoBookingWeather(new ArrayList<>(List.of(units * 2L + 7L, units * 3L + 32L, units * 6L + 11L, units * 2L + 6L)), units * 7L + 24L);
        score += excessCargoBookingWeatherRes;
        long nextRunCargoBookingWeatherRes = VTSCargoBookingSchedule.nextRunCargoBookingWeather(2569L);
        score += nextRunCargoBookingWeatherRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCargoBookingGalleyRes = VTSCargoBookingAdapter.decodeCargoBookingGalley("SLOT");
        score += decodeCargoBookingGalleyRes;
        double deiceFluidLitresCargoBookingDispatchRes = VTSCargoBookingCalc.deiceFluidLitresCargoBookingDispatch((double) units * 0.7 + 26.1, (double) units * 2.37 + 2.7, (double) units * 3.28 + 18.5);
        score += (long) deiceFluidLitresCargoBookingDispatchRes;
        long envelopeSumCargoBookingWeatherRes = VTSCargoBookingAdapter.envelopeSumCargoBookingWeather(new ArrayList<>(List.of(units * 8L + 3L, units * 7L + 16L, units * 5L + 15L)));
        score += envelopeSumCargoBookingWeatherRes;
        String decideCargoBookingPaxTreeRes = VTSCargoBookingPolicy.decideCargoBookingPaxTree(1166L, 2539L, 2233L);
        notes = notes + ("/" + decideCargoBookingPaxTreeRes);
        String trailCargoBookingSlottingRes = VTSCargoBookingAuditHook.trailCargoBookingSlotting(caseId + "-a", caseId + "-b", units * 9L + 29L, units * 4L + 15L);
        notes = notes + ("|" + trailCargoBookingSlottingRes);
        long screenCargoBookingDispatchErrorsRes = VTSCargoBookingValidator.screenCargoBookingDispatchErrors(units * 4L + 33L, units * 7L + 27L);
        score += screenCargoBookingDispatchErrorsRes;
        long vetCargoBookingStandMaskRes = VTSCargoBookingValidator.vetCargoBookingStandMask(units * 7L + 6L, units * 7L + 20L);
        score += vetCargoBookingStandMaskRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCargoBookingTowAmountRes = VTSCargoBookingHandler.receiveCargoBookingTowAmount("hold", units * 6L + 24L, units * 6L + 26L);
        score += receiveCargoBookingTowAmountRes;
        String vetCargoBookingDispatchNotesRes = VTSCargoBookingValidator.vetCargoBookingDispatchNotes(units * 7L + 2L, units * 8L + 16L);
        notes = notes + ("/" + vetCargoBookingDispatchNotesRes);
        String routeCargoBookingSlotTreeRes = VTSCargoBookingPolicy.routeCargoBookingSlotTree(2334L, 352L, 2880L);
        notes = notes + (";" + routeCargoBookingSlotTreeRes);
        String labelCargoBookingDispatchRes = VTSCargoBookingMapper.labelCargoBookingDispatch(units * 6L + 27L, "B2");
        notes = notes + (";" + labelCargoBookingDispatchRes);
        long reactCargoBookingBeltWeightRes = VTSCargoBookingHandler.reactCargoBookingBeltWeight("unknown", units * 8L + 6L, units * 6L + 24L);
        score += reactCargoBookingBeltWeightRes;
        double reserveFuelKgCargoBookingCabinRes = VTSCargoBookingCalc.reserveFuelKgCargoBookingCabin((double) units * 1.89 + 11.8, (double) units * 2.12 + 13.0, (double) units * 3.33 + 27.0);
        score += (long) reserveFuelKgCargoBookingCabinRes;
        String encodeCargoBookingStandRes = VTSCargoBookingAdapter.encodeCargoBookingStand(units * 7L + 7L);
        notes = notes + ("|" + encodeCargoBookingStandRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCargoBookingManifestRes = VTSCargoBookingAuditHook.checkpointCargoBookingManifest("ops", 1006L);
        notes = notes + ("," + checkpointCargoBookingManifestRes);
        String rateCargoBookingPaxTreeRes = VTSCargoBookingPolicy.rateCargoBookingPaxTree(units * 1L + 30L, units * 8L + 27L, units * 7L + 35L);
        notes = notes + ("," + rateCargoBookingPaxTreeRes);
        long forecastCargoBookingRecentRes = VTSCargoBooking.forecastCargoBookingRecent(new ArrayList<>(List.of(54L, 15L, 82L, 49L, 10L)));
        score += forecastCargoBookingRecentRes;
        boolean vetCargoBookingCrewOkRes = VTSCargoBookingValidator.vetCargoBookingCrewOk(units * 7L + 14L, units * 9L + 34L);
        if (vetCargoBookingCrewOkRes) score += 2L;
        double loadFactorPctCargoBookingConnectRes = VTSCargoBookingCalc.loadFactorPctCargoBookingConnect((double) units * 2.72 + 21.7, (double) units * 2.52 + 13.0);
        score += (long) loadFactorPctCargoBookingConnectRes;
        String decideCargoBookingLoungeRes = VTSCargoBookingPolicy.decideCargoBookingLounge(units * 5L + 2L, units * 6L + 37L, units * 6L + 33L);
        notes = notes + (";" + decideCargoBookingLoungeRes);
        String digestCargoBookingFuelRes = VTSCargoBookingMapper.digestCargoBookingFuel(units * 5L + 1L, "A1");
        notes = notes + ("/" + digestCargoBookingFuelRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotCargoBookingManifestRes = VTSCargoBookingMapper.snapshotCargoBookingManifest("", units * 9L + 28L);
        notes = notes + ("," + snapshotCargoBookingManifestRes);
        long longestStreakCargoBookingBeltRes = VTSCargoBookingJob.longestStreakCargoBookingBelt(new ArrayList<>(List.of(80L, 84L, 29L, 57L, 9L)), 1703L);
        score += longestStreakCargoBookingBeltRes;
        String summaryCargoBookingUpliftRes = VTSCargoBookingMapper.summaryCargoBookingUplift(units * 5L + 16L, "B2");
        notes = notes + ("|" + summaryCargoBookingUpliftRes);
        long runningBalanceCargoBookingTowRes = VTSCargoBookingJob.runningBalanceCargoBookingTow(new ArrayList<>(List.of(75L, 55L, 51L, 42L, 86L)), 1878L);
        score += runningBalanceCargoBookingTowRes;
        String slotForCargoBookingRes = VTSCargoBooking.slotForCargoBooking(46L, 6L);
        notes = notes + (";" + slotForCargoBookingRes);
        String stateOfServiceCargoBookingRes = VTSCargoBooking.stateOfServiceCargoBooking(units * 3L + 40L, units * 6L + 13L);
        notes = notes + (";" + stateOfServiceCargoBookingRes);
        String negotiateCargoBookingApronRes = VTSCargoBookingAdapter.negotiateCargoBookingApron(1019L, "KIOSK");
        notes = notes + ("/" + negotiateCargoBookingApronRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoBooking review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long delayCargoBookingRetryRes = VTSCargoBooking.delayCargoBookingRetry(357L, 956L, 1969L);
        score += delayCargoBookingRetryRes;
        long reactCargoBookingFareWeightRes = VTSCargoBookingHandler.reactCargoBookingFareWeight("expire", units * 8L + 14L, units * 9L + 20L);
        score += reactCargoBookingFareWeightRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoBooking(String caseId, long units) {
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
