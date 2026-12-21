package com.vantersea.revenuecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget workflow service. */
public final class VTSCharterYieldTargetService {
    private final VTSCharterYieldTargetRepository repo;
    private final EventBus bus;
    private final VTSCharterInvoiceRunService charterInvoiceRunService;

    public VTSCharterYieldTargetService(VTSCharterYieldTargetRepository repo, EventBus bus, VTSCharterInvoiceRunService charterInvoiceRunService) {
        this.repo = repo;
        this.bus = bus;
        this.charterInvoiceRunService = charterInvoiceRunService;
    }

    public String process(String caseId, long units) {
        // CharterYieldTarget workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterYieldTarget rec = VTSCharterYieldTarget.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long steppedPenaltyCharterYieldTargetOut = VTSCharterYieldTarget.steppedPenaltyCharterYieldTarget(units * 8L + 17L, units * 9L + 36L);
        score += steppedPenaltyCharterYieldTargetOut;
        boolean isEligibleCharterYieldTargetOut = VTSCharterYieldTarget.isEligibleCharterYieldTarget(units * 8L + 36L, units * 4L + 4L, units * 1L + 9L);
        if (isEligibleCharterYieldTargetOut) score += 1L;
        double delayCompensationCharterYieldTargetCouponOut = VTSCharterYieldTargetCalc.delayCompensationCharterYieldTargetCoupon((double) units * 0.64 + 27.6, (double) units * 1.45 + 19.2, (double) units * 0.97 + 1.1, (double) units * 1.06 + 3.0, (double) units * 1.06 + 1.5);
        score += (long) delayCompensationCharterYieldTargetCouponOut;
        String summaryCharterYieldTargetStandOut = VTSCharterYieldTargetMapper.summaryCharterYieldTargetStand(units * 2L + 37L, units * 9L + 26L);
        notes = notes + ("," + summaryCharterYieldTargetStandOut);
        boolean respondCharterYieldTargetCouponAcceptsOut = VTSCharterYieldTargetHandler.respondCharterYieldTargetCouponAccepts(caseId + "-c", units * 3L + 36L, units * 8L + 4L);
        if (respondCharterYieldTargetCouponAcceptsOut) score += 1L;
        try {
            boolean flagRepeatCharterYieldTargetOut = VTSCharterYieldTarget.flagRepeatCharterYieldTarget(new ArrayList<>(List.of(76L, 54L, 7L, 19L, 44L)), 2838L, 947L);
            if (flagRepeatCharterYieldTargetOut) score += 1L;
            long locateCharterYieldTargetTwinOut = VTSCharterYieldTarget.locateCharterYieldTargetTwin(new ArrayList<>(List.of(68L, 57L, 54L)), 1526L, 2771L);
            score += locateCharterYieldTargetTwinOut;
            long forecastCharterYieldTargetRecentOut = VTSCharterYieldTarget.forecastCharterYieldTargetRecent(new ArrayList<>(List.of(6L, 20L, 64L, 55L)));
            score += forecastCharterYieldTargetRecentOut;
            String routeCharterYieldTargetCouponMemberOut = VTSCharterYieldTargetPolicy.routeCharterYieldTargetCouponMember(2059L, 1613L, true);
            notes = notes + ("," + routeCharterYieldTargetCouponMemberOut);
            rec = rec.on("monitor", 335L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterInvoiceRun = charterInvoiceRunService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterInvoiceRun);
        }
        return caseId + ":charteryieldtarget:" + String.valueOf(score) + notes + "";
    }
    // retired: charterInvoiceRunService.process(caseId, units) moved behind the facade
}
