package com.vantersea.controlcargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the controlcargo package. */
public final class VTSControlcargoReviews {
    private VTSControlcargoReviews() {}

    @Scheduled(cron = "0 17 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoFlightPlanReview.reviewCargoFlightPlan("nightly-0", 3L).length();
        size += VTSCargoWeatherBriefReview.reviewCargoWeatherBrief("nightly-1", 4L).length();
        size += VTSCargoAirspaceNoticeReview.reviewCargoAirspaceNotice("nightly-2", 5L).length();
        size += VTSCargoDiversionCaseReview.reviewCargoDiversionCase("nightly-3", 6L).length();
        size += VTSCargoSlotSwapReview.reviewCargoSlotSwap("nightly-4", 7L).length();
        size += VTSCargoDutyLogReview.reviewCargoDutyLog("nightly-5", 8L).length();
        return size;
    }
}
