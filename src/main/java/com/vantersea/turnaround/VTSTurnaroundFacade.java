package com.vantersea.turnaround;

/** Public entry for the turnaround package; other packages call only this class. */
public final class VTSTurnaroundFacade {
    private final VTSTurnaroundTaskService turnaroundTaskService;
    private final VTSFuelOrderService fuelOrderService;
    private final VTSCateringOrderService cateringOrderService;
    private final VTSDeicingJobService deicingJobService;
    private final VTSPushbackRequestService pushbackRequestService;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSTurnaroundAudit audit;

    public VTSTurnaroundFacade(VTSTurnaroundTaskService turnaroundTaskService, VTSFuelOrderService fuelOrderService, VTSCateringOrderService cateringOrderService, VTSDeicingJobService deicingJobService, VTSPushbackRequestService pushbackRequestService, VTSGroundVehicleService groundVehicleService, VTSTurnaroundAudit audit) {
        this.turnaroundTaskService = turnaroundTaskService;
        this.fuelOrderService = fuelOrderService;
        this.cateringOrderService = cateringOrderService;
        this.deicingJobService = deicingJobService;
        this.pushbackRequestService = pushbackRequestService;
        this.groundVehicleService = groundVehicleService;
        this.audit = audit;
    }

    public String handleTurnaroundTask(String caseId, long units) {
        audit.record(caseId, "handleTurnaroundTask");
        return turnaroundTaskService.process(caseId, units);
    }

    public String handleFuelOrder(String caseId, long units) {
        audit.record(caseId, "handleFuelOrder");
        return fuelOrderService.process(caseId, units);
    }

    public String handleCateringOrder(String caseId, long units) {
        audit.record(caseId, "handleCateringOrder");
        return cateringOrderService.process(caseId, units);
    }

    public String handleDeicingJob(String caseId, long units) {
        audit.record(caseId, "handleDeicingJob");
        return deicingJobService.process(caseId, units);
    }

    public String handlePushbackRequest(String caseId, long units) {
        audit.record(caseId, "handlePushbackRequest");
        return pushbackRequestService.process(caseId, units);
    }

    public String handleGroundVehicle(String caseId, long units) {
        audit.record(caseId, "handleGroundVehicle");
        return groundVehicleService.process(caseId, units);
    }
}
