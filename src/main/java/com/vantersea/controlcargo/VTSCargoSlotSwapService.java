package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.loungecargo.VTSLoungecargoFacade;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap workflow service. */
public final class VTSCargoSlotSwapService {
    private final VTSCargoSlotSwapRepository repo;
    private final EventBus bus;
    private final VTSCargoDutyLogService cargoDutyLogService;
    private final VTSLoungecargoFacade loungecargoFacade;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoSlotSwapService(VTSCargoSlotSwapRepository repo, EventBus bus, VTSCargoDutyLogService cargoDutyLogService, VTSLoungecargoFacade loungecargoFacade, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoDutyLogService = cargoDutyLogService;
        this.loungecargoFacade = loungecargoFacade;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoSlotSwap workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoSlotSwap rec = VTSCargoSlotSwap.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long splitCargoSlotSwapCreditOut = VTSCargoSlotSwap.splitCargoSlotSwapCredit(units * 6L + 2L, units * 3L + 19L, units * 1L + 30L);
        score += splitCargoSlotSwapCreditOut;
        long overflowCostCargoSlotSwapOut = VTSCargoSlotSwap.overflowCostCargoSlotSwap(units * 5L + 39L, units * 7L + 16L);
        score += overflowCostCargoSlotSwapOut;
        long reconcileCargoSlotSwapOut = VTSCargoSlotSwap.reconcileCargoSlotSwap(new ArrayList<>(List.of(units * 5L + 23L, units * 6L + 19L, units * 6L + 5L, units * 7L + 5L, units * 1L + 36L)), new ArrayList<>(List.of(units * 8L + 4L, units * 3L + 33L, units * 6L + 30L, units * 6L + 21L, units * 3L + 11L)), units * 6L + 2L);
        score += reconcileCargoSlotSwapOut;
        double ancillaryShareCargoSlotSwapKioskOut = VTSCargoSlotSwapCalc.ancillaryShareCargoSlotSwapKiosk((double) units * 0.87 + 7.6, (double) units * 0.76 + 7.8);
        score += (long) ancillaryShareCargoSlotSwapKioskOut;
        String exportCargoSlotSwapApronOut = VTSCargoSlotSwapMapper.exportCargoSlotSwapApron(units * 5L + 12L, units * 4L + 28L);
        notes = notes + ("," + exportCargoSlotSwapApronOut);
        long respondCargoSlotSwapConnectAmountOut = VTSCargoSlotSwapHandler.respondCargoSlotSwapConnectAmount(caseId + "-a", units * 2L + 4L, units * 9L + 35L);
        score += respondCargoSlotSwapConnectAmountOut;
        try {
            long roundedPriceCargoSlotSwapOut = VTSCargoSlotSwap.roundedPriceCargoSlotSwap(2326L, 1361L, true);
            score += roundedPriceCargoSlotSwapOut;
            long forecastCargoSlotSwapRecentOut = VTSCargoSlotSwap.forecastCargoSlotSwapRecent(new ArrayList<>(List.of(19L, 29L, 8L, 86L, 77L)));
            score += forecastCargoSlotSwapRecentOut;
            boolean validateCargoSlotSwapBlockOkOut = VTSCargoSlotSwapValidator.validateCargoSlotSwapBlockOk(252L, 2727L);
            if (validateCargoSlotSwapBlockOkOut) score += 1L;
            rec = rec.on("agree", 25L, 22L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoDutyLog = cargoDutyLogService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoDutyLog);
            String downCargoMealVoucher = loungecargoFacade.handleCargoMealVoucher(caseId, units + 1L);
            notes = notes + ("|" + downCargoMealVoucher);
            String downCargoCurrencyRate = revenuecargoFacade.handleCargoCurrencyRate(caseId, units + 6L);
            notes = notes + ("|" + downCargoCurrencyRate);
        }
        return caseId + ":cargoslotswap:" + String.valueOf(score) + notes + "";
    }
    // retired: loungecargoFacade.handleCargoMealVoucher(caseId, units) moved behind the facade
}
