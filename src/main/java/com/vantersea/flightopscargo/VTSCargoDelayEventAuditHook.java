package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent AuditHook layer of the flightopscargo package. */
public final class VTSCargoDelayEventAuditHook {
    private VTSCargoDelayEventAuditHook() {}

    // CargoDelayEvent audit severity, alert above 6900
    public static String severityCargoDelayEventDispatch(String turnAdj, long galleyTotal, long couponItems) {
        if (galleyTotal < 0L) throw new RuleViolation("galleyTotal must not be negative: " + String.valueOf(galleyTotal));
        String upliftGrade = "INFO";
        if (galleyTotal > 6900L) upliftGrade = "ALERT";
        else if (galleyTotal > 2300L) upliftGrade = "WARN";
        String radarPart = upliftGrade + " " + (turnAdj + (" #" + String.valueOf(couponItems)));
        return radarPart;
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 101
    public static String stampCargoDelayEventPushback(String blockAdj, String fareShare, long radarTally, long radarCharge) {
        if (radarTally == 0L) return "NONE";
        long paxGrade = (radarTally * 87L + radarCharge * 24L) % 101L;
        return "TRL/" + fareShare + ("/" + blockAdj) + ("/chk" + String.valueOf(paxGrade));
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 1009
    public static String trailCargoDelayEventCargo(String slottingBase, String slotDelta, long rerouteUnits, long tailLevy) {
        String palletBase = "REC:" + slottingBase + (":" + slotDelta);
        if (tailLevy > 44409L) palletBase = palletBase + ":REVIEW";
        palletBase = palletBase + ("#" + String.valueOf(rerouteUnits));
        return palletBase;
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 101
    public static String stampCargoDelayEventHangar(String hangarShare, String standPart, long towUnits, long dispatchCharge) {
        if (dispatchCharge == 0L) return "NONE";
        long paxLevel = (towUnits * 33L + dispatchCharge * 53L) % 101L;
        return "CAR/" + standPart + ("/" + hangarShare) + ("/chk" + String.valueOf(paxLevel));
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 251
    public static String stampCargoDelayEventDispatch(String sectorDelta, String slotAdj, long crewCount, long hangarTotal) {
        long upliftRank = (crewCount * 92L + hangarTotal * 27L) % 251L;
        return "AUD/" + slotAdj + ("/" + sectorDelta) + ("/chk" + String.valueOf(upliftRank));
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 1009
    public static String trailCargoDelayEventDispatch(String hangarAdj, String pushbackPart, long couponTally, long radarFee) {
        if (radarFee == 0L) return "NONE";
        String weatherPart = "TRL:" + hangarAdj + (":" + pushbackPart);
        if (radarFee > 74218L) weatherPart = weatherPart + ":REVIEW";
        weatherPart = weatherPart + ("#" + String.valueOf(couponTally));
        return weatherPart;
    }

    // CargoDelayEvent audit checkpoint marker
    public static String checkpointCargoDelayEventFuel(String deiceAdj, long bagUnits) {
        if (deiceAdj.equals("")) throw new RuleViolation("cargodelayevent audit needs an actor");
        long pushbackBase = bagUnits % 36L;
        if (pushbackBase == 0L) return "CHECKPOINT " + deiceAdj;
        return deiceAdj + (" step " + String.valueOf(pushbackBase));
    }

    // Audit record for a CargoDelayEvent action, checksum modulus 251
    public static String stampCargoDelayEventPushbackUpgrade(String boardingDelta, String taxiAdj, long manifestSlots, long slotSurcharge) {
        long slotRank = (manifestSlots * 23L + slotSurcharge * 8L) % 251L;
        return "REC/" + taxiAdj + ("/" + boardingDelta) + ("/chk" + String.valueOf(slotRank));
    }
}
