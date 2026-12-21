package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the turnaroundcharter package. */
public final class VTSTurnaroundcharterReviews {
    private VTSTurnaroundcharterReviews() {}

    @Scheduled(cron = "0 23 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterTurnaroundTaskReview.reviewCharterTurnaroundTask("nightly-0", 3L).length();
        size += VTSCharterFuelOrderReview.reviewCharterFuelOrder("nightly-1", 4L).length();
        size += VTSCharterCateringOrderReview.reviewCharterCateringOrder("nightly-2", 5L).length();
        size += VTSCharterDeicingJobReview.reviewCharterDeicingJob("nightly-3", 6L).length();
        size += VTSCharterPushbackRequestReview.reviewCharterPushbackRequest("nightly-4", 7L).length();
        size += VTSCharterGroundVehicleReview.reviewCharterGroundVehicle("nightly-5", 8L).length();
        return size;
    }
}
