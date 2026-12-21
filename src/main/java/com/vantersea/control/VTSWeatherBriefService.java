package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief workflow service. */
public final class VTSWeatherBriefService {
    private final VTSWeatherBriefRepository repo;
    private final EventBus bus;
    private final VTSAirspaceNoticeService airspaceNoticeService;
    private final VTSLoungeFacade loungeFacade;

    public VTSWeatherBriefService(VTSWeatherBriefRepository repo, EventBus bus, VTSAirspaceNoticeService airspaceNoticeService, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.airspaceNoticeService = airspaceNoticeService;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // WeatherBrief workflow: derive, validate rules, persist, publish, hand over downstream
        VTSWeatherBrief rec = VTSWeatherBrief.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesWeatherBriefOut = VTSWeatherBrief.countSwitchesWeatherBrief(new ArrayList<>(List.of(units * 8L + 28L, units * 1L + 2L, units * 5L + 37L, units * 3L + 6L)));
        score += countSwitchesWeatherBriefOut;
        long escalateWeatherBriefOut = VTSWeatherBrief.escalateWeatherBrief(units * 6L + 3L, units * 7L + 31L);
        score += escalateWeatherBriefOut;
        double bagExcessFeeWeatherBriefStandOut = VTSWeatherBriefCalc.bagExcessFeeWeatherBriefStand((double) units * 1.18 + 28.6, (double) units * 2.19 + 5.6, (double) units * 3.16 + 5.7, (double) units * 2.06 + 11.6);
        score += (long) bagExcessFeeWeatherBriefStandOut;
        String exportWeatherBriefStandOut = VTSWeatherBriefMapper.exportWeatherBriefStand(units * 1L + 22L, units * 1L + 20L, caseId + "-d");
        notes = notes + ("," + exportWeatherBriefStandOut);
        try {
            String auditWeatherBriefOut = VTSWeatherBrief.auditWeatherBrief("agent", "agent", 297L, 2696L);
            notes = notes + ("," + auditWeatherBriefOut);
            long pointsLoadingWeatherBriefOut = VTSWeatherBrief.pointsLoadingWeatherBrief(1530L, 2828L);
            score += pointsLoadingWeatherBriefOut;
            boolean checkWeatherBriefGateOut = VTSWeatherBriefValidator.checkWeatherBriefGate(2969L, 1383L);
            if (checkWeatherBriefGateOut) score += 1L;
            String decideWeatherBriefDispatchScoreOut = VTSWeatherBriefPolicy.decideWeatherBriefDispatchScore(364L, 2057L, 1698L);
            notes = notes + ("," + decideWeatherBriefDispatchScoreOut);
            rec = rec.on("read", 35986L, 13L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_PLAN_FILED, caseId + ":" + score);
        if (units < 22L) {
            String peerAirspaceNotice = airspaceNoticeService.process(caseId, units + 9L);
            notes = notes + ("|" + peerAirspaceNotice);
            String downLoungeVisit = loungeFacade.handleLoungeVisit(caseId, units + 4L);
            notes = notes + ("|" + downLoungeVisit);
        }
        return caseId + ":weatherbrief:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleLoungeVisit(caseId, units) moved behind the facade
}
