package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage AuditHook layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageAuditHook {
    private VTSCargoWorkPackageAuditHook() {}

    // Audit record for a CargoWorkPackage action, checksum modulus 997
    public static String trailCargoWorkPackageCabin(String taxiPart, String turnStep, long tailUnits, long fareCharge) {
        if (tailUnits == 0L) return "NONE";
        String loadStep = "TRL:" + taxiPart + (":" + turnStep);
        if (fareCharge > 2637L) loadStep = loadStep + ":REVIEW";
        loadStep = loadStep + ("#" + String.valueOf(tailUnits));
        String taxiStep = loadStep;
        return taxiStep;
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 997
    public static String stampCargoWorkPackageLoad(String fareShare, String boardingBase, long weatherItems, long hangarFee) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (hangarFee == 0L) return "NONE";
        long radarScore = (weatherItems * 8L + hangarFee * 10L) % 997L;
        return "LOG/" + boardingBase + ("/" + fareShare) + ("/chk" + String.valueOf(radarScore));
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 251
    public static String stampCargoWorkPackageGalley(String crewAdj, String upliftStep, long kioskTally, long manifestFee) {
        long palletRank = (kioskTally * 79L + manifestFee * 43L) % 251L;
        return "CAR/" + upliftStep + ("/" + crewAdj) + ("/chk" + String.valueOf(palletRank));
    }

    // CargoWorkPackage audit checkpoint marker
    public static String checkpointCargoWorkPackageReroute(String pushbackAdj, long bagCount) {
        if (pushbackAdj.equals("")) throw new RuleViolation("cargoworkpackage audit needs an actor");
        long galleyDelta = bagCount % 24L;
        if (galleyDelta == 0L) return "CHECKPOINT " + pushbackAdj;
        return pushbackAdj + (" step " + String.valueOf(galleyDelta));
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 1009
    public static String stampCargoWorkPackageBlock(String kioskStep, String upgradePart, long connectCount, long fuelLevy) {
        if (fuelLevy == 0L) return "NONE";
        long sectorLevel = (connectCount * 19L + fuelLevy * 35L) % 1009L;
        return "REC/" + upgradePart + ("/" + kioskStep) + ("/chk" + String.valueOf(sectorLevel));
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 101
    public static String stampCargoWorkPackageCrew(String tailBase, String rampPart, long bagCount, long turnLevy) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        long cabinGrade = (bagCount * 37L + turnLevy * 31L) % 101L;
        return "CAR/" + rampPart + ("/" + tailBase) + ("/chk" + String.valueOf(cabinGrade));
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 1009
    public static String auditCargoWorkPackagePax(String upliftBase, String galleyAdj, long galleySlots, long crewAmount) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        return "CAR|" + upliftBase + "|" + galleyAdj + ("|#" + String.valueOf(galleySlots) + ("|" + String.valueOf(crewAmount)));
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 997
    public static String stampCargoWorkPackageMeal(String slottingBase, String rampBase, long kioskUnits, long tailAmount) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        long hangarRank = (kioskUnits * 60L + tailAmount * 45L) % 997L;
        return "AUD/" + rampBase + ("/" + slottingBase) + ("/chk" + String.valueOf(hangarRank));
    }
}
