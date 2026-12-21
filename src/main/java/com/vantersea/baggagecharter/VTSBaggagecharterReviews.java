package com.vantersea.baggagecharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the baggagecharter package. */
public final class VTSBaggagecharterReviews {
    private VTSBaggagecharterReviews() {}

    @Scheduled(cron = "0 22 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterBaggageItemReview.reviewCharterBaggageItem("nightly-0", 3L).length();
        size += VTSCharterClaimTicketReview.reviewCharterClaimTicket("nightly-1", 4L).length();
        size += VTSCharterContainerReview.reviewCharterContainer("nightly-2", 5L).length();
        size += VTSCharterTransferBagReview.reviewCharterTransferBag("nightly-3", 6L).length();
        size += VTSCharterLostReportReview.reviewCharterLostReport("nightly-4", 7L).length();
        size += VTSCharterScreeningScanReview.reviewCharterScreeningScan("nightly-5", 8L).length();
        return size;
    }
}
