package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate workflow service. */
public final class VTSCurrencyRateService {
    private final VTSCurrencyRateRepository repo;
    private final EventBus bus;
    private final VTSInvoiceRunService invoiceRunService;
    private final VTSFlightopscargoFacade flightopscargoFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCurrencyRateService(VTSCurrencyRateRepository repo, EventBus bus, VTSInvoiceRunService invoiceRunService, VTSFlightopscargoFacade flightopscargoFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.invoiceRunService = invoiceRunService;
        this.flightopscargoFacade = flightopscargoFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CurrencyRate workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCurrencyRate rec = VTSCurrencyRate.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCurrencyRateOut = VTSCurrencyRate.netDifferenceCurrencyRate(new ArrayList<>(List.of(units * 2L + 17L, units * 3L + 16L, units * 6L + 38L, units * 4L + 13L, units * 8L + 20L)), new ArrayList<>(List.of(units * 5L + 39L, units * 1L + 32L, units * 7L + 14L)), units * 1L + 22L);
        score += netDifferenceCurrencyRateOut;
        boolean checkCurrencyRateStandOkOut = VTSCurrencyRateValidator.checkCurrencyRateStandOk(units * 4L + 17L, units * 7L + 17L);
        if (checkCurrencyRateStandOkOut) score += 1L;
        double ancillaryShareCurrencyRateLoadOut = VTSCurrencyRateCalc.ancillaryShareCurrencyRateLoad((double) units * 1.49 + 9.4, (double) units * 1.73 + 6.2);
        score += (long) ancillaryShareCurrencyRateLoadOut;
        String summaryCurrencyRateConnectOut = VTSCurrencyRateMapper.summaryCurrencyRateConnect(units * 6L + 8L, (double) units * 1.19 + 13.8);
        notes = notes + ("," + summaryCurrencyRateConnectOut);
        try {
            long weighCurrencyRatePriorityOut = VTSCurrencyRate.weighCurrencyRatePriority(1191L, 1741L, 1429L, false);
            score += weighCurrencyRatePriorityOut;
            long tallyCurrencyRateCargoWeightOut = VTSCurrencyRate.tallyCurrencyRateCargoWeight(1688L);
            score += tallyCurrencyRateCargoWeightOut;
            long splitCurrencyRateLevyOut = VTSCurrencyRate.splitCurrencyRateLevy(218L, 1826L, 1110L);
            score += splitCurrencyRateLevyOut;
            String hysteresisCurrencyRateOut = VTSCurrencyRate.hysteresisCurrencyRate(1914L, "agent");
            notes = notes + ("," + hysteresisCurrencyRateOut);
            long weighCurrencyRateAgingOut = VTSCurrencyRate.weighCurrencyRateAging(1240L, 2553L);
            score += weighCurrencyRateAgingOut;
            String gradeCurrencyRateTaxiOut = VTSCurrencyRatePolicy.gradeCurrencyRateTaxi(1751L, 197L, 1256L);
            notes = notes + ("," + gradeCurrencyRateTaxiOut);
            rec = rec.on("activate", 14344L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerInvoiceRun = invoiceRunService.process(caseId, units + 2L);
            notes = notes + ("|" + peerInvoiceRun);
            String downCargoRotation = flightopscargoFacade.handleCargoRotation(caseId, units + 2L);
            notes = notes + ("|" + downCargoRotation);
            String downCharterDutyLog = controlcharterFacade.handleCharterDutyLog(caseId, units + 4L);
            notes = notes + ("|" + downCharterDutyLog);
        }
        return caseId + ":currencyrate:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoRotation(caseId, units) moved behind the facade
}
