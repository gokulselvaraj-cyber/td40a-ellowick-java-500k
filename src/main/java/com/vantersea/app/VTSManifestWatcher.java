package com.vantersea.app;

import com.vantersea.crew.VTSCrewFacade;

/** Watches an inbound manifest folder (file-watcher entry; the product does not bind it). */
public final class VTSManifestWatcher {
    private final VTSCrewFacade facade;

    public VTSManifestWatcher(VTSCrewFacade facade) {
        this.facade = facade;
    }

    public String onFile(String fileName) {
        return facade.handleCrewPairing(fileName, 1L);
    }
}
