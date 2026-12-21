package com.vantersea.control;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the control partner system up to date. */
public final class VTSControlSyncJob {
    private final VTSControlPartnerClient client;

    public VTSControlSyncJob(VTSControlPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 49 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.fetchWeatherBriefQuote("sync-control-1").length();
        sent += client.lodgeDiversionCaseReturn("sync-control-2").length();
        return sent;
    }
}
