package com.vantersea.revenuecargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the revenuecargo partner system up to date. */
public final class VTSRevenuecargoSyncJob {
    private final VTSRevenuecargoPartnerClient client;

    public VTSRevenuecargoSyncJob(VTSRevenuecargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 13 6 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.fetchCargoCommissionStatementQuote("sync-revenuecargo-1").length();
        sent += client.lodgeCargoCurrencyRateReturn("sync-revenuecargo-2").length();
        return sent;
    }
}
