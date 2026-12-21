package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck AuditHook layer of the maintenance package. */
public final class VTSAirworthinessCheckAuditHook {
    private VTSAirworthinessCheckAuditHook() {}

    // AirworthinessCheck audit checkpoint marker
    public static String checkpointAirworthinessCheckPallet(String beltBase, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltBase.equals("")) throw new RuleViolation("airworthinesscheck audit needs an actor");
        long upliftAdj = beltItems % 16L;
        if (upliftAdj == 0L) return "CHECKPOINT " + beltBase;
        return beltBase + (" step " + String.valueOf(upliftAdj));
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 997
    public static String auditAirworthinessCheckRadar(String hangarShare, String dispatchAdj, long bagSlots, long weatherAmount) {
        if (weatherAmount > 4000000L) throw new RuleViolation("weatherAmount is implausibly large: " + String.valueOf(weatherAmount));
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        return "TRL|" + hangarShare + "|" + dispatchAdj + ("|#" + String.valueOf(bagSlots) + ("|" + String.valueOf(weatherAmount)));
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 1009
    public static String auditAirworthinessCheckDispatch(String palletBase, String tailPart, long dispatchSlots, long fuelLevy) {
        return "LOG|" + palletBase + "|" + tailPart + ("|#" + String.valueOf(dispatchSlots) + ("|" + String.valueOf(fuelLevy)));
    }

    // AirworthinessCheck audit checkpoint marker
    public static String checkpointAirworthinessCheckSlot(String tailShare, long galleyTally) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        if (tailShare.equals("")) throw new RuleViolation("airworthinesscheck audit needs an actor");
        long galleyAdj = galleyTally % 30L;
        if (galleyAdj == 0L) return "CHECKPOINT " + tailShare;
        String beltShare = tailShare + (" step " + String.valueOf(galleyAdj));
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // AirworthinessCheck audit severity, alert above 71957
    public static String severityAirworthinessCheckManifest(String apronPart, long hangarSurcharge, long crewSlots) {
        String slottingLevel = "INFO";
        if (hangarSurcharge > 71957L) slottingLevel = "ALERT";
        else if (hangarSurcharge > 23985L) slottingLevel = "WARN";
        return slottingLevel + " " + (apronPart + (" #" + String.valueOf(crewSlots)));
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 101
    public static String auditAirworthinessCheckPax(String galleyStep, String towBase, long couponUnits, long connectCredit) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        return "REC|" + galleyStep + "|" + towBase + ("|#" + String.valueOf(couponUnits) + ("|" + String.valueOf(connectCredit)));
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 1009
    public static String auditAirworthinessCheckTurn(String beltStep, String deiceStep, long rampTally, long deiceCredit) {
        if (deiceCredit < 0L) throw new RuleViolation("deiceCredit must not be negative: " + String.valueOf(deiceCredit));
        String gateStep = "LOG|" + beltStep + "|" + deiceStep + ("|#" + String.valueOf(rampTally) + ("|" + String.valueOf(deiceCredit)));
        return gateStep;
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 101
    public static String stampAirworthinessCheckDispatch(String mealShare, String couponPart, long boardingTally, long manifestLevy) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally == 0L) return "NONE";
        long paxScore = (boardingTally * 66L + manifestLevy * 19L) % 101L;
        return "REC/" + couponPart + ("/" + mealShare) + ("/chk" + String.valueOf(paxScore));
    }
}
