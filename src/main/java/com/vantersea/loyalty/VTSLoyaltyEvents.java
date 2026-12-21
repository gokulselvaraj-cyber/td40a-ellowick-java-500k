package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the loyalty package. */
public final class VTSLoyaltyEvents {
    private final VTSLoyaltyFacade facade;

    public VTSLoyaltyEvents(VTSLoyaltyFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_BOOKING_PAID)
    public String onBookingPaid(String payload) {
        return facade.handleMemberBenefit(payload, 4L);
    }

    @Scheduled(cron = "4 0/25 * * * *")
    public String sweepTierReview() {
        return facade.handleTierReview("sweep-loyalty", 5L);
    }
}
