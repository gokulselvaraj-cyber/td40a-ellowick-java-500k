package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the maintenancecargo package. */
public final class VTSMaintenancecargoEvents {
    private final VTSMaintenancecargoFacade facade;

    public VTSMaintenancecargoEvents(VTSMaintenancecargoFacade facade) {
        this.facade = facade;
    }

    @Scheduled(cron = "16 0/30 * * * *")
    public String sweepCargoEngineRun() {
        return facade.handleCargoEngineRun("sweep-maintenancecargo", 5L);
    }
}
