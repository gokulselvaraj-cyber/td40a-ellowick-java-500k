package com.vantersea.maintenance;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the maintenance package. */
public final class VTSMaintenanceReviews {
    private VTSMaintenanceReviews() {}

    @Scheduled(cron = "0 6 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSWorkPackageReview.reviewWorkPackage("nightly-0", 3L).length();
        size += VTSDefectReportReview.reviewDefectReport("nightly-1", 4L).length();
        size += VTSComponentFitReview.reviewComponentFit("nightly-2", 5L).length();
        size += VTSEngineRunReview.reviewEngineRun("nightly-3", 6L).length();
        size += VTSAirworthinessCheckReview.reviewAirworthinessCheck("nightly-4", 7L).length();
        size += VTSHangarSlotReview.reviewHangarSlot("nightly-5", 8L).length();
        return size;
    }
}
