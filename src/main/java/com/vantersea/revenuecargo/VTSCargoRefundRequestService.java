package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest workflow service. */
public final class VTSCargoRefundRequestService {
    private final VTSCargoRefundRequestRepository repo;
    private final EventBus bus;
    private final VTSCargoYieldTargetService cargoYieldTargetService;
    private final VTSCargoInvoiceRunService cargoInvoiceRunService;
    private final VTSFlightopscharterFacade flightopscharterFacade;

    public VTSCargoRefundRequestService(VTSCargoRefundRequestRepository repo, EventBus bus, VTSCargoYieldTargetService cargoYieldTargetService, VTSCargoInvoiceRunService cargoInvoiceRunService, VTSFlightopscharterFacade flightopscharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoYieldTargetService = cargoYieldTargetService;
        this.cargoInvoiceRunService = cargoInvoiceRunService;
        this.flightopscharterFacade = flightopscharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoRefundRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoRefundRequest rec = VTSCargoRefundRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesCargoRefundRequestOut = VTSCargoRefundRequest.countSwitchesCargoRefundRequest(new ArrayList<>(List.of(units * 7L + 21L, units * 9L + 16L, units * 6L + 27L)));
        score += countSwitchesCargoRefundRequestOut;
        long ladderCargoRefundRequestChargeOut = VTSCargoRefundRequest.ladderCargoRefundRequestCharge(units * 7L + 24L, units * 3L + 40L);
        score += ladderCargoRefundRequestChargeOut;
        String classifyCargoRefundRequestStandTreeOut = VTSCargoRefundRequestPolicy.classifyCargoRefundRequestStandTree(units * 7L + 34L, units * 4L + 14L, units * 6L + 11L);
        notes = notes + ("," + classifyCargoRefundRequestStandTreeOut);
        double loadFactorPctCargoRefundRequestSectorOut = VTSCargoRefundRequestCalc.loadFactorPctCargoRefundRequestSector((double) units * 0.58 + 23.4, (double) units * 3.53 + 5.4);
        score += (long) loadFactorPctCargoRefundRequestSectorOut;
        String snapshotCargoRefundRequestPalletOut = VTSCargoRefundRequestMapper.snapshotCargoRefundRequestPallet(units * 9L + 12L, units * 9L + 22L);
        notes = notes + ("," + snapshotCargoRefundRequestPalletOut);
        String respondCargoRefundRequestTowOut = VTSCargoRefundRequestHandler.respondCargoRefundRequestTow(caseId + "-d", units * 3L + 28L);
        notes = notes + ("," + respondCargoRefundRequestTowOut);
        try {
            String windowForCargoRefundRequestOut = VTSCargoRefundRequest.windowForCargoRefundRequest(984L, 2L);
            notes = notes + ("," + windowForCargoRefundRequestOut);
            long modularCargoRefundRequestKeyOut = VTSCargoRefundRequest.modularCargoRefundRequestKey(40L);
            score += modularCargoRefundRequestKeyOut;
            boolean enforceCargoRefundRequestLimitOut = VTSCargoRefundRequest.enforceCargoRefundRequestLimit(3.3, 79.0, 49.8);
            if (enforceCargoRefundRequestLimitOut) score += 1L;
            boolean vetCargoRefundRequestPaxOkOut = VTSCargoRefundRequestValidator.vetCargoRefundRequestPaxOk(1977L, 1839L);
            if (vetCargoRefundRequestPaxOkOut) score += 1L;
            rec = rec.on("approve", 38103L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoYieldTarget = cargoYieldTargetService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoYieldTarget);
            String peerCargoInvoiceRun = cargoInvoiceRunService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoInvoiceRun);
            String downCharterRotation = flightopscharterFacade.handleCharterRotation(caseId, units + 9L);
            notes = notes + ("|" + downCharterRotation);
        }
        return caseId + ":cargorefundrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterRotation(caseId, units) moved behind the facade
}
