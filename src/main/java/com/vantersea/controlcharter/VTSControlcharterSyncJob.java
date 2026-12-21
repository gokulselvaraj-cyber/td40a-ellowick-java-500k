package com.vantersea.controlcharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the controlcharter partner system up to date. */
public final class VTSControlcharterSyncJob {
    private final VTSControlcharterPartnerClient client;

    public VTSControlcharterSyncJob(VTSControlcharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 9 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.requestCharterWeatherBriefClearance("sync-controlcharter-1").length();
        sent += client.sendCharterDiversionCaseNotice("sync-controlcharter-2").length();
        return sent;
    }
}
