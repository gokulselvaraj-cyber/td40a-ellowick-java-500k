package com.vantersea.batch;

import com.vantersea.app.VTSPlatform;

/** One-off CharterComplaintCase reconvert program. No image, timer or script starts it. */
public final class VTSCharterComplaintCaseReconvert {
    public static void main(String[] args) {
        VTSPlatform platform = VTSPlatform.wire();
        System.out.println(platform.loungecharterFacade.handleCharterComplaintCase("reconvert-2", 5L));
    }
}
