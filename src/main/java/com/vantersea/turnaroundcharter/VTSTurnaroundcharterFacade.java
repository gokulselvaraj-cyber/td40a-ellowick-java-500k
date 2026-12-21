package com.vantersea.turnaroundcharter;

/** Public entry for the turnaroundcharter package; other packages call only this class. */
public final class VTSTurnaroundcharterFacade {
    private final VTSCharterTurnaroundTaskService charterTurnaroundTaskService;
    private final VTSCharterFuelOrderService charterFuelOrderService;
    private final VTSCharterCateringOrderService charterCateringOrderService;
    private final VTSCharterDeicingJobService charterDeicingJobService;
    private final VTSCharterPushbackRequestService charterPushbackRequestService;
    private final VTSCharterGroundVehicleService charterGroundVehicleService;
    private final VTSTurnaroundcharterAudit audit;

    public VTSTurnaroundcharterFacade(VTSCharterTurnaroundTaskService charterTurnaroundTaskService, VTSCharterFuelOrderService charterFuelOrderService, VTSCharterCateringOrderService charterCateringOrderService, VTSCharterDeicingJobService charterDeicingJobService, VTSCharterPushbackRequestService charterPushbackRequestService, VTSCharterGroundVehicleService charterGroundVehicleService, VTSTurnaroundcharterAudit audit) {
        this.charterTurnaroundTaskService = charterTurnaroundTaskService;
        this.charterFuelOrderService = charterFuelOrderService;
        this.charterCateringOrderService = charterCateringOrderService;
        this.charterDeicingJobService = charterDeicingJobService;
        this.charterPushbackRequestService = charterPushbackRequestService;
        this.charterGroundVehicleService = charterGroundVehicleService;
        this.audit = audit;
    }

    public String handleCharterTurnaroundTask(String caseId, long units) {
        audit.record(caseId, "handleCharterTurnaroundTask");
        return charterTurnaroundTaskService.process(caseId, units);
    }

    public String handleCharterFuelOrder(String caseId, long units) {
        audit.record(caseId, "handleCharterFuelOrder");
        return charterFuelOrderService.process(caseId, units);
    }

    public String handleCharterCateringOrder(String caseId, long units) {
        audit.record(caseId, "handleCharterCateringOrder");
        return charterCateringOrderService.process(caseId, units);
    }

    public String handleCharterDeicingJob(String caseId, long units) {
        audit.record(caseId, "handleCharterDeicingJob");
        return charterDeicingJobService.process(caseId, units);
    }

    public String handleCharterPushbackRequest(String caseId, long units) {
        audit.record(caseId, "handleCharterPushbackRequest");
        return charterPushbackRequestService.process(caseId, units);
    }

    public String handleCharterGroundVehicle(String caseId, long units) {
        audit.record(caseId, "handleCharterGroundVehicle");
        return charterGroundVehicleService.process(caseId, units);
    }
}
