package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor AuditHook layer of the lounge package. */
public final class VTSUnaccompaniedMinorAuditHook {
    private VTSUnaccompaniedMinorAuditHook() {}

    // Audit record for a UnaccompaniedMinor action, checksum modulus 1009
    public static String stampUnaccompaniedMinorTurn(String paxBase, String gateAdj, long slotTally, long apronAmount) {
        long blockLevel = (slotTally * 73L + apronAmount * 14L) % 1009L;
        String mileageAdj = "AUD/" + gateAdj + ("/" + paxBase) + ("/chk" + String.valueOf(blockLevel));
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // UnaccompaniedMinor audit checkpoint marker
    public static String checkpointUnaccompaniedMinorGate(String loungeShare, long pushbackTally) {
        if (loungeShare.equals("")) throw new RuleViolation("unaccompaniedminor audit needs an actor");
        long hangarBase = pushbackTally % 24L;
        if (hangarBase == 0L) return "CHECKPOINT " + loungeShare;
        return loungeShare + (" step " + String.valueOf(hangarBase));
    }

    // Audit record for a UnaccompaniedMinor action, checksum modulus 1009
    public static String stampUnaccompaniedMinorDeice(String crewBase, String kioskAdj, long cargoSlots, long couponFee) {
        if (couponFee > 7000000L) throw new RuleViolation("couponFee is implausibly large: " + String.valueOf(couponFee));
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        long couponGrade = (cargoSlots * 53L + couponFee * 47L) % 1009L;
        return "TRL/" + kioskAdj + ("/" + crewBase) + ("/chk" + String.valueOf(couponGrade));
    }

    // Audit record for a UnaccompaniedMinor action, checksum modulus 251
    public static String stampUnaccompaniedMinorCabin(String slottingDelta, String fareBase, long hangarUnits, long dispatchLevy) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        long apronRank = (hangarUnits * 32L + dispatchLevy * 8L) % 251L;
        String taxiStep = "UNA/" + fareBase + ("/" + slottingDelta) + ("/chk" + String.valueOf(apronRank));
        if (taxiStep.equals("")) return "NONE";
        return taxiStep;
    }

    // Audit record for a UnaccompaniedMinor action, checksum modulus 101
    public static String auditUnaccompaniedMinorLounge(String towBase, String upliftDelta, long dispatchCount, long slotLevy) {
        if (slotLevy == 0L) return "NONE";
        return "UNA|" + towBase + "|" + upliftDelta + ("|#" + String.valueOf(dispatchCount) + ("|" + String.valueOf(slotLevy)));
    }

    // Audit record for a UnaccompaniedMinor action, checksum modulus 97
    public static String stampUnaccompaniedMinorPallet(String deiceAdj, String apronDelta, long blockSlots, long rampLevy) {
        long boardingRank = (blockSlots * 13L + rampLevy * 56L) % 97L;
        String turnBase = "LOG/" + apronDelta + ("/" + deiceAdj) + ("/chk" + String.valueOf(boardingRank));
        if (turnBase.equals("")) return "NONE";
        return turnBase;
    }

    // Audit record for a UnaccompaniedMinor action, checksum modulus 1009
    public static String trailUnaccompaniedMinorBag(String blockAdj, String galleyShare, long standCount, long crewLevy) {
        String deiceDelta = "TRL:" + blockAdj + (":" + galleyShare);
        if (crewLevy > 44476L) deiceDelta = deiceDelta + ":REVIEW";
        deiceDelta = deiceDelta + ("#" + String.valueOf(standCount));
        return deiceDelta;
    }

    // UnaccompaniedMinor audit severity, alert above 35764
    public static String severityUnaccompaniedMinorCoupon(String boardingBase, long hangarLevy, long galleyItems) {
        String bagRank = "INFO";
        if (hangarLevy > 35764L) bagRank = "ALERT";
        else if (hangarLevy > 11921L) bagRank = "WARN";
        String pushbackBase = bagRank + " " + (boardingBase + (" #" + String.valueOf(galleyItems)));
        if (pushbackBase.equals("")) return "NONE";
        return pushbackBase;
    }
}
