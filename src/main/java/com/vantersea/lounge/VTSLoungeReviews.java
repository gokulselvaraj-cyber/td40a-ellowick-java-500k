package com.vantersea.lounge;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the lounge package. */
public final class VTSLoungeReviews {
    private VTSLoungeReviews() {}

    @Scheduled(cron = "0 8 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSLoungeVisitReview.reviewLoungeVisit("nightly-0", 3L).length();
        size += VTSSpecialAssistanceReview.reviewSpecialAssistance("nightly-1", 4L).length();
        size += VTSUnaccompaniedMinorReview.reviewUnaccompaniedMinor("nightly-2", 5L).length();
        size += VTSDeniedBoardingReview.reviewDeniedBoarding("nightly-3", 6L).length();
        size += VTSMealVoucherReview.reviewMealVoucher("nightly-4", 7L).length();
        size += VTSComplaintCaseReview.reviewComplaintCase("nightly-5", 8L).length();
        return size;
    }
}
