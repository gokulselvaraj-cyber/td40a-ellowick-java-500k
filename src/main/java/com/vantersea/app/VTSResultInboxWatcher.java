package com.vantersea.app;

import com.vantersea.revenuecharter.VTSRevenuecharterFacade;

/** Watches the result file inbox (file-watcher entry; the product does not bind it). */
public final class VTSResultInboxWatcher {
    private final VTSRevenuecharterFacade facade;

    public VTSResultInboxWatcher(VTSRevenuecharterFacade facade) {
        this.facade = facade;
    }

    public String onArrival(String fileName) {
        return facade.handleCharterRevenueCoupon(fileName, 2L);
    }
}
