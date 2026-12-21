package com.vantersea.crew;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the crew partner system up to date. */
public final class VTSCrewSyncJob {
    private final VTSCrewPartnerClient client;

    public VTSCrewSyncJob(VTSCrewPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 7 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.fetchCrewMemberQuote("sync-crew-1").length();
        sent += client.lodgeTrainingRecordReturn("sync-crew-2").length();
        return sent;
    }
}
