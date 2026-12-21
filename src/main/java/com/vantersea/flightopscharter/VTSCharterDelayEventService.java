package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent workflow service. */
public final class VTSCharterDelayEventService {
    private final VTSCharterDelayEventRepository repo;
    private final EventBus bus;
    private final VTSCharterSlotRequestService charterSlotRequestService;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSCharterDelayEventService(VTSCharterDelayEventRepository repo, EventBus bus, VTSCharterSlotRequestService charterSlotRequestService, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterSlotRequestService = charterSlotRequestService;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDelayEvent workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDelayEvent rec = VTSCharterDelayEvent.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bucketCharterDelayEventOut = VTSCharterDelayEvent.bucketCharterDelayEvent(units * 5L + 5L, units * 9L + 35L);
        score += bucketCharterDelayEventOut;
        String inspectCharterDelayEventSectorVerdictOut = VTSCharterDelayEventValidator.inspectCharterDelayEventSectorVerdict(units * 6L + 35L, units * 2L + 28L);
        notes = notes + ("," + inspectCharterDelayEventSectorVerdictOut);
        String digestCharterDelayEventBlockOut = VTSCharterDelayEventMapper.digestCharterDelayEventBlock(units * 7L + 25L, units * 5L + 24L);
        notes = notes + ("," + digestCharterDelayEventBlockOut);
        try {
            long delayCharterDelayEventRetryOut = VTSCharterDelayEvent.delayCharterDelayEventRetry(1053L, 1661L, 2294L);
            score += delayCharterDelayEventRetryOut;
            long averageCharterDelayEventWeightedOut = VTSCharterDelayEvent.averageCharterDelayEventWeighted(new ArrayList<>(List.of(84L, 43L, 84L)), new ArrayList<>(List.of(30L, 56L, 81L, 9L, 40L)));
            score += averageCharterDelayEventWeightedOut;
            boolean enforceCharterDelayEventLimitOut = VTSCharterDelayEvent.enforceCharterDelayEventLimit(7.0, 27.0, 95.6);
            if (enforceCharterDelayEventLimitOut) score += 1L;
            long accrueLateCharterDelayEventOut = VTSCharterDelayEvent.accrueLateCharterDelayEvent(1499L, 1532L);
            score += accrueLateCharterDelayEventOut;
            boolean handleCharterDelayEventStandAcceptsOut = VTSCharterDelayEventHandler.handleCharterDelayEventStandAccepts("lounge", 1248L, 49L);
            if (handleCharterDelayEventStandAcceptsOut) score += 1L;
            rec = rec.on("verify", 64L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterSlotRequest = charterSlotRequestService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterSlotRequest);
            String downCharterCrewMember = crewcharterFacade.handleCharterCrewMember(caseId, units + 3L);
            notes = notes + ("|" + downCharterCrewMember);
        }
        return caseId + ":charterdelayevent:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterCrewMember(caseId, units) moved behind the facade
}
