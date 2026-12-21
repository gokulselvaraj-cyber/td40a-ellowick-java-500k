package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap workflow service. */
public final class VTSCargoSeatMapService {
    private final VTSCargoSeatMapRepository repo;
    private final EventBus bus;
    private final VTSCargoGroupContractService cargoGroupContractService;
    private final VTSCargoAncillarySaleService cargoAncillarySaleService;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSCargoSeatMapService(VTSCargoSeatMapRepository repo, EventBus bus, VTSCargoGroupContractService cargoGroupContractService, VTSCargoAncillarySaleService cargoAncillarySaleService, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroupContractService = cargoGroupContractService;
        this.cargoAncillarySaleService = cargoAncillarySaleService;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoSeatMap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoSeatMap rec = VTSCargoSeatMap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String auditCargoSeatMapOut = VTSCargoSeatMap.auditCargoSeatMap(caseId + "-d", caseId + "-a", units * 5L + 18L, units * 3L + 3L);
        notes = notes + ("," + auditCargoSeatMapOut);
        long locateCargoSeatMapTwinOut = VTSCargoSeatMap.locateCargoSeatMapTwin(new ArrayList<>(List.of(units * 6L + 4L, units * 5L + 25L, units * 9L + 28L)), units * 3L + 2L, units * 9L + 36L);
        score += locateCargoSeatMapTwinOut;
        long headroomCargoSeatMapOut = VTSCargoSeatMap.headroomCargoSeatMap(units * 2L + 33L, units * 5L + 20L);
        score += headroomCargoSeatMapOut;
        double crewDutyHoursCargoSeatMapSectorOut = VTSCargoSeatMapCalc.crewDutyHoursCargoSeatMapSector((double) units * 3.46 + 19.8, (double) units * 2.04 + 24.9, (double) units * 2.03 + 3.4);
        score += (long) crewDutyHoursCargoSeatMapSectorOut;
        String snapshotCargoSeatMapTaxiOut = VTSCargoSeatMapMapper.snapshotCargoSeatMapTaxi(caseId + "-b", units * 2L + 6L);
        notes = notes + ("," + snapshotCargoSeatMapTaxiOut);
        try {
            long priceCargoSeatMapBlockWeightOut = VTSCargoSeatMap.priceCargoSeatMapBlockWeight(2993L);
            score += priceCargoSeatMapBlockWeightOut;
            long weighCargoSeatMapPriorityOut = VTSCargoSeatMap.weighCargoSeatMapPriority(1197L, 2192L, 1229L, true);
            score += weighCargoSeatMapPriorityOut;
            boolean validateCargoSeatMapDispatchOkOut = VTSCargoSeatMapValidator.validateCargoSeatMapDispatchOk(1275L, 1768L);
            if (validateCargoSeatMapDispatchOkOut) score += 1L;
            String decideCargoSeatMapUpgradeOut = VTSCargoSeatMapPolicy.decideCargoSeatMapUpgrade(1330L, 2380L, 2067L);
            notes = notes + ("," + decideCargoSeatMapUpgradeOut);
            String absorbCargoSeatMapCouponStrictOut = VTSCargoSeatMapHandler.absorbCargoSeatMapCouponStrict("coupon", 2749L, 37L);
            notes = notes + ("," + absorbCargoSeatMapCouponStrictOut);
            rec = rec.on("publish", 87L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoGroupContract = cargoGroupContractService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCargoGroupContract);
            String peerCargoAncillarySale = cargoAncillarySaleService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoAncillarySale);
            String downCargoEngineRun = maintenancecargoFacade.handleCargoEngineRun(caseId, units + 4L);
            notes = notes + ("|" + downCargoEngineRun);
        }
        return caseId + ":cargoseatmap:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoEngineRun(caseId, units) moved behind the facade
}
