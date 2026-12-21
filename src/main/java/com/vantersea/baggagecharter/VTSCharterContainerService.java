package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer workflow service. */
public final class VTSCharterContainerService {
    private final VTSCharterContainerRepository repo;
    private final EventBus bus;
    private final VTSCharterLostReportService charterLostReportService;
    private final VTSCharterTransferBagService charterTransferBagService;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterContainerService(VTSCharterContainerRepository repo, EventBus bus, VTSCharterLostReportService charterLostReportService, VTSCharterTransferBagService charterTransferBagService, VTSTurnaroundcharterFacade turnaroundcharterFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterLostReportService = charterLostReportService;
        this.charterTransferBagService = charterTransferBagService;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterContainer workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterContainer rec = VTSCharterContainer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long discountCharterContainerOut = VTSCharterContainer.discountCharterContainer(units * 3L + 38L, units * 2L + 1L, (units % 2L) == 0L);
        score += discountCharterContainerOut;
        long overflowCostCharterContainerOut = VTSCharterContainer.overflowCostCharterContainer(units * 4L + 34L, units * 2L + 32L);
        score += overflowCostCharterContainerOut;
        double takeoffMassKgCharterContainerGateOut = VTSCharterContainerCalc.takeoffMassKgCharterContainerGate((double) units * 1.05 + 4.3, (double) units * 3.92 + 8.5, (double) units * 2.18 + 15.3, (double) units * 0.77 + 8.1);
        score += (long) takeoffMassKgCharterContainerGateOut;
        String viewCharterContainerCrewOut = VTSCharterContainerMapper.viewCharterContainerCrew(units * 7L + 19L, caseId + "-a", units * 7L + 28L);
        notes = notes + ("," + viewCharterContainerCrewOut);
        try {
            long stepsPassedCharterContainerOut = VTSCharterContainer.stepsPassedCharterContainer(1472L, new ArrayList<>(List.of(36L, 72L, 27L, 87L)));
            score += stepsPassedCharterContainerOut;
            boolean enforceCharterContainerLimitOut = VTSCharterContainer.enforceCharterContainerLimit(84.6, 118.0, 108.0);
            if (enforceCharterContainerLimitOut) score += 1L;
            long validateCharterContainerDispatchErrorsOut = VTSCharterContainerValidator.validateCharterContainerDispatchErrors(2174L, 1541L);
            score += validateCharterContainerDispatchErrorsOut;
            long handleCharterContainerConnectWeightOut = VTSCharterContainerHandler.handleCharterContainerConnectWeight("meal", 2700L, 2667L);
            score += handleCharterContainerConnectWeightOut;
            rec = rec.on("pack", 34L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterLostReport = charterLostReportService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterLostReport);
            String peerCharterTransferBag = charterTransferBagService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterTransferBag);
            String downCharterTurnaroundTask = turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units + 4L);
            notes = notes + ("|" + downCharterTurnaroundTask);
            String downCharterDiversionCase = controlcharterFacade.handleCharterDiversionCase(caseId, units + 4L);
            notes = notes + ("|" + downCharterDiversionCase);
        }
        return caseId + ":chartercontainer:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units) moved behind the facade
}
