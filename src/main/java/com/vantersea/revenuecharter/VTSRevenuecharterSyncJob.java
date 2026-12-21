package com.vantersea.revenuecharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the revenuecharter partner system up to date. */
public final class VTSRevenuecharterSyncJob {
    private final VTSRevenuecharterPartnerClient client;

    public VTSRevenuecharterSyncJob(VTSRevenuecharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 23 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pullCharterCommissionStatementRate("sync-revenuecharter-1").length();
        sent += client.pushCharterCurrencyRateExtract("sync-revenuecharter-2").length();
        return sent;
    }
}
