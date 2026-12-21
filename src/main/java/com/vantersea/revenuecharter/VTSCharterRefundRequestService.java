package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest workflow service. */
public final class VTSCharterRefundRequestService {
    private final VTSCharterRefundRequestRepository repo;
    private final EventBus bus;
    private final VTSCharterInvoiceRunService charterInvoiceRunService;

    public VTSCharterRefundRequestService(VTSCharterRefundRequestRepository repo, EventBus bus, VTSCharterInvoiceRunService charterInvoiceRunService) {
        this.repo = repo;
        this.bus = bus;
        this.charterInvoiceRunService = charterInvoiceRunService;
    }

    public String process(String caseId, long units) {
        // CharterRefundRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterRefundRequest rec = VTSCharterRefundRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean withinLimitCharterRefundRequestOut = VTSCharterRefundRequest.withinLimitCharterRefundRequest((double) units * 1.55 + 2.9, (double) units * 3.2 + 26.4, (double) units * 1.67 + 3.5);
        if (withinLimitCharterRefundRequestOut) score += 1L;
        long vetCharterRefundRequestSlotMaskOut = VTSCharterRefundRequestValidator.vetCharterRefundRequestSlotMask(units * 3L + 21L, units * 3L + 37L);
        score += vetCharterRefundRequestSlotMaskOut;
        String decideCharterRefundRequestBoardingTreeOut = VTSCharterRefundRequestPolicy.decideCharterRefundRequestBoardingTree(units * 3L + 6L, units * 2L + 2L, units * 8L + 26L);
        notes = notes + ("," + decideCharterRefundRequestBoardingTreeOut);
        double loadFactorPctCharterRefundRequestConnectOut = VTSCharterRefundRequestCalc.loadFactorPctCharterRefundRequestConnect((double) units * 2.94 + 2.4, (double) units * 3.36 + 28.9);
        score += (long) loadFactorPctCharterRefundRequestConnectOut;
        String summaryCharterRefundRequestMealOut = VTSCharterRefundRequestMapper.summaryCharterRefundRequestMeal(units * 2L + 2L, units * 8L + 9L);
        notes = notes + ("," + summaryCharterRefundRequestMealOut);
        long reactCharterRefundRequestMealWeightOut = VTSCharterRefundRequestHandler.reactCharterRefundRequestMealWeight(caseId + "-d", units * 5L + 6L, units * 2L + 23L);
        score += reactCharterRefundRequestMealWeightOut;
        try {
            long smoothCharterRefundRequestDemandOut = VTSCharterRefundRequest.smoothCharterRefundRequestDemand(new ArrayList<>(List.of(3L, 89L, 54L, 21L)));
            score += smoothCharterRefundRequestDemandOut;
            String gaugeCharterRefundRequestFillOut = VTSCharterRefundRequest.gaugeCharterRefundRequestFill(347L, 1713L);
            notes = notes + ("," + gaugeCharterRefundRequestFillOut);
            long scoreCharterRefundRequestOut = VTSCharterRefundRequest.scoreCharterRefundRequest(2621L, 2148L, 1076L, true);
            score += scoreCharterRefundRequestOut;
            rec = rec.on("approve", 35273L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_REFUND_APPROVED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterInvoiceRun = charterInvoiceRunService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterInvoiceRun);
        }
        return caseId + ":charterrefundrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: charterInvoiceRunService.process(caseId, units) moved behind the facade
}
