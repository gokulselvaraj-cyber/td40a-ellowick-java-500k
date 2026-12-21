package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher workflow service. */
public final class VTSCharterMealVoucherService {
    private final VTSCharterMealVoucherRepository repo;
    private final EventBus bus;
    private final VTSCharterComplaintCaseService charterComplaintCaseService;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterMealVoucherService(VTSCharterMealVoucherRepository repo, EventBus bus, VTSCharterComplaintCaseService charterComplaintCaseService, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterComplaintCaseService = charterComplaintCaseService;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterMealVoucher workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterMealVoucher rec = VTSCharterMealVoucher.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long escalateCharterMealVoucherOut = VTSCharterMealVoucher.escalateCharterMealVoucher(units * 3L + 34L, units * 1L + 24L);
        score += escalateCharterMealVoucherOut;
        long weighCharterMealVoucherPriorityOut = VTSCharterMealVoucher.weighCharterMealVoucherPriority(units * 8L + 24L, units * 4L + 1L, units * 4L + 9L, (units % 2L) == 0L);
        score += weighCharterMealVoucherPriorityOut;
        long ageCharterMealVoucherOut = VTSCharterMealVoucher.ageCharterMealVoucher(units * 5L + 33L, units * 1L + 1L);
        score += ageCharterMealVoucherOut;
        long interpolateCharterMealVoucherOut = VTSCharterMealVoucher.interpolateCharterMealVoucher(units * 2L + 19L);
        score += interpolateCharterMealVoucherOut;
        String rateCharterMealVoucherGateScoreOut = VTSCharterMealVoucherPolicy.rateCharterMealVoucherGateScore(units * 3L + 37L, units * 5L + 33L, units * 1L + 35L);
        notes = notes + ("," + rateCharterMealVoucherGateScoreOut);
        double loadFactorPctCharterMealVoucherDeiceOut = VTSCharterMealVoucherCalc.loadFactorPctCharterMealVoucherDeice((double) units * 2.28 + 26.3, (double) units * 3.54 + 11.6);
        score += (long) loadFactorPctCharterMealVoucherDeiceOut;
        String snapshotCharterMealVoucherPushbackOut = VTSCharterMealVoucherMapper.snapshotCharterMealVoucherPushback(units * 1L + 6L, units * 6L + 22L);
        notes = notes + ("," + snapshotCharterMealVoucherPushbackOut);
        try {
            long approvalForCharterMealVoucherOut = VTSCharterMealVoucher.approvalForCharterMealVoucher(2121L, 2092L);
            score += approvalForCharterMealVoucherOut;
            long pointsLoadingCharterMealVoucherOut = VTSCharterMealVoucher.pointsLoadingCharterMealVoucher(1240L, 2523L);
            score += pointsLoadingCharterMealVoucherOut;
            rec = rec.on("redeem", 39649L, 23L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_ASSIST_REQUESTED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterComplaintCase = charterComplaintCaseService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterComplaintCase);
            String downCharterCommissionStatement = revenuecharterFacade.handleCharterCommissionStatement(caseId, units + 2L);
            notes = notes + ("|" + downCharterCommissionStatement);
        }
        return caseId + ":chartermealvoucher:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterCommissionStatement(caseId, units) moved behind the facade
}
