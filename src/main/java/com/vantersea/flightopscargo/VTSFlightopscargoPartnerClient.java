package com.vantersea.flightopscargo;

/** Calls a partner system about flightopscargo records; the called service is not in this repository. */
public final class VTSFlightopscargoPartnerClient {
    static final String VTS_CARGO_ROTATION_RETURN_URL = "https://vts.partner.example.invalid/flightopscargo/cargo-rotation/return";
    static final String VTS_CARGO_GATE_ASSIGNMENT_QUOTE_URL = "https://vts.partner.example.invalid/flightopscargo/cargo-gate-assignment/quote";

    public String lodgeCargoRotationReturn(String caseId) {
        return post(VTS_CARGO_ROTATION_RETURN_URL, "cargorotation:" + caseId);
    }

    public String fetchCargoGateAssignmentQuote(String caseId) {
        return post(VTS_CARGO_GATE_ASSIGNMENT_QUOTE_URL, "cargogateassignment:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
