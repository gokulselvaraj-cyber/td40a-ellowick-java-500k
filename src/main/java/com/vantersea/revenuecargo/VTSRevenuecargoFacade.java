package com.vantersea.revenuecargo;

/** Public entry for the revenuecargo package; other packages call only this class. */
public final class VTSRevenuecargoFacade {
    private final VTSCargoRevenueCouponService cargoRevenueCouponService;
    private final VTSCargoCommissionStatementService cargoCommissionStatementService;
    private final VTSCargoRefundRequestService cargoRefundRequestService;
    private final VTSCargoCurrencyRateService cargoCurrencyRateService;
    private final VTSCargoYieldTargetService cargoYieldTargetService;
    private final VTSCargoInvoiceRunService cargoInvoiceRunService;
    private final VTSRevenuecargoAudit audit;

    public VTSRevenuecargoFacade(VTSCargoRevenueCouponService cargoRevenueCouponService, VTSCargoCommissionStatementService cargoCommissionStatementService, VTSCargoRefundRequestService cargoRefundRequestService, VTSCargoCurrencyRateService cargoCurrencyRateService, VTSCargoYieldTargetService cargoYieldTargetService, VTSCargoInvoiceRunService cargoInvoiceRunService, VTSRevenuecargoAudit audit) {
        this.cargoRevenueCouponService = cargoRevenueCouponService;
        this.cargoCommissionStatementService = cargoCommissionStatementService;
        this.cargoRefundRequestService = cargoRefundRequestService;
        this.cargoCurrencyRateService = cargoCurrencyRateService;
        this.cargoYieldTargetService = cargoYieldTargetService;
        this.cargoInvoiceRunService = cargoInvoiceRunService;
        this.audit = audit;
    }

    public String handleCargoRevenueCoupon(String caseId, long units) {
        audit.record(caseId, "handleCargoRevenueCoupon");
        return cargoRevenueCouponService.process(caseId, units);
    }

    public String handleCargoCommissionStatement(String caseId, long units) {
        audit.record(caseId, "handleCargoCommissionStatement");
        return cargoCommissionStatementService.process(caseId, units);
    }

    public String handleCargoRefundRequest(String caseId, long units) {
        audit.record(caseId, "handleCargoRefundRequest");
        return cargoRefundRequestService.process(caseId, units);
    }

    public String handleCargoCurrencyRate(String caseId, long units) {
        audit.record(caseId, "handleCargoCurrencyRate");
        return cargoCurrencyRateService.process(caseId, units);
    }

    public String handleCargoYieldTarget(String caseId, long units) {
        audit.record(caseId, "handleCargoYieldTarget");
        return cargoYieldTargetService.process(caseId, units);
    }

    public String handleCargoInvoiceRun(String caseId, long units) {
        audit.record(caseId, "handleCargoInvoiceRun");
        return cargoInvoiceRunService.process(caseId, units);
    }
}
