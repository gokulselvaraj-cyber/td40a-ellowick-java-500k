package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap workflow service. */
public final class VTSCharterSeatMapService {
    private final VTSCharterSeatMapRepository repo;
    private final EventBus bus;
    private final VTSCharterGroupContractService charterGroupContractService;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterSeatMapService(VTSCharterSeatMapRepository repo, EventBus bus, VTSCharterGroupContractService charterGroupContractService, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGroupContractService = charterGroupContractService;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterSeatMap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterSeatMap rec = VTSCharterSeatMap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String auditCharterSeatMapOut = VTSCharterSeatMap.auditCharterSeatMap(caseId + "-c", caseId + "-c", units * 2L + 30L, units * 2L + 25L);
        notes = notes + ("," + auditCharterSeatMapOut);
        boolean flagRepeatCharterSeatMapOut = VTSCharterSeatMap.flagRepeatCharterSeatMap(new ArrayList<>(List.of(units * 1L + 25L, units * 9L + 29L, units * 8L + 26L, units * 9L + 8L, units * 4L + 34L)), units * 8L + 32L, units * 8L + 38L);
        if (flagRepeatCharterSeatMapOut) score += 1L;
        String decideCharterSeatMapWeatherMemberOut = VTSCharterSeatMapPolicy.decideCharterSeatMapWeatherMember(units * 7L + 26L, units * 7L + 26L, (units % 2L) == 1L);
        notes = notes + ("," + decideCharterSeatMapWeatherMemberOut);
        double loadFactorPctCharterSeatMapSlottingOut = VTSCharterSeatMapCalc.loadFactorPctCharterSeatMapSlotting((double) units * 3.83 + 20.5, (double) units * 3.6 + 22.5);
        score += (long) loadFactorPctCharterSeatMapSlottingOut;
        String viewCharterSeatMapUpliftOut = VTSCharterSeatMapMapper.viewCharterSeatMapUplift(caseId + "-a", units * 3L + 13L);
        notes = notes + ("," + viewCharterSeatMapUpliftOut);
        long respondCharterSeatMapMealAmountOut = VTSCharterSeatMapHandler.respondCharterSeatMapMealAmount(caseId + "-c", units * 7L + 29L, units * 3L + 7L);
        score += respondCharterSeatMapMealAmountOut;
        try {
            long backoffCharterSeatMapOut = VTSCharterSeatMap.backoffCharterSeatMap(624L, 2910L, 2367L);
            score += backoffCharterSeatMapOut;
            long stepsPassedCharterSeatMapOut = VTSCharterSeatMap.stepsPassedCharterSeatMap(1570L, new ArrayList<>(List.of(36L, 39L, 4L, 72L, 45L)));
            score += stepsPassedCharterSeatMapOut;
            rec = rec.on("publish", 332L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterGroupContract = charterGroupContractService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterGroupContract);
            String downCharterComponentFit = maintenancecharterFacade.handleCharterComponentFit(caseId, units + 9L);
            notes = notes + ("|" + downCharterComponentFit);
        }
        return caseId + ":charterseatmap:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterComponentFit(caseId, units) moved behind the facade
}
