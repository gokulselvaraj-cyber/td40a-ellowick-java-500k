package com.vantersea.lounge;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the lounge package. */
public final class VTSLoungeApi {
    private final VTSLoungeFacade facade;

    public VTSLoungeApi(VTSLoungeFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/lounge/lounge-visit/process")
    public String routeLoungeVisit(String caseId, long units) {
        return facade.handleLoungeVisit(caseId, units);
    }

    @Route(method = "POST", path = "/lounge/special-assistance/process")
    public String routeSpecialAssistance(String caseId, long units) {
        return facade.handleSpecialAssistance(caseId, units);
    }

    @Route(method = "POST", path = "/lounge/unaccompanied-minor/process")
    public String routeUnaccompaniedMinor(String caseId, long units) {
        return facade.handleUnaccompaniedMinor(caseId, units);
    }

    @Route(method = "POST", path = "/lounge/denied-boarding/process")
    public String routeDeniedBoarding(String caseId, long units) {
        return facade.handleDeniedBoarding(caseId, units);
    }

    @Route(method = "POST", path = "/lounge/meal-voucher/process")
    public String routeMealVoucher(String caseId, long units) {
        return facade.handleMealVoucher(caseId, units);
    }

    @Route(method = "POST", path = "/lounge/complaint-case/process")
    public String routeComplaintCase(String caseId, long units) {
        return facade.handleComplaintCase(caseId, units);
    }
}
