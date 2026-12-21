package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon workflow service. */
public final class VTSRevenueCouponService {
    private final VTSRevenueCouponRepository repo;
    private final EventBus bus;
    private final VTSInvoiceRunService invoiceRunService;
    private final VTSCurrencyRateService currencyRateService;
    private final VTSFlightopscargoFacade flightopscargoFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSRevenueCouponService(VTSRevenueCouponRepository repo, EventBus bus, VTSInvoiceRunService invoiceRunService, VTSCurrencyRateService currencyRateService, VTSFlightopscargoFacade flightopscargoFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.invoiceRunService = invoiceRunService;
        this.currencyRateService = currencyRateService;
        this.flightopscargoFacade = flightopscargoFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // RevenueCoupon workflow: derive, validate rules, persist, publish, hand over downstream
        VTSRevenueCoupon rec = VTSRevenueCoupon.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long rankRevenueCouponOut = VTSRevenueCoupon.rankRevenueCoupon(units * 9L + 19L, units * 8L + 14L, units * 8L + 2L, (units % 2L) == 1L);
        score += rankRevenueCouponOut;
        String hysteresisRevenueCouponOut = VTSRevenueCoupon.hysteresisRevenueCoupon(units * 4L + 29L, caseId + "-d");
        notes = notes + ("," + hysteresisRevenueCouponOut);
        long routeApprovalRevenueCouponOut = VTSRevenueCoupon.routeApprovalRevenueCoupon(units * 1L + 23L, units * 1L + 4L);
        score += routeApprovalRevenueCouponOut;
        String slotForRevenueCouponOut = VTSRevenueCoupon.slotForRevenueCoupon(units * 6L + 21L, units * 3L + 26L);
        notes = notes + ("," + slotForRevenueCouponOut);
        String classifyRevenueCouponConnectScoreOut = VTSRevenueCouponPolicy.classifyRevenueCouponConnectScore(units * 5L + 5L, units * 4L + 6L, units * 8L + 32L);
        notes = notes + ("," + classifyRevenueCouponConnectScoreOut);
        double reserveFuelKgRevenueCouponBagOut = VTSRevenueCouponCalc.reserveFuelKgRevenueCouponBag((double) units * 2.01 + 20.3, (double) units * 3.65 + 6.7, (double) units * 2.75 + 15.2);
        score += (long) reserveFuelKgRevenueCouponBagOut;
        String exportRevenueCouponTurnOut = VTSRevenueCouponMapper.exportRevenueCouponTurn((units % 2L) == 1L, units * 1L + 11L, units * 1L + 10L);
        notes = notes + ("," + exportRevenueCouponTurnOut);
        try {
            long luhnRevenueCouponReferenceOut = VTSRevenueCoupon.luhnRevenueCouponReference(1614L);
            score += luhnRevenueCouponReferenceOut;
            rec = rec.on("value", 14191L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerInvoiceRun = invoiceRunService.process(caseId, units + 4L);
            notes = notes + ("|" + peerInvoiceRun);
            String peerCurrencyRate = currencyRateService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCurrencyRate);
            String downCargoAircraft = flightopscargoFacade.handleCargoAircraft(caseId, units + 1L);
            notes = notes + ("|" + downCargoAircraft);
            String downCharterEngineRun = maintenancecharterFacade.handleCharterEngineRun(caseId, units + 4L);
            notes = notes + ("|" + downCharterEngineRun);
        }
        return caseId + ":revenuecoupon:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoAircraft(caseId, units) moved behind the facade
}
