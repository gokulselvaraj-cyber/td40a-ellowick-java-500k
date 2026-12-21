package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget workflow service. */
public final class VTSYieldTargetService {
    private final VTSYieldTargetRepository repo;
    private final EventBus bus;
    private final VTSInvoiceRunService invoiceRunService;
    private final VTSFlightopscargoFacade flightopscargoFacade;

    public VTSYieldTargetService(VTSYieldTargetRepository repo, EventBus bus, VTSInvoiceRunService invoiceRunService, VTSFlightopscargoFacade flightopscargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.invoiceRunService = invoiceRunService;
        this.flightopscargoFacade = flightopscargoFacade;
    }

    public String process(String caseId, long units) {
        // YieldTarget workflow: derive, validate rules, persist, publish, hand over downstream
        VTSYieldTarget rec = VTSYieldTarget.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long steppedPenaltyYieldTargetOut = VTSYieldTarget.steppedPenaltyYieldTarget(units * 6L + 14L, units * 2L + 33L);
        score += steppedPenaltyYieldTargetOut;
        String checkYieldTargetGalleyVerdictOut = VTSYieldTargetValidator.checkYieldTargetGalleyVerdict(units * 2L + 34L, units * 9L + 21L);
        notes = notes + ("," + checkYieldTargetGalleyVerdictOut);
        double crewDutyHoursYieldTargetCouponOut = VTSYieldTargetCalc.crewDutyHoursYieldTargetCoupon((double) units * 2.96 + 15.6, (double) units * 0.98 + 16.8, (double) units * 1.61 + 1.3);
        score += (long) crewDutyHoursYieldTargetCouponOut;
        try {
            long pointsLoadingYieldTargetOut = VTSYieldTarget.pointsLoadingYieldTarget(2471L, 1439L);
            score += pointsLoadingYieldTargetOut;
            long decayedYieldTargetBalanceOut = VTSYieldTarget.decayedYieldTargetBalance(450L, 2414L);
            score += decayedYieldTargetBalanceOut;
            List<Long> spreadYieldTargetOut = VTSYieldTarget.spreadYieldTarget(1489L, new ArrayList<>(List.of(8L, 88L, 30L, 72L, 46L)));
            score += spreadYieldTargetOut.get((int) 0L);
            long apportionYieldTargetOut = VTSYieldTarget.apportionYieldTarget(2489L, 166L, 1498L);
            score += apportionYieldTargetOut;
            long bucketYieldTargetOut = VTSYieldTarget.bucketYieldTarget(2940L, 1537L);
            score += bucketYieldTargetOut;
            rec = rec.on("monitor", 12450L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerInvoiceRun = invoiceRunService.process(caseId, units + 8L);
            notes = notes + ("|" + peerInvoiceRun);
            String downCargoDelayEvent = flightopscargoFacade.handleCargoDelayEvent(caseId, units + 6L);
            notes = notes + ("|" + downCargoDelayEvent);
        }
        return caseId + ":yieldtarget:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoDelayEvent(caseId, units) moved behind the facade
}
