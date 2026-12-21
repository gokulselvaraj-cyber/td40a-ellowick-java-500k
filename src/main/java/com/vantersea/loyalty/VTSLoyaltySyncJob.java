package com.vantersea.loyalty;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the loyalty partner system up to date. */
public final class VTSLoyaltySyncJob {
    private final VTSLoyaltyPartnerClient client;

    public VTSLoyaltySyncJob(VTSLoyaltyPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 28 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.lodgeMileageAccrualReturn("sync-loyalty-1").length();
        sent += client.fetchTierReviewQuote("sync-loyalty-2").length();
        return sent;
    }
}
