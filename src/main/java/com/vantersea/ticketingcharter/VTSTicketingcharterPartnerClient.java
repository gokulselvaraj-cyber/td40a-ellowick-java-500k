package com.vantersea.ticketingcharter;

/** Calls a partner system about ticketingcharter records; the called service is not in this repository. */
public final class VTSTicketingcharterPartnerClient {
    static final String VTS_CHARTER_FARE_QUOTE_QUOTE_URL = "https://vts.partner.example.invalid/ticketingcharter/charter-fare-quote/quote";
    static final String VTS_CHARTER_SEAT_MAP_RETURN_URL = "https://vts.partner.example.invalid/ticketingcharter/charter-seat-map/return";

    public String fetchCharterFareQuoteQuote(String caseId) {
        return post(VTS_CHARTER_FARE_QUOTE_QUOTE_URL, "charterfarequote:" + caseId);
    }

    public String lodgeCharterSeatMapReturn(String caseId) {
        return post(VTS_CHARTER_SEAT_MAP_RETURN_URL, "charterseatmap:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
