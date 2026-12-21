package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent workflow service. */
public final class VTSDelayEventService {
    private final VTSDelayEventRepository repo;
    private final EventBus bus;
    private final VTSSlotRequestService slotRequestService;
    private final VTSCrewFacade crewFacade;

    public VTSDelayEventService(VTSDelayEventRepository repo, EventBus bus, VTSSlotRequestService slotRequestService, VTSCrewFacade crewFacade) {
        this.repo = repo;
        this.bus = bus;
        this.slotRequestService = slotRequestService;
        this.crewFacade = crewFacade;
    }

    public String process(String caseId, long units) {
        // DelayEvent workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDelayEvent rec = VTSDelayEvent.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long prorateDelayEventDaysOut = VTSDelayEvent.prorateDelayEventDays(units * 6L + 15L, units * 3L + 14L, units * 5L + 29L);
        score += prorateDelayEventDaysOut;
        long pointsLoadingDelayEventOut = VTSDelayEvent.pointsLoadingDelayEvent(units * 9L + 12L, units * 7L + 13L);
        score += pointsLoadingDelayEventOut;
        long luhnDelayEventReferenceOut = VTSDelayEvent.luhnDelayEventReference(units * 8L + 29L);
        score += luhnDelayEventReferenceOut;
        double crewDutyHoursDelayEventSlottingOut = VTSDelayEventCalc.crewDutyHoursDelayEventSlotting((double) units * 3.29 + 16.5, (double) units * 2.46 + 7.7, (double) units * 3.44 + 18.1);
        score += (long) crewDutyHoursDelayEventSlottingOut;
        try {
            List<Long> apportionDelayEventLinesOut = VTSDelayEvent.apportionDelayEventLines(858L, new ArrayList<>(List.of(85L, 85L, 90L)));
            score += apportionDelayEventLinesOut.get((int) 0L);
            long nearestDelayEventPointOut = VTSDelayEvent.nearestDelayEventPoint(167L, new ArrayList<>(List.of(54L, 66L, 73L)));
            score += nearestDelayEventPointOut;
            boolean inspectDelayEventBlockOut = VTSDelayEventValidator.inspectDelayEventBlock(2380L, 434L);
            if (inspectDelayEventBlockOut) score += 1L;
            String handleDelayEventSectorOut = VTSDelayEventHandler.handleDelayEventSector("verify", 1204L);
            notes = notes + ("," + handleDelayEventSectorOut);
            rec = rec.on("verify", 28536L, 30L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerSlotRequest = slotRequestService.process(caseId, units + 1L);
            notes = notes + ("|" + peerSlotRequest);
            String downCrewSwap = crewFacade.handleCrewSwap(caseId, units + 1L);
            notes = notes + ("|" + downCrewSwap);
        }
        return caseId + ":delayevent:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleCrewSwap(caseId, units) moved behind the facade
}
