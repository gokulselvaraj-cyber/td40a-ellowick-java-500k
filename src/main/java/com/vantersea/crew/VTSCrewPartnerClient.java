package com.vantersea.crew;

/** Calls a partner system about crew records; the called service is not in this repository. */
public final class VTSCrewPartnerClient {
    static final String VTS_CREW_MEMBER_QUOTE_URL = "https://vts.partner.example.invalid/crew/crew-member/quote";
    static final String VTS_TRAINING_RECORD_RETURN_URL = "https://vts.partner.example.invalid/crew/training-record/return";

    public String fetchCrewMemberQuote(String caseId) {
        return post(VTS_CREW_MEMBER_QUOTE_URL, "crewmember:" + caseId);
    }

    public String lodgeTrainingRecordReturn(String caseId) {
        return post(VTS_TRAINING_RECORD_RETURN_URL, "trainingrecord:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
