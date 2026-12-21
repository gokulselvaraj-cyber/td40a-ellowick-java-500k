package com.vantersea.revenuecargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the revenuecargo package. */
public final class VTSRevenuecargoReviews {
    private VTSRevenuecargoReviews() {}

    @Scheduled(cron = "0 19 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoRevenueCouponReview.reviewCargoRevenueCoupon("nightly-0", 3L).length();
        size += VTSCargoCommissionStatementReview.reviewCargoCommissionStatement("nightly-1", 4L).length();
        size += VTSCargoRefundRequestReview.reviewCargoRefundRequest("nightly-2", 5L).length();
        size += VTSCargoCurrencyRateReview.reviewCargoCurrencyRate("nightly-3", 6L).length();
        size += VTSCargoYieldTargetReview.reviewCargoYieldTarget("nightly-4", 7L).length();
        size += VTSCargoInvoiceRunReview.reviewCargoInvoiceRun("nightly-5", 8L).length();
        return size;
    }
}
