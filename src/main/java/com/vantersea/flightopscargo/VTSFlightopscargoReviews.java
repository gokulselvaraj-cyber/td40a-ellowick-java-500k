package com.vantersea.flightopscargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the flightopscargo package. */
public final class VTSFlightopscargoReviews {
    private VTSFlightopscargoReviews() {}

    @Scheduled(cron = "0 10 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoFlightReview.reviewCargoFlight("nightly-0", 3L).length();
        size += VTSCargoRotationReview.reviewCargoRotation("nightly-1", 4L).length();
        size += VTSCargoAircraftReview.reviewCargoAircraft("nightly-2", 5L).length();
        size += VTSCargoGateAssignmentReview.reviewCargoGateAssignment("nightly-3", 6L).length();
        size += VTSCargoDelayEventReview.reviewCargoDelayEvent("nightly-4", 7L).length();
        size += VTSCargoSlotRequestReview.reviewCargoSlotRequest("nightly-5", 8L).length();
        return size;
    }
}
