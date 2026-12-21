package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap AuditHook layer of the ticketingcharter package. */
public final class VTSCharterSeatMapAuditHook {
    private VTSCharterSeatMapAuditHook() {}

    // Audit record for a CharterSeatMap action, checksum modulus 101
    public static String auditCharterSeatMapApron(String hangarShare, String slottingPart, long connectUnits, long beltCredit) {
        if (beltCredit == 0L) return "NONE";
        return "TRL|" + hangarShare + "|" + slottingPart + ("|#" + String.valueOf(connectUnits) + ("|" + String.valueOf(beltCredit)));
    }

    // Audit record for a CharterSeatMap action, checksum modulus 251
    public static String auditCharterSeatMapCabin(String palletAdj, String manifestStep, long upliftItems, long upliftCredit) {
        String cargoShare = "REC|" + palletAdj + "|" + manifestStep + ("|#" + String.valueOf(upliftItems) + ("|" + String.valueOf(upliftCredit)));
        if (cargoShare.equals("")) return "NONE";
        return cargoShare;
    }

    // CharterSeatMap audit checkpoint marker
    public static String checkpointCharterSeatMapTow(String towAdj, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (towAdj.equals("")) throw new RuleViolation("charterseatmap audit needs an actor");
        long blockAdj = blockSlots % 45L;
        if (blockAdj == 0L) return "CHECKPOINT " + towAdj;
        return towAdj + (" step " + String.valueOf(blockAdj));
    }

    // CharterSeatMap audit severity, alert above 32583
    public static String severityCharterSeatMapDeice(String dispatchStep, long towSurcharge, long crewItems) {
        String dispatchRank = "INFO";
        if (towSurcharge > 32583L) dispatchRank = "ALERT";
        else if (towSurcharge > 10861L) dispatchRank = "WARN";
        return dispatchRank + " " + (dispatchStep + (" #" + String.valueOf(crewItems)));
    }

    // Audit record for a CharterSeatMap action, checksum modulus 251
    public static String auditCharterSeatMapCargo(String bagPart, String dispatchPart, long blockCount, long pushbackCredit) {
        if (pushbackCredit < 0L) throw new RuleViolation("pushbackCredit must not be negative: " + String.valueOf(pushbackCredit));
        if (pushbackCredit == 0L) return "NONE";
        return "AUD|" + bagPart + "|" + dispatchPart + ("|#" + String.valueOf(blockCount) + ("|" + String.valueOf(pushbackCredit)));
    }

    // Audit record for a CharterSeatMap action, checksum modulus 997
    public static String stampCharterSeatMapPax(String connectPart, String mileageBase, long hangarUnits, long mealAmount) {
        if (hangarUnits > 5000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        long fareRank = (hangarUnits * 5L + mealAmount * 45L) % 997L;
        return "REC/" + mileageBase + ("/" + connectPart) + ("/chk" + String.valueOf(fareRank));
    }

    // Audit record for a CharterSeatMap action, checksum modulus 1009
    public static String auditCharterSeatMapWeather(String crewShare, String blockAdj, long rampItems, long kioskFee) {
        if (kioskFee < 0L) throw new RuleViolation("kioskFee must not be negative: " + String.valueOf(kioskFee));
        String couponBase = "LOG|" + crewShare + "|" + blockAdj + ("|#" + String.valueOf(rampItems) + ("|" + String.valueOf(kioskFee)));
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // Audit record for a CharterSeatMap action, checksum modulus 251
    public static String stampCharterSeatMapUplift(String galleyPart, String deicePart, long slottingItems, long towFee) {
        if (towFee < 0L) throw new RuleViolation("towFee must not be negative: " + String.valueOf(towFee));
        long fuelGrade = (slottingItems * 16L + towFee * 85L) % 251L;
        return "CHA/" + deicePart + ("/" + galleyPart) + ("/chk" + String.valueOf(fuelGrade));
    }
}
