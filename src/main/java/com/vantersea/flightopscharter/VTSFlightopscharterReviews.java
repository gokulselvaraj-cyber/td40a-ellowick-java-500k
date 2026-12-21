package com.vantersea.flightopscharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the flightopscharter package. */
public final class VTSFlightopscharterReviews {
    private VTSFlightopscharterReviews() {}

    @Scheduled(cron = "0 20 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterFlightReview.reviewCharterFlight("nightly-0", 3L).length();
        size += VTSCharterRotationReview.reviewCharterRotation("nightly-1", 4L).length();
        size += VTSCharterAircraftReview.reviewCharterAircraft("nightly-2", 5L).length();
        size += VTSCharterGateAssignmentReview.reviewCharterGateAssignment("nightly-3", 6L).length();
        size += VTSCharterDelayEventReview.reviewCharterDelayEvent("nightly-4", 7L).length();
        size += VTSCharterSlotRequestReview.reviewCharterSlotRequest("nightly-5", 8L).length();
        return size;
    }
}
