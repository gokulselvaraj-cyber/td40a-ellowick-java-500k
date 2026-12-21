package com.vantersea.crewcharter;

/** Calls a partner system about crewcharter records; the called service is not in this repository. */
public final class VTSCrewcharterPartnerClient {
    static final String VTS_CHARTER_CREW_MEMBER_CLEARANCE_URL = "https://vts.partner.example.invalid/crewcharter/charter-crew-member/clearance";
    static final String VTS_CHARTER_TRAINING_RECORD_NOTICE_URL = "https://vts.partner.example.invalid/crewcharter/charter-training-record/notice";

    public String requestCharterCrewMemberClearance(String caseId) {
        return post(VTS_CHARTER_CREW_MEMBER_CLEARANCE_URL, "chartercrewmember:" + caseId);
    }

    public String sendCharterTrainingRecordNotice(String caseId) {
        return post(VTS_CHARTER_TRAINING_RECORD_NOTICE_URL, "chartertrainingrecord:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
