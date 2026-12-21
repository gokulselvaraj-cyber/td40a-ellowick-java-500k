package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** ETicket workflow service. */
public final class VTSETicketService {
    private final VTSETicketRepository repo;
    private final EventBus bus;
    private final VTSAncillarySaleService ancillarySaleService;
    private final VTSMaintenanceFacade maintenanceFacade;

    public VTSETicketService(VTSETicketRepository repo, EventBus bus, VTSAncillarySaleService ancillarySaleService, VTSMaintenanceFacade maintenanceFacade) {
        this.repo = repo;
        this.bus = bus;
        this.ancillarySaleService = ancillarySaleService;
        this.maintenanceFacade = maintenanceFacade;
    }

    public String process(String caseId, long units) {
        // ETicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSETicket rec = VTSETicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long dominantETicketLineOut = VTSETicket.dominantETicketLine(new ArrayList<>(List.of(units * 8L + 36L, units * 4L + 6L, units * 3L + 23L)), new ArrayList<>(List.of(units * 5L + 14L, units * 1L + 13L, units * 5L + 5L, units * 4L + 17L, units * 8L + 4L)));
        score += dominantETicketLineOut;
        long scoreETicketOut = VTSETicket.scoreETicket(units * 4L + 30L, units * 5L + 2L, units * 9L + 34L, (units % 2L) == 1L);
        score += scoreETicketOut;
        double turnBufferMinETicketBoardingOut = VTSETicketCalc.turnBufferMinETicketBoarding((double) units * 2.49 + 29.3, (double) units * 2.23 + 25.9, (double) units * 1.77 + 8.7, (double) units * 1.42 + 9.6);
        score += (long) turnBufferMinETicketBoardingOut;
        String snapshotETicketHoldOut = VTSETicketMapper.snapshotETicketHold(units * 6L + 4L, (units % 2L) == 1L, caseId + "-d");
        notes = notes + ("," + snapshotETicketHoldOut);
        try {
            long overflowCostETicketOut = VTSETicket.overflowCostETicket(2177L, 760L);
            score += overflowCostETicketOut;
            boolean isEligibleETicketOut = VTSETicket.isEligibleETicket(397L, 2537L, 519L);
            if (isEligibleETicketOut) score += 1L;
            long trimmedAverageETicketOut = VTSETicket.trimmedAverageETicket(new ArrayList<>(List.of(4L, 77L, 21L, 31L)), new ArrayList<>(List.of(36L, 49L, 66L, 36L, 40L)));
            score += trimmedAverageETicketOut;
            String judgeETicketUpliftMemberOut = VTSETicketPolicy.judgeETicketUpliftMember(1191L, 2885L, false);
            notes = notes + ("," + judgeETicketUpliftMemberOut);
            rec = rec.on("checkin", 30807L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_BOOKING_PAID, caseId + ":" + score);
        bus.publish(Topics.VTS_TICKET_VOIDED, caseId + ":" + score);
        if (units < 22L) {
            String peerAncillarySale = ancillarySaleService.process(caseId, units + 6L);
            notes = notes + ("|" + peerAncillarySale);
            String downHangarSlot = maintenanceFacade.handleHangarSlot(caseId, units + 7L);
            notes = notes + ("|" + downHangarSlot);
        }
        return caseId + ":eticket:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleHangarSlot(caseId, units) moved behind the facade
}
