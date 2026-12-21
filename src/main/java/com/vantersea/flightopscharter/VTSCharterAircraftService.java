package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft workflow service. */
public final class VTSCharterAircraftService {
    private final VTSCharterAircraftRepository repo;
    private final EventBus bus;
    private final VTSCharterGateAssignmentService charterGateAssignmentService;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSCharterAircraftService(VTSCharterAircraftRepository repo, EventBus bus, VTSCharterGateAssignmentService charterGateAssignmentService, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGateAssignmentService = charterGateAssignmentService;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterAircraft workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterAircraft rec = VTSCharterAircraft.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bestOfferCharterAircraftOut = VTSCharterAircraft.bestOfferCharterAircraft(units * 9L + 21L, units * 7L + 21L, (units % 2L) == 1L);
        score += bestOfferCharterAircraftOut;
        long freeUnitCharterAircraftOut = VTSCharterAircraft.freeUnitCharterAircraft(units * 2L + 38L, units * 3L + 4L);
        score += freeUnitCharterAircraftOut;
        double crewDutyHoursCharterAircraftTaxiOut = VTSCharterAircraftCalc.crewDutyHoursCharterAircraftTaxi((double) units * 3.13 + 2.3, (double) units * 2.34 + 20.8, (double) units * 1.96 + 20.1);
        score += (long) crewDutyHoursCharterAircraftTaxiOut;
        String snapshotCharterAircraftLoadOut = VTSCharterAircraftMapper.snapshotCharterAircraftLoad(units * 8L + 40L, caseId + "-d");
        notes = notes + ("," + snapshotCharterAircraftLoadOut);
        try {
            long quoteCharterAircraftGalleyWeightOut = VTSCharterAircraft.quoteCharterAircraftGalleyWeight(671L);
            score += quoteCharterAircraftGalleyWeightOut;
            long pointsLoadingCharterAircraftOut = VTSCharterAircraft.pointsLoadingCharterAircraft(1157L, 2127L);
            score += pointsLoadingCharterAircraftOut;
            long steadyBandCharterAircraftOut = VTSCharterAircraft.steadyBandCharterAircraft(1090L, 2986L);
            score += steadyBandCharterAircraftOut;
            boolean validateCharterAircraftPushbackOkOut = VTSCharterAircraftValidator.validateCharterAircraftPushbackOk(2966L, 2076L);
            if (validateCharterAircraftPushbackOkOut) score += 1L;
            rec = rec.on("ground", 34209L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_FLIGHT_DELAYED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterGateAssignment = charterGateAssignmentService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterGateAssignment);
            String downCharterDutyRoster = crewcharterFacade.handleCharterDutyRoster(caseId, units + 8L);
            notes = notes + ("|" + downCharterDutyRoster);
        }
        return caseId + ":charteraircraft:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterDutyRoster(caseId, units) moved behind the facade
}
