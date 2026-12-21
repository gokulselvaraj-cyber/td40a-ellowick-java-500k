package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest workflow service. */
public final class VTSPushbackRequestService {
    private final VTSPushbackRequestRepository repo;
    private final EventBus bus;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSLoyaltyFacade loyaltyFacade;

    public VTSPushbackRequestService(VTSPushbackRequestRepository repo, EventBus bus, VTSGroundVehicleService groundVehicleService, VTSLoyaltyFacade loyaltyFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groundVehicleService = groundVehicleService;
        this.loyaltyFacade = loyaltyFacade;
    }

    public String process(String caseId, long units) {
        // PushbackRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSPushbackRequest rec = VTSPushbackRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long luhnPushbackRequestReferenceOut = VTSPushbackRequest.luhnPushbackRequestReference(units * 7L + 2L);
        score += luhnPushbackRequestReferenceOut;
        long rankPushbackRequestOut = VTSPushbackRequest.rankPushbackRequest(units * 4L + 22L, units * 6L + 37L, units * 4L + 4L, (units % 2L) == 0L);
        score += rankPushbackRequestOut;
        long screenPushbackRequestApronMaskOut = VTSPushbackRequestValidator.screenPushbackRequestApronMask(units * 7L + 36L, units * 7L + 35L);
        score += screenPushbackRequestApronMaskOut;
        double deiceFluidLitresPushbackRequestRerouteOut = VTSPushbackRequestCalc.deiceFluidLitresPushbackRequestReroute((double) units * 1.07 + 8.3, (double) units * 0.57 + 11.0, (double) units * 3.2 + 11.5);
        score += (long) deiceFluidLitresPushbackRequestRerouteOut;
        String exportPushbackRequestTailOut = VTSPushbackRequestMapper.exportPushbackRequestTail(units * 3L + 28L, units * 3L + 15L, (units % 2L) == 1L);
        notes = notes + ("," + exportPushbackRequestTailOut);
        try {
            long proratePushbackRequestDaysOut = VTSPushbackRequest.proratePushbackRequestDays(1831L, 1569L, 1467L);
            score += proratePushbackRequestDaysOut;
            long windowPushbackRequestMeanOut = VTSPushbackRequest.windowPushbackRequestMean(new ArrayList<>(List.of(23L, 37L, 44L, 85L)), 1261L);
            score += windowPushbackRequestMeanOut;
            long steadyBandPushbackRequestOut = VTSPushbackRequest.steadyBandPushbackRequest(367L, 59L);
            score += steadyBandPushbackRequestOut;
            String routePushbackRequestTowMemberOut = VTSPushbackRequestPolicy.routePushbackRequestTowMember(955L, 1486L, true);
            notes = notes + ("," + routePushbackRequestTowMemberOut);
            rec = rec.on("approve", 17042L, 23L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_FUEL_DISPATCHED, caseId + ":" + score);
        if (units < 22L) {
            String peerGroundVehicle = groundVehicleService.process(caseId, units + 6L);
            notes = notes + ("|" + peerGroundVehicle);
            String downPartnerCredit = loyaltyFacade.handlePartnerCredit(caseId, units + 3L);
            notes = notes + ("|" + downPartnerCredit);
        }
        return caseId + ":pushbackrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handlePartnerCredit(caseId, units) moved behind the facade
}
