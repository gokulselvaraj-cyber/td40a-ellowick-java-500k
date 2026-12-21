package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem workflow service. */
public final class VTSCargoBaggageItemService {
    private final VTSCargoBaggageItemRepository repo;
    private final EventBus bus;
    private final VTSCargoContainerService cargoContainerService;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;
    private final VTSFlightopscharterFacade flightopscharterFacade;

    public VTSCargoBaggageItemService(VTSCargoBaggageItemRepository repo, EventBus bus, VTSCargoContainerService cargoContainerService, VTSTurnaroundcargoFacade turnaroundcargoFacade, VTSFlightopscharterFacade flightopscharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoContainerService = cargoContainerService;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
        this.flightopscharterFacade = flightopscharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoBaggageItem workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoBaggageItem rec = VTSCargoBaggageItem.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCargoBaggageItemOut = VTSCargoBaggageItem.roundedPriceCargoBaggageItem(units * 2L + 18L, units * 3L + 36L, (units % 2L) == 1L);
        score += roundedPriceCargoBaggageItemOut;
        String calendarCargoBaggageItemOut = VTSCargoBaggageItem.calendarCargoBaggageItem(units * 7L + 9L, units * 9L + 34L);
        notes = notes + ("," + calendarCargoBaggageItemOut);
        long vetCargoBaggageItemCabinErrorsOut = VTSCargoBaggageItemValidator.vetCargoBaggageItemCabinErrors((double) units * 1.91 + 8.0, units * 2L + 26L);
        score += vetCargoBaggageItemCabinErrorsOut;
        double deiceFluidLitresCargoBaggageItemApronOut = VTSCargoBaggageItemCalc.deiceFluidLitresCargoBaggageItemApron((double) units * 3.97 + 5.9, (double) units * 1.1 + 9.1, (double) units * 1.6 + 27.8);
        score += (long) deiceFluidLitresCargoBaggageItemApronOut;
        String snapshotCargoBaggageItemConnectOut = VTSCargoBaggageItemMapper.snapshotCargoBaggageItemConnect(caseId + "-b", (double) units * 1.5 + 7.4);
        notes = notes + ("," + snapshotCargoBaggageItemConnectOut);
        boolean absorbCargoBaggageItemDispatchAcceptsOut = VTSCargoBaggageItemHandler.absorbCargoBaggageItemDispatchAccepts(caseId + "-a", units * 5L + 37L, units * 3L + 18L);
        if (absorbCargoBaggageItemDispatchAcceptsOut) score += 1L;
        try {
            long nearestCargoBaggageItemPointOut = VTSCargoBaggageItem.nearestCargoBaggageItemPoint(992L, new ArrayList<>(List.of(6L, 55L, 57L, 42L)));
            score += nearestCargoBaggageItemPointOut;
            boolean checkWindowCargoBaggageItemOut = VTSCargoBaggageItem.checkWindowCargoBaggageItem(2621L, 448L, 2857L);
            if (checkWindowCargoBaggageItemOut) score += 1L;
            rec = rec.on("screen", 67L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoContainer = cargoContainerService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoContainer);
            String downCargoTurnaroundTask = turnaroundcargoFacade.handleCargoTurnaroundTask(caseId, units + 2L);
            notes = notes + ("|" + downCargoTurnaroundTask);
            String downCharterAircraft = flightopscharterFacade.handleCharterAircraft(caseId, units + 7L);
            notes = notes + ("|" + downCharterAircraft);
        }
        return caseId + ":cargobaggageitem:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoTurnaroundTask(caseId, units) moved behind the facade
}
