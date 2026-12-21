package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote workflow service. */
public final class VTSCharterFareQuoteService {
    private final VTSCharterFareQuoteRepository repo;
    private final EventBus bus;
    private final VTSCharterETicketService charterETicketService;
    private final VTSCharterSeatMapService charterSeatMapService;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterFareQuoteService(VTSCharterFareQuoteRepository repo, EventBus bus, VTSCharterETicketService charterETicketService, VTSCharterSeatMapService charterSeatMapService, VTSMaintenancecharterFacade maintenancecharterFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterETicketService = charterETicketService;
        this.charterSeatMapService = charterSeatMapService;
        this.maintenancecharterFacade = maintenancecharterFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterFareQuote workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterFareQuote rec = VTSCharterFareQuote.derive(caseId, units);
        long score = 0L;
        String notes = "";
        List<Long> rationCharterFareQuoteOut = VTSCharterFareQuote.rationCharterFareQuote(new ArrayList<>(List.of(units * 9L + 2L, units * 8L + 5L, units * 6L + 4L)), units * 9L + 23L);
        score += rationCharterFareQuoteOut.get((int) 0L);
        String stateOfServiceCharterFareQuoteOut = VTSCharterFareQuote.stateOfServiceCharterFareQuote(units * 5L + 10L, units * 2L + 31L);
        notes = notes + ("," + stateOfServiceCharterFareQuoteOut);
        long escalateCharterFareQuoteOut = VTSCharterFareQuote.escalateCharterFareQuote(units * 8L + 24L, units * 9L + 2L);
        score += escalateCharterFareQuoteOut;
        long inspectCharterFareQuoteCrewErrorsOut = VTSCharterFareQuoteValidator.inspectCharterFareQuoteCrewErrors(units * 5L + 2L, units * 3L + 19L);
        score += inspectCharterFareQuoteCrewErrorsOut;
        double reserveFuelKgCharterFareQuoteMileageOut = VTSCharterFareQuoteCalc.reserveFuelKgCharterFareQuoteMileage((double) units * 3.7 + 15.3, (double) units * 0.98 + 10.8, (double) units * 2.91 + 15.9);
        score += (long) reserveFuelKgCharterFareQuoteMileageOut;
        try {
            String hysteresisCharterFareQuoteOut = VTSCharterFareQuote.hysteresisCharterFareQuote(709L, "ops");
            notes = notes + ("," + hysteresisCharterFareQuoteOut);
            long quoteCharterFareQuoteCouponFactorOut = VTSCharterFareQuote.quoteCharterFareQuoteCouponFactor(1669L);
            score += quoteCharterFareQuoteCouponFactorOut;
            String decideCharterFareQuoteCouponMemberOut = VTSCharterFareQuotePolicy.decideCharterFareQuoteCouponMember(308L, 63L, true);
            notes = notes + ("," + decideCharterFareQuoteCouponMemberOut);
            boolean receiveCharterFareQuotePushbackAcceptsOut = VTSCharterFareQuoteHandler.receiveCharterFareQuotePushbackAccepts("reprice", 1681L, 2972L);
            if (receiveCharterFareQuotePushbackAcceptsOut) score += 1L;
            rec = rec.on("accept", 17188L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterETicket = charterETicketService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterETicket);
            String peerCharterSeatMap = charterSeatMapService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterSeatMap);
            String downCharterHangarSlot = maintenancecharterFacade.handleCharterHangarSlot(caseId, units + 4L);
            notes = notes + ("|" + downCharterHangarSlot);
            String downCharterWeatherBrief = controlcharterFacade.handleCharterWeatherBrief(caseId, units + 4L);
            notes = notes + ("|" + downCharterWeatherBrief);
        }
        return caseId + ":charterfarequote:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterHangarSlot(caseId, units) moved behind the facade
}
