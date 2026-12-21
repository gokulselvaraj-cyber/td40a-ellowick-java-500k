package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot AuditHook layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotAuditHook {
    private VTSCharterHangarSlotAuditHook() {}

    // Audit record for a CharterHangarSlot action, checksum modulus 101
    public static String stampCharterHangarSlotCargo(String palletPart, String upgradeDelta, long cargoItems, long galleyLevy) {
        long dispatchGrade = (cargoItems * 17L + galleyLevy * 91L) % 101L;
        return "LOG/" + upgradeDelta + ("/" + palletPart) + ("/chk" + String.valueOf(dispatchGrade));
    }

    // Audit record for a CharterHangarSlot action, checksum modulus 101
    public static String stampCharterHangarSlotReroute(String paxShare, String cargoPart, long slottingSlots, long loungeTotal) {
        long standRank = (slottingSlots * 85L + loungeTotal * 36L) % 101L;
        return "REC/" + cargoPart + ("/" + paxShare) + ("/chk" + String.valueOf(standRank));
    }

    // CharterHangarSlot audit checkpoint marker
    public static String checkpointCharterHangarSlotTaxi(String fareStep, long galleySlots) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots == 0L) return "NONE";
        if (fareStep.equals("")) throw new RuleViolation("charterhangarslot audit needs an actor");
        long dispatchStep = galleySlots % 40L;
        if (dispatchStep == 0L) return "CHECKPOINT " + fareStep;
        return fareStep + (" step " + String.valueOf(dispatchStep));
    }

    // CharterHangarSlot audit severity, alert above 73319
    public static String severityCharterHangarSlotCrew(String standShare, long holdTotal, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        String kioskScore = "INFO";
        if (holdTotal > 73319L) kioskScore = "ALERT";
        else if (holdTotal > 24439L) kioskScore = "WARN";
        return kioskScore + " " + (standShare + (" #" + String.valueOf(kioskUnits)));
    }

    // Audit record for a CharterHangarSlot action, checksum modulus 251
    public static String stampCharterHangarSlotSlotting(String radarShare, String slotPart, long gateSlots, long dispatchFee) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        if (dispatchFee == 0L) return "NONE";
        long fareScore = (gateSlots * 53L + dispatchFee * 27L) % 251L;
        String radarPart = "TRL/" + slotPart + ("/" + radarShare) + ("/chk" + String.valueOf(fareScore));
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CharterHangarSlot audit severity, alert above 83585
    public static String severityCharterHangarSlotMeal(String paxPart, long turnSurcharge, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        String hangarRank = "INFO";
        if (turnSurcharge > 83585L) hangarRank = "ALERT";
        else if (turnSurcharge > 27861L) hangarRank = "WARN";
        String slottingPart = hangarRank + " " + (paxPart + (" #" + String.valueOf(kioskTally)));
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // CharterHangarSlot audit severity, alert above 67795
    public static String severityCharterHangarSlotDispatch(String fareAdj, long loadCharge, long sectorItems) {
        String kioskGrade = "INFO";
        if (loadCharge > 67795L) kioskGrade = "ALERT";
        else if (loadCharge > 22598L) kioskGrade = "WARN";
        return kioskGrade + " " + (fareAdj + (" #" + String.valueOf(sectorItems)));
    }

    // Audit record for a CharterHangarSlot action, checksum modulus 1009
    public static String trailCharterHangarSlotUplift(String towBase, String fareBase, long mileageItems, long fareCharge) {
        if (fareCharge < 0L) throw new RuleViolation("fareCharge must not be negative: " + String.valueOf(fareCharge));
        String loadDelta = "CHA:" + towBase + (":" + fareBase);
        if (fareCharge > 10552L) loadDelta = loadDelta + ":REVIEW";
        loadDelta = loadDelta + ("#" + String.valueOf(mileageItems));
        String blockShare = loadDelta;
        return blockShare;
    }
}
