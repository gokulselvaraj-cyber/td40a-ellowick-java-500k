package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket workflow service. */
public final class VTSCargoETicketService {
    private final VTSCargoETicketRepository repo;
    private final EventBus bus;
    private final VTSCargoAncillarySaleService cargoAncillarySaleService;
    private final VTSCargoSeatMapService cargoSeatMapService;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSCargoETicketService(VTSCargoETicketRepository repo, EventBus bus, VTSCargoAncillarySaleService cargoAncillarySaleService, VTSCargoSeatMapService cargoSeatMapService, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoAncillarySaleService = cargoAncillarySaleService;
        this.cargoSeatMapService = cargoSeatMapService;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoETicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoETicket rec = VTSCargoETicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long penaltyCargoETicketDelayOut = VTSCargoETicket.penaltyCargoETicketDelay(units * 1L + 35L, units * 9L + 36L);
        score += penaltyCargoETicketDelayOut;
        long locateCargoETicketTwinOut = VTSCargoETicket.locateCargoETicketTwin(new ArrayList<>(List.of(units * 8L + 14L, units * 8L + 11L, units * 7L + 32L, units * 9L + 34L)), units * 2L + 31L, units * 1L + 18L);
        score += locateCargoETicketTwinOut;
        long weighCargoETicketPriorityOut = VTSCargoETicket.weighCargoETicketPriority(units * 8L + 29L, units * 2L + 30L, units * 5L + 15L, (units % 2L) == 0L);
        score += weighCargoETicketPriorityOut;
        long netDifferenceCargoETicketOut = VTSCargoETicket.netDifferenceCargoETicket(new ArrayList<>(List.of(units * 1L + 22L, units * 7L + 25L, units * 8L + 4L)), new ArrayList<>(List.of(units * 1L + 14L, units * 4L + 26L, units * 3L + 20L, units * 5L + 26L)), units * 9L + 36L);
        score += netDifferenceCargoETicketOut;
        String routeCargoETicketStandTreeMileageOut = VTSCargoETicketPolicy.routeCargoETicketStandTreeMileage(units * 7L + 1L, units * 3L + 21L, units * 6L + 39L);
        notes = notes + ("," + routeCargoETicketStandTreeMileageOut);
        double turnBufferMinCargoETicketHoldOut = VTSCargoETicketCalc.turnBufferMinCargoETicketHold((double) units * 2.69 + 8.1, (double) units * 3.42 + 24.2, (double) units * 1.36 + 16.4, (double) units * 1.31 + 6.8);
        score += (long) turnBufferMinCargoETicketHoldOut;
        try {
            boolean isDuplicateCargoETicketOut = VTSCargoETicket.isDuplicateCargoETicket(new ArrayList<>(List.of(6L, 69L, 71L, 65L, 74L)), 1989L, 2326L);
            if (isDuplicateCargoETicketOut) score += 1L;
            boolean screenCargoETicketBoardingOkOut = VTSCargoETicketValidator.screenCargoETicketBoardingOk(783L, 2772L);
            if (screenCargoETicketBoardingOkOut) score += 1L;
            rec = rec.on("checkin", 4L, 15L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoAncillarySale = cargoAncillarySaleService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoAncillarySale);
            String peerCargoSeatMap = cargoSeatMapService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoSeatMap);
            String downCargoDefectReport = maintenancecargoFacade.handleCargoDefectReport(caseId, units + 7L);
            notes = notes + ("|" + downCargoDefectReport);
        }
        return caseId + ":cargoeticket:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoDefectReport(caseId, units) moved behind the facade
}
