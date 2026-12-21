package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding workflow service. */
public final class VTSCargoDeniedBoardingService {
    private final VTSCargoDeniedBoardingRepository repo;
    private final EventBus bus;
    private final VTSCargoComplaintCaseService cargoComplaintCaseService;
    private final VTSRevenuecargoFacade revenuecargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCargoDeniedBoardingService(VTSCargoDeniedBoardingRepository repo, EventBus bus, VTSCargoComplaintCaseService cargoComplaintCaseService, VTSRevenuecargoFacade revenuecargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoComplaintCaseService = cargoComplaintCaseService;
        this.revenuecargoFacade = revenuecargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoDeniedBoarding workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDeniedBoarding rec = VTSCargoDeniedBoarding.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String calendarCargoDeniedBoardingOut = VTSCargoDeniedBoarding.calendarCargoDeniedBoarding(units * 9L + 25L, units * 3L + 35L);
        notes = notes + ("," + calendarCargoDeniedBoardingOut);
        long freeUnitCargoDeniedBoardingOut = VTSCargoDeniedBoarding.freeUnitCargoDeniedBoarding(units * 4L + 15L, units * 2L + 32L);
        score += freeUnitCargoDeniedBoardingOut;
        String decideCargoDeniedBoardingWeatherMemberOut = VTSCargoDeniedBoardingPolicy.decideCargoDeniedBoardingWeatherMember(units * 9L + 12L, units * 6L + 21L, (units % 2L) == 0L);
        notes = notes + ("," + decideCargoDeniedBoardingWeatherMemberOut);
        try {
            long ageCargoDeniedBoardingOut = VTSCargoDeniedBoarding.ageCargoDeniedBoarding(2483L, 1623L);
            score += ageCargoDeniedBoardingOut;
            long ladderCargoDeniedBoardingChargeOut = VTSCargoDeniedBoarding.ladderCargoDeniedBoardingCharge(1089L, 126L);
            score += ladderCargoDeniedBoardingChargeOut;
            long bucketCargoDeniedBoardingOut = VTSCargoDeniedBoarding.bucketCargoDeniedBoarding(98L, 886L);
            score += bucketCargoDeniedBoardingOut;
            boolean vetCargoDeniedBoardingDispatchOut = VTSCargoDeniedBoardingValidator.vetCargoDeniedBoardingDispatch(1287L, 31L);
            if (vetCargoDeniedBoardingDispatchOut) score += 1L;
            String receiveCargoDeniedBoardingStandStrictOut = VTSCargoDeniedBoardingHandler.receiveCargoDeniedBoardingStandStrict("kiosk", 653L, 51L);
            notes = notes + ("," + receiveCargoDeniedBoardingStandStrictOut);
            rec = rec.on("volunteer", 6411L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoComplaintCase = cargoComplaintCaseService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoComplaintCase);
            String downCargoRevenueCoupon = revenuecargoFacade.handleCargoRevenueCoupon(caseId, units + 2L);
            notes = notes + ("|" + downCargoRevenueCoupon);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 5L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":cargodeniedboarding:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoRevenueCoupon(caseId, units) moved behind the facade
}
