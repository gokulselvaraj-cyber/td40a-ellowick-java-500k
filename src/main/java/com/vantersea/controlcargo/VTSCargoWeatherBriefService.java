package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief workflow service. */
public final class VTSCargoWeatherBriefService {
    private final VTSCargoWeatherBriefRepository repo;
    private final EventBus bus;
    private final VTSCargoDiversionCaseService cargoDiversionCaseService;
    private final VTSCargoSlotSwapService cargoSlotSwapService;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoWeatherBriefService(VTSCargoWeatherBriefRepository repo, EventBus bus, VTSCargoDiversionCaseService cargoDiversionCaseService, VTSCargoSlotSwapService cargoSlotSwapService, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoDiversionCaseService = cargoDiversionCaseService;
        this.cargoSlotSwapService = cargoSlotSwapService;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoWeatherBrief workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoWeatherBrief rec = VTSCargoWeatherBrief.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighCargoWeatherBriefPriorityOut = VTSCargoWeatherBrief.weighCargoWeatherBriefPriority(units * 9L + 24L, units * 9L + 27L, units * 5L + 7L, (units % 2L) == 0L);
        score += weighCargoWeatherBriefPriorityOut;
        long inspectCargoWeatherBriefSlottingErrorsOut = VTSCargoWeatherBriefValidator.inspectCargoWeatherBriefSlottingErrors(units * 3L + 36L, units * 5L + 12L);
        score += inspectCargoWeatherBriefSlottingErrorsOut;
        double bagExcessFeeCargoWeatherBriefDispatchOut = VTSCargoWeatherBriefCalc.bagExcessFeeCargoWeatherBriefDispatch((double) units * 1.92 + 7.2, (double) units * 3.71 + 14.3, (double) units * 2.89 + 20.5, (double) units * 3.15 + 25.7);
        score += (long) bagExcessFeeCargoWeatherBriefDispatchOut;
        String viewCargoWeatherBriefStandOut = VTSCargoWeatherBriefMapper.viewCargoWeatherBriefStand(caseId + "-c", units * 8L + 11L);
        notes = notes + ("," + viewCargoWeatherBriefStandOut);
        try {
            long staggerCargoWeatherBriefOut = VTSCargoWeatherBrief.staggerCargoWeatherBrief(1357L, 339L, 2112L);
            score += staggerCargoWeatherBriefOut;
            long trendCargoWeatherBriefOutlookOut = VTSCargoWeatherBrief.trendCargoWeatherBriefOutlook(new ArrayList<>(List.of(76L, 23L, 14L, 34L, 58L)), 2415L);
            score += trendCargoWeatherBriefOutlookOut;
            long ladderCargoWeatherBriefChargeOut = VTSCargoWeatherBrief.ladderCargoWeatherBriefCharge(1343L, 2834L);
            score += ladderCargoWeatherBriefChargeOut;
            long routeApprovalCargoWeatherBriefOut = VTSCargoWeatherBrief.routeApprovalCargoWeatherBrief(125L, 2680L);
            score += routeApprovalCargoWeatherBriefOut;
            boolean handleCargoWeatherBriefHangarAcceptsOut = VTSCargoWeatherBriefHandler.handleCargoWeatherBriefHangarAccepts("unknown", 1277L, 1635L);
            if (handleCargoWeatherBriefHangarAcceptsOut) score += 1L;
            rec = rec.on("read", 89L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoDiversionCase = cargoDiversionCaseService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoDiversionCase);
            String peerCargoSlotSwap = cargoSlotSwapService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoSlotSwap);
            String downCargoComplaintCase = loungecargoFacade.handleCargoComplaintCase(caseId, units + 6L);
            notes = notes + ("|" + downCargoComplaintCase);
        }
        return caseId + ":cargoweatherbrief:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoComplaintCase(caseId, units) moved behind the facade
}
