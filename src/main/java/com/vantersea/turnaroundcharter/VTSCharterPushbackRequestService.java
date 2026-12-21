package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest workflow service. */
public final class VTSCharterPushbackRequestService {
    private final VTSCharterPushbackRequestRepository repo;
    private final EventBus bus;
    private final VTSCharterGroundVehicleService charterGroundVehicleService;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterPushbackRequestService(VTSCharterPushbackRequestRepository repo, EventBus bus, VTSCharterGroundVehicleService charterGroundVehicleService, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterGroundVehicleService = charterGroundVehicleService;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterPushbackRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterPushbackRequest rec = VTSCharterPushbackRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long windowCharterPushbackRequestMeanOut = VTSCharterPushbackRequest.windowCharterPushbackRequestMean(new ArrayList<>(List.of(units * 4L + 9L, units * 1L + 21L, units * 7L + 37L)), units * 9L + 40L);
        score += windowCharterPushbackRequestMeanOut;
        long weighCharterPushbackRequestAgingOut = VTSCharterPushbackRequest.weighCharterPushbackRequestAging(units * 1L + 16L, units * 4L + 16L);
        score += weighCharterPushbackRequestAgingOut;
        String judgeCharterPushbackRequestFuelMemberOut = VTSCharterPushbackRequestPolicy.judgeCharterPushbackRequestFuelMember(units * 8L + 10L, units * 3L + 36L, (units % 2L) == 0L);
        notes = notes + ("," + judgeCharterPushbackRequestFuelMemberOut);
        String exportCharterPushbackRequestFuelOut = VTSCharterPushbackRequestMapper.exportCharterPushbackRequestFuel(units * 5L + 32L, (units % 2L) == 0L, units * 4L + 10L);
        notes = notes + ("," + exportCharterPushbackRequestFuelOut);
        String absorbCharterPushbackRequestGalleyOut = VTSCharterPushbackRequestHandler.absorbCharterPushbackRequestGalley(caseId + "-b", units * 3L + 23L);
        notes = notes + ("," + absorbCharterPushbackRequestGalleyOut);
        try {
            long ageCharterPushbackRequestOut = VTSCharterPushbackRequest.ageCharterPushbackRequest(246L, 751L);
            score += ageCharterPushbackRequestOut;
            long decayedCharterPushbackRequestBalanceOut = VTSCharterPushbackRequest.decayedCharterPushbackRequestBalance(1046L, 1869L);
            score += decayedCharterPushbackRequestBalanceOut;
            long bandIndexCharterPushbackRequestOut = VTSCharterPushbackRequest.bandIndexCharterPushbackRequest(187L, new ArrayList<>(List.of(52L, 79L, 28L)));
            score += bandIndexCharterPushbackRequestOut;
            rec = rec.on("approve", 30351L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterGroundVehicle = charterGroundVehicleService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterGroundVehicle);
            String downCharterMemberBenefit = loyaltycharterFacade.handleCharterMemberBenefit(caseId, units + 9L);
            notes = notes + ("|" + downCharterMemberBenefit);
        }
        return caseId + ":charterpushbackrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterMemberBenefit(caseId, units) moved behind the facade
}
