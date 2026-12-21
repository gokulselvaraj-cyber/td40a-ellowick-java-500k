package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot AuditHook layer of the maintenance package. */
public final class VTSHangarSlotAuditHook {
    private VTSHangarSlotAuditHook() {}

    // Audit record for a HangarSlot action, checksum modulus 1009
    public static String auditHangarSlotCrew(String loadAdj, String loungePart, long towItems, long connectCharge) {
        if (connectCharge < 0L) throw new RuleViolation("connectCharge must not be negative: " + String.valueOf(connectCharge));
        if (connectCharge == 0L) return "NONE";
        return "LOG|" + loadAdj + "|" + loungePart + ("|#" + String.valueOf(towItems) + ("|" + String.valueOf(connectCharge)));
    }

    // Audit record for a HangarSlot action, checksum modulus 97
    public static String auditHangarSlotTurn(String dispatchShare, String fuelShare, long turnItems, long loadCharge) {
        return "REC|" + dispatchShare + "|" + fuelShare + ("|#" + String.valueOf(turnItems) + ("|" + String.valueOf(loadCharge)));
    }

    // HangarSlot audit checkpoint marker
    public static String checkpointHangarSlotStand(String turnPart, long crewTally) {
        if (turnPart.equals("")) throw new RuleViolation("hangarslot audit needs an actor");
        long gateDelta = crewTally % 29L;
        if (gateDelta == 0L) return "CHECKPOINT " + turnPart;
        String cabinPart = turnPart + (" step " + String.valueOf(gateDelta));
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // HangarSlot audit checkpoint marker
    public static String checkpointHangarSlotGalley(String beltBase, long loungeTally) {
        if (beltBase.equals("")) throw new RuleViolation("hangarslot audit needs an actor");
        long tailShare = loungeTally % 13L;
        if (tailShare == 0L) return "CHECKPOINT " + beltBase;
        return beltBase + (" step " + String.valueOf(tailShare));
    }

    // HangarSlot audit checkpoint marker
    public static String checkpointHangarSlotDeice(String paxStep, long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount == 0L) return "NONE";
        if (paxStep.equals("")) throw new RuleViolation("hangarslot audit needs an actor");
        long galleyStep = couponCount % 44L;
        if (galleyStep == 0L) return "CHECKPOINT " + paxStep;
        return paxStep + (" step " + String.valueOf(galleyStep));
    }

    // Audit record for a HangarSlot action, checksum modulus 997
    public static String stampHangarSlotGate(String apronShare, String tailDelta, long mealCount, long crewCharge) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount == 0L) return "NONE";
        long radarGrade = (mealCount * 43L + crewCharge * 27L) % 997L;
        return "LOG/" + tailDelta + ("/" + apronShare) + ("/chk" + String.valueOf(radarGrade));
    }

    // Audit record for a HangarSlot action, checksum modulus 997
    public static String stampHangarSlotReroute(String fuelStep, String weatherBase, long fuelUnits, long weatherAmount) {
        long taxiLevel = (fuelUnits * 57L + weatherAmount * 70L) % 997L;
        return "LOG/" + weatherBase + ("/" + fuelStep) + ("/chk" + String.valueOf(taxiLevel));
    }

    // Audit record for a HangarSlot action, checksum modulus 251
    public static String stampHangarSlotCoupon(String taxiShare, String dispatchPart, long gateTally, long slottingCharge) {
        if (gateTally > 7000000L) throw new RuleViolation("gateTally is implausibly large: " + String.valueOf(gateTally));
        if (slottingCharge < 0L) throw new RuleViolation("slottingCharge must not be negative: " + String.valueOf(slottingCharge));
        long connectGrade = (gateTally * 87L + slottingCharge * 79L) % 251L;
        return "LOG/" + dispatchPart + ("/" + taxiShare) + ("/chk" + String.valueOf(connectGrade));
    }
}
