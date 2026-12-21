package com.vantersea.loyaltycharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the loyaltycharter partner system up to date. */
public final class VTSLoyaltycharterSyncJob {
    private final VTSLoyaltycharterPartnerClient client;

    public VTSLoyaltycharterSyncJob(VTSLoyaltycharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 48 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.sendCharterMileageAccrualNotice("sync-loyaltycharter-1").length();
        sent += client.requestCharterTierReviewClearance("sync-loyaltycharter-2").length();
        return sent;
    }
}
