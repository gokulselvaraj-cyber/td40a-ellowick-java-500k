package com.vantersea.ticketingcharter;

/** Public entry for the ticketingcharter package; other packages call only this class. */
public final class VTSTicketingcharterFacade {
    private final VTSCharterBookingService charterBookingService;
    private final VTSCharterFareQuoteService charterFareQuoteService;
    private final VTSCharterETicketService charterETicketService;
    private final VTSCharterSeatMapService charterSeatMapService;
    private final VTSCharterAncillarySaleService charterAncillarySaleService;
    private final VTSCharterGroupContractService charterGroupContractService;
    private final VTSTicketingcharterAudit audit;

    public VTSTicketingcharterFacade(VTSCharterBookingService charterBookingService, VTSCharterFareQuoteService charterFareQuoteService, VTSCharterETicketService charterETicketService, VTSCharterSeatMapService charterSeatMapService, VTSCharterAncillarySaleService charterAncillarySaleService, VTSCharterGroupContractService charterGroupContractService, VTSTicketingcharterAudit audit) {
        this.charterBookingService = charterBookingService;
        this.charterFareQuoteService = charterFareQuoteService;
        this.charterETicketService = charterETicketService;
        this.charterSeatMapService = charterSeatMapService;
        this.charterAncillarySaleService = charterAncillarySaleService;
        this.charterGroupContractService = charterGroupContractService;
        this.audit = audit;
    }

    public String handleCharterBooking(String caseId, long units) {
        audit.record(caseId, "handleCharterBooking");
        return charterBookingService.process(caseId, units);
    }

    public String handleCharterFareQuote(String caseId, long units) {
        audit.record(caseId, "handleCharterFareQuote");
        return charterFareQuoteService.process(caseId, units);
    }

    public String handleCharterETicket(String caseId, long units) {
        audit.record(caseId, "handleCharterETicket");
        return charterETicketService.process(caseId, units);
    }

    public String handleCharterSeatMap(String caseId, long units) {
        audit.record(caseId, "handleCharterSeatMap");
        return charterSeatMapService.process(caseId, units);
    }

    public String handleCharterAncillarySale(String caseId, long units) {
        audit.record(caseId, "handleCharterAncillarySale");
        return charterAncillarySaleService.process(caseId, units);
    }

    public String handleCharterGroupContract(String caseId, long units) {
        audit.record(caseId, "handleCharterGroupContract");
        return charterGroupContractService.process(caseId, units);
    }
}
