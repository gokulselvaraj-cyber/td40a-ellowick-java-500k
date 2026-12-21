package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog workflow service. */
public final class VTSCargoDutyLogService {
    private final VTSCargoDutyLogRepository repo;
    private final EventBus bus;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoDutyLogService(VTSCargoDutyLogRepository repo, EventBus bus, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDutyLog workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDutyLog rec = VTSCargoDutyLog.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean withinLimitCargoDutyLogOut = VTSCargoDutyLog.withinLimitCargoDutyLog((double) units * 3.47 + 14.6, (double) units * 1.12 + 4.0, (double) units * 2.22 + 23.9);
        if (withinLimitCargoDutyLogOut) score += 1L;
        String settledStateCargoDutyLogOut = VTSCargoDutyLog.settledStateCargoDutyLog(new ArrayList<>(List.of(units * 1L + 8L, units * 3L + 32L, units * 7L + 3L, units * 6L + 6L, units * 1L + 4L)));
        notes = notes + ("," + settledStateCargoDutyLogOut);
        long countSwitchesCargoDutyLogOut = VTSCargoDutyLog.countSwitchesCargoDutyLog(new ArrayList<>(List.of(units * 6L + 8L, units * 8L + 7L, units * 3L + 34L, units * 9L + 9L)));
        score += countSwitchesCargoDutyLogOut;
        double crewDutyHoursCargoDutyLogPushbackOut = VTSCargoDutyLogCalc.crewDutyHoursCargoDutyLogPushback((double) units * 1.98 + 7.8, (double) units * 1.74 + 17.6, (double) units * 0.87 + 26.2);
        score += (long) crewDutyHoursCargoDutyLogPushbackOut;
        try {
            String stateOfServiceCargoDutyLogOut = VTSCargoDutyLog.stateOfServiceCargoDutyLog(707L, 2918L);
            notes = notes + ("," + stateOfServiceCargoDutyLogOut);
            long cappedAverageCargoDutyLogOut = VTSCargoDutyLog.cappedAverageCargoDutyLog(new ArrayList<>(List.of(33L, 19L, 48L, 33L, 4L)), new ArrayList<>(List.of(17L, 67L, 48L)));
            score += cappedAverageCargoDutyLogOut;
            String checkCargoDutyLogHoldNotesOut = VTSCargoDutyLogValidator.checkCargoDutyLogHoldNotes(1241L, 517L);
            notes = notes + ("," + checkCargoDutyLogHoldNotesOut);
            String classifyCargoDutyLogLoungeTreeOut = VTSCargoDutyLogPolicy.classifyCargoDutyLogLoungeTree(1457L, 43L, 2636L);
            notes = notes + ("," + classifyCargoDutyLogLoungeTreeOut);
            long handleCargoDutyLogTaxiWeightOut = VTSCargoDutyLogHandler.handleCargoDutyLogTaxiWeight("fuel", 1005L, 2018L);
            score += handleCargoDutyLogTaxiWeightOut;
            rec = rec.on("handover", 14964L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoComplaintCase = loungecargoFacade.handleCargoComplaintCase(caseId, units + 3L);
            notes = notes + ("|" + downCargoComplaintCase);
        }
        return caseId + ":cargodutylog:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoComplaintCase(caseId, units) moved behind the facade
}
