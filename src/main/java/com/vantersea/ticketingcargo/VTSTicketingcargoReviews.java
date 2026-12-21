package com.vantersea.ticketingcargo;

import com.vantersea.contracts.Scheduled;

/** Nightly review job of the ticketingcargo package. */
public final class VTSTicketingcargoReviews {
    private VTSTicketingcargoReviews() {}

    @Scheduled(cron = "0 15 2 * * *")
    public static int nightlyReview() {
        int size = 0;
        size += VTSCargoBookingReview.reviewCargoBooking("nightly-0", 3L).length();
        size += VTSCargoFareQuoteReview.reviewCargoFareQuote("nightly-1", 4L).length();
        size += VTSCargoETicketReview.reviewCargoETicket("nightly-2", 5L).length();
        size += VTSCargoSeatMapReview.reviewCargoSeatMap("nightly-3", 6L).length();
        size += VTSCargoAncillarySaleReview.reviewCargoAncillarySale("nightly-4", 7L).length();
        size += VTSCargoGroupContractReview.reviewCargoGroupContract("nightly-5", 8L).length();
        return size;
    }
}
