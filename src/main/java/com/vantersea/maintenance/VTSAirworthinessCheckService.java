package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.control.VTSControlFacade;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck workflow service. */
public final class VTSAirworthinessCheckService {
    private final VTSAirworthinessCheckRepository repo;
    private final EventBus bus;
    private final VTSHangarSlotService hangarSlotService;
    private final VTSControlFacade controlFacade;

    public VTSAirworthinessCheckService(VTSAirworthinessCheckRepository repo, EventBus bus, VTSHangarSlotService hangarSlotService, VTSControlFacade controlFacade) {
        this.repo = repo;
        this.bus = bus;
        this.hangarSlotService = hangarSlotService;
        this.controlFacade = controlFacade;
    }

    public String process(String caseId, long units) {
        // AirworthinessCheck workflow: derive, validate rules, persist, publish, hand over downstream
        VTSAirworthinessCheck rec = VTSAirworthinessCheck.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String stampAirworthinessCheckOut = VTSAirworthinessCheck.stampAirworthinessCheck(caseId + "-a", caseId + "-a", units * 9L + 24L, units * 9L + 27L);
        notes = notes + ("," + stampAirworthinessCheckOut);
        long prorateAirworthinessCheckDaysOut = VTSAirworthinessCheck.prorateAirworthinessCheckDays(units * 3L + 40L, units * 3L + 4L, units * 5L + 23L);
        score += prorateAirworthinessCheckDaysOut;
        long weighAirworthinessCheckAgingOut = VTSAirworthinessCheck.weighAirworthinessCheckAging(units * 8L + 25L, units * 4L + 16L);
        score += weighAirworthinessCheckAgingOut;
        double crewDutyHoursAirworthinessCheckPushbackOut = VTSAirworthinessCheckCalc.crewDutyHoursAirworthinessCheckPushback((double) units * 0.59 + 3.6, (double) units * 1.29 + 16.1, (double) units * 3.15 + 3.8);
        score += (long) crewDutyHoursAirworthinessCheckPushbackOut;
        String digestAirworthinessCheckTaxiOut = VTSAirworthinessCheckMapper.digestAirworthinessCheckTaxi(units * 9L + 24L, caseId + "-b");
        notes = notes + ("," + digestAirworthinessCheckTaxiOut);
        String respondAirworthinessCheckDispatchOut = VTSAirworthinessCheckHandler.respondAirworthinessCheckDispatch(caseId + "-c", units * 9L + 25L);
        notes = notes + ("," + respondAirworthinessCheckDispatchOut);
        try {
            List<Long> rationAirworthinessCheckOut = VTSAirworthinessCheck.rationAirworthinessCheck(new ArrayList<>(List.of(81L, 50L, 14L, 71L)), 974L);
            score += rationAirworthinessCheckOut.get((int) 0L);
            long forecastAirworthinessCheckRecentOut = VTSAirworthinessCheck.forecastAirworthinessCheckRecent(new ArrayList<>(List.of(17L, 57L, 35L)));
            score += forecastAirworthinessCheckRecentOut;
            String hysteresisAirworthinessCheckOut = VTSAirworthinessCheck.hysteresisAirworthinessCheck(58L, "agent");
            notes = notes + ("," + hysteresisAirworthinessCheckOut);
            long checkAirworthinessCheckGalleyErrorsOut = VTSAirworthinessCheckValidator.checkAirworthinessCheckGalleyErrors(340L, 1914L, "C");
            score += checkAirworthinessCheckGalleyErrorsOut;
            rec = rec.on("start", 23L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerHangarSlot = hangarSlotService.process(caseId, units + 2L);
            notes = notes + ("|" + peerHangarSlot);
            String downAirspaceNotice = controlFacade.handleAirspaceNotice(caseId, units + 3L);
            notes = notes + ("|" + downAirspaceNotice);
        }
        return caseId + ":airworthinesscheck:" + String.valueOf(score) + notes + "";
    }
    // retired: controlFacade.handleAirspaceNotice(caseId, units) moved behind the facade
}
