package com.vantersea.crew;

/** Rates a DutyRoster: one method asks the rating service (another repository), one stays in process. */
public final class VTSCrewRemoteRating {
    private final VTSCrewFacade facade;

    public VTSCrewRemoteRating(VTSCrewFacade facade) {
        this.facade = facade;
    }
    static final String RATING_SERVICE_URL = "http://rating-service.vts.example.invalid/v1/duty-roster/rate";

    public String rateRemotely(String caseId) {
        return get(RATING_SERVICE_URL + "?case=" + caseId);
    }

    public String rateLocally(String caseId) {
        return facade.handleDutyRoster(caseId, 6L);
    }

    String get(String url) {
        return "GET " + url;
    }
}
