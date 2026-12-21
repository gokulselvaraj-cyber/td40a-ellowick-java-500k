package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap workflow service. */
public final class VTSCharterCrewSwapService {
    private final VTSCharterCrewSwapRepository repo;
    private final EventBus bus;
    private final VTSBaggagecharterFacade baggagecharterFacade;

    public VTSCharterCrewSwapService(VTSCharterCrewSwapRepository repo, EventBus bus, VTSBaggagecharterFacade baggagecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.baggagecharterFacade = baggagecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterCrewSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCrewSwap rec = VTSCharterCrewSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long unmatchedCharterCrewSwapOut = VTSCharterCrewSwap.unmatchedCharterCrewSwap(new ArrayList<>(List.of(units * 7L + 38L, units * 6L + 10L, units * 8L + 31L, units * 8L + 25L, units * 6L + 1L)), new ArrayList<>(List.of(units * 2L + 1L, units * 2L + 13L, units * 2L + 40L)), units * 1L + 29L);
        score += unmatchedCharterCrewSwapOut;
        String stateOfServiceCharterCrewSwapOut = VTSCharterCrewSwap.stateOfServiceCharterCrewSwap(units * 8L + 40L, units * 8L + 2L);
        notes = notes + ("," + stateOfServiceCharterCrewSwapOut);
        long dominantCharterCrewSwapLineOut = VTSCharterCrewSwap.dominantCharterCrewSwapLine(new ArrayList<>(List.of(units * 8L + 9L, units * 3L + 6L, units * 8L + 27L, units * 6L + 2L)), new ArrayList<>(List.of(units * 6L + 2L, units * 9L + 17L, units * 9L + 23L)));
        score += dominantCharterCrewSwapLineOut;
        List<Long> rationCharterCrewSwapOut = VTSCharterCrewSwap.rationCharterCrewSwap(new ArrayList<>(List.of(units * 9L + 20L, units * 3L + 38L, units * 3L + 9L, units * 2L + 25L)), units * 8L + 25L);
        score += rationCharterCrewSwapOut.get((int) 0L);
        long checkCharterCrewSwapGateMaskOut = VTSCharterCrewSwapValidator.checkCharterCrewSwapGateMask(units * 9L + 34L, units * 1L + 14L);
        score += checkCharterCrewSwapGateMaskOut;
        String classifyCharterCrewSwapTailOut = VTSCharterCrewSwapPolicy.classifyCharterCrewSwapTail(units * 1L + 20L, units * 1L + 26L, units * 7L + 27L);
        notes = notes + ("," + classifyCharterCrewSwapTailOut);
        String viewCharterCrewSwapFareOut = VTSCharterCrewSwapMapper.viewCharterCrewSwapFare(units * 3L + 24L, units * 6L + 7L);
        notes = notes + ("," + viewCharterCrewSwapFareOut);
        try {
            long quoteCharterCrewSwapCargoRateOut = VTSCharterCrewSwap.quoteCharterCrewSwapCargoRate(307L);
            score += quoteCharterCrewSwapCargoRateOut;
            long receiveCharterCrewSwapGateWeightOut = VTSCharterCrewSwapHandler.receiveCharterCrewSwapGateWeight("uplift", 1766L, 1748L);
            score += receiveCharterCrewSwapGateWeightOut;
            rec = rec.on("accept", 35702L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_CREW_SWAPPED, caseId + ":" + score);
        if (units < 22L) {
            String downCharterScreeningScan = baggagecharterFacade.handleCharterScreeningScan(caseId, units + 4L);
            notes = notes + ("|" + downCharterScreeningScan);
        }
        return caseId + ":chartercrewswap:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterScreeningScan(caseId, units) moved behind the facade
}
