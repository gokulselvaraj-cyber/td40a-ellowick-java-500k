package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding workflow service. */
public final class VTSCharterDeniedBoardingService {
    private final VTSCharterDeniedBoardingRepository repo;
    private final EventBus bus;
    private final VTSCharterMealVoucherService charterMealVoucherService;
    private final VTSCharterComplaintCaseService charterComplaintCaseService;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterDeniedBoardingService(VTSCharterDeniedBoardingRepository repo, EventBus bus, VTSCharterMealVoucherService charterMealVoucherService, VTSCharterComplaintCaseService charterComplaintCaseService, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterMealVoucherService = charterMealVoucherService;
        this.charterComplaintCaseService = charterComplaintCaseService;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDeniedBoarding workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDeniedBoarding rec = VTSCharterDeniedBoarding.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ageCharterDeniedBoardingOut = VTSCharterDeniedBoarding.ageCharterDeniedBoarding(units * 7L + 36L, units * 4L + 10L);
        score += ageCharterDeniedBoardingOut;
        long bucketCharterDeniedBoardingOut = VTSCharterDeniedBoarding.bucketCharterDeniedBoarding(units * 3L + 15L, units * 2L + 15L);
        score += bucketCharterDeniedBoardingOut;
        long countOverCharterDeniedBoardingOut = VTSCharterDeniedBoarding.countOverCharterDeniedBoarding(new ArrayList<>(List.of(units * 9L + 34L, units * 1L + 32L, units * 9L + 18L)), units * 6L + 12L);
        score += countOverCharterDeniedBoardingOut;
        double turnBufferMinCharterDeniedBoardingPaxOut = VTSCharterDeniedBoardingCalc.turnBufferMinCharterDeniedBoardingPax((double) units * 3.84 + 28.0, (double) units * 0.73 + 28.1, (double) units * 2.43 + 20.9, (double) units * 2.2 + 17.7);
        score += (long) turnBufferMinCharterDeniedBoardingPaxOut;
        String viewCharterDeniedBoardingBlockOut = VTSCharterDeniedBoardingMapper.viewCharterDeniedBoardingBlock(units * 2L + 35L, units * 8L + 4L);
        notes = notes + ("," + viewCharterDeniedBoardingBlockOut);
        long reactCharterDeniedBoardingTaxiAmountOut = VTSCharterDeniedBoardingHandler.reactCharterDeniedBoardingTaxiAmount(caseId + "-b", units * 4L + 35L, units * 3L + 26L);
        score += reactCharterDeniedBoardingTaxiAmountOut;
        try {
            long scoreCharterDeniedBoardingOut = VTSCharterDeniedBoarding.scoreCharterDeniedBoarding(276L, 2357L, 1210L, false);
            score += scoreCharterDeniedBoardingOut;
            long reconcileCharterDeniedBoardingOut = VTSCharterDeniedBoarding.reconcileCharterDeniedBoarding(new ArrayList<>(List.of(8L, 25L, 51L)), new ArrayList<>(List.of(83L, 9L, 28L)), 716L);
            score += reconcileCharterDeniedBoardingOut;
            String judgeCharterDeniedBoardingUpgradeMemberOut = VTSCharterDeniedBoardingPolicy.judgeCharterDeniedBoardingUpgradeMember(2392L, 500L, false);
            notes = notes + ("," + judgeCharterDeniedBoardingUpgradeMemberOut);
            rec = rec.on("volunteer", 26L, 15L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterMealVoucher = charterMealVoucherService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterMealVoucher);
            String peerCharterComplaintCase = charterComplaintCaseService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterComplaintCase);
            String downCharterYieldTarget = revenuecharterFacade.handleCharterYieldTarget(caseId, units + 1L);
            notes = notes + ("|" + downCharterYieldTarget);
        }
        return caseId + ":charterdeniedboarding:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterYieldTarget(caseId, units) moved behind the facade
}
