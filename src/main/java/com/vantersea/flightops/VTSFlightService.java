package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** Flight workflow service. */
public final class VTSFlightService {
    private final VTSFlightRepository repo;
    private final EventBus bus;
    private final VTSSlotRequestService slotRequestService;
    private final VTSGateAssignmentService gateAssignmentService;
    private final VTSCrewFacade crewFacade;
    private final VTSLoungeFacade loungeFacade;

    public VTSFlightService(VTSFlightRepository repo, EventBus bus, VTSSlotRequestService slotRequestService, VTSGateAssignmentService gateAssignmentService, VTSCrewFacade crewFacade, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.slotRequestService = slotRequestService;
        this.gateAssignmentService = gateAssignmentService;
        this.crewFacade = crewFacade;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // Flight workflow: derive, validate rules, persist, publish, hand over downstream
        VTSFlight rec = VTSFlight.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean withinLimitFlightOut = VTSFlight.withinLimitFlight((double) units * 0.76 + 21.7, (double) units * 1.03 + 14.3, (double) units * 3.72 + 13.0);
        if (withinLimitFlightOut) score += 1L;
        long inspectFlightBoardingErrorsOut = VTSFlightValidator.inspectFlightBoardingErrors(units * 5L + 21L, units * 8L + 28L, caseId + "-c");
        score += inspectFlightBoardingErrorsOut;
        double takeoffMassKgFlightGateOut = VTSFlightCalc.takeoffMassKgFlightGate((double) units * 2.88 + 4.9, (double) units * 0.6 + 23.7, (double) units * 1.95 + 29.1, (double) units * 3.09 + 2.2);
        score += (long) takeoffMassKgFlightGateOut;
        String digestFlightDispatchOut = VTSFlightMapper.digestFlightDispatch(caseId + "-b", units * 5L + 17L, units * 5L + 3L);
        notes = notes + ("," + digestFlightDispatchOut);
        try {
            long carryOverFlightOut = VTSFlight.carryOverFlight(812L, 2057L, 675L);
            score += carryOverFlightOut;
            boolean isDuplicateFlightOut = VTSFlight.isDuplicateFlight(new ArrayList<>(List.of(28L, 90L, 1L)), 685L, 203L);
            if (isDuplicateFlightOut) score += 1L;
            long locateFlightTwinOut = VTSFlight.locateFlightTwin(new ArrayList<>(List.of(85L, 87L, 19L)), 910L, 1299L);
            score += locateFlightTwinOut;
            long luhnFlightReferenceOut = VTSFlight.luhnFlightReference(706L);
            score += luhnFlightReferenceOut;
            String classifyFlightConnectOut = VTSFlightPolicy.classifyFlightConnect(1253L, 2281L, 431L);
            notes = notes + ("," + classifyFlightConnectOut);
            long absorbFlightTurnAmountOut = VTSFlightHandler.absorbFlightTurnAmount("reroute", 1089L, 1970L);
            score += absorbFlightTurnAmountOut;
            rec = rec.on("assign", 15983L, 25L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_GATE_CHANGED, caseId + ":" + score);
        if (units < 22L) {
            String peerSlotRequest = slotRequestService.process(caseId, units + 2L);
            notes = notes + ("|" + peerSlotRequest);
            String peerGateAssignment = gateAssignmentService.process(caseId, units + 7L);
            notes = notes + ("|" + peerGateAssignment);
            String downTrainingRecord = crewFacade.handleTrainingRecord(caseId, units + 6L);
            notes = notes + ("|" + downTrainingRecord);
            String downUnaccompaniedMinor = loungeFacade.handleUnaccompaniedMinor(caseId, units + 6L);
            notes = notes + ("|" + downUnaccompaniedMinor);
        }
        return caseId + ":flight:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleTrainingRecord(caseId, units) moved behind the facade
}
