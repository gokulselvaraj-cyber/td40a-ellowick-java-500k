package com.vantersea.flightopscharter;

/** Calls a partner system about flightopscharter records; the called service is not in this repository. */
public final class VTSFlightopscharterPartnerClient {
    static final String VTS_CHARTER_ROTATION_EXTRACT_URL = "https://vts.partner.example.invalid/flightopscharter/charter-rotation/extract";
    static final String VTS_CHARTER_GATE_ASSIGNMENT_RATE_URL = "https://vts.partner.example.invalid/flightopscharter/charter-gate-assignment/rate";

    public String pushCharterRotationExtract(String caseId) {
        return post(VTS_CHARTER_ROTATION_EXTRACT_URL, "charterrotation:" + caseId);
    }

    public String pullCharterGateAssignmentRate(String caseId) {
        return post(VTS_CHARTER_GATE_ASSIGNMENT_RATE_URL, "chartergateassignment:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
