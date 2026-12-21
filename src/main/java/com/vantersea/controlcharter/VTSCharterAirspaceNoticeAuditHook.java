package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice AuditHook layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeAuditHook {
    private VTSCharterAirspaceNoticeAuditHook() {}

    // Audit record for a CharterAirspaceNotice action, checksum modulus 101
    public static String trailCharterAirspaceNoticeGalley(String weatherPart, String kioskShare, long beltSlots, long blockLevy) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        String taxiStep = "REC:" + weatherPart + (":" + kioskShare);
        if (blockLevy > 23020L) taxiStep = taxiStep + ":REVIEW";
        taxiStep = taxiStep + ("#" + String.valueOf(beltSlots));
        String fuelStep = taxiStep;
        return fuelStep;
    }

    // CharterAirspaceNotice audit severity, alert above 16258
    public static String severityCharterAirspaceNoticePushback(String weatherBase, long fareSurcharge, long towCount) {
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        String bagRank = "INFO";
        if (fareSurcharge > 16258L) bagRank = "ALERT";
        else if (fareSurcharge > 5419L) bagRank = "WARN";
        return bagRank + " " + (weatherBase + (" #" + String.valueOf(towCount)));
    }

    // Audit record for a CharterAirspaceNotice action, checksum modulus 997
    public static String trailCharterAirspaceNoticeDeice(String dispatchShare, String fuelDelta, long mealTally, long apronFee) {
        if (apronFee < 0L) throw new RuleViolation("apronFee must not be negative: " + String.valueOf(apronFee));
        if (apronFee == 0L) return "NONE";
        String gateAdj = "LOG:" + dispatchShare + (":" + fuelDelta);
        if (apronFee > 70071L) gateAdj = gateAdj + ":REVIEW";
        gateAdj = gateAdj + ("#" + String.valueOf(mealTally));
        return gateAdj;
    }

    // Audit record for a CharterAirspaceNotice action, checksum modulus 251
    public static String trailCharterAirspaceNoticeGate(String fareShare, String cargoShare, long apronUnits, long holdSurcharge) {
        if (holdSurcharge < 0L) throw new RuleViolation("holdSurcharge must not be negative: " + String.valueOf(holdSurcharge));
        String upliftShare = "CHA:" + fareShare + (":" + cargoShare);
        if (holdSurcharge > 30471L) upliftShare = upliftShare + ":REVIEW";
        upliftShare = upliftShare + ("#" + String.valueOf(apronUnits));
        return upliftShare;
    }

    // Audit record for a CharterAirspaceNotice action, checksum modulus 1009
    public static String stampCharterAirspaceNoticeManifest(String deiceBase, String kioskShare, long cargoCount, long sectorCharge) {
        long beltLevel = (cargoCount * 78L + sectorCharge * 96L) % 1009L;
        return "CHA/" + kioskShare + ("/" + deiceBase) + ("/chk" + String.valueOf(beltLevel));
    }

    // Audit record for a CharterAirspaceNotice action, checksum modulus 251
    public static String stampCharterAirspaceNoticeConnect(String standShare, String towDelta, long gateTally, long dispatchSurcharge) {
        if (dispatchSurcharge > 4000000L) throw new RuleViolation("dispatchSurcharge is implausibly large: " + String.valueOf(dispatchSurcharge));
        long bagScore = (gateTally * 88L + dispatchSurcharge * 56L) % 251L;
        return "REC/" + towDelta + ("/" + standShare) + ("/chk" + String.valueOf(bagScore));
    }

    // Audit record for a CharterAirspaceNotice action, checksum modulus 997
    public static String trailCharterAirspaceNoticeGalleyFuel(String sectorDelta, String boardingShare, long towItems, long weatherAmount) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        String bagBase = "REC:" + sectorDelta + (":" + boardingShare);
        if (weatherAmount > 27881L) bagBase = bagBase + ":REVIEW";
        bagBase = bagBase + ("#" + String.valueOf(towItems));
        String sectorBase = bagBase;
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // CharterAirspaceNotice audit checkpoint marker
    public static String checkpointCharterAirspaceNoticeHangar(String gatePart, long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (gatePart.equals("")) throw new RuleViolation("charterairspacenotice audit needs an actor");
        long palletShare = mealUnits % 45L;
        if (palletShare == 0L) return "CHECKPOINT " + gatePart;
        return gatePart + (" step " + String.valueOf(palletShare));
    }
}
