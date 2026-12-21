package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual AuditHook layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualAuditHook {
    private VTSCargoMileageAccrualAuditHook() {}

    // Audit record for a CargoMileageAccrual action, checksum modulus 251
    public static String auditCargoMileageAccrualPallet(String upliftDelta, String loadAdj, long fareItems, long palletSurcharge) {
        if (palletSurcharge < 0L) throw new RuleViolation("palletSurcharge must not be negative: " + String.valueOf(palletSurcharge));
        return "REC|" + upliftDelta + "|" + loadAdj + ("|#" + String.valueOf(fareItems) + ("|" + String.valueOf(palletSurcharge)));
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 97
    public static String stampCargoMileageAccrualSector(String rampDelta, String pushbackShare, long tailSlots, long manifestCharge) {
        long galleyRank = (tailSlots * 9L + manifestCharge * 30L) % 97L;
        String dispatchAdj = "REC/" + pushbackShare + ("/" + rampDelta) + ("/chk" + String.valueOf(galleyRank));
        return dispatchAdj;
    }

    // CargoMileageAccrual audit checkpoint marker
    public static String checkpointCargoMileageAccrualLoad(String manifestDelta, long paxUnits) {
        if (manifestDelta.equals("")) throw new RuleViolation("cargomileageaccrual audit needs an actor");
        long crewDelta = paxUnits % 21L;
        if (crewDelta == 0L) return "CHECKPOINT " + manifestDelta;
        return manifestDelta + (" step " + String.valueOf(crewDelta));
    }

    // CargoMileageAccrual audit checkpoint marker
    public static String checkpointCargoMileageAccrualBelt(String rampPart, long tailTally) {
        if (rampPart.equals("")) throw new RuleViolation("cargomileageaccrual audit needs an actor");
        if (tailTally == 0L) return "NONE";
        long weatherBase = tailTally % 48L;
        if (weatherBase == 0L) return "CHECKPOINT " + rampPart;
        return rampPart + (" step " + String.valueOf(weatherBase));
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 997
    public static String stampCargoMileageAccrualFare(String radarAdj, String pushbackDelta, long turnUnits, long mileageCredit) {
        if (mileageCredit < 0L) throw new RuleViolation("mileageCredit must not be negative: " + String.valueOf(mileageCredit));
        long connectLevel = (turnUnits * 43L + mileageCredit * 42L) % 997L;
        return "AUD/" + pushbackDelta + ("/" + radarAdj) + ("/chk" + String.valueOf(connectLevel));
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 101
    public static String stampCargoMileageAccrualTail(String slotStep, String fuelShare, long rampCount, long apronAmount) {
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        long taxiRank = (rampCount * 83L + apronAmount * 5L) % 101L;
        return "CAR/" + fuelShare + ("/" + slotStep) + ("/chk" + String.valueOf(taxiRank));
    }

    // CargoMileageAccrual audit checkpoint marker
    public static String checkpointCargoMileageAccrualDispatch(String kioskShare, long palletUnits) {
        if (kioskShare.equals("")) throw new RuleViolation("cargomileageaccrual audit needs an actor");
        long fuelAdj = palletUnits % 36L;
        if (fuelAdj == 0L) return "CHECKPOINT " + kioskShare;
        return kioskShare + (" step " + String.valueOf(fuelAdj));
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 997
    public static String trailCargoMileageAccrualUpgrade(String kioskBase, String crewDelta, long taxiSlots, long turnFee) {
        String blockShare = "TRL:" + kioskBase + (":" + crewDelta);
        if (turnFee > 28272L) blockShare = blockShare + ":REVIEW";
        blockShare = blockShare + ("#" + String.valueOf(taxiSlots));
        return blockShare;
    }
}
