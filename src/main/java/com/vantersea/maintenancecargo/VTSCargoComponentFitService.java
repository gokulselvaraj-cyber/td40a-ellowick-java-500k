package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit workflow service. */
public final class VTSCargoComponentFitService {
    private final VTSCargoComponentFitRepository repo;
    private final EventBus bus;
    private final VTSCargoEngineRunService cargoEngineRunService;
    private final VTSControlcargoFacade controlcargoFacade;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoComponentFitService(VTSCargoComponentFitRepository repo, EventBus bus, VTSCargoEngineRunService cargoEngineRunService, VTSControlcargoFacade controlcargoFacade, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoEngineRunService = cargoEngineRunService;
        this.controlcargoFacade = controlcargoFacade;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoComponentFit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoComponentFit rec = VTSCargoComponentFit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String trailCargoComponentFitOut = VTSCargoComponentFit.trailCargoComponentFit(caseId + "-c", caseId + "-a", units * 3L + 18L, units * 1L + 18L);
        notes = notes + ("," + trailCargoComponentFitOut);
        String hysteresisCargoComponentFitOut = VTSCargoComponentFit.hysteresisCargoComponentFit(units * 8L + 17L, caseId + "-d");
        notes = notes + ("," + hysteresisCargoComponentFitOut);
        double yieldPerMileCargoComponentFitApronOut = VTSCargoComponentFitCalc.yieldPerMileCargoComponentFitApron((double) units * 2.09 + 8.0, (double) units * 2.6 + 29.0);
        score += (long) yieldPerMileCargoComponentFitApronOut;
        String labelCargoComponentFitApronOut = VTSCargoComponentFitMapper.labelCargoComponentFitApron(units * 7L + 26L, caseId + "-d");
        notes = notes + ("," + labelCargoComponentFitApronOut);
        try {
            long trendCargoComponentFitOutlookOut = VTSCargoComponentFit.trendCargoComponentFitOutlook(new ArrayList<>(List.of(48L, 40L, 11L, 15L, 25L)), 447L);
            score += trendCargoComponentFitOutlookOut;
            long compoundCargoComponentFitPenaltyOut = VTSCargoComponentFit.compoundCargoComponentFitPenalty(1408L, 1074L);
            score += compoundCargoComponentFitPenaltyOut;
            long luhnCargoComponentFitReferenceOut = VTSCargoComponentFit.luhnCargoComponentFitReference(1239L);
            score += luhnCargoComponentFitReferenceOut;
            String windowForCargoComponentFitOut = VTSCargoComponentFit.windowForCargoComponentFit(411L, 3L);
            notes = notes + ("," + windowForCargoComponentFitOut);
            boolean inspectCargoComponentFitCouponOkOut = VTSCargoComponentFitValidator.inspectCargoComponentFitCouponOk(281L, 2737L);
            if (inspectCargoComponentFitCouponOkOut) score += 1L;
            String rateCargoComponentFitPalletTreeOut = VTSCargoComponentFitPolicy.rateCargoComponentFitPalletTree(1955L, 347L, 395L);
            notes = notes + ("," + rateCargoComponentFitPalletTreeOut);
            String handleCargoComponentFitDispatchStrictOut = VTSCargoComponentFitHandler.handleCargoComponentFitDispatchStrict("cargo", 1773L, 31L);
            notes = notes + ("," + handleCargoComponentFitDispatchStrictOut);
            rec = rec.on("remove", 23630L, 28L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoEngineRun = cargoEngineRunService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoEngineRun);
            String downCargoFlightPlan = controlcargoFacade.handleCargoFlightPlan(caseId, units + 1L);
            notes = notes + ("|" + downCargoFlightPlan);
            String downCargoCurrencyRate = revenuecargoFacade.handleCargoCurrencyRate(caseId, units + 7L);
            notes = notes + ("|" + downCargoCurrencyRate);
        }
        return caseId + ":cargocomponentfit:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoFlightPlan(caseId, units) moved behind the facade
}
