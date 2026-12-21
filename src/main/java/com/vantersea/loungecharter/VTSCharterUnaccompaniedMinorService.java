package com.vantersea.loungecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.revenuecharter.VTSRevenuecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor workflow service. */
public final class VTSCharterUnaccompaniedMinorService {
    private final VTSCharterUnaccompaniedMinorRepository repo;
    private final EventBus bus;
    private final VTSCharterComplaintCaseService charterComplaintCaseService;
    private final VTSRevenuecharterFacade revenuecharterFacade;

    public VTSCharterUnaccompaniedMinorService(VTSCharterUnaccompaniedMinorRepository repo, EventBus bus, VTSCharterComplaintCaseService charterComplaintCaseService, VTSRevenuecharterFacade revenuecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.charterComplaintCaseService = charterComplaintCaseService;
        this.revenuecharterFacade = revenuecharterFacade;
    }

    public String process(String caseId, long units) {
        // CharterUnaccompaniedMinor workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCharterUnaccompaniedMinor rec = VTSCharterUnaccompaniedMinor.derive(caseId, units);
        long score = 0L;
        String notes = "";
        boolean isDuplicateCharterUnaccompaniedMinorOut = VTSCharterUnaccompaniedMinor.isDuplicateCharterUnaccompaniedMinor(new ArrayList<>(List.of(units * 9L + 5L, units * 2L + 3L, units * 3L + 29L, units * 1L + 6L)), units * 2L + 14L, units * 1L + 27L);
        if (isDuplicateCharterUnaccompaniedMinorOut) score += 1L;
        double deiceFluidLitresCharterUnaccompaniedMinorBlockOut = VTSCharterUnaccompaniedMinorCalc.deiceFluidLitresCharterUnaccompaniedMinorBlock((double) units * 3.99 + 1.0, (double) units * 0.93 + 24.8, (double) units * 1.29 + 14.7);
        score += (long) deiceFluidLitresCharterUnaccompaniedMinorBlockOut;
        try {
            long pointsLoadingCharterUnaccompaniedMinorOut = VTSCharterUnaccompaniedMinor.pointsLoadingCharterUnaccompaniedMinor(2922L, 1914L);
            score += pointsLoadingCharterUnaccompaniedMinorOut;
            long luhnCharterUnaccompaniedMinorReferenceOut = VTSCharterUnaccompaniedMinor.luhnCharterUnaccompaniedMinorReference(730L);
            score += luhnCharterUnaccompaniedMinorReferenceOut;
            long modularCharterUnaccompaniedMinorKeyOut = VTSCharterUnaccompaniedMinor.modularCharterUnaccompaniedMinorKey(534L);
            score += modularCharterUnaccompaniedMinorKeyOut;
            long decayedCharterUnaccompaniedMinorBalanceOut = VTSCharterUnaccompaniedMinor.decayedCharterUnaccompaniedMinorBalance(2994L, 1626L);
            score += decayedCharterUnaccompaniedMinorBalanceOut;
            boolean checkCharterUnaccompaniedMinorManifestOut = VTSCharterUnaccompaniedMinorValidator.checkCharterUnaccompaniedMinorManifest(818L, 1019L);
            if (checkCharterUnaccompaniedMinorManifestOut) score += 1L;
            rec = rec.on("collect", 9055L, 7L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCharterComplaintCase = charterComplaintCaseService.process(caseId, units + 8L);
            notes = notes + ("|" + peerCharterComplaintCase);
            String downCharterRefundRequest = revenuecharterFacade.handleCharterRefundRequest(caseId, units + 6L);
            notes = notes + ("|" + downCharterRefundRequest);
        }
        return caseId + ":charterunaccompaniedminor:" + String.valueOf(score) + notes + "";
    }
    // retired: revenuecharterFacade.handleCharterRefundRequest(caseId, units) moved behind the facade
}
