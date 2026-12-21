package com.vantersea.loyaltycharter;

/** Calls a partner system about loyaltycharter records; the called service is not in this repository. */
public final class VTSLoyaltycharterPartnerClient {
    static final String VTS_CHARTER_MILEAGE_ACCRUAL_NOTICE_URL = "https://vts.partner.example.invalid/loyaltycharter/charter-mileage-accrual/notice";
    static final String VTS_CHARTER_TIER_REVIEW_CLEARANCE_URL = "https://vts.partner.example.invalid/loyaltycharter/charter-tier-review/clearance";

    public String sendCharterMileageAccrualNotice(String caseId) {
        return post(VTS_CHARTER_MILEAGE_ACCRUAL_NOTICE_URL, "chartermileageaccrual:" + caseId);
    }

    public String requestCharterTierReviewClearance(String caseId) {
        return post(VTS_CHARTER_TIER_REVIEW_CLEARANCE_URL, "chartertierreview:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
