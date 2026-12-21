package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit workflow service. */
public final class VTSCharterComponentFitService {
    private final VTSCharterComponentFitRepository repo;
    private final EventBus bus;
    private final VTSCharterAirworthinessCheckService charterAirworthinessCheckService;
    private final VTSControlcharterFacade controlcharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterComponentFitService(VTSCharterComponentFitRepository repo, EventBus bus, VTSCharterAirworthinessCheckService charterAirworthinessCheckService, VTSControlcharterFacade controlcharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterAirworthinessCheckService = charterAirworthinessCheckService;
        this.controlcharterFacade = controlcharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterComponentFit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterComponentFit rec = VTSCharterComponentFit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long approvalForCharterComponentFitOut = VTSCharterComponentFit.approvalForCharterComponentFit(units * 1L + 33L, units * 8L + 17L);
        score += approvalForCharterComponentFitOut;
        double delayCompensationCharterComponentFitBlockOut = VTSCharterComponentFitCalc.delayCompensationCharterComponentFitBlock((double) units * 2.29 + 10.1, (double) units * 2.56 + 9.6, (double) units * 2.89 + 25.0, (double) units * 1.56 + 24.4, (double) units * 1.37 + 20.8);
        score += (long) delayCompensationCharterComponentFitBlockOut;
        long reactCharterComponentFitMileageWeightOut = VTSCharterComponentFitHandler.reactCharterComponentFitMileageWeight(caseId + "-d", units * 4L + 17L, units * 1L + 38L);
        score += reactCharterComponentFitMileageWeightOut;
        try {
            List<Long> allocateCharterComponentFitOut = VTSCharterComponentFit.allocateCharterComponentFit(2233L, new ArrayList<>(List.of(18L, 58L, 29L, 12L, 36L)));
            score += allocateCharterComponentFitOut.get((int) 0L);
            long penaltyCharterComponentFitDelayOut = VTSCharterComponentFit.penaltyCharterComponentFitDelay(2410L, 510L);
            score += penaltyCharterComponentFitDelayOut;
            boolean isDuplicateCharterComponentFitOut = VTSCharterComponentFit.isDuplicateCharterComponentFit(new ArrayList<>(List.of(16L, 3L, 8L, 51L)), 1967L, 2300L);
            if (isDuplicateCharterComponentFitOut) score += 1L;
            String classifyCharterComponentFitMealLadderOut = VTSCharterComponentFitPolicy.classifyCharterComponentFitMealLadder(2573L, 1282L);
            notes = notes + ("," + classifyCharterComponentFitMealLadderOut);
            rec = rec.on("remove", 2527L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_PART_FITTED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterAirworthinessCheck = charterAirworthinessCheckService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterAirworthinessCheck);
            String downCharterSlotSwap = controlcharterFacade.handleCharterSlotSwap(caseId, units + 2L);
            notes = notes + ("|" + downCharterSlotSwap);
            String downCharterYieldTarget = revenuecharterFacade.handleCharterYieldTarget(caseId, units + 5L);
            notes = notes + ("|" + downCharterYieldTarget);
        }
        return caseId + ":chartercomponentfit:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterSlotSwap(caseId, units) moved behind the facade
}
