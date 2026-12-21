package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest workflow service. */
public final class VTSRefundRequestService {
    private final VTSRefundRequestRepository repo;
    private final EventBus bus;
    private final VTSInvoiceRunService invoiceRunService;
    private final VTSYieldTargetService yieldTargetService;
    private final VTSFlightopscargoFacade flightopscargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSRefundRequestService(VTSRefundRequestRepository repo, EventBus bus, VTSInvoiceRunService invoiceRunService, VTSYieldTargetService yieldTargetService, VTSFlightopscargoFacade flightopscargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.invoiceRunService = invoiceRunService;
        this.yieldTargetService = yieldTargetService;
        this.flightopscargoFacade = flightopscargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // RefundRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSRefundRequest rec = VTSRefundRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long parityRefundRequestOut = VTSRefundRequest.parityRefundRequest(units * 9L + 16L);
        score += parityRefundRequestOut;
        double bagExcessFeeRefundRequestSlotOut = VTSRefundRequestCalc.bagExcessFeeRefundRequestSlot((double) units * 2.02 + 23.0, (double) units * 1.17 + 15.9, (double) units * 3.82 + 1.6, (double) units * 1.04 + 20.8);
        score += (long) bagExcessFeeRefundRequestSlotOut;
        String labelRefundRequestBoardingOut = VTSRefundRequestMapper.labelRefundRequestBoarding(units * 4L + 23L, units * 2L + 24L, units * 8L + 25L);
        notes = notes + ("," + labelRefundRequestBoardingOut);
        try {
            long reconcileRefundRequestOut = VTSRefundRequest.reconcileRefundRequest(new ArrayList<>(List.of(10L, 11L, 74L)), new ArrayList<>(List.of(27L, 30L, 82L, 71L)), 2382L);
            score += reconcileRefundRequestOut;
            boolean canProcessRefundRequestOut = VTSRefundRequest.canProcessRefundRequest(1744L, 443L, 2777L);
            if (canProcessRefundRequestOut) score += 1L;
            List<Long> rationRefundRequestOut = VTSRefundRequest.rationRefundRequest(new ArrayList<>(List.of(9L, 23L, 61L, 82L)), 1941L);
            score += rationRefundRequestOut.get((int) 0L);
            String inspectRefundRequestBagNotesOut = VTSRefundRequestValidator.inspectRefundRequestBagNotes(448L, 1709L, 1828L);
            notes = notes + ("," + inspectRefundRequestBagNotesOut);
            String decideRefundRequestStandScoreOut = VTSRefundRequestPolicy.decideRefundRequestStandScore(484L, 1485L, 1570L);
            notes = notes + ("," + decideRefundRequestStandScoreOut);
            String absorbRefundRequestStandOut = VTSRefundRequestHandler.absorbRefundRequestStand("reroute", 177L);
            notes = notes + ("," + absorbRefundRequestStandOut);
            rec = rec.on("approve", 24123L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_REFUND_APPROVED, caseId + ":" + score);
        if (units < 22L) {
            String peerInvoiceRun = invoiceRunService.process(caseId, units + 8L);
            notes = notes + ("|" + peerInvoiceRun);
            String peerYieldTarget = yieldTargetService.process(caseId, units + 9L);
            notes = notes + ("|" + peerYieldTarget);
            String downCargoSlotRequest = flightopscargoFacade.handleCargoSlotRequest(caseId, units + 9L);
            notes = notes + ("|" + downCargoSlotRequest);
            String downCharterUnaccompaniedMinor = loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units + 9L);
            notes = notes + ("|" + downCharterUnaccompaniedMinor);
        }
        return caseId + ":refundrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoSlotRequest(caseId, units) moved behind the facade
}
