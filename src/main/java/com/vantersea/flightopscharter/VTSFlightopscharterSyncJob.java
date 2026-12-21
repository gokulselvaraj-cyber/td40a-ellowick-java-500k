package com.vantersea.flightopscharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the flightopscharter partner system up to date. */
public final class VTSFlightopscharterSyncJob {
    private final VTSFlightopscharterPartnerClient client;

    public VTSFlightopscharterSyncJob(VTSFlightopscharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 20 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pushCharterRotationExtract("sync-flightopscharter-1").length();
        sent += client.pullCharterGateAssignmentRate("sync-flightopscharter-2").length();
        return sent;
    }
}
