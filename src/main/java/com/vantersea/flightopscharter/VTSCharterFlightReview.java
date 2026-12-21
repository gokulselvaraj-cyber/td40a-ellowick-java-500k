package com.vantersea.flightopscharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterFlight: runs every rule and layer of the entity in steps. */
public final class VTSCharterFlightReview {
    private VTSCharterFlightReview() {}

    // CharterFlight review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        double yieldPerMileCharterFlightRerouteRes = VTSCharterFlightCalc.yieldPerMileCharterFlightReroute((double) units * 0.98 + 24.3, (double) units * 3.98 + 11.6);
        score += (long) yieldPerMileCharterFlightRerouteRes;
        long weighCharterFlightPriorityRes = VTSCharterFlight.weighCharterFlightPriority(units * 4L + 22L, units * 5L + 12L, units * 2L + 8L, (units % 2L) == 0L);
        score += weighCharterFlightPriorityRes;
        long grantCharterFlightWithinRes = VTSCharterFlight.grantCharterFlightWithin(units * 4L + 32L, units * 7L + 18L, units * 8L + 1L);
        score += grantCharterFlightWithinRes;
        long sampledSumCharterFlightLoungeRes = VTSCharterFlightJob.sampledSumCharterFlightLounge(new ArrayList<>(List.of(units * 9L + 11L, units * 8L + 36L, units * 2L + 27L, units * 3L + 2L, units * 2L + 27L)));
        score += sampledSumCharterFlightLoungeRes;
        String auditCharterFlightSlotRes = VTSCharterFlightAuditHook.auditCharterFlightSlot("agent", "batch", 1652L, 1918L);
        notes = notes + ("|" + auditCharterFlightSlotRes);
        long envelopeSumCharterFlightPaxRes = VTSCharterFlightAdapter.envelopeSumCharterFlightPax(new ArrayList<>(List.of(units * 2L + 34L, units * 9L + 10L, units * 8L + 36L)));
        score += envelopeSumCharterFlightPaxRes;
        long batchCountCharterFlightBagRes = VTSCharterFlightJob.batchCountCharterFlightBag(new ArrayList<>(List.of(72L, 18L, 20L, 19L)), 2339L);
        score += batchCountCharterFlightBagRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterFlightManifestMaskRes = VTSCharterFlightValidator.inspectCharterFlightManifestMask(2572L, "Y");
        score += inspectCharterFlightManifestMaskRes;
        String classifyCharterFlightLoadRes = VTSCharterFlight.classifyCharterFlightLoad((double) units * 3.55 + 29.7, (double) units * 2.26 + 5.2, (double) units * 2.25 + 24.7);
        notes = notes + (";" + classifyCharterFlightLoadRes);
        long nextOpenDayCharterFlightLoadPaxRes = VTSCharterFlightSchedule.nextOpenDayCharterFlightLoadPax(1969L, new ArrayList<>(List.of(27L, 45L, 90L)));
        score += nextOpenDayCharterFlightLoadPaxRes;
        String labelCharterFlightUpgradeRes = VTSCharterFlightMapper.labelCharterFlightUpgrade(units * 9L + 18L, units * 6L + 3L, "A1", "Y");
        notes = notes + ("|" + labelCharterFlightUpgradeRes);
        long missedRunsCharterFlightDeiceRes = VTSCharterFlightSchedule.missedRunsCharterFlightDeice(2624L, 1325L);
        score += missedRunsCharterFlightDeiceRes;
        String summaryCharterFlightCabinRes = VTSCharterFlightMapper.summaryCharterFlightCabin("F", units * 6L + 1L, "");
        notes = notes + ("|" + summaryCharterFlightCabinRes);
        List<Long> allocateCharterFlightRes = VTSCharterFlight.allocateCharterFlight(685L, new ArrayList<>(List.of(14L, 11L, 62L, 56L, 42L)));
        score += allocateCharterFlightRes.size();
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long steppedPenaltyCharterFlightRes = VTSCharterFlight.steppedPenaltyCharterFlight(2445L, 1792L);
        score += steppedPenaltyCharterFlightRes;
        String trailCharterFlightRes = VTSCharterFlight.trailCharterFlight("desk", "agent", 1348L, 1599L);
        notes = notes + ("/" + trailCharterFlightRes);
        double deiceFluidLitresCharterFlightCargoRes = VTSCharterFlightCalc.deiceFluidLitresCharterFlightCargo((double) units * 1.33 + 28.0, (double) units * 3.14 + 23.0, (double) units * 3.83 + 30.0);
        score += (long) deiceFluidLitresCharterFlightCargoRes;
        double takeoffMassKgCharterFlightKioskRes = VTSCharterFlightCalc.takeoffMassKgCharterFlightKiosk((double) units * 3.9 + 29.3, (double) units * 2.35 + 19.1, (double) units * 2.95 + 27.9, (double) units * 3.3 + 26.2);
        score += (long) takeoffMassKgCharterFlightKioskRes;
        long excessCharterFlightFuelRes = VTSCharterFlightJob.excessCharterFlightFuel(new ArrayList<>(List.of(69L, 88L, 84L, 22L)), 1947L);
        score += excessCharterFlightFuelRes;
        String inspectCharterFlightDispatchNotesRes = VTSCharterFlightValidator.inspectCharterFlightDispatchNotes(units * 8L + 12L, units * 2L + 37L, "F");
        notes = notes + ("|" + inspectCharterFlightDispatchNotesRes);
        String windowNowCharterFlightUpgradeRes = VTSCharterFlightSchedule.windowNowCharterFlightUpgrade(units * 3L + 24L, units * 1L + 39L);
        notes = notes + (";" + windowNowCharterFlightUpgradeRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterFlightRampRes = VTSCharterFlightJob.excessCharterFlightRamp(new ArrayList<>(List.of(35L, 79L, 47L, 14L)), 2472L);
        score += excessCharterFlightRampRes;
        double ancillaryShareCharterFlightApronRes = VTSCharterFlightCalc.ancillaryShareCharterFlightApron((double) units * 0.74 + 11.6, (double) units * 1.98 + 27.8);
        score += (long) ancillaryShareCharterFlightApronRes;
        long dominantCharterFlightLineRes = VTSCharterFlight.dominantCharterFlightLine(new ArrayList<>(List.of(units * 4L + 1L, units * 5L + 20L, units * 7L + 33L, units * 4L + 7L)), new ArrayList<>(List.of(units * 1L + 20L, units * 2L + 15L, units * 8L + 2L)));
        score += dominantCharterFlightLineRes;
        long collapseRepeatsCharterFlightWeatherRes = VTSCharterFlightJob.collapseRepeatsCharterFlightWeather(new ArrayList<>(List.of(units * 9L + 23L, units * 9L + 10L, units * 3L + 30L, units * 9L + 3L)));
        score += collapseRepeatsCharterFlightWeatherRes;
        long inspectCharterFlightFareMaskRes = VTSCharterFlightValidator.inspectCharterFlightFareMask(1663L, 1266L);
        score += inspectCharterFlightFareMaskRes;
        String trailCharterFlightCargoRes = VTSCharterFlightAuditHook.trailCharterFlightCargo("batch", "desk", 858L, 1349L);
        notes = notes + ("|" + trailCharterFlightCargoRes);
        long approvalForCharterFlightRes = VTSCharterFlight.approvalForCharterFlight(units * 3L + 14L, units * 3L + 19L);
        score += approvalForCharterFlightRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String stampCharterFlightRes = VTSCharterFlight.stampCharterFlight("desk", "desk", 2585L, 723L);
        notes = notes + (";" + stampCharterFlightRes);
        long nextRunCharterFlightPushbackRerouteRes = VTSCharterFlightSchedule.nextRunCharterFlightPushbackReroute(units * 5L + 35L);
        score += nextRunCharterFlightPushbackRerouteRes;
        double turnBufferMinCharterFlightApronRes = VTSCharterFlightCalc.turnBufferMinCharterFlightApron((double) units * 3.4 + 24.3, (double) units * 3.75 + 20.1, (double) units * 0.7 + 16.4, (double) units * 2.07 + 29.7);
        score += (long) turnBufferMinCharterFlightApronRes;
        long bucketCharterFlightRes = VTSCharterFlight.bucketCharterFlight(2899L, 1892L);
        score += bucketCharterFlightRes;
        long envelopeSumCharterFlightDeiceRes = VTSCharterFlightAdapter.envelopeSumCharterFlightDeice(new ArrayList<>(List.of(units * 7L + 5L, units * 8L + 39L, units * 6L + 25L)));
        score += envelopeSumCharterFlightDeiceRes;
        boolean vetCharterFlightStandRes = VTSCharterFlightValidator.vetCharterFlightStand(696L, 1116L, "Y");
        if (vetCharterFlightStandRes) score += 8L;
        long reactCharterFlightGalleyAmountRes = VTSCharterFlightHandler.reactCharterFlightGalleyAmount("boarding", 1645L, 750L);
        score += reactCharterFlightGalleyAmountRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long vetCharterFlightGalleyErrorsRes = VTSCharterFlightValidator.vetCharterFlightGalleyErrors(2982L, 2565L, "F");
        score += vetCharterFlightGalleyErrorsRes;
        long interpolateCharterFlightRes = VTSCharterFlight.interpolateCharterFlight(units * 8L + 29L);
        score += interpolateCharterFlightRes;
        String negotiateCharterFlightHangarRes = VTSCharterFlightAdapter.negotiateCharterFlightHangar(2734L, "GATE");
        notes = notes + ("/" + negotiateCharterFlightHangarRes);
        boolean isEligibleCharterFlightRes = VTSCharterFlight.isEligibleCharterFlight(units * 3L + 12L, units * 4L + 13L, units * 4L + 5L);
        if (isEligibleCharterFlightRes) score += 2L;
        long accrueLateCharterFlightRes = VTSCharterFlight.accrueLateCharterFlight(2820L, 128L);
        score += accrueLateCharterFlightRes;
        double turnBufferMinCharterFlightKioskRes = VTSCharterFlightCalc.turnBufferMinCharterFlightKiosk((double) units * 3.55 + 2.3, (double) units * 1.56 + 12.2, (double) units * 2.98 + 4.7, (double) units * 1.76 + 6.7);
        score += (long) turnBufferMinCharterFlightKioskRes;
        String gradeCharterFlightLoadScoreRes = VTSCharterFlightPolicy.gradeCharterFlightLoadScore(2211L, 1355L, 830L);
        notes = notes + (";" + gradeCharterFlightLoadScoreRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long weighCharterFlightAgingRes = VTSCharterFlight.weighCharterFlightAging(1085L, 875L);
        score += weighCharterFlightAgingRes;
        long reconcileCharterFlightRes = VTSCharterFlight.reconcileCharterFlight(new ArrayList<>(List.of(units * 6L + 9L, units * 9L + 23L, units * 2L + 33L, units * 3L + 7L)), new ArrayList<>(List.of(units * 8L + 2L, units * 4L + 10L, units * 5L + 5L, units * 4L + 12L, units * 4L + 19L)), units * 2L + 31L);
        score += reconcileCharterFlightRes;
        long decodeCharterFlightCouponRes = VTSCharterFlightAdapter.decodeCharterFlightCoupon("BLOCK");
        score += decodeCharterFlightCouponRes;
        long spreadOfCharterFlightFuelRes = VTSCharterFlightJob.spreadOfCharterFlightFuel(new ArrayList<>(List.of(units * 3L + 25L, units * 4L + 33L, units * 6L + 12L)));
        score += spreadOfCharterFlightFuelRes;
        long spreadOfCharterFlightRerouteRes = VTSCharterFlightJob.spreadOfCharterFlightReroute(new ArrayList<>(List.of(units * 4L + 28L, units * 2L + 32L, units * 6L + 36L, units * 9L + 30L)));
        score += spreadOfCharterFlightRerouteRes;
        String absorbCharterFlightCrewRes = VTSCharterFlightHandler.absorbCharterFlightCrew("depart", 376L);
        notes = notes + ("," + absorbCharterFlightCrewRes);
        String exportCharterFlightGateRes = VTSCharterFlightMapper.exportCharterFlightGate(units * 2L + 39L, "B2");
        notes = notes + ("," + exportCharterFlightGateRes);
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        long receiveCharterFlightFuelAmountRes = VTSCharterFlightHandler.receiveCharterFlightFuelAmount("depart", units * 8L + 25L, units * 6L + 40L);
        score += receiveCharterFlightFuelAmountRes;
        long collapseRepeatsCharterFlightWeatherSectorRes = VTSCharterFlightJob.collapseRepeatsCharterFlightWeatherSector(new ArrayList<>(List.of(units * 2L + 35L, units * 7L + 32L, units * 6L + 14L, units * 9L + 14L)));
        score += collapseRepeatsCharterFlightWeatherSectorRes;
        long decodeCharterFlightFuelRes = VTSCharterFlightAdapter.decodeCharterFlightFuel("PALLET");
        score += decodeCharterFlightFuelRes;
        long unmatchedCharterFlightRes = VTSCharterFlight.unmatchedCharterFlight(new ArrayList<>(List.of(units * 5L + 28L, units * 6L + 21L, units * 8L + 40L, units * 2L + 5L, units * 5L + 38L)), new ArrayList<>(List.of(units * 7L + 4L, units * 5L + 25L, units * 5L + 37L, units * 6L + 31L)), units * 9L + 8L);
        score += unmatchedCharterFlightRes;
        String classifyCharterFlightBlockMemberRes = VTSCharterFlightPolicy.classifyCharterFlightBlockMember(386L, 2261L, true);
        notes = notes + ("," + classifyCharterFlightBlockMemberRes);
        String inspectCharterFlightManifestVerdictRes = VTSCharterFlightValidator.inspectCharterFlightManifestVerdict(units * 5L + 29L, units * 5L + 38L, "F");
        notes = notes + ("|" + inspectCharterFlightManifestVerdictRes);
        String negotiateCharterFlightCargoRes = VTSCharterFlightAdapter.negotiateCharterFlightCargo(1474L, "FARE");
        notes = notes + ("|" + negotiateCharterFlightCargoRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long inspectCharterFlightRampMaskRes = VTSCharterFlightValidator.inspectCharterFlightRampMask(units * 8L + 11L, units * 6L + 37L);
        score += inspectCharterFlightRampMaskRes;
        long inspectCharterFlightTaxiErrorsRes = VTSCharterFlightValidator.inspectCharterFlightTaxiErrors(units * 9L + 28L, "Y");
        score += inspectCharterFlightTaxiErrorsRes;
        String windowForCharterFlightRes = VTSCharterFlight.windowForCharterFlight(1320L, 0L);
        notes = notes + ("," + windowForCharterFlightRes);
        double loadFactorPctCharterFlightDeiceRes = VTSCharterFlightCalc.loadFactorPctCharterFlightDeice((double) units * 0.58 + 27.3, (double) units * 0.59 + 24.0);
        score += (long) loadFactorPctCharterFlightDeiceRes;
        long sampledSumCharterFlightApronRes = VTSCharterFlightJob.sampledSumCharterFlightApron(new ArrayList<>(List.of(units * 4L + 32L, units * 7L + 1L, units * 2L + 38L, units * 8L + 10L, units * 4L + 16L)));
        score += sampledSumCharterFlightApronRes;
        String digestCharterFlightBoardingRes = VTSCharterFlightMapper.digestCharterFlightBoarding(units * 3L + 10L, "F", units * 5L + 31L, "A1");
        notes = notes + ("|" + digestCharterFlightBoardingRes);
        String auditCharterFlightRampRes = VTSCharterFlightAuditHook.auditCharterFlightRamp(caseId + "-a", caseId + "-d", units * 3L + 36L, units * 9L + 39L);
        notes = notes + ("," + auditCharterFlightRampRes);
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long locateCharterFlightTwinRes = VTSCharterFlight.locateCharterFlightTwin(new ArrayList<>(List.of(75L, 10L, 30L, 37L)), 627L, 1483L);
        score += locateCharterFlightTwinRes;
        String classifyCharterFlightTurnMemberRes = VTSCharterFlightPolicy.classifyCharterFlightTurnMember(units * 7L + 11L, units * 4L + 31L, (units % 2L) == 1L);
        notes = notes + ("|" + classifyCharterFlightTurnMemberRes);
        boolean flagRepeatCharterFlightRes = VTSCharterFlight.flagRepeatCharterFlight(new ArrayList<>(List.of(35L, 7L, 65L, 19L)), 273L, 2247L);
        if (flagRepeatCharterFlightRes) score += 5L;
        String encodeCharterFlightPalletRes = VTSCharterFlightAdapter.encodeCharterFlightPallet(units * 5L + 2L);
        notes = notes + (";" + encodeCharterFlightPalletRes);
        double turnBufferMinCharterFlightGalleyRes = VTSCharterFlightCalc.turnBufferMinCharterFlightGalley((double) units * 1.7 + 20.1, (double) units * 2.06 + 9.1, (double) units * 2.02 + 28.3, (double) units * 0.99 + 7.0);
        score += (long) turnBufferMinCharterFlightGalleyRes;
        String summaryCharterFlightRerouteRes = VTSCharterFlightMapper.summaryCharterFlightReroute(units * 3L + 30L, "J", units * 8L + 36L, "");
        notes = notes + ("," + summaryCharterFlightRerouteRes);
        String checkpointCharterFlightApronRes = VTSCharterFlightAuditHook.checkpointCharterFlightApron("batch", 2888L);
        notes = notes + ("/" + checkpointCharterFlightApronRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterFlightRampRes = VTSCharterFlightCalc.deiceFluidLitresCharterFlightRamp((double) units * 1.16 + 13.6, (double) units * 1.65 + 16.6, (double) units * 2.65 + 6.4);
        score += (long) deiceFluidLitresCharterFlightRampRes;
        String slotForCharterFlightRes = VTSCharterFlight.slotForCharterFlight(1406L, 5L);
        notes = notes + ("," + slotForCharterFlightRes);
        long absorbCharterFlightManifestAmountRes = VTSCharterFlightHandler.absorbCharterFlightManifestAmount("assign", units * 2L + 1L, units * 2L + 3L);
        score += absorbCharterFlightManifestAmountRes;
        String negotiateCharterFlightBagRes = VTSCharterFlightAdapter.negotiateCharterFlightBag(458L, "BOARDING");
        notes = notes + ("," + negotiateCharterFlightBagRes);
        String checkCharterFlightCabinVerdictRes = VTSCharterFlightValidator.checkCharterFlightCabinVerdict(1839L, "J");
        notes = notes + ("," + checkCharterFlightCabinVerdictRes);
        String snapshotCharterFlightRadarRes = VTSCharterFlightMapper.snapshotCharterFlightRadar("A1", units * 5L + 35L);
        notes = notes + ("," + snapshotCharterFlightRadarRes);
        double reserveFuelKgCharterFlightDeiceRes = VTSCharterFlightCalc.reserveFuelKgCharterFlightDeice((double) units * 2.52 + 20.0, (double) units * 2.8 + 18.8, (double) units * 1.14 + 25.8);
        score += (long) reserveFuelKgCharterFlightDeiceRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String classifyCharterFlightCabinRes = VTSCharterFlightPolicy.classifyCharterFlightCabin(units * 9L + 9L, units * 4L + 24L, units * 9L + 24L);
        notes = notes + ("|" + classifyCharterFlightCabinRes);
        String checkCharterFlightCargoNotesRes = VTSCharterFlightValidator.checkCharterFlightCargoNotes(536L, 1613L, "J");
        notes = notes + (";" + checkCharterFlightCargoNotesRes);
        long collapseRepeatsCharterFlightFuelRes = VTSCharterFlightJob.collapseRepeatsCharterFlightFuel(new ArrayList<>(List.of(units * 3L + 29L, units * 7L + 23L, units * 8L + 27L)));
        score += collapseRepeatsCharterFlightFuelRes;
        String settledStateCharterFlightRes = VTSCharterFlight.settledStateCharterFlight(new ArrayList<>(List.of(units * 4L + 36L, units * 3L + 31L, units * 7L + 32L, units * 9L + 7L, units * 3L + 23L)));
        notes = notes + ("/" + settledStateCharterFlightRes);
        List<Long> chunkByLoadCharterFlightDispatchRes = VTSCharterFlightJob.chunkByLoadCharterFlightDispatch(new ArrayList<>(List.of(68L, 75L, 8L, 29L)), 534L);
        score += chunkByLoadCharterFlightDispatchRes.size();
        long decodeCharterFlightFuelTowRes = VTSCharterFlightAdapter.decodeCharterFlightFuelTow("DEICE");
        score += decodeCharterFlightFuelTowRes;
        String gradeCharterFlightWeatherLadderRes = VTSCharterFlightPolicy.gradeCharterFlightWeatherLadder(136L, 1646L);
        notes = notes + (";" + gradeCharterFlightWeatherLadderRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessCharterFlightRerouteRes = VTSCharterFlightJob.excessCharterFlightReroute(new ArrayList<>(List.of(87L, 2L, 75L, 9L)), 1090L);
        score += excessCharterFlightRerouteRes;
        boolean respondCharterFlightBagAcceptsRes = VTSCharterFlightHandler.respondCharterFlightBagAccepts("board", units * 6L + 8L, units * 7L + 31L);
        if (respondCharterFlightBagAcceptsRes) score += 2L;
        String auditCharterFlightGateRes = VTSCharterFlightAuditHook.auditCharterFlightGate(caseId + "-d", caseId + "-d", units * 5L + 12L, units * 4L + 32L);
        notes = notes + ("|" + auditCharterFlightGateRes);
        String routeCharterFlightCargoMemberRes = VTSCharterFlightPolicy.routeCharterFlightCargoMember(2153L, 2147L, true);
        notes = notes + ("/" + routeCharterFlightCargoMemberRes);
        String rateCharterFlightBeltTreeRes = VTSCharterFlightPolicy.rateCharterFlightBeltTree(units * 1L + 17L, units * 2L + 28L, units * 1L + 31L);
        notes = notes + (";" + rateCharterFlightBeltTreeRes);
        long nextOpenDayCharterFlightCouponRes = VTSCharterFlightSchedule.nextOpenDayCharterFlightCoupon(units * 7L + 19L, new ArrayList<>(List.of(units * 2L + 27L, units * 4L + 19L, units * 2L + 22L, units * 2L + 15L, units * 2L + 40L)));
        score += nextOpenDayCharterFlightCouponRes;
        double yieldPerMileCharterFlightFuelRes = VTSCharterFlightCalc.yieldPerMileCharterFlightFuel((double) units * 2.75 + 4.7, (double) units * 3.91 + 13.5);
        score += (long) yieldPerMileCharterFlightFuelRes;
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double turnBufferMinCharterFlightFareRes = VTSCharterFlightCalc.turnBufferMinCharterFlightFare((double) units * 1.64 + 14.1, (double) units * 1.74 + 7.6, (double) units * 2.13 + 23.3, (double) units * 1.82 + 17.6);
        score += (long) turnBufferMinCharterFlightFareRes;
        String handleCharterFlightKioskStrictRes = VTSCharterFlightHandler.handleCharterFlightKioskStrict("assign", 1857L, 26L);
        notes = notes + ("|" + handleCharterFlightKioskStrictRes);
        long rankCharterFlightRes = VTSCharterFlight.rankCharterFlight(units * 2L + 7L, units * 3L + 7L, units * 6L + 32L, (units % 2L) == 0L);
        score += rankCharterFlightRes;
        String classifyCharterFlightTowScoreRes = VTSCharterFlightPolicy.classifyCharterFlightTowScore(2976L, 175L, 715L);
        notes = notes + ("|" + classifyCharterFlightTowScoreRes);
        long nextOpenDayCharterFlightLoadRes = VTSCharterFlightSchedule.nextOpenDayCharterFlightLoad(1333L, new ArrayList<>(List.of(57L, 48L, 52L)));
        score += nextOpenDayCharterFlightLoadRes;
        String decideCharterFlightPaxRes = VTSCharterFlightPolicy.decideCharterFlightPax(units * 8L + 20L, units * 2L + 36L, units * 3L + 5L);
        notes = notes + ("," + decideCharterFlightPaxRes);
        boolean enforceCharterFlightLimitRes = VTSCharterFlight.enforceCharterFlightLimit(28.9, 21.8, 104.5);
        if (enforceCharterFlightLimitRes) score += 3L;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterFlightPushbackKioskRes = VTSCharterFlightMapper.exportCharterFlightPushbackKiosk(units * 5L + 11L, "F");
        notes = notes + (";" + exportCharterFlightPushbackKioskRes);
        String receiveCharterFlightCargoRes = VTSCharterFlightHandler.receiveCharterFlightCargo("land", 1951L);
        notes = notes + ("|" + receiveCharterFlightCargoRes);
        String exportCharterFlightRerouteRes = VTSCharterFlightMapper.exportCharterFlightReroute("Y", units * 2L + 13L, units * 9L + 19L);
        notes = notes + ("/" + exportCharterFlightRerouteRes);
        long smoothCharterFlightDemandRes = VTSCharterFlight.smoothCharterFlightDemand(new ArrayList<>(List.of(87L, 48L, 63L, 1L)));
        score += smoothCharterFlightDemandRes;
        long penaltyCharterFlightDelayRes = VTSCharterFlight.penaltyCharterFlightDelay(units * 9L + 23L, units * 3L + 15L);
        score += penaltyCharterFlightDelayRes;
        long cappedAverageCharterFlightRes = VTSCharterFlight.cappedAverageCharterFlight(new ArrayList<>(List.of(79L, 82L, 55L, 4L)), new ArrayList<>(List.of(90L, 26L, 76L, 51L, 52L)));
        score += cappedAverageCharterFlightRes;
        String validateCharterFlightRerouteVerdictRes = VTSCharterFlightValidator.validateCharterFlightRerouteVerdict(units * 3L + 19L, units * 9L + 31L, "Y");
        notes = notes + ("," + validateCharterFlightRerouteVerdictRes);
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterFlightTowRes = VTSCharterFlightSchedule.windowNowCharterFlightTow(1488L, 529L);
        notes = notes + ("|" + windowNowCharterFlightTowRes);
        long respondCharterFlightBlockAmountRes = VTSCharterFlightHandler.respondCharterFlightBlockAmount("depart", 250L, 1743L);
        score += respondCharterFlightBlockAmountRes;
        boolean validateCharterFlightTurnOkRes = VTSCharterFlightValidator.validateCharterFlightTurnOk(2022L, 184L, "J");
        if (validateCharterFlightTurnOkRes) score += 8L;
        long averageCharterFlightWeightedRes = VTSCharterFlight.averageCharterFlightWeighted(new ArrayList<>(List.of(74L, 67L, 89L, 47L)), new ArrayList<>(List.of(14L, 77L, 54L, 73L)));
        score += averageCharterFlightWeightedRes;
        long backoffCharterFlightRes = VTSCharterFlight.backoffCharterFlight(638L, 1495L, 1292L);
        score += backoffCharterFlightRes;
        String decideCharterFlightTowScoreRes = VTSCharterFlightPolicy.decideCharterFlightTowScore(1581L, 161L, 1098L);
        notes = notes + ("," + decideCharterFlightTowScoreRes);
        String calendarCharterFlightRes = VTSCharterFlight.calendarCharterFlight(820L, 4L);
        notes = notes + ("/" + calendarCharterFlightRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterFlightDeiceRes = VTSCharterFlightJob.tallyBandsCharterFlightDeice(new ArrayList<>(List.of(units * 8L + 28L, units * 5L + 31L, units * 4L + 38L, units * 7L + 34L, units * 5L + 37L)));
        score += tallyBandsCharterFlightDeiceRes.size();
        String summaryCharterFlightBeltRes = VTSCharterFlightMapper.summaryCharterFlightBelt("J", units * 1L + 2L);
        notes = notes + ("|" + summaryCharterFlightBeltRes);
        long escalateCharterFlightRes = VTSCharterFlight.escalateCharterFlight(348L, 2162L);
        score += escalateCharterFlightRes;
        String routeCharterFlightManifestScoreRes = VTSCharterFlightPolicy.routeCharterFlightManifestScore(units * 8L + 33L, units * 9L + 34L, units * 6L + 3L);
        notes = notes + ("|" + routeCharterFlightManifestScoreRes);
        boolean isDueCharterFlightHoldRes = VTSCharterFlightSchedule.isDueCharterFlightHold(units * 3L + 22L, units * 3L + 39L, units * 2L + 14L);
        if (isDueCharterFlightHoldRes) score += 1L;
        boolean checkWindowCharterFlightRes = VTSCharterFlight.checkWindowCharterFlight(1144L, 676L, 2688L);
        if (checkWindowCharterFlightRes) score += 8L;
        long batchCountCharterFlightCabinRes = VTSCharterFlightJob.batchCountCharterFlightCabin(new ArrayList<>(List.of(23L, 71L, 86L)), 2507L);
        score += batchCountCharterFlightCabinRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCharterFlightUpliftAmountRes = VTSCharterFlightHandler.handleCharterFlightUpliftAmount("unknown", units * 8L + 16L, units * 5L + 2L);
        score += handleCharterFlightUpliftAmountRes;
        long pointsLoadingCharterFlightRes = VTSCharterFlight.pointsLoadingCharterFlight(160L, 1890L);
        score += pointsLoadingCharterFlightRes;
        long nextRunCharterFlightCargoRes = VTSCharterFlightSchedule.nextRunCharterFlightCargo(units * 4L + 7L);
        score += nextRunCharterFlightCargoRes;
        String stampCharterFlightLoungeRes = VTSCharterFlightAuditHook.stampCharterFlightLounge("agent", "ops", 981L, 1278L);
        notes = notes + (";" + stampCharterFlightLoungeRes);
        long freeUnitCharterFlightRes = VTSCharterFlight.freeUnitCharterFlight(937L, 1545L);
        score += freeUnitCharterFlightRes;
        boolean inspectCharterFlightSlotOkRes = VTSCharterFlightValidator.inspectCharterFlightSlotOk(units * 1L + 1L, units * 2L + 28L);
        if (inspectCharterFlightSlotOkRes) score += 5L;
        String severityCharterFlightTaxiRes = VTSCharterFlightAuditHook.severityCharterFlightTaxi("agent", 933L, 1536L);
        notes = notes + ("/" + severityCharterFlightTaxiRes);
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterFlightLoadRes = VTSCharterFlightAdapter.negotiateCharterFlightLoad(1525L, "REROUTE");
        notes = notes + ("/" + negotiateCharterFlightLoadRes);
        double crewDutyHoursCharterFlightCargoRes = VTSCharterFlightCalc.crewDutyHoursCharterFlightCargo((double) units * 1.63 + 7.5, (double) units * 1.51 + 23.6, (double) units * 1.97 + 2.9);
        score += (long) crewDutyHoursCharterFlightCargoRes;
        String rateCharterFlightRerouteTreeRes = VTSCharterFlightPolicy.rateCharterFlightRerouteTree(units * 9L + 10L, units * 1L + 9L, units * 4L + 29L);
        notes = notes + ("," + rateCharterFlightRerouteTreeRes);
        double yieldPerMileCharterFlightMealRes = VTSCharterFlightCalc.yieldPerMileCharterFlightMeal((double) units * 3.23 + 6.4, (double) units * 3.24 + 9.2);
        score += (long) yieldPerMileCharterFlightMealRes;
        long modularCharterFlightKeyRes = VTSCharterFlight.modularCharterFlightKey(1193L);
        score += modularCharterFlightKeyRes;
        String screenCharterFlightUpliftVerdictRes = VTSCharterFlightValidator.screenCharterFlightUpliftVerdict(2427L, 2706L);
        notes = notes + (";" + screenCharterFlightUpliftVerdictRes);
        double yieldPerMileCharterFlightCabinRes = VTSCharterFlightCalc.yieldPerMileCharterFlightCabin((double) units * 2.82 + 23.6, (double) units * 2.99 + 3.9);
        score += (long) yieldPerMileCharterFlightCabinRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterFlightHangarTreeRes = VTSCharterFlightPolicy.rateCharterFlightHangarTree(units * 1L + 9L, units * 4L + 25L, units * 9L + 34L);
        notes = notes + ("/" + rateCharterFlightHangarTreeRes);
        String checkCharterFlightHoldVerdictRes = VTSCharterFlightValidator.checkCharterFlightHoldVerdict(1720L, 265L);
        notes = notes + (";" + checkCharterFlightHoldVerdictRes);
        String receiveCharterFlightDeiceRes = VTSCharterFlightHandler.receiveCharterFlightDeice("board", 1478L);
        notes = notes + ("|" + receiveCharterFlightDeiceRes);
        long nextRunCharterFlightPushbackRes = VTSCharterFlightSchedule.nextRunCharterFlightPushback(1951L);
        score += nextRunCharterFlightPushbackRes;
        String trailCharterFlightFareRes = VTSCharterFlightAuditHook.trailCharterFlightFare(caseId + "-d", caseId + "-d", units * 3L + 27L, units * 3L + 36L);
        notes = notes + ("/" + trailCharterFlightFareRes);
        String routeCharterFlightMealRes = VTSCharterFlightPolicy.routeCharterFlightMeal(615L, 2079L, 2874L);
        notes = notes + ("|" + routeCharterFlightMealRes);
        String summaryCharterFlightRerouteTailRes = VTSCharterFlightMapper.summaryCharterFlightRerouteTail(units * 5L + 7L, "A1", units * 2L + 37L, "F");
        notes = notes + (";" + summaryCharterFlightRerouteTailRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueCharterFlightWeatherRes = VTSCharterFlightSchedule.isDueCharterFlightWeather(units * 1L + 23L, units * 3L + 4L, units * 4L + 32L);
        if (isDueCharterFlightWeatherRes) score += 8L;
        long sampledSumCharterFlightBlockRes = VTSCharterFlightJob.sampledSumCharterFlightBlock(new ArrayList<>(List.of(26L, 89L, 45L, 18L, 77L)));
        score += sampledSumCharterFlightBlockRes;
        boolean isDuplicateCharterFlightRes = VTSCharterFlight.isDuplicateCharterFlight(new ArrayList<>(List.of(65L, 28L, 50L, 22L)), 102L, 1333L);
        if (isDuplicateCharterFlightRes) score += 7L;
        String hysteresisCharterFlightRes = VTSCharterFlight.hysteresisCharterFlight(598L, "ops");
        notes = notes + (";" + hysteresisCharterFlightRes);
        long collapseRepeatsCharterFlightLoadRes = VTSCharterFlightJob.collapseRepeatsCharterFlightLoad(new ArrayList<>(List.of(units * 2L + 39L, units * 7L + 13L, units * 5L + 26L, units * 9L + 4L)));
        score += collapseRepeatsCharterFlightLoadRes;
        String classifyCharterFlightKioskTreeRes = VTSCharterFlightPolicy.classifyCharterFlightKioskTree(1104L, 796L, 2928L);
        notes = notes + ("/" + classifyCharterFlightKioskTreeRes);
        long overflowCostCharterFlightRes = VTSCharterFlight.overflowCostCharterFlight(units * 7L + 8L, units * 3L + 39L);
        score += overflowCostCharterFlightRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterFlightCargoRes = VTSCharterFlightSchedule.windowNowCharterFlightCargo(558L, 2916L);
        notes = notes + ("|" + windowNowCharterFlightCargoRes);
        long batchCountCharterFlightBoardingRes = VTSCharterFlightJob.batchCountCharterFlightBoarding(new ArrayList<>(List.of(2L, 4L, 1L, 43L)), 1448L);
        score += batchCountCharterFlightBoardingRes;
        boolean reactCharterFlightCrewAcceptsRes = VTSCharterFlightHandler.reactCharterFlightCrewAccepts("unknown", units * 4L + 7L, units * 2L + 22L);
        if (reactCharterFlightCrewAcceptsRes) score += 5L;
        String exportCharterFlightPushbackRes = VTSCharterFlightMapper.exportCharterFlightPushback(units * 8L + 8L, units * 4L + 9L, "J", "A1");
        notes = notes + ("," + exportCharterFlightPushbackRes);
        String receiveCharterFlightPalletStrictRes = VTSCharterFlightHandler.receiveCharterFlightPalletStrict("tow", 1877L, 30L);
        notes = notes + (";" + receiveCharterFlightPalletStrictRes);
        boolean handleCharterFlightBoardingAcceptsRes = VTSCharterFlightHandler.handleCharterFlightBoardingAccepts("depart", 616L, 2375L);
        if (handleCharterFlightBoardingAcceptsRes) score += 7L;
        long excessCharterFlightSlottingRes = VTSCharterFlightJob.excessCharterFlightSlotting(new ArrayList<>(List.of(15L, 44L, 74L)), 2816L);
        score += excessCharterFlightSlottingRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long roundedPriceCharterFlightRes = VTSCharterFlight.roundedPriceCharterFlight(units * 6L + 29L, units * 9L + 24L, (units % 2L) == 1L);
        score += roundedPriceCharterFlightRes;
        String labelCharterFlightConnectRes = VTSCharterFlightMapper.labelCharterFlightConnect(units * 5L + 11L, "B2", units * 4L + 27L);
        notes = notes + (";" + labelCharterFlightConnectRes);
        long collapseRepeatsCharterFlightTaxiRes = VTSCharterFlightJob.collapseRepeatsCharterFlightTaxi(new ArrayList<>(List.of(units * 8L + 6L, units * 7L + 27L, units * 9L + 6L, units * 8L + 12L, units * 6L + 25L)));
        score += collapseRepeatsCharterFlightTaxiRes;
        boolean checkCharterFlightDeiceRes = VTSCharterFlightValidator.checkCharterFlightDeice(20L, 235L, "F");
        if (checkCharterFlightDeiceRes) score += 3L;
        String inspectCharterFlightPushbackVerdictRes = VTSCharterFlightValidator.inspectCharterFlightPushbackVerdict(units * 5L + 23L, units * 8L + 2L);
        notes = notes + ("/" + inspectCharterFlightPushbackVerdictRes);
        long decodeCharterFlightTurnRes = VTSCharterFlightAdapter.decodeCharterFlightTurn("CREW");
        score += decodeCharterFlightTurnRes;
        String wrapCharterFlightTaxiRes = VTSCharterFlightAdapter.wrapCharterFlightTaxi("??", 1438L);
        notes = notes + (";" + wrapCharterFlightTaxiRes);
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterFlightPalletRes = VTSCharterFlightPolicy.rateCharterFlightPallet(2191L, 641L, 800L);
        notes = notes + ("," + rateCharterFlightPalletRes);
        long envelopeSumCharterFlightManifestRes = VTSCharterFlightAdapter.envelopeSumCharterFlightManifest(new ArrayList<>(List.of(87L, 57L, 39L, 34L)));
        score += envelopeSumCharterFlightManifestRes;
        List<Long> tallyBandsCharterFlightCabinRes = VTSCharterFlightJob.tallyBandsCharterFlightCabin(new ArrayList<>(List.of(units * 5L + 1L, units * 1L + 38L, units * 4L + 13L)));
        score += tallyBandsCharterFlightCabinRes.size();
        long bestOfferCharterFlightRes = VTSCharterFlight.bestOfferCharterFlight(units * 8L + 32L, units * 3L + 19L, (units % 2L) == 0L);
        score += bestOfferCharterFlightRes;
        long batchCountCharterFlightSlottingRes = VTSCharterFlightJob.batchCountCharterFlightSlotting(new ArrayList<>(List.of(18L, 14L, 75L, 81L, 77L)), 1383L);
        score += batchCountCharterFlightSlottingRes;
        double yieldPerMileCharterFlightTaxiRes = VTSCharterFlightCalc.yieldPerMileCharterFlightTaxi((double) units * 1.92 + 24.0, (double) units * 2.6 + 15.9);
        score += (long) yieldPerMileCharterFlightTaxiRes;
        String rateCharterFlightCargoLadderRes = VTSCharterFlightPolicy.rateCharterFlightCargoLadder(units * 9L + 13L, units * 8L + 36L);
        notes = notes + ("/" + rateCharterFlightCargoLadderRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterFlight review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterFlightFuelRes = VTSCharterFlightCalc.ancillaryShareCharterFlightFuel((double) units * 2.5 + 8.1, (double) units * 3.83 + 14.7);
        score += (long) ancillaryShareCharterFlightFuelRes;
        long sampledSumCharterFlightTailRes = VTSCharterFlightJob.sampledSumCharterFlightTail(new ArrayList<>(List.of(25L, 35L, 34L)));
        score += sampledSumCharterFlightTailRes;
        String encodeCharterFlightFareRes = VTSCharterFlightAdapter.encodeCharterFlightFare(2649L);
        notes = notes + ("|" + encodeCharterFlightFareRes);
        String absorbCharterFlightSlottingRes = VTSCharterFlightHandler.absorbCharterFlightSlotting("assign", 208L);
        notes = notes + ("," + absorbCharterFlightSlottingRes);
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterFlight(String caseId, long units) {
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
