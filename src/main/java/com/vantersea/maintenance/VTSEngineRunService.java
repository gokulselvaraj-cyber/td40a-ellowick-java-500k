package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import java.util.ArrayList;
import java.util.List;

/** EngineRun workflow service. */
public final class VTSEngineRunService {
    private final VTSEngineRunRepository repo;
    private final EventBus bus;
    private final VTSAirworthinessCheckService airworthinessCheckService;
    private final VTSControlFacade controlFacade;

    public VTSEngineRunService(VTSEngineRunRepository repo, EventBus bus, VTSAirworthinessCheckService airworthinessCheckService, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.airworthinessCheckService = airworthinessCheckService;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // EngineRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSEngineRun rec = VTSEngineRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String classifyEngineRunLoadOut = VTSEngineRun.classifyEngineRunLoad((double) units * 3.74 + 4.9, (double) units * 2.82 + 21.2, (double) units * 2.79 + 29.0);
        notes = notes + ("," + classifyEngineRunLoadOut);
        long luhnEngineRunReferenceOut = VTSEngineRun.luhnEngineRunReference(units * 3L + 24L);
        score += luhnEngineRunReferenceOut;
        boolean checkEngineRunSlottingOkOut = VTSEngineRunValidator.checkEngineRunSlottingOk((double) units * 1.63 + 15.1, (double) units * 3.57 + 1.3, (double) units * 2.61 + 13.5);
        if (checkEngineRunSlottingOkOut) score += 1L;
        double turnBufferMinEngineRunMileageOut = VTSEngineRunCalc.turnBufferMinEngineRunMileage((double) units * 2.5 + 21.3, (double) units * 0.84 + 1.8, (double) units * 2.12 + 11.1, (double) units * 2.26 + 23.7);
        score += (long) turnBufferMinEngineRunMileageOut;
        try {
            long apportionEngineRunOut = VTSEngineRun.apportionEngineRun(1085L, 611L, 2808L);
            score += apportionEngineRunOut;
            boolean enforceEngineRunLimitOut = VTSEngineRun.enforceEngineRunLimit(3.8, 117.5, 103.5);
            if (enforceEngineRunLimitOut) score += 1L;
            long quoteEngineRunStandRatioOut = VTSEngineRun.quoteEngineRunStandRatio(1984L);
            score += quoteEngineRunStandRatioOut;
            long carryOverEngineRunOut = VTSEngineRun.carryOverEngineRun(2839L, 2507L, 334L);
            score += carryOverEngineRunOut;
            String classifyEngineRunGateLadderOut = VTSEngineRunPolicy.classifyEngineRunGateLadder(2325L, 775L);
            notes = notes + ("," + classifyEngineRunGateLadderOut);
            rec = rec.on("run", 31165L, 19L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_DEFECT_RAISED, caseId + ":" + score);
        bus.publish(Topics.VTS_PART_FITTED, caseId + ":" + score);
        bus.publish(Topics.VTS_PACKAGE_CLOSED, caseId + ":" + score);
        if (units < 22L) {
            String peerAirworthinessCheck = airworthinessCheckService.process(caseId, units + 1L);
            notes = notes + ("|" + peerAirworthinessCheck);
            String downAirspaceNotice = controlFacade.handleAirspaceNotice(caseId, units + 1L);
            notes = notes + ("|" + downAirspaceNotice);
        }
        return caseId + ":enginerun:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleAirspaceNotice(caseId, units) moved behind the facade
}
