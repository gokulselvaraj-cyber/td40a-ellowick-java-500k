package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption workflow service. */
public final class VTSCargoAwardRedemptionService {
    private final VTSCargoAwardRedemptionRepository repo;
    private final EventBus bus;
    private final VTSCargoPartnerCreditService cargoPartnerCreditService;
    private final VTSCargoTierReviewService cargoTierReviewService;
    private final VTSTicketingcargoFacade ticketingcargoFacade;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSCargoAwardRedemptionService(VTSCargoAwardRedemptionRepository repo, EventBus bus, VTSCargoPartnerCreditService cargoPartnerCreditService, VTSCargoTierReviewService cargoTierReviewService, VTSTicketingcargoFacade ticketingcargoFacade, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoPartnerCreditService = cargoPartnerCreditService;
        this.cargoTierReviewService = cargoTierReviewService;
        this.ticketingcargoFacade = ticketingcargoFacade;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoAwardRedemption workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoAwardRedemption rec = VTSCargoAwardRedemption.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCargoAwardRedemptionOut = VTSCargoAwardRedemption.roundedPriceCargoAwardRedemption(units * 7L + 22L, units * 7L + 17L, (units % 2L) == 0L);
        score += roundedPriceCargoAwardRedemptionOut;
        long netDifferenceCargoAwardRedemptionOut = VTSCargoAwardRedemption.netDifferenceCargoAwardRedemption(new ArrayList<>(List.of(units * 8L + 34L, units * 3L + 3L, units * 5L + 30L, units * 9L + 35L, units * 5L + 7L)), new ArrayList<>(List.of(units * 5L + 14L, units * 5L + 3L, units * 4L + 35L)), units * 8L + 37L);
        score += netDifferenceCargoAwardRedemptionOut;
        double takeoffMassKgCargoAwardRedemptionCabinOut = VTSCargoAwardRedemptionCalc.takeoffMassKgCargoAwardRedemptionCabin((double) units * 1.32 + 16.6, (double) units * 0.67 + 15.0, (double) units * 3.28 + 27.9, (double) units * 3.02 + 26.9);
        score += (long) takeoffMassKgCargoAwardRedemptionCabinOut;
        String summaryCargoAwardRedemptionSlottingOut = VTSCargoAwardRedemptionMapper.summaryCargoAwardRedemptionSlotting(units * 9L + 36L, (units % 2L) == 1L);
        notes = notes + ("," + summaryCargoAwardRedemptionSlottingOut);
        boolean reactCargoAwardRedemptionLoadAcceptsOut = VTSCargoAwardRedemptionHandler.reactCargoAwardRedemptionLoadAccepts(caseId + "-d", units * 2L + 35L, units * 1L + 5L);
        if (reactCargoAwardRedemptionLoadAcceptsOut) score += 1L;
        try {
            boolean checkWindowCargoAwardRedemptionOut = VTSCargoAwardRedemption.checkWindowCargoAwardRedemption(1761L, 2025L, 2850L);
            if (checkWindowCargoAwardRedemptionOut) score += 1L;
            boolean enforceCargoAwardRedemptionLimitOut = VTSCargoAwardRedemption.enforceCargoAwardRedemptionLimit(87.1, 4.2, 43.6);
            if (enforceCargoAwardRedemptionLimitOut) score += 1L;
            boolean validateCargoAwardRedemptionConnectOut = VTSCargoAwardRedemptionValidator.validateCargoAwardRedemptionConnect(790L, 1165L);
            if (validateCargoAwardRedemptionConnectOut) score += 1L;
            String judgeCargoAwardRedemptionTurnTreeOut = VTSCargoAwardRedemptionPolicy.judgeCargoAwardRedemptionTurnTree(707L, 1102L, 357L);
            notes = notes + ("," + judgeCargoAwardRedemptionTurnTreeOut);
            rec = rec.on("ticket", 21451L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoPartnerCredit = cargoPartnerCreditService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoPartnerCredit);
            String peerCargoTierReview = cargoTierReviewService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoTierReview);
            String downCargoFareQuote = ticketingcargoFacade.handleCargoFareQuote(caseId, units + 7L);
            notes = notes + ("|" + downCargoFareQuote);
            String downCargoDefectReport = maintenancecargoFacade.handleCargoDefectReport(caseId, units + 8L);
            notes = notes + ("|" + downCargoDefectReport);
        }
        return caseId + ":cargoawardredemption:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoFareQuote(caseId, units) moved behind the facade
}
