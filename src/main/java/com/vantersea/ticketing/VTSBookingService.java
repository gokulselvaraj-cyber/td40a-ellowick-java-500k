package com.vantersea.ticketing;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.maintenance.VTSMaintenanceFacade;
import java.util.ArrayList;
import java.util.List;

/** Booking workflow service. */
public final class VTSBookingService {
    private final VTSBookingRepository repo;
    private final EventBus bus;
    private final VTSGroupContractService groupContractService;
    private final VTSSeatMapService seatMapService;
    private final VTSMaintenanceFacade maintenanceFacade;

    public VTSBookingService(VTSBookingRepository repo, EventBus bus, VTSGroupContractService groupContractService, VTSSeatMapService seatMapService, VTSMaintenanceFacade maintenanceFacade) {
        this.repo = repo;
        this.bus = bus;
        this.groupContractService = groupContractService;
        this.seatMapService = seatMapService;
        this.maintenanceFacade = maintenanceFacade;
    }

    public String process(String caseId, long units) {
        // Booking workflow: derive, validate rules, persist, publish, hand over downstream
        VTSBooking rec = VTSBooking.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long escalateBookingOut = VTSBooking.escalateBooking(units * 5L + 16L, units * 1L + 37L);
        score += escalateBookingOut;
        String summaryBookingFareOut = VTSBookingMapper.summaryBookingFare(units * 5L + 19L, caseId + "-c");
        notes = notes + ("," + summaryBookingFareOut);
        try {
            String trailBookingOut = VTSBooking.trailBooking("agent", "desk", 1082L, 1482L);
            notes = notes + ("," + trailBookingOut);
            String settledStateBookingOut = VTSBooking.settledStateBooking(new ArrayList<>(List.of(71L, 39L, 58L, 26L, 3L)));
            notes = notes + ("," + settledStateBookingOut);
            long interpolateBookingOut = VTSBooking.interpolateBooking(2277L);
            score += interpolateBookingOut;
            String vetBookingDispatchNotesOut = VTSBookingValidator.vetBookingDispatchNotes(1250L, 1125L);
            notes = notes + ("," + vetBookingDispatchNotesOut);
            String classifyBookingFareTreeOut = VTSBookingPolicy.classifyBookingFareTree(529L, 2709L, 725L);
            notes = notes + ("," + classifyBookingFareTreeOut);
            rec = rec.on("pay", 13704L, 4L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerGroupContract = groupContractService.process(caseId, units + 5L);
            notes = notes + ("|" + peerGroupContract);
            String peerSeatMap = seatMapService.process(caseId, units + 6L);
            notes = notes + ("|" + peerSeatMap);
            String downHangarSlot = maintenanceFacade.handleHangarSlot(caseId, units + 7L);
            notes = notes + ("|" + downHangarSlot);
        }
        return caseId + ":booking:" + String.valueOf(score) + notes + "";
    }
    // retired: maintenanceFacade.handleHangarSlot(caseId, units) moved behind the facade
}
