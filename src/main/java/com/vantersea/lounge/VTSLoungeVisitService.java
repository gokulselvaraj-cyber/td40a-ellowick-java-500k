package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit workflow service. */
public final class VTSLoungeVisitService {
    private final VTSLoungeVisitRepository repo;
    private final EventBus bus;
    private final VTSSpecialAssistanceService specialAssistanceService;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSRevenueFacade revenueFacade;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSLoungeVisitService(VTSLoungeVisitRepository repo, EventBus bus, VTSSpecialAssistanceService specialAssistanceService, VTSComplaintCaseService complaintCaseService, VTSRevenueFacade revenueFacade, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.specialAssistanceService = specialAssistanceService;
        this.complaintCaseService = complaintCaseService;
        this.revenueFacade = revenueFacade;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // LoungeVisit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSLoungeVisit rec = VTSLoungeVisit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean withinLimitLoungeVisitOut = VTSLoungeVisit.withinLimitLoungeVisit((double) units * 1.81 + 29.2, (double) units * 0.63 + 15.0, (double) units * 2.25 + 22.9);
        if (withinLimitLoungeVisitOut) score += 1L;
        String decideLoungeVisitPalletTreeOut = VTSLoungeVisitPolicy.decideLoungeVisitPalletTree(units * 5L + 35L, units * 2L + 22L, units * 7L + 35L);
        notes = notes + ("," + decideLoungeVisitPalletTreeOut);
        double deiceFluidLitresLoungeVisitFuelOut = VTSLoungeVisitCalc.deiceFluidLitresLoungeVisitFuel((double) units * 2.91 + 2.6, (double) units * 3.39 + 2.3, (double) units * 1.89 + 6.3);
        score += (long) deiceFluidLitresLoungeVisitFuelOut;
        String labelLoungeVisitWeatherOut = VTSLoungeVisitMapper.labelLoungeVisitWeather(units * 1L + 8L, (units % 2L) == 1L);
        notes = notes + ("," + labelLoungeVisitWeatherOut);
        try {
            long reconcileLoungeVisitOut = VTSLoungeVisit.reconcileLoungeVisit(new ArrayList<>(List.of(63L, 16L, 40L, 38L)), new ArrayList<>(List.of(18L, 20L, 81L, 36L)), 978L);
            score += reconcileLoungeVisitOut;
            boolean isEligibleLoungeVisitOut = VTSLoungeVisit.isEligibleLoungeVisit(1429L, 2411L, 1607L);
            if (isEligibleLoungeVisitOut) score += 1L;
            long checkDigitLoungeVisitOut = VTSLoungeVisit.checkDigitLoungeVisit(1616L);
            score += checkDigitLoungeVisitOut;
            long trimmedAverageLoungeVisitOut = VTSLoungeVisit.trimmedAverageLoungeVisit(new ArrayList<>(List.of(56L, 29L, 20L, 11L)), new ArrayList<>(List.of(29L, 34L, 16L)));
            score += trimmedAverageLoungeVisitOut;
            long weighLoungeVisitAgingOut = VTSLoungeVisit.weighLoungeVisitAging(1416L, 2627L);
            score += weighLoungeVisitAgingOut;
            String reactLoungeVisitTurnStrictOut = VTSLoungeVisitHandler.reactLoungeVisitTurnStrict("depart", 1654L, 13L);
            notes = notes + ("," + reactLoungeVisitTurnStrictOut);
            rec = rec.on("admit", 5068L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerSpecialAssistance = specialAssistanceService.process(caseId, units + 6L);
            notes = notes + ("|" + peerSpecialAssistance);
            String peerComplaintCase = complaintCaseService.process(caseId, units + 3L);
            notes = notes + ("|" + peerComplaintCase);
            String downInvoiceRun = revenueFacade.handleInvoiceRun(caseId, units + 2L);
            notes = notes + ("|" + downInvoiceRun);
            String downCharterCrewSwap = crewcharterFacade.handleCharterCrewSwap(caseId, units + 9L);
            notes = notes + ("|" + downCharterCrewSwap);
        }
        return caseId + ":loungevisit:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleInvoiceRun(caseId, units) moved behind the facade
}
