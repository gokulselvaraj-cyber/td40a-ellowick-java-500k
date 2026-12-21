package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob workflow service. */
public final class VTSCargoDeicingJobService {
    private final VTSCargoDeicingJobRepository repo;
    private final EventBus bus;
    private final VTSCargoGroundVehicleService cargoGroundVehicleService;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;

    public VTSCargoDeicingJobService(VTSCargoDeicingJobRepository repo, EventBus bus, VTSCargoGroundVehicleService cargoGroundVehicleService, VTSLoyaltycargoFacade loyaltycargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroundVehicleService = cargoGroundVehicleService;
        this.loyaltycargoFacade = loyaltycargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoDeicingJob workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoDeicingJob rec = VTSCargoDeicingJob.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long countOverCargoDeicingJobOut = VTSCargoDeicingJob.countOverCargoDeicingJob(new ArrayList<>(List.of(units * 1L + 6L, units * 5L + 35L, units * 7L + 35L)), units * 9L + 22L);
        score += countOverCargoDeicingJobOut;
        long rankCargoDeicingJobOut = VTSCargoDeicingJob.rankCargoDeicingJob(units * 8L + 5L, units * 8L + 16L, units * 7L + 5L, (units % 2L) == 1L);
        score += rankCargoDeicingJobOut;
        String classifyCargoDeicingJobTailLadderOut = VTSCargoDeicingJobPolicy.classifyCargoDeicingJobTailLadder(units * 4L + 14L, units * 2L + 8L);
        notes = notes + ("," + classifyCargoDeicingJobTailLadderOut);
        double turnBufferMinCargoDeicingJobDispatchOut = VTSCargoDeicingJobCalc.turnBufferMinCargoDeicingJobDispatch((double) units * 1.43 + 22.8, (double) units * 0.76 + 29.9, (double) units * 0.55 + 26.3, (double) units * 1.04 + 8.8);
        score += (long) turnBufferMinCargoDeicingJobDispatchOut;
        String summaryCargoDeicingJobManifestOut = VTSCargoDeicingJobMapper.summaryCargoDeicingJobManifest(units * 7L + 15L, units * 4L + 19L);
        notes = notes + ("," + summaryCargoDeicingJobManifestOut);
        try {
            String stateOfServiceCargoDeicingJobOut = VTSCargoDeicingJob.stateOfServiceCargoDeicingJob(2557L, 2013L);
            notes = notes + ("," + stateOfServiceCargoDeicingJobOut);
            long luhnCargoDeicingJobReferenceOut = VTSCargoDeicingJob.luhnCargoDeicingJobReference(2092L);
            score += luhnCargoDeicingJobReferenceOut;
            long screenCargoDeicingJobUpliftMaskOut = VTSCargoDeicingJobValidator.screenCargoDeicingJobUpliftMask(776L, 2048L);
            score += screenCargoDeicingJobUpliftMaskOut;
            rec = rec.on("spray", 12904L, 1L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoGroundVehicle = cargoGroundVehicleService.process(caseId, units + 1L);
            notes = notes + ("|" + peerCargoGroundVehicle);
            String downCargoPartnerCredit = loyaltycargoFacade.handleCargoPartnerCredit(caseId, units + 9L);
            notes = notes + ("|" + downCargoPartnerCredit);
        }
        return caseId + ":cargodeicingjob:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoPartnerCredit(caseId, units) moved behind the facade
}
