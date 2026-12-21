package com.vantersea.revenue;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the revenue package. */
public final class VTSRevenueReviews {
    private VTSRevenueReviews() {}

    @Scheduled(cron = "0 9 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSRevenueCouponReview.reviewRevenueCoupon("nightly-0", 3L).length();
        size += VTSCommissionStatementReview.reviewCommissionStatement("nightly-1", 4L).length();
        size += VTSRefundRequestReview.reviewRefundRequest("nightly-2", 5L).length();
        size += VTSCurrencyRateReview.reviewCurrencyRate("nightly-3", 6L).length();
        size += VTSYieldTargetReview.reviewYieldTarget("nightly-4", 7L).length();
        size += VTSInvoiceRunReview.reviewInvoiceRun("nightly-5", 8L).length();
        return size;
    }
}
