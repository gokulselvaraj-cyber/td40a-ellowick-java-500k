package com.vantersea.maintenance;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the maintenance partner system up to date. */
public final class VTSMaintenanceSyncJob {
    private final VTSMaintenancePartnerClient client;

    public VTSMaintenanceSyncJob(VTSMaintenancePartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 42 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.sendDefectReportNotice("sync-maintenance-1").length();
        sent += client.requestEngineRunClearance("sync-maintenance-2").length();
        return sent;
    }
}
