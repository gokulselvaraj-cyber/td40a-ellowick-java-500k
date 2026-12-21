package com.vantersea.loungecharter;

/** Calls a partner system about loungecharter records; the called service is not in this repository. */
public final class VTSLoungecharterPartnerClient {
    static final String VTS_CHARTER_SPECIAL_ASSISTANCE_RETURN_URL = "https://vts.partner.example.invalid/loungecharter/charter-special-assistance/return";
    static final String VTS_CHARTER_DENIED_BOARDING_QUOTE_URL = "https://vts.partner.example.invalid/loungecharter/charter-denied-boarding/quote";

    public String lodgeCharterSpecialAssistanceReturn(String caseId) {
        return post(VTS_CHARTER_SPECIAL_ASSISTANCE_RETURN_URL, "charterspecialassistance:" + caseId);
    }

    public String fetchCharterDeniedBoardingQuote(String caseId) {
        return post(VTS_CHARTER_DENIED_BOARDING_QUOTE_URL, "charterdeniedboarding:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
