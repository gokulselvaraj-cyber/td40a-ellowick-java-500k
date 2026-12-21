package com.vantersea.maintenancecargo;

/** Calls a partner system about maintenancecargo records; the called service is not in this repository. */
public final class VTSMaintenancecargoPartnerClient {
    static final String VTS_CARGO_DEFECT_REPORT_RETURN_URL = "https://vts.partner.example.invalid/maintenancecargo/cargo-defect-report/return";
    static final String VTS_CARGO_ENGINE_RUN_QUOTE_URL = "https://vts.partner.example.invalid/maintenancecargo/cargo-engine-run/quote";

    public String lodgeCargoDefectReportReturn(String caseId) {
        return post(VTS_CARGO_DEFECT_REPORT_RETURN_URL, "cargodefectreport:" + caseId);
    }

    public String fetchCargoEngineRunQuote(String caseId) {
        return post(VTS_CARGO_ENGINE_RUN_QUOTE_URL, "cargoenginerun:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
