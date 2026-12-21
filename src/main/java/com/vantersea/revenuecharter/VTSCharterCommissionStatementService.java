package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement workflow service. */
public final class VTSCharterCommissionStatementService {
    private final VTSCharterCommissionStatementRepository repo;
    private final EventBus bus;
    private final VTSCharterYieldTargetService charterYieldTargetService;
    private final VTSCharterRefundRequestService charterRefundRequestService;

    public VTSCharterCommissionStatementService(VTSCharterCommissionStatementRepository repo, EventBus bus, VTSCharterYieldTargetService charterYieldTargetService, VTSCharterRefundRequestService charterRefundRequestService) {
        this.repo = repo;
        this.bus = bus;
        this.charterYieldTargetService = charterYieldTargetService;
        this.charterRefundRequestService = charterRefundRequestService;
    }

    public String process(String caseId, long units) {
        // CharterCommissionStatement workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCommissionStatement rec = VTSCharterCommissionStatement.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long locateCharterCommissionStatementTwinOut = VTSCharterCommissionStatement.locateCharterCommissionStatementTwin(new ArrayList<>(List.of(units * 6L + 18L, units * 2L + 27L, units * 6L + 17L, units * 8L + 13L)), units * 6L + 31L, units * 3L + 20L);
        score += locateCharterCommissionStatementTwinOut;
        double turnBufferMinCharterCommissionStatementGateOut = VTSCharterCommissionStatementCalc.turnBufferMinCharterCommissionStatementGate((double) units * 1.8 + 28.3, (double) units * 0.51 + 26.2, (double) units * 2.83 + 28.0, (double) units * 3.25 + 3.4);
        score += (long) turnBufferMinCharterCommissionStatementGateOut;
        String digestCharterCommissionStatementBoardingOut = VTSCharterCommissionStatementMapper.digestCharterCommissionStatementBoarding(caseId + "-a", (double) units * 1.46 + 20.7);
        notes = notes + ("," + digestCharterCommissionStatementBoardingOut);
        try {
            long roundedPriceCharterCommissionStatementOut = VTSCharterCommissionStatement.roundedPriceCharterCommissionStatement(2947L, 70L, true);
            score += roundedPriceCharterCommissionStatementOut;
            long nearestCharterCommissionStatementPointOut = VTSCharterCommissionStatement.nearestCharterCommissionStatementPoint(1021L, new ArrayList<>(List.of(12L, 22L, 75L, 47L)));
            score += nearestCharterCommissionStatementPointOut;
            long bestOfferCharterCommissionStatementOut = VTSCharterCommissionStatement.bestOfferCharterCommissionStatement(720L, 1885L, true);
            score += bestOfferCharterCommissionStatementOut;
            long trimmedAverageCharterCommissionStatementOut = VTSCharterCommissionStatement.trimmedAverageCharterCommissionStatement(new ArrayList<>(List.of(69L, 44L, 47L, 26L, 25L)), new ArrayList<>(List.of(36L, 41L, 69L)));
            score += trimmedAverageCharterCommissionStatementOut;
            String inspectCharterCommissionStatementConnectNotesOut = VTSCharterCommissionStatementValidator.inspectCharterCommissionStatementConnectNotes(37.2, 1052L);
            notes = notes + ("," + inspectCharterCommissionStatementConnectNotesOut);
            String judgeCharterCommissionStatementHoldOut = VTSCharterCommissionStatementPolicy.judgeCharterCommissionStatementHold(1338L, 2272L, 586L);
            notes = notes + ("," + judgeCharterCommissionStatementHoldOut);
            rec = rec.on("issue", 38591L, 6L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterYieldTarget = charterYieldTargetService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterYieldTarget);
            String peerCharterRefundRequest = charterRefundRequestService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterRefundRequest);
        }
        return caseId + ":chartercommissionstatement:" + String.valueOf(score) + notes + "";
    }
    // retired: charterYieldTargetService.process(caseId, units) moved behind the facade
}
