package com.vantersea.controlcargo;

/** Public entry for the controlcargo package; other packages call only this class. */
public final class VTSControlcargoFacade {
    private final VTSCargoFlightPlanService cargoFlightPlanService;
    private final VTSCargoWeatherBriefService cargoWeatherBriefService;
    private final VTSCargoAirspaceNoticeService cargoAirspaceNoticeService;
    private final VTSCargoDiversionCaseService cargoDiversionCaseService;
    private final VTSCargoSlotSwapService cargoSlotSwapService;
    private final VTSCargoDutyLogService cargoDutyLogService;
    private final VTSControlcargoAudit audit;

    public VTSControlcargoFacade(VTSCargoFlightPlanService cargoFlightPlanService, VTSCargoWeatherBriefService cargoWeatherBriefService, VTSCargoAirspaceNoticeService cargoAirspaceNoticeService, VTSCargoDiversionCaseService cargoDiversionCaseService, VTSCargoSlotSwapService cargoSlotSwapService, VTSCargoDutyLogService cargoDutyLogService, VTSControlcargoAudit audit) {
        this.cargoFlightPlanService = cargoFlightPlanService;
        this.cargoWeatherBriefService = cargoWeatherBriefService;
        this.cargoAirspaceNoticeService = cargoAirspaceNoticeService;
        this.cargoDiversionCaseService = cargoDiversionCaseService;
        this.cargoSlotSwapService = cargoSlotSwapService;
        this.cargoDutyLogService = cargoDutyLogService;
        this.audit = audit;
    }

    public String handleCargoFlightPlan(String caseId, long units) {
        audit.record(caseId, "handleCargoFlightPlan");
        return cargoFlightPlanService.process(caseId, units);
    }

    public String handleCargoWeatherBrief(String caseId, long units) {
        audit.record(caseId, "handleCargoWeatherBrief");
        return cargoWeatherBriefService.process(caseId, units);
    }

    public String handleCargoAirspaceNotice(String caseId, long units) {
        audit.record(caseId, "handleCargoAirspaceNotice");
        return cargoAirspaceNoticeService.process(caseId, units);
    }

    public String handleCargoDiversionCase(String caseId, long units) {
        audit.record(caseId, "handleCargoDiversionCase");
        return cargoDiversionCaseService.process(caseId, units);
    }

    public String handleCargoSlotSwap(String caseId, long units) {
        audit.record(caseId, "handleCargoSlotSwap");
        return cargoSlotSwapService.process(caseId, units);
    }

    public String handleCargoDutyLog(String caseId, long units) {
        audit.record(caseId, "handleCargoDutyLog");
        return cargoDutyLogService.process(caseId, units);
    }
}
