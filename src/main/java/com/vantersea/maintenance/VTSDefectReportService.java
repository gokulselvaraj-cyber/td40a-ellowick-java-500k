package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import java.util.ArrayList;
import java.util.List;

/** DefectReport workflow service. */
public final class VTSDefectReportService {
    private final VTSDefectReportRepository repo;
    private final EventBus bus;
    private final VTSHangarSlotService hangarSlotService;
    private final VTSControlFacade controlFacade;

    public VTSDefectReportService(VTSDefectReportRepository repo, EventBus bus, VTSHangarSlotService hangarSlotService, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.hangarSlotService = hangarSlotService;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // DefectReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDefectReport rec = VTSDefectReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesDefectReportOut = VTSDefectReport.countSwitchesDefectReport(new ArrayList<>(List.of(units * 9L + 20L, units * 7L + 5L, units * 8L + 31L, units * 1L + 1L, units * 1L + 1L)));
        score += countSwitchesDefectReportOut;
        long approvalForDefectReportOut = VTSDefectReport.approvalForDefectReport(units * 5L + 8L, units * 3L + 13L);
        score += approvalForDefectReportOut;
        String judgeDefectReportDispatchScoreOut = VTSDefectReportPolicy.judgeDefectReportDispatchScore(units * 5L + 32L, units * 3L + 2L, units * 9L + 4L);
        notes = notes + ("," + judgeDefectReportDispatchScoreOut);
        double ancillaryShareDefectReportWeatherOut = VTSDefectReportCalc.ancillaryShareDefectReportWeather((double) units * 2.79 + 1.9, (double) units * 1.95 + 23.2);
        score += (long) ancillaryShareDefectReportWeatherOut;
        String labelDefectReportHangarOut = VTSDefectReportMapper.labelDefectReportHangar(units * 9L + 17L, units * 5L + 28L, units * 8L + 40L);
        notes = notes + ("," + labelDefectReportHangarOut);
        try {
            long steppedPenaltyDefectReportOut = VTSDefectReport.steppedPenaltyDefectReport(2610L, 535L);
            score += steppedPenaltyDefectReportOut;
            List<Long> apportionDefectReportLinesOut = VTSDefectReport.apportionDefectReportLines(2529L, new ArrayList<>(List.of(84L, 60L, 45L)));
            score += apportionDefectReportLinesOut.get((int) 0L);
            String respondDefectReportFareStrictOut = VTSDefectReportHandler.respondDefectReportFareStrict("kiosk", 339L, 42L);
            notes = notes + ("," + respondDefectReportFareStrictOut);
            rec = rec.on("triage", 21195L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerHangarSlot = hangarSlotService.process(caseId, units + 1L);
            notes = notes + ("|" + peerHangarSlot);
            String downWeatherBrief = controlFacade.handleWeatherBrief(caseId, units + 1L);
            notes = notes + ("|" + downWeatherBrief);
        }
        return caseId + ":defectreport:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleWeatherBrief(caseId, units) moved behind the facade
}
