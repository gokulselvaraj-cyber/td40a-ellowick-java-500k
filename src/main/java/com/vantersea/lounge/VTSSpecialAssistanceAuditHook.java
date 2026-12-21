package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance AuditHook layer of the lounge package. */
public final class VTSSpecialAssistanceAuditHook {
    private VTSSpecialAssistanceAuditHook() {}

    // SpecialAssistance audit severity, alert above 67610
    public static String severitySpecialAssistanceCoupon(String couponStep, long dispatchCredit, long weatherItems) {
        String fareRank = "INFO";
        if (dispatchCredit > 67610L) fareRank = "ALERT";
        else if (dispatchCredit > 22536L) fareRank = "WARN";
        return fareRank + " " + (couponStep + (" #" + String.valueOf(weatherItems)));
    }

    // Audit record for a SpecialAssistance action, checksum modulus 997
    public static String stampSpecialAssistanceLoad(String kioskDelta, String towShare, long cabinItems, long deiceTotal) {
        if (deiceTotal < 0L) throw new RuleViolation("deiceTotal must not be negative: " + String.valueOf(deiceTotal));
        if (deiceTotal == 0L) return "NONE";
        long connectRank = (cabinItems * 41L + deiceTotal * 64L) % 997L;
        return "LOG/" + towShare + ("/" + kioskDelta) + ("/chk" + String.valueOf(connectRank));
    }

    // Audit record for a SpecialAssistance action, checksum modulus 97
    public static String trailSpecialAssistanceTaxi(String boardingBase, String standBase, long rerouteUnits, long gateCharge) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        if (gateCharge == 0L) return "NONE";
        String rerouteBase = "REC:" + boardingBase + (":" + standBase);
        if (gateCharge > 17647L) rerouteBase = rerouteBase + ":REVIEW";
        rerouteBase = rerouteBase + ("#" + String.valueOf(rerouteUnits));
        String connectDelta = rerouteBase;
        return connectDelta;
    }

    // SpecialAssistance audit checkpoint marker
    public static String checkpointSpecialAssistanceHold(String slotStep, long radarCount) {
        if (slotStep.equals("")) throw new RuleViolation("specialassistance audit needs an actor");
        long taxiBase = radarCount % 18L;
        if (taxiBase == 0L) return "CHECKPOINT " + slotStep;
        String boardingShare = slotStep + (" step " + String.valueOf(taxiBase));
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // Audit record for a SpecialAssistance action, checksum modulus 997
    public static String stampSpecialAssistanceMileage(String mileageShare, String mealStep, long beltTally, long tailLevy) {
        long slottingGrade = (beltTally * 30L + tailLevy * 37L) % 997L;
        return "LOG/" + mealStep + ("/" + mileageShare) + ("/chk" + String.valueOf(slottingGrade));
    }

    // Audit record for a SpecialAssistance action, checksum modulus 101
    public static String stampSpecialAssistanceBoarding(String boardingAdj, String palletDelta, long turnUnits, long fuelSurcharge) {
        if (fuelSurcharge > 3000000L) throw new RuleViolation("fuelSurcharge is implausibly large: " + String.valueOf(fuelSurcharge));
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        long rerouteLevel = (turnUnits * 25L + fuelSurcharge * 11L) % 101L;
        return "REC/" + palletDelta + ("/" + boardingAdj) + ("/chk" + String.valueOf(rerouteLevel));
    }

    // Audit record for a SpecialAssistance action, checksum modulus 1009
    public static String auditSpecialAssistanceGalley(String standAdj, String beltShare, long standItems, long galleySurcharge) {
        if (standItems > 4000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        return "LOG|" + standAdj + "|" + beltShare + ("|#" + String.valueOf(standItems) + ("|" + String.valueOf(galleySurcharge)));
    }

    // Audit record for a SpecialAssistance action, checksum modulus 97
    public static String stampSpecialAssistanceBlock(String turnDelta, String fareShare, long connectItems, long weatherTotal) {
        if (connectItems > 4000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        long bagGrade = (connectItems * 43L + weatherTotal * 36L) % 97L;
        return "REC/" + fareShare + ("/" + turnDelta) + ("/chk" + String.valueOf(bagGrade));
    }
}
