package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer workflow service. */
public final class VTSCargoContainerService {
    private final VTSCargoContainerRepository repo;
    private final EventBus bus;
    private final VTSCargoScreeningScanService cargoScreeningScanService;
    private final VTSCargoTransferBagService cargoTransferBagService;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;

    public VTSCargoContainerService(VTSCargoContainerRepository repo, EventBus bus, VTSCargoScreeningScanService cargoScreeningScanService, VTSCargoTransferBagService cargoTransferBagService, VTSTurnaroundcargoFacade turnaroundcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoScreeningScanService = cargoScreeningScanService;
        this.cargoTransferBagService = cargoTransferBagService;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoContainer workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoContainer rec = VTSCargoContainer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String windowForCargoContainerOut = VTSCargoContainer.windowForCargoContainer(units * 2L + 15L, units * 9L + 32L);
        notes = notes + ("," + windowForCargoContainerOut);
        long stepsPassedCargoContainerOut = VTSCargoContainer.stepsPassedCargoContainer(units * 7L + 32L, new ArrayList<>(List.of(units * 8L + 35L, units * 6L + 31L, units * 6L + 36L, units * 2L + 8L)));
        score += stepsPassedCargoContainerOut;
        long inspectCargoContainerRerouteMaskOut = VTSCargoContainerValidator.inspectCargoContainerRerouteMask(units * 9L + 33L, units * 1L + 14L);
        score += inspectCargoContainerRerouteMaskOut;
        String decideCargoContainerKioskTreeOut = VTSCargoContainerPolicy.decideCargoContainerKioskTree(units * 6L + 13L, units * 4L + 19L, units * 8L + 3L);
        notes = notes + ("," + decideCargoContainerKioskTreeOut);
        double tripFuelKgCargoContainerKioskOut = VTSCargoContainerCalc.tripFuelKgCargoContainerKiosk((double) units * 0.53 + 12.1, (double) units * 3.07 + 21.6, (double) units * 0.94 + 12.7, (double) units * 3.76 + 16.4);
        score += (long) tripFuelKgCargoContainerKioskOut;
        String snapshotCargoContainerApronOut = VTSCargoContainerMapper.snapshotCargoContainerApron(units * 9L + 34L, units * 9L + 25L, caseId + "-a");
        notes = notes + ("," + snapshotCargoContainerApronOut);
        try {
            long nearestCargoContainerPointOut = VTSCargoContainer.nearestCargoContainerPoint(616L, new ArrayList<>(List.of(20L, 11L, 64L, 75L, 22L)));
            score += nearestCargoContainerPointOut;
            long carryOverCargoContainerOut = VTSCargoContainer.carryOverCargoContainer(1752L, 1900L, 2063L);
            score += carryOverCargoContainerOut;
            long freeUnitCargoContainerOut = VTSCargoContainer.freeUnitCargoContainer(1933L, 1079L);
            score += freeUnitCargoContainerOut;
            boolean reactCargoContainerLoungeAcceptsOut = VTSCargoContainerHandler.reactCargoContainerLoungeAccepts("bag", 2665L, 877L);
            if (reactCargoContainerLoungeAcceptsOut) score += 1L;
            rec = rec.on("pack", 43L, 9L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoScreeningScan = cargoScreeningScanService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoScreeningScan);
            String peerCargoTransferBag = cargoTransferBagService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoTransferBag);
            String downCargoFuelOrder = turnaroundcargoFacade.handleCargoFuelOrder(caseId, units + 4L);
            notes = notes + ("|" + downCargoFuelOrder);
        }
        return caseId + ":cargocontainer:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoFuelOrder(caseId, units) moved behind the facade
}
