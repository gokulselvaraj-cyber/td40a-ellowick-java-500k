package com.vantersea.lounge;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher workflow service. */
public final class VTSMealVoucherService {
    private final VTSMealVoucherRepository repo;
    private final EventBus bus;
    private final VTSComplaintCaseService complaintCaseService;
    private final VTSRevenueFacade revenueFacade;

    public VTSMealVoucherService(VTSMealVoucherRepository repo, EventBus bus, VTSComplaintCaseService complaintCaseService, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.complaintCaseService = complaintCaseService;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // MealVoucher workflow: derive, validate rules, persist, publish, hand over downstream
        VTSMealVoucher rec = VTSMealVoucher.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long windowMealVoucherMeanOut = VTSMealVoucher.windowMealVoucherMean(new ArrayList<>(List.of(units * 4L + 12L, units * 1L + 10L, units * 3L + 5L, units * 5L + 26L, units * 9L + 30L)), units * 9L + 6L);
        score += windowMealVoucherMeanOut;
        long stepsPassedMealVoucherOut = VTSMealVoucher.stepsPassedMealVoucher(units * 2L + 21L, new ArrayList<>(List.of(units * 1L + 19L, units * 5L + 25L, units * 8L + 39L)));
        score += stepsPassedMealVoucherOut;
        long routeApprovalMealVoucherOut = VTSMealVoucher.routeApprovalMealVoucher(units * 9L + 18L, units * 9L + 39L);
        score += routeApprovalMealVoucherOut;
        String trailMealVoucherOut = VTSMealVoucher.trailMealVoucher(caseId + "-d", caseId + "-a", units * 5L + 7L, units * 8L + 19L);
        notes = notes + ("," + trailMealVoucherOut);
        String stampMealVoucherOut = VTSMealVoucher.stampMealVoucher(caseId + "-c", caseId + "-a", units * 5L + 31L, units * 4L + 29L);
        notes = notes + ("," + stampMealVoucherOut);
        long inspectMealVoucherDispatchMaskOut = VTSMealVoucherValidator.inspectMealVoucherDispatchMask(units * 6L + 7L, units * 3L + 26L);
        score += inspectMealVoucherDispatchMaskOut;
        double crewDutyHoursMealVoucherBoardingOut = VTSMealVoucherCalc.crewDutyHoursMealVoucherBoarding((double) units * 2.85 + 20.3, (double) units * 3.85 + 7.7, (double) units * 0.79 + 30.0);
        score += (long) crewDutyHoursMealVoucherBoardingOut;
        String digestMealVoucherTurnOut = VTSMealVoucherMapper.digestMealVoucherTurn(units * 4L + 31L, units * 2L + 10L, units * 2L + 7L);
        notes = notes + ("," + digestMealVoucherTurnOut);
        long reactMealVoucherGalleyWeightOut = VTSMealVoucherHandler.reactMealVoucherGalleyWeight(caseId + "-d", units * 9L + 4L, units * 4L + 7L);
        score += reactMealVoucherGalleyWeightOut;
        try {
            long grantMealVoucherWithinOut = VTSMealVoucher.grantMealVoucherWithin(1475L, 2615L, 1931L);
            score += grantMealVoucherWithinOut;
            String gradeMealVoucherDeiceLadderOut = VTSMealVoucherPolicy.gradeMealVoucherDeiceLadder(1942L, 690L);
            notes = notes + ("," + gradeMealVoucherDeiceLadderOut);
            rec = rec.on("redeem", 97L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerComplaintCase = complaintCaseService.process(caseId, units + 8L);
            notes = notes + ("|" + peerComplaintCase);
            String downInvoiceRun = revenueFacade.handleInvoiceRun(caseId, units + 3L);
            notes = notes + ("|" + downInvoiceRun);
        }
        return caseId + ":mealvoucher:" + String.valueOf(score) + notes + "";
    }
    // retired: revenueFacade.handleInvoiceRun(caseId, units) moved behind the facade
}
