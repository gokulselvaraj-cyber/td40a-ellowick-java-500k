package com.vantersea.loyaltycharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.ticketingcharter.VTSTicketingcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption workflow service. */
public final class VTSCharterAwardRedemptionService {
    private final VTSCharterAwardRedemptionRepository repo;
    private final EventBus bus;
    private final VTSCharterPartnerCreditService charterPartnerCreditService;
    private final VTSTicketingcharterFacade ticketingcharterFacade;

    public VTSCharterAwardRedemptionService(VTSCharterAwardRedemptionRepository repo, EventBus bus, VTSCharterPartnerCreditService charterPartnerCreditService, VTSTicketingcharterFacade ticketingcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterPartnerCreditService = charterPartnerCreditService;
        this.ticketingcharterFacade = ticketingcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterAwardRedemption workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterAwardRedemption rec = VTSCharterAwardRedemption.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long dominantCharterAwardRedemptionLineOut = VTSCharterAwardRedemption.dominantCharterAwardRedemptionLine(new ArrayList<>(List.of(units * 9L + 35L, units * 1L + 13L, units * 8L + 3L, units * 5L + 36L, units * 3L + 23L)), new ArrayList<>(List.of(units * 4L + 30L, units * 3L + 19L, units * 7L + 27L, units * 3L + 4L, units * 3L + 37L)));
        score += dominantCharterAwardRedemptionLineOut;
        long countOverCharterAwardRedemptionOut = VTSCharterAwardRedemption.countOverCharterAwardRedemption(new ArrayList<>(List.of(units * 2L + 4L, units * 8L + 31L, units * 8L + 20L, units * 3L + 21L)), units * 2L + 6L);
        score += countOverCharterAwardRedemptionOut;
        String routeCharterAwardRedemptionGalleyOut = VTSCharterAwardRedemptionPolicy.routeCharterAwardRedemptionGalley(units * 6L + 35L, units * 7L + 23L, units * 2L + 9L);
        notes = notes + ("," + routeCharterAwardRedemptionGalleyOut);
        String labelCharterAwardRedemptionRerouteOut = VTSCharterAwardRedemptionMapper.labelCharterAwardRedemptionReroute(units * 4L + 24L, (units % 2L) == 1L);
        notes = notes + ("," + labelCharterAwardRedemptionRerouteOut);
        try {
            long fairShareCharterAwardRedemptionOut = VTSCharterAwardRedemption.fairShareCharterAwardRedemption(2003L, 2053L);
            score += fairShareCharterAwardRedemptionOut;
            long delayCharterAwardRedemptionRetryOut = VTSCharterAwardRedemption.delayCharterAwardRedemptionRetry(442L, 1448L, 2276L);
            score += delayCharterAwardRedemptionRetryOut;
            long inspectCharterAwardRedemptionTaxiMaskOut = VTSCharterAwardRedemptionValidator.inspectCharterAwardRedemptionTaxiMask(567L, 442L);
            score += inspectCharterAwardRedemptionTaxiMaskOut;
            rec = rec.on("ticket", 23201L, 20L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterPartnerCredit = charterPartnerCreditService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterPartnerCredit);
            String downCharterFareQuote = ticketingcharterFacade.handleCharterFareQuote(caseId, units + 4L);
            notes = notes + ("|" + downCharterFareQuote);
        }
        return caseId + ":charterawardredemption:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcharterFacade.handleCharterFareQuote(caseId, units) moved behind the facade
}
