package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan workflow service. */
public final class VTSCargoFlightPlanService {
    private final VTSCargoFlightPlanRepository repo;
    private final EventBus bus;
    private final VTSCargoDiversionCaseService cargoDiversionCaseService;
    private final VTSCargoDutyLogService cargoDutyLogService;
    private final VTSLoungecargoFacade loungecargoFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCargoFlightPlanService(VTSCargoFlightPlanRepository repo, EventBus bus, VTSCargoDiversionCaseService cargoDiversionCaseService, VTSCargoDutyLogService cargoDutyLogService, VTSLoungecargoFacade loungecargoFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoDiversionCaseService = cargoDiversionCaseService;
        this.cargoDutyLogService = cargoDutyLogService;
        this.loungecargoFacade = loungecargoFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoFlightPlan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoFlightPlan rec = VTSCargoFlightPlan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String settledStateCargoFlightPlanOut = VTSCargoFlightPlan.settledStateCargoFlightPlan(new ArrayList<>(List.of(units * 6L + 10L, units * 5L + 38L, units * 9L + 33L)));
        notes = notes + ("," + settledStateCargoFlightPlanOut);
        List<Long> rationCargoFlightPlanOut = VTSCargoFlightPlan.rationCargoFlightPlan(new ArrayList<>(List.of(units * 3L + 6L, units * 2L + 16L, units * 9L + 3L)), units * 1L + 17L);
        score += rationCargoFlightPlanOut.get((int) 0L);
        long quoteCargoFlightPlanFlightRatioOut = VTSCargoFlightPlan.quoteCargoFlightPlanFlightRatio(units * 6L + 33L);
        score += quoteCargoFlightPlanFlightRatioOut;
        String decideCargoFlightPlanHoldScoreOut = VTSCargoFlightPlanPolicy.decideCargoFlightPlanHoldScore(units * 8L + 3L, units * 6L + 1L, units * 2L + 25L);
        notes = notes + ("," + decideCargoFlightPlanHoldScoreOut);
        double yieldPerMileCargoFlightPlanApronOut = VTSCargoFlightPlanCalc.yieldPerMileCargoFlightPlanApron((double) units * 1.66 + 28.1, (double) units * 0.55 + 27.5);
        score += (long) yieldPerMileCargoFlightPlanApronOut;
        try {
            long averageCargoFlightPlanWeightedOut = VTSCargoFlightPlan.averageCargoFlightPlanWeighted(new ArrayList<>(List.of(75L, 48L, 59L, 7L)), new ArrayList<>(List.of(57L, 55L, 72L, 85L, 36L)));
            score += averageCargoFlightPlanWeightedOut;
            long weighCargoFlightPlanPriorityOut = VTSCargoFlightPlan.weighCargoFlightPlanPriority(2864L, 2314L, 1612L, true);
            score += weighCargoFlightPlanPriorityOut;
            long countOverCargoFlightPlanOut = VTSCargoFlightPlan.countOverCargoFlightPlan(new ArrayList<>(List.of(66L, 52L, 86L, 70L, 37L)), 694L);
            score += countOverCargoFlightPlanOut;
            boolean validateCargoFlightPlanCrewOkOut = VTSCargoFlightPlanValidator.validateCargoFlightPlanCrewOk(331L, 81L);
            if (validateCargoFlightPlanCrewOkOut) score += 1L;
            rec = rec.on("accept", 100L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_PLAN_FILED, caseId + ":" + score);
        bus.publish(Topics.VTS_CARGO_DIVERSION_OPENED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoDiversionCase = cargoDiversionCaseService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoDiversionCase);
            String peerCargoDutyLog = cargoDutyLogService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoDutyLog);
            String downCargoLoungeVisit = loungecargoFacade.handleCargoLoungeVisit(caseId, units + 9L);
            notes = notes + ("|" + downCargoLoungeVisit);
            String downCharterWeatherBrief = controlcharterFacade.handleCharterWeatherBrief(caseId, units + 1L);
            notes = notes + ("|" + downCharterWeatherBrief);
        }
        return caseId + ":cargoflightplan:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoLoungeVisit(caseId, units) moved behind the facade
}
