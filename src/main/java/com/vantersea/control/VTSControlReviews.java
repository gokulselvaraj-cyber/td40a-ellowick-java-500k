package com.vantersea.control;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the control package. */
public final class VTSControlReviews {
    private VTSControlReviews() {}

    @Scheduled(cron = "0 7 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSFlightPlanReview.reviewFlightPlan("nightly-0", 3L).length();
        size += VTSWeatherBriefReview.reviewWeatherBrief("nightly-1", 4L).length();
        size += VTSAirspaceNoticeReview.reviewAirspaceNotice("nightly-2", 5L).length();
        size += VTSDiversionCaseReview.reviewDiversionCase("nightly-3", 6L).length();
        size += VTSSlotSwapReview.reviewSlotSwap("nightly-4", 7L).length();
        size += VTSDutyLogReview.reviewDutyLog("nightly-5", 8L).length();
        return size;
    }
}
