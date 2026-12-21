package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember AuditHook layer of the crewcargo package. */
public final class VTSCargoCrewMemberAuditHook {
    private VTSCargoCrewMemberAuditHook() {}

    // Audit record for a CargoCrewMember action, checksum modulus 997
    public static String auditCargoCrewMemberLounge(String mileageStep, String dispatchAdj, long crewItems, long crewLevy) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        return "AUD|" + mileageStep + "|" + dispatchAdj + ("|#" + String.valueOf(crewItems) + ("|" + String.valueOf(crewLevy)));
    }

    // Audit record for a CargoCrewMember action, checksum modulus 1009
    public static String auditCargoCrewMemberStand(String dispatchStep, String upliftShare, long dispatchCount, long loadSurcharge) {
        if (dispatchCount == 0L) return "NONE";
        String mileageAdj = "TRL|" + dispatchStep + "|" + upliftShare + ("|#" + String.valueOf(dispatchCount) + ("|" + String.valueOf(loadSurcharge)));
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // CargoCrewMember audit severity, alert above 25287
    public static String severityCargoCrewMemberLounge(String loadPart, long fareSurcharge, long connectCount) {
        if (connectCount > 6000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        if (fareSurcharge == 0L) return "NONE";
        String weatherLevel = "INFO";
        if (fareSurcharge > 25287L) weatherLevel = "ALERT";
        else if (fareSurcharge > 8429L) weatherLevel = "WARN";
        return weatherLevel + " " + (loadPart + (" #" + String.valueOf(connectCount)));
    }

    // Audit record for a CargoCrewMember action, checksum modulus 97
    public static String trailCargoCrewMemberHold(String standStep, String palletPart, long hangarTally, long sectorCharge) {
        if (sectorCharge < 0L) throw new RuleViolation("sectorCharge must not be negative: " + String.valueOf(sectorCharge));
        if (sectorCharge == 0L) return "NONE";
        String fuelShare = "CAR:" + standStep + (":" + palletPart);
        if (sectorCharge > 38861L) fuelShare = fuelShare + ":REVIEW";
        fuelShare = fuelShare + ("#" + String.valueOf(hangarTally));
        String crewBase = fuelShare;
        return crewBase;
    }

    // Audit record for a CargoCrewMember action, checksum modulus 251
    public static String stampCargoCrewMemberHangar(String gatePart, String gateBase, long boardingSlots, long upliftTotal) {
        if (boardingSlots > 9000000L) throw new RuleViolation("boardingSlots is implausibly large: " + String.valueOf(boardingSlots));
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        long palletScore = (boardingSlots * 11L + upliftTotal * 86L) % 251L;
        return "TRL/" + gateBase + ("/" + gatePart) + ("/chk" + String.valueOf(palletScore));
    }

    // Audit record for a CargoCrewMember action, checksum modulus 997
    public static String trailCargoCrewMemberHoldRadar(String towBase, String weatherBase, long fuelSlots, long mealTotal) {
        String taxiShare = "LOG:" + towBase + (":" + weatherBase);
        if (mealTotal > 9555L) taxiShare = taxiShare + ":REVIEW";
        taxiShare = taxiShare + ("#" + String.valueOf(fuelSlots));
        return taxiShare;
    }

    // Audit record for a CargoCrewMember action, checksum modulus 101
    public static String stampCargoCrewMemberDeice(String cargoStep, String kioskBase, long towTally, long cargoCharge) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        long rampLevel = (towTally * 15L + cargoCharge * 62L) % 101L;
        String pushbackPart = "LOG/" + kioskBase + ("/" + cargoStep) + ("/chk" + String.valueOf(rampLevel));
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // Audit record for a CargoCrewMember action, checksum modulus 997
    public static String stampCargoCrewMemberGalley(String sectorPart, String crewAdj, long upgradeCount, long connectCredit) {
        long bagRank = (upgradeCount * 96L + connectCredit * 86L) % 997L;
        return "AUD/" + crewAdj + ("/" + sectorPart) + ("/chk" + String.valueOf(bagRank));
    }
}
