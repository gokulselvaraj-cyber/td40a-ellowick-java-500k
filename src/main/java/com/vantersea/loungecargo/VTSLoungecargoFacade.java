package com.vantersea.loungecargo;

/** Public entry for the loungecargo package; other packages call only this class. */
public final class VTSLoungecargoFacade {
    private final VTSCargoLoungeVisitService cargoLoungeVisitService;
    private final VTSCargoSpecialAssistanceService cargoSpecialAssistanceService;
    private final VTSCargoUnaccompaniedMinorService cargoUnaccompaniedMinorService;
    private final VTSCargoDeniedBoardingService cargoDeniedBoardingService;
    private final VTSCargoMealVoucherService cargoMealVoucherService;
    private final VTSCargoComplaintCaseService cargoComplaintCaseService;
    private final VTSLoungecargoAudit audit;

    public VTSLoungecargoFacade(VTSCargoLoungeVisitService cargoLoungeVisitService, VTSCargoSpecialAssistanceService cargoSpecialAssistanceService, VTSCargoUnaccompaniedMinorService cargoUnaccompaniedMinorService, VTSCargoDeniedBoardingService cargoDeniedBoardingService, VTSCargoMealVoucherService cargoMealVoucherService, VTSCargoComplaintCaseService cargoComplaintCaseService, VTSLoungecargoAudit audit) {
        this.cargoLoungeVisitService = cargoLoungeVisitService;
        this.cargoSpecialAssistanceService = cargoSpecialAssistanceService;
        this.cargoUnaccompaniedMinorService = cargoUnaccompaniedMinorService;
        this.cargoDeniedBoardingService = cargoDeniedBoardingService;
        this.cargoMealVoucherService = cargoMealVoucherService;
        this.cargoComplaintCaseService = cargoComplaintCaseService;
        this.audit = audit;
    }

    public String handleCargoLoungeVisit(String caseId, long units) {
        audit.record(caseId, "handleCargoLoungeVisit");
        return cargoLoungeVisitService.process(caseId, units);
    }

    public String handleCargoSpecialAssistance(String caseId, long units) {
        audit.record(caseId, "handleCargoSpecialAssistance");
        return cargoSpecialAssistanceService.process(caseId, units);
    }

    public String handleCargoUnaccompaniedMinor(String caseId, long units) {
        audit.record(caseId, "handleCargoUnaccompaniedMinor");
        return cargoUnaccompaniedMinorService.process(caseId, units);
    }

    public String handleCargoDeniedBoarding(String caseId, long units) {
        audit.record(caseId, "handleCargoDeniedBoarding");
        return cargoDeniedBoardingService.process(caseId, units);
    }

    public String handleCargoMealVoucher(String caseId, long units) {
        audit.record(caseId, "handleCargoMealVoucher");
        return cargoMealVoucherService.process(caseId, units);
    }

    public String handleCargoComplaintCase(String caseId, long units) {
        audit.record(caseId, "handleCargoComplaintCase");
        return cargoComplaintCaseService.process(caseId, units);
    }
}
