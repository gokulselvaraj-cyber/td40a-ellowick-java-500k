package com.vantersea.maintenance;

/** Calls a partner system about maintenance records; the called service is not in this repository. */
public final class VTSMaintenancePartnerClient {
    static final String VTS_DEFECT_REPORT_NOTICE_URL = "https://vts.partner.example.invalid/maintenance/defect-report/notice";
    static final String VTS_ENGINE_RUN_CLEARANCE_URL = "https://vts.partner.example.invalid/maintenance/engine-run/clearance";

    public String sendDefectReportNotice(String caseId) {
        return post(VTS_DEFECT_REPORT_NOTICE_URL, "defectreport:" + caseId);
    }

    public String requestEngineRunClearance(String caseId) {
        return post(VTS_ENGINE_RUN_CLEARANCE_URL, "enginerun:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
