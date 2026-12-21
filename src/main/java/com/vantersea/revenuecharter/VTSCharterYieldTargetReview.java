package com.vantersea.revenuecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterYieldTarget: runs every rule and layer of the entity in steps. */
public final class VTSCharterYieldTargetReview {
    private VTSCharterYieldTargetReview() {}

    // CharterYieldTarget review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String hysteresisCharterYieldTargetRes = VTSCharterYieldTarget.hysteresisCharterYieldTarget(2904L, "desk");
        notes = notes + ("|" + hysteresisCharterYieldTargetRes);
        long excessCharterYieldTargetLoungeRes = VTSCharterYieldTargetJob.excessCharterYieldTargetLounge(new ArrayList<>(List.of(units * 4L + 34L, units * 4L + 11L, units * 5L + 1L, units * 2L + 6L)), units * 9L + 30L);
        score += excessCharterYieldTargetLoungeRes;
        long longestStreakCharterYieldTargetCrewRes = VTSCharterYieldTargetJob.longestStreakCharterYieldTargetCrew(new ArrayList<>(List.of(59L, 47L, 58L, 10L)), 1005L);
        score += longestStreakCharterYieldTargetCrewRes;
        boolean screenCharterYieldTargetFuelRes = VTSCharterYieldTargetValidator.screenCharterYieldTargetFuel(478L, 617L);
        if (screenCharterYieldTargetFuelRes) score += 5L;
        String auditCharterYieldTargetBeltRes = VTSCharterYieldTargetAuditHook.auditCharterYieldTargetBelt("agent", "batch", 1841L, 2693L);
        notes = notes + (";" + auditCharterYieldTargetBeltRes);
        String windowNowCharterYieldTargetLoungeRes = VTSCharterYieldTargetSchedule.windowNowCharterYieldTargetLounge(2079L, 2401L);
        notes = notes + ("," + windowNowCharterYieldTargetLoungeRes);
        boolean isDuplicateCharterYieldTargetRes = VTSCharterYieldTarget.isDuplicateCharterYieldTarget(new ArrayList<>(List.of(90L, 86L, 29L, 50L)), 139L, 675L);
        if (isDuplicateCharterYieldTargetRes) score += 9L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterYieldTargetDispatchRes = VTSCharterYieldTargetJob.spreadOfCharterYieldTargetDispatch(new ArrayList<>(List.of(units * 7L + 5L, units * 4L + 16L, units * 5L + 35L, units * 8L + 29L, units * 2L + 24L)));
        score += spreadOfCharterYieldTargetDispatchRes;
        long prorateCharterYieldTargetDaysRes = VTSCharterYieldTarget.prorateCharterYieldTargetDays(units * 9L + 9L, units * 5L + 36L, units * 2L + 13L);
        score += prorateCharterYieldTargetDaysRes;
        String gradeCharterYieldTargetHoldMemberRes = VTSCharterYieldTargetPolicy.gradeCharterYieldTargetHoldMember(2775L, 2704L, true);
        notes = notes + ("/" + gradeCharterYieldTargetHoldMemberRes);
        long countSwitchesCharterYieldTargetRes = VTSCharterYieldTarget.countSwitchesCharterYieldTarget(new ArrayList<>(List.of(units * 7L + 24L, units * 5L + 28L, units * 1L + 2L, units * 8L + 30L, units * 2L + 7L)));
        score += countSwitchesCharterYieldTargetRes;
        long cappedAverageCharterYieldTargetRes = VTSCharterYieldTarget.cappedAverageCharterYieldTarget(new ArrayList<>(List.of(68L, 79L, 54L, 56L)), new ArrayList<>(List.of(30L, 79L, 85L, 23L, 23L)));
        score += cappedAverageCharterYieldTargetRes;
        String rateCharterYieldTargetSlotLadderRes = VTSCharterYieldTargetPolicy.rateCharterYieldTargetSlotLadder(units * 8L + 28L, units * 8L + 27L);
        notes = notes + ("," + rateCharterYieldTargetSlotLadderRes);
        double loadFactorPctCharterYieldTargetDispatchRes = VTSCharterYieldTargetCalc.loadFactorPctCharterYieldTargetDispatch((double) units * 3.55 + 6.0, (double) units * 2.54 + 6.0);
        score += (long) loadFactorPctCharterYieldTargetDispatchRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterYieldTargetUpliftRes = VTSCharterYieldTargetCalc.turnBufferMinCharterYieldTargetUplift((double) units * 2.06 + 29.7, (double) units * 2.47 + 21.1, (double) units * 1.47 + 9.4, (double) units * 3.73 + 10.9);
        score += (long) turnBufferMinCharterYieldTargetUpliftRes;
        long screenCharterYieldTargetPalletErrorsRes = VTSCharterYieldTargetValidator.screenCharterYieldTargetPalletErrors(1697L, 1879L);
        score += screenCharterYieldTargetPalletErrorsRes;
        String negotiateCharterYieldTargetCouponRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetCoupon(2094L, "DEICE");
        notes = notes + ("/" + negotiateCharterYieldTargetCouponRes);
        String gradeCharterYieldTargetSlotRes = VTSCharterYieldTargetPolicy.gradeCharterYieldTargetSlot(units * 6L + 13L, units * 3L + 29L, units * 2L + 9L);
        notes = notes + ("|" + gradeCharterYieldTargetSlotRes);
        String absorbCharterYieldTargetLoadStrictRes = VTSCharterYieldTargetHandler.absorbCharterYieldTargetLoadStrict("crew", 2864L, 21L);
        notes = notes + ("|" + absorbCharterYieldTargetLoadStrictRes);
        String severityCharterYieldTargetWeatherRes = VTSCharterYieldTargetAuditHook.severityCharterYieldTargetWeather("agent", 742L, 1086L);
        notes = notes + ("|" + severityCharterYieldTargetWeatherRes);
        long respondCharterYieldTargetHangarAmountRes = VTSCharterYieldTargetHandler.respondCharterYieldTargetHangarAmount("adjust", 2834L, 2998L);
        score += respondCharterYieldTargetHangarAmountRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long headroomCharterYieldTargetRes = VTSCharterYieldTarget.headroomCharterYieldTarget(units * 7L + 13L, units * 5L + 2L);
        score += headroomCharterYieldTargetRes;
        double takeoffMassKgCharterYieldTargetGateRes = VTSCharterYieldTargetCalc.takeoffMassKgCharterYieldTargetGate((double) units * 3.22 + 4.1, (double) units * 0.56 + 3.1, (double) units * 3.9 + 5.8, (double) units * 1.59 + 22.7);
        score += (long) takeoffMassKgCharterYieldTargetGateRes;
        String stampCharterYieldTargetLoadRes = VTSCharterYieldTargetAuditHook.stampCharterYieldTargetLoad(caseId + "-b", caseId + "-a", units * 2L + 37L, units * 3L + 28L);
        notes = notes + ("|" + stampCharterYieldTargetLoadRes);
        String judgeCharterYieldTargetGateTreeRes = VTSCharterYieldTargetPolicy.judgeCharterYieldTargetGateTree(units * 7L + 38L, units * 7L + 14L, units * 7L + 40L);
        notes = notes + ("|" + judgeCharterYieldTargetGateTreeRes);
        long envelopeSumCharterYieldTargetCrewRes = VTSCharterYieldTargetAdapter.envelopeSumCharterYieldTargetCrew(new ArrayList<>(List.of(units * 1L + 24L, units * 2L + 31L, units * 1L + 20L, units * 1L + 33L)));
        score += envelopeSumCharterYieldTargetCrewRes;
        long forecastCharterYieldTargetRecentRes = VTSCharterYieldTarget.forecastCharterYieldTargetRecent(new ArrayList<>(List.of(81L, 89L, 62L, 16L)));
        score += forecastCharterYieldTargetRecentRes;
        String judgeCharterYieldTargetRerouteMemberRes = VTSCharterYieldTargetPolicy.judgeCharterYieldTargetRerouteMember(2369L, 1805L, false);
        notes = notes + ("|" + judgeCharterYieldTargetRerouteMemberRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterYieldTargetRerouteRes = VTSCharterYieldTargetJob.batchCountCharterYieldTargetReroute(new ArrayList<>(List.of(65L, 41L, 18L, 66L, 72L)), 511L);
        score += batchCountCharterYieldTargetRerouteRes;
        boolean checkWindowCharterYieldTargetRes = VTSCharterYieldTarget.checkWindowCharterYieldTarget(2391L, 365L, 576L);
        if (checkWindowCharterYieldTargetRes) score += 1L;
        long missedRunsCharterYieldTargetPushbackRes = VTSCharterYieldTargetSchedule.missedRunsCharterYieldTargetPushback(units * 8L + 40L, units * 5L + 22L);
        score += missedRunsCharterYieldTargetPushbackRes;
        long vetCharterYieldTargetGalleyErrorsRes = VTSCharterYieldTargetValidator.vetCharterYieldTargetGalleyErrors(units * 5L + 18L, units * 4L + 30L);
        score += vetCharterYieldTargetGalleyErrorsRes;
        long reactCharterYieldTargetDeiceWeightRes = VTSCharterYieldTargetHandler.reactCharterYieldTargetDeiceWeight("cargo", 804L, 220L);
        score += reactCharterYieldTargetDeiceWeightRes;
        String rateCharterYieldTargetHoldScoreRes = VTSCharterYieldTargetPolicy.rateCharterYieldTargetHoldScore(units * 6L + 19L, units * 5L + 39L, units * 8L + 12L);
        notes = notes + ("|" + rateCharterYieldTargetHoldScoreRes);
        boolean isDueCharterYieldTargetTowRes = VTSCharterYieldTargetSchedule.isDueCharterYieldTargetTow(2405L, 1940L, 2550L);
        if (isDueCharterYieldTargetTowRes) score += 3L;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterYieldTargetTailRes = VTSCharterYieldTargetJob.collapseRepeatsCharterYieldTargetTail(new ArrayList<>(List.of(units * 5L + 14L, units * 1L + 14L, units * 3L + 30L)));
        score += collapseRepeatsCharterYieldTargetTailRes;
        boolean isDueCharterYieldTargetHangarRes = VTSCharterYieldTargetSchedule.isDueCharterYieldTargetHangar(2161L, 696L, 2943L);
        if (isDueCharterYieldTargetHangarRes) score += 9L;
        String judgeCharterYieldTargetPalletLadderRes = VTSCharterYieldTargetPolicy.judgeCharterYieldTargetPalletLadder(2441L, 990L);
        notes = notes + ("/" + judgeCharterYieldTargetPalletLadderRes);
        double bagExcessFeeCharterYieldTargetPalletRes = VTSCharterYieldTargetCalc.bagExcessFeeCharterYieldTargetPallet((double) units * 4.0 + 28.8, (double) units * 3.98 + 4.1, (double) units * 1.06 + 27.4, (double) units * 3.49 + 11.8);
        score += (long) bagExcessFeeCharterYieldTargetPalletRes;
        String classifyCharterYieldTargetLoadRes = VTSCharterYieldTarget.classifyCharterYieldTargetLoad((double) units * 2.99 + 28.7, (double) units * 0.89 + 24.3, (double) units * 1.64 + 17.4);
        notes = notes + ("|" + classifyCharterYieldTargetLoadRes);
        double loadFactorPctCharterYieldTargetSectorRes = VTSCharterYieldTargetCalc.loadFactorPctCharterYieldTargetSector((double) units * 2.92 + 13.6, (double) units * 2.04 + 21.4);
        score += (long) loadFactorPctCharterYieldTargetSectorRes;
        boolean validateCharterYieldTargetSectorRes = VTSCharterYieldTargetValidator.validateCharterYieldTargetSector(2086L, 270L);
        if (validateCharterYieldTargetSectorRes) score += 5L;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterYieldTargetKioskRes = VTSCharterYieldTargetCalc.delayCompensationCharterYieldTargetKiosk((double) units * 2.77 + 21.5, (double) units * 3.69 + 26.9, (double) units * 1.06 + 23.5, (double) units * 3.61 + 2.4, (double) units * 3.87 + 3.9);
        score += (long) delayCompensationCharterYieldTargetKioskRes;
        long longestStreakCharterYieldTargetGateRes = VTSCharterYieldTargetJob.longestStreakCharterYieldTargetGate(new ArrayList<>(List.of(units * 2L + 38L, units * 1L + 26L, units * 8L + 1L, units * 7L + 34L)), units * 3L + 5L);
        score += longestStreakCharterYieldTargetGateRes;
        String routeCharterYieldTargetGalleyRes = VTSCharterYieldTargetPolicy.routeCharterYieldTargetGalley(units * 4L + 35L, units * 7L + 8L, units * 8L + 13L);
        notes = notes + ("|" + routeCharterYieldTargetGalleyRes);
        String vetCharterYieldTargetGateVerdictRes = VTSCharterYieldTargetValidator.vetCharterYieldTargetGateVerdict(2594L, 2537L);
        notes = notes + ("/" + vetCharterYieldTargetGateVerdictRes);
        long collapseRepeatsCharterYieldTargetMealRes = VTSCharterYieldTargetJob.collapseRepeatsCharterYieldTargetMeal(new ArrayList<>(List.of(units * 6L + 8L, units * 1L + 15L, units * 2L + 15L)));
        score += collapseRepeatsCharterYieldTargetMealRes;
        double takeoffMassKgCharterYieldTargetLoungeRes = VTSCharterYieldTargetCalc.takeoffMassKgCharterYieldTargetLounge((double) units * 2.2 + 29.6, (double) units * 0.72 + 11.6, (double) units * 2.57 + 20.3, (double) units * 1.09 + 13.1);
        score += (long) takeoffMassKgCharterYieldTargetLoungeRes;
        boolean receiveCharterYieldTargetTurnAcceptsRes = VTSCharterYieldTargetHandler.receiveCharterYieldTargetTurnAccepts("adjust", 771L, 914L);
        if (receiveCharterYieldTargetTurnAcceptsRes) score += 2L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterYieldTargetDispatchRes = VTSCharterYieldTargetAuditHook.stampCharterYieldTargetDispatch("desk", "ops", 2762L, 83L);
        notes = notes + ("|" + stampCharterYieldTargetDispatchRes);
        boolean respondCharterYieldTargetCouponAcceptsRes = VTSCharterYieldTargetHandler.respondCharterYieldTargetCouponAccepts("adjust", units * 6L + 37L, units * 9L + 11L);
        if (respondCharterYieldTargetCouponAcceptsRes) score += 7L;
        String snapshotCharterYieldTargetUpliftRes = VTSCharterYieldTargetMapper.snapshotCharterYieldTargetUplift(units * 6L + 22L, units * 2L + 36L);
        notes = notes + ("," + snapshotCharterYieldTargetUpliftRes);
        double loadFactorPctCharterYieldTargetConnectRes = VTSCharterYieldTargetCalc.loadFactorPctCharterYieldTargetConnect((double) units * 0.99 + 16.3, (double) units * 2.99 + 24.9);
        score += (long) loadFactorPctCharterYieldTargetConnectRes;
        String settledStateCharterYieldTargetRes = VTSCharterYieldTarget.settledStateCharterYieldTarget(new ArrayList<>(List.of(units * 9L + 21L, units * 4L + 27L, units * 3L + 9L)));
        notes = notes + (";" + settledStateCharterYieldTargetRes);
        boolean canProcessCharterYieldTargetRes = VTSCharterYieldTarget.canProcessCharterYieldTarget(370L, 105L, 2724L);
        if (canProcessCharterYieldTargetRes) score += 7L;
        String snapshotCharterYieldTargetCabinRes = VTSCharterYieldTargetMapper.snapshotCharterYieldTargetCabin(units * 1L + 18L, units * 2L + 23L);
        notes = notes + ("," + snapshotCharterYieldTargetCabinRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCharterYieldTargetCouponRes = VTSCharterYieldTargetJob.spreadOfCharterYieldTargetCoupon(new ArrayList<>(List.of(units * 3L + 18L, units * 7L + 16L, units * 9L + 17L, units * 3L + 11L, units * 9L + 6L)));
        score += spreadOfCharterYieldTargetCouponRes;
        boolean reactCharterYieldTargetFareAcceptsRes = VTSCharterYieldTargetHandler.reactCharterYieldTargetFareAccepts("freeze", 1779L, 1053L);
        if (reactCharterYieldTargetFareAcceptsRes) score += 4L;
        double delayCompensationCharterYieldTargetTurnRes = VTSCharterYieldTargetCalc.delayCompensationCharterYieldTargetTurn((double) units * 0.59 + 14.0, (double) units * 3.51 + 30.0, (double) units * 2.65 + 4.8, (double) units * 3.19 + 12.7, (double) units * 2.11 + 1.0);
        score += (long) delayCompensationCharterYieldTargetTurnRes;
        double reserveFuelKgCharterYieldTargetUpgradeRes = VTSCharterYieldTargetCalc.reserveFuelKgCharterYieldTargetUpgrade((double) units * 2.12 + 6.4, (double) units * 2.71 + 24.3, (double) units * 1.07 + 21.8);
        score += (long) reserveFuelKgCharterYieldTargetUpgradeRes;
        String encodeCharterYieldTargetUpliftRes = VTSCharterYieldTargetAdapter.encodeCharterYieldTargetUplift(units * 3L + 15L);
        notes = notes + ("|" + encodeCharterYieldTargetUpliftRes);
        String checkpointCharterYieldTargetKioskRes = VTSCharterYieldTargetAuditHook.checkpointCharterYieldTargetKiosk("ops", 2389L);
        notes = notes + ("," + checkpointCharterYieldTargetKioskRes);
        String wrapCharterYieldTargetRerouteRes = VTSCharterYieldTargetAdapter.wrapCharterYieldTargetReroute("??", 1235L);
        notes = notes + ("|" + wrapCharterYieldTargetRerouteRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterYieldTargetCouponRes = VTSCharterYieldTargetCalc.delayCompensationCharterYieldTargetCoupon((double) units * 2.43 + 19.4, (double) units * 2.12 + 26.0, (double) units * 1.81 + 1.9, (double) units * 1.15 + 22.3, (double) units * 0.62 + 6.6);
        score += (long) delayCompensationCharterYieldTargetCouponRes;
        long runningBalanceCharterYieldTargetLoungeRes = VTSCharterYieldTargetJob.runningBalanceCharterYieldTargetLounge(new ArrayList<>(List.of(74L, 84L, 30L)), 20L);
        score += runningBalanceCharterYieldTargetLoungeRes;
        String reactCharterYieldTargetHangarStrictRes = VTSCharterYieldTargetHandler.reactCharterYieldTargetHangarStrict("sector", 2633L, 18L);
        notes = notes + ("/" + reactCharterYieldTargetHangarStrictRes);
        boolean isDueCharterYieldTargetStandRes = VTSCharterYieldTargetSchedule.isDueCharterYieldTargetStand(units * 8L + 20L, units * 5L + 20L, units * 7L + 26L);
        if (isDueCharterYieldTargetStandRes) score += 2L;
        long missedRunsCharterYieldTargetMealRes = VTSCharterYieldTargetSchedule.missedRunsCharterYieldTargetMeal(2718L, 2609L);
        score += missedRunsCharterYieldTargetMealRes;
        String digestCharterYieldTargetTailRes = VTSCharterYieldTargetMapper.digestCharterYieldTargetTail(units * 7L + 14L, units * 6L + 9L);
        notes = notes + (";" + digestCharterYieldTargetTailRes);
        long longestStreakCharterYieldTargetRerouteRes = VTSCharterYieldTargetJob.longestStreakCharterYieldTargetReroute(new ArrayList<>(List.of(units * 4L + 39L, units * 6L + 29L, units * 3L + 36L, units * 9L + 11L)), units * 9L + 24L);
        score += longestStreakCharterYieldTargetRerouteRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        long apportionCharterYieldTargetRes = VTSCharterYieldTarget.apportionCharterYieldTarget(1707L, 2238L, 2546L);
        score += apportionCharterYieldTargetRes;
        String vetCharterYieldTargetPalletNotesRes = VTSCharterYieldTargetValidator.vetCharterYieldTargetPalletNotes(2816L, 1480L);
        notes = notes + ("/" + vetCharterYieldTargetPalletNotesRes);
        String wrapCharterYieldTargetPalletRes = VTSCharterYieldTargetAdapter.wrapCharterYieldTargetPallet("SECTOR", units * 8L + 23L);
        notes = notes + ("|" + wrapCharterYieldTargetPalletRes);
        String stampCharterYieldTargetSlottingRes = VTSCharterYieldTargetAuditHook.stampCharterYieldTargetSlotting(caseId + "-d", caseId + "-a", units * 2L + 3L, units * 2L + 13L);
        notes = notes + ("," + stampCharterYieldTargetSlottingRes);
        long validateCharterYieldTargetConnectErrorsRes = VTSCharterYieldTargetValidator.validateCharterYieldTargetConnectErrors(834L, 209L);
        score += validateCharterYieldTargetConnectErrorsRes;
        long screenCharterYieldTargetManifestErrorsRes = VTSCharterYieldTargetValidator.screenCharterYieldTargetManifestErrors(units * 9L + 35L, units * 5L + 6L);
        score += screenCharterYieldTargetManifestErrorsRes;
        String negotiateCharterYieldTargetStandRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetStand(1881L, "FUEL");
        notes = notes + ("|" + negotiateCharterYieldTargetStandRes);
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayCharterYieldTargetStandRes = VTSCharterYieldTargetSchedule.nextOpenDayCharterYieldTargetStand(units * 1L + 8L, new ArrayList<>(List.of(units * 1L + 14L, units * 6L + 19L, units * 3L + 30L)));
        score += nextOpenDayCharterYieldTargetStandRes;
        List<Long> allocateCharterYieldTargetRes = VTSCharterYieldTarget.allocateCharterYieldTarget(1961L, new ArrayList<>(List.of(5L, 59L, 31L)));
        score += allocateCharterYieldTargetRes.size();
        long collapseRepeatsCharterYieldTargetFuelRes = VTSCharterYieldTargetJob.collapseRepeatsCharterYieldTargetFuel(new ArrayList<>(List.of(units * 4L + 28L, units * 8L + 29L, units * 5L + 27L)));
        score += collapseRepeatsCharterYieldTargetFuelRes;
        long nextOpenDayCharterYieldTargetDeiceRes = VTSCharterYieldTargetSchedule.nextOpenDayCharterYieldTargetDeice(units * 7L + 38L, new ArrayList<>(List.of(units * 4L + 8L, units * 2L + 35L, units * 5L + 19L, units * 1L + 31L, units * 2L + 3L)));
        score += nextOpenDayCharterYieldTargetDeiceRes;
        String stampCharterYieldTargetSlotRes = VTSCharterYieldTargetAuditHook.stampCharterYieldTargetSlot(caseId + "-c", caseId + "-b", units * 4L + 29L, units * 1L + 37L);
        notes = notes + ("|" + stampCharterYieldTargetSlotRes);
        long ageCharterYieldTargetRes = VTSCharterYieldTarget.ageCharterYieldTarget(1377L, 1399L);
        score += ageCharterYieldTargetRes;
        String negotiateCharterYieldTargetLoadRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetLoad(2289L, "SLOTTING");
        notes = notes + (";" + negotiateCharterYieldTargetLoadRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long collapseRepeatsCharterYieldTargetPaxRes = VTSCharterYieldTargetJob.collapseRepeatsCharterYieldTargetPax(new ArrayList<>(List.of(units * 5L + 6L, units * 8L + 38L, units * 1L + 9L)));
        score += collapseRepeatsCharterYieldTargetPaxRes;
        String wrapCharterYieldTargetHoldRes = VTSCharterYieldTargetAdapter.wrapCharterYieldTargetHold("LOUNGE", units * 4L + 21L);
        notes = notes + ("," + wrapCharterYieldTargetHoldRes);
        boolean isEligibleCharterYieldTargetRes = VTSCharterYieldTarget.isEligibleCharterYieldTarget(units * 2L + 21L, units * 8L + 22L, units * 1L + 15L);
        if (isEligibleCharterYieldTargetRes) score += 9L;
        long sampledSumCharterYieldTargetDeiceRes = VTSCharterYieldTargetJob.sampledSumCharterYieldTargetDeice(new ArrayList<>(List.of(units * 4L + 13L, units * 3L + 5L, units * 4L + 26L)));
        score += sampledSumCharterYieldTargetDeiceRes;
        long envelopeSumCharterYieldTargetGateRes = VTSCharterYieldTargetAdapter.envelopeSumCharterYieldTargetGate(new ArrayList<>(List.of(units * 5L + 11L, units * 1L + 12L, units * 1L + 7L, units * 7L + 22L, units * 3L + 2L)));
        score += envelopeSumCharterYieldTargetGateRes;
        String summaryCharterYieldTargetStandRes = VTSCharterYieldTargetMapper.summaryCharterYieldTargetStand(units * 3L + 29L, units * 1L + 38L);
        notes = notes + ("|" + summaryCharterYieldTargetStandRes);
        long compoundCharterYieldTargetPenaltyRes = VTSCharterYieldTarget.compoundCharterYieldTargetPenalty(units * 2L + 11L, units * 5L + 26L);
        score += compoundCharterYieldTargetPenaltyRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean withinLimitCharterYieldTargetRes = VTSCharterYieldTarget.withinLimitCharterYieldTarget((double) units * 1.03 + 29.1, (double) units * 3.76 + 25.3, (double) units * 3.96 + 23.0);
        if (withinLimitCharterYieldTargetRes) score += 5L;
        long luhnCharterYieldTargetReferenceRes = VTSCharterYieldTarget.luhnCharterYieldTargetReference(2995L);
        score += luhnCharterYieldTargetReferenceRes;
        long modularCharterYieldTargetKeyRes = VTSCharterYieldTarget.modularCharterYieldTargetKey(1684L);
        score += modularCharterYieldTargetKeyRes;
        String respondCharterYieldTargetUpgradeRes = VTSCharterYieldTargetHandler.respondCharterYieldTargetUpgrade("unknown", 2406L);
        notes = notes + (";" + respondCharterYieldTargetUpgradeRes);
        String viewCharterYieldTargetCabinRes = VTSCharterYieldTargetMapper.viewCharterYieldTargetCabin(units * 9L + 10L, units * 8L + 10L);
        notes = notes + ("/" + viewCharterYieldTargetCabinRes);
        long validateCharterYieldTargetSectorErrorsRes = VTSCharterYieldTargetValidator.validateCharterYieldTargetSectorErrors(units * 8L + 26L, units * 4L + 38L);
        score += validateCharterYieldTargetSectorErrorsRes;
        long spreadOfCharterYieldTargetBagRes = VTSCharterYieldTargetJob.spreadOfCharterYieldTargetBag(new ArrayList<>(List.of(units * 6L + 30L, units * 3L + 6L, units * 6L + 15L, units * 9L + 25L)));
        score += spreadOfCharterYieldTargetBagRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterYieldTargetDeiceRes = VTSCharterYieldTargetAdapter.encodeCharterYieldTargetDeice(units * 3L + 19L);
        notes = notes + (";" + encodeCharterYieldTargetDeiceRes);
        long escalateCharterYieldTargetRes = VTSCharterYieldTarget.escalateCharterYieldTarget(1032L, 911L);
        score += escalateCharterYieldTargetRes;
        long bucketCharterYieldTargetRes = VTSCharterYieldTarget.bucketCharterYieldTarget(1049L, 2843L);
        score += bucketCharterYieldTargetRes;
        boolean screenCharterYieldTargetUpgradeOkRes = VTSCharterYieldTargetValidator.screenCharterYieldTargetUpgradeOk(977L, 94L);
        if (screenCharterYieldTargetUpgradeOkRes) score += 9L;
        long checkCharterYieldTargetDispatchErrorsRes = VTSCharterYieldTargetValidator.checkCharterYieldTargetDispatchErrors(1591L, 1427L);
        score += checkCharterYieldTargetDispatchErrorsRes;
        long splitCharterYieldTargetCreditRes = VTSCharterYieldTarget.splitCharterYieldTargetCredit(units * 5L + 31L, units * 1L + 10L, units * 2L + 34L);
        score += splitCharterYieldTargetCreditRes;
        long validateCharterYieldTargetSlotMaskRes = VTSCharterYieldTargetValidator.validateCharterYieldTargetSlotMask(units * 1L + 34L, units * 4L + 17L);
        score += validateCharterYieldTargetSlotMaskRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeCharterYieldTargetFuelMemberRes = VTSCharterYieldTargetPolicy.routeCharterYieldTargetFuelMember(units * 3L + 33L, units * 2L + 17L, (units % 2L) == 0L);
        notes = notes + (";" + routeCharterYieldTargetFuelMemberRes);
        boolean isDueCharterYieldTargetUpgradeRes = VTSCharterYieldTargetSchedule.isDueCharterYieldTargetUpgrade(2533L, 204L, 850L);
        if (isDueCharterYieldTargetUpgradeRes) score += 7L;
        String gradeCharterYieldTargetStandLadderRes = VTSCharterYieldTargetPolicy.gradeCharterYieldTargetStandLadder(units * 7L + 17L, units * 6L + 18L);
        notes = notes + (";" + gradeCharterYieldTargetStandLadderRes);
        String negotiateCharterYieldTargetMileageRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetMileage(999L, "RAMP");
        notes = notes + ("|" + negotiateCharterYieldTargetMileageRes);
        String classifyCharterYieldTargetManifestScoreRes = VTSCharterYieldTargetPolicy.classifyCharterYieldTargetManifestScore(1569L, 1322L, 1430L);
        notes = notes + (";" + classifyCharterYieldTargetManifestScoreRes);
        String viewCharterYieldTargetFuelRes = VTSCharterYieldTargetMapper.viewCharterYieldTargetFuel(units * 9L + 38L, units * 8L + 4L);
        notes = notes + ("," + viewCharterYieldTargetFuelRes);
        String viewCharterYieldTargetRerouteRes = VTSCharterYieldTargetMapper.viewCharterYieldTargetReroute(units * 7L + 11L, units * 5L + 40L);
        notes = notes + ("," + viewCharterYieldTargetRerouteRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenCharterYieldTargetFuelNotesRes = VTSCharterYieldTargetValidator.screenCharterYieldTargetFuelNotes(989L, 1335L);
        notes = notes + ("," + screenCharterYieldTargetFuelNotesRes);
        String routeCharterYieldTargetMileageTreeRes = VTSCharterYieldTargetPolicy.routeCharterYieldTargetMileageTree(units * 4L + 5L, units * 8L + 7L, units * 4L + 12L);
        notes = notes + (";" + routeCharterYieldTargetMileageTreeRes);
        long spreadOfCharterYieldTargetDispatchUpgradeRes = VTSCharterYieldTargetJob.spreadOfCharterYieldTargetDispatchUpgrade(new ArrayList<>(List.of(units * 7L + 1L, units * 2L + 35L, units * 2L + 23L, units * 7L + 23L)));
        score += spreadOfCharterYieldTargetDispatchUpgradeRes;
        String absorbCharterYieldTargetHangarStrictRes = VTSCharterYieldTargetHandler.absorbCharterYieldTargetHangarStrict("freeze", 2774L, 28L);
        notes = notes + (";" + absorbCharterYieldTargetHangarStrictRes);
        String decideCharterYieldTargetCabinScoreRes = VTSCharterYieldTargetPolicy.decideCharterYieldTargetCabinScore(units * 5L + 38L, units * 5L + 22L, units * 8L + 6L);
        notes = notes + ("|" + decideCharterYieldTargetCabinScoreRes);
        String gaugeCharterYieldTargetFillRes = VTSCharterYieldTarget.gaugeCharterYieldTargetFill(units * 7L + 11L, units * 1L + 37L);
        notes = notes + (";" + gaugeCharterYieldTargetFillRes);
        String negotiateCharterYieldTargetTowRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetTow(499L, "KIOSK");
        notes = notes + ("," + negotiateCharterYieldTargetTowRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterYieldTargetLoadLadderRes = VTSCharterYieldTargetPolicy.classifyCharterYieldTargetLoadLadder(2904L, 2268L);
        notes = notes + (";" + classifyCharterYieldTargetLoadLadderRes);
        String respondCharterYieldTargetHangarRes = VTSCharterYieldTargetHandler.respondCharterYieldTargetHangar("unknown", units * 6L + 32L);
        notes = notes + ("|" + respondCharterYieldTargetHangarRes);
        String labelCharterYieldTargetBoardingRes = VTSCharterYieldTargetMapper.labelCharterYieldTargetBoarding(units * 1L + 6L, units * 8L + 17L);
        notes = notes + (";" + labelCharterYieldTargetBoardingRes);
        String slotForCharterYieldTargetRes = VTSCharterYieldTarget.slotForCharterYieldTarget(74L, 4L);
        notes = notes + (";" + slotForCharterYieldTargetRes);
        long missedRunsCharterYieldTargetTailRes = VTSCharterYieldTargetSchedule.missedRunsCharterYieldTargetTail(1775L, 1201L);
        score += missedRunsCharterYieldTargetTailRes;
        long smoothCharterYieldTargetDemandRes = VTSCharterYieldTarget.smoothCharterYieldTargetDemand(new ArrayList<>(List.of(39L, 74L, 58L, 51L, 59L)));
        score += smoothCharterYieldTargetDemandRes;
        long batchCountCharterYieldTargetBlockRes = VTSCharterYieldTargetJob.batchCountCharterYieldTargetBlock(new ArrayList<>(List.of(36L, 80L, 60L, 60L, 24L)), 2677L);
        score += batchCountCharterYieldTargetBlockRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        double crewDutyHoursCharterYieldTargetGateRes = VTSCharterYieldTargetCalc.crewDutyHoursCharterYieldTargetGate((double) units * 3.04 + 25.0, (double) units * 1.99 + 8.3, (double) units * 0.85 + 5.5);
        score += (long) crewDutyHoursCharterYieldTargetGateRes;
        long overflowCostCharterYieldTargetRes = VTSCharterYieldTarget.overflowCostCharterYieldTarget(1113L, 2082L);
        score += overflowCostCharterYieldTargetRes;
        long longestStreakCharterYieldTargetCargoRes = VTSCharterYieldTargetJob.longestStreakCharterYieldTargetCargo(new ArrayList<>(List.of(units * 6L + 36L, units * 8L + 13L, units * 4L + 12L, units * 5L + 32L)), units * 8L + 23L);
        score += longestStreakCharterYieldTargetCargoRes;
        long penaltyCharterYieldTargetDelayRes = VTSCharterYieldTarget.penaltyCharterYieldTargetDelay(2894L, 2543L);
        score += penaltyCharterYieldTargetDelayRes;
        long locateCharterYieldTargetTwinRes = VTSCharterYieldTarget.locateCharterYieldTargetTwin(new ArrayList<>(List.of(32L, 50L, 29L, 63L)), 578L, 2427L);
        score += locateCharterYieldTargetTwinRes;
        long missedRunsCharterYieldTargetPaxRes = VTSCharterYieldTargetSchedule.missedRunsCharterYieldTargetPax(units * 3L + 25L, units * 7L + 5L);
        score += missedRunsCharterYieldTargetPaxRes;
        long nextRunCharterYieldTargetLoadRes = VTSCharterYieldTargetSchedule.nextRunCharterYieldTargetLoad(units * 1L + 35L);
        score += nextRunCharterYieldTargetLoadRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long pointsLoadingCharterYieldTargetRes = VTSCharterYieldTarget.pointsLoadingCharterYieldTarget(2836L, 400L);
        score += pointsLoadingCharterYieldTargetRes;
        String negotiateCharterYieldTargetSlotRes = VTSCharterYieldTargetAdapter.negotiateCharterYieldTargetSlot(988L, "TOW");
        notes = notes + ("|" + negotiateCharterYieldTargetSlotRes);
        String decideCharterYieldTargetLoungeRes = VTSCharterYieldTargetPolicy.decideCharterYieldTargetLounge(500L, 992L, 1894L);
        notes = notes + ("," + decideCharterYieldTargetLoungeRes);
        boolean flagRepeatCharterYieldTargetRes = VTSCharterYieldTarget.flagRepeatCharterYieldTarget(new ArrayList<>(List.of(75L, 30L, 86L, 59L)), 218L, 567L);
        if (flagRepeatCharterYieldTargetRes) score += 6L;
        double reserveFuelKgCharterYieldTargetHangarRes = VTSCharterYieldTargetCalc.reserveFuelKgCharterYieldTargetHangar((double) units * 0.93 + 6.6, (double) units * 2.1 + 16.8, (double) units * 2.05 + 27.5);
        score += (long) reserveFuelKgCharterYieldTargetHangarRes;
        long sampledSumCharterYieldTargetPaxRes = VTSCharterYieldTargetJob.sampledSumCharterYieldTargetPax(new ArrayList<>(List.of(58L, 67L, 2L, 64L)));
        score += sampledSumCharterYieldTargetPaxRes;
        boolean checkCharterYieldTargetBlockOkRes = VTSCharterYieldTargetValidator.checkCharterYieldTargetBlockOk(252L, 655L);
        if (checkCharterYieldTargetBlockOkRes) score += 9L;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterYieldTargetRampRes = VTSCharterYieldTargetAdapter.envelopeSumCharterYieldTargetRamp(new ArrayList<>(List.of(units * 5L + 40L, units * 5L + 24L, units * 3L + 20L, units * 5L + 21L)));
        score += envelopeSumCharterYieldTargetRampRes;
        long trimmedAverageCharterYieldTargetRes = VTSCharterYieldTarget.trimmedAverageCharterYieldTarget(new ArrayList<>(List.of(32L, 16L, 71L)), new ArrayList<>(List.of(28L, 24L, 39L, 40L)));
        score += trimmedAverageCharterYieldTargetRes;
        long absorbCharterYieldTargetMileageWeightRes = VTSCharterYieldTargetHandler.absorbCharterYieldTargetMileageWeight("dispatch", units * 8L + 6L, units * 2L + 18L);
        score += absorbCharterYieldTargetMileageWeightRes;
        long priceCharterYieldTargetMealRatioRes = VTSCharterYieldTarget.priceCharterYieldTargetMealRatio(2225L);
        score += priceCharterYieldTargetMealRatioRes;
        double bagExcessFeeCharterYieldTargetRerouteRes = VTSCharterYieldTargetCalc.bagExcessFeeCharterYieldTargetReroute((double) units * 1.77 + 11.4, (double) units * 0.94 + 7.5, (double) units * 2.6 + 26.9, (double) units * 1.64 + 20.8);
        score += (long) bagExcessFeeCharterYieldTargetRerouteRes;
        long steppedPenaltyCharterYieldTargetRes = VTSCharterYieldTarget.steppedPenaltyCharterYieldTarget(units * 1L + 32L, units * 6L + 26L);
        score += steppedPenaltyCharterYieldTargetRes;
        long staggerCharterYieldTargetRes = VTSCharterYieldTarget.staggerCharterYieldTarget(2131L, 38L, 514L);
        score += staggerCharterYieldTargetRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String stateOfServiceCharterYieldTargetRes = VTSCharterYieldTarget.stateOfServiceCharterYieldTarget(1700L, 1538L);
        notes = notes + ("/" + stateOfServiceCharterYieldTargetRes);
        long weighCharterYieldTargetAgingRes = VTSCharterYieldTarget.weighCharterYieldTargetAging(2316L, 1930L);
        score += weighCharterYieldTargetAgingRes;
        long nearestCharterYieldTargetPointRes = VTSCharterYieldTarget.nearestCharterYieldTargetPoint(226L, new ArrayList<>(List.of(59L, 21L, 70L)));
        score += nearestCharterYieldTargetPointRes;
        String labelCharterYieldTargetCargoRes = VTSCharterYieldTargetMapper.labelCharterYieldTargetCargo(units * 8L + 14L, units * 1L + 22L);
        notes = notes + ("/" + labelCharterYieldTargetCargoRes);
        double crewDutyHoursCharterYieldTargetPushbackRes = VTSCharterYieldTargetCalc.crewDutyHoursCharterYieldTargetPushback((double) units * 1.93 + 18.9, (double) units * 1.66 + 4.5, (double) units * 2.21 + 6.6);
        score += (long) crewDutyHoursCharterYieldTargetPushbackRes;
        String trailCharterYieldTargetBlockRes = VTSCharterYieldTargetAuditHook.trailCharterYieldTargetBlock(caseId + "-d", caseId + "-a", units * 8L + 30L, units * 5L + 5L);
        notes = notes + ("," + trailCharterYieldTargetBlockRes);
        long collapseRepeatsCharterYieldTargetSlottingRes = VTSCharterYieldTargetJob.collapseRepeatsCharterYieldTargetSlotting(new ArrayList<>(List.of(62L, 68L, 51L)));
        score += collapseRepeatsCharterYieldTargetSlottingRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long runningBalanceCharterYieldTargetPalletRes = VTSCharterYieldTargetJob.runningBalanceCharterYieldTargetPallet(new ArrayList<>(List.of(42L, 78L, 65L)), 333L);
        score += runningBalanceCharterYieldTargetPalletRes;
        String routeCharterYieldTargetCouponMemberRes = VTSCharterYieldTargetPolicy.routeCharterYieldTargetCouponMember(746L, 2323L, true);
        notes = notes + ("|" + routeCharterYieldTargetCouponMemberRes);
        double crewDutyHoursCharterYieldTargetCouponRes = VTSCharterYieldTargetCalc.crewDutyHoursCharterYieldTargetCoupon((double) units * 1.18 + 10.9, (double) units * 1.89 + 11.8, (double) units * 1.19 + 19.9);
        score += (long) crewDutyHoursCharterYieldTargetCouponRes;
        long discountCharterYieldTargetRes = VTSCharterYieldTarget.discountCharterYieldTarget(units * 7L + 21L, units * 3L + 25L, (units % 2L) == 1L);
        score += discountCharterYieldTargetRes;
        String gradeCharterYieldTargetHangarRes = VTSCharterYieldTargetPolicy.gradeCharterYieldTargetHangar(2670L, 475L, 1029L);
        notes = notes + (";" + gradeCharterYieldTargetHangarRes);
        long absorbCharterYieldTargetCabinWeightRes = VTSCharterYieldTargetHandler.absorbCharterYieldTargetCabinWeight("monitor", 2410L, 266L);
        score += absorbCharterYieldTargetCabinWeightRes;
        double bagExcessFeeCharterYieldTargetKioskRes = VTSCharterYieldTargetCalc.bagExcessFeeCharterYieldTargetKiosk((double) units * 2.68 + 19.6, (double) units * 3.41 + 5.1, (double) units * 0.54 + 18.5, (double) units * 2.99 + 29.1);
        score += (long) bagExcessFeeCharterYieldTargetKioskRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterYieldTarget review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        long trendCharterYieldTargetOutlookRes = VTSCharterYieldTarget.trendCharterYieldTargetOutlook(new ArrayList<>(List.of(60L, 4L, 88L, 2L)), 1598L);
        score += trendCharterYieldTargetOutlookRes;
        String digestCharterYieldTargetDispatchRes = VTSCharterYieldTargetMapper.digestCharterYieldTargetDispatch(units * 9L + 39L, units * 8L + 40L);
        notes = notes + ("|" + digestCharterYieldTargetDispatchRes);
        String summaryCharterYieldTargetMileageRes = VTSCharterYieldTargetMapper.summaryCharterYieldTargetMileage(units * 4L + 40L, units * 8L + 31L);
        notes = notes + ("/" + summaryCharterYieldTargetMileageRes);
        long longestStreakCharterYieldTargetMealRes = VTSCharterYieldTargetJob.longestStreakCharterYieldTargetMeal(new ArrayList<>(List.of(units * 1L + 13L, units * 1L + 7L, units * 7L + 20L)), units * 3L + 25L);
        score += longestStreakCharterYieldTargetMealRes;
        long sampledSumCharterYieldTargetRampRes = VTSCharterYieldTargetJob.sampledSumCharterYieldTargetRamp(new ArrayList<>(List.of(units * 1L + 1L, units * 6L + 6L, units * 9L + 40L)));
        score += sampledSumCharterYieldTargetRampRes;
        String viewCharterYieldTargetSectorRes = VTSCharterYieldTargetMapper.viewCharterYieldTargetSector(units * 3L + 12L, units * 8L + 17L);
        notes = notes + ("/" + viewCharterYieldTargetSectorRes);
        long handleCharterYieldTargetRampWeightRes = VTSCharterYieldTargetHandler.handleCharterYieldTargetRampWeight("galley", 916L, 1899L);
        score += handleCharterYieldTargetRampWeightRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterYieldTarget(String caseId, long units) {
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
