package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord workflow service. */
public final class VTSTrainingRecordService {
    private final VTSTrainingRecordRepository repo;
    private final EventBus bus;
    private final VTSRestPeriodService restPeriodService;
    private final VTSCrewSwapService crewSwapService;
    private final VTSBaggageFacade baggageFacade;

    public VTSTrainingRecordService(VTSTrainingRecordRepository repo, EventBus bus, VTSRestPeriodService restPeriodService, VTSCrewSwapService crewSwapService, VTSBaggageFacade baggageFacade) {
        this.repo = repo;
        this.bus = bus;
        this.restPeriodService = restPeriodService;
        this.crewSwapService = crewSwapService;
        this.baggageFacade = baggageFacade;
    }

    public String process(String caseId, long units) {
        // TrainingRecord workflow: derive, validate rules, persist, publish, hand over downstream
        VTSTrainingRecord rec = VTSTrainingRecord.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long checkDigitTrainingRecordOut = VTSTrainingRecord.checkDigitTrainingRecord(units * 7L + 39L);
        score += checkDigitTrainingRecordOut;
        String inspectTrainingRecordStandVerdictOut = VTSTrainingRecordValidator.inspectTrainingRecordStandVerdict(units * 2L + 25L, units * 9L + 25L);
        notes = notes + ("," + inspectTrainingRecordStandVerdictOut);
        String labelTrainingRecordUpliftOut = VTSTrainingRecordMapper.labelTrainingRecordUplift(units * 1L + 9L, units * 6L + 31L, caseId + "-b");
        notes = notes + ("," + labelTrainingRecordUpliftOut);
        long handleTrainingRecordMealWeightOut = VTSTrainingRecordHandler.handleTrainingRecordMealWeight(caseId + "-b", units * 1L + 24L, units * 3L + 15L);
        score += handleTrainingRecordMealWeightOut;
        try {
            long compoundTrainingRecordPenaltyOut = VTSTrainingRecord.compoundTrainingRecordPenalty(2161L, 1571L);
            score += compoundTrainingRecordPenaltyOut;
            long modularTrainingRecordKeyOut = VTSTrainingRecord.modularTrainingRecordKey(2617L);
            score += modularTrainingRecordKeyOut;
            long bucketTrainingRecordOut = VTSTrainingRecord.bucketTrainingRecord(1825L, 619L);
            score += bucketTrainingRecordOut;
            rec = rec.on("attend", 33800L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerRestPeriod = restPeriodService.process(caseId, units + 3L);
            notes = notes + ("|" + peerRestPeriod);
            String peerCrewSwap = crewSwapService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCrewSwap);
            String downContainer = baggageFacade.handleContainer(caseId, units + 9L);
            notes = notes + ("|" + downContainer);
        }
        return caseId + ":trainingrecord:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleContainer(caseId, units) moved behind the facade
}
