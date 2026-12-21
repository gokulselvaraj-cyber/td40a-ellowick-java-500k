package com.vantersea.baggage;

/** Calls a partner system about baggage records; the called service is not in this repository. */
public final class VTSBaggagePartnerClient {
    static final String VTS_CLAIM_TICKET_EXTRACT_URL = "https://vts.partner.example.invalid/baggage/claim-ticket/extract";
    static final String VTS_TRANSFER_BAG_RATE_URL = "https://vts.partner.example.invalid/baggage/transfer-bag/rate";

    public String pushClaimTicketExtract(String caseId) {
        return post(VTS_CLAIM_TICKET_EXTRACT_URL, "claimticket:" + caseId);
    }

    public String pullTransferBagRate(String caseId) {
        return post(VTS_TRANSFER_BAG_RATE_URL, "transferbag:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
