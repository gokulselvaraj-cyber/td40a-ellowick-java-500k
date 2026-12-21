package com.vantersea.ticketingcharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterETicket: runs every rule and layer of the entity in steps. */
public final class VTSCharterETicketReview {
    private VTSCharterETicketReview() {}

    // CharterETicket review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterETicketDispatchRes = VTSCharterETicketCalc.takeoffMassKgCharterETicketDispatch((double) units * 1.81 + 10.4, (double) units * 3.96 + 7.8, (double) units * 2.72 + 7.5, (double) units * 1.02 + 13.2);
        score += (long) takeoffMassKgCharterETicketDispatchRes;
        long windowCharterETicketMeanRes = VTSCharterETicket.windowCharterETicketMean(new ArrayList<>(List.of(units * 1L + 17L, units * 8L + 14L, units * 6L + 16L, units * 2L + 14L)), units * 9L + 5L);
        score += windowCharterETicketMeanRes;
        double yieldPerMileCharterETicketMileageRes = VTSCharterETicketCalc.yieldPerMileCharterETicketMileage((double) units * 3.61 + 9.4, (double) units * 3.92 + 17.3);
        score += (long) yieldPerMileCharterETicketMileageRes;
        long decodeCharterETicketMealRes = VTSCharterETicketAdapter.decodeCharterETicketMeal("WEATHER");
        score += decodeCharterETicketMealRes;
        String decideCharterETicketBeltRes = VTSCharterETicketPolicy.decideCharterETicketBelt(2438L, 2389L, 1280L);
        notes = notes + (";" + decideCharterETicketBeltRes);
        String snapshotCharterETicketDispatchRes = VTSCharterETicketMapper.snapshotCharterETicketDispatch(units * 5L + 33L, "A1");
        notes = notes + (";" + snapshotCharterETicketDispatchRes);
        long receiveCharterETicketDispatchWeightRes = VTSCharterETicketHandler.receiveCharterETicketDispatchWeight("board", 2916L, 1737L);
        score += receiveCharterETicketDispatchWeightRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterETicketRerouteMemberRes = VTSCharterETicketPolicy.rateCharterETicketRerouteMember(2373L, 2701L, true);
        notes = notes + ("|" + rateCharterETicketRerouteMemberRes);
        String respondCharterETicketPushbackRes = VTSCharterETicketHandler.respondCharterETicketPushback("checkin", units * 7L + 20L);
        notes = notes + ("," + respondCharterETicketPushbackRes);
        long runningBalanceCharterETicketManifestRes = VTSCharterETicketJob.runningBalanceCharterETicketManifest(new ArrayList<>(List.of(12L, 58L, 65L, 28L, 41L)), 2053L);
        score += runningBalanceCharterETicketManifestRes;
        long approvalForCharterETicketRes = VTSCharterETicket.approvalForCharterETicket(units * 1L + 35L, units * 3L + 3L);
        score += approvalForCharterETicketRes;
        String rateCharterETicketMealMemberRes = VTSCharterETicketPolicy.rateCharterETicketMealMember(units * 5L + 25L, units * 6L + 24L, (units % 2L) == 0L);
        notes = notes + ("/" + rateCharterETicketMealMemberRes);
        String stampCharterETicketHangarRes = VTSCharterETicketAuditHook.stampCharterETicketHangar(caseId + "-b", caseId + "-b", units * 7L + 12L, units * 3L + 27L);
        notes = notes + ("," + stampCharterETicketHangarRes);
        long screenCharterETicketRadarMaskRes = VTSCharterETicketValidator.screenCharterETicketRadarMask(2307L, 2101L);
        score += screenCharterETicketRadarMaskRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String inspectCharterETicketTurnVerdictRes = VTSCharterETicketValidator.inspectCharterETicketTurnVerdict(units * 4L + 21L, units * 1L + 38L);
        notes = notes + ("|" + inspectCharterETicketTurnVerdictRes);
        boolean validateCharterETicketUpliftOkRes = VTSCharterETicketValidator.validateCharterETicketUpliftOk(units * 4L + 40L, units * 2L + 26L);
        if (validateCharterETicketUpliftOkRes) score += 4L;
        long bucketCharterETicketRes = VTSCharterETicket.bucketCharterETicket(units * 8L + 5L, units * 5L + 35L);
        score += bucketCharterETicketRes;
        long collapseRepeatsCharterETicketRampRes = VTSCharterETicketJob.collapseRepeatsCharterETicketRamp(new ArrayList<>(List.of(units * 3L + 31L, units * 8L + 38L, units * 4L + 7L)));
        score += collapseRepeatsCharterETicketRampRes;
        double loadFactorPctCharterETicketGalleyRes = VTSCharterETicketCalc.loadFactorPctCharterETicketGalley((double) units * 2.9 + 7.4, (double) units * 3.92 + 17.6);
        score += (long) loadFactorPctCharterETicketGalleyRes;
        List<Long> allocateCharterETicketRes = VTSCharterETicket.allocateCharterETicket(917L, new ArrayList<>(List.of(82L, 82L, 9L, 26L, 89L)));
        score += allocateCharterETicketRes.size();
        String routeCharterETicketCouponMemberRes = VTSCharterETicketPolicy.routeCharterETicketCouponMember(units * 9L + 6L, units * 7L + 12L, (units % 2L) == 0L);
        notes = notes + ("|" + routeCharterETicketCouponMemberRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterETicketApronRes = VTSCharterETicketAdapter.wrapCharterETicketApron("SLOTTING", units * 7L + 36L);
        notes = notes + (";" + wrapCharterETicketApronRes);
        long locateCharterETicketTwinRes = VTSCharterETicket.locateCharterETicketTwin(new ArrayList<>(List.of(units * 1L + 5L, units * 7L + 29L, units * 2L + 12L, units * 1L + 9L)), units * 1L + 19L, units * 2L + 31L);
        score += locateCharterETicketTwinRes;
        long runningBalanceCharterETicketStandRes = VTSCharterETicketJob.runningBalanceCharterETicketStand(new ArrayList<>(List.of(61L, 19L, 31L)), 925L);
        score += runningBalanceCharterETicketStandRes;
        String auditCharterETicketBeltRes = VTSCharterETicketAuditHook.auditCharterETicketBelt("desk", "batch", 2500L, 2458L);
        notes = notes + ("/" + auditCharterETicketBeltRes);
        long missedRunsCharterETicketBlockRes = VTSCharterETicketSchedule.missedRunsCharterETicketBlock(units * 2L + 9L, units * 5L + 4L);
        score += missedRunsCharterETicketBlockRes;
        long scoreCharterETicketRes = VTSCharterETicket.scoreCharterETicket(units * 5L + 18L, units * 5L + 2L, units * 1L + 33L, (units % 2L) == 1L);
        score += scoreCharterETicketRes;
        String vetCharterETicketMealNotesRes = VTSCharterETicketValidator.vetCharterETicketMealNotes(677L, 753L);
        notes = notes + ("," + vetCharterETicketMealNotesRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterETicketConnectRes = VTSCharterETicketMapper.digestCharterETicketConnect(units * 7L + 6L, "");
        notes = notes + ("/" + digestCharterETicketConnectRes);
        String settledStateCharterETicketRes = VTSCharterETicket.settledStateCharterETicket(new ArrayList<>(List.of(units * 3L + 19L, units * 9L + 20L, units * 8L + 37L, units * 5L + 16L)));
        notes = notes + (";" + settledStateCharterETicketRes);
        long discountCharterETicketRes = VTSCharterETicket.discountCharterETicket(units * 7L + 13L, units * 9L + 27L, (units % 2L) == 1L);
        score += discountCharterETicketRes;
        long grantCharterETicketWithinRes = VTSCharterETicket.grantCharterETicketWithin(units * 7L + 4L, units * 5L + 21L, units * 8L + 39L);
        score += grantCharterETicketWithinRes;
        String exportCharterETicketBlockRes = VTSCharterETicketMapper.exportCharterETicketBlock("", (units % 2L) == 0L);
        notes = notes + ("/" + exportCharterETicketBlockRes);
        long checkCharterETicketGalleyErrorsRes = VTSCharterETicketValidator.checkCharterETicketGalleyErrors(472L, 1248L);
        score += checkCharterETicketGalleyErrorsRes;
        long missedRunsCharterETicketLoadRes = VTSCharterETicketSchedule.missedRunsCharterETicketLoad(units * 6L + 15L, units * 2L + 2L);
        score += missedRunsCharterETicketLoadRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long decodeCharterETicketHangarRes = VTSCharterETicketAdapter.decodeCharterETicketHangar("COUPON");
        score += decodeCharterETicketHangarRes;
        long spreadOfCharterETicketLoungeRes = VTSCharterETicketJob.spreadOfCharterETicketLounge(new ArrayList<>(List.of(units * 3L + 30L, units * 2L + 33L, units * 1L + 9L, units * 5L + 30L)));
        score += spreadOfCharterETicketLoungeRes;
        long weighCharterETicketPriorityRes = VTSCharterETicket.weighCharterETicketPriority(2765L, 1402L, 2557L, true);
        score += weighCharterETicketPriorityRes;
        String encodeCharterETicketCrewRes = VTSCharterETicketAdapter.encodeCharterETicketCrew(units * 7L + 3L);
        notes = notes + ("," + encodeCharterETicketCrewRes);
        long envelopeSumCharterETicketRerouteRes = VTSCharterETicketAdapter.envelopeSumCharterETicketReroute(new ArrayList<>(List.of(units * 9L + 19L, units * 5L + 5L, units * 7L + 38L, units * 7L + 24L, units * 3L + 22L)));
        score += envelopeSumCharterETicketRerouteRes;
        boolean checkCharterETicketUpgradeRes = VTSCharterETicketValidator.checkCharterETicketUpgrade(501L, 2061L);
        if (checkCharterETicketUpgradeRes) score += 1L;
        long sampledSumCharterETicketUpliftRes = VTSCharterETicketJob.sampledSumCharterETicketUplift(new ArrayList<>(List.of(units * 8L + 13L, units * 9L + 7L, units * 6L + 28L, units * 4L + 23L, units * 7L + 28L)));
        score += sampledSumCharterETicketUpliftRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterETicketTurnErrorsRes = VTSCharterETicketValidator.inspectCharterETicketTurnErrors(units * 2L + 27L, units * 5L + 32L);
        score += inspectCharterETicketTurnErrorsRes;
        String vetCharterETicketDispatchNotesRes = VTSCharterETicketValidator.vetCharterETicketDispatchNotes(units * 1L + 38L, units * 4L + 5L);
        notes = notes + ("," + vetCharterETicketDispatchNotesRes);
        double delayCompensationCharterETicketUpgradeRes = VTSCharterETicketCalc.delayCompensationCharterETicketUpgrade((double) units * 2.11 + 19.0, (double) units * 2.07 + 19.0, (double) units * 1.45 + 8.7, (double) units * 1.08 + 14.0, (double) units * 1.45 + 5.8);
        score += (long) delayCompensationCharterETicketUpgradeRes;
        List<Long> chunkByLoadCharterETicketConnectRes = VTSCharterETicketJob.chunkByLoadCharterETicketConnect(new ArrayList<>(List.of(units * 9L + 26L, units * 6L + 26L, units * 4L + 39L, units * 1L + 19L, units * 7L + 24L)), units * 7L + 17L);
        score += chunkByLoadCharterETicketConnectRes.size();
        String rateCharterETicketPaxLadderRes = VTSCharterETicketPolicy.rateCharterETicketPaxLadder(704L, 1377L);
        notes = notes + ("," + rateCharterETicketPaxLadderRes);
        long missedRunsCharterETicketRampRes = VTSCharterETicketSchedule.missedRunsCharterETicketRamp(units * 9L + 31L, units * 2L + 22L);
        score += missedRunsCharterETicketRampRes;
        double takeoffMassKgCharterETicketFuelRes = VTSCharterETicketCalc.takeoffMassKgCharterETicketFuel((double) units * 2.01 + 15.8, (double) units * 1.06 + 4.4, (double) units * 1.59 + 22.7, (double) units * 0.65 + 23.4);
        score += (long) takeoffMassKgCharterETicketFuelRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterETicketCabinLadderRes = VTSCharterETicketPolicy.decideCharterETicketCabinLadder(units * 1L + 13L, units * 5L + 12L);
        notes = notes + ("/" + decideCharterETicketCabinLadderRes);
        boolean inspectCharterETicketTowOkRes = VTSCharterETicketValidator.inspectCharterETicketTowOk(units * 5L + 17L, units * 1L + 38L);
        if (inspectCharterETicketTowOkRes) score += 5L;
        long batchCountCharterETicketHoldRes = VTSCharterETicketJob.batchCountCharterETicketHold(new ArrayList<>(List.of(26L, 1L, 22L)), 203L);
        score += batchCountCharterETicketHoldRes;
        long respondCharterETicketGateAmountRes = VTSCharterETicketHandler.respondCharterETicketGateAmount("board", units * 5L + 9L, units * 3L + 40L);
        score += respondCharterETicketGateAmountRes;
        boolean withinLimitCharterETicketRes = VTSCharterETicket.withinLimitCharterETicket((double) units * 3.7 + 10.2, (double) units * 2.43 + 13.1, (double) units * 3.69 + 21.6);
        if (withinLimitCharterETicketRes) score += 6L;
        String gradeCharterETicketBlockTreeRes = VTSCharterETicketPolicy.gradeCharterETicketBlockTree(units * 2L + 14L, units * 9L + 26L, units * 7L + 3L);
        notes = notes + (";" + gradeCharterETicketBlockTreeRes);
        double delayCompensationCharterETicketFuelRes = VTSCharterETicketCalc.delayCompensationCharterETicketFuel((double) units * 2.39 + 6.3, (double) units * 1.84 + 3.6, (double) units * 3.55 + 22.3, (double) units * 2.34 + 1.6, (double) units * 3.33 + 16.5);
        score += (long) delayCompensationCharterETicketFuelRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedCharterETicketRes = VTSCharterETicket.stepsPassedCharterETicket(1738L, new ArrayList<>(List.of(10L, 55L, 51L)));
        score += stepsPassedCharterETicketRes;
        String decideCharterETicketRadarLadderRes = VTSCharterETicketPolicy.decideCharterETicketRadarLadder(2215L, 1737L);
        notes = notes + (";" + decideCharterETicketRadarLadderRes);
        long splitCharterETicketChargeRes = VTSCharterETicket.splitCharterETicketCharge(units * 9L + 32L, units * 6L + 24L, units * 8L + 21L);
        score += splitCharterETicketChargeRes;
        double turnBufferMinCharterETicketMileageRes = VTSCharterETicketCalc.turnBufferMinCharterETicketMileage((double) units * 1.33 + 20.8, (double) units * 2.32 + 11.9, (double) units * 1.19 + 23.9, (double) units * 1.48 + 3.6);
        score += (long) turnBufferMinCharterETicketMileageRes;
        long modularCharterETicketKeyRes = VTSCharterETicket.modularCharterETicketKey(2661L);
        score += modularCharterETicketKeyRes;
        String validateCharterETicketFuelNotesRes = VTSCharterETicketValidator.validateCharterETicketFuelNotes(units * 5L + 10L, units * 3L + 11L);
        notes = notes + ("," + validateCharterETicketFuelNotesRes);
        long headroomCharterETicketRes = VTSCharterETicket.headroomCharterETicket(units * 6L + 35L, units * 2L + 40L);
        score += headroomCharterETicketRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterETicketGateLadderRes = VTSCharterETicketPolicy.decideCharterETicketGateLadder(2149L, 2241L);
        notes = notes + ("|" + decideCharterETicketGateLadderRes);
        String viewCharterETicketFareRes = VTSCharterETicketMapper.viewCharterETicketFare(units * 5L + 15L, "B2");
        notes = notes + ("|" + viewCharterETicketFareRes);
        long nextOpenDayCharterETicketUpliftRes = VTSCharterETicketSchedule.nextOpenDayCharterETicketUplift(1202L, new ArrayList<>(List.of(42L, 77L, 59L, 44L, 72L)));
        score += nextOpenDayCharterETicketUpliftRes;
        long vetCharterETicketLoadErrorsRes = VTSCharterETicketValidator.vetCharterETicketLoadErrors(234L, 2220L);
        score += vetCharterETicketLoadErrorsRes;
        long delayCharterETicketRetryRes = VTSCharterETicket.delayCharterETicketRetry(2675L, 1291L, 2465L);
        score += delayCharterETicketRetryRes;
        long receiveCharterETicketCrewWeightRes = VTSCharterETicketHandler.receiveCharterETicketCrewWeight("void", units * 9L + 7L, units * 2L + 19L);
        score += receiveCharterETicketCrewWeightRes;
        long envelopeSumCharterETicketLoadRes = VTSCharterETicketAdapter.envelopeSumCharterETicketLoad(new ArrayList<>(List.of(23L, 44L, 52L, 56L, 66L)));
        score += envelopeSumCharterETicketLoadRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String encodeCharterETicketManifestRes = VTSCharterETicketAdapter.encodeCharterETicketManifest(2266L);
        notes = notes + ("|" + encodeCharterETicketManifestRes);
        boolean reactCharterETicketMealAcceptsRes = VTSCharterETicketHandler.reactCharterETicketMealAccepts("board", units * 5L + 7L, units * 8L + 17L);
        if (reactCharterETicketMealAcceptsRes) score += 4L;
        String rateCharterETicketTowRes = VTSCharterETicketPolicy.rateCharterETicketTow(805L, 852L, 2836L);
        notes = notes + (";" + rateCharterETicketTowRes);
        long collapseRepeatsCharterETicketDispatchRes = VTSCharterETicketJob.collapseRepeatsCharterETicketDispatch(new ArrayList<>(List.of(59L, 49L, 13L, 57L)));
        score += collapseRepeatsCharterETicketDispatchRes;
        boolean isDueCharterETicketApronRes = VTSCharterETicketSchedule.isDueCharterETicketApron(794L, 1435L, 2678L);
        if (isDueCharterETicketApronRes) score += 6L;
        String labelCharterETicketKioskRes = VTSCharterETicketMapper.labelCharterETicketKiosk((units % 2L) == 0L, "");
        notes = notes + (";" + labelCharterETicketKioskRes);
        long unmatchedCharterETicketRes = VTSCharterETicket.unmatchedCharterETicket(new ArrayList<>(List.of(units * 2L + 12L, units * 8L + 14L, units * 7L + 33L, units * 8L + 4L)), new ArrayList<>(List.of(units * 5L + 1L, units * 4L + 6L, units * 7L + 30L, units * 9L + 1L)), units * 8L + 21L);
        score += unmatchedCharterETicketRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterETicketMileageRes = VTSCharterETicketJob.chunkByLoadCharterETicketMileage(new ArrayList<>(List.of(units * 2L + 24L, units * 2L + 15L, units * 7L + 28L, units * 1L + 34L)), units * 5L + 14L);
        score += chunkByLoadCharterETicketMileageRes.size();
        String digestCharterETicketWeatherRes = VTSCharterETicketMapper.digestCharterETicketWeather("B2", (units % 2L) == 1L, units * 3L + 22L);
        notes = notes + ("," + digestCharterETicketWeatherRes);
        String viewCharterETicketHoldRes = VTSCharterETicketMapper.viewCharterETicketHold((units % 2L) == 0L, "");
        notes = notes + (";" + viewCharterETicketHoldRes);
        long routeApprovalCharterETicketRes = VTSCharterETicket.routeApprovalCharterETicket(units * 8L + 23L, units * 9L + 40L);
        score += routeApprovalCharterETicketRes;
        boolean isDuplicateCharterETicketRes = VTSCharterETicket.isDuplicateCharterETicket(new ArrayList<>(List.of(15L, 29L, 51L, 41L)), 662L, 2988L);
        if (isDuplicateCharterETicketRes) score += 8L;
        boolean isDueCharterETicketCargoRes = VTSCharterETicketSchedule.isDueCharterETicketCargo(units * 2L + 7L, units * 8L + 19L, units * 8L + 26L);
        if (isDueCharterETicketCargoRes) score += 8L;
        long forecastCharterETicketRecentRes = VTSCharterETicket.forecastCharterETicketRecent(new ArrayList<>(List.of(23L, 16L, 24L, 70L, 33L)));
        score += forecastCharterETicketRecentRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterETicketHangarRes = VTSCharterETicketJob.excessCharterETicketHangar(new ArrayList<>(List.of(62L, 41L, 60L, 79L, 68L)), 546L);
        score += excessCharterETicketHangarRes;
        long spreadOfCharterETicketCargoRes = VTSCharterETicketJob.spreadOfCharterETicketCargo(new ArrayList<>(List.of(units * 1L + 11L, units * 5L + 33L, units * 7L + 10L, units * 9L + 32L, units * 1L + 39L)));
        score += spreadOfCharterETicketCargoRes;
        String judgeCharterETicketMileageRes = VTSCharterETicketPolicy.judgeCharterETicketMileage(1091L, 1164L, 1114L);
        notes = notes + (";" + judgeCharterETicketMileageRes);
        boolean receiveCharterETicketPalletAcceptsFareRes = VTSCharterETicketHandler.receiveCharterETicketPalletAcceptsFare("checkin", units * 3L + 15L, units * 3L + 25L);
        if (receiveCharterETicketPalletAcceptsFareRes) score += 2L;
        double takeoffMassKgCharterETicketStandRes = VTSCharterETicketCalc.takeoffMassKgCharterETicketStand((double) units * 2.09 + 5.1, (double) units * 2.02 + 17.1, (double) units * 2.62 + 21.3, (double) units * 1.27 + 8.8);
        score += (long) takeoffMassKgCharterETicketStandRes;
        double bagExcessFeeCharterETicketSlottingRes = VTSCharterETicketCalc.bagExcessFeeCharterETicketSlotting((double) units * 0.76 + 15.4, (double) units * 2.57 + 20.3, (double) units * 2.06 + 11.3, (double) units * 2.35 + 25.9);
        score += (long) bagExcessFeeCharterETicketSlottingRes;
        long apportionCharterETicketRes = VTSCharterETicket.apportionCharterETicket(1368L, 699L, 1884L);
        score += apportionCharterETicketRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterETicketStandRes = VTSCharterETicketCalc.ancillaryShareCharterETicketStand((double) units * 3.88 + 20.2, (double) units * 2.44 + 1.2);
        score += (long) ancillaryShareCharterETicketStandRes;
        long fairShareCharterETicketRes = VTSCharterETicket.fairShareCharterETicket(110L, 2680L);
        score += fairShareCharterETicketRes;
        List<Long> rationCharterETicketRes = VTSCharterETicket.rationCharterETicket(new ArrayList<>(List.of(22L, 88L, 16L)), 1700L);
        score += rationCharterETicketRes.size();
        double ancillaryShareCharterETicketRadarRes = VTSCharterETicketCalc.ancillaryShareCharterETicketRadar((double) units * 2.92 + 27.5, (double) units * 0.77 + 21.2);
        score += (long) ancillaryShareCharterETicketRadarRes;
        double reserveFuelKgCharterETicketBlockRes = VTSCharterETicketCalc.reserveFuelKgCharterETicketBlock((double) units * 0.58 + 23.2, (double) units * 1.33 + 11.0, (double) units * 2.63 + 6.5);
        score += (long) reserveFuelKgCharterETicketBlockRes;
        String encodeCharterETicketUpliftRes = VTSCharterETicketAdapter.encodeCharterETicketUplift(units * 1L + 1L);
        notes = notes + ("/" + encodeCharterETicketUpliftRes);
        long absorbCharterETicketSlottingAmountRes = VTSCharterETicketHandler.absorbCharterETicketSlottingAmount("void", units * 9L + 38L, units * 4L + 36L);
        score += absorbCharterETicketSlottingAmountRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCharterETicketRerouteRes = VTSCharterETicketAuditHook.severityCharterETicketReroute("desk", 848L, 1706L);
        notes = notes + ("/" + severityCharterETicketRerouteRes);
        List<Long> apportionCharterETicketLinesRes = VTSCharterETicket.apportionCharterETicketLines(1118L, new ArrayList<>(List.of(3L, 12L, 57L, 37L)));
        score += apportionCharterETicketLinesRes.size();
        long checkCharterETicketTurnMaskRes = VTSCharterETicketValidator.checkCharterETicketTurnMask(units * 8L + 23L, units * 9L + 3L);
        score += checkCharterETicketTurnMaskRes;
        long collapseRepeatsCharterETicketStandRes = VTSCharterETicketJob.collapseRepeatsCharterETicketStand(new ArrayList<>(List.of(units * 1L + 4L, units * 3L + 8L, units * 8L + 3L)));
        score += collapseRepeatsCharterETicketStandRes;
        long cappedAverageCharterETicketRes = VTSCharterETicket.cappedAverageCharterETicket(new ArrayList<>(List.of(40L, 85L, 14L)), new ArrayList<>(List.of(17L, 42L, 73L)));
        score += cappedAverageCharterETicketRes;
        long decodeCharterETicketDispatchRes = VTSCharterETicketAdapter.decodeCharterETicketDispatch("DISPATCH");
        score += decodeCharterETicketDispatchRes;
        String encodeCharterETicketApronRes = VTSCharterETicketAdapter.encodeCharterETicketApron(1864L);
        notes = notes + (";" + encodeCharterETicketApronRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCharterETicketPalletAcceptsRes = VTSCharterETicketHandler.receiveCharterETicketPalletAccepts("void", 862L, 633L);
        if (receiveCharterETicketPalletAcceptsRes) score += 2L;
        boolean isDueCharterETicketMealRes = VTSCharterETicketSchedule.isDueCharterETicketMeal(2606L, 2181L, 1801L);
        if (isDueCharterETicketMealRes) score += 2L;
        long missedRunsCharterETicketFuelRes = VTSCharterETicketSchedule.missedRunsCharterETicketFuel(units * 9L + 16L, units * 6L + 26L);
        score += missedRunsCharterETicketFuelRes;
        String checkCharterETicketSlotNotesRes = VTSCharterETicketValidator.checkCharterETicketSlotNotes(789L, 231L);
        notes = notes + (";" + checkCharterETicketSlotNotesRes);
        long steppedPenaltyCharterETicketRes = VTSCharterETicket.steppedPenaltyCharterETicket(units * 2L + 1L, units * 9L + 22L);
        score += steppedPenaltyCharterETicketRes;
        long luhnCharterETicketReferenceRes = VTSCharterETicket.luhnCharterETicketReference(1378L);
        score += luhnCharterETicketReferenceRes;
        long roundedPriceCharterETicketRes = VTSCharterETicket.roundedPriceCharterETicket(773L, 2474L, true);
        score += roundedPriceCharterETicketRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterETicketDispatchRes = VTSCharterETicketAuditHook.stampCharterETicketDispatch(caseId + "-b", caseId + "-c", units * 2L + 34L, units * 4L + 34L);
        notes = notes + ("/" + stampCharterETicketDispatchRes);
        long checkDigitCharterETicketRes = VTSCharterETicket.checkDigitCharterETicket(2304L);
        score += checkDigitCharterETicketRes;
        String screenCharterETicketCargoVerdictRes = VTSCharterETicketValidator.screenCharterETicketCargoVerdict(units * 7L + 39L, units * 6L + 34L);
        notes = notes + (";" + screenCharterETicketCargoVerdictRes);
        String judgeCharterETicketTaxiTreeRes = VTSCharterETicketPolicy.judgeCharterETicketTaxiTree(900L, 575L, 1780L);
        notes = notes + (";" + judgeCharterETicketTaxiTreeRes);
        double tripFuelKgCharterETicketBlockRes = VTSCharterETicketCalc.tripFuelKgCharterETicketBlock((double) units * 1.94 + 21.3, (double) units * 0.8 + 5.0, (double) units * 2.63 + 15.5, (double) units * 3.79 + 25.9);
        score += (long) tripFuelKgCharterETicketBlockRes;
        String checkCharterETicketDispatchNotesRes = VTSCharterETicketValidator.checkCharterETicketDispatchNotes(units * 2L + 1L, units * 8L + 23L);
        notes = notes + ("/" + checkCharterETicketDispatchNotesRes);
        String decideCharterETicketGalleyScoreRes = VTSCharterETicketPolicy.decideCharterETicketGalleyScore(units * 2L + 34L, units * 7L + 30L, units * 3L + 19L);
        notes = notes + (";" + decideCharterETicketGalleyScoreRes);
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCharterETicketRes = VTSCharterETicket.ageCharterETicket(units * 2L + 18L, units * 6L + 28L);
        score += ageCharterETicketRes;
        long steadyBandCharterETicketRes = VTSCharterETicket.steadyBandCharterETicket(1839L, 2820L);
        score += steadyBandCharterETicketRes;
        String wrapCharterETicketCabinRes = VTSCharterETicketAdapter.wrapCharterETicketCabin("GALLEY", 746L);
        notes = notes + ("," + wrapCharterETicketCabinRes);
        long missedRunsCharterETicketUpgradeRes = VTSCharterETicketSchedule.missedRunsCharterETicketUpgrade(units * 3L + 3L, units * 1L + 14L);
        score += missedRunsCharterETicketUpgradeRes;
        String viewCharterETicketLoungeRes = VTSCharterETicketMapper.viewCharterETicketLounge((units % 2L) == 0L, units * 7L + 28L, "B2");
        notes = notes + ("/" + viewCharterETicketLoungeRes);
        long escalateCharterETicketRes = VTSCharterETicket.escalateCharterETicket(2234L, 2643L);
        score += escalateCharterETicketRes;
        long longestStreakCharterETicketMealPaxRes = VTSCharterETicketJob.longestStreakCharterETicketMealPax(new ArrayList<>(List.of(units * 3L + 14L, units * 2L + 22L, units * 8L + 30L)), units * 3L + 33L);
        score += longestStreakCharterETicketMealPaxRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkWindowCharterETicketRes = VTSCharterETicket.checkWindowCharterETicket(1555L, 1046L, 1540L);
        if (checkWindowCharterETicketRes) score += 5L;
        String labelCharterETicketDispatchRes = VTSCharterETicketMapper.labelCharterETicketDispatch(units * 2L + 11L, (units % 2L) == 1L);
        notes = notes + ("," + labelCharterETicketDispatchRes);
        long decodeCharterETicketBagRes = VTSCharterETicketAdapter.decodeCharterETicketBag("UPGRADE");
        score += decodeCharterETicketBagRes;
        String labelCharterETicketSlotRes = VTSCharterETicketMapper.labelCharterETicketSlot((units % 2L) == 1L, "A1", units * 2L + 16L);
        notes = notes + ("|" + labelCharterETicketSlotRes);
        String viewCharterETicketTurnRes = VTSCharterETicketMapper.viewCharterETicketTurn(units * 4L + 39L, "A1");
        notes = notes + ("|" + viewCharterETicketTurnRes);
        long batchCountCharterETicketDispatchRes = VTSCharterETicketJob.batchCountCharterETicketDispatch(new ArrayList<>(List.of(87L, 27L, 84L, 80L, 76L)), 565L);
        score += batchCountCharterETicketDispatchRes;
        String routeCharterETicketBlockLadderRes = VTSCharterETicketPolicy.routeCharterETicketBlockLadder(units * 2L + 9L, units * 8L + 22L);
        notes = notes + ("/" + routeCharterETicketBlockLadderRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean flagRepeatCharterETicketRes = VTSCharterETicket.flagRepeatCharterETicket(new ArrayList<>(List.of(units * 4L + 10L, units * 7L + 34L, units * 8L + 3L)), units * 4L + 27L, units * 1L + 23L);
        if (flagRepeatCharterETicketRes) score += 9L;
        long runningBalanceCharterETicketRadarRes = VTSCharterETicketJob.runningBalanceCharterETicketRadar(new ArrayList<>(List.of(units * 8L + 26L, units * 4L + 3L, units * 1L + 23L, units * 9L + 37L, units * 7L + 22L)), units * 8L + 6L);
        score += runningBalanceCharterETicketRadarRes;
        String absorbCharterETicketBeltRes = VTSCharterETicketHandler.absorbCharterETicketBelt("connect", units * 6L + 8L);
        notes = notes + ("," + absorbCharterETicketBeltRes);
        long runningBalanceCharterETicketPaxRes = VTSCharterETicketJob.runningBalanceCharterETicketPax(new ArrayList<>(List.of(39L, 48L, 12L, 33L)), 623L);
        score += runningBalanceCharterETicketPaxRes;
        String rateCharterETicketBeltScoreRes = VTSCharterETicketPolicy.rateCharterETicketBeltScore(units * 7L + 39L, units * 5L + 27L, units * 3L + 10L);
        notes = notes + ("/" + rateCharterETicketBeltScoreRes);
        String reactCharterETicketLoungeStrictRes = VTSCharterETicketHandler.reactCharterETicketLoungeStrict("lounge", 429L, 36L);
        notes = notes + ("," + reactCharterETicketLoungeStrictRes);
        double turnBufferMinCharterETicketDeiceRes = VTSCharterETicketCalc.turnBufferMinCharterETicketDeice((double) units * 3.5 + 14.9, (double) units * 2.74 + 3.3, (double) units * 1.67 + 22.4, (double) units * 1.95 + 29.0);
        score += (long) turnBufferMinCharterETicketDeiceRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long countSwitchesCharterETicketRes = VTSCharterETicket.countSwitchesCharterETicket(new ArrayList<>(List.of(units * 6L + 5L, units * 2L + 18L, units * 3L + 6L)));
        score += countSwitchesCharterETicketRes;
        String rateCharterETicketBeltLadderRes = VTSCharterETicketPolicy.rateCharterETicketBeltLadder(units * 1L + 34L, units * 9L + 28L);
        notes = notes + (";" + rateCharterETicketBeltLadderRes);
        String trailCharterETicketTaxiRes = VTSCharterETicketAuditHook.trailCharterETicketTaxi(caseId + "-d", caseId + "-a", units * 3L + 23L, units * 1L + 5L);
        notes = notes + ("," + trailCharterETicketTaxiRes);
        double bagExcessFeeCharterETicketPaxRes = VTSCharterETicketCalc.bagExcessFeeCharterETicketPax((double) units * 1.29 + 16.0, (double) units * 1.67 + 19.3, (double) units * 1.94 + 15.4, (double) units * 3.5 + 6.8);
        score += (long) bagExcessFeeCharterETicketPaxRes;
        long spreadOfCharterETicketCrewRes = VTSCharterETicketJob.spreadOfCharterETicketCrew(new ArrayList<>(List.of(units * 8L + 4L, units * 1L + 16L, units * 8L + 23L, units * 6L + 16L, units * 7L + 22L)));
        score += spreadOfCharterETicketCrewRes;
        long nextOpenDayCharterETicketBoardingRes = VTSCharterETicketSchedule.nextOpenDayCharterETicketBoarding(units * 3L + 33L, new ArrayList<>(List.of(units * 5L + 8L, units * 1L + 30L, units * 4L + 26L, units * 9L + 38L, units * 6L + 4L)));
        score += nextOpenDayCharterETicketBoardingRes;
        long decodeCharterETicketHoldRes = VTSCharterETicketAdapter.decodeCharterETicketHold("MILEAGE");
        score += decodeCharterETicketHoldRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterETicketPalletRes = VTSCharterETicketAuditHook.auditCharterETicketPallet(caseId + "-b", caseId + "-a", units * 3L + 9L, units * 5L + 21L);
        notes = notes + ("," + auditCharterETicketPalletRes);
        long missedRunsCharterETicketTowRes = VTSCharterETicketSchedule.missedRunsCharterETicketTow(units * 2L + 19L, units * 7L + 29L);
        score += missedRunsCharterETicketTowRes;
        long sampledSumCharterETicketSectorRes = VTSCharterETicketJob.sampledSumCharterETicketSector(new ArrayList<>(List.of(units * 5L + 20L, units * 8L + 36L, units * 6L + 12L, units * 2L + 1L)));
        score += sampledSumCharterETicketSectorRes;
        String stampCharterETicketWeatherRes = VTSCharterETicketAuditHook.stampCharterETicketWeather("desk", "agent", 896L, 1274L);
        notes = notes + (";" + stampCharterETicketWeatherRes);
        long excessCharterETicketBoardingRes = VTSCharterETicketJob.excessCharterETicketBoarding(new ArrayList<>(List.of(45L, 74L, 32L, 90L)), 1284L);
        score += excessCharterETicketBoardingRes;
        double turnBufferMinCharterETicketCrewRes = VTSCharterETicketCalc.turnBufferMinCharterETicketCrew((double) units * 3.49 + 8.4, (double) units * 2.44 + 13.0, (double) units * 0.74 + 22.3, (double) units * 2.04 + 25.0);
        score += (long) turnBufferMinCharterETicketCrewRes;
        boolean isEligibleCharterETicketRes = VTSCharterETicket.isEligibleCharterETicket(133L, 2360L, 468L);
        if (isEligibleCharterETicketRes) score += 9L;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterETicketRes = VTSCharterETicket.auditCharterETicket("ops", "desk", 1407L, 902L);
        notes = notes + (";" + auditCharterETicketRes);
        String labelCharterETicketTailRes = VTSCharterETicketMapper.labelCharterETicketTail("", (units % 2L) == 1L, units * 1L + 9L);
        notes = notes + ("," + labelCharterETicketTailRes);
        String receiveCharterETicketSectorRes = VTSCharterETicketHandler.receiveCharterETicketSector("tow", units * 4L + 25L);
        notes = notes + ("," + receiveCharterETicketSectorRes);
        double ancillaryShareCharterETicketLoungeRes = VTSCharterETicketCalc.ancillaryShareCharterETicketLounge((double) units * 3.46 + 27.4, (double) units * 2.86 + 25.9);
        score += (long) ancillaryShareCharterETicketLoungeRes;
        long longestStreakCharterETicketMealRes = VTSCharterETicketJob.longestStreakCharterETicketMeal(new ArrayList<>(List.of(units * 9L + 10L, units * 1L + 5L, units * 5L + 26L, units * 4L + 28L, units * 2L + 10L)), units * 2L + 32L);
        score += longestStreakCharterETicketMealRes;
        long collapseRepeatsCharterETicketTailRes = VTSCharterETicketJob.collapseRepeatsCharterETicketTail(new ArrayList<>(List.of(units * 7L + 11L, units * 6L + 30L, units * 2L + 30L, units * 4L + 10L)));
        score += collapseRepeatsCharterETicketTailRes;
        boolean reactCharterETicketUpliftAcceptsRes = VTSCharterETicketHandler.reactCharterETicketUpliftAccepts("board", units * 4L + 17L, units * 9L + 32L);
        if (reactCharterETicketUpliftAcceptsRes) score += 8L;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterETicketGateTreeRes = VTSCharterETicketPolicy.classifyCharterETicketGateTree(1620L, 2742L, 507L);
        notes = notes + ("," + classifyCharterETicketGateTreeRes);
        String severityCharterETicketLoungeRes = VTSCharterETicketAuditHook.severityCharterETicketLounge(caseId + "-a", units * 9L + 29L, units * 5L + 27L);
        notes = notes + ("/" + severityCharterETicketLoungeRes);
        long excessCharterETicketCargoRes = VTSCharterETicketJob.excessCharterETicketCargo(new ArrayList<>(List.of(88L, 15L, 47L, 71L)), 531L);
        score += excessCharterETicketCargoRes;
        String hysteresisCharterETicketRes = VTSCharterETicket.hysteresisCharterETicket(units * 3L + 17L, caseId + "-c");
        notes = notes + ("/" + hysteresisCharterETicketRes);
        long absorbCharterETicketKioskWeightRes = VTSCharterETicketHandler.absorbCharterETicketKioskWeight("hold", 2297L, 2060L);
        score += absorbCharterETicketKioskWeightRes;
        boolean canProcessCharterETicketRes = VTSCharterETicket.canProcessCharterETicket(2025L, 2163L, 2694L);
        if (canProcessCharterETicketRes) score += 9L;
        long nextRunCharterETicketCargoRes = VTSCharterETicketSchedule.nextRunCharterETicketCargo(668L);
        score += nextRunCharterETicketCargoRes;
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterETicket review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterETicketDispatchRes = VTSCharterETicketAdapter.wrapCharterETicketDispatch("VOID", units * 9L + 30L);
        notes = notes + ("|" + wrapCharterETicketDispatchRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterETicket(String caseId, long units) {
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
