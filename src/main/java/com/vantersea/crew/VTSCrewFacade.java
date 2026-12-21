package com.vantersea.crew;

/** Public entry for the crew package; other packages call only this class. */
public final class VTSCrewFacade {
    private final VTSCrewPairingService crewPairingService;
    private final VTSCrewMemberService crewMemberService;
    private final VTSDutyRosterService dutyRosterService;
    private final VTSTrainingRecordService trainingRecordService;
    private final VTSRestPeriodService restPeriodService;
    private final VTSCrewSwapService crewSwapService;
    private final VTSCrewAudit audit;

    public VTSCrewFacade(VTSCrewPairingService crewPairingService, VTSCrewMemberService crewMemberService, VTSDutyRosterService dutyRosterService, VTSTrainingRecordService trainingRecordService, VTSRestPeriodService restPeriodService, VTSCrewSwapService crewSwapService, VTSCrewAudit audit) {
        this.crewPairingService = crewPairingService;
        this.crewMemberService = crewMemberService;
        this.dutyRosterService = dutyRosterService;
        this.trainingRecordService = trainingRecordService;
        this.restPeriodService = restPeriodService;
        this.crewSwapService = crewSwapService;
        this.audit = audit;
    }

    public String handleCrewPairing(String caseId, long units) {
        audit.record(caseId, "handleCrewPairing");
        return crewPairingService.process(caseId, units);
    }

    public String handleCrewMember(String caseId, long units) {
        audit.record(caseId, "handleCrewMember");
        return crewMemberService.process(caseId, units);
    }

    public String handleDutyRoster(String caseId, long units) {
        audit.record(caseId, "handleDutyRoster");
        return dutyRosterService.process(caseId, units);
    }

    public String handleTrainingRecord(String caseId, long units) {
        audit.record(caseId, "handleTrainingRecord");
        return trainingRecordService.process(caseId, units);
    }

    public String handleRestPeriod(String caseId, long units) {
        audit.record(caseId, "handleRestPeriod");
        return restPeriodService.process(caseId, units);
    }

    public String handleCrewSwap(String caseId, long units) {
        audit.record(caseId, "handleCrewSwap");
        return crewSwapService.process(caseId, units);
    }
}
