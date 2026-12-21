package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit workflow service. */
public final class VTSComponentFitService {
    private final VTSComponentFitRepository repo;
    private final EventBus bus;
    private final VTSEngineRunService engineRunService;
    private final VTSControlFacade controlFacade;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSComponentFitService(VTSComponentFitRepository repo, EventBus bus, VTSEngineRunService engineRunService, VTSControlFacade controlFacade, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.engineRunService = engineRunService;
        this.controlFacade = controlFacade;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // ComponentFit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSComponentFit rec = VTSComponentFit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighComponentFitPriorityOut = VTSComponentFit.weighComponentFitPriority(units * 7L + 9L, units * 2L + 35L, units * 8L + 23L, (units % 2L) == 0L);
        score += weighComponentFitPriorityOut;
        String windowForComponentFitOut = VTSComponentFit.windowForComponentFit(units * 5L + 12L, units * 9L + 37L);
        notes = notes + ("," + windowForComponentFitOut);
        long netDifferenceComponentFitOut = VTSComponentFit.netDifferenceComponentFit(new ArrayList<>(List.of(units * 3L + 28L, units * 4L + 23L, units * 4L + 2L, units * 7L + 29L)), new ArrayList<>(List.of(units * 5L + 37L, units * 4L + 29L, units * 6L + 1L)), units * 2L + 31L);
        score += netDifferenceComponentFitOut;
        String validateComponentFitTowNotesOut = VTSComponentFitValidator.validateComponentFitTowNotes(units * 2L + 6L, units * 6L + 32L);
        notes = notes + ("," + validateComponentFitTowNotesOut);
        String routeComponentFitLoadScoreOut = VTSComponentFitPolicy.routeComponentFitLoadScore(units * 7L + 31L, units * 1L + 18L, units * 2L + 2L);
        notes = notes + ("," + routeComponentFitLoadScoreOut);
        double deiceFluidLitresComponentFitTaxiOut = VTSComponentFitCalc.deiceFluidLitresComponentFitTaxi((double) units * 3.21 + 13.8, (double) units * 1.77 + 26.0, (double) units * 3.24 + 14.1);
        score += (long) deiceFluidLitresComponentFitTaxiOut;
        String labelComponentFitWeatherOut = VTSComponentFitMapper.labelComponentFitWeather(units * 1L + 21L, units * 4L + 5L, caseId + "-b");
        notes = notes + ("," + labelComponentFitWeatherOut);
        boolean receiveComponentFitFuelAcceptsOut = VTSComponentFitHandler.receiveComponentFitFuelAccepts(caseId + "-c", units * 2L + 27L, units * 3L + 17L);
        if (receiveComponentFitFuelAcceptsOut) score += 1L;
        try {
            long discountComponentFitOut = VTSComponentFit.discountComponentFit(2734L, 2913L, false);
            score += discountComponentFitOut;
            rec = rec.on("remove", 2797L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerEngineRun = engineRunService.process(caseId, units + 4L);
            notes = notes + ("|" + peerEngineRun);
            String downWeatherBrief = controlFacade.handleWeatherBrief(caseId, units + 7L);
            notes = notes + ("|" + downWeatherBrief);
            String downCargoComponentFit = maintenancecargoFacade.handleCargoComponentFit(caseId, units + 5L);
            notes = notes + ("|" + downCargoComponentFit);
        }
        return caseId + ":componentfit:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleWeatherBrief(caseId, units) moved behind the facade
}
