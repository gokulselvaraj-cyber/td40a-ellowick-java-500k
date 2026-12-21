package com.vantersea.maintenancecharter;

import com.vantersea.contracts.Scheduled;

/** Timer that keeps the maintenancecharter partner system up to date. */
public final class VTSMaintenancecharterSyncJob {
    private final VTSMaintenancecharterPartnerClient client;

    public VTSMaintenancecharterSyncJob(VTSMaintenancecharterPartnerClient client) {
        this.client = client;
    }

    @Scheduled(cron = "0 2 5 * * *")
    public int syncPartner() {
        int sent = 0;
        sent += client.pushCharterDefectReportExtract("sync-maintenancecharter-1").length();
        sent += client.pullCharterEngineRunRate("sync-maintenancecharter-2").length();
        return sent;
    }
}
