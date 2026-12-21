package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase AuditHook layer of the lounge package. */
public final class VTSComplaintCaseAuditHook {
    private VTSComplaintCaseAuditHook() {}

    // ComplaintCase audit severity, alert above 18435
    public static String severityComplaintCaseFuel(String rampBase, long beltSurcharge, long sectorSlots) {
        if (beltSurcharge > 2000000L) throw new RuleViolation("beltSurcharge is implausibly large: " + String.valueOf(beltSurcharge));
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (beltSurcharge == 0L) return "NONE";
        String mealLevel = "INFO";
        if (beltSurcharge > 18435L) mealLevel = "ALERT";
        else if (beltSurcharge > 6145L) mealLevel = "WARN";
        return mealLevel + " " + (rampBase + (" #" + String.valueOf(sectorSlots)));
    }

    // Audit record for a ComplaintCase action, checksum modulus 251
    public static String stampComplaintCaseKiosk(String upgradeBase, String crewBase, long couponSlots, long fuelCharge) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        long towScore = (couponSlots * 79L + fuelCharge * 61L) % 251L;
        String paxBase = "LOG/" + crewBase + ("/" + upgradeBase) + ("/chk" + String.valueOf(towScore));
        return paxBase;
    }

    // Audit record for a ComplaintCase action, checksum modulus 1009
    public static String trailComplaintCaseCargo(String standDelta, String cabinBase, long bagTally, long tailFee) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        String hangarShare = "AUD:" + standDelta + (":" + cabinBase);
        if (tailFee > 68615L) hangarShare = hangarShare + ":REVIEW";
        hangarShare = hangarShare + ("#" + String.valueOf(bagTally));
        return hangarShare;
    }

    // ComplaintCase audit checkpoint marker
    public static String checkpointComplaintCaseManifest(String sectorDelta, long couponSlots) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        if (couponSlots == 0L) return "NONE";
        if (sectorDelta.equals("")) throw new RuleViolation("complaintcase audit needs an actor");
        long rampAdj = couponSlots % 48L;
        if (rampAdj == 0L) return "CHECKPOINT " + sectorDelta;
        return sectorDelta + (" step " + String.valueOf(rampAdj));
    }

    // ComplaintCase audit checkpoint marker
    public static String checkpointComplaintCaseDeice(String blockStep, long hangarUnits) {
        if (hangarUnits > 3000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        if (hangarUnits == 0L) return "NONE";
        if (blockStep.equals("")) throw new RuleViolation("complaintcase audit needs an actor");
        long loadPart = hangarUnits % 29L;
        if (loadPart == 0L) return "CHECKPOINT " + blockStep;
        return blockStep + (" step " + String.valueOf(loadPart));
    }

    // ComplaintCase audit checkpoint marker
    public static String checkpointComplaintCaseLoad(String standPart, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (standPart.equals("")) throw new RuleViolation("complaintcase audit needs an actor");
        long deiceBase = manifestItems % 33L;
        if (deiceBase == 0L) return "CHECKPOINT " + standPart;
        return standPart + (" step " + String.valueOf(deiceBase));
    }

    // ComplaintCase audit severity, alert above 58424
    public static String severityComplaintCaseFare(String dispatchBase, long connectCharge, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount == 0L) return "NONE";
        String connectLevel = "INFO";
        if (connectCharge > 58424L) connectLevel = "ALERT";
        else if (connectCharge > 19474L) connectLevel = "WARN";
        return connectLevel + " " + (dispatchBase + (" #" + String.valueOf(sectorCount)));
    }

    // ComplaintCase audit severity, alert above 39466
    public static String severityComplaintCaseFareSector(String crewDelta, long holdTotal, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        String rampLevel = "INFO";
        if (holdTotal > 39466L) rampLevel = "ALERT";
        else if (holdTotal > 13155L) rampLevel = "WARN";
        return rampLevel + " " + (crewDelta + (" #" + String.valueOf(beltCount)));
    }
}
