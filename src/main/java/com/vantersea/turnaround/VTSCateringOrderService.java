package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder workflow service. */
public final class VTSCateringOrderService {
    private final VTSCateringOrderRepository repo;
    private final EventBus bus;
    private final VTSPushbackRequestService pushbackRequestService;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSLoyaltyFacade loyaltyFacade;

    public VTSCateringOrderService(VTSCateringOrderRepository repo, EventBus bus, VTSPushbackRequestService pushbackRequestService, VTSGroundVehicleService groundVehicleService, VTSLoyaltyFacade loyaltyFacade) {
        this.repo = repo;
        this.bus = bus;
        this.pushbackRequestService = pushbackRequestService;
        this.groundVehicleService = groundVehicleService;
        this.loyaltyFacade = loyaltyFacade;
    }

    public String process(String caseId, long units) {
        // CateringOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCateringOrder rec = VTSCateringOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String windowForCateringOrderOut = VTSCateringOrder.windowForCateringOrder(units * 2L + 9L, units * 5L + 6L);
        notes = notes + ("," + windowForCateringOrderOut);
        long validateCateringOrderStandMaskOut = VTSCateringOrderValidator.validateCateringOrderStandMask(units * 9L + 23L, units * 5L + 29L, units * 7L + 31L);
        score += validateCateringOrderStandMaskOut;
        String rateCateringOrderStandMemberOut = VTSCateringOrderPolicy.rateCateringOrderStandMember(units * 7L + 18L, units * 3L + 39L, (units % 2L) == 1L);
        notes = notes + ("," + rateCateringOrderStandMemberOut);
        double yieldPerMileCateringOrderUpgradeOut = VTSCateringOrderCalc.yieldPerMileCateringOrderUpgrade((double) units * 0.79 + 26.1, (double) units * 2.29 + 25.5);
        score += (long) yieldPerMileCateringOrderUpgradeOut;
        String summaryCateringOrderMealOut = VTSCateringOrderMapper.summaryCateringOrderMeal(units * 7L + 7L, units * 9L + 20L, units * 9L + 36L);
        notes = notes + ("," + summaryCateringOrderMealOut);
        try {
            String stampCateringOrderOut = VTSCateringOrder.stampCateringOrder("agent", "agent", 1272L, 2872L);
            notes = notes + ("," + stampCateringOrderOut);
            boolean canProcessCateringOrderOut = VTSCateringOrder.canProcessCateringOrder(1454L, 1322L, 907L);
            if (canProcessCateringOrderOut) score += 1L;
            long headroomCateringOrderOut = VTSCateringOrder.headroomCateringOrder(2555L, 604L);
            score += headroomCateringOrderOut;
            long nearestCateringOrderPointOut = VTSCateringOrder.nearestCateringOrderPoint(768L, new ArrayList<>(List.of(40L, 27L, 69L, 10L, 24L)));
            score += nearestCateringOrderPointOut;
            long luhnCateringOrderReferenceOut = VTSCateringOrder.luhnCateringOrderReference(1044L);
            score += luhnCateringOrderReferenceOut;
            rec = rec.on("prepare", 3L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerPushbackRequest = pushbackRequestService.process(caseId, units + 3L);
            notes = notes + ("|" + peerPushbackRequest);
            String peerGroundVehicle = groundVehicleService.process(caseId, units + 1L);
            notes = notes + ("|" + peerGroundVehicle);
            String downAwardRedemption = loyaltyFacade.handleAwardRedemption(caseId, units + 5L);
            notes = notes + ("|" + downAwardRedemption);
        }
        return caseId + ":cateringorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handleAwardRedemption(caseId, units) moved behind the facade
}
