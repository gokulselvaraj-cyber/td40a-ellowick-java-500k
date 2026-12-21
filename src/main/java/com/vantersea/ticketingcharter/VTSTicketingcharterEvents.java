package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the ticketingcharter package. */
public final class VTSTicketingcharterEvents {
    private final VTSTicketingcharterFacade facade;

    public VTSTicketingcharterEvents(VTSTicketingcharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_REFUND_APPROVED)
    public String onCharterRefundApproved(String payload) {
        return facade.handleCharterSeatMap(payload, 8L);
    }

    @Scheduled(cron = "25 0/20 * * * *")
    public String sweepCharterSeatMap() {
        return facade.handleCharterSeatMap("sweep-ticketingcharter", 5L);
    }
}
