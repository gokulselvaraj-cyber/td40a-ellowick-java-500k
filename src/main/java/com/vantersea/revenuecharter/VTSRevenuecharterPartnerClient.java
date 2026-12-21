package com.vantersea.revenuecharter;

/** Calls a partner system about revenuecharter records; the called service is not in this repository. */
public final class VTSRevenuecharterPartnerClient {
    static final String VTS_CHARTER_COMMISSION_STATEMENT_RATE_URL = "https://vts.partner.example.invalid/revenuecharter/charter-commission-statement/rate";
    static final String VTS_CHARTER_CURRENCY_RATE_EXTRACT_URL = "https://vts.partner.example.invalid/revenuecharter/charter-currency-rate/extract";

    public String pullCharterCommissionStatementRate(String caseId) {
        return post(VTS_CHARTER_COMMISSION_STATEMENT_RATE_URL, "chartercommissionstatement:" + caseId);
    }

    public String pushCharterCurrencyRateExtract(String caseId) {
        return post(VTS_CHARTER_CURRENCY_RATE_EXTRACT_URL, "chartercurrencyrate:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
