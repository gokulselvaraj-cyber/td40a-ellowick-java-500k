package com.vantersea.crew;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CrewMember: runs every rule and layer of the entity in steps. */
public final class VTSCrewMemberReview {
    private VTSCrewMemberReview() {}

    // CrewMember review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkCrewMemberPalletNotesRes = VTSCrewMemberValidator.checkCrewMemberPalletNotes(2815L, 1538L);
        notes = notes + ("|" + checkCrewMemberPalletNotesRes);
        long missedRunsCrewMemberBoardingRes = VTSCrewMemberSchedule.missedRunsCrewMemberBoarding(units * 8L + 20L, units * 9L + 14L);
        score += missedRunsCrewMemberBoardingRes;
        long decodeCrewMemberHangarRes = VTSCrewMemberAdapter.decodeCrewMemberHangar("RAMP");
        score += decodeCrewMemberHangarRes;
        long runningBalanceCrewMemberKioskRes = VTSCrewMemberJob.runningBalanceCrewMemberKiosk(new ArrayList<>(List.of(units * 8L + 25L, units * 5L + 2L, units * 5L + 22L)), units * 4L + 33L);
        score += runningBalanceCrewMemberKioskRes;
        double reserveFuelKgCrewMemberBlockRes = VTSCrewMemberCalc.reserveFuelKgCrewMemberBlock((double) units * 2.51 + 8.3, (double) units * 2.37 + 21.4, (double) units * 2.18 + 23.0);
        score += (long) reserveFuelKgCrewMemberBlockRes;
        String classifyCrewMemberRerouteTreeRes = VTSCrewMemberPolicy.classifyCrewMemberRerouteTree(units * 2L + 20L, units * 4L + 37L, units * 2L + 19L);
        notes = notes + ("/" + classifyCrewMemberRerouteTreeRes);
        long respondCrewMemberWeatherAmountRes = VTSCrewMemberHandler.respondCrewMemberWeatherAmount("dispatch", units * 9L + 17L, units * 2L + 16L);
        score += respondCrewMemberWeatherAmountRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedCrewMemberRes = VTSCrewMember.stepsPassedCrewMember(133L, new ArrayList<>(List.of(30L, 33L, 16L)));
        score += stepsPassedCrewMemberRes;
        String rateCrewMemberDeiceRes = VTSCrewMemberPolicy.rateCrewMemberDeice(units * 3L + 20L, units * 8L + 13L, units * 5L + 10L);
        notes = notes + ("|" + rateCrewMemberDeiceRes);
        long receiveCrewMemberConnectAmountRes = VTSCrewMemberHandler.receiveCrewMemberConnectAmount("suspend", units * 5L + 2L, units * 4L + 33L);
        score += receiveCrewMemberConnectAmountRes;
        double tripFuelKgCrewMemberHangarRes = VTSCrewMemberCalc.tripFuelKgCrewMemberHangar((double) units * 0.73 + 7.4, (double) units * 2.85 + 29.3, (double) units * 3.71 + 27.7, (double) units * 0.83 + 15.8);
        score += (long) tripFuelKgCrewMemberHangarRes;
        double crewDutyHoursCrewMemberPaxRes = VTSCrewMemberCalc.crewDutyHoursCrewMemberPax((double) units * 3.41 + 17.4, (double) units * 2.8 + 27.0, (double) units * 1.36 + 26.1);
        score += (long) crewDutyHoursCrewMemberPaxRes;
        boolean isDuplicateCrewMemberRes = VTSCrewMember.isDuplicateCrewMember(new ArrayList<>(List.of(units * 2L + 27L, units * 2L + 19L, units * 4L + 16L, units * 9L + 4L)), units * 2L + 15L, units * 1L + 21L);
        if (isDuplicateCrewMemberRes) score += 6L;
        String judgeCrewMemberMealMemberRes = VTSCrewMemberPolicy.judgeCrewMemberMealMember(1264L, 1663L, false);
        notes = notes + (";" + judgeCrewMemberMealMemberRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long checkCrewMemberCouponMaskRes = VTSCrewMemberValidator.checkCrewMemberCouponMask(490L, 783L);
        score += checkCrewMemberCouponMaskRes;
        double turnBufferMinCrewMemberBagRes = VTSCrewMemberCalc.turnBufferMinCrewMemberBag((double) units * 1.85 + 10.3, (double) units * 2.77 + 14.5, (double) units * 3.5 + 14.3, (double) units * 2.54 + 3.0);
        score += (long) turnBufferMinCrewMemberBagRes;
        double crewDutyHoursCrewMemberBeltRes = VTSCrewMemberCalc.crewDutyHoursCrewMemberBelt((double) units * 2.23 + 19.9, (double) units * 1.27 + 12.7, (double) units * 1.03 + 26.9);
        score += (long) crewDutyHoursCrewMemberBeltRes;
        long sampledSumCrewMemberCouponRes = VTSCrewMemberJob.sampledSumCrewMemberCoupon(new ArrayList<>(List.of(units * 2L + 6L, units * 6L + 5L, units * 4L + 1L)));
        score += sampledSumCrewMemberCouponRes;
        long respondCrewMemberGateWeightRes = VTSCrewMemberHandler.respondCrewMemberGateWeight("reroute", 1249L, 289L);
        score += respondCrewMemberGateWeightRes;
        long screenCrewMemberDispatchMaskRes = VTSCrewMemberValidator.screenCrewMemberDispatchMask(230L, 218L);
        score += screenCrewMemberDispatchMaskRes;
        String viewCrewMemberConnectRes = VTSCrewMemberMapper.viewCrewMemberConnect(units * 7L + 5L, "", units * 8L + 38L);
        notes = notes + (";" + viewCrewMemberConnectRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCrewMemberBagRes = VTSCrewMemberJob.tallyBandsCrewMemberBag(new ArrayList<>(List.of(units * 2L + 31L, units * 2L + 4L, units * 7L + 21L, units * 8L + 1L)));
        score += tallyBandsCrewMemberBagRes.size();
        long envelopeSumCrewMemberBagRes = VTSCrewMemberAdapter.envelopeSumCrewMemberBag(new ArrayList<>(List.of(units * 6L + 15L, units * 3L + 15L, units * 4L + 30L)));
        score += envelopeSumCrewMemberBagRes;
        String vetCrewMemberApronVerdictRes = VTSCrewMemberValidator.vetCrewMemberApronVerdict(2958L, 1461L);
        notes = notes + ("/" + vetCrewMemberApronVerdictRes);
        long longestStreakCrewMemberCabinRes = VTSCrewMemberJob.longestStreakCrewMemberCabin(new ArrayList<>(List.of(68L, 24L, 20L, 87L, 8L)), 1699L);
        score += longestStreakCrewMemberCabinRes;
        long modularCrewMemberKeyRes = VTSCrewMember.modularCrewMemberKey(979L);
        score += modularCrewMemberKeyRes;
        String trailCrewMemberFareRes = VTSCrewMemberAuditHook.trailCrewMemberFare(caseId + "-b", caseId + "-b", units * 1L + 12L, units * 8L + 6L);
        notes = notes + ("/" + trailCrewMemberFareRes);
        long nextRunCrewMemberRadarRes = VTSCrewMemberSchedule.nextRunCrewMemberRadar(units * 6L + 1L);
        score += nextRunCrewMemberRadarRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCrewMemberFareRes = VTSCrewMemberJob.chunkByLoadCrewMemberFare(new ArrayList<>(List.of(72L, 24L, 65L)), 749L);
        score += chunkByLoadCrewMemberFareRes.size();
        long nextRunCrewMemberPalletRes = VTSCrewMemberSchedule.nextRunCrewMemberPallet(2897L);
        score += nextRunCrewMemberPalletRes;
        long penaltyCrewMemberDelayRes = VTSCrewMember.penaltyCrewMemberDelay(2080L, 1628L);
        score += penaltyCrewMemberDelayRes;
        long headroomCrewMemberRes = VTSCrewMember.headroomCrewMember(2628L, 2933L);
        score += headroomCrewMemberRes;
        long accrueLateCrewMemberRes = VTSCrewMember.accrueLateCrewMember(122L, 169L);
        score += accrueLateCrewMemberRes;
        String routeCrewMemberCouponTreeRes = VTSCrewMemberPolicy.routeCrewMemberCouponTree(units * 8L + 38L, units * 8L + 12L, units * 5L + 23L);
        notes = notes + (";" + routeCrewMemberCouponTreeRes);
        long excessCrewMemberCouponRes = VTSCrewMemberJob.excessCrewMemberCoupon(new ArrayList<>(List.of(48L, 11L, 2L, 56L, 54L)), 1318L);
        score += excessCrewMemberCouponRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCrewMemberDispatchOkRes = VTSCrewMemberValidator.checkCrewMemberDispatchOk(497L, 1258L);
        if (checkCrewMemberDispatchOkRes) score += 5L;
        long luhnCrewMemberReferenceRes = VTSCrewMember.luhnCrewMemberReference(units * 8L + 25L);
        score += luhnCrewMemberReferenceRes;
        long steadyBandCrewMemberRes = VTSCrewMember.steadyBandCrewMember(units * 1L + 1L, units * 3L + 13L);
        score += steadyBandCrewMemberRes;
        long locateCrewMemberTwinRes = VTSCrewMember.locateCrewMemberTwin(new ArrayList<>(List.of(48L, 43L, 11L)), 1189L, 2462L);
        score += locateCrewMemberTwinRes;
        long countSwitchesCrewMemberRes = VTSCrewMember.countSwitchesCrewMember(new ArrayList<>(List.of(units * 6L + 11L, units * 5L + 5L, units * 3L + 1L)));
        score += countSwitchesCrewMemberRes;
        List<Long> chunkByLoadCrewMemberSectorRes = VTSCrewMemberJob.chunkByLoadCrewMemberSector(new ArrayList<>(List.of(65L, 55L, 58L, 56L)), 2687L);
        score += chunkByLoadCrewMemberSectorRes.size();
        long spreadOfCrewMemberMealRes = VTSCrewMemberJob.spreadOfCrewMemberMeal(new ArrayList<>(List.of(units * 3L + 11L, units * 3L + 27L, units * 2L + 18L, units * 1L + 31L)));
        score += spreadOfCrewMemberMealRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCrewMemberCargoRes = VTSCrewMemberJob.spreadOfCrewMemberCargo(new ArrayList<>(List.of(units * 5L + 27L, units * 4L + 32L, units * 8L + 3L)));
        score += spreadOfCrewMemberCargoRes;
        long ageCrewMemberRes = VTSCrewMember.ageCrewMember(541L, 1502L);
        score += ageCrewMemberRes;
        long interpolateCrewMemberRes = VTSCrewMember.interpolateCrewMember(2178L);
        score += interpolateCrewMemberRes;
        String labelCrewMemberSectorRes = VTSCrewMemberMapper.labelCrewMemberSector(units * 8L + 14L, units * 6L + 20L);
        notes = notes + ("|" + labelCrewMemberSectorRes);
        String trailCrewMemberHoldRes = VTSCrewMemberAuditHook.trailCrewMemberHold(caseId + "-a", caseId + "-d", units * 3L + 36L, units * 4L + 34L);
        notes = notes + (";" + trailCrewMemberHoldRes);
        String labelCrewMemberLoadRes = VTSCrewMemberMapper.labelCrewMemberLoad("A1", units * 6L + 19L);
        notes = notes + ("|" + labelCrewMemberLoadRes);
        boolean respondCrewMemberFuelAcceptsRes = VTSCrewMemberHandler.respondCrewMemberFuelAccepts("reinstate", 2965L, 1508L);
        if (respondCrewMemberFuelAcceptsRes) score += 7L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCrewMemberSlottingRes = VTSCrewMemberMapper.viewCrewMemberSlotting(units * 4L + 20L, "", units * 1L + 33L);
        notes = notes + ("/" + viewCrewMemberSlottingRes);
        long receiveCrewMemberFuelAmountRes = VTSCrewMemberHandler.receiveCrewMemberFuelAmount("reinstate", 1465L, 1109L);
        score += receiveCrewMemberFuelAmountRes;
        long apportionCrewMemberRes = VTSCrewMember.apportionCrewMember(1183L, 962L, 1606L);
        score += apportionCrewMemberRes;
        long missedRunsCrewMemberTowRes = VTSCrewMemberSchedule.missedRunsCrewMemberTow(2638L, 2121L);
        score += missedRunsCrewMemberTowRes;
        long handleCrewMemberCouponWeightRes = VTSCrewMemberHandler.handleCrewMemberCouponWeight("suspend", 506L, 465L);
        score += handleCrewMemberCouponWeightRes;
        long missedRunsCrewMemberPaxRes = VTSCrewMemberSchedule.missedRunsCrewMemberPax(units * 5L + 32L, units * 3L + 8L);
        score += missedRunsCrewMemberPaxRes;
        long nextOpenDayCrewMemberStandRes = VTSCrewMemberSchedule.nextOpenDayCrewMemberStand(630L, new ArrayList<>(List.of(43L, 2L, 40L, 4L, 55L)));
        score += nextOpenDayCrewMemberStandRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCrewMemberCrewScoreRes = VTSCrewMemberPolicy.decideCrewMemberCrewScore(2656L, 2821L, 682L);
        notes = notes + (";" + decideCrewMemberCrewScoreRes);
        double bagExcessFeeCrewMemberRampRes = VTSCrewMemberCalc.bagExcessFeeCrewMemberRamp((double) units * 2.65 + 13.2, (double) units * 2.87 + 29.0, (double) units * 2.79 + 5.6, (double) units * 1.4 + 22.0);
        score += (long) bagExcessFeeCrewMemberRampRes;
        String decideCrewMemberGalleyScoreRes = VTSCrewMemberPolicy.decideCrewMemberGalleyScore(986L, 1349L, 1270L);
        notes = notes + (";" + decideCrewMemberGalleyScoreRes);
        boolean canProcessCrewMemberRes = VTSCrewMember.canProcessCrewMember(321L, 1157L, 986L);
        if (canProcessCrewMemberRes) score += 8L;
        double crewDutyHoursCrewMemberTaxiRes = VTSCrewMemberCalc.crewDutyHoursCrewMemberTaxi((double) units * 1.86 + 8.7, (double) units * 1.1 + 10.5, (double) units * 2.26 + 16.6);
        score += (long) crewDutyHoursCrewMemberTaxiRes;
        String windowNowCrewMemberManifestRes = VTSCrewMemberSchedule.windowNowCrewMemberManifest(2384L, 2898L);
        notes = notes + ("," + windowNowCrewMemberManifestRes);
        long quoteCrewMemberConnectFactorRes = VTSCrewMember.quoteCrewMemberConnectFactor(2006L);
        score += quoteCrewMemberConnectFactorRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCrewMemberBlockRes = VTSCrewMemberJob.longestStreakCrewMemberBlock(new ArrayList<>(List.of(units * 7L + 23L, units * 9L + 19L, units * 4L + 17L, units * 7L + 32L)), units * 4L + 33L);
        score += longestStreakCrewMemberBlockRes;
        long netDifferenceCrewMemberRes = VTSCrewMember.netDifferenceCrewMember(new ArrayList<>(List.of(units * 5L + 37L, units * 1L + 25L, units * 8L + 36L, units * 4L + 7L)), new ArrayList<>(List.of(units * 6L + 22L, units * 8L + 27L, units * 8L + 35L)), units * 5L + 18L);
        score += netDifferenceCrewMemberRes;
        double crewDutyHoursCrewMemberCabinRes = VTSCrewMemberCalc.crewDutyHoursCrewMemberCabin((double) units * 3.68 + 16.1, (double) units * 3.14 + 8.1, (double) units * 1.28 + 17.6);
        score += (long) crewDutyHoursCrewMemberCabinRes;
        boolean validateCrewMemberLoadRes = VTSCrewMemberValidator.validateCrewMemberLoad(1027L, 2717L);
        if (validateCrewMemberLoadRes) score += 5L;
        long dominantCrewMemberLineRes = VTSCrewMember.dominantCrewMemberLine(new ArrayList<>(List.of(units * 6L + 22L, units * 7L + 17L, units * 7L + 29L, units * 2L + 19L, units * 8L + 38L)), new ArrayList<>(List.of(units * 7L + 25L, units * 2L + 24L, units * 3L + 8L, units * 8L + 28L, units * 6L + 17L)));
        score += dominantCrewMemberLineRes;
        String screenCrewMemberTailVerdictRes = VTSCrewMemberValidator.screenCrewMemberTailVerdict(1331L, 2525L);
        notes = notes + ("/" + screenCrewMemberTailVerdictRes);
        long decodeCrewMemberHoldRes = VTSCrewMemberAdapter.decodeCrewMemberHold("REROUTE");
        score += decodeCrewMemberHoldRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCrewMemberCouponRes = VTSCrewMemberAdapter.negotiateCrewMemberCoupon(2327L, "GALLEY");
        notes = notes + ("|" + negotiateCrewMemberCouponRes);
        long decodeCrewMemberBlockRes = VTSCrewMemberAdapter.decodeCrewMemberBlock("BAG");
        score += decodeCrewMemberBlockRes;
        String summaryCrewMemberRerouteRes = VTSCrewMemberMapper.summaryCrewMemberReroute(units * 1L + 22L, "A1");
        notes = notes + ("," + summaryCrewMemberRerouteRes);
        String stateOfServiceCrewMemberRes = VTSCrewMember.stateOfServiceCrewMember(units * 5L + 16L, units * 6L + 7L);
        notes = notes + ("," + stateOfServiceCrewMemberRes);
        long nearestCrewMemberPointRes = VTSCrewMember.nearestCrewMemberPoint(units * 4L + 40L, new ArrayList<>(List.of(units * 7L + 37L, units * 5L + 9L, units * 1L + 32L)));
        score += nearestCrewMemberPointRes;
        String classifyCrewMemberKioskMemberRes = VTSCrewMemberPolicy.classifyCrewMemberKioskMember(units * 7L + 17L, units * 3L + 13L, (units % 2L) == 1L);
        notes = notes + (";" + classifyCrewMemberKioskMemberRes);
        double delayCompensationCrewMemberFuelRes = VTSCrewMemberCalc.delayCompensationCrewMemberFuel((double) units * 1.01 + 22.5, (double) units * 3.23 + 29.8, (double) units * 2.45 + 20.1, (double) units * 1.71 + 7.8, (double) units * 0.73 + 12.3);
        score += (long) delayCompensationCrewMemberFuelRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCrewMemberCrewRes = VTSCrewMemberJob.longestStreakCrewMemberCrew(new ArrayList<>(List.of(units * 4L + 39L, units * 7L + 8L, units * 9L + 25L, units * 6L + 8L, units * 5L + 16L)), units * 6L + 37L);
        score += longestStreakCrewMemberCrewRes;
        long forecastCrewMemberRecentRes = VTSCrewMember.forecastCrewMemberRecent(new ArrayList<>(List.of(36L, 5L, 13L, 24L)));
        score += forecastCrewMemberRecentRes;
        String exportCrewMemberPushbackRes = VTSCrewMemberMapper.exportCrewMemberPushback(units * 4L + 34L, units * 9L + 1L, "A1");
        notes = notes + ("/" + exportCrewMemberPushbackRes);
        long longestStreakCrewMemberGateRes = VTSCrewMemberJob.longestStreakCrewMemberGate(new ArrayList<>(List.of(units * 9L + 10L, units * 4L + 31L, units * 1L + 18L)), units * 5L + 11L);
        score += longestStreakCrewMemberGateRes;
        String checkCrewMemberCrewVerdictRes = VTSCrewMemberValidator.checkCrewMemberCrewVerdict(2191L, 752L);
        notes = notes + ("|" + checkCrewMemberCrewVerdictRes);
        long discountCrewMemberRes = VTSCrewMember.discountCrewMember(units * 8L + 2L, units * 6L + 22L, (units % 2L) == 0L);
        score += discountCrewMemberRes;
        boolean validateCrewMemberFuelOkRes = VTSCrewMemberValidator.validateCrewMemberFuelOk(units * 7L + 20L, units * 3L + 17L);
        if (validateCrewMemberFuelOkRes) score += 5L;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCrewMemberCargoRes = VTSCrewMemberCalc.delayCompensationCrewMemberCargo((double) units * 2.46 + 9.0, (double) units * 3.91 + 9.2, (double) units * 2.69 + 3.5, (double) units * 1.32 + 20.6, (double) units * 1.89 + 29.5);
        score += (long) delayCompensationCrewMemberCargoRes;
        double yieldPerMileCrewMemberBagRes = VTSCrewMemberCalc.yieldPerMileCrewMemberBag((double) units * 2.61 + 28.8, (double) units * 3.52 + 22.6);
        score += (long) yieldPerMileCrewMemberBagRes;
        long runningBalanceCrewMemberRadarRes = VTSCrewMemberJob.runningBalanceCrewMemberRadar(new ArrayList<>(List.of(7L, 24L, 71L, 70L, 88L)), 1257L);
        score += runningBalanceCrewMemberRadarRes;
        long envelopeSumCrewMemberRerouteRes = VTSCrewMemberAdapter.envelopeSumCrewMemberReroute(new ArrayList<>(List.of(units * 7L + 25L, units * 9L + 27L, units * 4L + 21L, units * 2L + 20L, units * 3L + 23L)));
        score += envelopeSumCrewMemberRerouteRes;
        String auditCrewMemberUpliftRes = VTSCrewMemberAuditHook.auditCrewMemberUplift("agent", "ops", 1544L, 1256L);
        notes = notes + ("," + auditCrewMemberUpliftRes);
        long handleCrewMemberGalleyWeightRes = VTSCrewMemberHandler.handleCrewMemberGalleyWeight("uplift", 1072L, 1634L);
        score += handleCrewMemberGalleyWeightRes;
        double delayCompensationCrewMemberCabinRes = VTSCrewMemberCalc.delayCompensationCrewMemberCabin((double) units * 0.85 + 4.9, (double) units * 2.61 + 21.4, (double) units * 0.58 + 11.6, (double) units * 0.9 + 8.9, (double) units * 1.45 + 21.2);
        score += (long) delayCompensationCrewMemberCabinRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCrewMemberRerouteRes = VTSCrewMemberJob.batchCountCrewMemberReroute(new ArrayList<>(List.of(16L, 34L, 23L, 61L)), 1983L);
        score += batchCountCrewMemberRerouteRes;
        String gradeCrewMemberPalletScoreRes = VTSCrewMemberPolicy.gradeCrewMemberPalletScore(units * 7L + 11L, units * 7L + 13L, units * 5L + 34L);
        notes = notes + ("/" + gradeCrewMemberPalletScoreRes);
        double crewDutyHoursCrewMemberTailRes = VTSCrewMemberCalc.crewDutyHoursCrewMemberTail((double) units * 3.98 + 22.7, (double) units * 2.91 + 22.2, (double) units * 2.63 + 24.1);
        score += (long) crewDutyHoursCrewMemberTailRes;
        String viewCrewMemberRadarRes = VTSCrewMemberMapper.viewCrewMemberRadar(units * 6L + 15L, units * 6L + 13L, "");
        notes = notes + ("|" + viewCrewMemberRadarRes);
        long envelopeSumCrewMemberLoadRes = VTSCrewMemberAdapter.envelopeSumCrewMemberLoad(new ArrayList<>(List.of(units * 1L + 29L, units * 8L + 32L, units * 2L + 37L)));
        score += envelopeSumCrewMemberLoadRes;
        long weighCrewMemberAgingRes = VTSCrewMember.weighCrewMemberAging(1803L, 1953L);
        score += weighCrewMemberAgingRes;
        long sampledSumCrewMemberFuelRes = VTSCrewMemberJob.sampledSumCrewMemberFuel(new ArrayList<>(List.of(55L, 10L, 26L)));
        score += sampledSumCrewMemberFuelRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String severityCrewMemberTurnRes = VTSCrewMemberAuditHook.severityCrewMemberTurn("batch", 1413L, 2650L);
        notes = notes + ("/" + severityCrewMemberTurnRes);
        long envelopeSumCrewMemberMealRes = VTSCrewMemberAdapter.envelopeSumCrewMemberMeal(new ArrayList<>(List.of(units * 6L + 19L, units * 7L + 38L, units * 1L + 12L, units * 7L + 25L)));
        score += envelopeSumCrewMemberMealRes;
        String negotiateCrewMemberBlockRes = VTSCrewMemberAdapter.negotiateCrewMemberBlock(1143L, "STAND");
        notes = notes + ("/" + negotiateCrewMemberBlockRes);
        long splitCrewMemberFeeRes = VTSCrewMember.splitCrewMemberFee(920L, 170L, 2431L);
        score += splitCrewMemberFeeRes;
        boolean checkWindowCrewMemberRes = VTSCrewMember.checkWindowCrewMember(1000L, 816L, 2607L);
        if (checkWindowCrewMemberRes) score += 4L;
        long nextRunCrewMemberMealRes = VTSCrewMemberSchedule.nextRunCrewMemberMeal(2030L);
        score += nextRunCrewMemberMealRes;
        String trailCrewMemberLoadRes = VTSCrewMemberAuditHook.trailCrewMemberLoad(caseId + "-a", caseId + "-d", units * 3L + 40L, units * 2L + 29L);
        notes = notes + ("/" + trailCrewMemberLoadRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCrewMemberDispatchScoreRes = VTSCrewMemberPolicy.rateCrewMemberDispatchScore(1918L, 721L, 1234L);
        notes = notes + ("," + rateCrewMemberDispatchScoreRes);
        long absorbCrewMemberStandAmountRes = VTSCrewMemberHandler.absorbCrewMemberStandAmount("lounge", units * 5L + 38L, units * 6L + 31L);
        score += absorbCrewMemberStandAmountRes;
        String rateCrewMemberBeltMemberRes = VTSCrewMemberPolicy.rateCrewMemberBeltMember(1050L, 1137L, false);
        notes = notes + (";" + rateCrewMemberBeltMemberRes);
        long compoundCrewMemberPenaltyRes = VTSCrewMember.compoundCrewMemberPenalty(2994L, 2542L);
        score += compoundCrewMemberPenaltyRes;
        long bucketCrewMemberRes = VTSCrewMember.bucketCrewMember(units * 8L + 25L, units * 8L + 19L);
        score += bucketCrewMemberRes;
        long envelopeSumCrewMemberBoardingRes = VTSCrewMemberAdapter.envelopeSumCrewMemberBoarding(new ArrayList<>(List.of(units * 2L + 14L, units * 2L + 14L, units * 8L + 16L)));
        score += envelopeSumCrewMemberBoardingRes;
        String trailCrewMemberCargoRes = VTSCrewMemberAuditHook.trailCrewMemberCargo("ops", "desk", 1248L, 826L);
        notes = notes + (";" + trailCrewMemberCargoRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCrewMemberFareRes = VTSCrewMemberAdapter.negotiateCrewMemberFare(474L, "MILEAGE");
        notes = notes + (";" + negotiateCrewMemberFareRes);
        List<Long> tallyBandsCrewMemberTurnRes = VTSCrewMemberJob.tallyBandsCrewMemberTurn(new ArrayList<>(List.of(units * 1L + 28L, units * 6L + 15L, units * 9L + 31L, units * 5L + 24L)));
        score += tallyBandsCrewMemberTurnRes.size();
        long nextRunCrewMemberHoldRes = VTSCrewMemberSchedule.nextRunCrewMemberHold(2380L);
        score += nextRunCrewMemberHoldRes;
        String labelCrewMemberDeiceRes = VTSCrewMemberMapper.labelCrewMemberDeice(units * 6L + 6L, units * 8L + 33L, "A1");
        notes = notes + ("/" + labelCrewMemberDeiceRes);
        String routeCrewMemberPaxRes = VTSCrewMemberPolicy.routeCrewMemberPax(units * 3L + 23L, units * 2L + 17L, units * 2L + 19L);
        notes = notes + (";" + routeCrewMemberPaxRes);
        long excessCrewMemberConnectRes = VTSCrewMemberJob.excessCrewMemberConnect(new ArrayList<>(List.of(4L, 40L, 43L, 9L)), 2905L);
        score += excessCrewMemberConnectRes;
        long absorbCrewMemberSlotAmountRes = VTSCrewMemberHandler.absorbCrewMemberSlotAmount("suspend", 2777L, 454L);
        score += absorbCrewMemberSlotAmountRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean receiveCrewMemberRampAcceptsRes = VTSCrewMemberHandler.receiveCrewMemberRampAccepts("hold", units * 3L + 28L, units * 5L + 36L);
        if (receiveCrewMemberRampAcceptsRes) score += 2L;
        List<Long> allocateCrewMemberRes = VTSCrewMember.allocateCrewMember(2130L, new ArrayList<>(List.of(3L, 83L, 52L, 53L, 18L)));
        score += allocateCrewMemberRes.size();
        List<Long> tallyBandsCrewMemberHoldRes = VTSCrewMemberJob.tallyBandsCrewMemberHold(new ArrayList<>(List.of(units * 2L + 28L, units * 7L + 7L, units * 9L + 8L, units * 1L + 6L)));
        score += tallyBandsCrewMemberHoldRes.size();
        String stampCrewMemberRes = VTSCrewMember.stampCrewMember("desk", "agent", 347L, 210L);
        notes = notes + (";" + stampCrewMemberRes);
        long reconcileCrewMemberRes = VTSCrewMember.reconcileCrewMember(new ArrayList<>(List.of(29L, 59L, 48L, 9L)), new ArrayList<>(List.of(52L, 2L, 79L, 50L)), 2336L);
        score += reconcileCrewMemberRes;
        long staggerCrewMemberRes = VTSCrewMember.staggerCrewMember(units * 4L + 26L, units * 7L + 6L, units * 4L + 32L);
        score += staggerCrewMemberRes;
        String classifyCrewMemberTaxiMemberRes = VTSCrewMemberPolicy.classifyCrewMemberTaxiMember(units * 5L + 23L, units * 5L + 25L, (units % 2L) == 1L);
        notes = notes + ("|" + classifyCrewMemberTaxiMemberRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfCrewMemberSlottingRes = VTSCrewMemberJob.spreadOfCrewMemberSlotting(new ArrayList<>(List.of(units * 9L + 12L, units * 2L + 32L, units * 4L + 2L, units * 7L + 32L, units * 5L + 22L)));
        score += spreadOfCrewMemberSlottingRes;
        double tripFuelKgCrewMemberDispatchMealRes = VTSCrewMemberCalc.tripFuelKgCrewMemberDispatchMeal((double) units * 1.15 + 7.5, (double) units * 2.34 + 6.6, (double) units * 3.72 + 7.6, (double) units * 3.53 + 11.3);
        score += (long) tripFuelKgCrewMemberDispatchMealRes;
        double takeoffMassKgCrewMemberCouponRes = VTSCrewMemberCalc.takeoffMassKgCrewMemberCoupon((double) units * 3.47 + 29.4, (double) units * 1.77 + 11.8, (double) units * 2.89 + 29.0, (double) units * 2.08 + 6.9);
        score += (long) takeoffMassKgCrewMemberCouponRes;
        String windowNowCrewMemberBlockRes = VTSCrewMemberSchedule.windowNowCrewMemberBlock(2194L, 1466L);
        notes = notes + ("|" + windowNowCrewMemberBlockRes);
        double takeoffMassKgCrewMemberCargoRes = VTSCrewMemberCalc.takeoffMassKgCrewMemberCargo((double) units * 1.52 + 9.5, (double) units * 2.38 + 25.1, (double) units * 1.3 + 29.8, (double) units * 2.96 + 20.8);
        score += (long) takeoffMassKgCrewMemberCargoRes;
        List<Long> chunkByLoadCrewMemberRerouteRes = VTSCrewMemberJob.chunkByLoadCrewMemberReroute(new ArrayList<>(List.of(units * 6L + 26L, units * 2L + 10L, units * 9L + 6L, units * 2L + 25L)), units * 7L + 5L);
        score += chunkByLoadCrewMemberRerouteRes.size();
        List<Long> tallyBandsCrewMemberDispatchRes = VTSCrewMemberJob.tallyBandsCrewMemberDispatch(new ArrayList<>(List.of(units * 5L + 24L, units * 5L + 36L, units * 8L + 24L)));
        score += tallyBandsCrewMemberDispatchRes.size();
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCrewMemberWeatherMaskRes = VTSCrewMemberValidator.inspectCrewMemberWeatherMask(2522L, 2835L);
        score += inspectCrewMemberWeatherMaskRes;
        long tallyCrewMemberGalleyFactorRes = VTSCrewMember.tallyCrewMemberGalleyFactor(units * 7L + 16L);
        score += tallyCrewMemberGalleyFactorRes;
        String snapshotCrewMemberHoldRes = VTSCrewMemberMapper.snapshotCrewMemberHold(units * 9L + 21L, units * 6L + 9L, "A1");
        notes = notes + (";" + snapshotCrewMemberHoldRes);
        String negotiateCrewMemberWeatherRes = VTSCrewMemberAdapter.negotiateCrewMemberWeather(1547L, "SLOTTING");
        notes = notes + ("/" + negotiateCrewMemberWeatherRes);
        boolean absorbCrewMemberHoldAcceptsRes = VTSCrewMemberHandler.absorbCrewMemberHoldAccepts("reinstate", units * 2L + 39L, units * 5L + 35L);
        if (absorbCrewMemberHoldAcceptsRes) score += 3L;
        double tripFuelKgCrewMemberDispatchRes = VTSCrewMemberCalc.tripFuelKgCrewMemberDispatch((double) units * 3.8 + 29.5, (double) units * 1.1 + 14.6, (double) units * 3.36 + 9.1, (double) units * 1.03 + 29.6);
        score += (long) tripFuelKgCrewMemberDispatchRes;
        String encodeCrewMemberDeiceRes = VTSCrewMemberAdapter.encodeCrewMemberDeice(2933L);
        notes = notes + ("|" + encodeCrewMemberDeiceRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCrewMemberCabinRes = VTSCrewMemberAuditHook.checkpointCrewMemberCabin("desk", 1206L);
        notes = notes + ("|" + checkpointCrewMemberCabinRes);
        String decideCrewMemberCrewLadderRes = VTSCrewMemberPolicy.decideCrewMemberCrewLadder(1907L, 700L);
        notes = notes + ("/" + decideCrewMemberCrewLadderRes);
        long smoothCrewMemberDemandRes = VTSCrewMember.smoothCrewMemberDemand(new ArrayList<>(List.of(30L, 44L, 22L)));
        score += smoothCrewMemberDemandRes;
        String rateCrewMemberCabinMemberRes = VTSCrewMemberPolicy.rateCrewMemberCabinMember(1563L, 387L, false);
        notes = notes + ("|" + rateCrewMemberCabinMemberRes);
        List<Long> spreadCrewMemberRes = VTSCrewMember.spreadCrewMember(312L, new ArrayList<>(List.of(86L, 59L, 41L, 25L)));
        score += spreadCrewMemberRes.size();
        long scoreCrewMemberRes = VTSCrewMember.scoreCrewMember(units * 9L + 25L, units * 3L + 8L, units * 3L + 20L, (units % 2L) == 0L);
        score += scoreCrewMemberRes;
        long validateCrewMemberDispatchErrorsRes = VTSCrewMemberValidator.validateCrewMemberDispatchErrors(units * 3L + 9L, units * 4L + 8L);
        score += validateCrewMemberDispatchErrorsRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCrewMemberLoadNotesRes = VTSCrewMemberValidator.vetCrewMemberLoadNotes(588L, 2529L);
        notes = notes + ("," + vetCrewMemberLoadNotesRes);
        long pointsLoadingCrewMemberRes = VTSCrewMember.pointsLoadingCrewMember(23L, 151L);
        score += pointsLoadingCrewMemberRes;
        String routeCrewMemberBlockMemberRes = VTSCrewMemberPolicy.routeCrewMemberBlockMember(1509L, 400L, false);
        notes = notes + ("/" + routeCrewMemberBlockMemberRes);
        List<Long> rationCrewMemberRes = VTSCrewMember.rationCrewMember(new ArrayList<>(List.of(90L, 20L, 80L, 88L, 33L)), 2913L);
        score += rationCrewMemberRes.size();
        long longestStreakCrewMemberBeltRes = VTSCrewMemberJob.longestStreakCrewMemberBelt(new ArrayList<>(List.of(units * 1L + 26L, units * 3L + 3L, units * 4L + 11L, units * 4L + 22L)), units * 4L + 26L);
        score += longestStreakCrewMemberBeltRes;
        long nextOpenDayCrewMemberCouponRes = VTSCrewMemberSchedule.nextOpenDayCrewMemberCoupon(units * 6L + 15L, new ArrayList<>(List.of(units * 4L + 29L, units * 2L + 29L, units * 8L + 37L, units * 1L + 12L, units * 5L + 16L)));
        score += nextOpenDayCrewMemberCouponRes;
        long priceCrewMemberRerouteFactorRes = VTSCrewMember.priceCrewMemberRerouteFactor(units * 1L + 29L);
        score += priceCrewMemberRerouteFactorRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCrewMemberPushbackRes = VTSCrewMemberAuditHook.stampCrewMemberPushback(caseId + "-a", caseId + "-c", units * 8L + 13L, units * 4L + 22L);
        notes = notes + ("/" + stampCrewMemberPushbackRes);
        String calendarCrewMemberRes = VTSCrewMember.calendarCrewMember(1061L, 6L);
        notes = notes + (";" + calendarCrewMemberRes);
        String gradeCrewMemberTurnLadderRes = VTSCrewMemberPolicy.gradeCrewMemberTurnLadder(units * 9L + 1L, units * 5L + 24L);
        notes = notes + ("," + gradeCrewMemberTurnLadderRes);
        String labelCrewMemberTaxiRes = VTSCrewMemberMapper.labelCrewMemberTaxi(units * 2L + 24L, "A1", units * 2L + 28L);
        notes = notes + ("/" + labelCrewMemberTaxiRes);
        String windowNowCrewMemberHangarRes = VTSCrewMemberSchedule.windowNowCrewMemberHangar(units * 1L + 8L, units * 1L + 3L);
        notes = notes + ("/" + windowNowCrewMemberHangarRes);
        long inspectCrewMemberCargoErrorsRes = VTSCrewMemberValidator.inspectCrewMemberCargoErrors(1485L, 2187L);
        score += inspectCrewMemberCargoErrorsRes;
        String wrapCrewMemberRerouteRes = VTSCrewMemberAdapter.wrapCrewMemberReroute("CARGO", units * 3L + 24L);
        notes = notes + ("/" + wrapCrewMemberRerouteRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CrewMember review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelCrewMemberBlockRes = VTSCrewMemberMapper.labelCrewMemberBlock(units * 6L + 37L, units * 6L + 21L, "B2");
        notes = notes + (";" + labelCrewMemberBlockRes);
        String viewCrewMemberUpliftRes = VTSCrewMemberMapper.viewCrewMemberUplift("B2", units * 9L + 17L);
        notes = notes + ("/" + viewCrewMemberUpliftRes);
        String decideCrewMemberPaxLadderRes = VTSCrewMemberPolicy.decideCrewMemberPaxLadder(units * 8L + 18L, units * 6L + 1L);
        notes = notes + ("/" + decideCrewMemberPaxLadderRes);
        long carryOverCrewMemberRes = VTSCrewMember.carryOverCrewMember(1757L, 1735L, 1484L);
        score += carryOverCrewMemberRes;
        String vetCrewMemberPaxNotesRes = VTSCrewMemberValidator.vetCrewMemberPaxNotes(301L, 2484L);
        notes = notes + ("," + vetCrewMemberPaxNotesRes);
        String respondCrewMemberRampStrictRes = VTSCrewMemberHandler.respondCrewMemberRampStrict("suspend", 1178L, 12L);
        notes = notes + ("," + respondCrewMemberRampStrictRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    public static String reviewCrewMember(String caseId, long units) {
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
