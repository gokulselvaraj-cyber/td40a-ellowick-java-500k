package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the revenue package. */
public final class VTSRevenueEvents {
    private final VTSRevenueFacade facade;

    public VTSRevenueEvents(VTSRevenueFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_TICKET_VOIDED)
    public String onTicketVoided(String payload) {
        return facade.handleCurrencyRate(payload, 5L);
    }

    @Scheduled(cron = "9 0/50 * * * *")
    public String sweepCurrencyRate() {
        return facade.handleCurrencyRate("sweep-revenue", 5L);
    }
}
