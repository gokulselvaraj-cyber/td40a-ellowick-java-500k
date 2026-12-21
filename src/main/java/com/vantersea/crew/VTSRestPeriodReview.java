package com.vantersea.crew;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one RestPeriod: runs every rule and layer of the entity in steps. */
public final class VTSRestPeriodReview {
    private VTSRestPeriodReview() {}

    // RestPeriod review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        long scoreRestPeriodRes = VTSRestPeriod.scoreRestPeriod(1639L, 2152L, 1925L, true);
        score += scoreRestPeriodRes;
        long collapseRepeatsRestPeriodPushbackRes = VTSRestPeriodJob.collapseRepeatsRestPeriodPushback(new ArrayList<>(List.of(units * 5L + 21L, units * 6L + 19L, units * 4L + 38L, units * 1L + 27L)));
        score += collapseRepeatsRestPeriodPushbackRes;
        long nextOpenDayRestPeriodBeltRes = VTSRestPeriodSchedule.nextOpenDayRestPeriodBelt(848L, new ArrayList<>(List.of(26L, 40L, 43L, 4L)));
        score += nextOpenDayRestPeriodBeltRes;
        String decideRestPeriodMealLadderDispatchRes = VTSRestPeriodPolicy.decideRestPeriodMealLadderDispatch(896L, 1750L);
        notes = notes + ("/" + decideRestPeriodMealLadderDispatchRes);
        long overflowCostRestPeriodRes = VTSRestPeriod.overflowCostRestPeriod(541L, 1938L);
        score += overflowCostRestPeriodRes;
        String decideRestPeriodSlotRes = VTSRestPeriodPolicy.decideRestPeriodSlot(units * 9L + 39L, units * 7L + 31L, units * 9L + 13L);
        notes = notes + ("/" + decideRestPeriodSlotRes);
        String rateRestPeriodGateRes = VTSRestPeriodPolicy.rateRestPeriodGate(units * 5L + 12L, units * 2L + 4L, units * 9L + 15L);
        notes = notes + ("," + rateRestPeriodGateRes);
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailRestPeriodCabinRes = VTSRestPeriodAuditHook.trailRestPeriodCabin(caseId + "-d", caseId + "-b", units * 7L + 29L, units * 7L + 9L);
        notes = notes + ("," + trailRestPeriodCabinRes);
        long reconcileRestPeriodRes = VTSRestPeriod.reconcileRestPeriod(new ArrayList<>(List.of(units * 7L + 22L, units * 2L + 24L, units * 2L + 21L, units * 3L + 36L)), new ArrayList<>(List.of(units * 2L + 31L, units * 2L + 3L, units * 9L + 35L, units * 7L + 3L, units * 4L + 28L)), units * 7L + 37L);
        score += reconcileRestPeriodRes;
        long approvalForRestPeriodRes = VTSRestPeriod.approvalForRestPeriod(units * 6L + 13L, units * 7L + 14L);
        score += approvalForRestPeriodRes;
        long accrueLateRestPeriodRes = VTSRestPeriod.accrueLateRestPeriod(118L, 238L);
        score += accrueLateRestPeriodRes;
        long nearestRestPeriodPointRes = VTSRestPeriod.nearestRestPeriodPoint(units * 3L + 38L, new ArrayList<>(List.of(units * 3L + 32L, units * 2L + 25L, units * 7L + 40L, units * 1L + 37L)));
        score += nearestRestPeriodPointRes;
        long decodeRestPeriodFuelRes = VTSRestPeriodAdapter.decodeRestPeriodFuel("CARGO");
        score += decodeRestPeriodFuelRes;
        boolean validateRestPeriodPalletRes = VTSRestPeriodValidator.validateRestPeriodPallet(203L, 2769L);
        if (validateRestPeriodPalletRes) score += 2L;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeRestPeriodKioskRes = VTSRestPeriodAdapter.decodeRestPeriodKiosk("PUSHBACK");
        score += decodeRestPeriodKioskRes;
        long penaltyRestPeriodDelayRes = VTSRestPeriod.penaltyRestPeriodDelay(1435L, 1028L);
        score += penaltyRestPeriodDelayRes;
        boolean receiveRestPeriodManifestAcceptsRes = VTSRestPeriodHandler.receiveRestPeriodManifestAccepts("interrupt", units * 4L + 30L, units * 4L + 8L);
        if (receiveRestPeriodManifestAcceptsRes) score += 3L;
        boolean checkWindowRestPeriodRes = VTSRestPeriod.checkWindowRestPeriod(478L, 37L, 1601L);
        if (checkWindowRestPeriodRes) score += 9L;
        long reactRestPeriodConnectAmountRes = VTSRestPeriodHandler.reactRestPeriodConnectAmount("interrupt", 2080L, 2357L);
        score += reactRestPeriodConnectAmountRes;
        long longestStreakRestPeriodTaxiRes = VTSRestPeriodJob.longestStreakRestPeriodTaxi(new ArrayList<>(List.of(39L, 27L, 86L)), 400L);
        score += longestStreakRestPeriodTaxiRes;
        long reactRestPeriodMileageWeightRes = VTSRestPeriodHandler.reactRestPeriodMileageWeight("start", 73L, 292L);
        score += reactRestPeriodMileageWeightRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long averageRestPeriodWeightedRes = VTSRestPeriod.averageRestPeriodWeighted(new ArrayList<>(List.of(1L, 23L, 16L, 8L)), new ArrayList<>(List.of(11L, 58L, 74L, 20L, 11L)));
        score += averageRestPeriodWeightedRes;
        long excessRestPeriodTowRes = VTSRestPeriodJob.excessRestPeriodTow(new ArrayList<>(List.of(units * 1L + 30L, units * 2L + 24L, units * 6L + 26L, units * 8L + 30L, units * 1L + 38L)), units * 3L + 17L);
        score += excessRestPeriodTowRes;
        long runningBalanceRestPeriodTurnRes = VTSRestPeriodJob.runningBalanceRestPeriodTurn(new ArrayList<>(List.of(units * 4L + 14L, units * 7L + 40L, units * 9L + 11L)), units * 7L + 25L);
        score += runningBalanceRestPeriodTurnRes;
        long decodeRestPeriodRampRes = VTSRestPeriodAdapter.decodeRestPeriodRamp("PLANNED");
        score += decodeRestPeriodRampRes;
        long handleRestPeriodSlotAmountRes = VTSRestPeriodHandler.handleRestPeriodSlotAmount("start", 2876L, 780L);
        score += handleRestPeriodSlotAmountRes;
        boolean receiveRestPeriodPushbackAcceptsRes = VTSRestPeriodHandler.receiveRestPeriodPushbackAccepts("start", units * 2L + 20L, units * 5L + 30L);
        if (receiveRestPeriodPushbackAcceptsRes) score += 4L;
        long excessRestPeriodRampRes = VTSRestPeriodJob.excessRestPeriodRamp(new ArrayList<>(List.of(71L, 82L, 70L, 82L)), 399L);
        score += excessRestPeriodRampRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfRestPeriodRadarRes = VTSRestPeriodJob.spreadOfRestPeriodRadar(new ArrayList<>(List.of(units * 5L + 15L, units * 2L + 32L, units * 2L + 6L, units * 9L + 24L)));
        score += spreadOfRestPeriodRadarRes;
        String judgeRestPeriodBagTreeRes = VTSRestPeriodPolicy.judgeRestPeriodBagTree(units * 7L + 22L, units * 5L + 8L, units * 8L + 12L);
        notes = notes + ("," + judgeRestPeriodBagTreeRes);
        long unmatchedRestPeriodRes = VTSRestPeriod.unmatchedRestPeriod(new ArrayList<>(List.of(55L, 32L, 41L, 49L, 41L)), new ArrayList<>(List.of(60L, 8L, 74L)), 1688L);
        score += unmatchedRestPeriodRes;
        long missedRunsRestPeriodConnectRes = VTSRestPeriodSchedule.missedRunsRestPeriodConnect(2398L, 194L);
        score += missedRunsRestPeriodConnectRes;
        long batchCountRestPeriodMileageRes = VTSRestPeriodJob.batchCountRestPeriodMileage(new ArrayList<>(List.of(22L, 27L, 43L, 30L, 60L)), 1652L);
        score += batchCountRestPeriodMileageRes;
        double crewDutyHoursRestPeriodFuelRes = VTSRestPeriodCalc.crewDutyHoursRestPeriodFuel((double) units * 3.07 + 19.0, (double) units * 2.59 + 8.4, (double) units * 1.91 + 10.5);
        score += (long) crewDutyHoursRestPeriodFuelRes;
        long nextOpenDayRestPeriodApronRes = VTSRestPeriodSchedule.nextOpenDayRestPeriodApron(units * 4L + 24L, new ArrayList<>(List.of(units * 4L + 28L, units * 3L + 12L, units * 1L + 20L, units * 6L + 8L)));
        score += nextOpenDayRestPeriodApronRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String gaugeRestPeriodFillRes = VTSRestPeriod.gaugeRestPeriodFill(units * 6L + 35L, units * 6L + 3L);
        notes = notes + ("/" + gaugeRestPeriodFillRes);
        long netDifferenceRestPeriodRes = VTSRestPeriod.netDifferenceRestPeriod(new ArrayList<>(List.of(19L, 84L, 33L, 33L)), new ArrayList<>(List.of(42L, 79L, 22L, 52L)), 2527L);
        score += netDifferenceRestPeriodRes;
        double loadFactorPctRestPeriodMileageRes = VTSRestPeriodCalc.loadFactorPctRestPeriodMileage((double) units * 3.45 + 5.9, (double) units * 3.96 + 12.2);
        score += (long) loadFactorPctRestPeriodMileageRes;
        String encodeRestPeriodCrewRes = VTSRestPeriodAdapter.encodeRestPeriodCrew(units * 7L + 24L);
        notes = notes + (";" + encodeRestPeriodCrewRes);
        String viewRestPeriodDispatchRes = VTSRestPeriodMapper.viewRestPeriodDispatch(units * 8L + 16L, "");
        notes = notes + ("|" + viewRestPeriodDispatchRes);
        long vetRestPeriodApronErrorsRes = VTSRestPeriodValidator.vetRestPeriodApronErrors(units * 3L + 21L, units * 9L + 2L);
        score += vetRestPeriodApronErrorsRes;
        String decideRestPeriodTurnTreeRes = VTSRestPeriodPolicy.decideRestPeriodTurnTree(units * 7L + 19L, units * 2L + 3L, units * 7L + 2L);
        notes = notes + ("/" + decideRestPeriodTurnTreeRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestRestPeriodTurnRes = VTSRestPeriodMapper.digestRestPeriodTurn("B2", units * 1L + 29L, units * 5L + 36L);
        notes = notes + ("|" + digestRestPeriodTurnRes);
        String validateRestPeriodTowNotesRes = VTSRestPeriodValidator.validateRestPeriodTowNotes(units * 8L + 20L, units * 4L + 38L);
        notes = notes + (";" + validateRestPeriodTowNotesRes);
        double yieldPerMileRestPeriodDispatchRes = VTSRestPeriodCalc.yieldPerMileRestPeriodDispatch((double) units * 0.67 + 18.1, (double) units * 3.33 + 10.2);
        score += (long) yieldPerMileRestPeriodDispatchRes;
        double takeoffMassKgRestPeriodSlottingRes = VTSRestPeriodCalc.takeoffMassKgRestPeriodSlotting((double) units * 1.72 + 13.7, (double) units * 1.09 + 25.1, (double) units * 0.89 + 8.4, (double) units * 2.26 + 8.9);
        score += (long) takeoffMassKgRestPeriodSlottingRes;
        long smoothRestPeriodDemandRes = VTSRestPeriod.smoothRestPeriodDemand(new ArrayList<>(List.of(75L, 79L, 77L, 71L)));
        score += smoothRestPeriodDemandRes;
        String validateRestPeriodSlotNotesRes = VTSRestPeriodValidator.validateRestPeriodSlotNotes(units * 2L + 4L, units * 4L + 27L);
        notes = notes + ("," + validateRestPeriodSlotNotesRes);
        String routeRestPeriodCargoMemberRes = VTSRestPeriodPolicy.routeRestPeriodCargoMember(units * 5L + 37L, units * 1L + 21L, (units % 2L) == 1L);
        notes = notes + ("|" + routeRestPeriodCargoMemberRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactRestPeriodGalleyStrictRes = VTSRestPeriodHandler.reactRestPeriodGalleyStrict("end", 2072L, 15L);
        notes = notes + ("," + reactRestPeriodGalleyStrictRes);
        String wrapRestPeriodCrewRes = VTSRestPeriodAdapter.wrapRestPeriodCrew("TAXI", units * 4L + 21L);
        notes = notes + ("," + wrapRestPeriodCrewRes);
        String trailRestPeriodRes = VTSRestPeriod.trailRestPeriod(caseId + "-d", caseId + "-b", units * 3L + 26L, units * 3L + 2L);
        notes = notes + (";" + trailRestPeriodRes);
        boolean screenRestPeriodHangarRes = VTSRestPeriodValidator.screenRestPeriodHangar(1795L, 2591L);
        if (screenRestPeriodHangarRes) score += 8L;
        long absorbRestPeriodApronWeightRes = VTSRestPeriodHandler.absorbRestPeriodApronWeight("start", 1958L, 1573L);
        score += absorbRestPeriodApronWeightRes;
        long missedRunsRestPeriodStandRes = VTSRestPeriodSchedule.missedRunsRestPeriodStand(units * 7L + 25L, units * 4L + 19L);
        score += missedRunsRestPeriodStandRes;
        String windowNowRestPeriodSectorRes = VTSRestPeriodSchedule.windowNowRestPeriodSector(1448L, 1297L);
        notes = notes + (";" + windowNowRestPeriodSectorRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantRestPeriodWithinRes = VTSRestPeriod.grantRestPeriodWithin(734L, 1453L, 1223L);
        score += grantRestPeriodWithinRes;
        long envelopeSumRestPeriodTailRes = VTSRestPeriodAdapter.envelopeSumRestPeriodTail(new ArrayList<>(List.of(units * 7L + 16L, units * 9L + 27L, units * 5L + 19L, units * 9L + 10L, units * 2L + 1L)));
        score += envelopeSumRestPeriodTailRes;
        long pointsLoadingRestPeriodRes = VTSRestPeriod.pointsLoadingRestPeriod(2727L, 1712L);
        score += pointsLoadingRestPeriodRes;
        long missedRunsRestPeriodSlotRes = VTSRestPeriodSchedule.missedRunsRestPeriodSlot(units * 8L + 30L, units * 9L + 31L);
        score += missedRunsRestPeriodSlotRes;
        double takeoffMassKgRestPeriodTaxiRes = VTSRestPeriodCalc.takeoffMassKgRestPeriodTaxi((double) units * 0.51 + 17.8, (double) units * 1.99 + 7.4, (double) units * 1.34 + 16.8, (double) units * 2.1 + 8.1);
        score += (long) takeoffMassKgRestPeriodTaxiRes;
        String hysteresisRestPeriodRes = VTSRestPeriod.hysteresisRestPeriod(units * 8L + 23L, caseId + "-d");
        notes = notes + ("/" + hysteresisRestPeriodRes);
        String validateRestPeriodBagVerdictRes = VTSRestPeriodValidator.validateRestPeriodBagVerdict(units * 3L + 15L, units * 4L + 13L);
        notes = notes + ("/" + validateRestPeriodBagVerdictRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeRestPeriodSlotRes = VTSRestPeriodAdapter.decodeRestPeriodSlot("LOUNGE");
        score += decodeRestPeriodSlotRes;
        String handleRestPeriodBlockRes = VTSRestPeriodHandler.handleRestPeriodBlock("unknown", 1047L);
        notes = notes + ("," + handleRestPeriodBlockRes);
        long weighRestPeriodPriorityRes = VTSRestPeriod.weighRestPeriodPriority(2794L, 2007L, 2639L, true);
        score += weighRestPeriodPriorityRes;
        String checkpointRestPeriodDispatchRes = VTSRestPeriodAuditHook.checkpointRestPeriodDispatch("batch", 216L);
        notes = notes + (";" + checkpointRestPeriodDispatchRes);
        long nextOpenDayRestPeriodDispatchSlotRes = VTSRestPeriodSchedule.nextOpenDayRestPeriodDispatchSlot(units * 1L + 39L, new ArrayList<>(List.of(units * 2L + 3L, units * 7L + 34L, units * 8L + 36L, units * 5L + 7L)));
        score += nextOpenDayRestPeriodDispatchSlotRes;
        long excessRestPeriodUpgradeRes = VTSRestPeriodJob.excessRestPeriodUpgrade(new ArrayList<>(List.of(25L, 21L, 64L, 11L, 35L)), 1654L);
        score += excessRestPeriodUpgradeRes;
        String windowNowRestPeriodLoadRes = VTSRestPeriodSchedule.windowNowRestPeriodLoad(units * 5L + 40L, units * 3L + 14L);
        notes = notes + ("/" + windowNowRestPeriodLoadRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceRestPeriodManifestRes = VTSRestPeriodJob.runningBalanceRestPeriodManifest(new ArrayList<>(List.of(units * 7L + 22L, units * 7L + 21L, units * 6L + 33L)), units * 9L + 5L);
        score += runningBalanceRestPeriodManifestRes;
        double loadFactorPctRestPeriodCabinRes = VTSRestPeriodCalc.loadFactorPctRestPeriodCabin((double) units * 3.57 + 17.0, (double) units * 2.27 + 6.6);
        score += (long) loadFactorPctRestPeriodCabinRes;
        long decodeRestPeriodBoardingRes = VTSRestPeriodAdapter.decodeRestPeriodBoarding("HANGAR");
        score += decodeRestPeriodBoardingRes;
        String routeRestPeriodConnectMemberRes = VTSRestPeriodPolicy.routeRestPeriodConnectMember(385L, 2075L, true);
        notes = notes + ("," + routeRestPeriodConnectMemberRes);
        long sampledSumRestPeriodSlotRes = VTSRestPeriodJob.sampledSumRestPeriodSlot(new ArrayList<>(List.of(units * 1L + 40L, units * 3L + 15L, units * 8L + 40L)));
        score += sampledSumRestPeriodSlotRes;
        String screenRestPeriodKioskVerdictRes = VTSRestPeriodValidator.screenRestPeriodKioskVerdict(units * 9L + 22L, units * 6L + 21L);
        notes = notes + ("," + screenRestPeriodKioskVerdictRes);
        long sampledSumRestPeriodUpliftRes = VTSRestPeriodJob.sampledSumRestPeriodUplift(new ArrayList<>(List.of(units * 3L + 3L, units * 6L + 17L, units * 1L + 26L)));
        score += sampledSumRestPeriodUpliftRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyRestPeriodGalleyRes = VTSRestPeriodPolicy.classifyRestPeriodGalley(units * 5L + 36L, units * 4L + 38L, units * 8L + 15L);
        notes = notes + (";" + classifyRestPeriodGalleyRes);
        String judgeRestPeriodCouponLadderRes = VTSRestPeriodPolicy.judgeRestPeriodCouponLadder(units * 6L + 34L, units * 3L + 39L);
        notes = notes + ("|" + judgeRestPeriodCouponLadderRes);
        String reactRestPeriodRerouteRes = VTSRestPeriodHandler.reactRestPeriodReroute("interrupt", 2269L);
        notes = notes + (";" + reactRestPeriodRerouteRes);
        String auditRestPeriodStandRes = VTSRestPeriodAuditHook.auditRestPeriodStand(caseId + "-d", caseId + "-a", units * 6L + 25L, units * 9L + 3L);
        notes = notes + ("|" + auditRestPeriodStandRes);
        String checkRestPeriodLoadVerdictRes = VTSRestPeriodValidator.checkRestPeriodLoadVerdict(238L, 926L);
        notes = notes + ("," + checkRestPeriodLoadVerdictRes);
        boolean canProcessRestPeriodRes = VTSRestPeriod.canProcessRestPeriod(units * 1L + 4L, units * 1L + 23L, units * 3L + 29L);
        if (canProcessRestPeriodRes) score += 7L;
        String decideRestPeriodMealLadderRes = VTSRestPeriodPolicy.decideRestPeriodMealLadder(units * 7L + 19L, units * 6L + 9L);
        notes = notes + (";" + decideRestPeriodMealLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double loadFactorPctRestPeriodHoldRes = VTSRestPeriodCalc.loadFactorPctRestPeriodHold((double) units * 3.29 + 6.2, (double) units * 3.33 + 10.7);
        score += (long) loadFactorPctRestPeriodHoldRes;
        String encodeRestPeriodGateRes = VTSRestPeriodAdapter.encodeRestPeriodGate(units * 2L + 9L);
        notes = notes + ("|" + encodeRestPeriodGateRes);
        double ancillaryShareRestPeriodManifestRes = VTSRestPeriodCalc.ancillaryShareRestPeriodManifest((double) units * 3.23 + 5.2, (double) units * 0.62 + 24.4);
        score += (long) ancillaryShareRestPeriodManifestRes;
        String digestRestPeriodHoldRes = VTSRestPeriodMapper.digestRestPeriodHold("B2", units * 9L + 12L, units * 3L + 24L);
        notes = notes + ("," + digestRestPeriodHoldRes);
        long bandIndexRestPeriodRes = VTSRestPeriod.bandIndexRestPeriod(1484L, new ArrayList<>(List.of(59L, 20L, 43L, 17L, 1L)));
        score += bandIndexRestPeriodRes;
        long weighRestPeriodAgingRes = VTSRestPeriod.weighRestPeriodAging(units * 6L + 7L, units * 4L + 11L);
        score += weighRestPeriodAgingRes;
        String routeRestPeriodGalleyScoreRes = VTSRestPeriodPolicy.routeRestPeriodGalleyScore(1827L, 2140L, 2376L);
        notes = notes + (";" + routeRestPeriodGalleyScoreRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesRestPeriodRes = VTSRestPeriod.countSwitchesRestPeriod(new ArrayList<>(List.of(units * 3L + 15L, units * 9L + 39L, units * 6L + 37L)));
        score += countSwitchesRestPeriodRes;
        List<Long> chunkByLoadRestPeriodStandRes = VTSRestPeriodJob.chunkByLoadRestPeriodStand(new ArrayList<>(List.of(units * 4L + 17L, units * 6L + 37L, units * 6L + 34L, units * 2L + 13L)), units * 9L + 34L);
        score += chunkByLoadRestPeriodStandRes.size();
        String labelRestPeriodHoldRes = VTSRestPeriodMapper.labelRestPeriodHold("B2", units * 9L + 24L, units * 7L + 10L);
        notes = notes + (";" + labelRestPeriodHoldRes);
        long sampledSumRestPeriodTailRes = VTSRestPeriodJob.sampledSumRestPeriodTail(new ArrayList<>(List.of(units * 2L + 25L, units * 9L + 23L, units * 9L + 3L, units * 4L + 30L, units * 1L + 17L)));
        score += sampledSumRestPeriodTailRes;
        String checkpointRestPeriodRerouteRes = VTSRestPeriodAuditHook.checkpointRestPeriodReroute("ops", 2376L);
        notes = notes + ("|" + checkpointRestPeriodRerouteRes);
        String snapshotRestPeriodDeiceRes = VTSRestPeriodMapper.snapshotRestPeriodDeice(units * 6L + 33L, "", units * 5L + 11L);
        notes = notes + ("," + snapshotRestPeriodDeiceRes);
        long escalateRestPeriodRes = VTSRestPeriod.escalateRestPeriod(1394L, 1557L);
        score += escalateRestPeriodRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long backoffRestPeriodRes = VTSRestPeriod.backoffRestPeriod(units * 6L + 37L, units * 6L + 5L, units * 6L + 24L);
        score += backoffRestPeriodRes;
        String windowNowRestPeriodCargoRes = VTSRestPeriodSchedule.windowNowRestPeriodCargo(units * 8L + 19L, units * 8L + 29L);
        notes = notes + (";" + windowNowRestPeriodCargoRes);
        double deiceFluidLitresRestPeriodMileageRes = VTSRestPeriodCalc.deiceFluidLitresRestPeriodMileage((double) units * 2.43 + 8.7, (double) units * 1.54 + 9.5, (double) units * 1.44 + 24.4);
        score += (long) deiceFluidLitresRestPeriodMileageRes;
        double deiceFluidLitresRestPeriodGateRes = VTSRestPeriodCalc.deiceFluidLitresRestPeriodGate((double) units * 3.99 + 7.6, (double) units * 1.9 + 16.1, (double) units * 0.76 + 25.3);
        score += (long) deiceFluidLitresRestPeriodGateRes;
        boolean isDuplicateRestPeriodRes = VTSRestPeriod.isDuplicateRestPeriod(new ArrayList<>(List.of(6L, 45L, 74L, 3L, 29L)), 86L, 933L);
        if (isDuplicateRestPeriodRes) score += 1L;
        List<Long> spreadRestPeriodRes = VTSRestPeriod.spreadRestPeriod(960L, new ArrayList<>(List.of(71L, 10L, 30L, 9L, 57L)));
        score += spreadRestPeriodRes.size();
        String encodeRestPeriodUpgradeRes = VTSRestPeriodAdapter.encodeRestPeriodUpgrade(1831L);
        notes = notes + ("," + encodeRestPeriodUpgradeRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyRestPeriodLoadRes = VTSRestPeriod.classifyRestPeriodLoad((double) units * 1.58 + 6.3, (double) units * 1.2 + 27.2, (double) units * 3.5 + 26.9);
        notes = notes + (";" + classifyRestPeriodLoadRes);
        long vetRestPeriodPushbackErrorsRes = VTSRestPeriodValidator.vetRestPeriodPushbackErrors(2669L, 688L);
        score += vetRestPeriodPushbackErrorsRes;
        double delayCompensationRestPeriodSlottingRes = VTSRestPeriodCalc.delayCompensationRestPeriodSlotting((double) units * 3.27 + 28.5, (double) units * 2.25 + 24.4, (double) units * 2.56 + 5.7, (double) units * 0.55 + 4.2, (double) units * 3.04 + 7.8);
        score += (long) delayCompensationRestPeriodSlottingRes;
        long splitRestPeriodCreditRes = VTSRestPeriod.splitRestPeriodCredit(units * 4L + 12L, units * 6L + 24L, units * 6L + 13L);
        score += splitRestPeriodCreditRes;
        double loadFactorPctRestPeriodHangarRes = VTSRestPeriodCalc.loadFactorPctRestPeriodHangar((double) units * 2.03 + 5.2, (double) units * 0.52 + 20.5);
        score += (long) loadFactorPctRestPeriodHangarRes;
        long windowRestPeriodMeanRes = VTSRestPeriod.windowRestPeriodMean(new ArrayList<>(List.of(56L, 21L, 57L, 27L, 67L)), 2471L);
        score += windowRestPeriodMeanRes;
        String routeRestPeriodBagMemberRes = VTSRestPeriodPolicy.routeRestPeriodBagMember(units * 6L + 22L, units * 1L + 18L, (units % 2L) == 0L);
        notes = notes + (";" + routeRestPeriodBagMemberRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String snapshotRestPeriodApronRes = VTSRestPeriodMapper.snapshotRestPeriodApron("B2", units * 9L + 18L);
        notes = notes + (";" + snapshotRestPeriodApronRes);
        long batchCountRestPeriodRerouteRes = VTSRestPeriodJob.batchCountRestPeriodReroute(new ArrayList<>(List.of(24L, 51L, 82L)), 2192L);
        score += batchCountRestPeriodRerouteRes;
        String digestRestPeriodRampRes = VTSRestPeriodMapper.digestRestPeriodRamp(units * 2L + 35L, units * 5L + 11L);
        notes = notes + ("," + digestRestPeriodRampRes);
        String wrapRestPeriodRerouteRes = VTSRestPeriodAdapter.wrapRestPeriodReroute("TAIL", units * 4L + 19L);
        notes = notes + ("," + wrapRestPeriodRerouteRes);
        boolean vetRestPeriodLoadRes = VTSRestPeriodValidator.vetRestPeriodLoad(1179L, 1470L);
        if (vetRestPeriodLoadRes) score += 9L;
        String trailRestPeriodBagRes = VTSRestPeriodAuditHook.trailRestPeriodBag(caseId + "-b", caseId + "-a", units * 7L + 7L, units * 2L + 11L);
        notes = notes + ("/" + trailRestPeriodBagRes);
        List<Long> tallyBandsRestPeriodBagRes = VTSRestPeriodJob.tallyBandsRestPeriodBag(new ArrayList<>(List.of(units * 8L + 10L, units * 2L + 36L, units * 8L + 7L, units * 5L + 6L, units * 4L + 12L)));
        score += tallyBandsRestPeriodBagRes.size();
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long bestOfferRestPeriodRes = VTSRestPeriod.bestOfferRestPeriod(1847L, 1760L, false);
        score += bestOfferRestPeriodRes;
        long excessRestPeriodBagRes = VTSRestPeriodJob.excessRestPeriodBag(new ArrayList<>(List.of(34L, 34L, 1L, 9L)), 2849L);
        score += excessRestPeriodBagRes;
        String screenRestPeriodGalleyNotesRes = VTSRestPeriodValidator.screenRestPeriodGalleyNotes(units * 1L + 11L, units * 6L + 5L);
        notes = notes + ("," + screenRestPeriodGalleyNotesRes);
        String exportRestPeriodMealRes = VTSRestPeriodMapper.exportRestPeriodMeal("B2", units * 3L + 30L);
        notes = notes + ("/" + exportRestPeriodMealRes);
        String validateRestPeriodBlockNotesRes = VTSRestPeriodValidator.validateRestPeriodBlockNotes(2369L, 839L);
        notes = notes + ("," + validateRestPeriodBlockNotesRes);
        String stampRestPeriodCrewRes = VTSRestPeriodAuditHook.stampRestPeriodCrew(caseId + "-b", caseId + "-b", units * 2L + 19L, units * 2L + 9L);
        notes = notes + (";" + stampRestPeriodCrewRes);
        String exportRestPeriodUpliftRes = VTSRestPeriodMapper.exportRestPeriodUplift(units * 8L + 13L, "A1", units * 9L + 37L);
        notes = notes + ("," + exportRestPeriodUpliftRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactRestPeriodCouponRes = VTSRestPeriodHandler.reactRestPeriodCoupon("unknown", units * 9L + 27L);
        notes = notes + ("|" + reactRestPeriodCouponRes);
        boolean withinLimitRestPeriodRes = VTSRestPeriod.withinLimitRestPeriod((double) units * 1.76 + 2.0, (double) units * 3.91 + 8.1, (double) units * 3.44 + 5.3);
        if (withinLimitRestPeriodRes) score += 8L;
        long staggerRestPeriodRes = VTSRestPeriod.staggerRestPeriod(units * 1L + 20L, units * 6L + 22L, units * 7L + 22L);
        score += staggerRestPeriodRes;
        long screenRestPeriodStandMaskRes = VTSRestPeriodValidator.screenRestPeriodStandMask(2059L, 247L);
        score += screenRestPeriodStandMaskRes;
        String labelRestPeriodSlotRes = VTSRestPeriodMapper.labelRestPeriodSlot(units * 1L + 20L, units * 2L + 40L);
        notes = notes + ("/" + labelRestPeriodSlotRes);
        double yieldPerMileRestPeriodCrewRes = VTSRestPeriodCalc.yieldPerMileRestPeriodCrew((double) units * 2.3 + 22.4, (double) units * 0.7 + 2.0);
        score += (long) yieldPerMileRestPeriodCrewRes;
        String handleRestPeriodSlotStrictRes = VTSRestPeriodHandler.handleRestPeriodSlotStrict("block", 1272L, 10L);
        notes = notes + ("," + handleRestPeriodSlotStrictRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbRestPeriodKioskAcceptsRes = VTSRestPeriodHandler.absorbRestPeriodKioskAccepts("start", 846L, 1237L);
        if (absorbRestPeriodKioskAcceptsRes) score += 7L;
        long batchCountRestPeriodManifestRes = VTSRestPeriodJob.batchCountRestPeriodManifest(new ArrayList<>(List.of(55L, 3L, 65L)), 444L);
        score += batchCountRestPeriodManifestRes;
        String wrapRestPeriodTailRes = VTSRestPeriodAdapter.wrapRestPeriodTail("DISPATCH", 1490L);
        notes = notes + (";" + wrapRestPeriodTailRes);
        long runningBalanceRestPeriodMileageRes = VTSRestPeriodJob.runningBalanceRestPeriodMileage(new ArrayList<>(List.of(21L, 56L, 37L, 67L)), 1191L);
        score += runningBalanceRestPeriodMileageRes;
        long runningBalanceRestPeriodUpliftRes = VTSRestPeriodJob.runningBalanceRestPeriodUplift(new ArrayList<>(List.of(units * 7L + 5L, units * 7L + 6L, units * 3L + 33L, units * 8L + 30L)), units * 3L + 38L);
        score += runningBalanceRestPeriodUpliftRes;
        boolean isDueRestPeriodSlottingRes = VTSRestPeriodSchedule.isDueRestPeriodSlotting(794L, 1041L, 212L);
        if (isDueRestPeriodSlottingRes) score += 4L;
        String labelRestPeriodDispatchRes = VTSRestPeriodMapper.labelRestPeriodDispatch(units * 6L + 19L, "B2", units * 3L + 20L);
        notes = notes + ("|" + labelRestPeriodDispatchRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long delayRestPeriodRetryRes = VTSRestPeriod.delayRestPeriodRetry(919L, 13L, 696L);
        score += delayRestPeriodRetryRes;
        boolean vetRestPeriodCabinRes = VTSRestPeriodValidator.vetRestPeriodCabin(868L, 358L);
        if (vetRestPeriodCabinRes) score += 3L;
        long screenRestPeriodBlockErrorsRes = VTSRestPeriodValidator.screenRestPeriodBlockErrors(units * 7L + 14L, units * 3L + 17L);
        score += screenRestPeriodBlockErrorsRes;
        double takeoffMassKgRestPeriodRadarRes = VTSRestPeriodCalc.takeoffMassKgRestPeriodRadar((double) units * 1.28 + 11.4, (double) units * 3.28 + 8.4, (double) units * 0.78 + 17.0, (double) units * 1.58 + 13.2);
        score += (long) takeoffMassKgRestPeriodRadarRes;
        List<Long> tallyBandsRestPeriodRampRes = VTSRestPeriodJob.tallyBandsRestPeriodRamp(new ArrayList<>(List.of(units * 8L + 21L, units * 4L + 23L, units * 7L + 14L)));
        score += tallyBandsRestPeriodRampRes.size();
        String viewRestPeriodUpgradeRes = VTSRestPeriodMapper.viewRestPeriodUpgrade("B2", units * 1L + 22L);
        notes = notes + ("/" + viewRestPeriodUpgradeRes);
        long luhnRestPeriodReferenceRes = VTSRestPeriod.luhnRestPeriodReference(1228L);
        score += luhnRestPeriodReferenceRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String judgeRestPeriodCouponRes = VTSRestPeriodPolicy.judgeRestPeriodCoupon(units * 9L + 22L, units * 2L + 2L, units * 3L + 4L);
        notes = notes + ("," + judgeRestPeriodCouponRes);
        long longestStreakRestPeriodApronRes = VTSRestPeriodJob.longestStreakRestPeriodApron(new ArrayList<>(List.of(48L, 3L, 52L)), 2495L);
        score += longestStreakRestPeriodApronRes;
        long decodeRestPeriodSlottingRes = VTSRestPeriodAdapter.decodeRestPeriodSlotting("BLOCK");
        score += decodeRestPeriodSlottingRes;
        String classifyRestPeriodCrewScoreRes = VTSRestPeriodPolicy.classifyRestPeriodCrewScore(units * 3L + 32L, units * 5L + 18L, units * 7L + 4L);
        notes = notes + ("|" + classifyRestPeriodCrewScoreRes);
        String stampRestPeriodRes = VTSRestPeriod.stampRestPeriod(caseId + "-b", caseId + "-c", units * 2L + 21L, units * 3L + 7L);
        notes = notes + (";" + stampRestPeriodRes);
        double reserveFuelKgRestPeriodRerouteRes = VTSRestPeriodCalc.reserveFuelKgRestPeriodReroute((double) units * 1.08 + 11.5, (double) units * 3.91 + 7.3, (double) units * 3.68 + 9.3);
        score += (long) reserveFuelKgRestPeriodRerouteRes;
        String gradeRestPeriodRadarLadderRes = VTSRestPeriodPolicy.gradeRestPeriodRadarLadder(units * 7L + 17L, units * 4L + 15L);
        notes = notes + ("|" + gradeRestPeriodRadarLadderRes);
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long modularRestPeriodKeyRes = VTSRestPeriod.modularRestPeriodKey(210L);
        score += modularRestPeriodKeyRes;
        String inspectRestPeriodBoardingVerdictRes = VTSRestPeriodValidator.inspectRestPeriodBoardingVerdict(units * 8L + 16L, units * 7L + 14L);
        notes = notes + (";" + inspectRestPeriodBoardingVerdictRes);
        String checkpointRestPeriodGalleyRes = VTSRestPeriodAuditHook.checkpointRestPeriodGalley("desk", 699L);
        notes = notes + ("/" + checkpointRestPeriodGalleyRes);
        boolean isDueRestPeriodApronRes = VTSRestPeriodSchedule.isDueRestPeriodApron(663L, 2950L, 1999L);
        if (isDueRestPeriodApronRes) score += 3L;
        long batchCountRestPeriodUpliftRes = VTSRestPeriodJob.batchCountRestPeriodUplift(new ArrayList<>(List.of(78L, 52L, 85L, 12L)), 2173L);
        score += batchCountRestPeriodUpliftRes;
        String checkRestPeriodFareNotesRes = VTSRestPeriodValidator.checkRestPeriodFareNotes(units * 8L + 8L, units * 8L + 28L);
        notes = notes + ("|" + checkRestPeriodFareNotesRes);
        String severityRestPeriodHangarRes = VTSRestPeriodAuditHook.severityRestPeriodHangar("desk", 1906L, 1254L);
        notes = notes + ("|" + severityRestPeriodHangarRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinRestPeriodSlottingRes = VTSRestPeriodCalc.turnBufferMinRestPeriodSlotting((double) units * 2.2 + 9.3, (double) units * 1.4 + 25.7, (double) units * 2.81 + 6.4, (double) units * 2.12 + 22.2);
        score += (long) turnBufferMinRestPeriodSlottingRes;
        long countOverRestPeriodRes = VTSRestPeriod.countOverRestPeriod(new ArrayList<>(List.of(60L, 8L, 78L, 43L)), 2835L);
        score += countOverRestPeriodRes;
        long nextOpenDayRestPeriodDispatchRes = VTSRestPeriodSchedule.nextOpenDayRestPeriodDispatch(660L, new ArrayList<>(List.of(61L, 36L, 24L)));
        score += nextOpenDayRestPeriodDispatchRes;
        boolean respondRestPeriodRerouteAcceptsRes = VTSRestPeriodHandler.respondRestPeriodRerouteAccepts("unknown", 1213L, 1438L);
        if (respondRestPeriodRerouteAcceptsRes) score += 4L;
        long priceRestPeriodKioskFactorRes = VTSRestPeriod.priceRestPeriodKioskFactor(961L);
        score += priceRestPeriodKioskFactorRes;
        String classifyRestPeriodCargoLadderRes = VTSRestPeriodPolicy.classifyRestPeriodCargoLadder(units * 4L + 39L, units * 8L + 31L);
        notes = notes + ("/" + classifyRestPeriodCargoLadderRes);
        double reserveFuelKgRestPeriodTailRes = VTSRestPeriodCalc.reserveFuelKgRestPeriodTail((double) units * 3.51 + 17.3, (double) units * 3.56 + 3.1, (double) units * 1.22 + 4.6);
        score += (long) reserveFuelKgRestPeriodTailRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // RestPeriod review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionRestPeriodRes = VTSRestPeriod.apportionRestPeriod(1309L, 594L, 1374L);
        score += apportionRestPeriodRes;
        String routeRestPeriodRampTreeRes = VTSRestPeriodPolicy.routeRestPeriodRampTree(1895L, 1446L, 1917L);
        notes = notes + ("|" + routeRestPeriodRampTreeRes);
        long decodeRestPeriodHoldRes = VTSRestPeriodAdapter.decodeRestPeriodHold("COUPON");
        score += decodeRestPeriodHoldRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewRestPeriod(String caseId, long units) {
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
