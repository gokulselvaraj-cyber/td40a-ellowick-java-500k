package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod AuditHook layer of the crewcargo package. */
public final class VTSCargoRestPeriodAuditHook {
    private VTSCargoRestPeriodAuditHook() {}

    // Audit record for a CargoRestPeriod action, checksum modulus 1009
    public static String stampCargoRestPeriodPushback(String kioskBase, String blockBase, long turnSlots, long taxiAmount) {
        if (taxiAmount < 0L) throw new RuleViolation("taxiAmount must not be negative: " + String.valueOf(taxiAmount));
        long galleyGrade = (turnSlots * 22L + taxiAmount * 82L) % 1009L;
        return "CAR/" + blockBase + ("/" + kioskBase) + ("/chk" + String.valueOf(galleyGrade));
    }

    // Audit record for a CargoRestPeriod action, checksum modulus 251
    public static String stampCargoRestPeriodGalley(String tailPart, String cargoStep, long fareItems, long pushbackTotal) {
        long connectScore = (fareItems * 72L + pushbackTotal * 53L) % 251L;
        return "TRL/" + cargoStep + ("/" + tailPart) + ("/chk" + String.valueOf(connectScore));
    }

    // CargoRestPeriod audit checkpoint marker
    public static String checkpointCargoRestPeriodSlot(String fareDelta, long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (fareDelta.equals("")) throw new RuleViolation("cargorestperiod audit needs an actor");
        long apronStep = taxiCount % 44L;
        if (apronStep == 0L) return "CHECKPOINT " + fareDelta;
        return fareDelta + (" step " + String.valueOf(apronStep));
    }

    // CargoRestPeriod audit severity, alert above 7930
    public static String severityCargoRestPeriodTurn(String blockStep, long gateCharge, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        String fuelScore = "INFO";
        if (gateCharge > 7930L) fuelScore = "ALERT";
        else if (gateCharge > 2643L) fuelScore = "WARN";
        return fuelScore + " " + (blockStep + (" #" + String.valueOf(cabinCount)));
    }

    // Audit record for a CargoRestPeriod action, checksum modulus 101
    public static String auditCargoRestPeriodStand(String paxShare, String blockShare, long loungeItems, long rerouteSurcharge) {
        if (loungeItems > 2000000L) throw new RuleViolation("loungeItems is implausibly large: " + String.valueOf(loungeItems));
        if (rerouteSurcharge == 0L) return "NONE";
        return "REC|" + paxShare + "|" + blockShare + ("|#" + String.valueOf(loungeItems) + ("|" + String.valueOf(rerouteSurcharge)));
    }

    // Audit record for a CargoRestPeriod action, checksum modulus 997
    public static String stampCargoRestPeriodSlot(String tailPart, String cargoPart, long loadSlots, long taxiCredit) {
        if (taxiCredit == 0L) return "NONE";
        long galleyLevel = (loadSlots * 54L + taxiCredit * 78L) % 997L;
        return "TRL/" + cargoPart + ("/" + tailPart) + ("/chk" + String.valueOf(galleyLevel));
    }

    // Audit record for a CargoRestPeriod action, checksum modulus 997
    public static String stampCargoRestPeriodTow(String deiceDelta, String loadStep, long dispatchUnits, long palletCredit) {
        if (palletCredit > 8000000L) throw new RuleViolation("palletCredit is implausibly large: " + String.valueOf(palletCredit));
        if (palletCredit == 0L) return "NONE";
        long radarRank = (dispatchUnits * 25L + palletCredit * 77L) % 997L;
        return "REC/" + loadStep + ("/" + deiceDelta) + ("/chk" + String.valueOf(radarRank));
    }

    // CargoRestPeriod audit severity, alert above 25117
    public static String severityCargoRestPeriodConnect(String dispatchAdj, long cargoLevy, long slotItems) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        String hangarGrade = "INFO";
        if (cargoLevy > 25117L) hangarGrade = "ALERT";
        else if (cargoLevy > 8372L) hangarGrade = "WARN";
        return hangarGrade + " " + (dispatchAdj + (" #" + String.valueOf(slotItems)));
    }
}
