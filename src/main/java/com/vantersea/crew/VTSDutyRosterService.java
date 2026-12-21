package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster workflow service. */
public final class VTSDutyRosterService {
    private final VTSDutyRosterRepository repo;
    private final EventBus bus;
    private final VTSCrewSwapService crewSwapService;
    private final VTSBaggageFacade baggageFacade;

    public VTSDutyRosterService(VTSDutyRosterRepository repo, EventBus bus, VTSCrewSwapService crewSwapService, VTSBaggageFacade baggageFacade) {
        this.repo = repo;
        this.bus = bus;
        this.crewSwapService = crewSwapService;
        this.baggageFacade = baggageFacade;
    }

    public String process(String caseId, long units) {
        // DutyRoster workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDutyRoster rec = VTSDutyRoster.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean canProcessDutyRosterOut = VTSDutyRoster.canProcessDutyRoster(units * 5L + 33L, units * 4L + 6L, units * 1L + 34L);
        if (canProcessDutyRosterOut) score += 1L;
        List<Long> rationDutyRosterOut = VTSDutyRoster.rationDutyRoster(new ArrayList<>(List.of(units * 5L + 11L, units * 1L + 11L, units * 1L + 10L, units * 9L + 12L, units * 9L + 24L)), units * 6L + 1L);
        score += rationDutyRosterOut.get((int) 0L);
        double loadFactorPctDutyRosterStandOut = VTSDutyRosterCalc.loadFactorPctDutyRosterStand((double) units * 3.18 + 6.7, (double) units * 2.37 + 14.1);
        score += (long) loadFactorPctDutyRosterStandOut;
        String labelDutyRosterRerouteOut = VTSDutyRosterMapper.labelDutyRosterReroute((double) units * 1.21 + 5.8, units * 7L + 17L, units * 8L + 19L);
        notes = notes + ("," + labelDutyRosterRerouteOut);
        try {
            boolean flagRepeatDutyRosterOut = VTSDutyRoster.flagRepeatDutyRoster(new ArrayList<>(List.of(35L, 5L, 36L)), 1684L, 845L);
            if (flagRepeatDutyRosterOut) score += 1L;
            long windowDutyRosterMeanOut = VTSDutyRoster.windowDutyRosterMean(new ArrayList<>(List.of(41L, 16L, 60L, 88L)), 1804L);
            score += windowDutyRosterMeanOut;
            String auditDutyRosterOut = VTSDutyRoster.auditDutyRoster("batch", "batch", 1175L, 2980L);
            notes = notes + ("," + auditDutyRosterOut);
            long ladderDutyRosterChargeOut = VTSDutyRoster.ladderDutyRosterCharge(1609L, 1330L);
            score += ladderDutyRosterChargeOut;
            long validateDutyRosterTaxiMaskOut = VTSDutyRosterValidator.validateDutyRosterTaxiMask(50L, 492L);
            score += validateDutyRosterTaxiMaskOut;
            long reactDutyRosterBlockWeightOut = VTSDutyRosterHandler.reactDutyRosterBlockWeight("amend", 319L, 2091L);
            score += reactDutyRosterBlockWeightOut;
            rec = rec.on("publish", 19015L, 18L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCrewSwap = crewSwapService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCrewSwap);
            String downContainer = baggageFacade.handleContainer(caseId, units + 2L);
            notes = notes + ("|" + downContainer);
        }
        return caseId + ":dutyroster:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleContainer(caseId, units) moved behind the facade
}
