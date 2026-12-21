package com.vantersea.control;

/** Calls a partner system about control records; the called service is not in this repository. */
public final class VTSControlPartnerClient {
    static final String VTS_WEATHER_BRIEF_QUOTE_URL = "https://vts.partner.example.invalid/control/weather-brief/quote";
    static final String VTS_DIVERSION_CASE_RETURN_URL = "https://vts.partner.example.invalid/control/diversion-case/return";

    public String fetchWeatherBriefQuote(String caseId) {
        return post(VTS_WEATHER_BRIEF_QUOTE_URL, "weatherbrief:" + caseId);
    }

    public String lodgeDiversionCaseReturn(String caseId) {
        return post(VTS_DIVERSION_CASE_RETURN_URL, "diversioncase:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
