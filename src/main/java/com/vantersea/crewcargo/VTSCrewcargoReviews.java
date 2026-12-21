package com.vantersea.crewcargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the crewcargo package. */
public final class VTSCrewcargoReviews {
    private VTSCrewcargoReviews() {}

    @Scheduled(cron = "0 11 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoCrewPairingReview.reviewCargoCrewPairing("nightly-0", 3L).length();
        size += VTSCargoCrewMemberReview.reviewCargoCrewMember("nightly-1", 4L).length();
        size += VTSCargoDutyRosterReview.reviewCargoDutyRoster("nightly-2", 5L).length();
        size += VTSCargoTrainingRecordReview.reviewCargoTrainingRecord("nightly-3", 6L).length();
        size += VTSCargoRestPeriodReview.reviewCargoRestPeriod("nightly-4", 7L).length();
        size += VTSCargoCrewSwapReview.reviewCargoCrewSwap("nightly-5", 8L).length();
        return size;
    }
}
