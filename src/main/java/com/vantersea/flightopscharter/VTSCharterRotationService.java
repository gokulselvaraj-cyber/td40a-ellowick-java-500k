package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation workflow service. */
public final class VTSCharterRotationService {
    private final VTSCharterRotationRepository repo;
    private final EventBus bus;
    private final VTSCharterGateAssignmentService charterGateAssignmentService;
    private final VTSCharterDelayEventService charterDelayEventService;
    private final VTSCrewcharterFacade crewcharterFacade;
    private final VTSBaggagecharterFacade baggagecharterFacade;

    public VTSCharterRotationService(VTSCharterRotationRepository repo, EventBus bus, VTSCharterGateAssignmentService charterGateAssignmentService, VTSCharterDelayEventService charterDelayEventService, VTSCrewcharterFacade crewcharterFacade, VTSBaggagecharterFacade baggagecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGateAssignmentService = charterGateAssignmentService;
        this.charterDelayEventService = charterDelayEventService;
        this.crewcharterFacade = crewcharterFacade;
        this.baggagecharterFacade = baggagecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterRotation workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterRotation rec = VTSCharterRotation.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long stepsPassedCharterRotationOut = VTSCharterRotation.stepsPassedCharterRotation(units * 8L + 12L, new ArrayList<>(List.of(units * 1L + 5L, units * 9L + 4L, units * 7L + 22L, units * 2L + 23L)));
        score += stepsPassedCharterRotationOut;
        long locateCharterRotationTwinOut = VTSCharterRotation.locateCharterRotationTwin(new ArrayList<>(List.of(units * 3L + 31L, units * 5L + 2L, units * 3L + 32L)), units * 4L + 7L, units * 5L + 34L);
        score += locateCharterRotationTwinOut;
        long splitCharterRotationChargeOut = VTSCharterRotation.splitCharterRotationCharge(units * 2L + 4L, units * 7L + 17L, units * 8L + 9L);
        score += splitCharterRotationChargeOut;
        long checkCharterRotationGateErrorsOut = VTSCharterRotationValidator.checkCharterRotationGateErrors(units * 1L + 7L, units * 4L + 23L);
        score += checkCharterRotationGateErrorsOut;
        double bagExcessFeeCharterRotationUpliftOut = VTSCharterRotationCalc.bagExcessFeeCharterRotationUplift((double) units * 2.61 + 19.6, (double) units * 3.69 + 29.5, (double) units * 1.8 + 17.9, (double) units * 3.66 + 26.5);
        score += (long) bagExcessFeeCharterRotationUpliftOut;
        String snapshotCharterRotationHangarOut = VTSCharterRotationMapper.snapshotCharterRotationHangar((units % 2L) == 0L, units * 4L + 7L);
        notes = notes + ("," + snapshotCharterRotationHangarOut);
        boolean reactCharterRotationPalletAcceptsOut = VTSCharterRotationHandler.reactCharterRotationPalletAccepts(caseId + "-a", units * 8L + 7L, units * 6L + 5L);
        if (reactCharterRotationPalletAcceptsOut) score += 1L;
        try {
            long quoteCharterRotationBeltRatioOut = VTSCharterRotation.quoteCharterRotationBeltRatio(71L);
            score += quoteCharterRotationBeltRatioOut;
            String slotForCharterRotationOut = VTSCharterRotation.slotForCharterRotation(767L, 1L);
            notes = notes + ("," + slotForCharterRotationOut);
            String classifyCharterRotationPaxMemberOut = VTSCharterRotationPolicy.classifyCharterRotationPaxMember(2344L, 1234L, true);
            notes = notes + ("," + classifyCharterRotationPaxMemberOut);
            rec = rec.on("release", 25560L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterGateAssignment = charterGateAssignmentService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterGateAssignment);
            String peerCharterDelayEvent = charterDelayEventService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterDelayEvent);
            String downCharterCrewPairing = crewcharterFacade.handleCharterCrewPairing(caseId, units + 6L);
            notes = notes + ("|" + downCharterCrewPairing);
            String downCharterBaggageItem = baggagecharterFacade.handleCharterBaggageItem(caseId, units + 8L);
            notes = notes + ("|" + downCharterBaggageItem);
        }
        return caseId + ":charterrotation:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterCrewPairing(caseId, units) moved behind the facade
}
