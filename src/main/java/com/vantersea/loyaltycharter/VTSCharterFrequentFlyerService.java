package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer workflow service. */
public final class VTSCharterFrequentFlyerService {
    private final VTSCharterFrequentFlyerRepository repo;
    private final EventBus bus;
    private final VTSCharterTierReviewService charterTierReviewService;
    private final VTSCharterPartnerCreditService charterPartnerCreditService;
    private final VTSTicketingcharterFacade ticketingcharterFacade;

    public VTSCharterFrequentFlyerService(VTSCharterFrequentFlyerRepository repo, EventBus bus, VTSCharterTierReviewService charterTierReviewService, VTSCharterPartnerCreditService charterPartnerCreditService, VTSTicketingcharterFacade ticketingcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterTierReviewService = charterTierReviewService;
        this.charterPartnerCreditService = charterPartnerCreditService;
        this.ticketingcharterFacade = ticketingcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterFrequentFlyer workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterFrequentFlyer rec = VTSCharterFrequentFlyer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countOverCharterFrequentFlyerOut = VTSCharterFrequentFlyer.countOverCharterFrequentFlyer(new ArrayList<>(List.of(units * 7L + 39L, units * 9L + 26L, units * 7L + 36L, units * 3L + 22L)), units * 8L + 35L);
        score += countOverCharterFrequentFlyerOut;
        long stepsPassedCharterFrequentFlyerOut = VTSCharterFrequentFlyer.stepsPassedCharterFrequentFlyer(units * 3L + 7L, new ArrayList<>(List.of(units * 3L + 39L, units * 1L + 36L, units * 3L + 39L)));
        score += stepsPassedCharterFrequentFlyerOut;
        long weighCharterFrequentFlyerPriorityOut = VTSCharterFrequentFlyer.weighCharterFrequentFlyerPriority(units * 6L + 8L, units * 4L + 36L, units * 9L + 32L, (units % 2L) == 1L);
        score += weighCharterFrequentFlyerPriorityOut;
        long vetCharterFrequentFlyerApronMaskOut = VTSCharterFrequentFlyerValidator.vetCharterFrequentFlyerApronMask(units * 9L + 17L, units * 8L + 27L);
        score += vetCharterFrequentFlyerApronMaskOut;
        double reserveFuelKgCharterFrequentFlyerUpliftOut = VTSCharterFrequentFlyerCalc.reserveFuelKgCharterFrequentFlyerUplift((double) units * 3.91 + 15.0, (double) units * 1.58 + 4.5, (double) units * 1.36 + 11.0);
        score += (long) reserveFuelKgCharterFrequentFlyerUpliftOut;
        String exportCharterFrequentFlyerGateOut = VTSCharterFrequentFlyerMapper.exportCharterFrequentFlyerGate(units * 3L + 16L, caseId + "-b");
        notes = notes + ("," + exportCharterFrequentFlyerGateOut);
        try {
            long unmatchedCharterFrequentFlyerOut = VTSCharterFrequentFlyer.unmatchedCharterFrequentFlyer(new ArrayList<>(List.of(18L, 42L, 78L, 26L, 26L)), new ArrayList<>(List.of(46L, 2L, 14L, 49L)), 50L);
            score += unmatchedCharterFrequentFlyerOut;
            long modularCharterFrequentFlyerKeyOut = VTSCharterFrequentFlyer.modularCharterFrequentFlyerKey(1880L);
            score += modularCharterFrequentFlyerKeyOut;
            String decideCharterFrequentFlyerWeatherTreeOut = VTSCharterFrequentFlyerPolicy.decideCharterFrequentFlyerWeatherTree(2942L, 891L, 832L);
            notes = notes + ("," + decideCharterFrequentFlyerWeatherTreeOut);
            long absorbCharterFrequentFlyerDispatchAmountOut = VTSCharterFrequentFlyerHandler.absorbCharterFrequentFlyerDispatchAmount("close", 542L, 412L);
            score += absorbCharterFrequentFlyerDispatchAmountOut;
            rec = rec.on("upgrade", 15514L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_MEMBER_UPGRADED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterTierReview = charterTierReviewService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterTierReview);
            String peerCharterPartnerCredit = charterPartnerCreditService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCharterPartnerCredit);
            String downCharterFareQuote = ticketingcharterFacade.handleCharterFareQuote(caseId, units + 9L);
            notes = notes + ("|" + downCharterFareQuote);
        }
        return caseId + ":charterfrequentflyer:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterFareQuote(caseId, units) moved behind the facade
}
