package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem workflow service. */
public final class VTSCharterBaggageItemService {
    private final VTSCharterBaggageItemRepository repo;
    private final EventBus bus;
    private final VTSCharterClaimTicketService charterClaimTicketService;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCharterBaggageItemService(VTSCharterBaggageItemRepository repo, EventBus bus, VTSCharterClaimTicketService charterClaimTicketService, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterClaimTicketService = charterClaimTicketService;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterBaggageItem workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterBaggageItem rec = VTSCharterBaggageItem.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighCharterBaggageItemAgingOut = VTSCharterBaggageItem.weighCharterBaggageItemAging(units * 3L + 27L, units * 2L + 39L);
        score += weighCharterBaggageItemAgingOut;
        double turnBufferMinCharterBaggageItemBagOut = VTSCharterBaggageItemCalc.turnBufferMinCharterBaggageItemBag((double) units * 1.02 + 10.0, (double) units * 1.09 + 27.2, (double) units * 1.02 + 9.6, (double) units * 1.8 + 29.4);
        score += (long) turnBufferMinCharterBaggageItemBagOut;
        String snapshotCharterBaggageItemFareOut = VTSCharterBaggageItemMapper.snapshotCharterBaggageItemFare((double) units * 0.97 + 5.4, (units % 2L) == 0L, caseId + "-d");
        notes = notes + ("," + snapshotCharterBaggageItemFareOut);
        try {
            long delayCharterBaggageItemRetryOut = VTSCharterBaggageItem.delayCharterBaggageItemRetry(2934L, 1134L, 1254L);
            score += delayCharterBaggageItemRetryOut;
            long smoothCharterBaggageItemDemandOut = VTSCharterBaggageItem.smoothCharterBaggageItemDemand(new ArrayList<>(List.of(87L, 75L, 84L, 46L, 46L)));
            score += smoothCharterBaggageItemDemandOut;
            long fairShareCharterBaggageItemOut = VTSCharterBaggageItem.fairShareCharterBaggageItem(1393L, 1282L);
            score += fairShareCharterBaggageItemOut;
            long inspectCharterBaggageItemUpliftErrorsOut = VTSCharterBaggageItemValidator.inspectCharterBaggageItemUpliftErrors(97.4, 2412L);
            score += inspectCharterBaggageItemUpliftErrorsOut;
            String classifyCharterBaggageItemCouponLadderOut = VTSCharterBaggageItemPolicy.classifyCharterBaggageItemCouponLadder(443L, 2109L);
            notes = notes + ("," + classifyCharterBaggageItemCouponLadderOut);
            long handleCharterBaggageItemCouponWeightOut = VTSCharterBaggageItemHandler.handleCharterBaggageItemCouponWeight("unknown", 1131L, 2629L);
            score += handleCharterBaggageItemCouponWeightOut;
            rec = rec.on("screen", 14171L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_BAG_MISHANDLED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterClaimTicket = charterClaimTicketService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterClaimTicket);
            String downCharterTurnaroundTask = turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units + 3L);
            notes = notes + ("|" + downCharterTurnaroundTask);
        }
        return caseId + ":charterbaggageitem:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units) moved behind the facade
}
