package com.vantersea.flightops;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the flightops partner system up to date. */
public final class VTSFlightopsSyncJob {
    private final VTSFlightopsPartnerClient client;

    public VTSFlightopsSyncJob(VTSFlightopsPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 0 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.sendRotationNotice("sync-flightops-1").length();
        sent += client.requestGateAssignmentClearance("sync-flightops-2").length();
        return sent;
    }
}
