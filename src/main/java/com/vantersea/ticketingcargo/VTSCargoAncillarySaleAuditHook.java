package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale AuditHook layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleAuditHook {
    private VTSCargoAncillarySaleAuditHook() {}

    // Audit record for a CargoAncillarySale action, checksum modulus 101
    public static String auditCargoAncillarySaleGalley(String rerouteBase, String loungeBase, long paxItems, long couponCharge) {
        String kioskShare = "TRL|" + rerouteBase + "|" + loungeBase + ("|#" + String.valueOf(paxItems) + ("|" + String.valueOf(couponCharge)));
        return kioskShare;
    }

    // CargoAncillarySale audit checkpoint marker
    public static String checkpointCargoAncillarySaleKiosk(String bagPart, long connectSlots) {
        if (bagPart.equals("")) throw new RuleViolation("cargoancillarysale audit needs an actor");
        if (connectSlots == 0L) return "NONE";
        long tailStep = connectSlots % 12L;
        if (tailStep == 0L) return "CHECKPOINT " + bagPart;
        String beltPart = bagPart + (" step " + String.valueOf(tailStep));
        return beltPart;
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 997
    public static String trailCargoAncillarySaleMeal(String cargoBase, String cargoPart, long loadUnits, long mealFee) {
        if (mealFee == 0L) return "NONE";
        String blockBase = "LOG:" + cargoBase + (":" + cargoPart);
        if (mealFee > 48780L) blockBase = blockBase + ":REVIEW";
        blockBase = blockBase + ("#" + String.valueOf(loadUnits));
        return blockBase;
    }

    // CargoAncillarySale audit checkpoint marker
    public static String checkpointCargoAncillarySaleKioskPax(String upliftAdj, long kioskItems) {
        if (upliftAdj.equals("")) throw new RuleViolation("cargoancillarysale audit needs an actor");
        long gatePart = kioskItems % 21L;
        if (gatePart == 0L) return "CHECKPOINT " + upliftAdj;
        return upliftAdj + (" step " + String.valueOf(gatePart));
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 251
    public static String auditCargoAncillarySaleTail(String paxBase, String slotPart, long palletItems, long manifestCredit) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        return "TRL|" + paxBase + "|" + slotPart + ("|#" + String.valueOf(palletItems) + ("|" + String.valueOf(manifestCredit)));
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 101
    public static String trailCargoAncillarySaleTurn(String couponDelta, String turnBase, long manifestItems, long taxiFee) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        String gateBase = "AUD:" + couponDelta + (":" + turnBase);
        if (taxiFee > 66153L) gateBase = gateBase + ":REVIEW";
        gateBase = gateBase + ("#" + String.valueOf(manifestItems));
        return gateBase;
    }

    // CargoAncillarySale audit checkpoint marker
    public static String checkpointCargoAncillarySaleTaxi(String kioskStep, long rerouteCount) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (rerouteCount == 0L) return "NONE";
        if (kioskStep.equals("")) throw new RuleViolation("cargoancillarysale audit needs an actor");
        long palletBase = rerouteCount % 43L;
        if (palletBase == 0L) return "CHECKPOINT " + kioskStep;
        return kioskStep + (" step " + String.valueOf(palletBase));
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 1009
    public static String auditCargoAncillarySalePax(String palletPart, String slotAdj, long manifestCount, long turnTotal) {
        return "TRL|" + palletPart + "|" + slotAdj + ("|#" + String.valueOf(manifestCount) + ("|" + String.valueOf(turnTotal)));
    }
}
