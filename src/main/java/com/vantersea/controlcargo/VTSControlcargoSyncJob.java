package com.vantersea.controlcargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the controlcargo partner system up to date. */
public final class VTSControlcargoSyncJob {
    private final VTSControlcargoPartnerClient client;

    public VTSControlcargoSyncJob(VTSControlcargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 59 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pullCargoWeatherBriefRate("sync-controlcargo-1").length();
        sent += client.pushCargoDiversionCaseExtract("sync-controlcargo-2").length();
        return sent;
    }
}
