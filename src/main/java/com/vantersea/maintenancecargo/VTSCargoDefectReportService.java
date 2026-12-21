package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport workflow service. */
public final class VTSCargoDefectReportService {
    private final VTSCargoDefectReportRepository repo;
    private final EventBus bus;
    private final VTSCargoEngineRunService cargoEngineRunService;
    private final VTSCargoAirworthinessCheckService cargoAirworthinessCheckService;
    private final VTSControlcargoFacade controlcargoFacade;

    public VTSCargoDefectReportService(VTSCargoDefectReportRepository repo, EventBus bus, VTSCargoEngineRunService cargoEngineRunService, VTSCargoAirworthinessCheckService cargoAirworthinessCheckService, VTSControlcargoFacade controlcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoEngineRunService = cargoEngineRunService;
        this.cargoAirworthinessCheckService = cargoAirworthinessCheckService;
        this.controlcargoFacade = controlcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDefectReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDefectReport rec = VTSCargoDefectReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ageCargoDefectReportOut = VTSCargoDefectReport.ageCargoDefectReport(units * 7L + 15L, units * 3L + 3L);
        score += ageCargoDefectReportOut;
        String judgeCargoDefectReportFuelScoreOut = VTSCargoDefectReportPolicy.judgeCargoDefectReportFuelScore(units * 1L + 12L, units * 1L + 32L, units * 5L + 10L);
        notes = notes + ("," + judgeCargoDefectReportFuelScoreOut);
        try {
            long headroomCargoDefectReportOut = VTSCargoDefectReport.headroomCargoDefectReport(912L, 2640L);
            score += headroomCargoDefectReportOut;
            long trimmedAverageCargoDefectReportOut = VTSCargoDefectReport.trimmedAverageCargoDefectReport(new ArrayList<>(List.of(88L, 80L, 3L, 17L)), new ArrayList<>(List.of(33L, 64L, 33L, 62L, 30L)));
            score += trimmedAverageCargoDefectReportOut;
            long cappedAverageCargoDefectReportOut = VTSCargoDefectReport.cappedAverageCargoDefectReport(new ArrayList<>(List.of(69L, 19L, 3L)), new ArrayList<>(List.of(87L, 18L, 89L, 2L, 19L)));
            score += cappedAverageCargoDefectReportOut;
            long apportionCargoDefectReportOut = VTSCargoDefectReport.apportionCargoDefectReport(890L, 399L, 1126L);
            score += apportionCargoDefectReportOut;
            String vetCargoDefectReportManifestNotesOut = VTSCargoDefectReportValidator.vetCargoDefectReportManifestNotes(268L, 1372L);
            notes = notes + ("," + vetCargoDefectReportManifestNotesOut);
            long absorbCargoDefectReportWeatherWeightOut = VTSCargoDefectReportHandler.absorbCargoDefectReportWeatherWeight("rectify", 2818L, 1859L);
            score += absorbCargoDefectReportWeatherWeightOut;
            rec = rec.on("triage", 16362L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_PART_FITTED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoEngineRun = cargoEngineRunService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoEngineRun);
            String peerCargoAirworthinessCheck = cargoAirworthinessCheckService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoAirworthinessCheck);
            String downCargoSlotSwap = controlcargoFacade.handleCargoSlotSwap(caseId, units + 7L);
            notes = notes + ("|" + downCargoSlotSwap);
        }
        return caseId + ":cargodefectreport:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoSlotSwap(caseId, units) moved behind the facade
}
