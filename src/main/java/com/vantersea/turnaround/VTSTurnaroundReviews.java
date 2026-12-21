package com.vantersea.turnaround;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the turnaround package. */
public final class VTSTurnaroundReviews {
    private VTSTurnaroundReviews() {}

    @Scheduled(cron = "0 3 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSTurnaroundTaskReview.reviewTurnaroundTask("nightly-0", 3L).length();
        size += VTSFuelOrderReview.reviewFuelOrder("nightly-1", 4L).length();
        size += VTSCateringOrderReview.reviewCateringOrder("nightly-2", 5L).length();
        size += VTSDeicingJobReview.reviewDeicingJob("nightly-3", 6L).length();
        size += VTSPushbackRequestReview.reviewPushbackRequest("nightly-4", 7L).length();
        size += VTSGroundVehicleReview.reviewGroundVehicle("nightly-5", 8L).length();
        return size;
    }
}
