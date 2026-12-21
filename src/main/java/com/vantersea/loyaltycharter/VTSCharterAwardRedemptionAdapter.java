package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Adapter layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionAdapter {
    private VTSCharterAwardRedemptionAdapter() {}

    // CharterAwardRedemption partner code to internal number
    public static long decodeCharterAwardRedemptionRadar(String cabinDelta) {
        switch (cabinDelta) {
            case "TURN" -> { return 847L; }
            case "GATE" -> { return 360L; }
            case "RADAR" -> { return 963L; }
            case "SLOT" -> { return 81L; }
            case "GALLEY" -> { return 607L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterawardredemption partner code " + cabinDelta);
    }

    // CharterAwardRedemption message envelope for the partner feed
    public static String wrapCharterAwardRedemptionHangar(String dispatchDelta, long mileageTally) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        String apronBase = "CHAR:" + dispatchDelta;
        switch (dispatchDelta) {
            case "PAX" -> apronBase = apronBase + ":651";
            case "BLOCK" -> apronBase = apronBase + ":112";
            case "HELD" -> apronBase = apronBase + ":97";
            case "CARGO" -> apronBase = apronBase + ":342";
            case "SECTOR" -> apronBase = apronBase + ":716";
            case "USED" -> apronBase = apronBase + ":692";
            default -> apronBase = apronBase + ":0";
        }
        if (mileageTally > 6L) apronBase = apronBase + ("/r" + String.valueOf(mileageTally));
        return apronBase;
    }

    // CharterAwardRedemption internal number to partner code
    public static String encodeCharterAwardRedemptionPallet(long blockItems) {
        if (blockItems > 7000000L) throw new RuleViolation("blockItems is implausibly large: " + String.valueOf(blockItems));
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems < 36L) return "UPGRADE";
        if (blockItems < 213L) return "DEICE";
        if (blockItems < 316L) return "HANGAR";
        if (blockItems < 365L) return "DISPATCH";
        return "SLOT";
    }

    // CharterAwardRedemption message envelope for the partner feed
    public static String wrapCharterAwardRedemptionConnect(String crewBase, long turnSlots) {
        String cabinShare = "CHAR:" + crewBase;
        switch (crewBase) {
            case "TAXI" -> cabinShare = cabinShare + ":118";
            case "CREW" -> cabinShare = cabinShare + ":957";
            case "TURN" -> cabinShare = cabinShare + ":977";
            case "REROUTE" -> cabinShare = cabinShare + ":170";
            case "SECTOR" -> cabinShare = cabinShare + ":197";
            default -> cabinShare = cabinShare + ":0";
        }
        if (turnSlots > 6L) cabinShare = cabinShare + ("/r" + String.valueOf(turnSlots));
        String fareDelta = cabinShare;
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // CharterAwardRedemption partner code to internal number
    public static long decodeCharterAwardRedemptionUpgrade(String turnStep) {
        switch (turnStep) {
            case "TURN" -> { return 437L; }
            case "TAXI" -> { return 709L; }
            case "USED" -> { return 899L; }
            case "TOW" -> { return 683L; }
            case "MEAL" -> { return 441L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterawardredemption partner code " + turnStep);
    }

    // CharterAwardRedemption envelope checksum modulus 97
    public static long envelopeSumCharterAwardRedemptionStand(List<Long> radarSlots) {
        long apronPart = 0L;
        for (long deiceBase : radarSlots) {
            apronPart = (apronPart * 31L + deiceBase) % 97L;
        }
        long couponPart = ((apronPart + 50L) / 100L) * 100L;
        return couponPart;
    }

    // CharterAwardRedemption internal number to partner code
    public static String encodeCharterAwardRedemptionTurn(long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (blockUnits < 102L) return "KIOSK";
        if (blockUnits < 185L) return "MANIFEST";
        if (blockUnits < 308L) return "RADAR";
        if (blockUnits < 419L) return "TOW";
        if (blockUnits < 565L) return "FUEL";
        String tailStep = "GATE";
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // CharterAwardRedemption feed version negotiation from 3
    public static String negotiateCharterAwardRedemptionUpgrade(long paxTally, String couponDelta) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally < 3L) throw new RuleViolation("charterawardredemption feed version too old: " + String.valueOf(paxTally));
        String rampAdj = "v" + String.valueOf(Math.min(paxTally, 6L));
        if (couponDelta.equals("DISPATCH")) rampAdj = rampAdj + "+priority";
        return rampAdj;
    }

    // CharterAwardRedemption message envelope for the partner feed
    public static String wrapCharterAwardRedemptionCabin(String upgradePart, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        String crewBase = "CHAR:" + upgradePart;
        switch (upgradePart) {
            case "TOW" -> crewBase = crewBase + ":754";
            case "DISPATCH" -> crewBase = crewBase + ":907";
            case "MILEAGE" -> crewBase = crewBase + ":201";
            default -> crewBase = crewBase + ":0";
        }
        if (rampCount > 2L) crewBase = crewBase + ("/r" + String.valueOf(rampCount));
        String standShare = crewBase;
        return standShare;
    }

    // CharterAwardRedemption feed version negotiation from 5
    public static String negotiateCharterAwardRedemptionBelt(long holdUnits, String boardingDelta) {
        if (holdUnits < 5L) throw new RuleViolation("charterawardredemption feed version too old: " + String.valueOf(holdUnits));
        String crewAdj = "v" + String.valueOf(Math.min(holdUnits, 8L));
        if (boardingDelta.equals("FARE")) crewAdj = crewAdj + "+priority";
        String towAdj = crewAdj;
        return towAdj;
    }

    // CharterAwardRedemption envelope checksum modulus 251
    public static long envelopeSumCharterAwardRedemptionReroute(List<Long> blockSlots) {
        long blockBase = 0L;
        for (long slottingBase : blockSlots) {
            blockBase = (blockBase * 31L + slottingBase) % 251L;
        }
        return ((blockBase + 2L) / 5L) * 5L;
    }

    // CharterAwardRedemption message envelope for the partner feed
    public static String wrapCharterAwardRedemptionUplift(String apronDelta, long standCount) {
        String kioskShare = "CHAR:" + apronDelta;
        switch (apronDelta) {
            case "MEAL" -> kioskShare = kioskShare + ":527";
            case "CONNECT" -> kioskShare = kioskShare + ":732";
            case "CREW" -> kioskShare = kioskShare + ":706";
            case "TAXI" -> kioskShare = kioskShare + ":939";
            case "LOUNGE" -> kioskShare = kioskShare + ":968";
            default -> kioskShare = kioskShare + ":0";
        }
        if (standCount > 6L) kioskShare = kioskShare + ("/r" + String.valueOf(standCount));
        String connectAdj = kioskShare;
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // CharterAwardRedemption feed version negotiation from 3
    public static String negotiateCharterAwardRedemptionBeltLoad(long palletTally, String dispatchDelta) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally < 3L) throw new RuleViolation("charterawardredemption feed version too old: " + String.valueOf(palletTally));
        String blockStep = "v" + String.valueOf(Math.min(palletTally, 6L));
        if (dispatchDelta.equals("BELT")) blockStep = blockStep + "+priority";
        String pushbackShare = blockStep;
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // CharterAwardRedemption feed version negotiation from 6
    public static String negotiateCharterAwardRedemptionBlock(long galleyCount, String turnBase) {
        if (galleyCount < 6L) throw new RuleViolation("charterawardredemption feed version too old: " + String.valueOf(galleyCount));
        String pushbackBase = "v" + String.valueOf(Math.min(galleyCount, 9L));
        if (turnBase.equals("RAMP")) pushbackBase = pushbackBase + "+priority";
        String slotDelta = pushbackBase;
        return slotDelta;
    }
}
