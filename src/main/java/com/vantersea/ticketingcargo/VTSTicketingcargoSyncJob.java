package com.vantersea.ticketingcargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the ticketingcargo partner system up to date. */
public final class VTSTicketingcargoSyncJob {
    private final VTSTicketingcargoPartnerClient client;

    public VTSTicketingcargoSyncJob(VTSTicketingcargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 45 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.requestCargoFareQuoteClearance("sync-ticketingcargo-1").length();
        sent += client.sendCargoSeatMapNotice("sync-ticketingcargo-2").length();
        return sent;
    }
}
