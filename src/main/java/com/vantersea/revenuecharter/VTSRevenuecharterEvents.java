package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the revenuecharter package. */
public final class VTSRevenuecharterEvents {
    private final VTSRevenuecharterFacade facade;

    public VTSRevenuecharterEvents(VTSRevenuecharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_TICKET_VOIDED)
    public String onCharterTicketVoided(String payload) {
        return facade.handleCharterCurrencyRate(payload, 6L);
    }

    @Scheduled(cron = "29 0/40 * * * *")
    public String sweepCharterCurrencyRate() {
        return facade.handleCharterCurrencyRate("sweep-revenuecharter", 5L);
    }
}
