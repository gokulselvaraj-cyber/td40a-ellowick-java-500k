package com.vantersea.turnaroundcharter;

/** Calls a partner system about turnaroundcharter records; the called service is not in this repository. */
public final class VTSTurnaroundcharterPartnerClient {
    static final String VTS_CHARTER_FUEL_ORDER_RATE_URL = "https://vts.partner.example.invalid/turnaroundcharter/charter-fuel-order/rate";
    static final String VTS_CHARTER_DEICING_JOB_EXTRACT_URL = "https://vts.partner.example.invalid/turnaroundcharter/charter-deicing-job/extract";

    public String pullCharterFuelOrderRate(String caseId) {
        return post(VTS_CHARTER_FUEL_ORDER_RATE_URL, "charterfuelorder:" + caseId);
    }

    public String pushCharterDeicingJobExtract(String caseId) {
        return post(VTS_CHARTER_DEICING_JOB_EXTRACT_URL, "charterdeicingjob:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
