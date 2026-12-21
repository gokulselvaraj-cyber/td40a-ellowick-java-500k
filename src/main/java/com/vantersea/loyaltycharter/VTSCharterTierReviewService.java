package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview workflow service. */
public final class VTSCharterTierReviewService {
    private final VTSCharterTierReviewRepository repo;
    private final EventBus bus;
    private final VTSCharterPartnerCreditService charterPartnerCreditService;
    private final VTSCharterMemberBenefitService charterMemberBenefitService;
    private final VTSTicketingcharterFacade ticketingcharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterTierReviewService(VTSCharterTierReviewRepository repo, EventBus bus, VTSCharterPartnerCreditService charterPartnerCreditService, VTSCharterMemberBenefitService charterMemberBenefitService, VTSTicketingcharterFacade ticketingcharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterPartnerCreditService = charterPartnerCreditService;
        this.charterMemberBenefitService = charterMemberBenefitService;
        this.ticketingcharterFacade = ticketingcharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterTierReview workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterTierReview rec = VTSCharterTierReview.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long luhnCharterTierReviewReferenceOut = VTSCharterTierReview.luhnCharterTierReviewReference(units * 4L + 2L);
        score += luhnCharterTierReviewReferenceOut;
        long bucketCharterTierReviewOut = VTSCharterTierReview.bucketCharterTierReview(units * 8L + 10L, units * 9L + 21L);
        score += bucketCharterTierReviewOut;
        double bagExcessFeeCharterTierReviewDispatchOut = VTSCharterTierReviewCalc.bagExcessFeeCharterTierReviewDispatch((double) units * 2.27 + 19.0, (double) units * 3.37 + 28.9, (double) units * 2.21 + 25.4, (double) units * 1.02 + 15.5);
        score += (long) bagExcessFeeCharterTierReviewDispatchOut;
        String snapshotCharterTierReviewTowOut = VTSCharterTierReviewMapper.snapshotCharterTierReviewTow(units * 8L + 31L, units * 9L + 6L);
        notes = notes + ("," + snapshotCharterTierReviewTowOut);
        boolean absorbCharterTierReviewPushbackAcceptsOut = VTSCharterTierReviewHandler.absorbCharterTierReviewPushbackAccepts(caseId + "-b", units * 6L + 27L, units * 7L + 31L);
        if (absorbCharterTierReviewPushbackAcceptsOut) score += 1L;
        try {
            long fairShareCharterTierReviewOut = VTSCharterTierReview.fairShareCharterTierReview(827L, 1244L);
            score += fairShareCharterTierReviewOut;
            long locateCharterTierReviewTwinOut = VTSCharterTierReview.locateCharterTierReviewTwin(new ArrayList<>(List.of(74L, 7L, 45L, 66L)), 93L, 828L);
            score += locateCharterTierReviewTwinOut;
            boolean checkWindowCharterTierReviewOut = VTSCharterTierReview.checkWindowCharterTierReview(855L, 1104L, 2968L);
            if (checkWindowCharterTierReviewOut) score += 1L;
            long parityCharterTierReviewOut = VTSCharterTierReview.parityCharterTierReview(990L);
            score += parityCharterTierReviewOut;
            boolean validateCharterTierReviewKioskOkOut = VTSCharterTierReviewValidator.validateCharterTierReviewKioskOk(756L, 201L);
            if (validateCharterTierReviewKioskOkOut) score += 1L;
            rec = rec.on("assess", 89L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterPartnerCredit = charterPartnerCreditService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterPartnerCredit);
            String peerCharterMemberBenefit = charterMemberBenefitService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCharterMemberBenefit);
            String downCharterSeatMap = ticketingcharterFacade.handleCharterSeatMap(caseId, units + 4L);
            notes = notes + ("|" + downCharterSeatMap);
            String downCharterYieldTarget = revenuecharterFacade.handleCharterYieldTarget(caseId, units + 8L);
            notes = notes + ("|" + downCharterYieldTarget);
        }
        return caseId + ":chartertierreview:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterSeatMap(caseId, units) moved behind the facade
}
