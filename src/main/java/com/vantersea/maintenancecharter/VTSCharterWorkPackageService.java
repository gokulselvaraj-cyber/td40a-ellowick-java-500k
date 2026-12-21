package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage workflow service. */
public final class VTSCharterWorkPackageService {
    private final VTSCharterWorkPackageRepository repo;
    private final EventBus bus;
    private final VTSCharterDefectReportService charterDefectReportService;
    private final VTSCharterHangarSlotService charterHangarSlotService;
    private final VTSControlcharterFacade controlcharterFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterWorkPackageService(VTSCharterWorkPackageRepository repo, EventBus bus, VTSCharterDefectReportService charterDefectReportService, VTSCharterHangarSlotService charterHangarSlotService, VTSControlcharterFacade controlcharterFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDefectReportService = charterDefectReportService;
        this.charterHangarSlotService = charterHangarSlotService;
        this.controlcharterFacade = controlcharterFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterWorkPackage workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterWorkPackage rec = VTSCharterWorkPackage.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long ladderCharterWorkPackageChargeOut = VTSCharterWorkPackage.ladderCharterWorkPackageCharge(units * 4L + 21L, units * 7L + 38L);
        score += ladderCharterWorkPackageChargeOut;
        long steadyBandCharterWorkPackageOut = VTSCharterWorkPackage.steadyBandCharterWorkPackage(units * 9L + 29L, units * 4L + 1L);
        score += steadyBandCharterWorkPackageOut;
        long backoffCharterWorkPackageOut = VTSCharterWorkPackage.backoffCharterWorkPackage(units * 7L + 39L, units * 6L + 40L, units * 5L + 26L);
        score += backoffCharterWorkPackageOut;
        long screenCharterWorkPackageUpgradeErrorsOut = VTSCharterWorkPackageValidator.screenCharterWorkPackageUpgradeErrors((double) units * 0.9 + 12.2, units * 4L + 22L);
        score += screenCharterWorkPackageUpgradeErrorsOut;
        String decideCharterWorkPackageDeiceScoreOut = VTSCharterWorkPackagePolicy.decideCharterWorkPackageDeiceScore(units * 9L + 1L, units * 3L + 17L, units * 5L + 38L);
        notes = notes + ("," + decideCharterWorkPackageDeiceScoreOut);
        double loadFactorPctCharterWorkPackageFareOut = VTSCharterWorkPackageCalc.loadFactorPctCharterWorkPackageFare((double) units * 1.67 + 26.8, (double) units * 1.35 + 28.2);
        score += (long) loadFactorPctCharterWorkPackageFareOut;
        String digestCharterWorkPackageTaxiOut = VTSCharterWorkPackageMapper.digestCharterWorkPackageTaxi((double) units * 2.3 + 15.6, (units % 2L) == 1L);
        notes = notes + ("," + digestCharterWorkPackageTaxiOut);
        try {
            long carryOverCharterWorkPackageOut = VTSCharterWorkPackage.carryOverCharterWorkPackage(1866L, 1661L, 2770L);
            score += carryOverCharterWorkPackageOut;
            long smoothCharterWorkPackageDemandOut = VTSCharterWorkPackage.smoothCharterWorkPackageDemand(new ArrayList<>(List.of(21L, 86L, 68L, 16L, 48L)));
            score += smoothCharterWorkPackageDemandOut;
            rec = rec.on("open", 58L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDefectReport = charterDefectReportService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCharterDefectReport);
            String peerCharterHangarSlot = charterHangarSlotService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterHangarSlot);
            String downCharterDutyLog = controlcharterFacade.handleCharterDutyLog(caseId, units + 2L);
            notes = notes + ("|" + downCharterDutyLog);
            String downCharterComplaintCase = loungecharterFacade.handleCharterComplaintCase(caseId, units + 3L);
            notes = notes + ("|" + downCharterComplaintCase);
        }
        return caseId + ":charterworkpackage:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterDutyLog(caseId, units) moved behind the facade
}
