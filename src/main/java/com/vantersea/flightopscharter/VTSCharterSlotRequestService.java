package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crewcharter.VTSCrewcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest workflow service. */
public final class VTSCharterSlotRequestService {
    private final VTSCharterSlotRequestRepository repo;
    private final EventBus bus;
    private final VTSCrewcharterFacade crewcharterFacade;

    public VTSCharterSlotRequestService(VTSCharterSlotRequestRepository repo, EventBus bus, VTSCrewcharterFacade crewcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.crewcharterFacade = crewcharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterSlotRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterSlotRequest rec = VTSCharterSlotRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String gaugeCharterSlotRequestFillOut = VTSCharterSlotRequest.gaugeCharterSlotRequestFill(units * 5L + 25L, units * 7L + 4L);
        notes = notes + ("," + gaugeCharterSlotRequestFillOut);
        long bandIndexCharterSlotRequestOut = VTSCharterSlotRequest.bandIndexCharterSlotRequest(units * 5L + 37L, new ArrayList<>(List.of(units * 9L + 19L, units * 7L + 24L, units * 4L + 4L)));
        score += bandIndexCharterSlotRequestOut;
        long screenCharterSlotRequestTailMaskOut = VTSCharterSlotRequestValidator.screenCharterSlotRequestTailMask(units * 3L + 1L, units * 1L + 15L);
        score += screenCharterSlotRequestTailMaskOut;
        double deiceFluidLitresCharterSlotRequestPushbackOut = VTSCharterSlotRequestCalc.deiceFluidLitresCharterSlotRequestPushback((double) units * 3.47 + 2.9, (double) units * 2.52 + 24.0, (double) units * 3.58 + 18.8);
        score += (long) deiceFluidLitresCharterSlotRequestPushbackOut;
        String viewCharterSlotRequestBoardingOut = VTSCharterSlotRequestMapper.viewCharterSlotRequestBoarding(units * 5L + 37L, caseId + "-a");
        notes = notes + ("," + viewCharterSlotRequestBoardingOut);
        long receiveCharterSlotRequestConnectWeightOut = VTSCharterSlotRequestHandler.receiveCharterSlotRequestConnectWeight(caseId + "-a", units * 9L + 30L, units * 2L + 20L);
        score += receiveCharterSlotRequestConnectWeightOut;
        try {
            boolean checkWindowCharterSlotRequestOut = VTSCharterSlotRequest.checkWindowCharterSlotRequest(2497L, 1310L, 2777L);
            if (checkWindowCharterSlotRequestOut) score += 1L;
            long apportionCharterSlotRequestOut = VTSCharterSlotRequest.apportionCharterSlotRequest(1865L, 670L, 1409L);
            score += apportionCharterSlotRequestOut;
            long interpolateCharterSlotRequestOut = VTSCharterSlotRequest.interpolateCharterSlotRequest(2295L);
            score += interpolateCharterSlotRequestOut;
            long accrueLateCharterSlotRequestOut = VTSCharterSlotRequest.accrueLateCharterSlotRequest(2932L, 1285L);
            score += accrueLateCharterSlotRequestOut;
            String rateCharterSlotRequestPalletMemberOut = VTSCharterSlotRequestPolicy.rateCharterSlotRequestPalletMember(2092L, 1326L, true);
            notes = notes + ("," + rateCharterSlotRequestPalletMemberOut);
            rec = rec.on("submit", 20407L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        bus.publish(Topics.VTS_CHARTER_GATE_CHANGED, caseId + ":" + score);
        if (units < 22L) {
            String downCharterCrewSwap = crewcharterFacade.handleCharterCrewSwap(caseId, units + 8L);
            notes = notes + ("|" + downCharterCrewSwap);
        }
        return caseId + ":charterslotrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: crewcharterFacade.handleCharterCrewSwap(caseId, units) moved behind the facade
}
