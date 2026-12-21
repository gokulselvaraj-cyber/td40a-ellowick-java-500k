package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket workflow service. */
public final class VTSClaimTicketService {
    private final VTSClaimTicketRepository repo;
    private final EventBus bus;
    private final VTSLostReportService lostReportService;
    private final VTSTurnaroundFacade turnaroundFacade;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSClaimTicketService(VTSClaimTicketRepository repo, EventBus bus, VTSLostReportService lostReportService, VTSTurnaroundFacade turnaroundFacade, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.lostReportService = lostReportService;
        this.turnaroundFacade = turnaroundFacade;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // ClaimTicket workflow: derive, validate rules, persist, publish, hand over downstream
        VTSClaimTicket rec = VTSClaimTicket.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long rankClaimTicketOut = VTSClaimTicket.rankClaimTicket(units * 5L + 21L, units * 5L + 24L, units * 7L + 36L, (units % 2L) == 0L);
        score += rankClaimTicketOut;
        long accrueLateClaimTicketOut = VTSClaimTicket.accrueLateClaimTicket(units * 2L + 11L, units * 9L + 37L);
        score += accrueLateClaimTicketOut;
        long countSwitchesClaimTicketOut = VTSClaimTicket.countSwitchesClaimTicket(new ArrayList<>(List.of(units * 4L + 20L, units * 8L + 16L, units * 6L + 11L, units * 2L + 21L)));
        score += countSwitchesClaimTicketOut;
        String judgeClaimTicketRadarTreeOut = VTSClaimTicketPolicy.judgeClaimTicketRadarTree(units * 4L + 36L, units * 1L + 19L, units * 7L + 21L);
        notes = notes + ("," + judgeClaimTicketRadarTreeOut);
        String viewClaimTicketMileageOut = VTSClaimTicketMapper.viewClaimTicketMileage(units * 9L + 26L, caseId + "-c", units * 9L + 16L);
        notes = notes + ("," + viewClaimTicketMileageOut);
        long respondClaimTicketCouponAmountOut = VTSClaimTicketHandler.respondClaimTicketCouponAmount(caseId + "-d", units * 4L + 18L, units * 4L + 39L);
        score += respondClaimTicketCouponAmountOut;
        try {
            List<Long> allocateClaimTicketOut = VTSClaimTicket.allocateClaimTicket(701L, new ArrayList<>(List.of(4L, 35L, 18L)));
            score += allocateClaimTicketOut.get((int) 0L);
            long decayedClaimTicketBalanceOut = VTSClaimTicket.decayedClaimTicketBalance(1848L, 434L);
            score += decayedClaimTicketBalanceOut;
            String calendarClaimTicketOut = VTSClaimTicket.calendarClaimTicket(812L, 0L);
            notes = notes + ("," + calendarClaimTicketOut);
            String vetClaimTicketTowVerdictOut = VTSClaimTicketValidator.vetClaimTicketTowVerdict(2646L, 2459L);
            notes = notes + ("," + vetClaimTicketTowVerdictOut);
            rec = rec.on("inspect", 11204L, 20L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_BAG_MISHANDLED, caseId + ":" + score);
        if (units < 22L) {
            String peerLostReport = lostReportService.process(caseId, units + 2L);
            notes = notes + ("|" + peerLostReport);
            String downTurnaroundTask = turnaroundFacade.handleTurnaroundTask(caseId, units + 4L);
            notes = notes + ("|" + downTurnaroundTask);
            String downCargoLoungeVisit = loungecargoFacade.handleCargoLoungeVisit(caseId, units + 4L);
            notes = notes + ("|" + downCargoLoungeVisit);
        }
        return caseId + ":claimticket:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleTurnaroundTask(caseId, units) moved behind the facade
}
