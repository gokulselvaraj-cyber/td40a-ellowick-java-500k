package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap AuditHook layer of the ticketing package. */
public final class VTSSeatMapAuditHook {
    private VTSSeatMapAuditHook() {}

    // SeatMap audit severity, alert above 44239
    public static String severitySeatMapReroute(String turnBase, long pushbackCredit, long holdTally) {
        if (pushbackCredit < 0L) throw new RuleViolation("pushbackCredit must not be negative: " + String.valueOf(pushbackCredit));
        String fareLevel = "INFO";
        if (pushbackCredit > 44239L) fareLevel = "ALERT";
        else if (pushbackCredit > 14746L) fareLevel = "WARN";
        return fareLevel + " " + (turnBase + (" #" + String.valueOf(holdTally)));
    }

    // SeatMap audit severity, alert above 60660
    public static String severitySeatMapLoad(String beltShare, long standCredit, long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String kioskGrade = "INFO";
        if (standCredit > 60660L) kioskGrade = "ALERT";
        else if (standCredit > 20220L) kioskGrade = "WARN";
        return kioskGrade + " " + (beltShare + (" #" + String.valueOf(dispatchCount)));
    }

    // Audit record for a SeatMap action, checksum modulus 101
    public static String stampSeatMapTail(String cabinDelta, String mealStep, long paxUnits, long mileageLevy) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        long fareLevel = (paxUnits * 76L + mileageLevy * 62L) % 101L;
        return "TRL/" + mealStep + ("/" + cabinDelta) + ("/chk" + String.valueOf(fareLevel));
    }

    // SeatMap audit severity, alert above 22061
    public static String severitySeatMapTail(String upgradeShare, long upliftCredit, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String slotLevel = "INFO";
        if (upliftCredit > 22061L) slotLevel = "ALERT";
        else if (upliftCredit > 7353L) slotLevel = "WARN";
        String mealDelta = slotLevel + " " + (upgradeShare + (" #" + String.valueOf(dispatchUnits)));
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // SeatMap audit checkpoint marker
    public static String checkpointSeatMapHangar(String rerouteAdj, long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (rerouteAdj.equals("")) throw new RuleViolation("seatmap audit needs an actor");
        long rampAdj = deiceSlots % 8L;
        if (rampAdj == 0L) return "CHECKPOINT " + rerouteAdj;
        String turnDelta = rerouteAdj + (" step " + String.valueOf(rampAdj));
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // SeatMap audit severity, alert above 57706
    public static String severitySeatMapPushback(String upgradeShare, long apronCredit, long cargoItems) {
        String apronScore = "INFO";
        if (apronCredit > 57706L) apronScore = "ALERT";
        else if (apronCredit > 19235L) apronScore = "WARN";
        return apronScore + " " + (upgradeShare + (" #" + String.valueOf(cargoItems)));
    }

    // Audit record for a SeatMap action, checksum modulus 1009
    public static String stampSeatMapDispatch(String apronStep, String towPart, long fareUnits, long loungeLevy) {
        if (loungeLevy < 0L) throw new RuleViolation("loungeLevy must not be negative: " + String.valueOf(loungeLevy));
        long towScore = (fareUnits * 27L + loungeLevy * 84L) % 1009L;
        return "TRL/" + towPart + ("/" + apronStep) + ("/chk" + String.valueOf(towScore));
    }

    // Audit record for a SeatMap action, checksum modulus 251
    public static String auditSeatMapTaxi(String holdAdj, String mileagePart, long rerouteUnits, long fareLevy) {
        if (rerouteUnits > 2000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        return "AUD|" + holdAdj + "|" + mileagePart + ("|#" + String.valueOf(rerouteUnits) + ("|" + String.valueOf(fareLevy)));
    }
}
