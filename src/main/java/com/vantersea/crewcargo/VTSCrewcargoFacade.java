package com.vantersea.crewcargo;

/** Public entry for the crewcargo package; other packages call only this class. */
public final class VTSCrewcargoFacade {
    private final VTSCargoCrewPairingService cargoCrewPairingService;
    private final VTSCargoCrewMemberService cargoCrewMemberService;
    private final VTSCargoDutyRosterService cargoDutyRosterService;
    private final VTSCargoTrainingRecordService cargoTrainingRecordService;
    private final VTSCargoRestPeriodService cargoRestPeriodService;
    private final VTSCargoCrewSwapService cargoCrewSwapService;
    private final VTSCrewcargoAudit audit;

    public VTSCrewcargoFacade(VTSCargoCrewPairingService cargoCrewPairingService, VTSCargoCrewMemberService cargoCrewMemberService, VTSCargoDutyRosterService cargoDutyRosterService, VTSCargoTrainingRecordService cargoTrainingRecordService, VTSCargoRestPeriodService cargoRestPeriodService, VTSCargoCrewSwapService cargoCrewSwapService, VTSCrewcargoAudit audit) {
        this.cargoCrewPairingService = cargoCrewPairingService;
        this.cargoCrewMemberService = cargoCrewMemberService;
        this.cargoDutyRosterService = cargoDutyRosterService;
        this.cargoTrainingRecordService = cargoTrainingRecordService;
        this.cargoRestPeriodService = cargoRestPeriodService;
        this.cargoCrewSwapService = cargoCrewSwapService;
        this.audit = audit;
    }

    public String handleCargoCrewPairing(String caseId, long units) {
        audit.record(caseId, "handleCargoCrewPairing");
        return cargoCrewPairingService.process(caseId, units);
    }

    public String handleCargoCrewMember(String caseId, long units) {
        audit.record(caseId, "handleCargoCrewMember");
        return cargoCrewMemberService.process(caseId, units);
    }

    public String handleCargoDutyRoster(String caseId, long units) {
        audit.record(caseId, "handleCargoDutyRoster");
        return cargoDutyRosterService.process(caseId, units);
    }

    public String handleCargoTrainingRecord(String caseId, long units) {
        audit.record(caseId, "handleCargoTrainingRecord");
        return cargoTrainingRecordService.process(caseId, units);
    }

    public String handleCargoRestPeriod(String caseId, long units) {
        audit.record(caseId, "handleCargoRestPeriod");
        return cargoRestPeriodService.process(caseId, units);
    }

    public String handleCargoCrewSwap(String caseId, long units) {
        audit.record(caseId, "handleCargoCrewSwap");
        return cargoCrewSwapService.process(caseId, units);
    }
}
