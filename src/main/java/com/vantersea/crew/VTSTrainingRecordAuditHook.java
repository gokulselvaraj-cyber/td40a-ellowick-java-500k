package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord AuditHook layer of the crew package. */
public final class VTSTrainingRecordAuditHook {
    private VTSTrainingRecordAuditHook() {}

    // Audit record for a TrainingRecord action, checksum modulus 101
    public static String stampTrainingRecordHold(String rerouteBase, String taxiPart, long galleyItems, long standTotal) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        long turnRank = (galleyItems * 37L + standTotal * 8L) % 101L;
        return "AUD/" + taxiPart + ("/" + rerouteBase) + ("/chk" + String.valueOf(turnRank));
    }

    // TrainingRecord audit severity, alert above 41902
    public static String severityTrainingRecordKiosk(String mealDelta, long hangarCharge, long mileageUnits) {
        if (hangarCharge < 0L) throw new RuleViolation("hangarCharge must not be negative: " + String.valueOf(hangarCharge));
        String connectLevel = "INFO";
        if (hangarCharge > 41902L) connectLevel = "ALERT";
        else if (hangarCharge > 13967L) connectLevel = "WARN";
        return connectLevel + " " + (mealDelta + (" #" + String.valueOf(mileageUnits)));
    }

    // Audit record for a TrainingRecord action, checksum modulus 251
    public static String stampTrainingRecordPallet(String crewStep, String crewBase, long mileageCount, long galleyAmount) {
        if (galleyAmount < 0L) throw new RuleViolation("galleyAmount must not be negative: " + String.valueOf(galleyAmount));
        if (mileageCount == 0L) return "NONE";
        long rampLevel = (mileageCount * 18L + galleyAmount * 52L) % 251L;
        String loadBase = "TRL/" + crewBase + ("/" + crewStep) + ("/chk" + String.valueOf(rampLevel));
        if (loadBase.equals("")) return "NONE";
        return loadBase;
    }

    // TrainingRecord audit severity, alert above 20404
    public static String severityTrainingRecordCoupon(String crewDelta, long kioskAmount, long bagUnits) {
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        String apronRank = "INFO";
        if (kioskAmount > 20404L) apronRank = "ALERT";
        else if (kioskAmount > 6801L) apronRank = "WARN";
        return apronRank + " " + (crewDelta + (" #" + String.valueOf(bagUnits)));
    }

    // TrainingRecord audit checkpoint marker
    public static String checkpointTrainingRecordFuel(String dispatchDelta, long dispatchTally) {
        if (dispatchDelta.equals("")) throw new RuleViolation("trainingrecord audit needs an actor");
        if (dispatchTally == 0L) return "NONE";
        long standShare = dispatchTally % 45L;
        if (standShare == 0L) return "CHECKPOINT " + dispatchDelta;
        String dispatchPart = dispatchDelta + (" step " + String.valueOf(standShare));
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // Audit record for a TrainingRecord action, checksum modulus 997
    public static String trailTrainingRecordBelt(String dispatchAdj, String holdBase, long mealItems, long cargoCharge) {
        String kioskAdj = "AUD:" + dispatchAdj + (":" + holdBase);
        if (cargoCharge > 23393L) kioskAdj = kioskAdj + ":REVIEW";
        kioskAdj = kioskAdj + ("#" + String.valueOf(mealItems));
        return kioskAdj;
    }

    // Audit record for a TrainingRecord action, checksum modulus 97
    public static String auditTrainingRecordBag(String towPart, String bagStep, long manifestItems, long apronAmount) {
        if (manifestItems == 0L) return "NONE";
        String crewPart = "REC|" + towPart + "|" + bagStep + ("|#" + String.valueOf(manifestItems) + ("|" + String.valueOf(apronAmount)));
        return crewPart;
    }

    // TrainingRecord audit checkpoint marker
    public static String checkpointTrainingRecordManifest(String gateDelta, long pushbackUnits) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        if (pushbackUnits == 0L) return "NONE";
        if (gateDelta.equals("")) throw new RuleViolation("trainingrecord audit needs an actor");
        long apronShare = pushbackUnits % 14L;
        if (apronShare == 0L) return "CHECKPOINT " + gateDelta;
        return gateDelta + (" step " + String.valueOf(apronShare));
    }
}
