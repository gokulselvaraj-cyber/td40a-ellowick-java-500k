package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.ticketing.VTSTicketingFacade;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit workflow service. */
public final class VTSPartnerCreditService {
    private final VTSPartnerCreditRepository repo;
    private final EventBus bus;
    private final VTSMemberBenefitService memberBenefitService;
    private final VTSTicketingFacade ticketingFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSPartnerCreditService(VTSPartnerCreditRepository repo, EventBus bus, VTSMemberBenefitService memberBenefitService, VTSTicketingFacade ticketingFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.memberBenefitService = memberBenefitService;
        this.ticketingFacade = ticketingFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // PartnerCredit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSPartnerCredit rec = VTSPartnerCredit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long parityPartnerCreditOut = VTSPartnerCredit.parityPartnerCredit(units * 6L + 18L);
        score += parityPartnerCreditOut;
        String stampPartnerCreditOut = VTSPartnerCredit.stampPartnerCredit(caseId + "-c", caseId + "-a", units * 7L + 23L, units * 6L + 10L);
        notes = notes + ("," + stampPartnerCreditOut);
        String inspectPartnerCreditUpgradeNotesOut = VTSPartnerCreditValidator.inspectPartnerCreditUpgradeNotes((double) units * 0.81 + 17.0, units * 6L + 27L);
        notes = notes + ("," + inspectPartnerCreditUpgradeNotesOut);
        double tripFuelKgPartnerCreditUpliftTowOut = VTSPartnerCreditCalc.tripFuelKgPartnerCreditUpliftTow((double) units * 1.6 + 16.0, (double) units * 0.54 + 29.0, (double) units * 1.52 + 2.1, (double) units * 2.93 + 17.9);
        score += (long) tripFuelKgPartnerCreditUpliftTowOut;
        String snapshotPartnerCreditApronOut = VTSPartnerCreditMapper.snapshotPartnerCreditApron(caseId + "-c", units * 1L + 13L, (double) units * 3.45 + 9.8);
        notes = notes + ("," + snapshotPartnerCreditApronOut);
        long respondPartnerCreditMealAmountOut = VTSPartnerCreditHandler.respondPartnerCreditMealAmount(caseId + "-d", units * 4L + 19L, units * 7L + 26L);
        score += respondPartnerCreditMealAmountOut;
        try {
            boolean enforcePartnerCreditLimitOut = VTSPartnerCredit.enforcePartnerCreditLimit(40.1, 119.5, 40.8);
            if (enforcePartnerCreditLimitOut) score += 1L;
            long countOverPartnerCreditOut = VTSPartnerCredit.countOverPartnerCredit(new ArrayList<>(List.of(18L, 13L, 8L, 7L, 78L)), 1514L);
            score += countOverPartnerCreditOut;
            long netDifferencePartnerCreditOut = VTSPartnerCredit.netDifferencePartnerCredit(new ArrayList<>(List.of(73L, 13L, 85L, 52L)), new ArrayList<>(List.of(44L, 67L, 45L, 56L)), 2682L);
            score += netDifferencePartnerCreditOut;
            rec = rec.on("validate", 4384L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_MEMBER_UPGRADED, caseId + ":" + score);
        if (units < 22L) {
            String peerMemberBenefit = memberBenefitService.process(caseId, units + 9L);
            notes = notes + ("|" + peerMemberBenefit);
            String downETicket = ticketingFacade.handleETicket(caseId, units + 8L);
            notes = notes + ("|" + downETicket);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 2L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":partnercredit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleETicket(caseId, units) moved behind the facade
}
