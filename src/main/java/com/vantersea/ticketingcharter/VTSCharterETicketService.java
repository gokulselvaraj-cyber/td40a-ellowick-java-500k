package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket workflow service. */
public final class VTSCharterETicketService {
    private final VTSCharterETicketRepository repo;
    private final EventBus bus;
    private final VTSCharterGroupContractService charterGroupContractService;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterETicketService(VTSCharterETicketRepository repo, EventBus bus, VTSCharterGroupContractService charterGroupContractService, VTSMaintenancecharterFacade maintenancecharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGroupContractService = charterGroupContractService;
        this.maintenancecharterFacade = maintenancecharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterETicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterETicket rec = VTSCharterETicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String hysteresisCharterETicketOut = VTSCharterETicket.hysteresisCharterETicket(units * 6L + 25L, caseId + "-a");
        notes = notes + ("," + hysteresisCharterETicketOut);
        long unmatchedCharterETicketOut = VTSCharterETicket.unmatchedCharterETicket(new ArrayList<>(List.of(units * 1L + 30L, units * 8L + 33L, units * 6L + 7L)), new ArrayList<>(List.of(units * 6L + 21L, units * 3L + 30L, units * 8L + 36L)), units * 3L + 27L);
        score += unmatchedCharterETicketOut;
        double takeoffMassKgCharterETicketDispatchOut = VTSCharterETicketCalc.takeoffMassKgCharterETicketDispatch((double) units * 1.92 + 8.8, (double) units * 2.63 + 5.3, (double) units * 2.45 + 24.5, (double) units * 1.08 + 18.9);
        score += (long) takeoffMassKgCharterETicketDispatchOut;
        long receiveCharterETicketCrewWeightOut = VTSCharterETicketHandler.receiveCharterETicketCrewWeight(caseId + "-b", units * 9L + 1L, units * 2L + 27L);
        score += receiveCharterETicketCrewWeightOut;
        try {
            boolean isEligibleCharterETicketOut = VTSCharterETicket.isEligibleCharterETicket(688L, 1219L, 2025L);
            if (isEligibleCharterETicketOut) score += 1L;
            boolean canProcessCharterETicketOut = VTSCharterETicket.canProcessCharterETicket(2909L, 571L, 1103L);
            if (canProcessCharterETicketOut) score += 1L;
            long checkDigitCharterETicketOut = VTSCharterETicket.checkDigitCharterETicket(2992L);
            score += checkDigitCharterETicketOut;
            long fairShareCharterETicketOut = VTSCharterETicket.fairShareCharterETicket(2210L, 53L);
            score += fairShareCharterETicketOut;
            boolean checkCharterETicketUpgradeOut = VTSCharterETicketValidator.checkCharterETicketUpgrade(2376L, 1961L);
            if (checkCharterETicketUpgradeOut) score += 1L;
            rec = rec.on("checkin", 50L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterGroupContract = charterGroupContractService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterGroupContract);
            String downCharterEngineRun = maintenancecharterFacade.handleCharterEngineRun(caseId, units + 3L);
            notes = notes + ("|" + downCharterEngineRun);
            String downCharterCommissionStatement = revenuecharterFacade.handleCharterCommissionStatement(caseId, units + 3L);
            notes = notes + ("|" + downCharterCommissionStatement);
        }
        return caseId + ":chartereticket:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterEngineRun(caseId, units) moved behind the facade
}
