package com.vantersea.flightopscharter;

/** Public entry for the flightopscharter package; other packages call only this class. */
public final class VTSFlightopscharterFacade {
    private final VTSCharterFlightService charterFlightService;
    private final VTSCharterRotationService charterRotationService;
    private final VTSCharterAircraftService charterAircraftService;
    private final VTSCharterGateAssignmentService charterGateAssignmentService;
    private final VTSCharterDelayEventService charterDelayEventService;
    private final VTSCharterSlotRequestService charterSlotRequestService;
    private final VTSFlightopscharterAudit audit;

    public VTSFlightopscharterFacade(VTSCharterFlightService charterFlightService, VTSCharterRotationService charterRotationService, VTSCharterAircraftService charterAircraftService, VTSCharterGateAssignmentService charterGateAssignmentService, VTSCharterDelayEventService charterDelayEventService, VTSCharterSlotRequestService charterSlotRequestService, VTSFlightopscharterAudit audit) {
        this.charterFlightService = charterFlightService;
        this.charterRotationService = charterRotationService;
        this.charterAircraftService = charterAircraftService;
        this.charterGateAssignmentService = charterGateAssignmentService;
        this.charterDelayEventService = charterDelayEventService;
        this.charterSlotRequestService = charterSlotRequestService;
        this.audit = audit;
    }

    public String handleCharterFlight(String caseId, long units) {
        audit.record(caseId, "handleCharterFlight");
        return charterFlightService.process(caseId, units);
    }

    public String handleCharterRotation(String caseId, long units) {
        audit.record(caseId, "handleCharterRotation");
        return charterRotationService.process(caseId, units);
    }

    public String handleCharterAircraft(String caseId, long units) {
        audit.record(caseId, "handleCharterAircraft");
        return charterAircraftService.process(caseId, units);
    }

    public String handleCharterGateAssignment(String caseId, long units) {
        audit.record(caseId, "handleCharterGateAssignment");
        return charterGateAssignmentService.process(caseId, units);
    }

    public String handleCharterDelayEvent(String caseId, long units) {
        audit.record(caseId, "handleCharterDelayEvent");
        return charterDelayEventService.process(caseId, units);
    }

    public String handleCharterSlotRequest(String caseId, long units) {
        audit.record(caseId, "handleCharterSlotRequest");
        return charterSlotRequestService.process(caseId, units);
    }
}
