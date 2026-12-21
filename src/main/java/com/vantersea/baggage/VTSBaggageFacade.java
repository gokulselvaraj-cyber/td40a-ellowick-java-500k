package com.vantersea.baggage;

/** Public entry for the baggage package; other packages call only this class. */
public final class VTSBaggageFacade {
    private final VTSBaggageItemService baggageItemService;
    private final VTSClaimTicketService claimTicketService;
    private final VTSContainerService containerService;
    private final VTSTransferBagService transferBagService;
    private final VTSLostReportService lostReportService;
    private final VTSScreeningScanService screeningScanService;
    private final VTSBaggageAudit audit;

    public VTSBaggageFacade(VTSBaggageItemService baggageItemService, VTSClaimTicketService claimTicketService, VTSContainerService containerService, VTSTransferBagService transferBagService, VTSLostReportService lostReportService, VTSScreeningScanService screeningScanService, VTSBaggageAudit audit) {
        this.baggageItemService = baggageItemService;
        this.claimTicketService = claimTicketService;
        this.containerService = containerService;
        this.transferBagService = transferBagService;
        this.lostReportService = lostReportService;
        this.screeningScanService = screeningScanService;
        this.audit = audit;
    }

    public String handleBaggageItem(String caseId, long units) {
        audit.record(caseId, "handleBaggageItem");
        return baggageItemService.process(caseId, units);
    }

    public String handleClaimTicket(String caseId, long units) {
        audit.record(caseId, "handleClaimTicket");
        return claimTicketService.process(caseId, units);
    }

    public String handleContainer(String caseId, long units) {
        audit.record(caseId, "handleContainer");
        return containerService.process(caseId, units);
    }

    public String handleTransferBag(String caseId, long units) {
        audit.record(caseId, "handleTransferBag");
        return transferBagService.process(caseId, units);
    }

    public String handleLostReport(String caseId, long units) {
        audit.record(caseId, "handleLostReport");
        return lostReportService.process(caseId, units);
    }

    public String handleScreeningScan(String caseId, long units) {
        audit.record(caseId, "handleScreeningScan");
        return screeningScanService.process(caseId, units);
    }
}
