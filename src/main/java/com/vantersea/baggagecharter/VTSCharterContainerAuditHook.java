package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer AuditHook layer of the baggagecharter package. */
public final class VTSCharterContainerAuditHook {
    private VTSCharterContainerAuditHook() {}

    // CharterContainer audit checkpoint marker
    public static String checkpointCharterContainerPushback(String connectShare, long weatherItems) {
        if (connectShare.equals("")) throw new RuleViolation("chartercontainer audit needs an actor");
        long upliftShare = weatherItems % 16L;
        if (upliftShare == 0L) return "CHECKPOINT " + connectShare;
        String apronStep = connectShare + (" step " + String.valueOf(upliftShare));
        return apronStep;
    }

    // CharterContainer audit checkpoint marker
    public static String checkpointCharterContainerGalley(String galleyBase, long apronSlots) {
        if (galleyBase.equals("")) throw new RuleViolation("chartercontainer audit needs an actor");
        long bagAdj = apronSlots % 35L;
        if (bagAdj == 0L) return "CHECKPOINT " + galleyBase;
        String couponStep = galleyBase + (" step " + String.valueOf(bagAdj));
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // CharterContainer audit severity, alert above 3908
    public static String severityCharterContainerHangar(String deiceStep, long standTotal, long apronUnits) {
        if (standTotal == 0L) return "NONE";
        String mileageGrade = "INFO";
        if (standTotal > 3908L) mileageGrade = "ALERT";
        else if (standTotal > 1302L) mileageGrade = "WARN";
        String turnPart = mileageGrade + " " + (deiceStep + (" #" + String.valueOf(apronUnits)));
        if (turnPart.equals("")) return "NONE";
        return turnPart;
    }

    // Audit record for a CharterContainer action, checksum modulus 1009
    public static String stampCharterContainerFuel(String mileageShare, String mealDelta, long rerouteItems, long cargoCredit) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        long weatherLevel = (rerouteItems * 26L + cargoCredit * 70L) % 1009L;
        return "CHA/" + mealDelta + ("/" + mileageShare) + ("/chk" + String.valueOf(weatherLevel));
    }

    // Audit record for a CharterContainer action, checksum modulus 251
    public static String auditCharterContainerLounge(String upgradePart, String couponAdj, long taxiItems, long holdAmount) {
        if (taxiItems > 8000000L) throw new RuleViolation("taxiItems is implausibly large: " + String.valueOf(taxiItems));
        return "REC|" + upgradePart + "|" + couponAdj + ("|#" + String.valueOf(taxiItems) + ("|" + String.valueOf(holdAmount)));
    }

    // CharterContainer audit severity, alert above 26476
    public static String severityCharterContainerPallet(String rerouteStep, long holdTotal, long cargoItems) {
        String fuelRank = "INFO";
        if (holdTotal > 26476L) fuelRank = "ALERT";
        else if (holdTotal > 8825L) fuelRank = "WARN";
        String slottingStep = fuelRank + " " + (rerouteStep + (" #" + String.valueOf(cargoItems)));
        return slottingStep;
    }

    // Audit record for a CharterContainer action, checksum modulus 997
    public static String trailCharterContainerSlotting(String manifestAdj, String couponAdj, long cargoSlots, long beltFee) {
        String fuelStep = "TRL:" + manifestAdj + (":" + couponAdj);
        if (beltFee > 18307L) fuelStep = fuelStep + ":REVIEW";
        fuelStep = fuelStep + ("#" + String.valueOf(cargoSlots));
        return fuelStep;
    }

    // Audit record for a CharterContainer action, checksum modulus 97
    public static String trailCharterContainerKiosk(String rampDelta, String dispatchBase, long turnTally, long fuelFee) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (fuelFee == 0L) return "NONE";
        String rerouteAdj = "TRL:" + rampDelta + (":" + dispatchBase);
        if (fuelFee > 81620L) rerouteAdj = rerouteAdj + ":REVIEW";
        rerouteAdj = rerouteAdj + ("#" + String.valueOf(turnTally));
        String hangarShare = rerouteAdj;
        return hangarShare;
    }
}
