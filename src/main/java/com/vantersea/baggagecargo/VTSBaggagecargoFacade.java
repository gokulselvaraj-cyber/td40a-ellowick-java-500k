package com.vantersea.baggagecargo;

/** Public entry for the baggagecargo package; other packages call only this class. */
public final class VTSBaggagecargoFacade {
    private final VTSCargoBaggageItemService cargoBaggageItemService;
    private final VTSCargoClaimTicketService cargoClaimTicketService;
    private final VTSCargoContainerService cargoContainerService;
    private final VTSCargoTransferBagService cargoTransferBagService;
    private final VTSCargoLostReportService cargoLostReportService;
    private final VTSCargoScreeningScanService cargoScreeningScanService;
    private final VTSBaggagecargoAudit audit;

    public VTSBaggagecargoFacade(VTSCargoBaggageItemService cargoBaggageItemService, VTSCargoClaimTicketService cargoClaimTicketService, VTSCargoContainerService cargoContainerService, VTSCargoTransferBagService cargoTransferBagService, VTSCargoLostReportService cargoLostReportService, VTSCargoScreeningScanService cargoScreeningScanService, VTSBaggagecargoAudit audit) {
        this.cargoBaggageItemService = cargoBaggageItemService;
        this.cargoClaimTicketService = cargoClaimTicketService;
        this.cargoContainerService = cargoContainerService;
        this.cargoTransferBagService = cargoTransferBagService;
        this.cargoLostReportService = cargoLostReportService;
        this.cargoScreeningScanService = cargoScreeningScanService;
        this.audit = audit;
    }

    public String handleCargoBaggageItem(String caseId, long units) {
        audit.record(caseId, "handleCargoBaggageItem");
        return cargoBaggageItemService.process(caseId, units);
    }

    public String handleCargoClaimTicket(String caseId, long units) {
        audit.record(caseId, "handleCargoClaimTicket");
        return cargoClaimTicketService.process(caseId, units);
    }

    public String handleCargoContainer(String caseId, long units) {
        audit.record(caseId, "handleCargoContainer");
        return cargoContainerService.process(caseId, units);
    }

    public String handleCargoTransferBag(String caseId, long units) {
        audit.record(caseId, "handleCargoTransferBag");
        return cargoTransferBagService.process(caseId, units);
    }

    public String handleCargoLostReport(String caseId, long units) {
        audit.record(caseId, "handleCargoLostReport");
        return cargoLostReportService.process(caseId, units);
    }

    public String handleCargoScreeningScan(String caseId, long units) {
        audit.record(caseId, "handleCargoScreeningScan");
        return cargoScreeningScanService.process(caseId, units);
    }
}
