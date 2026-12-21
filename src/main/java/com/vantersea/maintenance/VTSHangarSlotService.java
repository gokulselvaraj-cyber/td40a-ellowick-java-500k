package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot workflow service. */
public final class VTSHangarSlotService {
    private final VTSHangarSlotRepository repo;
    private final EventBus bus;
    private final VTSControlFacade controlFacade;

    public VTSHangarSlotService(VTSHangarSlotRepository repo, EventBus bus, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // HangarSlot workflow: derive, validate rules, persist, publish, hand over downstream
        VTSHangarSlot rec = VTSHangarSlot.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long windowHangarSlotMeanOut = VTSHangarSlot.windowHangarSlotMean(new ArrayList<>(List.of(units * 3L + 20L, units * 7L + 16L, units * 2L + 35L, units * 4L + 16L)), units * 2L + 4L);
        score += windowHangarSlotMeanOut;
        double ancillaryShareHangarSlotTowOut = VTSHangarSlotCalc.ancillaryShareHangarSlotTow((double) units * 1.36 + 5.4, (double) units * 1.28 + 8.2);
        score += (long) ancillaryShareHangarSlotTowOut;
        try {
            long weighHangarSlotPriorityOut = VTSHangarSlot.weighHangarSlotPriority(1787L, 1956L, 1454L, false);
            score += weighHangarSlotPriorityOut;
            long roundedPriceHangarSlotOut = VTSHangarSlot.roundedPriceHangarSlot(1094L, 1948L, true);
            score += roundedPriceHangarSlotOut;
            long bucketHangarSlotOut = VTSHangarSlot.bucketHangarSlot(2812L, 73L);
            score += bucketHangarSlotOut;
            long splitHangarSlotCreditOut = VTSHangarSlot.splitHangarSlotCredit(944L, 131L, 724L);
            score += splitHangarSlotCreditOut;
            String gradeHangarSlotKioskOut = VTSHangarSlotPolicy.gradeHangarSlotKiosk(2005L, 2866L, 2431L);
            notes = notes + ("," + gradeHangarSlotKioskOut);
            long absorbHangarSlotLoungeAmountOut = VTSHangarSlotHandler.absorbHangarSlotLoungeAmount("unknown", 2837L, 906L);
            score += absorbHangarSlotLoungeAmountOut;
            rec = rec.on("allot", 19681L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downAirspaceNotice = controlFacade.handleAirspaceNotice(caseId, units + 2L);
            notes = notes + ("|" + downAirspaceNotice);
        }
        return caseId + ":hangarslot:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleAirspaceNotice(caseId, units) moved behind the facade
}
