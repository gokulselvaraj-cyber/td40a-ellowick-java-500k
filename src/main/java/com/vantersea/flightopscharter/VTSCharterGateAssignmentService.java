package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment workflow service. */
public final class VTSCharterGateAssignmentService {
    private final VTSCharterGateAssignmentRepository repo;
    private final EventBus bus;
    private final VTSCharterSlotRequestService charterSlotRequestService;
    private final VTSCrewcharterFacade crewcharterFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterGateAssignmentService(VTSCharterGateAssignmentRepository repo, EventBus bus, VTSCharterSlotRequestService charterSlotRequestService, VTSCrewcharterFacade crewcharterFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterSlotRequestService = charterSlotRequestService;
        this.crewcharterFacade = crewcharterFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterGateAssignment workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterGateAssignment rec = VTSCharterGateAssignment.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long escalateCharterGateAssignmentOut = VTSCharterGateAssignment.escalateCharterGateAssignment(units * 2L + 21L, units * 8L + 9L);
        score += escalateCharterGateAssignmentOut;
        double reserveFuelKgCharterGateAssignmentTowOut = VTSCharterGateAssignmentCalc.reserveFuelKgCharterGateAssignmentTow((double) units * 2.42 + 14.8, (double) units * 3.78 + 4.3, (double) units * 3.81 + 27.5);
        score += (long) reserveFuelKgCharterGateAssignmentTowOut;
        String exportCharterGateAssignmentGateOut = VTSCharterGateAssignmentMapper.exportCharterGateAssignmentGate(units * 1L + 16L, caseId + "-c");
        notes = notes + ("," + exportCharterGateAssignmentGateOut);
        try {
            long decayedCharterGateAssignmentBalanceOut = VTSCharterGateAssignment.decayedCharterGateAssignmentBalance(1018L, 1330L);
            score += decayedCharterGateAssignmentBalanceOut;
            long modularCharterGateAssignmentKeyOut = VTSCharterGateAssignment.modularCharterGateAssignmentKey(691L);
            score += modularCharterGateAssignmentKeyOut;
            long cappedAverageCharterGateAssignmentOut = VTSCharterGateAssignment.cappedAverageCharterGateAssignment(new ArrayList<>(List.of(14L, 78L, 73L, 10L)), new ArrayList<>(List.of(21L, 39L, 77L, 41L, 64L)));
            score += cappedAverageCharterGateAssignmentOut;
            boolean vetCharterGateAssignmentCargoOut = VTSCharterGateAssignmentValidator.vetCharterGateAssignmentCargo(66L, 1564L);
            if (vetCharterGateAssignmentCargoOut) score += 1L;
            long absorbCharterGateAssignmentBagAmountOut = VTSCharterGateAssignmentHandler.absorbCharterGateAssignmentBagAmount("swap", 2264L, 72L);
            score += absorbCharterGateAssignmentBagAmountOut;
            rec = rec.on("confirm", 18262L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterSlotRequest = charterSlotRequestService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterSlotRequest);
            String downCharterRestPeriod = crewcharterFacade.handleCharterRestPeriod(caseId, units + 5L);
            notes = notes + ("|" + downCharterRestPeriod);
            String downCharterEngineRun = maintenancecharterFacade.handleCharterEngineRun(caseId, units + 9L);
            notes = notes + ("|" + downCharterEngineRun);
        }
        return caseId + ":chartergateassignment:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterRestPeriod(caseId, units) moved behind the facade
}
