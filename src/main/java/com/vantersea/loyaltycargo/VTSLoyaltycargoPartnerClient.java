package com.vantersea.loyaltycargo;

/** Calls a partner system about loyaltycargo records; the called service is not in this repository. */
public final class VTSLoyaltycargoPartnerClient {
    static final String VTS_CARGO_MILEAGE_ACCRUAL_EXTRACT_URL = "https://vts.partner.example.invalid/loyaltycargo/cargo-mileage-accrual/extract";
    static final String VTS_CARGO_TIER_REVIEW_RATE_URL = "https://vts.partner.example.invalid/loyaltycargo/cargo-tier-review/rate";

    public String pushCargoMileageAccrualExtract(String caseId) {
        return post(VTS_CARGO_MILEAGE_ACCRUAL_EXTRACT_URL, "cargomileageaccrual:" + caseId);
    }

    public String pullCargoTierReviewRate(String caseId) {
        return post(VTS_CARGO_TIER_REVIEW_RATE_URL, "cargotierreview:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
