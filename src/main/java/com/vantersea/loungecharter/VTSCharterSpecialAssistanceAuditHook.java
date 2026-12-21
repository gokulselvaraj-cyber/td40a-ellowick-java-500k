package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance AuditHook layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceAuditHook {
    private VTSCharterSpecialAssistanceAuditHook() {}

    // Audit record for a CharterSpecialAssistance action, checksum modulus 997
    public static String trailCharterSpecialAssistanceReroute(String couponShare, String radarShare, long mileageUnits, long holdFee) {
        String cabinPart = "CHA:" + couponShare + (":" + radarShare);
        if (holdFee > 46285L) cabinPart = cabinPart + ":REVIEW";
        cabinPart = cabinPart + ("#" + String.valueOf(mileageUnits));
        return cabinPart;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 997
    public static String stampCharterSpecialAssistanceDispatch(String fuelShare, String beltAdj, long tailSlots, long crewCharge) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        long palletRank = (tailSlots * 70L + crewCharge * 34L) % 997L;
        return "AUD/" + beltAdj + ("/" + fuelShare) + ("/chk" + String.valueOf(palletRank));
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 1009
    public static String auditCharterSpecialAssistanceLounge(String slottingAdj, String towBase, long taxiTally, long crewFee) {
        if (taxiTally == 0L) return "NONE";
        return "TRL|" + slottingAdj + "|" + towBase + ("|#" + String.valueOf(taxiTally) + ("|" + String.valueOf(crewFee)));
    }

    // CharterSpecialAssistance audit severity, alert above 9393
    public static String severityCharterSpecialAssistanceSlot(String loungeDelta, long beltSurcharge, long upliftSlots) {
        String slottingScore = "INFO";
        if (beltSurcharge > 9393L) slottingScore = "ALERT";
        else if (beltSurcharge > 3131L) slottingScore = "WARN";
        String bagDelta = slottingScore + " " + (loungeDelta + (" #" + String.valueOf(upliftSlots)));
        return bagDelta;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 97
    public static String trailCharterSpecialAssistanceUpgrade(String kioskBase, String farePart, long standItems, long bagLevy) {
        String beltStep = "LOG:" + kioskBase + (":" + farePart);
        if (bagLevy > 57611L) beltStep = beltStep + ":REVIEW";
        beltStep = beltStep + ("#" + String.valueOf(standItems));
        String standPart = beltStep;
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 997
    public static String stampCharterSpecialAssistanceTaxi(String holdAdj, String deiceBase, long cargoUnits, long couponFee) {
        if (couponFee < 0L) throw new RuleViolation("couponFee must not be negative: " + String.valueOf(couponFee));
        if (couponFee == 0L) return "NONE";
        long dispatchGrade = (cargoUnits * 16L + couponFee * 63L) % 997L;
        String sectorBase = "LOG/" + deiceBase + ("/" + holdAdj) + ("/chk" + String.valueOf(dispatchGrade));
        return sectorBase;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 101
    public static String trailCharterSpecialAssistanceCoupon(String cargoShare, String gateDelta, long crewTally, long tailCredit) {
        String loadAdj = "REC:" + cargoShare + (":" + gateDelta);
        if (tailCredit > 27015L) loadAdj = loadAdj + ":REVIEW";
        loadAdj = loadAdj + ("#" + String.valueOf(crewTally));
        String fareAdj = loadAdj;
        return fareAdj;
    }

    // CharterSpecialAssistance audit severity, alert above 3330
    public static String severityCharterSpecialAssistanceGalley(String gateShare, long fareLevy, long turnItems) {
        if (fareLevy == 0L) return "NONE";
        String connectLevel = "INFO";
        if (fareLevy > 3330L) connectLevel = "ALERT";
        else if (fareLevy > 1110L) connectLevel = "WARN";
        return connectLevel + " " + (gateShare + (" #" + String.valueOf(turnItems)));
    }
}
