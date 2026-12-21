package com.vantersea.loungecharter;

/** Public entry for the loungecharter package; other packages call only this class. */
public final class VTSLoungecharterFacade {
    private final VTSCharterLoungeVisitService charterLoungeVisitService;
    private final VTSCharterSpecialAssistanceService charterSpecialAssistanceService;
    private final VTSCharterUnaccompaniedMinorService charterUnaccompaniedMinorService;
    private final VTSCharterDeniedBoardingService charterDeniedBoardingService;
    private final VTSCharterMealVoucherService charterMealVoucherService;
    private final VTSCharterComplaintCaseService charterComplaintCaseService;
    private final VTSLoungecharterAudit audit;

    public VTSLoungecharterFacade(VTSCharterLoungeVisitService charterLoungeVisitService, VTSCharterSpecialAssistanceService charterSpecialAssistanceService, VTSCharterUnaccompaniedMinorService charterUnaccompaniedMinorService, VTSCharterDeniedBoardingService charterDeniedBoardingService, VTSCharterMealVoucherService charterMealVoucherService, VTSCharterComplaintCaseService charterComplaintCaseService, VTSLoungecharterAudit audit) {
        this.charterLoungeVisitService = charterLoungeVisitService;
        this.charterSpecialAssistanceService = charterSpecialAssistanceService;
        this.charterUnaccompaniedMinorService = charterUnaccompaniedMinorService;
        this.charterDeniedBoardingService = charterDeniedBoardingService;
        this.charterMealVoucherService = charterMealVoucherService;
        this.charterComplaintCaseService = charterComplaintCaseService;
        this.audit = audit;
    }

    public String handleCharterLoungeVisit(String caseId, long units) {
        audit.record(caseId, "handleCharterLoungeVisit");
        return charterLoungeVisitService.process(caseId, units);
    }

    public String handleCharterSpecialAssistance(String caseId, long units) {
        audit.record(caseId, "handleCharterSpecialAssistance");
        return charterSpecialAssistanceService.process(caseId, units);
    }

    public String handleCharterUnaccompaniedMinor(String caseId, long units) {
        audit.record(caseId, "handleCharterUnaccompaniedMinor");
        return charterUnaccompaniedMinorService.process(caseId, units);
    }

    public String handleCharterDeniedBoarding(String caseId, long units) {
        audit.record(caseId, "handleCharterDeniedBoarding");
        return charterDeniedBoardingService.process(caseId, units);
    }

    public String handleCharterMealVoucher(String caseId, long units) {
        audit.record(caseId, "handleCharterMealVoucher");
        return charterMealVoucherService.process(caseId, units);
    }

    public String handleCharterComplaintCase(String caseId, long units) {
        audit.record(caseId, "handleCharterComplaintCase");
        return charterComplaintCaseService.process(caseId, units);
    }
}
