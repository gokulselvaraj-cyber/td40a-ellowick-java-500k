package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember workflow service. */
public final class VTSCharterCrewMemberService {
    private final VTSCharterCrewMemberRepository repo;
    private final EventBus bus;
    private final VTSCharterDutyRosterService charterDutyRosterService;
    private final VTSCharterTrainingRecordService charterTrainingRecordService;
    private final VTSBaggagecharterFacade baggagecharterFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterCrewMemberService(VTSCharterCrewMemberRepository repo, EventBus bus, VTSCharterDutyRosterService charterDutyRosterService, VTSCharterTrainingRecordService charterTrainingRecordService, VTSBaggagecharterFacade baggagecharterFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDutyRosterService = charterDutyRosterService;
        this.charterTrainingRecordService = charterTrainingRecordService;
        this.baggagecharterFacade = baggagecharterFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterCrewMember workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCrewMember rec = VTSCharterCrewMember.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long bandIndexCharterCrewMemberOut = VTSCharterCrewMember.bandIndexCharterCrewMember(units * 1L + 35L, new ArrayList<>(List.of(units * 4L + 31L, units * 4L + 31L, units * 6L + 18L, units * 3L + 14L, units * 5L + 33L)));
        score += bandIndexCharterCrewMemberOut;
        long luhnCharterCrewMemberReferenceOut = VTSCharterCrewMember.luhnCharterCrewMemberReference(units * 6L + 35L);
        score += luhnCharterCrewMemberReferenceOut;
        double crewDutyHoursCharterCrewMemberBagOut = VTSCharterCrewMemberCalc.crewDutyHoursCharterCrewMemberBag((double) units * 1.44 + 18.9, (double) units * 2.39 + 7.4, (double) units * 1.04 + 5.7);
        score += (long) crewDutyHoursCharterCrewMemberBagOut;
        String digestCharterCrewMemberBoardingOut = VTSCharterCrewMemberMapper.digestCharterCrewMemberBoarding(units * 2L + 17L, caseId + "-d");
        notes = notes + ("," + digestCharterCrewMemberBoardingOut);
        try {
            long weighCharterCrewMemberAgingOut = VTSCharterCrewMember.weighCharterCrewMemberAging(112L, 2476L);
            score += weighCharterCrewMemberAgingOut;
            long cappedAverageCharterCrewMemberOut = VTSCharterCrewMember.cappedAverageCharterCrewMember(new ArrayList<>(List.of(64L, 87L, 5L)), new ArrayList<>(List.of(79L, 26L, 11L, 52L, 41L)));
            score += cappedAverageCharterCrewMemberOut;
            long priceCharterCrewMemberManifestRatioOut = VTSCharterCrewMember.priceCharterCrewMemberManifestRatio(2851L);
            score += priceCharterCrewMemberManifestRatioOut;
            long delayCharterCrewMemberRetryOut = VTSCharterCrewMember.delayCharterCrewMemberRetry(2441L, 1526L, 2508L);
            score += delayCharterCrewMemberRetryOut;
            String reactCharterCrewMemberSlotStrictOut = VTSCharterCrewMemberHandler.reactCharterCrewMemberSlotStrict("suspend", 2200L, 33L);
            notes = notes + ("," + reactCharterCrewMemberSlotStrictOut);
            rec = rec.on("suspend", 50L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDutyRoster = charterDutyRosterService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterDutyRoster);
            String peerCharterTrainingRecord = charterTrainingRecordService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCharterTrainingRecord);
            String downCharterLostReport = baggagecharterFacade.handleCharterLostReport(caseId, units + 1L);
            notes = notes + ("|" + downCharterLostReport);
            String downCharterSpecialAssistance = loungecharterFacade.handleCharterSpecialAssistance(caseId, units + 5L);
            notes = notes + ("|" + downCharterSpecialAssistance);
        }
        return caseId + ":chartercrewmember:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterLostReport(caseId, units) moved behind the facade
}
