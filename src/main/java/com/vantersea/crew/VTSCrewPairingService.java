package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing workflow service. */
public final class VTSCrewPairingService {
    private final VTSCrewPairingRepository repo;
    private final EventBus bus;
    private final VTSDutyRosterService dutyRosterService;
    private final VTSBaggageFacade baggageFacade;

    public VTSCrewPairingService(VTSCrewPairingRepository repo, EventBus bus, VTSDutyRosterService dutyRosterService, VTSBaggageFacade baggageFacade) {
        this.repo = repo;
        this.bus = bus;
        this.dutyRosterService = dutyRosterService;
        this.baggageFacade = baggageFacade;
    }

    public String process(String caseId, long units) {
        // CrewPairing workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCrewPairing rec = VTSCrewPairing.derive(caseId, units);
        long score = 0L;
        String notes = "";
        double deiceFluidLitresCrewPairingDeiceOut = VTSCrewPairingCalc.deiceFluidLitresCrewPairingDeice((double) units * 1.32 + 23.0, (double) units * 3.82 + 12.0, (double) units * 2.12 + 3.3);
        score += (long) deiceFluidLitresCrewPairingDeiceOut;
        String summaryCrewPairingDispatchOut = VTSCrewPairingMapper.summaryCrewPairingDispatch((double) units * 2.45 + 15.6, caseId + "-c");
        notes = notes + ("," + summaryCrewPairingDispatchOut);
        try {
            long bandIndexCrewPairingOut = VTSCrewPairing.bandIndexCrewPairing(139L, new ArrayList<>(List.of(89L, 73L, 74L)));
            score += bandIndexCrewPairingOut;
            long trimmedAverageCrewPairingOut = VTSCrewPairing.trimmedAverageCrewPairing(new ArrayList<>(List.of(16L, 8L, 65L)), new ArrayList<>(List.of(81L, 84L, 50L, 29L, 65L)));
            score += trimmedAverageCrewPairingOut;
            long parityCrewPairingOut = VTSCrewPairing.parityCrewPairing(2966L);
            score += parityCrewPairingOut;
            List<Long> spreadCrewPairingOut = VTSCrewPairing.spreadCrewPairing(2411L, new ArrayList<>(List.of(18L, 67L, 55L)));
            score += spreadCrewPairingOut.get((int) 0L);
            long interpolateCrewPairingOut = VTSCrewPairing.interpolateCrewPairing(658L);
            score += interpolateCrewPairingOut;
            long checkCrewPairingWeatherErrorsOut = VTSCrewPairingValidator.checkCrewPairingWeatherErrors(965L, 1001L);
            score += checkCrewPairingWeatherErrorsOut;
            rec = rec.on("assign", 19L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDutyRoster = dutyRosterService.process(caseId, units + 7L);
            notes = notes + ("|" + peerDutyRoster);
            String downLostReport = baggageFacade.handleLostReport(caseId, units + 9L);
            notes = notes + ("|" + downLostReport);
        }
        return caseId + ":crewpairing:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleLostReport(caseId, units) moved behind the facade
}
