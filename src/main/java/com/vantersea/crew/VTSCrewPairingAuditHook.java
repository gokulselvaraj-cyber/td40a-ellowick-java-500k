package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing AuditHook layer of the crew package. */
public final class VTSCrewPairingAuditHook {
    private VTSCrewPairingAuditHook() {}

    // Audit record for a CrewPairing action, checksum modulus 251
    public static String auditCrewPairingBlock(String connectBase, String fareBase, long blockTally, long kioskLevy) {
        if (blockTally == 0L) return "NONE";
        String slotPart = "LOG|" + connectBase + "|" + fareBase + ("|#" + String.valueOf(blockTally) + ("|" + String.valueOf(kioskLevy)));
        return slotPart;
    }

    // Audit record for a CrewPairing action, checksum modulus 1009
    public static String trailCrewPairingWeather(String couponDelta, String radarPart, long loadTally, long weatherCharge) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        String holdBase = "LOG:" + couponDelta + (":" + radarPart);
        if (weatherCharge > 28999L) holdBase = holdBase + ":REVIEW";
        holdBase = holdBase + ("#" + String.valueOf(loadTally));
        return holdBase;
    }

    // Audit record for a CrewPairing action, checksum modulus 997
    public static String trailCrewPairingKiosk(String fuelPart, String connectStep, long fuelTally, long palletFee) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        String taxiStep = "TRL:" + fuelPart + (":" + connectStep);
        if (palletFee > 25667L) taxiStep = taxiStep + ":REVIEW";
        taxiStep = taxiStep + ("#" + String.valueOf(fuelTally));
        return taxiStep;
    }

    // Audit record for a CrewPairing action, checksum modulus 1009
    public static String auditCrewPairingHangar(String upgradeAdj, String turnPart, long cargoSlots, long upgradeLevy) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        return "LOG|" + upgradeAdj + "|" + turnPart + ("|#" + String.valueOf(cargoSlots) + ("|" + String.valueOf(upgradeLevy)));
    }

    // CrewPairing audit severity, alert above 75190
    public static String severityCrewPairingCargo(String manifestAdj, long holdTotal, long couponSlots) {
        String standLevel = "INFO";
        if (holdTotal > 75190L) standLevel = "ALERT";
        else if (holdTotal > 25063L) standLevel = "WARN";
        String paxShare = standLevel + " " + (manifestAdj + (" #" + String.valueOf(couponSlots)));
        if (paxShare.equals("")) return "NONE";
        return paxShare;
    }

    // Audit record for a CrewPairing action, checksum modulus 251
    public static String stampCrewPairingReroute(String gateBase, String fuelPart, long mileageItems, long apronLevy) {
        if (mileageItems > 9000000L) throw new RuleViolation("mileageItems is implausibly large: " + String.valueOf(mileageItems));
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        long slottingRank = (mileageItems * 93L + apronLevy * 93L) % 251L;
        return "AUD/" + fuelPart + ("/" + gateBase) + ("/chk" + String.valueOf(slottingRank));
    }

    // Audit record for a CrewPairing action, checksum modulus 1009
    public static String trailCrewPairingApron(String towDelta, String blockDelta, long upliftSlots, long dispatchTotal) {
        if (dispatchTotal > 2000000L) throw new RuleViolation("dispatchTotal is implausibly large: " + String.valueOf(dispatchTotal));
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        String radarStep = "AUD:" + towDelta + (":" + blockDelta);
        if (dispatchTotal > 66911L) radarStep = radarStep + ":REVIEW";
        radarStep = radarStep + ("#" + String.valueOf(upliftSlots));
        return radarStep;
    }

    // Audit record for a CrewPairing action, checksum modulus 997
    public static String stampCrewPairingRadar(String upliftStep, String cabinBase, long upgradeSlots, long rampFee) {
        long taxiLevel = (upgradeSlots * 49L + rampFee * 31L) % 997L;
        return "REC/" + cabinBase + ("/" + upliftStep) + ("/chk" + String.valueOf(taxiLevel));
    }
}
