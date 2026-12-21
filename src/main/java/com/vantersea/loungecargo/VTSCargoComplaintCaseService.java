package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase workflow service. */
public final class VTSCargoComplaintCaseService {
    private final VTSCargoComplaintCaseRepository repo;
    private final EventBus bus;
    private final VTSRevenuecargoFacade revenuecargoFacade;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCargoComplaintCaseService(VTSCargoComplaintCaseRepository repo, EventBus bus, VTSRevenuecargoFacade revenuecargoFacade, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.revenuecargoFacade = revenuecargoFacade;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoComplaintCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoComplaintCase rec = VTSCargoComplaintCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean withinLimitCargoComplaintCaseOut = VTSCargoComplaintCase.withinLimitCargoComplaintCase((double) units * 3.67 + 27.5, (double) units * 1.97 + 6.9, (double) units * 3.79 + 29.1);
        if (withinLimitCargoComplaintCaseOut) score += 1L;
        long reconcileCargoComplaintCaseOut = VTSCargoComplaintCase.reconcileCargoComplaintCase(new ArrayList<>(List.of(units * 3L + 8L, units * 7L + 11L, units * 3L + 12L, units * 5L + 26L)), new ArrayList<>(List.of(units * 2L + 2L, units * 7L + 13L, units * 7L + 11L, units * 4L + 19L)), units * 1L + 9L);
        score += reconcileCargoComplaintCaseOut;
        String rateCargoComplaintCaseSectorMemberOut = VTSCargoComplaintCasePolicy.rateCargoComplaintCaseSectorMember(units * 1L + 18L, units * 1L + 16L, (units % 2L) == 1L);
        notes = notes + ("," + rateCargoComplaintCaseSectorMemberOut);
        double takeoffMassKgCargoComplaintCaseTailOut = VTSCargoComplaintCaseCalc.takeoffMassKgCargoComplaintCaseTail((double) units * 1.91 + 9.9, (double) units * 1.19 + 9.1, (double) units * 2.41 + 27.1, (double) units * 2.08 + 5.4);
        score += (long) takeoffMassKgCargoComplaintCaseTailOut;
        String exportCargoComplaintCaseDeiceOut = VTSCargoComplaintCaseMapper.exportCargoComplaintCaseDeice(caseId + "-c", units * 3L + 5L);
        notes = notes + ("," + exportCargoComplaintCaseDeiceOut);
        try {
            long bucketCargoComplaintCaseOut = VTSCargoComplaintCase.bucketCargoComplaintCase(1528L, 1410L);
            score += bucketCargoComplaintCaseOut;
            long windowCargoComplaintCaseMeanOut = VTSCargoComplaintCase.windowCargoComplaintCaseMean(new ArrayList<>(List.of(18L, 53L, 6L, 44L)), 2513L);
            score += windowCargoComplaintCaseMeanOut;
            long stepsPassedCargoComplaintCaseOut = VTSCargoComplaintCase.stepsPassedCargoComplaintCase(2639L, new ArrayList<>(List.of(87L, 8L, 68L)));
            score += stepsPassedCargoComplaintCaseOut;
            long validateCargoComplaintCaseSlottingMaskOut = VTSCargoComplaintCaseValidator.validateCargoComplaintCaseSlottingMask(1024L, 2340L);
            score += validateCargoComplaintCaseSlottingMaskOut;
            rec = rec.on("review", 57L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoCommissionStatement = revenuecargoFacade.handleCargoCommissionStatement(caseId, units + 4L);
            notes = notes + ("|" + downCargoCommissionStatement);
            String downCharterPushbackRequest = turnaroundcharterFacade.handleCharterPushbackRequest(caseId, units + 6L);
            notes = notes + ("|" + downCharterPushbackRequest);
        }
        return caseId + ":cargocomplaintcase:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoCommissionStatement(caseId, units) moved behind the facade
}
