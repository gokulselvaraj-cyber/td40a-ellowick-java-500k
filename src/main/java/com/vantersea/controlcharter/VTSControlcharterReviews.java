package com.vantersea.controlcharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the controlcharter package. */
public final class VTSControlcharterReviews {
    private VTSControlcharterReviews() {}

    @Scheduled(cron = "0 27 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterFlightPlanReview.reviewCharterFlightPlan("nightly-0", 3L).length();
        size += VTSCharterWeatherBriefReview.reviewCharterWeatherBrief("nightly-1", 4L).length();
        size += VTSCharterAirspaceNoticeReview.reviewCharterAirspaceNotice("nightly-2", 5L).length();
        size += VTSCharterDiversionCaseReview.reviewCharterDiversionCase("nightly-3", 6L).length();
        size += VTSCharterSlotSwapReview.reviewCharterSlotSwap("nightly-4", 7L).length();
        size += VTSCharterDutyLogReview.reviewCharterDutyLog("nightly-5", 8L).length();
        return size;
    }
}
