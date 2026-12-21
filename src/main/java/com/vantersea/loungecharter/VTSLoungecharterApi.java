package com.vantersea.loungecharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the loungecharter package. */
public final class VTSLoungecharterApi {
    private final VTSLoungecharterFacade facade;

    public VTSLoungecharterApi(VTSLoungecharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/loungecharter/charter-lounge-visit/process")
    public String routeCharterLoungeVisit(String caseId, long units) {
        return facade.handleCharterLoungeVisit(caseId, units);
    }

    @Route(method = "POST", path = "/loungecharter/charter-special-assistance/process")
    public String routeCharterSpecialAssistance(String caseId, long units) {
        return facade.handleCharterSpecialAssistance(caseId, units);
    }

    @Route(method = "POST", path = "/loungecharter/charter-unaccompanied-minor/process")
    public String routeCharterUnaccompaniedMinor(String caseId, long units) {
        return facade.handleCharterUnaccompaniedMinor(caseId, units);
    }

    @Route(method = "POST", path = "/loungecharter/charter-denied-boarding/process")
    public String routeCharterDeniedBoarding(String caseId, long units) {
        return facade.handleCharterDeniedBoarding(caseId, units);
    }

    @Route(method = "POST", path = "/loungecharter/charter-meal-voucher/process")
    public String routeCharterMealVoucher(String caseId, long units) {
        return facade.handleCharterMealVoucher(caseId, units);
    }

    @Route(method = "POST", path = "/loungecharter/charter-complaint-case/process")
    public String routeCharterComplaintCase(String caseId, long units) {
        return facade.handleCharterComplaintCase(caseId, units);
    }
}
