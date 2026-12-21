package com.vantersea.loyalty;

/** Public entry for the loyalty package; other packages call only this class. */
public final class VTSLoyaltyFacade {
    private final VTSFrequentFlyerService frequentFlyerService;
    private final VTSMileageAccrualService mileageAccrualService;
    private final VTSAwardRedemptionService awardRedemptionService;
    private final VTSTierReviewService tierReviewService;
    private final VTSPartnerCreditService partnerCreditService;
    private final VTSMemberBenefitService memberBenefitService;
    private final VTSLoyaltyAudit audit;

    public VTSLoyaltyFacade(VTSFrequentFlyerService frequentFlyerService, VTSMileageAccrualService mileageAccrualService, VTSAwardRedemptionService awardRedemptionService, VTSTierReviewService tierReviewService, VTSPartnerCreditService partnerCreditService, VTSMemberBenefitService memberBenefitService, VTSLoyaltyAudit audit) {
        this.frequentFlyerService = frequentFlyerService;
        this.mileageAccrualService = mileageAccrualService;
        this.awardRedemptionService = awardRedemptionService;
        this.tierReviewService = tierReviewService;
        this.partnerCreditService = partnerCreditService;
        this.memberBenefitService = memberBenefitService;
        this.audit = audit;
    }

    public String handleFrequentFlyer(String caseId, long units) {
        audit.record(caseId, "handleFrequentFlyer");
        return frequentFlyerService.process(caseId, units);
    }

    public String handleMileageAccrual(String caseId, long units) {
        audit.record(caseId, "handleMileageAccrual");
        return mileageAccrualService.process(caseId, units);
    }

    public String handleAwardRedemption(String caseId, long units) {
        audit.record(caseId, "handleAwardRedemption");
        return awardRedemptionService.process(caseId, units);
    }

    public String handleTierReview(String caseId, long units) {
        audit.record(caseId, "handleTierReview");
        return tierReviewService.process(caseId, units);
    }

    public String handlePartnerCredit(String caseId, long units) {
        audit.record(caseId, "handlePartnerCredit");
        return partnerCreditService.process(caseId, units);
    }

    public String handleMemberBenefit(String caseId, long units) {
        audit.record(caseId, "handleMemberBenefit");
        return memberBenefitService.process(caseId, units);
    }
}
