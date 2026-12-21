package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord workflow service. */
public final class VTSCharterTrainingRecordService {
    private final VTSCharterTrainingRecordRepository repo;
    private final EventBus bus;
    private final VTSCharterRestPeriodService charterRestPeriodService;
    private final VTSBaggagecharterFacade baggagecharterFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterTrainingRecordService(VTSCharterTrainingRecordRepository repo, EventBus bus, VTSCharterRestPeriodService charterRestPeriodService, VTSBaggagecharterFacade baggagecharterFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterRestPeriodService = charterRestPeriodService;
        this.baggagecharterFacade = baggagecharterFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterTrainingRecord workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterTrainingRecord rec = VTSCharterTrainingRecord.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCharterTrainingRecordOut = VTSCharterTrainingRecord.netDifferenceCharterTrainingRecord(new ArrayList<>(List.of(units * 7L + 26L, units * 6L + 4L, units * 8L + 36L, units * 2L + 39L)), new ArrayList<>(List.of(units * 8L + 6L, units * 1L + 14L, units * 3L + 37L, units * 9L + 25L)), units * 1L + 27L);
        score += netDifferenceCharterTrainingRecordOut;
        boolean canProcessCharterTrainingRecordOut = VTSCharterTrainingRecord.canProcessCharterTrainingRecord(units * 5L + 32L, units * 6L + 4L, units * 1L + 33L);
        if (canProcessCharterTrainingRecordOut) score += 1L;
        double reserveFuelKgCharterTrainingRecordDispatchOut = VTSCharterTrainingRecordCalc.reserveFuelKgCharterTrainingRecordDispatch((double) units * 1.87 + 12.3, (double) units * 1.42 + 10.3, (double) units * 2.61 + 7.3);
        score += (long) reserveFuelKgCharterTrainingRecordDispatchOut;
        String viewCharterTrainingRecordRerouteOut = VTSCharterTrainingRecordMapper.viewCharterTrainingRecordReroute(units * 1L + 16L, units * 6L + 22L);
        notes = notes + ("," + viewCharterTrainingRecordRerouteOut);
        try {
            long splitCharterTrainingRecordLevyOut = VTSCharterTrainingRecord.splitCharterTrainingRecordLevy(88L, 2364L, 1454L);
            score += splitCharterTrainingRecordLevyOut;
            long modularCharterTrainingRecordKeyOut = VTSCharterTrainingRecord.modularCharterTrainingRecordKey(430L);
            score += modularCharterTrainingRecordKeyOut;
            boolean checkWindowCharterTrainingRecordOut = VTSCharterTrainingRecord.checkWindowCharterTrainingRecord(2744L, 2713L, 2856L);
            if (checkWindowCharterTrainingRecordOut) score += 1L;
            String judgeCharterTrainingRecordSlotMemberOut = VTSCharterTrainingRecordPolicy.judgeCharterTrainingRecordSlotMember(1570L, 104L, true);
            notes = notes + ("," + judgeCharterTrainingRecordSlotMemberOut);
            boolean absorbCharterTrainingRecordRadarAcceptsOut = VTSCharterTrainingRecordHandler.absorbCharterTrainingRecordRadarAccepts("expire", 1035L, 887L);
            if (absorbCharterTrainingRecordRadarAcceptsOut) score += 1L;
            rec = rec.on("attend", 9870L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterRestPeriod = charterRestPeriodService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterRestPeriod);
            String downCharterClaimTicket = baggagecharterFacade.handleCharterClaimTicket(caseId, units + 2L);
            notes = notes + ("|" + downCharterClaimTicket);
            String downCharterDeniedBoarding = loungecharterFacade.handleCharterDeniedBoarding(caseId, units + 9L);
            notes = notes + ("|" + downCharterDeniedBoarding);
        }
        return caseId + ":chartertrainingrecord:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterClaimTicket(caseId, units) moved behind the facade
}
