package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase workflow service. */
public final class VTSCharterDiversionCaseService {
    private final VTSCharterDiversionCaseRepository repo;
    private final EventBus bus;
    private final VTSCharterDutyLogService charterDutyLogService;
    private final VTSLoungecharterFacade loungecharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterDiversionCaseService(VTSCharterDiversionCaseRepository repo, EventBus bus, VTSCharterDutyLogService charterDutyLogService, VTSLoungecharterFacade loungecharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDutyLogService = charterDutyLogService;
        this.loungecharterFacade = loungecharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDiversionCase workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDiversionCase rec = VTSCharterDiversionCase.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long checkDigitCharterDiversionCaseOut = VTSCharterDiversionCase.checkDigitCharterDiversionCase(units * 6L + 30L);
        score += checkDigitCharterDiversionCaseOut;
        boolean withinLimitCharterDiversionCaseOut = VTSCharterDiversionCase.withinLimitCharterDiversionCase((double) units * 1.28 + 27.9, (double) units * 1.1 + 11.5, (double) units * 1.38 + 3.1);
        if (withinLimitCharterDiversionCaseOut) score += 1L;
        List<Long> rationCharterDiversionCaseOut = VTSCharterDiversionCase.rationCharterDiversionCase(new ArrayList<>(List.of(units * 7L + 27L, units * 9L + 38L, units * 7L + 38L, units * 5L + 37L)), units * 6L + 30L);
        score += rationCharterDiversionCaseOut.get((int) 0L);
        long vetCharterDiversionCaseBoardingMaskOut = VTSCharterDiversionCaseValidator.vetCharterDiversionCaseBoardingMask(units * 6L + 15L, units * 6L + 17L);
        score += vetCharterDiversionCaseBoardingMaskOut;
        double turnBufferMinCharterDiversionCaseDeiceOut = VTSCharterDiversionCaseCalc.turnBufferMinCharterDiversionCaseDeice((double) units * 0.92 + 13.3, (double) units * 3.39 + 25.8, (double) units * 2.44 + 19.2, (double) units * 2.46 + 25.7);
        score += (long) turnBufferMinCharterDiversionCaseDeiceOut;
        String viewCharterDiversionCaseStandOut = VTSCharterDiversionCaseMapper.viewCharterDiversionCaseStand(units * 9L + 18L, units * 5L + 29L);
        notes = notes + ("," + viewCharterDiversionCaseStandOut);
        try {
            String stampCharterDiversionCaseOut = VTSCharterDiversionCase.stampCharterDiversionCase("desk", "ops", 829L, 1537L);
            notes = notes + ("," + stampCharterDiversionCaseOut);
            long countOverCharterDiversionCaseOut = VTSCharterDiversionCase.countOverCharterDiversionCase(new ArrayList<>(List.of(84L, 40L, 34L, 90L)), 2575L);
            score += countOverCharterDiversionCaseOut;
            String decideCharterDiversionCaseSectorOut = VTSCharterDiversionCasePolicy.decideCharterDiversionCaseSector(2071L, 1310L, 1655L);
            notes = notes + ("," + decideCharterDiversionCaseSectorOut);
            long handleCharterDiversionCaseDispatchAmountOut = VTSCharterDiversionCaseHandler.handleCharterDiversionCaseDispatchAmount("unknown", 1895L, 447L);
            score += handleCharterDiversionCaseDispatchAmountOut;
            rec = rec.on("land", 25058L, 9L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_PLAN_FILED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterDutyLog = charterDutyLogService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterDutyLog);
            String downCharterDeniedBoarding = loungecharterFacade.handleCharterDeniedBoarding(caseId, units + 1L);
            notes = notes + ("|" + downCharterDeniedBoarding);
            String downCharterInvoiceRun = revenuecharterFacade.handleCharterInvoiceRun(caseId, units + 7L);
            notes = notes + ("|" + downCharterInvoiceRun);
        }
        return caseId + ":charterdiversioncase:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterDeniedBoarding(caseId, units) moved behind the facade
}
