package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder workflow service. */
public final class VTSCharterCateringOrderService {
    private final VTSCharterCateringOrderRepository repo;
    private final EventBus bus;
    private final VTSCharterDeicingJobService charterDeicingJobService;
    private final VTSCharterPushbackRequestService charterPushbackRequestService;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterCateringOrderService(VTSCharterCateringOrderRepository repo, EventBus bus, VTSCharterDeicingJobService charterDeicingJobService, VTSCharterPushbackRequestService charterPushbackRequestService, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDeicingJobService = charterDeicingJobService;
        this.charterPushbackRequestService = charterPushbackRequestService;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterCateringOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCateringOrder rec = VTSCharterCateringOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long dominantCharterCateringOrderLineOut = VTSCharterCateringOrder.dominantCharterCateringOrderLine(new ArrayList<>(List.of(units * 7L + 39L, units * 1L + 26L, units * 8L + 26L, units * 2L + 8L)), new ArrayList<>(List.of(units * 8L + 7L, units * 3L + 2L, units * 4L + 26L, units * 2L + 21L, units * 9L + 1L)));
        score += dominantCharterCateringOrderLineOut;
        boolean flagRepeatCharterCateringOrderOut = VTSCharterCateringOrder.flagRepeatCharterCateringOrder(new ArrayList<>(List.of(units * 7L + 33L, units * 5L + 15L, units * 3L + 21L)), units * 5L + 29L, units * 3L + 8L);
        if (flagRepeatCharterCateringOrderOut) score += 1L;
        double bagExcessFeeCharterCateringOrderCargoOut = VTSCharterCateringOrderCalc.bagExcessFeeCharterCateringOrderCargo((double) units * 1.09 + 13.9, (double) units * 3.48 + 9.6, (double) units * 3.64 + 11.3, (double) units * 1.79 + 15.6);
        score += (long) bagExcessFeeCharterCateringOrderCargoOut;
        String labelCharterCateringOrderRadarOut = VTSCharterCateringOrderMapper.labelCharterCateringOrderRadar(units * 5L + 8L, units * 6L + 3L, units * 3L + 9L);
        notes = notes + ("," + labelCharterCateringOrderRadarOut);
        try {
            long carryOverCharterCateringOrderOut = VTSCharterCateringOrder.carryOverCharterCateringOrder(1635L, 2663L, 1309L);
            score += carryOverCharterCateringOrderOut;
            long scoreCharterCateringOrderOut = VTSCharterCateringOrder.scoreCharterCateringOrder(1204L, 1701L, 324L, false);
            score += scoreCharterCateringOrderOut;
            long tallyCharterCateringOrderLoungeFactorOut = VTSCharterCateringOrder.tallyCharterCateringOrderLoungeFactor(2846L);
            score += tallyCharterCateringOrderLoungeFactorOut;
            String routeCharterCateringOrderLoadOut = VTSCharterCateringOrderPolicy.routeCharterCateringOrderLoad(1608L, 2586L, 2218L);
            notes = notes + ("," + routeCharterCateringOrderLoadOut);
            long receiveCharterCateringOrderFuelWeightOut = VTSCharterCateringOrderHandler.receiveCharterCateringOrderFuelWeight("prepare", 259L, 930L);
            score += receiveCharterCateringOrderFuelWeightOut;
            rec = rec.on("prepare", 11727L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDeicingJob = charterDeicingJobService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterDeicingJob);
            String peerCharterPushbackRequest = charterPushbackRequestService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCharterPushbackRequest);
            String downCharterFrequentFlyer = loyaltycharterFacade.handleCharterFrequentFlyer(caseId, units + 5L);
            notes = notes + ("|" + downCharterFrequentFlyer);
        }
        return caseId + ":chartercateringorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterFrequentFlyer(caseId, units) moved behind the facade
}
