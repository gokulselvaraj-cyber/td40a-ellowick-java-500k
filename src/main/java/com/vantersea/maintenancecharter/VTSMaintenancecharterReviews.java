package com.vantersea.maintenancecharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the maintenancecharter package. */
public final class VTSMaintenancecharterReviews {
    private VTSMaintenancecharterReviews() {}

    @Scheduled(cron = "0 26 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterWorkPackageReview.reviewCharterWorkPackage("nightly-0", 3L).length();
        size += VTSCharterDefectReportReview.reviewCharterDefectReport("nightly-1", 4L).length();
        size += VTSCharterComponentFitReview.reviewCharterComponentFit("nightly-2", 5L).length();
        size += VTSCharterEngineRunReview.reviewCharterEngineRun("nightly-3", 6L).length();
        size += VTSCharterAirworthinessCheckReview.reviewCharterAirworthinessCheck("nightly-4", 7L).length();
        size += VTSCharterHangarSlotReview.reviewCharterHangarSlot("nightly-5", 8L).length();
        return size;
    }
}
