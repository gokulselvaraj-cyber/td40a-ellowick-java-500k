package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the revenuecargo package. */
public final class VTSRevenuecargoEvents {
    private final VTSRevenuecargoFacade facade;

    public VTSRevenuecargoEvents(VTSRevenuecargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_TICKET_VOIDED)
    public String onCargoTicketVoided(String payload) {
        return facade.handleCargoCommissionStatement(payload, 4L);
    }

    @Scheduled(cron = "19 0/45 * * * *")
    public String sweepCargoCurrencyRate() {
        return facade.handleCargoCurrencyRate("sweep-revenuecargo", 5L);
    }
}
