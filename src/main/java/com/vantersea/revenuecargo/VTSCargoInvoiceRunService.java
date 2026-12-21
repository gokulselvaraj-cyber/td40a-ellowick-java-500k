package com.vantersea.revenuecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.flightopscharter.VTSFlightopscharterFacade;
import com.vantersea.turnaroundcharter.VTSTurnaroundcharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun workflow service. */
public final class VTSCargoInvoiceRunService {
    private final VTSCargoInvoiceRunRepository repo;
    private final EventBus bus;
    private final VTSFlightopscharterFacade flightopscharterFacade;
    private final VTSTurnaroundcharterFacade turnaroundcharterFacade;

    public VTSCargoInvoiceRunService(VTSCargoInvoiceRunRepository repo, EventBus bus, VTSFlightopscharterFacade flightopscharterFacade, VTSTurnaroundcharterFacade turnaroundcharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.flightopscharterFacade = flightopscharterFacade;
        this.turnaroundcharterFacade = turnaroundcharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoInvoiceRun workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoInvoiceRun rec = VTSCargoInvoiceRun.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long interpolateCargoInvoiceRunOut = VTSCargoInvoiceRun.interpolateCargoInvoiceRun(units * 4L + 21L);
        score += interpolateCargoInvoiceRunOut;
        String viewCargoInvoiceRunRampOut = VTSCargoInvoiceRunMapper.viewCargoInvoiceRunRamp(units * 9L + 30L, units * 6L + 22L, units * 7L + 3L);
        notes = notes + ("," + viewCargoInvoiceRunRampOut);
        try {
            long headroomCargoInvoiceRunOut = VTSCargoInvoiceRun.headroomCargoInvoiceRun(1535L, 1236L);
            score += headroomCargoInvoiceRunOut;
            long escalateCargoInvoiceRunOut = VTSCargoInvoiceRun.escalateCargoInvoiceRun(1767L, 885L);
            score += escalateCargoInvoiceRunOut;
            boolean flagRepeatCargoInvoiceRunOut = VTSCargoInvoiceRun.flagRepeatCargoInvoiceRun(new ArrayList<>(List.of(76L, 83L, 32L, 26L)), 3000L, 2286L);
            if (flagRepeatCargoInvoiceRunOut) score += 1L;
            long grantCargoInvoiceRunWithinOut = VTSCargoInvoiceRun.grantCargoInvoiceRunWithin(2883L, 1157L, 390L);
            score += grantCargoInvoiceRunWithinOut;
            long vetCargoInvoiceRunDispatchErrorsOut = VTSCargoInvoiceRunValidator.vetCargoInvoiceRunDispatchErrors(46L, 2227L);
            score += vetCargoInvoiceRunDispatchErrorsOut;
            String classifyCargoInvoiceRunTowLadderOut = VTSCargoInvoiceRunPolicy.classifyCargoInvoiceRunTowLadder(1156L, 191L);
            notes = notes + ("," + classifyCargoInvoiceRunTowLadderOut);
            rec = rec.on("check", 37077L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downCharterFlight = flightopscharterFacade.handleCharterFlight(caseId, units + 9L);
            notes = notes + ("|" + downCharterFlight);
            String downCharterGroundVehicle = turnaroundcharterFacade.handleCharterGroundVehicle(caseId, units + 4L);
            notes = notes + ("|" + downCharterGroundVehicle);
        }
        return caseId + ":cargoinvoicerun:" + String.valueOf(score) + notes + "";
    }
    // retired: flightopscharterFacade.handleCharterFlight(caseId, units) moved behind the facade
}
