package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle workflow service. */
public final class VTSGroundVehicleService {
    private final VTSGroundVehicleRepository repo;
    private final EventBus bus;
    private final VTSLoyaltyFacade loyaltyFacade;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSGroundVehicleService(VTSGroundVehicleRepository repo, EventBus bus, VTSLoyaltyFacade loyaltyFacade, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.loyaltyFacade = loyaltyFacade;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // GroundVehicle workflow: derive, validate rules, persist, publish, hand over downstream
        VTSGroundVehicle rec = VTSGroundVehicle.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long freeUnitGroundVehicleOut = VTSGroundVehicle.freeUnitGroundVehicle(units * 1L + 38L, units * 2L + 39L);
        score += freeUnitGroundVehicleOut;
        double turnBufferMinGroundVehicleMealOut = VTSGroundVehicleCalc.turnBufferMinGroundVehicleMeal((double) units * 2.52 + 7.7, (double) units * 0.71 + 12.8, (double) units * 2.62 + 25.8, (double) units * 2.7 + 16.3);
        score += (long) turnBufferMinGroundVehicleMealOut;
        String viewGroundVehicleMileageOut = VTSGroundVehicleMapper.viewGroundVehicleMileage(units * 8L + 39L, caseId + "-d");
        notes = notes + ("," + viewGroundVehicleMileageOut);
        boolean respondGroundVehicleTaxiAcceptsOut = VTSGroundVehicleHandler.respondGroundVehicleTaxiAccepts(caseId + "-b", units * 1L + 12L, units * 7L + 2L);
        if (respondGroundVehicleTaxiAcceptsOut) score += 1L;
        try {
            long weighGroundVehiclePriorityOut = VTSGroundVehicle.weighGroundVehiclePriority(1278L, 1574L, 2703L, false);
            score += weighGroundVehiclePriorityOut;
            long parityGroundVehicleOut = VTSGroundVehicle.parityGroundVehicle(2921L);
            score += parityGroundVehicleOut;
            long forecastGroundVehicleRecentOut = VTSGroundVehicle.forecastGroundVehicleRecent(new ArrayList<>(List.of(51L, 55L, 19L, 68L, 2L)));
            score += forecastGroundVehicleRecentOut;
            long bandIndexGroundVehicleOut = VTSGroundVehicle.bandIndexGroundVehicle(2202L, new ArrayList<>(List.of(65L, 60L, 42L)));
            score += bandIndexGroundVehicleOut;
            boolean vetGroundVehicleDispatchOut = VTSGroundVehicleValidator.vetGroundVehicleDispatch(74L, 2509L);
            if (vetGroundVehicleDispatchOut) score += 1L;
            String judgeGroundVehicleFareTreeOut = VTSGroundVehiclePolicy.judgeGroundVehicleFareTree(2568L, 2109L, 2246L);
            notes = notes + ("," + judgeGroundVehicleFareTreeOut);
            rec = rec.on("assign", 17376L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downMemberBenefit = loyaltyFacade.handleMemberBenefit(caseId, units + 8L);
            notes = notes + ("|" + downMemberBenefit);
            String downCharterRestPeriod = crewcharterFacade.handleCharterRestPeriod(caseId, units + 7L);
            notes = notes + ("|" + downCharterRestPeriod);
        }
        return caseId + ":groundvehicle:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handleMemberBenefit(caseId, units) moved behind the facade
}
