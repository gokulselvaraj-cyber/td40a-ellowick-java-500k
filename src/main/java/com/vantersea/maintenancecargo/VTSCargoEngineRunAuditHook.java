package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun AuditHook layer of the maintenancecargo package. */
public final class VTSCargoEngineRunAuditHook {
    private VTSCargoEngineRunAuditHook() {}

    // Audit record for a CargoEngineRun action, checksum modulus 997
    public static String trailCargoEngineRunHold(String rerouteShare, String mileageDelta, long sectorUnits, long connectCredit) {
        if (connectCredit > 5000000L) throw new RuleViolation("connectCredit is implausibly large: " + String.valueOf(connectCredit));
        String hangarShare = "AUD:" + rerouteShare + (":" + mileageDelta);
        if (connectCredit > 67466L) hangarShare = hangarShare + ":REVIEW";
        hangarShare = hangarShare + ("#" + String.valueOf(sectorUnits));
        return hangarShare;
    }

    // CargoEngineRun audit severity, alert above 22773
    public static String severityCargoEngineRunBoarding(String towShare, long tailFee, long loungeUnits) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        String mileageGrade = "INFO";
        if (tailFee > 22773L) mileageGrade = "ALERT";
        else if (tailFee > 7591L) mileageGrade = "WARN";
        return mileageGrade + " " + (towShare + (" #" + String.valueOf(loungeUnits)));
    }

    // CargoEngineRun audit checkpoint marker
    public static String checkpointCargoEngineRunTow(String slottingStep, long upliftCount) {
        if (slottingStep.equals("")) throw new RuleViolation("cargoenginerun audit needs an actor");
        long towAdj = upliftCount % 14L;
        if (towAdj == 0L) return "CHECKPOINT " + slottingStep;
        String galleyAdj = slottingStep + (" step " + String.valueOf(towAdj));
        if (galleyAdj.equals("")) return "NONE";
        return galleyAdj;
    }

    // Audit record for a CargoEngineRun action, checksum modulus 97
    public static String stampCargoEngineRunFare(String tailPart, String bagStep, long crewUnits, long radarLevy) {
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        long radarLevel = (crewUnits * 10L + radarLevy * 67L) % 97L;
        String mileageAdj = "LOG/" + bagStep + ("/" + tailPart) + ("/chk" + String.valueOf(radarLevel));
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // Audit record for a CargoEngineRun action, checksum modulus 101
    public static String stampCargoEngineRunFareDispatch(String tailDelta, String manifestDelta, long radarTally, long cabinSurcharge) {
        long cargoGrade = (radarTally * 31L + cabinSurcharge * 60L) % 101L;
        return "TRL/" + manifestDelta + ("/" + tailDelta) + ("/chk" + String.valueOf(cargoGrade));
    }

    // CargoEngineRun audit checkpoint marker
    public static String checkpointCargoEngineRunFare(String cargoShare, long slottingCount) {
        if (cargoShare.equals("")) throw new RuleViolation("cargoenginerun audit needs an actor");
        long sectorPart = slottingCount % 29L;
        if (sectorPart == 0L) return "CHECKPOINT " + cargoShare;
        String slottingShare = cargoShare + (" step " + String.valueOf(sectorPart));
        if (slottingShare.equals("")) return "NONE";
        return slottingShare;
    }

    // CargoEngineRun audit checkpoint marker
    public static String checkpointCargoEngineRunSlotting(String manifestBase, long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally == 0L) return "NONE";
        if (manifestBase.equals("")) throw new RuleViolation("cargoenginerun audit needs an actor");
        long loadDelta = fareTally % 47L;
        if (loadDelta == 0L) return "CHECKPOINT " + manifestBase;
        return manifestBase + (" step " + String.valueOf(loadDelta));
    }

    // Audit record for a CargoEngineRun action, checksum modulus 101
    public static String stampCargoEngineRunBag(String sectorAdj, String towShare, long dispatchItems, long deiceFee) {
        long kioskRank = (dispatchItems * 7L + deiceFee * 86L) % 101L;
        return "CAR/" + towShare + ("/" + sectorAdj) + ("/chk" + String.valueOf(kioskRank));
    }
}
