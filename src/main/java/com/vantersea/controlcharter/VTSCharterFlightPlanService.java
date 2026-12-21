package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan workflow service. */
public final class VTSCharterFlightPlanService {
    private final VTSCharterFlightPlanRepository repo;
    private final EventBus bus;
    private final VTSCharterSlotSwapService charterSlotSwapService;
    private final VTSCharterAirspaceNoticeService charterAirspaceNoticeService;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterFlightPlanService(VTSCharterFlightPlanRepository repo, EventBus bus, VTSCharterSlotSwapService charterSlotSwapService, VTSCharterAirspaceNoticeService charterAirspaceNoticeService, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterSlotSwapService = charterSlotSwapService;
        this.charterAirspaceNoticeService = charterAirspaceNoticeService;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterFlightPlan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterFlightPlan rec = VTSCharterFlightPlan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long freeUnitCharterFlightPlanOut = VTSCharterFlightPlan.freeUnitCharterFlightPlan(units * 9L + 36L, units * 1L + 36L);
        score += freeUnitCharterFlightPlanOut;
        String trailCharterFlightPlanOut = VTSCharterFlightPlan.trailCharterFlightPlan(caseId + "-a", caseId + "-a", units * 9L + 12L, units * 7L + 18L);
        notes = notes + ("," + trailCharterFlightPlanOut);
        long dominantCharterFlightPlanLineOut = VTSCharterFlightPlan.dominantCharterFlightPlanLine(new ArrayList<>(List.of(units * 1L + 31L, units * 1L + 37L, units * 3L + 32L, units * 7L + 7L, units * 5L + 3L)), new ArrayList<>(List.of(units * 4L + 31L, units * 3L + 14L, units * 8L + 27L, units * 8L + 27L, units * 9L + 9L)));
        score += dominantCharterFlightPlanLineOut;
        boolean screenCharterFlightPlanHangarOkOut = VTSCharterFlightPlanValidator.screenCharterFlightPlanHangarOk(units * 6L + 25L, units * 2L + 22L);
        if (screenCharterFlightPlanHangarOkOut) score += 1L;
        double reserveFuelKgCharterFlightPlanSlottingOut = VTSCharterFlightPlanCalc.reserveFuelKgCharterFlightPlanSlotting((double) units * 1.84 + 25.6, (double) units * 3.53 + 11.4, (double) units * 2.24 + 3.1);
        score += (long) reserveFuelKgCharterFlightPlanSlottingOut;
        String digestCharterFlightPlanConnectOut = VTSCharterFlightPlanMapper.digestCharterFlightPlanConnect(units * 3L + 36L, units * 6L + 26L, caseId + "-d");
        notes = notes + ("," + digestCharterFlightPlanConnectOut);
        long receiveCharterFlightPlanCargoAmountOut = VTSCharterFlightPlanHandler.receiveCharterFlightPlanCargoAmount(caseId + "-d", units * 2L + 36L, units * 4L + 27L);
        score += receiveCharterFlightPlanCargoAmountOut;
        try {
            List<Long> spreadCharterFlightPlanOut = VTSCharterFlightPlan.spreadCharterFlightPlan(549L, new ArrayList<>(List.of(25L, 74L, 2L, 8L, 28L)));
            score += spreadCharterFlightPlanOut.get((int) 0L);
            long windowCharterFlightPlanMeanOut = VTSCharterFlightPlan.windowCharterFlightPlanMean(new ArrayList<>(List.of(72L, 45L, 46L, 28L)), 120L);
            score += windowCharterFlightPlanMeanOut;
            String rateCharterFlightPlanBeltTreeOut = VTSCharterFlightPlanPolicy.rateCharterFlightPlanBeltTree(1035L, 494L, 1294L);
            notes = notes + ("," + rateCharterFlightPlanBeltTreeOut);
            rec = rec.on("accept", 19488L, 3L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_DIVERSION_OPENED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterSlotSwap = charterSlotSwapService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterSlotSwap);
            String peerCharterAirspaceNotice = charterAirspaceNoticeService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterAirspaceNotice);
            String downCharterMealVoucher = loungecharterFacade.handleCharterMealVoucher(caseId, units + 9L);
            notes = notes + ("|" + downCharterMealVoucher);
        }
        return caseId + ":charterflightplan:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterMealVoucher(caseId, units) moved behind the facade
}
