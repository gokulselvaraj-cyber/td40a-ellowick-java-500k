package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask workflow service. */
public final class VTSCargoTurnaroundTaskService {
    private final VTSCargoTurnaroundTaskRepository repo;
    private final EventBus bus;
    private final VTSCargoGroundVehicleService cargoGroundVehicleService;
    private final VTSCargoFuelOrderService cargoFuelOrderService;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCargoTurnaroundTaskService(VTSCargoTurnaroundTaskRepository repo, EventBus bus, VTSCargoGroundVehicleService cargoGroundVehicleService, VTSCargoFuelOrderService cargoFuelOrderService, VTSLoyaltycargoFacade loyaltycargoFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroundVehicleService = cargoGroundVehicleService;
        this.cargoFuelOrderService = cargoFuelOrderService;
        this.loyaltycargoFacade = loyaltycargoFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoTurnaroundTask workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoTurnaroundTask rec = VTSCargoTurnaroundTask.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long luhnCargoTurnaroundTaskReferenceOut = VTSCargoTurnaroundTask.luhnCargoTurnaroundTaskReference(units * 6L + 36L);
        score += luhnCargoTurnaroundTaskReferenceOut;
        String routeCargoTurnaroundTaskFareLadderOut = VTSCargoTurnaroundTaskPolicy.routeCargoTurnaroundTaskFareLadder(units * 7L + 13L, units * 1L + 13L);
        notes = notes + ("," + routeCargoTurnaroundTaskFareLadderOut);
        String snapshotCargoTurnaroundTaskGalleyOut = VTSCargoTurnaroundTaskMapper.snapshotCargoTurnaroundTaskGalley(caseId + "-b", units * 2L + 7L);
        notes = notes + ("," + snapshotCargoTurnaroundTaskGalleyOut);
        try {
            List<Long> rationCargoTurnaroundTaskOut = VTSCargoTurnaroundTask.rationCargoTurnaroundTask(new ArrayList<>(List.of(37L, 39L, 13L, 27L)), 1300L);
            score += rationCargoTurnaroundTaskOut.get((int) 0L);
            long roundedPriceCargoTurnaroundTaskOut = VTSCargoTurnaroundTask.roundedPriceCargoTurnaroundTask(2991L, 492L, true);
            score += roundedPriceCargoTurnaroundTaskOut;
            long weighCargoTurnaroundTaskPriorityOut = VTSCargoTurnaroundTask.weighCargoTurnaroundTaskPriority(1603L, 2534L, 2667L, false);
            score += weighCargoTurnaroundTaskPriorityOut;
            boolean checkWindowCargoTurnaroundTaskOut = VTSCargoTurnaroundTask.checkWindowCargoTurnaroundTask(788L, 1215L, 2787L);
            if (checkWindowCargoTurnaroundTaskOut) score += 1L;
            String inspectCargoTurnaroundTaskPalletVerdictOut = VTSCargoTurnaroundTaskValidator.inspectCargoTurnaroundTaskPalletVerdict(465L, 969L);
            notes = notes + ("," + inspectCargoTurnaroundTaskPalletVerdictOut);
            boolean handleCargoTurnaroundTaskRadarAcceptsOut = VTSCargoTurnaroundTaskHandler.handleCargoTurnaroundTaskRadarAccepts("finish", 463L, 1463L);
            if (handleCargoTurnaroundTaskRadarAcceptsOut) score += 1L;
            rec = rec.on("start", 64L, 23L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoGroundVehicle = cargoGroundVehicleService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoGroundVehicle);
            String peerCargoFuelOrder = cargoFuelOrderService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoFuelOrder);
            String downCargoTierReview = loyaltycargoFacade.handleCargoTierReview(caseId, units + 8L);
            notes = notes + ("|" + downCargoTierReview);
            String downCharterFlightPlan = controlcharterFacade.handleCharterFlightPlan(caseId, units + 8L);
            notes = notes + ("|" + downCharterFlightPlan);
        }
        return caseId + ":cargoturnaroundtask:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoTierReview(caseId, units) moved behind the facade
}
