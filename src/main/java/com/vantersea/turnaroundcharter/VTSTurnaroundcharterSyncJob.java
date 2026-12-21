package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the turnaroundcharter partner system up to date. */
public final class VTSTurnaroundcharterSyncJob {
    private final VTSTurnaroundcharterPartnerClient client;

    public VTSTurnaroundcharterSyncJob(VTSTurnaroundcharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 41 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pullCharterFuelOrderRate("sync-turnaroundcharter-1").length();
        sent += client.pushCharterDeicingJobExtract("sync-turnaroundcharter-2").length();
        return sent;
    }
}
