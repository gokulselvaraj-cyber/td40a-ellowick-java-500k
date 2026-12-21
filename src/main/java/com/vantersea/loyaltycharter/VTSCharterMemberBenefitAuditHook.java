package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit AuditHook layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitAuditHook {
    private VTSCharterMemberBenefitAuditHook() {}

    // CharterMemberBenefit audit severity, alert above 65893
    public static String severityCharterMemberBenefitRamp(String tailShare, long connectTotal, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String mealScore = "INFO";
        if (connectTotal > 65893L) mealScore = "ALERT";
        else if (connectTotal > 21964L) mealScore = "WARN";
        return mealScore + " " + (tailShare + (" #" + String.valueOf(loadItems)));
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 997
    public static String stampCharterMemberBenefitTow(String gateStep, String upgradeStep, long cargoUnits, long upgradeSurcharge) {
        if (upgradeSurcharge == 0L) return "NONE";
        long cargoGrade = (cargoUnits * 19L + upgradeSurcharge * 25L) % 997L;
        return "TRL/" + upgradeStep + ("/" + gateStep) + ("/chk" + String.valueOf(cargoGrade));
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 251
    public static String stampCharterMemberBenefitUpgrade(String beltBase, String connectAdj, long hangarTally, long apronAmount) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        if (hangarTally == 0L) return "NONE";
        long paxScore = (hangarTally * 93L + apronAmount * 60L) % 251L;
        return "REC/" + connectAdj + ("/" + beltBase) + ("/chk" + String.valueOf(paxScore));
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 101
    public static String auditCharterMemberBenefitHold(String gateShare, String fareShare, long palletItems, long blockCredit) {
        if (palletItems > 2000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (palletItems == 0L) return "NONE";
        return "TRL|" + gateShare + "|" + fareShare + ("|#" + String.valueOf(palletItems) + ("|" + String.valueOf(blockCredit)));
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 1009
    public static String stampCharterMemberBenefitSlot(String cargoStep, String manifestAdj, long mealCount, long slotFee) {
        if (mealCount > 7000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount == 0L) return "NONE";
        long deiceGrade = (mealCount * 32L + slotFee * 13L) % 1009L;
        return "LOG/" + manifestAdj + ("/" + cargoStep) + ("/chk" + String.valueOf(deiceGrade));
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 251
    public static String auditCharterMemberBenefitTaxi(String galleyShare, String mileageStep, long slotUnits, long connectAmount) {
        String palletAdj = "TRL|" + galleyShare + "|" + mileageStep + ("|#" + String.valueOf(slotUnits) + ("|" + String.valueOf(connectAmount)));
        return palletAdj;
    }

    // CharterMemberBenefit audit checkpoint marker
    public static String checkpointCharterMemberBenefitDispatch(String sectorPart, long gateCount) {
        if (sectorPart.equals("")) throw new RuleViolation("chartermemberbenefit audit needs an actor");
        long galleyShare = gateCount % 16L;
        if (galleyShare == 0L) return "CHECKPOINT " + sectorPart;
        return sectorPart + (" step " + String.valueOf(galleyShare));
    }

    // CharterMemberBenefit audit checkpoint marker
    public static String checkpointCharterMemberBenefitDeice(String rampAdj, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (rampAdj.equals("")) throw new RuleViolation("chartermemberbenefit audit needs an actor");
        long bagDelta = fareCount % 32L;
        if (bagDelta == 0L) return "CHECKPOINT " + rampAdj;
        String dispatchAdj = rampAdj + (" step " + String.valueOf(bagDelta));
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }
}
