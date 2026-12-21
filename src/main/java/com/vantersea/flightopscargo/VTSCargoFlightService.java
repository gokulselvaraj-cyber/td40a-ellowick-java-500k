package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight workflow service. */
public final class VTSCargoFlightService {
    private final VTSCargoFlightRepository repo;
    private final EventBus bus;
    private final VTSCargoGateAssignmentService cargoGateAssignmentService;
    private final VTSCrewcargoFacade crewcargoFacade;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoFlightService(VTSCargoFlightRepository repo, EventBus bus, VTSCargoGateAssignmentService cargoGateAssignmentService, VTSCrewcargoFacade crewcargoFacade, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGateAssignmentService = cargoGateAssignmentService;
        this.crewcargoFacade = crewcargoFacade;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoFlight workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoFlight rec = VTSCargoFlight.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String calendarCargoFlightOut = VTSCargoFlight.calendarCargoFlight(units * 3L + 4L, units * 2L + 40L);
        notes = notes + ("," + calendarCargoFlightOut);
        long nearestCargoFlightPointOut = VTSCargoFlight.nearestCargoFlightPoint(units * 6L + 26L, new ArrayList<>(List.of(units * 3L + 20L, units * 1L + 16L, units * 8L + 23L, units * 1L + 36L)));
        score += nearestCargoFlightPointOut;
        double yieldPerMileCargoFlightPushbackOut = VTSCargoFlightCalc.yieldPerMileCargoFlightPushback((double) units * 3.73 + 10.0, (double) units * 0.58 + 29.2);
        score += (long) yieldPerMileCargoFlightPushbackOut;
        try {
            long fairShareCargoFlightOut = VTSCargoFlight.fairShareCargoFlight(2422L, 1612L);
            score += fairShareCargoFlightOut;
            long splitCargoFlightLevyOut = VTSCargoFlight.splitCargoFlightLevy(2201L, 2895L, 1566L);
            score += splitCargoFlightLevyOut;
            long discountCargoFlightOut = VTSCargoFlight.discountCargoFlight(1809L, 1772L, false);
            score += discountCargoFlightOut;
            String inspectCargoFlightHangarNotesOut = VTSCargoFlightValidator.inspectCargoFlightHangarNotes(1082L, 1150L);
            notes = notes + ("," + inspectCargoFlightHangarNotesOut);
            String classifyCargoFlightKioskLadderOut = VTSCargoFlightPolicy.classifyCargoFlightKioskLadder(2302L, 82L);
            notes = notes + ("," + classifyCargoFlightKioskLadderOut);
            rec = rec.on("assign", 19205L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoGateAssignment = cargoGateAssignmentService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoGateAssignment);
            String downCargoCrewSwap = crewcargoFacade.handleCargoCrewSwap(caseId, units + 3L);
            notes = notes + ("|" + downCargoCrewSwap);
            String downCargoUnaccompaniedMinor = loungecargoFacade.handleCargoUnaccompaniedMinor(caseId, units + 9L);
            notes = notes + ("|" + downCargoUnaccompaniedMinor);
        }
        return caseId + ":cargoflight:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoCrewSwap(caseId, units) moved behind the facade
}
