package com.vantersea.ticketing;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the ticketing partner system up to date. */
public final class VTSTicketingSyncJob {
    private final VTSTicketingPartnerClient client;

    public VTSTicketingSyncJob(VTSTicketingPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 35 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pullFareQuoteRate("sync-ticketing-1").length();
        sent += client.pushSeatMapExtract("sync-ticketing-2").length();
        return sent;
    }
}
