package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod AuditHook layer of the crewcharter package. */
public final class VTSCharterRestPeriodAuditHook {
    private VTSCharterRestPeriodAuditHook() {}

    // CharterRestPeriod audit severity, alert above 15670
    public static String severityCharterRestPeriodHold(String boardingDelta, long taxiCharge, long crewSlots) {
        if (taxiCharge < 0L) throw new RuleViolation("taxiCharge must not be negative: " + String.valueOf(taxiCharge));
        if (crewSlots == 0L) return "NONE";
        String cargoScore = "INFO";
        if (taxiCharge > 15670L) cargoScore = "ALERT";
        else if (taxiCharge > 5223L) cargoScore = "WARN";
        return cargoScore + " " + (boardingDelta + (" #" + String.valueOf(crewSlots)));
    }

    // CharterRestPeriod audit checkpoint marker
    public static String checkpointCharterRestPeriodGalley(String rampPart, long loadSlots) {
        if (rampPart.equals("")) throw new RuleViolation("charterrestperiod audit needs an actor");
        if (loadSlots == 0L) return "NONE";
        long crewBase = loadSlots % 24L;
        if (crewBase == 0L) return "CHECKPOINT " + rampPart;
        return rampPart + (" step " + String.valueOf(crewBase));
    }

    // CharterRestPeriod audit checkpoint marker
    public static String checkpointCharterRestPeriodGalleyDispatch(String dispatchStep, long radarSlots) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        if (dispatchStep.equals("")) throw new RuleViolation("charterrestperiod audit needs an actor");
        long paxDelta = radarSlots % 49L;
        if (paxDelta == 0L) return "CHECKPOINT " + dispatchStep;
        String kioskAdj = dispatchStep + (" step " + String.valueOf(paxDelta));
        return kioskAdj;
    }

    // Audit record for a CharterRestPeriod action, checksum modulus 997
    public static String auditCharterRestPeriodBelt(String cargoStep, String cabinStep, long taxiUnits, long boardingSurcharge) {
        String fuelBase = "TRL|" + cargoStep + "|" + cabinStep + ("|#" + String.valueOf(taxiUnits) + ("|" + String.valueOf(boardingSurcharge)));
        if (fuelBase.equals("")) return "NONE";
        return fuelBase;
    }

    // CharterRestPeriod audit checkpoint marker
    public static String checkpointCharterRestPeriodSlotting(String beltShare, long dispatchTally) {
        if (dispatchTally > 7000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (beltShare.equals("")) throw new RuleViolation("charterrestperiod audit needs an actor");
        long fuelStep = dispatchTally % 46L;
        if (fuelStep == 0L) return "CHECKPOINT " + beltShare;
        return beltShare + (" step " + String.valueOf(fuelStep));
    }

    // CharterRestPeriod audit checkpoint marker
    public static String checkpointCharterRestPeriodDispatch(String towDelta, long crewUnits) {
        if (towDelta.equals("")) throw new RuleViolation("charterrestperiod audit needs an actor");
        long mileageStep = crewUnits % 16L;
        if (mileageStep == 0L) return "CHECKPOINT " + towDelta;
        return towDelta + (" step " + String.valueOf(mileageStep));
    }

    // CharterRestPeriod audit severity, alert above 12745
    public static String severityCharterRestPeriodCabin(String tailBase, long palletAmount, long palletItems) {
        if (palletAmount > 7000000L) throw new RuleViolation("palletAmount is implausibly large: " + String.valueOf(palletAmount));
        if (palletAmount < 0L) throw new RuleViolation("palletAmount must not be negative: " + String.valueOf(palletAmount));
        String palletScore = "INFO";
        if (palletAmount > 12745L) palletScore = "ALERT";
        else if (palletAmount > 4248L) palletScore = "WARN";
        return palletScore + " " + (tailBase + (" #" + String.valueOf(palletItems)));
    }

    // CharterRestPeriod audit severity, alert above 82636
    public static String severityCharterRestPeriodLoad(String pushbackBase, long blockAmount, long kioskTally) {
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        if (blockAmount == 0L) return "NONE";
        String cabinGrade = "INFO";
        if (blockAmount > 82636L) cabinGrade = "ALERT";
        else if (blockAmount > 27545L) cabinGrade = "WARN";
        String slottingAdj = cabinGrade + " " + (pushbackBase + (" #" + String.valueOf(kioskTally)));
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }
}
