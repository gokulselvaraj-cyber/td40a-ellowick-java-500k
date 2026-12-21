package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate workflow service. */
public final class VTSCharterCurrencyRateService {
    private final VTSCharterCurrencyRateRepository repo;
    private final EventBus bus;
    private final VTSCharterYieldTargetService charterYieldTargetService;

    public VTSCharterCurrencyRateService(VTSCharterCurrencyRateRepository repo, EventBus bus, VTSCharterYieldTargetService charterYieldTargetService) {
        this.repo = repo;
        this.bus = bus;
        this.charterYieldTargetService = charterYieldTargetService;
    }

    public String process(String caseId, long units) {
        // CharterCurrencyRate workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCurrencyRate rec = VTSCharterCurrencyRate.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCharterCurrencyRateOut = VTSCharterCurrencyRate.netDifferenceCharterCurrencyRate(new ArrayList<>(List.of(units * 2L + 29L, units * 9L + 3L, units * 6L + 36L, units * 3L + 19L, units * 3L + 14L)), new ArrayList<>(List.of(units * 2L + 33L, units * 8L + 21L, units * 3L + 26L, units * 3L + 1L)), units * 7L + 32L);
        score += netDifferenceCharterCurrencyRateOut;
        long fairShareCharterCurrencyRateOut = VTSCharterCurrencyRate.fairShareCharterCurrencyRate(units * 8L + 36L, units * 7L + 25L);
        score += fairShareCharterCurrencyRateOut;
        String classifyCharterCurrencyRateTaxiMemberOut = VTSCharterCurrencyRatePolicy.classifyCharterCurrencyRateTaxiMember(units * 1L + 34L, units * 8L + 23L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterCurrencyRateTaxiMemberOut);
        double deiceFluidLitresCharterCurrencyRateBeltOut = VTSCharterCurrencyRateCalc.deiceFluidLitresCharterCurrencyRateBelt((double) units * 1.53 + 7.1, (double) units * 1.75 + 1.5, (double) units * 1.73 + 23.1);
        score += (long) deiceFluidLitresCharterCurrencyRateBeltOut;
        String digestCharterCurrencyRateCabinOut = VTSCharterCurrencyRateMapper.digestCharterCurrencyRateCabin(units * 9L + 15L, (double) units * 2.59 + 23.1, caseId + "-a");
        notes = notes + ("," + digestCharterCurrencyRateCabinOut);
        try {
            long headroomCharterCurrencyRateOut = VTSCharterCurrencyRate.headroomCharterCurrencyRate(1083L, 2825L);
            score += headroomCharterCurrencyRateOut;
            long windowCharterCurrencyRateMeanOut = VTSCharterCurrencyRate.windowCharterCurrencyRateMean(new ArrayList<>(List.of(48L, 27L, 71L)), 2250L);
            score += windowCharterCurrencyRateMeanOut;
            long apportionCharterCurrencyRateOut = VTSCharterCurrencyRate.apportionCharterCurrencyRate(1555L, 1183L, 2893L);
            score += apportionCharterCurrencyRateOut;
            long roundedPriceCharterCurrencyRateOut = VTSCharterCurrencyRate.roundedPriceCharterCurrencyRate(1340L, 370L, true);
            score += roundedPriceCharterCurrencyRateOut;
            boolean checkCharterCurrencyRatePushbackOut = VTSCharterCurrencyRateValidator.checkCharterCurrencyRatePushback(95.9, 1749L);
            if (checkCharterCurrencyRatePushbackOut) score += 1L;
            rec = rec.on("activate", 21018L, 10L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterYieldTarget = charterYieldTargetService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterYieldTarget);
        }
        return caseId + ":chartercurrencyrate:" + String.valueOf(score) + notes + "";
    }
    // retired: charterYieldTargetService.process(caseId, units) moved behind the facade
}
