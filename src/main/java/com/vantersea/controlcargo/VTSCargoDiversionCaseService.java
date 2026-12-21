package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase workflow service. */
public final class VTSCargoDiversionCaseService {
    private final VTSCargoDiversionCaseRepository repo;
    private final EventBus bus;
    private final VTSCargoDutyLogService cargoDutyLogService;
    private final VTSCargoSlotSwapService cargoSlotSwapService;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoDiversionCaseService(VTSCargoDiversionCaseRepository repo, EventBus bus, VTSCargoDutyLogService cargoDutyLogService, VTSCargoSlotSwapService cargoSlotSwapService, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoDutyLogService = cargoDutyLogService;
        this.cargoSlotSwapService = cargoSlotSwapService;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDiversionCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDiversionCase rec = VTSCargoDiversionCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String inspectCargoDiversionCaseUpgradeNotesOut = VTSCargoDiversionCaseValidator.inspectCargoDiversionCaseUpgradeNotes(units * 8L + 2L, units * 2L + 7L, units * 7L + 21L);
        notes = notes + ("," + inspectCargoDiversionCaseUpgradeNotesOut);
        double delayCompensationCargoDiversionCaseStandOut = VTSCargoDiversionCaseCalc.delayCompensationCargoDiversionCaseStand((double) units * 0.98 + 17.4, (double) units * 3.68 + 3.3, (double) units * 1.22 + 2.6, (double) units * 2.27 + 21.1, (double) units * 3.43 + 23.0);
        score += (long) delayCompensationCargoDiversionCaseStandOut;
        String summaryCargoDiversionCaseLoungeOut = VTSCargoDiversionCaseMapper.summaryCargoDiversionCaseLounge(units * 9L + 11L, units * 9L + 15L);
        notes = notes + ("," + summaryCargoDiversionCaseLoungeOut);
        try {
            long netDifferenceCargoDiversionCaseOut = VTSCargoDiversionCase.netDifferenceCargoDiversionCase(new ArrayList<>(List.of(16L, 70L, 58L, 44L)), new ArrayList<>(List.of(41L, 37L, 1L, 48L)), 711L);
            score += netDifferenceCargoDiversionCaseOut;
            long decayedCargoDiversionCaseBalanceOut = VTSCargoDiversionCase.decayedCargoDiversionCaseBalance(1843L, 2570L);
            score += decayedCargoDiversionCaseBalanceOut;
            long routeApprovalCargoDiversionCaseOut = VTSCargoDiversionCase.routeApprovalCargoDiversionCase(2698L, 47L);
            score += routeApprovalCargoDiversionCaseOut;
            long luhnCargoDiversionCaseReferenceOut = VTSCargoDiversionCase.luhnCargoDiversionCaseReference(2234L);
            score += luhnCargoDiversionCaseReferenceOut;
            List<Long> allocateCargoDiversionCaseOut = VTSCargoDiversionCase.allocateCargoDiversionCase(2470L, new ArrayList<>(List.of(22L, 59L, 7L, 6L, 58L)));
            score += allocateCargoDiversionCaseOut.get((int) 0L);
            String rateCargoDiversionCaseGateLadderOut = VTSCargoDiversionCasePolicy.rateCargoDiversionCaseGateLadder(1730L, 605L);
            notes = notes + ("," + rateCargoDiversionCaseGateLadderOut);
            rec = rec.on("land", 31694L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoDutyLog = cargoDutyLogService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoDutyLog);
            String peerCargoSlotSwap = cargoSlotSwapService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoSlotSwap);
            String downCargoComplaintCase = loungecargoFacade.handleCargoComplaintCase(caseId, units + 2L);
            notes = notes + ("|" + downCargoComplaintCase);
        }
        return caseId + ":cargodiversioncase:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoComplaintCase(caseId, units) moved behind the facade
}
