package com.vantersea.loyaltycharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the loyaltycharter package. */
public final class VTSLoyaltycharterReviews {
    private VTSLoyaltycharterReviews() {}

    @Scheduled(cron = "0 24 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterFrequentFlyerReview.reviewCharterFrequentFlyer("nightly-0", 3L).length();
        size += VTSCharterMileageAccrualReview.reviewCharterMileageAccrual("nightly-1", 4L).length();
        size += VTSCharterAwardRedemptionReview.reviewCharterAwardRedemption("nightly-2", 5L).length();
        size += VTSCharterTierReviewReview.reviewCharterTierReview("nightly-3", 6L).length();
        size += VTSCharterPartnerCreditReview.reviewCharterPartnerCredit("nightly-4", 7L).length();
        size += VTSCharterMemberBenefitReview.reviewCharterMemberBenefit("nightly-5", 8L).length();
        return size;
    }
}
