package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote workflow service. */
public final class VTSCargoFareQuoteService {
    private final VTSCargoFareQuoteRepository repo;
    private final EventBus bus;
    private final VTSCargoGroupContractService cargoGroupContractService;
    private final VTSCargoAncillarySaleService cargoAncillarySaleService;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;
    private final VTSControlcargoFacade controlcargoFacade;

    public VTSCargoFareQuoteService(VTSCargoFareQuoteRepository repo, EventBus bus, VTSCargoGroupContractService cargoGroupContractService, VTSCargoAncillarySaleService cargoAncillarySaleService, VTSMaintenancecargoFacade maintenancecargoFacade, VTSControlcargoFacade controlcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroupContractService = cargoGroupContractService;
        this.cargoAncillarySaleService = cargoAncillarySaleService;
        this.maintenancecargoFacade = maintenancecargoFacade;
        this.controlcargoFacade = controlcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoFareQuote workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoFareQuote rec = VTSCargoFareQuote.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long windowCargoFareQuoteMeanOut = VTSCargoFareQuote.windowCargoFareQuoteMean(new ArrayList<>(List.of(units * 9L + 19L, units * 3L + 24L, units * 1L + 6L, units * 5L + 40L)), units * 6L + 8L);
        score += windowCargoFareQuoteMeanOut;
        long steadyBandCargoFareQuoteOut = VTSCargoFareQuote.steadyBandCargoFareQuote(units * 5L + 15L, units * 8L + 29L);
        score += steadyBandCargoFareQuoteOut;
        long grantCargoFareQuoteWithinOut = VTSCargoFareQuote.grantCargoFareQuoteWithin(units * 7L + 29L, units * 8L + 3L, units * 6L + 13L);
        score += grantCargoFareQuoteWithinOut;
        boolean validateCargoFareQuoteGalleyOkOut = VTSCargoFareQuoteValidator.validateCargoFareQuoteGalleyOk(units * 9L + 18L, units * 6L + 27L);
        if (validateCargoFareQuoteGalleyOkOut) score += 1L;
        String routeCargoFareQuoteTaxiOut = VTSCargoFareQuotePolicy.routeCargoFareQuoteTaxi(units * 2L + 14L, units * 1L + 6L, units * 8L + 8L);
        notes = notes + ("," + routeCargoFareQuoteTaxiOut);
        double crewDutyHoursCargoFareQuoteTurnOut = VTSCargoFareQuoteCalc.crewDutyHoursCargoFareQuoteTurn((double) units * 2.73 + 29.9, (double) units * 3.04 + 17.0, (double) units * 3.01 + 11.1);
        score += (long) crewDutyHoursCargoFareQuoteTurnOut;
        String labelCargoFareQuoteFuelOut = VTSCargoFareQuoteMapper.labelCargoFareQuoteFuel(units * 7L + 2L, units * 8L + 1L);
        notes = notes + ("," + labelCargoFareQuoteFuelOut);
        try {
            long delayCargoFareQuoteRetryOut = VTSCargoFareQuote.delayCargoFareQuoteRetry(969L, 1183L, 2530L);
            score += delayCargoFareQuoteRetryOut;
            rec = rec.on("accept", 71L, 30L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_BOOKING_PAID, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoGroupContract = cargoGroupContractService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoGroupContract);
            String peerCargoAncillarySale = cargoAncillarySaleService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoAncillarySale);
            String downCargoWorkPackage = maintenancecargoFacade.handleCargoWorkPackage(caseId, units + 7L);
            notes = notes + ("|" + downCargoWorkPackage);
            String downCargoSlotSwap = controlcargoFacade.handleCargoSlotSwap(caseId, units + 7L);
            notes = notes + ("|" + downCargoSlotSwap);
        }
        return caseId + ":cargofarequote:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoWorkPackage(caseId, units) moved behind the facade
}
