package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaroundcargo.VTSTurnaroundcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport workflow service. */
public final class VTSCargoLostReportService {
    private final VTSCargoLostReportRepository repo;
    private final EventBus bus;
    private final VTSCargoScreeningScanService cargoScreeningScanService;
    private final VTSTurnaroundcargoFacade turnaroundcargoFacade;

    public VTSCargoLostReportService(VTSCargoLostReportRepository repo, EventBus bus, VTSCargoScreeningScanService cargoScreeningScanService, VTSTurnaroundcargoFacade turnaroundcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoScreeningScanService = cargoScreeningScanService;
        this.turnaroundcargoFacade = turnaroundcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoLostReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoLostReport rec = VTSCargoLostReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighCargoLostReportPriorityOut = VTSCargoLostReport.weighCargoLostReportPriority(units * 4L + 35L, units * 4L + 30L, units * 9L + 31L, (units % 2L) == 1L);
        score += weighCargoLostReportPriorityOut;
        String settledStateCargoLostReportOut = VTSCargoLostReport.settledStateCargoLostReport(new ArrayList<>(List.of(units * 7L + 32L, units * 5L + 39L, units * 7L + 1L, units * 5L + 29L, units * 5L + 24L)));
        notes = notes + ("," + settledStateCargoLostReportOut);
        long discountCargoLostReportOut = VTSCargoLostReport.discountCargoLostReport(units * 9L + 21L, units * 5L + 10L, (units % 2L) == 0L);
        score += discountCargoLostReportOut;
        long routeApprovalCargoLostReportOut = VTSCargoLostReport.routeApprovalCargoLostReport(units * 6L + 32L, units * 9L + 18L);
        score += routeApprovalCargoLostReportOut;
        String vetCargoLostReportBeltNotesOut = VTSCargoLostReportValidator.vetCargoLostReportBeltNotes(units * 7L + 32L, units * 7L + 25L);
        notes = notes + ("," + vetCargoLostReportBeltNotesOut);
        String decideCargoLostReportBlockMemberOut = VTSCargoLostReportPolicy.decideCargoLostReportBlockMember(units * 6L + 19L, units * 7L + 5L, (units % 2L) == 1L);
        notes = notes + ("," + decideCargoLostReportBlockMemberOut);
        double turnBufferMinCargoLostReportUpliftOut = VTSCargoLostReportCalc.turnBufferMinCargoLostReportUplift((double) units * 3.31 + 10.0, (double) units * 1.44 + 21.3, (double) units * 3.3 + 19.9, (double) units * 0.58 + 18.4);
        score += (long) turnBufferMinCargoLostReportUpliftOut;
        String exportCargoLostReportRampOut = VTSCargoLostReportMapper.exportCargoLostReportRamp(caseId + "-a", units * 4L + 2L, units * 4L + 17L);
        notes = notes + ("," + exportCargoLostReportRampOut);
        try {
            rec = rec.on("trace", 12309L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_BAG_MISHANDLED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoScreeningScan = cargoScreeningScanService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoScreeningScan);
            String downCargoTurnaroundTask = turnaroundcargoFacade.handleCargoTurnaroundTask(caseId, units + 5L);
            notes = notes + ("|" + downCargoTurnaroundTask);
        }
        return caseId + ":cargolostreport:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcargoFacade.handleCargoTurnaroundTask(caseId, units) moved behind the facade
}
