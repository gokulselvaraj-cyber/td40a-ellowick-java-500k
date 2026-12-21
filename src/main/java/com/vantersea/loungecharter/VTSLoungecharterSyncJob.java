package com.vantersea.loungecharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the loungecharter partner system up to date. */
public final class VTSLoungecharterSyncJob {
    private final VTSLoungecharterPartnerClient client;

    public VTSLoungecharterSyncJob(VTSLoungecharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 16 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.lodgeCharterSpecialAssistanceReturn("sync-loungecharter-1").length();
        sent += client.fetchCharterDeniedBoardingQuote("sync-loungecharter-2").length();
        return sent;
    }
}
