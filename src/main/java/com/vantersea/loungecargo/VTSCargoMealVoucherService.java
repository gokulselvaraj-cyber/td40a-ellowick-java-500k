package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecargo.VTSRevenuecargoFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher workflow service. */
public final class VTSCargoMealVoucherService {
    private final VTSCargoMealVoucherRepository repo;
    private final EventBus bus;
    private final VTSCargoComplaintCaseService cargoComplaintCaseService;
    private final VTSRevenuecargoFacade revenuecargoFacade;

    public VTSCargoMealVoucherService(VTSCargoMealVoucherRepository repo, EventBus bus, VTSCargoComplaintCaseService cargoComplaintCaseService, VTSRevenuecargoFacade revenuecargoFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoComplaintCaseService = cargoComplaintCaseService;
        this.revenuecargoFacade = revenuecargoFacade;
    }

    public String process(String caseId, long units) {
        // CargoMealVoucher workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoMealVoucher rec = VTSCargoMealVoucher.derive(caseId, units);
        long score = 0L;
        String notes = "";
        String auditCargoMealVoucherOut = VTSCargoMealVoucher.auditCargoMealVoucher(caseId + "-a", caseId + "-a", units * 3L + 21L, units * 6L + 3L);
        notes = notes + ("," + auditCargoMealVoucherOut);
        String judgeCargoMealVoucherTowScoreOut = VTSCargoMealVoucherPolicy.judgeCargoMealVoucherTowScore(units * 4L + 24L, units * 5L + 30L, units * 3L + 23L);
        notes = notes + ("," + judgeCargoMealVoucherTowScoreOut);
        double loadFactorPctCargoMealVoucherFareOut = VTSCargoMealVoucherCalc.loadFactorPctCargoMealVoucherFare((double) units * 3.68 + 3.3, (double) units * 3.73 + 28.5);
        score += (long) loadFactorPctCargoMealVoucherFareOut;
        String labelCargoMealVoucherDispatchOut = VTSCargoMealVoucherMapper.labelCargoMealVoucherDispatch(units * 6L + 9L, units * 3L + 23L);
        notes = notes + ("," + labelCargoMealVoucherDispatchOut);
        boolean reactCargoMealVoucherCrewAcceptsOut = VTSCargoMealVoucherHandler.reactCargoMealVoucherCrewAccepts(caseId + "-c", units * 2L + 11L, units * 3L + 8L);
        if (reactCargoMealVoucherCrewAcceptsOut) score += 1L;
        try {
            List<Long> allocateCargoMealVoucherOut = VTSCargoMealVoucher.allocateCargoMealVoucher(1123L, new ArrayList<>(List.of(34L, 22L, 34L, 47L, 61L)));
            score += allocateCargoMealVoucherOut.get((int) 0L);
            long ageCargoMealVoucherOut = VTSCargoMealVoucher.ageCargoMealVoucher(2824L, 2803L);
            score += ageCargoMealVoucherOut;
            boolean enforceCargoMealVoucherLimitOut = VTSCargoMealVoucher.enforceCargoMealVoucherLimit(9.5, 51.4, 91.7);
            if (enforceCargoMealVoucherLimitOut) score += 1L;
            String checkCargoMealVoucherWeatherNotesOut = VTSCargoMealVoucherValidator.checkCargoMealVoucherWeatherNotes(2481L, 1661L);
            notes = notes + ("," + checkCargoMealVoucherWeatherNotesOut);
            rec = rec.on("redeem", 8791L, 11L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoComplaintCase = cargoComplaintCaseService.process(caseId, units + 9L);
            notes = notes + ("|" + peerCargoComplaintCase);
            String downCargoRevenueCoupon = revenuecargoFacade.handleCargoRevenueCoupon(caseId, units + 2L);
            notes = notes + ("|" + downCargoRevenueCoupon);
        }
        return caseId + ":cargomealvoucher:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecargoFacade.handleCargoRevenueCoupon(caseId, units) moved behind the facade
}
