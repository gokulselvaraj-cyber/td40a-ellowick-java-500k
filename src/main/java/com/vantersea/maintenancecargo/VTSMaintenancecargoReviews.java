package com.vantersea.maintenancecargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the maintenancecargo package. */
public final class VTSMaintenancecargoReviews {
    private VTSMaintenancecargoReviews() {}

    @Scheduled(cron = "0 16 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoWorkPackageReview.reviewCargoWorkPackage("nightly-0", 3L).length();
        size += VTSCargoDefectReportReview.reviewCargoDefectReport("nightly-1", 4L).length();
        size += VTSCargoComponentFitReview.reviewCargoComponentFit("nightly-2", 5L).length();
        size += VTSCargoEngineRunReview.reviewCargoEngineRun("nightly-3", 6L).length();
        size += VTSCargoAirworthinessCheckReview.reviewCargoAirworthinessCheck("nightly-4", 7L).length();
        size += VTSCargoHangarSlotReview.reviewCargoHangarSlot("nightly-5", 8L).length();
        return size;
    }
}
