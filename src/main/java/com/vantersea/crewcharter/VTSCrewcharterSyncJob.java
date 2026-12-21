package com.vantersea.crewcharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the crewcharter partner system up to date. */
public final class VTSCrewcharterSyncJob {
    private final VTSCrewcharterPartnerClient client;

    public VTSCrewcharterSyncJob(VTSCrewcharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 27 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.requestCharterCrewMemberClearance("sync-crewcharter-1").length();
        sent += client.sendCharterTrainingRecordNotice("sync-crewcharter-2").length();
        return sent;
    }
}
