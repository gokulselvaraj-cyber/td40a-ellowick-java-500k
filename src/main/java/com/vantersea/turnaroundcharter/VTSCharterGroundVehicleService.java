package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle workflow service. */
public final class VTSCharterGroundVehicleService {
    private final VTSCharterGroundVehicleRepository repo;
    private final EventBus bus;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterGroundVehicleService(VTSCharterGroundVehicleRepository repo, EventBus bus, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterGroundVehicle workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterGroundVehicle rec = VTSCharterGroundVehicle.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighCharterGroundVehicleAgingOut = VTSCharterGroundVehicle.weighCharterGroundVehicleAging(units * 6L + 7L, units * 6L + 17L);
        score += weighCharterGroundVehicleAgingOut;
        long ladderCharterGroundVehicleChargeOut = VTSCharterGroundVehicle.ladderCharterGroundVehicleCharge(units * 8L + 28L, units * 1L + 7L);
        score += ladderCharterGroundVehicleChargeOut;
        long bandIndexCharterGroundVehicleOut = VTSCharterGroundVehicle.bandIndexCharterGroundVehicle(units * 1L + 27L, new ArrayList<>(List.of(units * 7L + 3L, units * 1L + 8L, units * 1L + 11L, units * 2L + 10L)));
        score += bandIndexCharterGroundVehicleOut;
        long interpolateCharterGroundVehicleOut = VTSCharterGroundVehicle.interpolateCharterGroundVehicle(units * 1L + 8L);
        score += interpolateCharterGroundVehicleOut;
        double takeoffMassKgCharterGroundVehiclePalletOut = VTSCharterGroundVehicleCalc.takeoffMassKgCharterGroundVehiclePallet((double) units * 1.85 + 18.5, (double) units * 2.18 + 5.2, (double) units * 2.67 + 14.0, (double) units * 0.59 + 6.2);
        score += (long) takeoffMassKgCharterGroundVehiclePalletOut;
        String digestCharterGroundVehicleLoadOut = VTSCharterGroundVehicleMapper.digestCharterGroundVehicleLoad(units * 4L + 4L, caseId + "-a", units * 3L + 12L);
        notes = notes + ("," + digestCharterGroundVehicleLoadOut);
        try {
            long trimmedAverageCharterGroundVehicleOut = VTSCharterGroundVehicle.trimmedAverageCharterGroundVehicle(new ArrayList<>(List.of(26L, 78L, 69L)), new ArrayList<>(List.of(56L, 9L, 43L, 88L)));
            score += trimmedAverageCharterGroundVehicleOut;
            long headroomCharterGroundVehicleOut = VTSCharterGroundVehicle.headroomCharterGroundVehicle(2205L, 2274L);
            score += headroomCharterGroundVehicleOut;
            boolean checkCharterGroundVehicleDeiceOkOut = VTSCharterGroundVehicleValidator.checkCharterGroundVehicleDeiceOk(173L, 2414L);
            if (checkCharterGroundVehicleDeiceOkOut) score += 1L;
            String rateCharterGroundVehicleFuelLadderOut = VTSCharterGroundVehiclePolicy.rateCharterGroundVehicleFuelLadder(227L, 2211L);
            notes = notes + ("," + rateCharterGroundVehicleFuelLadderOut);
            rec = rec.on("assign", 18477L, 25L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_TURN_COMPLETED, caseId + ":" + score);
        if (units < 22L) {
            String downCharterAwardRedemption = loyaltycharterFacade.handleCharterAwardRedemption(caseId, units + 2L);
            notes = notes + ("|" + downCharterAwardRedemption);
        }
        return caseId + ":chartergroundvehicle:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycharterFacade.handleCharterAwardRedemption(caseId, units) moved behind the facade
}
