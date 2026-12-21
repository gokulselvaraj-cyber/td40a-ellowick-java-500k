package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice workflow service. */
public final class VTSCharterAirspaceNoticeService {
    private final VTSCharterAirspaceNoticeRepository repo;
    private final EventBus bus;
    private final VTSCharterDiversionCaseService charterDiversionCaseService;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterAirspaceNoticeService(VTSCharterAirspaceNoticeRepository repo, EventBus bus, VTSCharterDiversionCaseService charterDiversionCaseService, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDiversionCaseService = charterDiversionCaseService;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterAirspaceNotice workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterAirspaceNotice rec = VTSCharterAirspaceNotice.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.staggerCharterAirspaceNotice(units * 2L + 6L, units * 9L + 13L, units * 2L + 6L);
        score += staggerCharterAirspaceNoticeOut;
        long freeUnitCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.freeUnitCharterAirspaceNotice(units * 7L + 24L, units * 9L + 18L);
        score += freeUnitCharterAirspaceNoticeOut;
        long interpolateCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.interpolateCharterAirspaceNotice(units * 3L + 36L);
        score += interpolateCharterAirspaceNoticeOut;
        long backoffCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.backoffCharterAirspaceNotice(units * 2L + 4L, units * 5L + 28L, units * 4L + 35L);
        score += backoffCharterAirspaceNoticeOut;
        String routeCharterAirspaceNoticeBeltScoreOut = VTSCharterAirspaceNoticePolicy.routeCharterAirspaceNoticeBeltScore(units * 3L + 8L, units * 3L + 23L, units * 3L + 19L);
        notes = notes + ("," + routeCharterAirspaceNoticeBeltScoreOut);
        double delayCompensationCharterAirspaceNoticeTailOut = VTSCharterAirspaceNoticeCalc.delayCompensationCharterAirspaceNoticeTail((double) units * 0.94 + 11.8, (double) units * 2.79 + 6.5, (double) units * 1.11 + 8.3, (double) units * 2.07 + 3.4, (double) units * 0.62 + 3.5);
        score += (long) delayCompensationCharterAirspaceNoticeTailOut;
        String labelCharterAirspaceNoticeTaxiOut = VTSCharterAirspaceNoticeMapper.labelCharterAirspaceNoticeTaxi(caseId + "-b", units * 4L + 24L);
        notes = notes + ("," + labelCharterAirspaceNoticeTaxiOut);
        long handleCharterAirspaceNoticePalletWeightOut = VTSCharterAirspaceNoticeHandler.handleCharterAirspaceNoticePalletWeight(caseId + "-c", units * 7L + 5L, units * 6L + 17L);
        score += handleCharterAirspaceNoticePalletWeightOut;
        try {
            boolean isEligibleCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.isEligibleCharterAirspaceNotice(1657L, 348L, 2704L);
            if (isEligibleCharterAirspaceNoticeOut) score += 1L;
            long steppedPenaltyCharterAirspaceNoticeOut = VTSCharterAirspaceNotice.steppedPenaltyCharterAirspaceNotice(116L, 2582L);
            score += steppedPenaltyCharterAirspaceNoticeOut;
            String checkCharterAirspaceNoticeGateNotesOut = VTSCharterAirspaceNoticeValidator.checkCharterAirspaceNoticeGateNotes(801L, 2867L);
            notes = notes + ("," + checkCharterAirspaceNoticeGateNotesOut);
            rec = rec.on("apply", 7899L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDiversionCase = charterDiversionCaseService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterDiversionCase);
            String downCharterSpecialAssistance = loungecharterFacade.handleCharterSpecialAssistance(caseId, units + 1L);
            notes = notes + ("|" + downCharterSpecialAssistance);
        }
        return caseId + ":charterairspacenotice:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterSpecialAssistance(caseId, units) moved behind the facade
}
