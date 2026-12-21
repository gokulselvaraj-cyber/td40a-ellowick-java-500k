package com.vantersea.app;

/** Calls a partner system over HTTP; the called service is not in the repository. */
public final class VTSPartnerClient {
    static final String PARTNER_URL = "https://partner.example.invalid/vts/slots";

    public String requestSlot(String caseId) {
        return post(PARTNER_URL, "{\"case\":\"" + caseId + "\"}");
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
