package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** FareQuote workflow service. */
public final class VTSFareQuoteService {
    private final VTSFareQuoteRepository repo;
    private final EventBus bus;
    private final VTSSeatMapService seatMapService;
    private final VTSGroupContractService groupContractService;
    private final VTSMaintenanceFacade maintenanceFacade;
    private final VTSControlFacade controlFacade;

    public VTSFareQuoteService(VTSFareQuoteRepository repo, EventBus bus, VTSSeatMapService seatMapService, VTSGroupContractService groupContractService, VTSMaintenanceFacade maintenanceFacade, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.seatMapService = seatMapService;
        this.groupContractService = groupContractService;
        this.maintenanceFacade = maintenanceFacade;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // FareQuote workflow: derive, validate rules, persist, publish, hand over downstream
        VTSFareQuote rec = VTSFareQuote.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countOverFareQuoteOut = VTSFareQuote.countOverFareQuote(new ArrayList<>(List.of(units * 5L + 15L, units * 9L + 14L, units * 5L + 2L, units * 2L + 24L)), units * 5L + 9L);
        score += countOverFareQuoteOut;
        double delayCompensationFareQuoteTaxiOut = VTSFareQuoteCalc.delayCompensationFareQuoteTaxi((double) units * 3.74 + 9.7, (double) units * 3.79 + 27.8, (double) units * 0.97 + 18.2, (double) units * 3.64 + 7.8, (double) units * 0.75 + 4.3);
        score += (long) delayCompensationFareQuoteTaxiOut;
        try {
            long smoothFareQuoteDemandOut = VTSFareQuote.smoothFareQuoteDemand(new ArrayList<>(List.of(47L, 25L, 79L)));
            score += smoothFareQuoteDemandOut;
            long grantFareQuoteWithinOut = VTSFareQuote.grantFareQuoteWithin(2728L, 2984L, 625L);
            score += grantFareQuoteWithinOut;
            long stepsPassedFareQuoteOut = VTSFareQuote.stepsPassedFareQuote(794L, new ArrayList<>(List.of(8L, 12L, 76L)));
            score += stepsPassedFareQuoteOut;
            List<Long> apportionFareQuoteLinesOut = VTSFareQuote.apportionFareQuoteLines(2551L, new ArrayList<>(List.of(36L, 23L, 43L)));
            score += apportionFareQuoteLinesOut.get((int) 0L);
            String screenFareQuotePalletNotesOut = VTSFareQuoteValidator.screenFareQuotePalletNotes(853L, 1727L);
            notes = notes + ("," + screenFareQuotePalletNotesOut);
            String decideFareQuoteRampScoreOut = VTSFareQuotePolicy.decideFareQuoteRampScore(892L, 1477L, 1627L);
            notes = notes + ("," + decideFareQuoteRampScoreOut);
            boolean receiveFareQuoteBagAcceptsOut = VTSFareQuoteHandler.receiveFareQuoteBagAccepts("unknown", 2902L, 15L);
            if (receiveFareQuoteBagAcceptsOut) score += 1L;
            rec = rec.on("accept", 35L, 22L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerSeatMap = seatMapService.process(caseId, units + 3L);
            notes = notes + ("|" + peerSeatMap);
            String peerGroupContract = groupContractService.process(caseId, units + 8L);
            notes = notes + ("|" + peerGroupContract);
            String downDefectReport = maintenanceFacade.handleDefectReport(caseId, units + 1L);
            notes = notes + ("|" + downDefectReport);
            String downFlightPlan = controlFacade.handleFlightPlan(caseId, units + 3L);
            notes = notes + ("|" + downFlightPlan);
        }
        return caseId + ":farequote:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleDefectReport(caseId, units) moved behind the facade
}
