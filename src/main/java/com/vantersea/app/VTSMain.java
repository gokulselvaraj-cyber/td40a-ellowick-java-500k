package com.vantersea.app;

/** Process entry point started by the Dockerfile. */
public final class VTSMain {
    private VTSMain() {}

    public static void main(String[] args) {
        VTSPlatform platform = VTSPlatform.wire();
        String result = platform.flightopsFacade.handleFlight("boot-1", 3L);
        System.out.println(result);
    }
}
