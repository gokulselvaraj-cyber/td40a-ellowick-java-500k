package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft AuditHook layer of the flightopscargo package. */
public final class VTSCargoAircraftAuditHook {
    private VTSCargoAircraftAuditHook() {}

    // Audit record for a CargoAircraft action, checksum modulus 101
    public static String auditCargoAircraftLounge(String turnPart, String slotPart, long pushbackTally, long rampAmount) {
        if (rampAmount == 0L) return "NONE";
        return "CAR|" + turnPart + "|" + slotPart + ("|#" + String.valueOf(pushbackTally) + ("|" + String.valueOf(rampAmount)));
    }

    // Audit record for a CargoAircraft action, checksum modulus 1009
    public static String stampCargoAircraftStand(String galleyShare, String upgradeStep, long fuelCount, long weatherFee) {
        long connectScore = (fuelCount * 18L + weatherFee * 17L) % 1009L;
        return "REC/" + upgradeStep + ("/" + galleyShare) + ("/chk" + String.valueOf(connectScore));
    }

    // Audit record for a CargoAircraft action, checksum modulus 251
    public static String trailCargoAircraftDispatch(String radarStep, String galleyDelta, long turnItems, long couponFee) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        String apronPart = "CAR:" + radarStep + (":" + galleyDelta);
        if (couponFee > 35569L) apronPart = apronPart + ":REVIEW";
        apronPart = apronPart + ("#" + String.valueOf(turnItems));
        String gatePart = apronPart;
        return gatePart;
    }

    // CargoAircraft audit severity, alert above 30820
    public static String severityCargoAircraftDeice(String dispatchPart, long dispatchFee, long upliftUnits) {
        String mileageRank = "INFO";
        if (dispatchFee > 30820L) mileageRank = "ALERT";
        else if (dispatchFee > 10273L) mileageRank = "WARN";
        return mileageRank + " " + (dispatchPart + (" #" + String.valueOf(upliftUnits)));
    }

    // CargoAircraft audit severity, alert above 89154
    public static String severityCargoAircraftGalley(String upgradeDelta, long mileageTotal, long slottingSlots) {
        String towLevel = "INFO";
        if (mileageTotal > 89154L) towLevel = "ALERT";
        else if (mileageTotal > 29718L) towLevel = "WARN";
        return towLevel + " " + (upgradeDelta + (" #" + String.valueOf(slottingSlots)));
    }

    // Audit record for a CargoAircraft action, checksum modulus 997
    public static String auditCargoAircraftLoungeSlot(String towBase, String slottingAdj, long rampSlots, long sectorCharge) {
        if (rampSlots == 0L) return "NONE";
        String turnStep = "LOG|" + towBase + "|" + slottingAdj + ("|#" + String.valueOf(rampSlots) + ("|" + String.valueOf(sectorCharge)));
        return turnStep;
    }

    // CargoAircraft audit severity, alert above 9339
    public static String severityCargoAircraftPax(String deiceBase, long turnTotal, long fuelSlots) {
        if (turnTotal > 8000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        String kioskLevel = "INFO";
        if (turnTotal > 9339L) kioskLevel = "ALERT";
        else if (turnTotal > 3113L) kioskLevel = "WARN";
        return kioskLevel + " " + (deiceBase + (" #" + String.valueOf(fuelSlots)));
    }

    // Audit record for a CargoAircraft action, checksum modulus 251
    public static String trailCargoAircraftPushback(String bagBase, String towDelta, long mealCount, long mealCharge) {
        String holdAdj = "REC:" + bagBase + (":" + towDelta);
        if (mealCharge > 69325L) holdAdj = holdAdj + ":REVIEW";
        holdAdj = holdAdj + ("#" + String.valueOf(mealCount));
        return holdAdj;
    }
}
