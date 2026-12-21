package com.vantersea.revenuecargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the revenuecargo package. */
public final class VTSRevenuecargoApi {
    private final VTSRevenuecargoFacade facade;

    public VTSRevenuecargoApi(VTSRevenuecargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-revenue-coupon/process")
    public String routeCargoRevenueCoupon(String caseId, long units) {
        return facade.handleCargoRevenueCoupon(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-commission-statement/process")
    public String routeCargoCommissionStatement(String caseId, long units) {
        return facade.handleCargoCommissionStatement(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-refund-request/process")
    public String routeCargoRefundRequest(String caseId, long units) {
        return facade.handleCargoRefundRequest(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-currency-rate/process")
    public String routeCargoCurrencyRate(String caseId, long units) {
        return facade.handleCargoCurrencyRate(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-yield-target/process")
    public String routeCargoYieldTarget(String caseId, long units) {
        return facade.handleCargoYieldTarget(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecargo/cargo-invoice-run/process")
    public String routeCargoInvoiceRun(String caseId, long units) {
        return facade.handleCargoInvoiceRun(caseId, units);
    }
}
