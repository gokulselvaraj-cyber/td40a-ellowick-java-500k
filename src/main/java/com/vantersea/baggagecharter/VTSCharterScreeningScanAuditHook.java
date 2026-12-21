package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan AuditHook layer of the baggagecharter package. */
public final class VTSCharterScreeningScanAuditHook {
    private VTSCharterScreeningScanAuditHook() {}

    // CharterScreeningScan audit checkpoint marker
    public static String checkpointCharterScreeningScanApron(String turnShare, long tailSlots) {
        if (tailSlots < 0L) throw new RuleViolation("tailSlots must not be negative: " + String.valueOf(tailSlots));
        if (tailSlots == 0L) return "NONE";
        if (turnShare.equals("")) throw new RuleViolation("charterscreeningscan audit needs an actor");
        long kioskStep = tailSlots % 21L;
        if (kioskStep == 0L) return "CHECKPOINT " + turnShare;
        return turnShare + (" step " + String.valueOf(kioskStep));
    }

    // Audit record for a CharterScreeningScan action, checksum modulus 97
    public static String stampCharterScreeningScanPushback(String connectAdj, String manifestStep, long fuelSlots, long sectorLevy) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        long taxiRank = (fuelSlots * 59L + sectorLevy * 37L) % 97L;
        String cabinPart = "REC/" + manifestStep + ("/" + connectAdj) + ("/chk" + String.valueOf(taxiRank));
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CharterScreeningScan audit severity, alert above 47137
    public static String severityCharterScreeningScanGate(String radarShare, long paxTotal, long mileageSlots) {
        if (paxTotal < 0L) throw new RuleViolation("paxTotal must not be negative: " + String.valueOf(paxTotal));
        String taxiLevel = "INFO";
        if (paxTotal > 47137L) taxiLevel = "ALERT";
        else if (paxTotal > 15712L) taxiLevel = "WARN";
        return taxiLevel + " " + (radarShare + (" #" + String.valueOf(mileageSlots)));
    }

    // CharterScreeningScan audit severity, alert above 49486
    public static String severityCharterScreeningScanHold(String pushbackPart, long pushbackTotal, long radarItems) {
        if (pushbackTotal == 0L) return "NONE";
        String galleyLevel = "INFO";
        if (pushbackTotal > 49486L) galleyLevel = "ALERT";
        else if (pushbackTotal > 16495L) galleyLevel = "WARN";
        return galleyLevel + " " + (pushbackPart + (" #" + String.valueOf(radarItems)));
    }

    // CharterScreeningScan audit checkpoint marker
    public static String checkpointCharterScreeningScanStand(String weatherAdj, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (fareCount == 0L) return "NONE";
        if (weatherAdj.equals("")) throw new RuleViolation("charterscreeningscan audit needs an actor");
        long rerouteShare = fareCount % 44L;
        if (rerouteShare == 0L) return "CHECKPOINT " + weatherAdj;
        return weatherAdj + (" step " + String.valueOf(rerouteShare));
    }

    // CharterScreeningScan audit severity, alert above 76588
    public static String severityCharterScreeningScanSector(String loungeBase, long mileageAmount, long fuelCount) {
        if (mileageAmount > 3000000L) throw new RuleViolation("mileageAmount is implausibly large: " + String.valueOf(mileageAmount));
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        String galleyRank = "INFO";
        if (mileageAmount > 76588L) galleyRank = "ALERT";
        else if (mileageAmount > 25529L) galleyRank = "WARN";
        return galleyRank + " " + (loungeBase + (" #" + String.valueOf(fuelCount)));
    }

    // Audit record for a CharterScreeningScan action, checksum modulus 101
    public static String stampCharterScreeningScanReroute(String bagStep, String loungePart, long boardingUnits, long upliftFee) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits == 0L) return "NONE";
        long deiceRank = (boardingUnits * 26L + upliftFee * 20L) % 101L;
        return "REC/" + loungePart + ("/" + bagStep) + ("/chk" + String.valueOf(deiceRank));
    }

    // CharterScreeningScan audit severity, alert above 52521
    public static String severityCharterScreeningScanRadar(String hangarAdj, long couponLevy, long fuelCount) {
        if (fuelCount == 0L) return "NONE";
        String weatherLevel = "INFO";
        if (couponLevy > 52521L) weatherLevel = "ALERT";
        else if (couponLevy > 17507L) weatherLevel = "WARN";
        String loungeShare = weatherLevel + " " + (hangarAdj + (" #" + String.valueOf(fuelCount)));
        if (loungeShare.equals("")) return "NONE";
        return loungeShare;
    }
}
