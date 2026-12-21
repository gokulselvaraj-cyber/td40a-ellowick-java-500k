package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption workflow service. */
public final class VTSAwardRedemptionService {
    private final VTSAwardRedemptionRepository repo;
    private final EventBus bus;
    private final VTSTierReviewService tierReviewService;
    private final VTSPartnerCreditService partnerCreditService;
    private final VTSTicketingFacade ticketingFacade;
    private final VTSTicketingcargoFacade ticketingcargoFacade;

    public VTSAwardRedemptionService(VTSAwardRedemptionRepository repo, EventBus bus, VTSTierReviewService tierReviewService, VTSPartnerCreditService partnerCreditService, VTSTicketingFacade ticketingFacade, VTSTicketingcargoFacade ticketingcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.tierReviewService = tierReviewService;
        this.partnerCreditService = partnerCreditService;
        this.ticketingFacade = ticketingFacade;
        this.ticketingcargoFacade = ticketingcargoFacade;
    }

    public String process(String caseId, long units) {
        // AwardRedemption workflow: derive, validate rules, persist, publish, hand over downstream
        VTSAwardRedemption rec = VTSAwardRedemption.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean flagRepeatAwardRedemptionOut = VTSAwardRedemption.flagRepeatAwardRedemption(new ArrayList<>(List.of(units * 7L + 18L, units * 9L + 1L, units * 7L + 11L, units * 7L + 29L)), units * 9L + 16L, units * 7L + 15L);
        if (flagRepeatAwardRedemptionOut) score += 1L;
        long routeApprovalAwardRedemptionOut = VTSAwardRedemption.routeApprovalAwardRedemption(units * 8L + 25L, units * 3L + 10L);
        score += routeApprovalAwardRedemptionOut;
        long checkAwardRedemptionPaxErrorsOut = VTSAwardRedemptionValidator.checkAwardRedemptionPaxErrors(units * 3L + 32L, units * 9L + 28L);
        score += checkAwardRedemptionPaxErrorsOut;
        double tripFuelKgAwardRedemptionUpgradeOut = VTSAwardRedemptionCalc.tripFuelKgAwardRedemptionUpgrade((double) units * 2.17 + 23.0, (double) units * 3.58 + 8.5, (double) units * 1.56 + 27.0, (double) units * 2.75 + 12.9);
        score += (long) tripFuelKgAwardRedemptionUpgradeOut;
        String viewAwardRedemptionPaxOut = VTSAwardRedemptionMapper.viewAwardRedemptionPax(units * 2L + 11L, (units % 2L) == 0L, units * 5L + 24L);
        notes = notes + ("," + viewAwardRedemptionPaxOut);
        try {
            long freeUnitAwardRedemptionOut = VTSAwardRedemption.freeUnitAwardRedemption(1757L, 1549L);
            score += freeUnitAwardRedemptionOut;
            List<Long> spreadAwardRedemptionOut = VTSAwardRedemption.spreadAwardRedemption(1052L, new ArrayList<>(List.of(56L, 50L, 88L, 69L)));
            score += spreadAwardRedemptionOut.get((int) 0L);
            String stampAwardRedemptionOut = VTSAwardRedemption.stampAwardRedemption("ops", "ops", 2925L, 206L);
            notes = notes + ("," + stampAwardRedemptionOut);
            String rateAwardRedemptionDeiceOut = VTSAwardRedemptionPolicy.rateAwardRedemptionDeice(1569L, 658L, 2514L);
            notes = notes + ("," + rateAwardRedemptionDeiceOut);
            boolean receiveAwardRedemptionSlottingAcceptsOut = VTSAwardRedemptionHandler.receiveAwardRedemptionSlottingAccepts("fly", 2343L, 2553L);
            if (receiveAwardRedemptionSlottingAcceptsOut) score += 1L;
            rec = rec.on("ticket", 26L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerTierReview = tierReviewService.process(caseId, units + 9L);
            notes = notes + ("|" + peerTierReview);
            String peerPartnerCredit = partnerCreditService.process(caseId, units + 9L);
            notes = notes + ("|" + peerPartnerCredit);
            String downBooking = ticketingFacade.handleBooking(caseId, units + 9L);
            notes = notes + ("|" + downBooking);
            String downCargoAncillarySale = ticketingcargoFacade.handleCargoAncillarySale(caseId, units + 9L);
            notes = notes + ("|" + downCargoAncillarySale);
        }
        return caseId + ":awardredemption:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleBooking(caseId, units) moved behind the facade
}
