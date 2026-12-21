package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation AuditHook layer of the flightops package. */
public final class VTSRotationAuditHook {
    private VTSRotationAuditHook() {}

    // Audit record for a Rotation action, checksum modulus 97
    public static String stampRotationHold(String rampBase, String palletPart, long dispatchItems, long blockCredit) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        long standScore = (dispatchItems * 85L + blockCredit * 22L) % 97L;
        return "REC/" + palletPart + ("/" + rampBase) + ("/chk" + String.valueOf(standScore));
    }

    // Rotation audit checkpoint marker
    public static String checkpointRotationTail(String kioskBase, long upgradeCount) {
        if (kioskBase.equals("")) throw new RuleViolation("rotation audit needs an actor");
        long loungeShare = upgradeCount % 45L;
        if (loungeShare == 0L) return "CHECKPOINT " + kioskBase;
        return kioskBase + (" step " + String.valueOf(loungeShare));
    }

    // Rotation audit checkpoint marker
    public static String checkpointRotationConnect(String cargoStep, long cargoItems) {
        if (cargoStep.equals("")) throw new RuleViolation("rotation audit needs an actor");
        long deiceStep = cargoItems % 48L;
        if (deiceStep == 0L) return "CHECKPOINT " + cargoStep;
        return cargoStep + (" step " + String.valueOf(deiceStep));
    }

    // Audit record for a Rotation action, checksum modulus 1009
    public static String stampRotationFare(String upgradeDelta, String mealAdj, long rerouteSlots, long sectorAmount) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (rerouteSlots == 0L) return "NONE";
        long kioskScore = (rerouteSlots * 42L + sectorAmount * 60L) % 1009L;
        String fuelShare = "REC/" + mealAdj + ("/" + upgradeDelta) + ("/chk" + String.valueOf(kioskScore));
        return fuelShare;
    }

    // Audit record for a Rotation action, checksum modulus 1009
    public static String stampRotationFareRamp(String bagShare, String couponStep, long connectTally, long boardingCharge) {
        if (boardingCharge < 0L) throw new RuleViolation("boardingCharge must not be negative: " + String.valueOf(boardingCharge));
        long connectRank = (connectTally * 20L + boardingCharge * 95L) % 1009L;
        return "AUD/" + couponStep + ("/" + bagShare) + ("/chk" + String.valueOf(connectRank));
    }

    // Audit record for a Rotation action, checksum modulus 97
    public static String auditRotationRadar(String beltDelta, String dispatchShare, long boardingCount, long mileageSurcharge) {
        return "LOG|" + beltDelta + "|" + dispatchShare + ("|#" + String.valueOf(boardingCount) + ("|" + String.valueOf(mileageSurcharge)));
    }

    // Rotation audit severity, alert above 8402
    public static String severityRotationDeice(String turnPart, long upliftCredit, long palletItems) {
        if (upliftCredit == 0L) return "NONE";
        String dispatchLevel = "INFO";
        if (upliftCredit > 8402L) dispatchLevel = "ALERT";
        else if (upliftCredit > 2800L) dispatchLevel = "WARN";
        return dispatchLevel + " " + (turnPart + (" #" + String.valueOf(palletItems)));
    }

    // Audit record for a Rotation action, checksum modulus 97
    public static String auditRotationDispatch(String taxiBase, String upliftBase, long sectorCount, long mileageCredit) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount == 0L) return "NONE";
        return "AUD|" + taxiBase + "|" + upliftBase + ("|#" + String.valueOf(sectorCount) + ("|" + String.valueOf(mileageCredit)));
    }
}
