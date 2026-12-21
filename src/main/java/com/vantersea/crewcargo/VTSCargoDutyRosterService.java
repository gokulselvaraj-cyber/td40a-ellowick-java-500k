package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.baggagecargo.VTSBaggagecargoFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster workflow service. */
public final class VTSCargoDutyRosterService {
    private final VTSCargoDutyRosterRepository repo;
    private final EventBus bus;
    private final VTSCargoCrewSwapService cargoCrewSwapService;
    private final VTSCargoTrainingRecordService cargoTrainingRecordService;
    private final VTSBaggagecargoFacade baggagecargoFacade;

    public VTSCargoDutyRosterService(VTSCargoDutyRosterRepository repo, EventBus bus, VTSCargoCrewSwapService cargoCrewSwapService, VTSCargoTrainingRecordService cargoTrainingRecordService, VTSBaggagecargoFacade baggagecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoCrewSwapService = cargoCrewSwapService;
        this.cargoTrainingRecordService = cargoTrainingRecordService;
        this.baggagecargoFacade = baggagecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDutyRoster workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDutyRoster rec = VTSCargoDutyRoster.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long tallyCargoDutyRosterMileageWeightOut = VTSCargoDutyRoster.tallyCargoDutyRosterMileageWeight(units * 7L + 37L);
        score += tallyCargoDutyRosterMileageWeightOut;
        long discountCargoDutyRosterOut = VTSCargoDutyRoster.discountCargoDutyRoster(units * 2L + 37L, units * 1L + 5L, (units % 2L) == 0L);
        score += discountCargoDutyRosterOut;
        boolean isEligibleCargoDutyRosterOut = VTSCargoDutyRoster.isEligibleCargoDutyRoster(units * 1L + 30L, units * 9L + 35L, units * 4L + 40L);
        if (isEligibleCargoDutyRosterOut) score += 1L;
        long pointsLoadingCargoDutyRosterOut = VTSCargoDutyRoster.pointsLoadingCargoDutyRoster(units * 6L + 12L, units * 8L + 35L);
        score += pointsLoadingCargoDutyRosterOut;
        String checkCargoDutyRosterMealVerdictOut = VTSCargoDutyRosterValidator.checkCargoDutyRosterMealVerdict((double) units * 1.2 + 2.5, units * 3L + 10L);
        notes = notes + ("," + checkCargoDutyRosterMealVerdictOut);
        String routeCargoDutyRosterRerouteMemberOut = VTSCargoDutyRosterPolicy.routeCargoDutyRosterRerouteMember(units * 8L + 37L, units * 5L + 22L, (units % 2L) == 1L);
        notes = notes + ("," + routeCargoDutyRosterRerouteMemberOut);
        double ancillaryShareCargoDutyRosterApronOut = VTSCargoDutyRosterCalc.ancillaryShareCargoDutyRosterApron((double) units * 3.24 + 15.4, (double) units * 2.78 + 3.2);
        score += (long) ancillaryShareCargoDutyRosterApronOut;
        String snapshotCargoDutyRosterCouponOut = VTSCargoDutyRosterMapper.snapshotCargoDutyRosterCoupon((double) units * 3.79 + 18.9, units * 6L + 8L);
        notes = notes + ("," + snapshotCargoDutyRosterCouponOut);
        long reactCargoDutyRosterManifestAmountOut = VTSCargoDutyRosterHandler.reactCargoDutyRosterManifestAmount(caseId + "-c", units * 2L + 26L, units * 3L + 35L);
        score += reactCargoDutyRosterManifestAmountOut;
        try {
            List<Long> apportionCargoDutyRosterLinesOut = VTSCargoDutyRoster.apportionCargoDutyRosterLines(2930L, new ArrayList<>(List.of(69L, 3L, 62L, 10L)));
            score += apportionCargoDutyRosterLinesOut.get((int) 0L);
            boolean isDuplicateCargoDutyRosterOut = VTSCargoDutyRoster.isDuplicateCargoDutyRoster(new ArrayList<>(List.of(37L, 74L, 33L, 18L, 56L)), 1149L, 2257L);
            if (isDuplicateCargoDutyRosterOut) score += 1L;
            rec = rec.on("publish", 27226L, 29L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_CREW_SWAPPED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoCrewSwap = cargoCrewSwapService.process(caseId, units + 6L);
            notes = notes + ("|" + peerCargoCrewSwap);
            String peerCargoTrainingRecord = cargoTrainingRecordService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoTrainingRecord);
            String downCargoClaimTicket = baggagecargoFacade.handleCargoClaimTicket(caseId, units + 7L);
            notes = notes + ("|" + downCargoClaimTicket);
        }
        return caseId + ":cargodutyroster:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecargoFacade.handleCargoClaimTicket(caseId, units) moved behind the facade
}
