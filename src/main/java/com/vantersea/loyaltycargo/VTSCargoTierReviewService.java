package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview workflow service. */
public final class VTSCargoTierReviewService {
    private final VTSCargoTierReviewRepository repo;
    private final EventBus bus;
    private final VTSCargoPartnerCreditService cargoPartnerCreditService;
    private final VTSCargoMemberBenefitService cargoMemberBenefitService;
    private final VTSTicketingcargoFacade ticketingcargoFacade;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCargoTierReviewService(VTSCargoTierReviewRepository repo, EventBus bus, VTSCargoPartnerCreditService cargoPartnerCreditService, VTSCargoMemberBenefitService cargoMemberBenefitService, VTSTicketingcargoFacade ticketingcargoFacade, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoPartnerCreditService = cargoPartnerCreditService;
        this.cargoMemberBenefitService = cargoMemberBenefitService;
        this.ticketingcargoFacade = ticketingcargoFacade;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoTierReview workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoTierReview rec = VTSCargoTierReview.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String settledStateCargoTierReviewOut = VTSCargoTierReview.settledStateCargoTierReview(new ArrayList<>(List.of(units * 8L + 25L, units * 6L + 19L, units * 7L + 11L)));
        notes = notes + ("," + settledStateCargoTierReviewOut);
        long netDifferenceCargoTierReviewOut = VTSCargoTierReview.netDifferenceCargoTierReview(new ArrayList<>(List.of(units * 4L + 32L, units * 2L + 29L, units * 5L + 20L)), new ArrayList<>(List.of(units * 7L + 8L, units * 6L + 28L, units * 1L + 18L)), units * 9L + 37L);
        score += netDifferenceCargoTierReviewOut;
        try {
            long weighCargoTierReviewPriorityOut = VTSCargoTierReview.weighCargoTierReviewPriority(2481L, 2297L, 359L, true);
            score += weighCargoTierReviewPriorityOut;
            boolean enforceCargoTierReviewLimitOut = VTSCargoTierReview.enforceCargoTierReviewLimit(1.1, 38.8, 2.5);
            if (enforceCargoTierReviewLimitOut) score += 1L;
            long freeUnitCargoTierReviewOut = VTSCargoTierReview.freeUnitCargoTierReview(125L, 1450L);
            score += freeUnitCargoTierReviewOut;
            long priceCargoTierReviewStandRatioOut = VTSCargoTierReview.priceCargoTierReviewStandRatio(1379L);
            score += priceCargoTierReviewStandRatioOut;
            String gradeCargoTierReviewMileageLadderOut = VTSCargoTierReviewPolicy.gradeCargoTierReviewMileageLadder(1193L, 690L);
            notes = notes + ("," + gradeCargoTierReviewMileageLadderOut);
            rec = rec.on("assess", 93L, 24L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoPartnerCredit = cargoPartnerCreditService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoPartnerCredit);
            String peerCargoMemberBenefit = cargoMemberBenefitService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoMemberBenefit);
            String downCargoGroupContract = ticketingcargoFacade.handleCargoGroupContract(caseId, units + 6L);
            notes = notes + ("|" + downCargoGroupContract);
            String downCharterCateringOrder = turnaroundcharterFacade.handleCharterCateringOrder(caseId, units + 8L);
            notes = notes + ("|" + downCharterCateringOrder);
        }
        return caseId + ":cargotierreview:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoGroupContract(caseId, units) moved behind the facade
}
