package com.vantersea.revenue;

/** Public entry for the revenue package; other packages call only this class. */
public final class VTSRevenueFacade {
    private final VTSRevenueCouponService revenueCouponService;
    private final VTSCommissionStatementService commissionStatementService;
    private final VTSRefundRequestService refundRequestService;
    private final VTSCurrencyRateService currencyRateService;
    private final VTSYieldTargetService yieldTargetService;
    private final VTSInvoiceRunService invoiceRunService;
    private final VTSRevenueAudit audit;

    public VTSRevenueFacade(VTSRevenueCouponService revenueCouponService, VTSCommissionStatementService commissionStatementService, VTSRefundRequestService refundRequestService, VTSCurrencyRateService currencyRateService, VTSYieldTargetService yieldTargetService, VTSInvoiceRunService invoiceRunService, VTSRevenueAudit audit) {
        this.revenueCouponService = revenueCouponService;
        this.commissionStatementService = commissionStatementService;
        this.refundRequestService = refundRequestService;
        this.currencyRateService = currencyRateService;
        this.yieldTargetService = yieldTargetService;
        this.invoiceRunService = invoiceRunService;
        this.audit = audit;
    }

    public String handleRevenueCoupon(String caseId, long units) {
        audit.record(caseId, "handleRevenueCoupon");
        return revenueCouponService.process(caseId, units);
    }

    public String handleCommissionStatement(String caseId, long units) {
        audit.record(caseId, "handleCommissionStatement");
        return commissionStatementService.process(caseId, units);
    }

    public String handleRefundRequest(String caseId, long units) {
        audit.record(caseId, "handleRefundRequest");
        return refundRequestService.process(caseId, units);
    }

    public String handleCurrencyRate(String caseId, long units) {
        audit.record(caseId, "handleCurrencyRate");
        return currencyRateService.process(caseId, units);
    }

    public String handleYieldTarget(String caseId, long units) {
        audit.record(caseId, "handleYieldTarget");
        return yieldTargetService.process(caseId, units);
    }

    public String handleInvoiceRun(String caseId, long units) {
        audit.record(caseId, "handleInvoiceRun");
        return invoiceRunService.process(caseId, units);
    }
}
