package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck AuditHook layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckAuditHook {
    private VTSCharterAirworthinessCheckAuditHook() {}

    // CharterAirworthinessCheck audit checkpoint marker
    public static String checkpointCharterAirworthinessCheckPallet(String slottingDelta, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (slottingDelta.equals("")) throw new RuleViolation("charterairworthinesscheck audit needs an actor");
        long dispatchDelta = paxItems % 8L;
        if (dispatchDelta == 0L) return "CHECKPOINT " + slottingDelta;
        return slottingDelta + (" step " + String.valueOf(dispatchDelta));
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 251
    public static String stampCharterAirworthinessCheckTail(String crewPart, String apronDelta, long connectCount, long tailTotal) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (connectCount == 0L) return "NONE";
        long rampScore = (connectCount * 45L + tailTotal * 25L) % 251L;
        String fuelPart = "REC/" + apronDelta + ("/" + crewPart) + ("/chk" + String.valueOf(rampScore));
        if (fuelPart.equals("")) return "NONE";
        return fuelPart;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 997
    public static String trailCharterAirworthinessCheckSlotting(String pushbackPart, String paxDelta, long tailItems, long mileageCharge) {
        if (mileageCharge > 2000000L) throw new RuleViolation("mileageCharge is implausibly large: " + String.valueOf(mileageCharge));
        if (mileageCharge < 0L) throw new RuleViolation("mileageCharge must not be negative: " + String.valueOf(mileageCharge));
        String galleyDelta = "AUD:" + pushbackPart + (":" + paxDelta);
        if (mileageCharge > 13580L) galleyDelta = galleyDelta + ":REVIEW";
        galleyDelta = galleyDelta + ("#" + String.valueOf(tailItems));
        return galleyDelta;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 251
    public static String stampCharterAirworthinessCheckHangar(String bagStep, String loadShare, long fuelUnits, long beltCredit) {
        long hangarGrade = (fuelUnits * 29L + beltCredit * 84L) % 251L;
        String cargoAdj = "AUD/" + loadShare + ("/" + bagStep) + ("/chk" + String.valueOf(hangarGrade));
        if (cargoAdj.equals("")) return "NONE";
        return cargoAdj;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 997
    public static String trailCharterAirworthinessCheckMeal(String rampBase, String paxStep, long cabinSlots, long paxTotal) {
        String mileageBase = "LOG:" + rampBase + (":" + paxStep);
        if (paxTotal > 66801L) mileageBase = mileageBase + ":REVIEW";
        mileageBase = mileageBase + ("#" + String.valueOf(cabinSlots));
        return mileageBase;
    }

    // CharterAirworthinessCheck audit severity, alert above 39181
    public static String severityCharterAirworthinessCheckDispatch(String blockPart, long loadTotal, long turnSlots) {
        if (loadTotal == 0L) return "NONE";
        String upgradeRank = "INFO";
        if (loadTotal > 39181L) upgradeRank = "ALERT";
        else if (loadTotal > 13060L) upgradeRank = "WARN";
        return upgradeRank + " " + (blockPart + (" #" + String.valueOf(turnSlots)));
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 251
    public static String auditCharterAirworthinessCheckMeal(String rampStep, String loadDelta, long upgradeUnits, long weatherCredit) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        String apronStep = "TRL|" + rampStep + "|" + loadDelta + ("|#" + String.valueOf(upgradeUnits) + ("|" + String.valueOf(weatherCredit)));
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 1009
    public static String trailCharterAirworthinessCheckSlottingLounge(String dispatchPart, String tailAdj, long boardingSlots, long loungeTotal) {
        String turnShare = "LOG:" + dispatchPart + (":" + tailAdj);
        if (loungeTotal > 36295L) turnShare = turnShare + ":REVIEW";
        turnShare = turnShare + ("#" + String.valueOf(boardingSlots));
        return turnShare;
    }
}
