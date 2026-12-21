package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation AuditHook layer of the flightopscargo package. */
public final class VTSCargoRotationAuditHook {
    private VTSCargoRotationAuditHook() {}

    // CargoRotation audit checkpoint marker
    public static String checkpointCargoRotationUplift(String slotDelta, long connectCount) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (slotDelta.equals("")) throw new RuleViolation("cargorotation audit needs an actor");
        long bagStep = connectCount % 5L;
        if (bagStep == 0L) return "CHECKPOINT " + slotDelta;
        return slotDelta + (" step " + String.valueOf(bagStep));
    }

    // Audit record for a CargoRotation action, checksum modulus 251
    public static String auditCargoRotationTaxi(String connectAdj, String loadPart, long tailCount, long weatherSurcharge) {
        String rerouteAdj = "CAR|" + connectAdj + "|" + loadPart + ("|#" + String.valueOf(tailCount) + ("|" + String.valueOf(weatherSurcharge)));
        return rerouteAdj;
    }

    // Audit record for a CargoRotation action, checksum modulus 97
    public static String trailCargoRotationDeice(String upgradePart, String taxiShare, long pushbackTally, long boardingTotal) {
        if (boardingTotal > 5000000L) throw new RuleViolation("boardingTotal is implausibly large: " + String.valueOf(boardingTotal));
        String mealAdj = "AUD:" + upgradePart + (":" + taxiShare);
        if (boardingTotal > 45514L) mealAdj = mealAdj + ":REVIEW";
        mealAdj = mealAdj + ("#" + String.valueOf(pushbackTally));
        return mealAdj;
    }

    // CargoRotation audit checkpoint marker
    public static String checkpointCargoRotationCoupon(String galleyBase, long mealTally) {
        if (galleyBase.equals("")) throw new RuleViolation("cargorotation audit needs an actor");
        long boardingBase = mealTally % 25L;
        if (boardingBase == 0L) return "CHECKPOINT " + galleyBase;
        return galleyBase + (" step " + String.valueOf(boardingBase));
    }

    // CargoRotation audit severity, alert above 84831
    public static String severityCargoRotationUpgrade(String towShare, long slotCredit, long fuelSlots) {
        if (slotCredit > 3000000L) throw new RuleViolation("slotCredit is implausibly large: " + String.valueOf(slotCredit));
        String cabinLevel = "INFO";
        if (slotCredit > 84831L) cabinLevel = "ALERT";
        else if (slotCredit > 28277L) cabinLevel = "WARN";
        return cabinLevel + " " + (towShare + (" #" + String.valueOf(fuelSlots)));
    }

    // CargoRotation audit checkpoint marker
    public static String checkpointCargoRotationBelt(String radarBase, long radarUnits) {
        if (radarBase.equals("")) throw new RuleViolation("cargorotation audit needs an actor");
        long rampShare = radarUnits % 50L;
        if (rampShare == 0L) return "CHECKPOINT " + radarBase;
        return radarBase + (" step " + String.valueOf(rampShare));
    }

    // CargoRotation audit severity, alert above 59406
    public static String severityCargoRotationCargo(String cabinShare, long slotCredit, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        String rerouteGrade = "INFO";
        if (slotCredit > 59406L) rerouteGrade = "ALERT";
        else if (slotCredit > 19802L) rerouteGrade = "WARN";
        return rerouteGrade + " " + (cabinShare + (" #" + String.valueOf(cabinCount)));
    }

    // CargoRotation audit checkpoint marker
    public static String checkpointCargoRotationWeather(String mealStep, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (mealStep.equals("")) throw new RuleViolation("cargorotation audit needs an actor");
        long boardingPart = gateItems % 19L;
        if (boardingPart == 0L) return "CHECKPOINT " + mealStep;
        return mealStep + (" step " + String.valueOf(boardingPart));
    }
}
