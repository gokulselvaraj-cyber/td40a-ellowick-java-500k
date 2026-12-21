package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment workflow service. */
public final class VTSGateAssignmentService {
    private final VTSGateAssignmentRepository repo;
    private final EventBus bus;
    private final VTSDelayEventService delayEventService;
    private final VTSCrewFacade crewFacade;
    private final VTSMaintenanceFacade maintenanceFacade;

    public VTSGateAssignmentService(VTSGateAssignmentRepository repo, EventBus bus, VTSDelayEventService delayEventService, VTSCrewFacade crewFacade, VTSMaintenanceFacade maintenanceFacade) {
        this.repo = repo;
        this.bus = bus;
        this.delayEventService = delayEventService;
        this.crewFacade = crewFacade;
        this.maintenanceFacade = maintenanceFacade;
    }

    public String process(String caseId, long units) {
        // GateAssignment workflow: derive, validate rules, persist, publish, hand over downstream
        VTSGateAssignment rec = VTSGateAssignment.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long reconcileGateAssignmentOut = VTSGateAssignment.reconcileGateAssignment(new ArrayList<>(List.of(units * 4L + 24L, units * 1L + 28L, units * 8L + 10L, units * 9L + 15L)), new ArrayList<>(List.of(units * 2L + 39L, units * 4L + 18L, units * 3L + 34L, units * 9L + 32L)), units * 9L + 34L);
        score += reconcileGateAssignmentOut;
        long inspectGateAssignmentCrewErrorsOut = VTSGateAssignmentValidator.inspectGateAssignmentCrewErrors(units * 6L + 1L, units * 1L + 32L);
        score += inspectGateAssignmentCrewErrorsOut;
        String decideGateAssignmentStandScoreOut = VTSGateAssignmentPolicy.decideGateAssignmentStandScore(units * 9L + 23L, units * 4L + 22L, units * 8L + 6L);
        notes = notes + ("," + decideGateAssignmentStandScoreOut);
        double deiceFluidLitresGateAssignmentCouponOut = VTSGateAssignmentCalc.deiceFluidLitresGateAssignmentCoupon((double) units * 1.47 + 2.4, (double) units * 2.95 + 16.3, (double) units * 2.6 + 21.9);
        score += (long) deiceFluidLitresGateAssignmentCouponOut;
        String digestGateAssignmentGateOut = VTSGateAssignmentMapper.digestGateAssignmentGate((units % 2L) == 1L, caseId + "-a");
        notes = notes + ("," + digestGateAssignmentGateOut);
        long absorbGateAssignmentDispatchWeightOut = VTSGateAssignmentHandler.absorbGateAssignmentDispatchWeight(caseId + "-d", units * 1L + 23L, units * 3L + 7L);
        score += absorbGateAssignmentDispatchWeightOut;
        try {
            boolean canProcessGateAssignmentOut = VTSGateAssignment.canProcessGateAssignment(905L, 1464L, 2429L);
            if (canProcessGateAssignmentOut) score += 1L;
            boolean flagRepeatGateAssignmentOut = VTSGateAssignment.flagRepeatGateAssignment(new ArrayList<>(List.of(36L, 19L, 60L, 41L, 73L)), 1054L, 1353L);
            if (flagRepeatGateAssignmentOut) score += 1L;
            long staggerGateAssignmentOut = VTSGateAssignment.staggerGateAssignment(2081L, 1127L, 2228L);
            score += staggerGateAssignmentOut;
            rec = rec.on("confirm", 14006L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDelayEvent = delayEventService.process(caseId, units + 2L);
            notes = notes + ("|" + peerDelayEvent);
            String downDutyRoster = crewFacade.handleDutyRoster(caseId, units + 4L);
            notes = notes + ("|" + downDutyRoster);
            String downEngineRun = maintenanceFacade.handleEngineRun(caseId, units + 4L);
            notes = notes + ("|" + downEngineRun);
        }
        return caseId + ":gateassignment:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleDutyRoster(caseId, units) moved behind the facade
}
