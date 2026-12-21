package com.vantersea.revenuecharter;

/** Public entry for the revenuecharter package; other packages call only this class. */
public final class VTSRevenuecharterFacade {
    private final VTSCharterRevenueCouponService charterRevenueCouponService;
    private final VTSCharterCommissionStatementService charterCommissionStatementService;
    private final VTSCharterRefundRequestService charterRefundRequestService;
    private final VTSCharterCurrencyRateService charterCurrencyRateService;
    private final VTSCharterYieldTargetService charterYieldTargetService;
    private final VTSCharterInvoiceRunService charterInvoiceRunService;
    private final VTSRevenuecharterAudit audit;

    public VTSRevenuecharterFacade(VTSCharterRevenueCouponService charterRevenueCouponService, VTSCharterCommissionStatementService charterCommissionStatementService, VTSCharterRefundRequestService charterRefundRequestService, VTSCharterCurrencyRateService charterCurrencyRateService, VTSCharterYieldTargetService charterYieldTargetService, VTSCharterInvoiceRunService charterInvoiceRunService, VTSRevenuecharterAudit audit) {
        this.charterRevenueCouponService = charterRevenueCouponService;
        this.charterCommissionStatementService = charterCommissionStatementService;
        this.charterRefundRequestService = charterRefundRequestService;
        this.charterCurrencyRateService = charterCurrencyRateService;
        this.charterYieldTargetService = charterYieldTargetService;
        this.charterInvoiceRunService = charterInvoiceRunService;
        this.audit = audit;
    }

    public String handleCharterRevenueCoupon(String caseId, long units) {
        audit.record(caseId, "handleCharterRevenueCoupon");
        return charterRevenueCouponService.process(caseId, units);
    }

    public String handleCharterCommissionStatement(String caseId, long units) {
        audit.record(caseId, "handleCharterCommissionStatement");
        return charterCommissionStatementService.process(caseId, units);
    }

    public String handleCharterRefundRequest(String caseId, long units) {
        audit.record(caseId, "handleCharterRefundRequest");
        return charterRefundRequestService.process(caseId, units);
    }

    public String handleCharterCurrencyRate(String caseId, long units) {
        audit.record(caseId, "handleCharterCurrencyRate");
        return charterCurrencyRateService.process(caseId, units);
    }

    public String handleCharterYieldTarget(String caseId, long units) {
        audit.record(caseId, "handleCharterYieldTarget");
        return charterYieldTargetService.process(caseId, units);
    }

    public String handleCharterInvoiceRun(String caseId, long units) {
        audit.record(caseId, "handleCharterInvoiceRun");
        return charterInvoiceRunService.process(caseId, units);
    }
}
