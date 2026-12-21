package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder workflow service. */
public final class VTSCargoCateringOrderService {
    private final VTSCargoCateringOrderRepository repo;
    private final EventBus bus;
    private final VTSCargoPushbackRequestService cargoPushbackRequestService;
    private final VTSCargoGroundVehicleService cargoGroundVehicleService;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;

    public VTSCargoCateringOrderService(VTSCargoCateringOrderRepository repo, EventBus bus, VTSCargoPushbackRequestService cargoPushbackRequestService, VTSCargoGroundVehicleService cargoGroundVehicleService, VTSLoyaltycargoFacade loyaltycargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoPushbackRequestService = cargoPushbackRequestService;
        this.cargoGroundVehicleService = cargoGroundVehicleService;
        this.loyaltycargoFacade = loyaltycargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoCateringOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCateringOrder rec = VTSCargoCateringOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCargoCateringOrderOut = VTSCargoCateringOrder.roundedPriceCargoCateringOrder(units * 4L + 8L, units * 6L + 6L, (units % 2L) == 0L);
        score += roundedPriceCargoCateringOrderOut;
        String settledStateCargoCateringOrderOut = VTSCargoCateringOrder.settledStateCargoCateringOrder(new ArrayList<>(List.of(units * 6L + 19L, units * 1L + 37L, units * 5L + 29L)));
        notes = notes + ("," + settledStateCargoCateringOrderOut);
        String judgeCargoCateringOrderApronOut = VTSCargoCateringOrderPolicy.judgeCargoCateringOrderApron(units * 7L + 30L, units * 9L + 31L, units * 5L + 1L);
        notes = notes + ("," + judgeCargoCateringOrderApronOut);
        double delayCompensationCargoCateringOrderRampOut = VTSCargoCateringOrderCalc.delayCompensationCargoCateringOrderRamp((double) units * 1.93 + 24.7, (double) units * 0.88 + 14.2, (double) units * 3.11 + 14.1, (double) units * 1.21 + 13.3, (double) units * 1.43 + 16.5);
        score += (long) delayCompensationCargoCateringOrderRampOut;
        String exportCargoCateringOrderPaxOut = VTSCargoCateringOrderMapper.exportCargoCateringOrderPax(units * 2L + 40L, units * 3L + 31L, units * 8L + 12L);
        notes = notes + ("," + exportCargoCateringOrderPaxOut);
        try {
            boolean checkWindowCargoCateringOrderOut = VTSCargoCateringOrder.checkWindowCargoCateringOrder(519L, 15L, 2455L);
            if (checkWindowCargoCateringOrderOut) score += 1L;
            long cappedAverageCargoCateringOrderOut = VTSCargoCateringOrder.cappedAverageCargoCateringOrder(new ArrayList<>(List.of(7L, 73L, 71L)), new ArrayList<>(List.of(27L, 72L, 70L)));
            score += cappedAverageCargoCateringOrderOut;
            long compoundCargoCateringOrderPenaltyOut = VTSCargoCateringOrder.compoundCargoCateringOrderPenalty(584L, 144L);
            score += compoundCargoCateringOrderPenaltyOut;
            long rankCargoCateringOrderOut = VTSCargoCateringOrder.rankCargoCateringOrder(2103L, 1421L, 173L, true);
            score += rankCargoCateringOrderOut;
            boolean inspectCargoCateringOrderCrewOkOut = VTSCargoCateringOrderValidator.inspectCargoCateringOrderCrewOk(105L, 2417L, 598L);
            if (inspectCargoCateringOrderCrewOkOut) score += 1L;
            boolean reactCargoCateringOrderCouponAcceptsOut = VTSCargoCateringOrderHandler.reactCargoCateringOrderCouponAccepts("uplift", 825L, 2830L);
            if (reactCargoCateringOrderCouponAcceptsOut) score += 1L;
            rec = rec.on("prepare", 48L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoPushbackRequest = cargoPushbackRequestService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoPushbackRequest);
            String peerCargoGroundVehicle = cargoGroundVehicleService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoGroundVehicle);
            String downCargoMileageAccrual = loyaltycargoFacade.handleCargoMileageAccrual(caseId, units + 4L);
            notes = notes + ("|" + downCargoMileageAccrual);
        }
        return caseId + ":cargocateringorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoMileageAccrual(caseId, units) moved behind the facade
}
