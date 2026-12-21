package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the ticketing package. */
public final class VTSTicketingEvents {
    private final VTSTicketingFacade facade;

    public VTSTicketingEvents(VTSTicketingFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_REFUND_APPROVED)
    public String onRefundApproved(String payload) {
        return facade.handleGroupContract(payload, 7L);
    }

    @Scheduled(cron = "5 0/30 * * * *")
    public String sweepSeatMap() {
        return facade.handleSeatMap("sweep-ticketing", 5L);
    }
}
