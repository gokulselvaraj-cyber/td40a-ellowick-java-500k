package com.vantersea.loyalty;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import com.vantersea.ticketing.VTSTicketingFacade;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual workflow service. */
public final class VTSMileageAccrualService {
    private final VTSMileageAccrualRepository repo;
    private final EventBus bus;
    private final VTSPartnerCreditService partnerCreditService;
    private final VTSMemberBenefitService memberBenefitService;
    private final VTSTicketingFacade ticketingFacade;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSMileageAccrualService(VTSMileageAccrualRepository repo, EventBus bus, VTSPartnerCreditService partnerCreditService, VTSMemberBenefitService memberBenefitService, VTSTicketingFacade ticketingFacade, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.partnerCreditService = partnerCreditService;
        this.memberBenefitService = memberBenefitService;
        this.ticketingFacade = ticketingFacade;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // MileageAccrual workflow: derive, validate rules, persist, publish, hand over downstream
        VTSMileageAccrual rec = VTSMileageAccrual.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bucketMileageAccrualOut = VTSMileageAccrual.bucketMileageAccrual(units * 3L + 6L, units * 8L + 12L);
        score += bucketMileageAccrualOut;
        String settledStateMileageAccrualOut = VTSMileageAccrual.settledStateMileageAccrual(new ArrayList<>(List.of(units * 3L + 4L, units * 6L + 8L, units * 2L + 27L)));
        notes = notes + ("," + settledStateMileageAccrualOut);
        double yieldPerMileMileageAccrualTaxiOut = VTSMileageAccrualCalc.yieldPerMileMileageAccrualTaxi((double) units * 1.15 + 10.6, (double) units * 3.36 + 17.6);
        score += (long) yieldPerMileMileageAccrualTaxiOut;
        String labelMileageAccrualBeltOut = VTSMileageAccrualMapper.labelMileageAccrualBelt(caseId + "-a", units * 2L + 4L, units * 1L + 5L);
        notes = notes + ("," + labelMileageAccrualBeltOut);
        try {
            boolean checkWindowMileageAccrualOut = VTSMileageAccrual.checkWindowMileageAccrual(610L, 43L, 1140L);
            if (checkWindowMileageAccrualOut) score += 1L;
            List<Long> spreadMileageAccrualOut = VTSMileageAccrual.spreadMileageAccrual(2304L, new ArrayList<>(List.of(66L, 56L, 41L, 15L)));
            score += spreadMileageAccrualOut.get((int) 0L);
            long bandIndexMileageAccrualOut = VTSMileageAccrual.bandIndexMileageAccrual(1317L, new ArrayList<>(List.of(71L, 61L, 79L, 5L, 45L)));
            score += bandIndexMileageAccrualOut;
            String gradeMileageAccrualHoldMemberOut = VTSMileageAccrualPolicy.gradeMileageAccrualHoldMember(1846L, 1427L, false);
            notes = notes + ("," + gradeMileageAccrualHoldMemberOut);
            boolean handleMileageAccrualRadarAcceptsOut = VTSMileageAccrualHandler.handleMileageAccrualRadarAccepts("cargo", 2632L, 1704L);
            if (handleMileageAccrualRadarAcceptsOut) score += 1L;
            rec = rec.on("post", 13297L, 3L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerPartnerCredit = partnerCreditService.process(caseId, units + 9L);
            notes = notes + ("|" + peerPartnerCredit);
            String peerMemberBenefit = memberBenefitService.process(caseId, units + 4L);
            notes = notes + ("|" + peerMemberBenefit);
            String downSeatMap = ticketingFacade.handleSeatMap(caseId, units + 7L);
            notes = notes + ("|" + downSeatMap);
            String downCargoHangarSlot = maintenancecargoFacade.handleCargoHangarSlot(caseId, units + 3L);
            notes = notes + ("|" + downCargoHangarSlot);
        }
        return caseId + ":mileageaccrual:" + String.valueOf(score) + notes + "";
    }
    // retired: ticketingFacade.handleSeatMap(caseId, units) moved behind the facade
}
