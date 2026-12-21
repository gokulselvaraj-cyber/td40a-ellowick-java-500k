package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck workflow service. */
public final class VTSCargoAirworthinessCheckService {
    private final VTSCargoAirworthinessCheckRepository repo;
    private final EventBus bus;
    private final VTSCargoHangarSlotService cargoHangarSlotService;
    private final VTSControlcargoFacade controlcargoFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCargoAirworthinessCheckService(VTSCargoAirworthinessCheckRepository repo, EventBus bus, VTSCargoHangarSlotService cargoHangarSlotService, VTSControlcargoFacade controlcargoFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoHangarSlotService = cargoHangarSlotService;
        this.controlcargoFacade = controlcargoFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoAirworthinessCheck workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoAirworthinessCheck rec = VTSCargoAirworthinessCheck.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long dominantCargoAirworthinessCheckLineOut = VTSCargoAirworthinessCheck.dominantCargoAirworthinessCheckLine(new ArrayList<>(List.of(units * 3L + 11L, units * 9L + 18L, units * 7L + 8L, units * 8L + 3L)), new ArrayList<>(List.of(units * 4L + 12L, units * 4L + 32L, units * 4L + 22L, units * 9L + 4L)));
        score += dominantCargoAirworthinessCheckLineOut;
        long ladderCargoAirworthinessCheckChargeOut = VTSCargoAirworthinessCheck.ladderCargoAirworthinessCheckCharge(units * 3L + 7L, units * 5L + 39L);
        score += ladderCargoAirworthinessCheckChargeOut;
        boolean flagRepeatCargoAirworthinessCheckOut = VTSCargoAirworthinessCheck.flagRepeatCargoAirworthinessCheck(new ArrayList<>(List.of(units * 8L + 26L, units * 7L + 27L, units * 3L + 38L, units * 9L + 3L, units * 6L + 38L)), units * 4L + 35L, units * 9L + 4L);
        if (flagRepeatCargoAirworthinessCheckOut) score += 1L;
        double turnBufferMinCargoAirworthinessCheckUpliftOut = VTSCargoAirworthinessCheckCalc.turnBufferMinCargoAirworthinessCheckUplift((double) units * 2.52 + 1.4, (double) units * 2.11 + 15.9, (double) units * 1.32 + 5.7, (double) units * 3.05 + 4.6);
        score += (long) turnBufferMinCargoAirworthinessCheckUpliftOut;
        try {
            long interpolateCargoAirworthinessCheckOut = VTSCargoAirworthinessCheck.interpolateCargoAirworthinessCheck(158L);
            score += interpolateCargoAirworthinessCheckOut;
            long unmatchedCargoAirworthinessCheckOut = VTSCargoAirworthinessCheck.unmatchedCargoAirworthinessCheck(new ArrayList<>(List.of(89L, 52L, 2L)), new ArrayList<>(List.of(83L, 61L, 59L, 82L, 17L)), 1382L);
            score += unmatchedCargoAirworthinessCheckOut;
            boolean checkCargoAirworthinessCheckPaxOkOut = VTSCargoAirworthinessCheckValidator.checkCargoAirworthinessCheckPaxOk(1021L, 1335L, "B");
            if (checkCargoAirworthinessCheckPaxOkOut) score += 1L;
            String classifyCargoAirworthinessCheckSlotOut = VTSCargoAirworthinessCheckPolicy.classifyCargoAirworthinessCheckSlot(1243L, 2473L, 625L);
            notes = notes + ("," + classifyCargoAirworthinessCheckSlotOut);
            rec = rec.on("start", 29329L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoHangarSlot = cargoHangarSlotService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoHangarSlot);
            String downCargoDiversionCase = controlcargoFacade.handleCargoDiversionCase(caseId, units + 7L);
            notes = notes + ("|" + downCargoDiversionCase);
            String downCharterCurrencyRate = revenuecharterFacade.handleCharterCurrencyRate(caseId, units + 2L);
            notes = notes + ("|" + downCharterCurrencyRate);
        }
        return caseId + ":cargoairworthinesscheck:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoDiversionCase(caseId, units) moved behind the facade
}
