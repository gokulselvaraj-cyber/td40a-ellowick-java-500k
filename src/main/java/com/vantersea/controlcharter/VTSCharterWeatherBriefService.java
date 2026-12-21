package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief workflow service. */
public final class VTSCharterWeatherBriefService {
    private final VTSCharterWeatherBriefRepository repo;
    private final EventBus bus;
    private final VTSCharterDiversionCaseService charterDiversionCaseService;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCharterWeatherBriefService(VTSCharterWeatherBriefRepository repo, EventBus bus, VTSCharterDiversionCaseService charterDiversionCaseService, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDiversionCaseService = charterDiversionCaseService;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterWeatherBrief workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterWeatherBrief rec = VTSCharterWeatherBrief.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long dominantCharterWeatherBriefLineOut = VTSCharterWeatherBrief.dominantCharterWeatherBriefLine(new ArrayList<>(List.of(units * 1L + 14L, units * 4L + 39L, units * 2L + 28L, units * 1L + 9L)), new ArrayList<>(List.of(units * 5L + 13L, units * 5L + 33L, units * 7L + 26L)));
        score += dominantCharterWeatherBriefLineOut;
        String checkCharterWeatherBriefPaxVerdictOut = VTSCharterWeatherBriefValidator.checkCharterWeatherBriefPaxVerdict(units * 6L + 26L, units * 3L + 4L);
        notes = notes + ("," + checkCharterWeatherBriefPaxVerdictOut);
        String decideCharterWeatherBriefUpliftLadderOut = VTSCharterWeatherBriefPolicy.decideCharterWeatherBriefUpliftLadder(units * 4L + 31L, units * 7L + 6L);
        notes = notes + ("," + decideCharterWeatherBriefUpliftLadderOut);
        double turnBufferMinCharterWeatherBriefPalletOut = VTSCharterWeatherBriefCalc.turnBufferMinCharterWeatherBriefPallet((double) units * 1.55 + 26.0, (double) units * 2.25 + 26.1, (double) units * 2.08 + 3.9, (double) units * 3.4 + 29.8);
        score += (long) turnBufferMinCharterWeatherBriefPalletOut;
        try {
            boolean checkWindowCharterWeatherBriefOut = VTSCharterWeatherBrief.checkWindowCharterWeatherBrief(2046L, 1256L, 1268L);
            if (checkWindowCharterWeatherBriefOut) score += 1L;
            String stampCharterWeatherBriefOut = VTSCharterWeatherBrief.stampCharterWeatherBrief("ops", "ops", 871L, 2172L);
            notes = notes + ("," + stampCharterWeatherBriefOut);
            long luhnCharterWeatherBriefReferenceOut = VTSCharterWeatherBrief.luhnCharterWeatherBriefReference(2692L);
            score += luhnCharterWeatherBriefReferenceOut;
            long tallyCharterWeatherBriefApronFactorOut = VTSCharterWeatherBrief.tallyCharterWeatherBriefApronFactor(311L);
            score += tallyCharterWeatherBriefApronFactorOut;
            String absorbCharterWeatherBriefCrewOut = VTSCharterWeatherBriefHandler.absorbCharterWeatherBriefCrew("slot", 322L);
            notes = notes + ("," + absorbCharterWeatherBriefCrewOut);
            rec = rec.on("read", 99L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDiversionCase = charterDiversionCaseService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCharterDiversionCase);
            String downCharterSpecialAssistance = loungecharterFacade.handleCharterSpecialAssistance(caseId, units + 9L);
            notes = notes + ("|" + downCharterSpecialAssistance);
        }
        return caseId + ":charterweatherbrief:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecharterFacade.handleCharterSpecialAssistance(caseId, units) moved behind the facade
}
