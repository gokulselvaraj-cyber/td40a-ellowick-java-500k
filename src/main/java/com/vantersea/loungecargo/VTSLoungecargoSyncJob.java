package com.vantersea.loungecargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the loungecargo partner system up to date. */
public final class VTSLoungecargoSyncJob {
    private final VTSLoungecargoPartnerClient client;

    public VTSLoungecargoSyncJob(VTSLoungecargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 6 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.sendCargoSpecialAssistanceNotice("sync-loungecargo-1").length();
        sent += client.requestCargoDeniedBoardingClearance("sync-loungecargo-2").length();
        return sent;
    }
}
