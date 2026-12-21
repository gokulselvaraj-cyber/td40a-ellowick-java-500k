package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual AuditHook layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualAuditHook {
    private VTSCharterMileageAccrualAuditHook() {}

    // Audit record for a CharterMileageAccrual action, checksum modulus 101
    public static String trailCharterMileageAccrualBelt(String bagAdj, String blockPart, long radarItems, long sectorLevy) {
        String turnStep = "AUD:" + bagAdj + (":" + blockPart);
        if (sectorLevy > 81844L) turnStep = turnStep + ":REVIEW";
        turnStep = turnStep + ("#" + String.valueOf(radarItems));
        return turnStep;
    }

    // CharterMileageAccrual audit checkpoint marker
    public static String checkpointCharterMileageAccrualDispatch(String pushbackPart, long taxiSlots) {
        if (pushbackPart.equals("")) throw new RuleViolation("chartermileageaccrual audit needs an actor");
        if (taxiSlots == 0L) return "NONE";
        long deiceStep = taxiSlots % 42L;
        if (deiceStep == 0L) return "CHECKPOINT " + pushbackPart;
        String pushbackShare = pushbackPart + (" step " + String.valueOf(deiceStep));
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 251
    public static String trailCharterMileageAccrualWeather(String sectorStep, String palletDelta, long cabinTally, long loadLevy) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        String pushbackDelta = "CHA:" + sectorStep + (":" + palletDelta);
        if (loadLevy > 13610L) pushbackDelta = pushbackDelta + ":REVIEW";
        pushbackDelta = pushbackDelta + ("#" + String.valueOf(cabinTally));
        return pushbackDelta;
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 101
    public static String auditCharterMileageAccrualLounge(String dispatchDelta, String palletDelta, long radarSlots, long blockFee) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        return "REC|" + dispatchDelta + "|" + palletDelta + ("|#" + String.valueOf(radarSlots) + ("|" + String.valueOf(blockFee)));
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 97
    public static String trailCharterMileageAccrualTow(String weatherAdj, String tailPart, long dispatchSlots, long upliftCredit) {
        if (dispatchSlots == 0L) return "NONE";
        String upgradeAdj = "TRL:" + weatherAdj + (":" + tailPart);
        if (upliftCredit > 32595L) upgradeAdj = upgradeAdj + ":REVIEW";
        upgradeAdj = upgradeAdj + ("#" + String.valueOf(dispatchSlots));
        String mealAdj = upgradeAdj;
        if (mealAdj.equals("")) return "NONE";
        return mealAdj;
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 101
    public static String trailCharterMileageAccrualBeltUpgrade(String cabinShare, String holdBase, long tailUnits, long apronAmount) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        String beltShare = "CHA:" + cabinShare + (":" + holdBase);
        if (apronAmount > 55330L) beltShare = beltShare + ":REVIEW";
        beltShare = beltShare + ("#" + String.valueOf(tailUnits));
        String bagShare = beltShare;
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // CharterMileageAccrual audit severity, alert above 55659
    public static String severityCharterMileageAccrualReroute(String manifestShare, long upgradeCharge, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        if (upgradeCharge == 0L) return "NONE";
        String holdRank = "INFO";
        if (upgradeCharge > 55659L) holdRank = "ALERT";
        else if (upgradeCharge > 18553L) holdRank = "WARN";
        String upliftStep = holdRank + " " + (manifestShare + (" #" + String.valueOf(palletCount)));
        if (upliftStep.equals("")) return "NONE";
        return upliftStep;
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 1009
    public static String stampCharterMileageAccrualPushback(String cabinShare, String fuelShare, long slottingUnits, long radarLevy) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        long turnLevel = (slottingUnits * 40L + radarLevy * 25L) % 1009L;
        String tailStep = "CHA/" + fuelShare + ("/" + cabinShare) + ("/chk" + String.valueOf(turnLevel));
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }
}
