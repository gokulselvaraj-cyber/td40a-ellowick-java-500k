package com.vantersea.ticketing;

/** Calls a partner system about ticketing records; the called service is not in this repository. */
public final class VTSTicketingPartnerClient {
    static final String VTS_FARE_QUOTE_RATE_URL = "https://vts.partner.example.invalid/ticketing/fare-quote/rate";
    static final String VTS_SEAT_MAP_EXTRACT_URL = "https://vts.partner.example.invalid/ticketing/seat-map/extract";

    public String pullFareQuoteRate(String caseId) {
        return post(VTS_FARE_QUOTE_RATE_URL, "farequote:" + caseId);
    }

    public String pushSeatMapExtract(String caseId) {
        return post(VTS_SEAT_MAP_EXTRACT_URL, "seatmap:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
