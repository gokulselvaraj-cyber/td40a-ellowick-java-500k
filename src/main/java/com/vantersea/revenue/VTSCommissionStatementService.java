package com.vantersea.revenue;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscargo.VTSFlightopscargoFacade;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement workflow service. */
public final class VTSCommissionStatementService {
    private final VTSCommissionStatementRepository repo;
    private final EventBus bus;
    private final VTSYieldTargetService yieldTargetService;
    private final VTSFlightopscargoFacade flightopscargoFacade;
    private final VTSFlightopscharterFacade flightopscharterFacade;

    public VTSCommissionStatementService(VTSCommissionStatementRepository repo, EventBus bus, VTSYieldTargetService yieldTargetService, VTSFlightopscargoFacade flightopscargoFacade, VTSFlightopscharterFacade flightopscharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.yieldTargetService = yieldTargetService;
        this.flightopscargoFacade = flightopscargoFacade;
        this.flightopscharterFacade = flightopscharterFacade;
    }

    public String process(String caseId, long units) {
        // CommissionStatement workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCommissionStatement rec = VTSCommissionStatement.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countSwitchesCommissionStatementOut = VTSCommissionStatement.countSwitchesCommissionStatement(new ArrayList<>(List.of(units * 6L + 5L, units * 8L + 11L, units * 5L + 31L, units * 2L + 8L, units * 2L + 8L)));
        score += countSwitchesCommissionStatementOut;
        long splitCommissionStatementFeeOut = VTSCommissionStatement.splitCommissionStatementFee(units * 9L + 3L, units * 9L + 26L, units * 1L + 23L);
        score += splitCommissionStatementFeeOut;
        String judgeCommissionStatementDeiceScoreOut = VTSCommissionStatementPolicy.judgeCommissionStatementDeiceScore(units * 7L + 40L, units * 4L + 10L, units * 5L + 16L);
        notes = notes + ("," + judgeCommissionStatementDeiceScoreOut);
        double ancillaryShareCommissionStatementPushbackOut = VTSCommissionStatementCalc.ancillaryShareCommissionStatementPushback((double) units * 2.98 + 14.6, (double) units * 1.22 + 14.2);
        score += (long) ancillaryShareCommissionStatementPushbackOut;
        long respondCommissionStatementFareAmountOut = VTSCommissionStatementHandler.respondCommissionStatementFareAmount(caseId + "-b", units * 2L + 37L, units * 6L + 17L);
        score += respondCommissionStatementFareAmountOut;
        try {
            long compoundCommissionStatementPenaltyOut = VTSCommissionStatement.compoundCommissionStatementPenalty(854L, 304L);
            score += compoundCommissionStatementPenaltyOut;
            boolean checkWindowCommissionStatementOut = VTSCommissionStatement.checkWindowCommissionStatement(302L, 437L, 2756L);
            if (checkWindowCommissionStatementOut) score += 1L;
            boolean enforceCommissionStatementLimitOut = VTSCommissionStatement.enforceCommissionStatementLimit(50.2, 109.7, 73.2);
            if (enforceCommissionStatementLimitOut) score += 1L;
            boolean vetCommissionStatementFareOut = VTSCommissionStatementValidator.vetCommissionStatementFare(3.5, 112L);
            if (vetCommissionStatementFareOut) score += 1L;
            rec = rec.on("issue", 32L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerYieldTarget = yieldTargetService.process(caseId, units + 9L);
            notes = notes + ("|" + peerYieldTarget);
            String downCargoAircraft = flightopscargoFacade.handleCargoAircraft(caseId, units + 2L);
            notes = notes + ("|" + downCargoAircraft);
            String downCharterRotation = flightopscharterFacade.handleCharterRotation(caseId, units + 6L);
            notes = notes + ("|" + downCharterRotation);
        }
        return caseId + ":commissionstatement:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscargoFacade.handleCargoAircraft(caseId, units) moved behind the facade
}
