package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the turnaroundcargo partner system up to date. */
public final class VTSTurnaroundcargoSyncJob {
    private final VTSTurnaroundcargoPartnerClient client;

    public VTSTurnaroundcargoSyncJob(VTSTurnaroundcargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 31 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.fetchCargoFuelOrderQuote("sync-turnaroundcargo-1").length();
        sent += client.lodgeCargoDeicingJobReturn("sync-turnaroundcargo-2").length();
        return sent;
    }
}
