package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the loyaltycharter package. */
public final class VTSLoyaltycharterEvents {
    private final VTSLoyaltycharterFacade facade;

    public VTSLoyaltycharterEvents(VTSLoyaltycharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_BOOKING_PAID)
    public String onCharterBookingPaid(String payload) {
        return facade.handleCharterFrequentFlyer(payload, 5L);
    }

    @Scheduled(cron = "24 0/15 * * * *")
    public String sweepCharterTierReview() {
        return facade.handleCharterTierReview("sweep-loyaltycharter", 5L);
    }
}
