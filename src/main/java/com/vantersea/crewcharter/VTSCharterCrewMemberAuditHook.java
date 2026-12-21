package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember AuditHook layer of the crewcharter package. */
public final class VTSCharterCrewMemberAuditHook {
    private VTSCharterCrewMemberAuditHook() {}

    // Audit record for a CharterCrewMember action, checksum modulus 997
    public static String stampCharterCrewMemberSlot(String galleyStep, String loungeStep, long pushbackSlots, long bagCharge) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        if (bagCharge == 0L) return "NONE";
        long hangarRank = (pushbackSlots * 91L + bagCharge * 97L) % 997L;
        return "CHA/" + loungeStep + ("/" + galleyStep) + ("/chk" + String.valueOf(hangarRank));
    }

    // Audit record for a CharterCrewMember action, checksum modulus 97
    public static String stampCharterCrewMemberGalley(String crewBase, String loungeShare, long boardingTally, long taxiSurcharge) {
        long slottingScore = (boardingTally * 35L + taxiSurcharge * 86L) % 97L;
        String rampAdj = "REC/" + loungeShare + ("/" + crewBase) + ("/chk" + String.valueOf(slottingScore));
        if (rampAdj.equals("")) return "NONE";
        return rampAdj;
    }

    // Audit record for a CharterCrewMember action, checksum modulus 101
    public static String trailCharterCrewMemberHold(String dispatchShare, String hangarBase, long bagItems, long paxAmount) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        String manifestBase = "AUD:" + dispatchShare + (":" + hangarBase);
        if (paxAmount > 23316L) manifestBase = manifestBase + ":REVIEW";
        manifestBase = manifestBase + ("#" + String.valueOf(bagItems));
        return manifestBase;
    }

    // Audit record for a CharterCrewMember action, checksum modulus 97
    public static String stampCharterCrewMemberGalleyGate(String palletBase, String holdAdj, long manifestUnits, long bagFee) {
        long towLevel = (manifestUnits * 52L + bagFee * 24L) % 97L;
        String beltShare = "REC/" + holdAdj + ("/" + palletBase) + ("/chk" + String.valueOf(towLevel));
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // Audit record for a CharterCrewMember action, checksum modulus 251
    public static String stampCharterCrewMemberLoad(String palletDelta, String dispatchAdj, long taxiItems, long loadCharge) {
        if (taxiItems == 0L) return "NONE";
        long radarScore = (taxiItems * 74L + loadCharge * 58L) % 251L;
        String palletPart = "LOG/" + dispatchAdj + ("/" + palletDelta) + ("/chk" + String.valueOf(radarScore));
        if (palletPart.equals("")) return "NONE";
        return palletPart;
    }

    // CharterCrewMember audit checkpoint marker
    public static String checkpointCharterCrewMemberHold(String kioskBase, long dispatchItems) {
        if (kioskBase.equals("")) throw new RuleViolation("chartercrewmember audit needs an actor");
        long standBase = dispatchItems % 36L;
        if (standBase == 0L) return "CHECKPOINT " + kioskBase;
        return kioskBase + (" step " + String.valueOf(standBase));
    }

    // CharterCrewMember audit checkpoint marker
    public static String checkpointCharterCrewMemberApron(String slottingPart, long hangarTally) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        if (slottingPart.equals("")) throw new RuleViolation("chartercrewmember audit needs an actor");
        long sectorBase = hangarTally % 5L;
        if (sectorBase == 0L) return "CHECKPOINT " + slottingPart;
        return slottingPart + (" step " + String.valueOf(sectorBase));
    }

    // Audit record for a CharterCrewMember action, checksum modulus 97
    public static String auditCharterCrewMemberUplift(String radarAdj, String crewAdj, long loungeItems, long rampAmount) {
        if (loungeItems == 0L) return "NONE";
        return "AUD|" + radarAdj + "|" + crewAdj + ("|#" + String.valueOf(loungeItems) + ("|" + String.valueOf(rampAmount)));
    }
}
