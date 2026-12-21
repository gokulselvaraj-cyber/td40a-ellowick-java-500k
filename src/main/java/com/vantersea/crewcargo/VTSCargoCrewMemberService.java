package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember workflow service. */
public final class VTSCargoCrewMemberService {
    private final VTSCargoCrewMemberRepository repo;
    private final EventBus bus;
    private final VTSCargoTrainingRecordService cargoTrainingRecordService;
    private final VTSCargoRestPeriodService cargoRestPeriodService;
    private final VTSBaggagecargoFacade baggagecargoFacade;

    public VTSCargoCrewMemberService(VTSCargoCrewMemberRepository repo, EventBus bus, VTSCargoTrainingRecordService cargoTrainingRecordService, VTSCargoRestPeriodService cargoRestPeriodService, VTSBaggagecargoFacade baggagecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoTrainingRecordService = cargoTrainingRecordService;
        this.cargoRestPeriodService = cargoRestPeriodService;
        this.baggagecargoFacade = baggagecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoCrewMember workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoCrewMember rec = VTSCargoCrewMember.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long roundedPriceCargoCrewMemberOut = VTSCargoCrewMember.roundedPriceCargoCrewMember(units * 7L + 6L, units * 8L + 25L, (units % 2L) == 0L);
        score += roundedPriceCargoCrewMemberOut;
        boolean inspectCargoCrewMemberWeatherOkOut = VTSCargoCrewMemberValidator.inspectCargoCrewMemberWeatherOk(units * 3L + 39L, units * 9L + 1L);
        if (inspectCargoCrewMemberWeatherOkOut) score += 1L;
        String routeCargoCrewMemberSlotTreeOut = VTSCargoCrewMemberPolicy.routeCargoCrewMemberSlotTree(units * 9L + 26L, units * 1L + 35L, units * 5L + 14L);
        notes = notes + ("," + routeCargoCrewMemberSlotTreeOut);
        double crewDutyHoursCargoCrewMemberFareOut = VTSCargoCrewMemberCalc.crewDutyHoursCargoCrewMemberFare((double) units * 2.9 + 18.4, (double) units * 2.08 + 11.2, (double) units * 2.08 + 13.6);
        score += (long) crewDutyHoursCargoCrewMemberFareOut;
        String viewCargoCrewMemberBoardingOut = VTSCargoCrewMemberMapper.viewCargoCrewMemberBoarding(units * 7L + 37L, units * 9L + 21L);
        notes = notes + ("," + viewCargoCrewMemberBoardingOut);
        try {
            boolean canProcessCargoCrewMemberOut = VTSCargoCrewMember.canProcessCargoCrewMember(290L, 1949L, 802L);
            if (canProcessCargoCrewMemberOut) score += 1L;
            String calendarCargoCrewMemberOut = VTSCargoCrewMember.calendarCargoCrewMember(705L, 3L);
            notes = notes + ("," + calendarCargoCrewMemberOut);
            long bandIndexCargoCrewMemberOut = VTSCargoCrewMember.bandIndexCargoCrewMember(2838L, new ArrayList<>(List.of(74L, 69L, 74L, 57L)));
            score += bandIndexCargoCrewMemberOut;
            rec = rec.on("suspend", 68L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoTrainingRecord = cargoTrainingRecordService.process(caseId, units + 7L);
            notes = notes + ("|" + peerCargoTrainingRecord);
            String peerCargoRestPeriod = cargoRestPeriodService.process(caseId, units + 3L);
            notes = notes + ("|" + peerCargoRestPeriod);
            String downCargoTransferBag = baggagecargoFacade.handleCargoTransferBag(caseId, units + 6L);
            notes = notes + ("|" + downCargoTransferBag);
        }
        return caseId + ":cargocrewmember:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoTransferBag(caseId, units) moved behind the facade
}
