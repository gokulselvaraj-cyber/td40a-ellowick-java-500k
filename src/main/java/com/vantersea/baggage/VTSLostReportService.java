package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** LostReport workflow service. */
public final class VTSLostReportService {
    private final VTSLostReportRepository repo;
    private final EventBus bus;
    private final VTSScreeningScanService screeningScanService;
    private final VTSTurnaroundFacade turnaroundFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSLostReportService(VTSLostReportRepository repo, EventBus bus, VTSScreeningScanService screeningScanService, VTSTurnaroundFacade turnaroundFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.screeningScanService = screeningScanService;
        this.turnaroundFacade = turnaroundFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // LostReport workflow: derive, validate rules, persist, publish, hand over downstream
        VTSLostReport rec = VTSLostReport.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long windowLostReportMeanOut = VTSLostReport.windowLostReportMean(new ArrayList<>(List.of(units * 5L + 2L, units * 6L + 37L, units * 8L + 7L)), units * 4L + 35L);
        score += windowLostReportMeanOut;
        long unmatchedLostReportOut = VTSLostReport.unmatchedLostReport(new ArrayList<>(List.of(units * 9L + 37L, units * 9L + 26L, units * 8L + 16L)), new ArrayList<>(List.of(units * 3L + 21L, units * 8L + 25L, units * 3L + 31L, units * 2L + 26L)), units * 5L + 9L);
        score += unmatchedLostReportOut;
        double crewDutyHoursLostReportRerouteOut = VTSLostReportCalc.crewDutyHoursLostReportReroute((double) units * 2.87 + 18.6, (double) units * 1.41 + 26.2, (double) units * 2.81 + 6.7);
        score += (long) crewDutyHoursLostReportRerouteOut;
        String exportLostReportApronOut = VTSLostReportMapper.exportLostReportApron(caseId + "-a", units * 6L + 22L, units * 5L + 13L);
        notes = notes + ("," + exportLostReportApronOut);
        try {
            String stampLostReportOut = VTSLostReport.stampLostReport("batch", "ops", 2873L, 950L);
            notes = notes + ("," + stampLostReportOut);
            long fairShareLostReportOut = VTSLostReport.fairShareLostReport(2614L, 816L);
            score += fairShareLostReportOut;
            long prorateLostReportDaysOut = VTSLostReport.prorateLostReportDays(65L, 993L, 1076L);
            score += prorateLostReportDaysOut;
            List<Long> allocateLostReportOut = VTSLostReport.allocateLostReport(868L, new ArrayList<>(List.of(48L, 72L, 41L, 34L)));
            score += allocateLostReportOut.get((int) 0L);
            boolean screenLostReportPushbackOut = VTSLostReportValidator.screenLostReportPushback(2183L, 2443L);
            if (screenLostReportPushbackOut) score += 1L;
            String classifyLostReportGateMemberOut = VTSLostReportPolicy.classifyLostReportGateMember(2832L, 639L, true);
            notes = notes + ("," + classifyLostReportGateMemberOut);
            long receiveLostReportTurnAmountOut = VTSLostReportHandler.receiveLostReportTurnAmount("boarding", 454L, 1039L);
            score += receiveLostReportTurnAmountOut;
            rec = rec.on("trace", 25259L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerScreeningScan = screeningScanService.process(caseId, units + 2L);
            notes = notes + ("|" + peerScreeningScan);
            String downGroundVehicle = turnaroundFacade.handleGroundVehicle(caseId, units + 9L);
            notes = notes + ("|" + downGroundVehicle);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 4L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":lostreport:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleGroundVehicle(caseId, units) moved behind the facade
}
