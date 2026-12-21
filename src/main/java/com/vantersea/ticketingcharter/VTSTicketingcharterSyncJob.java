package com.vantersea.ticketingcharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the ticketingcharter partner system up to date. */
public final class VTSTicketingcharterSyncJob {
    private final VTSTicketingcharterPartnerClient client;

    public VTSTicketingcharterSyncJob(VTSTicketingcharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 55 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.fetchCharterFareQuoteQuote("sync-ticketingcharter-1").length();
        sent += client.lodgeCharterSeatMapReturn("sync-ticketingcharter-2").length();
        return sent;
    }
}
