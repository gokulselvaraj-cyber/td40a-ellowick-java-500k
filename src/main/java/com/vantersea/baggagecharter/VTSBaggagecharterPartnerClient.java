package com.vantersea.baggagecharter;

/** Calls a partner system about baggagecharter records; the called service is not in this repository. */
public final class VTSBaggagecharterPartnerClient {
    static final String VTS_CHARTER_CLAIM_TICKET_RETURN_URL = "https://vts.partner.example.invalid/baggagecharter/charter-claim-ticket/return";
    static final String VTS_CHARTER_TRANSFER_BAG_QUOTE_URL = "https://vts.partner.example.invalid/baggagecharter/charter-transfer-bag/quote";

    public String lodgeCharterClaimTicketReturn(String caseId) {
        return post(VTS_CHARTER_CLAIM_TICKET_RETURN_URL, "charterclaimticket:" + caseId);
    }

    public String fetchCharterTransferBagQuote(String caseId) {
        return post(VTS_CHARTER_TRANSFER_BAG_QUOTE_URL, "chartertransferbag:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
