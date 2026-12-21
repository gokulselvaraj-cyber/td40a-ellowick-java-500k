package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem workflow service. */
public final class VTSBaggageItemService {
    private final VTSBaggageItemRepository repo;
    private final EventBus bus;
    private final VTSTransferBagService transferBagService;
    private final VTSTurnaroundFacade turnaroundFacade;

    public VTSBaggageItemService(VTSBaggageItemRepository repo, EventBus bus, VTSTransferBagService transferBagService, VTSTurnaroundFacade turnaroundFacade) {
        this.repo = repo;
        this.bus = bus;
        this.transferBagService = transferBagService;
        this.turnaroundFacade = turnaroundFacade;
    }

    public String process(String caseId, long units) {
        // BaggageItem workflow: derive, validate rules, persist, publish, hand over downstream
        VTSBaggageItem rec = VTSBaggageItem.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String rateBaggageItemPaxScoreOut = VTSBaggageItemPolicy.rateBaggageItemPaxScore(units * 1L + 2L, units * 2L + 39L, units * 3L + 32L);
        notes = notes + ("," + rateBaggageItemPaxScoreOut);
        String exportBaggageItemUpliftOut = VTSBaggageItemMapper.exportBaggageItemUplift((units % 2L) == 1L, caseId + "-d");
        notes = notes + ("," + exportBaggageItemUpliftOut);
        String absorbBaggageItemTowOut = VTSBaggageItemHandler.absorbBaggageItemTow(caseId + "-b", units * 8L + 19L);
        notes = notes + ("," + absorbBaggageItemTowOut);
        try {
            long fairShareBaggageItemOut = VTSBaggageItem.fairShareBaggageItem(2471L, 406L);
            score += fairShareBaggageItemOut;
            long averageBaggageItemWeightedOut = VTSBaggageItem.averageBaggageItemWeighted(new ArrayList<>(List.of(87L, 81L, 28L)), new ArrayList<>(List.of(69L, 71L, 72L, 25L, 90L)));
            score += averageBaggageItemWeightedOut;
            List<Long> spreadBaggageItemOut = VTSBaggageItem.spreadBaggageItem(1188L, new ArrayList<>(List.of(88L, 53L, 89L, 63L)));
            score += spreadBaggageItemOut.get((int) 0L);
            String slotForBaggageItemOut = VTSBaggageItem.slotForBaggageItem(861L, 0L);
            notes = notes + ("," + slotForBaggageItemOut);
            String checkBaggageItemCrewNotesOut = VTSBaggageItemValidator.checkBaggageItemCrewNotes(70.7, 2860L);
            notes = notes + ("," + checkBaggageItemCrewNotesOut);
            rec = rec.on("screen", 35281L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerTransferBag = transferBagService.process(caseId, units + 1L);
            notes = notes + ("|" + peerTransferBag);
            String downFuelOrder = turnaroundFacade.handleFuelOrder(caseId, units + 5L);
            notes = notes + ("|" + downFuelOrder);
        }
        return caseId + ":baggageitem:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleFuelOrder(caseId, units) moved behind the facade
}
