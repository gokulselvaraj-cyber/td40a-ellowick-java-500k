package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.crew.VTSCrewFacade;
import com.vantersea.maintenancecargo.VTSMaintenancecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest workflow service. */
public final class VTSSlotRequestService {
    private final VTSSlotRequestRepository repo;
    private final EventBus bus;
    private final VTSCrewFacade crewFacade;
    private final VTSMaintenancecargoFacade maintenancecargoFacade;

    public VTSSlotRequestService(VTSSlotRequestRepository repo, EventBus bus, VTSCrewFacade crewFacade, VTSMaintenancecargoFacade maintenancecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.crewFacade = crewFacade;
        this.maintenancecargoFacade = maintenancecargoFacade;
    }

    public String process(String caseId, long units) {
        // SlotRequest workflow: derive, validate rules, persist, publish, hand over downstream
        VTSSlotRequest rec = VTSSlotRequest.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long checkDigitSlotRequestOut = VTSSlotRequest.checkDigitSlotRequest(units * 4L + 33L);
        score += checkDigitSlotRequestOut;
        double crewDutyHoursSlotRequestCrewOut = VTSSlotRequestCalc.crewDutyHoursSlotRequestCrew((double) units * 1.37 + 2.7, (double) units * 3.45 + 10.3, (double) units * 3.29 + 24.7);
        score += (long) crewDutyHoursSlotRequestCrewOut;
        String exportSlotRequestBeltOut = VTSSlotRequestMapper.exportSlotRequestBelt(units * 9L + 8L, caseId + "-b");
        notes = notes + ("," + exportSlotRequestBeltOut);
        try {
            long locateSlotRequestTwinOut = VTSSlotRequest.locateSlotRequestTwin(new ArrayList<>(List.of(54L, 13L, 86L)), 1896L, 1769L);
            score += locateSlotRequestTwinOut;
            long prorateSlotRequestDaysOut = VTSSlotRequest.prorateSlotRequestDays(2618L, 2798L, 2182L);
            score += prorateSlotRequestDaysOut;
            long smoothSlotRequestDemandOut = VTSSlotRequest.smoothSlotRequestDemand(new ArrayList<>(List.of(1L, 37L, 20L, 73L)));
            score += smoothSlotRequestDemandOut;
            String windowForSlotRequestOut = VTSSlotRequest.windowForSlotRequest(1329L, 6L);
            notes = notes + ("," + windowForSlotRequestOut);
            boolean checkSlotRequestHangarOut = VTSSlotRequestValidator.checkSlotRequestHangar(1757L, 1925L);
            if (checkSlotRequestHangarOut) score += 1L;
            String rateSlotRequestPushbackMemberOut = VTSSlotRequestPolicy.rateSlotRequestPushbackMember(2216L, 1284L, true);
            notes = notes + ("," + rateSlotRequestPushbackMemberOut);
            rec = rec.on("submit", 26L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCrewSwap = crewFacade.handleCrewSwap(caseId, units + 8L);
            notes = notes + ("|" + downCrewSwap);
            String downCargoEngineRun = maintenancecargoFacade.handleCargoEngineRun(caseId, units + 9L);
            notes = notes + ("|" + downCargoEngineRun);
        }
        return caseId + ":slotrequest:" + String.valueOf(score) + notes + "";
    }
    // retired: crewFacade.handleCrewSwap(caseId, units) moved behind the facade
}
