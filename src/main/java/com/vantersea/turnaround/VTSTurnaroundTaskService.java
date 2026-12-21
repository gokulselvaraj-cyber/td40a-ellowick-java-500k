package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask workflow service. */
public final class VTSTurnaroundTaskService {
    private final VTSTurnaroundTaskRepository repo;
    private final EventBus bus;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSLoyaltyFacade loyaltyFacade;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;

    public VTSTurnaroundTaskService(VTSTurnaroundTaskRepository repo, EventBus bus, VTSGroundVehicleService groundVehicleService, VTSLoyaltyFacade loyaltyFacade, VTSLoyaltycargoFacade loyaltycargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groundVehicleService = groundVehicleService;
        this.loyaltyFacade = loyaltyFacade;
        this.loyaltycargoFacade = loyaltycargoFacade;
    }

    public String process(String caseId, long units) {
        // TurnaroundTask workflow: derive, validate rules, persist, publish, hand over downstream
        VTSTurnaroundTask rec = VTSTurnaroundTask.derive(caseId, units);
        long score = 0L;
        String notes = "";
        double crewDutyHoursTurnaroundTaskUpliftOut = VTSTurnaroundTaskCalc.crewDutyHoursTurnaroundTaskUplift((double) units * 3.01 + 17.0, (double) units * 2.92 + 18.0, (double) units * 3.0 + 23.3);
        score += (long) crewDutyHoursTurnaroundTaskUpliftOut;
        String digestTurnaroundTaskSlottingOut = VTSTurnaroundTaskMapper.digestTurnaroundTaskSlotting(caseId + "-d", units * 7L + 22L);
        notes = notes + ("," + digestTurnaroundTaskSlottingOut);
        try {
            long tallyTurnaroundTaskRerouteWeightOut = VTSTurnaroundTask.tallyTurnaroundTaskRerouteWeight(288L);
            score += tallyTurnaroundTaskRerouteWeightOut;
            long luhnTurnaroundTaskReferenceOut = VTSTurnaroundTask.luhnTurnaroundTaskReference(681L);
            score += luhnTurnaroundTaskReferenceOut;
            long averageTurnaroundTaskWeightedOut = VTSTurnaroundTask.averageTurnaroundTaskWeighted(new ArrayList<>(List.of(33L, 75L, 10L)), new ArrayList<>(List.of(14L, 40L, 22L)));
            score += averageTurnaroundTaskWeightedOut;
            long nearestTurnaroundTaskPointOut = VTSTurnaroundTask.nearestTurnaroundTaskPoint(427L, new ArrayList<>(List.of(71L, 21L, 27L, 28L)));
            score += nearestTurnaroundTaskPointOut;
            long steppedPenaltyTurnaroundTaskOut = VTSTurnaroundTask.steppedPenaltyTurnaroundTask(2026L, 2445L);
            score += steppedPenaltyTurnaroundTaskOut;
            long apportionTurnaroundTaskOut = VTSTurnaroundTask.apportionTurnaroundTask(793L, 1842L, 1895L);
            score += apportionTurnaroundTaskOut;
            String routeTurnaroundTaskTurnOut = VTSTurnaroundTaskPolicy.routeTurnaroundTaskTurn(2482L, 753L, 1515L);
            notes = notes + ("," + routeTurnaroundTaskTurnOut);
            boolean receiveTurnaroundTaskMealAcceptsOut = VTSTurnaroundTaskHandler.receiveTurnaroundTaskMealAccepts("unknown", 2983L, 2848L);
            if (receiveTurnaroundTaskMealAcceptsOut) score += 1L;
            rec = rec.on("start", 15L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerGroundVehicle = groundVehicleService.process(caseId, units + 5L);
            notes = notes + ("|" + peerGroundVehicle);
            String downMileageAccrual = loyaltyFacade.handleMileageAccrual(caseId, units + 6L);
            notes = notes + ("|" + downMileageAccrual);
            String downCargoFrequentFlyer = loyaltycargoFacade.handleCargoFrequentFlyer(caseId, units + 3L);
            notes = notes + ("|" + downCargoFrequentFlyer);
        }
        return caseId + ":turnaroundtask:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handleMileageAccrual(caseId, units) moved behind the facade
}
