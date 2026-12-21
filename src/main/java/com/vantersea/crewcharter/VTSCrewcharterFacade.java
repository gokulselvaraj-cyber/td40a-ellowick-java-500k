package com.vantersea.crewcharter;

/** Public entry for the crewcharter package; other packages call only this class. */
public final class VTSCrewcharterFacade {
    private final VTSCharterCrewPairingService charterCrewPairingService;
    private final VTSCharterCrewMemberService charterCrewMemberService;
    private final VTSCharterDutyRosterService charterDutyRosterService;
    private final VTSCharterTrainingRecordService charterTrainingRecordService;
    private final VTSCharterRestPeriodService charterRestPeriodService;
    private final VTSCharterCrewSwapService charterCrewSwapService;
    private final VTSCrewcharterAudit audit;

    public VTSCrewcharterFacade(VTSCharterCrewPairingService charterCrewPairingService, VTSCharterCrewMemberService charterCrewMemberService, VTSCharterDutyRosterService charterDutyRosterService, VTSCharterTrainingRecordService charterTrainingRecordService, VTSCharterRestPeriodService charterRestPeriodService, VTSCharterCrewSwapService charterCrewSwapService, VTSCrewcharterAudit audit) {
        this.charterCrewPairingService = charterCrewPairingService;
        this.charterCrewMemberService = charterCrewMemberService;
        this.charterDutyRosterService = charterDutyRosterService;
        this.charterTrainingRecordService = charterTrainingRecordService;
        this.charterRestPeriodService = charterRestPeriodService;
        this.charterCrewSwapService = charterCrewSwapService;
        this.audit = audit;
    }

    public String handleCharterCrewPairing(String caseId, long units) {
        audit.record(caseId, "handleCharterCrewPairing");
        return charterCrewPairingService.process(caseId, units);
    }

    public String handleCharterCrewMember(String caseId, long units) {
        audit.record(caseId, "handleCharterCrewMember");
        return charterCrewMemberService.process(caseId, units);
    }

    public String handleCharterDutyRoster(String caseId, long units) {
        audit.record(caseId, "handleCharterDutyRoster");
        return charterDutyRosterService.process(caseId, units);
    }

    public String handleCharterTrainingRecord(String caseId, long units) {
        audit.record(caseId, "handleCharterTrainingRecord");
        return charterTrainingRecordService.process(caseId, units);
    }

    public String handleCharterRestPeriod(String caseId, long units) {
        audit.record(caseId, "handleCharterRestPeriod");
        return charterRestPeriodService.process(caseId, units);
    }

    public String handleCharterCrewSwap(String caseId, long units) {
        audit.record(caseId, "handleCharterCrewSwap");
        return charterCrewSwapService.process(caseId, units);
    }
}
