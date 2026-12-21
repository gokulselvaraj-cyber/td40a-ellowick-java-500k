package com.vantersea.loyaltycargo;

/** Public entry for the loyaltycargo package; other packages call only this class. */
public final class VTSLoyaltycargoFacade {
    private final VTSCargoFrequentFlyerService cargoFrequentFlyerService;
    private final VTSCargoMileageAccrualService cargoMileageAccrualService;
    private final VTSCargoAwardRedemptionService cargoAwardRedemptionService;
    private final VTSCargoTierReviewService cargoTierReviewService;
    private final VTSCargoPartnerCreditService cargoPartnerCreditService;
    private final VTSCargoMemberBenefitService cargoMemberBenefitService;
    private final VTSLoyaltycargoAudit audit;

    public VTSLoyaltycargoFacade(VTSCargoFrequentFlyerService cargoFrequentFlyerService, VTSCargoMileageAccrualService cargoMileageAccrualService, VTSCargoAwardRedemptionService cargoAwardRedemptionService, VTSCargoTierReviewService cargoTierReviewService, VTSCargoPartnerCreditService cargoPartnerCreditService, VTSCargoMemberBenefitService cargoMemberBenefitService, VTSLoyaltycargoAudit audit) {
        this.cargoFrequentFlyerService = cargoFrequentFlyerService;
        this.cargoMileageAccrualService = cargoMileageAccrualService;
        this.cargoAwardRedemptionService = cargoAwardRedemptionService;
        this.cargoTierReviewService = cargoTierReviewService;
        this.cargoPartnerCreditService = cargoPartnerCreditService;
        this.cargoMemberBenefitService = cargoMemberBenefitService;
        this.audit = audit;
    }

    public String handleCargoFrequentFlyer(String caseId, long units) {
        audit.record(caseId, "handleCargoFrequentFlyer");
        return cargoFrequentFlyerService.process(caseId, units);
    }

    public String handleCargoMileageAccrual(String caseId, long units) {
        audit.record(caseId, "handleCargoMileageAccrual");
        return cargoMileageAccrualService.process(caseId, units);
    }

    public String handleCargoAwardRedemption(String caseId, long units) {
        audit.record(caseId, "handleCargoAwardRedemption");
        return cargoAwardRedemptionService.process(caseId, units);
    }

    public String handleCargoTierReview(String caseId, long units) {
        audit.record(caseId, "handleCargoTierReview");
        return cargoTierReviewService.process(caseId, units);
    }

    public String handleCargoPartnerCredit(String caseId, long units) {
        audit.record(caseId, "handleCargoPartnerCredit");
        return cargoPartnerCreditService.process(caseId, units);
    }

    public String handleCargoMemberBenefit(String caseId, long units) {
        audit.record(caseId, "handleCargoMemberBenefit");
        return cargoMemberBenefitService.process(caseId, units);
    }
}
