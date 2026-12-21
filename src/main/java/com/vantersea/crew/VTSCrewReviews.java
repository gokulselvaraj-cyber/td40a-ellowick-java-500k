package com.vantersea.crew;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the crew package. */
public final class VTSCrewReviews {
    private VTSCrewReviews() {}

    @Scheduled(cron = "0 1 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCrewPairingReview.reviewCrewPairing("nightly-0", 3L).length();
        size += VTSCrewMemberReview.reviewCrewMember("nightly-1", 4L).length();
        size += VTSDutyRosterReview.reviewDutyRoster("nightly-2", 5L).length();
        size += VTSTrainingRecordReview.reviewTrainingRecord("nightly-3", 6L).length();
        size += VTSRestPeriodReview.reviewRestPeriod("nightly-4", 7L).length();
        size += VTSCrewSwapReview.reviewCrewSwap("nightly-5", 8L).length();
        return size;
    }
}
