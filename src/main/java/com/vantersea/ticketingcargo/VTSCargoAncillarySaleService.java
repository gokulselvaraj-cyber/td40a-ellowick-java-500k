package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale workflow service. */
public final class VTSCargoAncillarySaleService {
    private final VTSCargoAncillarySaleRepository repo;
    private final EventBus bus;
    private final VTSCargoGroupContractService cargoGroupContractService;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSCargoAncillarySaleService(VTSCargoAncillarySaleRepository repo, EventBus bus, VTSCargoGroupContractService cargoGroupContractService, VTSMaintenancecargoFacade maintenancecargoFacade, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroupContractService = cargoGroupContractService;
        this.maintenancecargoFacade = maintenancecargoFacade;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoAncillarySale workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoAncillarySale rec = VTSCargoAncillarySale.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean canProcessCargoAncillarySaleOut = VTSCargoAncillarySale.canProcessCargoAncillarySale(units * 7L + 34L, units * 7L + 17L, units * 6L + 28L);
        if (canProcessCargoAncillarySaleOut) score += 1L;
        long discountCargoAncillarySaleOut = VTSCargoAncillarySale.discountCargoAncillarySale(units * 3L + 16L, units * 5L + 33L, (units % 2L) == 1L);
        score += discountCargoAncillarySaleOut;
        String classifyCargoAncillarySaleTaxiMemberOut = VTSCargoAncillarySalePolicy.classifyCargoAncillarySaleTaxiMember(units * 6L + 26L, units * 8L + 24L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCargoAncillarySaleTaxiMemberOut);
        double deiceFluidLitresCargoAncillarySaleUpliftOut = VTSCargoAncillarySaleCalc.deiceFluidLitresCargoAncillarySaleUplift((double) units * 3.15 + 22.3, (double) units * 2.68 + 15.5, (double) units * 1.0 + 26.2);
        score += (long) deiceFluidLitresCargoAncillarySaleUpliftOut;
        String summaryCargoAncillarySaleRampOut = VTSCargoAncillarySaleMapper.summaryCargoAncillarySaleRamp(units * 4L + 9L, caseId + "-b");
        notes = notes + ("," + summaryCargoAncillarySaleRampOut);
        try {
            long pointsLoadingCargoAncillarySaleOut = VTSCargoAncillarySale.pointsLoadingCargoAncillarySale(2205L, 2485L);
            score += pointsLoadingCargoAncillarySaleOut;
            long trimmedAverageCargoAncillarySaleOut = VTSCargoAncillarySale.trimmedAverageCargoAncillarySale(new ArrayList<>(List.of(17L, 58L, 64L, 45L)), new ArrayList<>(List.of(26L, 43L, 84L)));
            score += trimmedAverageCargoAncillarySaleOut;
            long roundedPriceCargoAncillarySaleOut = VTSCargoAncillarySale.roundedPriceCargoAncillarySale(1792L, 135L, false);
            score += roundedPriceCargoAncillarySaleOut;
            List<Long> rationCargoAncillarySaleOut = VTSCargoAncillarySale.rationCargoAncillarySale(new ArrayList<>(List.of(80L, 46L, 65L)), 2112L);
            score += rationCargoAncillarySaleOut.get((int) 0L);
            rec = rec.on("charge", 86L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoGroupContract = cargoGroupContractService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoGroupContract);
            String downCargoAirworthinessCheck = maintenancecargoFacade.handleCargoAirworthinessCheck(caseId, units + 6L);
            notes = notes + ("|" + downCargoAirworthinessCheck);
            String downCharterTrainingRecord = crewcharterFacade.handleCharterTrainingRecord(caseId, units + 9L);
            notes = notes + ("|" + downCharterTrainingRecord);
        }
        return caseId + ":cargoancillarysale:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoAirworthinessCheck(caseId, units) moved behind the facade
}
