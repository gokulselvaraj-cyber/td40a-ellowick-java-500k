package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor workflow service. */
public final class VTSUnaccompaniedMinorService {
    private final VTSUnaccompaniedMinorRepository repo;
    private final EventBus bus;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSRevenueFacade revenueFacade;

    public VTSUnaccompaniedMinorService(VTSUnaccompaniedMinorRepository repo, EventBus bus, VTSComplaintCaseService complaintCaseService, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.complaintCaseService = complaintCaseService;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // UnaccompaniedMinor workflow: derive, validate rules, persist, publish, hand over downstream
        VTSUnaccompaniedMinor rec = VTSUnaccompaniedMinor.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesUnaccompaniedMinorOut = VTSUnaccompaniedMinor.countSwitchesUnaccompaniedMinor(new ArrayList<>(List.of(units * 5L + 28L, units * 4L + 2L, units * 1L + 15L, units * 2L + 7L)));
        score += countSwitchesUnaccompaniedMinorOut;
        long inspectUnaccompaniedMinorMealErrorsOut = VTSUnaccompaniedMinorValidator.inspectUnaccompaniedMinorMealErrors(units * 1L + 32L, units * 7L + 40L);
        score += inspectUnaccompaniedMinorMealErrorsOut;
        String classifyUnaccompaniedMinorGateOut = VTSUnaccompaniedMinorPolicy.classifyUnaccompaniedMinorGate(units * 6L + 25L, units * 7L + 1L, units * 4L + 3L);
        notes = notes + ("," + classifyUnaccompaniedMinorGateOut);
        double turnBufferMinUnaccompaniedMinorBagOut = VTSUnaccompaniedMinorCalc.turnBufferMinUnaccompaniedMinorBag((double) units * 3.34 + 2.5, (double) units * 2.18 + 15.2, (double) units * 2.89 + 11.9, (double) units * 0.94 + 1.9);
        score += (long) turnBufferMinUnaccompaniedMinorBagOut;
        boolean absorbUnaccompaniedMinorLoungeAcceptsOut = VTSUnaccompaniedMinorHandler.absorbUnaccompaniedMinorLoungeAccepts(caseId + "-c", units * 1L + 19L, units * 2L + 13L);
        if (absorbUnaccompaniedMinorLoungeAcceptsOut) score += 1L;
        try {
            boolean isDuplicateUnaccompaniedMinorOut = VTSUnaccompaniedMinor.isDuplicateUnaccompaniedMinor(new ArrayList<>(List.of(71L, 13L, 43L, 76L)), 1192L, 2147L);
            if (isDuplicateUnaccompaniedMinorOut) score += 1L;
            boolean checkWindowUnaccompaniedMinorOut = VTSUnaccompaniedMinor.checkWindowUnaccompaniedMinor(2827L, 2032L, 2706L);
            if (checkWindowUnaccompaniedMinorOut) score += 1L;
            String windowForUnaccompaniedMinorOut = VTSUnaccompaniedMinor.windowForUnaccompaniedMinor(749L, 5L);
            notes = notes + ("," + windowForUnaccompaniedMinorOut);
            long grantUnaccompaniedMinorWithinOut = VTSUnaccompaniedMinor.grantUnaccompaniedMinorWithin(2746L, 2968L, 283L);
            score += grantUnaccompaniedMinorWithinOut;
            rec = rec.on("collect", 13820L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_ASSIST_REQUESTED, caseId + ":" + score);
        if (units < 22L) {
            String peerComplaintCase = complaintCaseService.process(caseId, units + 6L);
            notes = notes + ("|" + peerComplaintCase);
            String downRefundRequest = revenueFacade.handleRefundRequest(caseId, units + 4L);
            notes = notes + ("|" + downRefundRequest);
        }
        return caseId + ":unaccompaniedminor:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleRefundRequest(caseId, units) moved behind the facade
}
