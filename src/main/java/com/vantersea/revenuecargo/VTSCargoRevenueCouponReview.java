package com.vantersea.revenuecargo;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CargoRevenueCoupon: runs every rule and layer of the entity in steps. */
public final class VTSCargoRevenueCouponReview {
    private VTSCargoRevenueCouponReview() {}

    // CargoRevenueCoupon review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCargoRevenueCouponRampRes = VTSCargoRevenueCouponSchedule.isDueCargoRevenueCouponRamp(613L, 1748L, 2105L);
        if (isDueCargoRevenueCouponRampRes) score += 7L;
        long countOverCargoRevenueCouponRes = VTSCargoRevenueCoupon.countOverCargoRevenueCoupon(new ArrayList<>(List.of(26L, 79L, 29L)), 2344L);
        score += countOverCargoRevenueCouponRes;
        boolean canProcessCargoRevenueCouponRes = VTSCargoRevenueCoupon.canProcessCargoRevenueCoupon(1131L, 1896L, 509L);
        if (canProcessCargoRevenueCouponRes) score += 7L;
        String gradeCargoRevenueCouponCrewTreeRes = VTSCargoRevenueCouponPolicy.gradeCargoRevenueCouponCrewTree(units * 1L + 14L, units * 2L + 27L, units * 1L + 33L);
        notes = notes + ("|" + gradeCargoRevenueCouponCrewTreeRes);
        long envelopeSumCargoRevenueCouponConnectRes = VTSCargoRevenueCouponAdapter.envelopeSumCargoRevenueCouponConnect(new ArrayList<>(List.of(units * 8L + 5L, units * 9L + 1L, units * 7L + 7L, units * 4L + 24L, units * 5L + 13L)));
        score += envelopeSumCargoRevenueCouponConnectRes;
        long nextOpenDayCargoRevenueCouponBlockRes = VTSCargoRevenueCouponSchedule.nextOpenDayCargoRevenueCouponBlock(639L, new ArrayList<>(List.of(12L, 57L, 24L, 79L, 27L)));
        score += nextOpenDayCargoRevenueCouponBlockRes;
        long overflowCostCargoRevenueCouponRes = VTSCargoRevenueCoupon.overflowCostCargoRevenueCoupon(521L, 2404L);
        score += overflowCostCargoRevenueCouponRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCargoRevenueCouponSlotRes = VTSCargoRevenueCouponSchedule.nextOpenDayCargoRevenueCouponSlot(1919L, new ArrayList<>(List.of(18L, 50L, 23L)));
        score += nextOpenDayCargoRevenueCouponSlotRes;
        long smoothCargoRevenueCouponDemandRes = VTSCargoRevenueCoupon.smoothCargoRevenueCouponDemand(new ArrayList<>(List.of(73L, 84L, 25L, 50L)));
        score += smoothCargoRevenueCouponDemandRes;
        long absorbCargoRevenueCouponRerouteWeightRes = VTSCargoRevenueCouponHandler.absorbCargoRevenueCouponRerouteWeight("slotting", 2308L, 1079L);
        score += absorbCargoRevenueCouponRerouteWeightRes;
        double turnBufferMinCargoRevenueCouponWeatherRes = VTSCargoRevenueCouponCalc.turnBufferMinCargoRevenueCouponWeather((double) units * 2.86 + 21.4, (double) units * 0.78 + 19.8, (double) units * 0.57 + 6.0, (double) units * 0.65 + 22.6);
        score += (long) turnBufferMinCargoRevenueCouponWeatherRes;
        List<Long> rationCargoRevenueCouponRes = VTSCargoRevenueCoupon.rationCargoRevenueCoupon(new ArrayList<>(List.of(units * 1L + 6L, units * 9L + 29L, units * 7L + 29L, units * 4L + 2L)), units * 8L + 16L);
        score += rationCargoRevenueCouponRes.size();
        boolean reactCargoRevenueCouponTaxiAcceptsRes = VTSCargoRevenueCouponHandler.reactCargoRevenueCouponTaxiAccepts("settle", units * 3L + 4L, units * 3L + 24L);
        if (reactCargoRevenueCouponTaxiAcceptsRes) score += 4L;
        String hysteresisCargoRevenueCouponRes = VTSCargoRevenueCoupon.hysteresisCargoRevenueCoupon(units * 8L + 14L, caseId + "-c");
        notes = notes + ("|" + hysteresisCargoRevenueCouponRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCargoRevenueCouponMileageRes = VTSCargoRevenueCouponMapper.exportCargoRevenueCouponMileage((units % 2L) == 0L, units * 1L + 18L);
        notes = notes + (";" + exportCargoRevenueCouponMileageRes);
        long excessCargoRevenueCouponTailRes = VTSCargoRevenueCouponJob.excessCargoRevenueCouponTail(new ArrayList<>(List.of(65L, 37L, 1L, 49L)), 2653L);
        score += excessCargoRevenueCouponTailRes;
        String vetCargoRevenueCouponTaxiNotesRes = VTSCargoRevenueCouponValidator.vetCargoRevenueCouponTaxiNotes(units * 1L + 15L, units * 7L + 40L);
        notes = notes + ("|" + vetCargoRevenueCouponTaxiNotesRes);
        long compoundCargoRevenueCouponPenaltyRes = VTSCargoRevenueCoupon.compoundCargoRevenueCouponPenalty(609L, 2015L);
        score += compoundCargoRevenueCouponPenaltyRes;
        String receiveCargoRevenueCouponCouponStrictRes = VTSCargoRevenueCouponHandler.receiveCargoRevenueCouponCouponStrict("bill", 2070L, 22L);
        notes = notes + ("|" + receiveCargoRevenueCouponCouponStrictRes);
        long checkCargoRevenueCouponPalletErrorsRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponPalletErrors(units * 2L + 34L, units * 4L + 10L);
        score += checkCargoRevenueCouponPalletErrorsRes;
        double turnBufferMinCargoRevenueCouponTaxiRes = VTSCargoRevenueCouponCalc.turnBufferMinCargoRevenueCouponTaxi((double) units * 3.59 + 13.1, (double) units * 2.82 + 11.0, (double) units * 2.63 + 23.0, (double) units * 1.06 + 28.6);
        score += (long) turnBufferMinCargoRevenueCouponTaxiRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoRevenueCouponSlotCouponRes = VTSCargoRevenueCouponJob.sampledSumCargoRevenueCouponSlotCoupon(new ArrayList<>(List.of(units * 7L + 34L, units * 3L + 9L, units * 7L + 27L, units * 6L + 40L, units * 6L + 1L)));
        score += sampledSumCargoRevenueCouponSlotCouponRes;
        long missedRunsCargoRevenueCouponPushbackRes = VTSCargoRevenueCouponSchedule.missedRunsCargoRevenueCouponPushback(1542L, 413L);
        score += missedRunsCargoRevenueCouponPushbackRes;
        String encodeCargoRevenueCouponSlotApronRes = VTSCargoRevenueCouponAdapter.encodeCargoRevenueCouponSlotApron(units * 1L + 40L);
        notes = notes + ("," + encodeCargoRevenueCouponSlotApronRes);
        String reactCargoRevenueCouponFuelRes = VTSCargoRevenueCouponHandler.reactCargoRevenueCouponFuel("settle", units * 8L + 38L);
        notes = notes + (";" + reactCargoRevenueCouponFuelRes);
        long reconcileCargoRevenueCouponRes = VTSCargoRevenueCoupon.reconcileCargoRevenueCoupon(new ArrayList<>(List.of(73L, 58L, 62L)), new ArrayList<>(List.of(32L, 5L, 27L, 9L, 23L)), 1836L);
        score += reconcileCargoRevenueCouponRes;
        String trailCargoRevenueCouponRampRes = VTSCargoRevenueCouponAuditHook.trailCargoRevenueCouponRamp("ops", "desk", 2941L, 1855L);
        notes = notes + ("/" + trailCargoRevenueCouponRampRes);
        String auditCargoRevenueCouponSectorRes = VTSCargoRevenueCouponAuditHook.auditCargoRevenueCouponSector(caseId + "-c", caseId + "-b", units * 3L + 4L, units * 4L + 26L);
        notes = notes + (";" + auditCargoRevenueCouponSectorRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCargoRevenueCouponRerouteRes = VTSCargoRevenueCouponCalc.turnBufferMinCargoRevenueCouponReroute((double) units * 2.23 + 7.0, (double) units * 3.11 + 7.6, (double) units * 2.64 + 5.0, (double) units * 0.9 + 3.0);
        score += (long) turnBufferMinCargoRevenueCouponRerouteRes;
        List<Long> chunkByLoadCargoRevenueCouponFuelRes = VTSCargoRevenueCouponJob.chunkByLoadCargoRevenueCouponFuel(new ArrayList<>(List.of(units * 8L + 21L, units * 5L + 35L, units * 2L + 17L, units * 7L + 10L, units * 5L + 1L)), units * 2L + 39L);
        score += chunkByLoadCargoRevenueCouponFuelRes.size();
        long excessCargoRevenueCouponSlottingRes = VTSCargoRevenueCouponJob.excessCargoRevenueCouponSlotting(new ArrayList<>(List.of(6L, 15L, 68L, 28L)), 450L);
        score += excessCargoRevenueCouponSlottingRes;
        List<Long> chunkByLoadCargoRevenueCouponConnectRes = VTSCargoRevenueCouponJob.chunkByLoadCargoRevenueCouponConnect(new ArrayList<>(List.of(12L, 43L, 82L)), 2549L);
        score += chunkByLoadCargoRevenueCouponConnectRes.size();
        String viewCargoRevenueCouponLoadRes = VTSCargoRevenueCouponMapper.viewCargoRevenueCouponLoad(units * 9L + 39L, units * 3L + 30L, (units % 2L) == 1L);
        notes = notes + ("," + viewCargoRevenueCouponLoadRes);
        long batchCountCargoRevenueCouponStandRes = VTSCargoRevenueCouponJob.batchCountCargoRevenueCouponStand(new ArrayList<>(List.of(23L, 39L, 9L, 5L)), 2554L);
        score += batchCountCargoRevenueCouponStandRes;
        double ancillaryShareCargoRevenueCouponBeltRes = VTSCargoRevenueCouponCalc.ancillaryShareCargoRevenueCouponBelt((double) units * 3.86 + 5.5, (double) units * 1.69 + 10.9);
        score += (long) ancillaryShareCargoRevenueCouponBeltRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCargoRevenueCouponMealRes = VTSCargoRevenueCouponPolicy.classifyCargoRevenueCouponMeal(2299L, 2816L, 2435L);
        notes = notes + ("/" + classifyCargoRevenueCouponMealRes);
        String routeCargoRevenueCouponUpgradeRes = VTSCargoRevenueCouponPolicy.routeCargoRevenueCouponUpgrade(units * 9L + 35L, units * 9L + 25L, units * 5L + 22L);
        notes = notes + (";" + routeCargoRevenueCouponUpgradeRes);
        String snapshotCargoRevenueCouponCargoRes = VTSCargoRevenueCouponMapper.snapshotCargoRevenueCouponCargo(units * 4L + 4L, units * 4L + 16L, (units % 2L) == 1L);
        notes = notes + (";" + snapshotCargoRevenueCouponCargoRes);
        String respondCargoRevenueCouponSlotRes = VTSCargoRevenueCouponHandler.respondCargoRevenueCouponSlot("pushback", units * 1L + 18L);
        notes = notes + (";" + respondCargoRevenueCouponSlotRes);
        long nearestCargoRevenueCouponPointRes = VTSCargoRevenueCoupon.nearestCargoRevenueCouponPoint(units * 6L + 33L, new ArrayList<>(List.of(units * 2L + 29L, units * 1L + 32L, units * 2L + 18L, units * 2L + 14L)));
        score += nearestCargoRevenueCouponPointRes;
        long sampledSumCargoRevenueCouponCrewRes = VTSCargoRevenueCouponJob.sampledSumCargoRevenueCouponCrew(new ArrayList<>(List.of(units * 3L + 23L, units * 4L + 6L, units * 3L + 7L)));
        score += sampledSumCargoRevenueCouponCrewRes;
        long bestOfferCargoRevenueCouponRes = VTSCargoRevenueCoupon.bestOfferCargoRevenueCoupon(units * 8L + 24L, units * 9L + 20L, (units % 2L) == 1L);
        score += bestOfferCargoRevenueCouponRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoRevenueCouponBeltVerdictRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponBeltVerdict(2367L, 210L);
        notes = notes + (";" + checkCargoRevenueCouponBeltVerdictRes);
        double turnBufferMinCargoRevenueCouponRerouteSectorRes = VTSCargoRevenueCouponCalc.turnBufferMinCargoRevenueCouponRerouteSector((double) units * 1.38 + 9.2, (double) units * 3.46 + 5.8, (double) units * 2.5 + 4.4, (double) units * 1.8 + 19.4);
        score += (long) turnBufferMinCargoRevenueCouponRerouteSectorRes;
        long scoreCargoRevenueCouponRes = VTSCargoRevenueCoupon.scoreCargoRevenueCoupon(units * 6L + 24L, units * 5L + 22L, units * 4L + 39L, (units % 2L) == 1L);
        score += scoreCargoRevenueCouponRes;
        String encodeCargoRevenueCouponSlotRes = VTSCargoRevenueCouponAdapter.encodeCargoRevenueCouponSlot(2044L);
        notes = notes + ("/" + encodeCargoRevenueCouponSlotRes);
        String routeCargoRevenueCouponGateMemberRes = VTSCargoRevenueCouponPolicy.routeCargoRevenueCouponGateMember(1879L, 557L, true);
        notes = notes + ("|" + routeCargoRevenueCouponGateMemberRes);
        String trailCargoRevenueCouponRes = VTSCargoRevenueCoupon.trailCargoRevenueCoupon(caseId + "-a", caseId + "-d", units * 6L + 17L, units * 8L + 31L);
        notes = notes + ("/" + trailCargoRevenueCouponRes);
        double ancillaryShareCargoRevenueCouponBlockRes = VTSCargoRevenueCouponCalc.ancillaryShareCargoRevenueCouponBlock((double) units * 1.11 + 19.6, (double) units * 2.3 + 26.1);
        score += (long) ancillaryShareCargoRevenueCouponBlockRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCargoRevenueCouponFareVerdictRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponFareVerdict(units * 5L + 14L, units * 3L + 35L);
        notes = notes + ("|" + checkCargoRevenueCouponFareVerdictRes);
        long tallyCargoRevenueCouponBlockFactorRes = VTSCargoRevenueCoupon.tallyCargoRevenueCouponBlockFactor(2515L);
        score += tallyCargoRevenueCouponBlockFactorRes;
        long receiveCargoRevenueCouponGalleyAmountRes = VTSCargoRevenueCouponHandler.receiveCargoRevenueCouponGalleyAmount("value", 415L, 2305L);
        score += receiveCargoRevenueCouponGalleyAmountRes;
        String exportCargoRevenueCouponStandRes = VTSCargoRevenueCouponMapper.exportCargoRevenueCouponStand((units % 2L) == 1L, units * 8L + 3L);
        notes = notes + (";" + exportCargoRevenueCouponStandRes);
        long discountCargoRevenueCouponRes = VTSCargoRevenueCoupon.discountCargoRevenueCoupon(units * 6L + 35L, units * 9L + 34L, (units % 2L) == 1L);
        score += discountCargoRevenueCouponRes;
        long checkCargoRevenueCouponRerouteErrorsRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponRerouteErrors(2657L, 1118L);
        score += checkCargoRevenueCouponRerouteErrorsRes;
        boolean checkCargoRevenueCouponConnectOkRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponConnectOk(units * 5L + 4L, units * 3L + 20L);
        if (checkCargoRevenueCouponConnectOkRes) score += 5L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCargoRevenueCouponSlottingRes = VTSCargoRevenueCouponMapper.viewCargoRevenueCouponSlotting(units * 9L + 31L, units * 2L + 30L);
        notes = notes + (";" + viewCargoRevenueCouponSlottingRes);
        boolean withinLimitCargoRevenueCouponRes = VTSCargoRevenueCoupon.withinLimitCargoRevenueCoupon((double) units * 3.65 + 28.5, (double) units * 1.4 + 13.6, (double) units * 3.03 + 21.1);
        if (withinLimitCargoRevenueCouponRes) score += 6L;
        double takeoffMassKgCargoRevenueCouponSectorRes = VTSCargoRevenueCouponCalc.takeoffMassKgCargoRevenueCouponSector((double) units * 0.67 + 18.4, (double) units * 1.35 + 6.0, (double) units * 1.7 + 6.0, (double) units * 3.82 + 15.1);
        score += (long) takeoffMassKgCargoRevenueCouponSectorRes;
        long handleCargoRevenueCouponBoardingWeightRes = VTSCargoRevenueCouponHandler.handleCargoRevenueCouponBoardingWeight("value", units * 7L + 9L, units * 2L + 26L);
        score += handleCargoRevenueCouponBoardingWeightRes;
        boolean inspectCargoRevenueCouponRadarOkRes = VTSCargoRevenueCouponValidator.inspectCargoRevenueCouponRadarOk(units * 5L + 2L, units * 6L + 20L);
        if (inspectCargoRevenueCouponRadarOkRes) score += 9L;
        long escalateCargoRevenueCouponRes = VTSCargoRevenueCoupon.escalateCargoRevenueCoupon(units * 5L + 31L, units * 5L + 36L);
        score += escalateCargoRevenueCouponRes;
        long runningBalanceCargoRevenueCouponTurnRes = VTSCargoRevenueCouponJob.runningBalanceCargoRevenueCouponTurn(new ArrayList<>(List.of(units * 1L + 3L, units * 1L + 7L, units * 6L + 5L)), units * 1L + 34L);
        score += runningBalanceCargoRevenueCouponTurnRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCargoRevenueCouponPaxRes = VTSCargoRevenueCouponCalc.reserveFuelKgCargoRevenueCouponPax((double) units * 1.44 + 10.8, (double) units * 2.97 + 16.1, (double) units * 3.5 + 6.3);
        score += (long) reserveFuelKgCargoRevenueCouponPaxRes;
        long nextOpenDayCargoRevenueCouponCabinRes = VTSCargoRevenueCouponSchedule.nextOpenDayCargoRevenueCouponCabin(2361L, new ArrayList<>(List.of(25L, 14L, 14L, 81L)));
        score += nextOpenDayCargoRevenueCouponCabinRes;
        long screenCargoRevenueCouponPushbackErrorsRes = VTSCargoRevenueCouponValidator.screenCargoRevenueCouponPushbackErrors(units * 2L + 33L, units * 2L + 12L);
        score += screenCargoRevenueCouponPushbackErrorsRes;
        long receiveCargoRevenueCouponCouponWeightRes = VTSCargoRevenueCouponHandler.receiveCargoRevenueCouponCouponWeight("settle", units * 7L + 28L, units * 8L + 13L);
        score += receiveCargoRevenueCouponCouponWeightRes;
        String checkpointCargoRevenueCouponPalletRes = VTSCargoRevenueCouponAuditHook.checkpointCargoRevenueCouponPallet("batch", 2140L);
        notes = notes + ("," + checkpointCargoRevenueCouponPalletRes);
        String wrapCargoRevenueCouponFuelRes = VTSCargoRevenueCouponAdapter.wrapCargoRevenueCouponFuel("FARE", 2937L);
        notes = notes + ("/" + wrapCargoRevenueCouponFuelRes);
        List<Long> chunkByLoadCargoRevenueCouponSectorRes = VTSCargoRevenueCouponJob.chunkByLoadCargoRevenueCouponSector(new ArrayList<>(List.of(units * 2L + 3L, units * 8L + 11L, units * 2L + 2L, units * 6L + 37L)), units * 2L + 22L);
        score += chunkByLoadCargoRevenueCouponSectorRes.size();
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCargoRevenueCouponGateRes = VTSCargoRevenueCouponJob.spreadOfCargoRevenueCouponGate(new ArrayList<>(List.of(units * 2L + 32L, units * 6L + 7L, units * 2L + 7L, units * 9L + 40L, units * 9L + 18L)));
        score += spreadOfCargoRevenueCouponGateRes;
        List<Long> spreadCargoRevenueCouponRes = VTSCargoRevenueCoupon.spreadCargoRevenueCoupon(1808L, new ArrayList<>(List.of(77L, 38L, 65L, 38L)));
        score += spreadCargoRevenueCouponRes.size();
        String negotiateCargoRevenueCouponBlockRes = VTSCargoRevenueCouponAdapter.negotiateCargoRevenueCouponBlock(1232L, "RAMP");
        notes = notes + ("/" + negotiateCargoRevenueCouponBlockRes);
        String auditCargoRevenueCouponRes = VTSCargoRevenueCoupon.auditCargoRevenueCoupon(caseId + "-d", caseId + "-b", units * 5L + 16L, units * 8L + 36L);
        notes = notes + ("/" + auditCargoRevenueCouponRes);
        String routeCargoRevenueCouponApronMemberRes = VTSCargoRevenueCouponPolicy.routeCargoRevenueCouponApronMember(units * 5L + 26L, units * 3L + 28L, (units % 2L) == 0L);
        notes = notes + (";" + routeCargoRevenueCouponApronMemberRes);
        String negotiateCargoRevenueCouponLoadRes = VTSCargoRevenueCouponAdapter.negotiateCargoRevenueCouponLoad(1174L, "COUPON");
        notes = notes + ("/" + negotiateCargoRevenueCouponLoadRes);
        String viewCargoRevenueCouponDispatchRes = VTSCargoRevenueCouponMapper.viewCargoRevenueCouponDispatch((units % 2L) == 0L, units * 1L + 40L);
        notes = notes + ("," + viewCargoRevenueCouponDispatchRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCargoRevenueCouponDispatchRes = VTSCargoRevenueCouponMapper.digestCargoRevenueCouponDispatch(units * 6L + 10L, units * 3L + 12L);
        notes = notes + ("/" + digestCargoRevenueCouponDispatchRes);
        double deiceFluidLitresCargoRevenueCouponMileageRes = VTSCargoRevenueCouponCalc.deiceFluidLitresCargoRevenueCouponMileage((double) units * 1.75 + 17.9, (double) units * 2.62 + 14.2, (double) units * 3.89 + 8.5);
        score += (long) deiceFluidLitresCargoRevenueCouponMileageRes;
        String rateCargoRevenueCouponCabinRes = VTSCargoRevenueCouponPolicy.rateCargoRevenueCouponCabin(units * 9L + 27L, units * 8L + 6L, units * 2L + 20L);
        notes = notes + ("," + rateCargoRevenueCouponCabinRes);
        long respondCargoRevenueCouponCrewWeightRes = VTSCargoRevenueCouponHandler.respondCargoRevenueCouponCrewWeight("unknown", 772L, 1784L);
        score += respondCargoRevenueCouponCrewWeightRes;
        String wrapCargoRevenueCouponTurnRes = VTSCargoRevenueCouponAdapter.wrapCargoRevenueCouponTurn("??", units * 5L + 4L);
        notes = notes + ("," + wrapCargoRevenueCouponTurnRes);
        long accrueLateCargoRevenueCouponRes = VTSCargoRevenueCoupon.accrueLateCargoRevenueCoupon(units * 6L + 1L, units * 9L + 23L);
        score += accrueLateCargoRevenueCouponRes;
        String checkpointCargoRevenueCouponKioskRes = VTSCargoRevenueCouponAuditHook.checkpointCargoRevenueCouponKiosk("agent", 2305L);
        notes = notes + ("/" + checkpointCargoRevenueCouponKioskRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeCargoRevenueCouponManifestLadderRes = VTSCargoRevenueCouponPolicy.judgeCargoRevenueCouponManifestLadder(units * 2L + 2L, units * 7L + 38L);
        notes = notes + ("," + judgeCargoRevenueCouponManifestLadderRes);
        String severityCargoRevenueCouponDispatchRes = VTSCargoRevenueCouponAuditHook.severityCargoRevenueCouponDispatch(caseId + "-a", units * 8L + 4L, units * 4L + 34L);
        notes = notes + ("/" + severityCargoRevenueCouponDispatchRes);
        long envelopeSumCargoRevenueCouponTaxiRes = VTSCargoRevenueCouponAdapter.envelopeSumCargoRevenueCouponTaxi(new ArrayList<>(List.of(units * 4L + 5L, units * 7L + 23L, units * 9L + 24L, units * 7L + 3L)));
        score += envelopeSumCargoRevenueCouponTaxiRes;
        String routeCargoRevenueCouponRerouteScoreRes = VTSCargoRevenueCouponPolicy.routeCargoRevenueCouponRerouteScore(units * 5L + 34L, units * 7L + 20L, units * 8L + 28L);
        notes = notes + ("/" + routeCargoRevenueCouponRerouteScoreRes);
        double ancillaryShareCargoRevenueCouponRampRes = VTSCargoRevenueCouponCalc.ancillaryShareCargoRevenueCouponRamp((double) units * 3.07 + 29.6, (double) units * 2.59 + 4.4);
        score += (long) ancillaryShareCargoRevenueCouponRampRes;
        List<Long> chunkByLoadCargoRevenueCouponHangarRes = VTSCargoRevenueCouponJob.chunkByLoadCargoRevenueCouponHangar(new ArrayList<>(List.of(units * 6L + 10L, units * 8L + 32L, units * 1L + 36L)), units * 8L + 30L);
        score += chunkByLoadCargoRevenueCouponHangarRes.size();
        double loadFactorPctCargoRevenueCouponDeiceRes = VTSCargoRevenueCouponCalc.loadFactorPctCargoRevenueCouponDeice((double) units * 3.88 + 15.6, (double) units * 0.8 + 28.9);
        score += (long) loadFactorPctCargoRevenueCouponDeiceRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCargoRevenueCouponRes = VTSCargoRevenueCoupon.stateOfServiceCargoRevenueCoupon(units * 1L + 22L, units * 5L + 10L);
        notes = notes + (";" + stateOfServiceCargoRevenueCouponRes);
        String encodeCargoRevenueCouponFareRes = VTSCargoRevenueCouponAdapter.encodeCargoRevenueCouponFare(units * 4L + 22L);
        notes = notes + (";" + encodeCargoRevenueCouponFareRes);
        long checkCargoRevenueCouponConnectErrorsRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponConnectErrors(568L, 2630L);
        score += checkCargoRevenueCouponConnectErrorsRes;
        String classifyCargoRevenueCouponBoardingTreeRes = VTSCargoRevenueCouponPolicy.classifyCargoRevenueCouponBoardingTree(583L, 1751L, 1483L);
        notes = notes + ("|" + classifyCargoRevenueCouponBoardingTreeRes);
        long spreadOfCargoRevenueCouponLoadRes = VTSCargoRevenueCouponJob.spreadOfCargoRevenueCouponLoad(new ArrayList<>(List.of(24L, 52L, 9L)));
        score += spreadOfCargoRevenueCouponLoadRes;
        long ladderCargoRevenueCouponChargeRes = VTSCargoRevenueCoupon.ladderCargoRevenueCouponCharge(units * 5L + 4L, units * 1L + 26L);
        score += ladderCargoRevenueCouponChargeRes;
        double takeoffMassKgCargoRevenueCouponSectorGateRes = VTSCargoRevenueCouponCalc.takeoffMassKgCargoRevenueCouponSectorGate((double) units * 0.53 + 25.3, (double) units * 0.9 + 15.3, (double) units * 3.71 + 1.4, (double) units * 4.0 + 19.0);
        score += (long) takeoffMassKgCargoRevenueCouponSectorGateRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCargoRevenueCouponMealRes = VTSCargoRevenueCouponCalc.tripFuelKgCargoRevenueCouponMeal((double) units * 2.92 + 22.5, (double) units * 2.41 + 24.4, (double) units * 3.01 + 6.9, (double) units * 0.83 + 29.4);
        score += (long) tripFuelKgCargoRevenueCouponMealRes;
        long quoteCargoRevenueCouponDeiceFactorRes = VTSCargoRevenueCoupon.quoteCargoRevenueCouponDeiceFactor(units * 6L + 4L);
        score += quoteCargoRevenueCouponDeiceFactorRes;
        boolean isDuplicateCargoRevenueCouponRes = VTSCargoRevenueCoupon.isDuplicateCargoRevenueCoupon(new ArrayList<>(List.of(units * 8L + 6L, units * 5L + 27L, units * 9L + 34L, units * 3L + 27L)), units * 5L + 38L, units * 8L + 18L);
        if (isDuplicateCargoRevenueCouponRes) score += 5L;
        String auditCargoRevenueCouponApronRes = VTSCargoRevenueCouponAuditHook.auditCargoRevenueCouponApron("ops", "batch", 2938L, 444L);
        notes = notes + ("," + auditCargoRevenueCouponApronRes);
        long nextRunCargoRevenueCouponRampRes = VTSCargoRevenueCouponSchedule.nextRunCargoRevenueCouponRamp(2982L);
        score += nextRunCargoRevenueCouponRampRes;
        String negotiateCargoRevenueCouponHangarRes = VTSCargoRevenueCouponAdapter.negotiateCargoRevenueCouponHangar(2984L, "COUPON");
        notes = notes + ("," + negotiateCargoRevenueCouponHangarRes);
        long reactCargoRevenueCouponUpliftAmountRes = VTSCargoRevenueCouponHandler.reactCargoRevenueCouponUpliftAmount("bill", 1289L, 2389L);
        score += reactCargoRevenueCouponUpliftAmountRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long unmatchedCargoRevenueCouponRes = VTSCargoRevenueCoupon.unmatchedCargoRevenueCoupon(new ArrayList<>(List.of(22L, 75L, 57L, 42L)), new ArrayList<>(List.of(56L, 81L, 77L)), 1186L);
        score += unmatchedCargoRevenueCouponRes;
        long delayCargoRevenueCouponRetryRes = VTSCargoRevenueCoupon.delayCargoRevenueCouponRetry(2975L, 1464L, 186L);
        score += delayCargoRevenueCouponRetryRes;
        boolean screenCargoRevenueCouponStandRes = VTSCargoRevenueCouponValidator.screenCargoRevenueCouponStand(73L, 2031L);
        if (screenCargoRevenueCouponStandRes) score += 8L;
        List<Long> chunkByLoadCargoRevenueCouponWeatherRes = VTSCargoRevenueCouponJob.chunkByLoadCargoRevenueCouponWeather(new ArrayList<>(List.of(units * 9L + 16L, units * 8L + 14L, units * 4L + 31L)), units * 3L + 4L);
        score += chunkByLoadCargoRevenueCouponWeatherRes.size();
        long missedRunsCargoRevenueCouponPaxRes = VTSCargoRevenueCouponSchedule.missedRunsCargoRevenueCouponPax(units * 7L + 25L, units * 9L + 27L);
        score += missedRunsCargoRevenueCouponPaxRes;
        boolean isDueCargoRevenueCouponFareRes = VTSCargoRevenueCouponSchedule.isDueCargoRevenueCouponFare(2194L, 2751L, 428L);
        if (isDueCargoRevenueCouponFareRes) score += 5L;
        List<Long> apportionCargoRevenueCouponLinesRes = VTSCargoRevenueCoupon.apportionCargoRevenueCouponLines(718L, new ArrayList<>(List.of(36L, 73L, 67L, 25L)));
        score += apportionCargoRevenueCouponLinesRes.size();
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCargoRevenueCouponManifestRes = VTSCargoRevenueCouponPolicy.decideCargoRevenueCouponManifest(units * 1L + 18L, units * 1L + 20L, units * 8L + 11L);
        notes = notes + (";" + decideCargoRevenueCouponManifestRes);
        String vetCargoRevenueCouponManifestVerdictRes = VTSCargoRevenueCouponValidator.vetCargoRevenueCouponManifestVerdict(units * 2L + 5L, units * 3L + 13L);
        notes = notes + ("|" + vetCargoRevenueCouponManifestVerdictRes);
        double loadFactorPctCargoRevenueCouponRadarRes = VTSCargoRevenueCouponCalc.loadFactorPctCargoRevenueCouponRadar((double) units * 1.73 + 21.3, (double) units * 0.88 + 10.8);
        score += (long) loadFactorPctCargoRevenueCouponRadarRes;
        String classifyCargoRevenueCouponBagLadderRes = VTSCargoRevenueCouponPolicy.classifyCargoRevenueCouponBagLadder(541L, 2798L);
        notes = notes + ("/" + classifyCargoRevenueCouponBagLadderRes);
        long validateCargoRevenueCouponApronMaskRes = VTSCargoRevenueCouponValidator.validateCargoRevenueCouponApronMask(2074L, 2124L);
        score += validateCargoRevenueCouponApronMaskRes;
        long spreadOfCargoRevenueCouponDeiceRes = VTSCargoRevenueCouponJob.spreadOfCargoRevenueCouponDeice(new ArrayList<>(List.of(units * 2L + 7L, units * 3L + 15L, units * 6L + 9L, units * 7L + 35L)));
        score += spreadOfCargoRevenueCouponDeiceRes;
        String windowNowCargoRevenueCouponTowRes = VTSCargoRevenueCouponSchedule.windowNowCargoRevenueCouponTow(units * 6L + 34L, units * 8L + 2L);
        notes = notes + ("|" + windowNowCargoRevenueCouponTowRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long netDifferenceCargoRevenueCouponRes = VTSCargoRevenueCoupon.netDifferenceCargoRevenueCoupon(new ArrayList<>(List.of(units * 1L + 7L, units * 4L + 1L, units * 8L + 16L)), new ArrayList<>(List.of(units * 4L + 12L, units * 4L + 19L, units * 6L + 35L, units * 3L + 28L)), units * 7L + 33L);
        score += netDifferenceCargoRevenueCouponRes;
        boolean respondCargoRevenueCouponRampAcceptsRes = VTSCargoRevenueCouponHandler.respondCargoRevenueCouponRampAccepts("settle", 2724L, 472L);
        if (respondCargoRevenueCouponRampAcceptsRes) score += 4L;
        long sampledSumCargoRevenueCouponManifestRes = VTSCargoRevenueCouponJob.sampledSumCargoRevenueCouponManifest(new ArrayList<>(List.of(units * 8L + 1L, units * 2L + 34L, units * 2L + 23L, units * 3L + 39L)));
        score += sampledSumCargoRevenueCouponManifestRes;
        long longestStreakCargoRevenueCouponTaxiRes = VTSCargoRevenueCouponJob.longestStreakCargoRevenueCouponTaxi(new ArrayList<>(List.of(29L, 49L, 12L)), 608L);
        score += longestStreakCargoRevenueCouponTaxiRes;
        String absorbCargoRevenueCouponPaxRes = VTSCargoRevenueCouponHandler.absorbCargoRevenueCouponPax("value", 303L);
        notes = notes + ("|" + absorbCargoRevenueCouponPaxRes);
        String severityCargoRevenueCouponStandRes = VTSCargoRevenueCouponAuditHook.severityCargoRevenueCouponStand("desk", 2457L, 1224L);
        notes = notes + ("|" + severityCargoRevenueCouponStandRes);
        long excessCargoRevenueCouponCargoRes = VTSCargoRevenueCouponJob.excessCargoRevenueCouponCargo(new ArrayList<>(List.of(units * 1L + 40L, units * 4L + 19L, units * 4L + 2L, units * 5L + 36L)), units * 8L + 7L);
        score += excessCargoRevenueCouponCargoRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCargoRevenueCouponLoungeScoreRes = VTSCargoRevenueCouponPolicy.gradeCargoRevenueCouponLoungeScore(units * 4L + 25L, units * 3L + 1L, units * 1L + 31L);
        notes = notes + ("/" + gradeCargoRevenueCouponLoungeScoreRes);
        double reserveFuelKgCargoRevenueCouponSlotRes = VTSCargoRevenueCouponCalc.reserveFuelKgCargoRevenueCouponSlot((double) units * 2.57 + 13.2, (double) units * 1.51 + 23.0, (double) units * 2.0 + 28.3);
        score += (long) reserveFuelKgCargoRevenueCouponSlotRes;
        long decodeCargoRevenueCouponRadarRes = VTSCargoRevenueCouponAdapter.decodeCargoRevenueCouponRadar("TAXI");
        score += decodeCargoRevenueCouponRadarRes;
        long screenCargoRevenueCouponRerouteMaskRes = VTSCargoRevenueCouponValidator.screenCargoRevenueCouponRerouteMask(176L, 1873L);
        score += screenCargoRevenueCouponRerouteMaskRes;
        long fairShareCargoRevenueCouponRes = VTSCargoRevenueCoupon.fairShareCargoRevenueCoupon(units * 7L + 14L, units * 5L + 39L);
        score += fairShareCargoRevenueCouponRes;
        long locateCargoRevenueCouponTwinRes = VTSCargoRevenueCoupon.locateCargoRevenueCouponTwin(new ArrayList<>(List.of(units * 9L + 4L, units * 2L + 4L, units * 7L + 40L, units * 2L + 11L, units * 3L + 37L)), units * 5L + 22L, units * 2L + 5L);
        score += locateCargoRevenueCouponTwinRes;
        long longestStreakCargoRevenueCouponHoldRes = VTSCargoRevenueCouponJob.longestStreakCargoRevenueCouponHold(new ArrayList<>(List.of(62L, 82L, 5L)), 2974L);
        score += longestStreakCargoRevenueCouponHoldRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCargoRevenueCouponFuelLadderRes = VTSCargoRevenueCouponPolicy.routeCargoRevenueCouponFuelLadder(units * 5L + 30L, units * 7L + 3L);
        notes = notes + ("|" + routeCargoRevenueCouponFuelLadderRes);
        long receiveCargoRevenueCouponLoungeAmountRes = VTSCargoRevenueCouponHandler.receiveCargoRevenueCouponLoungeAmount("boarding", units * 3L + 14L, units * 3L + 39L);
        score += receiveCargoRevenueCouponLoungeAmountRes;
        String gradeCargoRevenueCouponDispatchRes = VTSCargoRevenueCouponPolicy.gradeCargoRevenueCouponDispatch(1929L, 1827L, 1959L);
        notes = notes + ("/" + gradeCargoRevenueCouponDispatchRes);
        String severityCargoRevenueCouponApronRes = VTSCargoRevenueCouponAuditHook.severityCargoRevenueCouponApron("desk", 1788L, 745L);
        notes = notes + ("," + severityCargoRevenueCouponApronRes);
        String gaugeCargoRevenueCouponFillRes = VTSCargoRevenueCoupon.gaugeCargoRevenueCouponFill(units * 2L + 27L, units * 2L + 5L);
        notes = notes + (";" + gaugeCargoRevenueCouponFillRes);
        long carryOverCargoRevenueCouponRes = VTSCargoRevenueCoupon.carryOverCargoRevenueCoupon(595L, 2864L, 1650L);
        score += carryOverCargoRevenueCouponRes;
        String gradeCargoRevenueCouponHangarRes = VTSCargoRevenueCouponPolicy.gradeCargoRevenueCouponHangar(units * 7L + 12L, units * 1L + 15L, units * 9L + 33L);
        notes = notes + ("|" + gradeCargoRevenueCouponHangarRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCargoRevenueCouponCabinOkRes = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponCabinOk(1518L, 2767L);
        if (checkCargoRevenueCouponCabinOkRes) score += 1L;
        String respondCargoRevenueCouponApronRes = VTSCargoRevenueCouponHandler.respondCargoRevenueCouponApron("unknown", 483L);
        notes = notes + ("|" + respondCargoRevenueCouponApronRes);
        String judgeCargoRevenueCouponFareLadderRes = VTSCargoRevenueCouponPolicy.judgeCargoRevenueCouponFareLadder(2729L, 14L);
        notes = notes + ("/" + judgeCargoRevenueCouponFareLadderRes);
        long prorateCargoRevenueCouponDaysRes = VTSCargoRevenueCoupon.prorateCargoRevenueCouponDays(units * 7L + 19L, units * 1L + 13L, units * 5L + 2L);
        score += prorateCargoRevenueCouponDaysRes;
        String labelCargoRevenueCouponManifestRes = VTSCargoRevenueCouponMapper.labelCargoRevenueCouponManifest(units * 9L + 10L, units * 7L + 1L, (units % 2L) == 1L);
        notes = notes + ("|" + labelCargoRevenueCouponManifestRes);
        boolean checkWindowCargoRevenueCouponRes = VTSCargoRevenueCoupon.checkWindowCargoRevenueCoupon(1691L, 822L, 934L);
        if (checkWindowCargoRevenueCouponRes) score += 8L;
        long collapseRepeatsCargoRevenueCouponPaxRes = VTSCargoRevenueCouponJob.collapseRepeatsCargoRevenueCouponPax(new ArrayList<>(List.of(units * 3L + 4L, units * 6L + 13L, units * 2L + 39L, units * 3L + 21L, units * 2L + 13L)));
        score += collapseRepeatsCargoRevenueCouponPaxRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCargoRevenueCouponHangarErrorsRes = VTSCargoRevenueCouponValidator.inspectCargoRevenueCouponHangarErrors(units * 9L + 36L, units * 9L + 27L);
        score += inspectCargoRevenueCouponHangarErrorsRes;
        long priceCargoRevenueCouponUpliftRateRes = VTSCargoRevenueCoupon.priceCargoRevenueCouponUpliftRate(2921L);
        score += priceCargoRevenueCouponUpliftRateRes;
        long batchCountCargoRevenueCouponApronRes = VTSCargoRevenueCouponJob.batchCountCargoRevenueCouponApron(new ArrayList<>(List.of(64L, 17L, 42L, 82L, 24L)), 2237L);
        score += batchCountCargoRevenueCouponApronRes;
        double crewDutyHoursCargoRevenueCouponGateRes = VTSCargoRevenueCouponCalc.crewDutyHoursCargoRevenueCouponGate((double) units * 3.62 + 29.6, (double) units * 2.04 + 23.1, (double) units * 3.92 + 15.8);
        score += (long) crewDutyHoursCargoRevenueCouponGateRes;
        long bucketCargoRevenueCouponRes = VTSCargoRevenueCoupon.bucketCargoRevenueCoupon(units * 8L + 22L, units * 2L + 33L);
        score += bucketCargoRevenueCouponRes;
        String summaryCargoRevenueCouponTaxiRes = VTSCargoRevenueCouponMapper.summaryCargoRevenueCouponTaxi(units * 6L + 14L, units * 1L + 22L);
        notes = notes + ("|" + summaryCargoRevenueCouponTaxiRes);
        String labelCargoRevenueCouponSlottingRes = VTSCargoRevenueCouponMapper.labelCargoRevenueCouponSlotting(units * 3L + 10L, (units % 2L) == 1L);
        notes = notes + ("," + labelCargoRevenueCouponSlottingRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCargoRevenueCouponTailRes = VTSCargoRevenueCouponSchedule.windowNowCargoRevenueCouponTail(units * 4L + 24L, units * 6L + 34L);
        notes = notes + ("," + windowNowCargoRevenueCouponTailRes);
        String exportCargoRevenueCouponBagRes = VTSCargoRevenueCouponMapper.exportCargoRevenueCouponBag((units % 2L) == 0L, units * 9L + 9L);
        notes = notes + (";" + exportCargoRevenueCouponBagRes);
        String negotiateCargoRevenueCouponFuelRes = VTSCargoRevenueCouponAdapter.negotiateCargoRevenueCouponFuel(1824L, "TAIL");
        notes = notes + ("/" + negotiateCargoRevenueCouponFuelRes);
        long nextOpenDayCargoRevenueCouponManifestRes = VTSCargoRevenueCouponSchedule.nextOpenDayCargoRevenueCouponManifest(units * 9L + 2L, new ArrayList<>(List.of(units * 8L + 12L, units * 6L + 5L, units * 8L + 36L, units * 2L + 35L, units * 6L + 22L)));
        score += nextOpenDayCargoRevenueCouponManifestRes;
        double turnBufferMinCargoRevenueCouponSlotRes = VTSCargoRevenueCouponCalc.turnBufferMinCargoRevenueCouponSlot((double) units * 0.88 + 26.5, (double) units * 2.89 + 12.7, (double) units * 3.09 + 19.2, (double) units * 2.65 + 15.7);
        score += (long) turnBufferMinCargoRevenueCouponSlotRes;
        long envelopeSumCargoRevenueCouponPushbackRes = VTSCargoRevenueCouponAdapter.envelopeSumCargoRevenueCouponPushback(new ArrayList<>(List.of(units * 2L + 36L, units * 7L + 13L, units * 4L + 29L, units * 5L + 7L, units * 9L + 19L)));
        score += envelopeSumCargoRevenueCouponPushbackRes;
        String rateCargoRevenueCouponStandScoreRes = VTSCargoRevenueCouponPolicy.rateCargoRevenueCouponStandScore(225L, 2495L, 2666L);
        notes = notes + ("/" + rateCargoRevenueCouponStandScoreRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCargoRevenueCouponBoardingRes = VTSCargoRevenueCouponMapper.labelCargoRevenueCouponBoarding((units % 2L) == 0L, units * 8L + 39L);
        notes = notes + ("," + labelCargoRevenueCouponBoardingRes);
        long sampledSumCargoRevenueCouponFareRes = VTSCargoRevenueCouponJob.sampledSumCargoRevenueCouponFare(new ArrayList<>(List.of(units * 8L + 14L, units * 7L + 32L, units * 2L + 9L)));
        score += sampledSumCargoRevenueCouponFareRes;
        String wrapCargoRevenueCouponCrewRes = VTSCargoRevenueCouponAdapter.wrapCargoRevenueCouponCrew("GALLEY", 2454L);
        notes = notes + ("|" + wrapCargoRevenueCouponCrewRes);
        boolean screenCargoRevenueCouponCargoOkRes = VTSCargoRevenueCouponValidator.screenCargoRevenueCouponCargoOk(2674L, 2909L);
        if (screenCargoRevenueCouponCargoOkRes) score += 4L;
        long rankCargoRevenueCouponRes = VTSCargoRevenueCoupon.rankCargoRevenueCoupon(units * 3L + 25L, units * 6L + 31L, units * 6L + 11L, (units % 2L) == 0L);
        score += rankCargoRevenueCouponRes;
        long pointsLoadingCargoRevenueCouponRes = VTSCargoRevenueCoupon.pointsLoadingCargoRevenueCoupon(units * 2L + 15L, units * 5L + 32L);
        score += pointsLoadingCargoRevenueCouponRes;
        long grantCargoRevenueCouponWithinRes = VTSCargoRevenueCoupon.grantCargoRevenueCouponWithin(1926L, 1452L, 1158L);
        score += grantCargoRevenueCouponWithinRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CargoRevenueCoupon review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCargoRevenueCouponSlotRes = VTSCargoRevenueCouponJob.sampledSumCargoRevenueCouponSlot(new ArrayList<>(List.of(units * 2L + 3L, units * 7L + 3L, units * 3L + 22L, units * 4L + 23L, units * 9L + 10L)));
        score += sampledSumCargoRevenueCouponSlotRes;
        boolean isDueCargoRevenueCouponTailRes = VTSCargoRevenueCouponSchedule.isDueCargoRevenueCouponTail(821L, 1637L, 595L);
        if (isDueCargoRevenueCouponTailRes) score += 3L;
        long averageCargoRevenueCouponWeightedRes = VTSCargoRevenueCoupon.averageCargoRevenueCouponWeighted(new ArrayList<>(List.of(53L, 73L, 28L, 2L)), new ArrayList<>(List.of(48L, 77L, 69L)));
        score += averageCargoRevenueCouponWeightedRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCargoRevenueCoupon(String caseId, long units) {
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
