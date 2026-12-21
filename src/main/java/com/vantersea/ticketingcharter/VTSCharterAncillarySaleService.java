package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale workflow service. */
public final class VTSCharterAncillarySaleService {
    private final VTSCharterAncillarySaleRepository repo;
    private final EventBus bus;
    private final VTSCharterGroupContractService charterGroupContractService;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterAncillarySaleService(VTSCharterAncillarySaleRepository repo, EventBus bus, VTSCharterGroupContractService charterGroupContractService, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGroupContractService = charterGroupContractService;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterAncillarySale workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterAncillarySale rec = VTSCharterAncillarySale.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long compoundCharterAncillarySalePenaltyOut = VTSCharterAncillarySale.compoundCharterAncillarySalePenalty(units * 6L + 32L, units * 9L + 9L);
        score += compoundCharterAncillarySalePenaltyOut;
        long steadyBandCharterAncillarySaleOut = VTSCharterAncillarySale.steadyBandCharterAncillarySale(units * 8L + 33L, units * 5L + 39L);
        score += steadyBandCharterAncillarySaleOut;
        double ancillaryShareCharterAncillarySalePalletOut = VTSCharterAncillarySaleCalc.ancillaryShareCharterAncillarySalePallet((double) units * 2.81 + 1.7, (double) units * 1.44 + 16.6);
        score += (long) ancillaryShareCharterAncillarySalePalletOut;
        String summaryCharterAncillarySaleDispatchOut = VTSCharterAncillarySaleMapper.summaryCharterAncillarySaleDispatch(caseId + "-d", units * 2L + 9L);
        notes = notes + ("," + summaryCharterAncillarySaleDispatchOut);
        try {
            long carryOverCharterAncillarySaleOut = VTSCharterAncillarySale.carryOverCharterAncillarySale(904L, 2779L, 1275L);
            score += carryOverCharterAncillarySaleOut;
            boolean canProcessCharterAncillarySaleOut = VTSCharterAncillarySale.canProcessCharterAncillarySale(574L, 467L, 2088L);
            if (canProcessCharterAncillarySaleOut) score += 1L;
            long vetCharterAncillarySaleCrewMaskOut = VTSCharterAncillarySaleValidator.vetCharterAncillarySaleCrewMask(2273L, 903L);
            score += vetCharterAncillarySaleCrewMaskOut;
            String decideCharterAncillarySaleMileageTreeOut = VTSCharterAncillarySalePolicy.decideCharterAncillarySaleMileageTree(2018L, 1687L, 816L);
            notes = notes + ("," + decideCharterAncillarySaleMileageTreeOut);
            rec = rec.on("charge", 30643L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_BOOKING_PAID, caseId + ":" + score);
        bus.publish(Topics.VTS_CHARTER_TICKET_VOIDED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterGroupContract = charterGroupContractService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterGroupContract);
            String downCharterComponentFit = maintenancecharterFacade.handleCharterComponentFit(caseId, units + 5L);
            notes = notes + ("|" + downCharterComponentFit);
        }
        return caseId + ":charterancillarysale:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterComponentFit(caseId, units) moved behind the facade
}
