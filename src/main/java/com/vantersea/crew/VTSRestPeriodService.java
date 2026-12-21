package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod workflow service. */
public final class VTSRestPeriodService {
    private final VTSRestPeriodRepository repo;
    private final EventBus bus;
    private final VTSCrewSwapService crewSwapService;
    private final VTSBaggageFacade baggageFacade;

    public VTSRestPeriodService(VTSRestPeriodRepository repo, EventBus bus, VTSCrewSwapService crewSwapService, VTSBaggageFacade baggageFacade) {
        this.repo = repo;
        this.bus = bus;
        this.crewSwapService = crewSwapService;
        this.baggageFacade = baggageFacade;
    }

    public String process(String caseId, long units) {
        // RestPeriod workflow: derive, validate rules, persist, publish, hand over downstream
        VTSRestPeriod rec = VTSRestPeriod.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long approvalForRestPeriodOut = VTSRestPeriod.approvalForRestPeriod(units * 1L + 34L, units * 8L + 40L);
        score += approvalForRestPeriodOut;
        long countSwitchesRestPeriodOut = VTSRestPeriod.countSwitchesRestPeriod(new ArrayList<>(List.of(units * 4L + 9L, units * 9L + 33L, units * 2L + 11L, units * 2L + 9L, units * 3L + 40L)));
        score += countSwitchesRestPeriodOut;
        double takeoffMassKgRestPeriodTaxiOut = VTSRestPeriodCalc.takeoffMassKgRestPeriodTaxi((double) units * 2.33 + 23.2, (double) units * 3.93 + 18.6, (double) units * 2.15 + 4.2, (double) units * 0.68 + 22.3);
        score += (long) takeoffMassKgRestPeriodTaxiOut;
        String exportRestPeriodMealOut = VTSRestPeriodMapper.exportRestPeriodMeal(caseId + "-a", units * 5L + 5L);
        notes = notes + ("," + exportRestPeriodMealOut);
        try {
            long apportionRestPeriodOut = VTSRestPeriod.apportionRestPeriod(1222L, 128L, 2770L);
            score += apportionRestPeriodOut;
            long overflowCostRestPeriodOut = VTSRestPeriod.overflowCostRestPeriod(1598L, 2262L);
            score += overflowCostRestPeriodOut;
            List<Long> spreadRestPeriodOut = VTSRestPeriod.spreadRestPeriod(63L, new ArrayList<>(List.of(90L, 59L, 49L, 4L)));
            score += spreadRestPeriodOut.get((int) 0L);
            long delayRestPeriodRetryOut = VTSRestPeriod.delayRestPeriodRetry(2835L, 840L, 2030L);
            score += delayRestPeriodRetryOut;
            boolean respondRestPeriodRerouteAcceptsOut = VTSRestPeriodHandler.respondRestPeriodRerouteAccepts("radar", 1694L, 2327L);
            if (respondRestPeriodRerouteAcceptsOut) score += 1L;
            rec = rec.on("start", 17075L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CREW_SWAPPED, caseId + ":" + score);
        if (units < 22L) {
            String peerCrewSwap = crewSwapService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCrewSwap);
            String downContainer = baggageFacade.handleContainer(caseId, units + 3L);
            notes = notes + ("|" + downContainer);
        }
        return caseId + ":restperiod:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleContainer(caseId, units) moved behind the facade
}
