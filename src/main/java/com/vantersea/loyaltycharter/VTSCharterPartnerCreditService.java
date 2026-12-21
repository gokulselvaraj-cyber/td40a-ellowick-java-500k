package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit workflow service. */
public final class VTSCharterPartnerCreditService {
    private final VTSCharterPartnerCreditRepository repo;
    private final EventBus bus;
    private final VTSCharterMemberBenefitService charterMemberBenefitService;
    private final VTSTicketingcharterFacade ticketingcharterFacade;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterPartnerCreditService(VTSCharterPartnerCreditRepository repo, EventBus bus, VTSCharterMemberBenefitService charterMemberBenefitService, VTSTicketingcharterFacade ticketingcharterFacade, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterMemberBenefitService = charterMemberBenefitService;
        this.ticketingcharterFacade = ticketingcharterFacade;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterPartnerCredit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterPartnerCredit rec = VTSCharterPartnerCredit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCharterPartnerCreditChargeOut = VTSCharterPartnerCredit.ladderCharterPartnerCreditCharge(units * 5L + 36L, units * 8L + 35L);
        score += ladderCharterPartnerCreditChargeOut;
        double crewDutyHoursCharterPartnerCreditTowOut = VTSCharterPartnerCreditCalc.crewDutyHoursCharterPartnerCreditTow((double) units * 2.62 + 24.1, (double) units * 3.02 + 15.7, (double) units * 1.16 + 9.4);
        score += (long) crewDutyHoursCharterPartnerCreditTowOut;
        String labelCharterPartnerCreditSlottingOut = VTSCharterPartnerCreditMapper.labelCharterPartnerCreditSlotting((double) units * 2.1 + 12.9, units * 6L + 10L);
        notes = notes + ("," + labelCharterPartnerCreditSlottingOut);
        try {
            long prorateCharterPartnerCreditDaysOut = VTSCharterPartnerCredit.prorateCharterPartnerCreditDays(138L, 1615L, 1088L);
            score += prorateCharterPartnerCreditDaysOut;
            long steadyBandCharterPartnerCreditOut = VTSCharterPartnerCredit.steadyBandCharterPartnerCredit(1804L, 1753L);
            score += steadyBandCharterPartnerCreditOut;
            long compoundCharterPartnerCreditPenaltyOut = VTSCharterPartnerCredit.compoundCharterPartnerCreditPenalty(688L, 704L);
            score += compoundCharterPartnerCreditPenaltyOut;
            long averageCharterPartnerCreditWeightedOut = VTSCharterPartnerCredit.averageCharterPartnerCreditWeighted(new ArrayList<>(List.of(17L, 47L, 89L)), new ArrayList<>(List.of(72L, 20L, 51L, 57L)));
            score += averageCharterPartnerCreditWeightedOut;
            String handleCharterPartnerCreditFuelStrictOut = VTSCharterPartnerCreditHandler.handleCharterPartnerCreditFuelStrict("pay", 2651L, 17L);
            notes = notes + ("," + handleCharterPartnerCreditFuelStrictOut);
            rec = rec.on("validate", 19544L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterMemberBenefit = charterMemberBenefitService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterMemberBenefit);
            String downCharterBooking = ticketingcharterFacade.handleCharterBooking(caseId, units + 6L);
            notes = notes + ("|" + downCharterBooking);
            String downCharterWeatherBrief = controlcharterFacade.handleCharterWeatherBrief(caseId, units + 3L);
            notes = notes + ("|" + downCharterWeatherBrief);
        }
        return caseId + ":charterpartnercredit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterBooking(caseId, units) moved behind the facade
}
