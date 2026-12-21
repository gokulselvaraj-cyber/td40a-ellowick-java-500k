package com.vantersea.ticketing;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the ticketing package. */
public final class VTSTicketingReviews {
    private VTSTicketingReviews() {}

    @Scheduled(cron = "0 5 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSBookingReview.reviewBooking("nightly-0", 3L).length();
        size += VTSFareQuoteReview.reviewFareQuote("nightly-1", 4L).length();
        size += VTSETicketReview.reviewETicket("nightly-2", 5L).length();
        size += VTSSeatMapReview.reviewSeatMap("nightly-3", 6L).length();
        size += VTSAncillarySaleReview.reviewAncillarySale("nightly-4", 7L).length();
        size += VTSGroupContractReview.reviewGroupContract("nightly-5", 8L).length();
        return size;
    }
}
