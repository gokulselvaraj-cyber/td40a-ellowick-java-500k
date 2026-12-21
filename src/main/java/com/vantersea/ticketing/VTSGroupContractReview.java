package com.vantersea.ticketing;

import java.util.ArrayList;
import java.util.List;

/** Nightly review of one GroupContract: runs every rule and layer of the entity in steps. */
public final class VTSGroupContractReview {
    private VTSGroupContractReview() {}

    // GroupContract review, step 1
    public static String stage1(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean absorbGroupContractRadarAcceptsRes = VTSGroupContractHandler.absorbGroupContractRadarAccepts("unknown", units * 7L + 19L, units * 7L + 11L);
        if (absorbGroupContractRadarAcceptsRes) score += 9L;
        long spreadOfGroupContractTaxiRes = VTSGroupContractJob.spreadOfGroupContractTaxi(new ArrayList<>(List.of(units * 8L + 37L, units * 6L + 38L, units * 1L + 7L, units * 1L + 34L, units * 6L + 34L)));
        score += spreadOfGroupContractTaxiRes;
        String exportGroupContractDeiceRes = VTSGroupContractMapper.exportGroupContractDeice(units * 7L + 24L, units * 4L + 11L, units * 8L + 6L);
        notes = notes + ("/" + exportGroupContractDeiceRes);
        String labelGroupContractRerouteRes = VTSGroupContractMapper.labelGroupContractReroute(units * 6L + 18L, units * 8L + 34L);
        notes = notes + ("|" + labelGroupContractRerouteRes);
        long nextOpenDayGroupContractMealRes = VTSGroupContractSchedule.nextOpenDayGroupContractMeal(2461L, new ArrayList<>(List.of(26L, 57L, 80L, 32L)));
        score += nextOpenDayGroupContractMealRes;
        String windowNowGroupContractStandRes = VTSGroupContractSchedule.windowNowGroupContractStand(units * 9L + 28L, units * 4L + 30L);
        notes = notes + ("|" + windowNowGroupContractStandRes);
        boolean screenGroupContractTaxiOkRes = VTSGroupContractValidator.screenGroupContractTaxiOk(88L, 1900L, 1777L);
        if (screenGroupContractTaxiOkRes) score += 1L;
        return caseId + "#1:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 2
    public static String stage2(String caseId, long units) {
        long score = units;
        String notes = "";
        long handleGroupContractTowWeightRes = VTSGroupContractHandler.handleGroupContractTowWeight("pallet", units * 9L + 22L, units * 2L + 23L);
        score += handleGroupContractTowWeightRes;
        String severityGroupContractTowRes = VTSGroupContractAuditHook.severityGroupContractTow(caseId + "-a", units * 6L + 28L, units * 9L + 37L);
        notes = notes + ("|" + severityGroupContractTowRes);
        long screenGroupContractBagErrorsRes = VTSGroupContractValidator.screenGroupContractBagErrors(units * 1L + 26L, units * 5L + 39L);
        score += screenGroupContractBagErrorsRes;
        String trailGroupContractBlockRes = VTSGroupContractAuditHook.trailGroupContractBlock(caseId + "-a", caseId + "-a", units * 4L + 4L, units * 3L + 1L);
        notes = notes + ("," + trailGroupContractBlockRes);
        String stampGroupContractGalleyRes = VTSGroupContractAuditHook.stampGroupContractGalley(caseId + "-c", caseId + "-d", units * 5L + 27L, units * 3L + 36L);
        notes = notes + ("|" + stampGroupContractGalleyRes);
        String negotiateGroupContractRadarRes = VTSGroupContractAdapter.negotiateGroupContractRadar(1491L, "NAMED");
        notes = notes + (";" + negotiateGroupContractRadarRes);
        double loadFactorPctGroupContractUpliftRes = VTSGroupContractCalc.loadFactorPctGroupContractUplift((double) units * 2.43 + 8.8, (double) units * 2.36 + 1.4);
        score += (long) loadFactorPctGroupContractUpliftRes;
        return caseId + "#2:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 3
    public static String stage3(String caseId, long units) {
        long score = units;
        String notes = "";
        String vetGroupContractTowVerdictRes = VTSGroupContractValidator.vetGroupContractTowVerdict(2871L, 2919L, 2733L);
        notes = notes + ("|" + vetGroupContractTowVerdictRes);
        long unmatchedGroupContractRes = VTSGroupContract.unmatchedGroupContract(new ArrayList<>(List.of(units * 6L + 15L, units * 2L + 14L, units * 8L + 18L, units * 7L + 11L)), new ArrayList<>(List.of(units * 7L + 39L, units * 1L + 17L, units * 4L + 16L, units * 2L + 36L, units * 2L + 25L)), units * 1L + 14L);
        score += unmatchedGroupContractRes;
        double reserveFuelKgGroupContractMealRes = VTSGroupContractCalc.reserveFuelKgGroupContractMeal((double) units * 2.56 + 20.6, (double) units * 2.87 + 12.0, (double) units * 0.89 + 29.5);
        score += (long) reserveFuelKgGroupContractMealRes;
        double tripFuelKgGroupContractDispatchRes = VTSGroupContractCalc.tripFuelKgGroupContractDispatch((double) units * 0.52 + 12.9, (double) units * 0.75 + 15.8, (double) units * 1.44 + 11.7, (double) units * 0.85 + 23.4);
        score += (long) tripFuelKgGroupContractDispatchRes;
        String judgeGroupContractPalletScoreRes = VTSGroupContractPolicy.judgeGroupContractPalletScore(1123L, 2051L, 194L);
        notes = notes + ("|" + judgeGroupContractPalletScoreRes);
        String decideGroupContractSectorLadderRes = VTSGroupContractPolicy.decideGroupContractSectorLadder(units * 9L + 20L, units * 3L + 36L);
        notes = notes + ("," + decideGroupContractSectorLadderRes);
        long envelopeSumGroupContractUpgradeRes = VTSGroupContractAdapter.envelopeSumGroupContractUpgrade(new ArrayList<>(List.of(units * 9L + 14L, units * 4L + 34L, units * 9L + 21L, units * 3L + 34L)));
        score += envelopeSumGroupContractUpgradeRes;
        return caseId + "#3:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 4
    public static String stage4(String caseId, long units) {
        long score = units;
        String notes = "";
        String labelGroupContractBoardingRes = VTSGroupContractMapper.labelGroupContractBoarding(units * 7L + 12L, units * 3L + 8L);
        notes = notes + ("/" + labelGroupContractBoardingRes);
        long batchCountGroupContractGalleyRes = VTSGroupContractJob.batchCountGroupContractGalley(new ArrayList<>(List.of(24L, 29L, 87L, 19L, 2L)), 1440L);
        score += batchCountGroupContractGalleyRes;
        String negotiateGroupContractUpliftRes = VTSGroupContractAdapter.negotiateGroupContractUplift(1744L, "DISPATCH");
        notes = notes + (";" + negotiateGroupContractUpliftRes);
        double loadFactorPctGroupContractUpgradeRes = VTSGroupContractCalc.loadFactorPctGroupContractUpgrade((double) units * 0.53 + 21.6, (double) units * 3.09 + 11.3);
        score += (long) loadFactorPctGroupContractUpgradeRes;
        long nearestGroupContractPointRes = VTSGroupContract.nearestGroupContractPoint(units * 6L + 15L, new ArrayList<>(List.of(units * 4L + 28L, units * 3L + 16L, units * 9L + 39L)));
        score += nearestGroupContractPointRes;
        String wrapGroupContractGalleyRes = VTSGroupContractAdapter.wrapGroupContractGalley("MEAL", units * 2L + 18L);
        notes = notes + ("|" + wrapGroupContractGalleyRes);
        String classifyGroupContractTowScoreRes = VTSGroupContractPolicy.classifyGroupContractTowScore(units * 2L + 28L, units * 4L + 21L, units * 9L + 18L);
        notes = notes + ("|" + classifyGroupContractTowScoreRes);
        return caseId + "#4:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 5
    public static String stage5(String caseId, long units) {
        long score = units;
        String notes = "";
        String respondGroupContractPalletStrictRes = VTSGroupContractHandler.respondGroupContractPalletStrict("sign", 305L, 11L);
        notes = notes + (";" + respondGroupContractPalletStrictRes);
        String decideGroupContractWeatherLadderRes = VTSGroupContractPolicy.decideGroupContractWeatherLadder(729L, 2470L);
        notes = notes + ("," + decideGroupContractWeatherLadderRes);
        long collapseRepeatsGroupContractCouponRes = VTSGroupContractJob.collapseRepeatsGroupContractCoupon(new ArrayList<>(List.of(units * 4L + 8L, units * 3L + 39L, units * 2L + 22L, units * 4L + 9L, units * 2L + 12L)));
        score += collapseRepeatsGroupContractCouponRes;
        boolean vetGroupContractPushbackOkRes = VTSGroupContractValidator.vetGroupContractPushbackOk(954L, 1012L);
        if (vetGroupContractPushbackOkRes) score += 3L;
        long sampledSumGroupContractSlotRes = VTSGroupContractJob.sampledSumGroupContractSlot(new ArrayList<>(List.of(units * 5L + 12L, units * 5L + 14L, units * 6L + 18L, units * 4L + 10L)));
        score += sampledSumGroupContractSlotRes;
        boolean canProcessGroupContractRes = VTSGroupContract.canProcessGroupContract(1258L, 808L, 973L);
        if (canProcessGroupContractRes) score += 4L;
        long absorbGroupContractWeatherAmountRes = VTSGroupContractHandler.absorbGroupContractWeatherAmount("unknown", 731L, 2496L);
        score += absorbGroupContractWeatherAmountRes;
        return caseId + "#5:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 6
    public static String stage6(String caseId, long units) {
        long score = units;
        String notes = "";
        long sampledSumGroupContractManifestRes = VTSGroupContractJob.sampledSumGroupContractManifest(new ArrayList<>(List.of(units * 1L + 15L, units * 7L + 23L, units * 7L + 39L, units * 9L + 25L)));
        score += sampledSumGroupContractManifestRes;
        boolean isEligibleGroupContractRes = VTSGroupContract.isEligibleGroupContract(units * 1L + 10L, units * 2L + 25L, units * 7L + 38L);
        if (isEligibleGroupContractRes) score += 8L;
        String windowForGroupContractRes = VTSGroupContract.windowForGroupContract(units * 3L + 26L, units * 3L + 6L);
        notes = notes + ("," + windowForGroupContractRes);
        long bucketGroupContractRes = VTSGroupContract.bucketGroupContract(349L, 161L);
        score += bucketGroupContractRes;
        List<Long> tallyBandsGroupContractGalleyRes = VTSGroupContractJob.tallyBandsGroupContractGalley(new ArrayList<>(List.of(units * 8L + 16L, units * 2L + 3L, units * 2L + 40L)));
        score += tallyBandsGroupContractGalleyRes.size();
        double delayCompensationGroupContractBoardingRes = VTSGroupContractCalc.delayCompensationGroupContractBoarding((double) units * 1.33 + 13.2, (double) units * 3.92 + 8.7, (double) units * 2.27 + 5.7, (double) units * 1.89 + 22.1, (double) units * 3.19 + 10.9);
        score += (long) delayCompensationGroupContractBoardingRes;
        long bandIndexGroupContractRes = VTSGroupContract.bandIndexGroupContract(897L, new ArrayList<>(List.of(14L, 39L, 58L, 26L, 9L)));
        score += bandIndexGroupContractRes;
        return caseId + "#6:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 7
    public static String stage7(String caseId, long units) {
        long score = units;
        String notes = "";
        long approvalForGroupContractRes = VTSGroupContract.approvalForGroupContract(units * 2L + 29L, units * 8L + 19L);
        score += approvalForGroupContractRes;
        String inspectGroupContractLoadVerdictRes = VTSGroupContractValidator.inspectGroupContractLoadVerdict(670L, 379L);
        notes = notes + ("|" + inspectGroupContractLoadVerdictRes);
        List<Long> allocateGroupContractRes = VTSGroupContract.allocateGroupContract(2565L, new ArrayList<>(List.of(9L, 29L, 65L, 36L)));
        score += allocateGroupContractRes.size();
        boolean respondGroupContractFareAcceptsRes = VTSGroupContractHandler.respondGroupContractFareAccepts("unknown", 1489L, 625L);
        if (respondGroupContractFareAcceptsRes) score += 6L;
        long checkDigitGroupContractRes = VTSGroupContract.checkDigitGroupContract(2987L);
        score += checkDigitGroupContractRes;
        long trimmedAverageGroupContractRes = VTSGroupContract.trimmedAverageGroupContract(new ArrayList<>(List.of(70L, 9L, 46L, 62L)), new ArrayList<>(List.of(21L, 62L, 9L)));
        score += trimmedAverageGroupContractRes;
        double turnBufferMinGroupContractBlockRes = VTSGroupContractCalc.turnBufferMinGroupContractBlock((double) units * 2.84 + 18.5, (double) units * 0.91 + 16.5, (double) units * 1.27 + 19.5, (double) units * 2.67 + 8.2);
        score += (long) turnBufferMinGroupContractBlockRes;
        return caseId + "#7:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 8
    public static String stage8(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenGroupContractCargoNotesRes = VTSGroupContractValidator.screenGroupContractCargoNotes(2905L, 2565L, 2642L);
        notes = notes + ("," + screenGroupContractCargoNotesRes);
        String inspectGroupContractSectorNotesRes = VTSGroupContractValidator.inspectGroupContractSectorNotes(1408L, 2142L);
        notes = notes + ("|" + inspectGroupContractSectorNotesRes);
        String trailGroupContractLoadRes = VTSGroupContractAuditHook.trailGroupContractLoad("batch", "agent", 170L, 856L);
        notes = notes + ("/" + trailGroupContractLoadRes);
        double turnBufferMinGroupContractKioskRes = VTSGroupContractCalc.turnBufferMinGroupContractKiosk((double) units * 2.63 + 28.6, (double) units * 2.85 + 15.6, (double) units * 2.12 + 24.6, (double) units * 1.47 + 1.6);
        score += (long) turnBufferMinGroupContractKioskRes;
        long splitGroupContractFeeRes = VTSGroupContract.splitGroupContractFee(units * 6L + 26L, units * 8L + 14L, units * 7L + 40L);
        score += splitGroupContractFeeRes;
        String summaryGroupContractBagRes = VTSGroupContractMapper.summaryGroupContractBag(units * 2L + 18L, units * 9L + 28L, units * 5L + 26L);
        notes = notes + ("|" + summaryGroupContractBagRes);
        String gradeGroupContractCabinTreeRes = VTSGroupContractPolicy.gradeGroupContractCabinTree(units * 5L + 4L, units * 1L + 6L, units * 8L + 26L);
        notes = notes + ("/" + gradeGroupContractCabinTreeRes);
        return caseId + "#8:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 9
    public static String stage9(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean vetGroupContractBoardingOkRes = VTSGroupContractValidator.vetGroupContractBoardingOk(units * 2L + 36L, units * 5L + 7L);
        if (vetGroupContractBoardingOkRes) score += 8L;
        String gradeGroupContractCouponTreeRes = VTSGroupContractPolicy.gradeGroupContractCouponTree(units * 6L + 27L, units * 7L + 35L, units * 7L + 12L);
        notes = notes + ("," + gradeGroupContractCouponTreeRes);
        long vetGroupContractSectorErrorsRes = VTSGroupContractValidator.vetGroupContractSectorErrors(units * 4L + 36L, units * 3L + 7L);
        score += vetGroupContractSectorErrorsRes;
        List<Long> apportionGroupContractLinesRes = VTSGroupContract.apportionGroupContractLines(1316L, new ArrayList<>(List.of(87L, 43L, 13L, 42L)));
        score += apportionGroupContractLinesRes.size();
        long luhnGroupContractReferenceRes = VTSGroupContract.luhnGroupContractReference(units * 4L + 9L);
        score += luhnGroupContractReferenceRes;
        long compoundGroupContractPenaltyRes = VTSGroupContract.compoundGroupContractPenalty(units * 1L + 35L, units * 9L + 9L);
        score += compoundGroupContractPenaltyRes;
        long headroomGroupContractRes = VTSGroupContract.headroomGroupContract(2172L, 2834L);
        score += headroomGroupContractRes;
        return caseId + "#9:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 10
    public static String stage10(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowGroupContractDeiceRes = VTSGroupContractSchedule.windowNowGroupContractDeice(units * 8L + 3L, units * 2L + 31L);
        notes = notes + (";" + windowNowGroupContractDeiceRes);
        long sampledSumGroupContractMileageRes = VTSGroupContractJob.sampledSumGroupContractMileage(new ArrayList<>(List.of(units * 8L + 5L, units * 2L + 1L, units * 6L + 21L, units * 6L + 33L, units * 6L + 35L)));
        score += sampledSumGroupContractMileageRes;
        long longestStreakGroupContractBagRes = VTSGroupContractJob.longestStreakGroupContractBag(new ArrayList<>(List.of(units * 6L + 30L, units * 6L + 28L, units * 4L + 35L)), units * 5L + 3L);
        score += longestStreakGroupContractBagRes;
        String encodeGroupContractDeiceRes = VTSGroupContractAdapter.encodeGroupContractDeice(2759L);
        notes = notes + ("," + encodeGroupContractDeiceRes);
        long apportionGroupContractRes = VTSGroupContract.apportionGroupContract(2467L, 2608L, 2977L);
        score += apportionGroupContractRes;
        long runningBalanceGroupContractRerouteRes = VTSGroupContractJob.runningBalanceGroupContractReroute(new ArrayList<>(List.of(units * 4L + 2L, units * 5L + 4L, units * 1L + 17L)), units * 8L + 25L);
        score += runningBalanceGroupContractRerouteRes;
        String stateOfServiceGroupContractRes = VTSGroupContract.stateOfServiceGroupContract(units * 1L + 35L, units * 7L + 15L);
        notes = notes + ("/" + stateOfServiceGroupContractRes);
        return caseId + "#10:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 11
    public static String stage11(String caseId, long units) {
        long score = units;
        String notes = "";
        String auditGroupContractSlotRes = VTSGroupContractAuditHook.auditGroupContractSlot(caseId + "-a", caseId + "-d", units * 9L + 24L, units * 3L + 33L);
        notes = notes + ("|" + auditGroupContractSlotRes);
        double loadFactorPctGroupContractLoadRes = VTSGroupContractCalc.loadFactorPctGroupContractLoad((double) units * 3.22 + 25.8, (double) units * 1.87 + 21.6);
        score += (long) loadFactorPctGroupContractLoadRes;
        String hysteresisGroupContractRes = VTSGroupContract.hysteresisGroupContract(units * 9L + 5L, caseId + "-d");
        notes = notes + ("|" + hysteresisGroupContractRes);
        long respondGroupContractRampAmountRes = VTSGroupContractHandler.respondGroupContractRampAmount("slot", 1065L, 1412L);
        score += respondGroupContractRampAmountRes;
        String negotiateGroupContractTaxiRes = VTSGroupContractAdapter.negotiateGroupContractTaxi(2364L, "KIOSK");
        notes = notes + ("|" + negotiateGroupContractTaxiRes);
        double tripFuelKgGroupContractCabinRes = VTSGroupContractCalc.tripFuelKgGroupContractCabin((double) units * 1.63 + 12.6, (double) units * 3.55 + 4.8, (double) units * 3.24 + 10.4, (double) units * 1.38 + 7.3);
        score += (long) tripFuelKgGroupContractCabinRes;
        long netDifferenceGroupContractRes = VTSGroupContract.netDifferenceGroupContract(new ArrayList<>(List.of(units * 3L + 5L, units * 6L + 7L, units * 1L + 12L)), new ArrayList<>(List.of(units * 1L + 38L, units * 8L + 37L, units * 4L + 5L)), units * 2L + 22L);
        score += netDifferenceGroupContractRes;
        return caseId + "#11:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 12
    public static String stage12(String caseId, long units) {
        long score = units;
        String notes = "";
        List<Long> chunkByLoadGroupContractUpliftRes = VTSGroupContractJob.chunkByLoadGroupContractUplift(new ArrayList<>(List.of(67L, 15L, 57L, 37L, 68L)), 2993L);
        score += chunkByLoadGroupContractUpliftRes.size();
        long batchCountGroupContractCargoRes = VTSGroupContractJob.batchCountGroupContractCargo(new ArrayList<>(List.of(29L, 48L, 49L, 54L, 81L)), 1963L);
        score += batchCountGroupContractCargoRes;
        String judgeGroupContractFareMemberRes = VTSGroupContractPolicy.judgeGroupContractFareMember(1038L, 2719L, false);
        notes = notes + ("/" + judgeGroupContractFareMemberRes);
        String digestGroupContractSlotRes = VTSGroupContractMapper.digestGroupContractSlot(units * 9L + 38L, units * 9L + 8L);
        notes = notes + (";" + digestGroupContractSlotRes);
        long countSwitchesGroupContractRes = VTSGroupContract.countSwitchesGroupContract(new ArrayList<>(List.of(units * 7L + 27L, units * 7L + 25L, units * 1L + 26L)));
        score += countSwitchesGroupContractRes;
        String encodeGroupContractPushbackRes = VTSGroupContractAdapter.encodeGroupContractPushback(units * 9L + 36L);
        notes = notes + ("," + encodeGroupContractPushbackRes);
        String windowNowGroupContractMileageRes = VTSGroupContractSchedule.windowNowGroupContractMileage(units * 9L + 22L, units * 4L + 1L);
        notes = notes + (";" + windowNowGroupContractMileageRes);
        return caseId + "#12:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 13
    public static String stage13(String caseId, long units) {
        long score = units;
        String notes = "";
        String routeGroupContractSectorScoreRes = VTSGroupContractPolicy.routeGroupContractSectorScore(2004L, 1161L, 2848L);
        notes = notes + ("|" + routeGroupContractSectorScoreRes);
        String gradeGroupContractWeatherRes = VTSGroupContractPolicy.gradeGroupContractWeather(1232L, 454L, 2518L);
        notes = notes + ("/" + gradeGroupContractWeatherRes);
        long nextRunGroupContractKioskRes = VTSGroupContractSchedule.nextRunGroupContractKiosk(units * 1L + 2L);
        score += nextRunGroupContractKioskRes;
        long trendGroupContractOutlookRes = VTSGroupContract.trendGroupContractOutlook(new ArrayList<>(List.of(26L, 41L, 45L)), 1989L);
        score += trendGroupContractOutlookRes;
        long excessGroupContractDeiceRes = VTSGroupContractJob.excessGroupContractDeice(new ArrayList<>(List.of(78L, 81L, 73L)), 660L);
        score += excessGroupContractDeiceRes;
        long runningBalanceGroupContractBoardingRes = VTSGroupContractJob.runningBalanceGroupContractBoarding(new ArrayList<>(List.of(units * 6L + 2L, units * 9L + 25L, units * 3L + 30L, units * 1L + 11L, units * 1L + 30L)), units * 9L + 24L);
        score += runningBalanceGroupContractBoardingRes;
        String judgeGroupContractTurnTreeRes = VTSGroupContractPolicy.judgeGroupContractTurnTree(units * 7L + 34L, units * 5L + 27L, units * 2L + 2L);
        notes = notes + ("," + judgeGroupContractTurnTreeRes);
        return caseId + "#13:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 14
    public static String stage14(String caseId, long units) {
        long score = units;
        String notes = "";
        long rankGroupContractRes = VTSGroupContract.rankGroupContract(units * 3L + 14L, units * 3L + 14L, units * 5L + 11L, (units % 2L) == 0L);
        score += rankGroupContractRes;
        String exportGroupContractApronRes = VTSGroupContractMapper.exportGroupContractApron(units * 1L + 7L, units * 3L + 28L, units * 6L + 25L);
        notes = notes + (";" + exportGroupContractApronRes);
        long staggerGroupContractRes = VTSGroupContract.staggerGroupContract(units * 4L + 12L, units * 1L + 29L, units * 2L + 6L);
        score += staggerGroupContractRes;
        long steppedPenaltyGroupContractRes = VTSGroupContract.steppedPenaltyGroupContract(2368L, 814L);
        score += steppedPenaltyGroupContractRes;
        String gradeGroupContractGalleyLadderRes = VTSGroupContractPolicy.gradeGroupContractGalleyLadder(units * 6L + 28L, units * 7L + 40L);
        notes = notes + ("|" + gradeGroupContractGalleyLadderRes);
        String rateGroupContractLoadLadderRes = VTSGroupContractPolicy.rateGroupContractLoadLadder(416L, 2472L);
        notes = notes + ("|" + rateGroupContractLoadLadderRes);
        long inspectGroupContractPushbackMaskRes = VTSGroupContractValidator.inspectGroupContractPushbackMask(units * 4L + 7L, units * 5L + 16L);
        score += inspectGroupContractPushbackMaskRes;
        return caseId + "#14:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 15
    public static String stage15(String caseId, long units) {
        long score = units;
        String notes = "";
        long spreadOfGroupContractKioskRes = VTSGroupContractJob.spreadOfGroupContractKiosk(new ArrayList<>(List.of(units * 1L + 4L, units * 1L + 2L, units * 8L + 38L, units * 9L + 13L)));
        score += spreadOfGroupContractKioskRes;
        long screenGroupContractGateMaskRes = VTSGroupContractValidator.screenGroupContractGateMask(2552L, 1281L);
        score += screenGroupContractGateMaskRes;
        long missedRunsGroupContractSlottingRes = VTSGroupContractSchedule.missedRunsGroupContractSlotting(1162L, 2572L);
        score += missedRunsGroupContractSlottingRes;
        String labelGroupContractMileageRes = VTSGroupContractMapper.labelGroupContractMileage(units * 3L + 3L, units * 6L + 39L, units * 4L + 22L);
        notes = notes + (";" + labelGroupContractMileageRes);
        String validateGroupContractSectorVerdictRes = VTSGroupContractValidator.validateGroupContractSectorVerdict(2852L, 1712L, 2267L);
        notes = notes + ("|" + validateGroupContractSectorVerdictRes);
        boolean absorbGroupContractDispatchAcceptsRes = VTSGroupContractHandler.absorbGroupContractDispatchAccepts("decline", 2421L, 2109L);
        if (absorbGroupContractDispatchAcceptsRes) score += 9L;
        double tripFuelKgGroupContractLoadRes = VTSGroupContractCalc.tripFuelKgGroupContractLoad((double) units * 3.22 + 24.7, (double) units * 1.97 + 18.4, (double) units * 2.67 + 19.4, (double) units * 3.62 + 13.9);
        score += (long) tripFuelKgGroupContractLoadRes;
        return caseId + "#15:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 16
    public static String stage16(String caseId, long units) {
        long score = units;
        String notes = "";
        String screenGroupContractCabinNotesRes = VTSGroupContractValidator.screenGroupContractCabinNotes(units * 1L + 22L, units * 9L + 17L);
        notes = notes + ("," + screenGroupContractCabinNotesRes);
        String viewGroupContractUpliftRes = VTSGroupContractMapper.viewGroupContractUplift(units * 6L + 31L, units * 8L + 38L, units * 2L + 6L);
        notes = notes + ("," + viewGroupContractUpliftRes);
        String negotiateGroupContractUpliftTaxiRes = VTSGroupContractAdapter.negotiateGroupContractUpliftTaxi(2009L, "CREW");
        notes = notes + (";" + negotiateGroupContractUpliftTaxiRes);
        long screenGroupContractDispatchErrorsRes = VTSGroupContractValidator.screenGroupContractDispatchErrors(units * 2L + 32L, units * 5L + 8L, units * 4L + 3L);
        score += screenGroupContractDispatchErrorsRes;
        double takeoffMassKgGroupContractMileageRes = VTSGroupContractCalc.takeoffMassKgGroupContractMileage((double) units * 3.56 + 16.4, (double) units * 3.24 + 7.1, (double) units * 2.73 + 8.1, (double) units * 1.71 + 18.9);
        score += (long) takeoffMassKgGroupContractMileageRes;
        String classifyGroupContractHoldRadarRes = VTSGroupContractPolicy.classifyGroupContractHoldRadar(1268L, 1723L, 2908L);
        notes = notes + (";" + classifyGroupContractHoldRadarRes);
        long excessGroupContractUpgradeRes = VTSGroupContractJob.excessGroupContractUpgrade(new ArrayList<>(List.of(units * 6L + 24L, units * 7L + 28L, units * 6L + 3L)), units * 6L + 37L);
        score += excessGroupContractUpgradeRes;
        return caseId + "#16:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 17
    public static String stage17(String caseId, long units) {
        long score = units;
        String notes = "";
        long stepsPassedGroupContractRes = VTSGroupContract.stepsPassedGroupContract(units * 5L + 29L, new ArrayList<>(List.of(units * 3L + 12L, units * 2L + 23L, units * 5L + 38L, units * 4L + 18L, units * 5L + 16L)));
        score += stepsPassedGroupContractRes;
        boolean checkGroupContractHoldRes = VTSGroupContractValidator.checkGroupContractHold(256L, 1355L);
        if (checkGroupContractHoldRes) score += 3L;
        String severityGroupContractLoungeRes = VTSGroupContractAuditHook.severityGroupContractLounge(caseId + "-c", units * 3L + 24L, units * 3L + 21L);
        notes = notes + (";" + severityGroupContractLoungeRes);
        String judgeGroupContractFareTreeRes = VTSGroupContractPolicy.judgeGroupContractFareTree(units * 5L + 32L, units * 3L + 12L, units * 9L + 2L);
        notes = notes + ("," + judgeGroupContractFareTreeRes);
        double crewDutyHoursGroupContractSlottingRes = VTSGroupContractCalc.crewDutyHoursGroupContractSlotting((double) units * 1.18 + 19.4, (double) units * 0.94 + 28.2, (double) units * 2.8 + 4.3);
        score += (long) crewDutyHoursGroupContractSlottingRes;
        double bagExcessFeeGroupContractUpgradeRes = VTSGroupContractCalc.bagExcessFeeGroupContractUpgrade((double) units * 3.15 + 17.5, (double) units * 1.84 + 12.1, (double) units * 1.09 + 10.3, (double) units * 2.68 + 26.0);
        score += (long) bagExcessFeeGroupContractUpgradeRes;
        long ladderGroupContractChargeRes = VTSGroupContract.ladderGroupContractCharge(units * 3L + 32L, units * 5L + 20L);
        score += ladderGroupContractChargeRes;
        return caseId + "#17:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 18
    public static String stage18(String caseId, long units) {
        long score = units;
        String notes = "";
        long excessGroupContractCabinRes = VTSGroupContractJob.excessGroupContractCabin(new ArrayList<>(List.of(22L, 70L, 72L)), 2613L);
        score += excessGroupContractCabinRes;
        long decodeGroupContractPushbackRes = VTSGroupContractAdapter.decodeGroupContractPushback("SECTOR");
        score += decodeGroupContractPushbackRes;
        List<Long> chunkByLoadGroupContractDeiceRes = VTSGroupContractJob.chunkByLoadGroupContractDeice(new ArrayList<>(List.of(units * 1L + 32L, units * 4L + 6L, units * 8L + 32L, units * 2L + 7L)), units * 1L + 35L);
        score += chunkByLoadGroupContractDeiceRes.size();
        List<Long> chunkByLoadGroupContractFareRes = VTSGroupContractJob.chunkByLoadGroupContractFare(new ArrayList<>(List.of(40L, 26L, 32L)), 990L);
        score += chunkByLoadGroupContractFareRes.size();
        double delayCompensationGroupContractRadarRes = VTSGroupContractCalc.delayCompensationGroupContractRadar((double) units * 0.81 + 29.1, (double) units * 3.79 + 12.6, (double) units * 2.09 + 23.7, (double) units * 3.72 + 22.8, (double) units * 2.42 + 11.4);
        score += (long) delayCompensationGroupContractRadarRes;
        String calendarGroupContractRes = VTSGroupContract.calendarGroupContract(units * 2L + 27L, units * 4L + 13L);
        notes = notes + ("/" + calendarGroupContractRes);
        long spreadOfGroupContractPushbackRes = VTSGroupContractJob.spreadOfGroupContractPushback(new ArrayList<>(List.of(units * 8L + 10L, units * 4L + 11L, units * 8L + 27L, units * 2L + 23L)));
        score += spreadOfGroupContractPushbackRes;
        return caseId + "#18:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 19
    public static String stage19(String caseId, long units) {
        long score = units;
        String notes = "";
        String windowNowGroupContractBeltRes = VTSGroupContractSchedule.windowNowGroupContractBelt(units * 5L + 29L, units * 2L + 32L);
        notes = notes + (";" + windowNowGroupContractBeltRes);
        String judgeGroupContractStandLadderRes = VTSGroupContractPolicy.judgeGroupContractStandLadder(units * 2L + 2L, units * 1L + 2L);
        notes = notes + ("," + judgeGroupContractStandLadderRes);
        String wrapGroupContractUpliftRes = VTSGroupContractAdapter.wrapGroupContractUplift("??", 2956L);
        notes = notes + ("/" + wrapGroupContractUpliftRes);
        long envelopeSumGroupContractBlockRes = VTSGroupContractAdapter.envelopeSumGroupContractBlock(new ArrayList<>(List.of(units * 9L + 4L, units * 8L + 35L, units * 4L + 2L, units * 1L + 15L)));
        score += envelopeSumGroupContractBlockRes;
        long pointsLoadingGroupContractRes = VTSGroupContract.pointsLoadingGroupContract(2579L, 2166L);
        score += pointsLoadingGroupContractRes;
        boolean receiveGroupContractTurnAcceptsRes = VTSGroupContractHandler.receiveGroupContractTurnAccepts("sign", units * 4L + 30L, units * 4L + 1L);
        if (receiveGroupContractTurnAcceptsRes) score += 2L;
        String classifyGroupContractRadarMemberRes = VTSGroupContractPolicy.classifyGroupContractRadarMember(806L, 680L, false);
        notes = notes + (";" + classifyGroupContractRadarMemberRes);
        return caseId + "#19:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 20
    public static String stage20(String caseId, long units) {
        long score = units;
        String notes = "";
        boolean isDueGroupContractGateRes = VTSGroupContractSchedule.isDueGroupContractGate(2809L, 1040L, 1871L);
        if (isDueGroupContractGateRes) score += 4L;
        long weighGroupContractPriorityRes = VTSGroupContract.weighGroupContractPriority(units * 2L + 37L, units * 8L + 34L, units * 4L + 17L, (units % 2L) == 1L);
        score += weighGroupContractPriorityRes;
        String classifyGroupContractHoldRes = VTSGroupContractPolicy.classifyGroupContractHold(units * 8L + 14L, units * 9L + 25L, units * 4L + 36L);
        notes = notes + ("," + classifyGroupContractHoldRes);
        double tripFuelKgGroupContractLoungeRes = VTSGroupContractCalc.tripFuelKgGroupContractLounge((double) units * 0.61 + 1.6, (double) units * 3.55 + 6.3, (double) units * 1.63 + 21.0, (double) units * 3.74 + 8.1);
        score += (long) tripFuelKgGroupContractLoungeRes;
        long envelopeSumGroupContractSectorRes = VTSGroupContractAdapter.envelopeSumGroupContractSector(new ArrayList<>(List.of(units * 9L + 15L, units * 9L + 32L, units * 9L + 10L, units * 4L + 30L, units * 2L + 17L)));
        score += envelopeSumGroupContractSectorRes;
        boolean isDueGroupContractLoadRes = VTSGroupContractSchedule.isDueGroupContractLoad(352L, 540L, 2442L);
        if (isDueGroupContractLoadRes) score += 4L;
        long absorbGroupContractApronAmountRes = VTSGroupContractHandler.absorbGroupContractApronAmount("lounge", 1250L, 2016L);
        score += absorbGroupContractApronAmountRes;
        return caseId + "#20:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 21
    public static String stage21(String caseId, long units) {
        long score = units;
        String notes = "";
        String negotiateGroupContractStandRes = VTSGroupContractAdapter.negotiateGroupContractStand(1165L, "MEAL");
        notes = notes + (";" + negotiateGroupContractStandRes);
        long nextOpenDayGroupContractDeiceRes = VTSGroupContractSchedule.nextOpenDayGroupContractDeice(149L, new ArrayList<>(List.of(39L, 89L, 64L, 13L)));
        score += nextOpenDayGroupContractDeiceRes;
        long averageGroupContractWeightedRes = VTSGroupContract.averageGroupContractWeighted(new ArrayList<>(List.of(70L, 87L, 9L)), new ArrayList<>(List.of(57L, 19L, 35L)));
        score += averageGroupContractWeightedRes;
        long nextRunGroupContractGateRes = VTSGroupContractSchedule.nextRunGroupContractGate(units * 1L + 24L);
        score += nextRunGroupContractGateRes;
        long fairShareGroupContractRes = VTSGroupContract.fairShareGroupContract(units * 8L + 19L, units * 1L + 17L);
        score += fairShareGroupContractRes;
        long sampledSumGroupContractGateRes = VTSGroupContractJob.sampledSumGroupContractGate(new ArrayList<>(List.of(units * 7L + 2L, units * 3L + 35L, units * 7L + 22L, units * 1L + 23L)));
        score += sampledSumGroupContractGateRes;
        String checkpointGroupContractFareRes = VTSGroupContractAuditHook.checkpointGroupContractFare("desk", 2325L);
        notes = notes + ("|" + checkpointGroupContractFareRes);
        return caseId + "#21:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 22
    public static String stage22(String caseId, long units) {
        long score = units;
        String notes = "";
        String viewGroupContractUpgradeRes = VTSGroupContractMapper.viewGroupContractUpgrade(units * 6L + 4L, units * 2L + 24L);
        notes = notes + (";" + viewGroupContractUpgradeRes);
        long absorbGroupContractRampAmountRes = VTSGroupContractHandler.absorbGroupContractRampAmount("name", 2848L, 522L);
        score += absorbGroupContractRampAmountRes;
        String auditGroupContractRes = VTSGroupContract.auditGroupContract(caseId + "-d", caseId + "-d", units * 3L + 27L, units * 2L + 10L);
        notes = notes + (";" + auditGroupContractRes);
        String summaryGroupContractApronRes = VTSGroupContractMapper.summaryGroupContractApron(units * 4L + 31L, units * 7L + 19L, units * 5L + 4L);
        notes = notes + (";" + summaryGroupContractApronRes);
        long absorbGroupContractSlotWeightRes = VTSGroupContractHandler.absorbGroupContractSlotWeight("decline", units * 5L + 16L, units * 4L + 11L);
        score += absorbGroupContractSlotWeightRes;
        String reactGroupContractFuelRes = VTSGroupContractHandler.reactGroupContractFuel("unknown", units * 3L + 26L);
        notes = notes + ("," + reactGroupContractFuelRes);
        long delayGroupContractRetryRes = VTSGroupContract.delayGroupContractRetry(1547L, 622L, 687L);
        score += delayGroupContractRetryRes;
        return caseId + "#22:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 23
    public static String stage23(String caseId, long units) {
        long score = units;
        String notes = "";
        String validateGroupContractDeiceVerdictRes = VTSGroupContractValidator.validateGroupContractDeiceVerdict(1187L, 110L);
        notes = notes + ("|" + validateGroupContractDeiceVerdictRes);
        boolean checkGroupContractDeiceOkRes = VTSGroupContractValidator.checkGroupContractDeiceOk(units * 9L + 12L, units * 1L + 28L);
        if (checkGroupContractDeiceOkRes) score += 9L;
        String wrapGroupContractRerouteRes = VTSGroupContractAdapter.wrapGroupContractReroute("??", units * 4L + 33L);
        notes = notes + ("|" + wrapGroupContractRerouteRes);
        long windowGroupContractMeanRes = VTSGroupContract.windowGroupContractMean(new ArrayList<>(List.of(units * 3L + 10L, units * 6L + 13L, units * 3L + 3L)), units * 8L + 14L);
        score += windowGroupContractMeanRes;
        List<Long> tallyBandsGroupContractLoadRes = VTSGroupContractJob.tallyBandsGroupContractLoad(new ArrayList<>(List.of(units * 9L + 22L, units * 4L + 32L, units * 2L + 15L, units * 3L + 26L, units * 2L + 20L)));
        score += tallyBandsGroupContractLoadRes.size();
        long decayedGroupContractBalanceRes = VTSGroupContract.decayedGroupContractBalance(796L, 765L);
        score += decayedGroupContractBalanceRes;
        double deiceFluidLitresGroupContractUpliftRes = VTSGroupContractCalc.deiceFluidLitresGroupContractUplift((double) units * 2.98 + 24.4, (double) units * 3.09 + 24.6, (double) units * 2.43 + 5.9);
        score += (long) deiceFluidLitresGroupContractUpliftRes;
        return caseId + "#23:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 24
    public static String stage24(String caseId, long units) {
        long score = units;
        String notes = "";
        String trailGroupContractRes = VTSGroupContract.trailGroupContract(caseId + "-b", caseId + "-c", units * 9L + 5L, units * 2L + 13L);
        notes = notes + ("|" + trailGroupContractRes);
        String labelGroupContractCouponRes = VTSGroupContractMapper.labelGroupContractCoupon(units * 5L + 9L, units * 6L + 21L);
        notes = notes + ("," + labelGroupContractCouponRes);
        double bagExcessFeeGroupContractGateRes = VTSGroupContractCalc.bagExcessFeeGroupContractGate((double) units * 2.94 + 6.6, (double) units * 1.02 + 28.6, (double) units * 0.66 + 13.9, (double) units * 3.69 + 29.7);
        score += (long) bagExcessFeeGroupContractGateRes;
        long smoothGroupContractDemandRes = VTSGroupContract.smoothGroupContractDemand(new ArrayList<>(List.of(26L, 69L, 40L, 71L, 64L)));
        score += smoothGroupContractDemandRes;
        String stampGroupContractRadarRes = VTSGroupContractAuditHook.stampGroupContractRadar("agent", "batch", 2688L, 963L);
        notes = notes + ("," + stampGroupContractRadarRes);
        long scoreGroupContractRes = VTSGroupContract.scoreGroupContract(765L, 2287L, 236L, false);
        score += scoreGroupContractRes;
        String labelGroupContractPushbackRes = VTSGroupContractMapper.labelGroupContractPushback(units * 1L + 32L, units * 5L + 11L, units * 8L + 3L);
        notes = notes + ("/" + labelGroupContractPushbackRes);
        return caseId + "#24:" + (String.valueOf(score) + notes);
    }

    // GroupContract review, step 25
    public static String stage25(String caseId, long units) {
        long score = units;
        String notes = "";
        long nextOpenDayGroupContractFuelRes = VTSGroupContractSchedule.nextOpenDayGroupContractFuel(units * 1L + 38L, new ArrayList<>(List.of(units * 1L + 40L, units * 9L + 14L, units * 9L + 37L, units * 7L + 7L)));
        score += nextOpenDayGroupContractFuelRes;
        List<Long> tallyBandsGroupContractHoldRes = VTSGroupContractJob.tallyBandsGroupContractHold(new ArrayList<>(List.of(units * 3L + 4L, units * 3L + 38L, units * 6L + 39L, units * 1L + 11L)));
        score += tallyBandsGroupContractHoldRes.size();
        return caseId + "#25:" + (String.valueOf(score) + notes);
    }

    public static String reviewGroupContract(String caseId, long units) {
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
