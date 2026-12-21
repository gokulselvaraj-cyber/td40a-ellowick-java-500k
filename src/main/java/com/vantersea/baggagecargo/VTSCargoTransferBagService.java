package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag workflow service. */
public final class VTSCargoTransferBagService {
    private final VTSCargoTransferBagRepository repo;
    private final EventBus bus;
    private final VTSCargoScreeningScanService cargoScreeningScanService;
    private final VTSCargoLostReportService cargoLostReportService;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSCargoTransferBagService(VTSCargoTransferBagRepository repo, EventBus bus, VTSCargoScreeningScanService cargoScreeningScanService, VTSCargoLostReportService cargoLostReportService, VTSTurnaroundcargoFacade turnaroundcargoFacade, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoScreeningScanService = cargoScreeningScanService;
        this.cargoLostReportService = cargoLostReportService;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoTransferBag workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoTransferBag rec = VTSCargoTransferBag.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long locateCargoTransferBagTwinOut = VTSCargoTransferBag.locateCargoTransferBagTwin(new ArrayList<>(List.of(units * 6L + 35L, units * 9L + 34L, units * 6L + 1L, units * 3L + 38L)), units * 7L + 40L, units * 9L + 28L);
        score += locateCargoTransferBagTwinOut;
        long fairShareCargoTransferBagOut = VTSCargoTransferBag.fairShareCargoTransferBag(units * 5L + 31L, units * 3L + 31L);
        score += fairShareCargoTransferBagOut;
        String decideCargoTransferBagConnectOut = VTSCargoTransferBagPolicy.decideCargoTransferBagConnect(units * 3L + 33L, units * 5L + 9L, units * 4L + 19L);
        notes = notes + ("," + decideCargoTransferBagConnectOut);
        String exportCargoTransferBagWeatherOut = VTSCargoTransferBagMapper.exportCargoTransferBagWeather(units * 6L + 13L, units * 5L + 15L, caseId + "-d");
        notes = notes + ("," + exportCargoTransferBagWeatherOut);
        try {
            long trendCargoTransferBagOutlookOut = VTSCargoTransferBag.trendCargoTransferBagOutlook(new ArrayList<>(List.of(29L, 78L, 82L)), 2100L);
            score += trendCargoTransferBagOutlookOut;
            long prorateCargoTransferBagDaysOut = VTSCargoTransferBag.prorateCargoTransferBagDays(2022L, 2919L, 2227L);
            score += prorateCargoTransferBagDaysOut;
            long screenCargoTransferBagFareMaskOut = VTSCargoTransferBagValidator.screenCargoTransferBagFareMask(2120L, 272L);
            score += screenCargoTransferBagFareMaskOut;
            long absorbCargoTransferBagSlottingWeightOut = VTSCargoTransferBagHandler.absorbCargoTransferBagSlottingWeight("dispatch", 1650L, 2976L);
            score += absorbCargoTransferBagSlottingWeightOut;
            rec = rec.on("match", 15679L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoScreeningScan = cargoScreeningScanService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoScreeningScan);
            String peerCargoLostReport = cargoLostReportService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoLostReport);
            String downCargoGroundVehicle = turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units + 5L);
            notes = notes + ("|" + downCargoGroundVehicle);
            String downCargoComponentFit = maintenancecargoFacade.handleCargoComponentFit(caseId, units + 6L);
            notes = notes + ("|" + downCargoComponentFit);
        }
        return caseId + ":cargotransferbag:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoGroundVehicle(caseId, units) moved behind the facade
}
