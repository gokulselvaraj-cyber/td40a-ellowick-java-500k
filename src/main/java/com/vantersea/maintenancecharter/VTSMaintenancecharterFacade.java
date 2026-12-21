package com.vantersea.maintenancecharter;

/** Public entry for the maintenancecharter package; other packages call only this class. */
public final class VTSMaintenancecharterFacade {
    private final VTSCharterWorkPackageService charterWorkPackageService;
    private final VTSCharterDefectReportService charterDefectReportService;
    private final VTSCharterComponentFitService charterComponentFitService;
    private final VTSCharterEngineRunService charterEngineRunService;
    private final VTSCharterAirworthinessCheckService charterAirworthinessCheckService;
    private final VTSCharterHangarSlotService charterHangarSlotService;
    private final VTSMaintenancecharterAudit audit;

    public VTSMaintenancecharterFacade(VTSCharterWorkPackageService charterWorkPackageService, VTSCharterDefectReportService charterDefectReportService, VTSCharterComponentFitService charterComponentFitService, VTSCharterEngineRunService charterEngineRunService, VTSCharterAirworthinessCheckService charterAirworthinessCheckService, VTSCharterHangarSlotService charterHangarSlotService, VTSMaintenancecharterAudit audit) {
        this.charterWorkPackageService = charterWorkPackageService;
        this.charterDefectReportService = charterDefectReportService;
        this.charterComponentFitService = charterComponentFitService;
        this.charterEngineRunService = charterEngineRunService;
        this.charterAirworthinessCheckService = charterAirworthinessCheckService;
        this.charterHangarSlotService = charterHangarSlotService;
        this.audit = audit;
    }

    public String handleCharterWorkPackage(String caseId, long units) {
        audit.record(caseId, "handleCharterWorkPackage");
        return charterWorkPackageService.process(caseId, units);
    }

    public String handleCharterDefectReport(String caseId, long units) {
        audit.record(caseId, "handleCharterDefectReport");
        return charterDefectReportService.process(caseId, units);
    }

    public String handleCharterComponentFit(String caseId, long units) {
        audit.record(caseId, "handleCharterComponentFit");
        return charterComponentFitService.process(caseId, units);
    }

    public String handleCharterEngineRun(String caseId, long units) {
        audit.record(caseId, "handleCharterEngineRun");
        return charterEngineRunService.process(caseId, units);
    }

    public String handleCharterAirworthinessCheck(String caseId, long units) {
        audit.record(caseId, "handleCharterAirworthinessCheck");
        return charterAirworthinessCheckService.process(caseId, units);
    }

    public String handleCharterHangarSlot(String caseId, long units) {
        audit.record(caseId, "handleCharterHangarSlot");
        return charterHangarSlotService.process(caseId, units);
    }
}
