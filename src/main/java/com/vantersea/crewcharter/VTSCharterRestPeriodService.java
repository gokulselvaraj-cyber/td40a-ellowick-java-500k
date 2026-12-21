package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.baggagecharter.VTSBaggagecharterFacade;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod workflow service. */
public final class VTSCharterRestPeriodService {
    private final VTSCharterRestPeriodRepository repo;
    private final EventBus bus;
    private final VTSCharterCrewSwapService charterCrewSwapService;
    private final VTSBaggagecharterFacade baggagecharterFacade;

    public VTSCharterRestPeriodService(VTSCharterRestPeriodRepository repo, EventBus bus, VTSCharterCrewSwapService charterCrewSwapService, VTSBaggagecharterFacade baggagecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterCrewSwapService = charterCrewSwapService;
        this.baggagecharterFacade = baggagecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterRestPeriod workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterRestPeriod rec = VTSCharterRestPeriod.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long staggerCharterRestPeriodOut = VTSCharterRestPeriod.staggerCharterRestPeriod(units * 5L + 24L, units * 4L + 21L, units * 4L + 18L);
        score += staggerCharterRestPeriodOut;
        boolean isDuplicateCharterRestPeriodOut = VTSCharterRestPeriod.isDuplicateCharterRestPeriod(new ArrayList<>(List.of(units * 5L + 36L, units * 3L + 35L, units * 3L + 29L)), units * 6L + 19L, units * 2L + 39L);
        if (isDuplicateCharterRestPeriodOut) score += 1L;
        long vetCharterRestPeriodPushbackMaskOut = VTSCharterRestPeriodValidator.vetCharterRestPeriodPushbackMask(units * 1L + 1L, units * 8L + 18L);
        score += vetCharterRestPeriodPushbackMaskOut;
        String rateCharterRestPeriodHoldLadderOut = VTSCharterRestPeriodPolicy.rateCharterRestPeriodHoldLadder(units * 2L + 9L, units * 6L + 13L);
        notes = notes + ("," + rateCharterRestPeriodHoldLadderOut);
        double turnBufferMinCharterRestPeriodCabinOut = VTSCharterRestPeriodCalc.turnBufferMinCharterRestPeriodCabin((double) units * 2.77 + 2.1, (double) units * 2.49 + 26.3, (double) units * 2.39 + 27.9, (double) units * 2.19 + 24.1);
        score += (long) turnBufferMinCharterRestPeriodCabinOut;
        String labelCharterRestPeriodWeatherOut = VTSCharterRestPeriodMapper.labelCharterRestPeriodWeather(caseId + "-c", units * 2L + 2L, units * 4L + 32L);
        notes = notes + ("," + labelCharterRestPeriodWeatherOut);
        try {
            long carryOverCharterRestPeriodOut = VTSCharterRestPeriod.carryOverCharterRestPeriod(1332L, 1742L, 40L);
            score += carryOverCharterRestPeriodOut;
            long splitCharterRestPeriodCreditOut = VTSCharterRestPeriod.splitCharterRestPeriodCredit(1159L, 47L, 1234L);
            score += splitCharterRestPeriodCreditOut;
            long weighCharterRestPeriodAgingOut = VTSCharterRestPeriod.weighCharterRestPeriodAging(1041L, 2245L);
            score += weighCharterRestPeriodAgingOut;
            long receiveCharterRestPeriodGateAmountOut = VTSCharterRestPeriodHandler.receiveCharterRestPeriodGateAmount("unknown", 2402L, 785L);
            score += receiveCharterRestPeriodGateAmountOut;
            rec = rec.on("start", 8897L, 20L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterCrewSwap = charterCrewSwapService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCharterCrewSwap);
            String downCharterTransferBag = baggagecharterFacade.handleCharterTransferBag(caseId, units + 4L);
            notes = notes + ("|" + downCharterTransferBag);
        }
        return caseId + ":charterrestperiod:" + String.valueOf(score) + notes + "";
    }
    // retired: baggagecharterFacade.handleCharterTransferBag(caseId, units) moved behind the facade
}
