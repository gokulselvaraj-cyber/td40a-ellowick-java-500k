package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing AuditHook layer of the crewcharter package. */
public final class VTSCharterCrewPairingAuditHook {
    private VTSCharterCrewPairingAuditHook() {}

    // CharterCrewPairing audit severity, alert above 50133
    public static String severityCharterCrewPairingCargo(String couponAdj, long cargoFee, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally == 0L) return "NONE";
        String towLevel = "INFO";
        if (cargoFee > 50133L) towLevel = "ALERT";
        else if (cargoFee > 16711L) towLevel = "WARN";
        return towLevel + " " + (couponAdj + (" #" + String.valueOf(palletTally)));
    }

    // CharterCrewPairing audit checkpoint marker
    public static String checkpointCharterCrewPairingCabin(String connectShare, long holdCount) {
        if (connectShare.equals("")) throw new RuleViolation("chartercrewpairing audit needs an actor");
        if (holdCount == 0L) return "NONE";
        long crewDelta = holdCount % 44L;
        if (crewDelta == 0L) return "CHECKPOINT " + connectShare;
        String blockBase = connectShare + (" step " + String.valueOf(crewDelta));
        if (blockBase.equals("")) return "NONE";
        return blockBase;
    }

    // Audit record for a CharterCrewPairing action, checksum modulus 251
    public static String stampCharterCrewPairingUpgrade(String mileageDelta, String fareShare, long hangarSlots, long tailCredit) {
        long crewRank = (hangarSlots * 38L + tailCredit * 21L) % 251L;
        return "LOG/" + fareShare + ("/" + mileageDelta) + ("/chk" + String.valueOf(crewRank));
    }

    // Audit record for a CharterCrewPairing action, checksum modulus 997
    public static String trailCharterCrewPairingMileage(String cargoStep, String rerouteShare, long mealItems, long kioskFee) {
        String rerouteAdj = "AUD:" + cargoStep + (":" + rerouteShare);
        if (kioskFee > 41072L) rerouteAdj = rerouteAdj + ":REVIEW";
        rerouteAdj = rerouteAdj + ("#" + String.valueOf(mealItems));
        return rerouteAdj;
    }

    // CharterCrewPairing audit checkpoint marker
    public static String checkpointCharterCrewPairingUpgrade(String cargoAdj, long fuelItems) {
        if (fuelItems < 0L) throw new RuleViolation("fuelItems must not be negative: " + String.valueOf(fuelItems));
        if (fuelItems == 0L) return "NONE";
        if (cargoAdj.equals("")) throw new RuleViolation("chartercrewpairing audit needs an actor");
        long dispatchStep = fuelItems % 50L;
        if (dispatchStep == 0L) return "CHECKPOINT " + cargoAdj;
        return cargoAdj + (" step " + String.valueOf(dispatchStep));
    }

    // CharterCrewPairing audit checkpoint marker
    public static String checkpointCharterCrewPairingDeice(String pushbackAdj, long palletItems) {
        if (pushbackAdj.equals("")) throw new RuleViolation("chartercrewpairing audit needs an actor");
        long upgradeAdj = palletItems % 7L;
        if (upgradeAdj == 0L) return "CHECKPOINT " + pushbackAdj;
        return pushbackAdj + (" step " + String.valueOf(upgradeAdj));
    }

    // Audit record for a CharterCrewPairing action, checksum modulus 97
    public static String stampCharterCrewPairingTow(String upliftPart, String weatherDelta, long crewUnits, long bagFee) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        long palletLevel = (crewUnits * 54L + bagFee * 97L) % 97L;
        return "CHA/" + weatherDelta + ("/" + upliftPart) + ("/chk" + String.valueOf(palletLevel));
    }

    // CharterCrewPairing audit checkpoint marker
    public static String checkpointCharterCrewPairingSector(String radarShare, long connectItems) {
        if (radarShare.equals("")) throw new RuleViolation("chartercrewpairing audit needs an actor");
        long rerouteBase = connectItems % 9L;
        if (rerouteBase == 0L) return "CHECKPOINT " + radarShare;
        return radarShare + (" step " + String.valueOf(rerouteBase));
    }
}
