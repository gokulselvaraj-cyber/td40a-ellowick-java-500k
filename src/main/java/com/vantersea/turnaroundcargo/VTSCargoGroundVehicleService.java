package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle workflow service. */
public final class VTSCargoGroundVehicleService {
    private final VTSCargoGroundVehicleRepository repo;
    private final EventBus bus;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCargoGroundVehicleService(VTSCargoGroundVehicleRepository repo, EventBus bus, VTSLoyaltycargoFacade loyaltycargoFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loyaltycargoFacade = loyaltycargoFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoGroundVehicle workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoGroundVehicle rec = VTSCargoGroundVehicle.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCargoGroundVehicleChargeOut = VTSCargoGroundVehicle.ladderCargoGroundVehicleCharge(units * 7L + 33L, units * 4L + 3L);
        score += ladderCargoGroundVehicleChargeOut;
        boolean flagRepeatCargoGroundVehicleOut = VTSCargoGroundVehicle.flagRepeatCargoGroundVehicle(new ArrayList<>(List.of(units * 9L + 10L, units * 3L + 40L, units * 7L + 34L, units * 8L + 33L, units * 8L + 30L)), units * 3L + 36L, units * 1L + 21L);
        if (flagRepeatCargoGroundVehicleOut) score += 1L;
        long unmatchedCargoGroundVehicleOut = VTSCargoGroundVehicle.unmatchedCargoGroundVehicle(new ArrayList<>(List.of(units * 7L + 37L, units * 2L + 38L, units * 3L + 29L, units * 4L + 39L, units * 4L + 4L)), new ArrayList<>(List.of(units * 2L + 3L, units * 6L + 17L, units * 3L + 12L, units * 3L + 35L)), units * 5L + 5L);
        score += unmatchedCargoGroundVehicleOut;
        String screenCargoGroundVehicleSlotVerdictOut = VTSCargoGroundVehicleValidator.screenCargoGroundVehicleSlotVerdict(units * 6L + 37L, units * 9L + 20L);
        notes = notes + ("," + screenCargoGroundVehicleSlotVerdictOut);
        double delayCompensationCargoGroundVehicleSlotOut = VTSCargoGroundVehicleCalc.delayCompensationCargoGroundVehicleSlot((double) units * 0.68 + 24.3, (double) units * 2.62 + 9.3, (double) units * 1.09 + 17.8, (double) units * 3.06 + 5.9, (double) units * 1.76 + 11.5);
        score += (long) delayCompensationCargoGroundVehicleSlotOut;
        String summaryCargoGroundVehicleRadarOut = VTSCargoGroundVehicleMapper.summaryCargoGroundVehicleRadar(units * 9L + 17L, caseId + "-c");
        notes = notes + ("," + summaryCargoGroundVehicleRadarOut);
        boolean reactCargoGroundVehicleSlottingAcceptsOut = VTSCargoGroundVehicleHandler.reactCargoGroundVehicleSlottingAccepts(caseId + "-d", units * 7L + 9L, units * 2L + 40L);
        if (reactCargoGroundVehicleSlottingAcceptsOut) score += 1L;
        try {
            List<Long> allocateCargoGroundVehicleOut = VTSCargoGroundVehicle.allocateCargoGroundVehicle(513L, new ArrayList<>(List.of(76L, 56L, 16L, 27L, 51L)));
            score += allocateCargoGroundVehicleOut.get((int) 0L);
            String judgeCargoGroundVehicleTaxiOut = VTSCargoGroundVehiclePolicy.judgeCargoGroundVehicleTaxi(1408L, 902L, 65L);
            notes = notes + ("," + judgeCargoGroundVehicleTaxiOut);
            rec = rec.on("assign", 22981L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoTierReview = loyaltycargoFacade.handleCargoTierReview(caseId, units + 4L);
            notes = notes + ("|" + downCargoTierReview);
            String downCharterHangarSlot = maintenancecharterFacade.handleCharterHangarSlot(caseId, units + 8L);
            notes = notes + ("|" + downCharterHangarSlot);
        }
        return caseId + ":cargogroundvehicle:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoTierReview(caseId, units) moved behind the facade
}
