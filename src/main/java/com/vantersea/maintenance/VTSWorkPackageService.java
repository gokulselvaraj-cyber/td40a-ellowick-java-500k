package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage workflow service. */
public final class VTSWorkPackageService {
    private final VTSWorkPackageRepository repo;
    private final EventBus bus;
    private final VTSDefectReportService defectReportService;
    private final VTSHangarSlotService hangarSlotService;
    private final VTSControlFacade controlFacade;

    public VTSWorkPackageService(VTSWorkPackageRepository repo, EventBus bus, VTSDefectReportService defectReportService, VTSHangarSlotService hangarSlotService, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.defectReportService = defectReportService;
        this.hangarSlotService = hangarSlotService;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // WorkPackage workflow: derive, validate rules, persist, publish, hand over downstream
        VTSWorkPackage rec = VTSWorkPackage.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long parityWorkPackageOut = VTSWorkPackage.parityWorkPackage(units * 2L + 34L);
        score += parityWorkPackageOut;
        String classifyWorkPackageLoadOut = VTSWorkPackage.classifyWorkPackageLoad((double) units * 3.54 + 14.3, (double) units * 1.19 + 17.4, (double) units * 1.5 + 25.0);
        notes = notes + ("," + classifyWorkPackageLoadOut);
        boolean validateWorkPackagePaxOkOut = VTSWorkPackageValidator.validateWorkPackagePaxOk((double) units * 2.35 + 8.8, units * 1L + 21L);
        if (validateWorkPackagePaxOkOut) score += 1L;
        double yieldPerMileWorkPackagePushbackOut = VTSWorkPackageCalc.yieldPerMileWorkPackagePushback((double) units * 2.62 + 6.4, (double) units * 2.8 + 12.6);
        score += (long) yieldPerMileWorkPackagePushbackOut;
        String digestWorkPackageApronOut = VTSWorkPackageMapper.digestWorkPackageApron(caseId + "-d", (units % 2L) == 1L);
        notes = notes + ("," + digestWorkPackageApronOut);
        try {
            long bandIndexWorkPackageOut = VTSWorkPackage.bandIndexWorkPackage(1139L, new ArrayList<>(List.of(14L, 85L, 49L)));
            score += bandIndexWorkPackageOut;
            String windowForWorkPackageOut = VTSWorkPackage.windowForWorkPackage(558L, 0L);
            notes = notes + ("," + windowForWorkPackageOut);
            String routeWorkPackageBeltMemberOut = VTSWorkPackagePolicy.routeWorkPackageBeltMember(2530L, 327L, true);
            notes = notes + ("," + routeWorkPackageBeltMemberOut);
            String receiveWorkPackageConnectStrictOut = VTSWorkPackageHandler.receiveWorkPackageConnectStrict("sector", 2463L, 11L);
            notes = notes + ("," + receiveWorkPackageConnectStrictOut);
            rec = rec.on("open", 15857L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDefectReport = defectReportService.process(caseId, units + 9L);
            notes = notes + ("|" + peerDefectReport);
            String peerHangarSlot = hangarSlotService.process(caseId, units + 6L);
            notes = notes + ("|" + peerHangarSlot);
            String downDiversionCase = controlFacade.handleDiversionCase(caseId, units + 5L);
            notes = notes + ("|" + downDiversionCase);
        }
        return caseId + ":workpackage:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleDiversionCase(caseId, units) moved behind the facade
}
