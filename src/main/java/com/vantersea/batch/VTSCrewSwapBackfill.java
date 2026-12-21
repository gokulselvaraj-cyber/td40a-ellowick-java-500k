package com.vantersea.batch;

import com.vantersea.app.VTSPlatform;

/** One-off CrewSwap backfill program. No image, timer or script starts it. */
public final class VTSCrewSwapBackfill {
    public static void main(String[] args) {
        VTSPlatform platform = VTSPlatform.wire();
        System.out.println(platform.crewFacade.handleCrewSwap("backfill-1", 4L));
    }
}
