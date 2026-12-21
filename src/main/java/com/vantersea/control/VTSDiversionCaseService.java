package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase workflow service. */
public final class VTSDiversionCaseService {
    private final VTSDiversionCaseRepository repo;
    private final EventBus bus;
    private final VTSDutyLogService dutyLogService;
    private final VTSSlotSwapService slotSwapService;
    private final VTSLoungeFacade loungeFacade;

    public VTSDiversionCaseService(VTSDiversionCaseRepository repo, EventBus bus, VTSDutyLogService dutyLogService, VTSSlotSwapService slotSwapService, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.dutyLogService = dutyLogService;
        this.slotSwapService = slotSwapService;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // DiversionCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDiversionCase rec = VTSDiversionCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String settledStateDiversionCaseOut = VTSDiversionCase.settledStateDiversionCase(new ArrayList<>(List.of(units * 4L + 38L, units * 3L + 25L, units * 8L + 40L, units * 3L + 3L)));
        notes = notes + ("," + settledStateDiversionCaseOut);
        long vetDiversionCaseFuelErrorsOut = VTSDiversionCaseValidator.vetDiversionCaseFuelErrors(units * 3L + 29L, units * 6L + 36L);
        score += vetDiversionCaseFuelErrorsOut;
        double takeoffMassKgDiversionCaseBlockOut = VTSDiversionCaseCalc.takeoffMassKgDiversionCaseBlock((double) units * 1.39 + 8.4, (double) units * 0.96 + 8.5, (double) units * 0.6 + 26.4, (double) units * 1.01 + 12.0);
        score += (long) takeoffMassKgDiversionCaseBlockOut;
        String exportDiversionCaseStandOut = VTSDiversionCaseMapper.exportDiversionCaseStand(units * 2L + 31L, units * 4L + 9L);
        notes = notes + ("," + exportDiversionCaseStandOut);
        try {
            long forecastDiversionCaseRecentOut = VTSDiversionCase.forecastDiversionCaseRecent(new ArrayList<>(List.of(54L, 7L, 51L, 3L, 4L)));
            score += forecastDiversionCaseRecentOut;
            long accrueLateDiversionCaseOut = VTSDiversionCase.accrueLateDiversionCase(2840L, 2935L);
            score += accrueLateDiversionCaseOut;
            long prorateDiversionCaseDaysOut = VTSDiversionCase.prorateDiversionCaseDays(2905L, 2358L, 2009L);
            score += prorateDiversionCaseDaysOut;
            String classifyDiversionCaseTailScoreOut = VTSDiversionCasePolicy.classifyDiversionCaseTailScore(2738L, 2366L, 120L);
            notes = notes + ("," + classifyDiversionCaseTailScoreOut);
            rec = rec.on("land", 46L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDutyLog = dutyLogService.process(caseId, units + 3L);
            notes = notes + ("|" + peerDutyLog);
            String peerSlotSwap = slotSwapService.process(caseId, units + 3L);
            notes = notes + ("|" + peerSlotSwap);
            String downMealVoucher = loungeFacade.handleMealVoucher(caseId, units + 2L);
            notes = notes + ("|" + downMealVoucher);
        }
        return caseId + ":diversioncase:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleMealVoucher(caseId, units) moved behind the facade
}
