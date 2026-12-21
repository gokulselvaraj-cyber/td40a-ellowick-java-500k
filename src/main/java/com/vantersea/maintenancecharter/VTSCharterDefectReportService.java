package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport workflow service. */
public final class VTSCharterDefectReportService {
    private final VTSCharterDefectReportRepository repo;
    private final EventBus bus;
    private final VTSCharterEngineRunService charterEngineRunService;
    private final VTSCharterHangarSlotService charterHangarSlotService;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterDefectReportService(VTSCharterDefectReportRepository repo, EventBus bus, VTSCharterEngineRunService charterEngineRunService, VTSCharterHangarSlotService charterHangarSlotService, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterEngineRunService = charterEngineRunService;
        this.charterHangarSlotService = charterHangarSlotService;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDefectReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDefectReport rec = VTSCharterDefectReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesCharterDefectReportOut = VTSCharterDefectReport.countSwitchesCharterDefectReport(new ArrayList<>(List.of(units * 3L + 21L, units * 8L + 27L, units * 8L + 24L, units * 8L + 40L, units * 3L + 12L)));
        score += countSwitchesCharterDefectReportOut;
        long windowCharterDefectReportMeanOut = VTSCharterDefectReport.windowCharterDefectReportMean(new ArrayList<>(List.of(units * 1L + 21L, units * 5L + 19L, units * 4L + 33L)), units * 8L + 27L);
        score += windowCharterDefectReportMeanOut;
        long splitCharterDefectReportCreditOut = VTSCharterDefectReport.splitCharterDefectReportCredit(units * 9L + 37L, units * 7L + 28L, units * 9L + 7L);
        score += splitCharterDefectReportCreditOut;
        double bagExcessFeeCharterDefectReportLoadOut = VTSCharterDefectReportCalc.bagExcessFeeCharterDefectReportLoad((double) units * 1.08 + 8.2, (double) units * 1.81 + 19.3, (double) units * 2.83 + 9.7, (double) units * 3.31 + 18.0);
        score += (long) bagExcessFeeCharterDefectReportLoadOut;
        String viewCharterDefectReportGateOut = VTSCharterDefectReportMapper.viewCharterDefectReportGate(units * 8L + 22L, units * 1L + 14L, units * 9L + 13L);
        notes = notes + ("," + viewCharterDefectReportGateOut);
        try {
            String auditCharterDefectReportOut = VTSCharterDefectReport.auditCharterDefectReport("desk", "batch", 1434L, 16L);
            notes = notes + ("," + auditCharterDefectReportOut);
            long escalateCharterDefectReportOut = VTSCharterDefectReport.escalateCharterDefectReport(1997L, 2018L);
            score += escalateCharterDefectReportOut;
            long locateCharterDefectReportTwinOut = VTSCharterDefectReport.locateCharterDefectReportTwin(new ArrayList<>(List.of(67L, 7L, 38L, 4L)), 1591L, 2630L);
            score += locateCharterDefectReportTwinOut;
            String reactCharterDefectReportMileageOut = VTSCharterDefectReportHandler.reactCharterDefectReportMileage("pax", 930L);
            notes = notes + ("," + reactCharterDefectReportMileageOut);
            rec = rec.on("triage", 93L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterEngineRun = charterEngineRunService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterEngineRun);
            String peerCharterHangarSlot = charterHangarSlotService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterHangarSlot);
            String downCharterDiversionCase = controlcharterFacade.handleCharterDiversionCase(caseId, units + 1L);
            notes = notes + ("|" + downCharterDiversionCase);
        }
        return caseId + ":charterdefectreport:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterDiversionCase(caseId, units) moved behind the facade
}
