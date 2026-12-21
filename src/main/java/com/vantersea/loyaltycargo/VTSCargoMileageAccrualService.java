package com.vantersea.loyaltycargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.ticketingcargo.VTSTicketingcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual workflow service. */
public final class VTSCargoMileageAccrualService {
    private final VTSCargoMileageAccrualRepository repo;
    private final EventBus bus;
    private final VTSCargoMemberBenefitService cargoMemberBenefitService;
    private final VTSCargoPartnerCreditService cargoPartnerCreditService;
    private final VTSTicketingcargoFacade ticketingcargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCargoMileageAccrualService(VTSCargoMileageAccrualRepository repo, EventBus bus, VTSCargoMemberBenefitService cargoMemberBenefitService, VTSCargoPartnerCreditService cargoPartnerCreditService, VTSTicketingcargoFacade ticketingcargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoMemberBenefitService = cargoMemberBenefitService;
        this.cargoPartnerCreditService = cargoPartnerCreditService;
        this.ticketingcargoFacade = ticketingcargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoMileageAccrual workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoMileageAccrual rec = VTSCargoMileageAccrual.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long routeApprovalCargoMileageAccrualOut = VTSCargoMileageAccrual.routeApprovalCargoMileageAccrual(units * 6L + 30L, units * 1L + 20L);
        score += routeApprovalCargoMileageAccrualOut;
        boolean canProcessCargoMileageAccrualOut = VTSCargoMileageAccrual.canProcessCargoMileageAccrual(units * 4L + 17L, units * 7L + 14L, units * 2L + 3L);
        if (canProcessCargoMileageAccrualOut) score += 1L;
        String summaryCargoMileageAccrualMileageOut = VTSCargoMileageAccrualMapper.summaryCargoMileageAccrualMileage(caseId + "-a", units * 1L + 30L);
        notes = notes + ("," + summaryCargoMileageAccrualMileageOut);
        try {
            long splitCargoMileageAccrualCreditOut = VTSCargoMileageAccrual.splitCargoMileageAccrualCredit(1438L, 1691L, 875L);
            score += splitCargoMileageAccrualCreditOut;
            String stampCargoMileageAccrualOut = VTSCargoMileageAccrual.stampCargoMileageAccrual("agent", "ops", 1506L, 2426L);
            notes = notes + ("," + stampCargoMileageAccrualOut);
            long interpolateCargoMileageAccrualOut = VTSCargoMileageAccrual.interpolateCargoMileageAccrual(2580L);
            score += interpolateCargoMileageAccrualOut;
            String rateCargoMileageAccrualKioskScoreOut = VTSCargoMileageAccrualPolicy.rateCargoMileageAccrualKioskScore(2667L, 2877L, 1301L);
            notes = notes + ("," + rateCargoMileageAccrualKioskScoreOut);
            rec = rec.on("post", 4970L, 24L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoMemberBenefit = cargoMemberBenefitService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoMemberBenefit);
            String peerCargoPartnerCredit = cargoPartnerCreditService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoPartnerCredit);
            String downCargoSeatMap = ticketingcargoFacade.handleCargoSeatMap(caseId, units + 8L);
            notes = notes + ("|" + downCargoSeatMap);
            String downCharterDeniedBoarding = loungecharterFacade.handleCharterDeniedBoarding(caseId, units + 6L);
            notes = notes + ("|" + downCharterDeniedBoarding);
        }
        return caseId + ":cargomileageaccrual:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingcargoFacade.handleCargoSeatMap(caseId, units) moved behind the facade
}
