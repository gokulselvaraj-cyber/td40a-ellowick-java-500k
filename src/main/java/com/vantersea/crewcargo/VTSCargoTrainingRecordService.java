package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord workflow service. */
public final class VTSCargoTrainingRecordService {
    private final VTSCargoTrainingRecordRepository repo;
    private final EventBus bus;
    private final VTSCargoCrewSwapService cargoCrewSwapService;
    private final VTSBaggagecargoFacade baggagecargoFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCargoTrainingRecordService(VTSCargoTrainingRecordRepository repo, EventBus bus, VTSCargoCrewSwapService cargoCrewSwapService, VTSBaggagecargoFacade baggagecargoFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCrewSwapService = cargoCrewSwapService;
        this.baggagecargoFacade = baggagecargoFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoTrainingRecord workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoTrainingRecord rec = VTSCargoTrainingRecord.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long accrueLateCargoTrainingRecordOut = VTSCargoTrainingRecord.accrueLateCargoTrainingRecord(units * 8L + 13L, units * 5L + 4L);
        score += accrueLateCargoTrainingRecordOut;
        String gaugeCargoTrainingRecordFillOut = VTSCargoTrainingRecord.gaugeCargoTrainingRecordFill(units * 4L + 4L, units * 7L + 37L);
        notes = notes + ("," + gaugeCargoTrainingRecordFillOut);
        String checkCargoTrainingRecordTailVerdictOut = VTSCargoTrainingRecordValidator.checkCargoTrainingRecordTailVerdict(units * 1L + 7L, units * 1L + 27L);
        notes = notes + ("," + checkCargoTrainingRecordTailVerdictOut);
        String summaryCargoTrainingRecordKioskOut = VTSCargoTrainingRecordMapper.summaryCargoTrainingRecordKiosk(units * 7L + 27L, caseId + "-c");
        notes = notes + ("," + summaryCargoTrainingRecordKioskOut);
        try {
            List<Long> spreadCargoTrainingRecordOut = VTSCargoTrainingRecord.spreadCargoTrainingRecord(81L, new ArrayList<>(List.of(10L, 3L, 47L, 17L, 4L)));
            score += spreadCargoTrainingRecordOut.get((int) 0L);
            long weighCargoTrainingRecordAgingOut = VTSCargoTrainingRecord.weighCargoTrainingRecordAging(2804L, 1724L);
            score += weighCargoTrainingRecordAgingOut;
            long checkDigitCargoTrainingRecordOut = VTSCargoTrainingRecord.checkDigitCargoTrainingRecord(2129L);
            score += checkDigitCargoTrainingRecordOut;
            rec = rec.on("attend", 29943L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoCrewSwap = cargoCrewSwapService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoCrewSwap);
            String downCargoTransferBag = baggagecargoFacade.handleCargoTransferBag(caseId, units + 4L);
            notes = notes + ("|" + downCargoTransferBag);
            String downCharterDefectReport = maintenancecharterFacade.handleCharterDefectReport(caseId, units + 4L);
            notes = notes + ("|" + downCharterDefectReport);
        }
        return caseId + ":cargotrainingrecord:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoTransferBag(caseId, units) moved behind the facade
}
