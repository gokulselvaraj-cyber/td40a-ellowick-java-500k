package com.vantersea.revenuecargo;

/** Calls a partner system about revenuecargo records; the called service is not in this repository. */
public final class VTSRevenuecargoPartnerClient {
    static final String VTS_CARGO_COMMISSION_STATEMENT_QUOTE_URL = "https://vts.partner.example.invalid/revenuecargo/cargo-commission-statement/quote";
    static final String VTS_CARGO_CURRENCY_RATE_RETURN_URL = "https://vts.partner.example.invalid/revenuecargo/cargo-currency-rate/return";

    public String fetchCargoCommissionStatementQuote(String caseId) {
        return post(VTS_CARGO_COMMISSION_STATEMENT_QUOTE_URL, "cargocommissionstatement:" + caseId);
    }

    public String lodgeCargoCurrencyRateReturn(String caseId) {
        return post(VTS_CARGO_CURRENCY_RATE_RETURN_URL, "cargocurrencyrate:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
