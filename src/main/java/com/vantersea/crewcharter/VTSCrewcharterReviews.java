package com.vantersea.crewcharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the crewcharter package. */
public final class VTSCrewcharterReviews {
    private VTSCrewcharterReviews() {}

    @Scheduled(cron = "0 21 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterCrewPairingReview.reviewCharterCrewPairing("nightly-0", 3L).length();
        size += VTSCharterCrewMemberReview.reviewCharterCrewMember("nightly-1", 4L).length();
        size += VTSCharterDutyRosterReview.reviewCharterDutyRoster("nightly-2", 5L).length();
        size += VTSCharterTrainingRecordReview.reviewCharterTrainingRecord("nightly-3", 6L).length();
        size += VTSCharterRestPeriodReview.reviewCharterRestPeriod("nightly-4", 7L).length();
        size += VTSCharterCrewSwapReview.reviewCharterCrewSwap("nightly-5", 8L).length();
        return size;
    }
}
