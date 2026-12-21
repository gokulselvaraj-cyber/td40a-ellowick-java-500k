package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the lounge package. */
public final class VTSLoungeEvents {
    private final VTSLoungeFacade facade;

    public VTSLoungeEvents(VTSLoungeFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_DIVERSION_OPENED)
    public String onDiversionOpened(String payload) {
        return facade.handleSpecialAssistance(payload, 8L);
    }

    @Consumes(Topics.VTS_MEMBER_UPGRADED)
    public String onMemberUpgraded(String payload) {
        return facade.handleLoungeVisit(payload, 7L);
    }

    @Scheduled(cron = "8 0/45 * * * *")
    public String sweepDeniedBoarding() {
        return facade.handleDeniedBoarding("sweep-lounge", 5L);
    }
}
