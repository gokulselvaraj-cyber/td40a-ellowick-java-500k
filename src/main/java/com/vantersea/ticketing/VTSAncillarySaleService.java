package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale workflow service. */
public final class VTSAncillarySaleService {
    private final VTSAncillarySaleRepository repo;
    private final EventBus bus;
    private final VTSGroupContractService groupContractService;
    private final VTSMaintenanceFacade maintenanceFacade;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;

    public VTSAncillarySaleService(VTSAncillarySaleRepository repo, EventBus bus, VTSGroupContractService groupContractService, VTSMaintenanceFacade maintenanceFacade, VTSTurnaroundcargoFacade turnaroundcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groupContractService = groupContractService;
        this.maintenanceFacade = maintenanceFacade;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
    }

    public String process(String caseId, long units) {
        // AncillarySale workflow: derive, validate rules, persist, publish, hand over downstream
        VTSAncillarySale rec = VTSAncillarySale.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bucketAncillarySaleOut = VTSAncillarySale.bucketAncillarySale(units * 5L + 3L, units * 4L + 17L);
        score += bucketAncillarySaleOut;
        double yieldPerMileAncillarySaleBoardingOut = VTSAncillarySaleCalc.yieldPerMileAncillarySaleBoarding((double) units * 1.69 + 24.4, (double) units * 2.0 + 13.5);
        score += (long) yieldPerMileAncillarySaleBoardingOut;
        String labelAncillarySaleUpgradeOut = VTSAncillarySaleMapper.labelAncillarySaleUpgrade(units * 5L + 1L, caseId + "-d");
        notes = notes + ("," + labelAncillarySaleUpgradeOut);
        try {
            long scoreAncillarySaleOut = VTSAncillarySale.scoreAncillarySale(395L, 1484L, 637L, true);
            score += scoreAncillarySaleOut;
            long roundedPriceAncillarySaleOut = VTSAncillarySale.roundedPriceAncillarySale(1286L, 1832L, false);
            score += roundedPriceAncillarySaleOut;
            long routeApprovalAncillarySaleOut = VTSAncillarySale.routeApprovalAncillarySale(83L, 1653L);
            score += routeApprovalAncillarySaleOut;
            long stepsPassedAncillarySaleOut = VTSAncillarySale.stepsPassedAncillarySale(770L, new ArrayList<>(List.of(61L, 82L, 89L, 55L)));
            score += stepsPassedAncillarySaleOut;
            rec = rec.on("charge", 2188L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerGroupContract = groupContractService.process(caseId, units + 7L);
            notes = notes + ("|" + peerGroupContract);
            String downHangarSlot = maintenanceFacade.handleHangarSlot(caseId, units + 5L);
            notes = notes + ("|" + downHangarSlot);
            String downCargoTurnaroundTask = turnaroundcargoFacade.handleCargoTurnaroundTask(caseId, units + 9L);
            notes = notes + ("|" + downCargoTurnaroundTask);
        }
        return caseId + ":ancillarysale:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleHangarSlot(caseId, units) moved behind the facade
}
