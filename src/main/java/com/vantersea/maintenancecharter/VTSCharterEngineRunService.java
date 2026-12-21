package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun workflow service. */
public final class VTSCharterEngineRunService {
    private final VTSCharterEngineRunRepository repo;
    private final EventBus bus;
    private final VTSCharterHangarSlotService charterHangarSlotService;
    private final VTSCharterAirworthinessCheckService charterAirworthinessCheckService;
    private final VTSControlcharterFacade controlcharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterEngineRunService(VTSCharterEngineRunRepository repo, EventBus bus, VTSCharterHangarSlotService charterHangarSlotService, VTSCharterAirworthinessCheckService charterAirworthinessCheckService, VTSControlcharterFacade controlcharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterHangarSlotService = charterHangarSlotService;
        this.charterAirworthinessCheckService = charterAirworthinessCheckService;
        this.controlcharterFacade = controlcharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterEngineRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterEngineRun rec = VTSCharterEngineRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long compoundCharterEngineRunPenaltyOut = VTSCharterEngineRun.compoundCharterEngineRunPenalty(units * 2L + 6L, units * 8L + 10L);
        score += compoundCharterEngineRunPenaltyOut;
        long nearestCharterEngineRunPointOut = VTSCharterEngineRun.nearestCharterEngineRunPoint(units * 2L + 40L, new ArrayList<>(List.of(units * 6L + 22L, units * 6L + 1L, units * 2L + 6L, units * 5L + 14L, units * 5L + 22L)));
        score += nearestCharterEngineRunPointOut;
        boolean vetCharterEngineRunTaxiOkOut = VTSCharterEngineRunValidator.vetCharterEngineRunTaxiOk((double) units * 1.38 + 23.9, (double) units * 3.96 + 5.0, (double) units * 2.66 + 1.9);
        if (vetCharterEngineRunTaxiOkOut) score += 1L;
        String classifyCharterEngineRunBeltMemberOut = VTSCharterEngineRunPolicy.classifyCharterEngineRunBeltMember(units * 1L + 6L, units * 8L + 25L, (units % 2L) == 1L);
        notes = notes + ("," + classifyCharterEngineRunBeltMemberOut);
        double turnBufferMinCharterEngineRunPalletOut = VTSCharterEngineRunCalc.turnBufferMinCharterEngineRunPallet((double) units * 2.2 + 29.3, (double) units * 2.5 + 25.0, (double) units * 2.27 + 14.2, (double) units * 3.64 + 27.0);
        score += (long) turnBufferMinCharterEngineRunPalletOut;
        String snapshotCharterEngineRunStandOut = VTSCharterEngineRunMapper.snapshotCharterEngineRunStand((double) units * 1.04 + 14.4, (double) units * 2.57 + 27.8);
        notes = notes + ("," + snapshotCharterEngineRunStandOut);
        try {
            long reconcileCharterEngineRunOut = VTSCharterEngineRun.reconcileCharterEngineRun(new ArrayList<>(List.of(41L, 4L, 10L, 31L)), new ArrayList<>(List.of(23L, 11L, 55L, 27L)), 2075L);
            score += reconcileCharterEngineRunOut;
            long staggerCharterEngineRunOut = VTSCharterEngineRun.staggerCharterEngineRun(2886L, 1635L, 1566L);
            score += staggerCharterEngineRunOut;
            String absorbCharterEngineRunBlockOut = VTSCharterEngineRunHandler.absorbCharterEngineRunBlock("unknown", 2311L);
            notes = notes + ("," + absorbCharterEngineRunBlockOut);
            rec = rec.on("run", 2391L, 30L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_DEFECT_RAISED, caseId + ":" + score);
        bus.publish(Topics.VTS_CHARTER_PACKAGE_CLOSED, caseId + ":" + score);
        if (units < 22L) {
            String peerCharterHangarSlot = charterHangarSlotService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCharterHangarSlot);
            String peerCharterAirworthinessCheck = charterAirworthinessCheckService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCharterAirworthinessCheck);
            String downCharterDiversionCase = controlcharterFacade.handleCharterDiversionCase(caseId, units + 8L);
            notes = notes + ("|" + downCharterDiversionCase);
            String downCharterRevenueCoupon = revenuecharterFacade.handleCharterRevenueCoupon(caseId, units + 1L);
            notes = notes + ("|" + downCharterRevenueCoupon);
        }
        return caseId + ":charterenginerun:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterDiversionCase(caseId, units) moved behind the facade
}
