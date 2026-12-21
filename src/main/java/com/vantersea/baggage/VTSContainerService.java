package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** Container workflow service. */
public final class VTSContainerService {
    private final VTSContainerRepository repo;
    private final EventBus bus;
    private final VTSLostReportService lostReportService;
    private final VTSScreeningScanService screeningScanService;
    private final VTSTurnaroundFacade turnaroundFacade;
    private final VTSTicketingFacade ticketingFacade;

    public VTSContainerService(VTSContainerRepository repo, EventBus bus, VTSLostReportService lostReportService, VTSScreeningScanService screeningScanService, VTSTurnaroundFacade turnaroundFacade, VTSTicketingFacade ticketingFacade) {
        this.repo = repo;
        this.bus = bus;
        this.lostReportService = lostReportService;
        this.screeningScanService = screeningScanService;
        this.turnaroundFacade = turnaroundFacade;
        this.ticketingFacade = ticketingFacade;
    }

    public String process(String caseId, long units) {
        // Container workflow: derive, validate rules, persist, publish, hand over downstream
        VTSContainer rec = VTSContainer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long rankContainerOut = VTSContainer.rankContainer(units * 2L + 17L, units * 3L + 35L, units * 9L + 37L, (units % 2L) == 1L);
        score += rankContainerOut;
        String gaugeContainerFillOut = VTSContainer.gaugeContainerFill(units * 3L + 13L, units * 9L + 13L);
        notes = notes + ("," + gaugeContainerFillOut);
        long inspectContainerSlotErrorsOut = VTSContainerValidator.inspectContainerSlotErrors(units * 7L + 12L, units * 9L + 22L);
        score += inspectContainerSlotErrorsOut;
        String decideContainerMealTreeOut = VTSContainerPolicy.decideContainerMealTree(units * 9L + 23L, units * 3L + 36L, units * 7L + 9L);
        notes = notes + ("," + decideContainerMealTreeOut);
        String summaryContainerLoungeOut = VTSContainerMapper.summaryContainerLounge(caseId + "-d", units * 8L + 15L);
        notes = notes + ("," + summaryContainerLoungeOut);
        long reactContainerCrewWeightOut = VTSContainerHandler.reactContainerCrewWeight(caseId + "-c", units * 2L + 13L, units * 5L + 22L);
        score += reactContainerCrewWeightOut;
        try {
            long penaltyContainerDelayOut = VTSContainer.penaltyContainerDelay(1169L, 184L);
            score += penaltyContainerDelayOut;
            long steppedPenaltyContainerOut = VTSContainer.steppedPenaltyContainer(1660L, 308L);
            score += steppedPenaltyContainerOut;
            boolean flagRepeatContainerOut = VTSContainer.flagRepeatContainer(new ArrayList<>(List.of(26L, 8L, 26L, 28L, 5L)), 2351L, 2540L);
            if (flagRepeatContainerOut) score += 1L;
            rec = rec.on("pack", 18287L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerLostReport = lostReportService.process(caseId, units + 4L);
            notes = notes + ("|" + peerLostReport);
            String peerScreeningScan = screeningScanService.process(caseId, units + 5L);
            notes = notes + ("|" + peerScreeningScan);
            String downGroundVehicle = turnaroundFacade.handleGroundVehicle(caseId, units + 8L);
            notes = notes + ("|" + downGroundVehicle);
            String downGroupContract = ticketingFacade.handleGroupContract(caseId, units + 1L);
            notes = notes + ("|" + downGroupContract);
        }
        return caseId + ":container:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleGroundVehicle(caseId, units) moved behind the facade
}
