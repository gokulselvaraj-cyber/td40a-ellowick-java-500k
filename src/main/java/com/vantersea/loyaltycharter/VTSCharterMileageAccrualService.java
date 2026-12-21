package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual workflow service. */
public final class VTSCharterMileageAccrualService {
    private final VTSCharterMileageAccrualRepository repo;
    private final EventBus bus;
    private final VTSCharterTierReviewService charterTierReviewService;
    private final VTSTicketingcharterFacade ticketingcharterFacade;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterMileageAccrualService(VTSCharterMileageAccrualRepository repo, EventBus bus, VTSCharterTierReviewService charterTierReviewService, VTSTicketingcharterFacade ticketingcharterFacade, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterTierReviewService = charterTierReviewService;
        this.ticketingcharterFacade = ticketingcharterFacade;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterMileageAccrual workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterMileageAccrual rec = VTSCharterMileageAccrual.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bestOfferCharterMileageAccrualOut = VTSCharterMileageAccrual.bestOfferCharterMileageAccrual(units * 4L + 29L, units * 4L + 10L, (units % 2L) == 0L);
        score += bestOfferCharterMileageAccrualOut;
        long grantCharterMileageAccrualWithinOut = VTSCharterMileageAccrual.grantCharterMileageAccrualWithin(units * 9L + 31L, units * 3L + 6L, units * 9L + 7L);
        score += grantCharterMileageAccrualWithinOut;
        double delayCompensationCharterMileageAccrualMileageOut = VTSCharterMileageAccrualCalc.delayCompensationCharterMileageAccrualMileage((double) units * 1.01 + 14.4, (double) units * 2.91 + 5.5, (double) units * 2.47 + 2.9, (double) units * 2.71 + 2.7, (double) units * 1.55 + 22.0);
        score += (long) delayCompensationCharterMileageAccrualMileageOut;
        try {
            long trendCharterMileageAccrualOutlookOut = VTSCharterMileageAccrual.trendCharterMileageAccrualOutlook(new ArrayList<>(List.of(24L, 32L, 82L, 67L, 29L)), 184L);
            score += trendCharterMileageAccrualOutlookOut;
            long splitCharterMileageAccrualChargeOut = VTSCharterMileageAccrual.splitCharterMileageAccrualCharge(2250L, 2795L, 365L);
            score += splitCharterMileageAccrualChargeOut;
            long ladderCharterMileageAccrualChargeOut = VTSCharterMileageAccrual.ladderCharterMileageAccrualCharge(1589L, 2287L);
            score += ladderCharterMileageAccrualChargeOut;
            rec = rec.on("post", 37359L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterTierReview = charterTierReviewService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCharterTierReview);
            String downCharterGroupContract = ticketingcharterFacade.handleCharterGroupContract(caseId, units + 9L);
            notes = notes + ("|" + downCharterGroupContract);
            String downCharterComponentFit = maintenancecharterFacade.handleCharterComponentFit(caseId, units + 5L);
            notes = notes + ("|" + downCharterComponentFit);
        }
        return caseId + ":chartermileageaccrual:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterGroupContract(caseId, units) moved behind the facade
}
