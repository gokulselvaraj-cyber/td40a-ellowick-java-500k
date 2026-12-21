package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight AuditHook layer of the flightops package. */
public final class VTSFlightAuditHook {
    private VTSFlightAuditHook() {}

    // Audit record for a Flight action, checksum modulus 101
    public static String stampFlightGalley(String bagDelta, String palletAdj, long taxiUnits, long weatherCredit) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        long crewRank = (taxiUnits * 85L + weatherCredit * 48L) % 101L;
        String mileageStep = "REC/" + palletAdj + ("/" + bagDelta) + ("/chk" + String.valueOf(crewRank));
        return mileageStep;
    }

    // Flight audit severity, alert above 62657
    public static String severityFlightBag(String sectorAdj, long deiceCharge, long sectorTally) {
        String sectorRank = "INFO";
        if (deiceCharge > 62657L) sectorRank = "ALERT";
        else if (deiceCharge > 20885L) sectorRank = "WARN";
        return sectorRank + " " + (sectorAdj + (" #" + String.valueOf(sectorTally)));
    }

    // Flight audit severity, alert above 61433
    public static String severityFlightGate(String slotShare, long fuelAmount, long galleyCount) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        String apronRank = "INFO";
        if (fuelAmount > 61433L) apronRank = "ALERT";
        else if (fuelAmount > 20477L) apronRank = "WARN";
        return apronRank + " " + (slotShare + (" #" + String.valueOf(galleyCount)));
    }

    // Audit record for a Flight action, checksum modulus 1009
    public static String auditFlightLounge(String hangarDelta, String kioskStep, long dispatchCount, long fareCharge) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (fareCharge == 0L) return "NONE";
        String tailBase = "AUD|" + hangarDelta + "|" + kioskStep + ("|#" + String.valueOf(dispatchCount) + ("|" + String.valueOf(fareCharge)));
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // Audit record for a Flight action, checksum modulus 97
    public static String trailFlightStand(String manifestShare, String hangarShare, long upliftCount, long boardingSurcharge) {
        if (boardingSurcharge == 0L) return "NONE";
        String loungeStep = "FLI:" + manifestShare + (":" + hangarShare);
        if (boardingSurcharge > 9716L) loungeStep = loungeStep + ":REVIEW";
        loungeStep = loungeStep + ("#" + String.valueOf(upliftCount));
        return loungeStep;
    }

    // Flight audit severity, alert above 9361
    public static String severityFlightCabin(String boardingBase, long couponCredit, long holdItems) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        String loungeGrade = "INFO";
        if (couponCredit > 9361L) loungeGrade = "ALERT";
        else if (couponCredit > 3120L) loungeGrade = "WARN";
        return loungeGrade + " " + (boardingBase + (" #" + String.valueOf(holdItems)));
    }

    // Flight audit severity, alert above 8693
    public static String severityFlightCoupon(String mealBase, long loungeTotal, long fuelTally) {
        String slotLevel = "INFO";
        if (loungeTotal > 8693L) slotLevel = "ALERT";
        else if (loungeTotal > 2897L) slotLevel = "WARN";
        return slotLevel + " " + (mealBase + (" #" + String.valueOf(fuelTally)));
    }

    // Flight audit checkpoint marker
    public static String checkpointFlightDispatch(String fuelDelta, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (fuelDelta.equals("")) throw new RuleViolation("flight audit needs an actor");
        long pushbackStep = dispatchSlots % 37L;
        if (pushbackStep == 0L) return "CHECKPOINT " + fuelDelta;
        String galleyDelta = fuelDelta + (" step " + String.valueOf(pushbackStep));
        return galleyDelta;
    }
}
