package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the maintenancecharter package. */
public final class VTSMaintenancecharterEvents {
    private final VTSMaintenancecharterFacade facade;

    public VTSMaintenancecharterEvents(VTSMaintenancecharterFacade facade) {
        this.facade = facade;
    }

    @Scheduled(cron = "26 0/25 * * * *")
    public String sweepCharterEngineRun() {
        return facade.handleCharterEngineRun("sweep-maintenancecharter", 5L);
    }
}
