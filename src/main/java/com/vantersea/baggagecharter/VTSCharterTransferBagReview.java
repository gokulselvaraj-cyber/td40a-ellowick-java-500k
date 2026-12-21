package com.vantersea.baggagecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterTransferBag: runs every rule and layer of the entity in steps. */
public final class VTSCharterTransferBagReview {
    private VTSCharterTransferBagReview() {}

    // CharterTransferBag review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean checkCharterTransferBagRampOkRes = VTSCharterTransferBagValidator.checkCharterTransferBagRampOk(2189L, 2087L);
        if (checkCharterTransferBagRampOkRes) score += 3L;
        long envelopeSumCharterTransferBagDispatchRes = VTSCharterTransferBagAdapter.envelopeSumCharterTransferBagDispatch(new ArrayList<>(List.of(units * 7L + 13L, units * 9L + 22L, units * 9L + 19L, units * 6L + 14L, units * 9L + 35L)));
        score += envelopeSumCharterTransferBagDispatchRes;
        long runningBalanceCharterTransferBagSlotRes = VTSCharterTransferBagJob.runningBalanceCharterTransferBagSlot(new ArrayList<>(List.of(units * 9L + 27L, units * 2L + 26L, units * 1L + 3L, units * 4L + 14L, units * 9L + 33L)), units * 5L + 38L);
        score += runningBalanceCharterTransferBagSlotRes;
        long decayedCharterTransferBagBalanceRes = VTSCharterTransferBag.decayedCharterTransferBagBalance(2064L, 722L);
        score += decayedCharterTransferBagBalanceRes;
        long unmatchedCharterTransferBagRes = VTSCharterTransferBag.unmatchedCharterTransferBag(new ArrayList<>(List.of(62L, 46L, 59L)), new ArrayList<>(List.of(86L, 64L, 87L, 38L)), 2819L);
        score += unmatchedCharterTransferBagRes;
        String checkCharterTransferBagHoldVerdictRes = VTSCharterTransferBagValidator.checkCharterTransferBagHoldVerdict(units * 3L + 40L, units * 9L + 21L);
        notes = notes + ("," + checkCharterTransferBagHoldVerdictRes);
        List<Long> rationCharterTransferBagRes = VTSCharterTransferBag.rationCharterTransferBag(new ArrayList<>(List.of(20L, 25L, 52L, 53L, 48L)), 1006L);
        score += rationCharterTransferBagRes.size();
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetCharterTransferBagGalleyVerdictRes = VTSCharterTransferBagValidator.vetCharterTransferBagGalleyVerdict(947L, 369L);
        notes = notes + ("," + vetCharterTransferBagGalleyVerdictRes);
        long backoffCharterTransferBagRes = VTSCharterTransferBag.backoffCharterTransferBag(units * 2L + 17L, units * 1L + 29L, units * 5L + 28L);
        score += backoffCharterTransferBagRes;
        long checkDigitCharterTransferBagRes = VTSCharterTransferBag.checkDigitCharterTransferBag(units * 4L + 20L);
        score += checkDigitCharterTransferBagRes;
        long collapseRepeatsCharterTransferBagManifestRes = VTSCharterTransferBagJob.collapseRepeatsCharterTransferBagManifest(new ArrayList<>(List.of(units * 7L + 36L, units * 8L + 21L, units * 2L + 34L, units * 8L + 1L)));
        score += collapseRepeatsCharterTransferBagManifestRes;
        long quoteCharterTransferBagMileageFactorRes = VTSCharterTransferBag.quoteCharterTransferBagMileageFactor(units * 6L + 22L);
        score += quoteCharterTransferBagMileageFactorRes;
        double tripFuelKgCharterTransferBagTailRes = VTSCharterTransferBagCalc.tripFuelKgCharterTransferBagTail((double) units * 2.14 + 10.3, (double) units * 0.68 + 3.7, (double) units * 1.29 + 25.5, (double) units * 1.51 + 24.6);
        score += (long) tripFuelKgCharterTransferBagTailRes;
        String judgeCharterTransferBagGateTreeRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagGateTree(2313L, 1348L, 1606L);
        notes = notes + ("|" + judgeCharterTransferBagGateTreeRes);
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterTransferBagRadarMaskRes = VTSCharterTransferBagValidator.screenCharterTransferBagRadarMask(86L, 1172L);
        score += screenCharterTransferBagRadarMaskRes;
        List<Long> chunkByLoadCharterTransferBagLoungeRes = VTSCharterTransferBagJob.chunkByLoadCharterTransferBagLounge(new ArrayList<>(List.of(40L, 36L, 74L, 87L)), 128L);
        score += chunkByLoadCharterTransferBagLoungeRes.size();
        long nextRunCharterTransferBagGalleyRes = VTSCharterTransferBagSchedule.nextRunCharterTransferBagGalley(units * 3L + 20L);
        score += nextRunCharterTransferBagGalleyRes;
        long missedRunsCharterTransferBagBoardingRes = VTSCharterTransferBagSchedule.missedRunsCharterTransferBagBoarding(units * 7L + 17L, units * 1L + 28L);
        score += missedRunsCharterTransferBagBoardingRes;
        long rankCharterTransferBagRes = VTSCharterTransferBag.rankCharterTransferBag(1237L, 2199L, 1713L, false);
        score += rankCharterTransferBagRes;
        boolean checkCharterTransferBagBeltOkRes = VTSCharterTransferBagValidator.checkCharterTransferBagBeltOk(units * 5L + 10L, units * 1L + 9L);
        if (checkCharterTransferBagBeltOkRes) score += 5L;
        String summaryCharterTransferBagCouponRes = VTSCharterTransferBagMapper.summaryCharterTransferBagCoupon(units * 9L + 33L, "B2");
        notes = notes + (";" + summaryCharterTransferBagCouponRes);
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        long parityCharterTransferBagRes = VTSCharterTransferBag.parityCharterTransferBag(1449L);
        score += parityCharterTransferBagRes;
        String wrapCharterTransferBagLoungeRes = VTSCharterTransferBagAdapter.wrapCharterTransferBagLounge("SECTOR", 667L);
        notes = notes + ("," + wrapCharterTransferBagLoungeRes);
        long respondCharterTransferBagWeatherWeightRes = VTSCharterTransferBagHandler.respondCharterTransferBagWeatherWeight("unknown", units * 4L + 40L, units * 2L + 3L);
        score += respondCharterTransferBagWeatherWeightRes;
        long decodeCharterTransferBagPalletRes = VTSCharterTransferBagAdapter.decodeCharterTransferBagPallet("CONNECT");
        score += decodeCharterTransferBagPalletRes;
        long sampledSumCharterTransferBagSlotRes = VTSCharterTransferBagJob.sampledSumCharterTransferBagSlot(new ArrayList<>(List.of(units * 4L + 6L, units * 8L + 38L, units * 5L + 37L, units * 2L + 20L, units * 2L + 9L)));
        score += sampledSumCharterTransferBagSlotRes;
        long nextRunCharterTransferBagBeltRes = VTSCharterTransferBagSchedule.nextRunCharterTransferBagBelt(2064L);
        score += nextRunCharterTransferBagBeltRes;
        String judgeCharterTransferBagFareLadderRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagFareLadder(units * 9L + 9L, units * 1L + 7L);
        notes = notes + ("/" + judgeCharterTransferBagFareLadderRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        long absorbCharterTransferBagRampWeightRes = VTSCharterTransferBagHandler.absorbCharterTransferBagRampWeight("weather", 1464L, 544L);
        score += absorbCharterTransferBagRampWeightRes;
        String digestCharterTransferBagManifestRes = VTSCharterTransferBagMapper.digestCharterTransferBagManifest("A1", units * 9L + 18L);
        notes = notes + ("|" + digestCharterTransferBagManifestRes);
        double delayCompensationCharterTransferBagCabinRes = VTSCharterTransferBagCalc.delayCompensationCharterTransferBagCabin((double) units * 2.48 + 4.7, (double) units * 0.89 + 14.7, (double) units * 3.91 + 29.6, (double) units * 0.54 + 24.3, (double) units * 1.62 + 29.1);
        score += (long) delayCompensationCharterTransferBagCabinRes;
        String gradeCharterTransferBagTailTreeRes = VTSCharterTransferBagPolicy.gradeCharterTransferBagTailTree(units * 6L + 18L, units * 2L + 33L, units * 2L + 20L);
        notes = notes + ("," + gradeCharterTransferBagTailTreeRes);
        long spreadOfCharterTransferBagTailRes = VTSCharterTransferBagJob.spreadOfCharterTransferBagTail(new ArrayList<>(List.of(units * 3L + 6L, units * 2L + 5L, units * 3L + 30L, units * 5L + 22L, units * 8L + 9L)));
        score += spreadOfCharterTransferBagTailRes;
        String stampCharterTransferBagBagRes = VTSCharterTransferBagAuditHook.stampCharterTransferBagBag("ops", "desk", 144L, 1548L);
        notes = notes + ("|" + stampCharterTransferBagBagRes);
        long freeUnitCharterTransferBagRes = VTSCharterTransferBag.freeUnitCharterTransferBag(259L, 448L);
        score += freeUnitCharterTransferBagRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long grantCharterTransferBagWithinRes = VTSCharterTransferBag.grantCharterTransferBagWithin(2503L, 2946L, 1387L);
        score += grantCharterTransferBagWithinRes;
        long longestStreakCharterTransferBagFuelRes = VTSCharterTransferBagJob.longestStreakCharterTransferBagFuel(new ArrayList<>(List.of(units * 2L + 21L, units * 5L + 3L, units * 9L + 36L, units * 8L + 36L)), units * 6L + 20L);
        score += longestStreakCharterTransferBagFuelRes;
        long checkCharterTransferBagDeiceMaskRes = VTSCharterTransferBagValidator.checkCharterTransferBagDeiceMask(2690L, 1051L);
        score += checkCharterTransferBagDeiceMaskRes;
        boolean isDueCharterTransferBagHoldRes = VTSCharterTransferBagSchedule.isDueCharterTransferBagHold(units * 1L + 34L, units * 1L + 32L, units * 7L + 1L);
        if (isDueCharterTransferBagHoldRes) score += 5L;
        String rateCharterTransferBagCabinScoreRes = VTSCharterTransferBagPolicy.rateCharterTransferBagCabinScore(units * 2L + 6L, units * 8L + 30L, units * 8L + 3L);
        notes = notes + ("," + rateCharterTransferBagCabinScoreRes);
        String classifyCharterTransferBagLoadRes = VTSCharterTransferBag.classifyCharterTransferBagLoad((double) units * 1.26 + 24.4, (double) units * 1.03 + 6.0, (double) units * 1.53 + 12.4);
        notes = notes + ("|" + classifyCharterTransferBagLoadRes);
        long nextOpenDayCharterTransferBagTailRes = VTSCharterTransferBagSchedule.nextOpenDayCharterTransferBagTail(units * 9L + 40L, new ArrayList<>(List.of(units * 5L + 11L, units * 4L + 40L, units * 9L + 11L)));
        score += nextOpenDayCharterTransferBagTailRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadCharterTransferBagBagRes = VTSCharterTransferBagJob.chunkByLoadCharterTransferBagBag(new ArrayList<>(List.of(units * 7L + 25L, units * 5L + 1L, units * 3L + 21L, units * 9L + 30L)), units * 9L + 24L);
        score += chunkByLoadCharterTransferBagBagRes.size();
        String wrapCharterTransferBagFuelRes = VTSCharterTransferBagAdapter.wrapCharterTransferBagFuel("DISPATCH", units * 9L + 14L);
        notes = notes + ("/" + wrapCharterTransferBagFuelRes);
        double loadFactorPctCharterTransferBagCargoRes = VTSCharterTransferBagCalc.loadFactorPctCharterTransferBagCargo((double) units * 1.93 + 24.0, (double) units * 2.17 + 3.1);
        score += (long) loadFactorPctCharterTransferBagCargoRes;
        String checkpointCharterTransferBagPaxRes = VTSCharterTransferBagAuditHook.checkpointCharterTransferBagPax("ops", 1401L);
        notes = notes + ("|" + checkpointCharterTransferBagPaxRes);
        boolean absorbCharterTransferBagUpgradeAcceptsRes = VTSCharterTransferBagHandler.absorbCharterTransferBagUpgradeAccepts("miss", 21L, 1650L);
        if (absorbCharterTransferBagUpgradeAcceptsRes) score += 4L;
        String snapshotCharterTransferBagHangarRes = VTSCharterTransferBagMapper.snapshotCharterTransferBagHangar(units * 6L + 18L, "A1");
        notes = notes + (";" + snapshotCharterTransferBagHangarRes);
        long collapseRepeatsCharterTransferBagStandRes = VTSCharterTransferBagJob.collapseRepeatsCharterTransferBagStand(new ArrayList<>(List.of(units * 3L + 21L, units * 8L + 3L, units * 4L + 40L, units * 2L + 30L)));
        score += collapseRepeatsCharterTransferBagStandRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String rateCharterTransferBagDeiceLadderRes = VTSCharterTransferBagPolicy.rateCharterTransferBagDeiceLadder(2210L, 1417L);
        notes = notes + ("/" + rateCharterTransferBagDeiceLadderRes);
        long dominantCharterTransferBagLineRes = VTSCharterTransferBag.dominantCharterTransferBagLine(new ArrayList<>(List.of(units * 5L + 18L, units * 9L + 9L, units * 6L + 21L, units * 5L + 26L)), new ArrayList<>(List.of(units * 1L + 8L, units * 1L + 40L, units * 5L + 22L, units * 8L + 2L, units * 8L + 39L)));
        score += dominantCharterTransferBagLineRes;
        double loadFactorPctCharterTransferBagUpgradeRes = VTSCharterTransferBagCalc.loadFactorPctCharterTransferBagUpgrade((double) units * 2.07 + 14.0, (double) units * 3.98 + 5.8);
        score += (long) loadFactorPctCharterTransferBagUpgradeRes;
        long batchCountCharterTransferBagBeltRes = VTSCharterTransferBagJob.batchCountCharterTransferBagBelt(new ArrayList<>(List.of(77L, 28L, 54L)), 1646L);
        score += batchCountCharterTransferBagBeltRes;
        long steppedPenaltyCharterTransferBagRes = VTSCharterTransferBag.steppedPenaltyCharterTransferBag(units * 5L + 36L, units * 8L + 21L);
        score += steppedPenaltyCharterTransferBagRes;
        long stepsPassedCharterTransferBagRes = VTSCharterTransferBag.stepsPassedCharterTransferBag(2897L, new ArrayList<>(List.of(38L, 54L, 85L)));
        score += stepsPassedCharterTransferBagRes;
        long penaltyCharterTransferBagDelayRes = VTSCharterTransferBag.penaltyCharterTransferBagDelay(units * 3L + 30L, units * 2L + 13L);
        score += penaltyCharterTransferBagDelayRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterTransferBagBlockRes = VTSCharterTransferBagAdapter.envelopeSumCharterTransferBagBlock(new ArrayList<>(List.of(units * 7L + 5L, units * 1L + 28L, units * 6L + 28L, units * 5L + 38L)));
        score += envelopeSumCharterTransferBagBlockRes;
        long runningBalanceCharterTransferBagFareRes = VTSCharterTransferBagJob.runningBalanceCharterTransferBagFare(new ArrayList<>(List.of(70L, 53L, 69L, 15L)), 723L);
        score += runningBalanceCharterTransferBagFareRes;
        double bagExcessFeeCharterTransferBagLoadRes = VTSCharterTransferBagCalc.bagExcessFeeCharterTransferBagLoad((double) units * 3.15 + 20.7, (double) units * 1.0 + 25.3, (double) units * 3.45 + 25.0, (double) units * 0.7 + 19.6);
        score += (long) bagExcessFeeCharterTransferBagLoadRes;
        double yieldPerMileCharterTransferBagApronRes = VTSCharterTransferBagCalc.yieldPerMileCharterTransferBagApron((double) units * 1.94 + 1.0, (double) units * 2.85 + 27.6);
        score += (long) yieldPerMileCharterTransferBagApronRes;
        String checkCharterTransferBagManifestNotesRes = VTSCharterTransferBagValidator.checkCharterTransferBagManifestNotes(1034L, 2791L);
        notes = notes + ("," + checkCharterTransferBagManifestNotesRes);
        String gradeCharterTransferBagFuelLadderRes = VTSCharterTransferBagPolicy.gradeCharterTransferBagFuelLadder(units * 5L + 5L, units * 1L + 17L);
        notes = notes + (";" + gradeCharterTransferBagFuelLadderRes);
        long trimmedAverageCharterTransferBagRes = VTSCharterTransferBag.trimmedAverageCharterTransferBag(new ArrayList<>(List.of(84L, 79L, 33L)), new ArrayList<>(List.of(50L, 88L, 41L)));
        score += trimmedAverageCharterTransferBagRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterTransferBagUpgradeRes = VTSCharterTransferBagMapper.exportCharterTransferBagUpgrade(units * 8L + 3L, "B2", units * 9L + 33L);
        notes = notes + ("/" + exportCharterTransferBagUpgradeRes);
        String labelCharterTransferBagRerouteRes = VTSCharterTransferBagMapper.labelCharterTransferBagReroute("B2", units * 7L + 19L, units * 1L + 28L);
        notes = notes + (";" + labelCharterTransferBagRerouteRes);
        List<Long> chunkByLoadCharterTransferBagBeltRes = VTSCharterTransferBagJob.chunkByLoadCharterTransferBagBelt(new ArrayList<>(List.of(58L, 16L, 32L)), 1129L);
        score += chunkByLoadCharterTransferBagBeltRes.size();
        String viewCharterTransferBagDispatchRes = VTSCharterTransferBagMapper.viewCharterTransferBagDispatch("A1", units * 7L + 7L, units * 9L + 29L);
        notes = notes + ("," + viewCharterTransferBagDispatchRes);
        long tallyCharterTransferBagConnectWeightRes = VTSCharterTransferBag.tallyCharterTransferBagConnectWeight(units * 2L + 8L);
        score += tallyCharterTransferBagConnectWeightRes;
        String handleCharterTransferBagUpgradeRes = VTSCharterTransferBagHandler.handleCharterTransferBagUpgrade("miss", 393L);
        notes = notes + (";" + handleCharterTransferBagUpgradeRes);
        double loadFactorPctCharterTransferBagBlockRes = VTSCharterTransferBagCalc.loadFactorPctCharterTransferBagBlock((double) units * 2.26 + 24.7, (double) units * 0.64 + 28.4);
        score += (long) loadFactorPctCharterTransferBagBlockRes;
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewCharterTransferBagFuelRes = VTSCharterTransferBagMapper.viewCharterTransferBagFuel(units * 6L + 24L, units * 2L + 32L, "A1");
        notes = notes + (";" + viewCharterTransferBagFuelRes);
        double tripFuelKgCharterTransferBagRadarRes = VTSCharterTransferBagCalc.tripFuelKgCharterTransferBagRadar((double) units * 1.49 + 25.0, (double) units * 1.33 + 2.5, (double) units * 2.85 + 8.1, (double) units * 1.21 + 21.7);
        score += (long) tripFuelKgCharterTransferBagRadarRes;
        long decodeCharterTransferBagManifestRes = VTSCharterTransferBagAdapter.decodeCharterTransferBagManifest("HANGAR");
        score += decodeCharterTransferBagManifestRes;
        double takeoffMassKgCharterTransferBagCargoRes = VTSCharterTransferBagCalc.takeoffMassKgCharterTransferBagCargo((double) units * 2.42 + 7.3, (double) units * 3.65 + 26.9, (double) units * 2.86 + 19.4, (double) units * 1.26 + 6.5);
        score += (long) takeoffMassKgCharterTransferBagCargoRes;
        long sampledSumCharterTransferBagFuelRes = VTSCharterTransferBagJob.sampledSumCharterTransferBagFuel(new ArrayList<>(List.of(units * 1L + 1L, units * 8L + 21L, units * 4L + 5L, units * 7L + 34L, units * 5L + 9L)));
        score += sampledSumCharterTransferBagFuelRes;
        boolean screenCharterTransferBagRampOkRes = VTSCharterTransferBagValidator.screenCharterTransferBagRampOk(2921L, 1500L);
        if (screenCharterTransferBagRampOkRes) score += 2L;
        long runningBalanceCharterTransferBagPaxRes = VTSCharterTransferBagJob.runningBalanceCharterTransferBagPax(new ArrayList<>(List.of(90L, 44L, 56L, 40L)), 2005L);
        score += runningBalanceCharterTransferBagPaxRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        long reactCharterTransferBagTailWeightRes = VTSCharterTransferBagHandler.reactCharterTransferBagTailWeight("unknown", units * 4L + 37L, units * 3L + 30L);
        score += reactCharterTransferBagTailWeightRes;
        long vetCharterTransferBagGalleyMaskRes = VTSCharterTransferBagValidator.vetCharterTransferBagGalleyMask(units * 8L + 7L, units * 4L + 2L);
        score += vetCharterTransferBagGalleyMaskRes;
        String summaryCharterTransferBagStandRes = VTSCharterTransferBagMapper.summaryCharterTransferBagStand(units * 6L + 36L, "", units * 7L + 35L);
        notes = notes + ("|" + summaryCharterTransferBagStandRes);
        long priceCharterTransferBagTailWeightRes = VTSCharterTransferBag.priceCharterTransferBagTailWeight(2742L);
        score += priceCharterTransferBagTailWeightRes;
        long prorateCharterTransferBagDaysRes = VTSCharterTransferBag.prorateCharterTransferBagDays(1708L, 2889L, 1143L);
        score += prorateCharterTransferBagDaysRes;
        long envelopeSumCharterTransferBagRerouteRes = VTSCharterTransferBagAdapter.envelopeSumCharterTransferBagReroute(new ArrayList<>(List.of(units * 8L + 38L, units * 5L + 12L, units * 5L + 26L, units * 3L + 4L, units * 3L + 25L)));
        score += envelopeSumCharterTransferBagRerouteRes;
        long missedRunsCharterTransferBagDispatchRes = VTSCharterTransferBagSchedule.missedRunsCharterTransferBagDispatch(units * 2L + 8L, units * 3L + 34L);
        score += missedRunsCharterTransferBagDispatchRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateCharterTransferBagCrewVerdictRes = VTSCharterTransferBagValidator.validateCharterTransferBagCrewVerdict(units * 2L + 32L, units * 3L + 17L);
        notes = notes + ("," + validateCharterTransferBagCrewVerdictRes);
        String trailCharterTransferBagCouponRes = VTSCharterTransferBagAuditHook.trailCharterTransferBagCoupon("agent", "agent", 942L, 1304L);
        notes = notes + ("/" + trailCharterTransferBagCouponRes);
        String calendarCharterTransferBagRes = VTSCharterTransferBag.calendarCharterTransferBag(171L, 6L);
        notes = notes + (";" + calendarCharterTransferBagRes);
        String rateCharterTransferBagCrewMemberRes = VTSCharterTransferBagPolicy.rateCharterTransferBagCrewMember(1559L, 1315L, false);
        notes = notes + ("," + rateCharterTransferBagCrewMemberRes);
        String judgeCharterTransferBagSectorMemberRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagSectorMember(units * 3L + 19L, units * 8L + 40L, (units % 2L) == 1L);
        notes = notes + (";" + judgeCharterTransferBagSectorMemberRes);
        String labelCharterTransferBagTowRes = VTSCharterTransferBagMapper.labelCharterTransferBagTow(units * 9L + 15L, units * 1L + 38L);
        notes = notes + ("," + labelCharterTransferBagTowRes);
        String respondCharterTransferBagKioskRes = VTSCharterTransferBagHandler.respondCharterTransferBagKiosk("apron", units * 1L + 18L);
        notes = notes + (";" + respondCharterTransferBagKioskRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateCharterTransferBagMealRes = VTSCharterTransferBagAdapter.negotiateCharterTransferBagMeal(2356L, "MATCHED");
        notes = notes + ("|" + negotiateCharterTransferBagMealRes);
        long approvalForCharterTransferBagRes = VTSCharterTransferBag.approvalForCharterTransferBag(units * 9L + 3L, units * 2L + 38L);
        score += approvalForCharterTransferBagRes;
        long trendCharterTransferBagOutlookRes = VTSCharterTransferBag.trendCharterTransferBagOutlook(new ArrayList<>(List.of(85L, 19L, 6L)), 2813L);
        score += trendCharterTransferBagOutlookRes;
        long envelopeSumCharterTransferBagApronRes = VTSCharterTransferBagAdapter.envelopeSumCharterTransferBagApron(new ArrayList<>(List.of(units * 7L + 3L, units * 7L + 12L, units * 3L + 34L, units * 8L + 25L, units * 8L + 29L)));
        score += envelopeSumCharterTransferBagApronRes;
        String rateCharterTransferBagFuelScoreRes = VTSCharterTransferBagPolicy.rateCharterTransferBagFuelScore(2160L, 706L, 2406L);
        notes = notes + (";" + rateCharterTransferBagFuelScoreRes);
        long nextOpenDayCharterTransferBagTurnRes = VTSCharterTransferBagSchedule.nextOpenDayCharterTransferBagTurn(units * 1L + 22L, new ArrayList<>(List.of(units * 8L + 23L, units * 6L + 32L, units * 1L + 33L, units * 7L + 28L)));
        score += nextOpenDayCharterTransferBagTurnRes;
        String vetCharterTransferBagManifestNotesRes = VTSCharterTransferBagValidator.vetCharterTransferBagManifestNotes(units * 6L + 31L, units * 8L + 26L);
        notes = notes + ("/" + vetCharterTransferBagManifestNotesRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowCharterTransferBagCabinRes = VTSCharterTransferBagSchedule.windowNowCharterTransferBagCabin(2457L, 2709L);
        notes = notes + ("," + windowNowCharterTransferBagCabinRes);
        long countOverCharterTransferBagRes = VTSCharterTransferBag.countOverCharterTransferBag(new ArrayList<>(List.of(units * 2L + 34L, units * 1L + 24L, units * 2L + 18L, units * 9L + 29L, units * 3L + 26L)), units * 1L + 25L);
        score += countOverCharterTransferBagRes;
        boolean isDueCharterTransferBagPalletRes = VTSCharterTransferBagSchedule.isDueCharterTransferBagPallet(2060L, 1295L, 1147L);
        if (isDueCharterTransferBagPalletRes) score += 4L;
        double bagExcessFeeCharterTransferBagBeltRes = VTSCharterTransferBagCalc.bagExcessFeeCharterTransferBagBelt((double) units * 0.52 + 26.1, (double) units * 2.94 + 8.7, (double) units * 2.56 + 29.7, (double) units * 1.9 + 15.0);
        score += (long) bagExcessFeeCharterTransferBagBeltRes;
        long accrueLateCharterTransferBagRes = VTSCharterTransferBag.accrueLateCharterTransferBag(units * 7L + 13L, units * 9L + 28L);
        score += accrueLateCharterTransferBagRes;
        String checkCharterTransferBagCargoVerdictRes = VTSCharterTransferBagValidator.checkCharterTransferBagCargoVerdict(2247L, 721L);
        notes = notes + ("," + checkCharterTransferBagCargoVerdictRes);
        long reconcileCharterTransferBagRes = VTSCharterTransferBag.reconcileCharterTransferBag(new ArrayList<>(List.of(9L, 15L, 88L, 86L)), new ArrayList<>(List.of(85L, 16L, 80L)), 1403L);
        score += reconcileCharterTransferBagRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterTransferBagSlottingRes = VTSCharterTransferBagSchedule.missedRunsCharterTransferBagSlotting(units * 9L + 10L, units * 1L + 3L);
        score += missedRunsCharterTransferBagSlottingRes;
        long reactCharterTransferBagBoardingWeightRes = VTSCharterTransferBagHandler.reactCharterTransferBagBoardingWeight("deice", units * 7L + 4L, units * 1L + 17L);
        score += reactCharterTransferBagBoardingWeightRes;
        boolean respondCharterTransferBagGalleyAcceptsRes = VTSCharterTransferBagHandler.respondCharterTransferBagGalleyAccepts("match", 2895L, 2367L);
        if (respondCharterTransferBagGalleyAcceptsRes) score += 4L;
        String encodeCharterTransferBagApronRes = VTSCharterTransferBagAdapter.encodeCharterTransferBagApron(units * 8L + 40L);
        notes = notes + ("," + encodeCharterTransferBagApronRes);
        long nextOpenDayCharterTransferBagCabinRes = VTSCharterTransferBagSchedule.nextOpenDayCharterTransferBagCabin(units * 4L + 22L, new ArrayList<>(List.of(units * 9L + 24L, units * 8L + 22L, units * 2L + 23L, units * 1L + 19L, units * 7L + 18L)));
        score += nextOpenDayCharterTransferBagCabinRes;
        String rateCharterTransferBagLoadMemberRes = VTSCharterTransferBagPolicy.rateCharterTransferBagLoadMember(1378L, 2389L, true);
        notes = notes + (";" + rateCharterTransferBagLoadMemberRes);
        boolean receiveCharterTransferBagManifestAcceptsRes = VTSCharterTransferBagHandler.receiveCharterTransferBagManifestAccepts("tranship", 2509L, 1609L);
        if (receiveCharterTransferBagManifestAcceptsRes) score += 6L;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long ageCharterTransferBagRes = VTSCharterTransferBag.ageCharterTransferBag(units * 6L + 17L, units * 7L + 28L);
        score += ageCharterTransferBagRes;
        long staggerCharterTransferBagRes = VTSCharterTransferBag.staggerCharterTransferBag(670L, 781L, 1709L);
        score += staggerCharterTransferBagRes;
        List<Long> chunkByLoadCharterTransferBagTaxiRes = VTSCharterTransferBagJob.chunkByLoadCharterTransferBagTaxi(new ArrayList<>(List.of(units * 2L + 8L, units * 8L + 5L, units * 9L + 16L)), units * 2L + 31L);
        score += chunkByLoadCharterTransferBagTaxiRes.size();
        String encodeCharterTransferBagBlockRes = VTSCharterTransferBagAdapter.encodeCharterTransferBagBlock(2567L);
        notes = notes + (";" + encodeCharterTransferBagBlockRes);
        String trailCharterTransferBagTowRes = VTSCharterTransferBagAuditHook.trailCharterTransferBagTow(caseId + "-d", caseId + "-a", units * 3L + 17L, units * 6L + 36L);
        notes = notes + (";" + trailCharterTransferBagTowRes);
        String trailCharterTransferBagKioskRes = VTSCharterTransferBagAuditHook.trailCharterTransferBagKiosk(caseId + "-b", caseId + "-b", units * 2L + 19L, units * 7L + 2L);
        notes = notes + ("," + trailCharterTransferBagKioskRes);
        long reactCharterTransferBagGalleyWeightRes = VTSCharterTransferBagHandler.reactCharterTransferBagGalleyWeight("hangar", 426L, 1207L);
        score += reactCharterTransferBagGalleyWeightRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        double ancillaryShareCharterTransferBagBlockRes = VTSCharterTransferBagCalc.ancillaryShareCharterTransferBagBlock((double) units * 3.94 + 3.2, (double) units * 1.37 + 24.1);
        score += (long) ancillaryShareCharterTransferBagBlockRes;
        String labelCharterTransferBagMileageRes = VTSCharterTransferBagMapper.labelCharterTransferBagMileage("B2", units * 9L + 39L, units * 4L + 2L);
        notes = notes + ("/" + labelCharterTransferBagMileageRes);
        long screenCharterTransferBagUpgradeMaskRes = VTSCharterTransferBagValidator.screenCharterTransferBagUpgradeMask(715L, 1814L);
        score += screenCharterTransferBagUpgradeMaskRes;
        long delayCharterTransferBagRetryRes = VTSCharterTransferBag.delayCharterTransferBagRetry(2847L, 283L, 1459L);
        score += delayCharterTransferBagRetryRes;
        double bagExcessFeeCharterTransferBagCrewRes = VTSCharterTransferBagCalc.bagExcessFeeCharterTransferBagCrew((double) units * 3.83 + 14.2, (double) units * 3.47 + 19.4, (double) units * 2.45 + 23.9, (double) units * 0.88 + 26.1);
        score += (long) bagExcessFeeCharterTransferBagCrewRes;
        String auditCharterTransferBagTurnRes = VTSCharterTransferBagAuditHook.auditCharterTransferBagTurn(caseId + "-c", caseId + "-a", units * 4L + 23L, units * 8L + 23L);
        notes = notes + ("," + auditCharterTransferBagTurnRes);
        long bucketCharterTransferBagRes = VTSCharterTransferBag.bucketCharterTransferBag(46L, 378L);
        score += bucketCharterTransferBagRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        long envelopeSumCharterTransferBagTailRes = VTSCharterTransferBagAdapter.envelopeSumCharterTransferBagTail(new ArrayList<>(List.of(units * 1L + 10L, units * 5L + 12L, units * 3L + 12L, units * 2L + 1L, units * 3L + 31L)));
        score += envelopeSumCharterTransferBagTailRes;
        String rateCharterTransferBagBoardingTreeRes = VTSCharterTransferBagPolicy.rateCharterTransferBagBoardingTree(978L, 1102L, 2391L);
        notes = notes + ("," + rateCharterTransferBagBoardingTreeRes);
        long longestStreakCharterTransferBagRerouteRes = VTSCharterTransferBagJob.longestStreakCharterTransferBagReroute(new ArrayList<>(List.of(79L, 37L, 37L)), 1463L);
        score += longestStreakCharterTransferBagRerouteRes;
        long excessCharterTransferBagCouponRes = VTSCharterTransferBagJob.excessCharterTransferBagCoupon(new ArrayList<>(List.of(units * 4L + 16L, units * 3L + 14L, units * 7L + 1L, units * 9L + 18L, units * 8L + 17L)), units * 5L + 35L);
        score += excessCharterTransferBagCouponRes;
        boolean receiveCharterTransferBagTailAcceptsRes = VTSCharterTransferBagHandler.receiveCharterTransferBagTailAccepts("block", units * 6L + 29L, units * 8L + 13L);
        if (receiveCharterTransferBagTailAcceptsRes) score += 7L;
        long collapseRepeatsCharterTransferBagCargoRes = VTSCharterTransferBagJob.collapseRepeatsCharterTransferBagCargo(new ArrayList<>(List.of(units * 6L + 40L, units * 9L + 17L, units * 7L + 5L, units * 2L + 24L)));
        score += collapseRepeatsCharterTransferBagCargoRes;
        double reserveFuelKgCharterTransferBagMealRes = VTSCharterTransferBagCalc.reserveFuelKgCharterTransferBagMeal((double) units * 3.03 + 26.0, (double) units * 0.73 + 8.3, (double) units * 2.7 + 23.2);
        score += (long) reserveFuelKgCharterTransferBagMealRes;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterTransferBagRes = VTSCharterTransferBag.isDuplicateCharterTransferBag(new ArrayList<>(List.of(units * 6L + 28L, units * 4L + 1L, units * 4L + 38L, units * 2L + 40L)), units * 6L + 25L, units * 1L + 11L);
        if (isDuplicateCharterTransferBagRes) score += 3L;
        String judgeCharterTransferBagRerouteLadderRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagRerouteLadder(units * 5L + 5L, units * 8L + 32L);
        notes = notes + ("/" + judgeCharterTransferBagRerouteLadderRes);
        String negotiateCharterTransferBagSectorRes = VTSCharterTransferBagAdapter.negotiateCharterTransferBagSector(929L, "CONNECT");
        notes = notes + ("," + negotiateCharterTransferBagSectorRes);
        long bandIndexCharterTransferBagRes = VTSCharterTransferBag.bandIndexCharterTransferBag(units * 7L + 33L, new ArrayList<>(List.of(units * 1L + 18L, units * 1L + 14L, units * 5L + 9L, units * 7L + 9L)));
        score += bandIndexCharterTransferBagRes;
        long receiveCharterTransferBagTailAmountRes = VTSCharterTransferBagHandler.receiveCharterTransferBagTailAmount("belt", units * 7L + 20L, units * 9L + 40L);
        score += receiveCharterTransferBagTailAmountRes;
        String gradeCharterTransferBagRampTreeRes = VTSCharterTransferBagPolicy.gradeCharterTransferBagRampTree(units * 9L + 9L, units * 7L + 40L, units * 2L + 40L);
        notes = notes + (";" + gradeCharterTransferBagRampTreeRes);
        String viewCharterTransferBagFuelPalletRes = VTSCharterTransferBagMapper.viewCharterTransferBagFuelPallet(units * 4L + 34L, units * 7L + 35L, "B2");
        notes = notes + ("/" + viewCharterTransferBagFuelPalletRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long escalateCharterTransferBagRes = VTSCharterTransferBag.escalateCharterTransferBag(units * 7L + 29L, units * 7L + 9L);
        score += escalateCharterTransferBagRes;
        long modularCharterTransferBagKeyRes = VTSCharterTransferBag.modularCharterTransferBagKey(2038L);
        score += modularCharterTransferBagKeyRes;
        String trailCharterTransferBagDeiceRes = VTSCharterTransferBagAuditHook.trailCharterTransferBagDeice(caseId + "-d", caseId + "-c", units * 3L + 28L, units * 3L + 11L);
        notes = notes + (";" + trailCharterTransferBagDeiceRes);
        long runningBalanceCharterTransferBagStandRes = VTSCharterTransferBagJob.runningBalanceCharterTransferBagStand(new ArrayList<>(List.of(69L, 62L, 42L, 82L)), 2770L);
        score += runningBalanceCharterTransferBagStandRes;
        long headroomCharterTransferBagRes = VTSCharterTransferBag.headroomCharterTransferBag(units * 2L + 23L, units * 6L + 14L);
        score += headroomCharterTransferBagRes;
        long longestStreakCharterTransferBagHangarRes = VTSCharterTransferBagJob.longestStreakCharterTransferBagHangar(new ArrayList<>(List.of(38L, 35L, 41L, 56L, 77L)), 1614L);
        score += longestStreakCharterTransferBagHangarRes;
        long receiveCharterTransferBagGalleyAmountRes = VTSCharterTransferBagHandler.receiveCharterTransferBagGalleyAmount("stand", 1322L, 2046L);
        score += receiveCharterTransferBagGalleyAmountRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        long screenCharterTransferBagSectorErrorsRes = VTSCharterTransferBagValidator.screenCharterTransferBagSectorErrors(1956L, 700L);
        score += screenCharterTransferBagSectorErrorsRes;
        String judgeCharterTransferBagCargoTreeRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagCargoTree(units * 9L + 19L, units * 8L + 32L, units * 6L + 1L);
        notes = notes + ("," + judgeCharterTransferBagCargoTreeRes);
        long collapseRepeatsCharterTransferBagCouponRes = VTSCharterTransferBagJob.collapseRepeatsCharterTransferBagCoupon(new ArrayList<>(List.of(units * 5L + 35L, units * 7L + 9L, units * 3L + 12L)));
        score += collapseRepeatsCharterTransferBagCouponRes;
        String judgeCharterTransferBagCabinTreeRes = VTSCharterTransferBagPolicy.judgeCharterTransferBagCabinTree(1780L, 1805L, 2216L);
        notes = notes + ("," + judgeCharterTransferBagCabinTreeRes);
        long spreadOfCharterTransferBagHoldRes = VTSCharterTransferBagJob.spreadOfCharterTransferBagHold(new ArrayList<>(List.of(units * 5L + 17L, units * 2L + 4L, units * 5L + 7L)));
        score += spreadOfCharterTransferBagHoldRes;
        String validateCharterTransferBagSlotNotesRes = VTSCharterTransferBagValidator.validateCharterTransferBagSlotNotes(382L, 2803L);
        notes = notes + ("|" + validateCharterTransferBagSlotNotesRes);
        List<Long> spreadCharterTransferBagRes = VTSCharterTransferBag.spreadCharterTransferBag(34L, new ArrayList<>(List.of(32L, 55L, 42L, 45L)));
        score += spreadCharterTransferBagRes.size();
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        double reserveFuelKgCharterTransferBagDispatchRes = VTSCharterTransferBagCalc.reserveFuelKgCharterTransferBagDispatch((double) units * 2.27 + 13.1, (double) units * 2.51 + 28.8, (double) units * 2.14 + 3.4);
        score += (long) reserveFuelKgCharterTransferBagDispatchRes;
        long nearestCharterTransferBagPointRes = VTSCharterTransferBag.nearestCharterTransferBagPoint(1160L, new ArrayList<>(List.of(7L, 66L, 90L, 45L, 71L)));
        score += nearestCharterTransferBagPointRes;
        long runningBalanceCharterTransferBagPalletRes = VTSCharterTransferBagJob.runningBalanceCharterTransferBagPallet(new ArrayList<>(List.of(83L, 42L, 81L, 46L, 19L)), 2285L);
        score += runningBalanceCharterTransferBagPalletRes;
        long forecastCharterTransferBagRecentRes = VTSCharterTransferBag.forecastCharterTransferBagRecent(new ArrayList<>(List.of(42L, 85L, 77L, 62L, 74L)));
        score += forecastCharterTransferBagRecentRes;
        String negotiateCharterTransferBagApronRes = VTSCharterTransferBagAdapter.negotiateCharterTransferBagApron(446L, "MATCHED");
        notes = notes + ("|" + negotiateCharterTransferBagApronRes);
        double ancillaryShareCharterTransferBagSlotRes = VTSCharterTransferBagCalc.ancillaryShareCharterTransferBagSlot((double) units * 2.27 + 7.0, (double) units * 0.56 + 21.9);
        score += (long) ancillaryShareCharterTransferBagSlotRes;
        double yieldPerMileCharterTransferBagUpgradeRes = VTSCharterTransferBagCalc.yieldPerMileCharterTransferBagUpgrade((double) units * 1.88 + 28.1, (double) units * 2.34 + 13.9);
        score += (long) yieldPerMileCharterTransferBagUpgradeRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String decideCharterTransferBagTowScoreRes = VTSCharterTransferBagPolicy.decideCharterTransferBagTowScore(2270L, 80L, 582L);
        notes = notes + ("," + decideCharterTransferBagTowScoreRes);
        double deiceFluidLitresCharterTransferBagTaxiRes = VTSCharterTransferBagCalc.deiceFluidLitresCharterTransferBagTaxi((double) units * 1.22 + 28.0, (double) units * 2.84 + 2.5, (double) units * 2.77 + 11.0);
        score += (long) deiceFluidLitresCharterTransferBagTaxiRes;
        String checkpointCharterTransferBagApronRes = VTSCharterTransferBagAuditHook.checkpointCharterTransferBagApron("desk", 75L);
        notes = notes + ("|" + checkpointCharterTransferBagApronRes);
        long pointsLoadingCharterTransferBagRes = VTSCharterTransferBag.pointsLoadingCharterTransferBag(1955L, 1190L);
        score += pointsLoadingCharterTransferBagRes;
        boolean isDueCharterTransferBagRadarRes = VTSCharterTransferBagSchedule.isDueCharterTransferBagRadar(units * 5L + 31L, units * 9L + 10L, units * 7L + 30L);
        if (isDueCharterTransferBagRadarRes) score += 7L;
        String decideCharterTransferBagCrewTreeRes = VTSCharterTransferBagPolicy.decideCharterTransferBagCrewTree(2243L, 1150L, 1242L);
        notes = notes + (";" + decideCharterTransferBagCrewTreeRes);
        String viewCharterTransferBagBoardingRes = VTSCharterTransferBagMapper.viewCharterTransferBagBoarding(units * 2L + 3L, "A1");
        notes = notes + ("/" + viewCharterTransferBagBoardingRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterTransferBag review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean enforceCharterTransferBagLimitRes = VTSCharterTransferBag.enforceCharterTransferBagLimit(25.9, 37.0, 36.4);
        if (enforceCharterTransferBagLimitRes) score += 6L;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterTransferBag(String caseId, long units) {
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
