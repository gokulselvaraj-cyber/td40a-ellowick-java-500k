package com.vantersea.revenue;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the revenue package. */
public final class VTSRevenueApi {
    private final VTSRevenueFacade facade;

    public VTSRevenueApi(VTSRevenueFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/revenue/revenue-coupon/process")
    public String routeRevenueCoupon(String caseId, long units) {
        return facade.handleRevenueCoupon(caseId, units);
    }

    @Route(method = "POST", path = "/revenue/commission-statement/process")
    public String routeCommissionStatement(String caseId, long units) {
        return facade.handleCommissionStatement(caseId, units);
    }

    @Route(method = "POST", path = "/revenue/refund-request/process")
    public String routeRefundRequest(String caseId, long units) {
        return facade.handleRefundRequest(caseId, units);
    }

    @Route(method = "POST", path = "/revenue/currency-rate/process")
    public String routeCurrencyRate(String caseId, long units) {
        return facade.handleCurrencyRate(caseId, units);
    }

    @Route(method = "POST", path = "/revenue/yield-target/process")
    public String routeYieldTarget(String caseId, long units) {
        return facade.handleYieldTarget(caseId, units);
    }

    @Route(method = "POST", path = "/revenue/invoice-run/process")
    public String routeInvoiceRun(String caseId, long units) {
        return facade.handleInvoiceRun(caseId, units);
    }
}
