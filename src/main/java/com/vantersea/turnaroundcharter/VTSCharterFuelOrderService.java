package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder workflow service. */
public final class VTSCharterFuelOrderService {
    private final VTSCharterFuelOrderRepository repo;
    private final EventBus bus;
    private final VTSCharterPushbackRequestService charterPushbackRequestService;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterFuelOrderService(VTSCharterFuelOrderRepository repo, EventBus bus, VTSCharterPushbackRequestService charterPushbackRequestService, VTSLoyaltycharterFacade loyaltycharterFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterPushbackRequestService = charterPushbackRequestService;
        this.loyaltycharterFacade = loyaltycharterFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterFuelOrder workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterFuelOrder rec = VTSCharterFuelOrder.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String calendarCharterFuelOrderOut = VTSCharterFuelOrder.calendarCharterFuelOrder(units * 9L + 30L, units * 2L + 1L);
        notes = notes + ("," + calendarCharterFuelOrderOut);
        double ancillaryShareCharterFuelOrderCrewRerouteOut = VTSCharterFuelOrderCalc.ancillaryShareCharterFuelOrderCrewReroute((double) units * 2.96 + 15.2, (double) units * 3.41 + 7.3);
        score += (long) ancillaryShareCharterFuelOrderCrewRerouteOut;
        String digestCharterFuelOrderHoldOut = VTSCharterFuelOrderMapper.digestCharterFuelOrderHold(caseId + "-d", units * 3L + 3L);
        notes = notes + ("," + digestCharterFuelOrderHoldOut);
        try {
            long forecastCharterFuelOrderRecentOut = VTSCharterFuelOrder.forecastCharterFuelOrderRecent(new ArrayList<>(List.of(63L, 43L, 11L)));
            score += forecastCharterFuelOrderRecentOut;
            String hysteresisCharterFuelOrderOut = VTSCharterFuelOrder.hysteresisCharterFuelOrder(439L, "batch");
            notes = notes + ("," + hysteresisCharterFuelOrderOut);
            List<Long> rationCharterFuelOrderOut = VTSCharterFuelOrder.rationCharterFuelOrder(new ArrayList<>(List.of(82L, 64L, 24L, 35L)), 2890L);
            score += rationCharterFuelOrderOut.get((int) 0L);
            rec = rec.on("dispatch", 33646L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterPushbackRequest = charterPushbackRequestService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterPushbackRequest);
            String downCharterPartnerCredit = loyaltycharterFacade.handleCharterPartnerCredit(caseId, units + 9L);
            notes = notes + ("|" + downCharterPartnerCredit);
            String downCharterDutyLog = controlcharterFacade.handleCharterDutyLog(caseId, units + 7L);
            notes = notes + ("|" + downCharterDutyLog);
        }
        return caseId + ":charterfuelorder:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterPartnerCredit(caseId, units) moved behind the facade
}
