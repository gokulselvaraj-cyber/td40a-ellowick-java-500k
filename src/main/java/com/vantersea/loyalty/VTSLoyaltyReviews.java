package com.vantersea.loyalty;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the loyalty package. */
public final class VTSLoyaltyReviews {
    private VTSLoyaltyReviews() {}

    @Scheduled(cron = "0 4 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSFrequentFlyerReview.reviewFrequentFlyer("nightly-0", 3L).length();
        size += VTSMileageAccrualReview.reviewMileageAccrual("nightly-1", 4L).length();
        size += VTSAwardRedemptionReview.reviewAwardRedemption("nightly-2", 5L).length();
        size += VTSTierReviewReview.reviewTierReview("nightly-3", 6L).length();
        size += VTSPartnerCreditReview.reviewPartnerCredit("nightly-4", 7L).length();
        size += VTSMemberBenefitReview.reviewMemberBenefit("nightly-5", 8L).length();
        return size;
    }
}
