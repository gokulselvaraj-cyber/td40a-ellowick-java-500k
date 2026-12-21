package com.vantersea.turnaround;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the turnaround partner system up to date. */
public final class VTSTurnaroundSyncJob {
    private final VTSTurnaroundPartnerClient client;

    public VTSTurnaroundSyncJob(VTSTurnaroundPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 21 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.requestFuelOrderClearance("sync-turnaround-1").length();
        sent += client.sendDeicingJobNotice("sync-turnaround-2").length();
        return sent;
    }
}
