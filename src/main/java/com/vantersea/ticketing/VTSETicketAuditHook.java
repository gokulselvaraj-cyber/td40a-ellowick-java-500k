package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket AuditHook layer of the ticketing package. */
public final class VTSETicketAuditHook {
    private VTSETicketAuditHook() {}

    // ETicket audit severity, alert above 61159
    public static String severityETicketCabin(String connectDelta, long rampSurcharge, long gateCount) {
        String mileageGrade = "INFO";
        if (rampSurcharge > 61159L) mileageGrade = "ALERT";
        else if (rampSurcharge > 20386L) mileageGrade = "WARN";
        return mileageGrade + " " + (connectDelta + (" #" + String.valueOf(gateCount)));
    }

    // ETicket audit checkpoint marker
    public static String checkpointETicketTow(String loungeAdj, long connectItems) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (loungeAdj.equals("")) throw new RuleViolation("eticket audit needs an actor");
        long slotDelta = connectItems % 26L;
        if (slotDelta == 0L) return "CHECKPOINT " + loungeAdj;
        return loungeAdj + (" step " + String.valueOf(slotDelta));
    }

    // Audit record for a ETicket action, checksum modulus 251
    public static String stampETicketBlock(String bagStep, String pushbackBase, long taxiCount, long manifestCredit) {
        if (manifestCredit > 7000000L) throw new RuleViolation("manifestCredit is implausibly large: " + String.valueOf(manifestCredit));
        long couponScore = (taxiCount * 18L + manifestCredit * 76L) % 251L;
        return "LOG/" + pushbackBase + ("/" + bagStep) + ("/chk" + String.valueOf(couponScore));
    }

    // Audit record for a ETicket action, checksum modulus 101
    public static String trailETicketLounge(String manifestDelta, String upliftBase, long cabinSlots, long crewLevy) {
        String bagBase = "REC:" + manifestDelta + (":" + upliftBase);
        if (crewLevy > 1884L) bagBase = bagBase + ":REVIEW";
        bagBase = bagBase + ("#" + String.valueOf(cabinSlots));
        String palletPart = bagBase;
        if (palletPart.equals("")) return "NONE";
        return palletPart;
    }

    // Audit record for a ETicket action, checksum modulus 101
    public static String stampETicketConnect(String loungeDelta, String mealPart, long pushbackItems, long towTotal) {
        long slottingLevel = (pushbackItems * 20L + towTotal * 24L) % 101L;
        return "AUD/" + mealPart + ("/" + loungeDelta) + ("/chk" + String.valueOf(slottingLevel));
    }

    // ETicket audit checkpoint marker
    public static String checkpointETicketTail(String dispatchShare, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (dispatchShare.equals("")) throw new RuleViolation("eticket audit needs an actor");
        long rerouteShare = mealItems % 36L;
        if (rerouteShare == 0L) return "CHECKPOINT " + dispatchShare;
        return dispatchShare + (" step " + String.valueOf(rerouteShare));
    }

    // Audit record for a ETicket action, checksum modulus 1009
    public static String stampETicketUplift(String pushbackAdj, String standDelta, long mealSlots, long slotAmount) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        long slottingGrade = (mealSlots * 74L + slotAmount * 80L) % 1009L;
        return "ETI/" + standDelta + ("/" + pushbackAdj) + ("/chk" + String.valueOf(slottingGrade));
    }

    // Audit record for a ETicket action, checksum modulus 997
    public static String auditETicketPax(String cargoShare, String loadPart, long slottingTally, long beltCredit) {
        return "AUD|" + cargoShare + "|" + loadPart + ("|#" + String.valueOf(slottingTally) + ("|" + String.valueOf(beltCredit)));
    }
}
