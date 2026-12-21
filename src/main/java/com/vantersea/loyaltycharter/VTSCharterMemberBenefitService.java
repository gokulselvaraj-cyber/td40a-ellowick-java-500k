package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit workflow service. */
public final class VTSCharterMemberBenefitService {
    private final VTSCharterMemberBenefitRepository repo;
    private final EventBus bus;
    private final VTSTicketingcharterFacade ticketingcharterFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterMemberBenefitService(VTSCharterMemberBenefitRepository repo, EventBus bus, VTSTicketingcharterFacade ticketingcharterFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.ticketingcharterFacade = ticketingcharterFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterMemberBenefit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterMemberBenefit rec = VTSCharterMemberBenefit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        double delayCompensationCharterMemberBenefitDeiceOut = VTSCharterMemberBenefitCalc.delayCompensationCharterMemberBenefitDeice((double) units * 2.67 + 25.0, (double) units * 3.52 + 14.6, (double) units * 1.44 + 8.0, (double) units * 0.9 + 7.1, (double) units * 3.74 + 11.2);
        score += (long) delayCompensationCharterMemberBenefitDeiceOut;
        try {
            long discountCharterMemberBenefitOut = VTSCharterMemberBenefit.discountCharterMemberBenefit(2611L, 204L, true);
            score += discountCharterMemberBenefitOut;
            long carryOverCharterMemberBenefitOut = VTSCharterMemberBenefit.carryOverCharterMemberBenefit(1383L, 2983L, 1932L);
            score += carryOverCharterMemberBenefitOut;
            long ladderCharterMemberBenefitChargeOut = VTSCharterMemberBenefit.ladderCharterMemberBenefitCharge(2414L, 1381L);
            score += ladderCharterMemberBenefitChargeOut;
            String stampCharterMemberBenefitOut = VTSCharterMemberBenefit.stampCharterMemberBenefit("desk", "desk", 2041L, 396L);
            notes = notes + ("," + stampCharterMemberBenefitOut);
            long apportionCharterMemberBenefitOut = VTSCharterMemberBenefit.apportionCharterMemberBenefit(2122L, 785L, 1889L);
            score += apportionCharterMemberBenefitOut;
            long trimmedAverageCharterMemberBenefitOut = VTSCharterMemberBenefit.trimmedAverageCharterMemberBenefit(new ArrayList<>(List.of(15L, 43L, 17L, 34L)), new ArrayList<>(List.of(58L, 67L, 82L, 68L)));
            score += trimmedAverageCharterMemberBenefitOut;
            rec = rec.on("use", 23329L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterAncillarySale = ticketingcharterFacade.handleCharterAncillarySale(caseId, units + 2L);
            notes = notes + ("|" + downCharterAncillarySale);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 9L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":chartermemberbenefit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterAncillarySale(caseId, units) moved behind the facade
}
