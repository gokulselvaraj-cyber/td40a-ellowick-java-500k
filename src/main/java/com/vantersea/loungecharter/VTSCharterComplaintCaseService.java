package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase workflow service. */
public final class VTSCharterComplaintCaseService {
    private final VTSCharterComplaintCaseRepository repo;
    private final EventBus bus;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterComplaintCaseService(VTSCharterComplaintCaseRepository repo, EventBus bus, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterComplaintCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterComplaintCase rec = VTSCharterComplaintCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long tallyCharterComplaintCasePaxRatioOut = VTSCharterComplaintCase.tallyCharterComplaintCasePaxRatio(units * 7L + 18L);
        score += tallyCharterComplaintCasePaxRatioOut;
        String classifyCharterComplaintCaseLoadOut = VTSCharterComplaintCase.classifyCharterComplaintCaseLoad((double) units * 1.07 + 10.5, (double) units * 3.57 + 22.7, (double) units * 2.33 + 16.0);
        notes = notes + ("," + classifyCharterComplaintCaseLoadOut);
        boolean withinLimitCharterComplaintCaseOut = VTSCharterComplaintCase.withinLimitCharterComplaintCase((double) units * 2.49 + 23.4, (double) units * 3.94 + 17.0, (double) units * 2.35 + 13.2);
        if (withinLimitCharterComplaintCaseOut) score += 1L;
        double ancillaryShareCharterComplaintCaseDispatchOut = VTSCharterComplaintCaseCalc.ancillaryShareCharterComplaintCaseDispatch((double) units * 2.86 + 25.9, (double) units * 2.86 + 20.4);
        score += (long) ancillaryShareCharterComplaintCaseDispatchOut;
        String summaryCharterComplaintCaseDispatchOut = VTSCharterComplaintCaseMapper.summaryCharterComplaintCaseDispatch(units * 3L + 40L, caseId + "-a");
        notes = notes + ("," + summaryCharterComplaintCaseDispatchOut);
        try {
            long priceCharterComplaintCaseBagWeightOut = VTSCharterComplaintCase.priceCharterComplaintCaseBagWeight(1524L);
            score += priceCharterComplaintCaseBagWeightOut;
            long penaltyCharterComplaintCaseDelayOut = VTSCharterComplaintCase.penaltyCharterComplaintCaseDelay(2988L, 1314L);
            score += penaltyCharterComplaintCaseDelayOut;
            long bandIndexCharterComplaintCaseOut = VTSCharterComplaintCase.bandIndexCharterComplaintCase(2937L, new ArrayList<>(List.of(43L, 77L, 19L, 38L, 4L)));
            score += bandIndexCharterComplaintCaseOut;
            boolean validateCharterComplaintCaseGalleyOut = VTSCharterComplaintCaseValidator.validateCharterComplaintCaseGalley(2760L, 2734L);
            if (validateCharterComplaintCaseGalleyOut) score += 1L;
            String classifyCharterComplaintCaseLoadScoreOut = VTSCharterComplaintCasePolicy.classifyCharterComplaintCaseLoadScore(412L, 1071L, 231L);
            notes = notes + ("," + classifyCharterComplaintCaseLoadScoreOut);
            boolean receiveCharterComplaintCaseSectorAcceptsOut = VTSCharterComplaintCaseHandler.receiveCharterComplaintCaseSectorAccepts("bag", 2000L, 2228L);
            if (receiveCharterComplaintCaseSectorAcceptsOut) score += 1L;
            rec = rec.on("review", 4603L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterRefundRequest = revenuecharterFacade.handleCharterRefundRequest(caseId, units + 2L);
            notes = notes + ("|" + downCharterRefundRequest);
        }
        return caseId + ":chartercomplaintcase:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterRefundRequest(caseId, units) moved behind the facade
}
