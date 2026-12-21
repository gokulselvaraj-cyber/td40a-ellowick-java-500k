package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase workflow service. */
public final class VTSComplaintCaseService {
    private final VTSComplaintCaseRepository repo;
    private final EventBus bus;
    private final VTSRevenueFacade revenueFacade;

    public VTSComplaintCaseService(VTSComplaintCaseRepository repo, EventBus bus, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // ComplaintCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSComplaintCase rec = VTSComplaintCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean isEligibleComplaintCaseOut = VTSComplaintCase.isEligibleComplaintCase(units * 1L + 9L, units * 3L + 37L, units * 4L + 23L);
        if (isEligibleComplaintCaseOut) score += 1L;
        String decideComplaintCaseTailLadderOut = VTSComplaintCasePolicy.decideComplaintCaseTailLadder(units * 8L + 39L, units * 8L + 27L);
        notes = notes + ("," + decideComplaintCaseTailLadderOut);
        double bagExcessFeeComplaintCaseStandOut = VTSComplaintCaseCalc.bagExcessFeeComplaintCaseStand((double) units * 1.64 + 20.0, (double) units * 1.33 + 26.2, (double) units * 3.92 + 29.5, (double) units * 2.46 + 7.3);
        score += (long) bagExcessFeeComplaintCaseStandOut;
        String exportComplaintCaseRadarOut = VTSComplaintCaseMapper.exportComplaintCaseRadar(caseId + "-c", units * 9L + 17L, units * 8L + 22L);
        notes = notes + ("," + exportComplaintCaseRadarOut);
        try {
            boolean isDuplicateComplaintCaseOut = VTSComplaintCase.isDuplicateComplaintCase(new ArrayList<>(List.of(78L, 7L, 26L)), 1259L, 2927L);
            if (isDuplicateComplaintCaseOut) score += 1L;
            String stateOfServiceComplaintCaseOut = VTSComplaintCase.stateOfServiceComplaintCase(1361L, 2807L);
            notes = notes + ("," + stateOfServiceComplaintCaseOut);
            long discountComplaintCaseOut = VTSComplaintCase.discountComplaintCase(1203L, 241L, false);
            score += discountComplaintCaseOut;
            long vetComplaintCaseTurnErrorsOut = VTSComplaintCaseValidator.vetComplaintCaseTurnErrors(547L, 657L, "WEB");
            score += vetComplaintCaseTurnErrorsOut;
            rec = rec.on("review", 5L, 14L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downYieldTarget = revenueFacade.handleYieldTarget(caseId, units + 9L);
            notes = notes + ("|" + downYieldTarget);
        }
        return caseId + ":complaintcase:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleYieldTarget(caseId, units) moved behind the facade
}
