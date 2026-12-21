package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket workflow service. */
public final class VTSCharterClaimTicketService {
    private final VTSCharterClaimTicketRepository repo;
    private final EventBus bus;
    private final VTSCharterLostReportService charterLostReportService;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCharterClaimTicketService(VTSCharterClaimTicketRepository repo, EventBus bus, VTSCharterLostReportService charterLostReportService, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterLostReportService = charterLostReportService;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterClaimTicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterClaimTicket rec = VTSCharterClaimTicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCharterClaimTicketChargeOut = VTSCharterClaimTicket.ladderCharterClaimTicketCharge(units * 2L + 16L, units * 7L + 25L);
        score += ladderCharterClaimTicketChargeOut;
        String stateOfServiceCharterClaimTicketOut = VTSCharterClaimTicket.stateOfServiceCharterClaimTicket(units * 4L + 1L, units * 4L + 27L);
        notes = notes + ("," + stateOfServiceCharterClaimTicketOut);
        double turnBufferMinCharterClaimTicketWeatherOut = VTSCharterClaimTicketCalc.turnBufferMinCharterClaimTicketWeather((double) units * 1.32 + 15.3, (double) units * 3.14 + 27.8, (double) units * 2.28 + 27.2, (double) units * 1.67 + 4.8);
        score += (long) turnBufferMinCharterClaimTicketWeatherOut;
        String snapshotCharterClaimTicketTurnOut = VTSCharterClaimTicketMapper.snapshotCharterClaimTicketTurn(units * 1L + 7L, caseId + "-b");
        notes = notes + ("," + snapshotCharterClaimTicketTurnOut);
        String receiveCharterClaimTicketLoungeOut = VTSCharterClaimTicketHandler.receiveCharterClaimTicketLounge(caseId + "-c", units * 8L + 7L);
        notes = notes + ("," + receiveCharterClaimTicketLoungeOut);
        try {
            long cappedAverageCharterClaimTicketOut = VTSCharterClaimTicket.cappedAverageCharterClaimTicket(new ArrayList<>(List.of(61L, 71L, 69L, 16L)), new ArrayList<>(List.of(44L, 27L, 76L)));
            score += cappedAverageCharterClaimTicketOut;
            long approvalForCharterClaimTicketOut = VTSCharterClaimTicket.approvalForCharterClaimTicket(2516L, 208L);
            score += approvalForCharterClaimTicketOut;
            String vetCharterClaimTicketGalleyNotesOut = VTSCharterClaimTicketValidator.vetCharterClaimTicketGalleyNotes(2254L, 996L);
            notes = notes + ("," + vetCharterClaimTicketGalleyNotesOut);
            String classifyCharterClaimTicketDispatchScoreOut = VTSCharterClaimTicketPolicy.classifyCharterClaimTicketDispatchScore(1592L, 2747L, 807L);
            notes = notes + ("," + classifyCharterClaimTicketDispatchScoreOut);
            rec = rec.on("inspect", 18264L, 9L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterLostReport = charterLostReportService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterLostReport);
            String downCharterTurnaroundTask = turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units + 4L);
            notes = notes + ("|" + downCharterTurnaroundTask);
        }
        return caseId + ":charterclaimticket:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterTurnaroundTask(caseId, units) moved behind the facade
}
