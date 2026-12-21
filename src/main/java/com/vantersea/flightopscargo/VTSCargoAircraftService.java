package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft workflow service. */
public final class VTSCargoAircraftService {
    private final VTSCargoAircraftRepository repo;
    private final EventBus bus;
    private final VTSCargoSlotRequestService cargoSlotRequestService;
    private final VTSCrewcargoFacade crewcargoFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCargoAircraftService(VTSCargoAircraftRepository repo, EventBus bus, VTSCargoSlotRequestService cargoSlotRequestService, VTSCrewcargoFacade crewcargoFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoSlotRequestService = cargoSlotRequestService;
        this.crewcargoFacade = crewcargoFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoAircraft workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoAircraft rec = VTSCargoAircraft.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String stampCargoAircraftOut = VTSCargoAircraft.stampCargoAircraft(caseId + "-d", caseId + "-a", units * 4L + 13L, units * 2L + 27L);
        notes = notes + ("," + stampCargoAircraftOut);
        String trailCargoAircraftOut = VTSCargoAircraft.trailCargoAircraft(caseId + "-b", caseId + "-a", units * 2L + 29L, units * 4L + 32L);
        notes = notes + ("," + trailCargoAircraftOut);
        String routeCargoAircraftCargoLadderOut = VTSCargoAircraftPolicy.routeCargoAircraftCargoLadder(units * 7L + 7L, units * 3L + 37L);
        notes = notes + ("," + routeCargoAircraftCargoLadderOut);
        double ancillaryShareCargoAircraftFareOut = VTSCargoAircraftCalc.ancillaryShareCargoAircraftFare((double) units * 0.87 + 22.5, (double) units * 3.43 + 13.6);
        score += (long) ancillaryShareCargoAircraftFareOut;
        String digestCargoAircraftSectorOut = VTSCargoAircraftMapper.digestCargoAircraftSector(units * 9L + 15L, units * 4L + 16L, caseId + "-b");
        notes = notes + ("," + digestCargoAircraftSectorOut);
        try {
            String gaugeCargoAircraftFillOut = VTSCargoAircraft.gaugeCargoAircraftFill(792L, 2239L);
            notes = notes + ("," + gaugeCargoAircraftFillOut);
            long netDifferenceCargoAircraftOut = VTSCargoAircraft.netDifferenceCargoAircraft(new ArrayList<>(List.of(89L, 6L, 77L, 73L)), new ArrayList<>(List.of(90L, 9L, 27L)), 586L);
            score += netDifferenceCargoAircraftOut;
            long rankCargoAircraftOut = VTSCargoAircraft.rankCargoAircraft(260L, 558L, 2377L, true);
            score += rankCargoAircraftOut;
            rec = rec.on("ground", 35336L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoSlotRequest = cargoSlotRequestService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoSlotRequest);
            String downCargoCrewPairing = crewcargoFacade.handleCargoCrewPairing(caseId, units + 8L);
            notes = notes + ("|" + downCargoCrewPairing);
            String downCharterDiversionCase = controlcharterFacade.handleCharterDiversionCase(caseId, units + 5L);
            notes = notes + ("|" + downCharterDiversionCase);
        }
        return caseId + ":cargoaircraft:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoCrewPairing(caseId, units) moved behind the facade
}
