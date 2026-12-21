package com.vantersea.maintenance;

/** Public entry for the maintenance package; other packages call only this class. */
public final class VTSMaintenanceFacade {
    private final VTSWorkPackageService workPackageService;
    private final VTSDefectReportService defectReportService;
    private final VTSComponentFitService componentFitService;
    private final VTSEngineRunService engineRunService;
    private final VTSAirworthinessCheckService airworthinessCheckService;
    private final VTSHangarSlotService hangarSlotService;
    private final VTSMaintenanceAudit audit;

    public VTSMaintenanceFacade(VTSWorkPackageService workPackageService, VTSDefectReportService defectReportService, VTSComponentFitService componentFitService, VTSEngineRunService engineRunService, VTSAirworthinessCheckService airworthinessCheckService, VTSHangarSlotService hangarSlotService, VTSMaintenanceAudit audit) {
        this.workPackageService = workPackageService;
        this.defectReportService = defectReportService;
        this.componentFitService = componentFitService;
        this.engineRunService = engineRunService;
        this.airworthinessCheckService = airworthinessCheckService;
        this.hangarSlotService = hangarSlotService;
        this.audit = audit;
    }

    public String handleWorkPackage(String caseId, long units) {
        audit.record(caseId, "handleWorkPackage");
        return workPackageService.process(caseId, units);
    }

    public String handleDefectReport(String caseId, long units) {
        audit.record(caseId, "handleDefectReport");
        return defectReportService.process(caseId, units);
    }

    public String handleComponentFit(String caseId, long units) {
        audit.record(caseId, "handleComponentFit");
        return componentFitService.process(caseId, units);
    }

    public String handleEngineRun(String caseId, long units) {
        audit.record(caseId, "handleEngineRun");
        return engineRunService.process(caseId, units);
    }

    public String handleAirworthinessCheck(String caseId, long units) {
        audit.record(caseId, "handleAirworthinessCheck");
        return airworthinessCheckService.process(caseId, units);
    }

    public String handleHangarSlot(String caseId, long units) {
        audit.record(caseId, "handleHangarSlot");
        return hangarSlotService.process(caseId, units);
    }
}
