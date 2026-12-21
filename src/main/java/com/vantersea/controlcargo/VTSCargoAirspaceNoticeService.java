package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice workflow service. */
public final class VTSCargoAirspaceNoticeService {
    private final VTSCargoAirspaceNoticeRepository repo;
    private final EventBus bus;
    private final VTSCargoSlotSwapService cargoSlotSwapService;
    private final VTSCargoDiversionCaseService cargoDiversionCaseService;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSCargoAirspaceNoticeService(VTSCargoAirspaceNoticeRepository repo, EventBus bus, VTSCargoSlotSwapService cargoSlotSwapService, VTSCargoDiversionCaseService cargoDiversionCaseService, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoSlotSwapService = cargoSlotSwapService;
        this.cargoDiversionCaseService = cargoDiversionCaseService;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoAirspaceNotice workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoAirspaceNotice rec = VTSCargoAirspaceNotice.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String stateOfServiceCargoAirspaceNoticeOut = VTSCargoAirspaceNotice.stateOfServiceCargoAirspaceNotice(units * 1L + 29L, units * 9L + 21L);
        notes = notes + ("," + stateOfServiceCargoAirspaceNoticeOut);
        String settledStateCargoAirspaceNoticeOut = VTSCargoAirspaceNotice.settledStateCargoAirspaceNotice(new ArrayList<>(List.of(units * 8L + 37L, units * 4L + 34L, units * 1L + 7L, units * 8L + 21L)));
        notes = notes + ("," + settledStateCargoAirspaceNoticeOut);
        double crewDutyHoursCargoAirspaceNoticePaxOut = VTSCargoAirspaceNoticeCalc.crewDutyHoursCargoAirspaceNoticePax((double) units * 3.97 + 7.3, (double) units * 3.82 + 4.4, (double) units * 1.97 + 17.9);
        score += (long) crewDutyHoursCargoAirspaceNoticePaxOut;
        String viewCargoAirspaceNoticeTowOut = VTSCargoAirspaceNoticeMapper.viewCargoAirspaceNoticeTow(caseId + "-c", units * 8L + 9L, units * 5L + 37L);
        notes = notes + ("," + viewCargoAirspaceNoticeTowOut);
        try {
            boolean enforceCargoAirspaceNoticeLimitOut = VTSCargoAirspaceNotice.enforceCargoAirspaceNoticeLimit(29.3, 69.9, 96.8);
            if (enforceCargoAirspaceNoticeLimitOut) score += 1L;
            boolean canProcessCargoAirspaceNoticeOut = VTSCargoAirspaceNotice.canProcessCargoAirspaceNotice(688L, 1748L, 763L);
            if (canProcessCargoAirspaceNoticeOut) score += 1L;
            long ladderCargoAirspaceNoticeChargeOut = VTSCargoAirspaceNotice.ladderCargoAirspaceNoticeCharge(1330L, 983L);
            score += ladderCargoAirspaceNoticeChargeOut;
            long freeUnitCargoAirspaceNoticeOut = VTSCargoAirspaceNotice.freeUnitCargoAirspaceNotice(2880L, 2750L);
            score += freeUnitCargoAirspaceNoticeOut;
            long screenCargoAirspaceNoticePushbackErrorsOut = VTSCargoAirspaceNoticeValidator.screenCargoAirspaceNoticePushbackErrors(2708L, 2624L);
            score += screenCargoAirspaceNoticePushbackErrorsOut;
            String classifyCargoAirspaceNoticeKioskLadderOut = VTSCargoAirspaceNoticePolicy.classifyCargoAirspaceNoticeKioskLadder(2647L, 2174L);
            notes = notes + ("," + classifyCargoAirspaceNoticeKioskLadderOut);
            rec = rec.on("apply", 7L, 30L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoSlotSwap = cargoSlotSwapService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoSlotSwap);
            String peerCargoDiversionCase = cargoDiversionCaseService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoDiversionCase);
            String downCargoComplaintCase = loungecargoFacade.handleCargoComplaintCase(caseId, units + 4L);
            notes = notes + ("|" + downCargoComplaintCase);
        }
        return caseId + ":cargoairspacenotice:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoComplaintCase(caseId, units) moved behind the facade
}
