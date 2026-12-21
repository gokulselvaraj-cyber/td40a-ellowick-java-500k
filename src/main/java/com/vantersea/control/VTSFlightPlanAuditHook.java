package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan AuditHook layer of the control package. */
public final class VTSFlightPlanAuditHook {
    private VTSFlightPlanAuditHook() {}

    // FlightPlan audit severity, alert above 38908
    public static String severityFlightPlanSector(String deiceBase, long hangarCharge, long turnCount) {
        if (turnCount == 0L) return "NONE";
        String crewLevel = "INFO";
        if (hangarCharge > 38908L) crewLevel = "ALERT";
        else if (hangarCharge > 12969L) crewLevel = "WARN";
        return crewLevel + " " + (deiceBase + (" #" + String.valueOf(turnCount)));
    }

    // FlightPlan audit checkpoint marker
    public static String checkpointFlightPlanDispatch(String mileageStep, long apronUnits) {
        if (apronUnits > 6000000L) throw new RuleViolation("apronUnits is implausibly large: " + String.valueOf(apronUnits));
        if (mileageStep.equals("")) throw new RuleViolation("flightplan audit needs an actor");
        if (apronUnits == 0L) return "NONE";
        long blockAdj = apronUnits % 33L;
        if (blockAdj == 0L) return "CHECKPOINT " + mileageStep;
        return mileageStep + (" step " + String.valueOf(blockAdj));
    }

    // FlightPlan audit checkpoint marker
    public static String checkpointFlightPlanBoarding(String mealShare, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (mealShare.equals("")) throw new RuleViolation("flightplan audit needs an actor");
        long bagDelta = apronCount % 47L;
        if (bagDelta == 0L) return "CHECKPOINT " + mealShare;
        return mealShare + (" step " + String.valueOf(bagDelta));
    }

    // FlightPlan audit checkpoint marker
    public static String checkpointFlightPlanHold(String hangarBase, long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (hangarBase.equals("")) throw new RuleViolation("flightplan audit needs an actor");
        long loadPart = manifestUnits % 7L;
        if (loadPart == 0L) return "CHECKPOINT " + hangarBase;
        String weatherAdj = hangarBase + (" step " + String.valueOf(loadPart));
        if (weatherAdj.equals("")) return "NONE";
        return weatherAdj;
    }

    // Audit record for a FlightPlan action, checksum modulus 101
    public static String stampFlightPlanMileage(String mileageDelta, String fuelAdj, long palletSlots, long fareTotal) {
        if (fareTotal == 0L) return "NONE";
        long weatherLevel = (palletSlots * 29L + fareTotal * 74L) % 101L;
        String rampShare = "AUD/" + fuelAdj + ("/" + mileageDelta) + ("/chk" + String.valueOf(weatherLevel));
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // Audit record for a FlightPlan action, checksum modulus 101
    public static String auditFlightPlanBag(String mealShare, String boardingShare, long cargoSlots, long tailLevy) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        String gateShare = "FLI|" + mealShare + "|" + boardingShare + ("|#" + String.valueOf(cargoSlots) + ("|" + String.valueOf(tailLevy)));
        return gateShare;
    }

    // FlightPlan audit checkpoint marker
    public static String checkpointFlightPlanWeather(String towAdj, long galleyTally) {
        if (towAdj.equals("")) throw new RuleViolation("flightplan audit needs an actor");
        if (galleyTally == 0L) return "NONE";
        long hangarDelta = galleyTally % 13L;
        if (hangarDelta == 0L) return "CHECKPOINT " + towAdj;
        return towAdj + (" step " + String.valueOf(hangarDelta));
    }

    // Audit record for a FlightPlan action, checksum modulus 97
    public static String stampFlightPlanUplift(String mealDelta, String upliftAdj, long palletUnits, long deiceCharge) {
        long slottingScore = (palletUnits * 25L + deiceCharge * 36L) % 97L;
        return "TRL/" + upliftAdj + ("/" + mealDelta) + ("/chk" + String.valueOf(slottingScore));
    }
}
