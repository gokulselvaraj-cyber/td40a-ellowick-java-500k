package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the loyaltycargo package. */
public final class VTSLoyaltycargoEvents {
    private final VTSLoyaltycargoFacade facade;

    public VTSLoyaltycargoEvents(VTSLoyaltycargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_BOOKING_PAID)
    public String onCargoBookingPaid(String payload) {
        return facade.handleCargoPartnerCredit(payload, 3L);
    }

    @Scheduled(cron = "14 0/20 * * * *")
    public String sweepCargoTierReview() {
        return facade.handleCargoTierReview("sweep-loyaltycargo", 5L);
    }
}
