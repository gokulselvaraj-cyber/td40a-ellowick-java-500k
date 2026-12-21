package com.vantersea.loungecargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the loungecargo package. */
public final class VTSLoungecargoApi {
    private final VTSLoungecargoFacade facade;

    public VTSLoungecargoApi(VTSLoungecargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/loungecargo/cargo-lounge-visit/process")
    public String routeCargoLoungeVisit(String caseId, long units) {
        return facade.handleCargoLoungeVisit(caseId, units);
    }

    @Route(method = "POST", path = "/loungecargo/cargo-special-assistance/process")
    public String routeCargoSpecialAssistance(String caseId, long units) {
        return facade.handleCargoSpecialAssistance(caseId, units);
    }

    @Route(method = "POST", path = "/loungecargo/cargo-unaccompanied-minor/process")
    public String routeCargoUnaccompaniedMinor(String caseId, long units) {
        return facade.handleCargoUnaccompaniedMinor(caseId, units);
    }

    @Route(method = "POST", path = "/loungecargo/cargo-denied-boarding/process")
    public String routeCargoDeniedBoarding(String caseId, long units) {
        return facade.handleCargoDeniedBoarding(caseId, units);
    }

    @Route(method = "POST", path = "/loungecargo/cargo-meal-voucher/process")
    public String routeCargoMealVoucher(String caseId, long units) {
        return facade.handleCargoMealVoucher(caseId, units);
    }

    @Route(method = "POST", path = "/loungecargo/cargo-complaint-case/process")
    public String routeCargoComplaintCase(String caseId, long units) {
        return facade.handleCargoComplaintCase(caseId, units);
    }
}
