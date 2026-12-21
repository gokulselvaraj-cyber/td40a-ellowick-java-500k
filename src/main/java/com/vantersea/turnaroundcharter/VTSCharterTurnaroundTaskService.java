package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask workflow service. */
public final class VTSCharterTurnaroundTaskService {
    private final VTSCharterTurnaroundTaskRepository repo;
    private final EventBus bus;
    private final VTSCharterFuelOrderService charterFuelOrderService;
    private final VTSCharterCateringOrderService charterCateringOrderService;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterTurnaroundTaskService(VTSCharterTurnaroundTaskRepository repo, EventBus bus, VTSCharterFuelOrderService charterFuelOrderService, VTSCharterCateringOrderService charterCateringOrderService, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterFuelOrderService = charterFuelOrderService;
        this.charterCateringOrderService = charterCateringOrderService;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterTurnaroundTask workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterTurnaroundTask rec = VTSCharterTurnaroundTask.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String routeCharterTurnaroundTaskSectorTreeOut = VTSCharterTurnaroundTaskPolicy.routeCharterTurnaroundTaskSectorTree(units * 9L + 25L, units * 4L + 10L, units * 6L + 32L);
        notes = notes + ("," + routeCharterTurnaroundTaskSectorTreeOut);
        double deiceFluidLitresCharterTurnaroundTaskCouponOut = VTSCharterTurnaroundTaskCalc.deiceFluidLitresCharterTurnaroundTaskCoupon((double) units * 0.71 + 8.3, (double) units * 0.88 + 26.0, (double) units * 2.52 + 22.7);
        score += (long) deiceFluidLitresCharterTurnaroundTaskCouponOut;
        String snapshotCharterTurnaroundTaskTaxiOut = VTSCharterTurnaroundTaskMapper.snapshotCharterTurnaroundTaskTaxi(units * 5L + 36L, units * 4L + 4L, caseId + "-a");
        notes = notes + ("," + snapshotCharterTurnaroundTaskTaxiOut);
        try {
            long reconcileCharterTurnaroundTaskOut = VTSCharterTurnaroundTask.reconcileCharterTurnaroundTask(new ArrayList<>(List.of(64L, 13L, 40L, 57L, 28L)), new ArrayList<>(List.of(12L, 57L, 82L, 36L)), 2348L);
            score += reconcileCharterTurnaroundTaskOut;
            boolean isEligibleCharterTurnaroundTaskOut = VTSCharterTurnaroundTask.isEligibleCharterTurnaroundTask(2919L, 2801L, 1464L);
            if (isEligibleCharterTurnaroundTaskOut) score += 1L;
            long penaltyCharterTurnaroundTaskDelayOut = VTSCharterTurnaroundTask.penaltyCharterTurnaroundTaskDelay(1316L, 1799L);
            score += penaltyCharterTurnaroundTaskDelayOut;
            String hysteresisCharterTurnaroundTaskOut = VTSCharterTurnaroundTask.hysteresisCharterTurnaroundTask(1799L, "batch");
            notes = notes + ("," + hysteresisCharterTurnaroundTaskOut);
            long trendCharterTurnaroundTaskOutlookOut = VTSCharterTurnaroundTask.trendCharterTurnaroundTaskOutlook(new ArrayList<>(List.of(6L, 85L, 16L, 41L)), 1846L);
            score += trendCharterTurnaroundTaskOutlookOut;
            long screenCharterTurnaroundTaskCabinMaskOut = VTSCharterTurnaroundTaskValidator.screenCharterTurnaroundTaskCabinMask(2213L, 893L);
            score += screenCharterTurnaroundTaskCabinMaskOut;
            rec = rec.on("start", 4481L, 22L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterFuelOrder = charterFuelOrderService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterFuelOrder);
            String peerCharterCateringOrder = charterCateringOrderService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterCateringOrder);
            String downCharterTierReview = loyaltycharterFacade.handleCharterTierReview(caseId, units + 3L);
            notes = notes + ("|" + downCharterTierReview);
        }
        return caseId + ":charterturnaroundtask:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterTierReview(caseId, units) moved behind the facade
}
