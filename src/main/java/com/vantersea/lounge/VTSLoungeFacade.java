package com.vantersea.lounge;

/** Public entry for the lounge package; other packages call only this class. */
public final class VTSLoungeFacade {
    private final VTSLoungeVisitService loungeVisitService;
    private final VTSSpecialAssistanceService specialAssistanceService;
    private final VTSUnaccompaniedMinorService unaccompaniedMinorService;
    private final VTSDeniedBoardingService deniedBoardingService;
    private final VTSMealVoucherService mealVoucherService;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSLoungeAudit audit;

    public VTSLoungeFacade(VTSLoungeVisitService loungeVisitService, VTSSpecialAssistanceService specialAssistanceService, VTSUnaccompaniedMinorService unaccompaniedMinorService, VTSDeniedBoardingService deniedBoardingService, VTSMealVoucherService mealVoucherService, VTSComplaintCaseService complaintCaseService, VTSLoungeAudit audit) {
        this.loungeVisitService = loungeVisitService;
        this.specialAssistanceService = specialAssistanceService;
        this.unaccompaniedMinorService = unaccompaniedMinorService;
        this.deniedBoardingService = deniedBoardingService;
        this.mealVoucherService = mealVoucherService;
        this.complaintCaseService = complaintCaseService;
        this.audit = audit;
    }

    public String handleLoungeVisit(String caseId, long units) {
        audit.record(caseId, "handleLoungeVisit");
        return loungeVisitService.process(caseId, units);
    }

    public String handleSpecialAssistance(String caseId, long units) {
        audit.record(caseId, "handleSpecialAssistance");
        return specialAssistanceService.process(caseId, units);
    }

    public String handleUnaccompaniedMinor(String caseId, long units) {
        audit.record(caseId, "handleUnaccompaniedMinor");
        return unaccompaniedMinorService.process(caseId, units);
    }

    public String handleDeniedBoarding(String caseId, long units) {
        audit.record(caseId, "handleDeniedBoarding");
        return deniedBoardingService.process(caseId, units);
    }

    public String handleMealVoucher(String caseId, long units) {
        audit.record(caseId, "handleMealVoucher");
        return mealVoucherService.process(caseId, units);
    }

    public String handleComplaintCase(String caseId, long units) {
        audit.record(caseId, "handleComplaintCase");
        return complaintCaseService.process(caseId, units);
    }
}
