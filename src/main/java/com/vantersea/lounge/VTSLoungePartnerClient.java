package com.vantersea.lounge;

/** Calls a partner system about lounge records; the called service is not in this repository. */
public final class VTSLoungePartnerClient {
    static final String VTS_SPECIAL_ASSISTANCE_EXTRACT_URL = "https://vts.partner.example.invalid/lounge/special-assistance/extract";
    static final String VTS_DENIED_BOARDING_RATE_URL = "https://vts.partner.example.invalid/lounge/denied-boarding/rate";

    public String pushSpecialAssistanceExtract(String caseId) {
        return post(VTS_SPECIAL_ASSISTANCE_EXTRACT_URL, "specialassistance:" + caseId);
    }

    public String pullDeniedBoardingRate(String caseId) {
        return post(VTS_DENIED_BOARDING_RATE_URL, "deniedboarding:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
