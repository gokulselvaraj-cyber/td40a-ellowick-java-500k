package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the turnaroundcargo package. */
public final class VTSTurnaroundcargoReviews {
    private VTSTurnaroundcargoReviews() {}

    @Scheduled(cron = "0 13 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoTurnaroundTaskReview.reviewCargoTurnaroundTask("nightly-0", 3L).length();
        size += VTSCargoFuelOrderReview.reviewCargoFuelOrder("nightly-1", 4L).length();
        size += VTSCargoCateringOrderReview.reviewCargoCateringOrder("nightly-2", 5L).length();
        size += VTSCargoDeicingJobReview.reviewCargoDeicingJob("nightly-3", 6L).length();
        size += VTSCargoPushbackRequestReview.reviewCargoPushbackRequest("nightly-4", 7L).length();
        size += VTSCargoGroundVehicleReview.reviewCargoGroundVehicle("nightly-5", 8L).length();
        return size;
    }
}
