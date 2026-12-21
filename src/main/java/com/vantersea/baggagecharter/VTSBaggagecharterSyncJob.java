package com.vantersea.baggagecharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the baggagecharter partner system up to date. */
public final class VTSBaggagecharterSyncJob {
    private final VTSBaggagecharterPartnerClient client;

    public VTSBaggagecharterSyncJob(VTSBaggagecharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 34 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.lodgeCharterClaimTicketReturn("sync-baggagecharter-1").length();
        sent += client.fetchCharterTransferBagQuote("sync-baggagecharter-2").length();
        return sent;
    }
}
