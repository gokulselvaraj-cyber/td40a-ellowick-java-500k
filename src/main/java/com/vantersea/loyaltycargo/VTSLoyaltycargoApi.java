package com.vantersea.loyaltycargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the loyaltycargo package. */
public final class VTSLoyaltycargoApi {
    private final VTSLoyaltycargoFacade facade;

    public VTSLoyaltycargoApi(VTSLoyaltycargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-frequent-flyer/process")
    public String routeCargoFrequentFlyer(String caseId, long units) {
        return facade.handleCargoFrequentFlyer(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-mileage-accrual/process")
    public String routeCargoMileageAccrual(String caseId, long units) {
        return facade.handleCargoMileageAccrual(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-award-redemption/process")
    public String routeCargoAwardRedemption(String caseId, long units) {
        return facade.handleCargoAwardRedemption(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-tier-review/process")
    public String routeCargoTierReview(String caseId, long units) {
        return facade.handleCargoTierReview(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-partner-credit/process")
    public String routeCargoPartnerCredit(String caseId, long units) {
        return facade.handleCargoPartnerCredit(caseId, units);
    }

    @Route(method = "POST", path = "/loyaltycargo/cargo-member-benefit/process")
    public String routeCargoMemberBenefit(String caseId, long units) {
        return facade.handleCargoMemberBenefit(caseId, units);
    }
}
