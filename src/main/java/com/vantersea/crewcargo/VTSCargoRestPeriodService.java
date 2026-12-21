package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod workflow service. */
public final class VTSCargoRestPeriodService {
    private final VTSCargoRestPeriodRepository repo;
    private final EventBus bus;
    private final VTSCargoCrewSwapService cargoCrewSwapService;
    private final VTSBaggagecargoFacade baggagecargoFacade;

    public VTSCargoRestPeriodService(VTSCargoRestPeriodRepository repo, EventBus bus, VTSCargoCrewSwapService cargoCrewSwapService, VTSBaggagecargoFacade baggagecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCrewSwapService = cargoCrewSwapService;
        this.baggagecargoFacade = baggagecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoRestPeriod workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoRestPeriod rec = VTSCargoRestPeriod.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long checkDigitCargoRestPeriodOut = VTSCargoRestPeriod.checkDigitCargoRestPeriod(units * 6L + 1L);
        score += checkDigitCargoRestPeriodOut;
        long bestOfferCargoRestPeriodOut = VTSCargoRestPeriod.bestOfferCargoRestPeriod(units * 9L + 8L, units * 7L + 22L, (units % 2L) == 1L);
        score += bestOfferCargoRestPeriodOut;
        String stateOfServiceCargoRestPeriodOut = VTSCargoRestPeriod.stateOfServiceCargoRestPeriod(units * 5L + 5L, units * 7L + 6L);
        notes = notes + ("," + stateOfServiceCargoRestPeriodOut);
        boolean validateCargoRestPeriodStandOkOut = VTSCargoRestPeriodValidator.validateCargoRestPeriodStandOk(units * 2L + 2L, units * 6L + 40L);
        if (validateCargoRestPeriodStandOkOut) score += 1L;
        String snapshotCargoRestPeriodSlotOut = VTSCargoRestPeriodMapper.snapshotCargoRestPeriodSlot(units * 1L + 27L, caseId + "-d");
        notes = notes + ("," + snapshotCargoRestPeriodSlotOut);
        String reactCargoRestPeriodApronOut = VTSCargoRestPeriodHandler.reactCargoRestPeriodApron(caseId + "-a", units * 3L + 26L);
        notes = notes + ("," + reactCargoRestPeriodApronOut);
        try {
            long priceCargoRestPeriodMileageRatioOut = VTSCargoRestPeriod.priceCargoRestPeriodMileageRatio(495L);
            score += priceCargoRestPeriodMileageRatioOut;
            long cappedAverageCargoRestPeriodOut = VTSCargoRestPeriod.cappedAverageCargoRestPeriod(new ArrayList<>(List.of(10L, 30L, 75L, 72L)), new ArrayList<>(List.of(4L, 63L, 55L, 41L)));
            score += cappedAverageCargoRestPeriodOut;
            rec = rec.on("start", 27239L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoCrewSwap = cargoCrewSwapService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoCrewSwap);
            String downCargoBaggageItem = baggagecargoFacade.handleCargoBaggageItem(caseId, units + 8L);
            notes = notes + ("|" + downCargoBaggageItem);
        }
        return caseId + ":cargorestperiod:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoBaggageItem(caseId, units) moved behind the facade
}
