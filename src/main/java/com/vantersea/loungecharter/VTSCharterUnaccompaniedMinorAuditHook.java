package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor AuditHook layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorAuditHook {
    private VTSCharterUnaccompaniedMinorAuditHook() {}

    // CharterUnaccompaniedMinor audit checkpoint marker
    public static String checkpointCharterUnaccompaniedMinorPallet(String rampShare, long palletTally) {
        if (rampShare.equals("")) throw new RuleViolation("charterunaccompaniedminor audit needs an actor");
        long crewPart = palletTally % 11L;
        if (crewPart == 0L) return "CHECKPOINT " + rampShare;
        return rampShare + (" step " + String.valueOf(crewPart));
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 997
    public static String auditCharterUnaccompaniedMinorTaxi(String manifestAdj, String boardingShare, long gateSlots, long deiceAmount) {
        if (gateSlots > 6000000L) throw new RuleViolation("gateSlots is implausibly large: " + String.valueOf(gateSlots));
        return "CHA|" + manifestAdj + "|" + boardingShare + ("|#" + String.valueOf(gateSlots) + ("|" + String.valueOf(deiceAmount)));
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 997
    public static String trailCharterUnaccompaniedMinorKiosk(String slottingPart, String reroutePart, long apronTally, long sectorCredit) {
        String taxiAdj = "CHA:" + slottingPart + (":" + reroutePart);
        if (sectorCredit > 47382L) taxiAdj = taxiAdj + ":REVIEW";
        taxiAdj = taxiAdj + ("#" + String.valueOf(apronTally));
        return taxiAdj;
    }

    // CharterUnaccompaniedMinor audit severity, alert above 39716
    public static String severityCharterUnaccompaniedMinorTurn(String cargoBase, long deiceLevy, long boardingItems) {
        if (deiceLevy > 2000000L) throw new RuleViolation("deiceLevy is implausibly large: " + String.valueOf(deiceLevy));
        if (boardingItems == 0L) return "NONE";
        String loungeLevel = "INFO";
        if (deiceLevy > 39716L) loungeLevel = "ALERT";
        else if (deiceLevy > 13238L) loungeLevel = "WARN";
        return loungeLevel + " " + (cargoBase + (" #" + String.valueOf(boardingItems)));
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 997
    public static String trailCharterUnaccompaniedMinorSector(String crewBase, String turnStep, long holdCount, long standAmount) {
        if (standAmount < 0L) throw new RuleViolation("standAmount must not be negative: " + String.valueOf(standAmount));
        if (holdCount == 0L) return "NONE";
        String loungeBase = "REC:" + crewBase + (":" + turnStep);
        if (standAmount > 45635L) loungeBase = loungeBase + ":REVIEW";
        loungeBase = loungeBase + ("#" + String.valueOf(holdCount));
        String weatherBase = loungeBase;
        return weatherBase;
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 101
    public static String auditCharterUnaccompaniedMinorBoarding(String connectBase, String tailBase, long slotSlots, long couponCharge) {
        if (couponCharge < 0L) throw new RuleViolation("couponCharge must not be negative: " + String.valueOf(couponCharge));
        return "LOG|" + connectBase + "|" + tailBase + ("|#" + String.valueOf(slotSlots) + ("|" + String.valueOf(couponCharge)));
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 997
    public static String stampCharterUnaccompaniedMinorHangar(String taxiAdj, String galleyAdj, long cargoCount, long turnTotal) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        long mileageGrade = (cargoCount * 76L + turnTotal * 80L) % 997L;
        return "AUD/" + galleyAdj + ("/" + taxiAdj) + ("/chk" + String.valueOf(mileageGrade));
    }

    // Audit record for a CharterUnaccompaniedMinor action, checksum modulus 997
    public static String trailCharterUnaccompaniedMinorHold(String dispatchPart, String deiceShare, long apronItems, long sectorLevy) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        String mileageStep = "TRL:" + dispatchPart + (":" + deiceShare);
        if (sectorLevy > 89024L) mileageStep = mileageStep + ":REVIEW";
        mileageStep = mileageStep + ("#" + String.valueOf(apronItems));
        return mileageStep;
    }
}
