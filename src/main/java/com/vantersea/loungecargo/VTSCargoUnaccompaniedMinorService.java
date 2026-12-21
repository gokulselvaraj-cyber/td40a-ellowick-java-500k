package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor workflow service. */
public final class VTSCargoUnaccompaniedMinorService {
    private final VTSCargoUnaccompaniedMinorRepository repo;
    private final EventBus bus;
    private final VTSCargoComplaintCaseService cargoComplaintCaseService;
    private final VTSCargoDeniedBoardingService cargoDeniedBoardingService;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoUnaccompaniedMinorService(VTSCargoUnaccompaniedMinorRepository repo, EventBus bus, VTSCargoComplaintCaseService cargoComplaintCaseService, VTSCargoDeniedBoardingService cargoDeniedBoardingService, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoComplaintCaseService = cargoComplaintCaseService;
        this.cargoDeniedBoardingService = cargoDeniedBoardingService;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoUnaccompaniedMinor workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoUnaccompaniedMinor rec = VTSCargoUnaccompaniedMinor.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long grantCargoUnaccompaniedMinorWithinOut = VTSCargoUnaccompaniedMinor.grantCargoUnaccompaniedMinorWithin(units * 9L + 31L, units * 1L + 19L, units * 1L + 26L);
        score += grantCargoUnaccompaniedMinorWithinOut;
        long escalateCargoUnaccompaniedMinorOut = VTSCargoUnaccompaniedMinor.escalateCargoUnaccompaniedMinor(units * 4L + 38L, units * 7L + 7L);
        score += escalateCargoUnaccompaniedMinorOut;
        String judgeCargoUnaccompaniedMinorGateMemberOut = VTSCargoUnaccompaniedMinorPolicy.judgeCargoUnaccompaniedMinorGateMember(units * 5L + 15L, units * 2L + 40L, (units % 2L) == 0L);
        notes = notes + ("," + judgeCargoUnaccompaniedMinorGateMemberOut);
        double yieldPerMileCargoUnaccompaniedMinorWeatherOut = VTSCargoUnaccompaniedMinorCalc.yieldPerMileCargoUnaccompaniedMinorWeather((double) units * 2.77 + 28.5, (double) units * 1.34 + 15.9);
        score += (long) yieldPerMileCargoUnaccompaniedMinorWeatherOut;
        String exportCargoUnaccompaniedMinorStandOut = VTSCargoUnaccompaniedMinorMapper.exportCargoUnaccompaniedMinorStand(caseId + "-c", units * 5L + 9L);
        notes = notes + ("," + exportCargoUnaccompaniedMinorStandOut);
        try {
            List<Long> apportionCargoUnaccompaniedMinorLinesOut = VTSCargoUnaccompaniedMinor.apportionCargoUnaccompaniedMinorLines(2223L, new ArrayList<>(List.of(34L, 9L, 63L)));
            score += apportionCargoUnaccompaniedMinorLinesOut.get((int) 0L);
            long decayedCargoUnaccompaniedMinorBalanceOut = VTSCargoUnaccompaniedMinor.decayedCargoUnaccompaniedMinorBalance(468L, 857L);
            score += decayedCargoUnaccompaniedMinorBalanceOut;
            long freeUnitCargoUnaccompaniedMinorOut = VTSCargoUnaccompaniedMinor.freeUnitCargoUnaccompaniedMinor(2772L, 1397L);
            score += freeUnitCargoUnaccompaniedMinorOut;
            long netDifferenceCargoUnaccompaniedMinorOut = VTSCargoUnaccompaniedMinor.netDifferenceCargoUnaccompaniedMinor(new ArrayList<>(List.of(46L, 25L, 3L)), new ArrayList<>(List.of(37L, 54L, 81L)), 892L);
            score += netDifferenceCargoUnaccompaniedMinorOut;
            boolean screenCargoUnaccompaniedMinorLoungeOut = VTSCargoUnaccompaniedMinorValidator.screenCargoUnaccompaniedMinorLounge(10L, 46L);
            if (screenCargoUnaccompaniedMinorLoungeOut) score += 1L;
            rec = rec.on("collect", 15500L, 17L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_ASSIST_REQUESTED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoComplaintCase = cargoComplaintCaseService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoComplaintCase);
            String peerCargoDeniedBoarding = cargoDeniedBoardingService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoDeniedBoarding);
            String downCargoRevenueCoupon = revenuecargoFacade.handleCargoRevenueCoupon(caseId, units + 3L);
            notes = notes + ("|" + downCargoRevenueCoupon);
        }
        return caseId + ":cargounaccompaniedminor:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoRevenueCoupon(caseId, units) moved behind the facade
}
