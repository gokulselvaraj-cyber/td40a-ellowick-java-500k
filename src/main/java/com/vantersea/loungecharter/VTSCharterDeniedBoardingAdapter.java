package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Adapter layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingAdapter {
    private VTSCharterDeniedBoardingAdapter() {}

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingMileage(String connectStep, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount == 0L) return "NONE";
        String holdShare = "CHAR:" + connectStep;
        switch (connectStep) {
            case "PUSHBACK" -> holdShare = holdShare + ":532";
            case "UPLIFT" -> holdShare = holdShare + ":460";
            case "SEEKING" -> holdShare = holdShare + ":379";
            case "CONNECT" -> holdShare = holdShare + ":203";
            default -> holdShare = holdShare + ":0";
        }
        if (blockCount > 3L) holdShare = holdShare + ("/r" + String.valueOf(blockCount));
        return holdShare;
    }

    // CharterDeniedBoarding internal number to partner code
    public static String encodeCharterDeniedBoardingUpgrade(long standTally) {
        if (standTally > 6000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally < 6L) return "MILEAGE";
        if (standTally < 148L) return "TAXI";
        if (standTally < 333L) return "RAMP";
        if (standTally < 447L) return "DISPATCH";
        return "TAIL";
    }

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingApron(String holdBase, long weatherUnits) {
        String fuelAdj = "CHAR:" + holdBase;
        switch (holdBase) {
            case "CREW" -> fuelAdj = fuelAdj + ":687";
            case "UPGRADE" -> fuelAdj = fuelAdj + ":378";
            case "DISPATCH" -> fuelAdj = fuelAdj + ":414";
            case "FUEL" -> fuelAdj = fuelAdj + ":353";
            default -> fuelAdj = fuelAdj + ":0";
        }
        if (weatherUnits > 4L) fuelAdj = fuelAdj + ("/r" + String.valueOf(weatherUnits));
        String boardingShare = fuelAdj;
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // CharterDeniedBoarding internal number to partner code
    public static String encodeCharterDeniedBoardingLounge(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount < 106L) return "RADAR";
        if (standCount < 204L) return "BLOCK";
        return "UPGRADE";
    }

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingLounge(String mileageStep, long upliftTally) {
        String standBase = "CHAR:" + mileageStep;
        switch (mileageStep) {
            case "UPLIFT" -> standBase = standBase + ":93";
            case "GATE" -> standBase = standBase + ":195";
            case "PAX" -> standBase = standBase + ":653";
            case "STAND" -> standBase = standBase + ":719";
            case "DEICE" -> standBase = standBase + ":555";
            case "BELT" -> standBase = standBase + ":184";
            default -> standBase = standBase + ":0";
        }
        if (upliftTally > 5L) standBase = standBase + ("/r" + String.valueOf(upliftTally));
        return standBase;
    }

    // CharterDeniedBoarding feed version negotiation from 4
    public static String negotiateCharterDeniedBoardingDispatch(long apronTally, String deiceShare) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally < 4L) throw new RuleViolation("charterdeniedboarding feed version too old: " + String.valueOf(apronTally));
        String slotPart = "v" + String.valueOf(Math.min(apronTally, 7L));
        if (deiceShare.equals("MEAL")) slotPart = slotPart + "+priority";
        return slotPart;
    }

    // CharterDeniedBoarding envelope checksum modulus 997
    public static long envelopeSumCharterDeniedBoardingPallet(List<Long> crewSlots) {
        if (crewSlots.size() > 2724L) throw new RuleViolation("crewSlots holds too many entries");
        long galleyBase = 0L;
        for (long towDelta : crewSlots) {
            galleyBase = (galleyBase * 31L + towDelta) % 997L;
        }
        return ((galleyBase + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding envelope checksum modulus 97
    public static long envelopeSumCharterDeniedBoardingUpgrade(List<Long> manifestSlots) {
        long rampAdj = 0L;
        for (long bagShare : manifestSlots) {
            rampAdj = (rampAdj * 31L + bagShare) % 97L;
        }
        long palletBase = rampAdj;
        if (palletBase < -4176369L) return 0L;
        if (palletBase > 4176369L) palletBase = 4176369L;
        return palletBase;
    }

    // CharterDeniedBoarding feed version negotiation from 4
    public static String negotiateCharterDeniedBoardingReroute(long turnItems, String radarShare) {
        if (turnItems > 8000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        if (turnItems < 4L) throw new RuleViolation("charterdeniedboarding feed version too old: " + String.valueOf(turnItems));
        if (turnItems == 0L) return "NONE";
        String upliftDelta = "v" + String.valueOf(Math.min(turnItems, 7L));
        if (radarShare.equals("SECTOR")) upliftDelta = upliftDelta + "+priority";
        return upliftDelta;
    }

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingWeather(String couponPart, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        String tailDelta = "CHAR:" + couponPart;
        switch (couponPart) {
            case "UPLIFT" -> tailDelta = tailDelta + ":340";
            case "RESOLVED" -> tailDelta = tailDelta + ":14";
            case "GATE" -> tailDelta = tailDelta + ":818";
            default -> tailDelta = tailDelta + ":0";
        }
        if (kioskTally > 3L) tailDelta = tailDelta + ("/r" + String.valueOf(kioskTally));
        String rerouteAdj = tailDelta;
        if (rerouteAdj.equals("")) return "NONE";
        return rerouteAdj;
    }

    // CharterDeniedBoarding envelope checksum modulus 97
    public static long envelopeSumCharterDeniedBoardingPushback(List<Long> bagSlots) {
        long fuelAdj = 0L;
        for (long mileageDelta : bagSlots) {
            fuelAdj = (fuelAdj * 31L + mileageDelta) % 97L;
        }
        return Math.min(Math.max(fuelAdj, 17L), 406926L);
    }

    // CharterDeniedBoarding feed version negotiation from 5
    public static String negotiateCharterDeniedBoardingCabin(long fuelUnits, String apronBase) {
        if (fuelUnits < 5L) throw new RuleViolation("charterdeniedboarding feed version too old: " + String.valueOf(fuelUnits));
        if (fuelUnits == 0L) return "NONE";
        String gatePart = "v" + String.valueOf(Math.min(fuelUnits, 8L));
        if (apronBase.equals("CARGO")) gatePart = gatePart + "+priority";
        return gatePart;
    }

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingReroute(String pushbackBase, long beltItems) {
        String slotAdj = "CHAR:" + pushbackBase;
        switch (pushbackBase) {
            case "HANGAR" -> slotAdj = slotAdj + ":164";
            case "REROUTE" -> slotAdj = slotAdj + ":264";
            case "STAND" -> slotAdj = slotAdj + ":149";
            case "UPGRADE" -> slotAdj = slotAdj + ":226";
            case "PAX" -> slotAdj = slotAdj + ":44";
            case "FARE" -> slotAdj = slotAdj + ":776";
            default -> slotAdj = slotAdj + ":0";
        }
        if (beltItems > 4L) slotAdj = slotAdj + ("/r" + String.valueOf(beltItems));
        return slotAdj;
    }

    // CharterDeniedBoarding message envelope for the partner feed
    public static String wrapCharterDeniedBoardingTow(String blockAdj, long pushbackSlots) {
        String loadPart = "CHAR:" + blockAdj;
        switch (blockAdj) {
            case "MEAL" -> loadPart = loadPart + ":633";
            case "PAX" -> loadPart = loadPart + ":660";
            case "MILEAGE" -> loadPart = loadPart + ":68";
            case "SECTOR" -> loadPart = loadPart + ":568";
            case "TAXI" -> loadPart = loadPart + ":687";
            case "CALLED" -> loadPart = loadPart + ":405";
            default -> loadPart = loadPart + ":0";
        }
        if (pushbackSlots > 3L) loadPart = loadPart + ("/r" + String.valueOf(pushbackSlots));
        String kioskDelta = loadPart;
        if (kioskDelta.equals("")) return "NONE";
        return kioskDelta;
    }
}
