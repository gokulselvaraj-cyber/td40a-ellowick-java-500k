package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the loungecharter package. */
public final class VTSLoungecharterEvents {
    private final VTSLoungecharterFacade facade;

    public VTSLoungecharterEvents(VTSLoungecharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_DIVERSION_OPENED)
    public String onCharterDiversionOpened(String payload) {
        return facade.handleCharterSpecialAssistance(payload, 2L);
    }

    @Consumes(Topics.VTS_CHARTER_MEMBER_UPGRADED)
    public String onCharterMemberUpgraded(String payload) {
        return facade.handleCharterSpecialAssistance(payload, 8L);
    }

    @Scheduled(cron = "28 0/35 * * * *")
    public String sweepCharterDeniedBoarding() {
        return facade.handleCharterDeniedBoarding("sweep-loungecharter", 5L);
    }
}
