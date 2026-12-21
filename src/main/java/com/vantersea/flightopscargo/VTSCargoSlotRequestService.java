package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcargo.VTSCrewcargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest workflow service. */
public final class VTSCargoSlotRequestService {
    private final VTSCargoSlotRequestRepository repo;
    private final EventBus bus;
    private final VTSCrewcargoFacade crewcargoFacade;

    public VTSCargoSlotRequestService(VTSCargoSlotRequestRepository repo, EventBus bus, VTSCrewcargoFacade crewcargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.crewcargoFacade = crewcargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoSlotRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoSlotRequest rec = VTSCargoSlotRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long checkDigitCargoSlotRequestOut = VTSCargoSlotRequest.checkDigitCargoSlotRequest(units * 9L + 27L);
        score += checkDigitCargoSlotRequestOut;
        long inspectCargoSlotRequestUpliftMaskOut = VTSCargoSlotRequestValidator.inspectCargoSlotRequestUpliftMask(units * 7L + 24L, units * 3L + 8L);
        score += inspectCargoSlotRequestUpliftMaskOut;
        double delayCompensationCargoSlotRequestRadarOut = VTSCargoSlotRequestCalc.delayCompensationCargoSlotRequestRadar((double) units * 3.19 + 1.3, (double) units * 0.53 + 19.8, (double) units * 2.32 + 2.4, (double) units * 2.29 + 4.6, (double) units * 2.32 + 19.0);
        score += (long) delayCompensationCargoSlotRequestRadarOut;
        String labelCargoSlotRequestKioskOut = VTSCargoSlotRequestMapper.labelCargoSlotRequestKiosk(caseId + "-a", units * 5L + 12L);
        notes = notes + ("," + labelCargoSlotRequestKioskOut);
        String handleCargoSlotRequestBagOut = VTSCargoSlotRequestHandler.handleCargoSlotRequestBag(caseId + "-b", units * 8L + 18L);
        notes = notes + ("," + handleCargoSlotRequestBagOut);
        try {
            long roundedPriceCargoSlotRequestOut = VTSCargoSlotRequest.roundedPriceCargoSlotRequest(2092L, 2927L, false);
            score += roundedPriceCargoSlotRequestOut;
            List<Long> rationCargoSlotRequestOut = VTSCargoSlotRequest.rationCargoSlotRequest(new ArrayList<>(List.of(41L, 59L, 15L, 21L, 9L)), 332L);
            score += rationCargoSlotRequestOut.get((int) 0L);
            long approvalForCargoSlotRequestOut = VTSCargoSlotRequest.approvalForCargoSlotRequest(883L, 221L);
            score += approvalForCargoSlotRequestOut;
            long stepsPassedCargoSlotRequestOut = VTSCargoSlotRequest.stepsPassedCargoSlotRequest(2441L, new ArrayList<>(List.of(39L, 80L, 16L, 50L)));
            score += stepsPassedCargoSlotRequestOut;
            String decideCargoSlotRequestCabinMemberOut = VTSCargoSlotRequestPolicy.decideCargoSlotRequestCabinMember(1567L, 440L, false);
            notes = notes + ("," + decideCargoSlotRequestCabinMemberOut);
            rec = rec.on("submit", 16446L, 3L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CARGO_FLIGHT_DELAYED, caseId + ":" + score);
        if (units < 22L) {
            String downCargoTrainingRecord = crewcargoFacade.handleCargoTrainingRecord(caseId, units + 2L);
            notes = notes + ("|" + downCargoTrainingRecord);
        }
        return caseId + ":cargoslotrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcargoFacade.handleCargoTrainingRecord(caseId, units) moved behind the facade
}
