package com.vantersea.controlcharter;

/** Public entry for the controlcharter package; other packages call only this class. */
public final class VTSControlcharterFacade {
    private final VTSCharterFlightPlanService charterFlightPlanService;
    private final VTSCharterWeatherBriefService charterWeatherBriefService;
    private final VTSCharterAirspaceNoticeService charterAirspaceNoticeService;
    private final VTSCharterDiversionCaseService charterDiversionCaseService;
    private final VTSCharterSlotSwapService charterSlotSwapService;
    private final VTSCharterDutyLogService charterDutyLogService;
    private final VTSControlcharterAudit audit;

    public VTSControlcharterFacade(VTSCharterFlightPlanService charterFlightPlanService, VTSCharterWeatherBriefService charterWeatherBriefService, VTSCharterAirspaceNoticeService charterAirspaceNoticeService, VTSCharterDiversionCaseService charterDiversionCaseService, VTSCharterSlotSwapService charterSlotSwapService, VTSCharterDutyLogService charterDutyLogService, VTSControlcharterAudit audit) {
        this.charterFlightPlanService = charterFlightPlanService;
        this.charterWeatherBriefService = charterWeatherBriefService;
        this.charterAirspaceNoticeService = charterAirspaceNoticeService;
        this.charterDiversionCaseService = charterDiversionCaseService;
        this.charterSlotSwapService = charterSlotSwapService;
        this.charterDutyLogService = charterDutyLogService;
        this.audit = audit;
    }

    public String handleCharterFlightPlan(String caseId, long units) {
        audit.record(caseId, "handleCharterFlightPlan");
        return charterFlightPlanService.process(caseId, units);
    }

    public String handleCharterWeatherBrief(String caseId, long units) {
        audit.record(caseId, "handleCharterWeatherBrief");
        return charterWeatherBriefService.process(caseId, units);
    }

    public String handleCharterAirspaceNotice(String caseId, long units) {
        audit.record(caseId, "handleCharterAirspaceNotice");
        return charterAirspaceNoticeService.process(caseId, units);
    }

    public String handleCharterDiversionCase(String caseId, long units) {
        audit.record(caseId, "handleCharterDiversionCase");
        return charterDiversionCaseService.process(caseId, units);
    }

    public String handleCharterSlotSwap(String caseId, long units) {
        audit.record(caseId, "handleCharterSlotSwap");
        return charterSlotSwapService.process(caseId, units);
    }

    public String handleCharterDutyLog(String caseId, long units) {
        audit.record(caseId, "handleCharterDutyLog");
        return charterDutyLogService.process(caseId, units);
    }
}
