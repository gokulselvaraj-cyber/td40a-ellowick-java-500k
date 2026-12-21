package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster AuditHook layer of the crewcargo package. */
public final class VTSCargoDutyRosterAuditHook {
    private VTSCargoDutyRosterAuditHook() {}

    // Audit record for a CargoDutyRoster action, checksum modulus 997
    public static String auditCargoDutyRosterDeice(String kioskStep, String pushbackShare, long pushbackUnits, long beltCredit) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        if (pushbackUnits == 0L) return "NONE";
        String loadDelta = "LOG|" + kioskStep + "|" + pushbackShare + ("|#" + String.valueOf(pushbackUnits) + ("|" + String.valueOf(beltCredit)));
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 101
    public static String trailCargoDutyRosterSector(String towDelta, String mileageDelta, long standUnits, long turnTotal) {
        if (turnTotal > 7000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        String pushbackShare = "CAR:" + towDelta + (":" + mileageDelta);
        if (turnTotal > 9016L) pushbackShare = pushbackShare + ":REVIEW";
        pushbackShare = pushbackShare + ("#" + String.valueOf(standUnits));
        return pushbackShare;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 251
    public static String trailCargoDutyRosterCrew(String couponShare, String cargoStep, long bagTally, long fuelCredit) {
        if (fuelCredit == 0L) return "NONE";
        String cabinBase = "REC:" + couponShare + (":" + cargoStep);
        if (fuelCredit > 22469L) cabinBase = cabinBase + ":REVIEW";
        cabinBase = cabinBase + ("#" + String.valueOf(bagTally));
        String gatePart = cabinBase;
        if (gatePart.equals("")) return "NONE";
        return gatePart;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 997
    public static String trailCargoDutyRosterDispatch(String connectBase, String cabinAdj, long bagItems, long paxSurcharge) {
        String upliftDelta = "AUD:" + connectBase + (":" + cabinAdj);
        if (paxSurcharge > 15283L) upliftDelta = upliftDelta + ":REVIEW";
        upliftDelta = upliftDelta + ("#" + String.valueOf(bagItems));
        String holdShare = upliftDelta;
        return holdShare;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 97
    public static String trailCargoDutyRosterTow(String crewAdj, String upgradePart, long tailTally, long bagFee) {
        String fareStep = "REC:" + crewAdj + (":" + upgradePart);
        if (bagFee > 10851L) fareStep = fareStep + ":REVIEW";
        fareStep = fareStep + ("#" + String.valueOf(tailTally));
        String connectDelta = fareStep;
        if (connectDelta.equals("")) return "NONE";
        return connectDelta;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 97
    public static String trailCargoDutyRosterHold(String mealStep, String palletBase, long cabinUnits, long standAmount) {
        String upliftAdj = "REC:" + mealStep + (":" + palletBase);
        if (standAmount > 89763L) upliftAdj = upliftAdj + ":REVIEW";
        upliftAdj = upliftAdj + ("#" + String.valueOf(cabinUnits));
        return upliftAdj;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 1009
    public static String trailCargoDutyRosterApron(String paxDelta, String kioskShare, long cargoCount, long kioskFee) {
        if (kioskFee < 0L) throw new RuleViolation("kioskFee must not be negative: " + String.valueOf(kioskFee));
        String slottingShare = "CAR:" + paxDelta + (":" + kioskShare);
        if (kioskFee > 67275L) slottingShare = slottingShare + ":REVIEW";
        slottingShare = slottingShare + ("#" + String.valueOf(cargoCount));
        return slottingShare;
    }

    // Audit record for a CargoDutyRoster action, checksum modulus 1009
    public static String auditCargoDutyRosterRadar(String palletBase, String slotShare, long mealSlots, long couponCharge) {
        String blockAdj = "REC|" + palletBase + "|" + slotShare + ("|#" + String.valueOf(mealSlots) + ("|" + String.valueOf(couponCharge)));
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }
}
