package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder workflow service. */
public final class VTSFuelOrderService {
    private final VTSFuelOrderRepository repo;
    private final EventBus bus;
    private final VTSPushbackRequestService pushbackRequestService;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSLoyaltyFacade loyaltyFacade;

    public VTSFuelOrderService(VTSFuelOrderRepository repo, EventBus bus, VTSPushbackRequestService pushbackRequestService, VTSGroundVehicleService groundVehicleService, VTSLoyaltyFacade loyaltyFacade) {
        this.repo = repo;
        this.bus = bus;
        this.pushbackRequestService = pushbackRequestService;
        this.groundVehicleService = groundVehicleService;
        this.loyaltyFacade = loyaltyFacade;
    }

    public String process(String caseId, long units) {
        // FuelOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSFuelOrder rec = VTSFuelOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String windowForFuelOrderOut = VTSFuelOrder.windowForFuelOrder(units * 8L + 25L, units * 1L + 39L);
        notes = notes + ("," + windowForFuelOrderOut);
        double delayCompensationFuelOrderRampOut = VTSFuelOrderCalc.delayCompensationFuelOrderRamp((double) units * 1.45 + 28.2, (double) units * 2.48 + 26.1, (double) units * 1.82 + 29.5, (double) units * 2.55 + 5.7, (double) units * 2.79 + 11.1);
        score += (long) delayCompensationFuelOrderRampOut;
        String summaryFuelOrderTurnOut = VTSFuelOrderMapper.summaryFuelOrderTurn((double) units * 0.69 + 26.3, caseId + "-b", units * 4L + 30L);
        notes = notes + ("," + summaryFuelOrderTurnOut);
        try {
            long roundedPriceFuelOrderOut = VTSFuelOrder.roundedPriceFuelOrder(80L, 1363L, true);
            score += roundedPriceFuelOrderOut;
            long ladderFuelOrderChargeOut = VTSFuelOrder.ladderFuelOrderCharge(896L, 2618L);
            score += ladderFuelOrderChargeOut;
            long unmatchedFuelOrderOut = VTSFuelOrder.unmatchedFuelOrder(new ArrayList<>(List.of(85L, 38L, 82L)), new ArrayList<>(List.of(52L, 63L, 66L, 5L)), 622L);
            score += unmatchedFuelOrderOut;
            long bandIndexFuelOrderOut = VTSFuelOrder.bandIndexFuelOrder(1154L, new ArrayList<>(List.of(10L, 42L, 6L, 79L, 66L)));
            score += bandIndexFuelOrderOut;
            long absorbFuelOrderRerouteAmountOut = VTSFuelOrderHandler.absorbFuelOrderRerouteAmount("dispatch", 29L, 2421L);
            score += absorbFuelOrderRerouteAmountOut;
            rec = rec.on("dispatch", 13L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_TURN_COMPLETED, caseId + ":" + score);
        if (units < 22L) {
            String peerPushbackRequest = pushbackRequestService.process(caseId, units + 9L);
            notes = notes + ("|" + peerPushbackRequest);
            String peerGroundVehicle = groundVehicleService.process(caseId, units + 4L);
            notes = notes + ("|" + peerGroundVehicle);
            String downTierReview = loyaltyFacade.handleTierReview(caseId, units + 2L);
            notes = notes + ("|" + downTierReview);
        }
        return caseId + ":fuelorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handleTierReview(caseId, units) moved behind the facade
}
