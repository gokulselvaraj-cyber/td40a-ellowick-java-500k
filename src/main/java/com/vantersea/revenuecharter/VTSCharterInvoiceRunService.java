package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun workflow service. */
public final class VTSCharterInvoiceRunService {
    private final VTSCharterInvoiceRunRepository repo;
    private final EventBus bus;

    public VTSCharterInvoiceRunService(VTSCharterInvoiceRunRepository repo, EventBus bus) {
        this.repo = repo;
        this.bus = bus;
    }

    public String process(String caseId, long units) {
        // CharterInvoiceRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterInvoiceRun rec = VTSCharterInvoiceRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCharterInvoiceRunOut = VTSCharterInvoiceRun.netDifferenceCharterInvoiceRun(new ArrayList<>(List.of(units * 9L + 9L, units * 7L + 18L, units * 6L + 35L, units * 6L + 6L)), new ArrayList<>(List.of(units * 6L + 23L, units * 5L + 32L, units * 4L + 12L, units * 9L + 28L)), units * 2L + 30L);
        score += netDifferenceCharterInvoiceRunOut;
        long ageCharterInvoiceRunOut = VTSCharterInvoiceRun.ageCharterInvoiceRun(units * 6L + 21L, units * 2L + 17L);
        score += ageCharterInvoiceRunOut;
        double yieldPerMileCharterInvoiceRunMileageOut = VTSCharterInvoiceRunCalc.yieldPerMileCharterInvoiceRunMileage((double) units * 2.04 + 21.4, (double) units * 2.05 + 26.4);
        score += (long) yieldPerMileCharterInvoiceRunMileageOut;
        String snapshotCharterInvoiceRunLoungeOut = VTSCharterInvoiceRunMapper.snapshotCharterInvoiceRunLounge(units * 1L + 38L, units * 7L + 31L, units * 4L + 2L);
        notes = notes + ("," + snapshotCharterInvoiceRunLoungeOut);
        try {
            long smoothCharterInvoiceRunDemandOut = VTSCharterInvoiceRun.smoothCharterInvoiceRunDemand(new ArrayList<>(List.of(16L, 12L, 22L, 79L, 37L)));
            score += smoothCharterInvoiceRunDemandOut;
            long averageCharterInvoiceRunWeightedOut = VTSCharterInvoiceRun.averageCharterInvoiceRunWeighted(new ArrayList<>(List.of(65L, 53L, 59L, 84L, 68L)), new ArrayList<>(List.of(44L, 27L, 37L, 22L)));
            score += averageCharterInvoiceRunWeightedOut;
            String stampCharterInvoiceRunOut = VTSCharterInvoiceRun.stampCharterInvoiceRun("desk", "ops", 1571L, 1559L);
            notes = notes + ("," + stampCharterInvoiceRunOut);
            long respondCharterInvoiceRunApronAmountOut = VTSCharterInvoiceRunHandler.respondCharterInvoiceRunApronAmount("unknown", 2519L, 2765L);
            score += respondCharterInvoiceRunApronAmountOut;
            rec = rec.on("check", 20675L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        return caseId + ":charterinvoicerun:" + String.valueOf(score) + notes + "";
    }
}
