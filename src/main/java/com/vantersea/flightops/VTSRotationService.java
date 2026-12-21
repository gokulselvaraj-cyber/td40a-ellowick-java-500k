package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** Rotation workflow service. */
public final class VTSRotationService {
    private final VTSRotationRepository repo;
    private final EventBus bus;
    private final VTSAircraftService aircraftService;
    private final VTSGateAssignmentService gateAssignmentService;
    private final VTSCrewFacade crewFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSRotationService(VTSRotationRepository repo, EventBus bus, VTSAircraftService aircraftService, VTSGateAssignmentService gateAssignmentService, VTSCrewFacade crewFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.aircraftService = aircraftService;
        this.gateAssignmentService = gateAssignmentService;
        this.crewFacade = crewFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // Rotation workflow: derive, validate rules, persist, publish, hand over downstream
        VTSRotation rec = VTSRotation.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bandIndexRotationOut = VTSRotation.bandIndexRotation(units * 6L + 36L, new ArrayList<>(List.of(units * 7L + 6L, units * 8L + 10L, units * 4L + 28L, units * 5L + 34L)));
        score += bandIndexRotationOut;
        long bucketRotationOut = VTSRotation.bucketRotation(units * 2L + 15L, units * 3L + 24L);
        score += bucketRotationOut;
        long weighRotationAgingOut = VTSRotation.weighRotationAging(units * 8L + 18L, units * 5L + 33L);
        score += weighRotationAgingOut;
        double yieldPerMileRotationCouponOut = VTSRotationCalc.yieldPerMileRotationCoupon((double) units * 3.23 + 18.9, (double) units * 3.14 + 6.6);
        score += (long) yieldPerMileRotationCouponOut;
        String exportRotationConnectOut = VTSRotationMapper.exportRotationConnect((units % 2L) == 1L, caseId + "-c", units * 1L + 35L);
        notes = notes + ("," + exportRotationConnectOut);
        String absorbRotationLoungeOut = VTSRotationHandler.absorbRotationLounge(caseId + "-a", units * 4L + 25L);
        notes = notes + ("," + absorbRotationLoungeOut);
        try {
            String hysteresisRotationOut = VTSRotation.hysteresisRotation(2868L, "ops");
            notes = notes + ("," + hysteresisRotationOut);
            long cappedAverageRotationOut = VTSRotation.cappedAverageRotation(new ArrayList<>(List.of(46L, 7L, 11L)), new ArrayList<>(List.of(75L, 42L, 48L, 23L)));
            score += cappedAverageRotationOut;
            long trendRotationOutlookOut = VTSRotation.trendRotationOutlook(new ArrayList<>(List.of(88L, 8L, 43L)), 316L);
            score += trendRotationOutlookOut;
            String validateRotationCrewNotesOut = VTSRotationValidator.validateRotationCrewNotes(134L, 1003L);
            notes = notes + ("," + validateRotationCrewNotesOut);
            String rateRotationLoungeTreeOut = VTSRotationPolicy.rateRotationLoungeTree(815L, 1492L, 1953L);
            notes = notes + ("," + rateRotationLoungeTreeOut);
            rec = rec.on("release", 15830L, 10L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_FLIGHT_DELAYED, caseId + ":" + score);
        if (units < 22L) {
            String peerAircraft = aircraftService.process(caseId, units + 8L);
            notes = notes + ("|" + peerAircraft);
            String peerGateAssignment = gateAssignmentService.process(caseId, units + 9L);
            notes = notes + ("|" + peerGateAssignment);
            String downCrewMember = crewFacade.handleCrewMember(caseId, units + 4L);
            notes = notes + ("|" + downCrewMember);
            String downCharterYieldTarget = revenuecharterFacade.handleCharterYieldTarget(caseId, units + 5L);
            notes = notes + ("|" + downCharterYieldTarget);
        }
        return caseId + ":rotation:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleCrewMember(caseId, units) moved behind the facade
}
