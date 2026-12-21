package com.vantersea.lounge;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the lounge partner system up to date. */
public final class VTSLoungeSyncJob {
    private final VTSLoungePartnerClient client;

    public VTSLoungeSyncJob(VTSLoungePartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 56 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pushSpecialAssistanceExtract("sync-lounge-1").length();
        sent += client.pullDeniedBoardingRate("sync-lounge-2").length();
        return sent;
    }
}
