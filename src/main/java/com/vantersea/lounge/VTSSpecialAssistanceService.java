package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance workflow service. */
public final class VTSSpecialAssistanceService {
    private final VTSSpecialAssistanceRepository repo;
    private final EventBus bus;
    private final VTSDeniedBoardingService deniedBoardingService;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSRevenueFacade revenueFacade;

    public VTSSpecialAssistanceService(VTSSpecialAssistanceRepository repo, EventBus bus, VTSDeniedBoardingService deniedBoardingService, VTSComplaintCaseService complaintCaseService, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.deniedBoardingService = deniedBoardingService;
        this.complaintCaseService = complaintCaseService;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // SpecialAssistance workflow: derive, validate rules, persist, publish, hand over downstream
        VTSSpecialAssistance rec = VTSSpecialAssistance.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long paritySpecialAssistanceOut = VTSSpecialAssistance.paritySpecialAssistance(units * 8L + 12L);
        score += paritySpecialAssistanceOut;
        long escalateSpecialAssistanceOut = VTSSpecialAssistance.escalateSpecialAssistance(units * 2L + 10L, units * 4L + 10L);
        score += escalateSpecialAssistanceOut;
        long priceSpecialAssistanceMileageFactorOut = VTSSpecialAssistance.priceSpecialAssistanceMileageFactor(units * 4L + 33L);
        score += priceSpecialAssistanceMileageFactorOut;
        double reserveFuelKgSpecialAssistanceBoardingOut = VTSSpecialAssistanceCalc.reserveFuelKgSpecialAssistanceBoarding((double) units * 2.31 + 4.9, (double) units * 2.89 + 5.4, (double) units * 1.93 + 18.8);
        score += (long) reserveFuelKgSpecialAssistanceBoardingOut;
        String exportSpecialAssistanceKioskOut = VTSSpecialAssistanceMapper.exportSpecialAssistanceKiosk(units * 4L + 23L, (units % 2L) == 0L, caseId + "-b");
        notes = notes + ("," + exportSpecialAssistanceKioskOut);
        try {
            long luhnSpecialAssistanceReferenceOut = VTSSpecialAssistance.luhnSpecialAssistanceReference(2238L);
            score += luhnSpecialAssistanceReferenceOut;
            long interpolateSpecialAssistanceOut = VTSSpecialAssistance.interpolateSpecialAssistance(1396L);
            score += interpolateSpecialAssistanceOut;
            long inspectSpecialAssistanceGateMaskOut = VTSSpecialAssistanceValidator.inspectSpecialAssistanceGateMask(2767L, 2453L);
            score += inspectSpecialAssistanceGateMaskOut;
            String rateSpecialAssistanceCrewOut = VTSSpecialAssistancePolicy.rateSpecialAssistanceCrew(438L, 1288L, 2607L);
            notes = notes + ("," + rateSpecialAssistanceCrewOut);
            String handleSpecialAssistanceCargoOut = VTSSpecialAssistanceHandler.handleSpecialAssistanceCargo("kiosk", 673L);
            notes = notes + ("," + handleSpecialAssistanceCargoOut);
            rec = rec.on("assign", 2417L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDeniedBoarding = deniedBoardingService.process(caseId, units + 1L);
            notes = notes + ("|" + peerDeniedBoarding);
            String peerComplaintCase = complaintCaseService.process(caseId, units + 6L);
            notes = notes + ("|" + peerComplaintCase);
            String downCommissionStatement = revenueFacade.handleCommissionStatement(caseId, units + 8L);
            notes = notes + ("|" + downCommissionStatement);
        }
        return caseId + ":specialassistance:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleCommissionStatement(caseId, units) moved behind the facade
}
