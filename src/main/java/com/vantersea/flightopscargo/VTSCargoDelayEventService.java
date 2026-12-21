package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent workflow service. */
public final class VTSCargoDelayEventService {
    private final VTSCargoDelayEventRepository repo;
    private final EventBus bus;
    private final VTSCargoSlotRequestService cargoSlotRequestService;
    private final VTSCrewcargoFacade crewcargoFacade;
    private final VTSTicketingcargoFacade ticketingcargoFacade;

    public VTSCargoDelayEventService(VTSCargoDelayEventRepository repo, EventBus bus, VTSCargoSlotRequestService cargoSlotRequestService, VTSCrewcargoFacade crewcargoFacade, VTSTicketingcargoFacade ticketingcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoSlotRequestService = cargoSlotRequestService;
        this.crewcargoFacade = crewcargoFacade;
        this.ticketingcargoFacade = ticketingcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDelayEvent workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDelayEvent rec = VTSCargoDelayEvent.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long routeApprovalCargoDelayEventOut = VTSCargoDelayEvent.routeApprovalCargoDelayEvent(units * 3L + 9L, units * 4L + 21L);
        score += routeApprovalCargoDelayEventOut;
        String hysteresisCargoDelayEventOut = VTSCargoDelayEvent.hysteresisCargoDelayEvent(units * 8L + 23L, caseId + "-b");
        notes = notes + ("," + hysteresisCargoDelayEventOut);
        boolean validateCargoDelayEventMileageOkOut = VTSCargoDelayEventValidator.validateCargoDelayEventMileageOk(units * 5L + 38L, units * 4L + 3L);
        if (validateCargoDelayEventMileageOkOut) score += 1L;
        String judgeCargoDelayEventDispatchTreeOut = VTSCargoDelayEventPolicy.judgeCargoDelayEventDispatchTree(units * 9L + 33L, units * 8L + 4L, units * 1L + 29L);
        notes = notes + ("," + judgeCargoDelayEventDispatchTreeOut);
        double deiceFluidLitresCargoDelayEventPushbackOut = VTSCargoDelayEventCalc.deiceFluidLitresCargoDelayEventPushback((double) units * 3.2 + 20.8, (double) units * 1.14 + 15.5, (double) units * 0.77 + 11.6);
        score += (long) deiceFluidLitresCargoDelayEventPushbackOut;
        String exportCargoDelayEventBagOut = VTSCargoDelayEventMapper.exportCargoDelayEventBag(units * 8L + 39L, caseId + "-d");
        notes = notes + ("," + exportCargoDelayEventBagOut);
        try {
            long stepsPassedCargoDelayEventOut = VTSCargoDelayEvent.stepsPassedCargoDelayEvent(2759L, new ArrayList<>(List.of(85L, 72L, 27L, 18L, 15L)));
            score += stepsPassedCargoDelayEventOut;
            long netDifferenceCargoDelayEventOut = VTSCargoDelayEvent.netDifferenceCargoDelayEvent(new ArrayList<>(List.of(47L, 3L, 27L, 21L, 29L)), new ArrayList<>(List.of(69L, 69L, 37L, 89L, 51L)), 541L);
            score += netDifferenceCargoDelayEventOut;
            long scoreCargoDelayEventOut = VTSCargoDelayEvent.scoreCargoDelayEvent(228L, 2118L, 1309L, true);
            score += scoreCargoDelayEventOut;
            String absorbCargoDelayEventGalleyOut = VTSCargoDelayEventHandler.absorbCargoDelayEventGalley("settle", 2889L);
            notes = notes + ("," + absorbCargoDelayEventGalleyOut);
            rec = rec.on("verify", 21168L, 14L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_GATE_CHANGED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoSlotRequest = cargoSlotRequestService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoSlotRequest);
            String downCargoCrewPairing = crewcargoFacade.handleCargoCrewPairing(caseId, units + 2L);
            notes = notes + ("|" + downCargoCrewPairing);
            String downCargoETicket = ticketingcargoFacade.handleCargoETicket(caseId, units + 7L);
            notes = notes + ("|" + downCargoETicket);
        }
        return caseId + ":cargodelayevent:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoCrewPairing(caseId, units) moved behind the facade
}
