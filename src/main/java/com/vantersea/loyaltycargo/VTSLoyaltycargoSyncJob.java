package com.vantersea.loyaltycargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the loyaltycargo partner system up to date. */
public final class VTSLoyaltycargoSyncJob {
    private final VTSLoyaltycargoPartnerClient client;

    public VTSLoyaltycargoSyncJob(VTSLoyaltycargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 38 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pushCargoMileageAccrualExtract("sync-loyaltycargo-1").length();
        sent += client.pullCargoTierReviewRate("sync-loyaltycargo-2").length();
        return sent;
    }
}
