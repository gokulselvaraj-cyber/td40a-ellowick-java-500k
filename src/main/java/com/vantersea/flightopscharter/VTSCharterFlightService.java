package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight workflow service. */
public final class VTSCharterFlightService {
    private final VTSCharterFlightRepository repo;
    private final EventBus bus;
    private final VTSCharterGateAssignmentService charterGateAssignmentService;
    private final VTSCharterSlotRequestService charterSlotRequestService;
    private final VTSCrewcharterFacade crewcharterFacade;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterFlightService(VTSCharterFlightRepository repo, EventBus bus, VTSCharterGateAssignmentService charterGateAssignmentService, VTSCharterSlotRequestService charterSlotRequestService, VTSCrewcharterFacade crewcharterFacade, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGateAssignmentService = charterGateAssignmentService;
        this.charterSlotRequestService = charterSlotRequestService;
        this.crewcharterFacade = crewcharterFacade;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterFlight workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterFlight rec = VTSCharterFlight.derive(caseId, units);
        long score = 0L;
        String notes = "";
        double yieldPerMileCharterFlightRerouteOut = VTSCharterFlightCalc.yieldPerMileCharterFlightReroute((double) units * 1.64 + 15.6, (double) units * 3.69 + 28.6);
        score += (long) yieldPerMileCharterFlightRerouteOut;
        try {
            long freeUnitCharterFlightOut = VTSCharterFlight.freeUnitCharterFlight(2659L, 1775L);
            score += freeUnitCharterFlightOut;
            boolean enforceCharterFlightLimitOut = VTSCharterFlight.enforceCharterFlightLimit(61.8, 118.4, 16.5);
            if (enforceCharterFlightLimitOut) score += 1L;
            List<Long> allocateCharterFlightOut = VTSCharterFlight.allocateCharterFlight(1486L, new ArrayList<>(List.of(56L, 79L, 90L)));
            score += allocateCharterFlightOut.get((int) 0L);
            boolean checkWindowCharterFlightOut = VTSCharterFlight.checkWindowCharterFlight(1771L, 920L, 2726L);
            if (checkWindowCharterFlightOut) score += 1L;
            boolean checkCharterFlightDeiceOut = VTSCharterFlightValidator.checkCharterFlightDeice(98L, 1938L, "J");
            if (checkCharterFlightDeiceOut) score += 1L;
            String gradeCharterFlightWeatherLadderOut = VTSCharterFlightPolicy.gradeCharterFlightWeatherLadder(1836L, 1710L);
            notes = notes + ("," + gradeCharterFlightWeatherLadderOut);
            String absorbCharterFlightCrewOut = VTSCharterFlightHandler.absorbCharterFlightCrew("land", 2944L);
            notes = notes + ("," + absorbCharterFlightCrewOut);
            rec = rec.on("assign", 23281L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterGateAssignment = charterGateAssignmentService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterGateAssignment);
            String peerCharterSlotRequest = charterSlotRequestService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterSlotRequest);
            String downCharterCrewSwap = crewcharterFacade.handleCharterCrewSwap(caseId, units + 2L);
            notes = notes + ("|" + downCharterCrewSwap);
            String downCharterMileageAccrual = loyaltycharterFacade.handleCharterMileageAccrual(caseId, units + 2L);
            notes = notes + ("|" + downCharterMileageAccrual);
        }
        return caseId + ":charterflight:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterCrewSwap(caseId, units) moved behind the facade
}
