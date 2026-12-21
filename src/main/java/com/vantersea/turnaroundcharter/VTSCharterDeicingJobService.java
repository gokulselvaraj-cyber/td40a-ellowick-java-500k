package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob workflow service. */
public final class VTSCharterDeicingJobService {
    private final VTSCharterDeicingJobRepository repo;
    private final EventBus bus;
    private final VTSCharterPushbackRequestService charterPushbackRequestService;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterDeicingJobService(VTSCharterDeicingJobRepository repo, EventBus bus, VTSCharterPushbackRequestService charterPushbackRequestService, VTSLoyaltycharterFacade loyaltycharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterPushbackRequestService = charterPushbackRequestService;
        this.loyaltycharterFacade = loyaltycharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDeicingJob workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDeicingJob rec = VTSCharterDeicingJob.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCharterDeicingJobOut = VTSCharterDeicingJob.roundedPriceCharterDeicingJob(units * 6L + 29L, units * 9L + 13L, (units % 2L) == 0L);
        score += roundedPriceCharterDeicingJobOut;
        long interpolateCharterDeicingJobOut = VTSCharterDeicingJob.interpolateCharterDeicingJob(units * 4L + 2L);
        score += interpolateCharterDeicingJobOut;
        String classifyCharterDeicingJobLoadOut = VTSCharterDeicingJob.classifyCharterDeicingJobLoad((double) units * 3.54 + 19.9, (double) units * 0.79 + 17.5, (double) units * 2.78 + 4.2);
        notes = notes + ("," + classifyCharterDeicingJobLoadOut);
        String exportCharterDeicingJobConnectOut = VTSCharterDeicingJobMapper.exportCharterDeicingJobConnect(units * 1L + 29L, units * 3L + 34L);
        notes = notes + ("," + exportCharterDeicingJobConnectOut);
        String absorbCharterDeicingJobRerouteOut = VTSCharterDeicingJobHandler.absorbCharterDeicingJobReroute(caseId + "-b", units * 4L + 13L);
        notes = notes + ("," + absorbCharterDeicingJobRerouteOut);
        try {
            long windowCharterDeicingJobMeanOut = VTSCharterDeicingJob.windowCharterDeicingJobMean(new ArrayList<>(List.of(58L, 60L, 22L)), 1323L);
            score += windowCharterDeicingJobMeanOut;
            rec = rec.on("spray", 29931L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_FUEL_DISPATCHED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterPushbackRequest = charterPushbackRequestService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterPushbackRequest);
            String downCharterAwardRedemption = loyaltycharterFacade.handleCharterAwardRedemption(caseId, units + 4L);
            notes = notes + ("|" + downCharterAwardRedemption);
            String downCharterRevenueCoupon = revenuecharterFacade.handleCharterRevenueCoupon(caseId, units + 5L);
            notes = notes + ("|" + downCharterRevenueCoupon);
        }
        return caseId + ":charterdeicingjob:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterAwardRedemption(caseId, units) moved behind the facade
}
