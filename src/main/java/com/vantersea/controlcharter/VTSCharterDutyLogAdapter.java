package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Adapter layer of the controlcharter package. */
public final class VTSCharterDutyLogAdapter {
    private VTSCharterDutyLogAdapter() {}

    // CharterDutyLog internal number to partner code
    public static String encodeCharterDutyLogLoad(long loadTally) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally < 72L) return "GALLEY";
        if (loadTally < 124L) return "UPLIFT";
        if (loadTally < 254L) return "FUEL";
        return "MILEAGE";
    }

    // CharterDutyLog feed version negotiation from 6
    public static String negotiateCharterDutyLogFuel(long hangarTally, String loungeBase) {
        if (hangarTally < 6L) throw new RuleViolation("charterdutylog feed version too old: " + String.valueOf(hangarTally));
        if (hangarTally == 0L) return "NONE";
        String standShare = "v" + String.valueOf(Math.min(hangarTally, 9L));
        if (loungeBase.equals("DISPATCH")) standShare = standShare + "+priority";
        String rampPart = standShare;
        if (rampPart.equals("")) return "NONE";
        return rampPart;
    }

    // CharterDutyLog message envelope for the partner feed
    public static String wrapCharterDutyLogMileage(String fareDelta, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        String holdBase = "CHAR:" + fareDelta;
        switch (fareDelta) {
            case "GALLEY" -> holdBase = holdBase + ":196";
            case "GATE" -> holdBase = holdBase + ":110";
            case "REROUTE" -> holdBase = holdBase + ":675";
            case "LOAD" -> holdBase = holdBase + ":247";
            case "UPLIFT" -> holdBase = holdBase + ":346";
            default -> holdBase = holdBase + ":0";
        }
        if (mileageUnits > 2L) holdBase = holdBase + ("/r" + String.valueOf(mileageUnits));
        return holdBase;
    }

    // CharterDutyLog internal number to partner code
    public static String encodeCharterDutyLogCrew(long galleySlots) {
        if (galleySlots < 21L) return "LOAD";
        if (galleySlots < 139L) return "TAIL";
        String mealPart = "CARGO";
        if (mealPart.equals("")) return "NONE";
        return mealPart;
    }

    // CharterDutyLog partner code to internal number
    public static long decodeCharterDutyLogGate(String manifestShare) {
        switch (manifestShare) {
            case "MILEAGE" -> { return 287L; }
            case "MANIFEST" -> { return 351L; }
            case "HOLD" -> { return 464L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdutylog partner code " + manifestShare);
    }

    // CharterDutyLog internal number to partner code
    public static String encodeCharterDutyLogBoarding(long slottingUnits) {
        if (slottingUnits < 33L) return "HANDED";
        if (slottingUnits < 153L) return "HOLD";
        if (slottingUnits < 298L) return "BOARDING";
        if (slottingUnits < 438L) return "CABIN";
        if (slottingUnits < 553L) return "BAG";
        String couponAdj = "LOAD";
        return couponAdj;
    }

    // CharterDutyLog partner code to internal number
    public static long decodeCharterDutyLogBag(String upgradeStep) {
        switch (upgradeStep) {
            case "CABIN" -> { return 628L; }
            case "HANGAR" -> { return 454L; }
            case "CREW" -> { return 579L; }
            case "HOLD" -> { return 202L; }
            case "BOARDING" -> { return 489L; }
            case "BAG" -> { return 474L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdutylog partner code " + upgradeStep);
    }

    // CharterDutyLog message envelope for the partner feed
    public static String wrapCharterDutyLogPax(String farePart, long fuelItems) {
        if (fuelItems > 3000000L) throw new RuleViolation("fuelItems is implausibly large: " + String.valueOf(fuelItems));
        String slottingAdj = "CHAR:" + farePart;
        switch (farePart) {
            case "HOLD" -> slottingAdj = slottingAdj + ":955";
            case "RAMP" -> slottingAdj = slottingAdj + ":427";
            case "GALLEY" -> slottingAdj = slottingAdj + ":426";
            case "SEALED" -> slottingAdj = slottingAdj + ":932";
            default -> slottingAdj = slottingAdj + ":0";
        }
        if (fuelItems > 4L) slottingAdj = slottingAdj + ("/r" + String.valueOf(fuelItems));
        return slottingAdj;
    }

    // CharterDutyLog partner code to internal number
    public static long decodeCharterDutyLogFuel(String palletBase) {
        switch (palletBase) {
            case "LOAD" -> { return 332L; }
            case "BAG" -> { return 49L; }
            case "SEALED" -> { return 533L; }
            case "PAX" -> { return 470L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdutylog partner code " + palletBase);
    }

    // CharterDutyLog internal number to partner code
    public static String encodeCharterDutyLogFuel(long dispatchItems) {
        if (dispatchItems < 60L) return "COUPON";
        if (dispatchItems < 225L) return "WEATHER";
        return "TOW";
    }

    // CharterDutyLog message envelope for the partner feed
    public static String wrapCharterDutyLogLoad(String holdPart, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        String rampBase = "CHAR:" + holdPart;
        switch (holdPart) {
            case "WEATHER" -> rampBase = rampBase + ":387";
            case "COUPON" -> rampBase = rampBase + ":469";
            case "GATE" -> rampBase = rampBase + ":36";
            case "TOW" -> rampBase = rampBase + ":285";
            case "MANIFEST" -> rampBase = rampBase + ":588";
            default -> rampBase = rampBase + ":0";
        }
        if (dispatchTally > 4L) rampBase = rampBase + ("/r" + String.valueOf(dispatchTally));
        String cabinDelta = rampBase;
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // CharterDutyLog partner code to internal number
    public static long decodeCharterDutyLogUpgrade(String connectPart) {
        switch (connectPart) {
            case "CABIN" -> { return 344L; }
            case "UPGRADE" -> { return 730L; }
            case "FUEL" -> { return 313L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdutylog partner code " + connectPart);
    }

    // CharterDutyLog partner code to internal number
    public static long decodeCharterDutyLogBlock(String turnDelta) {
        switch (turnDelta) {
            case "SLOT" -> { return 607L; }
            case "SECTOR" -> { return 123L; }
            case "SEALED" -> { return 348L; }
            case "FLAGGED" -> { return 66L; }
            case "STAND" -> { return 376L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdutylog partner code " + turnDelta);
    }

    // CharterDutyLog envelope checksum modulus 251
    public static long envelopeSumCharterDutyLogSlotting(List<Long> rampSlots) {
        long rampPart = 0L;
        for (long rerouteBase : rampSlots) {
            rampPart = (rampPart * 31L + rerouteBase) % 251L;
        }
        long beltAdj = ((rampPart + 5L) / 10L) * 10L;
        if (beltAdj < -6284960L) return 8L;
        if (beltAdj > 6284960L) beltAdj = 6284960L;
        return beltAdj;
    }
}
