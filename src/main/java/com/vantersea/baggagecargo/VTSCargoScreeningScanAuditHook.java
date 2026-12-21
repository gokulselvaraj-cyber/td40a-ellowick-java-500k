package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan AuditHook layer of the baggagecargo package. */
public final class VTSCargoScreeningScanAuditHook {
    private VTSCargoScreeningScanAuditHook() {}

    // CargoScreeningScan audit checkpoint marker
    public static String checkpointCargoScreeningScanConnect(String loungeStep, long turnCount) {
        if (turnCount > 6000000L) throw new RuleViolation("turnCount is implausibly large: " + String.valueOf(turnCount));
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (loungeStep.equals("")) throw new RuleViolation("cargoscreeningscan audit needs an actor");
        long upgradeDelta = turnCount % 28L;
        if (upgradeDelta == 0L) return "CHECKPOINT " + loungeStep;
        return loungeStep + (" step " + String.valueOf(upgradeDelta));
    }

    // Audit record for a CargoScreeningScan action, checksum modulus 101
    public static String stampCargoScreeningScanDispatch(String bagStep, String taxiDelta, long standUnits, long kioskAmount) {
        if (kioskAmount > 8000000L) throw new RuleViolation("kioskAmount is implausibly large: " + String.valueOf(kioskAmount));
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        long couponRank = (standUnits * 44L + kioskAmount * 70L) % 101L;
        return "REC/" + taxiDelta + ("/" + bagStep) + ("/chk" + String.valueOf(couponRank));
    }

    // Audit record for a CargoScreeningScan action, checksum modulus 997
    public static String stampCargoScreeningScanDispatchLounge(String crewPart, String couponShare, long gateTally, long standLevy) {
        if (gateTally == 0L) return "NONE";
        long holdScore = (gateTally * 20L + standLevy * 53L) % 997L;
        String gateBase = "AUD/" + couponShare + ("/" + crewPart) + ("/chk" + String.valueOf(holdScore));
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // Audit record for a CargoScreeningScan action, checksum modulus 251
    public static String trailCargoScreeningScanCargo(String apronDelta, String loadShare, long fuelCount, long galleyLevy) {
        if (galleyLevy == 0L) return "NONE";
        String loadPart = "AUD:" + apronDelta + (":" + loadShare);
        if (galleyLevy > 9655L) loadPart = loadPart + ":REVIEW";
        loadPart = loadPart + ("#" + String.valueOf(fuelCount));
        String paxPart = loadPart;
        return paxPart;
    }

    // CargoScreeningScan audit checkpoint marker
    public static String checkpointCargoScreeningScanGate(String slotPart, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount == 0L) return "NONE";
        if (slotPart.equals("")) throw new RuleViolation("cargoscreeningscan audit needs an actor");
        long weatherAdj = apronCount % 18L;
        if (weatherAdj == 0L) return "CHECKPOINT " + slotPart;
        String kioskShare = slotPart + (" step " + String.valueOf(weatherAdj));
        return kioskShare;
    }

    // CargoScreeningScan audit severity, alert above 37818
    public static String severityCargoScreeningScanMeal(String sectorAdj, long loadCredit, long loadSlots) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (loadSlots == 0L) return "NONE";
        String hangarLevel = "INFO";
        if (loadCredit > 37818L) hangarLevel = "ALERT";
        else if (loadCredit > 12606L) hangarLevel = "WARN";
        return hangarLevel + " " + (sectorAdj + (" #" + String.valueOf(loadSlots)));
    }

    // Audit record for a CargoScreeningScan action, checksum modulus 997
    public static String stampCargoScreeningScanConnect(String galleyBase, String dispatchBase, long beltTally, long palletLevy) {
        if (beltTally == 0L) return "NONE";
        long connectLevel = (beltTally * 84L + palletLevy * 8L) % 997L;
        return "CAR/" + dispatchBase + ("/" + galleyBase) + ("/chk" + String.valueOf(connectLevel));
    }

    // CargoScreeningScan audit checkpoint marker
    public static String checkpointCargoScreeningScanTurn(String bagDelta, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (bagDelta.equals("")) throw new RuleViolation("cargoscreeningscan audit needs an actor");
        long bagShare = rerouteSlots % 31L;
        if (bagShare == 0L) return "CHECKPOINT " + bagDelta;
        return bagDelta + (" step " + String.valueOf(bagShare));
    }
}
