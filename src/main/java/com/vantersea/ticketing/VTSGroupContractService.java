package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** GroupContract workflow service. */
public final class VTSGroupContractService {
    private final VTSGroupContractRepository repo;
    private final EventBus bus;
    private final VTSMaintenanceFacade maintenanceFacade;
    private final VTSLoungecargoFacade loungecargoFacade;

    public VTSGroupContractService(VTSGroupContractRepository repo, EventBus bus, VTSMaintenanceFacade maintenanceFacade, VTSLoungecargoFacade loungecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.maintenanceFacade = maintenanceFacade;
        this.loungecargoFacade = loungecargoFacade;
    }

    public String process(String caseId, long units) {
        // GroupContract workflow: derive, validate rules, persist, publish, hand over downstream
        VTSGroupContract rec = VTSGroupContract.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long splitGroupContractFeeOut = VTSGroupContract.splitGroupContractFee(units * 4L + 25L, units * 5L + 23L, units * 3L + 14L);
        score += splitGroupContractFeeOut;
        long rankGroupContractOut = VTSGroupContract.rankGroupContract(units * 7L + 1L, units * 4L + 35L, units * 9L + 39L, (units % 2L) == 0L);
        score += rankGroupContractOut;
        long windowGroupContractMeanOut = VTSGroupContract.windowGroupContractMean(new ArrayList<>(List.of(units * 5L + 19L, units * 7L + 15L, units * 5L + 32L, units * 7L + 23L, units * 9L + 32L)), units * 5L + 21L);
        score += windowGroupContractMeanOut;
        String classifyGroupContractTowScoreOut = VTSGroupContractPolicy.classifyGroupContractTowScore(units * 1L + 19L, units * 9L + 27L, units * 4L + 39L);
        notes = notes + ("," + classifyGroupContractTowScoreOut);
        double reserveFuelKgGroupContractMealOut = VTSGroupContractCalc.reserveFuelKgGroupContractMeal((double) units * 3.56 + 3.0, (double) units * 2.18 + 9.4, (double) units * 3.44 + 9.0);
        score += (long) reserveFuelKgGroupContractMealOut;
        String exportGroupContractApronOut = VTSGroupContractMapper.exportGroupContractApron(units * 3L + 2L, units * 2L + 40L, units * 5L + 15L);
        notes = notes + ("," + exportGroupContractApronOut);
        long absorbGroupContractSlotWeightOut = VTSGroupContractHandler.absorbGroupContractSlotWeight(caseId + "-a", units * 5L + 10L, units * 8L + 39L);
        score += absorbGroupContractSlotWeightOut;
        try {
            long trendGroupContractOutlookOut = VTSGroupContract.trendGroupContractOutlook(new ArrayList<>(List.of(66L, 22L, 30L)), 197L);
            score += trendGroupContractOutlookOut;
            String inspectGroupContractSectorNotesOut = VTSGroupContractValidator.inspectGroupContractSectorNotes(567L, 2443L);
            notes = notes + ("," + inspectGroupContractSectorNotesOut);
            rec = rec.on("sign", 66L, 21L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downAirworthinessCheck = maintenanceFacade.handleAirworthinessCheck(caseId, units + 8L);
            notes = notes + ("|" + downAirworthinessCheck);
            String downCargoSpecialAssistance = loungecargoFacade.handleCargoSpecialAssistance(caseId, units + 3L);
            notes = notes + ("|" + downCargoSpecialAssistance);
        }
        return caseId + ":groupcontract:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleAirworthinessCheck(caseId, units) moved behind the facade
}
