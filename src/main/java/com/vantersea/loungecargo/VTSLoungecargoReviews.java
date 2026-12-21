package com.vantersea.loungecargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the loungecargo package. */
public final class VTSLoungecargoReviews {
    private VTSLoungecargoReviews() {}

    @Scheduled(cron = "0 18 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoLoungeVisitReview.reviewCargoLoungeVisit("nightly-0", 3L).length();
        size += VTSCargoSpecialAssistanceReview.reviewCargoSpecialAssistance("nightly-1", 4L).length();
        size += VTSCargoUnaccompaniedMinorReview.reviewCargoUnaccompaniedMinor("nightly-2", 5L).length();
        size += VTSCargoDeniedBoardingReview.reviewCargoDeniedBoarding("nightly-3", 6L).length();
        size += VTSCargoMealVoucherReview.reviewCargoMealVoucher("nightly-4", 7L).length();
        size += VTSCargoComplaintCaseReview.reviewCargoComplaintCase("nightly-5", 8L).length();
        return size;
    }
}
