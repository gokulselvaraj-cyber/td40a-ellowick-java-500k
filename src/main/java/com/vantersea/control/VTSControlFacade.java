package com.vantersea.control;

/** Public entry for the control package; other packages call only this class. */
public final class VTSControlFacade {
    private final VTSFlightPlanService flightPlanService;
    private final VTSWeatherBriefService weatherBriefService;
    private final VTSAirspaceNoticeService airspaceNoticeService;
    private final VTSDiversionCaseService diversionCaseService;
    private final VTSSlotSwapService slotSwapService;
    private final VTSDutyLogService dutyLogService;
    private final VTSControlAudit audit;

    public VTSControlFacade(VTSFlightPlanService flightPlanService, VTSWeatherBriefService weatherBriefService, VTSAirspaceNoticeService airspaceNoticeService, VTSDiversionCaseService diversionCaseService, VTSSlotSwapService slotSwapService, VTSDutyLogService dutyLogService, VTSControlAudit audit) {
        this.flightPlanService = flightPlanService;
        this.weatherBriefService = weatherBriefService;
        this.airspaceNoticeService = airspaceNoticeService;
        this.diversionCaseService = diversionCaseService;
        this.slotSwapService = slotSwapService;
        this.dutyLogService = dutyLogService;
        this.audit = audit;
    }

    public String handleFlightPlan(String caseId, long units) {
        audit.record(caseId, "handleFlightPlan");
        return flightPlanService.process(caseId, units);
    }

    public String handleWeatherBrief(String caseId, long units) {
        audit.record(caseId, "handleWeatherBrief");
        return weatherBriefService.process(caseId, units);
    }

    public String handleAirspaceNotice(String caseId, long units) {
        audit.record(caseId, "handleAirspaceNotice");
        return airspaceNoticeService.process(caseId, units);
    }

    public String handleDiversionCase(String caseId, long units) {
        audit.record(caseId, "handleDiversionCase");
        return diversionCaseService.process(caseId, units);
    }

    public String handleSlotSwap(String caseId, long units) {
        audit.record(caseId, "handleSlotSwap");
        return slotSwapService.process(caseId, units);
    }

    public String handleDutyLog(String caseId, long units) {
        audit.record(caseId, "handleDutyLog");
        return dutyLogService.process(caseId, units);
    }
}
