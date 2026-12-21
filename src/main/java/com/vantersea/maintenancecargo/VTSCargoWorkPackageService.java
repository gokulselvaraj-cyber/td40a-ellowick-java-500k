package com.vantersea.maintenancecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;
import com.vantersea.contracts.RuleViolation;
import com.vantersea.controlcargo.VTSControlcargoFacade;
import com.vantersea.loungecharter.VTSLoungecharterFacade;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage workflow service. */
public final class VTSCargoWorkPackageService {
    private final VTSCargoWorkPackageRepository repo;
    private final EventBus bus;
    private final VTSCargoAirworthinessCheckService cargoAirworthinessCheckService;
    private final VTSControlcargoFacade controlcargoFacade;
    private final VTSLoungecharterFacade loungecharterFacade;

    public VTSCargoWorkPackageService(VTSCargoWorkPackageRepository repo, EventBus bus, VTSCargoAirworthinessCheckService cargoAirworthinessCheckService, VTSControlcargoFacade controlcargoFacade, VTSLoungecharterFacade loungecharterFacade) {
        this.repo = repo;
        this.bus = bus;
        this.cargoAirworthinessCheckService = cargoAirworthinessCheckService;
        this.controlcargoFacade = controlcargoFacade;
        this.loungecharterFacade = loungecharterFacade;
    }

    public String process(String caseId, long units) {
        // CargoWorkPackage workflow: derive, validate rules, persist, publish, hand over downstream
        VTSCargoWorkPackage rec = VTSCargoWorkPackage.derive(caseId, units);
        long score = 0L;
        String notes = "";
        long netDifferenceCargoWorkPackageOut = VTSCargoWorkPackage.netDifferenceCargoWorkPackage(new ArrayList<>(List.of(units * 7L + 11L, units * 5L + 1L, units * 3L + 11L)), new ArrayList<>(List.of(units * 8L + 24L, units * 5L + 3L, units * 9L + 2L)), units * 1L + 1L);
        score += netDifferenceCargoWorkPackageOut;
        long splitCargoWorkPackageFeeOut = VTSCargoWorkPackage.splitCargoWorkPackageFee(units * 4L + 25L, units * 4L + 33L, units * 3L + 20L);
        score += splitCargoWorkPackageFeeOut;
        boolean canProcessCargoWorkPackageOut = VTSCargoWorkPackage.canProcessCargoWorkPackage(units * 9L + 26L, units * 6L + 39L, units * 3L + 5L);
        if (canProcessCargoWorkPackageOut) score += 1L;
        String rateCargoWorkPackageTurnLadderOut = VTSCargoWorkPackagePolicy.rateCargoWorkPackageTurnLadder(units * 4L + 32L, units * 3L + 27L);
        notes = notes + ("," + rateCargoWorkPackageTurnLadderOut);
        double ancillaryShareCargoWorkPackageTailOut = VTSCargoWorkPackageCalc.ancillaryShareCargoWorkPackageTail((double) units * 2.77 + 16.6, (double) units * 3.47 + 27.3);
        score += (long) ancillaryShareCargoWorkPackageTailOut;
        String labelCargoWorkPackageSectorOut = VTSCargoWorkPackageMapper.labelCargoWorkPackageSector(caseId + "-c", (units % 2L) == 0L);
        notes = notes + ("," + labelCargoWorkPackageSectorOut);
        try {
            boolean checkWindowCargoWorkPackageOut = VTSCargoWorkPackage.checkWindowCargoWorkPackage(730L, 2308L, 2868L);
            if (checkWindowCargoWorkPackageOut) score += 1L;
            long nearestCargoWorkPackagePointOut = VTSCargoWorkPackage.nearestCargoWorkPackagePoint(318L, new ArrayList<>(List.of(16L, 36L, 75L, 9L)));
            score += nearestCargoWorkPackagePointOut;
            long validateCargoWorkPackageSlottingMaskOut = VTSCargoWorkPackageValidator.validateCargoWorkPackageSlottingMask(51.7, 266L);
            score += validateCargoWorkPackageSlottingMaskOut;
            String receiveCargoWorkPackageHoldOut = VTSCargoWorkPackageHandler.receiveCargoWorkPackageHold("open", 806L);
            notes = notes + ("," + receiveCargoWorkPackageHoldOut);
            rec = rec.on("open", 12905L, 16L);
        } catch (RuleViolation ex) {
            return caseId + ":rejected:" + ex.getMessage();
        }
        repo.save(rec);
        long sameStatus = repo.countByStatus(rec.status());
        score += sameStatus;
        if (units < 22L) {
            String peerCargoAirworthinessCheck = cargoAirworthinessCheckService.process(caseId, units + 5L);
            notes = notes + ("|" + peerCargoAirworthinessCheck);
            String downCargoDiversionCase = controlcargoFacade.handleCargoDiversionCase(caseId, units + 7L);
            notes = notes + ("|" + downCargoDiversionCase);
            String downCharterUnaccompaniedMinor = loungecharterFacade.handleCharterUnaccompaniedMinor(caseId, units + 2L);
            notes = notes + ("|" + downCharterUnaccompaniedMinor);
        }
        return caseId + ":cargoworkpackage:" + String.valueOf(score) + notes + "";
    }
    // retired: controlcargoFacade.handleCargoDiversionCase(caseId, units) moved behind the facade
}
