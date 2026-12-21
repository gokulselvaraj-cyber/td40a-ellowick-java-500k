package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun workflow service. */
public final class VTSInvoiceRunService {
    private final VTSInvoiceRunRepository repo;
    private final EventBus bus;
    private final VTSFlightopscargoFacade flightopscargoFacade;
    private final VTSFlightopscharterFacade flightopscharterFacade;

    public VTSInvoiceRunService(VTSInvoiceRunRepository repo, EventBus bus, VTSFlightopscargoFacade flightopscargoFacade, VTSFlightopscharterFacade flightopscharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.flightopscargoFacade = flightopscargoFacade;
        this.flightopscharterFacade = flightopscharterFacade;
    }

    public String process(String caseId, long units) {
        // InvoiceRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSInvoiceRun rec = VTSInvoiceRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long overflowCostInvoiceRunOut = VTSInvoiceRun.overflowCostInvoiceRun(units * 3L + 37L, units * 6L + 30L);
        score += overflowCostInvoiceRunOut;
        long ladderInvoiceRunChargeOut = VTSInvoiceRun.ladderInvoiceRunCharge(units * 4L + 15L, units * 5L + 11L);
        score += ladderInvoiceRunChargeOut;
        long pointsLoadingInvoiceRunOut = VTSInvoiceRun.pointsLoadingInvoiceRun(units * 3L + 10L, units * 9L + 40L);
        score += pointsLoadingInvoiceRunOut;
        String classifyInvoiceRunLoungeScoreOut = VTSInvoiceRunPolicy.classifyInvoiceRunLoungeScore(units * 5L + 15L, units * 7L + 23L, units * 7L + 14L);
        notes = notes + ("," + classifyInvoiceRunLoungeScoreOut);
        double bagExcessFeeInvoiceRunGateOut = VTSInvoiceRunCalc.bagExcessFeeInvoiceRunGate((double) units * 3.94 + 28.0, (double) units * 1.94 + 5.0, (double) units * 1.27 + 23.8, (double) units * 0.76 + 23.1);
        score += (long) bagExcessFeeInvoiceRunGateOut;
        String respondInvoiceRunPushbackOut = VTSInvoiceRunHandler.respondInvoiceRunPushback(caseId + "-b", units * 4L + 25L);
        notes = notes + ("," + respondInvoiceRunPushbackOut);
        try {
            long staggerInvoiceRunOut = VTSInvoiceRun.staggerInvoiceRun(2601L, 1748L, 2528L);
            score += staggerInvoiceRunOut;
            List<Long> allocateInvoiceRunOut = VTSInvoiceRun.allocateInvoiceRun(2164L, new ArrayList<>(List.of(55L, 24L, 33L, 60L)));
            score += allocateInvoiceRunOut.get((int) 0L);
            long inspectInvoiceRunDispatchErrorsOut = VTSInvoiceRunValidator.inspectInvoiceRunDispatchErrors(2658L, 1737L);
            score += inspectInvoiceRunDispatchErrorsOut;
            rec = rec.on("check", 72L, 10L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoAircraft = flightopscargoFacade.handleCargoAircraft(caseId, units + 9L);
            notes = notes + ("|" + downCargoAircraft);
            String downCharterGateAssignment = flightopscharterFacade.handleCharterGateAssignment(caseId, units + 5L);
            notes = notes + ("|" + downCharterGateAssignment);
        }
        return caseId + ":invoicerun:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoAircraft(caseId, units) moved behind the facade
}
