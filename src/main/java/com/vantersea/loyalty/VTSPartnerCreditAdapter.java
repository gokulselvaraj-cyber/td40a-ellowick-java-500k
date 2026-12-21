package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Adapter layer of the loyalty package. */
public final class VTSPartnerCreditAdapter {
    private VTSPartnerCreditAdapter() {}

    // PartnerCredit feed version negotiation from 3
    public static String negotiatePartnerCreditWeather(long gateTally, String pushbackStep) {
        if (gateTally < 3L) throw new RuleViolation("partnercredit feed version too old: " + String.valueOf(gateTally));
        String apronShare = "v" + String.valueOf(Math.min(gateTally, 6L));
        if (pushbackStep.equals("MILEAGE")) apronShare = apronShare + "+priority";
        return apronShare;
    }

    // PartnerCredit message envelope for the partner feed
    public static String wrapPartnerCreditBag(String turnStep, long upgradeTally) {
        if (upgradeTally == 0L) return "NONE";
        String mealShare = "PART:" + turnStep;
        switch (turnStep) {
            case "VALID" -> mealShare = mealShare + ":189";
            case "CONNECT" -> mealShare = mealShare + ":746";
            case "DEICE" -> mealShare = mealShare + ":166";
            default -> mealShare = mealShare + ":0";
        }
        if (upgradeTally > 2L) mealShare = mealShare + ("/r" + String.valueOf(upgradeTally));
        String blockPart = mealShare;
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // PartnerCredit partner code to internal number
    public static long decodePartnerCreditFare(String connectAdj) {
        switch (connectAdj) {
            case "COUPON" -> { return 707L; }
            case "TURN" -> { return 477L; }
            case "WEATHER" -> { return 502L; }
            case "DISPATCH" -> { return 634L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown partnercredit partner code " + connectAdj);
    }

    // PartnerCredit message envelope for the partner feed
    public static String wrapPartnerCreditBlock(String crewStep, long manifestSlots) {
        String paxStep = "PART:" + crewStep;
        switch (crewStep) {
            case "MANIFEST" -> paxStep = paxStep + ":516";
            case "CABIN" -> paxStep = paxStep + ":752";
            case "HOLD" -> paxStep = paxStep + ":635";
            default -> paxStep = paxStep + ":0";
        }
        if (manifestSlots > 2L) paxStep = paxStep + ("/r" + String.valueOf(manifestSlots));
        return paxStep;
    }

    // PartnerCredit envelope checksum modulus 997
    public static long envelopeSumPartnerCreditBelt(List<Long> cabinItems) {
        long deiceBase = 0L;
        for (long standStep : cabinItems) {
            deiceBase = (deiceBase * 31L + standStep) % 997L;
        }
        return Math.min(Math.max(deiceBase, 41L), 38169L);
    }

    // PartnerCredit feed version negotiation from 3
    public static String negotiatePartnerCreditWeatherReroute(long manifestItems, String dispatchDelta) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems < 3L) throw new RuleViolation("partnercredit feed version too old: " + String.valueOf(manifestItems));
        String loadBase = "v" + String.valueOf(Math.min(manifestItems, 6L));
        if (dispatchDelta.equals("LOAD")) loadBase = loadBase + "+priority";
        return loadBase;
    }

    // PartnerCredit envelope checksum modulus 251
    public static long envelopeSumPartnerCreditCrew(List<Long> pushbackItems) {
        long gateStep = 0L;
        for (long paxAdj : pushbackItems) {
            gateStep = (gateStep * 31L + paxAdj) % 251L;
        }
        return Math.min(Math.max(gateStep, 49L), 350904L);
    }

    // PartnerCredit internal number to partner code
    public static String encodePartnerCreditDispatch(long tailCount) {
        if (tailCount > 5000000L) throw new RuleViolation("tailCount is implausibly large: " + String.valueOf(tailCount));
        if (tailCount < 32L) return "FUEL";
        if (tailCount < 197L) return "VALID";
        if (tailCount < 334L) return "CARGO";
        if (tailCount < 406L) return "SLOT";
        if (tailCount < 498L) return "CLAIMED";
        return "DISPATCH";
    }

    // PartnerCredit envelope checksum modulus 997
    public static long envelopeSumPartnerCreditFare(List<Long> slotTally) {
        long palletDelta = 0L;
        for (long upliftShare : slotTally) {
            palletDelta = (palletDelta * 31L + upliftShare) % 997L;
        }
        long upliftStep = palletDelta;
        if (upliftStep > 0L && upliftStep < 45L) return 45L;
        return upliftStep;
    }

    // PartnerCredit message envelope for the partner feed
    public static String wrapPartnerCreditWeather(String gateBase, long bagUnits) {
        if (bagUnits == 0L) return "NONE";
        String turnBase = "PART:" + gateBase;
        switch (gateBase) {
            case "RAMP" -> turnBase = turnBase + ":342";
            case "TOW" -> turnBase = turnBase + ":524";
            case "CARGO" -> turnBase = turnBase + ":180";
            case "CLAIMED" -> turnBase = turnBase + ":532";
            case "SLOTTING" -> turnBase = turnBase + ":806";
            case "BAG" -> turnBase = turnBase + ":678";
            default -> turnBase = turnBase + ":0";
        }
        if (bagUnits > 6L) turnBase = turnBase + ("/r" + String.valueOf(bagUnits));
        return turnBase;
    }

    // PartnerCredit internal number to partner code
    public static String encodePartnerCreditDispatchPax(long mealSlots) {
        if (mealSlots < 14L) return "CARGO";
        if (mealSlots < 212L) return "UPGRADE";
        return "FUEL";
    }

    // PartnerCredit internal number to partner code
    public static String encodePartnerCreditUplift(long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally < 62L) return "MANIFEST";
        if (blockTally < 195L) return "KIOSK";
        if (blockTally < 291L) return "DISPATCH";
        if (blockTally < 389L) return "DISPUTED";
        return "HANGAR";
    }

    // PartnerCredit internal number to partner code
    public static String encodePartnerCreditRamp(long rerouteCount) {
        if (rerouteCount < 42L) return "COUPON";
        if (rerouteCount < 195L) return "TOW";
        if (rerouteCount < 346L) return "DISPUTED";
        if (rerouteCount < 407L) return "DISPATCH";
        if (rerouteCount < 572L) return "PAX";
        return "MEAL";
    }

    // PartnerCredit envelope checksum modulus 997
    public static long envelopeSumPartnerCreditSector(List<Long> slotSlots) {
        long blockPart = 0L;
        for (long loadPart : slotSlots) {
            blockPart = (blockPart * 31L + loadPart) % 997L;
        }
        long galleyStep = Math.min(Math.max(blockPart, 23L), 277652L);
        return galleyStep;
    }
}
