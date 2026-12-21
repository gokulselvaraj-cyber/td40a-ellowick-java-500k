package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget workflow service. */
public final class VTSCargoYieldTargetService {
    private final VTSCargoYieldTargetRepository repo;
    private final EventBus bus;
    private final VTSCargoInvoiceRunService cargoInvoiceRunService;
    private final VTSFlightopscharterFacade flightopscharterFacade;
    private final VTSTicketingcharterFacade ticketingcharterFacade;

    public VTSCargoYieldTargetService(VTSCargoYieldTargetRepository repo, EventBus bus, VTSCargoInvoiceRunService cargoInvoiceRunService, VTSFlightopscharterFacade flightopscharterFacade, VTSTicketingcharterFacade ticketingcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoInvoiceRunService = cargoInvoiceRunService;
        this.flightopscharterFacade = flightopscharterFacade;
        this.ticketingcharterFacade = ticketingcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoYieldTarget workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoYieldTarget rec = VTSCargoYieldTarget.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean flagRepeatCargoYieldTargetOut = VTSCargoYieldTarget.flagRepeatCargoYieldTarget(new ArrayList<>(List.of(units * 9L + 34L, units * 4L + 8L, units * 4L + 25L, units * 5L + 11L)), units * 2L + 34L, units * 7L + 40L);
        if (flagRepeatCargoYieldTargetOut) score += 1L;
        double delayCompensationCargoYieldTargetGateOut = VTSCargoYieldTargetCalc.delayCompensationCargoYieldTargetGate((double) units * 1.94 + 23.3, (double) units * 2.53 + 11.9, (double) units * 0.78 + 29.0, (double) units * 1.51 + 21.4, (double) units * 2.85 + 25.5);
        score += (long) delayCompensationCargoYieldTargetGateOut;
        String labelCargoYieldTargetFuelOut = VTSCargoYieldTargetMapper.labelCargoYieldTargetFuel(units * 9L + 6L, units * 1L + 16L);
        notes = notes + ("," + labelCargoYieldTargetFuelOut);
        long reactCargoYieldTargetBlockWeightOut = VTSCargoYieldTargetHandler.reactCargoYieldTargetBlockWeight(caseId + "-d", units * 9L + 23L, units * 6L + 9L);
        score += reactCargoYieldTargetBlockWeightOut;
        try {
            long averageCargoYieldTargetWeightedOut = VTSCargoYieldTarget.averageCargoYieldTargetWeighted(new ArrayList<>(List.of(25L, 44L, 80L)), new ArrayList<>(List.of(27L, 77L, 64L)));
            score += averageCargoYieldTargetWeightedOut;
            long tallyCargoYieldTargetBeltRateOut = VTSCargoYieldTarget.tallyCargoYieldTargetBeltRate(1662L);
            score += tallyCargoYieldTargetBeltRateOut;
            long backoffCargoYieldTargetOut = VTSCargoYieldTarget.backoffCargoYieldTarget(1808L, 29L, 2022L);
            score += backoffCargoYieldTargetOut;
            List<Long> apportionCargoYieldTargetLinesOut = VTSCargoYieldTarget.apportionCargoYieldTargetLines(137L, new ArrayList<>(List.of(30L, 26L, 9L)));
            score += apportionCargoYieldTargetLinesOut.get((int) 0L);
            String checkCargoYieldTargetFuelVerdictOut = VTSCargoYieldTargetValidator.checkCargoYieldTargetFuelVerdict(2861L, 645L);
            notes = notes + ("," + checkCargoYieldTargetFuelVerdictOut);
            String rateCargoYieldTargetCrewTreeOut = VTSCargoYieldTargetPolicy.rateCargoYieldTargetCrewTree(2385L, 929L, 1663L);
            notes = notes + ("," + rateCargoYieldTargetCrewTreeOut);
            rec = rec.on("monitor", 12153L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_REFUND_APPROVED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoInvoiceRun = cargoInvoiceRunService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoInvoiceRun);
            String downCharterFlight = flightopscharterFacade.handleCharterFlight(caseId, units + 8L);
            notes = notes + ("|" + downCharterFlight);
            String downCharterFareQuote = ticketingcharterFacade.handleCharterFareQuote(caseId, units + 6L);
            notes = notes + ("|" + downCharterFareQuote);
        }
        return caseId + ":cargoyieldtarget:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterFlight(caseId, units) moved behind the facade
}
