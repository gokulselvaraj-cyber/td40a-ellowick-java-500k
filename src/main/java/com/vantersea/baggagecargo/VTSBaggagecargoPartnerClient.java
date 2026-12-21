package com.vantersea.baggagecargo;

/** Calls a partner system about baggagecargo records; the called service is not in this repository. */
public final class VTSBaggagecargoPartnerClient {
    static final String VTS_CARGO_CLAIM_TICKET_NOTICE_URL = "https://vts.partner.example.invalid/baggagecargo/cargo-claim-ticket/notice";
    static final String VTS_CARGO_TRANSFER_BAG_CLEARANCE_URL = "https://vts.partner.example.invalid/baggagecargo/cargo-transfer-bag/clearance";

    public String sendCargoClaimTicketNotice(String caseId) {
        return post(VTS_CARGO_CLAIM_TICKET_NOTICE_URL, "cargoclaimticket:" + caseId);
    }

    public String requestCargoTransferBagClearance(String caseId) {
        return post(VTS_CARGO_TRANSFER_BAG_CLEARANCE_URL, "cargotransferbag:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
