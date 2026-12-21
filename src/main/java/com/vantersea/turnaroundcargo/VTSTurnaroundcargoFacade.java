package com.vantersea.turnaroundcargo;

/** Public entry for the turnaroundcargo package; other packages call only this class. */
public final class VTSTurnaroundcargoFacade {
    private final VTSCargoTurnaroundTaskService cargoTurnaroundTaskService;
    private final VTSCargoFuelOrderService cargoFuelOrderService;
    private final VTSCargoCateringOrderService cargoCateringOrderService;
    private final VTSCargoDeicingJobService cargoDeicingJobService;
    private final VTSCargoPushbackRequestService cargoPushbackRequestService;
    private final VTSCargoGroundVehicleService cargoGroundVehicleService;
    private final VTSTurnaroundcargoAudit audit;

    public VTSTurnaroundcargoFacade(VTSCargoTurnaroundTaskService cargoTurnaroundTaskService, VTSCargoFuelOrderService cargoFuelOrderService, VTSCargoCateringOrderService cargoCateringOrderService, VTSCargoDeicingJobService cargoDeicingJobService, VTSCargoPushbackRequestService cargoPushbackRequestService, VTSCargoGroundVehicleService cargoGroundVehicleService, VTSTurnaroundcargoAudit audit) {
        this.cargoTurnaroundTaskService = cargoTurnaroundTaskService;
        this.cargoFuelOrderService = cargoFuelOrderService;
        this.cargoCateringOrderService = cargoCateringOrderService;
        this.cargoDeicingJobService = cargoDeicingJobService;
        this.cargoPushbackRequestService = cargoPushbackRequestService;
        this.cargoGroundVehicleService = cargoGroundVehicleService;
        this.audit = audit;
    }

    public String handleCargoTurnaroundTask(String caseId, long units) {
        audit.record(caseId, "handleCargoTurnaroundTask");
        return cargoTurnaroundTaskService.process(caseId, units);
    }

    public String handleCargoFuelOrder(String caseId, long units) {
        audit.record(caseId, "handleCargoFuelOrder");
        return cargoFuelOrderService.process(caseId, units);
    }

    public String handleCargoCateringOrder(String caseId, long units) {
        audit.record(caseId, "handleCargoCateringOrder");
        return cargoCateringOrderService.process(caseId, units);
    }

    public String handleCargoDeicingJob(String caseId, long units) {
        audit.record(caseId, "handleCargoDeicingJob");
        return cargoDeicingJobService.process(caseId, units);
    }

    public String handleCargoPushbackRequest(String caseId, long units) {
        audit.record(caseId, "handleCargoPushbackRequest");
        return cargoPushbackRequestService.process(caseId, units);
    }

    public String handleCargoGroundVehicle(String caseId, long units) {
        audit.record(caseId, "handleCargoGroundVehicle");
        return cargoGroundVehicleService.process(caseId, units);
    }
}
