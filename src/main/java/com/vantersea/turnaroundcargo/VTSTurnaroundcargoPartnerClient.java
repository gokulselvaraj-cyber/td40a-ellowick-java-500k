package com.vantersea.turnaroundcargo;

/** Calls a partner system about turnaroundcargo records; the called service is not in this repository. */
public final class VTSTurnaroundcargoPartnerClient {
    static final String VTS_CARGO_FUEL_ORDER_QUOTE_URL = "https://vts.partner.example.invalid/turnaroundcargo/cargo-fuel-order/quote";
    static final String VTS_CARGO_DEICING_JOB_RETURN_URL = "https://vts.partner.example.invalid/turnaroundcargo/cargo-deicing-job/return";

    public String fetchCargoFuelOrderQuote(String caseId) {
        return post(VTS_CARGO_FUEL_ORDER_QUOTE_URL, "cargofuelorder:" + caseId);
    }

    public String lodgeCargoDeicingJobReturn(String caseId) {
        return post(VTS_CARGO_DEICING_JOB_RETURN_URL, "cargodeicingjob:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
