package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit workflow service. */
public final class VTSCargoMemberBenefitService {
    private final VTSCargoMemberBenefitRepository repo;
    private final EventBus bus;
    private final VTSTicketingcargoFacade ticketingcargoFacade;

    public VTSCargoMemberBenefitService(VTSCargoMemberBenefitRepository repo, EventBus bus, VTSTicketingcargoFacade ticketingcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.ticketingcargoFacade = ticketingcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoMemberBenefit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoMemberBenefit rec = VTSCargoMemberBenefit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String classifyCargoMemberBenefitLoadOut = VTSCargoMemberBenefit.classifyCargoMemberBenefitLoad((double) units * 2.15 + 14.7, (double) units * 1.0 + 3.7, (double) units * 1.0 + 6.1);
        notes = notes + ("," + classifyCargoMemberBenefitLoadOut);
        long weighCargoMemberBenefitPriorityOut = VTSCargoMemberBenefit.weighCargoMemberBenefitPriority(units * 7L + 37L, units * 6L + 7L, units * 6L + 37L, (units % 2L) == 1L);
        score += weighCargoMemberBenefitPriorityOut;
        boolean validateCargoMemberBenefitCargoOkOut = VTSCargoMemberBenefitValidator.validateCargoMemberBenefitCargoOk(units * 4L + 31L, units * 8L + 18L);
        if (validateCargoMemberBenefitCargoOkOut) score += 1L;
        String judgeCargoMemberBenefitSectorLadderOut = VTSCargoMemberBenefitPolicy.judgeCargoMemberBenefitSectorLadder(units * 3L + 3L, units * 8L + 25L);
        notes = notes + ("," + judgeCargoMemberBenefitSectorLadderOut);
        double yieldPerMileCargoMemberBenefitDispatchOut = VTSCargoMemberBenefitCalc.yieldPerMileCargoMemberBenefitDispatch((double) units * 2.26 + 4.3, (double) units * 3.39 + 28.9);
        score += (long) yieldPerMileCargoMemberBenefitDispatchOut;
        try {
            String calendarCargoMemberBenefitOut = VTSCargoMemberBenefit.calendarCargoMemberBenefit(265L, 0L);
            notes = notes + ("," + calendarCargoMemberBenefitOut);
            long fairShareCargoMemberBenefitOut = VTSCargoMemberBenefit.fairShareCargoMemberBenefit(39L, 564L);
            score += fairShareCargoMemberBenefitOut;
            long stepsPassedCargoMemberBenefitOut = VTSCargoMemberBenefit.stepsPassedCargoMemberBenefit(1490L, new ArrayList<>(List.of(19L, 89L, 51L)));
            score += stepsPassedCargoMemberBenefitOut;
            long delayCargoMemberBenefitRetryOut = VTSCargoMemberBenefit.delayCargoMemberBenefitRetry(1608L, 1318L, 730L);
            score += delayCargoMemberBenefitRetryOut;
            rec = rec.on("use", 78L, 14L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_MEMBER_UPGRADED, caseId + ":" + score);
        if (units < 22L) {
            String downCargoBooking = ticketingcargoFacade.handleCargoBooking(caseId, units + 5L);
            notes = notes + ("|" + downCargoBooking);
        }
        return caseId + ":cargomemberbenefit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoBooking(caseId, units) moved behind the facade
}
