package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon workflow service. */
public final class VTSCharterRevenueCouponService {
    private final VTSCharterRevenueCouponRepository repo;
    private final EventBus bus;
    private final VTSCharterCurrencyRateService charterCurrencyRateService;
    private final VTSCharterCommissionStatementService charterCommissionStatementService;

    public VTSCharterRevenueCouponService(VTSCharterRevenueCouponRepository repo, EventBus bus, VTSCharterCurrencyRateService charterCurrencyRateService, VTSCharterCommissionStatementService charterCommissionStatementService) {
        this.repo = repo;
        this.bus = bus;
        this.charterCurrencyRateService = charterCurrencyRateService;
        this.charterCommissionStatementService = charterCommissionStatementService;
    }

    public String process(String caseId, long units) {
        // CharterRevenueCoupon workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterRevenueCoupon rec = VTSCharterRevenueCoupon.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String gaugeCharterRevenueCouponFillOut = VTSCharterRevenueCoupon.gaugeCharterRevenueCouponFill(units * 6L + 24L, units * 7L + 16L);
        notes = notes + ("," + gaugeCharterRevenueCouponFillOut);
        long luhnCharterRevenueCouponReferenceOut = VTSCharterRevenueCoupon.luhnCharterRevenueCouponReference(units * 8L + 2L);
        score += luhnCharterRevenueCouponReferenceOut;
        long penaltyCharterRevenueCouponDelayOut = VTSCharterRevenueCoupon.penaltyCharterRevenueCouponDelay(units * 4L + 3L, units * 1L + 25L);
        score += penaltyCharterRevenueCouponDelayOut;
        String classifyCharterRevenueCouponCrewScoreOut = VTSCharterRevenueCouponPolicy.classifyCharterRevenueCouponCrewScore(units * 6L + 24L, units * 8L + 3L, units * 3L + 28L);
        notes = notes + ("," + classifyCharterRevenueCouponCrewScoreOut);
        double reserveFuelKgCharterRevenueCouponPushbackOut = VTSCharterRevenueCouponCalc.reserveFuelKgCharterRevenueCouponPushback((double) units * 0.67 + 2.8, (double) units * 3.24 + 24.8, (double) units * 3.98 + 14.7);
        score += (long) reserveFuelKgCharterRevenueCouponPushbackOut;
        try {
            List<Long> allocateCharterRevenueCouponOut = VTSCharterRevenueCoupon.allocateCharterRevenueCoupon(765L, new ArrayList<>(List.of(38L, 79L, 30L)));
            score += allocateCharterRevenueCouponOut.get((int) 0L);
            String slotForCharterRevenueCouponOut = VTSCharterRevenueCoupon.slotForCharterRevenueCoupon(649L, 5L);
            notes = notes + ("," + slotForCharterRevenueCouponOut);
            String respondCharterRevenueCouponGalleyOut = VTSCharterRevenueCouponHandler.respondCharterRevenueCouponGalley("belt", 2765L);
            notes = notes + ("," + respondCharterRevenueCouponGalleyOut);
            rec = rec.on("value", 31L, 22L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterCurrencyRate = charterCurrencyRateService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterCurrencyRate);
            String peerCharterCommissionStatement = charterCommissionStatementService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterCommissionStatement);
        }
        return caseId + ":charterrevenuecoupon:" + String.valueOf(score) + notes + "";
    }
    // retired: charterCurrencyRateService.process(caseId, units) moved behind the facade
}
