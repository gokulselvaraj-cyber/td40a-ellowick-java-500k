package com.vantersea.flightopscargo;

/** Public entry for the flightopscargo package; other packages call only this class. */
public final class VTSFlightopscargoFacade {
    private final VTSCargoFlightService cargoFlightService;
    private final VTSCargoRotationService cargoRotationService;
    private final VTSCargoAircraftService cargoAircraftService;
    private final VTSCargoGateAssignmentService cargoGateAssignmentService;
    private final VTSCargoDelayEventService cargoDelayEventService;
    private final VTSCargoSlotRequestService cargoSlotRequestService;
    private final VTSFlightopscargoAudit audit;

    public VTSFlightopscargoFacade(VTSCargoFlightService cargoFlightService, VTSCargoRotationService cargoRotationService, VTSCargoAircraftService cargoAircraftService, VTSCargoGateAssignmentService cargoGateAssignmentService, VTSCargoDelayEventService cargoDelayEventService, VTSCargoSlotRequestService cargoSlotRequestService, VTSFlightopscargoAudit audit) {
        this.cargoFlightService = cargoFlightService;
        this.cargoRotationService = cargoRotationService;
        this.cargoAircraftService = cargoAircraftService;
        this.cargoGateAssignmentService = cargoGateAssignmentService;
        this.cargoDelayEventService = cargoDelayEventService;
        this.cargoSlotRequestService = cargoSlotRequestService;
        this.audit = audit;
    }

    public String handleCargoFlight(String caseId, long units) {
        audit.record(caseId, "handleCargoFlight");
        return cargoFlightService.process(caseId, units);
    }

    public String handleCargoRotation(String caseId, long units) {
        audit.record(caseId, "handleCargoRotation");
        return cargoRotationService.process(caseId, units);
    }

    public String handleCargoAircraft(String caseId, long units) {
        audit.record(caseId, "handleCargoAircraft");
        return cargoAircraftService.process(caseId, units);
    }

    public String handleCargoGateAssignment(String caseId, long units) {
        audit.record(caseId, "handleCargoGateAssignment");
        return cargoGateAssignmentService.process(caseId, units);
    }

    public String handleCargoDelayEvent(String caseId, long units) {
        audit.record(caseId, "handleCargoDelayEvent");
        return cargoDelayEventService.process(caseId, units);
    }

    public String handleCargoSlotRequest(String caseId, long units) {
        audit.record(caseId, "handleCargoSlotRequest");
        return cargoSlotRequestService.process(caseId, units);
    }
}
