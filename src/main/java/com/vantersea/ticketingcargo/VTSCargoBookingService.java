package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking workflow service. */
public final class VTSCargoBookingService {
    private final VTSCargoBookingRepository repo;
    private final EventBus bus;
    private final VTSCargoSeatMapService cargoSeatMapService;
    private final VTSCargoFareQuoteService cargoFareQuoteService;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSCargoBookingService(VTSCargoBookingRepository repo, EventBus bus, VTSCargoSeatMapService cargoSeatMapService, VTSCargoFareQuoteService cargoFareQuoteService, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoSeatMapService = cargoSeatMapService;
        this.cargoFareQuoteService = cargoFareQuoteService;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoBooking workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoBooking rec = VTSCargoBooking.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCargoBookingOut = VTSCargoBooking.staggerCargoBooking(units * 3L + 38L, units * 4L + 40L, units * 8L + 16L);
        score += staggerCargoBookingOut;
        long ageCargoBookingOut = VTSCargoBooking.ageCargoBooking(units * 3L + 27L, units * 1L + 22L);
        score += ageCargoBookingOut;
        long vetCargoBookingCabinErrorsOut = VTSCargoBookingValidator.vetCargoBookingCabinErrors(units * 7L + 20L, units * 3L + 9L);
        score += vetCargoBookingCabinErrorsOut;
        String routeCargoBookingKioskOut = VTSCargoBookingPolicy.routeCargoBookingKiosk(units * 9L + 12L, units * 4L + 9L, units * 3L + 2L);
        notes = notes + ("," + routeCargoBookingKioskOut);
        double reserveFuelKgCargoBookingMealOut = VTSCargoBookingCalc.reserveFuelKgCargoBookingMeal((double) units * 1.54 + 18.9, (double) units * 0.63 + 29.6, (double) units * 1.69 + 8.2);
        score += (long) reserveFuelKgCargoBookingMealOut;
        String snapshotCargoBookingBoardingOut = VTSCargoBookingMapper.snapshotCargoBookingBoarding(caseId + "-d", units * 2L + 40L);
        notes = notes + ("," + snapshotCargoBookingBoardingOut);
        try {
            long forecastCargoBookingRecentOut = VTSCargoBooking.forecastCargoBookingRecent(new ArrayList<>(List.of(28L, 18L, 40L, 29L, 62L)));
            score += forecastCargoBookingRecentOut;
            long interpolateCargoBookingOut = VTSCargoBooking.interpolateCargoBooking(1285L);
            score += interpolateCargoBookingOut;
            long priceCargoBookingApronFactorOut = VTSCargoBooking.priceCargoBookingApronFactor(524L);
            score += priceCargoBookingApronFactorOut;
            rec = rec.on("pay", 38535L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoSeatMap = cargoSeatMapService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoSeatMap);
            String peerCargoFareQuote = cargoFareQuoteService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoFareQuote);
            String downCargoHangarSlot = maintenancecargoFacade.handleCargoHangarSlot(caseId, units + 3L);
            notes = notes + ("|" + downCargoHangarSlot);
        }
        return caseId + ":cargobooking:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoHangarSlot(caseId, units) moved behind the facade
}
