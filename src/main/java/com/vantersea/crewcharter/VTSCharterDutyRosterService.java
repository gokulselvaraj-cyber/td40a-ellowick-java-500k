package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster workflow service. */
public final class VTSCharterDutyRosterService {
    private final VTSCharterDutyRosterRepository repo;
    private final EventBus bus;
    private final VTSCharterTrainingRecordService charterTrainingRecordService;
    private final VTSCharterCrewSwapService charterCrewSwapService;
    private final VTSBaggagecharterFacade baggagecharterFacade;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterDutyRosterService(VTSCharterDutyRosterRepository repo, EventBus bus, VTSCharterTrainingRecordService charterTrainingRecordService, VTSCharterCrewSwapService charterCrewSwapService, VTSBaggagecharterFacade baggagecharterFacade, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterTrainingRecordService = charterTrainingRecordService;
        this.charterCrewSwapService = charterCrewSwapService;
        this.baggagecharterFacade = baggagecharterFacade;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterDutyRoster workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterDutyRoster rec = VTSCharterDutyRoster.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long discountCharterDutyRosterOut = VTSCharterDutyRoster.discountCharterDutyRoster(units * 8L + 8L, units * 3L + 3L, (units % 2L) == 1L);
        score += discountCharterDutyRosterOut;
        long bandIndexCharterDutyRosterOut = VTSCharterDutyRoster.bandIndexCharterDutyRoster(units * 2L + 4L, new ArrayList<>(List.of(units * 7L + 40L, units * 5L + 13L, units * 3L + 7L)));
        score += bandIndexCharterDutyRosterOut;
        long weighCharterDutyRosterAgingOut = VTSCharterDutyRoster.weighCharterDutyRosterAging(units * 3L + 17L, units * 3L + 4L);
        score += weighCharterDutyRosterAgingOut;
        String decideCharterDutyRosterUpgradeTreeOut = VTSCharterDutyRosterPolicy.decideCharterDutyRosterUpgradeTree(units * 8L + 22L, units * 8L + 5L, units * 6L + 16L);
        notes = notes + ("," + decideCharterDutyRosterUpgradeTreeOut);
        double yieldPerMileCharterDutyRosterSectorOut = VTSCharterDutyRosterCalc.yieldPerMileCharterDutyRosterSector((double) units * 2.26 + 8.2, (double) units * 1.14 + 26.5);
        score += (long) yieldPerMileCharterDutyRosterSectorOut;
        String labelCharterDutyRosterBoardingOut = VTSCharterDutyRosterMapper.labelCharterDutyRosterBoarding((double) units * 2.77 + 1.7, units * 7L + 32L);
        notes = notes + ("," + labelCharterDutyRosterBoardingOut);
        boolean handleCharterDutyRosterDeiceAcceptsOut = VTSCharterDutyRosterHandler.handleCharterDutyRosterDeiceAccepts(caseId + "-d", units * 5L + 16L, units * 9L + 34L);
        if (handleCharterDutyRosterDeiceAcceptsOut) score += 1L;
        try {
            long backoffCharterDutyRosterOut = VTSCharterDutyRoster.backoffCharterDutyRoster(1116L, 573L, 2241L);
            score += backoffCharterDutyRosterOut;
            long trendCharterDutyRosterOutlookOut = VTSCharterDutyRoster.trendCharterDutyRosterOutlook(new ArrayList<>(List.of(54L, 16L, 59L)), 157L);
            score += trendCharterDutyRosterOutlookOut;
            long ladderCharterDutyRosterChargeOut = VTSCharterDutyRoster.ladderCharterDutyRosterCharge(2327L, 424L);
            score += ladderCharterDutyRosterChargeOut;
            rec = rec.on("publish", 15842L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterTrainingRecord = charterTrainingRecordService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterTrainingRecord);
            String peerCharterCrewSwap = charterCrewSwapService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterCrewSwap);
            String downCharterScreeningScan = baggagecharterFacade.handleCharterScreeningScan(caseId, units + 4L);
            notes = notes + ("|" + downCharterScreeningScan);
            String downCharterYieldTarget = revenuecharterFacade.handleCharterYieldTarget(caseId, units + 7L);
            notes = notes + ("|" + downCharterYieldTarget);
        }
        return caseId + ":charterdutyroster:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterScreeningScan(caseId, units) moved behind the facade
}
