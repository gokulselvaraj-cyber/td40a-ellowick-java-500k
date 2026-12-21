package com.vantersea.maintenancecargo;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the maintenancecargo partner system up to date. */
public final class VTSMaintenancecargoSyncJob {
    private final VTSMaintenancecargoPartnerClient client;

    public VTSMaintenancecargoSyncJob(VTSMaintenancecargoPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 52 3 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.lodgeCargoDefectReportReturn("sync-maintenancecargo-1").length();
        sent += client.fetchCargoEngineRunQuote("sync-maintenancecargo-2").length();
        return sent;
    }
}
