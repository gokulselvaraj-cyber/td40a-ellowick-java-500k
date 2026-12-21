package com.vantersea.ticketingcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenancecharter.VTSMaintenancecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract workflow service. */
public final class VTSCharterGroupContractService {
    private final VTSCharterGroupContractRepository repo;
    private final EventBus bus;
    private final VTSMaintenancecharterFacade maintenancecharterFacade;

    public VTSCharterGroupContractService(VTSCharterGroupContractRepository repo, EventBus bus, VTSMaintenancecharterFacade maintenancecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.maintenancecharterFacade = maintenancecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterGroupContract workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterGroupContract rec = VTSCharterGroupContract.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCharterGroupContractChargeOut = VTSCharterGroupContract.ladderCharterGroupContractCharge(units * 7L + 24L, units * 2L + 19L);
        score += ladderCharterGroupContractChargeOut;
        long accrueLateCharterGroupContractOut = VTSCharterGroupContract.accrueLateCharterGroupContract(units * 9L + 20L, units * 6L + 21L);
        score += accrueLateCharterGroupContractOut;
        double loadFactorPctCharterGroupContractHoldOut = VTSCharterGroupContractCalc.loadFactorPctCharterGroupContractHold((double) units * 1.02 + 19.6, (double) units * 2.87 + 16.8);
        score += (long) loadFactorPctCharterGroupContractHoldOut;
        String summaryCharterGroupContractCrewOut = VTSCharterGroupContractMapper.summaryCharterGroupContractCrew(units * 1L + 24L, units * 8L + 33L);
        notes = notes + ("," + summaryCharterGroupContractCrewOut);
        long receiveCharterGroupContractDispatchAmountOut = VTSCharterGroupContractHandler.receiveCharterGroupContractDispatchAmount(caseId + "-d", units * 6L + 33L, units * 8L + 25L);
        score += receiveCharterGroupContractDispatchAmountOut;
        try {
            String hysteresisCharterGroupContractOut = VTSCharterGroupContract.hysteresisCharterGroupContract(1287L, "ops");
            notes = notes + ("," + hysteresisCharterGroupContractOut);
            long forecastCharterGroupContractRecentOut = VTSCharterGroupContract.forecastCharterGroupContractRecent(new ArrayList<>(List.of(86L, 46L, 46L, 18L)));
            score += forecastCharterGroupContractRecentOut;
            long trimmedAverageCharterGroupContractOut = VTSCharterGroupContract.trimmedAverageCharterGroupContract(new ArrayList<>(List.of(15L, 31L, 85L, 9L)), new ArrayList<>(List.of(2L, 14L, 64L, 58L)));
            score += trimmedAverageCharterGroupContractOut;
            long splitCharterGroupContractFeeOut = VTSCharterGroupContract.splitCharterGroupContractFee(1793L, 557L, 2096L);
            score += splitCharterGroupContractFeeOut;
            String judgeCharterGroupContractSectorOut = VTSCharterGroupContractPolicy.judgeCharterGroupContractSector(2814L, 660L, 2897L);
            notes = notes + ("," + judgeCharterGroupContractSectorOut);
            rec = rec.on("sign", 22853L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterWorkPackage = maintenancecharterFacade.handleCharterWorkPackage(caseId, units + 2L);
            notes = notes + ("|" + downCharterWorkPackage);
        }
        return caseId + ":chartergroupcontract:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenancecharterFacade.handleCharterWorkPackage(caseId, units) moved behind the facade
}
