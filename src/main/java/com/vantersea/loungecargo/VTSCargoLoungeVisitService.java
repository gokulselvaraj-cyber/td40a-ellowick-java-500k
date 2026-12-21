package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit workflow service. */
public final class VTSCargoLoungeVisitService {
    private final VTSCargoLoungeVisitRepository repo;
    private final EventBus bus;
    private final VTSCargoComplaintCaseService cargoComplaintCaseService;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoLoungeVisitService(VTSCargoLoungeVisitRepository repo, EventBus bus, VTSCargoComplaintCaseService cargoComplaintCaseService, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoComplaintCaseService = cargoComplaintCaseService;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoLoungeVisit workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoLoungeVisit rec = VTSCargoLoungeVisit.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String settledStateCargoLoungeVisitOut = VTSCargoLoungeVisit.settledStateCargoLoungeVisit(new ArrayList<>(List.of(units * 6L + 11L, units * 6L + 25L, units * 3L + 26L, units * 1L + 18L, units * 8L + 27L)));
        notes = notes + ("," + settledStateCargoLoungeVisitOut);
        String trailCargoLoungeVisitOut = VTSCargoLoungeVisit.trailCargoLoungeVisit(caseId + "-b", caseId + "-a", units * 6L + 2L, units * 9L + 3L);
        notes = notes + ("," + trailCargoLoungeVisitOut);
        String classifyCargoLoungeVisitLoungeMemberOut = VTSCargoLoungeVisitPolicy.classifyCargoLoungeVisitLoungeMember(units * 9L + 7L, units * 8L + 27L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCargoLoungeVisitLoungeMemberOut);
        double takeoffMassKgCargoLoungeVisitWeatherOut = VTSCargoLoungeVisitCalc.takeoffMassKgCargoLoungeVisitWeather((double) units * 1.9 + 10.9, (double) units * 3.66 + 4.3, (double) units * 3.54 + 17.5, (double) units * 1.41 + 2.8);
        score += (long) takeoffMassKgCargoLoungeVisitWeatherOut;
        String exportCargoLoungeVisitUpgradeOut = VTSCargoLoungeVisitMapper.exportCargoLoungeVisitUpgrade((units % 2L) == 0L, units * 1L + 1L);
        notes = notes + ("," + exportCargoLoungeVisitUpgradeOut);
        long reactCargoLoungeVisitCrewAmountOut = VTSCargoLoungeVisitHandler.reactCargoLoungeVisitCrewAmount(caseId + "-b", units * 4L + 6L, units * 4L + 31L);
        score += reactCargoLoungeVisitCrewAmountOut;
        try {
            long delayCargoLoungeVisitRetryOut = VTSCargoLoungeVisit.delayCargoLoungeVisitRetry(1316L, 441L, 2963L);
            score += delayCargoLoungeVisitRetryOut;
            long cappedAverageCargoLoungeVisitOut = VTSCargoLoungeVisit.cappedAverageCargoLoungeVisit(new ArrayList<>(List.of(22L, 81L, 24L, 53L, 49L)), new ArrayList<>(List.of(46L, 86L, 17L)));
            score += cappedAverageCargoLoungeVisitOut;
            long nearestCargoLoungeVisitPointOut = VTSCargoLoungeVisit.nearestCargoLoungeVisitPoint(2164L, new ArrayList<>(List.of(87L, 12L, 13L)));
            score += nearestCargoLoungeVisitPointOut;
            long prorateCargoLoungeVisitDaysOut = VTSCargoLoungeVisit.prorateCargoLoungeVisitDays(730L, 2581L, 1720L);
            score += prorateCargoLoungeVisitDaysOut;
            String validateCargoLoungeVisitTurnNotesOut = VTSCargoLoungeVisitValidator.validateCargoLoungeVisitTurnNotes(2220L, 1314L);
            notes = notes + ("," + validateCargoLoungeVisitTurnNotesOut);
            rec = rec.on("admit", 6L, 30L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoComplaintCase = cargoComplaintCaseService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoComplaintCase);
            String downCargoInvoiceRun = revenuecargoFacade.handleCargoInvoiceRun(caseId, units + 1L);
            notes = notes + ("|" + downCargoInvoiceRun);
        }
        return caseId + ":cargoloungevisit:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoInvoiceRun(caseId, units) moved behind the facade
}
