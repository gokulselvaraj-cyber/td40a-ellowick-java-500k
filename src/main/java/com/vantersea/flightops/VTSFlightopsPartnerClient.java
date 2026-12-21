package com.vantersea.flightops;

/** Calls a partner system about flightops records; the called service is not in this repository. */
public final class VTSFlightopsPartnerClient {
    static final String VTS_ROTATION_NOTICE_URL = "https://vts.partner.example.invalid/flightops/rotation/notice";
    static final String VTS_GATE_ASSIGNMENT_CLEARANCE_URL = "https://vts.partner.example.invalid/flightops/gate-assignment/clearance";

    public String sendRotationNotice(String caseId) {
        return post(VTS_ROTATION_NOTICE_URL, "rotation:" + caseId);
    }

    public String requestGateAssignmentClearance(String caseId) {
        return post(VTS_GATE_ASSIGNMENT_CLEARANCE_URL, "gateassignment:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
