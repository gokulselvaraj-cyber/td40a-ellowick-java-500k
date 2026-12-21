package com.vantersea.ticketingcharter;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the ticketingcharter package. */
public final class VTSTicketingcharterReviews {
    private VTSTicketingcharterReviews() {}

    @Scheduled(cron = "0 25 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCharterBookingReview.reviewCharterBooking("nightly-0", 3L).length();
        size += VTSCharterFareQuoteReview.reviewCharterFareQuote("nightly-1", 4L).length();
        size += VTSCharterETicketReview.reviewCharterETicket("nightly-2", 5L).length();
        size += VTSCharterSeatMapReview.reviewCharterSeatMap("nightly-3", 6L).length();
        size += VTSCharterAncillarySaleReview.reviewCharterAncillarySale("nightly-4", 7L).length();
        size += VTSCharterGroupContractReview.reviewCharterGroupContract("nightly-5", 8L).length();
        return size;
    }
}
