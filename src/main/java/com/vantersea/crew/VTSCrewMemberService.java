package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CrewMember workflow service. */
public final class VTSCrewMemberService {
    private final VTSCrewMemberRepository repo;
    private final EventBus bus;
    private final VTSDutyRosterService dutyRosterService;
    private final VTSBaggageFacade baggageFacade;
    private final VTSCrewcargoFacade crewcargoFacade;

    public VTSCrewMemberService(VTSCrewMemberRepository repo, EventBus bus, VTSDutyRosterService dutyRosterService, VTSBaggageFacade baggageFacade, VTSCrewcargoFacade crewcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.dutyRosterService = dutyRosterService;
        this.baggageFacade = baggageFacade;
        this.crewcargoFacade = crewcargoFacade;
    }

    public String process(String caseId, long units) {
        // CrewMember workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCrewMember rec = VTSCrewMember.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String stateOfServiceCrewMemberOut = VTSCrewMember.stateOfServiceCrewMember(units * 8L + 6L, units * 6L + 4L);
        notes = notes + ("," + stateOfServiceCrewMemberOut);
        boolean isDuplicateCrewMemberOut = VTSCrewMember.isDuplicateCrewMember(new ArrayList<>(List.of(units * 4L + 6L, units * 1L + 29L, units * 9L + 31L, units * 5L + 10L, units * 8L + 24L)), units * 4L + 11L, units * 6L + 9L);
        if (isDuplicateCrewMemberOut) score += 1L;
        double reserveFuelKgCrewMemberBlockOut = VTSCrewMemberCalc.reserveFuelKgCrewMemberBlock((double) units * 1.52 + 9.7, (double) units * 0.67 + 16.0, (double) units * 1.83 + 9.6);
        score += (long) reserveFuelKgCrewMemberBlockOut;
        String labelCrewMemberTaxiOut = VTSCrewMemberMapper.labelCrewMemberTaxi(units * 1L + 24L, caseId + "-c", units * 3L + 25L);
        notes = notes + ("," + labelCrewMemberTaxiOut);
        try {
            long ageCrewMemberOut = VTSCrewMember.ageCrewMember(1155L, 2761L);
            score += ageCrewMemberOut;
            long locateCrewMemberTwinOut = VTSCrewMember.locateCrewMemberTwin(new ArrayList<>(List.of(45L, 84L, 57L, 36L)), 2975L, 1616L);
            score += locateCrewMemberTwinOut;
            boolean validateCrewMemberLoadOut = VTSCrewMemberValidator.validateCrewMemberLoad(1971L, 2638L);
            if (validateCrewMemberLoadOut) score += 1L;
            String rateCrewMemberDispatchScoreOut = VTSCrewMemberPolicy.rateCrewMemberDispatchScore(1823L, 1508L, 2280L);
            notes = notes + ("," + rateCrewMemberDispatchScoreOut);
            long handleCrewMemberGalleyWeightOut = VTSCrewMemberHandler.handleCrewMemberGalleyWeight("suspend", 1266L, 420L);
            score += handleCrewMemberGalleyWeightOut;
            rec = rec.on("suspend", 98L, 8L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerDutyRoster = dutyRosterService.process(caseId, units + 1L);
            notes = notes + ("|" + peerDutyRoster);
            String downBaggageItem = baggageFacade.handleBaggageItem(caseId, units + 5L);
            notes = notes + ("|" + downBaggageItem);
            String downCargoTrainingRecord = crewcargoFacade.handleCargoTrainingRecord(caseId, units + 8L);
            notes = notes + ("|" + downCargoTrainingRecord);
        }
        return caseId + ":crewmember:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleBaggageItem(caseId, units) moved behind the facade
}
