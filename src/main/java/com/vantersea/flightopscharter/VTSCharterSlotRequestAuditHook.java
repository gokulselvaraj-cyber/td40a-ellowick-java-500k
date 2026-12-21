package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest AuditHook layer of the flightopscharter package. */
public final class VTSCharterSlotRequestAuditHook {
    private VTSCharterSlotRequestAuditHook() {}

    // Audit record for a CharterSlotRequest action, checksum modulus 251
    public static String auditCharterSlotRequestApron(String galleyStep, String upliftBase, long standItems, long manifestCredit) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        return "AUD|" + galleyStep + "|" + upliftBase + ("|#" + String.valueOf(standItems) + ("|" + String.valueOf(manifestCredit)));
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 101
    public static String stampCharterSlotRequestPushback(String bagStep, String weatherAdj, long radarTally, long palletSurcharge) {
        if (palletSurcharge < 0L) throw new RuleViolation("palletSurcharge must not be negative: " + String.valueOf(palletSurcharge));
        long turnRank = (radarTally * 32L + palletSurcharge * 86L) % 101L;
        return "AUD/" + weatherAdj + ("/" + bagStep) + ("/chk" + String.valueOf(turnRank));
    }

    // CharterSlotRequest audit severity, alert above 36240
    public static String severityCharterSlotRequestManifest(String bagStep, long kioskLevy, long boardingUnits) {
        if (boardingUnits > 6000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        String loungeLevel = "INFO";
        if (kioskLevy > 36240L) loungeLevel = "ALERT";
        else if (kioskLevy > 12080L) loungeLevel = "WARN";
        return loungeLevel + " " + (bagStep + (" #" + String.valueOf(boardingUnits)));
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 997
    public static String trailCharterSlotRequestDispatch(String mealAdj, String fuelAdj, long hangarCount, long fareTotal) {
        String fuelDelta = "AUD:" + mealAdj + (":" + fuelAdj);
        if (fareTotal > 13631L) fuelDelta = fuelDelta + ":REVIEW";
        fuelDelta = fuelDelta + ("#" + String.valueOf(hangarCount));
        return fuelDelta;
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 251
    public static String stampCharterSlotRequestBag(String hangarStep, String rampPart, long mealCount, long sectorTotal) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        long radarRank = (mealCount * 31L + sectorTotal * 52L) % 251L;
        return "REC/" + rampPart + ("/" + hangarStep) + ("/chk" + String.valueOf(radarRank));
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 251
    public static String auditCharterSlotRequestConnect(String manifestShare, String upliftAdj, long sectorTally, long pushbackFee) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (pushbackFee == 0L) return "NONE";
        return "TRL|" + manifestShare + "|" + upliftAdj + ("|#" + String.valueOf(sectorTally) + ("|" + String.valueOf(pushbackFee)));
    }

    // CharterSlotRequest audit severity, alert above 21357
    public static String severityCharterSlotRequestHold(String manifestDelta, long apronCharge, long weatherSlots) {
        String dispatchGrade = "INFO";
        if (apronCharge > 21357L) dispatchGrade = "ALERT";
        else if (apronCharge > 7119L) dispatchGrade = "WARN";
        return dispatchGrade + " " + (manifestDelta + (" #" + String.valueOf(weatherSlots)));
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 1009
    public static String trailCharterSlotRequestStand(String galleyStep, String blockAdj, long manifestTally, long beltFee) {
        if (beltFee > 8000000L) throw new RuleViolation("beltFee is implausibly large: " + String.valueOf(beltFee));
        if (beltFee < 0L) throw new RuleViolation("beltFee must not be negative: " + String.valueOf(beltFee));
        String deiceAdj = "LOG:" + galleyStep + (":" + blockAdj);
        if (beltFee > 73436L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(manifestTally));
        return deiceAdj;
    }
}
