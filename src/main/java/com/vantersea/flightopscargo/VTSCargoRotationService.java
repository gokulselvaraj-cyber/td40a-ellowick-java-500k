package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation workflow service. */
public final class VTSCargoRotationService {
    private final VTSCargoRotationRepository repo;
    private final EventBus bus;
    private final VTSCargoAircraftService cargoAircraftService;
    private final VTSCargoDelayEventService cargoDelayEventService;
    private final VTSCrewcargoFacade crewcargoFacade;

    public VTSCargoRotationService(VTSCargoRotationRepository repo, EventBus bus, VTSCargoAircraftService cargoAircraftService, VTSCargoDelayEventService cargoDelayEventService, VTSCrewcargoFacade crewcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoAircraftService = cargoAircraftService;
        this.cargoDelayEventService = cargoDelayEventService;
        this.crewcargoFacade = crewcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoRotation workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoRotation rec = VTSCargoRotation.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCargoRotationOut = VTSCargoRotation.staggerCargoRotation(units * 9L + 25L, units * 3L + 25L, units * 6L + 39L);
        score += staggerCargoRotationOut;
        String classifyCargoRotationLoadOut = VTSCargoRotation.classifyCargoRotationLoad((double) units * 3.12 + 28.0, (double) units * 3.52 + 5.9, (double) units * 1.24 + 23.3);
        notes = notes + ("," + classifyCargoRotationLoadOut);
        long steadyBandCargoRotationOut = VTSCargoRotation.steadyBandCargoRotation(units * 2L + 8L, units * 5L + 22L);
        score += steadyBandCargoRotationOut;
        boolean screenCargoRotationSectorOkOut = VTSCargoRotationValidator.screenCargoRotationSectorOk(units * 2L + 8L, units * 7L + 4L);
        if (screenCargoRotationSectorOkOut) score += 1L;
        double yieldPerMileCargoRotationBeltOut = VTSCargoRotationCalc.yieldPerMileCargoRotationBelt((double) units * 3.37 + 2.1, (double) units * 3.32 + 27.5);
        score += (long) yieldPerMileCargoRotationBeltOut;
        String viewCargoRotationPushbackOut = VTSCargoRotationMapper.viewCargoRotationPushback((units % 2L) == 0L, units * 5L + 9L);
        notes = notes + ("," + viewCargoRotationPushbackOut);
        long respondCargoRotationTurnWeightOut = VTSCargoRotationHandler.respondCargoRotationTurnWeight(caseId + "-b", units * 3L + 8L, units * 9L + 22L);
        score += respondCargoRotationTurnWeightOut;
        try {
            long priceCargoRotationGalleyRatioOut = VTSCargoRotation.priceCargoRotationGalleyRatio(200L);
            score += priceCargoRotationGalleyRatioOut;
            long modularCargoRotationKeyOut = VTSCargoRotation.modularCargoRotationKey(2182L);
            score += modularCargoRotationKeyOut;
            long trendCargoRotationOutlookOut = VTSCargoRotation.trendCargoRotationOutlook(new ArrayList<>(List.of(80L, 4L, 34L, 45L, 33L)), 324L);
            score += trendCargoRotationOutlookOut;
            String rateCargoRotationCabinMemberOut = VTSCargoRotationPolicy.rateCargoRotationCabinMember(2219L, 937L, false);
            notes = notes + ("," + rateCargoRotationCabinMemberOut);
            rec = rec.on("release", 32996L, 3L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoAircraft = cargoAircraftService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCargoAircraft);
            String peerCargoDelayEvent = cargoDelayEventService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoDelayEvent);
            String downCargoCrewMember = crewcargoFacade.handleCargoCrewMember(caseId, units + 1L);
            notes = notes + ("|" + downCargoCrewMember);
        }
        return caseId + ":cargorotation:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoCrewMember(caseId, units) moved behind the facade
}
