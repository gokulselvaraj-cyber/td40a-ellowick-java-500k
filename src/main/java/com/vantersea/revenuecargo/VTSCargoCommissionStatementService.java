package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement workflow service. */
public final class VTSCargoCommissionStatementService {
    private final VTSCargoCommissionStatementRepository repo;
    private final EventBus bus;
    private final VTSCargoCurrencyRateService cargoCurrencyRateService;
    private final VTSCargoInvoiceRunService cargoInvoiceRunService;
    private final VTSFlightopscharterFacade flightopscharterFacade;

    public VTSCargoCommissionStatementService(VTSCargoCommissionStatementRepository repo, EventBus bus, VTSCargoCurrencyRateService cargoCurrencyRateService, VTSCargoInvoiceRunService cargoInvoiceRunService, VTSFlightopscharterFacade flightopscharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCurrencyRateService = cargoCurrencyRateService;
        this.cargoInvoiceRunService = cargoInvoiceRunService;
        this.flightopscharterFacade = flightopscharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoCommissionStatement workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCommissionStatement rec = VTSCargoCommissionStatement.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long luhnCargoCommissionStatementReferenceOut = VTSCargoCommissionStatement.luhnCargoCommissionStatementReference(units * 4L + 32L);
        score += luhnCargoCommissionStatementReferenceOut;
        long weighCargoCommissionStatementAgingOut = VTSCargoCommissionStatement.weighCargoCommissionStatementAging(units * 4L + 24L, units * 4L + 21L);
        score += weighCargoCommissionStatementAgingOut;
        boolean inspectCargoCommissionStatementRampOkOut = VTSCargoCommissionStatementValidator.inspectCargoCommissionStatementRampOk((double) units * 1.66 + 26.0, units * 7L + 20L);
        if (inspectCargoCommissionStatementRampOkOut) score += 1L;
        String handleCargoCommissionStatementKioskOut = VTSCargoCommissionStatementHandler.handleCargoCommissionStatementKiosk(caseId + "-b", units * 9L + 27L);
        notes = notes + ("," + handleCargoCommissionStatementKioskOut);
        try {
            long discountCargoCommissionStatementOut = VTSCargoCommissionStatement.discountCargoCommissionStatement(1762L, 331L, false);
            score += discountCargoCommissionStatementOut;
            long approvalForCargoCommissionStatementOut = VTSCargoCommissionStatement.approvalForCargoCommissionStatement(1919L, 1430L);
            score += approvalForCargoCommissionStatementOut;
            long fairShareCargoCommissionStatementOut = VTSCargoCommissionStatement.fairShareCargoCommissionStatement(1761L, 112L);
            score += fairShareCargoCommissionStatementOut;
            long checkDigitCargoCommissionStatementOut = VTSCargoCommissionStatement.checkDigitCargoCommissionStatement(10L);
            score += checkDigitCargoCommissionStatementOut;
            rec = rec.on("issue", 61L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoCurrencyRate = cargoCurrencyRateService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoCurrencyRate);
            String peerCargoInvoiceRun = cargoInvoiceRunService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoInvoiceRun);
            String downCharterAircraft = flightopscharterFacade.handleCharterAircraft(caseId, units + 7L);
            notes = notes + ("|" + downCharterAircraft);
        }
        return caseId + ":cargocommissionstatement:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterAircraft(caseId, units) moved behind the facade
}
