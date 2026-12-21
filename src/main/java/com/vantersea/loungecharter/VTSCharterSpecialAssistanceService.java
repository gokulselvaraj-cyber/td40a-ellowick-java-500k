package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance workflow service. */
public final class VTSCharterSpecialAssistanceService {
    private final VTSCharterSpecialAssistanceRepository repo;
    private final EventBus bus;
    private final VTSCharterComplaintCaseService charterComplaintCaseService;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterSpecialAssistanceService(VTSCharterSpecialAssistanceRepository repo, EventBus bus, VTSCharterComplaintCaseService charterComplaintCaseService, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterComplaintCaseService = charterComplaintCaseService;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterSpecialAssistance workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterSpecialAssistance rec = VTSCharterSpecialAssistance.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCharterSpecialAssistanceChargeOut = VTSCharterSpecialAssistance.ladderCharterSpecialAssistanceCharge(units * 3L + 16L, units * 3L + 40L);
        score += ladderCharterSpecialAssistanceChargeOut;
        String screenCharterSpecialAssistanceRampVerdictOut = VTSCharterSpecialAssistanceValidator.screenCharterSpecialAssistanceRampVerdict(units * 4L + 29L, units * 4L + 30L);
        notes = notes + ("," + screenCharterSpecialAssistanceRampVerdictOut);
        String digestCharterSpecialAssistanceConnectOut = VTSCharterSpecialAssistanceMapper.digestCharterSpecialAssistanceConnect(caseId + "-b", units * 6L + 3L);
        notes = notes + ("," + digestCharterSpecialAssistanceConnectOut);
        try {
            long countOverCharterSpecialAssistanceOut = VTSCharterSpecialAssistance.countOverCharterSpecialAssistance(new ArrayList<>(List.of(66L, 5L, 80L)), 2751L);
            score += countOverCharterSpecialAssistanceOut;
            List<Long> rationCharterSpecialAssistanceOut = VTSCharterSpecialAssistance.rationCharterSpecialAssistance(new ArrayList<>(List.of(83L, 35L, 3L, 39L)), 1025L);
            score += rationCharterSpecialAssistanceOut.get((int) 0L);
            long checkDigitCharterSpecialAssistanceOut = VTSCharterSpecialAssistance.checkDigitCharterSpecialAssistance(2114L);
            score += checkDigitCharterSpecialAssistanceOut;
            String decideCharterSpecialAssistanceMileageLadderOut = VTSCharterSpecialAssistancePolicy.decideCharterSpecialAssistanceMileageLadder(103L, 2652L);
            notes = notes + ("," + decideCharterSpecialAssistanceMileageLadderOut);
            boolean receiveCharterSpecialAssistanceSlottingAcceptsOut = VTSCharterSpecialAssistanceHandler.receiveCharterSpecialAssistanceSlottingAccepts("turn", 499L, 227L);
            if (receiveCharterSpecialAssistanceSlottingAcceptsOut) score += 1L;
            rec = rec.on("assign", 24585L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterComplaintCase = charterComplaintCaseService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterComplaintCase);
            String downCharterCommissionStatement = revenuecharterFacade.handleCharterCommissionStatement(caseId, units + 9L);
            notes = notes + ("|" + downCharterCommissionStatement);
        }
        return caseId + ":charterspecialassistance:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterCommissionStatement(caseId, units) moved behind the facade
}
