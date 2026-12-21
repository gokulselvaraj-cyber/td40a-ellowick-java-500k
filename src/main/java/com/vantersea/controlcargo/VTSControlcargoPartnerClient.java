package com.vantersea.controlcargo;

/** Calls a partner system about controlcargo records; the called service is not in this repository. */
public final class VTSControlcargoPartnerClient {
    static final String VTS_CARGO_WEATHER_BRIEF_RATE_URL = "https://vts.partner.example.invalid/controlcargo/cargo-weather-brief/rate";
    static final String VTS_CARGO_DIVERSION_CASE_EXTRACT_URL = "https://vts.partner.example.invalid/controlcargo/cargo-diversion-case/extract";

    public String pullCargoWeatherBriefRate(String caseId) {
        return post(VTS_CARGO_WEATHER_BRIEF_RATE_URL, "cargoweatherbrief:" + caseId);
    }

    public String pushCargoDiversionCaseExtract(String caseId) {
        return post(VTS_CARGO_DIVERSION_CASE_EXTRACT_URL, "cargodiversioncase:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
