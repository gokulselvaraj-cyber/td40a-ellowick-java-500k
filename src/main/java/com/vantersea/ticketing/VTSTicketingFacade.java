package com.vantersea.ticketing;

/** Public entry for the ticketing package; other packages call only this class. */
public final class VTSTicketingFacade {
    private final VTSBookingService bookingService;
    private final VTSFareQuoteService fareQuoteService;
    private final VTSETicketService eTicketService;
    private final VTSSeatMapService seatMapService;
    private final VTSAncillarySaleService ancillarySaleService;
    private final VTSGroupContractService groupContractService;
    private final VTSTicketingAudit audit;

    public VTSTicketingFacade(VTSBookingService bookingService, VTSFareQuoteService fareQuoteService, VTSETicketService eTicketService, VTSSeatMapService seatMapService, VTSAncillarySaleService ancillarySaleService, VTSGroupContractService groupContractService, VTSTicketingAudit audit) {
        this.bookingService = bookingService;
        this.fareQuoteService = fareQuoteService;
        this.eTicketService = eTicketService;
        this.seatMapService = seatMapService;
        this.ancillarySaleService = ancillarySaleService;
        this.groupContractService = groupContractService;
        this.audit = audit;
    }

    public String handleBooking(String caseId, long units) {
        audit.record(caseId, "handleBooking");
        return bookingService.process(caseId, units);
    }

    public String handleFareQuote(String caseId, long units) {
        audit.record(caseId, "handleFareQuote");
        return fareQuoteService.process(caseId, units);
    }

    public String handleETicket(String caseId, long units) {
        audit.record(caseId, "handleETicket");
        return eTicketService.process(caseId, units);
    }

    public String handleSeatMap(String caseId, long units) {
        audit.record(caseId, "handleSeatMap");
        return seatMapService.process(caseId, units);
    }

    public String handleAncillarySale(String caseId, long units) {
        audit.record(caseId, "handleAncillarySale");
        return ancillarySaleService.process(caseId, units);
    }

    public String handleGroupContract(String caseId, long units) {
        audit.record(caseId, "handleGroupContract");
        return groupContractService.process(caseId, units);
    }
}
