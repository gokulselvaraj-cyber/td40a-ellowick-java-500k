package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan workflow service. */
public final class VTSFlightPlanService {
    private final VTSFlightPlanRepository repo;
    private final EventBus bus;
    private final VTSDiversionCaseService diversionCaseService;
    private final VTSLoungeFacade loungeFacade;

    public VTSFlightPlanService(VTSFlightPlanRepository repo, EventBus bus, VTSDiversionCaseService diversionCaseService, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.diversionCaseService = diversionCaseService;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // FlightPlan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSFlightPlan rec = VTSFlightPlan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long approvalForFlightPlanOut = VTSFlightPlan.approvalForFlightPlan(units * 9L + 7L, units * 7L + 11L);
        score += approvalForFlightPlanOut;
        long quoteFlightPlanBlockRatioOut = VTSFlightPlan.quoteFlightPlanBlockRatio(units * 1L + 5L);
        score += quoteFlightPlanBlockRatioOut;
        boolean checkFlightPlanBeltOkOut = VTSFlightPlanValidator.checkFlightPlanBeltOk(units * 5L + 29L, units * 4L + 24L);
        if (checkFlightPlanBeltOkOut) score += 1L;
        String routeFlightPlanManifestMemberOut = VTSFlightPlanPolicy.routeFlightPlanManifestMember(units * 3L + 22L, units * 8L + 11L, (units % 2L) == 0L);
        notes = notes + ("," + routeFlightPlanManifestMemberOut);
        String exportFlightPlanGateOut = VTSFlightPlanMapper.exportFlightPlanGate(units * 5L + 27L, caseId + "-c");
        notes = notes + ("," + exportFlightPlanGateOut);
        long handleFlightPlanDispatchWeightOut = VTSFlightPlanHandler.handleFlightPlanDispatchWeight(caseId + "-a", units * 5L + 35L, units * 5L + 40L);
        score += handleFlightPlanDispatchWeightOut;
        try {
            long scoreFlightPlanOut = VTSFlightPlan.scoreFlightPlan(2206L, 216L, 2607L, false);
            score += scoreFlightPlanOut;
            long carryOverFlightPlanOut = VTSFlightPlan.carryOverFlightPlan(87L, 2411L, 358L);
            score += carryOverFlightPlanOut;
            String auditFlightPlanOut = VTSFlightPlan.auditFlightPlan("batch", "agent", 313L, 930L);
            notes = notes + ("," + auditFlightPlanOut);
            rec = rec.on("accept", 6053L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDiversionCase = diversionCaseService.process(caseId, units + 9L);
            notes = notes + ("|" + peerDiversionCase);
            String downSpecialAssistance = loungeFacade.handleSpecialAssistance(caseId, units + 3L);
            notes = notes + ("|" + downSpecialAssistance);
        }
        return caseId + ":flightplan:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleSpecialAssistance(caseId, units) moved behind the facade
}
