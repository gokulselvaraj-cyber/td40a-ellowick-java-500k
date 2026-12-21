package com.vantersea.controlcharter;

/** Calls a partner system about controlcharter records; the called service is not in this repository. */
public final class VTSControlcharterPartnerClient {
    static final String VTS_CHARTER_WEATHER_BRIEF_CLEARANCE_URL = "https://vts.partner.example.invalid/controlcharter/charter-weather-brief/clearance";
    static final String VTS_CHARTER_DIVERSION_CASE_NOTICE_URL = "https://vts.partner.example.invalid/controlcharter/charter-diversion-case/notice";

    public String requestCharterWeatherBriefClearance(String caseId) {
        return post(VTS_CHARTER_WEATHER_BRIEF_CLEARANCE_URL, "charterweatherbrief:" + caseId);
    }

    public String sendCharterDiversionCaseNotice(String caseId) {
        return post(VTS_CHARTER_DIVERSION_CASE_NOTICE_URL, "charterdiversioncase:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
