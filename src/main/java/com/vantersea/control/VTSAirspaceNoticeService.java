package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.lounge.VTSLoungeFacade;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice workflow service. */
public final class VTSAirspaceNoticeService {
    private final VTSAirspaceNoticeRepository repo;
    private final EventBus bus;
    private final VTSDiversionCaseService diversionCaseService;
    private final VTSLoungeFacade loungeFacade;

    public VTSAirspaceNoticeService(VTSAirspaceNoticeRepository repo, EventBus bus, VTSDiversionCaseService diversionCaseService, VTSLoungeFacade loungeFacade) {
        this.repo = repo;
        this.bus = bus;
        this.diversionCaseService = diversionCaseService;
        this.loungeFacade = loungeFacade;
    }

    public String process(String caseId, long units) {
        // AirspaceNotice workflow: derive, validate rules, persist, publish, hand over downstream
        VTSAirspaceNotice rec = VTSAirspaceNotice.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean flagRepeatAirspaceNoticeOut = VTSAirspaceNotice.flagRepeatAirspaceNotice(new ArrayList<>(List.of(units * 6L + 34L, units * 2L + 3L, units * 4L + 9L)), units * 8L + 22L, units * 1L + 31L);
        if (flagRepeatAirspaceNoticeOut) score += 1L;
        long splitAirspaceNoticeCreditOut = VTSAirspaceNotice.splitAirspaceNoticeCredit(units * 8L + 6L, units * 8L + 1L, units * 1L + 22L);
        score += splitAirspaceNoticeCreditOut;
        long bestOfferAirspaceNoticeOut = VTSAirspaceNotice.bestOfferAirspaceNotice(units * 5L + 13L, units * 2L + 18L, (units % 2L) == 1L);
        score += bestOfferAirspaceNoticeOut;
        long inspectAirspaceNoticeMileageMaskOut = VTSAirspaceNoticeValidator.inspectAirspaceNoticeMileageMask(units * 7L + 39L, units * 3L + 19L);
        score += inspectAirspaceNoticeMileageMaskOut;
        String judgeAirspaceNoticeBagOut = VTSAirspaceNoticePolicy.judgeAirspaceNoticeBag(units * 2L + 8L, units * 9L + 14L, units * 1L + 34L);
        notes = notes + ("," + judgeAirspaceNoticeBagOut);
        double takeoffMassKgAirspaceNoticeGateOut = VTSAirspaceNoticeCalc.takeoffMassKgAirspaceNoticeGate((double) units * 3.42 + 12.1, (double) units * 2.58 + 18.0, (double) units * 3.97 + 16.9, (double) units * 3.67 + 27.1);
        score += (long) takeoffMassKgAirspaceNoticeGateOut;
        String viewAirspaceNoticeHoldOut = VTSAirspaceNoticeMapper.viewAirspaceNoticeHold(units * 5L + 3L, units * 3L + 31L);
        notes = notes + ("," + viewAirspaceNoticeHoldOut);
        try {
            long locateAirspaceNoticeTwinOut = VTSAirspaceNotice.locateAirspaceNoticeTwin(new ArrayList<>(List.of(13L, 11L, 49L, 17L, 15L)), 1707L, 14L);
            score += locateAirspaceNoticeTwinOut;
            long netDifferenceAirspaceNoticeOut = VTSAirspaceNotice.netDifferenceAirspaceNotice(new ArrayList<>(List.of(3L, 45L, 29L)), new ArrayList<>(List.of(90L, 25L, 38L, 66L, 5L)), 2452L);
            score += netDifferenceAirspaceNoticeOut;
            String calendarAirspaceNoticeOut = VTSAirspaceNotice.calendarAirspaceNotice(446L, 6L);
            notes = notes + ("," + calendarAirspaceNoticeOut);
            String reactAirspaceNoticeUpliftOut = VTSAirspaceNoticeHandler.reactAirspaceNoticeUplift("ignore", 2931L);
            notes = notes + ("," + reactAirspaceNoticeUpliftOut);
            rec = rec.on("apply", 36233L, 10L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDiversionCase = diversionCaseService.process(caseId, units + 7L);
            notes = notes + ("|" + peerDiversionCase);
            String downMealVoucher = loungeFacade.handleMealVoucher(caseId, units + 8L);
            notes = notes + ("|" + downMealVoucher);
        }
        return caseId + ":airspacenotice:" + String.valueOf(score) + notes + "";
    }
    // retired: loungeFacade.handleMealVoucher(caseId, units) moved behind the facade
}
