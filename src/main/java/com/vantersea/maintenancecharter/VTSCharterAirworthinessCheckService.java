package com.vantersea.maintenancecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcharter.VTSControlcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck workflow service. */
public final class VTSCharterAirworthinessCheckService {
    private final VTSCharterAirworthinessCheckRepository repo;
    private final EventBus bus;
    private final VTSCharterHangarSlotService charterHangarSlotService;
    private final VTSControlcharterFacade controlcharterFacade;

    public VTSCharterAirworthinessCheckService(VTSCharterAirworthinessCheckRepository repo, EventBus bus, VTSCharterHangarSlotService charterHangarSlotService, VTSControlcharterFacade controlcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterHangarSlotService = charterHangarSlotService;
        this.controlcharterFacade = controlcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterAirworthinessCheck workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterAirworthinessCheck rec = VTSCharterAirworthinessCheck.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bucketCharterAirworthinessCheckOut = VTSCharterAirworthinessCheck.bucketCharterAirworthinessCheck(units * 8L + 23L, units * 5L + 29L);
        score += bucketCharterAirworthinessCheckOut;
        boolean isEligibleCharterAirworthinessCheckOut = VTSCharterAirworthinessCheck.isEligibleCharterAirworthinessCheck(units * 5L + 25L, units * 7L + 18L, units * 1L + 2L);
        if (isEligibleCharterAirworthinessCheckOut) score += 1L;
        boolean checkCharterAirworthinessCheckCrewOkOut = VTSCharterAirworthinessCheckValidator.checkCharterAirworthinessCheckCrewOk(units * 5L + 7L, units * 5L + 38L);
        if (checkCharterAirworthinessCheckCrewOkOut) score += 1L;
        double reserveFuelKgCharterAirworthinessCheckSlottingOut = VTSCharterAirworthinessCheckCalc.reserveFuelKgCharterAirworthinessCheckSlotting((double) units * 3.72 + 1.2, (double) units * 0.89 + 15.2, (double) units * 2.23 + 2.7);
        score += (long) reserveFuelKgCharterAirworthinessCheckSlottingOut;
        String viewCharterAirworthinessCheckUpgradeOut = VTSCharterAirworthinessCheckMapper.viewCharterAirworthinessCheckUpgrade(caseId + "-c", units * 2L + 1L);
        notes = notes + ("," + viewCharterAirworthinessCheckUpgradeOut);
        try {
            long trendCharterAirworthinessCheckOutlookOut = VTSCharterAirworthinessCheck.trendCharterAirworthinessCheckOutlook(new ArrayList<>(List.of(15L, 10L, 84L, 37L, 67L)), 1780L);
            score += trendCharterAirworthinessCheckOutlookOut;
            String judgeCharterAirworthinessCheckCargoScoreOut = VTSCharterAirworthinessCheckPolicy.judgeCharterAirworthinessCheckCargoScore(137L, 1819L, 2785L);
            notes = notes + ("," + judgeCharterAirworthinessCheckCargoScoreOut);
            rec = rec.on("start", 33666L, 15L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterHangarSlot = charterHangarSlotService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterHangarSlot);
            String downCharterWeatherBrief = controlcharterFacade.handleCharterWeatherBrief(caseId, units + 7L);
            notes = notes + ("|" + downCharterWeatherBrief);
        }
        return caseId + ":charterairworthinesscheck:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcharterFacade.handleCharterWeatherBrief(caseId, units) moved behind the facade
}
