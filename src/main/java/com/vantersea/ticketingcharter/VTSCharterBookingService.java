package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking workflow service. */
public final class VTSCharterBookingService {
    private final VTSCharterBookingRepository repo;
    private final EventBus bus;
    private final VTSCharterFareQuoteService charterFareQuoteService;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterBookingService(VTSCharterBookingRepository repo, EventBus bus, VTSCharterFareQuoteService charterFareQuoteService, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterFareQuoteService = charterFareQuoteService;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterBooking workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterBooking rec = VTSCharterBooking.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCharterBookingOut = VTSCharterBooking.netDifferenceCharterBooking(new ArrayList<>(List.of(units * 1L + 30L, units * 9L + 30L, units * 3L + 10L)), new ArrayList<>(List.of(units * 9L + 22L, units * 2L + 21L, units * 8L + 14L, units * 9L + 32L, units * 2L + 13L)), units * 7L + 19L);
        score += netDifferenceCharterBookingOut;
        long luhnCharterBookingReferenceOut = VTSCharterBooking.luhnCharterBookingReference(units * 4L + 23L);
        score += luhnCharterBookingReferenceOut;
        long screenCharterBookingSlottingErrorsOut = VTSCharterBookingValidator.screenCharterBookingSlottingErrors(units * 9L + 33L, units * 9L + 3L);
        score += screenCharterBookingSlottingErrorsOut;
        double tripFuelKgCharterBookingBoardingOut = VTSCharterBookingCalc.tripFuelKgCharterBookingBoarding((double) units * 0.61 + 19.8, (double) units * 2.75 + 1.7, (double) units * 0.87 + 21.0, (double) units * 1.26 + 24.6);
        score += (long) tripFuelKgCharterBookingBoardingOut;
        String digestCharterBookingMileageOut = VTSCharterBookingMapper.digestCharterBookingMileage(units * 2L + 37L, caseId + "-d", units * 6L + 4L);
        notes = notes + ("," + digestCharterBookingMileageOut);
        try {
            long routeApprovalCharterBookingOut = VTSCharterBooking.routeApprovalCharterBooking(177L, 786L);
            score += routeApprovalCharterBookingOut;
            List<Long> apportionCharterBookingLinesOut = VTSCharterBooking.apportionCharterBookingLines(873L, new ArrayList<>(List.of(72L, 78L, 63L)));
            score += apportionCharterBookingLinesOut.get((int) 0L);
            String absorbCharterBookingTowStrictOut = VTSCharterBookingHandler.absorbCharterBookingTowStrict("pay", 1676L, 42L);
            notes = notes + ("," + absorbCharterBookingTowStrictOut);
            rec = rec.on("pay", 91L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterFareQuote = charterFareQuoteService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterFareQuote);
            String downCharterHangarSlot = maintenancecharterFacade.handleCharterHangarSlot(caseId, units + 6L);
            notes = notes + ("|" + downCharterHangarSlot);
        }
        return caseId + ":charterbooking:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterHangarSlot(caseId, units) moved behind the facade
}
