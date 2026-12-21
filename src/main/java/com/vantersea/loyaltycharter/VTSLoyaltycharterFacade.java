package com.vantersea.loyaltycharter;

/** Public entry for the loyaltycharter package; other packages call only this class. */
public final class VTSLoyaltycharterFacade {
    private final VTSCharterFrequentFlyerService charterFrequentFlyerService;
    private final VTSCharterMileageAccrualService charterMileageAccrualService;
    private final VTSCharterAwardRedemptionService charterAwardRedemptionService;
    private final VTSCharterTierReviewService charterTierReviewService;
    private final VTSCharterPartnerCreditService charterPartnerCreditService;
    private final VTSCharterMemberBenefitService charterMemberBenefitService;
    private final VTSLoyaltycharterAudit audit;

    public VTSLoyaltycharterFacade(VTSCharterFrequentFlyerService charterFrequentFlyerService, VTSCharterMileageAccrualService charterMileageAccrualService, VTSCharterAwardRedemptionService charterAwardRedemptionService, VTSCharterTierReviewService charterTierReviewService, VTSCharterPartnerCreditService charterPartnerCreditService, VTSCharterMemberBenefitService charterMemberBenefitService, VTSLoyaltycharterAudit audit) {
        this.charterFrequentFlyerService = charterFrequentFlyerService;
        this.charterMileageAccrualService = charterMileageAccrualService;
        this.charterAwardRedemptionService = charterAwardRedemptionService;
        this.charterTierReviewService = charterTierReviewService;
        this.charterPartnerCreditService = charterPartnerCreditService;
        this.charterMemberBenefitService = charterMemberBenefitService;
        this.audit = audit;
    }

    public String handleCharterFrequentFlyer(String caseId, long units) {
        audit.record(caseId, "handleCharterFrequentFlyer");
        return charterFrequentFlyerService.process(caseId, units);
    }

    public String handleCharterMileageAccrual(String caseId, long units) {
        audit.record(caseId, "handleCharterMileageAccrual");
        return charterMileageAccrualService.process(caseId, units);
    }

    public String handleCharterAwardRedemption(String caseId, long units) {
        audit.record(caseId, "handleCharterAwardRedemption");
        return charterAwardRedemptionService.process(caseId, units);
    }

    public String handleCharterTierReview(String caseId, long units) {
        audit.record(caseId, "handleCharterTierReview");
        return charterTierReviewService.process(caseId, units);
    }

    public String handleCharterPartnerCredit(String caseId, long units) {
        audit.record(caseId, "handleCharterPartnerCredit");
        return charterPartnerCreditService.process(caseId, units);
    }

    public String handleCharterMemberBenefit(String caseId, long units) {
        audit.record(caseId, "handleCharterMemberBenefit");
        return charterMemberBenefitService.process(caseId, units);
    }
}
