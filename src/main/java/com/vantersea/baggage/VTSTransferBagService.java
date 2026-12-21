package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** TransferBag workflow service. */
public final class VTSTransferBagService {
    private final VTSTransferBagRepository repo;
    private final EventBus bus;
    private final VTSScreeningScanService screeningScanService;
    private final VTSTurnaroundFacade turnaroundFacade;
    private final VTSTicketingFacade ticketingFacade;

    public VTSTransferBagService(VTSTransferBagRepository repo, EventBus bus, VTSScreeningScanService screeningScanService, VTSTurnaroundFacade turnaroundFacade, VTSTicketingFacade ticketingFacade) {
        this.repo = repo;
        this.bus = bus;
        this.screeningScanService = screeningScanService;
        this.turnaroundFacade = turnaroundFacade;
        this.ticketingFacade = ticketingFacade;
    }

    public String process(String caseId, long units) {
        // TransferBag workflow: derive, validate rules, persist, publish, hand over downstream
        VTSTransferBag rec = VTSTransferBag.derive(caseId, units);
        long score = 0L;
        String notes = "";
        List<Long> rationTransferBagOut = VTSTransferBag.rationTransferBag(new ArrayList<>(List.of(units * 9L + 24L, units * 6L + 25L, units * 8L + 32L)), units * 5L + 28L);
        score += rationTransferBagOut.get((int) 0L);
        long screenTransferBagCabinMaskOut = VTSTransferBagValidator.screenTransferBagCabinMask(units * 2L + 35L, units * 2L + 31L);
        score += screenTransferBagCabinMaskOut;
        String rateTransferBagLoungeLadderOut = VTSTransferBagPolicy.rateTransferBagLoungeLadder(units * 5L + 16L, units * 7L + 10L);
        notes = notes + ("," + rateTransferBagLoungeLadderOut);
        double takeoffMassKgTransferBagLoungeOut = VTSTransferBagCalc.takeoffMassKgTransferBagLounge((double) units * 0.83 + 17.1, (double) units * 0.83 + 14.9, (double) units * 2.11 + 19.0, (double) units * 3.27 + 20.2);
        score += (long) takeoffMassKgTransferBagLoungeOut;
        String summaryTransferBagRerouteOut = VTSTransferBagMapper.summaryTransferBagReroute(units * 4L + 27L, units * 5L + 16L);
        notes = notes + ("," + summaryTransferBagRerouteOut);
        try {
            long bucketTransferBagOut = VTSTransferBag.bucketTransferBag(628L, 41L);
            score += bucketTransferBagOut;
            long pointsLoadingTransferBagOut = VTSTransferBag.pointsLoadingTransferBag(2899L, 1643L);
            score += pointsLoadingTransferBagOut;
            rec = rec.on("match", 9688L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerScreeningScan = screeningScanService.process(caseId, units + 5L);
            notes = notes + ("|" + peerScreeningScan);
            String downTurnaroundTask = turnaroundFacade.handleTurnaroundTask(caseId, units + 4L);
            notes = notes + ("|" + downTurnaroundTask);
            String downSeatMap = ticketingFacade.handleSeatMap(caseId, units + 8L);
            notes = notes + ("|" + downSeatMap);
        }
        return caseId + ":transferbag:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleTurnaroundTask(caseId, units) moved behind the facade
}
