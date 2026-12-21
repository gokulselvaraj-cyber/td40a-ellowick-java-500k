package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag workflow service. */
public final class VTSCharterTransferBagService {
    private final VTSCharterTransferBagRepository repo;
    private final EventBus bus;
    private final VTSCharterScreeningScanService charterScreeningScanService;
    private final VTSCharterLostReportService charterLostReportService;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterTransferBagService(VTSCharterTransferBagRepository repo, EventBus bus, VTSCharterScreeningScanService charterScreeningScanService, VTSCharterLostReportService charterLostReportService, VTSTurnaroundcharterFacade turnaroundcharterFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterScreeningScanService = charterScreeningScanService;
        this.charterLostReportService = charterLostReportService;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterTransferBag workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterTransferBag rec = VTSCharterTransferBag.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String classifyCharterTransferBagLoadOut = VTSCharterTransferBag.classifyCharterTransferBagLoad((double) units * 0.81 + 27.5, (double) units * 0.8 + 1.9, (double) units * 3.95 + 23.2);
        notes = notes + ("," + classifyCharterTransferBagLoadOut);
        long penaltyCharterTransferBagDelayOut = VTSCharterTransferBag.penaltyCharterTransferBagDelay(units * 4L + 38L, units * 3L + 7L);
        score += penaltyCharterTransferBagDelayOut;
        double bagExcessFeeCharterTransferBagBeltOut = VTSCharterTransferBagCalc.bagExcessFeeCharterTransferBagBelt((double) units * 2.49 + 8.3, (double) units * 2.45 + 25.4, (double) units * 3.21 + 18.6, (double) units * 3.98 + 16.1);
        score += (long) bagExcessFeeCharterTransferBagBeltOut;
        String labelCharterTransferBagMileageOut = VTSCharterTransferBagMapper.labelCharterTransferBagMileage(caseId + "-d", units * 8L + 39L, units * 8L + 23L);
        notes = notes + ("," + labelCharterTransferBagMileageOut);
        try {
            long priceCharterTransferBagTailWeightOut = VTSCharterTransferBag.priceCharterTransferBagTailWeight(2722L);
            score += priceCharterTransferBagTailWeightOut;
            long parityCharterTransferBagOut = VTSCharterTransferBag.parityCharterTransferBag(893L);
            score += parityCharterTransferBagOut;
            List<Long> rationCharterTransferBagOut = VTSCharterTransferBag.rationCharterTransferBag(new ArrayList<>(List.of(74L, 39L, 43L, 72L, 62L)), 2336L);
            score += rationCharterTransferBagOut.get((int) 0L);
            String handleCharterTransferBagUpgradeOut = VTSCharterTransferBagHandler.handleCharterTransferBagUpgrade("tow", 1846L);
            notes = notes + ("," + handleCharterTransferBagUpgradeOut);
            rec = rec.on("match", 19981L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterScreeningScan = charterScreeningScanService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterScreeningScan);
            String peerCharterLostReport = charterLostReportService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterLostReport);
            String downCharterTurnaroundTask = turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units + 5L);
            notes = notes + ("|" + downCharterTurnaroundTask);
            String downCharterAirworthinessCheck = maintenancecharterFacade.handleCharterAirworthinessCheck(caseId, units + 3L);
            notes = notes + ("|" + downCharterAirworthinessCheck);
        }
        return caseId + ":chartertransferbag:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units) moved behind the facade
}
