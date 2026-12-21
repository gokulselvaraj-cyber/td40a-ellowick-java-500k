package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyalty.VTSLoyaltyFacade;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob workflow service. */
public final class VTSDeicingJobService {
    private final VTSDeicingJobRepository repo;
    private final EventBus bus;
    private final VTSGroundVehicleService groundVehicleService;
    private final VTSPushbackRequestService pushbackRequestService;
    private final VTSLoyaltyFacade loyaltyFacade;

    public VTSDeicingJobService(VTSDeicingJobRepository repo, EventBus bus, VTSGroundVehicleService groundVehicleService, VTSPushbackRequestService pushbackRequestService, VTSLoyaltyFacade loyaltyFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groundVehicleService = groundVehicleService;
        this.pushbackRequestService = pushbackRequestService;
        this.loyaltyFacade = loyaltyFacade;
    }

    public String process(String caseId, long units) {
        // DeicingJob workflow: derive, validate rules, persist, publish, hand over downstream
        VTSDeicingJob rec = VTSDeicingJob.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long weighDeicingJobAgingOut = VTSDeicingJob.weighDeicingJobAging(units * 4L + 10L, units * 4L + 26L);
        score += weighDeicingJobAgingOut;
        long splitDeicingJobFeeOut = VTSDeicingJob.splitDeicingJobFee(units * 9L + 11L, units * 6L + 36L, units * 6L + 4L);
        score += splitDeicingJobFeeOut;
        boolean isDuplicateDeicingJobOut = VTSDeicingJob.isDuplicateDeicingJob(new ArrayList<>(List.of(units * 7L + 18L, units * 5L + 8L, units * 8L + 35L)), units * 5L + 31L, units * 5L + 28L);
        if (isDuplicateDeicingJobOut) score += 1L;
        List<Long> rationDeicingJobOut = VTSDeicingJob.rationDeicingJob(new ArrayList<>(List.of(units * 8L + 9L, units * 8L + 9L, units * 8L + 15L, units * 1L + 35L, units * 4L + 28L)), units * 4L + 16L);
        score += rationDeicingJobOut.get((int) 0L);
        String judgeDeicingJobManifestMemberOut = VTSDeicingJobPolicy.judgeDeicingJobManifestMember(units * 7L + 17L, units * 8L + 8L, (units % 2L) == 0L);
        notes = notes + ("," + judgeDeicingJobManifestMemberOut);
        double tripFuelKgDeicingJobTowOut = VTSDeicingJobCalc.tripFuelKgDeicingJobTow((double) units * 0.58 + 30.0, (double) units * 2.54 + 2.9, (double) units * 3.24 + 1.9, (double) units * 0.85 + 27.3);
        score += (long) tripFuelKgDeicingJobTowOut;
        String exportDeicingJobHangarOut = VTSDeicingJobMapper.exportDeicingJobHangar(units * 3L + 4L, units * 3L + 25L);
        notes = notes + ("," + exportDeicingJobHangarOut);
        try {
            long priceDeicingJobPalletRatioOut = VTSDeicingJob.priceDeicingJobPalletRatio(2343L);
            score += priceDeicingJobPalletRatioOut;
            long modularDeicingJobKeyOut = VTSDeicingJob.modularDeicingJobKey(359L);
            score += modularDeicingJobKeyOut;
            long screenDeicingJobGateErrorsOut = VTSDeicingJobValidator.screenDeicingJobGateErrors(1306L, 2560L, 2159L);
            score += screenDeicingJobGateErrorsOut;
            rec = rec.on("spray", 26551L, 2L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerGroundVehicle = groundVehicleService.process(caseId, units + 2L);
            notes = notes + ("|" + peerGroundVehicle);
            String peerPushbackRequest = pushbackRequestService.process(caseId, units + 8L);
            notes = notes + ("|" + peerPushbackRequest);
            String downMemberBenefit = loyaltyFacade.handleMemberBenefit(caseId, units + 1L);
            notes = notes + ("|" + downMemberBenefit);
        }
        return caseId + ":deicingjob:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltyFacade.handleMemberBenefit(caseId, units) moved behind the facade
}
