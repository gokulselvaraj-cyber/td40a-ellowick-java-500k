package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate workflow service. */
public final class VTSCargoCurrencyRateService {
    private final VTSCargoCurrencyRateRepository repo;
    private final EventBus bus;
    private final VTSCargoInvoiceRunService cargoInvoiceRunService;
    private final VTSFlightopscharterFacade flightopscharterFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCargoCurrencyRateService(VTSCargoCurrencyRateRepository repo, EventBus bus, VTSCargoInvoiceRunService cargoInvoiceRunService, VTSFlightopscharterFacade flightopscharterFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoInvoiceRunService = cargoInvoiceRunService;
        this.flightopscharterFacade = flightopscharterFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoCurrencyRate workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCurrencyRate rec = VTSCargoCurrencyRate.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String auditCargoCurrencyRateOut = VTSCargoCurrencyRate.auditCargoCurrencyRate(caseId + "-b", caseId + "-b", units * 5L + 16L, units * 4L + 27L);
        notes = notes + ("," + auditCargoCurrencyRateOut);
        double bagExcessFeeCargoCurrencyRateSlottingOut = VTSCargoCurrencyRateCalc.bagExcessFeeCargoCurrencyRateSlotting((double) units * 3.7 + 22.8, (double) units * 0.93 + 13.2, (double) units * 1.22 + 22.6, (double) units * 1.09 + 2.5);
        score += (long) bagExcessFeeCargoCurrencyRateSlottingOut;
        String summaryCargoCurrencyRateBagOut = VTSCargoCurrencyRateMapper.summaryCargoCurrencyRateBag(caseId + "-d", units * 5L + 18L);
        notes = notes + ("," + summaryCargoCurrencyRateBagOut);
        try {
            long roundedPriceCargoCurrencyRateOut = VTSCargoCurrencyRate.roundedPriceCargoCurrencyRate(1428L, 852L, false);
            score += roundedPriceCargoCurrencyRateOut;
            long quoteCargoCurrencyRateHangarFactorOut = VTSCargoCurrencyRate.quoteCargoCurrencyRateHangarFactor(2870L);
            score += quoteCargoCurrencyRateHangarFactorOut;
            long smoothCargoCurrencyRateDemandOut = VTSCargoCurrencyRate.smoothCargoCurrencyRateDemand(new ArrayList<>(List.of(30L, 20L, 60L, 19L)));
            score += smoothCargoCurrencyRateDemandOut;
            List<Long> rationCargoCurrencyRateOut = VTSCargoCurrencyRate.rationCargoCurrencyRate(new ArrayList<>(List.of(8L, 77L, 74L)), 1760L);
            score += rationCargoCurrencyRateOut.get((int) 0L);
            long netDifferenceCargoCurrencyRateOut = VTSCargoCurrencyRate.netDifferenceCargoCurrencyRate(new ArrayList<>(List.of(31L, 79L, 62L)), new ArrayList<>(List.of(59L, 75L, 44L, 80L, 83L)), 331L);
            score += netDifferenceCargoCurrencyRateOut;
            String absorbCargoCurrencyRateCabinStrictOut = VTSCargoCurrencyRateHandler.absorbCargoCurrencyRateCabinStrict("hangar", 1600L, 12L);
            notes = notes + ("," + absorbCargoCurrencyRateCabinStrictOut);
            rec = rec.on("activate", 7199L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoInvoiceRun = cargoInvoiceRunService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoInvoiceRun);
            String downCharterAircraft = flightopscharterFacade.handleCharterAircraft(caseId, units + 7L);
            notes = notes + ("|" + downCharterAircraft);
            String downCharterAirworthinessCheck = maintenancecharterFacade.handleCharterAirworthinessCheck(caseId, units + 1L);
            notes = notes + ("|" + downCharterAirworthinessCheck);
        }
        return caseId + ":cargocurrencyrate:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterAircraft(caseId, units) moved behind the facade
}
