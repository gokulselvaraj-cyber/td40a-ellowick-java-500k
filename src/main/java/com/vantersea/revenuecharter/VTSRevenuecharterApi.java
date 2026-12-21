package com.vantersea.revenuecharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the revenuecharter package. */
public final class VTSRevenuecharterApi {
    private final VTSRevenuecharterFacade facade;

    public VTSRevenuecharterApi(VTSRevenuecharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/revenuecharter/charter-revenue-coupon/process")
    public String routeCharterRevenueCoupon(String caseId, long units) {
        return facade.handleCharterRevenueCoupon(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecharter/charter-commission-statement/process")
    public String routeCharterCommissionStatement(String caseId, long units) {
        return facade.handleCharterCommissionStatement(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecharter/charter-refund-request/process")
    public String routeCharterRefundRequest(String caseId, long units) {
        return facade.handleCharterRefundRequest(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecharter/charter-currency-rate/process")
    public String routeCharterCurrencyRate(String caseId, long units) {
        return facade.handleCharterCurrencyRate(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecharter/charter-yield-target/process")
    public String routeCharterYieldTarget(String caseId, long units) {
        return facade.handleCharterYieldTarget(caseId, units);
    }

    @Route(method = "POST", path = "/revenuecharter/charter-invoice-run/process")
    public String routeCharterInvoiceRun(String caseId, long units) {
        return facade.handleCharterInvoiceRun(caseId, units);
    }
}
