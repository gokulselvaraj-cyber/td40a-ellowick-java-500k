package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit workflow service. */
public final class VTSCargoPartnerCreditService {
    private final VTSCargoPartnerCreditRepository repo;
    private final EventBus bus;
    private final VTSCargoMemberBenefitService cargoMemberBenefitService;
    private final VTSTicketingcargoFacade ticketingcargoFacade;

    public VTSCargoPartnerCreditService(VTSCargoPartnerCreditRepository repo, EventBus bus, VTSCargoMemberBenefitService cargoMemberBenefitService, VTSTicketingcargoFacade ticketingcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoMemberBenefitService = cargoMemberBenefitService;
        this.ticketingcargoFacade = ticketingcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoPartnerCredit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoPartnerCredit rec = VTSCargoPartnerCredit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bandIndexCargoPartnerCreditOut = VTSCargoPartnerCredit.bandIndexCargoPartnerCredit(units * 6L + 35L, new ArrayList<>(List.of(units * 5L + 15L, units * 4L + 40L, units * 5L + 36L, units * 3L + 24L)));
        score += bandIndexCargoPartnerCreditOut;
        String auditCargoPartnerCreditOut = VTSCargoPartnerCredit.auditCargoPartnerCredit(caseId + "-a", caseId + "-c", units * 8L + 6L, units * 4L + 3L);
        notes = notes + ("," + auditCargoPartnerCreditOut);
        String classifyCargoPartnerCreditCabinScoreOut = VTSCargoPartnerCreditPolicy.classifyCargoPartnerCreditCabinScore(units * 9L + 18L, units * 4L + 13L, units * 5L + 7L);
        notes = notes + ("," + classifyCargoPartnerCreditCabinScoreOut);
        double takeoffMassKgCargoPartnerCreditBlockOut = VTSCargoPartnerCreditCalc.takeoffMassKgCargoPartnerCreditBlock((double) units * 3.06 + 13.5, (double) units * 2.14 + 23.7, (double) units * 3.32 + 26.7, (double) units * 1.47 + 20.8);
        score += (long) takeoffMassKgCargoPartnerCreditBlockOut;
        String summaryCargoPartnerCreditRampOut = VTSCargoPartnerCreditMapper.summaryCargoPartnerCreditRamp(caseId + "-d", units * 4L + 2L);
        notes = notes + ("," + summaryCargoPartnerCreditRampOut);
        try {
            long splitCargoPartnerCreditLevyOut = VTSCargoPartnerCredit.splitCargoPartnerCreditLevy(305L, 2150L, 2960L);
            score += splitCargoPartnerCreditLevyOut;
            long decayedCargoPartnerCreditBalanceOut = VTSCargoPartnerCredit.decayedCargoPartnerCreditBalance(1207L, 489L);
            score += decayedCargoPartnerCreditBalanceOut;
            long rankCargoPartnerCreditOut = VTSCargoPartnerCredit.rankCargoPartnerCredit(2843L, 733L, 2204L, false);
            score += rankCargoPartnerCreditOut;
            long interpolateCargoPartnerCreditOut = VTSCargoPartnerCredit.interpolateCargoPartnerCredit(2437L);
            score += interpolateCargoPartnerCreditOut;
            long inspectCargoPartnerCreditTailMaskOut = VTSCargoPartnerCreditValidator.inspectCargoPartnerCreditTailMask(1848L, 2567L);
            score += inspectCargoPartnerCreditTailMaskOut;
            boolean handleCargoPartnerCreditKioskAcceptsOut = VTSCargoPartnerCreditHandler.handleCargoPartnerCreditKioskAccepts("dispute", 93L, 1355L);
            if (handleCargoPartnerCreditKioskAcceptsOut) score += 1L;
            rec = rec.on("validate", 18579L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoMemberBenefit = cargoMemberBenefitService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoMemberBenefit);
            String downCargoAncillarySale = ticketingcargoFacade.handleCargoAncillarySale(caseId, units + 2L);
            notes = notes + ("|" + downCargoAncillarySale);
        }
        return caseId + ":cargopartnercredit:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoAncillarySale(caseId, units) moved behind the facade
}
