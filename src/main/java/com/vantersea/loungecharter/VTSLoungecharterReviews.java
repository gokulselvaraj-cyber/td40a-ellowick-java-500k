package com.vantersea.loungecharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the loungecharter package. */
public final class VTSLoungecharterReviews {
    private VTSLoungecharterReviews() {}

    @Scheduled(cron = "0 28 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterLoungeVisitReview.reviewCharterLoungeVisit("nightly-0", 3L).length();
        size += VTSCharterSpecialAssistanceReview.reviewCharterSpecialAssistance("nightly-1", 4L).length();
        size += VTSCharterUnaccompaniedMinorReview.reviewCharterUnaccompaniedMinor("nightly-2", 5L).length();
        size += VTSCharterDeniedBoardingReview.reviewCharterDeniedBoarding("nightly-3", 6L).length();
        size += VTSCharterMealVoucherReview.reviewCharterMealVoucher("nightly-4", 7L).length();
        size += VTSCharterComplaintCaseReview.reviewCharterComplaintCase("nightly-5", 8L).length();
        return size;
    }
}
