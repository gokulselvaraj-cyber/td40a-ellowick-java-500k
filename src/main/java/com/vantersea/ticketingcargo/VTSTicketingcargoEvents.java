package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the ticketingcargo package. */
public final class VTSTicketingcargoEvents {
    private final VTSTicketingcargoFacade facade;

    public VTSTicketingcargoEvents(VTSTicketingcargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_REFUND_APPROVED)
    public String onCargoRefundApproved(String payload) {
        return facade.handleCargoSeatMap(payload, 6L);
    }

    @Scheduled(cron = "15 0/25 * * * *")
    public String sweepCargoSeatMap() {
        return facade.handleCargoSeatMap("sweep-ticketingcargo", 5L);
    }
}
