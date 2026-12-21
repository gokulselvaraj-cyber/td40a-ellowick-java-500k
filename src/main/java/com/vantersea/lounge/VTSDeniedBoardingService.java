package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding workflow service. */
public final class VTSDeniedBoardingService {
    private final VTSDeniedBoardingRepository repo;
    private final EventBus bus;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSMealVoucherService mealVoucherService;
    private final VTSRevenueFacade revenueFacade;

    public VTSDeniedBoardingService(VTSDeniedBoardingRepository repo, EventBus bus, VTSComplaintCaseService complaintCaseService, VTSMealVoucherService mealVoucherService, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.complaintCaseService = complaintCaseService;
        this.mealVoucherService = mealVoucherService;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // DeniedBoarding workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDeniedBoarding rec = VTSDeniedBoarding.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long freeUnitDeniedBoardingOut = VTSDeniedBoarding.freeUnitDeniedBoarding(units * 3L + 6L, units * 8L + 32L);
        score += freeUnitDeniedBoardingOut;
        long weighDeniedBoardingPriorityOut = VTSDeniedBoarding.weighDeniedBoardingPriority(units * 2L + 38L, units * 9L + 28L, units * 5L + 7L, (units % 2L) == 1L);
        score += weighDeniedBoardingPriorityOut;
        String rateDeniedBoardingWeatherTreeOut = VTSDeniedBoardingPolicy.rateDeniedBoardingWeatherTree(units * 5L + 30L, units * 4L + 18L, units * 6L + 24L);
        notes = notes + ("," + rateDeniedBoardingWeatherTreeOut);
        double reserveFuelKgDeniedBoardingTurnOut = VTSDeniedBoardingCalc.reserveFuelKgDeniedBoardingTurn((double) units * 1.61 + 17.6, (double) units * 3.35 + 13.6, (double) units * 1.64 + 20.5);
        score += (long) reserveFuelKgDeniedBoardingTurnOut;
        String digestDeniedBoardingMealStandOut = VTSDeniedBoardingMapper.digestDeniedBoardingMealStand(units * 4L + 29L, units * 1L + 21L, units * 5L + 23L);
        notes = notes + ("," + digestDeniedBoardingMealStandOut);
        try {
            long scoreDeniedBoardingOut = VTSDeniedBoarding.scoreDeniedBoarding(2654L, 2463L, 27L, false);
            score += scoreDeniedBoardingOut;
            long prorateDeniedBoardingDaysOut = VTSDeniedBoarding.prorateDeniedBoardingDays(1624L, 1545L, 1650L);
            score += prorateDeniedBoardingDaysOut;
            long trimmedAverageDeniedBoardingOut = VTSDeniedBoarding.trimmedAverageDeniedBoarding(new ArrayList<>(List.of(1L, 68L, 56L, 29L, 1L)), new ArrayList<>(List.of(28L, 80L, 47L, 39L)));
            score += trimmedAverageDeniedBoardingOut;
            String screenDeniedBoardingFuelVerdictOut = VTSDeniedBoardingValidator.screenDeniedBoardingFuelVerdict(2014L, 1462L);
            notes = notes + ("," + screenDeniedBoardingFuelVerdictOut);
            String receiveDeniedBoardingCrewStrictOut = VTSDeniedBoardingHandler.receiveDeniedBoardingCrewStrict("rebook", 1877L, 26L);
            notes = notes + ("," + receiveDeniedBoardingCrewStrictOut);
            rec = rec.on("volunteer", 84L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerComplaintCase = complaintCaseService.process(caseId, units + 4L);
            notes = notes + ("|" + peerComplaintCase);
            String peerMealVoucher = mealVoucherService.process(caseId, units + 7L);
            notes = notes + ("|" + peerMealVoucher);
            String downRevenueCoupon = revenueFacade.handleRevenueCoupon(caseId, units + 2L);
            notes = notes + ("|" + downRevenueCoupon);
        }
        return caseId + ":deniedboarding:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleRevenueCoupon(caseId, units) moved behind the facade
}
