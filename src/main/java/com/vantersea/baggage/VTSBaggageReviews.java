package com.vantersea.baggage;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the baggage package. */
public final class VTSBaggageReviews {
    private VTSBaggageReviews() {}

    @Scheduled(cron = "0 2 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSBaggageItemReview.reviewBaggageItem("nightly-0", 3L).length();
        size += VTSClaimTicketReview.reviewClaimTicket("nightly-1", 4L).length();
        size += VTSContainerReview.reviewContainer("nightly-2", 5L).length();
        size += VTSTransferBagReview.reviewTransferBag("nightly-3", 6L).length();
        size += VTSLostReportReview.reviewLostReport("nightly-4", 7L).length();
        size += VTSScreeningScanReview.reviewScreeningScan("nightly-5", 8L).length();
        return size;
    }
}
