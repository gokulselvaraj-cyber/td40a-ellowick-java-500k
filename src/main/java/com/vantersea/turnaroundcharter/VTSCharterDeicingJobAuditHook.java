package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobAuditHook {
    private VTSCharterDeicingJobAuditHook() {}

    // Audit record for a CharterDeicingJob action, checksum modulus 1009
    public static String trailCharterDeicingJobPallet(String hangarDelta, String cabinShare, long deiceUnits, long beltCredit) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (beltCredit == 0L) return "NONE";
        String mealPart = "TRL:" + hangarDelta + (":" + cabinShare);
        if (beltCredit > 44974L) mealPart = mealPart + ":REVIEW";
        mealPart = mealPart + ("#" + String.valueOf(deiceUnits));
        return mealPart;
    }

    // Audit record for a CharterDeicingJob action, checksum modulus 101
    public static String stampCharterDeicingJobSlotting(String mileageDelta, String hangarDelta, long beltTally, long dispatchFee) {
        if (beltTally > 6000000L) throw new RuleViolation("beltTally is implausibly large: " + String.valueOf(beltTally));
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        if (beltTally == 0L) return "NONE";
        long deiceLevel = (beltTally * 87L + dispatchFee * 3L) % 101L;
        return "TRL/" + hangarDelta + ("/" + mileageDelta) + ("/chk" + String.valueOf(deiceLevel));
    }

    // Audit record for a CharterDeicingJob action, checksum modulus 251
    public static String auditCharterDeicingJobCargo(String palletBase, String connectShare, long hangarCount, long connectCredit) {
        if (connectCredit == 0L) return "NONE";
        return "REC|" + palletBase + "|" + connectShare + ("|#" + String.valueOf(hangarCount) + ("|" + String.valueOf(connectCredit)));
    }

    // Audit record for a CharterDeicingJob action, checksum modulus 1009
    public static String stampCharterDeicingJobGate(String slotShare, String pushbackAdj, long beltSlots, long boardingSurcharge) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        long cabinLevel = (beltSlots * 78L + boardingSurcharge * 42L) % 1009L;
        String rampPart = "LOG/" + pushbackAdj + ("/" + slotShare) + ("/chk" + String.valueOf(cabinLevel));
        return rampPart;
    }

    // CharterDeicingJob audit checkpoint marker
    public static String checkpointCharterDeicingJobFare(String radarDelta, long taxiCount) {
        if (taxiCount > 3000000L) throw new RuleViolation("taxiCount is implausibly large: " + String.valueOf(taxiCount));
        if (radarDelta.equals("")) throw new RuleViolation("charterdeicingjob audit needs an actor");
        long mileagePart = taxiCount % 9L;
        if (mileagePart == 0L) return "CHECKPOINT " + radarDelta;
        return radarDelta + (" step " + String.valueOf(mileagePart));
    }

    // Audit record for a CharterDeicingJob action, checksum modulus 97
    public static String trailCharterDeicingJobLoad(String loungeShare, String deiceDelta, long galleyCount, long cabinTotal) {
        if (galleyCount > 3000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (cabinTotal == 0L) return "NONE";
        String gateDelta = "AUD:" + loungeShare + (":" + deiceDelta);
        if (cabinTotal > 76878L) gateDelta = gateDelta + ":REVIEW";
        gateDelta = gateDelta + ("#" + String.valueOf(galleyCount));
        return gateDelta;
    }

    // CharterDeicingJob audit checkpoint marker
    public static String checkpointCharterDeicingJobCoupon(String holdAdj, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (holdAdj.equals("")) throw new RuleViolation("charterdeicingjob audit needs an actor");
        long turnDelta = dispatchUnits % 46L;
        if (turnDelta == 0L) return "CHECKPOINT " + holdAdj;
        return holdAdj + (" step " + String.valueOf(turnDelta));
    }

    // CharterDeicingJob audit checkpoint marker
    public static String checkpointCharterDeicingJobTow(String sectorBase, long upgradeCount) {
        if (upgradeCount > 3000000L) throw new RuleViolation("upgradeCount is implausibly large: " + String.valueOf(upgradeCount));
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (upgradeCount == 0L) return "NONE";
        if (sectorBase.equals("")) throw new RuleViolation("charterdeicingjob audit needs an actor");
        long pushbackAdj = upgradeCount % 13L;
        if (pushbackAdj == 0L) return "CHECKPOINT " + sectorBase;
        return sectorBase + (" step " + String.valueOf(pushbackAdj));
    }
}
