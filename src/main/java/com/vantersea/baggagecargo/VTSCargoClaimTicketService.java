package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket workflow service. */
public final class VTSCargoClaimTicketService {
    private final VTSCargoClaimTicketRepository repo;
    private final EventBus bus;
    private final VTSCargoScreeningScanService cargoScreeningScanService;
    private final VTSCargoContainerService cargoContainerService;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;

    public VTSCargoClaimTicketService(VTSCargoClaimTicketRepository repo, EventBus bus, VTSCargoScreeningScanService cargoScreeningScanService, VTSCargoContainerService cargoContainerService, VTSTurnaroundcargoFacade turnaroundcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoScreeningScanService = cargoScreeningScanService;
        this.cargoContainerService = cargoContainerService;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoClaimTicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoClaimTicket rec = VTSCargoClaimTicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCargoClaimTicketOut = VTSCargoClaimTicket.netDifferenceCargoClaimTicket(new ArrayList<>(List.of(units * 2L + 8L, units * 5L + 21L, units * 7L + 34L, units * 4L + 1L, units * 4L + 12L)), new ArrayList<>(List.of(units * 4L + 13L, units * 3L + 38L, units * 1L + 1L, units * 6L + 22L)), units * 1L + 34L);
        score += netDifferenceCargoClaimTicketOut;
        boolean withinLimitCargoClaimTicketOut = VTSCargoClaimTicket.withinLimitCargoClaimTicket((double) units * 1.28 + 24.9, (double) units * 3.07 + 7.7, (double) units * 3.38 + 18.7);
        if (withinLimitCargoClaimTicketOut) score += 1L;
        long splitCargoClaimTicketChargeOut = VTSCargoClaimTicket.splitCargoClaimTicketCharge(units * 7L + 22L, units * 7L + 33L, units * 9L + 1L);
        score += splitCargoClaimTicketChargeOut;
        long weighCargoClaimTicketAgingOut = VTSCargoClaimTicket.weighCargoClaimTicketAging(units * 9L + 12L, units * 5L + 27L);
        score += weighCargoClaimTicketAgingOut;
        String checkCargoClaimTicketDispatchNotesOut = VTSCargoClaimTicketValidator.checkCargoClaimTicketDispatchNotes(units * 9L + 33L, units * 8L + 30L);
        notes = notes + ("," + checkCargoClaimTicketDispatchNotesOut);
        String viewCargoClaimTicketCabinOut = VTSCargoClaimTicketMapper.viewCargoClaimTicketCabin(units * 3L + 7L, caseId + "-d", units * 4L + 36L);
        notes = notes + ("," + viewCargoClaimTicketCabinOut);
        try {
            String decideCargoClaimTicketDispatchOut = VTSCargoClaimTicketPolicy.decideCargoClaimTicketDispatch(1381L, 2358L, 2212L);
            notes = notes + ("," + decideCargoClaimTicketDispatchOut);
            String handleCargoClaimTicketSlotStrictOut = VTSCargoClaimTicketHandler.handleCargoClaimTicketSlotStrict("inspect", 429L, 17L);
            notes = notes + ("," + handleCargoClaimTicketSlotStrictOut);
            rec = rec.on("inspect", 26890L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoScreeningScan = cargoScreeningScanService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoScreeningScan);
            String peerCargoContainer = cargoContainerService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoContainer);
            String downCargoGroundVehicle = turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units + 1L);
            notes = notes + ("|" + downCargoGroundVehicle);
        }
        return caseId + ":cargoclaimticket:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units) moved behind the facade
}
