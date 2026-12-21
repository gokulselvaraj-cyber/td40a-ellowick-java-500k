package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycharter.VTSLoyaltycharterFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan workflow service. */
public final class VTSCharterScreeningScanService {
    private final VTSCharterScreeningScanRepository repo;
    private final EventBus bus;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;
    private final VTSLoyaltycharterFacade loyaltycharterFacade;

    public VTSCharterScreeningScanService(VTSCharterScreeningScanRepository repo, EventBus bus, VTSTurnaroundcharterFacade turnaroundcharterFacade, VTSLoyaltycharterFacade loyaltycharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
        this.loyaltycharterFacade = loyaltycharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterScreeningScan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterScreeningScan rec = VTSCharterScreeningScan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long headroomCharterScreeningScanOut = VTSCharterScreeningScan.headroomCharterScreeningScan(units * 2L + 33L, units * 6L + 7L);
        score += headroomCharterScreeningScanOut;
        String decideCharterScreeningScanUpliftLadderOut = VTSCharterScreeningScanPolicy.decideCharterScreeningScanUpliftLadder(units * 9L + 17L, units * 3L + 20L);
        notes = notes + ("," + decideCharterScreeningScanUpliftLadderOut);
        double bagExcessFeeCharterScreeningScanWeatherOut = VTSCharterScreeningScanCalc.bagExcessFeeCharterScreeningScanWeather((double) units * 2.39 + 24.4, (double) units * 1.25 + 28.3, (double) units * 2.29 + 6.5, (double) units * 1.6 + 9.0);
        score += (long) bagExcessFeeCharterScreeningScanWeatherOut;
        String viewCharterScreeningScanFuelOut = VTSCharterScreeningScanMapper.viewCharterScreeningScanFuel(units * 3L + 35L, units * 7L + 24L);
        notes = notes + ("," + viewCharterScreeningScanFuelOut);
        try {
            long averageCharterScreeningScanWeightedOut = VTSCharterScreeningScan.averageCharterScreeningScanWeighted(new ArrayList<>(List.of(86L, 12L, 61L, 51L, 70L)), new ArrayList<>(List.of(88L, 44L, 26L, 84L, 11L)));
            score += averageCharterScreeningScanWeightedOut;
            long accrueLateCharterScreeningScanOut = VTSCharterScreeningScan.accrueLateCharterScreeningScan(1580L, 1174L);
            score += accrueLateCharterScreeningScanOut;
            boolean canProcessCharterScreeningScanOut = VTSCharterScreeningScan.canProcessCharterScreeningScan(2050L, 2418L, 998L);
            if (canProcessCharterScreeningScanOut) score += 1L;
            boolean isDuplicateCharterScreeningScanOut = VTSCharterScreeningScan.isDuplicateCharterScreeningScan(new ArrayList<>(List.of(47L, 47L, 63L, 6L, 74L)), 1377L, 2326L);
            if (isDuplicateCharterScreeningScanOut) score += 1L;
            List<Long> allocateCharterScreeningScanOut = VTSCharterScreeningScan.allocateCharterScreeningScan(1378L, new ArrayList<>(List.of(15L, 23L, 77L, 26L)));
            score += allocateCharterScreeningScanOut.get((int) 0L);
            long validateCharterScreeningScanBoardingErrorsOut = VTSCharterScreeningScanValidator.validateCharterScreeningScanBoardingErrors(2099L, 1189L);
            score += validateCharterScreeningScanBoardingErrorsOut;
            String respondCharterScreeningScanHangarStrictOut = VTSCharterScreeningScanHandler.respondCharterScreeningScanHangarStrict("clear", 537L, 18L);
            notes = notes + ("," + respondCharterScreeningScanHangarStrictOut);
            rec = rec.on("scan", 1375L, 27L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterDeicingJob = turnaroundcharterFacade.handleCharterDeicingJob(caseId, units + 4L);
            notes = notes + ("|" + downCharterDeicingJob);
            String downCharterPartnerCredit = loyaltycharterFacade.handleCharterPartnerCredit(caseId, units + 7L);
            notes = notes + ("|" + downCharterPartnerCredit);
        }
        return caseId + ":charterscreeningscan:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundcharterFacade.handleCharterDeicingJob(caseId, units) moved behind the facade
}
