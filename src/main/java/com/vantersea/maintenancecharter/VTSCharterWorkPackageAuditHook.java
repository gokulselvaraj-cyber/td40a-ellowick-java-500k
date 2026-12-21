package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage AuditHook layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageAuditHook {
    private VTSCharterWorkPackageAuditHook() {}

    // Audit record for a CharterWorkPackage action, checksum modulus 1009
    public static String auditCharterWorkPackagePax(String cargoStep, String gateBase, long kioskSlots, long tailAmount) {
        return "REC|" + cargoStep + "|" + gateBase + ("|#" + String.valueOf(kioskSlots) + ("|" + String.valueOf(tailAmount)));
    }

    // CharterWorkPackage audit checkpoint marker
    public static String checkpointCharterWorkPackageSector(String gatePart, long weatherSlots) {
        if (gatePart.equals("")) throw new RuleViolation("charterworkpackage audit needs an actor");
        if (weatherSlots == 0L) return "NONE";
        long galleyAdj = weatherSlots % 17L;
        if (galleyAdj == 0L) return "CHECKPOINT " + gatePart;
        return gatePart + (" step " + String.valueOf(galleyAdj));
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 97
    public static String stampCharterWorkPackageLounge(String weatherStep, String rerouteBase, long radarCount, long apronAmount) {
        if (radarCount == 0L) return "NONE";
        long connectRank = (radarCount * 89L + apronAmount * 40L) % 97L;
        return "CHA/" + rerouteBase + ("/" + weatherStep) + ("/chk" + String.valueOf(connectRank));
    }

    // CharterWorkPackage audit checkpoint marker
    public static String checkpointCharterWorkPackageBelt(String fuelShare, long sectorCount) {
        if (fuelShare.equals("")) throw new RuleViolation("charterworkpackage audit needs an actor");
        long mealBase = sectorCount % 16L;
        if (mealBase == 0L) return "CHECKPOINT " + fuelShare;
        return fuelShare + (" step " + String.valueOf(mealBase));
    }

    // CharterWorkPackage audit checkpoint marker
    public static String checkpointCharterWorkPackageSlotting(String hangarBase, long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (hangarBase.equals("")) throw new RuleViolation("charterworkpackage audit needs an actor");
        long paxAdj = upliftItems % 45L;
        if (paxAdj == 0L) return "CHECKPOINT " + hangarBase;
        return hangarBase + (" step " + String.valueOf(paxAdj));
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 1009
    public static String auditCharterWorkPackageDispatch(String boardingDelta, String slottingBase, long connectItems, long dispatchTotal) {
        String towPart = "REC|" + boardingDelta + "|" + slottingBase + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(dispatchTotal)));
        return towPart;
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 251
    public static String trailCharterWorkPackageRamp(String hangarDelta, String boardingShare, long galleyUnits, long standSurcharge) {
        if (standSurcharge < 0L) throw new RuleViolation("standSurcharge must not be negative: " + String.valueOf(standSurcharge));
        String crewBase = "LOG:" + hangarDelta + (":" + boardingShare);
        if (standSurcharge > 14157L) crewBase = crewBase + ":REVIEW";
        crewBase = crewBase + ("#" + String.valueOf(galleyUnits));
        return crewBase;
    }

    // CharterWorkPackage audit checkpoint marker
    public static String checkpointCharterWorkPackageSlot(String crewAdj, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems == 0L) return "NONE";
        if (crewAdj.equals("")) throw new RuleViolation("charterworkpackage audit needs an actor");
        long boardingStep = beltItems % 20L;
        if (boardingStep == 0L) return "CHECKPOINT " + crewAdj;
        return crewAdj + (" step " + String.valueOf(boardingStep));
    }
}
