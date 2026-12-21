package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot workflow service. */
public final class VTSCharterHangarSlotService {
    private final VTSCharterHangarSlotRepository repo;
    private final EventBus bus;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterHangarSlotService(VTSCharterHangarSlotRepository repo, EventBus bus, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterHangarSlot workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterHangarSlot rec = VTSCharterHangarSlot.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long escalateCharterHangarSlotOut = VTSCharterHangarSlot.escalateCharterHangarSlot(units * 8L + 1L, units * 8L + 36L);
        score += escalateCharterHangarSlotOut;
        long checkCharterHangarSlotPaxMaskOut = VTSCharterHangarSlotValidator.checkCharterHangarSlotPaxMask(units * 6L + 36L, units * 7L + 29L);
        score += checkCharterHangarSlotPaxMaskOut;
        double ancillaryShareCharterHangarSlotTailOut = VTSCharterHangarSlotCalc.ancillaryShareCharterHangarSlotTail((double) units * 1.5 + 11.0, (double) units * 3.96 + 2.8);
        score += (long) ancillaryShareCharterHangarSlotTailOut;
        try {
            long splitCharterHangarSlotCreditOut = VTSCharterHangarSlot.splitCharterHangarSlotCredit(2386L, 3000L, 2121L);
            score += splitCharterHangarSlotCreditOut;
            long freeUnitCharterHangarSlotOut = VTSCharterHangarSlot.freeUnitCharterHangarSlot(646L, 2054L);
            score += freeUnitCharterHangarSlotOut;
            long apportionCharterHangarSlotOut = VTSCharterHangarSlot.apportionCharterHangarSlot(994L, 702L, 736L);
            score += apportionCharterHangarSlotOut;
            long luhnCharterHangarSlotReferenceOut = VTSCharterHangarSlot.luhnCharterHangarSlotReference(2440L);
            score += luhnCharterHangarSlotReferenceOut;
            String classifyCharterHangarSlotCouponTreeOut = VTSCharterHangarSlotPolicy.classifyCharterHangarSlotCouponTree(1838L, 2334L, 214L);
            notes = notes + ("," + classifyCharterHangarSlotCouponTreeOut);
            String reactCharterHangarSlotUpliftStrictOut = VTSCharterHangarSlotHandler.reactCharterHangarSlotUpliftStrict("deice", 1631L, 27L);
            notes = notes + ("," + reactCharterHangarSlotUpliftStrictOut);
            rec = rec.on("allot", 6762L, 10L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterSlotSwap = controlcharterFacade.handleCharterSlotSwap(caseId, units + 8L);
            notes = notes + ("|" + downCharterSlotSwap);
        }
        return caseId + ":charterhangarslot:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterSlotSwap(caseId, units) moved behind the facade
}
