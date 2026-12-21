package com.vantersea.maintenancecharter;

/** Calls a partner system about maintenancecharter records; the called service is not in this repository. */
public final class VTSMaintenancecharterPartnerClient {
    static final String VTS_CHARTER_DEFECT_REPORT_EXTRACT_URL = "https://vts.partner.example.invalid/maintenancecharter/charter-defect-report/extract";
    static final String VTS_CHARTER_ENGINE_RUN_RATE_URL = "https://vts.partner.example.invalid/maintenancecharter/charter-engine-run/rate";

    public String pushCharterDefectReportExtract(String caseId) {
        return post(VTS_CHARTER_DEFECT_REPORT_EXTRACT_URL, "charterdefectreport:" + caseId);
    }

    public String pullCharterEngineRunRate(String caseId) {
        return post(VTS_CHARTER_ENGINE_RUN_RATE_URL, "charterenginerun:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
