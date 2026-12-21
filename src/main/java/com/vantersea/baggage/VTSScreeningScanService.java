package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenue.VTSRevenueFacade;
import com.vantersea.turnaround.VTSTurnaroundFacade;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan workflow service. */
public final class VTSScreeningScanService {
    private final VTSScreeningScanRepository repo;
    private final EventBus bus;
    private final VTSTurnaroundFacade turnaroundFacade;
    private final VTSRevenueFacade revenueFacade;

    public VTSScreeningScanService(VTSScreeningScanRepository repo, EventBus bus, VTSTurnaroundFacade turnaroundFacade, VTSRevenueFacade revenueFacade) {
        this.repo = repo;
        this.bus = bus;
        this.turnaroundFacade = turnaroundFacade;
        this.revenueFacade = revenueFacade;
    }

    public String process(String caseId, long units) {
        // ScreeningScan workflow: derive, validate rules, persist, publish, hand over downstream
        VTSScreeningScan rec = VTSScreeningScan.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long grantScreeningScanWithinOut = VTSScreeningScan.grantScreeningScanWithin(units * 3L + 13L, units * 8L + 33L, units * 9L + 17L);
        score += grantScreeningScanWithinOut;
        double ancillaryShareScreeningScanDispatchOut = VTSScreeningScanCalc.ancillaryShareScreeningScanDispatch((double) units * 2.41 + 23.6, (double) units * 2.28 + 18.9);
        score += (long) ancillaryShareScreeningScanDispatchOut;
        String labelScreeningScanBeltOut = VTSScreeningScanMapper.labelScreeningScanBelt(units * 7L + 2L, units * 6L + 31L, units * 4L + 4L);
        notes = notes + ("," + labelScreeningScanBeltOut);
        String reactScreeningScanRampOut = VTSScreeningScanHandler.reactScreeningScanRamp(caseId + "-c", units * 4L + 11L);
        notes = notes + ("," + reactScreeningScanRampOut);
        try {
            long priceScreeningScanFareRateOut = VTSScreeningScan.priceScreeningScanFareRate(452L);
            score += priceScreeningScanFareRateOut;
            long modularScreeningScanKeyOut = VTSScreeningScan.modularScreeningScanKey(1874L);
            score += modularScreeningScanKeyOut;
            String auditScreeningScanOut = VTSScreeningScan.auditScreeningScan("agent", "desk", 718L, 107L);
            notes = notes + ("," + auditScreeningScanOut);
            List<Long> allocateScreeningScanOut = VTSScreeningScan.allocateScreeningScan(1117L, new ArrayList<>(List.of(87L, 90L, 21L, 73L, 51L)));
            score += allocateScreeningScanOut.get((int) 0L);
            long vetScreeningScanBeltMaskOut = VTSScreeningScanValidator.vetScreeningScanBeltMask(849L, 2163L, 864L);
            score += vetScreeningScanBeltMaskOut;
            String judgeScreeningScanSlottingScoreOut = VTSScreeningScanPolicy.judgeScreeningScanSlottingScore(773L, 2503L, 2020L);
            notes = notes + ("," + judgeScreeningScanSlottingScoreOut);
            rec = rec.on("scan", 17965L, 26L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String downFuelOrder = turnaroundFacade.handleFuelOrder(caseId, units + 1L);
            notes = notes + ("|" + downFuelOrder);
            String downRefundRequest = revenueFacade.handleRefundRequest(caseId, units + 2L);
            notes = notes + ("|" + downRefundRequest);
        }
        return caseId + ":screeningscan:" + String.valueOf(score) + notes + "";
    }
    // retired: turnaroundFacade.handleFuelOrder(caseId, units) moved behind the facade
}
