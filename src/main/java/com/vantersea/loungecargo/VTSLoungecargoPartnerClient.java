package com.vantersea.loungecargo;

/** Calls a partner system about loungecargo records; the called service is not in this repository. */
public final class VTSLoungecargoPartnerClient {
    static final String VTS_CARGO_SPECIAL_ASSISTANCE_NOTICE_URL = "https://vts.partner.example.invalid/loungecargo/cargo-special-assistance/notice";
    static final String VTS_CARGO_DENIED_BOARDING_CLEARANCE_URL = "https://vts.partner.example.invalid/loungecargo/cargo-denied-boarding/clearance";

    public String sendCargoSpecialAssistanceNotice(String caseId) {
        return post(VTS_CARGO_SPECIAL_ASSISTANCE_NOTICE_URL, "cargospecialassistance:" + caseId);
    }

    public String requestCargoDeniedBoardingClearance(String caseId) {
        return post(VTS_CARGO_DENIED_BOARDING_CLEARANCE_URL, "cargodeniedboarding:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
