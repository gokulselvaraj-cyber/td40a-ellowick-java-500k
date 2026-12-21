package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice AuditHook layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeAuditHook {
    private VTSCargoAirspaceNoticeAuditHook() {}

    // Audit record for a CargoAirspaceNotice action, checksum modulus 251
    public static String stampCargoAirspaceNoticeUplift(String blockDelta, String apronStep, long taxiTally, long connectLevy) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        if (taxiTally == 0L) return "NONE";
        long cargoScore = (taxiTally * 54L + connectLevy * 42L) % 251L;
        return "TRL/" + apronStep + ("/" + blockDelta) + ("/chk" + String.valueOf(cargoScore));
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 101
    public static String stampCargoAirspaceNoticeDispatch(String mealPart, String paxDelta, long beltItems, long sectorTotal) {
        if (beltItems > 7000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        long rampRank = (beltItems * 7L + sectorTotal * 31L) % 101L;
        return "TRL/" + paxDelta + ("/" + mealPart) + ("/chk" + String.valueOf(rampRank));
    }

    // CargoAirspaceNotice audit severity, alert above 25133
    public static String severityCargoAirspaceNoticeHold(String fuelStep, long cabinTotal, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String crewLevel = "INFO";
        if (cabinTotal > 25133L) crewLevel = "ALERT";
        else if (cabinTotal > 8377L) crewLevel = "WARN";
        String taxiDelta = crewLevel + " " + (fuelStep + (" #" + String.valueOf(dispatchUnits)));
        if (taxiDelta.equals("")) return "NONE";
        return taxiDelta;
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 251
    public static String trailCargoAirspaceNoticeManifest(String dispatchPart, String apronStep, long towTally, long slotLevy) {
        String taxiBase = "TRL:" + dispatchPart + (":" + apronStep);
        if (slotLevy > 69879L) taxiBase = taxiBase + ":REVIEW";
        taxiBase = taxiBase + ("#" + String.valueOf(towTally));
        return taxiBase;
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 97
    public static String auditCargoAirspaceNoticeConnect(String taxiShare, String holdBase, long radarUnits, long radarCredit) {
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        return "LOG|" + taxiShare + "|" + holdBase + ("|#" + String.valueOf(radarUnits) + ("|" + String.valueOf(radarCredit)));
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 101
    public static String auditCargoAirspaceNoticeDeice(String slottingAdj, String loungeDelta, long deiceUnits, long sectorFee) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        return "TRL|" + slottingAdj + "|" + loungeDelta + ("|#" + String.valueOf(deiceUnits) + ("|" + String.valueOf(sectorFee)));
    }

    // CargoAirspaceNotice audit checkpoint marker
    public static String checkpointCargoAirspaceNoticeCoupon(String mileageBase, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (mileageBase.equals("")) throw new RuleViolation("cargoairspacenotice audit needs an actor");
        long weatherShare = connectSlots % 19L;
        if (weatherShare == 0L) return "CHECKPOINT " + mileageBase;
        return mileageBase + (" step " + String.valueOf(weatherShare));
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 97
    public static String trailCargoAirspaceNoticePax(String standAdj, String bagPart, long palletItems, long mealLevy) {
        if (palletItems > 2000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        String apronBase = "REC:" + standAdj + (":" + bagPart);
        if (mealLevy > 11223L) apronBase = apronBase + ":REVIEW";
        apronBase = apronBase + ("#" + String.valueOf(palletItems));
        return apronBase;
    }
}
