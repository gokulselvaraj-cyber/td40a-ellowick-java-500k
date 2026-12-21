package com.vantersea.flightops;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the flightops package. */
public final class VTSFlightopsReviews {
    private VTSFlightopsReviews() {}

    @Scheduled(cron = "0 0 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSFlightReview.reviewFlight("nightly-0", 3L).length();
        size += VTSRotationReview.reviewRotation("nightly-1", 4L).length();
        size += VTSAircraftReview.reviewAircraft("nightly-2", 5L).length();
        size += VTSGateAssignmentReview.reviewGateAssignment("nightly-3", 6L).length();
        size += VTSDelayEventReview.reviewDelayEvent("nightly-4", 7L).length();
        size += VTSSlotRequestReview.reviewSlotRequest("nightly-5", 8L).length();
        return size;
    }
}
