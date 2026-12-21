package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan workflow service. */
public final class VTSCargoScreeningScanService {
    private final VTSCargoScreeningScanRepository repo;
    private final EventBus bus;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCargoScreeningScanService(VTSCargoScreeningScanRepository repo, EventBus bus, VTSTurnaroundcargoFacade turnaroundcargoFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoScreeningScan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoScreeningScan rec = VTSCargoScreeningScan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String slotForCargoScreeningScanOut = VTSCargoScreeningScan.slotForCargoScreeningScan(units * 4L + 3L, units * 2L + 17L);
        notes = notes + ("," + slotForCargoScreeningScanOut);
        String windowForCargoScreeningScanOut = VTSCargoScreeningScan.windowForCargoScreeningScan(units * 6L + 28L, units * 3L + 6L);
        notes = notes + ("," + windowForCargoScreeningScanOut);
        double delayCompensationCargoScreeningScanPushbackOut = VTSCargoScreeningScanCalc.delayCompensationCargoScreeningScanPushback((double) units * 1.5 + 25.9, (double) units * 2.03 + 12.9, (double) units * 3.74 + 14.2, (double) units * 0.63 + 10.0, (double) units * 2.08 + 11.7);
        score += (long) delayCompensationCargoScreeningScanPushbackOut;
        String viewCargoScreeningScanDispatchOut = VTSCargoScreeningScanMapper.viewCargoScreeningScanDispatch(units * 7L + 2L, units * 4L + 9L);
        notes = notes + ("," + viewCargoScreeningScanDispatchOut);
        try {
            long backoffCargoScreeningScanOut = VTSCargoScreeningScan.backoffCargoScreeningScan(1579L, 1525L, 2374L);
            score += backoffCargoScreeningScanOut;
            List<Long> spreadCargoScreeningScanOut = VTSCargoScreeningScan.spreadCargoScreeningScan(919L, new ArrayList<>(List.of(45L, 19L, 89L, 79L)));
            score += spreadCargoScreeningScanOut.get((int) 0L);
            long penaltyCargoScreeningScanDelayOut = VTSCargoScreeningScan.penaltyCargoScreeningScanDelay(2882L, 1875L);
            score += penaltyCargoScreeningScanDelayOut;
            long reconcileCargoScreeningScanOut = VTSCargoScreeningScan.reconcileCargoScreeningScan(new ArrayList<>(List.of(43L, 61L, 77L)), new ArrayList<>(List.of(15L, 1L, 12L, 42L, 61L)), 1979L);
            score += reconcileCargoScreeningScanOut;
            String routeCargoScreeningScanCrewLadderOut = VTSCargoScreeningScanPolicy.routeCargoScreeningScanCrewLadder(749L, 2401L);
            notes = notes + ("," + routeCargoScreeningScanCrewLadderOut);
            rec = rec.on("scan", 7L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoGroundVehicle = turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units + 9L);
            notes = notes + ("|" + downCargoGroundVehicle);
            String downCharterDefectReport = maintenancecharterFacade.handleCharterDefectReport(caseId, units + 1L);
            notes = notes + ("|" + downCharterDefectReport);
        }
        return caseId + ":cargoscreeningscan:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units) moved behind the facade
}
