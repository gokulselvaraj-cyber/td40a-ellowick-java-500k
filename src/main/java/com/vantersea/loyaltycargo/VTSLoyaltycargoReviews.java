package com.vantersea.loyaltycargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the loyaltycargo package. */
public final class VTSLoyaltycargoReviews {
    private VTSLoyaltycargoReviews() {}

    @Scheduled(cron = "0 14 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoFrequentFlyerReview.reviewCargoFrequentFlyer("nightly-0", 3L).length();
        size += VTSCargoMileageAccrualReview.reviewCargoMileageAccrual("nightly-1", 4L).length();
        size += VTSCargoAwardRedemptionReview.reviewCargoAwardRedemption("nightly-2", 5L).length();
        size += VTSCargoTierReviewReview.reviewCargoTierReview("nightly-3", 6L).length();
        size += VTSCargoPartnerCreditReview.reviewCargoPartnerCredit("nightly-4", 7L).length();
        size += VTSCargoMemberBenefitReview.reviewCargoMemberBenefit("nightly-5", 8L).length();
        return size;
    }
}
