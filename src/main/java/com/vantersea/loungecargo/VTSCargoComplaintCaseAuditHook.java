package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase AuditHook layer of the loungecargo package. */
public final class VTSCargoComplaintCaseAuditHook {
    private VTSCargoComplaintCaseAuditHook() {}

    // Audit record for a CargoComplaintCase action, checksum modulus 997
    public static String trailCargoComplaintCaseBag(String blockBase, String fuelAdj, long cabinCount, long palletTotal) {
        String apronDelta = "TRL:" + blockBase + (":" + fuelAdj);
        if (palletTotal > 51476L) apronDelta = apronDelta + ":REVIEW";
        apronDelta = apronDelta + ("#" + String.valueOf(cabinCount));
        return apronDelta;
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 1009
    public static String stampCargoComplaintCaseGalley(String farePart, String kioskAdj, long loadCount, long beltSurcharge) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        long fareRank = (loadCount * 41L + beltSurcharge * 82L) % 1009L;
        return "AUD/" + kioskAdj + ("/" + farePart) + ("/chk" + String.valueOf(fareRank));
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 251
    public static String stampCargoComplaintCaseBag(String pushbackBase, String cabinStep, long cabinCount, long mileageCredit) {
        long loungeGrade = (cabinCount * 22L + mileageCredit * 64L) % 251L;
        return "LOG/" + cabinStep + ("/" + pushbackBase) + ("/chk" + String.valueOf(loungeGrade));
    }

    // CargoComplaintCase audit severity, alert above 15527
    public static String severityCargoComplaintCaseGalley(String cabinShare, long fuelCharge, long loungeUnits) {
        if (loungeUnits == 0L) return "NONE";
        String slotScore = "INFO";
        if (fuelCharge > 15527L) slotScore = "ALERT";
        else if (fuelCharge > 5175L) slotScore = "WARN";
        return slotScore + " " + (cabinShare + (" #" + String.valueOf(loungeUnits)));
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 1009
    public static String trailCargoComplaintCaseHangar(String manifestShare, String dispatchAdj, long holdUnits, long upliftFee) {
        if (upliftFee > 6000000L) throw new RuleViolation("upliftFee is implausibly large: " + String.valueOf(upliftFee));
        String deiceAdj = "LOG:" + manifestShare + (":" + dispatchAdj);
        if (upliftFee > 71060L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(holdUnits));
        return deiceAdj;
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 101
    public static String stampCargoComplaintCaseBlock(String couponStep, String rerouteStep, long sectorTally, long apronCredit) {
        if (sectorTally > 9000000L) throw new RuleViolation("sectorTally is implausibly large: " + String.valueOf(sectorTally));
        if (apronCredit < 0L) throw new RuleViolation("apronCredit must not be negative: " + String.valueOf(apronCredit));
        long slotScore = (sectorTally * 45L + apronCredit * 97L) % 101L;
        return "TRL/" + rerouteStep + ("/" + couponStep) + ("/chk" + String.valueOf(slotScore));
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 97
    public static String auditCargoComplaintCaseCrew(String turnDelta, String gateBase, long paxCount, long connectCredit) {
        if (connectCredit == 0L) return "NONE";
        return "REC|" + turnDelta + "|" + gateBase + ("|#" + String.valueOf(paxCount) + ("|" + String.valueOf(connectCredit)));
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 101
    public static String trailCargoComplaintCaseRamp(String slottingStep, String mileageBase, long beltSlots, long dispatchTotal) {
        String manifestBase = "AUD:" + slottingStep + (":" + mileageBase);
        if (dispatchTotal > 18883L) manifestBase = manifestBase + ":REVIEW";
        manifestBase = manifestBase + ("#" + String.valueOf(beltSlots));
        return manifestBase;
    }
}
