package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon workflow service. */
public final class VTSCargoRevenueCouponService {
    private final VTSCargoRevenueCouponRepository repo;
    private final EventBus bus;
    private final VTSCargoCurrencyRateService cargoCurrencyRateService;
    private final VTSFlightopscharterFacade flightopscharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCargoRevenueCouponService(VTSCargoRevenueCouponRepository repo, EventBus bus, VTSCargoCurrencyRateService cargoCurrencyRateService, VTSFlightopscharterFacade flightopscharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCurrencyRateService = cargoCurrencyRateService;
        this.flightopscharterFacade = flightopscharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoRevenueCoupon workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoRevenueCoupon rec = VTSCargoRevenueCoupon.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCargoRevenueCouponChargeOut = VTSCargoRevenueCoupon.ladderCargoRevenueCouponCharge(units * 7L + 16L, units * 1L + 39L);
        score += ladderCargoRevenueCouponChargeOut;
        List<Long> rationCargoRevenueCouponOut = VTSCargoRevenueCoupon.rationCargoRevenueCoupon(new ArrayList<>(List.of(units * 2L + 25L, units * 2L + 37L, units * 7L + 6L, units * 8L + 24L, units * 6L + 4L)), units * 6L + 22L);
        score += rationCargoRevenueCouponOut.get((int) 0L);
        long pointsLoadingCargoRevenueCouponOut = VTSCargoRevenueCoupon.pointsLoadingCargoRevenueCoupon(units * 4L + 9L, units * 8L + 19L);
        score += pointsLoadingCargoRevenueCouponOut;
        long bucketCargoRevenueCouponOut = VTSCargoRevenueCoupon.bucketCargoRevenueCoupon(units * 1L + 30L, units * 3L + 26L);
        score += bucketCargoRevenueCouponOut;
        long prorateCargoRevenueCouponDaysOut = VTSCargoRevenueCoupon.prorateCargoRevenueCouponDays(units * 4L + 21L, units * 5L + 14L, units * 7L + 11L);
        score += prorateCargoRevenueCouponDaysOut;
        long checkCargoRevenueCouponPalletErrorsOut = VTSCargoRevenueCouponValidator.checkCargoRevenueCouponPalletErrors(units * 1L + 32L, units * 4L + 31L);
        score += checkCargoRevenueCouponPalletErrorsOut;
        String gradeCargoRevenueCouponLoungeScoreOut = VTSCargoRevenueCouponPolicy.gradeCargoRevenueCouponLoungeScore(units * 1L + 33L, units * 8L + 24L, units * 5L + 7L);
        notes = notes + ("," + gradeCargoRevenueCouponLoungeScoreOut);
        double ancillaryShareCargoRevenueCouponBeltOut = VTSCargoRevenueCouponCalc.ancillaryShareCargoRevenueCouponBelt((double) units * 3.11 + 14.8, (double) units * 2.08 + 13.3);
        score += (long) ancillaryShareCargoRevenueCouponBeltOut;
        String exportCargoRevenueCouponStandOut = VTSCargoRevenueCouponMapper.exportCargoRevenueCouponStand((units % 2L) == 0L, units * 1L + 27L);
        notes = notes + ("," + exportCargoRevenueCouponStandOut);
        boolean reactCargoRevenueCouponTaxiAcceptsOut = VTSCargoRevenueCouponHandler.reactCargoRevenueCouponTaxiAccepts(caseId + "-a", units * 3L + 15L, units * 8L + 40L);
        if (reactCargoRevenueCouponTaxiAcceptsOut) score += 1L;
        try {
            List<Long> apportionCargoRevenueCouponLinesOut = VTSCargoRevenueCoupon.apportionCargoRevenueCouponLines(583L, new ArrayList<>(List.of(62L, 47L, 80L)));
            score += apportionCargoRevenueCouponLinesOut.get((int) 0L);
            rec = rec.on("value", 32584L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoCurrencyRate = cargoCurrencyRateService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoCurrencyRate);
            String downCharterRotation = flightopscharterFacade.handleCharterRotation(caseId, units + 4L);
            notes = notes + ("|" + downCharterRotation);
            String downCharterRefundRequest = revenuecharterFacade.handleCharterRefundRequest(caseId, units + 4L);
            notes = notes + ("|" + downCharterRefundRequest);
        }
        return caseId + ":cargorevenuecoupon:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterRotation(caseId, units) moved behind the facade
}
