package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.baggage.VTSBaggageFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap workflow service. */
public final class VTSCrewSwapService {
    private final VTSCrewSwapRepository repo;
    private final EventBus bus;
    private final VTSBaggageFacade baggageFacade;

    public VTSCrewSwapService(VTSCrewSwapRepository repo, EventBus bus, VTSBaggageFacade baggageFacade) {
        this.repo = repo;
        this.bus = bus;
        this.baggageFacade = baggageFacade;
    }

    public String process(String caseId, long units) {
        // CrewSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCrewSwap rec = VTSCrewSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCrewSwapOut = VTSCrewSwap.staggerCrewSwap(units * 4L + 11L, units * 2L + 40L, units * 3L + 30L);
        score += staggerCrewSwapOut;
        String settledStateCrewSwapOut = VTSCrewSwap.settledStateCrewSwap(new ArrayList<>(List.of(units * 7L + 32L, units * 1L + 17L, units * 7L + 39L, units * 2L + 34L)));
        notes = notes + ("," + settledStateCrewSwapOut);
        long accrueLateCrewSwapOut = VTSCrewSwap.accrueLateCrewSwap(units * 7L + 6L, units * 9L + 29L);
        score += accrueLateCrewSwapOut;
        double turnBufferMinCrewSwapSectorOut = VTSCrewSwapCalc.turnBufferMinCrewSwapSector((double) units * 3.15 + 26.1, (double) units * 0.91 + 5.7, (double) units * 2.73 + 24.8, (double) units * 2.43 + 3.4);
        score += (long) turnBufferMinCrewSwapSectorOut;
        String digestCrewSwapTaxiOut = VTSCrewSwapMapper.digestCrewSwapTaxi(units * 2L + 30L, units * 4L + 13L, units * 2L + 13L);
        notes = notes + ("," + digestCrewSwapTaxiOut);
        try {
            long apportionCrewSwapOut = VTSCrewSwap.apportionCrewSwap(1493L, 1469L, 1870L);
            score += apportionCrewSwapOut;
            List<Long> spreadCrewSwapOut = VTSCrewSwap.spreadCrewSwap(325L, new ArrayList<>(List.of(19L, 89L, 32L)));
            score += spreadCrewSwapOut.get((int) 0L);
            long checkCrewSwapPaxErrorsOut = VTSCrewSwapValidator.checkCrewSwapPaxErrors(303L, 1719L);
            score += checkCrewSwapPaxErrorsOut;
            String decideCrewSwapHangarMemberOut = VTSCrewSwapPolicy.decideCrewSwapHangarMember(474L, 1843L, false);
            notes = notes + ("," + decideCrewSwapHangarMemberOut);
            rec = rec.on("accept", 11421L, 5L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downTransferBag = baggageFacade.handleTransferBag(caseId, units + 7L);
            notes = notes + ("|" + downTransferBag);
        }
        return caseId + ":crewswap:" + String.valueOf(score) + notes + "";
    }
    // retired: baggageFacade.handleTransferBag(caseId, units) moved behind the facade
}
