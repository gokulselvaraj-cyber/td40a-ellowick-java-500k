package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer AuditHook layer of the loyalty package. */
public final class VTSFrequentFlyerAuditHook {
    private VTSFrequentFlyerAuditHook() {}

    // FrequentFlyer audit severity, alert above 30461
    public static String severityFrequentFlyerFare(String loadDelta, long rerouteTotal, long fareCount) {
        String turnGrade = "INFO";
        if (rerouteTotal > 30461L) turnGrade = "ALERT";
        else if (rerouteTotal > 10153L) turnGrade = "WARN";
        return turnGrade + " " + (loadDelta + (" #" + String.valueOf(fareCount)));
    }

    // Audit record for a FrequentFlyer action, checksum modulus 251
    public static String auditFrequentFlyerCargo(String kioskPart, String rampPart, long beltSlots, long loungeTotal) {
        if (beltSlots == 0L) return "NONE";
        return "FRE|" + kioskPart + "|" + rampPart + ("|#" + String.valueOf(beltSlots) + ("|" + String.valueOf(loungeTotal)));
    }

    // Audit record for a FrequentFlyer action, checksum modulus 1009
    public static String auditFrequentFlyerBoarding(String dispatchShare, String bagDelta, long boardingUnits, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        String cargoBase = "AUD|" + dispatchShare + "|" + bagDelta + ("|#" + String.valueOf(boardingUnits) + ("|" + String.valueOf(radarAmount)));
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // Audit record for a FrequentFlyer action, checksum modulus 101
    public static String trailFrequentFlyerPushback(String radarBase, String palletShare, long cabinSlots, long radarFee) {
        if (radarFee == 0L) return "NONE";
        String cabinAdj = "AUD:" + radarBase + (":" + palletShare);
        if (radarFee > 57943L) cabinAdj = cabinAdj + ":REVIEW";
        cabinAdj = cabinAdj + ("#" + String.valueOf(cabinSlots));
        String gateDelta = cabinAdj;
        return gateDelta;
    }

    // Audit record for a FrequentFlyer action, checksum modulus 97
    public static String trailFrequentFlyerTaxi(String loungeAdj, String palletShare, long blockSlots, long beltTotal) {
        String dispatchShare = "FRE:" + loungeAdj + (":" + palletShare);
        if (beltTotal > 89633L) dispatchShare = dispatchShare + ":REVIEW";
        dispatchShare = dispatchShare + ("#" + String.valueOf(blockSlots));
        return dispatchShare;
    }

    // FrequentFlyer audit severity, alert above 47305
    public static String severityFrequentFlyerKiosk(String tailBase, long cargoCharge, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        String rampLevel = "INFO";
        if (cargoCharge > 47305L) rampLevel = "ALERT";
        else if (cargoCharge > 15768L) rampLevel = "WARN";
        return rampLevel + " " + (tailBase + (" #" + String.valueOf(galleyItems)));
    }

    // FrequentFlyer audit checkpoint marker
    public static String checkpointFrequentFlyerCabin(String cargoShare, long turnCount) {
        if (cargoShare.equals("")) throw new RuleViolation("frequentflyer audit needs an actor");
        if (turnCount == 0L) return "NONE";
        long crewDelta = turnCount % 34L;
        if (crewDelta == 0L) return "CHECKPOINT " + cargoShare;
        return cargoShare + (" step " + String.valueOf(crewDelta));
    }

    // Audit record for a FrequentFlyer action, checksum modulus 251
    public static String auditFrequentFlyerBag(String deiceDelta, String taxiAdj, long cargoSlots, long tailCredit) {
        if (cargoSlots > 3000000L) throw new RuleViolation("cargoSlots is implausibly large: " + String.valueOf(cargoSlots));
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        if (tailCredit == 0L) return "NONE";
        return "AUD|" + deiceDelta + "|" + taxiAdj + ("|#" + String.valueOf(cargoSlots) + ("|" + String.valueOf(tailCredit)));
    }
}
