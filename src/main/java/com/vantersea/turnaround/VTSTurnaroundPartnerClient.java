package com.vantersea.turnaround;

/** Calls a partner system about turnaround records; the called service is not in this repository. */
public final class VTSTurnaroundPartnerClient {
    static final String VTS_FUEL_ORDER_CLEARANCE_URL = "https://vts.partner.example.invalid/turnaround/fuel-order/clearance";
    static final String VTS_DEICING_JOB_NOTICE_URL = "https://vts.partner.example.invalid/turnaround/deicing-job/notice";

    public String requestFuelOrderClearance(String caseId) {
        return post(VTS_FUEL_ORDER_CLEARANCE_URL, "fuelorder:" + caseId);
    }

    public String sendDeicingJobNotice(String caseId) {
        return post(VTS_DEICING_JOB_NOTICE_URL, "deicingjob:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
