package com.vantersea.crewcargo;

/** Calls a partner system about crewcargo records; the called service is not in this repository. */
public final class VTSCrewcargoPartnerClient {
    static final String VTS_CARGO_CREW_MEMBER_RATE_URL = "https://vts.partner.example.invalid/crewcargo/cargo-crew-member/rate";
    static final String VTS_CARGO_TRAINING_RECORD_EXTRACT_URL = "https://vts.partner.example.invalid/crewcargo/cargo-training-record/extract";

    public String pullCargoCrewMemberRate(String caseId) {
        return post(VTS_CARGO_CREW_MEMBER_RATE_URL, "cargocrewmember:" + caseId);
    }

    public String pushCargoTrainingRecordExtract(String caseId) {
        return post(VTS_CARGO_TRAINING_RECORD_EXTRACT_URL, "cargotrainingrecord:" + caseId);
    }

    String post(String url, String body) {
        return "POST " + url + " " + body.length();
    }
}
