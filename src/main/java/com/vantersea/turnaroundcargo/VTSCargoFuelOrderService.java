package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder workflow service. */
public final class VTSCargoFuelOrderService {
    private final VTSCargoFuelOrderRepository repo;
    private final EventBus bus;
    private final VTSCargoCateringOrderService cargoCateringOrderService;
    private final VTSCargoPushbackRequestService cargoPushbackRequestService;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCargoFuelOrderService(VTSCargoFuelOrderRepository repo, EventBus bus, VTSCargoCateringOrderService cargoCateringOrderService, VTSCargoPushbackRequestService cargoPushbackRequestService, VTSLoyaltycargoFacade loyaltycargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCateringOrderService = cargoCateringOrderService;
        this.cargoPushbackRequestService = cargoPushbackRequestService;
        this.loyaltycargoFacade = loyaltycargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoFuelOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoFuelOrder rec = VTSCargoFuelOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long steadyBandCargoFuelOrderOut = VTSCargoFuelOrder.steadyBandCargoFuelOrder(units * 3L + 29L, units * 8L + 8L);
        score += steadyBandCargoFuelOrderOut;
        long overflowCostCargoFuelOrderOut = VTSCargoFuelOrder.overflowCostCargoFuelOrder(units * 7L + 38L, units * 9L + 26L);
        score += overflowCostCargoFuelOrderOut;
        String rateCargoFuelOrderLoadLadderOut = VTSCargoFuelOrderPolicy.rateCargoFuelOrderLoadLadder(units * 7L + 19L, units * 4L + 20L);
        notes = notes + ("," + rateCargoFuelOrderLoadLadderOut);
        String viewCargoFuelOrderRampOut = VTSCargoFuelOrderMapper.viewCargoFuelOrderRamp((double) units * 2.32 + 23.6, units * 9L + 30L, caseId + "-b");
        notes = notes + ("," + viewCargoFuelOrderRampOut);
        try {
            long bandIndexCargoFuelOrderOut = VTSCargoFuelOrder.bandIndexCargoFuelOrder(1411L, new ArrayList<>(List.of(85L, 67L, 32L, 22L)));
            score += bandIndexCargoFuelOrderOut;
            List<Long> allocateCargoFuelOrderOut = VTSCargoFuelOrder.allocateCargoFuelOrder(2320L, new ArrayList<>(List.of(60L, 15L, 53L, 29L, 35L)));
            score += allocateCargoFuelOrderOut.get((int) 0L);
            String screenCargoFuelOrderDeiceVerdictOut = VTSCargoFuelOrderValidator.screenCargoFuelOrderDeiceVerdict(1127L, 32.5);
            notes = notes + ("," + screenCargoFuelOrderDeiceVerdictOut);
            rec = rec.on("dispatch", 87L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_TURN_COMPLETED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoCateringOrder = cargoCateringOrderService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoCateringOrder);
            String peerCargoPushbackRequest = cargoPushbackRequestService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoPushbackRequest);
            String downCargoFrequentFlyer = loyaltycargoFacade.handleCargoFrequentFlyer(caseId, units + 2L);
            notes = notes + ("|" + downCargoFrequentFlyer);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 7L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":cargofuelorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoFrequentFlyer(caseId, units) moved behind the facade
}
