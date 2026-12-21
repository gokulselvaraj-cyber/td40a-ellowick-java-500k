package com.vantersea.ticketingcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract workflow service. */
public final class VTSCargoGroupContractService {
    private final VTSCargoGroupContractRepository repo;
    private final EventBus bus;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCargoGroupContractService(VTSCargoGroupContractRepository repo, EventBus bus, VTSMaintenancecargoFacade maintenancecargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.maintenancecargoFacade = maintenancecargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoGroupContract workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoGroupContract rec = VTSCargoGroupContract.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long pointsLoadingCargoGroupContractOut = VTSCargoGroupContract.pointsLoadingCargoGroupContract(units * 8L + 12L, units * 6L + 26L);
        score += pointsLoadingCargoGroupContractOut;
        long ageCargoGroupContractOut = VTSCargoGroupContract.ageCargoGroupContract(units * 1L + 8L, units * 5L + 7L);
        score += ageCargoGroupContractOut;
        String classifyCargoGroupContractPalletMemberOut = VTSCargoGroupContractPolicy.classifyCargoGroupContractPalletMember(units * 9L + 39L, units * 7L + 10L, (units % 2L) == 0L);
        notes = notes + ("," + classifyCargoGroupContractPalletMemberOut);
        String viewCargoGroupContractCouponOut = VTSCargoGroupContractMapper.viewCargoGroupContractCoupon(units * 6L + 4L, units * 1L + 30L);
        notes = notes + ("," + viewCargoGroupContractCouponOut);
        try {
            long trendCargoGroupContractOutlookOut = VTSCargoGroupContract.trendCargoGroupContractOutlook(new ArrayList<>(List.of(52L, 87L, 33L)), 2630L);
            score += trendCargoGroupContractOutlookOut;
            long unmatchedCargoGroupContractOut = VTSCargoGroupContract.unmatchedCargoGroupContract(new ArrayList<>(List.of(52L, 1L, 80L, 25L)), new ArrayList<>(List.of(63L, 77L, 89L, 89L, 62L)), 1428L);
            score += unmatchedCargoGroupContractOut;
            String respondCargoGroupContractCabinStrictOut = VTSCargoGroupContractHandler.respondCargoGroupContractCabinStrict("apron", 1622L, 51L);
            notes = notes + ("," + respondCargoGroupContractCabinStrictOut);
            rec = rec.on("sign", 12157L, 23L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_TICKET_VOIDED, caseId + ":" + score);
        if (units < 22L) {
            String downCargoDefectReport = maintenancecargoFacade.handleCargoDefectReport(caseId, units + 2L);
            notes = notes + ("|" + downCargoDefectReport);
            String downCharterLoungeVisit = loungecharterFacade.handleCharterLoungeVisit(caseId, units + 5L);
            notes = notes + ("|" + downCharterLoungeVisit);
        }
        return caseId + ":cargogroupcontract:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecargoFacade.handleCargoDefectReport(caseId, units) moved behind the facade
}
