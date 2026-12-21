package com.vantersea.loyalty;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the loyalty package. */
public final class VTSLoyaltyApi {
    private final VTSLoyaltyFacade facade;

    public VTSLoyaltyApi(VTSLoyaltyFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/loyalty/frequent-flyer/process")
    public String routeFrequentFlyer(String caseId, long units) {
        return facade.handleFrequentFlyer(caseId, units);
    }

    @Route(method = "POST", path = "/loyalty/mileage-accrual/process")
    public String routeMileageAccrual(String caseId, long units) {
        return facade.handleMileageAccrual(caseId, units);
    }

    @Route(method = "POST", path = "/loyalty/award-redemption/process")
    public String routeAwardRedemption(String caseId, long units) {
        return facade.handleAwardRedemption(caseId, units);
    }

    @Route(method = "POST", path = "/loyalty/tier-review/process")
    public String routeTierReview(String caseId, long units) {
        return facade.handleTierReview(caseId, units);
    }

    @Route(method = "POST", path = "/loyalty/partner-credit/process")
    public String routePartnerCredit(String caseId, long units) {
        return facade.handlePartnerCredit(caseId, units);
    }

    @Route(method = "POST", path = "/loyalty/member-benefit/process")
    public String routeMemberBenefit(String caseId, long units) {
        return facade.handleMemberBenefit(caseId, units);
    }
}
