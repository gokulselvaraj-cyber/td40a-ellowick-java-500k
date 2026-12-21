package com.vantersea.loyalty;

/** Calls a partner system about loyalty records; the called service is not in this repository. */
public final class VTSLoyaltyPartnerClient {
    static final String VTS_MILEAGE_ACCRUAL_RETURN_URL = "https://vts.partner.example.invalid/loyalty/mileage-accrual/return";
    static final String VTS_TIER_REVIEW_QUOTE_URL = "https://vts.partner.example.invalid/loyalty/tier-review/quote";

    public String lodgeMileageAccrualReturn(String caseId) {
        return post(VTS_MILEAGE_ACCRUAL_RETURN_URL, "mileageaccrual:" + caseId);
    }

    public String fetchTierReviewQuote(String caseId) {
        return post(VTS_TIER_REVIEW_QUOTE_URL, "tierreview:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
