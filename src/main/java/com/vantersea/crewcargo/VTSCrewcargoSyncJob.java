package com.vantersea.crewcargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the crewcargo partner system up to date. */
public final class VTSCrewcargoSyncJob {
    private final VTSCrewcargoPartnerClient client;

    public VTSCrewcargoSyncJob(VTSCrewcargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 17 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pullCargoCrewMemberRate("sync-crewcargo-1").length();
        sent += client.pushCargoTrainingRecordExtract("sync-crewcargo-2").length();
        return sent;
    }
}
