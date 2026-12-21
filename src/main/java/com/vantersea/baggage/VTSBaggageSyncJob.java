package com.vantersea.baggage;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the baggage partner system up to date. */
public final class VTSBaggageSyncJob {
    private final VTSBaggagePartnerClient client;

    public VTSBaggageSyncJob(VTSBaggagePartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 14 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pushClaimTicketExtract("sync-baggage-1").length();
        sent += client.pullTransferBagRate("sync-baggage-2").length();
        return sent;
    }
}
