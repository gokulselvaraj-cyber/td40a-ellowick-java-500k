package com.vantersea.flightops;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one Aircraft: runs every rule and layer of the entity in steps. */
public final class VTSAircraftReview {
    private VTSAircraftReview() {}

    // Aircraft review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbAircraftApronWeightRes = VTSAircraftHandler.absorbAircraftApronWeight("apron", units * 8L + 27L, units * 5L + 31L);
        score += absorbAircraftApronWeightRes;
        double turnBufferMinAircraftGateRes = VTSAircraftCalc.turnBufferMinAircraftGate((double) units * 0.57 + 16.1, (double) units * 1.16 + 23.4, (double) units * 1.24 + 6.0, (double) units * 0.51 + 12.1);
        score += (long) turnBufferMinAircraftGateRes;
        String wrapAircraftHoldRes = VTSAircraftAdapter.wrapAircraftHold("WEATHER", 2890L);
        notes = notes + (";" + wrapAircraftHoldRes);
        String digestAircraftDeiceRes = VTSAircraftMapper.digestAircraftDeice(units * 2L + 34L, units * 9L + 21L, "A1");
        notes = notes + (";" + digestAircraftDeiceRes);
        String absorbAircraftConnectRes = VTSAircraftHandler.absorbAircraftConnect("unknown", units * 2L + 26L);
        notes = notes + ("," + absorbAircraftConnectRes);
        long stepsPassedAircraftRes = VTSAircraft.stepsPassedAircraft(1491L, new ArrayList<>(List.of(89L, 32L, 27L, 23L, 90L)));
        score += stepsPassedAircraftRes;
        String screenAircraftCrewVerdictRes = VTSAircraftValidator.screenAircraftCrewVerdict(units * 7L + 17L, units * 8L + 24L);
        notes = notes + ("," + screenAircraftCrewVerdictRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgAircraftStandRes = VTSAircraftCalc.tripFuelKgAircraftStand((double) units * 1.26 + 3.7, (double) units * 1.97 + 15.1, (double) units * 2.9 + 7.9, (double) units * 2.94 + 13.8);
        score += (long) tripFuelKgAircraftStandRes;
        long tallyAircraftFareRatioRes = VTSAircraft.tallyAircraftFareRatio(1332L);
        score += tallyAircraftFareRatioRes;
        long dominantAircraftLineRes = VTSAircraft.dominantAircraftLine(new ArrayList<>(List.of(units * 5L + 19L, units * 7L + 1L, units * 7L + 26L, units * 5L + 7L, units * 6L + 4L)), new ArrayList<>(List.of(units * 7L + 1L, units * 6L + 14L, units * 4L + 2L)));
        score += dominantAircraftLineRes;
        String hysteresisAircraftRes = VTSAircraft.hysteresisAircraft(1406L, "batch");
        notes = notes + (";" + hysteresisAircraftRes);
        boolean screenAircraftHangarOkRes = VTSAircraftValidator.screenAircraftHangarOk(2161L, 680L);
        if (screenAircraftHangarOkRes) score += 5L;
        boolean checkWindowAircraftRes = VTSAircraft.checkWindowAircraft(1237L, 2540L, 2971L);
        if (checkWindowAircraftRes) score += 7L;
        String wrapAircraftUpliftRes = VTSAircraftAdapter.wrapAircraftUplift("SECTOR", units * 2L + 7L);
        notes = notes + (";" + wrapAircraftUpliftRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextRunAircraftCabinRes = VTSAircraftSchedule.nextRunAircraftCabin(units * 9L + 20L);
        score += nextRunAircraftCabinRes;
        String stampAircraftBlockRes = VTSAircraftAuditHook.stampAircraftBlock("desk", "ops", 2457L, 602L);
        notes = notes + ("," + stampAircraftBlockRes);
        String rateAircraftGateTreeRes = VTSAircraftPolicy.rateAircraftGateTree(units * 8L + 6L, units * 4L + 28L, units * 2L + 14L);
        notes = notes + ("/" + rateAircraftGateTreeRes);
        long nextOpenDayAircraftHangarRes = VTSAircraftSchedule.nextOpenDayAircraftHangar(1383L, new ArrayList<>(List.of(34L, 37L, 6L)));
        score += nextOpenDayAircraftHangarRes;
        long missedRunsAircraftBagRes = VTSAircraftSchedule.missedRunsAircraftBag(1024L, 102L);
        score += missedRunsAircraftBagRes;
        long escalateAircraftRes = VTSAircraft.escalateAircraft(367L, 2793L);
        score += escalateAircraftRes;
        String exportAircraftTaxiRes = VTSAircraftMapper.exportAircraftTaxi(units * 9L + 4L, "");
        notes = notes + ("/" + exportAircraftTaxiRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfAircraftRampRes = VTSAircraftJob.spreadOfAircraftRamp(new ArrayList<>(List.of(units * 4L + 14L, units * 4L + 38L, units * 2L + 26L)));
        score += spreadOfAircraftRampRes;
        boolean canProcessAircraftRes = VTSAircraft.canProcessAircraft(659L, 1836L, 2006L);
        if (canProcessAircraftRes) score += 9L;
        String encodeAircraftCrewRes = VTSAircraftAdapter.encodeAircraftCrew(2822L);
        notes = notes + ("," + encodeAircraftCrewRes);
        boolean checkAircraftCabinManifestRes = VTSAircraftValidator.checkAircraftCabinManifest(855L, 341L);
        if (checkAircraftCabinManifestRes) score += 6L;
        List<Long> chunkByLoadAircraftTailRes = VTSAircraftJob.chunkByLoadAircraftTail(new ArrayList<>(List.of(30L, 30L, 19L, 46L)), 2423L);
        score += chunkByLoadAircraftTailRes.size();
        String trailAircraftBlockRes = VTSAircraftAuditHook.trailAircraftBlock(caseId + "-a", caseId + "-d", units * 5L + 12L, units * 2L + 30L);
        notes = notes + ("/" + trailAircraftBlockRes);
        String gradeAircraftDeiceMemberRes = VTSAircraftPolicy.gradeAircraftDeiceMember(2578L, 2004L, true);
        notes = notes + ("/" + gradeAircraftDeiceMemberRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinAircraftBoardingRes = VTSAircraftCalc.turnBufferMinAircraftBoarding((double) units * 2.11 + 27.3, (double) units * 3.06 + 6.8, (double) units * 2.52 + 23.4, (double) units * 1.33 + 19.4);
        score += (long) turnBufferMinAircraftBoardingRes;
        String judgeAircraftConnectLadderRes = VTSAircraftPolicy.judgeAircraftConnectLadder(2865L, 197L);
        notes = notes + ("," + judgeAircraftConnectLadderRes);
        double delayCompensationAircraftCouponRes = VTSAircraftCalc.delayCompensationAircraftCoupon((double) units * 0.7 + 13.7, (double) units * 2.02 + 3.7, (double) units * 1.87 + 22.6, (double) units * 2.36 + 28.6, (double) units * 2.95 + 27.7);
        score += (long) delayCompensationAircraftCouponRes;
        String labelAircraftFuelRes = VTSAircraftMapper.labelAircraftFuel(units * 8L + 29L, "A1");
        notes = notes + ("|" + labelAircraftFuelRes);
        double bagExcessFeeAircraftTailRes = VTSAircraftCalc.bagExcessFeeAircraftTail((double) units * 2.42 + 7.4, (double) units * 0.78 + 21.0, (double) units * 3.27 + 21.1, (double) units * 2.31 + 23.1);
        score += (long) bagExcessFeeAircraftTailRes;
        String severityAircraftSlotRes = VTSAircraftAuditHook.severityAircraftSlot(caseId + "-a", units * 6L + 36L, units * 6L + 40L);
        notes = notes + ("," + severityAircraftSlotRes);
        long rankAircraftRes = VTSAircraft.rankAircraft(units * 3L + 33L, units * 2L + 24L, units * 7L + 3L, (units % 2L) == 1L);
        score += rankAircraftRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long overflowCostAircraftRes = VTSAircraft.overflowCostAircraft(units * 4L + 38L, units * 4L + 25L);
        score += overflowCostAircraftRes;
        String decideAircraftTaxiMemberRes = VTSAircraftPolicy.decideAircraftTaxiMember(1673L, 239L, false);
        notes = notes + ("," + decideAircraftTaxiMemberRes);
        long excessAircraftHangarRes = VTSAircraftJob.excessAircraftHangar(new ArrayList<>(List.of(units * 4L + 30L, units * 7L + 40L, units * 5L + 39L, units * 3L + 12L)), units * 9L + 8L);
        score += excessAircraftHangarRes;
        long nextOpenDayAircraftTowRes = VTSAircraftSchedule.nextOpenDayAircraftTow(units * 1L + 26L, new ArrayList<>(List.of(units * 9L + 29L, units * 8L + 15L, units * 6L + 7L, units * 3L + 29L)));
        score += nextOpenDayAircraftTowRes;
        String routeAircraftBlockRes = VTSAircraftPolicy.routeAircraftBlock(221L, 688L, 1561L);
        notes = notes + (";" + routeAircraftBlockRes);
        String routeAircraftCrewTreeRes = VTSAircraftPolicy.routeAircraftCrewTree(1496L, 1483L, 2422L);
        notes = notes + (";" + routeAircraftCrewTreeRes);
        double turnBufferMinAircraftPaxRes = VTSAircraftCalc.turnBufferMinAircraftPax((double) units * 1.37 + 11.2, (double) units * 2.96 + 15.1, (double) units * 2.46 + 8.0, (double) units * 3.35 + 28.2);
        score += (long) turnBufferMinAircraftPaxRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateAircraftLoadNotesRes = VTSAircraftValidator.validateAircraftLoadNotes(1015L, 2317L);
        notes = notes + ("," + validateAircraftLoadNotesRes);
        long envelopeSumAircraftMealRes = VTSAircraftAdapter.envelopeSumAircraftMeal(new ArrayList<>(List.of(units * 5L + 30L, units * 9L + 13L, units * 9L + 21L, units * 2L + 14L, units * 2L + 11L)));
        score += envelopeSumAircraftMealRes;
        long receiveAircraftDeiceAmountRes = VTSAircraftHandler.receiveAircraftDeiceAmount("clear", units * 8L + 32L, units * 2L + 7L);
        score += receiveAircraftDeiceAmountRes;
        String validateAircraftBoardingNotesRes = VTSAircraftValidator.validateAircraftBoardingNotes(2103L, 2413L);
        notes = notes + ("," + validateAircraftBoardingNotesRes);
        double tripFuelKgAircraftCabinRes = VTSAircraftCalc.tripFuelKgAircraftCabin((double) units * 0.97 + 12.5, (double) units * 3.58 + 1.4, (double) units * 2.95 + 26.8, (double) units * 1.27 + 18.6);
        score += (long) tripFuelKgAircraftCabinRes;
        double yieldPerMileAircraftTaxiRes = VTSAircraftCalc.yieldPerMileAircraftTaxi((double) units * 1.04 + 19.8, (double) units * 1.18 + 23.2);
        score += (long) yieldPerMileAircraftTaxiRes;
        double ancillaryShareAircraftBagRes = VTSAircraftCalc.ancillaryShareAircraftBag((double) units * 1.92 + 19.2, (double) units * 1.51 + 15.8);
        score += (long) ancillaryShareAircraftBagRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkDigitAircraftRes = VTSAircraft.checkDigitAircraft(2883L);
        score += checkDigitAircraftRes;
        long excessAircraftDispatchRes = VTSAircraftJob.excessAircraftDispatch(new ArrayList<>(List.of(19L, 19L, 33L)), 2892L);
        score += excessAircraftDispatchRes;
        long runningBalanceAircraftCargoRes = VTSAircraftJob.runningBalanceAircraftCargo(new ArrayList<>(List.of(27L, 51L, 33L, 53L, 11L)), 2410L);
        score += runningBalanceAircraftCargoRes;
        String judgeAircraftApronRes = VTSAircraftPolicy.judgeAircraftApron(units * 3L + 6L, units * 7L + 11L, units * 9L + 13L);
        notes = notes + (";" + judgeAircraftApronRes);
        String decideAircraftBagLadderRes = VTSAircraftPolicy.decideAircraftBagLadder(units * 8L + 29L, units * 9L + 34L);
        notes = notes + ("|" + decideAircraftBagLadderRes);
        String judgeAircraftPalletTreeRes = VTSAircraftPolicy.judgeAircraftPalletTree(1769L, 347L, 2056L);
        notes = notes + (";" + judgeAircraftPalletTreeRes);
        long accrueLateAircraftRes = VTSAircraft.accrueLateAircraft(units * 5L + 33L, units * 8L + 30L);
        score += accrueLateAircraftRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateAircraftTwinRes = VTSAircraft.locateAircraftTwin(new ArrayList<>(List.of(29L, 30L, 28L)), 2513L, 550L);
        score += locateAircraftTwinRes;
        String auditAircraftBagRes = VTSAircraftAuditHook.auditAircraftBag("batch", "agent", 1402L, 767L);
        notes = notes + ("," + auditAircraftBagRes);
        long decodeAircraftDispatchRes = VTSAircraftAdapter.decodeAircraftDispatch("LOAD");
        score += decodeAircraftDispatchRes;
        long headroomAircraftRes = VTSAircraft.headroomAircraft(units * 3L + 23L, units * 5L + 21L);
        score += headroomAircraftRes;
        String slotForAircraftRes = VTSAircraft.slotForAircraft(units * 2L + 34L, units * 8L + 39L);
        notes = notes + (";" + slotForAircraftRes);
        String digestAircraftDispatchRes = VTSAircraftMapper.digestAircraftDispatch(units * 2L + 4L, units * 2L + 40L, "B2");
        notes = notes + ("|" + digestAircraftDispatchRes);
        String stateOfServiceAircraftRes = VTSAircraft.stateOfServiceAircraft(units * 7L + 15L, units * 4L + 10L);
        notes = notes + ("," + stateOfServiceAircraftRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfAircraftLoadRes = VTSAircraftJob.spreadOfAircraftLoad(new ArrayList<>(List.of(units * 9L + 12L, units * 5L + 15L, units * 5L + 22L, units * 6L + 5L, units * 5L + 14L)));
        score += spreadOfAircraftLoadRes;
        String snapshotAircraftMealRes = VTSAircraftMapper.snapshotAircraftMeal(units * 3L + 37L, units * 8L + 31L, "B2");
        notes = notes + ("/" + snapshotAircraftMealRes);
        long delayAircraftRetryRes = VTSAircraft.delayAircraftRetry(2048L, 1805L, 2462L);
        score += delayAircraftRetryRes;
        String digestAircraftTailRes = VTSAircraftMapper.digestAircraftTail(units * 8L + 6L, "A1", units * 7L + 40L);
        notes = notes + ("," + digestAircraftTailRes);
        long sampledSumAircraftCrewRes = VTSAircraftJob.sampledSumAircraftCrew(new ArrayList<>(List.of(units * 3L + 28L, units * 8L + 34L, units * 6L + 38L, units * 4L + 31L)));
        score += sampledSumAircraftCrewRes;
        String decideAircraftFareScoreRes = VTSAircraftPolicy.decideAircraftFareScore(547L, 2267L, 681L);
        notes = notes + ("|" + decideAircraftFareScoreRes);
        long missedRunsAircraftCrewRes = VTSAircraftSchedule.missedRunsAircraftCrew(units * 1L + 3L, units * 3L + 19L);
        score += missedRunsAircraftCrewRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelAircraftGateRes = VTSAircraftMapper.labelAircraftGate("", units * 5L + 11L, units * 6L + 39L);
        notes = notes + ("," + labelAircraftGateRes);
        long screenAircraftPaxErrorsRes = VTSAircraftValidator.screenAircraftPaxErrors(units * 6L + 25L, units * 7L + 35L);
        score += screenAircraftPaxErrorsRes;
        long carryOverAircraftRes = VTSAircraft.carryOverAircraft(445L, 632L, 1691L);
        score += carryOverAircraftRes;
        double takeoffMassKgAircraftSlotRes = VTSAircraftCalc.takeoffMassKgAircraftSlot((double) units * 3.31 + 4.7, (double) units * 3.47 + 16.0, (double) units * 2.23 + 14.9, (double) units * 1.59 + 20.1);
        score += (long) takeoffMassKgAircraftSlotRes;
        boolean handleAircraftRadarAcceptsRes = VTSAircraftHandler.handleAircraftRadarAccepts("unknown", 2747L, 2091L);
        if (handleAircraftRadarAcceptsRes) score += 8L;
        String gradeAircraftCrewRes = VTSAircraftPolicy.gradeAircraftCrew(units * 3L + 19L, units * 4L + 17L, units * 4L + 23L);
        notes = notes + ("|" + gradeAircraftCrewRes);
        String stampAircraftTaxiRes = VTSAircraftAuditHook.stampAircraftTaxi("agent", "batch", 1702L, 798L);
        notes = notes + ("/" + stampAircraftTaxiRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitAircraftRes = VTSAircraft.withinLimitAircraft((double) units * 2.01 + 15.8, (double) units * 2.13 + 8.6, (double) units * 1.53 + 2.2);
        if (withinLimitAircraftRes) score += 6L;
        String negotiateAircraftApronRes = VTSAircraftAdapter.negotiateAircraftApron(1283L, "HANGAR");
        notes = notes + ("|" + negotiateAircraftApronRes);
        long runningBalanceAircraftKioskRes = VTSAircraftJob.runningBalanceAircraftKiosk(new ArrayList<>(List.of(80L, 54L, 83L, 25L, 78L)), 344L);
        score += runningBalanceAircraftKioskRes;
        String auditAircraftSectorRes = VTSAircraftAuditHook.auditAircraftSector("ops", "desk", 1202L, 2460L);
        notes = notes + ("/" + auditAircraftSectorRes);
        String negotiateAircraftCouponRes = VTSAircraftAdapter.negotiateAircraftCoupon(355L, "LOUNGE");
        notes = notes + ("|" + negotiateAircraftCouponRes);
        String snapshotAircraftRadarRes = VTSAircraftMapper.snapshotAircraftRadar(units * 5L + 8L, "");
        notes = notes + ("/" + snapshotAircraftRadarRes);
        String checkAircraftBoardingNotesRes = VTSAircraftValidator.checkAircraftBoardingNotes(987L, 2512L);
        notes = notes + (";" + checkAircraftBoardingNotesRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileAircraftTailRes = VTSAircraftCalc.yieldPerMileAircraftTail((double) units * 2.44 + 10.4, (double) units * 2.33 + 12.0);
        score += (long) yieldPerMileAircraftTailRes;
        double takeoffMassKgAircraftSectorRes = VTSAircraftCalc.takeoffMassKgAircraftSector((double) units * 1.76 + 16.2, (double) units * 3.53 + 8.4, (double) units * 2.32 + 5.1, (double) units * 3.32 + 23.8);
        score += (long) takeoffMassKgAircraftSectorRes;
        long decodeAircraftBagRes = VTSAircraftAdapter.decodeAircraftBag("TAIL");
        score += decodeAircraftBagRes;
        String routeAircraftRampRes = VTSAircraftPolicy.routeAircraftRamp(2484L, 2454L, 2167L);
        notes = notes + ("|" + routeAircraftRampRes);
        long sampledSumAircraftCargoRes = VTSAircraftJob.sampledSumAircraftCargo(new ArrayList<>(List.of(43L, 17L, 30L)));
        score += sampledSumAircraftCargoRes;
        List<Long> tallyBandsAircraftBlockRes = VTSAircraftJob.tallyBandsAircraftBlock(new ArrayList<>(List.of(units * 6L + 5L, units * 6L + 2L, units * 7L + 12L, units * 7L + 14L, units * 8L + 24L)));
        score += tallyBandsAircraftBlockRes.size();
        long excessAircraftTurnRes = VTSAircraftJob.excessAircraftTurn(new ArrayList<>(List.of(44L, 55L, 22L, 7L, 44L)), 2822L);
        score += excessAircraftTurnRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampAircraftRes = VTSAircraft.stampAircraft("agent", "agent", 395L, 1277L);
        notes = notes + (";" + stampAircraftRes);
        long nextOpenDayAircraftBoardingRes = VTSAircraftSchedule.nextOpenDayAircraftBoarding(units * 8L + 21L, new ArrayList<>(List.of(units * 4L + 5L, units * 9L + 11L, units * 9L + 36L, units * 9L + 32L)));
        score += nextOpenDayAircraftBoardingRes;
        String encodeAircraftKioskRes = VTSAircraftAdapter.encodeAircraftKiosk(1903L);
        notes = notes + ("|" + encodeAircraftKioskRes);
        String reactAircraftRerouteRes = VTSAircraftHandler.reactAircraftReroute("kiosk", 1481L);
        notes = notes + ("|" + reactAircraftRerouteRes);
        long receiveAircraftLoungeWeightRes = VTSAircraftHandler.receiveAircraftLoungeWeight("pax", units * 6L + 11L, units * 4L + 18L);
        score += receiveAircraftLoungeWeightRes;
        long sampledSumAircraftPaxRes = VTSAircraftJob.sampledSumAircraftPax(new ArrayList<>(List.of(units * 6L + 4L, units * 6L + 1L, units * 3L + 22L, units * 2L + 25L, units * 1L + 21L)));
        score += sampledSumAircraftPaxRes;
        List<Long> chunkByLoadAircraftKioskRes = VTSAircraftJob.chunkByLoadAircraftKiosk(new ArrayList<>(List.of(units * 6L + 36L, units * 7L + 36L, units * 1L + 4L, units * 5L + 18L, units * 3L + 27L)), units * 2L + 28L);
        score += chunkByLoadAircraftKioskRes.size();
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgAircraftBoardingRes = VTSAircraftCalc.reserveFuelKgAircraftBoarding((double) units * 2.2 + 6.3, (double) units * 2.99 + 8.4, (double) units * 3.3 + 22.3);
        score += (long) reserveFuelKgAircraftBoardingRes;
        String encodeAircraftSlotRes = VTSAircraftAdapter.encodeAircraftSlot(1439L);
        notes = notes + ("/" + encodeAircraftSlotRes);
        long netDifferenceAircraftRes = VTSAircraft.netDifferenceAircraft(new ArrayList<>(List.of(15L, 60L, 2L)), new ArrayList<>(List.of(84L, 20L, 52L, 81L)), 638L);
        score += netDifferenceAircraftRes;
        long absorbAircraftDispatchWeightRes = VTSAircraftHandler.absorbAircraftDispatchWeight("retire", 1888L, 189L);
        score += absorbAircraftDispatchWeightRes;
        long vetAircraftKioskErrorsRes = VTSAircraftValidator.vetAircraftKioskErrors(688L, 875L);
        score += vetAircraftKioskErrorsRes;
        String absorbAircraftHoldRes = VTSAircraftHandler.absorbAircraftHold("clear", units * 4L + 13L);
        notes = notes + (";" + absorbAircraftHoldRes);
        String labelAircraftLoadRes = VTSAircraftMapper.labelAircraftLoad(units * 9L + 22L, units * 6L + 19L, "A1");
        notes = notes + (";" + labelAircraftLoadRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgAircraftCargoRes = VTSAircraftCalc.reserveFuelKgAircraftCargo((double) units * 0.55 + 13.9, (double) units * 2.82 + 2.6, (double) units * 3.08 + 1.8);
        score += (long) reserveFuelKgAircraftCargoRes;
        String digestAircraftCargoRes = VTSAircraftMapper.digestAircraftCargo(units * 6L + 28L, units * 3L + 38L);
        notes = notes + ("|" + digestAircraftCargoRes);
        String checkpointAircraftApronRes = VTSAircraftAuditHook.checkpointAircraftApron("ops", 1946L);
        notes = notes + ("|" + checkpointAircraftApronRes);
        long missedRunsAircraftLoungeRes = VTSAircraftSchedule.missedRunsAircraftLounge(1005L, 279L);
        score += missedRunsAircraftLoungeRes;
        long vetAircraftHoldMaskRes = VTSAircraftValidator.vetAircraftHoldMask(1182L, 2658L);
        score += vetAircraftHoldMaskRes;
        String judgeAircraftDispatchLadderRes = VTSAircraftPolicy.judgeAircraftDispatchLadder(units * 4L + 9L, units * 2L + 24L);
        notes = notes + ("," + judgeAircraftDispatchLadderRes);
        long scoreAircraftRes = VTSAircraft.scoreAircraft(342L, 1024L, 2424L, false);
        score += scoreAircraftRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailAircraftRes = VTSAircraft.trailAircraft(caseId + "-b", caseId + "-b", units * 1L + 22L, units * 7L + 21L);
        notes = notes + (";" + trailAircraftRes);
        long collapseRepeatsAircraftTaxiRes = VTSAircraftJob.collapseRepeatsAircraftTaxi(new ArrayList<>(List.of(units * 8L + 38L, units * 8L + 39L, units * 9L + 38L, units * 6L + 4L)));
        score += collapseRepeatsAircraftTaxiRes;
        String wrapAircraftBagRes = VTSAircraftAdapter.wrapAircraftBag("GALLEY", 1139L);
        notes = notes + ("|" + wrapAircraftBagRes);
        long nextOpenDayAircraftBeltRes = VTSAircraftSchedule.nextOpenDayAircraftBelt(2636L, new ArrayList<>(List.of(15L, 63L, 58L, 70L, 20L)));
        score += nextOpenDayAircraftBeltRes;
        long trendAircraftOutlookRes = VTSAircraft.trendAircraftOutlook(new ArrayList<>(List.of(36L, 58L, 42L, 15L)), 249L);
        score += trendAircraftOutlookRes;
        boolean validateAircraftDeiceRes = VTSAircraftValidator.validateAircraftDeice(395L, 1279L);
        if (validateAircraftDeiceRes) score += 1L;
        long longestStreakAircraftBeltRes = VTSAircraftJob.longestStreakAircraftBelt(new ArrayList<>(List.of(units * 9L + 33L, units * 8L + 21L, units * 1L + 37L, units * 2L + 21L, units * 9L + 38L)), units * 9L + 17L);
        score += longestStreakAircraftBeltRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileAircraftMileageRes = VTSAircraftCalc.yieldPerMileAircraftMileage((double) units * 0.84 + 11.4, (double) units * 2.94 + 9.5);
        score += (long) yieldPerMileAircraftMileageRes;
        long fairShareAircraftRes = VTSAircraft.fairShareAircraft(units * 8L + 26L, units * 1L + 37L);
        score += fairShareAircraftRes;
        boolean checkAircraftCabinRes = VTSAircraftValidator.checkAircraftCabin(510L, 2191L);
        if (checkAircraftCabinRes) score += 6L;
        List<Long> apportionAircraftLinesRes = VTSAircraft.apportionAircraftLines(1284L, new ArrayList<>(List.of(56L, 56L, 60L, 46L, 16L)));
        score += apportionAircraftLinesRes.size();
        String windowNowAircraftSlottingRes = VTSAircraftSchedule.windowNowAircraftSlotting(units * 8L + 6L, units * 4L + 14L);
        notes = notes + ("|" + windowNowAircraftSlottingRes);
        List<Long> allocateAircraftRes = VTSAircraft.allocateAircraft(2235L, new ArrayList<>(List.of(29L, 1L, 15L, 63L)));
        score += allocateAircraftRes.size();
        long ageAircraftRes = VTSAircraft.ageAircraft(2580L, 1432L);
        score += ageAircraftRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadAircraftApronRes = VTSAircraftJob.chunkByLoadAircraftApron(new ArrayList<>(List.of(63L, 36L, 50L, 56L)), 2073L);
        score += chunkByLoadAircraftApronRes.size();
        long smoothAircraftDemandRes = VTSAircraft.smoothAircraftDemand(new ArrayList<>(List.of(8L, 52L, 68L)));
        score += smoothAircraftDemandRes;
        long prorateAircraftDaysRes = VTSAircraft.prorateAircraftDays(units * 1L + 1L, units * 8L + 19L, units * 6L + 10L);
        score += prorateAircraftDaysRes;
        long nextRunAircraftConnectRes = VTSAircraftSchedule.nextRunAircraftConnect(2997L);
        score += nextRunAircraftConnectRes;
        String absorbAircraftBeltRes = VTSAircraftHandler.absorbAircraftBelt("slot", 2874L);
        notes = notes + ("," + absorbAircraftBeltRes);
        String negotiateAircraftTaxiRes = VTSAircraftAdapter.negotiateAircraftTaxi(408L, "BELT");
        notes = notes + ("," + negotiateAircraftTaxiRes);
        long grantAircraftWithinRes = VTSAircraft.grantAircraftWithin(units * 8L + 13L, units * 1L + 18L, units * 7L + 37L);
        score += grantAircraftWithinRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeAircraftRadarRes = VTSAircraftPolicy.routeAircraftRadar(296L, 2437L, 1978L);
        notes = notes + ("|" + routeAircraftRadarRes);
        String routeAircraftCabinRes = VTSAircraftPolicy.routeAircraftCabin(537L, 678L, 931L);
        notes = notes + ("|" + routeAircraftCabinRes);
        long excessAircraftTailRes = VTSAircraftJob.excessAircraftTail(new ArrayList<>(List.of(units * 2L + 36L, units * 5L + 27L, units * 6L + 18L, units * 3L + 38L)), units * 4L + 31L);
        score += excessAircraftTailRes;
        boolean absorbAircraftCabinAcceptsRes = VTSAircraftHandler.absorbAircraftCabinAccepts("retire", units * 4L + 26L, units * 5L + 21L);
        if (absorbAircraftCabinAcceptsRes) score += 3L;
        boolean vetAircraftPalletRes = VTSAircraftValidator.vetAircraftPallet(67L, 1301L);
        if (vetAircraftPalletRes) score += 5L;
        List<Long> spreadAircraftRes = VTSAircraft.spreadAircraft(1980L, new ArrayList<>(List.of(35L, 51L, 23L, 16L, 80L)));
        score += spreadAircraftRes.size();
        long sampledSumAircraftStandRes = VTSAircraftJob.sampledSumAircraftStand(new ArrayList<>(List.of(85L, 61L, 11L, 17L, 38L)));
        score += sampledSumAircraftStandRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long compoundAircraftPenaltyRes = VTSAircraft.compoundAircraftPenalty(2219L, 787L);
        score += compoundAircraftPenaltyRes;
        long nextOpenDayAircraftSlottingRes = VTSAircraftSchedule.nextOpenDayAircraftSlotting(units * 1L + 10L, new ArrayList<>(List.of(units * 6L + 1L, units * 1L + 10L, units * 1L + 2L, units * 5L + 33L)));
        score += nextOpenDayAircraftSlottingRes;
        long missedRunsAircraftUpliftRes = VTSAircraftSchedule.missedRunsAircraftUplift(units * 4L + 2L, units * 8L + 1L);
        score += missedRunsAircraftUpliftRes;
        double delayCompensationAircraftDispatchRes = VTSAircraftCalc.delayCompensationAircraftDispatch((double) units * 3.61 + 3.7, (double) units * 0.69 + 4.2, (double) units * 0.77 + 1.5, (double) units * 2.49 + 11.8, (double) units * 2.79 + 7.4);
        score += (long) delayCompensationAircraftDispatchRes;
        long vetAircraftCabinErrorsRes = VTSAircraftValidator.vetAircraftCabinErrors(units * 2L + 14L, units * 6L + 2L);
        score += vetAircraftCabinErrorsRes;
        String validateAircraftDeiceVerdictRes = VTSAircraftValidator.validateAircraftDeiceVerdict(1666L, 730L);
        notes = notes + ("|" + validateAircraftDeiceVerdictRes);
        String auditAircraftRerouteRes = VTSAircraftAuditHook.auditAircraftReroute(caseId + "-c", caseId + "-a", units * 6L + 29L, units * 1L + 35L);
        notes = notes + ("|" + auditAircraftRerouteRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumAircraftDeiceRes = VTSAircraftJob.sampledSumAircraftDeice(new ArrayList<>(List.of(units * 8L + 13L, units * 6L + 17L, units * 4L + 1L, units * 9L + 38L)));
        score += sampledSumAircraftDeiceRes;
        long absorbAircraftMileageAmountRes = VTSAircraftHandler.absorbAircraftMileageAmount("ground", 1784L, 977L);
        score += absorbAircraftMileageAmountRes;
        long bandIndexAircraftRes = VTSAircraft.bandIndexAircraft(694L, new ArrayList<>(List.of(49L, 30L, 9L)));
        score += bandIndexAircraftRes;
        boolean handleAircraftBlockAcceptsRes = VTSAircraftHandler.handleAircraftBlockAccepts("retire", units * 9L + 24L, units * 7L + 37L);
        if (handleAircraftBlockAcceptsRes) score += 9L;
        long vetAircraftLoadErrorsRes = VTSAircraftValidator.vetAircraftLoadErrors(961L, 2496L);
        score += vetAircraftLoadErrorsRes;
        boolean screenAircraftMileageOkRes = VTSAircraftValidator.screenAircraftMileageOk(1316L, 2520L);
        if (screenAircraftMileageOkRes) score += 5L;
        boolean enforceAircraftLimitRes = VTSAircraft.enforceAircraftLimit(16.5, 106.1, 83.9);
        if (enforceAircraftLimitRes) score += 1L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighAircraftPriorityRes = VTSAircraft.weighAircraftPriority(units * 4L + 5L, units * 7L + 21L, units * 6L + 8L, (units % 2L) == 0L);
        score += weighAircraftPriorityRes;
        long sampledSumAircraftMealRes = VTSAircraftJob.sampledSumAircraftMeal(new ArrayList<>(List.of(units * 9L + 17L, units * 1L + 30L, units * 4L + 36L)));
        score += sampledSumAircraftMealRes;
        String negotiateAircraftSectorRes = VTSAircraftAdapter.negotiateAircraftSector(1772L, "CABIN");
        notes = notes + ("|" + negotiateAircraftSectorRes);
        long weighAircraftAgingRes = VTSAircraft.weighAircraftAging(units * 9L + 32L, units * 9L + 10L);
        score += weighAircraftAgingRes;
        long parityAircraftRes = VTSAircraft.parityAircraft(units * 9L + 20L);
        score += parityAircraftRes;
        String rateAircraftMealRes = VTSAircraftPolicy.rateAircraftMeal(units * 3L + 24L, units * 8L + 16L, units * 8L + 31L);
        notes = notes + ("/" + rateAircraftMealRes);
        double tripFuelKgAircraftApronRes = VTSAircraftCalc.tripFuelKgAircraftApron((double) units * 0.53 + 4.6, (double) units * 2.86 + 4.0, (double) units * 2.51 + 12.2, (double) units * 1.84 + 14.4);
        score += (long) tripFuelKgAircraftApronRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeAircraftKioskGateRes = VTSAircraftAdapter.encodeAircraftKioskGate(units * 5L + 9L);
        notes = notes + ("|" + encodeAircraftKioskGateRes);
        long staggerAircraftRes = VTSAircraft.staggerAircraft(1460L, 2376L, 2560L);
        score += staggerAircraftRes;
        long averageAircraftWeightedRes = VTSAircraft.averageAircraftWeighted(new ArrayList<>(List.of(63L, 59L, 53L, 9L, 27L)), new ArrayList<>(List.of(49L, 27L, 46L, 3L, 61L)));
        score += averageAircraftWeightedRes;
        long handleAircraftManifestWeightRes = VTSAircraftHandler.handleAircraftManifestWeight("retire", 2162L, 1515L);
        score += handleAircraftManifestWeightRes;
        String rateAircraftApronTreeRes = VTSAircraftPolicy.rateAircraftApronTree(2249L, 1647L, 225L);
        notes = notes + (";" + rateAircraftApronTreeRes);
        String snapshotAircraftConnectRes = VTSAircraftMapper.snapshotAircraftConnect("B2", units * 4L + 32L, units * 6L + 5L);
        notes = notes + ("," + snapshotAircraftConnectRes);
        List<Long> tallyBandsAircraftSlottingRes = VTSAircraftJob.tallyBandsAircraftSlotting(new ArrayList<>(List.of(units * 2L + 29L, units * 1L + 7L, units * 2L + 30L, units * 5L + 1L)));
        score += tallyBandsAircraftSlottingRes.size();
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // Aircraft review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveAircraftCrewWeightRes = VTSAircraftHandler.receiveAircraftCrewWeight("fare", 723L, 288L);
        score += receiveAircraftCrewWeightRes;
        String viewAircraftLoadRes = VTSAircraftMapper.viewAircraftLoad(units * 4L + 16L, "B2", units * 2L + 5L);
        notes = notes + ("|" + viewAircraftLoadRes);
        long excessAircraftCrewRes = VTSAircraftJob.excessAircraftCrew(new ArrayList<>(List.of(units * 3L + 14L, units * 5L + 26L, units * 4L + 6L, units * 7L + 5L, units * 7L + 34L)), units * 2L + 37L);
        score += excessAircraftCrewRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewAircraft(String caseId, long units) {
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
