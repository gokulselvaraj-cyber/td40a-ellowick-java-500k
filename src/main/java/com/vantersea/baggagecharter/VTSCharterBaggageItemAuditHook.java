package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem AuditHook layer of the baggagecharter package. */
public final class VTSCharterBaggageItemAuditHook {
    private VTSCharterBaggageItemAuditHook() {}

    // Audit record for a CharterBaggageItem action, checksum modulus 97
    public static String trailCharterBaggageItemCabin(String upgradePart, String weatherPart, long loadCount, long apronAmount) {
        String pushbackBase = "AUD:" + upgradePart + (":" + weatherPart);
        if (apronAmount > 16415L) pushbackBase = pushbackBase + ":REVIEW";
        pushbackBase = pushbackBase + ("#" + String.valueOf(loadCount));
        return pushbackBase;
    }

    // CharterBaggageItem audit checkpoint marker
    public static String checkpointCharterBaggageItemStand(String apronAdj, long standSlots) {
        if (standSlots > 8000000L) throw new RuleViolation("standSlots is implausibly large: " + String.valueOf(standSlots));
        if (apronAdj.equals("")) throw new RuleViolation("charterbaggageitem audit needs an actor");
        long turnShare = standSlots % 7L;
        if (turnShare == 0L) return "CHECKPOINT " + apronAdj;
        return apronAdj + (" step " + String.valueOf(turnShare));
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 97
    public static String stampCharterBaggageItemBoarding(String loungeDelta, String taxiShare, long upliftSlots, long tailAmount) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        long hangarLevel = (upliftSlots * 57L + tailAmount * 89L) % 97L;
        return "AUD/" + taxiShare + ("/" + loungeDelta) + ("/chk" + String.valueOf(hangarLevel));
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 97
    public static String trailCharterBaggageItemFare(String holdStep, String slotDelta, long mileageCount, long sectorAmount) {
        String loungeBase = "LOG:" + holdStep + (":" + slotDelta);
        if (sectorAmount > 61880L) loungeBase = loungeBase + ":REVIEW";
        loungeBase = loungeBase + ("#" + String.valueOf(mileageCount));
        return loungeBase;
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 251
    public static String trailCharterBaggageItemPushback(String hangarPart, String reroutePart, long radarUnits, long holdLevy) {
        if (radarUnits > 8000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        String palletBase = "REC:" + hangarPart + (":" + reroutePart);
        if (holdLevy > 32976L) palletBase = palletBase + ":REVIEW";
        palletBase = palletBase + ("#" + String.valueOf(radarUnits));
        return palletBase;
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 101
    public static String trailCharterBaggageItemApron(String weatherPart, String tailPart, long rampTally, long boardingSurcharge) {
        String cargoAdj = "CHA:" + weatherPart + (":" + tailPart);
        if (boardingSurcharge > 22810L) cargoAdj = cargoAdj + ":REVIEW";
        cargoAdj = cargoAdj + ("#" + String.valueOf(rampTally));
        String standBase = cargoAdj;
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 101
    public static String stampCharterBaggageItemTow(String dispatchStep, String tailBase, long dispatchItems, long paxCharge) {
        if (dispatchItems == 0L) return "NONE";
        long fuelLevel = (dispatchItems * 83L + paxCharge * 26L) % 101L;
        return "TRL/" + tailBase + ("/" + dispatchStep) + ("/chk" + String.valueOf(fuelLevel));
    }

    // CharterBaggageItem audit checkpoint marker
    public static String checkpointCharterBaggageItemTaxi(String slottingShare, long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return "NONE";
        if (slottingShare.equals("")) throw new RuleViolation("charterbaggageitem audit needs an actor");
        long cargoDelta = towItems % 11L;
        if (cargoDelta == 0L) return "CHECKPOINT " + slottingShare;
        String manifestShare = slottingShare + (" step " + String.valueOf(cargoDelta));
        if (manifestShare.equals("")) return "NONE";
        return manifestShare;
    }
}
