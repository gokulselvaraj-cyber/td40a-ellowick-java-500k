package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot workflow service. */
public final class VTSCargoHangarSlotService {
    private final VTSCargoHangarSlotRepository repo;
    private final EventBus bus;
    private final VTSControlcargoFacade controlcargoFacade;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoHangarSlotService(VTSCargoHangarSlotRepository repo, EventBus bus, VTSControlcargoFacade controlcargoFacade, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.controlcargoFacade = controlcargoFacade;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoHangarSlot workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoHangarSlot rec = VTSCargoHangarSlot.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCargoHangarSlotOut = VTSCargoHangarSlot.roundedPriceCargoHangarSlot(units * 9L + 16L, units * 3L + 19L, (units % 2L) == 0L);
        score += roundedPriceCargoHangarSlotOut;
        String decideCargoHangarSlotBeltScoreOut = VTSCargoHangarSlotPolicy.decideCargoHangarSlotBeltScore(units * 9L + 7L, units * 6L + 38L, units * 9L + 1L);
        notes = notes + ("," + decideCargoHangarSlotBeltScoreOut);
        double deiceFluidLitresCargoHangarSlotUpgradeOut = VTSCargoHangarSlotCalc.deiceFluidLitresCargoHangarSlotUpgrade((double) units * 1.37 + 16.4, (double) units * 2.42 + 8.7, (double) units * 3.75 + 25.1);
        score += (long) deiceFluidLitresCargoHangarSlotUpgradeOut;
        try {
            String settledStateCargoHangarSlotOut = VTSCargoHangarSlot.settledStateCargoHangarSlot(new ArrayList<>(List.of(25L, 90L, 46L, 11L, 51L)));
            notes = notes + ("," + settledStateCargoHangarSlotOut);
            long cappedAverageCargoHangarSlotOut = VTSCargoHangarSlot.cappedAverageCargoHangarSlot(new ArrayList<>(List.of(71L, 42L, 73L, 36L)), new ArrayList<>(List.of(28L, 72L, 58L, 42L, 79L)));
            score += cappedAverageCargoHangarSlotOut;
            long smoothCargoHangarSlotDemandOut = VTSCargoHangarSlot.smoothCargoHangarSlotDemand(new ArrayList<>(List.of(31L, 16L, 87L, 79L, 5L)));
            score += smoothCargoHangarSlotDemandOut;
            long respondCargoHangarSlotFuelAmountOut = VTSCargoHangarSlotHandler.respondCargoHangarSlotFuelAmount("allot", 465L, 1010L);
            score += respondCargoHangarSlotFuelAmountOut;
            rec = rec.on("allot", 38793L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_PACKAGE_CLOSED, caseId + ":" + score);
        if (units < 22L) {
            String downCargoDiversionCase = controlcargoFacade.handleCargoDiversionCase(caseId, units + 5L);
            notes = notes + ("|" + downCargoDiversionCase);
            String downCargoDeniedBoarding = loungecargoFacade.handleCargoDeniedBoarding(caseId, units + 4L);
            notes = notes + ("|" + downCargoDeniedBoarding);
        }
        return caseId + ":cargohangarslot:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoDiversionCase(caseId, units) moved behind the facade
}
