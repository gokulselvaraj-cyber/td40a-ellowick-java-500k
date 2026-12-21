package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** SeatMap workflow service. */
public final class VTSSeatMapService {
    private final VTSSeatMapRepository repo;
    private final EventBus bus;
    private final VTSGroupContractService groupContractService;
    private final VTSAncillarySaleService ancillarySaleService;
    private final VTSMaintenanceFacade maintenanceFacade;

    public VTSSeatMapService(VTSSeatMapRepository repo, EventBus bus, VTSGroupContractService groupContractService, VTSAncillarySaleService ancillarySaleService, VTSMaintenanceFacade maintenanceFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groupContractService = groupContractService;
        this.ancillarySaleService = ancillarySaleService;
        this.maintenanceFacade = maintenanceFacade;
    }

    public String process(String caseId, long units) {
        // SeatMap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSSeatMap rec = VTSSeatMap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long rankSeatMapOut = VTSSeatMap.rankSeatMap(units * 6L + 37L, units * 7L + 36L, units * 6L + 24L, (units % 2L) == 1L);
        score += rankSeatMapOut;
        long ageSeatMapOut = VTSSeatMap.ageSeatMap(units * 9L + 16L, units * 7L + 31L);
        score += ageSeatMapOut;
        boolean canProcessSeatMapOut = VTSSeatMap.canProcessSeatMap(units * 1L + 31L, units * 8L + 9L, units * 5L + 1L);
        if (canProcessSeatMapOut) score += 1L;
        long overflowCostSeatMapOut = VTSSeatMap.overflowCostSeatMap(units * 8L + 20L, units * 4L + 2L);
        score += overflowCostSeatMapOut;
        long screenSeatMapMealErrorsOut = VTSSeatMapValidator.screenSeatMapMealErrors(units * 4L + 26L, units * 9L + 18L);
        score += screenSeatMapMealErrorsOut;
        String rateSeatMapHangarOut = VTSSeatMapPolicy.rateSeatMapHangar(units * 9L + 15L, units * 9L + 36L, units * 8L + 25L);
        notes = notes + ("," + rateSeatMapHangarOut);
        double deiceFluidLitresSeatMapFuelOut = VTSSeatMapCalc.deiceFluidLitresSeatMapFuel((double) units * 2.1 + 19.1, (double) units * 2.94 + 25.5, (double) units * 2.42 + 25.9);
        score += (long) deiceFluidLitresSeatMapFuelOut;
        String snapshotSeatMapPushbackOut = VTSSeatMapMapper.snapshotSeatMapPushback(caseId + "-d", units * 1L + 5L);
        notes = notes + ("," + snapshotSeatMapPushbackOut);
        try {
            String hysteresisSeatMapOut = VTSSeatMap.hysteresisSeatMap(1640L, "agent");
            notes = notes + ("," + hysteresisSeatMapOut);
            boolean receiveSeatMapTurnAcceptsOut = VTSSeatMapHandler.receiveSeatMapTurnAccepts("lock", 1238L, 2911L);
            if (receiveSeatMapTurnAcceptsOut) score += 1L;
            rec = rec.on("publish", 25205L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerGroupContract = groupContractService.process(caseId, units + 8L);
            notes = notes + ("|" + peerGroupContract);
            String peerAncillarySale = ancillarySaleService.process(caseId, units + 3L);
            notes = notes + ("|" + peerAncillarySale);
            String downAirworthinessCheck = maintenanceFacade.handleAirworthinessCheck(caseId, units + 1L);
            notes = notes + ("|" + downAirworthinessCheck);
        }
        return caseId + ":seatmap:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleAirworthinessCheck(caseId, units) moved behind the facade
}
