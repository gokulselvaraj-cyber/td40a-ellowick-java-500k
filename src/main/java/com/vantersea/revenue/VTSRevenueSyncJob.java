package com.vantersea.revenue;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the revenue partner system up to date. */
public final class VTSRevenueSyncJob {
    private final VTSRevenuePartnerClient client;

    public VTSRevenueSyncJob(VTSRevenuePartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 3 4 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.requestCommissionStatementClearance("sync-revenue-1").length();
        sent += client.sendCurrencyRateNotice("sync-revenue-2").length();
        return sent;
    }
}
