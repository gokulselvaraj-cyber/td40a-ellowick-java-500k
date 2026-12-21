package com.vantersea.control;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one FlightPlan: runs every rule and layer of the entity in steps. */
public final class VTSFlightPlanReview {
    private VTSFlightPlanReview() {}

    // FlightPlan review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportFlightPlanSectorRes = VTSFlightPlanMapper.exportFlightPlanSector(units * 7L + 34L, units * 8L + 11L, "");
        notes = notes + ("/" + exportFlightPlanSectorRes);
        double takeoffMassKgFlightPlanDeiceRes = VTSFlightPlanCalc.takeoffMassKgFlightPlanDeice((double) units * 3.06 + 27.8, (double) units * 0.63 + 15.5, (double) units * 1.35 + 1.5, (double) units * 3.45 + 4.7);
        score += (long) takeoffMassKgFlightPlanDeiceRes;
        long sampledSumFlightPlanDispatchRes = VTSFlightPlanJob.sampledSumFlightPlanDispatch(new ArrayList<>(List.of(units * 6L + 21L, units * 3L + 35L, units * 4L + 17L, units * 2L + 23L)));
        score += sampledSumFlightPlanDispatchRes;
        String judgeFlightPlanBeltScoreRes = VTSFlightPlanPolicy.judgeFlightPlanBeltScore(units * 7L + 11L, units * 3L + 28L, units * 2L + 17L);
        notes = notes + ("," + judgeFlightPlanBeltScoreRes);
        long runningBalanceFlightPlanDispatchRes = VTSFlightPlanJob.runningBalanceFlightPlanDispatch(new ArrayList<>(List.of(units * 5L + 23L, units * 7L + 14L, units * 5L + 11L, units * 6L + 2L)), units * 8L + 21L);
        score += runningBalanceFlightPlanDispatchRes;
        double delayCompensationFlightPlanGateRes = VTSFlightPlanCalc.delayCompensationFlightPlanGate((double) units * 0.84 + 18.8, (double) units * 1.15 + 9.2, (double) units * 2.71 + 11.3, (double) units * 1.83 + 29.9, (double) units * 3.57 + 9.0);
        score += (long) delayCompensationFlightPlanGateRes;
        String routeFlightPlanUpgradeRes = VTSFlightPlanPolicy.routeFlightPlanUpgrade(units * 3L + 39L, units * 2L + 8L, units * 9L + 7L);
        notes = notes + ("/" + routeFlightPlanUpgradeRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayFlightPlanCrewRes = VTSFlightPlanSchedule.nextOpenDayFlightPlanCrew(units * 1L + 35L, new ArrayList<>(List.of(units * 4L + 12L, units * 1L + 37L, units * 2L + 27L, units * 7L + 22L, units * 4L + 21L)));
        score += nextOpenDayFlightPlanCrewRes;
        long missedRunsFlightPlanLoadRes = VTSFlightPlanSchedule.missedRunsFlightPlanLoad(2407L, 2437L);
        score += missedRunsFlightPlanLoadRes;
        double turnBufferMinFlightPlanMileageRes = VTSFlightPlanCalc.turnBufferMinFlightPlanMileage((double) units * 0.99 + 21.5, (double) units * 1.15 + 20.0, (double) units * 3.84 + 5.8, (double) units * 0.72 + 20.4);
        score += (long) turnBufferMinFlightPlanMileageRes;
        String stampFlightPlanMileageRes = VTSFlightPlanAuditHook.stampFlightPlanMileage(caseId + "-b", caseId + "-b", units * 7L + 7L, units * 5L + 17L);
        notes = notes + ("|" + stampFlightPlanMileageRes);
        String windowNowFlightPlanHoldRes = VTSFlightPlanSchedule.windowNowFlightPlanHold(units * 3L + 21L, units * 5L + 25L);
        notes = notes + ("," + windowNowFlightPlanHoldRes);
        long handleFlightPlanHoldAmountRes = VTSFlightPlanHandler.handleFlightPlanHoldAmount("close", 2602L, 2103L);
        score += handleFlightPlanHoldAmountRes;
        String judgeFlightPlanSectorTreeRes = VTSFlightPlanPolicy.judgeFlightPlanSectorTree(1694L, 2657L, 2093L);
        notes = notes + ("," + judgeFlightPlanSectorTreeRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileFlightPlanTailRes = VTSFlightPlanCalc.yieldPerMileFlightPlanTail((double) units * 2.59 + 10.6, (double) units * 0.69 + 19.0);
        score += (long) yieldPerMileFlightPlanTailRes;
        String encodeFlightPlanTowRes = VTSFlightPlanAdapter.encodeFlightPlanTow(792L);
        notes = notes + ("/" + encodeFlightPlanTowRes);
        long grantFlightPlanWithinRes = VTSFlightPlan.grantFlightPlanWithin(1737L, 263L, 1563L);
        score += grantFlightPlanWithinRes;
        String encodeFlightPlanDeiceRes = VTSFlightPlanAdapter.encodeFlightPlanDeice(units * 2L + 33L);
        notes = notes + ("," + encodeFlightPlanDeiceRes);
        long runningBalanceFlightPlanStandRes = VTSFlightPlanJob.runningBalanceFlightPlanStand(new ArrayList<>(List.of(56L, 4L, 76L, 85L)), 1256L);
        score += runningBalanceFlightPlanStandRes;
        String reactFlightPlanPalletStrictRes = VTSFlightPlanHandler.reactFlightPlanPalletStrict("amend", 548L, 27L);
        notes = notes + ("|" + reactFlightPlanPalletStrictRes);
        long missedRunsFlightPlanBeltRes = VTSFlightPlanSchedule.missedRunsFlightPlanBelt(524L, 2038L);
        score += missedRunsFlightPlanBeltRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumFlightPlanGateRes = VTSFlightPlanAdapter.envelopeSumFlightPlanGate(new ArrayList<>(List.of(units * 9L + 22L, units * 5L + 8L, units * 1L + 28L, units * 8L + 35L)));
        score += envelopeSumFlightPlanGateRes;
        double loadFactorPctFlightPlanDispatchRes = VTSFlightPlanCalc.loadFactorPctFlightPlanDispatch((double) units * 2.05 + 29.7, (double) units * 1.18 + 21.9);
        score += (long) loadFactorPctFlightPlanDispatchRes;
        String encodeFlightPlanPaxRes = VTSFlightPlanAdapter.encodeFlightPlanPax(406L);
        notes = notes + ("/" + encodeFlightPlanPaxRes);
        double tripFuelKgFlightPlanPushbackTowRes = VTSFlightPlanCalc.tripFuelKgFlightPlanPushbackTow((double) units * 2.03 + 13.1, (double) units * 2.0 + 26.2, (double) units * 2.73 + 27.4, (double) units * 2.87 + 28.8);
        score += (long) tripFuelKgFlightPlanPushbackTowRes;
        List<Long> rationFlightPlanRes = VTSFlightPlan.rationFlightPlan(new ArrayList<>(List.of(18L, 43L, 20L, 6L, 14L)), 197L);
        score += rationFlightPlanRes.size();
        String absorbFlightPlanCrewRes = VTSFlightPlanHandler.absorbFlightPlanCrew("unknown", 2752L);
        notes = notes + ("|" + absorbFlightPlanCrewRes);
        String rateFlightPlanStandMemberRes = VTSFlightPlanPolicy.rateFlightPlanStandMember(326L, 1703L, false);
        notes = notes + ("," + rateFlightPlanStandMemberRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinFlightPlanRerouteRes = VTSFlightPlanCalc.turnBufferMinFlightPlanReroute((double) units * 1.13 + 19.2, (double) units * 3.43 + 26.5, (double) units * 1.66 + 12.1, (double) units * 1.91 + 26.0);
        score += (long) turnBufferMinFlightPlanRerouteRes;
        long sampledSumFlightPlanRampRes = VTSFlightPlanJob.sampledSumFlightPlanRamp(new ArrayList<>(List.of(units * 3L + 29L, units * 8L + 23L, units * 7L + 35L, units * 3L + 27L)));
        score += sampledSumFlightPlanRampRes;
        long nextRunFlightPlanDispatchRes = VTSFlightPlanSchedule.nextRunFlightPlanDispatch(units * 2L + 33L);
        score += nextRunFlightPlanDispatchRes;
        long dominantFlightPlanLineRes = VTSFlightPlan.dominantFlightPlanLine(new ArrayList<>(List.of(units * 7L + 36L, units * 3L + 34L, units * 2L + 29L)), new ArrayList<>(List.of(units * 2L + 29L, units * 1L + 25L, units * 1L + 21L, units * 3L + 16L, units * 4L + 39L)));
        score += dominantFlightPlanLineRes;
        List<Long> chunkByLoadFlightPlanGateRes = VTSFlightPlanJob.chunkByLoadFlightPlanGate(new ArrayList<>(List.of(17L, 36L, 49L)), 343L);
        score += chunkByLoadFlightPlanGateRes.size();
        String checkpointFlightPlanWeatherRes = VTSFlightPlanAuditHook.checkpointFlightPlanWeather("ops", 2534L);
        notes = notes + ("|" + checkpointFlightPlanWeatherRes);
        long validateFlightPlanFareMaskRes = VTSFlightPlanValidator.validateFlightPlanFareMask(units * 1L + 18L, units * 9L + 15L);
        score += validateFlightPlanFareMaskRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String handleFlightPlanGateRes = VTSFlightPlanHandler.handleFlightPlanGate("hold", units * 9L + 35L);
        notes = notes + ("," + handleFlightPlanGateRes);
        String encodeFlightPlanGalleyRes = VTSFlightPlanAdapter.encodeFlightPlanGalley(units * 5L + 21L);
        notes = notes + (";" + encodeFlightPlanGalleyRes);
        String checkFlightPlanMileageVerdictRes = VTSFlightPlanValidator.checkFlightPlanMileageVerdict(units * 4L + 14L, units * 9L + 10L);
        notes = notes + ("|" + checkFlightPlanMileageVerdictRes);
        String gradeFlightPlanTurnLadderRes = VTSFlightPlanPolicy.gradeFlightPlanTurnLadder(units * 6L + 12L, units * 9L + 30L);
        notes = notes + ("/" + gradeFlightPlanTurnLadderRes);
        long batchCountFlightPlanUpgradeRes = VTSFlightPlanJob.batchCountFlightPlanUpgrade(new ArrayList<>(List.of(86L, 57L, 41L)), 1041L);
        score += batchCountFlightPlanUpgradeRes;
        long sampledSumFlightPlanMileageRes = VTSFlightPlanJob.sampledSumFlightPlanMileage(new ArrayList<>(List.of(units * 4L + 13L, units * 9L + 40L, units * 7L + 11L, units * 8L + 25L, units * 6L + 13L)));
        score += sampledSumFlightPlanMileageRes;
        double ancillaryShareFlightPlanPalletRes = VTSFlightPlanCalc.ancillaryShareFlightPlanPallet((double) units * 1.98 + 7.4, (double) units * 2.43 + 3.6);
        score += (long) ancillaryShareFlightPlanPalletRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighFlightPlanPriorityRes = VTSFlightPlan.weighFlightPlanPriority(1897L, 527L, 625L, false);
        score += weighFlightPlanPriorityRes;
        long respondFlightPlanCargoWeightRes = VTSFlightPlanHandler.respondFlightPlanCargoWeight("stand", units * 7L + 35L, units * 7L + 2L);
        score += respondFlightPlanCargoWeightRes;
        String exportFlightPlanSlottingRes = VTSFlightPlanMapper.exportFlightPlanSlotting("", units * 8L + 7L, units * 3L + 4L);
        notes = notes + ("," + exportFlightPlanSlottingRes);
        long nextRunFlightPlanPalletRes = VTSFlightPlanSchedule.nextRunFlightPlanPallet(units * 3L + 31L);
        score += nextRunFlightPlanPalletRes;
        long screenFlightPlanCrewMaskRes = VTSFlightPlanValidator.screenFlightPlanCrewMask(1448L, 1178L);
        score += screenFlightPlanCrewMaskRes;
        double delayCompensationFlightPlanUpgradeRes = VTSFlightPlanCalc.delayCompensationFlightPlanUpgrade((double) units * 2.3 + 5.9, (double) units * 2.9 + 7.0, (double) units * 0.81 + 8.8, (double) units * 2.12 + 19.6, (double) units * 1.14 + 4.6);
        score += (long) delayCompensationFlightPlanUpgradeRes;
        String windowNowFlightPlanDispatchRes = VTSFlightPlanSchedule.windowNowFlightPlanDispatch(units * 5L + 40L, units * 6L + 15L);
        notes = notes + ("/" + windowNowFlightPlanDispatchRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long discountFlightPlanRes = VTSFlightPlan.discountFlightPlan(units * 4L + 12L, units * 4L + 32L, (units % 2L) == 1L);
        score += discountFlightPlanRes;
        String snapshotFlightPlanMealRes = VTSFlightPlanMapper.snapshotFlightPlanMeal(units * 4L + 20L, "B2");
        notes = notes + ("|" + snapshotFlightPlanMealRes);
        long interpolateFlightPlanRes = VTSFlightPlan.interpolateFlightPlan(1689L);
        score += interpolateFlightPlanRes;
        long excessFlightPlanRerouteRes = VTSFlightPlanJob.excessFlightPlanReroute(new ArrayList<>(List.of(40L, 14L, 73L)), 265L);
        score += excessFlightPlanRerouteRes;
        long countOverFlightPlanRes = VTSFlightPlan.countOverFlightPlan(new ArrayList<>(List.of(units * 2L + 13L, units * 6L + 6L, units * 4L + 24L)), units * 4L + 5L);
        score += countOverFlightPlanRes;
        boolean checkFlightPlanBeltOkRes = VTSFlightPlanValidator.checkFlightPlanBeltOk(units * 4L + 34L, units * 8L + 26L);
        if (checkFlightPlanBeltOkRes) score += 6L;
        boolean checkWindowFlightPlanRes = VTSFlightPlan.checkWindowFlightPlan(1008L, 1507L, 2109L);
        if (checkWindowFlightPlanRes) score += 8L;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsFlightPlanSectorRes = VTSFlightPlanJob.collapseRepeatsFlightPlanSector(new ArrayList<>(List.of(units * 7L + 10L, units * 8L + 3L, units * 6L + 27L, units * 9L + 30L)));
        score += collapseRepeatsFlightPlanSectorRes;
        String negotiateFlightPlanHoldRes = VTSFlightPlanAdapter.negotiateFlightPlanHold(2316L, "KIOSK");
        notes = notes + ("/" + negotiateFlightPlanHoldRes);
        long headroomFlightPlanRes = VTSFlightPlan.headroomFlightPlan(1858L, 437L);
        score += headroomFlightPlanRes;
        long fairShareFlightPlanRes = VTSFlightPlan.fairShareFlightPlan(2576L, 2209L);
        score += fairShareFlightPlanRes;
        long carryOverFlightPlanRes = VTSFlightPlan.carryOverFlightPlan(2824L, 2351L, 1704L);
        score += carryOverFlightPlanRes;
        String digestFlightPlanRampRes = VTSFlightPlanMapper.digestFlightPlanRamp(units * 6L + 40L, "B2");
        notes = notes + ("/" + digestFlightPlanRampRes);
        long backoffFlightPlanRes = VTSFlightPlan.backoffFlightPlan(2933L, 2106L, 990L);
        score += backoffFlightPlanRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateFlightPlanCrewRes = VTSFlightPlanAdapter.negotiateFlightPlanCrew(1697L, "BOARDING");
        notes = notes + ("|" + negotiateFlightPlanCrewRes);
        long handleFlightPlanKioskAmountRes = VTSFlightPlanHandler.handleFlightPlanKioskAmount("close", 76L, 54L);
        score += handleFlightPlanKioskAmountRes;
        String negotiateFlightPlanBagRes = VTSFlightPlanAdapter.negotiateFlightPlanBag(237L, "MILEAGE");
        notes = notes + ("/" + negotiateFlightPlanBagRes);
        double yieldPerMileFlightPlanBagRes = VTSFlightPlanCalc.yieldPerMileFlightPlanBag((double) units * 2.65 + 27.2, (double) units * 1.07 + 1.5);
        score += (long) yieldPerMileFlightPlanBagRes;
        List<Long> spreadFlightPlanRes = VTSFlightPlan.spreadFlightPlan(2231L, new ArrayList<>(List.of(71L, 26L, 51L, 22L, 49L)));
        score += spreadFlightPlanRes.size();
        String exportFlightPlanGateRes = VTSFlightPlanMapper.exportFlightPlanGate(units * 1L + 26L, "");
        notes = notes + ("," + exportFlightPlanGateRes);
        double crewDutyHoursFlightPlanUpliftRes = VTSFlightPlanCalc.crewDutyHoursFlightPlanUplift((double) units * 1.23 + 1.9, (double) units * 3.77 + 12.1, (double) units * 0.92 + 9.9);
        score += (long) crewDutyHoursFlightPlanUpliftRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedFlightPlanRes = VTSFlightPlan.stepsPassedFlightPlan(1122L, new ArrayList<>(List.of(45L, 79L, 23L)));
        score += stepsPassedFlightPlanRes;
        long nearestFlightPlanPointRes = VTSFlightPlan.nearestFlightPlanPoint(1680L, new ArrayList<>(List.of(80L, 52L, 80L, 64L)));
        score += nearestFlightPlanPointRes;
        String encodeFlightPlanPushbackRes = VTSFlightPlanAdapter.encodeFlightPlanPushback(1424L);
        notes = notes + (";" + encodeFlightPlanPushbackRes);
        String decideFlightPlanStandRes = VTSFlightPlanPolicy.decideFlightPlanStand(units * 1L + 39L, units * 8L + 20L, units * 2L + 30L);
        notes = notes + (";" + decideFlightPlanStandRes);
        String validateFlightPlanGalleyNotesRes = VTSFlightPlanValidator.validateFlightPlanGalleyNotes(640L, 1918L);
        notes = notes + ("|" + validateFlightPlanGalleyNotesRes);
        String viewFlightPlanPushbackRes = VTSFlightPlanMapper.viewFlightPlanPushback(units * 7L + 40L, "A1", units * 3L + 35L);
        notes = notes + (";" + viewFlightPlanPushbackRes);
        long spreadOfFlightPlanApronRes = VTSFlightPlanJob.spreadOfFlightPlanApron(new ArrayList<>(List.of(units * 2L + 10L, units * 7L + 15L, units * 1L + 20L, units * 9L + 40L, units * 7L + 14L)));
        score += spreadOfFlightPlanApronRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactFlightPlanLoungeWeightRes = VTSFlightPlanHandler.reactFlightPlanLoungeWeight("weather", 683L, 2112L);
        score += reactFlightPlanLoungeWeightRes;
        long scoreFlightPlanRes = VTSFlightPlan.scoreFlightPlan(2505L, 1112L, 1406L, true);
        score += scoreFlightPlanRes;
        String checkpointFlightPlanHoldRes = VTSFlightPlanAuditHook.checkpointFlightPlanHold("desk", 1345L);
        notes = notes + (";" + checkpointFlightPlanHoldRes);
        double turnBufferMinFlightPlanCouponRes = VTSFlightPlanCalc.turnBufferMinFlightPlanCoupon((double) units * 0.96 + 7.5, (double) units * 2.43 + 6.9, (double) units * 0.84 + 13.1, (double) units * 2.45 + 26.2);
        score += (long) turnBufferMinFlightPlanCouponRes;
        String auditFlightPlanRes = VTSFlightPlan.auditFlightPlan("agent", "desk", 1709L, 1655L);
        notes = notes + (";" + auditFlightPlanRes);
        boolean checkFlightPlanGateOkRes = VTSFlightPlanValidator.checkFlightPlanGateOk(2680L, 964L);
        if (checkFlightPlanGateOkRes) score += 3L;
        String routeFlightPlanHangarLadderRes = VTSFlightPlanPolicy.routeFlightPlanHangarLadder(2999L, 1152L);
        notes = notes + (";" + routeFlightPlanHangarLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryFlightPlanCabinRes = VTSFlightPlanMapper.summaryFlightPlanCabin("B2", units * 4L + 22L);
        notes = notes + ("," + summaryFlightPlanCabinRes);
        long excessFlightPlanTowRes = VTSFlightPlanJob.excessFlightPlanTow(new ArrayList<>(List.of(78L, 83L, 63L, 28L)), 2661L);
        score += excessFlightPlanTowRes;
        long inspectFlightPlanPaxMaskRes = VTSFlightPlanValidator.inspectFlightPlanPaxMask(units * 5L + 10L, units * 7L + 37L);
        score += inspectFlightPlanPaxMaskRes;
        double ancillaryShareFlightPlanFuelRes = VTSFlightPlanCalc.ancillaryShareFlightPlanFuel((double) units * 1.84 + 5.0, (double) units * 2.35 + 18.7);
        score += (long) ancillaryShareFlightPlanFuelRes;
        String decideFlightPlanUpgradeMemberRes = VTSFlightPlanPolicy.decideFlightPlanUpgradeMember(24L, 1376L, true);
        notes = notes + (";" + decideFlightPlanUpgradeMemberRes);
        long delayFlightPlanRetryRes = VTSFlightPlan.delayFlightPlanRetry(1052L, 2385L, 301L);
        score += delayFlightPlanRetryRes;
        String validateFlightPlanConnectNotesRes = VTSFlightPlanValidator.validateFlightPlanConnectNotes(1740L, 1695L);
        notes = notes + ("|" + validateFlightPlanConnectNotesRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateFlightPlanRes = VTSFlightPlan.escalateFlightPlan(units * 4L + 11L, units * 5L + 39L);
        score += escalateFlightPlanRes;
        boolean canProcessFlightPlanRes = VTSFlightPlan.canProcessFlightPlan(units * 6L + 32L, units * 8L + 18L, units * 3L + 11L);
        if (canProcessFlightPlanRes) score += 7L;
        String reactFlightPlanPushbackRes = VTSFlightPlanHandler.reactFlightPlanPushback("accept", units * 1L + 34L);
        notes = notes + (";" + reactFlightPlanPushbackRes);
        String rateFlightPlanLoungeScoreRes = VTSFlightPlanPolicy.rateFlightPlanLoungeScore(2409L, 989L, 2013L);
        notes = notes + ("|" + rateFlightPlanLoungeScoreRes);
        String routeFlightPlanManifestMemberRes = VTSFlightPlanPolicy.routeFlightPlanManifestMember(units * 7L + 2L, units * 9L + 18L, (units % 2L) == 1L);
        notes = notes + ("," + routeFlightPlanManifestMemberRes);
        long decodeFlightPlanDeiceRes = VTSFlightPlanAdapter.decodeFlightPlanDeice("CREW");
        score += decodeFlightPlanDeiceRes;
        String encodeFlightPlanManifestRes = VTSFlightPlanAdapter.encodeFlightPlanManifest(units * 1L + 8L);
        notes = notes + ("/" + encodeFlightPlanManifestRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessFlightPlanSlotRes = VTSFlightPlanJob.excessFlightPlanSlot(new ArrayList<>(List.of(60L, 23L, 88L)), 964L);
        score += excessFlightPlanSlotRes;
        String negotiateFlightPlanKioskRes = VTSFlightPlanAdapter.negotiateFlightPlanKiosk(69L, "CLOSED");
        notes = notes + ("/" + negotiateFlightPlanKioskRes);
        long validateFlightPlanTaxiErrorsRes = VTSFlightPlanValidator.validateFlightPlanTaxiErrors(2504L, 2656L);
        score += validateFlightPlanTaxiErrorsRes;
        long missedRunsFlightPlanHangarRes = VTSFlightPlanSchedule.missedRunsFlightPlanHangar(2659L, 1198L);
        score += missedRunsFlightPlanHangarRes;
        long quoteFlightPlanBlockRatioRes = VTSFlightPlan.quoteFlightPlanBlockRatio(units * 9L + 31L);
        score += quoteFlightPlanBlockRatioRes;
        String severityFlightPlanSectorRes = VTSFlightPlanAuditHook.severityFlightPlanSector(caseId + "-d", units * 9L + 20L, units * 4L + 37L);
        notes = notes + ("|" + severityFlightPlanSectorRes);
        String labelFlightPlanGateRes = VTSFlightPlanMapper.labelFlightPlanGate(units * 4L + 38L, units * 7L + 13L);
        notes = notes + (";" + labelFlightPlanGateRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceFlightPlanPalletRes = VTSFlightPlanJob.runningBalanceFlightPlanPallet(new ArrayList<>(List.of(units * 8L + 22L, units * 6L + 26L, units * 5L + 11L, units * 3L + 9L, units * 4L + 24L)), units * 9L + 10L);
        score += runningBalanceFlightPlanPalletRes;
        double turnBufferMinFlightPlanUpgradeRes = VTSFlightPlanCalc.turnBufferMinFlightPlanUpgrade((double) units * 2.82 + 12.5, (double) units * 2.84 + 23.8, (double) units * 2.43 + 4.7, (double) units * 2.78 + 1.2);
        score += (long) turnBufferMinFlightPlanUpgradeRes;
        String auditFlightPlanBagRes = VTSFlightPlanAuditHook.auditFlightPlanBag("batch", "agent", 1669L, 941L);
        notes = notes + (";" + auditFlightPlanBagRes);
        boolean inspectFlightPlanLoungeOkRes = VTSFlightPlanValidator.inspectFlightPlanLoungeOk(1604L, 1922L);
        if (inspectFlightPlanLoungeOkRes) score += 1L;
        String decideFlightPlanHangarTreeRes = VTSFlightPlanPolicy.decideFlightPlanHangarTree(units * 3L + 26L, units * 9L + 6L, units * 5L + 18L);
        notes = notes + ("," + decideFlightPlanHangarTreeRes);
        List<Long> chunkByLoadFlightPlanSlotRes = VTSFlightPlanJob.chunkByLoadFlightPlanSlot(new ArrayList<>(List.of(units * 8L + 23L, units * 9L + 15L, units * 9L + 3L, units * 7L + 35L)), units * 1L + 8L);
        score += chunkByLoadFlightPlanSlotRes.size();
        boolean isEligibleFlightPlanRes = VTSFlightPlan.isEligibleFlightPlan(units * 3L + 14L, units * 6L + 28L, units * 3L + 24L);
        if (isEligibleFlightPlanRes) score += 5L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long freeUnitFlightPlanRes = VTSFlightPlan.freeUnitFlightPlan(units * 9L + 21L, units * 1L + 14L);
        score += freeUnitFlightPlanRes;
        long handleFlightPlanLoungeWeightRes = VTSFlightPlanHandler.handleFlightPlanLoungeWeight("accept", 2943L, 1168L);
        score += handleFlightPlanLoungeWeightRes;
        String checkpointFlightPlanDispatchRes = VTSFlightPlanAuditHook.checkpointFlightPlanDispatch("agent", 2592L);
        notes = notes + ("," + checkpointFlightPlanDispatchRes);
        long sampledSumFlightPlanCabinRes = VTSFlightPlanJob.sampledSumFlightPlanCabin(new ArrayList<>(List.of(units * 4L + 32L, units * 2L + 6L, units * 9L + 19L, units * 3L + 22L)));
        score += sampledSumFlightPlanCabinRes;
        String negotiateFlightPlanHangarRes = VTSFlightPlanAdapter.negotiateFlightPlanHangar(1956L, "LOUNGE");
        notes = notes + ("," + negotiateFlightPlanHangarRes);
        double crewDutyHoursFlightPlanLoungeRes = VTSFlightPlanCalc.crewDutyHoursFlightPlanLounge((double) units * 2.22 + 6.5, (double) units * 0.65 + 1.0, (double) units * 2.04 + 17.0);
        score += (long) crewDutyHoursFlightPlanLoungeRes;
        String windowNowFlightPlanFareRes = VTSFlightPlanSchedule.windowNowFlightPlanFare(units * 7L + 27L, units * 8L + 38L);
        notes = notes + ("|" + windowNowFlightPlanFareRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyFlightPlanDelayRes = VTSFlightPlan.penaltyFlightPlanDelay(units * 3L + 24L, units * 7L + 20L);
        score += penaltyFlightPlanDelayRes;
        String gradeFlightPlanGateTreeRes = VTSFlightPlanPolicy.gradeFlightPlanGateTree(1251L, 1095L, 572L);
        notes = notes + ("/" + gradeFlightPlanGateTreeRes);
        boolean validateFlightPlanBoardingOkRes = VTSFlightPlanValidator.validateFlightPlanBoardingOk(483L, 972L);
        if (validateFlightPlanBoardingOkRes) score += 6L;
        long missedRunsFlightPlanTailRes = VTSFlightPlanSchedule.missedRunsFlightPlanTail(units * 8L + 9L, units * 5L + 7L);
        score += missedRunsFlightPlanTailRes;
        long approvalForFlightPlanRes = VTSFlightPlan.approvalForFlightPlan(units * 6L + 31L, units * 2L + 20L);
        score += approvalForFlightPlanRes;
        long checkFlightPlanGateErrorsRes = VTSFlightPlanValidator.checkFlightPlanGateErrors(units * 5L + 40L, units * 4L + 7L);
        score += checkFlightPlanGateErrorsRes;
        String classifyFlightPlanCabinRes = VTSFlightPlanPolicy.classifyFlightPlanCabin(2872L, 906L, 160L);
        notes = notes + ("," + classifyFlightPlanCabinRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionFlightPlanRes = VTSFlightPlan.apportionFlightPlan(958L, 1646L, 2065L);
        score += apportionFlightPlanRes;
        long longestStreakFlightPlanPaxRes = VTSFlightPlanJob.longestStreakFlightPlanPax(new ArrayList<>(List.of(68L, 39L, 58L, 85L, 8L)), 2612L);
        score += longestStreakFlightPlanPaxRes;
        String vetFlightPlanLoungeVerdictRes = VTSFlightPlanValidator.vetFlightPlanLoungeVerdict(526L, 1598L);
        notes = notes + ("/" + vetFlightPlanLoungeVerdictRes);
        long longestStreakFlightPlanDeiceRes = VTSFlightPlanJob.longestStreakFlightPlanDeice(new ArrayList<>(List.of(units * 3L + 40L, units * 6L + 18L, units * 1L + 14L)), units * 5L + 38L);
        score += longestStreakFlightPlanDeiceRes;
        String respondFlightPlanLoungeRes = VTSFlightPlanHandler.respondFlightPlanLounge("accept", 900L);
        notes = notes + (";" + respondFlightPlanLoungeRes);
        String inspectFlightPlanConnectVerdictRes = VTSFlightPlanValidator.inspectFlightPlanConnectVerdict(units * 1L + 34L, units * 5L + 34L);
        notes = notes + ("|" + inspectFlightPlanConnectVerdictRes);
        long trimmedAverageFlightPlanRes = VTSFlightPlan.trimmedAverageFlightPlan(new ArrayList<>(List.of(37L, 71L, 73L)), new ArrayList<>(List.of(63L, 51L, 56L, 7L)));
        score += trimmedAverageFlightPlanRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeFlightPlanFareScoreRes = VTSFlightPlanPolicy.judgeFlightPlanFareScore(2171L, 973L, 338L);
        notes = notes + (";" + judgeFlightPlanFareScoreRes);
        long reactFlightPlanSlottingAmountRes = VTSFlightPlanHandler.reactFlightPlanSlottingAmount("unknown", units * 3L + 14L, units * 3L + 22L);
        score += reactFlightPlanSlottingAmountRes;
        long bestOfferFlightPlanRes = VTSFlightPlan.bestOfferFlightPlan(1974L, 318L, true);
        score += bestOfferFlightPlanRes;
        String encodeFlightPlanGateRes = VTSFlightPlanAdapter.encodeFlightPlanGate(1276L);
        notes = notes + ("|" + encodeFlightPlanGateRes);
        String summaryFlightPlanMileageRes = VTSFlightPlanMapper.summaryFlightPlanMileage("", units * 5L + 19L, units * 6L + 11L);
        notes = notes + (";" + summaryFlightPlanMileageRes);
        long prorateFlightPlanDaysRes = VTSFlightPlan.prorateFlightPlanDays(1664L, 323L, 150L);
        score += prorateFlightPlanDaysRes;
        String rateFlightPlanCrewLadderRes = VTSFlightPlanPolicy.rateFlightPlanCrewLadder(units * 4L + 18L, units * 7L + 14L);
        notes = notes + ("/" + rateFlightPlanCrewLadderRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgFlightPlanPushbackRes = VTSFlightPlanCalc.tripFuelKgFlightPlanPushback((double) units * 2.99 + 27.2, (double) units * 3.57 + 10.4, (double) units * 0.79 + 5.1, (double) units * 1.09 + 1.0);
        score += (long) tripFuelKgFlightPlanPushbackRes;
        double crewDutyHoursFlightPlanHoldRes = VTSFlightPlanCalc.crewDutyHoursFlightPlanHold((double) units * 2.03 + 4.0, (double) units * 1.72 + 22.1, (double) units * 3.05 + 3.1);
        score += (long) crewDutyHoursFlightPlanHoldRes;
        String windowNowFlightPlanCouponRes = VTSFlightPlanSchedule.windowNowFlightPlanCoupon(units * 5L + 35L, units * 8L + 9L);
        notes = notes + ("," + windowNowFlightPlanCouponRes);
        long sampledSumFlightPlanBoardingRes = VTSFlightPlanJob.sampledSumFlightPlanBoarding(new ArrayList<>(List.of(44L, 80L, 46L)));
        score += sampledSumFlightPlanBoardingRes;
        String judgeFlightPlanHangarLadderRes = VTSFlightPlanPolicy.judgeFlightPlanHangarLadder(units * 5L + 9L, units * 7L + 36L);
        notes = notes + (";" + judgeFlightPlanHangarLadderRes);
        String decideFlightPlanHangarMemberRes = VTSFlightPlanPolicy.decideFlightPlanHangarMember(units * 4L + 38L, units * 4L + 28L, (units % 2L) == 0L);
        notes = notes + ("," + decideFlightPlanHangarMemberRes);
        long parityFlightPlanRes = VTSFlightPlan.parityFlightPlan(units * 9L + 12L);
        score += parityFlightPlanRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetFlightPlanDeiceVerdictRes = VTSFlightPlanValidator.vetFlightPlanDeiceVerdict(1241L, 2240L);
        notes = notes + ("," + vetFlightPlanDeiceVerdictRes);
        long staggerFlightPlanRes = VTSFlightPlan.staggerFlightPlan(414L, 1163L, 338L);
        score += staggerFlightPlanRes;
        long forecastFlightPlanRecentRes = VTSFlightPlan.forecastFlightPlanRecent(new ArrayList<>(List.of(16L, 24L, 51L, 10L, 77L)));
        score += forecastFlightPlanRecentRes;
        String exportFlightPlanSlotRes = VTSFlightPlanMapper.exportFlightPlanSlot("", units * 7L + 17L);
        notes = notes + (";" + exportFlightPlanSlotRes);
        long batchCountFlightPlanLoungeRes = VTSFlightPlanJob.batchCountFlightPlanLounge(new ArrayList<>(List.of(77L, 32L, 83L)), 1212L);
        score += batchCountFlightPlanLoungeRes;
        long handleFlightPlanDispatchWeightRes = VTSFlightPlanHandler.handleFlightPlanDispatchWeight("accept", units * 5L + 16L, units * 2L + 37L);
        score += handleFlightPlanDispatchWeightRes;
        boolean enforceFlightPlanLimitRes = VTSFlightPlan.enforceFlightPlanLimit(6.7, 109.1, 106.4);
        if (enforceFlightPlanLimitRes) score += 8L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelFlightPlanHangarRes = VTSFlightPlanMapper.labelFlightPlanHangar(units * 4L + 22L, "A1");
        notes = notes + (";" + labelFlightPlanHangarRes);
        String checkFlightPlanGateVerdictRes = VTSFlightPlanValidator.checkFlightPlanGateVerdict(459L, 790L);
        notes = notes + ("," + checkFlightPlanGateVerdictRes);
        String classifyFlightPlanLoadRes = VTSFlightPlan.classifyFlightPlanLoad((double) units * 1.08 + 7.9, (double) units * 0.64 + 9.7, (double) units * 3.74 + 7.2);
        notes = notes + ("," + classifyFlightPlanLoadRes);
        long pointsLoadingFlightPlanRes = VTSFlightPlan.pointsLoadingFlightPlan(units * 1L + 11L, units * 4L + 1L);
        score += pointsLoadingFlightPlanRes;
        String stampFlightPlanUpliftRes = VTSFlightPlanAuditHook.stampFlightPlanUplift(caseId + "-b", caseId + "-a", units * 2L + 31L, units * 1L + 6L);
        notes = notes + ("," + stampFlightPlanUpliftRes);
        long priceFlightPlanTaxiFactorRes = VTSFlightPlan.priceFlightPlanTaxiFactor(1152L);
        score += priceFlightPlanTaxiFactorRes;
        long bandIndexFlightPlanRes = VTSFlightPlan.bandIndexFlightPlan(2431L, new ArrayList<>(List.of(66L, 50L, 10L, 84L)));
        score += bandIndexFlightPlanRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadFlightPlanDeiceRes = VTSFlightPlanJob.chunkByLoadFlightPlanDeice(new ArrayList<>(List.of(units * 5L + 21L, units * 3L + 2L, units * 5L + 23L, units * 3L + 28L, units * 6L + 22L)), units * 4L + 5L);
        score += chunkByLoadFlightPlanDeiceRes.size();
        long missedRunsFlightPlanRerouteRes = VTSFlightPlanSchedule.missedRunsFlightPlanReroute(2908L, 2751L);
        score += missedRunsFlightPlanRerouteRes;
        String stateOfServiceFlightPlanRes = VTSFlightPlan.stateOfServiceFlightPlan(units * 9L + 11L, units * 6L + 36L);
        notes = notes + ("|" + stateOfServiceFlightPlanRes);
        long ladderFlightPlanChargeRes = VTSFlightPlan.ladderFlightPlanCharge(1635L, 1801L);
        score += ladderFlightPlanChargeRes;
        String labelFlightPlanLoadRes = VTSFlightPlanMapper.labelFlightPlanLoad("", units * 8L + 15L, units * 2L + 8L);
        notes = notes + ("/" + labelFlightPlanLoadRes);
        String checkpointFlightPlanBoardingRes = VTSFlightPlanAuditHook.checkpointFlightPlanBoarding("agent", 1523L);
        notes = notes + ("," + checkpointFlightPlanBoardingRes);
        long sampledSumFlightPlanBoardingStandRes = VTSFlightPlanJob.sampledSumFlightPlanBoardingStand(new ArrayList<>(List.of(units * 6L + 27L, units * 8L + 22L, units * 7L + 30L)));
        score += sampledSumFlightPlanBoardingStandRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // FlightPlan review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsFlightPlanHoldRes = VTSFlightPlanJob.collapseRepeatsFlightPlanHold(new ArrayList<>(List.of(76L, 6L, 4L, 84L)));
        score += collapseRepeatsFlightPlanHoldRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewFlightPlan(String caseId, long units) {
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
