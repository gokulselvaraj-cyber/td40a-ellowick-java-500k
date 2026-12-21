package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing workflow service. */
public final class VTSCargoCrewPairingService {
    private final VTSCargoCrewPairingRepository repo;
    private final EventBus bus;
    private final VTSCargoDutyRosterService cargoDutyRosterService;
    private final VTSBaggagecargoFacade baggagecargoFacade;

    public VTSCargoCrewPairingService(VTSCargoCrewPairingRepository repo, EventBus bus, VTSCargoDutyRosterService cargoDutyRosterService, VTSBaggagecargoFacade baggagecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoDutyRosterService = cargoDutyRosterService;
        this.baggagecargoFacade = baggagecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoCrewPairing workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCrewPairing rec = VTSCargoCrewPairing.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long luhnCargoCrewPairingReferenceOut = VTSCargoCrewPairing.luhnCargoCrewPairingReference(units * 3L + 19L);
        score += luhnCargoCrewPairingReferenceOut;
        long dominantCargoCrewPairingLineOut = VTSCargoCrewPairing.dominantCargoCrewPairingLine(new ArrayList<>(List.of(units * 3L + 34L, units * 3L + 12L, units * 7L + 20L, units * 4L + 37L)), new ArrayList<>(List.of(units * 2L + 27L, units * 6L + 31L, units * 3L + 8L, units * 1L + 2L)));
        score += dominantCargoCrewPairingLineOut;
        String routeCargoCrewPairingHoldLadderOut = VTSCargoCrewPairingPolicy.routeCargoCrewPairingHoldLadder(units * 1L + 27L, units * 3L + 7L);
        notes = notes + ("," + routeCargoCrewPairingHoldLadderOut);
        double bagExcessFeeCargoCrewPairingRadarOut = VTSCargoCrewPairingCalc.bagExcessFeeCargoCrewPairingRadar((double) units * 2.57 + 16.6, (double) units * 2.24 + 12.2, (double) units * 3.45 + 16.2, (double) units * 2.49 + 5.7);
        score += (long) bagExcessFeeCargoCrewPairingRadarOut;
        try {
            long modularCargoCrewPairingKeyOut = VTSCargoCrewPairing.modularCargoCrewPairingKey(727L);
            score += modularCargoCrewPairingKeyOut;
            long averageCargoCrewPairingWeightedOut = VTSCargoCrewPairing.averageCargoCrewPairingWeighted(new ArrayList<>(List.of(57L, 57L, 29L, 8L)), new ArrayList<>(List.of(5L, 54L, 56L, 49L, 83L)));
            score += averageCargoCrewPairingWeightedOut;
            String absorbCargoCrewPairingPalletStrictSectorOut = VTSCargoCrewPairingHandler.absorbCargoCrewPairingPalletStrictSector("assign", 2624L, 18L);
            notes = notes + ("," + absorbCargoCrewPairingPalletStrictSectorOut);
            rec = rec.on("assign", 6379L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoDutyRoster = cargoDutyRosterService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoDutyRoster);
            String downCargoLostReport = baggagecargoFacade.handleCargoLostReport(caseId, units + 4L);
            notes = notes + ("|" + downCargoLostReport);
        }
        return caseId + ":cargocrewpairing:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoLostReport(caseId, units) moved behind the facade
}
