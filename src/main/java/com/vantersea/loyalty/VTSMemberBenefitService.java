package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketing.VTSTicketingFacade;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit workflow service. */
public final class VTSMemberBenefitService {
    private final VTSMemberBenefitRepository repo;
    private final EventBus bus;
    private final VTSTicketingFacade ticketingFacade;

    public VTSMemberBenefitService(VTSMemberBenefitRepository repo, EventBus bus, VTSTicketingFacade ticketingFacade) {
        this.repo = repo;
        this.bus = bus;
        this.ticketingFacade = ticketingFacade;
    }

    public String process(String caseId, long units) {
        // MemberBenefit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSMemberBenefit rec = VTSMemberBenefit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long steadyBandMemberBenefitOut = VTSMemberBenefit.steadyBandMemberBenefit(units * 5L + 11L, units * 1L + 10L);
        score += steadyBandMemberBenefitOut;
        long routeApprovalMemberBenefitOut = VTSMemberBenefit.routeApprovalMemberBenefit(units * 2L + 23L, units * 8L + 15L);
        score += routeApprovalMemberBenefitOut;
        long interpolateMemberBenefitOut = VTSMemberBenefit.interpolateMemberBenefit(units * 2L + 28L);
        score += interpolateMemberBenefitOut;
        long grantMemberBenefitWithinOut = VTSMemberBenefit.grantMemberBenefitWithin(units * 9L + 3L, units * 4L + 25L, units * 2L + 26L);
        score += grantMemberBenefitWithinOut;
        double ancillaryShareMemberBenefitRadarOut = VTSMemberBenefitCalc.ancillaryShareMemberBenefitRadar((double) units * 2.98 + 6.9, (double) units * 2.49 + 1.9);
        score += (long) ancillaryShareMemberBenefitRadarOut;
        String digestMemberBenefitUpliftOut = VTSMemberBenefitMapper.digestMemberBenefitUplift(units * 6L + 6L, caseId + "-b");
        notes = notes + ("," + digestMemberBenefitUpliftOut);
        long absorbMemberBenefitBeltWeightOut = VTSMemberBenefitHandler.absorbMemberBenefitBeltWeight(caseId + "-d", units * 8L + 37L, units * 8L + 26L);
        score += absorbMemberBenefitBeltWeightOut;
        try {
            long roundedPriceMemberBenefitOut = VTSMemberBenefit.roundedPriceMemberBenefit(1715L, 1701L, true);
            score += roundedPriceMemberBenefitOut;
            rec = rec.on("use", 31551L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downFareQuote = ticketingFacade.handleFareQuote(caseId, units + 4L);
            notes = notes + ("|" + downFareQuote);
        }
        return caseId + ":memberbenefit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleFareQuote(caseId, units) moved behind the facade
}
