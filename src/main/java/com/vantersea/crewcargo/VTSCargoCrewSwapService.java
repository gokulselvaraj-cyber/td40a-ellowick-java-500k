package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap workflow service. */
public final class VTSCargoCrewSwapService {
    private final VTSCargoCrewSwapRepository repo;
    private final EventBus bus;
    private final VTSBaggagecargoFacade baggagecargoFacade;

    public VTSCargoCrewSwapService(VTSCargoCrewSwapRepository repo, EventBus bus, VTSBaggagecargoFacade baggagecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.baggagecargoFacade = baggagecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoCrewSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCrewSwap rec = VTSCargoCrewSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long steadyBandCargoCrewSwapOut = VTSCargoCrewSwap.steadyBandCargoCrewSwap(units * 4L + 8L, units * 4L + 22L);
        score += steadyBandCargoCrewSwapOut;
        double delayCompensationCargoCrewSwapConnectOut = VTSCargoCrewSwapCalc.delayCompensationCargoCrewSwapConnect((double) units * 3.03 + 24.5, (double) units * 1.53 + 18.5, (double) units * 3.35 + 14.3, (double) units * 0.64 + 20.8, (double) units * 3.64 + 2.6);
        score += (long) delayCompensationCargoCrewSwapConnectOut;
        String summaryCargoCrewSwapBagOut = VTSCargoCrewSwapMapper.summaryCargoCrewSwapBag(units * 5L + 26L, units * 6L + 7L);
        notes = notes + ("," + summaryCargoCrewSwapBagOut);
        try {
            long bandIndexCargoCrewSwapOut = VTSCargoCrewSwap.bandIndexCargoCrewSwap(340L, new ArrayList<>(List.of(71L, 53L, 48L, 63L)));
            score += bandIndexCargoCrewSwapOut;
            long scoreCargoCrewSwapOut = VTSCargoCrewSwap.scoreCargoCrewSwap(239L, 2065L, 2972L, false);
            score += scoreCargoCrewSwapOut;
            long discountCargoCrewSwapOut = VTSCargoCrewSwap.discountCargoCrewSwap(2365L, 237L, false);
            score += discountCargoCrewSwapOut;
            boolean inspectCargoCrewSwapKioskOkOut = VTSCargoCrewSwapValidator.inspectCargoCrewSwapKioskOk(363L, 643L);
            if (inspectCargoCrewSwapKioskOkOut) score += 1L;
            String routeCargoCrewSwapKioskTreeOut = VTSCargoCrewSwapPolicy.routeCargoCrewSwapKioskTree(1828L, 621L, 560L);
            notes = notes + ("," + routeCargoCrewSwapKioskTreeOut);
            rec = rec.on("accept", 14903L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCargoBaggageItem = baggagecargoFacade.handleCargoBaggageItem(caseId, units + 1L);
            notes = notes + ("|" + downCargoBaggageItem);
        }
        return caseId + ":cargocrewswap:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoBaggageItem(caseId, units) moved behind the facade
}
