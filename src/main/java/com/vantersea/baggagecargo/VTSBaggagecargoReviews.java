package com.vantersea.baggagecargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the baggagecargo package. */
public final class VTSBaggagecargoReviews {
    private VTSBaggagecargoReviews() {}

    @Scheduled(cron = "0 12 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoBaggageItemReview.reviewCargoBaggageItem("nightly-0", 3L).length();
        size += VTSCargoClaimTicketReview.reviewCargoClaimTicket("nightly-1", 4L).length();
        size += VTSCargoContainerReview.reviewCargoContainer("nightly-2", 5L).length();
        size += VTSCargoTransferBagReview.reviewCargoTransferBag("nightly-3", 6L).length();
        size += VTSCargoLostReportReview.reviewCargoLostReport("nightly-4", 7L).length();
        size += VTSCargoScreeningScanReview.reviewCargoScreeningScan("nightly-5", 8L).length();
        return size;
    }
}
