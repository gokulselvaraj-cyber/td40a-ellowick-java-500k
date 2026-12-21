package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun workflow service. */
public final class VTSCargoEngineRunService {
    private final VTSCargoEngineRunRepository repo;
    private final EventBus bus;
    private final VTSCargoHangarSlotService cargoHangarSlotService;
    private final VTSCargoAirworthinessCheckService cargoAirworthinessCheckService;
    private final VTSControlcargoFacade controlcargoFacade;
    private final VTSTicketingcharterFacade ticketingcharterFacade;

    public VTSCargoEngineRunService(VTSCargoEngineRunRepository repo, EventBus bus, VTSCargoHangarSlotService cargoHangarSlotService, VTSCargoAirworthinessCheckService cargoAirworthinessCheckService, VTSControlcargoFacade controlcargoFacade, VTSTicketingcharterFacade ticketingcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoHangarSlotService = cargoHangarSlotService;
        this.cargoAirworthinessCheckService = cargoAirworthinessCheckService;
        this.controlcargoFacade = controlcargoFacade;
        this.ticketingcharterFacade = ticketingcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoEngineRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoEngineRun rec = VTSCargoEngineRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCargoEngineRunOut = VTSCargoEngineRun.staggerCargoEngineRun(units * 3L + 36L, units * 7L + 7L, units * 3L + 22L);
        score += staggerCargoEngineRunOut;
        long windowCargoEngineRunMeanOut = VTSCargoEngineRun.windowCargoEngineRunMean(new ArrayList<>(List.of(units * 8L + 4L, units * 9L + 7L, units * 9L + 23L, units * 2L + 9L)), units * 5L + 31L);
        score += windowCargoEngineRunMeanOut;
        long priceCargoEngineRunBagWeightOut = VTSCargoEngineRun.priceCargoEngineRunBagWeight(units * 8L + 32L);
        score += priceCargoEngineRunBagWeightOut;
        String digestCargoEngineRunMealOut = VTSCargoEngineRunMapper.digestCargoEngineRunMeal((double) units * 1.83 + 3.8, (double) units * 2.04 + 25.1);
        notes = notes + ("," + digestCargoEngineRunMealOut);
        try {
            long trendCargoEngineRunOutlookOut = VTSCargoEngineRun.trendCargoEngineRunOutlook(new ArrayList<>(List.of(47L, 82L, 40L, 33L)), 777L);
            score += trendCargoEngineRunOutlookOut;
            long forecastCargoEngineRunRecentOut = VTSCargoEngineRun.forecastCargoEngineRunRecent(new ArrayList<>(List.of(68L, 21L, 24L)));
            score += forecastCargoEngineRunRecentOut;
            String rateCargoEngineRunSlottingTreeOut = VTSCargoEngineRunPolicy.rateCargoEngineRunSlottingTree(2393L, 182L, 512L);
            notes = notes + ("," + rateCargoEngineRunSlottingTreeOut);
            rec = rec.on("run", 28992L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_DEFECT_RAISED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoHangarSlot = cargoHangarSlotService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoHangarSlot);
            String peerCargoAirworthinessCheck = cargoAirworthinessCheckService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoAirworthinessCheck);
            String downCargoAirspaceNotice = controlcargoFacade.handleCargoAirspaceNotice(caseId, units + 8L);
            notes = notes + ("|" + downCargoAirspaceNotice);
            String downCharterSeatMap = ticketingcharterFacade.handleCharterSeatMap(caseId, units + 3L);
            notes = notes + ("|" + downCharterSeatMap);
        }
        return caseId + ":cargoenginerun:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoAirspaceNotice(caseId, units) moved behind the facade
}
