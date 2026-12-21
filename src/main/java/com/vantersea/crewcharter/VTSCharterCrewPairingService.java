package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing workflow service. */
public final class VTSCharterCrewPairingService {
    private final VTSCharterCrewPairingRepository repo;
    private final EventBus bus;
    private final VTSCharterDutyRosterService charterDutyRosterService;
    private final VTSCharterCrewSwapService charterCrewSwapService;
    private final VTSBaggagecharterFacade baggagecharterFacade;

    public VTSCharterCrewPairingService(VTSCharterCrewPairingRepository repo, EventBus bus, VTSCharterDutyRosterService charterDutyRosterService, VTSCharterCrewSwapService charterCrewSwapService, VTSBaggagecharterFacade baggagecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterDutyRosterService = charterDutyRosterService;
        this.charterCrewSwapService = charterCrewSwapService;
        this.baggagecharterFacade = baggagecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterCrewPairing workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterCrewPairing rec = VTSCharterCrewPairing.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long parityCharterCrewPairingOut = VTSCharterCrewPairing.parityCharterCrewPairing(units * 2L + 10L);
        score += parityCharterCrewPairingOut;
        long countSwitchesCharterCrewPairingOut = VTSCharterCrewPairing.countSwitchesCharterCrewPairing(new ArrayList<>(List.of(units * 6L + 30L, units * 5L + 31L, units * 2L + 20L, units * 8L + 13L, units * 6L + 20L)));
        score += countSwitchesCharterCrewPairingOut;
        double turnBufferMinCharterCrewPairingHoldOut = VTSCharterCrewPairingCalc.turnBufferMinCharterCrewPairingHold((double) units * 2.59 + 4.6, (double) units * 3.64 + 29.7, (double) units * 3.38 + 1.5, (double) units * 2.07 + 24.7);
        score += (long) turnBufferMinCharterCrewPairingHoldOut;
        String digestCharterCrewPairingFuelOut = VTSCharterCrewPairingMapper.digestCharterCrewPairingFuel((double) units * 2.2 + 18.2, caseId + "-b");
        notes = notes + ("," + digestCharterCrewPairingFuelOut);
        try {
            String windowForCharterCrewPairingOut = VTSCharterCrewPairing.windowForCharterCrewPairing(939L, 5L);
            notes = notes + ("," + windowForCharterCrewPairingOut);
            long trendCharterCrewPairingOutlookOut = VTSCharterCrewPairing.trendCharterCrewPairingOutlook(new ArrayList<>(List.of(80L, 20L, 12L, 43L, 5L)), 1368L);
            score += trendCharterCrewPairingOutlookOut;
            String slotForCharterCrewPairingOut = VTSCharterCrewPairing.slotForCharterCrewPairing(1400L, 5L);
            notes = notes + ("," + slotForCharterCrewPairingOut);
            long ageCharterCrewPairingOut = VTSCharterCrewPairing.ageCharterCrewPairing(2606L, 1729L);
            score += ageCharterCrewPairingOut;
            String judgeCharterCrewPairingCabinOut = VTSCharterCrewPairingPolicy.judgeCharterCrewPairingCabin(1124L, 2531L, 2636L);
            notes = notes + ("," + judgeCharterCrewPairingCabinOut);
            String receiveCharterCrewPairingTaxiStrictOut = VTSCharterCrewPairingHandler.receiveCharterCrewPairingTaxiStrict("report", 1486L, 23L);
            notes = notes + ("," + receiveCharterCrewPairingTaxiStrictOut);
            rec = rec.on("assign", 99L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterDutyRoster = charterDutyRosterService.process(caseId, units + 4L);
            notes = notes + ("|" + peerCharterDutyRoster);
            String peerCharterCrewSwap = charterCrewSwapService.process(caseId, units + 2L);
            notes = notes + ("|" + peerCharterCrewSwap);
            String downCharterContainer = baggagecharterFacade.handleCharterContainer(caseId, units + 3L);
            notes = notes + ("|" + downCharterContainer);
        }
        return caseId + ":chartercrewpairing:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterContainer(caseId, units) moved behind the facade
}
