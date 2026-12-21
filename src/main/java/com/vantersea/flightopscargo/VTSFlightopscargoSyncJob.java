package com.vantersea.flightopscargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the flightopscargo partner system up to date. */
public final class VTSFlightopscargoSyncJob {
    private final VTSFlightopscargoPartnerClient client;

    public VTSFlightopscargoSyncJob(VTSFlightopscargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 10 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.lodgeCargoRotationReturn("sync-flightopscargo-1").length();
        sent += client.fetchCargoGateAssignmentQuote("sync-flightopscargo-2").length();
        return sent;
    }
}
