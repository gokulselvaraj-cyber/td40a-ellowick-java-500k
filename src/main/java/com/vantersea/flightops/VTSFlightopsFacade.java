package com.vantersea.flightops;

/** Public entry for the flightops package; other packages call only this class. */
public final class VTSFlightopsFacade {
    private final VTSFlightService flightService;
    private final VTSRotationService rotationService;
    private final VTSAircraftService aircraftService;
    private final VTSGateAssignmentService gateAssignmentService;
    private final VTSDelayEventService delayEventService;
    private final VTSSlotRequestService slotRequestService;
    private final VTSFlightopsAudit audit;

    public VTSFlightopsFacade(VTSFlightService flightService, VTSRotationService rotationService, VTSAircraftService aircraftService, VTSGateAssignmentService gateAssignmentService, VTSDelayEventService delayEventService, VTSSlotRequestService slotRequestService, VTSFlightopsAudit audit) {
        this.flightService = flightService;
        this.rotationService = rotationService;
        this.aircraftService = aircraftService;
        this.gateAssignmentService = gateAssignmentService;
        this.delayEventService = delayEventService;
        this.slotRequestService = slotRequestService;
        this.audit = audit;
    }

    public String handleFlight(String caseId, long units) {
        audit.record(caseId, "handleFlight");
        return flightService.process(caseId, units);
    }

    public String handleRotation(String caseId, long units) {
        audit.record(caseId, "handleRotation");
        return rotationService.process(caseId, units);
    }

    public String handleAircraft(String caseId, long units) {
        audit.record(caseId, "handleAircraft");
        return aircraftService.process(caseId, units);
    }

    public String handleGateAssignment(String caseId, long units) {
        audit.record(caseId, "handleGateAssignment");
        return gateAssignmentService.process(caseId, units);
    }

    public String handleDelayEvent(String caseId, long units) {
        audit.record(caseId, "handleDelayEvent");
        return delayEventService.process(caseId, units);
    }

    public String handleSlotRequest(String caseId, long units) {
        audit.record(caseId, "handleSlotRequest");
        return slotRequestService.process(caseId, units);
    }
}
