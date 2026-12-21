package com.vantersea.flightops;

import com.vantersea.archive.a01.a02.a03.a04.a05.a06.a07.a08.a09.a10.a11.a12.a13.a14.a15.a16.a17.a18.a19.a20.a21.a22.a23.a24.a25.a26.a27.a28.VTSDeepLedger;
import java.util.ArrayList;
import java.util.List;

/** Append-only audit trail for the flightops package. */
public final class VTSFlightopsAudit {
    private final List<String> trail = new ArrayList<>();

    public void record(String caseId, String action) {
        trail.add(caseId + "/" + action + "/" + trail.size());
        VTSDeepLedger.seal(caseId);
    }

    public int size() {
        return trail.size();
    }
}
