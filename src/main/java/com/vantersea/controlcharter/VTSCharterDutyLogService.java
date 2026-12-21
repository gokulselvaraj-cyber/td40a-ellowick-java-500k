package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog workflow service. */
public final class VTSCharterDutyLogService {
    private final VTSCharterDutyLogRepository repo;
    private final EventBus bus;
    private final VTSLoungecharterFacade loungecharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterDutyLogService(VTSCharterDutyLogRepository repo, EventBus bus, VTSLoungecharterFacade loungecharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loungecharterFacade = loungecharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDutyLog workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDutyLog rec = VTSCharterDutyLog.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countOverCharterDutyLogOut = VTSCharterDutyLog.countOverCharterDutyLog(new ArrayList<>(List.of(units * 9L + 5L, units * 6L + 40L, units * 9L + 26L, units * 3L + 34L, units * 2L + 14L)), units * 1L + 3L);
        score += countOverCharterDutyLogOut;
        long parityCharterDutyLogOut = VTSCharterDutyLog.parityCharterDutyLog(units * 4L + 38L);
        score += parityCharterDutyLogOut;
        String validateCharterDutyLogHangarVerdictOut = VTSCharterDutyLogValidator.validateCharterDutyLogHangarVerdict(units * 3L + 12L, units * 8L + 16L);
        notes = notes + ("," + validateCharterDutyLogHangarVerdictOut);
        double delayCompensationCharterDutyLogBlockOut = VTSCharterDutyLogCalc.delayCompensationCharterDutyLogBlock((double) units * 1.74 + 23.9, (double) units * 3.9 + 19.0, (double) units * 3.29 + 20.1, (double) units * 1.42 + 28.9, (double) units * 2.88 + 13.8);
        score += (long) delayCompensationCharterDutyLogBlockOut;
        String snapshotCharterDutyLogDispatchOut = VTSCharterDutyLogMapper.snapshotCharterDutyLogDispatch(units * 7L + 21L, units * 7L + 19L);
        notes = notes + ("," + snapshotCharterDutyLogDispatchOut);
        try {
            long checkDigitCharterDutyLogOut = VTSCharterDutyLog.checkDigitCharterDutyLog(64L);
            score += checkDigitCharterDutyLogOut;
            List<Long> allocateCharterDutyLogOut = VTSCharterDutyLog.allocateCharterDutyLog(2016L, new ArrayList<>(List.of(11L, 12L, 46L, 70L, 23L)));
            score += allocateCharterDutyLogOut.get((int) 0L);
            long interpolateCharterDutyLogOut = VTSCharterDutyLog.interpolateCharterDutyLog(716L);
            score += interpolateCharterDutyLogOut;
            String receiveCharterDutyLogCabinOut = VTSCharterDutyLogHandler.receiveCharterDutyLogCabin("handover", 1448L);
            notes = notes + ("," + receiveCharterDutyLogCabinOut);
            rec = rec.on("handover", 13230L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterUnaccompaniedMinor = loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units + 3L);
            notes = notes + ("|" + downCharterUnaccompaniedMinor);
            String downCharterInvoiceRun = revenuecharterFacade.handleCharterInvoiceRun(caseId, units + 7L);
            notes = notes + ("|" + downCharterInvoiceRun);
        }
        return caseId + ":charterdutylog:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units) moved behind the facade
}
