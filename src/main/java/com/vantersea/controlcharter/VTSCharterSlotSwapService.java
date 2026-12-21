package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap workflow service. */
public final class VTSCharterSlotSwapService {
    private final VTSCharterSlotSwapRepository repo;
    private final EventBus bus;
    private final VTSCharterDutyLogService charterDutyLogService;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterSlotSwapService(VTSCharterSlotSwapRepository repo, EventBus bus, VTSCharterDutyLogService charterDutyLogService, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDutyLogService = charterDutyLogService;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterSlotSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterSlotSwap rec = VTSCharterSlotSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countOverCharterSlotSwapOut = VTSCharterSlotSwap.countOverCharterSlotSwap(new ArrayList<>(List.of(units * 9L + 9L, units * 4L + 31L, units * 2L + 38L, units * 9L + 20L, units * 2L + 3L)), units * 9L + 36L);
        score += countOverCharterSlotSwapOut;
        String classifyCharterSlotSwapLoadOut = VTSCharterSlotSwap.classifyCharterSlotSwapLoad((double) units * 2.6 + 25.4, (double) units * 1.39 + 14.7, (double) units * 0.57 + 1.8);
        notes = notes + ("," + classifyCharterSlotSwapLoadOut);
        String checkCharterSlotSwapWeatherNotesOut = VTSCharterSlotSwapValidator.checkCharterSlotSwapWeatherNotes(units * 1L + 13L, units * 7L + 32L);
        notes = notes + ("," + checkCharterSlotSwapWeatherNotesOut);
        try {
            String windowForCharterSlotSwapOut = VTSCharterSlotSwap.windowForCharterSlotSwap(383L, 4L);
            notes = notes + ("," + windowForCharterSlotSwapOut);
            String auditCharterSlotSwapOut = VTSCharterSlotSwap.auditCharterSlotSwap("agent", "ops", 2413L, 1123L);
            notes = notes + ("," + auditCharterSlotSwapOut);
            long respondCharterSlotSwapHoldWeightOut = VTSCharterSlotSwapHandler.respondCharterSlotSwapHoldWeight("unknown", 1881L, 991L);
            score += respondCharterSlotSwapHoldWeightOut;
            rec = rec.on("agree", 30034L, 6L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDutyLog = charterDutyLogService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterDutyLog);
            String downCharterUnaccompaniedMinor = loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units + 4L);
            notes = notes + ("|" + downCharterUnaccompaniedMinor);
        }
        return caseId + ":charterslotswap:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units) moved behind the facade
}
