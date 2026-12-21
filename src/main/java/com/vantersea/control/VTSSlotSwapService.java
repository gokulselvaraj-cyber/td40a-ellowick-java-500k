package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap workflow service. */
public final class VTSSlotSwapService {
    private final VTSSlotSwapRepository repo;
    private final EventBus bus;
    private final VTSDutyLogService dutyLogService;
    private final VTSLoungeFacade loungeFacade;

    public VTSSlotSwapService(VTSSlotSwapRepository repo, EventBus bus, VTSDutyLogService dutyLogService, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.dutyLogService = dutyLogService;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // SlotSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSSlotSwap rec = VTSSlotSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bandIndexSlotSwapOut = VTSSlotSwap.bandIndexSlotSwap(units * 6L + 11L, new ArrayList<>(List.of(units * 2L + 37L, units * 9L + 37L, units * 5L + 36L, units * 6L + 4L)));
        score += bandIndexSlotSwapOut;
        String calendarSlotSwapOut = VTSSlotSwap.calendarSlotSwap(units * 4L + 34L, units * 4L + 15L);
        notes = notes + ("," + calendarSlotSwapOut);
        String trailSlotSwapOut = VTSSlotSwap.trailSlotSwap(caseId + "-c", caseId + "-d", units * 8L + 32L, units * 8L + 28L);
        notes = notes + ("," + trailSlotSwapOut);
        String decideSlotSwapDispatchOut = VTSSlotSwapPolicy.decideSlotSwapDispatch(units * 1L + 7L, units * 1L + 31L, units * 8L + 39L);
        notes = notes + ("," + decideSlotSwapDispatchOut);
        String digestSlotSwapManifestOut = VTSSlotSwapMapper.digestSlotSwapManifest(units * 7L + 10L, (units % 2L) == 0L, units * 1L + 38L);
        notes = notes + ("," + digestSlotSwapManifestOut);
        boolean respondSlotSwapDispatchAcceptsOut = VTSSlotSwapHandler.respondSlotSwapDispatchAccepts(caseId + "-a", units * 2L + 4L, units * 6L + 24L);
        if (respondSlotSwapDispatchAcceptsOut) score += 1L;
        try {
            List<Long> apportionSlotSwapLinesOut = VTSSlotSwap.apportionSlotSwapLines(2068L, new ArrayList<>(List.of(77L, 49L, 88L)));
            score += apportionSlotSwapLinesOut.get((int) 0L);
            rec = rec.on("agree", 32L, 9L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDutyLog = dutyLogService.process(caseId, units + 7L);
            notes = notes + ("|" + peerDutyLog);
            String downDeniedBoarding = loungeFacade.handleDeniedBoarding(caseId, units + 8L);
            notes = notes + ("|" + downDeniedBoarding);
        }
        return caseId + ":slotswap:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleDeniedBoarding(caseId, units) moved behind the facade
}
