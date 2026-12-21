package com.vantersea.maintenancecharter;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one CharterWorkPackage: runs every rule and layer of the entity in steps. */
public final class VTSCharterWorkPackageReview {
    private VTSCharterWorkPackageReview() {}

    // CharterWorkPackage review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterWorkPackagePaxRes = VTSCharterWorkPackageAuditHook.auditCharterWorkPackagePax(caseId + "-a", caseId + "-b", units * 4L + 38L, units * 1L + 34L);
        notes = notes + ("|" + auditCharterWorkPackagePaxRes);
        String handleCharterWorkPackageTowRes = VTSCharterWorkPackageHandler.handleCharterWorkPackageTow("unknown", units * 8L + 13L);
        notes = notes + ("," + handleCharterWorkPackageTowRes);
        long screenCharterWorkPackageUpgradeErrorsRes = VTSCharterWorkPackageValidator.screenCharterWorkPackageUpgradeErrors((double) units * 3.67 + 4.0, units * 6L + 22L);
        score += screenCharterWorkPackageUpgradeErrorsRes;
        long runningBalanceCharterWorkPackageTaxiRes = VTSCharterWorkPackageJob.runningBalanceCharterWorkPackageTaxi(new ArrayList<>(List.of(36L, 19L, 24L)), 2652L);
        score += runningBalanceCharterWorkPackageTaxiRes;
        String encodeCharterWorkPackageCabinRes = VTSCharterWorkPackageAdapter.encodeCharterWorkPackageCabin(1887L);
        notes = notes + ("," + encodeCharterWorkPackageCabinRes);
        List<Long> chunkByLoadCharterWorkPackageConnectRes = VTSCharterWorkPackageJob.chunkByLoadCharterWorkPackageConnect(new ArrayList<>(List.of(units * 5L + 6L, units * 1L + 27L, units * 1L + 6L, units * 6L + 39L)), units * 2L + 16L);
        score += chunkByLoadCharterWorkPackageConnectRes.size();
        double deiceFluidLitresCharterWorkPackagePushbackRes = VTSCharterWorkPackageCalc.deiceFluidLitresCharterWorkPackagePushback((double) units * 3.13 + 19.0, (double) units * 2.5 + 16.1, (double) units * 3.98 + 16.4);
        score += (long) deiceFluidLitresCharterWorkPackagePushbackRes;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterWorkPackageSectorRes = VTSCharterWorkPackageMapper.exportCharterWorkPackageSector("A1", (units % 2L) == 0L);
        notes = notes + (";" + exportCharterWorkPackageSectorRes);
        String screenCharterWorkPackageRadarNotesRes = VTSCharterWorkPackageValidator.screenCharterWorkPackageRadarNotes((double) units * 0.7 + 21.0, units * 1L + 40L);
        notes = notes + ("," + screenCharterWorkPackageRadarNotesRes);
        String classifyCharterWorkPackageMileageLadderRes = VTSCharterWorkPackagePolicy.classifyCharterWorkPackageMileageLadder(1565L, 411L);
        notes = notes + (";" + classifyCharterWorkPackageMileageLadderRes);
        boolean vetCharterWorkPackageRampOkRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageRampOk((double) units * 1.92 + 18.1, units * 3L + 2L);
        if (vetCharterWorkPackageRampOkRes) score += 6L;
        long sampledSumCharterWorkPackageSectorRes = VTSCharterWorkPackageJob.sampledSumCharterWorkPackageSector(new ArrayList<>(List.of(units * 7L + 36L, units * 3L + 33L, units * 1L + 9L, units * 5L + 23L, units * 7L + 17L)));
        score += sampledSumCharterWorkPackageSectorRes;
        String labelCharterWorkPackageDeiceRes = VTSCharterWorkPackageMapper.labelCharterWorkPackageDeice((units % 2L) == 1L, (double) units * 0.73 + 12.9, "A1");
        notes = notes + ("|" + labelCharterWorkPackageDeiceRes);
        double turnBufferMinCharterWorkPackageApronRes = VTSCharterWorkPackageCalc.turnBufferMinCharterWorkPackageApron((double) units * 1.69 + 17.6, (double) units * 0.64 + 26.3, (double) units * 3.88 + 5.1, (double) units * 3.27 + 4.8);
        score += (long) turnBufferMinCharterWorkPackageApronRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDuplicateCharterWorkPackageRes = VTSCharterWorkPackage.isDuplicateCharterWorkPackage(new ArrayList<>(List.of(23L, 31L, 71L, 56L)), 1984L, 2979L);
        if (isDuplicateCharterWorkPackageRes) score += 4L;
        String classifyCharterWorkPackageFareTreeRes = VTSCharterWorkPackagePolicy.classifyCharterWorkPackageFareTree(708L, 1678L, 2110L);
        notes = notes + ("/" + classifyCharterWorkPackageFareTreeRes);
        long receiveCharterWorkPackageBagWeightRes = VTSCharterWorkPackageHandler.receiveCharterWorkPackageBagWeight("open", 2783L, 900L);
        score += receiveCharterWorkPackageBagWeightRes;
        String negotiateCharterWorkPackageMileageRes = VTSCharterWorkPackageAdapter.negotiateCharterWorkPackageMileage(2871L, "APRON");
        notes = notes + (";" + negotiateCharterWorkPackageMileageRes);
        long quoteCharterWorkPackageTailWeightRes = VTSCharterWorkPackage.quoteCharterWorkPackageTailWeight(units * 2L + 17L);
        score += quoteCharterWorkPackageTailWeightRes;
        long envelopeSumCharterWorkPackageTaxiRes = VTSCharterWorkPackageAdapter.envelopeSumCharterWorkPackageTaxi(new ArrayList<>(List.of(units * 4L + 38L, units * 8L + 8L, units * 9L + 4L, units * 3L + 38L, units * 7L + 37L)));
        score += envelopeSumCharterWorkPackageTaxiRes;
        long handleCharterWorkPackageMileageWeightRes = VTSCharterWorkPackageHandler.handleCharterWorkPackageMileageWeight("shift", units * 3L + 28L, units * 5L + 22L);
        score += handleCharterWorkPackageMileageWeightRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isEligibleCharterWorkPackageRes = VTSCharterWorkPackage.isEligibleCharterWorkPackage(1999L, 1365L, 2703L);
        if (isEligibleCharterWorkPackageRes) score += 3L;
        long nextOpenDayCharterWorkPackageRampRes = VTSCharterWorkPackageSchedule.nextOpenDayCharterWorkPackageRamp(units * 4L + 29L, new ArrayList<>(List.of(units * 6L + 6L, units * 4L + 31L, units * 4L + 34L, units * 4L + 37L, units * 4L + 34L)));
        score += nextOpenDayCharterWorkPackageRampRes;
        String checkpointCharterWorkPackageSlotRes = VTSCharterWorkPackageAuditHook.checkpointCharterWorkPackageSlot("ops", 455L);
        notes = notes + (";" + checkpointCharterWorkPackageSlotRes);
        String stampCharterWorkPackageRes = VTSCharterWorkPackage.stampCharterWorkPackage(caseId + "-a", caseId + "-a", units * 9L + 9L, units * 9L + 35L);
        notes = notes + ("/" + stampCharterWorkPackageRes);
        long screenCharterWorkPackageMealMaskRes = VTSCharterWorkPackageValidator.screenCharterWorkPackageMealMask((double) units * 3.32 + 10.4, units * 2L + 28L);
        score += screenCharterWorkPackageMealMaskRes;
        String exportCharterWorkPackageMileageRes = VTSCharterWorkPackageMapper.exportCharterWorkPackageMileage("", (double) units * 1.11 + 8.9);
        notes = notes + ("/" + exportCharterWorkPackageMileageRes);
        long nextOpenDayCharterWorkPackageWeatherRes = VTSCharterWorkPackageSchedule.nextOpenDayCharterWorkPackageWeather(units * 3L + 30L, new ArrayList<>(List.of(units * 1L + 40L, units * 3L + 9L, units * 8L + 26L, units * 5L + 5L)));
        score += nextOpenDayCharterWorkPackageWeatherRes;
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        double delayCompensationCharterWorkPackageDispatchRes = VTSCharterWorkPackageCalc.delayCompensationCharterWorkPackageDispatch((double) units * 3.91 + 8.1, (double) units * 0.85 + 11.0, (double) units * 0.57 + 3.5, (double) units * 3.17 + 4.6, (double) units * 3.83 + 26.9);
        score += (long) delayCompensationCharterWorkPackageDispatchRes;
        long tallyCharterWorkPackageRadarRateRes = VTSCharterWorkPackage.tallyCharterWorkPackageRadarRate(1875L);
        score += tallyCharterWorkPackageRadarRateRes;
        long fairShareCharterWorkPackageRes = VTSCharterWorkPackage.fairShareCharterWorkPackage(748L, 1424L);
        score += fairShareCharterWorkPackageRes;
        List<Long> tallyBandsCharterWorkPackageHangarRes = VTSCharterWorkPackageJob.tallyBandsCharterWorkPackageHangar(new ArrayList<>(List.of(units * 3L + 7L, units * 6L + 26L, units * 3L + 21L)));
        score += tallyBandsCharterWorkPackageHangarRes.size();
        long receiveCharterWorkPackageFareAmountRes = VTSCharterWorkPackageHandler.receiveCharterWorkPackageFareAmount("shift", 2630L, 1865L);
        score += receiveCharterWorkPackageFareAmountRes;
        double ancillaryShareCharterWorkPackageGateRes = VTSCharterWorkPackageCalc.ancillaryShareCharterWorkPackageGate((double) units * 1.36 + 17.0, (double) units * 3.09 + 7.9);
        score += (long) ancillaryShareCharterWorkPackageGateRes;
        String vetCharterWorkPackageSlottingVerdictRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageSlottingVerdict((double) units * 0.6 + 4.4, units * 7L + 32L);
        notes = notes + ("/" + vetCharterWorkPackageSlottingVerdictRes);
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        String reactCharterWorkPackagePalletStrictRes = VTSCharterWorkPackageHandler.reactCharterWorkPackagePalletStrict("pallet", 19L, 27L);
        notes = notes + (";" + reactCharterWorkPackagePalletStrictRes);
        double ancillaryShareCharterWorkPackageRerouteRes = VTSCharterWorkPackageCalc.ancillaryShareCharterWorkPackageReroute((double) units * 3.8 + 28.1, (double) units * 2.46 + 26.5);
        score += (long) ancillaryShareCharterWorkPackageRerouteRes;
        boolean canProcessCharterWorkPackageRes = VTSCharterWorkPackage.canProcessCharterWorkPackage(929L, 1946L, 2022L);
        if (canProcessCharterWorkPackageRes) score += 2L;
        String absorbCharterWorkPackageRampRes = VTSCharterWorkPackageHandler.absorbCharterWorkPackageRamp("lounge", 2586L);
        notes = notes + (";" + absorbCharterWorkPackageRampRes);
        long nextOpenDayCharterWorkPackageHangarRes = VTSCharterWorkPackageSchedule.nextOpenDayCharterWorkPackageHangar(units * 2L + 25L, new ArrayList<>(List.of(units * 3L + 18L, units * 5L + 2L, units * 3L + 34L, units * 8L + 20L)));
        score += nextOpenDayCharterWorkPackageHangarRes;
        List<Long> chunkByLoadCharterWorkPackageDispatchRes = VTSCharterWorkPackageJob.chunkByLoadCharterWorkPackageDispatch(new ArrayList<>(List.of(units * 9L + 1L, units * 4L + 25L, units * 6L + 6L)), units * 6L + 35L);
        score += chunkByLoadCharterWorkPackageDispatchRes.size();
        String decideCharterWorkPackageDeiceScoreRes = VTSCharterWorkPackagePolicy.decideCharterWorkPackageDeiceScore(units * 9L + 16L, units * 9L + 33L, units * 1L + 31L);
        notes = notes + ("," + decideCharterWorkPackageDeiceScoreRes);
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long batchCountCharterWorkPackagePushbackRes = VTSCharterWorkPackageJob.batchCountCharterWorkPackagePushback(new ArrayList<>(List.of(43L, 68L, 18L, 75L, 76L)), 1218L);
        score += batchCountCharterWorkPackagePushbackRes;
        String summaryCharterWorkPackageStandRes = VTSCharterWorkPackageMapper.summaryCharterWorkPackageStand("B2", (units % 2L) == 0L, (double) units * 1.14 + 17.5);
        notes = notes + ("/" + summaryCharterWorkPackageStandRes);
        long absorbCharterWorkPackageDeiceWeightRes = VTSCharterWorkPackageHandler.absorbCharterWorkPackageDeiceWeight("connect", units * 3L + 37L, units * 6L + 19L);
        score += absorbCharterWorkPackageDeiceWeightRes;
        long splitCharterWorkPackageLevyRes = VTSCharterWorkPackage.splitCharterWorkPackageLevy(1909L, 206L, 2744L);
        score += splitCharterWorkPackageLevyRes;
        String judgeCharterWorkPackageGalleyScoreRes = VTSCharterWorkPackagePolicy.judgeCharterWorkPackageGalleyScore(units * 7L + 10L, units * 5L + 29L, units * 7L + 33L);
        notes = notes + ("/" + judgeCharterWorkPackageGalleyScoreRes);
        double loadFactorPctCharterWorkPackageFareRes = VTSCharterWorkPackageCalc.loadFactorPctCharterWorkPackageFare((double) units * 2.56 + 27.7, (double) units * 2.89 + 1.7);
        score += (long) loadFactorPctCharterWorkPackageFareRes;
        boolean withinLimitCharterWorkPackageRes = VTSCharterWorkPackage.withinLimitCharterWorkPackage((double) units * 2.6 + 8.3, (double) units * 0.77 + 25.2, (double) units * 3.52 + 8.8);
        if (withinLimitCharterWorkPackageRes) score += 7L;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String gradeCharterWorkPackageDispatchRes = VTSCharterWorkPackagePolicy.gradeCharterWorkPackageDispatch(units * 2L + 27L, units * 4L + 34L, units * 9L + 29L);
        notes = notes + ("," + gradeCharterWorkPackageDispatchRes);
        String exportCharterWorkPackageFuelRes = VTSCharterWorkPackageMapper.exportCharterWorkPackageFuel((double) units * 2.69 + 9.3, "A1", (units % 2L) == 1L);
        notes = notes + ("/" + exportCharterWorkPackageFuelRes);
        long decodeCharterWorkPackageTurnRes = VTSCharterWorkPackageAdapter.decodeCharterWorkPackageTurn("UPLIFT");
        score += decodeCharterWorkPackageTurnRes;
        String checkpointCharterWorkPackageBeltRes = VTSCharterWorkPackageAuditHook.checkpointCharterWorkPackageBelt("ops", 1722L);
        notes = notes + ("," + checkpointCharterWorkPackageBeltRes);
        long nearestCharterWorkPackagePointRes = VTSCharterWorkPackage.nearestCharterWorkPackagePoint(units * 9L + 7L, new ArrayList<>(List.of(units * 5L + 29L, units * 2L + 6L, units * 2L + 33L)));
        score += nearestCharterWorkPackagePointRes;
        long excessCharterWorkPackageTaxiRes = VTSCharterWorkPackageJob.excessCharterWorkPackageTaxi(new ArrayList<>(List.of(71L, 89L, 90L, 31L, 63L)), 623L);
        score += excessCharterWorkPackageTaxiRes;
        long decodeCharterWorkPackageDispatchRes = VTSCharterWorkPackageAdapter.decodeCharterWorkPackageDispatch("UPGRADE");
        score += decodeCharterWorkPackageDispatchRes;
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        String checkpointCharterWorkPackageSectorRes = VTSCharterWorkPackageAuditHook.checkpointCharterWorkPackageSector("ops", 2592L);
        notes = notes + ("," + checkpointCharterWorkPackageSectorRes);
        String snapshotCharterWorkPackageUpgradeRes = VTSCharterWorkPackageMapper.snapshotCharterWorkPackageUpgrade((units % 2L) == 0L, (double) units * 3.66 + 27.5, "");
        notes = notes + ("," + snapshotCharterWorkPackageUpgradeRes);
        long missedRunsCharterWorkPackageFuelRes = VTSCharterWorkPackageSchedule.missedRunsCharterWorkPackageFuel(2021L, 2564L);
        score += missedRunsCharterWorkPackageFuelRes;
        long smoothCharterWorkPackageDemandRes = VTSCharterWorkPackage.smoothCharterWorkPackageDemand(new ArrayList<>(List.of(36L, 4L, 53L, 52L, 85L)));
        score += smoothCharterWorkPackageDemandRes;
        long decodeCharterWorkPackageHangarRes = VTSCharterWorkPackageAdapter.decodeCharterWorkPackageHangar("DISPATCH");
        score += decodeCharterWorkPackageHangarRes;
        double delayCompensationCharterWorkPackageDeiceRes = VTSCharterWorkPackageCalc.delayCompensationCharterWorkPackageDeice((double) units * 2.9 + 3.1, (double) units * 1.52 + 20.3, (double) units * 1.91 + 7.7, (double) units * 1.99 + 5.0, (double) units * 2.78 + 2.1);
        score += (long) delayCompensationCharterWorkPackageDeiceRes;
        long grantCharterWorkPackageWithinRes = VTSCharterWorkPackage.grantCharterWorkPackageWithin(units * 6L + 39L, units * 9L + 15L, units * 8L + 40L);
        score += grantCharterWorkPackageWithinRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        long carryOverCharterWorkPackageRes = VTSCharterWorkPackage.carryOverCharterWorkPackage(139L, 2679L, 2982L);
        score += carryOverCharterWorkPackageRes;
        String routeCharterWorkPackagePushbackTreeRes = VTSCharterWorkPackagePolicy.routeCharterWorkPackagePushbackTree(units * 3L + 39L, units * 4L + 1L, units * 9L + 38L);
        notes = notes + ("," + routeCharterWorkPackagePushbackTreeRes);
        long longestStreakCharterWorkPackageRadarRes = VTSCharterWorkPackageJob.longestStreakCharterWorkPackageRadar(new ArrayList<>(List.of(units * 5L + 38L, units * 5L + 39L, units * 4L + 38L, units * 3L + 31L)), units * 8L + 29L);
        score += longestStreakCharterWorkPackageRadarRes;
        long sampledSumCharterWorkPackageUpgradeRes = VTSCharterWorkPackageJob.sampledSumCharterWorkPackageUpgrade(new ArrayList<>(List.of(units * 9L + 39L, units * 6L + 25L, units * 9L + 9L, units * 7L + 18L)));
        score += sampledSumCharterWorkPackageUpgradeRes;
        long collapseRepeatsCharterWorkPackagePaxRes = VTSCharterWorkPackageJob.collapseRepeatsCharterWorkPackagePax(new ArrayList<>(List.of(units * 8L + 36L, units * 1L + 12L, units * 9L + 11L, units * 4L + 10L, units * 3L + 9L)));
        score += collapseRepeatsCharterWorkPackagePaxRes;
        boolean inspectCharterWorkPackageDispatchOkRes = VTSCharterWorkPackageValidator.inspectCharterWorkPackageDispatchOk(103.7, 408L);
        if (inspectCharterWorkPackageDispatchOkRes) score += 1L;
        String classifyCharterWorkPackageStandTreeRes = VTSCharterWorkPackagePolicy.classifyCharterWorkPackageStandTree(461L, 1725L, 1215L);
        notes = notes + ("/" + classifyCharterWorkPackageStandTreeRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String digestCharterWorkPackageTaxiRes = VTSCharterWorkPackageMapper.digestCharterWorkPackageTaxi((double) units * 3.34 + 14.3, (units % 2L) == 0L);
        notes = notes + ("/" + digestCharterWorkPackageTaxiRes);
        double tripFuelKgCharterWorkPackageCrewRes = VTSCharterWorkPackageCalc.tripFuelKgCharterWorkPackageCrew((double) units * 3.87 + 5.7, (double) units * 2.48 + 22.4, (double) units * 2.86 + 6.1, (double) units * 3.35 + 18.5);
        score += (long) tripFuelKgCharterWorkPackageCrewRes;
        double yieldPerMileCharterWorkPackageGalleyRes = VTSCharterWorkPackageCalc.yieldPerMileCharterWorkPackageGalley((double) units * 1.74 + 9.1, (double) units * 2.64 + 12.1);
        score += (long) yieldPerMileCharterWorkPackageGalleyRes;
        long envelopeSumCharterWorkPackageManifestRes = VTSCharterWorkPackageAdapter.envelopeSumCharterWorkPackageManifest(new ArrayList<>(List.of(units * 6L + 40L, units * 5L + 16L, units * 3L + 25L, units * 3L + 33L)));
        score += envelopeSumCharterWorkPackageManifestRes;
        boolean validateCharterWorkPackageRerouteOkRes = VTSCharterWorkPackageValidator.validateCharterWorkPackageRerouteOk(20.0, 2158L);
        if (validateCharterWorkPackageRerouteOkRes) score += 4L;
        long nextOpenDayCharterWorkPackageFareRes = VTSCharterWorkPackageSchedule.nextOpenDayCharterWorkPackageFare(1254L, new ArrayList<>(List.of(74L, 63L, 58L)));
        score += nextOpenDayCharterWorkPackageFareRes;
        long longestStreakCharterWorkPackageTurnRes = VTSCharterWorkPackageJob.longestStreakCharterWorkPackageTurn(new ArrayList<>(List.of(65L, 26L, 87L, 65L, 88L)), 1271L);
        score += longestStreakCharterWorkPackageTurnRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        String exportCharterWorkPackageCouponSectorRes = VTSCharterWorkPackageMapper.exportCharterWorkPackageCouponSector("A1", (units % 2L) == 0L, (double) units * 3.23 + 20.6);
        notes = notes + ("|" + exportCharterWorkPackageCouponSectorRes);
        String decideCharterWorkPackageMileageMemberRes = VTSCharterWorkPackagePolicy.decideCharterWorkPackageMileageMember(619L, 1718L, false);
        notes = notes + ("/" + decideCharterWorkPackageMileageMemberRes);
        String negotiateCharterWorkPackageStandRes = VTSCharterWorkPackageAdapter.negotiateCharterWorkPackageStand(1987L, "RAMP");
        notes = notes + (";" + negotiateCharterWorkPackageStandRes);
        long freeUnitCharterWorkPackageRes = VTSCharterWorkPackage.freeUnitCharterWorkPackage(2429L, 2700L);
        score += freeUnitCharterWorkPackageRes;
        long overflowCostCharterWorkPackageRes = VTSCharterWorkPackage.overflowCostCharterWorkPackage(units * 5L + 32L, units * 9L + 28L);
        score += overflowCostCharterWorkPackageRes;
        boolean receiveCharterWorkPackageUpliftAcceptsRes = VTSCharterWorkPackageHandler.receiveCharterWorkPackageUpliftAccepts("block", units * 1L + 29L, units * 7L + 28L);
        if (receiveCharterWorkPackageUpliftAcceptsRes) score += 4L;
        long bandIndexCharterWorkPackageRes = VTSCharterWorkPackage.bandIndexCharterWorkPackage(2731L, new ArrayList<>(List.of(14L, 45L, 65L)));
        score += bandIndexCharterWorkPackageRes;
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumCharterWorkPackageRadarRes = VTSCharterWorkPackageJob.sampledSumCharterWorkPackageRadar(new ArrayList<>(List.of(units * 4L + 5L, units * 7L + 20L, units * 5L + 8L)));
        score += sampledSumCharterWorkPackageRadarRes;
        List<Long> rationCharterWorkPackageRes = VTSCharterWorkPackage.rationCharterWorkPackage(new ArrayList<>(List.of(units * 3L + 6L, units * 2L + 27L, units * 3L + 3L, units * 3L + 9L)), units * 9L + 30L);
        score += rationCharterWorkPackageRes.size();
        String negotiateCharterWorkPackageUpliftRes = VTSCharterWorkPackageAdapter.negotiateCharterWorkPackageUplift(2885L, "CLOSED");
        notes = notes + (";" + negotiateCharterWorkPackageUpliftRes);
        String rateCharterWorkPackagePaxScoreRes = VTSCharterWorkPackagePolicy.rateCharterWorkPackagePaxScore(units * 8L + 14L, units * 3L + 38L, units * 5L + 33L);
        notes = notes + (";" + rateCharterWorkPackagePaxScoreRes);
        long missedRunsCharterWorkPackageStandRes = VTSCharterWorkPackageSchedule.missedRunsCharterWorkPackageStand(units * 3L + 8L, units * 1L + 38L);
        score += missedRunsCharterWorkPackageStandRes;
        String exportCharterWorkPackageCouponRes = VTSCharterWorkPackageMapper.exportCharterWorkPackageCoupon((units % 2L) == 0L, (double) units * 2.13 + 7.6);
        notes = notes + ("/" + exportCharterWorkPackageCouponRes);
        String validateCharterWorkPackageDispatchVerdictRes = VTSCharterWorkPackageValidator.validateCharterWorkPackageDispatchVerdict(80.1, 2285L);
        notes = notes + ("/" + validateCharterWorkPackageDispatchVerdictRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        double tripFuelKgCharterWorkPackageBlockRes = VTSCharterWorkPackageCalc.tripFuelKgCharterWorkPackageBlock((double) units * 3.08 + 14.2, (double) units * 2.99 + 13.8, (double) units * 1.81 + 16.8, (double) units * 2.7 + 22.8);
        score += (long) tripFuelKgCharterWorkPackageBlockRes;
        long roundedPriceCharterWorkPackageRes = VTSCharterWorkPackage.roundedPriceCharterWorkPackage(389L, 525L, true);
        score += roundedPriceCharterWorkPackageRes;
        String rateCharterWorkPackageCrewMemberRes = VTSCharterWorkPackagePolicy.rateCharterWorkPackageCrewMember(2688L, 75L, false);
        notes = notes + ("|" + rateCharterWorkPackageCrewMemberRes);
        String digestCharterWorkPackageDispatchRes = VTSCharterWorkPackageMapper.digestCharterWorkPackageDispatch("A1", (double) units * 3.54 + 26.6);
        notes = notes + ("/" + digestCharterWorkPackageDispatchRes);
        String trailCharterWorkPackageRampRes = VTSCharterWorkPackageAuditHook.trailCharterWorkPackageRamp("desk", "batch", 345L, 2857L);
        notes = notes + ("|" + trailCharterWorkPackageRampRes);
        String hysteresisCharterWorkPackageRes = VTSCharterWorkPackage.hysteresisCharterWorkPackage(units * 9L + 24L, caseId + "-a");
        notes = notes + ("|" + hysteresisCharterWorkPackageRes);
        String rateCharterWorkPackageBoardingRes = VTSCharterWorkPackagePolicy.rateCharterWorkPackageBoarding(units * 5L + 33L, units * 8L + 7L, units * 7L + 9L);
        notes = notes + ("|" + rateCharterWorkPackageBoardingRes);
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        double takeoffMassKgCharterWorkPackageHangarRes = VTSCharterWorkPackageCalc.takeoffMassKgCharterWorkPackageHangar((double) units * 3.0 + 29.7, (double) units * 3.22 + 13.5, (double) units * 2.92 + 14.8, (double) units * 1.56 + 24.3);
        score += (long) takeoffMassKgCharterWorkPackageHangarRes;
        String trailCharterWorkPackageRes = VTSCharterWorkPackage.trailCharterWorkPackage(caseId + "-b", caseId + "-d", units * 2L + 31L, units * 1L + 4L);
        notes = notes + ("|" + trailCharterWorkPackageRes);
        long screenCharterWorkPackageCrewMaskRes = VTSCharterWorkPackageValidator.screenCharterWorkPackageCrewMask((double) units * 0.85 + 27.7, units * 5L + 1L);
        score += screenCharterWorkPackageCrewMaskRes;
        List<Long> apportionCharterWorkPackageLinesRes = VTSCharterWorkPackage.apportionCharterWorkPackageLines(10L, new ArrayList<>(List.of(5L, 18L, 36L)));
        score += apportionCharterWorkPackageLinesRes.size();
        long ladderCharterWorkPackageChargeRes = VTSCharterWorkPackage.ladderCharterWorkPackageCharge(units * 1L + 30L, units * 1L + 38L);
        score += ladderCharterWorkPackageChargeRes;
        String decideCharterWorkPackageCouponMemberRes = VTSCharterWorkPackagePolicy.decideCharterWorkPackageCouponMember(2859L, 2314L, true);
        notes = notes + ("|" + decideCharterWorkPackageCouponMemberRes);
        long vetCharterWorkPackageRadarMaskRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageRadarMask((double) units * 3.82 + 8.6, units * 1L + 16L);
        score += vetCharterWorkPackageRadarMaskRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean reactCharterWorkPackageDispatchAcceptsRes = VTSCharterWorkPackageHandler.reactCharterWorkPackageDispatchAccepts("open", units * 2L + 12L, units * 9L + 14L);
        if (reactCharterWorkPackageDispatchAcceptsRes) score += 9L;
        long missedRunsCharterWorkPackageDispatchRes = VTSCharterWorkPackageSchedule.missedRunsCharterWorkPackageDispatch(units * 2L + 5L, units * 2L + 3L);
        score += missedRunsCharterWorkPackageDispatchRes;
        boolean isDueCharterWorkPackageBlockRes = VTSCharterWorkPackageSchedule.isDueCharterWorkPackageBlock(units * 9L + 21L, units * 2L + 4L, units * 8L + 1L);
        if (isDueCharterWorkPackageBlockRes) score += 1L;
        long accrueLateCharterWorkPackageRes = VTSCharterWorkPackage.accrueLateCharterWorkPackage(426L, 2599L);
        score += accrueLateCharterWorkPackageRes;
        double delayCompensationCharterWorkPackageBagRes = VTSCharterWorkPackageCalc.delayCompensationCharterWorkPackageBag((double) units * 1.87 + 3.3, (double) units * 3.37 + 18.7, (double) units * 3.46 + 17.5, (double) units * 1.52 + 3.3, (double) units * 3.45 + 15.7);
        score += (long) delayCompensationCharterWorkPackageBagRes;
        long steppedPenaltyCharterWorkPackageRes = VTSCharterWorkPackage.steppedPenaltyCharterWorkPackage(1951L, 695L);
        score += steppedPenaltyCharterWorkPackageRes;
        String respondCharterWorkPackageCrewRes = VTSCharterWorkPackageHandler.respondCharterWorkPackageCrew("unknown", units * 1L + 6L);
        notes = notes + ("|" + respondCharterWorkPackageCrewRes);
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> tallyBandsCharterWorkPackageTowRes = VTSCharterWorkPackageJob.tallyBandsCharterWorkPackageTow(new ArrayList<>(List.of(units * 8L + 10L, units * 7L + 40L, units * 7L + 11L, units * 6L + 37L, units * 9L + 7L)));
        score += tallyBandsCharterWorkPackageTowRes.size();
        boolean checkCharterWorkPackageStandOkRes = VTSCharterWorkPackageValidator.checkCharterWorkPackageStandOk((double) units * 0.85 + 1.6, units * 8L + 34L);
        if (checkCharterWorkPackageStandOkRes) score += 2L;
        long compoundCharterWorkPackagePenaltyRes = VTSCharterWorkPackage.compoundCharterWorkPackagePenalty(865L, 632L);
        score += compoundCharterWorkPackagePenaltyRes;
        double ancillaryShareCharterWorkPackageBlockRes = VTSCharterWorkPackageCalc.ancillaryShareCharterWorkPackageBlock((double) units * 1.54 + 16.6, (double) units * 1.62 + 28.7);
        score += (long) ancillaryShareCharterWorkPackageBlockRes;
        String checkpointCharterWorkPackageSlottingRes = VTSCharterWorkPackageAuditHook.checkpointCharterWorkPackageSlotting("ops", 2723L);
        notes = notes + ("/" + checkpointCharterWorkPackageSlottingRes);
        long handleCharterWorkPackageSlotAmountRes = VTSCharterWorkPackageHandler.handleCharterWorkPackageSlotAmount("sign", 2189L, 742L);
        score += handleCharterWorkPackageSlotAmountRes;
        boolean vetCharterWorkPackageRadarRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageRadar(76.2, 2132L);
        if (vetCharterWorkPackageRadarRes) score += 3L;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long longestStreakCharterWorkPackageManifestRes = VTSCharterWorkPackageJob.longestStreakCharterWorkPackageManifest(new ArrayList<>(List.of(73L, 63L, 43L)), 1038L);
        score += longestStreakCharterWorkPackageManifestRes;
        List<Long> allocateCharterWorkPackageRes = VTSCharterWorkPackage.allocateCharterWorkPackage(2422L, new ArrayList<>(List.of(50L, 83L, 45L, 28L, 69L)));
        score += allocateCharterWorkPackageRes.size();
        String encodeCharterWorkPackageFareRes = VTSCharterWorkPackageAdapter.encodeCharterWorkPackageFare(734L);
        notes = notes + ("/" + encodeCharterWorkPackageFareRes);
        long backoffCharterWorkPackageRes = VTSCharterWorkPackage.backoffCharterWorkPackage(units * 3L + 30L, units * 2L + 5L, units * 1L + 38L);
        score += backoffCharterWorkPackageRes;
        String stampCharterWorkPackageLoungeRes = VTSCharterWorkPackageAuditHook.stampCharterWorkPackageLounge(caseId + "-c", caseId + "-c", units * 9L + 8L, units * 8L + 40L);
        notes = notes + ("|" + stampCharterWorkPackageLoungeRes);
        String routeCharterWorkPackageRerouteLadderRes = VTSCharterWorkPackagePolicy.routeCharterWorkPackageRerouteLadder(1510L, 2432L);
        notes = notes + ("," + routeCharterWorkPackageRerouteLadderRes);
        long batchCountCharterWorkPackageWeatherRes = VTSCharterWorkPackageJob.batchCountCharterWorkPackageWeather(new ArrayList<>(List.of(13L, 41L, 15L)), 2186L);
        score += batchCountCharterWorkPackageWeatherRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditCharterWorkPackageDispatchRes = VTSCharterWorkPackageAuditHook.auditCharterWorkPackageDispatch(caseId + "-a", caseId + "-b", units * 9L + 21L, units * 3L + 40L);
        notes = notes + ("," + auditCharterWorkPackageDispatchRes);
        long sampledSumCharterWorkPackageStandRes = VTSCharterWorkPackageJob.sampledSumCharterWorkPackageStand(new ArrayList<>(List.of(units * 8L + 12L, units * 9L + 17L, units * 4L + 17L, units * 5L + 10L, units * 8L + 5L)));
        score += sampledSumCharterWorkPackageStandRes;
        long excessCharterWorkPackageDeiceRes = VTSCharterWorkPackageJob.excessCharterWorkPackageDeice(new ArrayList<>(List.of(units * 9L + 32L, units * 5L + 14L, units * 7L + 28L)), units * 6L + 27L);
        score += excessCharterWorkPackageDeiceRes;
        long dominantCharterWorkPackageLineRes = VTSCharterWorkPackage.dominantCharterWorkPackageLine(new ArrayList<>(List.of(units * 2L + 37L, units * 9L + 33L, units * 4L + 34L)), new ArrayList<>(List.of(units * 2L + 19L, units * 2L + 3L, units * 4L + 35L, units * 9L + 9L, units * 6L + 1L)));
        score += dominantCharterWorkPackageLineRes;
        double loadFactorPctCharterWorkPackageRadarRes = VTSCharterWorkPackageCalc.loadFactorPctCharterWorkPackageRadar((double) units * 3.6 + 4.5, (double) units * 2.89 + 7.6);
        score += (long) loadFactorPctCharterWorkPackageRadarRes;
        long countOverCharterWorkPackageRes = VTSCharterWorkPackage.countOverCharterWorkPackage(new ArrayList<>(List.of(23L, 34L, 15L, 41L, 31L)), 2752L);
        score += countOverCharterWorkPackageRes;
        boolean vetCharterWorkPackageRampRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageRamp(54.1, 2644L);
        if (vetCharterWorkPackageRampRes) score += 5L;
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        String wrapCharterWorkPackageBagRes = VTSCharterWorkPackageAdapter.wrapCharterWorkPackageBag("MANIFEST", units * 5L + 19L);
        notes = notes + (";" + wrapCharterWorkPackageBagRes);
        String routeCharterWorkPackageRerouteRes = VTSCharterWorkPackagePolicy.routeCharterWorkPackageReroute(2705L, 1289L, 1845L);
        notes = notes + ("," + routeCharterWorkPackageRerouteRes);
        long decodeCharterWorkPackageLoadRes = VTSCharterWorkPackageAdapter.decodeCharterWorkPackageLoad("BLOCK");
        score += decodeCharterWorkPackageLoadRes;
        long parityCharterWorkPackageRes = VTSCharterWorkPackage.parityCharterWorkPackage(units * 6L + 2L);
        score += parityCharterWorkPackageRes;
        String auditCharterWorkPackageRes = VTSCharterWorkPackage.auditCharterWorkPackage("ops", "agent", 875L, 819L);
        notes = notes + (";" + auditCharterWorkPackageRes);
        long collapseRepeatsCharterWorkPackageCabinRes = VTSCharterWorkPackageJob.collapseRepeatsCharterWorkPackageCabin(new ArrayList<>(List.of(units * 5L + 19L, units * 3L + 23L, units * 8L + 9L, units * 1L + 32L, units * 7L + 28L)));
        score += collapseRepeatsCharterWorkPackageCabinRes;
        String encodeCharterWorkPackageGateRes = VTSCharterWorkPackageAdapter.encodeCharterWorkPackageGate(units * 6L + 25L);
        notes = notes + ("|" + encodeCharterWorkPackageGateRes);
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        long penaltyCharterWorkPackageDelayRes = VTSCharterWorkPackage.penaltyCharterWorkPackageDelay(units * 1L + 12L, units * 4L + 1L);
        score += penaltyCharterWorkPackageDelayRes;
        double bagExcessFeeCharterWorkPackageSectorRes = VTSCharterWorkPackageCalc.bagExcessFeeCharterWorkPackageSector((double) units * 1.88 + 3.2, (double) units * 1.89 + 24.2, (double) units * 2.06 + 4.4, (double) units * 1.05 + 4.9);
        score += (long) bagExcessFeeCharterWorkPackageSectorRes;
        long batchCountCharterWorkPackageKioskRes = VTSCharterWorkPackageJob.batchCountCharterWorkPackageKiosk(new ArrayList<>(List.of(5L, 41L, 54L, 38L)), 1109L);
        score += batchCountCharterWorkPackageKioskRes;
        long sampledSumCharterWorkPackageBagRes = VTSCharterWorkPackageJob.sampledSumCharterWorkPackageBag(new ArrayList<>(List.of(units * 4L + 16L, units * 4L + 6L, units * 4L + 2L, units * 1L + 38L)));
        score += sampledSumCharterWorkPackageBagRes;
        String summaryCharterWorkPackageFareRes = VTSCharterWorkPackageMapper.summaryCharterWorkPackageFare("", (double) units * 0.97 + 8.3);
        notes = notes + (";" + summaryCharterWorkPackageFareRes);
        boolean enforceCharterWorkPackageLimitRes = VTSCharterWorkPackage.enforceCharterWorkPackageLimit(49.2, 86.6, 22.7);
        if (enforceCharterWorkPackageLimitRes) score += 3L;
        long batchCountCharterWorkPackageRampRes = VTSCharterWorkPackageJob.batchCountCharterWorkPackageRamp(new ArrayList<>(List.of(18L, 32L, 46L)), 1758L);
        score += batchCountCharterWorkPackageRampRes;
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String summaryCharterWorkPackageLoungeRes = VTSCharterWorkPackageMapper.summaryCharterWorkPackageLounge((double) units * 3.59 + 18.8, (units % 2L) == 0L);
        notes = notes + (";" + summaryCharterWorkPackageLoungeRes);
        long interpolateCharterWorkPackageRes = VTSCharterWorkPackage.interpolateCharterWorkPackage(units * 1L + 5L);
        score += interpolateCharterWorkPackageRes;
        long vetCharterWorkPackageRadarErrorsRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageRadarErrors(45.7, 110L);
        score += vetCharterWorkPackageRadarErrorsRes;
        String windowNowCharterWorkPackageSlottingRes = VTSCharterWorkPackageSchedule.windowNowCharterWorkPackageSlotting(units * 7L + 24L, units * 3L + 18L);
        notes = notes + ("|" + windowNowCharterWorkPackageSlottingRes);
        String negotiateCharterWorkPackageBeltRes = VTSCharterWorkPackageAdapter.negotiateCharterWorkPackageBelt(1570L, "BOARDING");
        notes = notes + ("," + negotiateCharterWorkPackageBeltRes);
        String judgeCharterWorkPackageRampTreeRes = VTSCharterWorkPackagePolicy.judgeCharterWorkPackageRampTree(1072L, 2109L, 2251L);
        notes = notes + ("/" + judgeCharterWorkPackageRampTreeRes);
        long missedRunsCharterWorkPackagePushbackRes = VTSCharterWorkPackageSchedule.missedRunsCharterWorkPackagePushback(2459L, 2988L);
        score += missedRunsCharterWorkPackagePushbackRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleCharterWorkPackageTowWeightRes = VTSCharterWorkPackageHandler.handleCharterWorkPackageTowWeight("weather", units * 4L + 18L, units * 2L + 22L);
        score += handleCharterWorkPackageTowWeightRes;
        long steadyBandCharterWorkPackageRes = VTSCharterWorkPackage.steadyBandCharterWorkPackage(units * 7L + 39L, units * 9L + 17L);
        score += steadyBandCharterWorkPackageRes;
        long respondCharterWorkPackageSectorAmountRes = VTSCharterWorkPackageHandler.respondCharterWorkPackageSectorAmount("unknown", 216L, 2733L);
        score += respondCharterWorkPackageSectorAmountRes;
        double tripFuelKgCharterWorkPackageBoardingRes = VTSCharterWorkPackageCalc.tripFuelKgCharterWorkPackageBoarding((double) units * 1.55 + 13.5, (double) units * 1.94 + 10.3, (double) units * 4.0 + 5.6, (double) units * 2.54 + 2.1);
        score += (long) tripFuelKgCharterWorkPackageBoardingRes;
        String calendarCharterWorkPackageRes = VTSCharterWorkPackage.calendarCharterWorkPackage(units * 8L + 10L, units * 1L + 1L);
        notes = notes + ("," + calendarCharterWorkPackageRes);
        String classifyCharterWorkPackageFuelRes = VTSCharterWorkPackagePolicy.classifyCharterWorkPackageFuel(units * 9L + 22L, units * 4L + 27L, units * 5L + 17L);
        notes = notes + ("/" + classifyCharterWorkPackageFuelRes);
        long nextOpenDayCharterWorkPackageDispatchRes = VTSCharterWorkPackageSchedule.nextOpenDayCharterWorkPackageDispatch(1904L, new ArrayList<>(List.of(86L, 53L, 25L, 83L)));
        score += nextOpenDayCharterWorkPackageDispatchRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        double deiceFluidLitresCharterWorkPackageCrewRes = VTSCharterWorkPackageCalc.deiceFluidLitresCharterWorkPackageCrew((double) units * 0.81 + 22.9, (double) units * 2.92 + 22.6, (double) units * 2.87 + 18.4);
        score += (long) deiceFluidLitresCharterWorkPackageCrewRes;
        long runningBalanceCharterWorkPackageBeltRes = VTSCharterWorkPackageJob.runningBalanceCharterWorkPackageBelt(new ArrayList<>(List.of(units * 8L + 24L, units * 9L + 6L, units * 8L + 19L, units * 8L + 40L, units * 6L + 13L)), units * 7L + 11L);
        score += runningBalanceCharterWorkPackageBeltRes;
        long modularCharterWorkPackageKeyRes = VTSCharterWorkPackage.modularCharterWorkPackageKey(709L);
        score += modularCharterWorkPackageKeyRes;
        boolean inspectCharterWorkPackageConnectRes = VTSCharterWorkPackageValidator.inspectCharterWorkPackageConnect(113.3, 1534L);
        if (inspectCharterWorkPackageConnectRes) score += 4L;
        long vetCharterWorkPackageStandErrorsRes = VTSCharterWorkPackageValidator.vetCharterWorkPackageStandErrors(104.5, 740L);
        score += vetCharterWorkPackageStandErrorsRes;
        String windowForCharterWorkPackageRes = VTSCharterWorkPackage.windowForCharterWorkPackage(units * 2L + 36L, units * 8L + 16L);
        notes = notes + (";" + windowForCharterWorkPackageRes);
        String judgeCharterWorkPackageUpliftScoreRes = VTSCharterWorkPackagePolicy.judgeCharterWorkPackageUpliftScore(878L, 369L, 430L);
        notes = notes + ("/" + judgeCharterWorkPackageUpliftScoreRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // CharterWorkPackage review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long missedRunsCharterWorkPackageLoadRes = VTSCharterWorkPackageSchedule.missedRunsCharterWorkPackageLoad(units * 5L + 21L, units * 2L + 6L);
        score += missedRunsCharterWorkPackageLoadRes;
        long prorateCharterWorkPackageDaysRes = VTSCharterWorkPackage.prorateCharterWorkPackageDays(1740L, 748L, 1214L);
        score += prorateCharterWorkPackageDaysRes;
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewCharterWorkPackage(String caseId, long units) {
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
