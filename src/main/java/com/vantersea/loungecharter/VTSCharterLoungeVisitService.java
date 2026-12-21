package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit workflow service. */
public final class VTSCharterLoungeVisitService {
    private final VTSCharterLoungeVisitRepository repo;
    private final EventBus bus;
    private final VTSCharterUnaccompaniedMinorService charterUnaccompaniedMinorService;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterLoungeVisitService(VTSCharterLoungeVisitRepository repo, EventBus bus, VTSCharterUnaccompaniedMinorService charterUnaccompaniedMinorService, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterUnaccompaniedMinorService = charterUnaccompaniedMinorService;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterLoungeVisit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterLoungeVisit rec = VTSCharterLoungeVisit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long tallyCharterLoungeVisitStandWeightOut = VTSCharterLoungeVisit.tallyCharterLoungeVisitStandWeight(units * 2L + 28L);
        score += tallyCharterLoungeVisitStandWeightOut;
        double deiceFluidLitresCharterLoungeVisitUpgradeOut = VTSCharterLoungeVisitCalc.deiceFluidLitresCharterLoungeVisitUpgrade((double) units * 1.39 + 6.8, (double) units * 2.19 + 11.4, (double) units * 0.56 + 11.7);
        score += (long) deiceFluidLitresCharterLoungeVisitUpgradeOut;
        String viewCharterLoungeVisitMileageOut = VTSCharterLoungeVisitMapper.viewCharterLoungeVisitMileage(units * 5L + 26L, units * 2L + 15L);
        notes = notes + ("," + viewCharterLoungeVisitMileageOut);
        try {
            long grantCharterLoungeVisitWithinOut = VTSCharterLoungeVisit.grantCharterLoungeVisitWithin(28L, 1645L, 2677L);
            score += grantCharterLoungeVisitWithinOut;
            long steppedPenaltyCharterLoungeVisitOut = VTSCharterLoungeVisit.steppedPenaltyCharterLoungeVisit(2682L, 2594L);
            score += steppedPenaltyCharterLoungeVisitOut;
            long respondCharterLoungeVisitDispatchAmountOut = VTSCharterLoungeVisitHandler.respondCharterLoungeVisitDispatchAmount("fare", 2948L, 2074L);
            score += respondCharterLoungeVisitDispatchAmountOut;
            rec = rec.on("admit", 29723L, 14L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterUnaccompaniedMinor = charterUnaccompaniedMinorService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterUnaccompaniedMinor);
            String downCharterRevenueCoupon = revenuecharterFacade.handleCharterRevenueCoupon(caseId, units + 3L);
            notes = notes + ("|" + downCharterRevenueCoupon);
        }
        return caseId + ":charterloungevisit:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterRevenueCoupon(caseId, units) moved behind the facade
}
