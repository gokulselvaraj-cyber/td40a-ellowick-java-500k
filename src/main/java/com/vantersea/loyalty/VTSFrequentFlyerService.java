package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer workflow service. */
public final class VTSFrequentFlyerService {
    private final VTSFrequentFlyerRepository repo;
    private final EventBus bus;
    private final VTSPartnerCreditService partnerCreditService;
    private final VTSTicketingFacade ticketingFacade;

    public VTSFrequentFlyerService(VTSFrequentFlyerRepository repo, EventBus bus, VTSPartnerCreditService partnerCreditService, VTSTicketingFacade ticketingFacade) {
        this.repo = repo;
        this.bus = bus;
        this.partnerCreditService = partnerCreditService;
        this.ticketingFacade = ticketingFacade;
    }

    public String process(String caseId, long units) {
        // FrequentFlyer workflow: derive, validate rules, persist, publish, hand over downstream
        VTSFrequentFlyer rec = VTSFrequentFlyer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long quoteFrequentFlyerSlottingWeightOut = VTSFrequentFlyer.quoteFrequentFlyerSlottingWeight(units * 7L + 5L);
        score += quoteFrequentFlyerSlottingWeightOut;
        String gaugeFrequentFlyerFillOut = VTSFrequentFlyer.gaugeFrequentFlyerFill(units * 2L + 6L, units * 4L + 32L);
        notes = notes + ("," + gaugeFrequentFlyerFillOut);
        long prorateFrequentFlyerDaysOut = VTSFrequentFlyer.prorateFrequentFlyerDays(units * 2L + 1L, units * 7L + 20L, units * 2L + 36L);
        score += prorateFrequentFlyerDaysOut;
        String gradeFrequentFlyerBlockTreeOut = VTSFrequentFlyerPolicy.gradeFrequentFlyerBlockTree(units * 1L + 36L, units * 3L + 37L, units * 3L + 22L);
        notes = notes + ("," + gradeFrequentFlyerBlockTreeOut);
        double delayCompensationFrequentFlyerHangarOut = VTSFrequentFlyerCalc.delayCompensationFrequentFlyerHangar((double) units * 1.9 + 3.8, (double) units * 3.43 + 20.9, (double) units * 1.66 + 6.4, (double) units * 3.92 + 21.8, (double) units * 3.82 + 24.5);
        score += (long) delayCompensationFrequentFlyerHangarOut;
        String summaryFrequentFlyerDeiceOut = VTSFrequentFlyerMapper.summaryFrequentFlyerDeice(units * 3L + 35L, caseId + "-c", units * 1L + 27L);
        notes = notes + ("," + summaryFrequentFlyerDeiceOut);
        String absorbFrequentFlyerBagOut = VTSFrequentFlyerHandler.absorbFrequentFlyerBag(caseId + "-b", units * 5L + 39L);
        notes = notes + ("," + absorbFrequentFlyerBagOut);
        try {
            long penaltyFrequentFlyerDelayOut = VTSFrequentFlyer.penaltyFrequentFlyerDelay(2664L, 513L);
            score += penaltyFrequentFlyerDelayOut;
            long windowFrequentFlyerMeanOut = VTSFrequentFlyer.windowFrequentFlyerMean(new ArrayList<>(List.of(75L, 86L, 53L, 45L)), 758L);
            score += windowFrequentFlyerMeanOut;
            long stepsPassedFrequentFlyerOut = VTSFrequentFlyer.stepsPassedFrequentFlyer(2558L, new ArrayList<>(List.of(45L, 22L, 59L, 86L)));
            score += stepsPassedFrequentFlyerOut;
            rec = rec.on("upgrade", 85L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerPartnerCredit = partnerCreditService.process(caseId, units + 6L);
            notes = notes + ("|" + peerPartnerCredit);
            String downSeatMap = ticketingFacade.handleSeatMap(caseId, units + 1L);
            notes = notes + ("|" + downSeatMap);
        }
        return caseId + ":frequentflyer:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleSeatMap(caseId, units) moved behind the facade
}
