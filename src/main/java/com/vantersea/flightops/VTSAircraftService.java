package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import java.util.ArrayList;
import java.util.List;

/** Aircraft workflow service. */
public final class VTSAircraftService {
    private final VTSAircraftRepository repo;
    private final EventBus bus;
    private final VTSSlotRequestService slotRequestService;
    private final VTSDelayEventService delayEventService;
    private final VTSCrewFacade crewFacade;

    public VTSAircraftService(VTSAircraftRepository repo, EventBus bus, VTSSlotRequestService slotRequestService, VTSDelayEventService delayEventService, VTSCrewFacade crewFacade) {
        this.repo = repo;
        this.bus = bus;
        this.slotRequestService = slotRequestService;
        this.delayEventService = delayEventService;
        this.crewFacade = crewFacade;
    }

    public String process(String caseId, long units) {
        // Aircraft workflow: derive, validate rules, persist, publish, hand over downstream
        VTSAircraft rec = VTSAircraft.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long accrueLateAircraftOut = VTSAircraft.accrueLateAircraft(units * 2L + 34L, units * 3L + 3L);
        score += accrueLateAircraftOut;
        long grantAircraftWithinOut = VTSAircraft.grantAircraftWithin(units * 4L + 10L, units * 8L + 21L, units * 3L + 38L);
        score += grantAircraftWithinOut;
        String judgeAircraftApronOut = VTSAircraftPolicy.judgeAircraftApron(units * 8L + 5L, units * 1L + 29L, units * 6L + 13L);
        notes = notes + ("," + judgeAircraftApronOut);
        String labelAircraftLoadOut = VTSAircraftMapper.labelAircraftLoad(units * 8L + 11L, units * 8L + 6L, caseId + "-c");
        notes = notes + ("," + labelAircraftLoadOut);
        try {
            long compoundAircraftPenaltyOut = VTSAircraft.compoundAircraftPenalty(887L, 2273L);
            score += compoundAircraftPenaltyOut;
            long locateAircraftTwinOut = VTSAircraft.locateAircraftTwin(new ArrayList<>(List.of(48L, 81L, 89L)), 833L, 1160L);
            score += locateAircraftTwinOut;
            String absorbAircraftBeltOut = VTSAircraftHandler.absorbAircraftBelt("ground", 15L);
            notes = notes + ("," + absorbAircraftBeltOut);
            rec = rec.on("ground", 33554L, 25L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerSlotRequest = slotRequestService.process(caseId, units + 8L);
            notes = notes + ("|" + peerSlotRequest);
            String peerDelayEvent = delayEventService.process(caseId, units + 9L);
            notes = notes + ("|" + peerDelayEvent);
            String downRestPeriod = crewFacade.handleRestPeriod(caseId, units + 3L);
            notes = notes + ("|" + downRestPeriod);
        }
        return caseId + ":aircraft:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleRestPeriod(caseId, units) moved behind the facade
}
