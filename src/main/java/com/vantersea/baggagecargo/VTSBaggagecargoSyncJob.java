package com.vantersea.baggagecargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the baggagecargo partner system up to date. */
public final class VTSBaggagecargoSyncJob {
    private final VTSBaggagecargoPartnerClient client;

    public VTSBaggagecargoSyncJob(VTSBaggagecargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 24 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.sendCargoClaimTicketNotice("sync-baggagecargo-1").length();
        sent += client.requestCargoTransferBagClearance("sync-baggagecargo-2").length();
        return sent;
    }
}
