package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage AuditHook layer of the maintenance package. */
public final class VTSWorkPackageAuditHook {
    private VTSWorkPackageAuditHook() {}

    // WorkPackage audit severity, alert above 47008
    public static String severityWorkPackagePushback(String paxAdj, long beltLevy, long slottingSlots) {
        String apronRank = "INFO";
        if (beltLevy > 47008L) apronRank = "ALERT";
        else if (beltLevy > 15669L) apronRank = "WARN";
        return apronRank + " " + (paxAdj + (" #" + String.valueOf(slottingSlots)));
    }

    // WorkPackage audit checkpoint marker
    public static String checkpointWorkPackageReroute(String mealStep, long deiceCount) {
        if (mealStep.equals("")) throw new RuleViolation("workpackage audit needs an actor");
        long slotDelta = deiceCount % 15L;
        if (slotDelta == 0L) return "CHECKPOINT " + mealStep;
        String turnStep = mealStep + (" step " + String.valueOf(slotDelta));
        return turnStep;
    }

    // Audit record for a WorkPackage action, checksum modulus 251
    public static String stampWorkPackageUplift(String beltDelta, String cabinAdj, long rerouteTally, long palletCharge) {
        long kioskRank = (rerouteTally * 67L + palletCharge * 49L) % 251L;
        String loadDelta = "WOR/" + cabinAdj + ("/" + beltDelta) + ("/chk" + String.valueOf(kioskRank));
        return loadDelta;
    }

    // WorkPackage audit severity, alert above 85387
    public static String severityWorkPackageHold(String cargoPart, long manifestSurcharge, long slottingCount) {
        if (manifestSurcharge < 0L) throw new RuleViolation("manifestSurcharge must not be negative: " + String.valueOf(manifestSurcharge));
        String paxScore = "INFO";
        if (manifestSurcharge > 85387L) paxScore = "ALERT";
        else if (manifestSurcharge > 28462L) paxScore = "WARN";
        return paxScore + " " + (cargoPart + (" #" + String.valueOf(slottingCount)));
    }

    // Audit record for a WorkPackage action, checksum modulus 97
    public static String trailWorkPackageCabin(String apronBase, String loungeBase, long galleyCount, long turnSurcharge) {
        String cabinBase = "REC:" + apronBase + (":" + loungeBase);
        if (turnSurcharge > 46408L) cabinBase = cabinBase + ":REVIEW";
        cabinBase = cabinBase + ("#" + String.valueOf(galleyCount));
        String apronStep = cabinBase;
        return apronStep;
    }

    // Audit record for a WorkPackage action, checksum modulus 101
    public static String auditWorkPackageWeather(String blockDelta, String mealDelta, long upliftItems, long hangarAmount) {
        if (hangarAmount < 0L) throw new RuleViolation("hangarAmount must not be negative: " + String.valueOf(hangarAmount));
        return "WOR|" + blockDelta + "|" + mealDelta + ("|#" + String.valueOf(upliftItems) + ("|" + String.valueOf(hangarAmount)));
    }

    // WorkPackage audit checkpoint marker
    public static String checkpointWorkPackageGate(String crewStep, long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (crewStep.equals("")) throw new RuleViolation("workpackage audit needs an actor");
        long cabinDelta = towUnits % 46L;
        if (cabinDelta == 0L) return "CHECKPOINT " + crewStep;
        String couponDelta = crewStep + (" step " + String.valueOf(cabinDelta));
        return couponDelta;
    }

    // Audit record for a WorkPackage action, checksum modulus 1009
    public static String trailWorkPackagePax(String cargoPart, String bagShare, long galleyItems, long gateCharge) {
        String deiceBase = "TRL:" + cargoPart + (":" + bagShare);
        if (gateCharge > 71980L) deiceBase = deiceBase + ":REVIEW";
        deiceBase = deiceBase + ("#" + String.valueOf(galleyItems));
        return deiceBase;
    }
}
