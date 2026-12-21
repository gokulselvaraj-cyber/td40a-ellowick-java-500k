package com.vantersea.ticketingcargo;

/** Public entry for the ticketingcargo package; other packages call only this class. */
public final class VTSTicketingcargoFacade {
    private final VTSCargoBookingService cargoBookingService;
    private final VTSCargoFareQuoteService cargoFareQuoteService;
    private final VTSCargoETicketService cargoETicketService;
    private final VTSCargoSeatMapService cargoSeatMapService;
    private final VTSCargoAncillarySaleService cargoAncillarySaleService;
    private final VTSCargoGroupContractService cargoGroupContractService;
    private final VTSTicketingcargoAudit audit;

    public VTSTicketingcargoFacade(VTSCargoBookingService cargoBookingService, VTSCargoFareQuoteService cargoFareQuoteService, VTSCargoETicketService cargoETicketService, VTSCargoSeatMapService cargoSeatMapService, VTSCargoAncillarySaleService cargoAncillarySaleService, VTSCargoGroupContractService cargoGroupContractService, VTSTicketingcargoAudit audit) {
        this.cargoBookingService = cargoBookingService;
        this.cargoFareQuoteService = cargoFareQuoteService;
        this.cargoETicketService = cargoETicketService;
        this.cargoSeatMapService = cargoSeatMapService;
        this.cargoAncillarySaleService = cargoAncillarySaleService;
        this.cargoGroupContractService = cargoGroupContractService;
        this.audit = audit;
    }

    public String handleCargoBooking(String caseId, long units) {
        audit.record(caseId, "handleCargoBooking");
        return cargoBookingService.process(caseId, units);
    }

    public String handleCargoFareQuote(String caseId, long units) {
        audit.record(caseId, "handleCargoFareQuote");
        return cargoFareQuoteService.process(caseId, units);
    }

    public String handleCargoETicket(String caseId, long units) {
        audit.record(caseId, "handleCargoETicket");
        return cargoETicketService.process(caseId, units);
    }

    public String handleCargoSeatMap(String caseId, long units) {
        audit.record(caseId, "handleCargoSeatMap");
        return cargoSeatMapService.process(caseId, units);
    }

    public String handleCargoAncillarySale(String caseId, long units) {
        audit.record(caseId, "handleCargoAncillarySale");
        return cargoAncillarySaleService.process(caseId, units);
    }

    public String handleCargoGroupContract(String caseId, long units) {
        audit.record(caseId, "handleCargoGroupContract");
        return cargoGroupContractService.process(caseId, units);
    }
}
