package com.vantersea.maintenancecargo;

/** Public entry for the maintenancecargo package; other packages call only this class. */
public final class VTSMaintenancecargoFacade {
    private final VTSCargoWorkPackageService cargoWorkPackageService;
    private final VTSCargoDefectReportService cargoDefectReportService;
    private final VTSCargoComponentFitService cargoComponentFitService;
    private final VTSCargoEngineRunService cargoEngineRunService;
    private final VTSCargoAirworthinessCheckService cargoAirworthinessCheckService;
    private final VTSCargoHangarSlotService cargoHangarSlotService;
    private final VTSMaintenancecargoAudit audit;

    public VTSMaintenancecargoFacade(VTSCargoWorkPackageService cargoWorkPackageService, VTSCargoDefectReportService cargoDefectReportService, VTSCargoComponentFitService cargoComponentFitService, VTSCargoEngineRunService cargoEngineRunService, VTSCargoAirworthinessCheckService cargoAirworthinessCheckService, VTSCargoHangarSlotService cargoHangarSlotService, VTSMaintenancecargoAudit audit) {
        this.cargoWorkPackageService = cargoWorkPackageService;
        this.cargoDefectReportService = cargoDefectReportService;
        this.cargoComponentFitService = cargoComponentFitService;
        this.cargoEngineRunService = cargoEngineRunService;
        this.cargoAirworthinessCheckService = cargoAirworthinessCheckService;
        this.cargoHangarSlotService = cargoHangarSlotService;
        this.audit = audit;
    }

    public String handleCargoWorkPackage(String caseId, long units) {
        audit.record(caseId, "handleCargoWorkPackage");
        return cargoWorkPackageService.process(caseId, units);
    }

    public String handleCargoDefectReport(String caseId, long units) {
        audit.record(caseId, "handleCargoDefectReport");
        return cargoDefectReportService.process(caseId, units);
    }

    public String handleCargoComponentFit(String caseId, long units) {
        audit.record(caseId, "handleCargoComponentFit");
        return cargoComponentFitService.process(caseId, units);
    }

    public String handleCargoEngineRun(String caseId, long units) {
        audit.record(caseId, "handleCargoEngineRun");
        return cargoEngineRunService.process(caseId, units);
    }

    public String handleCargoAirworthinessCheck(String caseId, long units) {
        audit.record(caseId, "handleCargoAirworthinessCheck");
        return cargoAirworthinessCheckService.process(caseId, units);
    }

    public String handleCargoHangarSlot(String caseId, long units) {
        audit.record(caseId, "handleCargoHangarSlot");
        return cargoHangarSlotService.process(caseId, units);
    }
}
