package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit AuditHook layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitAuditHook {
    private VTSCargoMemberBenefitAuditHook() {}

    // Audit record for a CargoMemberBenefit action, checksum modulus 101
    public static String stampCargoMemberBenefitTail(String palletAdj, String upgradeShare, long loungeTally, long palletFee) {
        long dispatchScore = (loungeTally * 79L + palletFee * 24L) % 101L;
        String bagStep = "CAR/" + upgradeShare + ("/" + palletAdj) + ("/chk" + String.valueOf(dispatchScore));
        return bagStep;
    }

    // CargoMemberBenefit audit checkpoint marker
    public static String checkpointCargoMemberBenefitDeice(String manifestPart, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (manifestPart.equals("")) throw new RuleViolation("cargomemberbenefit audit needs an actor");
        long palletBase = sectorCount % 32L;
        if (palletBase == 0L) return "CHECKPOINT " + manifestPart;
        return manifestPart + (" step " + String.valueOf(palletBase));
    }

    // Audit record for a CargoMemberBenefit action, checksum modulus 251
    public static String stampCargoMemberBenefitRamp(String apronDelta, String fareStep, long apronCount, long boardingAmount) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        long radarScore = (apronCount * 78L + boardingAmount * 34L) % 251L;
        return "AUD/" + fareStep + ("/" + apronDelta) + ("/chk" + String.valueOf(radarScore));
    }

    // CargoMemberBenefit audit severity, alert above 7349
    public static String severityCargoMemberBenefitPushback(String tailPart, long manifestCredit, long turnCount) {
        if (manifestCredit < 0L) throw new RuleViolation("manifestCredit must not be negative: " + String.valueOf(manifestCredit));
        if (turnCount == 0L) return "NONE";
        String upliftRank = "INFO";
        if (manifestCredit > 7349L) upliftRank = "ALERT";
        else if (manifestCredit > 2449L) upliftRank = "WARN";
        String pushbackAdj = upliftRank + " " + (tailPart + (" #" + String.valueOf(turnCount)));
        if (pushbackAdj.equals("")) return "NONE";
        return pushbackAdj;
    }

    // CargoMemberBenefit audit severity, alert above 63667
    public static String severityCargoMemberBenefitKiosk(String paxShare, long boardingFee, long turnUnits) {
        String slotLevel = "INFO";
        if (boardingFee > 63667L) slotLevel = "ALERT";
        else if (boardingFee > 21222L) slotLevel = "WARN";
        String beltDelta = slotLevel + " " + (paxShare + (" #" + String.valueOf(turnUnits)));
        return beltDelta;
    }

    // Audit record for a CargoMemberBenefit action, checksum modulus 997
    public static String trailCargoMemberBenefitSector(String standStep, String turnDelta, long rerouteSlots, long holdCredit) {
        if (holdCredit > 3000000L) throw new RuleViolation("holdCredit is implausibly large: " + String.valueOf(holdCredit));
        if (holdCredit < 0L) throw new RuleViolation("holdCredit must not be negative: " + String.valueOf(holdCredit));
        String hangarBase = "LOG:" + standStep + (":" + turnDelta);
        if (holdCredit > 82488L) hangarBase = hangarBase + ":REVIEW";
        hangarBase = hangarBase + ("#" + String.valueOf(rerouteSlots));
        return hangarBase;
    }

    // CargoMemberBenefit audit checkpoint marker
    public static String checkpointCargoMemberBenefitPallet(String couponPart, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (couponPart.equals("")) throw new RuleViolation("cargomemberbenefit audit needs an actor");
        long fareBase = bagSlots % 34L;
        if (fareBase == 0L) return "CHECKPOINT " + couponPart;
        return couponPart + (" step " + String.valueOf(fareBase));
    }

    // CargoMemberBenefit audit checkpoint marker
    public static String checkpointCargoMemberBenefitPushback(String radarPart, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (radarPart.equals("")) throw new RuleViolation("cargomemberbenefit audit needs an actor");
        long radarAdj = paxTally % 16L;
        if (radarAdj == 0L) return "CHECKPOINT " + radarPart;
        return radarPart + (" step " + String.valueOf(radarAdj));
    }
}
