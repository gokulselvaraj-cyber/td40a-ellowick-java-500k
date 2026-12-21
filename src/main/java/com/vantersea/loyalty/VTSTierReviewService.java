package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import java.util.ArrayList;
import java.util.List;

/** TierReview workflow service. */
public final class VTSTierReviewService {
    private final VTSTierReviewRepository repo;
    private final EventBus bus;
    private final VTSMemberBenefitService memberBenefitService;
    private final VTSPartnerCreditService partnerCreditService;
    private final VTSTicketingFacade ticketingFacade;

    public VTSTierReviewService(VTSTierReviewRepository repo, EventBus bus, VTSMemberBenefitService memberBenefitService, VTSPartnerCreditService partnerCreditService, VTSTicketingFacade ticketingFacade) {
        this.repo = repo;
        this.bus = bus;
        this.memberBenefitService = memberBenefitService;
        this.partnerCreditService = partnerCreditService;
        this.ticketingFacade = ticketingFacade;
    }

    public String process(String caseId, long units) {
        // TierReview workflow: derive, validate rules, persist, publish, hand over downstream
        VTSTierReview rec = VTSTierReview.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long stepsPassedTierReviewOut = VTSTierReview.stepsPassedTierReview(units * 5L + 23L, new ArrayList<>(List.of(units * 4L + 20L, units * 8L + 30L, units * 5L + 22L, units * 1L + 18L, units * 5L + 35L)));
        score += stepsPassedTierReviewOut;
        long netDifferenceTierReviewOut = VTSTierReview.netDifferenceTierReview(new ArrayList<>(List.of(units * 5L + 14L, units * 5L + 9L, units * 8L + 36L, units * 7L + 17L, units * 4L + 36L)), new ArrayList<>(List.of(units * 1L + 5L, units * 9L + 22L, units * 3L + 8L, units * 5L + 16L)), units * 2L + 23L);
        score += netDifferenceTierReviewOut;
        String settledStateTierReviewOut = VTSTierReview.settledStateTierReview(new ArrayList<>(List.of(units * 4L + 33L, units * 9L + 39L, units * 8L + 37L)));
        notes = notes + ("," + settledStateTierReviewOut);
        String slotForTierReviewOut = VTSTierReview.slotForTierReview(units * 8L + 29L, units * 1L + 18L);
        notes = notes + ("," + slotForTierReviewOut);
        long vetTierReviewMealMaskOut = VTSTierReviewValidator.vetTierReviewMealMask(units * 2L + 39L, units * 5L + 40L, units * 8L + 17L);
        score += vetTierReviewMealMaskOut;
        String classifyTierReviewFuelScoreOut = VTSTierReviewPolicy.classifyTierReviewFuelScore(units * 4L + 20L, units * 8L + 23L, units * 3L + 1L);
        notes = notes + ("," + classifyTierReviewFuelScoreOut);
        double delayCompensationTierReviewKioskOut = VTSTierReviewCalc.delayCompensationTierReviewKiosk((double) units * 0.85 + 19.9, (double) units * 1.45 + 1.5, (double) units * 0.82 + 18.5, (double) units * 3.82 + 18.2, (double) units * 2.91 + 17.3);
        score += (long) delayCompensationTierReviewKioskOut;
        try {
            rec = rec.on("assess", 18759L, 23L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerMemberBenefit = memberBenefitService.process(caseId, units + 9L);
            notes = notes + ("|" + peerMemberBenefit);
            String peerPartnerCredit = partnerCreditService.process(caseId, units + 9L);
            notes = notes + ("|" + peerPartnerCredit);
            String downSeatMap = ticketingFacade.handleSeatMap(caseId, units + 2L);
            notes = notes + ("|" + downSeatMap);
        }
        return caseId + ":tierreview:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleSeatMap(caseId, units) moved behind the facade
}
