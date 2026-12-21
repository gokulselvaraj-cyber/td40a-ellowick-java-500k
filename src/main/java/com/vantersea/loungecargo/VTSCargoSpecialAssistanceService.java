package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance workflow service. */
public final class VTSCargoSpecialAssistanceService {
    private final VTSCargoSpecialAssistanceRepository repo;
    private final EventBus bus;
    private final VTSCargoUnaccompaniedMinorService cargoUnaccompaniedMinorService;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoSpecialAssistanceService(VTSCargoSpecialAssistanceRepository repo, EventBus bus, VTSCargoUnaccompaniedMinorService cargoUnaccompaniedMinorService, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoUnaccompaniedMinorService = cargoUnaccompaniedMinorService;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoSpecialAssistance workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoSpecialAssistance rec = VTSCargoSpecialAssistance.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long penaltyCargoSpecialAssistanceDelayOut = VTSCargoSpecialAssistance.penaltyCargoSpecialAssistanceDelay(units * 4L + 2L, units * 7L + 34L);
        score += penaltyCargoSpecialAssistanceDelayOut;
        String classifyCargoSpecialAssistanceRampScoreOut = VTSCargoSpecialAssistancePolicy.classifyCargoSpecialAssistanceRampScore(units * 7L + 14L, units * 2L + 7L, units * 8L + 2L);
        notes = notes + ("," + classifyCargoSpecialAssistanceRampScoreOut);
        double loadFactorPctCargoSpecialAssistanceTowOut = VTSCargoSpecialAssistanceCalc.loadFactorPctCargoSpecialAssistanceTow((double) units * 0.52 + 28.0, (double) units * 1.63 + 21.6);
        score += (long) loadFactorPctCargoSpecialAssistanceTowOut;
        try {
            List<Long> allocateCargoSpecialAssistanceOut = VTSCargoSpecialAssistance.allocateCargoSpecialAssistance(1816L, new ArrayList<>(List.of(52L, 45L, 13L)));
            score += allocateCargoSpecialAssistanceOut.get((int) 0L);
            long delayCargoSpecialAssistanceRetryOut = VTSCargoSpecialAssistance.delayCargoSpecialAssistanceRetry(1070L, 1176L, 1422L);
            score += delayCargoSpecialAssistanceRetryOut;
            long cappedAverageCargoSpecialAssistanceOut = VTSCargoSpecialAssistance.cappedAverageCargoSpecialAssistance(new ArrayList<>(List.of(32L, 57L, 77L, 12L)), new ArrayList<>(List.of(27L, 12L, 73L, 43L, 8L)));
            score += cappedAverageCargoSpecialAssistanceOut;
            long roundedPriceCargoSpecialAssistanceOut = VTSCargoSpecialAssistance.roundedPriceCargoSpecialAssistance(2859L, 2803L, false);
            score += roundedPriceCargoSpecialAssistanceOut;
            boolean vetCargoSpecialAssistanceManifestOut = VTSCargoSpecialAssistanceValidator.vetCargoSpecialAssistanceManifest(58L, 2336L);
            if (vetCargoSpecialAssistanceManifestOut) score += 1L;
            rec = rec.on("assign", 5207L, 18L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoUnaccompaniedMinor = cargoUnaccompaniedMinorService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoUnaccompaniedMinor);
            String downCargoCurrencyRate = revenuecargoFacade.handleCargoCurrencyRate(caseId, units + 5L);
            notes = notes + ("|" + downCargoCurrencyRate);
        }
        return caseId + ":cargospecialassistance:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoCurrencyRate(caseId, units) moved behind the facade
}
