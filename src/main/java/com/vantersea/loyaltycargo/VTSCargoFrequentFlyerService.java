package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer workflow service. */
public final class VTSCargoFrequentFlyerService {
    private final VTSCargoFrequentFlyerRepository repo;
    private final EventBus bus;
    private final VTSCargoPartnerCreditService cargoPartnerCreditService;
    private final VTSTicketingcargoFacade ticketingcargoFacade;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoFrequentFlyerService(VTSCargoFrequentFlyerRepository repo, EventBus bus, VTSCargoPartnerCreditService cargoPartnerCreditService, VTSTicketingcargoFacade ticketingcargoFacade, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoPartnerCreditService = cargoPartnerCreditService;
        this.ticketingcargoFacade = ticketingcargoFacade;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoFrequentFlyer workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoFrequentFlyer rec = VTSCargoFrequentFlyer.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long accrueLateCargoFrequentFlyerOut = VTSCargoFrequentFlyer.accrueLateCargoFrequentFlyer(units * 4L + 26L, units * 2L + 29L);
        score += accrueLateCargoFrequentFlyerOut;
        String decideCargoFrequentFlyerTailScoreOut = VTSCargoFrequentFlyerPolicy.decideCargoFrequentFlyerTailScore(units * 6L + 37L, units * 2L + 17L, units * 3L + 23L);
        notes = notes + ("," + decideCargoFrequentFlyerTailScoreOut);
        double delayCompensationCargoFrequentFlyerCabinOut = VTSCargoFrequentFlyerCalc.delayCompensationCargoFrequentFlyerCabin((double) units * 2.74 + 12.3, (double) units * 3.44 + 16.4, (double) units * 1.47 + 6.1, (double) units * 1.16 + 22.8, (double) units * 1.63 + 13.7);
        score += (long) delayCompensationCargoFrequentFlyerCabinOut;
        String summaryCargoFrequentFlyerPalletOut = VTSCargoFrequentFlyerMapper.summaryCargoFrequentFlyerPallet(units * 1L + 24L, caseId + "-c");
        notes = notes + ("," + summaryCargoFrequentFlyerPalletOut);
        long absorbCargoFrequentFlyerGateAmountOut = VTSCargoFrequentFlyerHandler.absorbCargoFrequentFlyerGateAmount(caseId + "-c", units * 6L + 14L, units * 6L + 15L);
        score += absorbCargoFrequentFlyerGateAmountOut;
        try {
            String gaugeCargoFrequentFlyerFillOut = VTSCargoFrequentFlyer.gaugeCargoFrequentFlyerFill(233L, 1972L);
            notes = notes + ("," + gaugeCargoFrequentFlyerFillOut);
            long weighCargoFrequentFlyerPriorityOut = VTSCargoFrequentFlyer.weighCargoFrequentFlyerPriority(2708L, 1955L, 2096L, true);
            score += weighCargoFrequentFlyerPriorityOut;
            long headroomCargoFrequentFlyerOut = VTSCargoFrequentFlyer.headroomCargoFrequentFlyer(2775L, 117L);
            score += headroomCargoFrequentFlyerOut;
            long routeApprovalCargoFrequentFlyerOut = VTSCargoFrequentFlyer.routeApprovalCargoFrequentFlyer(332L, 1488L);
            score += routeApprovalCargoFrequentFlyerOut;
            long checkCargoFrequentFlyerPushbackMaskOut = VTSCargoFrequentFlyerValidator.checkCargoFrequentFlyerPushbackMask(1735L, 1800L);
            score += checkCargoFrequentFlyerPushbackMaskOut;
            rec = rec.on("upgrade", 25L, 3L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoPartnerCredit = cargoPartnerCreditService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoPartnerCredit);
            String downCargoAncillarySale = ticketingcargoFacade.handleCargoAncillarySale(caseId, units + 6L);
            notes = notes + ("|" + downCargoAncillarySale);
            String downCargoRevenueCoupon = revenuecargoFacade.handleCargoRevenueCoupon(caseId, units + 5L);
            notes = notes + ("|" + downCargoRevenueCoupon);
        }
        return caseId + ":cargofrequentflyer:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoAncillarySale(caseId, units) moved behind the facade
}
