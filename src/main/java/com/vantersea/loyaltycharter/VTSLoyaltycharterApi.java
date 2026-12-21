package com.vantersea.loyaltycharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the loyaltycharter package. */
public final class VTSLoyaltycharterApi {
    private final VTSLoyaltycharterFacade facade;

    public VTSLoyaltycharterApi(VTSLoyaltycharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-frequent-flyer/process")
    public String routeCharterFrequentFlyer(String caseId, long units) {
        return facade.handleCharterFrequentFlyer(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-mileage-accrual/process")
    public String routeCharterMileageAccrual(String caseId, long units) {
        return facade.handleCharterMileageAccrual(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-award-redemption/process")
    public String routeCharterAwardRedemption(String caseId, long units) {
        return facade.handleCharterAwardRedemption(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-tier-review/process")
    public String routeCharterTierReview(String caseId, long units) {
        return facade.handleCharterTierReview(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-partner-credit/process")
    public String routeCharterPartnerCredit(String caseId, long units) {
        return facade.handleCharterPartnerCredit(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycharter/charter-member-benefit/process")
    public String routeCharterMemberBenefit(String caseId, long units) {
        return facade.handleCharterMemberBenefit(caseId, units);
    }
}
