package com.vantersea.ticketingcargo;

/** Calls a partner system about ticketingcargo records; the called service is not in this repository. */
public final class VTSTicketingcargoPartnerClient {
    static final String VTS_CARGO_FARE_QUOTE_CLEARANCE_URL = "https://vts.partner.example.invalid/ticketingcargo/cargo-fare-quote/clearance";
    static final String VTS_CARGO_SEAT_MAP_NOTICE_URL = "https://vts.partner.example.invalid/ticketingcargo/cargo-seat-map/notice";

    public String requestCargoFareQuoteClearance(String caseId) {
        return post(VTS_CARGO_FARE_QUOTE_CLEARANCE_URL, "cargofarequote:" + caseId);
    }

    public String sendCargoSeatMapNotice(String caseId) {
        return post(VTS_CARGO_SEAT_MAP_NOTICE_URL, "cargoseatmap:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
