package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport workflow service. */
public final class VTSCharterLostReportService {
    private final VTSCharterLostReportRepository repo;
    private final EventBus bus;
    private final VTSCharterScreeningScanService charterScreeningScanService;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCharterLostReportService(VTSCharterLostReportRepository repo, EventBus bus, VTSCharterScreeningScanService charterScreeningScanService, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterScreeningScanService = charterScreeningScanService;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterLostReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterLostReport rec = VTSCharterLostReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String slotForCharterLostReportOut = VTSCharterLostReport.slotForCharterLostReport(units * 7L + 28L, units * 7L + 30L);
        notes = notes + ("," + slotForCharterLostReportOut);
        boolean flagRepeatCharterLostReportOut = VTSCharterLostReport.flagRepeatCharterLostReport(new ArrayList<>(List.of(units * 6L + 18L, units * 4L + 36L, units * 5L + 15L, units * 5L + 20L)), units * 2L + 26L, units * 2L + 16L);
        if (flagRepeatCharterLostReportOut) score += 1L;
        long dominantCharterLostReportLineOut = VTSCharterLostReport.dominantCharterLostReportLine(new ArrayList<>(List.of(units * 9L + 19L, units * 5L + 7L, units * 2L + 27L, units * 4L + 26L, units * 6L + 17L)), new ArrayList<>(List.of(units * 2L + 31L, units * 7L + 26L, units * 2L + 6L, units * 5L + 31L, units * 1L + 19L)));
        score += dominantCharterLostReportLineOut;
        try {
            long escalateCharterLostReportOut = VTSCharterLostReport.escalateCharterLostReport(1846L, 2682L);
            score += escalateCharterLostReportOut;
            long bestOfferCharterLostReportOut = VTSCharterLostReport.bestOfferCharterLostReport(2894L, 1445L, true);
            score += bestOfferCharterLostReportOut;
            String judgeCharterLostReportPaxTreeOut = VTSCharterLostReportPolicy.judgeCharterLostReportPaxTree(747L, 2725L, 907L);
            notes = notes + ("," + judgeCharterLostReportPaxTreeOut);
            long respondCharterLostReportApronAmountOut = VTSCharterLostReportHandler.respondCharterLostReportApronAmount("trace", 1116L, 1489L);
            score += respondCharterLostReportApronAmountOut;
            rec = rec.on("trace", 9388L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterScreeningScan = charterScreeningScanService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterScreeningScan);
            String downCharterFuelOrder = turnaroundcharterFacade.handleCharterFuelOrder(caseId, units + 7L);
            notes = notes + ("|" + downCharterFuelOrder);
        }
        return caseId + ":charterlostreport:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterFuelOrder(caseId, units) moved behind the facade
}
