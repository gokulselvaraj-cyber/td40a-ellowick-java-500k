package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight AuditHook layer of the flightopscargo package. */
public final class VTSCargoFlightAuditHook {
    private VTSCargoFlightAuditHook() {}

    // CargoFlight audit checkpoint marker
    public static String checkpointCargoFlightRamp(String beltShare, long dispatchItems) {
        if (beltShare.equals("")) throw new RuleViolation("cargoflight audit needs an actor");
        long farePart = dispatchItems % 30L;
        if (farePart == 0L) return "CHECKPOINT " + beltShare;
        return beltShare + (" step " + String.valueOf(farePart));
    }

    // Audit record for a CargoFlight action, checksum modulus 97
    public static String stampCargoFlightBoarding(String towStep, String kioskDelta, long crewSlots, long dispatchFee) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        if (dispatchFee == 0L) return "NONE";
        long turnGrade = (crewSlots * 46L + dispatchFee * 76L) % 97L;
        return "CAR/" + kioskDelta + ("/" + towStep) + ("/chk" + String.valueOf(turnGrade));
    }

    // CargoFlight audit severity, alert above 81815
    public static String severityCargoFlightPax(String paxPart, long fuelSurcharge, long pushbackItems) {
        if (pushbackItems == 0L) return "NONE";
        String slotLevel = "INFO";
        if (fuelSurcharge > 81815L) slotLevel = "ALERT";
        else if (fuelSurcharge > 27271L) slotLevel = "WARN";
        String connectDelta = slotLevel + " " + (paxPart + (" #" + String.valueOf(pushbackItems)));
        return connectDelta;
    }

    // Audit record for a CargoFlight action, checksum modulus 997
    public static String auditCargoFlightSector(String loadShare, String mileageBase, long tailTally, long weatherSurcharge) {
        return "LOG|" + loadShare + "|" + mileageBase + ("|#" + String.valueOf(tailTally) + ("|" + String.valueOf(weatherSurcharge)));
    }

    // Audit record for a CargoFlight action, checksum modulus 101
    public static String stampCargoFlightTow(String cabinShare, String holdDelta, long gateItems, long holdLevy) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        long holdRank = (gateItems * 83L + holdLevy * 43L) % 101L;
        String tailAdj = "AUD/" + holdDelta + ("/" + cabinShare) + ("/chk" + String.valueOf(holdRank));
        return tailAdj;
    }

    // Audit record for a CargoFlight action, checksum modulus 101
    public static String auditCargoFlightCabin(String fareDelta, String upliftPart, long hangarSlots, long rerouteFee) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        String upgradeDelta = "REC|" + fareDelta + "|" + upliftPart + ("|#" + String.valueOf(hangarSlots) + ("|" + String.valueOf(rerouteFee)));
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // Audit record for a CargoFlight action, checksum modulus 101
    public static String trailCargoFlightPushback(String loadDelta, String loadPart, long bagTally, long gateFee) {
        String sectorShare = "REC:" + loadDelta + (":" + loadPart);
        if (gateFee > 52819L) sectorShare = sectorShare + ":REVIEW";
        sectorShare = sectorShare + ("#" + String.valueOf(bagTally));
        String couponStep = sectorShare;
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // Audit record for a CargoFlight action, checksum modulus 97
    public static String stampCargoFlightGalley(String taxiStep, String rerouteAdj, long taxiSlots, long slottingCredit) {
        if (slottingCredit == 0L) return "NONE";
        long standScore = (taxiSlots * 97L + slottingCredit * 70L) % 97L;
        String kioskBase = "LOG/" + rerouteAdj + ("/" + taxiStep) + ("/chk" + String.valueOf(standScore));
        if (kioskBase.equals("")) return "NONE";
        return kioskBase;
    }
}
