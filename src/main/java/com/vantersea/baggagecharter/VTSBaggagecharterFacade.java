package com.vantersea.baggagecharter;

/** Public entry for the baggagecharter package; other packages call only this class. */
public final class VTSBaggagecharterFacade {
    private final VTSCharterBaggageItemService charterBaggageItemService;
    private final VTSCharterClaimTicketService charterClaimTicketService;
    private final VTSCharterContainerService charterContainerService;
    private final VTSCharterTransferBagService charterTransferBagService;
    private final VTSCharterLostReportService charterLostReportService;
    private final VTSCharterScreeningScanService charterScreeningScanService;
    private final VTSBaggagecharterAudit audit;

    public VTSBaggagecharterFacade(VTSCharterBaggageItemService charterBaggageItemService, VTSCharterClaimTicketService charterClaimTicketService, VTSCharterContainerService charterContainerService, VTSCharterTransferBagService charterTransferBagService, VTSCharterLostReportService charterLostReportService, VTSCharterScreeningScanService charterScreeningScanService, VTSBaggagecharterAudit audit) {
        this.charterBaggageItemService = charterBaggageItemService;
        this.charterClaimTicketService = charterClaimTicketService;
        this.charterContainerService = charterContainerService;
        this.charterTransferBagService = charterTransferBagService;
        this.charterLostReportService = charterLostReportService;
        this.charterScreeningScanService = charterScreeningScanService;
        this.audit = audit;
    }

    public String handleCharterBaggageItem(String caseId, long units) {
        audit.record(caseId, "handleCharterBaggageItem");
        return charterBaggageItemService.process(caseId, units);
    }

    public String handleCharterClaimTicket(String caseId, long units) {
        audit.record(caseId, "handleCharterClaimTicket");
        return charterClaimTicketService.process(caseId, units);
    }

    public String handleCharterContainer(String caseId, long units) {
        audit.record(caseId, "handleCharterContainer");
        return charterContainerService.process(caseId, units);
    }

    public String handleCharterTransferBag(String caseId, long units) {
        audit.record(caseId, "handleCharterTransferBag");
        return charterTransferBagService.process(caseId, units);
    }

    public String handleCharterLostReport(String caseId, long units) {
        audit.record(caseId, "handleCharterLostReport");
        return charterLostReportService.process(caseId, units);
    }

    public String handleCharterScreeningScan(String caseId, long units) {
        audit.record(caseId, "handleCharterScreeningScan");
        return charterScreeningScanService.process(caseId, units);
    }
}
