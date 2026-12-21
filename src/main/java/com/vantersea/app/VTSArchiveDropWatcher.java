package com.vantersea.app;

import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;

/** Watches the archive drop folder (file-watcher entry; the product does not bind it). */
public final class VTSArchiveDropWatcher {
    private final VTSTicketingcargoFacade facade;

    public VTSArchiveDropWatcher(VTSTicketingcargoFacade facade) {
        this.facade = facade;
    }

    public String onDrop(String fileName) {
        return facade.handleCargoFareQuote(fileName, 3L);
    }
}
