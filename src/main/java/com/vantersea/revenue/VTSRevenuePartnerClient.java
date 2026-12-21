package com.vantersea.revenue;

/** Calls a partner system about revenue records; the called service is not in this repository. */
public final class VTSRevenuePartnerClient {
    static final String VTS_COMMISSION_STATEMENT_CLEARANCE_URL = "https://vts.partner.example.invalid/revenue/commission-statement/clearance";
    static final String VTS_CURRENCY_RATE_NOTICE_URL = "https://vts.partner.example.invalid/revenue/currency-rate/notice";

    public String requestCommissionStatementClearance(String caseId) {
        return post(VTS_COMMISSION_STATEMENT_CLEARANCE_URL, "commissionstatement:" + caseId);
    }

    public String sendCurrencyRateNotice(String caseId) {
        return post(VTS_CURRENCY_RATE_NOTICE_URL, "currencyrate:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
