package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loyaltycargo.VTSLoyaltycargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest workflow service. */
public final class VTSCargoPushbackRequestService {
    private final VTSCargoPushbackRequestRepository repo;
    private final EventBus bus;
    private final VTSCargoGroundVehicleService cargoGroundVehicleService;
    private final VTSLoyaltycargoFacade loyaltycargoFacade;

    public VTSCargoPushbackRequestService(VTSCargoPushbackRequestRepository repo, EventBus bus, VTSCargoGroundVehicleService cargoGroundVehicleService, VTSLoyaltycargoFacade loyaltycargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoGroundVehicleService = cargoGroundVehicleService;
        this.loyaltycargoFacade = loyaltycargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoPushbackRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoPushbackRequest rec = VTSCargoPushbackRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String settledStateCargoPushbackRequestOut = VTSCargoPushbackRequest.settledStateCargoPushbackRequest(new ArrayList<>(List.of(units * 6L + 33L, units * 3L + 16L, units * 8L + 15L, units * 9L + 30L, units * 6L + 11L)));
        notes = notes + ("," + settledStateCargoPushbackRequestOut);
        long inspectCargoPushbackRequestGalleyMaskOut = VTSCargoPushbackRequestValidator.inspectCargoPushbackRequestGalleyMask(units * 1L + 35L, units * 4L + 6L);
        score += inspectCargoPushbackRequestGalleyMaskOut;
        String classifyCargoPushbackRequestMileageLadderOut = VTSCargoPushbackRequestPolicy.classifyCargoPushbackRequestMileageLadder(units * 2L + 27L, units * 9L + 34L);
        notes = notes + ("," + classifyCargoPushbackRequestMileageLadderOut);
        double bagExcessFeeCargoPushbackRequestUpgradeOut = VTSCargoPushbackRequestCalc.bagExcessFeeCargoPushbackRequestUpgrade((double) units * 2.84 + 16.0, (double) units * 1.29 + 7.5, (double) units * 1.56 + 2.5, (double) units * 3.49 + 20.0);
        score += (long) bagExcessFeeCargoPushbackRequestUpgradeOut;
        String viewCargoPushbackRequestCabinOut = VTSCargoPushbackRequestMapper.viewCargoPushbackRequestCabin(units * 5L + 22L, (units % 2L) == 1L);
        notes = notes + ("," + viewCargoPushbackRequestCabinOut);
        boolean absorbCargoPushbackRequestLoungeAcceptsOut = VTSCargoPushbackRequestHandler.absorbCargoPushbackRequestLoungeAccepts(caseId + "-b", units * 4L + 36L, units * 1L + 22L);
        if (absorbCargoPushbackRequestLoungeAcceptsOut) score += 1L;
        try {
            long roundedPriceCargoPushbackRequestOut = VTSCargoPushbackRequest.roundedPriceCargoPushbackRequest(647L, 874L, true);
            score += roundedPriceCargoPushbackRequestOut;
            long forecastCargoPushbackRequestRecentOut = VTSCargoPushbackRequest.forecastCargoPushbackRequestRecent(new ArrayList<>(List.of(58L, 62L, 13L, 44L, 58L)));
            score += forecastCargoPushbackRequestRecentOut;
            long parityCargoPushbackRequestOut = VTSCargoPushbackRequest.parityCargoPushbackRequest(818L);
            score += parityCargoPushbackRequestOut;
            long countOverCargoPushbackRequestOut = VTSCargoPushbackRequest.countOverCargoPushbackRequest(new ArrayList<>(List.of(12L, 31L, 53L)), 1920L);
            score += countOverCargoPushbackRequestOut;
            long prorateCargoPushbackRequestDaysOut = VTSCargoPushbackRequest.prorateCargoPushbackRequestDays(2175L, 1464L, 1222L);
            score += prorateCargoPushbackRequestDaysOut;
            rec = rec.on("approve", 7031L, 22L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_FUEL_DISPATCHED, caseId + ":" + score);
        if (units < 22L) {
            String peerCargoGroundVehicle = cargoGroundVehicleService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCargoGroundVehicle);
            String downCargoFrequentFlyer = loyaltycargoFacade.handleCargoFrequentFlyer(caseId, units + 7L);
            notes = notes + ("|" + downCargoFrequentFlyer);
        }
        return caseId + ":cargopushbackrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: loyaltycargoFacade.handleCargoFrequentFlyer(caseId, units) moved behind the facade
}
