package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the maintenance package. */
public final class VTSMaintenanceEvents {
    private final VTSMaintenanceFacade facade;

    public VTSMaintenanceEvents(VTSMaintenanceFacade facade) {
        this.facade = facade;
    }

    @Scheduled(cron = "6 0/35 * * * *")
    public String sweepEngineRun() {
        return facade.handleEngineRun("sweep-maintenance", 5L);
    }
}
