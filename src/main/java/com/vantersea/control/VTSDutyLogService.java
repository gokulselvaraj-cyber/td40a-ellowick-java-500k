package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** DutyLog workflow service. */
public final class VTSDutyLogService {
    private final VTSDutyLogRepository repo;
    private final EventBus bus;
    private final VTSLoungeFacade loungeFacade;

    public VTSDutyLogService(VTSDutyLogRepository repo, EventBus bus, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // DutyLog workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDutyLog rec = VTSDutyLog.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String stampDutyLogOut = VTSDutyLog.stampDutyLog(caseId + "-c", caseId + "-b", units * 1L + 2L, units * 5L + 14L);
        notes = notes + ("," + stampDutyLogOut);
        boolean isDuplicateDutyLogOut = VTSDutyLog.isDuplicateDutyLog(new ArrayList<>(List.of(units * 6L + 13L, units * 5L + 7L, units * 5L + 36L, units * 5L + 18L)), units * 7L + 23L, units * 3L + 7L);
        if (isDuplicateDutyLogOut) score += 1L;
        long backoffDutyLogOut = VTSDutyLog.backoffDutyLog(units * 1L + 28L, units * 6L + 38L, units * 6L + 8L);
        score += backoffDutyLogOut;
        String gradeDutyLogLoungeTreeOut = VTSDutyLogPolicy.gradeDutyLogLoungeTree(units * 3L + 34L, units * 5L + 37L, units * 3L + 29L);
        notes = notes + ("," + gradeDutyLogLoungeTreeOut);
        double deiceFluidLitresDutyLogCouponOut = VTSDutyLogCalc.deiceFluidLitresDutyLogCoupon((double) units * 0.83 + 21.6, (double) units * 1.72 + 20.9, (double) units * 3.31 + 13.6);
        score += (long) deiceFluidLitresDutyLogCouponOut;
        boolean reactDutyLogSectorAcceptsOut = VTSDutyLogHandler.reactDutyLogSectorAccepts(caseId + "-b", units * 7L + 30L, units * 4L + 1L);
        if (reactDutyLogSectorAcceptsOut) score += 1L;
        try {
            long prorateDutyLogDaysOut = VTSDutyLog.prorateDutyLogDays(1005L, 1394L, 1425L);
            score += prorateDutyLogDaysOut;
            String auditDutyLogOut = VTSDutyLog.auditDutyLog("batch", "agent", 1406L, 1504L);
            notes = notes + ("," + auditDutyLogOut);
            rec = rec.on("handover", 9087L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_DIVERSION_OPENED, caseId + ":" + score);
        if (units < 22L) {
            String downSpecialAssistance = loungeFacade.handleSpecialAssistance(caseId, units + 3L);
            notes = notes + ("|" + downSpecialAssistance);
        }
        return caseId + ":dutylog:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleSpecialAssistance(caseId, units) moved behind the facade
}
