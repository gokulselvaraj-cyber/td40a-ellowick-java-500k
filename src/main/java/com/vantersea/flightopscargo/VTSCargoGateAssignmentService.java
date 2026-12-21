package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment workflow service. */
public final class VTSCargoGateAssignmentService {
    private final VTSCargoGateAssignmentRepository repo;
    private final EventBus bus;
    private final VTSCargoSlotRequestService cargoSlotRequestService;
    private final VTSCrewcargoFacade crewcargoFacade;

    public VTSCargoGateAssignmentService(VTSCargoGateAssignmentRepository repo, EventBus bus, VTSCargoSlotRequestService cargoSlotRequestService, VTSCrewcargoFacade crewcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoSlotRequestService = cargoSlotRequestService;
        this.crewcargoFacade = crewcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoGateAssignment workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoGateAssignment rec = VTSCargoGateAssignment.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String judgeCargoGateAssignmentFareMemberOut = VTSCargoGateAssignmentPolicy.judgeCargoGateAssignmentFareMember(units * 2L + 9L, units * 7L + 16L, (units % 2L) == 0L);
        notes = notes + ("," + judgeCargoGateAssignmentFareMemberOut);
        String viewCargoGateAssignmentRerouteOut = VTSCargoGateAssignmentMapper.viewCargoGateAssignmentReroute(caseId + "-a", units * 6L + 9L);
        notes = notes + ("," + viewCargoGateAssignmentRerouteOut);
        try {
            long fairShareCargoGateAssignmentOut = VTSCargoGateAssignment.fairShareCargoGateAssignment(1298L, 634L);
            score += fairShareCargoGateAssignmentOut;
            long smoothCargoGateAssignmentDemandOut = VTSCargoGateAssignment.smoothCargoGateAssignmentDemand(new ArrayList<>(List.of(34L, 2L, 17L, 64L, 23L)));
            score += smoothCargoGateAssignmentDemandOut;
            boolean checkWindowCargoGateAssignmentOut = VTSCargoGateAssignment.checkWindowCargoGateAssignment(2937L, 212L, 2291L);
            if (checkWindowCargoGateAssignmentOut) score += 1L;
            long routeApprovalCargoGateAssignmentOut = VTSCargoGateAssignment.routeApprovalCargoGateAssignment(1300L, 270L);
            score += routeApprovalCargoGateAssignmentOut;
            long absorbCargoGateAssignmentPushbackWeightOut = VTSCargoGateAssignmentHandler.absorbCargoGateAssignmentPushbackWeight("unknown", 718L, 2100L);
            score += absorbCargoGateAssignmentPushbackWeightOut;
            rec = rec.on("confirm", 45L, 20L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoSlotRequest = cargoSlotRequestService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoSlotRequest);
            String downCargoCrewSwap = crewcargoFacade.handleCargoCrewSwap(caseId, units + 9L);
            notes = notes + ("|" + downCargoCrewSwap);
        }
        return caseId + ":cargogateassignment:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoCrewSwap(caseId, units) moved behind the facade
}
