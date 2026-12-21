package com.vantersea.revenuecharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the revenuecharter package. */
public final class VTSRevenuecharterReviews {
    private VTSRevenuecharterReviews() {}

    @Scheduled(cron = "0 29 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterRevenueCouponReview.reviewCharterRevenueCoupon("nightly-0", 3L).length();
        size += VTSCharterCommissionStatementReview.reviewCharterCommissionStatement("nightly-1", 4L).length();
        size += VTSCharterRefundRequestReview.reviewCharterRefundRequest("nightly-2", 5L).length();
        size += VTSCharterCurrencyRateReview.reviewCharterCurrencyRate("nightly-3", 6L).length();
        size += VTSCharterYieldTargetReview.reviewCharterYieldTarget("nightly-4", 7L).length();
        size += VTSCharterInvoiceRunReview.reviewCharterInvoiceRun("nightly-5", 8L).length();
        return size;
    }
}
